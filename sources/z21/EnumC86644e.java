package z21;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import np3.InterfaceC55851c;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: PageProductLine.kt */
@Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\f\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\f¨\u0006\r"}, m122960d2 = {"Lz21/e;", "", "<init>", "(Ljava/lang/String;I)V", "d", "e", PhoneLaunchActivity.TAG, "g", "h", "i", "j", "k", "l", "insurtech_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: z21.e */
/* loaded from: classes16.dex */
public final class EnumC86644e {

    /* renamed from: d */
    @InterfaceC55851c("Lodging")
    public static final EnumC86644e f357547d = new EnumC86644e("Lodging", 0);

    /* renamed from: e */
    @InterfaceC55851c("Flight")
    public static final EnumC86644e f357548e = new EnumC86644e("Flight", 1);

    /* renamed from: f */
    @InterfaceC55851c("Car")
    public static final EnumC86644e f357549f = new EnumC86644e("Car", 2);

    /* renamed from: g */
    @InterfaceC55851c("Cruise")
    public static final EnumC86644e f357550g = new EnumC86644e("Cruise", 3);

    /* renamed from: h */
    @InterfaceC55851c("Activity")
    public static final EnumC86644e f357551h = new EnumC86644e("Activity", 4);

    /* renamed from: i */
    @InterfaceC55851c("Ground Transportation")
    public static final EnumC86644e f357552i = new EnumC86644e("GroundTransportation", 5);

    /* renamed from: j */
    @InterfaceC55851c("Package")
    public static final EnumC86644e f357553j = new EnumC86644e("Package", 6);

    /* renamed from: k */
    @InterfaceC55851c("Insurance")
    public static final EnumC86644e f357554k = new EnumC86644e("Insurance", 7);

    /* renamed from: l */
    @InterfaceC55851c("Rail")
    public static final EnumC86644e f357555l = new EnumC86644e("Rail", 8);

    /* renamed from: m */
    public static final /* synthetic */ EnumC86644e[] f357556m;

    /* renamed from: n */
    public static final /* synthetic */ EnumEntries f357557n;

    static {
        EnumC86644e[] enumC86644eArrM272009a = m272009a();
        f357556m = enumC86644eArrM272009a;
        f357557n = EnumEntriesKt.m123683a(enumC86644eArrM272009a);
    }

    public EnumC86644e(String str, int i14) {
    }

    /* renamed from: a */
    public static final /* synthetic */ EnumC86644e[] m272009a() {
        return new EnumC86644e[]{f357547d, f357548e, f357549f, f357550g, f357551h, f357552i, f357553j, f357554k, f357555l};
    }

    public static EnumC86644e valueOf(String str) {
        return (EnumC86644e) Enum.valueOf(EnumC86644e.class, str);
    }

    public static EnumC86644e[] values() {
        return (EnumC86644e[]) f357556m.clone();
    }
}
