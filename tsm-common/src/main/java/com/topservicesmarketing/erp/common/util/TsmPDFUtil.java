package com.topservicesmarketing.erp.common.util;

import com.lowagie.text.DocumentException;
import com.lowagie.text.pdf.BaseFont;
import org.xhtmlrenderer.pdf.ITextRenderer;

import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.nio.file.Files;

import static java.nio.file.StandardCopyOption.REPLACE_EXISTING;

/**
 * Created by Tree.Yip on 06/09/2023 16:22:18.
 */
public class TsmPDFUtil {

    public static synchronized boolean fromXHTML(String in, String path) throws IOException, DocumentException {
        ITextRenderer renderer = new ITextRenderer();
        /*renderer.getSharedContext().setDPI(600);*/
        File hiragino = new File(System.getProperty("java.io.tmpdir") + File.separator + "Hiragino Sans GB W3.ttf");
        if (!hiragino.exists()) {
            Files.copy(TsmPDFUtil.class.getResourceAsStream("/Hiragino Sans GB W3.ttf"), hiragino.toPath(), REPLACE_EXISTING);
        }
        renderer.getFontResolver().addFont(hiragino.getPath(), BaseFont.IDENTITY_H, BaseFont.EMBEDDED);
        in = in.trim().replaceAll("&lt;","<").replaceAll( "&gt;",">").replaceAll("<br/>","\n|\r\n|\r" )
                .replaceAll("&nbsp;"," ").replaceAll(":",":");

//        File boingbold = new File(System.getProperty("java.io.tmpdir") + File.separator + "Boing-Bold.ttf");
//        if (!boingbold.exists()) {
//            Files.copy(TsmPDFUtil.class.getResourceAsStream("/Boing-Bold.ttf"), boingbold.toPath(), REPLACE_EXISTING);
//        }
//        renderer.getFontResolver().addFont(boingbold.getPath(), BaseFont.IDENTITY_H, BaseFont.EMBEDDED);
     /*  //傳入html的url
       String url = new File(in).toURI().toURL().toString();
        renderer.setDocument(url);*/
       //直接傳入整個頁面的内容
        renderer.setDocumentFromString(in);
        renderer.layout();

        try {
            FileOutputStream fos = new FileOutputStream(path);
            renderer.createPDF(fos);
            fos.close();
        } catch (DocumentException e) {
            e.printStackTrace();
            return false;
        } catch (IOException e) {
            e.printStackTrace();
            return false;
        }

        return true;
    }
}
