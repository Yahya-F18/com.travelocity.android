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
/* compiled from: EGDSTextListItemStyle.kt */
@Metadata(m122959d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0010\u000e\n\u0002\b\u000f\b\u0086\u0081\u0002\u0018\u0000 \n2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\u000bB\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\b\u0010\tj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010j\u0002\b\b¨\u0006\u0011"}, m122960d2 = {"Lmd0/oq0;", "", "", "rawValue", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "d", "Ljava/lang/String;", "l", "()Ljava/lang/String;", "e", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "g", "h", "i", "j", "k", "bex-api-schema_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes17.dex */
public final class oq0 {

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE;

    /* renamed from: f */
    @NotNull
    public static final C46474g0 f197201f;

    /* renamed from: g */
    public static final oq0 f197202g = new oq0(OneKeyLoyaltyFragment.DEFAULT, 0, OneKeyLoyaltyFragment.DEFAULT);

    /* renamed from: h */
    public static final oq0 f197203h = new oq0("EMPHASIS", 1, "EMPHASIS");

    /* renamed from: i */
    public static final oq0 f197204i = new oq0("LOYALTY", 2, "LOYALTY");

    /* renamed from: j */
    public static final oq0 f197205j = new oq0("NEGATIVE", 3, "NEGATIVE");

    /* renamed from: k */
    public static final oq0 f197206k = new oq0("POSITIVE", 4, "POSITIVE");

    /* renamed from: l */
    public static final oq0 f197207l = new oq0("UNKNOWN__", 5, "UNKNOWN__");

    /* renamed from: m */
    public static final /* synthetic */ oq0[] f197208m;

    /* renamed from: n */
    public static final /* synthetic */ EnumEntries f197209n;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final String rawValue;

    /* compiled from: EGDSTextListItemStyle.kt */
    @Metadata(m122959d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bR\u0017\u0010\n\u001a\u00020\t8\u0006¢\u0006\f\n\u0004\b\n\u0010\u000b\u001a\u0004\b\f\u0010\r¨\u0006\u000e"}, m122960d2 = {"Lmd0/oq0$a;", "", "<init>", "()V", "", "rawValue", "Lmd0/oq0;", "b", "(Ljava/lang/String;)Lmd0/oq0;", "Lma/g0;", "type", "Lma/g0;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Lma/g0;", "bex-api-schema_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: md0.oq0$a, reason: from kotlin metadata */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        /* renamed from: a */
        public final C46474g0 m155168a() {
            return oq0.f197201f;
        }

        @NotNull
        /* renamed from: b */
        public final oq0 m155169b(@NotNull String rawValue) {
            oq0 next;
            Intrinsics.checkNotNullParameter(rawValue, "rawValue");
            Iterator<oq0> it = oq0.m155166i().iterator();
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
            oq0 oq0Var = next;
            return oq0Var == null ? oq0.f197207l : oq0Var;
        }

        public Companion() {
        }
    }

    static {
        oq0[] oq0VarArrM155164a = m155164a();
        f197208m = oq0VarArrM155164a;
        f197209n = EnumEntriesKt.m123683a(oq0VarArrM155164a);
        INSTANCE = new Companion(null);
        f197201f = new C46474g0("EGDSTextListItemStyle", C41063f.m123530q(OneKeyLoyaltyFragment.DEFAULT, "EMPHASIS", "LOYALTY", "NEGATIVE", "POSITIVE"));
    }

    public oq0(String str, int i14, String str2) {
        this.rawValue = str2;
    }

    /* renamed from: a */
    public static final /* synthetic */ oq0[] m155164a() {
        return new oq0[]{f197202g, f197203h, f197204i, f197205j, f197206k, f197207l};
    }

    @NotNull
    /* renamed from: i */
    public static EnumEntries<oq0> m155166i() {
        return f197209n;
    }

    public static oq0 valueOf(String str) {
        return (oq0) Enum.valueOf(oq0.class, str);
    }

    public static oq0[] values() {
        return (oq0[]) f197208m.clone();
    }

    @NotNull
    /* renamed from: l, reason: from getter */
    public final String getRawValue() {
        return this.rawValue;
    }
}
