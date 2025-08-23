package s61;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import np3.InterfaceC55851c;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: PageProductLine.kt */
@Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\f\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\f¨\u0006\r"}, m122960d2 = {"Ls61/d;", "", "<init>", "(Ljava/lang/String;I)V", "d", "e", PhoneLaunchActivity.TAG, "g", "h", "i", "j", "k", "l", "checkout_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: s61.d */
/* loaded from: classes16.dex */
public final class EnumC67957d {

    /* renamed from: d */
    @InterfaceC55851c("Lodging")
    public static final EnumC67957d f271777d = new EnumC67957d("Lodging", 0);

    /* renamed from: e */
    @InterfaceC55851c("Flight")
    public static final EnumC67957d f271778e = new EnumC67957d("Flight", 1);

    /* renamed from: f */
    @InterfaceC55851c("Car")
    public static final EnumC67957d f271779f = new EnumC67957d("Car", 2);

    /* renamed from: g */
    @InterfaceC55851c("Cruise")
    public static final EnumC67957d f271780g = new EnumC67957d("Cruise", 3);

    /* renamed from: h */
    @InterfaceC55851c("Activity")
    public static final EnumC67957d f271781h = new EnumC67957d("Activity", 4);

    /* renamed from: i */
    @InterfaceC55851c("Ground Transportation")
    public static final EnumC67957d f271782i = new EnumC67957d("GroundTransportation", 5);

    /* renamed from: j */
    @InterfaceC55851c("Package")
    public static final EnumC67957d f271783j = new EnumC67957d("Package", 6);

    /* renamed from: k */
    @InterfaceC55851c("Insurance")
    public static final EnumC67957d f271784k = new EnumC67957d("Insurance", 7);

    /* renamed from: l */
    @InterfaceC55851c("Rail")
    public static final EnumC67957d f271785l = new EnumC67957d("Rail", 8);

    /* renamed from: m */
    public static final /* synthetic */ EnumC67957d[] f271786m;

    /* renamed from: n */
    public static final /* synthetic */ EnumEntries f271787n;

    static {
        EnumC67957d[] enumC67957dArrM213382a = m213382a();
        f271786m = enumC67957dArrM213382a;
        f271787n = EnumEntriesKt.m123683a(enumC67957dArrM213382a);
    }

    public EnumC67957d(String str, int i14) {
    }

    /* renamed from: a */
    public static final /* synthetic */ EnumC67957d[] m213382a() {
        return new EnumC67957d[]{f271777d, f271778e, f271779f, f271780g, f271781h, f271782i, f271783j, f271784k, f271785l};
    }

    public static EnumC67957d valueOf(String str) {
        return (EnumC67957d) Enum.valueOf(EnumC67957d.class, str);
    }

    public static EnumC67957d[] values() {
        return (EnumC67957d[]) f271786m.clone();
    }
}
