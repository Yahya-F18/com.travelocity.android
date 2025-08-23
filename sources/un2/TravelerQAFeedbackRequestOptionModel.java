package un2;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import ke.ClickStreamEventFragment;
import ke.ClientSideAnalytics;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import l30.InlineLink;
import md0.DirectFeedbackValuesInput;
import org.jetbrains.annotations.NotNull;

/* compiled from: TravelerQAFeedbackRequest.kt */
@Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0013\b\u0087\b\u0018\u00002\u00020\u0001BE\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0004\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0007\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\t\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u000b¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u000f\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u0010\u0010\u0012\u001a\u00020\u0011HÖ\u0001¢\u0006\u0004\b\u0012\u0010\u0013J\u001a\u0010\u0016\u001a\u00020\u00152\b\u0010\u0014\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0016\u0010\u0017R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u001a\u0010\u001bR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u001e\u0010\u0010R\u0017\u0010\u0006\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u001a\u0010\u001d\u001a\u0004\b\u001f\u0010\u0010R\u0019\u0010\b\u001a\u0004\u0018\u00010\u00078\u0006¢\u0006\f\n\u0004\b\u001e\u0010 \u001a\u0004\b\u001c\u0010!R\u0019\u0010\n\u001a\u0004\u0018\u00010\t8\u0006¢\u0006\f\n\u0004\b\u001f\u0010\"\u001a\u0004\b#\u0010$R\u0019\u0010\f\u001a\u0004\u0018\u00010\u000b8\u0006¢\u0006\f\n\u0004\b%\u0010&\u001a\u0004\b\u0018\u0010'¨\u0006("}, m122960d2 = {"Lun2/c;", "", "Ll30/s;", "link", "", "postSubmitMessage", "promtId", "Lmd0/dh0;", "feedback", "Lke/l;", "analytics", "Lke/a;", "clickStreamAnalytics", "<init>", "(Ll30/s;Ljava/lang/String;Ljava/lang/String;Lmd0/dh0;Lke/l;Lke/a;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ll30/s;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "()Ll30/s;", "b", "Ljava/lang/String;", "d", "e", "Lmd0/dh0;", "()Lmd0/dh0;", "Lke/l;", "getAnalytics", "()Lke/l;", PhoneLaunchActivity.TAG, "Lke/a;", "()Lke/a;", "product_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: un2.c, reason: from toString */
/* loaded from: classes2.dex */
public final /* data */ class TravelerQAFeedbackRequestOptionModel {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    public final InlineLink link;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    @NotNull
    public final String postSubmitMessage;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    @NotNull
    public final String promtId;

    /* renamed from: d, reason: from kotlin metadata and from toString */
    public final DirectFeedbackValuesInput feedback;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    public final ClientSideAnalytics analytics;

    /* renamed from: f, reason: from kotlin metadata and from toString */
    public final ClickStreamEventFragment clickStreamAnalytics;

    public TravelerQAFeedbackRequestOptionModel(InlineLink c42901s, @NotNull String postSubmitMessage, @NotNull String promtId, DirectFeedbackValuesInput dh0Var, ClientSideAnalytics clientSideAnalytics, ClickStreamEventFragment clickStreamEventFragment) {
        Intrinsics.checkNotNullParameter(postSubmitMessage, "postSubmitMessage");
        Intrinsics.checkNotNullParameter(promtId, "promtId");
        this.link = c42901s;
        this.postSubmitMessage = postSubmitMessage;
        this.promtId = promtId;
        this.feedback = dh0Var;
        this.analytics = clientSideAnalytics;
        this.clickStreamAnalytics = clickStreamEventFragment;
    }

    /* renamed from: a, reason: from getter */
    public final ClickStreamEventFragment getClickStreamAnalytics() {
        return this.clickStreamAnalytics;
    }

    /* renamed from: b, reason: from getter */
    public final DirectFeedbackValuesInput getFeedback() {
        return this.feedback;
    }

    /* renamed from: c, reason: from getter */
    public final InlineLink getLink() {
        return this.link;
    }

    @NotNull
    /* renamed from: d, reason: from getter */
    public final String getPostSubmitMessage() {
        return this.postSubmitMessage;
    }

    @NotNull
    /* renamed from: e, reason: from getter */
    public final String getPromtId() {
        return this.promtId;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof TravelerQAFeedbackRequestOptionModel)) {
            return false;
        }
        TravelerQAFeedbackRequestOptionModel travelerQAFeedbackRequestOptionModel = (TravelerQAFeedbackRequestOptionModel) other;
        return Intrinsics.m123810e(this.link, travelerQAFeedbackRequestOptionModel.link) && Intrinsics.m123810e(this.postSubmitMessage, travelerQAFeedbackRequestOptionModel.postSubmitMessage) && Intrinsics.m123810e(this.promtId, travelerQAFeedbackRequestOptionModel.promtId) && Intrinsics.m123810e(this.feedback, travelerQAFeedbackRequestOptionModel.feedback) && Intrinsics.m123810e(this.analytics, travelerQAFeedbackRequestOptionModel.analytics) && Intrinsics.m123810e(this.clickStreamAnalytics, travelerQAFeedbackRequestOptionModel.clickStreamAnalytics);
    }

    public int hashCode() {
        InlineLink c42901s = this.link;
        int iHashCode = (((((c42901s == null ? 0 : c42901s.hashCode()) * 31) + this.postSubmitMessage.hashCode()) * 31) + this.promtId.hashCode()) * 31;
        DirectFeedbackValuesInput dh0Var = this.feedback;
        int iHashCode2 = (iHashCode + (dh0Var == null ? 0 : dh0Var.hashCode())) * 31;
        ClientSideAnalytics clientSideAnalytics = this.analytics;
        int iHashCode3 = (iHashCode2 + (clientSideAnalytics == null ? 0 : clientSideAnalytics.hashCode())) * 31;
        ClickStreamEventFragment clickStreamEventFragment = this.clickStreamAnalytics;
        return iHashCode3 + (clickStreamEventFragment != null ? clickStreamEventFragment.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "TravelerQAFeedbackRequestOptionModel(link=" + this.link + ", postSubmitMessage=" + this.postSubmitMessage + ", promtId=" + this.promtId + ", feedback=" + this.feedback + ", analytics=" + this.analytics + ", clickStreamAnalytics=" + this.clickStreamAnalytics + ")";
    }
}
