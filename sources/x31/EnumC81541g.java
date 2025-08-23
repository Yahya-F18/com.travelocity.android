package x31;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import np3.InterfaceC55851c;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: PageProductLine.kt */
@Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\f\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\f¨\u0006\r"}, m122960d2 = {"Lx31/g;", "", "<init>", "(Ljava/lang/String;I)V", "d", "e", PhoneLaunchActivity.TAG, "g", "h", "i", "j", "k", "l", "common_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: x31.g */
/* loaded from: classes16.dex */
public final class EnumC81541g {

    /* renamed from: d */
    @InterfaceC55851c("Lodging")
    public static final EnumC81541g f337097d = new EnumC81541g("Lodging", 0);

    /* renamed from: e */
    @InterfaceC55851c("Flight")
    public static final EnumC81541g f337098e = new EnumC81541g("Flight", 1);

    /* renamed from: f */
    @InterfaceC55851c("Car")
    public static final EnumC81541g f337099f = new EnumC81541g("Car", 2);

    /* renamed from: g */
    @InterfaceC55851c("Cruise")
    public static final EnumC81541g f337100g = new EnumC81541g("Cruise", 3);

    /* renamed from: h */
    @InterfaceC55851c("Activity")
    public static final EnumC81541g f337101h = new EnumC81541g("Activity", 4);

    /* renamed from: i */
    @InterfaceC55851c("Ground Transportation")
    public static final EnumC81541g f337102i = new EnumC81541g("GroundTransportation", 5);

    /* renamed from: j */
    @InterfaceC55851c("Package")
    public static final EnumC81541g f337103j = new EnumC81541g("Package", 6);

    /* renamed from: k */
    @InterfaceC55851c("Insurance")
    public static final EnumC81541g f337104k = new EnumC81541g("Insurance", 7);

    /* renamed from: l */
    @InterfaceC55851c("Rail")
    public static final EnumC81541g f337105l = new EnumC81541g("Rail", 8);

    /* renamed from: m */
    public static final /* synthetic */ EnumC81541g[] f337106m;

    /* renamed from: n */
    public static final /* synthetic */ EnumEntries f337107n;

    static {
        EnumC81541g[] enumC81541gArrM258216a = m258216a();
        f337106m = enumC81541gArrM258216a;
        f337107n = EnumEntriesKt.m123683a(enumC81541gArrM258216a);
    }

    public EnumC81541g(String str, int i14) {
    }

    /* renamed from: a */
    public static final /* synthetic */ EnumC81541g[] m258216a() {
        return new EnumC81541g[]{f337097d, f337098e, f337099f, f337100g, f337101h, f337102i, f337103j, f337104k, f337105l};
    }

    public static EnumC81541g valueOf(String str) {
        return (EnumC81541g) Enum.valueOf(EnumC81541g.class, str);
    }

    public static EnumC81541g[] values() {
        return (EnumC81541g[]) f337106m.clone();
    }
}
