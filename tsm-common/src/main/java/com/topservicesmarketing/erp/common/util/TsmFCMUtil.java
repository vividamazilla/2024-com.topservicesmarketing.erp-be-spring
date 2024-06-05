package com.topservicesmarketing.erp.common.util;

import com.alibaba.fastjson.JSONObject;
import com.google.auth.oauth2.GoogleCredentials;
import com.google.firebase.FirebaseApp;
import com.google.firebase.FirebaseOptions;
import com.google.firebase.messaging.*;

import java.io.*;
import java.net.HttpURLConnection;
import java.net.URL;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;


/**
 * FCM消息推送工具类  当前依赖版本 6.5.0
 * @Author HongyiZhou
 * @Document https://firebase.google.com/docs/cloud-messaging/migrate-v1?hl=zh-cn#java_1
 * @Document https://www.jianshu.com/p/27bcfa43314f
 *
 * 如果使用 9.2.0依赖版本则按如下格式构建Message
 * Notification notification = Notification.builder()
 *                              .setBody(body)
 *                              .setTitle(title)
 *                              .build();
 */
public class TsmFCMUtil {

    private static String CLIENT_ID ="1081604779310-s3v433f124mtvdul7f32bofrlhlspe4q.apps.googleusercontent.com";
    private static String CLIENT_SECRET = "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";
    private static String REFRESH_TOKEN = "1//0eCqULrA8_qiACgYIARAAGA4SNwF-L9Ir6mXmoNjBymrMhbhi2r-2OqukoNKKk5onxs3_xp3yO_gZEBn4PDKScjFJO9mEsPBB_zc";
    private static String SCOPE = "https://www.googleapis.com/auth/firebase.messaging";
    private static String GRANT_TYPE = "refresh_token";
    private static String REFRESH_TOKEN_URL = "https://www.googleapis.com/oauth2/v4/token";
    //FCM api接口地址 https://fcm.googleapis.com/v1/projects/<PROJECT NAME>/messages:send
    private static String SEND_MESSAGE_URL = "https://fcm.googleapis.com/v1/projects/ec-match-quarks-media/messages:send";

    //存放多个实例的Map
    private static Map<String, FirebaseApp> firebaseAppMap = new ConcurrentHashMap<>();
    //获取AndroidConfig.Builder对象
    private static com.google.firebase.messaging.AndroidConfig.Builder androidConfigBuilder= AndroidConfig.builder();
    //获取AndroidNotification.Builder对象
    private static AndroidNotification.Builder androidNotifyBuilder=AndroidNotification.builder();
    //应用名称 对应fcm项目名
    private static String APP_NAME = "EC Match - Quarks Media";
    //密钥路径 需根据项目更换
    private static String SECRET_PATH = "FCM/ec-match-quarks-media-firebase-adminsdk-t4icf-bf4962661d.json";
    //data路径
    private static String DATA_URL = "";

