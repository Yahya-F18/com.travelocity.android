package s21;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import np3.InterfaceC55851c;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: PageProductLine.kt */
@Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\f\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\f¨\u0006\r"}, m122960d2 = {"Ls21/e;", "", "<init>", "(Ljava/lang/String;I)V", "d", "e", PhoneLaunchActivity.TAG, "g", "h", "i", "j", "k", "l", "insurtech_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: s21.e */
/* loaded from: classes16.dex */
public final class EnumC67115e {

    /* renamed from: d */
    @InterfaceC55851c("Lodging")
    public static final EnumC67115e f268695d = new EnumC67115e("Lodging", 0);

    /* renamed from: e */
    @InterfaceC55851c("Flight")
    public static final EnumC67115e f268696e = new EnumC67115e("Flight", 1);

    /* renamed from: f */
    @InterfaceC55851c("Car")
    public static final EnumC67115e f268697f = new EnumC67115e("Car", 2);

    /* renamed from: g */
    @InterfaceC55851c("Cruise")
    public static final EnumC67115e f268698g = new EnumC67115e("Cruise", 3);

    /* renamed from: h */
    @InterfaceC55851c("Activity")
    public static final EnumC67115e f268699h = new EnumC67115e("Activity", 4);

    /* renamed from: i */
    @InterfaceC55851c("Ground Transportation")
    public static final EnumC67115e f268700i = new EnumC67115e("GroundTransportation", 5);

    /* renamed from: j */
    @InterfaceC55851c("Package")
    public static final EnumC67115e f268701j = new EnumC67115e("Package", 6);

    /* renamed from: k */
    @InterfaceC55851c("Insurance")
    public static final EnumC67115e f268702k = new EnumC67115e("Insurance", 7);

    /* renamed from: l */
    @InterfaceC55851c("Rail")
    public static final EnumC67115e f268703l = new EnumC67115e("Rail", 8);

    /* renamed from: m */
    public static final /* synthetic */ EnumC67115e[] f268704m;

    /* renamed from: n */
    public static final /* synthetic */ EnumEntries f268705n;

    static {
        EnumC67115e[] enumC67115eArrM210451a = m210451a();
        f268704m = enumC67115eArrM210451a;
        f268705n = EnumEntriesKt.m123683a(enumC67115eArrM210451a);
    }

    public EnumC67115e(String str, int i14) {
    }

    /* renamed from: a */
    public static final /* synthetic */ EnumC67115e[] m210451a() {
        return new EnumC67115e[]{f268695d, f268696e, f268697f, f268698g, f268699h, f268700i, f268701j, f268702k, f268703l};
    }

    public static EnumC67115e valueOf(String str) {
        return (EnumC67115e) Enum.valueOf(EnumC67115e.class, str);
    }

    public static EnumC67115e[] values() {
        return (EnumC67115e[]) f268704m.clone();
    }
}
