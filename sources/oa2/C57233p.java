package oa2;

import af.InsurtechPostBookViewResolutionQuery;
import androidx.compose.foundation.C2258n;
import androidx.compose.foundation.layout.C1998d1;
import androidx.compose.foundation.layout.C2043r1;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.platform.C3519q2;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import cf.HttpURI;
import cf.InsurtechBasicErrorTemplate;
import cf.InsurtechPostBookData;
import cf.InsurtechPostBookModule;
import cf.InsurtechPostBookResponse;
import cf.InsurtechPostBookStandardMessagingCard;
import cf.InsurtechResourceLinkAction;
import cf.InsurtechSectionDetail;
import com.expediagroup.egds.components.core.composables.C18436j;
import com.expediagroup.egds.tokens.C18518c;
import com.p063eg.clickstream.schema_v5.Event;
import io.ably.lib.transport.Defaults;
import java.util.Iterator;
import java.util.List;
import kotlin.C20520z;
import kotlin.C53512x1;
import kotlin.C53513x2;
import kotlin.InterfaceC53426d3;
import kotlin.InterfaceC53449i1;
import kotlin.InterfaceC53450i2;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.reflect.KFunction;
import l92.C43314e;
import nu.InsurtechClickstreamAnalyticsData;
import org.jetbrains.annotations.NotNull;
import p415lq.UIGraphicFragment;
import p658v0.C76975c;
import p659v1.C77028m;
import p659v1.C77035t;
import p659v1.InterfaceC77038w;
import rz2.C66903q;
import s92.C68096f;
import sb3.EGDSCardAttributes;
import sb3.EGDSCardContent;
import sb3.EnumC68177b;
import sb3.EnumC68178c;
import tz2.InterfaceC74590v;
import tz2.InterfaceC74591w;
import uz2.AbstractC76863d;

