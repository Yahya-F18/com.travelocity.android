package md0;

import com.expedia.bookings.reviews.ReviewsScreenConstantsKt;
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
/* compiled from: NotificationType.kt */
@Metadata(m122959d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0010\u000e\n\u0002\b&\b\u0086\u0081\u0002\u0018\u0000 \n2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\u000bB\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\b\u0010\tj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010j\u0002\b\bj\u0002\b\u0011j\u0002\b\u0012j\u0002\b\u0013j\u0002\b\u0014j\u0002\b\u0015j\u0002\b\u0016j\u0002\b\u0017j\u0002\b\u0018j\u0002\b\u0019j\u0002\b\u001aj\u0002\b\u001bj\u0002\b\u001cj\u0002\b\u001dj\u0002\b\u001ej\u0002\b\u001fj\u0002\b j\u0002\b!j\u0002\b\"j\u0002\b#j\u0002\b$j\u0002\b%j\u0002\b&j\u0002\b'¨\u0006("}, m122960d2 = {"Lmd0/sf2;", "", "", "rawValue", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "d", "Ljava/lang/String;", "l", "()Ljava/lang/String;", "e", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "g", "h", "i", "j", "k", "m", "n", "o", "p", "q", "r", "s", "t", "u", Defaults.ABLY_VERSION_PARAM, "w", "x", "y", "z", "A", "B", "C", "D", "E", "F", "G", "H", "I", "bex-api-schema_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes17.dex */
public final class sf2 {

    /* renamed from: J */
    public static final /* synthetic */ sf2[] f200743J;

    /* renamed from: K */
    public static final /* synthetic */ EnumEntries f200744K;

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE;

    /* renamed from: f */
    @NotNull
    public static final C46474g0 f200746f;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final String rawValue;

    /* renamed from: g */
    public static final sf2 f200747g = new sf2("ALERT", 0, "ALERT");

    /* renamed from: h */
    public static final sf2 f200748h = new sf2("APP_DOWNLOAD", 1, "APP_DOWNLOAD");

    /* renamed from: i */
    public static final sf2 f200749i = new sf2("APP_HERO", 2, "APP_HERO");

    /* renamed from: j */
    public static final sf2 f200750j = new sf2("BOTTOM_SHEET", 3, "BOTTOM_SHEET");

    /* renamed from: k */
    public static final sf2 f200751k = new sf2("BOTTOM_SHEET_COBRAND", 4, "BOTTOM_SHEET_COBRAND");

    /* renamed from: l */
    public static final sf2 f200752l = new sf2("CENTERED_SHEET", 5, "CENTERED_SHEET");

    /* renamed from: m */
    public static final sf2 f200753m = new sf2("CITI_COBRAND", 6, "CITI_COBRAND");

    /* renamed from: n */
    public static final sf2 f200754n = new sf2("CITI_COBRAND_VERTICAL", 7, "CITI_COBRAND_VERTICAL");

    /* renamed from: o */
    public static final sf2 f200755o = new sf2("CLEANLINESS", 8, "CLEANLINESS");

    /* renamed from: p */
    public static final sf2 f200756p = new sf2("CONFIGURABLE", 9, "CONFIGURABLE");

    /* renamed from: q */
    public static final sf2 f200757q = new sf2("ERROR", 10, "ERROR");

    /* renamed from: r */
    public static final sf2 f200758r = new sf2("FULL_PAGE", 11, "FULL_PAGE");

    /* renamed from: s */
    public static final sf2 f200759s = new sf2("FULL_SHEET", 12, "FULL_SHEET");

    /* renamed from: t */
    public static final sf2 f200760t = new sf2("FULL_SHEET_MEDIA", 13, "FULL_SHEET_MEDIA");

    /* renamed from: u */
    public static final sf2 f200761u = new sf2("GENERIC", 14, "GENERIC");

    /* renamed from: v */
    public static final sf2 f200762v = new sf2("HEADER", 15, "HEADER");

    /* renamed from: w */
    public static final sf2 f200763w = new sf2("INBOX", 16, "INBOX");

    /* renamed from: x */
    public static final sf2 f200764x = new sf2("MAD_MARQUEE", 17, "MAD_MARQUEE");

    /* renamed from: y */
    public static final sf2 f200765y = new sf2(ReviewsScreenConstantsKt.DEFAULT_HOTEL_GALLERY_CODE, 18, ReviewsScreenConstantsKt.DEFAULT_HOTEL_GALLERY_CODE);

    /* renamed from: z */
    public static final sf2 f200766z = new sf2("ONETRUST", 19, "ONETRUST");

    /* renamed from: A */
    public static final sf2 f200734A = new sf2("ONE_KEY", 20, "ONE_KEY");

    /* renamed from: B */
    public static final sf2 f200735B = new sf2("OSANO", 21, "OSANO");

    /* renamed from: C */
    public static final sf2 f200736C = new sf2("POPOVER", 22, "POPOVER");

    /* renamed from: D */
    public static final sf2 f200737D = new sf2("RAF_BANNER", 23, "RAF_BANNER");

    /* renamed from: E */
    public static final sf2 f200738E = new sf2("TAKEOVER", 24, "TAKEOVER");

    /* renamed from: F */
    public static final sf2 f200739F = new sf2("TRAVEL_ADVISORY", 25, "TRAVEL_ADVISORY");

    /* renamed from: G */
    public static final sf2 f200740G = new sf2("TRUST_MSG_BANNER", 26, "TRUST_MSG_BANNER");

    /* renamed from: H */
    public static final sf2 f200741H = new sf2("UNRECOVERABLE_ERROR", 27, "UNRECOVERABLE_ERROR");

    /* renamed from: I */
    public static final sf2 f200742I = new sf2("UNKNOWN__", 28, "UNKNOWN__");

    /* compiled from: NotificationType.kt */
    @Metadata(m122959d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bR\u0017\u0010\n\u001a\u00020\t8\u0006¢\u0006\f\n\u0004\b\n\u0010\u000b\u001a\u0004\b\f\u0010\r¨\u0006\u000e"}, m122960d2 = {"Lmd0/sf2$a;", "", "<init>", "()V", "", "rawValue", "Lmd0/sf2;", "b", "(Ljava/lang/String;)Lmd0/sf2;", "Lma/g0;", "type", "Lma/g0;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Lma/g0;", "bex-api-schema_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: md0.sf2$a, reason: from kotlin metadata */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        /* renamed from: a */
        public final C46474g0 m157968a() {
            return sf2.f200746f;
        }

        @NotNull
        /* renamed from: b */
        public final sf2 m157969b(@NotNull String rawValue) {
            sf2 next;
            Intrinsics.checkNotNullParameter(rawValue, "rawValue");
            Iterator<sf2> it = sf2.m157966i().iterator();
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
            sf2 sf2Var = next;
            return sf2Var == null ? sf2.f200742I : sf2Var;
        }

        public Companion() {
        }
    }

    static {
        sf2[] sf2VarArrM157964a = m157964a();
        f200743J = sf2VarArrM157964a;
        f200744K = EnumEntriesKt.m123683a(sf2VarArrM157964a);
        INSTANCE = new Companion(null);
        f200746f = new C46474g0("NotificationType", C41063f.m123530q("ALERT", "APP_DOWNLOAD", "APP_HERO", "BOTTOM_SHEET", "BOTTOM_SHEET_COBRAND", "CENTERED_SHEET", "CITI_COBRAND", "CITI_COBRAND_VERTICAL", "CLEANLINESS", "CONFIGURABLE", "ERROR", "FULL_PAGE", "FULL_SHEET", "FULL_SHEET_MEDIA", "GENERIC", "HEADER", "INBOX", "MAD_MARQUEE", ReviewsScreenConstantsKt.DEFAULT_HOTEL_GALLERY_CODE, "ONETRUST", "ONE_KEY", "OSANO", "POPOVER", "RAF_BANNER", "TAKEOVER", "TRAVEL_ADVISORY", "TRUST_MSG_BANNER", "UNRECOVERABLE_ERROR"));
    }

    public sf2(String str, int i14, String str2) {
        this.rawValue = str2;
    }

    /* renamed from: a */
    public static final /* synthetic */ sf2[] m157964a() {
        return new sf2[]{f200747g, f200748h, f200749i, f200750j, f200751k, f200752l, f200753m, f200754n, f200755o, f200756p, f200757q, f200758r, f200759s, f200760t, f200761u, f200762v, f200763w, f200764x, f200765y, f200766z, f200734A, f200735B, f200736C, f200737D, f200738E, f200739F, f200740G, f200741H, f200742I};
    }

    @NotNull
    /* renamed from: i */
    public static EnumEntries<sf2> m157966i() {
        return f200744K;
    }

    public static sf2 valueOf(String str) {
        return (sf2) Enum.valueOf(sf2.class, str);
    }

    public static sf2[] values() {
        return (sf2[]) f200743J.clone();
    }

    @NotNull
    /* renamed from: l, reason: from getter */
    public final String getRawValue() {
        return this.rawValue;
    }
}
