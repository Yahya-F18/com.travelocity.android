package md0;

import com.expedia.bookings.reviews.ReviewsScreenConstantsKt;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.util.Iterator;
import java.util.List;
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
/* compiled from: LodgingPriceInsightTrackingToastType.kt */
@Metadata(m122959d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0010\u000e\n\u0002\b\r\b\u0086\u0081\u0002\u0018\u0000 \n2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\u000bB\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\b\u0010\tj\u0002\b\fj\u0002\b\rj\u0002\b\u000e¨\u0006\u000f"}, m122960d2 = {"Lmd0/n22;", "", "", "rawValue", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "d", "Ljava/lang/String;", "l", "()Ljava/lang/String;", "e", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "g", "h", "i", "bex-api-schema_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes17.dex */
public final class n22 {

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE;

    /* renamed from: f */
    @NotNull
    public static final C46474g0 f196135f;

    /* renamed from: g */
    public static final n22 f196136g = new n22("ERROR", 0, "ERROR");

    /* renamed from: h */
    public static final n22 f196137h = new n22(ReviewsScreenConstantsKt.OFFER_MESSAGE_THEME_SUCCESS, 1, ReviewsScreenConstantsKt.OFFER_MESSAGE_THEME_SUCCESS);

    /* renamed from: i */
    public static final n22 f196138i = new n22("UNKNOWN__", 2, "UNKNOWN__");

    /* renamed from: j */
    public static final /* synthetic */ n22[] f196139j;

    /* renamed from: k */
    public static final /* synthetic */ EnumEntries f196140k;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final String rawValue;

    /* compiled from: LodgingPriceInsightTrackingToastType.kt */
    @Metadata(m122959d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004H\u0007¢\u0006\u0004\b\u0006\u0010\u0007J\u0015\u0010\n\u001a\u00020\u00052\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bR\u0017\u0010\r\u001a\u00020\f8\u0006¢\u0006\f\n\u0004\b\r\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00050\u00118F¢\u0006\u0006\u001a\u0004\b\u0012\u0010\u0013¨\u0006\u0015"}, m122960d2 = {"Lmd0/n22$a;", "", "<init>", "()V", "", "Lmd0/n22;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "()[Lmd0/n22;", "", "rawValue", "d", "(Ljava/lang/String;)Lmd0/n22;", "Lma/g0;", "type", "Lma/g0;", "b", "()Lma/g0;", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Ljava/util/List;", "knownEntries", "bex-api-schema_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: md0.n22$a, reason: from kotlin metadata */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        /* renamed from: a */
        public final List<n22> m154198a() {
            return C41063f.m123530q(n22.f196136g, n22.f196137h);
        }

        @NotNull
        /* renamed from: b */
        public final C46474g0 m154199b() {
            return n22.f196135f;
        }

        @Deprecated
        @NotNull
        /* renamed from: c */
        public final n22[] m154200c() {
            return (n22[]) m154198a().toArray(new n22[0]);
        }

        @NotNull
        /* renamed from: d */
        public final n22 m154201d(@NotNull String rawValue) {
            n22 next;
            Intrinsics.checkNotNullParameter(rawValue, "rawValue");
            Iterator<n22> it = n22.m154196i().iterator();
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
            n22 n22Var = next;
            return n22Var == null ? n22.f196138i : n22Var;
        }

        public Companion() {
        }
    }

    static {
        n22[] n22VarArrM154194a = m154194a();
        f196139j = n22VarArrM154194a;
        f196140k = EnumEntriesKt.m123683a(n22VarArrM154194a);
        INSTANCE = new Companion(null);
        f196135f = new C46474g0("LodgingPriceInsightTrackingToastType", C41063f.m123530q("ERROR", ReviewsScreenConstantsKt.OFFER_MESSAGE_THEME_SUCCESS));
    }

    public n22(String str, int i14, String str2) {
        this.rawValue = str2;
    }

    /* renamed from: a */
    public static final /* synthetic */ n22[] m154194a() {
        return new n22[]{f196136g, f196137h, f196138i};
    }

    @NotNull
    /* renamed from: i */
    public static EnumEntries<n22> m154196i() {
        return f196140k;
    }

    public static n22 valueOf(String str) {
        return (n22) Enum.valueOf(n22.class, str);
    }

    public static n22[] values() {
        return (n22[]) f196139j.clone();
    }

    @NotNull
    /* renamed from: l, reason: from getter */
    public final String getRawValue() {
        return this.rawValue;
    }
}
