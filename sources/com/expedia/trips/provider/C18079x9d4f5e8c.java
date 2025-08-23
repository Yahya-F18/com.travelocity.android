package com.expedia.trips.provider;

import com.expedia.bookings.data.template.TemplateComponent;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: TripsTemplateLoadingStateProvider.kt */
@Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: com.expedia.trips.provider.TripsTemplateLoadingStateProviderKt$TripsTemplateLoadingState$3$1 */
/* loaded from: classes6.dex */
public /* synthetic */ class C18079x9d4f5e8c extends FunctionReferenceImpl implements Function2<String, TemplateComponent, Unit> {
    public C18079x9d4f5e8c(Object obj) {
        super(2, obj, TripsTemplateLoadingStateProviderViewModel.class, "onLoadingComplete", "onLoadingComplete(Ljava/lang/String;Lcom/expedia/bookings/data/template/TemplateComponent;)V", 0);
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Unit invoke(String str, TemplateComponent templateComponent) {
        invoke2(str, templateComponent);
        return Unit.f159932a;
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2(String p04, TemplateComponent p14) {
        Intrinsics.checkNotNullParameter(p04, "p0");
        Intrinsics.checkNotNullParameter(p14, "p1");
        ((TripsTemplateLoadingStateProviderViewModel) this.receiver).onLoadingComplete(p04, p14);
    }
}
