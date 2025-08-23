package zm0;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import np3.InterfaceC55851c;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: PageProductLine.kt */
@Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\f\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\f¨\u0006\r"}, m122960d2 = {"Lzm0/c;", "", "<init>", "(Ljava/lang/String;I)V", "d", "e", PhoneLaunchActivity.TAG, "g", "h", "i", "j", "k", "l", "flights_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: zm0.c */
/* loaded from: classes16.dex */
public final class EnumC88002c {

    /* renamed from: d */
    @InterfaceC55851c("Lodging")
    public static final EnumC88002c f364158d = new EnumC88002c("Lodging", 0);

    /* renamed from: e */
    @InterfaceC55851c("Flight")
    public static final EnumC88002c f364159e = new EnumC88002c("Flight", 1);

    /* renamed from: f */
    @InterfaceC55851c("Car")
    public static final EnumC88002c f364160f = new EnumC88002c("Car", 2);

    /* renamed from: g */
    @InterfaceC55851c("Cruise")
    public static final EnumC88002c f364161g = new EnumC88002c("Cruise", 3);

    /* renamed from: h */
    @InterfaceC55851c("Activity")
    public static final EnumC88002c f364162h = new EnumC88002c("Activity", 4);

    /* renamed from: i */
    @InterfaceC55851c("Ground Transportation")
    public static final EnumC88002c f364163i = new EnumC88002c("GroundTransportation", 5);

    /* renamed from: j */
    @InterfaceC55851c("Package")
    public static final EnumC88002c f364164j = new EnumC88002c("Package", 6);

    /* renamed from: k */
    @InterfaceC55851c("Insurance")
    public static final EnumC88002c f364165k = new EnumC88002c("Insurance", 7);

    /* renamed from: l */
    @InterfaceC55851c("Rail")
    public static final EnumC88002c f364166l = new EnumC88002c("Rail", 8);

    /* renamed from: m */
    public static final /* synthetic */ EnumC88002c[] f364167m;

    /* renamed from: n */
    public static final /* synthetic */ EnumEntries f364168n;

    static {
        EnumC88002c[] enumC88002cArrM276766a = m276766a();
        f364167m = enumC88002cArrM276766a;
        f364168n = EnumEntriesKt.m123683a(enumC88002cArrM276766a);
    }

    public EnumC88002c(String str, int i14) {
    }

    /* renamed from: a */
    public static final /* synthetic */ EnumC88002c[] m276766a() {
        return new EnumC88002c[]{f364158d, f364159e, f364160f, f364161g, f364162h, f364163i, f364164j, f364165k, f364166l};
    }

    public static EnumC88002c valueOf(String str) {
        return (EnumC88002c) Enum.valueOf(EnumC88002c.class, str);
    }

    public static EnumC88002c[] values() {
        return (EnumC88002c[]) f364167m.clone();
    }
}
