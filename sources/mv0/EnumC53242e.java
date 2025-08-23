package mv0;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import np3.InterfaceC55851c;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: PageProductLine.kt */
@Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\f\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\f¨\u0006\r"}, m122960d2 = {"Lmv0/e;", "", "<init>", "(Ljava/lang/String;I)V", "d", "e", PhoneLaunchActivity.TAG, "g", "h", "i", "j", "k", "l", "analytics_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: mv0.e */
/* loaded from: classes16.dex */
public final class EnumC53242e {

    /* renamed from: d */
    @InterfaceC55851c("Lodging")
    public static final EnumC53242e f213497d = new EnumC53242e("Lodging", 0);

    /* renamed from: e */
    @InterfaceC55851c("Flight")
    public static final EnumC53242e f213498e = new EnumC53242e("Flight", 1);

    /* renamed from: f */
    @InterfaceC55851c("Car")
    public static final EnumC53242e f213499f = new EnumC53242e("Car", 2);

    /* renamed from: g */
    @InterfaceC55851c("Cruise")
    public static final EnumC53242e f213500g = new EnumC53242e("Cruise", 3);

    /* renamed from: h */
    @InterfaceC55851c("Activity")
    public static final EnumC53242e f213501h = new EnumC53242e("Activity", 4);

    /* renamed from: i */
    @InterfaceC55851c("Ground Transportation")
    public static final EnumC53242e f213502i = new EnumC53242e("GroundTransportation", 5);

    /* renamed from: j */
    @InterfaceC55851c("Package")
    public static final EnumC53242e f213503j = new EnumC53242e("Package", 6);

    /* renamed from: k */
    @InterfaceC55851c("Insurance")
    public static final EnumC53242e f213504k = new EnumC53242e("Insurance", 7);

    /* renamed from: l */
    @InterfaceC55851c("Rail")
    public static final EnumC53242e f213505l = new EnumC53242e("Rail", 8);

    /* renamed from: m */
    public static final /* synthetic */ EnumC53242e[] f213506m;

    /* renamed from: n */
    public static final /* synthetic */ EnumEntries f213507n;

    static {
        EnumC53242e[] enumC53242eArrM167014a = m167014a();
        f213506m = enumC53242eArrM167014a;
        f213507n = EnumEntriesKt.m123683a(enumC53242eArrM167014a);
    }

    public EnumC53242e(String str, int i14) {
    }

    /* renamed from: a */
    public static final /* synthetic */ EnumC53242e[] m167014a() {
        return new EnumC53242e[]{f213497d, f213498e, f213499f, f213500g, f213501h, f213502i, f213503j, f213504k, f213505l};
    }

    public static EnumC53242e valueOf(String str) {
        return (EnumC53242e) Enum.valueOf(EnumC53242e.class, str);
    }

    public static EnumC53242e[] values() {
        return (EnumC53242e[]) f213506m.clone();
    }
}
