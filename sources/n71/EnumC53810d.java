package n71;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import np3.InterfaceC55851c;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: PageProductLine.kt */
@Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\f\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\f¨\u0006\r"}, m122960d2 = {"Ln71/d;", "", "<init>", "(Ljava/lang/String;I)V", "d", "e", PhoneLaunchActivity.TAG, "g", "h", "i", "j", "k", "l", "pricing_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: n71.d */
/* loaded from: classes16.dex */
public final class EnumC53810d {

    /* renamed from: d */
    @InterfaceC55851c("Lodging")
    public static final EnumC53810d f215730d = new EnumC53810d("Lodging", 0);

    /* renamed from: e */
    @InterfaceC55851c("Flight")
    public static final EnumC53810d f215731e = new EnumC53810d("Flight", 1);

    /* renamed from: f */
    @InterfaceC55851c("Car")
    public static final EnumC53810d f215732f = new EnumC53810d("Car", 2);

    /* renamed from: g */
    @InterfaceC55851c("Cruise")
    public static final EnumC53810d f215733g = new EnumC53810d("Cruise", 3);

    /* renamed from: h */
    @InterfaceC55851c("Activity")
    public static final EnumC53810d f215734h = new EnumC53810d("Activity", 4);

    /* renamed from: i */
    @InterfaceC55851c("Ground Transportation")
    public static final EnumC53810d f215735i = new EnumC53810d("GroundTransportation", 5);

    /* renamed from: j */
    @InterfaceC55851c("Package")
    public static final EnumC53810d f215736j = new EnumC53810d("Package", 6);

    /* renamed from: k */
    @InterfaceC55851c("Insurance")
    public static final EnumC53810d f215737k = new EnumC53810d("Insurance", 7);

    /* renamed from: l */
    @InterfaceC55851c("Rail")
    public static final EnumC53810d f215738l = new EnumC53810d("Rail", 8);

    /* renamed from: m */
    public static final /* synthetic */ EnumC53810d[] f215739m;

    /* renamed from: n */
    public static final /* synthetic */ EnumEntries f215740n;

    static {
        EnumC53810d[] enumC53810dArrM168667a = m168667a();
        f215739m = enumC53810dArrM168667a;
        f215740n = EnumEntriesKt.m123683a(enumC53810dArrM168667a);
    }

    public EnumC53810d(String str, int i14) {
    }

    /* renamed from: a */
    public static final /* synthetic */ EnumC53810d[] m168667a() {
        return new EnumC53810d[]{f215730d, f215731e, f215732f, f215733g, f215734h, f215735i, f215736j, f215737k, f215738l};
    }

    public static EnumC53810d valueOf(String str) {
        return (EnumC53810d) Enum.valueOf(EnumC53810d.class, str);
    }

    public static EnumC53810d[] values() {
        return (EnumC53810d[]) f215739m.clone();
    }
}
