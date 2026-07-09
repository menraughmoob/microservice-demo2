package ynu.edu.controller;

import jakarta.annotation.Resource;
import org.springframework.http.HttpEntity;
import org.springframework.http.HttpMethod;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.client.RestTemplate;
import ynu.edu.entity.User;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/rest/user")
// 实验内容(1)：基于 RestTemplate 的 RESTful 远程调用（GET/POST/PUT/DELETE）
public class UserRestTemplateController {

    private static final String PROVIDER_URL = "http://provider-service/user";

    @Resource
    private RestTemplate restTemplate;

    @GetMapping("/getUserById/{userId}")
    // 
    public User getUserById(@PathVariable("userId") Integer userId) {
        return restTemplate.getForObject(
                PROVIDER_URL + "/getUserById/" + userId, User.class);
    }

    @PostMapping("/addUser")
    public User addUser(@RequestBody User user) {
        return restTemplate.postForObject(PROVIDER_URL + "/addUser", user, User.class);
    }

    @PutMapping("/updateUser")
    public User updateUser(@RequestBody User user) {
        return restTemplate.exchange(
                PROVIDER_URL + "/updateUser",
                HttpMethod.PUT,
                new HttpEntity<>(user),
                User.class
        ).getBody();
    }

    @DeleteMapping("/deleteUser/{userId}")
    public User deleteUser(@PathVariable("userId") Integer userId) {
        return restTemplate.exchange(
                PROVIDER_URL + "/deleteUser/" + userId,
                HttpMethod.DELETE,
                null,
                User.class
        ).getBody();
    }

    /**
     * 实验内容(7)(8)：负载均衡效果演示，连续调用观察 serverPort 分布
     */
    @GetMapping("/lb-demo/{times}")
    public Map<String, Object> loadBalanceDemo(@PathVariable("times") Integer times) {
        List<Integer> ports = new ArrayList<>();
        for (int i = 0; i < times; i++) {
            User user = restTemplate.getForObject(
                    PROVIDER_URL + "/getUserById/1", User.class);
            ports.add(user.getServerPort());
        }
        Map<String, Object> result = new HashMap<>();
        result.put("callMethod", "RestTemplate");
        result.put("strategy", "当前策略见 application.yml 中 demo.loadbalancer.strategy");
        result.put("totalCalls", times);
        result.put("serverPorts", ports);
        return result;
    }
}
