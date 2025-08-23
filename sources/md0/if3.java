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
/* compiled from: SignalType.kt */
@Metadata(m122959d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0010\u000e\n\u0002\b\u001e\b\u0086\u0081\u0002\u0018\u0000 \n2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\u000bB\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\b\u0010\tj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010j\u0002\b\bj\u0002\b\u0011j\u0002\b\u0012j\u0002\b\u0013j\u0002\b\u0014j\u0002\b\u0015j\u0002\b\u0016j\u0002\b\u0017j\u0002\b\u0018j\u0002\b\u0019j\u0002\b\u001aj\u0002\b\u001bj\u0002\b\u001cj\u0002\b\u001dj\u0002\b\u001ej\u0002\b\u001f¨\u0006 "}, m122960d2 = {"Lmd0/if3;", "", "", "rawValue", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "d", "Ljava/lang/String;", "l", "()Ljava/lang/String;", "e", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "g", "h", "i", "j", "k", "m", "n", "o", "p", "q", "r", "s", "t", "u", Defaults.ABLY_VERSION_PARAM, "w", "x", "y", "z", "A", "bex-api-schema_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes17.dex */
public final class if3 {

    /* renamed from: B */
    public static final /* synthetic */ if3[] f192932B;

    /* renamed from: C */
    public static final /* synthetic */ EnumEntries f192933C;

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE;

    /* renamed from: f */
    @NotNull
    public static final C46474g0 f192935f;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final String rawValue;

    /* renamed from: g */
    public static final if3 f192936g = new if3("BOOKING_SUCCESS", 0, "BOOKING_SUCCESS");

    /* renamed from: h */
    public static final if3 f192937h = new if3("CONFIGURATION_ADDED", 1, "CONFIGURATION_ADDED");

    /* renamed from: i */
    public static final if3 f192938i = new if3("DUPLICATE_REQUEST", 2, "DUPLICATE_REQUEST");

    /* renamed from: j */
    public static final if3 f192939j = new if3("INVALID_EMAIL", 3, "INVALID_EMAIL");

    /* renamed from: k */
    public static final if3 f192940k = new if3("OFFER_ADDED", 4, "OFFER_ADDED");

    /* renamed from: l */
    public static final if3 f192941l = new if3("OFFER_CHANGED", 5, "OFFER_CHANGED");

    /* renamed from: m */
    public static final if3 f192942m = new if3("OFFER_REMOVED", 6, "OFFER_REMOVED");

    /* renamed from: n */
    public static final if3 f192943n = new if3("OFFER_UNAVAILABLE", 7, "OFFER_UNAVAILABLE");

    /* renamed from: o */
    public static final if3 f192944o = new if3("OPERATION_FAILED", 8, "OPERATION_FAILED");

    /* renamed from: p */
    public static final if3 f192945p = new if3("PAYMENT_ERROR", 9, "PAYMENT_ERROR");

    /* renamed from: q */
    public static final if3 f192946q = new if3("PAYMENT_METHODS_APPLIED", 10, "PAYMENT_METHODS_APPLIED");

    /* renamed from: r */
    public static final if3 f192947r = new if3("PAYMENT_METHOD_UPDATED", 11, "PAYMENT_METHOD_UPDATED");

    /* renamed from: s */
    public static final if3 f192948s = new if3("PRICE_ADJUSTED", 12, "PRICE_ADJUSTED");

    /* renamed from: t */
    public static final if3 f192949t = new if3("PRICE_CHANGED", 13, "PRICE_CHANGED");

    /* renamed from: u */
    public static final if3 f192950u = new if3("REQUEST_CONFLICT", 14, "REQUEST_CONFLICT");

    /* renamed from: v */
    public static final if3 f192951v = new if3("SESSION_EXPIRED", 15, "SESSION_EXPIRED");

    /* renamed from: w */
    public static final if3 f192952w = new if3("SESSION_TOKEN_UPDATED", 16, "SESSION_TOKEN_UPDATED");

    /* renamed from: x */
    public static final if3 f192953x = new if3("SIGNAL_TYPE_INVALID", 17, "SIGNAL_TYPE_INVALID");

    /* renamed from: y */
    public static final if3 f192954y = new if3("UNRECOGNIZED", 18, "UNRECOGNIZED");

    /* renamed from: z */
    public static final if3 f192955z = new if3("UNRECOVERABLE_FAILURE", 19, "UNRECOVERABLE_FAILURE");

    /* renamed from: A */
    public static final if3 f192931A = new if3("UNKNOWN__", 20, "UNKNOWN__");

    /* compiled from: SignalType.kt */
    @Metadata(m122959d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bR\u0017\u0010\n\u001a\u00020\t8\u0006¢\u0006\f\n\u0004\b\n\u0010\u000b\u001a\u0004\b\f\u0010\r¨\u0006\u000e"}, m122960d2 = {"Lmd0/if3$a;", "", "<init>", "()V", "", "rawValue", "Lmd0/if3;", "b", "(Ljava/lang/String;)Lmd0/if3;", "Lma/g0;", "type", "Lma/g0;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Lma/g0;", "bex-api-schema_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: md0.if3$a, reason: from kotlin metadata */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        /* renamed from: a */
        public final C46474g0 m151599a() {
            return if3.f192935f;
        }

        @NotNull
        /* renamed from: b */
        public final if3 m151600b(@NotNull String rawValue) {
            if3 next;
            Intrinsics.checkNotNullParameter(rawValue, "rawValue");
            Iterator<if3> it = if3.m151597i().iterator();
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
            if3 if3Var = next;
            return if3Var == null ? if3.f192931A : if3Var;
        }

        public Companion() {
        }
    }

    static {
        if3[] if3VarArrM151595a = m151595a();
        f192932B = if3VarArrM151595a;
        f192933C = EnumEntriesKt.m123683a(if3VarArrM151595a);
        INSTANCE = new Companion(null);
        f192935f = new C46474g0("SignalType", C41063f.m123530q("BOOKING_SUCCESS", "CONFIGURATION_ADDED", "DUPLICATE_REQUEST", "INVALID_EMAIL", "OFFER_ADDED", "OFFER_CHANGED", "OFFER_REMOVED", "OFFER_UNAVAILABLE", "OPERATION_FAILED", "PAYMENT_ERROR", "PAYMENT_METHODS_APPLIED", "PAYMENT_METHOD_UPDATED", "PRICE_ADJUSTED", "PRICE_CHANGED", "REQUEST_CONFLICT", "SESSION_EXPIRED", "SESSION_TOKEN_UPDATED", "SIGNAL_TYPE_INVALID", "UNRECOGNIZED", "UNRECOVERABLE_FAILURE"));
    }

    public if3(String str, int i14, String str2) {
        this.rawValue = str2;
    }

    /* renamed from: a */
    public static final /* synthetic */ if3[] m151595a() {
        return new if3[]{f192936g, f192937h, f192938i, f192939j, f192940k, f192941l, f192942m, f192943n, f192944o, f192945p, f192946q, f192947r, f192948s, f192949t, f192950u, f192951v, f192952w, f192953x, f192954y, f192955z, f192931A};
    }

    @NotNull
    /* renamed from: i */
    public static EnumEntries<if3> m151597i() {
        return f192933C;
    }

    public static if3 valueOf(String str) {
        return (if3) Enum.valueOf(if3.class, str);
    }

    public static if3[] values() {
        return (if3[]) f192932B.clone();
    }

    @NotNull
    /* renamed from: l, reason: from getter */
    public final String getRawValue() {
        return this.rawValue;
    }
}
