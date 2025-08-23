package com.expedia.packages.udp;

import android.content.Context;
import android.content.DialogInterface;
import android.content.res.Resources;
import android.util.AttributeSet;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.compose.foundation.C2258n;
import androidx.compose.foundation.layout.C1998d1;
import androidx.compose.foundation.layout.C2008g;
import androidx.compose.foundation.layout.C2032n1;
import androidx.compose.foundation.layout.C2038p1;
import androidx.compose.foundation.layout.C2042r0;
import androidx.compose.foundation.layout.EnumC2048t0;
import androidx.compose.p019ui.C3093f;
import androidx.compose.p019ui.InterfaceC3070c;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.layout.InterfaceC3321k0;
import androidx.compose.p019ui.node.InterfaceC3377c;
import androidx.compose.p019ui.platform.C3519q2;
import androidx.compose.p019ui.platform.ComposeView;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import androidx.constraintlayout.widget.ConstraintLayout;
import aw3.InterfaceC5625s0;
import com.expedia.android.design.C9671R;
import com.expedia.android.design.component.UDSButton;
import com.expedia.android.design.component.UDSLink;
import com.expedia.android.design.component.UDSPriceLockup;
import com.expedia.android.design.extensions.ViewExtensionsKt;
import com.expedia.bookings.androidcommon.utils.DeviceUtils;
import com.expedia.bookings.extensions.DisposableExtensionsKt;
import com.expedia.bookings.utils.KotterKnifeKt;
import com.expedia.bookings.widget.UDSAlertDialogBuilder;
import com.expedia.flights.shared.accessibility.AccessibilityProvider;
import com.expedia.flights.shared.accessibility.ViewType;
import com.expedia.hotels.C15181R;
import com.expedia.p125lx.common.MapConstants;
import com.expedia.packages.C16389R;
import com.expedia.packages.udp.data.BottomPriceSummaryData;
import com.expedia.packages.udp.extensions.PackagesUdpExtensions;
import com.expediagroup.egds.components.core.composables.C18465v0;
import com.expediagroup.egds.components.core.composables.C18470y;
import com.expediagroup.egds.tokens.C18515R;
import com.expediagroup.egds.tokens.C18518c;
import com.p063eg.android.p064ui.components.skeleton.EGDSSkeleton;
import com.p063eg.shareduicomponents.packages.C9330R;
import java.util.Iterator;
import ke.ClientSideAnalytics;
import kotlin.C53447i;
import kotlin.C53451i3;
import kotlin.C53493s2;
import kotlin.C53512x1;
import kotlin.InterfaceC53426d3;
import kotlin.InterfaceC53450i2;
import kotlin.InterfaceC53486r;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.collections.C41063f;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.properties.ReadOnlyProperty;
import kotlin.reflect.KProperty;
import kotlin.text.StringsKt;
import md3.AbstractC52073a;
import org.jetbrains.annotations.NotNull;
import p607t1.C71323b;
import p607t1.C71330i;
import p658v0.C76975c;
import p659v1.C77028m;
import p659v1.C77035t;
import p659v1.InterfaceC77038w;
import pc3.EnumC59867a;
import rz2.C66903q;
import tz2.InterfaceC74591w;
import vk2.C77985p;
import vk2.PriceSummarySuccessData;
import xs3.InterfaceC83962c;
import zs3.InterfaceC88517g;

