package z71;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import np3.InterfaceC55851c;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: PageProductLine.kt */
@Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\f\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\f¨\u0006\r"}, m122960d2 = {"Lz71/f;", "", "<init>", "(Ljava/lang/String;I)V", "d", "e", PhoneLaunchActivity.TAG, "g", "h", "i", "j", "k", "l", "checkout_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: z71.f */
/* loaded from: classes16.dex */
public final class EnumC86910f {

    /* renamed from: d */
    @InterfaceC55851c("Lodging")
    public static final EnumC86910f f358854d = new EnumC86910f("Lodging", 0);

    /* renamed from: e */
    @InterfaceC55851c("Flight")
    public static final EnumC86910f f358855e = new EnumC86910f("Flight", 1);

    /* renamed from: f */
    @InterfaceC55851c("Car")
    public static final EnumC86910f f358856f = new EnumC86910f("Car", 2);

    /* renamed from: g */
    @InterfaceC55851c("Cruise")
    public static final EnumC86910f f358857g = new EnumC86910f("Cruise", 3);

    /* renamed from: h */
    @InterfaceC55851c("Activity")
    public static final EnumC86910f f358858h = new EnumC86910f("Activity", 4);

    /* renamed from: i */
    @InterfaceC55851c("Ground Transportation")
    public static final EnumC86910f f358859i = new EnumC86910f("GroundTransportation", 5);

    /* renamed from: j */
    @InterfaceC55851c("Package")
    public static final EnumC86910f f358860j = new EnumC86910f("Package", 6);

    /* renamed from: k */
    @InterfaceC55851c("Insurance")
    public static final EnumC86910f f358861k = new EnumC86910f("Insurance", 7);

    /* renamed from: l */
    @InterfaceC55851c("Rail")
    public static final EnumC86910f f358862l = new EnumC86910f("Rail", 8);

    /* renamed from: m */
    public static final /* synthetic */ EnumC86910f[] f358863m;

    /* renamed from: n */
    public static final /* synthetic */ EnumEntries f358864n;

    static {
        EnumC86910f[] enumC86910fArrM272724a = m272724a();
        f358863m = enumC86910fArrM272724a;
        f358864n = EnumEntriesKt.m123683a(enumC86910fArrM272724a);
    }

    public EnumC86910f(String str, int i14) {
    }

    /* renamed from: a */
    public static final /* synthetic */ EnumC86910f[] m272724a() {
        return new EnumC86910f[]{f358854d, f358855e, f358856f, f358857g, f358858h, f358859i, f358860j, f358861k, f358862l};
    }

    public static EnumC86910f valueOf(String str) {
        return (EnumC86910f) Enum.valueOf(EnumC86910f.class, str);
    }

    public static EnumC86910f[] values() {
        return (EnumC86910f[]) f358863m.clone();
    }
}
