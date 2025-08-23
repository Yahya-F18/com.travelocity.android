package z93;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.bookings.reviews.ReviewsScreenConstantsKt;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: EGDSCardAttributesCheckout.kt */
@Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\b\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\b¨\u0006\t"}, m122960d2 = {"Lz93/f;", "", "<init>", "(Ljava/lang/String;I)V", "d", "e", PhoneLaunchActivity.TAG, "g", "h", "checkout_travelocityRelease"}, m122961k = 1, m122962mv = {1, 9, 0}, m122964xi = 48)
/* renamed from: z93.f */
/* loaded from: classes7.dex */
public final class EnumC86970f {

    /* renamed from: d */
    public static final EnumC86970f f359250d = new EnumC86970f(ReviewsScreenConstantsKt.DEFAULT_HOTEL_GALLERY_CODE, 0);

    /* renamed from: e */
    public static final EnumC86970f f359251e = new EnumC86970f("TOP", 1);

    /* renamed from: f */
    public static final EnumC86970f f359252f = new EnumC86970f("START", 2);

    /* renamed from: g */
    public static final EnumC86970f f359253g = new EnumC86970f("BOTTOM", 3);

    /* renamed from: h */
    public static final EnumC86970f f359254h = new EnumC86970f("END", 4);

    /* renamed from: i */
    public static final /* synthetic */ EnumC86970f[] f359255i;

    /* renamed from: j */
    public static final /* synthetic */ EnumEntries f359256j;

    static {
        EnumC86970f[] enumC86970fArrM272966a = m272966a();
        f359255i = enumC86970fArrM272966a;
        f359256j = EnumEntriesKt.m123683a(enumC86970fArrM272966a);
    }

    public EnumC86970f(String str, int i14) {
    }

    /* renamed from: a */
    public static final /* synthetic */ EnumC86970f[] m272966a() {
        return new EnumC86970f[]{f359250d, f359251e, f359252f, f359253g, f359254h};
    }

    public static EnumC86970f valueOf(String str) {
        return (EnumC86970f) Enum.valueOf(EnumC86970f.class, str);
    }

    public static EnumC86970f[] values() {
        return (EnumC86970f[]) f359255i.clone();
    }
}
