package hj1;

import androidx.compose.foundation.C1882e;
import androidx.compose.foundation.C2258n;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.C1998d1;
import androidx.compose.foundation.layout.C2008g;
import androidx.compose.foundation.layout.C2024l;
import androidx.compose.foundation.layout.C2032n1;
import androidx.compose.foundation.layout.C2036p;
import androidx.compose.foundation.layout.C2038p1;
import androidx.compose.foundation.layout.C2043r1;
import androidx.compose.foundation.layout.C2044s;
import androidx.compose.foundation.layout.C2049t1;
import androidx.compose.foundation.layout.InterfaceC2006f1;
import androidx.compose.foundation.lazy.C2080b;
import androidx.compose.foundation.lazy.InterfaceC2082c;
import androidx.compose.foundation.lazy.InterfaceC2252x;
import androidx.compose.foundation.shape.C2329e;
import androidx.compose.p019ui.C3093f;
import androidx.compose.p019ui.InterfaceC3070c;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.draw.C3080h;
import androidx.compose.p019ui.layout.InterfaceC3321k0;
import androidx.compose.p019ui.node.InterfaceC3377c;
import androidx.compose.p019ui.platform.C3519q2;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import cd3.AbstractC7990d;
import com.bex.graphqlmodels.egds.fragment.Icon;
import com.expedia.bookings.data.SuggestionResultType;
import com.expediagroup.egds.components.core.composables.C18400a1;
import com.expediagroup.egds.components.core.composables.C18430g0;
import com.expediagroup.egds.components.core.composables.C18436j;
import com.expediagroup.egds.components.core.composables.C18465v0;
import com.expediagroup.egds.components.core.composables.C18470y;
import com.expediagroup.egds.components.core.composables.EGDSTypographyAttributes;
import com.expediagroup.egds.tokens.C18515R;
import com.expediagroup.egds.tokens.C18518c;
import com.expediagroup.p150ui.platform.mojo.protocol.model.LocalStatePropertyMutation;
import fj1.ActivityMessageCard;
import gj1.AbstractC30192a;
import hj1.C32196b0;
import java.util.List;
import ke.Mark;
import kotlin.C53447i;
import kotlin.C53451i3;
import kotlin.C53512x1;
import kotlin.C53513x2;
import kotlin.InterfaceC53449i1;
import kotlin.InterfaceC53450i2;
import kotlin.InterfaceC53486r;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import md3.AbstractC52073a;
import md3.AbstractC52077e;
import md3.EnumC52075c;
import org.jetbrains.annotations.NotNull;
import p396l2.C42759h;
import p607t1.C71323b;
import p607t1.C71326e;
import p658v0.C76975c;
import p707wk.ActivityMessageTile;
import p707wk.ActivityPopupClickAction;
import qr1.C62963h;
import s72.C68031g;
import s72.C68032h;
import za3.C87006f;

