package y93;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.bookings.reviews.ReviewsScreenConstantsKt;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: EGDSTeamExternalButtonAspectRatio.kt */
@Metadata(m122959d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0010\u0007\n\u0002\b\u0012\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\b\u0010\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010j\u0002\b\u0011j\u0002\b\u0012j\u0002\b\u0013¨\u0006\u0014"}, m122960d2 = {"Ly93/b;", "", "", "value", "<init>", "(Ljava/lang/String;IF)V", "d", "F", "b", "()F", "e", PhoneLaunchActivity.TAG, "g", "h", "i", "j", "k", "l", "m", "n", "checkout_travelocityRelease"}, m122961k = 1, m122962mv = {1, 9, 0}, m122964xi = 48)
/* renamed from: y93.b */
/* loaded from: classes7.dex */
public final class EnumC85124b {

    /* renamed from: e */
    public static final EnumC85124b f350441e = new EnumC85124b("RATIO21x9", 0, 2.3333333f);

    /* renamed from: f */
    public static final EnumC85124b f350442f = new EnumC85124b("RATIO16x9", 1, 1.7777778f);

    /* renamed from: g */
    public static final EnumC85124b f350443g = new EnumC85124b("RATIO3x2", 2, 1.5f);

    /* renamed from: h */
    public static final EnumC85124b f350444h = new EnumC85124b("RATIO4x3", 3, 1.3333334f);

    /* renamed from: i */
    public static final EnumC85124b f350445i = new EnumC85124b("RATIO1x1", 4, 1.0f);

    /* renamed from: j */
    public static final EnumC85124b f350446j = new EnumC85124b("RATIO3x4", 5, 0.75f);

    /* renamed from: k */
    public static final EnumC85124b f350447k = new EnumC85124b("RATIO4x1", 6, 4.0f);

    /* renamed from: l */
    public static final EnumC85124b f350448l = new EnumC85124b("RATIO5x1", 7, 5.0f);

    /* renamed from: m */
    public static final EnumC85124b f350449m = new EnumC85124b("FIT", 8, 1.0f);

    /* renamed from: n */
    public static final EnumC85124b f350450n = new EnumC85124b(ReviewsScreenConstantsKt.DEFAULT_HOTEL_GALLERY_CODE, 9, 0.0f);

    /* renamed from: o */
    public static final /* synthetic */ EnumC85124b[] f350451o;

    /* renamed from: p */
    public static final /* synthetic */ EnumEntries f350452p;

    /* renamed from: d, reason: from kotlin metadata */
    public final float value;

    static {
        EnumC85124b[] enumC85124bArrM267640a = m267640a();
        f350451o = enumC85124bArrM267640a;
        f350452p = EnumEntriesKt.m123683a(enumC85124bArrM267640a);
    }

    public EnumC85124b(String str, int i14, float f14) {
        this.value = f14;
    }

    /* renamed from: a */
    public static final /* synthetic */ EnumC85124b[] m267640a() {
        return new EnumC85124b[]{f350441e, f350442f, f350443g, f350444h, f350445i, f350446j, f350447k, f350448l, f350449m, f350450n};
    }

    public static EnumC85124b valueOf(String str) {
        return (EnumC85124b) Enum.valueOf(EnumC85124b.class, str);
    }

    public static EnumC85124b[] values() {
        return (EnumC85124b[]) f350451o.clone();
    }

    /* renamed from: b, reason: from getter */
    public final float getValue() {
        return this.value;
    }
}
