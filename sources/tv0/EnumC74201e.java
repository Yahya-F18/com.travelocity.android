package tv0;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import np3.InterfaceC55851c;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: PageProductLine.kt */
@Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\f\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\f¨\u0006\r"}, m122960d2 = {"Ltv0/e;", "", "<init>", "(Ljava/lang/String;I)V", "d", "e", PhoneLaunchActivity.TAG, "g", "h", "i", "j", "k", "l", "destination_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: tv0.e */
/* loaded from: classes16.dex */
public final class EnumC74201e {

    /* renamed from: d */
    @InterfaceC55851c("Lodging")
    public static final EnumC74201e f299895d = new EnumC74201e("Lodging", 0);

    /* renamed from: e */
    @InterfaceC55851c("Flight")
    public static final EnumC74201e f299896e = new EnumC74201e("Flight", 1);

    /* renamed from: f */
    @InterfaceC55851c("Car")
    public static final EnumC74201e f299897f = new EnumC74201e("Car", 2);

    /* renamed from: g */
    @InterfaceC55851c("Cruise")
    public static final EnumC74201e f299898g = new EnumC74201e("Cruise", 3);

    /* renamed from: h */
    @InterfaceC55851c("Activity")
    public static final EnumC74201e f299899h = new EnumC74201e("Activity", 4);

    /* renamed from: i */
    @InterfaceC55851c("Ground Transportation")
    public static final EnumC74201e f299900i = new EnumC74201e("GroundTransportation", 5);

    /* renamed from: j */
    @InterfaceC55851c("Package")
    public static final EnumC74201e f299901j = new EnumC74201e("Package", 6);

    /* renamed from: k */
    @InterfaceC55851c("Insurance")
    public static final EnumC74201e f299902k = new EnumC74201e("Insurance", 7);

    /* renamed from: l */
    @InterfaceC55851c("Rail")
    public static final EnumC74201e f299903l = new EnumC74201e("Rail", 8);

    /* renamed from: m */
    public static final /* synthetic */ EnumC74201e[] f299904m;

    /* renamed from: n */
    public static final /* synthetic */ EnumEntries f299905n;

    static {
        EnumC74201e[] enumC74201eArrM233878a = m233878a();
        f299904m = enumC74201eArrM233878a;
        f299905n = EnumEntriesKt.m123683a(enumC74201eArrM233878a);
    }

    public EnumC74201e(String str, int i14) {
    }

    /* renamed from: a */
    public static final /* synthetic */ EnumC74201e[] m233878a() {
        return new EnumC74201e[]{f299895d, f299896e, f299897f, f299898g, f299899h, f299900i, f299901j, f299902k, f299903l};
    }

    public static EnumC74201e valueOf(String str) {
        return (EnumC74201e) Enum.valueOf(EnumC74201e.class, str);
    }

    public static EnumC74201e[] values() {
        return (EnumC74201e[]) f299904m.clone();
    }
}
