package j51;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import np3.InterfaceC55851c;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: PageProductLine.kt */
@Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\f\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\f¨\u0006\r"}, m122960d2 = {"Lj51/e;", "", "<init>", "(Ljava/lang/String;I)V", "d", "e", PhoneLaunchActivity.TAG, "g", "h", "i", "j", "k", "l", "checkout_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: j51.e */
/* loaded from: classes16.dex */
public final class EnumC36156e {

    /* renamed from: d */
    @InterfaceC55851c("Lodging")
    public static final EnumC36156e f138748d = new EnumC36156e("Lodging", 0);

    /* renamed from: e */
    @InterfaceC55851c("Flight")
    public static final EnumC36156e f138749e = new EnumC36156e("Flight", 1);

    /* renamed from: f */
    @InterfaceC55851c("Car")
    public static final EnumC36156e f138750f = new EnumC36156e("Car", 2);

    /* renamed from: g */
    @InterfaceC55851c("Cruise")
    public static final EnumC36156e f138751g = new EnumC36156e("Cruise", 3);

    /* renamed from: h */
    @InterfaceC55851c("Activity")
    public static final EnumC36156e f138752h = new EnumC36156e("Activity", 4);

    /* renamed from: i */
    @InterfaceC55851c("Ground Transportation")
    public static final EnumC36156e f138753i = new EnumC36156e("GroundTransportation", 5);

    /* renamed from: j */
    @InterfaceC55851c("Package")
    public static final EnumC36156e f138754j = new EnumC36156e("Package", 6);

    /* renamed from: k */
    @InterfaceC55851c("Insurance")
    public static final EnumC36156e f138755k = new EnumC36156e("Insurance", 7);

    /* renamed from: l */
    @InterfaceC55851c("Rail")
    public static final EnumC36156e f138756l = new EnumC36156e("Rail", 8);

    /* renamed from: m */
    public static final /* synthetic */ EnumC36156e[] f138757m;

    /* renamed from: n */
    public static final /* synthetic */ EnumEntries f138758n;

    static {
        EnumC36156e[] enumC36156eArrM108219a = m108219a();
        f138757m = enumC36156eArrM108219a;
        f138758n = EnumEntriesKt.m123683a(enumC36156eArrM108219a);
    }

    public EnumC36156e(String str, int i14) {
    }

    /* renamed from: a */
    public static final /* synthetic */ EnumC36156e[] m108219a() {
        return new EnumC36156e[]{f138748d, f138749e, f138750f, f138751g, f138752h, f138753i, f138754j, f138755k, f138756l};
    }

    public static EnumC36156e valueOf(String str) {
        return (EnumC36156e) Enum.valueOf(EnumC36156e.class, str);
    }

    public static EnumC36156e[] values() {
        return (EnumC36156e[]) f138757m.clone();
    }
}
