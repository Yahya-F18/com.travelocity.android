package t31;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import np3.InterfaceC55851c;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: PageProductLine.kt */
@Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\f\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\f¨\u0006\r"}, m122960d2 = {"Lt31/f;", "", "<init>", "(Ljava/lang/String;I)V", "d", "e", PhoneLaunchActivity.TAG, "g", "h", "i", "j", "k", "l", "common_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: t31.f */
/* loaded from: classes16.dex */
public final class EnumC71602f {

    /* renamed from: d */
    @InterfaceC55851c("Lodging")
    public static final EnumC71602f f286966d = new EnumC71602f("Lodging", 0);

    /* renamed from: e */
    @InterfaceC55851c("Flight")
    public static final EnumC71602f f286967e = new EnumC71602f("Flight", 1);

    /* renamed from: f */
    @InterfaceC55851c("Car")
    public static final EnumC71602f f286968f = new EnumC71602f("Car", 2);

    /* renamed from: g */
    @InterfaceC55851c("Cruise")
    public static final EnumC71602f f286969g = new EnumC71602f("Cruise", 3);

    /* renamed from: h */
    @InterfaceC55851c("Activity")
    public static final EnumC71602f f286970h = new EnumC71602f("Activity", 4);

    /* renamed from: i */
    @InterfaceC55851c("Ground Transportation")
    public static final EnumC71602f f286971i = new EnumC71602f("GroundTransportation", 5);

    /* renamed from: j */
    @InterfaceC55851c("Package")
    public static final EnumC71602f f286972j = new EnumC71602f("Package", 6);

    /* renamed from: k */
    @InterfaceC55851c("Insurance")
    public static final EnumC71602f f286973k = new EnumC71602f("Insurance", 7);

    /* renamed from: l */
    @InterfaceC55851c("Rail")
    public static final EnumC71602f f286974l = new EnumC71602f("Rail", 8);

    /* renamed from: m */
    public static final /* synthetic */ EnumC71602f[] f286975m;

    /* renamed from: n */
    public static final /* synthetic */ EnumEntries f286976n;

    static {
        EnumC71602f[] enumC71602fArrM223484a = m223484a();
        f286975m = enumC71602fArrM223484a;
        f286976n = EnumEntriesKt.m123683a(enumC71602fArrM223484a);
    }

    public EnumC71602f(String str, int i14) {
    }

    /* renamed from: a */
    public static final /* synthetic */ EnumC71602f[] m223484a() {
        return new EnumC71602f[]{f286966d, f286967e, f286968f, f286969g, f286970h, f286971i, f286972j, f286973k, f286974l};
    }

    public static EnumC71602f valueOf(String str) {
        return (EnumC71602f) Enum.valueOf(EnumC71602f.class, str);
    }

    public static EnumC71602f[] values() {
        return (EnumC71602f[]) f286975m.clone();
    }
}
