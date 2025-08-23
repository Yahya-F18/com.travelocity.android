package oi2;

import android.annotation.SuppressLint;
import android.content.Context;
import android.view.ViewGroup;
import android.webkit.WebChromeClient;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.C2008g;
import androidx.compose.foundation.layout.C2024l;
import androidx.compose.foundation.layout.C2036p;
import androidx.compose.foundation.layout.C2043r1;
import androidx.compose.foundation.layout.C2044s;
import androidx.compose.foundation.layout.C2049t1;
import androidx.compose.material.C2733e2;
import androidx.compose.material.C2738f2;
import androidx.compose.material.EnumC2743g2;
import androidx.compose.p019ui.C3093f;
import androidx.compose.p019ui.InterfaceC3070c;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.graphics.InterfaceC3247z0;
import androidx.compose.p019ui.layout.InterfaceC3321k0;
import androidx.compose.p019ui.node.InterfaceC3377c;
import androidx.compose.p019ui.platform.C3519q2;
import androidx.compose.p019ui.viewinterop.C3593e;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import cd3.AbstractC7990d;
import com.expedia.bookings.utils.Constants;
import com.expediagroup.egds.components.core.C18376R;
import com.expediagroup.egds.components.core.composables.C18422e0;
import com.expediagroup.egds.components.core.composables.C18465v0;
import com.expediagroup.egds.components.core.composables.EGDSButtonKt;
import com.expediagroup.egds.tokens.C18518c;
import com.expediagroup.p150ui.platform.mojo.protocol.model.TextNodeElement;
import ge.EgdsStandardLink;
import io.ably.lib.transport.Defaults;
import kotlin.BottomSheetDialogData;
import kotlin.C20475j;
import kotlin.C53447i;
import kotlin.C53451i3;
import kotlin.C53512x1;
import kotlin.C53513x2;
import kotlin.InterfaceC53426d3;
import kotlin.InterfaceC53449i1;
import kotlin.InterfaceC53450i2;
import kotlin.InterfaceC53486r;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import md3.AbstractC52073a;
import md3.EnumC52076d;
import oi2.C57545q;
import okhttp3.internal.http2.Http2;
import okio.Segment;
import org.jetbrains.annotations.NotNull;
import p658v0.C76975c;
import p659v1.C77028m;
import p659v1.C77035t;
import p659v1.InterfaceC77038w;
import p699wb.InstallmentPlanQuery;
import pi2.GraphicsLayer;
import rz2.C66903q;
import s72.C68042r;
import tz2.C74592x;
import tz2.InterfaceC74590v;
import tz2.InterfaceC74591w;
import xb3.AbstractC82436f;
import xb3.AbstractC82441k;
import xb3.EnumC82438h;
import za3.C87004d;

