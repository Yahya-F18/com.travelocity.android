package nu;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.bookings.utils.Constants;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.IconElement;
import ke.ClientSideAnalytics;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import ma.InterfaceC46486m0;
import md0.cq1;
import md0.zp1;
import org.jetbrains.annotations.NotNull;
import re.IconFragment;

/* compiled from: InsurtechExperienceDialogTrigger.kt */
@Metadata(m122959d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u001d\b\u0086\b\u0018\u00002\u00020\u0001:\u0003\u001f\"&BW\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\n\u001a\u00020\u0002\u0012\u0006\u0010\f\u001a\u00020\u000b\u0012\b\u0010\r\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\u000f\u001a\u00020\u000e\u0012\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010¢\u0006\u0004\b\u0012\u0010\u0013J\u0010\u0010\u0014\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0014\u0010\u0015J\u0010\u0010\u0017\u001a\u00020\u0016HÖ\u0001¢\u0006\u0004\b\u0017\u0010\u0018J\u001a\u0010\u001b\u001a\u00020\u000b2\b\u0010\u001a\u001a\u0004\u0018\u00010\u0019HÖ\u0003¢\u0006\u0004\b\u001b\u0010\u001cR\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u001d\u0010\u001e\u001a\u0004\b\u001f\u0010\u0015R\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b \u0010!\u001a\u0004\b\"\u0010#R\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b$\u0010%\u001a\u0004\b&\u0010'R\u0017\u0010\t\u001a\u00020\b8\u0006¢\u0006\f\n\u0004\b(\u0010)\u001a\u0004\b$\u0010*R\u0017\u0010\n\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b+\u0010\u001e\u001a\u0004\b(\u0010\u0015R\u0017\u0010\f\u001a\u00020\u000b8\u0006¢\u0006\f\n\u0004\b,\u0010-\u001a\u0004\b\u001d\u0010.R\u0019\u0010\r\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b/\u0010\u001e\u001a\u0004\b+\u0010\u0015R\u0017\u0010\u000f\u001a\u00020\u000e8\u0006¢\u0006\f\n\u0004\b0\u00101\u001a\u0004\b,\u00102R\u0019\u0010\u0011\u001a\u0004\u0018\u00010\u00108\u0006¢\u0006\f\n\u0004\b3\u00104\u001a\u0004\b \u00105¨\u00066"}, m122960d2 = {"Lnu/b0;", "Lma/m0;", "", Constants.HOTEL_FILTER_ACCESSIBILITY, "Lnu/b0$a;", "analytics", "Lnu/b0$b;", "clientAction", "Lmd0/zp1;", "insurtechDialogAction", "insurtechDialogId", "", "disabled", "primary", "Lmd0/cq1;", "triggerType", "Lnu/b0$c;", IconElement.JSON_PROPERTY_ICON, "<init>", "(Ljava/lang/String;Lnu/b0$a;Lnu/b0$b;Lmd0/zp1;Ljava/lang/String;ZLjava/lang/String;Lmd0/cq1;Lnu/b0$c;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "equals", "(Ljava/lang/Object;)Z", "d", "Ljava/lang/String;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "e", "Lnu/b0$a;", "b", "()Lnu/b0$a;", PhoneLaunchActivity.TAG, "Lnu/b0$b;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "()Lnu/b0$b;", "g", "Lmd0/zp1;", "()Lmd0/zp1;", "h", "i", "Z", "()Z", "j", "k", "Lmd0/cq1;", "()Lmd0/cq1;", "l", "Lnu/b0$c;", "()Lnu/b0$c;", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: nu.b0, reason: from toString */
/* loaded from: classes15.dex */
public final /* data */ class InsurtechExperienceDialogTrigger implements InterfaceC46486m0 {

    /* renamed from: d, reason: from kotlin metadata and from toString */
    public final String accessibility;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    public final Analytics analytics;

    /* renamed from: f, reason: from kotlin metadata and from toString */
    @NotNull
    public final ClientAction clientAction;

    /* renamed from: g, reason: from kotlin metadata and from toString */
    @NotNull
    public final zp1 insurtechDialogAction;

    /* renamed from: h, reason: from kotlin metadata and from toString */
    @NotNull
    public final String insurtechDialogId;

    /* renamed from: i, reason: from kotlin metadata and from toString */
    public final boolean disabled;

    /* renamed from: j, reason: from kotlin metadata and from toString */
    public final String primary;

    /* renamed from: k, reason: from kotlin metadata and from toString */
    @NotNull
    public final cq1 triggerType;

    /* renamed from: l, reason: from kotlin metadata and from toString */
    public final Icon icon;

    /* compiled from: InsurtechExperienceDialogTrigger.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lnu/b0$a;", "", "", "__typename", "Lke/l;", "clientSideAnalytics", "<init>", "(Ljava/lang/String;Lke/l;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lke/l;", "()Lke/l;", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: nu.b0$a, reason: from toString */
    public static final /* data */ class Analytics {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final ClientSideAnalytics clientSideAnalytics;

        public Analytics(@NotNull String __typename, @NotNull ClientSideAnalytics clientSideAnalytics) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(clientSideAnalytics, "clientSideAnalytics");
            this.__typename = __typename;
            this.clientSideAnalytics = clientSideAnalytics;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final ClientSideAnalytics getClientSideAnalytics() {
            return this.clientSideAnalytics;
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
            if (!(other instanceof Analytics)) {
                return false;
            }
            Analytics analytics = (Analytics) other;
            return Intrinsics.m123810e(this.__typename, analytics.__typename) && Intrinsics.m123810e(this.clientSideAnalytics, analytics.clientSideAnalytics);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.clientSideAnalytics.hashCode();
        }

        @NotNull
        public String toString() {
            return "Analytics(__typename=" + this.__typename + ", clientSideAnalytics=" + this.clientSideAnalytics + ")";
        }
    }

    /* compiled from: InsurtechExperienceDialogTrigger.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lnu/b0$b;", "", "", "__typename", "Lnu/y;", "insurtechDialogTriggerAction", "<init>", "(Ljava/lang/String;Lnu/y;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lnu/y;", "()Lnu/y;", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: nu.b0$b, reason: from toString */
    public static final /* data */ class ClientAction {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final InsurtechDialogTriggerAction insurtechDialogTriggerAction;

        public ClientAction(@NotNull String __typename, @NotNull InsurtechDialogTriggerAction insurtechDialogTriggerAction) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(insurtechDialogTriggerAction, "insurtechDialogTriggerAction");
            this.__typename = __typename;
            this.insurtechDialogTriggerAction = insurtechDialogTriggerAction;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final InsurtechDialogTriggerAction getInsurtechDialogTriggerAction() {
            return this.insurtechDialogTriggerAction;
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
            if (!(other instanceof ClientAction)) {
                return false;
            }
            ClientAction clientAction = (ClientAction) other;
            return Intrinsics.m123810e(this.__typename, clientAction.__typename) && Intrinsics.m123810e(this.insurtechDialogTriggerAction, clientAction.insurtechDialogTriggerAction);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.insurtechDialogTriggerAction.hashCode();
        }

        @NotNull
        public String toString() {
            return "ClientAction(__typename=" + this.__typename + ", insurtechDialogTriggerAction=" + this.insurtechDialogTriggerAction + ")";
        }
    }

    /* compiled from: InsurtechExperienceDialogTrigger.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lnu/b0$c;", "", "", "__typename", "Lre/kx;", "iconFragment", "<init>", "(Ljava/lang/String;Lre/kx;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lre/kx;", "()Lre/kx;", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: nu.b0$c, reason: from toString */
    public static final /* data */ class Icon {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final IconFragment iconFragment;

        public Icon(@NotNull String __typename, @NotNull IconFragment iconFragment) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(iconFragment, "iconFragment");
            this.__typename = __typename;
            this.iconFragment = iconFragment;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final IconFragment getIconFragment() {
            return this.iconFragment;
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
            if (!(other instanceof Icon)) {
                return false;
            }
            Icon icon = (Icon) other;
            return Intrinsics.m123810e(this.__typename, icon.__typename) && Intrinsics.m123810e(this.iconFragment, icon.iconFragment);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.iconFragment.hashCode();
        }

        @NotNull
        public String toString() {
            return "Icon(__typename=" + this.__typename + ", iconFragment=" + this.iconFragment + ")";
        }
    }

    public InsurtechExperienceDialogTrigger(String str, Analytics analytics, @NotNull ClientAction clientAction, @NotNull zp1 insurtechDialogAction, @NotNull String insurtechDialogId, boolean z14, String str2, @NotNull cq1 triggerType, Icon icon) {
        Intrinsics.checkNotNullParameter(clientAction, "clientAction");
        Intrinsics.checkNotNullParameter(insurtechDialogAction, "insurtechDialogAction");
        Intrinsics.checkNotNullParameter(insurtechDialogId, "insurtechDialogId");
        Intrinsics.checkNotNullParameter(triggerType, "triggerType");
        this.accessibility = str;
        this.analytics = analytics;
        this.clientAction = clientAction;
        this.insurtechDialogAction = insurtechDialogAction;
        this.insurtechDialogId = insurtechDialogId;
        this.disabled = z14;
        this.primary = str2;
        this.triggerType = triggerType;
        this.icon = icon;
    }

    /* renamed from: a, reason: from getter */
    public final String getAccessibility() {
        return this.accessibility;
    }

    /* renamed from: b, reason: from getter */
    public final Analytics getAnalytics() {
        return this.analytics;
    }

    @NotNull
    /* renamed from: c, reason: from getter */
    public final ClientAction getClientAction() {
        return this.clientAction;
    }

    /* renamed from: d, reason: from getter */
    public final boolean getDisabled() {
        return this.disabled;
    }

    /* renamed from: e, reason: from getter */
    public final Icon getIcon() {
        return this.icon;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof InsurtechExperienceDialogTrigger)) {
            return false;
        }
        InsurtechExperienceDialogTrigger insurtechExperienceDialogTrigger = (InsurtechExperienceDialogTrigger) other;
        return Intrinsics.m123810e(this.accessibility, insurtechExperienceDialogTrigger.accessibility) && Intrinsics.m123810e(this.analytics, insurtechExperienceDialogTrigger.analytics) && Intrinsics.m123810e(this.clientAction, insurtechExperienceDialogTrigger.clientAction) && this.insurtechDialogAction == insurtechExperienceDialogTrigger.insurtechDialogAction && Intrinsics.m123810e(this.insurtechDialogId, insurtechExperienceDialogTrigger.insurtechDialogId) && this.disabled == insurtechExperienceDialogTrigger.disabled && Intrinsics.m123810e(this.primary, insurtechExperienceDialogTrigger.primary) && this.triggerType == insurtechExperienceDialogTrigger.triggerType && Intrinsics.m123810e(this.icon, insurtechExperienceDialogTrigger.icon);
    }

    @NotNull
    /* renamed from: f, reason: from getter */
    public final zp1 getInsurtechDialogAction() {
        return this.insurtechDialogAction;
    }

    @NotNull
    /* renamed from: g, reason: from getter */
    public final String getInsurtechDialogId() {
        return this.insurtechDialogId;
    }

    /* renamed from: h, reason: from getter */
    public final String getPrimary() {
        return this.primary;
    }

    public int hashCode() {
        String str = this.accessibility;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        Analytics analytics = this.analytics;
        int iHashCode2 = (((((((((iHashCode + (analytics == null ? 0 : analytics.hashCode())) * 31) + this.clientAction.hashCode()) * 31) + this.insurtechDialogAction.hashCode()) * 31) + this.insurtechDialogId.hashCode()) * 31) + Boolean.hashCode(this.disabled)) * 31;
        String str2 = this.primary;
        int iHashCode3 = (((iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31) + this.triggerType.hashCode()) * 31;
        Icon icon = this.icon;
        return iHashCode3 + (icon != null ? icon.hashCode() : 0);
    }

    @NotNull
    /* renamed from: i, reason: from getter */
    public final cq1 getTriggerType() {
        return this.triggerType;
    }

    @NotNull
    public String toString() {
        return "InsurtechExperienceDialogTrigger(accessibility=" + this.accessibility + ", analytics=" + this.analytics + ", clientAction=" + this.clientAction + ", insurtechDialogAction=" + this.insurtechDialogAction + ", insurtechDialogId=" + this.insurtechDialogId + ", disabled=" + this.disabled + ", primary=" + this.primary + ", triggerType=" + this.triggerType + ", icon=" + this.icon + ")";
    }
}
