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
/* compiled from: RangeIndicatorSegmentTheme.kt */
@Metadata(m122959d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0010\u000e\n\u0002\b\u000f\b\u0086\u0081\u0002\u0018\u0000 \n2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\u000bB\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\b\u0010\tj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010¨\u0006\u0011"}, m122960d2 = {"Lmd0/g43;", "", "", "rawValue", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "d", "Ljava/lang/String;", "l", "()Ljava/lang/String;", "e", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "g", "h", "i", "j", "k", "bex-api-schema_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes17.dex */
public final class g43 {

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE;

    /* renamed from: f */
    @NotNull
    public static final C46474g0 f191478f;

    /* renamed from: g */
    public static final g43 f191479g = new g43("NEGATIVE", 0, "NEGATIVE");

    /* renamed from: h */
    public static final g43 f191480h = new g43("NEUTRAL", 1, "NEUTRAL");

    /* renamed from: i */
    public static final g43 f191481i = new g43("POSITIVE", 2, "POSITIVE");

    /* renamed from: j */
    public static final g43 f191482j = new g43("VERY_POSITIVE", 3, "VERY_POSITIVE");

    /* renamed from: k */
    public static final g43 f191483k = new g43("UNKNOWN__", 4, "UNKNOWN__");

    /* renamed from: l */
    public static final /* synthetic */ g43[] f191484l;

    /* renamed from: m */
    public static final /* synthetic */ EnumEntries f191485m;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final String rawValue;

    /* compiled from: RangeIndicatorSegmentTheme.kt */
    @Metadata(m122959d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bR\u0017\u0010\n\u001a\u00020\t8\u0006¢\u0006\f\n\u0004\b\n\u0010\u000b\u001a\u0004\b\f\u0010\r¨\u0006\u000e"}, m122960d2 = {"Lmd0/g43$a;", "", "<init>", "()V", "", "rawValue", "Lmd0/g43;", "b", "(Ljava/lang/String;)Lmd0/g43;", "Lma/g0;", "type", "Lma/g0;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Lma/g0;", "bex-api-schema_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: md0.g43$a, reason: from kotlin metadata */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        /* renamed from: a */
        public final C46474g0 m150331a() {
            return g43.f191478f;
        }

        @NotNull
        /* renamed from: b */
        public final g43 m150332b(@NotNull String rawValue) {
            g43 next;
            Intrinsics.checkNotNullParameter(rawValue, "rawValue");
            Iterator<g43> it = g43.m150329i().iterator();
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
            g43 g43Var = next;
            return g43Var == null ? g43.f191483k : g43Var;
        }

        public Companion() {
        }
    }

    static {
        g43[] g43VarArrM150327a = m150327a();
        f191484l = g43VarArrM150327a;
        f191485m = EnumEntriesKt.m123683a(g43VarArrM150327a);
        INSTANCE = new Companion(null);
        f191478f = new C46474g0("RangeIndicatorSegmentTheme", C41063f.m123530q("NEGATIVE", "NEUTRAL", "POSITIVE", "VERY_POSITIVE"));
    }

    public g43(String str, int i14, String str2) {
        this.rawValue = str2;
    }

    /* renamed from: a */
    public static final /* synthetic */ g43[] m150327a() {
        return new g43[]{f191479g, f191480h, f191481i, f191482j, f191483k};
    }

    @NotNull
    /* renamed from: i */
    public static EnumEntries<g43> m150329i() {
        return f191485m;
    }

    public static g43 valueOf(String str) {
        return (g43) Enum.valueOf(g43.class, str);
    }

    public static g43[] values() {
        return (g43[]) f191484l.clone();
    }

    @NotNull
    /* renamed from: l, reason: from getter */
    public final String getRawValue() {
        return this.rawValue;
    }
}
