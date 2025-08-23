package q01;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import np3.InterfaceC55851c;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: PageProductLine.kt */
@Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\f\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\f¨\u0006\r"}, m122960d2 = {"Lq01/f;", "", "<init>", "(Ljava/lang/String;I)V", "d", "e", PhoneLaunchActivity.TAG, "g", "h", "i", "j", "k", "l", "checkout_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: q01.f */
/* loaded from: classes16.dex */
public final class EnumC61744f {

    /* renamed from: d */
    @InterfaceC55851c("Lodging")
    public static final EnumC61744f f245520d = new EnumC61744f("Lodging", 0);

    /* renamed from: e */
    @InterfaceC55851c("Flight")
    public static final EnumC61744f f245521e = new EnumC61744f("Flight", 1);

    /* renamed from: f */
    @InterfaceC55851c("Car")
    public static final EnumC61744f f245522f = new EnumC61744f("Car", 2);

    /* renamed from: g */
    @InterfaceC55851c("Cruise")
    public static final EnumC61744f f245523g = new EnumC61744f("Cruise", 3);

    /* renamed from: h */
    @InterfaceC55851c("Activity")
    public static final EnumC61744f f245524h = new EnumC61744f("Activity", 4);

    /* renamed from: i */
    @InterfaceC55851c("Ground Transportation")
    public static final EnumC61744f f245525i = new EnumC61744f("GroundTransportation", 5);

    /* renamed from: j */
    @InterfaceC55851c("Package")
    public static final EnumC61744f f245526j = new EnumC61744f("Package", 6);

    /* renamed from: k */
    @InterfaceC55851c("Insurance")
    public static final EnumC61744f f245527k = new EnumC61744f("Insurance", 7);

    /* renamed from: l */
    @InterfaceC55851c("Rail")
    public static final EnumC61744f f245528l = new EnumC61744f("Rail", 8);

    /* renamed from: m */
    public static final /* synthetic */ EnumC61744f[] f245529m;

    /* renamed from: n */
    public static final /* synthetic */ EnumEntries f245530n;

    static {
        EnumC61744f[] enumC61744fArrM192561a = m192561a();
        f245529m = enumC61744fArrM192561a;
        f245530n = EnumEntriesKt.m123683a(enumC61744fArrM192561a);
    }

    public EnumC61744f(String str, int i14) {
    }

    /* renamed from: a */
    public static final /* synthetic */ EnumC61744f[] m192561a() {
        return new EnumC61744f[]{f245520d, f245521e, f245522f, f245523g, f245524h, f245525i, f245526j, f245527k, f245528l};
    }

    public static EnumC61744f valueOf(String str) {
        return (EnumC61744f) Enum.valueOf(EnumC61744f.class, str);
    }

    public static EnumC61744f[] values() {
        return (EnumC61744f[]) f245529m.clone();
    }
}
