package com.p063eg.shareduicomponents.common.composable.egds.text.egdsSpannableText;

import androidx.compose.foundation.layout.C1997d0;
import androidx.compose.foundation.layout.C2008g;
import androidx.compose.foundation.layout.C2032n1;
import androidx.compose.foundation.layout.C2038p1;
import androidx.compose.foundation.layout.C2043r1;
import androidx.compose.foundation.layout.C2049t1;
import androidx.compose.foundation.layout.InterfaceC2022k0;
import androidx.compose.p019ui.C3093f;
import androidx.compose.p019ui.InterfaceC3070c;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.layout.InterfaceC3321k0;
import androidx.compose.p019ui.node.InterfaceC3377c;
import androidx.compose.p019ui.platform.C3519q2;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.expediagroup.egds.components.core.composables.C18400a1;
import com.expediagroup.egds.components.core.composables.C18465v0;
import com.expediagroup.egds.components.core.composables.C18470y;
import com.expediagroup.egds.components.core.composables.EGDSTypographyAttributes;
import com.expediagroup.egds.tokens.C18518c;
import com.expediagroup.p150ui.platform.mojo.protocol.model.TextNodeElement;
import com.p063eg.shareduicomponents.common.composable.egds.text.egdsSpannableText.AbstractC9070a;
import com.p063eg.shareduicomponents.common.composable.egds.text.egdsSpannableText.AbstractC9079e0;
import ge.EgdsGraphicText;
import ge.EgdsHeading;
import ge.EgdsIconText;
import ge.EgdsInlineLink;
import ge.EgdsParagraph;
import ge.EgdsPlainText;
import ge.EgdsSpannableText;
import ge.EgdsStandardLink;
import ge.EgdsStylizedText;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import ke.UiLinkAction;
import kotlin.C53447i;
import kotlin.C53451i3;
import kotlin.C53512x1;
import kotlin.InterfaceC53450i2;
import kotlin.InterfaceC53486r;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.Triple;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import md0.um0;
import md0.vm0;
import md3.AbstractC52073a;
import md3.AbstractC52077e;
import okhttp3.internal.http2.Http2;
import okio.Segment;
import p275h1.AbstractC31158c;
import p415lq.UIGraphicFragment;
import p607t1.C71326e;
import p658v0.C76975c;
import p659v1.C77028m;
import p659v1.C77035t;
import p659v1.InterfaceC77038w;
import p724x1.C81400d;
import pc3.EnumC59867a;
import qq1.C62915c0;
import qq1.C62919e0;
import qq1.C62928j;
import qq1.C62938s;
import qr1.C62963h;
import s72.C68027c;
import s72.C68031g;
import s72.C68032h;

