package com.p063eg.shareduicomponents.common.typeahead;

import android.content.Context;
import android.content.res.Resources;
import com.expedia.android.maps.api.Bounds;
import com.p063eg.shareduicomponents.common.typeahead.googleplacesservice.GooglePlacesApi;
import com.p063eg.shareduicomponents.common.typeahead.viewmodel.TypeaheadViewModel;
import du3.C23268a;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import n10.TypeaheadInfoFragment;
import tz2.InterfaceC74571c;
import xv3.InterfaceC84103o0;

/* compiled from: TypeAheadComponent.kt */
@Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
@DebugMetadata(m123674c = "com.eg.shareduicomponents.common.typeahead.TypeAheadComponentKt$TypeAhead$2$1", m123675f = "TypeAheadComponent.kt", m123676l = {}, m123677m = "invokeSuspend")
/* loaded from: classes18.dex */
public final class TypeAheadComponentKt$TypeAhead$2$1 extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {
    final /* synthetic */ InterfaceC74571c $clientInfoProvider;
    final /* synthetic */ Context $context;
    final /* synthetic */ TypeaheadData $typeaheadData;
    final /* synthetic */ TypeaheadViewModel $viewModel;
    final /* synthetic */ Function0<Bounds> $visibleBounds;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TypeAheadComponentKt$TypeAhead$2$1(Context context, InterfaceC74571c interfaceC74571c, TypeaheadViewModel typeaheadViewModel, Function0<Bounds> function0, TypeaheadData typeaheadData, Continuation<? super TypeAheadComponentKt$TypeAhead$2$1> continuation) {
        super(2, continuation);
        this.$context = context;
        this.$clientInfoProvider = interfaceC74571c;
        this.$viewModel = typeaheadViewModel;
        this.$visibleBounds = function0;
        this.$typeaheadData = typeaheadData;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new TypeAheadComponentKt$TypeAhead$2$1(this.$context, this.$clientInfoProvider, this.$viewModel, this.$visibleBounds, this.$typeaheadData, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        C23268a.m68194g();
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.m122984b(obj);
        GooglePlacesApi.INSTANCE.provideDeps(this.$context, this.$clientInfoProvider.getGooglePlacesApiKey());
        TypeaheadViewModel typeaheadViewModel = this.$viewModel;
        Resources resources = this.$context.getResources();
        Intrinsics.checkNotNullExpressionValue(resources, "getResources(...)");
        Bounds boundsInvoke = this.$visibleBounds.invoke();
        TypeaheadInfoFragment typeaheadInfoFragment = this.$typeaheadData.getTypeaheadInfoFragment();
        typeaheadViewModel.getSuggestions(true, resources, boundsInvoke, typeaheadInfoFragment != null ? typeaheadInfoFragment.getRegionId() : null);
        return Unit.f159932a;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
        return ((TypeAheadComponentKt$TypeAhead$2$1) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
    }
}
