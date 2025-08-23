package w71;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import np3.InterfaceC55851c;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: PageProductLine.kt */
@Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\f\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\f¨\u0006\r"}, m122960d2 = {"Lw71/e;", "", "<init>", "(Ljava/lang/String;I)V", "d", "e", PhoneLaunchActivity.TAG, "g", "h", "i", "j", "k", "l", "checkout_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: w71.e */
/* loaded from: classes16.dex */
public final class EnumC78972e {

    /* renamed from: d */
    @InterfaceC55851c("Lodging")
    public static final EnumC78972e f324088d = new EnumC78972e("Lodging", 0);

    /* renamed from: e */
    @InterfaceC55851c("Flight")
    public static final EnumC78972e f324089e = new EnumC78972e("Flight", 1);

    /* renamed from: f */
    @InterfaceC55851c("Car")
    public static final EnumC78972e f324090f = new EnumC78972e("Car", 2);

    /* renamed from: g */
    @InterfaceC55851c("Cruise")
    public static final EnumC78972e f324091g = new EnumC78972e("Cruise", 3);

    /* renamed from: h */
    @InterfaceC55851c("Activity")
    public static final EnumC78972e f324092h = new EnumC78972e("Activity", 4);

    /* renamed from: i */
    @InterfaceC55851c("Ground Transportation")
    public static final EnumC78972e f324093i = new EnumC78972e("GroundTransportation", 5);

    /* renamed from: j */
    @InterfaceC55851c("Package")
    public static final EnumC78972e f324094j = new EnumC78972e("Package", 6);

    /* renamed from: k */
    @InterfaceC55851c("Insurance")
    public static final EnumC78972e f324095k = new EnumC78972e("Insurance", 7);

    /* renamed from: l */
    @InterfaceC55851c("Rail")
    public static final EnumC78972e f324096l = new EnumC78972e("Rail", 8);

    /* renamed from: m */
    public static final /* synthetic */ EnumC78972e[] f324097m;

    /* renamed from: n */
    public static final /* synthetic */ EnumEntries f324098n;

    static {
        EnumC78972e[] enumC78972eArrM247924a = m247924a();
        f324097m = enumC78972eArrM247924a;
        f324098n = EnumEntriesKt.m123683a(enumC78972eArrM247924a);
    }

    public EnumC78972e(String str, int i14) {
    }

    /* renamed from: a */
    public static final /* synthetic */ EnumC78972e[] m247924a() {
        return new EnumC78972e[]{f324088d, f324089e, f324090f, f324091g, f324092h, f324093i, f324094j, f324095k, f324096l};
    }

    public static EnumC78972e valueOf(String str) {
        return (EnumC78972e) Enum.valueOf(EnumC78972e.class, str);
    }

    public static EnumC78972e[] values() {
        return (EnumC78972e[]) f324097m.clone();
    }
}
