package kotlin;

import androidx.compose.foundation.layout.C2008g;
import androidx.compose.foundation.layout.InterfaceC2022k0;
import androidx.compose.foundation.layout.InterfaceC2035o1;
import androidx.compose.p019ui.Modifier;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.egds.components.core.composables.C18465v0;
import com.expediagroup.egds.tokens.C18518c;
import ge.EgdsGraphicText;
import ge.EgdsPlainText;
import java.util.Iterator;
import java.util.List;
import kotlin.C53512x1;
import kotlin.InterfaceC53450i2;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.sequences.Sequence;
import kotlin.text.Regex;
import md0.bm0;
import md3.AbstractC52073a;
import org.jetbrains.annotations.NotNull;
import p307i2.C33520k;
import p655uw.LoyaltySpannableText;
import p658v0.C76975c;
import p659v1.C77035t;
import p659v1.InterfaceC77038w;
import p724x1.C81400d;
import qq1.C62919e0;
import qq1.C62928j;
import re.EgdsStylizedTextFragment;

/* compiled from: LoyaltySpannableText.kt */
@Metadata(m122959d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\u001a5\u0010\t\u001a\u00020\b2\u0006\u0010\u0001\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u0006H\u0007¢\u0006\u0004\b\t\u0010\n\u001a\u001f\u0010\r\u001a\u00020\b2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0003¢\u0006\u0004\b\r\u0010\u000e\u001a\u001f\u0010\u0011\u001a\u00020\b2\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0007\u001a\u00020\u0006H\u0003¢\u0006\u0004\b\u0011\u0010\u0012\u001a\u001f\u0010\u0014\u001a\u00020\b2\u0006\u0010\f\u001a\u00020\u00132\u0006\u0010\u0007\u001a\u00020\u0006H\u0003¢\u0006\u0004\b\u0014\u0010\u0015\u001a\u001f\u0010\u0017\u001a\u00020\b2\u0006\u0010\f\u001a\u00020\u00162\u0006\u0010\u0007\u001a\u00020\u0006H\u0003¢\u0006\u0004\b\u0017\u0010\u0018\u001a\u001d\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u00190\u001b2\u0006\u0010\u001a\u001a\u00020\u0019H\u0000¢\u0006\u0004\b\u001c\u0010\u001d\"\u001b\u0010#\u001a\u00020\u001e8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u001f\u0010 \u001a\u0004\b!\u0010\"¨\u0006$"}, m122960d2 = {"Luw/h;", "data", "Landroidx/compose/ui/Modifier;", "modifier", "Landroidx/compose/foundation/layout/g$e;", "horizontalArrangement", "Lmd3/a;", "defaultTextStyle", "", "j", "(Luw/h;Landroidx/compose/ui/Modifier;Landroidx/compose/foundation/layout/g$e;Lmd3/a;Landroidx/compose/runtime/a;II)V", "Luw/h$a;", "item", "m", "(Luw/h$a;Lmd3/a;Landroidx/compose/runtime/a;I)V", "Lge/p6;", "plainText", "o", "(Lge/p6;Lmd3/a;Landroidx/compose/runtime/a;I)V", "Lre/fu;", "q", "(Lre/fu;Lmd3/a;Landroidx/compose/runtime/a;I)V", "Lge/c4;", "h", "(Lge/c4;Lmd3/a;Landroidx/compose/runtime/a;I)V", "", "string", "Lkotlin/sequences/Sequence;", "u", "(Ljava/lang/String;)Lkotlin/sequences/Sequence;", "Lkotlin/text/Regex;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lkotlin/Lazy;", "t", "()Lkotlin/text/Regex;", "wordsSplitRegex", "loyalty_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: tp1.w */
/* loaded from: classes18.dex */
public final class C73891w {

    /* renamed from: a */
    @NotNull
    public static final Lazy f298522a = LazyKt__LazyJVMKt.m122956b(new Function0() { // from class: tp1.v
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return C73891w.m233069v();
        }
    });

    /* compiled from: LoyaltySpannableText.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: tp1.w$a */
    public static final class a implements Function4<InterfaceC2035o1, String, InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ EgdsGraphicText f298523d;

        /* renamed from: e */
        public final /* synthetic */ AbstractC52073a f298524e;

        public a(EgdsGraphicText egdsGraphicText, AbstractC52073a abstractC52073a) {
            this.f298523d = egdsGraphicText;
            this.f298524e = abstractC52073a;
        }

        /* renamed from: a */
        public final void m233070a(InterfaceC2035o1 EGDSGraphicText, String it, InterfaceC3048a interfaceC3048a, int i14) {
            Intrinsics.checkNotNullParameter(EGDSGraphicText, "$this$EGDSGraphicText");
            Intrinsics.checkNotNullParameter(it, "it");
            if ((i14 & 129) == 128 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1126448633, i14, -1, "com.eg.shareduicomponents.common.GraphicTextItem.<anonymous> (LoyaltySpannableText.kt:104)");
            }
            Sequence<String> sequenceM233068u = C73891w.m233068u(this.f298523d.getText());
            AbstractC52073a abstractC52073a = this.f298524e;
            Iterator<String> it4 = sequenceM233068u.iterator();
            while (it4.hasNext()) {
                C18465v0.m46468a(it4.next(), abstractC52073a, null, 0, 0, null, interfaceC3048a, AbstractC52073a.f208120e << 3, 60);
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function4
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC2035o1 interfaceC2035o1, String str, InterfaceC3048a interfaceC3048a, Integer num) {
            m233070a(interfaceC2035o1, str, interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* compiled from: LoyaltySpannableText.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: tp1.w$b */
    public static final class b implements Function3<InterfaceC2022k0, InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ LoyaltySpannableText f298525d;

        /* renamed from: e */
        public final /* synthetic */ AbstractC52073a f298526e;

        public b(LoyaltySpannableText loyaltySpannableText, AbstractC52073a abstractC52073a) {
            this.f298525d = loyaltySpannableText;
            this.f298526e = abstractC52073a;
        }

        /* renamed from: a */
        public final void m233071a(InterfaceC2022k0 FlowRow, InterfaceC3048a interfaceC3048a, int i14) {
            Intrinsics.checkNotNullParameter(FlowRow, "$this$FlowRow");
            if ((i14 & 17) == 16 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(1237514793, i14, -1, "com.eg.shareduicomponents.common.LoyaltySpannableText.<anonymous>.<anonymous> (LoyaltySpannableText.kt:42)");
            }
            List<LoyaltySpannableText.InlineContent> listM240129a = this.f298525d.m240129a();
            AbstractC52073a abstractC52073a = this.f298526e;
            Iterator<T> it = listM240129a.iterator();
            while (it.hasNext()) {
                C73891w.m233060m((LoyaltySpannableText.InlineContent) it.next(), abstractC52073a, interfaceC3048a, AbstractC52073a.f208120e << 3);
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC2022k0 interfaceC2022k0, InterfaceC3048a interfaceC3048a, Integer num) {
            m233071a(interfaceC2022k0, interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* renamed from: h */
    public static final void m233055h(EgdsGraphicText egdsGraphicText, final AbstractC52073a abstractC52073a, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        final EgdsGraphicText egdsGraphicText2;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(1120036293);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(egdsGraphicText) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= (i14 & 64) == 0 ? interfaceC3048aMo12172C.mo12268t(abstractC52073a) : interfaceC3048aMo12172C.mo12203Q(abstractC52073a) ? 32 : 16;
        }
        if ((i15 & 19) == 18 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            egdsGraphicText2 = egdsGraphicText;
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(1120036293, i15, -1, "com.eg.shareduicomponents.common.GraphicTextItem (LoyaltySpannableText.kt:99)");
            }
            egdsGraphicText2 = egdsGraphicText;
            C62928j.m195883j(null, C18518c.f60317a.m48517z5(interfaceC3048aMo12172C, C18518c.f60318b), egdsGraphicText2, null, C76975c.m241308e(-1126448633, true, new a(egdsGraphicText, abstractC52073a), interfaceC3048aMo12172C, 54), interfaceC3048aMo12172C, ((i15 << 6) & 896) | 24576, 9);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: tp1.s
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C73891w.m233056i(egdsGraphicText2, abstractC52073a, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: i */
    public static final Unit m233056i(EgdsGraphicText egdsGraphicText, AbstractC52073a abstractC52073a, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m233055h(egdsGraphicText, abstractC52073a, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* JADX WARN: Removed duplicated region for block: B:101:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:26:0x004a  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x004f  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0065  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x007b  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x0084  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x0093  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x00ad  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x00af  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x00b2  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x00b5  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x00bc  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x00c1  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x00d6  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x00e0  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x00fe  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x0132  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x013e  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x0142  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x016f  */
    /* JADX WARN: Removed duplicated region for block: B:95:0x01b6  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x01c3  */
    /* renamed from: j */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m233057j(@org.jetbrains.annotations.NotNull final p655uw.LoyaltySpannableText r21, androidx.compose.p019ui.Modifier r22, androidx.compose.foundation.layout.C2008g.e r23, md3.AbstractC52073a r24, androidx.compose.runtime.InterfaceC3048a r25, final int r26, final int r27) {
        /*
            Method dump skipped, instructions count: 462
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.C73891w.m233057j(uw.h, androidx.compose.ui.Modifier, androidx.compose.foundation.layout.g$e, md3.a, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: k */
    public static final Unit m233058k(LoyaltySpannableText loyaltySpannableText, InterfaceC77038w clearAndSetSemantics) {
        Intrinsics.checkNotNullParameter(clearAndSetSemantics, "$this$clearAndSetSemantics");
        C77035t.m241670w0(clearAndSetSemantics, new C81400d(loyaltySpannableText.getText(), null, null, 6, null));
        C77035t.m241632d0(clearAndSetSemantics, loyaltySpannableText.getText());
        return Unit.f159932a;
    }

    /* renamed from: l */
    public static final Unit m233059l(LoyaltySpannableText loyaltySpannableText, Modifier modifier, C2008g.e eVar, AbstractC52073a abstractC52073a, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m233057j(loyaltySpannableText, modifier, eVar, abstractC52073a, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* renamed from: m */
    public static final void m233060m(final LoyaltySpannableText.InlineContent inlineContent, final AbstractC52073a abstractC52073a, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(363200541);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(inlineContent) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= (i14 & 64) == 0 ? interfaceC3048aMo12172C.mo12268t(abstractC52073a) : interfaceC3048aMo12172C.mo12203Q(abstractC52073a) ? 32 : 16;
        }
        if ((i15 & 19) == 18 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(363200541, i15, -1, "com.eg.shareduicomponents.common.LoyaltySpannableTextItem (LoyaltySpannableText.kt:53)");
            }
            EgdsStylizedTextFragment egdsStylizedTextFragment = inlineContent.getEgdsStylizedTextFragment();
            interfaceC3048aMo12172C.mo12271u(-1488727979);
            if (egdsStylizedTextFragment != null) {
                m233064q(egdsStylizedTextFragment, abstractC52073a, interfaceC3048aMo12172C, (AbstractC52073a.f208120e << 3) | (i15 & 112));
                Unit unit = Unit.f159932a;
            }
            interfaceC3048aMo12172C.mo12262r();
            EgdsGraphicText egdsGraphicText = inlineContent.getEgdsGraphicText();
            interfaceC3048aMo12172C.mo12271u(-1488725260);
            if (egdsGraphicText != null) {
                m233055h(egdsGraphicText, abstractC52073a, interfaceC3048aMo12172C, (AbstractC52073a.f208120e << 3) | (i15 & 112));
                Unit unit2 = Unit.f159932a;
            }
            interfaceC3048aMo12172C.mo12262r();
            EgdsPlainText egdsPlainText = inlineContent.getEgdsPlainText();
            if (egdsPlainText != null) {
                m233062o(egdsPlainText, abstractC52073a, interfaceC3048aMo12172C, (i15 & 112) | (AbstractC52073a.f208120e << 3));
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: tp1.r
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C73891w.m233061n(inlineContent, abstractC52073a, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: n */
    public static final Unit m233061n(LoyaltySpannableText.InlineContent inlineContent, AbstractC52073a abstractC52073a, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m233060m(inlineContent, abstractC52073a, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: o */
    public static final void m233062o(final EgdsPlainText egdsPlainText, AbstractC52073a abstractC52073a, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        final AbstractC52073a abstractC52073a2;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-300138431);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(egdsPlainText) ? 4 : 2) | i14;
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
                C3049b.m12472S(-300138431, i15, -1, "com.eg.shareduicomponents.common.PlainTextItem (LoyaltySpannableText.kt:66)");
            }
            Iterator<String> it = m233068u(egdsPlainText.getText()).iterator();
            while (it.hasNext()) {
                C18465v0.m46468a(it.next(), abstractC52073a, null, 0, 0, null, interfaceC3048aMo12172C, (AbstractC52073a.f208120e << 3) | (i15 & 112), 60);
            }
            abstractC52073a2 = abstractC52073a;
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: tp1.t
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C73891w.m233063p(egdsPlainText, abstractC52073a2, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: p */
    public static final Unit m233063p(EgdsPlainText egdsPlainText, AbstractC52073a abstractC52073a, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m233062o(egdsPlainText, abstractC52073a, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: q */
    public static final void m233064q(final EgdsStylizedTextFragment egdsStylizedTextFragment, final AbstractC52073a abstractC52073a, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(1498014739);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(egdsStylizedTextFragment) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= (i14 & 64) == 0 ? interfaceC3048aMo12172C.mo12268t(abstractC52073a) : interfaceC3048aMo12172C.mo12203Q(abstractC52073a) ? 32 : 16;
        }
        if ((i15 & 19) == 18 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(1498014739, i15, -1, "com.eg.shareduicomponents.common.StylizedTextItem (LoyaltySpannableText.kt:76)");
            }
            C33520k c33520kM99539b = egdsStylizedTextFragment.getDecorative() == bm0.f188609h ? C33520k.INSTANCE.m99539b() : C33520k.INSTANCE.m99540c();
            AbstractC52073a abstractC52073aM195860g = egdsStylizedTextFragment.getSize() == null ? C62919e0.m195860g(egdsStylizedTextFragment, Reflection.m123839c(abstractC52073a.getClass()), c33520kM99539b) : C62919e0.m195864k(egdsStylizedTextFragment, c33520kM99539b, 0, 2, null);
            Iterator<String> it = m233068u(egdsStylizedTextFragment.getText()).iterator();
            while (it.hasNext()) {
                C18465v0.m46468a(it.next(), abstractC52073aM195860g, null, 0, 0, null, interfaceC3048aMo12172C, AbstractC52073a.f208120e << 3, 60);
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: tp1.u
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C73891w.m233065r(egdsStylizedTextFragment, abstractC52073a, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: r */
    public static final Unit m233065r(EgdsStylizedTextFragment egdsStylizedTextFragment, AbstractC52073a abstractC52073a, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m233064q(egdsStylizedTextFragment, abstractC52073a, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: t */
    public static final Regex m233067t() {
        return (Regex) f298522a.getValue();
    }

    @NotNull
    /* renamed from: u */
    public static final Sequence<String> m233068u(@NotNull String string) {
        Intrinsics.checkNotNullParameter(string, "string");
        return m233067t().m130256l(string, 0);
    }

    /* renamed from: v */
    public static final Regex m233069v() {
        return new Regex("(?<= )");
    }
}
