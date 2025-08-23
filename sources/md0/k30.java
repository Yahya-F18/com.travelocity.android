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
/* compiled from: CommunicationCenterOperationStatus.kt */
@Metadata(m122959d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0010\u000e\n\u0002\b\u000f\b\u0086\u0081\u0002\u0018\u0000 \n2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\u000bB\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\b\u0010\tj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010¨\u0006\u0011"}, m122960d2 = {"Lmd0/k30;", "", "", "rawValue", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "d", "Ljava/lang/String;", "l", "()Ljava/lang/String;", "e", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "g", "h", "i", "j", "k", "bex-api-schema_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes17.dex */
public final class k30 {

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE;

    /* renamed from: f */
    @NotNull
    public static final C46474g0 f194102f;

    /* renamed from: g */
    public static final k30 f194103g = new k30("GENERIC_FAILURE", 0, "GENERIC_FAILURE");

    /* renamed from: h */
    public static final k30 f194104h = new k30("INVALID_INPUT", 1, "INVALID_INPUT");

    /* renamed from: i */
    public static final k30 f194105i = new k30("SERVICE_ERROR", 2, "SERVICE_ERROR");

    /* renamed from: j */
    public static final k30 f194106j = new k30(ReviewsScreenConstantsKt.OFFER_MESSAGE_THEME_SUCCESS, 3, ReviewsScreenConstantsKt.OFFER_MESSAGE_THEME_SUCCESS);

    /* renamed from: k */
    public static final k30 f194107k = new k30("UNKNOWN__", 4, "UNKNOWN__");

    /* renamed from: l */
    public static final /* synthetic */ k30[] f194108l;

    /* renamed from: m */
    public static final /* synthetic */ EnumEntries f194109m;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final String rawValue;

    /* compiled from: CommunicationCenterOperationStatus.kt */
    @Metadata(m122959d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bR\u0017\u0010\n\u001a\u00020\t8\u0006¢\u0006\f\n\u0004\b\n\u0010\u000b\u001a\u0004\b\f\u0010\r¨\u0006\u000e"}, m122960d2 = {"Lmd0/k30$a;", "", "<init>", "()V", "", "rawValue", "Lmd0/k30;", "b", "(Ljava/lang/String;)Lmd0/k30;", "Lma/g0;", "type", "Lma/g0;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Lma/g0;", "bex-api-schema_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: md0.k30$a, reason: from kotlin metadata */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        /* renamed from: a */
        public final C46474g0 m152513a() {
            return k30.f194102f;
        }

        @NotNull
        /* renamed from: b */
        public final k30 m152514b(@NotNull String rawValue) {
            k30 next;
            Intrinsics.checkNotNullParameter(rawValue, "rawValue");
            Iterator<k30> it = k30.m152511i().iterator();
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
            k30 k30Var = next;
            return k30Var == null ? k30.f194107k : k30Var;
        }

        public Companion() {
        }
    }

    static {
        k30[] k30VarArrM152509a = m152509a();
        f194108l = k30VarArrM152509a;
        f194109m = EnumEntriesKt.m123683a(k30VarArrM152509a);
        INSTANCE = new Companion(null);
        f194102f = new C46474g0("CommunicationCenterOperationStatus", C41063f.m123530q("GENERIC_FAILURE", "INVALID_INPUT", "SERVICE_ERROR", ReviewsScreenConstantsKt.OFFER_MESSAGE_THEME_SUCCESS));
    }

    public k30(String str, int i14, String str2) {
        this.rawValue = str2;
    }

    /* renamed from: a */
    public static final /* synthetic */ k30[] m152509a() {
        return new k30[]{f194103g, f194104h, f194105i, f194106j, f194107k};
    }

    @NotNull
    /* renamed from: i */
    public static EnumEntries<k30> m152511i() {
        return f194109m;
    }

    public static k30 valueOf(String str) {
        return (k30) Enum.valueOf(k30.class, str);
    }

    public static k30[] values() {
        return (k30[]) f194108l.clone();
    }

    @NotNull
    /* renamed from: l, reason: from getter */
    public final String getRawValue() {
        return this.rawValue;
    }
}
