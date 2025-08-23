package com.expedia.bookings.sdui.bottomSheet;

import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.compose.foundation.C1882e;
import androidx.compose.foundation.layout.C1998d1;
import androidx.compose.foundation.layout.C2008g;
import androidx.compose.foundation.layout.C2036p;
import androidx.compose.foundation.layout.C2043r1;
import androidx.compose.foundation.layout.C2044s;
import androidx.compose.foundation.layout.C2049t1;
import androidx.compose.material.C2738f2;
import androidx.compose.material.C2809s0;
import androidx.compose.material.EnumC2743g2;
import androidx.compose.p019ui.C3093f;
import androidx.compose.p019ui.InterfaceC3070c;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.graphics.Color;
import androidx.compose.p019ui.layout.InterfaceC3321k0;
import androidx.compose.p019ui.node.InterfaceC3377c;
import androidx.compose.p019ui.platform.C3519q2;
import androidx.compose.p019ui.platform.ComposeView;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.expedia.bookings.androidcommon.dialog.FullScreenDialogFragment;
import com.expedia.bookings.androidcommon.extensions.FragmentExtensionsKt;
import com.expedia.bookings.androidcommon.navigation.TripsAction;
import com.expedia.bookings.data.sdui.SDUIAction;
import com.expedia.bookings.data.sdui.SDUIAnalytics;
import com.expedia.bookings.data.sdui.SDUIImage;
import com.expedia.bookings.data.sdui.text.SDUIPlainText;
import com.expedia.bookings.data.sdui.trips.SDUIButton;
import com.expedia.bookings.data.sdui.trips.SDUITripsButton;
import com.expedia.bookings.data.sdui.trips.SDUITripsToolbar;
import com.expedia.bookings.data.sdui.trips.SDUITripsToolbarActions;
import com.expedia.bookings.utils.theme.AppThemeKt;
import com.expediagroup.egds.components.core.composables.C18399a0;
import com.expediagroup.egds.components.core.composables.C18465v0;
import com.expediagroup.egds.components.core.composables.EGDSButtonKt;
import com.expediagroup.egds.tokens.C18518c;
import ge.EgdsHeading;
import hz2.C33416e;
import kotlin.C33736j;
import kotlin.C53447i;
import kotlin.C53451i3;
import kotlin.C53512x1;
import kotlin.InterfaceC53450i2;
import kotlin.InterfaceC53486r;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.C41062e;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import md0.um0;
import md0.vr0;
import md3.AbstractC52073a;
import org.jetbrains.annotations.NotNull;
import p658v0.C76975c;
import qc3.AbstractC62205g;
import qc3.AbstractC62206h;
import qc3.EGDSImageRoundCorner;
import qc3.EnumC62199a;
import qc3.EnumC62201c;
import qc3.EnumC62202d;
import qc3.EnumC62203e;
import qq1.C62931l;
import rz2.C66903q;
import sw3.AbstractC70099b;
import tz2.InterfaceC74590v;
import tz2.InterfaceC74591w;
import xb3.AbstractC82436f;
import xb3.AbstractC82441k;
import xb3.EnumC82438h;
import xv3.C84086k;
import xv3.InterfaceC84103o0;

