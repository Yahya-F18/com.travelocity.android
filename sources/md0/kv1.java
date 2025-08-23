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
/* compiled from: InsurtechShoppingIdentifierType.kt */
@Metadata(m122959d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0010\u000e\n\u0002\b\u000f\b\u0086\u0081\u0002\u0018\u0000 \n2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\u000bB\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\b\u0010\tj\u0002\b\fj\u0002\b\rj\u0002\b\bj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010¨\u0006\u0011"}, m122960d2 = {"Lmd0/kv1;", "", "", "rawValue", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "d", "Ljava/lang/String;", "i", "()Ljava/lang/String;", "e", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "g", "h", "j", "k", "l", "bex-api-schema_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes17.dex */
public final class kv1 {

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE;

    /* renamed from: f */
    @NotNull
    public static final C46474g0 f194628f;

    /* renamed from: g */
    public static final kv1 f194629g = new kv1("CHECKOUT_SESSION_ID", 0, "CHECKOUT_SESSION_ID");

    /* renamed from: h */
    public static final kv1 f194630h = new kv1("JCID", 1, "JCID");

    /* renamed from: i */
    public static final kv1 f194631i = new kv1("OFFER_TOKEN", 2, "OFFER_TOKEN");

    /* renamed from: j */
    public static final kv1 f194632j = new kv1("RESPONSE_ID", 3, "RESPONSE_ID");

    /* renamed from: k */
    public static final kv1 f194633k = new kv1("TRIP_ID", 4, "TRIP_ID");

    /* renamed from: l */
    public static final kv1 f194634l = new kv1("UNKNOWN__", 5, "UNKNOWN__");

    /* renamed from: m */
    public static final /* synthetic */ kv1[] f194635m;

    /* renamed from: n */
    public static final /* synthetic */ EnumEntries f194636n;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final String rawValue;

    /* compiled from: InsurtechShoppingIdentifierType.kt */
    @Metadata(m122959d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, m122960d2 = {"Lmd0/kv1$a;", "", "<init>", "()V", "", "rawValue", "Lmd0/kv1;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Ljava/lang/String;)Lmd0/kv1;", "bex-api-schema_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: md0.kv1$a, reason: from kotlin metadata */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        /* renamed from: a */
        public final kv1 m152934a(@NotNull String rawValue) {
            kv1 next;
            Intrinsics.checkNotNullParameter(rawValue, "rawValue");
            Iterator<kv1> it = kv1.m152932b().iterator();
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
            kv1 kv1Var = next;
            return kv1Var == null ? kv1.f194634l : kv1Var;
        }

        public Companion() {
        }
    }

    static {
        kv1[] kv1VarArrM152931a = m152931a();
        f194635m = kv1VarArrM152931a;
        f194636n = EnumEntriesKt.m123683a(kv1VarArrM152931a);
        INSTANCE = new Companion(null);
        f194628f = new C46474g0("InsurtechShoppingIdentifierType", C41063f.m123530q("CHECKOUT_SESSION_ID", "JCID", "OFFER_TOKEN", "RESPONSE_ID", "TRIP_ID"));
    }

    public kv1(String str, int i14, String str2) {
        this.rawValue = str2;
    }

    /* renamed from: a */
    public static final /* synthetic */ kv1[] m152931a() {
        return new kv1[]{f194629g, f194630h, f194631i, f194632j, f194633k, f194634l};
    }

    @NotNull
    /* renamed from: b */
    public static EnumEntries<kv1> m152932b() {
        return f194636n;
    }

    public static kv1 valueOf(String str) {
        return (kv1) Enum.valueOf(kv1.class, str);
    }

    public static kv1[] values() {
        return (kv1[]) f194635m.clone();
    }

    @NotNull
    /* renamed from: i, reason: from getter */
    public final String getRawValue() {
        return this.rawValue;
    }
}
