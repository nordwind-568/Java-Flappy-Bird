package com.qf;

import javax.swing.*;

/**
 *
 * 游戏开始类
 *
 */
public class StartGame {
    public static void main(String[] args) { //程序运行的入口
        JFrame frame = new JFrame("飞翔的小小鸟~"); //创建窗口对象
        frame.setSize(400, 670); //设置窗口的宽和高
        frame.setLocationRelativeTo(null); //让窗口居中显示
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE); //当窗口关闭的时候，就退出程序
        BirdGame game = new BirdGame(); //创建BirdGame对象
        frame.add(game); //将BirdGame对象添加进窗口里
        frame.setVisible(true); //让窗口可视化
        game.action(); //调用BirdGame类中的action方法，实现动态绘制
    }
}
