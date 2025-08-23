package jh1;

import aw3.InterfaceC5604i;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.util.List;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import md0.ActivityDateRangeInput;
import md0.ActivityDestinationInput;
import md0.ActivityOfferNaturalKeyInput;
import md0.ActivitySearchFiltersInput;
import md0.ActivityXsellTravelerInfoInput;
import md0.ContextInput;
import org.jetbrains.annotations.NotNull;
import uz2.AbstractC76863d;

/* compiled from: LXCarouselRepository.kt */
@Metadata(m122959d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\bf\u0018\u00002\u00020\u0001JF\u0010\r\u001a\u0010\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u00010\f0\u000b0\n2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\bH¦@¢\u0006\u0004\b\r\u0010\u000eJ\u0086\u0001\u0010\u0018\u001a\u0010\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u00010\f0\u000b0\n2\u0006\u0010\u0003\u001a\u00020\u00022\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\b2\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u000f2\u0010\b\u0002\u0010\u0012\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u00112\u0010\b\u0002\u0010\u0014\u001a\n\u0012\u0004\u0012\u00020\u0013\u0018\u00010\u00112\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\u0017\u001a\u0004\u0018\u00010\u0016H¦@¢\u0006\u0004\b\u0018\u0010\u0019¨\u0006\u001a"}, m122960d2 = {"Ljh1/i;", "", "Lmd0/u40;", "contextInput", "", "activityID", "Lmd0/d1;", "activityDateRangeInput", "Lmd0/e1;", "activityDestinationInput", "Law3/i;", "Luz2/d;", "Ljh1/g;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lmd0/u40;Ljava/lang/String;Lmd0/d1;Lmd0/e1;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lmd0/m4;", "activitySearchFiltersInput", "", "pinnedActivityIds", "Lmd0/d3;", "selectedOffers", "shoppingPath", "Lmd0/m5;", "travelers", "b", "(Lmd0/u40;Lmd0/d1;Lmd0/e1;Lmd0/m4;Ljava/util/List;Ljava/util/List;Ljava/lang/String;Lmd0/m5;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "activities_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: jh1.i */
/* loaded from: classes18.dex */
public interface InterfaceC36642i {
    /* renamed from: a */
    Object mo95036a(@NotNull ContextInput contextInput, @NotNull String str, ActivityDateRangeInput activityDateRangeInput, ActivityDestinationInput activityDestinationInput, @NotNull Continuation<? super InterfaceC5604i<? extends AbstractC76863d<LXCarouselDataModel>>> continuation);

    /* renamed from: b */
    Object mo95037b(@NotNull ContextInput contextInput, ActivityDateRangeInput activityDateRangeInput, ActivityDestinationInput activityDestinationInput, ActivitySearchFiltersInput activitySearchFiltersInput, List<String> list, List<ActivityOfferNaturalKeyInput> list2, String str, ActivityXsellTravelerInfoInput activityXsellTravelerInfoInput, @NotNull Continuation<? super InterfaceC5604i<? extends AbstractC76863d<LXCarouselDataModel>>> continuation);
}
