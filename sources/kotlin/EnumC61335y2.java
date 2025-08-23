package kotlin;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.bookings.reviews.ReviewsScreenConstantsKt;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: TravelerProfileAvatarFormData.kt */
@Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0006\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006¨\u0006\u0007"}, m122960d2 = {"Lpw1/y2;", "", "<init>", "(Ljava/lang/String;I)V", "d", "e", PhoneLaunchActivity.TAG, "customer-profile_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: pw1.y2 */
/* loaded from: classes18.dex */
public final class EnumC61335y2 {

    /* renamed from: d */
    public static final EnumC61335y2 f243909d = new EnumC61335y2("LOADING", 0);

    /* renamed from: e */
    public static final EnumC61335y2 f243910e = new EnumC61335y2(ReviewsScreenConstantsKt.OFFER_MESSAGE_THEME_SUCCESS, 1);

    /* renamed from: f */
    public static final EnumC61335y2 f243911f = new EnumC61335y2("FAILURE", 2);

    /* renamed from: g */
    public static final /* synthetic */ EnumC61335y2[] f243912g;

    /* renamed from: h */
    public static final /* synthetic */ EnumEntries f243913h;

    static {
        EnumC61335y2[] enumC61335y2ArrM191581a = m191581a();
        f243912g = enumC61335y2ArrM191581a;
        f243913h = EnumEntriesKt.m123683a(enumC61335y2ArrM191581a);
    }

    public EnumC61335y2(String str, int i14) {
    }

    /* renamed from: a */
    public static final /* synthetic */ EnumC61335y2[] m191581a() {
        return new EnumC61335y2[]{f243909d, f243910e, f243911f};
    }

    public static EnumC61335y2 valueOf(String str) {
        return (EnumC61335y2) Enum.valueOf(EnumC61335y2.class, str);
    }

    public static EnumC61335y2[] values() {
        return (EnumC61335y2[]) f243912g.clone();
    }
}
