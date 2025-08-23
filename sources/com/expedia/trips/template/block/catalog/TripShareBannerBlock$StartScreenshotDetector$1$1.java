package com.expedia.trips.template.block.catalog;

import android.content.ContentResolver;
import android.content.Context;
import android.net.Uri;
import aw3.InterfaceC5604i;
import aw3.InterfaceC5606j;
import com.expedia.bookings.androidcommon.socialshare.data.GrowthConstants;
import com.expedia.trips.template.block.catalog.TripShareBannerBlock;
import du3.C23268a;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import xv3.InterfaceC84103o0;

/* compiled from: TripShareBannerBlock.kt */
@Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
@DebugMetadata(m123674c = "com.expedia.trips.template.block.catalog.TripShareBannerBlock$StartScreenshotDetector$1$1", m123675f = "TripShareBannerBlock.kt", m123676l = {116}, m123677m = "invokeSuspend")
/* loaded from: classes6.dex */
public final class TripShareBannerBlock$StartScreenshotDetector$1$1 extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {
    final /* synthetic */ Context $context;
    final /* synthetic */ String $tripId;
    final /* synthetic */ TripShareBannerBlock.TripShareBannerBlockVM $viewModel;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TripShareBannerBlock$StartScreenshotDetector$1$1(TripShareBannerBlock.TripShareBannerBlockVM tripShareBannerBlockVM, Context context, String str, Continuation<? super TripShareBannerBlock$StartScreenshotDetector$1$1> continuation) {
        super(2, continuation);
        this.$viewModel = tripShareBannerBlockVM;
        this.$context = context;
        this.$tripId = str;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new TripShareBannerBlock$StartScreenshotDetector$1$1(this.$viewModel, this.$context, this.$tripId, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object objM68194g = C23268a.m68194g();
        int i14 = this.label;
        if (i14 == 0) {
            ResultKt.m122984b(obj);
            TripShareBannerBlock.TripShareBannerBlockVM tripShareBannerBlockVM = this.$viewModel;
            ContentResolver contentResolver = this.$context.getContentResolver();
            Intrinsics.checkNotNullExpressionValue(contentResolver, "getContentResolver(...)");
            InterfaceC5604i<Uri> interfaceC5604iDetectScreenshot = tripShareBannerBlockVM.detectScreenshot(contentResolver);
            final TripShareBannerBlock.TripShareBannerBlockVM tripShareBannerBlockVM2 = this.$viewModel;
            final String str = this.$tripId;
            InterfaceC5606j<? super Uri> interfaceC5606j = new InterfaceC5606j() { // from class: com.expedia.trips.template.block.catalog.TripShareBannerBlock$StartScreenshotDetector$1$1.1
                @Override // aw3.InterfaceC5606j
                public /* bridge */ /* synthetic */ Object emit(Object obj2, Continuation continuation) {
                    return emit((Uri) obj2, (Continuation<? super Unit>) continuation);
                }

                public final Object emit(Uri uri, Continuation<? super Unit> continuation) {
                    Object objCallCreateTripInviteService;
                    return (uri == null || (objCallCreateTripInviteService = tripShareBannerBlockVM2.callCreateTripInviteService(str, "TO", GrowthConstants.PAGE_NAME_TRIPS_OVERVIEW_SCREENSHOT_SHARING, continuation)) != C23268a.m68194g()) ? Unit.f159932a : objCallCreateTripInviteService;
                }
            };
            this.label = 1;
            if (interfaceC5604iDetectScreenshot.collect(interfaceC5606j, this) == objM68194g) {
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
        return ((TripShareBannerBlock$StartScreenshotDetector$1$1) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
    }
}
