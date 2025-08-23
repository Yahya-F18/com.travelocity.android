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
/* compiled from: InsurtechShoppingViewType.kt */
@Metadata(m122959d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0010\u000e\n\u0002\b\u000f\b\u0086\u0081\u0002\u0018\u0000 \n2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\u000bB\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\b\u0010\tj\u0002\b\fj\u0002\b\rj\u0002\b\bj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010¨\u0006\u0011"}, m122960d2 = {"Lmd0/vv1;", "", "", "rawValue", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "d", "Ljava/lang/String;", "i", "()Ljava/lang/String;", "e", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "g", "h", "j", "k", "l", "bex-api-schema_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes17.dex */
public final class vv1 {

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE;

    /* renamed from: f */
    @NotNull
    public static final C46474g0 f205069f;

    /* renamed from: g */
    public static final vv1 f205070g = new vv1("CHECKOUT_SHOPPING", 0, "CHECKOUT_SHOPPING");

    /* renamed from: h */
    public static final vv1 f205071h = new vv1("DETAILS_SHOPPING", 1, "DETAILS_SHOPPING");

    /* renamed from: i */
    public static final vv1 f205072i = new vv1("EXPWEB_CHECKOUT_SHOPPING", 2, "EXPWEB_CHECKOUT_SHOPPING");

    /* renamed from: j */
    public static final vv1 f205073j = new vv1("POST_PURCHASE", 3, "POST_PURCHASE");

    /* renamed from: k */
    public static final vv1 f205074k = new vv1("SUMMARY", 4, "SUMMARY");

    /* renamed from: l */
    public static final vv1 f205075l = new vv1("UNKNOWN__", 5, "UNKNOWN__");

    /* renamed from: m */
    public static final /* synthetic */ vv1[] f205076m;

    /* renamed from: n */
    public static final /* synthetic */ EnumEntries f205077n;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final String rawValue;

    /* compiled from: InsurtechShoppingViewType.kt */
    @Metadata(m122959d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, m122960d2 = {"Lmd0/vv1$a;", "", "<init>", "()V", "", "rawValue", "Lmd0/vv1;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Ljava/lang/String;)Lmd0/vv1;", "bex-api-schema_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: md0.vv1$a, reason: from kotlin metadata */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        /* renamed from: a */
        public final vv1 m161412a(@NotNull String rawValue) {
            vv1 next;
            Intrinsics.checkNotNullParameter(rawValue, "rawValue");
            Iterator<vv1> it = vv1.m161410b().iterator();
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
            vv1 vv1Var = next;
            return vv1Var == null ? vv1.f205075l : vv1Var;
        }

        public Companion() {
        }
    }

    static {
        vv1[] vv1VarArrM161409a = m161409a();
        f205076m = vv1VarArrM161409a;
        f205077n = EnumEntriesKt.m123683a(vv1VarArrM161409a);
        INSTANCE = new Companion(null);
        f205069f = new C46474g0("InsurtechShoppingViewType", C41063f.m123530q("CHECKOUT_SHOPPING", "DETAILS_SHOPPING", "EXPWEB_CHECKOUT_SHOPPING", "POST_PURCHASE", "SUMMARY"));
    }

    public vv1(String str, int i14, String str2) {
        this.rawValue = str2;
    }

    /* renamed from: a */
    public static final /* synthetic */ vv1[] m161409a() {
        return new vv1[]{f205070g, f205071h, f205072i, f205073j, f205074k, f205075l};
    }

    @NotNull
    /* renamed from: b */
    public static EnumEntries<vv1> m161410b() {
        return f205077n;
    }

    public static vv1 valueOf(String str) {
        return (vv1) Enum.valueOf(vv1.class, str);
    }

    public static vv1[] values() {
        return (vv1[]) f205076m.clone();
    }

    @NotNull
    /* renamed from: i, reason: from getter */
    public final String getRawValue() {
        return this.rawValue;
    }
}
