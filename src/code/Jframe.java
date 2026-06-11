package code;

import javax.imageio.ImageIO;
import javax.swing.*;
import java.awt.*;
import java.awt.event.WindowAdapter;
import java.awt.event.WindowEvent;
import java.awt.image.BufferedImage;
import java.io.File;
import java.io.IOException;

public class Jframe extends JFrame {
    /**图片路径*/
    String path = System.getProperty("user.dir") + File.separator + "src" + File.separator + "resource" + File.separator;

    /**获取屏幕宽度*/
    int width = Toolkit.getDefaultToolkit().getScreenSize().width;
    /**获取屏幕高度*/
    int height = Toolkit.getDefaultToolkit().getScreenSize().height;

    BufferedImage icon = null;      //创建图标变量
    FirstJpanel firstJpanel = new FirstJpanel();        //创建首页面板实例对象

    public Jframe() {

        //设置窗体属性
        setTitle("四顶棋");      //设置窗体标题
        setBounds((width - 965) / 2, (height - 755) / 2, 965, 755);      //设置窗体显示位置以及大小，保证显示在屏幕中心
        setResizable(false);        //设置窗体不可更改大小
        setDefaultCloseOperation(JFrame.DO_NOTHING_ON_CLOSE);       //设置窗体关闭按钮需要自定义处理

        addWindowListener(new WindowAdapter() {
            @Override
            public void windowClosing(WindowEvent e) {
                cleanup();
                dispose();
                System.exit(0);
            }
        });

        //设置图标
        try {
            icon = ImageIO.read(new File(path + "image/icon.png"));
        } catch (IOException e) {
            e.printStackTrace();
            System.out.println("图片未找到");
        }

        setIconImage(icon);     //设置图标
        add(firstJpanel);       //向窗体中加入首页面板
    }

    private void cleanup() {
        if (firstJpanel != null) {
            firstJpanel.cleanup();
        }
    }
}
