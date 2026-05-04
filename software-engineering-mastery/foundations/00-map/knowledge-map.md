# 软件开发基础知识体系地图

## 1. 目标

这张地图回答：

> 成为顶尖软件开发者，需要长期精进哪些基础？它们之间如何连接？每一块最推荐用什么资料入门和深挖？

这里的“基础”不是 Java 语法基础，而是：

```text
程序如何表达
程序如何运行
系统如何协作
故障如何发生
工程如何长期演进
```

## 2. 总图

```mermaid
flowchart TD
    B[编程语言与抽象] --> C[数据结构与算法]
    C --> D[计算机组成原理]
    D --> E[操作系统]

    E --> F[网络]
    E --> G[数据库与存储]
    E --> H[并发与并行]

    H --> I[运行时与 JVM]
    D --> I
    B --> I

    F --> J[分布式系统]
    G --> J
    H --> J

    J --> K[软件工程与架构]
    I --> K
    G --> K
    F --> K

    K --> L[性能工程]
    E --> L
    D --> L
    I --> L

    K --> M[安全基础]
    F --> M
    B --> M

    L --> N[领域系统能力]
    M --> N
    K --> N

    T1[数学与逻辑] -.贯穿.-> B
    T1 -.贯穿.-> C
    T1 -.贯穿.-> G
    T1 -.贯穿.-> H
    T2[实验方法] -.贯穿.-> E
    T2 -.贯穿.-> I
    T2 -.贯穿.-> L
    T3[复盘方法] -.贯穿.-> K
    T4[英文资料阅读] -.贯穿.-> B
    T4 -.贯穿.-> J
```

## 3. 层次关系

```mermaid
flowchart LR
    subgraph Tools[贯穿工具]
        T1[数学与逻辑]
        T2[实验方法]
        T3[复盘方法]
        T4[英文资料阅读]
    end

    subgraph Foundation[第一层：基础模型]
        A2[编程语言与抽象]
        A3[数据结构与算法]
        A4[计算机组成原理]
    end

    subgraph Runtime[第二层：程序运行]
        B1[操作系统]
        B2[并发与并行]
        B3[运行时与 JVM]
    end

    subgraph Systems[第三层：系统协作]
        C1[网络]
        C2[数据库与存储]
        C3[分布式系统]
    end

    subgraph Engineering[第四层：长期工程]
        D1[软件工程与架构]
        D2[性能工程]
        D3[安全基础]
        D4[领域系统能力]
    end

    Tools -.支撑.-> Foundation
    Tools -.支撑.-> Runtime
    Tools -.支撑.-> Systems
    Tools -.支撑.-> Engineering
    Foundation --> Runtime --> Systems --> Engineering
```

## 4. 学习方式

每个知识点都按同一套方法学习：

```text
1. 最小定义：它是什么？
2. 问题来源：它为了解决什么问题？
3. 底层模型：它依赖什么更底层概念？
4. 不变量：什么规则必须永远成立？
5. 工程对照：它在主力语言、运行时、框架和真实系统中如何体现？
6. 经验校准：我过去的理解哪里可能是错的？
7. 实验验证：用什么小实验证明？
8. 复盘沉淀：修正后的理解是什么？
```

## 5. 基础模块与推荐资料

### 5.1 数学与逻辑

定位：贯穿工具，不作为第一轮独立主线。

它的作用不是让你先系统学习完整大学数学，而是训练软件开发中需要的严谨表达、推理和判断能力。第一轮只学软件工程够用的部分，并穿插在编程语言、数据结构、数据库、并发等模块里。

核心主题：命题逻辑、集合、关系、函数、递归、归纳、图、概率基础、复杂度、不变量。

暂不深学：微积分、高级线性代数、抽象代数、数理逻辑深水区、完整概率论教材、信息论。

推荐资料：

- 主资料：MIT Mathematics for Computer Science，选择性学习离散数学、图、概率和证明相关章节。
- 辅助：离散数学教材任选一本，只用于查概念，不做完整刷题路线。

验收：

- 能用集合、关系、函数描述一个业务模型或程序模型。
- 能用不变量说明循环、并发流程或状态机为什么正确。
- 能解释复杂度，不只会说 O(n)。
- 能画出系统依赖图或状态转移图，并说明节点和边的含义。

### 5.2 编程语言与抽象

定位：理解程序如何表达问题，以及抽象如何控制复杂度。

核心主题：表达式、函数、作用域、递归、闭包、类型、模块、面向对象、多态、泛型、异常、解释器。

推荐资料：

