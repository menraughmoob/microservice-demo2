package ynu.edu.controller;

import jakarta.annotation.Resource;
import org.springframework.web.bind.annotation.*;
import ynu.edu.entity.User;
import ynu.edu.feign.UserFeignClient;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * 实验内容(4)：基于 OpenFeign 的远程服务调用
 */
@RestController
@RequestMapping("/feign/user")
public class UserFeignController {

    @Resource
    private UserFeignClient userFeignClient;

    @GetMapping("/getUserById/{userId}")
    public User getUserById(@PathVariable("userId") Integer userId) {
        return userFeignClient.getUserById(userId);
    }

    @PostMapping("/addUser")
    public User addUser(@RequestBody User user) {
        return userFeignClient.addUser(user);
    }

    @PutMapping("/updateUser")
    public User updateUser(@RequestBody User user) {
        return userFeignClient.updateUser(user);
    }

    @DeleteMapping("/deleteUser/{userId}")
    public User deleteUser(@PathVariable("userId") Integer userId) {
        return userFeignClient.deleteUser(userId);
    }

    @GetMapping("/lb-demo/{times}")
    public Map<String, Object> loadBalanceDemo(@PathVariable("times") Integer times) {
        List<Integer> ports = new ArrayList<>();
        for (int i = 0; i < times; i++) {
            User user = userFeignClient.getUserById(1);
            ports.add(user.getServerPort());
        }
        Map<String, Object> result = new HashMap<>();
        result.put("callMethod", "OpenFeign");
        result.put("strategy", "当前策略见 application.yml 中 demo.loadbalancer.strategy");
        result.put("totalCalls", times);
        result.put("serverPorts", ports);
        return result;
    }
}
