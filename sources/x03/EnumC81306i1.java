package x03;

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
/* compiled from: IdentityLayout.kt */
@Metadata(m122959d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0010\u000e\n\u0002\b\u001b\b\u0086\u0081\u0002\u0018\u0000 \n2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\u000bB\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\b\u0010\tj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010j\u0002\b\bj\u0002\b\u0011j\u0002\b\u0012j\u0002\b\u0013j\u0002\b\u0014j\u0002\b\u0015j\u0002\b\u0016j\u0002\b\u0017j\u0002\b\u0018j\u0002\b\u0019j\u0002\b\u001aj\u0002\b\u001bj\u0002\b\u001c¨\u0006\u001d"}, m122960d2 = {"Lx03/i1;", "", "", "rawValue", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "d", "Ljava/lang/String;", "l", "()Ljava/lang/String;", "e", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "g", "h", "i", "j", "k", "m", "n", "o", "p", "q", "r", "s", "t", "u", Defaults.ABLY_VERSION_PARAM, "w", "x", "networking_release"}, m122961k = 1, m122962mv = {1, 9, 0}, m122964xi = 48)
/* renamed from: x03.i1 */
/* loaded from: classes3.dex */
public final class EnumC81306i1 {

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE;

    /* renamed from: f */
    @NotNull
    public static final C46474g0 f335814f;

    /* renamed from: g */
    public static final EnumC81306i1 f335815g = new EnumC81306i1("APP_ONBOARDING", 0, "APP_ONBOARDING");

    /* renamed from: h */
    public static final EnumC81306i1 f335816h = new EnumC81306i1("FORGOT_PASSWORD", 1, "FORGOT_PASSWORD");

    /* renamed from: i */
    public static final EnumC81306i1 f335817i = new EnumC81306i1("GET_RESENT_OTP_ATO", 2, "GET_RESENT_OTP_ATO");

    /* renamed from: j */
    public static final EnumC81306i1 f335818j = new EnumC81306i1("GET_SEND_OTP_ATO", 3, "GET_SEND_OTP_ATO");

    /* renamed from: k */
    public static final EnumC81306i1 f335819k = new EnumC81306i1("GET_SET_PASSWORD_ATO", 4, "GET_SET_PASSWORD_ATO");

    /* renamed from: l */
    public static final EnumC81306i1 f335820l = new EnumC81306i1("GET_SIGN_IN_ATO", 5, "GET_SIGN_IN_ATO");

    /* renamed from: m */
    public static final EnumC81306i1 f335821m = new EnumC81306i1("GET_SIGN_IN_VERIFY_OTP_ATO", 6, "GET_SIGN_IN_VERIFY_OTP_ATO");

    /* renamed from: n */
    public static final EnumC81306i1 f335822n = new EnumC81306i1("GET_SIGN_UP_VERIFY_OTP_ATO", 7, "GET_SIGN_UP_VERIFY_OTP_ATO");

    /* renamed from: o */
    public static final EnumC81306i1 f335823o = new EnumC81306i1("GET_SOCIAL_LOGIN_APPLE_ATO", 8, "GET_SOCIAL_LOGIN_APPLE_ATO");

    /* renamed from: p */
    public static final EnumC81306i1 f335824p = new EnumC81306i1("GET_SOCIAL_LOGIN_FACEBOOK_ATO", 9, "GET_SOCIAL_LOGIN_FACEBOOK_ATO");

    /* renamed from: q */
    public static final EnumC81306i1 f335825q = new EnumC81306i1("GET_SOCIAL_LOGIN_GOOGLE_ATO", 10, "GET_SOCIAL_LOGIN_GOOGLE_ATO");

    /* renamed from: r */
    public static final EnumC81306i1 f335826r = new EnumC81306i1("GET_USER_DETAILS_ATO", 11, "GET_USER_DETAILS_ATO");

    /* renamed from: s */
    public static final EnumC81306i1 f335827s = new EnumC81306i1("HYBRID_LOGIN", 12, "HYBRID_LOGIN");

    /* renamed from: t */
    public static final EnumC81306i1 f335828t = new EnumC81306i1("LAUNCH_ONE_IDENTITY", 13, "LAUNCH_ONE_IDENTITY");

    /* renamed from: u */
    public static final EnumC81306i1 f335829u = new EnumC81306i1("RESET_PASSWORD", 14, "RESET_PASSWORD");

    /* renamed from: v */
    public static final EnumC81306i1 f335830v = new EnumC81306i1("SIGNIN", 15, "SIGNIN");

    /* renamed from: w */
    public static final EnumC81306i1 f335831w = new EnumC81306i1("SIGNUP", 16, "SIGNUP");

    /* renamed from: x */
    public static final EnumC81306i1 f335832x = new EnumC81306i1("UNKNOWN__", 17, "UNKNOWN__");

    /* renamed from: y */
    public static final /* synthetic */ EnumC81306i1[] f335833y;

    /* renamed from: z */
    public static final /* synthetic */ EnumEntries f335834z;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final String rawValue;

    /* compiled from: IdentityLayout.kt */
    @Metadata(m122959d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bR\u0017\u0010\n\u001a\u00020\t8\u0006¢\u0006\f\n\u0004\b\n\u0010\u000b\u001a\u0004\b\f\u0010\r¨\u0006\u000e"}, m122960d2 = {"Lx03/i1$a;", "", "<init>", "()V", "", "rawValue", "Lx03/i1;", "b", "(Ljava/lang/String;)Lx03/i1;", "Lma/g0;", "type", "Lma/g0;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Lma/g0;", "networking_release"}, m122961k = 1, m122962mv = {1, 9, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: x03.i1$a, reason: from kotlin metadata */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        /* renamed from: a */
        public final C46474g0 m257110a() {
            return EnumC81306i1.f335814f;
        }

        @NotNull
        /* renamed from: b */
        public final EnumC81306i1 m257111b(@NotNull String rawValue) {
            EnumC81306i1 next;
            Intrinsics.checkNotNullParameter(rawValue, "rawValue");
            Iterator<EnumC81306i1> it = EnumC81306i1.m257108i().iterator();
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
            EnumC81306i1 enumC81306i1 = next;
            return enumC81306i1 == null ? EnumC81306i1.f335832x : enumC81306i1;
        }

        public Companion() {
        }
    }

    static {
        EnumC81306i1[] enumC81306i1ArrM257106a = m257106a();
        f335833y = enumC81306i1ArrM257106a;
        f335834z = EnumEntriesKt.m123683a(enumC81306i1ArrM257106a);
        INSTANCE = new Companion(null);
        f335814f = new C46474g0("IdentityLayout", C41063f.m123530q("APP_ONBOARDING", "FORGOT_PASSWORD", "GET_RESENT_OTP_ATO", "GET_SEND_OTP_ATO", "GET_SET_PASSWORD_ATO", "GET_SIGN_IN_ATO", "GET_SIGN_IN_VERIFY_OTP_ATO", "GET_SIGN_UP_VERIFY_OTP_ATO", "GET_SOCIAL_LOGIN_APPLE_ATO", "GET_SOCIAL_LOGIN_FACEBOOK_ATO", "GET_SOCIAL_LOGIN_GOOGLE_ATO", "GET_USER_DETAILS_ATO", "HYBRID_LOGIN", "LAUNCH_ONE_IDENTITY", "RESET_PASSWORD", "SIGNIN", "SIGNUP"));
    }

    public EnumC81306i1(String str, int i14, String str2) {
        this.rawValue = str2;
    }

    /* renamed from: a */
    public static final /* synthetic */ EnumC81306i1[] m257106a() {
        return new EnumC81306i1[]{f335815g, f335816h, f335817i, f335818j, f335819k, f335820l, f335821m, f335822n, f335823o, f335824p, f335825q, f335826r, f335827s, f335828t, f335829u, f335830v, f335831w, f335832x};
    }

    @NotNull
    /* renamed from: i */
    public static EnumEntries<EnumC81306i1> m257108i() {
        return f335834z;
    }

    public static EnumC81306i1 valueOf(String str) {
        return (EnumC81306i1) Enum.valueOf(EnumC81306i1.class, str);
    }

    public static EnumC81306i1[] values() {
        return (EnumC81306i1[]) f335833y.clone();
    }

    @NotNull
    /* renamed from: l, reason: from getter */
    public final String getRawValue() {
        return this.rawValue;
    }
}
