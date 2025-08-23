package ge3;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expediagroup.egds.components.core.C18376R;
import com.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: UtilityBadgeTheme.kt */
@Metadata(m122959d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0010\b\n\u0002\b\u0016\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B#\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002¢\u0006\u0004\b\u0006\u0010\u0007R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\n\u0010\u000bR\u0019\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\f\u0010\r\u001a\u0004\b\u000e\u0010\u000fR\u0017\u0010\u0005\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0010\u0010\t\u001a\u0004\b\u0011\u0010\u000bj\u0002\b\u0012j\u0002\b\u0013j\u0002\b\u000ej\u0002\b\u0014j\u0002\b\u0015j\u0002\b\u0011j\u0002\b\u0016j\u0002\b\u0017¨\u0006\u0018"}, m122960d2 = {"Lge3/a;", "", "", "backgroundColor", "iconFillColor", OTUXParamsKeys.OT_UX_TEXT_COLOR, "<init>", "(Ljava/lang/String;IILjava/lang/Integer;I)V", "d", "I", "b", "()I", "e", "Ljava/lang/Integer;", "i", "()Ljava/lang/Integer;", PhoneLaunchActivity.TAG, "l", "g", "h", "j", "k", "m", "n", "lodging_travelocityRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: ge3.a */
/* loaded from: classes8.dex */
public final class EnumC29777a {

    /* renamed from: g */
    public static final EnumC29777a f111069g = new EnumC29777a("UTILITY_EXTRA_HIGH_TIER", 0, C18376R.color.neutral__1__50, Integer.valueOf(C18376R.color.badge__loyalty__extra_high_tier__background_color), C18376R.color.badge__loyalty__extra_high_tier__background_color);

    /* renamed from: h */
    public static final EnumC29777a f111070h = new EnumC29777a("UTILITY_HIGH_TIER", 1, C18376R.color.neutral__1__50, Integer.valueOf(C18376R.color.badge__loyalty__high_tier__background_color), C18376R.color.badge__loyalty__high_tier__background_color);

    /* renamed from: i */
    public static final EnumC29777a f111071i = new EnumC29777a("UTILITY_MIDDLE_TIER", 2, C18376R.color.neutral__1__50, Integer.valueOf(C18376R.color.badge__loyalty__middle_tier__background_color), C18376R.color.badge__loyalty__middle_tier__background_color);

    /* renamed from: j */
    public static final EnumC29777a f111072j = new EnumC29777a("UTILITY_LOW_TIER", 3, C18376R.color.neutral__1__50, Integer.valueOf(C18376R.color.badge__loyalty__low_tier__background_color), C18376R.color.badge__loyalty__low_tier__background_color);

    /* renamed from: k */
    public static final EnumC29777a f111073k = new EnumC29777a("UTILITY_GLOBAL_EXTRA_HIGH_TIER", 4, C18376R.color.neutral__1__50, Integer.valueOf(C18376R.color.badge__global_loyalty__extra_high_tier__background_color), C18376R.color.badge__global_loyalty__extra_high_tier__background_color);

    /* renamed from: l */
    public static final EnumC29777a f111074l = new EnumC29777a("UTILITY_GLOBAL_HIGH_TIER", 5, C18376R.color.neutral__1__50, Integer.valueOf(C18376R.color.badge__global_loyalty__high_tier__background_color), C18376R.color.badge__global_loyalty__high_tier__background_color);

    /* renamed from: m */
    public static final EnumC29777a f111075m = new EnumC29777a("UTILITY_GLOBAL_MIDDLE_TIER", 6, C18376R.color.neutral__1__50, Integer.valueOf(C18376R.color.badge__global_loyalty__middle_tier__background_color), C18376R.color.badge__global_loyalty__middle_tier__background_color);

    /* renamed from: n */
    public static final EnumC29777a f111076n = new EnumC29777a("UTILITY_GLOBAL_LOW_TIER", 7, C18376R.color.neutral__1__50, Integer.valueOf(C18376R.color.badge__global_loyalty__low_tier__background_color), C18376R.color.badge__global_loyalty__low_tier__background_color);

    /* renamed from: o */
    public static final /* synthetic */ EnumC29777a[] f111077o;

    /* renamed from: p */
    public static final /* synthetic */ EnumEntries f111078p;

    /* renamed from: d, reason: from kotlin metadata */
    public final int backgroundColor;

    /* renamed from: e, reason: from kotlin metadata */
    public final Integer iconFillColor;

    /* renamed from: f, reason: from kotlin metadata */
    public final int textColor;

    static {
        EnumC29777a[] enumC29777aArrM88824a = m88824a();
        f111077o = enumC29777aArrM88824a;
        f111078p = EnumEntriesKt.m123683a(enumC29777aArrM88824a);
    }

    public EnumC29777a(String str, int i14, int i15, Integer num, int i16) {
        this.backgroundColor = i15;
        this.iconFillColor = num;
        this.textColor = i16;
    }

    /* renamed from: a */
    public static final /* synthetic */ EnumC29777a[] m88824a() {
        return new EnumC29777a[]{f111069g, f111070h, f111071i, f111072j, f111073k, f111074l, f111075m, f111076n};
    }

    public static EnumC29777a valueOf(String str) {
        return (EnumC29777a) Enum.valueOf(EnumC29777a.class, str);
    }

    public static EnumC29777a[] values() {
        return (EnumC29777a[]) f111077o.clone();
    }

    /* renamed from: b, reason: from getter */
    public final int getBackgroundColor() {
        return this.backgroundColor;
    }

    /* renamed from: i, reason: from getter */
    public final Integer getIconFillColor() {
        return this.iconFillColor;
    }

    /* renamed from: l, reason: from getter */
    public final int getTextColor() {
        return this.textColor;
    }
}
