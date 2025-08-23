package com.expedia.bookings.launch;

import com.expedia.bookings.androidcommon.uilistitem.MojoItem;
import du3.C23268a;
import java.util.List;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function13;

/* compiled from: PhoneLaunchFragmentViewModel.kt */
@Metadata(m122959d1 = {"\u0000\u0018\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010 \n\u0002\b\u0005\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0005\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u00032\u0006\u0010\u0007\u001a\u00020\u00032\u0006\u0010\b\u001a\u00020\u00032\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00030\n2\u0006\u0010\u000b\u001a\u00020\u00032\u0006\u0010\f\u001a\u00020\u00032\u0006\u0010\r\u001a\u00020\u00032\u0006\u0010\u000e\u001a\u00020\u00032\u0006\u0010\u000f\u001a\u00020\u0003H\n"}, m122960d2 = {"<anonymous>", "Lcom/expedia/bookings/launch/MojoCollection;", "mojoNextUpcomingAndTripsData", "Lcom/expedia/bookings/androidcommon/uilistitem/MojoItem;", "mojoSavedTripsData", "mojoMerchHeroData", "mojoSlimBrandMessagingData", "mojoMerchTilesData", "mojoSnowflakeData", "mojoRecentSearches", "", "mojoRTBData", "mojoPromotionsData", "mojoDealsBannerData", "mojoSavingFootnotesData", "merchHeroAerofoilData"}, m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
@DebugMetadata(m123674c = "com.expedia.bookings.launch.PhoneLaunchFragmentViewModelImpl$mojoCollectionState$1", m123675f = "PhoneLaunchFragmentViewModel.kt", m123676l = {}, m123677m = "invokeSuspend")
/* loaded from: classes4.dex */
public final class PhoneLaunchFragmentViewModelImpl$mojoCollectionState$1 extends SuspendLambda implements Function13<MojoItem, MojoItem, MojoItem, MojoItem, MojoItem, MojoItem, List<? extends MojoItem>, MojoItem, MojoItem, MojoItem, MojoItem, MojoItem, Continuation<? super MojoCollection>, Object> {
    /* synthetic */ Object L$0;
    /* synthetic */ Object L$1;
    /* synthetic */ Object L$10;
    /* synthetic */ Object L$11;
    /* synthetic */ Object L$2;
    /* synthetic */ Object L$3;
    /* synthetic */ Object L$4;
    /* synthetic */ Object L$5;
    /* synthetic */ Object L$6;
    /* synthetic */ Object L$7;
    /* synthetic */ Object L$8;
    /* synthetic */ Object L$9;
    int label;

    public PhoneLaunchFragmentViewModelImpl$mojoCollectionState$1(Continuation<? super PhoneLaunchFragmentViewModelImpl$mojoCollectionState$1> continuation) {
        super(13, continuation);
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final Object invoke2(MojoItem mojoItem, MojoItem mojoItem2, MojoItem mojoItem3, MojoItem mojoItem4, MojoItem mojoItem5, MojoItem mojoItem6, List<MojoItem> list, MojoItem mojoItem7, MojoItem mojoItem8, MojoItem mojoItem9, MojoItem mojoItem10, MojoItem mojoItem11, Continuation<? super MojoCollection> continuation) {
        PhoneLaunchFragmentViewModelImpl$mojoCollectionState$1 phoneLaunchFragmentViewModelImpl$mojoCollectionState$1 = new PhoneLaunchFragmentViewModelImpl$mojoCollectionState$1(continuation);
        phoneLaunchFragmentViewModelImpl$mojoCollectionState$1.L$0 = mojoItem;
        phoneLaunchFragmentViewModelImpl$mojoCollectionState$1.L$1 = mojoItem2;
        phoneLaunchFragmentViewModelImpl$mojoCollectionState$1.L$2 = mojoItem3;
        phoneLaunchFragmentViewModelImpl$mojoCollectionState$1.L$3 = mojoItem4;
        phoneLaunchFragmentViewModelImpl$mojoCollectionState$1.L$4 = mojoItem5;
        phoneLaunchFragmentViewModelImpl$mojoCollectionState$1.L$5 = mojoItem6;
        phoneLaunchFragmentViewModelImpl$mojoCollectionState$1.L$6 = list;
        phoneLaunchFragmentViewModelImpl$mojoCollectionState$1.L$7 = mojoItem7;
        phoneLaunchFragmentViewModelImpl$mojoCollectionState$1.L$8 = mojoItem8;
        phoneLaunchFragmentViewModelImpl$mojoCollectionState$1.L$9 = mojoItem9;
        phoneLaunchFragmentViewModelImpl$mojoCollectionState$1.L$10 = mojoItem10;
        phoneLaunchFragmentViewModelImpl$mojoCollectionState$1.L$11 = mojoItem11;
        return phoneLaunchFragmentViewModelImpl$mojoCollectionState$1.invokeSuspend(Unit.f159932a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        C23268a.m68194g();
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.m122984b(obj);
        return new MojoCollection((MojoItem) this.L$0, (MojoItem) this.L$1, (MojoItem) this.L$2, (MojoItem) this.L$3, (MojoItem) this.L$4, (MojoItem) this.L$5, (List) this.L$6, (MojoItem) this.L$7, (MojoItem) this.L$8, (MojoItem) this.L$9, (MojoItem) this.L$10, (MojoItem) this.L$11);
    }

    @Override // kotlin.jvm.functions.Function13
    public /* bridge */ /* synthetic */ Object invoke(MojoItem mojoItem, MojoItem mojoItem2, MojoItem mojoItem3, MojoItem mojoItem4, MojoItem mojoItem5, MojoItem mojoItem6, List<? extends MojoItem> list, MojoItem mojoItem7, MojoItem mojoItem8, MojoItem mojoItem9, MojoItem mojoItem10, MojoItem mojoItem11, Continuation<? super MojoCollection> continuation) {
        return invoke2(mojoItem, mojoItem2, mojoItem3, mojoItem4, mojoItem5, mojoItem6, (List<MojoItem>) list, mojoItem7, mojoItem8, mojoItem9, mojoItem10, mojoItem11, continuation);
    }
}
