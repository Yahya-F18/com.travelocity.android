package jh1;

import aw3.InterfaceC5604i;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.util.List;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.Intrinsics;
import md0.ActivityDateRangeInput;
import md0.ActivityDestinationInput;
import md0.ActivityOfferNaturalKeyInput;
import md0.ActivitySearchFiltersInput;
import md0.ActivityXsellTravelerInfoInput;
import md0.ContextInput;
import org.jetbrains.annotations.NotNull;
import uz2.AbstractC76863d;

/* compiled from: LXCarouselUseCase.kt */
@Metadata(m122959d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001B\u0011\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005JF\u0010\u0011\u001a\u0010\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u00010\u00100\u000f0\u000e2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b2\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\n2\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\fH\u0086@¢\u0006\u0004\b\u0011\u0010\u0012J\u0086\u0001\u0010\u001c\u001a\u0010\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u00010\u00100\u000f0\u000e2\u0006\u0010\u0007\u001a\u00020\u00062\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\n2\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\f2\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u00132\u0010\b\u0002\u0010\u0016\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u00152\u0010\b\u0002\u0010\u0018\u001a\n\u0012\u0004\u0012\u00020\u0017\u0018\u00010\u00152\n\b\u0002\u0010\u0019\u001a\u0004\u0018\u00010\b2\n\b\u0002\u0010\u001b\u001a\u0004\u0018\u00010\u001aH\u0086@¢\u0006\u0004\b\u001c\u0010\u001dR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010\u001e¨\u0006\u001f"}, m122960d2 = {"Ljh1/k;", "", "Ljh1/i;", "repository", "<init>", "(Ljh1/i;)V", "Lmd0/u40;", "contextInput", "", "activityID", "Lmd0/d1;", "activityDateRangeInput", "Lmd0/e1;", "activityDestinationInput", "Law3/i;", "Luz2/d;", "Ljh1/g;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lmd0/u40;Ljava/lang/String;Lmd0/d1;Lmd0/e1;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lmd0/m4;", "activitySearchFiltersInput", "", "pinnedActivityIds", "Lmd0/d3;", "selectedOffers", "shoppingPath", "Lmd0/m5;", "travelers", "b", "(Lmd0/u40;Lmd0/d1;Lmd0/e1;Lmd0/m4;Ljava/util/List;Ljava/util/List;Ljava/lang/String;Lmd0/m5;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Ljh1/i;", "activities_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: jh1.k */
/* loaded from: classes18.dex */
public final class C36644k {

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC36642i repository;

    public C36644k(@NotNull InterfaceC36642i repository) {
        Intrinsics.checkNotNullParameter(repository, "repository");
        this.repository = repository;
    }

    /* renamed from: a */
    public final Object m109525a(@NotNull ContextInput contextInput, @NotNull String str, ActivityDateRangeInput activityDateRangeInput, ActivityDestinationInput activityDestinationInput, @NotNull Continuation<? super InterfaceC5604i<? extends AbstractC76863d<LXCarouselDataModel>>> continuation) {
        return this.repository.mo95036a(contextInput, str, activityDateRangeInput, activityDestinationInput, continuation);
    }

    /* renamed from: b */
    public final Object m109526b(@NotNull ContextInput contextInput, ActivityDateRangeInput activityDateRangeInput, ActivityDestinationInput activityDestinationInput, ActivitySearchFiltersInput activitySearchFiltersInput, List<String> list, List<ActivityOfferNaturalKeyInput> list2, String str, ActivityXsellTravelerInfoInput activityXsellTravelerInfoInput, @NotNull Continuation<? super InterfaceC5604i<? extends AbstractC76863d<LXCarouselDataModel>>> continuation) {
        return this.repository.mo95037b(contextInput, activityDateRangeInput, activityDestinationInput, activitySearchFiltersInput, list, list2, str, activityXsellTravelerInfoInput, continuation);
    }
}
