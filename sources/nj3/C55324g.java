package nj3;

import ak3.C1262g;
import bj3.AbstractC6657h;
import ij3.AbstractC34818g;
import java.io.IOException;
import java.nio.ByteBuffer;
import zj3.EnumC87919f;

/* compiled from: ByteBufferDeserializer.java */
/* renamed from: nj3.g */
/* loaded from: classes10.dex */
public class C55324g extends AbstractC55323f0<ByteBuffer> {
    private static final long serialVersionUID = 1;

    public C55324g() {
        super((Class<?>) ByteBuffer.class);
    }

    @Override // nj3.AbstractC55323f0, ij3.AbstractC34822k
    public EnumC87919f logicalType() {
        return EnumC87919f.Binary;
    }

    @Override // ij3.AbstractC34822k
    /* renamed from: t0, reason: merged with bridge method [inline-methods] */
    public ByteBuffer deserialize(AbstractC6657h abstractC6657h, AbstractC34818g abstractC34818g) throws IOException {
        return ByteBuffer.wrap(abstractC6657h.m28935m());
    }

    @Override // nj3.AbstractC55323f0, ij3.AbstractC34822k
    /* renamed from: u0, reason: merged with bridge method [inline-methods] */
    public ByteBuffer deserialize(AbstractC6657h abstractC6657h, AbstractC34818g abstractC34818g, ByteBuffer byteBuffer) throws IOException {
        C1262g c1262g = new C1262g(byteBuffer);
        abstractC6657h.mo4131p1(abstractC34818g.m103970S(), c1262g);
        c1262g.close();
        return byteBuffer;
    }
}
