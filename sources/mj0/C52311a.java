package mj0;

import java.io.IOException;
import java.io.OutputStream;
import java.nio.ByteBuffer;
import oj0.C57805a;

/* compiled from: VCDiffDecoder.java */
/* renamed from: mj0.a */
/* loaded from: classes17.dex */
public class C52311a {

    /* renamed from: a */
    public final InterfaceC52313c f209479a;

    public C52311a(InterfaceC52313c interfaceC52313c) {
        this.f209479a = (InterfaceC52313c) C57805a.m180863b(interfaceC52313c, "decoder was null");
    }

    /* renamed from: a */
    public void m164531a(ByteBuffer byteBuffer, ByteBuffer byteBuffer2, OutputStream outputStream) throws IOException {
        this.f209479a.mo164538b(byteBuffer);
        this.f209479a.mo164537a(byteBuffer2, outputStream);
        this.f209479a.mo164539c();
    }

    /* renamed from: b */
    public void m164532b(byte[] bArr, byte[] bArr2, OutputStream outputStream) throws IOException {
        m164531a(ByteBuffer.wrap(bArr), ByteBuffer.wrap(bArr2), outputStream);
    }
}
