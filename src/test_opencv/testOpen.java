
/*
package test_opencv;

import org.opencv.core.Core;
import org.opencv.core.Mat;
import org.opencv.core.CvType;

public class testOpen {
    public static void main(String[] args) {
        System.loadLibrary(Core.NATIVE_LIBRARY_NAME);
        Mat m = Mat.eye(3, 3, CvType.CV_8U);
        System.out.println("Mat:\n" + m.dump());
    }
}
*/


package test_opencv;

import org.opencv.core.Core;
import org.opencv.core.Mat;
import org.opencv.imgcodecs.Imgcodecs;
import org.opencv.imgproc.Imgproc;
import java.awt.Desktop;
import java.io.File;

public class testOpen {
    public static void main(String[] args) throws Exception {
        System.loadLibrary(Core.NATIVE_LIBRARY_NAME);

        String input = "image.png"; //
        Mat img = Imgcodecs.imread(input);
        if (img.empty()) {
            System.err.println("Impossible de charger l'image : " + input);
            return;
        }
        System.out.println("Taille: " + img.cols() + " x " + img.rows() + "  Channels: " + img.channels());

        Mat gray = new Mat();
        Imgproc.cvtColor(img, gray, Imgproc.COLOR_BGR2GRAY);

        String out = "out_gray.jpg"; // 
        boolean ok = Imgcodecs.imwrite(out, gray);
        System.out.println("Écriture fichier : " + (ok ? "OK" : "ECHEC") + " -> " + out);

        // ouvre l'image enregistrée avec le visualiseur système (Windows Photos, etc.)
        if (ok) Desktop.getDesktop().open(new File(out));
    }
}
