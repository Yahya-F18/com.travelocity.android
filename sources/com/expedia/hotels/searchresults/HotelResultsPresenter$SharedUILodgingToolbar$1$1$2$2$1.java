package com.expedia.hotels.searchresults;

import com.expedia.hotels.searchresults.helpers.TripsIconAnimationState;
import kotlin.C76878a;
import kotlin.C76926m;
import kotlin.InterfaceC53449i1;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import xv3.InterfaceC84103o0;

/* compiled from: HotelResultsPresenter.kt */
@Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
@DebugMetadata(m123674c = "com.expedia.hotels.searchresults.HotelResultsPresenter$SharedUILodgingToolbar$1$1$2$2$1", m123675f = "HotelResultsPresenter.kt", m123676l = {1840, 1850}, m123677m = "invokeSuspend")
/* loaded from: classes5.dex */
public final class HotelResultsPresenter$SharedUILodgingToolbar$1$1$2$2$1 extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {
    final /* synthetic */ C76878a<Float, C76926m> $favoriteIconAlphaAnimatable;
    final /* synthetic */ C76878a<Float, C76926m> $favoriteIconScaleAnimatable;
    final /* synthetic */ C76878a<Float, C76926m> $favoriteIconTranslationAnimatable;
    final /* synthetic */ InterfaceC53449i1<TripsIconAnimationState> $tripsIconAnimationState$delegate;
    final /* synthetic */ C76878a<Float, C76926m> $tripsIconRotationAnimatable;
    final /* synthetic */ C76878a<Float, C76926m> $tripsIconScaleAnimatable;
    int label;
    final /* synthetic */ HotelResultsPresenter this$0;

