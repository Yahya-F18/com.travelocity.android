package com.expedia.flights.pricedrop.dialog;

import android.content.Context;
import android.os.Build;
import android.os.Bundle;
import android.os.Parcelable;
import android.text.SpannableString;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.platform.C3519q2;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import androidx.fragment.app.Fragment;
import androidx.navigation.fragment.NavHostFragment;
import com.expedia.android.design.component.UDSToolbar;
import com.expedia.android.design.extensions.TextViewExtensionsKt;
import com.expedia.bookings.utils.theme.AppThemeKt;
import com.expedia.flights.databinding.PriceDropProtectionDialogBinding;
import com.expedia.flights.pricedrop.data.DialogElement;
import com.expedia.flights.pricedrop.data.Heading;
import com.expedia.flights.pricedrop.data.Illustration;
import com.expedia.flights.pricedrop.data.ListItem;
import com.expedia.flights.pricedrop.data.Paragraph;
import com.expedia.flights.pricedrop.data.PriceDropProtectionInfoDialog;
import com.expedia.flights.pricedrop.data.StandardLink;
import com.expedia.flights.pricedrop.dialog.PriceDropProtectionInfoFragment;
import com.expedia.flights.pricedrop.utils.PdrpTestTags;
import com.expedia.flights.shared.FlightsConstants;
import com.expedia.flights.shared.navigation.FlightsNavigationProvider;
import com.expedia.flights.shared.navigation.FlightsNavigationSource;
import com.expedia.flights.shared.styling.FlightsStringStyleSource;
import com.expediagroup.egds.components.core.composables.C18399a0;
import com.expediagroup.egds.components.core.views.EGDSButton;
import com.expediagroup.egds.components.core.views.EGDSLink;
import com.expediagroup.egds.tokens.C18515R;
import com.expediagroup.p150ui.platform.mojo.protocol.model.ImageElement;
import com.expediagroup.p150ui.platform.mojo.protocol.model.TextNodeElement;
import com.p063eg.android.p064ui.components.TextView;
import java.util.ArrayList;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import p373k7.C38792d;
import p658v0.C76975c;
import p659v1.C77028m;
import p659v1.InterfaceC77038w;
import qc3.AbstractC62206h;
import qc3.EnumC62201c;

