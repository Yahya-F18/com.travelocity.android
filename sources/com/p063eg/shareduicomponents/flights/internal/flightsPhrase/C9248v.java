package com.p063eg.shareduicomponents.flights.internal.flightsPhrase;

import android.content.Context;
import android.content.res.Resources;
import android.view.ViewGroup;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.platform.C3519q2;
import androidx.compose.p019ui.viewinterop.C3593e;
import androidx.compose.p019ui.window.AndroidDialog_androidKt;
import androidx.compose.p019ui.window.C3632f;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.expediagroup.egds.components.core.composables.C18409b0;
import com.expediagroup.p150ui.platform.mojo.protocol.model.TextNodeElement;
import com.p063eg.shareduicomponents.flights.internal.flightsPhrase.C9248v;
import d52.C21272c;
import du3.C23268a;
import kotlin.C20464f0;
import kotlin.C53512x1;
import kotlin.C53513x2;
import kotlin.C90423g0;
import kotlin.FullScreenDialogData;
import kotlin.InterfaceC53449i1;
import kotlin.InterfaceC53450i2;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import p658v0.C76975c;
import p659v1.C77028m;
import p659v1.C77035t;
import p659v1.InterfaceC77038w;
import p714wr.FlightsPhraseLinkNode;
import qr1.C62963h;
import rz2.C66903q;
import tc3.AbstractC72106j;
import tc3.EnumC72105i;
import tz2.InterfaceC74590v;
import tz2.InterfaceC74591w;
import xv3.InterfaceC84103o0;

