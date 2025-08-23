package bn0;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import np3.InterfaceC55851c;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: PageProductLine.kt */
@Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\f\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\f¨\u0006\r"}, m122960d2 = {"Lbn0/c;", "", "<init>", "(Ljava/lang/String;I)V", "d", "e", PhoneLaunchActivity.TAG, "g", "h", "i", "j", "k", "l", "flights_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: bn0.c */
/* loaded from: classes16.dex */
public final class EnumC6749c {

    /* renamed from: d */
    @InterfaceC55851c("Lodging")
    public static final EnumC6749c f35314d = new EnumC6749c("Lodging", 0);

    /* renamed from: e */
    @InterfaceC55851c("Flight")
    public static final EnumC6749c f35315e = new EnumC6749c("Flight", 1);

    /* renamed from: f */
    @InterfaceC55851c("Car")
    public static final EnumC6749c f35316f = new EnumC6749c("Car", 2);

    /* renamed from: g */
    @InterfaceC55851c("Cruise")
    public static final EnumC6749c f35317g = new EnumC6749c("Cruise", 3);

    /* renamed from: h */
    @InterfaceC55851c("Activity")
    public static final EnumC6749c f35318h = new EnumC6749c("Activity", 4);

    /* renamed from: i */
    @InterfaceC55851c("Ground Transportation")
    public static final EnumC6749c f35319i = new EnumC6749c("GroundTransportation", 5);

    /* renamed from: j */
    @InterfaceC55851c("Package")
    public static final EnumC6749c f35320j = new EnumC6749c("Package", 6);

    /* renamed from: k */
    @InterfaceC55851c("Insurance")
    public static final EnumC6749c f35321k = new EnumC6749c("Insurance", 7);

    /* renamed from: l */
    @InterfaceC55851c("Rail")
    public static final EnumC6749c f35322l = new EnumC6749c("Rail", 8);

    /* renamed from: m */
    public static final /* synthetic */ EnumC6749c[] f35323m;

    /* renamed from: n */
    public static final /* synthetic */ EnumEntries f35324n;

    static {
        EnumC6749c[] enumC6749cArrM29149a = m29149a();
        f35323m = enumC6749cArrM29149a;
        f35324n = EnumEntriesKt.m123683a(enumC6749cArrM29149a);
    }

    public EnumC6749c(String str, int i14) {
    }

    /* renamed from: a */
    public static final /* synthetic */ EnumC6749c[] m29149a() {
        return new EnumC6749c[]{f35314d, f35315e, f35316f, f35317g, f35318h, f35319i, f35320j, f35321k, f35322l};
    }

    public static EnumC6749c valueOf(String str) {
        return (EnumC6749c) Enum.valueOf(EnumC6749c.class, str);
    }

    public static EnumC6749c[] values() {
        return (EnumC6749c[]) f35323m.clone();
    }
}
