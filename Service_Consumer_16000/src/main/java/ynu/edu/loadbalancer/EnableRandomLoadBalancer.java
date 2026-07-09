package ynu.edu.loadbalancer;

import org.springframework.boot.autoconfigure.condition.ConditionalOnProperty;
import org.springframework.cloud.loadbalancer.annotation.LoadBalancerClients;
import org.springframework.context.annotation.Configuration;

/**
 * 实验8：demo.loadbalancer.strategy=random 时启用随机负载均衡
 */
@Configuration
@ConditionalOnProperty(name = "demo.loadbalancer.strategy", havingValue = "random")
@LoadBalancerClients(defaultConfiguration = RandomLoadBalancerConfiguration.class)
public class EnableRandomLoadBalancer {
}
