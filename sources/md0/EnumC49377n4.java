package md0;

import com.expedia.bookings.utils.Constants;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.util.Iterator;
import kotlin.Deprecated;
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
/* compiled from: ActivitySearchOptions.kt */
@Metadata(m122959d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0010\u000e\n\u0002\b\u0012\b\u0086\u0081\u0002\u0018\u0000 \n2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\u000bB\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\b\u0010\tj\u0002\b\fj\u0002\b\rj\u0002\b\bj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010j\u0002\b\u0011j\u0002\b\u0012j\u0002\b\u0013¨\u0006\u0014"}, m122960d2 = {"Lmd0/n4;", "", "", "rawValue", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "d", "Ljava/lang/String;", "i", "()Ljava/lang/String;", "e", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "g", "h", "j", "k", "l", "m", "n", "o", "bex-api-schema_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: md0.n4 */
/* loaded from: classes17.dex */
public final class EnumC49377n4 {

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE;

    /* renamed from: f */
    @NotNull
    public static final C46474g0 f196163f;

    /* renamed from: g */
    @Deprecated
    public static final EnumC49377n4 f196164g = new EnumC49377n4("CATEGORY", 0, "CATEGORY");

    /* renamed from: h */
    public static final EnumC49377n4 f196165h = new EnumC49377n4("FILTER_NESTED_CATEGORIES", 1, "FILTER_NESTED_CATEGORIES");

    /* renamed from: i */
    public static final EnumC49377n4 f196166i = new EnumC49377n4("GAIA_RETURN_ADDITIONAL_DISTANCE_PARAMETER", 2, "GAIA_RETURN_ADDITIONAL_DISTANCE_PARAMETER");

    /* renamed from: j */
    public static final EnumC49377n4 f196167j = new EnumC49377n4("GIFTING_ACTIVITIES", 3, "GIFTING_ACTIVITIES");

    /* renamed from: k */
    @Deprecated
    public static final EnumC49377n4 f196168k = new EnumC49377n4("GUEST_PROMO", 4, "GUEST_PROMO");

    /* renamed from: l */
    public static final EnumC49377n4 f196169l = new EnumC49377n4("NON_CONSOLIDATED_OFFERS", 5, "NON_CONSOLIDATED_OFFERS");

    /* renamed from: m */
    public static final EnumC49377n4 f196170m = new EnumC49377n4(Constants.SHOP_WITH_POINTS, 6, Constants.SHOP_WITH_POINTS);

    /* renamed from: n */
    public static final EnumC49377n4 f196171n = new EnumC49377n4("SHOW_GT_BANNER", 7, "SHOW_GT_BANNER");

    /* renamed from: o */
    public static final EnumC49377n4 f196172o = new EnumC49377n4("UNKNOWN__", 8, "UNKNOWN__");

    /* renamed from: p */
    public static final /* synthetic */ EnumC49377n4[] f196173p;

    /* renamed from: q */
    public static final /* synthetic */ EnumEntries f196174q;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final String rawValue;

    /* compiled from: ActivitySearchOptions.kt */
    @Metadata(m122959d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, m122960d2 = {"Lmd0/n4$a;", "", "<init>", "()V", "", "rawValue", "Lmd0/n4;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Ljava/lang/String;)Lmd0/n4;", "bex-api-schema_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: md0.n4$a, reason: from kotlin metadata */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        /* renamed from: a */
        public final EnumC49377n4 m154225a(@NotNull String rawValue) {
            EnumC49377n4 next;
            Intrinsics.checkNotNullParameter(rawValue, "rawValue");
            Iterator<EnumC49377n4> it = EnumC49377n4.m154223b().iterator();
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
            EnumC49377n4 enumC49377n4 = next;
            return enumC49377n4 == null ? EnumC49377n4.f196172o : enumC49377n4;
        }

        public Companion() {
        }
    }

    static {
        EnumC49377n4[] enumC49377n4ArrM154222a = m154222a();
        f196173p = enumC49377n4ArrM154222a;
        f196174q = EnumEntriesKt.m123683a(enumC49377n4ArrM154222a);
        INSTANCE = new Companion(null);
        f196163f = new C46474g0("ActivitySearchOptions", C41063f.m123530q("CATEGORY", "FILTER_NESTED_CATEGORIES", "GAIA_RETURN_ADDITIONAL_DISTANCE_PARAMETER", "GIFTING_ACTIVITIES", "GUEST_PROMO", "NON_CONSOLIDATED_OFFERS", Constants.SHOP_WITH_POINTS, "SHOW_GT_BANNER"));
    }

    public EnumC49377n4(String str, int i14, String str2) {
        this.rawValue = str2;
    }

    /* renamed from: a */
    public static final /* synthetic */ EnumC49377n4[] m154222a() {
        return new EnumC49377n4[]{f196164g, f196165h, f196166i, f196167j, f196168k, f196169l, f196170m, f196171n, f196172o};
    }

    @NotNull
    /* renamed from: b */
    public static EnumEntries<EnumC49377n4> m154223b() {
        return f196174q;
    }

    public static EnumC49377n4 valueOf(String str) {
        return (EnumC49377n4) Enum.valueOf(EnumC49377n4.class, str);
    }

    public static EnumC49377n4[] values() {
        return (EnumC49377n4[]) f196173p.clone();
    }

    @NotNull
    /* renamed from: i, reason: from getter */
    public final String getRawValue() {
        return this.rawValue;
    }
}
