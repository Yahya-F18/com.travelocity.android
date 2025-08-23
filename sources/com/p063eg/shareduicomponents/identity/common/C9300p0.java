package com.p063eg.shareduicomponents.identity.common;

import android.content.Context;
import android.content.res.Resources;
import androidx.compose.foundation.layout.C1998d1;
import androidx.compose.foundation.layout.C2008g;
import androidx.compose.foundation.layout.C2032n1;
import androidx.compose.foundation.layout.C2038p1;
import androidx.compose.foundation.layout.C2043r1;
import androidx.compose.foundation.layout.C2049t1;
import androidx.compose.foundation.layout.InterfaceC2035o1;
import androidx.compose.foundation.text.C2644v;
import androidx.compose.foundation.text.InterfaceC2642u;
import androidx.compose.p019ui.C3093f;
import androidx.compose.p019ui.InterfaceC3070c;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.focus.InterfaceC3127m;
import androidx.compose.p019ui.layout.InterfaceC3321k0;
import androidx.compose.p019ui.node.InterfaceC3377c;
import androidx.compose.p019ui.platform.AndroidCompositionLocals_androidKt;
import androidx.compose.p019ui.platform.C3448c1;
import androidx.compose.p019ui.platform.C3519q2;
import androidx.compose.p019ui.platform.InterfaceC3514p2;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import b82.AbstractC6229y0;
import b82.ButtonState;
import b82.CheckboxState;
import b82.InputState;
import b82.InterfaceC6183b0;
import b82.InterfaceC6184c;
import b82.InterfaceC6185c0;
import b82.InterfaceC6189e0;
import b82.InterfaceC6190f;
import b82.InterfaceC6199j0;
import b82.InterfaceC6206n;
import b82.InterfaceC6213q0;
import b82.InterfaceC6218t;
import b82.InterfaceC6219t0;
import b82.InterfaceC6223v0;
import b82.InterfaceC6226x;
import b82.InterfaceC6230z;
import b82.PartialError;
import cd3.AbstractC7990d;
import cd3.EnumC7989c;
import com.bex.graphqlmodels.egds.fragment.Icon;
import com.expedia.cars.utils.CarConstants;
import com.expediagroup.egds.components.core.composables.C18430g0;
import com.expediagroup.egds.components.core.composables.C18432h;
import com.expediagroup.egds.components.core.composables.C18448p;
import com.expediagroup.egds.components.core.composables.C18465v0;
import com.expediagroup.egds.components.core.composables.EGDSButtonKt;
import com.expediagroup.egds.tokens.C18518c;
import com.expediagroup.p150ui.platform.mojo.protocol.model.ConditionArgument;
import com.expediagroup.p150ui.platform.mojo.protocol.model.TextNodeElement;
import com.p063eg.shareduicomponents.common.composable.egds.text.egdsSpannableText.AbstractC9070a;
import com.p063eg.shareduicomponents.common.composable.egds.text.egdsSpannableText.C9098x;
import com.p063eg.shareduicomponents.identity.C9257R;
import com.p063eg.shareduicomponents.identity.common.AbstractC9312v0;
import g82.InterfaceC29132d;
import ge.EgdsSpannableText;
import java.util.List;
import ke.UiBanner;
import ke.UiLinkAction;
import ke.Uri;
import kotlin.C20488n0;
import kotlin.C20498q1;
import kotlin.C53447i;
import kotlin.C53451i3;
import kotlin.C53493s2;
import kotlin.C53512x1;
import kotlin.C53513x2;
import kotlin.C75356c;
import kotlin.C90424k;
import kotlin.C90425m;
import kotlin.InterfaceC53449i1;
import kotlin.InterfaceC53450i2;
import kotlin.InterfaceC53486r;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.collections.C41063f;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import md3.AbstractC52073a;
import md3.AbstractC52077e;
import nd3.EnumC54971t;
import okio.Segment;
import org.jetbrains.annotations.NotNull;
import p191dw.BrandLogoLockup;
import p191dw.RegulationsFooterBlock;
import p251fw.EGDSSpannableText;
import p251fw.EgdsIdentityStandardLink;
import p251fw.IdentityAnalyticsPair;
import p251fw.IdentitySpannableTextField;
import p251fw.IdentityStandardLink;
import p251fw.LoginAnalyticsInteractionEvent;
import p607t1.C71330i;
import p659v1.C77022g;
import p659v1.C77028m;
import p659v1.C77035t;
import p659v1.InterfaceC77038w;
import p662v4.C77246a;
import p689w1.EnumC78664a;
import qr1.C62963h;
import rz2.C66903q;
import sb3.EnumC68191p;
import si2.C68779c;
import tc3.EnumC72105i;
import tz2.InterfaceC74590v;
import tz2.InterfaceC74591w;
import v72.C77348h;
import wb3.AbstractC79142e;
import wb3.EnumC79139b;
import xb3.EGDSButtonAttributes;
import za3.C87005e;

