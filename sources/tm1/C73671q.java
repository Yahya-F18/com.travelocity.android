package tm1;

import androidx.compose.foundation.C2258n;
import androidx.compose.foundation.layout.C2008g;
import androidx.compose.foundation.layout.C2036p;
import androidx.compose.foundation.layout.C2043r1;
import androidx.compose.foundation.layout.C2044s;
import androidx.compose.foundation.layout.C2049t1;
import androidx.compose.foundation.layout.InterfaceC2039q;
import androidx.compose.foundation.relocation.C2308d;
import androidx.compose.foundation.relocation.InterfaceC2306b;
import androidx.compose.p019ui.C3093f;
import androidx.compose.p019ui.InterfaceC3070c;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.focus.C3143y;
import androidx.compose.p019ui.layout.InterfaceC3321k0;
import androidx.compose.p019ui.node.InterfaceC3377c;
import androidx.compose.p019ui.platform.C3448c1;
import androidx.compose.p019ui.platform.C3519q2;
import androidx.compose.p019ui.platform.InterfaceC3514p2;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import androidx.view.AbstractC4086d1;
import androidx.view.InterfaceC4101i1;
import androidx.view.InterfaceC4121o;
import com.expedia.bookings.utils.Constants;
import com.expedia.cars.utils.CarConstants;
import com.expediagroup.egds.components.core.composables.C18409b0;
import com.expediagroup.egds.components.core.composables.EGDSButtonKt;
import com.expediagroup.egds.tokens.C18515R;
import com.expediagroup.egds.tokens.C18518c;
import com.p063eg.shareduicomponents.checkout.common.CouponNullSignInUrl;
import de.CouponRedemptionView;
import ge.EgdsStandardLink;
import jm1.C37256n;
import ke.HttpURI;
import kotlin.C53447i;
import kotlin.C53451i3;
import kotlin.C53512x1;
import kotlin.C75356c;
import kotlin.InterfaceC53450i2;
import kotlin.InterfaceC53486r;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import md0.CouponIdentifierInput;
import md0.m82;
import md0.xx1;
import md0.z50;
import okhttp3.internal.http2.Http2;
import okio.Segment;
import org.jetbrains.annotations.NotNull;
import p692w4.AbstractC78835a;
import p727x4.C81550a;
import p727x4.C81552c;
import qr1.C62963h;
import re.EgdsTextInputField;
import re.IconFragment;
import rm1.CouponSheetContentState;
import rz2.C66903q;
import sb3.IconData;
import tc3.AbstractC72106j;
import tc3.EnumC72105i;
import tz2.InterfaceC74589u;
import wn1.C80072a;
import wn1.C80082k;
import xb3.AbstractC82441k;
import xb3.EGDSButtonAttributes;
import xb3.EnumC82438h;

