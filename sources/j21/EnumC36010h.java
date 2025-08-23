package j21;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import np3.InterfaceC55851c;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: ProductLine.kt */
@Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\f\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\f¨\u0006\r"}, m122960d2 = {"Lj21/h;", "", "<init>", "(Ljava/lang/String;I)V", "d", "e", PhoneLaunchActivity.TAG, "g", "h", "i", "j", "k", "l", "discovery_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: j21.h */
/* loaded from: classes16.dex */
public final class EnumC36010h {

    /* renamed from: d */
    @InterfaceC55851c("Lodging")
    public static final EnumC36010h f137954d = new EnumC36010h("Lodging", 0);

    /* renamed from: e */
    @InterfaceC55851c("Flight")
    public static final EnumC36010h f137955e = new EnumC36010h("Flight", 1);

    /* renamed from: f */
    @InterfaceC55851c("Car")
    public static final EnumC36010h f137956f = new EnumC36010h("Car", 2);

    /* renamed from: g */
    @InterfaceC55851c("Cruise")
    public static final EnumC36010h f137957g = new EnumC36010h("Cruise", 3);

    /* renamed from: h */
    @InterfaceC55851c("Activity")
    public static final EnumC36010h f137958h = new EnumC36010h("Activity", 4);

    /* renamed from: i */
    @InterfaceC55851c("Ground Transportation")
    public static final EnumC36010h f137959i = new EnumC36010h("GroundTransportation", 5);

    /* renamed from: j */
    @InterfaceC55851c("Package")
    public static final EnumC36010h f137960j = new EnumC36010h("Package", 6);

    /* renamed from: k */
    @InterfaceC55851c("Insurance")
    public static final EnumC36010h f137961k = new EnumC36010h("Insurance", 7);

    /* renamed from: l */
    @InterfaceC55851c("Rail")
    public static final EnumC36010h f137962l = new EnumC36010h("Rail", 8);

    /* renamed from: m */
    public static final /* synthetic */ EnumC36010h[] f137963m;

    /* renamed from: n */
    public static final /* synthetic */ EnumEntries f137964n;

    static {
        EnumC36010h[] enumC36010hArrM107737a = m107737a();
        f137963m = enumC36010hArrM107737a;
        f137964n = EnumEntriesKt.m123683a(enumC36010hArrM107737a);
    }

    public EnumC36010h(String str, int i14) {
    }

    /* renamed from: a */
    public static final /* synthetic */ EnumC36010h[] m107737a() {
        return new EnumC36010h[]{f137954d, f137955e, f137956f, f137957g, f137958h, f137959i, f137960j, f137961k, f137962l};
    }

    public static EnumC36010h valueOf(String str) {
        return (EnumC36010h) Enum.valueOf(EnumC36010h.class, str);
    }

    public static EnumC36010h[] values() {
        return (EnumC36010h[]) f137963m.clone();
    }
}
