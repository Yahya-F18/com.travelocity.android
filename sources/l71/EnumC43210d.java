package l71;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import np3.InterfaceC55851c;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: PageProductLine.kt */
@Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\f\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\f¨\u0006\r"}, m122960d2 = {"Ll71/d;", "", "<init>", "(Ljava/lang/String;I)V", "d", "e", PhoneLaunchActivity.TAG, "g", "h", "i", "j", "k", "l", "pricing_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: l71.d */
/* loaded from: classes16.dex */
public final class EnumC43210d {

    /* renamed from: d */
    @InterfaceC55851c("Lodging")
    public static final EnumC43210d f172758d = new EnumC43210d("Lodging", 0);

    /* renamed from: e */
    @InterfaceC55851c("Flight")
    public static final EnumC43210d f172759e = new EnumC43210d("Flight", 1);

    /* renamed from: f */
    @InterfaceC55851c("Car")
    public static final EnumC43210d f172760f = new EnumC43210d("Car", 2);

    /* renamed from: g */
    @InterfaceC55851c("Cruise")
    public static final EnumC43210d f172761g = new EnumC43210d("Cruise", 3);

    /* renamed from: h */
    @InterfaceC55851c("Activity")
    public static final EnumC43210d f172762h = new EnumC43210d("Activity", 4);

    /* renamed from: i */
    @InterfaceC55851c("Ground Transportation")
    public static final EnumC43210d f172763i = new EnumC43210d("GroundTransportation", 5);

    /* renamed from: j */
    @InterfaceC55851c("Package")
    public static final EnumC43210d f172764j = new EnumC43210d("Package", 6);

    /* renamed from: k */
    @InterfaceC55851c("Insurance")
    public static final EnumC43210d f172765k = new EnumC43210d("Insurance", 7);

    /* renamed from: l */
    @InterfaceC55851c("Rail")
    public static final EnumC43210d f172766l = new EnumC43210d("Rail", 8);

    /* renamed from: m */
    public static final /* synthetic */ EnumC43210d[] f172767m;

    /* renamed from: n */
    public static final /* synthetic */ EnumEntries f172768n;

    static {
        EnumC43210d[] enumC43210dArrM136381a = m136381a();
        f172767m = enumC43210dArrM136381a;
        f172768n = EnumEntriesKt.m123683a(enumC43210dArrM136381a);
    }

    public EnumC43210d(String str, int i14) {
    }

    /* renamed from: a */
    public static final /* synthetic */ EnumC43210d[] m136381a() {
        return new EnumC43210d[]{f172758d, f172759e, f172760f, f172761g, f172762h, f172763i, f172764j, f172765k, f172766l};
    }

    public static EnumC43210d valueOf(String str) {
        return (EnumC43210d) Enum.valueOf(EnumC43210d.class, str);
    }

    public static EnumC43210d[] values() {
        return (EnumC43210d[]) f172767m.clone();
    }
}
