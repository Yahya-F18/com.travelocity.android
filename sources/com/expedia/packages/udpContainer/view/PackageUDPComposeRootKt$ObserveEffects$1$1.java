package com.expedia.packages.udpContainer.view;

import androidx.compose.material.C2749h3;
import aw3.C5608k;
import aw3.InterfaceC5604i;
import com.expedia.packages.udpContainer.viewmodel.PackageUDPContainerEffect;
import du3.C23268a;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import xv3.C84086k;
import xv3.InterfaceC84103o0;

/* compiled from: PackageUDPComposeRoot.kt */
@Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
@DebugMetadata(m123674c = "com.expedia.packages.udpContainer.view.PackageUDPComposeRootKt$ObserveEffects$1$1", m123675f = "PackageUDPComposeRoot.kt", m123676l = {257}, m123677m = "invokeSuspend")
/* loaded from: classes6.dex */
public final class PackageUDPComposeRootKt$ObserveEffects$1$1 extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {
    final /* synthetic */ InterfaceC84103o0 $coroutineScope;
    final /* synthetic */ InterfaceC5604i<PackageUDPContainerEffect> $effect;
    final /* synthetic */ Function2<String, String, Unit> $onShowBackDialog;
    final /* synthetic */ C2749h3 $snackBarHostState;
    int label;

    /* compiled from: PackageUDPComposeRoot.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n"}, m122960d2 = {"<anonymous>", "", "effect", "Lcom/expedia/packages/udpContainer/viewmodel/PackageUDPContainerEffect;"}, m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @DebugMetadata(m123674c = "com.expedia.packages.udpContainer.view.PackageUDPComposeRootKt$ObserveEffects$1$1$1", m123675f = "PackageUDPComposeRoot.kt", m123676l = {}, m123677m = "invokeSuspend")
    /* renamed from: com.expedia.packages.udpContainer.view.PackageUDPComposeRootKt$ObserveEffects$1$1$1 */
    public static final class C170631 extends SuspendLambda implements Function2<PackageUDPContainerEffect, Continuation<? super Unit>, Object> {
        final /* synthetic */ InterfaceC84103o0 $coroutineScope;
        final /* synthetic */ Function2<String, String, Unit> $onShowBackDialog;
        final /* synthetic */ C2749h3 $snackBarHostState;
        /* synthetic */ Object L$0;
        int label;

        /* compiled from: PackageUDPComposeRoot.kt */
        @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
        @DebugMetadata(m123674c = "com.expedia.packages.udpContainer.view.PackageUDPComposeRootKt$ObserveEffects$1$1$1$1", m123675f = "PackageUDPComposeRoot.kt", m123676l = {261}, m123677m = "invokeSuspend")
        /* renamed from: com.expedia.packages.udpContainer.view.PackageUDPComposeRootKt$ObserveEffects$1$1$1$1, reason: invalid class name */
        public static final class AnonymousClass1 extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {
            final /* synthetic */ PackageUDPContainerEffect $effect;
            final /* synthetic */ C2749h3 $snackBarHostState;
            int label;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public AnonymousClass1(C2749h3 c2749h3, PackageUDPContainerEffect packageUDPContainerEffect, Continuation<? super AnonymousClass1> continuation) {
                super(2, continuation);
                this.$snackBarHostState = c2749h3;
                this.$effect = packageUDPContainerEffect;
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
                    String message = ((PackageUDPContainerEffect.Toast) this.$effect).getMessage();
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
        public C170631(InterfaceC84103o0 interfaceC84103o0, Function2<? super String, ? super String, Unit> function2, C2749h3 c2749h3, Continuation<? super C170631> continuation) {
            super(2, continuation);
            this.$coroutineScope = interfaceC84103o0;
            this.$onShowBackDialog = function2;
            this.$snackBarHostState = c2749h3;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            C170631 c170631 = new C170631(this.$coroutineScope, this.$onShowBackDialog, this.$snackBarHostState, continuation);
            c170631.L$0 = obj;
            return c170631;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(PackageUDPContainerEffect packageUDPContainerEffect, Continuation<? super Unit> continuation) {
            return ((C170631) create(packageUDPContainerEffect, continuation)).invokeSuspend(Unit.f159932a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            C23268a.m68194g();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m122984b(obj);
            PackageUDPContainerEffect packageUDPContainerEffect = (PackageUDPContainerEffect) this.L$0;
            if (packageUDPContainerEffect instanceof PackageUDPContainerEffect.Toast) {
                C84086k.m264625d(this.$coroutineScope, null, null, new AnonymousClass1(this.$snackBarHostState, packageUDPContainerEffect, null), 3, null);
            } else if (packageUDPContainerEffect instanceof PackageUDPContainerEffect.BackDialog) {
                PackageUDPContainerEffect.BackDialog backDialog = (PackageUDPContainerEffect.BackDialog) packageUDPContainerEffect;
                this.$onShowBackDialog.invoke(backDialog.getTitle(), backDialog.getMessage());
            } else if (!(packageUDPContainerEffect instanceof PackageUDPContainerEffect.Navigate)) {
                throw new NoWhenBranchMatchedException();
            }
            return Unit.f159932a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public PackageUDPComposeRootKt$ObserveEffects$1$1(InterfaceC5604i<? extends PackageUDPContainerEffect> interfaceC5604i, InterfaceC84103o0 interfaceC84103o0, Function2<? super String, ? super String, Unit> function2, C2749h3 c2749h3, Continuation<? super PackageUDPComposeRootKt$ObserveEffects$1$1> continuation) {
        super(2, continuation);
        this.$effect = interfaceC5604i;
        this.$coroutineScope = interfaceC84103o0;
        this.$onShowBackDialog = function2;
        this.$snackBarHostState = c2749h3;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new PackageUDPComposeRootKt$ObserveEffects$1$1(this.$effect, this.$coroutineScope, this.$onShowBackDialog, this.$snackBarHostState, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object objM68194g = C23268a.m68194g();
        int i14 = this.label;
        if (i14 == 0) {
            ResultKt.m122984b(obj);
            InterfaceC5604i<PackageUDPContainerEffect> interfaceC5604i = this.$effect;
            C170631 c170631 = new C170631(this.$coroutineScope, this.$onShowBackDialog, this.$snackBarHostState, null);
            this.label = 1;
            if (C5608k.m25696k(interfaceC5604i, c170631, this) == objM68194g) {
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
        return ((PackageUDPComposeRootKt$ObserveEffects$1$1) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
    }
}
