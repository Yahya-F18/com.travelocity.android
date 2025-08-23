package com.expedia.bookings.apollographql.type;

import com.expedia.cars.utils.ReqResponseLog;
import com.expedia.packages.data.PackagesConstants;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import ma.C46493q;
import ma.C46500t0;
import org.jetbrains.annotations.NotNull;

/* compiled from: Mutation.kt */
@Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\u0018\u0000 \u00042\u00020\u0001:\u0001\u0004B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0005"}, m122960d2 = {"Lcom/expedia/bookings/apollographql/type/Mutation;", "", "<init>", "()V", "Companion", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public final class Mutation {

    /* renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    @NotNull
    private static final C46493q __abandonBooking_checkoutSessionInfo = new C46493q.a("checkoutSessionInfo").m146467a();

    @NotNull
    private static final C46493q __abandonBooking_context = new C46493q.a("context").m146467a();

    @NotNull
    private static final C46493q __accountFormSubmit_actionContext = new C46493q.a("actionContext").m146467a();

    @NotNull
    private static final C46493q __accountFormSubmit_context = new C46493q.a("context").m146467a();

    @NotNull
    private static final C46493q __accountFormSubmit_inputs = new C46493q.a("inputs").m146467a();

    @NotNull
    private static final C46493q __book_checkoutSessionInfo = new C46493q.a("checkoutSessionInfo").m146467a();

    @NotNull
    private static final C46493q __book_context = new C46493q.a("context").m146467a();

    @NotNull
    private static final C46493q __book_domainInfoList = new C46493q.a("domainInfoList").m146467a();

    @NotNull
    private static final C46493q __creditCardCheckoutSessionValidate_context = new C46493q.a("context").m146467a();

    @NotNull
    private static final C46493q __creditCardCheckoutSessionValidate_request = new C46493q.a(ReqResponseLog.KEY_REQUEST).m146467a();

    @NotNull
    private static final C46493q __hideSearchHistory_context = new C46493q.a("context").m146467a();

    @NotNull
    private static final C46493q __hideSearchHistory_historyTypes = new C46493q.a("historyTypes").m146467a();

    @NotNull
    private static final C46493q __hideSearchHistory_interactionId = new C46493q.a("interactionId").m146467a();

    @NotNull
    private static final C46493q __publishInteractionEvent_context = new C46493q.a("context").m146467a();

    @NotNull
    private static final C46493q __publishInteractionEvent_errorToken = new C46493q.a("errorToken").m146467a();

    @NotNull
    private static final C46493q __publishInteractionEvent_eventName = new C46493q.a("eventName").m146467a();

    @NotNull
    private static final C46493q __publishInteractionEvent_id = new C46493q.a("id").m146467a();

    @NotNull
    private static final C46493q __publishInteractionEvent_sessionId = new C46493q.a("sessionId").m146467a();

    @NotNull
    private static final C46493q __publishInteractionEvent_tripId = new C46493q.a("tripId").m146467a();

    @NotNull
    private static final C46493q __updateAndBook_checkoutSessionIdentifier = new C46493q.a("checkoutSessionIdentifier").m146467a();

    @NotNull
    private static final C46493q __updateAndBook_checkoutUrl = new C46493q.a(PackagesConstants.PACKAGES_CHECKOUT_URL).m146467a();

    @NotNull
    private static final C46493q __updateAndBook_context = new C46493q.a("context").m146467a();

    @NotNull
    private static final C46493q __updateAndBook_paymentMethodConfig = new C46493q.a("paymentMethodConfig").m146467a();

    @NotNull
    private static final C46493q __userSettingFormSubmit_actionContext = new C46493q.a("actionContext").m146467a();

    @NotNull
    private static final C46493q __userSettingFormSubmit_context = new C46493q.a("context").m146467a();

    @NotNull
    private static final C46493q __userSettingFormSubmit_inputs = new C46493q.a("inputs").m146467a();

    @NotNull
    private static final C46500t0 type = new C46500t0.a("Mutation").m146488a();

    /* compiled from: Mutation.kt */
    @Metadata(m122959d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b6\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\bR\u0017\u0010\t\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\t\u0010\u0006\u001a\u0004\b\n\u0010\bR\u0017\u0010\u000b\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u000b\u0010\u0006\u001a\u0004\b\f\u0010\bR\u0017\u0010\r\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\r\u0010\u0006\u001a\u0004\b\u000e\u0010\bR\u0017\u0010\u000f\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0006\u001a\u0004\b\u0010\u0010\bR\u0017\u0010\u0011\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0006\u001a\u0004\b\u0012\u0010\bR\u0017\u0010\u0013\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0006\u001a\u0004\b\u0014\u0010\bR\u0017\u0010\u0015\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0006\u001a\u0004\b\u0016\u0010\bR\u0017\u0010\u0017\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0006\u001a\u0004\b\u0018\u0010\bR\u0017\u0010\u0019\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u0006\u001a\u0004\b\u001a\u0010\bR\u0017\u0010\u001b\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u001b\u0010\u0006\u001a\u0004\b\u001c\u0010\bR\u0017\u0010\u001d\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u001d\u0010\u0006\u001a\u0004\b\u001e\u0010\bR\u0017\u0010\u001f\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u001f\u0010\u0006\u001a\u0004\b \u0010\bR\u0017\u0010!\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b!\u0010\u0006\u001a\u0004\b\"\u0010\bR\u0017\u0010#\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b#\u0010\u0006\u001a\u0004\b$\u0010\bR\u0017\u0010%\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b%\u0010\u0006\u001a\u0004\b&\u0010\bR\u0017\u0010'\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b'\u0010\u0006\u001a\u0004\b(\u0010\bR\u0017\u0010)\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b)\u0010\u0006\u001a\u0004\b*\u0010\bR\u0017\u0010+\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b+\u0010\u0006\u001a\u0004\b,\u0010\bR\u0017\u0010-\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b-\u0010\u0006\u001a\u0004\b.\u0010\bR\u0017\u0010/\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b/\u0010\u0006\u001a\u0004\b0\u0010\bR\u0017\u00101\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b1\u0010\u0006\u001a\u0004\b2\u0010\bR\u0017\u00103\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b3\u0010\u0006\u001a\u0004\b4\u0010\bR\u0017\u00105\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b5\u0010\u0006\u001a\u0004\b6\u0010\bR\u0017\u00107\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b7\u0010\u0006\u001a\u0004\b8\u0010\bR\u0017\u00109\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b9\u0010\u0006\u001a\u0004\b:\u0010\bR\u0017\u0010<\u001a\u00020;8\u0006¢\u0006\f\n\u0004\b<\u0010=\u001a\u0004\b>\u0010?¨\u0006@"}, m122960d2 = {"Lcom/expedia/bookings/apollographql/type/Mutation$Companion;", "", "<init>", "()V", "Lma/q;", "__abandonBooking_checkoutSessionInfo", "Lma/q;", "get__abandonBooking_checkoutSessionInfo", "()Lma/q;", "__abandonBooking_context", "get__abandonBooking_context", "__accountFormSubmit_actionContext", "get__accountFormSubmit_actionContext", "__accountFormSubmit_context", "get__accountFormSubmit_context", "__accountFormSubmit_inputs", "get__accountFormSubmit_inputs", "__book_checkoutSessionInfo", "get__book_checkoutSessionInfo", "__book_context", "get__book_context", "__book_domainInfoList", "get__book_domainInfoList", "__creditCardCheckoutSessionValidate_context", "get__creditCardCheckoutSessionValidate_context", "__creditCardCheckoutSessionValidate_request", "get__creditCardCheckoutSessionValidate_request", "__hideSearchHistory_context", "get__hideSearchHistory_context", "__hideSearchHistory_historyTypes", "get__hideSearchHistory_historyTypes", "__hideSearchHistory_interactionId", "get__hideSearchHistory_interactionId", "__publishInteractionEvent_context", "get__publishInteractionEvent_context", "__publishInteractionEvent_errorToken", "get__publishInteractionEvent_errorToken", "__publishInteractionEvent_eventName", "get__publishInteractionEvent_eventName", "__publishInteractionEvent_id", "get__publishInteractionEvent_id", "__publishInteractionEvent_sessionId", "get__publishInteractionEvent_sessionId", "__publishInteractionEvent_tripId", "get__publishInteractionEvent_tripId", "__updateAndBook_checkoutSessionIdentifier", "get__updateAndBook_checkoutSessionIdentifier", "__updateAndBook_checkoutUrl", "get__updateAndBook_checkoutUrl", "__updateAndBook_context", "get__updateAndBook_context", "__updateAndBook_paymentMethodConfig", "get__updateAndBook_paymentMethodConfig", "__userSettingFormSubmit_actionContext", "get__userSettingFormSubmit_actionContext", "__userSettingFormSubmit_context", "get__userSettingFormSubmit_context", "__userSettingFormSubmit_inputs", "get__userSettingFormSubmit_inputs", "Lma/t0;", "type", "Lma/t0;", "getType", "()Lma/t0;", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final C46500t0 getType() {
            return Mutation.type;
        }

        @NotNull
        public final C46493q get__abandonBooking_checkoutSessionInfo() {
            return Mutation.__abandonBooking_checkoutSessionInfo;
        }

        @NotNull
        public final C46493q get__abandonBooking_context() {
            return Mutation.__abandonBooking_context;
        }

        @NotNull
        public final C46493q get__accountFormSubmit_actionContext() {
            return Mutation.__accountFormSubmit_actionContext;
        }

        @NotNull
        public final C46493q get__accountFormSubmit_context() {
            return Mutation.__accountFormSubmit_context;
        }

        @NotNull
        public final C46493q get__accountFormSubmit_inputs() {
            return Mutation.__accountFormSubmit_inputs;
        }

        @NotNull
        public final C46493q get__book_checkoutSessionInfo() {
            return Mutation.__book_checkoutSessionInfo;
        }

        @NotNull
        public final C46493q get__book_context() {
            return Mutation.__book_context;
        }

        @NotNull
        public final C46493q get__book_domainInfoList() {
            return Mutation.__book_domainInfoList;
        }

        @NotNull
        public final C46493q get__creditCardCheckoutSessionValidate_context() {
            return Mutation.__creditCardCheckoutSessionValidate_context;
        }

        @NotNull
        public final C46493q get__creditCardCheckoutSessionValidate_request() {
            return Mutation.__creditCardCheckoutSessionValidate_request;
        }

        @NotNull
        public final C46493q get__hideSearchHistory_context() {
            return Mutation.__hideSearchHistory_context;
        }

        @NotNull
        public final C46493q get__hideSearchHistory_historyTypes() {
            return Mutation.__hideSearchHistory_historyTypes;
        }

        @NotNull
        public final C46493q get__hideSearchHistory_interactionId() {
            return Mutation.__hideSearchHistory_interactionId;
        }

        @NotNull
        public final C46493q get__publishInteractionEvent_context() {
            return Mutation.__publishInteractionEvent_context;
        }

        @NotNull
        public final C46493q get__publishInteractionEvent_errorToken() {
            return Mutation.__publishInteractionEvent_errorToken;
        }

        @NotNull
        public final C46493q get__publishInteractionEvent_eventName() {
            return Mutation.__publishInteractionEvent_eventName;
        }

        @NotNull
        public final C46493q get__publishInteractionEvent_id() {
            return Mutation.__publishInteractionEvent_id;
        }

        @NotNull
        public final C46493q get__publishInteractionEvent_sessionId() {
            return Mutation.__publishInteractionEvent_sessionId;
        }

        @NotNull
        public final C46493q get__publishInteractionEvent_tripId() {
            return Mutation.__publishInteractionEvent_tripId;
        }

        @NotNull
        public final C46493q get__updateAndBook_checkoutSessionIdentifier() {
            return Mutation.__updateAndBook_checkoutSessionIdentifier;
        }

        @NotNull
        public final C46493q get__updateAndBook_checkoutUrl() {
            return Mutation.__updateAndBook_checkoutUrl;
        }

        @NotNull
        public final C46493q get__updateAndBook_context() {
            return Mutation.__updateAndBook_context;
        }

        @NotNull
        public final C46493q get__updateAndBook_paymentMethodConfig() {
            return Mutation.__updateAndBook_paymentMethodConfig;
        }

        @NotNull
        public final C46493q get__userSettingFormSubmit_actionContext() {
            return Mutation.__userSettingFormSubmit_actionContext;
        }

        @NotNull
        public final C46493q get__userSettingFormSubmit_context() {
            return Mutation.__userSettingFormSubmit_context;
        }

        @NotNull
        public final C46493q get__userSettingFormSubmit_inputs() {
            return Mutation.__userSettingFormSubmit_inputs;
        }

        private Companion() {
        }
    }
}
