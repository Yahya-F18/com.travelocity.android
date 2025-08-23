package kw0;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import np3.InterfaceC55851c;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: PageProductLine.kt */
@Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\f\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\f¨\u0006\r"}, m122960d2 = {"Lkw0/d;", "", "<init>", "(Ljava/lang/String;I)V", "d", "e", PhoneLaunchActivity.TAG, "g", "h", "i", "j", "k", "l", "destination_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: kw0.d */
/* loaded from: classes16.dex */
public final class EnumC42300d {

    /* renamed from: d */
    @InterfaceC55851c("Lodging")
    public static final EnumC42300d f167779d = new EnumC42300d("Lodging", 0);

    /* renamed from: e */
    @InterfaceC55851c("Flight")
    public static final EnumC42300d f167780e = new EnumC42300d("Flight", 1);

    /* renamed from: f */
    @InterfaceC55851c("Car")
    public static final EnumC42300d f167781f = new EnumC42300d("Car", 2);

    /* renamed from: g */
    @InterfaceC55851c("Cruise")
    public static final EnumC42300d f167782g = new EnumC42300d("Cruise", 3);

    /* renamed from: h */
    @InterfaceC55851c("Activity")
    public static final EnumC42300d f167783h = new EnumC42300d("Activity", 4);

    /* renamed from: i */
    @InterfaceC55851c("Ground Transportation")
    public static final EnumC42300d f167784i = new EnumC42300d("GroundTransportation", 5);

    /* renamed from: j */
    @InterfaceC55851c("Package")
    public static final EnumC42300d f167785j = new EnumC42300d("Package", 6);

    /* renamed from: k */
    @InterfaceC55851c("Insurance")
    public static final EnumC42300d f167786k = new EnumC42300d("Insurance", 7);

    /* renamed from: l */
    @InterfaceC55851c("Rail")
    public static final EnumC42300d f167787l = new EnumC42300d("Rail", 8);

    /* renamed from: m */
    public static final /* synthetic */ EnumC42300d[] f167788m;

    /* renamed from: n */
    public static final /* synthetic */ EnumEntries f167789n;

    static {
        EnumC42300d[] enumC42300dArrM133251a = m133251a();
        f167788m = enumC42300dArrM133251a;
        f167789n = EnumEntriesKt.m123683a(enumC42300dArrM133251a);
    }

    public EnumC42300d(String str, int i14) {
    }

    /* renamed from: a */
    public static final /* synthetic */ EnumC42300d[] m133251a() {
        return new EnumC42300d[]{f167779d, f167780e, f167781f, f167782g, f167783h, f167784i, f167785j, f167786k, f167787l};
    }

    public static EnumC42300d valueOf(String str) {
        return (EnumC42300d) Enum.valueOf(EnumC42300d.class, str);
    }

    public static EnumC42300d[] values() {
        return (EnumC42300d[]) f167788m.clone();
    }
}
