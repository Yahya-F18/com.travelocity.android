package md0;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import io.ably.lib.transport.Defaults;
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
/* compiled from: InsurtechCommonErrorType.kt */
@Metadata(m122959d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0010\u000e\n\u0002\b \b\u0086\u0081\u0002\u0018\u0000 \n2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\u000bB\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\b\u0010\tj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010j\u0002\b\bj\u0002\b\u0011j\u0002\b\u0012j\u0002\b\u0013j\u0002\b\u0014j\u0002\b\u0015j\u0002\b\u0016j\u0002\b\u0017j\u0002\b\u0018j\u0002\b\u0019j\u0002\b\u001aj\u0002\b\u001bj\u0002\b\u001cj\u0002\b\u001dj\u0002\b\u001ej\u0002\b\u001fj\u0002\b j\u0002\b!¨\u0006\""}, m122960d2 = {"Lmd0/yr1;", "", "", "rawValue", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "d", "Ljava/lang/String;", "l", "()Ljava/lang/String;", "e", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "g", "h", "i", "j", "k", "m", "n", "o", "p", "q", "r", "s", "t", "u", Defaults.ABLY_VERSION_PARAM, "w", "x", "y", "z", "A", "B", "C", "bex-api-schema_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes17.dex */
public final class yr1 {

    /* renamed from: D */
    public static final /* synthetic */ yr1[] f206919D;

    /* renamed from: E */
    public static final /* synthetic */ EnumEntries f206920E;

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE;

    /* renamed from: f */
    @NotNull
    public static final C46474g0 f206922f;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final String rawValue;

    /* renamed from: g */
    public static final yr1 f206923g = new yr1("ABACUS_DISABLED_FOR_USER", 0, "ABACUS_DISABLED_FOR_USER");

    /* renamed from: h */
    public static final yr1 f206924h = new yr1("ANONYMOUS_TRIP_USER", 1, "ANONYMOUS_TRIP_USER");

    /* renamed from: i */
    public static final yr1 f206925i = new yr1("BOOKING_CANCELLED", 2, "BOOKING_CANCELLED");

    /* renamed from: j */
    public static final yr1 f206926j = new yr1("CHANGE_RESIDENCY_FAILURE", 3, "CHANGE_RESIDENCY_FAILURE");

    /* renamed from: k */
    public static final yr1 f206927k = new yr1("ERROR_CARD_LIMIT", 4, "ERROR_CARD_LIMIT");

    /* renamed from: l */
    public static final yr1 f206928l = new yr1("ERROR_MAPPING_PAYMENT_INSTRUMENT_DETAILS", 5, "ERROR_MAPPING_PAYMENT_INSTRUMENT_DETAILS");

    /* renamed from: m */
    public static final yr1 f206929m = new yr1("ERROR_OMS_RECOVERABLE", 6, "ERROR_OMS_RECOVERABLE");

    /* renamed from: n */
    public static final yr1 f206930n = new yr1("FAILURE_SELECT_INSURANCE_PRODUCT", 7, "FAILURE_SELECT_INSURANCE_PRODUCT");

    /* renamed from: o */
    public static final yr1 f206931o = new yr1("INSURANCE_ADD_FAILURE", 8, "INSURANCE_ADD_FAILURE");

    /* renamed from: p */
    public static final yr1 f206932p = new yr1("INSURANCE_ALREADY_PURCHASED", 9, "INSURANCE_ALREADY_PURCHASED");

    /* renamed from: q */
    public static final yr1 f206933q = new yr1("INSURANCE_OFFER_EXPIRED", 10, "INSURANCE_OFFER_EXPIRED");

    /* renamed from: r */
    public static final yr1 f206934r = new yr1("INVALID_ACCOUNT_NUMBER", 11, "INVALID_ACCOUNT_NUMBER");

    /* renamed from: s */
    public static final yr1 f206935s = new yr1("INVALID_EDGE_TOKEN", 12, "INVALID_EDGE_TOKEN");

    /* renamed from: t */
    public static final yr1 f206936t = new yr1("INVALID_EXPIRATION_DATE", 13, "INVALID_EXPIRATION_DATE");

    /* renamed from: u */
    public static final yr1 f206937u = new yr1("INVALID_FORM", 14, "INVALID_FORM");

    /* renamed from: v */
    public static final yr1 f206938v = new yr1("NO_PRODUCT_FOUND", 15, "NO_PRODUCT_FOUND");

    /* renamed from: w */
    public static final yr1 f206939w = new yr1("PAYMENT_CARD_ISSUE", 16, "PAYMENT_CARD_ISSUE");

    /* renamed from: x */
    public static final yr1 f206940x = new yr1("PAYMENT_SESSION_SERVICE_ERROR", 17, "PAYMENT_SESSION_SERVICE_ERROR");

    /* renamed from: y */
    public static final yr1 f206941y = new yr1("RESPONSE_ID_NOT_FOUND_IN_RECORD", 18, "RESPONSE_ID_NOT_FOUND_IN_RECORD");

    /* renamed from: z */
    public static final yr1 f206942z = new yr1("UNKNOWN_ERROR", 19, "UNKNOWN_ERROR");

    /* renamed from: A */
    public static final yr1 f206916A = new yr1("USER_ACCOUNT_MISMATCH", 20, "USER_ACCOUNT_MISMATCH");

    /* renamed from: B */
    public static final yr1 f206917B = new yr1("USER_BUCKETED_FOR_LEGACY_PAGE", 21, "USER_BUCKETED_FOR_LEGACY_PAGE");

    /* renamed from: C */
    public static final yr1 f206918C = new yr1("UNKNOWN__", 22, "UNKNOWN__");

    /* compiled from: InsurtechCommonErrorType.kt */
    @Metadata(m122959d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bR\u0017\u0010\n\u001a\u00020\t8\u0006¢\u0006\f\n\u0004\b\n\u0010\u000b\u001a\u0004\b\f\u0010\r¨\u0006\u000e"}, m122960d2 = {"Lmd0/yr1$a;", "", "<init>", "()V", "", "rawValue", "Lmd0/yr1;", "b", "(Ljava/lang/String;)Lmd0/yr1;", "Lma/g0;", "type", "Lma/g0;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Lma/g0;", "bex-api-schema_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: md0.yr1$a, reason: from kotlin metadata */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        /* renamed from: a */
        public final C46474g0 m162973a() {
            return yr1.f206922f;
        }

        @NotNull
        /* renamed from: b */
        public final yr1 m162974b(@NotNull String rawValue) {
            yr1 next;
            Intrinsics.checkNotNullParameter(rawValue, "rawValue");
            Iterator<yr1> it = yr1.m162971i().iterator();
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
            yr1 yr1Var = next;
            return yr1Var == null ? yr1.f206918C : yr1Var;
        }

        public Companion() {
        }
    }

    static {
        yr1[] yr1VarArrM162969a = m162969a();
        f206919D = yr1VarArrM162969a;
        f206920E = EnumEntriesKt.m123683a(yr1VarArrM162969a);
        INSTANCE = new Companion(null);
        f206922f = new C46474g0("InsurtechCommonErrorType", C41063f.m123530q("ABACUS_DISABLED_FOR_USER", "ANONYMOUS_TRIP_USER", "BOOKING_CANCELLED", "CHANGE_RESIDENCY_FAILURE", "ERROR_CARD_LIMIT", "ERROR_MAPPING_PAYMENT_INSTRUMENT_DETAILS", "ERROR_OMS_RECOVERABLE", "FAILURE_SELECT_INSURANCE_PRODUCT", "INSURANCE_ADD_FAILURE", "INSURANCE_ALREADY_PURCHASED", "INSURANCE_OFFER_EXPIRED", "INVALID_ACCOUNT_NUMBER", "INVALID_EDGE_TOKEN", "INVALID_EXPIRATION_DATE", "INVALID_FORM", "NO_PRODUCT_FOUND", "PAYMENT_CARD_ISSUE", "PAYMENT_SESSION_SERVICE_ERROR", "RESPONSE_ID_NOT_FOUND_IN_RECORD", "UNKNOWN_ERROR", "USER_ACCOUNT_MISMATCH", "USER_BUCKETED_FOR_LEGACY_PAGE"));
    }

    public yr1(String str, int i14, String str2) {
        this.rawValue = str2;
    }

    /* renamed from: a */
    public static final /* synthetic */ yr1[] m162969a() {
        return new yr1[]{f206923g, f206924h, f206925i, f206926j, f206927k, f206928l, f206929m, f206930n, f206931o, f206932p, f206933q, f206934r, f206935s, f206936t, f206937u, f206938v, f206939w, f206940x, f206941y, f206942z, f206916A, f206917B, f206918C};
    }

    @NotNull
    /* renamed from: i */
    public static EnumEntries<yr1> m162971i() {
        return f206920E;
    }

    public static yr1 valueOf(String str) {
        return (yr1) Enum.valueOf(yr1.class, str);
    }

    public static yr1[] values() {
        return (yr1[]) f206919D.clone();
    }

    @NotNull
    /* renamed from: l, reason: from getter */
    public final String getRawValue() {
        return this.rawValue;
    }
}
