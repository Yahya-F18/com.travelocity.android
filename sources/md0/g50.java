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
/* compiled from: ConversationType.kt */
@Metadata(m122959d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0010\u000e\n\u0002\b\u0013\b\u0086\u0081\u0002\u0018\u0000 \n2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\u000bB\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\b\u0010\tj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010j\u0002\b\bj\u0002\b\u0011j\u0002\b\u0012j\u0002\b\u0013j\u0002\b\u0014¨\u0006\u0015"}, m122960d2 = {"Lmd0/g50;", "", "", "rawValue", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "d", "Ljava/lang/String;", "l", "()Ljava/lang/String;", "e", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "g", "h", "i", "j", "k", "m", "n", "o", "p", "bex-api-schema_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes17.dex */
public final class g50 {

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE;

    /* renamed from: f */
    @NotNull
    public static final C46474g0 f191494f;

    /* renamed from: g */
    public static final g50 f191495g = new g50("AI_CONCIERGE", 0, "AI_CONCIERGE");

    /* renamed from: h */
    public static final g50 f191496h = new g50("CHATGPT", 1, "CHATGPT");

    /* renamed from: i */
    public static final g50 f191497i = new g50("GOOGLE_ITINERARY", 2, "GOOGLE_ITINERARY");

    /* renamed from: j */
    public static final g50 f191498j = new g50("MAIN", 3, "MAIN");

    /* renamed from: k */
    public static final g50 f191499k = new g50("PROPERTY_COMPARE", 4, "PROPERTY_COMPARE");

    /* renamed from: l */
    public static final g50 f191500l = new g50("ROMIE_V1", 5, "ROMIE_V1");

    /* renamed from: m */
    public static final g50 f191501m = new g50("ROMIE_V1_VARIANT", 6, "ROMIE_V1_VARIANT");

    /* renamed from: n */
    public static final g50 f191502n = new g50("SUPPLIER", 7, "SUPPLIER");

    /* renamed from: o */
    public static final g50 f191503o = new g50("TRIP_COLLABORATION", 8, "TRIP_COLLABORATION");

    /* renamed from: p */
    public static final g50 f191504p = new g50("UNKNOWN__", 9, "UNKNOWN__");

    /* renamed from: q */
    public static final /* synthetic */ g50[] f191505q;

    /* renamed from: r */
    public static final /* synthetic */ EnumEntries f191506r;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final String rawValue;

    /* compiled from: ConversationType.kt */
    @Metadata(m122959d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bR\u0017\u0010\n\u001a\u00020\t8\u0006¢\u0006\f\n\u0004\b\n\u0010\u000b\u001a\u0004\b\f\u0010\r¨\u0006\u000e"}, m122960d2 = {"Lmd0/g50$a;", "", "<init>", "()V", "", "rawValue", "Lmd0/g50;", "b", "(Ljava/lang/String;)Lmd0/g50;", "Lma/g0;", "type", "Lma/g0;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Lma/g0;", "bex-api-schema_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: md0.g50$a, reason: from kotlin metadata */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        /* renamed from: a */
        public final C46474g0 m150343a() {
            return g50.f191494f;
        }

        @NotNull
        /* renamed from: b */
        public final g50 m150344b(@NotNull String rawValue) {
            g50 next;
            Intrinsics.checkNotNullParameter(rawValue, "rawValue");
            Iterator<g50> it = g50.m150341i().iterator();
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
            g50 g50Var = next;
            return g50Var == null ? g50.f191504p : g50Var;
        }

        public Companion() {
        }
    }

    static {
        g50[] g50VarArrM150339a = m150339a();
        f191505q = g50VarArrM150339a;
        f191506r = EnumEntriesKt.m123683a(g50VarArrM150339a);
        INSTANCE = new Companion(null);
        f191494f = new C46474g0("ConversationType", C41063f.m123530q("AI_CONCIERGE", "CHATGPT", "GOOGLE_ITINERARY", "MAIN", "PROPERTY_COMPARE", "ROMIE_V1", "ROMIE_V1_VARIANT", "SUPPLIER", "TRIP_COLLABORATION"));
    }

    public g50(String str, int i14, String str2) {
        this.rawValue = str2;
    }

    /* renamed from: a */
    public static final /* synthetic */ g50[] m150339a() {
        return new g50[]{f191495g, f191496h, f191497i, f191498j, f191499k, f191500l, f191501m, f191502n, f191503o, f191504p};
    }

    @NotNull
    /* renamed from: i */
    public static EnumEntries<g50> m150341i() {
        return f191506r;
    }

    public static g50 valueOf(String str) {
        return (g50) Enum.valueOf(g50.class, str);
    }

    public static g50[] values() {
        return (g50[]) f191505q.clone();
    }

    @NotNull
    /* renamed from: l, reason: from getter */
    public final String getRawValue() {
        return this.rawValue;
    }
}
