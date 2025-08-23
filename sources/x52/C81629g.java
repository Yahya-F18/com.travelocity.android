package x52;

import androidx.compose.foundation.layout.C1998d1;
import androidx.compose.foundation.layout.C2008g;
import androidx.compose.foundation.layout.C2032n1;
import androidx.compose.foundation.layout.C2036p;
import androidx.compose.foundation.layout.C2038p1;
import androidx.compose.foundation.layout.C2044s;
import androidx.compose.foundation.layout.InterfaceC2006f1;
import androidx.compose.p019ui.C3093f;
import androidx.compose.p019ui.InterfaceC3070c;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.layout.InterfaceC3321k0;
import androidx.compose.p019ui.node.InterfaceC3377c;
import androidx.compose.p019ui.platform.C3519q2;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.bex.graphqlmodels.egds.fragment.Icon;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expediagroup.egds.components.core.composables.C18465v0;
import com.expediagroup.egds.components.core.composables.C18472z;
import com.expediagroup.egds.tokens.C18515R;
import com.expediagroup.egds.tokens.C18518c;
import com.expediagroup.p150ui.platform.mojo.protocol.model.IconElement;
import du3.C23268a;
import e52.C24064h;
import e52.C24079m;
import gd3.EGDSIconSpotlightAttributes;
import java.util.Iterator;
import java.util.List;
import ke.Mark;
import kotlin.C53447i;
import kotlin.C53451i3;
import kotlin.C53512x1;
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
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import md0.uh1;
import md3.AbstractC52073a;
import p415lq.FlightsActionLinkFragment;
import p415lq.UIGraphicFragment;
import p659v1.C77028m;
import p659v1.C77035t;
import p659v1.InterfaceC77038w;
import p714wr.FlightsClientActionElement;
import p714wr.FlightsListingMessagingCard;
import p714wr.FlightsMessagingCardPlacardFragment;
import pc3.EnumC59868b;
import qr1.C62963h;
import qr1.C62974s;
import ra2.C63916d;
import rr1.AbstractC65899b;
import rr1.IconVO;
import rr1.IllustrationVO;
import rr1.MarkVO;
import s72.C68031g;
import s72.C68032h;
import s72.C68042r;
import tz2.InterfaceC74590v;
import x52.C81629g;
import xv3.InterfaceC84103o0;

