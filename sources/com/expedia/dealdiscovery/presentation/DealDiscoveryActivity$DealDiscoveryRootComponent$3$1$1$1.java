package com.expedia.dealdiscovery.presentation;

import androidx.view.AbstractC4126q;
import androidx.view.C4124p0;
import aw3.InterfaceC5605i0;
import aw3.InterfaceC5606j;
import com.expedia.dealdiscovery.navigation.NavGraphKt;
import com.expedia.dealdiscovery.presentation.viewmodel.DealDiscoveryActivityViewModel;
import du3.C23268a;
import kotlin.KotlinNothingValueException;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import xv3.InterfaceC84103o0;

/* compiled from: DealDiscoveryActivity.kt */
@Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
@DebugMetadata(m123674c = "com.expedia.dealdiscovery.presentation.DealDiscoveryActivity$DealDiscoveryRootComponent$3$1$1$1", m123675f = "DealDiscoveryActivity.kt", m123676l = {140}, m123677m = "invokeSuspend")
/* loaded from: classes5.dex */
public final class DealDiscoveryActivity$DealDiscoveryRootComponent$3$1$1$1 extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {
    final /* synthetic */ AbstractC4126q $lifecycle;
    int label;
    final /* synthetic */ DealDiscoveryActivity this$0;

    /* compiled from: DealDiscoveryActivity.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.expedia.dealdiscovery.presentation.DealDiscoveryActivity$DealDiscoveryRootComponent$3$1$1$1$1", m123675f = "DealDiscoveryActivity.kt", m123676l = {141}, m123677m = "invokeSuspend")
    /* renamed from: com.expedia.dealdiscovery.presentation.DealDiscoveryActivity$DealDiscoveryRootComponent$3$1$1$1$1 */
    public static final class C142961 extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {
        int label;
        final /* synthetic */ DealDiscoveryActivity this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C142961(DealDiscoveryActivity dealDiscoveryActivity, Continuation<? super C142961> continuation) {
            super(2, continuation);
            this.this$0 = dealDiscoveryActivity;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new C142961(this.this$0, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object objM68194g = C23268a.m68194g();
            int i14 = this.label;
            if (i14 == 0) {
                ResultKt.m122984b(obj);
                InterfaceC5605i0<DealDiscoveryActivityViewModel.NavigationState> navigationState = this.this$0.getDealDiscoveryActivityViewModel().getNavigationState();
                final DealDiscoveryActivity dealDiscoveryActivity = this.this$0;
                InterfaceC5606j<? super DealDiscoveryActivityViewModel.NavigationState> interfaceC5606j = new InterfaceC5606j() { // from class: com.expedia.dealdiscovery.presentation.DealDiscoveryActivity.DealDiscoveryRootComponent.3.1.1.1.1.1
                    @Override // aw3.InterfaceC5606j
                    public /* bridge */ /* synthetic */ Object emit(Object obj2, Continuation continuation) {
                        return emit((DealDiscoveryActivityViewModel.NavigationState) obj2, (Continuation<? super Unit>) continuation);
                    }

                    public final Object emit(DealDiscoveryActivityViewModel.NavigationState navigationState2, Continuation<? super Unit> continuation) {
                        if (navigationState2 instanceof DealDiscoveryActivityViewModel.NavigationState.NavigateToDealDestination) {
                            NavGraphKt.navigateToDealDestination(dealDiscoveryActivity.getNavController(), ((DealDiscoveryActivityViewModel.NavigationState.NavigateToDealDestination) navigationState2).getDealDestinationParams());
                        } else if (!(navigationState2 instanceof DealDiscoveryActivityViewModel.NavigationState.AllDeals)) {
                            throw new NoWhenBranchMatchedException();
                        }
                        return Unit.f159932a;
                    }
                };
                this.label = 1;
                if (navigationState.collect(interfaceC5606j, this) == objM68194g) {
                    return objM68194g;
                }
            } else {
                if (i14 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.m122984b(obj);
            }
            throw new KotlinNothingValueException();
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((C142961) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DealDiscoveryActivity$DealDiscoveryRootComponent$3$1$1$1(AbstractC4126q abstractC4126q, DealDiscoveryActivity dealDiscoveryActivity, Continuation<? super DealDiscoveryActivity$DealDiscoveryRootComponent$3$1$1$1> continuation) {
        super(2, continuation);
        this.$lifecycle = abstractC4126q;
        this.this$0 = dealDiscoveryActivity;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new DealDiscoveryActivity$DealDiscoveryRootComponent$3$1$1$1(this.$lifecycle, this.this$0, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object objM68194g = C23268a.m68194g();
        int i14 = this.label;
        if (i14 == 0) {
            ResultKt.m122984b(obj);
            AbstractC4126q abstractC4126q = this.$lifecycle;
            AbstractC4126q.b bVar = AbstractC4126q.b.CREATED;
            C142961 c142961 = new C142961(this.this$0, null);
            this.label = 1;
            if (C4124p0.m18741a(abstractC4126q, bVar, c142961, this) == objM68194g) {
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
        return ((DealDiscoveryActivity$DealDiscoveryRootComponent$3$1$1$1) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
    }
}
