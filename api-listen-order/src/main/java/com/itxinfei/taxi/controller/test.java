package com.itxinfei.taxi.controller;

public class test {
	private static final org.slf4j.Logger log = org.slf4j.LoggerFactory.getLogger(test.class);

	static void testJoin() {
	    Object o = new Object();

	    Thread t1 = new Thread(() -> {
	        synchronized (o) {
	            for (int i = 0; i < 10; i++) {
	                log.info("A" + i);
	                try {
	                    Thread.sleep(500);
	                    //TimeUnit.Milliseconds.sleep(500)
	                } catch (InterruptedException e) {
	                    log.error("线程休眠被中断", e);
	                }
	            }
	        }
	    });
	    Thread t2 = new Thread(() -> {
	        log.info("t2我启动了");
	        synchronized (o) {
	            log.info("t2我获取锁了");
	            try {
	                Thread.sleep(500);
	                t1.join();
	            } catch (InterruptedException e) {
	                log.error("等待线程结束被中断", e);
	            }
	            for (int i = 0; i < 10; i++) {
	                log.info("B" + i);
	                try {
	                    Thread.sleep(500);
	                    //TimeUnit.Milliseconds.sleep(500)
	                } catch (InterruptedException e) {
	                    log.error("线程休眠被中断", e);
	                }
	            }
	        }
	    });

	    t2.start();
//	    try {
//	        Thread.sleep(50);
//	    } catch (InterruptedException e) {
	    t1.start();
	}
	
	public static void main(String[] args) {
		testJoin();
	}
}
