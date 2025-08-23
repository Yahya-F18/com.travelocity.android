package m12;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.res.Resources;
import android.view.ViewGroup;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import androidx.compose.p019ui.viewinterop.C3593e;
import androidx.compose.p019ui.window.AndroidDialog_androidKt;
import androidx.compose.p019ui.window.C3632f;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import db3.C21575f;
import db3.C21585p;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.Map;
import ke.ClientSideAnalytics;
import kotlin.C20464f0;
import kotlin.C38614f;
import kotlin.C53482q;
import kotlin.C53504v1;
import kotlin.C53512x1;
import kotlin.C53513x2;
import kotlin.FullScreenDialogData;
import kotlin.InterfaceC53449i1;
import kotlin.InterfaceC53450i2;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.C41405k;
import kotlin.text.StringsKt;
import m12.C45928f;
import o12.InlineContent;
import o12.SpannableText;
import org.jetbrains.annotations.NotNull;
import p658v0.C76975c;
import rz2.C66903q;
import tc3.EGDSInlineLinkModel;
import tc3.EGDSInlineLinks;
import tz2.C74592x;
import tz2.InterfaceC74590v;
import tz2.InterfaceC74591w;

/* compiled from: CommonComponents.kt */
@Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\u001a\u0017\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\u0001¢\u0006\u0004\b\u0003\u0010\u0004\u001a-\u0010\f\u001a\u00020\u00062\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\nH\u0001¢\u0006\u0004\b\f\u0010\r\u001a\u0017\u0010\u000e\u001a\u00020\u00062\u0006\u0010\u000b\u001a\u00020\nH\u0003¢\u0006\u0004\b\u000e\u0010\u000f¨\u0006\u0010"}, m122960d2 = {"Lo12/b;", "spannableText", "Ltc3/b;", "m", "(Lo12/b;Landroidx/compose/runtime/a;I)Ltc3/b;", "Lkotlin/Function0;", "", "onDismiss", "", "showWebView", "", "url", "j", "(Lkotlin/jvm/functions/Function0;ZLjava/lang/String;Landroidx/compose/runtime/a;I)V", PhoneLaunchActivity.TAG, "(Ljava/lang/String;Landroidx/compose/runtime/a;I)V", "engagement_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: m12.f */
/* loaded from: classes19.dex */
public final class C45928f {

    /* compiled from: CommonComponents.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: m12.f$a */
    public static final class a implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ Function0<Unit> f184452d;

        /* renamed from: e */
        public final /* synthetic */ String f184453e;

        /* compiled from: CommonComponents.kt */
        @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
        /* renamed from: m12.f$a$a, reason: collision with other inner class name */
        public static final class C89951a implements Function2<InterfaceC3048a, Integer, Unit> {

            /* renamed from: d */
            public final /* synthetic */ String f184454d;

            public C89951a(String str) {
                this.f184454d = str;
            }

