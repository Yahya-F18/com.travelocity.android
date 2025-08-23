package org.msgpack.core.buffer;

import java.io.Closeable;
import java.io.Flushable;
import java.io.IOException;

/* loaded from: classes11.dex */
public interface MessageBufferOutput extends Closeable, Flushable {
    void add(byte[] bArr, int i14, int i15) throws IOException;

    MessageBuffer next(int i14) throws IOException;

    void write(byte[] bArr, int i14, int i15) throws IOException;

    void writeBuffer(int i14) throws IOException;
}
