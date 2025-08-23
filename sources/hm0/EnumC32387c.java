package hm0;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import np3.InterfaceC55851c;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: PageProductLine.kt */
@Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\f\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\f¨\u0006\r"}, m122960d2 = {"Lhm0/c;", "", "<init>", "(Ljava/lang/String;I)V", "d", "e", PhoneLaunchActivity.TAG, "g", "h", "i", "j", "k", "l", "flights_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: hm0.c */
/* loaded from: classes16.dex */
public final class EnumC32387c {

    /* renamed from: d */
    @InterfaceC55851c("Lodging")
    public static final EnumC32387c f121829d = new EnumC32387c("Lodging", 0);

    /* renamed from: e */
    @InterfaceC55851c("Flight")
    public static final EnumC32387c f121830e = new EnumC32387c("Flight", 1);

    /* renamed from: f */
    @InterfaceC55851c("Car")
    public static final EnumC32387c f121831f = new EnumC32387c("Car", 2);

    /* renamed from: g */
    @InterfaceC55851c("Cruise")
    public static final EnumC32387c f121832g = new EnumC32387c("Cruise", 3);

    /* renamed from: h */
    @InterfaceC55851c("Activity")
    public static final EnumC32387c f121833h = new EnumC32387c("Activity", 4);

    /* renamed from: i */
    @InterfaceC55851c("Ground Transportation")
    public static final EnumC32387c f121834i = new EnumC32387c("GroundTransportation", 5);

    /* renamed from: j */
    @InterfaceC55851c("Package")
    public static final EnumC32387c f121835j = new EnumC32387c("Package", 6);

    /* renamed from: k */
    @InterfaceC55851c("Insurance")
    public static final EnumC32387c f121836k = new EnumC32387c("Insurance", 7);

    /* renamed from: l */
    @InterfaceC55851c("Rail")
    public static final EnumC32387c f121837l = new EnumC32387c("Rail", 8);

    /* renamed from: m */
    public static final /* synthetic */ EnumC32387c[] f121838m;

    /* renamed from: n */
    public static final /* synthetic */ EnumEntries f121839n;

    static {
        EnumC32387c[] enumC32387cArrM95906a = m95906a();
        f121838m = enumC32387cArrM95906a;
        f121839n = EnumEntriesKt.m123683a(enumC32387cArrM95906a);
    }

    public EnumC32387c(String str, int i14) {
    }

    /* renamed from: a */
    public static final /* synthetic */ EnumC32387c[] m95906a() {
        return new EnumC32387c[]{f121829d, f121830e, f121831f, f121832g, f121833h, f121834i, f121835j, f121836k, f121837l};
    }

    public static EnumC32387c valueOf(String str) {
        return (EnumC32387c) Enum.valueOf(EnumC32387c.class, str);
    }

    public static EnumC32387c[] values() {
        return (EnumC32387c[]) f121838m.clone();
    }
}