/* compiled from: ActivitySearchBanner.kt */
@Metadata(m122959d1 = {"\u00006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\u001a<\u0010\b\u001a\u00020\u00072\b\u0010\u0001\u001a\u0004\u0018\u00010\u00002!\u0010\u0006\u001a\u001d\u0012\u0013\u0012\u00110\u0003¢\u0006\f\b\u0004\u0012\b\b\u0005\u0012\u0004\b\b(\u0006\u0012\u0004\u0012\u00020\u00070\u0002H\u0001¢\u0006\u0004\b\b\u0010\t\u001a<\u0010\n\u001a\u00020\u00072\b\u0010\u0001\u001a\u0004\u0018\u00010\u00002!\u0010\u0006\u001a\u001d\u0012\u0013\u0012\u00110\u0003¢\u0006\f\b\u0004\u0012\b\b\u0005\u0012\u0004\b\b(\u0006\u0012\u0004\u0012\u00020\u00070\u0002H\u0007¢\u0006\u0004\b\n\u0010\t\u001aJ\u0010\r\u001a\u00020\u00072\b\u0010\u0001\u001a\u0004\u0018\u00010\u00002\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00070\u000b2!\u0010\u0006\u001a\u001d\u0012\u0013\u0012\u00110\u0003¢\u0006\f\b\u0004\u0012\b\b\u0005\u0012\u0004\b\b(\u0006\u0012\u0004\u0012\u00020\u00070\u0002H\u0007¢\u0006\u0004\b\r\u0010\u000e\u001a\u0017\u0010\u0011\u001a\u00020\u00072\u0006\u0010\u0010\u001a\u00020\u000fH\u0007¢\u0006\u0004\b\u0011\u0010\u0012¨\u0006\u0015²\u0006\u000e\u0010\u0014\u001a\u00020\u00138\n@\nX\u008a\u008e\u0002"}, m122960d2 = {"Lfj1/e;", "activityMessageTile", "Lkotlin/Function1;", "Lgj1/a;", "Lkotlin/ParameterName;", "name", "interaction", "", "i", "(Lfj1/e;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;I)V", "o", "Lkotlin/Function0;", "onDismiss", "k", "(Lfj1/e;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;I)V", "", "item", "u", "(Ljava/lang/String;Landroidx/compose/runtime/a;I)V", "", "showActionSheet", "activities_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: hj1.b0 */
/* loaded from: classes18.dex */
public final class C32196b0 {

    /* compiled from: ActivitySearchBanner.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: hj1.b0$a */
    public static final class a implements Function3<InterfaceC2006f1, InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ Mark f121073d;

        /* renamed from: e */
        public final /* synthetic */ Icon f121074e;

        /* renamed from: f */
        public final /* synthetic */ ActivityMessageCard f121075f;

        /* renamed from: g */
        public final /* synthetic */ Function1<AbstractC30192a, Unit> f121076g;

        /* JADX WARN: Multi-variable type inference failed */
        public a(Mark mark, Icon icon, ActivityMessageCard activityMessageCard, Function1<? super AbstractC30192a, Unit> function1) {
            this.f121073d = mark;
            this.f121074e = icon;
            this.f121075f = activityMessageCard;
            this.f121076g = function1;
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* renamed from: a */
        public final void m95387a(InterfaceC2006f1 it, InterfaceC3048a interfaceC3048a, int i14) {
            int i15;
            String str;
            Integer numM195972m;
            InterfaceC3048a interfaceC3048a2 = interfaceC3048a;
            Intrinsics.checkNotNullParameter(it, "it");
            if ((i14 & 17) == 16 && interfaceC3048a2.mo12229d()) {
                interfaceC3048a2.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(1412040987, i14, -1, "com.eg.shareduicomponents.activities.lx.srp.searchresults.presentation.ActivitySearchBanner.<anonymous> (ActivitySearchBanner.kt:66)");
            }
            InterfaceC3070c.Companion companion = InterfaceC3070c.INSTANCE;
            InterfaceC3070c.c cVarM12806i = companion.m12806i();
            Modifier.Companion companion2 = Modifier.INSTANCE;
            C18518c c18518c = C18518c.f60317a;
            int i16 = C18518c.f60318b;
            Modifier modifierM7573h = C2043r1.m7573h(C2043r1.m7561E(C1998d1.m7348k(companion2, c18518c.m48120B5(interfaceC3048a2, i16)), null, false, 3, null), 0.0f, 1, null);
            Mark mark = this.f121073d;
            Icon icon = this.f121074e;
            ActivityMessageCard activityMessageCard = this.f121075f;
            Function1<AbstractC30192a, Unit> function1 = this.f121076g;
            InterfaceC3321k0 interfaceC3321k0M7537b = C2032n1.m7537b(C2008g.f10113a.m7426g(), cVarM12806i, interfaceC3048a2, 48);
            int iM167445a = C53447i.m167445a(interfaceC3048a2, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048a2.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048a2, modifierM7573h);
            InterfaceC3377c.Companion companion3 = InterfaceC3377c.INSTANCE;
            Function0<InterfaceC3377c> function0M14357a = companion3.m14357a();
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
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7537b, companion3.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, companion3.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b = companion3.m14358b();
            if (interfaceC3048aM167455a.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
                interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
                interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
            }
            C53451i3.m167457c(interfaceC3048aM167455a, modifierM12883f, companion3.m14362f());
            C2038p1 c2038p1 = C2038p1.f10238a;
            String token = mark != null ? mark.getToken() : null;
            interfaceC3048a2.mo12271u(-1887263035);
            if (token == null) {
                numM195972m = null;
                i15 = 1;
                str = null;
            } else {
                i15 = 1;
                str = null;
                numM195972m = C62963h.m195972m(token, null, interfaceC3048a2, 0, 1);
            }
            interfaceC3048a2.mo12262r();
            String token2 = icon != null ? icon.getToken() : str;
            interfaceC3048a2.mo12271u(-1887261339);
            Integer numM195972m2 = token2 == null ? str : C62963h.m195972m(token2, str, interfaceC3048a2, 0, i15);
            interfaceC3048a2.mo12262r();
            if (numM195972m != null) {
                interfaceC3048a2.mo12271u(1624517052);
                C18430g0.m45932a(numM195972m.intValue(), C3519q2.m15206a(C2043r1.m7574i(companion2, c18518c.m48354f2(interfaceC3048a2, i16)), "SRPBannerMark"), mark.getDescription(), interfaceC3048a2, 0, 0);
                interfaceC3048a2.mo12262r();
            } else if (numM195972m2 != 0) {
                interfaceC3048a2.mo12271u(1624898445);
                Modifier modifierM6778d = C1882e.m6778d(C3080h.m12843a(C2043r1.m7587v(companion2, C42759h.m134762p(48)), C2329e.m8723g()), C71323b.m223039a(C18515R.color.icon__spotlight__info__background_color, interfaceC3048a2, 0), null, 2, null);
                InterfaceC3321k0 interfaceC3321k0M7207h = BoxKt.m7207h(companion.m12802e(), false);
                int iM167445a2 = C53447i.m167445a(interfaceC3048a2, 0);
                InterfaceC53486r interfaceC53486rMo12239i2 = interfaceC3048a2.mo12239i();
                Modifier modifierM12883f2 = C3093f.m12883f(interfaceC3048a2, modifierM6778d);
                Function0<InterfaceC3377c> function0M14357a2 = companion3.m14357a();
                if (interfaceC3048a2.mo12178E() == null) {
                    C53447i.m167447c();
                }
                interfaceC3048a2.mo12250n();
                if (interfaceC3048a2.getInserting()) {
                    interfaceC3048a2.mo12213V(function0M14357a2);
                } else {
                    interfaceC3048a2.mo12241j();
                }
                InterfaceC3048a interfaceC3048aM167455a2 = C53451i3.m167455a(interfaceC3048a2);
                C53451i3.m167457c(interfaceC3048aM167455a2, interfaceC3321k0M7207h, companion3.m14361e());
                C53451i3.m167457c(interfaceC3048aM167455a2, interfaceC53486rMo12239i2, companion3.m14363g());
                Function2<InterfaceC3377c, Integer, Unit> function2M14358b2 = companion3.m14358b();
                if (interfaceC3048aM167455a2.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a2.mo12199O(), Integer.valueOf(iM167445a2))) {
                    interfaceC3048aM167455a2.mo12187I(Integer.valueOf(iM167445a2));
                    interfaceC3048aM167455a2.mo12235g(Integer.valueOf(iM167445a2), function2M14358b2);
                }
                C53451i3.m167457c(interfaceC3048aM167455a2, modifierM12883f2, companion3.m14362f());
                C2024l c2024l = C2024l.f10204a;
                C18470y.m46501b(C71326e.m223049c(numM195972m2.intValue(), interfaceC3048a2, 0), C68031g.m213507b(icon.getSize()), C3519q2.m15206a(companion2, "SRPBannerIcon"), icon.getDescription(), C68032h.m213511b(icon.getTheme()), interfaceC3048a, 384, 0);
                interfaceC3048a2 = interfaceC3048a;
                interfaceC3048a2.mo12244l();
                interfaceC3048a2.mo12262r();
            } else {
                interfaceC3048a2.mo12271u(1625679211);
                interfaceC3048a2.mo12262r();
            }
            C2049t1.m7612a(C2043r1.m7557A(companion2, c18518c.m48128C5(interfaceC3048a2, i16)), interfaceC3048a2, 0);
            C32196b0.m95379o(activityMessageCard, function1, interfaceC3048a2, 0);
            interfaceC3048a2.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC2006f1 interfaceC2006f1, InterfaceC3048a interfaceC3048a, Integer num) {
            m95387a(interfaceC2006f1, interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* compiled from: ActivitySearchBanner.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: hj1.b0$b */
    public static final class b implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ List<String> f121077d;

        /* compiled from: LazyDsl.kt */
        @Metadata(m122959d1 = {"\u0000\f\n\u0002\b\u0002\n\u0002\u0010\u0001\n\u0002\b\u0003\u0010\u0005\u001a\u0004\u0018\u00010\u0002\"\u0004\b\u0000\u0010\u00002\u0006\u0010\u0001\u001a\u00028\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m122960d2 = {"T", "it", "", "invoke", "(Ljava/lang/Object;)Ljava/lang/Void;", "<anonymous>"}, m122961k = 3, m122962mv = {2, 0, 0})
        /* renamed from: hj1.b0$b$a */
        public static final class a extends Lambda implements Function1 {

            /* renamed from: d */
            public static final a f121078d = new a();

            public a() {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                return invoke((String) obj);
            }

            @Override // kotlin.jvm.functions.Function1
            public final Void invoke(String str) {
                return null;
            }
        }

        /* compiled from: LazyDsl.kt */
        @Metadata(m122959d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\u0010\u0006\u001a\u0004\u0018\u00010\u0003\"\u0004\b\u0000\u0010\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m122960d2 = {"T", "", LocalStatePropertyMutation.JSON_PROPERTY_INDEX, "", "invoke", "(I)Ljava/lang/Object;", "<anonymous>"}, m122961k = 3, m122962mv = {2, 0, 0})
        /* renamed from: hj1.b0$b$b, reason: collision with other inner class name */
        public static final class C89760b extends Lambda implements Function1<Integer, Object> {

            /* renamed from: d */
            public final /* synthetic */ Function1 f121079d;

            /* renamed from: e */
            public final /* synthetic */ List f121080e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C89760b(Function1 function1, List list) {
                super(1);
                this.f121079d = function1;
                this.f121080e = list;
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Integer num) {
                return invoke(num.intValue());
            }

            public final Object invoke(int i14) {
                return this.f121079d.invoke(this.f121080e.get(i14));
            }
        }

        /* compiled from: LazyDsl.kt */
        @Metadata(m122959d1 = {"\u0000\u0014\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\u0010\u0007\u001a\u00020\u0004\"\u0004\b\u0000\u0010\u0000*\u00020\u00012\u0006\u0010\u0003\u001a\u00020\u0002H\u000b¢\u0006\u0004\b\u0005\u0010\u0006"}, m122960d2 = {"T", "Landroidx/compose/foundation/lazy/c;", "", "it", "", "invoke", "(Landroidx/compose/foundation/lazy/c;ILandroidx/compose/runtime/a;I)V", "<anonymous>"}, m122961k = 3, m122962mv = {2, 0, 0})
        @SourceDebugExtension
        /* renamed from: hj1.b0$b$c */
        public static final class c extends Lambda implements Function4<InterfaceC2082c, Integer, InterfaceC3048a, Integer, Unit> {

            /* renamed from: d */
            public final /* synthetic */ List f121081d;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public c(List list) {
                super(4);
                this.f121081d = list;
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
                    C3049b.m12472S(-632812321, i16, -1, "androidx.compose.foundation.lazy.items.<anonymous> (LazyDsl.kt:152)");
                }
                String str = (String) this.f121081d.get(i14);
                interfaceC3048a.mo12271u(1033850970);
                C32196b0.m95385u(str, interfaceC3048a, 0);
                interfaceC3048a.mo12262r();
                if (C3049b.m12463J()) {
                    C3049b.m12471R();
                }
            }
        }

        public b(List<String> list) {
            this.f121077d = list;
        }

        /* renamed from: h */
        public static final Unit m95389h(List list, InterfaceC2252x LazyColumn) {
            Intrinsics.checkNotNullParameter(LazyColumn, "$this$LazyColumn");
            List listQ1 = CollectionsKt.m123352q1(list);
            LazyColumn.mo7967j(listQ1.size(), null, new C89760b(a.f121078d, listQ1), C76975c.m241306c(-632812321, true, new c(listQ1)));
            return Unit.f159932a;
        }

        /* renamed from: g */
        public final void m95390g(InterfaceC3048a interfaceC3048a, int i14) {
            if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(1539710824, i14, -1, "com.eg.shareduicomponents.activities.lx.srp.searchresults.presentation.BannerActionDialog.<anonymous>.<anonymous> (ActivitySearchBanner.kt:182)");
            }
            interfaceC3048a.mo12271u(1869763493);
            boolean zMo12203Q = interfaceC3048a.mo12203Q(this.f121077d);
            final List<String> list = this.f121077d;
            Object objMo12199O = interfaceC3048a.mo12199O();
            if (zMo12203Q || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new Function1() { // from class: hj1.c0
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return C32196b0.b.m95389h(list, (InterfaceC2252x) obj);
                    }
                };
                interfaceC3048a.mo12187I(objMo12199O);
            }
            interfaceC3048a.mo12262r();
            C2080b.m7739a(null, null, null, false, null, null, null, false, (Function1) objMo12199O, interfaceC3048a, 0, SuggestionResultType.REGION);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            m95390g(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* renamed from: i */
    public static final void m95373i(final ActivityMessageCard activityMessageCard, @NotNull final Function1<? super AbstractC30192a, Unit> interaction, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        ActivityMessageTile.Mark mark;
        ActivityMessageTile.Icon icon;
        Intrinsics.checkNotNullParameter(interaction, "interaction");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(1559302745);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12268t(activityMessageCard) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(interaction) ? 32 : 16;
        }
        if ((i15 & 19) == 18 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(1559302745, i15, -1, "com.eg.shareduicomponents.activities.lx.srp.searchresults.presentation.ActivitySearchBanner (ActivitySearchBanner.kt:57)");
            }
            Mark mark2 = null;
            Icon icon2 = (activityMessageCard == null || (icon = activityMessageCard.getIcon()) == null) ? null : icon.getIcon();
            if (activityMessageCard != null && (mark = activityMessageCard.getMark()) != null) {
                mark2 = mark.getMark();
            }
            C18436j.m46020j(true, C3519q2.m15206a(C1998d1.m7348k(Modifier.INSTANCE, C18518c.f60317a.m48112A5(interfaceC3048aMo12172C, C18518c.f60318b)), "ActivityMessageTile"), null, null, null, false, false, false, null, null, C76975c.m241308e(1412040987, true, new a(mark2, icon2, activityMessageCard, interaction), interfaceC3048aMo12172C, 54), interfaceC3048aMo12172C, 6, 6, 1020);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: hj1.u
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C32196b0.m95374j(activityMessageCard, interaction, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: j */
    public static final Unit m95374j(ActivityMessageCard activityMessageCard, Function1 function1, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m95373i(activityMessageCard, function1, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: k */
    public static final void m95375k(final ActivityMessageCard activityMessageCard, @NotNull final Function0<Unit> onDismiss, @NotNull final Function1<? super AbstractC30192a, Unit> interaction, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        ActivityMessageTile.Action action;
        ActivityMessageTile.First first;
        Intrinsics.checkNotNullParameter(onDismiss, "onDismiss");
        Intrinsics.checkNotNullParameter(interaction, "interaction");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(1366646694);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12268t(activityMessageCard) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(onDismiss) ? 32 : 16;
        }
        if ((i14 & 384) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(interaction) ? 256 : 128;
        }
        if ((i15 & 147) == 146 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(1366646694, i15, -1, "com.eg.shareduicomponents.activities.lx.srp.searchresults.presentation.BannerActionDialog (ActivitySearchBanner.kt:167)");
            }
            ActivityMessageTile.ClickAction clickAction = (activityMessageCard == null || (action = activityMessageCard.getAction()) == null || (first = action.getFirst()) == null) ? null : first.getClickAction();
            if ((clickAction != null ? clickAction.getActivityPopupClickAction() : null) != null) {
                ActivityPopupClickAction activityPopupClickAction = clickAction.getActivityPopupClickAction();
                List<String> listM251180a = activityPopupClickAction.m251180a();
                interfaceC3048aMo12172C.mo12271u(286709806);
                int i16 = i15 & 112;
                boolean z14 = i16 == 32;
                Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
                if (z14 || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                    objMo12199O = new Function0() { // from class: hj1.y
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return C32196b0.m95376l(onDismiss);
                        }
                    };
                    interfaceC3048aMo12172C.mo12187I(objMo12199O);
                }
                Function0 function0 = (Function0) objMo12199O;
                interfaceC3048aMo12172C.mo12262r();
                String title = activityPopupClickAction.getTitle();
                if (title == null) {
                    title = "";
                }
                String str = title;
                interfaceC3048aMo12172C.mo12271u(286712786);
                boolean z15 = i16 == 32;
                Object objMo12199O2 = interfaceC3048aMo12172C.mo12199O();
                if (z15 || objMo12199O2 == InterfaceC3048a.INSTANCE.m12453a()) {
                    objMo12199O2 = new Function0() { // from class: hj1.z
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return C32196b0.m95377m(onDismiss);
                        }
                    };
                    interfaceC3048aMo12172C.mo12187I(objMo12199O2);
                }
                interfaceC3048aMo12172C.mo12262r();
                C87006f.m273043a(null, null, function0, new AbstractC7990d.e(str, (Function0) objMo12199O2, null, null, null, null, false, C76975c.m241308e(1539710824, true, new b(listM251180a), interfaceC3048aMo12172C, 54), 124, null), false, interfaceC3048aMo12172C, (AbstractC7990d.e.f41035o << 9) | 24576, 3);
            }
            if (clickAction != null && clickAction.getActivityPopupClickAction() != null) {
                interaction.invoke(new AbstractC30192a.c(clickAction));
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: hj1.a0
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C32196b0.m95378n(activityMessageCard, onDismiss, interaction, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: l */
    public static final Unit m95376l(Function0 function0) {
        function0.invoke();
        return Unit.f159932a;
    }

    /* renamed from: m */
    public static final Unit m95377m(Function0 function0) {
        function0.invoke();
        return Unit.f159932a;
    }

    /* renamed from: n */
    public static final Unit m95378n(ActivityMessageCard activityMessageCard, Function0 function0, Function1 function1, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m95375k(activityMessageCard, function0, function1, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: o */
    public static final void m95379o(final ActivityMessageCard activityMessageCard, @NotNull final Function1<? super AbstractC30192a, Unit> interaction, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        ActivityMessageTile.Action action;
        ActivityMessageTile.First first;
        Intrinsics.checkNotNullParameter(interaction, "interaction");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-1740285653);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12268t(activityMessageCard) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(interaction) ? 32 : 16;
        }
        if ((i15 & 19) == 18 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1740285653, i15, -1, "com.eg.shareduicomponents.activities.lx.srp.searchresults.presentation.BannerContent (ActivitySearchBanner.kt:115)");
            }
            interfaceC3048aMo12172C.mo12271u(988075225);
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            InterfaceC3048a.Companion companion = InterfaceC3048a.INSTANCE;
            String text = null;
            if (objMo12199O == companion.m12453a()) {
                objMo12199O = C53513x2.m167685f(Boolean.FALSE, null, 2, null);
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            final InterfaceC53449i1 interfaceC53449i1 = (InterfaceC53449i1) objMo12199O;
            interfaceC3048aMo12172C.mo12262r();
            interfaceC3048aMo12172C.mo12271u(988076651);
            if (m95382r(interfaceC53449i1)) {
                interfaceC3048aMo12172C.mo12271u(988080626);
                Object objMo12199O2 = interfaceC3048aMo12172C.mo12199O();
                if (objMo12199O2 == companion.m12453a()) {
                    objMo12199O2 = new Function0() { // from class: hj1.v
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return C32196b0.m95384t(interfaceC53449i1);
                        }
                    };
                    interfaceC3048aMo12172C.mo12187I(objMo12199O2);
                }
                interfaceC3048aMo12172C.mo12262r();
                m95375k(activityMessageCard, (Function0) objMo12199O2, interaction, interfaceC3048aMo12172C, ((i15 << 3) & 896) | (i15 & 14) | 48);
            }
            interfaceC3048aMo12172C.mo12262r();
            Modifier.Companion companion2 = Modifier.INSTANCE;
            InterfaceC3321k0 interfaceC3321k0M7539a = C2036p.m7539a(C2008g.f10113a.m7427h(), InterfaceC3070c.INSTANCE.m12808k(), interfaceC3048aMo12172C, 0);
            int iM167445a = C53447i.m167445a(interfaceC3048aMo12172C, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048aMo12172C.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048aMo12172C, companion2);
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
            ActivityMessageTile.Title title = activityMessageCard != null ? activityMessageCard.getTitle() : null;
            interfaceC3048aMo12172C.mo12271u(-2036272375);
            if (title != null) {
                C18400a1.m45685a(null, new EGDSTypographyAttributes(String.valueOf(title.getText()), null, true, null, null, 0, 58, null), AbstractC52077e.h.f208223b, interfaceC3048aMo12172C, (EGDSTypographyAttributes.f58720g << 3) | (AbstractC52077e.h.f208232k << 6), 1);
            }
            interfaceC3048aMo12172C.mo12262r();
            ActivityMessageTile.Subtitle subtitle = activityMessageCard != null ? activityMessageCard.getSubtitle() : null;
            interfaceC3048aMo12172C.mo12271u(-2036262281);
            if (subtitle != null) {
                C18400a1.m45685a(null, new EGDSTypographyAttributes(String.valueOf(subtitle.getText()), null, true, null, null, 0, 58, null), AbstractC52077e.q.f208310b, interfaceC3048aMo12172C, (EGDSTypographyAttributes.f58720g << 3) | (AbstractC52077e.q.f208319k << 6), 1);
            }
            interfaceC3048aMo12172C.mo12262r();
            if (activityMessageCard != null && (action = activityMessageCard.getAction()) != null && (first = action.getFirst()) != null) {
                text = first.getText();
            }
            String str = text;
            interfaceC3048aMo12172C.mo12271u(-2036251283);
            if (str != null) {
                AbstractC52073a.c cVar = new AbstractC52073a.c(null, EnumC52075c.f208138i, 0, null, 13, null);
                Modifier modifierM7352o = C1998d1.m7352o(companion2, 0.0f, C18518c.f60317a.m48112A5(interfaceC3048aMo12172C, C18518c.f60318b), 0.0f, 0.0f, 13, null);
                interfaceC3048aMo12172C.mo12271u(-803005381);
                Object objMo12199O3 = interfaceC3048aMo12172C.mo12199O();
                if (objMo12199O3 == companion.m12453a()) {
                    objMo12199O3 = new Function0() { // from class: hj1.w
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return C32196b0.m95380p(interfaceC53449i1);
                        }
                    };
                    interfaceC3048aMo12172C.mo12187I(objMo12199O3);
                }
                interfaceC3048aMo12172C.mo12262r();
                C18465v0.m46468a(str, cVar, C2258n.m8471d(modifierM7352o, false, null, null, (Function0) objMo12199O3, 7, null), 0, 0, null, interfaceC3048aMo12172C, AbstractC52073a.c.f208127f << 3, 56);
                interfaceC3048aMo12172C = interfaceC3048aMo12172C;
            }
            interfaceC3048aMo12172C.mo12262r();
            interfaceC3048aMo12172C.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: hj1.x
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C32196b0.m95381q(activityMessageCard, interaction, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: p */
    public static final Unit m95380p(InterfaceC53449i1 interfaceC53449i1) {
        m95383s(interfaceC53449i1, true);
        return Unit.f159932a;
    }

    /* renamed from: q */
    public static final Unit m95381q(ActivityMessageCard activityMessageCard, Function1 function1, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m95379o(activityMessageCard, function1, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: r */
    public static final boolean m95382r(InterfaceC53449i1<Boolean> interfaceC53449i1) {
        return interfaceC53449i1.getValue().booleanValue();
    }

    /* renamed from: s */
    public static final void m95383s(InterfaceC53449i1<Boolean> interfaceC53449i1, boolean z14) {
        interfaceC53449i1.setValue(Boolean.valueOf(z14));
    }

    /* renamed from: t */
    public static final Unit m95384t(InterfaceC53449i1 interfaceC53449i1) {
        m95383s(interfaceC53449i1, false);
        return Unit.f159932a;
    }

    /* renamed from: u */
    public static final void m95385u(@NotNull final String item, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        InterfaceC3048a interfaceC3048a2;
        Intrinsics.checkNotNullParameter(item, "item");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-961154856);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12268t(item) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i15 & 3) == 2 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            interfaceC3048a2 = interfaceC3048aMo12172C;
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-961154856, i15, -1, "com.eg.shareduicomponents.activities.lx.srp.searchresults.presentation.Messages (ActivitySearchBanner.kt:198)");
            }
            interfaceC3048a2 = interfaceC3048aMo12172C;
            C18400a1.m45685a(null, new EGDSTypographyAttributes(item, null, false, null, null, 0, 62, null), AbstractC52077e.q.f208310b, interfaceC3048a2, (EGDSTypographyAttributes.f58720g << 3) | (AbstractC52077e.q.f208319k << 6), 1);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048a2.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: hj1.t
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C32196b0.m95386v(item, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: v */
    public static final Unit m95386v(String str, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m95385u(str, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }
}
