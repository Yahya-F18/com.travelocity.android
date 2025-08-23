package com.expedia.cars.search;

import android.view.View;
import du3.C23268a;
import kotlin.InterfaceC53426d3;
import kotlin.InterfaceC53449i1;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import xv3.InterfaceC84103o0;

/* compiled from: SearchResultsScreen.kt */
@Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
@DebugMetadata(m123674c = "com.expedia.cars.search.SearchResultsScreenKt$SearchScreen$1$1", m123675f = "SearchResultsScreen.kt", m123676l = {}, m123677m = "invokeSuspend")
/* loaded from: classes5.dex */
public final class SearchResultsScreenKt$SearchScreen$1$1 extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {
    final /* synthetic */ String $contentDescription;
    final /* synthetic */ View $context;
    final /* synthetic */ InterfaceC53449i1<Boolean> $hasAnnounced$delegate;
    final /* synthetic */ InterfaceC53426d3<CarSearchResultViewState> $state$delegate;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SearchResultsScreenKt$SearchScreen$1$1(View view, String str, InterfaceC53426d3<CarSearchResultViewState> interfaceC53426d3, InterfaceC53449i1<Boolean> interfaceC53449i1, Continuation<? super SearchResultsScreenKt$SearchScreen$1$1> continuation) {
        super(2, continuation);
        this.$context = view;
        this.$contentDescription = str;
        this.$state$delegate = interfaceC53426d3;
        this.$hasAnnounced$delegate = interfaceC53449i1;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new SearchResultsScreenKt$SearchScreen$1$1(this.$context, this.$contentDescription, this.$state$delegate, this.$hasAnnounced$delegate, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        C23268a.m68194g();
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.m122984b(obj);
        if (SearchResultsScreenKt.SearchScreen$lambda$0(this.$state$delegate).isLoading() && !SearchResultsScreenKt.SearchScreen$lambda$3(this.$hasAnnounced$delegate)) {
            this.$context.setAccessibilityLiveRegion(1);
            this.$context.announceForAccessibility(this.$contentDescription);
            SearchResultsScreenKt.SearchScreen$lambda$4(this.$hasAnnounced$delegate, true);
        }
        return Unit.f159932a;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
        return ((SearchResultsScreenKt$SearchScreen$1$1) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
    }
}
