package en2;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.bookings.utils.Constants;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import org.jetbrains.annotations.NotNull;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: ReviewFilterAction.kt */
@Metadata(m122959d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0010\u000e\n\u0002\b\u000f\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0019\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002¢\u0006\u0004\b\u0005\u0010\u0006R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0007\u0010\b\u001a\u0004\b\t\u0010\nR\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u000b\u0010\b\u001a\u0004\b\f\u0010\nj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010¨\u0006\u0011"}, m122960d2 = {"Len2/k;", "", "", "id", "sortAndFilterKey", "<init>", "(Ljava/lang/String;ILjava/lang/String;Ljava/lang/String;)V", "d", "Ljava/lang/String;", "getId", "()Ljava/lang/String;", "e", "b", PhoneLaunchActivity.TAG, "g", "h", "i", "product_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: en2.k */
/* loaded from: classes2.dex */
public final class EnumC25286k {

    /* renamed from: f */
    public static final EnumC25286k f91156f = new EnumC25286k("SORT_BY", 0, Constants.HOTEL_RECENT_REVIEWS_SORT_KEY, Constants.HOTEL_RECENT_REVIEWS_SORT_KEY);

    /* renamed from: g */
    public static final EnumC25286k f91157g = new EnumC25286k("TRAVELER_TYPE", 1, Constants.HOTEL_FILTER_TRAVELER_TYPE, Constants.HOTEL_FILTER_TRAVELER_TYPE);

    /* renamed from: h */
    public static final EnumC25286k f91158h = new EnumC25286k("TEXT_SEARCH", 2, "searchTerm", "reviewsSearch");

    /* renamed from: i */
    public static final EnumC25286k f91159i = new EnumC25286k("POPULAR_MENTIONS", 3, "popularMention", "popularMention");

    /* renamed from: j */
    public static final /* synthetic */ EnumC25286k[] f91160j;

    /* renamed from: k */
    public static final /* synthetic */ EnumEntries f91161k;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final String id;

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public final String sortAndFilterKey;

    static {
        EnumC25286k[] enumC25286kArrM75047a = m75047a();
        f91160j = enumC25286kArrM75047a;
        f91161k = EnumEntriesKt.m123683a(enumC25286kArrM75047a);
    }

    public EnumC25286k(String str, int i14, String str2, String str3) {
        this.id = str2;
        this.sortAndFilterKey = str3;
    }

    /* renamed from: a */
    public static final /* synthetic */ EnumC25286k[] m75047a() {
        return new EnumC25286k[]{f91156f, f91157g, f91158h, f91159i};
    }

    public static EnumC25286k valueOf(String str) {
        return (EnumC25286k) Enum.valueOf(EnumC25286k.class, str);
    }

    public static EnumC25286k[] values() {
        return (EnumC25286k[]) f91160j.clone();
    }

    @NotNull
    /* renamed from: b, reason: from getter */
    public final String getSortAndFilterKey() {
        return this.sortAndFilterKey;
    }

    @NotNull
    public final String getId() {
        return this.id;
    }
}
