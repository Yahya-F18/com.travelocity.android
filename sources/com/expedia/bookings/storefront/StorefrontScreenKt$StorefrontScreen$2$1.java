package com.expedia.bookings.storefront;

import androidx.compose.material.C2831w2;
import aw3.InterfaceC5604i;
import aw3.InterfaceC5606j;
import com.expedia.bookings.androidcommon.action.StorefrontAction;
import com.expedia.bookings.storefront.effect.StorefrontEffect;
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

/* compiled from: StorefrontScreen.kt */
@Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
@DebugMetadata(m123674c = "com.expedia.bookings.storefront.StorefrontScreenKt$StorefrontScreen$2$1", m123675f = "StorefrontScreen.kt", m123676l = {213}, m123677m = "invokeSuspend")
/* loaded from: classes5.dex */
public final class StorefrontScreenKt$StorefrontScreen$2$1 extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {
    final /* synthetic */ InterfaceC5604i<StorefrontEffect> $effectFlow;
    final /* synthetic */ Function1<StorefrontAction, Unit> $onAction;
    final /* synthetic */ C2831w2 $scaffoldState;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public StorefrontScreenKt$StorefrontScreen$2$1(InterfaceC5604i<? extends StorefrontEffect> interfaceC5604i, Function1<? super StorefrontAction, Unit> function1, C2831w2 c2831w2, Continuation<? super StorefrontScreenKt$StorefrontScreen$2$1> continuation) {
        super(2, continuation);
        this.$effectFlow = interfaceC5604i;
        this.$onAction = function1;
        this.$scaffoldState = c2831w2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new StorefrontScreenKt$StorefrontScreen$2$1(this.$effectFlow, this.$onAction, this.$scaffoldState, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object objM68194g = C23268a.m68194g();
        int i14 = this.label;
        if (i14 == 0) {
            ResultKt.m122984b(obj);
            InterfaceC5604i<StorefrontEffect> interfaceC5604i = this.$effectFlow;
            C126481 c126481 = new C126481(this.$onAction, this.$scaffoldState);
            this.label = 1;
            if (interfaceC5604i.collect(c126481, this) == objM68194g) {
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
        return ((StorefrontScreenKt$StorefrontScreen$2$1) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
    }

    /* compiled from: StorefrontScreen.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: com.expedia.bookings.storefront.StorefrontScreenKt$StorefrontScreen$2$1$1 */
    public static final class C126481<T> implements InterfaceC5606j {
        final /* synthetic */ Function1<StorefrontAction, Unit> $onAction;
        final /* synthetic */ C2831w2 $scaffoldState;

        /* JADX WARN: Multi-variable type inference failed */
        public C126481(Function1<? super StorefrontAction, Unit> function1, C2831w2 c2831w2) {
            this.$onAction = function1;
            this.$scaffoldState = c2831w2;
        }

        /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object emit(com.expedia.bookings.storefront.effect.StorefrontEffect r6, kotlin.coroutines.Continuation<? super kotlin.Unit> r7) {
            /*
                r5 = this;
                boolean r0 = r7 instanceof com.expedia.bookings.storefront.StorefrontScreenKt$StorefrontScreen$2$1$1$emit$1
                if (r0 == 0) goto L13
                r0 = r7
                com.expedia.bookings.storefront.StorefrontScreenKt$StorefrontScreen$2$1$1$emit$1 r0 = (com.expedia.bookings.storefront.StorefrontScreenKt$StorefrontScreen$2$1$1$emit$1) r0
                int r1 = r0.label
                r2 = -2147483648(0xffffffff80000000, float:-0.0)
                r3 = r1 & r2
                if (r3 == 0) goto L13
                int r1 = r1 - r2
                r0.label = r1
                goto L18
            L13:
                com.expedia.bookings.storefront.StorefrontScreenKt$StorefrontScreen$2$1$1$emit$1 r0 = new com.expedia.bookings.storefront.StorefrontScreenKt$StorefrontScreen$2$1$1$emit$1
                r0.<init>(r5, r7)
            L18:
                java.lang.Object r7 = r0.result
                java.lang.Object r1 = du3.C23268a.m68194g()
                int r2 = r0.label
                r3 = 1
                if (r2 == 0) goto L36
                if (r2 != r3) goto L2e
                java.lang.Object r5 = r0.L$0
                r6 = r5
                com.expedia.bookings.storefront.effect.StorefrontEffect r6 = (com.expedia.bookings.storefront.effect.StorefrontEffect) r6
                kotlin.ResultKt.m122984b(r7)
                goto L65
            L2e:
                java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
                java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
                r5.<init>(r6)
                throw r5
            L36:
                kotlin.ResultKt.m122984b(r7)
                boolean r7 = r6 instanceof com.expedia.bookings.storefront.effect.ShowSnackbar
                if (r7 == 0) goto L7b
                r7 = r6
                com.expedia.bookings.storefront.effect.ShowSnackbar r7 = (com.expedia.bookings.storefront.effect.ShowSnackbar) r7
                com.expedia.bookings.androidcommon.snackbar.SnackbarViewModel r2 = r7.getViewModel()
                java.lang.String r2 = r2.getMessage()
                if (r2 == 0) goto La8
                androidx.compose.material.w2 r5 = r5.$scaffoldState
                androidx.compose.material.h3 r5 = r5.getSnackbarHostState()
                com.expedia.bookings.androidcommon.snackbar.SnackbarViewModel r7 = r7.getViewModel()
                java.lang.String r7 = r7.getActionName()
                androidx.compose.material.f3 r4 = androidx.compose.material.EnumC2739f3.Long
                r0.L$0 = r6
                r0.label = r3
                java.lang.Object r7 = r5.m10862d(r2, r7, r4, r0)
                if (r7 != r1) goto L65
                return r1
            L65:
                androidx.compose.material.i3 r7 = (androidx.compose.material.EnumC2754i3) r7
                androidx.compose.material.i3 r5 = androidx.compose.material.EnumC2754i3.ActionPerformed
                if (r7 != r5) goto La8
                com.expedia.bookings.storefront.effect.ShowSnackbar r6 = (com.expedia.bookings.storefront.effect.ShowSnackbar) r6
                com.expedia.bookings.androidcommon.snackbar.SnackbarViewModel r5 = r6.getViewModel()
                kotlin.jvm.functions.Function0 r5 = r5.getActionClickListener()
                if (r5 == 0) goto La8
                r5.invoke()
                goto La8
            L7b:
                boolean r7 = r6 instanceof com.expedia.bookings.storefront.effect.ShowChatbot
                if (r7 == 0) goto L90
                kotlin.jvm.functions.Function1<com.expedia.bookings.androidcommon.action.StorefrontAction, kotlin.Unit> r5 = r5.$onAction
                com.expedia.bookings.androidcommon.action.ChatbotLaunchAction r7 = new com.expedia.bookings.androidcommon.action.ChatbotLaunchAction
                com.expedia.bookings.storefront.effect.ShowChatbot r6 = (com.expedia.bookings.storefront.effect.ShowChatbot) r6
                java.lang.String r6 = r6.getUrl()
                r7.<init>(r6)
                r5.invoke(r7)
                goto La8
            L90:
                boolean r7 = r6 instanceof com.expedia.bookings.storefront.effect.ShowError
                if (r7 == 0) goto Lab
                kotlin.jvm.functions.Function1<com.expedia.bookings.androidcommon.action.StorefrontAction, kotlin.Unit> r5 = r5.$onAction
                com.expedia.bookings.androidcommon.action.ErrorShowAction r7 = new com.expedia.bookings.androidcommon.action.ErrorShowAction
                com.expedia.bookings.storefront.effect.ShowError r6 = (com.expedia.bookings.storefront.effect.ShowError) r6
                android.content.DialogInterface r0 = r6.getDialog()
                java.lang.Throwable r6 = r6.getThrowable()
                r7.<init>(r0, r6)
                r5.invoke(r7)
            La8:
                kotlin.Unit r5 = kotlin.Unit.f159932a
                return r5
            Lab:
                kotlin.NoWhenBranchMatchedException r5 = new kotlin.NoWhenBranchMatchedException
                r5.<init>()
                throw r5
            */
            throw new UnsupportedOperationException("Method not decompiled: com.expedia.bookings.storefront.StorefrontScreenKt$StorefrontScreen$2$1.C126481.emit(com.expedia.bookings.storefront.effect.StorefrontEffect, kotlin.coroutines.Continuation):java.lang.Object");
        }

        @Override // aw3.InterfaceC5606j
        public /* bridge */ /* synthetic */ Object emit(Object obj, Continuation continuation) {
            return emit((StorefrontEffect) obj, (Continuation<? super Unit>) continuation);
        }
    }
}
