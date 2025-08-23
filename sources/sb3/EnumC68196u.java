package sb3;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.bookings.reviews.ReviewsScreenConstantsKt;
import com.expedia.cars.utils.CarConstants;
import com.expediagroup.egds.components.core.C18376R;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: PaymentTypeRightDrawable.kt */
@Metadata(m122959d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0010\b\n\u0002\b\u0012\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0015\b\u0002\u0012\n\b\u0001\u0010\u0003\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\b\u0010\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010j\u0002\b\u0011j\u0002\b\u0012j\u0002\b\u0013¨\u0006\u0014"}, m122960d2 = {"Lsb3/u;", "", "", CarConstants.KEY_DRAWABLE, "<init>", "(Ljava/lang/String;ILjava/lang/Integer;)V", "d", "Ljava/lang/Integer;", "b", "()Ljava/lang/Integer;", "e", PhoneLaunchActivity.TAG, "g", "h", "i", "j", "k", "l", "m", "n", "core_travelocityRelease"}, m122961k = 1, m122962mv = {1, 9, 0}, m122964xi = 48)
/* renamed from: sb3.u */
/* loaded from: classes7.dex */
public final class EnumC68196u {

    /* renamed from: e */
    public static final EnumC68196u f272854e = new EnumC68196u(ReviewsScreenConstantsKt.DEFAULT_HOTEL_GALLERY_CODE, 0, null);

    /* renamed from: f */
    public static final EnumC68196u f272855f = new EnumC68196u("AMEX", 1, Integer.valueOf(C18376R.drawable.mark__payment__amex));

    /* renamed from: g */
    public static final EnumC68196u f272856g = new EnumC68196u("VISA", 2, Integer.valueOf(C18376R.drawable.mark__payment__visa));

    /* renamed from: h */
    public static final EnumC68196u f272857h = new EnumC68196u("MASTERCARD", 3, Integer.valueOf(C18376R.drawable.mark__payment__mastercard));

    /* renamed from: i */
    public static final EnumC68196u f272858i = new EnumC68196u("DINERS_CLUB_INTERNATIONAL", 4, Integer.valueOf(C18376R.drawable.mark__payment__diners_club_international));

    /* renamed from: j */
    public static final EnumC68196u f272859j = new EnumC68196u("DISCOVER", 5, Integer.valueOf(C18376R.drawable.mark__payment__discover));

    /* renamed from: k */
    public static final EnumC68196u f272860k = new EnumC68196u("JAPAN_CREDIT_BUREAU", 6, Integer.valueOf(C18376R.drawable.mark__payment__japan_credit_bureau));

    /* renamed from: l */
    public static final EnumC68196u f272861l = new EnumC68196u("UNION_PAY", 7, Integer.valueOf(C18376R.drawable.mark__payment__union_pay));

    /* renamed from: m */
    public static final EnumC68196u f272862m = new EnumC68196u("AFFIRM", 8, Integer.valueOf(C18376R.drawable.mark__payment__affirm));

    /* renamed from: n */
    public static final EnumC68196u f272863n = new EnumC68196u("CHASE", 9, Integer.valueOf(C18376R.drawable.mark__payment__chase));

    /* renamed from: o */
    public static final /* synthetic */ EnumC68196u[] f272864o;

    /* renamed from: p */
    public static final /* synthetic */ EnumEntries f272865p;

    /* renamed from: d, reason: from kotlin metadata */
    public final Integer drawable;

    static {
        EnumC68196u[] enumC68196uArrM213999a = m213999a();
        f272864o = enumC68196uArrM213999a;
        f272865p = EnumEntriesKt.m123683a(enumC68196uArrM213999a);
    }

    public EnumC68196u(String str, int i14, Integer num) {
        this.drawable = num;
    }

    /* renamed from: a */
    public static final /* synthetic */ EnumC68196u[] m213999a() {
        return new EnumC68196u[]{f272854e, f272855f, f272856g, f272857h, f272858i, f272859j, f272860k, f272861l, f272862m, f272863n};
    }

    public static EnumC68196u valueOf(String str) {
        return (EnumC68196u) Enum.valueOf(EnumC68196u.class, str);
    }

    public static EnumC68196u[] values() {
        return (EnumC68196u[]) f272864o.clone();
    }

    /* renamed from: b, reason: from getter */
    public final Integer getDrawable() {
        return this.drawable;
    }
}
