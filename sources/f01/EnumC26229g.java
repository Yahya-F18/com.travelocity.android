package f01;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import np3.InterfaceC55851c;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: PageProductLine.kt */
@Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\f\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\f¨\u0006\r"}, m122960d2 = {"Lf01/g;", "", "<init>", "(Ljava/lang/String;I)V", "d", "e", PhoneLaunchActivity.TAG, "g", "h", "i", "j", "k", "l", "checkout_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: f01.g */
/* loaded from: classes16.dex */
public final class EnumC26229g {

    /* renamed from: d */
    @InterfaceC55851c("Lodging")
    public static final EnumC26229g f95157d = new EnumC26229g("Lodging", 0);

    /* renamed from: e */
    @InterfaceC55851c("Flight")
    public static final EnumC26229g f95158e = new EnumC26229g("Flight", 1);

    /* renamed from: f */
    @InterfaceC55851c("Car")
    public static final EnumC26229g f95159f = new EnumC26229g("Car", 2);

    /* renamed from: g */
    @InterfaceC55851c("Cruise")
    public static final EnumC26229g f95160g = new EnumC26229g("Cruise", 3);

    /* renamed from: h */
    @InterfaceC55851c("Activity")
    public static final EnumC26229g f95161h = new EnumC26229g("Activity", 4);

    /* renamed from: i */
    @InterfaceC55851c("Ground Transportation")
    public static final EnumC26229g f95162i = new EnumC26229g("GroundTransportation", 5);

    /* renamed from: j */
    @InterfaceC55851c("Package")
    public static final EnumC26229g f95163j = new EnumC26229g("Package", 6);

    /* renamed from: k */
    @InterfaceC55851c("Insurance")
    public static final EnumC26229g f95164k = new EnumC26229g("Insurance", 7);

    /* renamed from: l */
    @InterfaceC55851c("Rail")
    public static final EnumC26229g f95165l = new EnumC26229g("Rail", 8);

    /* renamed from: m */
    public static final /* synthetic */ EnumC26229g[] f95166m;

    /* renamed from: n */
    public static final /* synthetic */ EnumEntries f95167n;

    static {
        EnumC26229g[] enumC26229gArrM77809a = m77809a();
        f95166m = enumC26229gArrM77809a;
        f95167n = EnumEntriesKt.m123683a(enumC26229gArrM77809a);
    }

    public EnumC26229g(String str, int i14) {
    }

    /* renamed from: a */
    public static final /* synthetic */ EnumC26229g[] m77809a() {
        return new EnumC26229g[]{f95157d, f95158e, f95159f, f95160g, f95161h, f95162i, f95163j, f95164k, f95165l};
    }

    public static EnumC26229g valueOf(String str) {
        return (EnumC26229g) Enum.valueOf(EnumC26229g.class, str);
    }

    public static EnumC26229g[] values() {
        return (EnumC26229g[]) f95166m.clone();
    }
}
