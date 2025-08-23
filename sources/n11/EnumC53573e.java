package n11;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import np3.InterfaceC55851c;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: PageProductLine.kt */
@Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\f\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\f¨\u0006\r"}, m122960d2 = {"Ln11/e;", "", "<init>", "(Ljava/lang/String;I)V", "d", "e", PhoneLaunchActivity.TAG, "g", "h", "i", "j", "k", "l", "checkout_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: n11.e */
/* loaded from: classes16.dex */
public final class EnumC53573e {

    /* renamed from: d */
    @InterfaceC55851c("Lodging")
    public static final EnumC53573e f214571d = new EnumC53573e("Lodging", 0);

    /* renamed from: e */
    @InterfaceC55851c("Flight")
    public static final EnumC53573e f214572e = new EnumC53573e("Flight", 1);

    /* renamed from: f */
    @InterfaceC55851c("Car")
    public static final EnumC53573e f214573f = new EnumC53573e("Car", 2);

    /* renamed from: g */
    @InterfaceC55851c("Cruise")
    public static final EnumC53573e f214574g = new EnumC53573e("Cruise", 3);

    /* renamed from: h */
    @InterfaceC55851c("Activity")
    public static final EnumC53573e f214575h = new EnumC53573e("Activity", 4);

    /* renamed from: i */
    @InterfaceC55851c("Ground Transportation")
    public static final EnumC53573e f214576i = new EnumC53573e("GroundTransportation", 5);

    /* renamed from: j */
    @InterfaceC55851c("Package")
    public static final EnumC53573e f214577j = new EnumC53573e("Package", 6);

    /* renamed from: k */
    @InterfaceC55851c("Insurance")
    public static final EnumC53573e f214578k = new EnumC53573e("Insurance", 7);

    /* renamed from: l */
    @InterfaceC55851c("Rail")
    public static final EnumC53573e f214579l = new EnumC53573e("Rail", 8);

    /* renamed from: m */
    public static final /* synthetic */ EnumC53573e[] f214580m;

    /* renamed from: n */
    public static final /* synthetic */ EnumEntries f214581n;

    static {
        EnumC53573e[] enumC53573eArrM167923a = m167923a();
        f214580m = enumC53573eArrM167923a;
        f214581n = EnumEntriesKt.m123683a(enumC53573eArrM167923a);
    }

    public EnumC53573e(String str, int i14) {
    }

    /* renamed from: a */
    public static final /* synthetic */ EnumC53573e[] m167923a() {
        return new EnumC53573e[]{f214571d, f214572e, f214573f, f214574g, f214575h, f214576i, f214577j, f214578k, f214579l};
    }

    public static EnumC53573e valueOf(String str) {
        return (EnumC53573e) Enum.valueOf(EnumC53573e.class, str);
    }

    public static EnumC53573e[] values() {
        return (EnumC53573e[]) f214580m.clone();
    }
}
