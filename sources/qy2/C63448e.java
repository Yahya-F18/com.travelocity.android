package qy2;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.res.Resources;
import android.view.ViewGroup;
import android.webkit.WebView;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.C2024l;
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
import com.expediagroup.egds.components.core.composables.C18422e0;
import fz2.C28639s;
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
import org.jetbrains.annotations.NotNull;
import p658v0.C76975c;
import sb3.AbstractC68185j;

/* compiled from: VacWebView.kt */
@Metadata(m122959d1 = {"\u0000 \n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a/\u0010\u0007\u001a\u00020\u00052\u0006\u0010\u0001\u001a\u00020\u00002\b\u0010\u0003\u001a\u0004\u0018\u00010\u00022\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004H\u0007¢\u0006\u0004\b\u0007\u0010\b\u001a3\u0010\u000b\u001a\u00020\u00052\u0006\u0010\u0003\u001a\u00020\u00022\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00020\t2\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004H\u0003¢\u0006\u0004\b\u000b\u0010\f¨\u0006\r"}, m122960d2 = {"", "showWebView", "", "data", "Lkotlin/Function0;", "", "onDismiss", "i", "(ZLjava/lang/String;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/a;I)V", "Ln0/i1;", "titleState", "e", "(Ljava/lang/String;Ln0/i1;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/a;I)V", "virtual-agent_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: qy2.e */
/* loaded from: classes2.dex */
public final class C63448e {

    /* compiled from: VacWebView.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: qy2.e$a */
    public static final class a implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ InterfaceC53449i1<String> f253161d;

        /* renamed from: e */
        public final /* synthetic */ Function0<Unit> f253162e;

        /* renamed from: f */
        public final /* synthetic */ String f253163f;

        /* compiled from: VacWebView.kt */
        @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
        /* renamed from: qy2.e$a$a, reason: collision with other inner class name */
        public static final class C90094a implements Function2<InterfaceC3048a, Integer, Unit> {

            /* renamed from: d */
            public final /* synthetic */ String f253164d;

            /* renamed from: e */
            public final /* synthetic */ InterfaceC53449i1<String> f253165e;

            /* renamed from: f */
            public final /* synthetic */ Function0<Unit> f253166f;

            public C90094a(String str, InterfaceC53449i1<String> interfaceC53449i1, Function0<Unit> function0) {
                this.f253164d = str;
                this.f253165e = interfaceC53449i1;
                this.f253166f = function0;
            }

            /* renamed from: a */
            public final void m197565a(InterfaceC3048a interfaceC3048a, int i14) {
                if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                    interfaceC3048a.mo12256p();
                    return;
                }
                if (C3049b.m12463J()) {
                    C3049b.m12472S(1786328768, i14, -1, "com.eg.shareduicomponents.virtualAgent.chatbot.ui.dynamiccard.webview.VacWebView.<anonymous>.<anonymous> (VacWebView.kt:42)");
                }
                C63448e.m197557e(this.f253164d, this.f253165e, this.f253166f, interfaceC3048a, 48);
                if (C3049b.m12463J()) {
                    C3049b.m12471R();
                }
            }

            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
                m197565a(interfaceC3048a, num.intValue());
                return Unit.f159932a;
            }
        }

        public a(InterfaceC53449i1<String> interfaceC53449i1, Function0<Unit> function0, String str) {
            this.f253161d = interfaceC53449i1;
            this.f253162e = function0;
            this.f253163f = str;
        }

        /* renamed from: a */
        public final void m197564a(InterfaceC3048a interfaceC3048a, int i14) throws Resources.NotFoundException {
            if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1161300784, i14, -1, "com.eg.shareduicomponents.virtualAgent.chatbot.ui.dynamiccard.webview.VacWebView.<anonymous> (VacWebView.kt:37)");
            }
            String value = this.f253161d.getValue().length() > 0 ? this.f253161d.getValue() : null;
            Function0<Unit> function0 = this.f253162e;
            C20464f0.m59693i(new FullScreenDialogData(value, null, null, null, null, function0, C76975c.m241308e(1786328768, true, new C90094a(this.f253163f, this.f253161d, function0), interfaceC3048a, 54), 0, null, 414, null), interfaceC3048a, FullScreenDialogData.f70451j);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) throws Resources.NotFoundException {
            m197564a(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    @SuppressLint({"SetJavaScriptEnabled"})
    /* renamed from: e */
    public static final void m197557e(final String str, final InterfaceC53449i1<String> interfaceC53449i1, final Function0<Unit> function0, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-1663212154);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12268t(str) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12268t(interfaceC53449i1) ? 32 : 16;
        }
        if ((i14 & 384) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(function0) ? 256 : 128;
        }
        if ((i15 & 147) == 146 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1663212154, i15, -1, "com.eg.shareduicomponents.virtualAgent.chatbot.ui.dynamiccard.webview.AndroidWebView (VacWebView.kt:63)");
            }
            final String strM85307c = new C28639s().m85307c(str);
            final boolean z14 = strM85307c != null;
            interfaceC3048aMo12172C.mo12271u(1754076390);
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            InterfaceC3048a.Companion companion = InterfaceC3048a.INSTANCE;
            if (objMo12199O == companion.m12453a()) {
                objMo12199O = C53513x2.m167685f(Boolean.TRUE, null, 2, null);
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            final InterfaceC53449i1 interfaceC53449i12 = (InterfaceC53449i1) objMo12199O;
            interfaceC3048aMo12172C.mo12262r();
            Modifier.Companion companion2 = Modifier.INSTANCE;
            InterfaceC3070c.Companion companion3 = InterfaceC3070c.INSTANCE;
            InterfaceC3321k0 interfaceC3321k0M7207h = BoxKt.m7207h(companion3.m12812o(), false);
            int iM167445a = C53447i.m167445a(interfaceC3048aMo12172C, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048aMo12172C.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048aMo12172C, companion2);
            InterfaceC3377c.Companion companion4 = InterfaceC3377c.INSTANCE;
            Function0<InterfaceC3377c> function0M14357a = companion4.m14357a();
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
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7207h, companion4.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, companion4.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b = companion4.m14358b();
            if (interfaceC3048aM167455a.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
                interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
                interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
            }
            C53451i3.m167457c(interfaceC3048aM167455a, modifierM12883f, companion4.m14362f());
            C2024l c2024l = C2024l.f10204a;
            Modifier modifierM15206a = C3519q2.m15206a(companion2, "WebViewOpen");
            interfaceC3048aMo12172C.mo12271u(1655851823);
            boolean z15 = ((i15 & 112) == 32) | ((i15 & 896) == 256);
            Object objMo12199O2 = interfaceC3048aMo12172C.mo12199O();
            if (z15 || objMo12199O2 == companion.m12453a()) {
                objMo12199O2 = new Function1() { // from class: qy2.b
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return C63448e.m197558f(interfaceC53449i12, interfaceC53449i1, function0, (Context) obj);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O2);
            }
            Function1 function1 = (Function1) objMo12199O2;
            interfaceC3048aMo12172C.mo12262r();
            interfaceC3048aMo12172C.mo12271u(1655870128);
            boolean zMo12274v = interfaceC3048aMo12172C.mo12274v(z14) | interfaceC3048aMo12172C.mo12268t(strM85307c) | ((i15 & 14) == 4);
            Object objMo12199O3 = interfaceC3048aMo12172C.mo12199O();
            if (zMo12274v || objMo12199O3 == companion.m12453a()) {
                objMo12199O3 = new Function1() { // from class: qy2.c
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return C63448e.m197559g(z14, strM85307c, str, (WebView) obj);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O3);
            }
            interfaceC3048aMo12172C.mo12262r();
            C3593e.m15452a(function1, modifierM15206a, (Function1) objMo12199O3, interfaceC3048aMo12172C, 48, 0);
            interfaceC3048aMo12172C.mo12271u(1655882214);
            if (((Boolean) interfaceC53449i12.getValue()).booleanValue()) {
                C18422e0.m45866b(AbstractC68185j.b.f272771i, c2024l.mo7508d(companion2, companion3.m12802e()), null, interfaceC3048aMo12172C, AbstractC68185j.b.f272776n, 4);
            }
            interfaceC3048aMo12172C.mo12262r();
            interfaceC3048aMo12172C.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: qy2.d
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C63448e.m197560h(str, interfaceC53449i1, function0, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: f */
    public static final WebView m197558f(InterfaceC53449i1 interfaceC53449i1, InterfaceC53449i1 interfaceC53449i12, Function0 function0, Context it) {
        Intrinsics.checkNotNullParameter(it, "it");
        WebView webView = new WebView(it);
        webView.getSettings().setJavaScriptEnabled(true);
        webView.getSettings().setDomStorageEnabled(true);
        webView.setLayoutParams(new ViewGroup.LayoutParams(-1, -1));
        webView.setWebViewClient(new C63449f(interfaceC53449i1));
        webView.addJavascriptInterface(new C63450g(interfaceC53449i12, function0), "webViewCardsPresenter");
        return webView;
    }

    /* renamed from: g */
    public static final Unit m197559g(boolean z14, String str, String str2, WebView it) {
        Intrinsics.checkNotNullParameter(it, "it");
        if (z14 && str != null && str.length() > 0) {
            it.loadUrl(str);
        } else if (!z14 && str2.length() > 0) {
            it.loadDataWithBaseURL(null, str2, "text/html", "UTF-8", null);
        }
        return Unit.f159932a;
    }

    /* renamed from: h */
    public static final Unit m197560h(String str, InterfaceC53449i1 interfaceC53449i1, Function0 function0, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m197557e(str, interfaceC53449i1, function0, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: i */
    public static final void m197561i(final boolean z14, final String str, @NotNull Function0<Unit> onDismiss, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        final Function0<Unit> function0;
        Intrinsics.checkNotNullParameter(onDismiss, "onDismiss");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(1706792094);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12274v(z14) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12268t(str) ? 32 : 16;
        }
        if ((i14 & 384) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(onDismiss) ? 256 : 128;
        }
        if ((i15 & 147) == 146 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            function0 = onDismiss;
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(1706792094, i15, -1, "com.eg.shareduicomponents.virtualAgent.chatbot.ui.dynamiccard.webview.VacWebView (VacWebView.kt:28)");
            }
            interfaceC3048aMo12172C.mo12271u(1617067291);
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            if (objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = C53513x2.m167685f("", null, 2, null);
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            InterfaceC53449i1 interfaceC53449i1 = (InterfaceC53449i1) objMo12199O;
            interfaceC3048aMo12172C.mo12262r();
            if (!z14 || str == null) {
                function0 = onDismiss;
            } else {
                function0 = onDismiss;
                AndroidDialog_androidKt.m15483a(function0, new C3632f(false, false, false, 3, (DefaultConstructorMarker) null), C76975c.m241308e(-1161300784, true, new a(interfaceC53449i1, onDismiss, str), interfaceC3048aMo12172C, 54), interfaceC3048aMo12172C, ((i15 >> 6) & 14) | 432, 0);
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: qy2.a
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C63448e.m197562j(z14, str, function0, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: j */
    public static final Unit m197562j(boolean z14, String str, Function0 function0, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m197561i(z14, str, function0, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }
}
