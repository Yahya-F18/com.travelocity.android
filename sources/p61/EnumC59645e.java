package p61;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import np3.InterfaceC55851c;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: PageProductLine.kt */
@Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\f\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\f¨\u0006\r"}, m122960d2 = {"Lp61/e;", "", "<init>", "(Ljava/lang/String;I)V", "d", "e", PhoneLaunchActivity.TAG, "g", "h", "i", "j", "k", "l", "checkout_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: p61.e */
/* loaded from: classes16.dex */
public final class EnumC59645e {

    /* renamed from: d */
    @InterfaceC55851c("Lodging")
    public static final EnumC59645e f236966d = new EnumC59645e("Lodging", 0);

    /* renamed from: e */
    @InterfaceC55851c("Flight")
    public static final EnumC59645e f236967e = new EnumC59645e("Flight", 1);

    /* renamed from: f */
    @InterfaceC55851c("Car")
    public static final EnumC59645e f236968f = new EnumC59645e("Car", 2);

    /* renamed from: g */
    @InterfaceC55851c("Cruise")
    public static final EnumC59645e f236969g = new EnumC59645e("Cruise", 3);

    /* renamed from: h */
    @InterfaceC55851c("Activity")
    public static final EnumC59645e f236970h = new EnumC59645e("Activity", 4);

    /* renamed from: i */
    @InterfaceC55851c("Ground Transportation")
    public static final EnumC59645e f236971i = new EnumC59645e("GroundTransportation", 5);

    /* renamed from: j */
    @InterfaceC55851c("Package")
    public static final EnumC59645e f236972j = new EnumC59645e("Package", 6);

    /* renamed from: k */
    @InterfaceC55851c("Insurance")
    public static final EnumC59645e f236973k = new EnumC59645e("Insurance", 7);

    /* renamed from: l */
    @InterfaceC55851c("Rail")
    public static final EnumC59645e f236974l = new EnumC59645e("Rail", 8);

    /* renamed from: m */
    public static final /* synthetic */ EnumC59645e[] f236975m;

    /* renamed from: n */
    public static final /* synthetic */ EnumEntries f236976n;

    static {
        EnumC59645e[] enumC59645eArrM186536a = m186536a();
        f236975m = enumC59645eArrM186536a;
        f236976n = EnumEntriesKt.m123683a(enumC59645eArrM186536a);
    }

    public EnumC59645e(String str, int i14) {
    }

    /* renamed from: a */
    public static final /* synthetic */ EnumC59645e[] m186536a() {
        return new EnumC59645e[]{f236966d, f236967e, f236968f, f236969g, f236970h, f236971i, f236972j, f236973k, f236974l};
    }

    public static EnumC59645e valueOf(String str) {
        return (EnumC59645e) Enum.valueOf(EnumC59645e.class, str);
    }

    public static EnumC59645e[] values() {
        return (EnumC59645e[]) f236975m.clone();
    }
}
