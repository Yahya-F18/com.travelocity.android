package n41;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import np3.InterfaceC55851c;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: PageProductLine.kt */
@Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\f\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\f¨\u0006\r"}, m122960d2 = {"Ln41/e;", "", "<init>", "(Ljava/lang/String;I)V", "d", "e", PhoneLaunchActivity.TAG, "g", "h", "i", "j", "k", "l", "checkout_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: n41.e */
/* loaded from: classes16.dex */
public final class EnumC53679e {

    /* renamed from: d */
    @InterfaceC55851c("Lodging")
    public static final EnumC53679e f215116d = new EnumC53679e("Lodging", 0);

    /* renamed from: e */
    @InterfaceC55851c("Flight")
    public static final EnumC53679e f215117e = new EnumC53679e("Flight", 1);

    /* renamed from: f */
    @InterfaceC55851c("Car")
    public static final EnumC53679e f215118f = new EnumC53679e("Car", 2);

    /* renamed from: g */
    @InterfaceC55851c("Cruise")
    public static final EnumC53679e f215119g = new EnumC53679e("Cruise", 3);

    /* renamed from: h */
    @InterfaceC55851c("Activity")
    public static final EnumC53679e f215120h = new EnumC53679e("Activity", 4);

    /* renamed from: i */
    @InterfaceC55851c("Ground Transportation")
    public static final EnumC53679e f215121i = new EnumC53679e("GroundTransportation", 5);

    /* renamed from: j */
    @InterfaceC55851c("Package")
    public static final EnumC53679e f215122j = new EnumC53679e("Package", 6);

    /* renamed from: k */
    @InterfaceC55851c("Insurance")
    public static final EnumC53679e f215123k = new EnumC53679e("Insurance", 7);

    /* renamed from: l */
    @InterfaceC55851c("Rail")
    public static final EnumC53679e f215124l = new EnumC53679e("Rail", 8);

    /* renamed from: m */
    public static final /* synthetic */ EnumC53679e[] f215125m;

    /* renamed from: n */
    public static final /* synthetic */ EnumEntries f215126n;

    static {
        EnumC53679e[] enumC53679eArrM168353a = m168353a();
        f215125m = enumC53679eArrM168353a;
        f215126n = EnumEntriesKt.m123683a(enumC53679eArrM168353a);
    }

    public EnumC53679e(String str, int i14) {
    }

    /* renamed from: a */
    public static final /* synthetic */ EnumC53679e[] m168353a() {
        return new EnumC53679e[]{f215116d, f215117e, f215118f, f215119g, f215120h, f215121i, f215122j, f215123k, f215124l};
    }

    public static EnumC53679e valueOf(String str) {
        return (EnumC53679e) Enum.valueOf(EnumC53679e.class, str);
    }

    public static EnumC53679e[] values() {
        return (EnumC53679e[]) f215125m.clone();
    }
}