    /* compiled from: HotelResultsPresenter.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[TripsIconAnimationState.values().length];
            try {
                iArr[TripsIconAnimationState.RING_VARIANT_INITIATED.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[TripsIconAnimationState.HEART_VARIANT_INITIATED.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public HotelResultsPresenter$SharedUILodgingToolbar$1$1$2$2$1(C76878a<Float, C76926m> c76878a, C76878a<Float, C76926m> c76878a2, C76878a<Float, C76926m> c76878a3, C76878a<Float, C76926m> c76878a4, C76878a<Float, C76926m> c76878a5, InterfaceC53449i1<TripsIconAnimationState> interfaceC53449i1, HotelResultsPresenter hotelResultsPresenter, Continuation<? super HotelResultsPresenter$SharedUILodgingToolbar$1$1$2$2$1> continuation) {
        super(2, continuation);
        this.$tripsIconRotationAnimatable = c76878a;
        this.$tripsIconScaleAnimatable = c76878a2;
        this.$favoriteIconTranslationAnimatable = c76878a3;
        this.$favoriteIconScaleAnimatable = c76878a4;
        this.$favoriteIconAlphaAnimatable = c76878a5;
        this.$tripsIconAnimationState$delegate = interfaceC53449i1;
        this.this$0 = hotelResultsPresenter;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit invokeSuspend$lambda$0(HotelResultsPresenter hotelResultsPresenter, InterfaceC53449i1 interfaceC53449i1) {
        interfaceC53449i1.setValue(hotelResultsPresenter.getCompletedTripsAnimationState$hotels_release());
        return Unit.f159932a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit invokeSuspend$lambda$1(HotelResultsPresenter hotelResultsPresenter, InterfaceC53449i1 interfaceC53449i1) {
        interfaceC53449i1.setValue(hotelResultsPresenter.getCompletedTripsAnimationState$hotels_release());
        return Unit.f159932a;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new HotelResultsPresenter$SharedUILodgingToolbar$1$1$2$2$1(this.$tripsIconRotationAnimatable, this.$tripsIconScaleAnimatable, this.$favoriteIconTranslationAnimatable, this.$favoriteIconScaleAnimatable, this.$favoriteIconAlphaAnimatable, this.$tripsIconAnimationState$delegate, this.this$0, continuation);
    }

    /* JADX WARN: Code restructure failed: missing block: B:14:0x0048, code lost:
    
        if (com.expedia.hotels.searchresults.helpers.TripsIconAnimationUtilKt.startTripIconHeartAnimation(r4, r5, r6, r7, r8, r10) == r0) goto L18;
     */
    /* JADX WARN: Code restructure failed: missing block: B:17:0x005f, code lost:
    
        if (com.expedia.hotels.searchresults.helpers.TripsIconAnimationUtilKt.startTripIconRingAnimation(r10, r11, r4, r10) == r0) goto L18;
     */
    /* JADX WARN: Code restructure failed: missing block: B:18:0x0061, code lost:
    
        return r0;
     */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r11) {
        /*
            r10 = this;
            java.lang.Object r0 = du3.C23268a.m68194g()
            int r1 = r10.label
            r2 = 2
            r3 = 1
            if (r1 == 0) goto L1a
            if (r1 == r3) goto Le
            if (r1 != r2) goto L12
        Le:
            kotlin.ResultKt.m122984b(r11)
            goto L62
        L12:
            java.lang.IllegalStateException r10 = new java.lang.IllegalStateException
            java.lang.String r11 = "call to 'resume' before 'invoke' with coroutine"
            r10.<init>(r11)
            throw r10
        L1a:
            kotlin.ResultKt.m122984b(r11)
            n0.i1<com.expedia.hotels.searchresults.helpers.TripsIconAnimationState> r11 = r10.$tripsIconAnimationState$delegate
            com.expedia.hotels.searchresults.helpers.TripsIconAnimationState r11 = com.expedia.hotels.searchresults.HotelResultsPresenter$SharedUILodgingToolbar$1.access$invoke$lambda$11$lambda$1(r11)
            int[] r1 = com.expedia.hotels.searchresults.HotelResultsPresenter$SharedUILodgingToolbar$1$1$2$2$1.WhenMappings.$EnumSwitchMapping$0
            int r11 = r11.ordinal()
            r11 = r1[r11]
            if (r11 == r3) goto L4b
            if (r11 == r2) goto L30
            goto L62
        L30:
            v.a<java.lang.Float, v.m> r4 = r10.$favoriteIconTranslationAnimatable
            v.a<java.lang.Float, v.m> r5 = r10.$favoriteIconScaleAnimatable
            v.a<java.lang.Float, v.m> r6 = r10.$favoriteIconAlphaAnimatable
            v.a<java.lang.Float, v.m> r7 = r10.$tripsIconScaleAnimatable
            com.expedia.hotels.searchresults.HotelResultsPresenter r11 = r10.this$0
            n0.i1<com.expedia.hotels.searchresults.helpers.TripsIconAnimationState> r1 = r10.$tripsIconAnimationState$delegate
            com.expedia.hotels.searchresults.l1 r8 = new com.expedia.hotels.searchresults.l1
            r8.<init>()
            r10.label = r2
            r9 = r10
            java.lang.Object r10 = com.expedia.hotels.searchresults.helpers.TripsIconAnimationUtilKt.startTripIconHeartAnimation(r4, r5, r6, r7, r8, r9)
            if (r10 != r0) goto L62
            goto L61
        L4b:
            r9 = r10
            v.a<java.lang.Float, v.m> r10 = r9.$tripsIconRotationAnimatable
            v.a<java.lang.Float, v.m> r11 = r9.$tripsIconScaleAnimatable
            com.expedia.hotels.searchresults.HotelResultsPresenter r1 = r9.this$0
            n0.i1<com.expedia.hotels.searchresults.helpers.TripsIconAnimationState> r2 = r9.$tripsIconAnimationState$delegate
            com.expedia.hotels.searchresults.k1 r4 = new com.expedia.hotels.searchresults.k1
            r4.<init>()
            r9.label = r3
            java.lang.Object r10 = com.expedia.hotels.searchresults.helpers.TripsIconAnimationUtilKt.startTripIconRingAnimation(r10, r11, r4, r9)
            if (r10 != r0) goto L62
        L61:
            return r0
        L62:
            kotlin.Unit r10 = kotlin.Unit.f159932a
            return r10
        */
        throw new UnsupportedOperationException("Method not decompiled: com.expedia.hotels.searchresults.HotelResultsPresenter$SharedUILodgingToolbar$1$1$2$2$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
        return ((HotelResultsPresenter$SharedUILodgingToolbar$1$1$2$2$1) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
    }
}
