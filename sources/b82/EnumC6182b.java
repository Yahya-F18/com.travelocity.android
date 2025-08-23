package b82;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.flights.results.oneKeyLoyalty.presentation.view.OneKeyLoyaltyFragment;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: ODPSProviderImpl.kt */
@Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0006\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006¨\u0006\u0007"}, m122960d2 = {"Lb82/b;", "", "<init>", "(Ljava/lang/String;I)V", "d", "e", PhoneLaunchActivity.TAG, "identity_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: b82.b */
/* loaded from: classes19.dex */
public final class EnumC6182b {

    /* renamed from: d */
    public static final EnumC6182b f32353d = new EnumC6182b("PROCESS_ATO", 0);

    /* renamed from: e */
    public static final EnumC6182b f32354e = new EnumC6182b("INVOKE_CONTINUE_CLICK", 1);

    /* renamed from: f */
    public static final EnumC6182b f32355f = new EnumC6182b(OneKeyLoyaltyFragment.DEFAULT, 2);

    /* renamed from: g */
    public static final /* synthetic */ EnumC6182b[] f32356g;

    /* renamed from: h */
    public static final /* synthetic */ EnumEntries f32357h;

    static {
        EnumC6182b[] enumC6182bArrM27342a = m27342a();
        f32356g = enumC6182bArrM27342a;
        f32357h = EnumEntriesKt.m123683a(enumC6182bArrM27342a);
    }

    public EnumC6182b(String str, int i14) {
    }

    /* renamed from: a */
    public static final /* synthetic */ EnumC6182b[] m27342a() {
        return new EnumC6182b[]{f32353d, f32354e, f32355f};
    }

    public static EnumC6182b valueOf(String str) {
        return (EnumC6182b) Enum.valueOf(EnumC6182b.class, str);
    }

    public static EnumC6182b[] values() {
        return (EnumC6182b[]) f32356g.clone();
    }
}
