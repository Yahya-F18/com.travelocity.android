package qs1;

import as1.AnalyticsUiState;
import com.bex.graphqlmodels.egds.fragment.Icon;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.TextNodeElement;
import java.util.List;
import ke.ClientSideAnalytics;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import lg1.CommunicationCenterNotificationUserAction;
import md0.i30;
import org.jetbrains.annotations.NotNull;
import vr1.C78266c;

/* compiled from: NotificationMenuModel.kt */
@Metadata(m122959d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\f\b\u0087\b\u0018\u00002\u00020\u0001B/\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\t\u0010\nB\u0011\b\u0010\u0012\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\t\u0010\rJ\u0010\u0010\u000e\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0011\u001a\u00020\u0010HÖ\u0001¢\u0006\u0004\b\u0011\u0010\u0012J\u001a\u0010\u0015\u001a\u00020\u00142\b\u0010\u0013\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0015\u0010\u0016R\u001a\u0010\u0003\u001a\u00020\u00028\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0019\u0010\u000fR\u001a\u0010\u0005\u001a\u00020\u00048\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u001c\u0010\u001dR\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u00028\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u0019\u0010\u0018\u001a\u0004\b\u001a\u0010\u000fR\u001c\u0010\b\u001a\u0004\u0018\u00010\u00078\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u001c\u0010\u001e\u001a\u0004\b\u0017\u0010\u001f¨\u0006 "}, m122960d2 = {"Lqs1/u;", "", "", TextNodeElement.JSON_PROPERTY_TEXT, "Lqs1/v;", "type", "subText", "Las1/c;", "clickAnalytics", "<init>", "(Ljava/lang/String;Lqs1/v;Ljava/lang/String;Las1/c;)V", "Llg1/r2;", "userActions", "(Llg1/r2;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "b", "Lqs1/v;", "d", "()Lqs1/v;", "Las1/c;", "()Las1/c;", "communication-center_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: qs1.u, reason: from toString */
/* loaded from: classes18.dex */
public final /* data */ class NotificationMenuItemModel {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    @NotNull
    public final String text;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    @NotNull
    public final AbstractC63013v type;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    public final String subText;

    /* renamed from: d, reason: from kotlin metadata and from toString */
    public final AnalyticsUiState clickAnalytics;

    public NotificationMenuItemModel(@NotNull String text, @NotNull AbstractC63013v type, String str, AnalyticsUiState analyticsUiState) {
        Intrinsics.checkNotNullParameter(text, "text");
        Intrinsics.checkNotNullParameter(type, "type");
        this.text = text;
        this.type = type;
        this.subText = str;
        this.clickAnalytics = analyticsUiState;
    }

    /* renamed from: a, reason: from getter */
    public final AnalyticsUiState getClickAnalytics() {
        return this.clickAnalytics;
    }

    /* renamed from: b, reason: from getter */
    public final String getSubText() {
        return this.subText;
    }

    @NotNull
    /* renamed from: c, reason: from getter */
    public final String getText() {
        return this.text;
    }

    @NotNull
    /* renamed from: d, reason: from getter */
    public final AbstractC63013v getType() {
        return this.type;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof NotificationMenuItemModel)) {
            return false;
        }
        NotificationMenuItemModel notificationMenuItemModel = (NotificationMenuItemModel) other;
        return Intrinsics.m123810e(this.text, notificationMenuItemModel.text) && Intrinsics.m123810e(this.type, notificationMenuItemModel.type) && Intrinsics.m123810e(this.subText, notificationMenuItemModel.subText) && Intrinsics.m123810e(this.clickAnalytics, notificationMenuItemModel.clickAnalytics);
    }

    public int hashCode() {
        int iHashCode = ((this.text.hashCode() * 31) + this.type.hashCode()) * 31;
        String str = this.subText;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        AnalyticsUiState analyticsUiState = this.clickAnalytics;
        return iHashCode2 + (analyticsUiState != null ? analyticsUiState.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "NotificationMenuItemModel(text=" + this.text + ", type=" + this.type + ", subText=" + this.subText + ", clickAnalytics=" + this.clickAnalytics + ")";
    }

    public /* synthetic */ NotificationMenuItemModel(String str, AbstractC63013v abstractC63013v, String str2, AnalyticsUiState analyticsUiState, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, abstractC63013v, (i14 & 4) != 0 ? null : str2, (i14 & 8) != 0 ? null : analyticsUiState);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public NotificationMenuItemModel(@NotNull CommunicationCenterNotificationUserAction userActions) {
        CommunicationCenterNotificationUserAction.RevealAction revealAction;
        ClientSideAnalytics clientSideAnalytics;
        Icon icon;
        Intrinsics.checkNotNullParameter(userActions, "userActions");
        String text = userActions.getText().getEgdsStylizedText().getText();
        i30 type = userActions.getType();
        CommunicationCenterNotificationUserAction.Icon icon2 = userActions.getIcon();
        String id4 = (icon2 == null || (icon = icon2.getIcon()) == null) ? null : icon.getId();
        AbstractC63013v abstractC63013vM245853r = C78266c.m245853r(type, id4 == null ? "" : id4);
        List<CommunicationCenterNotificationUserAction.RevealAction> listM138114b = userActions.m138114b();
        this(text, abstractC63013vM245853r, null, (listM138114b == null || (revealAction = (CommunicationCenterNotificationUserAction.RevealAction) CollectionsKt.firstOrNull(listM138114b)) == null || (clientSideAnalytics = revealAction.getClientSideAnalytics()) == null) ? null : new AnalyticsUiState(clientSideAnalytics, false, 2, (DefaultConstructorMarker) null));
    }
}
