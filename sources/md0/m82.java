package md0;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import io.ably.lib.transport.Defaults;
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
/* compiled from: MMLocation.kt */
@Metadata(m122959d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0010\u000e\n\u0002\b$\b\u0086\u0081\u0002\u0018\u0000 \n2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\u000bB\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\b\u0010\tj\u0002\b\fj\u0002\b\rj\u0002\b\bj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010j\u0002\b\u0011j\u0002\b\u0012j\u0002\b\u0013j\u0002\b\u0014j\u0002\b\u0015j\u0002\b\u0016j\u0002\b\u0017j\u0002\b\u0018j\u0002\b\u0019j\u0002\b\u001aj\u0002\b\u001bj\u0002\b\u001cj\u0002\b\u001dj\u0002\b\u001ej\u0002\b\u001fj\u0002\b j\u0002\b!j\u0002\b\"j\u0002\b#j\u0002\b$j\u0002\b%¨\u0006&"}, m122960d2 = {"Lmd0/m82;", "", "", "rawValue", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "d", "Ljava/lang/String;", "i", "()Ljava/lang/String;", "e", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "g", "h", "j", "k", "l", "m", "n", "o", "p", "q", "r", "s", "t", "u", Defaults.ABLY_VERSION_PARAM, "w", "x", "y", "z", "A", "B", "C", "D", "E", "F", "G", "bex-api-schema_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes17.dex */
public final class m82 {

    /* renamed from: H */
    public static final /* synthetic */ m82[] f195582H;

    /* renamed from: I */
    public static final /* synthetic */ EnumEntries f195583I;

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE;

    /* renamed from: f */
    @NotNull
    public static final C46474g0 f195585f;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final String rawValue;

    /* renamed from: g */
    public static final m82 f195586g = new m82("CHECKOUT_ABOVE_CPM", 0, "CHECKOUT_ABOVE_CPM");

    /* renamed from: h */
    public static final m82 f195587h = new m82("CHECKOUT_AFTER_HEADER", 1, "CHECKOUT_AFTER_HEADER");

    /* renamed from: i */
    public static final m82 f195588i = new m82("CHECKOUT_AFTER_HEADER_NATIVE", 2, "CHECKOUT_AFTER_HEADER_NATIVE");

    /* renamed from: j */
    public static final m82 f195589j = new m82("CHECKOUT_AFTER_IMPORTANT_INFORMATION", 3, "CHECKOUT_AFTER_IMPORTANT_INFORMATION");

    /* renamed from: k */
    public static final m82 f195590k = new m82("CHECKOUT_AFTER_PRICE_TOTAL", 4, "CHECKOUT_AFTER_PRICE_TOTAL");

    /* renamed from: l */
    public static final m82 f195591l = new m82("CHECKOUT_BEFORE_LEGAL", 5, "CHECKOUT_BEFORE_LEGAL");

    /* renamed from: m */
    public static final m82 f195592m = new m82("CHECKOUT_BEFORE_SMARTFORM", 6, "CHECKOUT_BEFORE_SMARTFORM");

    /* renamed from: n */
    public static final m82 f195593n = new m82("CHECKOUT_ON_TOP_OF_CPM", 7, "CHECKOUT_ON_TOP_OF_CPM");

    /* renamed from: o */
    @Deprecated
    public static final m82 f195594o = new m82("CHECKOUT_REDIRECT", 8, "CHECKOUT_REDIRECT");

    /* renamed from: p */
    public static final m82 f195595p = new m82("CHECKOUT_RIGHT_SIDE_PAGE", 9, "CHECKOUT_RIGHT_SIDE_PAGE");

    /* renamed from: q */
    public static final m82 f195596q = new m82("CHECKOUT_RIGHT_SIDE_PAGE_AFTER_PRICE_DETAILS", 10, "CHECKOUT_RIGHT_SIDE_PAGE_AFTER_PRICE_DETAILS");

    /* renamed from: r */
    public static final m82 f195597r = new m82("CHECKOUT_TOP_OF_PAGE", 11, "CHECKOUT_TOP_OF_PAGE");

    /* renamed from: s */
    public static final m82 f195598s = new m82("CHECKOUT_TOP_OF_PAGE_AFTER_SECURE_HEADLINE", 12, "CHECKOUT_TOP_OF_PAGE_AFTER_SECURE_HEADLINE");

    /* renamed from: t */
    public static final m82 f195599t = new m82("CHECKOUT_TOP_OF_PAGE_NATIVE", 13, "CHECKOUT_TOP_OF_PAGE_NATIVE");

    /* renamed from: u */
    public static final m82 f195600u = new m82("CONFIRMATION_SUMMARY_IN_MODULE", 14, "CONFIRMATION_SUMMARY_IN_MODULE");

    /* renamed from: v */
    public static final m82 f195601v = new m82("COUPON_IN_MODULE", 15, "COUPON_IN_MODULE");

    /* renamed from: w */
    public static final m82 f195602w = new m82("CPM_IN_MODULE", 16, "CPM_IN_MODULE");

    /* renamed from: x */
    public static final m82 f195603x = new m82("CPM_NOTIFICATION_IN_MODULE", 17, "CPM_NOTIFICATION_IN_MODULE");

    /* renamed from: y */
    public static final m82 f195604y = new m82("ERROR_PAGE_AFTER_HEADER", 18, "ERROR_PAGE_AFTER_HEADER");

    /* renamed from: z */
    public static final m82 f195605z = new m82("GIFTCARD_IN_MODULE", 19, "GIFTCARD_IN_MODULE");

    /* renamed from: A */
    @Deprecated
    public static final m82 f195575A = new m82("PAYMENT_IN_MODULE", 20, "PAYMENT_IN_MODULE");

    /* renamed from: B */
    public static final m82 f195576B = new m82("PRICE_DETAILS_IN_MODULE_NATIVE", 21, "PRICE_DETAILS_IN_MODULE_NATIVE");

    /* renamed from: C */
    public static final m82 f195577C = new m82("CHECKOUT_REDIRECT_BANNER_NATIVE", 22, "CHECKOUT_REDIRECT_BANNER_NATIVE");

    /* renamed from: D */
    public static final m82 f195578D = new m82("CHECKOUT_RIGHT_SIDE_PAGE_NATIVE", 23, "CHECKOUT_RIGHT_SIDE_PAGE_NATIVE");

    /* renamed from: E */
    public static final m82 f195579E = new m82("CPM_NOTIFICATION_IN_MODULE_NATIVE", 24, "CPM_NOTIFICATION_IN_MODULE_NATIVE");

    /* renamed from: F */
    public static final m82 f195580F = new m82("ERROR_PAGE_AFTER_HEADER_NATIVE", 25, "ERROR_PAGE_AFTER_HEADER_NATIVE");

    /* renamed from: G */
    public static final m82 f195581G = new m82("UNKNOWN__", 26, "UNKNOWN__");

    /* compiled from: MMLocation.kt */
    @Metadata(m122959d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, m122960d2 = {"Lmd0/m82$a;", "", "<init>", "()V", "", "rawValue", "Lmd0/m82;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Ljava/lang/String;)Lmd0/m82;", "bex-api-schema_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: md0.m82$a, reason: from kotlin metadata */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        /* renamed from: a */
        public final m82 m153734a(@NotNull String rawValue) {
            m82 next;
            Intrinsics.checkNotNullParameter(rawValue, "rawValue");
            Iterator<m82> it = m82.m153732b().iterator();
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
            m82 m82Var = next;
            return m82Var == null ? m82.f195581G : m82Var;
        }

        public Companion() {
        }
    }

    static {
        m82[] m82VarArrM153731a = m153731a();
        f195582H = m82VarArrM153731a;
        f195583I = EnumEntriesKt.m123683a(m82VarArrM153731a);
        INSTANCE = new Companion(null);
        f195585f = new C46474g0("MMLocation", C41063f.m123530q("CHECKOUT_ABOVE_CPM", "CHECKOUT_AFTER_HEADER", "CHECKOUT_AFTER_HEADER_NATIVE", "CHECKOUT_AFTER_IMPORTANT_INFORMATION", "CHECKOUT_AFTER_PRICE_TOTAL", "CHECKOUT_BEFORE_LEGAL", "CHECKOUT_BEFORE_SMARTFORM", "CHECKOUT_ON_TOP_OF_CPM", "CHECKOUT_REDIRECT", "CHECKOUT_RIGHT_SIDE_PAGE", "CHECKOUT_RIGHT_SIDE_PAGE_AFTER_PRICE_DETAILS", "CHECKOUT_TOP_OF_PAGE", "CHECKOUT_TOP_OF_PAGE_AFTER_SECURE_HEADLINE", "CHECKOUT_TOP_OF_PAGE_NATIVE", "CONFIRMATION_SUMMARY_IN_MODULE", "COUPON_IN_MODULE", "CPM_IN_MODULE", "CPM_NOTIFICATION_IN_MODULE", "ERROR_PAGE_AFTER_HEADER", "GIFTCARD_IN_MODULE", "PAYMENT_IN_MODULE", "PRICE_DETAILS_IN_MODULE_NATIVE", "CHECKOUT_REDIRECT_BANNER_NATIVE", "CHECKOUT_RIGHT_SIDE_PAGE_NATIVE", "CPM_NOTIFICATION_IN_MODULE_NATIVE", "ERROR_PAGE_AFTER_HEADER_NATIVE"));
    }

    public m82(String str, int i14, String str2) {
        this.rawValue = str2;
    }

    /* renamed from: a */
    public static final /* synthetic */ m82[] m153731a() {
        return new m82[]{f195586g, f195587h, f195588i, f195589j, f195590k, f195591l, f195592m, f195593n, f195594o, f195595p, f195596q, f195597r, f195598s, f195599t, f195600u, f195601v, f195602w, f195603x, f195604y, f195605z, f195575A, f195576B, f195577C, f195578D, f195579E, f195580F, f195581G};
    }

    @NotNull
    /* renamed from: b */
    public static EnumEntries<m82> m153732b() {
        return f195583I;
    }

    public static m82 valueOf(String str) {
        return (m82) Enum.valueOf(m82.class, str);
    }

    public static m82[] values() {
        return (m82[]) f195582H.clone();
    }

    @NotNull
    /* renamed from: i, reason: from getter */
    public final String getRawValue() {
        return this.rawValue;
    }
}
