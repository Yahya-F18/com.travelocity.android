package bl0;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import np3.InterfaceC55851c;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: PageProductLine.kt */
@Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\f\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\f¨\u0006\r"}, m122960d2 = {"Lbl0/d;", "", "<init>", "(Ljava/lang/String;I)V", "d", "e", PhoneLaunchActivity.TAG, "g", "h", "i", "j", "k", "l", "flights_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: bl0.d */
/* loaded from: classes16.dex */
public final class EnumC6690d {

    /* renamed from: d */
    @InterfaceC55851c("Lodging")
    public static final EnumC6690d f35075d = new EnumC6690d("Lodging", 0);

    /* renamed from: e */
    @InterfaceC55851c("Flight")
    public static final EnumC6690d f35076e = new EnumC6690d("Flight", 1);

    /* renamed from: f */
    @InterfaceC55851c("Car")
    public static final EnumC6690d f35077f = new EnumC6690d("Car", 2);

    /* renamed from: g */
    @InterfaceC55851c("Cruise")
    public static final EnumC6690d f35078g = new EnumC6690d("Cruise", 3);

    /* renamed from: h */
    @InterfaceC55851c("Activity")
    public static final EnumC6690d f35079h = new EnumC6690d("Activity", 4);

    /* renamed from: i */
    @InterfaceC55851c("Ground Transportation")
    public static final EnumC6690d f35080i = new EnumC6690d("GroundTransportation", 5);

    /* renamed from: j */
    @InterfaceC55851c("Package")
    public static final EnumC6690d f35081j = new EnumC6690d("Package", 6);

    /* renamed from: k */
    @InterfaceC55851c("Insurance")
    public static final EnumC6690d f35082k = new EnumC6690d("Insurance", 7);

    /* renamed from: l */
    @InterfaceC55851c("Rail")
    public static final EnumC6690d f35083l = new EnumC6690d("Rail", 8);

    /* renamed from: m */
    public static final /* synthetic */ EnumC6690d[] f35084m;

    /* renamed from: n */
    public static final /* synthetic */ EnumEntries f35085n;

    static {
        EnumC6690d[] enumC6690dArrM29020a = m29020a();
        f35084m = enumC6690dArrM29020a;
        f35085n = EnumEntriesKt.m123683a(enumC6690dArrM29020a);
    }

    public EnumC6690d(String str, int i14) {
    }

    /* renamed from: a */
    public static final /* synthetic */ EnumC6690d[] m29020a() {
        return new EnumC6690d[]{f35075d, f35076e, f35077f, f35078g, f35079h, f35080i, f35081j, f35082k, f35083l};
    }

    public static EnumC6690d valueOf(String str) {
        return (EnumC6690d) Enum.valueOf(EnumC6690d.class, str);
    }

    public static EnumC6690d[] values() {
        return (EnumC6690d[]) f35084m.clone();
    }
}
