package am0;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import np3.InterfaceC55851c;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: PageProductLine.kt */
@Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\f\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\f¨\u0006\r"}, m122960d2 = {"Lam0/d;", "", "<init>", "(Ljava/lang/String;I)V", "d", "e", PhoneLaunchActivity.TAG, "g", "h", "i", "j", "k", "l", "flights_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: am0.d */
/* loaded from: classes16.dex */
public final class EnumC1352d {

    /* renamed from: d */
    @InterfaceC55851c("Lodging")
    public static final EnumC1352d f6779d = new EnumC1352d("Lodging", 0);

    /* renamed from: e */
    @InterfaceC55851c("Flight")
    public static final EnumC1352d f6780e = new EnumC1352d("Flight", 1);

    /* renamed from: f */
    @InterfaceC55851c("Car")
    public static final EnumC1352d f6781f = new EnumC1352d("Car", 2);

    /* renamed from: g */
    @InterfaceC55851c("Cruise")
    public static final EnumC1352d f6782g = new EnumC1352d("Cruise", 3);

    /* renamed from: h */
    @InterfaceC55851c("Activity")
    public static final EnumC1352d f6783h = new EnumC1352d("Activity", 4);

    /* renamed from: i */
    @InterfaceC55851c("Ground Transportation")
    public static final EnumC1352d f6784i = new EnumC1352d("GroundTransportation", 5);

    /* renamed from: j */
    @InterfaceC55851c("Package")
    public static final EnumC1352d f6785j = new EnumC1352d("Package", 6);

    /* renamed from: k */
    @InterfaceC55851c("Insurance")
    public static final EnumC1352d f6786k = new EnumC1352d("Insurance", 7);

    /* renamed from: l */
    @InterfaceC55851c("Rail")
    public static final EnumC1352d f6787l = new EnumC1352d("Rail", 8);

    /* renamed from: m */
    public static final /* synthetic */ EnumC1352d[] f6788m;

    /* renamed from: n */
    public static final /* synthetic */ EnumEntries f6789n;

    static {
        EnumC1352d[] enumC1352dArrM4325a = m4325a();
        f6788m = enumC1352dArrM4325a;
        f6789n = EnumEntriesKt.m123683a(enumC1352dArrM4325a);
    }

    public EnumC1352d(String str, int i14) {
    }

    /* renamed from: a */
    public static final /* synthetic */ EnumC1352d[] m4325a() {
        return new EnumC1352d[]{f6779d, f6780e, f6781f, f6782g, f6783h, f6784i, f6785j, f6786k, f6787l};
    }

    public static EnumC1352d valueOf(String str) {
        return (EnumC1352d) Enum.valueOf(EnumC1352d.class, str);
    }

    public static EnumC1352d[] values() {
        return (EnumC1352d[]) f6788m.clone();
    }
}