/* compiled from: FlightsPhraseLinkNode.kt */
@Metadata(m122959d1 = {"\u0000\"\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a'\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0007\u0010\b\u001a\u0017\u0010\n\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\u0000H\u0003¢\u0006\u0004\b\n\u0010\u000b\u001a'\u0010\r\u001a\u00020\f2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\u0003¢\u0006\u0004\b\r\u0010\u000e¨\u0006\u000f"}, m122960d2 = {"", TextNodeElement.JSON_PROPERTY_TEXT, "Lwr/bc;", "data", "", "isLast", "", "h", "(Ljava/lang/String;Lwr/bc;ZLandroidx/compose/runtime/a;I)V", "mUrl", "m", "(Ljava/lang/String;Landroidx/compose/runtime/a;I)V", "Ltc3/j;", "r", "(ZLwr/bc;Ljava/lang/String;Landroidx/compose/runtime/a;I)Ltc3/j;", "flights_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: com.eg.shareduicomponents.flights.internal.flightsPhrase.v */
/* loaded from: classes19.dex */
public final class C9248v {

    /* compiled from: FlightsPhraseLinkNode.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.flights.internal.flightsPhrase.FlightsPhraseLinkNodeKt$FlightsPhraseLinkNode$1$1", m123675f = "FlightsPhraseLinkNode.kt", m123676l = {}, m123677m = "invokeSuspend")
    /* renamed from: com.eg.shareduicomponents.flights.internal.flightsPhrase.v$a */
    public static final class a extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f45431d;

        /* renamed from: e */
        public final /* synthetic */ InterfaceC74590v f45432e;

        /* renamed from: f */
        public final /* synthetic */ FlightsPhraseLinkNode f45433f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(InterfaceC74590v interfaceC74590v, FlightsPhraseLinkNode flightsPhraseLinkNode, Continuation<? super a> continuation) {
            super(2, continuation);
            this.f45432e = interfaceC74590v;
            this.f45433f = flightsPhraseLinkNode;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new a(this.f45432e, this.f45433f, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            C23268a.m68194g();
            if (this.f45431d != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m122984b(obj);
            InterfaceC74590v interfaceC74590v = this.f45432e;
            FlightsPhraseLinkNode.DisplayAnalytics displayAnalytics = this.f45433f.getDisplayAnalytics();
            C21272c.m62466e(interfaceC74590v, displayAnalytics != null ? displayAnalytics.getFlightsAnalytics() : null);
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((a) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: FlightsPhraseLinkNode.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: com.eg.shareduicomponents.flights.internal.flightsPhrase.v$b */
    public static final class b implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ InterfaceC53449i1<Boolean> f45434d;

        /* renamed from: e */
        public final /* synthetic */ FlightsPhraseLinkNode f45435e;

        /* compiled from: FlightsPhraseLinkNode.kt */
        @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
        /* renamed from: com.eg.shareduicomponents.flights.internal.flightsPhrase.v$b$a */
        public static final class a implements Function2<InterfaceC3048a, Integer, Unit> {

            /* renamed from: d */
            public final /* synthetic */ FlightsPhraseLinkNode f45436d;

            public a(FlightsPhraseLinkNode flightsPhraseLinkNode) {
                this.f45436d = flightsPhraseLinkNode;
            }

            /* renamed from: a */
            public final void m36321a(InterfaceC3048a interfaceC3048a, int i14) {
                if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                    interfaceC3048a.mo12256p();
                    return;
                }
                if (C3049b.m12463J()) {
                    C3049b.m12472S(-1742426993, i14, -1, "com.eg.shareduicomponents.flights.internal.flightsPhrase.FlightsPhraseLinkNode.<anonymous>.<anonymous> (FlightsPhraseLinkNode.kt:60)");
                }
                C9248v.m36312m(this.f45436d.getLink(), interfaceC3048a, 0);
                if (C3049b.m12463J()) {
                    C3049b.m12471R();
                }
            }

            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
                m36321a(interfaceC3048a, num.intValue());
                return Unit.f159932a;
            }
        }

        public b(InterfaceC53449i1<Boolean> interfaceC53449i1, FlightsPhraseLinkNode flightsPhraseLinkNode) {
            this.f45434d = interfaceC53449i1;
            this.f45435e = flightsPhraseLinkNode;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: h */
        public static final Unit m36319h(InterfaceC53449i1 interfaceC53449i1) {
            interfaceC53449i1.setValue(Boolean.FALSE);
            return Unit.f159932a;
        }

        /* renamed from: g */
        public final void m36320g(InterfaceC3048a interfaceC3048a, int i14) throws Resources.NotFoundException {
            if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(-848013185, i14, -1, "com.eg.shareduicomponents.flights.internal.flightsPhrase.FlightsPhraseLinkNode.<anonymous> (FlightsPhraseLinkNode.kt:57)");
            }
            interfaceC3048a.mo12271u(-1427340868);
            final InterfaceC53449i1<Boolean> interfaceC53449i1 = this.f45434d;
            Object objMo12199O = interfaceC3048a.mo12199O();
            if (objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new Function0() { // from class: com.eg.shareduicomponents.flights.internal.flightsPhrase.w
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return C9248v.b.m36319h(interfaceC53449i1);
                    }
                };
                interfaceC3048a.mo12187I(objMo12199O);
            }
            interfaceC3048a.mo12262r();
            C20464f0.m59693i(new FullScreenDialogData(null, null, null, null, null, (Function0) objMo12199O, C76975c.m241308e(-1742426993, true, new a(this.f45435e), interfaceC3048a, 54), 0, null, 415, null), interfaceC3048a, FullScreenDialogData.f70451j);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) throws Resources.NotFoundException {
            m36320g(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* renamed from: h */
    public static final void m36307h(@NotNull final String text, @NotNull final FlightsPhraseLinkNode data, final boolean z14, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        InterfaceC3048a interfaceC3048a2;
        Intrinsics.checkNotNullParameter(text, "text");
        Intrinsics.checkNotNullParameter(data, "data");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-689552015);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12268t(text) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(data) ? 32 : 16;
        }
        if ((i14 & 384) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12274v(z14) ? 256 : 128;
        }
        if ((i15 & 147) == 146 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            interfaceC3048a2 = interfaceC3048aMo12172C;
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-689552015, i15, -1, "com.eg.shareduicomponents.flights.internal.flightsPhrase.FlightsPhraseLinkNode (FlightsPhraseLinkNode.kt:33)");
            }
            Object objMo12231e = interfaceC3048aMo12172C.mo12231e(C66903q.m209722U());
            if (objMo12231e == null) {
                throw new IllegalArgumentException("Required value was null.");
            }
            final InterfaceC74590v tracking = ((InterfaceC74591w) objMo12231e).getTracking();
            interfaceC3048aMo12172C.mo12271u(-749266654);
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            InterfaceC3048a.Companion companion = InterfaceC3048a.INSTANCE;
            if (objMo12199O == companion.m12453a()) {
                objMo12199O = C53513x2.m167685f(Boolean.FALSE, null, 2, null);
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            final InterfaceC53449i1 interfaceC53449i1 = (InterfaceC53449i1) objMo12199O;
            interfaceC3048aMo12172C.mo12262r();
            Boolean bool = Boolean.TRUE;
            interfaceC3048aMo12172C.mo12271u(-749264697);
            boolean zMo12203Q = interfaceC3048aMo12172C.mo12203Q(tracking) | interfaceC3048aMo12172C.mo12203Q(data);
            Object objMo12199O2 = interfaceC3048aMo12172C.mo12199O();
            if (zMo12203Q || objMo12199O2 == companion.m12453a()) {
                objMo12199O2 = new a(tracking, data, null);
                interfaceC3048aMo12172C.mo12187I(objMo12199O2);
            }
            interfaceC3048aMo12172C.mo12262r();
            C90423g0.m167427g(bool, (Function2) objMo12199O2, interfaceC3048aMo12172C, 6);
            Modifier modifierM15206a = C3519q2.m15206a(Modifier.INSTANCE, "PhraseLink");
            interfaceC3048aMo12172C.mo12271u(-749259206);
            boolean zMo12203Q2 = interfaceC3048aMo12172C.mo12203Q(data);
            Object objMo12199O3 = interfaceC3048aMo12172C.mo12199O();
            if (zMo12203Q2 || objMo12199O3 == companion.m12453a()) {
                objMo12199O3 = new Function1() { // from class: com.eg.shareduicomponents.flights.internal.flightsPhrase.r
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return C9248v.m36308i(data, (InterfaceC77038w) obj);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O3);
            }
            interfaceC3048aMo12172C.mo12262r();
            Modifier modifierM241498f = C77028m.m241498f(modifierM15206a, false, (Function1) objMo12199O3, 1, null);
            AbstractC72106j abstractC72106jM36317r = m36317r(z14, data, text, interfaceC3048aMo12172C, ((i15 << 6) & 896) | ((i15 >> 6) & 14) | (i15 & 112));
            interfaceC3048aMo12172C.mo12271u(-749254612);
            boolean zMo12203Q3 = interfaceC3048aMo12172C.mo12203Q(tracking) | interfaceC3048aMo12172C.mo12203Q(data);
            Object objMo12199O4 = interfaceC3048aMo12172C.mo12199O();
            if (zMo12203Q3 || objMo12199O4 == companion.m12453a()) {
                objMo12199O4 = new Function0() { // from class: com.eg.shareduicomponents.flights.internal.flightsPhrase.s
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return C9248v.m36309j(tracking, data, interfaceC53449i1);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O4);
            }
            interfaceC3048aMo12172C.mo12262r();
            interfaceC3048a2 = interfaceC3048aMo12172C;
            C18409b0.m45711a(abstractC72106jM36317r, modifierM241498f, (Function0) objMo12199O4, false, interfaceC3048a2, AbstractC72106j.f289082j, 8);
            if (((Boolean) interfaceC53449i1.getValue()).booleanValue()) {
                interfaceC3048a2.mo12271u(-749248547);
                Object objMo12199O5 = interfaceC3048a2.mo12199O();
                if (objMo12199O5 == companion.m12453a()) {
                    objMo12199O5 = new Function0() { // from class: com.eg.shareduicomponents.flights.internal.flightsPhrase.t
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return C9248v.m36310k(interfaceC53449i1);
                        }
                    };
                    interfaceC3048a2.mo12187I(objMo12199O5);
                }
                interfaceC3048a2.mo12262r();
                AndroidDialog_androidKt.m15483a((Function0) objMo12199O5, new C3632f(false, false, false, 3, (DefaultConstructorMarker) null), C76975c.m241308e(-848013185, true, new b(interfaceC53449i1, data), interfaceC3048a2, 54), interfaceC3048a2, 438, 0);
                interfaceC3048a2 = interfaceC3048a2;
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048a2.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: com.eg.shareduicomponents.flights.internal.flightsPhrase.u
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C9248v.m36311l(text, data, z14, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: i */
    public static final Unit m36308i(FlightsPhraseLinkNode flightsPhraseLinkNode, InterfaceC77038w semantics) {
        Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
        String accessibility = flightsPhraseLinkNode.getAccessibility();
        if (accessibility == null) {
            accessibility = "";
        }
        C77035t.m241632d0(semantics, accessibility);
        return Unit.f159932a;
    }

    /* renamed from: j */
    public static final Unit m36309j(InterfaceC74590v interfaceC74590v, FlightsPhraseLinkNode flightsPhraseLinkNode, InterfaceC53449i1 interfaceC53449i1) {
        C21272c.m62466e(interfaceC74590v, flightsPhraseLinkNode.getAnalytics().getFlightsAnalytics());
        interfaceC53449i1.setValue(Boolean.TRUE);
        return Unit.f159932a;
    }

    /* renamed from: k */
    public static final Unit m36310k(InterfaceC53449i1 interfaceC53449i1) {
        interfaceC53449i1.setValue(Boolean.FALSE);
        return Unit.f159932a;
    }

    /* renamed from: l */
    public static final Unit m36311l(String str, FlightsPhraseLinkNode flightsPhraseLinkNode, boolean z14, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m36307h(str, flightsPhraseLinkNode, z14, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: m */
    public static final void m36312m(final String str, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(363136875);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12268t(str) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i15 & 3) == 2 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(363136875, i15, -1, "com.eg.shareduicomponents.flights.internal.flightsPhrase.OpenOnClickWebView (FlightsPhraseLinkNode.kt:68)");
            }
            Modifier modifierM15206a = C3519q2.m15206a(Modifier.INSTANCE, "WebViewOpen");
            interfaceC3048aMo12172C.mo12271u(908081491);
            int i16 = i15 & 14;
            boolean z14 = i16 == 4;
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            if (z14 || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new Function1() { // from class: com.eg.shareduicomponents.flights.internal.flightsPhrase.o
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return C9248v.m36313n(str, (Context) obj);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            Function1 function1 = (Function1) objMo12199O;
            interfaceC3048aMo12172C.mo12262r();
            interfaceC3048aMo12172C.mo12271u(908091834);
            boolean z15 = i16 == 4;
            Object objMo12199O2 = interfaceC3048aMo12172C.mo12199O();
            if (z15 || objMo12199O2 == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O2 = new Function1() { // from class: com.eg.shareduicomponents.flights.internal.flightsPhrase.p
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return C9248v.m36314o(str, (WebView) obj);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O2);
            }
            interfaceC3048aMo12172C.mo12262r();
            C3593e.m15452a(function1, modifierM15206a, (Function1) objMo12199O2, interfaceC3048aMo12172C, 48, 0);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: com.eg.shareduicomponents.flights.internal.flightsPhrase.q
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C9248v.m36315p(str, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: n */
    public static final WebView m36313n(String str, Context it) {
        Intrinsics.checkNotNullParameter(it, "it");
        WebView webView = new WebView(it);
        webView.setLayoutParams(new ViewGroup.LayoutParams(-1, -1));
        webView.setWebViewClient(new WebViewClient());
        webView.loadUrl(str);
        return webView;
    }

    /* renamed from: o */
    public static final Unit m36314o(String str, WebView it) {
        Intrinsics.checkNotNullParameter(it, "it");
        it.loadUrl(str);
        return Unit.f159932a;
    }

    /* renamed from: p */
    public static final Unit m36315p(String str, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m36312m(str, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: r */
    public static final AbstractC72106j m36317r(boolean z14, FlightsPhraseLinkNode flightsPhraseLinkNode, String str, InterfaceC3048a interfaceC3048a, int i14) {
        AbstractC72106j cVar;
        interfaceC3048a.mo12271u(398476416);
        if (C3049b.m12463J()) {
            C3049b.m12472S(398476416, i14, -1, "com.eg.shareduicomponents.flights.internal.flightsPhrase.flightsPhraseLinkNodeStyle (FlightsPhraseLinkNode.kt:87)");
        }
        String icon = flightsPhraseLinkNode.getIcon();
        interfaceC3048a.mo12271u(-967268833);
        Integer numM195972m = icon == null ? null : C62963h.m195972m(icon, null, interfaceC3048a, 0, 1);
        interfaceC3048a.mo12262r();
        if (numM195972m == null || !z14) {
            cVar = new AbstractC72106j.c(str, EnumC72105i.f289076g, false, false, 0.0f, 0, null, 124, null);
        } else {
            EnumC72105i enumC72105i = EnumC72105i.f289076g;
            String icon2 = flightsPhraseLinkNode.getIcon();
            Intrinsics.m123812g(icon2);
            Integer numM195972m2 = C62963h.m195972m(icon2, null, interfaceC3048a, 0, 1);
            Intrinsics.m123812g(numM195972m2);
            cVar = new AbstractC72106j.d(str, enumC72105i, false, false, numM195972m2.intValue(), null, 44, null);
        }
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12262r();
        return cVar;
    }
}
