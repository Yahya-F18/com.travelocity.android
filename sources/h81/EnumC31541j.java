package h81;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import np3.InterfaceC55851c;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: ProductLine.kt */
@Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\f\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\f¨\u0006\r"}, m122960d2 = {"Lh81/j;", "", "<init>", "(Ljava/lang/String;I)V", "d", "e", PhoneLaunchActivity.TAG, "g", "h", "i", "j", "k", "l", "discovery_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: h81.j */
/* loaded from: classes16.dex */
public final class EnumC31541j {

    /* renamed from: d */
    @InterfaceC55851c("Lodging")
    public static final EnumC31541j f118458d = new EnumC31541j("Lodging", 0);

    /* renamed from: e */
    @InterfaceC55851c("Flight")
    public static final EnumC31541j f118459e = new EnumC31541j("Flight", 1);

    /* renamed from: f */
    @InterfaceC55851c("Car")
    public static final EnumC31541j f118460f = new EnumC31541j("Car", 2);

    /* renamed from: g */
    @InterfaceC55851c("Cruise")
    public static final EnumC31541j f118461g = new EnumC31541j("Cruise", 3);

    /* renamed from: h */
    @InterfaceC55851c("Activity")
    public static final EnumC31541j f118462h = new EnumC31541j("Activity", 4);

    /* renamed from: i */
    @InterfaceC55851c("Ground Transportation")
    public static final EnumC31541j f118463i = new EnumC31541j("GroundTransportation", 5);

    /* renamed from: j */
    @InterfaceC55851c("Package")
    public static final EnumC31541j f118464j = new EnumC31541j("Package", 6);

    /* renamed from: k */
    @InterfaceC55851c("Insurance")
    public static final EnumC31541j f118465k = new EnumC31541j("Insurance", 7);

    /* renamed from: l */
    @InterfaceC55851c("Rail")
    public static final EnumC31541j f118466l = new EnumC31541j("Rail", 8);

    /* renamed from: m */
    public static final /* synthetic */ EnumC31541j[] f118467m;

    /* renamed from: n */
    public static final /* synthetic */ EnumEntries f118468n;

    static {
        EnumC31541j[] enumC31541jArrM93730a = m93730a();
        f118467m = enumC31541jArrM93730a;
        f118468n = EnumEntriesKt.m123683a(enumC31541jArrM93730a);
    }

    public EnumC31541j(String str, int i14) {
    }

    /* renamed from: a */
    public static final /* synthetic */ EnumC31541j[] m93730a() {
        return new EnumC31541j[]{f118458d, f118459e, f118460f, f118461g, f118462h, f118463i, f118464j, f118465k, f118466l};
    }

    public static EnumC31541j valueOf(String str) {
        return (EnumC31541j) Enum.valueOf(EnumC31541j.class, str);
    }

    public static EnumC31541j[] values() {
        return (EnumC31541j[]) f118467m.clone();
    }
}