            /* renamed from: a */
            public final void m144649a(InterfaceC3048a interfaceC3048a, int i14) {
                if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                    interfaceC3048a.mo12256p();
                    return;
                }
                if (C3049b.m12463J()) {
                    C3049b.m12472S(54385138, i14, -1, "com.eg.shareduicomponents.engagement.sweepstakes.components.SweepstakesWebViewDialog.<anonymous>.<anonymous> (CommonComponents.kt:84)");
                }
                C45928f.m144639f(this.f184454d, interfaceC3048a, 0);
                if (C3049b.m12463J()) {
                    C3049b.m12471R();
                }
            }

            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
                m144649a(interfaceC3048a, num.intValue());
                return Unit.f159932a;
            }
        }

        public a(Function0<Unit> function0, String str) {
            this.f184452d = function0;
            this.f184453e = str;
        }

        /* renamed from: a */
        public final void m144648a(InterfaceC3048a interfaceC3048a, int i14) throws Resources.NotFoundException {
            if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(-721271806, i14, -1, "com.eg.shareduicomponents.engagement.sweepstakes.components.SweepstakesWebViewDialog.<anonymous> (CommonComponents.kt:80)");
            }
            C20464f0.m59693i(new FullScreenDialogData(null, null, null, null, null, this.f184452d, C76975c.m241308e(54385138, true, new C89951a(this.f184453e), interfaceC3048a, 54), 0, null, 415, null), interfaceC3048a, FullScreenDialogData.f70451j);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) throws Resources.NotFoundException {
            m144648a(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* compiled from: CommonComponents.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: m12.f$b */
    public static final class b implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ InterfaceC53449i1<Pair<Boolean, String>> f184455d;

        public b(InterfaceC53449i1<Pair<Boolean, String>> interfaceC53449i1) {
            this.f184455d = interfaceC53449i1;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: h */
        public static final Unit m144651h(InterfaceC53449i1 interfaceC53449i1) {
            interfaceC53449i1.setValue(new Pair(Boolean.FALSE, ""));
            return Unit.f159932a;
        }

        /* renamed from: g */
        public final void m144652g(InterfaceC3048a interfaceC3048a, int i14) {
            if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(994487852, i14, -1, "com.eg.shareduicomponents.engagement.sweepstakes.components.getFooterTextAndLink.<anonymous> (CommonComponents.kt:55)");
            }
            boolean zBooleanValue = this.f184455d.getValue().m122970e().booleanValue();
            String strM122971f = this.f184455d.getValue().m122971f();
            interfaceC3048a.mo12271u(-1300863716);
            final InterfaceC53449i1<Pair<Boolean, String>> interfaceC53449i1 = this.f184455d;
            Object objMo12199O = interfaceC3048a.mo12199O();
            if (objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new Function0() { // from class: m12.g
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return C45928f.b.m144651h(interfaceC53449i1);
                    }
                };
                interfaceC3048a.mo12187I(objMo12199O);
            }
            interfaceC3048a.mo12262r();
            C45928f.m144643j((Function0) objMo12199O, zBooleanValue, strM122971f, interfaceC3048a, 6);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            m144652g(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    @SuppressLint({"SetJavaScriptEnabled"})
    /* renamed from: f */
    public static final void m144639f(final String str, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(872077089);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12268t(str) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i15 & 3) == 2 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(872077089, i15, -1, "com.eg.shareduicomponents.engagement.sweepstakes.components.SweepstakesAndroidWebView (CommonComponents.kt:94)");
            }
            interfaceC3048aMo12172C.mo12271u(1817232673);
            int i16 = i15 & 14;
            boolean z14 = i16 == 4;
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            if (z14 || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new Function1() { // from class: m12.c
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return C45928f.m144642i(str, (Context) obj);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            Function1 function1 = (Function1) objMo12199O;
            interfaceC3048aMo12172C.mo12262r();
            interfaceC3048aMo12172C.mo12271u(1817244790);
            boolean z15 = i16 == 4;
            Object objMo12199O2 = interfaceC3048aMo12172C.mo12199O();
            if (z15 || objMo12199O2 == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O2 = new Function1() { // from class: m12.d
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return C45928f.m144640g(str, (WebView) obj);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O2);
            }
            interfaceC3048aMo12172C.mo12262r();
            C3593e.m15452a(function1, null, (Function1) objMo12199O2, interfaceC3048aMo12172C, 0, 2);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: m12.e
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C45928f.m144641h(str, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: g */
    public static final Unit m144640g(String str, WebView it) {
        Intrinsics.checkNotNullParameter(it, "it");
        it.loadUrl(str);
        return Unit.f159932a;
    }

    /* renamed from: h */
    public static final Unit m144641h(String str, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m144639f(str, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: i */
    public static final WebView m144642i(String str, Context it) {
        Intrinsics.checkNotNullParameter(it, "it");
        WebView webView = new WebView(it);
        webView.getSettings().setJavaScriptEnabled(true);
        webView.setLayoutParams(new ViewGroup.LayoutParams(-1, -1));
        webView.setWebViewClient(new WebViewClient());
        webView.loadUrl(str);
        return webView;
    }

    /* renamed from: j */
    public static final void m144643j(@NotNull Function0<Unit> onDismiss, final boolean z14, @NotNull final String url, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        final Function0<Unit> function0;
        Intrinsics.checkNotNullParameter(onDismiss, "onDismiss");
        Intrinsics.checkNotNullParameter(url, "url");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-2025653680);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(onDismiss) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12274v(z14) ? 32 : 16;
        }
        if ((i14 & 384) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12268t(url) ? 256 : 128;
        }
        if ((i15 & 147) == 146 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            function0 = onDismiss;
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-2025653680, i15, -1, "com.eg.shareduicomponents.engagement.sweepstakes.components.SweepstakesWebViewDialog (CommonComponents.kt:72)");
            }
            if (z14) {
                function0 = onDismiss;
                AndroidDialog_androidKt.m15483a(function0, new C3632f(false, false, false, 3, (DefaultConstructorMarker) null), C76975c.m241308e(-721271806, true, new a(onDismiss, url), interfaceC3048aMo12172C, 54), interfaceC3048aMo12172C, (i15 & 14) | 432, 0);
            } else {
                function0 = onDismiss;
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: m12.b
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C45928f.m144644k(function0, z14, url, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: k */
    public static final Unit m144644k(Function0 function0, boolean z14, String str, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m144643j(function0, z14, str, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    @NotNull
    /* renamed from: m */
    public static final EGDSInlineLinks m144646m(@NotNull SpannableText spannableText, InterfaceC3048a interfaceC3048a, int i14) {
        String linkUrl;
        Intrinsics.checkNotNullParameter(spannableText, "spannableText");
        interfaceC3048a.mo12271u(919718252);
        if (C3049b.m12463J()) {
            C3049b.m12472S(919718252, i14, -1, "com.eg.shareduicomponents.engagement.sweepstakes.components.getFooterTextAndLink (CommonComponents.kt:26)");
        }
        final InterfaceC74590v interfaceC74590vM234673a = C74592x.m234673a((InterfaceC74591w) interfaceC3048a.mo12231e(C66903q.m209722U()));
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        String strM130407J = "";
        for (InlineContent inlineContent : spannableText.m177196a()) {
            String linkText = inlineContent.getLinkText();
            if (linkText != null && !StringsKt.m130339n0(linkText) && (linkUrl = inlineContent.getLinkUrl()) != null && !StringsKt.m130339n0(linkUrl)) {
                String linkText2 = inlineContent.getLinkText();
                if (linkText2 == null) {
                    linkText2 = "";
                }
                String linkUrl2 = inlineContent.getLinkUrl();
                if (linkUrl2 == null) {
                    linkUrl2 = "";
                }
                linkedHashMap.put(linkText2, new Pair(linkUrl2, inlineContent.getAnalytics()));
                String text = spannableText.getText();
                String linkText3 = inlineContent.getLinkText();
                strM130407J = C41405k.m130407J(text, linkText3 == null ? "" : linkText3, "%@", false, 4, null);
            }
        }
        ArrayList arrayList = new ArrayList();
        interfaceC3048a.mo12271u(1491112543);
        Object objMo12199O = interfaceC3048a.mo12199O();
        if (objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
            objMo12199O = C53513x2.m167685f(new Pair(Boolean.FALSE, ""), null, 2, null);
            interfaceC3048a.mo12187I(objMo12199O);
        }
        final InterfaceC53449i1 interfaceC53449i1 = (InterfaceC53449i1) objMo12199O;
        interfaceC3048a.mo12262r();
        interfaceC3048a.mo12271u(1491114658);
        for (Map.Entry entry : linkedHashMap.entrySet()) {
            String str = (String) entry.getKey();
            final Pair pair = (Pair) entry.getValue();
            interfaceC3048a.mo12271u(-1300878555);
            boolean zMo12203Q = interfaceC3048a.mo12203Q(pair) | interfaceC3048a.mo12203Q(interfaceC74590vM234673a);
            Object objMo12199O2 = interfaceC3048a.mo12199O();
            if (zMo12203Q || objMo12199O2 == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O2 = new Function0() { // from class: m12.a
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return C45928f.m144647n(pair, interfaceC74590vM234673a, interfaceC53449i1);
                    }
                };
                interfaceC3048a.mo12187I(objMo12199O2);
            }
            interfaceC3048a.mo12262r();
            arrayList.add(new EGDSInlineLinkModel(str, (Function0) objMo12199O2));
        }
        interfaceC3048a.mo12262r();
        C53482q.m167585a(C21585p.m63423d().m167645d(C21575f.m63406e(interfaceC3048a, 0)), C76975c.m241308e(994487852, true, new b(interfaceC53449i1), interfaceC3048a, 54), interfaceC3048a, C53504v1.f214261i | 48);
        EGDSInlineLinks eGDSInlineLinks = new EGDSInlineLinks(strM130407J, "%@", arrayList);
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12262r();
        return eGDSInlineLinks;
    }

    /* renamed from: n */
    public static final Unit m144647n(Pair pair, InterfaceC74590v interfaceC74590v, InterfaceC53449i1 interfaceC53449i1) {
        ClientSideAnalytics clientSideAnalytics = (ClientSideAnalytics) pair.m122971f();
        if (clientSideAnalytics != null) {
            C38614f.m115481a(clientSideAnalytics, interfaceC74590v);
        }
        interfaceC53449i1.setValue(new Pair(Boolean.TRUE, pair.m122970e()));
        return Unit.f159932a;
    }
}
