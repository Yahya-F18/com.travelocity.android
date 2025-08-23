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
/* compiled from: PropertyReviewCategory.kt */
@Metadata(m122959d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0010\u000e\n\u0002\b\u0016\b\u0086\u0081\u0002\u0018\u0000 \n2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\u000bB\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\b\u0010\tj\u0002\b\fj\u0002\b\rj\u0002\b\bj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010j\u0002\b\u0011j\u0002\b\u0012j\u0002\b\u0013j\u0002\b\u0014j\u0002\b\u0015j\u0002\b\u0016j\u0002\b\u0017¨\u0006\u0018"}, m122960d2 = {"Lmd0/f23;", "", "", "rawValue", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "d", "Ljava/lang/String;", "i", "()Ljava/lang/String;", "e", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "g", "h", "j", "k", "l", "m", "n", "o", "p", "q", "r", "s", "bex-api-schema_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes17.dex */
public final class f23 {

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE;

    /* renamed from: f */
    @NotNull
    public static final C46474g0 f190792f;

    /* renamed from: g */
    public static final f23 f190793g = new f23("BUSINESS_TRAVELERS", 0, "BUSINESS_TRAVELERS");

    /* renamed from: h */
    public static final f23 f190794h = new f23("COUPLES", 1, "COUPLES");

    /* renamed from: i */
    public static final f23 f190795i = new f23("EVERYONE", 2, "EVERYONE");

    /* renamed from: j */
    public static final f23 f190796j = new f23("FAMILIES", 3, "FAMILIES");

    /* renamed from: k */
    public static final f23 f190797k = new f23("GETAWAY_WITH_FRIENDS", 4, "GETAWAY_WITH_FRIENDS");

    /* renamed from: l */
    public static final f23 f190798l = new f23("GOLF", 5, "GOLF");

    /* renamed from: m */
    public static final f23 f190799m = new f23("OTHER", 6, "OTHER");

    /* renamed from: n */
    public static final f23 f190800n = new f23("OVERNIGHT_STAY", 7, "OVERNIGHT_STAY");

    /* renamed from: o */
    public static final f23 f190801o = new f23("PERSONAL_EVENT", 8, "PERSONAL_EVENT");

    /* renamed from: p */
    public static final f23 f190802p = new f23("SHOPPING", 9, "SHOPPING");

    /* renamed from: q */
    public static final f23 f190803q = new f23("SPA", 10, "SPA");

    /* renamed from: r */
    public static final f23 f190804r = new f23("STUDENTS", 11, "STUDENTS");

    /* renamed from: s */
    public static final f23 f190805s = new f23("UNKNOWN__", 12, "UNKNOWN__");

    /* renamed from: t */
    public static final /* synthetic */ f23[] f190806t;

    /* renamed from: u */
    public static final /* synthetic */ EnumEntries f190807u;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final String rawValue;

    /* compiled from: PropertyReviewCategory.kt */
    @Metadata(m122959d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, m122960d2 = {"Lmd0/f23$a;", "", "<init>", "()V", "", "rawValue", "Lmd0/f23;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Ljava/lang/String;)Lmd0/f23;", "bex-api-schema_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: md0.f23$a, reason: from kotlin metadata */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        /* renamed from: a */
        public final f23 m149739a(@NotNull String rawValue) {
            f23 next;
            Intrinsics.checkNotNullParameter(rawValue, "rawValue");
            Iterator<f23> it = f23.m149737b().iterator();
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
            f23 f23Var = next;
            return f23Var == null ? f23.f190805s : f23Var;
        }

        public Companion() {
        }
    }

    static {
        f23[] f23VarArrM149736a = m149736a();
        f190806t = f23VarArrM149736a;
        f190807u = EnumEntriesKt.m123683a(f23VarArrM149736a);
        INSTANCE = new Companion(null);
        f190792f = new C46474g0("PropertyReviewCategory", C41063f.m123530q("BUSINESS_TRAVELERS", "COUPLES", "EVERYONE", "FAMILIES", "GETAWAY_WITH_FRIENDS", "GOLF", "OTHER", "OVERNIGHT_STAY", "PERSONAL_EVENT", "SHOPPING", "SPA", "STUDENTS"));
    }

    public f23(String str, int i14, String str2) {
        this.rawValue = str2;
    }

    /* renamed from: a */
    public static final /* synthetic */ f23[] m149736a() {
        return new f23[]{f190793g, f190794h, f190795i, f190796j, f190797k, f190798l, f190799m, f190800n, f190801o, f190802p, f190803q, f190804r, f190805s};
    }

    @NotNull
    /* renamed from: b */
    public static EnumEntries<f23> m149737b() {
        return f190807u;
    }

    public static f23 valueOf(String str) {
        return (f23) Enum.valueOf(f23.class, str);
    }

    public static f23[] values() {
        return (f23[]) f190806t.clone();
    }

    @NotNull
    /* renamed from: i, reason: from getter */
    public final String getRawValue() {
        return this.rawValue;
    }
}
