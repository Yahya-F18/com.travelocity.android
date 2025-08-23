package ga1;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import np3.InterfaceC55851c;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: PageProductLine.kt */
@Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\f\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\f¨\u0006\r"}, m122960d2 = {"Lga1/d;", "", "<init>", "(Ljava/lang/String;I)V", "d", "e", PhoneLaunchActivity.TAG, "g", "h", "i", "j", "k", "l", "common_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: ga1.d */
/* loaded from: classes16.dex */
public final class EnumC29203d {

    /* renamed from: d */
    @InterfaceC55851c("Lodging")
    public static final EnumC29203d f108375d = new EnumC29203d("Lodging", 0);

    /* renamed from: e */
    @InterfaceC55851c("Flight")
    public static final EnumC29203d f108376e = new EnumC29203d("Flight", 1);

    /* renamed from: f */
    @InterfaceC55851c("Car")
    public static final EnumC29203d f108377f = new EnumC29203d("Car", 2);

    /* renamed from: g */
    @InterfaceC55851c("Cruise")
    public static final EnumC29203d f108378g = new EnumC29203d("Cruise", 3);

    /* renamed from: h */
    @InterfaceC55851c("Activity")
    public static final EnumC29203d f108379h = new EnumC29203d("Activity", 4);

    /* renamed from: i */
    @InterfaceC55851c("Ground Transportation")
    public static final EnumC29203d f108380i = new EnumC29203d("GroundTransportation", 5);

    /* renamed from: j */
    @InterfaceC55851c("Package")
    public static final EnumC29203d f108381j = new EnumC29203d("Package", 6);

    /* renamed from: k */
    @InterfaceC55851c("Insurance")
    public static final EnumC29203d f108382k = new EnumC29203d("Insurance", 7);

    /* renamed from: l */
    @InterfaceC55851c("Rail")
    public static final EnumC29203d f108383l = new EnumC29203d("Rail", 8);

    /* renamed from: m */
    public static final /* synthetic */ EnumC29203d[] f108384m;

    /* renamed from: n */
    public static final /* synthetic */ EnumEntries f108385n;

    static {
        EnumC29203d[] enumC29203dArrM86903a = m86903a();
        f108384m = enumC29203dArrM86903a;
        f108385n = EnumEntriesKt.m123683a(enumC29203dArrM86903a);
    }

    public EnumC29203d(String str, int i14) {
    }

    /* renamed from: a */
    public static final /* synthetic */ EnumC29203d[] m86903a() {
        return new EnumC29203d[]{f108375d, f108376e, f108377f, f108378g, f108379h, f108380i, f108381j, f108382k, f108383l};
    }

    public static EnumC29203d valueOf(String str) {
        return (EnumC29203d) Enum.valueOf(EnumC29203d.class, str);
    }

    public static EnumC29203d[] values() {
        return (EnumC29203d[]) f108384m.clone();
    }
}
