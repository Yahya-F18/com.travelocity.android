package oj2;

import com.expedia.bookings.androidcommon.mojo.adapters.extension.share.MJExtensionShareKt;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import ke.ClientSideAnalytics;
import ke.UiLinkAction;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import xb3.AbstractC82441k;

/* compiled from: PackageErrorContainer.kt */
@Metadata(m122959d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u000e\b\u0087\b\u0018\u00002\u00020\u0001B-\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\t\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\f\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000f\u001a\u00020\u000eHÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u001a\u0010\u0013\u001a\u00020\u00122\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0013\u0010\u0014R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\rR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0019\u0010\u001aR\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u001b\u001a\u0004\b\u001c\u0010\u001dR\u0019\u0010\t\u001a\u0004\u0018\u00010\b8\u0006¢\u0006\f\n\u0004\b\u001c\u0010\u001e\u001a\u0004\b\u0015\u0010\u001f¨\u0006 "}, m122960d2 = {"Loj2/j;", "", "", MJExtensionShareKt.SHARE_TRIP_BUTTON_TEXT, "Lxb3/k;", "buttonType", "Lke/l;", "clientSideAnalytics", "Lke/s3;", "action", "<init>", "(Ljava/lang/String;Lxb3/k;Lke/l;Lke/s3;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lxb3/k;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "()Lxb3/k;", "Lke/l;", "d", "()Lke/l;", "Lke/s3;", "()Lke/s3;", "packages_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: oj2.j, reason: from toString */
/* loaded from: classes2.dex */
public final /* data */ class PackagesErrorButton {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    public final String buttonText;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    @NotNull
    public final AbstractC82441k buttonType;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    public final ClientSideAnalytics clientSideAnalytics;

    /* renamed from: d, reason: from kotlin metadata and from toString */
    public final UiLinkAction action;

    public PackagesErrorButton(String str, @NotNull AbstractC82441k buttonType, ClientSideAnalytics clientSideAnalytics, UiLinkAction uiLinkAction) {
        Intrinsics.checkNotNullParameter(buttonType, "buttonType");
        this.buttonText = str;
        this.buttonType = buttonType;
        this.clientSideAnalytics = clientSideAnalytics;
        this.action = uiLinkAction;
    }

    /* renamed from: a, reason: from getter */
    public final UiLinkAction getAction() {
        return this.action;
    }

    /* renamed from: b, reason: from getter */
    public final String getButtonText() {
        return this.buttonText;
    }

    @NotNull
    /* renamed from: c, reason: from getter */
    public final AbstractC82441k getButtonType() {
        return this.buttonType;
    }

    /* renamed from: d, reason: from getter */
    public final ClientSideAnalytics getClientSideAnalytics() {
        return this.clientSideAnalytics;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PackagesErrorButton)) {
            return false;
        }
        PackagesErrorButton packagesErrorButton = (PackagesErrorButton) other;
        return Intrinsics.m123810e(this.buttonText, packagesErrorButton.buttonText) && Intrinsics.m123810e(this.buttonType, packagesErrorButton.buttonType) && Intrinsics.m123810e(this.clientSideAnalytics, packagesErrorButton.clientSideAnalytics) && Intrinsics.m123810e(this.action, packagesErrorButton.action);
    }

    public int hashCode() {
        String str = this.buttonText;
        int iHashCode = (((str == null ? 0 : str.hashCode()) * 31) + this.buttonType.hashCode()) * 31;
        ClientSideAnalytics clientSideAnalytics = this.clientSideAnalytics;
        int iHashCode2 = (iHashCode + (clientSideAnalytics == null ? 0 : clientSideAnalytics.hashCode())) * 31;
        UiLinkAction uiLinkAction = this.action;
        return iHashCode2 + (uiLinkAction != null ? uiLinkAction.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "PackagesErrorButton(buttonText=" + this.buttonText + ", buttonType=" + this.buttonType + ", clientSideAnalytics=" + this.clientSideAnalytics + ", action=" + this.action + ")";
    }
}
