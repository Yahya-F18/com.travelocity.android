package kl0;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import np3.InterfaceC55851c;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: PageProductLine.kt */
@Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\f\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\f¨\u0006\r"}, m122960d2 = {"Lkl0/d;", "", "<init>", "(Ljava/lang/String;I)V", "d", "e", PhoneLaunchActivity.TAG, "g", "h", "i", "j", "k", "l", "flights_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: kl0.d */
/* loaded from: classes16.dex */
public final class EnumC40751d {

    /* renamed from: d */
    @InterfaceC55851c("Lodging")
    public static final EnumC40751d f158508d = new EnumC40751d("Lodging", 0);

    /* renamed from: e */
    @InterfaceC55851c("Flight")
    public static final EnumC40751d f158509e = new EnumC40751d("Flight", 1);

    /* renamed from: f */
    @InterfaceC55851c("Car")
    public static final EnumC40751d f158510f = new EnumC40751d("Car", 2);

    /* renamed from: g */
    @InterfaceC55851c("Cruise")
    public static final EnumC40751d f158511g = new EnumC40751d("Cruise", 3);

    /* renamed from: h */
    @InterfaceC55851c("Activity")
    public static final EnumC40751d f158512h = new EnumC40751d("Activity", 4);

    /* renamed from: i */
    @InterfaceC55851c("Ground Transportation")
    public static final EnumC40751d f158513i = new EnumC40751d("GroundTransportation", 5);

    /* renamed from: j */
    @InterfaceC55851c("Package")
    public static final EnumC40751d f158514j = new EnumC40751d("Package", 6);

    /* renamed from: k */
    @InterfaceC55851c("Insurance")
    public static final EnumC40751d f158515k = new EnumC40751d("Insurance", 7);

    /* renamed from: l */
    @InterfaceC55851c("Rail")
    public static final EnumC40751d f158516l = new EnumC40751d("Rail", 8);

    /* renamed from: m */
    public static final /* synthetic */ EnumC40751d[] f158517m;

    /* renamed from: n */
    public static final /* synthetic */ EnumEntries f158518n;

    static {
        EnumC40751d[] enumC40751dArrM122349a = m122349a();
        f158517m = enumC40751dArrM122349a;
        f158518n = EnumEntriesKt.m123683a(enumC40751dArrM122349a);
    }

    public EnumC40751d(String str, int i14) {
    }

    /* renamed from: a */
    public static final /* synthetic */ EnumC40751d[] m122349a() {
        return new EnumC40751d[]{f158508d, f158509e, f158510f, f158511g, f158512h, f158513i, f158514j, f158515k, f158516l};
    }

    public static EnumC40751d valueOf(String str) {
        return (EnumC40751d) Enum.valueOf(EnumC40751d.class, str);
    }

    public static EnumC40751d[] values() {
        return (EnumC40751d[]) f158517m.clone();
    }
}
