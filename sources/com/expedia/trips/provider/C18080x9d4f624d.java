package com.expedia.trips.provider;

import com.expedia.bookings.data.template.Template;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: TripsTemplateLoadingStateProvider.kt */
@Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: com.expedia.trips.provider.TripsTemplateLoadingStateProviderKt$TripsTemplateLoadingState$4$1 */
/* loaded from: classes6.dex */
public /* synthetic */ class C18080x9d4f624d extends FunctionReferenceImpl implements Function1<Template, Unit> {
    public C18080x9d4f624d(Object obj) {
        super(1, obj, TripsTemplateLoadingStateProviderViewModel.class, "trackScreenStart", "trackScreenStart(Lcom/expedia/bookings/data/template/Template;)V", 0);
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(Template template) {
        invoke2(template);
        return Unit.f159932a;
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2(Template p04) {
        Intrinsics.checkNotNullParameter(p04, "p0");
        ((TripsTemplateLoadingStateProviderViewModel) this.receiver).trackScreenStart(p04);
    }
}
