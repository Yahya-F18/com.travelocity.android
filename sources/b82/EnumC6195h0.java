package b82;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.flights.results.oneKeyLoyalty.presentation.view.OneKeyLoyaltyFragment;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: ODPSProvider.kt */
@Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0006\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006¨\u0006\u0007"}, m122960d2 = {"Lb82/h0;", "", "<init>", "(Ljava/lang/String;I)V", "d", "e", PhoneLaunchActivity.TAG, "identity_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: b82.h0 */
/* loaded from: classes19.dex */
public final class EnumC6195h0 {

    /* renamed from: d */
    public static final EnumC6195h0 f32374d = new EnumC6195h0("SOCIAL", 0);

    /* renamed from: e */
    public static final EnumC6195h0 f32375e = new EnumC6195h0("CREDENTIALS", 1);

    /* renamed from: f */
    public static final EnumC6195h0 f32376f = new EnumC6195h0(OneKeyLoyaltyFragment.DEFAULT, 2);

    /* renamed from: g */
    public static final /* synthetic */ EnumC6195h0[] f32377g;

    /* renamed from: h */
    public static final /* synthetic */ EnumEntries f32378h;

    static {
        EnumC6195h0[] enumC6195h0ArrM27378a = m27378a();
        f32377g = enumC6195h0ArrM27378a;
        f32378h = EnumEntriesKt.m123683a(enumC6195h0ArrM27378a);
    }

    public EnumC6195h0(String str, int i14) {
    }

    /* renamed from: a */
    public static final /* synthetic */ EnumC6195h0[] m27378a() {
        return new EnumC6195h0[]{f32374d, f32375e, f32376f};
    }

    public static EnumC6195h0 valueOf(String str) {
        return (EnumC6195h0) Enum.valueOf(EnumC6195h0.class, str);
    }

    public static EnumC6195h0[] values() {
        return (EnumC6195h0[]) f32377g.clone();
    }
}
