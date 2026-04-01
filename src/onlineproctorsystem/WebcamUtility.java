/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
// WebcamUtility.java
package onlineproctorsystem;
import com.github.sarxos.webcam.Webcam;
import com.github.sarxos.webcam.WebcamResolution;

import javax.imageio.ImageIO;
import java.awt.image.BufferedImage;
import java.io.File;
import java.io.IOException;

public class WebcamUtility {

    public static void captureImage(String studentName, int captureIndex) {
        Webcam webcam = null;
        try {
            webcam = Webcam.getDefault();
            if (webcam != null) {
                webcam.setViewSize(WebcamResolution.QVGA.getSize());
                webcam.open();

                // Give it a moment to initialize properly
                Thread.sleep(1000);

                BufferedImage image = webcam.getImage();
                if (image != null) {
                    File dir = new File("snapshots");
                    if (!dir.exists()) {
                        dir.mkdirs();
                    }

                    File file = new File(dir, studentName + "_snap_" + captureIndex + ".jpg");
                    ImageIO.write(image, "JPG", file);
                } else {
                    System.err.println("Snapshot failed: image is null.");
                }
            } else {
                System.err.println("No webcam detected.");
            }
        } catch (IOException | InterruptedException e) {
            e.printStackTrace();
        } finally {
            if (webcam != null && webcam.isOpen()) {
                webcam.close();
            }
        }
    }
}


