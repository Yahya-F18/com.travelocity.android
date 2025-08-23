package zf2;

import android.content.res.Resources;
import androidx.compose.foundation.ScrollKt;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.C1998d1;
import androidx.compose.foundation.layout.C2008g;
import androidx.compose.foundation.layout.C2024l;
import androidx.compose.foundation.layout.C2036p;
import androidx.compose.foundation.layout.C2043r1;
import androidx.compose.foundation.layout.C2044s;
import androidx.compose.foundation.layout.C2049t1;
import androidx.compose.foundation.layout.InterfaceC2006f1;
import androidx.compose.material.C2821u2;
import androidx.compose.p019ui.C3093f;
import androidx.compose.p019ui.InterfaceC3070c;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.layout.InterfaceC3321k0;
import androidx.compose.p019ui.node.InterfaceC3377c;
import androidx.compose.p019ui.platform.C3519q2;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.expedia.bookings.utils.Constants;
import com.expediagroup.egds.components.core.composables.C18465v0;
import com.expediagroup.egds.components.core.composables.EGDSButtonKt;
import com.expediagroup.egds.tokens.C18518c;
import com.expediagroup.p150ui.platform.mojo.protocol.model.PillElement;
import com.p063eg.shareduicomponents.lodging.C9324R;
import f72.C26501q;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Set;
import kotlin.C53447i;
import kotlin.C53451i3;
import kotlin.C53493s2;
import kotlin.C53512x1;
import kotlin.C53513x2;
import kotlin.C75354a;
import kotlin.InterfaceC53426d3;
import kotlin.InterfaceC53449i1;
import kotlin.InterfaceC53450i2;
import kotlin.InterfaceC53486r;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.C41064g;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import md0.ContextInput;
import md3.AbstractC52073a;
import md3.EnumC52076d;
import mk.ProductShoppingCrossSellDetailsQuery;
import okhttp3.internal.http2.Http2;
import okio.Segment;
import org.jetbrains.annotations.NotNull;
import p607t1.C71330i;
import p658v0.C76975c;
import p658v0.InterfaceC76973a;
import p659v1.C77028m;
import p659v1.C77035t;
import p659v1.InterfaceC77038w;
import sb3.Option;
import uz2.AbstractC76863d;
import xb3.AbstractC82436f;
import xb3.AbstractC82441k;
import xb3.EGDSButtonAttributes;
import zf2.C87198m;
import zh2.AbstractC87369h;
import zh2.AbstractC87370i;

