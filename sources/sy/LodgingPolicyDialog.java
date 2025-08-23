package sy;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import ma.InterfaceC46486m0;
import org.jetbrains.annotations.NotNull;
import p497oy.LodgingDialogToolbar;

/* compiled from: LodgingPolicyDialog.kt */
@Metadata(m122959d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0011\b\u0086\b\u0018\u00002\u00020\u0001:\u0003\u0018\"\u001bB+\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\b\u0010\t\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\f\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000f\u001a\u00020\u000eHÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u001a\u0010\u0014\u001a\u00020\u00132\b\u0010\u0012\u001a\u0004\u0018\u00010\u0011HÖ\u0003¢\u0006\u0004\b\u0014\u0010\u0015R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0018\u0010\rR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u001b\u0010\u001cR\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u001d\u0010\u001e\u001a\u0004\b\u0016\u0010\u001fR\u0019\u0010\t\u001a\u0004\u0018\u00010\b8\u0006¢\u0006\f\n\u0004\b \u0010!\u001a\u0004\b\"\u0010#¨\u0006$"}, m122960d2 = {"Lsy/s7;", "Lma/m0;", "", "analyticsPayload", "Lsy/s7$a;", "policyContent", "Lsy/s7$c;", "trigger", "Lsy/s7$b;", "toolbar", "<init>", "(Ljava/lang/String;Lsy/s7$a;Lsy/s7$c;Lsy/s7$b;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "d", "Ljava/lang/String;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "e", "Lsy/s7$a;", "b", "()Lsy/s7$a;", PhoneLaunchActivity.TAG, "Lsy/s7$c;", "()Lsy/s7$c;", "g", "Lsy/s7$b;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "()Lsy/s7$b;", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: sy.s7, reason: from toString */
/* loaded from: classes15.dex */
public final /* data */ class LodgingPolicyDialog implements InterfaceC46486m0 {

    /* renamed from: d, reason: from kotlin metadata and from toString */
    public final String analyticsPayload;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    @NotNull
    public final PolicyContent policyContent;

    /* renamed from: f, reason: from kotlin metadata and from toString */
    @NotNull
    public final Trigger trigger;

    /* renamed from: g, reason: from kotlin metadata and from toString */
    public final Toolbar toolbar;

    /* compiled from: LodgingPolicyDialog.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lsy/s7$a;", "", "", "__typename", "Lsy/r5;", "lodgingDetailedTimeline", "<init>", "(Ljava/lang/String;Lsy/r5;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lsy/r5;", "()Lsy/r5;", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: sy.s7$a, reason: from toString */
    public static final /* data */ class PolicyContent {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final LodgingDetailedTimeline lodgingDetailedTimeline;

        public PolicyContent(@NotNull String __typename, @NotNull LodgingDetailedTimeline lodgingDetailedTimeline) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(lodgingDetailedTimeline, "lodgingDetailedTimeline");
            this.__typename = __typename;
            this.lodgingDetailedTimeline = lodgingDetailedTimeline;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final LodgingDetailedTimeline getLodgingDetailedTimeline() {
            return this.lodgingDetailedTimeline;
        }

        @NotNull
        /* renamed from: b, reason: from getter */
        public final String get__typename() {
            return this.__typename;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof PolicyContent)) {
                return false;
            }
            PolicyContent policyContent = (PolicyContent) other;
            return Intrinsics.m123810e(this.__typename, policyContent.__typename) && Intrinsics.m123810e(this.lodgingDetailedTimeline, policyContent.lodgingDetailedTimeline);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.lodgingDetailedTimeline.hashCode();
        }

        @NotNull
        public String toString() {
            return "PolicyContent(__typename=" + this.__typename + ", lodgingDetailedTimeline=" + this.lodgingDetailedTimeline + ")";
        }
    }

    /* compiled from: LodgingPolicyDialog.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lsy/s7$b;", "", "", "__typename", "Loy/j7;", "lodgingDialogToolbar", "<init>", "(Ljava/lang/String;Loy/j7;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Loy/j7;", "()Loy/j7;", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: sy.s7$b, reason: from toString */
    public static final /* data */ class Toolbar {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final LodgingDialogToolbar lodgingDialogToolbar;

        public Toolbar(@NotNull String __typename, @NotNull LodgingDialogToolbar lodgingDialogToolbar) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(lodgingDialogToolbar, "lodgingDialogToolbar");
            this.__typename = __typename;
            this.lodgingDialogToolbar = lodgingDialogToolbar;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final LodgingDialogToolbar getLodgingDialogToolbar() {
            return this.lodgingDialogToolbar;
        }

        @NotNull
        /* renamed from: b, reason: from getter */
        public final String get__typename() {
            return this.__typename;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Toolbar)) {
                return false;
            }
            Toolbar toolbar = (Toolbar) other;
            return Intrinsics.m123810e(this.__typename, toolbar.__typename) && Intrinsics.m123810e(this.lodgingDialogToolbar, toolbar.lodgingDialogToolbar);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.lodgingDialogToolbar.hashCode();
        }

        @NotNull
        public String toString() {
            return "Toolbar(__typename=" + this.__typename + ", lodgingDialogToolbar=" + this.lodgingDialogToolbar + ")";
        }
    }

    /* compiled from: LodgingPolicyDialog.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lsy/s7$c;", "", "", "__typename", "Lsy/y5;", "lodgingDialogTriggerMessage", "<init>", "(Ljava/lang/String;Lsy/y5;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lsy/y5;", "()Lsy/y5;", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: sy.s7$c, reason: from toString */
    public static final /* data */ class Trigger {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final LodgingDialogTriggerMessage lodgingDialogTriggerMessage;

        public Trigger(@NotNull String __typename, @NotNull LodgingDialogTriggerMessage lodgingDialogTriggerMessage) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(lodgingDialogTriggerMessage, "lodgingDialogTriggerMessage");
            this.__typename = __typename;
            this.lodgingDialogTriggerMessage = lodgingDialogTriggerMessage;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final LodgingDialogTriggerMessage getLodgingDialogTriggerMessage() {
            return this.lodgingDialogTriggerMessage;
        }

        @NotNull
        /* renamed from: b, reason: from getter */
        public final String get__typename() {
            return this.__typename;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Trigger)) {
                return false;
            }
            Trigger trigger = (Trigger) other;
            return Intrinsics.m123810e(this.__typename, trigger.__typename) && Intrinsics.m123810e(this.lodgingDialogTriggerMessage, trigger.lodgingDialogTriggerMessage);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.lodgingDialogTriggerMessage.hashCode();
        }

        @NotNull
        public String toString() {
            return "Trigger(__typename=" + this.__typename + ", lodgingDialogTriggerMessage=" + this.lodgingDialogTriggerMessage + ")";
        }
    }

    public LodgingPolicyDialog(String str, @NotNull PolicyContent policyContent, @NotNull Trigger trigger, Toolbar toolbar) {
        Intrinsics.checkNotNullParameter(policyContent, "policyContent");
        Intrinsics.checkNotNullParameter(trigger, "trigger");
        this.analyticsPayload = str;
        this.policyContent = policyContent;
        this.trigger = trigger;
        this.toolbar = toolbar;
    }

    /* renamed from: a, reason: from getter */
    public final String getAnalyticsPayload() {
        return this.analyticsPayload;
    }

    @NotNull
    /* renamed from: b, reason: from getter */
    public final PolicyContent getPolicyContent() {
        return this.policyContent;
    }

    /* renamed from: c, reason: from getter */
    public final Toolbar getToolbar() {
        return this.toolbar;
    }

    @NotNull
    /* renamed from: d, reason: from getter */
    public final Trigger getTrigger() {
        return this.trigger;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof LodgingPolicyDialog)) {
            return false;
        }
        LodgingPolicyDialog lodgingPolicyDialog = (LodgingPolicyDialog) other;
        return Intrinsics.m123810e(this.analyticsPayload, lodgingPolicyDialog.analyticsPayload) && Intrinsics.m123810e(this.policyContent, lodgingPolicyDialog.policyContent) && Intrinsics.m123810e(this.trigger, lodgingPolicyDialog.trigger) && Intrinsics.m123810e(this.toolbar, lodgingPolicyDialog.toolbar);
    }

    public int hashCode() {
        String str = this.analyticsPayload;
        int iHashCode = (((((str == null ? 0 : str.hashCode()) * 31) + this.policyContent.hashCode()) * 31) + this.trigger.hashCode()) * 31;
        Toolbar toolbar = this.toolbar;
        return iHashCode + (toolbar != null ? toolbar.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "LodgingPolicyDialog(analyticsPayload=" + this.analyticsPayload + ", policyContent=" + this.policyContent + ", trigger=" + this.trigger + ", toolbar=" + this.toolbar + ")";
    }
}
