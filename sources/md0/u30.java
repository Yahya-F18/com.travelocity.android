package md0;

import com.expedia.flights.results.oneKeyLoyalty.presentation.view.OneKeyLoyaltyFragment;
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
/* compiled from: CommunicationPreferencesOptionsType.kt */
@Metadata(m122959d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0010\u000e\n\u0002\b\u001f\b\u0086\u0081\u0002\u0018\u0000 \n2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\u000bB\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\b\u0010\tj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010j\u0002\b\bj\u0002\b\u0011j\u0002\b\u0012j\u0002\b\u0013j\u0002\b\u0014j\u0002\b\u0015j\u0002\b\u0016j\u0002\b\u0017j\u0002\b\u0018j\u0002\b\u0019j\u0002\b\u001aj\u0002\b\u001bj\u0002\b\u001cj\u0002\b\u001dj\u0002\b\u001ej\u0002\b\u001fj\u0002\b ¨\u0006!"}, m122960d2 = {"Lmd0/u30;", "", "", "rawValue", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "d", "Ljava/lang/String;", "l", "()Ljava/lang/String;", "e", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "g", "h", "i", "j", "k", "m", "n", "o", "p", "q", "r", "s", "t", "u", Defaults.ABLY_VERSION_PARAM, "w", "x", "y", "z", "A", "B", "bex-api-schema_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes17.dex */
public final class u30 {

    /* renamed from: C */
    public static final /* synthetic */ u30[] f201960C;

    /* renamed from: D */
    public static final /* synthetic */ EnumEntries f201961D;

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE;

    /* renamed from: f */
    @NotNull
    public static final C46474g0 f201963f;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final String rawValue;

    /* renamed from: g */
    public static final u30 f201964g = new u30("ACCOUNT_SUPPORT", 0, "ACCOUNT_SUPPORT");

    /* renamed from: h */
    public static final u30 f201965h = new u30("COMMUNICATION_PREFERENCES_EXPEDIA", 1, "COMMUNICATION_PREFERENCES_EXPEDIA");

    /* renamed from: i */
    public static final u30 f201966i = new u30("COMMUNICATION_PREFERENCES_HOTELS", 2, "COMMUNICATION_PREFERENCES_HOTELS");

    /* renamed from: j */
    public static final u30 f201967j = new u30("COMMUNICATION_PREFERENCES_VRBO", 3, "COMMUNICATION_PREFERENCES_VRBO");

    /* renamed from: k */
    public static final u30 f201968k = new u30("COMMUNICATION_PREFERENCES_WOTIF", 4, "COMMUNICATION_PREFERENCES_WOTIF");

    /* renamed from: l */
    public static final u30 f201969l = new u30("CONFIRMATION_AND_CRITICAL_UPDATES", 5, "CONFIRMATION_AND_CRITICAL_UPDATES");

    /* renamed from: m */
    public static final u30 f201970m = new u30(OneKeyLoyaltyFragment.DEFAULT, 6, OneKeyLoyaltyFragment.DEFAULT);

    /* renamed from: n */
    public static final u30 f201971n = new u30("MANAGE_EMAIL_PREFERENCE", 7, "MANAGE_EMAIL_PREFERENCE");

    /* renamed from: o */
    public static final u30 f201972o = new u30("OFFERS_AND_INSPIRATION", 8, "OFFERS_AND_INSPIRATION");

    /* renamed from: p */
    public static final u30 f201973p = new u30("ONE_KEY", 9, "ONE_KEY");

    /* renamed from: q */
    public static final u30 f201974q = new u30("ONE_KEY_MONTHLY_STATEMENTS", 10, "ONE_KEY_MONTHLY_STATEMENTS");

    /* renamed from: r */
    public static final u30 f201975r = new u30("PARTNERS_OFFERS_WITH_US", 11, "PARTNERS_OFFERS_WITH_US");

    /* renamed from: s */
    public static final u30 f201976s = new u30("PERSONALIZED_TRIP_RECOMMENDATIONS", 12, "PERSONALIZED_TRIP_RECOMMENDATIONS");

    /* renamed from: t */
    public static final u30 f201977t = new u30("PRIVACY_STATEMENT", 13, "PRIVACY_STATEMENT");

    /* renamed from: u */
    public static final u30 f201978u = new u30("REVIEWS", 14, "REVIEWS");

    /* renamed from: v */
    public static final u30 f201979v = new u30("SURVEYS", 15, "SURVEYS");

    /* renamed from: w */
    public static final u30 f201980w = new u30("THE_TRAVEL_EDIT", 16, "THE_TRAVEL_EDIT");

    /* renamed from: x */
    public static final u30 f201981x = new u30("TRIP_BOARD_ACTIVITY", 17, "TRIP_BOARD_ACTIVITY");

    /* renamed from: y */
    public static final u30 f201982y = new u30("TRIP_PLANNING_ASSISTANCE", 18, "TRIP_PLANNING_ASSISTANCE");

    /* renamed from: z */
    public static final u30 f201983z = new u30("UNSUB_ALL", 19, "UNSUB_ALL");

    /* renamed from: A */
    public static final u30 f201958A = new u30("UNSUB_OTHER_EMAILS", 20, "UNSUB_OTHER_EMAILS");

    /* renamed from: B */
    public static final u30 f201959B = new u30("UNKNOWN__", 21, "UNKNOWN__");

    /* compiled from: CommunicationPreferencesOptionsType.kt */
    @Metadata(m122959d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bR\u0017\u0010\n\u001a\u00020\t8\u0006¢\u0006\f\n\u0004\b\n\u0010\u000b\u001a\u0004\b\f\u0010\r¨\u0006\u000e"}, m122960d2 = {"Lmd0/u30$a;", "", "<init>", "()V", "", "rawValue", "Lmd0/u30;", "b", "(Ljava/lang/String;)Lmd0/u30;", "Lma/g0;", "type", "Lma/g0;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Lma/g0;", "bex-api-schema_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: md0.u30$a, reason: from kotlin metadata */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        /* renamed from: a */
        public final C46474g0 m158939a() {
            return u30.f201963f;
        }

        @NotNull
        /* renamed from: b */
        public final u30 m158940b(@NotNull String rawValue) {
            u30 next;
            Intrinsics.checkNotNullParameter(rawValue, "rawValue");
            Iterator<u30> it = u30.m158937i().iterator();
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
            u30 u30Var = next;
            return u30Var == null ? u30.f201959B : u30Var;
        }

        public Companion() {
        }
    }

    static {
        u30[] u30VarArrM158935a = m158935a();
        f201960C = u30VarArrM158935a;
        f201961D = EnumEntriesKt.m123683a(u30VarArrM158935a);
        INSTANCE = new Companion(null);
        f201963f = new C46474g0("CommunicationPreferencesOptionsType", C41063f.m123530q("ACCOUNT_SUPPORT", "COMMUNICATION_PREFERENCES_EXPEDIA", "COMMUNICATION_PREFERENCES_HOTELS", "COMMUNICATION_PREFERENCES_VRBO", "COMMUNICATION_PREFERENCES_WOTIF", "CONFIRMATION_AND_CRITICAL_UPDATES", OneKeyLoyaltyFragment.DEFAULT, "MANAGE_EMAIL_PREFERENCE", "OFFERS_AND_INSPIRATION", "ONE_KEY", "ONE_KEY_MONTHLY_STATEMENTS", "PARTNERS_OFFERS_WITH_US", "PERSONALIZED_TRIP_RECOMMENDATIONS", "PRIVACY_STATEMENT", "REVIEWS", "SURVEYS", "THE_TRAVEL_EDIT", "TRIP_BOARD_ACTIVITY", "TRIP_PLANNING_ASSISTANCE", "UNSUB_ALL", "UNSUB_OTHER_EMAILS"));
    }

    public u30(String str, int i14, String str2) {
        this.rawValue = str2;
    }

    /* renamed from: a */
    public static final /* synthetic */ u30[] m158935a() {
        return new u30[]{f201964g, f201965h, f201966i, f201967j, f201968k, f201969l, f201970m, f201971n, f201972o, f201973p, f201974q, f201975r, f201976s, f201977t, f201978u, f201979v, f201980w, f201981x, f201982y, f201983z, f201958A, f201959B};
    }

    @NotNull
    /* renamed from: i */
    public static EnumEntries<u30> m158937i() {
        return f201961D;
    }

    public static u30 valueOf(String str) {
        return (u30) Enum.valueOf(u30.class, str);
    }

    public static u30[] values() {
        return (u30[]) f201960C.clone();
    }

    @NotNull
    /* renamed from: l, reason: from getter */
    public final String getRawValue() {
        return this.rawValue;
    }
}
