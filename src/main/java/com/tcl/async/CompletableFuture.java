package com.tcl.async;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.*;
import java.util.stream.Collectors;

/**
 * @Title CompletableFuture异步编程示例
 * @Description Java 8 CompletableFuture从入门到精通
 * 包含：4种创建方式、链式调用、多任务组合、异常处理、线程池配置、实战案例
 * @Program function
 * @Author ex_cheng1.liu
 * @Version 1.0
 * @Date 2025-12-15 10:35
 * @Copyright Copyright (c) 2025 TCL Inc. All rights reserved
 **/
public class CompletableFuture {

    /**
     * 一、4种创建方式
     */
    
    /**
     * 1. runAsync - 无返回值异步任务
     * 适用场景：发送消息、记录日志、数据同步
     */
    public static void testRunAsync() {
        System.out.println("=== 1. runAsync示例 ===");
        
        // 使用默认线程池（ForkJoinPool.commonPool()）
        java.util.concurrent.CompletableFuture.runAsync(() -> {
            System.out.println("异步发送短信通知: 您的订单已确认");
        });
        
        // 使用自定义线程池（推荐）
        ExecutorService pool = Executors.newFixedThreadPool(10);
        java.util.concurrent.CompletableFuture.runAsync(() -> {
            System.out.println("异步记录日志: 用户登录");
        }, pool);
        
        pool.shutdown();
    }
    
    /**
     * 2. supplyAsync - 有返回值异步任务
     * 适用场景：数据库查询、API调用、文件读取
     */
    public static void testSupplyAsync() throws ExecutionException, InterruptedException {
        System.out.println("\n=== 2. supplyAsync示例 ===");
        
        // 电商场景：并行查询商品信息
        java.util.concurrent.CompletableFuture<String> productFuture = 
            java.util.concurrent.CompletableFuture.supplyAsync(() -> {
                try {
                    Thread.sleep(300); // 模拟数据库查询300ms
                } catch (InterruptedException e) {
                    e.printStackTrace();
                }
                return "商品信息: iPhone 15 Pro";
            });
        
        java.util.concurrent.CompletableFuture<Integer> stockFuture = 
            java.util.concurrent.CompletableFuture.supplyAsync(() -> {
                try {
                    Thread.sleep(200); // 模拟库存查询200ms
                } catch (InterruptedException e) {
                    e.printStackTrace();
                }
                return 100;
            });
        
        // 获取结果
        String product = productFuture.get();
        Integer stock = stockFuture.get();
        System.out.println(product + ", 库存: " + stock);
    }
    
    /**
     * 3. completedFuture - 已完成的Future
     * 适用场景：缓存命中、默认值、单元测试
     */
    public static void testCompletedFuture() {
        System.out.println("\n=== 3. completedFuture示例 ===");
        
        // 模拟缓存查询
        String cached = "缓存用户数据"; // 假设从缓存获取
        
        java.util.concurrent.CompletableFuture<String> future;
        if (cached != null) {
            // 缓存命中，直接返回
            future = java.util.concurrent.CompletableFuture.completedFuture(cached);
            System.out.println("从缓存获取: " + future.join());
        } else {
            // 缓存未命中，查数据库
            future = java.util.concurrent.CompletableFuture.supplyAsync(() -> {
                return "数据库用户数据";
            });
            System.out.println("从数据库获取: " + future.join());
        }
    }
    
    /**
     * 4. 手动创建 - 适配回调API
     * 适用场景：Netty回调、OkHttp回调转Future
     */
    public static java.util.concurrent.CompletableFuture<String> testManualCreate() {
        System.out.println("\n=== 4. 手动创建示例 ===");
        
        java.util.concurrent.CompletableFuture<String> future = new java.util.concurrent.CompletableFuture<>();
        
        // 模拟异步HTTP请求
        new Thread(() -> {
            try {
                Thread.sleep(100);
                // 模拟成功回调
                future.complete("HTTP请求成功");
            } catch (InterruptedException e) {
                // 模拟失败回调
                future.completeExceptionally(new RuntimeException("HTTP请求失败"));
            }
        }).start();
        
        return future;
    }
    
    /**
     * 二、链式调用
     */
    
