package l11;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import np3.InterfaceC55851c;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: PageProductLine.kt */
@Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\f\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\f¨\u0006\r"}, m122960d2 = {"Ll11/e;", "", "<init>", "(Ljava/lang/String;I)V", "d", "e", PhoneLaunchActivity.TAG, "g", "h", "i", "j", "k", "l", "checkout_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: l11.e */
/* loaded from: classes16.dex */
public final class EnumC42729e {

    /* renamed from: d */
    @InterfaceC55851c("Lodging")
    public static final EnumC42729e f170313d = new EnumC42729e("Lodging", 0);

    /* renamed from: e */
    @InterfaceC55851c("Flight")
    public static final EnumC42729e f170314e = new EnumC42729e("Flight", 1);

    /* renamed from: f */
    @InterfaceC55851c("Car")
    public static final EnumC42729e f170315f = new EnumC42729e("Car", 2);

    /* renamed from: g */
    @InterfaceC55851c("Cruise")
    public static final EnumC42729e f170316g = new EnumC42729e("Cruise", 3);

    /* renamed from: h */
    @InterfaceC55851c("Activity")
    public static final EnumC42729e f170317h = new EnumC42729e("Activity", 4);

    /* renamed from: i */
    @InterfaceC55851c("Ground Transportation")
    public static final EnumC42729e f170318i = new EnumC42729e("GroundTransportation", 5);

    /* renamed from: j */
    @InterfaceC55851c("Package")
    public static final EnumC42729e f170319j = new EnumC42729e("Package", 6);

    /* renamed from: k */
    @InterfaceC55851c("Insurance")
    public static final EnumC42729e f170320k = new EnumC42729e("Insurance", 7);

    /* renamed from: l */
    @InterfaceC55851c("Rail")
    public static final EnumC42729e f170321l = new EnumC42729e("Rail", 8);

    /* renamed from: m */
    public static final /* synthetic */ EnumC42729e[] f170322m;

    /* renamed from: n */
    public static final /* synthetic */ EnumEntries f170323n;

    static {
        EnumC42729e[] enumC42729eArrM134641a = m134641a();
        f170322m = enumC42729eArrM134641a;
        f170323n = EnumEntriesKt.m123683a(enumC42729eArrM134641a);
    }

    public EnumC42729e(String str, int i14) {
    }

    /* renamed from: a */
    public static final /* synthetic */ EnumC42729e[] m134641a() {
        return new EnumC42729e[]{f170313d, f170314e, f170315f, f170316g, f170317h, f170318i, f170319j, f170320k, f170321l};
    }

    public static EnumC42729e valueOf(String str) {
        return (EnumC42729e) Enum.valueOf(EnumC42729e.class, str);
    }

    public static EnumC42729e[] values() {
        return (EnumC42729e[]) f170322m.clone();
    }
}
