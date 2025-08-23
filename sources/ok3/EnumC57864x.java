package ok3;

import android.util.SparseArray;

/* compiled from: QosTier.java */
/* renamed from: ok3.x */
/* loaded from: classes10.dex */
public enum EnumC57864x {
    DEFAULT(0),
    UNMETERED_ONLY(1),
    UNMETERED_OR_DAILY(2),
    FAST_IF_RADIO_AWAKE(3),
    NEVER(4),
    UNRECOGNIZED(-1);


    /* renamed from: k */
    public static final SparseArray<EnumC57864x> f230191k;

    /* renamed from: d */
    public final int f230193d;

    static {
        EnumC57864x enumC57864x = DEFAULT;
        EnumC57864x enumC57864x2 = UNMETERED_ONLY;
        EnumC57864x enumC57864x3 = UNMETERED_OR_DAILY;
        EnumC57864x enumC57864x4 = FAST_IF_RADIO_AWAKE;
        EnumC57864x enumC57864x5 = NEVER;
        EnumC57864x enumC57864x6 = UNRECOGNIZED;
        SparseArray<EnumC57864x> sparseArray = new SparseArray<>();
        f230191k = sparseArray;
        sparseArray.put(0, enumC57864x);
        sparseArray.put(1, enumC57864x2);
        sparseArray.put(2, enumC57864x3);
        sparseArray.put(3, enumC57864x4);
        sparseArray.put(4, enumC57864x5);
        sparseArray.put(-1, enumC57864x6);
    }

    EnumC57864x(int i14) {
        this.f230193d = i14;
    }
}
