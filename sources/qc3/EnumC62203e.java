package qc3;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.bookings.reviews.ReviewsScreenConstantsKt;
import com.expediagroup.egds.components.core.C18376R;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: EGDSImageAttributes.kt */
@Metadata(m122959d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0010\b\n\u0002\b\u000b\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\b\u0010\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\f¨\u0006\r"}, m122960d2 = {"Lqc3/e;", "", "", "radius", "<init>", "(Ljava/lang/String;II)V", "d", "I", "b", "()I", "e", PhoneLaunchActivity.TAG, "g", "core_travelocityRelease"}, m122961k = 1, m122962mv = {1, 9, 0}, m122964xi = 48)
/* renamed from: qc3.e */
/* loaded from: classes7.dex */
public final class EnumC62203e {

    /* renamed from: e */
    public static final EnumC62203e f247604e = new EnumC62203e(ReviewsScreenConstantsKt.DEFAULT_HOTEL_GALLERY_CODE, 0, 0);

    /* renamed from: f */
    public static final EnumC62203e f247605f = new EnumC62203e("STANDARD", 1, C18376R.dimen.image__corner_radius);

    /* renamed from: g */
    public static final EnumC62203e f247606g = new EnumC62203e("MAX", 2, C18376R.dimen.corner_radius__max);

    /* renamed from: h */
    public static final /* synthetic */ EnumC62203e[] f247607h;

    /* renamed from: i */
    public static final /* synthetic */ EnumEntries f247608i;

    /* renamed from: d, reason: from kotlin metadata */
    public final int radius;

    static {
        EnumC62203e[] enumC62203eArrM193789a = m193789a();
        f247607h = enumC62203eArrM193789a;
        f247608i = EnumEntriesKt.m123683a(enumC62203eArrM193789a);
    }

    public EnumC62203e(String str, int i14, int i15) {
        this.radius = i15;
    }

    /* renamed from: a */
    public static final /* synthetic */ EnumC62203e[] m193789a() {
        return new EnumC62203e[]{f247604e, f247605f, f247606g};
    }

    public static EnumC62203e valueOf(String str) {
        return (EnumC62203e) Enum.valueOf(EnumC62203e.class, str);
    }

    public static EnumC62203e[] values() {
        return (EnumC62203e[]) f247607h.clone();
    }

    /* renamed from: b, reason: from getter */
    public final int getRadius() {
        return this.radius;
    }
}
