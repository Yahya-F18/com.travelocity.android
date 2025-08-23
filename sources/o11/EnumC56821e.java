package o11;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import np3.InterfaceC55851c;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: PageProductLine.kt */
@Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\f\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\f¨\u0006\r"}, m122960d2 = {"Lo11/e;", "", "<init>", "(Ljava/lang/String;I)V", "d", "e", PhoneLaunchActivity.TAG, "g", "h", "i", "j", "k", "l", "checkout_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: o11.e */
/* loaded from: classes16.dex */
public final class EnumC56821e {

    /* renamed from: d */
    @InterfaceC55851c("Lodging")
    public static final EnumC56821e f225068d = new EnumC56821e("Lodging", 0);

    /* renamed from: e */
    @InterfaceC55851c("Flight")
    public static final EnumC56821e f225069e = new EnumC56821e("Flight", 1);

    /* renamed from: f */
    @InterfaceC55851c("Car")
    public static final EnumC56821e f225070f = new EnumC56821e("Car", 2);

    /* renamed from: g */
    @InterfaceC55851c("Cruise")
    public static final EnumC56821e f225071g = new EnumC56821e("Cruise", 3);

    /* renamed from: h */
    @InterfaceC55851c("Activity")
    public static final EnumC56821e f225072h = new EnumC56821e("Activity", 4);

    /* renamed from: i */
    @InterfaceC55851c("Ground Transportation")
    public static final EnumC56821e f225073i = new EnumC56821e("GroundTransportation", 5);

    /* renamed from: j */
    @InterfaceC55851c("Package")
    public static final EnumC56821e f225074j = new EnumC56821e("Package", 6);

    /* renamed from: k */
    @InterfaceC55851c("Insurance")
    public static final EnumC56821e f225075k = new EnumC56821e("Insurance", 7);

    /* renamed from: l */
    @InterfaceC55851c("Rail")
    public static final EnumC56821e f225076l = new EnumC56821e("Rail", 8);

    /* renamed from: m */
    public static final /* synthetic */ EnumC56821e[] f225077m;

    /* renamed from: n */
    public static final /* synthetic */ EnumEntries f225078n;

    static {
        EnumC56821e[] enumC56821eArrM177192a = m177192a();
        f225077m = enumC56821eArrM177192a;
        f225078n = EnumEntriesKt.m123683a(enumC56821eArrM177192a);
    }

    public EnumC56821e(String str, int i14) {
    }

    /* renamed from: a */
    public static final /* synthetic */ EnumC56821e[] m177192a() {
        return new EnumC56821e[]{f225068d, f225069e, f225070f, f225071g, f225072h, f225073i, f225074j, f225075k, f225076l};
    }

    public static EnumC56821e valueOf(String str) {
        return (EnumC56821e) Enum.valueOf(EnumC56821e.class, str);
    }

    public static EnumC56821e[] values() {
        return (EnumC56821e[]) f225077m.clone();
    }
}
