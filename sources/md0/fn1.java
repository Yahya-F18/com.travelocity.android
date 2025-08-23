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
/* compiled from: ImmersiveViewNavigationType.kt */
@Metadata(m122959d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0010\u000e\n\u0002\b\r\b\u0086\u0081\u0002\u0018\u0000 \n2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\u000bB\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\b\u0010\tj\u0002\b\fj\u0002\b\rj\u0002\b\u000e¨\u0006\u000f"}, m122960d2 = {"Lmd0/fn1;", "", "", "rawValue", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "d", "Ljava/lang/String;", "l", "()Ljava/lang/String;", "e", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "g", "h", "i", "bex-api-schema_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes17.dex */
public final class fn1 {

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE;

    /* renamed from: f */
    @NotNull
    public static final C46474g0 f191195f;

    /* renamed from: g */
    public static final fn1 f191196g = new fn1("SWIPE_HORIZONTAL", 0, "SWIPE_HORIZONTAL");

    /* renamed from: h */
    public static final fn1 f191197h = new fn1("SWIPE_VERTICAL", 1, "SWIPE_VERTICAL");

    /* renamed from: i */
    public static final fn1 f191198i = new fn1("UNKNOWN__", 2, "UNKNOWN__");

    /* renamed from: j */
    public static final /* synthetic */ fn1[] f191199j;

    /* renamed from: k */
    public static final /* synthetic */ EnumEntries f191200k;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final String rawValue;

    /* compiled from: ImmersiveViewNavigationType.kt */
    @Metadata(m122959d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bR\u0017\u0010\n\u001a\u00020\t8\u0006¢\u0006\f\n\u0004\b\n\u0010\u000b\u001a\u0004\b\f\u0010\r¨\u0006\u000e"}, m122960d2 = {"Lmd0/fn1$a;", "", "<init>", "()V", "", "rawValue", "Lmd0/fn1;", "b", "(Ljava/lang/String;)Lmd0/fn1;", "Lma/g0;", "type", "Lma/g0;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Lma/g0;", "bex-api-schema_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: md0.fn1$a, reason: from kotlin metadata */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        /* renamed from: a */
        public final C46474g0 m150076a() {
            return fn1.f191195f;
        }

        @NotNull
        /* renamed from: b */
        public final fn1 m150077b(@NotNull String rawValue) {
            fn1 next;
            Intrinsics.checkNotNullParameter(rawValue, "rawValue");
            Iterator<fn1> it = fn1.m150074i().iterator();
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
            fn1 fn1Var = next;
            return fn1Var == null ? fn1.f191198i : fn1Var;
        }

        public Companion() {
        }
    }

    static {
        fn1[] fn1VarArrM150072a = m150072a();
        f191199j = fn1VarArrM150072a;
        f191200k = EnumEntriesKt.m123683a(fn1VarArrM150072a);
        INSTANCE = new Companion(null);
        f191195f = new C46474g0("ImmersiveViewNavigationType", C41063f.m123530q("SWIPE_HORIZONTAL", "SWIPE_VERTICAL"));
    }

    public fn1(String str, int i14, String str2) {
        this.rawValue = str2;
    }

    /* renamed from: a */
    public static final /* synthetic */ fn1[] m150072a() {
        return new fn1[]{f191196g, f191197h, f191198i};
    }

    @NotNull
    /* renamed from: i */
    public static EnumEntries<fn1> m150074i() {
        return f191200k;
    }

    public static fn1 valueOf(String str) {
        return (fn1) Enum.valueOf(fn1.class, str);
    }

    public static fn1[] values() {
        return (fn1[]) f191199j.clone();
    }

    @NotNull
    /* renamed from: l, reason: from getter */
    public final String getRawValue() {
        return this.rawValue;
    }
}
