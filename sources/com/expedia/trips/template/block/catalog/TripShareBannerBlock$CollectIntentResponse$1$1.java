package com.expedia.trips.template.block.catalog;

import android.content.Context;
import android.content.Intent;
import aw3.InterfaceC5604i;
import aw3.InterfaceC5606j;
import com.expedia.android.trips.C9867R;
import com.expedia.bookings.androidcommon.socialshare.ShareBannerViewModel;
import com.expedia.bookings.utils.Constants;
import com.expedia.trips.template.block.catalog.TripShareBannerBlock;
import du3.C23268a;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import xv3.InterfaceC84103o0;

/* compiled from: TripShareBannerBlock.kt */
@Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
@DebugMetadata(m123674c = "com.expedia.trips.template.block.catalog.TripShareBannerBlock$CollectIntentResponse$1$1", m123675f = "TripShareBannerBlock.kt", m123676l = {137}, m123677m = "invokeSuspend")
/* loaded from: classes6.dex */
public final class TripShareBannerBlock$CollectIntentResponse$1$1 extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {
    final /* synthetic */ Context $context;
    final /* synthetic */ TripShareBannerBlock.TripShareBannerBlockVM $viewModel;
    private /* synthetic */ Object L$0;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TripShareBannerBlock$CollectIntentResponse$1$1(TripShareBannerBlock.TripShareBannerBlockVM tripShareBannerBlockVM, Context context, Continuation<? super TripShareBannerBlock$CollectIntentResponse$1$1> continuation) {
        super(2, continuation);
        this.$viewModel = tripShareBannerBlockVM;
        this.$context = context;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        TripShareBannerBlock$CollectIntentResponse$1$1 tripShareBannerBlock$CollectIntentResponse$1$1 = new TripShareBannerBlock$CollectIntentResponse$1$1(this.$viewModel, this.$context, continuation);
        tripShareBannerBlock$CollectIntentResponse$1$1.L$0 = obj;
        return tripShareBannerBlock$CollectIntentResponse$1$1;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object objM68194g = C23268a.m68194g();
        int i14 = this.label;
        if (i14 == 0) {
            ResultKt.m122984b(obj);
            final InterfaceC84103o0 interfaceC84103o0 = (InterfaceC84103o0) this.L$0;
            InterfaceC5604i<Intent> interfaceC5604iCollectIntentResponse = this.$viewModel.collectIntentResponse(this.$context, Constants.TRIP_OVERVIEW_SCREENSHOT_SHARING_BANNER);
            final TripShareBannerBlock.TripShareBannerBlockVM tripShareBannerBlockVM = this.$viewModel;
            final Context context = this.$context;
            InterfaceC5606j<? super Intent> interfaceC5606j = new InterfaceC5606j() { // from class: com.expedia.trips.template.block.catalog.TripShareBannerBlock$CollectIntentResponse$1$1.1
                @Override // aw3.InterfaceC5606j
                public /* bridge */ /* synthetic */ Object emit(Object obj2, Continuation continuation) {
                    return emit((Intent) obj2, (Continuation<? super Unit>) continuation);
                }

                public final Object emit(Intent intent, Continuation<? super Unit> continuation) {
                    if (intent != null) {
                        TripShareBannerBlock.TripShareBannerBlockVM tripShareBannerBlockVM2 = tripShareBannerBlockVM;
                        Context context2 = context;
                        tripShareBannerBlockVM2.setIntent(intent);
                        if (tripShareBannerBlockVM2.getShouldShowJustIntent()) {
                            context2.startActivity(intent);
                        } else if (tripShareBannerBlockVM2.getShouldShowShareBanner()) {
                            tripShareBannerBlockVM2.getShareBannerProvider().getShareBannerViewModel().setShowValue(true);
                            ShareBannerViewModel.DefaultImpls.trackImpressionEvent$default(tripShareBannerBlockVM2.getShareBannerProvider().getShareBannerViewModel(), "TO", null, null, 6, null);
                        }
                    } else {
                        Context context3 = context;
                        TripShareBannerBlock.TripShareBannerBlockVM tripShareBannerBlockVM3 = tripShareBannerBlockVM;
                        String string = context3 != null ? context3.getString(C9867R.string.sdui_snackbar_error_default) : null;
                        if (string == null) {
                            string = "";
                        }
                        tripShareBannerBlockVM3.showInfoSnackBar(string, context3);
                    }
                    return Unit.f159932a;
                }
            };
            this.label = 1;
            if (interfaceC5604iCollectIntentResponse.collect(interfaceC5606j, this) == objM68194g) {
                return objM68194g;
            }
        } else {
            if (i14 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m122984b(obj);
        }
        return Unit.f159932a;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
        return ((TripShareBannerBlock$CollectIntentResponse$1$1) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
    }
}
