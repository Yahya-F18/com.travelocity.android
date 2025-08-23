package ll0;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import np3.InterfaceC55851c;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: PageProductLine.kt */
@Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\f\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\f¨\u0006\r"}, m122960d2 = {"Lll0/d;", "", "<init>", "(Ljava/lang/String;I)V", "d", "e", PhoneLaunchActivity.TAG, "g", "h", "i", "j", "k", "l", "flights_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: ll0.d */
/* loaded from: classes16.dex */
public final class EnumC44327d {

    /* renamed from: d */
    @InterfaceC55851c("Lodging")
    public static final EnumC44327d f177841d = new EnumC44327d("Lodging", 0);

    /* renamed from: e */
    @InterfaceC55851c("Flight")
    public static final EnumC44327d f177842e = new EnumC44327d("Flight", 1);

    /* renamed from: f */
    @InterfaceC55851c("Car")
    public static final EnumC44327d f177843f = new EnumC44327d("Car", 2);

    /* renamed from: g */
    @InterfaceC55851c("Cruise")
    public static final EnumC44327d f177844g = new EnumC44327d("Cruise", 3);

    /* renamed from: h */
    @InterfaceC55851c("Activity")
    public static final EnumC44327d f177845h = new EnumC44327d("Activity", 4);

    /* renamed from: i */
    @InterfaceC55851c("Ground Transportation")
    public static final EnumC44327d f177846i = new EnumC44327d("GroundTransportation", 5);

    /* renamed from: j */
    @InterfaceC55851c("Package")
    public static final EnumC44327d f177847j = new EnumC44327d("Package", 6);

    /* renamed from: k */
    @InterfaceC55851c("Insurance")
    public static final EnumC44327d f177848k = new EnumC44327d("Insurance", 7);

    /* renamed from: l */
    @InterfaceC55851c("Rail")
    public static final EnumC44327d f177849l = new EnumC44327d("Rail", 8);

    /* renamed from: m */
    public static final /* synthetic */ EnumC44327d[] f177850m;

    /* renamed from: n */
    public static final /* synthetic */ EnumEntries f177851n;

    static {
        EnumC44327d[] enumC44327dArrM139632a = m139632a();
        f177850m = enumC44327dArrM139632a;
        f177851n = EnumEntriesKt.m123683a(enumC44327dArrM139632a);
    }

    public EnumC44327d(String str, int i14) {
    }

    /* renamed from: a */
    public static final /* synthetic */ EnumC44327d[] m139632a() {
        return new EnumC44327d[]{f177841d, f177842e, f177843f, f177844g, f177845h, f177846i, f177847j, f177848k, f177849l};
    }

    public static EnumC44327d valueOf(String str) {
        return (EnumC44327d) Enum.valueOf(EnumC44327d.class, str);
    }

    public static EnumC44327d[] values() {
        return (EnumC44327d[]) f177850m.clone();
    }
}