- 主资料：[Berkeley CS61A](https://www2.eecs.berkeley.edu/Courses/CS61A)。
- Java 对照：[Java Language Specification, Java SE 21](https://docs.oracle.com/javase/specs/jls/se21/html/index.html)。

验收：

- 能解释抽象边界为什么这样划分。
- 能说明 Java 的类、接口、泛型、异常分别解决什么问题，带来什么代价。

### 5.3 数据结构与算法

定位：理解数据组织方式、操作成本和复杂度。

核心主题：数组、链表、栈、队列、哈希表、堆、树、B+ 树、图、排序、查找、递归、动态规划。

推荐资料：

- 主资料：[Berkeley CS61B](https://www2.eecs.berkeley.edu/Courses/CS61B/)。
- 辅助：[Princeton Algorithms, Part I](https://www.coursera.org/learn/algorithms-part1)。

验收：

- 能解释 HashMap、PriorityQueue、TreeMap、数据库索引分别依赖什么结构。
- 能在业务场景里选择合适的数据结构，而不是只会刷题。

### 5.4 计算机组成原理

定位：理解程序如何变成机器执行，以及性能为什么受硬件影响。

核心主题：二进制、整数和浮点数、指令、寄存器、栈、CPU、Cache、内存层级、链接、虚拟地址。

推荐资料：

- 主资料：[Computer Systems: A Programmer's Perspective](https://www.pearson.com/en-us/subject-catalog/p/computer-systems-a-programmers-perspective/P200000003479/9780138105396)。
- 实践补充：[Nand2Tetris](https://www.nand2tetris.org/)。

验收：

- 能解释为什么内存访问、缓存命中、分支、对象布局会影响 Java 程序性能。
- 能把“代码慢”向下追到 CPU、内存、缓存和指令层。

### 5.5 操作系统

定位：理解程序运行的环境：进程、线程、内存、文件、IO 和系统调用。

核心主题：进程、线程、调度、上下文切换、虚拟内存、系统调用、文件系统、IO、锁、epoll、用户态 / 内核态。

推荐资料：

- 主资料：[OSTEP: Operating Systems: Three Easy Pieces](https://pages.cs.wisc.edu/~remzi/OSTEP/)。
- 深入实验：MIT 6.S081 Operating System Engineering。

验收：

- 能解释 Java 线程和 OS 线程的关系。
- 能解释一个阻塞请求到底可能阻塞在哪里。
- 能用 `top`、`ps`、`strace`、`jstack` 建立 OS 到 JVM 的联系。

### 5.6 网络

定位：理解机器之间如何通信，以及请求链路为什么会慢、断、重试、超时。

核心主题：TCP/IP、UDP、DNS、HTTP、TLS、socket、连接池、Keep-Alive、超时、重试、拥塞控制、负载均衡。

推荐资料：

- 主资料：[Computer Networking: A Top-Down Approach](https://www.pearson.com/en-us/subject-catalog/p/computer-networking/P200000013385)。

验收：

- 能画出一次 HTTPS 请求从客户端到服务端的链路。
- 能解释连接池、超时、重试为什么会放大故障。
- 能用抓包或日志证明自己的判断。

### 5.7 数据库与存储

定位：理解业务系统中正确性、查询性能、事务和持久化的基础。

核心主题：关系模型、SQL、索引、B+ 树、事务、ACID、隔离级别、锁、MVCC、WAL、redo / undo、执行计划、恢复。

推荐资料：

- 主资料：[CMU 15-445/645 Database Systems](https://www.csd.cs.cmu.edu/course/15445/s25)。
- 系统视角：[Designing Data-Intensive Applications](https://dataintensive.net/)。

验收：

- 能解释一条 SQL 如何被执行。
- 能解释事务、锁、MVCC、索引和慢查询之间的关系。
- 能设计实验复现锁等待、死锁、慢 SQL。

### 5.8 并发与并行

定位：理解多个执行流同时运行时，如何保证正确性和性能。

核心主题：线程、锁、原子性、可见性、有序性、内存模型、happens-before、CAS、队列、线程池、死锁、饥饿、反压。

推荐资料：

- 主资料：OSTEP 的 concurrency 部分。
- Java 对照：Java Language Specification 中线程与内存模型相关章节。
- 实践：用 Java 写可见性、竞态、死锁、线程池耗尽实验。

验收：

- 能判断一段代码在并发下是否会错。
- 能解释错在哪里，以及如何证明修正后是正确的。

### 5.9 运行时与 JVM

定位：理解 Java 代码如何被加载、执行、优化、分配内存和回收。

核心主题：class 文件、类加载、字节码、栈帧、堆、对象布局、JIT、GC、safepoint、monitor、JFR、GC 日志。

推荐资料：

- 主资料：[Java Virtual Machine Specification, Java SE 21](https://docs.oracle.com/javase/specs/jvms/se21/html/index.html)。
- 工具资料：JDK 官方工具文档、JFR、GC 日志。

验收：

- 能解释一个 Java 方法调用在 JVM 中经过什么。
- 能用 GC 日志、JFR、jstack、jmap 分析一个真实问题。

### 5.10 分布式系统

定位：理解多机器协作时，网络不可靠、时间不可靠、部分失败是常态。

核心主题：RPC、超时、重试、幂等、一致性、可用性、复制、分片、共识、Raft、消息队列、最终一致性、补偿、对账。

推荐资料：

- 主资料：[MIT 6.5840 Distributed Systems](https://pdos.csail.mit.edu/6.5840/)。
- 工程视角：[Designing Data-Intensive Applications](https://dataintensive.net/)。

验收：

- 能解释为什么分布式系统不能像单机事务一样思考。
- 能解释超时、重试、幂等、补偿和对账之间的关系。

### 5.11 软件工程与架构

定位：理解如何让系统长期可维护、可测试、可演进。

核心主题：模块化、接口设计、测试、重构、代码审查、构建、CI/CD、日志、指标、tracing、ADR、架构取舍。

推荐资料：

- 主资料：[Software Engineering at Google](https://abseil.io/resources/swe-book)。
- 补充：[Google SRE Books](https://sre.google/books/)。

验收：

- 能把一个技术方案写成 ADR。
- 能说明一个系统如何被测试、观测、演进和恢复。

### 5.12 安全基础

定位：理解软件系统如何被滥用、攻击，以及如何建立基本防线。

核心主题：认证、授权、会话、输入验证、加密基础、TLS、常见 Web 漏洞、API 安全、权限边界。

推荐资料：

- 主资料：[OWASP Web Security Testing Guide](https://owasp.org/www-project-web-security-testing-guide/)。

验收：

- 能识别认证、授权、输入验证、敏感信息泄露等基础风险。
- 能把安全检查纳入设计和测试，而不是上线后补。

### 5.13 性能工程

定位：理解如何用数据定位瓶颈，而不是凭感觉优化。

核心主题：延迟、吞吐、QPS、P95 / P99、CPU、内存、IO、GC、火焰图、profiling、压测、容量估算。

推荐资料：

- 主资料：Brendan Gregg 的 Systems Performance。
- 实践资料：Linux `perf`、async-profiler、JFR、GC 日志。

验收：

- 能对一个慢接口建立证据链。
- 能区分 CPU、锁、IO、GC、数据库、网络导致的慢。

## 6. 推荐学习顺序

```mermaid
flowchart TD
    S0[阶段 0：建立地图与学习方法] --> S1[阶段 1：编程语言与抽象]
    S1 --> S2[阶段 2：数据结构与算法]
    S2 --> S3[阶段 3：计算机组成原理]
    S3 --> S4[阶段 4：操作系统]
    S4 --> S5[阶段 5：网络]
    S4 --> S6[阶段 6：数据库与存储]
    S4 --> S7[阶段 7：并发与并行]
    S7 --> S8[阶段 8：JVM 与运行时]
    S5 --> S9[阶段 9：分布式系统]
    S6 --> S9
    S8 --> S10[阶段 10：软件工程、性能、安全]
    S9 --> S10

    T1[数学与逻辑] -.穿插学习.-> S1
    T1 -.穿插学习.-> S2
    T1 -.穿插学习.-> S6
    T1 -.穿插学习.-> S7
    T2[实验方法] -.穿插学习.-> S3
    T2 -.穿插学习.-> S4
    T2 -.穿插学习.-> S8
    T3[复盘方法] -.贯穿.-> S0
    T3 -.贯穿.-> S10
```

## 7. 第一轮目标

第一轮不是学完全部内容，而是建立骨架。

目标：

```text
每个模块先建立最小模型
每个模块至少完成 1 个实验
每个模块写 1 篇复盘
每个模块都要对照已有工程经验
```

第一轮完成标准：

- 能画出整张知识依赖图。
- 能解释每个模块解决什么问题。
- 能说明每个模块和真实工程实践的关系。
- 能指出自己过去经验中的至少 10 个旧理解偏差。

## 8. 资料使用原则

- 每个模块只选 1 个主资料，避免资料过载。
- 主资料要系统，不追求短视频速成。
- 辅助资料只在主资料卡住时使用。
- 学习输出必须是图、实验、复盘或代码，不是“看完”。
