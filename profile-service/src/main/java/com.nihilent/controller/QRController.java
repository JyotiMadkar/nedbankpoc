package com.nihilent.controller;

import com.google.zxing.*;
import com.google.zxing.client.j2se.BufferedImageLuminanceSource;
import com.google.zxing.client.j2se.MatrixToImageWriter;
import com.google.zxing.common.BitMatrix;
import com.google.zxing.common.HybridBinarizer;
import com.google.zxing.qrcode.QRCodeWriter;

import javax.imageio.ImageIO;
import java.awt.image.BufferedImage;
import java.io.File;
import java.io.IOException;
import java.nio.file.Path;

public class QRController {
    public static void main(String[] args) {
        String data = "https://group.nedbank.co.za/";
        String filePath = "QRCode.png";
        int width = 300;
        int height = 300;

        QRCodeWriter qrCodeWriter = new QRCodeWriter();
        try {
            BitMatrix bitMatrix = qrCodeWriter.encode(data, BarcodeFormat.QR_CODE, width, height);
            Path path = new File(filePath).toPath();
            MatrixToImageWriter.writeToFile(bitMatrix, "PNG", path.toFile());
            System.out.println("QR Code generated at: " + filePath);
            qrCodeReader();
        } catch (WriterException | IOException e) {
            e.printStackTrace();
        }
    }
    public static void qrCodeReader(){
        try {
            File file = new File("QRCode.png");
            BufferedImage bufferedImage = ImageIO.read(file);

            LuminanceSource source = new BufferedImageLuminanceSource(bufferedImage);
            BinaryBitmap bitmap = new BinaryBitmap(new HybridBinarizer(source));

            Result result = new MultiFormatReader().decode(bitmap);
            System.out.println("QR Code Data: " + result.getText());
        } catch (IOException | NotFoundException e) {
            e.printStackTrace();
        }
    }
}
