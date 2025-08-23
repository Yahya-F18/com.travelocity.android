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
/* compiled from: IdentityAuthenticationScenario.kt */
@Metadata(m122959d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0010\u000e\n\u0002\b\u000f\b\u0086\u0081\u0002\u0018\u0000 \n2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\u000bB\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\b\u0010\tj\u0002\b\fj\u0002\b\rj\u0002\b\bj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010¨\u0006\u0011"}, m122960d2 = {"Lmd0/ij1;", "", "", "rawValue", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "d", "Ljava/lang/String;", "i", "()Ljava/lang/String;", "e", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "g", "h", "j", "k", "l", "bex-api-schema_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes17.dex */
public final class ij1 {

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE;

    /* renamed from: f */
    @NotNull
    public static final C46474g0 f193000f;

    /* renamed from: g */
    public static final ij1 f193001g = new ij1("CHECKOUT_SIGNIN", 0, "CHECKOUT_SIGNIN");

    /* renamed from: h */
    public static final ij1 f193002h = new ij1("CHECKOUT_SIGNUP", 1, "CHECKOUT_SIGNUP");

    /* renamed from: i */
    public static final ij1 f193003i = new ij1("PROFILE", 2, "PROFILE");

    /* renamed from: j */
    public static final ij1 f193004j = new ij1("SIGNIN", 3, "SIGNIN");

    /* renamed from: k */
    public static final ij1 f193005k = new ij1("SIGNUP", 4, "SIGNUP");

    /* renamed from: l */
    public static final ij1 f193006l = new ij1("UNKNOWN__", 5, "UNKNOWN__");

    /* renamed from: m */
    public static final /* synthetic */ ij1[] f193007m;

    /* renamed from: n */
    public static final /* synthetic */ EnumEntries f193008n;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final String rawValue;

    /* compiled from: IdentityAuthenticationScenario.kt */
    @Metadata(m122959d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, m122960d2 = {"Lmd0/ij1$a;", "", "<init>", "()V", "", "rawValue", "Lmd0/ij1;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Ljava/lang/String;)Lmd0/ij1;", "bex-api-schema_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: md0.ij1$a, reason: from kotlin metadata */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        /* renamed from: a */
        public final ij1 m151646a(@NotNull String rawValue) {
            ij1 next;
            Intrinsics.checkNotNullParameter(rawValue, "rawValue");
            Iterator<ij1> it = ij1.m151644b().iterator();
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
            ij1 ij1Var = next;
            return ij1Var == null ? ij1.f193006l : ij1Var;
        }

        public Companion() {
        }
    }

    static {
        ij1[] ij1VarArrM151643a = m151643a();
        f193007m = ij1VarArrM151643a;
        f193008n = EnumEntriesKt.m123683a(ij1VarArrM151643a);
        INSTANCE = new Companion(null);
        f193000f = new C46474g0("IdentityAuthenticationScenario", C41063f.m123530q("CHECKOUT_SIGNIN", "CHECKOUT_SIGNUP", "PROFILE", "SIGNIN", "SIGNUP"));
    }

    public ij1(String str, int i14, String str2) {
        this.rawValue = str2;
    }

    /* renamed from: a */
    public static final /* synthetic */ ij1[] m151643a() {
        return new ij1[]{f193001g, f193002h, f193003i, f193004j, f193005k, f193006l};
    }

    @NotNull
    /* renamed from: b */
    public static EnumEntries<ij1> m151644b() {
        return f193008n;
    }

    public static ij1 valueOf(String str) {
        return (ij1) Enum.valueOf(ij1.class, str);
    }

    public static ij1[] values() {
        return (ij1[]) f193007m.clone();
    }

    @NotNull
    /* renamed from: i, reason: from getter */
    public final String getRawValue() {
        return this.rawValue;
    }
}
