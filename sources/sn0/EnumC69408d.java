package sn0;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import np3.InterfaceC55851c;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: PageProductLine.kt */
@Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\f\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\f¨\u0006\r"}, m122960d2 = {"Lsn0/d;", "", "<init>", "(Ljava/lang/String;I)V", "d", "e", PhoneLaunchActivity.TAG, "g", "h", "i", "j", "k", "l", "trips_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: sn0.d */
/* loaded from: classes16.dex */
public final class EnumC69408d {

    /* renamed from: d */
    @InterfaceC55851c("Lodging")
    public static final EnumC69408d f278168d = new EnumC69408d("Lodging", 0);

    /* renamed from: e */
    @InterfaceC55851c("Flight")
    public static final EnumC69408d f278169e = new EnumC69408d("Flight", 1);

    /* renamed from: f */
    @InterfaceC55851c("Car")
    public static final EnumC69408d f278170f = new EnumC69408d("Car", 2);

    /* renamed from: g */
    @InterfaceC55851c("Cruise")
    public static final EnumC69408d f278171g = new EnumC69408d("Cruise", 3);

    /* renamed from: h */
    @InterfaceC55851c("Activity")
    public static final EnumC69408d f278172h = new EnumC69408d("Activity", 4);

    /* renamed from: i */
    @InterfaceC55851c("Ground Transportation")
    public static final EnumC69408d f278173i = new EnumC69408d("GroundTransportation", 5);

    /* renamed from: j */
    @InterfaceC55851c("Package")
    public static final EnumC69408d f278174j = new EnumC69408d("Package", 6);

    /* renamed from: k */
    @InterfaceC55851c("Insurance")
    public static final EnumC69408d f278175k = new EnumC69408d("Insurance", 7);

    /* renamed from: l */
    @InterfaceC55851c("Rail")
    public static final EnumC69408d f278176l = new EnumC69408d("Rail", 8);

    /* renamed from: m */
    public static final /* synthetic */ EnumC69408d[] f278177m;

    /* renamed from: n */
    public static final /* synthetic */ EnumEntries f278178n;

    static {
        EnumC69408d[] enumC69408dArrM216774a = m216774a();
        f278177m = enumC69408dArrM216774a;
        f278178n = EnumEntriesKt.m123683a(enumC69408dArrM216774a);
    }

    public EnumC69408d(String str, int i14) {
    }

    /* renamed from: a */
    public static final /* synthetic */ EnumC69408d[] m216774a() {
        return new EnumC69408d[]{f278168d, f278169e, f278170f, f278171g, f278172h, f278173i, f278174j, f278175k, f278176l};
    }

    public static EnumC69408d valueOf(String str) {
        return (EnumC69408d) Enum.valueOf(EnumC69408d.class, str);
    }

    public static EnumC69408d[] values() {
        return (EnumC69408d[]) f278177m.clone();
    }
}