/* compiled from: CodeEntryContent.kt */
@Metadata(m122959d1 = {"\u00006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0007\u001a\u0087\u0001\u0010\u0013\u001a\u00020\u00042\u0006\u0010\u0001\u001a\u00020\u00002\u0012\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u00022\u0014\u0010\u0007\u001a\u0010\u0012\u0006\u0012\u0004\u0018\u00010\u0006\u0012\u0004\u0012\u00020\u00040\u00022\u0006\u0010\t\u001a\u00020\b2\u0012\u0010\n\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00040\u00022\u0006\u0010\u000b\u001a\u00020\u00062\u0006\u0010\r\u001a\u00020\f2\b\b\u0002\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0012\u001a\u00020\u0010H\u0001¢\u0006\u0004\b\u0013\u0010\u0014\u001a\u000f\u0010\u0015\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0015\u0010\u0016¨\u0006\u0017"}, m122960d2 = {"Lrm1/a;", "couponSheetContentState", "Lkotlin/Function1;", "Lmd0/y50;", "", "onCouponApplyButtonClick", "", "onCouponCodeInputFieldOnValueChange", "Lde/n$d;", "data", "onSignInLinkClick", "checkoutSessionId", "Lmd0/xx1;", CarConstants.KEY_LINE_OF_BUSINESS, "Landroidx/compose/ui/Modifier;", "modifier", "", "onApplyCouponLoadingState", "isNewInModuleErrorEnabled", "h", "(Lrm1/a;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lde/n$d;Lkotlin/jvm/functions/Function1;Ljava/lang/String;Lmd0/xx1;Landroidx/compose/ui/Modifier;ZZLandroidx/compose/runtime/a;II)V", "p", "()Ljava/lang/String;", "checkout_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: tm1.q */
/* loaded from: classes18.dex */
public final class C73671q {
    /* renamed from: h */
    public static final void m232262h(@NotNull final CouponSheetContentState couponSheetContentState, @NotNull final Function1<? super CouponIdentifierInput, Unit> onCouponApplyButtonClick, @NotNull final Function1<? super String, Unit> onCouponCodeInputFieldOnValueChange, @NotNull final CouponRedemptionView.CodeEntry data, @NotNull final Function1<? super String, Unit> onSignInLinkClick, @NotNull final String checkoutSessionId, @NotNull final xx1 lineOfBusiness, Modifier modifier, final boolean z14, final boolean z15, InterfaceC3048a interfaceC3048a, final int i14, final int i15) {
        int i16;
        Modifier modifier2;
        InterfaceC3514p2 interfaceC3514p2;
        C2044s c2044s;
        Modifier modifier3;
        InterfaceC74589u interfaceC74589u;
        int i17;
        float f14;
        String couponInputFieldErrorMessageState;
        int i18;
        IconData iconData;
        Modifier modifier4;
        final Modifier modifier5;
        IconFragment iconFragment;
        String couponInputFieldErrorMessageState2;
        Intrinsics.checkNotNullParameter(couponSheetContentState, "couponSheetContentState");
        Intrinsics.checkNotNullParameter(onCouponApplyButtonClick, "onCouponApplyButtonClick");
        Intrinsics.checkNotNullParameter(onCouponCodeInputFieldOnValueChange, "onCouponCodeInputFieldOnValueChange");
        Intrinsics.checkNotNullParameter(data, "data");
        Intrinsics.checkNotNullParameter(onSignInLinkClick, "onSignInLinkClick");
        Intrinsics.checkNotNullParameter(checkoutSessionId, "checkoutSessionId");
        Intrinsics.checkNotNullParameter(lineOfBusiness, "lineOfBusiness");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-909358017);
        if ((i15 & 1) != 0) {
            i16 = i14 | 6;
        } else if ((i14 & 6) == 0) {
            i16 = (interfaceC3048aMo12172C.mo12268t(couponSheetContentState) ? 4 : 2) | i14;
        } else {
            i16 = i14;
        }
        if ((i15 & 2) != 0) {
            i16 |= 48;
        } else if ((i14 & 48) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12203Q(onCouponApplyButtonClick) ? 32 : 16;
        }
        if ((i15 & 4) != 0) {
            i16 |= 384;
        } else if ((i14 & 384) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12203Q(onCouponCodeInputFieldOnValueChange) ? 256 : 128;
        }
        if ((i15 & 8) != 0) {
            i16 |= 3072;
        } else if ((i14 & 3072) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12203Q(data) ? 2048 : 1024;
        }
        if ((i15 & 16) != 0) {
            i16 |= 24576;
        } else if ((i14 & 24576) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12203Q(onSignInLinkClick) ? Http2.INITIAL_MAX_FRAME_SIZE : Segment.SIZE;
        }
        if ((i15 & 32) != 0) {
            i16 |= 196608;
        } else if ((i14 & 196608) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12268t(checkoutSessionId) ? 131072 : 65536;
        }
        if ((i15 & 64) != 0) {
            i16 |= 1572864;
        } else if ((i14 & 1572864) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12268t(lineOfBusiness) ? Constants.DEFAULT_MAX_CACHE_SIZE : 524288;
        }
        int i19 = i15 & 128;
        if (i19 != 0) {
            i16 |= 12582912;
            modifier2 = modifier;
        } else {
            modifier2 = modifier;
            if ((i14 & 12582912) == 0) {
                i16 |= interfaceC3048aMo12172C.mo12268t(modifier2) ? 8388608 : 4194304;
            }
        }
        if ((i15 & 256) != 0) {
            i16 |= 100663296;
        } else if ((i14 & 100663296) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12274v(z14) ? 67108864 : 33554432;
        }
        if ((i15 & 512) != 0) {
            i16 |= 805306368;
        } else if ((i14 & 805306368) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12274v(z15) ? 536870912 : 268435456;
        }
        int i24 = i16;
        if ((306783379 & i24) == 306783378 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            modifier5 = modifier2;
        } else {
            if (i19 != 0) {
                modifier2 = Modifier.INSTANCE;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(-909358017, i24, -1, "com.eg.shareduicomponents.checkout.coupon.presentation.ui.component.CodeEntryContent (CodeEntryContent.kt:61)");
            }
            InterfaceC74589u interfaceC74589u2 = (InterfaceC74589u) interfaceC3048aMo12172C.mo12231e(C66903q.m209721T());
            interfaceC3048aMo12172C.mo12271u(-1746563204);
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            InterfaceC3048a.Companion companion = InterfaceC3048a.INSTANCE;
            if (objMo12199O == companion.m12453a()) {
                objMo12199O = C2308d.m8649a();
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            InterfaceC2306b interfaceC2306b = (InterfaceC2306b) objMo12199O;
            interfaceC3048aMo12172C.mo12262r();
            interfaceC3048aMo12172C.mo12271u(-1746560824);
            Object objMo12199O2 = interfaceC3048aMo12172C.mo12199O();
            if (objMo12199O2 == companion.m12453a()) {
                objMo12199O2 = new C3143y();
                interfaceC3048aMo12172C.mo12187I(objMo12199O2);
            }
            C3143y c3143y = (C3143y) objMo12199O2;
            interfaceC3048aMo12172C.mo12262r();
            InterfaceC3514p2 interfaceC3514p22 = (InterfaceC3514p2) interfaceC3048aMo12172C.mo12231e(C3448c1.m14936q());
            EgdsTextInputField egdsTextInputField = data.getCouponCodeInput().getEgdsTextInputField();
            Modifier modifierM7573h = C2043r1.m7573h(modifier2, 0.0f, 1, null);
            InterfaceC3321k0 interfaceC3321k0M7539a = C2036p.m7539a(C2008g.f10113a.m7427h(), InterfaceC3070c.INSTANCE.m12808k(), interfaceC3048aMo12172C, 0);
            int iM167445a = C53447i.m167445a(interfaceC3048aMo12172C, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048aMo12172C.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048aMo12172C, modifierM7573h);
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
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7539a, companion2.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, companion2.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b = companion2.m14358b();
            if (interfaceC3048aM167455a.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
                interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
                interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
            }
            C53451i3.m167457c(interfaceC3048aM167455a, modifierM12883f, companion2.m14362f());
            C2044s c2044s2 = C2044s.f10280a;
            if (z15) {
                interfaceC3048aMo12172C.mo12271u(-677317846);
                Modifier modifierM15206a = C3519q2.m15206a(Modifier.INSTANCE, "COUPON_NEW_MESSAGE_MODULE");
                m82 m82Var = m82.f195601v;
                float fM48128C5 = C18518c.f60317a.m48128C5(interfaceC3048aMo12172C, C18518c.f60318b);
                String strM232270p = m232270p();
                interfaceC3048aMo12172C.mo12197N(1729797275);
                InterfaceC4101i1 interfaceC4101i1M258235a = C81550a.f337110a.m258235a(interfaceC3048aMo12172C, 6);
                if (interfaceC4101i1M258235a == null) {
                    throw new IllegalStateException("No ViewModelStoreOwner was provided via LocalViewModelStoreOwner");
                }
                AbstractC4086d1 abstractC4086d1M258242e = C81552c.m258242e(Reflection.m123839c(C80072a.class), interfaceC4101i1M258235a, strM232270p, null, interfaceC4101i1M258235a instanceof InterfaceC4121o ? ((InterfaceC4121o) interfaceC4101i1M258235a).getDefaultViewModelCreationExtras() : AbstractC78835a.a.f323498b, interfaceC3048aMo12172C, 0, 0);
                interfaceC3048aMo12172C.mo12221Z();
                C80072a c80072a = (C80072a) abstractC4086d1M258242e;
                interfaceC3048aMo12172C.mo12271u(-1268765397);
                Object objMo12199O3 = interfaceC3048aMo12172C.mo12199O();
                if (objMo12199O3 == companion.m12453a()) {
                    objMo12199O3 = new Function1() { // from class: tm1.j
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return C73671q.m232266l((String) obj);
                        }
                    };
                    interfaceC3048aMo12172C.mo12187I(objMo12199O3);
                }
                interfaceC3048aMo12172C.mo12262r();
                interfaceC3514p2 = interfaceC3514p22;
                c2044s = c2044s2;
                interfaceC74589u = interfaceC74589u2;
                i17 = i24;
                modifier3 = modifier2;
                f14 = 0.0f;
                C80082k.m252926q(modifierM15206a, checkoutSessionId, m82Var, true, fM48128C5, 0.0f, (Function1) objMo12199O3, null, null, lineOfBusiness, c80072a, null, null, null, interfaceC3048aMo12172C, ((i24 >> 12) & 112) | 1576326 | ((i24 << 9) & 1879048192), 0, 14752);
                interfaceC3048aMo12172C = interfaceC3048aMo12172C;
                interfaceC3048aMo12172C.mo12262r();
            } else {
                interfaceC3514p2 = interfaceC3514p22;
                c2044s = c2044s2;
                modifier3 = modifier2;
                interfaceC74589u = interfaceC74589u2;
                i17 = i24;
                f14 = 0.0f;
                interfaceC3048aMo12172C.mo12271u(-676759226);
                if (couponSheetContentState.getShowCouponEntryErrorBannerState() && (couponInputFieldErrorMessageState = couponSheetContentState.getCouponInputFieldErrorMessageState()) != null) {
                    C73663i.m232247p(couponInputFieldErrorMessageState, interfaceC2306b, c3143y, interfaceC3048aMo12172C, 384);
                    Unit unit = Unit.f159932a;
                }
                interfaceC3048aMo12172C.mo12262r();
            }
            Modifier modifierM7573h2 = C2043r1.m7573h(C3519q2.m15206a(modifier3, "sheet_coupon_code_entry_input_field"), f14, 1, null);
            String label = egdsTextInputField.getLabel();
            String str = "";
            if (!couponSheetContentState.getShowCouponEntryErrorBannerState() && (couponInputFieldErrorMessageState2 = couponSheetContentState.getCouponInputFieldErrorMessageState()) != null) {
                str = couponInputFieldErrorMessageState2;
            }
            String couponCodeInputValue = couponSheetContentState.getCouponCodeInputValue();
            Boolean required = egdsTextInputField.getRequired();
            boolean zBooleanValue = required != null ? required.booleanValue() : true;
            interfaceC3048aMo12172C.mo12271u(-1268720174);
            String couponCodeInputValue2 = couponSheetContentState.getCouponCodeInputValue();
            if (couponCodeInputValue2 == null || StringsKt.m130339n0(couponCodeInputValue2)) {
                i18 = 256;
                iconData = null;
            } else {
                EgdsTextInputField.RightIcon rightIcon = egdsTextInputField.getRightIcon();
                int iM195970k = C62963h.m195970k((rightIcon == null || (iconFragment = rightIcon.getIconFragment()) == null) ? null : iconFragment.getId(), null, C18515R.drawable.icon__cancel, interfaceC3048aMo12172C, 0, 1);
                interfaceC3048aMo12172C.mo12271u(-1268711264);
                i18 = 256;
                boolean z16 = (i17 & 896) == 256;
                Object objMo12199O4 = interfaceC3048aMo12172C.mo12199O();
                if (z16 || objMo12199O4 == companion.m12453a()) {
                    objMo12199O4 = new Function0() { // from class: tm1.k
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return C73671q.m232267m(onCouponCodeInputFieldOnValueChange);
                        }
                    };
                    interfaceC3048aMo12172C.mo12187I(objMo12199O4);
                }
                interfaceC3048aMo12172C.mo12262r();
                iconData = new IconData(iM195970k, null, (Function0) objMo12199O4, 2, null);
            }
            interfaceC3048aMo12172C.mo12262r();
            interfaceC3048aMo12172C.mo12271u(-1268724716);
            boolean z17 = (i17 & 896) == i18;
            Object objMo12199O5 = interfaceC3048aMo12172C.mo12199O();
            if (z17 || objMo12199O5 == companion.m12453a()) {
                objMo12199O5 = new Function1() { // from class: tm1.l
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return C73671q.m232268n(onCouponCodeInputFieldOnValueChange, (String) obj);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O5);
            }
            interfaceC3048aMo12172C.mo12262r();
            InterfaceC3048a interfaceC3048a2 = interfaceC3048aMo12172C;
            C75356c.m236281d(label, modifierM7573h2, null, couponCodeInputValue, null, str, null, null, iconData, false, zBooleanValue, false, 0, null, null, null, null, (Function1) objMo12199O5, interfaceC3048a2, IconData.f272847d << 24, 0, 129748);
            C18518c c18518c = C18518c.f60317a;
            int i25 = C18518c.f60318b;
            C2049t1.m7612a(C2043r1.m7574i(modifier3, c18518c.m48152F5(interfaceC3048a2, i25)), interfaceC3048a2, 0);
            interfaceC3048a2.mo12271u(-1268701791);
            int i26 = i17 & 112;
            int i27 = i17 & 14;
            boolean z18 = (i26 == 32) | (i27 == 4);
            Object objMo12199O6 = interfaceC3048a2.mo12199O();
            if (z18 || objMo12199O6 == companion.m12453a()) {
                objMo12199O6 = new Function0() { // from class: tm1.m
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return C73671q.m232263i(onCouponApplyButtonClick, couponSheetContentState);
                    }
                };
                interfaceC3048a2.mo12187I(objMo12199O6);
            }
            interfaceC3048a2.mo12262r();
            Modifier modifier6 = modifier3;
            Modifier modifierM7573h3 = C2043r1.m7573h(C3519q2.m15206a(C2258n.m8471d(modifier6, false, null, null, (Function0) objMo12199O6, 7, null), "sheet_coupon_code_entry_apply_button"), f14, 1, null);
            EGDSButtonAttributes eGDSButtonAttributes = new EGDSButtonAttributes(new AbstractC82441k.Primary(EnumC82438h.f340254h), null, data.getApplyV2().getApplyV2Button().getPrimary(), false, !z14, false, null, 106, null);
            interfaceC3048a2.mo12271u(-1268667804);
            final InterfaceC3514p2 interfaceC3514p23 = interfaceC3514p2;
            boolean zMo12268t = (i26 == 32) | interfaceC3048a2.mo12268t(interfaceC3514p23) | (i27 == 4);
            Object objMo12199O7 = interfaceC3048a2.mo12199O();
            if (zMo12268t || objMo12199O7 == companion.m12453a()) {
                objMo12199O7 = new Function0() { // from class: tm1.n
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return C73671q.m232264j(interfaceC3514p23, onCouponApplyButtonClick, couponSheetContentState);
                    }
                };
                interfaceC3048a2.mo12187I(objMo12199O7);
            }
            interfaceC3048a2.mo12262r();
            boolean z19 = true;
            EGDSButtonKt.m45617f(eGDSButtonAttributes, (Function0) objMo12199O7, modifierM7573h3, null, interfaceC3048a2, 0, 8);
            interfaceC3048aMo12172C = interfaceC3048a2;
            CouponRedemptionView.SignIn signIn = data.getSignIn();
            EgdsStandardLink egdsStandardLink = signIn != null ? signIn.getEgdsStandardLink() : null;
            interfaceC3048aMo12172C.mo12271u(-1268646097);
            if (egdsStandardLink == null) {
                modifier4 = modifier6;
            } else {
                HttpURI httpURI = egdsStandardLink.getLinkAction().getUiLinkAction().getResource().getUri().getHttpURI();
                String value = httpURI != null ? httpURI.getValue() : null;
                C2049t1.m7612a(C2043r1.m7574i(modifier6, c18518c.m48152F5(interfaceC3048aMo12172C, i25)), interfaceC3048aMo12172C, 0);
                Modifier modifierM15206a2 = C3519q2.m15206a(Modifier.INSTANCE, "sheet_coupon_code_entry_sign_in_link");
                AbstractC72106j.c cVar = new AbstractC72106j.c(egdsStandardLink.getText(), EnumC72105i.f289076g, false, false, 0.0f, 0, null, 124, null);
                interfaceC3048aMo12172C.mo12271u(-1011009200);
                final InterfaceC74589u interfaceC74589u3 = interfaceC74589u;
                boolean zMo12268t2 = interfaceC3048aMo12172C.mo12268t(value) | ((57344 & i17) == 16384) | interfaceC3048aMo12172C.mo12203Q(interfaceC74589u3) | ((458752 & i17) == 131072);
                if ((i17 & 3670016) != 1048576) {
                    z19 = false;
                }
                boolean z24 = zMo12268t2 | z19;
                Object objMo12199O8 = interfaceC3048aMo12172C.mo12199O();
                if (z24 || objMo12199O8 == companion.m12453a()) {
                    final String str2 = value;
                    modifier4 = modifier6;
                    final C2044s c2044s3 = c2044s;
                    objMo12199O8 = new Function0() { // from class: tm1.o
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return C73671q.m232265k(str2, c2044s3, onSignInLinkClick, interfaceC74589u3, checkoutSessionId, lineOfBusiness);
                        }
                    };
                    interfaceC3048aMo12172C.mo12187I(objMo12199O8);
                } else {
                    modifier4 = modifier6;
                }
                interfaceC3048aMo12172C.mo12262r();
                C18409b0.m45711a(cVar, modifierM15206a2, (Function0) objMo12199O8, false, interfaceC3048aMo12172C, AbstractC72106j.c.f289105k | 48, 8);
                interfaceC3048aMo12172C = interfaceC3048aMo12172C;
                Unit unit2 = Unit.f159932a;
            }
            interfaceC3048aMo12172C.mo12262r();
            interfaceC3048aMo12172C.mo12244l();
            Unit unit3 = Unit.f159932a;
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
            modifier5 = modifier4;
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: tm1.p
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C73671q.m232269o(couponSheetContentState, onCouponApplyButtonClick, onCouponCodeInputFieldOnValueChange, data, onSignInLinkClick, checkoutSessionId, lineOfBusiness, modifier5, z14, z15, i14, i15, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: i */
    public static final Unit m232263i(Function1 function1, CouponSheetContentState couponSheetContentState) {
        z50 z50Var = z50.f207435g;
        String couponCodeInputValue = couponSheetContentState.getCouponCodeInputValue();
        function1.invoke(new CouponIdentifierInput(z50Var, (couponCodeInputValue == null || couponCodeInputValue.length() == 0) ? "Coupon Code Not Provided" : couponSheetContentState.getCouponCodeInputValue()));
        return Unit.f159932a;
    }

    /* renamed from: j */
    public static final Unit m232264j(InterfaceC3514p2 interfaceC3514p2, Function1 function1, CouponSheetContentState couponSheetContentState) {
        if (interfaceC3514p2 != null) {
            interfaceC3514p2.mo14995b();
        }
        z50 z50Var = z50.f207435g;
        String couponCodeInputValue = couponSheetContentState.getCouponCodeInputValue();
        function1.invoke(new CouponIdentifierInput(z50Var, (couponCodeInputValue == null || couponCodeInputValue.length() == 0) ? "Coupon Code Not Provided" : couponSheetContentState.getCouponCodeInputValue()));
        return Unit.f159932a;
    }

    /* renamed from: k */
    public static final Unit m232265k(String str, InterfaceC2039q interfaceC2039q, Function1 function1, InterfaceC74589u interfaceC74589u, String str2, xx1 xx1Var) {
        if (str != null) {
            function1.invoke(str);
        } else {
            C37256n.f143137a.m111428d(interfaceC74589u, new CouponNullSignInUrl("coupon_module", null, null, str2, xx1Var, 6, null));
        }
        return Unit.f159932a;
    }

    /* renamed from: l */
    public static final Unit m232266l(String str) {
        return Unit.f159932a;
    }

    /* renamed from: m */
    public static final Unit m232267m(Function1 function1) {
        function1.invoke("");
        return Unit.f159932a;
    }

    /* renamed from: n */
    public static final Unit m232268n(Function1 function1, String it) {
        Intrinsics.checkNotNullParameter(it, "it");
        function1.invoke(it);
        return Unit.f159932a;
    }

    /* renamed from: o */
    public static final Unit m232269o(CouponSheetContentState couponSheetContentState, Function1 function1, Function1 function12, CouponRedemptionView.CodeEntry codeEntry, Function1 function13, String str, xx1 xx1Var, Modifier modifier, boolean z14, boolean z15, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m232262h(couponSheetContentState, function1, function12, codeEntry, function13, str, xx1Var, modifier, z14, z15, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* renamed from: p */
    public static final String m232270p() {
        return "MESSAGE_MODULE_VIEWMODEL_KEYCOUPON_IN_MODULECODE";
    }
}
