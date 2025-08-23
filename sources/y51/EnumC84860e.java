package y51;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import np3.InterfaceC55851c;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: PageProductLine.kt */
@Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\f\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\f¨\u0006\r"}, m122960d2 = {"Ly51/e;", "", "<init>", "(Ljava/lang/String;I)V", "d", "e", PhoneLaunchActivity.TAG, "g", "h", "i", "j", "k", "l", "checkout_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: y51.e */
/* loaded from: classes16.dex */
public final class EnumC84860e {

    /* renamed from: d */
    @InterfaceC55851c("Lodging")
    public static final EnumC84860e f349492d = new EnumC84860e("Lodging", 0);

    /* renamed from: e */
    @InterfaceC55851c("Flight")
    public static final EnumC84860e f349493e = new EnumC84860e("Flight", 1);

    /* renamed from: f */
    @InterfaceC55851c("Car")
    public static final EnumC84860e f349494f = new EnumC84860e("Car", 2);

    /* renamed from: g */
    @InterfaceC55851c("Cruise")
    public static final EnumC84860e f349495g = new EnumC84860e("Cruise", 3);

    /* renamed from: h */
    @InterfaceC55851c("Activity")
    public static final EnumC84860e f349496h = new EnumC84860e("Activity", 4);

    /* renamed from: i */
    @InterfaceC55851c("Ground Transportation")
    public static final EnumC84860e f349497i = new EnumC84860e("GroundTransportation", 5);

    /* renamed from: j */
    @InterfaceC55851c("Package")
    public static final EnumC84860e f349498j = new EnumC84860e("Package", 6);

    /* renamed from: k */
    @InterfaceC55851c("Insurance")
    public static final EnumC84860e f349499k = new EnumC84860e("Insurance", 7);

    /* renamed from: l */
    @InterfaceC55851c("Rail")
    public static final EnumC84860e f349500l = new EnumC84860e("Rail", 8);

    /* renamed from: m */
    public static final /* synthetic */ EnumC84860e[] f349501m;

    /* renamed from: n */
    public static final /* synthetic */ EnumEntries f349502n;

    static {
        EnumC84860e[] enumC84860eArrM267053a = m267053a();
        f349501m = enumC84860eArrM267053a;
        f349502n = EnumEntriesKt.m123683a(enumC84860eArrM267053a);
    }

    public EnumC84860e(String str, int i14) {
    }

    /* renamed from: a */
    public static final /* synthetic */ EnumC84860e[] m267053a() {
        return new EnumC84860e[]{f349492d, f349493e, f349494f, f349495g, f349496h, f349497i, f349498j, f349499k, f349500l};
    }

    public static EnumC84860e valueOf(String str) {
        return (EnumC84860e) Enum.valueOf(EnumC84860e.class, str);
    }

    public static EnumC84860e[] values() {
        return (EnumC84860e[]) f349501m.clone();
    }
}
