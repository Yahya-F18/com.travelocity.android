package gc1;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import np3.InterfaceC55851c;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: PageProductLine.kt */
@Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\f\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\f¨\u0006\r"}, m122960d2 = {"Lgc1/g;", "", "<init>", "(Ljava/lang/String;I)V", "d", "e", PhoneLaunchActivity.TAG, "g", "h", "i", "j", "k", "l", "checkout_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: gc1.g */
/* loaded from: classes16.dex */
public final class EnumC29332g {

    /* renamed from: d */
    @InterfaceC55851c("Lodging")
    public static final EnumC29332g f109444d = new EnumC29332g("Lodging", 0);

    /* renamed from: e */
    @InterfaceC55851c("Flight")
    public static final EnumC29332g f109445e = new EnumC29332g("Flight", 1);

    /* renamed from: f */
    @InterfaceC55851c("Car")
    public static final EnumC29332g f109446f = new EnumC29332g("Car", 2);

    /* renamed from: g */
    @InterfaceC55851c("Cruise")
    public static final EnumC29332g f109447g = new EnumC29332g("Cruise", 3);

    /* renamed from: h */
    @InterfaceC55851c("Activity")
    public static final EnumC29332g f109448h = new EnumC29332g("Activity", 4);

    /* renamed from: i */
    @InterfaceC55851c("Ground Transportation")
    public static final EnumC29332g f109449i = new EnumC29332g("GroundTransportation", 5);

    /* renamed from: j */
    @InterfaceC55851c("Package")
    public static final EnumC29332g f109450j = new EnumC29332g("Package", 6);

    /* renamed from: k */
    @InterfaceC55851c("Insurance")
    public static final EnumC29332g f109451k = new EnumC29332g("Insurance", 7);

    /* renamed from: l */
    @InterfaceC55851c("Rail")
    public static final EnumC29332g f109452l = new EnumC29332g("Rail", 8);

    /* renamed from: m */
    public static final /* synthetic */ EnumC29332g[] f109453m;

    /* renamed from: n */
    public static final /* synthetic */ EnumEntries f109454n;

    static {
        EnumC29332g[] enumC29332gArrM87224a = m87224a();
        f109453m = enumC29332gArrM87224a;
        f109454n = EnumEntriesKt.m123683a(enumC29332gArrM87224a);
    }

    public EnumC29332g(String str, int i14) {
    }

    /* renamed from: a */
    public static final /* synthetic */ EnumC29332g[] m87224a() {
        return new EnumC29332g[]{f109444d, f109445e, f109446f, f109447g, f109448h, f109449i, f109450j, f109451k, f109452l};
    }

    public static EnumC29332g valueOf(String str) {
        return (EnumC29332g) Enum.valueOf(EnumC29332g.class, str);
    }

    public static EnumC29332g[] values() {
        return (EnumC29332g[]) f109453m.clone();
    }
}
