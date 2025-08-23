package b51;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import np3.InterfaceC55851c;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: PageProductLine.kt */
@Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\f\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\f¨\u0006\r"}, m122960d2 = {"Lb51/f;", "", "<init>", "(Ljava/lang/String;I)V", "d", "e", PhoneLaunchActivity.TAG, "g", "h", "i", "j", "k", "l", "checkout_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: b51.f */
/* loaded from: classes16.dex */
public final class EnumC6025f {

    /* renamed from: d */
    @InterfaceC55851c("Lodging")
    public static final EnumC6025f f31502d = new EnumC6025f("Lodging", 0);

    /* renamed from: e */
    @InterfaceC55851c("Flight")
    public static final EnumC6025f f31503e = new EnumC6025f("Flight", 1);

    /* renamed from: f */
    @InterfaceC55851c("Car")
    public static final EnumC6025f f31504f = new EnumC6025f("Car", 2);

    /* renamed from: g */
    @InterfaceC55851c("Cruise")
    public static final EnumC6025f f31505g = new EnumC6025f("Cruise", 3);

    /* renamed from: h */
    @InterfaceC55851c("Activity")
    public static final EnumC6025f f31506h = new EnumC6025f("Activity", 4);

    /* renamed from: i */
    @InterfaceC55851c("Ground Transportation")
    public static final EnumC6025f f31507i = new EnumC6025f("GroundTransportation", 5);

    /* renamed from: j */
    @InterfaceC55851c("Package")
    public static final EnumC6025f f31508j = new EnumC6025f("Package", 6);

    /* renamed from: k */
    @InterfaceC55851c("Insurance")
    public static final EnumC6025f f31509k = new EnumC6025f("Insurance", 7);

    /* renamed from: l */
    @InterfaceC55851c("Rail")
    public static final EnumC6025f f31510l = new EnumC6025f("Rail", 8);

    /* renamed from: m */
    public static final /* synthetic */ EnumC6025f[] f31511m;

    /* renamed from: n */
    public static final /* synthetic */ EnumEntries f31512n;

    static {
        EnumC6025f[] enumC6025fArrM26814a = m26814a();
        f31511m = enumC6025fArrM26814a;
        f31512n = EnumEntriesKt.m123683a(enumC6025fArrM26814a);
    }

    public EnumC6025f(String str, int i14) {
    }

    /* renamed from: a */
    public static final /* synthetic */ EnumC6025f[] m26814a() {
        return new EnumC6025f[]{f31502d, f31503e, f31504f, f31505g, f31506h, f31507i, f31508j, f31509k, f31510l};
    }

    public static EnumC6025f valueOf(String str) {
        return (EnumC6025f) Enum.valueOf(EnumC6025f.class, str);
    }

    public static EnumC6025f[] values() {
        return (EnumC6025f[]) f31511m.clone();
    }
}
