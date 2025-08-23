package nx0;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import np3.InterfaceC55851c;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: PageProductLine.kt */
@Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\f\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\f¨\u0006\r"}, m122960d2 = {"Lnx0/f;", "", "<init>", "(Ljava/lang/String;I)V", "d", "e", PhoneLaunchActivity.TAG, "g", "h", "i", "j", "k", "l", "checkout_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: nx0.f */
/* loaded from: classes16.dex */
public final class EnumC56375f {

    /* renamed from: d */
    @InterfaceC55851c("Lodging")
    public static final EnumC56375f f223427d = new EnumC56375f("Lodging", 0);

    /* renamed from: e */
    @InterfaceC55851c("Flight")
    public static final EnumC56375f f223428e = new EnumC56375f("Flight", 1);

    /* renamed from: f */
    @InterfaceC55851c("Car")
    public static final EnumC56375f f223429f = new EnumC56375f("Car", 2);

    /* renamed from: g */
    @InterfaceC55851c("Cruise")
    public static final EnumC56375f f223430g = new EnumC56375f("Cruise", 3);

    /* renamed from: h */
    @InterfaceC55851c("Activity")
    public static final EnumC56375f f223431h = new EnumC56375f("Activity", 4);

    /* renamed from: i */
    @InterfaceC55851c("Ground Transportation")
    public static final EnumC56375f f223432i = new EnumC56375f("GroundTransportation", 5);

    /* renamed from: j */
    @InterfaceC55851c("Package")
    public static final EnumC56375f f223433j = new EnumC56375f("Package", 6);

    /* renamed from: k */
    @InterfaceC55851c("Insurance")
    public static final EnumC56375f f223434k = new EnumC56375f("Insurance", 7);

    /* renamed from: l */
    @InterfaceC55851c("Rail")
    public static final EnumC56375f f223435l = new EnumC56375f("Rail", 8);

    /* renamed from: m */
    public static final /* synthetic */ EnumC56375f[] f223436m;

    /* renamed from: n */
    public static final /* synthetic */ EnumEntries f223437n;

    static {
        EnumC56375f[] enumC56375fArrM175631a = m175631a();
        f223436m = enumC56375fArrM175631a;
        f223437n = EnumEntriesKt.m123683a(enumC56375fArrM175631a);
    }

    public EnumC56375f(String str, int i14) {
    }

    /* renamed from: a */
    public static final /* synthetic */ EnumC56375f[] m175631a() {
        return new EnumC56375f[]{f223427d, f223428e, f223429f, f223430g, f223431h, f223432i, f223433j, f223434k, f223435l};
    }

    public static EnumC56375f valueOf(String str) {
        return (EnumC56375f) Enum.valueOf(EnumC56375f.class, str);
    }

    public static EnumC56375f[] values() {
        return (EnumC56375f[]) f223436m.clone();
    }
}
