package lx0;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import np3.InterfaceC55851c;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: PageProductLine.kt */
@Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\f\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\f¨\u0006\r"}, m122960d2 = {"Llx0/e;", "", "<init>", "(Ljava/lang/String;I)V", "d", "e", PhoneLaunchActivity.TAG, "g", "h", "i", "j", "k", "l", "checkout_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: lx0.e */
/* loaded from: classes16.dex */
public final class EnumC45585e {

    /* renamed from: d */
    @InterfaceC55851c("Lodging")
    public static final EnumC45585e f183058d = new EnumC45585e("Lodging", 0);

    /* renamed from: e */
    @InterfaceC55851c("Flight")
    public static final EnumC45585e f183059e = new EnumC45585e("Flight", 1);

    /* renamed from: f */
    @InterfaceC55851c("Car")
    public static final EnumC45585e f183060f = new EnumC45585e("Car", 2);

    /* renamed from: g */
    @InterfaceC55851c("Cruise")
    public static final EnumC45585e f183061g = new EnumC45585e("Cruise", 3);

    /* renamed from: h */
    @InterfaceC55851c("Activity")
    public static final EnumC45585e f183062h = new EnumC45585e("Activity", 4);

    /* renamed from: i */
    @InterfaceC55851c("Ground Transportation")
    public static final EnumC45585e f183063i = new EnumC45585e("GroundTransportation", 5);

    /* renamed from: j */
    @InterfaceC55851c("Package")
    public static final EnumC45585e f183064j = new EnumC45585e("Package", 6);

    /* renamed from: k */
    @InterfaceC55851c("Insurance")
    public static final EnumC45585e f183065k = new EnumC45585e("Insurance", 7);

    /* renamed from: l */
    @InterfaceC55851c("Rail")
    public static final EnumC45585e f183066l = new EnumC45585e("Rail", 8);

    /* renamed from: m */
    public static final /* synthetic */ EnumC45585e[] f183067m;

    /* renamed from: n */
    public static final /* synthetic */ EnumEntries f183068n;

    static {
        EnumC45585e[] enumC45585eArrM143547a = m143547a();
        f183067m = enumC45585eArrM143547a;
        f183068n = EnumEntriesKt.m123683a(enumC45585eArrM143547a);
    }

    public EnumC45585e(String str, int i14) {
    }

    /* renamed from: a */
    public static final /* synthetic */ EnumC45585e[] m143547a() {
        return new EnumC45585e[]{f183058d, f183059e, f183060f, f183061g, f183062h, f183063i, f183064j, f183065k, f183066l};
    }

    public static EnumC45585e valueOf(String str) {
        return (EnumC45585e) Enum.valueOf(EnumC45585e.class, str);
    }

    public static EnumC45585e[] values() {
        return (EnumC45585e[]) f183067m.clone();
    }
}
