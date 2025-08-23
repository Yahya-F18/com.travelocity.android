package il0;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import np3.InterfaceC55851c;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: PageProductLine.kt */
@Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\f\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\f¨\u0006\r"}, m122960d2 = {"Lil0/d;", "", "<init>", "(Ljava/lang/String;I)V", "d", "e", PhoneLaunchActivity.TAG, "g", "h", "i", "j", "k", "l", "flights_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: il0.d */
/* loaded from: classes16.dex */
public final class EnumC34879d {

    /* renamed from: d */
    @InterfaceC55851c("Lodging")
    public static final EnumC34879d f132926d = new EnumC34879d("Lodging", 0);

    /* renamed from: e */
    @InterfaceC55851c("Flight")
    public static final EnumC34879d f132927e = new EnumC34879d("Flight", 1);

    /* renamed from: f */
    @InterfaceC55851c("Car")
    public static final EnumC34879d f132928f = new EnumC34879d("Car", 2);

    /* renamed from: g */
    @InterfaceC55851c("Cruise")
    public static final EnumC34879d f132929g = new EnumC34879d("Cruise", 3);

    /* renamed from: h */
    @InterfaceC55851c("Activity")
    public static final EnumC34879d f132930h = new EnumC34879d("Activity", 4);

    /* renamed from: i */
    @InterfaceC55851c("Ground Transportation")
    public static final EnumC34879d f132931i = new EnumC34879d("GroundTransportation", 5);

    /* renamed from: j */
    @InterfaceC55851c("Package")
    public static final EnumC34879d f132932j = new EnumC34879d("Package", 6);

    /* renamed from: k */
    @InterfaceC55851c("Insurance")
    public static final EnumC34879d f132933k = new EnumC34879d("Insurance", 7);

    /* renamed from: l */
    @InterfaceC55851c("Rail")
    public static final EnumC34879d f132934l = new EnumC34879d("Rail", 8);

    /* renamed from: m */
    public static final /* synthetic */ EnumC34879d[] f132935m;

    /* renamed from: n */
    public static final /* synthetic */ EnumEntries f132936n;

    static {
        EnumC34879d[] enumC34879dArrM104337a = m104337a();
        f132935m = enumC34879dArrM104337a;
        f132936n = EnumEntriesKt.m123683a(enumC34879dArrM104337a);
    }

    public EnumC34879d(String str, int i14) {
    }

    /* renamed from: a */
    public static final /* synthetic */ EnumC34879d[] m104337a() {
        return new EnumC34879d[]{f132926d, f132927e, f132928f, f132929g, f132930h, f132931i, f132932j, f132933k, f132934l};
    }

    public static EnumC34879d valueOf(String str) {
        return (EnumC34879d) Enum.valueOf(EnumC34879d.class, str);
    }

    public static EnumC34879d[] values() {
        return (EnumC34879d[]) f132935m.clone();
    }
}
