package b41;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import np3.InterfaceC55851c;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: PageProductLine.kt */
@Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\f\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\f¨\u0006\r"}, m122960d2 = {"Lb41/f;", "", "<init>", "(Ljava/lang/String;I)V", "d", "e", PhoneLaunchActivity.TAG, "g", "h", "i", "j", "k", "l", "common_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: b41.f */
/* loaded from: classes16.dex */
public final class EnumC5993f {

    /* renamed from: d */
    @InterfaceC55851c("Lodging")
    public static final EnumC5993f f31371d = new EnumC5993f("Lodging", 0);

    /* renamed from: e */
    @InterfaceC55851c("Flight")
    public static final EnumC5993f f31372e = new EnumC5993f("Flight", 1);

    /* renamed from: f */
    @InterfaceC55851c("Car")
    public static final EnumC5993f f31373f = new EnumC5993f("Car", 2);

    /* renamed from: g */
    @InterfaceC55851c("Cruise")
    public static final EnumC5993f f31374g = new EnumC5993f("Cruise", 3);

    /* renamed from: h */
    @InterfaceC55851c("Activity")
    public static final EnumC5993f f31375h = new EnumC5993f("Activity", 4);

    /* renamed from: i */
    @InterfaceC55851c("Ground Transportation")
    public static final EnumC5993f f31376i = new EnumC5993f("GroundTransportation", 5);

    /* renamed from: j */
    @InterfaceC55851c("Package")
    public static final EnumC5993f f31377j = new EnumC5993f("Package", 6);

    /* renamed from: k */
    @InterfaceC55851c("Insurance")
    public static final EnumC5993f f31378k = new EnumC5993f("Insurance", 7);

    /* renamed from: l */
    @InterfaceC55851c("Rail")
    public static final EnumC5993f f31379l = new EnumC5993f("Rail", 8);

    /* renamed from: m */
    public static final /* synthetic */ EnumC5993f[] f31380m;

    /* renamed from: n */
    public static final /* synthetic */ EnumEntries f31381n;

    static {
        EnumC5993f[] enumC5993fArrM26757a = m26757a();
        f31380m = enumC5993fArrM26757a;
        f31381n = EnumEntriesKt.m123683a(enumC5993fArrM26757a);
    }

    public EnumC5993f(String str, int i14) {
    }

    /* renamed from: a */
    public static final /* synthetic */ EnumC5993f[] m26757a() {
        return new EnumC5993f[]{f31371d, f31372e, f31373f, f31374g, f31375h, f31376i, f31377j, f31378k, f31379l};
    }

    public static EnumC5993f valueOf(String str) {
        return (EnumC5993f) Enum.valueOf(EnumC5993f.class, str);
    }

    public static EnumC5993f[] values() {
        return (EnumC5993f[]) f31380m.clone();
    }
}