/* compiled from: GTInterceptContent.kt */
@Metadata(m122959d1 = {"\u00002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a/\u0010\u0007\u001a\u00020\u00052\u0006\u0010\u0001\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004H\u0007¢\u0006\u0004\b\u0007\u0010\b\u001a\u0081\u0001\u0010\u0012\u001a\u00020\u00052\b\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\n\u001a\u00020\t2\u0012\u0010\r\u001a\u000e\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\u00050\u000b2\u0012\u0010\u000e\u001a\u000e\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\u00050\u000b2\u0012\u0010\u000f\u001a\u000e\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\u00050\u000b2\u0006\u0010\u0010\u001a\u00020\f2\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004H\u0001¢\u0006\u0004\b\u0012\u0010\u0013\u001a/\u0010\u0015\u001a\u00020\u00052\b\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0014\u001a\u00020\f2\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004H\u0003¢\u0006\u0004\b\u0015\u0010\u0016\u001a\u000f\u0010\u0017\u001a\u00020\u0005H\u0003¢\u0006\u0004\b\u0017\u0010\u0018\u001a\u0013\u0010\u001a\u001a\u00020\u0019*\u00020\fH\u0002¢\u0006\u0004\b\u001a\u0010\u001b¨\u0006\u001c"}, m122960d2 = {"Lzf2/r;", "gtProductViewModel", "Landroidx/compose/ui/Modifier;", "modifier", "Lkotlin/Function0;", "", "onCheckoutButtonClicked", "l", "(Lzf2/r;Landroidx/compose/ui/Modifier;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/a;II)V", "Lzf2/q;", "state", "Lkotlin/Function1;", "", "onAirportSelected", "onProductAdded", "onProductRemoved", "checkoutButtonLabel", "onSelectInputExpanded", "u", "(Landroidx/compose/ui/Modifier;Lzf2/q;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Ljava/lang/String;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/a;II)V", PillElement.JSON_PROPERTY_LABEL, "s", "(Landroidx/compose/ui/Modifier;Ljava/lang/String;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/a;II)V", "x", "(Landroidx/compose/runtime/a;I)V", "Lsb3/t;", "D", "(Ljava/lang/String;)Lsb3/t;", "lodging_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: zf2.m */
/* loaded from: classes19.dex */
public final class C87198m {

    /* compiled from: GTInterceptContent.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: zf2.m$a */
    public static final class a implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ String f360951d;

        /* renamed from: e */
        public final /* synthetic */ Function0<Unit> f360952e;

        public a(String str, Function0<Unit> function0) {
            this.f360951d = str;
            this.f360952e = function0;
        }

        /* renamed from: a */
        public final void m273947a(InterfaceC3048a interfaceC3048a, int i14) {
            if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1142565633, i14, -1, "com.eg.shareduicomponents.lodging.propertydetails.gtIntercept.GTInterceptContent.<anonymous> (GTInterceptContent.kt:97)");
            }
            C87198m.m273939s(null, this.f360951d, this.f360952e, interfaceC3048a, 0, 1);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            m273947a(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* compiled from: GTInterceptContent.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: zf2.m$b */
    public static final class b implements Function3<InterfaceC2006f1, InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ GTInterceptUiState f360953d;

        /* renamed from: e */
        public final /* synthetic */ Function1<String, Unit> f360954e;

        /* renamed from: f */
        public final /* synthetic */ InterfaceC53449i1<Boolean> f360955f;

        /* renamed from: g */
        public final /* synthetic */ InterfaceC53426d3<AbstractC76863d<ProductShoppingCrossSellDetailsQuery.Data>> f360956g;

        /* renamed from: h */
        public final /* synthetic */ Function1<String, Unit> f360957h;

        /* renamed from: i */
        public final /* synthetic */ Function1<String, Unit> f360958i;

        /* JADX WARN: Multi-variable type inference failed */
        public b(GTInterceptUiState gTInterceptUiState, Function1<? super String, Unit> function1, InterfaceC53449i1<Boolean> interfaceC53449i1, InterfaceC53426d3<? extends AbstractC76863d<ProductShoppingCrossSellDetailsQuery.Data>> interfaceC53426d3, Function1<? super String, Unit> function12, Function1<? super String, Unit> function13) {
            this.f360953d = gTInterceptUiState;
            this.f360954e = function1;
            this.f360955f = interfaceC53449i1;
            this.f360956g = interfaceC53426d3;
            this.f360957h = function12;
            this.f360958i = function13;
        }

        /* renamed from: k */
        public static final Unit m273951k(Function1 function1, Option it) {
            Intrinsics.checkNotNullParameter(it, "it");
            function1.invoke(it.getIdentifier());
            return Unit.f159932a;
        }

        /* renamed from: m */
        public static final Unit m273952m(AbstractC87369h it) {
            Intrinsics.checkNotNullParameter(it, "it");
            return Unit.f159932a;
        }

        /* renamed from: n */
        public static final Unit m273953n(Function1 function1, Function1 function12, AbstractC87370i interaction) {
            Intrinsics.checkNotNullParameter(interaction, "interaction");
            if (interaction instanceof AbstractC87370i.SummaryFooterViewButtonAction) {
                AbstractC87370i.SummaryFooterViewButtonAction summaryFooterViewButtonAction = (AbstractC87370i.SummaryFooterViewButtonAction) interaction;
                String actionName = summaryFooterViewButtonAction.getActionName();
                if (Intrinsics.m123810e(actionName, "addToTrip")) {
                    if (Intrinsics.m123810e(summaryFooterViewButtonAction.getKey(), "offerToken")) {
                        function1.invoke(summaryFooterViewButtonAction.getPayLoad());
                    }
                } else if (Intrinsics.m123810e(actionName, "removeFromTrip") && Intrinsics.m123810e(summaryFooterViewButtonAction.getKey(), "offerToken")) {
                    function12.invoke(summaryFooterViewButtonAction.getPayLoad());
                }
            }
            return Unit.f159932a;
        }

        /* renamed from: i */
        public final void m273954i(InterfaceC2006f1 padding, InterfaceC3048a interfaceC3048a, int i14) throws Resources.NotFoundException {
            int i15;
            String label;
            Intrinsics.checkNotNullParameter(padding, "padding");
            if ((i14 & 6) == 0) {
                i15 = i14 | (interfaceC3048a.mo12268t(padding) ? 4 : 2);
            } else {
                i15 = i14;
            }
            if ((i15 & 19) == 18 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(990872823, i15, -1, "com.eg.shareduicomponents.lodging.propertydetails.gtIntercept.GTInterceptContent.<anonymous> (GTInterceptContent.kt:103)");
            }
            Modifier.Companion companion = Modifier.INSTANCE;
            C18518c c18518c = C18518c.f60317a;
            int i16 = C18518c.f60318b;
            Modifier modifierM15206a = C3519q2.m15206a(ScrollKt.m6667f(C1998d1.m7352o(C1998d1.m7350m(companion, c18518c.m48120B5(interfaceC3048a, i16), 0.0f, 2, null), 0.0f, c18518c.m48120B5(interfaceC3048a, i16), 0.0f, 0.0f, 13, null), ScrollKt.m6664c(0, interfaceC3048a, 0, 1), false, null, false, 14, null), "GTInterceptSheet");
            C2008g.f fVarM7434o = C2008g.f10113a.m7434o(c18518c.m48120B5(interfaceC3048a, i16));
            GTInterceptUiState gTInterceptUiState = this.f360953d;
            final Function1<String, Unit> function1 = this.f360954e;
            InterfaceC53449i1<Boolean> interfaceC53449i1 = this.f360955f;
            InterfaceC53426d3<AbstractC76863d<ProductShoppingCrossSellDetailsQuery.Data>> interfaceC53426d3 = this.f360956g;
            final Function1<String, Unit> function12 = this.f360957h;
            final Function1<String, Unit> function13 = this.f360958i;
            InterfaceC3321k0 interfaceC3321k0M7539a = C2036p.m7539a(fVarM7434o, InterfaceC3070c.INSTANCE.m12808k(), interfaceC3048a, 0);
            int iM167445a = C53447i.m167445a(interfaceC3048a, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048a.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048a, modifierM15206a);
            InterfaceC3377c.Companion companion2 = InterfaceC3377c.INSTANCE;
            Function0<InterfaceC3377c> function0M14357a = companion2.m14357a();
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
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7539a, companion2.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, companion2.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b = companion2.m14358b();
            if (interfaceC3048aM167455a.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
                interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
                interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
            }
            C53451i3.m167457c(interfaceC3048aM167455a, modifierM12883f, companion2.m14362f());
            C2044s c2044s = C2044s.f10280a;
            C87198m.m273944x(interfaceC3048a, 0);
            Set<AirportInformation> setM273957c = gTInterceptUiState.m273957c();
            ArrayList arrayList = new ArrayList(C41064g.m123540y(setM273957c, 10));
            Iterator<T> it = setM273957c.iterator();
            while (it.hasNext()) {
                arrayList.add(C87198m.m273920D(((AirportInformation) it.next()).getLabel()));
            }
            AirportInformation selectedAirport = gTInterceptUiState.getSelectedAirport();
            Option optionM273920D = (selectedAirport == null || (label = selectedAirport.getLabel()) == null) ? null : C87198m.m273920D(label);
            String strM223057b = C71330i.m223057b(C9324R.string.gt_intercept_selector_label, interfaceC3048a, 0);
            Modifier.Companion companion3 = Modifier.INSTANCE;
            Modifier modifierM15206a2 = C3519q2.m15206a(companion3, "GT_AIRPORT_DROPDOWN");
            interfaceC3048a.mo12271u(1716699666);
            boolean zMo12268t = interfaceC3048a.mo12268t(function1);
            Object objMo12199O = interfaceC3048a.mo12199O();
            if (zMo12268t || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new Function1() { // from class: zf2.n
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return C87198m.b.m273951k(function1, (Option) obj);
                    }
                };
                interfaceC3048a.mo12187I(objMo12199O);
            }
            interfaceC3048a.mo12262r();
            C75354a.m236218b(arrayList, optionM273920D, (Function1) objMo12199O, interfaceC53449i1, modifierM15206a2, null, strM223057b, null, null, false, null, false, false, null, interfaceC3048a, 27648, 0, 16288);
            interfaceC3048a.mo12271u(1716711216);
            Object objMo12199O2 = interfaceC3048a.mo12199O();
            InterfaceC3048a.Companion companion4 = InterfaceC3048a.INSTANCE;
            if (objMo12199O2 == companion4.m12453a()) {
                objMo12199O2 = new Function1() { // from class: zf2.o
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return C87198m.b.m273952m((AbstractC87369h) obj);
                    }
                };
                interfaceC3048a.mo12187I(objMo12199O2);
            }
            Function1 function14 = (Function1) objMo12199O2;
            interfaceC3048a.mo12262r();
            interfaceC3048a.mo12271u(1716713144);
            boolean zMo12268t2 = interfaceC3048a.mo12268t(function12) | interfaceC3048a.mo12268t(function13);
            Object objMo12199O3 = interfaceC3048a.mo12199O();
            if (zMo12268t2 || objMo12199O3 == companion4.m12453a()) {
                objMo12199O3 = new Function1() { // from class: zf2.p
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return C87198m.b.m273953n(function12, function13, (AbstractC87370i) obj);
                    }
                };
                interfaceC3048a.mo12187I(objMo12199O3);
            }
            interfaceC3048a.mo12262r();
            C26501q.m78759o(interfaceC53426d3, function14, (Function1) objMo12199O3, null, false, companion3, interfaceC3048a, 221232, 8);
            C2049t1.m7612a(C3519q2.m15206a(C2043r1.m7573h(C2043r1.m7574i(companion3, padding.getBottom()), 0.0f, 1, null), "GT_SPACER"), interfaceC3048a, 0);
            interfaceC3048a.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC2006f1 interfaceC2006f1, InterfaceC3048a interfaceC3048a, Integer num) throws Resources.NotFoundException {
            m273954i(interfaceC2006f1, interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* renamed from: D */
    public static final Option m273920D(String str) {
        return new Option(str, str);
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x0051  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0054  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x0076  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x0078  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x007c  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x0083  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x00b1  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x00c3  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x0102  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x012c  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x0156  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x0176  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x0186  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x01ac  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x01ce  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x01d8  */
    /* JADX WARN: Removed duplicated region for block: B:87:? A[RETURN, SYNTHETIC] */
    /* renamed from: l */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m273932l(@org.jetbrains.annotations.NotNull final zf2.C87203r r17, androidx.compose.p019ui.Modifier r18, @org.jetbrains.annotations.NotNull final kotlin.jvm.functions.Function0<kotlin.Unit> r19, androidx.compose.runtime.InterfaceC3048a r20, final int r21, final int r22) {
        /*
            Method dump skipped, instructions count: 483
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: zf2.C87198m.m273932l(zf2.r, androidx.compose.ui.Modifier, kotlin.jvm.functions.Function0, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: m */
    public static final Unit m273933m(C87203r c87203r, String it) {
        Intrinsics.checkNotNullParameter(it, "it");
        c87203r.m273973K3(it);
        return Unit.f159932a;
    }

    /* renamed from: n */
    public static final Unit m273934n(C87203r c87203r, Modifier modifier, Function0 function0, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m273932l(c87203r, modifier, function0, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* renamed from: o */
    public static final Unit m273935o(C87203r c87203r, ContextInput contextInput, String it) {
        Intrinsics.checkNotNullParameter(it, "it");
        c87203r.m273980s3(it, contextInput);
        return Unit.f159932a;
    }

    /* renamed from: p */
    public static final Unit m273936p(C87203r c87203r, ContextInput contextInput, String it) {
        Intrinsics.checkNotNullParameter(it, "it");
        c87203r.m273971I3(it, contextInput);
        return Unit.f159932a;
    }

    /* renamed from: q */
    public static final Unit m273937q(C87203r c87203r, boolean z14, Function0 function0) {
        c87203r.m273976N3(z14);
        function0.invoke();
        return Unit.f159932a;
    }

    /* renamed from: r */
    public static final Unit m273938r(C87203r c87203r) {
        c87203r.m273977O3();
        return Unit.f159932a;
    }

    /* renamed from: s */
    public static final void m273939s(Modifier modifier, final String str, final Function0<Unit> function0, InterfaceC3048a interfaceC3048a, final int i14, final int i15) {
        Modifier modifier2;
        int i16;
        String str2;
        Function0<Unit> function02;
        final Modifier modifier3;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-225896901);
        int i17 = i15 & 1;
        if (i17 != 0) {
            i16 = i14 | 6;
            modifier2 = modifier;
        } else if ((i14 & 6) == 0) {
            modifier2 = modifier;
            i16 = (interfaceC3048aMo12172C.mo12268t(modifier2) ? 4 : 2) | i14;
        } else {
            modifier2 = modifier;
            i16 = i14;
        }
        if ((i15 & 2) != 0) {
            i16 |= 48;
            str2 = str;
        } else {
            str2 = str;
            if ((i14 & 48) == 0) {
                i16 |= interfaceC3048aMo12172C.mo12268t(str2) ? 32 : 16;
            }
        }
        if ((i15 & 4) != 0) {
            i16 |= 384;
            function02 = function0;
        } else {
            function02 = function0;
            if ((i14 & 384) == 0) {
                i16 |= interfaceC3048aMo12172C.mo12203Q(function02) ? 256 : 128;
            }
        }
        if ((i16 & 147) == 146 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            modifier3 = modifier2;
        } else {
            modifier3 = i17 != 0 ? Modifier.INSTANCE : modifier2;
            if (C3049b.m12463J()) {
                C3049b.m12472S(-225896901, i16, -1, "com.eg.shareduicomponents.lodging.propertydetails.gtIntercept.GTInterceptCheckoutButton (GTInterceptContent.kt:158)");
            }
            InterfaceC3321k0 interfaceC3321k0M7207h = BoxKt.m7207h(InterfaceC3070c.INSTANCE.m12812o(), false);
            int iM167445a = C53447i.m167445a(interfaceC3048aMo12172C, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048aMo12172C.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048aMo12172C, modifier3);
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
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7207h, companion.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, companion.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b = companion.m14358b();
            if (interfaceC3048aM167455a.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
                interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
                interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
            }
            C53451i3.m167457c(interfaceC3048aM167455a, modifierM12883f, companion.m14362f());
            C2024l c2024l = C2024l.f10204a;
            EGDSButtonKt.m45617f(new EGDSButtonAttributes(AbstractC82441k.d.f340283b, AbstractC82436f.d.f340245d, str2, false, false, false, null, Constants.SWIPE_MIN_DISTANCE, null), function02, C3519q2.m15206a(C2043r1.m7573h(Modifier.INSTANCE, 0.0f, 1, null), "GTInterceptCheckoutButton"), null, interfaceC3048aMo12172C, ((i16 >> 3) & 112) | 384, 8);
            interfaceC3048aMo12172C.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: zf2.k
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C87198m.m273940t(modifier3, str, function0, i14, i15, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: t */
    public static final Unit m273940t(Modifier modifier, String str, Function0 function0, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m273939s(modifier, str, function0, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* renamed from: u */
    public static final void m273941u(Modifier modifier, @NotNull final GTInterceptUiState state, @NotNull final Function1<? super String, Unit> onAirportSelected, @NotNull final Function1<? super String, Unit> onProductAdded, @NotNull final Function1<? super String, Unit> onProductRemoved, @NotNull final String checkoutButtonLabel, @NotNull final Function0<Unit> onCheckoutButtonClicked, @NotNull final Function0<Unit> onSelectInputExpanded, InterfaceC3048a interfaceC3048a, final int i14, final int i15) {
        Modifier modifier2;
        int i16;
        InterfaceC3048a interfaceC3048a2;
        final Modifier modifier3;
        Intrinsics.checkNotNullParameter(state, "state");
        Intrinsics.checkNotNullParameter(onAirportSelected, "onAirportSelected");
        Intrinsics.checkNotNullParameter(onProductAdded, "onProductAdded");
        Intrinsics.checkNotNullParameter(onProductRemoved, "onProductRemoved");
        Intrinsics.checkNotNullParameter(checkoutButtonLabel, "checkoutButtonLabel");
        Intrinsics.checkNotNullParameter(onCheckoutButtonClicked, "onCheckoutButtonClicked");
        Intrinsics.checkNotNullParameter(onSelectInputExpanded, "onSelectInputExpanded");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-304345799);
        int i17 = i15 & 1;
        if (i17 != 0) {
            i16 = i14 | 6;
            modifier2 = modifier;
        } else if ((i14 & 6) == 0) {
            modifier2 = modifier;
            i16 = (interfaceC3048aMo12172C.mo12268t(modifier2) ? 4 : 2) | i14;
        } else {
            modifier2 = modifier;
            i16 = i14;
        }
        if ((i15 & 2) != 0) {
            i16 |= 48;
        } else if ((i14 & 48) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12203Q(state) ? 32 : 16;
        }
        if ((i15 & 4) != 0) {
            i16 |= 384;
        } else if ((i14 & 384) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12203Q(onAirportSelected) ? 256 : 128;
        }
        if ((i15 & 8) != 0) {
            i16 |= 3072;
        } else if ((i14 & 3072) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12203Q(onProductAdded) ? 2048 : 1024;
        }
        if ((i15 & 16) != 0) {
            i16 |= 24576;
        } else if ((i14 & 24576) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12203Q(onProductRemoved) ? Http2.INITIAL_MAX_FRAME_SIZE : Segment.SIZE;
        }
        if ((i15 & 32) != 0) {
            i16 |= 196608;
        } else if ((i14 & 196608) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12268t(checkoutButtonLabel) ? 131072 : 65536;
        }
        if ((i15 & 64) != 0) {
            i16 |= 1572864;
        } else if ((i14 & 1572864) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12203Q(onCheckoutButtonClicked) ? Constants.DEFAULT_MAX_CACHE_SIZE : 524288;
        }
        if ((i15 & 128) != 0) {
            i16 |= 12582912;
        } else if ((i14 & 12582912) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12203Q(onSelectInputExpanded) ? 8388608 : 4194304;
        }
        if ((4793491 & i16) == 4793490 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            interfaceC3048a2 = interfaceC3048aMo12172C;
            modifier3 = modifier2;
        } else {
            if (i17 != 0) {
                modifier2 = Modifier.INSTANCE;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(-304345799, i16, -1, "com.eg.shareduicomponents.lodging.propertydetails.gtIntercept.GTInterceptContent (GTInterceptContent.kt:84)");
            }
            AirportInformation selectedAirport = state.getSelectedAirport();
            interfaceC3048aMo12172C.mo12271u(-2091056301);
            boolean zMo12268t = interfaceC3048aMo12172C.mo12268t(selectedAirport);
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            if (zMo12268t || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = C53493s2.m167617d(new Function0() { // from class: zf2.i
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return C87198m.m273942v(state);
                    }
                });
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            InterfaceC53426d3 interfaceC53426d3 = (InterfaceC53426d3) objMo12199O;
            interfaceC3048aMo12172C.mo12262r();
            interfaceC3048aMo12172C.mo12271u(-2091050574);
            Object objMo12199O2 = interfaceC3048aMo12172C.mo12199O();
            if (objMo12199O2 == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O2 = C53513x2.m167685f(Boolean.FALSE, null, 2, null);
                interfaceC3048aMo12172C.mo12187I(objMo12199O2);
            }
            InterfaceC53449i1 interfaceC53449i1 = (InterfaceC53449i1) objMo12199O2;
            interfaceC3048aMo12172C.mo12262r();
            if (((Boolean) interfaceC53449i1.getValue()).booleanValue()) {
                onSelectInputExpanded.invoke();
            }
            Modifier modifierM7569d = C2043r1.m7569d(modifier2, 0.0f, 1, null);
            InterfaceC76973a interfaceC76973aM241308e = C76975c.m241308e(-1142565633, true, new a(checkoutButtonLabel, onCheckoutButtonClicked), interfaceC3048aMo12172C, 54);
            InterfaceC76973a interfaceC76973aM241308e2 = C76975c.m241308e(990872823, true, new b(state, onAirportSelected, interfaceC53449i1, interfaceC53426d3, onProductAdded, onProductRemoved), interfaceC3048aMo12172C, 54);
            Modifier modifier4 = modifier2;
            interfaceC3048a2 = interfaceC3048aMo12172C;
            C2821u2.m11207a(modifierM7569d, null, null, interfaceC76973aM241308e, null, null, 0, false, null, false, null, 0.0f, 0L, 0L, 0L, 0L, 0L, interfaceC76973aM241308e2, interfaceC3048a2, 3072, 12582912, 131062);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
            modifier3 = modifier4;
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048a2.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: zf2.j
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C87198m.m273943w(modifier3, state, onAirportSelected, onProductAdded, onProductRemoved, checkoutButtonLabel, onCheckoutButtonClicked, onSelectInputExpanded, i14, i15, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: v */
    public static final AbstractC76863d m273942v(GTInterceptUiState gTInterceptUiState) {
        AbstractC76863d<ProductShoppingCrossSellDetailsQuery.Data> abstractC76863dM273916d;
        AirportInformation selectedAirport = gTInterceptUiState.getSelectedAirport();
        return (selectedAirport == null || (abstractC76863dM273916d = selectedAirport.m273916d()) == null) ? new AbstractC76863d.Loading(null, null, 2, null) : abstractC76863dM273916d;
    }

    /* renamed from: w */
    public static final Unit m273943w(Modifier modifier, GTInterceptUiState gTInterceptUiState, Function1 function1, Function1 function12, Function1 function13, String str, Function0 function0, Function0 function02, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m273941u(modifier, gTInterceptUiState, function1, function12, function13, str, function0, function02, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* renamed from: x */
    public static final void m273944x(InterfaceC3048a interfaceC3048a, final int i14) {
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(822899146);
        if (i14 == 0 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(822899146, i14, -1, "com.eg.shareduicomponents.lodging.propertydetails.gtIntercept.GTInterceptContentHeading (GTInterceptContent.kt:177)");
            }
            Modifier.Companion companion = Modifier.INSTANCE;
            interfaceC3048aMo12172C.mo12271u(-911297229);
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            if (objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new Function1() { // from class: zf2.l
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return C87198m.m273945y((InterfaceC77038w) obj);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            interfaceC3048aMo12172C.mo12262r();
            C18465v0.m46468a(C71330i.m223057b(C9324R.string.gt_intercept_page_heading, interfaceC3048aMo12172C, 0), new AbstractC52073a.e(EnumC52076d.f208149f, null, 0, null, 14, null), C77028m.m241498f(companion, false, (Function1) objMo12199O, 1, null), 0, 0, null, interfaceC3048aMo12172C, AbstractC52073a.e.f208129f << 3, 56);
            C18465v0.m46468a(C71330i.m223057b(C9324R.string.gt_intercept_page_subheading, interfaceC3048aMo12172C, 0), new AbstractC52073a.c(null, null, 0, null, 15, null), null, 0, 0, null, interfaceC3048aMo12172C, AbstractC52073a.c.f208127f << 3, 60);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: zf2.c
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C87198m.m273946z(i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: y */
    public static final Unit m273945y(InterfaceC77038w semantics) {
        Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
        C77035t.m241667v(semantics);
        return Unit.f159932a;
    }

    /* renamed from: z */
    public static final Unit m273946z(int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m273944x(interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }
}
