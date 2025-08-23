package h61;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import np3.InterfaceC55851c;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: PageProductLine.kt */
@Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\f\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\f¨\u0006\r"}, m122960d2 = {"Lh61/f;", "", "<init>", "(Ljava/lang/String;I)V", "d", "e", PhoneLaunchActivity.TAG, "g", "h", "i", "j", "k", "l", "analytics_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: h61.f */
/* loaded from: classes16.dex */
public final class EnumC31453f {

    /* renamed from: d */
    @InterfaceC55851c("Lodging")
    public static final EnumC31453f f117942d = new EnumC31453f("Lodging", 0);

    /* renamed from: e */
    @InterfaceC55851c("Flight")
    public static final EnumC31453f f117943e = new EnumC31453f("Flight", 1);

    /* renamed from: f */
    @InterfaceC55851c("Car")
    public static final EnumC31453f f117944f = new EnumC31453f("Car", 2);

    /* renamed from: g */
    @InterfaceC55851c("Cruise")
    public static final EnumC31453f f117945g = new EnumC31453f("Cruise", 3);

    /* renamed from: h */
    @InterfaceC55851c("Activity")
    public static final EnumC31453f f117946h = new EnumC31453f("Activity", 4);

    /* renamed from: i */
    @InterfaceC55851c("Ground Transportation")
    public static final EnumC31453f f117947i = new EnumC31453f("GroundTransportation", 5);

    /* renamed from: j */
    @InterfaceC55851c("Package")
    public static final EnumC31453f f117948j = new EnumC31453f("Package", 6);

    /* renamed from: k */
    @InterfaceC55851c("Insurance")
    public static final EnumC31453f f117949k = new EnumC31453f("Insurance", 7);

    /* renamed from: l */
    @InterfaceC55851c("Rail")
    public static final EnumC31453f f117950l = new EnumC31453f("Rail", 8);

    /* renamed from: m */
    public static final /* synthetic */ EnumC31453f[] f117951m;

    /* renamed from: n */
    public static final /* synthetic */ EnumEntries f117952n;

    static {
        EnumC31453f[] enumC31453fArrM93603a = m93603a();
        f117951m = enumC31453fArrM93603a;
        f117952n = EnumEntriesKt.m123683a(enumC31453fArrM93603a);
    }

    public EnumC31453f(String str, int i14) {
    }

    /* renamed from: a */
    public static final /* synthetic */ EnumC31453f[] m93603a() {
        return new EnumC31453f[]{f117942d, f117943e, f117944f, f117945g, f117946h, f117947i, f117948j, f117949k, f117950l};
    }

    public static EnumC31453f valueOf(String str) {
        return (EnumC31453f) Enum.valueOf(EnumC31453f.class, str);
    }

    public static EnumC31453f[] values() {
        return (EnumC31453f[]) f117951m.clone();
    }
}
