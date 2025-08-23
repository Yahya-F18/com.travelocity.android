package f31;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import np3.InterfaceC55851c;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: PageProductLine.kt */
@Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\f\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\f¨\u0006\r"}, m122960d2 = {"Lf31/f;", "", "<init>", "(Ljava/lang/String;I)V", "d", "e", PhoneLaunchActivity.TAG, "g", "h", "i", "j", "k", "l", "checkout_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: f31.f */
/* loaded from: classes16.dex */
public final class EnumC26325f {

    /* renamed from: d */
    @InterfaceC55851c("Lodging")
    public static final EnumC26325f f95704d = new EnumC26325f("Lodging", 0);

    /* renamed from: e */
    @InterfaceC55851c("Flight")
    public static final EnumC26325f f95705e = new EnumC26325f("Flight", 1);

    /* renamed from: f */
    @InterfaceC55851c("Car")
    public static final EnumC26325f f95706f = new EnumC26325f("Car", 2);

    /* renamed from: g */
    @InterfaceC55851c("Cruise")
    public static final EnumC26325f f95707g = new EnumC26325f("Cruise", 3);

    /* renamed from: h */
    @InterfaceC55851c("Activity")
    public static final EnumC26325f f95708h = new EnumC26325f("Activity", 4);

    /* renamed from: i */
    @InterfaceC55851c("Ground Transportation")
    public static final EnumC26325f f95709i = new EnumC26325f("GroundTransportation", 5);

    /* renamed from: j */
    @InterfaceC55851c("Package")
    public static final EnumC26325f f95710j = new EnumC26325f("Package", 6);

    /* renamed from: k */
    @InterfaceC55851c("Insurance")
    public static final EnumC26325f f95711k = new EnumC26325f("Insurance", 7);

    /* renamed from: l */
    @InterfaceC55851c("Rail")
    public static final EnumC26325f f95712l = new EnumC26325f("Rail", 8);

    /* renamed from: m */
    public static final /* synthetic */ EnumC26325f[] f95713m;

    /* renamed from: n */
    public static final /* synthetic */ EnumEntries f95714n;

    static {
        EnumC26325f[] enumC26325fArrM78249a = m78249a();
        f95713m = enumC26325fArrM78249a;
        f95714n = EnumEntriesKt.m123683a(enumC26325fArrM78249a);
    }

    public EnumC26325f(String str, int i14) {
    }

    /* renamed from: a */
    public static final /* synthetic */ EnumC26325f[] m78249a() {
        return new EnumC26325f[]{f95704d, f95705e, f95706f, f95707g, f95708h, f95709i, f95710j, f95711k, f95712l};
    }

    public static EnumC26325f valueOf(String str) {
        return (EnumC26325f) Enum.valueOf(EnumC26325f.class, str);
    }

    public static EnumC26325f[] values() {
        return (EnumC26325f[]) f95713m.clone();
    }
}
