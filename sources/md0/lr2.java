package md0;

import com.expedia.bookings.utils.Constants;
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
/* compiled from: Points.kt */
@Metadata(m122959d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0010\u000e\n\u0002\b\f\b\u0086\u0081\u0002\u0018\u0000 \n2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\u000bB\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\b\u0010\tj\u0002\b\fj\u0002\b\rj\u0002\b\b¨\u0006\u000e"}, m122960d2 = {"Lmd0/lr2;", "", "", "rawValue", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "d", "Ljava/lang/String;", "i", "()Ljava/lang/String;", "e", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "g", "h", "bex-api-schema_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes17.dex */
public final class lr2 {

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE;

    /* renamed from: f */
    @NotNull
    public static final C46474g0 f195196f;

    /* renamed from: g */
    public static final lr2 f195197g = new lr2(Constants.SHOP_WITHOUT_POINTS, 0, Constants.SHOP_WITHOUT_POINTS);

    /* renamed from: h */
    public static final lr2 f195198h = new lr2(Constants.SHOP_WITH_POINTS, 1, Constants.SHOP_WITH_POINTS);

    /* renamed from: i */
    public static final lr2 f195199i = new lr2("UNKNOWN__", 2, "UNKNOWN__");

    /* renamed from: j */
    public static final /* synthetic */ lr2[] f195200j;

    /* renamed from: k */
    public static final /* synthetic */ EnumEntries f195201k;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final String rawValue;

    /* compiled from: Points.kt */
    @Metadata(m122959d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, m122960d2 = {"Lmd0/lr2$a;", "", "<init>", "()V", "", "rawValue", "Lmd0/lr2;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Ljava/lang/String;)Lmd0/lr2;", "bex-api-schema_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: md0.lr2$a, reason: from kotlin metadata */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        /* renamed from: a */
        public final lr2 m153428a(@NotNull String rawValue) {
            lr2 next;
            Intrinsics.checkNotNullParameter(rawValue, "rawValue");
            Iterator<lr2> it = lr2.m153426b().iterator();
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
            lr2 lr2Var = next;
            return lr2Var == null ? lr2.f195199i : lr2Var;
        }

        public Companion() {
        }
    }

    static {
        lr2[] lr2VarArrM153425a = m153425a();
        f195200j = lr2VarArrM153425a;
        f195201k = EnumEntriesKt.m123683a(lr2VarArrM153425a);
        INSTANCE = new Companion(null);
        f195196f = new C46474g0("Points", C41063f.m123530q(Constants.SHOP_WITHOUT_POINTS, Constants.SHOP_WITH_POINTS));
    }

    public lr2(String str, int i14, String str2) {
        this.rawValue = str2;
    }

    /* renamed from: a */
    public static final /* synthetic */ lr2[] m153425a() {
        return new lr2[]{f195197g, f195198h, f195199i};
    }

    @NotNull
    /* renamed from: b */
    public static EnumEntries<lr2> m153426b() {
        return f195201k;
    }

    public static lr2 valueOf(String str) {
        return (lr2) Enum.valueOf(lr2.class, str);
    }

    public static lr2[] values() {
        return (lr2[]) f195200j.clone();
    }

    @NotNull
    /* renamed from: i, reason: from getter */
    public final String getRawValue() {
        return this.rawValue;
    }
}
