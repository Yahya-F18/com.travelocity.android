package fi2;

import androidx.compose.foundation.C2654u;
import androidx.compose.foundation.layout.C1998d1;
import androidx.compose.foundation.layout.C2008g;
import androidx.compose.foundation.layout.C2032n1;
import androidx.compose.foundation.layout.C2036p;
import androidx.compose.foundation.layout.C2038p1;
import androidx.compose.foundation.layout.C2043r1;
import androidx.compose.foundation.layout.C2044s;
import androidx.compose.p019ui.C3093f;
import androidx.compose.p019ui.InterfaceC3070c;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.layout.InterfaceC3321k0;
import androidx.compose.p019ui.node.InterfaceC3377c;
import androidx.compose.p019ui.platform.C3519q2;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.expedia.bookings.utils.Constants;
import com.expediagroup.egds.components.core.composables.C18409b0;
import com.expediagroup.egds.components.core.composables.EGDSButtonKt;
import com.expediagroup.egds.tokens.C18515R;
import com.expediagroup.egds.tokens.C18518c;
import db3.C21571b;
import db3.C21584o;
import db3.EGDSColorTheme;
import di2.C22006u;
import eb3.C24469a;
import fi2.C27327i;
import iz2.HttpURI;
import iz2.InterfaceC35840b;
import java.util.Iterator;
import java.util.List;
import ke.ClientSideAnalytics;
import kotlin.C53447i;
import kotlin.C53451i3;
import kotlin.C53512x1;
import kotlin.InterfaceC53450i2;
import kotlin.InterfaceC53486r;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import md0.xa3;
import org.jetbrains.annotations.NotNull;
import p497oy.LodgingCard;
import p607t1.C71327f;
import p658v0.C76975c;
import p659v1.C77028m;
import p659v1.C77035t;
import p659v1.InterfaceC77038w;
import pd2.Action;
import pd2.InterfaceC59936b;
import pd2.LodgingCardLinkAction;
import pd2.ShoppingButton;
import rz2.C66903q;
import s72.C68042r;
import tc3.AbstractC72106j;
import tc3.EnumC72105i;
import tz2.InterfaceC74590v;
import tz2.InterfaceC74591w;
import xb3.AbstractC82441k;
import xb3.EGDSButtonAttributes;
import xb3.EnumC82438h;
import zh2.AbstractC87370i;

