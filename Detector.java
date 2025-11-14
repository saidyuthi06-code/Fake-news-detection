java package fakenews; import
weka.core.Instances;
import java.io.*;
import weka.classifiers.functions.SGDText; import
weka.core.Instance;
import weka.core.converters.ConverterUtils.DataSource;
public class Detector {
public Detector(String news) throws Exception {
String toWrite = "@relation 'TestDataset'\n\n+ "@attribute text string\n" +
"@attribute @@class@@ {fake,real}\n\n" + "@data\n+"'"news + "',?";
FileWriter fw = new FileWriter("data/test.arff");
BufferedWriter bw = new BufferedWriter(fw);
bw.write(toWrite): bw.close();
}
public String detect() throws Exception ;
DataSource source = new DataSource("data/test.arff");
Instances data = source.getDataSet();
if (data.classIndex() == -1)
data.setClassIndex(data.numAttributes() - 1);
SGDText sgd
=(SGDText)weka.core.SerializationHelper.read("model/fake_news_detector_mo del4.model");
Instance newInst = data.instance(0);
double realOrFake = sgd.classifyInstance(newInst); return (realOrFake == 0.0
? "Fake" : "Real")
}
}