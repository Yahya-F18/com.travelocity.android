package com.expedia.packages.cars.results.view;

import androidx.compose.material.C2749h3;
import aw3.C5608k;
import aw3.InterfaceC5604i;
import com.expedia.cars.search.CarSearchResultsEffect;
import du3.C23268a;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import md0.EnumC47048bv;
import xv3.C84086k;
import xv3.InterfaceC84103o0;

/* compiled from: PackagesCarResultsScreen.kt */
@Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
@DebugMetadata(m123674c = "com.expedia.packages.cars.results.view.PackagesCarResultsScreenKt$ObserveEffects$1$1", m123675f = "PackagesCarResultsScreen.kt", m123676l = {323}, m123677m = "invokeSuspend")
/* loaded from: classes6.dex */
public final class PackagesCarResultsScreenKt$ObserveEffects$1$1 extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {
    final /* synthetic */ InterfaceC84103o0 $coroutineScope;
    final /* synthetic */ InterfaceC5604i<CarSearchResultsEffect> $effect;
    final /* synthetic */ Function1<String, Unit> $openWeb;
    final /* synthetic */ C2749h3 $snackBarHostState;
    int label;

    /* compiled from: PackagesCarResultsScreen.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n"}, m122960d2 = {"<anonymous>", "", "effect", "Lcom/expedia/cars/search/CarSearchResultsEffect;"}, m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @DebugMetadata(m123674c = "com.expedia.packages.cars.results.view.PackagesCarResultsScreenKt$ObserveEffects$1$1$1", m123675f = "PackagesCarResultsScreen.kt", m123676l = {}, m123677m = "invokeSuspend")
    /* renamed from: com.expedia.packages.cars.results.view.PackagesCarResultsScreenKt$ObserveEffects$1$1$1 */
    public static final class C164021 extends SuspendLambda implements Function2<CarSearchResultsEffect, Continuation<? super Unit>, Object> {
        final /* synthetic */ InterfaceC84103o0 $coroutineScope;
        final /* synthetic */ Function1<String, Unit> $openWeb;
        final /* synthetic */ C2749h3 $snackBarHostState;
        /* synthetic */ Object L$0;
        int label;

        /* compiled from: PackagesCarResultsScreen.kt */
        @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
        @DebugMetadata(m123674c = "com.expedia.packages.cars.results.view.PackagesCarResultsScreenKt$ObserveEffects$1$1$1$1", m123675f = "PackagesCarResultsScreen.kt", m123676l = {332}, m123677m = "invokeSuspend")
        /* renamed from: com.expedia.packages.cars.results.view.PackagesCarResultsScreenKt$ObserveEffects$1$1$1$1, reason: invalid class name */
        public static final class AnonymousClass1 extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {
            final /* synthetic */ CarSearchResultsEffect $effect;
            final /* synthetic */ C2749h3 $snackBarHostState;
            int label;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public AnonymousClass1(C2749h3 c2749h3, CarSearchResultsEffect carSearchResultsEffect, Continuation<? super AnonymousClass1> continuation) {
                super(2, continuation);
                this.$snackBarHostState = c2749h3;
                this.$effect = carSearchResultsEffect;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new AnonymousClass1(this.$snackBarHostState, this.$effect, continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                Object objM68194g = C23268a.m68194g();
                int i14 = this.label;
                if (i14 == 0) {
                    ResultKt.m122984b(obj);
                    C2749h3 c2749h3 = this.$snackBarHostState;
                    String message = ((CarSearchResultsEffect.UserInactivityToast) this.$effect).getMessage();
                    this.label = 1;
                    if (C2749h3.m10859e(c2749h3, message, null, null, this, 6, null) == objM68194g) {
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
                return ((AnonymousClass1) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public C164021(Function1<? super String, Unit> function1, InterfaceC84103o0 interfaceC84103o0, C2749h3 c2749h3, Continuation<? super C164021> continuation) {
            super(2, continuation);
            this.$openWeb = function1;
            this.$coroutineScope = interfaceC84103o0;
            this.$snackBarHostState = c2749h3;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            C164021 c164021 = new C164021(this.$openWeb, this.$coroutineScope, this.$snackBarHostState, continuation);
            c164021.L$0 = obj;
            return c164021;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CarSearchResultsEffect carSearchResultsEffect, Continuation<? super Unit> continuation) {
            return ((C164021) create(carSearchResultsEffect, continuation)).invokeSuspend(Unit.f159932a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            C23268a.m68194g();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m122984b(obj);
            CarSearchResultsEffect carSearchResultsEffect = (CarSearchResultsEffect) this.L$0;
            if (carSearchResultsEffect instanceof CarSearchResultsEffect.Navigate) {
                CarSearchResultsEffect.Navigate navigate = (CarSearchResultsEffect.Navigate) carSearchResultsEffect;
                if (navigate.getAction().getActionType() == EnumC47048bv.f188831t) {
                    this.$openWeb.invoke(String.valueOf(navigate.getArgs()));
                }
            } else {
                if (!(carSearchResultsEffect instanceof CarSearchResultsEffect.UserInactivityToast)) {
                    throw new NoWhenBranchMatchedException();
                }
                C84086k.m264625d(this.$coroutineScope, null, null, new AnonymousClass1(this.$snackBarHostState, carSearchResultsEffect, null), 3, null);
            }
            return Unit.f159932a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public PackagesCarResultsScreenKt$ObserveEffects$1$1(InterfaceC5604i<? extends CarSearchResultsEffect> interfaceC5604i, Function1<? super String, Unit> function1, InterfaceC84103o0 interfaceC84103o0, C2749h3 c2749h3, Continuation<? super PackagesCarResultsScreenKt$ObserveEffects$1$1> continuation) {
        super(2, continuation);
        this.$effect = interfaceC5604i;
        this.$openWeb = function1;
        this.$coroutineScope = interfaceC84103o0;
        this.$snackBarHostState = c2749h3;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new PackagesCarResultsScreenKt$ObserveEffects$1$1(this.$effect, this.$openWeb, this.$coroutineScope, this.$snackBarHostState, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object objM68194g = C23268a.m68194g();
        int i14 = this.label;
        if (i14 == 0) {
            ResultKt.m122984b(obj);
            InterfaceC5604i<CarSearchResultsEffect> interfaceC5604i = this.$effect;
            C164021 c164021 = new C164021(this.$openWeb, this.$coroutineScope, this.$snackBarHostState, null);
            this.label = 1;
            if (C5608k.m25696k(interfaceC5604i, c164021, this) == objM68194g) {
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
        return ((PackagesCarResultsScreenKt$ObserveEffects$1$1) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
    }
}
