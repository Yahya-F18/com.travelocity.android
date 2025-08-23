package n61;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import np3.InterfaceC55851c;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: PageProductLine.kt */
@Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\f\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\f¨\u0006\r"}, m122960d2 = {"Ln61/d;", "", "<init>", "(Ljava/lang/String;I)V", "d", "e", PhoneLaunchActivity.TAG, "g", "h", "i", "j", "k", "l", "checkout_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: n61.d */
/* loaded from: classes16.dex */
public final class EnumC53731d {

    /* renamed from: d */
    @InterfaceC55851c("Lodging")
    public static final EnumC53731d f215242d = new EnumC53731d("Lodging", 0);

    /* renamed from: e */
    @InterfaceC55851c("Flight")
    public static final EnumC53731d f215243e = new EnumC53731d("Flight", 1);

    /* renamed from: f */
    @InterfaceC55851c("Car")
    public static final EnumC53731d f215244f = new EnumC53731d("Car", 2);

    /* renamed from: g */
    @InterfaceC55851c("Cruise")
    public static final EnumC53731d f215245g = new EnumC53731d("Cruise", 3);

    /* renamed from: h */
    @InterfaceC55851c("Activity")
    public static final EnumC53731d f215246h = new EnumC53731d("Activity", 4);

    /* renamed from: i */
    @InterfaceC55851c("Ground Transportation")
    public static final EnumC53731d f215247i = new EnumC53731d("GroundTransportation", 5);

    /* renamed from: j */
    @InterfaceC55851c("Package")
    public static final EnumC53731d f215248j = new EnumC53731d("Package", 6);

    /* renamed from: k */
    @InterfaceC55851c("Insurance")
    public static final EnumC53731d f215249k = new EnumC53731d("Insurance", 7);

    /* renamed from: l */
    @InterfaceC55851c("Rail")
    public static final EnumC53731d f215250l = new EnumC53731d("Rail", 8);

    /* renamed from: m */
    public static final /* synthetic */ EnumC53731d[] f215251m;

    /* renamed from: n */
    public static final /* synthetic */ EnumEntries f215252n;

    static {
        EnumC53731d[] enumC53731dArrM168428a = m168428a();
        f215251m = enumC53731dArrM168428a;
        f215252n = EnumEntriesKt.m123683a(enumC53731dArrM168428a);
    }

    public EnumC53731d(String str, int i14) {
    }

    /* renamed from: a */
    public static final /* synthetic */ EnumC53731d[] m168428a() {
        return new EnumC53731d[]{f215242d, f215243e, f215244f, f215245g, f215246h, f215247i, f215248j, f215249k, f215250l};
    }

    public static EnumC53731d valueOf(String str) {
        return (EnumC53731d) Enum.valueOf(EnumC53731d.class, str);
    }

    public static EnumC53731d[] values() {
        return (EnumC53731d[]) f215251m.clone();
    }
}
