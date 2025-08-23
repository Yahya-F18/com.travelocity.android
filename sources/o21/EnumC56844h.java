package o21;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import np3.InterfaceC55851c;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: PageProductLine.kt */
@Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\f\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\f¨\u0006\r"}, m122960d2 = {"Lo21/h;", "", "<init>", "(Ljava/lang/String;I)V", "d", "e", PhoneLaunchActivity.TAG, "g", "h", "i", "j", "k", "l", "common_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: o21.h */
/* loaded from: classes16.dex */
public final class EnumC56844h {

    /* renamed from: d */
    @InterfaceC55851c("Lodging")
    public static final EnumC56844h f225203d = new EnumC56844h("Lodging", 0);

    /* renamed from: e */
    @InterfaceC55851c("Flight")
    public static final EnumC56844h f225204e = new EnumC56844h("Flight", 1);

    /* renamed from: f */
    @InterfaceC55851c("Car")
    public static final EnumC56844h f225205f = new EnumC56844h("Car", 2);

    /* renamed from: g */
    @InterfaceC55851c("Cruise")
    public static final EnumC56844h f225206g = new EnumC56844h("Cruise", 3);

    /* renamed from: h */
    @InterfaceC55851c("Activity")
    public static final EnumC56844h f225207h = new EnumC56844h("Activity", 4);

    /* renamed from: i */
    @InterfaceC55851c("Ground Transportation")
    public static final EnumC56844h f225208i = new EnumC56844h("GroundTransportation", 5);

    /* renamed from: j */
    @InterfaceC55851c("Package")
    public static final EnumC56844h f225209j = new EnumC56844h("Package", 6);

    /* renamed from: k */
    @InterfaceC55851c("Insurance")
    public static final EnumC56844h f225210k = new EnumC56844h("Insurance", 7);

    /* renamed from: l */
    @InterfaceC55851c("Rail")
    public static final EnumC56844h f225211l = new EnumC56844h("Rail", 8);

    /* renamed from: m */
    public static final /* synthetic */ EnumC56844h[] f225212m;

    /* renamed from: n */
    public static final /* synthetic */ EnumEntries f225213n;

    static {
        EnumC56844h[] enumC56844hArrM177270a = m177270a();
        f225212m = enumC56844hArrM177270a;
        f225213n = EnumEntriesKt.m123683a(enumC56844hArrM177270a);
    }

    public EnumC56844h(String str, int i14) {
    }

    /* renamed from: a */
    public static final /* synthetic */ EnumC56844h[] m177270a() {
        return new EnumC56844h[]{f225203d, f225204e, f225205f, f225206g, f225207h, f225208i, f225209j, f225210k, f225211l};
    }

    public static EnumC56844h valueOf(String str) {
        return (EnumC56844h) Enum.valueOf(EnumC56844h.class, str);
    }

    public static EnumC56844h[] values() {
        return (EnumC56844h[]) f225212m.clone();
    }
}
