package mw1;

import a03.InterfaceC0087n;
import android.content.res.Resources;
import androidx.compose.foundation.layout.C1998d1;
import androidx.compose.foundation.layout.C2008g;
import androidx.compose.foundation.layout.InterfaceC2006f1;
import androidx.compose.foundation.lazy.C2080b;
import androidx.compose.foundation.lazy.InterfaceC2082c;
import androidx.compose.foundation.lazy.InterfaceC2252x;
import androidx.compose.material.C2821u2;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.platform.C3519q2;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.apollographql.apollo.exception.ApolloNetworkException;
import com.expediagroup.egds.components.core.composables.C18465v0;
import com.expediagroup.egds.tokens.C18518c;
import com.expediagroup.p150ui.platform.mojo.protocol.model.LocalStatePropertyMutation;
import com.p063eg.shareduicomponents.customerprofile.C9139R;
import du3.C23268a;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.C53512x1;
import kotlin.C53513x2;
import kotlin.C88668j0;
import kotlin.C88673l;
import kotlin.C88693r1;
import kotlin.C90465s0;
import kotlin.InterfaceC53426d3;
import kotlin.InterfaceC53449i1;
import kotlin.InterfaceC53450i2;
import kotlin.InterfaceC88686p0;
import kotlin.InterfaceC88689q0;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.C41064g;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import md0.ContextInput;
import md0.UniversalProfileClientInfoInput;
import md0.UniversalProfileContextInput;
import md3.AbstractC52073a;
import mw1.C53301h;
import nd3.EnumC54971t;
import nw1.C56329i;
import nw1.CardData;
import org.jetbrains.annotations.NotNull;
import p492ot.GetHelpCenterQuery;
import p551qt.UniversalProfileHelpAndFeedbackHelpCenterMessagingCardFragment;
import p551qt.UniversalProfileHelpCenterResponseFragment;
import p607t1.C71330i;
import p658v0.C76975c;
import tm.UniversalProfileHeading;
import tm.UniversalProfileRedirectAction;
import tz2.InterfaceC74590v;
import uz2.AbstractC76863d;
import uz2.EnumC76865f;
import wz2.EnumC81214a;
import xv3.InterfaceC84103o0;

