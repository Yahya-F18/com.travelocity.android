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
/* compiled from: PropertyCancellationPolicyType.kt */
@Metadata(m122959d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0010\u000e\n\u0002\b\u000e\b\u0086\u0081\u0002\u0018\u0000 \n2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\u000bB\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\b\u0010\tj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000f¨\u0006\u0010"}, m122960d2 = {"Lmd0/oz2;", "", "", "rawValue", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "d", "Ljava/lang/String;", "l", "()Ljava/lang/String;", "e", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "g", "h", "i", "j", "bex-api-schema_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes17.dex */
public final class oz2 {

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE;

    /* renamed from: f */
    @NotNull
    public static final C46474g0 f197389f;

    /* renamed from: g */
    public static final oz2 f197390g = new oz2("NON_REFUNDABLE", 0, "NON_REFUNDABLE");

    /* renamed from: h */
    public static final oz2 f197391h = new oz2("REFUNDABLE_WITH_NO_PENALTY", 1, "REFUNDABLE_WITH_NO_PENALTY");

    /* renamed from: i */
    public static final oz2 f197392i = new oz2("REFUNDABLE_WITH_PENALTY", 2, "REFUNDABLE_WITH_PENALTY");

    /* renamed from: j */
    public static final oz2 f197393j = new oz2("UNKNOWN__", 3, "UNKNOWN__");

    /* renamed from: k */
    public static final /* synthetic */ oz2[] f197394k;

    /* renamed from: l */
    public static final /* synthetic */ EnumEntries f197395l;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final String rawValue;

    /* compiled from: PropertyCancellationPolicyType.kt */
    @Metadata(m122959d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bR\u0017\u0010\n\u001a\u00020\t8\u0006¢\u0006\f\n\u0004\b\n\u0010\u000b\u001a\u0004\b\f\u0010\r¨\u0006\u000e"}, m122960d2 = {"Lmd0/oz2$a;", "", "<init>", "()V", "", "rawValue", "Lmd0/oz2;", "b", "(Ljava/lang/String;)Lmd0/oz2;", "Lma/g0;", "type", "Lma/g0;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Lma/g0;", "bex-api-schema_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: md0.oz2$a, reason: from kotlin metadata */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        /* renamed from: a */
        public final C46474g0 m155316a() {
            return oz2.f197389f;
        }

        @NotNull
        /* renamed from: b */
        public final oz2 m155317b(@NotNull String rawValue) {
            oz2 next;
            Intrinsics.checkNotNullParameter(rawValue, "rawValue");
            Iterator<oz2> it = oz2.m155314i().iterator();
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
            oz2 oz2Var = next;
            return oz2Var == null ? oz2.f197393j : oz2Var;
        }

        public Companion() {
        }
    }

    static {
        oz2[] oz2VarArrM155312a = m155312a();
        f197394k = oz2VarArrM155312a;
        f197395l = EnumEntriesKt.m123683a(oz2VarArrM155312a);
        INSTANCE = new Companion(null);
        f197389f = new C46474g0("PropertyCancellationPolicyType", C41063f.m123530q("NON_REFUNDABLE", "REFUNDABLE_WITH_NO_PENALTY", "REFUNDABLE_WITH_PENALTY"));
    }

    public oz2(String str, int i14, String str2) {
        this.rawValue = str2;
    }

    /* renamed from: a */
    public static final /* synthetic */ oz2[] m155312a() {
        return new oz2[]{f197390g, f197391h, f197392i, f197393j};
    }

    @NotNull
    /* renamed from: i */
    public static EnumEntries<oz2> m155314i() {
        return f197395l;
    }

    public static oz2 valueOf(String str) {
        return (oz2) Enum.valueOf(oz2.class, str);
    }

    public static oz2[] values() {
        return (oz2[]) f197394k.clone();
    }

    @NotNull
    /* renamed from: l, reason: from getter */
    public final String getRawValue() {
        return this.rawValue;
    }
}
