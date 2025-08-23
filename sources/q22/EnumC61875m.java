package q22;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: AncillaryCardData.kt */
@Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0006\b\u0080\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006¨\u0006\u0007"}, m122960d2 = {"Lq22/m;", "", "<init>", "(Ljava/lang/String;I)V", "d", "e", PhoneLaunchActivity.TAG, "flights_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: q22.m */
/* loaded from: classes19.dex */
public final class EnumC61875m {

    /* renamed from: d */
    public static final EnumC61875m f246038d = new EnumC61875m("EXPANDO_NONE", 0);

    /* renamed from: e */
    public static final EnumC61875m f246039e = new EnumC61875m("EXPANDO_SECTION", 1);

    /* renamed from: f */
    public static final EnumC61875m f246040f = new EnumC61875m("EXPANDO_SECTION_ITEM", 2);

    /* renamed from: g */
    public static final /* synthetic */ EnumC61875m[] f246041g;

    /* renamed from: h */
    public static final /* synthetic */ EnumEntries f246042h;

    static {
        EnumC61875m[] enumC61875mArrM193043a = m193043a();
        f246041g = enumC61875mArrM193043a;
        f246042h = EnumEntriesKt.m123683a(enumC61875mArrM193043a);
    }

    public EnumC61875m(String str, int i14) {
    }

    /* renamed from: a */
    public static final /* synthetic */ EnumC61875m[] m193043a() {
        return new EnumC61875m[]{f246038d, f246039e, f246040f};
    }

    public static EnumC61875m valueOf(String str) {
        return (EnumC61875m) Enum.valueOf(EnumC61875m.class, str);
    }

    public static EnumC61875m[] values() {
        return (EnumC61875m[]) f246041g.clone();
    }
}
