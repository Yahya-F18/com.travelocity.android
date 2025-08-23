package com.expedia.bookings.androidcommon.reviews;

import com.expedia.bookings.data.ReviewSheetViewedWhen;
import d00.TripsReviewCollectionQuery;
import du3.C23268a;
import f00.ReviewCollectionCard;
import f00.ReviewCollectionSheet;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: ReviewSheetController.kt */
@Metadata(m122959d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0005\u001a\u0004\u0018\u00010\u00002\b\u0010\u0001\u001a\u0004\u0018\u00010\u00002\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, m122960d2 = {"Ld00/e$h;", "data", "", "Lcom/expedia/bookings/data/ReviewSheetViewedWhen;", "sheetViews", "<anonymous>", "(Ld00/e$h;Ljava/util/List;)Ld00/e$h;"}, m122961k = 3, m122962mv = {2, 0, 0})
@DebugMetadata(m123674c = "com.expedia.bookings.androidcommon.reviews.ReviewSheetControllerImpl$reviewSheetFlow$1", m123675f = "ReviewSheetController.kt", m123676l = {}, m123677m = "invokeSuspend")
@SourceDebugExtension
/* loaded from: classes3.dex */
public final class ReviewSheetControllerImpl$reviewSheetFlow$1 extends SuspendLambda implements Function3<TripsReviewCollectionQuery.TripsReviewCollection, List<? extends ReviewSheetViewedWhen>, Continuation<? super TripsReviewCollectionQuery.TripsReviewCollection>, Object> {
    /* synthetic */ Object L$0;
    /* synthetic */ Object L$1;
    int label;
    final /* synthetic */ ReviewSheetControllerImpl this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ReviewSheetControllerImpl$reviewSheetFlow$1(ReviewSheetControllerImpl reviewSheetControllerImpl, Continuation<? super ReviewSheetControllerImpl$reviewSheetFlow$1> continuation) {
        super(3, continuation);
        this.this$0 = reviewSheetControllerImpl;
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final Object invoke2(TripsReviewCollectionQuery.TripsReviewCollection tripsReviewCollection, List<ReviewSheetViewedWhen> list, Continuation<? super TripsReviewCollectionQuery.TripsReviewCollection> continuation) {
        ReviewSheetControllerImpl$reviewSheetFlow$1 reviewSheetControllerImpl$reviewSheetFlow$1 = new ReviewSheetControllerImpl$reviewSheetFlow$1(this.this$0, continuation);
        reviewSheetControllerImpl$reviewSheetFlow$1.L$0 = tripsReviewCollection;
        reviewSheetControllerImpl$reviewSheetFlow$1.L$1 = list;
        return reviewSheetControllerImpl$reviewSheetFlow$1.invokeSuspend(Unit.f159932a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object next;
        TripsReviewCollectionQuery.ReviewsSheet reviewsSheet;
        ReviewCollectionSheet reviewCollectionSheet;
        ReviewCollectionSheet.Card card;
        ReviewCollectionCard reviewCollectionCard;
        C23268a.m68194g();
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.m122984b(obj);
        TripsReviewCollectionQuery.TripsReviewCollection tripsReviewCollection = (TripsReviewCollectionQuery.TripsReviewCollection) this.L$0;
        List list = (List) this.L$1;
        String orderNumber = (tripsReviewCollection == null || (reviewsSheet = tripsReviewCollection.getReviewsSheet()) == null || (reviewCollectionSheet = reviewsSheet.getReviewCollectionSheet()) == null || (card = reviewCollectionSheet.getCard()) == null || (reviewCollectionCard = card.getReviewCollectionCard()) == null) ? null : reviewCollectionCard.getOrderNumber();
        Iterator it = list.iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            if (Intrinsics.m123810e(((ReviewSheetViewedWhen) next).getOrderNumber(), orderNumber)) {
                break;
            }
        }
        if (next == null && this.this$0.getDrawerState().m11375f()) {
            return tripsReviewCollection;
        }
        return null;
    }

    @Override // kotlin.jvm.functions.Function3
    public /* bridge */ /* synthetic */ Object invoke(TripsReviewCollectionQuery.TripsReviewCollection tripsReviewCollection, List<? extends ReviewSheetViewedWhen> list, Continuation<? super TripsReviewCollectionQuery.TripsReviewCollection> continuation) {
        return invoke2(tripsReviewCollection, (List<ReviewSheetViewedWhen>) list, continuation);
    }
}
