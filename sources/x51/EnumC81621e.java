package x51;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import np3.InterfaceC55851c;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: PageProductLine.kt */
@Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\f\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\f¨\u0006\r"}, m122960d2 = {"Lx51/e;", "", "<init>", "(Ljava/lang/String;I)V", "d", "e", PhoneLaunchActivity.TAG, "g", "h", "i", "j", "k", "l", "checkout_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: x51.e */
/* loaded from: classes16.dex */
public final class EnumC81621e {

    /* renamed from: d */
    @InterfaceC55851c("Lodging")
    public static final EnumC81621e f337435d = new EnumC81621e("Lodging", 0);

    /* renamed from: e */
    @InterfaceC55851c("Flight")
    public static final EnumC81621e f337436e = new EnumC81621e("Flight", 1);

    /* renamed from: f */
    @InterfaceC55851c("Car")
    public static final EnumC81621e f337437f = new EnumC81621e("Car", 2);

    /* renamed from: g */
    @InterfaceC55851c("Cruise")
    public static final EnumC81621e f337438g = new EnumC81621e("Cruise", 3);

    /* renamed from: h */
    @InterfaceC55851c("Activity")
    public static final EnumC81621e f337439h = new EnumC81621e("Activity", 4);

    /* renamed from: i */
    @InterfaceC55851c("Ground Transportation")
    public static final EnumC81621e f337440i = new EnumC81621e("GroundTransportation", 5);

    /* renamed from: j */
    @InterfaceC55851c("Package")
    public static final EnumC81621e f337441j = new EnumC81621e("Package", 6);

    /* renamed from: k */
    @InterfaceC55851c("Insurance")
    public static final EnumC81621e f337442k = new EnumC81621e("Insurance", 7);

    /* renamed from: l */
    @InterfaceC55851c("Rail")
    public static final EnumC81621e f337443l = new EnumC81621e("Rail", 8);

    /* renamed from: m */
    public static final /* synthetic */ EnumC81621e[] f337444m;

    /* renamed from: n */
    public static final /* synthetic */ EnumEntries f337445n;

    static {
        EnumC81621e[] enumC81621eArrM258480a = m258480a();
        f337444m = enumC81621eArrM258480a;
        f337445n = EnumEntriesKt.m123683a(enumC81621eArrM258480a);
    }

    public EnumC81621e(String str, int i14) {
    }

    /* renamed from: a */
    public static final /* synthetic */ EnumC81621e[] m258480a() {
        return new EnumC81621e[]{f337435d, f337436e, f337437f, f337438g, f337439h, f337440i, f337441j, f337442k, f337443l};
    }

    public static EnumC81621e valueOf(String str) {
        return (EnumC81621e) Enum.valueOf(EnumC81621e.class, str);
    }

    public static EnumC81621e[] values() {
        return (EnumC81621e[]) f337444m.clone();
    }
}
