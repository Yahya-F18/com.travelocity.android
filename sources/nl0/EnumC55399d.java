package nl0;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import np3.InterfaceC55851c;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: PageProductLine.kt */
@Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\f\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\f¨\u0006\r"}, m122960d2 = {"Lnl0/d;", "", "<init>", "(Ljava/lang/String;I)V", "d", "e", PhoneLaunchActivity.TAG, "g", "h", "i", "j", "k", "l", "flights_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: nl0.d */
/* loaded from: classes16.dex */
public final class EnumC55399d {

    /* renamed from: d */
    @InterfaceC55851c("Lodging")
    public static final EnumC55399d f219372d = new EnumC55399d("Lodging", 0);

    /* renamed from: e */
    @InterfaceC55851c("Flight")
    public static final EnumC55399d f219373e = new EnumC55399d("Flight", 1);

    /* renamed from: f */
    @InterfaceC55851c("Car")
    public static final EnumC55399d f219374f = new EnumC55399d("Car", 2);

    /* renamed from: g */
    @InterfaceC55851c("Cruise")
    public static final EnumC55399d f219375g = new EnumC55399d("Cruise", 3);

    /* renamed from: h */
    @InterfaceC55851c("Activity")
    public static final EnumC55399d f219376h = new EnumC55399d("Activity", 4);

    /* renamed from: i */
    @InterfaceC55851c("Ground Transportation")
    public static final EnumC55399d f219377i = new EnumC55399d("GroundTransportation", 5);

    /* renamed from: j */
    @InterfaceC55851c("Package")
    public static final EnumC55399d f219378j = new EnumC55399d("Package", 6);

    /* renamed from: k */
    @InterfaceC55851c("Insurance")
    public static final EnumC55399d f219379k = new EnumC55399d("Insurance", 7);

    /* renamed from: l */
    @InterfaceC55851c("Rail")
    public static final EnumC55399d f219380l = new EnumC55399d("Rail", 8);

    /* renamed from: m */
    public static final /* synthetic */ EnumC55399d[] f219381m;

    /* renamed from: n */
    public static final /* synthetic */ EnumEntries f219382n;

    static {
        EnumC55399d[] enumC55399dArrM172516a = m172516a();
        f219381m = enumC55399dArrM172516a;
        f219382n = EnumEntriesKt.m123683a(enumC55399dArrM172516a);
    }

    public EnumC55399d(String str, int i14) {
    }

    /* renamed from: a */
    public static final /* synthetic */ EnumC55399d[] m172516a() {
        return new EnumC55399d[]{f219372d, f219373e, f219374f, f219375g, f219376h, f219377i, f219378j, f219379k, f219380l};
    }

    public static EnumC55399d valueOf(String str) {
        return (EnumC55399d) Enum.valueOf(EnumC55399d.class, str);
    }

    public static EnumC55399d[] values() {
        return (EnumC55399d[]) f219381m.clone();
    }
}
