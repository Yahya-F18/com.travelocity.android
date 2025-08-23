package d81;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import np3.InterfaceC55851c;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: ProductLine.kt */
@Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\f\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\f¨\u0006\r"}, m122960d2 = {"Ld81/e;", "", "<init>", "(Ljava/lang/String;I)V", "d", "e", PhoneLaunchActivity.TAG, "g", "h", "i", "j", "k", "l", "lodging_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: d81.e */
/* loaded from: classes16.dex */
public final class EnumC21362e {

    /* renamed from: d */
    @InterfaceC55851c("Lodging")
    public static final EnumC21362e f73661d = new EnumC21362e("Lodging", 0);

    /* renamed from: e */
    @InterfaceC55851c("Flight")
    public static final EnumC21362e f73662e = new EnumC21362e("Flight", 1);

    /* renamed from: f */
    @InterfaceC55851c("Car")
    public static final EnumC21362e f73663f = new EnumC21362e("Car", 2);

    /* renamed from: g */
    @InterfaceC55851c("Cruise")
    public static final EnumC21362e f73664g = new EnumC21362e("Cruise", 3);

    /* renamed from: h */
    @InterfaceC55851c("Activity")
    public static final EnumC21362e f73665h = new EnumC21362e("Activity", 4);

    /* renamed from: i */
    @InterfaceC55851c("Ground Transportation")
    public static final EnumC21362e f73666i = new EnumC21362e("GroundTransportation", 5);

    /* renamed from: j */
    @InterfaceC55851c("Package")
    public static final EnumC21362e f73667j = new EnumC21362e("Package", 6);

    /* renamed from: k */
    @InterfaceC55851c("Insurance")
    public static final EnumC21362e f73668k = new EnumC21362e("Insurance", 7);

    /* renamed from: l */
    @InterfaceC55851c("Rail")
    public static final EnumC21362e f73669l = new EnumC21362e("Rail", 8);

    /* renamed from: m */
    public static final /* synthetic */ EnumC21362e[] f73670m;

    /* renamed from: n */
    public static final /* synthetic */ EnumEntries f73671n;

    static {
        EnumC21362e[] enumC21362eArrM62735a = m62735a();
        f73670m = enumC21362eArrM62735a;
        f73671n = EnumEntriesKt.m123683a(enumC21362eArrM62735a);
    }

    public EnumC21362e(String str, int i14) {
    }

    /* renamed from: a */
    public static final /* synthetic */ EnumC21362e[] m62735a() {
        return new EnumC21362e[]{f73661d, f73662e, f73663f, f73664g, f73665h, f73666i, f73667j, f73668k, f73669l};
    }

    public static EnumC21362e valueOf(String str) {
        return (EnumC21362e) Enum.valueOf(EnumC21362e.class, str);
    }

    public static EnumC21362e[] values() {
        return (EnumC21362e[]) f73670m.clone();
    }
}
