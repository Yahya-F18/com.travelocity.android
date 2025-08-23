package fa1;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import np3.InterfaceC55851c;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: PageProductLine.kt */
@Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\f\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\f¨\u0006\r"}, m122960d2 = {"Lfa1/e;", "", "<init>", "(Ljava/lang/String;I)V", "d", "e", PhoneLaunchActivity.TAG, "g", "h", "i", "j", "k", "l", "checkout_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: fa1.e */
/* loaded from: classes16.dex */
public final class EnumC26645e {

    /* renamed from: d */
    @InterfaceC55851c("Lodging")
    public static final EnumC26645e f97190d = new EnumC26645e("Lodging", 0);

    /* renamed from: e */
    @InterfaceC55851c("Flight")
    public static final EnumC26645e f97191e = new EnumC26645e("Flight", 1);

    /* renamed from: f */
    @InterfaceC55851c("Car")
    public static final EnumC26645e f97192f = new EnumC26645e("Car", 2);

    /* renamed from: g */
    @InterfaceC55851c("Cruise")
    public static final EnumC26645e f97193g = new EnumC26645e("Cruise", 3);

    /* renamed from: h */
    @InterfaceC55851c("Activity")
    public static final EnumC26645e f97194h = new EnumC26645e("Activity", 4);

    /* renamed from: i */
    @InterfaceC55851c("Ground Transportation")
    public static final EnumC26645e f97195i = new EnumC26645e("GroundTransportation", 5);

    /* renamed from: j */
    @InterfaceC55851c("Package")
    public static final EnumC26645e f97196j = new EnumC26645e("Package", 6);

    /* renamed from: k */
    @InterfaceC55851c("Insurance")
    public static final EnumC26645e f97197k = new EnumC26645e("Insurance", 7);

    /* renamed from: l */
    @InterfaceC55851c("Rail")
    public static final EnumC26645e f97198l = new EnumC26645e("Rail", 8);

    /* renamed from: m */
    public static final /* synthetic */ EnumC26645e[] f97199m;

    /* renamed from: n */
    public static final /* synthetic */ EnumEntries f97200n;

    static {
        EnumC26645e[] enumC26645eArrM79002a = m79002a();
        f97199m = enumC26645eArrM79002a;
        f97200n = EnumEntriesKt.m123683a(enumC26645eArrM79002a);
    }

    public EnumC26645e(String str, int i14) {
    }

    /* renamed from: a */
    public static final /* synthetic */ EnumC26645e[] m79002a() {
        return new EnumC26645e[]{f97190d, f97191e, f97192f, f97193g, f97194h, f97195i, f97196j, f97197k, f97198l};
    }

    public static EnumC26645e valueOf(String str) {
        return (EnumC26645e) Enum.valueOf(EnumC26645e.class, str);
    }

    public static EnumC26645e[] values() {
        return (EnumC26645e[]) f97199m.clone();
    }
}
