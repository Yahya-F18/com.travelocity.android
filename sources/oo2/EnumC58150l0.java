package oo2;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.bookings.reviews.ReviewsScreenConstantsKt;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: CarsSearchForm.kt */
@Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0007\b\u0080\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007¨\u0006\b"}, m122960d2 = {"Loo2/l0;", "", "<init>", "(Ljava/lang/String;I)V", "d", "e", PhoneLaunchActivity.TAG, "g", "search-tools_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: oo2.l0 */
/* loaded from: classes2.dex */
public final class EnumC58150l0 {

    /* renamed from: d */
    public static final EnumC58150l0 f231289d = new EnumC58150l0("PICKUP_TYPEAHEAD", 0);

    /* renamed from: e */
    public static final EnumC58150l0 f231290e = new EnumC58150l0("DROPOFF_TYPEAHEAD", 1);

    /* renamed from: f */
    public static final EnumC58150l0 f231291f = new EnumC58150l0("DATESELECTOR", 2);

    /* renamed from: g */
    public static final EnumC58150l0 f231292g = new EnumC58150l0(ReviewsScreenConstantsKt.DEFAULT_HOTEL_GALLERY_CODE, 3);

    /* renamed from: h */
    public static final /* synthetic */ EnumC58150l0[] f231293h;

    /* renamed from: i */
    public static final /* synthetic */ EnumEntries f231294i;

    static {
        EnumC58150l0[] enumC58150l0ArrM181947a = m181947a();
        f231293h = enumC58150l0ArrM181947a;
        f231294i = EnumEntriesKt.m123683a(enumC58150l0ArrM181947a);
    }

    public EnumC58150l0(String str, int i14) {
    }

    /* renamed from: a */
    public static final /* synthetic */ EnumC58150l0[] m181947a() {
        return new EnumC58150l0[]{f231289d, f231290e, f231291f, f231292g};
    }

    public static EnumC58150l0 valueOf(String str) {
        return (EnumC58150l0) Enum.valueOf(EnumC58150l0.class, str);
    }

    public static EnumC58150l0[] values() {
        return (EnumC58150l0[]) f231293h.clone();
    }
}
