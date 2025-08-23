package bn2;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: ReviewsOverlayItems.kt */
@Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u000b\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000b¨\u0006\f"}, m122960d2 = {"Lbn2/b;", "", "<init>", "(Ljava/lang/String;I)V", "d", "e", PhoneLaunchActivity.TAG, "g", "h", "i", "j", "k", "product_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: bn2.b */
/* loaded from: classes2.dex */
public final class EnumC6753b {

    /* renamed from: d */
    public static final EnumC6753b f35332d = new EnumC6753b("SPACER_2X", 0);

    /* renamed from: e */
    public static final EnumC6753b f35333e = new EnumC6753b("HEADER", 1);

    /* renamed from: f */
    public static final EnumC6753b f35334f = new EnumC6753b("CATEGORY_RATING", 2);

    /* renamed from: g */
    public static final EnumC6753b f35335g = new EnumC6753b("TEXT_SEARCH", 3);

    /* renamed from: h */
    public static final EnumC6753b f35336h = new EnumC6753b("SORT_AND_TRAVELER_FILTER", 4);

    /* renamed from: i */
    public static final EnumC6753b f35337i = new EnumC6753b("REVIEW_SUMMARIZATION", 5);

    /* renamed from: j */
    public static final EnumC6753b f35338j = new EnumC6753b("POPULAR_MENTIONS", 6);

    /* renamed from: k */
    public static final EnumC6753b f35339k = new EnumC6753b("GUEST_IMAGES", 7);

    /* renamed from: l */
    public static final /* synthetic */ EnumC6753b[] f35340l;

    /* renamed from: m */
    public static final /* synthetic */ EnumEntries f35341m;

    static {
        EnumC6753b[] enumC6753bArrM29153a = m29153a();
        f35340l = enumC6753bArrM29153a;
        f35341m = EnumEntriesKt.m123683a(enumC6753bArrM29153a);
    }

    public EnumC6753b(String str, int i14) {
    }

    /* renamed from: a */
    public static final /* synthetic */ EnumC6753b[] m29153a() {
        return new EnumC6753b[]{f35332d, f35333e, f35334f, f35335g, f35336h, f35337i, f35338j, f35339k};
    }

    public static EnumC6753b valueOf(String str) {
        return (EnumC6753b) Enum.valueOf(EnumC6753b.class, str);
    }

    public static EnumC6753b[] values() {
        return (EnumC6753b[]) f35340l.clone();
    }
}
