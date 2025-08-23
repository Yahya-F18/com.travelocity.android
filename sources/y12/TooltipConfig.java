package y12;

import com.expedia.bookings.growth.providers.GrowthMobileProviderImpl;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.IconElement;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import re.EgdsStylizedTextFragment;

/* compiled from: TooltipConfig.kt */
@Metadata(m122959d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0012\b\u0087\b\u0018\u00002\u00020\u0001B;\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\b\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\n¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000e\u001a\u00020\bHÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0011\u001a\u00020\u0010HÖ\u0001¢\u0006\u0004\b\u0011\u0010\u0012J\u001a\u0010\u0015\u001a\u00020\u00142\b\u0010\u0013\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0015\u0010\u0016R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0017\u0010\u0019R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u001c\u0010\u001dR\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\u001c\u0010\u001e\u001a\u0004\b\u001f\u0010 R\u0019\u0010\t\u001a\u0004\u0018\u00010\b8\u0006¢\u0006\f\n\u0004\b\u001f\u0010!\u001a\u0004\b\"\u0010\u000fR\u0019\u0010\u000b\u001a\u0004\u0018\u00010\n8\u0006¢\u0006\f\n\u0004\b#\u0010$\u001a\u0004\b\u001a\u0010%¨\u0006&"}, m122960d2 = {"Ly12/w0;", "", "Ly12/a0;", IconElement.JSON_PROPERTY_ICON, "Ly12/l0;", GrowthMobileProviderImpl.MESSAGE, "Lre/fu;", "title", "", "accessibilityText", "Ly12/g;", "impressionAnalytics", "<init>", "(Ly12/a0;Ly12/l0;Lre/fu;Ljava/lang/String;Ly12/g;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ly12/a0;", "()Ly12/a0;", "b", "Ly12/l0;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "()Ly12/l0;", "Lre/fu;", "d", "()Lre/fu;", "Ljava/lang/String;", "getAccessibilityText", "e", "Ly12/g;", "()Ly12/g;", "fast-track_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: y12.w0, reason: from toString */
/* loaded from: classes19.dex */
public final /* data */ class TooltipConfig {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    public final Icon icon;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    @NotNull
    public final PopUpMessage message;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    public final EgdsStylizedTextFragment title;

    /* renamed from: d, reason: from kotlin metadata and from toString */
    public final String accessibilityText;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    public final ClientSideAnalytics impressionAnalytics;

    public TooltipConfig(Icon icon, @NotNull PopUpMessage message, EgdsStylizedTextFragment egdsStylizedTextFragment, String str, ClientSideAnalytics clientSideAnalytics) {
        Intrinsics.checkNotNullParameter(message, "message");
        this.icon = icon;
        this.message = message;
        this.title = egdsStylizedTextFragment;
        this.accessibilityText = str;
        this.impressionAnalytics = clientSideAnalytics;
    }

    /* renamed from: a, reason: from getter */
    public final Icon getIcon() {
        return this.icon;
    }

    /* renamed from: b, reason: from getter */
    public final ClientSideAnalytics getImpressionAnalytics() {
        return this.impressionAnalytics;
    }

    @NotNull
    /* renamed from: c, reason: from getter */
    public final PopUpMessage getMessage() {
        return this.message;
    }

    /* renamed from: d, reason: from getter */
    public final EgdsStylizedTextFragment getTitle() {
        return this.title;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof TooltipConfig)) {
            return false;
        }
        TooltipConfig tooltipConfig = (TooltipConfig) other;
        return Intrinsics.m123810e(this.icon, tooltipConfig.icon) && Intrinsics.m123810e(this.message, tooltipConfig.message) && Intrinsics.m123810e(this.title, tooltipConfig.title) && Intrinsics.m123810e(this.accessibilityText, tooltipConfig.accessibilityText) && Intrinsics.m123810e(this.impressionAnalytics, tooltipConfig.impressionAnalytics);
    }

    public int hashCode() {
        Icon icon = this.icon;
        int iHashCode = (((icon == null ? 0 : icon.hashCode()) * 31) + this.message.hashCode()) * 31;
        EgdsStylizedTextFragment egdsStylizedTextFragment = this.title;
        int iHashCode2 = (iHashCode + (egdsStylizedTextFragment == null ? 0 : egdsStylizedTextFragment.hashCode())) * 31;
        String str = this.accessibilityText;
        int iHashCode3 = (iHashCode2 + (str == null ? 0 : str.hashCode())) * 31;
        ClientSideAnalytics clientSideAnalytics = this.impressionAnalytics;
        return iHashCode3 + (clientSideAnalytics != null ? clientSideAnalytics.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "TooltipConfig(icon=" + this.icon + ", message=" + this.message + ", title=" + this.title + ", accessibilityText=" + this.accessibilityText + ", impressionAnalytics=" + this.impressionAnalytics + ")";
    }

    public /* synthetic */ TooltipConfig(Icon icon, PopUpMessage popUpMessage, EgdsStylizedTextFragment egdsStylizedTextFragment, String str, ClientSideAnalytics clientSideAnalytics, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        this(icon, popUpMessage, egdsStylizedTextFragment, (i14 & 8) != 0 ? null : str, (i14 & 16) != 0 ? null : clientSideAnalytics);
    }
}
