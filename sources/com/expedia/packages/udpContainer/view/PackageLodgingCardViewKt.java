package com.expedia.packages.udpContainer.view;

import android.content.Context;
import androidx.compose.p019ui.platform.AndroidCompositionLocals_androidKt;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.expedia.hotels.utils.UriParameterExtractor;
import com.expedia.packages.common.udp.handler.LodgingCardCallbackEvents;
import com.expedia.packages.common.udp.handler.LodgingCardInteractionHandler;
import com.expedia.packages.data.PackagesConstants;
import com.expedia.packages.network.extensions.PackagesGraphQLExtensions;
import com.expedia.packages.shared.data.PropertyNaturalKey;
import com.expedia.packages.shared.data.ShoppingPathPrimers;
import com.expedia.packages.udp.data.LodgingCardInput;
import com.expedia.packages.udpContainer.viewmodel.PackageUDPContainerEvent;
import com.expedia.packages.udpContainer.viewmodel.PackageUDPContainerViewModel;
import ke.UiLinkAction;
import ke.Uri;
import kotlin.C20520z;
import kotlin.C53512x1;
import kotlin.C53513x2;
import kotlin.InterfaceC53449i1;
import kotlin.InterfaceC53450i2;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import md0.PropertySearchCriteriaInput;
import n93.C53878c;
import oj2.InterfaceC57818k;
import oj2.PackagesError;
import oj2.PackagesErrorButton;
import org.jetbrains.annotations.NotNull;
import p658v0.C76975c;
import rz2.C66903q;
import s72.C68042r;
import tz2.InterfaceC74590v;
import tz2.InterfaceC74591w;
import vj2.C77860b;

