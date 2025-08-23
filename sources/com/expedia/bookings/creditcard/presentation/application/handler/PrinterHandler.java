package com.expedia.bookings.creditcard.presentation.application.handler;

import android.content.Context;
import android.content.res.Resources;
import android.print.PrintAttributes;
import android.print.PrintDocumentAdapter;
import android.print.PrintJob;
import android.print.PrintManager;
import android.webkit.WebResourceRequest;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import com.expedia.bookings.creditcard.presentation.application.interfaces.WebViewFactory;
import com.expedia.bookings.creditcard.presentation.application.webview.PrinterWebViewFactory;
import com.expedia.cars.utils.CarsTestingTags;
import com.expedia.creditcard.C14239R;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: PrinterHandler.kt */
@Metadata(m122959d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u000e\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u0013J\u0010\u0010\u0014\u001a\u00020\u00112\u0006\u0010\u0015\u001a\u00020\tH\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R&\u0010\b\u001a\u0004\u0018\u00010\t8\u0006@\u0006X\u0087\u000e¢\u0006\u0014\n\u0000\u0012\u0004\b\n\u0010\u000b\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000f¨\u0006\u0016"}, m122960d2 = {"Lcom/expedia/bookings/creditcard/presentation/application/handler/PrinterHandler;", "", "context", "Landroid/content/Context;", "webViewFactory", "Lcom/expedia/bookings/creditcard/presentation/application/interfaces/WebViewFactory;", "<init>", "(Landroid/content/Context;Lcom/expedia/bookings/creditcard/presentation/application/interfaces/WebViewFactory;)V", "mWebView", "Landroid/webkit/WebView;", "getMWebView$annotations", "()V", "getMWebView", "()Landroid/webkit/WebView;", "setMWebView", "(Landroid/webkit/WebView;)V", "doWebViewPrint", "", "data", "", "createWebPrintJob", CarsTestingTags.WEB_VIEW, "project_travelocityRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public final class PrinterHandler {
    public static final int $stable = 8;

    @NotNull
    private final Context context;
    private WebView mWebView;

    @NotNull
    private final WebViewFactory webViewFactory;

    public PrinterHandler(@NotNull Context context, @NotNull WebViewFactory webViewFactory) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(webViewFactory, "webViewFactory");
        this.context = context;
        this.webViewFactory = webViewFactory;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void createWebPrintJob(WebView webView) throws Resources.NotFoundException {
        Object systemService = this.context.getSystemService("print");
        PrintManager printManager = systemService instanceof PrintManager ? (PrintManager) systemService : null;
        if (printManager != null) {
            String string = this.context.getResources().getString(C14239R.string.one_key_card_document_name);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            PrintDocumentAdapter printDocumentAdapterCreatePrintDocumentAdapter = webView.createPrintDocumentAdapter(string);
            Intrinsics.checkNotNullExpressionValue(printDocumentAdapterCreatePrintDocumentAdapter, "createPrintDocumentAdapter(...)");
            PrintJob printJobPrint = printManager.print(string, printDocumentAdapterCreatePrintDocumentAdapter, new PrintAttributes.Builder().build());
            if (printJobPrint.isCompleted() || printJobPrint.isFailed() || printJobPrint.isCancelled()) {
                this.mWebView = null;
            }
        }
    }

    public final void doWebViewPrint(@NotNull String data) {
        Intrinsics.checkNotNullParameter(data, "data");
        WebView webViewCreateWebView = this.webViewFactory.createWebView();
        webViewCreateWebView.setWebViewClient(new WebViewClient() { // from class: com.expedia.bookings.creditcard.presentation.application.handler.PrinterHandler$doWebViewPrint$1$1
            @Override // android.webkit.WebViewClient
            public void onPageFinished(WebView view, String url) throws Resources.NotFoundException {
                Intrinsics.checkNotNullParameter(view, "view");
                Intrinsics.checkNotNullParameter(url, "url");
                this.this$0.createWebPrintJob(view);
            }

            @Override // android.webkit.WebViewClient
            public boolean shouldOverrideUrlLoading(WebView view, WebResourceRequest request) {
                Intrinsics.checkNotNullParameter(view, "view");
                Intrinsics.checkNotNullParameter(request, "request");
                return false;
            }
        });
        webViewCreateWebView.loadDataWithBaseURL(null, data, "text/HTML", "UTF-8", null);
        this.mWebView = webViewCreateWebView;
    }

    public final WebView getMWebView() {
        return this.mWebView;
    }

    public final void setMWebView(WebView webView) {
        this.mWebView = webView;
    }

    public /* synthetic */ PrinterHandler(Context context, WebViewFactory webViewFactory, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i14 & 2) != 0 ? new PrinterWebViewFactory(context) : webViewFactory);
    }

    public static /* synthetic */ void getMWebView$annotations() {
    }
}
