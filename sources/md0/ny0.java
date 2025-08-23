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
/* compiled from: FlightJourneyStatus.kt */
@Metadata(m122959d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0010\u000e\n\u0002\b\f\b\u0086\u0081\u0002\u0018\u0000 \n2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\u000bB\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\b\u0010\tj\u0002\b\fj\u0002\b\rj\u0002\b\b¨\u0006\u000e"}, m122960d2 = {"Lmd0/ny0;", "", "", "rawValue", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "d", "Ljava/lang/String;", "i", "()Ljava/lang/String;", "e", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "g", "h", "bex-api-schema_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes17.dex */
public final class ny0 {

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE;

    /* renamed from: f */
    @NotNull
    public static final C46474g0 f196695f;

    /* renamed from: g */
    public static final ny0 f196696g = new ny0("FAILURE", 0, "FAILURE");

    /* renamed from: h */
    public static final ny0 f196697h = new ny0(ReviewsScreenConstantsKt.OFFER_MESSAGE_THEME_SUCCESS, 1, ReviewsScreenConstantsKt.OFFER_MESSAGE_THEME_SUCCESS);

    /* renamed from: i */
    public static final ny0 f196698i = new ny0("UNKNOWN__", 2, "UNKNOWN__");

    /* renamed from: j */
    public static final /* synthetic */ ny0[] f196699j;

    /* renamed from: k */
    public static final /* synthetic */ EnumEntries f196700k;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final String rawValue;

    /* compiled from: FlightJourneyStatus.kt */
    @Metadata(m122959d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, m122960d2 = {"Lmd0/ny0$a;", "", "<init>", "()V", "", "rawValue", "Lmd0/ny0;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Ljava/lang/String;)Lmd0/ny0;", "bex-api-schema_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: md0.ny0$a, reason: from kotlin metadata */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        /* renamed from: a */
        public final ny0 m154734a(@NotNull String rawValue) {
            ny0 next;
            Intrinsics.checkNotNullParameter(rawValue, "rawValue");
            Iterator<ny0> it = ny0.m154732b().iterator();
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
            ny0 ny0Var = next;
            return ny0Var == null ? ny0.f196698i : ny0Var;
        }

        public Companion() {
        }
    }

    static {
        ny0[] ny0VarArrM154731a = m154731a();
        f196699j = ny0VarArrM154731a;
        f196700k = EnumEntriesKt.m123683a(ny0VarArrM154731a);
        INSTANCE = new Companion(null);
        f196695f = new C46474g0("FlightJourneyStatus", C41063f.m123530q("FAILURE", ReviewsScreenConstantsKt.OFFER_MESSAGE_THEME_SUCCESS));
    }

    public ny0(String str, int i14, String str2) {
        this.rawValue = str2;
    }

    /* renamed from: a */
    public static final /* synthetic */ ny0[] m154731a() {
        return new ny0[]{f196696g, f196697h, f196698i};
    }

    @NotNull
    /* renamed from: b */
    public static EnumEntries<ny0> m154732b() {
        return f196700k;
    }

    public static ny0 valueOf(String str) {
        return (ny0) Enum.valueOf(ny0.class, str);
    }

    public static ny0[] values() {
        return (ny0[]) f196699j.clone();
    }

    @NotNull
    /* renamed from: i, reason: from getter */
    public final String getRawValue() {
        return this.rawValue;
    }
}
