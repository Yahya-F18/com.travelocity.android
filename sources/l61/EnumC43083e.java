package l61;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import np3.InterfaceC55851c;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: PageProductLine.kt */
@Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\f\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\f¨\u0006\r"}, m122960d2 = {"Ll61/e;", "", "<init>", "(Ljava/lang/String;I)V", "d", "e", PhoneLaunchActivity.TAG, "g", "h", "i", "j", "k", "l", "checkout_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: l61.e */
/* loaded from: classes16.dex */
public final class EnumC43083e {

    /* renamed from: d */
    @InterfaceC55851c("Lodging")
    public static final EnumC43083e f171810d = new EnumC43083e("Lodging", 0);

    /* renamed from: e */
    @InterfaceC55851c("Flight")
    public static final EnumC43083e f171811e = new EnumC43083e("Flight", 1);

    /* renamed from: f */
    @InterfaceC55851c("Car")
    public static final EnumC43083e f171812f = new EnumC43083e("Car", 2);

    /* renamed from: g */
    @InterfaceC55851c("Cruise")
    public static final EnumC43083e f171813g = new EnumC43083e("Cruise", 3);

    /* renamed from: h */
    @InterfaceC55851c("Activity")
    public static final EnumC43083e f171814h = new EnumC43083e("Activity", 4);

    /* renamed from: i */
    @InterfaceC55851c("Ground Transportation")
    public static final EnumC43083e f171815i = new EnumC43083e("GroundTransportation", 5);

    /* renamed from: j */
    @InterfaceC55851c("Package")
    public static final EnumC43083e f171816j = new EnumC43083e("Package", 6);

    /* renamed from: k */
    @InterfaceC55851c("Insurance")
    public static final EnumC43083e f171817k = new EnumC43083e("Insurance", 7);

    /* renamed from: l */
    @InterfaceC55851c("Rail")
    public static final EnumC43083e f171818l = new EnumC43083e("Rail", 8);

    /* renamed from: m */
    public static final /* synthetic */ EnumC43083e[] f171819m;

    /* renamed from: n */
    public static final /* synthetic */ EnumEntries f171820n;

    static {
        EnumC43083e[] enumC43083eArrM135810a = m135810a();
        f171819m = enumC43083eArrM135810a;
        f171820n = EnumEntriesKt.m123683a(enumC43083eArrM135810a);
    }

    public EnumC43083e(String str, int i14) {
    }

    /* renamed from: a */
    public static final /* synthetic */ EnumC43083e[] m135810a() {
        return new EnumC43083e[]{f171810d, f171811e, f171812f, f171813g, f171814h, f171815i, f171816j, f171817k, f171818l};
    }

    public static EnumC43083e valueOf(String str) {
        return (EnumC43083e) Enum.valueOf(EnumC43083e.class, str);
    }

    public static EnumC43083e[] values() {
        return (EnumC43083e[]) f171819m.clone();
    }
}
