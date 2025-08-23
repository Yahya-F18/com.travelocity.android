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
/* compiled from: EGDSMapInitialViewport.kt */
@Metadata(m122959d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0010\u000e\n\u0002\b\u000f\b\u0086\u0081\u0002\u0018\u0000 \n2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\u000bB\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\b\u0010\tj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010j\u0002\b\b¨\u0006\u0011"}, m122960d2 = {"Lmd0/on0;", "", "", "rawValue", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "d", "Ljava/lang/String;", "l", "()Ljava/lang/String;", "e", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "g", "h", "i", "j", "k", "bex-api-schema_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes17.dex */
public final class on0 {

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE;

    /* renamed from: f */
    @NotNull
    public static final C46474g0 f197146f;

    /* renamed from: g */
    public static final on0 f197147g = new on0("BOUNDS", 0, "BOUNDS");

    /* renamed from: h */
    public static final on0 f197148h = new on0("CENTER_AND_ZOOM", 1, "CENTER_AND_ZOOM");

    /* renamed from: i */
    public static final on0 f197149i = new on0("CENTERED_COMPUTED_BOUNDS", 2, "CENTERED_COMPUTED_BOUNDS");

    /* renamed from: j */
    public static final on0 f197150j = new on0("COMPUTED_BOUNDS", 3, "COMPUTED_BOUNDS");

    /* renamed from: k */
    public static final on0 f197151k = new on0("FIT_MARKERS", 4, "FIT_MARKERS");

    /* renamed from: l */
    public static final on0 f197152l = new on0("UNKNOWN__", 5, "UNKNOWN__");

    /* renamed from: m */
    public static final /* synthetic */ on0[] f197153m;

    /* renamed from: n */
    public static final /* synthetic */ EnumEntries f197154n;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final String rawValue;

    /* compiled from: EGDSMapInitialViewport.kt */
    @Metadata(m122959d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bR\u0017\u0010\n\u001a\u00020\t8\u0006¢\u0006\f\n\u0004\b\n\u0010\u000b\u001a\u0004\b\f\u0010\r¨\u0006\u000e"}, m122960d2 = {"Lmd0/on0$a;", "", "<init>", "()V", "", "rawValue", "Lmd0/on0;", "b", "(Ljava/lang/String;)Lmd0/on0;", "Lma/g0;", "type", "Lma/g0;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Lma/g0;", "bex-api-schema_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: md0.on0$a, reason: from kotlin metadata */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        /* renamed from: a */
        public final C46474g0 m155122a() {
            return on0.f197146f;
        }

        @NotNull
        /* renamed from: b */
        public final on0 m155123b(@NotNull String rawValue) {
            on0 next;
            Intrinsics.checkNotNullParameter(rawValue, "rawValue");
            Iterator<on0> it = on0.m155120i().iterator();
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
            on0 on0Var = next;
            return on0Var == null ? on0.f197152l : on0Var;
        }

        public Companion() {
        }
    }

    static {
        on0[] on0VarArrM155118a = m155118a();
        f197153m = on0VarArrM155118a;
        f197154n = EnumEntriesKt.m123683a(on0VarArrM155118a);
        INSTANCE = new Companion(null);
        f197146f = new C46474g0("EGDSMapInitialViewport", C41063f.m123530q("BOUNDS", "CENTER_AND_ZOOM", "CENTERED_COMPUTED_BOUNDS", "COMPUTED_BOUNDS", "FIT_MARKERS"));
    }

    public on0(String str, int i14, String str2) {
        this.rawValue = str2;
    }

    /* renamed from: a */
    public static final /* synthetic */ on0[] m155118a() {
        return new on0[]{f197147g, f197148h, f197149i, f197150j, f197151k, f197152l};
    }

    @NotNull
    /* renamed from: i */
    public static EnumEntries<on0> m155120i() {
        return f197154n;
    }

    public static on0 valueOf(String str) {
        return (on0) Enum.valueOf(on0.class, str);
    }

    public static on0[] values() {
        return (on0[]) f197153m.clone();
    }

    @NotNull
    /* renamed from: l, reason: from getter */
    public final String getRawValue() {
        return this.rawValue;
    }
}
