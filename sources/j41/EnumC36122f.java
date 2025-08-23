package j41;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import np3.InterfaceC55851c;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: PageProductLine.kt */
@Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\f\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\f¨\u0006\r"}, m122960d2 = {"Lj41/f;", "", "<init>", "(Ljava/lang/String;I)V", "d", "e", PhoneLaunchActivity.TAG, "g", "h", "i", "j", "k", "l", "checkout_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: j41.f */
/* loaded from: classes16.dex */
public final class EnumC36122f {

    /* renamed from: d */
    @InterfaceC55851c("Lodging")
    public static final EnumC36122f f138615d = new EnumC36122f("Lodging", 0);

    /* renamed from: e */
    @InterfaceC55851c("Flight")
    public static final EnumC36122f f138616e = new EnumC36122f("Flight", 1);

    /* renamed from: f */
    @InterfaceC55851c("Car")
    public static final EnumC36122f f138617f = new EnumC36122f("Car", 2);

    /* renamed from: g */
    @InterfaceC55851c("Cruise")
    public static final EnumC36122f f138618g = new EnumC36122f("Cruise", 3);

    /* renamed from: h */
    @InterfaceC55851c("Activity")
    public static final EnumC36122f f138619h = new EnumC36122f("Activity", 4);

    /* renamed from: i */
    @InterfaceC55851c("Ground Transportation")
    public static final EnumC36122f f138620i = new EnumC36122f("GroundTransportation", 5);

    /* renamed from: j */
    @InterfaceC55851c("Package")
    public static final EnumC36122f f138621j = new EnumC36122f("Package", 6);

    /* renamed from: k */
    @InterfaceC55851c("Insurance")
    public static final EnumC36122f f138622k = new EnumC36122f("Insurance", 7);

    /* renamed from: l */
    @InterfaceC55851c("Rail")
    public static final EnumC36122f f138623l = new EnumC36122f("Rail", 8);

    /* renamed from: m */
    public static final /* synthetic */ EnumC36122f[] f138624m;

    /* renamed from: n */
    public static final /* synthetic */ EnumEntries f138625n;

    static {
        EnumC36122f[] enumC36122fArrM108147a = m108147a();
        f138624m = enumC36122fArrM108147a;
        f138625n = EnumEntriesKt.m123683a(enumC36122fArrM108147a);
    }

    public EnumC36122f(String str, int i14) {
    }

    /* renamed from: a */
    public static final /* synthetic */ EnumC36122f[] m108147a() {
        return new EnumC36122f[]{f138615d, f138616e, f138617f, f138618g, f138619h, f138620i, f138621j, f138622k, f138623l};
    }

    public static EnumC36122f valueOf(String str) {
        return (EnumC36122f) Enum.valueOf(EnumC36122f.class, str);
    }

    public static EnumC36122f[] values() {
        return (EnumC36122f[]) f138624m.clone();
    }
}
