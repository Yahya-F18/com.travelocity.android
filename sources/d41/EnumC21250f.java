package d41;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import np3.InterfaceC55851c;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: PageProductLine.kt */
@Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\f\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\f¨\u0006\r"}, m122960d2 = {"Ld41/f;", "", "<init>", "(Ljava/lang/String;I)V", "d", "e", PhoneLaunchActivity.TAG, "g", "h", "i", "j", "k", "l", "common_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: d41.f */
/* loaded from: classes16.dex */
public final class EnumC21250f {

    /* renamed from: d */
    @InterfaceC55851c("Lodging")
    public static final EnumC21250f f73268d = new EnumC21250f("Lodging", 0);

    /* renamed from: e */
    @InterfaceC55851c("Flight")
    public static final EnumC21250f f73269e = new EnumC21250f("Flight", 1);

    /* renamed from: f */
    @InterfaceC55851c("Car")
    public static final EnumC21250f f73270f = new EnumC21250f("Car", 2);

    /* renamed from: g */
    @InterfaceC55851c("Cruise")
    public static final EnumC21250f f73271g = new EnumC21250f("Cruise", 3);

    /* renamed from: h */
    @InterfaceC55851c("Activity")
    public static final EnumC21250f f73272h = new EnumC21250f("Activity", 4);

    /* renamed from: i */
    @InterfaceC55851c("Ground Transportation")
    public static final EnumC21250f f73273i = new EnumC21250f("GroundTransportation", 5);

    /* renamed from: j */
    @InterfaceC55851c("Package")
    public static final EnumC21250f f73274j = new EnumC21250f("Package", 6);

    /* renamed from: k */
    @InterfaceC55851c("Insurance")
    public static final EnumC21250f f73275k = new EnumC21250f("Insurance", 7);

    /* renamed from: l */
    @InterfaceC55851c("Rail")
    public static final EnumC21250f f73276l = new EnumC21250f("Rail", 8);

    /* renamed from: m */
    public static final /* synthetic */ EnumC21250f[] f73277m;

    /* renamed from: n */
    public static final /* synthetic */ EnumEntries f73278n;

    static {
        EnumC21250f[] enumC21250fArrM62400a = m62400a();
        f73277m = enumC21250fArrM62400a;
        f73278n = EnumEntriesKt.m123683a(enumC21250fArrM62400a);
    }

    public EnumC21250f(String str, int i14) {
    }

    /* renamed from: a */
    public static final /* synthetic */ EnumC21250f[] m62400a() {
        return new EnumC21250f[]{f73268d, f73269e, f73270f, f73271g, f73272h, f73273i, f73274j, f73275k, f73276l};
    }

    public static EnumC21250f valueOf(String str) {
        return (EnumC21250f) Enum.valueOf(EnumC21250f.class, str);
    }

    public static EnumC21250f[] values() {
        return (EnumC21250f[]) f73277m.clone();
    }
}
