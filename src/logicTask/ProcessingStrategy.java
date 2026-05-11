package logicTask;

import java.io.Serializable;

public interface ProcessingStrategy extends Serializable {
    String process(double[] numbers);
}