/* compiled from: HelpCenter.kt */
@Metadata(m122959d1 = {"\u0000j\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0002\u001aC\u0010\r\u001a\u00020\f2\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\b\b\u0002\u0010\t\u001a\u00020\b2\b\b\u0002\u0010\u000b\u001a\u00020\nH\u0007¢\u0006\u0004\b\r\u0010\u000e\u001aA\u0010\u0017\u001a\u00020\f2\u0012\u0010\u0012\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00110\u00100\u000f2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0014\u001a\u00020\u00132\f\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\f0\u0015H\u0001¢\u0006\u0004\b\u0017\u0010\u0018\u001a\u001f\u0010\u001b\u001a\u00020\f2\u0006\u0010\u001a\u001a\u00020\u00192\u0006\u0010\u0007\u001a\u00020\u0006H\u0001¢\u0006\u0004\b\u001b\u0010\u001c\u001a\u001d\u0010!\u001a\b\u0012\u0004\u0012\u00020 0\u001f2\u0006\u0010\u001e\u001a\u00020\u001dH\u0002¢\u0006\u0004\b!\u0010\"\u001a\u0017\u0010$\u001a\u00020\u00192\u0006\u0010#\u001a\u00020\u001dH\u0002¢\u0006\u0004\b$\u0010%¨\u0006(²\u0006\u000e\u0010'\u001a\u00020&8\n@\nX\u008a\u008e\u0002"}, m122960d2 = {"Lmd0/u40;", "context", "Lmd0/qu4;", "universalProfileContext", "Lmd0/nt4;", "universalProfileClientInfo", "Lzv1/q0;", "actionHandler", "Lwz2/a;", "cacheStrategy", "Luz2/f;", "fetchStrategy", "", "g", "(Lmd0/u40;Lmd0/qu4;Lmd0/nt4;Lzv1/q0;Lwz2/a;Luz2/f;Landroidx/compose/runtime/a;II)V", "Ln0/d3;", "Luz2/d;", "Lot/a$b;", "state", "Ltz2/v;", "tracking", "Lkotlin/Function0;", "retry", "i", "(Ln0/d3;Lzv1/q0;Ltz2/v;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/a;I)V", "Lmw1/a;", "helpCenterData", "h", "(Lmw1/a;Lzv1/q0;Landroidx/compose/runtime/a;I)V", "Lqt/y;", "fragment", "", "Lnw1/a;", "r", "(Lqt/y;)Ljava/util/List;", "helpCenterFragment", "s", "(Lqt/y;)Lmw1/a;", "", "networkUnavailable", "customer-profile_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: mw1.h */
/* loaded from: classes18.dex */
public final class C53301h {

    /* compiled from: HelpCenter.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.customerprofile.helpfeedback.HelpCenterKt$HelpCenter$1$1", m123675f = "HelpCenter.kt", m123676l = {}, m123677m = "invokeSuspend")
    /* renamed from: mw1.h$a */
    public static final class a extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f213653d;

        /* renamed from: e */
        public final /* synthetic */ InterfaceC0087n<GetHelpCenterQuery.Data> f213654e;

        /* renamed from: f */
        public final /* synthetic */ GetHelpCenterQuery f213655f;

        /* renamed from: g */
        public final /* synthetic */ EnumC81214a f213656g;

        /* renamed from: h */
        public final /* synthetic */ EnumC76865f f213657h;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(InterfaceC0087n<GetHelpCenterQuery.Data> interfaceC0087n, GetHelpCenterQuery c58329a, EnumC81214a enumC81214a, EnumC76865f enumC76865f, Continuation<? super a> continuation) {
            super(2, continuation);
            this.f213654e = interfaceC0087n;
            this.f213655f = c58329a;
            this.f213656g = enumC81214a;
            this.f213657h = enumC76865f;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new a(this.f213654e, this.f213655f, this.f213656g, this.f213657h, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            C23268a.m68194g();
            if (this.f213653d != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m122984b(obj);
            this.f213654e.mo241L2(this.f213655f, this.f213656g, this.f213657h, false);
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((a) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: HelpCenter.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: mw1.h$b */
    public static final class b implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ HelpCenterData f213658d;

        /* renamed from: e */
        public final /* synthetic */ InterfaceC88689q0 f213659e;

        public b(HelpCenterData helpCenterData, InterfaceC88689q0 interfaceC88689q0) {
            this.f213658d = helpCenterData;
            this.f213659e = interfaceC88689q0;
        }

        /* renamed from: h */
        public static final Unit m167087h(InterfaceC88689q0 interfaceC88689q0) {
            interfaceC88689q0.handle(InterfaceC88686p0.a.f366859a);
            return Unit.f159932a;
        }

        /* renamed from: g */
        public final void m167088g(InterfaceC3048a interfaceC3048a, int i14) throws Resources.NotFoundException {
            if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(1649981387, i14, -1, "com.eg.shareduicomponents.customerprofile.helpfeedback.HelpCenter.<anonymous> (HelpCenter.kt:155)");
            }
            String toolbarTitle = this.f213658d.getToolbarTitle();
            EnumC54971t enumC54971t = EnumC54971t.f217475e;
            String strM223057b = C71330i.m223057b(C9139R.string.back_button, interfaceC3048a, 0);
            Modifier modifierM15206a = C3519q2.m15206a(Modifier.INSTANCE, "TOOLBAR");
            interfaceC3048a.mo12271u(1899653017);
            boolean zMo12203Q = interfaceC3048a.mo12203Q(this.f213659e);
            final InterfaceC88689q0 interfaceC88689q0 = this.f213659e;
            Object objMo12199O = interfaceC3048a.mo12199O();
            if (zMo12203Q || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new Function0() { // from class: mw1.i
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return C53301h.b.m167087h(interfaceC88689q0);
                    }
                };
                interfaceC3048a.mo12187I(objMo12199O);
            }
            interfaceC3048a.mo12262r();
            C88668j0.m278594b(enumC54971t, strM223057b, (Function0) objMo12199O, toolbarTitle, modifierM15206a, interfaceC3048a, 24582, 0);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) throws Resources.NotFoundException {
            m167088g(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* compiled from: HelpCenter.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: mw1.h$c */
    public static final class c implements Function3<InterfaceC2006f1, InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ HelpCenterData f213660d;

        /* renamed from: e */
        public final /* synthetic */ InterfaceC88689q0 f213661e;

        /* compiled from: HelpCenter.kt */
        @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
        /* renamed from: mw1.h$c$a */
        public static final class a implements Function3<InterfaceC2082c, InterfaceC3048a, Integer, Unit> {

            /* renamed from: d */
            public final /* synthetic */ HelpCenterData f213662d;

            public a(HelpCenterData helpCenterData) {
                this.f213662d = helpCenterData;
            }

            /* renamed from: a */
            public final void m167092a(InterfaceC2082c item, InterfaceC3048a interfaceC3048a, int i14) {
                Intrinsics.checkNotNullParameter(item, "$this$item");
                if ((i14 & 17) == 16 && interfaceC3048a.mo12229d()) {
                    interfaceC3048a.mo12256p();
                    return;
                }
                if (C3049b.m12463J()) {
                    C3049b.m12472S(-1764524002, i14, -1, "com.eg.shareduicomponents.customerprofile.helpfeedback.HelpCenter.<anonymous>.<anonymous>.<anonymous>.<anonymous> (HelpCenter.kt:174)");
                }
                C18465v0.m46468a(this.f213662d.getHeading(), new AbstractC52073a.c(null, null, 0, null, 15, null), C3519q2.m15206a(C1998d1.m7352o(Modifier.INSTANCE, 0.0f, 0.0f, 0.0f, C18518c.f60317a.m48120B5(interfaceC3048a, C18518c.f60318b), 7, null), "HELP_CENTER_HEADING_DESCRIPTION"), 0, 0, null, interfaceC3048a, AbstractC52073a.c.f208127f << 3, 56);
                if (C3049b.m12463J()) {
                    C3049b.m12471R();
                }
            }

            @Override // kotlin.jvm.functions.Function3
            public /* bridge */ /* synthetic */ Unit invoke(InterfaceC2082c interfaceC2082c, InterfaceC3048a interfaceC3048a, Integer num) {
                m167092a(interfaceC2082c, interfaceC3048a, num.intValue());
                return Unit.f159932a;
            }
        }

        /* compiled from: HelpCenter.kt */
        @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
        /* renamed from: mw1.h$c$b */
        public static final class b implements Function2<String, String, Unit> {

            /* renamed from: d */
            public final /* synthetic */ InterfaceC88689q0 f213663d;

            public b(InterfaceC88689q0 interfaceC88689q0) {
                this.f213663d = interfaceC88689q0;
            }

            /* renamed from: a */
            public final void m167093a(String route, String input) {
                Intrinsics.checkNotNullParameter(route, "route");
                Intrinsics.checkNotNullParameter(input, "input");
                this.f213663d.handle(new InterfaceC88686p0.Redirect(route, input));
            }

            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ Unit invoke(String str, String str2) {
                m167093a(str, str2);
                return Unit.f159932a;
            }
        }

        /* compiled from: LazyDsl.kt */
        @Metadata(m122959d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\u0010\u0006\u001a\u0004\u0018\u00010\u0003\"\u0004\b\u0000\u0010\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m122960d2 = {"T", "", LocalStatePropertyMutation.JSON_PROPERTY_INDEX, "", "invoke", "(I)Ljava/lang/Object;", "<anonymous>"}, m122961k = 3, m122962mv = {2, 0, 0})
        @SourceDebugExtension
        /* renamed from: mw1.h$c$c, reason: collision with other inner class name */
        public static final class C89984c extends Lambda implements Function1<Integer, Object> {

            /* renamed from: d */
            public final /* synthetic */ List f213664d;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C89984c(List list) {
                super(1);
                this.f213664d = list;
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Integer num) {
                return invoke(num.intValue());
            }

            public final Object invoke(int i14) {
                this.f213664d.get(i14);
                return null;
            }
        }

        /* compiled from: LazyDsl.kt */
        @Metadata(m122959d1 = {"\u0000\u0014\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\u0010\u0007\u001a\u00020\u0004\"\u0004\b\u0000\u0010\u0000*\u00020\u00012\u0006\u0010\u0003\u001a\u00020\u0002H\u000b¢\u0006\u0004\b\u0005\u0010\u0006"}, m122960d2 = {"T", "Landroidx/compose/foundation/lazy/c;", "", "it", "", "invoke", "(Landroidx/compose/foundation/lazy/c;ILandroidx/compose/runtime/a;I)V", "<anonymous>"}, m122961k = 3, m122962mv = {2, 0, 0})
        @SourceDebugExtension
        /* renamed from: mw1.h$c$d */
        public static final class d extends Lambda implements Function4<InterfaceC2082c, Integer, InterfaceC3048a, Integer, Unit> {

            /* renamed from: d */
            public final /* synthetic */ List f213665d;

            /* renamed from: e */
            public final /* synthetic */ InterfaceC88689q0 f213666e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public d(List list, InterfaceC88689q0 interfaceC88689q0) {
                super(4);
                this.f213665d = list;
                this.f213666e = interfaceC88689q0;
            }

            @Override // kotlin.jvm.functions.Function4
            public /* bridge */ /* synthetic */ Unit invoke(InterfaceC2082c interfaceC2082c, Integer num, InterfaceC3048a interfaceC3048a, Integer num2) {
                invoke(interfaceC2082c, num.intValue(), interfaceC3048a, num2.intValue());
                return Unit.f159932a;
            }

            public final void invoke(@NotNull InterfaceC2082c interfaceC2082c, int i14, InterfaceC3048a interfaceC3048a, int i15) {
                int i16;
                if ((i15 & 6) == 0) {
                    i16 = (interfaceC3048a.mo12268t(interfaceC2082c) ? 4 : 2) | i15;
                } else {
                    i16 = i15;
                }
                if ((i15 & 48) == 0) {
                    i16 |= interfaceC3048a.mo12283y(i14) ? 32 : 16;
                }
                if ((i16 & 147) == 146 && interfaceC3048a.mo12229d()) {
                    interfaceC3048a.mo12256p();
                    return;
                }
                if (C3049b.m12463J()) {
                    C3049b.m12472S(-1091073711, i16, -1, "androidx.compose.foundation.lazy.itemsIndexed.<anonymous> (LazyDsl.kt:188)");
                }
                CardData cardData = (CardData) this.f213665d.get(i14);
                interfaceC3048a.mo12271u(209304507);
                Modifier modifierM15206a = C3519q2.m15206a(Modifier.INSTANCE, "HELP_CENTER_CARD_" + i14);
                interfaceC3048a.mo12271u(1946419864);
                boolean zMo12203Q = interfaceC3048a.mo12203Q(this.f213666e);
                Object objMo12199O = interfaceC3048a.mo12199O();
                if (zMo12203Q || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                    objMo12199O = new b(this.f213666e);
                    interfaceC3048a.mo12187I(objMo12199O);
                }
                interfaceC3048a.mo12262r();
                C56329i.m175514c(cardData, modifierM15206a, (Function2) objMo12199O, interfaceC3048a, 0);
                interfaceC3048a.mo12262r();
                if (C3049b.m12463J()) {
                    C3049b.m12471R();
                }
            }
        }

        public c(HelpCenterData helpCenterData, InterfaceC88689q0 interfaceC88689q0) {
            this.f213660d = helpCenterData;
            this.f213661e = interfaceC88689q0;
        }

        /* renamed from: h */
        public static final Unit m167090h(HelpCenterData helpCenterData, InterfaceC88689q0 interfaceC88689q0, InterfaceC2252x LazyColumn) {
            Intrinsics.checkNotNullParameter(LazyColumn, "$this$LazyColumn");
            InterfaceC2252x.m8447f(LazyColumn, null, null, C76975c.m241306c(-1764524002, true, new a(helpCenterData)), 3, null);
            List<CardData> listM167065b = helpCenterData.m167065b();
            LazyColumn.mo7967j(listM167065b.size(), null, new C89984c(listM167065b), C76975c.m241306c(-1091073711, true, new d(listM167065b, interfaceC88689q0)));
            return Unit.f159932a;
        }

        /* renamed from: g */
        public final void m167091g(InterfaceC2006f1 padding, InterfaceC3048a interfaceC3048a, int i14) {
            int i15;
            Intrinsics.checkNotNullParameter(padding, "padding");
            if ((i14 & 6) == 0) {
                i15 = (interfaceC3048a.mo12268t(padding) ? 4 : 2) | i14;
            } else {
                i15 = i14;
            }
            if ((i15 & 19) == 18 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1891227342, i15, -1, "com.eg.shareduicomponents.customerprofile.helpfeedback.HelpCenter.<anonymous> (HelpCenter.kt:166)");
            }
            C2008g c2008g = C2008g.f10113a;
            C18518c c18518c = C18518c.f60317a;
            int i16 = C18518c.f60318b;
            C2008g.f fVarM7434o = c2008g.m7434o(c18518c.m48120B5(interfaceC3048a, i16));
            InterfaceC2006f1 interfaceC2006f1M7338a = C1998d1.m7338a(c18518c.m48144E5(interfaceC3048a, i16));
            Modifier modifierM15206a = C3519q2.m15206a(C1998d1.m7347j(Modifier.INSTANCE, padding), "LAZY_COLUMN");
            interfaceC3048a.mo12271u(1899670109);
            boolean zMo12203Q = interfaceC3048a.mo12203Q(this.f213660d) | interfaceC3048a.mo12203Q(this.f213661e);
            final HelpCenterData helpCenterData = this.f213660d;
            final InterfaceC88689q0 interfaceC88689q0 = this.f213661e;
            Object objMo12199O = interfaceC3048a.mo12199O();
            if (zMo12203Q || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new Function1() { // from class: mw1.j
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return C53301h.c.m167090h(helpCenterData, interfaceC88689q0, (InterfaceC2252x) obj);
                    }
                };
                interfaceC3048a.mo12187I(objMo12199O);
            }
            interfaceC3048a.mo12262r();
            C2080b.m7739a(modifierM15206a, null, interfaceC2006f1M7338a, false, fVarM7434o, null, null, false, (Function1) objMo12199O, interfaceC3048a, 0, 234);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC2006f1 interfaceC2006f1, InterfaceC3048a interfaceC3048a, Integer num) {
            m167091g(interfaceC2006f1, interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:104:0x0178  */
    /* JADX WARN: Removed duplicated region for block: B:107:0x01d3  */
    /* JADX WARN: Removed duplicated region for block: B:108:0x01d6  */
    /* JADX WARN: Removed duplicated region for block: B:111:0x01de  */
    /* JADX WARN: Removed duplicated region for block: B:112:0x01e1  */
    /* JADX WARN: Removed duplicated region for block: B:119:0x01f6  */
    /* JADX WARN: Removed duplicated region for block: B:122:0x021a  */
    /* JADX WARN: Removed duplicated region for block: B:126:0x0227  */
    /* JADX WARN: Removed duplicated region for block: B:128:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:59:0x00b0  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x00b5  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x00cf  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x00dd  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x00df  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x00e4  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x00e8  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x00ed  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x00f5  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x011d  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x0155  */
    /* JADX WARN: Removed duplicated region for block: B:93:0x0158  */
    /* JADX WARN: Removed duplicated region for block: B:96:0x015f  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x0162  */
    /* renamed from: g */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m167073g(@org.jetbrains.annotations.NotNull final md0.ContextInput r25, @org.jetbrains.annotations.NotNull final md0.UniversalProfileContextInput r26, @org.jetbrains.annotations.NotNull final md0.UniversalProfileClientInfoInput r27, @org.jetbrains.annotations.NotNull final kotlin.InterfaceC88689q0 r28, wz2.EnumC81214a r29, uz2.EnumC76865f r30, androidx.compose.runtime.InterfaceC3048a r31, final int r32, final int r33) {
        /*
            Method dump skipped, instructions count: 568
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: mw1.C53301h.m167073g(md0.u40, md0.qu4, md0.nt4, zv1.q0, wz2.a, uz2.f, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: h */
    public static final void m167074h(@NotNull final HelpCenterData helpCenterData, @NotNull final InterfaceC88689q0 actionHandler, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        InterfaceC3048a interfaceC3048a2;
        Intrinsics.checkNotNullParameter(helpCenterData, "helpCenterData");
        Intrinsics.checkNotNullParameter(actionHandler, "actionHandler");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(1458119344);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(helpCenterData) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= (i14 & 64) == 0 ? interfaceC3048aMo12172C.mo12268t(actionHandler) : interfaceC3048aMo12172C.mo12203Q(actionHandler) ? 32 : 16;
        }
        if ((i15 & 19) == 18 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            interfaceC3048a2 = interfaceC3048aMo12172C;
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(1458119344, i15, -1, "com.eg.shareduicomponents.customerprofile.helpfeedback.HelpCenter (HelpCenter.kt:152)");
            }
            interfaceC3048a2 = interfaceC3048aMo12172C;
            C2821u2.m11207a(null, null, C76975c.m241308e(1649981387, true, new b(helpCenterData, actionHandler), interfaceC3048aMo12172C, 54), null, null, null, 0, false, null, false, null, 0.0f, 0L, 0L, 0L, 0L, 0L, C76975c.m241308e(-1891227342, true, new c(helpCenterData, actionHandler), interfaceC3048aMo12172C, 54), interfaceC3048a2, 384, 12582912, 131067);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048a2.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: mw1.g
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C53301h.m167078l(helpCenterData, actionHandler, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: i */
    public static final void m167075i(@NotNull final InterfaceC53426d3<? extends AbstractC76863d<GetHelpCenterQuery.Data>> state, @NotNull final InterfaceC88689q0 actionHandler, @NotNull final InterfaceC74590v tracking, @NotNull final Function0<Unit> retry, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        Intrinsics.checkNotNullParameter(state, "state");
        Intrinsics.checkNotNullParameter(actionHandler, "actionHandler");
        Intrinsics.checkNotNullParameter(tracking, "tracking");
        Intrinsics.checkNotNullParameter(retry, "retry");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(124715696);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12268t(state) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= (i14 & 64) == 0 ? interfaceC3048aMo12172C.mo12268t(actionHandler) : interfaceC3048aMo12172C.mo12203Q(actionHandler) ? 32 : 16;
        }
        if ((i14 & 384) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(tracking) ? 256 : 128;
        }
        if ((i14 & 3072) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(retry) ? 2048 : 1024;
        }
        if ((i15 & 1171) == 1170 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(124715696, i15, -1, "com.eg.shareduicomponents.customerprofile.helpfeedback.HelpCenter (HelpCenter.kt:97)");
            }
            AbstractC76863d<GetHelpCenterQuery.Data> value = state.getValue();
            if (value instanceof AbstractC76863d.Success) {
                interfaceC3048aMo12172C.mo12271u(655048822);
                UniversalProfileHelpCenterResponseFragment universalProfileHelpCenterResponseFragmentM182553a = ((GetHelpCenterQuery.Data) ((AbstractC76863d.Success) value).mo240752a()).getUniversalProfile().getTravelerInformation().getUniversalProfileHelpCenterResponseFragment();
                if (universalProfileHelpCenterResponseFragmentM182553a != null) {
                    interfaceC3048aMo12172C.mo12271u(655224747);
                    m167074h(m167085s(universalProfileHelpCenterResponseFragmentM182553a), actionHandler, interfaceC3048aMo12172C, i15 & 112);
                    interfaceC3048aMo12172C.mo12262r();
                } else {
                    interfaceC3048aMo12172C.mo12271u(655386784);
                    int i16 = i15 >> 3;
                    C88693r1.m278635g("User Account Help Center", tracking, retry, interfaceC3048aMo12172C, (i16 & 896) | (i16 & 112) | 6);
                    interfaceC3048aMo12172C.mo12262r();
                }
                interfaceC3048aMo12172C.mo12262r();
            } else {
                if (value instanceof AbstractC76863d.Loading) {
                    interfaceC3048aMo12172C.mo12271u(655621702);
                    C88673l.m278597b(null, interfaceC3048aMo12172C, 0, 1);
                    interfaceC3048aMo12172C.mo12262r();
                } else {
                    if (!(value instanceof AbstractC76863d.Error)) {
                        interfaceC3048aMo12172C.mo12271u(990960794);
                        interfaceC3048aMo12172C.mo12262r();
                        throw new NoWhenBranchMatchedException();
                    }
                    interfaceC3048aMo12172C.mo12271u(655707200);
                    interfaceC3048aMo12172C.mo12271u(990983430);
                    if (((AbstractC76863d.Error) value).getThrowable() instanceof ApolloNetworkException) {
                        interfaceC3048aMo12172C.mo12271u(990985820);
                        Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
                        InterfaceC3048a.Companion companion = InterfaceC3048a.INSTANCE;
                        if (objMo12199O == companion.m12453a()) {
                            objMo12199O = C53513x2.m167685f(Boolean.TRUE, null, 2, null);
                            interfaceC3048aMo12172C.mo12187I(objMo12199O);
                        }
                        final InterfaceC53449i1 interfaceC53449i1 = (InterfaceC53449i1) objMo12199O;
                        interfaceC3048aMo12172C.mo12262r();
                        if (m167081o(interfaceC53449i1)) {
                            interfaceC3048aMo12172C.mo12271u(990995249);
                            boolean z14 = (i15 & 7168) == 2048;
                            Object objMo12199O2 = interfaceC3048aMo12172C.mo12199O();
                            if (z14 || objMo12199O2 == companion.m12453a()) {
                                objMo12199O2 = new Function0() { // from class: mw1.d
                                    @Override // kotlin.jvm.functions.Function0
                                    public final Object invoke() {
                                        return C53301h.m167083q(retry, interfaceC53449i1);
                                    }
                                };
                                interfaceC3048aMo12172C.mo12187I(objMo12199O2);
                            }
                            Function0 function0 = (Function0) objMo12199O2;
                            interfaceC3048aMo12172C.mo12262r();
                            interfaceC3048aMo12172C.mo12271u(990991341);
                            Object objMo12199O3 = interfaceC3048aMo12172C.mo12199O();
                            if (objMo12199O3 == companion.m12453a()) {
                                objMo12199O3 = new Function0() { // from class: mw1.e
                                    @Override // kotlin.jvm.functions.Function0
                                    public final Object invoke() {
                                        return C53301h.m167076j(interfaceC53449i1);
                                    }
                                };
                                interfaceC3048aMo12172C.mo12187I(objMo12199O3);
                            }
                            interfaceC3048aMo12172C.mo12262r();
                            C90465s0.m278640b(function0, (Function0) objMo12199O3, interfaceC3048aMo12172C, 48);
                        }
                    }
                    interfaceC3048aMo12172C.mo12262r();
                    int i17 = i15 >> 3;
                    C88693r1.m278635g("User Account Help Center", tracking, retry, interfaceC3048aMo12172C, (i17 & 896) | (i17 & 112) | 6);
                    interfaceC3048aMo12172C.mo12262r();
                }
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: mw1.f
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C53301h.m167077k(state, actionHandler, tracking, retry, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: j */
    public static final Unit m167076j(InterfaceC53449i1 interfaceC53449i1) {
        m167082p(interfaceC53449i1, false);
        return Unit.f159932a;
    }

    /* renamed from: k */
    public static final Unit m167077k(InterfaceC53426d3 interfaceC53426d3, InterfaceC88689q0 interfaceC88689q0, InterfaceC74590v interfaceC74590v, Function0 function0, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m167075i(interfaceC53426d3, interfaceC88689q0, interfaceC74590v, function0, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: l */
    public static final Unit m167078l(HelpCenterData helpCenterData, InterfaceC88689q0 interfaceC88689q0, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m167074h(helpCenterData, interfaceC88689q0, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: m */
    public static final Unit m167079m(InterfaceC0087n interfaceC0087n, GetHelpCenterQuery c58329a, EnumC81214a enumC81214a, EnumC76865f enumC76865f) {
        interfaceC0087n.mo241L2(c58329a, enumC81214a, enumC76865f, true);
        return Unit.f159932a;
    }

    /* renamed from: n */
    public static final Unit m167080n(ContextInput contextInput, UniversalProfileContextInput universalProfileContextInput, UniversalProfileClientInfoInput universalProfileClientInfoInput, InterfaceC88689q0 interfaceC88689q0, EnumC81214a enumC81214a, EnumC76865f enumC76865f, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m167073g(contextInput, universalProfileContextInput, universalProfileClientInfoInput, interfaceC88689q0, enumC81214a, enumC76865f, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* renamed from: o */
    public static final boolean m167081o(InterfaceC53449i1<Boolean> interfaceC53449i1) {
        return interfaceC53449i1.getValue().booleanValue();
    }

    /* renamed from: p */
    public static final void m167082p(InterfaceC53449i1<Boolean> interfaceC53449i1, boolean z14) {
        interfaceC53449i1.setValue(Boolean.valueOf(z14));
    }

    /* renamed from: q */
    public static final Unit m167083q(Function0 function0, InterfaceC53449i1 interfaceC53449i1) {
        m167082p(interfaceC53449i1, false);
        function0.invoke();
        return Unit.f159932a;
    }

    /* renamed from: r */
    public static final List<CardData> m167084r(UniversalProfileHelpCenterResponseFragment universalProfileHelpCenterResponseFragment) {
        String string;
        List<UniversalProfileHelpCenterResponseFragment.Option> listM196290b = universalProfileHelpCenterResponseFragment.m196290b();
        ArrayList arrayList = new ArrayList(C41064g.m123540y(listM196290b, 10));
        Iterator<T> it = listM196290b.iterator();
        while (it.hasNext()) {
            UniversalProfileHelpAndFeedbackHelpCenterMessagingCardFragment universalProfileHelpAndFeedbackHelpCenterMessagingCardFragment = ((UniversalProfileHelpCenterResponseFragment.Option) it.next()).getUniversalProfileHelpAndFeedbackHelpCenterMessagingCardFragment();
            UniversalProfileRedirectAction universalProfileRedirectAction = universalProfileHelpAndFeedbackHelpCenterMessagingCardFragment.getAction().getUniversalProfileRedirectAction();
            if (universalProfileRedirectAction == null || (string = universalProfileRedirectAction.getLink()) == null) {
                string = universalProfileHelpAndFeedbackHelpCenterMessagingCardFragment.getType().toString();
            }
            arrayList.add(new CardData(string, universalProfileHelpAndFeedbackHelpCenterMessagingCardFragment.getCard().getProfileStandardMessagingCard(), universalProfileHelpAndFeedbackHelpCenterMessagingCardFragment.getAction().getUniversalProfileRedirectAction(), null, null, universalProfileHelpAndFeedbackHelpCenterMessagingCardFragment.getType().getRawValue(), false, null, null, 448, null));
        }
        return arrayList;
    }

    /* renamed from: s */
    public static final HelpCenterData m167085s(UniversalProfileHelpCenterResponseFragment universalProfileHelpCenterResponseFragment) {
        UniversalProfileHeading universalProfileHeading = universalProfileHelpCenterResponseFragment.getHeading().getUniversalProfileHeading();
        String title = universalProfileHeading.getTitle();
        if (title == null) {
            title = "";
        }
        String description = universalProfileHeading.getDescription();
        return new HelpCenterData(title, description != null ? description : "", m167084r(universalProfileHelpCenterResponseFragment));
    }
}
