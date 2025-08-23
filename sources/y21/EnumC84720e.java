package y21;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import np3.InterfaceC55851c;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: PageProductLine.kt */
@Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\f\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\f¨\u0006\r"}, m122960d2 = {"Ly21/e;", "", "<init>", "(Ljava/lang/String;I)V", "d", "e", PhoneLaunchActivity.TAG, "g", "h", "i", "j", "k", "l", "insurtech_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: y21.e */
/* loaded from: classes16.dex */
public final class EnumC84720e {

    /* renamed from: d */
    @InterfaceC55851c("Lodging")
    public static final EnumC84720e f348941d = new EnumC84720e("Lodging", 0);

    /* renamed from: e */
    @InterfaceC55851c("Flight")
    public static final EnumC84720e f348942e = new EnumC84720e("Flight", 1);

    /* renamed from: f */
    @InterfaceC55851c("Car")
    public static final EnumC84720e f348943f = new EnumC84720e("Car", 2);

    /* renamed from: g */
    @InterfaceC55851c("Cruise")
    public static final EnumC84720e f348944g = new EnumC84720e("Cruise", 3);

    /* renamed from: h */
    @InterfaceC55851c("Activity")
    public static final EnumC84720e f348945h = new EnumC84720e("Activity", 4);

    /* renamed from: i */
    @InterfaceC55851c("Ground Transportation")
    public static final EnumC84720e f348946i = new EnumC84720e("GroundTransportation", 5);

    /* renamed from: j */
    @InterfaceC55851c("Package")
    public static final EnumC84720e f348947j = new EnumC84720e("Package", 6);

    /* renamed from: k */
    @InterfaceC55851c("Insurance")
    public static final EnumC84720e f348948k = new EnumC84720e("Insurance", 7);

    /* renamed from: l */
    @InterfaceC55851c("Rail")
    public static final EnumC84720e f348949l = new EnumC84720e("Rail", 8);

    /* renamed from: m */
    public static final /* synthetic */ EnumC84720e[] f348950m;

    /* renamed from: n */
    public static final /* synthetic */ EnumEntries f348951n;

    static {
        EnumC84720e[] enumC84720eArrM266712a = m266712a();
        f348950m = enumC84720eArrM266712a;
        f348951n = EnumEntriesKt.m123683a(enumC84720eArrM266712a);
    }

    public EnumC84720e(String str, int i14) {
    }

    /* renamed from: a */
    public static final /* synthetic */ EnumC84720e[] m266712a() {
        return new EnumC84720e[]{f348941d, f348942e, f348943f, f348944g, f348945h, f348946i, f348947j, f348948k, f348949l};
    }

    public static EnumC84720e valueOf(String str) {
        return (EnumC84720e) Enum.valueOf(EnumC84720e.class, str);
    }

    public static EnumC84720e[] values() {
        return (EnumC84720e[]) f348950m.clone();
    }
}
