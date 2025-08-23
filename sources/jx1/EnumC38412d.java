package jx1;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.bookings.reviews.ReviewsScreenConstantsKt;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: FullScreenComponentState.kt */
@Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0006\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006¨\u0006\u0007"}, m122960d2 = {"Ljx1/d;", "", "<init>", "(Ljava/lang/String;I)V", "d", "e", PhoneLaunchActivity.TAG, "deal-discovery_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: jx1.d */
/* loaded from: classes18.dex */
public final class EnumC38412d {

    /* renamed from: d */
    public static final EnumC38412d f148313d = new EnumC38412d("TRAVELER_SELECTOR", 0);

    /* renamed from: e */
    public static final EnumC38412d f148314e = new EnumC38412d("TYPEAHEAD", 1);

    /* renamed from: f */
    public static final EnumC38412d f148315f = new EnumC38412d(ReviewsScreenConstantsKt.DEFAULT_HOTEL_GALLERY_CODE, 2);

    /* renamed from: g */
    public static final /* synthetic */ EnumC38412d[] f148316g;

    /* renamed from: h */
    public static final /* synthetic */ EnumEntries f148317h;

    static {
        EnumC38412d[] enumC38412dArrM114913a = m114913a();
        f148316g = enumC38412dArrM114913a;
        f148317h = EnumEntriesKt.m123683a(enumC38412dArrM114913a);
    }

    public EnumC38412d(String str, int i14) {
    }

    /* renamed from: a */
    public static final /* synthetic */ EnumC38412d[] m114913a() {
        return new EnumC38412d[]{f148313d, f148314e, f148315f};
    }

    public static EnumC38412d valueOf(String str) {
        return (EnumC38412d) Enum.valueOf(EnumC38412d.class, str);
    }

    public static EnumC38412d[] values() {
        return (EnumC38412d[]) f148316g.clone();
    }
}
