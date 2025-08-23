package g11;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import np3.InterfaceC55851c;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: PageProductLine.kt */
@Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\f\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\f¨\u0006\r"}, m122960d2 = {"Lg11/g;", "", "<init>", "(Ljava/lang/String;I)V", "d", "e", PhoneLaunchActivity.TAG, "g", "h", "i", "j", "k", "l", "checkout_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: g11.g */
/* loaded from: classes16.dex */
public final class EnumC28715g {

    /* renamed from: d */
    @InterfaceC55851c("Lodging")
    public static final EnumC28715g f106580d = new EnumC28715g("Lodging", 0);

    /* renamed from: e */
    @InterfaceC55851c("Flight")
    public static final EnumC28715g f106581e = new EnumC28715g("Flight", 1);

    /* renamed from: f */
    @InterfaceC55851c("Car")
    public static final EnumC28715g f106582f = new EnumC28715g("Car", 2);

    /* renamed from: g */
    @InterfaceC55851c("Cruise")
    public static final EnumC28715g f106583g = new EnumC28715g("Cruise", 3);

    /* renamed from: h */
    @InterfaceC55851c("Activity")
    public static final EnumC28715g f106584h = new EnumC28715g("Activity", 4);

    /* renamed from: i */
    @InterfaceC55851c("Ground Transportation")
    public static final EnumC28715g f106585i = new EnumC28715g("GroundTransportation", 5);

    /* renamed from: j */
    @InterfaceC55851c("Package")
    public static final EnumC28715g f106586j = new EnumC28715g("Package", 6);

    /* renamed from: k */
    @InterfaceC55851c("Insurance")
    public static final EnumC28715g f106587k = new EnumC28715g("Insurance", 7);

    /* renamed from: l */
    @InterfaceC55851c("Rail")
    public static final EnumC28715g f106588l = new EnumC28715g("Rail", 8);

    /* renamed from: m */
    public static final /* synthetic */ EnumC28715g[] f106589m;

    /* renamed from: n */
    public static final /* synthetic */ EnumEntries f106590n;

    static {
        EnumC28715g[] enumC28715gArrM85587a = m85587a();
        f106589m = enumC28715gArrM85587a;
        f106590n = EnumEntriesKt.m123683a(enumC28715gArrM85587a);
    }

    public EnumC28715g(String str, int i14) {
    }

    /* renamed from: a */
    public static final /* synthetic */ EnumC28715g[] m85587a() {
        return new EnumC28715g[]{f106580d, f106581e, f106582f, f106583g, f106584h, f106585i, f106586j, f106587k, f106588l};
    }

    public static EnumC28715g valueOf(String str) {
        return (EnumC28715g) Enum.valueOf(EnumC28715g.class, str);
    }

    public static EnumC28715g[] values() {
        return (EnumC28715g[]) f106589m.clone();
    }
}
