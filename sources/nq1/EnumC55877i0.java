package nq1;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.bookings.reviews.ReviewsScreenConstantsKt;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: ImageCarousel.kt */
@Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0006\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006¨\u0006\u0007"}, m122960d2 = {"Lnq1/i0;", "", "<init>", "(Ljava/lang/String;I)V", "d", "e", PhoneLaunchActivity.TAG, "lodging_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: nq1.i0 */
/* loaded from: classes18.dex */
public final class EnumC55877i0 {

    /* renamed from: d */
    public static final EnumC55877i0 f221619d = new EnumC55877i0(ReviewsScreenConstantsKt.DEFAULT_HOTEL_GALLERY_CODE, 0);

    /* renamed from: e */
    public static final EnumC55877i0 f221620e = new EnumC55877i0("DOTS", 1);

    /* renamed from: f */
    public static final EnumC55877i0 f221621f = new EnumC55877i0("LINES", 2);

    /* renamed from: g */
    public static final /* synthetic */ EnumC55877i0[] f221622g;

    /* renamed from: h */
    public static final /* synthetic */ EnumEntries f221623h;

    static {
        EnumC55877i0[] enumC55877i0ArrM174318a = m174318a();
        f221622g = enumC55877i0ArrM174318a;
        f221623h = EnumEntriesKt.m123683a(enumC55877i0ArrM174318a);
    }

    public EnumC55877i0(String str, int i14) {
    }

    /* renamed from: a */
    public static final /* synthetic */ EnumC55877i0[] m174318a() {
        return new EnumC55877i0[]{f221619d, f221620e, f221621f};
    }

    public static EnumC55877i0 valueOf(String str) {
        return (EnumC55877i0) Enum.valueOf(EnumC55877i0.class, str);
    }

    public static EnumC55877i0[] values() {
        return (EnumC55877i0[]) f221622g.clone();
    }
}
