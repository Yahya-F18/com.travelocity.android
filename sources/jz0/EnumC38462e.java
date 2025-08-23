package jz0;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import np3.InterfaceC55851c;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: PageProductLine.kt */
@Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\f\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\f¨\u0006\r"}, m122960d2 = {"Ljz0/e;", "", "<init>", "(Ljava/lang/String;I)V", "d", "e", PhoneLaunchActivity.TAG, "g", "h", "i", "j", "k", "l", "checkout_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: jz0.e */
/* loaded from: classes16.dex */
public final class EnumC38462e {

    /* renamed from: d */
    @InterfaceC55851c("Lodging")
    public static final EnumC38462e f148568d = new EnumC38462e("Lodging", 0);

    /* renamed from: e */
    @InterfaceC55851c("Flight")
    public static final EnumC38462e f148569e = new EnumC38462e("Flight", 1);

    /* renamed from: f */
    @InterfaceC55851c("Car")
    public static final EnumC38462e f148570f = new EnumC38462e("Car", 2);

    /* renamed from: g */
    @InterfaceC55851c("Cruise")
    public static final EnumC38462e f148571g = new EnumC38462e("Cruise", 3);

    /* renamed from: h */
    @InterfaceC55851c("Activity")
    public static final EnumC38462e f148572h = new EnumC38462e("Activity", 4);

    /* renamed from: i */
    @InterfaceC55851c("Ground Transportation")
    public static final EnumC38462e f148573i = new EnumC38462e("GroundTransportation", 5);

    /* renamed from: j */
    @InterfaceC55851c("Package")
    public static final EnumC38462e f148574j = new EnumC38462e("Package", 6);

    /* renamed from: k */
    @InterfaceC55851c("Insurance")
    public static final EnumC38462e f148575k = new EnumC38462e("Insurance", 7);

    /* renamed from: l */
    @InterfaceC55851c("Rail")
    public static final EnumC38462e f148576l = new EnumC38462e("Rail", 8);

    /* renamed from: m */
    public static final /* synthetic */ EnumC38462e[] f148577m;

    /* renamed from: n */
    public static final /* synthetic */ EnumEntries f148578n;

    static {
        EnumC38462e[] enumC38462eArrM115064a = m115064a();
        f148577m = enumC38462eArrM115064a;
        f148578n = EnumEntriesKt.m123683a(enumC38462eArrM115064a);
    }

    public EnumC38462e(String str, int i14) {
    }

    /* renamed from: a */
    public static final /* synthetic */ EnumC38462e[] m115064a() {
        return new EnumC38462e[]{f148568d, f148569e, f148570f, f148571g, f148572h, f148573i, f148574j, f148575k, f148576l};
    }

    public static EnumC38462e valueOf(String str) {
        return (EnumC38462e) Enum.valueOf(EnumC38462e.class, str);
    }

    public static EnumC38462e[] values() {
        return (EnumC38462e[]) f148577m.clone();
    }
}
