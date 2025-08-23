package qz0;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import np3.InterfaceC55851c;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: PageProductLine.kt */
@Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\f\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\f¨\u0006\r"}, m122960d2 = {"Lqz0/e;", "", "<init>", "(Ljava/lang/String;I)V", "d", "e", PhoneLaunchActivity.TAG, "g", "h", "i", "j", "k", "l", "sort-and-filter_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: qz0.e */
/* loaded from: classes16.dex */
public final class EnumC63456e {

    /* renamed from: d */
    @InterfaceC55851c("Lodging")
    public static final EnumC63456e f253215d = new EnumC63456e("Lodging", 0);

    /* renamed from: e */
    @InterfaceC55851c("Flight")
    public static final EnumC63456e f253216e = new EnumC63456e("Flight", 1);

    /* renamed from: f */
    @InterfaceC55851c("Car")
    public static final EnumC63456e f253217f = new EnumC63456e("Car", 2);

    /* renamed from: g */
    @InterfaceC55851c("Cruise")
    public static final EnumC63456e f253218g = new EnumC63456e("Cruise", 3);

    /* renamed from: h */
    @InterfaceC55851c("Activity")
    public static final EnumC63456e f253219h = new EnumC63456e("Activity", 4);

    /* renamed from: i */
    @InterfaceC55851c("Ground Transportation")
    public static final EnumC63456e f253220i = new EnumC63456e("GroundTransportation", 5);

    /* renamed from: j */
    @InterfaceC55851c("Package")
    public static final EnumC63456e f253221j = new EnumC63456e("Package", 6);

    /* renamed from: k */
    @InterfaceC55851c("Insurance")
    public static final EnumC63456e f253222k = new EnumC63456e("Insurance", 7);

    /* renamed from: l */
    @InterfaceC55851c("Rail")
    public static final EnumC63456e f253223l = new EnumC63456e("Rail", 8);

    /* renamed from: m */
    public static final /* synthetic */ EnumC63456e[] f253224m;

    /* renamed from: n */
    public static final /* synthetic */ EnumEntries f253225n;

    static {
        EnumC63456e[] enumC63456eArrM197585a = m197585a();
        f253224m = enumC63456eArrM197585a;
        f253225n = EnumEntriesKt.m123683a(enumC63456eArrM197585a);
    }

    public EnumC63456e(String str, int i14) {
    }

    /* renamed from: a */
    public static final /* synthetic */ EnumC63456e[] m197585a() {
        return new EnumC63456e[]{f253215d, f253216e, f253217f, f253218g, f253219h, f253220i, f253221j, f253222k, f253223l};
    }

    public static EnumC63456e valueOf(String str) {
        return (EnumC63456e) Enum.valueOf(EnumC63456e.class, str);
    }

    public static EnumC63456e[] values() {
        return (EnumC63456e[]) f253224m.clone();
    }
}
