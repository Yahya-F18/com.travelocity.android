package com.expedia.bookings.androidcommon.composer;

import com.expedia.bookings.androidcommon.uilistitem.RecentlyViewedPropertiesV2Item;
import kotlin.InterfaceC53426d3;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import xv3.InterfaceC84103o0;

/* compiled from: RecentlyViewedV2BlockComposer.kt */
@Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
@DebugMetadata(m123674c = "com.expedia.bookings.androidcommon.composer.RecentlyViewedV2BlockComposer$Content$1$1", m123675f = "RecentlyViewedV2BlockComposer.kt", m123676l = {}, m123677m = "invokeSuspend")
/* loaded from: classes3.dex */
public final class RecentlyViewedV2BlockComposer$Content$1$1 extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {
    final /* synthetic */ RecentlyViewedPropertiesV2Item $block;
    final /* synthetic */ InterfaceC53426d3<Function1<Object, Unit>> $rememberedOnAction$delegate;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public RecentlyViewedV2BlockComposer$Content$1$1(RecentlyViewedPropertiesV2Item recentlyViewedPropertiesV2Item, InterfaceC53426d3<? extends Function1<Object, Unit>> interfaceC53426d3, Continuation<? super RecentlyViewedV2BlockComposer$Content$1$1> continuation) {
        super(2, continuation);
        this.$block = recentlyViewedPropertiesV2Item;
        this.$rememberedOnAction$delegate = interfaceC53426d3;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new RecentlyViewedV2BlockComposer$Content$1$1(this.$block, this.$rememberedOnAction$delegate, continuation);
    }

    /* JADX WARN: Removed duplicated region for block: B:27:0x0068  */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r4) {
        /*
            r3 = this;
            du3.C23268a.m68194g()
            int r0 = r3.label
            if (r0 != 0) goto L72
            kotlin.ResultKt.m122984b(r4)
            com.expedia.bookings.androidcommon.uilistitem.RecentlyViewedPropertiesV2Item r4 = r3.$block
            boolean r4 = r4.getIsLoading()
            if (r4 != 0) goto L6f
            com.expedia.bookings.androidcommon.uilistitem.RecentlyViewedPropertiesV2Item r4 = r3.$block
            java.lang.String r4 = r4.getTemplateComponentId()
            if (r4 == 0) goto L6f
            int r4 = r4.length()
            if (r4 != 0) goto L21
            goto L6f
        L21:
            n0.d3<kotlin.jvm.functions.Function1<java.lang.Object, kotlin.Unit>> r4 = r3.$rememberedOnAction$delegate
            kotlin.jvm.functions.Function1 r4 = com.expedia.bookings.androidcommon.composer.RecentlyViewedV2BlockComposer.access$Content$lambda$0(r4)
            com.expedia.bookings.androidcommon.action.TemplateComponentAdaptexAttemptAction r0 = new com.expedia.bookings.androidcommon.action.TemplateComponentAdaptexAttemptAction
            com.expedia.bookings.androidcommon.uilistitem.RecentlyViewedPropertiesV2Item r1 = r3.$block
            java.lang.String r1 = r1.getTemplateComponentId()
            com.expedia.bookings.androidcommon.uilistitem.RecentlyViewedPropertiesV2Item r2 = r3.$block
            uz2.d r2 = r2.getData()
            boolean r2 = r2 instanceof uz2.AbstractC76863d.Success
            if (r2 == 0) goto L68
            com.expedia.bookings.androidcommon.uilistitem.RecentlyViewedPropertiesV2Item r3 = r3.$block
            uz2.d r3 = r3.getData()
            uz2.d$c r3 = (uz2.AbstractC76863d.Success) r3
            java.lang.Object r3 = r3.mo240752a()
            fo.c$b r3 = (fo.DiscoveryRecentActivityModuleQuery.Data) r3
            if (r3 == 0) goto L5a
            fo.c$c r3 = r3.getRecentActivitiesModule()
            if (r3 == 0) goto L5a
            jo.y5 r3 = r3.getDiscoveryItemsGroup()
            if (r3 == 0) goto L5a
            java.util.List r3 = r3.m112619c()
            goto L5b
        L5a:
            r3 = 0
        L5b:
            java.util.Collection r3 = (java.util.Collection) r3
            if (r3 == 0) goto L68
            boolean r3 = r3.isEmpty()
            if (r3 == 0) goto L66
            goto L68
        L66:
            r3 = 1
            goto L69
        L68:
            r3 = 0
        L69:
            r0.<init>(r1, r3)
            r4.invoke(r0)
        L6f:
            kotlin.Unit r3 = kotlin.Unit.f159932a
            return r3
        L72:
            java.lang.IllegalStateException r3 = new java.lang.IllegalStateException
            java.lang.String r4 = "call to 'resume' before 'invoke' with coroutine"
            r3.<init>(r4)
            throw r3
        */
        throw new UnsupportedOperationException("Method not decompiled: com.expedia.bookings.androidcommon.composer.RecentlyViewedV2BlockComposer$Content$1$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
        return ((RecentlyViewedV2BlockComposer$Content$1$1) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
    }
}
