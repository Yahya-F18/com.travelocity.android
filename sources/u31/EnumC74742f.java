package u31;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import np3.InterfaceC55851c;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: PageProductLine.kt */
@Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\f\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\f¨\u0006\r"}, m122960d2 = {"Lu31/f;", "", "<init>", "(Ljava/lang/String;I)V", "d", "e", PhoneLaunchActivity.TAG, "g", "h", "i", "j", "k", "l", "common_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: u31.f */
/* loaded from: classes16.dex */
public final class EnumC74742f {

    /* renamed from: d */
    @InterfaceC55851c("Lodging")
    public static final EnumC74742f f302242d = new EnumC74742f("Lodging", 0);

    /* renamed from: e */
    @InterfaceC55851c("Flight")
    public static final EnumC74742f f302243e = new EnumC74742f("Flight", 1);

    /* renamed from: f */
    @InterfaceC55851c("Car")
    public static final EnumC74742f f302244f = new EnumC74742f("Car", 2);

    /* renamed from: g */
    @InterfaceC55851c("Cruise")
    public static final EnumC74742f f302245g = new EnumC74742f("Cruise", 3);

    /* renamed from: h */
    @InterfaceC55851c("Activity")
    public static final EnumC74742f f302246h = new EnumC74742f("Activity", 4);

    /* renamed from: i */
    @InterfaceC55851c("Ground Transportation")
    public static final EnumC74742f f302247i = new EnumC74742f("GroundTransportation", 5);

    /* renamed from: j */
    @InterfaceC55851c("Package")
    public static final EnumC74742f f302248j = new EnumC74742f("Package", 6);

    /* renamed from: k */
    @InterfaceC55851c("Insurance")
    public static final EnumC74742f f302249k = new EnumC74742f("Insurance", 7);

    /* renamed from: l */
    @InterfaceC55851c("Rail")
    public static final EnumC74742f f302250l = new EnumC74742f("Rail", 8);

    /* renamed from: m */
    public static final /* synthetic */ EnumC74742f[] f302251m;

    /* renamed from: n */
    public static final /* synthetic */ EnumEntries f302252n;

    static {
        EnumC74742f[] enumC74742fArrM235022a = m235022a();
        f302251m = enumC74742fArrM235022a;
        f302252n = EnumEntriesKt.m123683a(enumC74742fArrM235022a);
    }

    public EnumC74742f(String str, int i14) {
    }

    /* renamed from: a */
    public static final /* synthetic */ EnumC74742f[] m235022a() {
        return new EnumC74742f[]{f302242d, f302243e, f302244f, f302245g, f302246h, f302247i, f302248j, f302249k, f302250l};
    }

    public static EnumC74742f valueOf(String str) {
        return (EnumC74742f) Enum.valueOf(EnumC74742f.class, str);
    }

    public static EnumC74742f[] values() {
        return (EnumC74742f[]) f302251m.clone();
    }
}
