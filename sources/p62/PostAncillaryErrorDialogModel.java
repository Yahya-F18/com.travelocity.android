package p62;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.IconElement;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import p356jr.FlightsMerchHubAncillaryAvailFailure;
import p415lq.FlightsAnalytics;
import p760y0.SnapshotStateMap;

/* compiled from: PostAncillaryErrorDialogModel.kt */
@Metadata(m122959d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0019\b\u0087\b\u0018\u00002\u00020\u0001Bo\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0006\u001a\u00020\u0004\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\t\u001a\u00020\u0004\u0012\u0006\u0010\n\u001a\u00020\u0004\u0012\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\f0\u000b\u0012\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\f0\u000b\u0012\u0012\u0010\u0011\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00100\u000f\u0012\u0006\u0010\u0012\u001a\u00020\u0004¢\u0006\u0004\b\u0013\u0010\u0014J\u0010\u0010\u0015\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u0015\u0010\u0016J\u0010\u0010\u0018\u001a\u00020\u0017HÖ\u0001¢\u0006\u0004\b\u0018\u0010\u0019J\u001a\u0010\u001b\u001a\u00020\u00102\b\u0010\u001a\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u001b\u0010\u001cR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001d\u0010\u001e\u001a\u0004\b\u001f\u0010 R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b!\u0010\"\u001a\u0004\b#\u0010\u0016R\u0017\u0010\u0006\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u001f\u0010\"\u001a\u0004\b$\u0010\u0016R\u0017\u0010\b\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\b%\u0010&\u001a\u0004\b'\u0010(R\u0017\u0010\t\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b)\u0010\"\u001a\u0004\b)\u0010\u0016R\u0017\u0010\n\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b*\u0010\"\u001a\u0004\b+\u0010\u0016R\u001d\u0010\r\u001a\b\u0012\u0004\u0012\u00020\f0\u000b8\u0006¢\u0006\f\n\u0004\b+\u0010,\u001a\u0004\b%\u0010-R\u001d\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\f0\u000b8\u0006¢\u0006\f\n\u0004\b$\u0010,\u001a\u0004\b*\u0010-R#\u0010\u0011\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00100\u000f8\u0006¢\u0006\f\n\u0004\b#\u0010.\u001a\u0004\b!\u0010/R\u0017\u0010\u0012\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b'\u0010\"\u001a\u0004\b\u001d\u0010\u0016¨\u00060"}, m122960d2 = {"Lp62/d;", "", "Llq/q2;", "dismissAnalytics", "", "errorTitle", "errorText", "Ljr/f$e;", IconElement.JSON_PROPERTY_ICON, "errorButtonLabel", "errorSecondaryButtonLabel", "Lkotlin/Function0;", "", "errorButtonClick", "errorSecondaryButtonClick", "Ly0/x;", "", "dialogState", "dialogId", "<init>", "(Llq/q2;Ljava/lang/String;Ljava/lang/String;Ljr/f$e;Ljava/lang/String;Ljava/lang/String;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Ly0/x;Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Llq/q2;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "()Llq/q2;", "b", "Ljava/lang/String;", "i", "h", "d", "Ljr/f$e;", "j", "()Ljr/f$e;", "e", PhoneLaunchActivity.TAG, "g", "Lkotlin/jvm/functions/Function0;", "()Lkotlin/jvm/functions/Function0;", "Ly0/x;", "()Ly0/x;", "flights_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: p62.d, reason: from toString */
/* loaded from: classes19.dex */
public final /* data */ class PostAncillaryErrorDialogModel {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    @NotNull
    public final FlightsAnalytics dismissAnalytics;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    @NotNull
    public final String errorTitle;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    @NotNull
    public final String errorText;

    /* renamed from: d, reason: from kotlin metadata and from toString */
    @NotNull
    public final FlightsMerchHubAncillaryAvailFailure.Graphic icon;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    @NotNull
    public final String errorButtonLabel;

    /* renamed from: f, reason: from kotlin metadata and from toString */
    @NotNull
    public final String errorSecondaryButtonLabel;

    /* renamed from: g, reason: from kotlin metadata and from toString */
    @NotNull
    public final Function0<Unit> errorButtonClick;

    /* renamed from: h, reason: from kotlin metadata and from toString */
    @NotNull
    public final Function0<Unit> errorSecondaryButtonClick;

    /* renamed from: i, reason: from kotlin metadata and from toString */
    @NotNull
    public final SnapshotStateMap<String, Boolean> dialogState;

    /* renamed from: j, reason: from kotlin metadata and from toString */
    @NotNull
    public final String dialogId;

    public PostAncillaryErrorDialogModel(@NotNull FlightsAnalytics dismissAnalytics, @NotNull String errorTitle, @NotNull String errorText, @NotNull FlightsMerchHubAncillaryAvailFailure.Graphic icon, @NotNull String errorButtonLabel, @NotNull String errorSecondaryButtonLabel, @NotNull Function0<Unit> errorButtonClick, @NotNull Function0<Unit> errorSecondaryButtonClick, @NotNull SnapshotStateMap<String, Boolean> dialogState, @NotNull String dialogId) {
        Intrinsics.checkNotNullParameter(dismissAnalytics, "dismissAnalytics");
        Intrinsics.checkNotNullParameter(errorTitle, "errorTitle");
        Intrinsics.checkNotNullParameter(errorText, "errorText");
        Intrinsics.checkNotNullParameter(icon, "icon");
        Intrinsics.checkNotNullParameter(errorButtonLabel, "errorButtonLabel");
        Intrinsics.checkNotNullParameter(errorSecondaryButtonLabel, "errorSecondaryButtonLabel");
        Intrinsics.checkNotNullParameter(errorButtonClick, "errorButtonClick");
        Intrinsics.checkNotNullParameter(errorSecondaryButtonClick, "errorSecondaryButtonClick");
        Intrinsics.checkNotNullParameter(dialogState, "dialogState");
        Intrinsics.checkNotNullParameter(dialogId, "dialogId");
        this.dismissAnalytics = dismissAnalytics;
        this.errorTitle = errorTitle;
        this.errorText = errorText;
        this.icon = icon;
        this.errorButtonLabel = errorButtonLabel;
        this.errorSecondaryButtonLabel = errorSecondaryButtonLabel;
        this.errorButtonClick = errorButtonClick;
        this.errorSecondaryButtonClick = errorSecondaryButtonClick;
        this.dialogState = dialogState;
        this.dialogId = dialogId;
    }

    @NotNull
    /* renamed from: a, reason: from getter */
    public final String getDialogId() {
        return this.dialogId;
    }

    @NotNull
    /* renamed from: b */
    public final SnapshotStateMap<String, Boolean> m186555b() {
        return this.dialogState;
    }

    @NotNull
    /* renamed from: c, reason: from getter */
    public final FlightsAnalytics getDismissAnalytics() {
        return this.dismissAnalytics;
    }

    @NotNull
    /* renamed from: d */
    public final Function0<Unit> m186557d() {
        return this.errorButtonClick;
    }

    @NotNull
    /* renamed from: e, reason: from getter */
    public final String getErrorButtonLabel() {
        return this.errorButtonLabel;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PostAncillaryErrorDialogModel)) {
            return false;
        }
        PostAncillaryErrorDialogModel postAncillaryErrorDialogModel = (PostAncillaryErrorDialogModel) other;
        return Intrinsics.m123810e(this.dismissAnalytics, postAncillaryErrorDialogModel.dismissAnalytics) && Intrinsics.m123810e(this.errorTitle, postAncillaryErrorDialogModel.errorTitle) && Intrinsics.m123810e(this.errorText, postAncillaryErrorDialogModel.errorText) && Intrinsics.m123810e(this.icon, postAncillaryErrorDialogModel.icon) && Intrinsics.m123810e(this.errorButtonLabel, postAncillaryErrorDialogModel.errorButtonLabel) && Intrinsics.m123810e(this.errorSecondaryButtonLabel, postAncillaryErrorDialogModel.errorSecondaryButtonLabel) && Intrinsics.m123810e(this.errorButtonClick, postAncillaryErrorDialogModel.errorButtonClick) && Intrinsics.m123810e(this.errorSecondaryButtonClick, postAncillaryErrorDialogModel.errorSecondaryButtonClick) && Intrinsics.m123810e(this.dialogState, postAncillaryErrorDialogModel.dialogState) && Intrinsics.m123810e(this.dialogId, postAncillaryErrorDialogModel.dialogId);
    }

    @NotNull
    /* renamed from: f */
    public final Function0<Unit> m186559f() {
        return this.errorSecondaryButtonClick;
    }

    @NotNull
    /* renamed from: g, reason: from getter */
    public final String getErrorSecondaryButtonLabel() {
        return this.errorSecondaryButtonLabel;
    }

    @NotNull
    /* renamed from: h, reason: from getter */
    public final String getErrorText() {
        return this.errorText;
    }

    public int hashCode() {
        return (((((((((((((((((this.dismissAnalytics.hashCode() * 31) + this.errorTitle.hashCode()) * 31) + this.errorText.hashCode()) * 31) + this.icon.hashCode()) * 31) + this.errorButtonLabel.hashCode()) * 31) + this.errorSecondaryButtonLabel.hashCode()) * 31) + this.errorButtonClick.hashCode()) * 31) + this.errorSecondaryButtonClick.hashCode()) * 31) + this.dialogState.hashCode()) * 31) + this.dialogId.hashCode();
    }

    @NotNull
    /* renamed from: i, reason: from getter */
    public final String getErrorTitle() {
        return this.errorTitle;
    }

    @NotNull
    /* renamed from: j, reason: from getter */
    public final FlightsMerchHubAncillaryAvailFailure.Graphic getIcon() {
        return this.icon;
    }

    @NotNull
    public String toString() {
        return "PostAncillaryErrorDialogModel(dismissAnalytics=" + this.dismissAnalytics + ", errorTitle=" + this.errorTitle + ", errorText=" + this.errorText + ", icon=" + this.icon + ", errorButtonLabel=" + this.errorButtonLabel + ", errorSecondaryButtonLabel=" + this.errorSecondaryButtonLabel + ", errorButtonClick=" + this.errorButtonClick + ", errorSecondaryButtonClick=" + this.errorSecondaryButtonClick + ", dialogState=" + this.dialogState + ", dialogId=" + this.dialogId + ")";
    }
}
