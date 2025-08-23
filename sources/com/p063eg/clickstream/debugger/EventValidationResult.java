package com.p063eg.clickstream.debugger;

import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: EventValidationResult.kt */
@Metadata(m122959d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B#\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007¢\u0006\u0002\u0010\tJ\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0011\u001a\u00020\u0005HÆ\u0003J\u000f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\b0\u0007HÆ\u0003J-\u0010\u0013\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\u000e\b\u0002\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007HÆ\u0001J\u0013\u0010\u0014\u001a\u00020\u00052\b\u0010\u0015\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0016\u001a\u00020\u0017HÖ\u0001J\t\u0010\u0018\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0017\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u0019"}, m122960d2 = {"Lcom/eg/clickstream/debugger/EventValidationResult;", "", "errorMessage", "", "eventValid", "", "issues", "", "Lcom/eg/clickstream/debugger/EventValidationIssue;", "(Ljava/lang/String;ZLjava/util/List;)V", "getErrorMessage", "()Ljava/lang/String;", "getEventValid", "()Z", "getIssues", "()Ljava/util/List;", "component1", "component2", "component3", "copy", "equals", "other", "hashCode", "", "toString", "clickstream-sdk-android_release"}, m122961k = 1, m122962mv = {1, 9, 0}, m122964xi = 48)
/* loaded from: classes13.dex */
public final /* data */ class EventValidationResult {

    @NotNull
    private final String errorMessage;
    private final boolean eventValid;

    @NotNull
    private final List<EventValidationIssue> issues;

    public EventValidationResult(@NotNull String errorMessage, boolean z14, @NotNull List<EventValidationIssue> issues) {
        Intrinsics.checkNotNullParameter(errorMessage, "errorMessage");
        Intrinsics.checkNotNullParameter(issues, "issues");
        this.errorMessage = errorMessage;
        this.eventValid = z14;
        this.issues = issues;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ EventValidationResult copy$default(EventValidationResult eventValidationResult, String str, boolean z14, List list, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            str = eventValidationResult.errorMessage;
        }
        if ((i14 & 2) != 0) {
            z14 = eventValidationResult.eventValid;
        }
        if ((i14 & 4) != 0) {
            list = eventValidationResult.issues;
        }
        return eventValidationResult.copy(str, z14, list);
    }

    @NotNull
    /* renamed from: component1, reason: from getter */
    public final String getErrorMessage() {
        return this.errorMessage;
    }

    /* renamed from: component2, reason: from getter */
    public final boolean getEventValid() {
        return this.eventValid;
    }

    @NotNull
    public final List<EventValidationIssue> component3() {
        return this.issues;
    }

    @NotNull
    public final EventValidationResult copy(@NotNull String errorMessage, boolean eventValid, @NotNull List<EventValidationIssue> issues) {
        Intrinsics.checkNotNullParameter(errorMessage, "errorMessage");
        Intrinsics.checkNotNullParameter(issues, "issues");
        return new EventValidationResult(errorMessage, eventValid, issues);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof EventValidationResult)) {
            return false;
        }
        EventValidationResult eventValidationResult = (EventValidationResult) other;
        return Intrinsics.m123810e(this.errorMessage, eventValidationResult.errorMessage) && this.eventValid == eventValidationResult.eventValid && Intrinsics.m123810e(this.issues, eventValidationResult.issues);
    }

    @NotNull
    public final String getErrorMessage() {
        return this.errorMessage;
    }

    public final boolean getEventValid() {
        return this.eventValid;
    }

    @NotNull
    public final List<EventValidationIssue> getIssues() {
        return this.issues;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public int hashCode() {
        int iHashCode = this.errorMessage.hashCode() * 31;
        boolean z14 = this.eventValid;
        int i14 = z14;
        if (z14 != 0) {
            i14 = 1;
        }
        return ((iHashCode + i14) * 31) + this.issues.hashCode();
    }

    @NotNull
    public String toString() {
        return "EventValidationResult(errorMessage=" + this.errorMessage + ", eventValid=" + this.eventValid + ", issues=" + this.issues + ")";
    }
}