/* compiled from: EGDSSpannableText.kt */
@Metadata(m122959d1 = {"\u0000\u0086\u0001\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u001b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\u001ar\u0010\u0013\u001a\u00020\u00112\u0006\u0010\u0001\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u00062\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\b2\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\n2#\b\u0002\u0010\u0012\u001a\u001d\u0012\u0013\u0012\u00110\r¢\u0006\f\b\u000e\u0012\b\b\u000f\u0012\u0004\b\b(\u0010\u0012\u0004\u0012\u00020\u00110\fH\u0007¢\u0006\u0004\b\u0013\u0010\u0014\u001ab\u0010\u0018\u001a\u00020\u00112\f\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00160\u00152\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\b\u0010\t\u001a\u0004\u0018\u00010\b2\u0006\u0010\u000b\u001a\u00020\n2!\u0010\u0012\u001a\u001d\u0012\u0013\u0012\u00110\r¢\u0006\f\b\u000e\u0012\b\b\u000f\u0012\u0004\b\b(\u0010\u0012\u0004\u0012\u00020\u00110\fH\u0003¢\u0006\u0004\b\u0018\u0010\u0019\u001aS\u0010\"\u001a\u00020\u00112\u0006\u0010\u001b\u001a\u00020\u001a2*\u0010!\u001a&\u0012\"\u0012 \u0012\u0004\u0012\u00020\u001e\u0012\u0004\u0012\u00020\u0016\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020 \u0012\u0004\u0012\u00020 0\u001f0\u001d0\u001c2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0003¢\u0006\u0004\b\"\u0010#\u001ax\u0010$\u001a\u00020\u00112*\u0010!\u001a&\u0012\"\u0012 \u0012\u0004\u0012\u00020\u001e\u0012\u0004\u0012\u00020\u0016\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020 \u0012\u0004\u0012\u00020 0\u001f0\u001d0\u001c2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\b\u0010\t\u001a\u0004\u0018\u00010\b2!\u0010\u0012\u001a\u001d\u0012\u0013\u0012\u00110\r¢\u0006\f\b\u000e\u0012\b\b\u000f\u0012\u0004\b\b(\u0010\u0012\u0004\u0012\u00020\u00110\fH\u0003¢\u0006\u0004\b$\u0010%\u001a#\u0010(\u001a\b\u0012\u0004\u0012\u00020\u00160\u00152\f\u0010'\u001a\b\u0012\u0004\u0012\u00020&0\u0015H\u0002¢\u0006\u0004\b(\u0010)\u001a#\u0010+\u001a\b\u0012\u0004\u0012\u00020\u00160\u00152\f\u0010'\u001a\b\u0012\u0004\u0012\u00020*0\u0015H\u0003¢\u0006\u0004\b+\u0010,\u001aA\u0010.\u001a&\u0012\"\u0012 \u0012\u0004\u0012\u00020\u001e\u0012\u0004\u0012\u00020\u0016\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020 \u0012\u0004\u0012\u00020 0\u001f0\u001d0\u001c2\f\u0010-\u001a\b\u0012\u0004\u0012\u00020\u00160\u0015H\u0002¢\u0006\u0004\b.\u0010)\u001ag\u00101\u001a&\u0012\"\u0012 \u0012\u0004\u0012\u00020\u001e\u0012\u0004\u0012\u00020\u0016\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020 \u0012\u0004\u0012\u00020 0\u001f0\u001d0\u001c2\u0006\u0010/\u001a\u00020\u00162*\u00100\u001a&\u0012\"\u0012 \u0012\u0004\u0012\u00020\u001e\u0012\u0004\u0012\u00020\u0016\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020 \u0012\u0004\u0012\u00020 0\u001f0\u001d0\u001cH\u0002¢\u0006\u0004\b1\u00102\u001ao\u00105\u001a&\u0012\"\u0012 \u0012\u0004\u0012\u00020\u001e\u0012\u0004\u0012\u00020\u0016\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020 \u0012\u0004\u0012\u00020 0\u001f0\u001d0\u001c2*\u00103\u001a&\u0012\"\u0012 \u0012\u0004\u0012\u00020\u001e\u0012\u0004\u0012\u00020\u0016\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020 \u0012\u0004\u0012\u00020 0\u001f0\u001d0\u001c2\u0006\u00104\u001a\u00020\u001e2\u0006\u0010\u0001\u001a\u00020\u0016H\u0002¢\u0006\u0004\b5\u00106\u001a]\u00108\u001a\u00020\u00112$\u00107\u001a \u0012\u0004\u0012\u00020\u001e\u0012\u0004\u0012\u00020\u0016\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020 \u0012\u0004\u0012\u00020 0\u001f0\u001d2\u0006\u0010\u0007\u001a\u00020\u00062\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\b2\u0012\u0010\u0012\u001a\u000e\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\u00110\fH\u0003¢\u0006\u0004\b8\u00109\u001aA\u0010:\u001a\u00020\u00112$\u00107\u001a \u0012\u0004\u0012\u00020\u001e\u0012\u0004\u0012\u00020\u0016\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020 \u0012\u0004\u0012\u00020 0\u001f0\u001d2\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\bH\u0003¢\u0006\u0004\b:\u0010;\u001a=\u0010<\u001a\u00020\u00112$\u00107\u001a \u0012\u0004\u0012\u00020\u001e\u0012\u0004\u0012\u00020\u0016\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020 \u0012\u0004\u0012\u00020 0\u001f0\u001d2\u0006\u0010\u0007\u001a\u00020\u0006H\u0003¢\u0006\u0004\b<\u0010=\u001a5\u0010>\u001a\u00020\u00112$\u00107\u001a \u0012\u0004\u0012\u00020\u001e\u0012\u0004\u0012\u00020\u0016\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020 \u0012\u0004\u0012\u00020 0\u001f0\u001dH\u0003¢\u0006\u0004\b>\u0010?\u001a=\u0010@\u001a\u00020\u00112$\u00107\u001a \u0012\u0004\u0012\u00020\u001e\u0012\u0004\u0012\u00020\u0016\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020 \u0012\u0004\u0012\u00020 0\u001f0\u001d2\u0006\u0010\u0007\u001a\u00020\u0006H\u0003¢\u0006\u0004\b@\u0010=\u001a5\u0010A\u001a\u00020\u00112$\u00107\u001a \u0012\u0004\u0012\u00020\u001e\u0012\u0004\u0012\u00020\u0016\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020 \u0012\u0004\u0012\u00020 0\u001f0\u001dH\u0003¢\u0006\u0004\bA\u0010?\u001a=\u0010B\u001a\u00020\u00112$\u00107\u001a \u0012\u0004\u0012\u00020\u001e\u0012\u0004\u0012\u00020\u0016\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020 \u0012\u0004\u0012\u00020 0\u001f0\u001d2\u0006\u0010\u0007\u001a\u00020\u0006H\u0003¢\u0006\u0004\bB\u0010=\u001aI\u0010C\u001a\u00020\u00112$\u00107\u001a \u0012\u0004\u0012\u00020\u001e\u0012\u0004\u0012\u00020\u0016\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020 \u0012\u0004\u0012\u00020 0\u001f0\u001d2\u0012\u0010\u0012\u001a\u000e\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\u00110\fH\u0003¢\u0006\u0004\bC\u0010D\u001aI\u0010E\u001a\u00020\u00112$\u00107\u001a \u0012\u0004\u0012\u00020\u001e\u0012\u0004\u0012\u00020\u0016\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020 \u0012\u0004\u0012\u00020 0\u001f0\u001d2\u0012\u0010\u0012\u001a\u000e\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\u00110\fH\u0003¢\u0006\u0004\bE\u0010D\u001a\u0017\u0010H\u001a\u00020\u00112\u0006\u0010G\u001a\u00020FH\u0003¢\u0006\u0004\bH\u0010I\u001a\u0019\u0010K\u001a\u0004\u0018\u00010J2\u0006\u0010\u0001\u001a\u00020\u0000H\u0002¢\u0006\u0004\bK\u0010L¨\u0006M"}, m122960d2 = {"Lge/n7;", "data", "Landroidx/compose/ui/Modifier;", "modifier", "Landroidx/compose/foundation/layout/g$e;", "horizontalArrangement", "Lmd3/a;", "defaultTextStyle", "Lmd0/um0;", "defaultHeadingStyle", "Lcom/eg/shareduicomponents/common/composable/egds/text/egdsSpannableText/y;", "egdsSpannableTextState", "Lkotlin/Function1;", "Lcom/eg/shareduicomponents/common/composable/egds/text/egdsSpannableText/a;", "Lkotlin/ParameterName;", "name", "textAction", "", "onAction", "w", "(Lge/n7;Landroidx/compose/ui/Modifier;Landroidx/compose/foundation/layout/g$e;Lmd3/a;Lmd0/um0;Lcom/eg/shareduicomponents/common/composable/egds/text/egdsSpannableText/y;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;II)V", "", "Lcom/eg/shareduicomponents/common/composable/egds/text/egdsSpannableText/e0;", "spannableContentList", "B", "(Ljava/util/List;Landroidx/compose/foundation/layout/g$e;Lmd3/a;Lmd0/um0;Lcom/eg/shareduicomponents/common/composable/egds/text/egdsSpannableText/y;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;I)V", "Lcom/eg/shareduicomponents/common/composable/egds/text/egdsSpannableText/e0$c;", "spannableContent", "", "Lkotlin/Triple;", "", "Lkotlin/Pair;", "", "composableList", "F", "(Lcom/eg/shareduicomponents/common/composable/egds/text/egdsSpannableText/e0$c;Ljava/util/List;Landroidx/compose/foundation/layout/g$e;Lmd3/a;Landroidx/compose/runtime/a;I)V", "D", "(Ljava/util/List;Landroidx/compose/foundation/layout/g$e;Lmd3/a;Lmd0/um0;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;I)V", "Lge/n7$a;", "contents", "j0", "(Ljava/util/List;)Ljava/util/List;", "Lge/n7$b;", "k0", "(Ljava/util/List;Landroidx/compose/runtime/a;I)Ljava/util/List;", "listOfCompleteSpannableTexts", "n0", "spannableType", "spannableInfo", "o0", "(Lcom/eg/shareduicomponents/common/composable/egds/text/egdsSpannableText/e0;Ljava/util/List;)Ljava/util/List;", "listToAdd", TextNodeElement.JSON_PROPERTY_TEXT, "l0", "(Ljava/util/List;Ljava/lang/String;Lcom/eg/shareduicomponents/common/composable/egds/text/egdsSpannableText/e0;)Ljava/util/List;", "slicedText", "H", "(Lkotlin/Triple;Lmd3/a;Lmd0/um0;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;II)V", "L", "(Lkotlin/Triple;Lmd0/um0;Landroidx/compose/runtime/a;II)V", "N", "(Lkotlin/Triple;Lmd3/a;Landroidx/compose/runtime/a;I)V", "S", "(Lkotlin/Triple;Landroidx/compose/runtime/a;I)V", "J", "c0", "U", "P", "(Lkotlin/Triple;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;I)V", "W", "Llq/fi;", "uiGraphFragment", "e0", "(Llq/fi;Landroidx/compose/runtime/a;I)V", "Lke/s3;", "m0", "(Lge/n7;)Lke/s3;", "common_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: com.eg.shareduicomponents.common.composable.egds.text.egdsSpannableText.x */
/* loaded from: classes18.dex */
public final class C9098x {

    /* compiled from: EGDSSpannableText.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: com.eg.shareduicomponents.common.composable.egds.text.egdsSpannableText.x$a */
    public static final class a implements Function3<InterfaceC2022k0, InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ EgdsSpannableText f44817d;

        /* renamed from: e */
        public final /* synthetic */ AbstractC52073a f44818e;

        /* renamed from: f */
        public final /* synthetic */ um0 f44819f;

        /* renamed from: g */
        public final /* synthetic */ Function1<AbstractC9070a, Unit> f44820g;

        /* JADX WARN: Multi-variable type inference failed */
        public a(EgdsSpannableText egdsSpannableText, AbstractC52073a abstractC52073a, um0 um0Var, Function1<? super AbstractC9070a, Unit> function1) {
            this.f44817d = egdsSpannableText;
            this.f44818e = abstractC52073a;
            this.f44819f = um0Var;
            this.f44820g = function1;
        }

        /* renamed from: a */
        public final void m35891a(InterfaceC2022k0 FlowRow, InterfaceC3048a interfaceC3048a, int i14) {
            Intrinsics.checkNotNullParameter(FlowRow, "$this$FlowRow");
            if ((i14 & 17) == 16 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1758221992, i14, -1, "com.eg.shareduicomponents.common.composable.egds.text.egdsSpannableText.EGDSSpannableText.<anonymous>.<anonymous> (EGDSSpannableText.kt:95)");
            }
            List listM35877n0 = C9098x.m35877n0(C9098x.m35871k0(this.f44817d.m87961d(), interfaceC3048a, 0));
            AbstractC52073a abstractC52073a = this.f44818e;
            um0 um0Var = this.f44819f;
            Function1<AbstractC9070a, Unit> function1 = this.f44820g;
            Iterator it = listM35877n0.iterator();
            while (it.hasNext()) {
                C9098x.m35831H((Triple) it.next(), abstractC52073a, um0Var, function1, interfaceC3048a, AbstractC52073a.f208120e << 3, 0);
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC2022k0 interfaceC2022k0, InterfaceC3048a interfaceC3048a, Integer num) {
            m35891a(interfaceC2022k0, interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* compiled from: EGDSSpannableText.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: com.eg.shareduicomponents.common.composable.egds.text.egdsSpannableText.x$b */
    public static final class b implements Function3<InterfaceC2022k0, InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ List<AbstractC9079e0> f44821d;

        /* renamed from: e */
        public final /* synthetic */ AbstractC52073a f44822e;

        /* renamed from: f */
        public final /* synthetic */ um0 f44823f;

        /* renamed from: g */
        public final /* synthetic */ Function1<AbstractC9070a, Unit> f44824g;

        /* JADX WARN: Multi-variable type inference failed */
        public b(List<AbstractC9079e0> list, AbstractC52073a abstractC52073a, um0 um0Var, Function1<? super AbstractC9070a, Unit> function1) {
            this.f44821d = list;
            this.f44822e = abstractC52073a;
            this.f44823f = um0Var;
            this.f44824g = function1;
        }

        /* renamed from: a */
        public final void m35892a(InterfaceC2022k0 FlowRow, InterfaceC3048a interfaceC3048a, int i14) {
            Intrinsics.checkNotNullParameter(FlowRow, "$this$FlowRow");
            if ((i14 & 17) == 16 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(1971534379, i14, -1, "com.eg.shareduicomponents.common.composable.egds.text.egdsSpannableText.EGDSSpannableText.<anonymous>.<anonymous> (EGDSSpannableText.kt:118)");
            }
            List listM35877n0 = C9098x.m35877n0(this.f44821d);
            AbstractC52073a abstractC52073a = this.f44822e;
            um0 um0Var = this.f44823f;
            Function1<AbstractC9070a, Unit> function1 = this.f44824g;
            Iterator it = listM35877n0.iterator();
            while (it.hasNext()) {
                C9098x.m35831H((Triple) it.next(), abstractC52073a, um0Var, function1, interfaceC3048a, AbstractC52073a.f208120e << 3, 0);
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC2022k0 interfaceC2022k0, InterfaceC3048a interfaceC3048a, Integer num) {
            m35892a(interfaceC2022k0, interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* compiled from: EGDSSpannableText.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: com.eg.shareduicomponents.common.composable.egds.text.egdsSpannableText.x$c */
    public static final class c implements Function3<InterfaceC2022k0, InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ List<Triple<String, AbstractC9079e0, Pair<Boolean, Boolean>>> f44825d;

        /* renamed from: e */
        public final /* synthetic */ AbstractC52073a f44826e;

        /* renamed from: f */
        public final /* synthetic */ um0 f44827f;

        /* renamed from: g */
        public final /* synthetic */ Function1<AbstractC9070a, Unit> f44828g;

        /* JADX WARN: Multi-variable type inference failed */
        public c(List<Triple<String, AbstractC9079e0, Pair<Boolean, Boolean>>> list, AbstractC52073a abstractC52073a, um0 um0Var, Function1<? super AbstractC9070a, Unit> function1) {
            this.f44825d = list;
            this.f44826e = abstractC52073a;
            this.f44827f = um0Var;
            this.f44828g = function1;
        }

        /* renamed from: a */
        public final void m35893a(InterfaceC2022k0 FlowRow, InterfaceC3048a interfaceC3048a, int i14) {
            Intrinsics.checkNotNullParameter(FlowRow, "$this$FlowRow");
            if ((i14 & 17) == 16 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(1799556141, i14, -1, "com.eg.shareduicomponents.common.composable.egds.text.egdsSpannableText.FlowRowSlicedSpannable.<anonymous> (EGDSSpannableText.kt:216)");
            }
            List<Triple<String, AbstractC9079e0, Pair<Boolean, Boolean>>> list = this.f44825d;
            AbstractC52073a abstractC52073a = this.f44826e;
            um0 um0Var = this.f44827f;
            Function1<AbstractC9070a, Unit> function1 = this.f44828g;
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                C9098x.m35831H((Triple) it.next(), abstractC52073a, um0Var, function1, interfaceC3048a, AbstractC52073a.f208120e << 3, 0);
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC2022k0 interfaceC2022k0, InterfaceC3048a interfaceC3048a, Integer num) {
            m35893a(interfaceC2022k0, interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* compiled from: EGDSSpannableText.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: com.eg.shareduicomponents.common.composable.egds.text.egdsSpannableText.x$d */
    public static final class d implements Function3<InterfaceC2022k0, InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ List<Triple<String, AbstractC9079e0, Pair<Boolean, Boolean>>> f44829d;

        /* renamed from: e */
        public final /* synthetic */ AbstractC52073a f44830e;

        public d(List<Triple<String, AbstractC9079e0, Pair<Boolean, Boolean>>> list, AbstractC52073a abstractC52073a) {
            this.f44829d = list;
            this.f44830e = abstractC52073a;
        }

        /* renamed from: a */
        public final void m35894a(InterfaceC2022k0 FlowRow, InterfaceC3048a interfaceC3048a, int i14) {
            Intrinsics.checkNotNullParameter(FlowRow, "$this$FlowRow");
            if ((i14 & 17) == 16 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(-188295547, i14, -1, "com.eg.shareduicomponents.common.composable.egds.text.egdsSpannableText.IndentedSpannableIconText.<anonymous>.<anonymous> (EGDSSpannableText.kt:191)");
            }
            List<Triple<String, AbstractC9079e0, Pair<Boolean, Boolean>>> list = this.f44829d;
            AbstractC52073a abstractC52073a = this.f44830e;
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                Triple triple = (Triple) it.next();
                C18465v0.m46468a((String) triple.m122988d(), abstractC52073a, C3519q2.m15206a(Modifier.INSTANCE, "IconTextText"), 0, 0, null, interfaceC3048a, (AbstractC52073a.f208120e << 3) | 384, 56);
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC2022k0 interfaceC2022k0, InterfaceC3048a interfaceC3048a, Integer num) {
            m35894a(interfaceC2022k0, interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* renamed from: A */
    public static final Unit m35824A(EgdsSpannableText egdsSpannableText, Modifier modifier, C2008g.e eVar, AbstractC52073a abstractC52073a, um0 um0Var, C9099y c9099y, Function1 function1, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m35887w(egdsSpannableText, modifier, eVar, abstractC52073a, um0Var, c9099y, function1, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* JADX WARN: Removed duplicated region for block: B:73:0x010f  */
    /* renamed from: B */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m35825B(final java.util.List<? extends com.p063eg.shareduicomponents.common.composable.egds.text.egdsSpannableText.AbstractC9079e0> r16, final androidx.compose.foundation.layout.C2008g.e r17, final md3.AbstractC52073a r18, final md0.um0 r19, final com.p063eg.shareduicomponents.common.composable.egds.text.egdsSpannableText.C9099y r20, final kotlin.jvm.functions.Function1<? super com.p063eg.shareduicomponents.common.composable.egds.text.egdsSpannableText.AbstractC9070a, kotlin.Unit> r21, androidx.compose.runtime.InterfaceC3048a r22, final int r23) {
        /*
            Method dump skipped, instructions count: 358
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.p063eg.shareduicomponents.common.composable.egds.text.egdsSpannableText.C9098x.m35825B(java.util.List, androidx.compose.foundation.layout.g$e, md3.a, md0.um0, com.eg.shareduicomponents.common.composable.egds.text.egdsSpannableText.y, kotlin.jvm.functions.Function1, androidx.compose.runtime.a, int):void");
    }

    /* renamed from: C */
    public static final Unit m35826C(List list, C2008g.e eVar, AbstractC52073a abstractC52073a, um0 um0Var, C9099y c9099y, Function1 function1, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m35825B(list, eVar, abstractC52073a, um0Var, c9099y, function1, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: D */
    public static final void m35827D(final List<Triple<String, AbstractC9079e0, Pair<Boolean, Boolean>>> list, final C2008g.e eVar, final AbstractC52073a abstractC52073a, final um0 um0Var, final Function1<? super AbstractC9070a, Unit> function1, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-1449069112);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(list) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12268t(eVar) ? 32 : 16;
        }
        if ((i14 & 384) == 0) {
            i15 |= (i14 & 512) == 0 ? interfaceC3048aMo12172C.mo12268t(abstractC52073a) : interfaceC3048aMo12172C.mo12203Q(abstractC52073a) ? 256 : 128;
        }
        if ((i14 & 3072) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12268t(um0Var) ? 2048 : 1024;
        }
        if ((i14 & 24576) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(function1) ? Http2.INITIAL_MAX_FRAME_SIZE : Segment.SIZE;
        }
        if ((i15 & 9363) == 9362 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1449069112, i15, -1, "com.eg.shareduicomponents.common.composable.egds.text.egdsSpannableText.FlowRowSlicedSpannable (EGDSSpannableText.kt:211)");
            }
            C1997d0.m7318a(null, eVar, C2008g.f10113a.m7421b(), 0, 0, null, C76975c.m241308e(1799556141, true, new c(list, abstractC52073a, um0Var, function1), interfaceC3048aMo12172C, 54), interfaceC3048aMo12172C, (i15 & 112) | 1573248, 57);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: com.eg.shareduicomponents.common.composable.egds.text.egdsSpannableText.c
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C9098x.m35828E(list, eVar, abstractC52073a, um0Var, function1, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: E */
    public static final Unit m35828E(List list, C2008g.e eVar, AbstractC52073a abstractC52073a, um0 um0Var, Function1 function1, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m35827D(list, eVar, abstractC52073a, um0Var, function1, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: F */
    public static final void m35829F(final AbstractC9079e0.c cVar, final List<Triple<String, AbstractC9079e0, Pair<Boolean, Boolean>>> list, final C2008g.e eVar, final AbstractC52073a abstractC52073a, InterfaceC3048a interfaceC3048a, final int i14) {
        AbstractC9079e0.c cVar2;
        int i15;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-622179396);
        if ((i14 & 6) == 0) {
            cVar2 = cVar;
            i15 = (interfaceC3048aMo12172C.mo12203Q(cVar2) ? 4 : 2) | i14;
        } else {
            cVar2 = cVar;
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(list) ? 32 : 16;
        }
        if ((i14 & 384) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12268t(eVar) ? 256 : 128;
        }
        if ((i14 & 3072) == 0) {
            i15 |= (i14 & 4096) == 0 ? interfaceC3048aMo12172C.mo12268t(abstractC52073a) : interfaceC3048aMo12172C.mo12203Q(abstractC52073a) ? 2048 : 1024;
        }
        if ((i15 & 1171) == 1170 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-622179396, i15, -1, "com.eg.shareduicomponents.common.composable.egds.text.egdsSpannableText.IndentedSpannableIconText (EGDSSpannableText.kt:166)");
            }
            Modifier.Companion companion = Modifier.INSTANCE;
            Modifier modifierM15206a = C3519q2.m15206a(companion, "IndentSpannableIconText");
            C2008g c2008g = C2008g.f10113a;
            InterfaceC3321k0 interfaceC3321k0M7537b = C2032n1.m7537b(c2008g.m7426g(), InterfaceC3070c.INSTANCE.m12809l(), interfaceC3048aMo12172C, 0);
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
            Integer numM195972m = C62963h.m195972m(cVar2.getData().getIcon().getIcon().getToken(), "icon__", interfaceC3048aMo12172C, 48, 0);
            interfaceC3048aMo12172C.mo12271u(-1339270363);
            if (numM195972m != null) {
                C18470y.m46501b(C71326e.m223049c(numM195972m.intValue(), interfaceC3048aMo12172C, 0), C68031g.m213507b(cVar2.getData().getIcon().getIcon().getSize()), C3519q2.m15206a(companion, "IconTextIcon"), cVar2.getData().getIcon().getIcon().getDescription(), C68032h.m213511b(cVar2.getData().getIcon().getIcon().getTheme()), interfaceC3048aMo12172C, 384, 0);
                C2049t1.m7612a(C2043r1.m7557A(companion, C18518c.f60317a.m48517z5(interfaceC3048aMo12172C, C18518c.f60318b)), interfaceC3048aMo12172C, 0);
            }
            interfaceC3048aMo12172C.mo12262r();
            C1997d0.m7318a(null, eVar, c2008g.m7421b(), 0, 0, null, C76975c.m241308e(-188295547, true, new d(list, abstractC52073a), interfaceC3048aMo12172C, 54), interfaceC3048aMo12172C, ((i15 >> 3) & 112) | 1573248, 57);
            interfaceC3048aMo12172C = interfaceC3048aMo12172C;
            interfaceC3048aMo12172C.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: com.eg.shareduicomponents.common.composable.egds.text.egdsSpannableText.u
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C9098x.m35830G(cVar, list, eVar, abstractC52073a, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: G */
    public static final Unit m35830G(AbstractC9079e0.c cVar, List list, C2008g.e eVar, AbstractC52073a abstractC52073a, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m35829F(cVar, list, eVar, abstractC52073a, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: H */
    public static final void m35831H(final Triple<String, ? extends AbstractC9079e0, Pair<Boolean, Boolean>> triple, final AbstractC52073a abstractC52073a, um0 um0Var, final Function1<? super AbstractC9070a, Unit> function1, InterfaceC3048a interfaceC3048a, final int i14, final int i15) {
        int i16;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-746034614);
        if ((i15 & 1) != 0) {
            i16 = i14 | 6;
        } else if ((i14 & 6) == 0) {
            i16 = (interfaceC3048aMo12172C.mo12268t(triple) ? 4 : 2) | i14;
        } else {
            i16 = i14;
        }
        if ((i15 & 2) != 0) {
            i16 |= 48;
        } else if ((i14 & 48) == 0) {
            i16 |= (i14 & 64) == 0 ? interfaceC3048aMo12172C.mo12268t(abstractC52073a) : interfaceC3048aMo12172C.mo12203Q(abstractC52073a) ? 32 : 16;
        }
        int i17 = i15 & 4;
        if (i17 != 0) {
            i16 |= 384;
        } else if ((i14 & 384) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12268t(um0Var) ? 256 : 128;
        }
        if ((i15 & 8) != 0) {
            i16 |= 3072;
        } else if ((i14 & 3072) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12203Q(function1) ? 2048 : 1024;
        }
        if ((i16 & 1171) == 1170 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (i17 != 0) {
                um0Var = null;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(-746034614, i16, -1, "com.eg.shareduicomponents.common.composable.egds.text.egdsSpannableText.SlicedSpannable (EGDSSpannableText.kt:431)");
            }
            AbstractC9079e0 abstractC9079e0M122989e = triple.m122989e();
            if (abstractC9079e0M122989e instanceof AbstractC9079e0.b) {
                interfaceC3048aMo12172C.mo12271u(1207967331);
                m35835L(triple, um0Var, interfaceC3048aMo12172C, (i16 & 14) | ((i16 >> 3) & 112), 0);
                interfaceC3048aMo12172C.mo12262r();
            } else if (abstractC9079e0M122989e instanceof AbstractC9079e0.c) {
                interfaceC3048aMo12172C.mo12271u(1208097221);
                m35837N(triple, abstractC52073a, interfaceC3048aMo12172C, (i16 & 14) | (AbstractC52073a.f208120e << 3) | (i16 & 112));
                interfaceC3048aMo12172C.mo12262r();
            } else if (abstractC9079e0M122989e instanceof AbstractC9079e0.e) {
                interfaceC3048aMo12172C.mo12271u(1208225654);
                m35842S(triple, interfaceC3048aMo12172C, i16 & 14);
                interfaceC3048aMo12172C.mo12262r();
            } else if (abstractC9079e0M122989e instanceof AbstractC9079e0.f) {
                interfaceC3048aMo12172C.mo12271u(1208338308);
                m35844U(triple, abstractC52073a, interfaceC3048aMo12172C, (i16 & 14) | (AbstractC52073a.f208120e << 3) | (i16 & 112));
                interfaceC3048aMo12172C.mo12262r();
            } else if (abstractC9079e0M122989e instanceof AbstractC9079e0.h) {
                interfaceC3048aMo12172C.mo12271u(1208470771);
                m35855c0(triple, interfaceC3048aMo12172C, i16 & 14);
                interfaceC3048aMo12172C.mo12262r();
            } else if (abstractC9079e0M122989e instanceof AbstractC9079e0.a) {
                interfaceC3048aMo12172C.mo12271u(1208588354);
                m35833J(triple, abstractC52073a, interfaceC3048aMo12172C, (i16 & 14) | (AbstractC52073a.f208120e << 3) | (i16 & 112));
                interfaceC3048aMo12172C.mo12262r();
            } else if (abstractC9079e0M122989e instanceof AbstractC9079e0.g) {
                interfaceC3048aMo12172C.mo12271u(1208723049);
                m35846W(triple, function1, interfaceC3048aMo12172C, (i16 & 14) | ((i16 >> 6) & 112));
                interfaceC3048aMo12172C.mo12262r();
            } else {
                if (!(abstractC9079e0M122989e instanceof AbstractC9079e0.d)) {
                    interfaceC3048aMo12172C.mo12271u(-1069413655);
                    interfaceC3048aMo12172C.mo12262r();
                    throw new NoWhenBranchMatchedException();
                }
                interfaceC3048aMo12172C.mo12271u(1208848971);
                m35839P(triple, function1, interfaceC3048aMo12172C, (i16 & 14) | ((i16 >> 6) & 112));
                interfaceC3048aMo12172C.mo12262r();
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        final um0 um0Var2 = um0Var;
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: com.eg.shareduicomponents.common.composable.egds.text.egdsSpannableText.s
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C9098x.m35832I(triple, abstractC52073a, um0Var2, function1, i14, i15, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: I */
    public static final Unit m35832I(Triple triple, AbstractC52073a abstractC52073a, um0 um0Var, Function1 function1, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m35831H(triple, abstractC52073a, um0Var, function1, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* renamed from: J */
    public static final void m35833J(final Triple<String, ? extends AbstractC9079e0, Pair<Boolean, Boolean>> triple, AbstractC52073a abstractC52073a, InterfaceC3048a interfaceC3048a, final int i14) {
        final AbstractC52073a abstractC52073a2;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-2138100948);
        int i15 = (i14 & 6) == 0 ? (interfaceC3048aMo12172C.mo12268t(triple) ? 4 : 2) | i14 : i14;
        if ((i14 & 48) == 0) {
            i15 |= (i14 & 64) == 0 ? interfaceC3048aMo12172C.mo12268t(abstractC52073a) : interfaceC3048aMo12172C.mo12203Q(abstractC52073a) ? 32 : 16;
        }
        if ((i15 & 19) == 18 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            abstractC52073a2 = abstractC52073a;
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-2138100948, i15, -1, "com.eg.shareduicomponents.common.composable.egds.text.egdsSpannableText.SpannableGraphicText (EGDSSpannableText.kt:533)");
            }
            InterfaceC3070c.c cVarM12806i = InterfaceC3070c.INSTANCE.m12806i();
            Modifier.Companion companion = Modifier.INSTANCE;
            InterfaceC3321k0 interfaceC3321k0M7537b = C2032n1.m7537b(C2008g.f10113a.m7426g(), cVarM12806i, interfaceC3048aMo12172C, 48);
            int iM167445a = C53447i.m167445a(interfaceC3048aMo12172C, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048aMo12172C.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048aMo12172C, companion);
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
            AbstractC9079e0 abstractC9079e0M122989e = triple.m122989e();
            Intrinsics.m123813h(abstractC9079e0M122989e, "null cannot be cast to non-null type com.eg.shareduicomponents.common.composable.egds.text.egdsSpannableText.SpannableTextContentType.SpannableGraphicText");
            AbstractC9079e0.a aVar = (AbstractC9079e0.a) abstractC9079e0M122989e;
            List<EgdsGraphicText.TrailingGraphic> listM87414e = aVar.getData().m87414e();
            UIGraphicFragment uIGraphicFragment = aVar.getData().getGraphic().getUIGraphicFragment();
            interfaceC3048aMo12172C.mo12271u(-1098031588);
            if (triple.m122990f().m122970e().booleanValue()) {
                m35859e0(uIGraphicFragment, interfaceC3048aMo12172C, 0);
                C2049t1.m7612a(C2043r1.m7557A(companion, C18518c.f60317a.m48517z5(interfaceC3048aMo12172C, C18518c.f60318b)), interfaceC3048aMo12172C, 0);
            }
            interfaceC3048aMo12172C.mo12262r();
            abstractC52073a2 = abstractC52073a;
            C18465v0.m46468a(triple.m122988d(), abstractC52073a2, null, 0, 0, null, interfaceC3048aMo12172C, (AbstractC52073a.f208120e << 3) | (i15 & 112), 60);
            interfaceC3048aMo12172C.mo12271u(-1098022072);
            if (triple.m122990f().m122971f().booleanValue() && listM87414e != null) {
                for (EgdsGraphicText.TrailingGraphic trailingGraphic : listM87414e) {
                    C2049t1.m7612a(C2043r1.m7557A(Modifier.INSTANCE, C18518c.f60317a.m48517z5(interfaceC3048aMo12172C, C18518c.f60318b)), interfaceC3048aMo12172C, 0);
                    m35859e0(trailingGraphic.getUIGraphicFragment(), interfaceC3048aMo12172C, 0);
                }
            }
            interfaceC3048aMo12172C.mo12262r();
            interfaceC3048aMo12172C.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: com.eg.shareduicomponents.common.composable.egds.text.egdsSpannableText.t
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C9098x.m35834K(triple, abstractC52073a2, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: K */
    public static final Unit m35834K(Triple triple, AbstractC52073a abstractC52073a, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m35833J(triple, abstractC52073a, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* JADX WARN: Removed duplicated region for block: B:30:0x0052  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x0054  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x0057  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x005e  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x0079  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x00ab  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x00b5  */
    /* JADX WARN: Removed duplicated region for block: B:47:? A[RETURN, SYNTHETIC] */
    /* renamed from: L */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m35835L(final kotlin.Triple<java.lang.String, ? extends com.p063eg.shareduicomponents.common.composable.egds.text.egdsSpannableText.AbstractC9079e0, kotlin.Pair<java.lang.Boolean, java.lang.Boolean>> r20, md0.um0 r21, androidx.compose.runtime.InterfaceC3048a r22, final int r23, final int r24) {
        /*
            r0 = r20
            r1 = r23
            r2 = r24
            r3 = 2066837468(0x7b316fdc, float:9.213053E35)
            r4 = r22
            androidx.compose.runtime.a r7 = r4.mo12172C(r3)
            r4 = r2 & 1
            if (r4 == 0) goto L16
            r4 = r1 | 6
            goto L26
        L16:
            r4 = r1 & 6
            if (r4 != 0) goto L25
            boolean r4 = r7.mo12268t(r0)
            if (r4 == 0) goto L22
            r4 = 4
            goto L23
        L22:
            r4 = 2
        L23:
            r4 = r4 | r1
            goto L26
        L25:
            r4 = r1
        L26:
            r5 = r2 & 2
            if (r5 == 0) goto L2f
            r4 = r4 | 48
        L2c:
            r6 = r21
            goto L41
        L2f:
            r6 = r1 & 48
            if (r6 != 0) goto L2c
            r6 = r21
            boolean r8 = r7.mo12268t(r6)
            if (r8 == 0) goto L3e
            r8 = 32
            goto L40
        L3e:
            r8 = 16
        L40:
            r4 = r4 | r8
        L41:
            r8 = r4 & 19
            r9 = 18
            if (r8 != r9) goto L52
            boolean r8 = r7.mo12229d()
            if (r8 != 0) goto L4e
            goto L52
        L4e:
            r7.mo12256p()
            goto Laf
        L52:
            if (r5 == 0) goto L57
            r5 = 0
            r10 = r5
            goto L58
        L57:
            r10 = r6
        L58:
            boolean r5 = androidx.compose.runtime.C3049b.m12463J()
            if (r5 == 0) goto L64
            r5 = -1
            java.lang.String r6 = "com.eg.shareduicomponents.common.composable.egds.text.egdsSpannableText.SpannableHeading (EGDSSpannableText.kt:464)"
            androidx.compose.runtime.C3049b.m12472S(r3, r4, r5, r6)
        L64:
            java.lang.Object r3 = r0.m122989e()
            java.lang.String r4 = "null cannot be cast to non-null type com.eg.shareduicomponents.common.composable.egds.text.egdsSpannableText.SpannableTextContentType.SpannableHeading"
            kotlin.jvm.internal.Intrinsics.m123813h(r3, r4)
            com.eg.shareduicomponents.common.composable.egds.text.egdsSpannableText.e0$b r3 = (com.p063eg.shareduicomponents.common.composable.egds.text.egdsSpannableText.AbstractC9079e0.b) r3
            ge.g4 r3 = r3.getData()
            md0.um0 r3 = r3.getHeadingType()
            if (r3 != 0) goto L7a
            r3 = r10
        L7a:
            com.expediagroup.egds.components.core.composables.z0 r11 = new com.expediagroup.egds.components.core.composables.z0
            java.lang.Object r4 = r0.m122988d()
            r12 = r4
            java.lang.String r12 = (java.lang.String) r12
            r18 = 58
            r19 = 0
            r13 = 0
            r14 = 1
            r15 = 0
            r16 = 0
            r17 = 0
            r11.<init>(r12, r13, r14, r15, r16, r17, r18, r19)
            md3.e r6 = s72.C68026b.m213495a(r3)
            int r3 = com.expediagroup.egds.components.core.composables.EGDSTypographyAttributes.f58720g
            int r3 = r3 << 3
            int r4 = md3.AbstractC52077e.f208154a
            int r4 = r4 << 6
            r8 = r3 | r4
            r9 = 1
            r4 = 0
            r5 = r11
            com.expediagroup.egds.components.core.composables.C18400a1.m45685a(r4, r5, r6, r7, r8, r9)
            boolean r3 = androidx.compose.runtime.C3049b.m12463J()
            if (r3 == 0) goto Lae
            androidx.compose.runtime.C3049b.m12471R()
        Lae:
            r6 = r10
        Laf:
            n0.i2 r3 = r7.mo12181F()
            if (r3 == 0) goto Lbd
            com.eg.shareduicomponents.common.composable.egds.text.egdsSpannableText.d r4 = new com.eg.shareduicomponents.common.composable.egds.text.egdsSpannableText.d
            r4.<init>()
            r3.mo12535a(r4)
        Lbd:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.p063eg.shareduicomponents.common.composable.egds.text.egdsSpannableText.C9098x.m35835L(kotlin.Triple, md0.um0, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: M */
    public static final Unit m35836M(Triple triple, um0 um0Var, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m35835L(triple, um0Var, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* renamed from: N */
    public static final void m35837N(final Triple<String, ? extends AbstractC9079e0, Pair<Boolean, Boolean>> triple, AbstractC52073a abstractC52073a, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        final AbstractC52073a abstractC52073a2;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-590960611);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12268t(triple) ? 4 : 2) | i14;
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
                C3049b.m12472S(-590960611, i15, -1, "com.eg.shareduicomponents.common.composable.egds.text.egdsSpannableText.SpannableIconText (EGDSSpannableText.kt:482)");
            }
            InterfaceC3070c.c cVarM12806i = InterfaceC3070c.INSTANCE.m12806i();
            Modifier.Companion companion = Modifier.INSTANCE;
            InterfaceC3321k0 interfaceC3321k0M7537b = C2032n1.m7537b(C2008g.f10113a.m7426g(), cVarM12806i, interfaceC3048aMo12172C, 48);
            int iM167445a = C53447i.m167445a(interfaceC3048aMo12172C, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048aMo12172C.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048aMo12172C, companion);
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
            interfaceC3048aMo12172C.mo12271u(1832598905);
            if (triple.m122990f().m122970e().booleanValue()) {
                AbstractC9079e0 abstractC9079e0M122989e = triple.m122989e();
                Intrinsics.m123813h(abstractC9079e0M122989e, "null cannot be cast to non-null type com.eg.shareduicomponents.common.composable.egds.text.egdsSpannableText.SpannableTextContentType.SpannableIconText");
                Integer numM195972m = C62963h.m195972m(((AbstractC9079e0.c) abstractC9079e0M122989e).getData().getIcon().getIcon().getToken(), "icon__", interfaceC3048aMo12172C, 48, 0);
                if (numM195972m != null) {
                    int iIntValue = numM195972m.intValue();
                    Modifier modifierM15206a = C3519q2.m15206a(companion, "IconTextIcon");
                    AbstractC31158c abstractC31158cM223049c = C71326e.m223049c(iIntValue, interfaceC3048aMo12172C, 0);
                    AbstractC9079e0 abstractC9079e0M122989e2 = triple.m122989e();
                    Intrinsics.m123813h(abstractC9079e0M122989e2, "null cannot be cast to non-null type com.eg.shareduicomponents.common.composable.egds.text.egdsSpannableText.SpannableTextContentType.SpannableIconText");
                    EnumC59867a enumC59867aM213507b = C68031g.m213507b(((AbstractC9079e0.c) abstractC9079e0M122989e2).getData().getIcon().getIcon().getSize());
                    AbstractC9079e0 abstractC9079e0M122989e3 = triple.m122989e();
                    Intrinsics.m123813h(abstractC9079e0M122989e3, "null cannot be cast to non-null type com.eg.shareduicomponents.common.composable.egds.text.egdsSpannableText.SpannableTextContentType.SpannableIconText");
                    String description = ((AbstractC9079e0.c) abstractC9079e0M122989e3).getData().getIcon().getIcon().getDescription();
                    AbstractC9079e0 abstractC9079e0M122989e4 = triple.m122989e();
                    Intrinsics.m123813h(abstractC9079e0M122989e4, "null cannot be cast to non-null type com.eg.shareduicomponents.common.composable.egds.text.egdsSpannableText.SpannableTextContentType.SpannableIconText");
                    C18470y.m46501b(abstractC31158cM223049c, enumC59867aM213507b, modifierM15206a, description, C68032h.m213511b(((AbstractC9079e0.c) abstractC9079e0M122989e4).getData().getIcon().getIcon().getTheme()), interfaceC3048aMo12172C, 384, 0);
                    C2049t1.m7612a(C2043r1.m7557A(companion, C18518c.f60317a.m48517z5(interfaceC3048aMo12172C, C18518c.f60318b)), interfaceC3048aMo12172C, 0);
                }
            }
            interfaceC3048aMo12172C.mo12262r();
            abstractC52073a2 = abstractC52073a;
            C18465v0.m46468a(triple.m122988d(), abstractC52073a2, C3519q2.m15206a(companion, "IconTextText"), 0, 0, null, interfaceC3048aMo12172C, (AbstractC52073a.f208120e << 3) | 384 | (i15 & 112), 56);
            interfaceC3048aMo12172C = interfaceC3048aMo12172C;
            interfaceC3048aMo12172C.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: com.eg.shareduicomponents.common.composable.egds.text.egdsSpannableText.v
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C9098x.m35838O(triple, abstractC52073a2, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: O */
    public static final Unit m35838O(Triple triple, AbstractC52073a abstractC52073a, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m35837N(triple, abstractC52073a, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: P */
    public static final void m35839P(final Triple<String, ? extends AbstractC9079e0, Pair<Boolean, Boolean>> triple, final Function1<? super AbstractC9070a, Unit> function1, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-197967516);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12268t(triple) ? 4 : 2) | i14;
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
                C3049b.m12472S(-197967516, i15, -1, "com.eg.shareduicomponents.common.composable.egds.text.egdsSpannableText.SpannableInlineLink (EGDSSpannableText.kt:585)");
            }
            AbstractC9079e0 abstractC9079e0M122989e = triple.m122989e();
            Intrinsics.m123813h(abstractC9079e0M122989e, "null cannot be cast to non-null type com.eg.shareduicomponents.common.composable.egds.text.egdsSpannableText.SpannableTextContentType.SpannableInlineLink");
            EgdsInlineLink egdsInlineLinkM88491b = EgdsInlineLink.m88491b(((AbstractC9079e0.d) abstractC9079e0M122989e).getData(), triple.m122988d(), false, null, null, 14, null);
            final UiLinkAction uiLinkAction = egdsInlineLinkM88491b.getLinkAction().getUiLinkAction();
            interfaceC3048aMo12172C.mo12271u(-215452072);
            boolean zMo12203Q = ((i15 & 112) == 32) | interfaceC3048aMo12172C.mo12203Q(uiLinkAction);
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            if (zMo12203Q || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new Function0() { // from class: com.eg.shareduicomponents.common.composable.egds.text.egdsSpannableText.j
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return C9098x.m35840Q(function1, uiLinkAction);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            interfaceC3048aMo12172C.mo12262r();
            C62938s.m195919f(egdsInlineLinkM88491b, (Function0) objMo12199O, null, interfaceC3048aMo12172C, 0, 4);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: com.eg.shareduicomponents.common.composable.egds.text.egdsSpannableText.k
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C9098x.m35841R(triple, function1, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: Q */
    public static final Unit m35840Q(Function1 function1, UiLinkAction uiLinkAction) {
        function1.invoke(new AbstractC9070a.a(uiLinkAction));
        return Unit.f159932a;
    }

    /* renamed from: R */
    public static final Unit m35841R(Triple triple, Function1 function1, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m35839P(triple, function1, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: S */
    public static final void m35842S(final Triple<String, ? extends AbstractC9079e0, Pair<Boolean, Boolean>> triple, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(995540716);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12268t(triple) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i15 & 3) == 2 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(995540716, i15, -1, "com.eg.shareduicomponents.common.composable.egds.text.egdsSpannableText.SpannableParagraph (EGDSSpannableText.kt:518)");
            }
            EGDSTypographyAttributes eGDSTypographyAttributes = new EGDSTypographyAttributes(triple.m122988d(), null, true, null, null, 0, 58, null);
            AbstractC9079e0 abstractC9079e0M122989e = triple.m122989e();
            Intrinsics.m123813h(abstractC9079e0M122989e, "null cannot be cast to non-null type com.eg.shareduicomponents.common.composable.egds.text.egdsSpannableText.SpannableTextContentType.SpannableParagraph");
            C18400a1.m45685a(null, eGDSTypographyAttributes, C68027c.m213496a(((AbstractC9079e0.e) abstractC9079e0M122989e).getData().getStyle()), interfaceC3048aMo12172C, (EGDSTypographyAttributes.f58720g << 3) | (AbstractC52077e.f208154a << 6), 1);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: com.eg.shareduicomponents.common.composable.egds.text.egdsSpannableText.l
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C9098x.m35843T(triple, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: T */
    public static final Unit m35843T(Triple triple, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m35842S(triple, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: U */
    public static final void m35844U(final Triple<String, ? extends AbstractC9079e0, Pair<Boolean, Boolean>> triple, AbstractC52073a abstractC52073a, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        final AbstractC52073a abstractC52073a2;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(267220238);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12268t(triple) ? 4 : 2) | i14;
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
                C3049b.m12472S(267220238, i15, -1, "com.eg.shareduicomponents.common.composable.egds.text.egdsSpannableText.SpannablePlainText (EGDSSpannableText.kt:574)");
            }
            abstractC52073a2 = abstractC52073a;
            C18465v0.m46468a(triple.m122988d(), abstractC52073a2, null, 0, 0, null, interfaceC3048aMo12172C, (AbstractC52073a.f208120e << 3) | (i15 & 112), 60);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: com.eg.shareduicomponents.common.composable.egds.text.egdsSpannableText.w
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C9098x.m35845V(triple, abstractC52073a2, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: V */
    public static final Unit m35845V(Triple triple, AbstractC52073a abstractC52073a, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m35844U(triple, abstractC52073a, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: W */
    public static final void m35846W(final Triple<String, ? extends AbstractC9079e0, Pair<Boolean, Boolean>> triple, final Function1<? super AbstractC9070a, Unit> function1, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-1642626680);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12268t(triple) ? 4 : 2) | i14;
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
                C3049b.m12472S(-1642626680, i15, -1, "com.eg.shareduicomponents.common.composable.egds.text.egdsSpannableText.SpannableStandardLink (EGDSSpannableText.kt:601)");
            }
            AbstractC9079e0 abstractC9079e0M122989e = triple.m122989e();
            Intrinsics.m123813h(abstractC9079e0M122989e, "null cannot be cast to non-null type com.eg.shareduicomponents.common.composable.egds.text.egdsSpannableText.SpannableTextContentType.SpannableStandardLink");
            final EgdsStandardLink egdsStandardLinkM88451b = EgdsStandardLink.m88451b(((AbstractC9079e0.g) abstractC9079e0M122989e).getData(), triple.m122988d(), false, null, null, null, null, 62, null);
            final UiLinkAction uiLinkAction = egdsStandardLinkM88451b.getLinkAction().getUiLinkAction();
            Modifier.Companion companion = Modifier.INSTANCE;
            interfaceC3048aMo12172C.mo12271u(-400665918);
            boolean zMo12203Q = interfaceC3048aMo12172C.mo12203Q(egdsStandardLinkM88451b);
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            if (zMo12203Q || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new Function1() { // from class: com.eg.shareduicomponents.common.composable.egds.text.egdsSpannableText.e
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return C9098x.m35847X(egdsStandardLinkM88451b, (InterfaceC77038w) obj);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            interfaceC3048aMo12172C.mo12262r();
            Modifier modifierM241498f = C77028m.m241498f(companion, false, (Function1) objMo12199O, 1, null);
            InterfaceC3321k0 interfaceC3321k0M7537b = C2032n1.m7537b(C2008g.f10113a.m7426g(), InterfaceC3070c.INSTANCE.m12806i(), interfaceC3048aMo12172C, 48);
            int iM167445a = C53447i.m167445a(interfaceC3048aMo12172C, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048aMo12172C.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048aMo12172C, modifierM241498f);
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
            if (triple.m122990f().m122970e().booleanValue() && egdsStandardLinkM88451b.getIconPosition() == vm0.f204869g) {
                interfaceC3048aMo12172C.mo12271u(1302316830);
                C62915c0.m195847i(egdsStandardLinkM88451b, null, interfaceC3048aMo12172C, 48);
                C2049t1.m7612a(C3519q2.m15206a(C2043r1.m7557A(companion, C18518c.f60317a.m48517z5(interfaceC3048aMo12172C, C18518c.f60318b)), "LeadingIconPosition"), interfaceC3048aMo12172C, 0);
                interfaceC3048aMo12172C.mo12271u(-235073285);
                boolean zMo12203Q2 = interfaceC3048aMo12172C.mo12203Q(uiLinkAction) | ((i15 & 112) == 32);
                Object objMo12199O2 = interfaceC3048aMo12172C.mo12199O();
                if (zMo12203Q2 || objMo12199O2 == InterfaceC3048a.INSTANCE.m12453a()) {
                    objMo12199O2 = new Function0() { // from class: com.eg.shareduicomponents.common.composable.egds.text.egdsSpannableText.f
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return C9098x.m35848Y(function1, uiLinkAction);
                        }
                    };
                    interfaceC3048aMo12172C.mo12187I(objMo12199O2);
                }
                interfaceC3048aMo12172C.mo12262r();
                C62915c0.m195849k(egdsStandardLinkM88451b, (Function0) objMo12199O2, interfaceC3048aMo12172C, 0);
                interfaceC3048aMo12172C.mo12262r();
            } else if (triple.m122990f().m122971f().booleanValue() && egdsStandardLinkM88451b.getIconPosition() == vm0.f204870h) {
                interfaceC3048aMo12172C.mo12271u(1302860477);
                interfaceC3048aMo12172C.mo12271u(-235064005);
                boolean zMo12203Q3 = interfaceC3048aMo12172C.mo12203Q(uiLinkAction) | ((i15 & 112) == 32);
                Object objMo12199O3 = interfaceC3048aMo12172C.mo12199O();
                if (zMo12203Q3 || objMo12199O3 == InterfaceC3048a.INSTANCE.m12453a()) {
                    objMo12199O3 = new Function0() { // from class: com.eg.shareduicomponents.common.composable.egds.text.egdsSpannableText.g
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return C9098x.m35849Z(function1, uiLinkAction);
                        }
                    };
                    interfaceC3048aMo12172C.mo12187I(objMo12199O3);
                }
                interfaceC3048aMo12172C.mo12262r();
                C62915c0.m195849k(egdsStandardLinkM88451b, (Function0) objMo12199O3, interfaceC3048aMo12172C, 0);
                C2049t1.m7612a(C3519q2.m15206a(C2043r1.m7557A(companion, C18518c.f60317a.m48517z5(interfaceC3048aMo12172C, C18518c.f60318b)), "TrailingIconPosition"), interfaceC3048aMo12172C, 0);
                C62915c0.m195847i(egdsStandardLinkM88451b, null, interfaceC3048aMo12172C, 48);
                interfaceC3048aMo12172C.mo12262r();
            } else {
                interfaceC3048aMo12172C.mo12271u(1303324640);
                interfaceC3048aMo12172C.mo12271u(-235048773);
                boolean zMo12203Q4 = interfaceC3048aMo12172C.mo12203Q(uiLinkAction) | ((i15 & 112) == 32);
                Object objMo12199O4 = interfaceC3048aMo12172C.mo12199O();
                if (zMo12203Q4 || objMo12199O4 == InterfaceC3048a.INSTANCE.m12453a()) {
                    objMo12199O4 = new Function0() { // from class: com.eg.shareduicomponents.common.composable.egds.text.egdsSpannableText.h
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return C9098x.m35851a0(function1, uiLinkAction);
                        }
                    };
                    interfaceC3048aMo12172C.mo12187I(objMo12199O4);
                }
                interfaceC3048aMo12172C.mo12262r();
                C62915c0.m195849k(egdsStandardLinkM88451b, (Function0) objMo12199O4, interfaceC3048aMo12172C, 0);
                interfaceC3048aMo12172C.mo12262r();
            }
            interfaceC3048aMo12172C.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: com.eg.shareduicomponents.common.composable.egds.text.egdsSpannableText.i
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C9098x.m35853b0(triple, function1, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: X */
    public static final Unit m35847X(EgdsStandardLink egdsStandardLink, InterfaceC77038w semantics) {
        Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
        String accessibility = egdsStandardLink.getLinkAction().getUiLinkAction().getAccessibility();
        if (accessibility != null) {
            C77035t.m241632d0(semantics, accessibility);
        }
        return Unit.f159932a;
    }

    /* renamed from: Y */
    public static final Unit m35848Y(Function1 function1, UiLinkAction uiLinkAction) {
        function1.invoke(new AbstractC9070a.a(uiLinkAction));
        return Unit.f159932a;
    }

    /* renamed from: Z */
    public static final Unit m35849Z(Function1 function1, UiLinkAction uiLinkAction) {
        function1.invoke(new AbstractC9070a.a(uiLinkAction));
        return Unit.f159932a;
    }

    /* renamed from: a0 */
    public static final Unit m35851a0(Function1 function1, UiLinkAction uiLinkAction) {
        function1.invoke(new AbstractC9070a.a(uiLinkAction));
        return Unit.f159932a;
    }

    /* renamed from: b0 */
    public static final Unit m35853b0(Triple triple, Function1 function1, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m35846W(triple, function1, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: c0 */
    public static final void m35855c0(final Triple<String, ? extends AbstractC9079e0, Pair<Boolean, Boolean>> triple, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(929719983);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12268t(triple) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i15 & 3) == 2 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(929719983, i15, -1, "com.eg.shareduicomponents.common.composable.egds.text.egdsSpannableText.SpannableStylizedText (EGDSSpannableText.kt:562)");
            }
            String strM122988d = triple.m122988d();
            AbstractC9079e0 abstractC9079e0M122989e = triple.m122989e();
            Intrinsics.m123813h(abstractC9079e0M122989e, "null cannot be cast to non-null type com.eg.shareduicomponents.common.composable.egds.text.egdsSpannableText.SpannableTextContentType.SpannableStylizedText");
            C18465v0.m46468a(strM122988d, C62919e0.m195863j(((AbstractC9079e0.h) abstractC9079e0M122989e).getData(), null, 0, 3, null), null, 0, 0, null, interfaceC3048aMo12172C, AbstractC52073a.f208120e << 3, 60);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: com.eg.shareduicomponents.common.composable.egds.text.egdsSpannableText.n
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C9098x.m35857d0(triple, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: d0 */
    public static final Unit m35857d0(Triple triple, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m35855c0(triple, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: e0 */
    public static final void m35859e0(final UIGraphicFragment uIGraphicFragment, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-597623598);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(uIGraphicFragment) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i15 & 3) == 2 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-597623598, i15, -1, "com.eg.shareduicomponents.common.composable.egds.text.egdsSpannableText.UiGraphic (EGDSSpannableText.kt:653)");
            }
            if (uIGraphicFragment.getOnIcon() != null) {
                interfaceC3048aMo12172C.mo12271u(324989646);
                C62928j.m195887n(uIGraphicFragment, interfaceC3048aMo12172C, i15 & 14);
                interfaceC3048aMo12172C.mo12262r();
            } else if (uIGraphicFragment.getOnIllustration() != null) {
                interfaceC3048aMo12172C.mo12271u(325096038);
                C62928j.m195890q(uIGraphicFragment, interfaceC3048aMo12172C, i15 & 14);
                interfaceC3048aMo12172C.mo12262r();
            } else if (uIGraphicFragment.getOnMark() != null) {
                interfaceC3048aMo12172C.mo12271u(325201934);
                C62928j.m195893t(uIGraphicFragment, interfaceC3048aMo12172C, i15 & 14);
                interfaceC3048aMo12172C.mo12262r();
            } else {
                interfaceC3048aMo12172C.mo12271u(325259780);
                interfaceC3048aMo12172C.mo12262r();
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: com.eg.shareduicomponents.common.composable.egds.text.egdsSpannableText.o
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C9098x.m35861f0(uIGraphicFragment, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: f0 */
    public static final Unit m35861f0(UIGraphicFragment uIGraphicFragment, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m35859e0(uIGraphicFragment, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: j0 */
    public static final List<AbstractC9079e0> m35869j0(List<EgdsSpannableText.Content> list) {
        ArrayList arrayList = new ArrayList();
        for (EgdsSpannableText.Content content : list) {
            EgdsHeading egdsHeading = content.getEgdsHeading();
            if (egdsHeading != null) {
                arrayList.add(new AbstractC9079e0.b(egdsHeading));
            }
            EgdsIconText egdsIconText = content.getEgdsIconText();
            if (egdsIconText != null) {
                arrayList.add(new AbstractC9079e0.c(egdsIconText));
            }
            EgdsPlainText egdsPlainText = content.getEgdsPlainText();
            if (egdsPlainText != null) {
                arrayList.add(new AbstractC9079e0.f(egdsPlainText));
            }
            EgdsStylizedText egdsStylizedText = content.getEgdsStylizedText();
            if (egdsStylizedText != null) {
                arrayList.add(new AbstractC9079e0.h(egdsStylizedText));
            }
            EgdsParagraph egdsParagraph = content.getEgdsParagraph();
            if (egdsParagraph != null) {
                arrayList.add(new AbstractC9079e0.e(egdsParagraph));
            }
            EgdsGraphicText egdsGraphicText = content.getEgdsGraphicText();
            if (egdsGraphicText != null) {
                arrayList.add(new AbstractC9079e0.a(egdsGraphicText));
            }
            EgdsStandardLink egdsStandardLink = content.getEgdsStandardLink();
            if (egdsStandardLink != null) {
                arrayList.add(new AbstractC9079e0.g(egdsStandardLink));
            }
            EgdsInlineLink egdsInlineLink = content.getEgdsInlineLink();
            if (egdsInlineLink != null) {
                arrayList.add(new AbstractC9079e0.d(egdsInlineLink));
            }
        }
        return arrayList;
    }

    /* renamed from: k0 */
    public static final List<AbstractC9079e0> m35871k0(List<EgdsSpannableText.InlineContent> list, InterfaceC3048a interfaceC3048a, int i14) {
        interfaceC3048a.mo12271u(960511003);
        if (C3049b.m12463J()) {
            C3049b.m12472S(960511003, i14, -1, "com.eg.shareduicomponents.common.composable.egds.text.egdsSpannableText.egdsTextTypesInlineContent (EGDSSpannableText.kt:279)");
        }
        ArrayList arrayList = new ArrayList();
        for (EgdsSpannableText.InlineContent inlineContent : list) {
            EgdsHeading egdsHeading = inlineContent.getEgdsHeading();
            if (egdsHeading != null) {
                arrayList.add(new AbstractC9079e0.b(egdsHeading));
            }
            EgdsPlainText egdsPlainText = inlineContent.getEgdsPlainText();
            if (egdsPlainText != null) {
                arrayList.add(new AbstractC9079e0.f(egdsPlainText));
            }
            EgdsStylizedText egdsStylizedText = inlineContent.getEgdsStylizedText();
            if (egdsStylizedText != null) {
                arrayList.add(new AbstractC9079e0.h(egdsStylizedText));
            }
            EgdsGraphicText egdsGraphicText = inlineContent.getEgdsGraphicText();
            if (egdsGraphicText != null) {
                arrayList.add(new AbstractC9079e0.a(egdsGraphicText));
            }
            EgdsStandardLink egdsStandardLink = inlineContent.getEgdsStandardLink();
            if (egdsStandardLink != null) {
                arrayList.add(new AbstractC9079e0.g(egdsStandardLink));
            }
            EgdsInlineLink egdsInlineLink = inlineContent.getEgdsInlineLink();
            if (egdsInlineLink != null) {
                arrayList.add(new AbstractC9079e0.d(egdsInlineLink));
            }
        }
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12262r();
        return arrayList;
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x008a A[PHI: r2
  0x008a: PHI (r2v7 java.util.ArrayList) = (r2v3 java.util.ArrayList), (r2v9 java.util.ArrayList) binds: [B:29:0x00de, B:21:0x0088] A[DONT_GENERATE, DONT_INLINE]] */
    /* renamed from: l0 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.util.List<kotlin.Triple<java.lang.String, com.p063eg.shareduicomponents.common.composable.egds.text.egdsSpannableText.AbstractC9079e0, kotlin.Pair<java.lang.Boolean, java.lang.Boolean>>> m35873l0(java.util.List<kotlin.Triple<java.lang.String, com.p063eg.shareduicomponents.common.composable.egds.text.egdsSpannableText.AbstractC9079e0, kotlin.Pair<java.lang.Boolean, java.lang.Boolean>>> r21, java.lang.String r22, com.p063eg.shareduicomponents.common.composable.egds.text.egdsSpannableText.AbstractC9079e0 r23) {
        /*
            Method dump skipped, instructions count: 231
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.p063eg.shareduicomponents.common.composable.egds.text.egdsSpannableText.C9098x.m35873l0(java.util.List, java.lang.String, com.eg.shareduicomponents.common.composable.egds.text.egdsSpannableText.e0):java.util.List");
    }

    /* renamed from: m0 */
    public static final UiLinkAction m35875m0(EgdsSpannableText egdsSpannableText) {
        UiLinkAction uiLinkAction;
        EgdsStandardLink.LinkAction linkAction;
        EgdsInlineLink.LinkAction linkAction2;
        UiLinkAction uiLinkAction2;
        Iterator<T> it = egdsSpannableText.m87961d().iterator();
        do {
            uiLinkAction = null;
            if (!it.hasNext()) {
                break;
            }
            EgdsSpannableText.InlineContent inlineContent = (EgdsSpannableText.InlineContent) it.next();
            EgdsInlineLink egdsInlineLink = inlineContent.getEgdsInlineLink();
            if (egdsInlineLink == null || (linkAction2 = egdsInlineLink.getLinkAction()) == null || (uiLinkAction2 = linkAction2.getUiLinkAction()) == null) {
                EgdsStandardLink egdsStandardLink = inlineContent.getEgdsStandardLink();
                if (egdsStandardLink != null && (linkAction = egdsStandardLink.getLinkAction()) != null) {
                    uiLinkAction = linkAction.getUiLinkAction();
                }
            } else {
                uiLinkAction = uiLinkAction2;
            }
        } while (uiLinkAction == null);
        return uiLinkAction;
    }

    /* renamed from: n0 */
    public static final List<Triple<String, AbstractC9079e0, Pair<Boolean, Boolean>>> m35877n0(List<? extends AbstractC9079e0> list) {
        List<Triple<String, AbstractC9079e0, Pair<Boolean, Boolean>>> arrayList = new ArrayList<>();
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            arrayList = m35879o0((AbstractC9079e0) it.next(), arrayList);
        }
        return arrayList;
    }

    /* renamed from: o0 */
    public static final List<Triple<String, AbstractC9079e0, Pair<Boolean, Boolean>>> m35879o0(AbstractC9079e0 abstractC9079e0, List<Triple<String, AbstractC9079e0, Pair<Boolean, Boolean>>> list) {
        if (abstractC9079e0 instanceof AbstractC9079e0.b) {
            return m35873l0(list, ((AbstractC9079e0.b) abstractC9079e0).getData().getText(), abstractC9079e0);
        }
        if (abstractC9079e0 instanceof AbstractC9079e0.c) {
            return m35873l0(list, ((AbstractC9079e0.c) abstractC9079e0).getData().getText(), abstractC9079e0);
        }
        if (abstractC9079e0 instanceof AbstractC9079e0.e) {
            return m35873l0(list, ((AbstractC9079e0.e) abstractC9079e0).getData().getText(), abstractC9079e0);
        }
        if (abstractC9079e0 instanceof AbstractC9079e0.f) {
            return m35873l0(list, ((AbstractC9079e0.f) abstractC9079e0).getData().getText(), abstractC9079e0);
        }
        if (abstractC9079e0 instanceof AbstractC9079e0.h) {
            return m35873l0(list, ((AbstractC9079e0.h) abstractC9079e0).getData().getText(), abstractC9079e0);
        }
        if (abstractC9079e0 instanceof AbstractC9079e0.a) {
            return m35873l0(list, ((AbstractC9079e0.a) abstractC9079e0).getData().getText(), abstractC9079e0);
        }
        if (abstractC9079e0 instanceof AbstractC9079e0.g) {
            return m35873l0(list, ((AbstractC9079e0.g) abstractC9079e0).getData().getText(), abstractC9079e0);
        }
        if (abstractC9079e0 instanceof AbstractC9079e0.d) {
            return m35873l0(list, ((AbstractC9079e0.d) abstractC9079e0).getData().getText(), abstractC9079e0);
        }
        throw new NoWhenBranchMatchedException();
    }

    /* JADX WARN: Removed duplicated region for block: B:102:0x0123  */
    /* JADX WARN: Removed duplicated region for block: B:103:0x0137  */
    /* JADX WARN: Removed duplicated region for block: B:106:0x013c  */
    /* JADX WARN: Removed duplicated region for block: B:108:0x013f  */
    /* JADX WARN: Removed duplicated region for block: B:110:0x0142  */
    /* JADX WARN: Removed duplicated region for block: B:115:0x0168  */
    /* JADX WARN: Removed duplicated region for block: B:118:0x0176  */
    /* JADX WARN: Removed duplicated region for block: B:121:0x0191  */
    /* JADX WARN: Removed duplicated region for block: B:122:0x0193  */
    /* JADX WARN: Removed duplicated region for block: B:127:0x01a3  */
    /* JADX WARN: Removed duplicated region for block: B:130:0x01d6  */
    /* JADX WARN: Removed duplicated region for block: B:133:0x01e2  */
    /* JADX WARN: Removed duplicated region for block: B:134:0x01e6  */
    /* JADX WARN: Removed duplicated region for block: B:139:0x0215  */
    /* JADX WARN: Removed duplicated region for block: B:142:0x023d  */
    /* JADX WARN: Removed duplicated region for block: B:143:0x0271  */
    /* JADX WARN: Removed duplicated region for block: B:158:0x032f  */
    /* JADX WARN: Removed duplicated region for block: B:162:0x033f  */
    /* JADX WARN: Removed duplicated region for block: B:164:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:26:0x004a  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x004f  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0065  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x007b  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x0082  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x0087  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x009f  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x00a3  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x00ba  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x00bf  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x00dc  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x00ef  */
    /* JADX WARN: Removed duplicated region for block: B:95:0x0110  */
    /* JADX WARN: Removed duplicated region for block: B:96:0x0112  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x0115  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x0118  */
    /* renamed from: w */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m35887w(@org.jetbrains.annotations.NotNull final ge.EgdsSpannableText r25, androidx.compose.p019ui.Modifier r26, androidx.compose.foundation.layout.C2008g.e r27, md3.AbstractC52073a r28, md0.um0 r29, com.p063eg.shareduicomponents.common.composable.egds.text.egdsSpannableText.C9099y r30, kotlin.jvm.functions.Function1<? super com.p063eg.shareduicomponents.common.composable.egds.text.egdsSpannableText.AbstractC9070a, kotlin.Unit> r31, androidx.compose.runtime.InterfaceC3048a r32, final int r33, final int r34) {
        /*
            Method dump skipped, instructions count: 842
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.p063eg.shareduicomponents.common.composable.egds.text.egdsSpannableText.C9098x.m35887w(ge.n7, androidx.compose.ui.Modifier, androidx.compose.foundation.layout.g$e, md3.a, md0.um0, com.eg.shareduicomponents.common.composable.egds.text.egdsSpannableText.y, kotlin.jvm.functions.Function1, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: x */
    public static final Unit m35888x(AbstractC9070a it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.f159932a;
    }

    /* renamed from: y */
    public static final Unit m35889y(EgdsSpannableText egdsSpannableText, final Function1 function1, InterfaceC77038w clearAndSetSemantics) {
        Intrinsics.checkNotNullParameter(clearAndSetSemantics, "$this$clearAndSetSemantics");
        C77035t.m241670w0(clearAndSetSemantics, new C81400d(egdsSpannableText.getText(), null, null, 6, null));
        C77035t.m241632d0(clearAndSetSemantics, egdsSpannableText.getText());
        final UiLinkAction uiLinkActionM35875m0 = m35875m0(egdsSpannableText);
        if (uiLinkActionM35875m0 != null) {
            C77035t.m241593B(clearAndSetSemantics, null, new Function0() { // from class: com.eg.shareduicomponents.common.composable.egds.text.egdsSpannableText.r
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return Boolean.valueOf(C9098x.m35890z(function1, uiLinkActionM35875m0));
                }
            }, 1, null);
        }
        return Unit.f159932a;
    }

    /* renamed from: z */
    public static final boolean m35890z(Function1 function1, UiLinkAction uiLinkAction) {
        function1.invoke(new AbstractC9070a.a(uiLinkAction));
        return true;
    }
}
