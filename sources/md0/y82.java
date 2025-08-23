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
/* compiled from: MealPlanFilterAmenity.kt */
@Metadata(m122959d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0010\u000e\n\u0002\b\u000e\b\u0086\u0081\u0002\u0018\u0000 \n2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\u000bB\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\b\u0010\tj\u0002\b\fj\u0002\b\rj\u0002\b\bj\u0002\b\u000ej\u0002\b\u000f¨\u0006\u0010"}, m122960d2 = {"Lmd0/y82;", "", "", "rawValue", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "d", "Ljava/lang/String;", "i", "()Ljava/lang/String;", "e", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "g", "h", "j", "k", "bex-api-schema_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes17.dex */
public final class y82 {

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE;

    /* renamed from: f */
    @NotNull
    public static final C46474g0 f206610f;

    /* renamed from: g */
    public static final y82 f206611g = new y82("ALL_INCLUSIVE", 0, "ALL_INCLUSIVE");

    /* renamed from: h */
    public static final y82 f206612h = new y82("FREE_BREAKFAST", 1, "FREE_BREAKFAST");

    /* renamed from: i */
    public static final y82 f206613i = new y82("FULL_BOARD", 2, "FULL_BOARD");

    /* renamed from: j */
    public static final y82 f206614j = new y82("HALF_BOARD", 3, "HALF_BOARD");

    /* renamed from: k */
    public static final y82 f206615k = new y82("UNKNOWN__", 4, "UNKNOWN__");

    /* renamed from: l */
    public static final /* synthetic */ y82[] f206616l;

    /* renamed from: m */
    public static final /* synthetic */ EnumEntries f206617m;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final String rawValue;

    /* compiled from: MealPlanFilterAmenity.kt */
    @Metadata(m122959d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, m122960d2 = {"Lmd0/y82$a;", "", "<init>", "()V", "", "rawValue", "Lmd0/y82;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Ljava/lang/String;)Lmd0/y82;", "bex-api-schema_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: md0.y82$a, reason: from kotlin metadata */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        /* renamed from: a */
        public final y82 m162710a(@NotNull String rawValue) {
            y82 next;
            Intrinsics.checkNotNullParameter(rawValue, "rawValue");
            Iterator<y82> it = y82.m162708b().iterator();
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
            y82 y82Var = next;
            return y82Var == null ? y82.f206615k : y82Var;
        }

        public Companion() {
        }
    }

    static {
        y82[] y82VarArrM162707a = m162707a();
        f206616l = y82VarArrM162707a;
        f206617m = EnumEntriesKt.m123683a(y82VarArrM162707a);
        INSTANCE = new Companion(null);
        f206610f = new C46474g0("MealPlanFilterAmenity", C41063f.m123530q("ALL_INCLUSIVE", "FREE_BREAKFAST", "FULL_BOARD", "HALF_BOARD"));
    }

    public y82(String str, int i14, String str2) {
        this.rawValue = str2;
    }

    /* renamed from: a */
    public static final /* synthetic */ y82[] m162707a() {
        return new y82[]{f206611g, f206612h, f206613i, f206614j, f206615k};
    }

    @NotNull
    /* renamed from: b */
    public static EnumEntries<y82> m162708b() {
        return f206617m;
    }

    public static y82 valueOf(String str) {
        return (y82) Enum.valueOf(y82.class, str);
    }

    public static y82[] values() {
        return (y82[]) f206616l.clone();
    }

    @NotNull
    /* renamed from: i, reason: from getter */
    public final String getRawValue() {
        return this.rawValue;
    }
}
