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
/* compiled from: CheckoutValidityWithReason.kt */
@Metadata(m122959d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0010\u000e\n\u0002\b\u000f\b\u0086\u0081\u0002\u0018\u0000 \n2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\u000bB\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\b\u0010\tj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010¨\u0006\u0011"}, m122960d2 = {"Lmd0/n00;", "", "", "rawValue", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "d", "Ljava/lang/String;", "l", "()Ljava/lang/String;", "e", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "g", "h", "i", "j", "k", "bex-api-schema_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes17.dex */
public final class n00 {

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE;

    /* renamed from: f */
    @NotNull
    public static final C46474g0 f196096f;

    /* renamed from: g */
    public static final n00 f196097g = new n00("INVALID", 0, "INVALID");

    /* renamed from: h */
    public static final n00 f196098h = new n00("INVALID_DUE_TO_CHANGEOVER_EXCLUSION", 1, "INVALID_DUE_TO_CHANGEOVER_EXCLUSION");

    /* renamed from: i */
    public static final n00 f196099i = new n00("INVALID_DUE_TO_NON_CHANGEOVER_DAY_OF_WEEK", 2, "INVALID_DUE_TO_NON_CHANGEOVER_DAY_OF_WEEK");

    /* renamed from: j */
    public static final n00 f196100j = new n00("VALID", 3, "VALID");

    /* renamed from: k */
    public static final n00 f196101k = new n00("UNKNOWN__", 4, "UNKNOWN__");

    /* renamed from: l */
    public static final /* synthetic */ n00[] f196102l;

    /* renamed from: m */
    public static final /* synthetic */ EnumEntries f196103m;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final String rawValue;

    /* compiled from: CheckoutValidityWithReason.kt */
    @Metadata(m122959d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bR\u0017\u0010\n\u001a\u00020\t8\u0006¢\u0006\f\n\u0004\b\n\u0010\u000b\u001a\u0004\b\f\u0010\r¨\u0006\u000e"}, m122960d2 = {"Lmd0/n00$a;", "", "<init>", "()V", "", "rawValue", "Lmd0/n00;", "b", "(Ljava/lang/String;)Lmd0/n00;", "Lma/g0;", "type", "Lma/g0;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Lma/g0;", "bex-api-schema_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: md0.n00$a, reason: from kotlin metadata */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        /* renamed from: a */
        public final C46474g0 m154165a() {
            return n00.f196096f;
        }

        @NotNull
        /* renamed from: b */
        public final n00 m154166b(@NotNull String rawValue) {
            n00 next;
            Intrinsics.checkNotNullParameter(rawValue, "rawValue");
            Iterator<n00> it = n00.m154163i().iterator();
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
            n00 n00Var = next;
            return n00Var == null ? n00.f196101k : n00Var;
        }

        public Companion() {
        }
    }

    static {
        n00[] n00VarArrM154161a = m154161a();
        f196102l = n00VarArrM154161a;
        f196103m = EnumEntriesKt.m123683a(n00VarArrM154161a);
        INSTANCE = new Companion(null);
        f196096f = new C46474g0("CheckoutValidityWithReason", C41063f.m123530q("INVALID", "INVALID_DUE_TO_CHANGEOVER_EXCLUSION", "INVALID_DUE_TO_NON_CHANGEOVER_DAY_OF_WEEK", "VALID"));
    }

    public n00(String str, int i14, String str2) {
        this.rawValue = str2;
    }

    /* renamed from: a */
    public static final /* synthetic */ n00[] m154161a() {
        return new n00[]{f196097g, f196098h, f196099i, f196100j, f196101k};
    }

    @NotNull
    /* renamed from: i */
    public static EnumEntries<n00> m154163i() {
        return f196103m;
    }

    public static n00 valueOf(String str) {
        return (n00) Enum.valueOf(n00.class, str);
    }

    public static n00[] values() {
        return (n00[]) f196102l.clone();
    }

    @NotNull
    /* renamed from: l, reason: from getter */
    public final String getRawValue() {
        return this.rawValue;
    }
}
