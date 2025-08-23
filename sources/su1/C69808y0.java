package su1;

import androidx.compose.foundation.layout.C2008g;
import androidx.compose.foundation.layout.InterfaceC2022k0;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.platform.C3519q2;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.expediagroup.egds.components.core.composables.C18465v0;
import com.expediagroup.p150ui.platform.mojo.protocol.model.TextNodeElement;
import com.p063eg.shareduicomponents.common.composable.egds.text.egdsSpannableText.AbstractC9070a;
import ge.EgdsInlineLink;
import ge.EgdsStylizedText;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import ke.UiLinkAction;
import kotlin.C53512x1;
import kotlin.InterfaceC53450i2;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.collections.C41064g;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.C41402h;
import kotlin.text.CharsKt;
import kotlin.text.StringsKt;
import md3.AbstractC52073a;
import p659v1.C77035t;
import p659v1.InterfaceC77038w;
import p724x1.C81400d;
import qq1.C62919e0;
import qq1.C62938s;
import re.CreditCardSpannableText;
import re.CreditCardStylizedText;
import su1.AbstractC69758h2;

/* compiled from: CreditCardSpannableText.kt */
@Metadata(m122959d1 = {"\u0000x\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u001ad\u0010\u0011\u001a\u00020\u000f2\b\b\u0002\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u00062\b\b\u0002\u0010\t\u001a\u00020\b2#\b\u0002\u0010\u0010\u001a\u001d\u0012\u0013\u0012\u00110\u000b¢\u0006\f\b\f\u0012\b\b\r\u0012\u0004\b\b(\u000e\u0012\u0004\u0012\u00020\u000f0\nH\u0001¢\u0006\u0004\b\u0011\u0010\u0012\u001a#\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00160\u00132\f\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00140\u0013H\u0002¢\u0006\u0004\b\u0017\u0010\u0018\u001a\u001b\u0010\u001b\u001a\u00020\u0016*\u00020\u00162\u0006\u0010\u001a\u001a\u00020\u0019H\u0002¢\u0006\u0004\b\u001b\u0010\u001c\u001a\u001d\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u00190\u00132\u0006\u0010\u001a\u001a\u00020\u0019H\u0002¢\u0006\u0004\b\u001d\u0010\u001e\u001a3\u0010 \u001a\u00020\u000f2\u0006\u0010\u001f\u001a\u00020\u00162\u0006\u0010\t\u001a\u00020\b2\u0012\u0010\u0010\u001a\u000e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\u000f0\nH\u0003¢\u0006\u0004\b \u0010!\u001a\u001f\u0010#\u001a\u00020\u000f2\u0006\u0010\u001f\u001a\u00020\"2\u0006\u0010\t\u001a\u00020\bH\u0003¢\u0006\u0004\b#\u0010$\u001a+\u0010&\u001a\u00020\u000f2\u0006\u0010\u001f\u001a\u00020%2\u0012\u0010\u0010\u001a\u000e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\u000f0\nH\u0003¢\u0006\u0004\b&\u0010'\u001a\u0017\u0010)\u001a\u00020\u000f2\u0006\u0010\u001f\u001a\u00020(H\u0003¢\u0006\u0004\b)\u0010*\u001a\u0017\u0010,\u001a\u00020\u000f2\u0006\u0010\u001f\u001a\u00020+H\u0003¢\u0006\u0004\b,\u0010-\u001a\u0013\u0010/\u001a\u00020\b*\u00020.H\u0002¢\u0006\u0004\b/\u00100¨\u00061"}, m122960d2 = {"Landroidx/compose/ui/Modifier;", "modifier", "Lre/lq;", "data", "", "isHeading", "Landroidx/compose/foundation/layout/g$e;", "horizontalArrangement", "Lmd3/a;", "defaultTextStyle", "Lkotlin/Function1;", "Lcom/eg/shareduicomponents/common/composable/egds/text/egdsSpannableText/a;", "Lkotlin/ParameterName;", "name", "textAction", "", "onAction", "j", "(Landroidx/compose/ui/Modifier;Lre/lq;ZLandroidx/compose/foundation/layout/g$e;Lmd3/a;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;II)V", "", "Lre/lq$a;", "contents", "Lsu1/h2;", "A", "(Ljava/util/List;)Ljava/util/List;", "", TextNodeElement.JSON_PROPERTY_TEXT, "C", "(Lsu1/h2;Ljava/lang/String;)Lsu1/h2;", "B", "(Ljava/lang/String;)Ljava/util/List;", "slicedText", "n", "(Lsu1/h2;Lmd3/a;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;I)V", "Lsu1/h2$c;", "u", "(Lsu1/h2$c;Lmd3/a;Landroidx/compose/runtime/a;I)V", "Lsu1/h2$a;", "p", "(Lsu1/h2$a;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;I)V", "Lsu1/h2$d;", "w", "(Lsu1/h2$d;Landroidx/compose/runtime/a;I)V", "Lsu1/h2$b;", "s", "(Lsu1/h2$b;Landroidx/compose/runtime/a;I)V", "Lre/oq;", "D", "(Lre/oq;)Lmd3/a;", "credit-card_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: su1.y0 */
/* loaded from: classes18.dex */
public final class C69808y0 {

    /* compiled from: CreditCardSpannableText.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: su1.y0$a */
    public static final class a implements Function3<InterfaceC2022k0, InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ CreditCardSpannableText f279633d;

        /* renamed from: e */
        public final /* synthetic */ AbstractC52073a f279634e;

        /* renamed from: f */
        public final /* synthetic */ Function1<AbstractC9070a, Unit> f279635f;

        /* JADX WARN: Multi-variable type inference failed */
        public a(CreditCardSpannableText creditCardSpannableText, AbstractC52073a abstractC52073a, Function1<? super AbstractC9070a, Unit> function1) {
            this.f279633d = creditCardSpannableText;
            this.f279634e = abstractC52073a;
            this.f279635f = function1;
        }

        /* renamed from: a */
        public final void m217925a(InterfaceC2022k0 FlowRow, InterfaceC3048a interfaceC3048a, int i14) {
            Intrinsics.checkNotNullParameter(FlowRow, "$this$FlowRow");
            if ((i14 & 17) == 16 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(120387011, i14, -1, "com.eg.shareduicomponents.creditcard.presentation.composables.common.CreditCardSpannableText.<anonymous> (CreditCardSpannableText.kt:50)");
            }
            List listM217895A = C69808y0.m217895A(this.f279633d.m201510b());
            AbstractC52073a abstractC52073a = this.f279634e;
            Function1<AbstractC9070a, Unit> function1 = this.f279635f;
            ArrayList arrayList = new ArrayList(C41064g.m123540y(listM217895A, 10));
            Iterator it = listM217895A.iterator();
            while (it.hasNext()) {
                C69808y0.m217912n((AbstractC69758h2) it.next(), abstractC52073a, function1, interfaceC3048a, AbstractC52073a.f208120e << 3);
                arrayList.add(Unit.f159932a);
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC2022k0 interfaceC2022k0, InterfaceC3048a interfaceC3048a, Integer num) {
            m217925a(interfaceC2022k0, interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* renamed from: A */
    public static final List<AbstractC69758h2> m217895A(List<CreditCardSpannableText.InlineContent> list) {
        ArrayList arrayList = new ArrayList();
        for (CreditCardSpannableText.InlineContent inlineContent : list) {
            AbstractC69758h2 abstractC69758h2M217897C = inlineContent.getCreditCardPlainText() != null ? m217897C(new AbstractC69758h2.c(inlineContent.getCreditCardPlainText()), inlineContent.getCreditCardPlainText().getText()) : inlineContent.getCreditCardStylizedText() != null ? m217897C(new AbstractC69758h2.d(inlineContent.getCreditCardStylizedText()), inlineContent.getCreditCardStylizedText().getText()) : inlineContent.getEgdsInlineLink() != null ? m217897C(new AbstractC69758h2.a(inlineContent.getEgdsInlineLink()), inlineContent.getEgdsInlineLink().getText()) : inlineContent.getCreditCardNoWrapText() != null ? new AbstractC69758h2.b(inlineContent.getCreditCardNoWrapText().getNoWrapText().getEgdsStylizedText()) : null;
            if (abstractC69758h2M217897C != null) {
                arrayList.add(abstractC69758h2M217897C);
            }
        }
        return arrayList;
    }

    /* renamed from: B */
    public static final List<String> m217896B(String str) {
        ArrayList arrayList = new ArrayList();
        StringBuilder sb4 = new StringBuilder();
        int i14 = 0;
        int i15 = 0;
        while (i14 < str.length()) {
            char cCharAt = str.charAt(i14);
            int i16 = i15 + 1;
            if (CharsKt.m130183b(cCharAt)) {
                if (sb4.length() > 0) {
                    String string = sb4.toString();
                    Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
                    arrayList.add(string);
                    C41402h.m130392i(sb4);
                }
                arrayList.add(" ");
            } else {
                sb4.append(cCharAt);
                if (StringsKt.m130323f0(str) == i15) {
                    String string2 = sb4.toString();
                    Intrinsics.checkNotNullExpressionValue(string2, "toString(...)");
                    arrayList.add(string2);
                    C41402h.m130392i(sb4);
                }
            }
            i14++;
            i15 = i16;
        }
        return arrayList;
    }

    /* renamed from: C */
    public static final AbstractC69758h2 m217897C(AbstractC69758h2 abstractC69758h2, String str) {
        abstractC69758h2.m217821b(m217896B(str));
        return abstractC69758h2;
    }

    /* renamed from: D */
    public static final AbstractC52073a m217898D(CreditCardStylizedText creditCardStylizedText) {
        return C62919e0.m195863j(new EgdsStylizedText(creditCardStylizedText.getText(), creditCardStylizedText.getTheme(), creditCardStylizedText.getWeight(), creditCardStylizedText.getSize()), C69741d1.m217770a(creditCardStylizedText.getDecorative()), 0, 2, null);
    }

    /* JADX WARN: Removed duplicated region for block: B:102:0x0152  */
    /* JADX WARN: Removed duplicated region for block: B:105:0x0164  */
    /* JADX WARN: Removed duplicated region for block: B:116:0x01c2  */
    /* JADX WARN: Removed duplicated region for block: B:120:0x01d0  */
    /* JADX WARN: Removed duplicated region for block: B:122:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0068  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x006d  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x0083  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x009b  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x00a4  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x00a8  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x00c2  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x00d3  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x00f5  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x00f7  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x00fa  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x00fd  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x0100  */
    /* JADX WARN: Removed duplicated region for block: B:93:0x010b  */
    /* JADX WARN: Removed duplicated region for block: B:95:0x0122  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x0144  */
    /* renamed from: j */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m217908j(androidx.compose.p019ui.Modifier r24, @org.jetbrains.annotations.NotNull final re.CreditCardSpannableText r25, boolean r26, androidx.compose.foundation.layout.C2008g.e r27, md3.AbstractC52073a r28, kotlin.jvm.functions.Function1<? super com.p063eg.shareduicomponents.common.composable.egds.text.egdsSpannableText.AbstractC9070a, kotlin.Unit> r29, androidx.compose.runtime.InterfaceC3048a r30, final int r31, final int r32) {
        /*
            Method dump skipped, instructions count: 475
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: su1.C69808y0.m217908j(androidx.compose.ui.Modifier, re.lq, boolean, androidx.compose.foundation.layout.g$e, md3.a, kotlin.jvm.functions.Function1, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: k */
    public static final Unit m217909k(AbstractC9070a it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.f159932a;
    }

    /* renamed from: l */
    public static final Unit m217910l(boolean z14, CreditCardSpannableText creditCardSpannableText, InterfaceC77038w clearAndSetSemantics) {
        Intrinsics.checkNotNullParameter(clearAndSetSemantics, "$this$clearAndSetSemantics");
        if (z14) {
            C77035t.m241667v(clearAndSetSemantics);
        }
        C77035t.m241670w0(clearAndSetSemantics, new C81400d(creditCardSpannableText.getSpannableAccessibility(), null, null, 6, null));
        C77035t.m241632d0(clearAndSetSemantics, creditCardSpannableText.getSpannableAccessibility());
        C77035t.m241640h0(clearAndSetSemantics, true);
        return Unit.f159932a;
    }

    /* renamed from: m */
    public static final Unit m217911m(Modifier modifier, CreditCardSpannableText creditCardSpannableText, boolean z14, C2008g.e eVar, AbstractC52073a abstractC52073a, Function1 function1, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m217908j(modifier, creditCardSpannableText, z14, eVar, abstractC52073a, function1, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* renamed from: n */
    public static final void m217912n(final AbstractC69758h2 abstractC69758h2, final AbstractC52073a abstractC52073a, final Function1<? super AbstractC9070a, Unit> function1, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-509635262);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(abstractC69758h2) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= (i14 & 64) == 0 ? interfaceC3048aMo12172C.mo12268t(abstractC52073a) : interfaceC3048aMo12172C.mo12203Q(abstractC52073a) ? 32 : 16;
        }
        if ((i14 & 384) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(function1) ? 256 : 128;
        }
        if ((i15 & 147) == 146 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-509635262, i15, -1, "com.eg.shareduicomponents.creditcard.presentation.composables.common.SlicedSpannable (CreditCardSpannableText.kt:114)");
            }
            if (abstractC69758h2 instanceof AbstractC69758h2.c) {
                interfaceC3048aMo12172C.mo12271u(-508579718);
                m217919u((AbstractC69758h2.c) abstractC69758h2, abstractC52073a, interfaceC3048aMo12172C, (i15 & 112) | (AbstractC52073a.f208120e << 3));
                interfaceC3048aMo12172C.mo12262r();
            } else if (abstractC69758h2 instanceof AbstractC69758h2.d) {
                interfaceC3048aMo12172C.mo12271u(-508447255);
                m217921w((AbstractC69758h2.d) abstractC69758h2, interfaceC3048aMo12172C, 0);
                interfaceC3048aMo12172C.mo12262r();
            } else if (abstractC69758h2 instanceof AbstractC69758h2.a) {
                interfaceC3048aMo12172C.mo12271u(-508330943);
                m217914p((AbstractC69758h2.a) abstractC69758h2, function1, interfaceC3048aMo12172C, (i15 >> 3) & 112);
                interfaceC3048aMo12172C.mo12262r();
            } else {
                if (!(abstractC69758h2 instanceof AbstractC69758h2.b)) {
                    interfaceC3048aMo12172C.mo12271u(1507612803);
                    interfaceC3048aMo12172C.mo12262r();
                    throw new NoWhenBranchMatchedException();
                }
                interfaceC3048aMo12172C.mo12271u(-508207253);
                m217917s((AbstractC69758h2.b) abstractC69758h2, interfaceC3048aMo12172C, 0);
                interfaceC3048aMo12172C.mo12262r();
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: su1.s0
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C69808y0.m217913o(abstractC69758h2, abstractC52073a, function1, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: o */
    public static final Unit m217913o(AbstractC69758h2 abstractC69758h2, AbstractC52073a abstractC52073a, Function1 function1, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m217912n(abstractC69758h2, abstractC52073a, function1, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: p */
    public static final void m217914p(final AbstractC69758h2.a aVar, final Function1<? super AbstractC9070a, Unit> function1, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-1979956075);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(aVar) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(function1) ? 32 : 16;
        }
        int i16 = i15;
        if ((i16 & 19) == 18 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1979956075, i16, -1, "com.eg.shareduicomponents.creditcard.presentation.composables.common.SpannableInlineLink (CreditCardSpannableText.kt:148)");
            }
            EgdsInlineLink data = aVar.getData();
            final UiLinkAction uiLinkAction = data.getLinkAction().getUiLinkAction();
            Iterator<T> it = aVar.m217820a().iterator();
            while (it.hasNext()) {
                EgdsInlineLink egdsInlineLinkM88491b = EgdsInlineLink.m88491b(data, (String) it.next(), false, null, null, 14, null);
                interfaceC3048aMo12172C.mo12271u(984501859);
                boolean zMo12203Q = ((i16 & 112) == 32) | interfaceC3048aMo12172C.mo12203Q(uiLinkAction);
                Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
                if (zMo12203Q || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                    objMo12199O = new Function0() { // from class: su1.u0
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return C69808y0.m217915q(function1, uiLinkAction);
                        }
                    };
                    interfaceC3048aMo12172C.mo12187I(objMo12199O);
                }
                interfaceC3048aMo12172C.mo12262r();
                C62938s.m195917d(egdsInlineLinkM88491b, (Function0) objMo12199O, null, interfaceC3048aMo12172C, 0, 4);
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: su1.v0
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C69808y0.m217916r(aVar, function1, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: q */
    public static final Unit m217915q(Function1 function1, UiLinkAction uiLinkAction) {
        function1.invoke(new AbstractC9070a.a(uiLinkAction));
        return Unit.f159932a;
    }

    /* renamed from: r */
    public static final Unit m217916r(AbstractC69758h2.a aVar, Function1 function1, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m217914p(aVar, function1, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: s */
    public static final void m217917s(final AbstractC69758h2.b bVar, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(1919785554);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(bVar) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i15 & 3) == 2 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(1919785554, i15, -1, "com.eg.shareduicomponents.creditcard.presentation.composables.common.SpannableNoWrapText (CreditCardSpannableText.kt:175)");
            }
            C62919e0.m195855b(C3519q2.m15206a(Modifier.INSTANCE, "creditCardNoWrapText"), EgdsStylizedText.m87431b(bVar.getData(), bVar.getData().getText(), null, null, null, 14, null), 0, 1, 0, interfaceC3048aMo12172C, 3078, 20);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: su1.t0
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C69808y0.m217918t(bVar, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: t */
    public static final Unit m217918t(AbstractC69758h2.b bVar, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m217917s(bVar, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: u */
    public static final void m217919u(final AbstractC69758h2.c cVar, AbstractC52073a abstractC52073a, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        final AbstractC52073a abstractC52073a2;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(1909709437);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12268t(cVar) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= (i14 & 64) == 0 ? interfaceC3048aMo12172C.mo12268t(abstractC52073a) : interfaceC3048aMo12172C.mo12203Q(abstractC52073a) ? 32 : 16;
        }
        if ((i15 & 19) == 18 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            abstractC52073a2 = abstractC52073a;
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(1909709437, i15, -1, "com.eg.shareduicomponents.creditcard.presentation.composables.common.SpannablePlainText (CreditCardSpannableText.kt:135)");
            }
            List<String> listM217820a = cVar.m217820a();
            ArrayList arrayList = new ArrayList(C41064g.m123540y(listM217820a, 10));
            Iterator<T> it = listM217820a.iterator();
            while (it.hasNext()) {
                AbstractC52073a abstractC52073a3 = abstractC52073a;
                C18465v0.m46468a((String) it.next(), abstractC52073a3, null, 0, 0, null, interfaceC3048aMo12172C, (AbstractC52073a.f208120e << 3) | (i15 & 112), 60);
                arrayList.add(Unit.f159932a);
                abstractC52073a = abstractC52073a3;
            }
            abstractC52073a2 = abstractC52073a;
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: su1.x0
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C69808y0.m217920v(cVar, abstractC52073a2, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: v */
    public static final Unit m217920v(AbstractC69758h2.c cVar, AbstractC52073a abstractC52073a, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m217919u(cVar, abstractC52073a, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: w */
    public static final void m217921w(final AbstractC69758h2.d dVar, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-175199292);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12268t(dVar) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i15 & 3) == 2 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-175199292, i15, -1, "com.eg.shareduicomponents.creditcard.presentation.composables.common.SpannableStylizedText (CreditCardSpannableText.kt:165)");
            }
            Iterator<T> it = dVar.m217820a().iterator();
            while (it.hasNext()) {
                C18465v0.m46468a((String) it.next(), m217898D(dVar.getData()), null, 0, 0, null, interfaceC3048aMo12172C, AbstractC52073a.f208120e << 3, 60);
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: su1.w0
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C69808y0.m217922x(dVar, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: x */
    public static final Unit m217922x(AbstractC69758h2.d dVar, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m217921w(dVar, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }
}
