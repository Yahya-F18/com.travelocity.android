package qc3;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.bookings.reviews.ReviewsScreenConstantsKt;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: EGDSImageAttributes.kt */
@Metadata(m122959d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0010\u0007\n\u0002\b\u0011\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\b\u0010\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010j\u0002\b\u0011j\u0002\b\u0012¨\u0006\u0013"}, m122960d2 = {"Lqc3/a;", "", "", "value", "<init>", "(Ljava/lang/String;IF)V", "d", "F", "b", "()F", "e", PhoneLaunchActivity.TAG, "g", "h", "i", "j", "k", "l", "m", "core_travelocityRelease"}, m122961k = 1, m122962mv = {1, 9, 0}, m122964xi = 48)
/* renamed from: qc3.a */
/* loaded from: classes7.dex */
public final class EnumC62199a {

    /* renamed from: e */
    public static final EnumC62199a f247568e = new EnumC62199a("RATIO21x9", 0, 2.3333333f);

    /* renamed from: f */
    public static final EnumC62199a f247569f = new EnumC62199a("RATIO16x9", 1, 1.7777778f);

    /* renamed from: g */
    public static final EnumC62199a f247570g = new EnumC62199a("RATIO3x2", 2, 1.5f);

    /* renamed from: h */
    public static final EnumC62199a f247571h = new EnumC62199a("RATIO4x3", 3, 1.3333334f);

    /* renamed from: i */
    public static final EnumC62199a f247572i = new EnumC62199a("RATIO1x1", 4, 1.0f);

    /* renamed from: j */
    public static final EnumC62199a f247573j = new EnumC62199a("RATIO3x4", 5, 0.75f);

    /* renamed from: k */
    public static final EnumC62199a f247574k = new EnumC62199a("RATIO4x1", 6, 4.0f);

    /* renamed from: l */
    public static final EnumC62199a f247575l = new EnumC62199a("FIT", 7, 1.0f);

    /* renamed from: m */
    public static final EnumC62199a f247576m = new EnumC62199a(ReviewsScreenConstantsKt.DEFAULT_HOTEL_GALLERY_CODE, 8, 0.0f);

    /* renamed from: n */
    public static final /* synthetic */ EnumC62199a[] f247577n;

    /* renamed from: o */
    public static final /* synthetic */ EnumEntries f247578o;

    /* renamed from: d, reason: from kotlin metadata */
    public final float value;

    static {
        EnumC62199a[] enumC62199aArrM193779a = m193779a();
        f247577n = enumC62199aArrM193779a;
        f247578o = EnumEntriesKt.m123683a(enumC62199aArrM193779a);
    }

    public EnumC62199a(String str, int i14, float f14) {
        this.value = f14;
    }

    /* renamed from: a */
    public static final /* synthetic */ EnumC62199a[] m193779a() {
        return new EnumC62199a[]{f247568e, f247569f, f247570g, f247571h, f247572i, f247573j, f247574k, f247575l, f247576m};
    }

    public static EnumC62199a valueOf(String str) {
        return (EnumC62199a) Enum.valueOf(EnumC62199a.class, str);
    }

    public static EnumC62199a[] values() {
        return (EnumC62199a[]) f247577n.clone();
    }

    /* renamed from: b, reason: from getter */
    public final float getValue() {
        return this.value;
    }
}
