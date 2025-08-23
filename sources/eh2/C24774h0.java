package eh2;

import a03.InterfaceC0087n;
import ah1.ChoreographyConfig;
import android.content.res.Configuration;
import android.content.res.Resources;
import androidx.compose.animation.InterfaceC1813g;
import androidx.compose.foundation.C1882e;
import androidx.compose.foundation.C2654u;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.C1998d1;
import androidx.compose.foundation.layout.C2008g;
import androidx.compose.foundation.layout.C2024l;
import androidx.compose.foundation.layout.C2032n1;
import androidx.compose.foundation.layout.C2036p;
import androidx.compose.foundation.layout.C2038p1;
import androidx.compose.foundation.layout.C2043r1;
import androidx.compose.foundation.layout.C2044s;
import androidx.compose.foundation.layout.InterfaceC2006f1;
import androidx.compose.foundation.layout.InterfaceC2035o1;
import androidx.compose.p019ui.C3093f;
import androidx.compose.p019ui.InterfaceC3070c;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.draw.C3080h;
import androidx.compose.p019ui.layout.InterfaceC3321k0;
import androidx.compose.p019ui.node.InterfaceC3377c;
import androidx.compose.p019ui.platform.AndroidCompositionLocals_androidKt;
import androidx.compose.p019ui.platform.C3519q2;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import aw3.InterfaceC5625s0;
import com.expediagroup.egds.components.core.composables.C18409b0;
import com.expediagroup.egds.components.core.composables.C18436j;
import com.expediagroup.egds.components.core.composables.C18452r;
import com.expediagroup.egds.components.core.composables.C18465v0;
import com.expediagroup.egds.tokens.C18516a;
import com.expediagroup.egds.tokens.C18518c;
import db3.C21575f;
import db3.C21585p;
import db3.EGDSColorTheme;
import du3.C23268a;
import eh2.C24774h0;
import fh2.C27292a;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.C53447i;
import kotlin.C53451i3;
import kotlin.C53498u;
import kotlin.C53512x1;
import kotlin.C90423g0;
import kotlin.InterfaceC53426d3;
import kotlin.InterfaceC53449i1;
import kotlin.InterfaceC53450i2;
import kotlin.InterfaceC53486r;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.C41062e;
import kotlin.collections.C41064g;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import ly.LodgingPriceInsightTrackingView;
import md0.ContextInput;
import md0.PropertySearchCriteriaInput;
import md0.f43;
import md0.vh1;
import md3.AbstractC52073a;
import md3.EnumC52075c;
import md3.EnumC52076d;
import org.jetbrains.annotations.NotNull;
import p556qy.PriceInsightQuery;
import p658v0.C76975c;
import p659v1.C77028m;
import p659v1.C77035t;
import p659v1.InterfaceC77038w;
import pc3.EnumC59868b;
import pf2.LodgingCheaperDatesAvailableSignal;
import pz2.C61719f;
import ql2.C62638s;
import rb2.C64031b;
import rf3.EnumC65393l;
import rf3.Milestone;
import rf3.Pin;
import rf3.Segment;
import rz2.C66903q;
import sb3.EGDSCardContent;
import sy.LodgingPriceInsight;
import sy.PriceInsightCard;
import sy.PriceInsightDisclaimer;
import sy.PriceInsightExpandoCard;
import sy.PriceInsightFooter;
import tc3.AbstractC72106j;
import tc3.EGDSInlineLinkModel;
import tc3.EGDSInlineLinks;
import tc3.EnumC72105i;
import tz2.AbstractC74583o;
import tz2.InterfaceC74589u;
import tz2.InterfaceC74590v;
import uz2.AbstractC76863d;
import uz2.EnumC76865f;
import vb2.C77551e0;
import vb2.InterfaceC77553f;
import vb2.LodgingPriceAlertsState;
import vj0.InterfaceC77835d;
import vq1.C78233p;
import vz2.AbstractC78634e;
import w12.EnumC78671a;
import wb2.C79131k;
import wb2.InterfaceC79132l;
import wz2.EnumC81214a;
import xb2.AbstractC82429a;
import xv3.C84060e1;
import xv3.InterfaceC84103o0;
import yb2.LodgingPriceAlertInfoSignal;
import yb2.LodgingPriceAlertsNonBoundQueryReadySignal;
import yb2.LodgingPriceAlertsUpdateBellSignal;
import zk2.InterfaceC87968d;
import zz2.C89027h;

