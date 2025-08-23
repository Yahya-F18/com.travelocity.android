package k11;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import np3.InterfaceC55851c;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: PageProductLine.kt */
@Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\f\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\f¨\u0006\r"}, m122960d2 = {"Lk11/e;", "", "<init>", "(Ljava/lang/String;I)V", "d", "e", PhoneLaunchActivity.TAG, "g", "h", "i", "j", "k", "l", "checkout_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: k11.e */
/* loaded from: classes16.dex */
public final class EnumC38608e {

    /* renamed from: d */
    @InterfaceC55851c("Lodging")
    public static final EnumC38608e f149311d = new EnumC38608e("Lodging", 0);

    /* renamed from: e */
    @InterfaceC55851c("Flight")
    public static final EnumC38608e f149312e = new EnumC38608e("Flight", 1);

    /* renamed from: f */
    @InterfaceC55851c("Car")
    public static final EnumC38608e f149313f = new EnumC38608e("Car", 2);

    /* renamed from: g */
    @InterfaceC55851c("Cruise")
    public static final EnumC38608e f149314g = new EnumC38608e("Cruise", 3);

    /* renamed from: h */
    @InterfaceC55851c("Activity")
    public static final EnumC38608e f149315h = new EnumC38608e("Activity", 4);

    /* renamed from: i */
    @InterfaceC55851c("Ground Transportation")
    public static final EnumC38608e f149316i = new EnumC38608e("GroundTransportation", 5);

    /* renamed from: j */
    @InterfaceC55851c("Package")
    public static final EnumC38608e f149317j = new EnumC38608e("Package", 6);

    /* renamed from: k */
    @InterfaceC55851c("Insurance")
    public static final EnumC38608e f149318k = new EnumC38608e("Insurance", 7);

    /* renamed from: l */
    @InterfaceC55851c("Rail")
    public static final EnumC38608e f149319l = new EnumC38608e("Rail", 8);

    /* renamed from: m */
    public static final /* synthetic */ EnumC38608e[] f149320m;

    /* renamed from: n */
    public static final /* synthetic */ EnumEntries f149321n;

    static {
        EnumC38608e[] enumC38608eArrM115470a = m115470a();
        f149320m = enumC38608eArrM115470a;
        f149321n = EnumEntriesKt.m123683a(enumC38608eArrM115470a);
    }

    public EnumC38608e(String str, int i14) {
    }

    /* renamed from: a */
    public static final /* synthetic */ EnumC38608e[] m115470a() {
        return new EnumC38608e[]{f149311d, f149312e, f149313f, f149314g, f149315h, f149316i, f149317j, f149318k, f149319l};
    }

    public static EnumC38608e valueOf(String str) {
        return (EnumC38608e) Enum.valueOf(EnumC38608e.class, str);
    }

    public static EnumC38608e[] values() {
        return (EnumC38608e[]) f149320m.clone();
    }
}
