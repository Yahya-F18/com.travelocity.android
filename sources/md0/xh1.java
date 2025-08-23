package md0;

import com.expedia.bookings.data.Codes;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.util.Iterator;
import kotlin.Deprecated;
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
/* compiled from: IdentifierType.kt */
@Metadata(m122959d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0010\u000e\n\u0002\b\u0014\b\u0086\u0081\u0002\u0018\u0000 \n2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\u000bB\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\b\u0010\tj\u0002\b\fj\u0002\b\rj\u0002\b\bj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010j\u0002\b\u0011j\u0002\b\u0012j\u0002\b\u0013j\u0002\b\u0014j\u0002\b\u0015¨\u0006\u0016"}, m122960d2 = {"Lmd0/xh1;", "", "", "rawValue", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "d", "Ljava/lang/String;", "i", "()Ljava/lang/String;", "e", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "g", "h", "j", "k", "l", "m", "n", "o", "p", "q", "bex-api-schema_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes17.dex */
public final class xh1 {

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE;

    /* renamed from: f */
    @NotNull
    public static final C46474g0 f206124f;

    /* renamed from: g */
    public static final xh1 f206125g = new xh1(Codes.ACTIVITY_ID, 0, Codes.ACTIVITY_ID);

    /* renamed from: h */
    public static final xh1 f206126h = new xh1("CAR_OFFER_TOKEN", 1, "CAR_OFFER_TOKEN");

    /* renamed from: i */
    @Deprecated
    public static final xh1 f206127i = new xh1("CART_ID", 2, "CART_ID");

    /* renamed from: j */
    public static final xh1 f206128j = new xh1("CHECKOUT_SESSION_ID", 3, "CHECKOUT_SESSION_ID");

    /* renamed from: k */
    @Deprecated
    public static final xh1 f206129k = new xh1("ENTITY_ID", 4, "ENTITY_ID");

    /* renamed from: l */
    public static final xh1 f206130l = new xh1("LEGACY_ORDER_ID", 5, "LEGACY_ORDER_ID");

    /* renamed from: m */
    @Deprecated
    public static final xh1 f206131m = new xh1("OFFER_ID", 6, "OFFER_ID");

    /* renamed from: n */
    public static final xh1 f206132n = new xh1("ORDER_ID", 7, "ORDER_ID");

    /* renamed from: o */
    public static final xh1 f206133o = new xh1("PROPERTY_ID", 8, "PROPERTY_ID");

    /* renamed from: p */
    public static final xh1 f206134p = new xh1("SAILING_TOKEN", 9, "SAILING_TOKEN");

    /* renamed from: q */
    public static final xh1 f206135q = new xh1("UNKNOWN__", 10, "UNKNOWN__");

    /* renamed from: r */
    public static final /* synthetic */ xh1[] f206136r;

    /* renamed from: s */
    public static final /* synthetic */ EnumEntries f206137s;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final String rawValue;

    /* compiled from: IdentifierType.kt */
    @Metadata(m122959d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, m122960d2 = {"Lmd0/xh1$a;", "", "<init>", "()V", "", "rawValue", "Lmd0/xh1;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Ljava/lang/String;)Lmd0/xh1;", "bex-api-schema_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: md0.xh1$a, reason: from kotlin metadata */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        /* renamed from: a */
        public final xh1 m162308a(@NotNull String rawValue) {
            xh1 next;
            Intrinsics.checkNotNullParameter(rawValue, "rawValue");
            Iterator<xh1> it = xh1.m162306b().iterator();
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
            xh1 xh1Var = next;
            return xh1Var == null ? xh1.f206135q : xh1Var;
        }

        public Companion() {
        }
    }

    static {
        xh1[] xh1VarArrM162305a = m162305a();
        f206136r = xh1VarArrM162305a;
        f206137s = EnumEntriesKt.m123683a(xh1VarArrM162305a);
        INSTANCE = new Companion(null);
        f206124f = new C46474g0("IdentifierType", C41063f.m123530q(Codes.ACTIVITY_ID, "CAR_OFFER_TOKEN", "CART_ID", "CHECKOUT_SESSION_ID", "ENTITY_ID", "LEGACY_ORDER_ID", "OFFER_ID", "ORDER_ID", "PROPERTY_ID", "SAILING_TOKEN"));
    }

    public xh1(String str, int i14, String str2) {
        this.rawValue = str2;
    }

    /* renamed from: a */
    public static final /* synthetic */ xh1[] m162305a() {
        return new xh1[]{f206125g, f206126h, f206127i, f206128j, f206129k, f206130l, f206131m, f206132n, f206133o, f206134p, f206135q};
    }

    @NotNull
    /* renamed from: b */
    public static EnumEntries<xh1> m162306b() {
        return f206137s;
    }

    public static xh1 valueOf(String str) {
        return (xh1) Enum.valueOf(xh1.class, str);
    }

    public static xh1[] values() {
        return (xh1[]) f206136r.clone();
    }

    @NotNull
    /* renamed from: i, reason: from getter */
    public final String getRawValue() {
        return this.rawValue;
    }
}
