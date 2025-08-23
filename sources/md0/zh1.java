package md0;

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
/* compiled from: IdentityAccountTakeOverType.kt */
@Metadata(m122959d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0010\u000e\n\u0002\b\u0010\b\u0086\u0081\u0002\u0018\u0000 \n2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\u000bB\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\b\u0010\tj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010j\u0002\b\bj\u0002\b\u0011¨\u0006\u0012"}, m122960d2 = {"Lmd0/zh1;", "", "", "rawValue", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "d", "Ljava/lang/String;", "l", "()Ljava/lang/String;", "e", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "g", "h", "i", "j", "k", "m", "bex-api-schema_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes17.dex */
public final class zh1 {

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE;

    /* renamed from: f */
    @NotNull
    public static final C46474g0 f207628f;

    /* renamed from: g */
    public static final zh1 f207629g = new zh1("CAPTCHA_ARKOSE_MOBILE_APP", 0, "CAPTCHA_ARKOSE_MOBILE_APP");

    /* renamed from: h */
    public static final zh1 f207630h = new zh1("CAPTCHA_SAFETYNET_ANDROID", 1, "CAPTCHA_SAFETYNET_ANDROID");

    /* renamed from: i */
    public static final zh1 f207631i = new zh1("CAPTCHA_WEB", 2, "CAPTCHA_WEB");

    /* renamed from: j */
    public static final zh1 f207632j = new zh1("CSRF", 3, "CSRF");

    /* renamed from: k */
    public static final zh1 f207633k = new zh1("DEVICE_CHECK", 4, "DEVICE_CHECK");

    /* renamed from: l */
    public static final zh1 f207634l = new zh1("TRUST_WIDGET", 5, "TRUST_WIDGET");

    /* renamed from: m */
    public static final zh1 f207635m = new zh1("UNKNOWN__", 6, "UNKNOWN__");

    /* renamed from: n */
    public static final /* synthetic */ zh1[] f207636n;

    /* renamed from: o */
    public static final /* synthetic */ EnumEntries f207637o;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final String rawValue;

    /* compiled from: IdentityAccountTakeOverType.kt */
    @Metadata(m122959d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bR\u0017\u0010\n\u001a\u00020\t8\u0006¢\u0006\f\n\u0004\b\n\u0010\u000b\u001a\u0004\b\f\u0010\r¨\u0006\u000e"}, m122960d2 = {"Lmd0/zh1$a;", "", "<init>", "()V", "", "rawValue", "Lmd0/zh1;", "b", "(Ljava/lang/String;)Lmd0/zh1;", "Lma/g0;", "type", "Lma/g0;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Lma/g0;", "bex-api-schema_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: md0.zh1$a, reason: from kotlin metadata */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        /* renamed from: a */
        public final C46474g0 m163395a() {
            return zh1.f207628f;
        }

        @NotNull
        /* renamed from: b */
        public final zh1 m163396b(@NotNull String rawValue) {
            zh1 next;
            Intrinsics.checkNotNullParameter(rawValue, "rawValue");
            Iterator<zh1> it = zh1.m163393i().iterator();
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
            zh1 zh1Var = next;
            return zh1Var == null ? zh1.f207635m : zh1Var;
        }

        public Companion() {
        }
    }

    static {
        zh1[] zh1VarArrM163391a = m163391a();
        f207636n = zh1VarArrM163391a;
        f207637o = EnumEntriesKt.m123683a(zh1VarArrM163391a);
        INSTANCE = new Companion(null);
        f207628f = new C46474g0("IdentityAccountTakeOverType", C41063f.m123530q("CAPTCHA_ARKOSE_MOBILE_APP", "CAPTCHA_SAFETYNET_ANDROID", "CAPTCHA_WEB", "CSRF", "DEVICE_CHECK", "TRUST_WIDGET"));
    }

    public zh1(String str, int i14, String str2) {
        this.rawValue = str2;
    }

    /* renamed from: a */
    public static final /* synthetic */ zh1[] m163391a() {
        return new zh1[]{f207629g, f207630h, f207631i, f207632j, f207633k, f207634l, f207635m};
    }

    @NotNull
    /* renamed from: i */
    public static EnumEntries<zh1> m163393i() {
        return f207637o;
    }

    public static zh1 valueOf(String str) {
        return (zh1) Enum.valueOf(zh1.class, str);
    }

    public static zh1[] values() {
        return (zh1[]) f207636n.clone();
    }

    @NotNull
    /* renamed from: l, reason: from getter */
    public final String getRawValue() {
        return this.rawValue;
    }
}
