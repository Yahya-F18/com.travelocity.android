package ul0;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import np3.InterfaceC55851c;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: PageProductLine.kt */
@Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\f\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\f¨\u0006\r"}, m122960d2 = {"Lul0/d;", "", "<init>", "(Ljava/lang/String;I)V", "d", "e", PhoneLaunchActivity.TAG, "g", "h", "i", "j", "k", "l", "flights_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: ul0.d */
/* loaded from: classes16.dex */
public final class EnumC75937d {

    /* renamed from: d */
    @InterfaceC55851c("Lodging")
    public static final EnumC75937d f307704d = new EnumC75937d("Lodging", 0);

    /* renamed from: e */
    @InterfaceC55851c("Flight")
    public static final EnumC75937d f307705e = new EnumC75937d("Flight", 1);

    /* renamed from: f */
    @InterfaceC55851c("Car")
    public static final EnumC75937d f307706f = new EnumC75937d("Car", 2);

    /* renamed from: g */
    @InterfaceC55851c("Cruise")
    public static final EnumC75937d f307707g = new EnumC75937d("Cruise", 3);

    /* renamed from: h */
    @InterfaceC55851c("Activity")
    public static final EnumC75937d f307708h = new EnumC75937d("Activity", 4);

    /* renamed from: i */
    @InterfaceC55851c("Ground Transportation")
    public static final EnumC75937d f307709i = new EnumC75937d("GroundTransportation", 5);

    /* renamed from: j */
    @InterfaceC55851c("Package")
    public static final EnumC75937d f307710j = new EnumC75937d("Package", 6);

    /* renamed from: k */
    @InterfaceC55851c("Insurance")
    public static final EnumC75937d f307711k = new EnumC75937d("Insurance", 7);

    /* renamed from: l */
    @InterfaceC55851c("Rail")
    public static final EnumC75937d f307712l = new EnumC75937d("Rail", 8);

    /* renamed from: m */
    public static final /* synthetic */ EnumC75937d[] f307713m;

    /* renamed from: n */
    public static final /* synthetic */ EnumEntries f307714n;

    static {
        EnumC75937d[] enumC75937dArrM237924a = m237924a();
        f307713m = enumC75937dArrM237924a;
        f307714n = EnumEntriesKt.m123683a(enumC75937dArrM237924a);
    }

    public EnumC75937d(String str, int i14) {
    }

    /* renamed from: a */
    public static final /* synthetic */ EnumC75937d[] m237924a() {
        return new EnumC75937d[]{f307704d, f307705e, f307706f, f307707g, f307708h, f307709i, f307710j, f307711k, f307712l};
    }

    public static EnumC75937d valueOf(String str) {
        return (EnumC75937d) Enum.valueOf(EnumC75937d.class, str);
    }

    public static EnumC75937d[] values() {
        return (EnumC75937d[]) f307713m.clone();
    }
}
