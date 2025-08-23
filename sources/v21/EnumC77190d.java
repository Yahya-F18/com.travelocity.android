package v21;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import np3.InterfaceC55851c;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: PageProductLine.kt */
@Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\f\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\f¨\u0006\r"}, m122960d2 = {"Lv21/d;", "", "<init>", "(Ljava/lang/String;I)V", "d", "e", PhoneLaunchActivity.TAG, "g", "h", "i", "j", "k", "l", "insurtech_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: v21.d */
/* loaded from: classes16.dex */
public final class EnumC77190d {

    /* renamed from: d */
    @InterfaceC55851c("Lodging")
    public static final EnumC77190d f313659d = new EnumC77190d("Lodging", 0);

    /* renamed from: e */
    @InterfaceC55851c("Flight")
    public static final EnumC77190d f313660e = new EnumC77190d("Flight", 1);

    /* renamed from: f */
    @InterfaceC55851c("Car")
    public static final EnumC77190d f313661f = new EnumC77190d("Car", 2);

    /* renamed from: g */
    @InterfaceC55851c("Cruise")
    public static final EnumC77190d f313662g = new EnumC77190d("Cruise", 3);

    /* renamed from: h */
    @InterfaceC55851c("Activity")
    public static final EnumC77190d f313663h = new EnumC77190d("Activity", 4);

    /* renamed from: i */
    @InterfaceC55851c("Ground Transportation")
    public static final EnumC77190d f313664i = new EnumC77190d("GroundTransportation", 5);

    /* renamed from: j */
    @InterfaceC55851c("Package")
    public static final EnumC77190d f313665j = new EnumC77190d("Package", 6);

    /* renamed from: k */
    @InterfaceC55851c("Insurance")
    public static final EnumC77190d f313666k = new EnumC77190d("Insurance", 7);

    /* renamed from: l */
    @InterfaceC55851c("Rail")
    public static final EnumC77190d f313667l = new EnumC77190d("Rail", 8);

    /* renamed from: m */
    public static final /* synthetic */ EnumC77190d[] f313668m;

    /* renamed from: n */
    public static final /* synthetic */ EnumEntries f313669n;

    static {
        EnumC77190d[] enumC77190dArrM242351a = m242351a();
        f313668m = enumC77190dArrM242351a;
        f313669n = EnumEntriesKt.m123683a(enumC77190dArrM242351a);
    }

    public EnumC77190d(String str, int i14) {
    }

    /* renamed from: a */
    public static final /* synthetic */ EnumC77190d[] m242351a() {
        return new EnumC77190d[]{f313659d, f313660e, f313661f, f313662g, f313663h, f313664i, f313665j, f313666k, f313667l};
    }

    public static EnumC77190d valueOf(String str) {
        return (EnumC77190d) Enum.valueOf(EnumC77190d.class, str);
    }

    public static EnumC77190d[] values() {
        return (EnumC77190d[]) f313668m.clone();
    }
}
