package yj3;

import ak3.C1261f;
import bj3.AbstractC6655f;
import ij3.AbstractC34812a0;
import java.io.IOException;
import java.nio.ByteBuffer;

/* compiled from: ByteBufferSerializer.java */
/* renamed from: yj3.g */
/* loaded from: classes10.dex */
public class C85618g extends AbstractC85623i0<ByteBuffer> {
    public C85618g() {
        super(ByteBuffer.class);
    }

    @Override // yj3.AbstractC85625j0, ij3.AbstractC34825n
    /* renamed from: w, reason: merged with bridge method [inline-methods] */
    public void mo74322f(ByteBuffer byteBuffer, AbstractC6655f abstractC6655f, AbstractC34812a0 abstractC34812a0) throws IOException {
        if (byteBuffer.hasArray()) {
            int iPosition = byteBuffer.position();
            abstractC6655f.m28899m0(byteBuffer.array(), byteBuffer.arrayOffset() + iPosition, byteBuffer.limit() - iPosition);
            return;
        }
        ByteBuffer byteBufferAsReadOnlyBuffer = byteBuffer.asReadOnlyBuffer();
        if (byteBufferAsReadOnlyBuffer.position() > 0) {
            byteBufferAsReadOnlyBuffer.rewind();
        }
        C1261f c1261f = new C1261f(byteBufferAsReadOnlyBuffer);
        abstractC6655f.m28895i0(c1261f, byteBufferAsReadOnlyBuffer.remaining());
        c1261f.close();
    }
}
