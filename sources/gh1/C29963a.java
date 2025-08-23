package gh1;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import ma.AbstractC46506w0;
import md0.ActivitiySearchCriteriaInput;
import md0.ProductIdentifierInput;
import md0.TravelSearchCriteriaInput;
import md0.ox2;
import md0.xh1;
import org.jetbrains.annotations.NotNull;

/* compiled from: ActivitySearchCriteria.kt */
@Metadata(m122959d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u001b\u0010\u0004\u001a\u00020\u0003*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\u0000¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, m122960d2 = {"Lmd0/v;", "", "activityId", "Lmd0/jx2;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lmd0/v;Ljava/lang/String;)Lmd0/jx2;", "activities_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: gh1.a */
/* loaded from: classes18.dex */
public final class C29963a {
    @NotNull
    /* renamed from: a */
    public static final ProductIdentifierInput m89409a(@NotNull ActivitiySearchCriteriaInput activitiySearchCriteriaInput, @NotNull String activityId) {
        Intrinsics.checkNotNullParameter(activitiySearchCriteriaInput, "<this>");
        Intrinsics.checkNotNullParameter(activityId, "activityId");
        AbstractC46506w0.Companion companion = AbstractC46506w0.INSTANCE;
        return new ProductIdentifierInput(activityId, companion.m146518b(ox2.f197332g), null, null, companion.m146518b(new TravelSearchCriteriaInput(companion.m146518b(activitiySearchCriteriaInput), null, null, companion.m146517a(), 6, null)), xh1.f206125g, 12, null);
    }
}
