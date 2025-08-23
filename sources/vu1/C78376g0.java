package vu1;

import androidx.compose.foundation.layout.C1997d0;
import androidx.compose.foundation.layout.C2008g;
import androidx.compose.foundation.layout.C2036p;
import androidx.compose.foundation.layout.C2044s;
import androidx.compose.foundation.layout.InterfaceC2022k0;
import androidx.compose.material.C2815t1;
import androidx.compose.p019ui.BiasAlignment;
import androidx.compose.p019ui.C3093f;
import androidx.compose.p019ui.InterfaceC3070c;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.layout.InterfaceC3321k0;
import androidx.compose.p019ui.node.InterfaceC3377c;
import androidx.compose.p019ui.platform.C3519q2;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.expediagroup.egds.components.core.composables.C18465v0;
import com.expediagroup.egds.components.core.composables.EGDSButtonKt;
import com.expediagroup.egds.tokens.C18518c;
import com.expediagroup.p150ui.platform.mojo.protocol.model.CarouselElement;
import com.expediagroup.p150ui.platform.mojo.protocol.model.LocalState;
import com.p063eg.shareduicomponents.common.composable.egds.text.egdsSpannableText.AbstractC9070a;
import com.p063eg.shareduicomponents.common.composable.egds.text.egdsSpannableText.C9098x;
import db3.C21575f;
import ge.EgdsLoyaltyBadge;
import ge.EgdsStylizedText;
import io.ably.lib.transport.Defaults;
import iq1.C35322c;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import ke.UiLinkAction;
import kotlin.C53447i;
import kotlin.C53451i3;
import kotlin.C53482q;
import kotlin.C53504v1;
import kotlin.C53512x1;
import kotlin.InterfaceC53426d3;
import kotlin.InterfaceC53449i1;
import kotlin.InterfaceC53450i2;
import kotlin.InterfaceC53486r;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import lt1.C45269b;
import md0.m70;
import md3.AbstractC52073a;
import md3.EnumC52076d;
import p307i2.C33519j;
import p396l2.C42759h;
import p658v0.C76975c;
import p659v1.C77024i;
import p659v1.C77028m;
import p659v1.C77035t;
import p659v1.InterfaceC77038w;
import qq1.C62919e0;
import re.CreditCardApplicationBenefitDetail;
import re.CreditCardApplicationSizedHeading;
import re.CreditCardExpandoPeek;
import re.CreditCardSpannableText;
import su1.C69741d1;
import su1.C69808y0;
import vu1.C78376g0;
import xb3.AbstractC82441k;
import xb3.EGDSButtonAttributes;
import xb3.EnumC82438h;

