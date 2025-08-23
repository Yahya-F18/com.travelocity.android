package p11;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import np3.InterfaceC55851c;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: ProductLine.kt */
@Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\f\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\f¨\u0006\r"}, m122960d2 = {"Lp11/d;", "", "<init>", "(Ljava/lang/String;I)V", "d", "e", PhoneLaunchActivity.TAG, "g", "h", "i", "j", "k", "l", "lodging_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: p11.d */
/* loaded from: classes16.dex */
public final class EnumC59318d {

    /* renamed from: d */
    @InterfaceC55851c("Lodging")
    public static final EnumC59318d f235674d = new EnumC59318d("Lodging", 0);

    /* renamed from: e */
    @InterfaceC55851c("Flight")
    public static final EnumC59318d f235675e = new EnumC59318d("Flight", 1);

    /* renamed from: f */
    @InterfaceC55851c("Car")
    public static final EnumC59318d f235676f = new EnumC59318d("Car", 2);

    /* renamed from: g */
    @InterfaceC55851c("Cruise")
    public static final EnumC59318d f235677g = new EnumC59318d("Cruise", 3);

    /* renamed from: h */
    @InterfaceC55851c("Activity")
    public static final EnumC59318d f235678h = new EnumC59318d("Activity", 4);

    /* renamed from: i */
    @InterfaceC55851c("Ground Transportation")
    public static final EnumC59318d f235679i = new EnumC59318d("GroundTransportation", 5);

    /* renamed from: j */
    @InterfaceC55851c("Package")
    public static final EnumC59318d f235680j = new EnumC59318d("Package", 6);

    /* renamed from: k */
    @InterfaceC55851c("Insurance")
    public static final EnumC59318d f235681k = new EnumC59318d("Insurance", 7);

    /* renamed from: l */
    @InterfaceC55851c("Rail")
    public static final EnumC59318d f235682l = new EnumC59318d("Rail", 8);

    /* renamed from: m */
    public static final /* synthetic */ EnumC59318d[] f235683m;

    /* renamed from: n */
    public static final /* synthetic */ EnumEntries f235684n;

    static {
        EnumC59318d[] enumC59318dArrM185497a = m185497a();
        f235683m = enumC59318dArrM185497a;
        f235684n = EnumEntriesKt.m123683a(enumC59318dArrM185497a);
    }

    public EnumC59318d(String str, int i14) {
    }

    /* renamed from: a */
    public static final /* synthetic */ EnumC59318d[] m185497a() {
        return new EnumC59318d[]{f235674d, f235675e, f235676f, f235677g, f235678h, f235679i, f235680j, f235681k, f235682l};
    }

    public static EnumC59318d valueOf(String str) {
        return (EnumC59318d) Enum.valueOf(EnumC59318d.class, str);
    }

    public static EnumC59318d[] values() {
        return (EnumC59318d[]) f235683m.clone();
    }
}
