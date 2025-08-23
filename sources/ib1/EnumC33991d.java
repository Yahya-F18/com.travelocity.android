package ib1;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import np3.InterfaceC55851c;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: PageProductLine.kt */
@Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\f\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\f¨\u0006\r"}, m122960d2 = {"Lib1/d;", "", "<init>", "(Ljava/lang/String;I)V", "d", "e", PhoneLaunchActivity.TAG, "g", "h", "i", "j", "k", "l", "checkout_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: ib1.d */
/* loaded from: classes16.dex */
public final class EnumC33991d {

    /* renamed from: d */
    @InterfaceC55851c("Lodging")
    public static final EnumC33991d f128956d = new EnumC33991d("Lodging", 0);

    /* renamed from: e */
    @InterfaceC55851c("Flight")
    public static final EnumC33991d f128957e = new EnumC33991d("Flight", 1);

    /* renamed from: f */
    @InterfaceC55851c("Car")
    public static final EnumC33991d f128958f = new EnumC33991d("Car", 2);

    /* renamed from: g */
    @InterfaceC55851c("Cruise")
    public static final EnumC33991d f128959g = new EnumC33991d("Cruise", 3);

    /* renamed from: h */
    @InterfaceC55851c("Activity")
    public static final EnumC33991d f128960h = new EnumC33991d("Activity", 4);

    /* renamed from: i */
    @InterfaceC55851c("Ground Transportation")
    public static final EnumC33991d f128961i = new EnumC33991d("GroundTransportation", 5);

    /* renamed from: j */
    @InterfaceC55851c("Package")
    public static final EnumC33991d f128962j = new EnumC33991d("Package", 6);

    /* renamed from: k */
    @InterfaceC55851c("Insurance")
    public static final EnumC33991d f128963k = new EnumC33991d("Insurance", 7);

    /* renamed from: l */
    @InterfaceC55851c("Rail")
    public static final EnumC33991d f128964l = new EnumC33991d("Rail", 8);

    /* renamed from: m */
    public static final /* synthetic */ EnumC33991d[] f128965m;

    /* renamed from: n */
    public static final /* synthetic */ EnumEntries f128966n;

    static {
        EnumC33991d[] enumC33991dArrM101150a = m101150a();
        f128965m = enumC33991dArrM101150a;
        f128966n = EnumEntriesKt.m123683a(enumC33991dArrM101150a);
    }

    public EnumC33991d(String str, int i14) {
    }

    /* renamed from: a */
    public static final /* synthetic */ EnumC33991d[] m101150a() {
        return new EnumC33991d[]{f128956d, f128957e, f128958f, f128959g, f128960h, f128961i, f128962j, f128963k, f128964l};
    }

    public static EnumC33991d valueOf(String str) {
        return (EnumC33991d) Enum.valueOf(EnumC33991d.class, str);
    }

    public static EnumC33991d[] values() {
        return (EnumC33991d[]) f128965m.clone();
    }
}
