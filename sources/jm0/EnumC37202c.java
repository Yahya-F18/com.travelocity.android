package jm0;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import np3.InterfaceC55851c;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: PageProductLine.kt */
@Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\f\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\f¨\u0006\r"}, m122960d2 = {"Ljm0/c;", "", "<init>", "(Ljava/lang/String;I)V", "d", "e", PhoneLaunchActivity.TAG, "g", "h", "i", "j", "k", "l", "flights_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: jm0.c */
/* loaded from: classes16.dex */
public final class EnumC37202c {

    /* renamed from: d */
    @InterfaceC55851c("Lodging")
    public static final EnumC37202c f142965d = new EnumC37202c("Lodging", 0);

    /* renamed from: e */
    @InterfaceC55851c("Flight")
    public static final EnumC37202c f142966e = new EnumC37202c("Flight", 1);

    /* renamed from: f */
    @InterfaceC55851c("Car")
    public static final EnumC37202c f142967f = new EnumC37202c("Car", 2);

    /* renamed from: g */
    @InterfaceC55851c("Cruise")
    public static final EnumC37202c f142968g = new EnumC37202c("Cruise", 3);

    /* renamed from: h */
    @InterfaceC55851c("Activity")
    public static final EnumC37202c f142969h = new EnumC37202c("Activity", 4);

    /* renamed from: i */
    @InterfaceC55851c("Ground Transportation")
    public static final EnumC37202c f142970i = new EnumC37202c("GroundTransportation", 5);

    /* renamed from: j */
    @InterfaceC55851c("Package")
    public static final EnumC37202c f142971j = new EnumC37202c("Package", 6);

    /* renamed from: k */
    @InterfaceC55851c("Insurance")
    public static final EnumC37202c f142972k = new EnumC37202c("Insurance", 7);

    /* renamed from: l */
    @InterfaceC55851c("Rail")
    public static final EnumC37202c f142973l = new EnumC37202c("Rail", 8);

    /* renamed from: m */
    public static final /* synthetic */ EnumC37202c[] f142974m;

    /* renamed from: n */
    public static final /* synthetic */ EnumEntries f142975n;

    static {
        EnumC37202c[] enumC37202cArrM111340a = m111340a();
        f142974m = enumC37202cArrM111340a;
        f142975n = EnumEntriesKt.m123683a(enumC37202cArrM111340a);
    }

    public EnumC37202c(String str, int i14) {
    }

    /* renamed from: a */
    public static final /* synthetic */ EnumC37202c[] m111340a() {
        return new EnumC37202c[]{f142965d, f142966e, f142967f, f142968g, f142969h, f142970i, f142971j, f142972k, f142973l};
    }

    public static EnumC37202c valueOf(String str) {
        return (EnumC37202c) Enum.valueOf(EnumC37202c.class, str);
    }

    public static EnumC37202c[] values() {
        return (EnumC37202c[]) f142974m.clone();
    }
}
