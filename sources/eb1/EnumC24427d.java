package eb1;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import np3.InterfaceC55851c;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: PageProductLine.kt */
@Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\f\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\f¨\u0006\r"}, m122960d2 = {"Leb1/d;", "", "<init>", "(Ljava/lang/String;I)V", "d", "e", PhoneLaunchActivity.TAG, "g", "h", "i", "j", "k", "l", "common_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: eb1.d */
/* loaded from: classes16.dex */
public final class EnumC24427d {

    /* renamed from: d */
    @InterfaceC55851c("Lodging")
    public static final EnumC24427d f86912d = new EnumC24427d("Lodging", 0);

    /* renamed from: e */
    @InterfaceC55851c("Flight")
    public static final EnumC24427d f86913e = new EnumC24427d("Flight", 1);

    /* renamed from: f */
    @InterfaceC55851c("Car")
    public static final EnumC24427d f86914f = new EnumC24427d("Car", 2);

    /* renamed from: g */
    @InterfaceC55851c("Cruise")
    public static final EnumC24427d f86915g = new EnumC24427d("Cruise", 3);

    /* renamed from: h */
    @InterfaceC55851c("Activity")
    public static final EnumC24427d f86916h = new EnumC24427d("Activity", 4);

    /* renamed from: i */
    @InterfaceC55851c("Ground Transportation")
    public static final EnumC24427d f86917i = new EnumC24427d("GroundTransportation", 5);

    /* renamed from: j */
    @InterfaceC55851c("Package")
    public static final EnumC24427d f86918j = new EnumC24427d("Package", 6);

    /* renamed from: k */
    @InterfaceC55851c("Insurance")
    public static final EnumC24427d f86919k = new EnumC24427d("Insurance", 7);

    /* renamed from: l */
    @InterfaceC55851c("Rail")
    public static final EnumC24427d f86920l = new EnumC24427d("Rail", 8);

    /* renamed from: m */
    public static final /* synthetic */ EnumC24427d[] f86921m;

    /* renamed from: n */
    public static final /* synthetic */ EnumEntries f86922n;

    static {
        EnumC24427d[] enumC24427dArrM72163a = m72163a();
        f86921m = enumC24427dArrM72163a;
        f86922n = EnumEntriesKt.m123683a(enumC24427dArrM72163a);
    }

    public EnumC24427d(String str, int i14) {
    }

    /* renamed from: a */
    public static final /* synthetic */ EnumC24427d[] m72163a() {
        return new EnumC24427d[]{f86912d, f86913e, f86914f, f86915g, f86916h, f86917i, f86918j, f86919k, f86920l};
    }

    public static EnumC24427d valueOf(String str) {
        return (EnumC24427d) Enum.valueOf(EnumC24427d.class, str);
    }

    public static EnumC24427d[] values() {
        return (EnumC24427d[]) f86921m.clone();
    }
}
