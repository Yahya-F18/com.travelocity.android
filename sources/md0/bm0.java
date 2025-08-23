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
/* compiled from: EGDSDecorativeText.kt */
@Metadata(m122959d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0010\u000e\n\u0002\b\u000f\b\u0086\u0081\u0002\u0018\u0000 \n2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\u000bB\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\b\u0010\tj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010j\u0002\b\b¨\u0006\u0011"}, m122960d2 = {"Lmd0/bm0;", "", "", "rawValue", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "d", "Ljava/lang/String;", "l", "()Ljava/lang/String;", "e", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "g", "h", "i", "j", "k", "bex-api-schema_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes17.dex */
public final class bm0 {

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE;

    /* renamed from: f */
    @NotNull
    public static final C46474g0 f188607f;

    /* renamed from: g */
    public static final bm0 f188608g = new bm0("HIGHLIGHT", 0, "HIGHLIGHT");

    /* renamed from: h */
    public static final bm0 f188609h = new bm0("LINE_THROUGH", 1, "LINE_THROUGH");

    /* renamed from: i */
    public static final bm0 f188610i = new bm0("SUBSCRIPT", 2, "SUBSCRIPT");

    /* renamed from: j */
    public static final bm0 f188611j = new bm0("SUPERSCRIPT", 3, "SUPERSCRIPT");

    /* renamed from: k */
    public static final bm0 f188612k = new bm0("UNDERLINE", 4, "UNDERLINE");

    /* renamed from: l */
    public static final bm0 f188613l = new bm0("UNKNOWN__", 5, "UNKNOWN__");

    /* renamed from: m */
    public static final /* synthetic */ bm0[] f188614m;

    /* renamed from: n */
    public static final /* synthetic */ EnumEntries f188615n;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final String rawValue;

    /* compiled from: EGDSDecorativeText.kt */
    @Metadata(m122959d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bR\u0017\u0010\n\u001a\u00020\t8\u0006¢\u0006\f\n\u0004\b\n\u0010\u000b\u001a\u0004\b\f\u0010\r¨\u0006\u000e"}, m122960d2 = {"Lmd0/bm0$a;", "", "<init>", "()V", "", "rawValue", "Lmd0/bm0;", "b", "(Ljava/lang/String;)Lmd0/bm0;", "Lma/g0;", "type", "Lma/g0;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Lma/g0;", "bex-api-schema_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: md0.bm0$a, reason: from kotlin metadata */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        /* renamed from: a */
        public final C46474g0 m147872a() {
            return bm0.f188607f;
        }

        @NotNull
        /* renamed from: b */
        public final bm0 m147873b(@NotNull String rawValue) {
            bm0 next;
            Intrinsics.checkNotNullParameter(rawValue, "rawValue");
            Iterator<bm0> it = bm0.m147870i().iterator();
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
            bm0 bm0Var = next;
            return bm0Var == null ? bm0.f188613l : bm0Var;
        }

        public Companion() {
        }
    }

    static {
        bm0[] bm0VarArrM147868a = m147868a();
        f188614m = bm0VarArrM147868a;
        f188615n = EnumEntriesKt.m123683a(bm0VarArrM147868a);
        INSTANCE = new Companion(null);
        f188607f = new C46474g0("EGDSDecorativeText", C41063f.m123530q("HIGHLIGHT", "LINE_THROUGH", "SUBSCRIPT", "SUPERSCRIPT", "UNDERLINE"));
    }

    public bm0(String str, int i14, String str2) {
        this.rawValue = str2;
    }

    /* renamed from: a */
    public static final /* synthetic */ bm0[] m147868a() {
        return new bm0[]{f188608g, f188609h, f188610i, f188611j, f188612k, f188613l};
    }

    @NotNull
    /* renamed from: i */
    public static EnumEntries<bm0> m147870i() {
        return f188615n;
    }

    public static bm0 valueOf(String str) {
        return (bm0) Enum.valueOf(bm0.class, str);
    }

    public static bm0[] values() {
        return (bm0[]) f188614m.clone();
    }

    @NotNull
    /* renamed from: l, reason: from getter */
    public final String getRawValue() {
        return this.rawValue;
    }
}
