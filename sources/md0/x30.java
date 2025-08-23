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
/* compiled from: ConfigTag.kt */
@Metadata(m122959d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0010\u000e\n\u0002\b\u0010\b\u0086\u0081\u0002\u0018\u0000 \n2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\u000bB\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\b\u0010\tj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010j\u0002\b\bj\u0002\b\u0011¨\u0006\u0012"}, m122960d2 = {"Lmd0/x30;", "", "", "rawValue", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "d", "Ljava/lang/String;", "l", "()Ljava/lang/String;", "e", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "g", "h", "i", "j", "k", "m", "bex-api-schema_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes17.dex */
public final class x30 {

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE;

    /* renamed from: f */
    @NotNull
    public static final C46474g0 f205861f;

    /* renamed from: g */
    public static final x30 f205862g = new x30("H1", 0, "H1");

    /* renamed from: h */
    public static final x30 f205863h = new x30("H2", 1, "H2");

    /* renamed from: i */
    public static final x30 f205864i = new x30("H3", 2, "H3");

    /* renamed from: j */
    public static final x30 f205865j = new x30("H4", 3, "H4");

    /* renamed from: k */
    public static final x30 f205866k = new x30("H5", 4, "H5");

    /* renamed from: l */
    public static final x30 f205867l = new x30("H6", 5, "H6");

    /* renamed from: m */
    public static final x30 f205868m = new x30("UNKNOWN__", 6, "UNKNOWN__");

    /* renamed from: n */
    public static final /* synthetic */ x30[] f205869n;

    /* renamed from: o */
    public static final /* synthetic */ EnumEntries f205870o;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final String rawValue;

    /* compiled from: ConfigTag.kt */
    @Metadata(m122959d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bR\u0017\u0010\n\u001a\u00020\t8\u0006¢\u0006\f\n\u0004\b\n\u0010\u000b\u001a\u0004\b\f\u0010\r¨\u0006\u000e"}, m122960d2 = {"Lmd0/x30$a;", "", "<init>", "()V", "", "rawValue", "Lmd0/x30;", "b", "(Ljava/lang/String;)Lmd0/x30;", "Lma/g0;", "type", "Lma/g0;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Lma/g0;", "bex-api-schema_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: md0.x30$a, reason: from kotlin metadata */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        /* renamed from: a */
        public final C46474g0 m162088a() {
            return x30.f205861f;
        }

        @NotNull
        /* renamed from: b */
        public final x30 m162089b(@NotNull String rawValue) {
            x30 next;
            Intrinsics.checkNotNullParameter(rawValue, "rawValue");
            Iterator<x30> it = x30.m162086i().iterator();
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
            x30 x30Var = next;
            return x30Var == null ? x30.f205868m : x30Var;
        }

        public Companion() {
        }
    }

    static {
        x30[] x30VarArrM162084a = m162084a();
        f205869n = x30VarArrM162084a;
        f205870o = EnumEntriesKt.m123683a(x30VarArrM162084a);
        INSTANCE = new Companion(null);
        f205861f = new C46474g0("ConfigTag", C41063f.m123530q("H1", "H2", "H3", "H4", "H5", "H6"));
    }

    public x30(String str, int i14, String str2) {
        this.rawValue = str2;
    }

    /* renamed from: a */
    public static final /* synthetic */ x30[] m162084a() {
        return new x30[]{f205862g, f205863h, f205864i, f205865j, f205866k, f205867l, f205868m};
    }

    @NotNull
    /* renamed from: i */
    public static EnumEntries<x30> m162086i() {
        return f205870o;
    }

    public static x30 valueOf(String str) {
        return (x30) Enum.valueOf(x30.class, str);
    }

    public static x30[] values() {
        return (x30[]) f205869n.clone();
    }

    @NotNull
    /* renamed from: l, reason: from getter */
    public final String getRawValue() {
        return this.rawValue;
    }
}
