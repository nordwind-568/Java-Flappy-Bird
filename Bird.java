package com.qf;

import javax.imageio.ImageIO;
import java.awt.image.BufferedImage;
import java.io.IOException;

/*
*
* 小鸟类：实现小鸟的行为
*
*/
public class Bird {
    public BufferedImage image; //用来存放当前图片
    public BufferedImage images[]; //创建BufferedImage类型的数组，用来存放八张图片
    public int x; //小鸟图片的x坐标
    public int y; //小鸟图片的y坐标
    public int width;
    public int height;
    public int index = 0;
    public double speed = 0; //小鸟的初始速度
    public double upspeed = 17; //鼠标点击小鸟的初始上抛速度
    public double t = 0.2; //初始末速度的运动时间
    public double g = 9.8; //重力加速度
    public double s = 0; //小鸟t时间上升的位移
    public Bird() {
        try {
            x = 120; //给x赋初值
            y = 220; //给y赋初值
            image = ImageIO.read(getClass().getResource("0.png"));
            width = image.getWidth(); // 获取小鸟图片的宽度
            height = image.getHeight();
            images = new BufferedImage[8]; //声明数组的长度为8
            for (int i = 0; i < images.length; i++) {
                images[i] = ImageIO.read(getClass().getResource(i+".png")); //循环获取八张图片的相应属性，赋值给images
            }
        } catch (IOException e) {
            System.out.println("没有找到小鸟图片");
        }
    }
    public void fly() { //实现小鸟飞行
        index++; //实现下标切换
        image = images[index / 10 % 8]; //将数组中的对象赋值给image，drawImage(bird.image, 120, 220, null)
    }
    public void up() { //鼠标点击给小鸟一个初始上抛速度
        speed = upspeed;
    }
    public void yChange() { //实现小鸟速度、位移、纵坐标的变化
        double v = speed;
        s = v * t - g * t * t / 2; //小鸟t时间运动的位移
        speed = v - g * t; //t时间小鸟的末速度
        y = y - (int)s; //小鸟的末位置的坐标
    }
}
