package o61;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import np3.InterfaceC55851c;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: PageProductLine.kt */
@Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\f\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\f¨\u0006\r"}, m122960d2 = {"Lo61/d;", "", "<init>", "(Ljava/lang/String;I)V", "d", "e", PhoneLaunchActivity.TAG, "g", "h", "i", "j", "k", "l", "checkout_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: o61.d */
/* loaded from: classes16.dex */
public final class EnumC57027d {

    /* renamed from: d */
    @InterfaceC55851c("Lodging")
    public static final EnumC57027d f226017d = new EnumC57027d("Lodging", 0);

    /* renamed from: e */
    @InterfaceC55851c("Flight")
    public static final EnumC57027d f226018e = new EnumC57027d("Flight", 1);

    /* renamed from: f */
    @InterfaceC55851c("Car")
    public static final EnumC57027d f226019f = new EnumC57027d("Car", 2);

    /* renamed from: g */
    @InterfaceC55851c("Cruise")
    public static final EnumC57027d f226020g = new EnumC57027d("Cruise", 3);

    /* renamed from: h */
    @InterfaceC55851c("Activity")
    public static final EnumC57027d f226021h = new EnumC57027d("Activity", 4);

    /* renamed from: i */
    @InterfaceC55851c("Ground Transportation")
    public static final EnumC57027d f226022i = new EnumC57027d("GroundTransportation", 5);

    /* renamed from: j */
    @InterfaceC55851c("Package")
    public static final EnumC57027d f226023j = new EnumC57027d("Package", 6);

    /* renamed from: k */
    @InterfaceC55851c("Insurance")
    public static final EnumC57027d f226024k = new EnumC57027d("Insurance", 7);

    /* renamed from: l */
    @InterfaceC55851c("Rail")
    public static final EnumC57027d f226025l = new EnumC57027d("Rail", 8);

    /* renamed from: m */
    public static final /* synthetic */ EnumC57027d[] f226026m;

    /* renamed from: n */
    public static final /* synthetic */ EnumEntries f226027n;

    static {
        EnumC57027d[] enumC57027dArrM177840a = m177840a();
        f226026m = enumC57027dArrM177840a;
        f226027n = EnumEntriesKt.m123683a(enumC57027dArrM177840a);
    }

    public EnumC57027d(String str, int i14) {
    }

    /* renamed from: a */
    public static final /* synthetic */ EnumC57027d[] m177840a() {
        return new EnumC57027d[]{f226017d, f226018e, f226019f, f226020g, f226021h, f226022i, f226023j, f226024k, f226025l};
    }

    public static EnumC57027d valueOf(String str) {
        return (EnumC57027d) Enum.valueOf(EnumC57027d.class, str);
    }

    public static EnumC57027d[] values() {
        return (EnumC57027d[]) f226026m.clone();
    }
}
