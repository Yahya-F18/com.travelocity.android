package z41;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import np3.InterfaceC55851c;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: PageProductLine.kt */
@Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\f\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\f¨\u0006\r"}, m122960d2 = {"Lz41/f;", "", "<init>", "(Ljava/lang/String;I)V", "d", "e", PhoneLaunchActivity.TAG, "g", "h", "i", "j", "k", "l", "checkout_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: z41.f */
/* loaded from: classes16.dex */
public final class EnumC86789f {

    /* renamed from: d */
    @InterfaceC55851c("Lodging")
    public static final EnumC86789f f358322d = new EnumC86789f("Lodging", 0);

    /* renamed from: e */
    @InterfaceC55851c("Flight")
    public static final EnumC86789f f358323e = new EnumC86789f("Flight", 1);

    /* renamed from: f */
    @InterfaceC55851c("Car")
    public static final EnumC86789f f358324f = new EnumC86789f("Car", 2);

    /* renamed from: g */
    @InterfaceC55851c("Cruise")
    public static final EnumC86789f f358325g = new EnumC86789f("Cruise", 3);

    /* renamed from: h */
    @InterfaceC55851c("Activity")
    public static final EnumC86789f f358326h = new EnumC86789f("Activity", 4);

    /* renamed from: i */
    @InterfaceC55851c("Ground Transportation")
    public static final EnumC86789f f358327i = new EnumC86789f("GroundTransportation", 5);

    /* renamed from: j */
    @InterfaceC55851c("Package")
    public static final EnumC86789f f358328j = new EnumC86789f("Package", 6);

    /* renamed from: k */
    @InterfaceC55851c("Insurance")
    public static final EnumC86789f f358329k = new EnumC86789f("Insurance", 7);

    /* renamed from: l */
    @InterfaceC55851c("Rail")
    public static final EnumC86789f f358330l = new EnumC86789f("Rail", 8);

    /* renamed from: m */
    public static final /* synthetic */ EnumC86789f[] f358331m;

    /* renamed from: n */
    public static final /* synthetic */ EnumEntries f358332n;

    static {
        EnumC86789f[] enumC86789fArrM272442a = m272442a();
        f358331m = enumC86789fArrM272442a;
        f358332n = EnumEntriesKt.m123683a(enumC86789fArrM272442a);
    }

    public EnumC86789f(String str, int i14) {
    }

    /* renamed from: a */
    public static final /* synthetic */ EnumC86789f[] m272442a() {
        return new EnumC86789f[]{f358322d, f358323e, f358324f, f358325g, f358326h, f358327i, f358328j, f358329k, f358330l};
    }

    public static EnumC86789f valueOf(String str) {
        return (EnumC86789f) Enum.valueOf(EnumC86789f.class, str);
    }

    public static EnumC86789f[] values() {
        return (EnumC86789f[]) f358331m.clone();
    }
}
