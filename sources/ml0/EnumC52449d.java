package ml0;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import np3.InterfaceC55851c;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: PageProductLine.kt */
@Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\f\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\f¨\u0006\r"}, m122960d2 = {"Lml0/d;", "", "<init>", "(Ljava/lang/String;I)V", "d", "e", PhoneLaunchActivity.TAG, "g", "h", "i", "j", "k", "l", "flights_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: ml0.d */
/* loaded from: classes16.dex */
public final class EnumC52449d {

    /* renamed from: d */
    @InterfaceC55851c("Lodging")
    public static final EnumC52449d f210069d = new EnumC52449d("Lodging", 0);

    /* renamed from: e */
    @InterfaceC55851c("Flight")
    public static final EnumC52449d f210070e = new EnumC52449d("Flight", 1);

    /* renamed from: f */
    @InterfaceC55851c("Car")
    public static final EnumC52449d f210071f = new EnumC52449d("Car", 2);

    /* renamed from: g */
    @InterfaceC55851c("Cruise")
    public static final EnumC52449d f210072g = new EnumC52449d("Cruise", 3);

    /* renamed from: h */
    @InterfaceC55851c("Activity")
    public static final EnumC52449d f210073h = new EnumC52449d("Activity", 4);

    /* renamed from: i */
    @InterfaceC55851c("Ground Transportation")
    public static final EnumC52449d f210074i = new EnumC52449d("GroundTransportation", 5);

    /* renamed from: j */
    @InterfaceC55851c("Package")
    public static final EnumC52449d f210075j = new EnumC52449d("Package", 6);

    /* renamed from: k */
    @InterfaceC55851c("Insurance")
    public static final EnumC52449d f210076k = new EnumC52449d("Insurance", 7);

    /* renamed from: l */
    @InterfaceC55851c("Rail")
    public static final EnumC52449d f210077l = new EnumC52449d("Rail", 8);

    /* renamed from: m */
    public static final /* synthetic */ EnumC52449d[] f210078m;

    /* renamed from: n */
    public static final /* synthetic */ EnumEntries f210079n;

    static {
        EnumC52449d[] enumC52449dArrM164896a = m164896a();
        f210078m = enumC52449dArrM164896a;
        f210079n = EnumEntriesKt.m123683a(enumC52449dArrM164896a);
    }

    public EnumC52449d(String str, int i14) {
    }

    /* renamed from: a */
    public static final /* synthetic */ EnumC52449d[] m164896a() {
        return new EnumC52449d[]{f210069d, f210070e, f210071f, f210072g, f210073h, f210074i, f210075j, f210076k, f210077l};
    }

    public static EnumC52449d valueOf(String str) {
        return (EnumC52449d) Enum.valueOf(EnumC52449d.class, str);
    }

    public static EnumC52449d[] values() {
        return (EnumC52449d[]) f210078m.clone();
    }
}
