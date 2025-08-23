package fm0;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import np3.InterfaceC55851c;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: PageProductLine.kt */
@Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\f\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\f¨\u0006\r"}, m122960d2 = {"Lfm0/c;", "", "<init>", "(Ljava/lang/String;I)V", "d", "e", PhoneLaunchActivity.TAG, "g", "h", "i", "j", "k", "l", "flights_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: fm0.c */
/* loaded from: classes16.dex */
public final class EnumC27545c {

    /* renamed from: d */
    @InterfaceC55851c("Lodging")
    public static final EnumC27545c f101354d = new EnumC27545c("Lodging", 0);

    /* renamed from: e */
    @InterfaceC55851c("Flight")
    public static final EnumC27545c f101355e = new EnumC27545c("Flight", 1);

    /* renamed from: f */
    @InterfaceC55851c("Car")
    public static final EnumC27545c f101356f = new EnumC27545c("Car", 2);

    /* renamed from: g */
    @InterfaceC55851c("Cruise")
    public static final EnumC27545c f101357g = new EnumC27545c("Cruise", 3);

    /* renamed from: h */
    @InterfaceC55851c("Activity")
    public static final EnumC27545c f101358h = new EnumC27545c("Activity", 4);

    /* renamed from: i */
    @InterfaceC55851c("Ground Transportation")
    public static final EnumC27545c f101359i = new EnumC27545c("GroundTransportation", 5);

    /* renamed from: j */
    @InterfaceC55851c("Package")
    public static final EnumC27545c f101360j = new EnumC27545c("Package", 6);

    /* renamed from: k */
    @InterfaceC55851c("Insurance")
    public static final EnumC27545c f101361k = new EnumC27545c("Insurance", 7);

    /* renamed from: l */
    @InterfaceC55851c("Rail")
    public static final EnumC27545c f101362l = new EnumC27545c("Rail", 8);

    /* renamed from: m */
    public static final /* synthetic */ EnumC27545c[] f101363m;

    /* renamed from: n */
    public static final /* synthetic */ EnumEntries f101364n;

    static {
        EnumC27545c[] enumC27545cArrM81884a = m81884a();
        f101363m = enumC27545cArrM81884a;
        f101364n = EnumEntriesKt.m123683a(enumC27545cArrM81884a);
    }

    public EnumC27545c(String str, int i14) {
    }

    /* renamed from: a */
    public static final /* synthetic */ EnumC27545c[] m81884a() {
        return new EnumC27545c[]{f101354d, f101355e, f101356f, f101357g, f101358h, f101359i, f101360j, f101361k, f101362l};
    }

    public static EnumC27545c valueOf(String str) {
        return (EnumC27545c) Enum.valueOf(EnumC27545c.class, str);
    }

    public static EnumC27545c[] values() {
        return (EnumC27545c[]) f101363m.clone();
    }
}
