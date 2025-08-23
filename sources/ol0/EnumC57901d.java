package ol0;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import np3.InterfaceC55851c;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: PageProductLine.kt */
@Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\f\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\f¨\u0006\r"}, m122960d2 = {"Lol0/d;", "", "<init>", "(Ljava/lang/String;I)V", "d", "e", PhoneLaunchActivity.TAG, "g", "h", "i", "j", "k", "l", "flights_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: ol0.d */
/* loaded from: classes16.dex */
public final class EnumC57901d {

    /* renamed from: d */
    @InterfaceC55851c("Lodging")
    public static final EnumC57901d f230230d = new EnumC57901d("Lodging", 0);

    /* renamed from: e */
    @InterfaceC55851c("Flight")
    public static final EnumC57901d f230231e = new EnumC57901d("Flight", 1);

    /* renamed from: f */
    @InterfaceC55851c("Car")
    public static final EnumC57901d f230232f = new EnumC57901d("Car", 2);

    /* renamed from: g */
    @InterfaceC55851c("Cruise")
    public static final EnumC57901d f230233g = new EnumC57901d("Cruise", 3);

    /* renamed from: h */
    @InterfaceC55851c("Activity")
    public static final EnumC57901d f230234h = new EnumC57901d("Activity", 4);

    /* renamed from: i */
    @InterfaceC55851c("Ground Transportation")
    public static final EnumC57901d f230235i = new EnumC57901d("GroundTransportation", 5);

    /* renamed from: j */
    @InterfaceC55851c("Package")
    public static final EnumC57901d f230236j = new EnumC57901d("Package", 6);

    /* renamed from: k */
    @InterfaceC55851c("Insurance")
    public static final EnumC57901d f230237k = new EnumC57901d("Insurance", 7);

    /* renamed from: l */
    @InterfaceC55851c("Rail")
    public static final EnumC57901d f230238l = new EnumC57901d("Rail", 8);

    /* renamed from: m */
    public static final /* synthetic */ EnumC57901d[] f230239m;

    /* renamed from: n */
    public static final /* synthetic */ EnumEntries f230240n;

    static {
        EnumC57901d[] enumC57901dArrM181107a = m181107a();
        f230239m = enumC57901dArrM181107a;
        f230240n = EnumEntriesKt.m123683a(enumC57901dArrM181107a);
    }

    public EnumC57901d(String str, int i14) {
    }

    /* renamed from: a */
    public static final /* synthetic */ EnumC57901d[] m181107a() {
        return new EnumC57901d[]{f230230d, f230231e, f230232f, f230233g, f230234h, f230235i, f230236j, f230237k, f230238l};
    }

    public static EnumC57901d valueOf(String str) {
        return (EnumC57901d) Enum.valueOf(EnumC57901d.class, str);
    }

    public static EnumC57901d[] values() {
        return (EnumC57901d[]) f230239m.clone();
    }
}
