package com.expedia.bookings.launch;

import com.expedia.bookings.androidcommon.uilistitem.DestinationTravelGuideItem;
import com.expedia.bookings.androidcommon.uilistitem.DestinationTravelShopItem;
import du3.C23268a;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function3;

/* compiled from: PhoneLaunchFragmentViewModel.kt */
@Metadata(m122959d1 = {"\u0000\u0012\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u00012\b\u0010\u0002\u001a\u0004\u0018\u00010\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005H\n"}, m122960d2 = {"<anonymous>", "Lcom/expedia/bookings/launch/DestinationDiscoveryModules;", "destinationTravelGuideItem", "Lcom/expedia/bookings/androidcommon/uilistitem/DestinationTravelGuideItem;", "destinationCollectionsTravelSop", "Lcom/expedia/bookings/androidcommon/uilistitem/DestinationTravelShopItem;"}, m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
@DebugMetadata(m123674c = "com.expedia.bookings.launch.PhoneLaunchFragmentViewModelImpl$destinationDiscoveryState$1", m123675f = "PhoneLaunchFragmentViewModel.kt", m123676l = {}, m123677m = "invokeSuspend")
/* loaded from: classes4.dex */
public final class PhoneLaunchFragmentViewModelImpl$destinationDiscoveryState$1 extends SuspendLambda implements Function3<DestinationTravelGuideItem, DestinationTravelShopItem, Continuation<? super DestinationDiscoveryModules>, Object> {
    /* synthetic */ Object L$0;
    /* synthetic */ Object L$1;
    int label;

    public PhoneLaunchFragmentViewModelImpl$destinationDiscoveryState$1(Continuation<? super PhoneLaunchFragmentViewModelImpl$destinationDiscoveryState$1> continuation) {
        super(3, continuation);
    }

    @Override // kotlin.jvm.functions.Function3
    public final Object invoke(DestinationTravelGuideItem destinationTravelGuideItem, DestinationTravelShopItem destinationTravelShopItem, Continuation<? super DestinationDiscoveryModules> continuation) {
        PhoneLaunchFragmentViewModelImpl$destinationDiscoveryState$1 phoneLaunchFragmentViewModelImpl$destinationDiscoveryState$1 = new PhoneLaunchFragmentViewModelImpl$destinationDiscoveryState$1(continuation);
        phoneLaunchFragmentViewModelImpl$destinationDiscoveryState$1.L$0 = destinationTravelGuideItem;
        phoneLaunchFragmentViewModelImpl$destinationDiscoveryState$1.L$1 = destinationTravelShopItem;
        return phoneLaunchFragmentViewModelImpl$destinationDiscoveryState$1.invokeSuspend(Unit.f159932a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        C23268a.m68194g();
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.m122984b(obj);
        return new DestinationDiscoveryModules((DestinationTravelGuideItem) this.L$0, (DestinationTravelShopItem) this.L$1);
    }
}
