package lv0;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import np3.InterfaceC55851c;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: PageProductLine.kt */
@Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\f\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\f¨\u0006\r"}, m122960d2 = {"Llv0/d;", "", "<init>", "(Ljava/lang/String;I)V", "d", "e", PhoneLaunchActivity.TAG, "g", "h", "i", "j", "k", "l", "insurtech_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: lv0.d */
/* loaded from: classes16.dex */
public final class EnumC45431d {

    /* renamed from: d */
    @InterfaceC55851c("Lodging")
    public static final EnumC45431d f182524d = new EnumC45431d("Lodging", 0);

    /* renamed from: e */
    @InterfaceC55851c("Flight")
    public static final EnumC45431d f182525e = new EnumC45431d("Flight", 1);

    /* renamed from: f */
    @InterfaceC55851c("Car")
    public static final EnumC45431d f182526f = new EnumC45431d("Car", 2);

    /* renamed from: g */
    @InterfaceC55851c("Cruise")
    public static final EnumC45431d f182527g = new EnumC45431d("Cruise", 3);

    /* renamed from: h */
    @InterfaceC55851c("Activity")
    public static final EnumC45431d f182528h = new EnumC45431d("Activity", 4);

    /* renamed from: i */
    @InterfaceC55851c("Ground Transportation")
    public static final EnumC45431d f182529i = new EnumC45431d("GroundTransportation", 5);

    /* renamed from: j */
    @InterfaceC55851c("Package")
    public static final EnumC45431d f182530j = new EnumC45431d("Package", 6);

    /* renamed from: k */
    @InterfaceC55851c("Insurance")
    public static final EnumC45431d f182531k = new EnumC45431d("Insurance", 7);

    /* renamed from: l */
    @InterfaceC55851c("Rail")
    public static final EnumC45431d f182532l = new EnumC45431d("Rail", 8);

    /* renamed from: m */
    public static final /* synthetic */ EnumC45431d[] f182533m;

    /* renamed from: n */
    public static final /* synthetic */ EnumEntries f182534n;

    static {
        EnumC45431d[] enumC45431dArrM143243a = m143243a();
        f182533m = enumC45431dArrM143243a;
        f182534n = EnumEntriesKt.m123683a(enumC45431dArrM143243a);
    }

    public EnumC45431d(String str, int i14) {
    }

    /* renamed from: a */
    public static final /* synthetic */ EnumC45431d[] m143243a() {
        return new EnumC45431d[]{f182524d, f182525e, f182526f, f182527g, f182528h, f182529i, f182530j, f182531k, f182532l};
    }

    public static EnumC45431d valueOf(String str) {
        return (EnumC45431d) Enum.valueOf(EnumC45431d.class, str);
    }

    public static EnumC45431d[] values() {
        return (EnumC45431d[]) f182533m.clone();
    }
}
