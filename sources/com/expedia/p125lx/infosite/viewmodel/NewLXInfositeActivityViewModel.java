package com.expedia.p125lx.infosite.viewmodel;

import com.expedia.p125lx.checkout.LXCreateTripViewModel;
import com.expedia.p125lx.checkout.LXWebCheckoutViewViewModel;
import com.expedia.p125lx.dependency.LXDependencySource;
import com.expedia.p125lx.infosite.LXDetailManager;
import kotlin.Metadata;
import kotlin.Unit;
import org.jetbrains.annotations.NotNull;
import vt3.C78332b;
import xs3.C83961b;

/* compiled from: NewLXInfositeActivityViewModel.kt */
@Metadata(m122959d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0010\bf\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\u0003\u0010\u0004J\u000f\u0010\u0005\u001a\u00020\u0002H&¢\u0006\u0004\b\u0005\u0010\u0004J\u0017\u0010\b\u001a\u00020\u00022\u0006\u0010\u0007\u001a\u00020\u0006H&¢\u0006\u0004\b\b\u0010\tR\u0014\u0010\r\u001a\u00020\n8&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u000b\u0010\fR\u001a\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00060\u000e8&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u000f\u0010\u0010R\u0014\u0010\u0015\u001a\u00020\u00128&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0013\u0010\u0014R\u0014\u0010\u0019\u001a\u00020\u00168&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0017\u0010\u0018R\u0014\u0010\u001d\u001a\u00020\u001a8&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u001b\u0010\u001cR\u0014\u0010!\u001a\u00020\u001e8&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u001f\u0010 R\u001a\u0010#\u001a\b\u0012\u0004\u0012\u00020\u00020\u000e8&X¦\u0004¢\u0006\u0006\u001a\u0004\b\"\u0010\u0010R\u001a\u0010%\u001a\b\u0012\u0004\u0012\u00020\u00020\u000e8&X¦\u0004¢\u0006\u0006\u001a\u0004\b$\u0010\u0010R\u001a\u0010'\u001a\b\u0012\u0004\u0012\u00020\u00020\u000e8&X¦\u0004¢\u0006\u0006\u001a\u0004\b&\u0010\u0010R\u001a\u0010)\u001a\b\u0012\u0004\u0012\u00020\u00020\u000e8&X¦\u0004¢\u0006\u0006\u001a\u0004\b(\u0010\u0010R\u001a\u0010+\u001a\b\u0012\u0004\u0012\u00020\u00020\u000e8&X¦\u0004¢\u0006\u0006\u001a\u0004\b*\u0010\u0010R\u001a\u0010-\u001a\b\u0012\u0004\u0012\u00020\u00020\u000e8&X¦\u0004¢\u0006\u0006\u001a\u0004\b,\u0010\u0010¨\u0006."}, m122960d2 = {"Lcom/expedia/lx/infosite/viewmodel/NewLXInfositeActivityViewModel;", "", "", "handleSharedUiOfferBookAction", "()V", "setUpWebCheckoutView", "", "bookedTripID", "showConfirmationScreen", "(Ljava/lang/String;)V", "Lcom/expedia/lx/dependency/LXDependencySource;", "getLxDependencySource", "()Lcom/expedia/lx/dependency/LXDependencySource;", "lxDependencySource", "Lvt3/b;", "getPrepareCreateTripResponseStream", "()Lvt3/b;", "prepareCreateTripResponseStream", "Lcom/expedia/lx/checkout/LXCreateTripViewModel;", "getLxCreateTripViewModel", "()Lcom/expedia/lx/checkout/LXCreateTripViewModel;", "lxCreateTripViewModel", "Lcom/expedia/lx/checkout/LXWebCheckoutViewViewModel;", "getWebCheckoutViewModel", "()Lcom/expedia/lx/checkout/LXWebCheckoutViewViewModel;", "webCheckoutViewModel", "Lxs3/b;", "getCompositeDisposable", "()Lxs3/b;", "compositeDisposable", "Lcom/expedia/lx/infosite/LXDetailManager;", "getLxDetailsManager", "()Lcom/expedia/lx/infosite/LXDetailManager;", "lxDetailsManager", "getPrepareWebCKOLoadingOverlayStream", "prepareWebCKOLoadingOverlayStream", "getShowNoInternetRetryDialogStream", "showNoInternetRetryDialogStream", "getCloseWebCheckoutViewStream", "closeWebCheckoutViewStream", "getBackClickStream", "backClickStream", "getBlankViewStream", "blankViewStream", "getShowSearchFormStream", "showSearchFormStream", "lx_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public interface NewLXInfositeActivityViewModel {
    @NotNull
    C78332b<Unit> getBackClickStream();

    @NotNull
    C78332b<Unit> getBlankViewStream();

    @NotNull
    C78332b<Unit> getCloseWebCheckoutViewStream();

    @NotNull
    C83961b getCompositeDisposable();

    @NotNull
    LXCreateTripViewModel getLxCreateTripViewModel();

    @NotNull
    LXDependencySource getLxDependencySource();

    @NotNull
    LXDetailManager getLxDetailsManager();

    @NotNull
    C78332b<String> getPrepareCreateTripResponseStream();

    @NotNull
    C78332b<Unit> getPrepareWebCKOLoadingOverlayStream();

    @NotNull
    C78332b<Unit> getShowNoInternetRetryDialogStream();

    @NotNull
    C78332b<Unit> getShowSearchFormStream();

    @NotNull
    LXWebCheckoutViewViewModel getWebCheckoutViewModel();

    void handleSharedUiOfferBookAction();

    void setUpWebCheckoutView();

    void showConfirmationScreen(@NotNull String bookedTripID);
}
