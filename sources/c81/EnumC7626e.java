package c81;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import np3.InterfaceC55851c;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: ProductLine.kt */
@Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\f\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\f¨\u0006\r"}, m122960d2 = {"Lc81/e;", "", "<init>", "(Ljava/lang/String;I)V", "d", "e", PhoneLaunchActivity.TAG, "g", "h", "i", "j", "k", "l", "lodging_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: c81.e */
/* loaded from: classes16.dex */
public final class EnumC7626e {

    /* renamed from: d */
    @InterfaceC55851c("Lodging")
    public static final EnumC7626e f39223d = new EnumC7626e("Lodging", 0);

    /* renamed from: e */
    @InterfaceC55851c("Flight")
    public static final EnumC7626e f39224e = new EnumC7626e("Flight", 1);

    /* renamed from: f */
    @InterfaceC55851c("Car")
    public static final EnumC7626e f39225f = new EnumC7626e("Car", 2);

    /* renamed from: g */
    @InterfaceC55851c("Cruise")
    public static final EnumC7626e f39226g = new EnumC7626e("Cruise", 3);

    /* renamed from: h */
    @InterfaceC55851c("Activity")
    public static final EnumC7626e f39227h = new EnumC7626e("Activity", 4);

    /* renamed from: i */
    @InterfaceC55851c("Ground Transportation")
    public static final EnumC7626e f39228i = new EnumC7626e("GroundTransportation", 5);

    /* renamed from: j */
    @InterfaceC55851c("Package")
    public static final EnumC7626e f39229j = new EnumC7626e("Package", 6);

    /* renamed from: k */
    @InterfaceC55851c("Insurance")
    public static final EnumC7626e f39230k = new EnumC7626e("Insurance", 7);

    /* renamed from: l */
    @InterfaceC55851c("Rail")
    public static final EnumC7626e f39231l = new EnumC7626e("Rail", 8);

    /* renamed from: m */
    public static final /* synthetic */ EnumC7626e[] f39232m;

    /* renamed from: n */
    public static final /* synthetic */ EnumEntries f39233n;

    static {
        EnumC7626e[] enumC7626eArrM31714a = m31714a();
        f39232m = enumC7626eArrM31714a;
        f39233n = EnumEntriesKt.m123683a(enumC7626eArrM31714a);
    }

    public EnumC7626e(String str, int i14) {
    }

    /* renamed from: a */
    public static final /* synthetic */ EnumC7626e[] m31714a() {
        return new EnumC7626e[]{f39223d, f39224e, f39225f, f39226g, f39227h, f39228i, f39229j, f39230k, f39231l};
    }

    public static EnumC7626e valueOf(String str) {
        return (EnumC7626e) Enum.valueOf(EnumC7626e.class, str);
    }

    public static EnumC7626e[] values() {
        return (EnumC7626e[]) f39232m.clone();
    }
}
