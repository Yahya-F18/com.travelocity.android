package j01;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import np3.InterfaceC55851c;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: PageProductLine.kt */
@Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\f\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\f¨\u0006\r"}, m122960d2 = {"Lj01/h;", "", "<init>", "(Ljava/lang/String;I)V", "d", "e", PhoneLaunchActivity.TAG, "g", "h", "i", "j", "k", "l", "checkout_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: j01.h */
/* loaded from: classes16.dex */
public final class EnumC35885h {

    /* renamed from: d */
    @InterfaceC55851c("Lodging")
    public static final EnumC35885h f137383d = new EnumC35885h("Lodging", 0);

    /* renamed from: e */
    @InterfaceC55851c("Flight")
    public static final EnumC35885h f137384e = new EnumC35885h("Flight", 1);

    /* renamed from: f */
    @InterfaceC55851c("Car")
    public static final EnumC35885h f137385f = new EnumC35885h("Car", 2);

    /* renamed from: g */
    @InterfaceC55851c("Cruise")
    public static final EnumC35885h f137386g = new EnumC35885h("Cruise", 3);

    /* renamed from: h */
    @InterfaceC55851c("Activity")
    public static final EnumC35885h f137387h = new EnumC35885h("Activity", 4);

    /* renamed from: i */
    @InterfaceC55851c("Ground Transportation")
    public static final EnumC35885h f137388i = new EnumC35885h("GroundTransportation", 5);

    /* renamed from: j */
    @InterfaceC55851c("Package")
    public static final EnumC35885h f137389j = new EnumC35885h("Package", 6);

    /* renamed from: k */
    @InterfaceC55851c("Insurance")
    public static final EnumC35885h f137390k = new EnumC35885h("Insurance", 7);

    /* renamed from: l */
    @InterfaceC55851c("Rail")
    public static final EnumC35885h f137391l = new EnumC35885h("Rail", 8);

    /* renamed from: m */
    public static final /* synthetic */ EnumC35885h[] f137392m;

    /* renamed from: n */
    public static final /* synthetic */ EnumEntries f137393n;

    static {
        EnumC35885h[] enumC35885hArrM107255a = m107255a();
        f137392m = enumC35885hArrM107255a;
        f137393n = EnumEntriesKt.m123683a(enumC35885hArrM107255a);
    }

    public EnumC35885h(String str, int i14) {
    }

    /* renamed from: a */
    public static final /* synthetic */ EnumC35885h[] m107255a() {
        return new EnumC35885h[]{f137383d, f137384e, f137385f, f137386g, f137387h, f137388i, f137389j, f137390k, f137391l};
    }

    public static EnumC35885h valueOf(String str) {
        return (EnumC35885h) Enum.valueOf(EnumC35885h.class, str);
    }

    public static EnumC35885h[] values() {
        return (EnumC35885h[]) f137392m.clone();
    }
}
