package com.expedia.bookings.launch.referral.landing;

import android.content.Context;
import android.content.res.Resources;
import androidx.compose.foundation.C2258n;
import androidx.compose.foundation.ScrollKt;
import androidx.compose.foundation.layout.C1998d1;
import androidx.compose.foundation.layout.C2008g;
import androidx.compose.foundation.layout.C2036p;
import androidx.compose.foundation.layout.C2043r1;
import androidx.compose.foundation.layout.C2044s;
import androidx.compose.material.C2774l3;
import androidx.compose.material.C2835x1;
import androidx.compose.p019ui.C3093f;
import androidx.compose.p019ui.InterfaceC3070c;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.layout.InterfaceC3321k0;
import androidx.compose.p019ui.node.InterfaceC3377c;
import androidx.compose.p019ui.platform.AndroidCompositionLocals_androidKt;
import androidx.compose.p019ui.platform.C3519q2;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import androidx.view.C1525t;
import androidx.view.ComponentActivity;
import com.expedia.bookings.C9869R;
import com.expedia.bookings.androidcommon.C10001R;
import com.expediagroup.egds.components.core.composables.C18399a0;
import com.expediagroup.egds.components.core.composables.C18422e0;
import com.expediagroup.egds.components.core.composables.C18450q;
import com.expediagroup.egds.components.core.composables.C18465v0;
import com.expediagroup.egds.components.core.composables.EGDSButtonKt;
import com.expediagroup.egds.tokens.C18515R;
import com.expediagroup.egds.tokens.C18516a;
import gb3.C29275d;
import java.util.Map;
import jr3.C37921a;
import kotlin.C53447i;
import kotlin.C53451i3;
import kotlin.C53493s2;
import kotlin.C53512x1;
import kotlin.C53513x2;
import kotlin.InterfaceC53426d3;
import kotlin.InterfaceC53449i1;
import kotlin.InterfaceC53450i2;
import kotlin.InterfaceC53486r;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.collections.C41077t;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import mc3.EGDSDialogButtonAttributes;
import mc3.EnumC46643c;
import md3.AbstractC52073a;
import md3.EnumC52076d;
import nd3.EGDSToolBarAttributes;
import nd3.EGDSToolBarNavigationItem;
import nd3.EnumC54971t;
import nd3.EnumC54975x;
import org.jetbrains.annotations.NotNull;
import p307i2.C33520k;
import p396l2.C42759h;
import p607t1.C71327f;
import p607t1.C71330i;
import p658v0.C76975c;
import p659v1.C77024i;
import p659v1.C77028m;
import p659v1.C77035t;
import p659v1.InterfaceC77038w;
import p724x1.C81400d;
import p724x1.SpanStyle;
import qc3.AbstractC62206h;
import sb3.AbstractC68185j;
import xb3.AbstractC82441k;
import xb3.EGDSButtonAttributes;
import xb3.EnumC82438h;

