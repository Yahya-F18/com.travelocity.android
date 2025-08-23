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
/* compiled from: CustomerNotificationType.kt */
@Metadata(m122959d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0010\u000e\n\u0002\b\u0018\b\u0086\u0081\u0002\u0018\u0000 \n2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\u000bB\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\b\u0010\tj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010j\u0002\b\bj\u0002\b\u0011j\u0002\b\u0012j\u0002\b\u0013j\u0002\b\u0014j\u0002\b\u0015j\u0002\b\u0016j\u0002\b\u0017j\u0002\b\u0018j\u0002\b\u0019¨\u0006\u001a"}, m122960d2 = {"Lmd0/cc0;", "", "", "rawValue", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "d", "Ljava/lang/String;", "l", "()Ljava/lang/String;", "e", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "g", "h", "i", "j", "k", "m", "n", "o", "p", "q", "r", "s", "t", "u", "bex-api-schema_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes17.dex */
public final class cc0 {

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE;

    /* renamed from: f */
    @NotNull
    public static final C46474g0 f189092f;

    /* renamed from: g */
    public static final cc0 f189093g = new cc0("APP_DOWNLOAD", 0, "APP_DOWNLOAD");

    /* renamed from: h */
    public static final cc0 f189094h = new cc0("APP_HERO", 1, "APP_HERO");

    /* renamed from: i */
    public static final cc0 f189095i = new cc0("CITI_COBRAND", 2, "CITI_COBRAND");

    /* renamed from: j */
    public static final cc0 f189096j = new cc0("CITI_COBRAND_VERTICAL", 3, "CITI_COBRAND_VERTICAL");

    /* renamed from: k */
    public static final cc0 f189097k = new cc0("CLEANLINESS", 4, "CLEANLINESS");

    /* renamed from: l */
    public static final cc0 f189098l = new cc0("GDPR", 5, "GDPR");

    /* renamed from: m */
    public static final cc0 f189099m = new cc0("GENERIC", 6, "GENERIC");

    /* renamed from: n */
    public static final cc0 f189100n = new cc0("HEADER", 7, "HEADER");

    /* renamed from: o */
    public static final cc0 f189101o = new cc0("INBOX", 8, "INBOX");

    /* renamed from: p */
    public static final cc0 f189102p = new cc0("MAD_MARQUEE", 9, "MAD_MARQUEE");

    /* renamed from: q */
    public static final cc0 f189103q = new cc0(ReviewsScreenConstantsKt.DEFAULT_HOTEL_GALLERY_CODE, 10, ReviewsScreenConstantsKt.DEFAULT_HOTEL_GALLERY_CODE);

    /* renamed from: r */
    public static final cc0 f189104r = new cc0("OSANO", 11, "OSANO");

    /* renamed from: s */
    public static final cc0 f189105s = new cc0("TAKEOVER", 12, "TAKEOVER");

    /* renamed from: t */
    public static final cc0 f189106t = new cc0("TRAVEL_ADVISORY", 13, "TRAVEL_ADVISORY");

    /* renamed from: u */
    public static final cc0 f189107u = new cc0("UNKNOWN__", 14, "UNKNOWN__");

    /* renamed from: v */
    public static final /* synthetic */ cc0[] f189108v;

    /* renamed from: w */
    public static final /* synthetic */ EnumEntries f189109w;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final String rawValue;

    /* compiled from: CustomerNotificationType.kt */
    @Metadata(m122959d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bR\u0017\u0010\n\u001a\u00020\t8\u0006¢\u0006\f\n\u0004\b\n\u0010\u000b\u001a\u0004\b\f\u0010\r¨\u0006\u000e"}, m122960d2 = {"Lmd0/cc0$a;", "", "<init>", "()V", "", "rawValue", "Lmd0/cc0;", "b", "(Ljava/lang/String;)Lmd0/cc0;", "Lma/g0;", "type", "Lma/g0;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Lma/g0;", "bex-api-schema_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: md0.cc0$a, reason: from kotlin metadata */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        /* renamed from: a */
        public final C46474g0 m148251a() {
            return cc0.f189092f;
        }

        @NotNull
        /* renamed from: b */
        public final cc0 m148252b(@NotNull String rawValue) {
            cc0 next;
            Intrinsics.checkNotNullParameter(rawValue, "rawValue");
            Iterator<cc0> it = cc0.m148249i().iterator();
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
            cc0 cc0Var = next;
            return cc0Var == null ? cc0.f189107u : cc0Var;
        }

        public Companion() {
        }
    }

    static {
        cc0[] cc0VarArrM148247a = m148247a();
        f189108v = cc0VarArrM148247a;
        f189109w = EnumEntriesKt.m123683a(cc0VarArrM148247a);
        INSTANCE = new Companion(null);
        f189092f = new C46474g0("CustomerNotificationType", C41063f.m123530q("APP_DOWNLOAD", "APP_HERO", "CITI_COBRAND", "CITI_COBRAND_VERTICAL", "CLEANLINESS", "GDPR", "GENERIC", "HEADER", "INBOX", "MAD_MARQUEE", ReviewsScreenConstantsKt.DEFAULT_HOTEL_GALLERY_CODE, "OSANO", "TAKEOVER", "TRAVEL_ADVISORY"));
    }

    public cc0(String str, int i14, String str2) {
        this.rawValue = str2;
    }

    /* renamed from: a */
    public static final /* synthetic */ cc0[] m148247a() {
        return new cc0[]{f189093g, f189094h, f189095i, f189096j, f189097k, f189098l, f189099m, f189100n, f189101o, f189102p, f189103q, f189104r, f189105s, f189106t, f189107u};
    }

    @NotNull
    /* renamed from: i */
    public static EnumEntries<cc0> m148249i() {
        return f189109w;
    }

    public static cc0 valueOf(String str) {
        return (cc0) Enum.valueOf(cc0.class, str);
    }

    public static cc0[] values() {
        return (cc0[]) f189108v.clone();
    }

    @NotNull
    /* renamed from: l, reason: from getter */
    public final String getRawValue() {
        return this.rawValue;
    }
}
