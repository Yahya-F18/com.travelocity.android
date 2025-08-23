package com.expedia.bookings.data.sdui.profile;

import com.expedia.bookings.data.sdui.SDUIAction;
import com.expedia.bookings.data.sdui.SDUIAnalytics;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: SDUIProfileComponent.kt */
@Metadata(m122959d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0004\u0004\u0005\u0006\u0007B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0004\b\t\n\u000b¨\u0006\f"}, m122960d2 = {"Lcom/expedia/bookings/data/sdui/profile/SDUIProfileActions;", "", "<init>", "()V", "SDUIProfileWizardSubmitAction", "ReloadAction", "SDUIProfileLinkAction", "SDUIProfileFormSubmitAction", "Lcom/expedia/bookings/data/sdui/profile/SDUIProfileActions$ReloadAction;", "Lcom/expedia/bookings/data/sdui/profile/SDUIProfileActions$SDUIProfileFormSubmitAction;", "Lcom/expedia/bookings/data/sdui/profile/SDUIProfileActions$SDUIProfileLinkAction;", "Lcom/expedia/bookings/data/sdui/profile/SDUIProfileActions$SDUIProfileWizardSubmitAction;", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public abstract class SDUIProfileActions {

    /* compiled from: SDUIProfileComponent.kt */
    @Metadata(m122959d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u00012\u00020\u0002B\u0011\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0005\u0010\u0006J\u000b\u0010\t\u001a\u0004\u0018\u00010\u0004HÆ\u0003J\u0015\u0010\n\u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0004HÆ\u0001J\u0013\u0010\u000b\u001a\u00020\f2\b\u0010\r\u001a\u0004\u0018\u00010\u000eHÖ\u0003J\t\u0010\u000f\u001a\u00020\u0010HÖ\u0001J\t\u0010\u0011\u001a\u00020\u0012HÖ\u0001R\u0016\u0010\u0003\u001a\u0004\u0018\u00010\u0004X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\b¨\u0006\u0013"}, m122960d2 = {"Lcom/expedia/bookings/data/sdui/profile/SDUIProfileActions$ReloadAction;", "Lcom/expedia/bookings/data/sdui/profile/SDUIProfileActions;", "Lcom/expedia/bookings/data/sdui/SDUIAction;", "analytics", "Lcom/expedia/bookings/data/sdui/SDUIAnalytics;", "<init>", "(Lcom/expedia/bookings/data/sdui/SDUIAnalytics;)V", "getAnalytics", "()Lcom/expedia/bookings/data/sdui/SDUIAnalytics;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final /* data */ class ReloadAction extends SDUIProfileActions implements SDUIAction {
        private final SDUIAnalytics analytics;

        public ReloadAction(SDUIAnalytics sDUIAnalytics) {
            super(null);
            this.analytics = sDUIAnalytics;
        }

        public static /* synthetic */ ReloadAction copy$default(ReloadAction reloadAction, SDUIAnalytics sDUIAnalytics, int i14, Object obj) {
            if ((i14 & 1) != 0) {
                sDUIAnalytics = reloadAction.analytics;
            }
            return reloadAction.copy(sDUIAnalytics);
        }

        /* renamed from: component1, reason: from getter */
        public final SDUIAnalytics getAnalytics() {
            return this.analytics;
        }

        @NotNull
        public final ReloadAction copy(SDUIAnalytics analytics) {
            return new ReloadAction(analytics);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof ReloadAction) && Intrinsics.m123810e(this.analytics, ((ReloadAction) other).analytics);
        }

        @Override // com.expedia.bookings.data.sdui.SDUIAction
        public SDUIAnalytics getAnalytics() {
            return this.analytics;
        }

        public int hashCode() {
            SDUIAnalytics sDUIAnalytics = this.analytics;
            if (sDUIAnalytics == null) {
                return 0;
            }
            return sDUIAnalytics.hashCode();
        }

        @NotNull
        public String toString() {
            return "ReloadAction(analytics=" + this.analytics + ")";
        }
    }

    /* compiled from: SDUIProfileComponent.kt */
    @Metadata(m122959d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\u000f\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u00012\u00020\u0002B/\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00060\t¢\u0006\u0004\b\n\u0010\u000bJ\t\u0010\u0013\u001a\u00020\u0004HÆ\u0003J\u000b\u0010\u0014\u001a\u0004\u0018\u00010\u0006HÆ\u0003J\t\u0010\u0015\u001a\u00020\u0006HÆ\u0003J\u000f\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00060\tHÆ\u0003J9\u0010\u0017\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00042\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00062\b\b\u0002\u0010\u0007\u001a\u00020\u00062\u000e\b\u0002\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00060\tHÆ\u0001J\u0013\u0010\u0018\u001a\u00020\u00192\b\u0010\u001a\u001a\u0004\u0018\u00010\u001bHÖ\u0003J\t\u0010\u001c\u001a\u00020\u001dHÖ\u0001J\t\u0010\u001e\u001a\u00020\u0006HÖ\u0001R\u0014\u0010\u0003\u001a\u00020\u0004X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0011\u0010\u0007\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u000fR\u0017\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00060\t¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012¨\u0006\u001f"}, m122960d2 = {"Lcom/expedia/bookings/data/sdui/profile/SDUIProfileActions$SDUIProfileFormSubmitAction;", "Lcom/expedia/bookings/data/sdui/profile/SDUIProfileActions;", "Lcom/expedia/bookings/data/sdui/SDUIAction;", "analytics", "Lcom/expedia/bookings/data/sdui/SDUIAnalytics;", "contentDescription", "", "actionContext", "inputIds", "", "<init>", "(Lcom/expedia/bookings/data/sdui/SDUIAnalytics;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;)V", "getAnalytics", "()Lcom/expedia/bookings/data/sdui/SDUIAnalytics;", "getContentDescription", "()Ljava/lang/String;", "getActionContext", "getInputIds", "()Ljava/util/List;", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "", "hashCode", "", "toString", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final /* data */ class SDUIProfileFormSubmitAction extends SDUIProfileActions implements SDUIAction {

        @NotNull
        private final String actionContext;

        @NotNull
        private final SDUIAnalytics analytics;
        private final String contentDescription;

        @NotNull
        private final List<String> inputIds;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public SDUIProfileFormSubmitAction(@NotNull SDUIAnalytics analytics, String str, @NotNull String actionContext, @NotNull List<String> inputIds) {
            super(null);
            Intrinsics.checkNotNullParameter(analytics, "analytics");
            Intrinsics.checkNotNullParameter(actionContext, "actionContext");
            Intrinsics.checkNotNullParameter(inputIds, "inputIds");
            this.analytics = analytics;
            this.contentDescription = str;
            this.actionContext = actionContext;
            this.inputIds = inputIds;
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ SDUIProfileFormSubmitAction copy$default(SDUIProfileFormSubmitAction sDUIProfileFormSubmitAction, SDUIAnalytics sDUIAnalytics, String str, String str2, List list, int i14, Object obj) {
            if ((i14 & 1) != 0) {
                sDUIAnalytics = sDUIProfileFormSubmitAction.analytics;
            }
            if ((i14 & 2) != 0) {
                str = sDUIProfileFormSubmitAction.contentDescription;
            }
            if ((i14 & 4) != 0) {
                str2 = sDUIProfileFormSubmitAction.actionContext;
            }
            if ((i14 & 8) != 0) {
                list = sDUIProfileFormSubmitAction.inputIds;
            }
            return sDUIProfileFormSubmitAction.copy(sDUIAnalytics, str, str2, list);
        }

        @NotNull
        /* renamed from: component1, reason: from getter */
        public final SDUIAnalytics getAnalytics() {
            return this.analytics;
        }

        /* renamed from: component2, reason: from getter */
        public final String getContentDescription() {
            return this.contentDescription;
        }

        @NotNull
        /* renamed from: component3, reason: from getter */
        public final String getActionContext() {
            return this.actionContext;
        }

        @NotNull
        public final List<String> component4() {
            return this.inputIds;
        }

        @NotNull
        public final SDUIProfileFormSubmitAction copy(@NotNull SDUIAnalytics analytics, String contentDescription, @NotNull String actionContext, @NotNull List<String> inputIds) {
            Intrinsics.checkNotNullParameter(analytics, "analytics");
            Intrinsics.checkNotNullParameter(actionContext, "actionContext");
            Intrinsics.checkNotNullParameter(inputIds, "inputIds");
            return new SDUIProfileFormSubmitAction(analytics, contentDescription, actionContext, inputIds);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof SDUIProfileFormSubmitAction)) {
                return false;
            }
            SDUIProfileFormSubmitAction sDUIProfileFormSubmitAction = (SDUIProfileFormSubmitAction) other;
            return Intrinsics.m123810e(this.analytics, sDUIProfileFormSubmitAction.analytics) && Intrinsics.m123810e(this.contentDescription, sDUIProfileFormSubmitAction.contentDescription) && Intrinsics.m123810e(this.actionContext, sDUIProfileFormSubmitAction.actionContext) && Intrinsics.m123810e(this.inputIds, sDUIProfileFormSubmitAction.inputIds);
        }

        @NotNull
        public final String getActionContext() {
            return this.actionContext;
        }

        @Override // com.expedia.bookings.data.sdui.SDUIAction
        @NotNull
        public SDUIAnalytics getAnalytics() {
            return this.analytics;
        }

        public final String getContentDescription() {
            return this.contentDescription;
        }

        @NotNull
        public final List<String> getInputIds() {
            return this.inputIds;
        }

        public int hashCode() {
            int iHashCode = this.analytics.hashCode() * 31;
            String str = this.contentDescription;
            return ((((iHashCode + (str == null ? 0 : str.hashCode())) * 31) + this.actionContext.hashCode()) * 31) + this.inputIds.hashCode();
        }

        @NotNull
        public String toString() {
            return "SDUIProfileFormSubmitAction(analytics=" + this.analytics + ", contentDescription=" + this.contentDescription + ", actionContext=" + this.actionContext + ", inputIds=" + this.inputIds + ")";
        }
    }

    /* compiled from: SDUIProfileComponent.kt */
    @Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u00012\u00020\u0002B\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\b¢\u0006\u0004\b\t\u0010\nJ\t\u0010\u0011\u001a\u00020\u0004HÆ\u0003J\t\u0010\u0012\u001a\u00020\u0006HÆ\u0003J\t\u0010\u0013\u001a\u00020\bHÆ\u0003J'\u0010\u0014\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00042\b\b\u0002\u0010\u0005\u001a\u00020\u00062\b\b\u0002\u0010\u0007\u001a\u00020\bHÆ\u0001J\u0013\u0010\u0015\u001a\u00020\u00162\b\u0010\u0017\u001a\u0004\u0018\u00010\u0018HÖ\u0003J\t\u0010\u0019\u001a\u00020\u001aHÖ\u0001J\t\u0010\u001b\u001a\u00020\u001cHÖ\u0001R\u0011\u0010\u0003\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0014\u0010\u0007\u001a\u00020\bX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010¨\u0006\u001d"}, m122960d2 = {"Lcom/expedia/bookings/data/sdui/profile/SDUIProfileActions$SDUIProfileLinkAction;", "Lcom/expedia/bookings/data/sdui/profile/SDUIProfileActions;", "Lcom/expedia/bookings/data/sdui/SDUIAction;", "resource", "Lcom/expedia/bookings/data/sdui/profile/SDUIProfileUri;", "target", "Lcom/expedia/bookings/data/sdui/profile/SDUIProfileLinkTarget;", "analytics", "Lcom/expedia/bookings/data/sdui/SDUIAnalytics;", "<init>", "(Lcom/expedia/bookings/data/sdui/profile/SDUIProfileUri;Lcom/expedia/bookings/data/sdui/profile/SDUIProfileLinkTarget;Lcom/expedia/bookings/data/sdui/SDUIAnalytics;)V", "getResource", "()Lcom/expedia/bookings/data/sdui/profile/SDUIProfileUri;", "getTarget", "()Lcom/expedia/bookings/data/sdui/profile/SDUIProfileLinkTarget;", "getAnalytics", "()Lcom/expedia/bookings/data/sdui/SDUIAnalytics;", "component1", "component2", "component3", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final /* data */ class SDUIProfileLinkAction extends SDUIProfileActions implements SDUIAction {

        @NotNull
        private final SDUIAnalytics analytics;

        @NotNull
        private final SDUIProfileUri resource;

        @NotNull
        private final SDUIProfileLinkTarget target;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public SDUIProfileLinkAction(@NotNull SDUIProfileUri resource, @NotNull SDUIProfileLinkTarget target, @NotNull SDUIAnalytics analytics) {
            super(null);
            Intrinsics.checkNotNullParameter(resource, "resource");
            Intrinsics.checkNotNullParameter(target, "target");
            Intrinsics.checkNotNullParameter(analytics, "analytics");
            this.resource = resource;
            this.target = target;
            this.analytics = analytics;
        }

        public static /* synthetic */ SDUIProfileLinkAction copy$default(SDUIProfileLinkAction sDUIProfileLinkAction, SDUIProfileUri sDUIProfileUri, SDUIProfileLinkTarget sDUIProfileLinkTarget, SDUIAnalytics sDUIAnalytics, int i14, Object obj) {
            if ((i14 & 1) != 0) {
                sDUIProfileUri = sDUIProfileLinkAction.resource;
            }
            if ((i14 & 2) != 0) {
                sDUIProfileLinkTarget = sDUIProfileLinkAction.target;
            }
            if ((i14 & 4) != 0) {
                sDUIAnalytics = sDUIProfileLinkAction.analytics;
            }
            return sDUIProfileLinkAction.copy(sDUIProfileUri, sDUIProfileLinkTarget, sDUIAnalytics);
        }

        @NotNull
        /* renamed from: component1, reason: from getter */
        public final SDUIProfileUri getResource() {
            return this.resource;
        }

        @NotNull
        /* renamed from: component2, reason: from getter */
        public final SDUIProfileLinkTarget getTarget() {
            return this.target;
        }

        @NotNull
        /* renamed from: component3, reason: from getter */
        public final SDUIAnalytics getAnalytics() {
            return this.analytics;
        }

        @NotNull
        public final SDUIProfileLinkAction copy(@NotNull SDUIProfileUri resource, @NotNull SDUIProfileLinkTarget target, @NotNull SDUIAnalytics analytics) {
            Intrinsics.checkNotNullParameter(resource, "resource");
            Intrinsics.checkNotNullParameter(target, "target");
            Intrinsics.checkNotNullParameter(analytics, "analytics");
            return new SDUIProfileLinkAction(resource, target, analytics);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof SDUIProfileLinkAction)) {
                return false;
            }
            SDUIProfileLinkAction sDUIProfileLinkAction = (SDUIProfileLinkAction) other;
            return Intrinsics.m123810e(this.resource, sDUIProfileLinkAction.resource) && this.target == sDUIProfileLinkAction.target && Intrinsics.m123810e(this.analytics, sDUIProfileLinkAction.analytics);
        }

        @Override // com.expedia.bookings.data.sdui.SDUIAction
        @NotNull
        public SDUIAnalytics getAnalytics() {
            return this.analytics;
        }

        @NotNull
        public final SDUIProfileUri getResource() {
            return this.resource;
        }

        @NotNull
        public final SDUIProfileLinkTarget getTarget() {
            return this.target;
        }

        public int hashCode() {
            return (((this.resource.hashCode() * 31) + this.target.hashCode()) * 31) + this.analytics.hashCode();
        }

        @NotNull
        public String toString() {
            return "SDUIProfileLinkAction(resource=" + this.resource + ", target=" + this.target + ", analytics=" + this.analytics + ")";
        }
    }

    /* compiled from: SDUIProfileComponent.kt */
    @Metadata(m122959d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u00012\u00020\u0002B!\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\t\u0010\nJ\t\u0010\u0011\u001a\u00020\u0004HÆ\u0003J\t\u0010\u0012\u001a\u00020\u0006HÆ\u0003J\u000b\u0010\u0013\u001a\u0004\u0018\u00010\bHÆ\u0003J)\u0010\u0014\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00042\b\b\u0002\u0010\u0005\u001a\u00020\u00062\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\bHÆ\u0001J\u0013\u0010\u0015\u001a\u00020\u00162\b\u0010\u0017\u001a\u0004\u0018\u00010\u0018HÖ\u0003J\t\u0010\u0019\u001a\u00020\u001aHÖ\u0001J\t\u0010\u001b\u001a\u00020\u0006HÖ\u0001R\u0014\u0010\u0003\u001a\u00020\u0004X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0013\u0010\u0007\u001a\u0004\u0018\u00010\b¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010¨\u0006\u001c"}, m122960d2 = {"Lcom/expedia/bookings/data/sdui/profile/SDUIProfileActions$SDUIProfileWizardSubmitAction;", "Lcom/expedia/bookings/data/sdui/profile/SDUIProfileActions;", "Lcom/expedia/bookings/data/sdui/SDUIAction;", "analytics", "Lcom/expedia/bookings/data/sdui/SDUIAnalytics;", "actionContext", "", "inputSource", "Lcom/expedia/bookings/data/sdui/profile/SDUIProfileInputSource;", "<init>", "(Lcom/expedia/bookings/data/sdui/SDUIAnalytics;Ljava/lang/String;Lcom/expedia/bookings/data/sdui/profile/SDUIProfileInputSource;)V", "getAnalytics", "()Lcom/expedia/bookings/data/sdui/SDUIAnalytics;", "getActionContext", "()Ljava/lang/String;", "getInputSource", "()Lcom/expedia/bookings/data/sdui/profile/SDUIProfileInputSource;", "component1", "component2", "component3", "copy", "equals", "", "other", "", "hashCode", "", "toString", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final /* data */ class SDUIProfileWizardSubmitAction extends SDUIProfileActions implements SDUIAction {

        @NotNull
        private final String actionContext;

        @NotNull
        private final SDUIAnalytics analytics;
        private final SDUIProfileInputSource inputSource;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public SDUIProfileWizardSubmitAction(@NotNull SDUIAnalytics analytics, @NotNull String actionContext, SDUIProfileInputSource sDUIProfileInputSource) {
            super(null);
            Intrinsics.checkNotNullParameter(analytics, "analytics");
            Intrinsics.checkNotNullParameter(actionContext, "actionContext");
            this.analytics = analytics;
            this.actionContext = actionContext;
            this.inputSource = sDUIProfileInputSource;
        }

        public static /* synthetic */ SDUIProfileWizardSubmitAction copy$default(SDUIProfileWizardSubmitAction sDUIProfileWizardSubmitAction, SDUIAnalytics sDUIAnalytics, String str, SDUIProfileInputSource sDUIProfileInputSource, int i14, Object obj) {
            if ((i14 & 1) != 0) {
                sDUIAnalytics = sDUIProfileWizardSubmitAction.analytics;
            }
            if ((i14 & 2) != 0) {
                str = sDUIProfileWizardSubmitAction.actionContext;
            }
            if ((i14 & 4) != 0) {
                sDUIProfileInputSource = sDUIProfileWizardSubmitAction.inputSource;
            }
            return sDUIProfileWizardSubmitAction.copy(sDUIAnalytics, str, sDUIProfileInputSource);
        }

        @NotNull
        /* renamed from: component1, reason: from getter */
        public final SDUIAnalytics getAnalytics() {
            return this.analytics;
        }

        @NotNull
        /* renamed from: component2, reason: from getter */
        public final String getActionContext() {
            return this.actionContext;
        }

        /* renamed from: component3, reason: from getter */
        public final SDUIProfileInputSource getInputSource() {
            return this.inputSource;
        }

        @NotNull
        public final SDUIProfileWizardSubmitAction copy(@NotNull SDUIAnalytics analytics, @NotNull String actionContext, SDUIProfileInputSource inputSource) {
            Intrinsics.checkNotNullParameter(analytics, "analytics");
            Intrinsics.checkNotNullParameter(actionContext, "actionContext");
            return new SDUIProfileWizardSubmitAction(analytics, actionContext, inputSource);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof SDUIProfileWizardSubmitAction)) {
                return false;
            }
            SDUIProfileWizardSubmitAction sDUIProfileWizardSubmitAction = (SDUIProfileWizardSubmitAction) other;
            return Intrinsics.m123810e(this.analytics, sDUIProfileWizardSubmitAction.analytics) && Intrinsics.m123810e(this.actionContext, sDUIProfileWizardSubmitAction.actionContext) && Intrinsics.m123810e(this.inputSource, sDUIProfileWizardSubmitAction.inputSource);
        }

        @NotNull
        public final String getActionContext() {
            return this.actionContext;
        }

        @Override // com.expedia.bookings.data.sdui.SDUIAction
        @NotNull
        public SDUIAnalytics getAnalytics() {
            return this.analytics;
        }

        public final SDUIProfileInputSource getInputSource() {
            return this.inputSource;
        }

        public int hashCode() {
            int iHashCode = ((this.analytics.hashCode() * 31) + this.actionContext.hashCode()) * 31;
            SDUIProfileInputSource sDUIProfileInputSource = this.inputSource;
            return iHashCode + (sDUIProfileInputSource == null ? 0 : sDUIProfileInputSource.hashCode());
        }

        @NotNull
        public String toString() {
            return "SDUIProfileWizardSubmitAction(analytics=" + this.analytics + ", actionContext=" + this.actionContext + ", inputSource=" + this.inputSource + ")";
        }
    }

    public /* synthetic */ SDUIProfileActions(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    private SDUIProfileActions() {
    }
}
