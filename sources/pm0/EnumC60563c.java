package pm0;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import np3.InterfaceC55851c;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: PageProductLine.kt */
@Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\f\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\f¨\u0006\r"}, m122960d2 = {"Lpm0/c;", "", "<init>", "(Ljava/lang/String;I)V", "d", "e", PhoneLaunchActivity.TAG, "g", "h", "i", "j", "k", "l", "flights_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: pm0.c */
/* loaded from: classes16.dex */
public final class EnumC60563c {

    /* renamed from: d */
    @InterfaceC55851c("Lodging")
    public static final EnumC60563c f240759d = new EnumC60563c("Lodging", 0);

    /* renamed from: e */
    @InterfaceC55851c("Flight")
    public static final EnumC60563c f240760e = new EnumC60563c("Flight", 1);

    /* renamed from: f */
    @InterfaceC55851c("Car")
    public static final EnumC60563c f240761f = new EnumC60563c("Car", 2);

    /* renamed from: g */
    @InterfaceC55851c("Cruise")
    public static final EnumC60563c f240762g = new EnumC60563c("Cruise", 3);

    /* renamed from: h */
    @InterfaceC55851c("Activity")
    public static final EnumC60563c f240763h = new EnumC60563c("Activity", 4);

    /* renamed from: i */
    @InterfaceC55851c("Ground Transportation")
    public static final EnumC60563c f240764i = new EnumC60563c("GroundTransportation", 5);

    /* renamed from: j */
    @InterfaceC55851c("Package")
    public static final EnumC60563c f240765j = new EnumC60563c("Package", 6);

    /* renamed from: k */
    @InterfaceC55851c("Insurance")
    public static final EnumC60563c f240766k = new EnumC60563c("Insurance", 7);

    /* renamed from: l */
    @InterfaceC55851c("Rail")
    public static final EnumC60563c f240767l = new EnumC60563c("Rail", 8);

    /* renamed from: m */
    public static final /* synthetic */ EnumC60563c[] f240768m;

    /* renamed from: n */
    public static final /* synthetic */ EnumEntries f240769n;

    static {
        EnumC60563c[] enumC60563cArrM189150a = m189150a();
        f240768m = enumC60563cArrM189150a;
        f240769n = EnumEntriesKt.m123683a(enumC60563cArrM189150a);
    }

    public EnumC60563c(String str, int i14) {
    }

    /* renamed from: a */
    public static final /* synthetic */ EnumC60563c[] m189150a() {
        return new EnumC60563c[]{f240759d, f240760e, f240761f, f240762g, f240763h, f240764i, f240765j, f240766k, f240767l};
    }

    public static EnumC60563c valueOf(String str) {
        return (EnumC60563c) Enum.valueOf(EnumC60563c.class, str);
    }

    public static EnumC60563c[] values() {
        return (EnumC60563c[]) f240768m.clone();
    }
}
