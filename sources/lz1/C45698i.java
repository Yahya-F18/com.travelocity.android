package lz1;

import android.annotation.SuppressLint;
import android.content.Context;
import android.util.Base64;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.platform.AndroidCompositionLocals_androidKt;
import androidx.compose.p019ui.viewinterop.C3593e;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import kotlin.C53512x1;
import kotlin.InterfaceC53450i2;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.C41405k;
import kz1.InterfaceC42530a;
import org.jetbrains.annotations.NotNull;

/* compiled from: ArkoseProtectWebView.kt */
@Metadata(m122959d1 = {"\u0000\"\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a)\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0007\u0010\b\u001a/\u0010\u000b\u001a\u00020\u00062\b\b\u0002\u0010\u0005\u001a\u00020\u00042\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00000\t2\u0006\u0010\u0003\u001a\u00020\u0002H\u0001¢\u0006\u0004\b\u000b\u0010\f¨\u0006\r"}, m122960d2 = {"", "apiKey", "Lkz1/a;", "arkoseEvents", "Landroidx/compose/ui/Modifier;", "modifier", "", "g", "(Ljava/lang/String;Lkz1/a;Landroidx/compose/ui/Modifier;Landroidx/compose/runtime/a;II)V", "Lkotlin/Function0;", "loadBase64Html", "j", "(Landroidx/compose/ui/Modifier;Lkotlin/jvm/functions/Function0;Lkz1/a;Landroidx/compose/runtime/a;II)V", "direct-feedback_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: lz1.i */
/* loaded from: classes18.dex */
public final class C45698i {
    /* renamed from: g */
    public static final void m143965g(@NotNull final String apiKey, @NotNull final InterfaceC42530a arkoseEvents, Modifier modifier, InterfaceC3048a interfaceC3048a, final int i14, final int i15) {
        int i16;
        final Modifier modifier2;
        Intrinsics.checkNotNullParameter(apiKey, "apiKey");
        Intrinsics.checkNotNullParameter(arkoseEvents, "arkoseEvents");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(1689407912);
        if ((i15 & 1) != 0) {
            i16 = i14 | 6;
        } else if ((i14 & 6) == 0) {
            i16 = (interfaceC3048aMo12172C.mo12268t(apiKey) ? 4 : 2) | i14;
        } else {
            i16 = i14;
        }
        if ((i15 & 2) != 0) {
            i16 |= 48;
        } else if ((i14 & 48) == 0) {
            i16 |= (i14 & 64) == 0 ? interfaceC3048aMo12172C.mo12268t(arkoseEvents) : interfaceC3048aMo12172C.mo12203Q(arkoseEvents) ? 32 : 16;
        }
        int i17 = i15 & 4;
        if (i17 != 0) {
            i16 |= 384;
        } else if ((i14 & 384) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12268t(modifier) ? 256 : 128;
        }
        if ((i16 & 147) == 146 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            modifier2 = modifier;
        } else {
            Modifier modifier3 = i17 != 0 ? Modifier.INSTANCE : modifier;
            if (C3049b.m12463J()) {
                C3049b.m12472S(1689407912, i16, -1, "com.eg.shareduicomponents.directfeedback.composable.arkose.ArkoseProtectWebView (ArkoseProtectWebView.kt:33)");
            }
            final Context context = (Context) interfaceC3048aMo12172C.mo12231e(AndroidCompositionLocals_androidKt.m14820g());
            interfaceC3048aMo12172C.mo12271u(-1169980640);
            boolean zMo12268t = ((i16 & 14) == 4) | interfaceC3048aMo12172C.mo12268t(context);
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            if (zMo12268t || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new Function0() { // from class: lz1.c
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return C45698i.m143966h(apiKey, context);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            interfaceC3048aMo12172C.mo12262r();
            Modifier modifier4 = modifier3;
            m143968j(modifier4, (Function0) objMo12199O, arkoseEvents, interfaceC3048aMo12172C, ((i16 >> 6) & 14) | ((i16 << 3) & 896), 0);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
            modifier2 = modifier4;
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: lz1.d
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C45698i.m143967i(apiKey, arkoseEvents, modifier2, i14, i15, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: h */
    public static final String m143966h(String str, Context context) {
        return Base64.encodeToString(C41405k.m130419x(C45691b.INSTANCE.m143958a(str, context)), 1);
    }

    /* renamed from: i */
    public static final Unit m143967i(String str, InterfaceC42530a interfaceC42530a, Modifier modifier, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m143965g(str, interfaceC42530a, modifier, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    @SuppressLint({"ClickableViewAccessibility", "JavascriptInterface"})
    /* renamed from: j */
    public static final void m143968j(Modifier modifier, @NotNull final Function0<String> loadBase64Html, @NotNull final InterfaceC42530a arkoseEvents, InterfaceC3048a interfaceC3048a, final int i14, final int i15) {
        int i16;
        final Modifier modifier2;
        Intrinsics.checkNotNullParameter(loadBase64Html, "loadBase64Html");
        Intrinsics.checkNotNullParameter(arkoseEvents, "arkoseEvents");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(1331498861);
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
            i16 |= interfaceC3048aMo12172C.mo12203Q(loadBase64Html) ? 32 : 16;
        }
        if ((i15 & 4) != 0) {
            i16 |= 384;
        } else if ((i14 & 384) == 0) {
            i16 |= (i14 & 512) == 0 ? interfaceC3048aMo12172C.mo12268t(arkoseEvents) : interfaceC3048aMo12172C.mo12203Q(arkoseEvents) ? 256 : 128;
        }
        if ((i16 & 147) == 146 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            modifier2 = modifier;
        } else {
            if (i17 != 0) {
                modifier = Modifier.INSTANCE;
            }
            Modifier modifier3 = modifier;
            if (C3049b.m12463J()) {
                C3049b.m12472S(1331498861, i16, -1, "com.eg.shareduicomponents.directfeedback.composable.arkose.WebView (ArkoseProtectWebView.kt:52)");
            }
            final String strInvoke = loadBase64Html.invoke();
            interfaceC3048aMo12172C.mo12271u(1418584111);
            boolean zMo12268t = ((i16 & 896) == 256 || ((i16 & 512) != 0 && interfaceC3048aMo12172C.mo12203Q(arkoseEvents))) | interfaceC3048aMo12172C.mo12268t(strInvoke);
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            if (zMo12268t || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                final String str = "ARKOSE";
                objMo12199O = new Function1() { // from class: lz1.e
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return C45698i.m143969k(arkoseEvents, str, strInvoke, (Context) obj);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            Function1 function1 = (Function1) objMo12199O;
            interfaceC3048aMo12172C.mo12262r();
            interfaceC3048aMo12172C.mo12271u(1418618456);
            boolean zMo12268t2 = interfaceC3048aMo12172C.mo12268t(strInvoke);
            Object objMo12199O2 = interfaceC3048aMo12172C.mo12199O();
            if (zMo12268t2 || objMo12199O2 == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O2 = new Function1() { // from class: lz1.f
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return C45698i.m143971m(strInvoke, (WebView) obj);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O2);
            }
            interfaceC3048aMo12172C.mo12262r();
            C3593e.m15452a(function1, modifier3, (Function1) objMo12199O2, interfaceC3048aMo12172C, (i16 << 3) & 112, 0);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
            modifier2 = modifier3;
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: lz1.g
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C45698i.m143972n(modifier2, loadBase64Html, arkoseEvents, i14, i15, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: k */
    public static final WebView m143969k(InterfaceC42530a interfaceC42530a, String str, String str2, Context it) {
        Intrinsics.checkNotNullParameter(it, "it");
        WebView webView = new WebView(it);
        webView.setLayoutParams(new ViewGroup.LayoutParams(-1, -1));
        webView.setWebViewClient(new WebViewClient());
        webView.getSettings().setJavaScriptEnabled(true);
        webView.setOverScrollMode(2);
        webView.setVisibility(8);
        webView.addJavascriptInterface(new C45690a(interfaceC42530a, webView), str);
        webView.setOnTouchListener(new View.OnTouchListener() { // from class: lz1.h
            @Override // android.view.View.OnTouchListener
            public final boolean onTouch(View view, MotionEvent motionEvent) {
                return C45698i.m143970l(view, motionEvent);
            }
        });
        webView.loadData(str2, "text/html", "base64");
        return webView;
    }

    /* renamed from: l */
    public static final boolean m143970l(View view, MotionEvent motionEvent) {
        return motionEvent.getAction() == 2;
    }

    /* renamed from: m */
    public static final Unit m143971m(String str, WebView it) {
        Intrinsics.checkNotNullParameter(it, "it");
        it.loadData(str, "text/html", "base64");
        return Unit.f159932a;
    }

    /* renamed from: n */
    public static final Unit m143972n(Modifier modifier, Function0 function0, InterfaceC42530a interfaceC42530a, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m143968j(modifier, function0, interfaceC42530a, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }
}