/* compiled from: LandingFriendPageComposable.kt */
@Metadata(m122959d1 = {"\u00006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0005\u001a\u0017\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\u0007¢\u0006\u0004\b\u0003\u0010\u0004\u001a\u0017\u0010\u0005\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\u0007¢\u0006\u0004\b\u0005\u0010\u0004\u001a\u0017\u0010\u0006\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\u0007¢\u0006\u0004\b\u0006\u0010\u0004\u001a\u0017\u0010\u0007\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\u0007¢\u0006\u0004\b\u0007\u0010\u0004\u001a\u0017\u0010\b\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\u0007¢\u0006\u0004\b\b\u0010\u0004\u001a\u0017\u0010\t\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\u0007¢\u0006\u0004\b\t\u0010\u0004\u001a\u0017\u0010\n\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\u0007¢\u0006\u0004\b\n\u0010\u0004\u001a\u000f\u0010\u000b\u001a\u00020\u0002H\u0007¢\u0006\u0004\b\u000b\u0010\f\u001a\u000f\u0010\r\u001a\u00020\u0002H\u0007¢\u0006\u0004\b\r\u0010\f\"\u0017\u0010\u000f\u001a\u00020\u000e8\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012\"\u0017\u0010\u0014\u001a\u00020\u00138\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017\"\u0017\u0010\u0019\u001a\u00020\u00188\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u001b\u0010\u001c\"\u0017\u0010\u001e\u001a\u00020\u001d8\u0006¢\u0006\f\n\u0004\b\u001e\u0010\u001f\u001a\u0004\b \u0010!\"\u0017\u0010\"\u001a\u00020\u001d8\u0006¢\u0006\f\n\u0004\b\"\u0010\u001f\u001a\u0004\b#\u0010!\"\u0017\u0010%\u001a\u00020$8\u0006¢\u0006\f\n\u0004\b%\u0010&\u001a\u0004\b'\u0010(¨\u0006)"}, m122960d2 = {"Lcom/expedia/bookings/launch/referral/landing/LandingFriendViewModel;", "vm", "", "LandingFriendPageComposable", "(Lcom/expedia/bookings/launch/referral/landing/LandingFriendViewModel;Landroidx/compose/runtime/a;I)V", "ToolBarLandingPageComposable", "LandingPageContentComposable", "ConfirmationPageContentComposable", "LoadingPageComposable", "ExistingUsersOnlyErrorContentComposable", "InvalidPOSErrorContentComposable", "TechnicalErrorComposable", "(Landroidx/compose/runtime/a;I)V", "ErrorNetworkDialogComposable", "Lmd3/a$f;", "styleHeading", "Lmd3/a$f;", "getStyleHeading", "()Lmd3/a$f;", "Lmd3/a$e;", "styleSubHeading1", "Lmd3/a$e;", "getStyleSubHeading1", "()Lmd3/a$e;", "Lmd3/a$d;", "styleSubHeading2", "Lmd3/a$d;", "getStyleSubHeading2", "()Lmd3/a$d;", "Lmd3/a$c;", "styleSubHeading3", "Lmd3/a$c;", "getStyleSubHeading3", "()Lmd3/a$c;", "styleTxt", "getStyleTxt", "Lmd3/a$b;", "styleLink", "Lmd3/a$b;", "getStyleLink", "()Lmd3/a$b;", "project_travelocityRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes4.dex */
public final class LandingFriendPageComposableKt {

    @NotNull
    private static final AbstractC52073a.f styleHeading;

    @NotNull
    private static final AbstractC52073a.b styleLink;

    @NotNull
    private static final AbstractC52073a.e styleSubHeading1;

    @NotNull
    private static final AbstractC52073a.d styleSubHeading2;

    @NotNull
    private static final AbstractC52073a.c styleSubHeading3;

    @NotNull
    private static final AbstractC52073a.c styleTxt;

    /* JADX WARN: Multi-variable type inference failed */
    static {
        EnumC52076d enumC52076d = EnumC52076d.f208150g;
        styleHeading = new AbstractC52073a.f(enumC52076d, null, 0, null, 14, null);
        int i14 = 14;
        DefaultConstructorMarker defaultConstructorMarker = null;
        int i15 = 0;
        C33520k c33520k = null;
        styleSubHeading1 = new AbstractC52073a.e(enumC52076d, null, i15, c33520k, i14, defaultConstructorMarker);
        styleSubHeading2 = new AbstractC52073a.d(enumC52076d, 0 == true ? 1 : 0, i15, c33520k, i14, defaultConstructorMarker);
        styleSubHeading3 = new AbstractC52073a.c(enumC52076d, 0 == true ? 1 : 0, i15, c33520k, i14, defaultConstructorMarker);
        Object[] objArr = 0 == true ? 1 : 0;
        styleTxt = new AbstractC52073a.c(objArr, null, 0, null, 15, null);
        Object[] objArr2 = 0 == true ? 1 : 0;
        styleLink = new AbstractC52073a.b(objArr2, null, 0, null, 15, null);
    }

    public static final void ConfirmationPageContentComposable(@NotNull final LandingFriendViewModel vm4, InterfaceC3048a interfaceC3048a, final int i14) throws Resources.NotFoundException {
        int i15;
        Modifier.Companion companion;
        Intrinsics.checkNotNullParameter(vm4, "vm");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(610582978);
        if ((i14 & 6) == 0) {
            i15 = ((i14 & 8) == 0 ? interfaceC3048aMo12172C.mo12268t(vm4) : interfaceC3048aMo12172C.mo12203Q(vm4) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i15 & 3) == 2 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(610582978, i15, -1, "com.expedia.bookings.launch.referral.landing.ConfirmationPageContentComposable (LandingFriendPageComposable.kt:241)");
            }
            InterfaceC53426d3 interfaceC53426d3M167614a = C53493s2.m167614a(vm4.getStringsPage(), C41077t.m123590j(), null, interfaceC3048aMo12172C, 48, 2);
            Modifier.Companion companion2 = Modifier.INSTANCE;
            Modifier modifierM6667f = ScrollKt.m6667f(C1998d1.m7352o(companion2, C71327f.m223050a(C18515R.dimen.spacing__6x, interfaceC3048aMo12172C, 0), 0.0f, C71327f.m223050a(C18515R.dimen.spacing__6x, interfaceC3048aMo12172C, 0), 0.0f, 10, null), ScrollKt.m6664c(0, interfaceC3048aMo12172C, 0, 1), false, null, false, 14, null);
            C2008g.m mVarM7427h = C2008g.f10113a.m7427h();
            InterfaceC3070c.Companion companion3 = InterfaceC3070c.INSTANCE;
            InterfaceC3321k0 interfaceC3321k0M7539a = C2036p.m7539a(mVarM7427h, companion3.m12808k(), interfaceC3048aMo12172C, 0);
            int iM167445a = C53447i.m167445a(interfaceC3048aMo12172C, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048aMo12172C.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048aMo12172C, modifierM6667f);
            InterfaceC3377c.Companion aVar = InterfaceC3377c.INSTANCE;
            Function0<InterfaceC3377c> function0M14357a = aVar.m14357a();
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
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7539a, aVar.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, aVar.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b = aVar.m14358b();
            if (interfaceC3048aM167455a.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
                interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
                interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
            }
            C53451i3.m167457c(interfaceC3048aM167455a, modifierM12883f, aVar.m14362f());
            C2044s c2044s = C2044s.f10280a;
            AbstractC62206h.Local local = new AbstractC62206h.Local(C9869R.drawable.ic_referral_confirmation_image, false, 2, null);
            float f14 = 90;
            Modifier modifierM7352o = C1998d1.m7352o(c2044s.mo7548c(companion2, companion3.m12804g()), C42759h.m134762p(f14), C71327f.m223050a(C18515R.dimen.spacing__8x, interfaceC3048aMo12172C, 0), C42759h.m134762p(f14), 0.0f, 8, null);
            interfaceC3048aMo12172C.mo12271u(-1283549947);
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            InterfaceC3048a.Companion companion4 = InterfaceC3048a.INSTANCE;
            if (objMo12199O == companion4.m12453a()) {
                objMo12199O = new Function1() { // from class: com.expedia.bookings.launch.referral.landing.i
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return LandingFriendPageComposableKt.ConfirmationPageContentComposable$lambda$25$lambda$20$lambda$19((InterfaceC77038w) obj);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            interfaceC3048aMo12172C.mo12262r();
            C18399a0.m45666b(local, C77028m.m241498f(modifierM7352o, false, (Function1) objMo12199O, 1, null), "", null, null, null, null, 0, false, null, null, null, null, interfaceC3048aMo12172C, 384, 0, 8184);
            Integer num = (Integer) ((Map) interfaceC53426d3M167614a.getValue()).get(IdentifiersLandingPage.CONFIRMATION_HEADING);
            interfaceC3048aMo12172C.mo12271u(-1283545304);
            if (num != null) {
                C18465v0.m46468a(C71330i.m223058c(num.intValue(), new Object[]{vm4.getCouponDiscount()}, interfaceC3048aMo12172C, 0), styleHeading, C1998d1.m7352o(companion2, 0.0f, C71327f.m223050a(C18515R.dimen.spacing__3x, interfaceC3048aMo12172C, 0), 0.0f, 0.0f, 13, null), 0, 0, null, interfaceC3048aMo12172C, AbstractC52073a.f.f208130f << 3, 56);
            }
            interfaceC3048aMo12172C.mo12262r();
            C18465v0.m46468a(C71330i.m223057b(C9869R.string.lrf_how_to_access, interfaceC3048aMo12172C, 0), styleSubHeading1, C1998d1.m7352o(companion2, 0.0f, C71327f.m223050a(C18515R.dimen.spacing__2x, interfaceC3048aMo12172C, 0), 0.0f, 0.0f, 13, null), 0, 0, null, interfaceC3048aMo12172C, AbstractC52073a.e.f208129f << 3, 56);
            String strM223058c = C71330i.m223058c(C9869R.string.lrf_search_for_a_hotel, new Object[]{C71330i.m223057b(C9869R.string.brand_name, interfaceC3048aMo12172C, 0)}, interfaceC3048aMo12172C, 0);
            AbstractC52073a.d dVar = styleSubHeading2;
            Modifier modifierM7352o2 = C1998d1.m7352o(C3519q2.m15206a(companion2, IdentifiersLandingPage.TEST_TAG_CF), 0.0f, C71327f.m223050a(C18515R.dimen.sizing__four_and_half, interfaceC3048aMo12172C, 0), 0.0f, 0.0f, 13, null);
            int i16 = AbstractC52073a.d.f208128f;
            C18465v0.m46468a(strM223058c, dVar, modifierM7352o2, 0, 0, null, interfaceC3048aMo12172C, i16 << 3, 56);
            String strM223057b = C71330i.m223057b(C9869R.string.lrf_browse_the_hotel_listing, interfaceC3048aMo12172C, 0);
            AbstractC52073a.c cVar = styleTxt;
            Modifier modifierM7352o3 = C1998d1.m7352o(companion2, 0.0f, C71327f.m223050a(C18515R.dimen.spacing__2x, interfaceC3048aMo12172C, 0), 0.0f, 0.0f, 13, null);
            int i17 = AbstractC52073a.c.f208127f;
            C18465v0.m46468a(strM223057b, cVar, modifierM7352o3, 0, 0, null, interfaceC3048aMo12172C, i17 << 3, 56);
            C18465v0.m46468a(C71330i.m223057b(C9869R.string.lrf_choose_a_hotel, interfaceC3048aMo12172C, 0), dVar, C1998d1.m7352o(companion2, 0.0f, C71327f.m223050a(C18515R.dimen.sizing__four_and_half, interfaceC3048aMo12172C, 0), 0.0f, 0.0f, 13, null), 0, 0, null, interfaceC3048aMo12172C, i16 << 3, 56);
            C18465v0.m46468a(C71330i.m223057b(C9869R.string.lrf_reserve_a_room_at_hotel, interfaceC3048aMo12172C, 0), cVar, C1998d1.m7352o(companion2, 0.0f, C71327f.m223050a(C18515R.dimen.spacing__2x, interfaceC3048aMo12172C, 0), 0.0f, 0.0f, 13, null), 0, 0, null, interfaceC3048aMo12172C, i17 << 3, 56);
            C18465v0.m46468a(C71330i.m223058c(C9869R.string.lrf_use_your_code_when_you_check_out, new Object[]{C71330i.m223057b(C9869R.string.brand_name, interfaceC3048aMo12172C, 0)}, interfaceC3048aMo12172C, 0), dVar, C1998d1.m7352o(companion2, 0.0f, C71327f.m223050a(C18515R.dimen.sizing__four_and_half, interfaceC3048aMo12172C, 0), 0.0f, 0.0f, 13, null), 0, 0, null, interfaceC3048aMo12172C, i16 << 3, 56);
            Integer num2 = (Integer) ((Map) interfaceC53426d3M167614a.getValue()).get(IdentifiersLandingPage.CONFIRMATION_USE_PROMOTION);
            interfaceC3048aMo12172C.mo12271u(-1283475676);
            if (num2 == null) {
                companion = companion2;
            } else {
                companion = companion2;
                C18465v0.m46468a(C71330i.m223058c(num2.intValue(), new Object[]{vm4.getCouponDiscount()}, interfaceC3048aMo12172C, 0), cVar, C1998d1.m7352o(companion2, 0.0f, C71327f.m223050a(C18515R.dimen.spacing__2x, interfaceC3048aMo12172C, 0), 0.0f, 0.0f, 13, null), 0, 0, null, interfaceC3048aMo12172C, i17 << 3, 56);
            }
            interfaceC3048aMo12172C.mo12262r();
            EGDSButtonAttributes eGDSButtonAttributes = new EGDSButtonAttributes(new AbstractC82441k.Primary(EnumC82438h.f340254h), null, C71330i.m223057b(C9869R.string.lrf_get_started_login_btn, interfaceC3048aMo12172C, 0), false, false, false, null, 122, null);
            interfaceC3048aMo12172C.mo12271u(-1283457495);
            Object objMo12199O2 = interfaceC3048aMo12172C.mo12199O();
            if (objMo12199O2 == companion4.m12453a()) {
                objMo12199O2 = new Function0() { // from class: com.expedia.bookings.launch.referral.landing.j
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return Unit.f159932a;
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O2);
            }
            interfaceC3048aMo12172C.mo12262r();
            EGDSButtonKt.m45617f(eGDSButtonAttributes, (Function0) objMo12199O2, C1998d1.m7352o(C2043r1.m7573h(companion, 0.0f, 1, null), 0.0f, C71327f.m223050a(C18515R.dimen.spacing__8x, interfaceC3048aMo12172C, 0), 0.0f, 0.0f, 13, null), null, interfaceC3048aMo12172C, 48, 8);
            interfaceC3048aMo12172C = interfaceC3048aMo12172C;
            interfaceC3048aMo12172C.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: com.expedia.bookings.launch.referral.landing.k
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return LandingFriendPageComposableKt.ConfirmationPageContentComposable$lambda$26(vm4, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ConfirmationPageContentComposable$lambda$25$lambda$20$lambda$19(InterfaceC77038w semantics) {
        Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
        C77035t.m241675z(semantics);
        return Unit.f159932a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ConfirmationPageContentComposable$lambda$26(LandingFriendViewModel landingFriendViewModel, int i14, InterfaceC3048a interfaceC3048a, int i15) throws Resources.NotFoundException {
        ConfirmationPageContentComposable(landingFriendViewModel, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    public static final void ErrorNetworkDialogComposable(InterfaceC3048a interfaceC3048a, final int i14) throws Resources.NotFoundException {
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(101608702);
        if (i14 == 0 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(101608702, i14, -1, "com.expedia.bookings.launch.referral.landing.ErrorNetworkDialogComposable (LandingFriendPageComposable.kt:489)");
            }
            interfaceC3048aMo12172C.mo12271u(-1865381322);
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            InterfaceC3048a.Companion companion = InterfaceC3048a.INSTANCE;
            if (objMo12199O == companion.m12453a()) {
                objMo12199O = C53513x2.m167685f(Boolean.TRUE, null, 2, null);
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            final InterfaceC53449i1 interfaceC53449i1 = (InterfaceC53449i1) objMo12199O;
            interfaceC3048aMo12172C.mo12262r();
            final Context context = (Context) interfaceC3048aMo12172C.mo12231e(AndroidCompositionLocals_androidKt.m14820g());
            String string = C37921a.m113651c(context, C10001R.string.error_server_TEMPLATE).m113664n("brand", context.getString(C9869R.string.brand_name)).m113657b().toString();
            if (((Boolean) interfaceC53449i1.getValue()).booleanValue()) {
                EnumC46643c enumC46643c = EnumC46643c.f187443d;
                String strM223057b = C71330i.m223057b(C9869R.string.f46949OK, interfaceC3048aMo12172C, 0);
                interfaceC3048aMo12172C.mo12271u(-1865363193);
                boolean zMo12203Q = interfaceC3048aMo12172C.mo12203Q(context);
                Object objMo12199O2 = interfaceC3048aMo12172C.mo12199O();
                if (zMo12203Q || objMo12199O2 == companion.m12453a()) {
                    objMo12199O2 = new Function0() { // from class: com.expedia.bookings.launch.referral.landing.p
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return LandingFriendPageComposableKt.ErrorNetworkDialogComposable$lambda$47$lambda$46(interfaceC53449i1, context);
                        }
                    };
                    interfaceC3048aMo12172C.mo12187I(objMo12199O2);
                }
                interfaceC3048aMo12172C.mo12262r();
                EGDSDialogButtonAttributes[] eGDSDialogButtonAttributesArr = {new EGDSDialogButtonAttributes(strM223057b, false, (Function0) objMo12199O2)};
                interfaceC3048aMo12172C.mo12271u(-1865358601);
                Object objMo12199O3 = interfaceC3048aMo12172C.mo12199O();
                if (objMo12199O3 == companion.m12453a()) {
                    objMo12199O3 = new Function0() { // from class: com.expedia.bookings.launch.referral.landing.q
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return Unit.f159932a;
                        }
                    };
                    interfaceC3048aMo12172C.mo12187I(objMo12199O3);
                }
                interfaceC3048aMo12172C.mo12262r();
                C18450q.m46267d("", string, enumC46643c, eGDSDialogButtonAttributesArr, (Function0) objMo12199O3, interfaceC3048aMo12172C, (EGDSDialogButtonAttributes.f187439d << 9) | 24966);
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: com.expedia.bookings.launch.referral.landing.r
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return LandingFriendPageComposableKt.ErrorNetworkDialogComposable$lambda$50(i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ErrorNetworkDialogComposable$lambda$47$lambda$46(InterfaceC53449i1 interfaceC53449i1, Context context) {
        C1525t onBackPressedDispatcher;
        interfaceC53449i1.setValue(Boolean.FALSE);
        ComponentActivity componentActivity = context instanceof ComponentActivity ? (ComponentActivity) context : null;
        if (componentActivity != null && (onBackPressedDispatcher = componentActivity.getOnBackPressedDispatcher()) != null) {
            onBackPressedDispatcher.m4808l();
        }
        return Unit.f159932a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ErrorNetworkDialogComposable$lambda$50(int i14, InterfaceC3048a interfaceC3048a, int i15) throws Resources.NotFoundException {
        ErrorNetworkDialogComposable(interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    public static final void ExistingUsersOnlyErrorContentComposable(@NotNull final LandingFriendViewModel vm4, InterfaceC3048a interfaceC3048a, final int i14) throws Resources.NotFoundException {
        int i15;
        Intrinsics.checkNotNullParameter(vm4, "vm");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-174295267);
        if ((i14 & 6) == 0) {
            i15 = ((i14 & 8) == 0 ? interfaceC3048aMo12172C.mo12268t(vm4) : interfaceC3048aMo12172C.mo12203Q(vm4) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i15 & 3) == 2 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-174295267, i15, -1, "com.expedia.bookings.launch.referral.landing.ExistingUsersOnlyErrorContentComposable (LandingFriendPageComposable.kt:358)");
            }
            InterfaceC53426d3 interfaceC53426d3M167614a = C53493s2.m167614a(vm4.getStringsPage(), C41077t.m123590j(), null, interfaceC3048aMo12172C, 48, 2);
            final Context context = (Context) interfaceC3048aMo12172C.mo12231e(AndroidCompositionLocals_androidKt.m14820g());
            Modifier.Companion companion = Modifier.INSTANCE;
            int i16 = 0;
            Modifier modifierM7352o = C1998d1.m7352o(companion, C71327f.m223050a(C18515R.dimen.spacing__6x, interfaceC3048aMo12172C, 0), 0.0f, C71327f.m223050a(C18515R.dimen.spacing__6x, interfaceC3048aMo12172C, 0), 0.0f, 10, null);
            InterfaceC3321k0 interfaceC3321k0M7539a = C2036p.m7539a(C2008g.f10113a.m7427h(), InterfaceC3070c.INSTANCE.m12808k(), interfaceC3048aMo12172C, 0);
            int iM167445a = C53447i.m167445a(interfaceC3048aMo12172C, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048aMo12172C.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048aMo12172C, modifierM7352o);
            InterfaceC3377c.Companion aVar = InterfaceC3377c.INSTANCE;
            Function0<InterfaceC3377c> function0M14357a = aVar.m14357a();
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
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7539a, aVar.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, aVar.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b = aVar.m14358b();
            if (interfaceC3048aM167455a.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
                interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
                interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
            }
            C53451i3.m167457c(interfaceC3048aM167455a, modifierM12883f, aVar.m14362f());
            C2044s c2044s = C2044s.f10280a;
            C18465v0.m46468a(C71330i.m223057b(C9869R.string.lrf_headline_error_already_member, interfaceC3048aMo12172C, 0), styleHeading, C1998d1.m7352o(companion, 0.0f, C71327f.m223050a(C18515R.dimen.spacing__12x, interfaceC3048aMo12172C, 0), 0.0f, 0.0f, 13, null), 0, 0, null, interfaceC3048aMo12172C, AbstractC52073a.f.f208130f << 3, 56);
            String strM223058c = C71330i.m223058c(C9869R.string.lrf_unfortunately_coupon_available_new_members_txt_TEMPLATE, new Object[]{C71330i.m223057b(C9869R.string.brand_name, interfaceC3048aMo12172C, 0)}, interfaceC3048aMo12172C, 0);
            AbstractC52073a.c cVar = styleTxt;
            Modifier modifierM7352o2 = C1998d1.m7352o(companion, 0.0f, C71327f.m223050a(C18515R.dimen.spacing__3x, interfaceC3048aMo12172C, 0), 0.0f, 0.0f, 13, null);
            int i17 = AbstractC52073a.c.f208127f;
            C18465v0.m46468a(strM223058c, cVar, modifierM7352o2, 0, 0, null, interfaceC3048aMo12172C, i17 << 3, 56);
            Integer num = (Integer) ((Map) interfaceC53426d3M167614a.getValue()).get(IdentifiersLandingPage.YOU_CAN_STILL_SAVE);
            interfaceC3048aMo12172C.mo12271u(2063378433);
            if (num != null) {
                C18465v0.m46468a(C71330i.m223058c(num.intValue(), new Object[]{vm4.getCouponDiscount(), C71330i.m223057b(C9869R.string.brand_name, interfaceC3048aMo12172C, 0)}, interfaceC3048aMo12172C, 0), cVar, C1998d1.m7352o(companion, 0.0f, C71327f.m223050a(C18515R.dimen.spacing__6x, interfaceC3048aMo12172C, 0), 0.0f, 0.0f, 13, null), 0, 0, null, interfaceC3048aMo12172C, i17 << 3, 56);
            }
            interfaceC3048aMo12172C.mo12262r();
            C18465v0.m46468a(C71330i.m223057b(C9869R.string.lrf_tap_below, interfaceC3048aMo12172C, 0), styleSubHeading3, C1998d1.m7352o(companion, 0.0f, C71327f.m223050a(C18515R.dimen.spacing__2x, interfaceC3048aMo12172C, 0), 0.0f, 0.0f, 13, null), 0, 0, null, interfaceC3048aMo12172C, i17 << 3, 56);
            interfaceC3048aMo12172C.mo12271u(2063399521);
            C81400d.a aVar2 = new C81400d.a(i16, 1, null);
            interfaceC3048aMo12172C.mo12271u(2063400596);
            int iM257456o = aVar2.m257456o(new SpanStyle(C18516a.f60310a.m46785Bo(interfaceC3048aMo12172C, C18516a.f60311b), 0L, null, null, null, null, null, 0L, null, null, null, 0L, null, null, null, null, 65534, null));
            try {
                aVar2.m257448g(C71330i.m223057b(C9869R.string.lrf_terms_and_conditions_apply, interfaceC3048aMo12172C, 0));
                Unit unit = Unit.f159932a;
                aVar2.m257453l(iM257456o);
                interfaceC3048aMo12172C.mo12262r();
                C81400d c81400dM257458q = aVar2.m257458q();
                interfaceC3048aMo12172C.mo12262r();
                AbstractC52073a.b bVar = styleLink;
                Modifier modifierM7352o3 = C1998d1.m7352o(companion, 0.0f, C71327f.m223050a(C18515R.dimen.spacing__2x, interfaceC3048aMo12172C, 0), 0.0f, 0.0f, 13, null);
                C77024i c77024iM241438h = C77024i.m241438h(C77024i.INSTANCE.m241445a());
                interfaceC3048aMo12172C.mo12271u(2063413898);
                int i18 = i15 & 14;
                boolean zMo12203Q = (i18 == 4 || ((i15 & 8) != 0 && interfaceC3048aMo12172C.mo12203Q(vm4))) | interfaceC3048aMo12172C.mo12203Q(context);
                Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
                if (zMo12203Q || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                    objMo12199O = new Function0() { // from class: com.expedia.bookings.launch.referral.landing.f
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return LandingFriendPageComposableKt.m41338xbafee3f7(vm4, context);
                        }
                    };
                    interfaceC3048aMo12172C.mo12187I(objMo12199O);
                }
                interfaceC3048aMo12172C.mo12262r();
                C18465v0.m46469b(c81400dM257458q, bVar, C2258n.m8471d(modifierM7352o3, false, null, c77024iM241438h, (Function0) objMo12199O, 3, null), 0, 0, null, interfaceC3048aMo12172C, AbstractC52073a.b.f208126f << 3, 56);
                EGDSButtonAttributes eGDSButtonAttributes = new EGDSButtonAttributes(new AbstractC82441k.Primary(EnumC82438h.f340254h), null, C71330i.m223057b(C9869R.string.invite_friend, interfaceC3048aMo12172C, 0), false, false, false, null, 122, null);
                interfaceC3048aMo12172C.mo12271u(2063424843);
                boolean zMo12203Q2 = interfaceC3048aMo12172C.mo12203Q(context) | (i18 == 4 || ((i15 & 8) != 0 && interfaceC3048aMo12172C.mo12203Q(vm4)));
                Object objMo12199O2 = interfaceC3048aMo12172C.mo12199O();
                if (zMo12203Q2 || objMo12199O2 == InterfaceC3048a.INSTANCE.m12453a()) {
                    objMo12199O2 = new Function0() { // from class: com.expedia.bookings.launch.referral.landing.g
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return LandingFriendPageComposableKt.m41340xe4c8497b(vm4, context);
                        }
                    };
                    interfaceC3048aMo12172C.mo12187I(objMo12199O2);
                }
                interfaceC3048aMo12172C.mo12262r();
                EGDSButtonKt.m45617f(eGDSButtonAttributes, (Function0) objMo12199O2, C1998d1.m7352o(C2043r1.m7573h(companion, 0.0f, 1, null), 0.0f, C71327f.m223050a(C18515R.dimen.spacing__8x, interfaceC3048aMo12172C, 0), 0.0f, 0.0f, 13, null), null, interfaceC3048aMo12172C, 0, 8);
                interfaceC3048aMo12172C = interfaceC3048aMo12172C;
                interfaceC3048aMo12172C.mo12244l();
                if (C3049b.m12463J()) {
                    C3049b.m12471R();
                }
            } catch (Throwable th4) {
                aVar2.m257453l(iM257456o);
                throw th4;
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: com.expedia.bookings.launch.referral.landing.h
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return LandingFriendPageComposableKt.ExistingUsersOnlyErrorContentComposable$lambda$38(vm4, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: ExistingUsersOnlyErrorContentComposable$lambda$37$lambda$34$lambda$33 */
    public static final Unit m41338xbafee3f7(LandingFriendViewModel landingFriendViewModel, Context context) {
        landingFriendViewModel.openTnCInBrowser(new Function0() { // from class: com.expedia.bookings.launch.referral.landing.m
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return Unit.f159932a;
            }
        }, context);
        return Unit.f159932a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: ExistingUsersOnlyErrorContentComposable$lambda$37$lambda$36$lambda$35 */
    public static final Unit m41340xe4c8497b(LandingFriendViewModel landingFriendViewModel, Context context) {
        landingFriendViewModel.onClickReferAFriend(context);
        return Unit.f159932a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ExistingUsersOnlyErrorContentComposable$lambda$38(LandingFriendViewModel landingFriendViewModel, int i14, InterfaceC3048a interfaceC3048a, int i15) throws Resources.NotFoundException {
        ExistingUsersOnlyErrorContentComposable(landingFriendViewModel, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    public static final void InvalidPOSErrorContentComposable(@NotNull final LandingFriendViewModel vm4, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        Intrinsics.checkNotNullParameter(vm4, "vm");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(1625941677);
        if ((i14 & 6) == 0) {
            i15 = ((i14 & 8) == 0 ? interfaceC3048aMo12172C.mo12268t(vm4) : interfaceC3048aMo12172C.mo12203Q(vm4) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i15 & 3) == 2 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(1625941677, i15, -1, "com.expedia.bookings.launch.referral.landing.InvalidPOSErrorContentComposable (LandingFriendPageComposable.kt:431)");
            }
            final Context context = (Context) interfaceC3048aMo12172C.mo12231e(AndroidCompositionLocals_androidKt.m14820g());
            Modifier.Companion companion = Modifier.INSTANCE;
            Modifier modifierM7352o = C1998d1.m7352o(companion, C71327f.m223050a(C18515R.dimen.spacing__6x, interfaceC3048aMo12172C, 0), 0.0f, C71327f.m223050a(C18515R.dimen.spacing__6x, interfaceC3048aMo12172C, 0), 0.0f, 10, null);
            InterfaceC3321k0 interfaceC3321k0M7539a = C2036p.m7539a(C2008g.f10113a.m7427h(), InterfaceC3070c.INSTANCE.m12808k(), interfaceC3048aMo12172C, 0);
            int iM167445a = C53447i.m167445a(interfaceC3048aMo12172C, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048aMo12172C.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048aMo12172C, modifierM7352o);
            InterfaceC3377c.Companion aVar = InterfaceC3377c.INSTANCE;
            Function0<InterfaceC3377c> function0M14357a = aVar.m14357a();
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
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7539a, aVar.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, aVar.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b = aVar.m14358b();
            if (interfaceC3048aM167455a.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
                interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
                interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
            }
            C53451i3.m167457c(interfaceC3048aM167455a, modifierM12883f, aVar.m14362f());
            C2044s c2044s = C2044s.f10280a;
            C18465v0.m46468a(C71330i.m223057b(C9869R.string.lrf_uh_oh_heading, interfaceC3048aMo12172C, 0), styleHeading, C1998d1.m7352o(companion, 0.0f, C71327f.m223050a(C18515R.dimen.spacing__12x, interfaceC3048aMo12172C, 0), 0.0f, 0.0f, 13, null), 0, 0, null, interfaceC3048aMo12172C, AbstractC52073a.f.f208130f << 3, 56);
            C18465v0.m46468a(C71330i.m223057b(C9869R.string.lrf_unfortunately_txt, interfaceC3048aMo12172C, 0), styleTxt, C1998d1.m7352o(companion, 0.0f, C71327f.m223050a(C18515R.dimen.spacing__3x, interfaceC3048aMo12172C, 0), 0.0f, 0.0f, 13, null), 0, 0, null, interfaceC3048aMo12172C, AbstractC52073a.c.f208127f << 3, 56);
            EGDSButtonAttributes eGDSButtonAttributes = new EGDSButtonAttributes(new AbstractC82441k.Primary(EnumC82438h.f340254h), null, C71330i.m223057b(C9869R.string.lrf_get_started_home_btn, interfaceC3048aMo12172C, 0), false, false, false, null, 122, null);
            interfaceC3048aMo12172C.mo12271u(1083814030);
            boolean zMo12203Q = ((i15 & 14) == 4 || ((i15 & 8) != 0 && interfaceC3048aMo12172C.mo12203Q(vm4))) | interfaceC3048aMo12172C.mo12203Q(context);
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            if (zMo12203Q || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new Function0() { // from class: com.expedia.bookings.launch.referral.landing.n
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return LandingFriendPageComposableKt.InvalidPOSErrorContentComposable$lambda$41$lambda$40$lambda$39(vm4, context);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            interfaceC3048aMo12172C.mo12262r();
            EGDSButtonKt.m45617f(eGDSButtonAttributes, (Function0) objMo12199O, C1998d1.m7352o(C2043r1.m7573h(companion, 0.0f, 1, null), 0.0f, C71327f.m223050a(C18515R.dimen.spacing__8x, interfaceC3048aMo12172C, 0), 0.0f, 0.0f, 13, null), null, interfaceC3048aMo12172C, 0, 8);
            interfaceC3048aMo12172C = interfaceC3048aMo12172C;
            interfaceC3048aMo12172C.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: com.expedia.bookings.launch.referral.landing.o
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return LandingFriendPageComposableKt.InvalidPOSErrorContentComposable$lambda$42(vm4, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit InvalidPOSErrorContentComposable$lambda$41$lambda$40$lambda$39(LandingFriendViewModel landingFriendViewModel, Context context) {
        landingFriendViewModel.goToHomeScreen(context);
        return Unit.f159932a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit InvalidPOSErrorContentComposable$lambda$42(LandingFriendViewModel landingFriendViewModel, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        InvalidPOSErrorContentComposable(landingFriendViewModel, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    public static final void LandingFriendPageComposable(@NotNull final LandingFriendViewModel vm4, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        Intrinsics.checkNotNullParameter(vm4, "vm");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(1839366803);
        if ((i14 & 6) == 0) {
            i15 = ((i14 & 8) == 0 ? interfaceC3048aMo12172C.mo12268t(vm4) : interfaceC3048aMo12172C.mo12203Q(vm4) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i15 & 3) == 2 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(1839366803, i15, -1, "com.expedia.bookings.launch.referral.landing.LandingFriendPageComposable (LandingFriendPageComposable.kt:64)");
            }
            final Page page = (Page) C53493s2.m167615b(vm4.getPage(), null, interfaceC3048aMo12172C, 0, 1).getValue();
            C2774l3.m10993a(null, null, C2835x1.f15803a.m11305a(interfaceC3048aMo12172C, C2835x1.f15804b).m11277c(), 0L, null, 0.0f, C76975c.m241308e(-124543273, true, new Function2<InterfaceC3048a, Integer, Unit>() { // from class: com.expedia.bookings.launch.referral.landing.LandingFriendPageComposableKt.LandingFriendPageComposable.1

                /* compiled from: LandingFriendPageComposable.kt */
                @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
                /* renamed from: com.expedia.bookings.launch.referral.landing.LandingFriendPageComposableKt$LandingFriendPageComposable$1$WhenMappings */
                public /* synthetic */ class WhenMappings {
                    public static final /* synthetic */ int[] $EnumSwitchMapping$0;

                    static {
                        int[] iArr = new int[Page.values().length];
                        try {
                            iArr[Page.LOADING.ordinal()] = 1;
                        } catch (NoSuchFieldError unused) {
                        }
                        try {
                            iArr[Page.NETWORK_ERROR.ordinal()] = 2;
                        } catch (NoSuchFieldError unused2) {
                        }
                        try {
                            iArr[Page.API_ERROR.ordinal()] = 3;
                        } catch (NoSuchFieldError unused3) {
                        }
                        try {
                            iArr[Page.FRIEND_LANDING.ordinal()] = 4;
                        } catch (NoSuchFieldError unused4) {
                        }
                        try {
                            iArr[Page.CONFIRMATION_PAGE.ordinal()] = 5;
                        } catch (NoSuchFieldError unused5) {
                        }
                        try {
                            iArr[Page.INVALID_POS_ERROR.ordinal()] = 6;
                        } catch (NoSuchFieldError unused6) {
                        }
                        try {
                            iArr[Page.EXISTING_USERS_ONLY_ERROR.ordinal()] = 7;
                        } catch (NoSuchFieldError unused7) {
                        }
                        $EnumSwitchMapping$0 = iArr;
                    }
                }

                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a2, Integer num) throws Resources.NotFoundException {
                    invoke(interfaceC3048a2, num.intValue());
                    return Unit.f159932a;
                }

                public final void invoke(InterfaceC3048a interfaceC3048a2, int i16) throws Resources.NotFoundException {
                    if ((i16 & 3) == 2 && interfaceC3048a2.mo12229d()) {
                        interfaceC3048a2.mo12256p();
                        return;
                    }
                    if (C3049b.m12463J()) {
                        C3049b.m12472S(-124543273, i16, -1, "com.expedia.bookings.launch.referral.landing.LandingFriendPageComposable.<anonymous> (LandingFriendPageComposable.kt:69)");
                    }
                    Modifier modifierM7571f = C2043r1.m7571f(Modifier.INSTANCE, 0.0f, 1, null);
                    InterfaceC3070c.b bVarM12804g = InterfaceC3070c.INSTANCE.m12804g();
                    LandingFriendViewModel landingFriendViewModel = vm4;
                    Page page2 = page;
                    InterfaceC3321k0 interfaceC3321k0M7539a = C2036p.m7539a(C2008g.f10113a.m7427h(), bVarM12804g, interfaceC3048a2, 48);
                    int iM167445a = C53447i.m167445a(interfaceC3048a2, 0);
                    InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048a2.mo12239i();
                    Modifier modifierM12883f = C3093f.m12883f(interfaceC3048a2, modifierM7571f);
                    InterfaceC3377c.Companion aVar = InterfaceC3377c.INSTANCE;
                    Function0<InterfaceC3377c> function0M14357a = aVar.m14357a();
                    if (interfaceC3048a2.mo12178E() == null) {
                        C53447i.m167447c();
                    }
                    interfaceC3048a2.mo12250n();
                    if (interfaceC3048a2.getInserting()) {
                        interfaceC3048a2.mo12213V(function0M14357a);
                    } else {
                        interfaceC3048a2.mo12241j();
                    }
                    InterfaceC3048a interfaceC3048aM167455a = C53451i3.m167455a(interfaceC3048a2);
                    C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7539a, aVar.m14361e());
                    C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, aVar.m14363g());
                    Function2<InterfaceC3377c, Integer, Unit> function2M14358b = aVar.m14358b();
                    if (interfaceC3048aM167455a.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
                        interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
                        interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
                    }
                    C53451i3.m167457c(interfaceC3048aM167455a, modifierM12883f, aVar.m14362f());
                    C2044s c2044s = C2044s.f10280a;
                    LandingFriendPageComposableKt.ToolBarLandingPageComposable(landingFriendViewModel, interfaceC3048a2, 0);
                    switch (WhenMappings.$EnumSwitchMapping$0[page2.ordinal()]) {
                        case 1:
                            interfaceC3048a2.mo12271u(-1552424500);
                            LandingFriendPageComposableKt.LoadingPageComposable(landingFriendViewModel, interfaceC3048a2, 0);
                            interfaceC3048a2.mo12262r();
                            break;
                        case 2:
                            interfaceC3048a2.mo12271u(-1552321177);
                            LandingFriendPageComposableKt.ErrorNetworkDialogComposable(interfaceC3048a2, 0);
                            interfaceC3048a2.mo12262r();
                            break;
                        case 3:
                            interfaceC3048a2.mo12271u(-1552217141);
                            LandingFriendPageComposableKt.TechnicalErrorComposable(interfaceC3048a2, 0);
                            interfaceC3048a2.mo12262r();
                            break;
                        case 4:
                            interfaceC3048a2.mo12271u(-1552111803);
                            LandingFriendPageComposableKt.LandingPageContentComposable(landingFriendViewModel, interfaceC3048a2, 0);
                            interfaceC3048a2.mo12262r();
                            break;
                        case 5:
                            interfaceC3048a2.mo12271u(-1551997568);
                            LandingFriendPageComposableKt.ConfirmationPageContentComposable(landingFriendViewModel, interfaceC3048a2, 0);
                            interfaceC3048a2.mo12262r();
                            break;
                        case 6:
                            interfaceC3048a2.mo12271u(-1551878559);
                            LandingFriendPageComposableKt.InvalidPOSErrorContentComposable(landingFriendViewModel, interfaceC3048a2, 0);
                            interfaceC3048a2.mo12262r();
                            break;
                        case 7:
                            interfaceC3048a2.mo12271u(-1551752358);
                            LandingFriendPageComposableKt.ExistingUsersOnlyErrorContentComposable(landingFriendViewModel, interfaceC3048a2, 0);
                            interfaceC3048a2.mo12262r();
                            break;
                        default:
                            interfaceC3048a2.mo12271u(-327173591);
                            interfaceC3048a2.mo12262r();
                            throw new NoWhenBranchMatchedException();
                    }
                    interfaceC3048a2.mo12244l();
                    if (C3049b.m12463J()) {
                        C3049b.m12471R();
                    }
                }
            }, interfaceC3048aMo12172C, 54), interfaceC3048aMo12172C, 1572864, 59);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: com.expedia.bookings.launch.referral.landing.l
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return LandingFriendPageComposableKt.LandingFriendPageComposable$lambda$0(vm4, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit LandingFriendPageComposable$lambda$0(LandingFriendViewModel landingFriendViewModel, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        LandingFriendPageComposable(landingFriendViewModel, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    public static final void LandingPageContentComposable(@NotNull final LandingFriendViewModel vm4, InterfaceC3048a interfaceC3048a, final int i14) throws Resources.NotFoundException {
        int i15;
        Modifier.Companion companion;
        DefaultConstructorMarker defaultConstructorMarker;
        int i16;
        final Context context;
        Intrinsics.checkNotNullParameter(vm4, "vm");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(438643464);
        if ((i14 & 6) == 0) {
            i15 = ((i14 & 8) == 0 ? interfaceC3048aMo12172C.mo12268t(vm4) : interfaceC3048aMo12172C.mo12203Q(vm4) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i15 & 3) == 2 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(438643464, i15, -1, "com.expedia.bookings.launch.referral.landing.LandingPageContentComposable (LandingFriendPageComposable.kt:119)");
            }
            InterfaceC53426d3 interfaceC53426d3M167614a = C53493s2.m167614a(vm4.getStringsPage(), C41077t.m123590j(), null, interfaceC3048aMo12172C, 48, 2);
            Context context2 = (Context) interfaceC3048aMo12172C.mo12231e(AndroidCompositionLocals_androidKt.m14820g());
            Modifier.Companion companion2 = Modifier.INSTANCE;
            int i17 = 0;
            Modifier modifierM6667f = ScrollKt.m6667f(C1998d1.m7352o(companion2, C71327f.m223050a(C18515R.dimen.spacing__6x, interfaceC3048aMo12172C, 0), 0.0f, C71327f.m223050a(C18515R.dimen.spacing__6x, interfaceC3048aMo12172C, 0), 0.0f, 10, null), ScrollKt.m6664c(0, interfaceC3048aMo12172C, 0, 1), false, null, false, 14, null);
            C2008g.m mVarM7427h = C2008g.f10113a.m7427h();
            InterfaceC3070c.Companion companion3 = InterfaceC3070c.INSTANCE;
            InterfaceC3321k0 interfaceC3321k0M7539a = C2036p.m7539a(mVarM7427h, companion3.m12808k(), interfaceC3048aMo12172C, 0);
            int iM167445a = C53447i.m167445a(interfaceC3048aMo12172C, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048aMo12172C.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048aMo12172C, modifierM6667f);
            InterfaceC3377c.Companion aVar = InterfaceC3377c.INSTANCE;
            Function0<InterfaceC3377c> function0M14357a = aVar.m14357a();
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
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7539a, aVar.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, aVar.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b = aVar.m14358b();
            if (interfaceC3048aM167455a.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
                interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
                interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
            }
            C53451i3.m167457c(interfaceC3048aM167455a, modifierM12883f, aVar.m14362f());
            float f14 = 90;
            int i18 = i15;
            C18399a0.m45666b(new AbstractC62206h.Local(C9869R.drawable.ic_referral_card_image, false, 2, null), C1998d1.m7352o(C2044s.f10280a.mo7548c(companion2, companion3.m12804g()), C42759h.m134762p(f14), C71327f.m223050a(C18515R.dimen.spacing__8x, interfaceC3048aMo12172C, 0), C42759h.m134762p(f14), 0.0f, 8, null), "", null, null, null, null, 0, false, null, null, null, null, interfaceC3048aMo12172C, 384, 0, 8184);
            Integer num = (Integer) ((Map) interfaceC53426d3M167614a.getValue()).get(IdentifiersLandingPage.HEADING_TEMPLATE);
            interfaceC3048aMo12172C.mo12271u(-502029724);
            if (num == null) {
                companion = companion2;
            } else {
                companion = companion2;
                C18465v0.m46468a(C71330i.m223058c(num.intValue(), new Object[]{C71330i.m223057b(C9869R.string.brand_name, interfaceC3048aMo12172C, 0), vm4.getCouponDiscount()}, interfaceC3048aMo12172C, 0), styleHeading, C1998d1.m7352o(companion, 0.0f, C71327f.m223050a(C18515R.dimen.spacing__3x, interfaceC3048aMo12172C, 0), 0.0f, 0.0f, 13, null), 0, 0, null, interfaceC3048aMo12172C, AbstractC52073a.f.f208130f << 3, 56);
                Unit unit = Unit.f159932a;
            }
            interfaceC3048aMo12172C.mo12262r();
            C18465v0.m46468a(C71330i.m223057b(C9869R.string.how_it_works, interfaceC3048aMo12172C, 0), styleSubHeading1, C1998d1.m7352o(companion, 0.0f, C71327f.m223050a(C18515R.dimen.spacing__2x, interfaceC3048aMo12172C, 0), 0.0f, 0.0f, 13, null), 0, 0, null, interfaceC3048aMo12172C, AbstractC52073a.e.f208129f << 3, 56);
            String strM223058c = C71330i.m223058c(C9869R.string.lrf_create_a_free_account_heading_TEMPLATE, new Object[]{C71330i.m223057b(C9869R.string.brand_name, interfaceC3048aMo12172C, 0)}, interfaceC3048aMo12172C, 0);
            AbstractC52073a.d dVar = styleSubHeading2;
            Modifier modifierM15206a = C3519q2.m15206a(C1998d1.m7352o(companion, 0.0f, C71327f.m223050a(C18515R.dimen.sizing__four_and_half, interfaceC3048aMo12172C, 0), 0.0f, 0.0f, 13, null), IdentifiersLandingPage.TEST_TAG_LF);
            int i19 = AbstractC52073a.d.f208128f;
            C18465v0.m46468a(strM223058c, dVar, modifierM15206a, 0, 0, null, interfaceC3048aMo12172C, i19 << 3, 56);
            String strM223057b = C71330i.m223057b(C9869R.string.lrf_browse_the_hotel, interfaceC3048aMo12172C, 0);
            AbstractC52073a.c cVar = styleTxt;
            Modifier modifierM7352o = C1998d1.m7352o(companion, 0.0f, C71327f.m223050a(C18515R.dimen.spacing__2x, interfaceC3048aMo12172C, 0), 0.0f, 0.0f, 13, null);
            int i24 = AbstractC52073a.c.f208127f;
            C18465v0.m46468a(strM223057b, cVar, modifierM7352o, 0, 0, null, interfaceC3048aMo12172C, i24 << 3, 56);
            Integer num2 = (Integer) ((Map) interfaceC53426d3M167614a.getValue()).get(IdentifiersLandingPage.GET_YOUR_CODE_HEADING);
            interfaceC3048aMo12172C.mo12271u(-501986750);
            if (num2 != null) {
                C18465v0.m46468a(C71330i.m223058c(num2.intValue(), new Object[]{vm4.getCouponDiscount()}, interfaceC3048aMo12172C, 0), dVar, C1998d1.m7352o(companion, 0.0f, C71327f.m223050a(C18515R.dimen.sizing__four_and_half, interfaceC3048aMo12172C, 0), 0.0f, 0.0f, 13, null), 0, 0, null, interfaceC3048aMo12172C, i19 << 3, 56);
                Unit unit2 = Unit.f159932a;
            }
            interfaceC3048aMo12172C.mo12262r();
            Integer num3 = (Integer) ((Map) interfaceC53426d3M167614a.getValue()).get(IdentifiersLandingPage.WE_PUT_YOUR_CODE_TXT);
            interfaceC3048aMo12172C.mo12271u(-501974928);
            if (num3 != null) {
                C18465v0.m46468a(C71330i.m223058c(num3.intValue(), new Object[]{vm4.getCouponDiscount()}, interfaceC3048aMo12172C, 0), cVar, C1998d1.m7352o(companion, 0.0f, C71327f.m223050a(C18515R.dimen.spacing__2x, interfaceC3048aMo12172C, 0), 0.0f, 0.0f, 13, null), 0, 0, null, interfaceC3048aMo12172C, i24 << 3, 56);
                Unit unit3 = Unit.f159932a;
            }
            interfaceC3048aMo12172C.mo12262r();
            C18465v0.m46468a(C71330i.m223058c(C9869R.string.lrf_book_with_brand_name_app_TEMPLATE, new Object[]{C71330i.m223057b(C9869R.string.brand_name, interfaceC3048aMo12172C, 0)}, interfaceC3048aMo12172C, 0), dVar, C1998d1.m7352o(companion, 0.0f, C71327f.m223050a(C18515R.dimen.sizing__four_and_half, interfaceC3048aMo12172C, 0), 0.0f, 0.0f, 13, null), 0, 0, null, interfaceC3048aMo12172C, i19 << 3, 56);
            Integer num4 = (Integer) ((Map) interfaceC53426d3M167614a.getValue()).get(IdentifiersLandingPage.USE_YOUR_CODE_TXT);
            interfaceC3048aMo12172C.mo12271u(-501952336);
            if (num4 != null) {
                C18465v0.m46468a(C71330i.m223058c(num4.intValue(), new Object[]{vm4.getCouponDiscount()}, interfaceC3048aMo12172C, 0), cVar, C1998d1.m7352o(companion, 0.0f, C71327f.m223050a(C18515R.dimen.spacing__2x, interfaceC3048aMo12172C, 0), 0.0f, 0.0f, 13, null), 0, 0, null, interfaceC3048aMo12172C, i24 << 3, 56);
                Unit unit4 = Unit.f159932a;
            }
            interfaceC3048aMo12172C.mo12262r();
            Integer num5 = (Integer) ((Map) interfaceC53426d3M167614a.getValue()).get(IdentifiersLandingPage.NEW_MEMBERS_ONLY);
            interfaceC3048aMo12172C.mo12271u(-501940512);
            if (num5 == null) {
                context = context2;
                defaultConstructorMarker = null;
                i16 = 4;
            } else {
                int iIntValue = num5.intValue();
                interfaceC3048aMo12172C.mo12271u(-501939401);
                defaultConstructorMarker = null;
                C81400d.a aVar2 = new C81400d.a(i17, 1, defaultConstructorMarker);
                interfaceC3048aMo12172C.mo12271u(-501938399);
                C18516a c18516a = C18516a.f60310a;
                int i25 = C18516a.f60311b;
                int iM257456o = aVar2.m257456o(new SpanStyle(c18516a.m46993Jo(interfaceC3048aMo12172C, i25), 0L, null, null, null, null, null, 0L, null, null, null, 0L, null, null, null, null, 65534, null));
                try {
                    aVar2.m257448g(C71330i.m223058c(iIntValue, new Object[]{C71330i.m223057b(C9869R.string.brand_name, interfaceC3048aMo12172C, 0), vm4.getMinimumSpent()}, interfaceC3048aMo12172C, 0) + " ");
                    Unit unit5 = Unit.f159932a;
                    aVar2.m257453l(iM257456o);
                    interfaceC3048aMo12172C.mo12262r();
                    interfaceC3048aMo12172C.mo12271u(-501926519);
                    iM257456o = aVar2.m257456o(new SpanStyle(c18516a.m46785Bo(interfaceC3048aMo12172C, i25), 0L, null, null, null, null, null, 0L, null, null, null, 0L, null, null, null, null, 65534, null));
                    try {
                        aVar2.m257448g(C71330i.m223057b(C9869R.string.lrf_terms_and_conditions_apply, interfaceC3048aMo12172C, 0));
                        aVar2.m257453l(iM257456o);
                        interfaceC3048aMo12172C.mo12262r();
                        C81400d c81400dM257458q = aVar2.m257458q();
                        interfaceC3048aMo12172C.mo12262r();
                        AbstractC52073a.b bVar = styleLink;
                        Modifier modifierM7352o2 = C1998d1.m7352o(companion, 0.0f, C71327f.m223050a(C18515R.dimen.spacing__2x, interfaceC3048aMo12172C, 0), 0.0f, 0.0f, 13, null);
                        interfaceC3048aMo12172C.mo12271u(-949020094);
                        i16 = 4;
                        context = context2;
                        boolean zMo12203Q = ((i18 & 14) == 4 || ((i18 & 8) != 0 && interfaceC3048aMo12172C.mo12203Q(vm4))) | interfaceC3048aMo12172C.mo12203Q(context);
                        Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
                        if (zMo12203Q || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                            objMo12199O = new Function0() { // from class: com.expedia.bookings.launch.referral.landing.c
                                @Override // kotlin.jvm.functions.Function0
                                public final Object invoke() {
                                    return LandingFriendPageComposableKt.m41341x4d62c7d0(vm4, context);
                                }
                            };
                            interfaceC3048aMo12172C.mo12187I(objMo12199O);
                        }
                        interfaceC3048aMo12172C.mo12262r();
                        C18465v0.m46469b(c81400dM257458q, bVar, C2258n.m8471d(modifierM7352o2, false, null, null, (Function0) objMo12199O, 7, null), 0, 0, null, interfaceC3048aMo12172C, AbstractC52073a.b.f208126f << 3, 56);
                    } finally {
                    }
                } finally {
                }
            }
            interfaceC3048aMo12172C.mo12262r();
            EGDSButtonAttributes eGDSButtonAttributes = new EGDSButtonAttributes(new AbstractC82441k.Primary(EnumC82438h.f340254h), null, C71330i.m223057b(C9869R.string.lrf_get_started_login_btn, interfaceC3048aMo12172C, 0), false, false, false, null, 122, null);
            interfaceC3048aMo12172C.mo12271u(-501902157);
            boolean zMo12203Q2 = interfaceC3048aMo12172C.mo12203Q(context) | ((i18 & 14) == i16 || ((i18 & 8) != 0 && interfaceC3048aMo12172C.mo12203Q(vm4)));
            Object objMo12199O2 = interfaceC3048aMo12172C.mo12199O();
            if (zMo12203Q2 || objMo12199O2 == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O2 = new Function0() { // from class: com.expedia.bookings.launch.referral.landing.d
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return LandingFriendPageComposableKt.LandingPageContentComposable$lambda$17$lambda$16$lambda$15(vm4, context);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O2);
            }
            interfaceC3048aMo12172C.mo12262r();
            EGDSButtonKt.m45617f(eGDSButtonAttributes, (Function0) objMo12199O2, C1998d1.m7352o(C2043r1.m7573h(companion, 0.0f, 1, defaultConstructorMarker), 0.0f, C71327f.m223050a(C18515R.dimen.spacing__8x, interfaceC3048aMo12172C, 0), 0.0f, 0.0f, 13, null), null, interfaceC3048aMo12172C, 0, 8);
            interfaceC3048aMo12172C = interfaceC3048aMo12172C;
            interfaceC3048aMo12172C.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: com.expedia.bookings.launch.referral.landing.e
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return LandingFriendPageComposableKt.LandingPageContentComposable$lambda$18(vm4, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: LandingPageContentComposable$lambda$17$lambda$14$lambda$13$lambda$12 */
    public static final Unit m41341x4d62c7d0(LandingFriendViewModel landingFriendViewModel, Context context) {
        landingFriendViewModel.openTnCInBrowser(new Function0() { // from class: com.expedia.bookings.launch.referral.landing.a
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return Unit.f159932a;
            }
        }, context);
        return Unit.f159932a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit LandingPageContentComposable$lambda$17$lambda$16$lambda$15(LandingFriendViewModel landingFriendViewModel, Context context) {
        landingFriendViewModel.signInLauncher(context);
        return Unit.f159932a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit LandingPageContentComposable$lambda$18(LandingFriendViewModel landingFriendViewModel, int i14, InterfaceC3048a interfaceC3048a, int i15) throws Resources.NotFoundException {
        LandingPageContentComposable(landingFriendViewModel, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    public static final void LoadingPageComposable(@NotNull final LandingFriendViewModel vm4, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        Intrinsics.checkNotNullParameter(vm4, "vm");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(1521524364);
        if ((i14 & 6) == 0) {
            i15 = ((i14 & 8) == 0 ? interfaceC3048aMo12172C.mo12268t(vm4) : interfaceC3048aMo12172C.mo12203Q(vm4) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i15 & 3) == 2 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(1521524364, i15, -1, "com.expedia.bookings.launch.referral.landing.LoadingPageComposable (LandingFriendPageComposable.kt:342)");
            }
            InterfaceC3070c.b bVarM12804g = InterfaceC3070c.INSTANCE.m12804g();
            C2008g.f fVarM7421b = C2008g.f10113a.m7421b();
            Modifier.Companion companion = Modifier.INSTANCE;
            Modifier modifierM7571f = C2043r1.m7571f(companion, 0.0f, 1, null);
            InterfaceC3321k0 interfaceC3321k0M7539a = C2036p.m7539a(fVarM7421b, bVarM12804g, interfaceC3048aMo12172C, 54);
            int iM167445a = C53447i.m167445a(interfaceC3048aMo12172C, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048aMo12172C.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048aMo12172C, modifierM7571f);
            InterfaceC3377c.Companion aVar = InterfaceC3377c.INSTANCE;
            Function0<InterfaceC3377c> function0M14357a = aVar.m14357a();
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
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7539a, aVar.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, aVar.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b = aVar.m14358b();
            if (interfaceC3048aM167455a.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
                interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
                interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
            }
            C53451i3.m167457c(interfaceC3048aM167455a, modifierM12883f, aVar.m14362f());
            C2044s c2044s = C2044s.f10280a;
            interfaceC3048aMo12172C.mo12271u(291786932);
            if (C53493s2.m167615b(vm4.getPage(), null, interfaceC3048aMo12172C, 0, 1).getValue() == Page.LOADING) {
                C18422e0.m45866b(AbstractC68185j.c.f272777i, C3519q2.m15206a(companion, IdentifiersLandingPage.TEST_TAG_LOADING), null, interfaceC3048aMo12172C, AbstractC68185j.c.f272778j | 48, 4);
            }
            interfaceC3048aMo12172C.mo12262r();
            interfaceC3048aMo12172C.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: com.expedia.bookings.launch.referral.landing.u
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return LandingFriendPageComposableKt.LoadingPageComposable$lambda$28(vm4, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit LoadingPageComposable$lambda$28(LandingFriendViewModel landingFriendViewModel, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        LoadingPageComposable(landingFriendViewModel, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    public static final void TechnicalErrorComposable(InterfaceC3048a interfaceC3048a, final int i14) {
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(1380167521);
        if (i14 == 0 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(1380167521, i14, -1, "com.expedia.bookings.launch.referral.landing.TechnicalErrorComposable (LandingFriendPageComposable.kt:468)");
            }
            Modifier.Companion companion = Modifier.INSTANCE;
            Modifier modifierM7352o = C1998d1.m7352o(companion, C71327f.m223050a(C18515R.dimen.spacing__6x, interfaceC3048aMo12172C, 0), 0.0f, C71327f.m223050a(C18515R.dimen.spacing__6x, interfaceC3048aMo12172C, 0), 0.0f, 10, null);
            InterfaceC3321k0 interfaceC3321k0M7539a = C2036p.m7539a(C2008g.f10113a.m7427h(), InterfaceC3070c.INSTANCE.m12808k(), interfaceC3048aMo12172C, 0);
            int iM167445a = C53447i.m167445a(interfaceC3048aMo12172C, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048aMo12172C.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048aMo12172C, modifierM7352o);
            InterfaceC3377c.Companion aVar = InterfaceC3377c.INSTANCE;
            Function0<InterfaceC3377c> function0M14357a = aVar.m14357a();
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
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7539a, aVar.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, aVar.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b = aVar.m14358b();
            if (interfaceC3048aM167455a.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
                interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
                interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
            }
            C53451i3.m167457c(interfaceC3048aM167455a, modifierM12883f, aVar.m14362f());
            C2044s c2044s = C2044s.f10280a;
            C18465v0.m46468a(C71330i.m223057b(C9869R.string.lrf_something_went_wrong_heading, interfaceC3048aMo12172C, 0), styleHeading, C1998d1.m7352o(companion, 0.0f, C71327f.m223050a(C18515R.dimen.spacing__12x, interfaceC3048aMo12172C, 0), 0.0f, 0.0f, 13, null), 0, 0, null, interfaceC3048aMo12172C, AbstractC52073a.f.f208130f << 3, 56);
            C18465v0.m46468a(C71330i.m223057b(C9869R.string.lrf_it_is_not_you_txt, interfaceC3048aMo12172C, 0), styleTxt, C1998d1.m7352o(companion, 0.0f, C71327f.m223050a(C18515R.dimen.spacing__2x, interfaceC3048aMo12172C, 0), 0.0f, 0.0f, 13, null), 0, 0, null, interfaceC3048aMo12172C, AbstractC52073a.c.f208127f << 3, 56);
            interfaceC3048aMo12172C.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: com.expedia.bookings.launch.referral.landing.b
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return LandingFriendPageComposableKt.TechnicalErrorComposable$lambda$44(i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit TechnicalErrorComposable$lambda$44(int i14, InterfaceC3048a interfaceC3048a, int i15) {
        TechnicalErrorComposable(interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    public static final void ToolBarLandingPageComposable(@NotNull final LandingFriendViewModel vm4, InterfaceC3048a interfaceC3048a, final int i14) throws Resources.NotFoundException {
        int i15;
        Intrinsics.checkNotNullParameter(vm4, "vm");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(1461683568);
        if ((i14 & 6) == 0) {
            i15 = ((i14 & 8) == 0 ? interfaceC3048aMo12172C.mo12268t(vm4) : interfaceC3048aMo12172C.mo12203Q(vm4) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i15 & 3) == 2 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(1461683568, i15, -1, "com.expedia.bookings.launch.referral.landing.ToolBarLandingPageComposable (LandingFriendPageComposable.kt:101)");
            }
            final Context context = (Context) interfaceC3048aMo12172C.mo12231e(AndroidCompositionLocals_androidKt.m14820g());
            EnumC54971t enumC54971t = EnumC54971t.f217476f;
            boolean z14 = false;
            String strM223057b = C71330i.m223057b(C9869R.string.lrf_close_description_btn, interfaceC3048aMo12172C, 0);
            interfaceC3048aMo12172C.mo12271u(1157633444);
            if ((i15 & 14) == 4 || ((i15 & 8) != 0 && interfaceC3048aMo12172C.mo12203Q(vm4))) {
                z14 = true;
            }
            boolean zMo12203Q = interfaceC3048aMo12172C.mo12203Q(context) | z14;
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            if (zMo12203Q || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new Function0() { // from class: com.expedia.bookings.launch.referral.landing.s
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return LandingFriendPageComposableKt.ToolBarLandingPageComposable$lambda$2$lambda$1(vm4, context);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            interfaceC3048aMo12172C.mo12262r();
            C29275d.m87111b(new EGDSToolBarAttributes(EnumC54975x.f217497f, new EGDSToolBarNavigationItem(enumC54971t, null, false, strM223057b, (Function0) objMo12199O, 6, null), null, null, 12, null), null, null, interfaceC3048aMo12172C, 0, 6);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: com.expedia.bookings.launch.referral.landing.t
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return LandingFriendPageComposableKt.ToolBarLandingPageComposable$lambda$3(vm4, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ToolBarLandingPageComposable$lambda$2$lambda$1(LandingFriendViewModel landingFriendViewModel, Context context) {
        landingFriendViewModel.goToHomeScreen(context);
        return Unit.f159932a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ToolBarLandingPageComposable$lambda$3(LandingFriendViewModel landingFriendViewModel, int i14, InterfaceC3048a interfaceC3048a, int i15) throws Resources.NotFoundException {
        ToolBarLandingPageComposable(landingFriendViewModel, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    @NotNull
    public static final AbstractC52073a.f getStyleHeading() {
        return styleHeading;
    }

    @NotNull
    public static final AbstractC52073a.b getStyleLink() {
        return styleLink;
    }

    @NotNull
    public static final AbstractC52073a.e getStyleSubHeading1() {
        return styleSubHeading1;
    }

    @NotNull
    public static final AbstractC52073a.d getStyleSubHeading2() {
        return styleSubHeading2;
    }

    @NotNull
    public static final AbstractC52073a.c getStyleSubHeading3() {
        return styleSubHeading3;
    }

    @NotNull
    public static final AbstractC52073a.c getStyleTxt() {
        return styleTxt;
    }
}
