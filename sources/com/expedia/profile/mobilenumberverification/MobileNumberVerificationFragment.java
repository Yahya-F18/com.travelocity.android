package com.expedia.profile.mobilenumberverification;

import android.app.Dialog;
import android.content.res.Configuration;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.compose.foundation.C1882e;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.C2024l;
import androidx.compose.foundation.layout.C2043r1;
import androidx.compose.material.C2733e2;
import androidx.compose.material.C2738f2;
import androidx.compose.material.EnumC2743g2;
import androidx.compose.p019ui.C3093f;
import androidx.compose.p019ui.InterfaceC3070c;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.layout.InterfaceC3321k0;
import androidx.compose.p019ui.node.InterfaceC3377c;
import androidx.compose.p019ui.platform.AndroidCompositionLocals_androidKt;
import androidx.compose.p019ui.platform.C3519q2;
import androidx.compose.p019ui.platform.ComposeView;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import androidx.fragment.app.C4030r0;
import androidx.fragment.app.Fragment;
import androidx.view.AbstractC1524s;
import androidx.view.AbstractC4126q;
import androidx.view.C1527v;
import androidx.view.C4095g1;
import androidx.view.C4098h1;
import androidx.view.C4124p0;
import androidx.view.C4151y;
import androidx.view.DialogC1512k;
import androidx.view.InterfaceC4101i1;
import androidx.view.InterfaceC4121o;
import androidx.view.InterfaceC4149x;
import aw3.InterfaceC5605i0;
import aw3.InterfaceC5606j;
import bd3.AbstractC6422c;
import cd3.AbstractC7990d;
import cd3.EnumC7989c;
import com.expedia.bookings.androidcommon.C10001R;
import com.expedia.bookings.androidcommon.dialog.FullScreenDialogFragment;
import com.expedia.bookings.services.graphql.BexApiContextInputProvider;
import com.expedia.profile.mobilenumberverification.MobileNumberVerificationDestination;
import com.expedia.profile.mobilenumberverification.MobileNumberVerificationEvent;
import com.expedia.profile.mobilenumberverification.MobileNumberVerificationFragment;
import com.expedia.profile.webview.WebviewBuilderSource;
import com.expediagroup.egds.tokens.C18516a;
import com.google.android.libraries.places.api.model.PlaceTypes;
import du3.C23268a;
import hz2.C33416e;
import i82.C33863f0;
import kotlin.AbstractC33737j0;
import kotlin.C33721b0;
import kotlin.C33727e0;
import kotlin.C33743m0;
import kotlin.C33744n;
import kotlin.C33747p;
import kotlin.C33752u;
import kotlin.C33755x;
import kotlin.C33756y;
import kotlin.C53447i;
import kotlin.C53451i3;
import kotlin.C53512x1;
import kotlin.InterfaceC53450i2;
import kotlin.InterfaceC53486r;
import kotlin.KotlinNothingValueException;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import ma.AbstractC46506w0;
import ma3.EnumC46542e;
import md0.ClientInfoInput;
import md0.ContextInput;
import md0.IdentityAddPhoneFormRequestInput;
import md0.IdentityAuthenticateByOTPFormRequestInput;
import md0.IdentityClientContextInput;
import md0.IdentityClientInfoInput;
import md0.ak1;
import md0.mk1;
import md0.pj1;
import md0.y00;
import md0.zl2;
import nd3.EnumC54971t;
import o82.C57156p0;
import okhttp3.internal.p482ws.WebSocketProtocol;
import org.jetbrains.annotations.NotNull;
import p308i3.C33545c;
import p338j7.C36207i;
import p338j7.C36208j;
import p338j7.C36209k;
import p658v0.C76975c;
import p692w4.AbstractC78835a;
import s82.C68079x;
import tz2.InterfaceC74589u;
import xa3.C81911b;
import xv3.C84086k;
import xv3.InterfaceC84103o0;
import za3.C87004d;
import za3.C87005e;

