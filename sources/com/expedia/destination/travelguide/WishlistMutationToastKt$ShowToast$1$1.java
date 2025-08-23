package com.expedia.destination.travelguide;

import androidx.compose.material.C2749h3;
import androidx.compose.material.EnumC2739f3;
import androidx.compose.material.EnumC2754i3;
import androidx.compose.material.InterfaceC2728d3;
import du3.C23268a;
import ke.ClientSideAnalytics;
import ke.UiLinkAction;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import p183dn.WishlistToast;
import p183dn.WishlistToastButton;
import s72.C68042r;
import tz2.InterfaceC74590v;
import xv3.InterfaceC84103o0;

/* compiled from: WishlistMutationToast.kt */
@Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
@DebugMetadata(m123674c = "com.expedia.destination.travelguide.WishlistMutationToastKt$ShowToast$1$1", m123675f = "WishlistMutationToast.kt", m123676l = {74}, m123677m = "invokeSuspend")
/* loaded from: classes5.dex */
public final class WishlistMutationToastKt$ShowToast$1$1 extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {
    final /* synthetic */ Function0<Unit> $onClick;
    final /* synthetic */ C2749h3 $snackbarHostState;
    final /* synthetic */ WishlistToast $toastData;
    final /* synthetic */ ClientSideAnalytics $toastImpression;
    final /* synthetic */ InterfaceC74590v $tracking;
    int label;

    /* compiled from: WishlistMutationToast.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[EnumC2754i3.values().length];
            try {
                iArr[EnumC2754i3.Dismissed.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[EnumC2754i3.ActionPerformed.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public WishlistMutationToastKt$ShowToast$1$1(ClientSideAnalytics clientSideAnalytics, C2749h3 c2749h3, WishlistToast wishlistToast, Function0<Unit> function0, InterfaceC74590v interfaceC74590v, Continuation<? super WishlistMutationToastKt$ShowToast$1$1> continuation) {
        super(2, continuation);
        this.$toastImpression = clientSideAnalytics;
        this.$snackbarHostState = c2749h3;
        this.$toastData = wishlistToast;
        this.$onClick = function0;
        this.$tracking = interfaceC74590v;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new WishlistMutationToastKt$ShowToast$1$1(this.$toastImpression, this.$snackbarHostState, this.$toastData, this.$onClick, this.$tracking, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        WishlistToastButton wishlistToastButton;
        WishlistToastButton wishlistToastButton2;
        WishlistToastButton.Action action;
        UiLinkAction uiLinkAction;
        UiLinkAction.Analytics analytics;
        Object objM68194g = C23268a.m68194g();
        int i14 = this.label;
        ClientSideAnalytics clientSideAnalytics = null;
        if (i14 == 0) {
            ResultKt.m122984b(obj);
            ClientSideAnalytics clientSideAnalytics2 = this.$toastImpression;
            if (clientSideAnalytics2 != null) {
                C68042r.m213549l(this.$tracking, clientSideAnalytics2);
            }
            InterfaceC2728d3 interfaceC2728d3M10860b = this.$snackbarHostState.m10860b();
            if (interfaceC2728d3M10860b != null) {
                interfaceC2728d3M10860b.dismiss();
            }
            C2749h3 c2749h3 = this.$snackbarHostState;
            String text = this.$toastData.getText();
            WishlistToast.Button button = this.$toastData.getButton();
            String primary = (button == null || (wishlistToastButton = button.getWishlistToastButton()) == null) ? null : wishlistToastButton.getPrimary();
            EnumC2739f3 enumC2739f3 = EnumC2739f3.Short;
            this.label = 1;
            obj = c2749h3.m10862d(text, primary, enumC2739f3, this);
            if (obj == objM68194g) {
                return objM68194g;
            }
        } else {
            if (i14 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m122984b(obj);
        }
        int i15 = WhenMappings.$EnumSwitchMapping$0[((EnumC2754i3) obj).ordinal()];
        if (i15 != 1) {
            if (i15 != 2) {
                throw new NoWhenBranchMatchedException();
            }
            Function0<Unit> function0 = this.$onClick;
            if (function0 != null) {
                function0.invoke();
            }
            InterfaceC74590v interfaceC74590v = this.$tracking;
            WishlistToast.Button button2 = this.$toastData.getButton();
            if (button2 != null && (wishlistToastButton2 = button2.getWishlistToastButton()) != null && (action = wishlistToastButton2.getAction()) != null && (uiLinkAction = action.getUiLinkAction()) != null && (analytics = uiLinkAction.getAnalytics()) != null) {
                clientSideAnalytics = analytics.getClientSideAnalytics();
            }
            C68042r.m213549l(interfaceC74590v, clientSideAnalytics);
        }
        return Unit.f159932a;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
        return ((WishlistMutationToastKt$ShowToast$1$1) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
    }
}
