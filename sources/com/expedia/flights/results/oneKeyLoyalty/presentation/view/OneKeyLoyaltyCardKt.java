package com.expedia.flights.results.oneKeyLoyalty.presentation.view;

import androidx.compose.foundation.layout.C1998d1;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.platform.C3519q2;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.expedia.bookings.androidcommon.onekeyloyalty.OneKeyLoyaltyActionConstants;
import com.expedia.flights.results.oneKeyLoyalty.domain.OneKeyLoyaltyCardState;
import com.expedia.flights.results.oneKeyLoyalty.presentation.viewmodel.OneKeyLoyaltyViewModel;
import com.expediagroup.egds.components.core.composables.C18436j;
import com.expediagroup.egds.tokens.C18518c;
import kotlin.C53493s2;
import kotlin.C53512x1;
import kotlin.InterfaceC53450i2;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import mj2.C52337m;
import mj2.OneKeyBurnSwitchAction;
import mj2.OneKeyMessagingCardAction;
import okhttp3.internal.p482ws.WebSocketProtocol;
import org.jetbrains.annotations.NotNull;
import p604sw.AndroidOneKeyLoyaltyBannerQuery;
import pq1.C60875j;
import s72.UISPrimePageIdentity;
import sb3.EGDSCardAttributes;
import sb3.EGDSCardContent;
import sb3.EnumC68177b;

