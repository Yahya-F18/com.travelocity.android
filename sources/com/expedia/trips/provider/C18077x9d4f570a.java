package com.expedia.trips.provider;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: TripsTemplateLoadingStateProvider.kt */
@Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: com.expedia.trips.provider.TripsTemplateLoadingStateProviderKt$TripsTemplateLoadingState$1$1 */
/* loaded from: classes6.dex */
public /* synthetic */ class C18077x9d4f570a extends FunctionReferenceImpl implements Function1<String, Unit> {
    public C18077x9d4f570a(Object obj) {
        super(1, obj, TripsTemplateLoadingStateProviderViewModel.class, "addLoadingBlock", "addLoadingBlock(Ljava/lang/String;)V", 0);
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(String str) {
        invoke2(str);
        return Unit.f159932a;
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2(String p04) {
        Intrinsics.checkNotNullParameter(p04, "p0");
        ((TripsTemplateLoadingStateProviderViewModel) this.receiver).addLoadingBlock(p04);
    }
}
