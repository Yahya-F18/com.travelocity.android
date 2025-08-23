package h52;

import android.content.Context;
import android.content.res.Resources;
import android.view.ViewGroup;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import androidx.compose.foundation.layout.C2008g;
import androidx.compose.foundation.layout.C2036p;
import androidx.compose.foundation.layout.C2044s;
import androidx.compose.p019ui.C3093f;
import androidx.compose.p019ui.InterfaceC3070c;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.layout.InterfaceC3321k0;
import androidx.compose.p019ui.node.InterfaceC3377c;
import androidx.compose.p019ui.platform.C3519q2;
import androidx.compose.p019ui.viewinterop.C3593e;
import androidx.compose.p019ui.window.AndroidDialog_androidKt;
import androidx.compose.p019ui.window.C3632f;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import ge.EgdsTextWrapper;
import h52.C31388k0;
import ke.HttpURI;
import ke.UiLinkAction;
import kotlin.C20464f0;
import kotlin.C53447i;
import kotlin.C53451i3;
import kotlin.C53512x1;
import kotlin.C53513x2;
import kotlin.FullScreenDialogData;
import kotlin.InterfaceC53449i1;
import kotlin.InterfaceC53450i2;
import kotlin.InterfaceC53486r;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import p415lq.TextWrapper;
import p658v0.C76975c;
import p659v1.C77028m;
import p659v1.C77035t;
import p659v1.InterfaceC77038w;
import p723x0.C81225c;
import qq1.C62927i0;

