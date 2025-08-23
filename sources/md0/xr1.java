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
/* compiled from: InsurtechClientId.kt */
@Metadata(m122959d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0010\u000e\n\u0002\b\r\b\u0086\u0081\u0002\u0018\u0000 \n2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\u000bB\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\b\u0010\tj\u0002\b\fj\u0002\b\rj\u0002\b\bj\u0002\b\u000e¨\u0006\u000f"}, m122960d2 = {"Lmd0/xr1;", "", "", "rawValue", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "d", "Ljava/lang/String;", "i", "()Ljava/lang/String;", "e", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "g", "h", "j", "bex-api-schema_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes17.dex */
public final class xr1 {

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE;

    /* renamed from: f */
    @NotNull
    public static final C46474g0 f206283f;

    /* renamed from: g */
    public static final xr1 f206284g = new xr1("CAR_INFO_SITE", 0, "CAR_INFO_SITE");

    /* renamed from: h */
    public static final xr1 f206285h = new xr1("EG_CHECKOUT", 1, "EG_CHECKOUT");

    /* renamed from: i */
    public static final xr1 f206286i = new xr1("FCR_CHECKOUT", 2, "FCR_CHECKOUT");

    /* renamed from: j */
    public static final xr1 f206287j = new xr1("UNKNOWN__", 3, "UNKNOWN__");

    /* renamed from: k */
    public static final /* synthetic */ xr1[] f206288k;

    /* renamed from: l */
    public static final /* synthetic */ EnumEntries f206289l;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final String rawValue;

    /* compiled from: InsurtechClientId.kt */
    @Metadata(m122959d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, m122960d2 = {"Lmd0/xr1$a;", "", "<init>", "()V", "", "rawValue", "Lmd0/xr1;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Ljava/lang/String;)Lmd0/xr1;", "bex-api-schema_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: md0.xr1$a, reason: from kotlin metadata */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        /* renamed from: a */
        public final xr1 m162449a(@NotNull String rawValue) {
            xr1 next;
            Intrinsics.checkNotNullParameter(rawValue, "rawValue");
            Iterator<xr1> it = xr1.m162447b().iterator();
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
            xr1 xr1Var = next;
            return xr1Var == null ? xr1.f206287j : xr1Var;
        }

        public Companion() {
        }
    }

    static {
        xr1[] xr1VarArrM162446a = m162446a();
        f206288k = xr1VarArrM162446a;
        f206289l = EnumEntriesKt.m123683a(xr1VarArrM162446a);
        INSTANCE = new Companion(null);
        f206283f = new C46474g0("InsurtechClientId", C41063f.m123530q("CAR_INFO_SITE", "EG_CHECKOUT", "FCR_CHECKOUT"));
    }

    public xr1(String str, int i14, String str2) {
        this.rawValue = str2;
    }

    /* renamed from: a */
    public static final /* synthetic */ xr1[] m162446a() {
        return new xr1[]{f206284g, f206285h, f206286i, f206287j};
    }

    @NotNull
    /* renamed from: b */
    public static EnumEntries<xr1> m162447b() {
        return f206289l;
    }

    public static xr1 valueOf(String str) {
        return (xr1) Enum.valueOf(xr1.class, str);
    }

    public static xr1[] values() {
        return (xr1[]) f206288k.clone();
    }

    @NotNull
    /* renamed from: i, reason: from getter */
    public final String getRawValue() {
        return this.rawValue;
    }
}
