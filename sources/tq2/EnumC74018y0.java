package tq2;

import com.expedia.bookings.reviews.ReviewsScreenConstantsKt;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: ShoppingCompareQuery.kt */
@Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005¨\u0006\u0006"}, m122960d2 = {"Ltq2/y0;", "", "<init>", "(Ljava/lang/String;I)V", "d", "e", "shopping-compare_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: tq2.y0 */
/* loaded from: classes2.dex */
public final class EnumC74018y0 {

    /* renamed from: d */
    public static final EnumC74018y0 f299055d = new EnumC74018y0("ERROR", 0);

    /* renamed from: e */
    public static final EnumC74018y0 f299056e = new EnumC74018y0(ReviewsScreenConstantsKt.OFFER_MESSAGE_THEME_SUCCESS, 1);

    /* renamed from: f */
    public static final /* synthetic */ EnumC74018y0[] f299057f;

    /* renamed from: g */
    public static final /* synthetic */ EnumEntries f299058g;

    static {
        EnumC74018y0[] enumC74018y0ArrM233392a = m233392a();
        f299057f = enumC74018y0ArrM233392a;
        f299058g = EnumEntriesKt.m123683a(enumC74018y0ArrM233392a);
    }

    public EnumC74018y0(String str, int i14) {
    }

    /* renamed from: a */
    public static final /* synthetic */ EnumC74018y0[] m233392a() {
        return new EnumC74018y0[]{f299055d, f299056e};
    }

    public static EnumC74018y0 valueOf(String str) {
        return (EnumC74018y0) Enum.valueOf(EnumC74018y0.class, str);
    }

    public static EnumC74018y0[] values() {
        return (EnumC74018y0[]) f299057f.clone();
    }
}
