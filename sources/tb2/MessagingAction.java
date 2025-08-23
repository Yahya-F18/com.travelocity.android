package tb2;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.TextNodeElement;
import com.expediagroup.p150ui.platform.mojo.protocol.model.UisPrimeTrackingAction;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: LodgingMessagingResultData.kt */
@Metadata(m122959d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u000b\b\u0087\b\u0018\u00002\u00020\u0001B7\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\r\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u001a\u0010\u0011\u001a\u00020\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0011\u0010\u0012R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0013\u0010\u000bR\u0019\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0014\u001a\u0004\b\u0016\u0010\u000bR\u0019\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019R\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u001a\u0010\u0014\u001a\u0004\b\u0015\u0010\u000b¨\u0006\u001b"}, m122960d2 = {"Ltb2/g;", "", "", "linkURL", TextNodeElement.JSON_PROPERTY_TEXT, "Ltb2/a;", "actionDetails", UisPrimeTrackingAction.JSON_PROPERTY_REFERRER_ID, "<init>", "(Ljava/lang/String;Ljava/lang/String;Ltb2/a;Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Ltb2/a;", "getActionDetails", "()Ltb2/a;", "d", "lodging_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: tb2.g, reason: from toString */
/* loaded from: classes19.dex */
public final /* data */ class MessagingAction {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    public final String linkURL;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    public final String text;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    public final ActionDetails actionDetails;

    /* renamed from: d, reason: from kotlin metadata and from toString */
    public final String referrerId;

    public MessagingAction() {
        this(null, null, null, null, 15, null);
    }

    /* renamed from: a, reason: from getter */
    public final String getLinkURL() {
        return this.linkURL;
    }

    /* renamed from: b, reason: from getter */
    public final String getReferrerId() {
        return this.referrerId;
    }

    /* renamed from: c, reason: from getter */
    public final String getText() {
        return this.text;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof MessagingAction)) {
            return false;
        }
        MessagingAction messagingAction = (MessagingAction) other;
        return Intrinsics.m123810e(this.linkURL, messagingAction.linkURL) && Intrinsics.m123810e(this.text, messagingAction.text) && Intrinsics.m123810e(this.actionDetails, messagingAction.actionDetails) && Intrinsics.m123810e(this.referrerId, messagingAction.referrerId);
    }

    public int hashCode() {
        String str = this.linkURL;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.text;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        ActionDetails actionDetails = this.actionDetails;
        int iHashCode3 = (iHashCode2 + (actionDetails == null ? 0 : actionDetails.hashCode())) * 31;
        String str3 = this.referrerId;
        return iHashCode3 + (str3 != null ? str3.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "MessagingAction(linkURL=" + this.linkURL + ", text=" + this.text + ", actionDetails=" + this.actionDetails + ", referrerId=" + this.referrerId + ")";
    }

    public MessagingAction(String str, String str2, ActionDetails actionDetails, String str3) {
        this.linkURL = str;
        this.text = str2;
        this.actionDetails = actionDetails;
        this.referrerId = str3;
    }

    public /* synthetic */ MessagingAction(String str, String str2, ActionDetails actionDetails, String str3, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        this((i14 & 1) != 0 ? null : str, (i14 & 2) != 0 ? null : str2, (i14 & 4) != 0 ? null : actionDetails, (i14 & 8) != 0 ? null : str3);
    }
}
