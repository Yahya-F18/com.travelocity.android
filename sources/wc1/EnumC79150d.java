package wc1;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import np3.InterfaceC55851c;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: PageProductLine.kt */
@Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\f\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\f¨\u0006\r"}, m122960d2 = {"Lwc1/d;", "", "<init>", "(Ljava/lang/String;I)V", "d", "e", PhoneLaunchActivity.TAG, "g", "h", "i", "j", "k", "l", "checkout_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: wc1.d */
/* loaded from: classes16.dex */
public final class EnumC79150d {

    /* renamed from: d */
    @InterfaceC55851c("Lodging")
    public static final EnumC79150d f326017d = new EnumC79150d("Lodging", 0);

    /* renamed from: e */
    @InterfaceC55851c("Flight")
    public static final EnumC79150d f326018e = new EnumC79150d("Flight", 1);

    /* renamed from: f */
    @InterfaceC55851c("Car")
    public static final EnumC79150d f326019f = new EnumC79150d("Car", 2);

    /* renamed from: g */
    @InterfaceC55851c("Cruise")
    public static final EnumC79150d f326020g = new EnumC79150d("Cruise", 3);

    /* renamed from: h */
    @InterfaceC55851c("Activity")
    public static final EnumC79150d f326021h = new EnumC79150d("Activity", 4);

    /* renamed from: i */
    @InterfaceC55851c("Ground Transportation")
    public static final EnumC79150d f326022i = new EnumC79150d("GroundTransportation", 5);

    /* renamed from: j */
    @InterfaceC55851c("Package")
    public static final EnumC79150d f326023j = new EnumC79150d("Package", 6);

    /* renamed from: k */
    @InterfaceC55851c("Insurance")
    public static final EnumC79150d f326024k = new EnumC79150d("Insurance", 7);

    /* renamed from: l */
    @InterfaceC55851c("Rail")
    public static final EnumC79150d f326025l = new EnumC79150d("Rail", 8);

    /* renamed from: m */
    public static final /* synthetic */ EnumC79150d[] f326026m;

    /* renamed from: n */
    public static final /* synthetic */ EnumEntries f326027n;

    static {
        EnumC79150d[] enumC79150dArrM249529a = m249529a();
        f326026m = enumC79150dArrM249529a;
        f326027n = EnumEntriesKt.m123683a(enumC79150dArrM249529a);
    }

    public EnumC79150d(String str, int i14) {
    }

    /* renamed from: a */
    public static final /* synthetic */ EnumC79150d[] m249529a() {
        return new EnumC79150d[]{f326017d, f326018e, f326019f, f326020g, f326021h, f326022i, f326023j, f326024k, f326025l};
    }

    public static EnumC79150d valueOf(String str) {
        return (EnumC79150d) Enum.valueOf(EnumC79150d.class, str);
    }

    public static EnumC79150d[] values() {
        return (EnumC79150d[]) f326026m.clone();
    }
}
