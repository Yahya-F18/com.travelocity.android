package vb1;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import np3.InterfaceC55851c;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: PageProductLine.kt */
@Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\f\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\f¨\u0006\r"}, m122960d2 = {"Lvb1/c;", "", "<init>", "(Ljava/lang/String;I)V", "d", "e", PhoneLaunchActivity.TAG, "g", "h", "i", "j", "k", "l", "destination_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: vb1.c */
/* loaded from: classes16.dex */
public final class EnumC77536c {

    /* renamed from: d */
    @InterfaceC55851c("Lodging")
    public static final EnumC77536c f316168d = new EnumC77536c("Lodging", 0);

    /* renamed from: e */
    @InterfaceC55851c("Flight")
    public static final EnumC77536c f316169e = new EnumC77536c("Flight", 1);

    /* renamed from: f */
    @InterfaceC55851c("Car")
    public static final EnumC77536c f316170f = new EnumC77536c("Car", 2);

    /* renamed from: g */
    @InterfaceC55851c("Cruise")
    public static final EnumC77536c f316171g = new EnumC77536c("Cruise", 3);

    /* renamed from: h */
    @InterfaceC55851c("Activity")
    public static final EnumC77536c f316172h = new EnumC77536c("Activity", 4);

    /* renamed from: i */
    @InterfaceC55851c("Ground Transportation")
    public static final EnumC77536c f316173i = new EnumC77536c("GroundTransportation", 5);

    /* renamed from: j */
    @InterfaceC55851c("Package")
    public static final EnumC77536c f316174j = new EnumC77536c("Package", 6);

    /* renamed from: k */
    @InterfaceC55851c("Insurance")
    public static final EnumC77536c f316175k = new EnumC77536c("Insurance", 7);

    /* renamed from: l */
    @InterfaceC55851c("Rail")
    public static final EnumC77536c f316176l = new EnumC77536c("Rail", 8);

    /* renamed from: m */
    public static final /* synthetic */ EnumC77536c[] f316177m;

    /* renamed from: n */
    public static final /* synthetic */ EnumEntries f316178n;

    static {
        EnumC77536c[] enumC77536cArrM243274a = m243274a();
        f316177m = enumC77536cArrM243274a;
        f316178n = EnumEntriesKt.m123683a(enumC77536cArrM243274a);
    }

    public EnumC77536c(String str, int i14) {
    }

    /* renamed from: a */
    public static final /* synthetic */ EnumC77536c[] m243274a() {
        return new EnumC77536c[]{f316168d, f316169e, f316170f, f316171g, f316172h, f316173i, f316174j, f316175k, f316176l};
    }

    public static EnumC77536c valueOf(String str) {
        return (EnumC77536c) Enum.valueOf(EnumC77536c.class, str);
    }

    public static EnumC77536c[] values() {
        return (EnumC77536c[]) f316177m.clone();
    }
}
