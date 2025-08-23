package k01;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import np3.InterfaceC55851c;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: PageProductLine.kt */
@Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\f\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\f¨\u0006\r"}, m122960d2 = {"Lk01/g;", "", "<init>", "(Ljava/lang/String;I)V", "d", "e", PhoneLaunchActivity.TAG, "g", "h", "i", "j", "k", "l", "checkout_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: k01.g */
/* loaded from: classes16.dex */
public final class EnumC38569g {

    /* renamed from: d */
    @InterfaceC55851c("Lodging")
    public static final EnumC38569g f149133d = new EnumC38569g("Lodging", 0);

    /* renamed from: e */
    @InterfaceC55851c("Flight")
    public static final EnumC38569g f149134e = new EnumC38569g("Flight", 1);

    /* renamed from: f */
    @InterfaceC55851c("Car")
    public static final EnumC38569g f149135f = new EnumC38569g("Car", 2);

    /* renamed from: g */
    @InterfaceC55851c("Cruise")
    public static final EnumC38569g f149136g = new EnumC38569g("Cruise", 3);

    /* renamed from: h */
    @InterfaceC55851c("Activity")
    public static final EnumC38569g f149137h = new EnumC38569g("Activity", 4);

    /* renamed from: i */
    @InterfaceC55851c("Ground Transportation")
    public static final EnumC38569g f149138i = new EnumC38569g("GroundTransportation", 5);

    /* renamed from: j */
    @InterfaceC55851c("Package")
    public static final EnumC38569g f149139j = new EnumC38569g("Package", 6);

    /* renamed from: k */
    @InterfaceC55851c("Insurance")
    public static final EnumC38569g f149140k = new EnumC38569g("Insurance", 7);

    /* renamed from: l */
    @InterfaceC55851c("Rail")
    public static final EnumC38569g f149141l = new EnumC38569g("Rail", 8);

    /* renamed from: m */
    public static final /* synthetic */ EnumC38569g[] f149142m;

    /* renamed from: n */
    public static final /* synthetic */ EnumEntries f149143n;

    static {
        EnumC38569g[] enumC38569gArrM115400a = m115400a();
        f149142m = enumC38569gArrM115400a;
        f149143n = EnumEntriesKt.m123683a(enumC38569gArrM115400a);
    }

    public EnumC38569g(String str, int i14) {
    }

    /* renamed from: a */
    public static final /* synthetic */ EnumC38569g[] m115400a() {
        return new EnumC38569g[]{f149133d, f149134e, f149135f, f149136g, f149137h, f149138i, f149139j, f149140k, f149141l};
    }

    public static EnumC38569g valueOf(String str) {
        return (EnumC38569g) Enum.valueOf(EnumC38569g.class, str);
    }

    public static EnumC38569g[] values() {
        return (EnumC38569g[]) f149142m.clone();
    }
}
