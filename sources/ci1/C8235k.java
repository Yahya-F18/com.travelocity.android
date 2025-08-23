package ci1;

import aw3.InterfaceC5604i;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.util.List;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.Intrinsics;
import md0.ActivityDateRangeInput;
import md0.ActivityOfferFilterInput;
import md0.ActivityOfferNaturalKeyInput;
import md0.ContextInput;
import md0.DateInput;
import md0.EnumC47699f1;
import md0.jc3;
import org.jetbrains.annotations.NotNull;
import uz2.AbstractC76863d;

/* compiled from: LXOfferUseCase.kt */
@Metadata(m122959d1 = {"\u0000\\\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001B\u0011\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005Jv\u0010\u0018\u001a\u0010\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u00010\u00170\u00160\u00152\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b2\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\n2\u0010\b\u0002\u0010\u000e\u001a\n\u0012\u0004\u0012\u00020\r\u0018\u00010\f2\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u000f2\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u00112\u0010\b\u0002\u0010\u0014\u001a\n\u0012\u0004\u0012\u00020\u0013\u0018\u00010\fH\u0086@¢\u0006\u0004\b\u0018\u0010\u0019Jt\u0010\u001e\u001a\u0010\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u00010\u001d0\u00160\u00152\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u001a\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\n2\n\b\u0002\u0010\u001c\u001a\u0004\u0018\u00010\u001b2\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u000f2\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u00112\u0010\b\u0002\u0010\u0014\u001a\n\u0012\u0004\u0012\u00020\u0013\u0018\u00010\fH\u0086@¢\u0006\u0004\b\u001e\u0010\u001fR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0018\u0010 ¨\u0006!"}, m122960d2 = {"Lci1/k;", "", "Lci1/j;", "lxOfferRepository", "<init>", "(Lci1/j;)V", "Lmd0/u40;", "contextInput", "", "activityID", "Lmd0/fc0;", "selectedDate", "", "Lmd0/f1;", "detailsViewOptions", "Lmd0/jc3;", "shoppingPathType", "Lmd0/d1;", "dateRangeInput", "Lmd0/d3;", "selectedOffers", "Law3/i;", "Luz2/d;", "Lci1/h;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lmd0/u40;Ljava/lang/String;Lmd0/fc0;Ljava/util/List;Lmd0/jc3;Lmd0/d1;Ljava/util/List;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "offerId", "Lmd0/z2;", "filterInput", "Lci1/p;", "b", "(Lmd0/u40;Ljava/lang/String;Ljava/lang/String;Lmd0/fc0;Lmd0/z2;Lmd0/jc3;Lmd0/d1;Ljava/util/List;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lci1/j;", "activities_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: ci1.k */
/* loaded from: classes18.dex */
public final class C8235k {

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC8234j lxOfferRepository;

    public C8235k(@NotNull InterfaceC8234j lxOfferRepository) {
        Intrinsics.checkNotNullParameter(lxOfferRepository, "lxOfferRepository");
        this.lxOfferRepository = lxOfferRepository;
    }

    /* renamed from: a */
    public final Object m33660a(@NotNull ContextInput contextInput, @NotNull String str, DateInput dateInput, List<? extends EnumC47699f1> list, jc3 jc3Var, ActivityDateRangeInput activityDateRangeInput, List<ActivityOfferNaturalKeyInput> list2, @NotNull Continuation<? super InterfaceC5604i<? extends AbstractC76863d<LXOfferComponentResult>>> continuation) {
        return this.lxOfferRepository.mo3318b(contextInput, str, dateInput, list, jc3Var, activityDateRangeInput, list2, continuation);
    }

    /* renamed from: b */
    public final Object m33661b(@NotNull ContextInput contextInput, @NotNull String str, @NotNull String str2, @NotNull DateInput dateInput, ActivityOfferFilterInput activityOfferFilterInput, jc3 jc3Var, ActivityDateRangeInput activityDateRangeInput, List<ActivityOfferNaturalKeyInput> list, @NotNull Continuation<? super InterfaceC5604i<? extends AbstractC76863d<Offers>>> continuation) {
        return this.lxOfferRepository.mo3317a(contextInput, str, str2, dateInput, activityOfferFilterInput, jc3Var, activityDateRangeInput, list, continuation);
    }
}
