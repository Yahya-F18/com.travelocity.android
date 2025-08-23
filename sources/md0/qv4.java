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
/* compiled from: UniversalProfileExperienceType.kt */
@Metadata(m122959d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0010\u000e\n\u0002\b\u0012\b\u0086\u0081\u0002\u0018\u0000 \n2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\u000bB\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\b\u0010\tj\u0002\b\fj\u0002\b\rj\u0002\b\bj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010j\u0002\b\u0011j\u0002\b\u0012j\u0002\b\u0013¨\u0006\u0014"}, m122960d2 = {"Lmd0/qv4;", "", "", "rawValue", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "d", "Ljava/lang/String;", "i", "()Ljava/lang/String;", "e", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "g", "h", "j", "k", "l", "m", "n", "o", "bex-api-schema_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes17.dex */
public final class qv4 {

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE;

    /* renamed from: f */
    @NotNull
    public static final C46474g0 f198657f;

    /* renamed from: g */
    public static final qv4 f198658g = new qv4("ADDITIONAL_TRAVELER", 0, "ADDITIONAL_TRAVELER");

    /* renamed from: h */
    public static final qv4 f198659h = new qv4("COMMUNICATION_PREFERENCES", 1, "COMMUNICATION_PREFERENCES");

    /* renamed from: i */
    public static final qv4 f198660i = new qv4("HELP", 2, "HELP");

    /* renamed from: j */
    public static final qv4 f198661j = new qv4("LEGAL", 3, "LEGAL");

    /* renamed from: k */
    public static final qv4 f198662k = new qv4("PROFILE", 4, "PROFILE");

    /* renamed from: l */
    public static final qv4 f198663l = new qv4("SESSION_MANAGEMENT", 5, "SESSION_MANAGEMENT");

    /* renamed from: m */
    public static final qv4 f198664m = new qv4("SETTINGS", 6, "SETTINGS");

    /* renamed from: n */
    public static final qv4 f198665n = new qv4("TRAVELER_DOCUMENTS", 7, "TRAVELER_DOCUMENTS");

    /* renamed from: o */
    public static final qv4 f198666o = new qv4("UNKNOWN__", 8, "UNKNOWN__");

    /* renamed from: p */
    public static final /* synthetic */ qv4[] f198667p;

    /* renamed from: q */
    public static final /* synthetic */ EnumEntries f198668q;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final String rawValue;

    /* compiled from: UniversalProfileExperienceType.kt */
    @Metadata(m122959d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, m122960d2 = {"Lmd0/qv4$a;", "", "<init>", "()V", "", "rawValue", "Lmd0/qv4;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Ljava/lang/String;)Lmd0/qv4;", "bex-api-schema_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: md0.qv4$a, reason: from kotlin metadata */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        /* renamed from: a */
        public final qv4 m156434a(@NotNull String rawValue) {
            qv4 next;
            Intrinsics.checkNotNullParameter(rawValue, "rawValue");
            Iterator<qv4> it = qv4.m156432b().iterator();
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
            qv4 qv4Var = next;
            return qv4Var == null ? qv4.f198666o : qv4Var;
        }

        public Companion() {
        }
    }

    static {
        qv4[] qv4VarArrM156431a = m156431a();
        f198667p = qv4VarArrM156431a;
        f198668q = EnumEntriesKt.m123683a(qv4VarArrM156431a);
        INSTANCE = new Companion(null);
        f198657f = new C46474g0("UniversalProfileExperienceType", C41063f.m123530q("ADDITIONAL_TRAVELER", "COMMUNICATION_PREFERENCES", "HELP", "LEGAL", "PROFILE", "SESSION_MANAGEMENT", "SETTINGS", "TRAVELER_DOCUMENTS"));
    }

    public qv4(String str, int i14, String str2) {
        this.rawValue = str2;
    }

    /* renamed from: a */
    public static final /* synthetic */ qv4[] m156431a() {
        return new qv4[]{f198658g, f198659h, f198660i, f198661j, f198662k, f198663l, f198664m, f198665n, f198666o};
    }

    @NotNull
    /* renamed from: b */
    public static EnumEntries<qv4> m156432b() {
        return f198668q;
    }

    public static qv4 valueOf(String str) {
        return (qv4) Enum.valueOf(qv4.class, str);
    }

    public static qv4[] values() {
        return (qv4[]) f198667p.clone();
    }

    @NotNull
    /* renamed from: i, reason: from getter */
    public final String getRawValue() {
        return this.rawValue;
    }
}
