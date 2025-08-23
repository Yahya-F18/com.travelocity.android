package h41;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import np3.InterfaceC55851c;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: PageProductLine.kt */
@Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\f\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\f¨\u0006\r"}, m122960d2 = {"Lh41/e;", "", "<init>", "(Ljava/lang/String;I)V", "d", "e", PhoneLaunchActivity.TAG, "g", "h", "i", "j", "k", "l", "checkout_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: h41.e */
/* loaded from: classes16.dex */
public final class EnumC31349e {

    /* renamed from: d */
    @InterfaceC55851c("Lodging")
    public static final EnumC31349e f117411d = new EnumC31349e("Lodging", 0);

    /* renamed from: e */
    @InterfaceC55851c("Flight")
    public static final EnumC31349e f117412e = new EnumC31349e("Flight", 1);

    /* renamed from: f */
    @InterfaceC55851c("Car")
    public static final EnumC31349e f117413f = new EnumC31349e("Car", 2);

    /* renamed from: g */
    @InterfaceC55851c("Cruise")
    public static final EnumC31349e f117414g = new EnumC31349e("Cruise", 3);

    /* renamed from: h */
    @InterfaceC55851c("Activity")
    public static final EnumC31349e f117415h = new EnumC31349e("Activity", 4);

    /* renamed from: i */
    @InterfaceC55851c("Ground Transportation")
    public static final EnumC31349e f117416i = new EnumC31349e("GroundTransportation", 5);

    /* renamed from: j */
    @InterfaceC55851c("Package")
    public static final EnumC31349e f117417j = new EnumC31349e("Package", 6);

    /* renamed from: k */
    @InterfaceC55851c("Insurance")
    public static final EnumC31349e f117418k = new EnumC31349e("Insurance", 7);

    /* renamed from: l */
    @InterfaceC55851c("Rail")
    public static final EnumC31349e f117419l = new EnumC31349e("Rail", 8);

    /* renamed from: m */
    public static final /* synthetic */ EnumC31349e[] f117420m;

    /* renamed from: n */
    public static final /* synthetic */ EnumEntries f117421n;

    static {
        EnumC31349e[] enumC31349eArrM93402a = m93402a();
        f117420m = enumC31349eArrM93402a;
        f117421n = EnumEntriesKt.m123683a(enumC31349eArrM93402a);
    }

    public EnumC31349e(String str, int i14) {
    }

    /* renamed from: a */
    public static final /* synthetic */ EnumC31349e[] m93402a() {
        return new EnumC31349e[]{f117411d, f117412e, f117413f, f117414g, f117415h, f117416i, f117417j, f117418k, f117419l};
    }

    public static EnumC31349e valueOf(String str) {
        return (EnumC31349e) Enum.valueOf(EnumC31349e.class, str);
    }

    public static EnumC31349e[] values() {
        return (EnumC31349e[]) f117420m.clone();
    }
}
