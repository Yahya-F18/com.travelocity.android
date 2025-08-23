package wo2;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.time.LocalDate;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: FallbackConstants.kt */
@Metadata(m122959d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\bÁ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0017\u0010\b\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0005\u0010\u0007R\u0017\u0010\u000b\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\t\u0010\u0006\u001a\u0004\b\n\u0010\u0007¨\u0006\f"}, m122960d2 = {"Lwo2/e;", "", "<init>", "()V", "Ljava/time/LocalDate;", "b", "Ljava/time/LocalDate;", "()Ljava/time/LocalDate;", "DEFAULT_START_DATE", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "DEFAULT_END_DATE", "search-tools_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: wo2.e */
/* loaded from: classes2.dex */
public final class C80113e {

    /* renamed from: a */
    @NotNull
    public static final C80113e f330964a = new C80113e();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final LocalDate DEFAULT_START_DATE;

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public static final LocalDate DEFAULT_END_DATE;

    /* renamed from: d */
    public static final int f330967d;

    static {
        LocalDate localDatePlusDays = LocalDate.now().plusDays(10L);
        Intrinsics.checkNotNullExpressionValue(localDatePlusDays, "plusDays(...)");
        DEFAULT_START_DATE = localDatePlusDays;
        LocalDate localDatePlusDays2 = LocalDate.now().plusDays(11L);
        Intrinsics.checkNotNullExpressionValue(localDatePlusDays2, "plusDays(...)");
        DEFAULT_END_DATE = localDatePlusDays2;
        f330967d = 8;
    }

    @NotNull
    /* renamed from: a */
    public final LocalDate m253033a() {
        return DEFAULT_END_DATE;
    }

    @NotNull
    /* renamed from: b */
    public final LocalDate m253034b() {
        return DEFAULT_START_DATE;
    }
}
