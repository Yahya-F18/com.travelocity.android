package e31;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import np3.InterfaceC55851c;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: PageProductLine.kt */
@Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\f\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\f¨\u0006\r"}, m122960d2 = {"Le31/f;", "", "<init>", "(Ljava/lang/String;I)V", "d", "e", PhoneLaunchActivity.TAG, "g", "h", "i", "j", "k", "l", "checkout_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: e31.f */
/* loaded from: classes16.dex */
public final class EnumC23900f {

    /* renamed from: d */
    @InterfaceC55851c("Lodging")
    public static final EnumC23900f f83858d = new EnumC23900f("Lodging", 0);

    /* renamed from: e */
    @InterfaceC55851c("Flight")
    public static final EnumC23900f f83859e = new EnumC23900f("Flight", 1);

    /* renamed from: f */
    @InterfaceC55851c("Car")
    public static final EnumC23900f f83860f = new EnumC23900f("Car", 2);

    /* renamed from: g */
    @InterfaceC55851c("Cruise")
    public static final EnumC23900f f83861g = new EnumC23900f("Cruise", 3);

    /* renamed from: h */
    @InterfaceC55851c("Activity")
    public static final EnumC23900f f83862h = new EnumC23900f("Activity", 4);

    /* renamed from: i */
    @InterfaceC55851c("Ground Transportation")
    public static final EnumC23900f f83863i = new EnumC23900f("GroundTransportation", 5);

    /* renamed from: j */
    @InterfaceC55851c("Package")
    public static final EnumC23900f f83864j = new EnumC23900f("Package", 6);

    /* renamed from: k */
    @InterfaceC55851c("Insurance")
    public static final EnumC23900f f83865k = new EnumC23900f("Insurance", 7);

    /* renamed from: l */
    @InterfaceC55851c("Rail")
    public static final EnumC23900f f83866l = new EnumC23900f("Rail", 8);

    /* renamed from: m */
    public static final /* synthetic */ EnumC23900f[] f83867m;

    /* renamed from: n */
    public static final /* synthetic */ EnumEntries f83868n;

    static {
        EnumC23900f[] enumC23900fArrM70305a = m70305a();
        f83867m = enumC23900fArrM70305a;
        f83868n = EnumEntriesKt.m123683a(enumC23900fArrM70305a);
    }

    public EnumC23900f(String str, int i14) {
    }

    /* renamed from: a */
    public static final /* synthetic */ EnumC23900f[] m70305a() {
        return new EnumC23900f[]{f83858d, f83859e, f83860f, f83861g, f83862h, f83863i, f83864j, f83865k, f83866l};
    }

    public static EnumC23900f valueOf(String str) {
        return (EnumC23900f) Enum.valueOf(EnumC23900f.class, str);
    }

    public static EnumC23900f[] values() {
        return (EnumC23900f[]) f83867m.clone();
    }
}
