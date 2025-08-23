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
/* compiled from: CommissionTier.kt */
@Metadata(m122959d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0010\u000e\n\u0002\b\u000e\b\u0086\u0081\u0002\u0018\u0000 \n2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\u000bB\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\b\u0010\tj\u0002\b\fj\u0002\b\rj\u0002\b\bj\u0002\b\u000ej\u0002\b\u000f¨\u0006\u0010"}, m122960d2 = {"Lmd0/b20;", "", "", "rawValue", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "d", "Ljava/lang/String;", "i", "()Ljava/lang/String;", "e", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "g", "h", "j", "k", "bex-api-schema_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes17.dex */
public final class b20 {

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE;

    /* renamed from: f */
    @NotNull
    public static final C46474g0 f188287f;

    /* renamed from: g */
    public static final b20 f188288g = new b20("BASIC", 0, "BASIC");

    /* renamed from: h */
    public static final b20 f188289h = new b20("BASIC_PLUS", 1, "BASIC_PLUS");

    /* renamed from: i */
    public static final b20 f188290i = new b20("PREMIUM", 2, "PREMIUM");

    /* renamed from: j */
    public static final b20 f188291j = new b20("PREMIUM_PLUS", 3, "PREMIUM_PLUS");

    /* renamed from: k */
    public static final b20 f188292k = new b20("UNKNOWN__", 4, "UNKNOWN__");

    /* renamed from: l */
    public static final /* synthetic */ b20[] f188293l;

    /* renamed from: m */
    public static final /* synthetic */ EnumEntries f188294m;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final String rawValue;

    /* compiled from: CommissionTier.kt */
    @Metadata(m122959d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, m122960d2 = {"Lmd0/b20$a;", "", "<init>", "()V", "", "rawValue", "Lmd0/b20;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Ljava/lang/String;)Lmd0/b20;", "bex-api-schema_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: md0.b20$a, reason: from kotlin metadata */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        /* renamed from: a */
        public final b20 m147598a(@NotNull String rawValue) {
            b20 next;
            Intrinsics.checkNotNullParameter(rawValue, "rawValue");
            Iterator<b20> it = b20.m147596b().iterator();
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
            b20 b20Var = next;
            return b20Var == null ? b20.f188292k : b20Var;
        }

        public Companion() {
        }
    }

    static {
        b20[] b20VarArrM147595a = m147595a();
        f188293l = b20VarArrM147595a;
        f188294m = EnumEntriesKt.m123683a(b20VarArrM147595a);
        INSTANCE = new Companion(null);
        f188287f = new C46474g0("CommissionTier", C41063f.m123530q("BASIC", "BASIC_PLUS", "PREMIUM", "PREMIUM_PLUS"));
    }

    public b20(String str, int i14, String str2) {
        this.rawValue = str2;
    }

    /* renamed from: a */
    public static final /* synthetic */ b20[] m147595a() {
        return new b20[]{f188288g, f188289h, f188290i, f188291j, f188292k};
    }

    @NotNull
    /* renamed from: b */
    public static EnumEntries<b20> m147596b() {
        return f188294m;
    }

    public static b20 valueOf(String str) {
        return (b20) Enum.valueOf(b20.class, str);
    }

    public static b20[] values() {
        return (b20[]) f188293l.clone();
    }

    @NotNull
    /* renamed from: i, reason: from getter */
    public final String getRawValue() {
        return this.rawValue;
    }
}
