package md0;

import com.expedia.cars.utils.ShoppingSearchCriteria;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import io.ably.lib.transport.Defaults;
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
/* compiled from: MessageType.kt */
@Metadata(m122959d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0010\u000e\n\u0002\b\u001b\b\u0086\u0081\u0002\u0018\u0000 \n2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\u000bB\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\b\u0010\tj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010j\u0002\b\bj\u0002\b\u0011j\u0002\b\u0012j\u0002\b\u0013j\u0002\b\u0014j\u0002\b\u0015j\u0002\b\u0016j\u0002\b\u0017j\u0002\b\u0018j\u0002\b\u0019j\u0002\b\u001aj\u0002\b\u001bj\u0002\b\u001c¨\u0006\u001d"}, m122960d2 = {"Lmd0/p92;", "", "", "rawValue", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "d", "Ljava/lang/String;", "l", "()Ljava/lang/String;", "e", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "g", "h", "i", "j", "k", "m", "n", "o", "p", "q", "r", "s", "t", "u", Defaults.ABLY_VERSION_PARAM, "w", "x", "bex-api-schema_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes17.dex */
public final class p92 {

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE;

    /* renamed from: f */
    @NotNull
    public static final C46474g0 f197573f;

    /* renamed from: g */
    public static final p92 f197574g = new p92("ADDON", 0, "ADDON");

    /* renamed from: h */
    public static final p92 f197575h = new p92("BRANDED_THEME_ACCENT", 1, "BRANDED_THEME_ACCENT");

    /* renamed from: i */
    public static final p92 f197576i = new p92("BRANDED_THEME_DARK", 2, "BRANDED_THEME_DARK");

    /* renamed from: j */
    public static final p92 f197577j = new p92("BRANDED_THEME_LIGHT", 3, "BRANDED_THEME_LIGHT");

    /* renamed from: k */
    public static final p92 f197578k = new p92("COMPRESSION", 4, "COMPRESSION");

    /* renamed from: l */
    public static final p92 f197579l = new p92("COUPON", 5, "COUPON");

    /* renamed from: m */
    public static final p92 f197580m = new p92("DOUBLE_POINTS", 6, "DOUBLE_POINTS");

    /* renamed from: n */
    public static final p92 f197581n = new p92(ShoppingSearchCriteria.VALUE_FREE_CANCELLATION, 7, ShoppingSearchCriteria.VALUE_FREE_CANCELLATION);

    /* renamed from: o */
    public static final p92 f197582o = new p92("FREE_LX", 8, "FREE_LX");

    /* renamed from: p */
    public static final p92 f197583p = new p92("HOTRATE", 9, "HOTRATE");

    /* renamed from: q */
    public static final p92 f197584q = new p92("LEGAL", 10, "LEGAL");

    /* renamed from: r */
    public static final p92 f197585r = new p92("LOGIN", 11, "LOGIN");

    /* renamed from: s */
    public static final p92 f197586s = new p92("LOYALTY", 12, "LOYALTY");

    /* renamed from: t */
    public static final p92 f197587t = new p92("NO_CC", 13, "NO_CC");

    /* renamed from: u */
    public static final p92 f197588u = new p92("OVERFILTERED", 14, "OVERFILTERED");

    /* renamed from: v */
    public static final p92 f197589v = new p92("PARTNER_LINKOFF", 15, "PARTNER_LINKOFF");

    /* renamed from: w */
    public static final p92 f197590w = new p92("VACATION_RENTALS", 16, "VACATION_RENTALS");

    /* renamed from: x */
    public static final p92 f197591x = new p92("UNKNOWN__", 17, "UNKNOWN__");

    /* renamed from: y */
    public static final /* synthetic */ p92[] f197592y;

    /* renamed from: z */
    public static final /* synthetic */ EnumEntries f197593z;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final String rawValue;

    /* compiled from: MessageType.kt */
    @Metadata(m122959d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bR\u0017\u0010\n\u001a\u00020\t8\u0006¢\u0006\f\n\u0004\b\n\u0010\u000b\u001a\u0004\b\f\u0010\r¨\u0006\u000e"}, m122960d2 = {"Lmd0/p92$a;", "", "<init>", "()V", "", "rawValue", "Lmd0/p92;", "b", "(Ljava/lang/String;)Lmd0/p92;", "Lma/g0;", "type", "Lma/g0;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Lma/g0;", "bex-api-schema_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: md0.p92$a, reason: from kotlin metadata */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        /* renamed from: a */
        public final C46474g0 m155479a() {
            return p92.f197573f;
        }

        @NotNull
        /* renamed from: b */
        public final p92 m155480b(@NotNull String rawValue) {
            p92 next;
            Intrinsics.checkNotNullParameter(rawValue, "rawValue");
            Iterator<p92> it = p92.m155477i().iterator();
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
            p92 p92Var = next;
            return p92Var == null ? p92.f197591x : p92Var;
        }

        public Companion() {
        }
    }

    static {
        p92[] p92VarArrM155475a = m155475a();
        f197592y = p92VarArrM155475a;
        f197593z = EnumEntriesKt.m123683a(p92VarArrM155475a);
        INSTANCE = new Companion(null);
        f197573f = new C46474g0("MessageType", C41063f.m123530q("ADDON", "BRANDED_THEME_ACCENT", "BRANDED_THEME_DARK", "BRANDED_THEME_LIGHT", "COMPRESSION", "COUPON", "DOUBLE_POINTS", ShoppingSearchCriteria.VALUE_FREE_CANCELLATION, "FREE_LX", "HOTRATE", "LEGAL", "LOGIN", "LOYALTY", "NO_CC", "OVERFILTERED", "PARTNER_LINKOFF", "VACATION_RENTALS"));
    }

    public p92(String str, int i14, String str2) {
        this.rawValue = str2;
    }

    /* renamed from: a */
    public static final /* synthetic */ p92[] m155475a() {
        return new p92[]{f197574g, f197575h, f197576i, f197577j, f197578k, f197579l, f197580m, f197581n, f197582o, f197583p, f197584q, f197585r, f197586s, f197587t, f197588u, f197589v, f197590w, f197591x};
    }

    @NotNull
    /* renamed from: i */
    public static EnumEntries<p92> m155477i() {
        return f197593z;
    }

    public static p92 valueOf(String str) {
        return (p92) Enum.valueOf(p92.class, str);
    }

    public static p92[] values() {
        return (p92[]) f197592y.clone();
    }

    @NotNull
    /* renamed from: l, reason: from getter */
    public final String getRawValue() {
        return this.rawValue;
    }
}
