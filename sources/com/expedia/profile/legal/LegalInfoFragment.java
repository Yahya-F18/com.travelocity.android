package com.expedia.profile.legal;

import android.content.res.Resources;
import android.os.Bundle;
import android.view.View;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import androidx.view.AbstractC4126q;
import androidx.view.C4124p0;
import androidx.view.C4151y;
import androidx.view.InterfaceC4149x;
import aw3.InterfaceC5605i0;
import aw3.InterfaceC5606j;
import com.expedia.bookings.server.EndpointProviderInterface;
import com.expedia.bookings.services.graphql.BexApiContextInputProvider;
import com.expedia.profile.common.NavEvent;
import com.expedia.profile.dashboard.UniversalProfileContextProvider;
import com.expedia.profile.fragment.SharedUIFragment;
import com.expedia.profile.legal.actionhandler.LegalActionHandler;
import com.expedia.profile.utils.UrlUtil;
import com.expedia.profile.webview.WebviewBuilderSource;
import du3.C23268a;
import kotlin.C33747p;
import kotlin.KotlinNothingValueException;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import md0.UniversalProfileAdditionalTravelerContextInput;
import org.jetbrains.annotations.NotNull;
import ow1.C58458j;
import p373k7.C38792d;
import p658v0.C76975c;
import xv3.C84086k;
import xv3.InterfaceC84103o0;

