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
/* compiled from: AppGrowthUIActionName.kt */
@Metadata(m122959d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0010\u000e\n\u0002\b\u0019\b\u0086\u0081\u0002\u0018\u0000 \n2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\u000bB\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\b\u0010\tj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010j\u0002\b\bj\u0002\b\u0011j\u0002\b\u0012j\u0002\b\u0013j\u0002\b\u0014j\u0002\b\u0015j\u0002\b\u0016j\u0002\b\u0017j\u0002\b\u0018j\u0002\b\u0019j\u0002\b\u001a¨\u0006\u001b"}, m122960d2 = {"Lmd0/tl;", "", "", "rawValue", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "d", "Ljava/lang/String;", "l", "()Ljava/lang/String;", "e", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "g", "h", "i", "j", "k", "m", "n", "o", "p", "q", "r", "s", "t", "u", Defaults.ABLY_VERSION_PARAM, "bex-api-schema_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: md0.tl */
/* loaded from: classes17.dex */
public final class EnumC50719tl {

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE;

    /* renamed from: f */
    @NotNull
    public static final C46474g0 f201603f;

    /* renamed from: g */
    public static final EnumC50719tl f201604g = new EnumC50719tl("ACCEPT", 0, "ACCEPT");

    /* renamed from: h */
    public static final EnumC50719tl f201605h = new EnumC50719tl("DEEPLINK", 1, "DEEPLINK");

    /* renamed from: i */
    public static final EnumC50719tl f201606i = new EnumC50719tl("DENY", 2, "DENY");

    /* renamed from: j */
    public static final EnumC50719tl f201607j = new EnumC50719tl("EXIT_TO_APP_HOME", 3, "EXIT_TO_APP_HOME");

    /* renamed from: k */
    public static final EnumC50719tl f201608k = new EnumC50719tl("GOTO_DASHBOARD", 4, "GOTO_DASHBOARD");

    /* renamed from: l */
    public static final EnumC50719tl f201609l = new EnumC50719tl("LOGIN_AND_SIGNUP", 5, "LOGIN_AND_SIGNUP");

    /* renamed from: m */
    public static final EnumC50719tl f201610m = new EnumC50719tl(ReviewsScreenConstantsKt.DEFAULT_HOTEL_GALLERY_CODE, 6, ReviewsScreenConstantsKt.DEFAULT_HOTEL_GALLERY_CODE);

    /* renamed from: n */
    public static final EnumC50719tl f201611n = new EnumC50719tl("OK", 7, "OK");

    /* renamed from: o */
    public static final EnumC50719tl f201612o = new EnumC50719tl("SHARE", 8, "SHARE");

    /* renamed from: p */
    public static final EnumC50719tl f201613p = new EnumC50719tl("SIGNUP", 9, "SIGNUP");

    /* renamed from: q */
    public static final EnumC50719tl f201614q = new EnumC50719tl("TRIVIA_ANSWER", 10, "TRIVIA_ANSWER");

    /* renamed from: r */
    public static final EnumC50719tl f201615r = new EnumC50719tl("TRIVIA_END", 11, "TRIVIA_END");

    /* renamed from: s */
    public static final EnumC50719tl f201616s = new EnumC50719tl("TRIVIA_HOW_TO", 12, "TRIVIA_HOW_TO");

    /* renamed from: t */
    public static final EnumC50719tl f201617t = new EnumC50719tl("TRIVIA_NEXT", 13, "TRIVIA_NEXT");

    /* renamed from: u */
    public static final EnumC50719tl f201618u = new EnumC50719tl("TRIVIA_START", 14, "TRIVIA_START");

    /* renamed from: v */
    public static final EnumC50719tl f201619v = new EnumC50719tl("UNKNOWN__", 15, "UNKNOWN__");

    /* renamed from: w */
    public static final /* synthetic */ EnumC50719tl[] f201620w;

    /* renamed from: x */
    public static final /* synthetic */ EnumEntries f201621x;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final String rawValue;

    /* compiled from: AppGrowthUIActionName.kt */
    @Metadata(m122959d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bR\u0017\u0010\n\u001a\u00020\t8\u0006¢\u0006\f\n\u0004\b\n\u0010\u000b\u001a\u0004\b\f\u0010\r¨\u0006\u000e"}, m122960d2 = {"Lmd0/tl$a;", "", "<init>", "()V", "", "rawValue", "Lmd0/tl;", "b", "(Ljava/lang/String;)Lmd0/tl;", "Lma/g0;", "type", "Lma/g0;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Lma/g0;", "bex-api-schema_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: md0.tl$a, reason: from kotlin metadata */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        /* renamed from: a */
        public final C46474g0 m158644a() {
            return EnumC50719tl.f201603f;
        }

        @NotNull
        /* renamed from: b */
        public final EnumC50719tl m158645b(@NotNull String rawValue) {
            EnumC50719tl next;
            Intrinsics.checkNotNullParameter(rawValue, "rawValue");
            Iterator<EnumC50719tl> it = EnumC50719tl.m158642i().iterator();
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
            EnumC50719tl enumC50719tl = next;
            return enumC50719tl == null ? EnumC50719tl.f201619v : enumC50719tl;
        }

        public Companion() {
        }
    }

    static {
        EnumC50719tl[] enumC50719tlArrM158640a = m158640a();
        f201620w = enumC50719tlArrM158640a;
        f201621x = EnumEntriesKt.m123683a(enumC50719tlArrM158640a);
        INSTANCE = new Companion(null);
        f201603f = new C46474g0("AppGrowthUIActionName", C41063f.m123530q("ACCEPT", "DEEPLINK", "DENY", "EXIT_TO_APP_HOME", "GOTO_DASHBOARD", "LOGIN_AND_SIGNUP", ReviewsScreenConstantsKt.DEFAULT_HOTEL_GALLERY_CODE, "OK", "SHARE", "SIGNUP", "TRIVIA_ANSWER", "TRIVIA_END", "TRIVIA_HOW_TO", "TRIVIA_NEXT", "TRIVIA_START"));
    }

    public EnumC50719tl(String str, int i14, String str2) {
        this.rawValue = str2;
    }

    /* renamed from: a */
    public static final /* synthetic */ EnumC50719tl[] m158640a() {
        return new EnumC50719tl[]{f201604g, f201605h, f201606i, f201607j, f201608k, f201609l, f201610m, f201611n, f201612o, f201613p, f201614q, f201615r, f201616s, f201617t, f201618u, f201619v};
    }

    @NotNull
    /* renamed from: i */
    public static EnumEntries<EnumC50719tl> m158642i() {
        return f201621x;
    }

    public static EnumC50719tl valueOf(String str) {
        return (EnumC50719tl) Enum.valueOf(EnumC50719tl.class, str);
    }

    public static EnumC50719tl[] values() {
        return (EnumC50719tl[]) f201620w.clone();
    }

    @NotNull
    /* renamed from: l, reason: from getter */
    public final String getRawValue() {
        return this.rawValue;
    }
}
