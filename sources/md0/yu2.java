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
/* compiled from: PriceMatchPromiseState.kt */
@Metadata(m122959d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0010\u000e\n\u0002\b\u000f\b\u0086\u0081\u0002\u0018\u0000 \n2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\u000bB\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\b\u0010\tj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010¨\u0006\u0011"}, m122960d2 = {"Lmd0/yu2;", "", "", "rawValue", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "d", "Ljava/lang/String;", "l", "()Ljava/lang/String;", "e", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "g", "h", "i", "j", "k", "bex-api-schema_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes17.dex */
public final class yu2 {

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE;

    /* renamed from: f */
    @NotNull
    public static final C46474g0 f207018f;

    /* renamed from: g */
    public static final yu2 f207019g = new yu2("REMOVABLE", 0, "REMOVABLE");

    /* renamed from: h */
    public static final yu2 f207020h = new yu2("SELECTABLE", 1, "SELECTABLE");

    /* renamed from: i */
    public static final yu2 f207021i = new yu2("STATIC", 2, "STATIC");

    /* renamed from: j */
    public static final yu2 f207022j = new yu2("TOGGLEABLE", 3, "TOGGLEABLE");

    /* renamed from: k */
    public static final yu2 f207023k = new yu2("UNKNOWN__", 4, "UNKNOWN__");

    /* renamed from: l */
    public static final /* synthetic */ yu2[] f207024l;

    /* renamed from: m */
    public static final /* synthetic */ EnumEntries f207025m;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final String rawValue;

    /* compiled from: PriceMatchPromiseState.kt */
    @Metadata(m122959d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bR\u0017\u0010\n\u001a\u00020\t8\u0006¢\u0006\f\n\u0004\b\n\u0010\u000b\u001a\u0004\b\f\u0010\r¨\u0006\u000e"}, m122960d2 = {"Lmd0/yu2$a;", "", "<init>", "()V", "", "rawValue", "Lmd0/yu2;", "b", "(Ljava/lang/String;)Lmd0/yu2;", "Lma/g0;", "type", "Lma/g0;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Lma/g0;", "bex-api-schema_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: md0.yu2$a, reason: from kotlin metadata */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        /* renamed from: a */
        public final C46474g0 m163059a() {
            return yu2.f207018f;
        }

        @NotNull
        /* renamed from: b */
        public final yu2 m163060b(@NotNull String rawValue) {
            yu2 next;
            Intrinsics.checkNotNullParameter(rawValue, "rawValue");
            Iterator<yu2> it = yu2.m163057i().iterator();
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
            yu2 yu2Var = next;
            return yu2Var == null ? yu2.f207023k : yu2Var;
        }

        public Companion() {
        }
    }

    static {
        yu2[] yu2VarArrM163055a = m163055a();
        f207024l = yu2VarArrM163055a;
        f207025m = EnumEntriesKt.m123683a(yu2VarArrM163055a);
        INSTANCE = new Companion(null);
        f207018f = new C46474g0("PriceMatchPromiseState", C41063f.m123530q("REMOVABLE", "SELECTABLE", "STATIC", "TOGGLEABLE"));
    }

    public yu2(String str, int i14, String str2) {
        this.rawValue = str2;
    }

    /* renamed from: a */
    public static final /* synthetic */ yu2[] m163055a() {
        return new yu2[]{f207019g, f207020h, f207021i, f207022j, f207023k};
    }

    @NotNull
    /* renamed from: i */
    public static EnumEntries<yu2> m163057i() {
        return f207025m;
    }

    public static yu2 valueOf(String str) {
        return (yu2) Enum.valueOf(yu2.class, str);
    }

    public static yu2[] values() {
        return (yu2[]) f207024l.clone();
    }

    @NotNull
    /* renamed from: l, reason: from getter */
    public final String getRawValue() {
        return this.rawValue;
    }
}
