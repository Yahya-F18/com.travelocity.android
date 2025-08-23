package m41;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import np3.InterfaceC55851c;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: PageProductLine.kt */
@Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\f\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\f¨\u0006\r"}, m122960d2 = {"Lm41/e;", "", "<init>", "(Ljava/lang/String;I)V", "d", "e", PhoneLaunchActivity.TAG, "g", "h", "i", "j", "k", "l", "checkout_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: m41.e */
/* loaded from: classes16.dex */
public final class EnumC46171e {

    /* renamed from: d */
    @InterfaceC55851c("Lodging")
    public static final EnumC46171e f185390d = new EnumC46171e("Lodging", 0);

    /* renamed from: e */
    @InterfaceC55851c("Flight")
    public static final EnumC46171e f185391e = new EnumC46171e("Flight", 1);

    /* renamed from: f */
    @InterfaceC55851c("Car")
    public static final EnumC46171e f185392f = new EnumC46171e("Car", 2);

    /* renamed from: g */
    @InterfaceC55851c("Cruise")
    public static final EnumC46171e f185393g = new EnumC46171e("Cruise", 3);

    /* renamed from: h */
    @InterfaceC55851c("Activity")
    public static final EnumC46171e f185394h = new EnumC46171e("Activity", 4);

    /* renamed from: i */
    @InterfaceC55851c("Ground Transportation")
    public static final EnumC46171e f185395i = new EnumC46171e("GroundTransportation", 5);

    /* renamed from: j */
    @InterfaceC55851c("Package")
    public static final EnumC46171e f185396j = new EnumC46171e("Package", 6);

    /* renamed from: k */
    @InterfaceC55851c("Insurance")
    public static final EnumC46171e f185397k = new EnumC46171e("Insurance", 7);

    /* renamed from: l */
    @InterfaceC55851c("Rail")
    public static final EnumC46171e f185398l = new EnumC46171e("Rail", 8);

    /* renamed from: m */
    public static final /* synthetic */ EnumC46171e[] f185399m;

    /* renamed from: n */
    public static final /* synthetic */ EnumEntries f185400n;

    static {
        EnumC46171e[] enumC46171eArrM145609a = m145609a();
        f185399m = enumC46171eArrM145609a;
        f185400n = EnumEntriesKt.m123683a(enumC46171eArrM145609a);
    }

    public EnumC46171e(String str, int i14) {
    }

    /* renamed from: a */
    public static final /* synthetic */ EnumC46171e[] m145609a() {
        return new EnumC46171e[]{f185390d, f185391e, f185392f, f185393g, f185394h, f185395i, f185396j, f185397k, f185398l};
    }

    public static EnumC46171e valueOf(String str) {
        return (EnumC46171e) Enum.valueOf(EnumC46171e.class, str);
    }

    public static EnumC46171e[] values() {
        return (EnumC46171e[]) f185399m.clone();
    }
}
