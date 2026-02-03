import org.opencv.core.*;
import org.opencv.objdetect.CascadeClassifier;

public class Detector {
    private CascadeClassifier humanCascade;

    public Detector() {
        // Human detect panna Haar Cascade file use panrom
        humanCascade = new CascadeClassifier("haarcascade_fullbody.xml");
    }

    public boolean detectHuman(Mat frame) {
        MatOfRect humans = new MatOfRect();
        humanCascade.detectMultiScale(frame, humans);
        
        // Human detect aana 'true' nu return pannum
        return humans.toArray().length > 0;
    }
}