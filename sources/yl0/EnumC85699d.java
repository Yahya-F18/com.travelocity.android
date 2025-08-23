package yl0;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import np3.InterfaceC55851c;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: PageProductLine.kt */
@Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\f\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\f¨\u0006\r"}, m122960d2 = {"Lyl0/d;", "", "<init>", "(Ljava/lang/String;I)V", "d", "e", PhoneLaunchActivity.TAG, "g", "h", "i", "j", "k", "l", "flights_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: yl0.d */
/* loaded from: classes16.dex */
public final class EnumC85699d {

    /* renamed from: d */
    @InterfaceC55851c("Lodging")
    public static final EnumC85699d f353532d = new EnumC85699d("Lodging", 0);

    /* renamed from: e */
    @InterfaceC55851c("Flight")
    public static final EnumC85699d f353533e = new EnumC85699d("Flight", 1);

    /* renamed from: f */
    @InterfaceC55851c("Car")
    public static final EnumC85699d f353534f = new EnumC85699d("Car", 2);

    /* renamed from: g */
    @InterfaceC55851c("Cruise")
    public static final EnumC85699d f353535g = new EnumC85699d("Cruise", 3);

    /* renamed from: h */
    @InterfaceC55851c("Activity")
    public static final EnumC85699d f353536h = new EnumC85699d("Activity", 4);

    /* renamed from: i */
    @InterfaceC55851c("Ground Transportation")
    public static final EnumC85699d f353537i = new EnumC85699d("GroundTransportation", 5);

    /* renamed from: j */
    @InterfaceC55851c("Package")
    public static final EnumC85699d f353538j = new EnumC85699d("Package", 6);

    /* renamed from: k */
    @InterfaceC55851c("Insurance")
    public static final EnumC85699d f353539k = new EnumC85699d("Insurance", 7);

    /* renamed from: l */
    @InterfaceC55851c("Rail")
    public static final EnumC85699d f353540l = new EnumC85699d("Rail", 8);

    /* renamed from: m */
    public static final /* synthetic */ EnumC85699d[] f353541m;

    /* renamed from: n */
    public static final /* synthetic */ EnumEntries f353542n;

    static {
        EnumC85699d[] enumC85699dArrM269154a = m269154a();
        f353541m = enumC85699dArrM269154a;
        f353542n = EnumEntriesKt.m123683a(enumC85699dArrM269154a);
    }

    public EnumC85699d(String str, int i14) {
    }

    /* renamed from: a */
    public static final /* synthetic */ EnumC85699d[] m269154a() {
        return new EnumC85699d[]{f353532d, f353533e, f353534f, f353535g, f353536h, f353537i, f353538j, f353539k, f353540l};
    }

    public static EnumC85699d valueOf(String str) {
        return (EnumC85699d) Enum.valueOf(EnumC85699d.class, str);
    }

    public static EnumC85699d[] values() {
        return (EnumC85699d[]) f353541m.clone();
    }
}
