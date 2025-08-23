package t02;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: DiscoveryPrice.kt */
@Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0006\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006¨\u0006\u0007"}, m122960d2 = {"Lt02/m;", "", "<init>", "(Ljava/lang/String;I)V", "d", "e", PhoneLaunchActivity.TAG, "discovery_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: t02.m */
/* loaded from: classes19.dex */
public final class EnumC71285m {

    /* renamed from: d */
    public static final EnumC71285m f285597d = new EnumC71285m("DISCOVERY", 0);

    /* renamed from: e */
    public static final EnumC71285m f285598e = new EnumC71285m("SHARED_UI_PRICE", 1);

    /* renamed from: f */
    public static final EnumC71285m f285599f = new EnumC71285m("TNL_BASED", 2);

    /* renamed from: g */
    public static final /* synthetic */ EnumC71285m[] f285600g;

    /* renamed from: h */
    public static final /* synthetic */ EnumEntries f285601h;

    static {
        EnumC71285m[] enumC71285mArrM222957a = m222957a();
        f285600g = enumC71285mArrM222957a;
        f285601h = EnumEntriesKt.m123683a(enumC71285mArrM222957a);
    }

    public EnumC71285m(String str, int i14) {
    }

    /* renamed from: a */
    public static final /* synthetic */ EnumC71285m[] m222957a() {
        return new EnumC71285m[]{f285597d, f285598e, f285599f};
    }

    public static EnumC71285m valueOf(String str) {
        return (EnumC71285m) Enum.valueOf(EnumC71285m.class, str);
    }

    public static EnumC71285m[] values() {
        return (EnumC71285m[]) f285600g.clone();
    }
}
