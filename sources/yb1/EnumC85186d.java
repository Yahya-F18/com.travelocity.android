package yb1;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import np3.InterfaceC55851c;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: PageProductLine.kt */
@Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\f\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\f¨\u0006\r"}, m122960d2 = {"Lyb1/d;", "", "<init>", "(Ljava/lang/String;I)V", "d", "e", PhoneLaunchActivity.TAG, "g", "h", "i", "j", "k", "l", "common_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: yb1.d */
/* loaded from: classes16.dex */
public final class EnumC85186d {

    /* renamed from: d */
    @InterfaceC55851c("Lodging")
    public static final EnumC85186d f350679d = new EnumC85186d("Lodging", 0);

    /* renamed from: e */
    @InterfaceC55851c("Flight")
    public static final EnumC85186d f350680e = new EnumC85186d("Flight", 1);

    /* renamed from: f */
    @InterfaceC55851c("Car")
    public static final EnumC85186d f350681f = new EnumC85186d("Car", 2);

    /* renamed from: g */
    @InterfaceC55851c("Cruise")
    public static final EnumC85186d f350682g = new EnumC85186d("Cruise", 3);

    /* renamed from: h */
    @InterfaceC55851c("Activity")
    public static final EnumC85186d f350683h = new EnumC85186d("Activity", 4);

    /* renamed from: i */
    @InterfaceC55851c("Ground Transportation")
    public static final EnumC85186d f350684i = new EnumC85186d("GroundTransportation", 5);

    /* renamed from: j */
    @InterfaceC55851c("Package")
    public static final EnumC85186d f350685j = new EnumC85186d("Package", 6);

    /* renamed from: k */
    @InterfaceC55851c("Insurance")
    public static final EnumC85186d f350686k = new EnumC85186d("Insurance", 7);

    /* renamed from: l */
    @InterfaceC55851c("Rail")
    public static final EnumC85186d f350687l = new EnumC85186d("Rail", 8);

    /* renamed from: m */
    public static final /* synthetic */ EnumC85186d[] f350688m;

    /* renamed from: n */
    public static final /* synthetic */ EnumEntries f350689n;

    static {
        EnumC85186d[] enumC85186dArrM267801a = m267801a();
        f350688m = enumC85186dArrM267801a;
        f350689n = EnumEntriesKt.m123683a(enumC85186dArrM267801a);
    }

    public EnumC85186d(String str, int i14) {
    }

    /* renamed from: a */
    public static final /* synthetic */ EnumC85186d[] m267801a() {
        return new EnumC85186d[]{f350679d, f350680e, f350681f, f350682g, f350683h, f350684i, f350685j, f350686k, f350687l};
    }

    public static EnumC85186d valueOf(String str) {
        return (EnumC85186d) Enum.valueOf(EnumC85186d.class, str);
    }

    public static EnumC85186d[] values() {
        return (EnumC85186d[]) f350688m.clone();
    }
}
