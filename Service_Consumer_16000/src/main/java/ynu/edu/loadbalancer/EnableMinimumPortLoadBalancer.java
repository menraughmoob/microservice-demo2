package ynu.edu.loadbalancer;

import org.springframework.boot.autoconfigure.condition.ConditionalOnProperty;
import org.springframework.cloud.loadbalancer.annotation.LoadBalancerClients;
import org.springframework.context.annotation.Configuration;

/**
 * 选做题：将 demo.loadbalancer.custom-enabled 设为 true 时启用自定义策略
 */
@Configuration
@ConditionalOnProperty(name = "demo.loadbalancer.strategy", havingValue = "minimum-port")
@LoadBalancerClients(defaultConfiguration = MinimumPortLoadBalancerConfiguration.class)
public class EnableMinimumPortLoadBalancer {
}
