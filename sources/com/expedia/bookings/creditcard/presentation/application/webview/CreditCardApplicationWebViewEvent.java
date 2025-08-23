package com.expedia.bookings.creditcard.presentation.application.webview;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: CreditCardApplicationWebViewEvent.kt */
@Metadata(m122959d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bw\u0018\u00002\u00020\u0001:\u0005\u0002\u0003\u0004\u0005\u0006\u0082\u0001\u0005\u0007\b\t\n\u000b¨\u0006\f"}, m122960d2 = {"Lcom/expedia/bookings/creditcard/presentation/application/webview/CreditCardApplicationWebViewEvent;", "", "ExternalRedirect", "HomepageRedirect", "PrintTermAndConditions", "CloseScreenWithSuccess", "CloseScreen", "Lcom/expedia/bookings/creditcard/presentation/application/webview/CreditCardApplicationWebViewEvent$CloseScreen;", "Lcom/expedia/bookings/creditcard/presentation/application/webview/CreditCardApplicationWebViewEvent$CloseScreenWithSuccess;", "Lcom/expedia/bookings/creditcard/presentation/application/webview/CreditCardApplicationWebViewEvent$ExternalRedirect;", "Lcom/expedia/bookings/creditcard/presentation/application/webview/CreditCardApplicationWebViewEvent$HomepageRedirect;", "Lcom/expedia/bookings/creditcard/presentation/application/webview/CreditCardApplicationWebViewEvent$PrintTermAndConditions;", "project_travelocityRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public interface CreditCardApplicationWebViewEvent {

    /* compiled from: CreditCardApplicationWebViewEvent.kt */
    @Metadata(m122959d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÇ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0003J\t\u0010\b\u001a\u00020\tHÖ\u0001J\t\u0010\n\u001a\u00020\u000bHÖ\u0001¨\u0006\f"}, m122960d2 = {"Lcom/expedia/bookings/creditcard/presentation/application/webview/CreditCardApplicationWebViewEvent$CloseScreen;", "Lcom/expedia/bookings/creditcard/presentation/application/webview/CreditCardApplicationWebViewEvent;", "<init>", "()V", "equals", "", "other", "", "hashCode", "", "toString", "", "project_travelocityRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final /* data */ class CloseScreen implements CreditCardApplicationWebViewEvent {
        public static final int $stable = 0;

        @NotNull
        public static final CloseScreen INSTANCE = new CloseScreen();

        private CloseScreen() {
        }

        public boolean equals(Object other) {
            return this == other || (other instanceof CloseScreen);
        }

        public int hashCode() {
            return -84324305;
        }

        @NotNull
        public String toString() {
            return "CloseScreen";
        }
    }

    /* compiled from: CreditCardApplicationWebViewEvent.kt */
    @Metadata(m122959d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÇ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0003J\t\u0010\b\u001a\u00020\tHÖ\u0001J\t\u0010\n\u001a\u00020\u000bHÖ\u0001¨\u0006\f"}, m122960d2 = {"Lcom/expedia/bookings/creditcard/presentation/application/webview/CreditCardApplicationWebViewEvent$CloseScreenWithSuccess;", "Lcom/expedia/bookings/creditcard/presentation/application/webview/CreditCardApplicationWebViewEvent;", "<init>", "()V", "equals", "", "other", "", "hashCode", "", "toString", "", "project_travelocityRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final /* data */ class CloseScreenWithSuccess implements CreditCardApplicationWebViewEvent {
        public static final int $stable = 0;

        @NotNull
        public static final CloseScreenWithSuccess INSTANCE = new CloseScreenWithSuccess();

        private CloseScreenWithSuccess() {
        }

        public boolean equals(Object other) {
            return this == other || (other instanceof CloseScreenWithSuccess);
        }

        public int hashCode() {
            return -1359703890;
        }

        @NotNull
        public String toString() {
            return "CloseScreenWithSuccess";
        }
    }

    /* compiled from: CreditCardApplicationWebViewEvent.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0003J\t\u0010\u000e\u001a\u00020\u000fHÖ\u0001J\t\u0010\u0010\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0011"}, m122960d2 = {"Lcom/expedia/bookings/creditcard/presentation/application/webview/CreditCardApplicationWebViewEvent$ExternalRedirect;", "Lcom/expedia/bookings/creditcard/presentation/application/webview/CreditCardApplicationWebViewEvent;", "url", "", "<init>", "(Ljava/lang/String;)V", "getUrl", "()Ljava/lang/String;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "project_travelocityRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final /* data */ class ExternalRedirect implements CreditCardApplicationWebViewEvent {
        public static final int $stable = 0;

        @NotNull
        private final String url;

        public ExternalRedirect(@NotNull String url) {
            Intrinsics.checkNotNullParameter(url, "url");
            this.url = url;
        }

        public static /* synthetic */ ExternalRedirect copy$default(ExternalRedirect externalRedirect, String str, int i14, Object obj) {
            if ((i14 & 1) != 0) {
                str = externalRedirect.url;
            }
            return externalRedirect.copy(str);
        }

        @NotNull
        /* renamed from: component1, reason: from getter */
        public final String getUrl() {
            return this.url;
        }

        @NotNull
        public final ExternalRedirect copy(@NotNull String url) {
            Intrinsics.checkNotNullParameter(url, "url");
            return new ExternalRedirect(url);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof ExternalRedirect) && Intrinsics.m123810e(this.url, ((ExternalRedirect) other).url);
        }

        @NotNull
        public final String getUrl() {
            return this.url;
        }

        public int hashCode() {
            return this.url.hashCode();
        }

        @NotNull
        public String toString() {
            return "ExternalRedirect(url=" + this.url + ")";
        }
    }

    /* compiled from: CreditCardApplicationWebViewEvent.kt */
    @Metadata(m122959d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÇ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0003J\t\u0010\b\u001a\u00020\tHÖ\u0001J\t\u0010\n\u001a\u00020\u000bHÖ\u0001¨\u0006\f"}, m122960d2 = {"Lcom/expedia/bookings/creditcard/presentation/application/webview/CreditCardApplicationWebViewEvent$HomepageRedirect;", "Lcom/expedia/bookings/creditcard/presentation/application/webview/CreditCardApplicationWebViewEvent;", "<init>", "()V", "equals", "", "other", "", "hashCode", "", "toString", "", "project_travelocityRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final /* data */ class HomepageRedirect implements CreditCardApplicationWebViewEvent {
        public static final int $stable = 0;

        @NotNull
        public static final HomepageRedirect INSTANCE = new HomepageRedirect();

        private HomepageRedirect() {
        }

        public boolean equals(Object other) {
            return this == other || (other instanceof HomepageRedirect);
        }

        public int hashCode() {
            return 1964527903;
        }

        @NotNull
        public String toString() {
            return "HomepageRedirect";
        }
    }

    /* compiled from: CreditCardApplicationWebViewEvent.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0003J\t\u0010\u000e\u001a\u00020\u000fHÖ\u0001J\t\u0010\u0010\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0011"}, m122960d2 = {"Lcom/expedia/bookings/creditcard/presentation/application/webview/CreditCardApplicationWebViewEvent$PrintTermAndConditions;", "Lcom/expedia/bookings/creditcard/presentation/application/webview/CreditCardApplicationWebViewEvent;", "data", "", "<init>", "(Ljava/lang/String;)V", "getData", "()Ljava/lang/String;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "project_travelocityRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final /* data */ class PrintTermAndConditions implements CreditCardApplicationWebViewEvent {
        public static final int $stable = 0;

        @NotNull
        private final String data;

        public PrintTermAndConditions(@NotNull String data) {
            Intrinsics.checkNotNullParameter(data, "data");
            this.data = data;
        }

        public static /* synthetic */ PrintTermAndConditions copy$default(PrintTermAndConditions printTermAndConditions, String str, int i14, Object obj) {
            if ((i14 & 1) != 0) {
                str = printTermAndConditions.data;
            }
            return printTermAndConditions.copy(str);
        }

        @NotNull
        /* renamed from: component1, reason: from getter */
        public final String getData() {
            return this.data;
        }

        @NotNull
        public final PrintTermAndConditions copy(@NotNull String data) {
            Intrinsics.checkNotNullParameter(data, "data");
            return new PrintTermAndConditions(data);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof PrintTermAndConditions) && Intrinsics.m123810e(this.data, ((PrintTermAndConditions) other).data);
        }

        @NotNull
        public final String getData() {
            return this.data;
        }

        public int hashCode() {
            return this.data.hashCode();
        }

        @NotNull
        public String toString() {
            return "PrintTermAndConditions(data=" + this.data + ")";
        }
    }
}
