package ka2;

import android.content.Context;
import android.graphics.Bitmap;
import android.view.ViewGroup;
import android.webkit.WebChromeClient;
import android.webkit.WebResourceError;
import android.webkit.WebResourceRequest;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import androidx.compose.foundation.relocation.InterfaceC2306b;
import androidx.compose.p019ui.Modifier;
import androidx.compose.runtime.InterfaceC3048a;
import com.expedia.cars.utils.CarsTestingTags;
import com.expedia.cars.utils.ReqResponseLog;
import du3.C23268a;
import i92.C33923c;
import i92.C33925e;
import ka2.C39013g;
import kotlin.C53512x1;
import kotlin.InterfaceC53449i1;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.C41076s;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import ma2.C46532q;
import ma2.PaymentTokenizationSignal;
import tz2.InterfaceC74589u;
import vj0.InterfaceC77835d;
import xv3.C84060e1;
import xv3.C84086k;
import xv3.InterfaceC84103o0;

/* compiled from: InsurtechPaymentWebComponent.kt */
@Metadata(m122959d1 = {"\u00006\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0003\u001a!\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0001\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u0002H\u0001¢\u0006\u0004\b\u0005\u0010\u0006\u001aA\u0010\u000f\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\r2\b\b\u0002\u0010\u0003\u001a\u00020\u0002H\u0003¢\u0006\u0004\b\u000f\u0010\u0010¨\u0006\u0014²\u0006\u000e\u0010\u0012\u001a\u00020\u00118\n@\nX\u008a\u008e\u0002²\u0006\u0010\u0010\u0013\u001a\u0004\u0018\u00010\u00008\n@\nX\u008a\u008e\u0002"}, m122960d2 = {"", "paymentUrl", "Landroidx/compose/ui/Modifier;", "modifier", "", "e", "(Ljava/lang/String;Landroidx/compose/ui/Modifier;Landroidx/compose/runtime/a;II)V", "Landroid/webkit/WebView;", CarsTestingTags.WEB_VIEW, "Lvj0/d;", "signalProvider", "Ltz2/u;", "telemetryProvider", "Landroidx/compose/foundation/relocation/b;", "bringIntoViewRequester", "g", "(Landroid/webkit/WebView;Lvj0/d;Ljava/lang/String;Ltz2/u;Landroidx/compose/foundation/relocation/b;Landroidx/compose/ui/Modifier;Landroidx/compose/runtime/a;II)V", "", "isLoading", "webViewUrl", "insurtech_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: ka2.g */
/* loaded from: classes19.dex */
public final class C39013g {

    /* compiled from: InsurtechPaymentWebComponent.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.insurtech.postPurchase.ui.webPayment.InsurtechPaymentWebComponentKt$InsurtechPaymentWebComponent$1$1", m123675f = "InsurtechPaymentWebComponent.kt", m123676l = {}, m123677m = "invokeSuspend")
    @SourceDebugExtension
    /* renamed from: ka2.g$a */
    public static final class a extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f151213d;

        /* renamed from: e */
        public /* synthetic */ Object f151214e;

        /* renamed from: f */
        public final /* synthetic */ InterfaceC74589u f151215f;

        /* renamed from: g */
        public final /* synthetic */ String f151216g;

        /* renamed from: h */
        public final /* synthetic */ InterfaceC77835d f151217h;

        /* renamed from: i */
        public final /* synthetic */ WebView f151218i;

        /* renamed from: j */
        public final /* synthetic */ InterfaceC84103o0 f151219j;

        /* renamed from: k */
        public final /* synthetic */ InterfaceC2306b f151220k;

        /* compiled from: InsurtechPaymentWebComponent.kt */
        @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
        @DebugMetadata(m123674c = "com.eg.shareduicomponents.insurtech.postPurchase.ui.webPayment.InsurtechPaymentWebComponentKt$InsurtechPaymentWebComponent$1$1$2$1", m123675f = "InsurtechPaymentWebComponent.kt", m123676l = {91}, m123677m = "invokeSuspend")
        /* renamed from: ka2.g$a$a, reason: collision with other inner class name */
        public static final class C89876a extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

            /* renamed from: d */
            public int f151221d;

            /* renamed from: e */
            public final /* synthetic */ C46532q f151222e;

            /* renamed from: f */
            public final /* synthetic */ InterfaceC2306b f151223f;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C89876a(C46532q c46532q, InterfaceC2306b interfaceC2306b, Continuation<? super C89876a> continuation) {
                super(2, continuation);
                this.f151222e = c46532q;
                this.f151223f = interfaceC2306b;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new C89876a(this.f151222e, this.f151223f, continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                Object objM68194g = C23268a.m68194g();
                int i14 = this.f151221d;
                if (i14 == 0) {
                    ResultKt.m122984b(obj);
                    if (Intrinsics.m123810e(this.f151222e.getModuleName(), "post_purchase_payment_module")) {
                        InterfaceC2306b interfaceC2306b = this.f151223f;
                        this.f151221d = 1;
                        if (InterfaceC2306b.m8646b(interfaceC2306b, null, this, 1, null) == objM68194g) {
                            return objM68194g;
                        }
                    }
                } else {
                    if (i14 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.m122984b(obj);
                }
                return Unit.f159932a;
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
                return ((C89876a) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(InterfaceC74589u interfaceC74589u, String str, InterfaceC77835d interfaceC77835d, WebView webView, InterfaceC84103o0 interfaceC84103o0, InterfaceC2306b interfaceC2306b, Continuation<? super a> continuation) {
            super(2, continuation);
            this.f151215f = interfaceC74589u;
            this.f151216g = str;
            this.f151217h = interfaceC77835d;
            this.f151218i = webView;
            this.f151219j = interfaceC84103o0;
            this.f151220k = interfaceC2306b;
        }

        /* renamed from: w */
        public static final Unit m116535w(InterfaceC74589u interfaceC74589u, WebView webView, PaymentTokenizationSignal paymentTokenizationSignal) {
            C33925e.f128563a.m100893d(interfaceC74589u, new C33923c("POST_PURCHASE", "post_purchase_checkout", "insurtech_post_purchase_payment_iframe_validation_initiated", null, 8, null));
            webView.evaluateJavascript("\n           window.postMessage({\"type\": \"CHECKOUT_BOOK_BUTTON_CLICKED\",\"payload\": {}}, '*')\n           ", null);
            return Unit.f159932a;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: x */
        public static final Unit m116536x(InterfaceC84103o0 interfaceC84103o0, InterfaceC2306b interfaceC2306b, C46532q c46532q) {
            C84086k.m264625d(interfaceC84103o0, null, null, new C89876a(c46532q, interfaceC2306b, null), 3, null);
            return Unit.f159932a;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            a aVar = new a(this.f151215f, this.f151216g, this.f151217h, this.f151218i, this.f151219j, this.f151220k, continuation);
            aVar.f151214e = obj;
            return aVar;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            C23268a.m68194g();
            if (this.f151213d != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m122984b(obj);
            InterfaceC84103o0 interfaceC84103o0 = (InterfaceC84103o0) this.f151214e;
            C33925e.f128563a.m100893d(this.f151215f, new C33923c("POST_PURCHASE", "post_purchase_checkout", "insurtech_post_purchase_payment_iframe_initiated", C41076s.m123584f(TuplesKt.m122991a("IFrameUrl", this.f151216g))));
            InterfaceC77835d interfaceC77835d = this.f151217h;
            final InterfaceC74589u interfaceC74589u = this.f151215f;
            final WebView webView = this.f151218i;
            Function1 function1 = new Function1() { // from class: ka2.e
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj2) {
                    return C39013g.a.m116535w(interfaceC74589u, webView, (PaymentTokenizationSignal) obj2);
                }
            };
            interfaceC77835d.subscribe(Reflection.m123839c(PaymentTokenizationSignal.class), interfaceC84103o0, C84060e1.m264496c(), null, function1);
            InterfaceC77835d interfaceC77835d2 = this.f151217h;
            final InterfaceC84103o0 interfaceC84103o02 = this.f151219j;
            final InterfaceC2306b interfaceC2306b = this.f151220k;
            Function1 function12 = new Function1() { // from class: ka2.f
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj2) {
                    return C39013g.a.m116536x(interfaceC84103o02, interfaceC2306b, (C46532q) obj2);
                }
            };
            interfaceC77835d2.subscribe(Reflection.m123839c(C46532q.class), interfaceC84103o0, C84060e1.m264496c(), null, function12);
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((a) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: InsurtechPaymentWebComponent.kt */
    @Metadata(m122959d1 = {"\u0000\u001d\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J!\u0010\u0007\u001a\u00020\u00062\b\u0010\u0003\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, m122960d2 = {"ka2/g$b", "Landroid/webkit/WebChromeClient;", "Landroid/webkit/WebView;", "view", "", "newProgress", "", "onProgressChanged", "(Landroid/webkit/WebView;I)V", "insurtech_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: ka2.g$b */
    public static final class b extends WebChromeClient {

        /* renamed from: a */
        public final /* synthetic */ Ref.BooleanRef f151224a;

        /* renamed from: b */
        public final /* synthetic */ InterfaceC53449i1<Boolean> f151225b;

        /* renamed from: c */
        public final /* synthetic */ WebView f151226c;

        public b(Ref.BooleanRef booleanRef, InterfaceC53449i1<Boolean> interfaceC53449i1, WebView webView) {
            this.f151224a = booleanRef;
            this.f151225b = interfaceC53449i1;
            this.f151226c = webView;
        }

        @Override // android.webkit.WebChromeClient
        public void onProgressChanged(WebView view, int newProgress) {
            super.onProgressChanged(view, newProgress);
            if (newProgress > 50) {
                C39013g.m116517i(this.f151225b);
                Ref.BooleanRef booleanRef = this.f151224a;
                if (booleanRef.f160321d) {
                    return;
                }
                booleanRef.f160321d = true;
                C39013g.m116526r(this.f151226c);
            }
        }
    }

    /* compiled from: InsurtechPaymentWebComponent.kt */
    @Metadata(m122959d1 = {"\u00009\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J-\u0010\t\u001a\u00020\b2\b\u0010\u0003\u001a\u0004\u0018\u00010\u00022\b\u0010\u0005\u001a\u0004\u0018\u00010\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0016¢\u0006\u0004\b\t\u0010\nJ-\u0010\u000f\u001a\u00020\b2\b\u0010\u0003\u001a\u0004\u0018\u00010\u00022\b\u0010\f\u001a\u0004\u0018\u00010\u000b2\b\u0010\u000e\u001a\u0004\u0018\u00010\rH\u0016¢\u0006\u0004\b\u000f\u0010\u0010J#\u0010\u0012\u001a\u00020\u00112\b\u0010\u0003\u001a\u0004\u0018\u00010\u00022\b\u0010\f\u001a\u0004\u0018\u00010\u000bH\u0016¢\u0006\u0004\b\u0012\u0010\u0013¨\u0006\u0014"}, m122960d2 = {"ka2/g$c", "Landroid/webkit/WebViewClient;", "Landroid/webkit/WebView;", "view", "", "url", "Landroid/graphics/Bitmap;", "favicon", "", "onPageStarted", "(Landroid/webkit/WebView;Ljava/lang/String;Landroid/graphics/Bitmap;)V", "Landroid/webkit/WebResourceRequest;", ReqResponseLog.KEY_REQUEST, "Landroid/webkit/WebResourceError;", "error", "onReceivedError", "(Landroid/webkit/WebView;Landroid/webkit/WebResourceRequest;Landroid/webkit/WebResourceError;)V", "", "shouldOverrideUrlLoading", "(Landroid/webkit/WebView;Landroid/webkit/WebResourceRequest;)Z", "insurtech_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: ka2.g$c */
    public static final class c extends WebViewClient {

        /* renamed from: a */
        public final /* synthetic */ InterfaceC53449i1<Boolean> f151227a;

        /* renamed from: b */
        public final /* synthetic */ InterfaceC53449i1<String> f151228b;

        public c(InterfaceC53449i1<Boolean> interfaceC53449i1, InterfaceC53449i1<String> interfaceC53449i12) {
            this.f151227a = interfaceC53449i1;
            this.f151228b = interfaceC53449i12;
        }

        @Override // android.webkit.WebViewClient
        public void onPageStarted(WebView view, String url, Bitmap favicon) {
            super.onPageStarted(view, url, favicon);
            C39013g.m116527s(this.f151227a);
        }

        @Override // android.webkit.WebViewClient
        public void onReceivedError(WebView view, WebResourceRequest request, WebResourceError error) {
            super.onReceivedError(view, request, error);
            C39013g.m116517i(this.f151227a);
        }

        @Override // android.webkit.WebViewClient
        public boolean shouldOverrideUrlLoading(WebView view, WebResourceRequest request) {
            C39013g.m116525q(this.f151228b, String.valueOf(request != null ? request.getUrl() : null));
            return true;
        }
    }

    /* compiled from: InsurtechPaymentWebComponent.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: ka2.g$d */
    public /* synthetic */ class d extends FunctionReferenceImpl implements Function0<Unit> {

        /* renamed from: d */
        public final /* synthetic */ InterfaceC53449i1<String> f151229d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public d(InterfaceC53449i1<String> interfaceC53449i1) {
            super(0, Intrinsics.Kotlin.class, "closeWebView", "InsurtechPaymentWebComponentBody$closeWebView(Landroidx/compose/runtime/MutableState;)V", 0);
            this.f151229d = interfaceC53449i1;
        }

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f159932a;
        }

        /* renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            C39013g.m116516h(this.f151229d);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:31:0x005c  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x005e  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x0062  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0069  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x009b  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x00b2  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x00e1  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x00e3  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x0105  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x0144  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x014d  */
    /* JADX WARN: Removed duplicated region for block: B:61:? A[RETURN, SYNTHETIC] */
    /* renamed from: e */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m116513e(@org.jetbrains.annotations.NotNull java.lang.String r17, androidx.compose.p019ui.Modifier r18, androidx.compose.runtime.InterfaceC3048a r19, final int r20, final int r21) {
        /*
            Method dump skipped, instructions count: 342
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: ka2.C39013g.m116513e(java.lang.String, androidx.compose.ui.Modifier, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: f */
    public static final Unit m116514f(String str, Modifier modifier, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m116513e(str, modifier, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* JADX WARN: Removed duplicated region for block: B:102:0x01e6  */
    /* JADX WARN: Removed duplicated region for block: B:103:0x01ea  */
    /* JADX WARN: Removed duplicated region for block: B:108:0x0217  */
    /* JADX WARN: Removed duplicated region for block: B:111:0x0250  */
    /* JADX WARN: Removed duplicated region for block: B:112:0x0252  */
    /* JADX WARN: Removed duplicated region for block: B:117:0x025f  */
    /* JADX WARN: Removed duplicated region for block: B:120:0x0281  */
    /* JADX WARN: Removed duplicated region for block: B:124:0x0295  */
    /* JADX WARN: Removed duplicated region for block: B:130:0x02c3  */
    /* JADX WARN: Removed duplicated region for block: B:133:0x02ce  */
    /* JADX WARN: Removed duplicated region for block: B:135:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:26:0x004d  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0050  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0064  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x0069  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x007f  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x0082  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x0098  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x009d  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x00b8  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x00c7  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x00c9  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x00d2  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x00eb  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x010e  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x0159  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x0165  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x0169  */
    /* JADX WARN: Removed duplicated region for block: B:96:0x0196  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x01da  */
    /* renamed from: g */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m116515g(final android.webkit.WebView r21, final vj0.InterfaceC77835d r22, final java.lang.String r23, final tz2.InterfaceC74589u r24, final androidx.compose.foundation.relocation.InterfaceC2306b r25, androidx.compose.p019ui.Modifier r26, androidx.compose.runtime.InterfaceC3048a r27, final int r28, final int r29) {
        /*
            Method dump skipped, instructions count: 740
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: ka2.C39013g.m116515g(android.webkit.WebView, vj0.d, java.lang.String, tz2.u, androidx.compose.foundation.relocation.b, androidx.compose.ui.Modifier, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: h */
    public static final void m116516h(InterfaceC53449i1<String> interfaceC53449i1) {
        m116524p(interfaceC53449i1, null);
    }

    /* renamed from: i */
    public static final void m116517i(InterfaceC53449i1<Boolean> interfaceC53449i1) {
        if (m116521m(interfaceC53449i1)) {
            m116522n(interfaceC53449i1, false);
        }
    }

    /* renamed from: j */
    public static final WebView m116518j(WebView webView, InterfaceC77835d interfaceC77835d, InterfaceC74589u interfaceC74589u, String str, Ref.BooleanRef booleanRef, InterfaceC53449i1 interfaceC53449i1, InterfaceC53449i1 interfaceC53449i12, Context it) {
        Intrinsics.checkNotNullParameter(it, "it");
        webView.setLayoutParams(new ViewGroup.LayoutParams(-1, -2));
        webView.getSettings().setJavaScriptEnabled(true);
        webView.getSettings().setJavaScriptCanOpenWindowsAutomatically(true);
        webView.getSettings().setDomStorageEnabled(true);
        webView.addJavascriptInterface(new C39014h(interfaceC77835d, interfaceC74589u), "Android");
        webView.setWebChromeClient(new b(booleanRef, interfaceC53449i1, webView));
        webView.setWebViewClient(new c(interfaceC53449i1, interfaceC53449i12));
        webView.loadUrl(str);
        return webView;
    }

    /* renamed from: k */
    public static final Unit m116519k(String str, WebView it) {
        Intrinsics.checkNotNullParameter(it, "it");
        it.loadUrl(str);
        return Unit.f159932a;
    }

    /* renamed from: l */
    public static final Unit m116520l(WebView webView, InterfaceC77835d interfaceC77835d, String str, InterfaceC74589u interfaceC74589u, InterfaceC2306b interfaceC2306b, Modifier modifier, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m116515g(webView, interfaceC77835d, str, interfaceC74589u, interfaceC2306b, modifier, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* renamed from: m */
    public static final boolean m116521m(InterfaceC53449i1<Boolean> interfaceC53449i1) {
        return interfaceC53449i1.getValue().booleanValue();
    }

    /* renamed from: n */
    public static final void m116522n(InterfaceC53449i1<Boolean> interfaceC53449i1, boolean z14) {
        interfaceC53449i1.setValue(Boolean.valueOf(z14));
    }

    /* renamed from: o */
    public static final String m116523o(InterfaceC53449i1<String> interfaceC53449i1) {
        return interfaceC53449i1.getValue();
    }

    /* renamed from: p */
    public static final void m116524p(InterfaceC53449i1<String> interfaceC53449i1, String str) {
        interfaceC53449i1.setValue(str);
    }

    /* renamed from: q */
    public static final void m116525q(InterfaceC53449i1<String> interfaceC53449i1, String str) {
        m116524p(interfaceC53449i1, str);
    }

    /* renamed from: r */
    public static final void m116526r(WebView webView) {
        webView.evaluateJavascript("\n                           window.addEventListener(\"message\", function(ev) {\n                            Android.postMessage(JSON.stringify(ev.data));\n                            })\n                           ", null);
    }

    /* renamed from: s */
    public static final void m116527s(InterfaceC53449i1<Boolean> interfaceC53449i1) {
        if (m116521m(interfaceC53449i1)) {
            return;
        }
        m116522n(interfaceC53449i1, true);
    }
}
