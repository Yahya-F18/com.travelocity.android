package fz0;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import np3.InterfaceC55851c;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: PageProductLine.kt */
@Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\f\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\f¨\u0006\r"}, m122960d2 = {"Lfz0/f;", "", "<init>", "(Ljava/lang/String;I)V", "d", "e", PhoneLaunchActivity.TAG, "g", "h", "i", "j", "k", "l", "checkout_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: fz0.f */
/* loaded from: classes16.dex */
public final class EnumC28546f {

    /* renamed from: d */
    @InterfaceC55851c("Lodging")
    public static final EnumC28546f f105979d = new EnumC28546f("Lodging", 0);

    /* renamed from: e */
    @InterfaceC55851c("Flight")
    public static final EnumC28546f f105980e = new EnumC28546f("Flight", 1);

    /* renamed from: f */
    @InterfaceC55851c("Car")
    public static final EnumC28546f f105981f = new EnumC28546f("Car", 2);

    /* renamed from: g */
    @InterfaceC55851c("Cruise")
    public static final EnumC28546f f105982g = new EnumC28546f("Cruise", 3);

    /* renamed from: h */
    @InterfaceC55851c("Activity")
    public static final EnumC28546f f105983h = new EnumC28546f("Activity", 4);

    /* renamed from: i */
    @InterfaceC55851c("Ground Transportation")
    public static final EnumC28546f f105984i = new EnumC28546f("GroundTransportation", 5);

    /* renamed from: j */
    @InterfaceC55851c("Package")
    public static final EnumC28546f f105985j = new EnumC28546f("Package", 6);

    /* renamed from: k */
    @InterfaceC55851c("Insurance")
    public static final EnumC28546f f105986k = new EnumC28546f("Insurance", 7);

    /* renamed from: l */
    @InterfaceC55851c("Rail")
    public static final EnumC28546f f105987l = new EnumC28546f("Rail", 8);

    /* renamed from: m */
    public static final /* synthetic */ EnumC28546f[] f105988m;

    /* renamed from: n */
    public static final /* synthetic */ EnumEntries f105989n;

    static {
        EnumC28546f[] enumC28546fArrM85022a = m85022a();
        f105988m = enumC28546fArrM85022a;
        f105989n = EnumEntriesKt.m123683a(enumC28546fArrM85022a);
    }

    public EnumC28546f(String str, int i14) {
    }

    /* renamed from: a */
    public static final /* synthetic */ EnumC28546f[] m85022a() {
        return new EnumC28546f[]{f105979d, f105980e, f105981f, f105982g, f105983h, f105984i, f105985j, f105986k, f105987l};
    }

    public static EnumC28546f valueOf(String str) {
        return (EnumC28546f) Enum.valueOf(EnumC28546f.class, str);
    }

    public static EnumC28546f[] values() {
        return (EnumC28546f[]) f105988m.clone();
    }
}
