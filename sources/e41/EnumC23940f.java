package e41;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import np3.InterfaceC55851c;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: PageProductLine.kt */
@Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\f\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\f¨\u0006\r"}, m122960d2 = {"Le41/f;", "", "<init>", "(Ljava/lang/String;I)V", "d", "e", PhoneLaunchActivity.TAG, "g", "h", "i", "j", "k", "l", "common_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: e41.f */
/* loaded from: classes16.dex */
public final class EnumC23940f {

    /* renamed from: d */
    @InterfaceC55851c("Lodging")
    public static final EnumC23940f f84124d = new EnumC23940f("Lodging", 0);

    /* renamed from: e */
    @InterfaceC55851c("Flight")
    public static final EnumC23940f f84125e = new EnumC23940f("Flight", 1);

    /* renamed from: f */
    @InterfaceC55851c("Car")
    public static final EnumC23940f f84126f = new EnumC23940f("Car", 2);

    /* renamed from: g */
    @InterfaceC55851c("Cruise")
    public static final EnumC23940f f84127g = new EnumC23940f("Cruise", 3);

    /* renamed from: h */
    @InterfaceC55851c("Activity")
    public static final EnumC23940f f84128h = new EnumC23940f("Activity", 4);

    /* renamed from: i */
    @InterfaceC55851c("Ground Transportation")
    public static final EnumC23940f f84129i = new EnumC23940f("GroundTransportation", 5);

    /* renamed from: j */
    @InterfaceC55851c("Package")
    public static final EnumC23940f f84130j = new EnumC23940f("Package", 6);

    /* renamed from: k */
    @InterfaceC55851c("Insurance")
    public static final EnumC23940f f84131k = new EnumC23940f("Insurance", 7);

    /* renamed from: l */
    @InterfaceC55851c("Rail")
    public static final EnumC23940f f84132l = new EnumC23940f("Rail", 8);

    /* renamed from: m */
    public static final /* synthetic */ EnumC23940f[] f84133m;

    /* renamed from: n */
    public static final /* synthetic */ EnumEntries f84134n;

    static {
        EnumC23940f[] enumC23940fArrM70413a = m70413a();
        f84133m = enumC23940fArrM70413a;
        f84134n = EnumEntriesKt.m123683a(enumC23940fArrM70413a);
    }

    public EnumC23940f(String str, int i14) {
    }

    /* renamed from: a */
    public static final /* synthetic */ EnumC23940f[] m70413a() {
        return new EnumC23940f[]{f84124d, f84125e, f84126f, f84127g, f84128h, f84129i, f84130j, f84131k, f84132l};
    }

    public static EnumC23940f valueOf(String str) {
        return (EnumC23940f) Enum.valueOf(EnumC23940f.class, str);
    }

    public static EnumC23940f[] values() {
        return (EnumC23940f[]) f84133m.clone();
    }
}
