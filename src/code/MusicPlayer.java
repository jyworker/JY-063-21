package code;

import javax.sound.sampled.*;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.UnsupportedEncodingException;

public class MusicPlayer implements Runnable {
    File file;
    Thread thread;
    boolean loopStart;
    volatile boolean running = true;
    /**图片路径*/
    String path = System.getProperty("user.dir") + File.separator + "src" + File.separator + "resource" + File.separator;

    //导入文件
    public MusicPlayer(String fileName, boolean loopStart) throws FileNotFoundException, UnsupportedEncodingException {
        this.loopStart = loopStart;
        System.out.println();
        file = new File(java.net.URLDecoder.decode(path + "music/" + fileName, "utf-8"));

        //如果文件不存在
        if (!file.exists()) {
            throw new FileNotFoundException(fileName + "未找到");
        }
    }

    //播放音乐
    public void run() {
        byte[] auBuffer = new byte[1024 * 128];
        while (running && loopStart) {
            AudioInputStream audioInputStream = null;
            SourceDataLine auline = null;

            try {
                audioInputStream = AudioSystem.getAudioInputStream(file);
                AudioFormat format = audioInputStream.getFormat();
                DataLine.Info info = new DataLine.Info(SourceDataLine.class, format);
                auline = (SourceDataLine) AudioSystem.getLine(info);
                auline.open(format);
                auline.start();

                int byteCount = 0;

                while (running && byteCount != -1) {
                    byteCount = audioInputStream.read(auBuffer, 0, auBuffer.length);

                    if (byteCount >= 0) {
                        auline.write(auBuffer, 0, byteCount);
                    }
                }
            } catch (IOException e) {
                e.printStackTrace();
            } catch (UnsupportedAudioFileException e) {
                e.printStackTrace();
            } catch (LineUnavailableException e) {
                e.printStackTrace();
            } finally {
                if (auline != null) {
                    try {
                        auline.drain();
                    } catch (Exception e) {
                    }
                    try {
                        auline.close();
                    } catch (Exception e) {
                    }
                }
                if (audioInputStream != null) {
                    try {
                        audioInputStream.close();
                    } catch (IOException e) {
                    }
                }
            }
        }
    }

    //播放线程
    public void play() {
        thread = new Thread(this);
        thread.start();
    }

    public void stop() {
        running = false;
        if (thread != null) {
            thread.interrupt();
            try {
                thread.join(1000);
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            }
        }
    }

    public boolean isPlaying() {
        return thread != null && thread.isAlive() && running;
    }
}