/* compiled from: OneKeyLoyaltyCard.kt */
@Metadata(m122959d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0006\u001a/\u0010\u0006\u001a\u00020\u00042\u0006\u0010\u0001\u001a\u00020\u00002\u0016\u0010\u0005\u001a\u0012\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u0003\u0012\u0004\u0012\u00020\u00040\u0002H\u0007¢\u0006\u0004\b\u0006\u0010\u0007\u001a-\u0010\n\u001a\u00020\u00042\u0006\u0010\t\u001a\u00020\b2\u0016\u0010\u0005\u001a\u0012\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u0003\u0012\u0004\u0012\u00020\u00040\u0002¢\u0006\u0004\b\n\u0010\u000b\"\u0014\u0010\f\u001a\u00020\b8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\f\u0010\r¨\u0006\u000e"}, m122960d2 = {"Lcom/expedia/flights/results/oneKeyLoyalty/presentation/viewmodel/OneKeyLoyaltyViewModel;", "viewModel", "Lkotlin/Function1;", "Lcom/expedia/flights/results/oneKeyLoyalty/presentation/view/UiState;", "", "uiEvent", "OneKeyLoyaltyCard", "(Lcom/expedia/flights/results/oneKeyLoyalty/presentation/viewmodel/OneKeyLoyaltyViewModel;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;I)V", "", "resource", "handleEvent", "(Ljava/lang/String;Lkotlin/jvm/functions/Function1;)V", "FSR_TC_LINK", "Ljava/lang/String;", "flights_release"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes5.dex */
public final class OneKeyLoyaltyCardKt {

    @NotNull
    private static final String FSR_TC_LINK = "https://www.expedia.com/lp/b/one-key-price-drop-protection";

    public static final void OneKeyLoyaltyCard(@NotNull final OneKeyLoyaltyViewModel viewModel, @NotNull final Function1<? super UiState<?>, Unit> uiEvent, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        Intrinsics.checkNotNullParameter(uiEvent, "uiEvent");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-607745430);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(viewModel) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(uiEvent) ? 32 : 16;
        }
        if ((i15 & 19) == 18 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-607745430, i15, -1, "com.expedia.flights.results.oneKeyLoyalty.presentation.view.OneKeyLoyaltyCard (OneKeyLoyaltyCard.kt:26)");
            }
            OneKeyLoyaltyCardState oneKeyLoyaltyCardState = (OneKeyLoyaltyCardState) C53493s2.m167615b(viewModel.getUiState(), null, interfaceC3048aMo12172C, 0, 1).getValue();
            if (oneKeyLoyaltyCardState instanceof OneKeyLoyaltyCardState.Empty) {
                interfaceC3048aMo12172C.mo12271u(-2127325438);
                C18436j.m46018h(new EGDSCardAttributes(new EGDSCardContent(false, null, ComposableSingletons$OneKeyLoyaltyCardKt.INSTANCE.m279972getLambda1$flights_release(), 2, null), EnumC68177b.f272713e, null, null, null, false, false, 124, null), null, null, interfaceC3048aMo12172C, EGDSCardAttributes.f272704i, 6);
                interfaceC3048aMo12172C.mo12262r();
            } else if (oneKeyLoyaltyCardState instanceof OneKeyLoyaltyCardState.Loaded) {
                interfaceC3048aMo12172C.mo12271u(-1522260425);
                AndroidOneKeyLoyaltyBannerQuery.OneKeyLoyaltyBanner result = ((OneKeyLoyaltyCardState.Loaded) oneKeyLoyaltyCardState).getResult();
                Modifier modifierM7350m = C1998d1.m7350m(C3519q2.m15206a(Modifier.INSTANCE, "OneKeyFlights"), C18518c.f60317a.m48120B5(interfaceC3048aMo12172C, C18518c.f60318b), 0.0f, 2, null);
                OneKeyBurnSwitchAction oneKeyBurnSwitchAction = new OneKeyBurnSwitchAction(null, 1, null);
                interfaceC3048aMo12172C.mo12271u(-2127304324);
                int i16 = i15 & 112;
                boolean z14 = i16 == 32;
                Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
                if (z14 || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                    objMo12199O = new Function1() { // from class: com.expedia.flights.results.oneKeyLoyalty.presentation.view.a
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return OneKeyLoyaltyCardKt.OneKeyLoyaltyCard$lambda$2$lambda$1(uiEvent, (String) obj);
                        }
                    };
                    interfaceC3048aMo12172C.mo12187I(objMo12199O);
                }
                Function1 function1 = (Function1) objMo12199O;
                interfaceC3048aMo12172C.mo12262r();
                interfaceC3048aMo12172C.mo12271u(-2127298268);
                boolean z15 = i16 == 32;
                Object objMo12199O2 = interfaceC3048aMo12172C.mo12199O();
                if (z15 || objMo12199O2 == InterfaceC3048a.INSTANCE.m12453a()) {
                    objMo12199O2 = new Function1() { // from class: com.expedia.flights.results.oneKeyLoyalty.presentation.view.b
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return OneKeyLoyaltyCardKt.OneKeyLoyaltyCard$lambda$4$lambda$3(uiEvent, (String) obj);
                        }
                    };
                    interfaceC3048aMo12172C.mo12187I(objMo12199O2);
                }
                interfaceC3048aMo12172C.mo12262r();
                C52337m.m164597e(modifierM7350m, result, null, oneKeyBurnSwitchAction, new OneKeyMessagingCardAction(function1, (Function1) objMo12199O2), viewModel.getPageIdentity(), interfaceC3048aMo12172C, (OneKeyBurnSwitchAction.f209540b << 9) | (OneKeyMessagingCardAction.f209596c << 12) | (UISPrimePageIdentity.f272094d << 15), 4);
                interfaceC3048aMo12172C = interfaceC3048aMo12172C;
                interfaceC3048aMo12172C.mo12262r();
            } else {
                if (!(oneKeyLoyaltyCardState instanceof OneKeyLoyaltyCardState.Loading)) {
                    interfaceC3048aMo12172C.mo12271u(-2127328060);
                    interfaceC3048aMo12172C.mo12262r();
                    throw new NoWhenBranchMatchedException();
                }
                interfaceC3048aMo12172C.mo12271u(-2127290277);
                C60875j.m190242r(C3519q2.m15206a(C1998d1.m7350m(Modifier.INSTANCE, C18518c.f60317a.m48120B5(interfaceC3048aMo12172C, C18518c.f60318b), 0.0f, 2, null), "SkeletonLines"), null, null, null, null, 0.0f, null, interfaceC3048aMo12172C, 0, WebSocketProtocol.PAYLOAD_SHORT);
                interfaceC3048aMo12172C = interfaceC3048aMo12172C;
                interfaceC3048aMo12172C.mo12262r();
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: com.expedia.flights.results.oneKeyLoyalty.presentation.view.c
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return OneKeyLoyaltyCardKt.OneKeyLoyaltyCard$lambda$5(viewModel, uiEvent, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit OneKeyLoyaltyCard$lambda$2$lambda$1(Function1 function1, String str) {
        if (str != null) {
            handleEvent(str, function1);
        }
        return Unit.f159932a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit OneKeyLoyaltyCard$lambda$4$lambda$3(Function1 function1, String resource) {
        Intrinsics.checkNotNullParameter(resource, "resource");
        handleEvent(resource, function1);
        return Unit.f159932a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit OneKeyLoyaltyCard$lambda$5(OneKeyLoyaltyViewModel oneKeyLoyaltyViewModel, Function1 function1, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        OneKeyLoyaltyCard(oneKeyLoyaltyViewModel, function1, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    public static final void handleEvent(@NotNull String resource, @NotNull Function1<? super UiState<?>, Unit> uiEvent) {
        Intrinsics.checkNotNullParameter(resource, "resource");
        Intrinsics.checkNotNullParameter(uiEvent, "uiEvent");
        if (StringsKt.m130301U(resource, "/createaccount", false, 2, null) || StringsKt.m130301U(resource, "/signup", false, 2, null)) {
            uiEvent.invoke(new UiState(OneKeyLoyaltyFragment.CREATE_ACCOUNT, new Object()));
            return;
        }
        if (StringsKt.m130301U(resource, "/login", false, 2, null) || StringsKt.m130301U(resource, "/signin", false, 2, null)) {
            uiEvent.invoke(new UiState(OneKeyLoyaltyFragment.SIGN_IN, new Object()));
        } else if (StringsKt.m130301U(resource, OneKeyLoyaltyActionConstants.PRICE_DROP_PROTECTION_INFO, false, 2, null)) {
            uiEvent.invoke(new UiState(OneKeyLoyaltyFragment.PRICE_DROP_PROTECTION_INFO, FSR_TC_LINK));
        } else if (StringsKt.m130301U(resource, OneKeyLoyaltyActionConstants.INSURTECH_PRICE_DROP_PROTECTION_INFO, false, 2, null)) {
            uiEvent.invoke(new UiState(OneKeyLoyaltyFragment.INSURTECH_PRICE_DROP_PROTECTION_INFO, new Object()));
        }
    }
}
