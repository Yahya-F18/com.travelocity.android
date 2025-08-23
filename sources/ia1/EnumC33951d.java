package ia1;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import np3.InterfaceC55851c;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: PageProductLine.kt */
@Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\f\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\f¨\u0006\r"}, m122960d2 = {"Lia1/d;", "", "<init>", "(Ljava/lang/String;I)V", "d", "e", PhoneLaunchActivity.TAG, "g", "h", "i", "j", "k", "l", "checkout_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: ia1.d */
/* loaded from: classes16.dex */
public final class EnumC33951d {

    /* renamed from: d */
    @InterfaceC55851c("Lodging")
    public static final EnumC33951d f128782d = new EnumC33951d("Lodging", 0);

    /* renamed from: e */
    @InterfaceC55851c("Flight")
    public static final EnumC33951d f128783e = new EnumC33951d("Flight", 1);

    /* renamed from: f */
    @InterfaceC55851c("Car")
    public static final EnumC33951d f128784f = new EnumC33951d("Car", 2);

    /* renamed from: g */
    @InterfaceC55851c("Cruise")
    public static final EnumC33951d f128785g = new EnumC33951d("Cruise", 3);

    /* renamed from: h */
    @InterfaceC55851c("Activity")
    public static final EnumC33951d f128786h = new EnumC33951d("Activity", 4);

    /* renamed from: i */
    @InterfaceC55851c("Ground Transportation")
    public static final EnumC33951d f128787i = new EnumC33951d("GroundTransportation", 5);

    /* renamed from: j */
    @InterfaceC55851c("Package")
    public static final EnumC33951d f128788j = new EnumC33951d("Package", 6);

    /* renamed from: k */
    @InterfaceC55851c("Insurance")
    public static final EnumC33951d f128789k = new EnumC33951d("Insurance", 7);

    /* renamed from: l */
    @InterfaceC55851c("Rail")
    public static final EnumC33951d f128790l = new EnumC33951d("Rail", 8);

    /* renamed from: m */
    public static final /* synthetic */ EnumC33951d[] f128791m;

    /* renamed from: n */
    public static final /* synthetic */ EnumEntries f128792n;

    static {
        EnumC33951d[] enumC33951dArrM101027a = m101027a();
        f128791m = enumC33951dArrM101027a;
        f128792n = EnumEntriesKt.m123683a(enumC33951dArrM101027a);
    }

    public EnumC33951d(String str, int i14) {
    }

    /* renamed from: a */
    public static final /* synthetic */ EnumC33951d[] m101027a() {
        return new EnumC33951d[]{f128782d, f128783e, f128784f, f128785g, f128786h, f128787i, f128788j, f128789k, f128790l};
    }

    public static EnumC33951d valueOf(String str) {
        return (EnumC33951d) Enum.valueOf(EnumC33951d.class, str);
    }

    public static EnumC33951d[] values() {
        return (EnumC33951d[]) f128791m.clone();
    }
}
