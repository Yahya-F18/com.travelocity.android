package com.expedia.flights.shared.statemanagers;

import com.expedia.flights.shared.Screen;
import com.expediagroup.p150ui.platform.mojo.protocol.model.GraphQLAction;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import p415lq.ErrorMessaging;

/* compiled from: ErrorStateManager.kt */
@Metadata(m122959d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\n\n\u0002\u0010\b\n\u0002\b\b\b\u0007\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u0003B\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\t\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\t\u0010\bJ\u0011\u0010\u000b\u001a\u0004\u0018\u00010\nH\u0016¢\u0006\u0004\b\u000b\u0010\fJ\u001f\u0010\u0010\u001a\u0012\u0012\u0004\u0012\u00020\u000e\u0012\u0006\u0012\u0004\u0018\u00010\u000f\u0018\u00010\rH\u0016¢\u0006\u0004\b\u0010\u0010\u0011J\u000f\u0010\u0013\u001a\u00020\u0012H\u0016¢\u0006\u0004\b\u0013\u0010\u0014J\u001f\u0010\u0016\u001a\u0012\u0012\u0004\u0012\u00020\u000e\u0012\u0006\u0012\u0004\u0018\u00010\u000e\u0018\u00010\u0015H\u0016¢\u0006\u0004\b\u0016\u0010\u0017J\u000f\u0010\u0019\u001a\u00020\u0018H\u0016¢\u0006\u0004\b\u0019\u0010\u0005J\u000f\u0010\u001a\u001a\u00020\u0018H\u0016¢\u0006\u0004\b\u001a\u0010\u0005J9\u0010\u001e\u001a\u00020\u00182\u0006\u0010\u001b\u001a\u00020\u00122\b\u0010\u001c\u001a\u0004\u0018\u00010\n2\u0016\u0010\u001d\u001a\u0012\u0012\u0004\u0012\u00020\u000e\u0012\u0006\u0012\u0004\u0018\u00010\u000f\u0018\u00010\rH\u0016¢\u0006\u0004\b\u001e\u0010\u001fJ[\u0010\u001e\u001a\u00020\u00182\u0006\u0010\u001b\u001a\u00020\u00122\b\u0010\u001c\u001a\u0004\u0018\u00010\n2\b\u0010 \u001a\u0004\u0018\u00010\n2\u0016\u0010\u001d\u001a\u0012\u0012\u0004\u0012\u00020\u000e\u0012\u0006\u0012\u0004\u0018\u00010\u000f\u0018\u00010\r2\u0016\u0010!\u001a\u0012\u0012\u0004\u0012\u00020\u000e\u0012\u0006\u0012\u0004\u0018\u00010\u000e\u0018\u00010\u0015H\u0016¢\u0006\u0004\b\u001e\u0010\"R\u0016\u0010$\u001a\u00020#8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b$\u0010%R\u0016\u0010&\u001a\u00020#8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b&\u0010%R\u0018\u0010\u001c\u001a\u0004\u0018\u00010\n8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001c\u0010'R\u0018\u0010 \u001a\u0004\u0018\u00010\n8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b \u0010'R\u0016\u0010\u001b\u001a\u00020\u00128\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001b\u0010(R&\u0010\u001d\u001a\u0012\u0012\u0004\u0012\u00020\u000e\u0012\u0006\u0012\u0004\u0018\u00010\u000f\u0018\u00010\r8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001d\u0010)R&\u0010!\u001a\u0012\u0012\u0004\u0012\u00020\u000e\u0012\u0006\u0012\u0004\u0018\u00010\u000e\u0018\u00010\u00158\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b!\u0010*¨\u0006+"}, m122960d2 = {"Lcom/expedia/flights/shared/statemanagers/ErrorStateManager;", "Lcom/expedia/flights/shared/statemanagers/ErrorHandler;", "Lcom/expedia/flights/shared/statemanagers/ResultsErrorHandler;", "Lcom/expedia/flights/shared/statemanagers/RateDetailsErrorHandler;", "<init>", "()V", "", "canRetrySearch", "()Z", "canRetryDetails", "Llq/f1;", "getErrorData", "()Llq/f1;", "", "", "", "getExtensionData", "()Ljava/util/Map;", "Lcom/expedia/flights/shared/Screen;", "getScreenName", "()Lcom/expedia/flights/shared/Screen;", "Lkotlin/Pair;", "getPackagesErrorToolbarData", "()Lkotlin/Pair;", "", "resetResultsErrorRetryCount", "resetRateDetailsErrorRetryCount", "screen", "errorMessaging", GraphQLAction.JSON_PROPERTY_EXTENSIONS, "setErrorData", "(Lcom/expedia/flights/shared/Screen;Llq/f1;Ljava/util/Map;)V", "cachedErrorMessaging", "errorToolbarData", "(Lcom/expedia/flights/shared/Screen;Llq/f1;Llq/f1;Ljava/util/Map;Lkotlin/Pair;)V", "", "remainingResultsErrorRetryCount", "I", "remainingRateDetailsErrorRetryCount", "Llq/f1;", "Lcom/expedia/flights/shared/Screen;", "Ljava/util/Map;", "Lkotlin/Pair;", "flights_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public final class ErrorStateManager implements ErrorHandler, ResultsErrorHandler, RateDetailsErrorHandler {
    public static final int $stable = 8;
    private ErrorMessaging cachedErrorMessaging;
    private ErrorMessaging errorMessaging;
    private Pair<String, String> errorToolbarData;
    private Map<String, ? extends Object> extensions;
    private int remainingResultsErrorRetryCount = 3;
    private int remainingRateDetailsErrorRetryCount = 3;

    @NotNull
    private Screen screen = Screen.RESULTS;

    @Override // com.expedia.flights.shared.statemanagers.ErrorHandler
    public boolean canRetryDetails() {
        int i14 = this.remainingRateDetailsErrorRetryCount;
        if (i14 == 0) {
            this.remainingRateDetailsErrorRetryCount = 3;
            return false;
        }
        this.remainingRateDetailsErrorRetryCount = i14 - 1;
        return true;
    }

    @Override // com.expedia.flights.shared.statemanagers.ErrorHandler
    public boolean canRetrySearch() {
        int i14 = this.remainingResultsErrorRetryCount;
        if (i14 == 0) {
            this.remainingResultsErrorRetryCount = 3;
            return false;
        }
        this.remainingResultsErrorRetryCount = i14 - 1;
        return true;
    }

    @Override // com.expedia.flights.shared.statemanagers.ErrorFetcher
    public ErrorMessaging getErrorData() {
        ErrorMessaging errorMessaging = this.errorMessaging;
        return errorMessaging == null ? this.cachedErrorMessaging : errorMessaging;
    }

    @Override // com.expedia.flights.shared.statemanagers.ErrorFetcher
    public Map<String, Object> getExtensionData() {
        return this.extensions;
    }

    @Override // com.expedia.flights.shared.statemanagers.ErrorHandler
    public Pair<String, String> getPackagesErrorToolbarData() {
        return this.errorToolbarData;
    }

    @Override // com.expedia.flights.shared.statemanagers.ErrorHandler
    @NotNull
    /* renamed from: getScreenName, reason: from getter */
    public Screen getScreen() {
        return this.screen;
    }

    @Override // com.expedia.flights.shared.statemanagers.RateDetailsErrorHandler
    public void resetRateDetailsErrorRetryCount() {
        this.remainingRateDetailsErrorRetryCount = 3;
    }

    @Override // com.expedia.flights.shared.statemanagers.ResultsErrorHandler
    public void resetResultsErrorRetryCount() {
        this.remainingResultsErrorRetryCount = 3;
    }

    @Override // com.expedia.flights.shared.statemanagers.ResultsErrorHandler, com.expedia.flights.shared.statemanagers.RateDetailsErrorHandler
    public void setErrorData(@NotNull Screen screen, ErrorMessaging errorMessaging, Map<String, ? extends Object> extensions) {
        Intrinsics.checkNotNullParameter(screen, "screen");
        this.screen = screen;
        this.errorMessaging = errorMessaging;
        this.extensions = extensions;
    }

    @Override // com.expedia.flights.shared.statemanagers.ResultsErrorHandler
    public void setErrorData(@NotNull Screen screen, ErrorMessaging errorMessaging, ErrorMessaging cachedErrorMessaging, Map<String, ? extends Object> extensions, Pair<String, String> errorToolbarData) {
        Intrinsics.checkNotNullParameter(screen, "screen");
        this.screen = screen;
        this.errorMessaging = errorMessaging;
        this.cachedErrorMessaging = cachedErrorMessaging;
        this.extensions = extensions;
        this.errorToolbarData = errorToolbarData;
    }
}
