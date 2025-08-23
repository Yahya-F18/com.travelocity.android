package org.msgpack.core.buffer;

import java.io.IOException;
import java.io.OutputStream;
import okio.Segment;
import org.msgpack.core.Preconditions;

/* loaded from: classes11.dex */
public class OutputStreamBufferOutput implements MessageBufferOutput {
    private MessageBuffer buffer;
    private OutputStream out;

    public OutputStreamBufferOutput(OutputStream outputStream) {
        this(outputStream, Segment.SIZE);
    }

    @Override // org.msgpack.core.buffer.MessageBufferOutput
    public void add(byte[] bArr, int i14, int i15) throws IOException {
        write(bArr, i14, i15);
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        this.out.close();
    }

    @Override // java.io.Flushable
    public void flush() throws IOException {
        this.out.flush();
    }

    @Override // org.msgpack.core.buffer.MessageBufferOutput
    public MessageBuffer next(int i14) throws IOException {
        if (this.buffer.size() < i14) {
            this.buffer = MessageBuffer.allocate(i14);
        }
        return this.buffer;
    }

    public OutputStream reset(OutputStream outputStream) throws IOException {
        OutputStream outputStream2 = this.out;
        this.out = outputStream;
        return outputStream2;
    }

    @Override // org.msgpack.core.buffer.MessageBufferOutput
    public void write(byte[] bArr, int i14, int i15) throws IOException {
        this.out.write(bArr, i14, i15);
    }

    @Override // org.msgpack.core.buffer.MessageBufferOutput
    public void writeBuffer(int i14) throws IOException {
        write(this.buffer.array(), this.buffer.arrayOffset(), i14);
    }

    public OutputStreamBufferOutput(OutputStream outputStream, int i14) {
        this.out = (OutputStream) Preconditions.checkNotNull(outputStream, "output is null");
        this.buffer = MessageBuffer.allocate(i14);
    }
}