/* compiled from: LegalInfoFragment.kt */
@Metadata(m122959d1 = {"\u0000X\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J!\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0016¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\u000b\u001a\u00020\bH\u0017¢\u0006\u0004\b\u000b\u0010\fR\"\u0010\u000e\u001a\u00020\r8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b\u000e\u0010\u000f\u001a\u0004\b\u0010\u0010\u0011\"\u0004\b\u0012\u0010\u0013R\"\u0010\u0015\u001a\u00020\u00148\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018\"\u0004\b\u0019\u0010\u001aR\"\u0010\u001c\u001a\u00020\u001b8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u001e\u0010\u001f\"\u0004\b \u0010!R\"\u0010#\u001a\u00020\"8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b#\u0010$\u001a\u0004\b%\u0010&\"\u0004\b'\u0010(R\"\u0010*\u001a\u00020)8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b*\u0010+\u001a\u0004\b,\u0010-\"\u0004\b.\u0010/R\"\u00101\u001a\u0002008\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b1\u00102\u001a\u0004\b3\u00104\"\u0004\b5\u00106R\"\u00108\u001a\u0002078\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b8\u00109\u001a\u0004\b:\u0010;\"\u0004\b<\u0010=¨\u0006>"}, m122960d2 = {"Lcom/expedia/profile/legal/LegalInfoFragment;", "Lcom/expedia/profile/fragment/SharedUIFragment;", "<init>", "()V", "Landroid/view/View;", "view", "Landroid/os/Bundle;", "savedInstanceState", "", "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "View", "(Landroidx/compose/runtime/a;I)V", "Lcom/expedia/profile/legal/actionhandler/LegalActionHandler;", "actionHandler", "Lcom/expedia/profile/legal/actionhandler/LegalActionHandler;", "getActionHandler", "()Lcom/expedia/profile/legal/actionhandler/LegalActionHandler;", "setActionHandler", "(Lcom/expedia/profile/legal/actionhandler/LegalActionHandler;)V", "Lcom/expedia/bookings/services/graphql/BexApiContextInputProvider;", "contextInputProvider", "Lcom/expedia/bookings/services/graphql/BexApiContextInputProvider;", "getContextInputProvider", "()Lcom/expedia/bookings/services/graphql/BexApiContextInputProvider;", "setContextInputProvider", "(Lcom/expedia/bookings/services/graphql/BexApiContextInputProvider;)V", "Lcom/expedia/profile/dashboard/UniversalProfileContextProvider;", "upContextProvider", "Lcom/expedia/profile/dashboard/UniversalProfileContextProvider;", "getUpContextProvider", "()Lcom/expedia/profile/dashboard/UniversalProfileContextProvider;", "setUpContextProvider", "(Lcom/expedia/profile/dashboard/UniversalProfileContextProvider;)V", "Lmd0/hs4;", "upAdditionalTravelerContextInput", "Lmd0/hs4;", "getUpAdditionalTravelerContextInput", "()Lmd0/hs4;", "setUpAdditionalTravelerContextInput", "(Lmd0/hs4;)V", "Lcom/expedia/profile/webview/WebviewBuilderSource;", "webviewBuilderSource", "Lcom/expedia/profile/webview/WebviewBuilderSource;", "getWebviewBuilderSource", "()Lcom/expedia/profile/webview/WebviewBuilderSource;", "setWebviewBuilderSource", "(Lcom/expedia/profile/webview/WebviewBuilderSource;)V", "Lcom/expedia/bookings/server/EndpointProviderInterface;", "endPointProvider", "Lcom/expedia/bookings/server/EndpointProviderInterface;", "getEndPointProvider", "()Lcom/expedia/bookings/server/EndpointProviderInterface;", "setEndPointProvider", "(Lcom/expedia/bookings/server/EndpointProviderInterface;)V", "Lcom/expedia/profile/utils/UrlUtil;", "urlUtil", "Lcom/expedia/profile/utils/UrlUtil;", "getUrlUtil", "()Lcom/expedia/profile/utils/UrlUtil;", "setUrlUtil", "(Lcom/expedia/profile/utils/UrlUtil;)V", "profile_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes6.dex */
public final class LegalInfoFragment extends SharedUIFragment {
    public static final int $stable = 8;
    public LegalActionHandler actionHandler;
    public BexApiContextInputProvider contextInputProvider;
    public EndpointProviderInterface endPointProvider;
    public UniversalProfileAdditionalTravelerContextInput upAdditionalTravelerContextInput;
    public UniversalProfileContextProvider upContextProvider;
    public UrlUtil urlUtil;
    public WebviewBuilderSource webviewBuilderSource;

    /* compiled from: LegalInfoFragment.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.expedia.profile.legal.LegalInfoFragment$onViewCreated$1", m123675f = "LegalInfoFragment.kt", m123676l = {49}, m123677m = "invokeSuspend")
    /* renamed from: com.expedia.profile.legal.LegalInfoFragment$onViewCreated$1 */
    public static final class C176671 extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {
        int label;

        /* compiled from: LegalInfoFragment.kt */
        @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
        @DebugMetadata(m123674c = "com.expedia.profile.legal.LegalInfoFragment$onViewCreated$1$1", m123675f = "LegalInfoFragment.kt", m123676l = {50}, m123677m = "invokeSuspend")
        /* renamed from: com.expedia.profile.legal.LegalInfoFragment$onViewCreated$1$1, reason: invalid class name */
        public static final class AnonymousClass1 extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {
            int label;
            final /* synthetic */ LegalInfoFragment this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public AnonymousClass1(LegalInfoFragment legalInfoFragment, Continuation<? super AnonymousClass1> continuation) {
                super(2, continuation);
                this.this$0 = legalInfoFragment;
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
                    InterfaceC5605i0<NavEvent> navigationEvent = this.this$0.getActionHandler().getNavigationEvent();
                    final LegalInfoFragment legalInfoFragment = this.this$0;
                    InterfaceC5606j<? super NavEvent> interfaceC5606j = new InterfaceC5606j() { // from class: com.expedia.profile.legal.LegalInfoFragment.onViewCreated.1.1.1
                        @Override // aw3.InterfaceC5606j
                        public /* bridge */ /* synthetic */ Object emit(Object obj2, Continuation continuation) {
                            return emit((NavEvent) obj2, (Continuation<? super Unit>) continuation);
                        }

                        public final Object emit(NavEvent navEvent, Continuation<? super Unit> continuation) {
                            C33747p c33747pM115975a = C38792d.m115975a(legalInfoFragment);
                            if (Intrinsics.m123810e(navEvent, NavEvent.Back.INSTANCE)) {
                                if (!c33747pM115975a.m100283f0()) {
                                    legalInfoFragment.requireActivity().getOnBackPressedDispatcher().m4808l();
                                }
                            } else if (navEvent instanceof NavEvent.NavById) {
                                c33747pM115975a.m100267O(((NavEvent.NavById) navEvent).getResId());
                            } else if (navEvent instanceof NavEvent.NavByIntent) {
                                legalInfoFragment.startActivity(((NavEvent.NavByIntent) navEvent).getIntent());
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

        public C176671(Continuation<? super C176671> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return LegalInfoFragment.this.new C176671(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object objM68194g = C23268a.m68194g();
            int i14 = this.label;
            if (i14 == 0) {
                ResultKt.m122984b(obj);
                InterfaceC4149x viewLifecycleOwner = LegalInfoFragment.this.getViewLifecycleOwner();
                Intrinsics.checkNotNullExpressionValue(viewLifecycleOwner, "getViewLifecycleOwner(...)");
                AbstractC4126q.b bVar = AbstractC4126q.b.STARTED;
                AnonymousClass1 anonymousClass1 = new AnonymousClass1(LegalInfoFragment.this, null);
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
            return ((C176671) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    @Override // com.expedia.profile.fragment.SharedUIFragment
    public void View(InterfaceC3048a interfaceC3048a, int i14) {
        interfaceC3048a.mo12271u(1406197258);
        if (C3049b.m12463J()) {
            C3049b.m12472S(1406197258, i14, -1, "com.expedia.profile.legal.LegalInfoFragment.View (LegalInfoFragment.kt:71)");
        }
        getUiWrapper().Display(C76975c.m241308e(-1351570029, true, new Function2<InterfaceC3048a, Integer, Unit>() { // from class: com.expedia.profile.legal.LegalInfoFragment.View.1
            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a2, Integer num) throws Resources.NotFoundException {
                invoke(interfaceC3048a2, num.intValue());
                return Unit.f159932a;
            }

            public final void invoke(InterfaceC3048a interfaceC3048a2, int i15) throws Resources.NotFoundException {
                if ((i15 & 3) == 2 && interfaceC3048a2.mo12229d()) {
                    interfaceC3048a2.mo12256p();
                    return;
                }
                if (C3049b.m12463J()) {
                    C3049b.m12472S(-1351570029, i15, -1, "com.expedia.profile.legal.LegalInfoFragment.View.<anonymous> (LegalInfoFragment.kt:73)");
                }
                C58458j.m182729j(LegalInfoFragment.this.getContextInputProvider().getContextInput(), LegalInfoFragment.this.getUpAdditionalTravelerContextInput(), LegalInfoFragment.this.getUpContextProvider().getClientInfoInput(), LegalInfoFragment.this.getActionHandler(), null, null, interfaceC3048a2, 0, 48);
                if (C3049b.m12463J()) {
                    C3049b.m12471R();
                }
            }
        }, interfaceC3048a, 54), interfaceC3048a, 6);
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12262r();
    }

    @NotNull
    public final LegalActionHandler getActionHandler() {
        LegalActionHandler legalActionHandler = this.actionHandler;
        if (legalActionHandler != null) {
            return legalActionHandler;
        }
        Intrinsics.m123828w("actionHandler");
        return null;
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
    public final EndpointProviderInterface getEndPointProvider() {
        EndpointProviderInterface endpointProviderInterface = this.endPointProvider;
        if (endpointProviderInterface != null) {
            return endpointProviderInterface;
        }
        Intrinsics.m123828w("endPointProvider");
        return null;
    }

    @NotNull
    public final UniversalProfileAdditionalTravelerContextInput getUpAdditionalTravelerContextInput() {
        UniversalProfileAdditionalTravelerContextInput universalProfileAdditionalTravelerContextInput = this.upAdditionalTravelerContextInput;
        if (universalProfileAdditionalTravelerContextInput != null) {
            return universalProfileAdditionalTravelerContextInput;
        }
        Intrinsics.m123828w("upAdditionalTravelerContextInput");
        return null;
    }

    @NotNull
    public final UniversalProfileContextProvider getUpContextProvider() {
        UniversalProfileContextProvider universalProfileContextProvider = this.upContextProvider;
        if (universalProfileContextProvider != null) {
            return universalProfileContextProvider;
        }
        Intrinsics.m123828w("upContextProvider");
        return null;
    }

    @NotNull
    public final UrlUtil getUrlUtil() {
        UrlUtil urlUtil = this.urlUtil;
        if (urlUtil != null) {
            return urlUtil;
        }
        Intrinsics.m123828w("urlUtil");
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

    @Override // com.expedia.profile.fragment.SharedUIFragment, androidx.fragment.app.Fragment
    public void onViewCreated(@NotNull View view, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, savedInstanceState);
        InterfaceC4149x viewLifecycleOwner = getViewLifecycleOwner();
        Intrinsics.checkNotNullExpressionValue(viewLifecycleOwner, "getViewLifecycleOwner(...)");
        C84086k.m264625d(C4151y.m18797a(viewLifecycleOwner), null, null, new C176671(null), 3, null);
    }

    public final void setActionHandler(@NotNull LegalActionHandler legalActionHandler) {
        Intrinsics.checkNotNullParameter(legalActionHandler, "<set-?>");
        this.actionHandler = legalActionHandler;
    }

    public final void setContextInputProvider(@NotNull BexApiContextInputProvider bexApiContextInputProvider) {
        Intrinsics.checkNotNullParameter(bexApiContextInputProvider, "<set-?>");
        this.contextInputProvider = bexApiContextInputProvider;
    }

    public final void setEndPointProvider(@NotNull EndpointProviderInterface endpointProviderInterface) {
        Intrinsics.checkNotNullParameter(endpointProviderInterface, "<set-?>");
        this.endPointProvider = endpointProviderInterface;
    }

    public final void setUpAdditionalTravelerContextInput(@NotNull UniversalProfileAdditionalTravelerContextInput universalProfileAdditionalTravelerContextInput) {
        Intrinsics.checkNotNullParameter(universalProfileAdditionalTravelerContextInput, "<set-?>");
        this.upAdditionalTravelerContextInput = universalProfileAdditionalTravelerContextInput;
    }

    public final void setUpContextProvider(@NotNull UniversalProfileContextProvider universalProfileContextProvider) {
        Intrinsics.checkNotNullParameter(universalProfileContextProvider, "<set-?>");
        this.upContextProvider = universalProfileContextProvider;
    }

    public final void setUrlUtil(@NotNull UrlUtil urlUtil) {
        Intrinsics.checkNotNullParameter(urlUtil, "<set-?>");
        this.urlUtil = urlUtil;
    }

    public final void setWebviewBuilderSource(@NotNull WebviewBuilderSource webviewBuilderSource) {
        Intrinsics.checkNotNullParameter(webviewBuilderSource, "<set-?>");
        this.webviewBuilderSource = webviewBuilderSource;
    }
}
