package p037b6;

import java.io.IOException;

/* compiled from: ForwardingExtractorInput.java */
/* renamed from: b6.a0 */
/* loaded from: classes12.dex */
public class C6060a0 implements InterfaceC6093r {

    /* renamed from: a */
    public final InterfaceC6093r f31713a;

    public C6060a0(InterfaceC6093r interfaceC6093r) {
        this.f31713a = interfaceC6093r;
    }

    @Override // p037b6.InterfaceC6093r
    /* renamed from: b */
    public int mo26880b(int i14) throws IOException {
        return this.f31713a.mo26880b(i14);
    }

    @Override // p037b6.InterfaceC6093r
    /* renamed from: e */
    public boolean mo26881e(byte[] bArr, int i14, int i15, boolean z14) throws IOException {
        return this.f31713a.mo26881e(bArr, i14, i15, z14);
    }

    @Override // p037b6.InterfaceC6093r
    /* renamed from: f */
    public int mo26882f(byte[] bArr, int i14, int i15) throws IOException {
        return this.f31713a.mo26882f(bArr, i14, i15);
    }

    @Override // p037b6.InterfaceC6093r
    public long getLength() {
        return this.f31713a.getLength();
    }

    @Override // p037b6.InterfaceC6093r
    public long getPosition() {
        return this.f31713a.getPosition();
    }

    @Override // p037b6.InterfaceC6093r
    /* renamed from: h */
    public void mo26883h(byte[] bArr, int i14, int i15) throws IOException {
        this.f31713a.mo26883h(bArr, i14, i15);
    }

    @Override // p037b6.InterfaceC6093r
    /* renamed from: i */
    public boolean mo26884i(byte[] bArr, int i14, int i15, boolean z14) throws IOException {
        return this.f31713a.mo26884i(bArr, i14, i15, z14);
    }

    @Override // p037b6.InterfaceC6093r
    /* renamed from: j */
    public void mo26885j() {
        this.f31713a.mo26885j();
    }

    @Override // p037b6.InterfaceC6093r
    /* renamed from: k */
    public long mo26886k() {
        return this.f31713a.mo26886k();
    }

    @Override // p037b6.InterfaceC6093r
    /* renamed from: l */
    public void mo26887l(int i14) throws IOException {
        this.f31713a.mo26887l(i14);
    }

    @Override // p037b6.InterfaceC6093r
    /* renamed from: m */
    public void mo26888m(int i14) throws IOException {
        this.f31713a.mo26888m(i14);
    }

    @Override // p037b6.InterfaceC6093r
    /* renamed from: n */
    public boolean mo26889n(int i14, boolean z14) throws IOException {
        return this.f31713a.mo26889n(i14, z14);
    }

    @Override // p037b6.InterfaceC6093r, p200e5.InterfaceC24014k
    public int read(byte[] bArr, int i14, int i15) throws IOException {
        return this.f31713a.read(bArr, i14, i15);
    }

    @Override // p037b6.InterfaceC6093r
    public void readFully(byte[] bArr, int i14, int i15) throws IOException {
        this.f31713a.readFully(bArr, i14, i15);
    }
}
