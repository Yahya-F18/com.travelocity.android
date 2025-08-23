package ci1;

import aw3.InterfaceC5604i;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.util.List;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import md0.ActivityDateRangeInput;
import md0.ActivityOfferFilterInput;
import md0.ActivityOfferNaturalKeyInput;
import md0.ContextInput;
import md0.DateInput;
import md0.EnumC47699f1;
import md0.jc3;
import org.jetbrains.annotations.NotNull;
import uz2.AbstractC76863d;

/* compiled from: LXOfferRepository.kt */
@Metadata(m122959d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001Jv\u0010\u0014\u001a\u0010\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u00010\u00130\u00120\u00112\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00062\u0010\b\u0002\u0010\n\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\b2\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u000b2\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\r2\u0010\b\u0002\u0010\u0010\u001a\n\u0012\u0004\u0012\u00020\u000f\u0018\u00010\bH¦@¢\u0006\u0004\b\u0014\u0010\u0015Jp\u0010\u001a\u001a\u0010\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u00010\u00190\u00120\u00112\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0016\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\b\u0010\u0018\u001a\u0004\u0018\u00010\u00172\b\u0010\f\u001a\u0004\u0018\u00010\u000b2\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\r2\u0010\b\u0002\u0010\u0010\u001a\n\u0012\u0004\u0012\u00020\u000f\u0018\u00010\bH¦@¢\u0006\u0004\b\u001a\u0010\u001b¨\u0006\u001c"}, m122960d2 = {"Lci1/j;", "", "Lmd0/u40;", "contextInput", "", "activityID", "Lmd0/fc0;", "selectedDate", "", "Lmd0/f1;", "detailsViewOptions", "Lmd0/jc3;", "shoppingPathType", "Lmd0/d1;", "dateRangeInput", "Lmd0/d3;", "selectedOffers", "Law3/i;", "Luz2/d;", "Lci1/h;", "b", "(Lmd0/u40;Ljava/lang/String;Lmd0/fc0;Ljava/util/List;Lmd0/jc3;Lmd0/d1;Ljava/util/List;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "offerId", "Lmd0/z2;", "filterInput", "Lci1/p;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lmd0/u40;Ljava/lang/String;Ljava/lang/String;Lmd0/fc0;Lmd0/z2;Lmd0/jc3;Lmd0/d1;Ljava/util/List;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "activities_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: ci1.j */
/* loaded from: classes18.dex */
public interface InterfaceC8234j {
    /* renamed from: a */
    Object mo3317a(@NotNull ContextInput contextInput, @NotNull String str, @NotNull String str2, @NotNull DateInput dateInput, ActivityOfferFilterInput activityOfferFilterInput, jc3 jc3Var, ActivityDateRangeInput activityDateRangeInput, List<ActivityOfferNaturalKeyInput> list, @NotNull Continuation<? super InterfaceC5604i<? extends AbstractC76863d<Offers>>> continuation);

    /* renamed from: b */
    Object mo3318b(@NotNull ContextInput contextInput, @NotNull String str, DateInput dateInput, List<? extends EnumC47699f1> list, jc3 jc3Var, ActivityDateRangeInput activityDateRangeInput, List<ActivityOfferNaturalKeyInput> list2, @NotNull Continuation<? super InterfaceC5604i<? extends AbstractC76863d<LXOfferComponentResult>>> continuation);
}
