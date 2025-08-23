package y71;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import np3.InterfaceC55851c;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: PageProductLine.kt */
@Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\f\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\f¨\u0006\r"}, m122960d2 = {"Ly71/f;", "", "<init>", "(Ljava/lang/String;I)V", "d", "e", PhoneLaunchActivity.TAG, "g", "h", "i", "j", "k", "l", "checkout_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: y71.f */
/* loaded from: classes16.dex */
public final class EnumC84922f {

    /* renamed from: d */
    @InterfaceC55851c("Lodging")
    public static final EnumC84922f f349737d = new EnumC84922f("Lodging", 0);

    /* renamed from: e */
    @InterfaceC55851c("Flight")
    public static final EnumC84922f f349738e = new EnumC84922f("Flight", 1);

    /* renamed from: f */
    @InterfaceC55851c("Car")
    public static final EnumC84922f f349739f = new EnumC84922f("Car", 2);

    /* renamed from: g */
    @InterfaceC55851c("Cruise")
    public static final EnumC84922f f349740g = new EnumC84922f("Cruise", 3);

    /* renamed from: h */
    @InterfaceC55851c("Activity")
    public static final EnumC84922f f349741h = new EnumC84922f("Activity", 4);

    /* renamed from: i */
    @InterfaceC55851c("Ground Transportation")
    public static final EnumC84922f f349742i = new EnumC84922f("GroundTransportation", 5);

    /* renamed from: j */
    @InterfaceC55851c("Package")
    public static final EnumC84922f f349743j = new EnumC84922f("Package", 6);

    /* renamed from: k */
    @InterfaceC55851c("Insurance")
    public static final EnumC84922f f349744k = new EnumC84922f("Insurance", 7);

    /* renamed from: l */
    @InterfaceC55851c("Rail")
    public static final EnumC84922f f349745l = new EnumC84922f("Rail", 8);

    /* renamed from: m */
    public static final /* synthetic */ EnumC84922f[] f349746m;

    /* renamed from: n */
    public static final /* synthetic */ EnumEntries f349747n;

    static {
        EnumC84922f[] enumC84922fArrM267146a = m267146a();
        f349746m = enumC84922fArrM267146a;
        f349747n = EnumEntriesKt.m123683a(enumC84922fArrM267146a);
    }

    public EnumC84922f(String str, int i14) {
    }

    /* renamed from: a */
    public static final /* synthetic */ EnumC84922f[] m267146a() {
        return new EnumC84922f[]{f349737d, f349738e, f349739f, f349740g, f349741h, f349742i, f349743j, f349744k, f349745l};
    }

    public static EnumC84922f valueOf(String str) {
        return (EnumC84922f) Enum.valueOf(EnumC84922f.class, str);
    }

    public static EnumC84922f[] values() {
        return (EnumC84922f[]) f349746m.clone();
    }
}
