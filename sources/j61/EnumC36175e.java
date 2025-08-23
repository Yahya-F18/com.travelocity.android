package j61;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import np3.InterfaceC55851c;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: PageProductLine.kt */
@Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\f\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\f¨\u0006\r"}, m122960d2 = {"Lj61/e;", "", "<init>", "(Ljava/lang/String;I)V", "d", "e", PhoneLaunchActivity.TAG, "g", "h", "i", "j", "k", "l", "checkout_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: j61.e */
/* loaded from: classes16.dex */
public final class EnumC36175e {

    /* renamed from: d */
    @InterfaceC55851c("Lodging")
    public static final EnumC36175e f138810d = new EnumC36175e("Lodging", 0);

    /* renamed from: e */
    @InterfaceC55851c("Flight")
    public static final EnumC36175e f138811e = new EnumC36175e("Flight", 1);

    /* renamed from: f */
    @InterfaceC55851c("Car")
    public static final EnumC36175e f138812f = new EnumC36175e("Car", 2);

    /* renamed from: g */
    @InterfaceC55851c("Cruise")
    public static final EnumC36175e f138813g = new EnumC36175e("Cruise", 3);

    /* renamed from: h */
    @InterfaceC55851c("Activity")
    public static final EnumC36175e f138814h = new EnumC36175e("Activity", 4);

    /* renamed from: i */
    @InterfaceC55851c("Ground Transportation")
    public static final EnumC36175e f138815i = new EnumC36175e("GroundTransportation", 5);

    /* renamed from: j */
    @InterfaceC55851c("Package")
    public static final EnumC36175e f138816j = new EnumC36175e("Package", 6);

    /* renamed from: k */
    @InterfaceC55851c("Insurance")
    public static final EnumC36175e f138817k = new EnumC36175e("Insurance", 7);

    /* renamed from: l */
    @InterfaceC55851c("Rail")
    public static final EnumC36175e f138818l = new EnumC36175e("Rail", 8);

    /* renamed from: m */
    public static final /* synthetic */ EnumC36175e[] f138819m;

    /* renamed from: n */
    public static final /* synthetic */ EnumEntries f138820n;

    static {
        EnumC36175e[] enumC36175eArrM108237a = m108237a();
        f138819m = enumC36175eArrM108237a;
        f138820n = EnumEntriesKt.m123683a(enumC36175eArrM108237a);
    }

    public EnumC36175e(String str, int i14) {
    }

    /* renamed from: a */
    public static final /* synthetic */ EnumC36175e[] m108237a() {
        return new EnumC36175e[]{f138810d, f138811e, f138812f, f138813g, f138814h, f138815i, f138816j, f138817k, f138818l};
    }

    public static EnumC36175e valueOf(String str) {
        return (EnumC36175e) Enum.valueOf(EnumC36175e.class, str);
    }

    public static EnumC36175e[] values() {
        return (EnumC36175e[]) f138819m.clone();
    }
}