/* compiled from: FlightsListingMessagingCard.kt */
@Metadata(m122959d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a-\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0001\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0007¢\u0006\u0004\b\u0007\u0010\b\u001a\u0017\u0010\u000b\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\tH\u0003¢\u0006\u0004\b\u000b\u0010\f\u001a\u0019\u0010\u000f\u001a\u00020\u00062\b\u0010\u000e\u001a\u0004\u0018\u00010\rH\u0003¢\u0006\u0004\b\u000f\u0010\u0010¨\u0006\u0011"}, m122960d2 = {"Lwr/ka;", "data", "Landroidx/compose/ui/Modifier;", "modifier", "Le52/h;", "actionHandler", "", "i", "(Lwr/ka;Landroidx/compose/ui/Modifier;Le52/h;Landroidx/compose/runtime/a;II)V", "Llq/fi;", "graphic", PhoneLaunchActivity.TAG, "(Llq/fi;Landroidx/compose/runtime/a;I)V", "Lcom/bex/graphqlmodels/egds/fragment/Icon;", IconElement.JSON_PROPERTY_ICON, "k", "(Lcom/bex/graphqlmodels/egds/fragment/Icon;Landroidx/compose/runtime/a;I)V", "flights_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: x52.g */
/* loaded from: classes19.dex */
public final class C81629g {

    /* compiled from: FlightsListingMessagingCard.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.flights.listing.FlightsListingMessagingCardKt$FlightsListingMessagingCard$1$1", m123675f = "FlightsListingMessagingCard.kt", m123676l = {}, m123677m = "invokeSuspend")
    @SourceDebugExtension
    /* renamed from: x52.g$a */
    public static final class a extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f337460d;

        /* renamed from: e */
        public final /* synthetic */ FlightsListingMessagingCard f337461e;

        /* renamed from: f */
        public final /* synthetic */ InterfaceC74590v f337462f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(FlightsListingMessagingCard flightsListingMessagingCard, InterfaceC74590v interfaceC74590v, Continuation<? super a> continuation) {
            super(2, continuation);
            this.f337461e = flightsListingMessagingCard;
            this.f337462f = interfaceC74590v;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new a(this.f337461e, this.f337462f, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            C23268a.m68194g();
            if (this.f337460d != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m122984b(obj);
            List<FlightsListingMessagingCard.DisplayAnalytic> listM254509a = this.f337461e.m254509a();
            if (listM254509a != null) {
                InterfaceC74590v interfaceC74590v = this.f337462f;
                Iterator<T> it = listM254509a.iterator();
                while (it.hasNext()) {
                    C68042r.m213549l(interfaceC74590v, ((FlightsListingMessagingCard.DisplayAnalytic) it.next()).getClientSideAnalytics());
                }
            }
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((a) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: FlightsListingMessagingCard.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: x52.g$b */
    public static final class b implements Function3<InterfaceC2006f1, InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ FlightsMessagingCardPlacardFragment.MessagingCard f337463d;

        /* renamed from: e */
        public final /* synthetic */ FlightsListingMessagingCard f337464e;

        /* renamed from: f */
        public final /* synthetic */ C24064h f337465f;

        public b(FlightsMessagingCardPlacardFragment.MessagingCard messagingCard, FlightsListingMessagingCard flightsListingMessagingCard, C24064h c24064h) {
            this.f337463d = messagingCard;
            this.f337464e = flightsListingMessagingCard;
            this.f337465f = c24064h;
        }

        /* renamed from: i */
        public static final Unit m258498i(String str, InterfaceC77038w semantics) {
            Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
            C77035t.m241632d0(semantics, str);
            return Unit.f159932a;
        }

        /* renamed from: k */
        public static final Unit m258499k(String str, InterfaceC77038w semantics) {
            Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
            C77035t.m241632d0(semantics, str);
            return Unit.f159932a;
        }

        /* renamed from: h */
        public final void m258500h(InterfaceC2006f1 it, InterfaceC3048a interfaceC3048a, int i14) {
            C24064h c24064h;
            FlightsActionLinkFragment flightsActionLinkFragment;
            int i15;
            boolean z14;
            FlightsClientActionElement flightsClientActionElement;
            Intrinsics.checkNotNullParameter(it, "it");
            int i16 = (i14 & 6) == 0 ? i14 | (interfaceC3048a.mo12268t(it) ? 4 : 2) : i14;
            if ((i16 & 19) == 18 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(1339276898, i16, -1, "com.eg.shareduicomponents.flights.listing.FlightsListingMessagingCard.<anonymous>.<anonymous> (FlightsListingMessagingCard.kt:59)");
            }
            Modifier.Companion companion = Modifier.INSTANCE;
            Modifier modifierM7347j = C1998d1.m7347j(companion, it);
            InterfaceC3070c.Companion companion2 = InterfaceC3070c.INSTANCE;
            InterfaceC3070c.c cVarM12806i = companion2.m12806i();
            FlightsMessagingCardPlacardFragment.MessagingCard messagingCard = this.f337463d;
            FlightsListingMessagingCard flightsListingMessagingCard = this.f337464e;
            C24064h c24064h2 = this.f337465f;
            C2008g c2008g = C2008g.f10113a;
            InterfaceC3321k0 interfaceC3321k0M7537b = C2032n1.m7537b(c2008g.m7426g(), cVarM12806i, interfaceC3048a, 48);
            int iM167445a = C53447i.m167445a(interfaceC3048a, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048a.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048a, modifierM7347j);
            InterfaceC3377c.Companion companion3 = InterfaceC3377c.INSTANCE;
            Function0<InterfaceC3377c> function0M14357a = companion3.m14357a();
            if (interfaceC3048a.mo12178E() == null) {
                C53447i.m167447c();
            }
            interfaceC3048a.mo12250n();
            if (interfaceC3048a.getInserting()) {
                interfaceC3048a.mo12213V(function0M14357a);
            } else {
                interfaceC3048a.mo12241j();
            }
            InterfaceC3048a interfaceC3048aM167455a = C53451i3.m167455a(interfaceC3048a);
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7537b, companion3.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, companion3.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b = companion3.m14358b();
            if (interfaceC3048aM167455a.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
                interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
                interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
            }
            C53451i3.m167457c(interfaceC3048aM167455a, modifierM12883f, companion3.m14362f());
            C2038p1 c2038p1 = C2038p1.f10238a;
            FlightsMessagingCardPlacardFragment.Graphic graphic = messagingCard.getGraphic();
            UIGraphicFragment uIGraphicFragment = graphic != null ? graphic.getUIGraphicFragment() : null;
            interfaceC3048a.mo12271u(-423356156);
            if (uIGraphicFragment != null) {
                C81629g.m258487f(uIGraphicFragment, interfaceC3048a, 0);
                Unit unit = Unit.f159932a;
            }
            interfaceC3048a.mo12262r();
            InterfaceC3321k0 interfaceC3321k0M7539a = C2036p.m7539a(c2008g.m7427h(), companion2.m12808k(), interfaceC3048a, 0);
            int iM167445a2 = C53447i.m167445a(interfaceC3048a, 0);
            InterfaceC53486r interfaceC53486rMo12239i2 = interfaceC3048a.mo12239i();
            Modifier modifierM12883f2 = C3093f.m12883f(interfaceC3048a, companion);
            Function0<InterfaceC3377c> function0M14357a2 = companion3.m14357a();
            if (interfaceC3048a.mo12178E() == null) {
                C53447i.m167447c();
            }
            interfaceC3048a.mo12250n();
            if (interfaceC3048a.getInserting()) {
                interfaceC3048a.mo12213V(function0M14357a2);
            } else {
                interfaceC3048a.mo12241j();
            }
            InterfaceC3048a interfaceC3048aM167455a2 = C53451i3.m167455a(interfaceC3048a);
            C53451i3.m167457c(interfaceC3048aM167455a2, interfaceC3321k0M7539a, companion3.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a2, interfaceC53486rMo12239i2, companion3.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b2 = companion3.m14358b();
            if (interfaceC3048aM167455a2.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a2.mo12199O(), Integer.valueOf(iM167445a2))) {
                interfaceC3048aM167455a2.mo12187I(Integer.valueOf(iM167445a2));
                interfaceC3048aM167455a2.mo12235g(Integer.valueOf(iM167445a2), function2M14358b2);
            }
            C53451i3.m167457c(interfaceC3048aM167455a2, modifierM12883f2, companion3.m14362f());
            C2044s c2044s = C2044s.f10280a;
            final String primary = messagingCard.getPrimary();
            interfaceC3048a.mo12271u(460785888);
            if (primary == null) {
                c24064h = c24064h2;
                i15 = 1;
                flightsActionLinkFragment = null;
                z14 = false;
            } else {
                Modifier modifierM15206a = C3519q2.m15206a(C1998d1.m7352o(companion, 0.0f, 0.0f, 0.0f, C18518c.f60317a.m48112A5(interfaceC3048a, C18518c.f60318b), 7, null), "FlightsListingMessagingCardPrimary");
                interfaceC3048a.mo12271u(1356908217);
                boolean zMo12268t = interfaceC3048a.mo12268t(primary);
                Object objMo12199O = interfaceC3048a.mo12199O();
                if (zMo12268t || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                    objMo12199O = new Function1() { // from class: x52.h
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return C81629g.b.m258498i(primary, (InterfaceC77038w) obj);
                        }
                    };
                    interfaceC3048a.mo12187I(objMo12199O);
                }
                interfaceC3048a.mo12262r();
                c24064h = c24064h2;
                flightsActionLinkFragment = null;
                i15 = 1;
                z14 = false;
                C18465v0.m46468a(primary, new AbstractC52073a.c(null, null, 0, null, 15, null), C77028m.m241498f(modifierM15206a, false, (Function1) objMo12199O, 1, null), 0, 0, null, interfaceC3048a, AbstractC52073a.c.f208127f << 3, 56);
                Unit unit2 = Unit.f159932a;
            }
            interfaceC3048a.mo12262r();
            List<String> listM254812c = messagingCard.m254812c();
            interfaceC3048a.mo12271u(460802696);
            if (listM254812c != null) {
                for (final String str : listM254812c) {
                    AbstractC52073a.b bVar = new AbstractC52073a.b(null, null, 0, null, 15, null);
                    Modifier modifierM15206a2 = C3519q2.m15206a(C1998d1.m7352o(Modifier.INSTANCE, 0.0f, 0.0f, 0.0f, C18518c.f60317a.m48517z5(interfaceC3048a, C18518c.f60318b), 7, null), "FlightsListingMessagingCardSecondaries");
                    interfaceC3048a.mo12271u(1356928889);
                    boolean zMo12268t2 = interfaceC3048a.mo12268t(str);
                    Object objMo12199O2 = interfaceC3048a.mo12199O();
                    if (zMo12268t2 || objMo12199O2 == InterfaceC3048a.INSTANCE.m12453a()) {
                        objMo12199O2 = new Function1() { // from class: x52.i
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj) {
                                return C81629g.b.m258499k(str, (InterfaceC77038w) obj);
                            }
                        };
                        interfaceC3048a.mo12187I(objMo12199O2);
                    }
                    interfaceC3048a.mo12262r();
                    C18465v0.m46468a(str, bVar, C77028m.m241498f(modifierM15206a2, z14, (Function1) objMo12199O2, i15, flightsActionLinkFragment), 0, 0, null, interfaceC3048a, AbstractC52073a.b.f208126f << 3, 56);
                }
                Unit unit3 = Unit.f159932a;
            }
            interfaceC3048a.mo12262r();
            FlightsMessagingCardPlacardFragment.ActionElement actionElement = flightsListingMessagingCard.getMessagingCard().getFlightsMessagingCardPlacardFragment().getActionElement();
            FlightsActionLinkFragment flightsActionLinkFragment2 = (actionElement == null || (flightsClientActionElement = actionElement.getFlightsClientActionElement()) == null) ? flightsActionLinkFragment : flightsClientActionElement.getFlightsActionLinkFragment();
            interfaceC3048a.mo12271u(460823898);
            if (flightsActionLinkFragment2 != null) {
                interfaceC3048a.mo12271u(460825236);
                if (c24064h != null) {
                    C24079m.m70963d(flightsActionLinkFragment2, c24064h, C3519q2.m15206a(Modifier.INSTANCE, "FlightsActionLink"), null, interfaceC3048a, 384, 8);
                }
                interfaceC3048a.mo12262r();
                Unit unit4 = Unit.f159932a;
            }
            interfaceC3048a.mo12262r();
            interfaceC3048a.mo12244l();
            interfaceC3048a.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC2006f1 interfaceC2006f1, InterfaceC3048a interfaceC3048a, Integer num) {
            m258500h(interfaceC2006f1, interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* renamed from: f */
    public static final void m258487f(final UIGraphicFragment uIGraphicFragment, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        AbstractC65899b iconVO;
        AbstractC65899b abstractC65899b;
        uh1 uh1VarM195997h;
        Icon icon;
        uh1 size;
        Icon icon2;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-988560446);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(uIGraphicFragment) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i15 & 3) == 2 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-988560446, i15, -1, "com.eg.shareduicomponents.flights.listing.CreateGraphic (FlightsListingMessagingCard.kt:100)");
            }
            UIGraphicFragment.OnIcon onIcon = uIGraphicFragment.getOnIcon();
            Object obj = null;
            Icon icon3 = onIcon != null ? onIcon.getIcon() : null;
            UIGraphicFragment.OnMark onMark = uIGraphicFragment.getOnMark();
            Mark mark = onMark != null ? onMark.getMark() : null;
            UIGraphicFragment.OnIllustration onIllustration = uIGraphicFragment.getOnIllustration();
            Object spotLight = icon3 != null ? icon3.getSpotLight() : null;
            interfaceC3048aMo12172C.mo12271u(2046062987);
            if (spotLight == null) {
                spotLight = null;
            } else {
                m258492k(icon3, interfaceC3048aMo12172C, 0);
            }
            interfaceC3048aMo12172C.mo12262r();
            interfaceC3048aMo12172C.mo12271u(2046062763);
            if (spotLight == null) {
                String token = icon3 != null ? icon3.getToken() : null;
                Integer numM195972m = token == null ? null : C62963h.m195972m(token, "icon__", interfaceC3048aMo12172C, 48, 0);
                if (numM195972m != null) {
                    int iIntValue = numM195972m.intValue();
                    UIGraphicFragment.OnIcon onIcon2 = uIGraphicFragment.getOnIcon();
                    Integer numValueOf = Integer.valueOf(C68031g.m213506a((onIcon2 == null || (icon2 = onIcon2.getIcon()) == null) ? null : icon2.getTheme()));
                    UIGraphicFragment.OnIcon onIcon3 = uIGraphicFragment.getOnIcon();
                    iconVO = new IconVO(iIntValue, null, null, numValueOf, Integer.valueOf((onIcon3 == null || (icon = onIcon3.getIcon()) == null || (size = icon.getSize()) == null) ? C18515R.dimen.icon__l__sizing : C62963h.m195967h(size)), null, 38, null);
                    spotLight = Unit.f159932a;
                } else {
                    spotLight = null;
                    iconVO = null;
                }
            } else {
                iconVO = null;
            }
            interfaceC3048aMo12172C.mo12262r();
            interfaceC3048aMo12172C.mo12271u(2046062994);
            if (spotLight == null) {
                String token2 = mark != null ? mark.getToken() : null;
                Integer numM195972m2 = token2 == null ? null : C62963h.m195972m(token2, "icon__", interfaceC3048aMo12172C, 48, 0);
                if (numM195972m2 != null) {
                    int iIntValue2 = numM195972m2.intValue();
                    String markSize = mark.getMarkSize();
                    AbstractC65899b markVO = new MarkVO(iIntValue2, null, null, Integer.valueOf((markSize == null || (uh1VarM195997h = C62974s.m195997h(markSize)) == null) ? C18515R.dimen.icon__l__sizing : C62963h.m195967h(uh1VarM195997h)), 6, null);
                    obj = Unit.f159932a;
                    iconVO = markVO;
                }
            } else {
                obj = spotLight;
            }
            interfaceC3048aMo12172C.mo12262r();
            if (obj != null || onIllustration == null) {
                abstractC65899b = iconVO;
            } else {
                Integer intOrNull = StringsKt.toIntOrNull(onIllustration.getId());
                AbstractC65899b illustrationVO = new IllustrationVO(intOrNull != null ? intOrNull.intValue() : 0, null, onIllustration.getLink(), 2, null);
                Unit unit = Unit.f159932a;
                abstractC65899b = illustrationVO;
            }
            if (abstractC65899b != null) {
                Modifier modifierM7352o = C1998d1.m7352o(C3519q2.m15206a(Modifier.INSTANCE, "FlightsListingMessagingCardGraphic"), 0.0f, 0.0f, C18518c.f60317a.m48120B5(interfaceC3048aMo12172C, C18518c.f60318b), 0.0f, 11, null);
                interfaceC3048aMo12172C.mo12271u(62850416);
                Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
                if (objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                    objMo12199O = new Function1() { // from class: x52.c
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj2) {
                            return C81629g.m258489h((InterfaceC77038w) obj2);
                        }
                    };
                    interfaceC3048aMo12172C.mo12187I(objMo12199O);
                }
                interfaceC3048aMo12172C.mo12262r();
                C63916d.m198792b(abstractC65899b, C77028m.m241495c(modifierM7352o, (Function1) objMo12199O), null, 0, null, interfaceC3048aMo12172C, 0, 28);
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: x52.d
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj2, Object obj3) {
                    return C81629g.m258488g(uIGraphicFragment, i14, (InterfaceC3048a) obj2, ((Integer) obj3).intValue());
                }
            });
        }
    }

    /* renamed from: g */
    public static final Unit m258488g(UIGraphicFragment uIGraphicFragment, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m258487f(uIGraphicFragment, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: h */
    public static final Unit m258489h(InterfaceC77038w clearAndSetSemantics) {
        Intrinsics.checkNotNullParameter(clearAndSetSemantics, "$this$clearAndSetSemantics");
        C77035t.m241675z(clearAndSetSemantics);
        return Unit.f159932a;
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x0048  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x004d  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0065  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x0075  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x0077  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x007a  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x007e  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x0080  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x0087  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x0097  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x0115  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x0120  */
    /* JADX WARN: Removed duplicated region for block: B:68:? A[RETURN, SYNTHETIC] */
    /* renamed from: i */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m258490i(@org.jetbrains.annotations.NotNull final p714wr.FlightsListingMessagingCard r20, androidx.compose.p019ui.Modifier r21, e52.C24064h r22, androidx.compose.runtime.InterfaceC3048a r23, final int r24, final int r25) {
        /*
            Method dump skipped, instructions count: 296
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: x52.C81629g.m258490i(wr.ka, androidx.compose.ui.Modifier, e52.h, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: j */
    public static final Unit m258491j(FlightsListingMessagingCard flightsListingMessagingCard, Modifier modifier, C24064h c24064h, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m258490i(flightsListingMessagingCard, modifier, c24064h, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* renamed from: k */
    public static final void m258492k(final Icon icon, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-1005160635);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(icon) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i15 & 3) == 2 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1005160635, i15, -1, "com.eg.shareduicomponents.flights.listing.MessagingSpotLightGraphic (FlightsListingMessagingCard.kt:138)");
            }
            String token = icon != null ? icon.getToken() : null;
            interfaceC3048aMo12172C.mo12271u(-60331748);
            Integer numM195972m = token != null ? C62963h.m195972m(token, "icon__", interfaceC3048aMo12172C, 48, 0) : null;
            interfaceC3048aMo12172C.mo12262r();
            if (numM195972m != null) {
                int iIntValue = numM195972m.intValue();
                EnumC59868b enumC59868bM213510a = C68032h.m213510a(icon.getSpotLight());
                if (enumC59868bM213510a == null) {
                    enumC59868bM213510a = EnumC59868b.f237987i;
                }
                EGDSIconSpotlightAttributes eGDSIconSpotlightAttributes = new EGDSIconSpotlightAttributes(iIntValue, false, null, enumC59868bM213510a, 6, null);
                Modifier modifierM7352o = C1998d1.m7352o(C3519q2.m15206a(Modifier.INSTANCE, "FlightsListingMessagingCardGraphic"), 0.0f, 0.0f, C18518c.f60317a.m48120B5(interfaceC3048aMo12172C, C18518c.f60318b), 0.0f, 11, null);
                interfaceC3048aMo12172C.mo12271u(956463708);
                Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
                if (objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                    objMo12199O = new Function1() { // from class: x52.e
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return C81629g.m258493l((InterfaceC77038w) obj);
                        }
                    };
                    interfaceC3048aMo12172C.mo12187I(objMo12199O);
                }
                interfaceC3048aMo12172C.mo12262r();
                C18472z.m46564b(eGDSIconSpotlightAttributes, C77028m.m241495c(modifierM7352o, (Function1) objMo12199O), interfaceC3048aMo12172C, 0, 0);
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: x52.f
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C81629g.m258494m(icon, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: l */
    public static final Unit m258493l(InterfaceC77038w clearAndSetSemantics) {
        Intrinsics.checkNotNullParameter(clearAndSetSemantics, "$this$clearAndSetSemantics");
        C77035t.m241675z(clearAndSetSemantics);
        return Unit.f159932a;
    }

    /* renamed from: m */
    public static final Unit m258494m(Icon icon, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m258492k(icon, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }
}
