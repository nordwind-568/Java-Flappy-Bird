package com.qf;

import javax.imageio.ImageIO;
import java.awt.image.BufferedImage;
import java.io.IOException;
import java.util.Random;

/**
 *
 * 管道类：实现管道的行为
 *
 */

public class Column {
    public BufferedImage cImage; //用来存放管道图片
    public int x; //管道横坐标
    public int y; //管道纵坐标
    public int width; // 管道的宽度
    public int height; // 管道的高度
    public int distance = 270; //两根管道之间的距离
    public Random rand = new Random(); // 创建随机数类的对象
    public Column(int x, int y, int width, int height) {
        this.x = x;
    }
    public static int count = 0; //用来计数
    public Column() {
        try {
            cImage = ImageIO.read(getClass().getResource("column.png")); //获得管道图片的相应属性
            width = cImage.getWidth();
            height = cImage.getHeight();
            x = 450 + count * distance;
            y = rand.nextInt(300) + 100 - height / 2;
        } catch (IOException e) {
            System.out.println("管道图片没有找到");
        }
        count++;
    }
    public void step() { // 实现管道的循环出现（重置x）
        x--; // 管道向左移动
        if (x == -width / 2) { // 当管道的图片的一半已经移出游戏窗口的时候
            x = x + 2 * distance; // 将管道的x进行重置
            y = rand.nextInt(300) + 100 - height / 2; // 随机y--->随机管道空间
        }
    }
}
