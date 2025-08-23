package vb3;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.bookings.utils.Constants;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import org.jetbrains.annotations.NotNull;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: EGDSBadgeType.kt */
@Metadata(m122959d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0018\u0002\n\u0002\b\u0012\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\b\u0010\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010j\u0002\b\u0011j\u0002\b\u0012j\u0002\b\u0013¨\u0006\u0014"}, m122960d2 = {"Lvb3/e;", "", "Lvb3/c;", "theme", "<init>", "(Ljava/lang/String;ILvb3/c;)V", "d", "Lvb3/c;", "b", "()Lvb3/c;", "e", PhoneLaunchActivity.TAG, "g", "h", "i", "j", "k", "l", "m", "n", "core_travelocityRelease"}, m122961k = 1, m122962mv = {1, 9, 0}, m122964xi = 48)
/* renamed from: vb3.e */
/* loaded from: classes7.dex */
public final class EnumC77611e {

    /* renamed from: e */
    public static final EnumC77611e f316512e = new EnumC77611e("LoyaltyDealMember", 0, EnumC77609c.f316492x);

    /* renamed from: f */
    public static final EnumC77611e f316513f = new EnumC77611e("LoyaltyExtraHigh", 1, EnumC77609c.f316482n);

    /* renamed from: g */
    public static final EnumC77611e f316514g = new EnumC77611e("LoyaltyHigh", 2, EnumC77609c.f316483o);

    /* renamed from: h */
    public static final EnumC77611e f316515h = new EnumC77611e("LoyaltyMiddle", 3, EnumC77609c.f316484p);

    /* renamed from: i */
    public static final EnumC77611e f316516i = new EnumC77611e("LoyaltyLow", 4, EnumC77609c.f316485q);

    /* renamed from: j */
    public static final EnumC77611e f316517j = new EnumC77611e("GlobalLoyaltyExtraHigh", 5, EnumC77609c.f316486r);

    /* renamed from: k */
    public static final EnumC77611e f316518k = new EnumC77611e("GlobalLoyaltyHigh", 6, EnumC77609c.f316487s);

    /* renamed from: l */
    public static final EnumC77611e f316519l = new EnumC77611e("GlobalLoyaltyMiddle", 7, EnumC77609c.f316488t);

    /* renamed from: m */
    public static final EnumC77611e f316520m = new EnumC77611e("GlobalLoyaltyLow", 8, EnumC77609c.f316489u);

    /* renamed from: n */
    public static final EnumC77611e f316521n = new EnumC77611e(Constants.HOTEL_FILTER_VIP_VALUE, 9, EnumC77609c.f316490v);

    /* renamed from: o */
    public static final /* synthetic */ EnumC77611e[] f316522o;

    /* renamed from: p */
    public static final /* synthetic */ EnumEntries f316523p;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final EnumC77609c theme;

    static {
        EnumC77611e[] enumC77611eArrM243482a = m243482a();
        f316522o = enumC77611eArrM243482a;
        f316523p = EnumEntriesKt.m123683a(enumC77611eArrM243482a);
    }

    public EnumC77611e(String str, int i14, EnumC77609c enumC77609c) {
        this.theme = enumC77609c;
    }

    /* renamed from: a */
    public static final /* synthetic */ EnumC77611e[] m243482a() {
        return new EnumC77611e[]{f316512e, f316513f, f316514g, f316515h, f316516i, f316517j, f316518k, f316519l, f316520m, f316521n};
    }

    public static EnumC77611e valueOf(String str) {
        return (EnumC77611e) Enum.valueOf(EnumC77611e.class, str);
    }

    public static EnumC77611e[] values() {
        return (EnumC77611e[]) f316522o.clone();
    }

    @NotNull
    /* renamed from: b, reason: from getter */
    public final EnumC77609c getTheme() {
        return this.theme;
    }
}
