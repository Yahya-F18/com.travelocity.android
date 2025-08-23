package ac1;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import np3.InterfaceC55851c;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: PageProductLine.kt */
@Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\f\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\f¨\u0006\r"}, m122960d2 = {"Lac1/d;", "", "<init>", "(Ljava/lang/String;I)V", "d", "e", PhoneLaunchActivity.TAG, "g", "h", "i", "j", "k", "l", "common_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: ac1.d */
/* loaded from: classes16.dex */
public final class EnumC0643d {

    /* renamed from: d */
    @InterfaceC55851c("Lodging")
    public static final EnumC0643d f3140d = new EnumC0643d("Lodging", 0);

    /* renamed from: e */
    @InterfaceC55851c("Flight")
    public static final EnumC0643d f3141e = new EnumC0643d("Flight", 1);

    /* renamed from: f */
    @InterfaceC55851c("Car")
    public static final EnumC0643d f3142f = new EnumC0643d("Car", 2);

    /* renamed from: g */
    @InterfaceC55851c("Cruise")
    public static final EnumC0643d f3143g = new EnumC0643d("Cruise", 3);

    /* renamed from: h */
    @InterfaceC55851c("Activity")
    public static final EnumC0643d f3144h = new EnumC0643d("Activity", 4);

    /* renamed from: i */
    @InterfaceC55851c("Ground Transportation")
    public static final EnumC0643d f3145i = new EnumC0643d("GroundTransportation", 5);

    /* renamed from: j */
    @InterfaceC55851c("Package")
    public static final EnumC0643d f3146j = new EnumC0643d("Package", 6);

    /* renamed from: k */
    @InterfaceC55851c("Insurance")
    public static final EnumC0643d f3147k = new EnumC0643d("Insurance", 7);

    /* renamed from: l */
    @InterfaceC55851c("Rail")
    public static final EnumC0643d f3148l = new EnumC0643d("Rail", 8);

    /* renamed from: m */
    public static final /* synthetic */ EnumC0643d[] f3149m;

    /* renamed from: n */
    public static final /* synthetic */ EnumEntries f3150n;

    static {
        EnumC0643d[] enumC0643dArrM2043a = m2043a();
        f3149m = enumC0643dArrM2043a;
        f3150n = EnumEntriesKt.m123683a(enumC0643dArrM2043a);
    }

    public EnumC0643d(String str, int i14) {
    }

    /* renamed from: a */
    public static final /* synthetic */ EnumC0643d[] m2043a() {
        return new EnumC0643d[]{f3140d, f3141e, f3142f, f3143g, f3144h, f3145i, f3146j, f3147k, f3148l};
    }

    public static EnumC0643d valueOf(String str) {
        return (EnumC0643d) Enum.valueOf(EnumC0643d.class, str);
    }

    public static EnumC0643d[] values() {
        return (EnumC0643d[]) f3149m.clone();
    }
}
