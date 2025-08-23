package tm0;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import np3.InterfaceC55851c;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: PageProductLine.kt */
@Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\f\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\f¨\u0006\r"}, m122960d2 = {"Ltm0/c;", "", "<init>", "(Ljava/lang/String;I)V", "d", "e", PhoneLaunchActivity.TAG, "g", "h", "i", "j", "k", "l", "flights_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: tm0.c */
/* loaded from: classes16.dex */
public final class EnumC73653c {

    /* renamed from: d */
    @InterfaceC55851c("Lodging")
    public static final EnumC73653c f297538d = new EnumC73653c("Lodging", 0);

    /* renamed from: e */
    @InterfaceC55851c("Flight")
    public static final EnumC73653c f297539e = new EnumC73653c("Flight", 1);

    /* renamed from: f */
    @InterfaceC55851c("Car")
    public static final EnumC73653c f297540f = new EnumC73653c("Car", 2);

    /* renamed from: g */
    @InterfaceC55851c("Cruise")
    public static final EnumC73653c f297541g = new EnumC73653c("Cruise", 3);

    /* renamed from: h */
    @InterfaceC55851c("Activity")
    public static final EnumC73653c f297542h = new EnumC73653c("Activity", 4);

    /* renamed from: i */
    @InterfaceC55851c("Ground Transportation")
    public static final EnumC73653c f297543i = new EnumC73653c("GroundTransportation", 5);

    /* renamed from: j */
    @InterfaceC55851c("Package")
    public static final EnumC73653c f297544j = new EnumC73653c("Package", 6);

    /* renamed from: k */
    @InterfaceC55851c("Insurance")
    public static final EnumC73653c f297545k = new EnumC73653c("Insurance", 7);

    /* renamed from: l */
    @InterfaceC55851c("Rail")
    public static final EnumC73653c f297546l = new EnumC73653c("Rail", 8);

    /* renamed from: m */
    public static final /* synthetic */ EnumC73653c[] f297547m;

    /* renamed from: n */
    public static final /* synthetic */ EnumEntries f297548n;

    static {
        EnumC73653c[] enumC73653cArrM232231a = m232231a();
        f297547m = enumC73653cArrM232231a;
        f297548n = EnumEntriesKt.m123683a(enumC73653cArrM232231a);
    }

    public EnumC73653c(String str, int i14) {
    }

    /* renamed from: a */
    public static final /* synthetic */ EnumC73653c[] m232231a() {
        return new EnumC73653c[]{f297538d, f297539e, f297540f, f297541g, f297542h, f297543i, f297544j, f297545k, f297546l};
    }

    public static EnumC73653c valueOf(String str) {
        return (EnumC73653c) Enum.valueOf(EnumC73653c.class, str);
    }

    public static EnumC73653c[] values() {
        return (EnumC73653c[]) f297547m.clone();
    }
}
