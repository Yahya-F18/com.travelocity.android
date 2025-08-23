package e53;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.flights.results.oneKeyLoyalty.presentation.view.OneKeyLoyaltyFragment;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: EGLayoutTheme.kt */
@Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0006\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006¨\u0006\u0007"}, m122960d2 = {"Le53/c;", "", "<init>", "(Ljava/lang/String;I)V", "d", "e", PhoneLaunchActivity.TAG, "egcomponents_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: e53.c */
/* loaded from: classes3.dex */
public final class EnumC24123c {

    /* renamed from: d */
    public static final EnumC24123c f85171d = new EnumC24123c(OneKeyLoyaltyFragment.DEFAULT, 0);

    /* renamed from: e */
    public static final EnumC24123c f85172e = new EnumC24123c("ADAPTIVE", 1);

    /* renamed from: f */
    public static final EnumC24123c f85173f = new EnumC24123c("UNKNOWN", 2);

    /* renamed from: g */
    public static final /* synthetic */ EnumC24123c[] f85174g;

    /* renamed from: h */
    public static final /* synthetic */ EnumEntries f85175h;

    static {
        EnumC24123c[] enumC24123cArrM71046a = m71046a();
        f85174g = enumC24123cArrM71046a;
        f85175h = EnumEntriesKt.m123683a(enumC24123cArrM71046a);
    }

    public EnumC24123c(String str, int i14) {
    }

    /* renamed from: a */
    public static final /* synthetic */ EnumC24123c[] m71046a() {
        return new EnumC24123c[]{f85171d, f85172e, f85173f};
    }

    public static EnumC24123c valueOf(String str) {
        return (EnumC24123c) Enum.valueOf(EnumC24123c.class, str);
    }

    public static EnumC24123c[] values() {
        return (EnumC24123c[]) f85174g.clone();
    }
}
