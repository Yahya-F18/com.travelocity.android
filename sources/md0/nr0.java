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
/* compiled from: EGDSTravelersValidationType.kt */
@Metadata(m122959d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0010\u000e\n\u0002\b\u000f\b\u0086\u0081\u0002\u0018\u0000 \n2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\u000bB\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\b\u0010\tj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010¨\u0006\u0011"}, m122960d2 = {"Lmd0/nr0;", "", "", "rawValue", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "d", "Ljava/lang/String;", "l", "()Ljava/lang/String;", "e", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "g", "h", "i", "j", "k", "bex-api-schema_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes17.dex */
public final class nr0 {

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE;

    /* renamed from: f */
    @NotNull
    public static final C46474g0 f196546f;

    /* renamed from: g */
    public static final nr0 f196547g = new nr0("CHILD_AGE_REQUIRED", 0, "CHILD_AGE_REQUIRED");

    /* renamed from: h */
    public static final nr0 f196548h = new nr0("MANY_INFANT_IN_SEAT", 1, "MANY_INFANT_IN_SEAT");

    /* renamed from: i */
    public static final nr0 f196549i = new nr0("MANY_INFANT_ON_LAP", 2, "MANY_INFANT_ON_LAP");

    /* renamed from: j */
    public static final nr0 f196550j = new nr0("MAX_TRAVELERS", 3, "MAX_TRAVELERS");

    /* renamed from: k */
    public static final nr0 f196551k = new nr0("UNKNOWN__", 4, "UNKNOWN__");

    /* renamed from: l */
    public static final /* synthetic */ nr0[] f196552l;

    /* renamed from: m */
    public static final /* synthetic */ EnumEntries f196553m;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final String rawValue;

    /* compiled from: EGDSTravelersValidationType.kt */
    @Metadata(m122959d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bR\u0017\u0010\n\u001a\u00020\t8\u0006¢\u0006\f\n\u0004\b\n\u0010\u000b\u001a\u0004\b\f\u0010\r¨\u0006\u000e"}, m122960d2 = {"Lmd0/nr0$a;", "", "<init>", "()V", "", "rawValue", "Lmd0/nr0;", "b", "(Ljava/lang/String;)Lmd0/nr0;", "Lma/g0;", "type", "Lma/g0;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Lma/g0;", "bex-api-schema_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: md0.nr0$a, reason: from kotlin metadata */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        /* renamed from: a */
        public final C46474g0 m154566a() {
            return nr0.f196546f;
        }

        @NotNull
        /* renamed from: b */
        public final nr0 m154567b(@NotNull String rawValue) {
            nr0 next;
            Intrinsics.checkNotNullParameter(rawValue, "rawValue");
            Iterator<nr0> it = nr0.m154564i().iterator();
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
            nr0 nr0Var = next;
            return nr0Var == null ? nr0.f196551k : nr0Var;
        }

        public Companion() {
        }
    }

    static {
        nr0[] nr0VarArrM154562a = m154562a();
        f196552l = nr0VarArrM154562a;
        f196553m = EnumEntriesKt.m123683a(nr0VarArrM154562a);
        INSTANCE = new Companion(null);
        f196546f = new C46474g0("EGDSTravelersValidationType", C41063f.m123530q("CHILD_AGE_REQUIRED", "MANY_INFANT_IN_SEAT", "MANY_INFANT_ON_LAP", "MAX_TRAVELERS"));
    }

    public nr0(String str, int i14, String str2) {
        this.rawValue = str2;
    }

    /* renamed from: a */
    public static final /* synthetic */ nr0[] m154562a() {
        return new nr0[]{f196547g, f196548h, f196549i, f196550j, f196551k};
    }

    @NotNull
    /* renamed from: i */
    public static EnumEntries<nr0> m154564i() {
        return f196553m;
    }

    public static nr0 valueOf(String str) {
        return (nr0) Enum.valueOf(nr0.class, str);
    }

    public static nr0[] values() {
        return (nr0[]) f196552l.clone();
    }

    @NotNull
    /* renamed from: l, reason: from getter */
    public final String getRawValue() {
        return this.rawValue;
    }
}