    /**
     * thenApply - 结果转换
     * 就像流水线：一步步加工处理
     */
    public static void testThenApply() {
        System.out.println("\n=== 5. thenApply链式调用示例 ===");
        
        // 电商价格计算流水线
        java.util.concurrent.CompletableFuture.supplyAsync(() -> 100.0)  // 原价
            .thenApply(price -> price * 0.9)        // 会员9折
            .thenApply(price -> price - 10)         // 优惠券-10
            .thenApply(price -> price + 5)          // 运费+5
            .thenAccept(finalPrice -> {
                System.out.println("最终价格: " + finalPrice);
            });
        // 输出：最终价格: 85.0
    }
    
    /**
     * thenCompose - 扁平化嵌套
     * 解决嵌套问题：一个异步任务依赖另一个异步任务
     */
    public static void testThenCompose() {
        System.out.println("\n=== 6. thenCompose扁平化示例 ===");
        
        // 先查用户，再查订单
        java.util.concurrent.CompletableFuture<String> userFuture = 
            getUserAsync(1001L);
        
        java.util.concurrent.CompletableFuture<List<String>> ordersFuture = 
            userFuture.thenCompose(user -> getOrdersAsync(user));
        
        ordersFuture.thenAccept(orders -> {
            System.out.println("用户订单列表: " + orders);
        });
    }
    
    /**
     * thenCombine - 合并独立任务
     * 并行执行：两个任务互不依赖，同时执行
     */
    public static void testThenCombine() {
        System.out.println("\n=== 7. thenCombine合并任务示例 ===");
        
        // 商品详情页：同时查商品和评价
        java.util.concurrent.CompletableFuture<String> productFuture = 
            java.util.concurrent.CompletableFuture.supplyAsync(() -> {
                try {
                    Thread.sleep(300);
                } catch (InterruptedException e) {
                    e.printStackTrace();
                }
                return "商品: iPhone 15 Pro";
            });
        
        java.util.concurrent.CompletableFuture<List<String>> reviewsFuture = 
            java.util.concurrent.CompletableFuture.supplyAsync(() -> {
                try {
                    Thread.sleep(200);
                } catch (InterruptedException e) {
                    e.printStackTrace();
                }
                return List.of("好评1", "好评2", "好评3");
            });
        
        // 合并结果
        productFuture.thenCombine(reviewsFuture, (product, reviews) -> {
            return "商品详情: " + product + ", 评价数: " + reviews.size();
        }).thenAccept(result -> {
            System.out.println(result);
        }).join();
    }
    
    /**
     * 三、多任务组合
     */
    
    /**
     * allOf - 等待所有完成
     * 场景：首页数据加载、批量查询
     */
    public static void testAllOf() {
        System.out.println("\n=== 8. allOf等待所有完成示例 ===");
        
        // 电商首页：4个模块并行加载
        java.util.concurrent.CompletableFuture<List<String>> banners = 
            java.util.concurrent.CompletableFuture.supplyAsync(() -> {
                try {
                    Thread.sleep(300);
                } catch (InterruptedException e) {
                    e.printStackTrace();
                }
                return List.of("Banner1", "Banner2");
            });
        
        java.util.concurrent.CompletableFuture<List<String>> categories = 
            java.util.concurrent.CompletableFuture.supplyAsync(() -> {
                try {
                    Thread.sleep(200);
                } catch (InterruptedException e) {
                    e.printStackTrace();
                }
                return List.of("分类1", "分类2", "分类3");
            });
        
        java.util.concurrent.CompletableFuture<List<String>> hotProducts = 
            java.util.concurrent.CompletableFuture.supplyAsync(() -> {
                try {
                    Thread.sleep(250);
                } catch (InterruptedException e) {
                    e.printStackTrace();
                }
                return List.of("热销商品1", "热销商品2");
            });
        
        java.util.concurrent.CompletableFuture<List<String>> recommend = 
            java.util.concurrent.CompletableFuture.supplyAsync(() -> {
                try {
                    Thread.sleep(150);
                } catch (InterruptedException e) {
                    e.printStackTrace();
                }
                return List.of("推荐商品1");
            });
        
        // 等待全部完成（并行执行约300ms）
        long startTime = System.currentTimeMillis();
        java.util.concurrent.CompletableFuture.allOf(banners, categories, hotProducts, recommend)
            .thenRun(() -> {
                long endTime = System.currentTimeMillis();
                System.out.println("首页数据加载完成，耗时: " + (endTime - startTime) + "ms");
                System.out.println("Banners: " + banners.join());
                System.out.println("Categories: " + categories.join());
                System.out.println("HotProducts: " + hotProducts.join());
                System.out.println("Recommend: " + recommend.join());
            }).join();
    }
    
