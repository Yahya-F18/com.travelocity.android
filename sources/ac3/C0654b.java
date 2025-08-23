package ac3;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import io.ably.lib.util.AgentHeaderCreator;
import java.time.YearMonth;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: LazyKeys.kt */
@Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\"\u0018\u0010\u0004\u001a\u00020\u0001*\u00020\u00008@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b\u0002\u0010\u0003¨\u0006\u0005"}, m122960d2 = {"Ljava/time/YearMonth;", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Ljava/time/YearMonth;)Ljava/lang/String;", "monthKey", "core_travelocityRelease"}, m122961k = 2, m122962mv = {1, 9, 0}, m122964xi = 48)
/* renamed from: ac3.b */
/* loaded from: classes7.dex */
public final class C0654b {
    @NotNull
    /* renamed from: a */
    public static final String m2071a(@NotNull YearMonth yearMonth) {
        Intrinsics.checkNotNullParameter(yearMonth, "<this>");
        return yearMonth.getMonth().getValue() + AgentHeaderCreator.AGENT_DIVIDER + yearMonth.getYear();
    }
}
