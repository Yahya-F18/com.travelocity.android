package com.expedia.bookings.launch;

import com.expedia.bookings.androidcommon.uilistitem.InsuranceProductCollectionCarousel;
import d00.TripsReviewCollectionQuery;
import du3.C23268a;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function4;
import o30.SavedUpcomingTripCarouselQuery;

/* compiled from: PhoneLaunchFragmentViewModel.kt */
@Metadata(m122959d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0007\u001a\u00020\u00062\b\u0010\u0001\u001a\u0004\u0018\u00010\u00002\b\u0010\u0003\u001a\u0004\u0018\u00010\u00022\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\n¢\u0006\u0004\b\u0007\u0010\b"}, m122960d2 = {"Lo30/f$h;", "savedUpcomingTripItem", "Ld00/e$h;", "reviewCollectionCarouselItem", "Lcom/expedia/bookings/androidcommon/uilistitem/InsuranceProductCollectionCarousel;", "insurtechProductCollectionCarouselItem", "Lcom/expedia/bookings/launch/UpcomingSavedTripsAndReviewCollection;", "<anonymous>", "(Lo30/f$h;Ld00/e$h;Lcom/expedia/bookings/androidcommon/uilistitem/InsuranceProductCollectionCarousel;)Lcom/expedia/bookings/launch/UpcomingSavedTripsAndReviewCollection;"}, m122961k = 3, m122962mv = {2, 0, 0})
@DebugMetadata(m123674c = "com.expedia.bookings.launch.PhoneLaunchFragmentViewModelImpl$upcomingSavedTripsAndReviewCollectionState$1", m123675f = "PhoneLaunchFragmentViewModel.kt", m123676l = {}, m123677m = "invokeSuspend")
/* renamed from: com.expedia.bookings.launch.PhoneLaunchFragmentViewModelImpl$upcomingSavedTripsAndReviewCollectionState$1 */
/* loaded from: classes4.dex */
public final class C11712xdcefb525 extends SuspendLambda implements Function4<SavedUpcomingTripCarouselQuery.TripsCollection, TripsReviewCollectionQuery.TripsReviewCollection, InsuranceProductCollectionCarousel, Continuation<? super UpcomingSavedTripsAndReviewCollection>, Object> {
    /* synthetic */ Object L$0;
    /* synthetic */ Object L$1;
    /* synthetic */ Object L$2;
    int label;

    public C11712xdcefb525(Continuation<? super C11712xdcefb525> continuation) {
        super(4, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        C23268a.m68194g();
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.m122984b(obj);
        return new UpcomingSavedTripsAndReviewCollection((SavedUpcomingTripCarouselQuery.TripsCollection) this.L$0, (TripsReviewCollectionQuery.TripsReviewCollection) this.L$1, (InsuranceProductCollectionCarousel) this.L$2);
    }

    @Override // kotlin.jvm.functions.Function4
    public final Object invoke(SavedUpcomingTripCarouselQuery.TripsCollection tripsCollection, TripsReviewCollectionQuery.TripsReviewCollection tripsReviewCollection, InsuranceProductCollectionCarousel insuranceProductCollectionCarousel, Continuation<? super UpcomingSavedTripsAndReviewCollection> continuation) {
        C11712xdcefb525 c11712xdcefb525 = new C11712xdcefb525(continuation);
        c11712xdcefb525.L$0 = tripsCollection;
        c11712xdcefb525.L$1 = tripsReviewCollection;
        c11712xdcefb525.L$2 = insuranceProductCollectionCarousel;
        return c11712xdcefb525.invokeSuspend(Unit.f159932a);
    }
}
