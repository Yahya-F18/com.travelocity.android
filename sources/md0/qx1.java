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
/* compiled from: LegalConcept.kt */
@Metadata(m122959d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0010\u000e\n\u0002\b\u000f\b\u0086\u0081\u0002\u0018\u0000 \n2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\u000bB\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\b\u0010\tj\u0002\b\fj\u0002\b\rj\u0002\b\bj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010¨\u0006\u0011"}, m122960d2 = {"Lmd0/qx1;", "", "", "rawValue", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "d", "Ljava/lang/String;", "i", "()Ljava/lang/String;", "e", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "g", "h", "j", "k", "l", "bex-api-schema_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes17.dex */
public final class qx1 {

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE;

    /* renamed from: f */
    @NotNull
    public static final C46474g0 f198704f;

    /* renamed from: g */
    public static final qx1 f198705g = new qx1("LEGAL_CONCEPT_COOKIES", 0, "LEGAL_CONCEPT_COOKIES");

    /* renamed from: h */
    public static final qx1 f198706h = new qx1("LEGAL_CONCEPT_INVALID", 1, "LEGAL_CONCEPT_INVALID");

    /* renamed from: i */
    public static final qx1 f198707i = new qx1("LEGAL_CONCEPT_PRIVACY", 2, "LEGAL_CONCEPT_PRIVACY");

    /* renamed from: j */
    public static final qx1 f198708j = new qx1("LEGAL_CONCEPT_SORT_AND_FILTER", 3, "LEGAL_CONCEPT_SORT_AND_FILTER");

    /* renamed from: k */
    public static final qx1 f198709k = new qx1("LEGAL_CONCEPT_TERMS_AND_CONDITIONS", 4, "LEGAL_CONCEPT_TERMS_AND_CONDITIONS");

    /* renamed from: l */
    public static final qx1 f198710l = new qx1("UNKNOWN__", 5, "UNKNOWN__");

    /* renamed from: m */
    public static final /* synthetic */ qx1[] f198711m;

    /* renamed from: n */
    public static final /* synthetic */ EnumEntries f198712n;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final String rawValue;

    /* compiled from: LegalConcept.kt */
    @Metadata(m122959d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, m122960d2 = {"Lmd0/qx1$a;", "", "<init>", "()V", "", "rawValue", "Lmd0/qx1;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Ljava/lang/String;)Lmd0/qx1;", "bex-api-schema_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: md0.qx1$a, reason: from kotlin metadata */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        /* renamed from: a */
        public final qx1 m156466a(@NotNull String rawValue) {
            qx1 next;
            Intrinsics.checkNotNullParameter(rawValue, "rawValue");
            Iterator<qx1> it = qx1.m156464b().iterator();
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
            qx1 qx1Var = next;
            return qx1Var == null ? qx1.f198710l : qx1Var;
        }

        public Companion() {
        }
    }

    static {
        qx1[] qx1VarArrM156463a = m156463a();
        f198711m = qx1VarArrM156463a;
        f198712n = EnumEntriesKt.m123683a(qx1VarArrM156463a);
        INSTANCE = new Companion(null);
        f198704f = new C46474g0("LegalConcept", C41063f.m123530q("LEGAL_CONCEPT_COOKIES", "LEGAL_CONCEPT_INVALID", "LEGAL_CONCEPT_PRIVACY", "LEGAL_CONCEPT_SORT_AND_FILTER", "LEGAL_CONCEPT_TERMS_AND_CONDITIONS"));
    }

    public qx1(String str, int i14, String str2) {
        this.rawValue = str2;
    }

    /* renamed from: a */
    public static final /* synthetic */ qx1[] m156463a() {
        return new qx1[]{f198705g, f198706h, f198707i, f198708j, f198709k, f198710l};
    }

    @NotNull
    /* renamed from: b */
    public static EnumEntries<qx1> m156464b() {
        return f198712n;
    }

    public static qx1 valueOf(String str) {
        return (qx1) Enum.valueOf(qx1.class, str);
    }

    public static qx1[] values() {
        return (qx1[]) f198711m.clone();
    }

    @NotNull
    /* renamed from: i, reason: from getter */
    public final String getRawValue() {
        return this.rawValue;
    }
}
