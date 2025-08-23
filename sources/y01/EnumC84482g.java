package y01;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import np3.InterfaceC55851c;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: PageProductLine.kt */
@Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\f\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\f¨\u0006\r"}, m122960d2 = {"Ly01/g;", "", "<init>", "(Ljava/lang/String;I)V", "d", "e", PhoneLaunchActivity.TAG, "g", "h", "i", "j", "k", "l", "checkout_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: y01.g */
/* loaded from: classes16.dex */
public final class EnumC84482g {

    /* renamed from: d */
    @InterfaceC55851c("Lodging")
    public static final EnumC84482g f348183d = new EnumC84482g("Lodging", 0);

    /* renamed from: e */
    @InterfaceC55851c("Flight")
    public static final EnumC84482g f348184e = new EnumC84482g("Flight", 1);

    /* renamed from: f */
    @InterfaceC55851c("Car")
    public static final EnumC84482g f348185f = new EnumC84482g("Car", 2);

    /* renamed from: g */
    @InterfaceC55851c("Cruise")
    public static final EnumC84482g f348186g = new EnumC84482g("Cruise", 3);

    /* renamed from: h */
    @InterfaceC55851c("Activity")
    public static final EnumC84482g f348187h = new EnumC84482g("Activity", 4);

    /* renamed from: i */
    @InterfaceC55851c("Ground Transportation")
    public static final EnumC84482g f348188i = new EnumC84482g("GroundTransportation", 5);

    /* renamed from: j */
    @InterfaceC55851c("Package")
    public static final EnumC84482g f348189j = new EnumC84482g("Package", 6);

    /* renamed from: k */
    @InterfaceC55851c("Insurance")
    public static final EnumC84482g f348190k = new EnumC84482g("Insurance", 7);

    /* renamed from: l */
    @InterfaceC55851c("Rail")
    public static final EnumC84482g f348191l = new EnumC84482g("Rail", 8);

    /* renamed from: m */
    public static final /* synthetic */ EnumC84482g[] f348192m;

    /* renamed from: n */
    public static final /* synthetic */ EnumEntries f348193n;

    static {
        EnumC84482g[] enumC84482gArrM265967a = m265967a();
        f348192m = enumC84482gArrM265967a;
        f348193n = EnumEntriesKt.m123683a(enumC84482gArrM265967a);
    }

    public EnumC84482g(String str, int i14) {
    }

    /* renamed from: a */
    public static final /* synthetic */ EnumC84482g[] m265967a() {
        return new EnumC84482g[]{f348183d, f348184e, f348185f, f348186g, f348187h, f348188i, f348189j, f348190k, f348191l};
    }

    public static EnumC84482g valueOf(String str) {
        return (EnumC84482g) Enum.valueOf(EnumC84482g.class, str);
    }

    public static EnumC84482g[] values() {
        return (EnumC84482g[]) f348192m.clone();
    }
}
