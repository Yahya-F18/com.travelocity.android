package com.expedia.bookings.shoppingpath;

import aw3.InterfaceC5605i0;
import aw3.InterfaceC5606j;
import com.expedia.bookings.shoppingpath.ShoppingPathActivityEvents;
import com.expedia.hotels.searchresults.helpers.TripsIconAnimationConstants;
import du3.C23268a;
import kotlin.InterfaceC53449i1;
import kotlin.KotlinNothingValueException;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import md0.PropertySearchCriteriaInput;
import xv3.InterfaceC84103o0;

/* compiled from: ShoppingPathActivity.kt */
@Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
@DebugMetadata(m123674c = "com.expedia.bookings.shoppingpath.ShoppingPathActivity$HandleShoppingPathEventsAndPreSearch$2$1", m123675f = "ShoppingPathActivity.kt", m123676l = {TripsIconAnimationConstants.RingAnimation.ANIMATION_ROTATION_DURATION}, m123677m = "invokeSuspend")
/* loaded from: classes5.dex */
public final class ShoppingPathActivity$HandleShoppingPathEventsAndPreSearch$2$1 extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {
    final /* synthetic */ InterfaceC53449i1<PropertySearchCriteriaInput> $preSearchCriteriaInput$delegate;
    final /* synthetic */ ShoppingPathViewModel $viewModel;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ShoppingPathActivity$HandleShoppingPathEventsAndPreSearch$2$1(ShoppingPathViewModel shoppingPathViewModel, InterfaceC53449i1<PropertySearchCriteriaInput> interfaceC53449i1, Continuation<? super ShoppingPathActivity$HandleShoppingPathEventsAndPreSearch$2$1> continuation) {
        super(2, continuation);
        this.$viewModel = shoppingPathViewModel;
        this.$preSearchCriteriaInput$delegate = interfaceC53449i1;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new ShoppingPathActivity$HandleShoppingPathEventsAndPreSearch$2$1(this.$viewModel, this.$preSearchCriteriaInput$delegate, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object objM68194g = C23268a.m68194g();
        int i14 = this.label;
        if (i14 == 0) {
            ResultKt.m122984b(obj);
            InterfaceC5605i0<ShoppingPathActivityEvents> onEvents = this.$viewModel.getOnEvents();
            final InterfaceC53449i1<PropertySearchCriteriaInput> interfaceC53449i1 = this.$preSearchCriteriaInput$delegate;
            InterfaceC5606j<? super ShoppingPathActivityEvents> interfaceC5606j = new InterfaceC5606j() { // from class: com.expedia.bookings.shoppingpath.ShoppingPathActivity$HandleShoppingPathEventsAndPreSearch$2$1.1
                @Override // aw3.InterfaceC5606j
                public /* bridge */ /* synthetic */ Object emit(Object obj2, Continuation continuation) {
                    return emit((ShoppingPathActivityEvents) obj2, (Continuation<? super Unit>) continuation);
                }

                public final Object emit(ShoppingPathActivityEvents shoppingPathActivityEvents, Continuation<? super Unit> continuation) {
                    if (!(shoppingPathActivityEvents instanceof ShoppingPathActivityEvents.OnPreSearch)) {
                        throw new NoWhenBranchMatchedException();
                    }
                    interfaceC53449i1.setValue(((ShoppingPathActivityEvents.OnPreSearch) shoppingPathActivityEvents).getPreSearchCriteriaInput());
                    return Unit.f159932a;
                }
            };
            this.label = 1;
            if (onEvents.collect(interfaceC5606j, this) == objM68194g) {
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
        return ((ShoppingPathActivity$HandleShoppingPathEventsAndPreSearch$2$1) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
    }
}
