package v91;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import np3.InterfaceC55851c;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: PageProductLine.kt */
@Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\f\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\f¨\u0006\r"}, m122960d2 = {"Lv91/d;", "", "<init>", "(Ljava/lang/String;I)V", "d", "e", PhoneLaunchActivity.TAG, "g", "h", "i", "j", "k", "l", "analytics_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: v91.d */
/* loaded from: classes16.dex */
public final class EnumC77490d {

    /* renamed from: d */
    @InterfaceC55851c("Lodging")
    public static final EnumC77490d f315183d = new EnumC77490d("Lodging", 0);

    /* renamed from: e */
    @InterfaceC55851c("Flight")
    public static final EnumC77490d f315184e = new EnumC77490d("Flight", 1);

    /* renamed from: f */
    @InterfaceC55851c("Car")
    public static final EnumC77490d f315185f = new EnumC77490d("Car", 2);

    /* renamed from: g */
    @InterfaceC55851c("Cruise")
    public static final EnumC77490d f315186g = new EnumC77490d("Cruise", 3);

    /* renamed from: h */
    @InterfaceC55851c("Activity")
    public static final EnumC77490d f315187h = new EnumC77490d("Activity", 4);

    /* renamed from: i */
    @InterfaceC55851c("Ground Transportation")
    public static final EnumC77490d f315188i = new EnumC77490d("GroundTransportation", 5);

    /* renamed from: j */
    @InterfaceC55851c("Package")
    public static final EnumC77490d f315189j = new EnumC77490d("Package", 6);

    /* renamed from: k */
    @InterfaceC55851c("Insurance")
    public static final EnumC77490d f315190k = new EnumC77490d("Insurance", 7);

    /* renamed from: l */
    @InterfaceC55851c("Rail")
    public static final EnumC77490d f315191l = new EnumC77490d("Rail", 8);

    /* renamed from: m */
    public static final /* synthetic */ EnumC77490d[] f315192m;

    /* renamed from: n */
    public static final /* synthetic */ EnumEntries f315193n;

    static {
        EnumC77490d[] enumC77490dArrM243041a = m243041a();
        f315192m = enumC77490dArrM243041a;
        f315193n = EnumEntriesKt.m123683a(enumC77490dArrM243041a);
    }

    public EnumC77490d(String str, int i14) {
    }

    /* renamed from: a */
    public static final /* synthetic */ EnumC77490d[] m243041a() {
        return new EnumC77490d[]{f315183d, f315184e, f315185f, f315186g, f315187h, f315188i, f315189j, f315190k, f315191l};
    }

    public static EnumC77490d valueOf(String str) {
        return (EnumC77490d) Enum.valueOf(EnumC77490d.class, str);
    }

    public static EnumC77490d[] values() {
        return (EnumC77490d[]) f315192m.clone();
    }
}
