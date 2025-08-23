package ap2;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.time.Instant;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.ZoneOffset;
import ke.Date;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: DateUtils.kt */
@Metadata(m122959d1 = {"\u0000\u0018\n\u0002\u0010\t\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\u001a\u0017\u0010\u0002\u001a\u0004\u0018\u00010\u0001*\u0004\u0018\u00010\u0000H\u0000¢\u0006\u0004\b\u0002\u0010\u0003\u001a\u0017\u0010\u0006\u001a\u0004\u0018\u00010\u0005*\u0004\u0018\u00010\u0004H\u0000¢\u0006\u0004\b\u0006\u0010\u0007\u001a\u0013\u0010\b\u001a\u00020\u0004*\u00020\u0005H\u0000¢\u0006\u0004\b\b\u0010\t¨\u0006\n"}, m122960d2 = {"", "Ljava/time/LocalDateTime;", "b", "(Ljava/lang/Long;)Ljava/time/LocalDateTime;", "Lke/z;", "Ljava/time/LocalDate;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lke/z;)Ljava/time/LocalDate;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Ljava/time/LocalDate;)Lke/z;", "search-tools_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: ap2.h */
/* loaded from: classes2.dex */
public final class C5053h {
    /* renamed from: a */
    public static final LocalDate m23928a(Date date) {
        if (date == null) {
            return null;
        }
        return LocalDate.of(date.getYear(), date.getMonth(), date.getDay());
    }

    /* renamed from: b */
    public static final LocalDateTime m23929b(Long l14) {
        if (l14 == null || l14.longValue() == 0) {
            return null;
        }
        return LocalDateTime.ofInstant(Instant.ofEpochMilli(l14.longValue()), ZoneOffset.UTC);
    }

    @NotNull
    /* renamed from: c */
    public static final Date m23930c(@NotNull LocalDate localDate) {
        Intrinsics.checkNotNullParameter(localDate, "<this>");
        return new Date(localDate.getDayOfMonth(), localDate.getMonthValue(), localDate.getYear());
    }
}
