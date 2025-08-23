package jq1;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.bookings.reviews.ReviewsScreenConstantsKt;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: EgdsCarouselWithCustomOverlay.kt */
@Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\b\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\b¨\u0006\t"}, m122960d2 = {"Ljq1/k;", "", "<init>", "(Ljava/lang/String;I)V", "d", "e", PhoneLaunchActivity.TAG, "g", "h", "common_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: jq1.k */
/* loaded from: classes18.dex */
public final class EnumC37810k {

    /* renamed from: d */
    public static final EnumC37810k f145259d = new EnumC37810k("LEFT", 0);

    /* renamed from: e */
    public static final EnumC37810k f145260e = new EnumC37810k("RIGHT", 1);

    /* renamed from: f */
    public static final EnumC37810k f145261f = new EnumC37810k("FORWARD", 2);

    /* renamed from: g */
    public static final EnumC37810k f145262g = new EnumC37810k("BACKWARD", 3);

    /* renamed from: h */
    public static final EnumC37810k f145263h = new EnumC37810k(ReviewsScreenConstantsKt.DEFAULT_HOTEL_GALLERY_CODE, 4);

    /* renamed from: i */
    public static final /* synthetic */ EnumC37810k[] f145264i;

    /* renamed from: j */
    public static final /* synthetic */ EnumEntries f145265j;

    static {
        EnumC37810k[] enumC37810kArrM113218a = m113218a();
        f145264i = enumC37810kArrM113218a;
        f145265j = EnumEntriesKt.m123683a(enumC37810kArrM113218a);
    }

    public EnumC37810k(String str, int i14) {
    }

    /* renamed from: a */
    public static final /* synthetic */ EnumC37810k[] m113218a() {
        return new EnumC37810k[]{f145259d, f145260e, f145261f, f145262g, f145263h};
    }

    public static EnumC37810k valueOf(String str) {
        return (EnumC37810k) Enum.valueOf(EnumC37810k.class, str);
    }

    public static EnumC37810k[] values() {
        return (EnumC37810k[]) f145264i.clone();
    }
}