/* compiled from: PackagesUDPBottomPriceSummaryWidget.kt */
@Metadata(m122959d1 = {"\u0000l\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\t\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u000b\b\u0007\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u001d\u0010\u000b\u001a\u00020\t2\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\bH\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u001d\u0010\r\u001a\u00020\t2\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\bH\u0002¢\u0006\u0004\b\r\u0010\fJ\u0017\u0010\u0010\u001a\u00020\t2\u0006\u0010\u000f\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\u0010\u0010\u0011J\u0017\u0010\u0014\u001a\u00020\t2\u0006\u0010\u0013\u001a\u00020\u0012H\u0002¢\u0006\u0004\b\u0014\u0010\u0015J\u000f\u0010\u0016\u001a\u00020\tH\u0002¢\u0006\u0004\b\u0016\u0010\u0017J\u0019\u0010\u0019\u001a\u00020\t2\b\u0010\u0018\u001a\u0004\u0018\u00010\u000eH\u0003¢\u0006\u0004\b\u0019\u0010\u001aJ\u000f\u0010\u001b\u001a\u00020\tH\u0002¢\u0006\u0004\b\u001b\u0010\u0017J9\u0010!\u001a\u00020\t2\u0006\u0010\u001d\u001a\u00020\u001c2\u0006\u0010\u001f\u001a\u00020\u001e2\f\u0010 \u001a\b\u0012\u0004\u0012\u00020\t0\b2\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\b¢\u0006\u0004\b!\u0010\"J\r\u0010#\u001a\u00020\t¢\u0006\u0004\b#\u0010\u0017J\r\u0010$\u001a\u00020\t¢\u0006\u0004\b$\u0010\u0017J\r\u0010%\u001a\u00020\t¢\u0006\u0004\b%\u0010\u0017J9\u0010+\u001a\u00020\t2\f\u0010(\u001a\b\u0012\u0004\u0012\u00020'0&2\f\u0010)\u001a\b\u0012\u0004\u0012\u00020\t0\b2\f\u0010*\u001a\b\u0012\u0004\u0012\u00020\t0\bH\u0007¢\u0006\u0004\b+\u0010,R\"\u0010\u001d\u001a\u00020\u001c8\u0006@\u0006X\u0086.¢\u0006\u0012\n\u0004\b\u001d\u0010-\u001a\u0004\b.\u0010/\"\u0004\b0\u00101R\u0016\u0010\u001f\u001a\u00020\u001e8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u001f\u00102R\u001b\u00108\u001a\u0002038BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b4\u00105\u001a\u0004\b6\u00107R\u001b\u0010=\u001a\u0002098BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b:\u00105\u001a\u0004\b;\u0010<R\u001b\u0010B\u001a\u00020>8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b?\u00105\u001a\u0004\b@\u0010AR\u001b\u0010E\u001a\u00020>8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bC\u00105\u001a\u0004\bD\u0010AR\u001b\u0010H\u001a\u00020>8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bF\u00105\u001a\u0004\bG\u0010AR\u001b\u0010M\u001a\u00020I8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bJ\u00105\u001a\u0004\bK\u0010LR\u001b\u0010P\u001a\u0002038BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bN\u00105\u001a\u0004\bO\u00107R\u0018\u0010Q\u001a\u0004\u0018\u00010\u000e8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bQ\u0010R¨\u0006T²\u0006\f\u0010S\u001a\u00020'8\nX\u008a\u0084\u0002"}, m122960d2 = {"Lcom/expedia/packages/udp/PackagesUDPBottomPriceSummaryWidget;", "Landroidx/constraintlayout/widget/ConstraintLayout;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "Lkotlin/Function0;", "", "onButtonClick", "handleSuccessData", "(Lkotlin/jvm/functions/Function0;)V", "handleErrorData", "", "disclaimerInfotext", "showInfoAlertDialog", "(Ljava/lang/String;)V", "", "stpView", "setDisclaimerIcon", "(Z)V", "resetVisibilityAndOrientation", "()V", "errorText", "PriceBreakupError", "(Ljava/lang/String;Landroidx/compose/runtime/a;I)V", "hideLegacyPriceSummary", "Lcom/expedia/packages/udp/PackagesUDPBottomPriceSummaryWidgetViewModel;", "viewModel", "Lcom/expedia/flights/shared/accessibility/AccessibilityProvider;", "accessibilityProvider", "onFinished", "setup", "(Lcom/expedia/packages/udp/PackagesUDPBottomPriceSummaryWidgetViewModel;Lcom/expedia/flights/shared/accessibility/AccessibilityProvider;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;)V", "refreshCompose", "disposeSubscriptions", "calculateDynamicWidthAndSetOrientation", "Law3/s0;", "Lcom/expedia/packages/udp/data/BottomPriceSummaryData;", "data", "onCheckoutClicked", "onLoadingFinished", "PriceSummaryCompose", "(Law3/s0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/a;I)V", "Lcom/expedia/packages/udp/PackagesUDPBottomPriceSummaryWidgetViewModel;", "getViewModel", "()Lcom/expedia/packages/udp/PackagesUDPBottomPriceSummaryWidgetViewModel;", "setViewModel", "(Lcom/expedia/packages/udp/PackagesUDPBottomPriceSummaryWidgetViewModel;)V", "Lcom/expedia/flights/shared/accessibility/AccessibilityProvider;", "Landroidx/compose/ui/platform/ComposeView;", "composePriceSummary$delegate", "Lkotlin/properties/ReadOnlyProperty;", "getComposePriceSummary", "()Landroidx/compose/ui/platform/ComposeView;", "composePriceSummary", "Landroid/widget/LinearLayout;", "priceContainer$delegate", "getPriceContainer", "()Landroid/widget/LinearLayout;", "priceContainer", "Lcom/expedia/android/design/component/UDSPriceLockup;", "priceView$delegate", "getPriceView", "()Lcom/expedia/android/design/component/UDSPriceLockup;", "priceView", "stpPriceView$delegate", "getStpPriceView", "stpPriceView", "stpPriceViewRight$delegate", "getStpPriceViewRight", "stpPriceViewRight", "Lcom/expedia/android/design/component/UDSButton;", "checkoutButton$delegate", "getCheckoutButton", "()Lcom/expedia/android/design/component/UDSButton;", "checkoutButton", "errorTextView$delegate", "getErrorTextView", "errorTextView", "disclaimerinfoText", "Ljava/lang/String;", "state", "packages_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes6.dex */
public final class PackagesUDPBottomPriceSummaryWidget extends ConstraintLayout {
    static final /* synthetic */ KProperty<Object>[] $$delegatedProperties = {Reflection.m123848l(new PropertyReference1Impl(PackagesUDPBottomPriceSummaryWidget.class, "composePriceSummary", "getComposePriceSummary()Landroidx/compose/ui/platform/ComposeView;", 0)), Reflection.m123848l(new PropertyReference1Impl(PackagesUDPBottomPriceSummaryWidget.class, "priceContainer", "getPriceContainer()Landroid/widget/LinearLayout;", 0)), Reflection.m123848l(new PropertyReference1Impl(PackagesUDPBottomPriceSummaryWidget.class, "priceView", "getPriceView()Lcom/expedia/android/design/component/UDSPriceLockup;", 0)), Reflection.m123848l(new PropertyReference1Impl(PackagesUDPBottomPriceSummaryWidget.class, "stpPriceView", "getStpPriceView()Lcom/expedia/android/design/component/UDSPriceLockup;", 0)), Reflection.m123848l(new PropertyReference1Impl(PackagesUDPBottomPriceSummaryWidget.class, "stpPriceViewRight", "getStpPriceViewRight()Lcom/expedia/android/design/component/UDSPriceLockup;", 0)), Reflection.m123848l(new PropertyReference1Impl(PackagesUDPBottomPriceSummaryWidget.class, "checkoutButton", "getCheckoutButton()Lcom/expedia/android/design/component/UDSButton;", 0)), Reflection.m123848l(new PropertyReference1Impl(PackagesUDPBottomPriceSummaryWidget.class, "errorTextView", "getErrorTextView()Landroidx/compose/ui/platform/ComposeView;", 0))};
    public static final int $stable = 8;
    private AccessibilityProvider accessibilityProvider;

    /* renamed from: checkoutButton$delegate, reason: from kotlin metadata */
    @NotNull
    private final ReadOnlyProperty checkoutButton;

    /* renamed from: composePriceSummary$delegate, reason: from kotlin metadata */
    @NotNull
    private final ReadOnlyProperty composePriceSummary;
    private String disclaimerinfoText;

    /* renamed from: errorTextView$delegate, reason: from kotlin metadata */
    @NotNull
    private final ReadOnlyProperty errorTextView;

    /* renamed from: priceContainer$delegate, reason: from kotlin metadata */
    @NotNull
    private final ReadOnlyProperty priceContainer;

    /* renamed from: priceView$delegate, reason: from kotlin metadata */
    @NotNull
    private final ReadOnlyProperty priceView;

    /* renamed from: stpPriceView$delegate, reason: from kotlin metadata */
    @NotNull
    private final ReadOnlyProperty stpPriceView;

    /* renamed from: stpPriceViewRight$delegate, reason: from kotlin metadata */
    @NotNull
    private final ReadOnlyProperty stpPriceViewRight;
    public PackagesUDPBottomPriceSummaryWidgetViewModel viewModel;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PackagesUDPBottomPriceSummaryWidget(@NotNull Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        Intrinsics.checkNotNullParameter(context, "context");
        this.composePriceSummary = KotterKnifeKt.bindView(this, C16389R.id.compose_price_summary);
        this.priceContainer = KotterKnifeKt.bindView(this, C16389R.id.price_container_udp);
        this.priceView = KotterKnifeKt.bindView(this, C16389R.id.price_lockup_price);
        this.stpPriceView = KotterKnifeKt.bindView(this, C16389R.id.price_lockup_strike_through);
        this.stpPriceViewRight = KotterKnifeKt.bindView(this, C16389R.id.price_lockup_strike_through_right);
        this.checkoutButton = KotterKnifeKt.bindView(this, C16389R.id.checkout_button_udp);
        this.errorTextView = KotterKnifeKt.bindView(this, C16389R.id.price_error_text_compose);
        View.inflate(context, C16389R.layout.packages_udp_bottom_price_widget, this);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void PriceBreakupError(final String str, InterfaceC3048a interfaceC3048a, final int i14) throws Resources.NotFoundException {
        int i15;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(1195271447);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12268t(str) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i15 & 3) == 2 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(1195271447, i15, -1, "com.expedia.packages.udp.PackagesUDPBottomPriceSummaryWidget.PriceBreakupError (PackagesUDPBottomPriceSummaryWidget.kt:243)");
            }
            final String strM223057b = C71330i.m223057b(C9330R.string.pb_details_price_summary_error_text, interfaceC3048aMo12172C, 0);
            Modifier.Companion companion = Modifier.INSTANCE;
            Modifier modifierM15206a = C3519q2.m15206a(companion, "PriceSummaryPriceBreakupErrorRoot");
            interfaceC3048aMo12172C.mo12271u(488847644);
            boolean zMo12268t = ((i15 & 14) == 4) | interfaceC3048aMo12172C.mo12268t(strM223057b);
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            if (zMo12268t || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new Function1() { // from class: com.expedia.packages.udp.e
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return PackagesUDPBottomPriceSummaryWidget.PriceBreakupError$lambda$14$lambda$13(str, strM223057b, (InterfaceC77038w) obj);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            interfaceC3048aMo12172C.mo12262r();
            Modifier modifierM7555a = C2042r0.m7555a(C77028m.m241495c(modifierM15206a, (Function1) objMo12199O), EnumC2048t0.Max);
            InterfaceC3070c.c cVarM12806i = InterfaceC3070c.INSTANCE.m12806i();
            C2008g c2008g = C2008g.f10113a;
            C18518c c18518c = C18518c.f60317a;
            int i16 = C18518c.f60318b;
            InterfaceC3321k0 interfaceC3321k0M7537b = C2032n1.m7537b(c2008g.m7434o(c18518c.m48112A5(interfaceC3048aMo12172C, i16)), cVarM12806i, interfaceC3048aMo12172C, 48);
            int iM167445a = C53447i.m167445a(interfaceC3048aMo12172C, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048aMo12172C.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048aMo12172C, modifierM7555a);
            InterfaceC3377c.Companion companion2 = InterfaceC3377c.INSTANCE;
            Function0<InterfaceC3377c> function0M14357a = companion2.m14357a();
            if (interfaceC3048aMo12172C.mo12178E() == null) {
                C53447i.m167447c();
            }
            interfaceC3048aMo12172C.mo12250n();
            if (interfaceC3048aMo12172C.getInserting()) {
                interfaceC3048aMo12172C.mo12213V(function0M14357a);
            } else {
                interfaceC3048aMo12172C.mo12241j();
            }
            InterfaceC3048a interfaceC3048aM167455a = C53451i3.m167455a(interfaceC3048aMo12172C);
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7537b, companion2.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, companion2.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b = companion2.m14358b();
            if (interfaceC3048aM167455a.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
                interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
                interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
            }
            C53451i3.m167457c(interfaceC3048aM167455a, modifierM12883f, companion2.m14362f());
            C2038p1 c2038p1 = C2038p1.f10238a;
            int i17 = C18515R.drawable.icon__info_outline;
            long jM223039a = C71323b.m223039a(C18515R.color.card__icon__fill_color, interfaceC3048aMo12172C, 0);
            EnumC59867a enumC59867a = EnumC59867a.f237975f;
            Modifier modifierM15206a2 = C3519q2.m15206a(companion, "PriceSummaryPriceLookupTrigger");
            interfaceC3048aMo12172C.mo12271u(-512565693);
            Object objMo12199O2 = interfaceC3048aMo12172C.mo12199O();
            if (objMo12199O2 == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O2 = new Function0() { // from class: com.expedia.packages.udp.f
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return Unit.f159932a;
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O2);
            }
            interfaceC3048aMo12172C.mo12262r();
            C18470y.m46503d(i17, enumC59867a, C2258n.m8471d(modifierM15206a2, false, null, null, (Function0) objMo12199O2, 6, null), null, jM223039a, interfaceC3048aMo12172C, 48, 8);
            C18465v0.m46468a(str == null ? strM223057b : str, new AbstractC52073a.b(null, null, 0, null, 15, null), c2038p1.mo7514d(C1998d1.m7352o(companion, 0.0f, 0.0f, c18518c.m48517z5(interfaceC3048aMo12172C, i16), 0.0f, 11, null)), 0, 0, null, interfaceC3048aMo12172C, AbstractC52073a.b.f208126f << 3, 56);
            interfaceC3048aMo12172C.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: com.expedia.packages.udp.g
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return PackagesUDPBottomPriceSummaryWidget.PriceBreakupError$lambda$18(this.f53926d, str, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit PriceBreakupError$lambda$14$lambda$13(String str, String str2, InterfaceC77038w clearAndSetSemantics) {
        Intrinsics.checkNotNullParameter(clearAndSetSemantics, "$this$clearAndSetSemantics");
        if (str == null) {
            str = str2;
        }
        C77035t.m241632d0(clearAndSetSemantics, str);
        return Unit.f159932a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit PriceBreakupError$lambda$18(PackagesUDPBottomPriceSummaryWidget packagesUDPBottomPriceSummaryWidget, String str, int i14, InterfaceC3048a interfaceC3048a, int i15) throws Resources.NotFoundException {
        packagesUDPBottomPriceSummaryWidget.PriceBreakupError(str, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    private static final BottomPriceSummaryData PriceSummaryCompose$lambda$20(InterfaceC53426d3<? extends BottomPriceSummaryData> interfaceC53426d3) {
        return interfaceC53426d3.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit PriceSummaryCompose$lambda$23$lambda$22(BottomPriceSummaryData.BottomPriceSummary bottomPriceSummary, PackagesUDPBottomPriceSummaryWidget packagesUDPBottomPriceSummaryWidget) {
        String disclaimerInfo = bottomPriceSummary.getDisclaimerInfo();
        if (disclaimerInfo != null) {
            packagesUDPBottomPriceSummaryWidget.showInfoAlertDialog(disclaimerInfo);
        }
        return Unit.f159932a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit PriceSummaryCompose$lambda$25$lambda$24(PackagesUDPBottomPriceSummaryWidget packagesUDPBottomPriceSummaryWidget) {
        packagesUDPBottomPriceSummaryWidget.getViewModel().openPriceSummaryDialog();
        return Unit.f159932a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit PriceSummaryCompose$lambda$27$lambda$26(Function0 function0) {
        function0.invoke();
        return Unit.f159932a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit PriceSummaryCompose$lambda$29$lambda$28(Function0 function0) {
        function0.invoke();
        return Unit.f159932a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit PriceSummaryCompose$lambda$30(PackagesUDPBottomPriceSummaryWidget packagesUDPBottomPriceSummaryWidget, InterfaceC5625s0 interfaceC5625s0, Function0 function0, Function0 function02, int i14, InterfaceC3048a interfaceC3048a, int i15) throws Resources.NotFoundException {
        packagesUDPBottomPriceSummaryWidget.PriceSummaryCompose(interfaceC5625s0, function0, function02, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    private final UDSButton getCheckoutButton() {
        return (UDSButton) this.checkoutButton.getValue(this, $$delegatedProperties[5]);
    }

    private final ComposeView getComposePriceSummary() {
        return (ComposeView) this.composePriceSummary.getValue(this, $$delegatedProperties[0]);
    }

    private final ComposeView getErrorTextView() {
        return (ComposeView) this.errorTextView.getValue(this, $$delegatedProperties[6]);
    }

    private final LinearLayout getPriceContainer() {
        return (LinearLayout) this.priceContainer.getValue(this, $$delegatedProperties[1]);
    }

    private final UDSPriceLockup getPriceView() {
        return (UDSPriceLockup) this.priceView.getValue(this, $$delegatedProperties[2]);
    }

    private final UDSPriceLockup getStpPriceView() {
        return (UDSPriceLockup) this.stpPriceView.getValue(this, $$delegatedProperties[3]);
    }

    private final UDSPriceLockup getStpPriceViewRight() {
        return (UDSPriceLockup) this.stpPriceViewRight.getValue(this, $$delegatedProperties[4]);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void handleErrorData(final Function0<Unit> onButtonClick) {
        BottomPriceSummaryData value = getViewModel().getData().getValue();
        final BottomPriceSummaryData.BottomPriceErrorSummary bottomPriceErrorSummary = value instanceof BottomPriceSummaryData.BottomPriceErrorSummary ? (BottomPriceSummaryData.BottomPriceErrorSummary) value : null;
        if (bottomPriceErrorSummary != null) {
            UDSButton checkoutButton = getCheckoutButton();
            checkoutButton.setText(bottomPriceErrorSummary.getCheckoutDetails().getCheckoutText());
            checkoutButton.setEnabled(true);
            checkoutButton.setOnClickListener(new View.OnClickListener() { // from class: com.expedia.packages.udp.d
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    PackagesUDPBottomPriceSummaryWidget.handleErrorData$lambda$9$lambda$8$lambda$7(this.f53910d, bottomPriceErrorSummary, onButtonClick, view);
                }
            });
            ViewExtensionsKt.setVisibility(getErrorTextView(), true);
            getErrorTextView().setContent(C76975c.m241306c(468536709, true, new Function2<InterfaceC3048a, Integer, Unit>() { // from class: com.expedia.packages.udp.PackagesUDPBottomPriceSummaryWidget$handleErrorData$1$2
                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) throws Resources.NotFoundException {
                    invoke(interfaceC3048a, num.intValue());
                    return Unit.f159932a;
                }

                public final void invoke(InterfaceC3048a interfaceC3048a, int i14) throws Resources.NotFoundException {
                    if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                        interfaceC3048a.mo12256p();
                        return;
                    }
                    if (C3049b.m12463J()) {
                        C3049b.m12472S(468536709, i14, -1, "com.expedia.packages.udp.PackagesUDPBottomPriceSummaryWidget.handleErrorData.<anonymous>.<anonymous> (PackagesUDPBottomPriceSummaryWidget.kt:164)");
                    }
                    this.this$0.PriceBreakupError(bottomPriceErrorSummary.getErrorText(), interfaceC3048a, 0);
                    if (C3049b.m12463J()) {
                        C3049b.m12471R();
                    }
                }
            }));
            View viewFindViewById = findViewById(C16389R.id.view_price_summary_udp);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
            ViewExtensionsKt.setVisibility(viewFindViewById, false);
            View viewFindViewById2 = findViewById(C16389R.id.price_lockup_subtext);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById2, "findViewById(...)");
            ViewExtensionsKt.setVisibility(viewFindViewById2, false);
            ViewExtensionsKt.setVisibility(getPriceView(), false);
            this.disclaimerinfoText = null;
            ViewExtensionsKt.setVisibility(getStpPriceView(), false);
            ViewExtensionsKt.setVisibility(getStpPriceViewRight(), false);
            ((EGDSSkeleton) findViewById(C16389R.id.price_container_skeleton)).setVisibility(8);
            getPriceContainer().setVisibility(0);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void handleErrorData$lambda$9$lambda$8$lambda$7(PackagesUDPBottomPriceSummaryWidget packagesUDPBottomPriceSummaryWidget, BottomPriceSummaryData.BottomPriceErrorSummary bottomPriceErrorSummary, Function0 function0, View view) {
        packagesUDPBottomPriceSummaryWidget.getViewModel().trackClickAnalytics(PackagesUdpExtensions.INSTANCE.toAnalytics(bottomPriceErrorSummary.getCheckoutDetails().getCheckoutClickAnalytics()));
        function0.invoke();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void handleSuccessData(final Function0<Unit> onButtonClick) {
        BottomPriceSummaryData value = getViewModel().getData().getValue();
        final BottomPriceSummaryData.BottomPriceSummary bottomPriceSummary = value instanceof BottomPriceSummaryData.BottomPriceSummary ? (BottomPriceSummaryData.BottomPriceSummary) value : null;
        if (bottomPriceSummary != null) {
            UDSButton checkoutButton = getCheckoutButton();
            checkoutButton.setText(bottomPriceSummary.getCheckoutDetails().getCheckoutText());
            checkoutButton.setEnabled(true);
            checkoutButton.setOnClickListener(new View.OnClickListener() { // from class: com.expedia.packages.udp.m
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    PackagesUDPBottomPriceSummaryWidget.handleSuccessData$lambda$6$lambda$2$lambda$1(this.f53962d, bottomPriceSummary, onButtonClick, view);
                }
            });
            View viewFindViewById = findViewById(C16389R.id.price_lockup_subtext);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
            ViewExtensionsKt.setVisibility(viewFindViewById, true);
            ((UDSPriceLockup) findViewById(C16389R.id.price_lockup_subtext)).setPrimarySubtext(bottomPriceSummary.getSubtext());
            UDSLink uDSLink = (UDSLink) findViewById(C16389R.id.view_price_summary_udp);
            uDSLink.setTextAndVisibility(bottomPriceSummary.getLink());
            uDSLink.setOnClickListener(new View.OnClickListener() { // from class: com.expedia.packages.udp.n
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    PackagesUDPBottomPriceSummaryWidget.handleSuccessData$lambda$6$lambda$4$lambda$3(this.f53967d, bottomPriceSummary, view);
                }
            });
            getPriceView().setPrice(bottomPriceSummary.getPrice());
            this.disclaimerinfoText = bottomPriceSummary.getDisclaimerInfo();
            if (bottomPriceSummary.getStrikeThroughPrice() != null) {
                getPriceView().setPriceDescription();
                getStpPriceView().setStrikePrice(bottomPriceSummary.getStrikeThroughPrice());
            }
            getStpPriceViewRight().setStrikePrice(bottomPriceSummary.getStrikeThroughPrice());
            ViewExtensionsKt.setVisibility(getErrorTextView(), false);
            ViewExtensionsKt.setVisibility(getPriceView(), true);
            ViewExtensionsKt.setVisibility(getStpPriceView(), true);
            ViewExtensionsKt.setVisibility(getStpPriceViewRight(), true);
            resetVisibilityAndOrientation();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void handleSuccessData$lambda$6$lambda$2$lambda$1(PackagesUDPBottomPriceSummaryWidget packagesUDPBottomPriceSummaryWidget, BottomPriceSummaryData.BottomPriceSummary bottomPriceSummary, Function0 function0, View view) {
        packagesUDPBottomPriceSummaryWidget.getViewModel().trackClickAnalytics(PackagesUdpExtensions.INSTANCE.toAnalytics(bottomPriceSummary.getCheckoutDetails().getCheckoutClickAnalytics()));
        function0.invoke();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void handleSuccessData$lambda$6$lambda$4$lambda$3(PackagesUDPBottomPriceSummaryWidget packagesUDPBottomPriceSummaryWidget, BottomPriceSummaryData.BottomPriceSummary bottomPriceSummary, View view) {
        AccessibilityProvider accessibilityProvider = packagesUDPBottomPriceSummaryWidget.accessibilityProvider;
        if (accessibilityProvider == null) {
            Intrinsics.m123828w("accessibilityProvider");
            accessibilityProvider = null;
        }
        accessibilityProvider.setLastItemFocused(new ViewType.Widget(view.getId()));
        packagesUDPBottomPriceSummaryWidget.getViewModel().trackClickAnalytics(PackagesUdpExtensions.INSTANCE.toAnalytics(bottomPriceSummary.getLinkClickAnalytics()));
        packagesUDPBottomPriceSummaryWidget.getViewModel().openPriceSummaryDialog();
    }

    private final void hideLegacyPriceSummary() {
        Iterator it = C41063f.m123530q(getPriceContainer(), getPriceView(), getStpPriceView(), getStpPriceViewRight(), getCheckoutButton(), getErrorTextView(), findViewById(C16389R.id.price_lockup_subtext), findViewById(C16389R.id.view_price_summary_udp), findViewById(C16389R.id.price_container_skeleton)).iterator();
        while (it.hasNext()) {
            ViewExtensionsKt.setVisibility((View) it.next(), false);
        }
    }

    private final void resetVisibilityAndOrientation() {
        calculateDynamicWidthAndSetOrientation();
        ((EGDSSkeleton) findViewById(C16389R.id.price_container_skeleton)).setVisibility(8);
        getPriceContainer().setVisibility(0);
    }

    private final void setDisclaimerIcon(boolean stpView) {
        CharSequence strikePrice = getStpPriceViewRight().getStrikePrice();
        if (strikePrice == null || StringsKt.m130339n0(strikePrice) || this.disclaimerinfoText == null) {
            getStpPriceView().setDisclaimerIconVisibility(false);
            getStpPriceViewRight().setDisclaimerIconVisibility(false);
        } else if (stpView) {
            getStpPriceViewRight().setDisclaimerIconVisibility(true);
            getStpPriceViewRight().setDisclaimerIconClickListener(new View.OnClickListener() { // from class: com.expedia.packages.udp.o
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    PackagesUDPBottomPriceSummaryWidget.setDisclaimerIcon$lambda$11(this.f53978d, view);
                }
            });
        } else {
            getStpPriceView().setDisclaimerIconVisibility(true);
            getStpPriceView().setDisclaimerIconClickListener(new View.OnClickListener() { // from class: com.expedia.packages.udp.p
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    PackagesUDPBottomPriceSummaryWidget.setDisclaimerIcon$lambda$12(this.f53983d, view);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void setDisclaimerIcon$lambda$11(PackagesUDPBottomPriceSummaryWidget packagesUDPBottomPriceSummaryWidget, View view) {
        String str = packagesUDPBottomPriceSummaryWidget.disclaimerinfoText;
        Intrinsics.m123812g(str);
        packagesUDPBottomPriceSummaryWidget.showInfoAlertDialog(str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void setDisclaimerIcon$lambda$12(PackagesUDPBottomPriceSummaryWidget packagesUDPBottomPriceSummaryWidget, View view) {
        String str = packagesUDPBottomPriceSummaryWidget.disclaimerinfoText;
        Intrinsics.m123812g(str);
        packagesUDPBottomPriceSummaryWidget.showInfoAlertDialog(str);
    }

    private final void showInfoAlertDialog(String disclaimerInfotext) {
        Context context = getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        UDSAlertDialogBuilder uDSAlertDialogBuilder = new UDSAlertDialogBuilder(context);
        uDSAlertDialogBuilder.setMessage((CharSequence) disclaimerInfotext);
        uDSAlertDialogBuilder.setCancelable(true);
        uDSAlertDialogBuilder.setNegativeButton(C15181R.string.f52444OK, new DialogInterface.OnClickListener() { // from class: com.expedia.packages.udp.l
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i14) {
                dialogInterface.dismiss();
            }
        });
        uDSAlertDialogBuilder.create().show();
    }

    public final void PriceSummaryCompose(@NotNull final InterfaceC5625s0<? extends BottomPriceSummaryData> data, @NotNull final Function0<Unit> onCheckoutClicked, @NotNull final Function0<Unit> onLoadingFinished, InterfaceC3048a interfaceC3048a, final int i14) throws Resources.NotFoundException {
        int i15;
        boolean z14;
        Intrinsics.checkNotNullParameter(data, "data");
        Intrinsics.checkNotNullParameter(onCheckoutClicked, "onCheckoutClicked");
        Intrinsics.checkNotNullParameter(onLoadingFinished, "onLoadingFinished");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(168412637);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(data) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(onCheckoutClicked) ? 32 : 16;
        }
        if ((i14 & 384) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(onLoadingFinished) ? 256 : 128;
        }
        if ((i14 & 3072) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(this) ? 2048 : 1024;
        }
        if ((i15 & 1171) == 1170 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(168412637, i15, -1, "com.expedia.packages.udp.PackagesUDPBottomPriceSummaryWidget.PriceSummaryCompose (PackagesUDPBottomPriceSummaryWidget.kt:290)");
            }
            InterfaceC53426d3 interfaceC53426d3M167615b = C53493s2.m167615b(data, null, interfaceC3048aMo12172C, i15 & 14, 1);
            BottomPriceSummaryData bottomPriceSummaryDataPriceSummaryCompose$lambda$20 = PriceSummaryCompose$lambda$20(interfaceC53426d3M167615b);
            if (bottomPriceSummaryDataPriceSummaryCompose$lambda$20 instanceof BottomPriceSummaryData.BottomPriceSummaryLoading) {
                interfaceC3048aMo12172C.mo12271u(208258317);
                C77985p.m245043t(interfaceC3048aMo12172C, 0);
                interfaceC3048aMo12172C.mo12262r();
            } else if (bottomPriceSummaryDataPriceSummaryCompose$lambda$20 instanceof BottomPriceSummaryData.BottomPriceSummary) {
                interfaceC3048aMo12172C.mo12271u(208403304);
                BottomPriceSummaryData bottomPriceSummaryDataPriceSummaryCompose$lambda$202 = PriceSummaryCompose$lambda$20(interfaceC53426d3M167615b);
                Intrinsics.m123813h(bottomPriceSummaryDataPriceSummaryCompose$lambda$202, "null cannot be cast to non-null type com.expedia.packages.udp.data.BottomPriceSummaryData.BottomPriceSummary");
                final BottomPriceSummaryData.BottomPriceSummary bottomPriceSummary = (BottomPriceSummaryData.BottomPriceSummary) bottomPriceSummaryDataPriceSummaryCompose$lambda$202;
                String price = bottomPriceSummary.getPrice();
                String strikeThroughPrice = bottomPriceSummary.getStrikeThroughPrice();
                String subtext = bottomPriceSummary.getSubtext();
                String link = bottomPriceSummary.getLink();
                PackagesUdpExtensions packagesUdpExtensions = PackagesUdpExtensions.INSTANCE;
                PriceSummarySuccessData priceSummarySuccessData = new PriceSummarySuccessData(price, strikeThroughPrice, subtext, link, packagesUdpExtensions.toClientSideAnalytics(bottomPriceSummary.getLinkClickAnalytics()), bottomPriceSummary.getCheckoutDetails().getCheckoutText(), packagesUdpExtensions.toClientSideAnalytics(bottomPriceSummary.getCheckoutDetails().getCheckoutClickAnalytics()), null);
                interfaceC3048aMo12172C.mo12271u(-1240182452);
                boolean zMo12203Q = interfaceC3048aMo12172C.mo12203Q(bottomPriceSummary) | interfaceC3048aMo12172C.mo12203Q(this);
                Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
                if (zMo12203Q || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                    objMo12199O = new Function0() { // from class: com.expedia.packages.udp.c
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return PackagesUDPBottomPriceSummaryWidget.PriceSummaryCompose$lambda$23$lambda$22(bottomPriceSummary, this);
                        }
                    };
                    interfaceC3048aMo12172C.mo12187I(objMo12199O);
                }
                Function0 function0 = (Function0) objMo12199O;
                interfaceC3048aMo12172C.mo12262r();
                interfaceC3048aMo12172C.mo12271u(-1240178318);
                boolean zMo12203Q2 = interfaceC3048aMo12172C.mo12203Q(this);
                Object objMo12199O2 = interfaceC3048aMo12172C.mo12199O();
                if (zMo12203Q2 || objMo12199O2 == InterfaceC3048a.INSTANCE.m12453a()) {
                    objMo12199O2 = new Function0() { // from class: com.expedia.packages.udp.h
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return PackagesUDPBottomPriceSummaryWidget.PriceSummaryCompose$lambda$25$lambda$24(this.f53935d);
                        }
                    };
                    interfaceC3048aMo12172C.mo12187I(objMo12199O2);
                }
                Function0 function02 = (Function0) objMo12199O2;
                interfaceC3048aMo12172C.mo12262r();
                interfaceC3048aMo12172C.mo12271u(-1240175005);
                z14 = (i15 & 112) == 32;
                Object objMo12199O3 = interfaceC3048aMo12172C.mo12199O();
                if (z14 || objMo12199O3 == InterfaceC3048a.INSTANCE.m12453a()) {
                    objMo12199O3 = new Function0() { // from class: com.expedia.packages.udp.i
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return PackagesUDPBottomPriceSummaryWidget.PriceSummaryCompose$lambda$27$lambda$26(onCheckoutClicked);
                        }
                    };
                    interfaceC3048aMo12172C.mo12187I(objMo12199O3);
                }
                interfaceC3048aMo12172C.mo12262r();
                C77985p.m245046w(priceSummarySuccessData, function0, function02, (Function0) objMo12199O3, interfaceC3048aMo12172C, PriceSummarySuccessData.f319355i);
                onLoadingFinished.invoke();
                interfaceC3048aMo12172C.mo12262r();
            } else {
                if (!(bottomPriceSummaryDataPriceSummaryCompose$lambda$20 instanceof BottomPriceSummaryData.BottomPriceErrorSummary)) {
                    interfaceC3048aMo12172C.mo12271u(-1240208768);
                    interfaceC3048aMo12172C.mo12262r();
                    throw new NoWhenBranchMatchedException();
                }
                interfaceC3048aMo12172C.mo12271u(209496302);
                BottomPriceSummaryData bottomPriceSummaryDataPriceSummaryCompose$lambda$203 = PriceSummaryCompose$lambda$20(interfaceC53426d3M167615b);
                Intrinsics.m123813h(bottomPriceSummaryDataPriceSummaryCompose$lambda$203, "null cannot be cast to non-null type com.expedia.packages.udp.data.BottomPriceSummaryData.BottomPriceErrorSummary");
                BottomPriceSummaryData.BottomPriceErrorSummary bottomPriceErrorSummary = (BottomPriceSummaryData.BottomPriceErrorSummary) bottomPriceSummaryDataPriceSummaryCompose$lambda$203;
                String errorText = bottomPriceErrorSummary.getErrorText();
                interfaceC3048aMo12172C.mo12271u(-1240163711);
                if (errorText == null) {
                    errorText = C71330i.m223057b(C9330R.string.pb_details_price_summary_error_text, interfaceC3048aMo12172C, 0);
                }
                interfaceC3048aMo12172C.mo12262r();
                String checkoutText = bottomPriceErrorSummary.getCheckoutDetails().getCheckoutText();
                ClientSideAnalytics clientSideAnalytics = PackagesUdpExtensions.INSTANCE.toClientSideAnalytics(bottomPriceErrorSummary.getCheckoutDetails().getCheckoutClickAnalytics());
                interfaceC3048aMo12172C.mo12271u(-1240154813);
                z14 = (i15 & 112) == 32;
                Object objMo12199O4 = interfaceC3048aMo12172C.mo12199O();
                if (z14 || objMo12199O4 == InterfaceC3048a.INSTANCE.m12453a()) {
                    objMo12199O4 = new Function0() { // from class: com.expedia.packages.udp.j
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return PackagesUDPBottomPriceSummaryWidget.PriceSummaryCompose$lambda$29$lambda$28(onCheckoutClicked);
                        }
                    };
                    interfaceC3048aMo12172C.mo12187I(objMo12199O4);
                }
                interfaceC3048aMo12172C.mo12262r();
                C77985p.m245040q(errorText, checkoutText, clientSideAnalytics, (Function0) objMo12199O4, interfaceC3048aMo12172C, 0);
                onLoadingFinished.invoke();
                interfaceC3048aMo12172C.mo12262r();
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: com.expedia.packages.udp.k
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return PackagesUDPBottomPriceSummaryWidget.PriceSummaryCompose$lambda$30(this.f53950d, data, onCheckoutClicked, onLoadingFinished, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    public final void calculateDynamicWidthAndSetOrientation() {
        measure(0, 0);
        if ((((getMeasuredWidth() / 2.1d) - getPriceView().getMeasuredWidth()) - getStpPriceView().getMeasuredWidth()) - DeviceUtils.dpToPx(getContext(), 24) <= MapConstants.DEFAULT_COORDINATE) {
            getStpPriceViewRight().setVisibility(8);
            setDisclaimerIcon(false);
        } else {
            getStpPriceViewRight().setVisibility(0);
            getStpPriceView().setVisibility(8);
            getPriceContainer().setOrientation(0);
            setDisclaimerIcon(true);
        }
    }

    public final void disposeSubscriptions() {
        getViewModel().getCompositeDisposable().dispose();
    }

    @NotNull
    public final PackagesUDPBottomPriceSummaryWidgetViewModel getViewModel() {
        PackagesUDPBottomPriceSummaryWidgetViewModel packagesUDPBottomPriceSummaryWidgetViewModel = this.viewModel;
        if (packagesUDPBottomPriceSummaryWidgetViewModel != null) {
            return packagesUDPBottomPriceSummaryWidgetViewModel;
        }
        Intrinsics.m123828w("viewModel");
        return null;
    }

    public final void refreshCompose() {
        if (getViewModel().getShouldUseSharedUI()) {
            getComposePriceSummary().disposeComposition();
        }
        getErrorTextView().disposeComposition();
    }

    public final void setViewModel(@NotNull PackagesUDPBottomPriceSummaryWidgetViewModel packagesUDPBottomPriceSummaryWidgetViewModel) {
        Intrinsics.checkNotNullParameter(packagesUDPBottomPriceSummaryWidgetViewModel, "<set-?>");
        this.viewModel = packagesUDPBottomPriceSummaryWidgetViewModel;
    }

    public final void setup(@NotNull final PackagesUDPBottomPriceSummaryWidgetViewModel viewModel, @NotNull AccessibilityProvider accessibilityProvider, @NotNull final Function0<Unit> onFinished, @NotNull final Function0<Unit> onButtonClick) {
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        Intrinsics.checkNotNullParameter(accessibilityProvider, "accessibilityProvider");
        Intrinsics.checkNotNullParameter(onFinished, "onFinished");
        Intrinsics.checkNotNullParameter(onButtonClick, "onButtonClick");
        setViewModel(viewModel);
        this.accessibilityProvider = accessibilityProvider;
        if (viewModel.getShouldUseSharedUI()) {
            hideLegacyPriceSummary();
            ViewExtensionsKt.setVisibility(getComposePriceSummary(), true);
            getComposePriceSummary().setContent(C76975c.m241306c(1173126032, true, new Function2<InterfaceC3048a, Integer, Unit>() { // from class: com.expedia.packages.udp.PackagesUDPBottomPriceSummaryWidget.setup.1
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
                        C3049b.m12472S(1173126032, i14, -1, "com.expedia.packages.udp.PackagesUDPBottomPriceSummaryWidget.setup.<anonymous> (PackagesUDPBottomPriceSummaryWidget.kt:90)");
                    }
                    final PackagesUDPBottomPriceSummaryWidgetViewModel packagesUDPBottomPriceSummaryWidgetViewModel = viewModel;
                    final PackagesUDPBottomPriceSummaryWidget packagesUDPBottomPriceSummaryWidget = this;
                    final Function0<Unit> function0 = onButtonClick;
                    final Function0<Unit> function02 = onFinished;
                    kotlin.Function0.m31514c(C76975c.m241308e(1494837051, true, new Function2<InterfaceC3048a, Integer, Unit>() { // from class: com.expedia.packages.udp.PackagesUDPBottomPriceSummaryWidget.setup.1.1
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
                                C3049b.m12472S(1494837051, i15, -1, "com.expedia.packages.udp.PackagesUDPBottomPriceSummaryWidget.setup.<anonymous>.<anonymous> (PackagesUDPBottomPriceSummaryWidget.kt:91)");
                            }
                            final PackagesUDPBottomPriceSummaryWidgetViewModel packagesUDPBottomPriceSummaryWidgetViewModel2 = packagesUDPBottomPriceSummaryWidgetViewModel;
                            final PackagesUDPBottomPriceSummaryWidget packagesUDPBottomPriceSummaryWidget2 = packagesUDPBottomPriceSummaryWidget;
                            final Function0<Unit> function03 = function0;
                            final Function0<Unit> function04 = function02;
                            kotlin.Function0.m31516e(C76975c.m241308e(-115463199, true, new Function2<InterfaceC3048a, Integer, Unit>() { // from class: com.expedia.packages.udp.PackagesUDPBottomPriceSummaryWidget.setup.1.1.1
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
                                        C3049b.m12472S(-115463199, i16, -1, "com.expedia.packages.udp.PackagesUDPBottomPriceSummaryWidget.setup.<anonymous>.<anonymous>.<anonymous> (PackagesUDPBottomPriceSummaryWidget.kt:92)");
                                    }
                                    InterfaceC74591w pkgUDPTracking = packagesUDPBottomPriceSummaryWidgetViewModel2.getPkgUDPTracking();
                                    final PackagesUDPBottomPriceSummaryWidget packagesUDPBottomPriceSummaryWidget3 = packagesUDPBottomPriceSummaryWidget2;
                                    final PackagesUDPBottomPriceSummaryWidgetViewModel packagesUDPBottomPriceSummaryWidgetViewModel3 = packagesUDPBottomPriceSummaryWidgetViewModel2;
                                    final Function0<Unit> function05 = function03;
                                    final Function0<Unit> function06 = function04;
                                    C66903q.m209707F(pkgUDPTracking, C76975c.m241308e(1876082549, true, new Function2<InterfaceC3048a, Integer, Unit>() { // from class: com.expedia.packages.udp.PackagesUDPBottomPriceSummaryWidget.setup.1.1.1.1
                                        @Override // kotlin.jvm.functions.Function2
                                        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a4, Integer num) throws Resources.NotFoundException {
                                            invoke(interfaceC3048a4, num.intValue());
                                            return Unit.f159932a;
                                        }

                                        public final void invoke(InterfaceC3048a interfaceC3048a4, int i17) throws Resources.NotFoundException {
                                            if ((i17 & 3) == 2 && interfaceC3048a4.mo12229d()) {
                                                interfaceC3048a4.mo12256p();
                                                return;
                                            }
                                            if (C3049b.m12463J()) {
                                                C3049b.m12472S(1876082549, i17, -1, "com.expedia.packages.udp.PackagesUDPBottomPriceSummaryWidget.setup.<anonymous>.<anonymous>.<anonymous>.<anonymous> (PackagesUDPBottomPriceSummaryWidget.kt:93)");
                                            }
                                            packagesUDPBottomPriceSummaryWidget3.PriceSummaryCompose(packagesUDPBottomPriceSummaryWidgetViewModel3.getData(), function05, function06, interfaceC3048a4, 0);
                                            if (C3049b.m12463J()) {
                                                C3049b.m12471R();
                                            }
                                        }
                                    }, interfaceC3048a3, 54), interfaceC3048a3, 48);
                                    if (C3049b.m12463J()) {
                                        C3049b.m12471R();
                                    }
                                }
                            }, interfaceC3048a2, 54), interfaceC3048a2, 6);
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
            return;
        }
        ViewExtensionsKt.setVisibility(getComposePriceSummary(), false);
        TextView textView = (TextView) getCheckoutButton().findViewById(C9671R.id.uds_button_label);
        textView.setGravity(17);
        textView.setMaxLines(2);
        InterfaceC83962c interfaceC83962cSubscribe = viewModel.getFlightsRateDetailsResponseReceived().subscribe(new InterfaceC88517g() { // from class: com.expedia.packages.udp.PackagesUDPBottomPriceSummaryWidget.setup.3
            @Override // zs3.InterfaceC88517g
            public final void accept(Unit unit) {
                PackagesUDPBottomPriceSummaryWidget.this.handleSuccessData(onButtonClick);
                PackagesUDPBottomPriceSummaryWidget.this.handleErrorData(onButtonClick);
                onFinished.invoke();
            }
        });
        Intrinsics.checkNotNullExpressionValue(interfaceC83962cSubscribe, "subscribe(...)");
        DisposableExtensionsKt.addTo(interfaceC83962cSubscribe, viewModel.getCompositeDisposable());
    }
}
