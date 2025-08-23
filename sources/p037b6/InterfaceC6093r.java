package p037b6;

import java.io.IOException;
import p200e5.InterfaceC24014k;

/* compiled from: ExtractorInput.java */
/* renamed from: b6.r */
/* loaded from: classes12.dex */
public interface InterfaceC6093r extends InterfaceC24014k {
    /* renamed from: b */
    int mo26880b(int i14) throws IOException;

    /* renamed from: e */
    boolean mo26881e(byte[] bArr, int i14, int i15, boolean z14) throws IOException;

    /* renamed from: f */
    int mo26882f(byte[] bArr, int i14, int i15) throws IOException;

    long getLength();

    long getPosition();

    /* renamed from: h */
    void mo26883h(byte[] bArr, int i14, int i15) throws IOException;

    /* renamed from: i */
    boolean mo26884i(byte[] bArr, int i14, int i15, boolean z14) throws IOException;

    /* renamed from: j */
    void mo26885j();

    /* renamed from: k */
    long mo26886k();

    /* renamed from: l */
    void mo26887l(int i14) throws IOException;

    /* renamed from: m */
    void mo26888m(int i14) throws IOException;

    /* renamed from: n */
    boolean mo26889n(int i14, boolean z14) throws IOException;

    @Override // p200e5.InterfaceC24014k
    int read(byte[] bArr, int i14, int i15) throws IOException;

    void readFully(byte[] bArr, int i14, int i15) throws IOException;
}