/* compiled from: MobileNumberVerificationFragment.kt */
@Metadata(m122959d1 = {"\u0000 \u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u0000 \\2\u00020\u0001:\u0001\\B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u001f\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\r\u001a\u00020\b2\u0006\u0010\f\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\r\u0010\u000eJ\u000f\u0010\u000f\u001a\u00020\bH\u0003¢\u0006\u0004\b\u000f\u0010\u0010J\u0019\u0010\u0012\u001a\u00020\b2\b\u0010\u0011\u001a\u0004\u0018\u00010\u0004H\u0003¢\u0006\u0004\b\u0012\u0010\u0013J\u0019\u0010\u0014\u001a\u00020\b2\b\u0010\u0011\u001a\u0004\u0018\u00010\u0004H\u0003¢\u0006\u0004\b\u0014\u0010\u0013J\u0019\u0010\u0015\u001a\u00020\b2\b\u0010\u0011\u001a\u0004\u0018\u00010\u0004H\u0003¢\u0006\u0004\b\u0015\u0010\u0013J\u001d\u0010\u0018\u001a\u00020\b2\f\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\b0\u0016H\u0003¢\u0006\u0004\b\u0018\u0010\u0019J\u001d\u0010\u001a\u001a\u00020\b2\f\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\b0\u0016H\u0003¢\u0006\u0004\b\u001a\u0010\u0019J\u001d\u0010\u001b\u001a\u00020\b2\f\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\b0\u0016H\u0003¢\u0006\u0004\b\u001b\u0010\u0019J\u0017\u0010\u001f\u001a\u00020\u001e2\u0006\u0010\u001d\u001a\u00020\u001cH\u0002¢\u0006\u0004\b\u001f\u0010 J-\u0010(\u001a\u0004\u0018\u00010'2\u0006\u0010\"\u001a\u00020!2\b\u0010$\u001a\u0004\u0018\u00010#2\b\u0010&\u001a\u0004\u0018\u00010%H\u0016¢\u0006\u0004\b(\u0010)J\u0019\u0010+\u001a\u00020*2\b\u0010&\u001a\u0004\u0018\u00010%H\u0016¢\u0006\u0004\b+\u0010,J!\u0010-\u001a\u00020\b2\u0006\u0010\f\u001a\u00020'2\b\u0010&\u001a\u0004\u0018\u00010%H\u0016¢\u0006\u0004\b-\u0010.R\"\u00100\u001a\u00020/8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b0\u00101\u001a\u0004\b2\u00103\"\u0004\b4\u00105R\"\u00107\u001a\u0002068\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b7\u00108\u001a\u0004\b9\u0010:\"\u0004\b;\u0010<R(\u0010>\u001a\u00020=8\u0006@\u0006X\u0087.¢\u0006\u0018\n\u0004\b>\u0010?\u0012\u0004\bD\u0010\u0003\u001a\u0004\b@\u0010A\"\u0004\bB\u0010CR\"\u0010F\u001a\u00020E8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\bF\u0010G\u001a\u0004\bH\u0010I\"\u0004\bJ\u0010KR\u001b\u0010Q\u001a\u00020L8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bM\u0010N\u001a\u0004\bO\u0010PR\u0018\u0010S\u001a\u0004\u0018\u00010R8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bS\u0010TR\u0014\u0010V\u001a\u00020U8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bV\u0010WR\u0014\u0010[\u001a\u00020X8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\bY\u0010Z¨\u0006]"}, m122960d2 = {"Lcom/expedia/profile/mobilenumberverification/MobileNumberVerificationFragment;", "Lcom/expedia/bookings/androidcommon/dialog/FullScreenDialogFragment;", "<init>", "()V", "", PlaceTypes.ROUTE, "", "shouldReplaceCurrentDestination", "", "navigateTo", "(Ljava/lang/String;Z)V", "Landroidx/compose/ui/platform/ComposeView;", "view", "setContent", "(Landroidx/compose/ui/platform/ComposeView;)V", "MobileNumberVerificationNavHost", "(Landroidx/compose/runtime/a;I)V", "formContext", "VerifyByOTPContent", "(Ljava/lang/String;Landroidx/compose/runtime/a;I)V", "InputPhoneNumberContent", "ConfirmPhoneNumberContent", "Lkotlin/Function0;", "content", "MobileNumberVerificationSheet", "(Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/a;I)V", "MobileNumberVerificationBottomSheet", "MobileNumberVerificationCenterSheet", "Lmd0/u40;", "contextInput", "Lmd0/sj1;", "getIdentityClientInfoInput", "(Lmd0/u40;)Lmd0/sj1;", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "Landroid/os/Bundle;", "savedInstanceState", "Landroid/view/View;", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", "Landroid/app/Dialog;", "onCreateDialog", "(Landroid/os/Bundle;)Landroid/app/Dialog;", "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "Lcom/expedia/bookings/services/graphql/BexApiContextInputProvider;", "contextInputProvider", "Lcom/expedia/bookings/services/graphql/BexApiContextInputProvider;", "getContextInputProvider", "()Lcom/expedia/bookings/services/graphql/BexApiContextInputProvider;", "setContextInputProvider", "(Lcom/expedia/bookings/services/graphql/BexApiContextInputProvider;)V", "Lcom/expedia/profile/webview/WebviewBuilderSource;", "webviewBuilderSource", "Lcom/expedia/profile/webview/WebviewBuilderSource;", "getWebviewBuilderSource", "()Lcom/expedia/profile/webview/WebviewBuilderSource;", "setWebviewBuilderSource", "(Lcom/expedia/profile/webview/WebviewBuilderSource;)V", "Landroidx/lifecycle/g1$c;", "viewModelFactory", "Landroidx/lifecycle/g1$c;", "getViewModelFactory", "()Landroidx/lifecycle/g1$c;", "setViewModelFactory", "(Landroidx/lifecycle/g1$c;)V", "getViewModelFactory$annotations", "Ltz2/u;", "telemetryProvider", "Ltz2/u;", "getTelemetryProvider", "()Ltz2/u;", "setTelemetryProvider", "(Ltz2/u;)V", "Lcom/expedia/profile/mobilenumberverification/MobileNumberVerificationViewModel;", "viewModel$delegate", "Lkotlin/Lazy;", "getViewModel", "()Lcom/expedia/profile/mobilenumberverification/MobileNumberVerificationViewModel;", "viewModel", "Li7/p;", "navController", "Li7/p;", "Lmd0/zl2;", "pageLocation", "Lmd0/zl2;", "Lmd0/mk1;", "getPageName", "()Lmd0/mk1;", "pageName", "Companion", "profile_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes6.dex */
public final class MobileNumberVerificationFragment extends FullScreenDialogFragment {

    @NotNull
    private static final String PAGE_NAME_KEY = "PAGE_NAME_KEY";

    @NotNull
    public static final String TAG = "MobileNumberVerificationFragment";
    public BexApiContextInputProvider contextInputProvider;
    private C33747p navController;

    @NotNull
    private final zl2 pageLocation;
    public InterfaceC74589u telemetryProvider;

    /* renamed from: viewModel$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy viewModel;
    public C4095g1.c viewModelFactory;
    public WebviewBuilderSource webviewBuilderSource;

    /* renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;

    /* compiled from: MobileNumberVerificationFragment.kt */
    @Metadata(m122959d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0007\u0010\bR\u0014\u0010\n\u001a\u00020\t8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\n\u0010\u000bR\u0014\u0010\f\u001a\u00020\t8\u0006X\u0086T¢\u0006\u0006\n\u0004\b\f\u0010\u000b¨\u0006\r"}, m122960d2 = {"Lcom/expedia/profile/mobilenumberverification/MobileNumberVerificationFragment$Companion;", "", "<init>", "()V", "Lmd0/mk1;", "pageName", "Lcom/expedia/profile/mobilenumberverification/MobileNumberVerificationFragment;", "newInstance", "(Lmd0/mk1;)Lcom/expedia/profile/mobilenumberverification/MobileNumberVerificationFragment;", "", MobileNumberVerificationFragment.PAGE_NAME_KEY, "Ljava/lang/String;", "TAG", "profile_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @JvmStatic
        @NotNull
        public final MobileNumberVerificationFragment newInstance(@NotNull mk1 pageName) {
            Intrinsics.checkNotNullParameter(pageName, "pageName");
            MobileNumberVerificationFragment mobileNumberVerificationFragment = new MobileNumberVerificationFragment();
            mobileNumberVerificationFragment.setArguments(C33545c.m99648b(TuplesKt.m122991a(MobileNumberVerificationFragment.PAGE_NAME_KEY, pageName.getRawValue())));
            return mobileNumberVerificationFragment;
        }

        private Companion() {
        }
    }

    /* compiled from: MobileNumberVerificationFragment.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: com.expedia.profile.mobilenumberverification.MobileNumberVerificationFragment$MobileNumberVerificationCenterSheet$1 */
    public static final class C176741 implements Function2<InterfaceC3048a, Integer, Unit> {
        final /* synthetic */ Function2<InterfaceC3048a, Integer, Unit> $content;
        final /* synthetic */ MobileNumberVerificationFragment this$0;

        /* JADX WARN: Multi-variable type inference failed */
        public C176741(Function2<? super InterfaceC3048a, ? super Integer, Unit> function2, MobileNumberVerificationFragment mobileNumberVerificationFragment) {
            this.$content = function2;
            this.this$0 = mobileNumberVerificationFragment;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$1$lambda$0(MobileNumberVerificationFragment mobileNumberVerificationFragment) {
            mobileNumberVerificationFragment.getViewModel().onClose();
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            invoke(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }

        public final void invoke(InterfaceC3048a interfaceC3048a, int i14) {
            if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(770068171, i14, -1, "com.expedia.profile.mobilenumberverification.MobileNumberVerificationFragment.MobileNumberVerificationCenterSheet.<anonymous> (MobileNumberVerificationFragment.kt:359)");
            }
            AbstractC7990d.c cVar = new AbstractC7990d.c(false, this.$content);
            EnumC7989c enumC7989c = EnumC7989c.f41017g;
            interfaceC3048a.mo12271u(2108273922);
            boolean zMo12203Q = interfaceC3048a.mo12203Q(this.this$0);
            final MobileNumberVerificationFragment mobileNumberVerificationFragment = this.this$0;
            Object objMo12199O = interfaceC3048a.mo12199O();
            if (zMo12203Q || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new Function0() { // from class: com.expedia.profile.mobilenumberverification.n
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return MobileNumberVerificationFragment.C176741.invoke$lambda$1$lambda$0(mobileNumberVerificationFragment);
                    }
                };
                interfaceC3048a.mo12187I(objMo12199O);
            }
            interfaceC3048a.mo12262r();
            C87005e.m273033a(cVar, null, true, enumC7989c, (Function0) objMo12199O, interfaceC3048a, AbstractC7990d.c.f41033d | 3456, 2);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
    }

    /* compiled from: MobileNumberVerificationFragment.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.expedia.profile.mobilenumberverification.MobileNumberVerificationFragment$onViewCreated$1", m123675f = "MobileNumberVerificationFragment.kt", m123676l = {118}, m123677m = "invokeSuspend")
    /* renamed from: com.expedia.profile.mobilenumberverification.MobileNumberVerificationFragment$onViewCreated$1 */
    public static final class C176791 extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {
        int label;

        /* compiled from: MobileNumberVerificationFragment.kt */
        @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
        @DebugMetadata(m123674c = "com.expedia.profile.mobilenumberverification.MobileNumberVerificationFragment$onViewCreated$1$1", m123675f = "MobileNumberVerificationFragment.kt", m123676l = {119}, m123677m = "invokeSuspend")
        /* renamed from: com.expedia.profile.mobilenumberverification.MobileNumberVerificationFragment$onViewCreated$1$1, reason: invalid class name */
        public static final class AnonymousClass1 extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {
            int label;
            final /* synthetic */ MobileNumberVerificationFragment this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public AnonymousClass1(MobileNumberVerificationFragment mobileNumberVerificationFragment, Continuation<? super AnonymousClass1> continuation) {
                super(2, continuation);
                this.this$0 = mobileNumberVerificationFragment;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new AnonymousClass1(this.this$0, continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                Object objM68194g = C23268a.m68194g();
                int i14 = this.label;
                if (i14 == 0) {
                    ResultKt.m122984b(obj);
                    InterfaceC5605i0<MobileNumberVerificationEvent> navigationEvent = this.this$0.getViewModel().getNavigationEvent();
                    final MobileNumberVerificationFragment mobileNumberVerificationFragment = this.this$0;
                    InterfaceC5606j<? super MobileNumberVerificationEvent> interfaceC5606j = new InterfaceC5606j() { // from class: com.expedia.profile.mobilenumberverification.MobileNumberVerificationFragment.onViewCreated.1.1.1
                        @Override // aw3.InterfaceC5606j
                        public /* bridge */ /* synthetic */ Object emit(Object obj2, Continuation continuation) {
                            return emit((MobileNumberVerificationEvent) obj2, (Continuation<? super Unit>) continuation);
                        }

                        public final Object emit(MobileNumberVerificationEvent mobileNumberVerificationEvent, Continuation<? super Unit> continuation) {
                            if (Intrinsics.m123810e(mobileNumberVerificationEvent, MobileNumberVerificationEvent.Close.INSTANCE)) {
                                mobileNumberVerificationFragment.dismiss();
                            } else if (Intrinsics.m123810e(mobileNumberVerificationEvent, MobileNumberVerificationEvent.Back.INSTANCE)) {
                                C33747p c33747p = mobileNumberVerificationFragment.navController;
                                if (c33747p == null || !c33747p.m100283f0()) {
                                    mobileNumberVerificationFragment.dismiss();
                                }
                            } else if (mobileNumberVerificationEvent instanceof MobileNumberVerificationEvent.OpenWebView) {
                                MobileNumberVerificationFragment mobileNumberVerificationFragment2 = mobileNumberVerificationFragment;
                                mobileNumberVerificationFragment2.startActivity(WebviewBuilderSource.DefaultImpls.provide$default(mobileNumberVerificationFragment2.getWebviewBuilderSource(), ((MobileNumberVerificationEvent.OpenWebView) mobileNumberVerificationEvent).getUrl(), false, false, null, null, 30, null));
                            } else {
                                if (!(mobileNumberVerificationEvent instanceof MobileNumberVerificationEvent.NavigateTo)) {
                                    throw new NoWhenBranchMatchedException();
                                }
                                MobileNumberVerificationEvent.NavigateTo navigateTo = (MobileNumberVerificationEvent.NavigateTo) mobileNumberVerificationEvent;
                                mobileNumberVerificationFragment.navigateTo(navigateTo.getRoute(), navigateTo.getShouldReplaceCurrentDestination());
                            }
                            return Unit.f159932a;
                        }
                    };
                    this.label = 1;
                    if (navigationEvent.collect(interfaceC5606j, this) == objM68194g) {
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
                return ((AnonymousClass1) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
            }
        }

        public C176791(Continuation<? super C176791> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return MobileNumberVerificationFragment.this.new C176791(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object objM68194g = C23268a.m68194g();
            int i14 = this.label;
            if (i14 == 0) {
                ResultKt.m122984b(obj);
                InterfaceC4149x viewLifecycleOwner = MobileNumberVerificationFragment.this.getViewLifecycleOwner();
                Intrinsics.checkNotNullExpressionValue(viewLifecycleOwner, "getViewLifecycleOwner(...)");
                AbstractC4126q.b bVar = AbstractC4126q.b.STARTED;
                AnonymousClass1 anonymousClass1 = new AnonymousClass1(MobileNumberVerificationFragment.this, null);
                this.label = 1;
                if (C4124p0.m18742b(viewLifecycleOwner, bVar, anonymousClass1, this) == objM68194g) {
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
            return ((C176791) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    public MobileNumberVerificationFragment() {
        Function0 function0 = new Function0() { // from class: com.expedia.profile.mobilenumberverification.f
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return this.f54764d.getViewModelFactory();
            }
        };
        final Function0<Fragment> function02 = new Function0<Fragment>() { // from class: com.expedia.profile.mobilenumberverification.MobileNumberVerificationFragment$special$$inlined$viewModels$default$1
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final Fragment invoke() {
                return this;
            }
        };
        final Lazy lazyM122955a = LazyKt__LazyJVMKt.m122955a(LazyThreadSafetyMode.f159891f, new Function0<InterfaceC4101i1>() { // from class: com.expedia.profile.mobilenumberverification.MobileNumberVerificationFragment$special$$inlined$viewModels$default$2
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final InterfaceC4101i1 invoke() {
                return (InterfaceC4101i1) function02.invoke();
            }
        });
        final Function0 function03 = null;
        this.viewModel = C4030r0.m18440b(this, Reflection.m123839c(MobileNumberVerificationViewModel.class), new Function0<C4098h1>() { // from class: com.expedia.profile.mobilenumberverification.MobileNumberVerificationFragment$special$$inlined$viewModels$default$3
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final C4098h1 invoke() {
                C4098h1 viewModelStore = C4030r0.m18441c(lazyM122955a).getViewModelStore();
                Intrinsics.checkNotNullExpressionValue(viewModelStore, "owner.viewModelStore");
                return viewModelStore;
            }
        }, new Function0<AbstractC78835a>() { // from class: com.expedia.profile.mobilenumberverification.MobileNumberVerificationFragment$special$$inlined$viewModels$default$4
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final AbstractC78835a invoke() {
                AbstractC78835a abstractC78835a;
                Function0 function04 = function03;
                if (function04 != null && (abstractC78835a = (AbstractC78835a) function04.invoke()) != null) {
                    return abstractC78835a;
                }
                InterfaceC4101i1 interfaceC4101i1M18441c = C4030r0.m18441c(lazyM122955a);
                InterfaceC4121o interfaceC4121o = interfaceC4101i1M18441c instanceof InterfaceC4121o ? (InterfaceC4121o) interfaceC4101i1M18441c : null;
                AbstractC78835a defaultViewModelCreationExtras = interfaceC4121o != null ? interfaceC4121o.getDefaultViewModelCreationExtras() : null;
                return defaultViewModelCreationExtras == null ? AbstractC78835a.a.f323498b : defaultViewModelCreationExtras;
            }
        }, function0);
        this.pageLocation = zl2.f207724t;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void ConfirmPhoneNumberContent(String str, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        final String str2;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-258417073);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12268t(str) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(this) ? 32 : 16;
        }
        if ((i15 & 19) == 18 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            str2 = str;
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-258417073, i15, -1, "com.expedia.profile.mobilenumberverification.MobileNumberVerificationFragment.ConfirmPhoneNumberContent (MobileNumberVerificationFragment.kt:296)");
            }
            ContextInput contextInput = getContextInputProvider().getContextInput();
            interfaceC3048aMo12172C.mo12271u(-948211779);
            boolean zMo12268t = interfaceC3048aMo12172C.mo12268t(contextInput);
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            if (zMo12268t || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = getIdentityClientInfoInput(contextInput);
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            IdentityClientInfoInput identityClientInfoInput = (IdentityClientInfoInput) objMo12199O;
            interfaceC3048aMo12172C.mo12262r();
            Modifier modifierM15206a = C3519q2.m15206a(Modifier.INSTANCE, MobileNumberVerificationTestTags.CONFIRM_PHONE_NUMBER);
            InterfaceC3321k0 interfaceC3321k0M7207h = BoxKt.m7207h(InterfaceC3070c.INSTANCE.m12812o(), false);
            int iM167445a = C53447i.m167445a(interfaceC3048aMo12172C, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048aMo12172C.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048aMo12172C, modifierM15206a);
            InterfaceC3377c.Companion companion = InterfaceC3377c.INSTANCE;
            Function0<InterfaceC3377c> function0M14357a = companion.m14357a();
            if (interfaceC3048aMo12172C.mo12178E() == null) {
                C53447i.m167447c();
            }
            interfaceC3048aMo12172C.mo12250n();
            if (interfaceC3048aMo12172C.mo12169B()) {
                interfaceC3048aMo12172C.mo12213V(function0M14357a);
            } else {
                interfaceC3048aMo12172C.mo12241j();
            }
            InterfaceC3048a interfaceC3048aM167455a = C53451i3.m167455a(interfaceC3048aMo12172C);
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7207h, companion.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, companion.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b = companion.m14358b();
            if (interfaceC3048aM167455a.mo12169B() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
                interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
                interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
            }
            C53451i3.m167457c(interfaceC3048aM167455a, modifierM12883f, companion.m14362f());
            C2024l c2024l = C2024l.f10204a;
            str2 = str;
            C68079x.m213693x(contextInput, identityClientInfoInput, new IdentityClientContextInput(AbstractC46506w0.INSTANCE.m146518b(y00.f206477g), null, 2, null), null, null, str2, getViewModel(), null, interfaceC3048aMo12172C, (i15 << 15) & 458752, 152);
            interfaceC3048aMo12172C.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: com.expedia.profile.mobilenumberverification.g
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return MobileNumberVerificationFragment.ConfirmPhoneNumberContent$lambda$30(this.f54765d, str2, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ConfirmPhoneNumberContent$lambda$30(MobileNumberVerificationFragment mobileNumberVerificationFragment, String str, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        mobileNumberVerificationFragment.ConfirmPhoneNumberContent(str, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void InputPhoneNumberContent(final String str, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        AbstractC46506w0 abstractC46506w0M146517a;
        AbstractC46506w0 abstractC46506w0M146517a2;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(1872011141);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12268t(str) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(this) ? 32 : 16;
        }
        if ((i15 & 19) == 18 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(1872011141, i15, -1, "com.expedia.profile.mobilenumberverification.MobileNumberVerificationFragment.InputPhoneNumberContent (MobileNumberVerificationFragment.kt:257)");
            }
            ContextInput contextInput = getContextInputProvider().getContextInput();
            interfaceC3048aMo12172C.mo12271u(1563414471);
            boolean zMo12268t = interfaceC3048aMo12172C.mo12268t(contextInput);
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            if (zMo12268t || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = getIdentityClientInfoInput(contextInput);
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            IdentityClientInfoInput identityClientInfoInput = (IdentityClientInfoInput) objMo12199O;
            interfaceC3048aMo12172C.mo12262r();
            interfaceC3048aMo12172C.mo12271u(1563418510);
            boolean z14 = (i15 & 14) == 4;
            Object objMo12199O2 = interfaceC3048aMo12172C.mo12199O();
            if (z14 || objMo12199O2 == InterfaceC3048a.INSTANCE.m12453a()) {
                ak1 value = getViewModel().getFlowType().getValue();
                if (value == null || (abstractC46506w0M146517a = AbstractC46506w0.INSTANCE.m146518b(value)) == null) {
                    abstractC46506w0M146517a = AbstractC46506w0.INSTANCE.m146517a();
                }
                AbstractC46506w0.Companion companion = AbstractC46506w0.INSTANCE;
                AbstractC46506w0.Present presentM146518b = companion.m146518b(getViewModel().getLoginType().getValue());
                AbstractC46506w0.Present presentM146518b2 = companion.m146518b(getPageName());
                if (str == null || (abstractC46506w0M146517a2 = companion.m146518b(str)) == null) {
                    abstractC46506w0M146517a2 = companion.m146517a();
                }
                objMo12199O2 = new IdentityAddPhoneFormRequestInput(abstractC46506w0M146517a, presentM146518b, abstractC46506w0M146517a2, presentM146518b2);
                interfaceC3048aMo12172C.mo12187I(objMo12199O2);
            }
            IdentityAddPhoneFormRequestInput identityAddPhoneFormRequestInput = (IdentityAddPhoneFormRequestInput) objMo12199O2;
            interfaceC3048aMo12172C.mo12262r();
            Modifier modifierM15206a = C3519q2.m15206a(Modifier.INSTANCE, MobileNumberVerificationTestTags.INPUT_PHONE_NUMBER);
            InterfaceC3321k0 interfaceC3321k0M7207h = BoxKt.m7207h(InterfaceC3070c.INSTANCE.m12812o(), false);
            int iM167445a = C53447i.m167445a(interfaceC3048aMo12172C, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048aMo12172C.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048aMo12172C, modifierM15206a);
            InterfaceC3377c.Companion companion2 = InterfaceC3377c.INSTANCE;
            Function0<InterfaceC3377c> function0M14357a = companion2.m14357a();
            if (interfaceC3048aMo12172C.mo12178E() == null) {
                C53447i.m167447c();
            }
            interfaceC3048aMo12172C.mo12250n();
            if (interfaceC3048aMo12172C.mo12169B()) {
                interfaceC3048aMo12172C.mo12213V(function0M14357a);
            } else {
                interfaceC3048aMo12172C.mo12241j();
            }
            InterfaceC3048a interfaceC3048aM167455a = C53451i3.m167455a(interfaceC3048aMo12172C);
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7207h, companion2.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, companion2.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b = companion2.m14358b();
            if (interfaceC3048aM167455a.mo12169B() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
                interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
                interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
            }
            C53451i3.m167457c(interfaceC3048aM167455a, modifierM12883f, companion2.m14362f());
            C2024l c2024l = C2024l.f10204a;
            AbstractC46506w0.Companion companion3 = AbstractC46506w0.INSTANCE;
            C57156p0.m178112e0(contextInput, identityClientInfoInput, new IdentityClientContextInput(companion3.m146518b(y00.f206477g), companion3.m146518b(this.pageLocation)), identityAddPhoneFormRequestInput, null, null, false, getViewModel(), null, interfaceC3048aMo12172C, 1572864, 304);
            interfaceC3048aMo12172C.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: com.expedia.profile.mobilenumberverification.k
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return MobileNumberVerificationFragment.InputPhoneNumberContent$lambda$27(this.f54774d, str, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit InputPhoneNumberContent$lambda$27(MobileNumberVerificationFragment mobileNumberVerificationFragment, String str, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        mobileNumberVerificationFragment.InputPhoneNumberContent(str, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    private final void MobileNumberVerificationBottomSheet(final Function2<? super InterfaceC3048a, ? super Integer, Unit> function2, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-1962321427);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(function2) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(this) ? 32 : 16;
        }
        if ((i15 & 19) == 18 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1962321427, i15, -1, "com.expedia.profile.mobilenumberverification.MobileNumberVerificationFragment.MobileNumberVerificationBottomSheet (MobileNumberVerificationFragment.kt:330)");
            }
            EnumC2743g2 enumC2743g2 = EnumC2743g2.Expanded;
            interfaceC3048aMo12172C.mo12271u(-1225057258);
            boolean zMo12203Q = interfaceC3048aMo12172C.mo12203Q(this);
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            if (zMo12203Q || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new Function1() { // from class: com.expedia.profile.mobilenumberverification.l
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return Boolean.valueOf(MobileNumberVerificationFragment.MobileNumberVerificationBottomSheet$lambda$33$lambda$32(this.f54777d, (EnumC2743g2) obj));
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            interfaceC3048aMo12172C.mo12262r();
            C87004d.m273024e(new AbstractC7990d.c(false, function2), null, C2733e2.m10779j(enumC2743g2, null, (Function1) objMo12199O, false, interfaceC3048aMo12172C, 6, 10), false, false, false, null, interfaceC3048aMo12172C, AbstractC7990d.c.f41033d | 27648 | (C2738f2.f14586e << 6), 98);
            interfaceC3048aMo12172C = interfaceC3048aMo12172C;
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: com.expedia.profile.mobilenumberverification.m
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return MobileNumberVerificationFragment.MobileNumberVerificationBottomSheet$lambda$34(this.f54778d, function2, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean MobileNumberVerificationBottomSheet$lambda$33$lambda$32(MobileNumberVerificationFragment mobileNumberVerificationFragment, EnumC2743g2 state) {
        Intrinsics.checkNotNullParameter(state, "state");
        if (state != EnumC2743g2.Hidden) {
            return true;
        }
        mobileNumberVerificationFragment.getViewModel().onClose();
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit MobileNumberVerificationBottomSheet$lambda$34(MobileNumberVerificationFragment mobileNumberVerificationFragment, Function2 function2, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        mobileNumberVerificationFragment.MobileNumberVerificationBottomSheet(function2, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    private final void MobileNumberVerificationCenterSheet(final Function2<? super InterfaceC3048a, ? super Integer, Unit> function2, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-485948797);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(function2) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(this) ? 32 : 16;
        }
        if ((i15 & 19) == 18 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-485948797, i15, -1, "com.expedia.profile.mobilenumberverification.MobileNumberVerificationFragment.MobileNumberVerificationCenterSheet (MobileNumberVerificationFragment.kt:354)");
            }
            C81911b.m259384a(AbstractC6422c.c.f33429a, C2043r1.m7571f(Modifier.INSTANCE, 0.0f, 1, null), C76975c.m241308e(770068171, true, new C176741(function2, this), interfaceC3048aMo12172C, 54), interfaceC3048aMo12172C, AbstractC6422c.c.f33430b | 432, 0);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: com.expedia.profile.mobilenumberverification.b
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return MobileNumberVerificationFragment.MobileNumberVerificationCenterSheet$lambda$35(this.f54756d, function2, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit MobileNumberVerificationCenterSheet$lambda$35(MobileNumberVerificationFragment mobileNumberVerificationFragment, Function2 function2, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        mobileNumberVerificationFragment.MobileNumberVerificationCenterSheet(function2, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void MobileNumberVerificationNavHost(InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-1433156421);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(this) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i15 & 3) == 2 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1433156421, i15, -1, "com.expedia.profile.mobilenumberverification.MobileNumberVerificationFragment.MobileNumberVerificationNavHost (MobileNumberVerificationFragment.kt:172)");
            }
            final C33721b0 c33721b0M108295e = C36208j.m108295e(new AbstractC33737j0[0], interfaceC3048aMo12172C, 0);
            this.navController = c33721b0M108295e;
            interfaceC3048aMo12172C.mo12271u(-900582101);
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            if (objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                final MobileNumberVerificationDestination.InputPhoneNumberDestination inputPhoneNumberDestination = MobileNumberVerificationDestination.InputPhoneNumberDestination.INSTANCE;
                C33756y c33756y = new C33756y(c33721b0M108295e.get_navigatorProvider(), inputPhoneNumberDestination.getRoutePattern(), null);
                final MobileNumberVerificationDestination.VerifyByOTPDestination verifyByOTPDestination = MobileNumberVerificationDestination.VerifyByOTPDestination.INSTANCE;
                C36207i.m108290b(c33756y, verifyByOTPDestination.getRoutePattern(), verifyByOTPDestination.getArguments(), null, C76975c.m241306c(-968424223, true, new Function3<C33744n, InterfaceC3048a, Integer, Unit>() { // from class: com.expedia.profile.mobilenumberverification.MobileNumberVerificationFragment$MobileNumberVerificationNavHost$navGraph$1$1$1$1
                    @Override // kotlin.jvm.functions.Function3
                    public /* bridge */ /* synthetic */ Unit invoke(C33744n c33744n, InterfaceC3048a interfaceC3048a2, Integer num) {
                        invoke(c33744n, interfaceC3048a2, num.intValue());
                        return Unit.f159932a;
                    }

                    public final void invoke(C33744n backStack, InterfaceC3048a interfaceC3048a2, int i16) {
                        Intrinsics.checkNotNullParameter(backStack, "backStack");
                        if (C3049b.m12463J()) {
                            C3049b.m12472S(-968424223, i16, -1, "com.expedia.profile.mobilenumberverification.MobileNumberVerificationFragment.MobileNumberVerificationNavHost.<anonymous>.<anonymous>.<anonymous>.<anonymous> (MobileNumberVerificationFragment.kt:185)");
                        }
                        Bundle arguments = backStack.getArguments();
                        this.VerifyByOTPContent(arguments != null ? arguments.getString(verifyByOTPDestination.getFormContextArgumentKey(), null) : null, interfaceC3048a2, 0);
                        if (C3049b.m12463J()) {
                            C3049b.m12471R();
                        }
                    }
                }), 4, null);
                C36207i.m108290b(c33756y, inputPhoneNumberDestination.getRoutePattern(), inputPhoneNumberDestination.getArguments(), null, C76975c.m241306c(968842138, true, new Function3<C33744n, InterfaceC3048a, Integer, Unit>() { // from class: com.expedia.profile.mobilenumberverification.MobileNumberVerificationFragment$MobileNumberVerificationNavHost$navGraph$1$1$2$1
                    @Override // kotlin.jvm.functions.Function3
                    public /* bridge */ /* synthetic */ Unit invoke(C33744n c33744n, InterfaceC3048a interfaceC3048a2, Integer num) {
                        invoke(c33744n, interfaceC3048a2, num.intValue());
                        return Unit.f159932a;
                    }

                    public final void invoke(C33744n backStack, InterfaceC3048a interfaceC3048a2, int i16) {
                        Intrinsics.checkNotNullParameter(backStack, "backStack");
                        if (C3049b.m12463J()) {
                            C3049b.m12472S(968842138, i16, -1, "com.expedia.profile.mobilenumberverification.MobileNumberVerificationFragment.MobileNumberVerificationNavHost.<anonymous>.<anonymous>.<anonymous>.<anonymous> (MobileNumberVerificationFragment.kt:194)");
                        }
                        Bundle arguments = backStack.getArguments();
                        this.InputPhoneNumberContent(arguments != null ? arguments.getString(inputPhoneNumberDestination.getFormContextArgumentKey(), null) : null, interfaceC3048a2, 0);
                        if (C3049b.m12463J()) {
                            C3049b.m12471R();
                        }
                    }
                }), 4, null);
                final MobileNumberVerificationDestination.ConfirmPhoneNumberDestination confirmPhoneNumberDestination = MobileNumberVerificationDestination.ConfirmPhoneNumberDestination.INSTANCE;
                C36207i.m108290b(c33756y, confirmPhoneNumberDestination.getRoutePattern(), confirmPhoneNumberDestination.getArguments(), null, C76975c.m241306c(-2113351421, true, new Function3<C33744n, InterfaceC3048a, Integer, Unit>() { // from class: com.expedia.profile.mobilenumberverification.MobileNumberVerificationFragment$MobileNumberVerificationNavHost$navGraph$1$1$3$1
                    @Override // kotlin.jvm.functions.Function3
                    public /* bridge */ /* synthetic */ Unit invoke(C33744n c33744n, InterfaceC3048a interfaceC3048a2, Integer num) {
                        invoke(c33744n, interfaceC3048a2, num.intValue());
                        return Unit.f159932a;
                    }

                    public final void invoke(C33744n backStack, InterfaceC3048a interfaceC3048a2, int i16) {
                        Intrinsics.checkNotNullParameter(backStack, "backStack");
                        if (C3049b.m12463J()) {
                            C3049b.m12472S(-2113351421, i16, -1, "com.expedia.profile.mobilenumberverification.MobileNumberVerificationFragment.MobileNumberVerificationNavHost.<anonymous>.<anonymous>.<anonymous>.<anonymous> (MobileNumberVerificationFragment.kt:203)");
                        }
                        Bundle arguments = backStack.getArguments();
                        this.ConfirmPhoneNumberContent(arguments != null ? arguments.getString(confirmPhoneNumberDestination.getFormContextArgumentKey(), null) : null, interfaceC3048a2, 0);
                        if (C3049b.m12463J()) {
                            C3049b.m12471R();
                        }
                    }
                }), 4, null);
                objMo12199O = c33756y.mo100406a();
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            final C33755x c33755x = (C33755x) objMo12199O;
            interfaceC3048aMo12172C.mo12262r();
            MobileNumberVerificationSheet(C76975c.m241308e(-489333395, true, new Function2<InterfaceC3048a, Integer, Unit>() { // from class: com.expedia.profile.mobilenumberverification.MobileNumberVerificationFragment.MobileNumberVerificationNavHost.1
                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a2, Integer num) {
                    invoke(interfaceC3048a2, num.intValue());
                    return Unit.f159932a;
                }

                public final void invoke(InterfaceC3048a interfaceC3048a2, int i16) {
                    if ((i16 & 3) == 2 && interfaceC3048a2.mo12229d()) {
                        interfaceC3048a2.mo12256p();
                        return;
                    }
                    if (C3049b.m12463J()) {
                        C3049b.m12472S(-489333395, i16, -1, "com.expedia.profile.mobilenumberverification.MobileNumberVerificationFragment.MobileNumberVerificationNavHost.<anonymous> (MobileNumberVerificationFragment.kt:211)");
                    }
                    Modifier modifierM6778d = C1882e.m6778d(C2043r1.m7571f(Modifier.INSTANCE, 0.0f, 1, null), C18516a.f60310a.m46865F0(interfaceC3048a2, C18516a.f60311b), null, 2, null);
                    C33721b0 c33721b0 = c33721b0M108295e;
                    C33755x c33755x2 = c33755x;
                    InterfaceC3321k0 interfaceC3321k0M7207h = BoxKt.m7207h(InterfaceC3070c.INSTANCE.m12812o(), false);
                    int iM167445a = C53447i.m167445a(interfaceC3048a2, 0);
                    InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048a2.mo12239i();
                    Modifier modifierM12883f = C3093f.m12883f(interfaceC3048a2, modifierM6778d);
                    InterfaceC3377c.Companion companion = InterfaceC3377c.INSTANCE;
                    Function0<InterfaceC3377c> function0M14357a = companion.m14357a();
                    if (interfaceC3048a2.mo12178E() == null) {
                        C53447i.m167447c();
                    }
                    interfaceC3048a2.mo12250n();
                    if (interfaceC3048a2.mo12169B()) {
                        interfaceC3048a2.mo12213V(function0M14357a);
                    } else {
                        interfaceC3048a2.mo12241j();
                    }
                    InterfaceC3048a interfaceC3048aM167455a = C53451i3.m167455a(interfaceC3048a2);
                    C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7207h, companion.m14361e());
                    C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, companion.m14363g());
                    Function2<InterfaceC3377c, Integer, Unit> function2M14358b = companion.m14358b();
                    if (interfaceC3048aM167455a.mo12169B() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
                        interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
                        interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
                    }
                    C53451i3.m167457c(interfaceC3048aM167455a, modifierM12883f, companion.m14362f());
                    C2024l c2024l = C2024l.f10204a;
                    C36209k.m108299a(c33721b0, c33755x2, null, interfaceC3048a2, 0, 4);
                    interfaceC3048a2.mo12244l();
                    if (C3049b.m12463J()) {
                        C3049b.m12471R();
                    }
                }
            }, interfaceC3048aMo12172C, 54), interfaceC3048aMo12172C, ((i15 << 3) & 112) | 6);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: com.expedia.profile.mobilenumberverification.h
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return MobileNumberVerificationFragment.MobileNumberVerificationNavHost$lambda$13(this.f54768d, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit MobileNumberVerificationNavHost$lambda$13(MobileNumberVerificationFragment mobileNumberVerificationFragment, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        mobileNumberVerificationFragment.MobileNumberVerificationNavHost(interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    private final void MobileNumberVerificationSheet(final Function2<? super InterfaceC3048a, ? super Integer, Unit> function2, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(1851839128);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(function2) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(this) ? 32 : 16;
        }
        if ((i15 & 19) == 18 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(1851839128, i15, -1, "com.expedia.profile.mobilenumberverification.MobileNumberVerificationFragment.MobileNumberVerificationSheet (MobileNumberVerificationFragment.kt:317)");
            }
            if (((Configuration) interfaceC3048aMo12172C.mo12231e(AndroidCompositionLocals_androidKt.m14819f())).screenWidthDp < EnumC46542e.f187004e.getCom.expediagroup.ui.platform.mojo.protocol.model.LayoutFlexItemElement.JSON_PROPERTY_MAX_WIDTH java.lang.String()) {
                interfaceC3048aMo12172C.mo12271u(-651166591);
                MobileNumberVerificationBottomSheet(function2, interfaceC3048aMo12172C, i15 & WebSocketProtocol.PAYLOAD_SHORT);
                interfaceC3048aMo12172C.mo12262r();
            } else {
                interfaceC3048aMo12172C.mo12271u(-651093183);
                MobileNumberVerificationCenterSheet(function2, interfaceC3048aMo12172C, i15 & WebSocketProtocol.PAYLOAD_SHORT);
                interfaceC3048aMo12172C.mo12262r();
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: com.expedia.profile.mobilenumberverification.j
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return MobileNumberVerificationFragment.MobileNumberVerificationSheet$lambda$31(this.f54771d, function2, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit MobileNumberVerificationSheet$lambda$31(MobileNumberVerificationFragment mobileNumberVerificationFragment, Function2 function2, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        mobileNumberVerificationFragment.MobileNumberVerificationSheet(function2, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void VerifyByOTPContent(final String str, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        AbstractC46506w0 abstractC46506w0M146517a;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(1475030679);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12268t(str) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(this) ? 32 : 16;
        }
        if ((i15 & 19) == 18 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(1475030679, i15, -1, "com.expedia.profile.mobilenumberverification.MobileNumberVerificationFragment.VerifyByOTPContent (MobileNumberVerificationFragment.kt:227)");
            }
            Modifier modifierM15206a = C3519q2.m15206a(Modifier.INSTANCE, MobileNumberVerificationTestTags.VERIFY_BY_OTP);
            InterfaceC3321k0 interfaceC3321k0M7207h = BoxKt.m7207h(InterfaceC3070c.INSTANCE.m12812o(), false);
            int iM167445a = C53447i.m167445a(interfaceC3048aMo12172C, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048aMo12172C.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048aMo12172C, modifierM15206a);
            InterfaceC3377c.Companion companion = InterfaceC3377c.INSTANCE;
            Function0<InterfaceC3377c> function0M14357a = companion.m14357a();
            if (interfaceC3048aMo12172C.mo12178E() == null) {
                C53447i.m167447c();
            }
            interfaceC3048aMo12172C.mo12250n();
            if (interfaceC3048aMo12172C.mo12169B()) {
                interfaceC3048aMo12172C.mo12213V(function0M14357a);
            } else {
                interfaceC3048aMo12172C.mo12241j();
            }
            InterfaceC3048a interfaceC3048aM167455a = C53451i3.m167455a(interfaceC3048aMo12172C);
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7207h, companion.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, companion.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b = companion.m14358b();
            if (interfaceC3048aM167455a.mo12169B() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
                interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
                interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
            }
            C53451i3.m167457c(interfaceC3048aM167455a, modifierM12883f, companion.m14362f());
            C2024l c2024l = C2024l.f10204a;
            interfaceC3048aMo12172C.mo12271u(1702064213);
            boolean z14 = (i15 & 14) == 4;
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            if (z14 || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                if (str == null || (abstractC46506w0M146517a = AbstractC46506w0.INSTANCE.m146518b(str)) == null) {
                    abstractC46506w0M146517a = AbstractC46506w0.INSTANCE.m146517a();
                }
                IdentityAuthenticateByOTPFormRequestInput identityAuthenticateByOTPFormRequestInput = new IdentityAuthenticateByOTPFormRequestInput(null, null, null, null, abstractC46506w0M146517a, 15, null);
                interfaceC3048aMo12172C.mo12187I(identityAuthenticateByOTPFormRequestInput);
                objMo12199O = identityAuthenticateByOTPFormRequestInput;
            }
            IdentityAuthenticateByOTPFormRequestInput identityAuthenticateByOTPFormRequestInput2 = (IdentityAuthenticateByOTPFormRequestInput) objMo12199O;
            interfaceC3048aMo12172C.mo12262r();
            interfaceC3048aMo12172C.mo12271u(1702075720);
            Object objMo12199O2 = interfaceC3048aMo12172C.mo12199O();
            if (objMo12199O2 == InterfaceC3048a.INSTANCE.m12453a()) {
                AbstractC46506w0.Companion companion2 = AbstractC46506w0.INSTANCE;
                objMo12199O2 = new IdentityClientContextInput(companion2.m146518b(y00.f206477g), companion2.m146518b(this.pageLocation));
                interfaceC3048aMo12172C.mo12187I(objMo12199O2);
            }
            interfaceC3048aMo12172C.mo12262r();
            C33863f0.m100614H(getContextInputProvider().getContextInput(), (IdentityClientContextInput) objMo12199O2, identityAuthenticateByOTPFormRequestInput2, getViewModel(), null, EnumC54971t.f217476f, null, null, null, interfaceC3048aMo12172C, 196608, 464);
            interfaceC3048aMo12172C.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: com.expedia.profile.mobilenumberverification.c
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return MobileNumberVerificationFragment.VerifyByOTPContent$lambda$19(this.f54759d, str, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit VerifyByOTPContent$lambda$19(MobileNumberVerificationFragment mobileNumberVerificationFragment, String str, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        mobileNumberVerificationFragment.VerifyByOTPContent(str, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    private final IdentityClientInfoInput getIdentityClientInfoInput(ContextInput contextInput) {
        AbstractC46506w0<String> abstractC46506w0M163145b;
        ClientInfoInput clientInfoInputM146515a = contextInput.m158959c().m146515a();
        String strM146515a = null;
        String name = clientInfoInputM146515a != null ? clientInfoInputM146515a.getName() : null;
        if (name == null) {
            name = "";
        }
        ClientInfoInput clientInfoInputM146515a2 = contextInput.m158959c().m146515a();
        if (clientInfoInputM146515a2 != null && (abstractC46506w0M163145b = clientInfoInputM146515a2.m163145b()) != null) {
            strM146515a = abstractC46506w0M163145b.m146515a();
        }
        if (strM146515a == null) {
            strM146515a = "";
        }
        return new IdentityClientInfoInput(name, strM146515a, pj1.f197784g, contextInput.getDevice().getType().name(), contextInput.getDevice().getType(), AbstractC46506w0.INSTANCE.m146518b(this.pageLocation));
    }

    private final mk1 getPageName() {
        String string;
        mk1 mk1VarM153894b;
        Bundle arguments = getArguments();
        return (arguments == null || (string = arguments.getString(PAGE_NAME_KEY)) == null || (mk1VarM153894b = mk1.INSTANCE.m153894b(string)) == null) ? mk1.f195780i : mk1VarM153894b;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final MobileNumberVerificationViewModel getViewModel() {
        return (MobileNumberVerificationViewModel) this.viewModel.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void navigateTo(String route, final boolean shouldReplaceCurrentDestination) {
        final C33747p c33747p = this.navController;
        if (c33747p != null) {
            c33747p.m100279a0(route, new Function1() { // from class: com.expedia.profile.mobilenumberverification.d
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return MobileNumberVerificationFragment.navigateTo$lambda$6$lambda$5(c33747p, shouldReplaceCurrentDestination, (C33727e0) obj);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit navigateTo$lambda$6$lambda$5(C33747p c33747p, boolean z14, C33727e0 navigate) {
        Intrinsics.checkNotNullParameter(navigate, "$this$navigate");
        C33752u c33752uM100252C = c33747p.m100252C();
        Integer numValueOf = c33752uM100252C != null ? Integer.valueOf(c33752uM100252C.getId()) : null;
        if (z14 && numValueOf != null) {
            navigate.m100084c(numValueOf.intValue(), new Function1() { // from class: com.expedia.profile.mobilenumberverification.e
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return MobileNumberVerificationFragment.navigateTo$lambda$6$lambda$5$lambda$4((C33743m0) obj);
                }
            });
        }
        return Unit.f159932a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit navigateTo$lambda$6$lambda$5$lambda$4(C33743m0 popUpTo) {
        Intrinsics.checkNotNullParameter(popUpTo, "$this$popUpTo");
        popUpTo.m100208c(true);
        return Unit.f159932a;
    }

    @JvmStatic
    @NotNull
    public static final MobileNumberVerificationFragment newInstance(@NotNull mk1 mk1Var) {
        return INSTANCE.newInstance(mk1Var);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit onCreateDialog$lambda$3$lambda$2(MobileNumberVerificationFragment mobileNumberVerificationFragment, AbstractC1524s addCallback) {
        Intrinsics.checkNotNullParameter(addCallback, "$this$addCallback");
        mobileNumberVerificationFragment.getViewModel().onBackButtonClicked();
        return Unit.f159932a;
    }

    private final void setContent(ComposeView view) {
        view.setContent(C76975c.m241306c(1308053754, true, new Function2<InterfaceC3048a, Integer, Unit>() { // from class: com.expedia.profile.mobilenumberverification.MobileNumberVerificationFragment.setContent.1
            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
                invoke(interfaceC3048a, num.intValue());
                return Unit.f159932a;
            }

            public final void invoke(InterfaceC3048a interfaceC3048a, int i14) {
                if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                    interfaceC3048a.mo12256p();
                    return;
                }
                if (C3049b.m12463J()) {
                    C3049b.m12472S(1308053754, i14, -1, "com.expedia.profile.mobilenumberverification.MobileNumberVerificationFragment.setContent.<anonymous> (MobileNumberVerificationFragment.kt:163)");
                }
                final MobileNumberVerificationFragment mobileNumberVerificationFragment = MobileNumberVerificationFragment.this;
                kotlin.Function0.m31514c(C76975c.m241308e(2008679269, true, new Function2<InterfaceC3048a, Integer, Unit>() { // from class: com.expedia.profile.mobilenumberverification.MobileNumberVerificationFragment.setContent.1.1
                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a2, Integer num) {
                        invoke(interfaceC3048a2, num.intValue());
                        return Unit.f159932a;
                    }

                    public final void invoke(InterfaceC3048a interfaceC3048a2, int i15) {
                        if ((i15 & 3) == 2 && interfaceC3048a2.mo12229d()) {
                            interfaceC3048a2.mo12256p();
                            return;
                        }
                        if (C3049b.m12463J()) {
                            C3049b.m12472S(2008679269, i15, -1, "com.expedia.profile.mobilenumberverification.MobileNumberVerificationFragment.setContent.<anonymous>.<anonymous> (MobileNumberVerificationFragment.kt:164)");
                        }
                        C33416e c33416e = C33416e.f126056a;
                        final MobileNumberVerificationFragment mobileNumberVerificationFragment2 = mobileNumberVerificationFragment;
                        c33416e.m99020b(C76975c.m241308e(-1037687539, true, new Function2<InterfaceC3048a, Integer, Unit>() { // from class: com.expedia.profile.mobilenumberverification.MobileNumberVerificationFragment.setContent.1.1.1
                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a3, Integer num) {
                                invoke(interfaceC3048a3, num.intValue());
                                return Unit.f159932a;
                            }

                            public final void invoke(InterfaceC3048a interfaceC3048a3, int i16) {
                                if ((i16 & 3) == 2 && interfaceC3048a3.mo12229d()) {
                                    interfaceC3048a3.mo12256p();
                                    return;
                                }
                                if (C3049b.m12463J()) {
                                    C3049b.m12472S(-1037687539, i16, -1, "com.expedia.profile.mobilenumberverification.MobileNumberVerificationFragment.setContent.<anonymous>.<anonymous>.<anonymous> (MobileNumberVerificationFragment.kt:165)");
                                }
                                mobileNumberVerificationFragment2.MobileNumberVerificationNavHost(interfaceC3048a3, 0);
                                if (C3049b.m12463J()) {
                                    C3049b.m12471R();
                                }
                            }
                        }, interfaceC3048a2, 54), interfaceC3048a2, (C33416e.f126058c << 3) | 6);
                        if (C3049b.m12463J()) {
                            C3049b.m12471R();
                        }
                    }
                }, interfaceC3048a, 54), interfaceC3048a, 6);
                if (C3049b.m12463J()) {
                    C3049b.m12471R();
                }
            }
        }));
    }

    @NotNull
    public final BexApiContextInputProvider getContextInputProvider() {
        BexApiContextInputProvider bexApiContextInputProvider = this.contextInputProvider;
        if (bexApiContextInputProvider != null) {
            return bexApiContextInputProvider;
        }
        Intrinsics.m123828w("contextInputProvider");
        return null;
    }

    @NotNull
    public final InterfaceC74589u getTelemetryProvider() {
        InterfaceC74589u interfaceC74589u = this.telemetryProvider;
        if (interfaceC74589u != null) {
            return interfaceC74589u;
        }
        Intrinsics.m123828w("telemetryProvider");
        return null;
    }

    @NotNull
    public final C4095g1.c getViewModelFactory() {
        C4095g1.c cVar = this.viewModelFactory;
        if (cVar != null) {
            return cVar;
        }
        Intrinsics.m123828w("viewModelFactory");
        return null;
    }

    @NotNull
    public final WebviewBuilderSource getWebviewBuilderSource() {
        WebviewBuilderSource webviewBuilderSource = this.webviewBuilderSource;
        if (webviewBuilderSource != null) {
            return webviewBuilderSource;
        }
        Intrinsics.m123828w("webviewBuilderSource");
        return null;
    }

    @Override // com.expedia.bookings.androidcommon.dialog.FullScreenDialogFragment, androidx.fragment.app.DialogInterfaceOnCancelListenerC4017l
    @NotNull
    public Dialog onCreateDialog(Bundle savedInstanceState) {
        Dialog dialogOnCreateDialog = super.onCreateDialog(savedInstanceState);
        Intrinsics.m123813h(dialogOnCreateDialog, "null cannot be cast to non-null type androidx.activity.ComponentDialog");
        C1527v.m4823b(((DialogC1512k) dialogOnCreateDialog).getOnBackPressedDispatcher(), this, false, new Function1() { // from class: com.expedia.profile.mobilenumberverification.i
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return MobileNumberVerificationFragment.onCreateDialog$lambda$3$lambda$2(this.f54770d, (AbstractC1524s) obj);
            }
        }, 2, null);
        return dialogOnCreateDialog;
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(@NotNull LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        return inflater.inflate(C10001R.layout.compose_view_layout, container, false);
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(@NotNull View view, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, savedInstanceState);
        setContent((ComposeView) view);
        InterfaceC4149x viewLifecycleOwner = getViewLifecycleOwner();
        Intrinsics.checkNotNullExpressionValue(viewLifecycleOwner, "getViewLifecycleOwner(...)");
        C84086k.m264625d(C4151y.m18797a(viewLifecycleOwner), null, null, new C176791(null), 3, null);
    }

    public final void setContextInputProvider(@NotNull BexApiContextInputProvider bexApiContextInputProvider) {
        Intrinsics.checkNotNullParameter(bexApiContextInputProvider, "<set-?>");
        this.contextInputProvider = bexApiContextInputProvider;
    }

    public final void setTelemetryProvider(@NotNull InterfaceC74589u interfaceC74589u) {
        Intrinsics.checkNotNullParameter(interfaceC74589u, "<set-?>");
        this.telemetryProvider = interfaceC74589u;
    }

    public final void setViewModelFactory(@NotNull C4095g1.c cVar) {
        Intrinsics.checkNotNullParameter(cVar, "<set-?>");
        this.viewModelFactory = cVar;
    }

    public final void setWebviewBuilderSource(@NotNull WebviewBuilderSource webviewBuilderSource) {
        Intrinsics.checkNotNullParameter(webviewBuilderSource, "<set-?>");
        this.webviewBuilderSource = webviewBuilderSource;
    }

    public static /* synthetic */ void getViewModelFactory$annotations() {
    }
}
