package q31;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import np3.InterfaceC55851c;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: PageProductLine.kt */
@Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\f\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\f¨\u0006\r"}, m122960d2 = {"Lq31/f;", "", "<init>", "(Ljava/lang/String;I)V", "d", "e", PhoneLaunchActivity.TAG, "g", "h", "i", "j", "k", "l", "common_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: q31.f */
/* loaded from: classes16.dex */
public final class EnumC61912f {

    /* renamed from: d */
    @InterfaceC55851c("Lodging")
    public static final EnumC61912f f246184d = new EnumC61912f("Lodging", 0);

    /* renamed from: e */
    @InterfaceC55851c("Flight")
    public static final EnumC61912f f246185e = new EnumC61912f("Flight", 1);

    /* renamed from: f */
    @InterfaceC55851c("Car")
    public static final EnumC61912f f246186f = new EnumC61912f("Car", 2);

    /* renamed from: g */
    @InterfaceC55851c("Cruise")
    public static final EnumC61912f f246187g = new EnumC61912f("Cruise", 3);

    /* renamed from: h */
    @InterfaceC55851c("Activity")
    public static final EnumC61912f f246188h = new EnumC61912f("Activity", 4);

    /* renamed from: i */
    @InterfaceC55851c("Ground Transportation")
    public static final EnumC61912f f246189i = new EnumC61912f("GroundTransportation", 5);

    /* renamed from: j */
    @InterfaceC55851c("Package")
    public static final EnumC61912f f246190j = new EnumC61912f("Package", 6);

    /* renamed from: k */
    @InterfaceC55851c("Insurance")
    public static final EnumC61912f f246191k = new EnumC61912f("Insurance", 7);

    /* renamed from: l */
    @InterfaceC55851c("Rail")
    public static final EnumC61912f f246192l = new EnumC61912f("Rail", 8);

    /* renamed from: m */
    public static final /* synthetic */ EnumC61912f[] f246193m;

    /* renamed from: n */
    public static final /* synthetic */ EnumEntries f246194n;

    static {
        EnumC61912f[] enumC61912fArrM193144a = m193144a();
        f246193m = enumC61912fArrM193144a;
        f246194n = EnumEntriesKt.m123683a(enumC61912fArrM193144a);
    }

    public EnumC61912f(String str, int i14) {
    }

    /* renamed from: a */
    public static final /* synthetic */ EnumC61912f[] m193144a() {
        return new EnumC61912f[]{f246184d, f246185e, f246186f, f246187g, f246188h, f246189i, f246190j, f246191k, f246192l};
    }

    public static EnumC61912f valueOf(String str) {
        return (EnumC61912f) Enum.valueOf(EnumC61912f.class, str);
    }

    public static EnumC61912f[] values() {
        return (EnumC61912f[]) f246193m.clone();
    }
}
