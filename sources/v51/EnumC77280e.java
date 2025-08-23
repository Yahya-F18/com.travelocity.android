package v51;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import np3.InterfaceC55851c;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: PageProductLine.kt */
@Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\f\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\f¨\u0006\r"}, m122960d2 = {"Lv51/e;", "", "<init>", "(Ljava/lang/String;I)V", "d", "e", PhoneLaunchActivity.TAG, "g", "h", "i", "j", "k", "l", "checkout_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: v51.e */
/* loaded from: classes16.dex */
public final class EnumC77280e {

    /* renamed from: d */
    @InterfaceC55851c("Lodging")
    public static final EnumC77280e f314046d = new EnumC77280e("Lodging", 0);

    /* renamed from: e */
    @InterfaceC55851c("Flight")
    public static final EnumC77280e f314047e = new EnumC77280e("Flight", 1);

    /* renamed from: f */
    @InterfaceC55851c("Car")
    public static final EnumC77280e f314048f = new EnumC77280e("Car", 2);

    /* renamed from: g */
    @InterfaceC55851c("Cruise")
    public static final EnumC77280e f314049g = new EnumC77280e("Cruise", 3);

    /* renamed from: h */
    @InterfaceC55851c("Activity")
    public static final EnumC77280e f314050h = new EnumC77280e("Activity", 4);

    /* renamed from: i */
    @InterfaceC55851c("Ground Transportation")
    public static final EnumC77280e f314051i = new EnumC77280e("GroundTransportation", 5);

    /* renamed from: j */
    @InterfaceC55851c("Package")
    public static final EnumC77280e f314052j = new EnumC77280e("Package", 6);

    /* renamed from: k */
    @InterfaceC55851c("Insurance")
    public static final EnumC77280e f314053k = new EnumC77280e("Insurance", 7);

    /* renamed from: l */
    @InterfaceC55851c("Rail")
    public static final EnumC77280e f314054l = new EnumC77280e("Rail", 8);

    /* renamed from: m */
    public static final /* synthetic */ EnumC77280e[] f314055m;

    /* renamed from: n */
    public static final /* synthetic */ EnumEntries f314056n;

    static {
        EnumC77280e[] enumC77280eArrM242560a = m242560a();
        f314055m = enumC77280eArrM242560a;
        f314056n = EnumEntriesKt.m123683a(enumC77280eArrM242560a);
    }

    public EnumC77280e(String str, int i14) {
    }

    /* renamed from: a */
    public static final /* synthetic */ EnumC77280e[] m242560a() {
        return new EnumC77280e[]{f314046d, f314047e, f314048f, f314049g, f314050h, f314051i, f314052j, f314053k, f314054l};
    }

    public static EnumC77280e valueOf(String str) {
        return (EnumC77280e) Enum.valueOf(EnumC77280e.class, str);
    }

    public static EnumC77280e[] values() {
        return (EnumC77280e[]) f314055m.clone();
    }
}
