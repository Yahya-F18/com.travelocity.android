package cl0;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import np3.InterfaceC55851c;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: PageProductLine.kt */
@Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\f\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\f¨\u0006\r"}, m122960d2 = {"Lcl0/d;", "", "<init>", "(Ljava/lang/String;I)V", "d", "e", PhoneLaunchActivity.TAG, "g", "h", "i", "j", "k", "l", "flights_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: cl0.d */
/* loaded from: classes16.dex */
public final class EnumC8355d {

    /* renamed from: d */
    @InterfaceC55851c("Lodging")
    public static final EnumC8355d f42716d = new EnumC8355d("Lodging", 0);

    /* renamed from: e */
    @InterfaceC55851c("Flight")
    public static final EnumC8355d f42717e = new EnumC8355d("Flight", 1);

    /* renamed from: f */
    @InterfaceC55851c("Car")
    public static final EnumC8355d f42718f = new EnumC8355d("Car", 2);

    /* renamed from: g */
    @InterfaceC55851c("Cruise")
    public static final EnumC8355d f42719g = new EnumC8355d("Cruise", 3);

    /* renamed from: h */
    @InterfaceC55851c("Activity")
    public static final EnumC8355d f42720h = new EnumC8355d("Activity", 4);

    /* renamed from: i */
    @InterfaceC55851c("Ground Transportation")
    public static final EnumC8355d f42721i = new EnumC8355d("GroundTransportation", 5);

    /* renamed from: j */
    @InterfaceC55851c("Package")
    public static final EnumC8355d f42722j = new EnumC8355d("Package", 6);

    /* renamed from: k */
    @InterfaceC55851c("Insurance")
    public static final EnumC8355d f42723k = new EnumC8355d("Insurance", 7);

    /* renamed from: l */
    @InterfaceC55851c("Rail")
    public static final EnumC8355d f42724l = new EnumC8355d("Rail", 8);

    /* renamed from: m */
    public static final /* synthetic */ EnumC8355d[] f42725m;

    /* renamed from: n */
    public static final /* synthetic */ EnumEntries f42726n;

    static {
        EnumC8355d[] enumC8355dArrM34216a = m34216a();
        f42725m = enumC8355dArrM34216a;
        f42726n = EnumEntriesKt.m123683a(enumC8355dArrM34216a);
    }

    public EnumC8355d(String str, int i14) {
    }

    /* renamed from: a */
    public static final /* synthetic */ EnumC8355d[] m34216a() {
        return new EnumC8355d[]{f42716d, f42717e, f42718f, f42719g, f42720h, f42721i, f42722j, f42723k, f42724l};
    }

    public static EnumC8355d valueOf(String str) {
        return (EnumC8355d) Enum.valueOf(EnumC8355d.class, str);
    }

    public static EnumC8355d[] values() {
        return (EnumC8355d[]) f42725m.clone();
    }
}
