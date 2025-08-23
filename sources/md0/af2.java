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
/* compiled from: NotificationLocationOnPage.kt */
@Metadata(m122959d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0010\u000e\n\u0002\b\u0016\b\u0086\u0081\u0002\u0018\u0000 \n2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\u000bB\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\b\u0010\tj\u0002\b\fj\u0002\b\rj\u0002\b\bj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010j\u0002\b\u0011j\u0002\b\u0012j\u0002\b\u0013j\u0002\b\u0014j\u0002\b\u0015j\u0002\b\u0016j\u0002\b\u0017¨\u0006\u0018"}, m122960d2 = {"Lmd0/af2;", "", "", "rawValue", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "d", "Ljava/lang/String;", "i", "()Ljava/lang/String;", "e", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "g", "h", "j", "k", "l", "m", "n", "o", "p", "q", "r", "s", "bex-api-schema_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes17.dex */
public final class af2 {

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE;

    /* renamed from: f */
    @NotNull
    public static final C46474g0 f187793f;

    /* renamed from: g */
    public static final af2 f187794g = new af2("AFTER_HEADER", 0, "AFTER_HEADER");

    /* renamed from: h */
    public static final af2 f187795h = new af2("AFTER_WIZARD", 1, "AFTER_WIZARD");

    /* renamed from: i */
    public static final af2 f187796i = new af2("ERROR", 2, "ERROR");

    /* renamed from: j */
    public static final af2 f187797j = new af2("FOOTER", 3, "FOOTER");

    /* renamed from: k */
    public static final af2 f187798k = new af2("FULL_PAGE", 4, "FULL_PAGE");

    /* renamed from: l */
    public static final af2 f187799l = new af2("IN_MODAL", 5, "IN_MODAL");

    /* renamed from: m */
    public static final af2 f187800m = new af2("IN_MODULE", 6, "IN_MODULE");

    /* renamed from: n */
    public static final af2 f187801n = new af2("IN_PAGE", 7, "IN_PAGE");

    /* renamed from: o */
    public static final af2 f187802o = new af2("IN_PAGE_AD", 8, "IN_PAGE_AD");

    /* renamed from: p */
    public static final af2 f187803p = new af2("LEGAL", 9, "LEGAL");

    /* renamed from: q */
    public static final af2 f187804q = new af2("POPUP", 10, "POPUP");

    /* renamed from: r */
    public static final af2 f187805r = new af2("PRE_HEADER", 11, "PRE_HEADER");

    /* renamed from: s */
    public static final af2 f187806s = new af2("UNKNOWN__", 12, "UNKNOWN__");

    /* renamed from: t */
    public static final /* synthetic */ af2[] f187807t;

    /* renamed from: u */
    public static final /* synthetic */ EnumEntries f187808u;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final String rawValue;

    /* compiled from: NotificationLocationOnPage.kt */
    @Metadata(m122959d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, m122960d2 = {"Lmd0/af2$a;", "", "<init>", "()V", "", "rawValue", "Lmd0/af2;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Ljava/lang/String;)Lmd0/af2;", "bex-api-schema_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: md0.af2$a, reason: from kotlin metadata */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        /* renamed from: a */
        public final af2 m147227a(@NotNull String rawValue) {
            af2 next;
            Intrinsics.checkNotNullParameter(rawValue, "rawValue");
            Iterator<af2> it = af2.m147225b().iterator();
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
            af2 af2Var = next;
            return af2Var == null ? af2.f187806s : af2Var;
        }

        public Companion() {
        }
    }

    static {
        af2[] af2VarArrM147224a = m147224a();
        f187807t = af2VarArrM147224a;
        f187808u = EnumEntriesKt.m123683a(af2VarArrM147224a);
        INSTANCE = new Companion(null);
        f187793f = new C46474g0("NotificationLocationOnPage", C41063f.m123530q("AFTER_HEADER", "AFTER_WIZARD", "ERROR", "FOOTER", "FULL_PAGE", "IN_MODAL", "IN_MODULE", "IN_PAGE", "IN_PAGE_AD", "LEGAL", "POPUP", "PRE_HEADER"));
    }

    public af2(String str, int i14, String str2) {
        this.rawValue = str2;
    }

    /* renamed from: a */
    public static final /* synthetic */ af2[] m147224a() {
        return new af2[]{f187794g, f187795h, f187796i, f187797j, f187798k, f187799l, f187800m, f187801n, f187802o, f187803p, f187804q, f187805r, f187806s};
    }

    @NotNull
    /* renamed from: b */
    public static EnumEntries<af2> m147225b() {
        return f187808u;
    }

    public static af2 valueOf(String str) {
        return (af2) Enum.valueOf(af2.class, str);
    }

    public static af2[] values() {
        return (af2[]) f187807t.clone();
    }

    @NotNull
    /* renamed from: i, reason: from getter */
    public final String getRawValue() {
        return this.rawValue;
    }
}
