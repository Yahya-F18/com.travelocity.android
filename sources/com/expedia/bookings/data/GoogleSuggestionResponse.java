package com.expedia.bookings.data;

import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import np3.InterfaceC55851c;
import org.jetbrains.annotations.NotNull;

/* compiled from: GoogleSuggestionResponse.kt */
@Metadata(m122959d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u001d\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\u0004\b\u0007\u0010\bJ\t\u0010\r\u001a\u00020\u0003HÆ\u0003J\u000f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005HÆ\u0003J#\u0010\u000f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005HÆ\u0001J\u0013\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0013\u001a\u00020\u0014HÖ\u0001J\t\u0010\u0015\u001a\u00020\u0003HÖ\u0001R\u0016\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u001c\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\f¨\u0006\u0016"}, m122960d2 = {"Lcom/expedia/bookings/data/GoogleSuggestionResponse;", "", "status", "", "predictions", "", "Lcom/expedia/bookings/data/GooglePrediction;", "<init>", "(Ljava/lang/String;Ljava/util/List;)V", "getStatus", "()Ljava/lang/String;", "getPredictions", "()Ljava/util/List;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public final /* data */ class GoogleSuggestionResponse {

    @InterfaceC55851c("predictions")
    @NotNull
    private final List<GooglePrediction> predictions;

    @InterfaceC55851c("status")
    @NotNull
    private final String status;

    public GoogleSuggestionResponse(@NotNull String status, @NotNull List<GooglePrediction> predictions) {
        Intrinsics.checkNotNullParameter(status, "status");
        Intrinsics.checkNotNullParameter(predictions, "predictions");
        this.status = status;
        this.predictions = predictions;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ GoogleSuggestionResponse copy$default(GoogleSuggestionResponse googleSuggestionResponse, String str, List list, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            str = googleSuggestionResponse.status;
        }
        if ((i14 & 2) != 0) {
            list = googleSuggestionResponse.predictions;
        }
        return googleSuggestionResponse.copy(str, list);
    }

    @NotNull
    /* renamed from: component1, reason: from getter */
    public final String getStatus() {
        return this.status;
    }

    @NotNull
    public final List<GooglePrediction> component2() {
        return this.predictions;
    }

    @NotNull
    public final GoogleSuggestionResponse copy(@NotNull String status, @NotNull List<GooglePrediction> predictions) {
        Intrinsics.checkNotNullParameter(status, "status");
        Intrinsics.checkNotNullParameter(predictions, "predictions");
        return new GoogleSuggestionResponse(status, predictions);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof GoogleSuggestionResponse)) {
            return false;
        }
        GoogleSuggestionResponse googleSuggestionResponse = (GoogleSuggestionResponse) other;
        return Intrinsics.m123810e(this.status, googleSuggestionResponse.status) && Intrinsics.m123810e(this.predictions, googleSuggestionResponse.predictions);
    }

    @NotNull
    public final List<GooglePrediction> getPredictions() {
        return this.predictions;
    }

    @NotNull
    public final String getStatus() {
        return this.status;
    }

    public int hashCode() {
        return (this.status.hashCode() * 31) + this.predictions.hashCode();
    }

    @NotNull
    public String toString() {
        return "GoogleSuggestionResponse(status=" + this.status + ", predictions=" + this.predictions + ")";
    }
}