/* compiled from: PriceDropProtectionInfoFragment.kt */
@Metadata(m122959d1 = {"\u0000\u0084\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J&\u0010\u0012\u001a\u0004\u0018\u00010\u00132\u0006\u0010\u0014\u001a\u00020\u00152\b\u0010\u0016\u001a\u0004\u0018\u00010\u00172\b\u0010\u0018\u001a\u0004\u0018\u00010\u0019H\u0016J\u001a\u0010\u001a\u001a\u00020\u001b2\u0006\u0010\u001c\u001a\u00020\u00132\b\u0010\u0018\u001a\u0004\u0018\u00010\u0019H\u0016J\u0010\u0010\u001d\u001a\u00020\u001b2\u0006\u0010\u001e\u001a\u00020\u001fH\u0002J\u0010\u0010 \u001a\u00020\u001b2\u0006\u0010!\u001a\u00020\"H\u0002J\u0010\u0010#\u001a\u00020\u001b2\u0006\u0010$\u001a\u00020%H\u0002J\u0010\u0010&\u001a\u00020\u001b2\u0006\u0010'\u001a\u00020(H\u0002J\u0016\u0010)\u001a\u00020\u001b2\f\u0010*\u001a\b\u0012\u0004\u0012\u00020,0+H\u0002J\u0010\u0010-\u001a\u00020\u001b2\u0006\u0010.\u001a\u00020/H\u0002J\u0018\u00100\u001a\u00020\u001b2\u0006\u00101\u001a\u0002022\u0006\u00103\u001a\u000202H\u0002J\u0010\u00104\u001a\u00020\u001b2\u0006\u0010'\u001a\u00020(H\u0002J\u0010\u00105\u001a\u0002062\u0006\u00101\u001a\u000202H\u0002R\u001e\u0010\u0004\u001a\u00020\u00058\u0006@\u0006X\u0087.¢\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\tR\u001b\u0010\n\u001a\u00020\u000b8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u000e\u0010\u000f\u001a\u0004\b\f\u0010\rR\u000e\u0010\u0010\u001a\u00020\u0011X\u0082.¢\u0006\u0002\n\u0000¨\u00067"}, m122960d2 = {"Lcom/expedia/flights/pricedrop/dialog/PriceDropProtectionInfoFragment;", "Landroidx/fragment/app/Fragment;", "<init>", "()V", "flightsStringStyleSource", "Lcom/expedia/flights/shared/styling/FlightsStringStyleSource;", "getFlightsStringStyleSource", "()Lcom/expedia/flights/shared/styling/FlightsStringStyleSource;", "setFlightsStringStyleSource", "(Lcom/expedia/flights/shared/styling/FlightsStringStyleSource;)V", "navSource", "Lcom/expedia/flights/shared/navigation/FlightsNavigationSource;", "getNavSource", "()Lcom/expedia/flights/shared/navigation/FlightsNavigationSource;", "navSource$delegate", "Lkotlin/Lazy;", "binding", "Lcom/expedia/flights/databinding/PriceDropProtectionDialogBinding;", "onCreateView", "Landroid/view/View;", "inflater", "Landroid/view/LayoutInflater;", "container", "Landroid/view/ViewGroup;", "savedInstanceState", "Landroid/os/Bundle;", "onViewCreated", "", "view", "setupViews", "dialog", "Lcom/expedia/flights/pricedrop/data/PriceDropProtectionInfoDialog;", "renderHeading", "heading", "Lcom/expedia/flights/pricedrop/data/Heading;", "renderParagraph", "paragraph", "Lcom/expedia/flights/pricedrop/data/Paragraph;", "renderLink", "link", "Lcom/expedia/flights/pricedrop/data/StandardLink;", "renderListItems", "items", "", "Lcom/expedia/flights/pricedrop/data/ListItem;", "renderIllustration", "illustration", "Lcom/expedia/flights/pricedrop/data/Illustration;", "renderButton", TextNodeElement.JSON_PROPERTY_TEXT, "", ImageElement.JSON_PROPERTY_ACCESSIBILITY_LABEL, "renderFooterLink", "getBulletedString", "Landroid/text/SpannableString;", "flights_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes5.dex */
public final class PriceDropProtectionInfoFragment extends Fragment {
    public static final int $stable = 8;
    private PriceDropProtectionDialogBinding binding;
    public FlightsStringStyleSource flightsStringStyleSource;

    /* renamed from: navSource$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy navSource = LazyKt__LazyJVMKt.m122956b(new Function0() { // from class: com.expedia.flights.pricedrop.dialog.d
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return PriceDropProtectionInfoFragment.navSource_delegate$lambda$1(this.f52016d);
        }
    });

    private final SpannableString getBulletedString(String text) {
        FlightsStringStyleSource flightsStringStyleSource = getFlightsStringStyleSource();
        Context contextRequireContext = requireContext();
        Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
        return flightsStringStyleSource.getBulletSpanString(contextRequireContext, text, C18515R.color.typography__heading_400__text_color, 8);
    }

    private final FlightsNavigationSource getNavSource() {
        return (FlightsNavigationSource) this.navSource.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final FlightsNavigationProvider navSource_delegate$lambda$1(PriceDropProtectionInfoFragment priceDropProtectionInfoFragment) {
        Context contextRequireContext = priceDropProtectionInfoFragment.requireContext();
        Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
        FlightsNavigationProvider flightsNavigationProvider = new FlightsNavigationProvider(contextRequireContext, NavHostFragment.INSTANCE.m22033c(priceDropProtectionInfoFragment));
        flightsNavigationProvider.setFragmentArguments(priceDropProtectionInfoFragment.getArguments());
        return flightsNavigationProvider;
    }

    private final void renderButton(String text, String accessibilityLabel) {
        PriceDropProtectionDialogBinding priceDropProtectionDialogBinding = this.binding;
        if (priceDropProtectionDialogBinding == null) {
            Intrinsics.m123828w("binding");
            priceDropProtectionDialogBinding = null;
        }
        EGDSButton eGDSButton = priceDropProtectionDialogBinding.okButton;
        eGDSButton.setLabel(text);
        eGDSButton.setOnClickListener(new View.OnClickListener() { // from class: com.expedia.flights.pricedrop.dialog.b
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                PriceDropProtectionInfoFragment.renderButton$lambda$13$lambda$12(this.f52013d, view);
            }
        });
        eGDSButton.setContentDescription(accessibilityLabel);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void renderButton$lambda$13$lambda$12(PriceDropProtectionInfoFragment priceDropProtectionInfoFragment, View view) {
        C38792d.m115975a(priceDropProtectionInfoFragment).m100283f0();
    }

    private final void renderFooterLink(final StandardLink link) {
        PriceDropProtectionDialogBinding priceDropProtectionDialogBinding = this.binding;
        if (priceDropProtectionDialogBinding == null) {
            Intrinsics.m123828w("binding");
            priceDropProtectionDialogBinding = null;
        }
        EGDSLink eGDSLink = priceDropProtectionDialogBinding.footerTermsAndConditions;
        if (StringsKt.m130339n0(link.getText())) {
            return;
        }
        eGDSLink.setText(link.getText());
        eGDSLink.setVisibility(0);
        eGDSLink.setOnClickListener(new View.OnClickListener() { // from class: com.expedia.flights.pricedrop.dialog.c
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                PriceDropProtectionInfoFragment.renderFooterLink$lambda$15$lambda$14(this.f52014d, link, view);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void renderFooterLink$lambda$15$lambda$14(PriceDropProtectionInfoFragment priceDropProtectionInfoFragment, StandardLink standardLink, View view) {
        priceDropProtectionInfoFragment.getNavSource().navigateToPriceDropProtectionTerms(standardLink.getUrl());
    }

    private final void renderHeading(Heading heading) {
        PriceDropProtectionDialogBinding priceDropProtectionDialogBinding = this.binding;
        if (priceDropProtectionDialogBinding == null) {
            Intrinsics.m123828w("binding");
            priceDropProtectionDialogBinding = null;
        }
        priceDropProtectionDialogBinding.dialogHeaderPrimaryText.setText(heading.getText());
    }

    private final void renderIllustration(final Illustration illustration) {
        PriceDropProtectionDialogBinding priceDropProtectionDialogBinding = this.binding;
        if (priceDropProtectionDialogBinding == null) {
            Intrinsics.m123828w("binding");
            priceDropProtectionDialogBinding = null;
        }
        priceDropProtectionDialogBinding.illustrationComposeView.setContent(C76975c.m241306c(743124154, true, new Function2<InterfaceC3048a, Integer, Unit>() { // from class: com.expedia.flights.pricedrop.dialog.PriceDropProtectionInfoFragment.renderIllustration.1

            /* compiled from: PriceDropProtectionInfoFragment.kt */
            @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
            @SourceDebugExtension
            /* renamed from: com.expedia.flights.pricedrop.dialog.PriceDropProtectionInfoFragment$renderIllustration$1$1, reason: invalid class name */
            public static final class AnonymousClass1 implements Function2<InterfaceC3048a, Integer, Unit> {
                final /* synthetic */ Illustration $illustration;

                public AnonymousClass1(Illustration illustration) {
                    this.$illustration = illustration;
                }

                /* JADX INFO: Access modifiers changed from: private */
                public static final Unit invoke$lambda$1$lambda$0(InterfaceC77038w clearAndSetSemantics) {
                    Intrinsics.checkNotNullParameter(clearAndSetSemantics, "$this$clearAndSetSemantics");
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
                        C3049b.m12472S(-1451032337, i14, -1, "com.expedia.flights.pricedrop.dialog.PriceDropProtectionInfoFragment.renderIllustration.<anonymous>.<anonymous> (PriceDropProtectionInfoFragment.kt:124)");
                    }
                    AbstractC62206h.Remote remote = new AbstractC62206h.Remote(this.$illustration.getUrl(), false, null, false, 14, null);
                    EnumC62201c enumC62201c = EnumC62201c.f247586d;
                    Modifier modifierM15206a = C3519q2.m15206a(Modifier.INSTANCE, PdrpTestTags.DIALOG_ILLUSTRATION);
                    interfaceC3048a.mo12271u(845486179);
                    Object objMo12199O = interfaceC3048a.mo12199O();
                    if (objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                        objMo12199O = new Function1() { // from class: com.expedia.flights.pricedrop.dialog.f
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj) {
                                return PriceDropProtectionInfoFragment.C146271.AnonymousClass1.invoke$lambda$1$lambda$0((InterfaceC77038w) obj);
                            }
                        };
                        interfaceC3048a.mo12187I(objMo12199O);
                    }
                    interfaceC3048a.mo12262r();
                    C18399a0.m45666b(remote, C77028m.m241495c(modifierM15206a, (Function1) objMo12199O), null, null, null, null, enumC62201c, 0, false, null, null, null, null, interfaceC3048a, 1572864, 0, 8124);
                    if (C3049b.m12463J()) {
                        C3049b.m12471R();
                    }
                }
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
                    C3049b.m12472S(743124154, i14, -1, "com.expedia.flights.pricedrop.dialog.PriceDropProtectionInfoFragment.renderIllustration.<anonymous> (PriceDropProtectionInfoFragment.kt:123)");
                }
                AppThemeKt.AppTheme(C76975c.m241308e(-1451032337, true, new AnonymousClass1(illustration), interfaceC3048a, 54), interfaceC3048a, 6);
                if (C3049b.m12463J()) {
                    C3049b.m12471R();
                }
            }
        }));
    }

    private final void renderLink(final StandardLink link) {
        PriceDropProtectionDialogBinding priceDropProtectionDialogBinding = this.binding;
        if (priceDropProtectionDialogBinding == null) {
            Intrinsics.m123828w("binding");
            priceDropProtectionDialogBinding = null;
        }
        EGDSLink eGDSLink = priceDropProtectionDialogBinding.termsAndConditions;
        if (StringsKt.m130339n0(link.getText())) {
            return;
        }
        eGDSLink.setText(link.getText());
        eGDSLink.setVisibility(0);
        eGDSLink.setOnClickListener(new View.OnClickListener() { // from class: com.expedia.flights.pricedrop.dialog.a
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                PriceDropProtectionInfoFragment.renderLink$lambda$7$lambda$6(this.f52011d, link, view);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void renderLink$lambda$7$lambda$6(PriceDropProtectionInfoFragment priceDropProtectionInfoFragment, StandardLink standardLink, View view) {
        priceDropProtectionInfoFragment.getNavSource().navigateToPriceDropProtectionTerms(standardLink.getUrl());
    }

    private final void renderListItems(List<ListItem> items) {
        ListItem listItem = (ListItem) CollectionsKt.firstOrNull(items);
        PriceDropProtectionDialogBinding priceDropProtectionDialogBinding = null;
        if (listItem != null) {
            PriceDropProtectionDialogBinding priceDropProtectionDialogBinding2 = this.binding;
            if (priceDropProtectionDialogBinding2 == null) {
                Intrinsics.m123828w("binding");
                priceDropProtectionDialogBinding2 = null;
            }
            priceDropProtectionDialogBinding2.infoTextTop.setText(getBulletedString(listItem.getText()));
        }
        ListItem listItem2 = (ListItem) CollectionsKt.m123365x0(items, 1);
        if (listItem2 != null) {
            PriceDropProtectionDialogBinding priceDropProtectionDialogBinding3 = this.binding;
            if (priceDropProtectionDialogBinding3 == null) {
                Intrinsics.m123828w("binding");
                priceDropProtectionDialogBinding3 = null;
            }
            priceDropProtectionDialogBinding3.infoTextBottom.setText(getBulletedString(listItem2.getText()));
        }
        ListItem listItem3 = (ListItem) CollectionsKt.m123365x0(items, 2);
        if (listItem3 != null) {
            PriceDropProtectionDialogBinding priceDropProtectionDialogBinding4 = this.binding;
            if (priceDropProtectionDialogBinding4 == null) {
                Intrinsics.m123828w("binding");
            } else {
                priceDropProtectionDialogBinding = priceDropProtectionDialogBinding4;
            }
            TextView textView = priceDropProtectionDialogBinding.infoTextThird;
            textView.setVisibility(0);
            textView.setText(getBulletedString(listItem3.getText()));
        }
    }

    private final void renderParagraph(Paragraph paragraph) {
        PriceDropProtectionDialogBinding priceDropProtectionDialogBinding = this.binding;
        if (priceDropProtectionDialogBinding == null) {
            Intrinsics.m123828w("binding");
            priceDropProtectionDialogBinding = null;
        }
        TextView dialogHeaderSecondaryText = priceDropProtectionDialogBinding.dialogHeaderSecondaryText;
        Intrinsics.checkNotNullExpressionValue(dialogHeaderSecondaryText, "dialogHeaderSecondaryText");
        TextViewExtensionsKt.setTextAndVisibility(dialogHeaderSecondaryText, paragraph.getText());
    }

    private final void setupViews(PriceDropProtectionInfoDialog dialog) {
        for (DialogElement dialogElement : dialog.getDialogContent()) {
            if (dialogElement instanceof Heading) {
                renderHeading((Heading) dialogElement);
            } else if (dialogElement instanceof Paragraph) {
                renderParagraph((Paragraph) dialogElement);
            } else if (dialogElement instanceof StandardLink) {
                renderLink((StandardLink) dialogElement);
            } else if (dialogElement instanceof Illustration) {
                renderIllustration((Illustration) dialogElement);
            }
        }
        renderFooterLink(dialog.getFooterLink());
        List<DialogElement> dialogContent = dialog.getDialogContent();
        ArrayList arrayList = new ArrayList();
        for (Object obj : dialogContent) {
            if (obj instanceof ListItem) {
                arrayList.add(obj);
            }
        }
        renderListItems(arrayList);
        renderButton(dialog.getFooterButton().getPrimary(), dialog.getFooterButton().getAccessibility());
        PriceDropProtectionDialogBinding priceDropProtectionDialogBinding = this.binding;
        if (priceDropProtectionDialogBinding == null) {
            Intrinsics.m123828w("binding");
            priceDropProtectionDialogBinding = null;
        }
        UDSToolbar uDSToolbar = priceDropProtectionDialogBinding.toolbar;
        uDSToolbar.setNavigationContentDescription(dialog.getToolbarCloseText());
        uDSToolbar.setNavigationOnClickListener(new View.OnClickListener() { // from class: com.expedia.flights.pricedrop.dialog.e
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                PriceDropProtectionInfoFragment.setupViews$lambda$5$lambda$4(this.f52017d, view);
            }
        });
        uDSToolbar.getToolbarNavIcon().setContentDescription(dialog.getToolbarCloseText());
        uDSToolbar.getToolbarNavIcon().sendAccessibilityEvent(8);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void setupViews$lambda$5$lambda$4(PriceDropProtectionInfoFragment priceDropProtectionInfoFragment, View view) {
        C38792d.m115975a(priceDropProtectionInfoFragment).m100283f0();
    }

    @NotNull
    public final FlightsStringStyleSource getFlightsStringStyleSource() {
        FlightsStringStyleSource flightsStringStyleSource = this.flightsStringStyleSource;
        if (flightsStringStyleSource != null) {
            return flightsStringStyleSource;
        }
        Intrinsics.m123828w("flightsStringStyleSource");
        return null;
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(@NotNull LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        PriceDropProtectionDialogBinding priceDropProtectionDialogBindingInflate = PriceDropProtectionDialogBinding.inflate(inflater, container, false);
        this.binding = priceDropProtectionDialogBindingInflate;
        if (priceDropProtectionDialogBindingInflate == null) {
            Intrinsics.m123828w("binding");
            priceDropProtectionDialogBindingInflate = null;
        }
        return priceDropProtectionDialogBindingInflate.getRoot();
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(@NotNull View view, Bundle savedInstanceState) {
        Parcelable parcelable;
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, savedInstanceState);
        Bundle arguments = getArguments();
        if (arguments != null) {
            if (Build.VERSION.SDK_INT >= 33) {
                parcelable = (Parcelable) arguments.getParcelable(FlightsConstants.PMP_DIALOG_BUNDLE_KEY, PriceDropProtectionInfoDialog.class);
            } else {
                Parcelable parcelable2 = arguments.getParcelable(FlightsConstants.PMP_DIALOG_BUNDLE_KEY);
                if (!(parcelable2 instanceof PriceDropProtectionInfoDialog)) {
                    parcelable2 = null;
                }
                parcelable = (PriceDropProtectionInfoDialog) parcelable2;
            }
            PriceDropProtectionInfoDialog priceDropProtectionInfoDialog = (PriceDropProtectionInfoDialog) parcelable;
            if (priceDropProtectionInfoDialog != null) {
                setupViews(priceDropProtectionInfoDialog);
            }
        }
    }

    public final void setFlightsStringStyleSource(@NotNull FlightsStringStyleSource flightsStringStyleSource) {
        Intrinsics.checkNotNullParameter(flightsStringStyleSource, "<set-?>");
        this.flightsStringStyleSource = flightsStringStyleSource;
    }
}
