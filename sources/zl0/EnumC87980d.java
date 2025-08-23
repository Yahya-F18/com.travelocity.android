package zl0;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import np3.InterfaceC55851c;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: PageProductLine.kt */
@Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\f\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\f¨\u0006\r"}, m122960d2 = {"Lzl0/d;", "", "<init>", "(Ljava/lang/String;I)V", "d", "e", PhoneLaunchActivity.TAG, "g", "h", "i", "j", "k", "l", "flights_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: zl0.d */
/* loaded from: classes16.dex */
public final class EnumC87980d {

    /* renamed from: d */
    @InterfaceC55851c("Lodging")
    public static final EnumC87980d f364100d = new EnumC87980d("Lodging", 0);

    /* renamed from: e */
    @InterfaceC55851c("Flight")
    public static final EnumC87980d f364101e = new EnumC87980d("Flight", 1);

    /* renamed from: f */
    @InterfaceC55851c("Car")
    public static final EnumC87980d f364102f = new EnumC87980d("Car", 2);

    /* renamed from: g */
    @InterfaceC55851c("Cruise")
    public static final EnumC87980d f364103g = new EnumC87980d("Cruise", 3);

    /* renamed from: h */
    @InterfaceC55851c("Activity")
    public static final EnumC87980d f364104h = new EnumC87980d("Activity", 4);

    /* renamed from: i */
    @InterfaceC55851c("Ground Transportation")
    public static final EnumC87980d f364105i = new EnumC87980d("GroundTransportation", 5);

    /* renamed from: j */
    @InterfaceC55851c("Package")
    public static final EnumC87980d f364106j = new EnumC87980d("Package", 6);

    /* renamed from: k */
    @InterfaceC55851c("Insurance")
    public static final EnumC87980d f364107k = new EnumC87980d("Insurance", 7);

    /* renamed from: l */
    @InterfaceC55851c("Rail")
    public static final EnumC87980d f364108l = new EnumC87980d("Rail", 8);

    /* renamed from: m */
    public static final /* synthetic */ EnumC87980d[] f364109m;

    /* renamed from: n */
    public static final /* synthetic */ EnumEntries f364110n;

    static {
        EnumC87980d[] enumC87980dArrM276732a = m276732a();
        f364109m = enumC87980dArrM276732a;
        f364110n = EnumEntriesKt.m123683a(enumC87980dArrM276732a);
    }

    public EnumC87980d(String str, int i14) {
    }

    /* renamed from: a */
    public static final /* synthetic */ EnumC87980d[] m276732a() {
        return new EnumC87980d[]{f364100d, f364101e, f364102f, f364103g, f364104h, f364105i, f364106j, f364107k, f364108l};
    }

    public static EnumC87980d valueOf(String str) {
        return (EnumC87980d) Enum.valueOf(EnumC87980d.class, str);
    }

    public static EnumC87980d[] values() {
        return (EnumC87980d[]) f364109m.clone();
    }
}
