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
/* compiled from: ExperimentalActionType.kt */
@Metadata(m122959d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0010\u000e\n\u0002\b\u000e\b\u0086\u0081\u0002\u0018\u0000 \n2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\u000bB\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\b\u0010\tj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000f¨\u0006\u0010"}, m122960d2 = {"Lmd0/wt0;", "", "", "rawValue", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "d", "Ljava/lang/String;", "l", "()Ljava/lang/String;", "e", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "g", "h", "i", "j", "bex-api-schema_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes17.dex */
public final class wt0 {

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE;

    /* renamed from: f */
    @NotNull
    public static final C46474g0 f205658f;

    /* renamed from: g */
    public static final wt0 f205659g = new wt0("JUMPLINK", 0, "JUMPLINK");

    /* renamed from: h */
    public static final wt0 f205660h = new wt0("MODAL", 1, "MODAL");

    /* renamed from: i */
    public static final wt0 f205661i = new wt0("REDIRECT", 2, "REDIRECT");

    /* renamed from: j */
    public static final wt0 f205662j = new wt0("UNKNOWN__", 3, "UNKNOWN__");

    /* renamed from: k */
    public static final /* synthetic */ wt0[] f205663k;

    /* renamed from: l */
    public static final /* synthetic */ EnumEntries f205664l;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final String rawValue;

    /* compiled from: ExperimentalActionType.kt */
    @Metadata(m122959d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bR\u0017\u0010\n\u001a\u00020\t8\u0006¢\u0006\f\n\u0004\b\n\u0010\u000b\u001a\u0004\b\f\u0010\r¨\u0006\u000e"}, m122960d2 = {"Lmd0/wt0$a;", "", "<init>", "()V", "", "rawValue", "Lmd0/wt0;", "b", "(Ljava/lang/String;)Lmd0/wt0;", "Lma/g0;", "type", "Lma/g0;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Lma/g0;", "bex-api-schema_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: md0.wt0$a, reason: from kotlin metadata */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        /* renamed from: a */
        public final C46474g0 m161906a() {
            return wt0.f205658f;
        }

        @NotNull
        /* renamed from: b */
        public final wt0 m161907b(@NotNull String rawValue) {
            wt0 next;
            Intrinsics.checkNotNullParameter(rawValue, "rawValue");
            Iterator<wt0> it = wt0.m161904i().iterator();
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
            wt0 wt0Var = next;
            return wt0Var == null ? wt0.f205662j : wt0Var;
        }

        public Companion() {
        }
    }

    static {
        wt0[] wt0VarArrM161902a = m161902a();
        f205663k = wt0VarArrM161902a;
        f205664l = EnumEntriesKt.m123683a(wt0VarArrM161902a);
        INSTANCE = new Companion(null);
        f205658f = new C46474g0("ExperimentalActionType", C41063f.m123530q("JUMPLINK", "MODAL", "REDIRECT"));
    }

    public wt0(String str, int i14, String str2) {
        this.rawValue = str2;
    }

    /* renamed from: a */
    public static final /* synthetic */ wt0[] m161902a() {
        return new wt0[]{f205659g, f205660h, f205661i, f205662j};
    }

    @NotNull
    /* renamed from: i */
    public static EnumEntries<wt0> m161904i() {
        return f205664l;
    }

    public static wt0 valueOf(String str) {
        return (wt0) Enum.valueOf(wt0.class, str);
    }

    public static wt0[] values() {
        return (wt0[]) f205663k.clone();
    }

    @NotNull
    /* renamed from: l, reason: from getter */
    public final String getRawValue() {
        return this.rawValue;
    }
}
