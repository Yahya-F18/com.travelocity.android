package bm0;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import np3.InterfaceC55851c;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: PageProductLine.kt */
@Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\f\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\f¨\u0006\r"}, m122960d2 = {"Lbm0/d;", "", "<init>", "(Ljava/lang/String;I)V", "d", "e", PhoneLaunchActivity.TAG, "g", "h", "i", "j", "k", "l", "flights_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: bm0.d */
/* loaded from: classes16.dex */
public final class EnumC6735d {

    /* renamed from: d */
    @InterfaceC55851c("Lodging")
    public static final EnumC6735d f35252d = new EnumC6735d("Lodging", 0);

    /* renamed from: e */
    @InterfaceC55851c("Flight")
    public static final EnumC6735d f35253e = new EnumC6735d("Flight", 1);

    /* renamed from: f */
    @InterfaceC55851c("Car")
    public static final EnumC6735d f35254f = new EnumC6735d("Car", 2);

    /* renamed from: g */
    @InterfaceC55851c("Cruise")
    public static final EnumC6735d f35255g = new EnumC6735d("Cruise", 3);

    /* renamed from: h */
    @InterfaceC55851c("Activity")
    public static final EnumC6735d f35256h = new EnumC6735d("Activity", 4);

    /* renamed from: i */
    @InterfaceC55851c("Ground Transportation")
    public static final EnumC6735d f35257i = new EnumC6735d("GroundTransportation", 5);

    /* renamed from: j */
    @InterfaceC55851c("Package")
    public static final EnumC6735d f35258j = new EnumC6735d("Package", 6);

    /* renamed from: k */
    @InterfaceC55851c("Insurance")
    public static final EnumC6735d f35259k = new EnumC6735d("Insurance", 7);

    /* renamed from: l */
    @InterfaceC55851c("Rail")
    public static final EnumC6735d f35260l = new EnumC6735d("Rail", 8);

    /* renamed from: m */
    public static final /* synthetic */ EnumC6735d[] f35261m;

    /* renamed from: n */
    public static final /* synthetic */ EnumEntries f35262n;

    static {
        EnumC6735d[] enumC6735dArrM29128a = m29128a();
        f35261m = enumC6735dArrM29128a;
        f35262n = EnumEntriesKt.m123683a(enumC6735dArrM29128a);
    }

    public EnumC6735d(String str, int i14) {
    }

    /* renamed from: a */
    public static final /* synthetic */ EnumC6735d[] m29128a() {
        return new EnumC6735d[]{f35252d, f35253e, f35254f, f35255g, f35256h, f35257i, f35258j, f35259k, f35260l};
    }

    public static EnumC6735d valueOf(String str) {
        return (EnumC6735d) Enum.valueOf(EnumC6735d.class, str);
    }

    public static EnumC6735d[] values() {
        return (EnumC6735d[]) f35261m.clone();
    }
}
