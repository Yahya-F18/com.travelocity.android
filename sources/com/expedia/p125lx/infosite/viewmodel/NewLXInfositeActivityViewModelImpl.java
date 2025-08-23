package com.expedia.p125lx.infosite.viewmodel;

import com.expedia.bookings.extensions.DisposableExtensionsKt;
import com.expedia.p125lx.checkout.LXCreateTripViewModel;
import com.expedia.p125lx.checkout.LXWebCheckoutViewViewModel;
import com.expedia.p125lx.dependency.LXDependencySource;
import com.expedia.p125lx.infosite.LXDetailManager;
import com.google.gson.C19436n;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import vt3.C78332b;
import xs3.C83961b;
import xs3.InterfaceC83962c;
import zs3.InterfaceC88517g;

/* compiled from: NewLXInfositeActivityViewModelImpl.kt */
@Metadata(m122959d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0011\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\t\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\t\u0010\bJ\u0017\u0010\f\u001a\u00020\u00062\u0006\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\f\u0010\rR\u001a\u0010\u0003\u001a\u00020\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010R(\u0010\u0013\u001a\u0010\u0012\f\u0012\n \u0012*\u0004\u0018\u00010\n0\n0\u00118\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016R\u001b\u0010\u001c\u001a\u00020\u00178VX\u0096\u0084\u0002¢\u0006\f\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u001a\u0010\u001bR\u001b\u0010!\u001a\u00020\u001d8VX\u0096\u0084\u0002¢\u0006\f\n\u0004\b\u001e\u0010\u0019\u001a\u0004\b\u001f\u0010 R\u001a\u0010#\u001a\u00020\"8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b#\u0010$\u001a\u0004\b%\u0010&R\u001b\u0010+\u001a\u00020'8VX\u0096\u0084\u0002¢\u0006\f\n\u0004\b(\u0010\u0019\u001a\u0004\b)\u0010*R(\u0010,\u001a\u0010\u0012\f\u0012\n \u0012*\u0004\u0018\u00010\u00060\u00060\u00118\u0016X\u0096\u0004¢\u0006\f\n\u0004\b,\u0010\u0014\u001a\u0004\b-\u0010\u0016R(\u0010.\u001a\u0010\u0012\f\u0012\n \u0012*\u0004\u0018\u00010\u00060\u00060\u00118\u0016X\u0096\u0004¢\u0006\f\n\u0004\b.\u0010\u0014\u001a\u0004\b/\u0010\u0016R(\u00100\u001a\u0010\u0012\f\u0012\n \u0012*\u0004\u0018\u00010\u00060\u00060\u00118\u0016X\u0096\u0004¢\u0006\f\n\u0004\b0\u0010\u0014\u001a\u0004\b1\u0010\u0016R(\u00102\u001a\u0010\u0012\f\u0012\n \u0012*\u0004\u0018\u00010\u00060\u00060\u00118\u0016X\u0096\u0004¢\u0006\f\n\u0004\b2\u0010\u0014\u001a\u0004\b3\u0010\u0016R(\u00104\u001a\u0010\u0012\f\u0012\n \u0012*\u0004\u0018\u00010\u00060\u00060\u00118\u0016X\u0096\u0004¢\u0006\f\n\u0004\b4\u0010\u0014\u001a\u0004\b5\u0010\u0016R(\u00106\u001a\u0010\u0012\f\u0012\n \u0012*\u0004\u0018\u00010\u00060\u00060\u00118\u0016X\u0096\u0004¢\u0006\f\n\u0004\b6\u0010\u0014\u001a\u0004\b7\u0010\u0016¨\u00068"}, m122960d2 = {"Lcom/expedia/lx/infosite/viewmodel/NewLXInfositeActivityViewModelImpl;", "Lcom/expedia/lx/infosite/viewmodel/NewLXInfositeActivityViewModel;", "Lcom/expedia/lx/dependency/LXDependencySource;", "lxDependencySource", "<init>", "(Lcom/expedia/lx/dependency/LXDependencySource;)V", "", "handleSharedUiOfferBookAction", "()V", "setUpWebCheckoutView", "", "bookedTripID", "showConfirmationScreen", "(Ljava/lang/String;)V", "Lcom/expedia/lx/dependency/LXDependencySource;", "getLxDependencySource", "()Lcom/expedia/lx/dependency/LXDependencySource;", "Lvt3/b;", "kotlin.jvm.PlatformType", "prepareCreateTripResponseStream", "Lvt3/b;", "getPrepareCreateTripResponseStream", "()Lvt3/b;", "Lcom/expedia/lx/checkout/LXCreateTripViewModel;", "lxCreateTripViewModel$delegate", "Lkotlin/Lazy;", "getLxCreateTripViewModel", "()Lcom/expedia/lx/checkout/LXCreateTripViewModel;", "lxCreateTripViewModel", "Lcom/expedia/lx/checkout/LXWebCheckoutViewViewModel;", "webCheckoutViewModel$delegate", "getWebCheckoutViewModel", "()Lcom/expedia/lx/checkout/LXWebCheckoutViewViewModel;", "webCheckoutViewModel", "Lxs3/b;", "compositeDisposable", "Lxs3/b;", "getCompositeDisposable", "()Lxs3/b;", "Lcom/expedia/lx/infosite/LXDetailManager;", "lxDetailsManager$delegate", "getLxDetailsManager", "()Lcom/expedia/lx/infosite/LXDetailManager;", "lxDetailsManager", "prepareWebCKOLoadingOverlayStream", "getPrepareWebCKOLoadingOverlayStream", "showNoInternetRetryDialogStream", "getShowNoInternetRetryDialogStream", "closeWebCheckoutViewStream", "getCloseWebCheckoutViewStream", "backClickStream", "getBackClickStream", "blankViewStream", "getBlankViewStream", "showSearchFormStream", "getShowSearchFormStream", "lx_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public final class NewLXInfositeActivityViewModelImpl implements NewLXInfositeActivityViewModel {
    public static final int $stable = 8;

    @NotNull
    private final C78332b<Unit> backClickStream;

    @NotNull
    private final C78332b<Unit> blankViewStream;

    @NotNull
    private final C78332b<Unit> closeWebCheckoutViewStream;

    @NotNull
    private final C83961b compositeDisposable;

    /* renamed from: lxCreateTripViewModel$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy lxCreateTripViewModel;

    @NotNull
    private final LXDependencySource lxDependencySource;

    /* renamed from: lxDetailsManager$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy lxDetailsManager;

    @NotNull
    private final C78332b<String> prepareCreateTripResponseStream;

    @NotNull
    private final C78332b<Unit> prepareWebCKOLoadingOverlayStream;

    @NotNull
    private final C78332b<Unit> showNoInternetRetryDialogStream;

    @NotNull
    private final C78332b<Unit> showSearchFormStream;

    /* renamed from: webCheckoutViewModel$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy webCheckoutViewModel;

    public NewLXInfositeActivityViewModelImpl(@NotNull LXDependencySource lxDependencySource) {
        Intrinsics.checkNotNullParameter(lxDependencySource, "lxDependencySource");
        this.lxDependencySource = lxDependencySource;
        C78332b<String> c78332bM246056c = C78332b.m246056c();
        Intrinsics.checkNotNullExpressionValue(c78332bM246056c, "create(...)");
        this.prepareCreateTripResponseStream = c78332bM246056c;
        this.lxCreateTripViewModel = LazyKt__LazyJVMKt.m122956b(new Function0() { // from class: com.expedia.lx.infosite.viewmodel.z
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return NewLXInfositeActivityViewModelImpl.lxCreateTripViewModel_delegate$lambda$0(this.f53276d);
            }
        });
        this.webCheckoutViewModel = LazyKt__LazyJVMKt.m122956b(new Function0() { // from class: com.expedia.lx.infosite.viewmodel.a0
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return NewLXInfositeActivityViewModelImpl.webCheckoutViewModel_delegate$lambda$1(this.f53250d);
            }
        });
        this.compositeDisposable = new C83961b();
        this.lxDetailsManager = LazyKt__LazyJVMKt.m122956b(new Function0() { // from class: com.expedia.lx.infosite.viewmodel.b0
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return NewLXInfositeActivityViewModelImpl.lxDetailsManager_delegate$lambda$2(this.f53252d);
            }
        });
        C78332b<Unit> c78332bM246056c2 = C78332b.m246056c();
        Intrinsics.checkNotNullExpressionValue(c78332bM246056c2, "create(...)");
        this.prepareWebCKOLoadingOverlayStream = c78332bM246056c2;
        C78332b<Unit> c78332bM246056c3 = C78332b.m246056c();
        Intrinsics.checkNotNullExpressionValue(c78332bM246056c3, "create(...)");
        this.showNoInternetRetryDialogStream = c78332bM246056c3;
        C78332b<Unit> c78332bM246056c4 = C78332b.m246056c();
        Intrinsics.checkNotNullExpressionValue(c78332bM246056c4, "create(...)");
        this.closeWebCheckoutViewStream = c78332bM246056c4;
        C78332b<Unit> c78332bM246056c5 = C78332b.m246056c();
        Intrinsics.checkNotNullExpressionValue(c78332bM246056c5, "create(...)");
        this.backClickStream = c78332bM246056c5;
        C78332b<Unit> c78332bM246056c6 = C78332b.m246056c();
        Intrinsics.checkNotNullExpressionValue(c78332bM246056c6, "create(...)");
        this.blankViewStream = c78332bM246056c6;
        C78332b<Unit> c78332bM246056c7 = C78332b.m246056c();
        Intrinsics.checkNotNullExpressionValue(c78332bM246056c7, "create(...)");
        this.showSearchFormStream = c78332bM246056c7;
        handleSharedUiOfferBookAction();
        setUpWebCheckoutView();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final LXCreateTripViewModel lxCreateTripViewModel_delegate$lambda$0(NewLXInfositeActivityViewModelImpl newLXInfositeActivityViewModelImpl) {
        return new LXCreateTripViewModel(newLXInfositeActivityViewModelImpl.getLxDependencySource());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final LXDetailManager lxDetailsManager_delegate$lambda$2(NewLXInfositeActivityViewModelImpl newLXInfositeActivityViewModelImpl) {
        return new LXDetailManager(newLXInfositeActivityViewModelImpl.getLxDependencySource());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final LXWebCheckoutViewViewModel webCheckoutViewModel_delegate$lambda$1(NewLXInfositeActivityViewModelImpl newLXInfositeActivityViewModelImpl) {
        LXWebCheckoutViewViewModel lXWebCheckoutViewViewModel = new LXWebCheckoutViewViewModel(newLXInfositeActivityViewModelImpl.getLxDependencySource(), newLXInfositeActivityViewModelImpl.getLxCreateTripViewModel());
        lXWebCheckoutViewViewModel.setup();
        return lXWebCheckoutViewViewModel;
    }

    @Override // com.expedia.p125lx.infosite.viewmodel.NewLXInfositeActivityViewModel
    @NotNull
    public C78332b<Unit> getBackClickStream() {
        return this.backClickStream;
    }

    @Override // com.expedia.p125lx.infosite.viewmodel.NewLXInfositeActivityViewModel
    @NotNull
    public C78332b<Unit> getBlankViewStream() {
        return this.blankViewStream;
    }

    @Override // com.expedia.p125lx.infosite.viewmodel.NewLXInfositeActivityViewModel
    @NotNull
    public C78332b<Unit> getCloseWebCheckoutViewStream() {
        return this.closeWebCheckoutViewStream;
    }

    @Override // com.expedia.p125lx.infosite.viewmodel.NewLXInfositeActivityViewModel
    @NotNull
    public C83961b getCompositeDisposable() {
        return this.compositeDisposable;
    }

    @Override // com.expedia.p125lx.infosite.viewmodel.NewLXInfositeActivityViewModel
    @NotNull
    public LXCreateTripViewModel getLxCreateTripViewModel() {
        return (LXCreateTripViewModel) this.lxCreateTripViewModel.getValue();
    }

    @Override // com.expedia.p125lx.infosite.viewmodel.NewLXInfositeActivityViewModel
    @NotNull
    public LXDependencySource getLxDependencySource() {
        return this.lxDependencySource;
    }

    @Override // com.expedia.p125lx.infosite.viewmodel.NewLXInfositeActivityViewModel
    @NotNull
    public LXDetailManager getLxDetailsManager() {
        return (LXDetailManager) this.lxDetailsManager.getValue();
    }

    @Override // com.expedia.p125lx.infosite.viewmodel.NewLXInfositeActivityViewModel
    @NotNull
    public C78332b<String> getPrepareCreateTripResponseStream() {
        return this.prepareCreateTripResponseStream;
    }

    @Override // com.expedia.p125lx.infosite.viewmodel.NewLXInfositeActivityViewModel
    @NotNull
    public C78332b<Unit> getPrepareWebCKOLoadingOverlayStream() {
        return this.prepareWebCKOLoadingOverlayStream;
    }

    @Override // com.expedia.p125lx.infosite.viewmodel.NewLXInfositeActivityViewModel
    @NotNull
    public C78332b<Unit> getShowNoInternetRetryDialogStream() {
        return this.showNoInternetRetryDialogStream;
    }

    @Override // com.expedia.p125lx.infosite.viewmodel.NewLXInfositeActivityViewModel
    @NotNull
    public C78332b<Unit> getShowSearchFormStream() {
        return this.showSearchFormStream;
    }

    @Override // com.expedia.p125lx.infosite.viewmodel.NewLXInfositeActivityViewModel
    @NotNull
    public LXWebCheckoutViewViewModel getWebCheckoutViewModel() {
        return (LXWebCheckoutViewViewModel) this.webCheckoutViewModel.getValue();
    }

    @Override // com.expedia.p125lx.infosite.viewmodel.NewLXInfositeActivityViewModel
    public void handleSharedUiOfferBookAction() {
        InterfaceC83962c interfaceC83962cSubscribe = getPrepareCreateTripResponseStream().subscribe(new InterfaceC88517g() { // from class: com.expedia.lx.infosite.viewmodel.NewLXInfositeActivityViewModelImpl.handleSharedUiOfferBookAction.1
            @Override // zs3.InterfaceC88517g
            public final void accept(String str) {
                if (str == null || StringsKt.m130339n0(str)) {
                    return;
                }
                NewLXInfositeActivityViewModelImpl.this.getLxCreateTripViewModel().getCreateTripObjectStream().onNext(new C19436n().m53979a(str).m53956k());
                C78332b<Unit> prepareWebCKOLoadingOverlayStream = NewLXInfositeActivityViewModelImpl.this.getPrepareWebCKOLoadingOverlayStream();
                Unit unit = Unit.f159932a;
                prepareWebCKOLoadingOverlayStream.onNext(unit);
                NewLXInfositeActivityViewModelImpl.this.getWebCheckoutViewModel().doCreateTrip();
                NewLXInfositeActivityViewModelImpl.this.getLxDetailsManager().getCreateTripLoadingVisibilityStream().onNext(Boolean.FALSE);
                NewLXInfositeActivityViewModelImpl.this.getLxDetailsManager().getShowWebCheckoutView().onNext(unit);
            }
        });
        Intrinsics.checkNotNullExpressionValue(interfaceC83962cSubscribe, "subscribe(...)");
        DisposableExtensionsKt.addTo(interfaceC83962cSubscribe, getCompositeDisposable());
    }

    @Override // com.expedia.p125lx.infosite.viewmodel.NewLXInfositeActivityViewModel
    public void setUpWebCheckoutView() {
        getWebCheckoutViewModel().getLxCreateTripViewModel().getNoNetworkObservable().subscribe(getShowNoInternetRetryDialogStream());
        getWebCheckoutViewModel().getCloseView().subscribe(getCloseWebCheckoutViewStream());
        getWebCheckoutViewModel().getBackObservable().subscribe(getBackClickStream());
        getWebCheckoutViewModel().getBlankViewObservable().subscribe(getBlankViewStream());
        getWebCheckoutViewModel().getShowNativeSearchObservable().subscribe(getShowSearchFormStream());
        getCompositeDisposable().mo25118a(getWebCheckoutViewModel().getFetchItinObservable().subscribe(new InterfaceC88517g() { // from class: com.expedia.lx.infosite.viewmodel.NewLXInfositeActivityViewModelImpl.setUpWebCheckoutView.1
            @Override // zs3.InterfaceC88517g
            public final void accept(String str) {
                NewLXInfositeActivityViewModelImpl newLXInfositeActivityViewModelImpl = NewLXInfositeActivityViewModelImpl.this;
                Intrinsics.m123812g(str);
                newLXInfositeActivityViewModelImpl.showConfirmationScreen(str);
            }
        }));
        getWebCheckoutViewModel().getLxCreateTripViewModel().getDisplayErrorAlert().subscribe(getLxDetailsManager().getDisplayErrorAlertDialog());
    }

    @Override // com.expedia.p125lx.infosite.viewmodel.NewLXInfositeActivityViewModel
    public void showConfirmationScreen(@NotNull String bookedTripID) {
        Intrinsics.checkNotNullParameter(bookedTripID, "bookedTripID");
        if (getWebCheckoutViewModel().getWebViewConfirmationUtils().getWebConfirmationShown()) {
            return;
        }
        getWebCheckoutViewModel().getConfirmationTripIdObservable().onNext(bookedTripID);
    }
}
