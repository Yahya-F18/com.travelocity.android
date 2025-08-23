package com.expedia.bookings.http;

import com.expedia.bookings.data.tnl.TnLMVTValue;
import com.expedia.bookings.platformfeatures.utils.SessionCookieController;
import com.expedia.bookings.tnl.TnLEvaluator;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* compiled from: SessionCookieControllerImpl.kt */
@Metadata(m122959d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\b\u0010\n\u001a\u00020\u000bH\u0016J\b\u0010\f\u001a\u00020\u000bH\u0016J\b\u0010\r\u001a\u00020\u000bH\u0016R\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\t¨\u0006\u000e"}, m122960d2 = {"Lcom/expedia/bookings/http/SessionCookieControllerImpl;", "Lcom/expedia/bookings/platformfeatures/utils/SessionCookieController;", "<init>", "()V", "tnLEvaluator", "Lcom/expedia/bookings/tnl/TnLEvaluator;", "getTnLEvaluator", "()Lcom/expedia/bookings/tnl/TnLEvaluator;", "setTnLEvaluator", "(Lcom/expedia/bookings/tnl/TnLEvaluator;)V", "shouldLog", "", "shouldLogSessionTokenEncoding", "shouldLogDuplicateSessionTokenInRequest", "project_travelocityRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public final class SessionCookieControllerImpl implements SessionCookieController {
    private static TnLEvaluator tnLEvaluator;

    @NotNull
    public static final SessionCookieControllerImpl INSTANCE = new SessionCookieControllerImpl();
    public static final int $stable = 8;

    private SessionCookieControllerImpl() {
    }

    public final TnLEvaluator getTnLEvaluator() {
        return tnLEvaluator;
    }

    public final void setTnLEvaluator(TnLEvaluator tnLEvaluator2) {
        tnLEvaluator = tnLEvaluator2;
    }

    @Override // com.expedia.bookings.platformfeatures.utils.SessionCookieController
    public boolean shouldLog() {
        TnLEvaluator tnLEvaluator2 = tnLEvaluator;
        if (tnLEvaluator2 != null) {
            return TnLEvaluator.DefaultImpls.isVariantOne$default(tnLEvaluator2, TnLMVTValue.LOG_EGSESSION_TOKEN_CHANGE, false, 2, null);
        }
        return false;
    }

    @Override // com.expedia.bookings.platformfeatures.utils.SessionCookieController
    public boolean shouldLogDuplicateSessionTokenInRequest() {
        TnLEvaluator tnLEvaluator2 = tnLEvaluator;
        if (tnLEvaluator2 != null) {
            return TnLEvaluator.DefaultImpls.isVariantNth$default(tnLEvaluator2, TnLMVTValue.LOG_EG_SESSION_TOKEN_ENCODING, 3, false, 4, null);
        }
        return false;
    }

    @Override // com.expedia.bookings.platformfeatures.utils.SessionCookieController
    public boolean shouldLogSessionTokenEncoding() {
        TnLEvaluator tnLEvaluator2 = tnLEvaluator;
        if (tnLEvaluator2 != null) {
            return TnLEvaluator.DefaultImpls.isVariantOne$default(tnLEvaluator2, TnLMVTValue.LOG_EG_SESSION_TOKEN_ENCODING, false, 2, null);
        }
        return false;
    }
}
