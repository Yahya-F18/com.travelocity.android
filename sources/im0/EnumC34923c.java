package im0;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import np3.InterfaceC55851c;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: PageProductLine.kt */
@Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\f\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\f¨\u0006\r"}, m122960d2 = {"Lim0/c;", "", "<init>", "(Ljava/lang/String;I)V", "d", "e", PhoneLaunchActivity.TAG, "g", "h", "i", "j", "k", "l", "flights_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: im0.c */
/* loaded from: classes16.dex */
public final class EnumC34923c {

    /* renamed from: d */
    @InterfaceC55851c("Lodging")
    public static final EnumC34923c f133097d = new EnumC34923c("Lodging", 0);

    /* renamed from: e */
    @InterfaceC55851c("Flight")
    public static final EnumC34923c f133098e = new EnumC34923c("Flight", 1);

    /* renamed from: f */
    @InterfaceC55851c("Car")
    public static final EnumC34923c f133099f = new EnumC34923c("Car", 2);

    /* renamed from: g */
    @InterfaceC55851c("Cruise")
    public static final EnumC34923c f133100g = new EnumC34923c("Cruise", 3);

    /* renamed from: h */
    @InterfaceC55851c("Activity")
    public static final EnumC34923c f133101h = new EnumC34923c("Activity", 4);

    /* renamed from: i */
    @InterfaceC55851c("Ground Transportation")
    public static final EnumC34923c f133102i = new EnumC34923c("GroundTransportation", 5);

    /* renamed from: j */
    @InterfaceC55851c("Package")
    public static final EnumC34923c f133103j = new EnumC34923c("Package", 6);

    /* renamed from: k */
    @InterfaceC55851c("Insurance")
    public static final EnumC34923c f133104k = new EnumC34923c("Insurance", 7);

    /* renamed from: l */
    @InterfaceC55851c("Rail")
    public static final EnumC34923c f133105l = new EnumC34923c("Rail", 8);

    /* renamed from: m */
    public static final /* synthetic */ EnumC34923c[] f133106m;

    /* renamed from: n */
    public static final /* synthetic */ EnumEntries f133107n;

    static {
        EnumC34923c[] enumC34923cArrM104431a = m104431a();
        f133106m = enumC34923cArrM104431a;
        f133107n = EnumEntriesKt.m123683a(enumC34923cArrM104431a);
    }

    public EnumC34923c(String str, int i14) {
    }

    /* renamed from: a */
    public static final /* synthetic */ EnumC34923c[] m104431a() {
        return new EnumC34923c[]{f133097d, f133098e, f133099f, f133100g, f133101h, f133102i, f133103j, f133104k, f133105l};
    }

    public static EnumC34923c valueOf(String str) {
        return (EnumC34923c) Enum.valueOf(EnumC34923c.class, str);
    }

    public static EnumC34923c[] values() {
        return (EnumC34923c[]) f133106m.clone();
    }
}
