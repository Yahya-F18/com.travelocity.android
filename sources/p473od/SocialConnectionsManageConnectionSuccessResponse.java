package p473od;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.TextNodeElement;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import ma.InterfaceC46486m0;
import org.jetbrains.annotations.NotNull;

/* compiled from: SocialConnectionsManageConnectionSuccessResponse.kt */
@Metadata(m122959d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\f\b\u0087\b\u0018\u00002\u00020\u0001:\u0003\u0016\u001c\u001aB\u001d\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\r\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u001a\u0010\u0012\u001a\u00020\u00112\b\u0010\u0010\u001a\u0004\u0018\u00010\u000fHÖ\u0003¢\u0006\u0004\b\u0012\u0010\u0013R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017R\u001d\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u001a\u0010\u001b¨\u0006\u001d"}, m122960d2 = {"Lod/w1;", "Lma/m0;", "Lod/w1$a;", "action", "", "Lod/w1$c;", "updatedSections", "<init>", "(Lod/w1$a;Ljava/util/List;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "d", "Lod/w1$a;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Lod/w1$a;", "e", "Ljava/util/List;", "b", "()Ljava/util/List;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "connections_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: od.w1, reason: from toString */
/* loaded from: classes12.dex */
public final /* data */ class SocialConnectionsManageConnectionSuccessResponse implements InterfaceC46486m0 {

    /* renamed from: d, reason: from kotlin metadata and from toString */
    @NotNull
    public final Action action;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    @NotNull
    public final List<UpdatedSection> updatedSections;

    /* compiled from: SocialConnectionsManageConnectionSuccessResponse.kt */
    @Metadata(m122959d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000e\u001a\u00020\r2\b\u0010\f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000e\u0010\u000fR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0010\u0010\u0012¨\u0006\u0013"}, m122960d2 = {"Lod/w1$a;", "", "Lod/w1$b;", "toast", "<init>", "(Lod/w1$b;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lod/w1$b;", "()Lod/w1$b;", "connections_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: od.w1$a, reason: from toString */
    public static final /* data */ class Action {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final Toast toast;

        public Action(@NotNull Toast toast) {
            Intrinsics.checkNotNullParameter(toast, "toast");
            this.toast = toast;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final Toast getToast() {
            return this.toast;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof Action) && Intrinsics.m123810e(this.toast, ((Action) other).toast);
        }

        public int hashCode() {
            return this.toast.hashCode();
        }

        @NotNull
        public String toString() {
            return "Action(toast=" + this.toast + ")";
        }
    }

    /* compiled from: SocialConnectionsManageConnectionSuccessResponse.kt */
    @Metadata(m122959d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0087\b\u0018\u00002\u00020\u0001B\u0019\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\u0007\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000e\u001a\u00020\r2\b\u0010\f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000e\u0010\u000fR\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0010\u0010\bR\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0011\u001a\u0004\b\u0012\u0010\b¨\u0006\u0013"}, m122960d2 = {"Lod/w1$b;", "", "", "actionText", TextNodeElement.JSON_PROPERTY_TEXT, "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "connections_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: od.w1$b, reason: from toString */
    public static final /* data */ class Toast {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        public final String actionText;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final String text;

        public Toast(String str, @NotNull String text) {
            Intrinsics.checkNotNullParameter(text, "text");
            this.actionText = str;
            this.text = text;
        }

        /* renamed from: a, reason: from getter */
        public final String getActionText() {
            return this.actionText;
        }

        @NotNull
        /* renamed from: b, reason: from getter */
        public final String getText() {
            return this.text;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Toast)) {
                return false;
            }
            Toast toast = (Toast) other;
            return Intrinsics.m123810e(this.actionText, toast.actionText) && Intrinsics.m123810e(this.text, toast.text);
        }

        public int hashCode() {
            String str = this.actionText;
            return ((str == null ? 0 : str.hashCode()) * 31) + this.text.hashCode();
        }

        @NotNull
        public String toString() {
            return "Toast(actionText=" + this.actionText + ", text=" + this.text + ")";
        }
    }

    /* compiled from: SocialConnectionsManageConnectionSuccessResponse.kt */
    @Metadata(m122959d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0011\b\u0087\b\u0018\u00002\u00020\u0001B7\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\t\u001a\u0004\u0018\u00010\b\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\n¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000e\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0011\u001a\u00020\u0010HÖ\u0001¢\u0006\u0004\b\u0011\u0010\u0012J\u001a\u0010\u0015\u001a\u00020\u00142\b\u0010\u0013\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0015\u0010\u0016R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0019\u0010\u000fR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u0017\u0010\u001cR\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\u001d\u0010\u001e\u001a\u0004\b\u001a\u0010\u001fR\u0019\u0010\t\u001a\u0004\u0018\u00010\b8\u0006¢\u0006\f\n\u0004\b \u0010!\u001a\u0004\b\u001d\u0010\"R\u0019\u0010\u000b\u001a\u0004\u0018\u00010\n8\u0006¢\u0006\f\n\u0004\b\u0019\u0010#\u001a\u0004\b \u0010$¨\u0006%"}, m122960d2 = {"Lod/w1$c;", "", "", "__typename", "Lod/n;", "socialConnectionsHubAcceptedSection", "Lod/z;", "socialConnectionsHubPendingSection", "Lod/o0;", "socialConnectionsHubPotentialSection", "Lod/z0;", "socialConnectionsHubSentSection", "<init>", "(Ljava/lang/String;Lod/n;Lod/z;Lod/o0;Lod/z0;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "e", "b", "Lod/n;", "()Lod/n;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Lod/z;", "()Lod/z;", "d", "Lod/o0;", "()Lod/o0;", "Lod/z0;", "()Lod/z0;", "connections_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: od.w1$c, reason: from toString */
    public static final /* data */ class UpdatedSection {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        public final SocialConnectionsHubAcceptedSection socialConnectionsHubAcceptedSection;

        /* renamed from: c, reason: from kotlin metadata and from toString */
        public final SocialConnectionsHubPendingSection socialConnectionsHubPendingSection;

        /* renamed from: d, reason: from kotlin metadata and from toString */
        public final SocialConnectionsHubPotentialSection socialConnectionsHubPotentialSection;

        /* renamed from: e, reason: from kotlin metadata and from toString */
        public final SocialConnectionsHubSentSection socialConnectionsHubSentSection;

        public UpdatedSection(@NotNull String __typename, SocialConnectionsHubAcceptedSection socialConnectionsHubAcceptedSection, SocialConnectionsHubPendingSection socialConnectionsHubPendingSection, SocialConnectionsHubPotentialSection socialConnectionsHubPotentialSection, SocialConnectionsHubSentSection socialConnectionsHubSentSection) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            this.__typename = __typename;
            this.socialConnectionsHubAcceptedSection = socialConnectionsHubAcceptedSection;
            this.socialConnectionsHubPendingSection = socialConnectionsHubPendingSection;
            this.socialConnectionsHubPotentialSection = socialConnectionsHubPotentialSection;
            this.socialConnectionsHubSentSection = socialConnectionsHubSentSection;
        }

        /* renamed from: a, reason: from getter */
        public final SocialConnectionsHubAcceptedSection getSocialConnectionsHubAcceptedSection() {
            return this.socialConnectionsHubAcceptedSection;
        }

        /* renamed from: b, reason: from getter */
        public final SocialConnectionsHubPendingSection getSocialConnectionsHubPendingSection() {
            return this.socialConnectionsHubPendingSection;
        }

        /* renamed from: c, reason: from getter */
        public final SocialConnectionsHubPotentialSection getSocialConnectionsHubPotentialSection() {
            return this.socialConnectionsHubPotentialSection;
        }

        /* renamed from: d, reason: from getter */
        public final SocialConnectionsHubSentSection getSocialConnectionsHubSentSection() {
            return this.socialConnectionsHubSentSection;
        }

        @NotNull
        /* renamed from: e, reason: from getter */
        public final String get__typename() {
            return this.__typename;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof UpdatedSection)) {
                return false;
            }
            UpdatedSection updatedSection = (UpdatedSection) other;
            return Intrinsics.m123810e(this.__typename, updatedSection.__typename) && Intrinsics.m123810e(this.socialConnectionsHubAcceptedSection, updatedSection.socialConnectionsHubAcceptedSection) && Intrinsics.m123810e(this.socialConnectionsHubPendingSection, updatedSection.socialConnectionsHubPendingSection) && Intrinsics.m123810e(this.socialConnectionsHubPotentialSection, updatedSection.socialConnectionsHubPotentialSection) && Intrinsics.m123810e(this.socialConnectionsHubSentSection, updatedSection.socialConnectionsHubSentSection);
        }

        public int hashCode() {
            int iHashCode = this.__typename.hashCode() * 31;
            SocialConnectionsHubAcceptedSection socialConnectionsHubAcceptedSection = this.socialConnectionsHubAcceptedSection;
            int iHashCode2 = (iHashCode + (socialConnectionsHubAcceptedSection == null ? 0 : socialConnectionsHubAcceptedSection.hashCode())) * 31;
            SocialConnectionsHubPendingSection socialConnectionsHubPendingSection = this.socialConnectionsHubPendingSection;
            int iHashCode3 = (iHashCode2 + (socialConnectionsHubPendingSection == null ? 0 : socialConnectionsHubPendingSection.hashCode())) * 31;
            SocialConnectionsHubPotentialSection socialConnectionsHubPotentialSection = this.socialConnectionsHubPotentialSection;
            int iHashCode4 = (iHashCode3 + (socialConnectionsHubPotentialSection == null ? 0 : socialConnectionsHubPotentialSection.hashCode())) * 31;
            SocialConnectionsHubSentSection socialConnectionsHubSentSection = this.socialConnectionsHubSentSection;
            return iHashCode4 + (socialConnectionsHubSentSection != null ? socialConnectionsHubSentSection.hashCode() : 0);
        }

        @NotNull
        public String toString() {
            return "UpdatedSection(__typename=" + this.__typename + ", socialConnectionsHubAcceptedSection=" + this.socialConnectionsHubAcceptedSection + ", socialConnectionsHubPendingSection=" + this.socialConnectionsHubPendingSection + ", socialConnectionsHubPotentialSection=" + this.socialConnectionsHubPotentialSection + ", socialConnectionsHubSentSection=" + this.socialConnectionsHubSentSection + ")";
        }
    }

    public SocialConnectionsManageConnectionSuccessResponse(@NotNull Action action, @NotNull List<UpdatedSection> updatedSections) {
        Intrinsics.checkNotNullParameter(action, "action");
        Intrinsics.checkNotNullParameter(updatedSections, "updatedSections");
        this.action = action;
        this.updatedSections = updatedSections;
    }

    @NotNull
    /* renamed from: a, reason: from getter */
    public final Action getAction() {
        return this.action;
    }

    @NotNull
    /* renamed from: b */
    public final List<UpdatedSection> m178858b() {
        return this.updatedSections;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof SocialConnectionsManageConnectionSuccessResponse)) {
            return false;
        }
        SocialConnectionsManageConnectionSuccessResponse socialConnectionsManageConnectionSuccessResponse = (SocialConnectionsManageConnectionSuccessResponse) other;
        return Intrinsics.m123810e(this.action, socialConnectionsManageConnectionSuccessResponse.action) && Intrinsics.m123810e(this.updatedSections, socialConnectionsManageConnectionSuccessResponse.updatedSections);
    }

    public int hashCode() {
        return (this.action.hashCode() * 31) + this.updatedSections.hashCode();
    }

    @NotNull
    public String toString() {
        return "SocialConnectionsManageConnectionSuccessResponse(action=" + this.action + ", updatedSections=" + this.updatedSections + ")";
    }
}
