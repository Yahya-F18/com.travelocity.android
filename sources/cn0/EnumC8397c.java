package cn0;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import np3.InterfaceC55851c;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: PageProductLine.kt */
@Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\f\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\f¨\u0006\r"}, m122960d2 = {"Lcn0/c;", "", "<init>", "(Ljava/lang/String;I)V", "d", "e", PhoneLaunchActivity.TAG, "g", "h", "i", "j", "k", "l", "flights_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: cn0.c */
/* loaded from: classes16.dex */
public final class EnumC8397c {

    /* renamed from: d */
    @InterfaceC55851c("Lodging")
    public static final EnumC8397c f42899d = new EnumC8397c("Lodging", 0);

    /* renamed from: e */
    @InterfaceC55851c("Flight")
    public static final EnumC8397c f42900e = new EnumC8397c("Flight", 1);

    /* renamed from: f */
    @InterfaceC55851c("Car")
    public static final EnumC8397c f42901f = new EnumC8397c("Car", 2);

    /* renamed from: g */
    @InterfaceC55851c("Cruise")
    public static final EnumC8397c f42902g = new EnumC8397c("Cruise", 3);

    /* renamed from: h */
    @InterfaceC55851c("Activity")
    public static final EnumC8397c f42903h = new EnumC8397c("Activity", 4);

    /* renamed from: i */
    @InterfaceC55851c("Ground Transportation")
    public static final EnumC8397c f42904i = new EnumC8397c("GroundTransportation", 5);

    /* renamed from: j */
    @InterfaceC55851c("Package")
    public static final EnumC8397c f42905j = new EnumC8397c("Package", 6);

    /* renamed from: k */
    @InterfaceC55851c("Insurance")
    public static final EnumC8397c f42906k = new EnumC8397c("Insurance", 7);

    /* renamed from: l */
    @InterfaceC55851c("Rail")
    public static final EnumC8397c f42907l = new EnumC8397c("Rail", 8);

    /* renamed from: m */
    public static final /* synthetic */ EnumC8397c[] f42908m;

    /* renamed from: n */
    public static final /* synthetic */ EnumEntries f42909n;

    static {
        EnumC8397c[] enumC8397cArrM34300a = m34300a();
        f42908m = enumC8397cArrM34300a;
        f42909n = EnumEntriesKt.m123683a(enumC8397cArrM34300a);
    }

    public EnumC8397c(String str, int i14) {
    }

    /* renamed from: a */
    public static final /* synthetic */ EnumC8397c[] m34300a() {
        return new EnumC8397c[]{f42899d, f42900e, f42901f, f42902g, f42903h, f42904i, f42905j, f42906k, f42907l};
    }

    public static EnumC8397c valueOf(String str) {
        return (EnumC8397c) Enum.valueOf(EnumC8397c.class, str);
    }

    public static EnumC8397c[] values() {
        return (EnumC8397c[]) f42908m.clone();
    }
}
