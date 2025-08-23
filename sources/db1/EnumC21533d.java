package db1;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import np3.InterfaceC55851c;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: PageProductLine.kt */
@Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\f\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\f¨\u0006\r"}, m122960d2 = {"Ldb1/d;", "", "<init>", "(Ljava/lang/String;I)V", "d", "e", PhoneLaunchActivity.TAG, "g", "h", "i", "j", "k", "l", "common_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: db1.d */
/* loaded from: classes16.dex */
public final class EnumC21533d {

    /* renamed from: d */
    @InterfaceC55851c("Lodging")
    public static final EnumC21533d f74373d = new EnumC21533d("Lodging", 0);

    /* renamed from: e */
    @InterfaceC55851c("Flight")
    public static final EnumC21533d f74374e = new EnumC21533d("Flight", 1);

    /* renamed from: f */
    @InterfaceC55851c("Car")
    public static final EnumC21533d f74375f = new EnumC21533d("Car", 2);

    /* renamed from: g */
    @InterfaceC55851c("Cruise")
    public static final EnumC21533d f74376g = new EnumC21533d("Cruise", 3);

    /* renamed from: h */
    @InterfaceC55851c("Activity")
    public static final EnumC21533d f74377h = new EnumC21533d("Activity", 4);

    /* renamed from: i */
    @InterfaceC55851c("Ground Transportation")
    public static final EnumC21533d f74378i = new EnumC21533d("GroundTransportation", 5);

    /* renamed from: j */
    @InterfaceC55851c("Package")
    public static final EnumC21533d f74379j = new EnumC21533d("Package", 6);

    /* renamed from: k */
    @InterfaceC55851c("Insurance")
    public static final EnumC21533d f74380k = new EnumC21533d("Insurance", 7);

    /* renamed from: l */
    @InterfaceC55851c("Rail")
    public static final EnumC21533d f74381l = new EnumC21533d("Rail", 8);

    /* renamed from: m */
    public static final /* synthetic */ EnumC21533d[] f74382m;

    /* renamed from: n */
    public static final /* synthetic */ EnumEntries f74383n;

    static {
        EnumC21533d[] enumC21533dArrM63250a = m63250a();
        f74382m = enumC21533dArrM63250a;
        f74383n = EnumEntriesKt.m123683a(enumC21533dArrM63250a);
    }

    public EnumC21533d(String str, int i14) {
    }

    /* renamed from: a */
    public static final /* synthetic */ EnumC21533d[] m63250a() {
        return new EnumC21533d[]{f74373d, f74374e, f74375f, f74376g, f74377h, f74378i, f74379j, f74380k, f74381l};
    }

    public static EnumC21533d valueOf(String str) {
        return (EnumC21533d) Enum.valueOf(EnumC21533d.class, str);
    }

    public static EnumC21533d[] values() {
        return (EnumC21533d[]) f74382m.clone();
    }
}
