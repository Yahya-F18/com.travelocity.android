package hb1;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import np3.InterfaceC55851c;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: PageProductLine.kt */
@Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\f\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\f¨\u0006\r"}, m122960d2 = {"Lhb1/d;", "", "<init>", "(Ljava/lang/String;I)V", "d", "e", PhoneLaunchActivity.TAG, "g", "h", "i", "j", "k", "l", "checkout_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: hb1.d */
/* loaded from: classes16.dex */
public final class EnumC31684d {

    /* renamed from: d */
    @InterfaceC55851c("Lodging")
    public static final EnumC31684d f119132d = new EnumC31684d("Lodging", 0);

    /* renamed from: e */
    @InterfaceC55851c("Flight")
    public static final EnumC31684d f119133e = new EnumC31684d("Flight", 1);

    /* renamed from: f */
    @InterfaceC55851c("Car")
    public static final EnumC31684d f119134f = new EnumC31684d("Car", 2);

    /* renamed from: g */
    @InterfaceC55851c("Cruise")
    public static final EnumC31684d f119135g = new EnumC31684d("Cruise", 3);

    /* renamed from: h */
    @InterfaceC55851c("Activity")
    public static final EnumC31684d f119136h = new EnumC31684d("Activity", 4);

    /* renamed from: i */
    @InterfaceC55851c("Ground Transportation")
    public static final EnumC31684d f119137i = new EnumC31684d("GroundTransportation", 5);

    /* renamed from: j */
    @InterfaceC55851c("Package")
    public static final EnumC31684d f119138j = new EnumC31684d("Package", 6);

    /* renamed from: k */
    @InterfaceC55851c("Insurance")
    public static final EnumC31684d f119139k = new EnumC31684d("Insurance", 7);

    /* renamed from: l */
    @InterfaceC55851c("Rail")
    public static final EnumC31684d f119140l = new EnumC31684d("Rail", 8);

    /* renamed from: m */
    public static final /* synthetic */ EnumC31684d[] f119141m;

    /* renamed from: n */
    public static final /* synthetic */ EnumEntries f119142n;

    static {
        EnumC31684d[] enumC31684dArrM94090a = m94090a();
        f119141m = enumC31684dArrM94090a;
        f119142n = EnumEntriesKt.m123683a(enumC31684dArrM94090a);
    }

    public EnumC31684d(String str, int i14) {
    }

    /* renamed from: a */
    public static final /* synthetic */ EnumC31684d[] m94090a() {
        return new EnumC31684d[]{f119132d, f119133e, f119134f, f119135g, f119136h, f119137i, f119138j, f119139k, f119140l};
    }

    public static EnumC31684d valueOf(String str) {
        return (EnumC31684d) Enum.valueOf(EnumC31684d.class, str);
    }

    public static EnumC31684d[] values() {
        return (EnumC31684d[]) f119141m.clone();
    }
}
