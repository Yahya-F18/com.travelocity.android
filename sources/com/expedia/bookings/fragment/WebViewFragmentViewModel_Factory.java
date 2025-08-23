package com.expedia.bookings.fragment;

import com.expedia.analytics.legacy.branch.BranchTrackingProvider;
import com.expedia.bookings.androidcommon.checkout.WebViewHeaderProvider;
import com.expedia.bookings.androidcommon.cookiemanagement.CookieManagementRefactorFeatureController;
import com.expedia.bookings.androidcommon.cookiemanagement.webview.EGWebViewFeature;
import com.expedia.bookings.androidcommon.download.DownloadFileHelper;
import com.expedia.bookings.androidcommon.download.DownloadPermissionHelper;
import com.expedia.bookings.androidcommon.download.FileDownloadDispatcher;
import com.expedia.bookings.webview.EGWebViewProfileManager;
import com.expedia.bookings.webview.EGWebViewProvider;
import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes4.dex */
public final class WebViewFragmentViewModel_Factory implements InterfaceC86007c<WebViewFragmentViewModel> {
    private final InterfaceC83974a<BranchTrackingProvider> branchTrackingProvider;
    private final InterfaceC83974a<CookieManagementRefactorFeatureController> cookieFeatureControllerProvider;
    private final InterfaceC83974a<DownloadFileHelper> downloadFileHelperProvider;
    private final InterfaceC83974a<DownloadPermissionHelper> downloadPermissionHelperProvider;
    private final InterfaceC83974a<EGWebViewProvider> egWebViewProvider;
    private final InterfaceC83974a<FileDownloadDispatcher> fileDownloadDispatcherProvider;
    private final InterfaceC83974a<EGWebViewProfileManager> profileManagerProvider;
    private final InterfaceC83974a<EGWebViewFeature> webViewFeatureProvider;
    private final InterfaceC83974a<WebViewHeaderProvider> webViewHeaderProvider;

    public WebViewFragmentViewModel_Factory(InterfaceC83974a<DownloadFileHelper> interfaceC83974a, InterfaceC83974a<FileDownloadDispatcher> interfaceC83974a2, InterfaceC83974a<DownloadPermissionHelper> interfaceC83974a3, InterfaceC83974a<BranchTrackingProvider> interfaceC83974a4, InterfaceC83974a<WebViewHeaderProvider> interfaceC83974a5, InterfaceC83974a<CookieManagementRefactorFeatureController> interfaceC83974a6, InterfaceC83974a<EGWebViewProvider> interfaceC83974a7, InterfaceC83974a<EGWebViewProfileManager> interfaceC83974a8, InterfaceC83974a<EGWebViewFeature> interfaceC83974a9) {
        this.downloadFileHelperProvider = interfaceC83974a;
        this.fileDownloadDispatcherProvider = interfaceC83974a2;
        this.downloadPermissionHelperProvider = interfaceC83974a3;
        this.branchTrackingProvider = interfaceC83974a4;
        this.webViewHeaderProvider = interfaceC83974a5;
        this.cookieFeatureControllerProvider = interfaceC83974a6;
        this.egWebViewProvider = interfaceC83974a7;
        this.profileManagerProvider = interfaceC83974a8;
        this.webViewFeatureProvider = interfaceC83974a9;
    }

    public static WebViewFragmentViewModel_Factory create(InterfaceC83974a<DownloadFileHelper> interfaceC83974a, InterfaceC83974a<FileDownloadDispatcher> interfaceC83974a2, InterfaceC83974a<DownloadPermissionHelper> interfaceC83974a3, InterfaceC83974a<BranchTrackingProvider> interfaceC83974a4, InterfaceC83974a<WebViewHeaderProvider> interfaceC83974a5, InterfaceC83974a<CookieManagementRefactorFeatureController> interfaceC83974a6, InterfaceC83974a<EGWebViewProvider> interfaceC83974a7, InterfaceC83974a<EGWebViewProfileManager> interfaceC83974a8, InterfaceC83974a<EGWebViewFeature> interfaceC83974a9) {
        return new WebViewFragmentViewModel_Factory(interfaceC83974a, interfaceC83974a2, interfaceC83974a3, interfaceC83974a4, interfaceC83974a5, interfaceC83974a6, interfaceC83974a7, interfaceC83974a8, interfaceC83974a9);
    }

    public static WebViewFragmentViewModel newInstance(DownloadFileHelper downloadFileHelper, FileDownloadDispatcher fileDownloadDispatcher, DownloadPermissionHelper downloadPermissionHelper, BranchTrackingProvider branchTrackingProvider, WebViewHeaderProvider webViewHeaderProvider, CookieManagementRefactorFeatureController cookieManagementRefactorFeatureController, EGWebViewProvider eGWebViewProvider, EGWebViewProfileManager eGWebViewProfileManager, EGWebViewFeature eGWebViewFeature) {
        return new WebViewFragmentViewModel(downloadFileHelper, fileDownloadDispatcher, downloadPermissionHelper, branchTrackingProvider, webViewHeaderProvider, cookieManagementRefactorFeatureController, eGWebViewProvider, eGWebViewProfileManager, eGWebViewFeature);
    }

    @Override // xt3.InterfaceC83974a
    public WebViewFragmentViewModel get() {
        return newInstance(this.downloadFileHelperProvider.get(), this.fileDownloadDispatcherProvider.get(), this.downloadPermissionHelperProvider.get(), this.branchTrackingProvider.get(), this.webViewHeaderProvider.get(), this.cookieFeatureControllerProvider.get(), this.egWebViewProvider.get(), this.profileManagerProvider.get(), this.webViewFeatureProvider.get());
    }
}
