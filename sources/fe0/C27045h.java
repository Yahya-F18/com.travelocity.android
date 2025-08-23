package fe0;

/* compiled from: IntegerArrayAdapter.java */
/* renamed from: fe0.h */
/* loaded from: classes17.dex */
public final class C27045h implements InterfaceC27038a<int[]> {
    @Override // fe0.InterfaceC27038a
    /* renamed from: b */
    public int mo80233b() {
        return 4;
    }

    @Override // fe0.InterfaceC27038a
    /* renamed from: c, reason: merged with bridge method [inline-methods] */
    public int mo80232a(int[] iArr) {
        return iArr.length;
    }

    @Override // fe0.InterfaceC27038a
    /* renamed from: d, reason: merged with bridge method [inline-methods] */
    public int[] newArray(int i14) {
        return new int[i14];
    }

    @Override // fe0.InterfaceC27038a
    public String getTag() {
        return "IntegerArrayPool";
    }
}
