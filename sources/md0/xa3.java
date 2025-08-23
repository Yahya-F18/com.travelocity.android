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
/* compiled from: ShoppingButtonType.kt */
@Metadata(m122959d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0010\u000e\n\u0002\b\u000e\b\u0086\u0081\u0002\u0018\u0000 \n2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\u000bB\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\b\u0010\tj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000f¨\u0006\u0010"}, m122960d2 = {"Lmd0/xa3;", "", "", "rawValue", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "d", "Ljava/lang/String;", "l", "()Ljava/lang/String;", "e", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "g", "h", "i", "j", "bex-api-schema_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes17.dex */
public final class xa3 {

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE;

    /* renamed from: f */
    @NotNull
    public static final C46474g0 f205999f;

    /* renamed from: g */
    public static final xa3 f206000g = new xa3("PRIMARY", 0, "PRIMARY");

    /* renamed from: h */
    public static final xa3 f206001h = new xa3("SECONDARY", 1, "SECONDARY");

    /* renamed from: i */
    public static final xa3 f206002i = new xa3("TERTIARY", 2, "TERTIARY");

    /* renamed from: j */
    public static final xa3 f206003j = new xa3("UNKNOWN__", 3, "UNKNOWN__");

    /* renamed from: k */
    public static final /* synthetic */ xa3[] f206004k;

    /* renamed from: l */
    public static final /* synthetic */ EnumEntries f206005l;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final String rawValue;

    /* compiled from: ShoppingButtonType.kt */
    @Metadata(m122959d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bR\u0017\u0010\n\u001a\u00020\t8\u0006¢\u0006\f\n\u0004\b\n\u0010\u000b\u001a\u0004\b\f\u0010\r¨\u0006\u000e"}, m122960d2 = {"Lmd0/xa3$a;", "", "<init>", "()V", "", "rawValue", "Lmd0/xa3;", "b", "(Ljava/lang/String;)Lmd0/xa3;", "Lma/g0;", "type", "Lma/g0;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Lma/g0;", "bex-api-schema_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: md0.xa3$a, reason: from kotlin metadata */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        /* renamed from: a */
        public final C46474g0 m162205a() {
            return xa3.f205999f;
        }

        @NotNull
        /* renamed from: b */
        public final xa3 m162206b(@NotNull String rawValue) {
            xa3 next;
            Intrinsics.checkNotNullParameter(rawValue, "rawValue");
            Iterator<xa3> it = xa3.m162203i().iterator();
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
            xa3 xa3Var = next;
            return xa3Var == null ? xa3.f206003j : xa3Var;
        }

        public Companion() {
        }
    }

    static {
        xa3[] xa3VarArrM162201a = m162201a();
        f206004k = xa3VarArrM162201a;
        f206005l = EnumEntriesKt.m123683a(xa3VarArrM162201a);
        INSTANCE = new Companion(null);
        f205999f = new C46474g0("ShoppingButtonType", C41063f.m123530q("PRIMARY", "SECONDARY", "TERTIARY"));
    }

    public xa3(String str, int i14, String str2) {
        this.rawValue = str2;
    }

    /* renamed from: a */
    public static final /* synthetic */ xa3[] m162201a() {
        return new xa3[]{f206000g, f206001h, f206002i, f206003j};
    }

    @NotNull
    /* renamed from: i */
    public static EnumEntries<xa3> m162203i() {
        return f206005l;
    }

    public static xa3 valueOf(String str) {
        return (xa3) Enum.valueOf(xa3.class, str);
    }

    public static xa3[] values() {
        return (xa3[]) f206004k.clone();
    }

    @NotNull
    /* renamed from: l, reason: from getter */
    public final String getRawValue() {
        return this.rawValue;
    }
}
