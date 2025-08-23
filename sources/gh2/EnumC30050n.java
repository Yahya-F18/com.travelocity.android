package gh2;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: ReviewDialogItemTypes.kt */
@Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u000b\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000b¨\u0006\f"}, m122960d2 = {"Lgh2/n;", "", "<init>", "(Ljava/lang/String;I)V", "d", "e", PhoneLaunchActivity.TAG, "g", "h", "i", "j", "k", "lodging_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: gh2.n */
/* loaded from: classes19.dex */
public final class EnumC30050n {

    /* renamed from: d */
    public static final EnumC30050n f112099d = new EnumC30050n("SPACER_2X", 0);

    /* renamed from: e */
    public static final EnumC30050n f112100e = new EnumC30050n("HEADER", 1);

    /* renamed from: f */
    public static final EnumC30050n f112101f = new EnumC30050n("CATEGORY_RATING", 2);

    /* renamed from: g */
    public static final EnumC30050n f112102g = new EnumC30050n("TEXT_SEARCH", 3);

    /* renamed from: h */
    public static final EnumC30050n f112103h = new EnumC30050n("SORT_AND_TRAVELER_FILTER", 4);

    /* renamed from: i */
    public static final EnumC30050n f112104i = new EnumC30050n("REVIEW_SUMMARIZATION", 5);

    /* renamed from: j */
    public static final EnumC30050n f112105j = new EnumC30050n("POPULAR_MENTIONS", 6);

    /* renamed from: k */
    public static final EnumC30050n f112106k = new EnumC30050n("GUEST_IMAGES", 7);

    /* renamed from: l */
    public static final /* synthetic */ EnumC30050n[] f112107l;

    /* renamed from: m */
    public static final /* synthetic */ EnumEntries f112108m;

    static {
        EnumC30050n[] enumC30050nArrM89660a = m89660a();
        f112107l = enumC30050nArrM89660a;
        f112108m = EnumEntriesKt.m123683a(enumC30050nArrM89660a);
    }

    public EnumC30050n(String str, int i14) {
    }

    /* renamed from: a */
    public static final /* synthetic */ EnumC30050n[] m89660a() {
        return new EnumC30050n[]{f112099d, f112100e, f112101f, f112102g, f112103h, f112104i, f112105j, f112106k};
    }

    public static EnumC30050n valueOf(String str) {
        return (EnumC30050n) Enum.valueOf(EnumC30050n.class, str);
    }

    public static EnumC30050n[] values() {
        return (EnumC30050n[]) f112107l.clone();
    }
}
