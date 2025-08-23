package md0;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expedia.packages.data.PackagesConstants;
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
/* compiled from: StrikeOutType.kt */
@Metadata(m122959d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0010\u000e\n\u0002\b\u0010\b\u0086\u0081\u0002\u0018\u0000 \n2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\u000bB\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\b\u0010\tj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010j\u0002\b\bj\u0002\b\u0011¨\u0006\u0012"}, m122960d2 = {"Lmd0/an3;", "", "", "rawValue", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "d", "Ljava/lang/String;", "l", "()Ljava/lang/String;", "e", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "g", "h", "i", "j", "k", "m", "bex-api-schema_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes17.dex */
public final class an3 {

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE;

    /* renamed from: f */
    @NotNull
    public static final C46474g0 f187967f;

    /* renamed from: g */
    public static final an3 f187968g = new an3("ATTACH", 0, "ATTACH");

    /* renamed from: h */
    public static final an3 f187969h = new an3("INVALID", 1, "INVALID");

    /* renamed from: i */
    public static final an3 f187970i = new an3("LOYALTY", 2, "LOYALTY");

    /* renamed from: j */
    public static final an3 f187971j = new an3(PackagesConstants.UDP_LOB, 3, PackagesConstants.UDP_LOB);

    /* renamed from: k */
    public static final an3 f187972k = new an3("PRICE_SURVEY", 4, "PRICE_SURVEY");

    /* renamed from: l */
    public static final an3 f187973l = new an3("STANDALONE", 5, "STANDALONE");

    /* renamed from: m */
    public static final an3 f187974m = new an3("UNKNOWN__", 6, "UNKNOWN__");

    /* renamed from: n */
    public static final /* synthetic */ an3[] f187975n;

    /* renamed from: o */
    public static final /* synthetic */ EnumEntries f187976o;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final String rawValue;

    /* compiled from: StrikeOutType.kt */
    @Metadata(m122959d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bR\u0017\u0010\n\u001a\u00020\t8\u0006¢\u0006\f\n\u0004\b\n\u0010\u000b\u001a\u0004\b\f\u0010\r¨\u0006\u000e"}, m122960d2 = {"Lmd0/an3$a;", "", "<init>", "()V", "", "rawValue", "Lmd0/an3;", "b", "(Ljava/lang/String;)Lmd0/an3;", "Lma/g0;", "type", "Lma/g0;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Lma/g0;", "bex-api-schema_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: md0.an3$a, reason: from kotlin metadata */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        /* renamed from: a */
        public final C46474g0 m147365a() {
            return an3.f187967f;
        }

        @NotNull
        /* renamed from: b */
        public final an3 m147366b(@NotNull String rawValue) {
            an3 next;
            Intrinsics.checkNotNullParameter(rawValue, "rawValue");
            Iterator<an3> it = an3.m147363i().iterator();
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
            an3 an3Var = next;
            return an3Var == null ? an3.f187974m : an3Var;
        }

        public Companion() {
        }
    }

    static {
        an3[] an3VarArrM147361a = m147361a();
        f187975n = an3VarArrM147361a;
        f187976o = EnumEntriesKt.m123683a(an3VarArrM147361a);
        INSTANCE = new Companion(null);
        f187967f = new C46474g0("StrikeOutType", C41063f.m123530q("ATTACH", "INVALID", "LOYALTY", PackagesConstants.UDP_LOB, "PRICE_SURVEY", "STANDALONE"));
    }

    public an3(String str, int i14, String str2) {
        this.rawValue = str2;
    }

    /* renamed from: a */
    public static final /* synthetic */ an3[] m147361a() {
        return new an3[]{f187968g, f187969h, f187970i, f187971j, f187972k, f187973l, f187974m};
    }

    @NotNull
    /* renamed from: i */
    public static EnumEntries<an3> m147363i() {
        return f187976o;
    }

    public static an3 valueOf(String str) {
        return (an3) Enum.valueOf(an3.class, str);
    }

    public static an3[] values() {
        return (an3[]) f187975n.clone();
    }

    @NotNull
    /* renamed from: l, reason: from getter */
    public final String getRawValue() {
        return this.rawValue;
    }
}
