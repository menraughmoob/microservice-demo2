package ynu.edu.controller;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.web.bind.annotation.*;
import ynu.edu.entity.User;

import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

@RestController
@RequestMapping("/user")
public class UserController {

    private static final Map<Integer, User> USER_STORE = new ConcurrentHashMap<>();

    static {
        User user = new User();
        user.setUserId(1);
        user.setUserName("小红");
        user.setUserPassword("654321");
        USER_STORE.put(1, user);
    }

    @Value("${server.port}")
    private Integer serverPort;

    @GetMapping("/getUserById/{userId}")
    public User getUserById(@PathVariable("userId") Integer userId) {
        User user = USER_STORE.getOrDefault(userId, buildDefaultUser(userId));
        return attachServerPort(user);
    }

    @PostMapping("/addUser")
    public User addUser(@RequestBody User user) {
        USER_STORE.put(user.getUserId(), user);
        return attachServerPort(user);
    }

    @PutMapping("/updateUser")
    public User updateUser(@RequestBody User user) {
        USER_STORE.put(user.getUserId(), user);
        return attachServerPort(user);
    }

    @DeleteMapping("/deleteUser/{userId}")
    public User deleteUser(@PathVariable("userId") Integer userId) {
        User removed = USER_STORE.remove(userId);
        if (removed == null) {
            removed = buildDefaultUser(userId);
        }
        return attachServerPort(removed);
    }

    @GetMapping("/instanceInfo")
    public Map<String, Object> instanceInfo() {
        return Map.of(
                "serviceName", "provider-service",
                "serverPort", serverPort,
                "message", "当前请求由端口 " + serverPort + " 的提供者实例处理"
        );
    }

    private User buildDefaultUser(Integer userId) {
        User user = new User();
        user.setUserId(userId);
        user.setUserName("小红");
        user.setUserPassword("654321");
        return user;
    }

    private User attachServerPort(User user) {
        user.setServerPort(serverPort);
        return user;
    }
}
