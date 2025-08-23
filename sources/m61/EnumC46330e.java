package m61;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import np3.InterfaceC55851c;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: PageProductLine.kt */
@Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\f\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\f¨\u0006\r"}, m122960d2 = {"Lm61/e;", "", "<init>", "(Ljava/lang/String;I)V", "d", "e", PhoneLaunchActivity.TAG, "g", "h", "i", "j", "k", "l", "checkout_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: m61.e */
/* loaded from: classes16.dex */
public final class EnumC46330e {

    /* renamed from: d */
    @InterfaceC55851c("Lodging")
    public static final EnumC46330e f185750d = new EnumC46330e("Lodging", 0);

    /* renamed from: e */
    @InterfaceC55851c("Flight")
    public static final EnumC46330e f185751e = new EnumC46330e("Flight", 1);

    /* renamed from: f */
    @InterfaceC55851c("Car")
    public static final EnumC46330e f185752f = new EnumC46330e("Car", 2);

    /* renamed from: g */
    @InterfaceC55851c("Cruise")
    public static final EnumC46330e f185753g = new EnumC46330e("Cruise", 3);

    /* renamed from: h */
    @InterfaceC55851c("Activity")
    public static final EnumC46330e f185754h = new EnumC46330e("Activity", 4);

    /* renamed from: i */
    @InterfaceC55851c("Ground Transportation")
    public static final EnumC46330e f185755i = new EnumC46330e("GroundTransportation", 5);

    /* renamed from: j */
    @InterfaceC55851c("Package")
    public static final EnumC46330e f185756j = new EnumC46330e("Package", 6);

    /* renamed from: k */
    @InterfaceC55851c("Insurance")
    public static final EnumC46330e f185757k = new EnumC46330e("Insurance", 7);

    /* renamed from: l */
    @InterfaceC55851c("Rail")
    public static final EnumC46330e f185758l = new EnumC46330e("Rail", 8);

    /* renamed from: m */
    public static final /* synthetic */ EnumC46330e[] f185759m;

    /* renamed from: n */
    public static final /* synthetic */ EnumEntries f185760n;

    static {
        EnumC46330e[] enumC46330eArrM145965a = m145965a();
        f185759m = enumC46330eArrM145965a;
        f185760n = EnumEntriesKt.m123683a(enumC46330eArrM145965a);
    }

    public EnumC46330e(String str, int i14) {
    }

    /* renamed from: a */
    public static final /* synthetic */ EnumC46330e[] m145965a() {
        return new EnumC46330e[]{f185750d, f185751e, f185752f, f185753g, f185754h, f185755i, f185756j, f185757k, f185758l};
    }

    public static EnumC46330e valueOf(String str) {
        return (EnumC46330e) Enum.valueOf(EnumC46330e.class, str);
    }

    public static EnumC46330e[] values() {
        return (EnumC46330e[]) f185759m.clone();
    }
}
