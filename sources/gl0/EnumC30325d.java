package gl0;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import np3.InterfaceC55851c;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: PageProductLine.kt */
@Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\f\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\f¨\u0006\r"}, m122960d2 = {"Lgl0/d;", "", "<init>", "(Ljava/lang/String;I)V", "d", "e", PhoneLaunchActivity.TAG, "g", "h", "i", "j", "k", "l", "flights_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: gl0.d */
/* loaded from: classes16.dex */
public final class EnumC30325d {

    /* renamed from: d */
    @InterfaceC55851c("Lodging")
    public static final EnumC30325d f113413d = new EnumC30325d("Lodging", 0);

    /* renamed from: e */
    @InterfaceC55851c("Flight")
    public static final EnumC30325d f113414e = new EnumC30325d("Flight", 1);

    /* renamed from: f */
    @InterfaceC55851c("Car")
    public static final EnumC30325d f113415f = new EnumC30325d("Car", 2);

    /* renamed from: g */
    @InterfaceC55851c("Cruise")
    public static final EnumC30325d f113416g = new EnumC30325d("Cruise", 3);

    /* renamed from: h */
    @InterfaceC55851c("Activity")
    public static final EnumC30325d f113417h = new EnumC30325d("Activity", 4);

    /* renamed from: i */
    @InterfaceC55851c("Ground Transportation")
    public static final EnumC30325d f113418i = new EnumC30325d("GroundTransportation", 5);

    /* renamed from: j */
    @InterfaceC55851c("Package")
    public static final EnumC30325d f113419j = new EnumC30325d("Package", 6);

    /* renamed from: k */
    @InterfaceC55851c("Insurance")
    public static final EnumC30325d f113420k = new EnumC30325d("Insurance", 7);

    /* renamed from: l */
    @InterfaceC55851c("Rail")
    public static final EnumC30325d f113421l = new EnumC30325d("Rail", 8);

    /* renamed from: m */
    public static final /* synthetic */ EnumC30325d[] f113422m;

    /* renamed from: n */
    public static final /* synthetic */ EnumEntries f113423n;

    static {
        EnumC30325d[] enumC30325dArrM90612a = m90612a();
        f113422m = enumC30325dArrM90612a;
        f113423n = EnumEntriesKt.m123683a(enumC30325dArrM90612a);
    }

    public EnumC30325d(String str, int i14) {
    }

    /* renamed from: a */
    public static final /* synthetic */ EnumC30325d[] m90612a() {
        return new EnumC30325d[]{f113413d, f113414e, f113415f, f113416g, f113417h, f113418i, f113419j, f113420k, f113421l};
    }

    public static EnumC30325d valueOf(String str) {
        return (EnumC30325d) Enum.valueOf(EnumC30325d.class, str);
    }

    public static EnumC30325d[] values() {
        return (EnumC30325d[]) f113422m.clone();
    }
}