/* compiled from: CommonUIComponents.kt */
@Metadata(m122959d1 = {"\u0000È\u0001\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\u001a+\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0001\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0007\u0010\b\u001a+\u0010\u000b\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\nH\u0007¢\u0006\u0004\b\u000b\u0010\f\u001a\u001f\u0010\r\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u0002H\u0007¢\u0006\u0004\b\r\u0010\u000e\u001a'\u0010\u0013\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0012\u001a\u00020\u0011H\u0007¢\u0006\u0004\b\u0013\u0010\u0014\u001a'\u0010\u0017\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0012\u001a\u00020\u0011H\u0007¢\u0006\u0004\b\u0017\u0010\u0018\u001a'\u0010\u0019\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0012\u001a\u00020\u0011H\u0007¢\u0006\u0004\b\u0019\u0010\u0018\u001a'\u0010\u001b\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0010\u001a\u00020\u001a2\u0006\u0010\u0012\u001a\u00020\u0011H\u0007¢\u0006\u0004\b\u001b\u0010\u001c\u001a'\u0010\u001e\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0010\u001a\u00020\u001d2\u0006\u0010\u0012\u001a\u00020\u0011H\u0007¢\u0006\u0004\b\u001e\u0010\u001f\u001a'\u0010!\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0010\u001a\u00020 2\u0006\u0010\u0012\u001a\u00020\u0011H\u0007¢\u0006\u0004\b!\u0010\"\u001a'\u0010'\u001a\u00020\u00062\u0006\u0010$\u001a\u00020#2\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010&\u001a\u00020%H\u0007¢\u0006\u0004\b'\u0010(\u001a7\u0010/\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010*\u001a\u00020)2\u0006\u0010,\u001a\u00020+2\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010.\u001a\u00020-H\u0007¢\u0006\u0004\b/\u00100\u001a\u0017\u00103\u001a\u00020\u00062\u0006\u00102\u001a\u000201H\u0007¢\u0006\u0004\b3\u00104\u001a)\u00108\u001a\u00020\u00062\u0006\u00106\u001a\u0002052\u0006\u0010\u0012\u001a\u00020\u00112\b\b\u0002\u00107\u001a\u00020\u0000H\u0007¢\u0006\u0004\b8\u00109\u001a!\u0010=\u001a\u00020\u00062\u0006\u0010;\u001a\u00020:2\b\b\u0002\u0010<\u001a\u00020\u0000H\u0007¢\u0006\u0004\b=\u0010>\u001a\u000f\u0010?\u001a\u00020\u0006H\u0007¢\u0006\u0004\b?\u0010@\u001a\u001f\u0010C\u001a\u00020\u00062\u0006\u0010B\u001a\u00020A2\u0006\u0010\u0003\u001a\u00020\u0002H\u0007¢\u0006\u0004\bC\u0010D\u001a1\u0010H\u001a\u00020\u00062\u0006\u0010F\u001a\u00020E2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0012\u001a\u00020\u00112\b\b\u0002\u0010G\u001a\u00020\nH\u0007¢\u0006\u0004\bH\u0010I\u001a'\u0010L\u001a\u00020\u00062\u0006\u0010K\u001a\u00020J2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0012\u001a\u00020\u0011H\u0007¢\u0006\u0004\bL\u0010M\u001aE\u0010S\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010O\u001a\u00020N2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0012\u001a\u00020\u00112\n\b\u0002\u0010P\u001a\u0004\u0018\u00010\u00002\u0006\u0010R\u001a\u00020QH\u0007¢\u0006\u0004\bS\u0010T\u001a'\u0010W\u001a\u00020\u00062\u0006\u0010V\u001a\u00020U2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0012\u001a\u00020\u0011H\u0007¢\u0006\u0004\bW\u0010X\u001a!\u0010]\u001a\u00020\u00062\b\u0010Z\u001a\u0004\u0018\u00010Y2\u0006\u0010\\\u001a\u00020[H\u0007¢\u0006\u0004\b]\u0010^¨\u0006`²\u0006\u000e\u0010_\u001a\u0002058\n@\nX\u008a\u008e\u0002"}, m122960d2 = {"", "headingText", "Landroidx/compose/ui/Modifier;", "modifier", "Lmd3/e;", "egdsTextStyle", "", "j0", "(Ljava/lang/String;Landroidx/compose/ui/Modifier;Lmd3/e;Landroidx/compose/runtime/a;II)V", TextNodeElement.JSON_PROPERTY_TEXT, "Lmd3/a;", "L0", "(Ljava/lang/String;Landroidx/compose/ui/Modifier;Lmd3/a;Landroidx/compose/runtime/a;II)V", "S0", "(Ljava/lang/String;Landroidx/compose/ui/Modifier;Landroidx/compose/runtime/a;I)V", "Lb82/z;", "inputProvider", "Lb82/b0;", "intentProcessor", "N0", "(Landroidx/compose/ui/Modifier;Lb82/z;Lb82/b0;Landroidx/compose/runtime/a;I)V", "Lb82/c;", "buttonProvider", "N", "(Landroidx/compose/ui/Modifier;Lb82/c;Lb82/b0;Landroidx/compose/runtime/a;I)V", "Q", "Lb82/f;", "T", "(Landroidx/compose/ui/Modifier;Lb82/f;Lb82/b0;Landroidx/compose/runtime/a;I)V", "Lb82/e0;", "s0", "(Landroidx/compose/ui/Modifier;Lb82/e0;Lb82/b0;Landroidx/compose/runtime/a;I)V", "Lb82/x;", "W", "(Landroidx/compose/ui/Modifier;Lb82/x;Lb82/b0;Landroidx/compose/runtime/a;I)V", "Lb82/n;", "egdsSheetProvider", "Lcd3/d;", "style", "Y", "(Lb82/n;Lb82/b0;Lcd3/d;Landroidx/compose/runtime/a;I)V", "Lnd3/t;", "toolbarIcon", "Lb82/v0;", "toolBarProvider", "Lb82/y0;", "actionIntent", "U0", "(Landroidx/compose/ui/Modifier;Lnd3/t;Lb82/v0;Lb82/b0;Lb82/y0;Landroidx/compose/runtime/a;I)V", "Lb82/j0;", "partialErrorProvider", "v0", "(Lb82/j0;Landroidx/compose/runtime/a;I)V", "", "isApolloNetworkException", ConditionArgument.JSON_PROPERTY_IDENTIFIER, "b0", "(ZLb82/b0;Ljava/lang/String;Landroidx/compose/runtime/a;II)V", "Lke/h3;", "uiBanner", "tag", "x0", "(Lke/h3;Ljava/lang/String;Landroidx/compose/runtime/a;II)V", "A0", "(Landroidx/compose/runtime/a;I)V", "Lb82/c0;", "markTokenProvider", "l0", "(Lb82/c0;Landroidx/compose/ui/Modifier;Landroidx/compose/runtime/a;I)V", "Lb82/t0;", "spannableTextProvider", "defaultTextStyle", "I0", "(Lb82/t0;Landroidx/compose/ui/Modifier;Lb82/b0;Lmd3/a;Landroidx/compose/runtime/a;II)V", "Lb82/t;", "horizontalLinksListProvider", "n0", "(Lb82/t;Landroidx/compose/ui/Modifier;Lb82/b0;Landroidx/compose/runtime/a;I)V", "Ltc3/i;", "size", "link", "Lcom/eg/shareduicomponents/identity/common/v0;", "item", "p0", "(Ljava/lang/String;Ltc3/i;Landroidx/compose/ui/Modifier;Lb82/b0;Ljava/lang/String;Lcom/eg/shareduicomponents/identity/common/v0;Landroidx/compose/runtime/a;II)V", "Lb82/q0;", "socialButtonProvider", "G0", "(Lb82/q0;Landroidx/compose/ui/Modifier;Lb82/b0;Landroidx/compose/runtime/a;I)V", "Lfw/e6;", "identitySpannableTextField", "Lg82/d;", "smsOTPNavigationActionHandler", "D0", "(Lfw/e6;Lg82/d;Landroidx/compose/runtime/a;I)V", "networkUnavailable", "identity_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: com.eg.shareduicomponents.identity.common.p0 */
/* loaded from: classes19.dex */
public final class C9300p0 {
    /* renamed from: A0 */
    public static final void m36448A0(InterfaceC3048a interfaceC3048a, final int i14) {
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-241357219);
        if (i14 == 0 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-241357219, i14, -1, "com.eg.shareduicomponents.identity.common.ShowHardCodedErrorBanner (CommonUIComponents.kt:454)");
            }
            Modifier modifierM7352o = C1998d1.m7352o(Modifier.INSTANCE, 0.0f, 0.0f, 0.0f, C18518c.f60317a.m48128C5(interfaceC3048aMo12172C, C18518c.f60318b), 7, null);
            interfaceC3048aMo12172C.mo12271u(-1023038214);
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            if (objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new Function1() { // from class: com.eg.shareduicomponents.identity.common.h
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return C9300p0.m36450B0((InterfaceC77038w) obj);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            interfaceC3048aMo12172C.mo12262r();
            C18432h.m45947j(C77028m.m241497e(modifierM7352o, true, (Function1) objMo12199O), new AbstractC79142e.b(EnumC79139b.f325966e), null, C71330i.m223057b(C9257R.string.error_page_title, interfaceC3048aMo12172C, 0), null, null, null, interfaceC3048aMo12172C, AbstractC79142e.b.f325980c << 3, 116);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: com.eg.shareduicomponents.identity.common.i
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C9300p0.m36452C0(i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: B0 */
    public static final Unit m36450B0(InterfaceC77038w semantics) {
        Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
        C77035t.m241644j0(semantics, C77022g.INSTANCE.m241425b());
        return Unit.f159932a;
    }

    /* renamed from: C0 */
    public static final Unit m36452C0(int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m36448A0(interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: D0 */
    public static final void m36454D0(final IdentitySpannableTextField identitySpannableTextField, @NotNull final InterfaceC29132d smsOTPNavigationActionHandler, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        IdentitySpannableTextField.Text text;
        EGDSSpannableText eGDSSpannableText;
        IdentitySpannableTextField.Text text2;
        EGDSSpannableText eGDSSpannableText2;
        List<EGDSSpannableText.InlineContent> listM83897b;
        Intrinsics.checkNotNullParameter(smsOTPNavigationActionHandler, "smsOTPNavigationActionHandler");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(1345979747);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(identitySpannableTextField) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= (i14 & 64) == 0 ? interfaceC3048aMo12172C.mo12268t(smsOTPNavigationActionHandler) : interfaceC3048aMo12172C.mo12203Q(smsOTPNavigationActionHandler) ? 32 : 16;
        }
        if ((i15 & 19) == 18 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(1345979747, i15, -1, "com.eg.shareduicomponents.identity.common.ShowSpannableStatement (CommonUIComponents.kt:620)");
            }
            final InterfaceC74590v tracking = ((InterfaceC74591w) interfaceC3048aMo12172C.mo12231e(C66903q.m209722U())).getTracking();
            boolean z14 = true;
            String text3 = null;
            Modifier modifierM7350m = C1998d1.m7350m(Modifier.INSTANCE, 0.0f, C18518c.f60317a.m48152F5(interfaceC3048aMo12172C, C18518c.f60318b), 1, null);
            AbstractC52073a.b bVar = new AbstractC52073a.b(null, null, 0, null, 15, null);
            int i16 = i15;
            List listM123527n = C41063f.m123527n();
            List<EgdsSpannableText.InlineContent> listM36554g = (identitySpannableTextField == null || (text2 = identitySpannableTextField.getText()) == null || (eGDSSpannableText2 = text2.getEGDSSpannableText()) == null || (listM83897b = eGDSSpannableText2.m83897b()) == null) ? null : C9302q0.m36554g(listM83897b);
            if (listM36554g == null) {
                listM36554g = C41063f.m123527n();
            }
            if (identitySpannableTextField != null && (text = identitySpannableTextField.getText()) != null && (eGDSSpannableText = text.getEGDSSpannableText()) != null) {
                text3 = eGDSSpannableText.getText();
            }
            if (text3 == null) {
                text3 = "";
            }
            EgdsSpannableText egdsSpannableText = new EgdsSpannableText(listM123527n, listM36554g, text3);
            interfaceC3048aMo12172C.mo12271u(-585400354);
            boolean zMo12203Q = interfaceC3048aMo12172C.mo12203Q(identitySpannableTextField) | interfaceC3048aMo12172C.mo12203Q(tracking);
            if ((i16 & 112) != 32 && ((i16 & 64) == 0 || !interfaceC3048aMo12172C.mo12203Q(smsOTPNavigationActionHandler))) {
                z14 = false;
            }
            boolean z15 = zMo12203Q | z14;
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            if (z15 || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new Function1() { // from class: com.eg.shareduicomponents.identity.common.u
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return C9300p0.m36456E0(identitySpannableTextField, smsOTPNavigationActionHandler, tracking, (AbstractC9070a) obj);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            interfaceC3048aMo12172C.mo12262r();
            C9098x.m35887w(egdsSpannableText, modifierM7350m, null, bVar, null, null, (Function1) objMo12199O, interfaceC3048aMo12172C, AbstractC52073a.b.f208126f << 9, 52);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: com.eg.shareduicomponents.identity.common.v
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C9300p0.m36458F0(identitySpannableTextField, smsOTPNavigationActionHandler, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: E0 */
    public static final Unit m36456E0(IdentitySpannableTextField identitySpannableTextField, InterfaceC29132d interfaceC29132d, InterfaceC74590v interfaceC74590v, AbstractC9070a action) {
        LoginAnalyticsInteractionEvent loginAnalyticsInteractionEvent;
        List<IdentitySpannableTextField.LinkAnalytic> listM83803b;
        IdentitySpannableTextField.LinkAnalytic linkAnalytic;
        IdentityAnalyticsPair identityAnalyticsPair;
        List<IdentityAnalyticsPair.Analytic> listM84442a;
        UiLinkAction link;
        UiLinkAction.Resource resource;
        Uri uri;
        Intrinsics.checkNotNullParameter(action, "action");
        IdentityAnalyticsPair.Analytic analytic = null;
        AbstractC9070a.a aVar = action instanceof AbstractC9070a.a ? (AbstractC9070a.a) action : null;
        String value = (aVar == null || (link = aVar.getLink()) == null || (resource = link.getResource()) == null || (uri = resource.getUri()) == null) ? null : uri.getValue();
        if (value == null) {
            value = "";
        }
        if (identitySpannableTextField != null && (listM83803b = identitySpannableTextField.m83803b()) != null && (linkAnalytic = (IdentitySpannableTextField.LinkAnalytic) CollectionsKt.firstOrNull(listM83803b)) != null && (identityAnalyticsPair = linkAnalytic.getIdentityAnalyticsPair()) != null && (listM84442a = identityAnalyticsPair.m84442a()) != null) {
            analytic = (IdentityAnalyticsPair.Analytic) CollectionsKt.firstOrNull(listM84442a);
        }
        if (analytic != null && (loginAnalyticsInteractionEvent = analytic.getLoginAnalyticsInteractionEvent()) != null) {
            C9318y0.m36584d(loginAnalyticsInteractionEvent, interfaceC74590v);
        }
        interfaceC29132d.goToWebView(value);
        return Unit.f159932a;
    }

    /* renamed from: F0 */
    public static final Unit m36458F0(IdentitySpannableTextField identitySpannableTextField, InterfaceC29132d interfaceC29132d, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m36454D0(identitySpannableTextField, interfaceC29132d, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: G0 */
    public static final void m36460G0(@NotNull InterfaceC6213q0 socialButtonProvider, @NotNull Modifier modifier, @NotNull InterfaceC6183b0 intentProcessor, InterfaceC3048a interfaceC3048a, final int i14) throws Resources.NotFoundException {
        int i15;
        final InterfaceC6213q0 interfaceC6213q0;
        final Modifier modifier2;
        final InterfaceC6183b0 interfaceC6183b0;
        Intrinsics.checkNotNullParameter(socialButtonProvider, "socialButtonProvider");
        Intrinsics.checkNotNullParameter(modifier, "modifier");
        Intrinsics.checkNotNullParameter(intentProcessor, "intentProcessor");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(979689741);
        if ((i14 & 6) == 0) {
            i15 = ((i14 & 8) == 0 ? interfaceC3048aMo12172C.mo12268t(socialButtonProvider) : interfaceC3048aMo12172C.mo12203Q(socialButtonProvider) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12268t(modifier) ? 32 : 16;
        }
        if ((i14 & 384) == 0) {
            i15 |= (i14 & 512) == 0 ? interfaceC3048aMo12172C.mo12268t(intentProcessor) : interfaceC3048aMo12172C.mo12203Q(intentProcessor) ? 256 : 128;
        }
        if ((i15 & 147) == 146 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            interfaceC6213q0 = socialButtonProvider;
            modifier2 = modifier;
            interfaceC6183b0 = intentProcessor;
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(979689741, i15, -1, "com.eg.shareduicomponents.identity.common.SocialButtonComponent (CommonUIComponents.kt:611)");
            }
            interfaceC6213q0 = socialButtonProvider;
            modifier2 = modifier;
            interfaceC6183b0 = intentProcessor;
            C77348h.m242675c(interfaceC6213q0, modifier2, interfaceC6183b0, (Context) interfaceC3048aMo12172C.mo12231e(AndroidCompositionLocals_androidKt.m14820g()), interfaceC3048aMo12172C, i15 & 1022);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: com.eg.shareduicomponents.identity.common.t
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C9300p0.m36462H0(interfaceC6213q0, modifier2, interfaceC6183b0, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: H0 */
    public static final Unit m36462H0(InterfaceC6213q0 interfaceC6213q0, Modifier modifier, InterfaceC6183b0 interfaceC6183b0, int i14, InterfaceC3048a interfaceC3048a, int i15) throws Resources.NotFoundException {
        m36460G0(interfaceC6213q0, modifier, interfaceC6183b0, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* JADX WARN: Removed duplicated region for block: B:49:0x0095  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x00e8  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x012c  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x0140  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x0155  */
    /* JADX WARN: Removed duplicated region for block: B:95:0x017d  */
    /* renamed from: I0 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m36464I0(@org.jetbrains.annotations.NotNull final b82.InterfaceC6219t0 r21, @org.jetbrains.annotations.NotNull final androidx.compose.p019ui.Modifier r22, @org.jetbrains.annotations.NotNull final b82.InterfaceC6183b0 r23, md3.AbstractC52073a r24, androidx.compose.runtime.InterfaceC3048a r25, final int r26, final int r27) {
        /*
            Method dump skipped, instructions count: 407
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.p063eg.shareduicomponents.identity.common.C9300p0.m36464I0(b82.t0, androidx.compose.ui.Modifier, b82.b0, md3.a, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: J0 */
    public static final Unit m36466J0(InterfaceC6219t0 interfaceC6219t0, InterfaceC74591w interfaceC74591w, InterfaceC6183b0 interfaceC6183b0, Context context, AbstractC9070a action) {
        UiLinkAction link;
        UiLinkAction.Resource resource;
        Uri uri;
        UiLinkAction link2;
        UiLinkAction.Resource resource2;
        Uri uri2;
        Intrinsics.checkNotNullParameter(action, "action");
        boolean z14 = action instanceof AbstractC9070a.a;
        String value = null;
        AbstractC9070a.a aVar = z14 ? (AbstractC9070a.a) action : null;
        String value2 = (aVar == null || (link2 = aVar.getLink()) == null || (resource2 = link2.getResource()) == null || (uri2 = resource2.getUri()) == null) ? null : uri2.getValue();
        if (value2 == null) {
            value2 = "";
        }
        LoginAnalyticsInteractionEvent loginAnalyticsInteractionEventMo27435a = interfaceC6219t0.mo27435a(value2);
        if (loginAnalyticsInteractionEventMo27435a != null) {
            C9318y0.m36584d(loginAnalyticsInteractionEventMo27435a, interfaceC74591w.getTracking());
        }
        AbstractC9070a.a aVar2 = z14 ? (AbstractC9070a.a) action : null;
        if (aVar2 != null && (link = aVar2.getLink()) != null && (resource = link.getResource()) != null && (uri = resource.getUri()) != null) {
            value = uri.getValue();
        }
        interfaceC6183b0.mo27344r1(context, new AbstractC6229y0.OnSpannableLinkClicked(value != null ? value : ""));
        return Unit.f159932a;
    }

    /* renamed from: K0 */
    public static final Unit m36468K0(InterfaceC6219t0 interfaceC6219t0, Modifier modifier, InterfaceC6183b0 interfaceC6183b0, AbstractC52073a abstractC52073a, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m36464I0(interfaceC6219t0, modifier, interfaceC6183b0, abstractC52073a, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x004a  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x0060  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x0077  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x0090  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x0092  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x0095  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x009a  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x00b3  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x00da  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x00e4  */
    /* JADX WARN: Removed duplicated region for block: B:68:? A[RETURN, SYNTHETIC] */
    /* renamed from: L0 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m36470L0(@org.jetbrains.annotations.NotNull final java.lang.String r17, androidx.compose.p019ui.Modifier r18, md3.AbstractC52073a r19, androidx.compose.runtime.InterfaceC3048a r20, final int r21, final int r22) {
        /*
            Method dump skipped, instructions count: 242
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.p063eg.shareduicomponents.identity.common.C9300p0.m36470L0(java.lang.String, androidx.compose.ui.Modifier, md3.a, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: M0 */
    public static final Unit m36472M0(String str, Modifier modifier, AbstractC52073a abstractC52073a, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m36470L0(str, modifier, abstractC52073a, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* renamed from: N */
    public static final void m36473N(@NotNull final Modifier modifier, @NotNull final InterfaceC6184c buttonProvider, @NotNull final InterfaceC6183b0 intentProcessor, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        final InterfaceC6183b0 interfaceC6183b0;
        final InterfaceC6184c interfaceC6184c;
        Intrinsics.checkNotNullParameter(modifier, "modifier");
        Intrinsics.checkNotNullParameter(buttonProvider, "buttonProvider");
        Intrinsics.checkNotNullParameter(intentProcessor, "intentProcessor");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(1735245567);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12268t(modifier) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= (i14 & 64) == 0 ? interfaceC3048aMo12172C.mo12268t(buttonProvider) : interfaceC3048aMo12172C.mo12203Q(buttonProvider) ? 32 : 16;
        }
        if ((i14 & 384) == 0) {
            i15 |= (i14 & 512) == 0 ? interfaceC3048aMo12172C.mo12268t(intentProcessor) : interfaceC3048aMo12172C.mo12203Q(intentProcessor) ? 256 : 128;
        }
        if ((i15 & 147) == 146 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            interfaceC6183b0 = intentProcessor;
            interfaceC6184c = buttonProvider;
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(1735245567, i15, -1, "com.eg.shareduicomponents.identity.common.ButtonComponent (CommonUIComponents.kt:170)");
            }
            final InterfaceC74591w interfaceC74591w = (InterfaceC74591w) interfaceC3048aMo12172C.mo12231e(C66903q.m209722U());
            final Context context = (Context) interfaceC3048aMo12172C.mo12231e(AndroidCompositionLocals_androidKt.m14820g());
            final InterfaceC3514p2 interfaceC3514p2 = (InterfaceC3514p2) interfaceC3048aMo12172C.mo12231e(C3448c1.m14936q());
            boolean z14 = false;
            if (((ButtonState) C77246a.m242495c(buttonProvider.mo27350g(), null, null, null, interfaceC3048aMo12172C, 0, 7).getValue()).getShouldShowLoading()) {
                interfaceC3048aMo12172C.mo12271u(-1685362146);
                C20488n0.m59765b(modifier, interfaceC3048aMo12172C, i15 & 14, 0);
                interfaceC3048aMo12172C.mo12262r();
                interfaceC6183b0 = intentProcessor;
                interfaceC6184c = buttonProvider;
            } else {
                interfaceC3048aMo12172C.mo12271u(-1685297418);
                EGDSButtonAttributes eGDSButtonAttributesAttributes = buttonProvider.attributes();
                interfaceC3048aMo12172C.mo12271u(915469881);
                boolean zMo12268t = ((i15 & 112) == 32 || ((i15 & 64) != 0 && interfaceC3048aMo12172C.mo12203Q(buttonProvider))) | interfaceC3048aMo12172C.mo12268t(interfaceC3514p2) | interfaceC3048aMo12172C.mo12203Q(interfaceC74591w);
                if ((i15 & 896) == 256 || ((i15 & 512) != 0 && interfaceC3048aMo12172C.mo12203Q(intentProcessor))) {
                    z14 = true;
                }
                boolean zMo12203Q = zMo12268t | z14 | interfaceC3048aMo12172C.mo12203Q(context);
                Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
                if (zMo12203Q || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                    Function0 function0 = new Function0() { // from class: com.eg.shareduicomponents.identity.common.j
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return C9300p0.m36475O(interfaceC3514p2, buttonProvider, interfaceC74591w, intentProcessor, context);
                        }
                    };
                    interfaceC6183b0 = intentProcessor;
                    interfaceC6184c = buttonProvider;
                    interfaceC3048aMo12172C.mo12187I(function0);
                    objMo12199O = function0;
                } else {
                    interfaceC6183b0 = intentProcessor;
                    interfaceC6184c = buttonProvider;
                }
                interfaceC3048aMo12172C.mo12262r();
                EGDSButtonKt.m45617f(eGDSButtonAttributesAttributes, (Function0) objMo12199O, modifier, null, interfaceC3048aMo12172C, (i15 << 6) & 896, 8);
                interfaceC3048aMo12172C.mo12262r();
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: com.eg.shareduicomponents.identity.common.k
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C9300p0.m36477P(modifier, interfaceC6184c, interfaceC6183b0, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: N0 */
    public static final void m36474N0(@NotNull final Modifier modifier, @NotNull final InterfaceC6230z inputProvider, @NotNull final InterfaceC6183b0 intentProcessor, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        InterfaceC3048a interfaceC3048a2;
        Intrinsics.checkNotNullParameter(modifier, "modifier");
        Intrinsics.checkNotNullParameter(inputProvider, "inputProvider");
        Intrinsics.checkNotNullParameter(intentProcessor, "intentProcessor");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-77965857);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12268t(modifier) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= (i14 & 64) == 0 ? interfaceC3048aMo12172C.mo12268t(inputProvider) : interfaceC3048aMo12172C.mo12203Q(inputProvider) ? 32 : 16;
        }
        if ((i14 & 384) == 0) {
            i15 |= (i14 & 512) == 0 ? interfaceC3048aMo12172C.mo12268t(intentProcessor) : interfaceC3048aMo12172C.mo12203Q(intentProcessor) ? 256 : 128;
        }
        int i16 = i15;
        if ((i16 & 147) == 146 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            interfaceC3048a2 = interfaceC3048aMo12172C;
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-77965857, i16, -1, "com.eg.shareduicomponents.identity.common.TextInputComponent (CommonUIComponents.kt:131)");
            }
            final InterfaceC74591w interfaceC74591w = (InterfaceC74591w) interfaceC3048aMo12172C.mo12231e(C66903q.m209722U());
            final InterfaceC3127m interfaceC3127m = (InterfaceC3127m) interfaceC3048aMo12172C.mo12231e(C3448c1.m14927h());
            final InputState inputState = (InputState) C77246a.m242495c(inputProvider.mo27333a(), null, null, null, interfaceC3048aMo12172C, 0, 7).getValue();
            String strMo27334b = inputProvider.mo27334b();
            EnumC68191p inputType = inputProvider.getInputType();
            String textValue = inputState.getTextValue();
            Boolean boolRequired = inputProvider.required();
            boolean zBooleanValue = boolRequired != null ? boolRequired.booleanValue() : false;
            String strMo27340h = inputProvider.mo27340h();
            Boolean textInputEnabledState = inputState.getTextInputEnabledState();
            boolean z14 = true;
            boolean zBooleanValue2 = textInputEnabledState != null ? textInputEnabledState.booleanValue() : true;
            String errorCodeState = inputState.getErrorCodeState();
            if (errorCodeState == null) {
                errorCodeState = "";
            }
            interfaceC3048aMo12172C.mo12271u(-1855805552);
            boolean zMo12203Q = interfaceC3048aMo12172C.mo12203Q(interfaceC3127m);
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            if (zMo12203Q || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new Function1() { // from class: com.eg.shareduicomponents.identity.common.l
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return C9300p0.m36478P0(interfaceC3127m, (InterfaceC2642u) obj);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            interfaceC3048aMo12172C.mo12262r();
            C2644v c2644v = new C2644v((Function1) objMo12199O, null, null, null, null, null, 62, null);
            interfaceC3048aMo12172C.mo12271u(-1855825937);
            boolean z15 = (i16 & 896) == 256 || ((i16 & 512) != 0 && interfaceC3048aMo12172C.mo12203Q(intentProcessor));
            if ((i16 & 112) != 32 && ((i16 & 64) == 0 || !interfaceC3048aMo12172C.mo12203Q(inputProvider))) {
                z14 = false;
            }
            boolean zMo12268t = z15 | z14 | interfaceC3048aMo12172C.mo12268t(inputState) | interfaceC3048aMo12172C.mo12203Q(interfaceC74591w);
            Object objMo12199O2 = interfaceC3048aMo12172C.mo12199O();
            if (zMo12268t || objMo12199O2 == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O2 = new Function1() { // from class: com.eg.shareduicomponents.identity.common.m
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return C9300p0.m36480Q0(intentProcessor, inputProvider, inputState, interfaceC74591w, (String) obj);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O2);
            }
            interfaceC3048aMo12172C.mo12262r();
            String str = errorCodeState;
            interfaceC3048a2 = interfaceC3048aMo12172C;
            C75356c.m236281d(strMo27334b, modifier, inputType, textValue, strMo27340h, str, null, null, null, zBooleanValue2, zBooleanValue, false, 0, c2644v, null, null, null, (Function1) objMo12199O2, interfaceC3048a2, (i16 << 3) & 112, 0, 121280);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048a2.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: com.eg.shareduicomponents.identity.common.o
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C9300p0.m36476O0(modifier, inputProvider, intentProcessor, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: O */
    public static final Unit m36475O(InterfaceC3514p2 interfaceC3514p2, InterfaceC6184c interfaceC6184c, InterfaceC74591w interfaceC74591w, InterfaceC6183b0 interfaceC6183b0, Context context) {
        if (interfaceC3514p2 != null) {
            interfaceC3514p2.mo14995b();
        }
        LoginAnalyticsInteractionEvent loginAnalyticsInteractionEventMo27345a = interfaceC6184c.mo27345a();
        if (loginAnalyticsInteractionEventMo27345a != null) {
            C9318y0.m36584d(loginAnalyticsInteractionEventMo27345a, interfaceC74591w.getTracking());
        }
        interfaceC6183b0.mo27344r1(context, new AbstractC6229y0.ActionIntent(interfaceC6184c.getIdentifier()));
        return Unit.f159932a;
    }

    /* renamed from: O0 */
    public static final Unit m36476O0(Modifier modifier, InterfaceC6230z interfaceC6230z, InterfaceC6183b0 interfaceC6183b0, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m36474N0(modifier, interfaceC6230z, interfaceC6183b0, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: P */
    public static final Unit m36477P(Modifier modifier, InterfaceC6184c interfaceC6184c, InterfaceC6183b0 interfaceC6183b0, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m36473N(modifier, interfaceC6184c, interfaceC6183b0, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: P0 */
    public static final Unit m36478P0(InterfaceC3127m interfaceC3127m, InterfaceC2642u KeyboardActions) {
        Intrinsics.checkNotNullParameter(KeyboardActions, "$this$KeyboardActions");
        InterfaceC3127m.m13023e(interfaceC3127m, false, 1, null);
        return Unit.f159932a;
    }

    /* renamed from: Q */
    public static final void m36479Q(@NotNull Modifier modifier, @NotNull final InterfaceC6184c buttonProvider, @NotNull final InterfaceC6183b0 intentProcessor, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        final Modifier modifier2;
        Intrinsics.checkNotNullParameter(modifier, "modifier");
        Intrinsics.checkNotNullParameter(buttonProvider, "buttonProvider");
        Intrinsics.checkNotNullParameter(intentProcessor, "intentProcessor");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-1896093915);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12268t(modifier) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= (i14 & 64) == 0 ? interfaceC3048aMo12172C.mo12268t(buttonProvider) : interfaceC3048aMo12172C.mo12203Q(buttonProvider) ? 32 : 16;
        }
        if ((i14 & 384) == 0) {
            i15 |= (i14 & 512) == 0 ? interfaceC3048aMo12172C.mo12268t(intentProcessor) : interfaceC3048aMo12172C.mo12203Q(intentProcessor) ? 256 : 128;
        }
        if ((i15 & 147) == 146 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            modifier2 = modifier;
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1896093915, i15, -1, "com.eg.shareduicomponents.identity.common.CancelButtonComponent (CommonUIComponents.kt:199)");
            }
            final InterfaceC74591w interfaceC74591w = (InterfaceC74591w) interfaceC3048aMo12172C.mo12231e(C66903q.m209722U());
            final Context context = (Context) interfaceC3048aMo12172C.mo12231e(AndroidCompositionLocals_androidKt.m14820g());
            EGDSButtonAttributes eGDSButtonAttributesAttributes = buttonProvider.attributes();
            interfaceC3048aMo12172C.mo12271u(-1192638056);
            boolean z14 = true;
            boolean zMo12203Q = ((i15 & 112) == 32 || ((i15 & 64) != 0 && interfaceC3048aMo12172C.mo12203Q(buttonProvider))) | interfaceC3048aMo12172C.mo12203Q(interfaceC74591w);
            if ((i15 & 896) != 256 && ((i15 & 512) == 0 || !interfaceC3048aMo12172C.mo12203Q(intentProcessor))) {
                z14 = false;
            }
            boolean zMo12203Q2 = zMo12203Q | z14 | interfaceC3048aMo12172C.mo12203Q(context);
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            if (zMo12203Q2 || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new Function0() { // from class: com.eg.shareduicomponents.identity.common.c0
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return C9300p0.m36481R(buttonProvider, interfaceC74591w, intentProcessor, context);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            interfaceC3048aMo12172C.mo12262r();
            modifier2 = modifier;
            EGDSButtonKt.m45617f(eGDSButtonAttributesAttributes, (Function0) objMo12199O, modifier2, null, interfaceC3048aMo12172C, (i15 << 6) & 896, 8);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: com.eg.shareduicomponents.identity.common.d0
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C9300p0.m36483S(modifier2, buttonProvider, intentProcessor, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: Q0 */
    public static final Unit m36480Q0(InterfaceC6183b0 interfaceC6183b0, final InterfaceC6230z interfaceC6230z, InputState inputState, final InterfaceC74591w interfaceC74591w, String it) {
        Intrinsics.checkNotNullParameter(it, "it");
        interfaceC6183b0.mo27343K2(new AbstractC6229y0.InputStateIntent(InputState.m27444b(inputState, interfaceC6230z.getIdentifier(), null, it, null, 10, null)));
        C9302q0.m36551d(interfaceC6230z, new Function1() { // from class: com.eg.shareduicomponents.identity.common.z
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return C9300p0.m36482R0(interfaceC74591w, interfaceC6230z, (InterfaceC6230z) obj);
            }
        });
        return Unit.f159932a;
    }

    /* renamed from: R */
    public static final Unit m36481R(InterfaceC6184c interfaceC6184c, InterfaceC74591w interfaceC74591w, InterfaceC6183b0 interfaceC6183b0, Context context) {
        LoginAnalyticsInteractionEvent loginAnalyticsInteractionEventMo27345a = interfaceC6184c.mo27345a();
        if (loginAnalyticsInteractionEventMo27345a != null) {
            C9318y0.m36584d(loginAnalyticsInteractionEventMo27345a, interfaceC74591w.getTracking());
        }
        interfaceC6183b0.mo27344r1(context, new AbstractC6229y0.ActionIntent(interfaceC6184c.getIdentifier()));
        return Unit.f159932a;
    }

    /* renamed from: R0 */
    public static final Unit m36482R0(InterfaceC74591w interfaceC74591w, InterfaceC6230z interfaceC6230z, InterfaceC6230z runOnce) {
        Intrinsics.checkNotNullParameter(runOnce, "$this$runOnce");
        LoginAnalyticsInteractionEvent loginAnalyticsInteractionEventMo27337e = interfaceC6230z.mo27337e();
        if (loginAnalyticsInteractionEventMo27337e != null) {
            C9318y0.m36584d(loginAnalyticsInteractionEventMo27337e, interfaceC74591w.getTracking());
        }
        return Unit.f159932a;
    }

    /* renamed from: S */
    public static final Unit m36483S(Modifier modifier, InterfaceC6184c interfaceC6184c, InterfaceC6183b0 interfaceC6183b0, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m36479Q(modifier, interfaceC6184c, interfaceC6183b0, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: S0 */
    public static final void m36484S0(@NotNull final String text, @NotNull final Modifier modifier, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        Intrinsics.checkNotNullParameter(text, "text");
        Intrinsics.checkNotNullParameter(modifier, "modifier");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(2057470341);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12268t(text) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12268t(modifier) ? 32 : 16;
        }
        if ((i15 & 19) == 18 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(2057470341, i15, -1, "com.eg.shareduicomponents.identity.common.TitleComponent (CommonUIComponents.kt:118)");
            }
            C18465v0.m46468a(text, new AbstractC52073a.c(null, null, 0, null, 15, null), modifier, 0, 0, null, interfaceC3048aMo12172C, (i15 & 14) | (AbstractC52073a.c.f208127f << 3) | ((i15 << 3) & 896), 56);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: com.eg.shareduicomponents.identity.common.r
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C9300p0.m36486T0(text, modifier, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: T */
    public static final void m36485T(@NotNull final Modifier modifier, @NotNull final InterfaceC6190f inputProvider, @NotNull final InterfaceC6183b0 intentProcessor, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        Intrinsics.checkNotNullParameter(modifier, "modifier");
        Intrinsics.checkNotNullParameter(inputProvider, "inputProvider");
        Intrinsics.checkNotNullParameter(intentProcessor, "intentProcessor");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(2075046239);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12268t(modifier) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= (i14 & 64) == 0 ? interfaceC3048aMo12172C.mo12268t(inputProvider) : interfaceC3048aMo12172C.mo12203Q(inputProvider) ? 32 : 16;
        }
        if ((i14 & 384) == 0) {
            i15 |= (i14 & 512) == 0 ? interfaceC3048aMo12172C.mo12268t(intentProcessor) : interfaceC3048aMo12172C.mo12203Q(intentProcessor) ? 256 : 128;
        }
        if ((i15 & 147) == 146 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(2075046239, i15, -1, "com.eg.shareduicomponents.identity.common.CheckBoxComponent (CommonUIComponents.kt:221)");
            }
            final CheckboxState checkboxState = (CheckboxState) C77246a.m242495c(inputProvider.mo27365e(), null, null, null, interfaceC3048aMo12172C, 0, 7).getValue();
            final InterfaceC74591w interfaceC74591w = (InterfaceC74591w) interfaceC3048aMo12172C.mo12231e(C66903q.m209722U());
            String strMo27363b = inputProvider.mo27363b();
            EnumC78664a toggleableState = checkboxState.getToggleableState();
            String strDescription = inputProvider.description();
            String strMo27366f = inputProvider.mo27366f();
            boolean zRequired = inputProvider.required();
            String error = checkboxState.getError();
            boolean enabled = checkboxState.getEnabled();
            interfaceC3048aMo12172C.mo12271u(1157797894);
            boolean z14 = true;
            boolean zMo12268t = ((i15 & 896) == 256 || ((i15 & 512) != 0 && interfaceC3048aMo12172C.mo12203Q(intentProcessor))) | interfaceC3048aMo12172C.mo12268t(checkboxState) | interfaceC3048aMo12172C.mo12203Q(interfaceC74591w);
            int i16 = i15;
            if ((i15 & 112) != 32 && ((i16 & 64) == 0 || !interfaceC3048aMo12172C.mo12203Q(inputProvider))) {
                z14 = false;
            }
            boolean z15 = zMo12268t | z14;
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            if (z15 || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new Function1() { // from class: com.eg.shareduicomponents.identity.common.w
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return C9300p0.m36487U(intentProcessor, checkboxState, interfaceC74591w, inputProvider, (EnumC78664a) obj);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            interfaceC3048aMo12172C.mo12262r();
            C18448p.m46206h(strMo27363b, toggleableState, (Function1) objMo12199O, modifier, enabled, zRequired, null, strDescription, error, strMo27366f, interfaceC3048aMo12172C, (i16 << 9) & 7168, 64);
            interfaceC3048aMo12172C = interfaceC3048aMo12172C;
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: com.eg.shareduicomponents.identity.common.x
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C9300p0.m36489V(modifier, inputProvider, intentProcessor, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: T0 */
    public static final Unit m36486T0(String str, Modifier modifier, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m36484S0(str, modifier, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: U */
    public static final Unit m36487U(InterfaceC6183b0 interfaceC6183b0, CheckboxState checkboxState, InterfaceC74591w interfaceC74591w, InterfaceC6190f interfaceC6190f, EnumC78664a toggleState) {
        Intrinsics.checkNotNullParameter(toggleState, "toggleState");
        interfaceC6183b0.mo27343K2(new AbstractC6229y0.CheckboxStateIntent(CheckboxState.m27371b(checkboxState, null, toggleState, null, false, 0, 29, null)));
        LoginAnalyticsInteractionEvent loginAnalyticsInteractionEventMo27362a = interfaceC6190f.mo27362a();
        if (loginAnalyticsInteractionEventMo27362a != null) {
            C9318y0.m36585e(loginAnalyticsInteractionEventMo27362a, interfaceC74591w.getTracking());
        }
        return Unit.f159932a;
    }

    /* renamed from: U0 */
    public static final void m36488U0(@NotNull final Modifier modifier, @NotNull final EnumC54971t toolbarIcon, @NotNull final InterfaceC6223v0 toolBarProvider, @NotNull final InterfaceC6183b0 intentProcessor, @NotNull final AbstractC6229y0 actionIntent, InterfaceC3048a interfaceC3048a, final int i14) throws Resources.NotFoundException {
        int i15;
        Intrinsics.checkNotNullParameter(modifier, "modifier");
        Intrinsics.checkNotNullParameter(toolbarIcon, "toolbarIcon");
        Intrinsics.checkNotNullParameter(toolBarProvider, "toolBarProvider");
        Intrinsics.checkNotNullParameter(intentProcessor, "intentProcessor");
        Intrinsics.checkNotNullParameter(actionIntent, "actionIntent");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(1329963744);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12268t(modifier) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12268t(toolbarIcon) ? 32 : 16;
        }
        if ((i14 & 384) == 0) {
            i15 |= (i14 & 512) == 0 ? interfaceC3048aMo12172C.mo12268t(toolBarProvider) : interfaceC3048aMo12172C.mo12203Q(toolBarProvider) ? 256 : 128;
        }
        if ((i14 & 3072) == 0) {
            i15 |= (i14 & 4096) == 0 ? interfaceC3048aMo12172C.mo12268t(intentProcessor) : interfaceC3048aMo12172C.mo12203Q(intentProcessor) ? 2048 : 1024;
        }
        if ((i14 & 24576) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12268t(actionIntent) ? 16384 : Segment.SIZE;
        }
        if ((i15 & 9363) == 9362 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(1329963744, i15, -1, "com.eg.shareduicomponents.identity.common.ToolbarComponent (CommonUIComponents.kt:370)");
            }
            final InterfaceC74591w interfaceC74591w = (InterfaceC74591w) interfaceC3048aMo12172C.mo12231e(C66903q.m209722U());
            EnumC54971t enumC54971tMo27438a = toolBarProvider.mo27438a();
            if (enumC54971tMo27438a == null) {
                enumC54971tMo27438a = toolbarIcon;
            }
            String strMo27440c = toolBarProvider.mo27440c();
            interfaceC3048aMo12172C.mo12271u(1736029311);
            if (strMo27440c == null) {
                strMo27440c = C71330i.m223057b(C9257R.string.dismiss, interfaceC3048aMo12172C, 0);
            }
            interfaceC3048aMo12172C.mo12262r();
            interfaceC3048aMo12172C.mo12271u(1736032955);
            boolean zMo12203Q = ((i15 & 896) == 256 || ((i15 & 512) != 0 && interfaceC3048aMo12172C.mo12203Q(toolBarProvider))) | interfaceC3048aMo12172C.mo12203Q(interfaceC74591w) | ((i15 & 7168) == 2048 || ((i15 & 4096) != 0 && interfaceC3048aMo12172C.mo12203Q(intentProcessor))) | ((57344 & i15) == 16384);
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            if (zMo12203Q || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new Function0() { // from class: com.eg.shareduicomponents.identity.common.e
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return C9300p0.m36490V0(toolBarProvider, interfaceC74591w, intentProcessor, actionIntent);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            interfaceC3048aMo12172C.mo12262r();
            C20498q1.m59790b(modifier, null, strMo27440c, enumC54971tMo27438a, (Function0) objMo12199O, interfaceC3048aMo12172C, i15 & 14, 2);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: com.eg.shareduicomponents.identity.common.f
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C9300p0.m36492W0(modifier, toolbarIcon, toolBarProvider, intentProcessor, actionIntent, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: V */
    public static final Unit m36489V(Modifier modifier, InterfaceC6190f interfaceC6190f, InterfaceC6183b0 interfaceC6183b0, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m36485T(modifier, interfaceC6190f, interfaceC6183b0, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: V0 */
    public static final Unit m36490V0(InterfaceC6223v0 interfaceC6223v0, InterfaceC74591w interfaceC74591w, InterfaceC6183b0 interfaceC6183b0, AbstractC6229y0 abstractC6229y0) {
        LoginAnalyticsInteractionEvent loginAnalyticsInteractionEventMo27439b = interfaceC6223v0.mo27439b();
        if (loginAnalyticsInteractionEventMo27439b != null) {
            C9318y0.m36584d(loginAnalyticsInteractionEventMo27439b, interfaceC74591w.getTracking());
        }
        interfaceC6183b0.mo27343K2(abstractC6229y0);
        return Unit.f159932a;
    }

    /* JADX WARN: Removed duplicated region for block: B:128:0x0357  */
    /* JADX WARN: Removed duplicated region for block: B:130:0x035a  */
    /* JADX WARN: Removed duplicated region for block: B:131:0x038b  */
    /* renamed from: W */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m36491W(@org.jetbrains.annotations.NotNull androidx.compose.p019ui.Modifier r28, @org.jetbrains.annotations.NotNull final b82.InterfaceC6226x r29, @org.jetbrains.annotations.NotNull b82.InterfaceC6183b0 r30, androidx.compose.runtime.InterfaceC3048a r31, final int r32) {
        /*
            Method dump skipped, instructions count: 988
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.p063eg.shareduicomponents.identity.common.C9300p0.m36491W(androidx.compose.ui.Modifier, b82.x, b82.b0, androidx.compose.runtime.a, int):void");
    }

    /* renamed from: W0 */
    public static final Unit m36492W0(Modifier modifier, EnumC54971t enumC54971t, InterfaceC6223v0 interfaceC6223v0, InterfaceC6183b0 interfaceC6183b0, AbstractC6229y0 abstractC6229y0, int i14, InterfaceC3048a interfaceC3048a, int i15) throws Resources.NotFoundException {
        m36488U0(modifier, enumC54971t, interfaceC6223v0, interfaceC6183b0, abstractC6229y0, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: X */
    public static final Unit m36493X(Modifier modifier, InterfaceC6226x interfaceC6226x, InterfaceC6183b0 interfaceC6183b0, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m36491W(modifier, interfaceC6226x, interfaceC6183b0, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: Y */
    public static final void m36494Y(@NotNull final InterfaceC6206n egdsSheetProvider, @NotNull final InterfaceC6183b0 intentProcessor, @NotNull AbstractC7990d style, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        final AbstractC7990d abstractC7990d;
        Intrinsics.checkNotNullParameter(egdsSheetProvider, "egdsSheetProvider");
        Intrinsics.checkNotNullParameter(intentProcessor, "intentProcessor");
        Intrinsics.checkNotNullParameter(style, "style");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(798354329);
        if ((i14 & 6) == 0) {
            i15 = ((i14 & 8) == 0 ? interfaceC3048aMo12172C.mo12268t(egdsSheetProvider) : interfaceC3048aMo12172C.mo12203Q(egdsSheetProvider) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= (i14 & 64) == 0 ? interfaceC3048aMo12172C.mo12268t(intentProcessor) : interfaceC3048aMo12172C.mo12203Q(intentProcessor) ? 32 : 16;
        }
        if ((i14 & 384) == 0) {
            i15 |= (i14 & 512) == 0 ? interfaceC3048aMo12172C.mo12268t(style) : interfaceC3048aMo12172C.mo12203Q(style) ? 256 : 128;
        }
        if ((i15 & 147) == 146 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            abstractC7990d = style;
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(798354329, i15, -1, "com.eg.shareduicomponents.identity.common.EGDSSheetComponent (CommonUIComponents.kt:351)");
            }
            Modifier.Companion companion = Modifier.INSTANCE;
            EnumC7989c enumC7989cMo27398c = egdsSheetProvider.mo27398c();
            interfaceC3048aMo12172C.mo12271u(-1455321547);
            boolean z14 = true;
            boolean z15 = (i15 & 112) == 32 || ((i15 & 64) != 0 && interfaceC3048aMo12172C.mo12203Q(intentProcessor));
            if ((i15 & 14) != 4 && ((i15 & 8) == 0 || !interfaceC3048aMo12172C.mo12203Q(egdsSheetProvider))) {
                z14 = false;
            }
            boolean z16 = z15 | z14;
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            if (z16 || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new Function0() { // from class: com.eg.shareduicomponents.identity.common.p
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return C9300p0.m36495Z(intentProcessor, egdsSheetProvider);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            interfaceC3048aMo12172C.mo12262r();
            abstractC7990d = style;
            C87005e.m273033a(abstractC7990d, companion, true, enumC7989cMo27398c, (Function0) objMo12199O, interfaceC3048aMo12172C, AbstractC7990d.f41022c | 432 | ((i15 >> 6) & 14), 0);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: com.eg.shareduicomponents.identity.common.q
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C9300p0.m36497a0(egdsSheetProvider, intentProcessor, abstractC7990d, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: Z */
    public static final Unit m36495Z(InterfaceC6183b0 interfaceC6183b0, InterfaceC6206n interfaceC6206n) {
        interfaceC6183b0.mo27343K2(new AbstractC6229y0.OnDismissIntent(interfaceC6206n.getCom.expediagroup.ui.platform.mojo.protocol.model.ConditionArgument.JSON_PROPERTY_IDENTIFIER java.lang.String()));
        return Unit.f159932a;
    }

    /* renamed from: a0 */
    public static final Unit m36497a0(InterfaceC6206n interfaceC6206n, InterfaceC6183b0 interfaceC6183b0, AbstractC7990d abstractC7990d, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m36494Y(interfaceC6206n, interfaceC6183b0, abstractC7990d, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: b0 */
    public static final void m36499b0(final boolean z14, @NotNull final InterfaceC6183b0 intentProcessor, final String str, InterfaceC3048a interfaceC3048a, final int i14, final int i15) {
        int i16;
        Intrinsics.checkNotNullParameter(intentProcessor, "intentProcessor");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(504210692);
        if ((i15 & 1) != 0) {
            i16 = i14 | 6;
        } else if ((i14 & 6) == 0) {
            i16 = (interfaceC3048aMo12172C.mo12274v(z14) ? 4 : 2) | i14;
        } else {
            i16 = i14;
        }
        if ((i15 & 2) != 0) {
            i16 |= 48;
        } else if ((i14 & 48) == 0) {
            i16 |= (i14 & 64) == 0 ? interfaceC3048aMo12172C.mo12268t(intentProcessor) : interfaceC3048aMo12172C.mo12203Q(intentProcessor) ? 32 : 16;
        }
        int i17 = i15 & 4;
        if (i17 != 0) {
            i16 |= 384;
        } else if ((i14 & 384) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12268t(str) ? 256 : 128;
        }
        if ((i16 & 147) == 146 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (i17 != 0) {
                str = "";
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(504210692, i16, -1, "com.eg.shareduicomponents.identity.common.ErrorScreenComponent (CommonUIComponents.kt:401)");
            }
            Context context = (Context) interfaceC3048aMo12172C.mo12231e(AndroidCompositionLocals_androidKt.m14820g());
            interfaceC3048aMo12172C.mo12271u(1014402417);
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            InterfaceC3048a.Companion companion = InterfaceC3048a.INSTANCE;
            if (objMo12199O == companion.m12453a()) {
                objMo12199O = new C68779c(context);
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            interfaceC3048aMo12172C.mo12262r();
            interfaceC3048aMo12172C.mo12271u(1014404725);
            if (!((C68779c) objMo12199O).m214976e() || z14) {
                interfaceC3048aMo12172C.mo12271u(1014407741);
                Object objMo12199O2 = interfaceC3048aMo12172C.mo12199O();
                if (objMo12199O2 == companion.m12453a()) {
                    objMo12199O2 = C53513x2.m167685f(Boolean.TRUE, null, 2, null);
                    interfaceC3048aMo12172C.mo12187I(objMo12199O2);
                }
                final InterfaceC53449i1 interfaceC53449i1 = (InterfaceC53449i1) objMo12199O2;
                interfaceC3048aMo12172C.mo12262r();
                if (m36501c0(interfaceC53449i1)) {
                    interfaceC3048aMo12172C.mo12271u(1014414987);
                    boolean z15 = (i16 & 112) == 32 || ((i16 & 64) != 0 && interfaceC3048aMo12172C.mo12203Q(intentProcessor));
                    Object objMo12199O3 = interfaceC3048aMo12172C.mo12199O();
                    if (z15 || objMo12199O3 == companion.m12453a()) {
                        objMo12199O3 = new Function0() { // from class: com.eg.shareduicomponents.identity.common.c
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return C9300p0.m36505e0(intentProcessor, interfaceC53449i1);
                            }
                        };
                        interfaceC3048aMo12172C.mo12187I(objMo12199O3);
                    }
                    Function0 function0 = (Function0) objMo12199O3;
                    interfaceC3048aMo12172C.mo12262r();
                    interfaceC3048aMo12172C.mo12271u(1014411806);
                    Object objMo12199O4 = interfaceC3048aMo12172C.mo12199O();
                    if (objMo12199O4 == companion.m12453a()) {
                        objMo12199O4 = new Function0() { // from class: com.eg.shareduicomponents.identity.common.n
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return C9300p0.m36507f0(interfaceC53449i1);
                            }
                        };
                        interfaceC3048aMo12172C.mo12187I(objMo12199O4);
                    }
                    interfaceC3048aMo12172C.mo12262r();
                    C90425m.m168771b(function0, (Function0) objMo12199O4, interfaceC3048aMo12172C, 48);
                }
            }
            interfaceC3048aMo12172C.mo12262r();
            interfaceC3048aMo12172C.mo12271u(1014421964);
            int i18 = i16 & 112;
            boolean z16 = i18 == 32 || ((i16 & 64) != 0 && interfaceC3048aMo12172C.mo12203Q(intentProcessor));
            Object objMo12199O5 = interfaceC3048aMo12172C.mo12199O();
            if (z16 || objMo12199O5 == companion.m12453a()) {
                objMo12199O5 = new Function0() { // from class: com.eg.shareduicomponents.identity.common.y
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return C9300p0.m36509g0(intentProcessor);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O5);
            }
            Function0 function02 = (Function0) objMo12199O5;
            interfaceC3048aMo12172C.mo12262r();
            interfaceC3048aMo12172C.mo12271u(1014425560);
            boolean z17 = (i18 == 32 || ((i16 & 64) != 0 && interfaceC3048aMo12172C.mo12203Q(intentProcessor))) | ((i16 & 896) == 256);
            Object objMo12199O6 = interfaceC3048aMo12172C.mo12199O();
            if (z17 || objMo12199O6 == companion.m12453a()) {
                objMo12199O6 = new Function0() { // from class: com.eg.shareduicomponents.identity.common.i0
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return C9300p0.m36511h0(intentProcessor, str);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O6);
            }
            interfaceC3048aMo12172C.mo12262r();
            C90424k.m168765e(function02, (Function0) objMo12199O6, interfaceC3048aMo12172C, 0, 0);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        final String str2 = str;
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: com.eg.shareduicomponents.identity.common.j0
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C9300p0.m36513i0(z14, intentProcessor, str2, i14, i15, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: c0 */
    public static final boolean m36501c0(InterfaceC53449i1<Boolean> interfaceC53449i1) {
        return interfaceC53449i1.getValue().booleanValue();
    }

    /* renamed from: d0 */
    public static final void m36503d0(InterfaceC53449i1<Boolean> interfaceC53449i1, boolean z14) {
        interfaceC53449i1.setValue(Boolean.valueOf(z14));
    }

    /* renamed from: e0 */
    public static final Unit m36505e0(InterfaceC6183b0 interfaceC6183b0, InterfaceC53449i1 interfaceC53449i1) {
        m36503d0(interfaceC53449i1, false);
        interfaceC6183b0.mo27343K2(new AbstractC6229y0.OnRetryIntent(null, 1, null));
        return Unit.f159932a;
    }

    /* renamed from: f0 */
    public static final Unit m36507f0(InterfaceC53449i1 interfaceC53449i1) {
        m36503d0(interfaceC53449i1, false);
        return Unit.f159932a;
    }

    /* renamed from: g0 */
    public static final Unit m36509g0(InterfaceC6183b0 interfaceC6183b0) {
        interfaceC6183b0.mo27343K2(new AbstractC6229y0.OnRetryIntent(null, 1, null));
        return Unit.f159932a;
    }

    /* renamed from: h0 */
    public static final Unit m36511h0(InterfaceC6183b0 interfaceC6183b0, String str) {
        interfaceC6183b0.mo27343K2(new AbstractC6229y0.OnDismissIntent(str));
        return Unit.f159932a;
    }

    /* renamed from: i0 */
    public static final Unit m36513i0(boolean z14, InterfaceC6183b0 interfaceC6183b0, String str, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m36499b0(z14, interfaceC6183b0, str, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* JADX WARN: Removed duplicated region for block: B:33:0x005a  */
    /* renamed from: j0 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m36515j0(@org.jetbrains.annotations.NotNull final java.lang.String r14, androidx.compose.p019ui.Modifier r15, md3.AbstractC52077e r16, androidx.compose.runtime.InterfaceC3048a r17, final int r18, final int r19) {
        /*
            Method dump skipped, instructions count: 255
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.p063eg.shareduicomponents.identity.common.C9300p0.m36515j0(java.lang.String, androidx.compose.ui.Modifier, md3.e, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: k0 */
    public static final Unit m36517k0(String str, Modifier modifier, AbstractC52077e abstractC52077e, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m36515j0(str, modifier, abstractC52077e, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* renamed from: l0 */
    public static final void m36519l0(@NotNull final InterfaceC6185c0 markTokenProvider, @NotNull final Modifier modifier, InterfaceC3048a interfaceC3048a, final int i14) {
        Intrinsics.checkNotNullParameter(markTokenProvider, "markTokenProvider");
        Intrinsics.checkNotNullParameter(modifier, "modifier");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-554711712);
        int i15 = (i14 & 6) == 0 ? ((i14 & 8) == 0 ? interfaceC3048aMo12172C.mo12268t(markTokenProvider) : interfaceC3048aMo12172C.mo12203Q(markTokenProvider) ? 4 : 2) | i14 : i14;
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12268t(modifier) ? 32 : 16;
        }
        if ((i15 & 19) == 18 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-554711712, i15, -1, "com.eg.shareduicomponents.identity.common.HorizontalImageListComponent (CommonUIComponents.kt:472)");
            }
            Modifier.Companion companion = Modifier.INSTANCE;
            InterfaceC3321k0 interfaceC3321k0M7537b = C2032n1.m7537b(C2008g.f10113a.m7426g(), InterfaceC3070c.INSTANCE.m12809l(), interfaceC3048aMo12172C, 0);
            int iM167445a = C53447i.m167445a(interfaceC3048aMo12172C, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048aMo12172C.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048aMo12172C, companion);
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
            interfaceC3048aMo12172C.mo12271u(1359629570);
            int i16 = 0;
            for (Object obj : markTokenProvider.mo27354a()) {
                int i17 = i16 + 1;
                if (i16 < 0) {
                    C41063f.m123537x();
                }
                BrandLogoLockup.MarkToken markToken = (BrandLogoLockup.MarkToken) obj;
                Integer numM195972m = C62963h.m195972m(markToken.getIdentityMark().getToken(), CarConstants.KEY_MARK, interfaceC3048aMo12172C, 48, 0);
                interfaceC3048aMo12172C.mo12271u(1359632812);
                if (i16 > 0) {
                    C2049t1.m7612a(C2043r1.m7557A(modifier, C18518c.f60317a.m48120B5(interfaceC3048aMo12172C, C18518c.f60318b)), interfaceC3048aMo12172C, 0);
                }
                interfaceC3048aMo12172C.mo12262r();
                interfaceC3048aMo12172C.mo12271u(1359636163);
                if (numM195972m != null) {
                    C18518c c18518c = C18518c.f60317a;
                    int i18 = C18518c.f60318b;
                    C18430g0.m45932a(numM195972m.intValue(), C2043r1.m7559C(C2043r1.m7576k(modifier, 0.0f, c18518c.m48223O4(interfaceC3048aMo12172C, i18), 1, null), 0.0f, c18518c.m48127C4(interfaceC3048aMo12172C, i18), 1, null), markToken.getIdentityMark().getDescription(), interfaceC3048aMo12172C, 0, 0);
                }
                interfaceC3048aMo12172C.mo12262r();
                i16 = i17;
            }
            interfaceC3048aMo12172C.mo12262r();
            interfaceC3048aMo12172C.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: com.eg.shareduicomponents.identity.common.s
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj2, Object obj3) {
                    return C9300p0.m36521m0(markTokenProvider, modifier, i14, (InterfaceC3048a) obj2, ((Integer) obj3).intValue());
                }
            });
        }
    }

    /* renamed from: m0 */
    public static final Unit m36521m0(InterfaceC6185c0 interfaceC6185c0, Modifier modifier, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m36519l0(interfaceC6185c0, modifier, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: n0 */
    public static final void m36523n0(@NotNull final InterfaceC6218t horizontalLinksListProvider, @NotNull final Modifier modifier, @NotNull InterfaceC6183b0 interfaceC6183b0, InterfaceC3048a interfaceC3048a, final int i14) {
        EgdsIdentityStandardLink egdsIdentityStandardLink;
        EgdsIdentityStandardLink.LinkAction linkAction;
        UiLinkAction uiLinkAction;
        UiLinkAction.Resource resource;
        Uri uri;
        EgdsIdentityStandardLink egdsIdentityStandardLink2;
        final InterfaceC6183b0 intentProcessor = interfaceC6183b0;
        Intrinsics.checkNotNullParameter(horizontalLinksListProvider, "horizontalLinksListProvider");
        Intrinsics.checkNotNullParameter(modifier, "modifier");
        Intrinsics.checkNotNullParameter(intentProcessor, "intentProcessor");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-1988746170);
        int i15 = (i14 & 6) == 0 ? ((i14 & 8) == 0 ? interfaceC3048aMo12172C.mo12268t(horizontalLinksListProvider) : interfaceC3048aMo12172C.mo12203Q(horizontalLinksListProvider) ? 4 : 2) | i14 : i14;
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12268t(modifier) ? 32 : 16;
        }
        if ((i14 & 384) == 0) {
            i15 |= (i14 & 512) == 0 ? interfaceC3048aMo12172C.mo12268t(intentProcessor) : interfaceC3048aMo12172C.mo12203Q(intentProcessor) ? 256 : 128;
        }
        int i16 = i15;
        if ((i16 & 147) == 146 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1988746170, i16, -1, "com.eg.shareduicomponents.identity.common.HorizontalLinkListComponent (CommonUIComponents.kt:529)");
            }
            C2008g.f fVarM7421b = C2008g.f10113a.m7421b();
            Modifier modifierM7573h = C2043r1.m7573h(modifier, 0.0f, 1, null);
            InterfaceC3321k0 interfaceC3321k0M7537b = C2032n1.m7537b(fVarM7421b, InterfaceC3070c.INSTANCE.m12809l(), interfaceC3048aMo12172C, 6);
            int iM167445a = C53447i.m167445a(interfaceC3048aMo12172C, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048aMo12172C.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048aMo12172C, modifierM7573h);
            InterfaceC3377c.Companion companion = InterfaceC3377c.INSTANCE;
            Function0<InterfaceC3377c> function0M14357a = companion.m14357a();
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
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7537b, companion.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, companion.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b = companion.m14358b();
            if (interfaceC3048aM167455a.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
                interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
                interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
            }
            C53451i3.m167457c(interfaceC3048aM167455a, modifierM12883f, companion.m14362f());
            C2038p1 c2038p1 = C2038p1.f10238a;
            interfaceC3048aMo12172C.mo12271u(-1222338544);
            for (AbstractC9312v0 abstractC9312v0 : horizontalLinksListProvider.mo27434a()) {
                if (abstractC9312v0 instanceof AbstractC9312v0.LinkItem) {
                    interfaceC3048aMo12172C.mo12271u(1944422615);
                    AbstractC9312v0.LinkItem linkItem = (AbstractC9312v0.LinkItem) abstractC9312v0;
                    IdentityStandardLink.Link link = linkItem.getLink();
                    String text = (link == null || (egdsIdentityStandardLink2 = link.getEgdsIdentityStandardLink()) == null) ? null : egdsIdentityStandardLink2.getText();
                    String str = text != null ? text : "";
                    EnumC72105i enumC72105i = EnumC72105i.f289075f;
                    Modifier modifierM15206a = C3519q2.m15206a(InterfaceC2035o1.m7538e(c2038p1, Modifier.INSTANCE, 1.0f, false, 2, null), "linkItem");
                    IdentityStandardLink.Link link2 = linkItem.getLink();
                    m36527p0(str, enumC72105i, modifierM15206a, intentProcessor, (link2 == null || (egdsIdentityStandardLink = link2.getEgdsIdentityStandardLink()) == null || (linkAction = egdsIdentityStandardLink.getLinkAction()) == null || (uiLinkAction = linkAction.getUiLinkAction()) == null || (resource = uiLinkAction.getResource()) == null || (uri = resource.getUri()) == null) ? null : uri.getValue(), abstractC9312v0, interfaceC3048aMo12172C, ((i16 << 3) & 7168) | 48, 0);
                    interfaceC3048aMo12172C.mo12262r();
                    intentProcessor = interfaceC6183b0;
                } else {
                    if (!(abstractC9312v0 instanceof AbstractC9312v0.SheetItem)) {
                        interfaceC3048aMo12172C.mo12271u(1032552999);
                        interfaceC3048aMo12172C.mo12262r();
                        throw new NoWhenBranchMatchedException();
                    }
                    interfaceC3048aMo12172C.mo12271u(1945046087);
                    AbstractC9312v0.SheetItem sheetItem = (AbstractC9312v0.SheetItem) abstractC9312v0;
                    String heading = sheetItem.getHeading();
                    if (heading == null) {
                        heading = "";
                    }
                    intentProcessor = interfaceC6183b0;
                    m36527p0(heading, EnumC72105i.f289075f, C3519q2.m15206a(InterfaceC2035o1.m7538e(c2038p1, Modifier.INSTANCE, 1.0f, false, 2, null), "sheetItem"), intentProcessor, null, sheetItem, interfaceC3048aMo12172C, ((i16 << 3) & 7168) | 48, 16);
                    interfaceC3048aMo12172C.mo12262r();
                }
            }
            interfaceC3048aMo12172C.mo12262r();
            interfaceC3048aMo12172C.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: com.eg.shareduicomponents.identity.common.g
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C9300p0.m36525o0(horizontalLinksListProvider, modifier, intentProcessor, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: o0 */
    public static final Unit m36525o0(InterfaceC6218t interfaceC6218t, Modifier modifier, InterfaceC6183b0 interfaceC6183b0, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m36523n0(interfaceC6218t, modifier, interfaceC6183b0, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* JADX WARN: Removed duplicated region for block: B:105:0x017a  */
    /* JADX WARN: Removed duplicated region for block: B:108:0x01a9  */
    /* JADX WARN: Removed duplicated region for block: B:112:0x01b4  */
    /* JADX WARN: Removed duplicated region for block: B:114:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:26:0x005d  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0060  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0074  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0077  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x0094  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x0099  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x00b3  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x00b6  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x00ce  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x00dd  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x00df  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x00e2  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x00e5  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x00e9  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x00f1  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x013c  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x013e  */
    /* JADX WARN: Removed duplicated region for block: B:95:0x0157  */
    /* JADX WARN: Removed duplicated region for block: B:98:0x0166  */
    /* renamed from: p0 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m36527p0(@org.jetbrains.annotations.NotNull final java.lang.String r21, tc3.EnumC72105i r22, @org.jetbrains.annotations.NotNull final androidx.compose.p019ui.Modifier r23, @org.jetbrains.annotations.NotNull final b82.InterfaceC6183b0 r24, java.lang.String r25, @org.jetbrains.annotations.NotNull final com.p063eg.shareduicomponents.identity.common.AbstractC9312v0 r26, androidx.compose.runtime.InterfaceC3048a r27, final int r28, final int r29) {
        /*
            Method dump skipped, instructions count: 457
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.p063eg.shareduicomponents.identity.common.C9300p0.m36527p0(java.lang.String, tc3.i, androidx.compose.ui.Modifier, b82.b0, java.lang.String, com.eg.shareduicomponents.identity.common.v0, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: q0 */
    public static final Unit m36529q0(AbstractC9312v0 abstractC9312v0, InterfaceC74591w interfaceC74591w, InterfaceC6183b0 interfaceC6183b0, Context context, String str) {
        RegulationsFooterBlock.InteractionAnalytic interactionAnalytic;
        LoginAnalyticsInteractionEvent loginAnalyticsInteractionEvent;
        IdentityStandardLink.InteractionAnalytic interactionAnalytic2;
        LoginAnalyticsInteractionEvent loginAnalyticsInteractionEvent2;
        if (abstractC9312v0 instanceof AbstractC9312v0.LinkItem) {
            List<IdentityStandardLink.InteractionAnalytic> listM36569a = ((AbstractC9312v0.LinkItem) abstractC9312v0).m36569a();
            if (listM36569a != null && (interactionAnalytic2 = (IdentityStandardLink.InteractionAnalytic) CollectionsKt.m123365x0(listM36569a, 0)) != null && (loginAnalyticsInteractionEvent2 = interactionAnalytic2.getLoginAnalyticsInteractionEvent()) != null) {
                C9318y0.m36584d(loginAnalyticsInteractionEvent2, interfaceC74591w.getTracking());
            }
            if (str == null) {
                str = "";
            }
            interfaceC6183b0.mo27344r1(context, new AbstractC6229y0.EGDSLinkClicked(str));
        } else if (abstractC9312v0 instanceof AbstractC9312v0.SheetItem) {
            AbstractC9312v0.SheetItem sheetItem = (AbstractC9312v0.SheetItem) abstractC9312v0;
            List<RegulationsFooterBlock.InteractionAnalytic> listM36574d = sheetItem.m36574d();
            if (listM36574d != null && (interactionAnalytic = (RegulationsFooterBlock.InteractionAnalytic) CollectionsKt.m123365x0(listM36574d, 0)) != null && (loginAnalyticsInteractionEvent = interactionAnalytic.getLoginAnalyticsInteractionEvent()) != null) {
                C9318y0.m36584d(loginAnalyticsInteractionEvent, interfaceC74591w.getTracking());
            }
            interfaceC6183b0.mo27344r1(context, new AbstractC6229y0.EGDSSheetClicked(sheetItem));
        }
        return Unit.f159932a;
    }

    /* renamed from: r0 */
    public static final Unit m36531r0(String str, EnumC72105i enumC72105i, Modifier modifier, InterfaceC6183b0 interfaceC6183b0, String str2, AbstractC9312v0 abstractC9312v0, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m36527p0(str, enumC72105i, modifier, interfaceC6183b0, str2, abstractC9312v0, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* renamed from: s0 */
    public static final void m36533s0(@NotNull final Modifier modifier, @NotNull final InterfaceC6189e0 inputProvider, @NotNull final InterfaceC6183b0 intentProcessor, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        Intrinsics.checkNotNullParameter(modifier, "modifier");
        Intrinsics.checkNotNullParameter(inputProvider, "inputProvider");
        Intrinsics.checkNotNullParameter(intentProcessor, "intentProcessor");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-1502522369);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12268t(modifier) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= (i14 & 64) == 0 ? interfaceC3048aMo12172C.mo12268t(inputProvider) : interfaceC3048aMo12172C.mo12203Q(inputProvider) ? 32 : 16;
        }
        if ((i14 & 384) == 0) {
            i15 |= (i14 & 512) == 0 ? interfaceC3048aMo12172C.mo12268t(intentProcessor) : interfaceC3048aMo12172C.mo12203Q(intentProcessor) ? 256 : 128;
        }
        if ((i15 & 147) == 146 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1502522369, i15, -1, "com.eg.shareduicomponents.identity.common.NestedCheckBoxComponent (CommonUIComponents.kt:255)");
            }
            final CheckboxState checkboxState = (CheckboxState) C77246a.m242495c(inputProvider.mo27365e(), null, null, null, interfaceC3048aMo12172C, 0, 7).getValue();
            final InterfaceC74591w interfaceC74591w = (InterfaceC74591w) interfaceC3048aMo12172C.mo12231e(C66903q.m209722U());
            String strMo27363b = inputProvider.mo27363b();
            EnumC78664a toggleableState = checkboxState.getToggleableState();
            String strDescription = inputProvider.description();
            String strMo27366f = inputProvider.mo27366f();
            boolean zRequired = inputProvider.required();
            String error = !inputProvider.mo27360d() ? checkboxState.getError() : "";
            boolean enabled = checkboxState.getEnabled();
            interfaceC3048aMo12172C.mo12271u(1442690128);
            boolean z14 = true;
            boolean zMo12268t = ((i15 & 896) == 256 || ((i15 & 512) != 0 && interfaceC3048aMo12172C.mo12203Q(intentProcessor))) | interfaceC3048aMo12172C.mo12268t(checkboxState);
            int i16 = i15;
            if ((i15 & 112) != 32 && ((i16 & 64) == 0 || !interfaceC3048aMo12172C.mo12203Q(inputProvider))) {
                z14 = false;
            }
            boolean zMo12203Q = zMo12268t | z14 | interfaceC3048aMo12172C.mo12203Q(interfaceC74591w);
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            if (zMo12203Q || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new Function1() { // from class: com.eg.shareduicomponents.identity.common.f0
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return C9300p0.m36535t0(intentProcessor, checkboxState, inputProvider, interfaceC74591w, (EnumC78664a) obj);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            interfaceC3048aMo12172C.mo12262r();
            C18448p.m46206h(strMo27363b, toggleableState, (Function1) objMo12199O, modifier, enabled, zRequired, null, strDescription, error, strMo27366f, interfaceC3048aMo12172C, (i16 << 9) & 7168, 64);
            interfaceC3048aMo12172C = interfaceC3048aMo12172C;
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: com.eg.shareduicomponents.identity.common.g0
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C9300p0.m36537u0(modifier, inputProvider, intentProcessor, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: t0 */
    public static final Unit m36535t0(InterfaceC6183b0 interfaceC6183b0, CheckboxState checkboxState, InterfaceC6189e0 interfaceC6189e0, InterfaceC74591w interfaceC74591w, EnumC78664a toggleState) {
        Intrinsics.checkNotNullParameter(toggleState, "toggleState");
        interfaceC6183b0.mo27343K2(new AbstractC6229y0.CheckboxStateIntent(CheckboxState.m27371b(checkboxState, null, toggleState, null, false, interfaceC6189e0.getCom.expediagroup.ui.platform.mojo.protocol.model.LocalStatePropertyMutation.JSON_PROPERTY_INDEX java.lang.String(), 13, null)));
        LoginAnalyticsInteractionEvent loginAnalyticsInteractionEventMo27362a = interfaceC6189e0.mo27362a();
        if (loginAnalyticsInteractionEventMo27362a != null) {
            C9318y0.m36585e(loginAnalyticsInteractionEventMo27362a, interfaceC74591w.getTracking());
        }
        return Unit.f159932a;
    }

    /* renamed from: u0 */
    public static final Unit m36537u0(Modifier modifier, InterfaceC6189e0 interfaceC6189e0, InterfaceC6183b0 interfaceC6183b0, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m36533s0(modifier, interfaceC6189e0, interfaceC6183b0, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: v0 */
    public static final void m36539v0(@NotNull final InterfaceC6199j0 partialErrorProvider, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        Intrinsics.checkNotNullParameter(partialErrorProvider, "partialErrorProvider");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(670485312);
        if ((i14 & 6) == 0) {
            i15 = ((i14 & 8) == 0 ? interfaceC3048aMo12172C.mo12268t(partialErrorProvider) : interfaceC3048aMo12172C.mo12203Q(partialErrorProvider) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i15 & 3) == 2 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(670485312, i15, -1, "com.eg.shareduicomponents.identity.common.PartialErrorComponent (CommonUIComponents.kt:386)");
            }
            PartialError partialError = (PartialError) C53493s2.m167615b(partialErrorProvider.mo27383a(), null, interfaceC3048aMo12172C, 0, 1).getValue();
            UiBanner uiBanner = partialError.getUiBanner();
            interfaceC3048aMo12172C.mo12271u(1842520373);
            if (uiBanner != null) {
                m36543x0(uiBanner, null, interfaceC3048aMo12172C, 0, 2);
                Unit unit = Unit.f159932a;
            }
            interfaceC3048aMo12172C.mo12262r();
            if (partialError.getShowDefaultError()) {
                m36448A0(interfaceC3048aMo12172C, 0);
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: com.eg.shareduicomponents.identity.common.m0
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C9300p0.m36541w0(partialErrorProvider, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: w0 */
    public static final Unit m36541w0(InterfaceC6199j0 interfaceC6199j0, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m36539v0(interfaceC6199j0, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: x0 */
    public static final void m36543x0(@NotNull final UiBanner uiBanner, final String str, InterfaceC3048a interfaceC3048a, final int i14, final int i15) {
        int i16;
        Icon icon;
        Intrinsics.checkNotNullParameter(uiBanner, "uiBanner");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-266351098);
        if ((i15 & 1) != 0) {
            i16 = i14 | 6;
        } else if ((i14 & 6) == 0) {
            i16 = (interfaceC3048aMo12172C.mo12203Q(uiBanner) ? 4 : 2) | i14;
        } else {
            i16 = i14;
        }
        int i17 = i15 & 2;
        if (i17 != 0) {
            i16 |= 48;
        } else if ((i14 & 48) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12268t(str) ? 32 : 16;
        }
        if ((i16 & 19) == 18 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (i17 != 0) {
                str = "";
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(-266351098, i16, -1, "com.eg.shareduicomponents.identity.common.ShowErrorBanner (CommonUIComponents.kt:430)");
            }
            Modifier modifierM7352o = C1998d1.m7352o(C3519q2.m15206a(Modifier.INSTANCE, str), 0.0f, 0.0f, 0.0f, C18518c.f60317a.m48128C5(interfaceC3048aMo12172C, C18518c.f60318b), 7, null);
            interfaceC3048aMo12172C.mo12271u(-1412637018);
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            if (objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new Function1() { // from class: com.eg.shareduicomponents.identity.common.k0
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return C9300p0.m36545y0((InterfaceC77038w) obj);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            interfaceC3048aMo12172C.mo12262r();
            Modifier modifierM241497e = C77028m.m241497e(modifierM7352o, true, (Function1) objMo12199O);
            AbstractC79142e bVar = Intrinsics.m123810e(uiBanner.getFullWidth(), Boolean.TRUE) ? AbstractC79142e.a.f325978b : new AbstractC79142e.b(EnumC79139b.f325966e);
            String heading = uiBanner.getHeading();
            String message = uiBanner.getMessage();
            UiBanner.Icon icon2 = uiBanner.getIcon();
            String token = (icon2 == null || (icon = icon2.getIcon()) == null) ? null : icon.getToken();
            interfaceC3048aMo12172C.mo12271u(-1412624195);
            Integer numM195972m = token != null ? C62963h.m195972m(token, "icon__", interfaceC3048aMo12172C, 48, 0) : null;
            interfaceC3048aMo12172C.mo12262r();
            C18432h.m45947j(modifierM241497e, bVar, heading, message, numM195972m, null, null, interfaceC3048aMo12172C, AbstractC79142e.f325977a << 3, 96);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: com.eg.shareduicomponents.identity.common.l0
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C9300p0.m36547z0(uiBanner, str, i14, i15, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: y0 */
    public static final Unit m36545y0(InterfaceC77038w semantics) {
        Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
        C77035t.m241644j0(semantics, C77022g.INSTANCE.m241425b());
        return Unit.f159932a;
    }

    /* renamed from: z0 */
    public static final Unit m36547z0(UiBanner uiBanner, String str, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m36543x0(uiBanner, str, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }
}
