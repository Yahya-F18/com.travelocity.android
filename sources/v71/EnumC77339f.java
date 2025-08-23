package v71;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import np3.InterfaceC55851c;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: PageProductLine.kt */
@Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\f\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\f¨\u0006\r"}, m122960d2 = {"Lv71/f;", "", "<init>", "(Ljava/lang/String;I)V", "d", "e", PhoneLaunchActivity.TAG, "g", "h", "i", "j", "k", "l", "checkout_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: v71.f */
/* loaded from: classes16.dex */
public final class EnumC77339f {

    /* renamed from: d */
    @InterfaceC55851c("Lodging")
    public static final EnumC77339f f314249d = new EnumC77339f("Lodging", 0);

    /* renamed from: e */
    @InterfaceC55851c("Flight")
    public static final EnumC77339f f314250e = new EnumC77339f("Flight", 1);

    /* renamed from: f */
    @InterfaceC55851c("Car")
    public static final EnumC77339f f314251f = new EnumC77339f("Car", 2);

    /* renamed from: g */
    @InterfaceC55851c("Cruise")
    public static final EnumC77339f f314252g = new EnumC77339f("Cruise", 3);

    /* renamed from: h */
    @InterfaceC55851c("Activity")
    public static final EnumC77339f f314253h = new EnumC77339f("Activity", 4);

    /* renamed from: i */
    @InterfaceC55851c("Ground Transportation")
    public static final EnumC77339f f314254i = new EnumC77339f("GroundTransportation", 5);

    /* renamed from: j */
    @InterfaceC55851c("Package")
    public static final EnumC77339f f314255j = new EnumC77339f("Package", 6);

    /* renamed from: k */
    @InterfaceC55851c("Insurance")
    public static final EnumC77339f f314256k = new EnumC77339f("Insurance", 7);

    /* renamed from: l */
    @InterfaceC55851c("Rail")
    public static final EnumC77339f f314257l = new EnumC77339f("Rail", 8);

    /* renamed from: m */
    public static final /* synthetic */ EnumC77339f[] f314258m;

    /* renamed from: n */
    public static final /* synthetic */ EnumEntries f314259n;

    static {
        EnumC77339f[] enumC77339fArrM242660a = m242660a();
        f314258m = enumC77339fArrM242660a;
        f314259n = EnumEntriesKt.m123683a(enumC77339fArrM242660a);
    }

    public EnumC77339f(String str, int i14) {
    }

    /* renamed from: a */
    public static final /* synthetic */ EnumC77339f[] m242660a() {
        return new EnumC77339f[]{f314249d, f314250e, f314251f, f314252g, f314253h, f314254i, f314255j, f314256k, f314257l};
    }

    public static EnumC77339f valueOf(String str) {
        return (EnumC77339f) Enum.valueOf(EnumC77339f.class, str);
    }

    public static EnumC77339f[] values() {
        return (EnumC77339f[]) f314258m.clone();
    }
}
