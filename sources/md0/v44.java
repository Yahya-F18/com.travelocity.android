package md0;

import com.expedia.bookings.reviews.ReviewsScreenConstantsKt;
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
/* compiled from: TripsUICardBackgroundTheme.kt */
@Metadata(m122959d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0010\u000e\n\u0002\b\u0013\b\u0086\u0081\u0002\u0018\u0000 \n2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\u000bB\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\b\u0010\tj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010j\u0002\b\bj\u0002\b\u0011j\u0002\b\u0012j\u0002\b\u0013j\u0002\b\u0014¨\u0006\u0015"}, m122960d2 = {"Lmd0/v44;", "", "", "rawValue", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "d", "Ljava/lang/String;", "l", "()Ljava/lang/String;", "e", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "g", "h", "i", "j", "k", "m", "n", "o", "p", "bex-api-schema_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes17.dex */
public final class v44 {

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE;

    /* renamed from: f */
    @NotNull
    public static final C46474g0 f204554f;

    /* renamed from: g */
    public static final v44 f204555g = new v44("GLOBAL_LOYALTY_EXTRA_HIGH", 0, "GLOBAL_LOYALTY_EXTRA_HIGH");

    /* renamed from: h */
    public static final v44 f204556h = new v44("GLOBAL_LOYALTY_HIGH", 1, "GLOBAL_LOYALTY_HIGH");

    /* renamed from: i */
    public static final v44 f204557i = new v44("GLOBAL_LOYALTY_LOW", 2, "GLOBAL_LOYALTY_LOW");

    /* renamed from: j */
    public static final v44 f204558j = new v44("GLOBAL_LOYALTY_MID", 3, "GLOBAL_LOYALTY_MID");

    /* renamed from: k */
    public static final v44 f204559k = new v44("HIGHLIGHT", 4, "HIGHLIGHT");

    /* renamed from: l */
    public static final v44 f204560l = new v44(ReviewsScreenConstantsKt.DEFAULT_HOTEL_GALLERY_CODE, 5, ReviewsScreenConstantsKt.DEFAULT_HOTEL_GALLERY_CODE);

    /* renamed from: m */
    public static final v44 f204561m = new v44("PRIMARY", 6, "PRIMARY");

    /* renamed from: n */
    public static final v44 f204562n = new v44("SECONDARY", 7, "SECONDARY");

    /* renamed from: o */
    public static final v44 f204563o = new v44("STANDARD", 8, "STANDARD");

    /* renamed from: p */
    public static final v44 f204564p = new v44("UNKNOWN__", 9, "UNKNOWN__");

    /* renamed from: q */
    public static final /* synthetic */ v44[] f204565q;

    /* renamed from: r */
    public static final /* synthetic */ EnumEntries f204566r;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final String rawValue;

    /* compiled from: TripsUICardBackgroundTheme.kt */
    @Metadata(m122959d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bR\u0017\u0010\n\u001a\u00020\t8\u0006¢\u0006\f\n\u0004\b\n\u0010\u000b\u001a\u0004\b\f\u0010\r¨\u0006\u000e"}, m122960d2 = {"Lmd0/v44$a;", "", "<init>", "()V", "", "rawValue", "Lmd0/v44;", "b", "(Ljava/lang/String;)Lmd0/v44;", "Lma/g0;", "type", "Lma/g0;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Lma/g0;", "bex-api-schema_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: md0.v44$a, reason: from kotlin metadata */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        /* renamed from: a */
        public final C46474g0 m161003a() {
            return v44.f204554f;
        }

        @NotNull
        /* renamed from: b */
        public final v44 m161004b(@NotNull String rawValue) {
            v44 next;
            Intrinsics.checkNotNullParameter(rawValue, "rawValue");
            Iterator<v44> it = v44.m161001i().iterator();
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
            v44 v44Var = next;
            return v44Var == null ? v44.f204564p : v44Var;
        }

        public Companion() {
        }
    }

    static {
        v44[] v44VarArrM160999a = m160999a();
        f204565q = v44VarArrM160999a;
        f204566r = EnumEntriesKt.m123683a(v44VarArrM160999a);
        INSTANCE = new Companion(null);
        f204554f = new C46474g0("TripsUICardBackgroundTheme", C41063f.m123530q("GLOBAL_LOYALTY_EXTRA_HIGH", "GLOBAL_LOYALTY_HIGH", "GLOBAL_LOYALTY_LOW", "GLOBAL_LOYALTY_MID", "HIGHLIGHT", ReviewsScreenConstantsKt.DEFAULT_HOTEL_GALLERY_CODE, "PRIMARY", "SECONDARY", "STANDARD"));
    }

    public v44(String str, int i14, String str2) {
        this.rawValue = str2;
    }

    /* renamed from: a */
    public static final /* synthetic */ v44[] m160999a() {
        return new v44[]{f204555g, f204556h, f204557i, f204558j, f204559k, f204560l, f204561m, f204562n, f204563o, f204564p};
    }

    @NotNull
    /* renamed from: i */
    public static EnumEntries<v44> m161001i() {
        return f204566r;
    }

    public static v44 valueOf(String str) {
        return (v44) Enum.valueOf(v44.class, str);
    }

    public static v44[] values() {
        return (v44[]) f204565q.clone();
    }

    @NotNull
    /* renamed from: l, reason: from getter */
    public final String getRawValue() {
        return this.rawValue;
    }
}
