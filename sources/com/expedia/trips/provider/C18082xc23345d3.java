package com.expedia.trips.provider;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* compiled from: TripsTemplateLoadingStateProvider.kt */
@Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: com.expedia.trips.provider.TripsTemplateLoadingStateProviderKt$TripsTemplateLoadingState$5$refreshState$1$1 */
/* loaded from: classes6.dex */
public /* synthetic */ class C18082xc23345d3 extends FunctionReferenceImpl implements Function0<Unit> {
    public C18082xc23345d3(Object obj) {
        super(0, obj, TripsTemplateLoadingStateProviderViewModel.class, "refresh", "refresh()V", 0);
    }

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Unit invoke() {
        invoke2();
        return Unit.f159932a;
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2() {
        ((TripsTemplateLoadingStateProviderViewModel) this.receiver).refresh();
    }
}
