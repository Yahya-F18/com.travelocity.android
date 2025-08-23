package mz0;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import np3.InterfaceC55851c;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: PageProductLine.kt */
@Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\f\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\f¨\u0006\r"}, m122960d2 = {"Lmz0/d;", "", "<init>", "(Ljava/lang/String;I)V", "d", "e", PhoneLaunchActivity.TAG, "g", "h", "i", "j", "k", "l", "lodging_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: mz0.d */
/* loaded from: classes16.dex */
public final class EnumC53396d {

    /* renamed from: d */
    @InterfaceC55851c("Lodging")
    public static final EnumC53396d f214073d = new EnumC53396d("Lodging", 0);

    /* renamed from: e */
    @InterfaceC55851c("Flight")
    public static final EnumC53396d f214074e = new EnumC53396d("Flight", 1);

    /* renamed from: f */
    @InterfaceC55851c("Car")
    public static final EnumC53396d f214075f = new EnumC53396d("Car", 2);

    /* renamed from: g */
    @InterfaceC55851c("Cruise")
    public static final EnumC53396d f214076g = new EnumC53396d("Cruise", 3);

    /* renamed from: h */
    @InterfaceC55851c("Activity")
    public static final EnumC53396d f214077h = new EnumC53396d("Activity", 4);

    /* renamed from: i */
    @InterfaceC55851c("Ground Transportation")
    public static final EnumC53396d f214078i = new EnumC53396d("GroundTransportation", 5);

    /* renamed from: j */
    @InterfaceC55851c("Package")
    public static final EnumC53396d f214079j = new EnumC53396d("Package", 6);

    /* renamed from: k */
    @InterfaceC55851c("Insurance")
    public static final EnumC53396d f214080k = new EnumC53396d("Insurance", 7);

    /* renamed from: l */
    @InterfaceC55851c("Rail")
    public static final EnumC53396d f214081l = new EnumC53396d("Rail", 8);

    /* renamed from: m */
    public static final /* synthetic */ EnumC53396d[] f214082m;

    /* renamed from: n */
    public static final /* synthetic */ EnumEntries f214083n;

    static {
        EnumC53396d[] enumC53396dArrM167320a = m167320a();
        f214082m = enumC53396dArrM167320a;
        f214083n = EnumEntriesKt.m123683a(enumC53396dArrM167320a);
    }

    public EnumC53396d(String str, int i14) {
    }

    /* renamed from: a */
    public static final /* synthetic */ EnumC53396d[] m167320a() {
        return new EnumC53396d[]{f214073d, f214074e, f214075f, f214076g, f214077h, f214078i, f214079j, f214080k, f214081l};
    }

    public static EnumC53396d valueOf(String str) {
        return (EnumC53396d) Enum.valueOf(EnumC53396d.class, str);
    }

    public static EnumC53396d[] values() {
        return (EnumC53396d[]) f214082m.clone();
    }
}
