package com.itxinfei.taxi.common.util;

import org.apache.commons.codec.digest.DigestUtils;

public class Md5Util {

    private static final org.slf4j.Logger log = org.slf4j.LoggerFactory.getLogger(Md5Util.class);
	
	/**
	 * 生成32位md5
	 * @param src
	 * @return
	 */
	public static String getMd5(String src) {
		return DigestUtils.md5Hex(src);
	}
	
	public static void main(String[] args) {
		log.info("{}", getMd5("我"));
	}
}
