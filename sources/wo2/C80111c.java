package wo2;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.time.LocalDate;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: FallbackConstants.kt */
@Metadata(m122959d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0010\u000e\n\u0002\b\u0005\bÁ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0017\u0010\b\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0005\u0010\u0007R\u0017\u0010\u000b\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\t\u0010\u0006\u001a\u0004\b\n\u0010\u0007R\u0017\u0010\u000e\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\f\u0010\u0006\u001a\u0004\b\r\u0010\u0007R\u0017\u0010\u000f\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\n\u0010\u0006\u001a\u0004\b\t\u0010\u0007R\u0017\u0010\u0012\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u0006\u001a\u0004\b\u0011\u0010\u0007R\u0017\u0010\u0013\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\r\u0010\u0006\u001a\u0004\b\u0010\u0010\u0007R\u001a\u0010\u0018\u001a\u00020\u00148\u0006X\u0086D¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\f\u0010\u0017¨\u0006\u0019"}, m122960d2 = {"Lwo2/c;", "", "<init>", "()V", "Ljava/time/LocalDate;", "b", "Ljava/time/LocalDate;", "()Ljava/time/LocalDate;", "DEFAULT_FIRST_MONTH", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "e", "DEFAULT_SECOND_MONTH", "d", "g", "DEFAULT_THIRD_MONTH", "DEFAULT_FOURTH_MONTH", PhoneLaunchActivity.TAG, PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "DEFAULT_FIFTH_MONTH", "DEFAULT_SIXTH_MONTH", "", "h", "Ljava/lang/String;", "()Ljava/lang/String;", "DEFAULT_PATTERN", "search-tools_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: wo2.c */
/* loaded from: classes2.dex */
public final class C80111c {

    /* renamed from: a */
    @NotNull
    public static final C80111c f330952a = new C80111c();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final LocalDate DEFAULT_FIRST_MONTH;

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public static final LocalDate DEFAULT_SECOND_MONTH;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public static final LocalDate DEFAULT_THIRD_MONTH;

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public static final LocalDate DEFAULT_FOURTH_MONTH;

    /* renamed from: f, reason: from kotlin metadata */
    @NotNull
    public static final LocalDate DEFAULT_FIFTH_MONTH;

    /* renamed from: g, reason: from kotlin metadata */
    @NotNull
    public static final LocalDate DEFAULT_SIXTH_MONTH;

    /* renamed from: h, reason: from kotlin metadata */
    @NotNull
    public static final String DEFAULT_PATTERN;

    /* renamed from: i */
    public static final int f330960i;

    static {
        LocalDate localDateNow = LocalDate.now();
        Intrinsics.checkNotNullExpressionValue(localDateNow, "now(...)");
        DEFAULT_FIRST_MONTH = localDateNow;
        LocalDate localDatePlusMonths = LocalDate.now().plusMonths(1L);
        Intrinsics.checkNotNullExpressionValue(localDatePlusMonths, "plusMonths(...)");
        DEFAULT_SECOND_MONTH = localDatePlusMonths;
        LocalDate localDatePlusMonths2 = LocalDate.now().plusMonths(2L);
        Intrinsics.checkNotNullExpressionValue(localDatePlusMonths2, "plusMonths(...)");
        DEFAULT_THIRD_MONTH = localDatePlusMonths2;
        LocalDate localDatePlusMonths3 = LocalDate.now().plusMonths(3L);
        Intrinsics.checkNotNullExpressionValue(localDatePlusMonths3, "plusMonths(...)");
        DEFAULT_FOURTH_MONTH = localDatePlusMonths3;
        LocalDate localDatePlusMonths4 = LocalDate.now().plusMonths(4L);
        Intrinsics.checkNotNullExpressionValue(localDatePlusMonths4, "plusMonths(...)");
        DEFAULT_FIFTH_MONTH = localDatePlusMonths4;
        LocalDate localDatePlusMonths5 = LocalDate.now().plusMonths(5L);
        Intrinsics.checkNotNullExpressionValue(localDatePlusMonths5, "plusMonths(...)");
        DEFAULT_SIXTH_MONTH = localDatePlusMonths5;
        DEFAULT_PATTERN = "MMMM";
        f330960i = 8;
    }

    @NotNull
    /* renamed from: a */
    public final LocalDate m253024a() {
        return DEFAULT_FIFTH_MONTH;
    }

    @NotNull
    /* renamed from: b */
    public final LocalDate m253025b() {
        return DEFAULT_FIRST_MONTH;
    }

    @NotNull
    /* renamed from: c */
    public final LocalDate m253026c() {
        return DEFAULT_FOURTH_MONTH;
    }

    @NotNull
    /* renamed from: d */
    public final String m253027d() {
        return DEFAULT_PATTERN;
    }

    @NotNull
    /* renamed from: e */
    public final LocalDate m253028e() {
        return DEFAULT_SECOND_MONTH;
    }

    @NotNull
    /* renamed from: f */
    public final LocalDate m253029f() {
        return DEFAULT_SIXTH_MONTH;
    }

    @NotNull
    /* renamed from: g */
    public final LocalDate m253030g() {
        return DEFAULT_THIRD_MONTH;
    }
}
