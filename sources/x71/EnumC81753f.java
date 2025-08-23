package x71;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import np3.InterfaceC55851c;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: PageProductLine.kt */
@Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\f\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\f¨\u0006\r"}, m122960d2 = {"Lx71/f;", "", "<init>", "(Ljava/lang/String;I)V", "d", "e", PhoneLaunchActivity.TAG, "g", "h", "i", "j", "k", "l", "checkout_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: x71.f */
/* loaded from: classes16.dex */
public final class EnumC81753f {

    /* renamed from: d */
    @InterfaceC55851c("Lodging")
    public static final EnumC81753f f338050d = new EnumC81753f("Lodging", 0);

    /* renamed from: e */
    @InterfaceC55851c("Flight")
    public static final EnumC81753f f338051e = new EnumC81753f("Flight", 1);

    /* renamed from: f */
    @InterfaceC55851c("Car")
    public static final EnumC81753f f338052f = new EnumC81753f("Car", 2);

    /* renamed from: g */
    @InterfaceC55851c("Cruise")
    public static final EnumC81753f f338053g = new EnumC81753f("Cruise", 3);

    /* renamed from: h */
    @InterfaceC55851c("Activity")
    public static final EnumC81753f f338054h = new EnumC81753f("Activity", 4);

    /* renamed from: i */
    @InterfaceC55851c("Ground Transportation")
    public static final EnumC81753f f338055i = new EnumC81753f("GroundTransportation", 5);

    /* renamed from: j */
    @InterfaceC55851c("Package")
    public static final EnumC81753f f338056j = new EnumC81753f("Package", 6);

    /* renamed from: k */
    @InterfaceC55851c("Insurance")
    public static final EnumC81753f f338057k = new EnumC81753f("Insurance", 7);

    /* renamed from: l */
    @InterfaceC55851c("Rail")
    public static final EnumC81753f f338058l = new EnumC81753f("Rail", 8);

    /* renamed from: m */
    public static final /* synthetic */ EnumC81753f[] f338059m;

    /* renamed from: n */
    public static final /* synthetic */ EnumEntries f338060n;

    static {
        EnumC81753f[] enumC81753fArrM258878a = m258878a();
        f338059m = enumC81753fArrM258878a;
        f338060n = EnumEntriesKt.m123683a(enumC81753fArrM258878a);
    }

    public EnumC81753f(String str, int i14) {
    }

    /* renamed from: a */
    public static final /* synthetic */ EnumC81753f[] m258878a() {
        return new EnumC81753f[]{f338050d, f338051e, f338052f, f338053g, f338054h, f338055i, f338056j, f338057k, f338058l};
    }

    public static EnumC81753f valueOf(String str) {
        return (EnumC81753f) Enum.valueOf(EnumC81753f.class, str);
    }

    public static EnumC81753f[] values() {
        return (EnumC81753f[]) f338059m.clone();
    }
}