    /**
     * anyOf - 最快响应
     * 场景：多数据源查询、服务降级
     */
    public static void testAnyOf() {
        System.out.println("\n=== 9. anyOf最快响应示例 ===");
        
        // 从3个数据源查询，返回最快的
        java.util.concurrent.CompletableFuture<String> db1 = 
            java.util.concurrent.CompletableFuture.supplyAsync(() -> {
                try {
                    Thread.sleep(300);
                } catch (InterruptedException e) {
                    e.printStackTrace();
                }
                return "DB1结果";
            });
        
        java.util.concurrent.CompletableFuture<String> db2 = 
            java.util.concurrent.CompletableFuture.supplyAsync(() -> {
                try {
                    Thread.sleep(100);
                } catch (InterruptedException e) {
                    e.printStackTrace();
                }
                return "DB2结果";
            });
        
        java.util.concurrent.CompletableFuture<String> cache = 
            java.util.concurrent.CompletableFuture.supplyAsync(() -> {
                try {
                    Thread.sleep(50);
                } catch (InterruptedException e) {
                    e.printStackTrace();
                }
                return "Cache结果";
            });
        
        // 返回最快的结果（cache 50ms）
        long startTime = System.currentTimeMillis();
        java.util.concurrent.CompletableFuture.anyOf(db1, db2, cache)
            .thenAccept(result -> {
                long endTime = System.currentTimeMillis();
                System.out.println("最快结果: " + result + ", 耗时: " + (endTime - startTime) + "ms");
            }).join();
    }
    
    /**
     * 四、异常处理
     */
    
    /**
     * exceptionally - 异常兜底
     */
    public static void testExceptionally() {
        System.out.println("\n=== 10. exceptionally异常处理示例 ===");
        
        java.util.concurrent.CompletableFuture.supplyAsync(() -> {
            if (Math.random() > 0.5) {
                throw new RuntimeException("服务异常");
            }
            return "正常结果";
        })
        .exceptionally(ex -> {
            System.out.println("出错了: " + ex.getMessage());
            return "降级默认值"; // 返回兜底数据
        })
        .thenAccept(result -> {
            System.out.println("最终结果: " + result);
        }).join();
    }
    
    /**
     * handle - 统一处理正常和异常情况
     */
    public static void testHandle() {
        System.out.println("\n=== 11. handle统一处理示例 ===");
        
        java.util.concurrent.CompletableFuture.supplyAsync(() -> {
            if (Math.random() > 0.5) {
                throw new RuntimeException("API调用失败");
            }
            return "API调用成功";
        })
        .handle((result, ex) -> {
            if (ex != null) {
                // 处理异常
                System.out.println("异常处理: " + ex.getMessage());
                return "服务暂时不可用";
            }
            // 处理正常结果
            return result;
        })
        .thenAccept(result -> {
            System.out.println("处理结果: " + result);
        }).join();
    }
    
    /**
     * whenComplete - 回调记录
     */
    public static void testWhenComplete() {
        System.out.println("\n=== 12. whenComplete回调示例 ===");

        java.util.concurrent.CompletableFuture<String> future = java.util.concurrent.CompletableFuture.supplyAsync(() -> {
            if (Math.random() > 0.5) {
                throw new RuntimeException("任务执行失败");
            }
            return "业务处理成功";
        })
        .whenComplete((result, ex) -> {
            if (ex != null) {
                System.out.println("任务失败: " + ex.getMessage());
                System.out.println("发送告警: 任务执行失败");
            } else {
                System.out.println("任务成功: " + result);
                System.out.println("记录指标: success=1");
            }
        }).exceptionally(ex -> {
            // 处理整个链路中的异常
            System.out.println("异常处理完成，返回默认值");
            return "默认结果";
        });

        // 等待执行完成并获取结果
        String result = future.join();
        System.out.println("主流程结束，结果: " + result);
    }

    
    /**
     * 五、线程池配置
     */
    
