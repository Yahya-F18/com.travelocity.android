package o71;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import np3.InterfaceC55851c;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: PageProductLine.kt */
@Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\f\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\f¨\u0006\r"}, m122960d2 = {"Lo71/f;", "", "<init>", "(Ljava/lang/String;I)V", "d", "e", PhoneLaunchActivity.TAG, "g", "h", "i", "j", "k", "l", "checkout_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: o71.f */
/* loaded from: classes16.dex */
public final class EnumC57040f {

    /* renamed from: d */
    @InterfaceC55851c("Lodging")
    public static final EnumC57040f f226071d = new EnumC57040f("Lodging", 0);

    /* renamed from: e */
    @InterfaceC55851c("Flight")
    public static final EnumC57040f f226072e = new EnumC57040f("Flight", 1);

    /* renamed from: f */
    @InterfaceC55851c("Car")
    public static final EnumC57040f f226073f = new EnumC57040f("Car", 2);

    /* renamed from: g */
    @InterfaceC55851c("Cruise")
    public static final EnumC57040f f226074g = new EnumC57040f("Cruise", 3);

    /* renamed from: h */
    @InterfaceC55851c("Activity")
    public static final EnumC57040f f226075h = new EnumC57040f("Activity", 4);

    /* renamed from: i */
    @InterfaceC55851c("Ground Transportation")
    public static final EnumC57040f f226076i = new EnumC57040f("GroundTransportation", 5);

    /* renamed from: j */
    @InterfaceC55851c("Package")
    public static final EnumC57040f f226077j = new EnumC57040f("Package", 6);

    /* renamed from: k */
    @InterfaceC55851c("Insurance")
    public static final EnumC57040f f226078k = new EnumC57040f("Insurance", 7);

    /* renamed from: l */
    @InterfaceC55851c("Rail")
    public static final EnumC57040f f226079l = new EnumC57040f("Rail", 8);

    /* renamed from: m */
    public static final /* synthetic */ EnumC57040f[] f226080m;

    /* renamed from: n */
    public static final /* synthetic */ EnumEntries f226081n;

    static {
        EnumC57040f[] enumC57040fArrM177853a = m177853a();
        f226080m = enumC57040fArrM177853a;
        f226081n = EnumEntriesKt.m123683a(enumC57040fArrM177853a);
    }

    public EnumC57040f(String str, int i14) {
    }

    /* renamed from: a */
    public static final /* synthetic */ EnumC57040f[] m177853a() {
        return new EnumC57040f[]{f226071d, f226072e, f226073f, f226074g, f226075h, f226076i, f226077j, f226078k, f226079l};
    }

    public static EnumC57040f valueOf(String str) {
        return (EnumC57040f) Enum.valueOf(EnumC57040f.class, str);
    }

    public static EnumC57040f[] values() {
        return (EnumC57040f[]) f226080m.clone();
    }
}
