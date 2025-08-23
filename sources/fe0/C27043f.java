package fe0;

/* compiled from: ByteArrayAdapter.java */
/* renamed from: fe0.f */
/* loaded from: classes17.dex */
public final class C27043f implements InterfaceC27038a<byte[]> {
    @Override // fe0.InterfaceC27038a
    /* renamed from: b */
    public int mo80233b() {
        return 1;
    }

    @Override // fe0.InterfaceC27038a
    /* renamed from: c, reason: merged with bridge method [inline-methods] */
    public int mo80232a(byte[] bArr) {
        return bArr.length;
    }

    @Override // fe0.InterfaceC27038a
    /* renamed from: d, reason: merged with bridge method [inline-methods] */
    public byte[] newArray(int i14) {
        return new byte[i14];
    }

    @Override // fe0.InterfaceC27038a
    public String getTag() {
        return "ByteArrayPool";
    }
}
