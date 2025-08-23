package com.expedia.account;

import com.expedia.account.handler.SignInTrackingHandler;
import com.expedia.account.signin.viewmodel.CreateAccountLayoutViewModel;
import com.expedia.account.tracking.SignInTracking;
import com.expedia.android.design.component.dialog.helper.UDSDialogDefaultHelper;
import com.expedia.bookings.androidcommon.utils.BrandNameSource;
import com.expedia.bookings.androidcommon.utils.UriProvider;
import com.expedia.bookings.androidcommon.utils.stringFetcher.StringSource;
import com.expedia.bookings.platformfeatures.systemevent.SystemEventLogger;
import com.expedia.bookings.utils.UDSDialogBuilder;
import com.expedia.bookings.utils.intent.IntentFactory;
import com.google.gson.C19427e;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: AccountViewViewModel.kt */
@Metadata(m122959d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b%\b\u0007\u0018\u00002\u00020\u0001Ba\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\r\u001a\u00020\f\u0012\u0006\u0010\u000f\u001a\u00020\u000e\u0012\u0006\u0010\u0011\u001a\u00020\u0010\u0012\u0006\u0010\u0013\u001a\u00020\u0012\u0012\u0006\u0010\u0015\u001a\u00020\u0014\u0012\u0006\u0010\u0017\u001a\u00020\u0016¢\u0006\u0004\b\u0018\u0010\u0019R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u001a\u001a\u0004\b\u001b\u0010\u001cR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u001d\u001a\u0004\b\u001e\u0010\u001fR\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u0007\u0010 \u001a\u0004\b!\u0010\"R\u0017\u0010\t\u001a\u00020\b8\u0006¢\u0006\f\n\u0004\b\t\u0010#\u001a\u0004\b$\u0010%R\u0017\u0010\u000b\u001a\u00020\n8\u0006¢\u0006\f\n\u0004\b\u000b\u0010&\u001a\u0004\b'\u0010(R\u0017\u0010\r\u001a\u00020\f8\u0006¢\u0006\f\n\u0004\b\r\u0010)\u001a\u0004\b*\u0010+R\u0017\u0010\u000f\u001a\u00020\u000e8\u0006¢\u0006\f\n\u0004\b\u000f\u0010,\u001a\u0004\b-\u0010.R\u0017\u0010\u0011\u001a\u00020\u00108\u0006¢\u0006\f\n\u0004\b\u0011\u0010/\u001a\u0004\b0\u00101R\u0017\u0010\u0013\u001a\u00020\u00128\u0006¢\u0006\f\n\u0004\b\u0013\u00102\u001a\u0004\b3\u00104R\u0017\u0010\u0015\u001a\u00020\u00148\u0006¢\u0006\f\n\u0004\b\u0015\u00105\u001a\u0004\b6\u00107R\u0017\u0010\u0017\u001a\u00020\u00168\u0006¢\u0006\f\n\u0004\b\u0017\u00108\u001a\u0004\b9\u0010:¨\u0006;"}, m122960d2 = {"Lcom/expedia/account/AccountViewViewModel;", "", "Lcom/expedia/bookings/utils/intent/IntentFactory;", "intentFactory", "Lcom/google/gson/e;", "gson", "Lcom/expedia/bookings/platformfeatures/systemevent/SystemEventLogger;", "systemEventLogger", "Lcom/expedia/account/handler/SignInTrackingHandler;", "trackingHandler", "Lcom/expedia/account/tracking/SignInTracking;", "signInTracking", "Lcom/expedia/bookings/androidcommon/utils/stringFetcher/StringSource;", "stringSource", "Lcom/expedia/bookings/androidcommon/utils/BrandNameSource;", "brandNameSource", "Lcom/expedia/bookings/utils/UDSDialogBuilder;", "udsDialogBuilder", "Lcom/expedia/android/design/component/dialog/helper/UDSDialogDefaultHelper;", "udsDialogHelperImpl", "Lcom/expedia/bookings/androidcommon/utils/UriProvider;", "uriProvider", "Lcom/expedia/account/signin/viewmodel/CreateAccountLayoutViewModel;", "createAccountLayoutViewModel", "<init>", "(Lcom/expedia/bookings/utils/intent/IntentFactory;Lcom/google/gson/e;Lcom/expedia/bookings/platformfeatures/systemevent/SystemEventLogger;Lcom/expedia/account/handler/SignInTrackingHandler;Lcom/expedia/account/tracking/SignInTracking;Lcom/expedia/bookings/androidcommon/utils/stringFetcher/StringSource;Lcom/expedia/bookings/androidcommon/utils/BrandNameSource;Lcom/expedia/bookings/utils/UDSDialogBuilder;Lcom/expedia/android/design/component/dialog/helper/UDSDialogDefaultHelper;Lcom/expedia/bookings/androidcommon/utils/UriProvider;Lcom/expedia/account/signin/viewmodel/CreateAccountLayoutViewModel;)V", "Lcom/expedia/bookings/utils/intent/IntentFactory;", "getIntentFactory", "()Lcom/expedia/bookings/utils/intent/IntentFactory;", "Lcom/google/gson/e;", "getGson", "()Lcom/google/gson/e;", "Lcom/expedia/bookings/platformfeatures/systemevent/SystemEventLogger;", "getSystemEventLogger", "()Lcom/expedia/bookings/platformfeatures/systemevent/SystemEventLogger;", "Lcom/expedia/account/handler/SignInTrackingHandler;", "getTrackingHandler", "()Lcom/expedia/account/handler/SignInTrackingHandler;", "Lcom/expedia/account/tracking/SignInTracking;", "getSignInTracking", "()Lcom/expedia/account/tracking/SignInTracking;", "Lcom/expedia/bookings/androidcommon/utils/stringFetcher/StringSource;", "getStringSource", "()Lcom/expedia/bookings/androidcommon/utils/stringFetcher/StringSource;", "Lcom/expedia/bookings/androidcommon/utils/BrandNameSource;", "getBrandNameSource", "()Lcom/expedia/bookings/androidcommon/utils/BrandNameSource;", "Lcom/expedia/bookings/utils/UDSDialogBuilder;", "getUdsDialogBuilder", "()Lcom/expedia/bookings/utils/UDSDialogBuilder;", "Lcom/expedia/android/design/component/dialog/helper/UDSDialogDefaultHelper;", "getUdsDialogHelperImpl", "()Lcom/expedia/android/design/component/dialog/helper/UDSDialogDefaultHelper;", "Lcom/expedia/bookings/androidcommon/utils/UriProvider;", "getUriProvider", "()Lcom/expedia/bookings/androidcommon/utils/UriProvider;", "Lcom/expedia/account/signin/viewmodel/CreateAccountLayoutViewModel;", "getCreateAccountLayoutViewModel", "()Lcom/expedia/account/signin/viewmodel/CreateAccountLayoutViewModel;", "AccountLib_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes3.dex */
public final class AccountViewViewModel {
    public static final int $stable = 8;

    @NotNull
    private final BrandNameSource brandNameSource;

    @NotNull
    private final CreateAccountLayoutViewModel createAccountLayoutViewModel;

    @NotNull
    private final C19427e gson;

    @NotNull
    private final IntentFactory intentFactory;

    @NotNull
    private final SignInTracking signInTracking;

    @NotNull
    private final StringSource stringSource;

    @NotNull
    private final SystemEventLogger systemEventLogger;

    @NotNull
    private final SignInTrackingHandler trackingHandler;

    @NotNull
    private final UDSDialogBuilder udsDialogBuilder;

    @NotNull
    private final UDSDialogDefaultHelper udsDialogHelperImpl;

    @NotNull
    private final UriProvider uriProvider;

    public AccountViewViewModel(@NotNull IntentFactory intentFactory, @NotNull C19427e gson, @NotNull SystemEventLogger systemEventLogger, @NotNull SignInTrackingHandler trackingHandler, @NotNull SignInTracking signInTracking, @NotNull StringSource stringSource, @NotNull BrandNameSource brandNameSource, @NotNull UDSDialogBuilder udsDialogBuilder, @NotNull UDSDialogDefaultHelper udsDialogHelperImpl, @NotNull UriProvider uriProvider, @NotNull CreateAccountLayoutViewModel createAccountLayoutViewModel) {
        Intrinsics.checkNotNullParameter(intentFactory, "intentFactory");
        Intrinsics.checkNotNullParameter(gson, "gson");
        Intrinsics.checkNotNullParameter(systemEventLogger, "systemEventLogger");
        Intrinsics.checkNotNullParameter(trackingHandler, "trackingHandler");
        Intrinsics.checkNotNullParameter(signInTracking, "signInTracking");
        Intrinsics.checkNotNullParameter(stringSource, "stringSource");
        Intrinsics.checkNotNullParameter(brandNameSource, "brandNameSource");
        Intrinsics.checkNotNullParameter(udsDialogBuilder, "udsDialogBuilder");
        Intrinsics.checkNotNullParameter(udsDialogHelperImpl, "udsDialogHelperImpl");
        Intrinsics.checkNotNullParameter(uriProvider, "uriProvider");
        Intrinsics.checkNotNullParameter(createAccountLayoutViewModel, "createAccountLayoutViewModel");
        this.intentFactory = intentFactory;
        this.gson = gson;
        this.systemEventLogger = systemEventLogger;
        this.trackingHandler = trackingHandler;
        this.signInTracking = signInTracking;
        this.stringSource = stringSource;
        this.brandNameSource = brandNameSource;
        this.udsDialogBuilder = udsDialogBuilder;
        this.udsDialogHelperImpl = udsDialogHelperImpl;
        this.uriProvider = uriProvider;
        this.createAccountLayoutViewModel = createAccountLayoutViewModel;
    }

    @NotNull
    public final BrandNameSource getBrandNameSource() {
        return this.brandNameSource;
    }

    @NotNull
    public final CreateAccountLayoutViewModel getCreateAccountLayoutViewModel() {
        return this.createAccountLayoutViewModel;
    }

    @NotNull
    public final C19427e getGson() {
        return this.gson;
    }

    @NotNull
    public final IntentFactory getIntentFactory() {
        return this.intentFactory;
    }

    @NotNull
    public final SignInTracking getSignInTracking() {
        return this.signInTracking;
    }

    @NotNull
    public final StringSource getStringSource() {
        return this.stringSource;
    }

    @NotNull
    public final SystemEventLogger getSystemEventLogger() {
        return this.systemEventLogger;
    }

    @NotNull
    public final SignInTrackingHandler getTrackingHandler() {
        return this.trackingHandler;
    }

    @NotNull
    public final UDSDialogBuilder getUdsDialogBuilder() {
        return this.udsDialogBuilder;
    }

    @NotNull
    public final UDSDialogDefaultHelper getUdsDialogHelperImpl() {
        return this.udsDialogHelperImpl;
    }

    @NotNull
    public final UriProvider getUriProvider() {
        return this.uriProvider;
    }
}
