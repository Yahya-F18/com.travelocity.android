package com.expedia.p125lx.main;

import android.content.Intent;
import android.os.Build;
import android.os.Bundle;
import android.os.Parcelable;
import com.expedia.bookings.androidcommon.p071ui.AbstractAppCompatActivity;
import com.expedia.bookings.androidcommon.utils.C10637Ui;
import com.expedia.bookings.data.p075lx.LxSearchParams;
import com.expedia.bookings.extensions.DisposableExtensionsKt;
import com.expedia.bookings.utils.otto.Events;
import com.expedia.bookingservicing.cancelBooking.flight.utils.CancelUrlParams;
import com.expedia.p125lx.common.Constants;
import com.expedia.p125lx.common.LXNavigator;
import com.expedia.p125lx.common.SearchParamsInfo;
import com.expedia.p125lx.main.viewmodel.LXActivityViewModel;
import com.expedia.util.Optional;
import ir3.InterfaceC35457h;
import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import vt3.C78332b;
import xs3.C83961b;
import xs3.InterfaceC83962c;
import zs3.InterfaceC88517g;

/* compiled from: LXActivity.kt */
@Metadata(m122959d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u0000 *2\u00020\u0001:\u0001*B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0005\u0010\u0003J\u0017\u0010\b\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\b\u0010\tJ\u0019\u0010\f\u001a\u00020\u00042\b\u0010\u000b\u001a\u0004\u0018\u00010\nH\u0002¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000e\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u000e\u0010\u0003J\u0019\u0010\u0011\u001a\u00020\u00042\b\u0010\u0010\u001a\u0004\u0018\u00010\u000fH\u0014¢\u0006\u0004\b\u0011\u0010\u0012J\u0017\u0010\u0013\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0014¢\u0006\u0004\b\u0013\u0010\tJ\u000f\u0010\u0014\u001a\u00020\u0004H\u0014¢\u0006\u0004\b\u0014\u0010\u0003J\u000f\u0010\u0015\u001a\u00020\u0004H\u0014¢\u0006\u0004\b\u0015\u0010\u0003J\u000f\u0010\u0016\u001a\u00020\u0004H\u0014¢\u0006\u0004\b\u0016\u0010\u0003J\u0013\u0010\u0018\u001a\u00020\u0004*\u00020\u0017H\u0007¢\u0006\u0004\b\u0018\u0010\u0019J)\u0010\u001e\u001a\u00020\u00042\u0006\u0010\u001b\u001a\u00020\u001a2\u0006\u0010\u001c\u001a\u00020\u001a2\b\u0010\u001d\u001a\u0004\u0018\u00010\u0006H\u0015¢\u0006\u0004\b\u001e\u0010\u001fR\"\u0010!\u001a\u00020 8\u0006@\u0006X\u0086.¢\u0006\u0012\n\u0004\b!\u0010\"\u001a\u0004\b#\u0010$\"\u0004\b%\u0010&R\u0014\u0010(\u001a\u00020'8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b(\u0010)¨\u0006+"}, m122960d2 = {"Lcom/expedia/lx/main/LXActivity;", "Lcom/expedia/bookings/androidcommon/ui/AbstractAppCompatActivity;", "<init>", "()V", "", "setupStreams", "Landroid/content/Intent;", CancelUrlParams.intent, "handleNavigation", "(Landroid/content/Intent;)V", "Lcom/expedia/bookings/data/lx/LxSearchParams;", "searchParams", "navigateToSearch", "(Lcom/expedia/bookings/data/lx/LxSearchParams;)V", "navigateToResetSearch", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "(Landroid/os/Bundle;)V", "onNewIntent", "onResume", "onPause", "onDestroy", "Lcom/expedia/bookings/utils/otto/Events$FinishActivity;", "onFinishActivity", "(Lcom/expedia/bookings/utils/otto/Events$FinishActivity;)V", "", "requestCode", "resultCode", "data", "onActivityResult", "(IILandroid/content/Intent;)V", "Lcom/expedia/lx/main/viewmodel/LXActivityViewModel;", "viewModel", "Lcom/expedia/lx/main/viewmodel/LXActivityViewModel;", "getViewModel", "()Lcom/expedia/lx/main/viewmodel/LXActivityViewModel;", "setViewModel", "(Lcom/expedia/lx/main/viewmodel/LXActivityViewModel;)V", "Lxs3/b;", "compositeDisposable", "Lxs3/b;", "Companion", "lx_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes5.dex */
public final class LXActivity extends AbstractAppCompatActivity {

    @NotNull
    private final C83961b compositeDisposable = new C83961b();
    public LXActivityViewModel viewModel;

    /* renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;

    @NotNull
    private static final String ARG_SEARCH_PARAMS = Constants.ARG_SEARCH_PARAMS;

    /* compiled from: LXActivity.kt */
    @Metadata(m122959d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0014\u0010\u0004\u001a\u00020\u0005X\u0086D¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\b"}, m122960d2 = {"Lcom/expedia/lx/main/LXActivity$Companion;", "", "<init>", "()V", "ARG_SEARCH_PARAMS", "", "getARG_SEARCH_PARAMS", "()Ljava/lang/String;", "lx_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final String getARG_SEARCH_PARAMS() {
            return LXActivity.ARG_SEARCH_PARAMS;
        }

        private Companion() {
        }
    }

    private final void handleNavigation(Intent intent) {
        Object obj;
        if (intent.hasExtra(com.expedia.bookings.utils.Constants.SHOULD_SHOW_LX_SEARCH_FORM) && intent.getBooleanExtra(com.expedia.bookings.utils.Constants.SHOULD_SHOW_LX_SEARCH_FORM, false)) {
            navigateToResetSearch();
            return;
        }
        C78332b<Optional<SearchParamsInfo>> externalSearchParamStream = getViewModel().getLxPresenterViewModel().getExternalSearchParamStream();
        String str = ARG_SEARCH_PARAMS;
        if (Build.VERSION.SDK_INT >= 33) {
            obj = (Parcelable) intent.getParcelableExtra(str, SearchParamsInfo.class);
        } else {
            Parcelable parcelableExtra = intent.getParcelableExtra(str);
            if (!(parcelableExtra instanceof SearchParamsInfo)) {
                parcelableExtra = null;
            }
            obj = (SearchParamsInfo) parcelableExtra;
        }
        externalSearchParamStream.onNext(new Optional<>(obj));
    }

    private final void navigateToResetSearch() {
        getViewModel().getSearchFormHelper().setActivitySearchParams(null);
        LXNavigator.DefaultImpls.goToSearch$default(getViewModel().getLxDependencySource().getNavigator(), this, null, null, 0, false, 16, null);
    }

    private final void navigateToSearch(LxSearchParams searchParams) {
        LXNavigator.DefaultImpls.goToSearch$default(getViewModel().getLxDependencySource().getNavigator(), this, searchParams, null, 0, false, 16, null);
    }

    private final void setupStreams() {
        InterfaceC83962c interfaceC83962cSubscribe = getViewModel().getLxPresenterViewModel().getCloseActivityStream().subscribe(new InterfaceC88517g() { // from class: com.expedia.lx.main.LXActivity.setupStreams.1
            @Override // zs3.InterfaceC88517g
            public final void accept(Unit unit) {
                LXActivity.this.finish();
            }
        });
        Intrinsics.checkNotNullExpressionValue(interfaceC83962cSubscribe, "subscribe(...)");
        DisposableExtensionsKt.addTo(interfaceC83962cSubscribe, this.compositeDisposable);
        InterfaceC83962c interfaceC83962cSubscribe2 = getViewModel().getLxPresenterViewModel().getGoToSearchResultsStream().subscribe(new InterfaceC88517g() { // from class: com.expedia.lx.main.LXActivity.setupStreams.2
            @Override // zs3.InterfaceC88517g
            public final void accept(Optional<SearchParamsInfo> optional) {
                LXActivity.this.getViewModel().getLxDependencySource().getNavigator().goToLXResults(LXActivity.this, optional.getValue(), null, LXActivity.this.getIntent().getBooleanExtra(com.expedia.bookings.utils.Constants.SHOW_CLOSE_BUTTON, false), 0);
            }
        });
        Intrinsics.checkNotNullExpressionValue(interfaceC83962cSubscribe2, "subscribe(...)");
        DisposableExtensionsKt.addTo(interfaceC83962cSubscribe2, this.compositeDisposable);
    }

    @NotNull
    public final LXActivityViewModel getViewModel() {
        LXActivityViewModel lXActivityViewModel = this.viewModel;
        if (lXActivityViewModel != null) {
            return lXActivityViewModel;
        }
        Intrinsics.m123828w("viewModel");
        return null;
    }

    @Override // androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, android.app.Activity
    @Deprecated
    public void onActivityResult(int requestCode, int resultCode, Intent data) {
        Parcelable parcelable;
        Parcelable parcelable2;
        super.onActivityResult(requestCode, resultCode, data);
        if (requestCode == 201) {
            if (resultCode == 202) {
                navigateToSearch(null);
                return;
            }
            return;
        }
        if (requestCode != 300) {
            if (requestCode != 400) {
                return;
            }
            if (resultCode == 303) {
                finish();
                return;
            }
            if (resultCode == 401 && data != null) {
                String str = ARG_SEARCH_PARAMS;
                if (Build.VERSION.SDK_INT >= 33) {
                    parcelable2 = (Parcelable) data.getParcelableExtra(str, SearchParamsInfo.class);
                } else {
                    Parcelable parcelableExtra = data.getParcelableExtra(str);
                    parcelable2 = (SearchParamsInfo) (parcelableExtra instanceof SearchParamsInfo ? parcelableExtra : null);
                }
                SearchParamsInfo searchParamsInfo = (SearchParamsInfo) parcelable2;
                if (searchParamsInfo != null) {
                    getViewModel().getLxPresenterViewModel().getExternalSearchParamStream().onNext(new Optional<>(searchParamsInfo));
                    return;
                }
                return;
            }
            return;
        }
        if (resultCode == 0) {
            finish();
            return;
        }
        if (resultCode != 202) {
            if (resultCode == 402) {
                if (data != null) {
                    String str2 = ARG_SEARCH_PARAMS;
                    if (Build.VERSION.SDK_INT >= 33) {
                        parcelable = (Parcelable) data.getParcelableExtra(str2, SearchParamsInfo.class);
                    } else {
                        Parcelable parcelableExtra2 = data.getParcelableExtra(str2);
                        parcelable = (SearchParamsInfo) (parcelableExtra2 instanceof SearchParamsInfo ? parcelableExtra2 : null);
                    }
                    SearchParamsInfo searchParamsInfo2 = (SearchParamsInfo) parcelable;
                    if (searchParamsInfo2 != null) {
                        try {
                            navigateToSearch(getViewModel().getLXSearchParams(searchParamsInfo2));
                        } catch (IllegalArgumentException unused) {
                        }
                    }
                }
                finish();
                return;
            }
            if (resultCode != 301) {
                if (resultCode != 302) {
                    return;
                }
                finish();
                return;
            }
        }
        navigateToSearch(null);
    }

    @Override // com.expedia.bookings.androidcommon.p071ui.AbstractAppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setupStreams();
        Intent intent = getIntent();
        Intrinsics.checkNotNullExpressionValue(intent, "getIntent(...)");
        handleNavigation(intent);
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onDestroy() {
        this.compositeDisposable.m264282e();
        super.onDestroy();
    }

    @InterfaceC35457h
    public final void onFinishActivity(@NotNull Events.FinishActivity finishActivity) {
        Intrinsics.checkNotNullParameter(finishActivity, "<this>");
        finish();
    }

    @Override // androidx.view.ComponentActivity, android.app.Activity
    public void onNewIntent(@NotNull Intent intent) {
        Intrinsics.checkNotNullParameter(intent, "intent");
        super.onNewIntent(intent);
        handleNavigation(intent);
    }

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onPause() {
        super.onPause();
        Events.unregister(this);
        if (isFinishing()) {
            return;
        }
        C10637Ui.hideKeyboard(this);
    }

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onResume() throws IllegalAccessException, IllegalArgumentException {
        super.onResume();
        Events.register(this);
    }

    public final void setViewModel(@NotNull LXActivityViewModel lXActivityViewModel) {
        Intrinsics.checkNotNullParameter(lXActivityViewModel, "<set-?>");
        this.viewModel = lXActivityViewModel;
    }
}
