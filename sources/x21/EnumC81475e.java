package x21;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import np3.InterfaceC55851c;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: PageProductLine.kt */
@Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\f\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\f¨\u0006\r"}, m122960d2 = {"Lx21/e;", "", "<init>", "(Ljava/lang/String;I)V", "d", "e", PhoneLaunchActivity.TAG, "g", "h", "i", "j", "k", "l", "insurtech_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: x21.e */
/* loaded from: classes16.dex */
public final class EnumC81475e {

    /* renamed from: d */
    @InterfaceC55851c("Lodging")
    public static final EnumC81475e f336782d = new EnumC81475e("Lodging", 0);

    /* renamed from: e */
    @InterfaceC55851c("Flight")
    public static final EnumC81475e f336783e = new EnumC81475e("Flight", 1);

    /* renamed from: f */
    @InterfaceC55851c("Car")
    public static final EnumC81475e f336784f = new EnumC81475e("Car", 2);

    /* renamed from: g */
    @InterfaceC55851c("Cruise")
    public static final EnumC81475e f336785g = new EnumC81475e("Cruise", 3);

    /* renamed from: h */
    @InterfaceC55851c("Activity")
    public static final EnumC81475e f336786h = new EnumC81475e("Activity", 4);

    /* renamed from: i */
    @InterfaceC55851c("Ground Transportation")
    public static final EnumC81475e f336787i = new EnumC81475e("GroundTransportation", 5);

    /* renamed from: j */
    @InterfaceC55851c("Package")
    public static final EnumC81475e f336788j = new EnumC81475e("Package", 6);

    /* renamed from: k */
    @InterfaceC55851c("Insurance")
    public static final EnumC81475e f336789k = new EnumC81475e("Insurance", 7);

    /* renamed from: l */
    @InterfaceC55851c("Rail")
    public static final EnumC81475e f336790l = new EnumC81475e("Rail", 8);

    /* renamed from: m */
    public static final /* synthetic */ EnumC81475e[] f336791m;

    /* renamed from: n */
    public static final /* synthetic */ EnumEntries f336792n;

    static {
        EnumC81475e[] enumC81475eArrM258012a = m258012a();
        f336791m = enumC81475eArrM258012a;
        f336792n = EnumEntriesKt.m123683a(enumC81475eArrM258012a);
    }

    public EnumC81475e(String str, int i14) {
    }

    /* renamed from: a */
    public static final /* synthetic */ EnumC81475e[] m258012a() {
        return new EnumC81475e[]{f336782d, f336783e, f336784f, f336785g, f336786h, f336787i, f336788j, f336789k, f336790l};
    }

    public static EnumC81475e valueOf(String str) {
        return (EnumC81475e) Enum.valueOf(EnumC81475e.class, str);
    }

    public static EnumC81475e[] values() {
        return (EnumC81475e[]) f336791m.clone();
    }
}
