package com.expedia.bookings.launch;

import com.expedia.bookings.platformfeatures.result.EGResult;
import com.expedia.bookings.storefront.sheets.LatestTripReviewCollectionSheet;
import com.expedia.bookings.storefront.sheets.LoadingSheet;
import com.expedia.bookings.storefront.sheets.StorefrontSheetItem;
import d00.TripsReviewCollectionQuery;
import du3.C23268a;
import f00.ReviewCollectionSheet;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function3;
import p708wl.ChatbotConfigQuery;

/* compiled from: PhoneLaunchFragmentViewModel.kt */
@Metadata(m122959d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\b\u0010\u0001\u001a\u0004\u0018\u00010\u00002\u0010\u0010\u0004\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0003\u0018\u00010\u0002H\n¢\u0006\u0004\b\u0007\u0010\b"}, m122960d2 = {"Ld00/e$h;", "reviewCollectionSheet", "Lcom/expedia/bookings/platformfeatures/result/EGResult;", "Lwl/a$b;", "chatBotConfig", "", "Lcom/expedia/bookings/storefront/sheets/StorefrontSheetItem;", "<anonymous>", "(Ld00/e$h;Lcom/expedia/bookings/platformfeatures/result/EGResult;)Ljava/util/List;"}, m122961k = 3, m122962mv = {2, 0, 0})
@DebugMetadata(m123674c = "com.expedia.bookings.launch.PhoneLaunchFragmentViewModelImpl$storeFrontSheets$1", m123675f = "PhoneLaunchFragmentViewModel.kt", m123676l = {}, m123677m = "invokeSuspend")
/* loaded from: classes4.dex */
public final class PhoneLaunchFragmentViewModelImpl$storeFrontSheets$1 extends SuspendLambda implements Function3<TripsReviewCollectionQuery.TripsReviewCollection, EGResult<? extends ChatbotConfigQuery.ChatbotConfig>, Continuation<? super List<StorefrontSheetItem>>, Object> {
    /* synthetic */ Object L$0;
    /* synthetic */ Object L$1;
    int label;
    final /* synthetic */ PhoneLaunchFragmentViewModelImpl this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PhoneLaunchFragmentViewModelImpl$storeFrontSheets$1(PhoneLaunchFragmentViewModelImpl phoneLaunchFragmentViewModelImpl, Continuation<? super PhoneLaunchFragmentViewModelImpl$storeFrontSheets$1> continuation) {
        super(3, continuation);
        this.this$0 = phoneLaunchFragmentViewModelImpl;
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final Object invoke2(TripsReviewCollectionQuery.TripsReviewCollection tripsReviewCollection, EGResult<ChatbotConfigQuery.ChatbotConfig> eGResult, Continuation<? super List<StorefrontSheetItem>> continuation) {
        PhoneLaunchFragmentViewModelImpl$storeFrontSheets$1 phoneLaunchFragmentViewModelImpl$storeFrontSheets$1 = new PhoneLaunchFragmentViewModelImpl$storeFrontSheets$1(this.this$0, continuation);
        phoneLaunchFragmentViewModelImpl$storeFrontSheets$1.L$0 = tripsReviewCollection;
        phoneLaunchFragmentViewModelImpl$storeFrontSheets$1.L$1 = eGResult;
        return phoneLaunchFragmentViewModelImpl$storeFrontSheets$1.invokeSuspend(Unit.f159932a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        TripsReviewCollectionQuery.ReviewsSheet reviewsSheet;
        ReviewCollectionSheet reviewCollectionSheet;
        C23268a.m68194g();
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.m122984b(obj);
        TripsReviewCollectionQuery.TripsReviewCollection tripsReviewCollection = (TripsReviewCollectionQuery.TripsReviewCollection) this.L$0;
        EGResult eGResult = (EGResult) this.L$1;
        ArrayList arrayList = new ArrayList();
        if (eGResult != null && eGResult.isLoadingAndEmpty()) {
            arrayList.add(LoadingSheet.INSTANCE);
        }
        if (tripsReviewCollection != null && (reviewsSheet = tripsReviewCollection.getReviewsSheet()) != null && (reviewCollectionSheet = reviewsSheet.getReviewCollectionSheet()) != null) {
            Boxing.m123669a(arrayList.add(new LatestTripReviewCollectionSheet(reviewCollectionSheet, this.this$0.reviewSheetController.getDrawerState())));
        }
        return arrayList;
    }

    @Override // kotlin.jvm.functions.Function3
    public /* bridge */ /* synthetic */ Object invoke(TripsReviewCollectionQuery.TripsReviewCollection tripsReviewCollection, EGResult<? extends ChatbotConfigQuery.ChatbotConfig> eGResult, Continuation<? super List<StorefrontSheetItem>> continuation) {
        return invoke2(tripsReviewCollection, (EGResult<ChatbotConfigQuery.ChatbotConfig>) eGResult, continuation);
    }
}
