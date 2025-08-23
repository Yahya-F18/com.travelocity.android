package oz0;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import np3.InterfaceC55851c;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: PageProductLine.kt */
@Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\f\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\f¨\u0006\r"}, m122960d2 = {"Loz0/e;", "", "<init>", "(Ljava/lang/String;I)V", "d", "e", PhoneLaunchActivity.TAG, "g", "h", "i", "j", "k", "l", "lodging_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: oz0.e */
/* loaded from: classes16.dex */
public final class EnumC59113e {

    /* renamed from: d */
    @InterfaceC55851c("Lodging")
    public static final EnumC59113e f235034d = new EnumC59113e("Lodging", 0);

    /* renamed from: e */
    @InterfaceC55851c("Flight")
    public static final EnumC59113e f235035e = new EnumC59113e("Flight", 1);

    /* renamed from: f */
    @InterfaceC55851c("Car")
    public static final EnumC59113e f235036f = new EnumC59113e("Car", 2);

    /* renamed from: g */
    @InterfaceC55851c("Cruise")
    public static final EnumC59113e f235037g = new EnumC59113e("Cruise", 3);

    /* renamed from: h */
    @InterfaceC55851c("Activity")
    public static final EnumC59113e f235038h = new EnumC59113e("Activity", 4);

    /* renamed from: i */
    @InterfaceC55851c("Ground Transportation")
    public static final EnumC59113e f235039i = new EnumC59113e("GroundTransportation", 5);

    /* renamed from: j */
    @InterfaceC55851c("Package")
    public static final EnumC59113e f235040j = new EnumC59113e("Package", 6);

    /* renamed from: k */
    @InterfaceC55851c("Insurance")
    public static final EnumC59113e f235041k = new EnumC59113e("Insurance", 7);

    /* renamed from: l */
    @InterfaceC55851c("Rail")
    public static final EnumC59113e f235042l = new EnumC59113e("Rail", 8);

    /* renamed from: m */
    public static final /* synthetic */ EnumC59113e[] f235043m;

    /* renamed from: n */
    public static final /* synthetic */ EnumEntries f235044n;

    static {
        EnumC59113e[] enumC59113eArrM184974a = m184974a();
        f235043m = enumC59113eArrM184974a;
        f235044n = EnumEntriesKt.m123683a(enumC59113eArrM184974a);
    }

    public EnumC59113e(String str, int i14) {
    }

    /* renamed from: a */
    public static final /* synthetic */ EnumC59113e[] m184974a() {
        return new EnumC59113e[]{f235034d, f235035e, f235036f, f235037g, f235038h, f235039i, f235040j, f235041k, f235042l};
    }

    public static EnumC59113e valueOf(String str) {
        return (EnumC59113e) Enum.valueOf(EnumC59113e.class, str);
    }

    public static EnumC59113e[] values() {
        return (EnumC59113e[]) f235043m.clone();
    }
}
