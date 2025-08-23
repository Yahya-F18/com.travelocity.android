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
/* compiled from: PaymentState.kt */
@Metadata(m122959d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0010\u000e\n\u0002\b\u0011\b\u0086\u0081\u0002\u0018\u0000 \n2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\u000bB\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\b\u0010\tj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010j\u0002\b\bj\u0002\b\u0011j\u0002\b\u0012¨\u0006\u0013"}, m122960d2 = {"Lmd0/lq2;", "", "", "rawValue", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "d", "Ljava/lang/String;", "l", "()Ljava/lang/String;", "e", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "g", "h", "i", "j", "k", "m", "n", "bex-api-schema_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes17.dex */
public final class lq2 {

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE;

    /* renamed from: f */
    @NotNull
    public static final C46474g0 f195173f;

    /* renamed from: g */
    public static final lq2 f195174g = new lq2("STATE_CANCELLED", 0, "STATE_CANCELLED");

    /* renamed from: h */
    public static final lq2 f195175h = new lq2("STATE_DISABLED", 1, "STATE_DISABLED");

    /* renamed from: i */
    public static final lq2 f195176i = new lq2("STATE_INVALID", 2, "STATE_INVALID");

    /* renamed from: j */
    public static final lq2 f195177j = new lq2("STATE_REMOVED", 3, "STATE_REMOVED");

    /* renamed from: k */
    public static final lq2 f195178k = new lq2("STATE_SELECTED", 4, "STATE_SELECTED");

    /* renamed from: l */
    public static final lq2 f195179l = new lq2("STATE_UNSELECTED", 5, "STATE_UNSELECTED");

    /* renamed from: m */
    public static final lq2 f195180m = new lq2("UNRECOGNIZED", 6, "UNRECOGNIZED");

    /* renamed from: n */
    public static final lq2 f195181n = new lq2("UNKNOWN__", 7, "UNKNOWN__");

    /* renamed from: o */
    public static final /* synthetic */ lq2[] f195182o;

    /* renamed from: p */
    public static final /* synthetic */ EnumEntries f195183p;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final String rawValue;

    /* compiled from: PaymentState.kt */
    @Metadata(m122959d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bR\u0017\u0010\n\u001a\u00020\t8\u0006¢\u0006\f\n\u0004\b\n\u0010\u000b\u001a\u0004\b\f\u0010\r¨\u0006\u000e"}, m122960d2 = {"Lmd0/lq2$a;", "", "<init>", "()V", "", "rawValue", "Lmd0/lq2;", "b", "(Ljava/lang/String;)Lmd0/lq2;", "Lma/g0;", "type", "Lma/g0;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Lma/g0;", "bex-api-schema_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: md0.lq2$a, reason: from kotlin metadata */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        /* renamed from: a */
        public final C46474g0 m153413a() {
            return lq2.f195173f;
        }

        @NotNull
        /* renamed from: b */
        public final lq2 m153414b(@NotNull String rawValue) {
            lq2 next;
            Intrinsics.checkNotNullParameter(rawValue, "rawValue");
            Iterator<lq2> it = lq2.m153411i().iterator();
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
            lq2 lq2Var = next;
            return lq2Var == null ? lq2.f195181n : lq2Var;
        }

        public Companion() {
        }
    }

    static {
        lq2[] lq2VarArrM153409a = m153409a();
        f195182o = lq2VarArrM153409a;
        f195183p = EnumEntriesKt.m123683a(lq2VarArrM153409a);
        INSTANCE = new Companion(null);
        f195173f = new C46474g0("PaymentState", C41063f.m123530q("STATE_CANCELLED", "STATE_DISABLED", "STATE_INVALID", "STATE_REMOVED", "STATE_SELECTED", "STATE_UNSELECTED", "UNRECOGNIZED"));
    }

    public lq2(String str, int i14, String str2) {
        this.rawValue = str2;
    }

    /* renamed from: a */
    public static final /* synthetic */ lq2[] m153409a() {
        return new lq2[]{f195174g, f195175h, f195176i, f195177j, f195178k, f195179l, f195180m, f195181n};
    }

    @NotNull
    /* renamed from: i */
    public static EnumEntries<lq2> m153411i() {
        return f195183p;
    }

    public static lq2 valueOf(String str) {
        return (lq2) Enum.valueOf(lq2.class, str);
    }

    public static lq2[] values() {
        return (lq2[]) f195182o.clone();
    }

    @NotNull
    /* renamed from: l, reason: from getter */
    public final String getRawValue() {
        return this.rawValue;
    }
}
