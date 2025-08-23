package k81;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import np3.InterfaceC55851c;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: ProductLine.kt */
@Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\f\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\f¨\u0006\r"}, m122960d2 = {"Lk81/h;", "", "<init>", "(Ljava/lang/String;I)V", "d", "e", PhoneLaunchActivity.TAG, "g", "h", "i", "j", "k", "l", "discovery_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: k81.h */
/* loaded from: classes16.dex */
public final class EnumC38869h {

    /* renamed from: d */
    @InterfaceC55851c("Lodging")
    public static final EnumC38869h f150551d = new EnumC38869h("Lodging", 0);

    /* renamed from: e */
    @InterfaceC55851c("Flight")
    public static final EnumC38869h f150552e = new EnumC38869h("Flight", 1);

    /* renamed from: f */
    @InterfaceC55851c("Car")
    public static final EnumC38869h f150553f = new EnumC38869h("Car", 2);

    /* renamed from: g */
    @InterfaceC55851c("Cruise")
    public static final EnumC38869h f150554g = new EnumC38869h("Cruise", 3);

    /* renamed from: h */
    @InterfaceC55851c("Activity")
    public static final EnumC38869h f150555h = new EnumC38869h("Activity", 4);

    /* renamed from: i */
    @InterfaceC55851c("Ground Transportation")
    public static final EnumC38869h f150556i = new EnumC38869h("GroundTransportation", 5);

    /* renamed from: j */
    @InterfaceC55851c("Package")
    public static final EnumC38869h f150557j = new EnumC38869h("Package", 6);

    /* renamed from: k */
    @InterfaceC55851c("Insurance")
    public static final EnumC38869h f150558k = new EnumC38869h("Insurance", 7);

    /* renamed from: l */
    @InterfaceC55851c("Rail")
    public static final EnumC38869h f150559l = new EnumC38869h("Rail", 8);

    /* renamed from: m */
    public static final /* synthetic */ EnumC38869h[] f150560m;

    /* renamed from: n */
    public static final /* synthetic */ EnumEntries f150561n;

    static {
        EnumC38869h[] enumC38869hArrM116126a = m116126a();
        f150560m = enumC38869hArrM116126a;
        f150561n = EnumEntriesKt.m123683a(enumC38869hArrM116126a);
    }

    public EnumC38869h(String str, int i14) {
    }

    /* renamed from: a */
    public static final /* synthetic */ EnumC38869h[] m116126a() {
        return new EnumC38869h[]{f150551d, f150552e, f150553f, f150554g, f150555h, f150556i, f150557j, f150558k, f150559l};
    }

    public static EnumC38869h valueOf(String str) {
        return (EnumC38869h) Enum.valueOf(EnumC38869h.class, str);
    }

    public static EnumC38869h[] values() {
        return (EnumC38869h[]) f150560m.clone();
    }
}
