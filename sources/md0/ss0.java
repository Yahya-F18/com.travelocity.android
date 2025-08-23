package md0;

import com.expedia.flights.results.oneKeyLoyalty.presentation.view.OneKeyLoyaltyFragment;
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
/* compiled from: EmptyStateType.kt */
@Metadata(m122959d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0010\u000e\n\u0002\b\u000e\b\u0086\u0081\u0002\u0018\u0000 \n2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\u000bB\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\b\u0010\tj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000f¨\u0006\u0010"}, m122960d2 = {"Lmd0/ss0;", "", "", "rawValue", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "d", "Ljava/lang/String;", "l", "()Ljava/lang/String;", "e", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "g", "h", "i", "j", "bex-api-schema_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes17.dex */
public final class ss0 {

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE;

    /* renamed from: f */
    @NotNull
    public static final C46474g0 f201013f;

    /* renamed from: g */
    public static final ss0 f201014g = new ss0("ENABLE_PUSH", 0, "ENABLE_PUSH");

    /* renamed from: h */
    public static final ss0 f201015h = new ss0("EXPLORE_TRIPS", 1, "EXPLORE_TRIPS");

    /* renamed from: i */
    public static final ss0 f201016i = new ss0(OneKeyLoyaltyFragment.SIGN_IN, 2, OneKeyLoyaltyFragment.SIGN_IN);

    /* renamed from: j */
    public static final ss0 f201017j = new ss0("UNKNOWN__", 3, "UNKNOWN__");

    /* renamed from: k */
    public static final /* synthetic */ ss0[] f201018k;

    /* renamed from: l */
    public static final /* synthetic */ EnumEntries f201019l;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final String rawValue;

    /* compiled from: EmptyStateType.kt */
    @Metadata(m122959d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bR\u0017\u0010\n\u001a\u00020\t8\u0006¢\u0006\f\n\u0004\b\n\u0010\u000b\u001a\u0004\b\f\u0010\r¨\u0006\u000e"}, m122960d2 = {"Lmd0/ss0$a;", "", "<init>", "()V", "", "rawValue", "Lmd0/ss0;", "b", "(Ljava/lang/String;)Lmd0/ss0;", "Lma/g0;", "type", "Lma/g0;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Lma/g0;", "bex-api-schema_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: md0.ss0$a, reason: from kotlin metadata */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        /* renamed from: a */
        public final C46474g0 m158172a() {
            return ss0.f201013f;
        }

        @NotNull
        /* renamed from: b */
        public final ss0 m158173b(@NotNull String rawValue) {
            ss0 next;
            Intrinsics.checkNotNullParameter(rawValue, "rawValue");
            Iterator<ss0> it = ss0.m158170i().iterator();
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
            ss0 ss0Var = next;
            return ss0Var == null ? ss0.f201017j : ss0Var;
        }

        public Companion() {
        }
    }

    static {
        ss0[] ss0VarArrM158168a = m158168a();
        f201018k = ss0VarArrM158168a;
        f201019l = EnumEntriesKt.m123683a(ss0VarArrM158168a);
        INSTANCE = new Companion(null);
        f201013f = new C46474g0("EmptyStateType", C41063f.m123530q("ENABLE_PUSH", "EXPLORE_TRIPS", OneKeyLoyaltyFragment.SIGN_IN));
    }

    public ss0(String str, int i14, String str2) {
        this.rawValue = str2;
    }

    /* renamed from: a */
    public static final /* synthetic */ ss0[] m158168a() {
        return new ss0[]{f201014g, f201015h, f201016i, f201017j};
    }

    @NotNull
    /* renamed from: i */
    public static EnumEntries<ss0> m158170i() {
        return f201019l;
    }

    public static ss0 valueOf(String str) {
        return (ss0) Enum.valueOf(ss0.class, str);
    }

    public static ss0[] values() {
        return (ss0[]) f201018k.clone();
    }

    @NotNull
    /* renamed from: l, reason: from getter */
    public final String getRawValue() {
        return this.rawValue;
    }
}
