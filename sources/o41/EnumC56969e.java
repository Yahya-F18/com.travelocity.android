package o41;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import np3.InterfaceC55851c;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: PageProductLine.kt */
@Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\f\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\f¨\u0006\r"}, m122960d2 = {"Lo41/e;", "", "<init>", "(Ljava/lang/String;I)V", "d", "e", PhoneLaunchActivity.TAG, "g", "h", "i", "j", "k", "l", "checkout_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: o41.e */
/* loaded from: classes16.dex */
public final class EnumC56969e {

    /* renamed from: d */
    @InterfaceC55851c("Lodging")
    public static final EnumC56969e f225682d = new EnumC56969e("Lodging", 0);

    /* renamed from: e */
    @InterfaceC55851c("Flight")
    public static final EnumC56969e f225683e = new EnumC56969e("Flight", 1);

    /* renamed from: f */
    @InterfaceC55851c("Car")
    public static final EnumC56969e f225684f = new EnumC56969e("Car", 2);

    /* renamed from: g */
    @InterfaceC55851c("Cruise")
    public static final EnumC56969e f225685g = new EnumC56969e("Cruise", 3);

    /* renamed from: h */
    @InterfaceC55851c("Activity")
    public static final EnumC56969e f225686h = new EnumC56969e("Activity", 4);

    /* renamed from: i */
    @InterfaceC55851c("Ground Transportation")
    public static final EnumC56969e f225687i = new EnumC56969e("GroundTransportation", 5);

    /* renamed from: j */
    @InterfaceC55851c("Package")
    public static final EnumC56969e f225688j = new EnumC56969e("Package", 6);

    /* renamed from: k */
    @InterfaceC55851c("Insurance")
    public static final EnumC56969e f225689k = new EnumC56969e("Insurance", 7);

    /* renamed from: l */
    @InterfaceC55851c("Rail")
    public static final EnumC56969e f225690l = new EnumC56969e("Rail", 8);

    /* renamed from: m */
    public static final /* synthetic */ EnumC56969e[] f225691m;

    /* renamed from: n */
    public static final /* synthetic */ EnumEntries f225692n;

    static {
        EnumC56969e[] enumC56969eArrM177614a = m177614a();
        f225691m = enumC56969eArrM177614a;
        f225692n = EnumEntriesKt.m123683a(enumC56969eArrM177614a);
    }

    public EnumC56969e(String str, int i14) {
    }

    /* renamed from: a */
    public static final /* synthetic */ EnumC56969e[] m177614a() {
        return new EnumC56969e[]{f225682d, f225683e, f225684f, f225685g, f225686h, f225687i, f225688j, f225689k, f225690l};
    }

    public static EnumC56969e valueOf(String str) {
        return (EnumC56969e) Enum.valueOf(EnumC56969e.class, str);
    }

    public static EnumC56969e[] values() {
        return (EnumC56969e[]) f225691m.clone();
    }
}
