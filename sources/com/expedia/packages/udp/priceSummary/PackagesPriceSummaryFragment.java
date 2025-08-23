package com.expedia.packages.udp.priceSummary;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.compose.p019ui.InterfaceC3070c;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import androidx.fragment.app.Fragment;
import com.expedia.android.design.component.UDSToolbar;
import com.expedia.bookings.androidcommon.utils.AccessibilityUtil;
import com.expedia.bookings.androidcommon.utils.C10637Ui;
import com.expedia.bookings.androidcommon.utils.FragmentBackPress;
import com.expedia.bookings.data.pricepresentation.PricePresentationReassuranceCard;
import com.expedia.flights.databinding.PackagesPriceSummaryBinding;
import com.expedia.packages.data.PackagesConstants;
import com.expedia.packages.data.PricePresentationDialogData;
import e43.C23948c;
import kotlin.Function0;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import ma.AbstractC46506w0;
import oi2.C57547s;
import org.jetbrains.annotations.NotNull;
import p658v0.C76975c;
import pi2.GraphicsLayer;
import sw3.AbstractC70099b;
import vk2.C78002x0;

/* compiled from: PackagesPriceSummaryFragment.kt */
@Metadata(m122959d1 = {"\u0000`\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0007\u0018\u00002\u00020\u00012\u00020\u0002B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u000f\u0010\u0006\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u0006\u0010\u0004J\u0019\u0010\t\u001a\u00020\u00052\b\u0010\b\u001a\u0004\u0018\u00010\u0007H\u0002¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\u000b\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u000b\u0010\u0004J\u0019\u0010\u000e\u001a\u00020\u00052\b\u0010\r\u001a\u0004\u0018\u00010\fH\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ+\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0011\u001a\u00020\u00102\b\u0010\u0013\u001a\u0004\u0018\u00010\u00122\b\u0010\u0015\u001a\u0004\u0018\u00010\u0014H\u0016¢\u0006\u0004\b\u0017\u0010\u0018J!\u0010\u001a\u001a\u00020\u00052\u0006\u0010\u0019\u001a\u00020\u00162\b\u0010\u0015\u001a\u0004\u0018\u00010\u0014H\u0016¢\u0006\u0004\b\u001a\u0010\u001bJ\u000f\u0010\u001d\u001a\u00020\u001cH\u0016¢\u0006\u0004\b\u001d\u0010\u001eR\"\u0010 \u001a\u00020\u001f8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b \u0010!\u001a\u0004\b\"\u0010#\"\u0004\b$\u0010%R\"\u0010'\u001a\u00020&8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b'\u0010(\u001a\u0004\b)\u0010*\"\u0004\b+\u0010,R\u0018\u0010.\u001a\u0004\u0018\u00010-8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b.\u0010/R\u0014\u00102\u001a\u00020-8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b0\u00101¨\u00063"}, m122960d2 = {"Lcom/expedia/packages/udp/priceSummary/PackagesPriceSummaryFragment;", "Landroidx/fragment/app/Fragment;", "Lcom/expedia/bookings/androidcommon/utils/FragmentBackPress;", "<init>", "()V", "", "setupToolbar", "", "totalPrice", "setupKlarna", "(Ljava/lang/String;)V", "setupDialog", "Lcom/expedia/bookings/data/pricepresentation/PricePresentationReassuranceCard;", "data", "setupReassuranceBadge", "(Lcom/expedia/bookings/data/pricepresentation/PricePresentationReassuranceCard;)V", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "Landroid/os/Bundle;", "savedInstanceState", "Landroid/view/View;", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", "view", "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "", "onBackPressed", "()Z", "Lcom/expedia/packages/udp/priceSummary/PackagesPriceSummaryFragmentViewModel;", "viewModel", "Lcom/expedia/packages/udp/priceSummary/PackagesPriceSummaryFragmentViewModel;", "getViewModel", "()Lcom/expedia/packages/udp/priceSummary/PackagesPriceSummaryFragmentViewModel;", "setViewModel", "(Lcom/expedia/packages/udp/priceSummary/PackagesPriceSummaryFragmentViewModel;)V", "Le43/c;", "priceTableItemViewFactory", "Le43/c;", "getPriceTableItemViewFactory", "()Le43/c;", "setPriceTableItemViewFactory", "(Le43/c;)V", "Lcom/expedia/flights/databinding/PackagesPriceSummaryBinding;", "_binding", "Lcom/expedia/flights/databinding/PackagesPriceSummaryBinding;", "getBinding", "()Lcom/expedia/flights/databinding/PackagesPriceSummaryBinding;", "binding", "packages_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes6.dex */
public final class PackagesPriceSummaryFragment extends Fragment implements FragmentBackPress {
    public static final int $stable = 8;
    private PackagesPriceSummaryBinding _binding;
    public C23948c priceTableItemViewFactory;
    public PackagesPriceSummaryFragmentViewModel viewModel;

    private final PackagesPriceSummaryBinding getBinding() {
        PackagesPriceSummaryBinding packagesPriceSummaryBinding = this._binding;
        Intrinsics.m123812g(packagesPriceSummaryBinding);
        return packagesPriceSummaryBinding;
    }

    private final void setupDialog() {
        LinearLayout linearLayout = getBinding().priceTableContainer;
        C23948c priceTableItemViewFactory = getPriceTableItemViewFactory();
        LinearLayout root = getBinding().getRoot();
        Intrinsics.m123813h(root, "null cannot be cast to non-null type android.view.ViewGroup");
        linearLayout.addView(priceTableItemViewFactory.m70419a(root, getViewModel().getPriceTableViewModel()));
    }

    private final void setupKlarna(final String totalPrice) {
        if (totalPrice != null) {
            getBinding().klarnaViewDivider.setVisibility(0);
            getBinding().klarnaBannerView.setContent(C76975c.m241306c(735895919, true, new Function2<InterfaceC3048a, Integer, Unit>() { // from class: com.expedia.packages.udp.priceSummary.PackagesPriceSummaryFragment$setupKlarna$1$1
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
                        C3049b.m12472S(735895919, i14, -1, "com.expedia.packages.udp.priceSummary.PackagesPriceSummaryFragment.setupKlarna.<anonymous>.<anonymous> (PackagesPriceSummaryFragment.kt:74)");
                    }
                    final String str = totalPrice;
                    Function0.m31516e(C76975c.m241308e(859721109, true, new Function2<InterfaceC3048a, Integer, Unit>() { // from class: com.expedia.packages.udp.priceSummary.PackagesPriceSummaryFragment$setupKlarna$1$1.1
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
                                C3049b.m12472S(859721109, i15, -1, "com.expedia.packages.udp.priceSummary.PackagesPriceSummaryFragment.setupKlarna.<anonymous>.<anonymous>.<anonymous> (PackagesPriceSummaryFragment.kt:75)");
                            }
                            AbstractC46506w0.Companion companion = AbstractC46506w0.INSTANCE;
                            C57547s.m179756b(null, companion.m146517a(), companion.m146518b(str), null, null, null, false, null, null, null, new GraphicsLayer(0.0f, 0.0f, 0.0f, 0.0f, 15, null), InterfaceC3070c.INSTANCE.m12808k(), interfaceC3048a2, 0, GraphicsLayer.f239572e | 48, 1017);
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
    }

    private final void setupReassuranceBadge(final PricePresentationReassuranceCard data) {
        if (data != null) {
            getBinding().reassuranceBadgeView.setContent(C76975c.m241306c(-1418014828, true, new Function2<InterfaceC3048a, Integer, Unit>() { // from class: com.expedia.packages.udp.priceSummary.PackagesPriceSummaryFragment$setupReassuranceBadge$1$1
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
                        C3049b.m12472S(-1418014828, i14, -1, "com.expedia.packages.udp.priceSummary.PackagesPriceSummaryFragment.setupReassuranceBadge.<anonymous>.<anonymous> (PackagesPriceSummaryFragment.kt:94)");
                    }
                    final PricePresentationReassuranceCard pricePresentationReassuranceCard = data;
                    Function0.m31516e(C76975c.m241308e(-2125159378, true, new Function2<InterfaceC3048a, Integer, Unit>() { // from class: com.expedia.packages.udp.priceSummary.PackagesPriceSummaryFragment$setupReassuranceBadge$1$1.1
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
                                C3049b.m12472S(-2125159378, i15, -1, "com.expedia.packages.udp.priceSummary.PackagesPriceSummaryFragment.setupReassuranceBadge.<anonymous>.<anonymous>.<anonymous> (PackagesPriceSummaryFragment.kt:95)");
                            }
                            String header = pricePresentationReassuranceCard.getHeader();
                            String message = pricePresentationReassuranceCard.getMessage();
                            String iconId = pricePresentationReassuranceCard.getIconId();
                            String iconUrl = pricePresentationReassuranceCard.getIconUrl();
                            String background = pricePresentationReassuranceCard.getBackground();
                            C78002x0.m245153b(header, message, iconId, null, iconUrl, background != null ? PricePresentationFragmentExtensionsKt.toEGDSCardBackground(background) : null, pricePresentationReassuranceCard.getShowBorder(), interfaceC3048a2, 0, 8);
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
        } else {
            getBinding().reassuranceBadgeView.setVisibility(8);
        }
    }

    private final void setupToolbar() {
        UDSToolbar uDSToolbar = getBinding().packagesPriceSummaryToolbar;
        uDSToolbar.setToolbarTitle(getViewModel().getToolBarTitle());
        uDSToolbar.setNavigationOnClickListener(new View.OnClickListener() { // from class: com.expedia.packages.udp.priceSummary.a
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                PackagesPriceSummaryFragment.setupToolbar$lambda$2$lambda$1(this.f53990d, view);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void setupToolbar$lambda$2$lambda$1(PackagesPriceSummaryFragment packagesPriceSummaryFragment, View view) {
        packagesPriceSummaryFragment.getViewModel().trackCloseAnalytics();
        packagesPriceSummaryFragment.requireActivity().getOnBackPressedDispatcher().m4808l();
    }

    @NotNull
    public final C23948c getPriceTableItemViewFactory() {
        C23948c c23948c = this.priceTableItemViewFactory;
        if (c23948c != null) {
            return c23948c;
        }
        Intrinsics.m123828w("priceTableItemViewFactory");
        return null;
    }

    @NotNull
    public final PackagesPriceSummaryFragmentViewModel getViewModel() {
        PackagesPriceSummaryFragmentViewModel packagesPriceSummaryFragmentViewModel = this.viewModel;
        if (packagesPriceSummaryFragmentViewModel != null) {
            return packagesPriceSummaryFragmentViewModel;
        }
        Intrinsics.m123828w("viewModel");
        return null;
    }

    @Override // com.expedia.bookings.androidcommon.utils.FragmentBackPress
    public boolean onBackPressed() {
        return true;
    }

    @Override // androidx.fragment.app.Fragment
    @NotNull
    public View onCreateView(@NotNull LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        PricePresentationDialogData pricePresentationDialogData;
        String string;
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        C10637Ui.setFullScreen(getContext(), false);
        this._binding = PackagesPriceSummaryBinding.inflate(inflater, container, false);
        Bundle arguments = getArguments();
        if (arguments == null || (string = arguments.getString(PackagesConstants.PACKAGES_PRICE_SUMMARY_DATA)) == null) {
            pricePresentationDialogData = null;
        } else {
            AbstractC70099b.Companion companion = AbstractC70099b.INSTANCE;
            companion.getSerializersModule();
            pricePresentationDialogData = (PricePresentationDialogData) companion.mo175548b(PricePresentationDialogData.INSTANCE.serializer(), string);
        }
        Intrinsics.m123813h(pricePresentationDialogData, "null cannot be cast to non-null type com.expedia.packages.data.PricePresentationDialogData");
        getViewModel().setData(pricePresentationDialogData);
        setupToolbar();
        setupDialog();
        setupReassuranceBadge(pricePresentationDialogData.getContent().getReassuranceCard());
        setupKlarna(pricePresentationDialogData.getTotalPrice());
        LinearLayout root = getBinding().getRoot();
        Intrinsics.checkNotNullExpressionValue(root, "getRoot(...)");
        return root;
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(@NotNull View view, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, savedInstanceState);
        if (getViewModel().isTalkBackEnabled()) {
            PackagesPriceSummaryBinding packagesPriceSummaryBinding = this._binding;
            if ((packagesPriceSummaryBinding != null ? packagesPriceSummaryBinding.packagesPriceSummaryToolbar : null) != null) {
                AccessibilityUtil accessibilityUtil = AccessibilityUtil.INSTANCE;
                UDSToolbar uDSToolbar = packagesPriceSummaryBinding != null ? packagesPriceSummaryBinding.packagesPriceSummaryToolbar : null;
                Intrinsics.m123813h(uDSToolbar, "null cannot be cast to non-null type com.expedia.android.design.component.UDSToolbar");
                accessibilityUtil.setFocusToNavigationIcon(uDSToolbar);
            }
        }
    }

    public final void setPriceTableItemViewFactory(@NotNull C23948c c23948c) {
        Intrinsics.checkNotNullParameter(c23948c, "<set-?>");
        this.priceTableItemViewFactory = c23948c;
    }

    public final void setViewModel(@NotNull PackagesPriceSummaryFragmentViewModel packagesPriceSummaryFragmentViewModel) {
        Intrinsics.checkNotNullParameter(packagesPriceSummaryFragmentViewModel, "<set-?>");
        this.viewModel = packagesPriceSummaryFragmentViewModel;
    }
}
