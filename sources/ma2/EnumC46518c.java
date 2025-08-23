package ma2;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.bookings.reviews.ReviewsScreenConstantsKt;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: PostPurchaseSignals.kt */
@Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0006\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006¨\u0006\u0007"}, m122960d2 = {"Lma2/c;", "", "<init>", "(Ljava/lang/String;I)V", "d", "e", PhoneLaunchActivity.TAG, "insurtech_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: ma2.c */
/* loaded from: classes19.dex */
public final class EnumC46518c {

    /* renamed from: d */
    public static final EnumC46518c f186598d = new EnumC46518c("LOADING", 0);

    /* renamed from: e */
    public static final EnumC46518c f186599e = new EnumC46518c(ReviewsScreenConstantsKt.OFFER_MESSAGE_THEME_SUCCESS, 1);

    /* renamed from: f */
    public static final EnumC46518c f186600f = new EnumC46518c("FAILURE", 2);

    /* renamed from: g */
    public static final /* synthetic */ EnumC46518c[] f186601g;

    /* renamed from: h */
    public static final /* synthetic */ EnumEntries f186602h;

    static {
        EnumC46518c[] enumC46518cArrM146533a = m146533a();
        f186601g = enumC46518cArrM146533a;
        f186602h = EnumEntriesKt.m123683a(enumC46518cArrM146533a);
    }

    public EnumC46518c(String str, int i14) {
    }

    /* renamed from: a */
    public static final /* synthetic */ EnumC46518c[] m146533a() {
        return new EnumC46518c[]{f186598d, f186599e, f186600f};
    }

    public static EnumC46518c valueOf(String str) {
        return (EnumC46518c) Enum.valueOf(EnumC46518c.class, str);
    }

    public static EnumC46518c[] values() {
        return (EnumC46518c[]) f186601g.clone();
    }
}