    /* === using http request === */
    /**
     * (Http方式)刷新Access Token
     * @return
     */
    public static StringBuffer refreshAccessToken() {
        try {

            /**
             * 创建消息json对象
             * {
             *   "client_id": "1081604779310-s3v433f124mtvdul7f32bofrlhlspe4q.apps.googleusercontent.com",
             *   "client_secret": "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",
             *   "refresh_token": "1//0eCqULrA8_qiACgYIARAAGA4SNwF-L9Ir6mXmoNjBymrMhbhi2r-2OqukoNKKk5onxs3_xp3yO_gZEBn4PDKScjFJO9mEsPBB_zc",
             *     "scope": "https://www.googleapis.com/auth/firebase.messaging",
             *   "grant_type": "refresh_token"
             * }
             */
            JSONObject jsonObject = new JSONObject();
            jsonObject.put("client_id",CLIENT_ID);
            jsonObject.put("client_secret",CLIENT_SECRET);
            jsonObject.put("refresh_token",REFRESH_TOKEN);
            jsonObject.put("scope",SCOPE);
            jsonObject.put("grant_type",GRANT_TYPE);

            /**
             * 创建URL链接
             */
            URL url = new URL(REFRESH_TOKEN_URL);
            HttpURLConnection connection = (HttpURLConnection) url.openConnection();
            connection.setRequestProperty("Content-Type", "application/json; UTF-8");
            connection.setRequestMethod("POST");
            connection.setDoOutput(true);
            connection.setDoInput(true);

            PrintWriter pw = new PrintWriter(new OutputStreamWriter(connection.getOutputStream()));
            pw.print(jsonObject);
            pw.flush();
            pw.close();
            //链接http
            connection.connect();

            //获取响应码
            int code = connection.getResponseCode();
            if (code == 200){
                //请求成功
                System.out.println("Refresh Token 成功");
            }else {
                //请求失败 错误反馈
                System.out.println("Refresh Token 失败");
            }
            //获取响应正文
            BufferedReader reader = null;
            StringBuffer resultBuffer = new StringBuffer();
            String tempLine = null;
            reader = new BufferedReader(new InputStreamReader(connection.getInputStream()));
            while ((tempLine = reader.readLine()) != null) {
                resultBuffer.append(tempLine);
            }
            reader.close();

            return resultBuffer;
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }

    /**
     * (Http方式)向特定设备发送消息
     * @param accessToken 权限码
     * @param devToken 设备token 表ecm_kUserDevToken
     * @param body 消息主题
     * @param title 消息标题
     * @return 请求结果
     */
    public static StringBuffer sendToSpecificDeviceHttp(String accessToken,String devToken,String body,String title) {
        try {

            /**
             * 创建消息json对象
             * (需要优化写法)
             * {
             *    "message":{
             *       "token":"c3XgZcuRRKe......ZyqdaFwlv585M",
             *       "notification":{
             *         "body":"hello!",
             *         "title":"EC Match Message"
             *       }
             *    }
             * }
             */
            JSONObject notificationJson = new JSONObject();
            notificationJson.put("body",body);
            notificationJson.put("title",title);

            JSONObject messageJson = new JSONObject();
            messageJson.put("token",devToken);
            messageJson.put("notification",notificationJson);

            JSONObject jsonObject = new JSONObject();
            jsonObject.put("message",messageJson);

            /**
             * 创建URL链接
             */
            URL url = new URL(SEND_MESSAGE_URL);
            HttpURLConnection connection = (HttpURLConnection) url.openConnection();
            connection.setRequestProperty("Authorization", "Bearer " + accessToken);
            connection.setRequestProperty("Content-Type", "application/json; UTF-8");
            connection.setRequestMethod("POST");
            connection.setDoOutput(true);
            connection.setDoInput(true);

            PrintWriter pw = new PrintWriter(new OutputStreamWriter(connection.getOutputStream()));
            pw.print(jsonObject);
            pw.flush();
            pw.close();
            //链接http
            connection.connect();

            //获取响应码
            int code = connection.getResponseCode();
            if (code == 200){
                //请求成功
                System.out.println("成功");
            }else {
                //请求失败 错误反馈
                System.out.println("失败");
            }
            //获取响应正文
            BufferedReader reader = null;
            StringBuffer resultBuffer = new StringBuffer();
            String tempLine = null;
            reader = new BufferedReader(new InputStreamReader(connection.getInputStream()));
            while ((tempLine = reader.readLine()) != null) {
                resultBuffer.append(tempLine);
            }
            reader.close();

            return resultBuffer;
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }

    /**
     * (Http方式)向主题发送消息
     * @param accessToken
     * @param topic
     * @param body
     * @param title
     * @return
     */
    public static StringBuffer sendToTopicHttp(String accessToken,String topic,String body,String title) {
        try {

            /**
             * 创建消息json对象
             * (需要优化写法)
             * {
             *     "message": {
             *         "topic": "news",  //必须是英文
             *         "notification": {
             *             "title": "Breaking News",
             *             "body": "New news story available."
             *         }
             *     }
             * }
             */
            JSONObject notificationJson = new JSONObject();
            notificationJson.put("body",body);
            notificationJson.put("title",title);

            JSONObject messageJson = new JSONObject();
            //topic必须是英文!!
            messageJson.put("topic",topic);
            messageJson.put("notification",notificationJson);

            JSONObject jsonObject = new JSONObject();
            jsonObject.put("message",messageJson);

            System.out.println(jsonObject);

            /**
             * 创建URL链接
             */
            URL url = new URL(SEND_MESSAGE_URL);
            HttpURLConnection connection = (HttpURLConnection) url.openConnection();
            connection.setRequestProperty("Authorization", "Bearer " + accessToken);
            connection.setRequestProperty("Content-Type", "application/json; UTF-8");
            connection.setRequestMethod("POST");
            connection.setDoOutput(true);
            connection.setDoInput(true);

            PrintWriter pw = new PrintWriter(new OutputStreamWriter(connection.getOutputStream()));
            pw.print(jsonObject);
            pw.flush();
            pw.close();
            //链接http
            connection.connect();

            //获取响应码
            int code = connection.getResponseCode();
            if (code == 200){
                //请求成功
                System.out.println("成功");
            }else {
                //请求失败 错误反馈
                System.out.println("失败");
            }
            //获取响应正文
            BufferedReader reader = null;
            StringBuffer resultBuffer = new StringBuffer();
            String tempLine = null;
            reader = new BufferedReader(new InputStreamReader(connection.getInputStream()));
            while ((tempLine = reader.readLine()) != null) {
                resultBuffer.append(tempLine);
            }
            reader.close();

            return resultBuffer;
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }

    /* === using Firebase Admin === */
    /**
     * 判断SDK是否初始化
     * @param appName
     * @return
     */
    private static boolean isInit(String appName) {
        return firebaseAppMap.get(appName) != null;
    }

    /**
     * 初始化SDK
     * @throws IOException
     */
    private static void initSDK(){
        try {
            InputStream serviceAccount = Thread.currentThread().getContextClassLoader().getResourceAsStream(SECRET_PATH);
            FirebaseOptions options = new FirebaseOptions.Builder()
                    .setCredentials(GoogleCredentials.fromStream(serviceAccount))
                    .setDatabaseUrl(DATA_URL).build();
            //初始化firebaseApp
            FirebaseApp firebaseApp = FirebaseApp.initializeApp(options);
            //存放
            firebaseAppMap.put(APP_NAME,firebaseApp);
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }

    /**
     * 单设备推送
     * @param token        設備token
     * @param title        推送题目
     * @param body         推送内容
     * @return
     */
    public static String sendToSpecificDevice(String token, String title, String body){
        try {
            if (firebaseAppMap.get(APP_NAME) == null){
                //初始化应用
                TsmFCMUtil.initSDK();
            }
            //获取实例
            FirebaseApp firebaseApp = firebaseAppMap.get(APP_NAME);
            //实例不存在的情况
            if(firebaseApp == null) {
                return "500 Fail to init FirebaseApp";
            }
            //构建消息
//            Notification notification = Notification.builder()
//                    .setBody(body)
//                    .setTitle(title)
//                    .setImage(image)
//                    .build();
            Message message = Message.builder()
//                    .setNotification(notification)
                    .setNotification(new Notification(title,body))
                    .setToken(token)
                    .build();
            //发送后，返回messageID
            FirebaseMessaging.getInstance(firebaseApp).sendAsync(message);
            return "200 Send To Specific Device Finished";
        }  catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

    /**
     * 单设备推送
     * @param token        設備token
     * @param title        推送题目
     * @param body         推送内容
     * @return
     */
    public static String sendToSpecificDevice(String token, String title, String body,HashMap<String,String> data){
        try {
            if (firebaseAppMap.get(APP_NAME) == null){
                //初始化应用
                TsmFCMUtil.initSDK();
            }
            //获取实例
            FirebaseApp firebaseApp = firebaseAppMap.get(APP_NAME);
            //实例不存在的情况
            if(firebaseApp == null) {
                return "500 Fail to init FirebaseApp";
            }
            //构建消息
//            Notification notification = Notification.builder()
//                    .setBody(body)
//                    .setTitle(title)
//                    .setImage(image)
//                    .build();
            Message message = Message.builder()
//                    .setNotification(notification)
                    .setNotification(new Notification(title,body))
                    .setToken(token)
                    .putAllData(data)
                    .build();
            //发送后，返回messageID
            FirebaseMessaging.getInstance(firebaseApp).sendAsync(message);
            return "200 Send To Specific Device Finished";
        }  catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

    /**
     * 按主题推送
     * @param topic        主题的名字
     * @param title        消息题目
     * @param body         消息体
     * @return
     */
    public static String sendToTopic(String topic, String title, String body) {
        try {
            if (firebaseAppMap.get(APP_NAME) == null){
                //初始化应用
                initSDK();
            }
            //获取实例
            FirebaseApp firebaseApp = firebaseAppMap.get(APP_NAME);
            //实例不存在的情况
            if(firebaseApp == null) {
                return "500 Fail to init FirebaseApp";
            }
            //构建消息
//            Notification notification = Notification.builder()
//                    .setBody(body)
//                    .setTitle(title)
//                    .setImage(image)
//                    .build();
            Message message = Message.builder()
//                    .setNotification(notification)
                    .setNotification(new Notification(title,body))
                    .setTopic(topic)
                    .build();
            //发送后，返回messageID
            FirebaseMessaging.getInstance(firebaseApp).sendAsync(message);
            return "200 Send To Topic Finished";
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

    /**
     * 给设备订阅主题
     * @param tokens      设备的token,最大1000个
     * @param topic       要添加的主题
     * @return
     */
    public static String subscribeTopic(List<String> tokens, String topic) {
        try {
            if (firebaseAppMap.get(APP_NAME) == null){
                //初始化应用
                initSDK();
            }
            //获取实例
            FirebaseApp firebaseApp = firebaseAppMap.get(APP_NAME);
            //实例不存在的情况
            if(firebaseApp == null) {
                return "500 Fail to init FirebaseApp";
            }
            //订阅，返回主题管理结果对象。
            FirebaseMessaging.getInstance(firebaseApp).subscribeToTopicAsync(tokens,topic);
            return "200 Subscribe To Topic Finished";
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

    /**
     * 给设备退订主题
     * @param tokens    设备的token,最大1000个
     * @param topic     退订主题
     */
    public static String unsubscribeTopic(List<String> tokens, String topic) {
        try {
            if (firebaseAppMap.get(APP_NAME) == null){
                //初始化应用
                initSDK();
            }
            //获取实例
            FirebaseApp firebaseApp = firebaseAppMap.get(APP_NAME);
            //实例不存在的情况
            if(firebaseApp == null) {
                return "500 Fail to init FirebaseApp";
            }
            //取消订阅，返回主题管理结果对象。
            FirebaseMessaging.getInstance(firebaseApp).unsubscribeFromTopicAsync(tokens,topic);
            return "200 Unsubscribe Topic Finished";
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }
}
