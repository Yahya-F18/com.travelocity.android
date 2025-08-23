package gh2;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.bookings.utils.Constants;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import org.jetbrains.annotations.NotNull;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: ReviewFilterTypes.kt */
@Metadata(m122959d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0010\u000e\n\u0002\b\f\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\b\u0010\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\r¨\u0006\u000e"}, m122960d2 = {"Lgh2/o;", "", "", "id", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "d", "Ljava/lang/String;", "getId", "()Ljava/lang/String;", "e", PhoneLaunchActivity.TAG, "g", "h", "lodging_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: gh2.o */
/* loaded from: classes19.dex */
public final class EnumC30056o {

    /* renamed from: e */
    public static final EnumC30056o f112122e = new EnumC30056o("SORT_BY", 0, Constants.HOTEL_RECENT_REVIEWS_SORT_KEY);

    /* renamed from: f */
    public static final EnumC30056o f112123f = new EnumC30056o("TRAVELER_TYPE", 1, Constants.HOTEL_FILTER_TRAVELER_TYPE);

    /* renamed from: g */
    public static final EnumC30056o f112124g = new EnumC30056o("TEXT_SEARCH", 2, "searchTerm");

    /* renamed from: h */
    public static final EnumC30056o f112125h = new EnumC30056o("POPULAR_MENTIONS", 3, "popularMention");

    /* renamed from: i */
    public static final /* synthetic */ EnumC30056o[] f112126i;

    /* renamed from: j */
    public static final /* synthetic */ EnumEntries f112127j;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final String id;

    static {
        EnumC30056o[] enumC30056oArrM89661a = m89661a();
        f112126i = enumC30056oArrM89661a;
        f112127j = EnumEntriesKt.m123683a(enumC30056oArrM89661a);
    }

    public EnumC30056o(String str, int i14, String str2) {
        this.id = str2;
    }

    /* renamed from: a */
    public static final /* synthetic */ EnumC30056o[] m89661a() {
        return new EnumC30056o[]{f112122e, f112123f, f112124g, f112125h};
    }

    public static EnumC30056o valueOf(String str) {
        return (EnumC30056o) Enum.valueOf(EnumC30056o.class, str);
    }

    public static EnumC30056o[] values() {
        return (EnumC30056o[]) f112126i.clone();
    }

    @NotNull
    public final String getId() {
        return this.id;
    }
}