/* compiled from: PackageLodgingCardView.kt */
@Metadata(m122959d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\u001a\u001f\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u0002H\u0007¢\u0006\u0004\b\u0005\u0010\u0006\u001a\u001f\u0010\t\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\u0003\u001a\u00020\u0002H\u0000¢\u0006\u0004\b\t\u0010\n¨\u0006\u000b"}, m122960d2 = {"Lcom/expedia/packages/udp/data/LodgingCardInput;", "lodgingCardInput", "Lcom/expedia/packages/udpContainer/viewmodel/PackageUDPContainerViewModel;", "viewModel", "", "PackageLodgingCardView", "(Lcom/expedia/packages/udp/data/LodgingCardInput;Lcom/expedia/packages/udpContainer/viewmodel/PackageUDPContainerViewModel;Landroidx/compose/runtime/a;I)V", "", "link", "errorLinkExtraction", "(Ljava/lang/String;Lcom/expedia/packages/udpContainer/viewmodel/PackageUDPContainerViewModel;)V", "packages_release"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes6.dex */
public final class PackageLodgingCardViewKt {
    public static final void PackageLodgingCardView(@NotNull LodgingCardInput lodgingCardInput, @NotNull final PackageUDPContainerViewModel viewModel, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        InterfaceC3048a interfaceC3048a2;
        final LodgingCardInput lodgingCardInput2;
        ShoppingPathPrimers.PropertyPrimers propertyPrimers;
        PropertyNaturalKey propertyNaturalKey;
        ShoppingPathPrimers.PropertyPrimers propertyPrimers2;
        Intrinsics.checkNotNullParameter(lodgingCardInput, "lodgingCardInput");
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(1789068241);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(lodgingCardInput) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= (i14 & 64) == 0 ? interfaceC3048aMo12172C.mo12268t(viewModel) : interfaceC3048aMo12172C.mo12203Q(viewModel) ? 32 : 16;
        }
        if ((i15 & 19) == 18 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            lodgingCardInput2 = lodgingCardInput;
            interfaceC3048a2 = interfaceC3048aMo12172C;
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(1789068241, i15, -1, "com.expedia.packages.udpContainer.view.PackageLodgingCardView (PackageLodgingCardView.kt:33)");
            }
            interfaceC3048aMo12172C.mo12271u(1683028050);
            C20520z c20520z = new C20520z();
            c20520z.m59846d(interfaceC3048aMo12172C, C20520z.f70476c);
            interfaceC3048aMo12172C.mo12262r();
            final InterfaceC74590v tracking = ((InterfaceC74591w) interfaceC3048aMo12172C.mo12231e(C66903q.m209722U())).getTracking();
            LodgingCardInteractionHandler lodgingCardInteractionHandler = new LodgingCardInteractionHandler();
            interfaceC3048aMo12172C.mo12271u(1683033730);
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            InterfaceC3048a.Companion companion = InterfaceC3048a.INSTANCE;
            if (objMo12199O == companion.m12453a()) {
                objMo12199O = C53513x2.m167685f(Boolean.FALSE, null, 2, null);
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            InterfaceC53449i1 interfaceC53449i1 = (InterfaceC53449i1) objMo12199O;
            interfaceC3048aMo12172C.mo12262r();
            Context context = (Context) interfaceC3048aMo12172C.mo12231e(AndroidCompositionLocals_androidKt.m14820g());
            int i16 = i15;
            ShoppingPathPrimers shoppingPathPrimers = lodgingCardInput.getShoppingPathPrimers();
            PropertySearchCriteriaInput propertySearchCriteriaInput = lodgingCardInput.getPropertySearchCriteriaInput();
            if (propertySearchCriteriaInput == null) {
                lodgingCardInput2 = lodgingCardInput;
                interfaceC3048a2 = interfaceC3048aMo12172C;
            } else {
                boolean z14 = true;
                if (((Boolean) interfaceC53449i1.getValue()).booleanValue()) {
                    interfaceC3048aMo12172C.mo12271u(-1927768448);
                    final PackagesError fallbackErrorCard = (shoppingPathPrimers == null || (propertyPrimers2 = shoppingPathPrimers.getPropertyPrimers()) == null) ? null : propertyPrimers2.getFallbackErrorCard();
                    if (fallbackErrorCard == null) {
                        interfaceC3048a2 = interfaceC3048aMo12172C;
                    } else {
                        interfaceC3048aMo12172C.mo12271u(-1010296104);
                        boolean zMo12203Q = interfaceC3048aMo12172C.mo12203Q(fallbackErrorCard) | interfaceC3048aMo12172C.mo12203Q(tracking);
                        if ((i16 & 112) != 32 && ((i16 & 64) == 0 || !interfaceC3048aMo12172C.mo12203Q(viewModel))) {
                            z14 = false;
                        }
                        boolean z15 = zMo12203Q | z14;
                        Object objMo12199O2 = interfaceC3048aMo12172C.mo12199O();
                        if (z15 || objMo12199O2 == companion.m12453a()) {
                            objMo12199O2 = new Function0() { // from class: com.expedia.packages.udpContainer.view.i
                                @Override // kotlin.jvm.functions.Function0
                                public final Object invoke() {
                                    return PackageLodgingCardViewKt.PackageLodgingCardView$lambda$6$lambda$5$lambda$4$lambda$3(fallbackErrorCard, tracking, viewModel);
                                }
                            };
                            interfaceC3048aMo12172C.mo12187I(objMo12199O2);
                        }
                        interfaceC3048aMo12172C.mo12262r();
                        C77860b.m244798b(fallbackErrorCard, null, (Function0) objMo12199O2, interfaceC3048aMo12172C, PackagesError.f229931f, 2);
                        interfaceC3048a2 = interfaceC3048aMo12172C;
                        Unit unit = Unit.f159932a;
                    }
                    interfaceC3048a2.mo12262r();
                    lodgingCardInput2 = lodgingCardInput;
                } else {
                    interfaceC3048a2 = interfaceC3048aMo12172C;
                    interfaceC3048a2.mo12271u(-1927110814);
                    interfaceC53449i1.setValue(Boolean.FALSE);
                    PackageLodgingCardViewKt$PackageLodgingCardView$1$2 packageLodgingCardViewKt$PackageLodgingCardView$1$2 = new PackageLodgingCardViewKt$PackageLodgingCardView$1$2(shoppingPathPrimers, lodgingCardInput, (shoppingPathPrimers == null || (propertyPrimers = shoppingPathPrimers.getPropertyPrimers()) == null || (propertyNaturalKey = propertyPrimers.getPropertyNaturalKey()) == null) ? null : PackagesGraphQLExtensions.INSTANCE.toPropertyNaturalKeyInput(propertyNaturalKey), propertySearchCriteriaInput, lodgingCardInteractionHandler, c20520z, tracking, context, viewModel, interfaceC53449i1);
                    lodgingCardInput2 = lodgingCardInput;
                    C53878c.m168816a(null, null, null, C76975c.m241308e(-1016362984, true, packageLodgingCardViewKt$PackageLodgingCardView$1$2, interfaceC3048a2, 54), interfaceC3048a2, 3072, 7);
                    interfaceC3048a2.mo12262r();
                }
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048a2.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: com.expedia.packages.udpContainer.view.j
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return PackageLodgingCardViewKt.PackageLodgingCardView$lambda$7(lodgingCardInput2, viewModel, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit PackageLodgingCardView$lambda$6$lambda$5$lambda$4$lambda$3(PackagesError packagesError, InterfaceC74590v interfaceC74590v, PackageUDPContainerViewModel packageUDPContainerViewModel) {
        UiLinkAction action;
        UiLinkAction.Resource resource;
        Uri uri;
        String value;
        InterfaceC57818k errorType = packagesError.getErrorType();
        if (errorType == InterfaceC57818k.c.f229950d || errorType == InterfaceC57818k.c.f229951e) {
            PackagesErrorButton button = packagesError.getButton();
            C68042r.m213549l(interfaceC74590v, button != null ? button.getClientSideAnalytics() : null);
            PackagesErrorButton button2 = packagesError.getButton();
            if (button2 != null && (action = button2.getAction()) != null && (resource = action.getResource()) != null && (uri = resource.getUri()) != null && (value = uri.getValue()) != null) {
                errorLinkExtraction(value, packageUDPContainerViewModel);
            }
        }
        return Unit.f159932a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit PackageLodgingCardView$lambda$7(LodgingCardInput lodgingCardInput, PackageUDPContainerViewModel packageUDPContainerViewModel, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        PackageLodgingCardView(lodgingCardInput, packageUDPContainerViewModel, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    public static final void errorLinkExtraction(@NotNull String link, @NotNull PackageUDPContainerViewModel viewModel) {
        Intrinsics.checkNotNullParameter(link, "link");
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        String orDefault = new UriParameterExtractor(link).extractParameters().getOrDefault("misId", null);
        if (orDefault != null) {
            viewModel.getAction().invoke(new PackageUDPContainerEvent.LodgingCardInteractionEvents(new LodgingCardCallbackEvents.FooterButtonActionClick(PackagesConstants.CHANGE_STAY_ACTION_ID, orDefault)));
        }
    }
}
