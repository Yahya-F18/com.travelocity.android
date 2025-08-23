package ah1;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.flights.results.oneKeyLoyalty.presentation.view.OneKeyLoyaltyFragment;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: BatchingConfig.kt */
@Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0006\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006¨\u0006\u0007"}, m122960d2 = {"Lah1/c;", "", "<init>", "(Ljava/lang/String;I)V", "d", "e", PhoneLaunchActivity.TAG, "choreography_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: ah1.c */
/* loaded from: classes14.dex */
public final class EnumC0860c {

    /* renamed from: d */
    public static final EnumC0860c f4215d = new EnumC0860c("INITIAL_BATCH_ONLY", 0);

    /* renamed from: e */
    public static final EnumC0860c f4216e = new EnumC0860c("ALWAYS_BATCH", 1);

    /* renamed from: f */
    public static final EnumC0860c f4217f = new EnumC0860c(OneKeyLoyaltyFragment.DEFAULT, 2);

    /* renamed from: g */
    public static final /* synthetic */ EnumC0860c[] f4218g;

    /* renamed from: h */
    public static final /* synthetic */ EnumEntries f4219h;

    static {
        EnumC0860c[] enumC0860cArrM2720a = m2720a();
        f4218g = enumC0860cArrM2720a;
        f4219h = EnumEntriesKt.m123683a(enumC0860cArrM2720a);
    }

    public EnumC0860c(String str, int i14) {
    }

    /* renamed from: a */
    public static final /* synthetic */ EnumC0860c[] m2720a() {
        return new EnumC0860c[]{f4215d, f4216e, f4217f};
    }

    public static EnumC0860c valueOf(String str) {
        return (EnumC0860c) Enum.valueOf(EnumC0860c.class, str);
    }

    public static EnumC0860c[] values() {
        return (EnumC0860c[]) f4218g.clone();
    }
}
