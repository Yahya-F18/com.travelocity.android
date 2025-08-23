package qx1;

import androidx.compose.foundation.FocusableKt;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.C1998d1;
import androidx.compose.foundation.layout.C2024l;
import androidx.compose.foundation.layout.C2043r1;
import androidx.compose.foundation.layout.C2049t1;
import androidx.compose.p019ui.C3093f;
import androidx.compose.p019ui.InterfaceC3070c;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.focus.C3143y;
import androidx.compose.p019ui.focus.C3144z;
import androidx.compose.p019ui.focus.InterfaceC3127m;
import androidx.compose.p019ui.layout.InterfaceC3321k0;
import androidx.compose.p019ui.node.InterfaceC3377c;
import androidx.compose.p019ui.platform.C3448c1;
import androidx.compose.p019ui.platform.C3519q2;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.expediagroup.egds.components.core.composables.C18424f;
import com.expediagroup.egds.components.core.composables.EGDSButtonKt;
import com.expediagroup.egds.tokens.C18518c;
import du3.C23268a;
import gb3.C29275d;
import io.ably.lib.transport.Defaults;
import kotlin.C53447i;
import kotlin.C53451i3;
import kotlin.C53512x1;
import kotlin.C90423g0;
import kotlin.InterfaceC53426d3;
import kotlin.InterfaceC53449i1;
import kotlin.InterfaceC53450i2;
import kotlin.InterfaceC53486r;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import nd3.EGDSToolBarAttributes;
import nd3.EGDSToolBarNavigationItem;
import nd3.EGDSToolBarTitleItem;
import nd3.EnumC54971t;
import nd3.EnumC54975x;
import org.jetbrains.annotations.NotNull;
import q10.EGDSBasicTravelerSelectorFragment;
import q10.EGDSTravelerChildrenFragment;
import q10.EGDSTravelerInfantFragment;
import q10.EGDSTravelerStepInputFragment;
import rx1.C66723h;
import rx1.C66728m;
import sb3.EGDSErrorSummaryAttributes;
import sx1.DealsTravelerSelectionCallback;
import sx1.ValidationCallback;
import tx1.C74373a;
import xb3.AbstractC82441k;
import xb3.EnumC82438h;
import xv3.InterfaceC84103o0;

