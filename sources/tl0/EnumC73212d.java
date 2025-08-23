package tl0;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import np3.InterfaceC55851c;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: PageProductLine.kt */
@Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\f\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\f¨\u0006\r"}, m122960d2 = {"Ltl0/d;", "", "<init>", "(Ljava/lang/String;I)V", "d", "e", PhoneLaunchActivity.TAG, "g", "h", "i", "j", "k", "l", "flights_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: tl0.d */
/* loaded from: classes16.dex */
public final class EnumC73212d {

    /* renamed from: d */
    @InterfaceC55851c("Lodging")
    public static final EnumC73212d f295759d = new EnumC73212d("Lodging", 0);

    /* renamed from: e */
    @InterfaceC55851c("Flight")
    public static final EnumC73212d f295760e = new EnumC73212d("Flight", 1);

    /* renamed from: f */
    @InterfaceC55851c("Car")
    public static final EnumC73212d f295761f = new EnumC73212d("Car", 2);

    /* renamed from: g */
    @InterfaceC55851c("Cruise")
    public static final EnumC73212d f295762g = new EnumC73212d("Cruise", 3);

    /* renamed from: h */
    @InterfaceC55851c("Activity")
    public static final EnumC73212d f295763h = new EnumC73212d("Activity", 4);

    /* renamed from: i */
    @InterfaceC55851c("Ground Transportation")
    public static final EnumC73212d f295764i = new EnumC73212d("GroundTransportation", 5);

    /* renamed from: j */
    @InterfaceC55851c("Package")
    public static final EnumC73212d f295765j = new EnumC73212d("Package", 6);

    /* renamed from: k */
    @InterfaceC55851c("Insurance")
    public static final EnumC73212d f295766k = new EnumC73212d("Insurance", 7);

    /* renamed from: l */
    @InterfaceC55851c("Rail")
    public static final EnumC73212d f295767l = new EnumC73212d("Rail", 8);

    /* renamed from: m */
    public static final /* synthetic */ EnumC73212d[] f295768m;

    /* renamed from: n */
    public static final /* synthetic */ EnumEntries f295769n;

    static {
        EnumC73212d[] enumC73212dArrM230794a = m230794a();
        f295768m = enumC73212dArrM230794a;
        f295769n = EnumEntriesKt.m123683a(enumC73212dArrM230794a);
    }

    public EnumC73212d(String str, int i14) {
    }

    /* renamed from: a */
    public static final /* synthetic */ EnumC73212d[] m230794a() {
        return new EnumC73212d[]{f295759d, f295760e, f295761f, f295762g, f295763h, f295764i, f295765j, f295766k, f295767l};
    }

    public static EnumC73212d valueOf(String str) {
        return (EnumC73212d) Enum.valueOf(EnumC73212d.class, str);
    }

    public static EnumC73212d[] values() {
        return (EnumC73212d[]) f295768m.clone();
    }
}