/* compiled from: TextWrapper.kt */
@Metadata(m122959d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\u001a!\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u0002H\u0007¢\u0006\u0004\b\u0005\u0010\u0006\u001a\u0017\u0010\t\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\u0007H\u0003¢\u0006\u0004\b\t\u0010\n¨\u0006\u000b"}, m122960d2 = {"Landroidx/compose/ui/Modifier;", "modifier", "Llq/ci;", "data", "", "n", "(Landroidx/compose/ui/Modifier;Llq/ci;Landroidx/compose/runtime/a;II)V", "", "mUrl", "j", "(Ljava/lang/String;Landroidx/compose/runtime/a;I)V", "flights_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: h52.k0 */
/* loaded from: classes19.dex */
public final class C31388k0 {

    /* compiled from: TextWrapper.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: h52.k0$a */
    public static final class a implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ InterfaceC53449i1<Boolean> f117592d;

        /* renamed from: e */
        public final /* synthetic */ InterfaceC53449i1<String> f117593e;

        /* compiled from: TextWrapper.kt */
        @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
        /* renamed from: h52.k0$a$a, reason: collision with other inner class name */
        public static final class C89742a implements Function2<InterfaceC3048a, Integer, Unit> {

            /* renamed from: d */
            public final /* synthetic */ InterfaceC53449i1<String> f117594d;

            public C89742a(InterfaceC53449i1<String> interfaceC53449i1) {
                this.f117594d = interfaceC53449i1;
            }

            /* renamed from: a */
            public final void m93521a(InterfaceC3048a interfaceC3048a, int i14) {
                if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                    interfaceC3048a.mo12256p();
                    return;
                }
                if (C3049b.m12463J()) {
                    C3049b.m12472S(-273445624, i14, -1, "com.eg.shareduicomponents.flights.internal.flightsDetailsAndFares.TextWrapper.<anonymous>.<anonymous> (TextWrapper.kt:58)");
                }
                String value = this.f117594d.getValue();
                if (value == null) {
                    value = "";
                }
                C31388k0.m93506j(value, interfaceC3048a, 0);
                if (C3049b.m12463J()) {
                    C3049b.m12471R();
                }
            }

            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
                m93521a(interfaceC3048a, num.intValue());
                return Unit.f159932a;
            }
        }

        public a(InterfaceC53449i1<Boolean> interfaceC53449i1, InterfaceC53449i1<String> interfaceC53449i12) {
            this.f117592d = interfaceC53449i1;
            this.f117593e = interfaceC53449i12;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: h */
        public static final Unit m93519h(InterfaceC53449i1 interfaceC53449i1) {
            interfaceC53449i1.setValue(Boolean.FALSE);
            return Unit.f159932a;
        }

        /* renamed from: g */
        public final void m93520g(InterfaceC3048a interfaceC3048a, int i14) throws Resources.NotFoundException {
            if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(1732970264, i14, -1, "com.eg.shareduicomponents.flights.internal.flightsDetailsAndFares.TextWrapper.<anonymous> (TextWrapper.kt:55)");
            }
            interfaceC3048a.mo12271u(326732103);
            boolean zMo12268t = interfaceC3048a.mo12268t(this.f117592d);
            final InterfaceC53449i1<Boolean> interfaceC53449i1 = this.f117592d;
            Object objMo12199O = interfaceC3048a.mo12199O();
            if (zMo12268t || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new Function0() { // from class: h52.j0
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return C31388k0.a.m93519h(interfaceC53449i1);
                    }
                };
                interfaceC3048a.mo12187I(objMo12199O);
            }
            interfaceC3048a.mo12262r();
            C20464f0.m59693i(new FullScreenDialogData(null, null, null, null, null, (Function0) objMo12199O, C76975c.m241308e(-273445624, true, new C89742a(this.f117593e), interfaceC3048a, 54), 0, null, 415, null), interfaceC3048a, FullScreenDialogData.f70451j);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) throws Resources.NotFoundException {
            m93520g(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* renamed from: j */
    public static final void m93506j(final String str, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(1365390514);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12268t(str) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i15 & 3) == 2 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(1365390514, i15, -1, "com.eg.shareduicomponents.flights.internal.flightsDetailsAndFares.OpenOnClickWebView (TextWrapper.kt:67)");
            }
            Modifier modifierM15206a = C3519q2.m15206a(Modifier.INSTANCE, "WebViewOpen");
            interfaceC3048aMo12172C.mo12271u(1451780936);
            int i16 = i15 & 14;
            boolean z14 = i16 == 4;
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            if (z14 || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new Function1() { // from class: h52.g0
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return C31388k0.m93507k(str, (Context) obj);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            Function1 function1 = (Function1) objMo12199O;
            interfaceC3048aMo12172C.mo12262r();
            interfaceC3048aMo12172C.mo12271u(1451792829);
            boolean z15 = i16 == 4;
            Object objMo12199O2 = interfaceC3048aMo12172C.mo12199O();
            if (z15 || objMo12199O2 == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O2 = new Function1() { // from class: h52.h0
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return C31388k0.m93508l(str, (WebView) obj);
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
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: h52.i0
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C31388k0.m93509m(str, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: k */
    public static final WebView m93507k(String str, Context it) {
        Intrinsics.checkNotNullParameter(it, "it");
        WebView webView = new WebView(it);
        webView.getSettings().setJavaScriptEnabled(true);
        webView.setLayoutParams(new ViewGroup.LayoutParams(-1, -1));
        webView.setWebViewClient(new WebViewClient());
        webView.loadUrl(str);
        return webView;
    }

    /* renamed from: l */
    public static final Unit m93508l(String str, WebView it) {
        Intrinsics.checkNotNullParameter(it, "it");
        it.loadUrl(str);
        return Unit.f159932a;
    }

    /* renamed from: m */
    public static final Unit m93509m(String str, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m93506j(str, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: n */
    public static final void m93510n(Modifier modifier, @NotNull final TextWrapper data, InterfaceC3048a interfaceC3048a, final int i14, final int i15) {
        final Modifier modifier2;
        int i16;
        Intrinsics.checkNotNullParameter(data, "data");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(321345474);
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
            i16 |= interfaceC3048aMo12172C.mo12203Q(data) ? 32 : 16;
        }
        if ((i16 & 19) == 18 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            Modifier modifier3 = i17 != 0 ? Modifier.INSTANCE : modifier2;
            if (C3049b.m12463J()) {
                C3049b.m12472S(321345474, i16, -1, "com.eg.shareduicomponents.flights.internal.flightsDetailsAndFares.TextWrapper (TextWrapper.kt:27)");
            }
            Object[] objArr = new Object[0];
            interfaceC3048aMo12172C.mo12271u(1231593668);
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            InterfaceC3048a.Companion companion = InterfaceC3048a.INSTANCE;
            if (objMo12199O == companion.m12453a()) {
                objMo12199O = new Function0() { // from class: h52.a0
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return C31388k0.m93511o();
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            interfaceC3048aMo12172C.mo12262r();
            final InterfaceC53449i1 interfaceC53449i1 = (InterfaceC53449i1) C81225c.m256795d(objArr, null, null, (Function0) objMo12199O, interfaceC3048aMo12172C, 3072, 6);
            Object[] objArr2 = new Object[0];
            interfaceC3048aMo12172C.mo12271u(1231595788);
            Object objMo12199O2 = interfaceC3048aMo12172C.mo12199O();
            if (objMo12199O2 == companion.m12453a()) {
                objMo12199O2 = new Function0() { // from class: h52.b0
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return C31388k0.m93514r();
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O2);
            }
            interfaceC3048aMo12172C.mo12262r();
            final InterfaceC53449i1 interfaceC53449i12 = (InterfaceC53449i1) C81225c.m256795d(objArr2, null, null, (Function0) objMo12199O2, interfaceC3048aMo12172C, 3072, 6);
            Modifier modifierM15206a = C3519q2.m15206a(modifier3, "TextWrapper");
            interfaceC3048aMo12172C.mo12271u(1231600099);
            boolean zMo12203Q = interfaceC3048aMo12172C.mo12203Q(data);
            Object objMo12199O3 = interfaceC3048aMo12172C.mo12199O();
            if (zMo12203Q || objMo12199O3 == companion.m12453a()) {
                objMo12199O3 = new Function1() { // from class: h52.c0
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return C31388k0.m93515s(data, (InterfaceC77038w) obj);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O3);
            }
            interfaceC3048aMo12172C.mo12262r();
            Modifier modifierM241498f = C77028m.m241498f(modifierM15206a, false, (Function1) objMo12199O3, 1, null);
            InterfaceC3321k0 interfaceC3321k0M7539a = C2036p.m7539a(C2008g.f10113a.m7427h(), InterfaceC3070c.INSTANCE.m12808k(), interfaceC3048aMo12172C, 0);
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
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7539a, companion2.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, companion2.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b = companion2.m14358b();
            if (interfaceC3048aM167455a.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
                interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
                interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
            }
            C53451i3.m167457c(interfaceC3048aM167455a, modifierM12883f, companion2.m14362f());
            C2044s c2044s = C2044s.f10280a;
            EgdsTextWrapper egdsTextWrapper = data.getText().getEgdsTextWrapper();
            interfaceC3048aMo12172C.mo12271u(326712582);
            boolean zMo12268t = interfaceC3048aMo12172C.mo12268t(interfaceC53449i12) | interfaceC3048aMo12172C.mo12268t(interfaceC53449i1);
            Object objMo12199O4 = interfaceC3048aMo12172C.mo12199O();
            if (zMo12268t || objMo12199O4 == companion.m12453a()) {
                objMo12199O4 = new Function1() { // from class: h52.d0
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return C31388k0.m93516t(interfaceC53449i12, interfaceC53449i1, (UiLinkAction) obj);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O4);
            }
            interfaceC3048aMo12172C.mo12262r();
            Modifier modifier4 = modifier3;
            C62927i0.m195871c(null, egdsTextWrapper, null, null, (Function1) objMo12199O4, 0, 0, null, null, interfaceC3048aMo12172C, 0, 493);
            interfaceC3048aMo12172C = interfaceC3048aMo12172C;
            interfaceC3048aMo12172C.mo12244l();
            if (((Boolean) interfaceC53449i1.getValue()).booleanValue()) {
                CharSequence charSequence = (CharSequence) interfaceC53449i12.getValue();
                if (charSequence == null || StringsKt.m130339n0(charSequence)) {
                    interfaceC53449i1.setValue(Boolean.FALSE);
                } else {
                    interfaceC3048aMo12172C.mo12271u(1231617128);
                    boolean zMo12268t2 = interfaceC3048aMo12172C.mo12268t(interfaceC53449i1);
                    Object objMo12199O5 = interfaceC3048aMo12172C.mo12199O();
                    if (zMo12268t2 || objMo12199O5 == companion.m12453a()) {
                        objMo12199O5 = new Function0() { // from class: h52.e0
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return C31388k0.m93512p(interfaceC53449i1);
                            }
                        };
                        interfaceC3048aMo12172C.mo12187I(objMo12199O5);
                    }
                    interfaceC3048aMo12172C.mo12262r();
                    AndroidDialog_androidKt.m15483a((Function0) objMo12199O5, new C3632f(false, false, false, 3, (DefaultConstructorMarker) null), C76975c.m241308e(1732970264, true, new a(interfaceC53449i1, interfaceC53449i12), interfaceC3048aMo12172C, 54), interfaceC3048aMo12172C, 432, 0);
                    interfaceC3048aMo12172C = interfaceC3048aMo12172C;
                }
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
            modifier2 = modifier4;
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: h52.f0
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C31388k0.m93513q(modifier2, data, i14, i15, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: o */
    public static final InterfaceC53449i1 m93511o() {
        return C53513x2.m167685f(Boolean.FALSE, null, 2, null);
    }

    /* renamed from: p */
    public static final Unit m93512p(InterfaceC53449i1 interfaceC53449i1) {
        interfaceC53449i1.setValue(Boolean.FALSE);
        return Unit.f159932a;
    }

    /* renamed from: q */
    public static final Unit m93513q(Modifier modifier, TextWrapper textWrapper, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m93510n(modifier, textWrapper, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* renamed from: r */
    public static final InterfaceC53449i1 m93514r() {
        return C53513x2.m167685f(null, null, 2, null);
    }

    /* renamed from: s */
    public static final Unit m93515s(TextWrapper textWrapper, InterfaceC77038w semantics) {
        Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
        String accessibilityMessage = textWrapper.getAccessibilityMessage();
        if (accessibilityMessage == null) {
            accessibilityMessage = "";
        }
        C77035t.m241632d0(semantics, accessibilityMessage);
        return Unit.f159932a;
    }

    /* renamed from: t */
    public static final Unit m93516t(InterfaceC53449i1 interfaceC53449i1, InterfaceC53449i1 interfaceC53449i12, UiLinkAction it) {
        Intrinsics.checkNotNullParameter(it, "it");
        HttpURI httpURI = it.getResource().getUri().getHttpURI();
        interfaceC53449i1.setValue(httpURI != null ? httpURI.getValue() : null);
        interfaceC53449i12.setValue(Boolean.TRUE);
        return Unit.f159932a;
    }
}
