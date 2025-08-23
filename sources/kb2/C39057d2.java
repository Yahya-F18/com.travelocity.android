package kb2;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import ma.AbstractC46506w0;
import md0.GraphQLPairInput;
import md0.TripsSubscriptionAttributesInput;
import org.jetbrains.annotations.NotNull;

/* compiled from: TripsSubscriptionAttributesData.kt */
@Metadata(m122959d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a!\u0010\u0005\u001a\u00020\u0004*\u00020\u00002\u000e\u0010\u0003\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u0001¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, m122960d2 = {"Lkb2/c2;", "", "Lmd0/df1;", "subscriptionInputs", "Lmd0/z14;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lkb2/c2;Ljava/util/List;)Lmd0/z14;", "trips_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: kb2.d2 */
/* loaded from: classes19.dex */
public final class C39057d2 {
    @NotNull
    /* renamed from: a */
    public static final TripsSubscriptionAttributesInput m116626a(@NotNull TripsSubscriptionAttributesData tripsSubscriptionAttributesData, List<GraphQLPairInput> list) {
        Intrinsics.checkNotNullParameter(tripsSubscriptionAttributesData, "<this>");
        AbstractC46506w0.Companion companion = AbstractC46506w0.INSTANCE;
        AbstractC46506w0 abstractC46506w0M146519c = companion.m146519c(tripsSubscriptionAttributesData.getAnchorPrice());
        if (list != null) {
            List<GraphQLPairInput> list2 = list;
            list = list2.isEmpty() ? null : list2;
        }
        return new TripsSubscriptionAttributesInput(abstractC46506w0M146519c, companion.m146519c(list));
    }
}