    /**
     * IO密集型线程池：数据库查询、API调用
     * 线程数 = CPU核心数 * 2
     */
    public static ExecutorService createIoPool() {
        int coreSize = Runtime.getRuntime().availableProcessors() * 2;
        return new ThreadPoolExecutor(
            coreSize,              // 核心线程数
            coreSize * 2,          // 最大线程数
            60L, TimeUnit.SECONDS, // 空闲时间
            new LinkedBlockingQueue<>(5000), // 队列容量
            new ThreadFactory() {
                private int count = 0;
                @Override
                public Thread newThread(Runnable r) {
                    Thread thread = new Thread(r);
                    thread.setName("io-task-" + (++count));
                    return thread;
                }
            },
            new ThreadPoolExecutor.CallerRunsPolicy() // 拒绝策略
        );
    }
    
    /**
     * CPU密集型线程池：计算任务、数据处理
     * 线程数 = CPU核心数 + 1
     */
    public static ExecutorService createCpuPool() {
        int coreSize = Runtime.getRuntime().availableProcessors() + 1;
        return new ThreadPoolExecutor(
            coreSize,
            coreSize,
            60L, TimeUnit.SECONDS,
            new LinkedBlockingQueue<>(1000),
            new ThreadFactory() {
                private int count = 0;
                @Override
                public Thread newThread(Runnable r) {
                    Thread thread = new Thread(r);
                    thread.setName("cpu-task-" + (++count));
                    return thread;
                }
            },
            new ThreadPoolExecutor.CallerRunsPolicy()
        );
    }
    
    /**
     * 使用自定义线程池示例
     */
    public static void testCustomThreadPool() {
        System.out.println("\n=== 13. 自定义线程池示例 ===");
        
        ExecutorService ioPool = createIoPool();
        
        java.util.concurrent.CompletableFuture.supplyAsync(() -> {
            System.out.println("线程名: " + Thread.currentThread().getName());
            return "数据库查询结果";
        }, ioPool)
        .thenAccept(result -> {
            System.out.println("结果: " + result);
        }).join();
        
        ioPool.shutdown();
    }
    
    /**
     * 六、实战案例：订单详情并行查询
     */
    public static void testOrderDetailParallel() {
        System.out.println("\n=== 14. 订单详情并行查询实战案例 ===");
        
        ExecutorService executor = createIoPool();
        
        Long orderId = 1001L;
        
        // 模拟订单基本信息
        String order = "订单号: " + orderId;
        
        // 并行查询3个接口
        java.util.concurrent.CompletableFuture<String> productFuture = 
            java.util.concurrent.CompletableFuture.supplyAsync(() -> {
                try {
                    Thread.sleep(300);
                } catch (InterruptedException e) {
                    e.printStackTrace();
                }
                return "商品: iPhone 15 Pro";
            }, executor);
        
        java.util.concurrent.CompletableFuture<Integer> stockFuture = 
            java.util.concurrent.CompletableFuture.supplyAsync(() -> {
                try {
                    Thread.sleep(200);
                } catch (InterruptedException e) {
                    e.printStackTrace();
                }
                return 100;
            }, executor);
        
        java.util.concurrent.CompletableFuture<String> promotionFuture = 
            java.util.concurrent.CompletableFuture.supplyAsync(() -> {
                try {
                    Thread.sleep(150);
                } catch (InterruptedException e) {
                    e.printStackTrace();
                }
                return "促销: 满1000减100";
            }, executor);
        
        // 等待所有完成
        long startTime = System.currentTimeMillis();
        java.util.concurrent.CompletableFuture.allOf(
            productFuture, stockFuture, promotionFuture
        ).join();
        long endTime = System.currentTimeMillis();
        
        // 组装结果
        System.out.println("订单详情:");
        System.out.println("  " + order);
        System.out.println("  " + productFuture.join());
        System.out.println("  库存: " + stockFuture.join());
        System.out.println("  " + promotionFuture.join());
        System.out.println("总耗时: " + (endTime - startTime) + "ms (并行执行)");
        System.out.println("如果串行执行需要: " + (300 + 200 + 150) + "ms");
        
        executor.shutdown();
    }
    
    /**
     * 七、性能优化技巧
     */
    
