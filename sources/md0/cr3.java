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
/* compiled from: TripEntity.kt */
@Metadata(m122959d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0010\u000e\n\u0002\b\u000f\b\u0086\u0081\u0002\u0018\u0000 \n2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\u000bB\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\b\u0010\tj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010j\u0002\b\b¨\u0006\u0011"}, m122960d2 = {"Lmd0/cr3;", "", "", "rawValue", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "d", "Ljava/lang/String;", "l", "()Ljava/lang/String;", "e", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "g", "h", "i", "j", "k", "bex-api-schema_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes17.dex */
public final class cr3 {

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE;

    /* renamed from: f */
    @NotNull
    public static final C46474g0 f189355f;

    /* renamed from: g */
    public static final cr3 f189356g = new cr3("ACTIVITY_PRODUCT", 0, "ACTIVITY_PRODUCT");

    /* renamed from: h */
    public static final cr3 f189357h = new cr3("CAR_PRODUCT", 1, "CAR_PRODUCT");

    /* renamed from: i */
    public static final cr3 f189358i = new cr3("FLIGHT_SEARCH", 2, "FLIGHT_SEARCH");

    /* renamed from: j */
    public static final cr3 f189359j = new cr3("LODGING_PRODUCT", 3, "LODGING_PRODUCT");

    /* renamed from: k */
    public static final cr3 f189360k = new cr3("PACKAGE_PRODUCT", 4, "PACKAGE_PRODUCT");

    /* renamed from: l */
    public static final cr3 f189361l = new cr3("UNKNOWN__", 5, "UNKNOWN__");

    /* renamed from: m */
    public static final /* synthetic */ cr3[] f189362m;

    /* renamed from: n */
    public static final /* synthetic */ EnumEntries f189363n;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final String rawValue;

    /* compiled from: TripEntity.kt */
    @Metadata(m122959d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bR\u0017\u0010\n\u001a\u00020\t8\u0006¢\u0006\f\n\u0004\b\n\u0010\u000b\u001a\u0004\b\f\u0010\r¨\u0006\u000e"}, m122960d2 = {"Lmd0/cr3$a;", "", "<init>", "()V", "", "rawValue", "Lmd0/cr3;", "b", "(Ljava/lang/String;)Lmd0/cr3;", "Lma/g0;", "type", "Lma/g0;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Lma/g0;", "bex-api-schema_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: md0.cr3$a, reason: from kotlin metadata */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        /* renamed from: a */
        public final C46474g0 m148476a() {
            return cr3.f189355f;
        }

        @NotNull
        /* renamed from: b */
        public final cr3 m148477b(@NotNull String rawValue) {
            cr3 next;
            Intrinsics.checkNotNullParameter(rawValue, "rawValue");
            Iterator<cr3> it = cr3.m148474i().iterator();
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
            cr3 cr3Var = next;
            return cr3Var == null ? cr3.f189361l : cr3Var;
        }

        public Companion() {
        }
    }

    static {
        cr3[] cr3VarArrM148472a = m148472a();
        f189362m = cr3VarArrM148472a;
        f189363n = EnumEntriesKt.m123683a(cr3VarArrM148472a);
        INSTANCE = new Companion(null);
        f189355f = new C46474g0("TripEntity", C41063f.m123530q("ACTIVITY_PRODUCT", "CAR_PRODUCT", "FLIGHT_SEARCH", "LODGING_PRODUCT", "PACKAGE_PRODUCT"));
    }

    public cr3(String str, int i14, String str2) {
        this.rawValue = str2;
    }

    /* renamed from: a */
    public static final /* synthetic */ cr3[] m148472a() {
        return new cr3[]{f189356g, f189357h, f189358i, f189359j, f189360k, f189361l};
    }

    @NotNull
    /* renamed from: i */
    public static EnumEntries<cr3> m148474i() {
        return f189363n;
    }

    public static cr3 valueOf(String str) {
        return (cr3) Enum.valueOf(cr3.class, str);
    }

    public static cr3[] values() {
        return (cr3[]) f189362m.clone();
    }

    @NotNull
    /* renamed from: l, reason: from getter */
    public final String getRawValue() {
        return this.rawValue;
    }
}
