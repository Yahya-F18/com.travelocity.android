package com.expedia.bookings.shaketoreport.view;

import kotlin.Metadata;
import kotlin.Pair;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: ShakeToReportUIState.kt */
@Metadata(m122959d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b(\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u0085\u0001\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0012\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00060\u0005\u0012\u0012\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00060\u0005\u0012\u0006\u0010\b\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\u0006\u0012\u0006\u0010\n\u001a\u00020\u0006\u0012\u0006\u0010\u000b\u001a\u00020\u0006\u0012\u0012\u0010\f\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00060\u0005\u0012\u0006\u0010\r\u001a\u00020\u0006\u0012\u0006\u0010\u000e\u001a\u00020\u0006\u0012\b\b\u0002\u0010\u000f\u001a\u00020\u0006¢\u0006\u0004\b\u0010\u0010\u0011J\t\u0010 \u001a\u00020\u0003HÆ\u0003J\u0015\u0010!\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00060\u0005HÆ\u0003J\u0015\u0010\"\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00060\u0005HÆ\u0003J\t\u0010#\u001a\u00020\u0006HÆ\u0003J\t\u0010$\u001a\u00020\u0006HÆ\u0003J\t\u0010%\u001a\u00020\u0006HÆ\u0003J\t\u0010&\u001a\u00020\u0006HÆ\u0003J\u0015\u0010'\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00060\u0005HÆ\u0003J\t\u0010(\u001a\u00020\u0006HÆ\u0003J\t\u0010)\u001a\u00020\u0006HÆ\u0003J\t\u0010*\u001a\u00020\u0006HÆ\u0003J\u009b\u0001\u0010+\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\u0014\b\u0002\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00060\u00052\u0014\b\u0002\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00060\u00052\b\b\u0002\u0010\b\u001a\u00020\u00062\b\b\u0002\u0010\t\u001a\u00020\u00062\b\b\u0002\u0010\n\u001a\u00020\u00062\b\b\u0002\u0010\u000b\u001a\u00020\u00062\u0014\b\u0002\u0010\f\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00060\u00052\b\b\u0002\u0010\r\u001a\u00020\u00062\b\b\u0002\u0010\u000e\u001a\u00020\u00062\b\b\u0002\u0010\u000f\u001a\u00020\u0006HÆ\u0001J\u0013\u0010,\u001a\u00020\u00032\b\u0010-\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010.\u001a\u00020/HÖ\u0001J\t\u00100\u001a\u00020\u0006HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u001d\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R\u001d\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0015R\u0011\u0010\b\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0018R\u0011\u0010\t\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u0018R\u0011\u0010\n\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u0018R\u0011\u0010\u000b\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u0018R\u001d\u0010\f\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u0015R\u0011\u0010\r\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u0018R\u0011\u0010\u000e\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u0018R\u0011\u0010\u000f\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010\u0018¨\u00061"}, m122960d2 = {"Lcom/expedia/bookings/shaketoreport/view/ShakeToReportUIState;", "", "submitButtonEnabled", "", "severity", "Lkotlin/Pair;", "", "path", "description", "descriptionError", "topic", "topicError", "lob", "email", "emailError", "apiError", "<init>", "(ZLkotlin/Pair;Lkotlin/Pair;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lkotlin/Pair;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getSubmitButtonEnabled", "()Z", "getSeverity", "()Lkotlin/Pair;", "getPath", "getDescription", "()Ljava/lang/String;", "getDescriptionError", "getTopic", "getTopicError", "getLob", "getEmail", "getEmailError", "getApiError", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "copy", "equals", "other", "hashCode", "", "toString", "project_travelocityRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public final /* data */ class ShakeToReportUIState {
    public static final int $stable = 0;

    @NotNull
    private final String apiError;

    @NotNull
    private final String description;

    @NotNull
    private final String descriptionError;

    @NotNull
    private final String email;

    @NotNull
    private final String emailError;

    @NotNull
    private final Pair<String, String> lob;

    @NotNull
    private final Pair<String, String> path;

    @NotNull
    private final Pair<String, String> severity;
    private final boolean submitButtonEnabled;

    @NotNull
    private final String topic;

    @NotNull
    private final String topicError;

    public ShakeToReportUIState(boolean z14, @NotNull Pair<String, String> severity, @NotNull Pair<String, String> path, @NotNull String description, @NotNull String descriptionError, @NotNull String topic, @NotNull String topicError, @NotNull Pair<String, String> lob, @NotNull String email, @NotNull String emailError, @NotNull String apiError) {
        Intrinsics.checkNotNullParameter(severity, "severity");
        Intrinsics.checkNotNullParameter(path, "path");
        Intrinsics.checkNotNullParameter(description, "description");
        Intrinsics.checkNotNullParameter(descriptionError, "descriptionError");
        Intrinsics.checkNotNullParameter(topic, "topic");
        Intrinsics.checkNotNullParameter(topicError, "topicError");
        Intrinsics.checkNotNullParameter(lob, "lob");
        Intrinsics.checkNotNullParameter(email, "email");
        Intrinsics.checkNotNullParameter(emailError, "emailError");
        Intrinsics.checkNotNullParameter(apiError, "apiError");
        this.submitButtonEnabled = z14;
        this.severity = severity;
        this.path = path;
        this.description = description;
        this.descriptionError = descriptionError;
        this.topic = topic;
        this.topicError = topicError;
        this.lob = lob;
        this.email = email;
        this.emailError = emailError;
        this.apiError = apiError;
    }

    public static /* synthetic */ ShakeToReportUIState copy$default(ShakeToReportUIState shakeToReportUIState, boolean z14, Pair pair, Pair pair2, String str, String str2, String str3, String str4, Pair pair3, String str5, String str6, String str7, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            z14 = shakeToReportUIState.submitButtonEnabled;
        }
        if ((i14 & 2) != 0) {
            pair = shakeToReportUIState.severity;
        }
        if ((i14 & 4) != 0) {
            pair2 = shakeToReportUIState.path;
        }
        if ((i14 & 8) != 0) {
            str = shakeToReportUIState.description;
        }
        if ((i14 & 16) != 0) {
            str2 = shakeToReportUIState.descriptionError;
        }
        if ((i14 & 32) != 0) {
            str3 = shakeToReportUIState.topic;
        }
        if ((i14 & 64) != 0) {
            str4 = shakeToReportUIState.topicError;
        }
        if ((i14 & 128) != 0) {
            pair3 = shakeToReportUIState.lob;
        }
        if ((i14 & 256) != 0) {
            str5 = shakeToReportUIState.email;
        }
        if ((i14 & 512) != 0) {
            str6 = shakeToReportUIState.emailError;
        }
        if ((i14 & 1024) != 0) {
            str7 = shakeToReportUIState.apiError;
        }
        String str8 = str6;
        String str9 = str7;
        Pair pair4 = pair3;
        String str10 = str5;
        String str11 = str3;
        String str12 = str4;
        String str13 = str2;
        Pair pair5 = pair2;
        return shakeToReportUIState.copy(z14, pair, pair5, str, str13, str11, str12, pair4, str10, str8, str9);
    }

    /* renamed from: component1, reason: from getter */
    public final boolean getSubmitButtonEnabled() {
        return this.submitButtonEnabled;
    }

    @NotNull
    /* renamed from: component10, reason: from getter */
    public final String getEmailError() {
        return this.emailError;
    }

    @NotNull
    /* renamed from: component11, reason: from getter */
    public final String getApiError() {
        return this.apiError;
    }

    @NotNull
    public final Pair<String, String> component2() {
        return this.severity;
    }

    @NotNull
    public final Pair<String, String> component3() {
        return this.path;
    }

    @NotNull
    /* renamed from: component4, reason: from getter */
    public final String getDescription() {
        return this.description;
    }

    @NotNull
    /* renamed from: component5, reason: from getter */
    public final String getDescriptionError() {
        return this.descriptionError;
    }

    @NotNull
    /* renamed from: component6, reason: from getter */
    public final String getTopic() {
        return this.topic;
    }

    @NotNull
    /* renamed from: component7, reason: from getter */
    public final String getTopicError() {
        return this.topicError;
    }

    @NotNull
    public final Pair<String, String> component8() {
        return this.lob;
    }

    @NotNull
    /* renamed from: component9, reason: from getter */
    public final String getEmail() {
        return this.email;
    }

    @NotNull
    public final ShakeToReportUIState copy(boolean submitButtonEnabled, @NotNull Pair<String, String> severity, @NotNull Pair<String, String> path, @NotNull String description, @NotNull String descriptionError, @NotNull String topic, @NotNull String topicError, @NotNull Pair<String, String> lob, @NotNull String email, @NotNull String emailError, @NotNull String apiError) {
        Intrinsics.checkNotNullParameter(severity, "severity");
        Intrinsics.checkNotNullParameter(path, "path");
        Intrinsics.checkNotNullParameter(description, "description");
        Intrinsics.checkNotNullParameter(descriptionError, "descriptionError");
        Intrinsics.checkNotNullParameter(topic, "topic");
        Intrinsics.checkNotNullParameter(topicError, "topicError");
        Intrinsics.checkNotNullParameter(lob, "lob");
        Intrinsics.checkNotNullParameter(email, "email");
        Intrinsics.checkNotNullParameter(emailError, "emailError");
        Intrinsics.checkNotNullParameter(apiError, "apiError");
        return new ShakeToReportUIState(submitButtonEnabled, severity, path, description, descriptionError, topic, topicError, lob, email, emailError, apiError);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ShakeToReportUIState)) {
            return false;
        }
        ShakeToReportUIState shakeToReportUIState = (ShakeToReportUIState) other;
        return this.submitButtonEnabled == shakeToReportUIState.submitButtonEnabled && Intrinsics.m123810e(this.severity, shakeToReportUIState.severity) && Intrinsics.m123810e(this.path, shakeToReportUIState.path) && Intrinsics.m123810e(this.description, shakeToReportUIState.description) && Intrinsics.m123810e(this.descriptionError, shakeToReportUIState.descriptionError) && Intrinsics.m123810e(this.topic, shakeToReportUIState.topic) && Intrinsics.m123810e(this.topicError, shakeToReportUIState.topicError) && Intrinsics.m123810e(this.lob, shakeToReportUIState.lob) && Intrinsics.m123810e(this.email, shakeToReportUIState.email) && Intrinsics.m123810e(this.emailError, shakeToReportUIState.emailError) && Intrinsics.m123810e(this.apiError, shakeToReportUIState.apiError);
    }

    @NotNull
    public final String getApiError() {
        return this.apiError;
    }

    @NotNull
    public final String getDescription() {
        return this.description;
    }

    @NotNull
    public final String getDescriptionError() {
        return this.descriptionError;
    }

    @NotNull
    public final String getEmail() {
        return this.email;
    }

    @NotNull
    public final String getEmailError() {
        return this.emailError;
    }

    @NotNull
    public final Pair<String, String> getLob() {
        return this.lob;
    }

    @NotNull
    public final Pair<String, String> getPath() {
        return this.path;
    }

    @NotNull
    public final Pair<String, String> getSeverity() {
        return this.severity;
    }

    public final boolean getSubmitButtonEnabled() {
        return this.submitButtonEnabled;
    }

    @NotNull
    public final String getTopic() {
        return this.topic;
    }

    @NotNull
    public final String getTopicError() {
        return this.topicError;
    }

    public int hashCode() {
        return (((((((((((((((((((Boolean.hashCode(this.submitButtonEnabled) * 31) + this.severity.hashCode()) * 31) + this.path.hashCode()) * 31) + this.description.hashCode()) * 31) + this.descriptionError.hashCode()) * 31) + this.topic.hashCode()) * 31) + this.topicError.hashCode()) * 31) + this.lob.hashCode()) * 31) + this.email.hashCode()) * 31) + this.emailError.hashCode()) * 31) + this.apiError.hashCode();
    }

    @NotNull
    public String toString() {
        return "ShakeToReportUIState(submitButtonEnabled=" + this.submitButtonEnabled + ", severity=" + this.severity + ", path=" + this.path + ", description=" + this.description + ", descriptionError=" + this.descriptionError + ", topic=" + this.topic + ", topicError=" + this.topicError + ", lob=" + this.lob + ", email=" + this.email + ", emailError=" + this.emailError + ", apiError=" + this.apiError + ")";
    }

    public /* synthetic */ ShakeToReportUIState(boolean z14, Pair pair, Pair pair2, String str, String str2, String str3, String str4, Pair pair3, String str5, String str6, String str7, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        this(z14, pair, pair2, str, str2, str3, str4, pair3, str5, str6, (i14 & 1024) != 0 ? "" : str7);
    }
}
