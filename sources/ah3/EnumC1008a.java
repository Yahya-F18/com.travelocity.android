package ah3;

import com.expedia.bookings.androidcommon.performance.ComponentId;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import org.jetbrains.annotations.NotNull;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: MerchandisingComponentId.kt */
@Metadata(m122959d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0010\u000e\n\u0002\b\u0011\b\u0086\u0081\u0002\u0018\u00002\u00020\u00012\b\u0012\u0004\u0012\u00020\u00000\u0002B\u0011\b\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\u0004\u001a\u00020\u0003H\u0016¢\u0006\u0004\b\u0004\u0010\u0007R\u0017\u0010\u0004\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\n\u0010\u0007j\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010j\u0002\b\u0011j\u0002\b\u0012j\u0002\b\u0013¨\u0006\u0014"}, m122960d2 = {"Lah3/a;", "Lcom/expedia/bookings/androidcommon/performance/ComponentId;", "", "", "id", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "()Ljava/lang/String;", "d", "Ljava/lang/String;", "getId", "e", PhoneLaunchActivity.TAG, "g", "h", "i", "j", "k", "l", "m", "merchandising_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: ah3.a */
/* loaded from: classes6.dex */
public final class EnumC1008a implements ComponentId {

    /* renamed from: e */
    public static final EnumC1008a f4917e = new EnumC1008a("MULTI_PRODUCT_SEARCH_FORM", 0, "search-tools-multi-product-search-form");

    /* renamed from: f */
    public static final EnumC1008a f4918f = new EnumC1008a("LODGING_SEARCH_FORM", 1, "search-tools-lodging-search-form");

    /* renamed from: g */
    public static final EnumC1008a f4919g = new EnumC1008a("TRAVEL_CONTENT_HERO_BANNER", 2, "travel-content-hero-banner");

    /* renamed from: h */
    public static final EnumC1008a f4920h = new EnumC1008a("MANAGED_BANNER", 3, "retail-managed-banners-managed-banner");

    /* renamed from: i */
    public static final EnumC1008a f4921i = new EnumC1008a("TRAVEL_CONTENT_TEXT", 4, "travel-content-text");

    /* renamed from: j */
    public static final EnumC1008a f4922j = new EnumC1008a("INCENTIVES_COLLECTION_CAROUSEL", 5, "incentives-collection-carousel");

    /* renamed from: k */
    public static final EnumC1008a f4923k = new EnumC1008a("INCENTIVES_COLLECTION_LIST", 6, "incentives-incentives-collection-grid");

    /* renamed from: l */
    public static final EnumC1008a f4924l = new EnumC1008a("SIGN_IN_BUTTON", 7, "sign-in-button");

    /* renamed from: m */
    public static final EnumC1008a f4925m = new EnumC1008a("TRAVEL_CONTENT_EXPERIENCE_CARD", 8, "travel-content-experience-card");

    /* renamed from: n */
    public static final /* synthetic */ EnumC1008a[] f4926n;

    /* renamed from: o */
    public static final /* synthetic */ EnumEntries f4927o;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final String id;

    static {
        EnumC1008a[] enumC1008aArrM3109a = m3109a();
        f4926n = enumC1008aArrM3109a;
        f4927o = EnumEntriesKt.m123683a(enumC1008aArrM3109a);
    }

    public EnumC1008a(String str, int i14, String str2) {
        this.id = str2;
    }

    /* renamed from: a */
    public static final /* synthetic */ EnumC1008a[] m3109a() {
        return new EnumC1008a[]{f4917e, f4918f, f4919g, f4920h, f4921i, f4922j, f4923k, f4924l, f4925m};
    }

    public static EnumC1008a valueOf(String str) {
        return (EnumC1008a) Enum.valueOf(EnumC1008a.class, str);
    }

    public static EnumC1008a[] values() {
        return (EnumC1008a[]) f4926n.clone();
    }

    @NotNull
    public final String getId() {
        return this.id;
    }

    @Override // com.expedia.bookings.androidcommon.performance.ComponentId
    @NotNull
    /* renamed from: id */
    public String getId() {
        return this.id;
    }
}