/* compiled from: LodgingPropertySummaryFooterView.kt */
@Metadata(m122959d1 = {"\u0000P\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u001aZ\u0010\u000e\u001a\u00020\f2\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u00002\b\u0010\u0004\u001a\u0004\u0018\u00010\u00032\u000e\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u00002!\u0010\r\u001a\u001d\u0012\u0013\u0012\u00110\b¢\u0006\f\b\t\u0012\b\b\n\u0012\u0004\b\b(\u000b\u0012\u0004\u0012\u00020\f0\u0007H\u0007¢\u0006\u0004\b\u000e\u0010\u000f\u001aT\u0010\u0012\u001a\u00020\f2\u0006\u0010\u0011\u001a\u00020\u00102!\u0010\r\u001a\u001d\u0012\u0013\u0012\u00110\b¢\u0006\f\b\t\u0012\b\b\n\u0012\u0004\b\b(\u000b\u0012\u0004\u0012\u00020\f0\u00072\b\u0010\u0004\u001a\u0004\u0018\u00010\u00032\u000e\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0000H\u0001¢\u0006\u0004\b\u0012\u0010\u0013\u001a:\u0010\u0015\u001a\u00020\f2\u0006\u0010\u0011\u001a\u00020\u00142!\u0010\u000b\u001a\u001d\u0012\u0013\u0012\u00110\b¢\u0006\f\b\t\u0012\b\b\n\u0012\u0004\b\b(\u000b\u0012\u0004\u0012\u00020\f0\u0007H\u0001¢\u0006\u0004\b\u0015\u0010\u0016\u001a\u001d\u0010\u001b\u001a\u00020\u001a*\u00020\u00172\b\b\u0002\u0010\u0019\u001a\u00020\u0018H\u0000¢\u0006\u0004\b\u001b\u0010\u001c¨\u0006\u001d"}, m122960d2 = {"", "Lpd2/b;", "footerActions", "Loy/c1$u0;", "shoppingJoinListContainer", "Loy/c1$t0;", "shoppingInvokeFunctionsParams", "Lkotlin/Function1;", "Lzh2/i;", "Lkotlin/ParameterName;", "name", "interaction", "", "lodgingProductCardInteractions", "n", "(Ljava/util/List;Loy/c1$u0;Ljava/util/List;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;I)V", "Lpd2/o;", "footerAction", "g", "(Lpd2/o;Lkotlin/jvm/functions/Function1;Loy/c1$u0;Ljava/util/List;Landroidx/compose/runtime/a;I)V", "Lpd2/c;", "i", "(Lpd2/c;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;I)V", "Lmd0/xa3;", "Lxb3/h;", "buttonSize", "Lxb3/k;", "p", "(Lmd0/xa3;Lxb3/h;)Lxb3/k;", "lodging_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: fi2.i */
/* loaded from: classes19.dex */
public final class C27327i {

    /* compiled from: LodgingPropertySummaryFooterView.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: fi2.i$a */
    public static final class a implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ ShoppingButton f100469d;

        /* renamed from: e */
        public final /* synthetic */ LodgingCard.ShoppingJoinListContainer f100470e;

        /* renamed from: f */
        public final /* synthetic */ InterfaceC74590v f100471f;

        /* renamed from: g */
        public final /* synthetic */ Function1<AbstractC87370i, Unit> f100472g;

        /* renamed from: h */
        public final /* synthetic */ List<LodgingCard.ShoppingInvokeFunctionParam> f100473h;

        /* JADX WARN: Multi-variable type inference failed */
        public a(ShoppingButton shoppingButton, LodgingCard.ShoppingJoinListContainer shoppingJoinListContainer, InterfaceC74590v interfaceC74590v, Function1<? super AbstractC87370i, Unit> function1, List<LodgingCard.ShoppingInvokeFunctionParam> list) {
            this.f100469d = shoppingButton;
            this.f100470e = shoppingJoinListContainer;
            this.f100471f = interfaceC74590v;
            this.f100472g = function1;
            this.f100473h = list;
        }

        /* renamed from: i */
        public static final Unit m81242i(ShoppingButton shoppingButton, InterfaceC77038w semantics) {
            Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
            String accessibility = shoppingButton.getAccessibility();
            if (accessibility == null) {
                accessibility = "";
            }
            C77035t.m241632d0(semantics, accessibility);
            return Unit.f159932a;
        }

        /* renamed from: k */
        public static final Unit m81243k(ShoppingButton shoppingButton, LodgingCard.ShoppingJoinListContainer shoppingJoinListContainer, InterfaceC74590v interfaceC74590v, Function1 function1, List list) {
            List<LodgingCard.Action> listM183125a;
            Object next;
            LodgingCard.OnShoppingInvokeFunction onShoppingInvokeFunction;
            List<LodgingCard.KeyValueParam> listM183084a;
            LodgingCard.KeyValueParam keyValueParam;
            ClientSideAnalytics clientSideAnalyticsM122970e;
            Object obj = null;
            if (Intrinsics.m123810e(shoppingButton.getActionId(), "changeRoomActionId")) {
                Pair<ClientSideAnalytics, String> pairM64584g = shoppingJoinListContainer != null ? C22006u.m64584g(shoppingJoinListContainer, "changeRoomActionId") : null;
                Pair<ClientSideAnalytics, String> pairM64583f = shoppingJoinListContainer != null ? C22006u.m64583f(shoppingJoinListContainer, "changeRoomActionId") : null;
                C68042r.m213549l(interfaceC74590v, pairM64584g != null ? pairM64584g.m122970e() : null);
                if (pairM64583f != null && (clientSideAnalyticsM122970e = pairM64583f.m122970e()) != null) {
                    function1.invoke(new AbstractC87370i.ChangeRoomInteraction(clientSideAnalyticsM122970e, pairM64583f.m122971f(), shoppingButton.getPrimary()));
                }
            } else if (shoppingJoinListContainer != null && (listM183125a = shoppingJoinListContainer.m183125a()) != null) {
                Iterator<T> it = listM183125a.iterator();
                while (true) {
                    if (!it.hasNext()) {
                        next = null;
                        break;
                    }
                    next = it.next();
                    LodgingCard.OnShoppingInvokeFunction onShoppingInvokeFunction2 = ((LodgingCard.Action) next).getOnShoppingInvokeFunction();
                    if (Intrinsics.m123810e(onShoppingInvokeFunction2 != null ? onShoppingInvokeFunction2.getActionId() : null, shoppingButton.getActionId())) {
                        break;
                    }
                }
                LodgingCard.Action action = (LodgingCard.Action) next;
                if (action != null && (onShoppingInvokeFunction = action.getOnShoppingInvokeFunction()) != null && list != null) {
                    Iterator it4 = list.iterator();
                    while (true) {
                        if (!it4.hasNext()) {
                            break;
                        }
                        Object next2 = it4.next();
                        if (Intrinsics.m123810e(((LodgingCard.ShoppingInvokeFunctionParam) next2).getOnShoppingProductCardFunctionParametersContainers().getParamsId(), onShoppingInvokeFunction.getParamsId())) {
                            obj = next2;
                            break;
                        }
                    }
                    LodgingCard.ShoppingInvokeFunctionParam shoppingInvokeFunctionParam = (LodgingCard.ShoppingInvokeFunctionParam) obj;
                    if (shoppingInvokeFunctionParam != null && (listM183084a = shoppingInvokeFunctionParam.getOnShoppingProductCardFunctionParametersContainers().m183084a()) != null && (keyValueParam = (LodgingCard.KeyValueParam) CollectionsKt.firstOrNull(listM183084a)) != null) {
                        C68042r.m213549l(interfaceC74590v, onShoppingInvokeFunction.getAnalytics().getClientSideAnalytics());
                        function1.invoke(new AbstractC87370i.SummaryFooterViewButtonAction(onShoppingInvokeFunction.getActionId(), onShoppingInvokeFunction.getName(), keyValueParam.getShoppingBasicFunctionParamsPair().getKey(), keyValueParam.getShoppingBasicFunctionParamsPair().getValue()));
                    }
                }
            }
            return Unit.f159932a;
        }

        /* renamed from: h */
        public final void m81244h(InterfaceC3048a interfaceC3048a, int i14) {
            if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1175605968, i14, -1, "com.eg.shareduicomponents.lodgingProductCard.summary.footer.FooterButtonActionComponent.<anonymous> (LodgingPropertySummaryFooterView.kt:91)");
            }
            Modifier modifierM7565I = C2043r1.m7565I(C3519q2.m15206a(Modifier.INSTANCE, "LodgingProductCardSummaryFooterButtonAction"), null, false, 3, null);
            interfaceC3048a.mo12271u(1718675418);
            boolean zMo12203Q = interfaceC3048a.mo12203Q(this.f100469d);
            final ShoppingButton shoppingButton = this.f100469d;
            Object objMo12199O = interfaceC3048a.mo12199O();
            if (zMo12203Q || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new Function1() { // from class: fi2.g
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return C27327i.a.m81242i(shoppingButton, (InterfaceC77038w) obj);
                    }
                };
                interfaceC3048a.mo12187I(objMo12199O);
            }
            interfaceC3048a.mo12262r();
            Modifier modifierM241498f = C77028m.m241498f(modifierM7565I, false, (Function1) objMo12199O, 1, null);
            EGDSButtonAttributes eGDSButtonAttributes = new EGDSButtonAttributes(new AbstractC82441k.Secondary(EnumC82438h.f340252f), null, this.f100469d.getPrimary(), false, true, false, null, 106, null);
            interfaceC3048a.mo12271u(1718690153);
            boolean zMo12203Q2 = interfaceC3048a.mo12203Q(this.f100469d) | interfaceC3048a.mo12203Q(this.f100470e) | interfaceC3048a.mo12203Q(this.f100471f) | interfaceC3048a.mo12268t(this.f100472g) | interfaceC3048a.mo12203Q(this.f100473h);
            final ShoppingButton shoppingButton2 = this.f100469d;
            final LodgingCard.ShoppingJoinListContainer shoppingJoinListContainer = this.f100470e;
            final InterfaceC74590v interfaceC74590v = this.f100471f;
            final Function1<AbstractC87370i, Unit> function1 = this.f100472g;
            final List<LodgingCard.ShoppingInvokeFunctionParam> list = this.f100473h;
            Object objMo12199O2 = interfaceC3048a.mo12199O();
            if (zMo12203Q2 || objMo12199O2 == InterfaceC3048a.INSTANCE.m12453a()) {
                Function0 function0 = new Function0() { // from class: fi2.h
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return C27327i.a.m81243k(shoppingButton2, shoppingJoinListContainer, interfaceC74590v, function1, list);
                    }
                };
                interfaceC3048a.mo12187I(function0);
                objMo12199O2 = function0;
            }
            interfaceC3048a.mo12262r();
            EGDSButtonKt.m45617f(eGDSButtonAttributes, (Function0) objMo12199O2, modifierM241498f, null, interfaceC3048a, 0, 8);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            m81244h(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* compiled from: LodgingPropertySummaryFooterView.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: fi2.i$b */
    public /* synthetic */ class b {

        /* renamed from: a */
        public static final /* synthetic */ int[] f100474a;

        static {
            int[] iArr = new int[xa3.values().length];
            try {
                iArr[xa3.f206000g.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[xa3.f206003j.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[xa3.f206001h.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[xa3.f206002i.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            f100474a = iArr;
        }
    }

    /* renamed from: g */
    public static final void m81230g(@NotNull final ShoppingButton footerAction, @NotNull final Function1<? super AbstractC87370i, Unit> lodgingProductCardInteractions, final LodgingCard.ShoppingJoinListContainer shoppingJoinListContainer, final List<LodgingCard.ShoppingInvokeFunctionParam> list, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        LodgingCard.ShoppingJoinListContainer shoppingJoinListContainer2;
        List<LodgingCard.ShoppingInvokeFunctionParam> list2;
        EGDSColorTheme eGDSColorThemeM63419a;
        Intrinsics.checkNotNullParameter(footerAction, "footerAction");
        Intrinsics.checkNotNullParameter(lodgingProductCardInteractions, "lodgingProductCardInteractions");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-1528716105);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(footerAction) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(lodgingProductCardInteractions) ? 32 : 16;
        }
        if ((i14 & 384) == 0) {
            shoppingJoinListContainer2 = shoppingJoinListContainer;
            i15 |= interfaceC3048aMo12172C.mo12203Q(shoppingJoinListContainer2) ? 256 : 128;
        } else {
            shoppingJoinListContainer2 = shoppingJoinListContainer;
        }
        if ((i14 & 3072) == 0) {
            list2 = list;
            i15 |= interfaceC3048aMo12172C.mo12203Q(list2) ? 2048 : 1024;
        } else {
            list2 = list;
        }
        if ((i15 & 1171) == 1170 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1528716105, i15, -1, "com.eg.shareduicomponents.lodgingProductCard.summary.footer.FooterButtonActionComponent (LodgingPropertySummaryFooterView.kt:86)");
            }
            Object objMo12231e = interfaceC3048aMo12172C.mo12231e(C66903q.m209722U());
            if (objMo12231e == null) {
                throw new IllegalArgumentException("Required value was null.");
            }
            InterfaceC74590v tracking = ((InterfaceC74591w) objMo12231e).getTracking();
            if (C2654u.m10476a(interfaceC3048aMo12172C, 0)) {
                interfaceC3048aMo12172C.mo12271u(1206585387);
                eGDSColorThemeM63419a = C21571b.m63344a(interfaceC3048aMo12172C, 0);
            } else {
                interfaceC3048aMo12172C.mo12271u(1206586124);
                eGDSColorThemeM63419a = C21584o.m63419a(interfaceC3048aMo12172C, 0);
            }
            interfaceC3048aMo12172C.mo12262r();
            C24469a.m72288b(eGDSColorThemeM63419a, null, false, C76975c.m241308e(-1175605968, true, new a(footerAction, shoppingJoinListContainer2, tracking, lodgingProductCardInteractions, list2), interfaceC3048aMo12172C, 54), interfaceC3048aMo12172C, 3072, 6);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: fi2.b
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C27327i.m81231h(footerAction, lodgingProductCardInteractions, shoppingJoinListContainer, list, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: h */
    public static final Unit m81231h(ShoppingButton shoppingButton, Function1 function1, LodgingCard.ShoppingJoinListContainer shoppingJoinListContainer, List list, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m81230g(shoppingButton, function1, shoppingJoinListContainer, list, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: i */
    public static final void m81232i(@NotNull final LodgingCardLinkAction footerAction, @NotNull final Function1<? super AbstractC87370i, Unit> interaction, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        Intrinsics.checkNotNullParameter(footerAction, "footerAction");
        Intrinsics.checkNotNullParameter(interaction, "interaction");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-756234822);
        int iMo12223a = interfaceC3048aMo12172C.mo12223a();
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12268t(footerAction) ? 4 : 2) | i14;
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
                C3049b.m12472S(-756234822, i15, -1, "com.eg.shareduicomponents.lodgingProductCard.summary.footer.FooterLinkActionComponent (LodgingPropertySummaryFooterView.kt:158)");
            }
            Modifier.Companion companion = Modifier.INSTANCE;
            C2008g c2008g = C2008g.f10113a;
            C2008g.m mVarM7427h = c2008g.m7427h();
            InterfaceC3070c.Companion companion2 = InterfaceC3070c.INSTANCE;
            InterfaceC3321k0 interfaceC3321k0M7539a = C2036p.m7539a(mVarM7427h, companion2.m12808k(), interfaceC3048aMo12172C, 0);
            int iM167445a = C53447i.m167445a(interfaceC3048aMo12172C, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048aMo12172C.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048aMo12172C, companion);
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
            interfaceC3048aMo12172C.mo12271u(1433776346);
            Modifier modifierM7573h = C2043r1.m7573h(companion, 0.0f, 1, null);
            InterfaceC3321k0 interfaceC3321k0M7537b = C2032n1.m7537b(c2008g.m7426g(), companion2.m12809l(), interfaceC3048aMo12172C, 6);
            int iM167445a2 = C53447i.m167445a(interfaceC3048aMo12172C, 0);
            InterfaceC53486r interfaceC53486rMo12239i2 = interfaceC3048aMo12172C.mo12239i();
            Modifier modifierM12883f2 = C3093f.m12883f(interfaceC3048aMo12172C, modifierM7573h);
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
            C53451i3.m167457c(interfaceC3048aM167455a2, interfaceC3321k0M7537b, companion3.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a2, interfaceC53486rMo12239i2, companion3.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b2 = companion3.m14358b();
            if (interfaceC3048aM167455a2.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a2.mo12199O(), Integer.valueOf(iM167445a2))) {
                interfaceC3048aM167455a2.mo12187I(Integer.valueOf(iM167445a2));
                interfaceC3048aM167455a2.mo12235g(Integer.valueOf(iM167445a2), function2M14358b2);
            }
            C53451i3.m167457c(interfaceC3048aM167455a2, modifierM12883f2, companion3.m14362f());
            C2038p1 c2038p1 = C2038p1.f10238a;
            interfaceC3048aMo12172C.mo12271u(2079599257);
            final Action action = footerAction.getAction();
            if (action == null) {
                interfaceC3048aMo12172C.mo12237h(iMo12223a);
                if (C3049b.m12463J()) {
                    C3049b.m12471R();
                }
                InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
                if (interfaceC53450i2Mo12181F != null) {
                    interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: fi2.c
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            return C27327i.m81234k(footerAction, interaction, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                        }
                    });
                    return;
                }
                return;
            }
            String text = footerAction.getText();
            if (text == null) {
                interfaceC3048aMo12172C.mo12237h(iMo12223a);
                if (C3049b.m12463J()) {
                    C3049b.m12471R();
                }
                InterfaceC53450i2 interfaceC53450i2Mo12181F2 = interfaceC3048aMo12172C.mo12181F();
                if (interfaceC53450i2Mo12181F2 != null) {
                    interfaceC53450i2Mo12181F2.mo12535a(new Function2() { // from class: fi2.d
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            return C27327i.m81235l(footerAction, interaction, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                        }
                    });
                    return;
                }
                return;
            }
            Modifier modifierM7348k = C1998d1.m7348k(C3519q2.m15206a(companion, "LodgingProductCardSummaryFooterLinkAction"), C71327f.m223050a(C18515R.dimen.card__spacing_inner, interfaceC3048aMo12172C, 0));
            AbstractC72106j.c cVar = new AbstractC72106j.c(text, EnumC72105i.f289076g, false, false, 0.0f, 0, null, Constants.SWIPE_MIN_DISTANCE, null);
            interfaceC3048aMo12172C.mo12271u(-902729388);
            boolean zMo12268t = interfaceC3048aMo12172C.mo12268t(action) | ((i15 & 112) == 32);
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            if (zMo12268t || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new Function0() { // from class: fi2.e
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return C27327i.m81236m(interaction, action);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            interfaceC3048aMo12172C.mo12262r();
            C18409b0.m45711a(cVar, modifierM7348k, (Function0) objMo12199O, false, interfaceC3048aMo12172C, AbstractC72106j.c.f289105k, 8);
            interfaceC3048aMo12172C.mo12262r();
            interfaceC3048aMo12172C.mo12244l();
            interfaceC3048aMo12172C.mo12262r();
            interfaceC3048aMo12172C.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F3 = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F3 != null) {
            interfaceC53450i2Mo12181F3.mo12535a(new Function2() { // from class: fi2.f
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C27327i.m81233j(footerAction, interaction, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: j */
    public static final Unit m81233j(LodgingCardLinkAction lodgingCardLinkAction, Function1 function1, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m81232i(lodgingCardLinkAction, function1, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: k */
    public static final Unit m81234k(LodgingCardLinkAction lodgingCardLinkAction, Function1 function1, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m81232i(lodgingCardLinkAction, function1, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: l */
    public static final Unit m81235l(LodgingCardLinkAction lodgingCardLinkAction, Function1 function1, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m81232i(lodgingCardLinkAction, function1, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: m */
    public static final Unit m81236m(Function1 function1, Action action) {
        function1.invoke(new AbstractC87370i.h(InterfaceC35840b.Companion.m107155b(InterfaceC35840b.INSTANCE, new HttpURI(action.getResource()), null, 2, null)));
        return Unit.f159932a;
    }

    /* renamed from: n */
    public static final void m81237n(@NotNull final List<? extends InterfaceC59936b> footerActions, final LodgingCard.ShoppingJoinListContainer shoppingJoinListContainer, final List<LodgingCard.ShoppingInvokeFunctionParam> list, @NotNull final Function1<? super AbstractC87370i, Unit> function1, InterfaceC3048a interfaceC3048a, final int i14) {
        LodgingCard.ShoppingJoinListContainer shoppingJoinListContainer2;
        List<LodgingCard.ShoppingInvokeFunctionParam> list2;
        Function1<? super AbstractC87370i, Unit> lodgingProductCardInteractions = function1;
        Intrinsics.checkNotNullParameter(footerActions, "footerActions");
        Intrinsics.checkNotNullParameter(lodgingProductCardInteractions, "lodgingProductCardInteractions");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-1343326257);
        int i15 = (i14 & 6) == 0 ? (interfaceC3048aMo12172C.mo12203Q(footerActions) ? 4 : 2) | i14 : i14;
        if ((i14 & 48) == 0) {
            shoppingJoinListContainer2 = shoppingJoinListContainer;
            i15 |= interfaceC3048aMo12172C.mo12203Q(shoppingJoinListContainer2) ? 32 : 16;
        } else {
            shoppingJoinListContainer2 = shoppingJoinListContainer;
        }
        if ((i14 & 384) == 0) {
            list2 = list;
            i15 |= interfaceC3048aMo12172C.mo12203Q(list2) ? 256 : 128;
        } else {
            list2 = list;
        }
        if ((i14 & 3072) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(lodgingProductCardInteractions) ? 2048 : 1024;
        }
        int i16 = i15;
        if ((i16 & 1171) == 1170 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1343326257, i16, -1, "com.eg.shareduicomponents.lodgingProductCard.summary.footer.FooterView (LodgingPropertySummaryFooterView.kt:50)");
            }
            if (!footerActions.isEmpty()) {
                Modifier.Companion companion = Modifier.INSTANCE;
                C18518c c18518c = C18518c.f60317a;
                int i17 = C18518c.f60318b;
                Modifier modifierM15206a = C3519q2.m15206a(C1998d1.m7352o(companion, 0.0f, c18518c.m48128C5(interfaceC3048aMo12172C, i17), 0.0f, c18518c.m48517z5(interfaceC3048aMo12172C, i17), 5, null), "LodgingProductCardSummaryFooterActionContainer");
                InterfaceC3321k0 interfaceC3321k0M7537b = C2032n1.m7537b(C2008g.f10113a.m7434o(c18518c.m48112A5(interfaceC3048aMo12172C, i17)), InterfaceC3070c.INSTANCE.m12806i(), interfaceC3048aMo12172C, 48);
                int iM167445a = C53447i.m167445a(interfaceC3048aMo12172C, 0);
                InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048aMo12172C.mo12239i();
                Modifier modifierM12883f = C3093f.m12883f(interfaceC3048aMo12172C, modifierM15206a);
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
                interfaceC3048aMo12172C.mo12271u(-192709010);
                for (InterfaceC59936b interfaceC59936b : footerActions) {
                    if (interfaceC59936b instanceof LodgingCardLinkAction) {
                        interfaceC3048aMo12172C.mo12271u(-955995987);
                        m81232i((LodgingCardLinkAction) interfaceC59936b, lodgingProductCardInteractions, interfaceC3048aMo12172C, (i16 >> 6) & 112);
                        interfaceC3048aMo12172C.mo12262r();
                    } else if (interfaceC59936b instanceof ShoppingButton) {
                        interfaceC3048aMo12172C.mo12271u(-955829145);
                        int i18 = i16 << 3;
                        m81230g((ShoppingButton) interfaceC59936b, lodgingProductCardInteractions, shoppingJoinListContainer2, list2, interfaceC3048aMo12172C, ((i16 >> 6) & 112) | (i18 & 896) | (i18 & 7168));
                        interfaceC3048aMo12172C.mo12262r();
                    } else {
                        interfaceC3048aMo12172C.mo12271u(-955506652);
                        interfaceC3048aMo12172C.mo12262r();
                    }
                    shoppingJoinListContainer2 = shoppingJoinListContainer;
                    list2 = list;
                    lodgingProductCardInteractions = function1;
                }
                interfaceC3048aMo12172C.mo12262r();
                interfaceC3048aMo12172C.mo12244l();
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: fi2.a
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C27327i.m81238o(footerActions, shoppingJoinListContainer, list, function1, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: o */
    public static final Unit m81238o(List list, LodgingCard.ShoppingJoinListContainer shoppingJoinListContainer, List list2, Function1 function1, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m81237n(list, shoppingJoinListContainer, list2, function1, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    @NotNull
    /* renamed from: p */
    public static final AbstractC82441k m81239p(@NotNull xa3 xa3Var, @NotNull EnumC82438h buttonSize) {
        Intrinsics.checkNotNullParameter(xa3Var, "<this>");
        Intrinsics.checkNotNullParameter(buttonSize, "buttonSize");
        int i14 = b.f100474a[xa3Var.ordinal()];
        if (i14 == 1 || i14 == 2) {
            return new AbstractC82441k.Primary(buttonSize);
        }
        if (i14 == 3) {
            return new AbstractC82441k.Secondary(buttonSize);
        }
        if (i14 == 4) {
            return new AbstractC82441k.Tertiary(buttonSize, null, 2, null);
        }
        throw new NoWhenBranchMatchedException();
    }
}