/* compiled from: RangeIndicator.kt */
@Metadata(m122959d1 = {"\u0000ä\u0001\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\u001a\u009f\u0001\u0010\u001c\u001a\u00020\u00132\b\b\u0002\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b2\b\b\u0002\u0010\u000b\u001a\u00020\n2\b\b\u0002\u0010\r\u001a\u00020\f2\b\b\u0002\u0010\u000f\u001a\u00020\u000e2\b\b\u0002\u0010\u0011\u001a\u00020\u00102\u000e\b\u0002\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00130\u00122\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\u00152\n\b\u0002\u0010\u0018\u001a\u0004\u0018\u00010\u00172\u0014\b\u0002\u0010\u001b\u001a\u000e\u0012\u0004\u0012\u00020\u001a\u0012\u0004\u0012\u00020\u00130\u0019H\u0007¢\u0006\u0004\b\u001c\u0010\u001d\u001a\u0017\u0010 \u001a\u00020\u00132\u0006\u0010\u001f\u001a\u00020\u001eH\u0007¢\u0006\u0004\b \u0010!\u001aa\u0010$\u001a\u00020\u00132\u0006\u0010#\u001a\u00020\"2\b\b\u0002\u0010\u0001\u001a\u00020\u00002\u000e\b\u0002\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00130\u00122\b\u0010\u0016\u001a\u0004\u0018\u00010\u00152\b\u0010\u0018\u001a\u0004\u0018\u00010\u00172\u0006\u0010\t\u001a\u00020\b2\u0012\u0010\u001b\u001a\u000e\u0012\u0004\u0012\u00020\u001a\u0012\u0004\u0012\u00020\u00130\u0019H\u0001¢\u0006\u0004\b$\u0010%\u001a9\u0010-\u001a\u00020\u00132\u0006\u0010'\u001a\u00020&2\u000e\u0010*\u001a\n\u0012\u0004\u0012\u00020)\u0018\u00010(2\u0010\b\u0002\u0010,\u001a\n\u0012\u0004\u0012\u00020+\u0018\u00010(H\u0001¢\u0006\u0004\b-\u0010.\u001a\u0015\u0010/\u001a\u0004\u0018\u00010\u0004*\u00020\"H\u0000¢\u0006\u0004\b/\u00100\u001a\u0093\u0001\u00105\u001a\u00020\u00132\b\b\u0002\u0010\u0001\u001a\u00020\u00002\u0006\u0010'\u001a\u00020&2\u0006\u00102\u001a\u0002012\u0006\u0010\t\u001a\u00020\b2\n\b\u0002\u00103\u001a\u0004\u0018\u00010\u00042\u000e\b\u0002\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00130\u00122\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\u00152\b\u00104\u001a\u0004\u0018\u00010\u00042\b\u0010\u0018\u001a\u0004\u0018\u00010\u00172\u0010\b\u0002\u0010,\u001a\n\u0012\u0004\u0012\u00020+\u0018\u00010(2\u0012\u0010\u001b\u001a\u000e\u0012\u0004\u0012\u00020\u001a\u0012\u0004\u0012\u00020\u00130\u0019H\u0001¢\u0006\u0004\b5\u00106\u001a)\u00107\u001a\u00020\u00132\u0006\u0010'\u001a\u00020&2\u0010\b\u0002\u0010,\u001a\n\u0012\u0004\u0012\u00020+\u0018\u00010(H\u0001¢\u0006\u0004\b7\u00108\u001a\u000f\u0010:\u001a\u000209H\u0003¢\u0006\u0004\b:\u0010;\u001a\u000f\u0010<\u001a\u000209H\u0003¢\u0006\u0004\b<\u0010;\u001a5\u0010D\u001a\u00020\u00132\u0006\u0010>\u001a\u00020=2\f\u0010@\u001a\b\u0012\u0004\u0012\u00020\u00040?2\u000e\u0010C\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010B0AH\u0003¢\u0006\u0004\bD\u0010E\u001a\u001d\u0010G\u001a\b\u0012\u0004\u0012\u00020F0(2\u0006\u0010'\u001a\u00020&H\u0002¢\u0006\u0004\bG\u0010H\u001a\u001d\u0010J\u001a\b\u0012\u0004\u0012\u00020I0(2\u0006\u0010'\u001a\u00020&H\u0002¢\u0006\u0004\bJ\u0010H\u001ai\u0010L\u001a\b\u0012\u0004\u0012\u00020K0(2\n\b\u0002\u00103\u001a\u0004\u0018\u00010\u00042\u0006\u0010'\u001a\u00020&2\u0006\u00102\u001a\u0002012\u0010\b\u0002\u0010,\u001a\n\u0012\u0004\u0012\u00020+\u0018\u00010(2\u0006\u0010>\u001a\u00020=2\f\u0010@\u001a\b\u0012\u0004\u0012\u00020\u00040?2\u000e\u0010C\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010B0AH\u0001¢\u0006\u0004\bL\u0010M\u001a-\u0010N\u001a\u00020\u00132\f\u0010@\u001a\b\u0012\u0004\u0012\u00020\u00040?2\u000e\u0010C\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010B0?H\u0003¢\u0006\u0004\bN\u0010O\u001a\u001f\u0010P\u001a\u00020\u00132\u0006\u0010'\u001a\u00020&2\u0006\u00102\u001a\u000201H\u0003¢\u0006\u0004\bP\u0010Q\u001a/\u0010W\u001a\u00020\u00132\u0006\u0010R\u001a\u00020\u00042\n\b\u0002\u0010T\u001a\u0004\u0018\u00010S2\n\b\u0002\u0010V\u001a\u0004\u0018\u00010UH\u0003¢\u0006\u0004\bW\u0010X\u001a?\u0010^\u001a\u00020\u00132\u0006\u0010Z\u001a\u00020Y2\f\u0010[\u001a\b\u0012\u0004\u0012\u00020F0(2\f\u0010\\\u001a\b\u0012\u0004\u0012\u00020I0(2\n\b\u0002\u0010]\u001a\u0004\u0018\u00010\u0004H\u0007¢\u0006\u0004\b^\u0010_\u001a?\u0010`\u001a\u00020\u00132\u0006\u0010Z\u001a\u00020Y2\f\u0010[\u001a\b\u0012\u0004\u0012\u00020F0(2\f\u0010\\\u001a\b\u0012\u0004\u0012\u00020I0(2\n\b\u0002\u0010]\u001a\u0004\u0018\u00010\u0004H\u0007¢\u0006\u0004\b`\u0010_\u001a\u0017\u0010a\u001a\u00020\u00132\u0006\u0010Z\u001a\u00020YH\u0007¢\u0006\u0004\ba\u0010b\u001a7\u0010c\u001a\u00020\u00132\f\u0010[\u001a\b\u0012\u0004\u0012\u00020F0(2\f\u0010\\\u001a\b\u0012\u0004\u0012\u00020I0(2\n\b\u0002\u0010]\u001a\u0004\u0018\u00010\u0004H\u0007¢\u0006\u0004\bc\u0010d\u001a\u000f\u0010e\u001a\u000209H\u0007¢\u0006\u0004\be\u0010;\u001a\u000f\u0010f\u001a\u000209H\u0007¢\u0006\u0004\bf\u0010;\u001a\u000f\u0010h\u001a\u00020gH\u0003¢\u0006\u0004\bh\u0010i\u001a\u0019\u0010l\u001a\u00020k2\b\u0010j\u001a\u0004\u0018\u00010UH\u0000¢\u0006\u0004\bl\u0010m\u001a\u000f\u0010n\u001a\u000209H\u0003¢\u0006\u0004\bn\u0010;\u001a\u000f\u0010o\u001a\u000209H\u0003¢\u0006\u0004\bo\u0010;\u001a\u000f\u0010p\u001a\u000209H\u0003¢\u0006\u0004\bp\u0010;¨\u0006r²\u0006\u000e\u0010q\u001a\u0002098\n@\nX\u008a\u008e\u0002"}, m122960d2 = {"Landroidx/compose/ui/Modifier;", "modifier", "Lmd0/u40;", "context", "", "propertyID", "Lmd0/w23;", "searchCriteria", "Lzk2/d;", "permissionHandler", "Lvz2/e;", "batching", "Lwz2/a;", "cacheStrategy", "Luz2/f;", "fetchStrategy", "Lah1/d;", "choreographyConfig", "Lkotlin/Function0;", "", "onPriceAlertsClick", "Lwb2/l;", "lodgingPriceAlertsViewModel", "Lvb2/f;", "lodgingPriceAlertsActionHandler", "Lkotlin/Function1;", "Lxb2/a;", "onAction", "V", "(Landroidx/compose/ui/Modifier;Lmd0/u40;Ljava/lang/String;Lmd0/w23;Lzk2/d;Lvz2/e;Lwz2/a;Luz2/f;Lah1/d;Lkotlin/jvm/functions/Function0;Lwb2/l;Lvb2/f;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;III)V", "Lqy/g;", "query", "N", "(Lqy/g;Landroidx/compose/runtime/a;I)V", "Lsy/k8$e;", "priceInsight", "i0", "(Lsy/k8$e;Landroidx/compose/ui/Modifier;Lkotlin/jvm/functions/Function0;Lwb2/l;Lvb2/f;Lzk2/d;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;II)V", "Lsy/k8$a;", "card", "", "Lsy/k8$c;", "content", "Lsy/k8$g;", "tnlFields", "e0", "(Lsy/k8$a;Ljava/util/List;Ljava/util/List;Landroidx/compose/runtime/a;II)V", "u0", "(Lsy/k8$e;)Ljava/lang/String;", "Lsy/k8$d;", "detailsLink", "analyticsPayload", "currentPrice", "W", "(Landroidx/compose/ui/Modifier;Lsy/k8$a;Lsy/k8$d;Lzk2/d;Ljava/lang/String;Lkotlin/jvm/functions/Function0;Lwb2/l;Ljava/lang/String;Lvb2/f;Ljava/util/List;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;III)V", "c0", "(Lsy/k8$a;Ljava/util/List;Landroidx/compose/runtime/a;II)V", "", "x0", "(Landroidx/compose/runtime/a;I)Z", "y0", "Leh2/c;", "priceAlertParams", "Ln0/i1;", "currentPriceState", "Ln0/d3;", "Lvb2/k1;", "signalState", "T", "(Leh2/c;Ln0/i1;Ln0/d3;Landroidx/compose/runtime/a;I)V", "Lrf3/m;", "J0", "(Lsy/k8$a;)Ljava/util/List;", "Lrf3/i;", "I0", "Lnc3/a;", "E0", "(Ljava/lang/String;Lsy/k8$a;Lsy/k8$d;Ljava/util/List;Leh2/c;Ln0/i1;Ln0/d3;Landroidx/compose/runtime/a;II)Ljava/util/List;", "P", "(Ln0/i1;Ln0/i1;Landroidx/compose/runtime/a;I)V", "A", "(Lsy/k8$a;Lsy/k8$d;Landroidx/compose/runtime/a;I)V", "title", "", "iconToken", "Lmd0/vh1;", "iconSpotlight", "L", "(Ljava/lang/String;Ljava/lang/Integer;Lmd0/vh1;Landroidx/compose/runtime/a;II)V", "Ltc3/b;", "inlineLinks", "segments", "milestones", "rangeIndicatorAccessibility", "F", "(Ltc3/b;Ljava/util/List;Ljava/util/List;Ljava/lang/String;Landroidx/compose/runtime/a;II)V", "D", "J", "(Ltc3/b;Landroidx/compose/runtime/a;I)V", "H", "(Ljava/util/List;Ljava/util/List;Ljava/lang/String;Landroidx/compose/runtime/a;II)V", "z0", "w0", "Ldb3/c;", "D0", "(Landroidx/compose/runtime/a;I)Ldb3/c;", "theme", "Lpc3/b;", "v0", "(Lmd0/vh1;)Lpc3/b;", "A0", "C0", "B0", "isExpanded", "lodging_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: eh2.h0 */
/* loaded from: classes19.dex */
public final class C24774h0 {

    /* compiled from: RangeIndicator.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: eh2.h0$a */
    public static final class a implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ EGDSInlineLinks f88758d;

        public a(EGDSInlineLinks eGDSInlineLinks) {
            this.f88758d = eGDSInlineLinks;
        }

        /* renamed from: a */
        public final void m73570a(InterfaceC3048a interfaceC3048a, int i14) {
            if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(250139694, i14, -1, "com.eg.shareduicomponents.lodging.propertydetails.rangeindicator.ExpandoLinks.<anonymous> (RangeIndicator.kt:906)");
            }
            C18409b0.m45711a(new AbstractC72106j.a.C90153a(this.f88758d, EnumC72105i.f289076g).m225015d(true).m225013b(), C3519q2.m15206a(Modifier.INSTANCE, "Range Indicator More Info Trigger"), null, false, interfaceC3048a, AbstractC72106j.a.f289092m | 48, 12);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            m73570a(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* compiled from: RangeIndicator.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.lodging.propertydetails.rangeindicator.RangeIndicatorKt$HandleErrorState$1$1", m123675f = "RangeIndicator.kt", m123676l = {}, m123677m = "invokeSuspend")
    /* renamed from: eh2.h0$b */
    public static final class b extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f88759d;

        /* renamed from: e */
        public final /* synthetic */ InterfaceC74589u f88760e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(InterfaceC74589u interfaceC74589u, Continuation<? super b> continuation) {
            super(2, continuation);
            this.f88760e = interfaceC74589u;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new b(this.f88760e, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            C23268a.m68194g();
            if (this.f88759d != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m122984b(obj);
            C89027h.m279699f(this.f88760e, "RangeIndicator", "No priceInsight found for propertyId and searchCriteria", null, 4, null);
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((b) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: RangeIndicator.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.lodging.propertydetails.rangeindicator.RangeIndicatorKt$InitSignals$3$1", m123675f = "RangeIndicator.kt", m123676l = {}, m123677m = "invokeSuspend")
    /* renamed from: eh2.h0$c */
    public static final class c extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f88761d;

        /* renamed from: e */
        public final /* synthetic */ InterfaceC77835d f88762e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(InterfaceC77835d interfaceC77835d, Continuation<? super c> continuation) {
            super(2, continuation);
            this.f88762e = interfaceC77835d;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new c(this.f88762e, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            C23268a.m68194g();
            if (this.f88761d != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m122984b(obj);
            InterfaceC77835d interfaceC77835d = this.f88762e;
            Unit unit = Unit.f159932a;
            interfaceC77835d.publish(new LodgingPriceAlertsNonBoundQueryReadySignal(null, unit, 1, null));
            return unit;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((c) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: RangeIndicator.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.lodging.propertydetails.rangeindicator.RangeIndicatorKt$RangeIndicator$3$1", m123675f = "RangeIndicator.kt", m123676l = {}, m123677m = "invokeSuspend")
    /* renamed from: eh2.h0$d */
    public static final class d extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f88763d;

        /* renamed from: e */
        public final /* synthetic */ InterfaceC0087n<PriceInsightQuery.Data> f88764e;

        /* renamed from: f */
        public final /* synthetic */ PriceInsightQuery f88765f;

        /* renamed from: g */
        public final /* synthetic */ EnumC81214a f88766g;

        /* renamed from: h */
        public final /* synthetic */ EnumC76865f f88767h;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public d(InterfaceC0087n<PriceInsightQuery.Data> interfaceC0087n, PriceInsightQuery c63387g, EnumC81214a enumC81214a, EnumC76865f enumC76865f, Continuation<? super d> continuation) {
            super(2, continuation);
            this.f88764e = interfaceC0087n;
            this.f88765f = c63387g;
            this.f88766g = enumC81214a;
            this.f88767h = enumC76865f;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new d(this.f88764e, this.f88765f, this.f88766g, this.f88767h, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            C23268a.m68194g();
            if (this.f88763d != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m122984b(obj);
            InterfaceC0087n.a.m243a(this.f88764e, this.f88765f, this.f88766g, this.f88767h, false, 8, null);
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((d) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: RangeIndicator.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: eh2.h0$e */
    public static final class e implements Function2<InterfaceC3048a, Integer, InterfaceC5625s0<? extends AbstractC76863d<? extends PriceInsightQuery.Data>>> {

        /* renamed from: d */
        public final /* synthetic */ InterfaceC0087n<PriceInsightQuery.Data> f88768d;

        public e(InterfaceC0087n<PriceInsightQuery.Data> interfaceC0087n) {
            this.f88768d = interfaceC0087n;
        }

        /* renamed from: a */
        public final InterfaceC5625s0<AbstractC76863d<PriceInsightQuery.Data>> m73571a(InterfaceC3048a interfaceC3048a, int i14) {
            interfaceC3048a.mo12271u(1477270603);
            if (C3049b.m12463J()) {
                C3049b.m12472S(1477270603, i14, -1, "com.eg.shareduicomponents.lodging.propertydetails.rangeindicator.RangeIndicator.<anonymous> (RangeIndicator.kt:164)");
            }
            InterfaceC5625s0 state = this.f88768d.getState();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
            interfaceC3048a.mo12262r();
            return state;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ InterfaceC5625s0<? extends AbstractC76863d<? extends PriceInsightQuery.Data>> invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            return m73571a(interfaceC3048a, num.intValue());
        }
    }

    /* compiled from: RangeIndicator.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: eh2.h0$f */
    public static final class f implements Function3<AbstractC76863d<? extends PriceInsightQuery.Data>, InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ PriceInsightQuery f88769d;

        /* renamed from: e */
        public final /* synthetic */ Modifier f88770e;

        /* renamed from: f */
        public final /* synthetic */ Function0<Unit> f88771f;

        /* renamed from: g */
        public final /* synthetic */ InterfaceC79132l f88772g;

        /* renamed from: h */
        public final /* synthetic */ InterfaceC77553f f88773h;

        /* renamed from: i */
        public final /* synthetic */ InterfaceC87968d f88774i;

        /* renamed from: j */
        public final /* synthetic */ Function1<AbstractC82429a, Unit> f88775j;

        /* JADX WARN: Multi-variable type inference failed */
        public f(PriceInsightQuery c63387g, Modifier modifier, Function0<Unit> function0, InterfaceC79132l interfaceC79132l, InterfaceC77553f interfaceC77553f, InterfaceC87968d interfaceC87968d, Function1<? super AbstractC82429a, Unit> function1) {
            this.f88769d = c63387g;
            this.f88770e = modifier;
            this.f88771f = function0;
            this.f88772g = interfaceC79132l;
            this.f88773h = interfaceC77553f;
            this.f88774i = interfaceC87968d;
            this.f88775j = function1;
        }

        /* renamed from: a */
        public final void m73572a(AbstractC76863d<PriceInsightQuery.Data> result, InterfaceC3048a interfaceC3048a, int i14) {
            PriceInsightQuery.PropertyOffers cVarM197225a;
            LodgingPriceInsight lodgingPriceInsightM197226a;
            Intrinsics.checkNotNullParameter(result, "result");
            if ((i14 & 6) == 0) {
                i14 |= (i14 & 8) == 0 ? interfaceC3048a.mo12268t(result) : interfaceC3048a.mo12203Q(result) ? 4 : 2;
            }
            if ((i14 & 19) == 18 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(859238991, i14, -1, "com.eg.shareduicomponents.lodging.propertydetails.rangeindicator.RangeIndicator.<anonymous> (RangeIndicator.kt:167)");
            }
            PriceInsightQuery.Data bVarMo240752a = result.mo240752a();
            LodgingPriceInsight.PriceInsight priceInsight = (bVarMo240752a == null || (cVarM197225a = bVarMo240752a.getPropertyOffers()) == null || (lodgingPriceInsightM197226a = cVarM197225a.getLodgingPriceInsight()) == null) ? null : lodgingPriceInsightM197226a.getPriceInsight();
            if (priceInsight == null) {
                interfaceC3048a.mo12271u(-111272175);
                C24774h0.m73505N(this.f88769d, interfaceC3048a, 0);
                interfaceC3048a.mo12262r();
            } else {
                interfaceC3048a.mo12271u(-111198302);
                C24774h0.m73535i0(priceInsight, this.f88770e, this.f88771f, this.f88772g, this.f88773h, this.f88774i, this.f88775j, interfaceC3048a, 0, 0);
                interfaceC3048a.mo12262r();
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit invoke(AbstractC76863d<? extends PriceInsightQuery.Data> abstractC76863d, InterfaceC3048a interfaceC3048a, Integer num) {
            m73572a(abstractC76863d, interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* compiled from: RangeIndicator.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: eh2.h0$g */
    public static final class g implements Function3<InterfaceC1813g, InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ List<LodgingPriceInsight.Content> f88776d;

        public g(List<LodgingPriceInsight.Content> list) {
            this.f88776d = list;
        }

        /* renamed from: a */
        public final void m73573a(InterfaceC1813g AnimatedVisibility, InterfaceC3048a interfaceC3048a, int i14) {
            LodgingPriceInsight.Content content;
            LodgingPriceInsight.Content1 content2;
            PriceInsightDisclaimer priceInsightDisclaimer;
            PriceInsightDisclaimer.Description description;
            Intrinsics.checkNotNullParameter(AnimatedVisibility, "$this$AnimatedVisibility");
            if (C3049b.m12463J()) {
                C3049b.m12472S(514590832, i14, -1, "com.eg.shareduicomponents.lodging.propertydetails.rangeindicator.VRPriceInsightsBottomSheetContent.<anonymous>.<anonymous> (RangeIndicator.kt:422)");
            }
            List<LodgingPriceInsight.Content> list = this.f88776d;
            String text = (list == null || (content = (LodgingPriceInsight.Content) CollectionsKt.firstOrNull(list)) == null || (content2 = content.getContent()) == null || (priceInsightDisclaimer = content2.getPriceInsightDisclaimer()) == null || (description = priceInsightDisclaimer.getDescription()) == null) ? null : description.getText();
            if (text == null) {
                text = "";
            }
            String string = C64031b.m199163a(text, interfaceC3048a, 0).toString();
            Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
            C18465v0.m46468a(string, new AbstractC52073a.c(EnumC52076d.f208148e, EnumC52075c.f208134e, 0, null, 12, null), null, 0, 0, null, interfaceC3048a, AbstractC52073a.c.f208127f << 3, 60);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC1813g interfaceC1813g, InterfaceC3048a interfaceC3048a, Integer num) {
            m73573a(interfaceC1813g, interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* compiled from: ShoppingActionHandler.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: eh2.h0$h */
    public static final class h implements Function1<C24765d, Unit> {

        /* renamed from: d */
        public final /* synthetic */ C62638s f88777d;

        public h(C62638s c62638s) {
            this.f88777d = c62638s;
        }

        /* renamed from: a */
        public final void m73574a(C24765d signal) {
            Intrinsics.checkNotNullParameter(signal, "signal");
            this.f88777d.m194942a(signal.getActionId());
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(C24765d c24765d) {
            m73574a(c24765d);
            return Unit.f159932a;
        }
    }

    /* compiled from: SignalExtensions.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.android.core.signals.SignalExtensionsKt$subscribeComposable$1$1", m123675f = "SignalExtensions.kt", m123676l = {}, m123677m = "invokeSuspend")
    @SourceDebugExtension
    /* renamed from: eh2.h0$i */
    public static final class i extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f88778d;

        /* renamed from: e */
        public /* synthetic */ Object f88779e;

        /* renamed from: f */
        public final /* synthetic */ InterfaceC77835d f88780f;

        /* renamed from: g */
        public final /* synthetic */ CoroutineContext f88781g;

        /* renamed from: h */
        public final /* synthetic */ Function1 f88782h;

        /* renamed from: i */
        public final /* synthetic */ Function1 f88783i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public i(InterfaceC77835d interfaceC77835d, CoroutineContext coroutineContext, Function1 function1, Function1 function12, Continuation continuation) {
            super(2, continuation);
            this.f88780f = interfaceC77835d;
            this.f88781g = coroutineContext;
            this.f88782h = function1;
            this.f88783i = function12;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            i iVar = new i(this.f88780f, this.f88781g, this.f88782h, this.f88783i, continuation);
            iVar.f88779e = obj;
            return iVar;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            C23268a.m68194g();
            if (this.f88778d != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m122984b(obj);
            InterfaceC84103o0 interfaceC84103o0 = (InterfaceC84103o0) this.f88779e;
            this.f88780f.subscribe(Reflection.m123839c(C24765d.class), interfaceC84103o0, this.f88781g, this.f88782h, this.f88783i);
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((i) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: RangeIndicator.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.lodging.propertydetails.rangeindicator.RangeIndicatorKt$ValidRangeIndicator$2$1", m123675f = "RangeIndicator.kt", m123676l = {}, m123677m = "invokeSuspend")
    /* renamed from: eh2.h0$j */
    public static final class j extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f88784d;

        /* renamed from: e */
        public final /* synthetic */ String f88785e;

        /* renamed from: f */
        public final /* synthetic */ LodgingPriceInsight.PriceInsight f88786f;

        /* renamed from: g */
        public final /* synthetic */ InterfaceC77835d f88787g;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public j(String str, LodgingPriceInsight.PriceInsight priceInsight, InterfaceC77835d interfaceC77835d, Continuation<? super j> continuation) {
            super(2, continuation);
            this.f88785e = str;
            this.f88786f = priceInsight;
            this.f88787g = interfaceC77835d;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new j(this.f88785e, this.f88786f, this.f88787g, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            CheaperDatesInput cheaperDatesInputM73465a;
            C23268a.m68194g();
            if (this.f88784d != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m122984b(obj);
            if (Intrinsics.m123810e(this.f88785e, "high") && (cheaperDatesInputM73465a = CheaperDatesInput.INSTANCE.m73465a(this.f88786f.m220636f())) != null) {
                this.f88787g.publish(new LodgingCheaperDatesAvailableSignal(null, cheaperDatesInputM73465a, 1, null));
            }
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((j) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: RangeIndicator.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.lodging.propertydetails.rangeindicator.RangeIndicatorKt$ValidRangeIndicator$3$1", m123675f = "RangeIndicator.kt", m123676l = {}, m123677m = "invokeSuspend")
    /* renamed from: eh2.h0$k */
    public static final class k extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f88788d;

        /* renamed from: e */
        public final /* synthetic */ String f88789e;

        /* renamed from: f */
        public final /* synthetic */ InterfaceC77835d f88790f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public k(String str, InterfaceC77835d interfaceC77835d, Continuation<? super k> continuation) {
            super(2, continuation);
            this.f88789e = str;
            this.f88790f = interfaceC77835d;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new k(this.f88789e, this.f88790f, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            C23268a.m68194g();
            if (this.f88788d != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m122984b(obj);
            if (this.f88789e != null && (!StringsKt.m130339n0(r4))) {
                this.f88790f.publish(new LodgingPriceAlertInfoSignal(null, this.f88789e, 1, null));
            }
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((k) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: RangeIndicator.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.lodging.propertydetails.rangeindicator.RangeIndicatorKt$ValidRangeIndicator$4$1", m123675f = "RangeIndicator.kt", m123676l = {}, m123677m = "invokeSuspend")
    /* renamed from: eh2.h0$l */
    public static final class l extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f88791d;

        /* renamed from: e */
        public final /* synthetic */ InterfaceC74590v f88792e;

        /* renamed from: f */
        public final /* synthetic */ LodgingPriceInsight.PriceInsight f88793f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public l(InterfaceC74590v interfaceC74590v, LodgingPriceInsight.PriceInsight priceInsight, Continuation<? super l> continuation) {
            super(2, continuation);
            this.f88792e = interfaceC74590v;
            this.f88793f = priceInsight;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new l(this.f88792e, this.f88793f, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            C23268a.m68194g();
            if (this.f88791d != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m122984b(obj);
            C27292a.m81147b(this.f88792e, this.f88793f.getAnalyticsPayload());
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((l) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: RangeIndicator.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: eh2.h0$m */
    public static final class m implements Function3<InterfaceC2006f1, InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ LodgingPriceInsight.PriceInsight f88794d;

        /* compiled from: RangeIndicator.kt */
        @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
        /* renamed from: eh2.h0$m$a */
        public static final class a implements Function2<InterfaceC3048a, Integer, Unit> {

            /* renamed from: d */
            public final /* synthetic */ LodgingPriceInsight.PriceInsight f88795d;

            public a(LodgingPriceInsight.PriceInsight priceInsight) {
                this.f88795d = priceInsight;
            }

            /* renamed from: a */
            public final void m73576a(InterfaceC3048a interfaceC3048a, int i14) throws Resources.NotFoundException {
                if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                    interfaceC3048a.mo12256p();
                    return;
                }
                if (C3049b.m12463J()) {
                    C3049b.m12472S(-547574339, i14, -1, "com.eg.shareduicomponents.lodging.propertydetails.rangeindicator.ValidRangeIndicator.<anonymous>.<anonymous> (RangeIndicator.kt:263)");
                }
                C24774h0.m73523c0(this.f88795d.getCard(), this.f88795d.m220636f(), interfaceC3048a, 0, 0);
                if (C3049b.m12463J()) {
                    C3049b.m12471R();
                }
            }

            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) throws Resources.NotFoundException {
                m73576a(interfaceC3048a, num.intValue());
                return Unit.f159932a;
            }
        }

        public m(LodgingPriceInsight.PriceInsight priceInsight) {
            this.f88794d = priceInsight;
        }

        /* renamed from: a */
        public final void m73575a(InterfaceC2006f1 it, InterfaceC3048a interfaceC3048a, int i14) {
            Intrinsics.checkNotNullParameter(it, "it");
            if ((i14 & 17) == 16 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1782566405, i14, -1, "com.eg.shareduicomponents.lodging.propertydetails.rangeindicator.ValidRangeIndicator.<anonymous> (RangeIndicator.kt:261)");
            }
            C18436j.m46011a(new EGDSCardContent(false, null, C76975c.m241308e(-547574339, true, new a(this.f88794d), interfaceC3048a, 54), 2, null), null, interfaceC3048a, EGDSCardContent.f272734d, 2);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC2006f1 interfaceC2006f1, InterfaceC3048a interfaceC3048a, Integer num) {
            m73575a(interfaceC2006f1, interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* compiled from: RangeIndicator.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: eh2.h0$n */
    public static final class n implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ LodgingPriceInsight.PriceInsight f88796d;

        public n(LodgingPriceInsight.PriceInsight priceInsight) {
            this.f88796d = priceInsight;
        }

        /* renamed from: a */
        public final void m73577a(InterfaceC3048a interfaceC3048a, int i14) throws Resources.NotFoundException {
            if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(-493375191, i14, -1, "com.eg.shareduicomponents.lodging.propertydetails.rangeindicator.ValidRangeIndicator.<anonymous> (RangeIndicator.kt:277)");
            }
            C24774h0.m73527e0(this.f88796d.getCard(), this.f88796d.m220633c(), null, interfaceC3048a, 0, 4);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) throws Resources.NotFoundException {
            m73577a(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* compiled from: RangeIndicator.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: eh2.h0$o */
    public static final class o implements Function3<InterfaceC2006f1, InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ LodgingPriceInsight.PriceInsight f88797d;

        /* renamed from: e */
        public final /* synthetic */ LodgingPriceInsight.DetailsLink f88798e;

        /* renamed from: f */
        public final /* synthetic */ InterfaceC87968d f88799f;

        /* renamed from: g */
        public final /* synthetic */ Function0<Unit> f88800g;

        /* renamed from: h */
        public final /* synthetic */ InterfaceC79132l f88801h;

        /* renamed from: i */
        public final /* synthetic */ String f88802i;

        /* renamed from: j */
        public final /* synthetic */ InterfaceC77553f f88803j;

        /* renamed from: k */
        public final /* synthetic */ Function1<AbstractC82429a, Unit> f88804k;

        /* compiled from: RangeIndicator.kt */
        @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
        /* renamed from: eh2.h0$o$a */
        public static final class a implements Function2<InterfaceC3048a, Integer, Unit> {

            /* renamed from: d */
            public final /* synthetic */ LodgingPriceInsight.PriceInsight f88805d;

            /* renamed from: e */
            public final /* synthetic */ LodgingPriceInsight.DetailsLink f88806e;

            /* renamed from: f */
            public final /* synthetic */ InterfaceC87968d f88807f;

            /* renamed from: g */
            public final /* synthetic */ Function0<Unit> f88808g;

            /* renamed from: h */
            public final /* synthetic */ InterfaceC79132l f88809h;

            /* renamed from: i */
            public final /* synthetic */ String f88810i;

            /* renamed from: j */
            public final /* synthetic */ InterfaceC77553f f88811j;

            /* renamed from: k */
            public final /* synthetic */ Function1<AbstractC82429a, Unit> f88812k;

            /* JADX WARN: Multi-variable type inference failed */
            public a(LodgingPriceInsight.PriceInsight priceInsight, LodgingPriceInsight.DetailsLink detailsLink, InterfaceC87968d interfaceC87968d, Function0<Unit> function0, InterfaceC79132l interfaceC79132l, String str, InterfaceC77553f interfaceC77553f, Function1<? super AbstractC82429a, Unit> function1) {
                this.f88805d = priceInsight;
                this.f88806e = detailsLink;
                this.f88807f = interfaceC87968d;
                this.f88808g = function0;
                this.f88809h = interfaceC79132l;
                this.f88810i = str;
                this.f88811j = interfaceC77553f;
                this.f88812k = function1;
            }

            /* renamed from: a */
            public final void m73579a(InterfaceC3048a interfaceC3048a, int i14) {
                if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                    interfaceC3048a.mo12256p();
                    return;
                }
                if (C3049b.m12463J()) {
                    C3049b.m12472S(975813341, i14, -1, "com.eg.shareduicomponents.lodging.propertydetails.rangeindicator.ValidRangeIndicator.<anonymous>.<anonymous> (RangeIndicator.kt:298)");
                }
                String analyticsPayload = this.f88805d.getAnalyticsPayload();
                C24774h0.m73514W(null, this.f88805d.getCard(), this.f88806e, this.f88807f, analyticsPayload, this.f88808g, this.f88809h, this.f88810i, this.f88811j, this.f88805d.m220636f(), this.f88812k, interfaceC3048a, 0, 0, 1);
                if (C3049b.m12463J()) {
                    C3049b.m12471R();
                }
            }

            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
                m73579a(interfaceC3048a, num.intValue());
                return Unit.f159932a;
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        public o(LodgingPriceInsight.PriceInsight priceInsight, LodgingPriceInsight.DetailsLink detailsLink, InterfaceC87968d interfaceC87968d, Function0<Unit> function0, InterfaceC79132l interfaceC79132l, String str, InterfaceC77553f interfaceC77553f, Function1<? super AbstractC82429a, Unit> function1) {
            this.f88797d = priceInsight;
            this.f88798e = detailsLink;
            this.f88799f = interfaceC87968d;
            this.f88800g = function0;
            this.f88801h = interfaceC79132l;
            this.f88802i = str;
            this.f88803j = interfaceC77553f;
            this.f88804k = function1;
        }

        /* renamed from: a */
        public final void m73578a(InterfaceC2006f1 it, InterfaceC3048a interfaceC3048a, int i14) {
            Intrinsics.checkNotNullParameter(it, "it");
            if ((i14 & 17) == 16 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(1090850331, i14, -1, "com.eg.shareduicomponents.lodging.propertydetails.rangeindicator.ValidRangeIndicator.<anonymous> (RangeIndicator.kt:296)");
            }
            C18436j.m46011a(new EGDSCardContent(false, null, C76975c.m241308e(975813341, true, new a(this.f88797d, this.f88798e, this.f88799f, this.f88800g, this.f88801h, this.f88802i, this.f88803j, this.f88804k), interfaceC3048a, 54), 2, null), null, interfaceC3048a, EGDSCardContent.f272734d, 2);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC2006f1 interfaceC2006f1, InterfaceC3048a interfaceC3048a, Integer num) {
            m73578a(interfaceC2006f1, interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* compiled from: RangeIndicator.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: eh2.h0$p */
    public /* synthetic */ class p {

        /* renamed from: a */
        public static final /* synthetic */ int[] f88813a;

        static {
            int[] iArr = new int[vh1.values().length];
            try {
                iArr[vh1.STANDARD.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[vh1.POSITIVE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[vh1.WARNING.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            f88813a = iArr;
        }
    }

    /* compiled from: RangeIndicator.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: eh2.h0$q */
    public static final class q implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ PriceInsightExpandoCard f88814d;

        /* renamed from: e */
        public final /* synthetic */ Integer f88815e;

        /* renamed from: f */
        public final /* synthetic */ vh1 f88816f;

        /* renamed from: g */
        public final /* synthetic */ InterfaceC53449i1<Boolean> f88817g;

        public q(PriceInsightExpandoCard priceInsightExpandoCard, Integer num, vh1 vh1Var, InterfaceC53449i1<Boolean> interfaceC53449i1) {
            this.f88814d = priceInsightExpandoCard;
            this.f88815e = num;
            this.f88816f = vh1Var;
            this.f88817g = interfaceC53449i1;
        }

        /* renamed from: a */
        public final void m73580a(InterfaceC3048a interfaceC3048a, int i14) throws Resources.NotFoundException {
            if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1849011502, i14, -1, "com.eg.shareduicomponents.lodging.propertydetails.rangeindicator.rangeIndicatorExpandoList.<anonymous>.<anonymous>.<anonymous> (RangeIndicator.kt:676)");
            }
            C24774h0.m73503L(C24774h0.m73493F0(this.f88817g) ? this.f88814d.getExpandedLabel() : this.f88814d.getCollapsedLabel(), this.f88815e, this.f88816f, interfaceC3048a, 0, 0);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) throws Resources.NotFoundException {
            m73580a(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* compiled from: RangeIndicator.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: eh2.h0$r */
    public static final class r implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ String f88818d;

        /* renamed from: e */
        public final /* synthetic */ InterfaceC74590v f88819e;

        /* renamed from: f */
        public final /* synthetic */ LodgingPriceInsight.Card f88820f;

        /* renamed from: g */
        public final /* synthetic */ LodgingPriceInsight.DetailsLink f88821g;

        /* renamed from: h */
        public final /* synthetic */ PriceInsightFooter f88822h;

        /* renamed from: i */
        public final /* synthetic */ PriceAlertParams f88823i;

        /* renamed from: j */
        public final /* synthetic */ InterfaceC53449i1<String> f88824j;

        /* renamed from: k */
        public final /* synthetic */ InterfaceC53426d3<LodgingPriceAlertsState> f88825k;

        public r(String str, InterfaceC74590v interfaceC74590v, LodgingPriceInsight.Card card, LodgingPriceInsight.DetailsLink detailsLink, PriceInsightFooter priceInsightFooter, PriceAlertParams c24763c, InterfaceC53449i1<String> interfaceC53449i1, InterfaceC53426d3<LodgingPriceAlertsState> interfaceC53426d3) {
            this.f88818d = str;
            this.f88819e = interfaceC74590v;
            this.f88820f = card;
            this.f88821g = detailsLink;
            this.f88822h = priceInsightFooter;
            this.f88823i = c24763c;
            this.f88824j = interfaceC53449i1;
            this.f88825k = interfaceC53426d3;
        }

        /* renamed from: i */
        public static final Unit m73583i(InterfaceC74590v interfaceC74590v, String str) {
            C27292a.m81148c(interfaceC74590v, str);
            return Unit.f159932a;
        }

        /* renamed from: k */
        public static final Unit m73584k(PriceInsightFooter priceInsightFooter, InterfaceC77038w semantics) {
            Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
            String accessibility = priceInsightFooter.getAccessibility();
            if (accessibility == null) {
                accessibility = priceInsightFooter.getText();
            }
            C77035t.m241632d0(semantics, accessibility);
            return Unit.f159932a;
        }

        /* renamed from: h */
        public final void m73585h(InterfaceC3048a interfaceC3048a, int i14) {
            long jM47433am;
            float fM48120B5;
            boolean z14;
            Modifier modifierM7561E;
            if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(546039315, i14, -1, "com.eg.shareduicomponents.lodging.propertydetails.rangeindicator.rangeIndicatorExpandoList.<anonymous>.<anonymous>.<anonymous> (RangeIndicator.kt:683)");
            }
            if (C2654u.m10476a(interfaceC3048a, 0)) {
                interfaceC3048a.mo12271u(-1532662143);
                jM47433am = C18516a.f60310a.m47657j5(interfaceC3048a, C18516a.f60311b);
            } else {
                interfaceC3048a.mo12271u(-1532661215);
                jM47433am = C18516a.f60310a.m47433am(interfaceC3048a, C18516a.f60311b);
            }
            interfaceC3048a.mo12262r();
            long j14 = jM47433am;
            if (C24774h0.m73485B0(interfaceC3048a, 0)) {
                interfaceC3048a.mo12271u(-1532658850);
                fM48120B5 = C18518c.f60317a.m48136D5(interfaceC3048a, C18518c.f60318b);
            } else {
                interfaceC3048a.mo12271u(-1532658018);
                fM48120B5 = C18518c.f60317a.m48120B5(interfaceC3048a, C18518c.f60318b);
            }
            interfaceC3048a.mo12262r();
            interfaceC3048a.mo12271u(-1532656112);
            if (C24774h0.m73483A0(interfaceC3048a, 0)) {
                z14 = 3;
                float f14 = fM48120B5;
                modifierM7561E = C2043r1.m7561E(C1998d1.m7352o(C1998d1.m7352o(C1882e.m6778d(C3080h.m12843a(Modifier.INSTANCE, C18436j.m46035y(interfaceC3048a, 0)), j14, null, 2, null), 0.0f, f14, 0.0f, 0.0f, 13, null), 0.0f, 0.0f, 0.0f, C24774h0.m73567y0(interfaceC3048a, 0) ? C18518c.f60317a.m48461s5(interfaceC3048a, C18518c.f60318b) : f14, 7, null), null, false, 3, null);
            } else {
                z14 = 3;
                modifierM7561E = Modifier.INSTANCE;
            }
            Modifier modifier = modifierM7561E;
            interfaceC3048a.mo12262r();
            String str = this.f88818d;
            if (str == null) {
                str = "";
            }
            String str2 = str;
            interfaceC3048a.mo12271u(-1532635514);
            boolean zMo12203Q = interfaceC3048a.mo12203Q(this.f88819e) | interfaceC3048a.mo12268t(this.f88818d);
            final InterfaceC74590v interfaceC74590v = this.f88819e;
            final String str3 = this.f88818d;
            Object objMo12199O = interfaceC3048a.mo12199O();
            if (zMo12203Q || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new Function0() { // from class: eh2.i0
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return C24774h0.r.m73583i(interfaceC74590v, str3);
                    }
                };
                interfaceC3048a.mo12187I(objMo12199O);
            }
            interfaceC3048a.mo12262r();
            Modifier modifierM245735z = C78233p.m245735z(modifier, str2, null, false, false, false, null, (Function0) objMo12199O, 62, null);
            LodgingPriceInsight.Card card = this.f88820f;
            LodgingPriceInsight.DetailsLink detailsLink = this.f88821g;
            final PriceInsightFooter priceInsightFooter = this.f88822h;
            PriceAlertParams c24763c = this.f88823i;
            InterfaceC53449i1<String> interfaceC53449i1 = this.f88824j;
            InterfaceC53426d3<LodgingPriceAlertsState> interfaceC53426d3 = this.f88825k;
            C2008g.m mVarM7427h = C2008g.f10113a.m7427h();
            InterfaceC3070c.Companion companion = InterfaceC3070c.INSTANCE;
            InterfaceC3321k0 interfaceC3321k0M7539a = C2036p.m7539a(mVarM7427h, companion.m12808k(), interfaceC3048a, 0);
            int iM167445a = C53447i.m167445a(interfaceC3048a, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048a.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048a, modifierM245735z);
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
            C24774h0.m73482A(card, detailsLink, interfaceC3048a, 0);
            interfaceC3048a.mo12271u(-71902421);
            if (C24774h0.m73567y0(interfaceC3048a, 0)) {
                Modifier.Companion companion3 = Modifier.INSTANCE;
                Modifier modifierM7573h = C2043r1.m7573h(companion3, 0.0f, 1, null);
                C18518c c18518c = C18518c.f60317a;
                int i15 = C18518c.f60318b;
                C18452r.m46347a(C2043r1.m7574i(C1998d1.m7352o(modifierM7573h, 0.0f, c18518c.m48120B5(interfaceC3048a, i15), 0.0f, 0.0f, 13, null), c18518c.m48396k4(interfaceC3048a, i15)), interfaceC3048a, 0);
                Modifier modifierM7350m = C1998d1.m7350m(companion3, c18518c.m48120B5(interfaceC3048a, i15), 0.0f, 2, null);
                InterfaceC3321k0 interfaceC3321k0M7207h = BoxKt.m7207h(companion.m12812o(), false);
                int iM167445a2 = C53447i.m167445a(interfaceC3048a, 0);
                InterfaceC53486r interfaceC53486rMo12239i2 = interfaceC3048a.mo12239i();
                Modifier modifierM12883f2 = C3093f.m12883f(interfaceC3048a, modifierM7350m);
                Function0<InterfaceC3377c> function0M14357a2 = companion2.m14357a();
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
                C53451i3.m167457c(interfaceC3048aM167455a2, interfaceC3321k0M7207h, companion2.m14361e());
                C53451i3.m167457c(interfaceC3048aM167455a2, interfaceC53486rMo12239i2, companion2.m14363g());
                Function2<InterfaceC3377c, Integer, Unit> function2M14358b2 = companion2.m14358b();
                if (interfaceC3048aM167455a2.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a2.mo12199O(), Integer.valueOf(iM167445a2))) {
                    interfaceC3048aM167455a2.mo12187I(Integer.valueOf(iM167445a2));
                    interfaceC3048aM167455a2.mo12235g(Integer.valueOf(iM167445a2), function2M14358b2);
                }
                C53451i3.m167457c(interfaceC3048aM167455a2, modifierM12883f2, companion2.m14362f());
                C2024l c2024l = C2024l.f10204a;
                C24774h0.m73511T(c24763c, interfaceC53449i1, interfaceC53426d3, interfaceC3048a, 0);
                interfaceC3048a.mo12244l();
            }
            interfaceC3048a.mo12262r();
            interfaceC3048a.mo12271u(-71882316);
            if (priceInsightFooter != null) {
                String text = priceInsightFooter.getText();
                AbstractC52073a.c cVar = new AbstractC52073a.c(null, null, 0, null, 15, null);
                Modifier.Companion companion4 = Modifier.INSTANCE;
                interfaceC3048a.mo12271u(558980467);
                boolean zMo12268t = interfaceC3048a.mo12268t(priceInsightFooter);
                Object objMo12199O2 = interfaceC3048a.mo12199O();
                if (zMo12268t || objMo12199O2 == InterfaceC3048a.INSTANCE.m12453a()) {
                    objMo12199O2 = new Function1() { // from class: eh2.j0
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return C24774h0.r.m73584k(priceInsightFooter, (InterfaceC77038w) obj);
                        }
                    };
                    interfaceC3048a.mo12187I(objMo12199O2);
                }
                interfaceC3048a.mo12262r();
                C18465v0.m46468a(text, cVar, C77028m.m241498f(companion4, false, (Function1) objMo12199O2, 1, null), 0, 0, null, interfaceC3048a, AbstractC52073a.c.f208127f << 3, 56);
                Unit unit = Unit.f159932a;
            }
            interfaceC3048a.mo12262r();
            interfaceC3048a.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            m73585h(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* renamed from: A */
    public static final void m73482A(final LodgingPriceInsight.Card card, final LodgingPriceInsight.DetailsLink detailsLink, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        float fM48461s5;
        float fM48166H3;
        InterfaceC3048a interfaceC3048a2;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(129428741);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(card) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(detailsLink) ? 32 : 16;
        }
        if ((i15 & 19) == 18 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            interfaceC3048a2 = interfaceC3048aMo12172C;
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(129428741, i15, -1, "com.eg.shareduicomponents.lodging.propertydetails.rangeindicator.ExpandoContent (RangeIndicator.kt:773)");
            }
            PriceInsightCard priceInsightCard = card.getPriceInsightCard();
            String accessibility = priceInsightCard.getRangeIndicator().getAccessibility();
            String subtitle = priceInsightCard.getExpando().getPriceInsightExpandoCard().getSubtitle();
            if (subtitle == null) {
                subtitle = "";
            }
            interfaceC3048aMo12172C.mo12271u(1776162662);
            boolean zMo12268t = interfaceC3048aMo12172C.mo12268t(card);
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            if (zMo12268t || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = m73501J0(card);
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            List list = (List) objMo12199O;
            interfaceC3048aMo12172C.mo12262r();
            interfaceC3048aMo12172C.mo12271u(1776165192);
            boolean zMo12268t2 = interfaceC3048aMo12172C.mo12268t(card);
            Object objMo12199O2 = interfaceC3048aMo12172C.mo12199O();
            if (zMo12268t2 || objMo12199O2 == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O2 = m73499I0(card);
                interfaceC3048aMo12172C.mo12187I(objMo12199O2);
            }
            List list2 = (List) objMo12199O2;
            interfaceC3048aMo12172C.mo12262r();
            final InterfaceC77835d interfaceC77835d = (InterfaceC77835d) interfaceC3048aMo12172C.mo12231e(C66903q.m209713L());
            String text = detailsLink.getShoppingLink().getText();
            interfaceC3048aMo12172C.mo12271u(1776172519);
            boolean zMo12203Q = interfaceC3048aMo12172C.mo12203Q(interfaceC77835d) | interfaceC3048aMo12172C.mo12203Q(detailsLink);
            Object objMo12199O3 = interfaceC3048aMo12172C.mo12199O();
            if (zMo12203Q || objMo12199O3 == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O3 = new Function0() { // from class: eh2.t
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return C24774h0.m73484B(interfaceC77835d, detailsLink);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O3);
            }
            interfaceC3048aMo12172C.mo12262r();
            EGDSInlineLinks eGDSInlineLinks = new EGDSInlineLinks(subtitle + " %@", "%@", C41062e.m123518e(new EGDSInlineLinkModel(text, true, (Function0) objMo12199O3)));
            Modifier.Companion companion = Modifier.INSTANCE;
            if (m73483A0(interfaceC3048aMo12172C, 0)) {
                interfaceC3048aMo12172C.mo12271u(1776185686);
                fM48461s5 = C18518c.f60317a.m48120B5(interfaceC3048aMo12172C, C18518c.f60318b);
            } else {
                interfaceC3048aMo12172C.mo12271u(1776186518);
                fM48461s5 = C18518c.f60317a.m48461s5(interfaceC3048aMo12172C, C18518c.f60318b);
            }
            interfaceC3048aMo12172C.mo12262r();
            Modifier modifierM7561E = C2043r1.m7561E(C1998d1.m7350m(companion, fM48461s5, 0.0f, 2, null), null, false, 3, null);
            C2008g c2008g = C2008g.f10113a;
            if (m73483A0(interfaceC3048aMo12172C, 0)) {
                interfaceC3048aMo12172C.mo12271u(1776191382);
                fM48166H3 = C18518c.f60317a.m48128C5(interfaceC3048aMo12172C, C18518c.f60318b);
                interfaceC3048aMo12172C.mo12262r();
            } else {
                interfaceC3048aMo12172C.mo12271u(1776192618);
                fM48166H3 = C18518c.f60317a.m48166H3(interfaceC3048aMo12172C, C18518c.f60318b);
                interfaceC3048aMo12172C.mo12262r();
            }
            C2008g.f fVarM7434o = c2008g.m7434o(fM48166H3);
            InterfaceC3070c.Companion companion2 = InterfaceC3070c.INSTANCE;
            InterfaceC3321k0 interfaceC3321k0M7539a = C2036p.m7539a(fVarM7434o, companion2.m12808k(), interfaceC3048aMo12172C, 0);
            int iM167445a = C53447i.m167445a(interfaceC3048aMo12172C, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048aMo12172C.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048aMo12172C, modifierM7561E);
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
            if (m73483A0(interfaceC3048aMo12172C, 0)) {
                interfaceC3048aMo12172C.mo12271u(-1979779367);
                if (m73485B0(interfaceC3048aMo12172C, 0)) {
                    interfaceC3048aMo12172C.mo12271u(-1979759682);
                    C18518c c18518c = C18518c.f60317a;
                    int i16 = C18518c.f60318b;
                    Modifier modifierM7561E2 = C2043r1.m7561E(C1998d1.m7350m(companion, c18518c.m48120B5(interfaceC3048aMo12172C, i16), 0.0f, 2, null), null, false, 3, null);
                    InterfaceC3321k0 interfaceC3321k0M7537b = C2032n1.m7537b(c2008g.m7434o(c18518c.m48112A5(interfaceC3048aMo12172C, i16)), companion2.m12806i(), interfaceC3048aMo12172C, 48);
                    int iM167445a2 = C53447i.m167445a(interfaceC3048aMo12172C, 0);
                    InterfaceC53486r interfaceC53486rMo12239i2 = interfaceC3048aMo12172C.mo12239i();
                    Modifier modifierM12883f2 = C3093f.m12883f(interfaceC3048aMo12172C, modifierM7561E2);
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
                    Modifier modifierM7538e = InterfaceC2035o1.m7538e(c2038p1, companion, 1.0f, false, 2, null);
                    InterfaceC3321k0 interfaceC3321k0M7207h = BoxKt.m7207h(companion2.m12812o(), false);
                    int iM167445a3 = C53447i.m167445a(interfaceC3048aMo12172C, 0);
                    InterfaceC53486r interfaceC53486rMo12239i3 = interfaceC3048aMo12172C.mo12239i();
                    Modifier modifierM12883f3 = C3093f.m12883f(interfaceC3048aMo12172C, modifierM7538e);
                    Function0<InterfaceC3377c> function0M14357a3 = companion3.m14357a();
                    if (interfaceC3048aMo12172C.mo12178E() == null) {
                        C53447i.m167447c();
                    }
                    interfaceC3048aMo12172C.mo12250n();
                    if (interfaceC3048aMo12172C.getInserting()) {
                        interfaceC3048aMo12172C.mo12213V(function0M14357a3);
                    } else {
                        interfaceC3048aMo12172C.mo12241j();
                    }
                    InterfaceC3048a interfaceC3048aM167455a3 = C53451i3.m167455a(interfaceC3048aMo12172C);
                    C53451i3.m167457c(interfaceC3048aM167455a3, interfaceC3321k0M7207h, companion3.m14361e());
                    C53451i3.m167457c(interfaceC3048aM167455a3, interfaceC53486rMo12239i3, companion3.m14363g());
                    Function2<InterfaceC3377c, Integer, Unit> function2M14358b3 = companion3.m14358b();
                    if (interfaceC3048aM167455a3.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a3.mo12199O(), Integer.valueOf(iM167445a3))) {
                        interfaceC3048aM167455a3.mo12187I(Integer.valueOf(iM167445a3));
                        interfaceC3048aM167455a3.mo12235g(Integer.valueOf(iM167445a3), function2M14358b3);
                    }
                    C53451i3.m167457c(interfaceC3048aM167455a3, modifierM12883f3, companion3.m14362f());
                    C2024l c2024l = C2024l.f10204a;
                    m73500J(eGDSInlineLinks, interfaceC3048aMo12172C, EGDSInlineLinks.f289046d);
                    interfaceC3048aMo12172C.mo12244l();
                    Modifier modifierM7538e2 = InterfaceC2035o1.m7538e(c2038p1, companion, 1.0f, false, 2, null);
                    InterfaceC3321k0 interfaceC3321k0M7207h2 = BoxKt.m7207h(companion2.m12812o(), false);
                    int iM167445a4 = C53447i.m167445a(interfaceC3048aMo12172C, 0);
                    InterfaceC53486r interfaceC53486rMo12239i4 = interfaceC3048aMo12172C.mo12239i();
                    Modifier modifierM12883f4 = C3093f.m12883f(interfaceC3048aMo12172C, modifierM7538e2);
                    Function0<InterfaceC3377c> function0M14357a4 = companion3.m14357a();
                    if (interfaceC3048aMo12172C.mo12178E() == null) {
                        C53447i.m167447c();
                    }
                    interfaceC3048aMo12172C.mo12250n();
                    if (interfaceC3048aMo12172C.getInserting()) {
                        interfaceC3048aMo12172C.mo12213V(function0M14357a4);
                    } else {
                        interfaceC3048aMo12172C.mo12241j();
                    }
                    InterfaceC3048a interfaceC3048aM167455a4 = C53451i3.m167455a(interfaceC3048aMo12172C);
                    C53451i3.m167457c(interfaceC3048aM167455a4, interfaceC3321k0M7207h2, companion3.m14361e());
                    C53451i3.m167457c(interfaceC3048aM167455a4, interfaceC53486rMo12239i4, companion3.m14363g());
                    Function2<InterfaceC3377c, Integer, Unit> function2M14358b4 = companion3.m14358b();
                    if (interfaceC3048aM167455a4.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a4.mo12199O(), Integer.valueOf(iM167445a4))) {
                        interfaceC3048aM167455a4.mo12187I(Integer.valueOf(iM167445a4));
                        interfaceC3048aM167455a4.mo12235g(Integer.valueOf(iM167445a4), function2M14358b4);
                    }
                    C53451i3.m167457c(interfaceC3048aM167455a4, modifierM12883f4, companion3.m14362f());
                    interfaceC3048a2 = interfaceC3048aMo12172C;
                    m73496H(list, list2, accessibility, interfaceC3048a2, 0, 0);
                    interfaceC3048a2.mo12244l();
                    interfaceC3048a2.mo12244l();
                    interfaceC3048a2.mo12262r();
                } else {
                    interfaceC3048aMo12172C.mo12271u(-1978953217);
                    m73492F(eGDSInlineLinks, list, list2, accessibility, interfaceC3048aMo12172C, EGDSInlineLinks.f289046d, 0);
                    interfaceC3048a2 = interfaceC3048aMo12172C;
                    interfaceC3048a2.mo12262r();
                }
                interfaceC3048a2.mo12262r();
            } else {
                interfaceC3048aMo12172C.mo12271u(-1978661290);
                m73488D(eGDSInlineLinks, list, list2, accessibility, interfaceC3048aMo12172C, EGDSInlineLinks.f289046d, 0);
                interfaceC3048a2 = interfaceC3048aMo12172C;
                interfaceC3048a2.mo12262r();
            }
            interfaceC3048a2.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048a2.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: eh2.u
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C24774h0.m73486C(card, detailsLink, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: A0 */
    public static final boolean m73483A0(InterfaceC3048a interfaceC3048a, int i14) {
        interfaceC3048a.mo12271u(-992753348);
        if (C3049b.m12463J()) {
            C3049b.m12472S(-992753348, i14, -1, "com.eg.shareduicomponents.lodging.propertydetails.rangeindicator.isPriceInsightsV2Enabled (RangeIndicator.kt:973)");
        }
        boolean zIsVariant2 = ((AbstractC74583o) interfaceC3048a.mo12231e(C66903q.m209714M())).resolveExperimentAndLog(EnumC78671a.f322533k.getId()).isVariant2();
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12262r();
        return zIsVariant2;
    }

    /* renamed from: B */
    public static final Unit m73484B(InterfaceC77835d interfaceC77835d, LodgingPriceInsight.DetailsLink detailsLink) {
        interfaceC77835d.publish(new C24765d(detailsLink.getShoppingLink().getActionId()));
        return Unit.f159932a;
    }

    /* renamed from: B0 */
    public static final boolean m73485B0(InterfaceC3048a interfaceC3048a, int i14) {
        interfaceC3048a.mo12271u(-829092041);
        if (C3049b.m12463J()) {
            C3049b.m12472S(-829092041, i14, -1, "com.eg.shareduicomponents.lodging.propertydetails.rangeindicator.isTablet (RangeIndicator.kt:987)");
        }
        boolean z14 = ((Configuration) interfaceC3048a.mo12231e(AndroidCompositionLocals_androidKt.m14819f())).screenWidthDp >= 600;
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12262r();
        return z14;
    }

    /* renamed from: C */
    public static final Unit m73486C(LodgingPriceInsight.Card card, LodgingPriceInsight.DetailsLink detailsLink, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m73482A(card, detailsLink, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: C0 */
    public static final boolean m73487C0(InterfaceC3048a interfaceC3048a, int i14) {
        interfaceC3048a.mo12271u(1373109435);
        if (C3049b.m12463J()) {
            C3049b.m12472S(1373109435, i14, -1, "com.eg.shareduicomponents.lodging.propertydetails.rangeindicator.isVRPriceInsightsCollapsedEnabled (RangeIndicator.kt:980)");
        }
        boolean z14 = !((AbstractC74583o) interfaceC3048a.mo12231e(C66903q.m209714M())).resolveExperimentAndLog(EnumC78671a.f322365A3.getId()).isControl();
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12262r();
        return z14;
    }

    /* renamed from: D */
    public static final void m73488D(@NotNull final EGDSInlineLinks inlineLinks, @NotNull List<Segment> segments, @NotNull List<Milestone> milestones, String str, InterfaceC3048a interfaceC3048a, final int i14, final int i15) {
        int i16;
        final List<Segment> list;
        final List<Milestone> list2;
        final String str2;
        Intrinsics.checkNotNullParameter(inlineLinks, "inlineLinks");
        Intrinsics.checkNotNullParameter(segments, "segments");
        Intrinsics.checkNotNullParameter(milestones, "milestones");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(1509250256);
        if ((i15 & 1) != 0) {
            i16 = i14 | 6;
        } else if ((i14 & 6) == 0) {
            i16 = ((i14 & 8) == 0 ? interfaceC3048aMo12172C.mo12268t(inlineLinks) : interfaceC3048aMo12172C.mo12203Q(inlineLinks) ? 4 : 2) | i14;
        } else {
            i16 = i14;
        }
        if ((i15 & 2) != 0) {
            i16 |= 48;
        } else if ((i14 & 48) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12203Q(segments) ? 32 : 16;
        }
        if ((i15 & 4) != 0) {
            i16 |= 384;
        } else if ((i14 & 384) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12203Q(milestones) ? 256 : 128;
        }
        int i17 = i15 & 8;
        if (i17 != 0) {
            i16 |= 3072;
        } else if ((i14 & 3072) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12268t(str) ? 2048 : 1024;
        }
        if ((i16 & 1171) == 1170 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            str2 = str;
            list2 = milestones;
            list = segments;
        } else {
            if (i17 != 0) {
                str = null;
            }
            String str3 = str;
            if (C3049b.m12463J()) {
                C3049b.m12472S(1509250256, i16, -1, "com.eg.shareduicomponents.lodging.propertydetails.rangeindicator.ExpandoContentControl (RangeIndicator.kt:892)");
            }
            m73500J(inlineLinks, interfaceC3048aMo12172C, EGDSInlineLinks.f289046d | (i16 & 14));
            m73496H(segments, milestones, str3, interfaceC3048aMo12172C, (i16 >> 3) & 1022, 0);
            list = segments;
            list2 = milestones;
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
            str2 = str3;
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: eh2.v
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C24774h0.m73490E(inlineLinks, list, list2, str2, i14, i15, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: D0 */
    public static final EGDSColorTheme m73489D0(InterfaceC3048a interfaceC3048a, int i14) {
        long jM47380Yl;
        interfaceC3048a.mo12271u(-1177282978);
        if (C3049b.m12463J()) {
            C3049b.m12472S(-1177282978, i14, -1, "com.eg.shareduicomponents.lodging.propertydetails.rangeindicator.priceInsightsDisclaimerTheme (RangeIndicator.kt:956)");
        }
        EGDSColorTheme eGDSColorTheme = (EGDSColorTheme) interfaceC3048a.mo12231e(C21585p.m63423d());
        if (C2654u.m10476a(interfaceC3048a, 0)) {
            interfaceC3048a.mo12271u(-341164737);
            jM47380Yl = C18516a.f60310a.m47433am(interfaceC3048a, C18516a.f60311b);
            interfaceC3048a.mo12262r();
        } else {
            interfaceC3048a.mo12271u(-341163171);
            jM47380Yl = C18516a.f60310a.m47380Yl(interfaceC3048a, C18516a.f60311b);
            interfaceC3048a.mo12262r();
        }
        EGDSColorTheme eGDSColorThemeM63345b = EGDSColorTheme.m63345b(eGDSColorTheme, 0L, 0L, 0L, 0L, 0L, 0L, jM47380Yl, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, null, -65, 67108863, null);
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12262r();
        return eGDSColorThemeM63345b;
    }

    /* renamed from: E */
    public static final Unit m73490E(EGDSInlineLinks eGDSInlineLinks, List list, List list2, String str, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m73488D(eGDSInlineLinks, list, list2, str, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* JADX WARN: Removed duplicated region for block: B:29:0x00a0  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x00ed  */
    @org.jetbrains.annotations.NotNull
    /* renamed from: E0 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.util.List<nc3.EGDSExpandoListItem> m73491E0(java.lang.String r19, @org.jetbrains.annotations.NotNull sy.LodgingPriceInsight.Card r20, @org.jetbrains.annotations.NotNull sy.LodgingPriceInsight.DetailsLink r21, java.util.List<sy.LodgingPriceInsight.TnlField> r22, @org.jetbrains.annotations.NotNull eh2.PriceAlertParams r23, @org.jetbrains.annotations.NotNull kotlin.InterfaceC53449i1<java.lang.String> r24, @org.jetbrains.annotations.NotNull kotlin.InterfaceC53426d3<vb2.LodgingPriceAlertsState> r25, androidx.compose.runtime.InterfaceC3048a r26, int r27, int r28) {
        /*
            Method dump skipped, instructions count: 450
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: eh2.C24774h0.m73491E0(java.lang.String, sy.k8$a, sy.k8$d, java.util.List, eh2.c, n0.i1, n0.d3, androidx.compose.runtime.a, int, int):java.util.List");
    }

    /* renamed from: F */
    public static final void m73492F(@NotNull final EGDSInlineLinks inlineLinks, @NotNull final List<Segment> segments, @NotNull final List<Milestone> milestones, String str, InterfaceC3048a interfaceC3048a, final int i14, final int i15) {
        int i16;
        final String str2;
        Intrinsics.checkNotNullParameter(inlineLinks, "inlineLinks");
        Intrinsics.checkNotNullParameter(segments, "segments");
        Intrinsics.checkNotNullParameter(milestones, "milestones");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-1007650605);
        if ((i15 & 1) != 0) {
            i16 = i14 | 6;
        } else if ((i14 & 6) == 0) {
            i16 = ((i14 & 8) == 0 ? interfaceC3048aMo12172C.mo12268t(inlineLinks) : interfaceC3048aMo12172C.mo12203Q(inlineLinks) ? 4 : 2) | i14;
        } else {
            i16 = i14;
        }
        if ((i15 & 2) != 0) {
            i16 |= 48;
        } else if ((i14 & 48) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12203Q(segments) ? 32 : 16;
        }
        if ((i15 & 4) != 0) {
            i16 |= 384;
        } else if ((i14 & 384) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12203Q(milestones) ? 256 : 128;
        }
        int i17 = i15 & 8;
        if (i17 != 0) {
            i16 |= 3072;
        } else if ((i14 & 3072) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12268t(str) ? 2048 : 1024;
        }
        int i18 = i16;
        if ((i18 & 1171) == 1170 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            str2 = str;
        } else {
            String str3 = i17 != 0 ? null : str;
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1007650605, i18, -1, "com.eg.shareduicomponents.lodging.propertydetails.rangeindicator.ExpandoContentV2 (RangeIndicator.kt:877)");
            }
            str2 = str3;
            m73496H(segments, milestones, str2, interfaceC3048aMo12172C, (i18 >> 3) & 1022, 0);
            m73500J(inlineLinks, interfaceC3048aMo12172C, EGDSInlineLinks.f289046d | (i18 & 14));
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: eh2.w
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C24774h0.m73494G(inlineLinks, segments, milestones, str2, i14, i15, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: F0 */
    public static final boolean m73493F0(InterfaceC53449i1<Boolean> interfaceC53449i1) {
        return interfaceC53449i1.getValue().booleanValue();
    }

    /* renamed from: G */
    public static final Unit m73494G(EGDSInlineLinks eGDSInlineLinks, List list, List list2, String str, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m73492F(eGDSInlineLinks, list, list2, str, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* renamed from: G0 */
    public static final void m73495G0(InterfaceC53449i1<Boolean> interfaceC53449i1, boolean z14) {
        interfaceC53449i1.setValue(Boolean.valueOf(z14));
    }

    /* JADX WARN: Removed duplicated region for block: B:40:0x0076  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x0079  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x0080  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x008f  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x00d0  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x0105  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x010e  */
    /* JADX WARN: Removed duplicated region for block: B:57:? A[RETURN, SYNTHETIC] */
    /* renamed from: H */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m73496H(@org.jetbrains.annotations.NotNull final java.util.List<rf3.Segment> r18, @org.jetbrains.annotations.NotNull final java.util.List<rf3.Milestone> r19, java.lang.String r20, androidx.compose.runtime.InterfaceC3048a r21, final int r22, final int r23) {
        /*
            Method dump skipped, instructions count: 286
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: eh2.C24774h0.m73496H(java.util.List, java.util.List, java.lang.String, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: H0 */
    public static final Unit m73497H0(InterfaceC74590v interfaceC74590v, PriceInsightExpandoCard priceInsightExpandoCard, InterfaceC53449i1 interfaceC53449i1, boolean z14) {
        m73495G0(interfaceC53449i1, z14);
        C27292a.m81146a(interfaceC74590v, z14, priceInsightExpandoCard);
        return Unit.f159932a;
    }

    /* renamed from: I */
    public static final Unit m73498I(List list, List list2, String str, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m73496H(list, list2, str, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* renamed from: I0 */
    public static final List<Milestone> m73499I0(LodgingPriceInsight.Card card) {
        List<PriceInsightCard.Milestone> listM221919b = card.getPriceInsightCard().getRangeIndicator().m221919b();
        ArrayList arrayList = new ArrayList(C41064g.m123540y(listM221919b, 10));
        Iterator<T> it = listM221919b.iterator();
        while (it.hasNext()) {
            arrayList.add(new Milestone(((PriceInsightCard.Milestone) it.next()).getLabel().getText()));
        }
        return arrayList;
    }

    /* renamed from: J */
    public static final void m73500J(@NotNull final EGDSInlineLinks inlineLinks, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        Intrinsics.checkNotNullParameter(inlineLinks, "inlineLinks");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(1526976866);
        if ((i14 & 6) == 0) {
            i15 = ((i14 & 8) == 0 ? interfaceC3048aMo12172C.mo12268t(inlineLinks) : interfaceC3048aMo12172C.mo12203Q(inlineLinks) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i15 & 3) == 2 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(1526976866, i15, -1, "com.eg.shareduicomponents.lodging.propertydetails.rangeindicator.ExpandoLinks (RangeIndicator.kt:904)");
            }
            C21575f.m63405d(m73489D0(interfaceC3048aMo12172C, 0), C76975c.m241308e(250139694, true, new a(inlineLinks), interfaceC3048aMo12172C, 54), interfaceC3048aMo12172C, 48, 0);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: eh2.y
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C24774h0.m73502K(inlineLinks, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: J0 */
    public static final List<Segment> m73501J0(LodgingPriceInsight.Card card) {
        List<PriceInsightCard.Segment> listM221920c = card.getPriceInsightCard().getRangeIndicator().m221920c();
        ArrayList arrayList = new ArrayList(C41064g.m123540y(listM221920c, 10));
        for (PriceInsightCard.Segment segment : listM221920c) {
            EnumC65393l enumC65393lValueOf = EnumC65393l.valueOf(segment.getTheme().name());
            boolean z14 = segment.getStyle() == f43.f190857g;
            List<PriceInsightCard.Pin> listM221921a = segment.m221921a();
            ArrayList arrayList2 = new ArrayList(C41064g.m123540y(listM221921a, 10));
            Iterator<T> it = listM221921a.iterator();
            while (it.hasNext()) {
                String text = ((PriceInsightCard.Pin) it.next()).getBadge().getText();
                if (text == null) {
                    text = "";
                }
                arrayList2.add(new Pin(text, r6.getPercentage()));
            }
            arrayList.add(new Segment(enumC65393lValueOf, z14, arrayList2));
        }
        return arrayList;
    }

    /* renamed from: K */
    public static final Unit m73502K(EGDSInlineLinks eGDSInlineLinks, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m73500J(eGDSInlineLinks, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x0049  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x004e  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0066  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x0074  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x0077  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x007a  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x007e  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x0081  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x0089  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x00ca  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x00d6  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x00da  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x0107  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x0179  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x0186  */
    /* JADX WARN: Removed duplicated region for block: B:75:? A[RETURN, SYNTHETIC] */
    /* renamed from: L */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m73503L(final java.lang.String r25, java.lang.Integer r26, md0.vh1 r27, androidx.compose.runtime.InterfaceC3048a r28, final int r29, final int r30) throws android.content.res.Resources.NotFoundException {
        /*
            Method dump skipped, instructions count: 403
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: eh2.C24774h0.m73503L(java.lang.String, java.lang.Integer, md0.vh1, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: M */
    public static final Unit m73504M(String str, Integer num, vh1 vh1Var, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) throws Resources.NotFoundException {
        m73503L(str, num, vh1Var, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* renamed from: N */
    public static final void m73505N(@NotNull final PriceInsightQuery query, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        Intrinsics.checkNotNullParameter(query, "query");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-1933337013);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(query) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i15 & 3) == 2 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1933337013, i15, -1, "com.eg.shareduicomponents.lodging.propertydetails.rangeindicator.HandleErrorState (RangeIndicator.kt:187)");
            }
            InterfaceC74589u interfaceC74589u = (InterfaceC74589u) interfaceC3048aMo12172C.mo12231e(C66903q.m209721T());
            interfaceC3048aMo12172C.mo12271u(-1215553968);
            boolean zMo12203Q = interfaceC3048aMo12172C.mo12203Q(interfaceC74589u);
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            if (zMo12203Q || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new b(interfaceC74589u, null);
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            interfaceC3048aMo12172C.mo12262r();
            C90423g0.m167427g(query, (Function2) objMo12199O, interfaceC3048aMo12172C, i15 & 14);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: eh2.a0
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C24774h0.m73506O(query, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: O */
    public static final Unit m73506O(PriceInsightQuery c63387g, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m73505N(c63387g, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: P */
    public static final void m73507P(final InterfaceC53449i1<String> interfaceC53449i1, final InterfaceC53449i1<LodgingPriceAlertsState> interfaceC53449i12, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(967981290);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12268t(interfaceC53449i1) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12268t(interfaceC53449i12) ? 32 : 16;
        }
        if ((i15 & 19) == 18 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(967981290, i15, -1, "com.eg.shareduicomponents.lodging.propertydetails.rangeindicator.InitSignals (RangeIndicator.kt:747)");
            }
            InterfaceC77835d interfaceC77835d = (InterfaceC77835d) interfaceC3048aMo12172C.mo12231e(C66903q.m209713L());
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            InterfaceC3048a.Companion companion = InterfaceC3048a.INSTANCE;
            if (objMo12199O == companion.m12453a()) {
                C53498u c53498u = new C53498u(C90423g0.m167431k(EmptyCoroutineContext.f160155d, interfaceC3048aMo12172C));
                interfaceC3048aMo12172C.mo12187I(c53498u);
                objMo12199O = c53498u;
            }
            InterfaceC84103o0 coroutineScope = ((C53498u) objMo12199O).getCoroutineScope();
            interfaceC3048aMo12172C.mo12271u(-2133957708);
            boolean z14 = (i15 & 14) == 4;
            Object objMo12199O2 = interfaceC3048aMo12172C.mo12199O();
            if (z14 || objMo12199O2 == companion.m12453a()) {
                objMo12199O2 = new Function1() { // from class: eh2.o
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return C24774h0.m73508Q(interfaceC53449i1, (LodgingPriceAlertInfoSignal) obj);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O2);
            }
            interfaceC3048aMo12172C.mo12262r();
            interfaceC77835d.subscribe(Reflection.m123839c(LodgingPriceAlertInfoSignal.class), coroutineScope, C84060e1.m264496c(), null, (Function1) objMo12199O2);
            interfaceC3048aMo12172C.mo12271u(-2133952242);
            boolean z15 = (i15 & 112) == 32;
            Object objMo12199O3 = interfaceC3048aMo12172C.mo12199O();
            if (z15 || objMo12199O3 == companion.m12453a()) {
                objMo12199O3 = new Function1() { // from class: eh2.p
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return C24774h0.m73509R(interfaceC53449i12, (LodgingPriceAlertsUpdateBellSignal) obj);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O3);
            }
            interfaceC3048aMo12172C.mo12262r();
            interfaceC77835d.subscribe(Reflection.m123839c(LodgingPriceAlertsUpdateBellSignal.class), coroutineScope, C84060e1.m264496c(), null, (Function1) objMo12199O3);
            Unit unit = Unit.f159932a;
            interfaceC3048aMo12172C.mo12271u(-2133949420);
            boolean zMo12203Q = interfaceC3048aMo12172C.mo12203Q(interfaceC77835d);
            Object objMo12199O4 = interfaceC3048aMo12172C.mo12199O();
            if (zMo12203Q || objMo12199O4 == companion.m12453a()) {
                objMo12199O4 = new c(interfaceC77835d, null);
                interfaceC3048aMo12172C.mo12187I(objMo12199O4);
            }
            interfaceC3048aMo12172C.mo12262r();
            C90423g0.m167427g(unit, (Function2) objMo12199O4, interfaceC3048aMo12172C, 6);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: eh2.q
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C24774h0.m73510S(interfaceC53449i1, interfaceC53449i12, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: Q */
    public static final Unit m73508Q(InterfaceC53449i1 interfaceC53449i1, LodgingPriceAlertInfoSignal signal) {
        Intrinsics.checkNotNullParameter(signal, "signal");
        interfaceC53449i1.setValue(signal.getPayload());
        return Unit.f159932a;
    }

    /* renamed from: R */
    public static final Unit m73509R(InterfaceC53449i1 interfaceC53449i1, LodgingPriceAlertsUpdateBellSignal signal) {
        Intrinsics.checkNotNullParameter(signal, "signal");
        interfaceC53449i1.setValue(signal.getPayload());
        return Unit.f159932a;
    }

    /* renamed from: S */
    public static final Unit m73510S(InterfaceC53449i1 interfaceC53449i1, InterfaceC53449i1 interfaceC53449i12, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m73507P(interfaceC53449i1, interfaceC53449i12, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: T */
    public static final void m73511T(final PriceAlertParams c24763c, final InterfaceC53449i1<String> interfaceC53449i1, final InterfaceC53426d3<LodgingPriceAlertsState> interfaceC53426d3, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(101813215);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(c24763c) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12268t(interfaceC53449i1) ? 32 : 16;
        }
        if ((i14 & 384) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12268t(interfaceC53426d3) ? 256 : 128;
        }
        if ((i15 & 147) == 146 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(101813215, i15, -1, "com.eg.shareduicomponents.lodging.propertydetails.rangeindicator.PriceAlert (RangeIndicator.kt:598)");
            }
            PriceInsightCard.PriceInsightTrackingView priceInsightTrackingView = c24763c.getCard().getPriceInsightCard().getPriceInsightTrackingView();
            LodgingPriceInsightTrackingView lodgingPriceInsightTrackingView = priceInsightTrackingView != null ? priceInsightTrackingView.getLodgingPriceInsightTrackingView() : null;
            Modifier.Companion companion = Modifier.INSTANCE;
            InterfaceC3321k0 interfaceC3321k0M7539a = C2036p.m7539a(C2008g.f10113a.m7427h(), InterfaceC3070c.INSTANCE.m12808k(), interfaceC3048aMo12172C, 0);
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
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7539a, companion2.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, companion2.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b = companion2.m14358b();
            if (interfaceC3048aM167455a.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
                interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
                interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
            }
            C53451i3.m167457c(interfaceC3048aM167455a, modifierM12883f, companion2.m14362f());
            C2044s c2044s = C2044s.f10280a;
            if (!m73563w0(interfaceC3048aMo12172C, 0) || c24763c.getLodgingPriceAlertsActionHandler() == null) {
                interfaceC3048aMo12172C.mo12271u(1951928434);
                C79131k.m249426f(c24763c.getLodgingPriceAlertsViewModel(), c24763c.getPermissionHandler(), c24763c.m73473f(), lodgingPriceInsightTrackingView, interfaceC3048aMo12172C, 0);
                interfaceC3048aMo12172C.mo12262r();
            } else {
                interfaceC3048aMo12172C.mo12271u(1951562138);
                C77551e0.m243302d(interfaceC53449i1.getValue(), c24763c.getLodgingPriceAlertsActionHandler(), c24763c.m73472e(), lodgingPriceInsightTrackingView, interfaceC53426d3, c24763c.getPermissionHandler(), interfaceC3048aMo12172C, (i15 << 6) & 57344);
                interfaceC3048aMo12172C = interfaceC3048aMo12172C;
                interfaceC3048aMo12172C.mo12262r();
            }
            interfaceC3048aMo12172C.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: eh2.n
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C24774h0.m73512U(c24763c, interfaceC53449i1, interfaceC53426d3, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: U */
    public static final Unit m73512U(PriceAlertParams c24763c, InterfaceC53449i1 interfaceC53449i1, InterfaceC53426d3 interfaceC53426d3, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m73511T(c24763c, interfaceC53449i1, interfaceC53426d3, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* JADX WARN: Removed duplicated region for block: B:111:0x015d  */
    /* JADX WARN: Removed duplicated region for block: B:112:0x0160  */
    /* JADX WARN: Removed duplicated region for block: B:125:0x0183  */
    /* JADX WARN: Removed duplicated region for block: B:127:0x018a  */
    /* JADX WARN: Removed duplicated region for block: B:138:0x01a6  */
    /* JADX WARN: Removed duplicated region for block: B:139:0x01a9  */
    /* JADX WARN: Removed duplicated region for block: B:155:0x01ef  */
    /* JADX WARN: Removed duplicated region for block: B:168:0x021f  */
    /* JADX WARN: Removed duplicated region for block: B:169:0x0221  */
    /* JADX WARN: Removed duplicated region for block: B:170:0x0224  */
    /* JADX WARN: Removed duplicated region for block: B:173:0x0229  */
    /* JADX WARN: Removed duplicated region for block: B:174:0x0230  */
    /* JADX WARN: Removed duplicated region for block: B:176:0x0234  */
    /* JADX WARN: Removed duplicated region for block: B:177:0x0237  */
    /* JADX WARN: Removed duplicated region for block: B:179:0x023b  */
    /* JADX WARN: Removed duplicated region for block: B:180:0x023e  */
    /* JADX WARN: Removed duplicated region for block: B:183:0x0244  */
    /* JADX WARN: Removed duplicated region for block: B:184:0x025b  */
    /* JADX WARN: Removed duplicated region for block: B:186:0x025f  */
    /* JADX WARN: Removed duplicated region for block: B:190:0x0282  */
    /* JADX WARN: Removed duplicated region for block: B:192:0x0288  */
    /* JADX WARN: Removed duplicated region for block: B:194:0x028b  */
    /* JADX WARN: Removed duplicated region for block: B:196:0x028e  */
    /* JADX WARN: Removed duplicated region for block: B:200:0x02b8  */
    /* JADX WARN: Removed duplicated region for block: B:203:0x02cb  */
    /* JADX WARN: Removed duplicated region for block: B:204:0x02d6  */
    /* JADX WARN: Removed duplicated region for block: B:207:0x0326  */
    /* JADX WARN: Removed duplicated region for block: B:208:0x0328  */
    /* JADX WARN: Removed duplicated region for block: B:211:0x0335  */
    /* JADX WARN: Removed duplicated region for block: B:212:0x0337  */
    /* JADX WARN: Removed duplicated region for block: B:219:0x034c  */
    /* JADX WARN: Removed duplicated region for block: B:222:0x03bb  */
    /* JADX WARN: Removed duplicated region for block: B:226:0x03cf  */
    /* JADX WARN: Removed duplicated region for block: B:228:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:64:0x00d6  */
    /* JADX WARN: Removed duplicated region for block: B:96:0x0134  */
    /* renamed from: V */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m73513V(androidx.compose.p019ui.Modifier r35, @org.jetbrains.annotations.NotNull final md0.ContextInput r36, @org.jetbrains.annotations.NotNull final java.lang.String r37, @org.jetbrains.annotations.NotNull final md0.PropertySearchCriteriaInput r38, @org.jetbrains.annotations.NotNull final zk2.InterfaceC87968d r39, vz2.AbstractC78634e r40, wz2.EnumC81214a r41, uz2.EnumC76865f r42, ah1.ChoreographyConfig r43, kotlin.jvm.functions.Function0<kotlin.Unit> r44, wb2.InterfaceC79132l r45, vb2.InterfaceC77553f r46, kotlin.jvm.functions.Function1<? super xb2.AbstractC82429a, kotlin.Unit> r47, androidx.compose.runtime.InterfaceC3048a r48, final int r49, final int r50, final int r51) {
        /*
            Method dump skipped, instructions count: 995
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: eh2.C24774h0.m73513V(androidx.compose.ui.Modifier, md0.u40, java.lang.String, md0.w23, zk2.d, vz2.e, wz2.a, uz2.f, ah1.d, kotlin.jvm.functions.Function0, wb2.l, vb2.f, kotlin.jvm.functions.Function1, androidx.compose.runtime.a, int, int, int):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:102:0x0135  */
    /* JADX WARN: Removed duplicated region for block: B:104:0x013c  */
    /* JADX WARN: Removed duplicated region for block: B:113:0x0155  */
    /* JADX WARN: Removed duplicated region for block: B:114:0x0158  */
    /* JADX WARN: Removed duplicated region for block: B:124:0x0174  */
    /* JADX WARN: Removed duplicated region for block: B:130:0x018d  */
    /* JADX WARN: Removed duplicated region for block: B:131:0x018f  */
    /* JADX WARN: Removed duplicated region for block: B:132:0x0192  */
    /* JADX WARN: Removed duplicated region for block: B:134:0x0195  */
    /* JADX WARN: Removed duplicated region for block: B:135:0x0197  */
    /* JADX WARN: Removed duplicated region for block: B:137:0x019a  */
    /* JADX WARN: Removed duplicated region for block: B:141:0x01bb  */
    /* JADX WARN: Removed duplicated region for block: B:143:0x01bf  */
    /* JADX WARN: Removed duplicated region for block: B:144:0x01c1  */
    /* JADX WARN: Removed duplicated region for block: B:146:0x01c5  */
    /* JADX WARN: Removed duplicated region for block: B:147:0x01c8  */
    /* JADX WARN: Removed duplicated region for block: B:150:0x01d0  */
    /* JADX WARN: Removed duplicated region for block: B:153:0x01ea  */
    /* JADX WARN: Removed duplicated region for block: B:154:0x01ff  */
    /* JADX WARN: Removed duplicated region for block: B:157:0x021b  */
    /* JADX WARN: Removed duplicated region for block: B:160:0x0239  */
    /* JADX WARN: Removed duplicated region for block: B:166:0x027f  */
    /* JADX WARN: Removed duplicated region for block: B:169:0x028b  */
    /* JADX WARN: Removed duplicated region for block: B:170:0x028f  */
    /* JADX WARN: Removed duplicated region for block: B:175:0x02be  */
    /* JADX WARN: Removed duplicated region for block: B:178:0x0367  */
    /* JADX WARN: Removed duplicated region for block: B:193:0x040e  */
    /* JADX WARN: Removed duplicated region for block: B:197:0x0422  */
    /* JADX WARN: Removed duplicated region for block: B:199:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:56:0x00b2  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x00b7  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x00d0 A[PHI: r19
  0x00d0: PHI (r19v9 int) = (r19v0 int), (r19v6 int), (r19v7 int) binds: [B:65:0x00ce, B:75:0x00eb, B:74:0x00e8] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:67:0x00d3  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x00f4  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x00f9  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x0112  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x0115  */
    /* renamed from: W */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m73514W(androidx.compose.p019ui.Modifier r36, @org.jetbrains.annotations.NotNull final sy.LodgingPriceInsight.Card r37, @org.jetbrains.annotations.NotNull final sy.LodgingPriceInsight.DetailsLink r38, @org.jetbrains.annotations.NotNull final zk2.InterfaceC87968d r39, java.lang.String r40, kotlin.jvm.functions.Function0<kotlin.Unit> r41, wb2.InterfaceC79132l r42, final java.lang.String r43, final vb2.InterfaceC77553f r44, java.util.List<sy.LodgingPriceInsight.TnlField> r45, @org.jetbrains.annotations.NotNull final kotlin.jvm.functions.Function1<? super xb2.AbstractC82429a, kotlin.Unit> r46, androidx.compose.runtime.InterfaceC3048a r47, final int r48, final int r49, final int r50) {
        /*
            Method dump skipped, instructions count: 1085
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: eh2.C24774h0.m73514W(androidx.compose.ui.Modifier, sy.k8$a, sy.k8$d, zk2.d, java.lang.String, kotlin.jvm.functions.Function0, wb2.l, java.lang.String, vb2.f, java.util.List, kotlin.jvm.functions.Function1, androidx.compose.runtime.a, int, int, int):void");
    }

    /* renamed from: X */
    public static final Unit m73515X() {
        return Unit.f159932a;
    }

    /* renamed from: Y */
    public static final Unit m73516Y(AbstractC82429a it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.f159932a;
    }

    /* renamed from: Z */
    public static final Unit m73517Z() {
        return Unit.f159932a;
    }

    /* renamed from: a0 */
    public static final Unit m73519a0(Modifier modifier, LodgingPriceInsight.Card card, LodgingPriceInsight.DetailsLink detailsLink, InterfaceC87968d interfaceC87968d, String str, Function0 function0, InterfaceC79132l interfaceC79132l, String str2, InterfaceC77553f interfaceC77553f, List list, Function1 function1, int i14, int i15, int i16, InterfaceC3048a interfaceC3048a, int i17) {
        m73514W(modifier, card, detailsLink, interfaceC87968d, str, function0, interfaceC79132l, str2, interfaceC77553f, list, function1, interfaceC3048a, C53512x1.m167679a(i14 | 1), C53512x1.m167679a(i15), i16);
        return Unit.f159932a;
    }

    /* renamed from: b0 */
    public static final Unit m73521b0(Modifier modifier, ContextInput contextInput, String str, PropertySearchCriteriaInput propertySearchCriteriaInput, InterfaceC87968d interfaceC87968d, AbstractC78634e abstractC78634e, EnumC81214a enumC81214a, EnumC76865f enumC76865f, ChoreographyConfig choreographyConfig, Function0 function0, InterfaceC79132l interfaceC79132l, InterfaceC77553f interfaceC77553f, Function1 function1, int i14, int i15, int i16, InterfaceC3048a interfaceC3048a, int i17) {
        m73513V(modifier, contextInput, str, propertySearchCriteriaInput, interfaceC87968d, abstractC78634e, enumC81214a, enumC76865f, choreographyConfig, function0, interfaceC79132l, interfaceC77553f, function1, interfaceC3048a, C53512x1.m167679a(i14 | 1), C53512x1.m167679a(i15), i16);
        return Unit.f159932a;
    }

    /* JADX WARN: Removed duplicated region for block: B:115:0x0349  */
    /* JADX WARN: Removed duplicated region for block: B:123:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:30:0x0059  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x005c  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x005e  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0065  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x007d  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x00a8  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x00eb  */
    /* renamed from: c0 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m73523c0(@org.jetbrains.annotations.NotNull final sy.LodgingPriceInsight.Card r33, java.util.List<sy.LodgingPriceInsight.TnlField> r34, androidx.compose.runtime.InterfaceC3048a r35, final int r36, final int r37) throws android.content.res.Resources.NotFoundException {
        /*
            Method dump skipped, instructions count: 850
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: eh2.C24774h0.m73523c0(sy.k8$a, java.util.List, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: d0 */
    public static final Unit m73525d0(LodgingPriceInsight.Card card, List list, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) throws Resources.NotFoundException {
        m73523c0(card, list, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:106:0x0167  */
    /* JADX WARN: Removed duplicated region for block: B:114:0x0187  */
    /* JADX WARN: Removed duplicated region for block: B:119:0x01ad  */
    /* JADX WARN: Removed duplicated region for block: B:161:0x0456  */
    /* JADX WARN: Removed duplicated region for block: B:172:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:40:0x0072  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x0075  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x0078  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x0080  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x0098  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x00c4  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x0131  */
    /* renamed from: e0 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m73527e0(@org.jetbrains.annotations.NotNull final sy.LodgingPriceInsight.Card r38, java.util.List<sy.LodgingPriceInsight.Content> r39, java.util.List<sy.LodgingPriceInsight.TnlField> r40, androidx.compose.runtime.InterfaceC3048a r41, final int r42, final int r43) throws android.content.res.Resources.NotFoundException {
        /*
            Method dump skipped, instructions count: 1126
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: eh2.C24774h0.m73527e0(sy.k8$a, java.util.List, java.util.List, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: f0 */
    public static final Unit m73529f0(String str, InterfaceC77038w semantics) {
        Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
        C77035t.m241632d0(semantics, str);
        return Unit.f159932a;
    }

    /* renamed from: g0 */
    public static final Unit m73531g0(InterfaceC53449i1 interfaceC53449i1) {
        interfaceC53449i1.setValue(Boolean.valueOf(!((Boolean) interfaceC53449i1.getValue()).booleanValue()));
        return Unit.f159932a;
    }

    /* renamed from: h0 */
    public static final Unit m73533h0(LodgingPriceInsight.Card card, List list, List list2, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) throws Resources.NotFoundException {
        m73527e0(card, list, list2, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* JADX WARN: Removed duplicated region for block: B:104:0x0164  */
    /* JADX WARN: Removed duplicated region for block: B:106:0x016c  */
    /* JADX WARN: Removed duplicated region for block: B:107:0x0173  */
    /* JADX WARN: Removed duplicated region for block: B:111:0x01a8  */
    /* JADX WARN: Removed duplicated region for block: B:116:0x01c6  */
    /* JADX WARN: Removed duplicated region for block: B:127:0x0214  */
    /* JADX WARN: Removed duplicated region for block: B:129:0x021c  */
    /* JADX WARN: Removed duplicated region for block: B:133:0x0243  */
    /* JADX WARN: Removed duplicated region for block: B:136:0x025b  */
    /* JADX WARN: Removed duplicated region for block: B:146:0x0285  */
    /* JADX WARN: Removed duplicated region for block: B:203:0x049d  */
    /* JADX WARN: Removed duplicated region for block: B:208:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:26:0x005a  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x005f  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0075  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x0078  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x0095  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x0098  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x00b9  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x00bc  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x00d2  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x00d5  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x00ee  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x00fc  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x00fe  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x0103  */
    /* JADX WARN: Removed duplicated region for block: B:94:0x0123  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x012a  */
    /* renamed from: i0 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m73535i0(@org.jetbrains.annotations.NotNull final sy.LodgingPriceInsight.PriceInsight r26, androidx.compose.p019ui.Modifier r27, kotlin.jvm.functions.Function0<kotlin.Unit> r28, final wb2.InterfaceC79132l r29, final vb2.InterfaceC77553f r30, @org.jetbrains.annotations.NotNull final zk2.InterfaceC87968d r31, @org.jetbrains.annotations.NotNull final kotlin.jvm.functions.Function1<? super xb2.AbstractC82429a, kotlin.Unit> r32, androidx.compose.runtime.InterfaceC3048a r33, final int r34, final int r35) {
        /*
            Method dump skipped, instructions count: 1201
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: eh2.C24774h0.m73535i0(sy.k8$e, androidx.compose.ui.Modifier, kotlin.jvm.functions.Function0, wb2.l, vb2.f, zk2.d, kotlin.jvm.functions.Function1, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: j0 */
    public static final Unit m73537j0(InterfaceC53449i1 interfaceC53449i1, InterfaceC74590v interfaceC74590v) {
        interfaceC53449i1.setValue(Boolean.TRUE);
        InterfaceC74590v.a.m234672f(interfaceC74590v, "price_insight_module.opened", null, null, null, 14, null);
        return Unit.f159932a;
    }

    /* renamed from: k0 */
    public static final Unit m73539k0(InterfaceC53449i1 interfaceC53449i1, InterfaceC74590v interfaceC74590v) {
        interfaceC53449i1.setValue(Boolean.FALSE);
        InterfaceC74590v.a.m234672f(interfaceC74590v, "price_insight_module.closed", null, null, null, 14, null);
        return Unit.f159932a;
    }

    /* renamed from: l0 */
    public static final Unit m73541l0(LodgingPriceInsight.PriceInsight priceInsight, Modifier modifier, Function0 function0, InterfaceC79132l interfaceC79132l, InterfaceC77553f interfaceC77553f, InterfaceC87968d interfaceC87968d, Function1 function1, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m73535i0(priceInsight, modifier, function0, interfaceC79132l, interfaceC77553f, interfaceC87968d, function1, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* renamed from: m0 */
    public static final Unit m73543m0() {
        return Unit.f159932a;
    }

    /* renamed from: u0 */
    public static final String m73559u0(@NotNull LodgingPriceInsight.PriceInsight priceInsight) {
        Object next;
        Intrinsics.checkNotNullParameter(priceInsight, "<this>");
        List<LodgingPriceInsight.TnlField> listM220636f = priceInsight.m220636f();
        if (listM220636f != null) {
            Iterator<T> it = listM220636f.iterator();
            while (true) {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
                if (Intrinsics.m123810e(((LodgingPriceInsight.TnlField) next).getKey(), "egtnl60467_cheap_total_price")) {
                    break;
                }
            }
            LodgingPriceInsight.TnlField tnlField = (LodgingPriceInsight.TnlField) next;
            if (tnlField != null) {
                return tnlField.getValue();
            }
        }
        return null;
    }

    @NotNull
    /* renamed from: v0 */
    public static final EnumC59868b m73561v0(vh1 vh1Var) {
        int i14 = vh1Var == null ? -1 : p.f88813a[vh1Var.ordinal()];
        return i14 != 1 ? i14 != 2 ? i14 != 3 ? EnumC59868b.f237984f : EnumC59868b.f237986h : EnumC59868b.f237985g : EnumC59868b.f237987i;
    }

    /* renamed from: w0 */
    public static final boolean m73563w0(InterfaceC3048a interfaceC3048a, int i14) {
        interfaceC3048a.mo12271u(-690193878);
        if (C3049b.m12463J()) {
            C3049b.m12472S(-690193878, i14, -1, "com.eg.shareduicomponents.lodging.propertydetails.rangeindicator.isContainersPriceAlertsEnabled (RangeIndicator.kt:952)");
        }
        boolean z14 = true;
        if (!C61719f.m192519d(EnumC78671a.f322508e1, true, interfaceC3048a, 54, 0) && !C61719f.m192516a(EnumC78671a.f322513f1, false, interfaceC3048a, 6, 1)) {
            z14 = false;
        }
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12262r();
        return z14;
    }

    /* renamed from: x0 */
    public static final boolean m73565x0(InterfaceC3048a interfaceC3048a, int i14) {
        interfaceC3048a.mo12271u(-1108428237);
        if (C3049b.m12463J()) {
            C3049b.m12472S(-1108428237, i14, -1, "com.eg.shareduicomponents.lodging.propertydetails.rangeindicator.isPriceAlertEnableForControl (RangeIndicator.kt:574)");
        }
        boolean z14 = false;
        if (m73569z0(interfaceC3048a, 0) && !m73483A0(interfaceC3048a, 0)) {
            z14 = true;
        }
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12262r();
        return z14;
    }

    /* renamed from: y0 */
    public static final boolean m73567y0(InterfaceC3048a interfaceC3048a, int i14) {
        interfaceC3048a.mo12271u(2024754974);
        if (C3049b.m12463J()) {
            C3049b.m12472S(2024754974, i14, -1, "com.eg.shareduicomponents.lodging.propertydetails.rangeindicator.isPriceAlertEnableForV2 (RangeIndicator.kt:579)");
        }
        boolean z14 = false;
        if (m73569z0(interfaceC3048a, 0) && m73483A0(interfaceC3048a, 0)) {
            z14 = true;
        }
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12262r();
        return z14;
    }

    /* renamed from: z0 */
    public static final boolean m73569z0(InterfaceC3048a interfaceC3048a, int i14) {
        interfaceC3048a.mo12271u(-871811940);
        if (C3049b.m12463J()) {
            C3049b.m12472S(-871811940, i14, -1, "com.eg.shareduicomponents.lodging.propertydetails.rangeindicator.isPriceAlertsEnabled (RangeIndicator.kt:948)");
        }
        boolean z14 = true;
        if (!C61719f.m192516a(EnumC78671a.f322503d1, true, interfaceC3048a, 54, 0) && !C61719f.m192516a(EnumC78671a.f322513f1, false, interfaceC3048a, 6, 1)) {
            z14 = false;
        }
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12262r();
        return z14;
    }
}
