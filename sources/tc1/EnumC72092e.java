package tc1;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import np3.InterfaceC55851c;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: PageProductLine.kt */
@Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\f\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\f¨\u0006\r"}, m122960d2 = {"Ltc1/e;", "", "<init>", "(Ljava/lang/String;I)V", "d", "e", PhoneLaunchActivity.TAG, "g", "h", "i", "j", "k", "l", "checkout_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: tc1.e */
/* loaded from: classes16.dex */
public final class EnumC72092e {

    /* renamed from: d */
    @InterfaceC55851c("Lodging")
    public static final EnumC72092e f289015d = new EnumC72092e("Lodging", 0);

    /* renamed from: e */
    @InterfaceC55851c("Flight")
    public static final EnumC72092e f289016e = new EnumC72092e("Flight", 1);

    /* renamed from: f */
    @InterfaceC55851c("Car")
    public static final EnumC72092e f289017f = new EnumC72092e("Car", 2);

    /* renamed from: g */
    @InterfaceC55851c("Cruise")
    public static final EnumC72092e f289018g = new EnumC72092e("Cruise", 3);

    /* renamed from: h */
    @InterfaceC55851c("Activity")
    public static final EnumC72092e f289019h = new EnumC72092e("Activity", 4);

    /* renamed from: i */
    @InterfaceC55851c("Ground Transportation")
    public static final EnumC72092e f289020i = new EnumC72092e("GroundTransportation", 5);

    /* renamed from: j */
    @InterfaceC55851c("Package")
    public static final EnumC72092e f289021j = new EnumC72092e("Package", 6);

    /* renamed from: k */
    @InterfaceC55851c("Insurance")
    public static final EnumC72092e f289022k = new EnumC72092e("Insurance", 7);

    /* renamed from: l */
    @InterfaceC55851c("Rail")
    public static final EnumC72092e f289023l = new EnumC72092e("Rail", 8);

    /* renamed from: m */
    public static final /* synthetic */ EnumC72092e[] f289024m;

    /* renamed from: n */
    public static final /* synthetic */ EnumEntries f289025n;

    static {
        EnumC72092e[] enumC72092eArrM224948a = m224948a();
        f289024m = enumC72092eArrM224948a;
        f289025n = EnumEntriesKt.m123683a(enumC72092eArrM224948a);
    }

    public EnumC72092e(String str, int i14) {
    }

    /* renamed from: a */
    public static final /* synthetic */ EnumC72092e[] m224948a() {
        return new EnumC72092e[]{f289015d, f289016e, f289017f, f289018g, f289019h, f289020i, f289021j, f289022k, f289023l};
    }

    public static EnumC72092e valueOf(String str) {
        return (EnumC72092e) Enum.valueOf(EnumC72092e.class, str);
    }

    public static EnumC72092e[] values() {
        return (EnumC72092e[]) f289024m.clone();
    }
}
