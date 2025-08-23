package qo2;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.bookings.reviews.ReviewsScreenConstantsKt;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: FlightSearchForm.kt */
@Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0007\b\u0080\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007¨\u0006\b"}, m122960d2 = {"Lqo2/f1;", "", "<init>", "(Ljava/lang/String;I)V", "d", "e", PhoneLaunchActivity.TAG, "g", "search-tools_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: qo2.f1 */
/* loaded from: classes2.dex */
public final class EnumC62792f1 {

    /* renamed from: d */
    public static final EnumC62792f1 f250483d = new EnumC62792f1("TYPEAHEAD", 0);

    /* renamed from: e */
    public static final EnumC62792f1 f250484e = new EnumC62792f1("DATESELECTOR", 1);

    /* renamed from: f */
    public static final EnumC62792f1 f250485f = new EnumC62792f1("TRAVELERSELECTOR", 2);

    /* renamed from: g */
    public static final EnumC62792f1 f250486g = new EnumC62792f1(ReviewsScreenConstantsKt.DEFAULT_HOTEL_GALLERY_CODE, 3);

    /* renamed from: h */
    public static final /* synthetic */ EnumC62792f1[] f250487h;

    /* renamed from: i */
    public static final /* synthetic */ EnumEntries f250488i;

    static {
        EnumC62792f1[] enumC62792f1ArrM195684a = m195684a();
        f250487h = enumC62792f1ArrM195684a;
        f250488i = EnumEntriesKt.m123683a(enumC62792f1ArrM195684a);
    }

    public EnumC62792f1(String str, int i14) {
    }

    /* renamed from: a */
    public static final /* synthetic */ EnumC62792f1[] m195684a() {
        return new EnumC62792f1[]{f250483d, f250484e, f250485f, f250486g};
    }

    public static EnumC62792f1 valueOf(String str) {
        return (EnumC62792f1) Enum.valueOf(EnumC62792f1.class, str);
    }

    public static EnumC62792f1[] values() {
        return (EnumC62792f1[]) f250487h.clone();
    }
}
