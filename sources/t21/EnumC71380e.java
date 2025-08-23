package t21;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import np3.InterfaceC55851c;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: PageProductLine.kt */
@Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\f\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\f¨\u0006\r"}, m122960d2 = {"Lt21/e;", "", "<init>", "(Ljava/lang/String;I)V", "d", "e", PhoneLaunchActivity.TAG, "g", "h", "i", "j", "k", "l", "insurtech_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: t21.e */
/* loaded from: classes16.dex */
public final class EnumC71380e {

    /* renamed from: d */
    @InterfaceC55851c("Lodging")
    public static final EnumC71380e f286101d = new EnumC71380e("Lodging", 0);

    /* renamed from: e */
    @InterfaceC55851c("Flight")
    public static final EnumC71380e f286102e = new EnumC71380e("Flight", 1);

    /* renamed from: f */
    @InterfaceC55851c("Car")
    public static final EnumC71380e f286103f = new EnumC71380e("Car", 2);

    /* renamed from: g */
    @InterfaceC55851c("Cruise")
    public static final EnumC71380e f286104g = new EnumC71380e("Cruise", 3);

    /* renamed from: h */
    @InterfaceC55851c("Activity")
    public static final EnumC71380e f286105h = new EnumC71380e("Activity", 4);

    /* renamed from: i */
    @InterfaceC55851c("Ground Transportation")
    public static final EnumC71380e f286106i = new EnumC71380e("GroundTransportation", 5);

    /* renamed from: j */
    @InterfaceC55851c("Package")
    public static final EnumC71380e f286107j = new EnumC71380e("Package", 6);

    /* renamed from: k */
    @InterfaceC55851c("Insurance")
    public static final EnumC71380e f286108k = new EnumC71380e("Insurance", 7);

    /* renamed from: l */
    @InterfaceC55851c("Rail")
    public static final EnumC71380e f286109l = new EnumC71380e("Rail", 8);

    /* renamed from: m */
    public static final /* synthetic */ EnumC71380e[] f286110m;

    /* renamed from: n */
    public static final /* synthetic */ EnumEntries f286111n;

    static {
        EnumC71380e[] enumC71380eArrM223269a = m223269a();
        f286110m = enumC71380eArrM223269a;
        f286111n = EnumEntriesKt.m123683a(enumC71380eArrM223269a);
    }

    public EnumC71380e(String str, int i14) {
    }

    /* renamed from: a */
    public static final /* synthetic */ EnumC71380e[] m223269a() {
        return new EnumC71380e[]{f286101d, f286102e, f286103f, f286104g, f286105h, f286106i, f286107j, f286108k, f286109l};
    }

    public static EnumC71380e valueOf(String str) {
        return (EnumC71380e) Enum.valueOf(EnumC71380e.class, str);
    }

    public static EnumC71380e[] values() {
        return (EnumC71380e[]) f286110m.clone();
    }
}
