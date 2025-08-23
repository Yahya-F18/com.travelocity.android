package el0;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import np3.InterfaceC55851c;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: PageProductLine.kt */
@Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\f\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\f¨\u0006\r"}, m122960d2 = {"Lel0/d;", "", "<init>", "(Ljava/lang/String;I)V", "d", "e", PhoneLaunchActivity.TAG, "g", "h", "i", "j", "k", "l", "flights_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: el0.d */
/* loaded from: classes16.dex */
public final class EnumC25028d {

    /* renamed from: d */
    @InterfaceC55851c("Lodging")
    public static final EnumC25028d f89971d = new EnumC25028d("Lodging", 0);

    /* renamed from: e */
    @InterfaceC55851c("Flight")
    public static final EnumC25028d f89972e = new EnumC25028d("Flight", 1);

    /* renamed from: f */
    @InterfaceC55851c("Car")
    public static final EnumC25028d f89973f = new EnumC25028d("Car", 2);

    /* renamed from: g */
    @InterfaceC55851c("Cruise")
    public static final EnumC25028d f89974g = new EnumC25028d("Cruise", 3);

    /* renamed from: h */
    @InterfaceC55851c("Activity")
    public static final EnumC25028d f89975h = new EnumC25028d("Activity", 4);

    /* renamed from: i */
    @InterfaceC55851c("Ground Transportation")
    public static final EnumC25028d f89976i = new EnumC25028d("GroundTransportation", 5);

    /* renamed from: j */
    @InterfaceC55851c("Package")
    public static final EnumC25028d f89977j = new EnumC25028d("Package", 6);

    /* renamed from: k */
    @InterfaceC55851c("Insurance")
    public static final EnumC25028d f89978k = new EnumC25028d("Insurance", 7);

    /* renamed from: l */
    @InterfaceC55851c("Rail")
    public static final EnumC25028d f89979l = new EnumC25028d("Rail", 8);

    /* renamed from: m */
    public static final /* synthetic */ EnumC25028d[] f89980m;

    /* renamed from: n */
    public static final /* synthetic */ EnumEntries f89981n;

    static {
        EnumC25028d[] enumC25028dArrM74368a = m74368a();
        f89980m = enumC25028dArrM74368a;
        f89981n = EnumEntriesKt.m123683a(enumC25028dArrM74368a);
    }

    public EnumC25028d(String str, int i14) {
    }

    /* renamed from: a */
    public static final /* synthetic */ EnumC25028d[] m74368a() {
        return new EnumC25028d[]{f89971d, f89972e, f89973f, f89974g, f89975h, f89976i, f89977j, f89978k, f89979l};
    }

    public static EnumC25028d valueOf(String str) {
        return (EnumC25028d) Enum.valueOf(EnumC25028d.class, str);
    }

    public static EnumC25028d[] values() {
        return (EnumC25028d[]) f89980m.clone();
    }
}
