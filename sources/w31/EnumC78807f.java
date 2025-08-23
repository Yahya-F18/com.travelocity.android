package w31;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import np3.InterfaceC55851c;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: PageProductLine.kt */
@Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\f\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\f¨\u0006\r"}, m122960d2 = {"Lw31/f;", "", "<init>", "(Ljava/lang/String;I)V", "d", "e", PhoneLaunchActivity.TAG, "g", "h", "i", "j", "k", "l", "common_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: w31.f */
/* loaded from: classes16.dex */
public final class EnumC78807f {

    /* renamed from: d */
    @InterfaceC55851c("Lodging")
    public static final EnumC78807f f323382d = new EnumC78807f("Lodging", 0);

    /* renamed from: e */
    @InterfaceC55851c("Flight")
    public static final EnumC78807f f323383e = new EnumC78807f("Flight", 1);

    /* renamed from: f */
    @InterfaceC55851c("Car")
    public static final EnumC78807f f323384f = new EnumC78807f("Car", 2);

    /* renamed from: g */
    @InterfaceC55851c("Cruise")
    public static final EnumC78807f f323385g = new EnumC78807f("Cruise", 3);

    /* renamed from: h */
    @InterfaceC55851c("Activity")
    public static final EnumC78807f f323386h = new EnumC78807f("Activity", 4);

    /* renamed from: i */
    @InterfaceC55851c("Ground Transportation")
    public static final EnumC78807f f323387i = new EnumC78807f("GroundTransportation", 5);

    /* renamed from: j */
    @InterfaceC55851c("Package")
    public static final EnumC78807f f323388j = new EnumC78807f("Package", 6);

    /* renamed from: k */
    @InterfaceC55851c("Insurance")
    public static final EnumC78807f f323389k = new EnumC78807f("Insurance", 7);

    /* renamed from: l */
    @InterfaceC55851c("Rail")
    public static final EnumC78807f f323390l = new EnumC78807f("Rail", 8);

    /* renamed from: m */
    public static final /* synthetic */ EnumC78807f[] f323391m;

    /* renamed from: n */
    public static final /* synthetic */ EnumEntries f323392n;

    static {
        EnumC78807f[] enumC78807fArrM247465a = m247465a();
        f323391m = enumC78807fArrM247465a;
        f323392n = EnumEntriesKt.m123683a(enumC78807fArrM247465a);
    }

    public EnumC78807f(String str, int i14) {
    }

    /* renamed from: a */
    public static final /* synthetic */ EnumC78807f[] m247465a() {
        return new EnumC78807f[]{f323382d, f323383e, f323384f, f323385g, f323386h, f323387i, f323388j, f323389k, f323390l};
    }

    public static EnumC78807f valueOf(String str) {
        return (EnumC78807f) Enum.valueOf(EnumC78807f.class, str);
    }

    public static EnumC78807f[] values() {
        return (EnumC78807f[]) f323391m.clone();
    }
}
