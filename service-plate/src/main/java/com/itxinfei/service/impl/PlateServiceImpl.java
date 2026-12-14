package com.itxinfei.service.impl;

import com.alibaba.fastjson2.JSON;
import com.itxinfei.enumtype.PlateColor;
import com.itxinfei.service.PlateService;
import com.itxinfei.util.FileUtil;
import com.itxinfei.util.PlateUtil;
import org.opencv.core.Core;
import org.opencv.core.Mat;
import org.springframework.stereotype.Service;
import org.springframework.util.StringUtils;

import java.net.URL;
import java.util.HashSet;
import java.util.Set;
import java.util.Vector;


@Service
public class PlateServiceImpl implements PlateService {


    static {
        loadNativeLibrary();
    }

    /**
     * 加载 OpenCV 原生库。
     *
     * <p>优先走 java.library.path 的标准加载方式；若失败，再回退到模块根目录的
     * opencv_java401.dll（开发态直接运行模块时生效）。这样打成可执行包后
     * 仍可用 -Djava.library.path 指定外置 DLL 目录。</p>
     */
    private static void loadNativeLibrary() {
        try {
            System.loadLibrary(Core.NATIVE_LIBRARY_NAME);
            return;
        } catch (UnsatisfiedLinkError ignored) {
            // 继续尝试按文件绝对路径加载
        }
        String[] candidates = {
                "opencv_java401.dll",
                "service-plate/opencv_java401.dll",
                "lib/opencv_java401.dll"
        };
        UnsatisfiedLinkError lastError = null;
        for (String candidate : candidates) {
            java.nio.file.Path path = java.nio.file.Paths.get(candidate).toAbsolutePath();
            if (!java.nio.file.Files.exists(path)) {
                continue;
            }
            try {
                System.load(path.toString());
                return;
            } catch (UnsatisfiedLinkError e) {
                lastError = e;
            }
        }
        throw new IllegalStateException(
                "OpenCV 原生库加载失败，请用 -Djava.library.path 指向 opencv_java401.dll 所在目录", lastError);
    }

    @Override
    public String discern(String url) {
        String imagePath = FileUtil.downloadImage(url);
        if(StringUtils.isEmpty(imagePath)){
            return "图片下载失败";
        }
        Vector<Mat> dst = new Vector<Mat>();
        PlateUtil.getPlateMat(imagePath, dst);

        Set<String> plates = new HashSet<>();
        dst.stream().forEach(inMat -> {
            PlateColor color = PlateUtil.getPlateColor(inMat, true);
            String plate = PlateUtil.charsSegment(inMat, color);
            plates.add("<" + plate + "," + color.desc + ">");
        });

        return JSON.toJSONString(plates);
    }

}

