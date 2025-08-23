package kx0;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import np3.InterfaceC55851c;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: PageProductLine.kt */
@Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\f\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\f¨\u0006\r"}, m122960d2 = {"Lkx0/e;", "", "<init>", "(Ljava/lang/String;I)V", "d", "e", PhoneLaunchActivity.TAG, "g", "h", "i", "j", "k", "l", "checkout_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: kx0.e */
/* loaded from: classes16.dex */
public final class EnumC42341e {

    /* renamed from: d */
    @InterfaceC55851c("Lodging")
    public static final EnumC42341e f168002d = new EnumC42341e("Lodging", 0);

    /* renamed from: e */
    @InterfaceC55851c("Flight")
    public static final EnumC42341e f168003e = new EnumC42341e("Flight", 1);

    /* renamed from: f */
    @InterfaceC55851c("Car")
    public static final EnumC42341e f168004f = new EnumC42341e("Car", 2);

    /* renamed from: g */
    @InterfaceC55851c("Cruise")
    public static final EnumC42341e f168005g = new EnumC42341e("Cruise", 3);

    /* renamed from: h */
    @InterfaceC55851c("Activity")
    public static final EnumC42341e f168006h = new EnumC42341e("Activity", 4);

    /* renamed from: i */
    @InterfaceC55851c("Ground Transportation")
    public static final EnumC42341e f168007i = new EnumC42341e("GroundTransportation", 5);

    /* renamed from: j */
    @InterfaceC55851c("Package")
    public static final EnumC42341e f168008j = new EnumC42341e("Package", 6);

    /* renamed from: k */
    @InterfaceC55851c("Insurance")
    public static final EnumC42341e f168009k = new EnumC42341e("Insurance", 7);

    /* renamed from: l */
    @InterfaceC55851c("Rail")
    public static final EnumC42341e f168010l = new EnumC42341e("Rail", 8);

    /* renamed from: m */
    public static final /* synthetic */ EnumC42341e[] f168011m;

    /* renamed from: n */
    public static final /* synthetic */ EnumEntries f168012n;

    static {
        EnumC42341e[] enumC42341eArrM133405a = m133405a();
        f168011m = enumC42341eArrM133405a;
        f168012n = EnumEntriesKt.m123683a(enumC42341eArrM133405a);
    }

    public EnumC42341e(String str, int i14) {
    }

    /* renamed from: a */
    public static final /* synthetic */ EnumC42341e[] m133405a() {
        return new EnumC42341e[]{f168002d, f168003e, f168004f, f168005g, f168006h, f168007i, f168008j, f168009k, f168010l};
    }

    public static EnumC42341e valueOf(String str) {
        return (EnumC42341e) Enum.valueOf(EnumC42341e.class, str);
    }

    public static EnumC42341e[] values() {
        return (EnumC42341e[]) f168011m.clone();
    }
}
