package com.qf;

import javax.imageio.ImageIO;
import java.awt.image.BufferedImage;
import java.io.IOException;

/**
 *
 * 地面类：实现地面的行为（运动）
 *
 */
public class Ground {
    public BufferedImage img;
    public int x; //地面的x坐标
    public int y; //地面的y坐标
    public Ground() {
        try {
            x = 0; //给x初始化为0
            y = 500; //给y初始化为500
            img = ImageIO.read(getClass().getResource("ground.png"));
        } catch (IOException e) {
            System.out.println("地面图片没有找到");
        }
    }
    public void step() {
        x--;
        if (x == -100) {
            x = 0;
        }
    }
}
