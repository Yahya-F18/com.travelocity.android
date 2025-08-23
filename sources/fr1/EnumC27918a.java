package fr1;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.bookings.reviews.ReviewsScreenConstantsKt;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: PlaceOfInterestUtils.kt */
@Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0007\b\u0080\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007¨\u0006\b"}, m122960d2 = {"Lfr1/a;", "", "<init>", "(Ljava/lang/String;I)V", "d", "e", PhoneLaunchActivity.TAG, "g", "common_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: fr1.a */
/* loaded from: classes18.dex */
public final class EnumC27918a {

    /* renamed from: d */
    public static final EnumC27918a f103349d = new EnumC27918a("NAME", 0);

    /* renamed from: e */
    public static final EnumC27918a f103350e = new EnumC27918a("TYPE_AND_PRICE", 1);

    /* renamed from: f */
    public static final EnumC27918a f103351f = new EnumC27918a("RATING", 2);

    /* renamed from: g */
    public static final EnumC27918a f103352g = new EnumC27918a(ReviewsScreenConstantsKt.DEFAULT_HOTEL_GALLERY_CODE, 3);

    /* renamed from: h */
    public static final /* synthetic */ EnumC27918a[] f103353h;

    /* renamed from: i */
    public static final /* synthetic */ EnumEntries f103354i;

    static {
        EnumC27918a[] enumC27918aArrM83112a = m83112a();
        f103353h = enumC27918aArrM83112a;
        f103354i = EnumEntriesKt.m123683a(enumC27918aArrM83112a);
    }

    public EnumC27918a(String str, int i14) {
    }

    /* renamed from: a */
    public static final /* synthetic */ EnumC27918a[] m83112a() {
        return new EnumC27918a[]{f103349d, f103350e, f103351f, f103352g};
    }

    public static EnumC27918a valueOf(String str) {
        return (EnumC27918a) Enum.valueOf(EnumC27918a.class, str);
    }

    public static EnumC27918a[] values() {
        return (EnumC27918a[]) f103353h.clone();
    }
}
