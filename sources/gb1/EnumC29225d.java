package gb1;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import np3.InterfaceC55851c;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: PageProductLine.kt */
@Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\f\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\f¨\u0006\r"}, m122960d2 = {"Lgb1/d;", "", "<init>", "(Ljava/lang/String;I)V", "d", "e", PhoneLaunchActivity.TAG, "g", "h", "i", "j", "k", "l", "checkout_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: gb1.d */
/* loaded from: classes16.dex */
public final class EnumC29225d {

    /* renamed from: d */
    @InterfaceC55851c("Lodging")
    public static final EnumC29225d f108564d = new EnumC29225d("Lodging", 0);

    /* renamed from: e */
    @InterfaceC55851c("Flight")
    public static final EnumC29225d f108565e = new EnumC29225d("Flight", 1);

    /* renamed from: f */
    @InterfaceC55851c("Car")
    public static final EnumC29225d f108566f = new EnumC29225d("Car", 2);

    /* renamed from: g */
    @InterfaceC55851c("Cruise")
    public static final EnumC29225d f108567g = new EnumC29225d("Cruise", 3);

    /* renamed from: h */
    @InterfaceC55851c("Activity")
    public static final EnumC29225d f108568h = new EnumC29225d("Activity", 4);

    /* renamed from: i */
    @InterfaceC55851c("Ground Transportation")
    public static final EnumC29225d f108569i = new EnumC29225d("GroundTransportation", 5);

    /* renamed from: j */
    @InterfaceC55851c("Package")
    public static final EnumC29225d f108570j = new EnumC29225d("Package", 6);

    /* renamed from: k */
    @InterfaceC55851c("Insurance")
    public static final EnumC29225d f108571k = new EnumC29225d("Insurance", 7);

    /* renamed from: l */
    @InterfaceC55851c("Rail")
    public static final EnumC29225d f108572l = new EnumC29225d("Rail", 8);

    /* renamed from: m */
    public static final /* synthetic */ EnumC29225d[] f108573m;

    /* renamed from: n */
    public static final /* synthetic */ EnumEntries f108574n;

    static {
        EnumC29225d[] enumC29225dArrM86970a = m86970a();
        f108573m = enumC29225dArrM86970a;
        f108574n = EnumEntriesKt.m123683a(enumC29225dArrM86970a);
    }

    public EnumC29225d(String str, int i14) {
    }

    /* renamed from: a */
    public static final /* synthetic */ EnumC29225d[] m86970a() {
        return new EnumC29225d[]{f108564d, f108565e, f108566f, f108567g, f108568h, f108569i, f108570j, f108571k, f108572l};
    }

    public static EnumC29225d valueOf(String str) {
        return (EnumC29225d) Enum.valueOf(EnumC29225d.class, str);
    }

    public static EnumC29225d[] values() {
        return (EnumC29225d[]) f108573m.clone();
    }
}
