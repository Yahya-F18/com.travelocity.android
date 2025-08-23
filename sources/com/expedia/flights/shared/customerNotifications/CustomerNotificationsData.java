package com.expedia.flights.shared.customerNotifications;

import com.expediagroup.p150ui.platform.mojo.protocol.model.GraphQLAction;
import com.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: CustomerNotificationsData.kt */
@Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\b\u0011\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001BQ\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\u000e\u0010\u0005\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0006\u0012\u000e\u0010\b\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\u0006\u0012\u0014\u0010\n\u001a\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u000b¢\u0006\u0004\b\f\u0010\rJ\u000b\u0010\u0016\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0017\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0011\u0010\u0018\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0006HÆ\u0003J\u0011\u0010\u0019\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\u0006HÆ\u0003J\u0017\u0010\u001a\u001a\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u000bHÆ\u0003J]\u0010\u001b\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\u0010\b\u0002\u0010\u0005\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u00062\u0010\b\u0002\u0010\b\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\u00062\u0016\b\u0002\u0010\n\u001a\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u000bHÆ\u0001J\u0013\u0010\u001c\u001a\u00020\u001d2\b\u0010\u001e\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001f\u001a\u00020 HÖ\u0001J\t\u0010!\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u000fR\u0019\u0010\u0005\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0019\u0010\b\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0012R\u001f\u0010\n\u001a\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u000b¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015¨\u0006\""}, m122960d2 = {"Lcom/expedia/flights/shared/customerNotifications/CustomerNotificationsData;", "", "heading", "", "body", OTUXParamsKeys.OT_UX_LINKS, "", "Lcom/expedia/flights/shared/customerNotifications/CustomerNotificationsLinkData;", "revealActions", "Lcom/expedia/flights/shared/customerNotifications/Analytics;", GraphQLAction.JSON_PROPERTY_EXTENSIONS, "", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/util/List;Ljava/util/Map;)V", "getHeading", "()Ljava/lang/String;", "getBody", "getLinks", "()Ljava/util/List;", "getRevealActions", "getExtensions", "()Ljava/util/Map;", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "", "other", "hashCode", "", "toString", "flights_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public final /* data */ class CustomerNotificationsData {
    public static final int $stable = 8;
    private final String body;

    @NotNull
    private final Map<String, Object> extensions;
    private final String heading;
    private final List<CustomerNotificationsLinkData> links;
    private final List<Analytics> revealActions;

    public CustomerNotificationsData(String str, String str2, List<CustomerNotificationsLinkData> list, List<Analytics> list2, @NotNull Map<String, ? extends Object> extensions) {
        Intrinsics.checkNotNullParameter(extensions, "extensions");
        this.heading = str;
        this.body = str2;
        this.links = list;
        this.revealActions = list2;
        this.extensions = extensions;
    }

    public static /* synthetic */ CustomerNotificationsData copy$default(CustomerNotificationsData customerNotificationsData, String str, String str2, List list, List list2, Map map, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            str = customerNotificationsData.heading;
        }
        if ((i14 & 2) != 0) {
            str2 = customerNotificationsData.body;
        }
        if ((i14 & 4) != 0) {
            list = customerNotificationsData.links;
        }
        if ((i14 & 8) != 0) {
            list2 = customerNotificationsData.revealActions;
        }
        if ((i14 & 16) != 0) {
            map = customerNotificationsData.extensions;
        }
        Map map2 = map;
        List list3 = list;
        return customerNotificationsData.copy(str, str2, list3, list2, map2);
    }

    /* renamed from: component1, reason: from getter */
    public final String getHeading() {
        return this.heading;
    }

    /* renamed from: component2, reason: from getter */
    public final String getBody() {
        return this.body;
    }

    public final List<CustomerNotificationsLinkData> component3() {
        return this.links;
    }

    public final List<Analytics> component4() {
        return this.revealActions;
    }

    @NotNull
    public final Map<String, Object> component5() {
        return this.extensions;
    }

    @NotNull
    public final CustomerNotificationsData copy(String heading, String body, List<CustomerNotificationsLinkData> links, List<Analytics> revealActions, @NotNull Map<String, ? extends Object> extensions) {
        Intrinsics.checkNotNullParameter(extensions, "extensions");
        return new CustomerNotificationsData(heading, body, links, revealActions, extensions);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof CustomerNotificationsData)) {
            return false;
        }
        CustomerNotificationsData customerNotificationsData = (CustomerNotificationsData) other;
        return Intrinsics.m123810e(this.heading, customerNotificationsData.heading) && Intrinsics.m123810e(this.body, customerNotificationsData.body) && Intrinsics.m123810e(this.links, customerNotificationsData.links) && Intrinsics.m123810e(this.revealActions, customerNotificationsData.revealActions) && Intrinsics.m123810e(this.extensions, customerNotificationsData.extensions);
    }

    public final String getBody() {
        return this.body;
    }

    @NotNull
    public final Map<String, Object> getExtensions() {
        return this.extensions;
    }

    public final String getHeading() {
        return this.heading;
    }

    public final List<CustomerNotificationsLinkData> getLinks() {
        return this.links;
    }

    public final List<Analytics> getRevealActions() {
        return this.revealActions;
    }

    public int hashCode() {
        String str = this.heading;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.body;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        List<CustomerNotificationsLinkData> list = this.links;
        int iHashCode3 = (iHashCode2 + (list == null ? 0 : list.hashCode())) * 31;
        List<Analytics> list2 = this.revealActions;
        return ((iHashCode3 + (list2 != null ? list2.hashCode() : 0)) * 31) + this.extensions.hashCode();
    }

    @NotNull
    public String toString() {
        return "CustomerNotificationsData(heading=" + this.heading + ", body=" + this.body + ", links=" + this.links + ", revealActions=" + this.revealActions + ", extensions=" + this.extensions + ")";
    }
}
