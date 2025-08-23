package com.expedia.bookings.data.packages;

import com.expediagroup.p150ui.platform.mojo.protocol.model.GraphQLAction;
import com.expediagroup.p150ui.platform.mojo.protocol.model.IconElement;
import com.expediagroup.p150ui.platform.mojo.protocol.model.UisPrimeTrackingAction;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: PackagesErrorData.kt */
@Metadata(m122959d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010$\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u001a\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001Be\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\b\u0012\b\u0010\t\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u0003\u0012\u0014\u0010\u000b\u001a\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0006\u0012\u0004\u0018\u00010\u00010\f\u0012\u0006\u0010\r\u001a\u00020\u000e¢\u0006\u0004\b\u000f\u0010\u0010J\t\u0010\u001e\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001f\u001a\u00020\u0003HÆ\u0003J\u000b\u0010 \u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010!\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\"\u001a\u0004\u0018\u00010\bHÆ\u0003J\u000b\u0010#\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010$\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0017\u0010%\u001a\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0006\u0012\u0004\u0018\u00010\u00010\fHÆ\u0003J\t\u0010&\u001a\u00020\u000eHÆ\u0003Jy\u0010'\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00032\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\b2\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u00032\u0016\b\u0002\u0010\u000b\u001a\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0006\u0012\u0004\u0018\u00010\u00010\f2\b\b\u0002\u0010\r\u001a\u00020\u000eHÆ\u0001J\u0013\u0010(\u001a\u00020)2\b\u0010*\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010+\u001a\u00020,HÖ\u0001J\t\u0010-\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0012R\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0012R\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0012R\u0013\u0010\u0007\u001a\u0004\u0018\u00010\b¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017R\u0013\u0010\t\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0012R\u0013\u0010\n\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u0012R\u001f\u0010\u000b\u001a\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0006\u0012\u0004\u0018\u00010\u00010\f¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u001bR\u0011\u0010\r\u001a\u00020\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u001d¨\u0006."}, m122960d2 = {"Lcom/expedia/bookings/data/packages/PackagesErrorData;", "", IconElement.JSON_PROPERTY_ICON, "", "heading", "body", "errorButton", "errorButtonSessionInfo", "Lcom/expedia/bookings/data/packages/MultiItemSessionInfo;", UisPrimeTrackingAction.JSON_PROPERTY_LINK_NAME, UisPrimeTrackingAction.JSON_PROPERTY_REFERRER_ID, GraphQLAction.JSON_PROPERTY_EXTENSIONS, "", "action", "Lcom/expedia/bookings/data/packages/PackagesErrorAction;", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/expedia/bookings/data/packages/MultiItemSessionInfo;Ljava/lang/String;Ljava/lang/String;Ljava/util/Map;Lcom/expedia/bookings/data/packages/PackagesErrorAction;)V", "getIcon", "()Ljava/lang/String;", "getHeading", "getBody", "getErrorButton", "getErrorButtonSessionInfo", "()Lcom/expedia/bookings/data/packages/MultiItemSessionInfo;", "getLinkName", "getReferrerId", "getExtensions", "()Ljava/util/Map;", "getAction", "()Lcom/expedia/bookings/data/packages/PackagesErrorAction;", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "copy", "equals", "", "other", "hashCode", "", "toString", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public final /* data */ class PackagesErrorData {

    @NotNull
    private final PackagesErrorAction action;
    private final String body;

    @NotNull
    private final String errorButton;
    private final MultiItemSessionInfo errorButtonSessionInfo;

    @NotNull
    private final Map<String, Object> extensions;

    @NotNull
    private final String heading;

    @NotNull
    private final String icon;
    private final String linkName;
    private final String referrerId;

    public PackagesErrorData(@NotNull String icon, @NotNull String heading, String str, @NotNull String errorButton, MultiItemSessionInfo multiItemSessionInfo, String str2, String str3, @NotNull Map<String, ? extends Object> extensions, @NotNull PackagesErrorAction action) {
        Intrinsics.checkNotNullParameter(icon, "icon");
        Intrinsics.checkNotNullParameter(heading, "heading");
        Intrinsics.checkNotNullParameter(errorButton, "errorButton");
        Intrinsics.checkNotNullParameter(extensions, "extensions");
        Intrinsics.checkNotNullParameter(action, "action");
        this.icon = icon;
        this.heading = heading;
        this.body = str;
        this.errorButton = errorButton;
        this.errorButtonSessionInfo = multiItemSessionInfo;
        this.linkName = str2;
        this.referrerId = str3;
        this.extensions = extensions;
        this.action = action;
    }

    public static /* synthetic */ PackagesErrorData copy$default(PackagesErrorData packagesErrorData, String str, String str2, String str3, String str4, MultiItemSessionInfo multiItemSessionInfo, String str5, String str6, Map map, PackagesErrorAction packagesErrorAction, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            str = packagesErrorData.icon;
        }
        if ((i14 & 2) != 0) {
            str2 = packagesErrorData.heading;
        }
        if ((i14 & 4) != 0) {
            str3 = packagesErrorData.body;
        }
        if ((i14 & 8) != 0) {
            str4 = packagesErrorData.errorButton;
        }
        if ((i14 & 16) != 0) {
            multiItemSessionInfo = packagesErrorData.errorButtonSessionInfo;
        }
        if ((i14 & 32) != 0) {
            str5 = packagesErrorData.linkName;
        }
        if ((i14 & 64) != 0) {
            str6 = packagesErrorData.referrerId;
        }
        if ((i14 & 128) != 0) {
            map = packagesErrorData.extensions;
        }
        if ((i14 & 256) != 0) {
            packagesErrorAction = packagesErrorData.action;
        }
        Map map2 = map;
        PackagesErrorAction packagesErrorAction2 = packagesErrorAction;
        String str7 = str5;
        String str8 = str6;
        MultiItemSessionInfo multiItemSessionInfo2 = multiItemSessionInfo;
        String str9 = str3;
        return packagesErrorData.copy(str, str2, str9, str4, multiItemSessionInfo2, str7, str8, map2, packagesErrorAction2);
    }

    @NotNull
    /* renamed from: component1, reason: from getter */
    public final String getIcon() {
        return this.icon;
    }

    @NotNull
    /* renamed from: component2, reason: from getter */
    public final String getHeading() {
        return this.heading;
    }

    /* renamed from: component3, reason: from getter */
    public final String getBody() {
        return this.body;
    }

    @NotNull
    /* renamed from: component4, reason: from getter */
    public final String getErrorButton() {
        return this.errorButton;
    }

    /* renamed from: component5, reason: from getter */
    public final MultiItemSessionInfo getErrorButtonSessionInfo() {
        return this.errorButtonSessionInfo;
    }

    /* renamed from: component6, reason: from getter */
    public final String getLinkName() {
        return this.linkName;
    }

    /* renamed from: component7, reason: from getter */
    public final String getReferrerId() {
        return this.referrerId;
    }

    @NotNull
    public final Map<String, Object> component8() {
        return this.extensions;
    }

    @NotNull
    /* renamed from: component9, reason: from getter */
    public final PackagesErrorAction getAction() {
        return this.action;
    }

    @NotNull
    public final PackagesErrorData copy(@NotNull String icon, @NotNull String heading, String body, @NotNull String errorButton, MultiItemSessionInfo errorButtonSessionInfo, String linkName, String referrerId, @NotNull Map<String, ? extends Object> extensions, @NotNull PackagesErrorAction action) {
        Intrinsics.checkNotNullParameter(icon, "icon");
        Intrinsics.checkNotNullParameter(heading, "heading");
        Intrinsics.checkNotNullParameter(errorButton, "errorButton");
        Intrinsics.checkNotNullParameter(extensions, "extensions");
        Intrinsics.checkNotNullParameter(action, "action");
        return new PackagesErrorData(icon, heading, body, errorButton, errorButtonSessionInfo, linkName, referrerId, extensions, action);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PackagesErrorData)) {
            return false;
        }
        PackagesErrorData packagesErrorData = (PackagesErrorData) other;
        return Intrinsics.m123810e(this.icon, packagesErrorData.icon) && Intrinsics.m123810e(this.heading, packagesErrorData.heading) && Intrinsics.m123810e(this.body, packagesErrorData.body) && Intrinsics.m123810e(this.errorButton, packagesErrorData.errorButton) && Intrinsics.m123810e(this.errorButtonSessionInfo, packagesErrorData.errorButtonSessionInfo) && Intrinsics.m123810e(this.linkName, packagesErrorData.linkName) && Intrinsics.m123810e(this.referrerId, packagesErrorData.referrerId) && Intrinsics.m123810e(this.extensions, packagesErrorData.extensions) && this.action == packagesErrorData.action;
    }

    @NotNull
    public final PackagesErrorAction getAction() {
        return this.action;
    }

    public final String getBody() {
        return this.body;
    }

    @NotNull
    public final String getErrorButton() {
        return this.errorButton;
    }

    public final MultiItemSessionInfo getErrorButtonSessionInfo() {
        return this.errorButtonSessionInfo;
    }

    @NotNull
    public final Map<String, Object> getExtensions() {
        return this.extensions;
    }

    @NotNull
    public final String getHeading() {
        return this.heading;
    }

    @NotNull
    public final String getIcon() {
        return this.icon;
    }

    public final String getLinkName() {
        return this.linkName;
    }

    public final String getReferrerId() {
        return this.referrerId;
    }

    public int hashCode() {
        int iHashCode = ((this.icon.hashCode() * 31) + this.heading.hashCode()) * 31;
        String str = this.body;
        int iHashCode2 = (((iHashCode + (str == null ? 0 : str.hashCode())) * 31) + this.errorButton.hashCode()) * 31;
        MultiItemSessionInfo multiItemSessionInfo = this.errorButtonSessionInfo;
        int iHashCode3 = (iHashCode2 + (multiItemSessionInfo == null ? 0 : multiItemSessionInfo.hashCode())) * 31;
        String str2 = this.linkName;
        int iHashCode4 = (iHashCode3 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.referrerId;
        return ((((iHashCode4 + (str3 != null ? str3.hashCode() : 0)) * 31) + this.extensions.hashCode()) * 31) + this.action.hashCode();
    }

    @NotNull
    public String toString() {
        return "PackagesErrorData(icon=" + this.icon + ", heading=" + this.heading + ", body=" + this.body + ", errorButton=" + this.errorButton + ", errorButtonSessionInfo=" + this.errorButtonSessionInfo + ", linkName=" + this.linkName + ", referrerId=" + this.referrerId + ", extensions=" + this.extensions + ", action=" + this.action + ")";
    }
}
