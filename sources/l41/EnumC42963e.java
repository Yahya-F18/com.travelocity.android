package l41;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import np3.InterfaceC55851c;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: PageProductLine.kt */
@Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\f\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\f¨\u0006\r"}, m122960d2 = {"Ll41/e;", "", "<init>", "(Ljava/lang/String;I)V", "d", "e", PhoneLaunchActivity.TAG, "g", "h", "i", "j", "k", "l", "checkout_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: l41.e */
/* loaded from: classes16.dex */
public final class EnumC42963e {

    /* renamed from: d */
    @InterfaceC55851c("Lodging")
    public static final EnumC42963e f171267d = new EnumC42963e("Lodging", 0);

    /* renamed from: e */
    @InterfaceC55851c("Flight")
    public static final EnumC42963e f171268e = new EnumC42963e("Flight", 1);

    /* renamed from: f */
    @InterfaceC55851c("Car")
    public static final EnumC42963e f171269f = new EnumC42963e("Car", 2);

    /* renamed from: g */
    @InterfaceC55851c("Cruise")
    public static final EnumC42963e f171270g = new EnumC42963e("Cruise", 3);

    /* renamed from: h */
    @InterfaceC55851c("Activity")
    public static final EnumC42963e f171271h = new EnumC42963e("Activity", 4);

    /* renamed from: i */
    @InterfaceC55851c("Ground Transportation")
    public static final EnumC42963e f171272i = new EnumC42963e("GroundTransportation", 5);

    /* renamed from: j */
    @InterfaceC55851c("Package")
    public static final EnumC42963e f171273j = new EnumC42963e("Package", 6);

    /* renamed from: k */
    @InterfaceC55851c("Insurance")
    public static final EnumC42963e f171274k = new EnumC42963e("Insurance", 7);

    /* renamed from: l */
    @InterfaceC55851c("Rail")
    public static final EnumC42963e f171275l = new EnumC42963e("Rail", 8);

    /* renamed from: m */
    public static final /* synthetic */ EnumC42963e[] f171276m;

    /* renamed from: n */
    public static final /* synthetic */ EnumEntries f171277n;

    static {
        EnumC42963e[] enumC42963eArrM135520a = m135520a();
        f171276m = enumC42963eArrM135520a;
        f171277n = EnumEntriesKt.m123683a(enumC42963eArrM135520a);
    }

    public EnumC42963e(String str, int i14) {
    }

    /* renamed from: a */
    public static final /* synthetic */ EnumC42963e[] m135520a() {
        return new EnumC42963e[]{f171267d, f171268e, f171269f, f171270g, f171271h, f171272i, f171273j, f171274k, f171275l};
    }

    public static EnumC42963e valueOf(String str) {
        return (EnumC42963e) Enum.valueOf(EnumC42963e.class, str);
    }

    public static EnumC42963e[] values() {
        return (EnumC42963e[]) f171276m.clone();
    }
}
