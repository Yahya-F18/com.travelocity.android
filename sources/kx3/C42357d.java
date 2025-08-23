package kx3;

/* compiled from: HandshakeImpl1Client.java */
/* renamed from: kx3.d */
/* loaded from: classes11.dex */
public class C42357d extends C42360g implements InterfaceC42355b {

    /* renamed from: c */
    public String f168067c = "*";

    @Override // kx3.InterfaceC42355b
    /* renamed from: b */
    public void mo133456b(String str) {
        if (str == null) {
            throw new IllegalArgumentException("http resource descriptor must not be null");
        }
        this.f168067c = str;
    }

    @Override // kx3.InterfaceC42354a
    /* renamed from: f */
    public String mo133455f() {
        return this.f168067c;
    }
}
