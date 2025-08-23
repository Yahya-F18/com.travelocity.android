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
/* compiled from: SmartFormHeadingSizeInput.kt */
@Metadata(m122959d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0010\u000e\n\u0002\b\u0012\b\u0086\u0081\u0002\u0018\u0000 \n2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\u000bB\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\b\u0010\tj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010j\u0002\b\bj\u0002\b\u0011j\u0002\b\u0012j\u0002\b\u0013¨\u0006\u0014"}, m122960d2 = {"Lmd0/eg3;", "", "", "rawValue", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "d", "Ljava/lang/String;", "l", "()Ljava/lang/String;", "e", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "g", "h", "i", "j", "k", "m", "n", "o", "bex-api-schema_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes17.dex */
public final class eg3 {

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE;

    /* renamed from: f */
    @NotNull
    public static final C46474g0 f190402f;

    /* renamed from: g */
    public static final eg3 f190403g = new eg3("EIGHT", 0, "EIGHT");

    /* renamed from: h */
    public static final eg3 f190404h = new eg3("FIVE", 1, "FIVE");

    /* renamed from: i */
    public static final eg3 f190405i = new eg3("FOUR", 2, "FOUR");

    /* renamed from: j */
    public static final eg3 f190406j = new eg3("ONE", 3, "ONE");

    /* renamed from: k */
    public static final eg3 f190407k = new eg3("SEVEN", 4, "SEVEN");

    /* renamed from: l */
    public static final eg3 f190408l = new eg3("SIX", 5, "SIX");

    /* renamed from: m */
    public static final eg3 f190409m = new eg3("THREE", 6, "THREE");

    /* renamed from: n */
    public static final eg3 f190410n = new eg3("TWO", 7, "TWO");

    /* renamed from: o */
    public static final eg3 f190411o = new eg3("UNKNOWN__", 8, "UNKNOWN__");

    /* renamed from: p */
    public static final /* synthetic */ eg3[] f190412p;

    /* renamed from: q */
    public static final /* synthetic */ EnumEntries f190413q;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final String rawValue;

    /* compiled from: SmartFormHeadingSizeInput.kt */
    @Metadata(m122959d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bR\u0017\u0010\n\u001a\u00020\t8\u0006¢\u0006\f\n\u0004\b\n\u0010\u000b\u001a\u0004\b\f\u0010\r¨\u0006\u000e"}, m122960d2 = {"Lmd0/eg3$a;", "", "<init>", "()V", "", "rawValue", "Lmd0/eg3;", "b", "(Ljava/lang/String;)Lmd0/eg3;", "Lma/g0;", "type", "Lma/g0;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Lma/g0;", "bex-api-schema_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: md0.eg3$a, reason: from kotlin metadata */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        /* renamed from: a */
        public final C46474g0 m149403a() {
            return eg3.f190402f;
        }

        @NotNull
        /* renamed from: b */
        public final eg3 m149404b(@NotNull String rawValue) {
            eg3 next;
            Intrinsics.checkNotNullParameter(rawValue, "rawValue");
            Iterator<eg3> it = eg3.m149401i().iterator();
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
            eg3 eg3Var = next;
            return eg3Var == null ? eg3.f190411o : eg3Var;
        }

        public Companion() {
        }
    }

    static {
        eg3[] eg3VarArrM149399a = m149399a();
        f190412p = eg3VarArrM149399a;
        f190413q = EnumEntriesKt.m123683a(eg3VarArrM149399a);
        INSTANCE = new Companion(null);
        f190402f = new C46474g0("SmartFormHeadingSizeInput", C41063f.m123530q("EIGHT", "FIVE", "FOUR", "ONE", "SEVEN", "SIX", "THREE", "TWO"));
    }

    public eg3(String str, int i14, String str2) {
        this.rawValue = str2;
    }

    /* renamed from: a */
    public static final /* synthetic */ eg3[] m149399a() {
        return new eg3[]{f190403g, f190404h, f190405i, f190406j, f190407k, f190408l, f190409m, f190410n, f190411o};
    }

    @NotNull
    /* renamed from: i */
    public static EnumEntries<eg3> m149401i() {
        return f190413q;
    }

    public static eg3 valueOf(String str) {
        return (eg3) Enum.valueOf(eg3.class, str);
    }

    public static eg3[] values() {
        return (eg3[]) f190412p.clone();
    }

    @NotNull
    /* renamed from: l, reason: from getter */
    public final String getRawValue() {
        return this.rawValue;
    }
}
