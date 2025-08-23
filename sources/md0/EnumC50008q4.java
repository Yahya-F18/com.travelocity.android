package md0;

import com.expedia.bookings.utils.Constants;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.util.Iterator;
import kotlin.Metadata;
import kotlin.collections.C41063f;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import ma.C46474g0;
import org.jetbrains.annotations.NotNull;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: ActivitySearchViewOptions.kt */
@Metadata(m122959d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0010\u000e\n\u0002\b\u0011\b\u0086\u0081\u0002\u0018\u0000 \n2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\u000bB\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\b\u0010\tj\u0002\b\fj\u0002\b\rj\u0002\b\bj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010j\u0002\b\u0011j\u0002\b\u0012¨\u0006\u0013"}, m122960d2 = {"Lmd0/q4;", "", "", "rawValue", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "d", "Ljava/lang/String;", "i", "()Ljava/lang/String;", "e", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "g", "h", "j", "k", "l", "m", "n", "bex-api-schema_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: md0.q4 */
/* loaded from: classes17.dex */
public final class EnumC50008q4 {

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE;

    /* renamed from: f */
    @NotNull
    public static final C46474g0 f198162f;

    /* renamed from: g */
    public static final EnumC50008q4 f198163g = new EnumC50008q4("DISTANCE_FROM_HOTEL_TO_ACTIVITY", 0, "DISTANCE_FROM_HOTEL_TO_ACTIVITY");

    /* renamed from: h */
    public static final EnumC50008q4 f198164h = new EnumC50008q4("FILTER_NESTED_CATEGORIES", 1, "FILTER_NESTED_CATEGORIES");

    /* renamed from: i */
    public static final EnumC50008q4 f198165i = new EnumC50008q4("NEARBY_ACTIVITIES", 2, "NEARBY_ACTIVITIES");

    /* renamed from: j */
    public static final EnumC50008q4 f198166j = new EnumC50008q4(Constants.SHOP_WITH_POINTS, 3, Constants.SHOP_WITH_POINTS);

    /* renamed from: k */
    public static final EnumC50008q4 f198167k = new EnumC50008q4("SHOW_GT_BANNER", 4, "SHOW_GT_BANNER");

    /* renamed from: l */
    public static final EnumC50008q4 f198168l = new EnumC50008q4("THIRD_PARTY_REVIEWS", 5, "THIRD_PARTY_REVIEWS");

    /* renamed from: m */
    public static final EnumC50008q4 f198169m = new EnumC50008q4("TRAVEL_DISTANCE_FROM_HOTEL", 6, "TRAVEL_DISTANCE_FROM_HOTEL");

    /* renamed from: n */
    public static final EnumC50008q4 f198170n = new EnumC50008q4("UNKNOWN__", 7, "UNKNOWN__");

    /* renamed from: o */
    public static final /* synthetic */ EnumC50008q4[] f198171o;

    /* renamed from: p */
    public static final /* synthetic */ EnumEntries f198172p;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final String rawValue;

    /* compiled from: ActivitySearchViewOptions.kt */
    @Metadata(m122959d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, m122960d2 = {"Lmd0/q4$a;", "", "<init>", "()V", "", "rawValue", "Lmd0/q4;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Ljava/lang/String;)Lmd0/q4;", "bex-api-schema_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: md0.q4$a, reason: from kotlin metadata */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        /* renamed from: a */
        public final EnumC50008q4 m156004a(@NotNull String rawValue) {
            EnumC50008q4 next;
            Intrinsics.checkNotNullParameter(rawValue, "rawValue");
            Iterator<EnumC50008q4> it = EnumC50008q4.m156002b().iterator();
            while (true) {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
                if (Intrinsics.m123810e(next.getRawValue(), rawValue)) {
                    break;
                }
            }
            EnumC50008q4 enumC50008q4 = next;
            return enumC50008q4 == null ? EnumC50008q4.f198170n : enumC50008q4;
        }

        public Companion() {
        }
    }

    static {
        EnumC50008q4[] enumC50008q4ArrM156001a = m156001a();
        f198171o = enumC50008q4ArrM156001a;
        f198172p = EnumEntriesKt.m123683a(enumC50008q4ArrM156001a);
        INSTANCE = new Companion(null);
        f198162f = new C46474g0("ActivitySearchViewOptions", C41063f.m123530q("DISTANCE_FROM_HOTEL_TO_ACTIVITY", "FILTER_NESTED_CATEGORIES", "NEARBY_ACTIVITIES", Constants.SHOP_WITH_POINTS, "SHOW_GT_BANNER", "THIRD_PARTY_REVIEWS", "TRAVEL_DISTANCE_FROM_HOTEL"));
    }

    public EnumC50008q4(String str, int i14, String str2) {
        this.rawValue = str2;
    }

    /* renamed from: a */
    public static final /* synthetic */ EnumC50008q4[] m156001a() {
        return new EnumC50008q4[]{f198163g, f198164h, f198165i, f198166j, f198167k, f198168l, f198169m, f198170n};
    }

    @NotNull
    /* renamed from: b */
    public static EnumEntries<EnumC50008q4> m156002b() {
        return f198172p;
    }

    public static EnumC50008q4 valueOf(String str) {
        return (EnumC50008q4) Enum.valueOf(EnumC50008q4.class, str);
    }

    public static EnumC50008q4[] values() {
        return (EnumC50008q4[]) f198171o.clone();
    }

    @NotNull
    /* renamed from: i, reason: from getter */
    public final String getRawValue() {
        return this.rawValue;
    }
}
