package com.expedia.packages.psr.search.compose;

import android.content.Context;
import com.expedia.bookings.androidcommon.signin.SignInLauncher;
import com.expedia.packages.psr.search.p132vm.results.PackagesSearchResultsEvent;
import com.expedia.packages.psr.search.p132vm.results.PackagesSearchResultsState;
import du3.C23268a;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import xv3.InterfaceC84103o0;
import zj2.AbstractC87886a;

/* compiled from: PackagesSearchResultsScreen.kt */
@Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
@DebugMetadata(m123674c = "com.expedia.packages.psr.search.compose.PackagesSearchResultsScreenKt$PackagesSearchResultsScreen$9$1$1$1$1$1", m123675f = "PackagesSearchResultsScreen.kt", m123676l = {}, m123677m = "invokeSuspend")
/* renamed from: com.expedia.packages.psr.search.compose.PackagesSearchResultsScreenKt$PackagesSearchResultsScreen$9$1$1$1$1$1 */
/* loaded from: classes6.dex */
public final class C16746xc135ae95 extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {
    final /* synthetic */ Function1<PackagesSearchResultsEvent, Unit> $action;
    final /* synthetic */ Context $context;
    final /* synthetic */ AbstractC87886a $interaction;
    final /* synthetic */ Function2<String, String, Unit> $openWeb;
    final /* synthetic */ SignInLauncher $signInLauncher;
    final /* synthetic */ PackagesSearchResultsState $state;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public C16746xc135ae95(AbstractC87886a abstractC87886a, Function1<? super PackagesSearchResultsEvent, Unit> function1, Function2<? super String, ? super String, Unit> function2, Context context, SignInLauncher signInLauncher, PackagesSearchResultsState packagesSearchResultsState, Continuation<? super C16746xc135ae95> continuation) {
        super(2, continuation);
        this.$interaction = abstractC87886a;
        this.$action = function1;
        this.$openWeb = function2;
        this.$context = context;
        this.$signInLauncher = signInLauncher;
        this.$state = packagesSearchResultsState;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new C16746xc135ae95(this.$interaction, this.$action, this.$openWeb, this.$context, this.$signInLauncher, this.$state, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        C23268a.m68194g();
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.m122984b(obj);
        PackagesSearchResultsScreenKt.handleCardInteractions(this.$interaction, this.$action, this.$openWeb, this.$context, this.$signInLauncher, this.$state);
        return Unit.f159932a;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
        return ((C16746xc135ae95) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
    }
}
