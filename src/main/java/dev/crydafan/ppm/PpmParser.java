package dev.crydafan.ppm;

import java.io.BufferedInputStream;
import java.io.FileInputStream;
import java.io.IOException;

class PpmParser implements AutoCloseable {
    private final BufferedInputStream stream;

    public PpmParser(String path) throws IOException {
        stream = new BufferedInputStream(new FileInputStream(path));
        checkMagic();
    }

    private void checkMagic() throws IOException {
        byte[] header = new byte[2];
        if (stream.read(header, 0, header.length) != 2) {
            throw new IOException("Invalid image header");
        }
        if (header[0] != 'P' || header[1] != '3') {
            throw new IOException("Invalid image");
        }
    }

    // TODO: Handle negative values and comments
    public int nextInt() throws IOException {
        int c =  stream.read();
        while (c == ' ' || c == '\t' || c == '\n' || c == '\r') {
            c = stream.read();
        }
        if (c == -1) {
            return -1;
        }
        int result = 0;
        while (c >= '0' && c <= '9') {
            result = result * 10 + (c - '0');
            c = stream.read();
        }
        return result;
    }

    @Override
    public void close() throws IOException {
        stream.close();
    }
}
