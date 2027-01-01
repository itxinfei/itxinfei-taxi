package com.itxinfei.taxi.common.util;

import org.apache.commons.codec.digest.DigestUtils;
import org.apache.commons.lang3.StringUtils;

/**
 * @author itxinfei（心飞为你飞）
 */
public class Sha1Util {

    private static final org.slf4j.Logger log = org.slf4j.LoggerFactory.getLogger(Sha1Util.class);

    /**
     * 将输入源 转换成 密文
     * @param src
     * @return
     */
    public static String encode(String src) {
        if (StringUtils.isEmpty(src)) {
            return null;
        } else {
            return DigestUtils.sha1Hex(src);

        }
    }
    
    public static void main(String[] args) {
        log.info("{}", encode("我"));
	}
}
