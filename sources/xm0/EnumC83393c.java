package xm0;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import np3.InterfaceC55851c;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: PageProductLine.kt */
@Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\f\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\f¨\u0006\r"}, m122960d2 = {"Lxm0/c;", "", "<init>", "(Ljava/lang/String;I)V", "d", "e", PhoneLaunchActivity.TAG, "g", "h", "i", "j", "k", "l", "flights_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: xm0.c */
/* loaded from: classes16.dex */
public final class EnumC83393c {

    /* renamed from: d */
    @InterfaceC55851c("Lodging")
    public static final EnumC83393c f343886d = new EnumC83393c("Lodging", 0);

    /* renamed from: e */
    @InterfaceC55851c("Flight")
    public static final EnumC83393c f343887e = new EnumC83393c("Flight", 1);

    /* renamed from: f */
    @InterfaceC55851c("Car")
    public static final EnumC83393c f343888f = new EnumC83393c("Car", 2);

    /* renamed from: g */
    @InterfaceC55851c("Cruise")
    public static final EnumC83393c f343889g = new EnumC83393c("Cruise", 3);

    /* renamed from: h */
    @InterfaceC55851c("Activity")
    public static final EnumC83393c f343890h = new EnumC83393c("Activity", 4);

    /* renamed from: i */
    @InterfaceC55851c("Ground Transportation")
    public static final EnumC83393c f343891i = new EnumC83393c("GroundTransportation", 5);

    /* renamed from: j */
    @InterfaceC55851c("Package")
    public static final EnumC83393c f343892j = new EnumC83393c("Package", 6);

    /* renamed from: k */
    @InterfaceC55851c("Insurance")
    public static final EnumC83393c f343893k = new EnumC83393c("Insurance", 7);

    /* renamed from: l */
    @InterfaceC55851c("Rail")
    public static final EnumC83393c f343894l = new EnumC83393c("Rail", 8);

    /* renamed from: m */
    public static final /* synthetic */ EnumC83393c[] f343895m;

    /* renamed from: n */
    public static final /* synthetic */ EnumEntries f343896n;

    static {
        EnumC83393c[] enumC83393cArrM262896a = m262896a();
        f343895m = enumC83393cArrM262896a;
        f343896n = EnumEntriesKt.m123683a(enumC83393cArrM262896a);
    }

    public EnumC83393c(String str, int i14) {
    }

    /* renamed from: a */
    public static final /* synthetic */ EnumC83393c[] m262896a() {
        return new EnumC83393c[]{f343886d, f343887e, f343888f, f343889g, f343890h, f343891i, f343892j, f343893k, f343894l};
    }

    public static EnumC83393c valueOf(String str) {
        return (EnumC83393c) Enum.valueOf(EnumC83393c.class, str);
    }

    public static EnumC83393c[] values() {
        return (EnumC83393c[]) f343895m.clone();
    }
}