/* compiled from: InsurancePostBookContentView.kt */
@Metadata(m122959d1 = {"\u0000r\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\u001a-\u0010\u0007\u001a\u00020\u00062\u0012\u0010\u0003\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00020\u00010\u00002\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0007¢\u0006\u0004\b\u0007\u0010\b\u001a5\u0010\u0011\u001a\u00020\u00062\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\t2\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0010\u001a\u00020\u0004H\u0003¢\u0006\u0004\b\u0011\u0010\u0012\u001a'\u0010\u0015\u001a\u00020\u00062\u0006\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0010\u001a\u00020\u0004H\u0003¢\u0006\u0004\b\u0015\u0010\u0016\u001a!\u0010\u0019\u001a\u00020\u00062\u0006\u0010\u0014\u001a\u00020\u00132\b\b\u0002\u0010\u0018\u001a\u00020\u0017H\u0003¢\u0006\u0004\b\u0019\u0010\u001a\u001a\u0019\u0010\u001d\u001a\u00020\u00062\b\u0010\u001c\u001a\u0004\u0018\u00010\u001bH\u0003¢\u0006\u0004\b\u001d\u0010\u001e\u001a)\u0010#\u001a\u00020\u00062\u0006\u0010 \u001a\u00020\u001f2\u0006\u0010\"\u001a\u00020!2\b\b\u0002\u0010\u0018\u001a\u00020\u0017H\u0003¢\u0006\u0004\b#\u0010$\u001a\u0019\u0010&\u001a\u00020\u00062\b\u0010%\u001a\u0004\u0018\u00010\u001bH\u0003¢\u0006\u0004\b&\u0010\u001e\" \u0010*\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\t*\u00020'8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b(\u0010)\"\u001a\u0010.\u001a\u0004\u0018\u00010\u0004*\u00020+8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b,\u0010-\" \u00102\u001a\n\u0012\u0004\u0012\u00020/\u0018\u00010\t*\u00020+8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b0\u00101¨\u00064²\u0006\u0010\u00103\u001a\u0004\u0018\u00010\u00048\n@\nX\u008a\u008e\u0002"}, m122960d2 = {"Ln0/d3;", "Luz2/d;", "Laf/a$b;", "state", "", "referredSource", "", "H", "(Ln0/d3;Ljava/lang/String;Landroidx/compose/runtime/a;I)V", "", "Lcf/y$a;", "data", "Lcf/g0$c;", "module", "Ltz2/v;", "tracking", "pageName", "J", "(Ljava/util/List;Lcf/g0$c;Ltz2/v;Ljava/lang/String;Landroidx/compose/runtime/a;I)V", "Lcf/l0;", "insurtechStandardMessagingCardFragment", "A", "(Lcf/l0;Ltz2/v;Ljava/lang/String;Landroidx/compose/runtime/a;I)V", "", "clearIndividualSemantics", "y", "(Lcf/l0;ZLandroidx/compose/runtime/a;II)V", "Llq/fi;", "insurancePostBookCardLeftIcon", Defaults.ABLY_VERSION_PARAM, "(Llq/fi;Landroidx/compose/runtime/a;I)V", "Landroidx/compose/ui/Modifier;", "modifier", "Lcf/l0$b;", "insurtechStandardMessagingCard", "p", "(Landroidx/compose/ui/Modifier;Lcf/l0$b;ZLandroidx/compose/runtime/a;II)V", "trailingIcon", "L", "Lcf/g0;", "R", "(Lcf/g0;)Ljava/util/List;", "insurtechPostBookData", "Lcf/l0$c;", "S", "(Lcf/l0$c;)Ljava/lang/String;", "value", "Lcf/r0$c;", "Q", "(Lcf/l0$c;)Ljava/util/List;", "egClickStreamAnalytics", "webViewUrl", "insurtech_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: oa2.p */
/* loaded from: classes19.dex */
public final class C57233p {

    /* compiled from: InsurancePostBookContentView.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: oa2.p$a */
    public static final class a implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ InsurtechPostBookStandardMessagingCard f227062d;

        public a(InsurtechPostBookStandardMessagingCard insurtechPostBookStandardMessagingCard) {
            this.f227062d = insurtechPostBookStandardMessagingCard;
        }

        /* renamed from: a */
        public final void m178440a(InterfaceC3048a interfaceC3048a, int i14) {
            if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(-542255443, i14, -1, "com.eg.shareduicomponents.insurtech.postbook.InsurancePostBookCardView.<anonymous> (InsurancePostBookContentView.kt:183)");
            }
            C57233p.m178438y(this.f227062d, true, interfaceC3048a, 48, 0);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            m178440a(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* compiled from: InsurancePostBookContentView.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: oa2.p$b */
    public /* synthetic */ class b extends FunctionReferenceImpl implements Function0<Unit> {

        /* renamed from: d */
        public final /* synthetic */ InterfaceC53449i1<String> f227063d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(InterfaceC53449i1<String> interfaceC53449i1) {
            super(0, Intrinsics.Kotlin.class, "closeWebView", "InsurancePostBookCardView$closeWebView(Landroidx/compose/runtime/MutableState;)V", 0);
            this.f227063d = interfaceC53449i1;
        }

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f159932a;
        }

        /* renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            C57233p.m178396B(this.f227063d);
        }
    }

    /* renamed from: A */
    public static final void m178395A(final InsurtechPostBookStandardMessagingCard insurtechPostBookStandardMessagingCard, final InterfaceC74590v interfaceC74590v, final String str, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-419466756);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(insurtechPostBookStandardMessagingCard) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(interfaceC74590v) ? 32 : 16;
        }
        if ((i14 & 384) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12268t(str) ? 256 : 128;
        }
        if ((i15 & 147) == 146 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-419466756, i15, -1, "com.eg.shareduicomponents.insurtech.postbook.InsurancePostBookCardView (InsurancePostBookContentView.kt:136)");
            }
            interfaceC3048aMo12172C.mo12271u(431904065);
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            InterfaceC3048a.Companion companion = InterfaceC3048a.INSTANCE;
            if (objMo12199O == companion.m12453a()) {
                objMo12199O = C53513x2.m167685f(null, null, 2, null);
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            final InterfaceC53449i1 interfaceC53449i1 = (InterfaceC53449i1) objMo12199O;
            interfaceC3048aMo12172C.mo12262r();
            interfaceC3048aMo12172C.mo12271u(431906674);
            C20520z c20520z = new C20520z();
            int i16 = C20520z.f70476c;
            c20520z.m59846d(interfaceC3048aMo12172C, i16);
            interfaceC3048aMo12172C.mo12262r();
            String heading = insurtechPostBookStandardMessagingCard.getCard().getHeading();
            if (heading == null) {
                heading = "";
            }
            String message = insurtechPostBookStandardMessagingCard.getCard().getMessage();
            if (message.length() <= 0) {
                message = null;
            }
            String str2 = message != null ? message : "";
            StringBuilder sb4 = new StringBuilder();
            sb4.append(heading);
            if (str2.length() > 0) {
                if (sb4.length() > 0) {
                    sb4.append(", ");
                }
                sb4.append(str2);
            }
            sb4.append(", link");
            final String string = sb4.toString();
            Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
            Modifier modifierM7352o = C1998d1.m7352o(C2043r1.m7573h(C3519q2.m15206a(Modifier.INSTANCE, "InsurancePostBookCard"), 0.0f, 1, null), 0.0f, C18518c.f60317a.m48183J4(interfaceC3048aMo12172C, C18518c.f60318b), 0.0f, 0.0f, 13, null);
            interfaceC3048aMo12172C.mo12271u(431932334);
            boolean zMo12268t = interfaceC3048aMo12172C.mo12268t(string);
            Object objMo12199O2 = interfaceC3048aMo12172C.mo12199O();
            if (zMo12268t || objMo12199O2 == companion.m12453a()) {
                objMo12199O2 = new Function1() { // from class: oa2.h
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return C57233p.m178399E(string, (InterfaceC77038w) obj);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O2);
            }
            interfaceC3048aMo12172C.mo12262r();
            Modifier modifierM241497e = C77028m.m241497e(modifierM7352o, true, (Function1) objMo12199O2);
            interfaceC3048aMo12172C.mo12271u(431936223);
            boolean zMo12203Q = ((i15 & 896) == 256) | interfaceC3048aMo12172C.mo12203Q(insurtechPostBookStandardMessagingCard) | interfaceC3048aMo12172C.mo12203Q(interfaceC74590v);
            Object objMo12199O3 = interfaceC3048aMo12172C.mo12199O();
            if (zMo12203Q || objMo12199O3 == companion.m12453a()) {
                objMo12199O3 = new Function0() { // from class: oa2.i
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return C57233p.m178400F(insurtechPostBookStandardMessagingCard, str, interfaceC74590v, interfaceC53449i1);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O3);
            }
            interfaceC3048aMo12172C.mo12262r();
            C18436j.m46018h(new EGDSCardAttributes(new EGDSCardContent(false, null, C76975c.m241308e(-542255443, true, new a(insurtechPostBookStandardMessagingCard), interfaceC3048aMo12172C, 54), 2, null), EnumC68177b.f272713e, null, null, EnumC68178c.f272728e, false, false, 76, null), C2258n.m8471d(modifierM241497e, false, null, null, (Function0) objMo12199O3, 7, null), null, interfaceC3048aMo12172C, EGDSCardAttributes.f272704i, 4);
            String strM178397C = m178397C(interfaceC53449i1);
            if (strM178397C != null) {
                interfaceC3048aMo12172C.mo12271u(-1542786515);
                Object objMo12199O4 = interfaceC3048aMo12172C.mo12199O();
                if (objMo12199O4 == companion.m12453a()) {
                    objMo12199O4 = new b(interfaceC53449i1);
                    interfaceC3048aMo12172C.mo12187I(objMo12199O4);
                }
                interfaceC3048aMo12172C.mo12262r();
                C68096f.m213731o(strM178397C, c20520z, (Function0) ((KFunction) objMo12199O4), interfaceC3048aMo12172C, (i16 << 3) | 384);
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: oa2.j
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C57233p.m178401G(insurtechPostBookStandardMessagingCard, interfaceC74590v, str, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: B */
    public static final void m178396B(InterfaceC53449i1<String> interfaceC53449i1) {
        m178398D(interfaceC53449i1, null);
    }

    /* renamed from: C */
    public static final String m178397C(InterfaceC53449i1<String> interfaceC53449i1) {
        return interfaceC53449i1.getValue();
    }

    /* renamed from: D */
    public static final void m178398D(InterfaceC53449i1<String> interfaceC53449i1, String str) {
        interfaceC53449i1.setValue(str);
    }

    /* renamed from: E */
    public static final Unit m178399E(String str, InterfaceC77038w semantics) {
        Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
        C77035t.m241632d0(semantics, str);
        return Unit.f159932a;
    }

    /* renamed from: F */
    public static final Unit m178400F(InsurtechPostBookStandardMessagingCard insurtechPostBookStandardMessagingCard, String str, InterfaceC74590v interfaceC74590v, InterfaceC53449i1 interfaceC53449i1) {
        List<InsurtechResourceLinkAction.EgClickStreamAnalytic> listM178411Q;
        InsurtechPostBookStandardMessagingCard.CardAction cardAction = insurtechPostBookStandardMessagingCard.getCardAction();
        String strM178413S = cardAction != null ? m178413S(cardAction) : null;
        InsurtechPostBookStandardMessagingCard.CardAction cardAction2 = insurtechPostBookStandardMessagingCard.getCardAction();
        if (cardAction2 != null && (listM178411Q = m178411Q(cardAction2)) != null) {
            Iterator<T> it = listM178411Q.iterator();
            while (it.hasNext()) {
                InsurtechClickstreamAnalyticsData insurtechClickstreamAnalyticsData = ((InsurtechResourceLinkAction.EgClickStreamAnalytic) it.next()).getInsurtechClickstreamAnalyticsData();
                Event eventM178461a = C57241x.f227094a.m178461a("insurance_link.selected", str);
                if (eventM178461a != null) {
                    interfaceC74590v.track(eventM178461a, insurtechClickstreamAnalyticsData.getPayload());
                }
            }
        }
        if (strM178413S != null) {
            m178398D(interfaceC53449i1, strM178413S);
        }
        return Unit.f159932a;
    }

    /* renamed from: G */
    public static final Unit m178401G(InsurtechPostBookStandardMessagingCard insurtechPostBookStandardMessagingCard, InterfaceC74590v interfaceC74590v, String str, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m178395A(insurtechPostBookStandardMessagingCard, interfaceC74590v, str, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: H */
    public static final void m178402H(@NotNull final InterfaceC53426d3<? extends AbstractC76863d<InsurtechPostBookViewResolutionQuery.Data>> state, final String str, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        InsurtechBasicErrorTemplate insurtechBasicErrorTemplate;
        List<InsurtechBasicErrorTemplate.EgClickStreamAnalytic> listM33304b;
        InsurtechPostBookViewResolutionQuery.InsurtechPostBookWithViewResolution insurtechPostBookWithViewResolution;
        InsurtechPostBookResponse insurtechPostBookResponse;
        InsurtechPostBookViewResolutionQuery.InsurtechPostBookWithViewResolution insurtechPostBookWithViewResolution2;
        InsurtechPostBookViewResolutionQuery.InsurtechPostBookWithViewResolution insurtechPostBookWithViewResolution3;
        Intrinsics.checkNotNullParameter(state, "state");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(1563014262);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12268t(state) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12268t(str) ? 32 : 16;
        }
        if ((i15 & 19) == 18 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(1563014262, i15, -1, "com.eg.shareduicomponents.insurtech.postbook.InsurancePostBookContentView (InsurancePostBookContentView.kt:57)");
            }
            Object objMo12231e = interfaceC3048aMo12172C.mo12231e(C66903q.m209722U());
            if (objMo12231e == null) {
                throw new IllegalArgumentException("Required value was null.");
            }
            InterfaceC74590v tracking = ((InterfaceC74591w) objMo12231e).getTracking();
            String str2 = str == null ? "trip overview" : str;
            AbstractC76863d<InsurtechPostBookViewResolutionQuery.Data> value = state.getValue();
            InsurtechPostBookResponse.Error error = null;
            insurtechPostBookResponse = null;
            InsurtechPostBookResponse insurtechPostBookResponse2 = null;
            insurtechPostBookResponse = null;
            InsurtechPostBookResponse insurtechPostBookResponse3 = null;
            error = null;
            error = null;
            if (value instanceof AbstractC76863d.Loading) {
                interfaceC3048aMo12172C.mo12271u(842631728);
                Event eventM178461a = C57241x.f227094a.m178461a("insurance_module.initiated", str2);
                if (eventM178461a != null) {
                    tracking.track(eventM178461a, str2);
                }
                InsurtechPostBookViewResolutionQuery.Data dataMo240752a = state.getValue().mo240752a();
                if (dataMo240752a != null && (insurtechPostBookWithViewResolution3 = dataMo240752a.getInsurtechPostBookWithViewResolution()) != null) {
                    insurtechPostBookResponse2 = insurtechPostBookWithViewResolution3.getInsurtechPostBookResponse();
                }
                if (insurtechPostBookResponse2 != null) {
                    InsurtechPostBookResponse insurtechPostBookResponse4 = insurtechPostBookResponse2;
                    List<InsurtechPostBookData.Card> listM178412R = m178412R(insurtechPostBookResponse4);
                    List<InsurtechPostBookResponse.Module> listM33201c = insurtechPostBookResponse4.m33201c();
                    interfaceC3048aMo12172C.mo12271u(1551213861);
                    List<InsurtechPostBookData.Card> list = listM178412R;
                    if (list != null && !list.isEmpty() && listM33201c != null && !listM33201c.isEmpty()) {
                        m178404J(listM178412R, (InsurtechPostBookResponse.Module) CollectionsKt.m123361v0(listM33201c), tracking, str2, interfaceC3048aMo12172C, 0);
                    }
                    interfaceC3048aMo12172C.mo12262r();
                    Unit unit = Unit.f159932a;
                }
                interfaceC3048aMo12172C.mo12262r();
            } else if (value instanceof AbstractC76863d.Success) {
                interfaceC3048aMo12172C.mo12271u(843229842);
                InsurtechPostBookViewResolutionQuery.Data dataMo240752a2 = state.getValue().mo240752a();
                if (dataMo240752a2 != null && (insurtechPostBookWithViewResolution2 = dataMo240752a2.getInsurtechPostBookWithViewResolution()) != null) {
                    insurtechPostBookResponse3 = insurtechPostBookWithViewResolution2.getInsurtechPostBookResponse();
                }
                if (insurtechPostBookResponse3 != null) {
                    InsurtechPostBookResponse insurtechPostBookResponse5 = insurtechPostBookResponse3;
                    List<InsurtechPostBookData.Card> listM178412R2 = m178412R(insurtechPostBookResponse5);
                    List<InsurtechPostBookResponse.Module> listM33201c2 = insurtechPostBookResponse5.m33201c();
                    interfaceC3048aMo12172C.mo12271u(1551228133);
                    List<InsurtechPostBookData.Card> list2 = listM178412R2;
                    if (list2 != null && !list2.isEmpty() && listM33201c2 != null && !listM33201c2.isEmpty()) {
                        m178404J(listM178412R2, (InsurtechPostBookResponse.Module) CollectionsKt.m123361v0(listM33201c2), tracking, str2, interfaceC3048aMo12172C, 0);
                    }
                    interfaceC3048aMo12172C.mo12262r();
                    Unit unit2 = Unit.f159932a;
                }
                interfaceC3048aMo12172C.mo12262r();
            } else {
                if (!(value instanceof AbstractC76863d.Error)) {
                    interfaceC3048aMo12172C.mo12271u(1551201852);
                    interfaceC3048aMo12172C.mo12262r();
                    throw new NoWhenBranchMatchedException();
                }
                interfaceC3048aMo12172C.mo12271u(843677916);
                interfaceC3048aMo12172C.mo12262r();
                AbstractC76863d<InsurtechPostBookViewResolutionQuery.Data> value2 = state.getValue();
                Intrinsics.m123813h(value2, "null cannot be cast to non-null type com.eg.shareduicore.services.EGResult.Error<com.bex.graphqlmodels.insurance.InsurtechPostBookViewResolutionQuery.Data>");
                InsurtechPostBookViewResolutionQuery.Data data = (InsurtechPostBookViewResolutionQuery.Data) ((AbstractC76863d.Error) value2).mo240752a();
                if (data != null && (insurtechPostBookWithViewResolution = data.getInsurtechPostBookWithViewResolution()) != null && (insurtechPostBookResponse = insurtechPostBookWithViewResolution.getInsurtechPostBookResponse()) != null) {
                    error = insurtechPostBookResponse.getError();
                }
                if (error != null && (insurtechBasicErrorTemplate = error.getInsurtechBasicErrorTemplate()) != null && (listM33304b = insurtechBasicErrorTemplate.m33304b()) != null) {
                    Iterator<T> it = listM33304b.iterator();
                    while (it.hasNext()) {
                        InsurtechClickstreamAnalyticsData insurtechClickstreamAnalyticsData = ((InsurtechBasicErrorTemplate.EgClickStreamAnalytic) it.next()).getInsurtechClickstreamAnalyticsData();
                        Event eventM178461a2 = C57241x.f227094a.m178461a("insurance_module.failed", str2);
                        if (eventM178461a2 != null) {
                            tracking.track(eventM178461a2, insurtechClickstreamAnalyticsData.getPayload());
                        }
                    }
                }
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: oa2.a
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C57233p.m178403I(state, str, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: I */
    public static final Unit m178403I(InterfaceC53426d3 interfaceC53426d3, String str, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m178402H(interfaceC53426d3, str, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: J */
    public static final void m178404J(final List<InsurtechPostBookData.Card> list, final InsurtechPostBookResponse.Module module, final InterfaceC74590v interfaceC74590v, final String str, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        Object next;
        List<InsurtechPostBookModule.View> listM33154c;
        InsurtechPostBookModule.View view;
        List<InsurtechPostBookModule.Section> listM33161c;
        InsurtechPostBookModule.Section section;
        InsurtechSectionDetail insurtechSectionDetail;
        List<InsurtechPostBookModule.View> listM33154c2;
        InsurtechPostBookModule.View view2;
        List<InsurtechPostBookModule.Analytic> listM33159a;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-328885278);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(list) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(module) ? 32 : 16;
        }
        if ((i14 & 384) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(interfaceC74590v) ? 256 : 128;
        }
        if ((i14 & 3072) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12268t(str) ? 2048 : 1024;
        }
        if ((i15 & 1171) == 1170 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-328885278, i15, -1, "com.eg.shareduicomponents.insurtech.postbook.InsurancePostBookSuccessView (InsurancePostBookContentView.kt:106)");
            }
            InsurtechPostBookModule insurtechPostBookModule = module.getInsurtechPostBookModule();
            if (insurtechPostBookModule != null && (listM33154c2 = insurtechPostBookModule.m33154c()) != null && (view2 = (InsurtechPostBookModule.View) CollectionsKt.firstOrNull(listM33154c2)) != null && (listM33159a = view2.m33159a()) != null) {
                Iterator<T> it = listM33159a.iterator();
                while (it.hasNext()) {
                    InsurtechClickstreamAnalyticsData insurtechClickstreamAnalyticsData = ((InsurtechPostBookModule.Analytic) it.next()).getInsurtechClickstreamAnalyticsData();
                    Event eventM178461a = C57241x.f227094a.m178461a("insurance_module.presented", str);
                    if (eventM178461a != null) {
                        interfaceC74590v.track(eventM178461a, insurtechClickstreamAnalyticsData.getPayload());
                    }
                }
            }
            InsurtechPostBookModule insurtechPostBookModule2 = module.getInsurtechPostBookModule();
            String id4 = (insurtechPostBookModule2 == null || (listM33154c = insurtechPostBookModule2.m33154c()) == null || (view = (InsurtechPostBookModule.View) CollectionsKt.firstOrNull(listM33154c)) == null || (listM33161c = view.m33161c()) == null || (section = (InsurtechPostBookModule.Section) CollectionsKt.firstOrNull(listM33161c)) == null || (insurtechSectionDetail = section.getInsurtechSectionDetail()) == null) ? null : insurtechSectionDetail.getId();
            Iterator<T> it4 = list.iterator();
            while (true) {
                if (!it4.hasNext()) {
                    next = null;
                    break;
                } else {
                    next = it4.next();
                    if (Intrinsics.m123810e(((InsurtechPostBookData.Card) next).getId(), id4)) {
                        break;
                    }
                }
            }
            InsurtechPostBookData.Card card = (InsurtechPostBookData.Card) next;
            InsurtechPostBookStandardMessagingCard insurtechPostBookStandardMessagingCard = card != null ? card.getInsurtechPostBookStandardMessagingCard() : null;
            if (insurtechPostBookStandardMessagingCard != null) {
                m178395A(insurtechPostBookStandardMessagingCard, interfaceC74590v, str, interfaceC3048aMo12172C, (i15 >> 3) & 1008);
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: oa2.g
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C57233p.m178405K(list, module, interfaceC74590v, str, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: K */
    public static final Unit m178405K(List list, InsurtechPostBookResponse.Module module, InterfaceC74590v interfaceC74590v, String str, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m178404J(list, module, interfaceC74590v, str, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: L */
    public static final void m178406L(UIGraphicFragment uIGraphicFragment, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        final UIGraphicFragment uIGraphicFragment2;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-1255195102);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(uIGraphicFragment) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i15 & 3) == 2 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            uIGraphicFragment2 = uIGraphicFragment;
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1255195102, i15, -1, "com.eg.shareduicomponents.insurtech.postbook.TrailingIcon (InsurancePostBookContentView.kt:293)");
            }
            if (uIGraphicFragment == null) {
                uIGraphicFragment2 = uIGraphicFragment;
            } else {
                Modifier modifierM15206a = C3519q2.m15206a(C1998d1.m7350m(Modifier.INSTANCE, C18518c.f60317a.m48516z4(interfaceC3048aMo12172C, C18518c.f60318b), 0.0f, 2, null), "InsurancePostBookCardTrailingIcon");
                interfaceC3048aMo12172C.mo12271u(143361359);
                Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
                if (objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                    objMo12199O = new Function1() { // from class: oa2.e
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return C57233p.m178407M((InterfaceC77038w) obj);
                        }
                    };
                    interfaceC3048aMo12172C.mo12187I(objMo12199O);
                }
                interfaceC3048aMo12172C.mo12262r();
                uIGraphicFragment2 = uIGraphicFragment;
                C43314e.m136606k(C77028m.m241495c(modifierM15206a, (Function1) objMo12199O), false, uIGraphicFragment2, interfaceC3048aMo12172C, 0, 2);
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: oa2.f
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C57233p.m178408N(uIGraphicFragment2, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: M */
    public static final Unit m178407M(InterfaceC77038w clearAndSetSemantics) {
        Intrinsics.checkNotNullParameter(clearAndSetSemantics, "$this$clearAndSetSemantics");
        return Unit.f159932a;
    }

    /* renamed from: N */
    public static final Unit m178408N(UIGraphicFragment uIGraphicFragment, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m178406L(uIGraphicFragment, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: Q */
    public static final List<InsurtechResourceLinkAction.EgClickStreamAnalytic> m178411Q(InsurtechPostBookStandardMessagingCard.CardAction cardAction) {
        InsurtechResourceLinkAction insurtechResourceLinkAction = cardAction.getInsurtechResourceLinkAction();
        if (insurtechResourceLinkAction != null) {
            return insurtechResourceLinkAction.m33281c();
        }
        return null;
    }

    /* renamed from: R */
    public static final List<InsurtechPostBookData.Card> m178412R(InsurtechPostBookResponse insurtechPostBookResponse) {
        InsurtechPostBookData insurtechPostBookData;
        InsurtechPostBookResponse.Data data = insurtechPostBookResponse.getData();
        if (data == null || (insurtechPostBookData = data.getInsurtechPostBookData()) == null) {
            return null;
        }
        return insurtechPostBookData.m33325a();
    }

    /* renamed from: S */
    public static final String m178413S(InsurtechPostBookStandardMessagingCard.CardAction cardAction) {
        InsurtechResourceLinkAction.Link link;
        InsurtechResourceLinkAction.Resource resource;
        HttpURI httpURI;
        InsurtechResourceLinkAction insurtechResourceLinkAction = cardAction.getInsurtechResourceLinkAction();
        if (insurtechResourceLinkAction == null || (link = insurtechResourceLinkAction.getLink()) == null || (resource = link.getResource()) == null || (httpURI = resource.getHttpURI()) == null) {
            return null;
        }
        return httpURI.getValue();
    }

    /* JADX WARN: Removed duplicated region for block: B:101:0x0267  */
    /* JADX WARN: Removed duplicated region for block: B:103:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0043  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x0048  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0060  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x006d  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x0070  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x0072  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x0079  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x00ae  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x00ba  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x00be  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x00eb  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x0111  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x01b4  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x01c0  */
    /* JADX WARN: Removed duplicated region for block: B:98:0x025e  */
    /* renamed from: p */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m178429p(final androidx.compose.p019ui.Modifier r24, cf.InsurtechPostBookStandardMessagingCard.Card r25, boolean r26, androidx.compose.runtime.InterfaceC3048a r27, final int r28, final int r29) {
        /*
            Method dump skipped, instructions count: 628
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: oa2.C57233p.m178429p(androidx.compose.ui.Modifier, cf.l0$b, boolean, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: q */
    public static final Unit m178430q(InterfaceC77038w clearAndSetSemantics) {
        Intrinsics.checkNotNullParameter(clearAndSetSemantics, "$this$clearAndSetSemantics");
        return Unit.f159932a;
    }

    /* renamed from: r */
    public static final Unit m178431r(String str, InterfaceC77038w semantics) {
        Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
        C77035t.m241632d0(semantics, str);
        return Unit.f159932a;
    }

    /* renamed from: s */
    public static final Unit m178432s(InterfaceC77038w clearAndSetSemantics) {
        Intrinsics.checkNotNullParameter(clearAndSetSemantics, "$this$clearAndSetSemantics");
        return Unit.f159932a;
    }

    /* renamed from: t */
    public static final Unit m178433t(String str, InterfaceC77038w semantics) {
        Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
        C77035t.m241632d0(semantics, str);
        return Unit.f159932a;
    }

    /* renamed from: u */
    public static final Unit m178434u(Modifier modifier, InsurtechPostBookStandardMessagingCard.Card card, boolean z14, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m178429p(modifier, card, z14, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* renamed from: v */
    public static final void m178435v(UIGraphicFragment uIGraphicFragment, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        final UIGraphicFragment uIGraphicFragment2;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(2063467672);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(uIGraphicFragment) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i15 & 3) == 2 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            uIGraphicFragment2 = uIGraphicFragment;
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(2063467672, i15, -1, "com.eg.shareduicomponents.insurtech.postbook.HeadingIcon (InsurancePostBookContentView.kt:229)");
            }
            if (uIGraphicFragment == null) {
                uIGraphicFragment2 = uIGraphicFragment;
            } else {
                Modifier modifierM15206a = C3519q2.m15206a(C1998d1.m7350m(Modifier.INSTANCE, C18518c.f60317a.m48516z4(interfaceC3048aMo12172C, C18518c.f60318b), 0.0f, 2, null), "InsurancePostBookCardHeadingIcon");
                interfaceC3048aMo12172C.mo12271u(-1216721243);
                Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
                if (objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                    objMo12199O = new Function1() { // from class: oa2.l
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return C57233p.m178436w((InterfaceC77038w) obj);
                        }
                    };
                    interfaceC3048aMo12172C.mo12187I(objMo12199O);
                }
                interfaceC3048aMo12172C.mo12262r();
                uIGraphicFragment2 = uIGraphicFragment;
                C43314e.m136606k(C77028m.m241495c(modifierM15206a, (Function1) objMo12199O), false, uIGraphicFragment2, interfaceC3048aMo12172C, 0, 2);
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: oa2.m
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C57233p.m178437x(uIGraphicFragment2, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: w */
    public static final Unit m178436w(InterfaceC77038w clearAndSetSemantics) {
        Intrinsics.checkNotNullParameter(clearAndSetSemantics, "$this$clearAndSetSemantics");
        return Unit.f159932a;
    }

    /* renamed from: x */
    public static final Unit m178437x(UIGraphicFragment uIGraphicFragment, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m178435v(uIGraphicFragment, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* JADX WARN: Removed duplicated region for block: B:30:0x0053  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x0056  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x005d  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x00a8  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x00b4  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x00b8  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x00e5  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x0106  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x010c  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x0149  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x014f  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x015d  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x0166  */
    /* JADX WARN: Removed duplicated region for block: B:65:? A[RETURN, SYNTHETIC] */
    /* renamed from: y */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m178438y(final cf.InsurtechPostBookStandardMessagingCard r24, boolean r25, androidx.compose.runtime.InterfaceC3048a r26, final int r27, final int r28) {
        /*
            Method dump skipped, instructions count: 367
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: oa2.C57233p.m178438y(cf.l0, boolean, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: z */
    public static final Unit m178439z(InsurtechPostBookStandardMessagingCard insurtechPostBookStandardMessagingCard, boolean z14, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m178438y(insurtechPostBookStandardMessagingCard, z14, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }
}
