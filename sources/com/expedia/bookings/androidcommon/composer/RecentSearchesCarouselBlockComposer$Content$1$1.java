package com.expedia.bookings.androidcommon.composer;

import com.expedia.bookings.androidcommon.action.TemplateComponentAdaptexAttemptAction;
import com.expedia.bookings.androidcommon.uilistitem.RecentSearchCarouselItem;
import com.expedia.bookings.data.sdui.trips.SDUITripsRecentSearchesSuccess;
import du3.C23268a;
import kotlin.InterfaceC53426d3;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import xv3.InterfaceC84103o0;

/* compiled from: RecentSearchesCarouselBlockComposer.kt */
@Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
@DebugMetadata(m123674c = "com.expedia.bookings.androidcommon.composer.RecentSearchesCarouselBlockComposer$Content$1$1", m123675f = "RecentSearchesCarouselBlockComposer.kt", m123676l = {}, m123677m = "invokeSuspend")
/* loaded from: classes3.dex */
public final class RecentSearchesCarouselBlockComposer$Content$1$1 extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {
    final /* synthetic */ RecentSearchCarouselItem $block;
    final /* synthetic */ InterfaceC53426d3<Function1<Object, Unit>> $rememberedOnAction$delegate;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public RecentSearchesCarouselBlockComposer$Content$1$1(RecentSearchCarouselItem recentSearchCarouselItem, InterfaceC53426d3<? extends Function1<Object, Unit>> interfaceC53426d3, Continuation<? super RecentSearchesCarouselBlockComposer$Content$1$1> continuation) {
        super(2, continuation);
        this.$block = recentSearchCarouselItem;
        this.$rememberedOnAction$delegate = interfaceC53426d3;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new RecentSearchesCarouselBlockComposer$Content$1$1(this.$block, this.$rememberedOnAction$delegate, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        String templateComponentId;
        C23268a.m68194g();
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.m122984b(obj);
        if (!this.$block.getIsLoading() && (templateComponentId = this.$block.getTemplateComponentId()) != null && templateComponentId.length() != 0) {
            RecentSearchesCarouselBlockComposer.Content$lambda$0(this.$rememberedOnAction$delegate).invoke(new TemplateComponentAdaptexAttemptAction(this.$block.getTemplateComponentId(), this.$block.getData() instanceof SDUITripsRecentSearchesSuccess));
        }
        return Unit.f159932a;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
        return ((RecentSearchesCarouselBlockComposer$Content$1$1) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
    }
}
