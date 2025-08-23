package kv0;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import np3.InterfaceC55851c;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: PageProductLine.kt */
@Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\f\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\f¨\u0006\r"}, m122960d2 = {"Lkv0/f;", "", "<init>", "(Ljava/lang/String;I)V", "d", "e", PhoneLaunchActivity.TAG, "g", "h", "i", "j", "k", "l", "checkout_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: kv0.f */
/* loaded from: classes16.dex */
public final class EnumC42190f {

    /* renamed from: d */
    @InterfaceC55851c("Lodging")
    public static final EnumC42190f f167346d = new EnumC42190f("Lodging", 0);

    /* renamed from: e */
    @InterfaceC55851c("Flight")
    public static final EnumC42190f f167347e = new EnumC42190f("Flight", 1);

    /* renamed from: f */
    @InterfaceC55851c("Car")
    public static final EnumC42190f f167348f = new EnumC42190f("Car", 2);

    /* renamed from: g */
    @InterfaceC55851c("Cruise")
    public static final EnumC42190f f167349g = new EnumC42190f("Cruise", 3);

    /* renamed from: h */
    @InterfaceC55851c("Activity")
    public static final EnumC42190f f167350h = new EnumC42190f("Activity", 4);

    /* renamed from: i */
    @InterfaceC55851c("Ground Transportation")
    public static final EnumC42190f f167351i = new EnumC42190f("GroundTransportation", 5);

    /* renamed from: j */
    @InterfaceC55851c("Package")
    public static final EnumC42190f f167352j = new EnumC42190f("Package", 6);

    /* renamed from: k */
    @InterfaceC55851c("Insurance")
    public static final EnumC42190f f167353k = new EnumC42190f("Insurance", 7);

    /* renamed from: l */
    @InterfaceC55851c("Rail")
    public static final EnumC42190f f167354l = new EnumC42190f("Rail", 8);

    /* renamed from: m */
    public static final /* synthetic */ EnumC42190f[] f167355m;

    /* renamed from: n */
    public static final /* synthetic */ EnumEntries f167356n;

    static {
        EnumC42190f[] enumC42190fArrM132887a = m132887a();
        f167355m = enumC42190fArrM132887a;
        f167356n = EnumEntriesKt.m123683a(enumC42190fArrM132887a);
    }

    public EnumC42190f(String str, int i14) {
    }

    /* renamed from: a */
    public static final /* synthetic */ EnumC42190f[] m132887a() {
        return new EnumC42190f[]{f167346d, f167347e, f167348f, f167349g, f167350h, f167351i, f167352j, f167353k, f167354l};
    }

    public static EnumC42190f valueOf(String str) {
        return (EnumC42190f) Enum.valueOf(EnumC42190f.class, str);
    }

    public static EnumC42190f[] values() {
        return (EnumC42190f[]) f167355m.clone();
    }
}