    /**
     * 超时控制（Java 9+）
     */
    public static void testTimeout() {
        System.out.println("\n=== 15. 超时控制示例 ===");
        
        // 方式1：超时抛异常
        java.util.concurrent.CompletableFuture.supplyAsync(() -> {
            try {
                Thread.sleep(3000); // 模拟慢任务
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
            return "慢任务结果";
        })
        .orTimeout(2, TimeUnit.SECONDS) // 超时抛TimeoutException
        .exceptionally(ex -> {
            if (ex instanceof TimeoutException) {
                System.out.println("任务超时，返回默认值");
                return "超时默认值";
            }
            return "其他异常";
        })
        .thenAccept(result -> {
            System.out.println("结果: " + result);
        }).join();
        
        // 方式2：超时返回默认值
        java.util.concurrent.CompletableFuture.supplyAsync(() -> {
            try {
                Thread.sleep(3000);
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
            return "慢任务结果";
        })
        .completeOnTimeout("默认值", 2, TimeUnit.SECONDS)
        .thenAccept(result -> {
            System.out.println("结果: " + result);
        }).join();
    }
    
    /**
     * 批量任务分批处理
     */
    public static void testBatchProcessing() {
        System.out.println("\n=== 16. 批量任务分批处理示例 ===");
        
        ExecutorService ioPool = createIoPool();
        
        // 100个用户ID，分5批处理，每批20个
        List<Long> userIds = new ArrayList<>();
        for (long i = 1; i <= 100; i++) {
            userIds.add(i);
        }
        
        int batchSize = 20;
        List<java.util.concurrent.CompletableFuture<List<String>>> futures = new ArrayList<>();
        
        // 分批处理
        for (int i = 0; i < userIds.size(); i += batchSize) {
            int end = Math.min(i + batchSize, userIds.size());
            List<Long> batch = userIds.subList(i, end);
            
            java.util.concurrent.CompletableFuture<List<String>> future =
                java.util.concurrent.CompletableFuture.supplyAsync(() -> {
                    return batchQueryUsers(batch);
                }, ioPool);
            
            futures.add(future);
        }
        
        // 等待所有批次完成
        List<String> allUsers = futures.stream()
            .map(java.util.concurrent.CompletableFuture::join)
            .flatMap(List::stream)
            .collect(Collectors.toList());
        
        System.out.println("批量查询完成，共查询用户数: " + allUsers.size());
        
        ioPool.shutdown();
    }
    
    /**
     * 辅助方法：模拟查询用户
     */
    private static java.util.concurrent.CompletableFuture<String> getUserAsync(Long userId) {
        return java.util.concurrent.CompletableFuture.supplyAsync(() -> {
            try {
                Thread.sleep(100);
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
            return "用户" + userId;
        });
    }

    /**
     * 辅助方法：模拟查询订单
     */
    private static java.util.concurrent.CompletableFuture<List<String>> getOrdersAsync(String user) {
        return java.util.concurrent.CompletableFuture.supplyAsync(() -> {
            try {
                Thread.sleep(150);
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
            return List.of("订单1", "订单2", "订单3");
        });
    }
    
    /**
     * 辅助方法：批量查询用户
     */
    private static List<String> batchQueryUsers(List<Long> userIds) {
        try {
            Thread.sleep(200); // 模拟批量查询耗时
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
        return userIds.stream()
            .map(id -> "用户" + id)
            .collect(Collectors.toList());
    }
    
    /**
     * 主方法：运行所有示例
     */
    public static void main(String[] args) throws ExecutionException, InterruptedException {
        System.out.println("========== CompletableFuture异步编程示例 ==========\n");
        
        // 一、4种创建方式
        testRunAsync();
        testSupplyAsync();
        testCompletedFuture();
        testManualCreate().thenAccept(result -> {
            System.out.println("手动创建结果: " + result);
        });
        
        // 等待异步任务完成
        Thread.sleep(500);
        
        // 二、链式调用
        testThenApply();
        testThenCompose();
        testThenCombine();
        
        Thread.sleep(1000);
        
        // 三、多任务组合
        testAllOf();
        testAnyOf();
        
        Thread.sleep(500);
        
        // 四、异常处理
        testExceptionally();
        testHandle();
        testWhenComplete();
        
        Thread.sleep(500);
        
        // 五、线程池配置
        testCustomThreadPool();
        
        // 六、实战案例
        testOrderDetailParallel();
        
        // 七、性能优化
        testTimeout();
        testBatchProcessing();
        
        System.out.println("\n========== 所有示例执行完成 ==========");
    }
}
