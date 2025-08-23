package com.expedia.hotels.infosite.details;

import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import aw3.InterfaceC5605i0;
import aw3.InterfaceC5606j;
import com.expedia.bookings.androidcommon.socialshare.StateShareParams;
import du3.C23268a;
import kotlin.KotlinNothingValueException;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import xv3.InterfaceC84103o0;

/* compiled from: HotelDetailView.kt */
@Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
@DebugMetadata(m123674c = "com.expedia.hotels.infosite.details.HotelDetailView$viewmodel$2$17", m123675f = "HotelDetailView.kt", m123676l = {349}, m123677m = "invokeSuspend")
/* loaded from: classes5.dex */
public final class HotelDetailView$viewmodel$2$17 extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {
    final /* synthetic */ Context $context;
    final /* synthetic */ BaseHotelDetailViewModel $vm;
    int label;
    final /* synthetic */ HotelDetailView this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public HotelDetailView$viewmodel$2$17(BaseHotelDetailViewModel baseHotelDetailViewModel, HotelDetailView hotelDetailView, Context context, Continuation<? super HotelDetailView$viewmodel$2$17> continuation) {
        super(2, continuation);
        this.$vm = baseHotelDetailViewModel;
        this.this$0 = hotelDetailView;
        this.$context = context;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new HotelDetailView$viewmodel$2$17(this.$vm, this.this$0, this.$context, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object objM68194g = C23268a.m68194g();
        int i14 = this.label;
        if (i14 == 0) {
            ResultKt.m122984b(obj);
            InterfaceC5605i0<StateShareParams> shareState = this.$vm.getGrowthMobileProvider().getShareState();
            final BaseHotelDetailViewModel baseHotelDetailViewModel = this.$vm;
            final HotelDetailView hotelDetailView = this.this$0;
            final Context context = this.$context;
            InterfaceC5606j<? super StateShareParams> interfaceC5606j = new InterfaceC5606j() { // from class: com.expedia.hotels.infosite.details.HotelDetailView$viewmodel$2$17.1
                @Override // aw3.InterfaceC5606j
                public /* bridge */ /* synthetic */ Object emit(Object obj2, Continuation continuation) {
                    return emit((StateShareParams) obj2, (Continuation<? super Unit>) continuation);
                }

                public final Object emit(StateShareParams stateShareParams, Continuation<? super Unit> continuation) {
                    if (stateShareParams.getShareParams() != null) {
                        Uri uri = stateShareParams.getUri();
                        Intent shareIntentToShareScreenshotWithText = uri != null ? baseHotelDetailViewModel.getShareScreenshot().getShareIntentToShareScreenshotWithText(stateShareParams.getShareParams(), uri) : null;
                        if (baseHotelDetailViewModel.getHotelPDPBannerHelper().showBannerTopOrBottom()) {
                            hotelDetailView.showBannerTopOrBottom(stateShareParams.getShareParams());
                        } else {
                            context.startActivity(shareIntentToShareScreenshotWithText);
                        }
                    } else {
                        Exception error = stateShareParams.getError();
                        String message = error != null ? error.getMessage() : null;
                        if (message == null || message.length() == 0) {
                            baseHotelDetailViewModel.logError("Can not share hotel details screenshot");
                        } else {
                            baseHotelDetailViewModel.logError("Can not share hotel details screenshot, details: " + stateShareParams.getError());
                        }
                    }
                    return Unit.f159932a;
                }
            };
            this.label = 1;
            if (shareState.collect(interfaceC5606j, this) == objM68194g) {
                return objM68194g;
            }
        } else {
            if (i14 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m122984b(obj);
        }
        throw new KotlinNothingValueException();
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
        return ((HotelDetailView$viewmodel$2$17) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
    }
}
