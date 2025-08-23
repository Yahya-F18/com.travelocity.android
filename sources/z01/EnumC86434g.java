package z01;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import np3.InterfaceC55851c;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: PageProductLine.kt */
@Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\f\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\f¨\u0006\r"}, m122960d2 = {"Lz01/g;", "", "<init>", "(Ljava/lang/String;I)V", "d", "e", PhoneLaunchActivity.TAG, "g", "h", "i", "j", "k", "l", "checkout_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: z01.g */
/* loaded from: classes16.dex */
public final class EnumC86434g {

    /* renamed from: d */
    @InterfaceC55851c("Lodging")
    public static final EnumC86434g f356706d = new EnumC86434g("Lodging", 0);

    /* renamed from: e */
    @InterfaceC55851c("Flight")
    public static final EnumC86434g f356707e = new EnumC86434g("Flight", 1);

    /* renamed from: f */
    @InterfaceC55851c("Car")
    public static final EnumC86434g f356708f = new EnumC86434g("Car", 2);

    /* renamed from: g */
    @InterfaceC55851c("Cruise")
    public static final EnumC86434g f356709g = new EnumC86434g("Cruise", 3);

    /* renamed from: h */
    @InterfaceC55851c("Activity")
    public static final EnumC86434g f356710h = new EnumC86434g("Activity", 4);

    /* renamed from: i */
    @InterfaceC55851c("Ground Transportation")
    public static final EnumC86434g f356711i = new EnumC86434g("GroundTransportation", 5);

    /* renamed from: j */
    @InterfaceC55851c("Package")
    public static final EnumC86434g f356712j = new EnumC86434g("Package", 6);

    /* renamed from: k */
    @InterfaceC55851c("Insurance")
    public static final EnumC86434g f356713k = new EnumC86434g("Insurance", 7);

    /* renamed from: l */
    @InterfaceC55851c("Rail")
    public static final EnumC86434g f356714l = new EnumC86434g("Rail", 8);

    /* renamed from: m */
    public static final /* synthetic */ EnumC86434g[] f356715m;

    /* renamed from: n */
    public static final /* synthetic */ EnumEntries f356716n;

    static {
        EnumC86434g[] enumC86434gArrM271214a = m271214a();
        f356715m = enumC86434gArrM271214a;
        f356716n = EnumEntriesKt.m123683a(enumC86434gArrM271214a);
    }

    public EnumC86434g(String str, int i14) {
    }

    /* renamed from: a */
    public static final /* synthetic */ EnumC86434g[] m271214a() {
        return new EnumC86434g[]{f356706d, f356707e, f356708f, f356709g, f356710h, f356711i, f356712j, f356713k, f356714l};
    }

    public static EnumC86434g valueOf(String str) {
        return (EnumC86434g) Enum.valueOf(EnumC86434g.class, str);
    }

    public static EnumC86434g[] values() {
        return (EnumC86434g[]) f356715m.clone();
    }
}
