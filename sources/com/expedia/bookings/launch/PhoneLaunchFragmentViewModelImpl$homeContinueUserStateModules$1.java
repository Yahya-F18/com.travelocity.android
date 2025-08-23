package com.expedia.bookings.launch;

import com.expedia.bookings.androidcommon.uilistitem.RecentSearchCarouselItem;
import com.expedia.bookings.androidcommon.uilistitem.RecentlyViewedPropertiesV2Item;
import com.expedia.bookings.services.lastActivitySignal.LastActivitySignalData;
import com.expedia.bookings.services.lastActivitySignal.LastActivitySignalDataKt;
import du3.C23268a;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function5;
import ss.AbandonedCheckoutQuery;

/* compiled from: PhoneLaunchFragmentViewModel.kt */
@Metadata(m122959d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\t\u001a\u00020\b2\u0006\u0010\u0001\u001a\u00020\u00002\b\u0010\u0003\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\n¢\u0006\u0004\b\t\u0010\n"}, m122960d2 = {"Lcom/expedia/bookings/androidcommon/uilistitem/RecentSearchCarouselItem;", "recentSearchesCarousel", "Lss/b$d;", "abandonedCheckout", "Lcom/expedia/bookings/androidcommon/uilistitem/RecentlyViewedPropertiesV2Item;", "recentlyViewedV2", "Lcom/expedia/bookings/services/lastActivitySignal/LastActivitySignalData;", LastActivitySignalDataKt.LAST_ACTIVITY_SIGNAL_KEY, "Lcom/expedia/bookings/launch/HomeContinueUserStateModules;", "<anonymous>", "(Lcom/expedia/bookings/androidcommon/uilistitem/RecentSearchCarouselItem;Lss/b$d;Lcom/expedia/bookings/androidcommon/uilistitem/RecentlyViewedPropertiesV2Item;Lcom/expedia/bookings/services/lastActivitySignal/LastActivitySignalData;)Lcom/expedia/bookings/launch/HomeContinueUserStateModules;"}, m122961k = 3, m122962mv = {2, 0, 0})
@DebugMetadata(m123674c = "com.expedia.bookings.launch.PhoneLaunchFragmentViewModelImpl$homeContinueUserStateModules$1", m123675f = "PhoneLaunchFragmentViewModel.kt", m123676l = {}, m123677m = "invokeSuspend")
/* loaded from: classes4.dex */
public final class PhoneLaunchFragmentViewModelImpl$homeContinueUserStateModules$1 extends SuspendLambda implements Function5<RecentSearchCarouselItem, AbandonedCheckoutQuery.Data, RecentlyViewedPropertiesV2Item, LastActivitySignalData, Continuation<? super HomeContinueUserStateModules>, Object> {
    /* synthetic */ Object L$0;
    /* synthetic */ Object L$1;
    /* synthetic */ Object L$2;
    /* synthetic */ Object L$3;
    int label;

    public PhoneLaunchFragmentViewModelImpl$homeContinueUserStateModules$1(Continuation<? super PhoneLaunchFragmentViewModelImpl$homeContinueUserStateModules$1> continuation) {
        super(5, continuation);
    }

    @Override // kotlin.jvm.functions.Function5
    public final Object invoke(RecentSearchCarouselItem recentSearchCarouselItem, AbandonedCheckoutQuery.Data data, RecentlyViewedPropertiesV2Item recentlyViewedPropertiesV2Item, LastActivitySignalData lastActivitySignalData, Continuation<? super HomeContinueUserStateModules> continuation) {
        PhoneLaunchFragmentViewModelImpl$homeContinueUserStateModules$1 phoneLaunchFragmentViewModelImpl$homeContinueUserStateModules$1 = new PhoneLaunchFragmentViewModelImpl$homeContinueUserStateModules$1(continuation);
        phoneLaunchFragmentViewModelImpl$homeContinueUserStateModules$1.L$0 = recentSearchCarouselItem;
        phoneLaunchFragmentViewModelImpl$homeContinueUserStateModules$1.L$1 = data;
        phoneLaunchFragmentViewModelImpl$homeContinueUserStateModules$1.L$2 = recentlyViewedPropertiesV2Item;
        phoneLaunchFragmentViewModelImpl$homeContinueUserStateModules$1.L$3 = lastActivitySignalData;
        return phoneLaunchFragmentViewModelImpl$homeContinueUserStateModules$1.invokeSuspend(Unit.f159932a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        C23268a.m68194g();
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.m122984b(obj);
        return new HomeContinueUserStateModules((RecentSearchCarouselItem) this.L$0, (AbandonedCheckoutQuery.Data) this.L$1, (RecentlyViewedPropertiesV2Item) this.L$2, (LastActivitySignalData) this.L$3);
    }
}
