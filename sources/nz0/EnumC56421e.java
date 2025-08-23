package nz0;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import np3.InterfaceC55851c;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: PageProductLine.kt */
@Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\f\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\f¨\u0006\r"}, m122960d2 = {"Lnz0/e;", "", "<init>", "(Ljava/lang/String;I)V", "d", "e", PhoneLaunchActivity.TAG, "g", "h", "i", "j", "k", "l", "lodging_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: nz0.e */
/* loaded from: classes16.dex */
public final class EnumC56421e {

    /* renamed from: d */
    @InterfaceC55851c("Lodging")
    public static final EnumC56421e f223617d = new EnumC56421e("Lodging", 0);

    /* renamed from: e */
    @InterfaceC55851c("Flight")
    public static final EnumC56421e f223618e = new EnumC56421e("Flight", 1);

    /* renamed from: f */
    @InterfaceC55851c("Car")
    public static final EnumC56421e f223619f = new EnumC56421e("Car", 2);

    /* renamed from: g */
    @InterfaceC55851c("Cruise")
    public static final EnumC56421e f223620g = new EnumC56421e("Cruise", 3);

    /* renamed from: h */
    @InterfaceC55851c("Activity")
    public static final EnumC56421e f223621h = new EnumC56421e("Activity", 4);

    /* renamed from: i */
    @InterfaceC55851c("Ground Transportation")
    public static final EnumC56421e f223622i = new EnumC56421e("GroundTransportation", 5);

    /* renamed from: j */
    @InterfaceC55851c("Package")
    public static final EnumC56421e f223623j = new EnumC56421e("Package", 6);

    /* renamed from: k */
    @InterfaceC55851c("Insurance")
    public static final EnumC56421e f223624k = new EnumC56421e("Insurance", 7);

    /* renamed from: l */
    @InterfaceC55851c("Rail")
    public static final EnumC56421e f223625l = new EnumC56421e("Rail", 8);

    /* renamed from: m */
    public static final /* synthetic */ EnumC56421e[] f223626m;

    /* renamed from: n */
    public static final /* synthetic */ EnumEntries f223627n;

    static {
        EnumC56421e[] enumC56421eArrM175741a = m175741a();
        f223626m = enumC56421eArrM175741a;
        f223627n = EnumEntriesKt.m123683a(enumC56421eArrM175741a);
    }

    public EnumC56421e(String str, int i14) {
    }

    /* renamed from: a */
    public static final /* synthetic */ EnumC56421e[] m175741a() {
        return new EnumC56421e[]{f223617d, f223618e, f223619f, f223620g, f223621h, f223622i, f223623j, f223624k, f223625l};
    }

    public static EnumC56421e valueOf(String str) {
        return (EnumC56421e) Enum.valueOf(EnumC56421e.class, str);
    }

    public static EnumC56421e[] values() {
        return (EnumC56421e[]) f223626m.clone();
    }
}