/* compiled from: PillarPageBenefitDetail.kt */
@Metadata(m122959d1 = {"\u0000p\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0011\u001aW\u0010\r\u001a\u00020\b2\b\b\u0002\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0012\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b0\u00062\u0018\b\u0002\u0010\f\u001a\u0012\u0012\b\u0012\u00060\nj\u0002`\u000b\u0012\u0004\u0012\u00020\b0\u0006H\u0001¢\u0006\u0004\b\r\u0010\u000e\u001aq\u0010\u0014\u001a\u00020\b2\b\b\u0002\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0012\u001a\u00020\u00112\u0012\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b0\u00062\u0012\u0010\u0013\u001a\u000e\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\b0\u00062\u0016\u0010\f\u001a\u0012\u0012\b\u0012\u00060\nj\u0002`\u000b\u0012\u0004\u0012\u00020\b0\u0006H\u0003¢\u0006\u0004\b\u0014\u0010\u0015\u001aG\u0010\u0016\u001a\u00020\b2\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0010\u001a\u00020\u000f2\u0012\u0010\u0013\u001a\u000e\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\b0\u00062\u0012\u0010\f\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\b0\u0006H\u0003¢\u0006\u0004\b\u0016\u0010\u0017\u001ac\u0010\u001c\u001a\u00020\b2\b\b\u0002\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0019\u001a\u00020\u00182\u0012\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b0\u00062\f\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\b0\u001a2\u0016\u0010\f\u001a\u0012\u0012\b\u0012\u00060\nj\u0002`\u000b\u0012\u0004\u0012\u00020\b0\u0006H\u0003¢\u0006\u0004\b\u001c\u0010\u001d\u001a/\u0010!\u001a\u00020\b2\b\b\u0002\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0005\u001a\u00020\u00042\f\u0010 \u001a\b\u0012\u0004\u0012\u00020\u001f0\u001eH\u0003¢\u0006\u0004\b!\u0010\"\u001a!\u0010%\u001a\u00020\b2\b\b\u0002\u0010\u0001\u001a\u00020\u00002\u0006\u0010$\u001a\u00020#H\u0003¢\u0006\u0004\b%\u0010&\u001a!\u0010)\u001a\u00020\b2\b\b\u0002\u0010\u0001\u001a\u00020\u00002\u0006\u0010(\u001a\u00020'H\u0003¢\u0006\u0004\b)\u0010*\u001a\u0013\u0010-\u001a\u00020,*\u00020+H\u0002¢\u0006\u0004\b-\u0010.\"\u001e\u00101\u001a\u00020\n*\b\u0012\u0004\u0012\u00020\u001f0\u001e8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b/\u00100\"\u0018\u00104\u001a\u00020,*\u00020\u00048BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b2\u00103\"\u0018\u00106\u001a\u00020,*\u00020\u00048BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b5\u00103\"\u0018\u00108\u001a\u00020,*\u00020\u00048BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b7\u00103¨\u0006=²\u0006\u000e\u00109\u001a\u00020\u000f8\n@\nX\u008a\u008e\u0002²\u0006\u000e\u0010:\u001a\u0004\u0018\u00010\n8\nX\u008a\u0084\u0002²\u0006\f\u0010;\u001a\u00020\n8\nX\u008a\u0084\u0002²\u0006\u000e\u0010<\u001a\u0004\u0018\u00010\n8\nX\u008a\u0084\u0002"}, m122960d2 = {"Landroidx/compose/ui/Modifier;", "modifier", "Lre/ck;", "detail", "Lvu1/a;", LocalState.JSON_PROPERTY_PARENT, "Lkotlin/Function1;", "Lke/s3;", "", "onLinkClick", "", "Lcom/eg/shareduicomponents/creditcard/presentation/composables/pillarpage/common/ReferrerId;", "onTrackEvent", "C", "(Landroidx/compose/ui/Modifier;Lre/ck;Lvu1/a;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;II)V", "", "isExpanded", "Lre/ko;", CarouselElement.JSON_PROPERTY_PEEK, "onExpandedChange", Defaults.ABLY_VERSION_PARAM, "(Landroidx/compose/ui/Modifier;Lvu1/a;ZLre/ko;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;II)V", "q", "(Lre/ko;ZLkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;I)V", "Lre/ck$b;", "description", "Lkotlin/Function0;", "onDaggerClick", "n", "(Landroidx/compose/ui/Modifier;Lvu1/a;Lre/ck$b;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;II)V", "", "Lre/ck$c;", "headings", "x", "(Landroidx/compose/ui/Modifier;Lvu1/a;Ljava/util/List;Landroidx/compose/runtime/a;II)V", "Lre/ck$d;", "intermediateHeading", "A", "(Landroidx/compose/ui/Modifier;Lre/ck$d;Landroidx/compose/runtime/a;II)V", "Lre/ck$g;", "subHeading", "K", "(Landroidx/compose/ui/Modifier;Lre/ck$g;Landroidx/compose/runtime/a;II)V", "Lre/ck$e;", "Lmd3/a;", "X", "(Lre/ck$e;)Lmd3/a;", "U", "(Ljava/util/List;)Ljava/lang/String;", "headingAccessibility", "V", "(Lvu1/a;)Lmd3/a;", "largeHeadingTextStyle", "W", "smallHeadingTextStyle", "T", "descriptionTextStyle", "isDescriptionExpanded", "trackingEvent", "buttonLabel", "buttonDescription", "credit-card_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: vu1.g0 */
/* loaded from: classes18.dex */
public final class C78376g0 {

    /* compiled from: PillarPageBenefitDetail.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: vu1.g0$a */
    public static final class a implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ InterfaceC53426d3<String> f321049d;

        /* renamed from: e */
        public final /* synthetic */ InterfaceC53426d3<String> f321050e;

        /* renamed from: f */
        public final /* synthetic */ Function1<Boolean, Unit> f321051f;

        /* renamed from: g */
        public final /* synthetic */ boolean f321052g;

        /* renamed from: h */
        public final /* synthetic */ InterfaceC53426d3<String> f321053h;

        /* renamed from: i */
        public final /* synthetic */ Function1<String, Unit> f321054i;

        /* compiled from: PillarPageBenefitDetail.kt */
        @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
        @SourceDebugExtension
        /* renamed from: vu1.g0$a$a, reason: collision with other inner class name */
        public static final class C90261a implements Function2<InterfaceC3048a, Integer, Unit> {

            /* renamed from: d */
            public final /* synthetic */ InterfaceC53426d3<String> f321055d;

            /* renamed from: e */
            public final /* synthetic */ InterfaceC53426d3<String> f321056e;

            /* renamed from: f */
            public final /* synthetic */ Function1<Boolean, Unit> f321057f;

            /* renamed from: g */
            public final /* synthetic */ boolean f321058g;

            /* renamed from: h */
            public final /* synthetic */ InterfaceC53426d3<String> f321059h;

            /* renamed from: i */
            public final /* synthetic */ Function1<String, Unit> f321060i;

            /* JADX WARN: Multi-variable type inference failed */
            public C90261a(InterfaceC53426d3<String> interfaceC53426d3, InterfaceC53426d3<String> interfaceC53426d32, Function1<? super Boolean, Unit> function1, boolean z14, InterfaceC53426d3<String> interfaceC53426d33, Function1<? super String, Unit> function12) {
                this.f321055d = interfaceC53426d3;
                this.f321056e = interfaceC53426d32;
                this.f321057f = function1;
                this.f321058g = z14;
                this.f321059h = interfaceC53426d33;
                this.f321060i = function12;
            }

            /* renamed from: i */
            public static final Unit m246201i(InterfaceC53426d3 interfaceC53426d3, InterfaceC53426d3 interfaceC53426d32, InterfaceC77038w clearAndSetSemantics) {
                Intrinsics.checkNotNullParameter(clearAndSetSemantics, "$this$clearAndSetSemantics");
                C77035t.m241666u0(clearAndSetSemantics, "pillarPageBenefitDetailExpandoButton");
                String strM246191t = C78376g0.m246191t(interfaceC53426d3);
                if (strM246191t == null) {
                    strM246191t = C78376g0.m246190s(interfaceC53426d32);
                }
                C77035t.m241632d0(clearAndSetSemantics, strM246191t);
                C77035t.m241654o0(clearAndSetSemantics, C77024i.INSTANCE.m241445a());
                C77035t.m241640h0(clearAndSetSemantics, true);
                return Unit.f159932a;
            }

            /* renamed from: k */
            public static final Unit m246202k(Function1 function1, boolean z14, InterfaceC53426d3 interfaceC53426d3, Function1 function12) {
                function1.invoke(Boolean.valueOf(!z14));
                String strM246189r = C78376g0.m246189r(interfaceC53426d3);
                if (strM246189r != null) {
                    function12.invoke(strM246189r);
                }
                return Unit.f159932a;
            }

            /* renamed from: h */
            public final void m246203h(InterfaceC3048a interfaceC3048a, int i14) {
                if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                    interfaceC3048a.mo12256p();
                    return;
                }
                if (C3049b.m12463J()) {
                    C3049b.m12472S(-560019725, i14, -1, "com.eg.shareduicomponents.creditcard.presentation.composables.pillarpage.common.ExpandableButton.<anonymous>.<anonymous> (PillarPageBenefitDetail.kt:212)");
                }
                Modifier.Companion companion = Modifier.INSTANCE;
                interfaceC3048a.mo12271u(-441915482);
                boolean zMo12268t = interfaceC3048a.mo12268t(this.f321055d) | interfaceC3048a.mo12268t(this.f321056e);
                final InterfaceC53426d3<String> interfaceC53426d3 = this.f321055d;
                final InterfaceC53426d3<String> interfaceC53426d32 = this.f321056e;
                Object objMo12199O = interfaceC3048a.mo12199O();
                if (zMo12268t || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                    objMo12199O = new Function1() { // from class: vu1.e0
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return C78376g0.a.C90261a.m246201i(interfaceC53426d3, interfaceC53426d32, (InterfaceC77038w) obj);
                        }
                    };
                    interfaceC3048a.mo12187I(objMo12199O);
                }
                interfaceC3048a.mo12262r();
                Modifier modifierM241495c = C77028m.m241495c(companion, (Function1) objMo12199O);
                EGDSButtonAttributes eGDSButtonAttributes = new EGDSButtonAttributes(new AbstractC82441k.Tertiary(EnumC82438h.f340253g, null, 2, null), null, C78376g0.m246190s(this.f321056e), false, false, false, null, 122, null);
                interfaceC3048a.mo12271u(-441906614);
                boolean zMo12268t2 = interfaceC3048a.mo12268t(this.f321057f) | interfaceC3048a.mo12274v(this.f321058g) | interfaceC3048a.mo12268t(this.f321059h) | interfaceC3048a.mo12268t(this.f321060i);
                final Function1<Boolean, Unit> function1 = this.f321057f;
                final boolean z14 = this.f321058g;
                final InterfaceC53426d3<String> interfaceC53426d33 = this.f321059h;
                final Function1<String, Unit> function12 = this.f321060i;
                Object objMo12199O2 = interfaceC3048a.mo12199O();
                if (zMo12268t2 || objMo12199O2 == InterfaceC3048a.INSTANCE.m12453a()) {
                    objMo12199O2 = new Function0() { // from class: vu1.f0
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return C78376g0.a.C90261a.m246202k(function1, z14, interfaceC53426d33, function12);
                        }
                    };
                    interfaceC3048a.mo12187I(objMo12199O2);
                }
                interfaceC3048a.mo12262r();
                EGDSButtonKt.m45617f(eGDSButtonAttributes, (Function0) objMo12199O2, modifierM241495c, null, interfaceC3048a, 0, 8);
                if (C3049b.m12463J()) {
                    C3049b.m12471R();
                }
            }

            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
                m246203h(interfaceC3048a, num.intValue());
                return Unit.f159932a;
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        public a(InterfaceC53426d3<String> interfaceC53426d3, InterfaceC53426d3<String> interfaceC53426d32, Function1<? super Boolean, Unit> function1, boolean z14, InterfaceC53426d3<String> interfaceC53426d33, Function1<? super String, Unit> function12) {
            this.f321049d = interfaceC53426d3;
            this.f321050e = interfaceC53426d32;
            this.f321051f = function1;
            this.f321052g = z14;
            this.f321053h = interfaceC53426d33;
            this.f321054i = function12;
        }

        /* renamed from: a */
        public final void m246198a(InterfaceC3048a interfaceC3048a, int i14) {
            if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(1750172595, i14, -1, "com.eg.shareduicomponents.creditcard.presentation.composables.pillarpage.common.ExpandableButton.<anonymous> (PillarPageBenefitDetail.kt:209)");
            }
            C53482q.m167585a(C2815t1.m11189b().m167645d(Boolean.FALSE), C76975c.m241308e(-560019725, true, new C90261a(this.f321049d, this.f321050e, this.f321051f, this.f321052g, this.f321053h, this.f321054i), interfaceC3048a, 54), interfaceC3048a, C53504v1.f214261i | 48);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            m246198a(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* compiled from: PillarPageBenefitDetail.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: vu1.g0$b */
    public static final class b implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ CreditCardExpandoPeek f321061d;

        /* renamed from: e */
        public final /* synthetic */ EnumC78360a f321062e;

        /* renamed from: f */
        public final /* synthetic */ Function1<UiLinkAction, Unit> f321063f;

        /* JADX WARN: Multi-variable type inference failed */
        public b(CreditCardExpandoPeek creditCardExpandoPeek, EnumC78360a enumC78360a, Function1<? super UiLinkAction, Unit> function1) {
            this.f321061d = creditCardExpandoPeek;
            this.f321062e = enumC78360a;
            this.f321063f = function1;
        }

        /* renamed from: h */
        public static final Unit m246205h(Function1 function1, AbstractC9070a it) {
            Intrinsics.checkNotNullParameter(it, "it");
            if (it instanceof AbstractC9070a.a) {
                function1.invoke(((AbstractC9070a.a) it).getLink());
            }
            return Unit.f159932a;
        }

        /* renamed from: g */
        public final void m246206g(InterfaceC3048a interfaceC3048a, int i14) {
            if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(-418028532, i14, -1, "com.eg.shareduicomponents.creditcard.presentation.composables.pillarpage.common.ExpandableDescription.<anonymous>.<anonymous> (PillarPageBenefitDetail.kt:155)");
            }
            C2008g.f fVarM7434o = C2008g.f10113a.m7434o(C18518c.f60317a.m48128C5(interfaceC3048a, C18518c.f60318b));
            InterfaceC3070c.b bVarM12804g = InterfaceC3070c.INSTANCE.m12804g();
            CreditCardExpandoPeek creditCardExpandoPeek = this.f321061d;
            EnumC78360a enumC78360a = this.f321062e;
            final Function1<UiLinkAction, Unit> function1 = this.f321063f;
            Modifier.Companion companion = Modifier.INSTANCE;
            InterfaceC3321k0 interfaceC3321k0M7539a = C2036p.m7539a(fVarM7434o, bVarM12804g, interfaceC3048a, 48);
            int iM167445a = C53447i.m167445a(interfaceC3048a, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048a.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048a, companion);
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
            interfaceC3048a.mo12271u(-1090732832);
            Iterator<T> it = creditCardExpandoPeek.m201313a().iterator();
            while (it.hasNext()) {
                CreditCardSpannableText creditCardSpannableText = ((CreditCardExpandoPeek.Content) it.next()).getCreditCardSpannableText();
                C2008g.f fVarM7421b = C2008g.f10113a.m7421b();
                AbstractC52073a abstractC52073aM246167T = C78376g0.m246167T(enumC78360a);
                interfaceC3048a.mo12271u(1729345034);
                boolean zMo12268t = interfaceC3048a.mo12268t(function1);
                Object objMo12199O = interfaceC3048a.mo12199O();
                if (zMo12268t || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                    objMo12199O = new Function1() { // from class: vu1.h0
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return C78376g0.b.m246205h(function1, (AbstractC9070a) obj);
                        }
                    };
                    interfaceC3048a.mo12187I(objMo12199O);
                }
                interfaceC3048a.mo12262r();
                C69808y0.m217908j(null, creditCardSpannableText, false, fVarM7421b, abstractC52073aM246167T, (Function1) objMo12199O, interfaceC3048a, (AbstractC52073a.f208120e << 12) | 3072, 5);
            }
            interfaceC3048a.mo12262r();
            interfaceC3048a.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            m246206g(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* compiled from: PillarPageBenefitDetail.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: vu1.g0$c */
    public static final class c implements Function3<InterfaceC2022k0, InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ List<CreditCardApplicationBenefitDetail.Heading> f321064d;

        /* renamed from: e */
        public final /* synthetic */ EnumC78360a f321065e;

        public c(List<CreditCardApplicationBenefitDetail.Heading> list, EnumC78360a enumC78360a) {
            this.f321064d = list;
            this.f321065e = enumC78360a;
        }

        /* renamed from: a */
        public final void m246207a(InterfaceC2022k0 FlowRow, InterfaceC3048a interfaceC3048a, int i14) {
            Intrinsics.checkNotNullParameter(FlowRow, "$this$FlowRow");
            int i15 = (i14 & 6) == 0 ? (interfaceC3048a.mo12268t(FlowRow) ? 4 : 2) | i14 : i14;
            if ((i15 & 19) == 18 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(1341228874, i15, -1, "com.eg.shareduicomponents.creditcard.presentation.composables.pillarpage.common.HeadingRow.<anonymous> (PillarPageBenefitDetail.kt:279)");
            }
            List<CreditCardApplicationBenefitDetail.Heading> list = this.f321064d;
            EnumC78360a enumC78360a = this.f321065e;
            for (CreditCardApplicationBenefitDetail.Heading heading : list) {
                if (heading.getCreditCardApplicationSizedHeading() != null) {
                    interfaceC3048a.mo12271u(-1828956053);
                    CreditCardApplicationSizedHeading creditCardApplicationSizedHeading = heading.getCreditCardApplicationSizedHeading();
                    C18465v0.m46468a(StringsKt.m130352t1(creditCardApplicationSizedHeading.getSizedHeadingText()).toString(), Intrinsics.m123810e(creditCardApplicationSizedHeading.getSizedHeadingSize().getRawValue(), m70.f195554h.getRawValue()) ? C78376g0.m246170W(enumC78360a) : C78376g0.m246169V(enumC78360a), C3519q2.m15206a(FlowRow.mo7513c(Modifier.INSTANCE, new BiasAlignment.Vertical(0.5f)), "pillarPageBenefitDetailHeading"), 0, 0, null, interfaceC3048a, AbstractC52073a.f208120e << 3, 56);
                    interfaceC3048a.mo12262r();
                } else if (heading.getEgdsLoyaltyBadge() != null) {
                    interfaceC3048a.mo12271u(-1828259080);
                    C35322c.m105599c(C3519q2.m15206a(Modifier.INSTANCE, "pillarPageBenefitDetailLoyaltyBadge"), heading.getEgdsLoyaltyBadge(), interfaceC3048a, 6, 0);
                    interfaceC3048a.mo12262r();
                } else if (heading.getOnEGDSStylizedText() != null) {
                    interfaceC3048a.mo12271u(-1827969354);
                    C18465v0.m46468a(StringsKt.m130352t1(heading.getOnEGDSStylizedText().getStylizedText()).toString(), C78376g0.m246171X(heading.getOnEGDSStylizedText()), C3519q2.m15206a(Modifier.INSTANCE, "pillarPageBenefitDetailStylizedHeading"), 0, 0, null, interfaceC3048a, (AbstractC52073a.f208120e << 3) | 384, 56);
                    interfaceC3048a.mo12262r();
                } else {
                    interfaceC3048a.mo12271u(-1827631609);
                    interfaceC3048a.mo12262r();
                }
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC2022k0 interfaceC2022k0, InterfaceC3048a interfaceC3048a, Integer num) {
            m246207a(interfaceC2022k0, interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* compiled from: PillarPageBenefitDetail.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: vu1.g0$d */
    public static final class d implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ Modifier f321066d;

        /* renamed from: e */
        public final /* synthetic */ CreditCardApplicationBenefitDetail.IntermediateHeading f321067e;

        public d(Modifier modifier, CreditCardApplicationBenefitDetail.IntermediateHeading intermediateHeading) {
            this.f321066d = modifier;
            this.f321067e = intermediateHeading;
        }

        /* renamed from: a */
        public final void m246208a(InterfaceC3048a interfaceC3048a, int i14) {
            if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1835218533, i14, -1, "com.eg.shareduicomponents.creditcard.presentation.composables.pillarpage.common.IntermediateHeading.<anonymous> (PillarPageBenefitDetail.kt:318)");
            }
            C18465v0.m46468a(this.f321067e.getEgdsStylizedText().getText(), C62919e0.m195863j(this.f321067e.getEgdsStylizedText(), null, 0, 3, null), C3519q2.m15206a(this.f321066d, "pillarPageBenefitDetailIntermediateHeading"), 0, 0, null, interfaceC3048a, AbstractC52073a.f208120e << 3, 56);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            m246208a(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* compiled from: PillarPageBenefitDetail.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: vu1.g0$e */
    public /* synthetic */ class e {

        /* renamed from: a */
        public static final /* synthetic */ int[] f321068a;

        static {
            int[] iArr = new int[EnumC78360a.values().length];
            try {
                iArr[EnumC78360a.f320978d.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[EnumC78360a.f320979e.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[EnumC78360a.f320980f.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            f321068a = iArr;
        }
    }

    /* renamed from: A */
    public static final void m246148A(final Modifier modifier, final CreditCardApplicationBenefitDetail.IntermediateHeading intermediateHeading, InterfaceC3048a interfaceC3048a, final int i14, final int i15) {
        int i16;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-392705841);
        int i17 = i15 & 1;
        if (i17 != 0) {
            i16 = i14 | 6;
        } else if ((i14 & 6) == 0) {
            i16 = (interfaceC3048aMo12172C.mo12268t(modifier) ? 4 : 2) | i14;
        } else {
            i16 = i14;
        }
        if ((i15 & 2) != 0) {
            i16 |= 48;
        } else if ((i14 & 48) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12203Q(intermediateHeading) ? 32 : 16;
        }
        if ((i16 & 19) == 18 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (i17 != 0) {
                modifier = Modifier.INSTANCE;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(-392705841, i16, -1, "com.eg.shareduicomponents.creditcard.presentation.composables.pillarpage.common.IntermediateHeading (PillarPageBenefitDetail.kt:316)");
            }
            C21575f.m63405d(C21575f.m63406e(interfaceC3048aMo12172C, 0), C76975c.m241308e(-1835218533, true, new d(modifier, intermediateHeading), interfaceC3048aMo12172C, 54), interfaceC3048aMo12172C, 48, 0);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: vu1.s
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C78376g0.m246149B(modifier, intermediateHeading, i14, i15, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: B */
    public static final Unit m246149B(Modifier modifier, CreditCardApplicationBenefitDetail.IntermediateHeading intermediateHeading, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m246148A(modifier, intermediateHeading, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* JADX WARN: Removed duplicated region for block: B:101:0x01f4  */
    /* JADX WARN: Removed duplicated region for block: B:102:0x01f8  */
    /* JADX WARN: Removed duplicated region for block: B:107:0x0225  */
    /* JADX WARN: Removed duplicated region for block: B:110:0x0246  */
    /* JADX WARN: Removed duplicated region for block: B:111:0x024b  */
    /* JADX WARN: Removed duplicated region for block: B:114:0x029a  */
    /* JADX WARN: Removed duplicated region for block: B:115:0x029c  */
    /* JADX WARN: Removed duplicated region for block: B:119:0x02b6  */
    /* JADX WARN: Removed duplicated region for block: B:122:0x02f4  */
    /* JADX WARN: Removed duplicated region for block: B:126:0x0336  */
    /* JADX WARN: Removed duplicated region for block: B:132:0x0393  */
    /* JADX WARN: Removed duplicated region for block: B:136:0x039e  */
    /* JADX WARN: Removed duplicated region for block: B:138:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:61:0x00b5  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x00b7  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x00bb  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x00be  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x00e4  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x00fd  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x013c  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x0148  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x014c  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x0179  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x01a2  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x01a4  */
    /* JADX WARN: Removed duplicated region for block: B:95:0x01b2  */
    /* JADX WARN: Removed duplicated region for block: B:98:0x01e8  */
    /* renamed from: C */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m246150C(androidx.compose.p019ui.Modifier r21, @org.jetbrains.annotations.NotNull final re.CreditCardApplicationBenefitDetail r22, @org.jetbrains.annotations.NotNull final vu1.EnumC78360a r23, @org.jetbrains.annotations.NotNull final kotlin.jvm.functions.Function1<? super ke.UiLinkAction, kotlin.Unit> r24, kotlin.jvm.functions.Function1<? super java.lang.String, kotlin.Unit> r25, androidx.compose.runtime.InterfaceC3048a r26, final int r27, final int r28) {
        /*
            Method dump skipped, instructions count: 945
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: vu1.C78376g0.m246150C(androidx.compose.ui.Modifier, re.ck, vu1.a, kotlin.jvm.functions.Function1, kotlin.jvm.functions.Function1, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: D */
    public static final Unit m246151D(String it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.f159932a;
    }

    /* renamed from: E */
    public static final Unit m246152E(InterfaceC53449i1 interfaceC53449i1) {
        m246157J(interfaceC53449i1, true);
        return Unit.f159932a;
    }

    /* renamed from: F */
    public static final Unit m246153F(InterfaceC53449i1 interfaceC53449i1, boolean z14) {
        m246157J(interfaceC53449i1, !m246156I(interfaceC53449i1));
        return Unit.f159932a;
    }

    /* renamed from: G */
    public static final Unit m246154G(CreditCardApplicationBenefitDetail creditCardApplicationBenefitDetail, Function1 function1, InterfaceC77038w clearAndSetSemantics) {
        Intrinsics.checkNotNullParameter(clearAndSetSemantics, "$this$clearAndSetSemantics");
        C77035t.m241666u0(clearAndSetSemantics, "pillarPageBenefitDetailContent");
        C77035t.m241634e0(clearAndSetSemantics, C45269b.m142982b(creditCardApplicationBenefitDetail.getDetailDescription().getCreditCardSpannableText().m201510b(), function1));
        String accessibility = creditCardApplicationBenefitDetail.getAccessibility();
        if (accessibility == null) {
            accessibility = "";
        }
        C77035t.m241632d0(clearAndSetSemantics, accessibility);
        C77035t.m241640h0(clearAndSetSemantics, true);
        return Unit.f159932a;
    }

    /* renamed from: H */
    public static final Unit m246155H(Modifier modifier, CreditCardApplicationBenefitDetail creditCardApplicationBenefitDetail, EnumC78360a enumC78360a, Function1 function1, Function1 function12, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m246150C(modifier, creditCardApplicationBenefitDetail, enumC78360a, function1, function12, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* renamed from: I */
    public static final boolean m246156I(InterfaceC53449i1<Boolean> interfaceC53449i1) {
        return interfaceC53449i1.getValue().booleanValue();
    }

    /* renamed from: J */
    public static final void m246157J(InterfaceC53449i1<Boolean> interfaceC53449i1, boolean z14) {
        interfaceC53449i1.setValue(Boolean.valueOf(z14));
    }

    /* renamed from: K */
    public static final void m246158K(Modifier modifier, final CreditCardApplicationBenefitDetail.SubHeading subHeading, InterfaceC3048a interfaceC3048a, final int i14, final int i15) {
        Modifier modifier2;
        int i16;
        final Modifier modifier3;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(1640407665);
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
            i16 |= interfaceC3048aMo12172C.mo12203Q(subHeading) ? 32 : 16;
        }
        if ((i16 & 19) == 18 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            modifier3 = modifier2;
        } else {
            modifier3 = i17 != 0 ? Modifier.INSTANCE : modifier2;
            if (C3049b.m12463J()) {
                C3049b.m12472S(1640407665, i16, -1, "com.eg.shareduicomponents.creditcard.presentation.composables.pillarpage.common.SubHeading (PillarPageBenefitDetail.kt:330)");
            }
            C9098x.m35887w(subHeading.getEgdsSpannableText(), C3519q2.m15206a(modifier3, "pillarPageBenefitDetailSubheading"), C2008g.f10113a.m7421b(), new AbstractC52073a.c(EnumC52076d.f208149f, null, 0, null, 14, null), null, null, null, interfaceC3048aMo12172C, (AbstractC52073a.c.f208127f << 9) | 384, 112);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: vu1.t
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C78376g0.m246159L(modifier3, subHeading, i14, i15, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: L */
    public static final Unit m246159L(Modifier modifier, CreditCardApplicationBenefitDetail.SubHeading subHeading, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m246158K(modifier, subHeading, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* renamed from: T */
    public static final AbstractC52073a m246167T(EnumC78360a enumC78360a) {
        int i14 = e.f321068a[enumC78360a.ordinal()];
        if (i14 == 1) {
            return new AbstractC52073a.b(null, null, C33519j.INSTANCE.m99525a(), null, 11, null);
        }
        if (i14 == 2) {
            return new AbstractC52073a.c(null, null, C33519j.INSTANCE.m99525a(), null, 11, null);
        }
        if (i14 == 3) {
            return new AbstractC52073a.d(null, null, C33519j.INSTANCE.m99525a(), null, 11, null);
        }
        throw new NoWhenBranchMatchedException();
    }

    /* renamed from: U */
    public static final String m246168U(List<CreditCardApplicationBenefitDetail.Heading> list) {
        String accessibility;
        ArrayList arrayList = new ArrayList();
        for (CreditCardApplicationBenefitDetail.Heading heading : list) {
            CreditCardApplicationSizedHeading creditCardApplicationSizedHeading = heading.getCreditCardApplicationSizedHeading();
            String text = null;
            String sizedHeadingText = creditCardApplicationSizedHeading != null ? creditCardApplicationSizedHeading.getSizedHeadingText() : null;
            EgdsLoyaltyBadge egdsLoyaltyBadge = heading.getEgdsLoyaltyBadge();
            if (egdsLoyaltyBadge == null || (accessibility = egdsLoyaltyBadge.getAccessibility()) == null) {
                EgdsLoyaltyBadge egdsLoyaltyBadge2 = heading.getEgdsLoyaltyBadge();
                if (egdsLoyaltyBadge2 != null) {
                    text = egdsLoyaltyBadge2.getText();
                }
            } else {
                text = accessibility;
            }
            if (sizedHeadingText == null) {
                sizedHeadingText = text;
            }
            if (sizedHeadingText != null) {
                arrayList.add(sizedHeadingText);
            }
        }
        return CollectionsKt.m123302E0(arrayList, " ", null, null, 0, null, null, 62, null);
    }

    /* renamed from: V */
    public static final AbstractC52073a m246169V(EnumC78360a enumC78360a) {
        int i14 = e.f321068a[enumC78360a.ordinal()];
        if (i14 == 1) {
            return new AbstractC52073a.f(EnumC52076d.f208150g, null, C33519j.INSTANCE.m99525a(), null, 10, null);
        }
        if (i14 == 2) {
            return new AbstractC52073a.g(EnumC52076d.f208150g, null, C33519j.INSTANCE.m99525a(), null, 10, null);
        }
        if (i14 == 3) {
            return new AbstractC52073a.h(EnumC52076d.f208150g, null, C33519j.INSTANCE.m99525a(), null, 10, null);
        }
        throw new NoWhenBranchMatchedException();
    }

    /* renamed from: W */
    public static final AbstractC52073a m246170W(EnumC78360a enumC78360a) {
        int i14 = e.f321068a[enumC78360a.ordinal()];
        if (i14 == 1) {
            return new AbstractC52073a.c(EnumC52076d.f208149f, null, C33519j.INSTANCE.m99525a(), null, 10, null);
        }
        if (i14 == 2) {
            return new AbstractC52073a.d(EnumC52076d.f208150g, null, C33519j.INSTANCE.m99525a(), null, 10, null);
        }
        if (i14 == 3) {
            return new AbstractC52073a.f(EnumC52076d.f208150g, null, C33519j.INSTANCE.m99525a(), null, 10, null);
        }
        throw new NoWhenBranchMatchedException();
    }

    /* renamed from: X */
    public static final AbstractC52073a m246171X(CreditCardApplicationBenefitDetail.OnEGDSStylizedText onEGDSStylizedText) {
        return C62919e0.m195863j(new EgdsStylizedText(onEGDSStylizedText.getStylizedText(), onEGDSStylizedText.getStylizedTheme(), onEGDSStylizedText.getWeight(), onEGDSStylizedText.getStylizedSize()), C69741d1.m217770a(onEGDSStylizedText.getDecorative()), 0, 2, null);
    }

    /* JADX WARN: Removed duplicated region for block: B:100:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:26:0x004e  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x0053  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x006b  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x006e  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x0083  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x0086  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x009d  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x009f  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x00b7  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x00c4  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x00c6  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x00c9  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x00d0  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x00f9  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x00fc  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x0104  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x0107  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x010e  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x0120  */
    /* JADX WARN: Removed duplicated region for block: B:95:0x0143  */
    /* JADX WARN: Removed duplicated region for block: B:98:0x014c  */
    /* renamed from: n */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m246185n(androidx.compose.p019ui.Modifier r18, final vu1.EnumC78360a r19, final re.CreditCardApplicationBenefitDetail.DetailDescription r20, final kotlin.jvm.functions.Function1<? super ke.UiLinkAction, kotlin.Unit> r21, final kotlin.jvm.functions.Function0<kotlin.Unit> r22, final kotlin.jvm.functions.Function1<? super java.lang.String, kotlin.Unit> r23, androidx.compose.runtime.InterfaceC3048a r24, final int r25, final int r26) {
        /*
            Method dump skipped, instructions count: 347
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: vu1.C78376g0.m246185n(androidx.compose.ui.Modifier, vu1.a, re.ck$b, kotlin.jvm.functions.Function1, kotlin.jvm.functions.Function0, kotlin.jvm.functions.Function1, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: o */
    public static final Unit m246186o(Function1 function1, Function0 function0, Function1 function12, AbstractC9070a it) {
        Intrinsics.checkNotNullParameter(it, "it");
        if (it instanceof AbstractC9070a.a) {
            AbstractC9070a.a aVar = (AbstractC9070a.a) it;
            if (Intrinsics.m123810e(aVar.getLink().getResource().getUri().get__typename(), "SelfReferencedURI")) {
                function1.invoke(aVar.getLink().getAnalytics().getClientSideAnalytics().getReferrerId());
                function0.invoke();
            } else {
                function12.invoke(aVar.getLink());
            }
        }
        return Unit.f159932a;
    }

    /* renamed from: p */
    public static final Unit m246187p(Modifier modifier, EnumC78360a enumC78360a, CreditCardApplicationBenefitDetail.DetailDescription detailDescription, Function1 function1, Function0 function0, Function1 function12, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m246185n(modifier, enumC78360a, detailDescription, function1, function0, function12, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* JADX WARN: Removed duplicated region for block: B:47:0x008a  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x00b4  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x00b9  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x00d4  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x00d9  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x00f0  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x0118  */
    /* renamed from: q */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m246188q(final re.CreditCardExpandoPeek r11, final boolean r12, final kotlin.jvm.functions.Function1<? super java.lang.Boolean, kotlin.Unit> r13, final kotlin.jvm.functions.Function1<? super java.lang.String, kotlin.Unit> r14, androidx.compose.runtime.InterfaceC3048a r15, final int r16) {
        /*
            Method dump skipped, instructions count: 303
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: vu1.C78376g0.m246188q(re.ko, boolean, kotlin.jvm.functions.Function1, kotlin.jvm.functions.Function1, androidx.compose.runtime.a, int):void");
    }

    /* renamed from: r */
    public static final String m246189r(InterfaceC53426d3<String> interfaceC53426d3) {
        return interfaceC53426d3.getValue();
    }

    /* renamed from: s */
    public static final String m246190s(InterfaceC53426d3<String> interfaceC53426d3) {
        return interfaceC53426d3.getValue();
    }

    /* renamed from: t */
    public static final String m246191t(InterfaceC53426d3<String> interfaceC53426d3) {
        return interfaceC53426d3.getValue();
    }

    /* renamed from: u */
    public static final Unit m246192u(CreditCardExpandoPeek creditCardExpandoPeek, boolean z14, Function1 function1, Function1 function12, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m246188q(creditCardExpandoPeek, z14, function1, function12, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* JADX WARN: Removed duplicated region for block: B:100:0x01be  */
    /* JADX WARN: Removed duplicated region for block: B:103:0x01c7  */
    /* JADX WARN: Removed duplicated region for block: B:105:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0065  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0068  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x007c  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x007f  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x0095  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x0099  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x00b1  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x00b5  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x00de  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x00e0  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x00e3  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x00ea  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x011b  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x0127  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x012b  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x0158  */
    /* renamed from: v */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m246193v(androidx.compose.p019ui.Modifier r18, final vu1.EnumC78360a r19, final boolean r20, final re.CreditCardExpandoPeek r21, final kotlin.jvm.functions.Function1<? super ke.UiLinkAction, kotlin.Unit> r22, final kotlin.jvm.functions.Function1<? super java.lang.Boolean, kotlin.Unit> r23, final kotlin.jvm.functions.Function1<? super java.lang.String, kotlin.Unit> r24, androidx.compose.runtime.InterfaceC3048a r25, final int r26, final int r27) {
        /*
            Method dump skipped, instructions count: 478
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: vu1.C78376g0.m246193v(androidx.compose.ui.Modifier, vu1.a, boolean, re.ko, kotlin.jvm.functions.Function1, kotlin.jvm.functions.Function1, kotlin.jvm.functions.Function1, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: w */
    public static final Unit m246194w(Modifier modifier, EnumC78360a enumC78360a, boolean z14, CreditCardExpandoPeek creditCardExpandoPeek, Function1 function1, Function1 function12, Function1 function13, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m246193v(modifier, enumC78360a, z14, creditCardExpandoPeek, function1, function12, function13, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* renamed from: x */
    public static final void m246195x(Modifier modifier, final EnumC78360a enumC78360a, final List<CreditCardApplicationBenefitDetail.Heading> list, InterfaceC3048a interfaceC3048a, final int i14, final int i15) {
        int i16;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-2059774107);
        int i17 = i15 & 1;
        if (i17 != 0) {
            i16 = i14 | 6;
        } else if ((i14 & 6) == 0) {
            i16 = (interfaceC3048aMo12172C.mo12268t(modifier) ? 4 : 2) | i14;
        } else {
            i16 = i14;
        }
        if ((i15 & 2) != 0) {
            i16 |= 48;
        } else if ((i14 & 48) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12268t(enumC78360a) ? 32 : 16;
        }
        if ((i15 & 4) != 0) {
            i16 |= 384;
        } else if ((i14 & 384) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12203Q(list) ? 256 : 128;
        }
        if ((i16 & 147) == 146 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (i17 != 0) {
                modifier = Modifier.INSTANCE;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(-2059774107, i16, -1, "com.eg.shareduicomponents.creditcard.presentation.composables.pillarpage.common.HeadingRow (PillarPageBenefitDetail.kt:269)");
            }
            interfaceC3048aMo12172C.mo12271u(-1832644185);
            boolean zMo12203Q = interfaceC3048aMo12172C.mo12203Q(list);
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            if (zMo12203Q || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new Function1() { // from class: vu1.z
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return C78376g0.m246196y(list, (InterfaceC77038w) obj);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            interfaceC3048aMo12172C.mo12262r();
            Modifier modifierM241495c = C77028m.m241495c(modifier, (Function1) objMo12199O);
            C2008g c2008g = C2008g.f10113a;
            C1997d0.m7318a(modifierM241495c, c2008g.m7435p(C42759h.m134762p(5), InterfaceC3070c.INSTANCE.m12804g()), c2008g.m7427h(), 0, 0, null, C76975c.m241308e(1341228874, true, new c(list, enumC78360a), interfaceC3048aMo12172C, 54), interfaceC3048aMo12172C, 1573296, 56);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        final Modifier modifier2 = modifier;
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: vu1.a0
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C78376g0.m246197z(modifier2, enumC78360a, list, i14, i15, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: y */
    public static final Unit m246196y(List list, InterfaceC77038w clearAndSetSemantics) {
        Intrinsics.checkNotNullParameter(clearAndSetSemantics, "$this$clearAndSetSemantics");
        C77035t.m241632d0(clearAndSetSemantics, m246168U(list));
        return Unit.f159932a;
    }

    /* renamed from: z */
    public static final Unit m246197z(Modifier modifier, EnumC78360a enumC78360a, List list, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m246195x(modifier, enumC78360a, list, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }
}
