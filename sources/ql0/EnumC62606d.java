package ql0;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import np3.InterfaceC55851c;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: PageProductLine.kt */
@Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\f\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\f¨\u0006\r"}, m122960d2 = {"Lql0/d;", "", "<init>", "(Ljava/lang/String;I)V", "d", "e", PhoneLaunchActivity.TAG, "g", "h", "i", "j", "k", "l", "flights_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: ql0.d */
/* loaded from: classes16.dex */
public final class EnumC62606d {

    /* renamed from: d */
    @InterfaceC55851c("Lodging")
    public static final EnumC62606d f249303d = new EnumC62606d("Lodging", 0);

    /* renamed from: e */
    @InterfaceC55851c("Flight")
    public static final EnumC62606d f249304e = new EnumC62606d("Flight", 1);

    /* renamed from: f */
    @InterfaceC55851c("Car")
    public static final EnumC62606d f249305f = new EnumC62606d("Car", 2);

    /* renamed from: g */
    @InterfaceC55851c("Cruise")
    public static final EnumC62606d f249306g = new EnumC62606d("Cruise", 3);

    /* renamed from: h */
    @InterfaceC55851c("Activity")
    public static final EnumC62606d f249307h = new EnumC62606d("Activity", 4);

    /* renamed from: i */
    @InterfaceC55851c("Ground Transportation")
    public static final EnumC62606d f249308i = new EnumC62606d("GroundTransportation", 5);

    /* renamed from: j */
    @InterfaceC55851c("Package")
    public static final EnumC62606d f249309j = new EnumC62606d("Package", 6);

    /* renamed from: k */
    @InterfaceC55851c("Insurance")
    public static final EnumC62606d f249310k = new EnumC62606d("Insurance", 7);

    /* renamed from: l */
    @InterfaceC55851c("Rail")
    public static final EnumC62606d f249311l = new EnumC62606d("Rail", 8);

    /* renamed from: m */
    public static final /* synthetic */ EnumC62606d[] f249312m;

    /* renamed from: n */
    public static final /* synthetic */ EnumEntries f249313n;

    static {
        EnumC62606d[] enumC62606dArrM194871a = m194871a();
        f249312m = enumC62606dArrM194871a;
        f249313n = EnumEntriesKt.m123683a(enumC62606dArrM194871a);
    }

    public EnumC62606d(String str, int i14) {
    }

    /* renamed from: a */
    public static final /* synthetic */ EnumC62606d[] m194871a() {
        return new EnumC62606d[]{f249303d, f249304e, f249305f, f249306g, f249307h, f249308i, f249309j, f249310k, f249311l};
    }

    public static EnumC62606d valueOf(String str) {
        return (EnumC62606d) Enum.valueOf(EnumC62606d.class, str);
    }

    public static EnumC62606d[] values() {
        return (EnumC62606d[]) f249312m.clone();
    }
}
