package i61;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import np3.InterfaceC55851c;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: PageProductLine.kt */
@Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\f\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\f¨\u0006\r"}, m122960d2 = {"Li61/e;", "", "<init>", "(Ljava/lang/String;I)V", "d", "e", PhoneLaunchActivity.TAG, "g", "h", "i", "j", "k", "l", "checkout_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: i61.e */
/* loaded from: classes16.dex */
public final class EnumC33705e {

    /* renamed from: d */
    @InterfaceC55851c("Lodging")
    public static final EnumC33705e f127269d = new EnumC33705e("Lodging", 0);

    /* renamed from: e */
    @InterfaceC55851c("Flight")
    public static final EnumC33705e f127270e = new EnumC33705e("Flight", 1);

    /* renamed from: f */
    @InterfaceC55851c("Car")
    public static final EnumC33705e f127271f = new EnumC33705e("Car", 2);

    /* renamed from: g */
    @InterfaceC55851c("Cruise")
    public static final EnumC33705e f127272g = new EnumC33705e("Cruise", 3);

    /* renamed from: h */
    @InterfaceC55851c("Activity")
    public static final EnumC33705e f127273h = new EnumC33705e("Activity", 4);

    /* renamed from: i */
    @InterfaceC55851c("Ground Transportation")
    public static final EnumC33705e f127274i = new EnumC33705e("GroundTransportation", 5);

    /* renamed from: j */
    @InterfaceC55851c("Package")
    public static final EnumC33705e f127275j = new EnumC33705e("Package", 6);

    /* renamed from: k */
    @InterfaceC55851c("Insurance")
    public static final EnumC33705e f127276k = new EnumC33705e("Insurance", 7);

    /* renamed from: l */
    @InterfaceC55851c("Rail")
    public static final EnumC33705e f127277l = new EnumC33705e("Rail", 8);

    /* renamed from: m */
    public static final /* synthetic */ EnumC33705e[] f127278m;

    /* renamed from: n */
    public static final /* synthetic */ EnumEntries f127279n;

    static {
        EnumC33705e[] enumC33705eArrM99984a = m99984a();
        f127278m = enumC33705eArrM99984a;
        f127279n = EnumEntriesKt.m123683a(enumC33705eArrM99984a);
    }

    public EnumC33705e(String str, int i14) {
    }

    /* renamed from: a */
    public static final /* synthetic */ EnumC33705e[] m99984a() {
        return new EnumC33705e[]{f127269d, f127270e, f127271f, f127272g, f127273h, f127274i, f127275j, f127276k, f127277l};
    }

    public static EnumC33705e valueOf(String str) {
        return (EnumC33705e) Enum.valueOf(EnumC33705e.class, str);
    }

    public static EnumC33705e[] values() {
        return (EnumC33705e[]) f127278m.clone();
    }
}
