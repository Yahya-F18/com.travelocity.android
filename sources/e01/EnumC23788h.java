package e01;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import np3.InterfaceC55851c;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: PageProductLine.kt */
@Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\f\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\f¨\u0006\r"}, m122960d2 = {"Le01/h;", "", "<init>", "(Ljava/lang/String;I)V", "d", "e", PhoneLaunchActivity.TAG, "g", "h", "i", "j", "k", "l", "checkout_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: e01.h */
/* loaded from: classes16.dex */
public final class EnumC23788h {

    /* renamed from: d */
    @InterfaceC55851c("Lodging")
    public static final EnumC23788h f83373d = new EnumC23788h("Lodging", 0);

    /* renamed from: e */
    @InterfaceC55851c("Flight")
    public static final EnumC23788h f83374e = new EnumC23788h("Flight", 1);

    /* renamed from: f */
    @InterfaceC55851c("Car")
    public static final EnumC23788h f83375f = new EnumC23788h("Car", 2);

    /* renamed from: g */
    @InterfaceC55851c("Cruise")
    public static final EnumC23788h f83376g = new EnumC23788h("Cruise", 3);

    /* renamed from: h */
    @InterfaceC55851c("Activity")
    public static final EnumC23788h f83377h = new EnumC23788h("Activity", 4);

    /* renamed from: i */
    @InterfaceC55851c("Ground Transportation")
    public static final EnumC23788h f83378i = new EnumC23788h("GroundTransportation", 5);

    /* renamed from: j */
    @InterfaceC55851c("Package")
    public static final EnumC23788h f83379j = new EnumC23788h("Package", 6);

    /* renamed from: k */
    @InterfaceC55851c("Insurance")
    public static final EnumC23788h f83380k = new EnumC23788h("Insurance", 7);

    /* renamed from: l */
    @InterfaceC55851c("Rail")
    public static final EnumC23788h f83381l = new EnumC23788h("Rail", 8);

    /* renamed from: m */
    public static final /* synthetic */ EnumC23788h[] f83382m;

    /* renamed from: n */
    public static final /* synthetic */ EnumEntries f83383n;

    static {
        EnumC23788h[] enumC23788hArrM69887a = m69887a();
        f83382m = enumC23788hArrM69887a;
        f83383n = EnumEntriesKt.m123683a(enumC23788hArrM69887a);
    }

    public EnumC23788h(String str, int i14) {
    }

    /* renamed from: a */
    public static final /* synthetic */ EnumC23788h[] m69887a() {
        return new EnumC23788h[]{f83373d, f83374e, f83375f, f83376g, f83377h, f83378i, f83379j, f83380k, f83381l};
    }

    public static EnumC23788h valueOf(String str) {
        return (EnumC23788h) Enum.valueOf(EnumC23788h.class, str);
    }

    public static EnumC23788h[] values() {
        return (EnumC23788h[]) f83382m.clone();
    }
}
