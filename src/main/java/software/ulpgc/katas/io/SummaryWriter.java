package software.ulpgc.katas.io;

import software.ulpgc.katas.model.Gender;

import java.io.IOException;
import java.io.OutputStream;
import java.io.OutputStreamWriter;
import java.io.Writer;
import java.nio.charset.StandardCharsets;
import java.util.Map;

public class SummaryWriter {
    public void write(Map<Gender, Long> summary, OutputStream os) throws IOException {
        Writer writer = new OutputStreamWriter(os, StandardCharsets.UTF_8);
        if (summary.isEmpty()) writer.write("No hay empleados\n");
        for (Map.Entry<Gender, Long> entry : summary.entrySet()) {
            writer.write(entry.getKey() + ": " + entry.getValue() + "\n");
        }
        writer.flush();
    }
}