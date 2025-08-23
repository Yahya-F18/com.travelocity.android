package com.expedia.packages.psr.search.compose;

import androidx.compose.material.C2831w2;
import aw3.InterfaceC5604i;
import aw3.InterfaceC5606j;
import com.expedia.packages.navigation.routing.ScreenRoute;
import com.expedia.packages.psr.search.p132vm.results.PackagesSearchResultsEffect;
import com.expedia.packages.psr.search.p132vm.results.PackagesSearchResultsEvent;
import du3.C23268a;
import java.util.List;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import xv3.InterfaceC84103o0;

/* compiled from: PackagesSearchResultsScreen.kt */
@Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
@DebugMetadata(m123674c = "com.expedia.packages.psr.search.compose.PackagesSearchResultsScreenKt$PackagesSearchResultsScreen$6$1", m123675f = "PackagesSearchResultsScreen.kt", m123676l = {155}, m123677m = "invokeSuspend")
/* loaded from: classes6.dex */
public final class PackagesSearchResultsScreenKt$PackagesSearchResultsScreen$6$1 extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {
    final /* synthetic */ Function1<PackagesSearchResultsEvent, Unit> $action;
    final /* synthetic */ InterfaceC84103o0 $coroutineScope;
    final /* synthetic */ InterfaceC5604i<PackagesSearchResultsEffect> $effect;
    final /* synthetic */ Function0<Unit> $onBackPressed;
    final /* synthetic */ Function2<ScreenRoute, List<? extends Pair<String, ? extends Object>>, Unit> $onNavigate;
    final /* synthetic */ Function2<String, String, Unit> $openWeb;
    final /* synthetic */ C2831w2 $scaffoldState;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public PackagesSearchResultsScreenKt$PackagesSearchResultsScreen$6$1(InterfaceC5604i<? extends PackagesSearchResultsEffect> interfaceC5604i, Function2<? super ScreenRoute, ? super List<? extends Pair<String, ? extends Object>>, Unit> function2, C2831w2 c2831w2, InterfaceC84103o0 interfaceC84103o0, Function1<? super PackagesSearchResultsEvent, Unit> function1, Function2<? super String, ? super String, Unit> function22, Function0<Unit> function0, Continuation<? super PackagesSearchResultsScreenKt$PackagesSearchResultsScreen$6$1> continuation) {
        super(2, continuation);
        this.$effect = interfaceC5604i;
        this.$onNavigate = function2;
        this.$scaffoldState = c2831w2;
        this.$coroutineScope = interfaceC84103o0;
        this.$action = function1;
        this.$openWeb = function22;
        this.$onBackPressed = function0;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new PackagesSearchResultsScreenKt$PackagesSearchResultsScreen$6$1(this.$effect, this.$onNavigate, this.$scaffoldState, this.$coroutineScope, this.$action, this.$openWeb, this.$onBackPressed, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object objM68194g = C23268a.m68194g();
        int i14 = this.label;
        if (i14 == 0) {
            ResultKt.m122984b(obj);
            InterfaceC5604i<PackagesSearchResultsEffect> interfaceC5604i = this.$effect;
            final Function2<ScreenRoute, List<? extends Pair<String, ? extends Object>>, Unit> function2 = this.$onNavigate;
            final C2831w2 c2831w2 = this.$scaffoldState;
            final InterfaceC84103o0 interfaceC84103o0 = this.$coroutineScope;
            final Function1<PackagesSearchResultsEvent, Unit> function1 = this.$action;
            final Function2<String, String, Unit> function22 = this.$openWeb;
            final Function0<Unit> function0 = this.$onBackPressed;
            InterfaceC5606j<? super PackagesSearchResultsEffect> interfaceC5606j = new InterfaceC5606j() { // from class: com.expedia.packages.psr.search.compose.PackagesSearchResultsScreenKt$PackagesSearchResultsScreen$6$1.1
                @Override // aw3.InterfaceC5606j
                public /* bridge */ /* synthetic */ Object emit(Object obj2, Continuation continuation) {
                    return emit((PackagesSearchResultsEffect) obj2, (Continuation<? super Unit>) continuation);
                }

                public final Object emit(PackagesSearchResultsEffect packagesSearchResultsEffect, Continuation<? super Unit> continuation) {
                    PackagesSearchResultsScreenKt.observeEffect(packagesSearchResultsEffect, function2, c2831w2.getSnackbarHostState(), interfaceC84103o0, function1, function22, function0);
                    return Unit.f159932a;
                }
            };
            this.label = 1;
            if (interfaceC5604i.collect(interfaceC5606j, this) == objM68194g) {
                return objM68194g;
            }
        } else {
            if (i14 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m122984b(obj);
        }
        return Unit.f159932a;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
        return ((PackagesSearchResultsScreenKt$PackagesSearchResultsScreen$6$1) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
    }
}
