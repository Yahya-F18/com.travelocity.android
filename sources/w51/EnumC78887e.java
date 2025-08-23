package w51;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import np3.InterfaceC55851c;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: PageProductLine.kt */
@Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\f\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\f¨\u0006\r"}, m122960d2 = {"Lw51/e;", "", "<init>", "(Ljava/lang/String;I)V", "d", "e", PhoneLaunchActivity.TAG, "g", "h", "i", "j", "k", "l", "checkout_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: w51.e */
/* loaded from: classes16.dex */
public final class EnumC78887e {

    /* renamed from: d */
    @InterfaceC55851c("Lodging")
    public static final EnumC78887e f323696d = new EnumC78887e("Lodging", 0);

    /* renamed from: e */
    @InterfaceC55851c("Flight")
    public static final EnumC78887e f323697e = new EnumC78887e("Flight", 1);

    /* renamed from: f */
    @InterfaceC55851c("Car")
    public static final EnumC78887e f323698f = new EnumC78887e("Car", 2);

    /* renamed from: g */
    @InterfaceC55851c("Cruise")
    public static final EnumC78887e f323699g = new EnumC78887e("Cruise", 3);

    /* renamed from: h */
    @InterfaceC55851c("Activity")
    public static final EnumC78887e f323700h = new EnumC78887e("Activity", 4);

    /* renamed from: i */
    @InterfaceC55851c("Ground Transportation")
    public static final EnumC78887e f323701i = new EnumC78887e("GroundTransportation", 5);

    /* renamed from: j */
    @InterfaceC55851c("Package")
    public static final EnumC78887e f323702j = new EnumC78887e("Package", 6);

    /* renamed from: k */
    @InterfaceC55851c("Insurance")
    public static final EnumC78887e f323703k = new EnumC78887e("Insurance", 7);

    /* renamed from: l */
    @InterfaceC55851c("Rail")
    public static final EnumC78887e f323704l = new EnumC78887e("Rail", 8);

    /* renamed from: m */
    public static final /* synthetic */ EnumC78887e[] f323705m;

    /* renamed from: n */
    public static final /* synthetic */ EnumEntries f323706n;

    static {
        EnumC78887e[] enumC78887eArrM247640a = m247640a();
        f323705m = enumC78887eArrM247640a;
        f323706n = EnumEntriesKt.m123683a(enumC78887eArrM247640a);
    }

    public EnumC78887e(String str, int i14) {
    }

    /* renamed from: a */
    public static final /* synthetic */ EnumC78887e[] m247640a() {
        return new EnumC78887e[]{f323696d, f323697e, f323698f, f323699g, f323700h, f323701i, f323702j, f323703k, f323704l};
    }

    public static EnumC78887e valueOf(String str) {
        return (EnumC78887e) Enum.valueOf(EnumC78887e.class, str);
    }

    public static EnumC78887e[] values() {
        return (EnumC78887e[]) f323705m.clone();
    }
}
