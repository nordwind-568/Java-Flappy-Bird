package com.qf;

import javax.imageio.ImageIO;
import javax.swing.*;
import java.awt.*;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.awt.image.BufferedImage;
import java.io.IOException;

/**
 *
 * 游戏类
 *
 */
public class BirdGame extends JPanel {
    public BufferedImage bg; //ButteredImage图片的缓冲区，在正式显示图片之前，对图片做的一系列动作（获得宽，高）
    public BufferedImage start; //创建获取开始图片的属性
    public BufferedImage gameover; //创建发获取结束图片的属性
    public Ground ground;
    public Bird bird;
    public Column columns[];
    public int score = 0;
    public int state; //总状态
    public static final int START = 0; //游戏开始状态
    public static final int RUNNING = 1; //游戏运行状态
    public static final int GAMEOVER = 2; //游戏结束状态

    public BirdGame() {
        try {
            state = START; //将state初始状态设为游戏开始状态
            ground = new Ground(); //创建地面类的对象，对象调用构造方法，给构造方法里的属性初始化
            bird = new Bird(); //创建小鸟类的对象，对象调用构造方法，给构造方法里的属性初始化
            columns = new Column[2]; //声明管道类的数组长度为2
            columns[0] = new Column(); //调用构造方法，给x初始化 = 450 count++ = 1
            columns[1] = new Column(); //调用管道类的构造方法，给x初始化 = 450 + 270
            bg = ImageIO.read(getClass().getResource("bg.png")); //获得背景图片的相应属性，赋值给bg
            start = ImageIO.read(getClass().getResource("start.png")); //获得开始图片的属性，赋值给start
            gameover = ImageIO.read(getClass().getResource("gameover.png")); //获得结束图片的相应属性，赋值给gameover
        } catch (IOException e) {
            System.out.println("图片没有找到");
        }
    }
    @Override
    public void paint(Graphics g) {
        super.paint(g);
        g.drawImage(bg, 0, 0, null); //绘制背景图片 --》红色的纸
        g.drawImage(ground.img, ground.x, ground.y, null); //绘制地面图片 --》放了一小块绿色的纸
        g.drawImage(bird.image, bird.x, bird.y, null); //绘制小鸟图片 --》画了一个小鸟
        switch (state) {
            case START:
                g.drawImage(start, 0, 0, null); //绘制开始图片 --》透明纸
                break;
            case RUNNING:
                g.drawImage(columns[0].cImage, columns[0].x, columns[0].y, null); //绘制第一根管道的图片
                g.drawImage(columns[1].cImage, columns[1].x, columns[1].y, null); //绘制第二根管道的图片
                break;
            case GAMEOVER:
                g.drawImage(gameover, 0, 0, null); //绘制结束图片
                break;
        }
        getScore(g);
    }
    public void getScore(Graphics g) {
        Font font = new Font(Font.SERIF, Font.ITALIC, 50); //创建字体对象
        g.setFont(font); //获得当前字体
        g.setColor(Color.WHITE); //设置字体的颜色为白色
        g.drawString(score+"", 60, 60); //画分数
    }
    public void action() { //动态绘制
        this.addMouseListener(new BirdMouseListener()); //给面板对象添加鼠标监听器
        while (true) {
            ground.step(); //调用地面运动的方法
            bird.fly(); //实现让小鸟飞
            switch (state) {
                case START:
                    ground.step(); //调用地面运动的方法
                    bird.fly(); //实现让小鸟飞
                    break;
                case RUNNING:
                    if (isHitGround()) {
                        state = GAMEOVER;
                        break;
                    }
                    ground.step(); //调用地面运动的方法
                    bird.fly(); //实现让小鸟飞
                    bird.yChange();
                    // columns[0].step();
                    // columns[1].step();
                    for (int i = 0; i < columns.length; i++) {
                        Column column = columns[i];
                        column.step();
                        if (isHitColumn(column)) {
                            state = GAMEOVER;
                            break;
                        }
                        if (bird.x == column.x + column.width) {
                            score++;
                        }
                    }
                    break;
                case GAMEOVER:
                    state = START;
                    bird = new Bird(); // 重新生成一只满血小鸟
                    Column.count = 0;  // 【关键】重置管道生成计数器
                    columns[0] = new Column(); // 重新生成第一根管道
                    columns[1] = new Column();
                    bird.x = 120; //初始化小鸟的x
                    bird.y = 220; //初始化小鸟的y
                    score = 0;
                    break;
            }
            repaint(); // 刷新
            try {
                Thread.sleep(100/6);
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        }
    }
    // 游戏规则一：小鸟碰撞地面
    public boolean isHitGround()  {
        if (bird.y + bird.height > 500) {
            return true; //如果小鸟碰撞到了地面
        } else {
            return false; //没有碰撞地面
        }
    }
    // 游戏规则二：小鸟碰撞管道
    public boolean isHitColumn(Column column) {
        //水平方向上
        if (bird.x + bird.width > column.x && bird.x < column.x + column.width) {
            //竖直方向上
            if(bird.y < column.y + column.height / 2 - 72 || bird.y + bird.height > column.y + column.height / 2 + 72) {
                return true;
            }
        } else {
            return false; //不满足水平方向上撞击管道的条件
        }
        return false;
    }
    class BirdMouseListener extends MouseAdapter { //内部类监听鼠标按压事件
        @Override
        public void mousePressed(MouseEvent e) {
            super.mousePressed(e);
            switch (state) {
                case START: //游戏开始状态
                    state = RUNNING; //鼠标点击，游戏进入运行状态
                    break;
                case RUNNING: //游戏运行状态
                    bird.up(); //在运行状态里给小鸟一个初始上抛速度
                    break;
                case GAMEOVER: //游戏结束状态
                    state = START; //鼠标点击，游戏进入开始状态
                    bird.x = 120;
                    bird.y = 220;
                    bird.speed = 0;
                    Column.count = 0;
                    columns[0] = new Column();
                    columns[1] = new Column();
                    score = 0; //分数初始化
                    break;
            }
        }
    }
}
