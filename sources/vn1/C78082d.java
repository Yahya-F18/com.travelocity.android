package vn1;

import android.content.res.Resources;
import androidx.compose.foundation.layout.C2043r1;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.platform.C3519q2;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.expedia.bookings.growth.providers.GrowthMobileProviderImpl;
import com.expedia.cars.utils.CarConstants;
import com.expediagroup.egds.components.core.composables.C18432h;
import com.expediagroup.egds.tokens.C18515R;
import com.p063eg.shareduicomponents.checkout.C9031R;
import com.p063eg.shareduicomponents.checkout.common.AbstractC9032a;
import com.p063eg.shareduicomponents.checkout.common.MessageModuleLinkClickEvent;
import com.p063eg.shareduicomponents.checkout.common.ModulePresentedEvent;
import java.util.List;
import jm1.C37256n;
import kotlin.C53512x1;
import kotlin.InterfaceC53450i2;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.C41062e;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import md0.sf2;
import md0.xx1;
import okhttp3.internal.http2.Http2;
import okio.Segment;
import org.jetbrains.annotations.NotNull;
import p607t1.C71330i;
import rz2.C66903q;
import tn1.C73781d;
import tn1.EnumC73780c;
import tn1.MessageError;
import tn1.MessageModuleAnalyticsPayload;
import tz2.InterfaceC74589u;
import tz2.InterfaceC74590v;
import tz2.InterfaceC74591w;
import un1.C76095c;
import vq1.C78226i;
import wb3.AbstractC79138a;
import wb3.EGDSBannerLink;
import wb3.EnumC79141d;

