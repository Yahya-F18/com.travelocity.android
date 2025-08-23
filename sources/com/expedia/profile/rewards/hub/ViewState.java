package com.expedia.profile.rewards.hub;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;

/* compiled from: ViewState.kt */
@Metadata(m122959d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b7\u0018\u00002\u00020\u0001:\u0003\u0004\u0005\u0006B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0003\u0007\b\t¨\u0006\n"}, m122960d2 = {"Lcom/expedia/profile/rewards/hub/ViewState;", "", "<init>", "()V", "Loading", "Error", "Success", "Lcom/expedia/profile/rewards/hub/ViewState$Error;", "Lcom/expedia/profile/rewards/hub/ViewState$Loading;", "Lcom/expedia/profile/rewards/hub/ViewState$Success;", "profile_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes6.dex */
public abstract class ViewState {
    public static final int $stable = 0;

    /* compiled from: ViewState.kt */
    @Metadata(m122959d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\b\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u00032\b\u0010\u000b\u001a\u0004\u0018\u00010\fHÖ\u0003J\t\u0010\r\u001a\u00020\u000eHÖ\u0001J\t\u0010\u000f\u001a\u00020\u0010HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0011"}, m122960d2 = {"Lcom/expedia/profile/rewards/hub/ViewState$Error;", "Lcom/expedia/profile/rewards/hub/ViewState;", "showNetworkError", "", "<init>", "(Z)V", "getShowNetworkError", "()Z", "component1", "copy", "equals", "other", "", "hashCode", "", "toString", "", "profile_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final /* data */ class Error extends ViewState {
        public static final int $stable = 0;
        private final boolean showNetworkError;

        public Error(boolean z14) {
            super(null);
            this.showNetworkError = z14;
        }

        public static /* synthetic */ Error copy$default(Error error, boolean z14, int i14, Object obj) {
            if ((i14 & 1) != 0) {
                z14 = error.showNetworkError;
            }
            return error.copy(z14);
        }

        /* renamed from: component1, reason: from getter */
        public final boolean getShowNetworkError() {
            return this.showNetworkError;
        }

        @NotNull
        public final Error copy(boolean showNetworkError) {
            return new Error(showNetworkError);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof Error) && this.showNetworkError == ((Error) other).showNetworkError;
        }

        public final boolean getShowNetworkError() {
            return this.showNetworkError;
        }

        public int hashCode() {
            return Boolean.hashCode(this.showNetworkError);
        }

        @NotNull
        public String toString() {
            return "Error(showNetworkError=" + this.showNetworkError + ")";
        }
    }

    /* compiled from: ViewState.kt */
    @Metadata(m122959d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÇ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0003J\t\u0010\b\u001a\u00020\tHÖ\u0001J\t\u0010\n\u001a\u00020\u000bHÖ\u0001¨\u0006\f"}, m122960d2 = {"Lcom/expedia/profile/rewards/hub/ViewState$Loading;", "Lcom/expedia/profile/rewards/hub/ViewState;", "<init>", "()V", "equals", "", "other", "", "hashCode", "", "toString", "", "profile_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final /* data */ class Loading extends ViewState {
        public static final int $stable = 0;

        @NotNull
        public static final Loading INSTANCE = new Loading();

        private Loading() {
            super(null);
        }

        public boolean equals(Object other) {
            return this == other || (other instanceof Loading);
        }

        public int hashCode() {
            return 379128299;
        }

        @NotNull
        public String toString() {
            return "Loading";
        }
    }

    /* compiled from: ViewState.kt */
    @Metadata(m122959d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÇ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0003J\t\u0010\b\u001a\u00020\tHÖ\u0001J\t\u0010\n\u001a\u00020\u000bHÖ\u0001¨\u0006\f"}, m122960d2 = {"Lcom/expedia/profile/rewards/hub/ViewState$Success;", "Lcom/expedia/profile/rewards/hub/ViewState;", "<init>", "()V", "equals", "", "other", "", "hashCode", "", "toString", "", "profile_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final /* data */ class Success extends ViewState {
        public static final int $stable = 0;

        @NotNull
        public static final Success INSTANCE = new Success();

        private Success() {
            super(null);
        }

        public boolean equals(Object other) {
            return this == other || (other instanceof Success);
        }

        public int hashCode() {
            return -1824692046;
        }

        @NotNull
        public String toString() {
            return "Success";
        }
    }

    public /* synthetic */ ViewState(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    private ViewState() {
    }
}