/* compiled from: DealsTravelerSelector.kt */
@Metadata(m122959d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\u001aW\u0010\t\u001a\u00020\u00062\u0006\u0010\u0001\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0004\u001a\u00020\u00022\u0012\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00060\u00052\u0016\b\u0002\u0010\b\u001a\u0010\u0012\u0006\u0012\u0004\u0018\u00010\u0000\u0012\u0004\u0012\u00020\u00060\u0005H\u0001¢\u0006\u0004\b\t\u0010\n\u001a+\u0010\r\u001a\u00020\u00062\u0006\u0010\f\u001a\u00020\u000b2\u0012\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00060\u0005H\u0003¢\u0006\u0004\b\r\u0010\u000e\u001a+\u0010\u000f\u001a\u00020\u00062\u0006\u0010\f\u001a\u00020\u000b2\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0004\u001a\u00020\u0002H\u0003¢\u0006\u0004\b\u000f\u0010\u0010\u001a5\u0010\u0015\u001a\u00020\u00062\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u0003\u001a\u00020\u00022\f\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00020\u0013H\u0003¢\u0006\u0004\b\u0015\u0010\u0016\u001a5\u0010\u0017\u001a\u00020\u00062\u0006\u0010\u0001\u001a\u00020\u00002\u0014\u0010\b\u001a\u0010\u0012\u0006\u0012\u0004\u0018\u00010\u0000\u0012\u0004\u0012\u00020\u00060\u00052\u0006\u0010\f\u001a\u00020\u000bH\u0003¢\u0006\u0004\b\u0017\u0010\u0018\u001a\u001f\u0010\u001b\u001a\u00020\u00062\u0006\u0010\u001a\u001a\u00020\u00192\u0006\u0010\f\u001a\u00020\u000bH\u0007¢\u0006\u0004\b\u001b\u0010\u001c¨\u0006\u001f²\u0006\f\u0010\u0012\u001a\u00020\u00118\nX\u008a\u0084\u0002²\u0006\f\u0010\u001e\u001a\u00020\u001d8\nX\u008a\u0084\u0002"}, m122960d2 = {"Lq10/i;", "basicTravelerSelector", "", "checkMaxTraveler", "showErrorForMaxTraveler", "Lkotlin/Function1;", "", "onDoneClick", "onCloseClick", "s", "(Lq10/i;ZZLkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;II)V", "Ltx1/a;", "viewModel", "D", "(Ltx1/a;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;I)V", "n", "(Ltx1/a;ZZLandroidx/compose/runtime/a;II)V", "Lsx1/a;", "basicData", "Ln0/i1;", "maxEnabled", Defaults.ABLY_VERSION_PARAM, "(Lsx1/a;Ltx1/a;ZLn0/i1;Landroidx/compose/runtime/a;I)V", "A", "(Lq10/i;Lkotlin/jvm/functions/Function1;Ltx1/a;Landroidx/compose/runtime/a;I)V", "", "heading", "G", "(Ljava/lang/String;Ltx1/a;Landroidx/compose/runtime/a;I)V", "Lsx1/b;", "validationCallback", "deal-discovery_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: qx1.p */
/* loaded from: classes18.dex */
public final class C63358p {

    /* compiled from: DealsTravelerSelector.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.dealdiscovery.searchForm.presentation.fields.traveler.DealsTravelerSelectorKt$PopulateErrorSummaryForDealsTravelerSelector$1$1", m123675f = "DealsTravelerSelector.kt", m123676l = {}, m123677m = "invokeSuspend")
    /* renamed from: qx1.p$a */
    public static final class a extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f252568d;

        /* renamed from: e */
        public final /* synthetic */ C74373a f252569e;

        /* renamed from: f */
        public final /* synthetic */ InterfaceC3127m f252570f;

        /* renamed from: g */
        public final /* synthetic */ C3143y f252571g;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(C74373a c74373a, InterfaceC3127m interfaceC3127m, C3143y c3143y, Continuation<? super a> continuation) {
            super(2, continuation);
            this.f252569e = c74373a;
            this.f252570f = interfaceC3127m;
            this.f252571g = c3143y;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new a(this.f252569e, this.f252570f, this.f252571g, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            C23268a.m68194g();
            if (this.f252568d != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m122984b(obj);
            if (this.f252569e.m234372C3()) {
                InterfaceC3127m.m13023e(this.f252570f, false, 1, null);
                this.f252571g.m13095g();
                this.f252569e.m234387S3();
            }
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((a) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* renamed from: A */
    public static final void m197005A(final EGDSBasicTravelerSelectorFragment eGDSBasicTravelerSelectorFragment, final Function1<? super EGDSBasicTravelerSelectorFragment, Unit> function1, final C74373a c74373a, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(464653595);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12268t(eGDSBasicTravelerSelectorFragment) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(function1) ? 32 : 16;
        }
        if ((i14 & 384) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(c74373a) ? 256 : 128;
        }
        if ((i15 & 147) == 146 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(464653595, i15, -1, "com.eg.shareduicomponents.dealdiscovery.searchForm.presentation.fields.traveler.DealsTravelerSelectorToolBar (DealsTravelerSelector.kt:218)");
            }
            EnumC54975x enumC54975x = EnumC54975x.f217496e;
            EGDSToolBarTitleItem eGDSToolBarTitleItem = new EGDSToolBarTitleItem(eGDSBasicTravelerSelectorFragment.getTitle(), null, null, 6, null);
            EnumC54971t enumC54971t = EnumC54971t.f217476f;
            String accessibility = eGDSBasicTravelerSelectorFragment.getCloseButton().getEgdsButton().getAccessibility();
            if (accessibility == null) {
                accessibility = "";
            }
            String str = accessibility;
            interfaceC3048aMo12172C.mo12271u(-1120646504);
            boolean zMo12203Q = interfaceC3048aMo12172C.mo12203Q(c74373a) | ((i15 & 112) == 32);
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            if (zMo12203Q || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new Function0() { // from class: qx1.h
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return C63358p.m197006B(c74373a, function1);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            interfaceC3048aMo12172C.mo12262r();
            C29275d.m87111b(new EGDSToolBarAttributes(enumC54975x, new EGDSToolBarNavigationItem(enumC54971t, null, false, str, (Function0) objMo12199O, 6, null), eGDSToolBarTitleItem, null, 8, null), C3519q2.m15206a(Modifier.INSTANCE, "DealsTravelerSelectorToolBar"), null, interfaceC3048aMo12172C, 48, 4);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: qx1.i
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C63358p.m197007C(eGDSBasicTravelerSelectorFragment, function1, c74373a, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: B */
    public static final Unit m197006B(C74373a c74373a, Function1 function1) {
        c74373a.m234401r3();
        if (c74373a.m234403t3()) {
            function1.invoke(c74373a.m234405v3());
        } else {
            c74373a.m234392X3();
        }
        return Unit.f159932a;
    }

    /* renamed from: C */
    public static final Unit m197007C(EGDSBasicTravelerSelectorFragment eGDSBasicTravelerSelectorFragment, Function1 function1, C74373a c74373a, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m197005A(eGDSBasicTravelerSelectorFragment, function1, c74373a, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: D */
    public static final void m197008D(final C74373a c74373a, final Function1<? super EGDSBasicTravelerSelectorFragment, Unit> function1, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-1476570318);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(c74373a) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(function1) ? 32 : 16;
        }
        if ((i15 & 19) == 18 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1476570318, i15, -1, "com.eg.shareduicomponents.dealdiscovery.searchForm.presentation.fields.traveler.PopulateDoneButton (DealsTravelerSelector.kt:95)");
            }
            Modifier.Companion companion = Modifier.INSTANCE;
            Modifier modifierM7573h = C2043r1.m7573h(companion, 0.0f, 1, null);
            InterfaceC3070c.Companion companion2 = InterfaceC3070c.INSTANCE;
            InterfaceC3321k0 interfaceC3321k0M7207h = BoxKt.m7207h(companion2.m12812o(), false);
            int iM167445a = C53447i.m167445a(interfaceC3048aMo12172C, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048aMo12172C.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048aMo12172C, modifierM7573h);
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
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7207h, companion3.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, companion3.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b = companion3.m14358b();
            if (interfaceC3048aM167455a.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
                interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
                interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
            }
            C53451i3.m167457c(interfaceC3048aM167455a, modifierM12883f, companion3.m14362f());
            C2024l c2024l = C2024l.f10204a;
            int i16 = i15;
            AbstractC82441k.Primary primary = new AbstractC82441k.Primary(EnumC82438h.f340254h);
            String strM234370A3 = c74373a.m234370A3();
            C18518c c18518c = C18518c.f60317a;
            int i17 = C18518c.f60318b;
            Modifier modifierM15206a = C3519q2.m15206a(C2043r1.m7573h(c2024l.mo7508d(C1998d1.m7351n(companion, c18518c.m48112A5(interfaceC3048aMo12172C, i17), c18518c.m48120B5(interfaceC3048aMo12172C, i17), c18518c.m48112A5(interfaceC3048aMo12172C, i17), c18518c.m48120B5(interfaceC3048aMo12172C, i17)), companion2.m12799b()), 0.0f, 1, null), "DealsTravelerSelectorDoneButton");
            interfaceC3048aMo12172C.mo12271u(-1626276322);
            boolean zMo12203Q = interfaceC3048aMo12172C.mo12203Q(c74373a) | ((i16 & 112) == 32);
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            if (zMo12203Q || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new Function0() { // from class: qx1.l
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return C63358p.m197009E(c74373a, function1);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            interfaceC3048aMo12172C.mo12262r();
            EGDSButtonKt.m45618g(primary, (Function0) objMo12199O, modifierM15206a, null, strM234370A3, null, false, false, false, null, interfaceC3048aMo12172C, 6, 1000);
            interfaceC3048aMo12172C.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: qx1.m
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C63358p.m197010F(c74373a, function1, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: E */
    public static final Unit m197009E(C74373a c74373a, Function1 function1) {
        c74373a.m234402s3();
        if (c74373a.m234403t3()) {
            function1.invoke(c74373a.m234405v3());
        } else {
            c74373a.m234392X3();
        }
        return Unit.f159932a;
    }

    /* renamed from: F */
    public static final Unit m197010F(C74373a c74373a, Function1 function1, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m197008D(c74373a, function1, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: G */
    public static final void m197011G(@NotNull final String heading, @NotNull final C74373a viewModel, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        Intrinsics.checkNotNullParameter(heading, "heading");
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-818289040);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12268t(heading) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(viewModel) ? 32 : 16;
        }
        if ((i15 & 19) == 18 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-818289040, i15, -1, "com.eg.shareduicomponents.dealdiscovery.searchForm.presentation.fields.traveler.PopulateErrorSummaryForDealsTravelerSelector (DealsTravelerSelector.kt:248)");
            }
            interfaceC3048aMo12172C.mo12271u(273384503);
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            InterfaceC3048a.Companion companion = InterfaceC3048a.INSTANCE;
            if (objMo12199O == companion.m12453a()) {
                objMo12199O = new C3143y();
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            C3143y c3143y = (C3143y) objMo12199O;
            interfaceC3048aMo12172C.mo12262r();
            InterfaceC3127m interfaceC3127m = (InterfaceC3127m) interfaceC3048aMo12172C.mo12231e(C3448c1.m14927h());
            Boolean boolValueOf = Boolean.valueOf(viewModel.m234372C3());
            interfaceC3048aMo12172C.mo12271u(273388734);
            boolean zMo12203Q = interfaceC3048aMo12172C.mo12203Q(viewModel) | interfaceC3048aMo12172C.mo12203Q(interfaceC3127m);
            Object objMo12199O2 = interfaceC3048aMo12172C.mo12199O();
            if (zMo12203Q || objMo12199O2 == companion.m12453a()) {
                objMo12199O2 = new a(viewModel, interfaceC3127m, c3143y, null);
                interfaceC3048aMo12172C.mo12187I(objMo12199O2);
            }
            interfaceC3048aMo12172C.mo12262r();
            C90423g0.m167427g(boolValueOf, (Function2) objMo12199O2, interfaceC3048aMo12172C, 0);
            C18424f.m45871b(new EGDSErrorSummaryAttributes(heading, null, 2, null), FocusableKt.m6657c(C3144z.m13102a(Modifier.INSTANCE, c3143y), false, null, 3, null), interfaceC3048aMo12172C, 0, 0);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: qx1.f
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C63358p.m197012H(heading, viewModel, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: H */
    public static final Unit m197012H(String str, C74373a c74373a, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m197011G(str, c74373a, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* JADX WARN: Removed duplicated region for block: B:101:0x0263  */
    /* JADX WARN: Removed duplicated region for block: B:105:0x026e  */
    /* JADX WARN: Removed duplicated region for block: B:107:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0043  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x0048  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0060  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x006e  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x0071  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x0073  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x0076  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x0079  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x0081  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x0099  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x00b5  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x00ef  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x00fb  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x00ff  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x012c  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x016f  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x0198  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x01b4  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x01b6  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x01dd  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x01e5  */
    /* renamed from: n */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m197026n(final tx1.C74373a r20, boolean r21, boolean r22, androidx.compose.runtime.InterfaceC3048a r23, final int r24, final int r25) {
        /*
            Method dump skipped, instructions count: 636
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: qx1.C63358p.m197026n(tx1.a, boolean, boolean, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: o */
    public static final DealsTravelerSelectionCallback m197027o(InterfaceC53426d3<DealsTravelerSelectionCallback> interfaceC53426d3) {
        return interfaceC53426d3.getValue();
    }

    /* renamed from: p */
    public static final ValidationCallback m197028p(InterfaceC53426d3<ValidationCallback> interfaceC53426d3) {
        return interfaceC53426d3.getValue();
    }

    /* renamed from: q */
    public static final Unit m197029q(C74373a c74373a, boolean z14, EGDSTravelerStepInputFragment adults) {
        Intrinsics.checkNotNullParameter(adults, "adults");
        c74373a.m234393Y3(adults, z14);
        return Unit.f159932a;
    }

    /* renamed from: r */
    public static final Unit m197030r(C74373a c74373a, boolean z14, boolean z15, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m197026n(c74373a, z14, z15, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* JADX WARN: Removed duplicated region for block: B:121:0x02aa  */
    /* JADX WARN: Removed duplicated region for block: B:123:0x02b9  */
    /* JADX WARN: Removed duplicated region for block: B:125:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0050  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x0055  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x006b  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x006e  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x0082  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x0088  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x00a1  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x00b1  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x00b4  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x00b6  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x00ba  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x00bd  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x00e3  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x00f3  */
    /* renamed from: s */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m197031s(@org.jetbrains.annotations.NotNull final q10.EGDSBasicTravelerSelectorFragment r38, boolean r39, boolean r40, @org.jetbrains.annotations.NotNull final kotlin.jvm.functions.Function1<? super q10.EGDSBasicTravelerSelectorFragment, kotlin.Unit> r41, kotlin.jvm.functions.Function1<? super q10.EGDSBasicTravelerSelectorFragment, kotlin.Unit> r42, androidx.compose.runtime.InterfaceC3048a r43, final int r44, final int r45) {
        /*
            Method dump skipped, instructions count: 705
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: qx1.C63358p.m197031s(q10.i, boolean, boolean, kotlin.jvm.functions.Function1, kotlin.jvm.functions.Function1, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: t */
    public static final Unit m197032t(EGDSBasicTravelerSelectorFragment eGDSBasicTravelerSelectorFragment) {
        return Unit.f159932a;
    }

    /* renamed from: u */
    public static final Unit m197033u(EGDSBasicTravelerSelectorFragment eGDSBasicTravelerSelectorFragment, boolean z14, boolean z15, Function1 function1, Function1 function12, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m197031s(eGDSBasicTravelerSelectorFragment, z14, z15, function1, function12, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* renamed from: v */
    public static final void m197034v(DealsTravelerSelectionCallback dealsTravelerSelectionCallback, final C74373a c74373a, final boolean z14, final InterfaceC53449i1<Boolean> interfaceC53449i1, InterfaceC3048a interfaceC3048a, final int i14) {
        final DealsTravelerSelectionCallback dealsTravelerSelectionCallback2;
        int i15;
        int i16;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-542670804);
        if ((i14 & 6) == 0) {
            dealsTravelerSelectionCallback2 = dealsTravelerSelectionCallback;
            i15 = (interfaceC3048aMo12172C.mo12203Q(dealsTravelerSelectionCallback2) ? 4 : 2) | i14;
        } else {
            dealsTravelerSelectionCallback2 = dealsTravelerSelectionCallback;
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(c74373a) ? 32 : 16;
        }
        if ((i14 & 384) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12274v(z14) ? 256 : 128;
        }
        if ((i14 & 3072) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12268t(interfaceC53449i1) ? 2048 : 1024;
        }
        if ((i15 & 1171) == 1170 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-542670804, i15, -1, "com.eg.shareduicomponents.dealdiscovery.searchForm.presentation.fields.traveler.DealsTravelerSelectorChildrenSection (DealsTravelerSelector.kt:180)");
            }
            EGDSTravelerChildrenFragment children = dealsTravelerSelectionCallback2.getChildren();
            interfaceC3048aMo12172C.mo12271u(1702495394);
            if (children != null) {
                boolean zBooleanValue = interfaceC53449i1.getValue().booleanValue();
                interfaceC3048aMo12172C.mo12271u(955056178);
                boolean zMo12203Q = ((i15 & 896) == 256) | interfaceC3048aMo12172C.mo12203Q(c74373a);
                Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
                if (zMo12203Q || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                    objMo12199O = new Function1() { // from class: qx1.n
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return C63358p.m197035w(c74373a, z14, (EGDSTravelerChildrenFragment) obj);
                        }
                    };
                    interfaceC3048aMo12172C.mo12187I(objMo12199O);
                }
                interfaceC3048aMo12172C.mo12262r();
                C66723h.m209350h(children, null, 0, 0, zBooleanValue, (Function1) objMo12199O, interfaceC3048aMo12172C, 0, 14);
                interfaceC3048aMo12172C = interfaceC3048aMo12172C;
                Unit unit = Unit.f159932a;
            }
            interfaceC3048aMo12172C.mo12262r();
            Modifier.Companion companion = Modifier.INSTANCE;
            C18518c c18518c = C18518c.f60317a;
            int i17 = C18518c.f60318b;
            C2049t1.m7612a(C2043r1.m7574i(companion, c18518c.m48112A5(interfaceC3048aMo12172C, i17)), interfaceC3048aMo12172C, 0);
            EGDSTravelerInfantFragment infantsInSeat = dealsTravelerSelectionCallback2.getInfantsInSeat();
            interfaceC3048aMo12172C.mo12271u(1702510297);
            if (infantsInSeat == null) {
                i16 = i17;
            } else {
                interfaceC3048aMo12172C.mo12271u(955071200);
                boolean zMo12203Q2 = interfaceC3048aMo12172C.mo12203Q(c74373a);
                Object objMo12199O2 = interfaceC3048aMo12172C.mo12199O();
                if (zMo12203Q2 || objMo12199O2 == InterfaceC3048a.INSTANCE.m12453a()) {
                    objMo12199O2 = new Function1() { // from class: qx1.o
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return C63358p.m197036x(c74373a, (EGDSTravelerInfantFragment) obj);
                        }
                    };
                    interfaceC3048aMo12172C.mo12187I(objMo12199O2);
                }
                interfaceC3048aMo12172C.mo12262r();
                i16 = i17;
                C66728m.m209361e(infantsInSeat, null, 0, 0, (Function1) objMo12199O2, interfaceC3048aMo12172C, 0, 14);
                Unit unit2 = Unit.f159932a;
            }
            interfaceC3048aMo12172C.mo12262r();
            C2049t1.m7612a(C2043r1.m7574i(companion, c18518c.m48112A5(interfaceC3048aMo12172C, i16)), interfaceC3048aMo12172C, 0);
            EGDSTravelerInfantFragment infantsOnLap = dealsTravelerSelectionCallback2.getInfantsOnLap();
            if (infantsOnLap != null) {
                interfaceC3048aMo12172C.mo12271u(955081821);
                boolean zMo12203Q3 = interfaceC3048aMo12172C.mo12203Q(c74373a);
                Object objMo12199O3 = interfaceC3048aMo12172C.mo12199O();
                if (zMo12203Q3 || objMo12199O3 == InterfaceC3048a.INSTANCE.m12453a()) {
                    objMo12199O3 = new Function1() { // from class: qx1.d
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return C63358p.m197037y(c74373a, (EGDSTravelerInfantFragment) obj);
                        }
                    };
                    interfaceC3048aMo12172C.mo12187I(objMo12199O3);
                }
                interfaceC3048aMo12172C.mo12262r();
                C66728m.m209361e(infantsOnLap, null, 0, 0, (Function1) objMo12199O3, interfaceC3048aMo12172C, 0, 14);
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: qx1.e
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C63358p.m197038z(dealsTravelerSelectionCallback2, c74373a, z14, interfaceC53449i1, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: w */
    public static final Unit m197035w(C74373a c74373a, boolean z14, EGDSTravelerChildrenFragment children) {
        Intrinsics.checkNotNullParameter(children, "children");
        c74373a.m234394Z3(children, z14);
        return Unit.f159932a;
    }

    /* renamed from: x */
    public static final Unit m197036x(C74373a c74373a, EGDSTravelerInfantFragment infantsInSeat) {
        Intrinsics.checkNotNullParameter(infantsInSeat, "infantsInSeat");
        c74373a.m234398d4(infantsInSeat);
        return Unit.f159932a;
    }

    /* renamed from: y */
    public static final Unit m197037y(C74373a c74373a, EGDSTravelerInfantFragment infantsOnLap) {
        Intrinsics.checkNotNullParameter(infantsOnLap, "infantsOnLap");
        c74373a.m234399e4(infantsOnLap);
        return Unit.f159932a;
    }

    /* renamed from: z */
    public static final Unit m197038z(DealsTravelerSelectionCallback dealsTravelerSelectionCallback, C74373a c74373a, boolean z14, InterfaceC53449i1 interfaceC53449i1, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m197034v(dealsTravelerSelectionCallback, c74373a, z14, interfaceC53449i1, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }
}