/* compiled from: ClientSideErrorMessageComponent.kt */
@Metadata(m122959d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a?\u0010\u000b\u001a\u00020\u00052\b\b\u0002\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\tH\u0007¢\u0006\u0004\b\u000b\u0010\f\u001a\u001f\u0010\u0011\u001a\u00020\u00052\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0010\u001a\u00020\u000fH\u0002¢\u0006\u0004\b\u0011\u0010\u0012\u001a'\u0010\u0015\u001a\u00020\u00142\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u0013\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\u0015\u0010\u0016\u001a\u001f\u0010\u0018\u001a\u00020\u00172\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\tH\u0002¢\u0006\u0004\b\u0018\u0010\u0019¨\u0006\u001a"}, m122960d2 = {"Landroidx/compose/ui/Modifier;", "modifier", "", "errorCount", "Lkotlin/Function0;", "", "onErrorLinkClick", "", "checkoutSessionId", "Lmd0/xx1;", CarConstants.KEY_LINE_OF_BUSINESS, "d", "(Landroidx/compose/ui/Modifier;ILkotlin/jvm/functions/Function0;Ljava/lang/String;Lmd0/xx1;Landroidx/compose/runtime/a;II)V", "Ltz2/u;", "telemetryProvider", "Lcom/eg/shareduicomponents/checkout/common/a;", "checkoutLogEvent", "j", "(Ltz2/u;Lcom/eg/shareduicomponents/checkout/common/a;)V", "linkText", "Lcom/eg/shareduicomponents/checkout/common/MessageModuleLinkClickEvent;", "h", "(Ljava/lang/String;Lmd0/xx1;Ljava/lang/String;)Lcom/eg/shareduicomponents/checkout/common/MessageModuleLinkClickEvent;", "Lcom/eg/shareduicomponents/checkout/common/ModulePresentedEvent;", "i", "(Ljava/lang/String;Lmd0/xx1;)Lcom/eg/shareduicomponents/checkout/common/ModulePresentedEvent;", "checkout_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: vn1.d */
/* loaded from: classes18.dex */
public final class C78082d {
    /* renamed from: d */
    public static final void m245334d(Modifier modifier, final int i14, @NotNull final Function0<Unit> onErrorLinkClick, @NotNull final String checkoutSessionId, @NotNull final xx1 lineOfBusiness, InterfaceC3048a interfaceC3048a, final int i15, final int i16) throws Resources.NotFoundException {
        Modifier modifier2;
        int i17;
        Object obj;
        boolean z14;
        final InterfaceC74590v interfaceC74590v;
        String str;
        Object obj2;
        final String str2;
        final Modifier modifier3;
        Intrinsics.checkNotNullParameter(onErrorLinkClick, "onErrorLinkClick");
        Intrinsics.checkNotNullParameter(checkoutSessionId, "checkoutSessionId");
        Intrinsics.checkNotNullParameter(lineOfBusiness, "lineOfBusiness");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-730337515);
        int i18 = i16 & 1;
        if (i18 != 0) {
            i17 = i15 | 6;
            modifier2 = modifier;
        } else if ((i15 & 6) == 0) {
            modifier2 = modifier;
            i17 = (interfaceC3048aMo12172C.mo12268t(modifier2) ? 4 : 2) | i15;
        } else {
            modifier2 = modifier;
            i17 = i15;
        }
        if ((i16 & 2) != 0) {
            i17 |= 48;
        } else if ((i15 & 48) == 0) {
            i17 |= interfaceC3048aMo12172C.mo12283y(i14) ? 32 : 16;
        }
        if ((i16 & 4) != 0) {
            i17 |= 384;
        } else if ((i15 & 384) == 0) {
            i17 |= interfaceC3048aMo12172C.mo12203Q(onErrorLinkClick) ? 256 : 128;
        }
        if ((i16 & 8) != 0) {
            i17 |= 3072;
        } else if ((i15 & 3072) == 0) {
            i17 |= interfaceC3048aMo12172C.mo12268t(checkoutSessionId) ? 2048 : 1024;
        }
        if ((i16 & 16) != 0) {
            i17 |= 24576;
        } else if ((i15 & 24576) == 0) {
            i17 |= interfaceC3048aMo12172C.mo12268t(lineOfBusiness) ? Http2.INITIAL_MAX_FRAME_SIZE : Segment.SIZE;
        }
        int i19 = i17;
        if ((i19 & 9363) == 9362 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            modifier3 = modifier2;
        } else {
            Modifier modifier4 = i18 != 0 ? Modifier.INSTANCE : modifier2;
            if (C3049b.m12463J()) {
                C3049b.m12472S(-730337515, i19, -1, "com.eg.shareduicomponents.checkout.messageModule.components.ClientSideErrorMessageComponent (ClientSideErrorMessageComponent.kt:41)");
            }
            String strM223057b = C71330i.m223057b(C9031R.string.client_side_error_link_text, interfaceC3048aMo12172C, 0);
            final InterfaceC74589u interfaceC74589u = (InterfaceC74589u) interfaceC3048aMo12172C.mo12231e(C66903q.m209721T());
            InterfaceC74590v tracking = ((InterfaceC74591w) interfaceC3048aMo12172C.mo12231e(C66903q.m209722U())).getTracking();
            final String strM223056a = C71330i.m223056a(C9031R.plurals.client_side_error_heading, i14, new Object[]{Integer.valueOf(i14)}, interfaceC3048aMo12172C, i19 & 112);
            Modifier modifierM15206a = C3519q2.m15206a(C2043r1.m7561E(C2043r1.m7573h(modifier4, 0.0f, 1, null), null, false, 3, null), "ClientSideErrorMessageComponent");
            String strM238221b = C76095c.m238221b(null, true, null, null, 13, null);
            interfaceC3048aMo12172C.mo12271u(-1454841391);
            int i24 = 57344 & i19;
            int i25 = i19 & 7168;
            boolean zMo12268t = (i25 == 2048) | interfaceC3048aMo12172C.mo12268t(strM223056a) | (i24 == 16384) | interfaceC3048aMo12172C.mo12203Q(tracking) | interfaceC3048aMo12172C.mo12203Q(interfaceC74589u);
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            if (zMo12268t || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                z14 = false;
                interfaceC74590v = tracking;
                obj = new Function0() { // from class: vn1.a
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return C78082d.m245335e(strM223056a, lineOfBusiness, checkoutSessionId, interfaceC74590v, interfaceC74589u);
                    }
                };
                str = strM223056a;
                interfaceC3048aMo12172C.mo12187I(obj);
            } else {
                str = strM223056a;
                interfaceC74590v = tracking;
                obj = objMo12199O;
                z14 = false;
            }
            interfaceC3048aMo12172C.mo12262r();
            Modifier modifierM245677h = C78226i.m245677h(modifierM15206a, strM238221b, false, true, (Function0) obj, 2, null);
            int i26 = C18515R.drawable.icon__error;
            EnumC79141d enumC79141d = EnumC79141d.f325973f;
            interfaceC3048aMo12172C.mo12271u(-1454805999);
            boolean zMo12268t2 = interfaceC3048aMo12172C.mo12268t(strM223057b) | ((i19 & 896) == 256 ? true : z14) | (i25 == 2048 ? true : z14) | interfaceC3048aMo12172C.mo12203Q(interfaceC74590v) | (i24 == 16384 ? true : z14) | interfaceC3048aMo12172C.mo12203Q(interfaceC74589u);
            Object objMo12199O2 = interfaceC3048aMo12172C.mo12199O();
            if (zMo12268t2 || objMo12199O2 == InterfaceC3048a.INSTANCE.m12453a()) {
                str2 = strM223057b;
                final InterfaceC74590v interfaceC74590v2 = interfaceC74590v;
                obj2 = new Function0() { // from class: vn1.b
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return C78082d.m245336f(onErrorLinkClick, str2, checkoutSessionId, interfaceC74590v2, lineOfBusiness, interfaceC74589u);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(obj2);
            } else {
                obj2 = objMo12199O2;
                str2 = strM223057b;
            }
            interfaceC3048aMo12172C.mo12262r();
            C18432h.m45947j(modifierM245677h, null, str, null, Integer.valueOf(i26), new AbstractC79138a.Link(new EGDSBannerLink(str2, (Function0) obj2)), enumC79141d, interfaceC3048aMo12172C, 1572864, 10);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
            modifier3 = modifier4;
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: vn1.c
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj3, Object obj4) {
                    return C78082d.m245337g(modifier3, i14, onErrorLinkClick, checkoutSessionId, lineOfBusiness, i15, i16, (InterfaceC3048a) obj3, ((Integer) obj4).intValue());
                }
            });
        }
    }

    /* renamed from: e */
    public static final Unit m245335e(String str, xx1 xx1Var, String str2, InterfaceC74590v interfaceC74590v, InterfaceC74589u interfaceC74589u) {
        List listM123518e = C41062e.m123518e(new MessageError(str, null, null, 6, null));
        InterfaceC74590v.a.m234671e(interfaceC74590v, C73781d.m232621b(EnumC73780c.f298113g, str2, null, null, new MessageModuleAnalyticsPayload(listM123518e, null, 2, null), xx1Var, 12, null), xx1Var.name(), null, 4, null);
        m245340j(interfaceC74589u, m245339i(str2, xx1Var));
        return Unit.f159932a;
    }

    /* renamed from: f */
    public static final Unit m245336f(Function0 function0, String str, String str2, InterfaceC74590v interfaceC74590v, xx1 xx1Var, InterfaceC74589u interfaceC74589u) {
        function0.invoke();
        C73781d.m232623d(str, str2, interfaceC74590v, sf2.f200757q, xx1Var);
        m245340j(interfaceC74589u, m245338h(str2, xx1Var, str));
        return Unit.f159932a;
    }

    /* renamed from: g */
    public static final Unit m245337g(Modifier modifier, int i14, Function0 function0, String str, xx1 xx1Var, int i15, int i16, InterfaceC3048a interfaceC3048a, int i17) throws Resources.NotFoundException {
        m245334d(modifier, i14, function0, str, xx1Var, interfaceC3048a, C53512x1.m167679a(i15 | 1), i16);
        return Unit.f159932a;
    }

    /* renamed from: h */
    public static final MessageModuleLinkClickEvent m245338h(String str, xx1 xx1Var, String str2) {
        return new MessageModuleLinkClickEvent(GrowthMobileProviderImpl.MESSAGE, C76095c.m238221b(null, true, null, null, 13, null), null, str, xx1Var, str2, 4, null);
    }

    /* renamed from: i */
    public static final ModulePresentedEvent m245339i(String str, xx1 xx1Var) {
        return new ModulePresentedEvent(GrowthMobileProviderImpl.MESSAGE, C76095c.m238221b(null, true, null, null, 13, null), null, str, null, xx1Var, 20, null);
    }

    /* renamed from: j */
    public static final void m245340j(InterfaceC74589u interfaceC74589u, AbstractC9032a abstractC9032a) {
        C37256n.f143137a.m111428d(interfaceC74589u, abstractC9032a);
    }
}