/* compiled from: PayLaterBanner.kt */
@Metadata(m122959d1 = {"\u0000j\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0005\u001a7\u0010\t\u001a\u00020\b2\u0012\u0010\u0003\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00020\u00010\u00002\u0006\u0010\u0005\u001a\u00020\u00042\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0007¢\u0006\u0004\b\t\u0010\n\u001aM\u0010\u0017\u001a\u00020\b2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0010\u001a\u00020\u000f2\b\u0010\u0012\u001a\u0004\u0018\u00010\u00112\b\u0010\u0014\u001a\u0004\u0018\u00010\u00132\u0006\u0010\u0016\u001a\u00020\u00152\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0007¢\u0006\u0004\b\u0017\u0010\u0018\u001a1\u0010\u0019\u001a\u00020\b2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0010\u001a\u00020\u000f2\b\b\u0002\u0010\u0016\u001a\u00020\u0015H\u0003¢\u0006\u0004\b\u0019\u0010\u001a\u001a%\u0010\u001f\u001a\u00020\b2\u0006\u0010\u001c\u001a\u00020\u001b2\f\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\b0\u001dH\u0003¢\u0006\u0004\b\u001f\u0010 \u001a-\u0010#\u001a\u00020\b2\u0006\u0010\u001c\u001a\u00020\u001b2\f\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\b0\u001d2\u0006\u0010\"\u001a\u00020!H\u0003¢\u0006\u0004\b#\u0010$\u001a9\u0010(\u001a\u00020\b2\u0006\u0010\u001c\u001a\u00020\u001b2\f\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\b0\u001d2\u0012\u0010'\u001a\u000e\u0012\u0004\u0012\u00020&\u0012\u0004\u0012\u00020\b0%H\u0001¢\u0006\u0004\b(\u0010)¨\u0006+²\u0006\u000e\u0010*\u001a\u00020&8\n@\nX\u008a\u008e\u0002"}, m122960d2 = {"Ln0/d3;", "Luz2/d;", "Lwb/j0$b;", "state", "Lpi2/a;", "graphicsLayer", "Landroidx/compose/ui/c$b;", "alignment", "", Defaults.ABLY_VERSION_PARAM, "(Ln0/d3;Lpi2/a;Landroidx/compose/ui/c$b;Landroidx/compose/runtime/a;II)V", "Lwb/j0$j;", TextNodeElement.JSON_PROPERTY_TEXT, "Lwb/j0$g;", "img", "Lwb/j0$f;", "link", "Lwb/j0$i;", "legalText", "Lwb/j0$c;", "impressionAnalytics", "Landroidx/compose/ui/Modifier;", "modifier", "y", "(Lwb/j0$j;Lwb/j0$g;Lwb/j0$f;Lwb/j0$i;Lwb/j0$c;Landroidx/compose/ui/Modifier;Landroidx/compose/ui/c$b;Landroidx/compose/runtime/a;I)V", "A", "(Lwb/j0$j;Lwb/j0$g;Lwb/j0$f;Landroidx/compose/ui/Modifier;Landroidx/compose/runtime/a;II)V", "", "mUrl", "Lkotlin/Function0;", "onClose", "o", "(Ljava/lang/String;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/a;I)V", "Landroidx/compose/material/f2;", "sheetState", "E", "(Ljava/lang/String;Lkotlin/jvm/functions/Function0;Landroidx/compose/material/f2;Landroidx/compose/runtime/a;I)V", "Lkotlin/Function1;", "", "onProgress", "G", "(Ljava/lang/String;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;I)V", "load", "multi-item_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: oi2.q */
/* loaded from: classes19.dex */
public final class C57545q {

    /* compiled from: PayLaterBanner.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: oi2.q$a */
    public static final class a implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ EgdsStandardLink f228689d;

        /* renamed from: e */
        public final /* synthetic */ C20475j f228690e;

        public a(EgdsStandardLink egdsStandardLink, C20475j c20475j) {
            this.f228689d = egdsStandardLink;
            this.f228690e = c20475j;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: h */
        public static final Unit m179752h(C20475j c20475j) {
            c20475j.m59708g();
            return Unit.f159932a;
        }

        /* renamed from: g */
        public final void m179753g(InterfaceC3048a interfaceC3048a, int i14) {
            if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(-902843515, i14, -1, "com.eg.shareduicomponents.multiitem.banner.PrimaryMessage.<anonymous>.<anonymous>.<anonymous>.<anonymous> (PayLaterBanner.kt:177)");
            }
            String value = this.f228689d.getLinkAction().getUiLinkAction().getResource().getUri().getValue();
            C2738f2 c2738f2M10779j = C2733e2.m10779j(EnumC2743g2.Expanded, null, null, false, interfaceC3048a, 6, 14);
            interfaceC3048a.mo12271u(-1511097188);
            boolean zMo12203Q = interfaceC3048a.mo12203Q(this.f228690e);
            final C20475j c20475j = this.f228690e;
            Object objMo12199O = interfaceC3048a.mo12199O();
            if (zMo12203Q || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new Function0() { // from class: oi2.p
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return C57545q.a.m179752h(c20475j);
                    }
                };
                interfaceC3048a.mo12187I(objMo12199O);
            }
            interfaceC3048a.mo12262r();
            C57545q.m179717E(value, (Function0) objMo12199O, c2738f2M10779j, interfaceC3048a, C2738f2.f14586e << 6);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            m179753g(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* compiled from: PayLaterBanner.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: oi2.q$b */
    public static final class b implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ String f228691d;

        /* renamed from: e */
        public final /* synthetic */ Function0<Unit> f228692e;

        public b(String str, Function0<Unit> function0) {
            this.f228691d = str;
            this.f228692e = function0;
        }

        /* renamed from: a */
        public final void m179754a(InterfaceC3048a interfaceC3048a, int i14) {
            if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(977666239, i14, -1, "com.eg.shareduicomponents.multiitem.banner.SheetView.<anonymous> (PayLaterBanner.kt:243)");
            }
            C57545q.m179739o(this.f228691d, this.f228692e, interfaceC3048a, 0);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            m179754a(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* compiled from: PayLaterBanner.kt */
    @Metadata(m122959d1 = {"\u0000\u001f\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006J!\u0010\n\u001a\u00020\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u00022\u0006\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\n\u0010\u000b¨\u0006\f"}, m122960d2 = {"oi2/q$c", "Landroid/webkit/WebChromeClient;", "Landroid/webkit/WebView;", "window", "", "onCloseWindow", "(Landroid/webkit/WebView;)V", "view", "", "newProgress", "onProgressChanged", "(Landroid/webkit/WebView;I)V", "multi-item_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: oi2.q$c */
    public static final class c extends WebChromeClient {

        /* renamed from: a */
        public final /* synthetic */ Function0<Unit> f228693a;

        /* renamed from: b */
        public final /* synthetic */ Function1<Integer, Unit> f228694b;

        /* JADX WARN: Multi-variable type inference failed */
        public c(Function0<Unit> function0, Function1<? super Integer, Unit> function1) {
            this.f228693a = function0;
            this.f228694b = function1;
        }

        @Override // android.webkit.WebChromeClient
        public void onCloseWindow(WebView window) {
            Intrinsics.checkNotNullParameter(window, "window");
            super.onCloseWindow(window);
            this.f228693a.invoke();
        }

        @Override // android.webkit.WebChromeClient
        public void onProgressChanged(WebView view, int newProgress) {
            super.onProgressChanged(view, newProgress);
            this.f228694b.invoke(Integer.valueOf(newProgress));
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x0048  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x004d  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0063  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x0068  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x0080  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x008e  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x0090  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x0094  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x009b  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x00fd  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x0109  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x010d  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x013a  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x01a7  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x01ac  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x024e  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x0275  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x0280  */
    /* JADX WARN: Removed duplicated region for block: B:87:? A[RETURN, SYNTHETIC] */
    /* renamed from: A */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m179713A(final p699wb.InstallmentPlanQuery.Text r31, final p699wb.InstallmentPlanQuery.Logo r32, final p699wb.InstallmentPlanQuery.Link r33, androidx.compose.p019ui.Modifier r34, androidx.compose.runtime.InterfaceC3048a r35, final int r36, final int r37) {
        /*
            Method dump skipped, instructions count: 659
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: oi2.C57545q.m179713A(wb.j0$j, wb.j0$g, wb.j0$f, androidx.compose.ui.Modifier, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: B */
    public static final Unit m179714B(final C20475j c20475j, InterfaceC74590v interfaceC74590v, EgdsStandardLink egdsStandardLink) {
        C20475j.m59705i(c20475j, new BottomSheetDialogData(new Function0() { // from class: oi2.k
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return C57545q.m179715C(c20475j);
            }
        }, C76975c.m241306c(-902843515, true, new a(egdsStandardLink, c20475j)), 0, 4, null), false, false, 6, null);
        C68042r.m213549l(interfaceC74590v, egdsStandardLink.getLinkAction().getUiLinkAction().getAnalytics().getClientSideAnalytics());
        return Unit.f159932a;
    }

    /* renamed from: C */
    public static final Unit m179715C(C20475j c20475j) {
        c20475j.m59708g();
        return Unit.f159932a;
    }

    /* renamed from: D */
    public static final Unit m179716D(InstallmentPlanQuery.Text text, InstallmentPlanQuery.Logo logo, InstallmentPlanQuery.Link link, Modifier modifier, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m179713A(text, logo, link, modifier, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* renamed from: E */
    public static final void m179717E(final String str, final Function0<Unit> function0, C2738f2 c2738f2, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        final C2738f2 c2738f22;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(786903719);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12268t(str) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(function0) ? 32 : 16;
        }
        if ((i14 & 384) == 0) {
            i15 |= (i14 & 512) == 0 ? interfaceC3048aMo12172C.mo12268t(c2738f2) : interfaceC3048aMo12172C.mo12203Q(c2738f2) ? 256 : 128;
        }
        if ((i15 & 147) == 146 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            c2738f22 = c2738f2;
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(786903719, i15, -1, "com.eg.shareduicomponents.multiitem.banner.SheetView (PayLaterBanner.kt:240)");
            }
            if (c2738f2.m10805e() == EnumC2743g2.Expanded) {
                c2738f22 = c2738f2;
                C87004d.m273023d(new AbstractC7990d.c(false, C76975c.m241308e(977666239, true, new b(str, function0), interfaceC3048aMo12172C, 54), 1, null), null, c2738f22, true, null, interfaceC3048aMo12172C, AbstractC7990d.c.f41033d | 3072 | (C2738f2.f14586e << 6) | (i15 & 896), 18);
            } else {
                c2738f22 = c2738f2;
                function0.invoke();
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: oi2.l
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C57545q.m179718F(str, function0, c2738f22, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: F */
    public static final Unit m179718F(String str, Function0 function0, C2738f2 c2738f2, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m179717E(str, function0, c2738f2, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    @SuppressLint({"SetJavaScriptEnabled"})
    /* renamed from: G */
    public static final void m179719G(@NotNull final String mUrl, @NotNull final Function0<Unit> onClose, @NotNull final Function1<? super Integer, Unit> onProgress, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        Intrinsics.checkNotNullParameter(mUrl, "mUrl");
        Intrinsics.checkNotNullParameter(onClose, "onClose");
        Intrinsics.checkNotNullParameter(onProgress, "onProgress");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-631803872);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12268t(mUrl) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(onClose) ? 32 : 16;
        }
        if ((i14 & 384) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(onProgress) ? 256 : 128;
        }
        if ((i15 & 147) == 146 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-631803872, i15, -1, "com.eg.shareduicomponents.multiitem.banner.WebViewBottomDialog (PayLaterBanner.kt:255)");
            }
            interfaceC3048aMo12172C.mo12271u(-1319500162);
            boolean z14 = ((i15 & 112) == 32) | ((i15 & 896) == 256);
            int i16 = i15 & 14;
            boolean z15 = z14 | (i16 == 4);
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            if (z15 || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new Function1() { // from class: oi2.d
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return C57545q.m179720H(mUrl, onClose, onProgress, (Context) obj);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            Function1 function1 = (Function1) objMo12199O;
            interfaceC3048aMo12172C.mo12262r();
            interfaceC3048aMo12172C.mo12271u(-1319465248);
            boolean z16 = i16 == 4;
            Object objMo12199O2 = interfaceC3048aMo12172C.mo12199O();
            if (z16 || objMo12199O2 == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O2 = new Function1() { // from class: oi2.e
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return C57545q.m179721I(mUrl, (WebView) obj);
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
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: oi2.f
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C57545q.m179722J(mUrl, onClose, onProgress, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: H */
    public static final WebView m179720H(String str, Function0 function0, Function1 function1, Context it) {
        Intrinsics.checkNotNullParameter(it, "it");
        WebView webView = new WebView(it);
        webView.setLayoutParams(new ViewGroup.LayoutParams(-1, -1));
        webView.setWebChromeClient(new c(function0, function1));
        WebChromeClient webChromeClient = webView.getWebChromeClient();
        if (webChromeClient != null) {
            webView.getSettings().setJavaScriptEnabled(true);
        } else {
            webChromeClient = null;
        }
        webView.setWebChromeClient(webChromeClient);
        WebViewClient webViewClient = webView.getWebViewClient();
        webView.getSettings().setJavaScriptEnabled(true);
        webView.getSettings().setDomStorageEnabled(true);
        webView.setWebViewClient(webViewClient);
        webView.loadUrl(str);
        return webView;
    }

    /* renamed from: I */
    public static final Unit m179721I(String str, WebView it) {
        Intrinsics.checkNotNullParameter(it, "it");
        it.loadUrl(str);
        return Unit.f159932a;
    }

    /* renamed from: J */
    public static final Unit m179722J(String str, Function0 function0, Function1 function1, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m179719G(str, function0, function1, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: o */
    public static final void m179739o(final String str, final Function0<Unit> function0, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(1871344386);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12268t(str) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(function0) ? 32 : 16;
        }
        if ((i15 & 19) == 18 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(1871344386, i15, -1, "com.eg.shareduicomponents.multiitem.banner.BottomSheetContent (PayLaterBanner.kt:204)");
            }
            interfaceC3048aMo12172C.mo12271u(-1138439837);
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            InterfaceC3048a.Companion companion = InterfaceC3048a.INSTANCE;
            if (objMo12199O == companion.m12453a()) {
                objMo12199O = C53513x2.m167685f(0, null, 2, null);
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            final InterfaceC53449i1 interfaceC53449i1 = (InterfaceC53449i1) objMo12199O;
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
            int i16 = C18376R.drawable.icon__close;
            interfaceC3048aMo12172C.mo12271u(421456965);
            Object objMo12199O2 = interfaceC3048aMo12172C.mo12199O();
            if (objMo12199O2 == companion.m12453a()) {
                objMo12199O2 = new Function1() { // from class: oi2.m
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return C57545q.m179742r(interfaceC53449i1, ((Integer) obj).intValue());
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O2);
            }
            interfaceC3048aMo12172C.mo12262r();
            int i17 = (i15 & 14) | 384;
            int i18 = i15 & 112;
            m179719G(str, function0, (Function1) objMo12199O2, interfaceC3048aMo12172C, i17 | i18);
            AbstractC82436f.IconOnly iconOnly = new AbstractC82436f.IconOnly(i16, null, 2, null);
            AbstractC82441k.Tertiary tertiary = new AbstractC82441k.Tertiary(EnumC82438h.f340257k, null, 2, null);
            Modifier modifierM15206a = C3519q2.m15206a(companion2, "close-button");
            interfaceC3048aMo12172C.mo12271u(421469075);
            Object objMo12199O3 = interfaceC3048aMo12172C.mo12199O();
            if (objMo12199O3 == companion.m12453a()) {
                objMo12199O3 = new Function1() { // from class: oi2.n
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return C57545q.m179743s((InterfaceC77038w) obj);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O3);
            }
            interfaceC3048aMo12172C.mo12262r();
            Modifier modifierM241498f = C77028m.m241498f(modifierM15206a, false, (Function1) objMo12199O3, 1, null);
            interfaceC3048aMo12172C.mo12271u(421465329);
            boolean z14 = i18 == 32;
            Object objMo12199O4 = interfaceC3048aMo12172C.mo12199O();
            if (z14 || objMo12199O4 == companion.m12453a()) {
                objMo12199O4 = new Function0() { // from class: oi2.o
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return C57545q.m179744t(function0);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O4);
            }
            interfaceC3048aMo12172C.mo12262r();
            EGDSButtonKt.m45618g(tertiary, (Function0) objMo12199O4, modifierM241498f, iconOnly, null, null, false, false, false, null, interfaceC3048aMo12172C, 6, 1008);
            interfaceC3048aMo12172C.mo12271u(421472388);
            if (m179740p(interfaceC53449i1) < 100) {
                Modifier modifierM7571f = C2043r1.m7571f(companion2, 0.0f, 1, null);
                InterfaceC3321k0 interfaceC3321k0M7207h2 = BoxKt.m7207h(companion3.m12802e(), false);
                int iM167445a2 = C53447i.m167445a(interfaceC3048aMo12172C, 0);
                InterfaceC53486r interfaceC53486rMo12239i2 = interfaceC3048aMo12172C.mo12239i();
                Modifier modifierM12883f2 = C3093f.m12883f(interfaceC3048aMo12172C, modifierM7571f);
                Function0<InterfaceC3377c> function0M14357a2 = companion4.m14357a();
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
                C53451i3.m167457c(interfaceC3048aM167455a2, interfaceC3321k0M7207h2, companion4.m14361e());
                C53451i3.m167457c(interfaceC3048aM167455a2, interfaceC53486rMo12239i2, companion4.m14363g());
                Function2<InterfaceC3377c, Integer, Unit> function2M14358b2 = companion4.m14358b();
                if (interfaceC3048aM167455a2.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a2.mo12199O(), Integer.valueOf(iM167445a2))) {
                    interfaceC3048aM167455a2.mo12187I(Integer.valueOf(iM167445a2));
                    interfaceC3048aM167455a2.mo12235g(Integer.valueOf(iM167445a2), function2M14358b2);
                }
                C53451i3.m167457c(interfaceC3048aM167455a2, modifierM12883f2, companion4.m14362f());
                C18422e0.m45865a(null, null, true, null, interfaceC3048aMo12172C, 384, 11);
                interfaceC3048aMo12172C.mo12244l();
            }
            interfaceC3048aMo12172C.mo12262r();
            interfaceC3048aMo12172C.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: oi2.c
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C57545q.m179745u(str, function0, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: p */
    public static final int m179740p(InterfaceC53449i1<Integer> interfaceC53449i1) {
        return interfaceC53449i1.getValue().intValue();
    }

    /* renamed from: q */
    public static final void m179741q(InterfaceC53449i1<Integer> interfaceC53449i1, int i14) {
        interfaceC53449i1.setValue(Integer.valueOf(i14));
    }

    /* renamed from: r */
    public static final Unit m179742r(InterfaceC53449i1 interfaceC53449i1, int i14) {
        m179741q(interfaceC53449i1, i14);
        return Unit.f159932a;
    }

    /* renamed from: s */
    public static final Unit m179743s(InterfaceC77038w semantics) {
        Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
        C77035t.m241666u0(semantics, "sheetCloseButton");
        return Unit.f159932a;
    }

    /* renamed from: t */
    public static final Unit m179744t(Function0 function0) {
        function0.invoke();
        return Unit.f159932a;
    }

    /* renamed from: u */
    public static final Unit m179745u(String str, Function0 function0, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m179739o(str, function0, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* JADX WARN: Removed duplicated region for block: B:40:0x0074  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x0076  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x007e  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x0085  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x0095  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x011f  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x0150  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x0159  */
    /* JADX WARN: Removed duplicated region for block: B:86:? A[RETURN, SYNTHETIC] */
    /* renamed from: v */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m179746v(@org.jetbrains.annotations.NotNull final kotlin.InterfaceC53426d3<? extends uz2.AbstractC76863d<p699wb.InstallmentPlanQuery.Data>> r15, @org.jetbrains.annotations.NotNull final pi2.GraphicsLayer r16, androidx.compose.p019ui.InterfaceC3070c.b r17, androidx.compose.runtime.InterfaceC3048a r18, final int r19, final int r20) {
        /*
            Method dump skipped, instructions count: 372
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: oi2.C57545q.m179746v(n0.d3, pi2.a, androidx.compose.ui.c$b, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: w */
    public static final Unit m179747w(GraphicsLayer graphicsLayer, InterfaceC3247z0 graphicsLayer2) {
        Intrinsics.checkNotNullParameter(graphicsLayer2, "$this$graphicsLayer");
        graphicsLayer2.mo13176m(graphicsLayer.getTranslationX());
        graphicsLayer2.mo13165e(graphicsLayer.getTranslationY());
        graphicsLayer2.mo13171j(graphicsLayer.getScaleX());
        graphicsLayer2.mo13174l(graphicsLayer.getScaleY());
        return Unit.f159932a;
    }

    /* renamed from: x */
    public static final Unit m179748x(InterfaceC53426d3 interfaceC53426d3, GraphicsLayer graphicsLayer, InterfaceC3070c.b bVar, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m179746v(interfaceC53426d3, graphicsLayer, bVar, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* renamed from: y */
    public static final void m179749y(@NotNull final InstallmentPlanQuery.Text text, @NotNull final InstallmentPlanQuery.Logo img, @NotNull final InstallmentPlanQuery.Link link, final InstallmentPlanQuery.SecondaryText secondaryText, final InstallmentPlanQuery.ImpressionAnalytics impressionAnalytics, @NotNull final Modifier modifier, final InterfaceC3070c.b bVar, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        InterfaceC74590v interfaceC74590v;
        Intrinsics.checkNotNullParameter(text, "text");
        Intrinsics.checkNotNullParameter(img, "img");
        Intrinsics.checkNotNullParameter(link, "link");
        Intrinsics.checkNotNullParameter(modifier, "modifier");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(177627843);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(text) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(img) ? 32 : 16;
        }
        if ((i14 & 384) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(link) ? 256 : 128;
        }
        if ((i14 & 3072) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(secondaryText) ? 2048 : 1024;
        }
        if ((i14 & 24576) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(impressionAnalytics) ? Http2.INITIAL_MAX_FRAME_SIZE : Segment.SIZE;
        }
        if ((196608 & i14) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12268t(modifier) ? 131072 : 65536;
        }
        if ((1572864 & i14) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12268t(bVar) ? Constants.DEFAULT_MAX_CACHE_SIZE : 524288;
        }
        if ((599187 & i15) == 599186 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(177627843, i15, -1, "com.eg.shareduicomponents.multiitem.banner.PayLaterBannerMessaging (PayLaterBanner.kt:116)");
            }
            InterfaceC74590v interfaceC74590vM234673a = C74592x.m234673a((InterfaceC74591w) interfaceC3048aMo12172C.mo12231e(C66903q.m209722U()));
            Modifier modifierM15206a = C3519q2.m15206a(modifier, "payLaterBanner");
            InterfaceC3321k0 interfaceC3321k0M7539a = C2036p.m7539a(C2008g.f10113a.m7421b(), bVar == null ? InterfaceC3070c.INSTANCE.m12804g() : bVar, interfaceC3048aMo12172C, 6);
            int iM167445a = C53447i.m167445a(interfaceC3048aMo12172C, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048aMo12172C.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048aMo12172C, modifierM15206a);
            InterfaceC3377c.Companion companion = InterfaceC3377c.INSTANCE;
            Function0<InterfaceC3377c> function0M14357a = companion.m14357a();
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
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7539a, companion.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, companion.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b = companion.m14358b();
            if (interfaceC3048aM167455a.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
                interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
                interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
            }
            C53451i3.m167457c(interfaceC3048aM167455a, modifierM12883f, companion.m14362f());
            C2044s c2044s = C2044s.f10280a;
            m179713A(text, img, link, null, interfaceC3048aMo12172C, i15 & 1022, 8);
            C2049t1.m7612a(C2043r1.m7574i(Modifier.INSTANCE, C18518c.f60317a.m48517z5(interfaceC3048aMo12172C, C18518c.f60318b)), interfaceC3048aMo12172C, 0);
            interfaceC3048aMo12172C.mo12271u(-227946492);
            if (secondaryText != null) {
                interfaceC74590v = interfaceC74590vM234673a;
                C18465v0.m46468a(secondaryText.getEgdsPlainText().getText(), new AbstractC52073a.b(EnumC52076d.f208148e, null, 0, null, 14, null), null, 0, 0, null, interfaceC3048aMo12172C, AbstractC52073a.b.f208126f << 3, 60);
            } else {
                interfaceC74590v = interfaceC74590vM234673a;
            }
            interfaceC3048aMo12172C.mo12262r();
            C68042r.m213549l(interfaceC74590v, impressionAnalytics != null ? impressionAnalytics.getClientSideAnalytics() : null);
            interfaceC3048aMo12172C.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: oi2.h
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C57545q.m179750z(text, img, link, secondaryText, impressionAnalytics, modifier, bVar, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: z */
    public static final Unit m179750z(InstallmentPlanQuery.Text text, InstallmentPlanQuery.Logo logo, InstallmentPlanQuery.Link link, InstallmentPlanQuery.SecondaryText secondaryText, InstallmentPlanQuery.ImpressionAnalytics impressionAnalytics, Modifier modifier, InterfaceC3070c.b bVar, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m179749y(text, logo, link, secondaryText, impressionAnalytics, modifier, bVar, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }
}
