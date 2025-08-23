package a51;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import np3.InterfaceC55851c;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: PageProductLine.kt */
@Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\f\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\f¨\u0006\r"}, m122960d2 = {"La51/f;", "", "<init>", "(Ljava/lang/String;I)V", "d", "e", PhoneLaunchActivity.TAG, "g", "h", "i", "j", "k", "l", "checkout_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: a51.f */
/* loaded from: classes16.dex */
public final class EnumC0252f {

    /* renamed from: d */
    @InterfaceC55851c("Lodging")
    public static final EnumC0252f f1184d = new EnumC0252f("Lodging", 0);

    /* renamed from: e */
    @InterfaceC55851c("Flight")
    public static final EnumC0252f f1185e = new EnumC0252f("Flight", 1);

    /* renamed from: f */
    @InterfaceC55851c("Car")
    public static final EnumC0252f f1186f = new EnumC0252f("Car", 2);

    /* renamed from: g */
    @InterfaceC55851c("Cruise")
    public static final EnumC0252f f1187g = new EnumC0252f("Cruise", 3);

    /* renamed from: h */
    @InterfaceC55851c("Activity")
    public static final EnumC0252f f1188h = new EnumC0252f("Activity", 4);

    /* renamed from: i */
    @InterfaceC55851c("Ground Transportation")
    public static final EnumC0252f f1189i = new EnumC0252f("GroundTransportation", 5);

    /* renamed from: j */
    @InterfaceC55851c("Package")
    public static final EnumC0252f f1190j = new EnumC0252f("Package", 6);

    /* renamed from: k */
    @InterfaceC55851c("Insurance")
    public static final EnumC0252f f1191k = new EnumC0252f("Insurance", 7);

    /* renamed from: l */
    @InterfaceC55851c("Rail")
    public static final EnumC0252f f1192l = new EnumC0252f("Rail", 8);

    /* renamed from: m */
    public static final /* synthetic */ EnumC0252f[] f1193m;

    /* renamed from: n */
    public static final /* synthetic */ EnumEntries f1194n;

    static {
        EnumC0252f[] enumC0252fArrM722a = m722a();
        f1193m = enumC0252fArrM722a;
        f1194n = EnumEntriesKt.m123683a(enumC0252fArrM722a);
    }

    public EnumC0252f(String str, int i14) {
    }

    /* renamed from: a */
    public static final /* synthetic */ EnumC0252f[] m722a() {
        return new EnumC0252f[]{f1184d, f1185e, f1186f, f1187g, f1188h, f1189i, f1190j, f1191k, f1192l};
    }

    public static EnumC0252f valueOf(String str) {
        return (EnumC0252f) Enum.valueOf(EnumC0252f.class, str);
    }

    public static EnumC0252f[] values() {
        return (EnumC0252f[]) f1193m.clone();
    }
}
