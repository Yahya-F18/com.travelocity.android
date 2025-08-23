package sl0;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import np3.InterfaceC55851c;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: PageProductLine.kt */
@Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\f\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\f¨\u0006\r"}, m122960d2 = {"Lsl0/d;", "", "<init>", "(Ljava/lang/String;I)V", "d", "e", PhoneLaunchActivity.TAG, "g", "h", "i", "j", "k", "l", "flights_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: sl0.d */
/* loaded from: classes16.dex */
public final class EnumC69196d {

    /* renamed from: d */
    @InterfaceC55851c("Lodging")
    public static final EnumC69196d f277391d = new EnumC69196d("Lodging", 0);

    /* renamed from: e */
    @InterfaceC55851c("Flight")
    public static final EnumC69196d f277392e = new EnumC69196d("Flight", 1);

    /* renamed from: f */
    @InterfaceC55851c("Car")
    public static final EnumC69196d f277393f = new EnumC69196d("Car", 2);

    /* renamed from: g */
    @InterfaceC55851c("Cruise")
    public static final EnumC69196d f277394g = new EnumC69196d("Cruise", 3);

    /* renamed from: h */
    @InterfaceC55851c("Activity")
    public static final EnumC69196d f277395h = new EnumC69196d("Activity", 4);

    /* renamed from: i */
    @InterfaceC55851c("Ground Transportation")
    public static final EnumC69196d f277396i = new EnumC69196d("GroundTransportation", 5);

    /* renamed from: j */
    @InterfaceC55851c("Package")
    public static final EnumC69196d f277397j = new EnumC69196d("Package", 6);

    /* renamed from: k */
    @InterfaceC55851c("Insurance")
    public static final EnumC69196d f277398k = new EnumC69196d("Insurance", 7);

    /* renamed from: l */
    @InterfaceC55851c("Rail")
    public static final EnumC69196d f277399l = new EnumC69196d("Rail", 8);

    /* renamed from: m */
    public static final /* synthetic */ EnumC69196d[] f277400m;

    /* renamed from: n */
    public static final /* synthetic */ EnumEntries f277401n;

    static {
        EnumC69196d[] enumC69196dArrM216276a = m216276a();
        f277400m = enumC69196dArrM216276a;
        f277401n = EnumEntriesKt.m123683a(enumC69196dArrM216276a);
    }

    public EnumC69196d(String str, int i14) {
    }

    /* renamed from: a */
    public static final /* synthetic */ EnumC69196d[] m216276a() {
        return new EnumC69196d[]{f277391d, f277392e, f277393f, f277394g, f277395h, f277396i, f277397j, f277398k, f277399l};
    }

    public static EnumC69196d valueOf(String str) {
        return (EnumC69196d) Enum.valueOf(EnumC69196d.class, str);
    }

    public static EnumC69196d[] values() {
        return (EnumC69196d[]) f277400m.clone();
    }
}
