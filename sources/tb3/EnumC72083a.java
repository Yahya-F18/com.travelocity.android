package tb3;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.bookings.reviews.ReviewsScreenConstantsKt;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: EGDSActionListItemSpacing.kt */
@Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0006\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006¨\u0006\u0007"}, m122960d2 = {"Ltb3/a;", "", "<init>", "(Ljava/lang/String;I)V", "d", "e", PhoneLaunchActivity.TAG, "core_travelocityRelease"}, m122961k = 1, m122962mv = {1, 9, 0}, m122964xi = 48)
/* renamed from: tb3.a */
/* loaded from: classes7.dex */
public final class EnumC72083a {

    /* renamed from: d */
    public static final EnumC72083a f288975d = new EnumC72083a(ReviewsScreenConstantsKt.DEFAULT_HOTEL_GALLERY_CODE, 0);

    /* renamed from: e */
    public static final EnumC72083a f288976e = new EnumC72083a("STANDARD", 1);

    /* renamed from: f */
    public static final EnumC72083a f288977f = new EnumC72083a("RELAXED", 2);

    /* renamed from: g */
    public static final /* synthetic */ EnumC72083a[] f288978g;

    /* renamed from: h */
    public static final /* synthetic */ EnumEntries f288979h;

    static {
        EnumC72083a[] enumC72083aArrM224941a = m224941a();
        f288978g = enumC72083aArrM224941a;
        f288979h = EnumEntriesKt.m123683a(enumC72083aArrM224941a);
    }

    public EnumC72083a(String str, int i14) {
    }

    /* renamed from: a */
    public static final /* synthetic */ EnumC72083a[] m224941a() {
        return new EnumC72083a[]{f288975d, f288976e, f288977f};
    }

    public static EnumC72083a valueOf(String str) {
        return (EnumC72083a) Enum.valueOf(EnumC72083a.class, str);
    }

    public static EnumC72083a[] values() {
        return (EnumC72083a[]) f288978g.clone();
    }
}
