package org.msgpack.core.buffer;

import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.nio.channels.FileChannel;
import okio.Segment;
import org.msgpack.core.Preconditions;

/* loaded from: classes11.dex */
public class InputStreamBufferInput implements MessageBufferInput {
    private final byte[] buffer;

    /* renamed from: in */
    private InputStream f231981in;

    public InputStreamBufferInput(InputStream inputStream) {
        this(inputStream, Segment.SIZE);
    }

    public static MessageBufferInput newBufferInput(InputStream inputStream) {
        FileChannel channel;
        Preconditions.checkNotNull(inputStream, "InputStream is null");
        return (!(inputStream instanceof FileInputStream) || (channel = ((FileInputStream) inputStream).getChannel()) == null) ? new InputStreamBufferInput(inputStream) : new ChannelBufferInput(channel);
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        this.f231981in.close();
    }

    @Override // org.msgpack.core.buffer.MessageBufferInput
    public MessageBuffer next() throws IOException {
        int i14 = this.f231981in.read(this.buffer);
        if (i14 == -1) {
            return null;
        }
        return MessageBuffer.wrap(this.buffer, 0, i14);
    }

    public InputStream reset(InputStream inputStream) throws IOException {
        InputStream inputStream2 = this.f231981in;
        this.f231981in = inputStream;
        return inputStream2;
    }

    public InputStreamBufferInput(InputStream inputStream, int i14) {
        this.f231981in = (InputStream) Preconditions.checkNotNull(inputStream, "input is null");
        this.buffer = new byte[i14];
    }
}
