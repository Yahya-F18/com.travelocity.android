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
/* compiled from: OneIdentityOnboardingClientAction.kt */
@Metadata(m122959d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0010\u000e\n\u0002\b\u000f\b\u0086\u0081\u0002\u0018\u0000 \n2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\u000bB\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\b\u0010\tj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010¨\u0006\u0011"}, m122960d2 = {"Lmd0/qh2;", "", "", "rawValue", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "d", "Ljava/lang/String;", "l", "()Ljava/lang/String;", "e", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "g", "h", "i", "j", "k", "bex-api-schema_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes17.dex */
public final class qh2 {

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE;

    /* renamed from: f */
    @NotNull
    public static final C46474g0 f198388f;

    /* renamed from: g */
    public static final qh2 f198389g = new qh2("IDENTITY_MERGE", 0, "IDENTITY_MERGE");

    /* renamed from: h */
    public static final qh2 f198390h = new qh2("LOGOUT", 1, "LOGOUT");

    /* renamed from: i */
    public static final qh2 f198391i = new qh2(ReviewsScreenConstantsKt.DEFAULT_HOTEL_GALLERY_CODE, 2, ReviewsScreenConstantsKt.DEFAULT_HOTEL_GALLERY_CODE);

    /* renamed from: j */
    public static final qh2 f198392j = new qh2("NONE_JOURNEY_IS_COMPLETE", 3, "NONE_JOURNEY_IS_COMPLETE");

    /* renamed from: k */
    public static final qh2 f198393k = new qh2("UNKNOWN__", 4, "UNKNOWN__");

    /* renamed from: l */
    public static final /* synthetic */ qh2[] f198394l;

    /* renamed from: m */
    public static final /* synthetic */ EnumEntries f198395m;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final String rawValue;

    /* compiled from: OneIdentityOnboardingClientAction.kt */
    @Metadata(m122959d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bR\u0017\u0010\n\u001a\u00020\t8\u0006¢\u0006\f\n\u0004\b\n\u0010\u000b\u001a\u0004\b\f\u0010\r¨\u0006\u000e"}, m122960d2 = {"Lmd0/qh2$a;", "", "<init>", "()V", "", "rawValue", "Lmd0/qh2;", "b", "(Ljava/lang/String;)Lmd0/qh2;", "Lma/g0;", "type", "Lma/g0;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Lma/g0;", "bex-api-schema_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: md0.qh2$a, reason: from kotlin metadata */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        /* renamed from: a */
        public final C46474g0 m156205a() {
            return qh2.f198388f;
        }

        @NotNull
        /* renamed from: b */
        public final qh2 m156206b(@NotNull String rawValue) {
            qh2 next;
            Intrinsics.checkNotNullParameter(rawValue, "rawValue");
            Iterator<qh2> it = qh2.m156203i().iterator();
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
            qh2 qh2Var = next;
            return qh2Var == null ? qh2.f198393k : qh2Var;
        }

        public Companion() {
        }
    }

    static {
        qh2[] qh2VarArrM156201a = m156201a();
        f198394l = qh2VarArrM156201a;
        f198395m = EnumEntriesKt.m123683a(qh2VarArrM156201a);
        INSTANCE = new Companion(null);
        f198388f = new C46474g0("OneIdentityOnboardingClientAction", C41063f.m123530q("IDENTITY_MERGE", "LOGOUT", ReviewsScreenConstantsKt.DEFAULT_HOTEL_GALLERY_CODE, "NONE_JOURNEY_IS_COMPLETE"));
    }

    public qh2(String str, int i14, String str2) {
        this.rawValue = str2;
    }

    /* renamed from: a */
    public static final /* synthetic */ qh2[] m156201a() {
        return new qh2[]{f198389g, f198390h, f198391i, f198392j, f198393k};
    }

    @NotNull
    /* renamed from: i */
    public static EnumEntries<qh2> m156203i() {
        return f198395m;
    }

    public static qh2 valueOf(String str) {
        return (qh2) Enum.valueOf(qh2.class, str);
    }

    public static qh2[] values() {
        return (qh2[]) f198394l.clone();
    }

    @NotNull
    /* renamed from: l, reason: from getter */
    public final String getRawValue() {
        return this.rawValue;
    }
}
