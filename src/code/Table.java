package code;

import java.io.*;
import java.io.UnsupportedEncodingException;
import java.net.URLDecoder;
import java.util.Arrays;

public class Table {
    /**图片路径*/
    public static String path = System.getProperty("user.dir") + File.separator + "src" + File.separator + "resource" + File.separator;

    private static final String TABLEFILE;

    static {
        try {
            TABLEFILE = URLDecoder.decode(path + "TABLEFILE.txt", "UTF-8");
        } catch (UnsupportedEncodingException e) {
            throw new RuntimeException(e);
        }
    }
    private static int scores[] = new int[3];       //只记录前三名

    //读取排行榜数据
    public static void readDate(){
        File f = new File(TABLEFILE);       //创建排行榜文件

        //若文件不存在，创建新文件
        if(!f.exists()){
            try{
                f.createNewFile();
            }catch (IOException e){
                e.printStackTrace();
            }
            return;
        }

        //读取排行榜文件，写入数组scores
        FileInputStream fis = null;
        InputStreamReader isr = null;
        BufferedReader br = null;
        try{
            fis = new FileInputStream(f);       //文件字节输入流
            isr = new InputStreamReader(fis);       //字节流转字符流
            br = new BufferedReader(isr);       //缓冲字符流
            String value = br.readLine();       //读取一行

            //如果读取到数据
            if(!(value == null || "".equals(value))){
                String vs[] = value.split(",");     //在数据后加“，”分割

                //如果数据不是三个，则排行榜数组置零
                if(vs.length < 3){
                    Arrays.fill(scores,0);
                }else{
                    for(int i = 0; i < 3; i++){
                        scores[i] = Integer.parseInt(vs[i]);
                    }
                }
            }
        }catch (FileNotFoundException e){
            e.printStackTrace();
        }catch (IOException e){
            e.printStackTrace();

            //依次关闭流
        }finally {
            try{
                br.close();
            }catch (IOException e){
                e.printStackTrace();
            }
            try {
                isr.close();
            }catch (IOException e){
                e.printStackTrace();
            }
            try {
                fis.close();
            }catch (IOException e){
                e.printStackTrace();
            }
        }
    }

    //将数组中的数据写入排行榜文件
    public static void writeDate(){
        String value = scores[0] + "," + scores[1] + "," + scores[2];       //拼接排行榜数组

        FileOutputStream fos = null;
        OutputStreamWriter osw = null;
        BufferedWriter bw = null;
        try{
            fos = new FileOutputStream(TABLEFILE);      //文件字节输出流
            osw = new OutputStreamWriter(fos);      //字节流转字符流
            bw = new BufferedWriter(osw);       //缓冲字符流
            bw.write(value);        //写入拼接后的字符串
            bw.flush();     //字符流刷新
        }catch (FileNotFoundException e){
            e.printStackTrace();
        }catch (IOException e){
            e.printStackTrace();

            //依次关闭流
        }finally {
            try{
                bw.close();
            }catch (IOException e){
                e.printStackTrace();
            }
            try {
                osw.close();
            }catch (IOException e){
                e.printStackTrace();
            }
            try{
                fos.close();
            }catch (IOException e){
                e.printStackTrace();
            }
        }
    }

    //向成绩数组添加新成绩
    public static void addDate(int scoure){
        int tmp[] = Arrays.copyOf(scores,4);        //创建长度为4的数组，用作排序
        tmp[3] = scoure;
        Arrays.sort(tmp);
        scores = Arrays.copyOfRange(tmp,1,4);       //将降序后的数组的后三个数据存入排行榜数组，代表前三名
    }

    //获取排行榜数组
    public static int[] getDate(){
        return scores;
    }
}
