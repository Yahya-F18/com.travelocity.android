package vx2;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import re.VirtualAgentControlButtonFragment;
import re.VirtualAgentControlTertiaryButtonFragment;

/* compiled from: VacChatModels.kt */
@Metadata(m122959d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0011\b\u0087\b\u0018\u00002\u00020\u0001BM\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0002\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0007\u0012\u0010\u0010\u000b\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\n\u0018\u00010\t\u0012\b\u0010\f\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u000f\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u0010\u0010\u0012\u001a\u00020\u0011HÖ\u0001¢\u0006\u0004\b\u0012\u0010\u0013J\u001a\u0010\u0017\u001a\u00020\u00162\b\u0010\u0015\u001a\u0004\u0018\u00010\u0014HÖ\u0003¢\u0006\u0004\b\u0017\u0010\u0018R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u001b\u0010\u0010R\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001b\u0010\u001a\u001a\u0004\b\u0019\u0010\u0010R\"\u0010\u0005\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001c\u0010\u001a\u001a\u0004\b\u001d\u0010\u0010\"\u0004\b\u001e\u0010\u001fR\u001a\u0010\u0006\u001a\u00020\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u001d\u0010\u001a\u001a\u0004\b\u001c\u0010\u0010R\u0019\u0010\b\u001a\u0004\u0018\u00010\u00078\u0006¢\u0006\f\n\u0004\b \u0010!\u001a\u0004\b \u0010\"R!\u0010\u000b\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\n\u0018\u00010\t8\u0006¢\u0006\f\n\u0004\b#\u0010$\u001a\u0004\b#\u0010%R\u0019\u0010\f\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b&\u0010\u001a\u001a\u0004\b&\u0010\u0010¨\u0006'"}, m122960d2 = {"Lvx2/k0;", "Lvx2/o0;", "", "avatarUrl", "avatarDescription", "headingText", "buttonIconId", "Lre/yg0;", "menuSettingsbutton", "", "Lre/lg0$a;", "removeAnalytics", "visuallyHiddenHeaderAccessibilityLabel", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lre/yg0;Ljava/util/List;Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "d", "setHeadingText", "(Ljava/lang/String;)V", "e", "Lre/yg0;", "()Lre/yg0;", PhoneLaunchActivity.TAG, "Ljava/util/List;", "()Ljava/util/List;", "g", "virtual-agent_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: vx2.k0, reason: from toString */
/* loaded from: classes2.dex */
public final /* data */ class VacChatHeaderData extends AbstractC78530o0 {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    @NotNull
    public final String avatarUrl;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    @NotNull
    public final String avatarDescription;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    @NotNull
    public String headingText;

    /* renamed from: d, reason: from kotlin metadata and from toString */
    @NotNull
    public final String buttonIconId;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    public final VirtualAgentControlTertiaryButtonFragment menuSettingsbutton;

    /* renamed from: f, reason: from kotlin metadata and from toString */
    public final List<VirtualAgentControlButtonFragment.Analytic> removeAnalytics;

    /* renamed from: g, reason: from kotlin metadata and from toString */
    public final String visuallyHiddenHeaderAccessibilityLabel;

    public VacChatHeaderData(@NotNull String avatarUrl, @NotNull String avatarDescription, @NotNull String headingText, @NotNull String buttonIconId, VirtualAgentControlTertiaryButtonFragment virtualAgentControlTertiaryButtonFragment, List<VirtualAgentControlButtonFragment.Analytic> list, String str) {
        Intrinsics.checkNotNullParameter(avatarUrl, "avatarUrl");
        Intrinsics.checkNotNullParameter(avatarDescription, "avatarDescription");
        Intrinsics.checkNotNullParameter(headingText, "headingText");
        Intrinsics.checkNotNullParameter(buttonIconId, "buttonIconId");
        this.avatarUrl = avatarUrl;
        this.avatarDescription = avatarDescription;
        this.headingText = headingText;
        this.buttonIconId = buttonIconId;
        this.menuSettingsbutton = virtualAgentControlTertiaryButtonFragment;
        this.removeAnalytics = list;
        this.visuallyHiddenHeaderAccessibilityLabel = str;
    }

    @NotNull
    /* renamed from: a, reason: from getter */
    public final String getAvatarDescription() {
        return this.avatarDescription;
    }

    @NotNull
    /* renamed from: b, reason: from getter */
    public final String getAvatarUrl() {
        return this.avatarUrl;
    }

    @NotNull
    /* renamed from: c, reason: from getter */
    public String getButtonIconId() {
        return this.buttonIconId;
    }

    @NotNull
    /* renamed from: d, reason: from getter */
    public final String getHeadingText() {
        return this.headingText;
    }

    /* renamed from: e, reason: from getter */
    public final VirtualAgentControlTertiaryButtonFragment getMenuSettingsbutton() {
        return this.menuSettingsbutton;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof VacChatHeaderData)) {
            return false;
        }
        VacChatHeaderData vacChatHeaderData = (VacChatHeaderData) other;
        return Intrinsics.m123810e(this.avatarUrl, vacChatHeaderData.avatarUrl) && Intrinsics.m123810e(this.avatarDescription, vacChatHeaderData.avatarDescription) && Intrinsics.m123810e(this.headingText, vacChatHeaderData.headingText) && Intrinsics.m123810e(this.buttonIconId, vacChatHeaderData.buttonIconId) && Intrinsics.m123810e(this.menuSettingsbutton, vacChatHeaderData.menuSettingsbutton) && Intrinsics.m123810e(this.removeAnalytics, vacChatHeaderData.removeAnalytics) && Intrinsics.m123810e(this.visuallyHiddenHeaderAccessibilityLabel, vacChatHeaderData.visuallyHiddenHeaderAccessibilityLabel);
    }

    /* renamed from: f */
    public final List<VirtualAgentControlButtonFragment.Analytic> m246510f() {
        return this.removeAnalytics;
    }

    /* renamed from: g, reason: from getter */
    public final String getVisuallyHiddenHeaderAccessibilityLabel() {
        return this.visuallyHiddenHeaderAccessibilityLabel;
    }

    public int hashCode() {
        int iHashCode = ((((((this.avatarUrl.hashCode() * 31) + this.avatarDescription.hashCode()) * 31) + this.headingText.hashCode()) * 31) + this.buttonIconId.hashCode()) * 31;
        VirtualAgentControlTertiaryButtonFragment virtualAgentControlTertiaryButtonFragment = this.menuSettingsbutton;
        int iHashCode2 = (iHashCode + (virtualAgentControlTertiaryButtonFragment == null ? 0 : virtualAgentControlTertiaryButtonFragment.hashCode())) * 31;
        List<VirtualAgentControlButtonFragment.Analytic> list = this.removeAnalytics;
        int iHashCode3 = (iHashCode2 + (list == null ? 0 : list.hashCode())) * 31;
        String str = this.visuallyHiddenHeaderAccessibilityLabel;
        return iHashCode3 + (str != null ? str.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "VacChatHeaderData(avatarUrl=" + this.avatarUrl + ", avatarDescription=" + this.avatarDescription + ", headingText=" + this.headingText + ", buttonIconId=" + this.buttonIconId + ", menuSettingsbutton=" + this.menuSettingsbutton + ", removeAnalytics=" + this.removeAnalytics + ", visuallyHiddenHeaderAccessibilityLabel=" + this.visuallyHiddenHeaderAccessibilityLabel + ")";
    }
}
