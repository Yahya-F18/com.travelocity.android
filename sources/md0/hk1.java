package md0;

import com.expedia.flights.results.oneKeyLoyalty.presentation.view.OneKeyLoyaltyFragment;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.util.Iterator;
import kotlin.Deprecated;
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
/* compiled from: IdentityLoginType.kt */
@Metadata(m122959d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0010\u000e\n\u0002\b\u0010\b\u0086\u0081\u0002\u0018\u0000 \n2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\u000bB\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\b\u0010\tj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010j\u0002\b\bj\u0002\b\u0011¨\u0006\u0012"}, m122960d2 = {"Lmd0/hk1;", "", "", "rawValue", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "d", "Ljava/lang/String;", "l", "()Ljava/lang/String;", "e", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "g", "h", "i", "j", "k", "m", "bex-api-schema_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes17.dex */
public final class hk1 {

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE;

    /* renamed from: f */
    @NotNull
    public static final C46474g0 f192320f;

    /* renamed from: g */
    public static final hk1 f192321g = new hk1("MANAGE", 0, "MANAGE");

    /* renamed from: h */
    @Deprecated
    public static final hk1 f192322h = new hk1("PROFILE", 1, "PROFILE");

    /* renamed from: i */
    @Deprecated
    public static final hk1 f192323i = new hk1("SETTINGS", 2, "SETTINGS");

    /* renamed from: j */
    public static final hk1 f192324j = new hk1(OneKeyLoyaltyFragment.SIGN_IN, 3, OneKeyLoyaltyFragment.SIGN_IN);

    /* renamed from: k */
    public static final hk1 f192325k = new hk1("SIGN_UP", 4, "SIGN_UP");

    /* renamed from: l */
    @Deprecated
    public static final hk1 f192326l = new hk1("UPDATE", 5, "UPDATE");

    /* renamed from: m */
    public static final hk1 f192327m = new hk1("UNKNOWN__", 6, "UNKNOWN__");

    /* renamed from: n */
    public static final /* synthetic */ hk1[] f192328n;

    /* renamed from: o */
    public static final /* synthetic */ EnumEntries f192329o;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final String rawValue;

    /* compiled from: IdentityLoginType.kt */
    @Metadata(m122959d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bR\u0017\u0010\n\u001a\u00020\t8\u0006¢\u0006\f\n\u0004\b\n\u0010\u000b\u001a\u0004\b\f\u0010\r¨\u0006\u000e"}, m122960d2 = {"Lmd0/hk1$a;", "", "<init>", "()V", "", "rawValue", "Lmd0/hk1;", "b", "(Ljava/lang/String;)Lmd0/hk1;", "Lma/g0;", "type", "Lma/g0;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Lma/g0;", "bex-api-schema_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: md0.hk1$a, reason: from kotlin metadata */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        /* renamed from: a */
        public final C46474g0 m151103a() {
            return hk1.f192320f;
        }

        @NotNull
        /* renamed from: b */
        public final hk1 m151104b(@NotNull String rawValue) {
            hk1 next;
            Intrinsics.checkNotNullParameter(rawValue, "rawValue");
            Iterator<hk1> it = hk1.m151101i().iterator();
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
            hk1 hk1Var = next;
            return hk1Var == null ? hk1.f192327m : hk1Var;
        }

        public Companion() {
        }
    }

    static {
        hk1[] hk1VarArrM151099a = m151099a();
        f192328n = hk1VarArrM151099a;
        f192329o = EnumEntriesKt.m123683a(hk1VarArrM151099a);
        INSTANCE = new Companion(null);
        f192320f = new C46474g0("IdentityLoginType", C41063f.m123530q("MANAGE", "PROFILE", "SETTINGS", OneKeyLoyaltyFragment.SIGN_IN, "SIGN_UP", "UPDATE"));
    }

    public hk1(String str, int i14, String str2) {
        this.rawValue = str2;
    }

    /* renamed from: a */
    public static final /* synthetic */ hk1[] m151099a() {
        return new hk1[]{f192321g, f192322h, f192323i, f192324j, f192325k, f192326l, f192327m};
    }

    @NotNull
    /* renamed from: i */
    public static EnumEntries<hk1> m151101i() {
        return f192329o;
    }

    public static hk1 valueOf(String str) {
        return (hk1) Enum.valueOf(hk1.class, str);
    }

    public static hk1[] values() {
        return (hk1[]) f192328n.clone();
    }

    @NotNull
    /* renamed from: l, reason: from getter */
    public final String getRawValue() {
        return this.rawValue;
    }
}