/* compiled from: TripsOpenDrawerDialog.kt */
@Metadata(m122959d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J!\u0010\t\u001a\u00020\b2\b\u0010\u0005\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\t\u0010\nJ+\u0010\u0012\u001a\u00020\u00112\u0006\u0010\f\u001a\u00020\u000b2\b\u0010\u000e\u001a\u0004\u0018\u00010\r2\b\u0010\u0010\u001a\u0004\u0018\u00010\u000fH\u0016¢\u0006\u0004\b\u0012\u0010\u0013J%\u0010\u0017\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00142\f\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\b0\u0015H\u0007¢\u0006\u0004\b\u0017\u0010\u0018J\u0017\u0010\u001b\u001a\u00020\b2\u0006\u0010\u001a\u001a\u00020\u0019H\u0007¢\u0006\u0004\b\u001b\u0010\u001cJ\u000f\u0010\u001d\u001a\u00020\bH\u0016¢\u0006\u0004\b\u001d\u0010\u0003R\u001b\u0010#\u001a\u00020\u001e8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u001f\u0010 \u001a\u0004\b!\u0010\"¨\u0006$"}, m122960d2 = {"Lcom/expedia/bookings/sdui/bottomSheet/TripsOpenDrawerDialog;", "Lcom/expedia/bookings/androidcommon/dialog/FullScreenDialogFragment;", "<init>", "()V", "Lcom/expedia/bookings/data/sdui/SDUIAction;", "action", "Ltz2/v;", "tracking", "", "trackEvent", "(Lcom/expedia/bookings/data/sdui/SDUIAction;Ltz2/v;)V", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "Landroid/os/Bundle;", "savedInstanceState", "Landroid/view/View;", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", "Lcom/expedia/bookings/androidcommon/navigation/TripsAction$OpenDrawerAction;", "Lkotlin/Function0;", "onClose", "Content", "(Lcom/expedia/bookings/androidcommon/navigation/TripsAction$OpenDrawerAction;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/a;I)V", "Lcom/expedia/bookings/data/sdui/SDUIImage;", "sduiImage", "imageContent", "(Lcom/expedia/bookings/data/sdui/SDUIImage;Landroidx/compose/runtime/a;I)V", "onResume", "Lcom/expedia/bookings/sdui/bottomSheet/TripsComposableDrawerFragmentArgs;", "args$delegate", "Li7/j;", "getArgs", "()Lcom/expedia/bookings/sdui/bottomSheet/TripsComposableDrawerFragmentArgs;", "args", "trips_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes3.dex */
public final class TripsOpenDrawerDialog extends FullScreenDialogFragment {
    public static final int $stable = 8;

    /* renamed from: args$delegate, reason: from kotlin metadata */
    @NotNull
    private final C33736j args = new C33736j(Reflection.m123839c(TripsComposableDrawerFragmentArgs.class), new Function0<Bundle>() { // from class: com.expedia.bookings.sdui.bottomSheet.TripsOpenDrawerDialog$special$$inlined$navArgs$1
        {
            super(0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // kotlin.jvm.functions.Function0
        @NotNull
        public final Bundle invoke() {
            Bundle arguments = this.getArguments();
            if (arguments != null) {
                return arguments;
            }
            throw new IllegalStateException("Fragment " + this + " has null arguments");
        }
    });

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit Content$lambda$8(TripsOpenDrawerDialog tripsOpenDrawerDialog, TripsAction.OpenDrawerAction openDrawerAction, Function0 function0, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        tripsOpenDrawerDialog.Content(openDrawerAction, function0, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final TripsComposableDrawerFragmentArgs getArgs() {
        return (TripsComposableDrawerFragmentArgs) this.args.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit imageContent$lambda$9(TripsOpenDrawerDialog tripsOpenDrawerDialog, SDUIImage sDUIImage, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        tripsOpenDrawerDialog.imageContent(sDUIImage, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void trackEvent(SDUIAction action, InterfaceC74590v tracking) {
        SDUIAnalytics analytics;
        if (action == null || (analytics = action.getAnalytics()) == null) {
            return;
        }
        InterfaceC74590v.a.m234672f(tracking, analytics.getRefId(), analytics.getLink(), vr0.f205000g.getRawValue(), null, 8, null);
    }

    public final void Content(@NotNull final TripsAction.OpenDrawerAction action, @NotNull Function0<Unit> function0, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        int i16;
        C18518c c18518c;
        int i17;
        int i18;
        final Function0<Unit> onClose = function0;
        Intrinsics.checkNotNullParameter(action, "action");
        Intrinsics.checkNotNullParameter(onClose, "onClose");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-575166736);
        if ((i14 & 6) == 0) {
            i15 = ((i14 & 8) == 0 ? interfaceC3048aMo12172C.mo12268t(action) : interfaceC3048aMo12172C.mo12203Q(action) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(onClose) ? 32 : 16;
        }
        if ((i14 & 384) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(this) ? 256 : 128;
        }
        int i19 = i15;
        if ((i19 & 147) == 146 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-575166736, i19, -1, "com.expedia.bookings.sdui.bottomSheet.TripsOpenDrawerDialog.Content (TripsOpenDrawerDialog.kt:116)");
            }
            Modifier.Companion companion = Modifier.INSTANCE;
            Modifier modifierM15206a = C3519q2.m15206a(companion, "ContentDrawer");
            C2008g c2008g = C2008g.f10113a;
            C2008g.m mVarM7427h = c2008g.m7427h();
            InterfaceC3070c.Companion companion2 = InterfaceC3070c.INSTANCE;
            InterfaceC3321k0 interfaceC3321k0M7539a = C2036p.m7539a(mVarM7427h, companion2.m12808k(), interfaceC3048aMo12172C, 0);
            int iM167445a = C53447i.m167445a(interfaceC3048aMo12172C, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048aMo12172C.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048aMo12172C, modifierM15206a);
            InterfaceC3377c.Companion companion3 = InterfaceC3377c.INSTANCE;
            Function0<InterfaceC3377c> function0M14357a = companion3.m14357a();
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
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7539a, companion3.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, companion3.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b = companion3.m14358b();
            if (interfaceC3048aM167455a.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
                interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
                interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
            }
            C53451i3.m167457c(interfaceC3048aM167455a, modifierM12883f, companion3.m14362f());
            C2044s c2044s = C2044s.f10280a;
            Color.Companion companion4 = Color.INSTANCE;
            C2809s0.m11172a(null, companion4.m13135e(), 0.0f, 0.0f, interfaceC3048aMo12172C, 48, 13);
            Modifier modifierM6778d = C1882e.m6778d(C2043r1.m7569d(C2043r1.m7573h(companion, 0.0f, 1, null), 0.0f, 1, null), companion4.m13139i(), null, 2, null);
            C18518c c18518c2 = C18518c.f60317a;
            int i24 = C18518c.f60318b;
            Modifier modifierM7348k = C1998d1.m7348k(modifierM6778d, c18518c2.m48247R4(interfaceC3048aMo12172C, i24));
            InterfaceC3321k0 interfaceC3321k0M7539a2 = C2036p.m7539a(c2008g.m7427h(), companion2.m12808k(), interfaceC3048aMo12172C, 0);
            int iM167445a2 = C53447i.m167445a(interfaceC3048aMo12172C, 0);
            InterfaceC53486r interfaceC53486rMo12239i2 = interfaceC3048aMo12172C.mo12239i();
            Modifier modifierM12883f2 = C3093f.m12883f(interfaceC3048aMo12172C, modifierM7348k);
            Function0<InterfaceC3377c> function0M14357a2 = companion3.m14357a();
            if (interfaceC3048aMo12172C.mo12178E() == null) {
                C53447i.m167447c();
            }
            interfaceC3048aMo12172C.mo12250n();
            if (interfaceC3048aMo12172C.getInserting()) {
                interfaceC3048aMo12172C.mo12213V(function0M14357a2);
            } else {
                interfaceC3048aMo12172C.mo12241j();
            }
            InterfaceC3048a interfaceC3048aM167455a2 = C53451i3.m167455a(interfaceC3048aMo12172C);
            C53451i3.m167457c(interfaceC3048aM167455a2, interfaceC3321k0M7539a2, companion3.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a2, interfaceC53486rMo12239i2, companion3.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b2 = companion3.m14358b();
            if (interfaceC3048aM167455a2.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a2.mo12199O(), Integer.valueOf(iM167445a2))) {
                interfaceC3048aM167455a2.mo12187I(Integer.valueOf(iM167445a2));
                interfaceC3048aM167455a2.mo12235g(Integer.valueOf(iM167445a2), function2M14358b2);
            }
            C53451i3.m167457c(interfaceC3048aM167455a2, modifierM12883f2, companion3.m14362f());
            String heading = action.getDrawer().getHeading();
            interfaceC3048aMo12172C.mo12271u(-908628117);
            if (heading == null) {
                c18518c = c18518c2;
                i16 = i24;
            } else {
                i16 = i24;
                c18518c = c18518c2;
                C62931l.m195906b(C3519q2.m15206a(companion, "EGDSHeadingDrawer"), new EgdsHeading(heading, um0.f202302i), null, null, 0, interfaceC3048aMo12172C, 6, 28);
                Unit unit = Unit.f159932a;
            }
            interfaceC3048aMo12172C.mo12262r();
            SDUIImage image = action.getDrawer().getImage();
            interfaceC3048aMo12172C.mo12271u(-908617664);
            if (image != null) {
                imageContent(image, interfaceC3048aMo12172C, (i19 >> 3) & 112);
                Unit unit2 = Unit.f159932a;
            }
            interfaceC3048aMo12172C.mo12262r();
            SDUIPlainText primaryText = action.getDrawer().getPrimaryText();
            interfaceC3048aMo12172C.mo12271u(-908614167);
            if (primaryText == null) {
                i17 = 0;
            } else {
                i17 = 0;
                C18465v0.m46468a(primaryText.getText(), new AbstractC52073a.d(null, null, 0, null, 15, null), C3519q2.m15206a(companion, "PrimaryTextDrawer"), 0, 0, null, interfaceC3048aMo12172C, (AbstractC52073a.d.f208128f << 3) | 384, 56);
                interfaceC3048aMo12172C = interfaceC3048aMo12172C;
                Unit unit3 = Unit.f159932a;
            }
            interfaceC3048aMo12172C.mo12262r();
            SDUIPlainText secondaryText = action.getDrawer().getSecondaryText();
            interfaceC3048aMo12172C.mo12271u(-908605301);
            if (secondaryText == null) {
                i18 = i16;
            } else {
                int i25 = i16;
                C2049t1.m7612a(C2043r1.m7587v(companion, c18518c.m48128C5(interfaceC3048aMo12172C, i25)), interfaceC3048aMo12172C, i17);
                InterfaceC3048a interfaceC3048a2 = interfaceC3048aMo12172C;
                i18 = i25;
                C18465v0.m46468a(secondaryText.getText(), new AbstractC52073a.d(null, null, 0, null, 15, null), C3519q2.m15206a(companion, "SecondaryTextDrawer"), 0, 0, null, interfaceC3048a2, (AbstractC52073a.d.f208128f << 3) | 384, 56);
                interfaceC3048aMo12172C = interfaceC3048a2;
                Unit unit4 = Unit.f159932a;
            }
            interfaceC3048aMo12172C.mo12262r();
            SDUITripsButton buttons = action.getDrawer().getButtons();
            interfaceC3048aMo12172C.mo12271u(-908594421);
            if (buttons == null) {
                onClose = function0;
            } else {
                C2049t1.m7612a(C2043r1.m7587v(companion, c18518c.m48128C5(interfaceC3048aMo12172C, i18)), interfaceC3048aMo12172C, 0);
                InterfaceC3048a interfaceC3048a3 = interfaceC3048aMo12172C;
                onClose = function0;
                EGDSButtonKt.m45618g(new AbstractC82441k.Primary(EnumC82438h.f340253g), onClose, C3519q2.m15206a(C2043r1.m7573h(companion, 0.0f, 1, null), "ButtonDrawer"), AbstractC82436f.d.f340245d, buttons.getPrimary(), null, false, false, false, null, interfaceC3048a3, (i19 & 112) | 3462, 992);
                interfaceC3048aMo12172C = interfaceC3048a3;
                Unit unit5 = Unit.f159932a;
            }
            interfaceC3048aMo12172C.mo12262r();
            interfaceC3048aMo12172C.mo12244l();
            interfaceC3048aMo12172C.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: com.expedia.bookings.sdui.bottomSheet.i
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return TripsOpenDrawerDialog.Content$lambda$8(this.f49000d, action, onClose, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    public final void imageContent(@NotNull final SDUIImage sduiImage, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        InterfaceC3048a interfaceC3048a2;
        Intrinsics.checkNotNullParameter(sduiImage, "sduiImage");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(1989353424);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(sduiImage) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i15 & 3) == 2 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            interfaceC3048a2 = interfaceC3048aMo12172C;
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(1989353424, i15, -1, "com.expedia.bookings.sdui.bottomSheet.TripsOpenDrawerDialog.imageContent (TripsOpenDrawerDialog.kt:168)");
            }
            interfaceC3048a2 = interfaceC3048aMo12172C;
            C18399a0.m45666b(new AbstractC62206h.Remote(sduiImage.getUrl(), true, null, false, 12, null), C3519q2.m15206a(Modifier.INSTANCE, "ImageDrawer"), sduiImage.getDescription(), new AbstractC62205g.FillMaxWidth(0.0f, 1, null), EnumC62199a.f247569f, new EGDSImageRoundCorner(EnumC62203e.f247605f, C41062e.m123518e(EnumC62202d.f247599j)), EnumC62201c.f247586d, 0, false, null, null, null, null, interfaceC3048a2, 1794096, 0, 8064);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048a2.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: com.expedia.bookings.sdui.bottomSheet.h
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return TripsOpenDrawerDialog.imageContent$lambda$9(this.f48997d, sduiImage, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    @Override // androidx.fragment.app.Fragment
    @NotNull
    public View onCreateView(@NotNull LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        AbstractC70099b.Companion companion = AbstractC70099b.INSTANCE;
        String tripsDrawerArguments = getArgs().getTripsDrawerArguments();
        companion.getSerializersModule();
        final TripsAction.OpenDrawerAction openDrawerAction = (TripsAction.OpenDrawerAction) companion.mo175548b(TripsAction.OpenDrawerAction.INSTANCE.serializer(), tripsDrawerArguments);
        Context contextRequireContext = requireContext();
        Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
        ComposeView composeView = new ComposeView(contextRequireContext, null, 0, 6, null);
        composeView.setContent(C76975c.m241306c(-1789069040, true, new Function2<InterfaceC3048a, Integer, Unit>() { // from class: com.expedia.bookings.sdui.bottomSheet.TripsOpenDrawerDialog$onCreateView$1$1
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
                    C3049b.m12472S(-1789069040, i14, -1, "com.expedia.bookings.sdui.bottomSheet.TripsOpenDrawerDialog.onCreateView.<anonymous>.<anonymous> (TripsOpenDrawerDialog.kt:72)");
                }
                final TripsOpenDrawerDialog tripsOpenDrawerDialog = this.this$0;
                final TripsAction.OpenDrawerAction openDrawerAction2 = openDrawerAction;
                AppThemeKt.AppTheme(C76975c.m241308e(210630395, true, new Function2<InterfaceC3048a, Integer, Unit>() { // from class: com.expedia.bookings.sdui.bottomSheet.TripsOpenDrawerDialog$onCreateView$1$1.1

                    /* compiled from: TripsOpenDrawerDialog.kt */
                    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
                    @SourceDebugExtension
                    /* renamed from: com.expedia.bookings.sdui.bottomSheet.TripsOpenDrawerDialog$onCreateView$1$1$1$1, reason: invalid class name */
                    public static final class AnonymousClass1 implements Function2<InterfaceC3048a, Integer, Unit> {
                        final /* synthetic */ TripsAction.OpenDrawerAction $action;
                        final /* synthetic */ TripsOpenDrawerDialog this$0;

                        /* compiled from: TripsOpenDrawerDialog.kt */
                        @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
                        @SourceDebugExtension
                        /* renamed from: com.expedia.bookings.sdui.bottomSheet.TripsOpenDrawerDialog$onCreateView$1$1$1$1$2, reason: invalid class name */
                        public static final class AnonymousClass2 implements Function2<InterfaceC3048a, Integer, Unit> {
                            final /* synthetic */ TripsAction.OpenDrawerAction $action;
                            final /* synthetic */ InterfaceC84103o0 $scope;
                            final /* synthetic */ C2738f2 $state;
                            final /* synthetic */ InterfaceC74590v $tracking;
                            final /* synthetic */ TripsOpenDrawerDialog this$0;

                            public AnonymousClass2(TripsOpenDrawerDialog tripsOpenDrawerDialog, TripsAction.OpenDrawerAction openDrawerAction, InterfaceC84103o0 interfaceC84103o0, C2738f2 c2738f2, InterfaceC74590v interfaceC74590v) {
                                this.this$0 = tripsOpenDrawerDialog;
                                this.$action = openDrawerAction;
                                this.$scope = interfaceC84103o0;
                                this.$state = c2738f2;
                                this.$tracking = interfaceC74590v;
                            }

                            /* JADX INFO: Access modifiers changed from: private */
                            public static final Unit invoke$lambda$1$lambda$0(InterfaceC84103o0 interfaceC84103o0, TripsOpenDrawerDialog tripsOpenDrawerDialog, TripsAction.OpenDrawerAction openDrawerAction, InterfaceC74590v interfaceC74590v, C2738f2 c2738f2) {
                                C84086k.m264625d(interfaceC84103o0, null, null, new TripsOpenDrawerDialog$onCreateView$1$1$1$1$2$1$1$1(c2738f2, null), 3, null);
                                SDUITripsButton buttons = openDrawerAction.getDrawer().getButtons();
                                tripsOpenDrawerDialog.trackEvent(buttons != null ? buttons.getAction() : null, interfaceC74590v);
                                tripsOpenDrawerDialog.dismiss();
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
                                    C3049b.m12472S(-1025750595, i14, -1, "com.expedia.bookings.sdui.bottomSheet.TripsOpenDrawerDialog.onCreateView.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (TripsOpenDrawerDialog.kt:99)");
                                }
                                TripsOpenDrawerDialog tripsOpenDrawerDialog = this.this$0;
                                TripsAction.OpenDrawerAction openDrawerAction = this.$action;
                                interfaceC3048a.mo12271u(335525861);
                                boolean zMo12203Q = interfaceC3048a.mo12203Q(this.$scope) | interfaceC3048a.mo12203Q(this.$state) | interfaceC3048a.mo12203Q(this.this$0) | interfaceC3048a.mo12203Q(this.$action) | interfaceC3048a.mo12203Q(this.$tracking);
                                final InterfaceC84103o0 interfaceC84103o0 = this.$scope;
                                final TripsOpenDrawerDialog tripsOpenDrawerDialog2 = this.this$0;
                                final TripsAction.OpenDrawerAction openDrawerAction2 = this.$action;
                                final InterfaceC74590v interfaceC74590v = this.$tracking;
                                final C2738f2 c2738f2 = this.$state;
                                Object objMo12199O = interfaceC3048a.mo12199O();
                                if (zMo12203Q || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                                    Function0 function0 = 
                                    /*  JADX ERROR: Method code generation error
                                        jadx.core.utils.exceptions.CodegenException: Error generate insn: 0x0065: CONSTRUCTOR (r2v8 'function0' kotlin.jvm.functions.Function0) = 
                                          (r3v0 'interfaceC84103o0' xv3.o0 A[DONT_INLINE])
                                          (r4v0 'tripsOpenDrawerDialog2' com.expedia.bookings.sdui.bottomSheet.TripsOpenDrawerDialog A[DONT_INLINE])
                                          (r5v0 'openDrawerAction2' com.expedia.bookings.androidcommon.navigation.TripsAction$OpenDrawerAction A[DONT_INLINE])
                                          (r6v0 'interfaceC74590v' tz2.v A[DONT_INLINE])
                                          (r7v0 'c2738f2' androidx.compose.material.f2 A[DONT_INLINE])
                                         A[DECLARE_VAR, MD:(xv3.o0, com.expedia.bookings.sdui.bottomSheet.TripsOpenDrawerDialog, com.expedia.bookings.androidcommon.navigation.TripsAction$OpenDrawerAction, tz2.v, androidx.compose.material.f2):void (m)] (LINE:7) call: com.expedia.bookings.sdui.bottomSheet.l.<init>(xv3.o0, com.expedia.bookings.sdui.bottomSheet.TripsOpenDrawerDialog, com.expedia.bookings.androidcommon.navigation.TripsAction$OpenDrawerAction, tz2.v, androidx.compose.material.f2):void type: CONSTRUCTOR in method: com.expedia.bookings.sdui.bottomSheet.TripsOpenDrawerDialog.onCreateView.1.1.1.1.2.invoke(androidx.compose.runtime.a, int):void, file: classes3.dex
                                        	at jadx.core.codegen.InsnGen.makeInsn(InsnGen.java:310)
                                        	at jadx.core.codegen.InsnGen.makeInsn(InsnGen.java:273)
                                        	at jadx.core.codegen.RegionGen.makeSimpleBlock(RegionGen.java:94)
                                        	at jadx.core.dex.nodes.IBlock.generate(IBlock.java:15)
                                        	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                        	at jadx.core.dex.regions.Region.generate(Region.java:35)
                                        	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                        	at jadx.core.codegen.RegionGen.makeRegionIndent(RegionGen.java:83)
                                        	at jadx.core.codegen.RegionGen.makeIf(RegionGen.java:126)
                                        	at jadx.core.dex.regions.conditions.IfRegion.generate(IfRegion.java:90)
                                        	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                        	at jadx.core.dex.regions.Region.generate(Region.java:35)
                                        	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                        	at jadx.core.dex.regions.Region.generate(Region.java:35)
                                        	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                        	at jadx.core.dex.regions.Region.generate(Region.java:35)
                                        	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                        	at jadx.core.codegen.MethodGen.addRegionInsns(MethodGen.java:298)
                                        	at jadx.core.codegen.MethodGen.addInstructions(MethodGen.java:277)
                                        	at jadx.core.codegen.ClassGen.addMethodCode(ClassGen.java:410)
                                        	at jadx.core.codegen.ClassGen.addMethod(ClassGen.java:335)
                                        	at jadx.core.codegen.ClassGen.lambda$addInnerClsAndMethods$3(ClassGen.java:301)
                                        	at java.base/java.util.stream.ForEachOps$ForEachOp$OfRef.accept(ForEachOps.java:183)
                                        	at java.base/java.util.ArrayList.forEach(ArrayList.java:1511)
                                        	at java.base/java.util.stream.SortedOps$RefSortingSink.end(SortedOps.java:395)
                                        	at java.base/java.util.stream.Sink$ChainedReference.end(Sink.java:258)
                                        Caused by: jadx.core.utils.exceptions.JadxRuntimeException: Expected class to be processed at this point, class: com.expedia.bookings.sdui.bottomSheet.l, state: NOT_LOADED
                                        	at jadx.core.dex.nodes.ClassNode.ensureProcessed(ClassNode.java:304)
                                        	at jadx.core.codegen.InsnGen.inlineAnonymousConstructor(InsnGen.java:807)
                                        	at jadx.core.codegen.InsnGen.makeConstructor(InsnGen.java:730)
                                        	at jadx.core.codegen.InsnGen.makeInsnBody(InsnGen.java:418)
                                        	at jadx.core.codegen.InsnGen.makeInsn(InsnGen.java:303)
                                        	... 25 more
                                        */
                                    /*
                                        this = this;
                                        r0 = r10 & 3
                                        r1 = 2
                                        if (r0 != r1) goto L10
                                        boolean r0 = r9.mo12229d()
                                        if (r0 != 0) goto Lc
                                        goto L10
                                    Lc:
                                        r9.mo12256p()
                                        return
                                    L10:
                                        boolean r0 = androidx.compose.runtime.C3049b.m12463J()
                                        if (r0 == 0) goto L1f
                                        r0 = -1
                                        java.lang.String r1 = "com.expedia.bookings.sdui.bottomSheet.TripsOpenDrawerDialog.onCreateView.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (TripsOpenDrawerDialog.kt:99)"
                                        r2 = -1025750595(0xffffffffc2dc49bd, float:-110.14402)
                                        androidx.compose.runtime.C3049b.m12472S(r2, r10, r0, r1)
                                    L1f:
                                        com.expedia.bookings.sdui.bottomSheet.TripsOpenDrawerDialog r10 = r8.this$0
                                        com.expedia.bookings.androidcommon.navigation.TripsAction$OpenDrawerAction r0 = r8.$action
                                        r1 = 335525861(0x13ffb7e5, float:6.4552384E-27)
                                        r9.mo12271u(r1)
                                        xv3.o0 r1 = r8.$scope
                                        boolean r1 = r9.mo12203Q(r1)
                                        androidx.compose.material.f2 r2 = r8.$state
                                        boolean r2 = r9.mo12203Q(r2)
                                        r1 = r1 | r2
                                        com.expedia.bookings.sdui.bottomSheet.TripsOpenDrawerDialog r2 = r8.this$0
                                        boolean r2 = r9.mo12203Q(r2)
                                        r1 = r1 | r2
                                        com.expedia.bookings.androidcommon.navigation.TripsAction$OpenDrawerAction r2 = r8.$action
                                        boolean r2 = r9.mo12203Q(r2)
                                        r1 = r1 | r2
                                        tz2.v r2 = r8.$tracking
                                        boolean r2 = r9.mo12203Q(r2)
                                        r1 = r1 | r2
                                        xv3.o0 r3 = r8.$scope
                                        com.expedia.bookings.sdui.bottomSheet.TripsOpenDrawerDialog r4 = r8.this$0
                                        com.expedia.bookings.androidcommon.navigation.TripsAction$OpenDrawerAction r5 = r8.$action
                                        tz2.v r6 = r8.$tracking
                                        androidx.compose.material.f2 r7 = r8.$state
                                        java.lang.Object r8 = r9.mo12199O()
                                        if (r1 != 0) goto L63
                                        androidx.compose.runtime.a$a r1 = androidx.compose.runtime.InterfaceC3048a.INSTANCE
                                        java.lang.Object r1 = r1.m12453a()
                                        if (r8 != r1) goto L6c
                                    L63:
                                        com.expedia.bookings.sdui.bottomSheet.l r2 = new com.expedia.bookings.sdui.bottomSheet.l
                                        r2.<init>(r3, r4, r5, r6, r7)
                                        r9.mo12187I(r2)
                                        r8 = r2
                                    L6c:
                                        kotlin.jvm.functions.Function0 r8 = (kotlin.jvm.functions.Function0) r8
                                        r9.mo12262r()
                                        int r1 = com.expedia.bookings.androidcommon.navigation.TripsAction.OpenDrawerAction.$stable
                                        r10.Content(r0, r8, r9, r1)
                                        boolean r8 = androidx.compose.runtime.C3049b.m12463J()
                                        if (r8 == 0) goto L7f
                                        androidx.compose.runtime.C3049b.m12471R()
                                    L7f:
                                        return
                                    */
                                    throw new UnsupportedOperationException("Method not decompiled: com.expedia.bookings.sdui.bottomSheet.TripsOpenDrawerDialog$onCreateView$1$1.C122201.AnonymousClass1.AnonymousClass2.invoke(androidx.compose.runtime.a, int):void");
                                }
                            }

                            public AnonymousClass1(TripsOpenDrawerDialog tripsOpenDrawerDialog, TripsAction.OpenDrawerAction openDrawerAction) {
                                this.this$0 = tripsOpenDrawerDialog;
                                this.$action = openDrawerAction;
                            }

                            /* JADX INFO: Access modifiers changed from: private */
                            public static final boolean invoke$lambda$1$lambda$0(TripsOpenDrawerDialog tripsOpenDrawerDialog, TripsAction.OpenDrawerAction openDrawerAction, InterfaceC74590v interfaceC74590v, EnumC2743g2 proposedState) {
                                SDUITripsToolbarActions actions;
                                SDUIButton primary;
                                SDUITripsButton button;
                                Intrinsics.checkNotNullParameter(proposedState, "proposedState");
                                if (proposedState != EnumC2743g2.Hidden) {
                                    return true;
                                }
                                SDUITripsToolbar toolbar = openDrawerAction.getDrawer().getToolbar();
                                tripsOpenDrawerDialog.trackEvent((toolbar == null || (actions = toolbar.getActions()) == null || (primary = actions.getPrimary()) == null || (button = primary.getButton()) == null) ? null : button.getAction(), interfaceC74590v);
                                tripsOpenDrawerDialog.dismiss();
                                return true;
                            }

                            /* JADX INFO: Access modifiers changed from: private */
                            public static final Unit invoke$lambda$3$lambda$2(TripsOpenDrawerDialog tripsOpenDrawerDialog, TripsAction.OpenDrawerAction openDrawerAction, InterfaceC74590v interfaceC74590v, InterfaceC84103o0 interfaceC84103o0, C2738f2 c2738f2) {
                                SDUITripsToolbarActions actions;
                                SDUIButton primary;
                                SDUITripsButton button;
                                SDUITripsToolbar toolbar = openDrawerAction.getDrawer().getToolbar();
                                tripsOpenDrawerDialog.trackEvent((toolbar == null || (actions = toolbar.getActions()) == null || (primary = actions.getPrimary()) == null || (button = primary.getButton()) == null) ? null : button.getAction(), interfaceC74590v);
                                C84086k.m264625d(interfaceC84103o0, null, null, new TripsOpenDrawerDialog$onCreateView$1$1$1$1$1$1$1(c2738f2, null), 3, null);
                                tripsOpenDrawerDialog.dismiss();
                                return Unit.f159932a;
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
                                invoke(interfaceC3048a, num.intValue());
                                return Unit.f159932a;
                            }

                            public final void invoke(InterfaceC3048a interfaceC3048a, int i14) {
                                final InterfaceC74590v interfaceC74590v;
                                InterfaceC84103o0 interfaceC84103o0;
                                C2738f2 c2738f2;
                                if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                                    interfaceC3048a.mo12256p();
                                    return;
                                }
                                if (C3049b.m12463J()) {
                                    C3049b.m12472S(-1752417117, i14, -1, "com.expedia.bookings.sdui.bottomSheet.TripsOpenDrawerDialog.onCreateView.<anonymous>.<anonymous>.<anonymous>.<anonymous> (TripsOpenDrawerDialog.kt:74)");
                                }
                                final InterfaceC74590v tracking = ((InterfaceC74591w) interfaceC3048a.mo12231e(C66903q.m209722U())).getTracking();
                                EnumC2743g2 enumC2743g2 = EnumC2743g2.Expanded;
                                interfaceC3048a.mo12271u(-745532845);
                                boolean zMo12203Q = interfaceC3048a.mo12203Q(this.this$0) | interfaceC3048a.mo12203Q(this.$action) | interfaceC3048a.mo12203Q(tracking);
                                final TripsOpenDrawerDialog tripsOpenDrawerDialog = this.this$0;
                                final TripsAction.OpenDrawerAction openDrawerAction = this.$action;
                                Object objMo12199O = interfaceC3048a.mo12199O();
                                if (zMo12203Q || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                                    objMo12199O = 
                                    /*  JADX ERROR: Method code generation error
                                        jadx.core.utils.exceptions.CodegenException: Error generate insn: 0x0061: CONSTRUCTOR (r6v1 'objMo12199O' java.lang.Object) = 
                                          (r3v4 'tripsOpenDrawerDialog' com.expedia.bookings.sdui.bottomSheet.TripsOpenDrawerDialog A[DONT_INLINE])
                                          (r4v0 'openDrawerAction' com.expedia.bookings.androidcommon.navigation.TripsAction$OpenDrawerAction A[DONT_INLINE])
                                          (r8v0 'tracking' tz2.v A[DONT_INLINE])
                                         A[MD:(com.expedia.bookings.sdui.bottomSheet.TripsOpenDrawerDialog, com.expedia.bookings.androidcommon.navigation.TripsAction$OpenDrawerAction, tz2.v):void (m)] (LINE:11) call: com.expedia.bookings.sdui.bottomSheet.j.<init>(com.expedia.bookings.sdui.bottomSheet.TripsOpenDrawerDialog, com.expedia.bookings.androidcommon.navigation.TripsAction$OpenDrawerAction, tz2.v):void type: CONSTRUCTOR in method: com.expedia.bookings.sdui.bottomSheet.TripsOpenDrawerDialog.onCreateView.1.1.1.1.invoke(androidx.compose.runtime.a, int):void, file: classes3.dex
                                        	at jadx.core.codegen.InsnGen.makeInsn(InsnGen.java:310)
                                        	at jadx.core.codegen.InsnGen.makeInsn(InsnGen.java:273)
                                        	at jadx.core.codegen.RegionGen.makeSimpleBlock(RegionGen.java:94)
                                        	at jadx.core.dex.nodes.IBlock.generate(IBlock.java:15)
                                        	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                        	at jadx.core.dex.regions.Region.generate(Region.java:35)
                                        	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                        	at jadx.core.codegen.RegionGen.makeRegionIndent(RegionGen.java:83)
                                        	at jadx.core.codegen.RegionGen.makeIf(RegionGen.java:126)
                                        	at jadx.core.dex.regions.conditions.IfRegion.generate(IfRegion.java:90)
                                        	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                        	at jadx.core.dex.regions.Region.generate(Region.java:35)
                                        	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                        	at jadx.core.dex.regions.Region.generate(Region.java:35)
                                        	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                        	at jadx.core.dex.regions.Region.generate(Region.java:35)
                                        	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                        	at jadx.core.codegen.MethodGen.addRegionInsns(MethodGen.java:298)
                                        	at jadx.core.codegen.MethodGen.addInstructions(MethodGen.java:277)
                                        	at jadx.core.codegen.ClassGen.addMethodCode(ClassGen.java:410)
                                        	at jadx.core.codegen.ClassGen.addMethod(ClassGen.java:335)
                                        	at jadx.core.codegen.ClassGen.lambda$addInnerClsAndMethods$3(ClassGen.java:301)
                                        	at java.base/java.util.stream.ForEachOps$ForEachOp$OfRef.accept(ForEachOps.java:183)
                                        	at java.base/java.util.ArrayList.forEach(ArrayList.java:1511)
                                        	at java.base/java.util.stream.SortedOps$RefSortingSink.end(SortedOps.java:395)
                                        	at java.base/java.util.stream.Sink$ChainedReference.end(Sink.java:258)
                                        Caused by: jadx.core.utils.exceptions.JadxRuntimeException: Expected class to be processed at this point, class: com.expedia.bookings.sdui.bottomSheet.j, state: NOT_LOADED
                                        	at jadx.core.dex.nodes.ClassNode.ensureProcessed(ClassNode.java:304)
                                        	at jadx.core.codegen.InsnGen.inlineAnonymousConstructor(InsnGen.java:807)
                                        	at jadx.core.codegen.InsnGen.makeConstructor(InsnGen.java:730)
                                        	at jadx.core.codegen.InsnGen.makeInsnBody(InsnGen.java:418)
                                        	at jadx.core.codegen.InsnGen.makeInsn(InsnGen.java:303)
                                        	... 25 more
                                        */
                                    /*
                                        Method dump skipped, instructions count: 312
                                        To view this dump add '--comments-level debug' option
                                    */
                                    throw new UnsupportedOperationException("Method not decompiled: com.expedia.bookings.sdui.bottomSheet.TripsOpenDrawerDialog$onCreateView$1$1.C122201.AnonymousClass1.invoke(androidx.compose.runtime.a, int):void");
                                }
                            }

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
                                    C3049b.m12472S(210630395, i15, -1, "com.expedia.bookings.sdui.bottomSheet.TripsOpenDrawerDialog.onCreateView.<anonymous>.<anonymous>.<anonymous> (TripsOpenDrawerDialog.kt:73)");
                                }
                                C33416e.f126056a.m99020b(C76975c.m241308e(-1752417117, true, new AnonymousClass1(tripsOpenDrawerDialog, openDrawerAction2), interfaceC3048a2, 54), interfaceC3048a2, (C33416e.f126058c << 3) | 6);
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
                return composeView;
            }

            @Override // androidx.fragment.app.Fragment
            public void onResume() {
                super.onResume();
                FragmentExtensionsKt.addNavigateUpOnBackPressedCallback(this);
            }
        }
