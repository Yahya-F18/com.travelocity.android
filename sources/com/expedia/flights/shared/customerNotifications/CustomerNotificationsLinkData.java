package com.expedia.flights.shared.customerNotifications;

import com.expediagroup.p150ui.platform.mojo.protocol.model.TextNodeElement;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: CustomerNotificationsData.kt */
@Metadata(m122959d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B3\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\u000e\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u0007¢\u0006\u0004\b\t\u0010\nJ\t\u0010\u0011\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u0012\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0013\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0011\u0010\u0014\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u0007HÆ\u0003J=\u0010\u0015\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\u0010\b\u0002\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u0007HÆ\u0001J\u0013\u0010\u0016\u001a\u00020\u00172\b\u0010\u0018\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0019\u001a\u00020\u001aHÖ\u0001J\t\u0010\u001b\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\fR\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\fR\u0019\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010¨\u0006\u001c"}, m122960d2 = {"Lcom/expedia/flights/shared/customerNotifications/CustomerNotificationsLinkData;", "", TextNodeElement.JSON_PROPERTY_TEXT, "", "url", "id", "actions", "", "Lcom/expedia/flights/shared/customerNotifications/Analytics;", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;)V", "getText", "()Ljava/lang/String;", "getUrl", "getId", "getActions", "()Ljava/util/List;", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "hashCode", "", "toString", "flights_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public final /* data */ class CustomerNotificationsLinkData {
    public static final int $stable = 8;
    private final List<Analytics> actions;
    private final String id;

    @NotNull
    private final String text;
    private final String url;

    public CustomerNotificationsLinkData(@NotNull String text, String str, String str2, List<Analytics> list) {
        Intrinsics.checkNotNullParameter(text, "text");
        this.text = text;
        this.url = str;
        this.id = str2;
        this.actions = list;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ CustomerNotificationsLinkData copy$default(CustomerNotificationsLinkData customerNotificationsLinkData, String str, String str2, String str3, List list, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            str = customerNotificationsLinkData.text;
        }
        if ((i14 & 2) != 0) {
            str2 = customerNotificationsLinkData.url;
        }
        if ((i14 & 4) != 0) {
            str3 = customerNotificationsLinkData.id;
        }
        if ((i14 & 8) != 0) {
            list = customerNotificationsLinkData.actions;
        }
        return customerNotificationsLinkData.copy(str, str2, str3, list);
    }

    @NotNull
    /* renamed from: component1, reason: from getter */
    public final String getText() {
        return this.text;
    }

    /* renamed from: component2, reason: from getter */
    public final String getUrl() {
        return this.url;
    }

    /* renamed from: component3, reason: from getter */
    public final String getId() {
        return this.id;
    }

    public final List<Analytics> component4() {
        return this.actions;
    }

    @NotNull
    public final CustomerNotificationsLinkData copy(@NotNull String text, String url, String id4, List<Analytics> actions) {
        Intrinsics.checkNotNullParameter(text, "text");
        return new CustomerNotificationsLinkData(text, url, id4, actions);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof CustomerNotificationsLinkData)) {
            return false;
        }
        CustomerNotificationsLinkData customerNotificationsLinkData = (CustomerNotificationsLinkData) other;
        return Intrinsics.m123810e(this.text, customerNotificationsLinkData.text) && Intrinsics.m123810e(this.url, customerNotificationsLinkData.url) && Intrinsics.m123810e(this.id, customerNotificationsLinkData.id) && Intrinsics.m123810e(this.actions, customerNotificationsLinkData.actions);
    }

    public final List<Analytics> getActions() {
        return this.actions;
    }

    public final String getId() {
        return this.id;
    }

    @NotNull
    public final String getText() {
        return this.text;
    }

    public final String getUrl() {
        return this.url;
    }

    public int hashCode() {
        int iHashCode = this.text.hashCode() * 31;
        String str = this.url;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.id;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        List<Analytics> list = this.actions;
        return iHashCode3 + (list != null ? list.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "CustomerNotificationsLinkData(text=" + this.text + ", url=" + this.url + ", id=" + this.id + ", actions=" + this.actions + ")";
    }
}
