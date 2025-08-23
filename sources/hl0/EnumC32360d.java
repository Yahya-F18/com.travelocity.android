package hl0;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import np3.InterfaceC55851c;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: PageProductLine.kt */
@Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\f\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\f¨\u0006\r"}, m122960d2 = {"Lhl0/d;", "", "<init>", "(Ljava/lang/String;I)V", "d", "e", PhoneLaunchActivity.TAG, "g", "h", "i", "j", "k", "l", "flights_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: hl0.d */
/* loaded from: classes16.dex */
public final class EnumC32360d {

    /* renamed from: d */
    @InterfaceC55851c("Lodging")
    public static final EnumC32360d f121683d = new EnumC32360d("Lodging", 0);

    /* renamed from: e */
    @InterfaceC55851c("Flight")
    public static final EnumC32360d f121684e = new EnumC32360d("Flight", 1);

    /* renamed from: f */
    @InterfaceC55851c("Car")
    public static final EnumC32360d f121685f = new EnumC32360d("Car", 2);

    /* renamed from: g */
    @InterfaceC55851c("Cruise")
    public static final EnumC32360d f121686g = new EnumC32360d("Cruise", 3);

    /* renamed from: h */
    @InterfaceC55851c("Activity")
    public static final EnumC32360d f121687h = new EnumC32360d("Activity", 4);

    /* renamed from: i */
    @InterfaceC55851c("Ground Transportation")
    public static final EnumC32360d f121688i = new EnumC32360d("GroundTransportation", 5);

    /* renamed from: j */
    @InterfaceC55851c("Package")
    public static final EnumC32360d f121689j = new EnumC32360d("Package", 6);

    /* renamed from: k */
    @InterfaceC55851c("Insurance")
    public static final EnumC32360d f121690k = new EnumC32360d("Insurance", 7);

    /* renamed from: l */
    @InterfaceC55851c("Rail")
    public static final EnumC32360d f121691l = new EnumC32360d("Rail", 8);

    /* renamed from: m */
    public static final /* synthetic */ EnumC32360d[] f121692m;

    /* renamed from: n */
    public static final /* synthetic */ EnumEntries f121693n;

    static {
        EnumC32360d[] enumC32360dArrM95782a = m95782a();
        f121692m = enumC32360dArrM95782a;
        f121693n = EnumEntriesKt.m123683a(enumC32360dArrM95782a);
    }

    public EnumC32360d(String str, int i14) {
    }

    /* renamed from: a */
    public static final /* synthetic */ EnumC32360d[] m95782a() {
        return new EnumC32360d[]{f121683d, f121684e, f121685f, f121686g, f121687h, f121688i, f121689j, f121690k, f121691l};
    }

    public static EnumC32360d valueOf(String str) {
        return (EnumC32360d) Enum.valueOf(EnumC32360d.class, str);
    }

    public static EnumC32360d[] values() {
        return (EnumC32360d[]) f121692m.clone();
    }
}
