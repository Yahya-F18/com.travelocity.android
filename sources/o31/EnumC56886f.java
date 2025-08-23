package o31;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import np3.InterfaceC55851c;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: PageProductLine.kt */
@Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\f\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\f¨\u0006\r"}, m122960d2 = {"Lo31/f;", "", "<init>", "(Ljava/lang/String;I)V", "d", "e", PhoneLaunchActivity.TAG, "g", "h", "i", "j", "k", "l", "common_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: o31.f */
/* loaded from: classes16.dex */
public final class EnumC56886f {

    /* renamed from: d */
    @InterfaceC55851c("Lodging")
    public static final EnumC56886f f225437d = new EnumC56886f("Lodging", 0);

    /* renamed from: e */
    @InterfaceC55851c("Flight")
    public static final EnumC56886f f225438e = new EnumC56886f("Flight", 1);

    /* renamed from: f */
    @InterfaceC55851c("Car")
    public static final EnumC56886f f225439f = new EnumC56886f("Car", 2);

    /* renamed from: g */
    @InterfaceC55851c("Cruise")
    public static final EnumC56886f f225440g = new EnumC56886f("Cruise", 3);

    /* renamed from: h */
    @InterfaceC55851c("Activity")
    public static final EnumC56886f f225441h = new EnumC56886f("Activity", 4);

    /* renamed from: i */
    @InterfaceC55851c("Ground Transportation")
    public static final EnumC56886f f225442i = new EnumC56886f("GroundTransportation", 5);

    /* renamed from: j */
    @InterfaceC55851c("Package")
    public static final EnumC56886f f225443j = new EnumC56886f("Package", 6);

    /* renamed from: k */
    @InterfaceC55851c("Insurance")
    public static final EnumC56886f f225444k = new EnumC56886f("Insurance", 7);

    /* renamed from: l */
    @InterfaceC55851c("Rail")
    public static final EnumC56886f f225445l = new EnumC56886f("Rail", 8);

    /* renamed from: m */
    public static final /* synthetic */ EnumC56886f[] f225446m;

    /* renamed from: n */
    public static final /* synthetic */ EnumEntries f225447n;

    static {
        EnumC56886f[] enumC56886fArrM177426a = m177426a();
        f225446m = enumC56886fArrM177426a;
        f225447n = EnumEntriesKt.m123683a(enumC56886fArrM177426a);
    }

    public EnumC56886f(String str, int i14) {
    }

    /* renamed from: a */
    public static final /* synthetic */ EnumC56886f[] m177426a() {
        return new EnumC56886f[]{f225437d, f225438e, f225439f, f225440g, f225441h, f225442i, f225443j, f225444k, f225445l};
    }

    public static EnumC56886f valueOf(String str) {
        return (EnumC56886f) Enum.valueOf(EnumC56886f.class, str);
    }

    public static EnumC56886f[] values() {
        return (EnumC56886f[]) f225446m.clone();
    }
}
