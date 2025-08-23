package com.expedia.analytics.legacy.omnitureData;

import com.expedia.bookings.analytics.PageData;
import com.expediagroup.p150ui.platform.mojo.protocol.model.Element;
import com.expediagroup.p150ui.platform.mojo.protocol.model.UisPrimeTrackingAction;
import com.p063eg.clickstream.serde.Key;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* compiled from: OmnitureData.kt */
@Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b \n\u0002\u0018\u0002\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J\u0012\u0010\u0002\u001a\u0004\u0018\u00010\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&J\u0018\u0010\u0006\u001a\u00020\u00072\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0003H&J\u0012\u0010\t\u001a\u0004\u0018\u00010\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&J\u0018\u0010\n\u001a\u00020\u00072\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0003H&J\n\u0010\u000b\u001a\u0004\u0018\u00010\u0003H&J\u0010\u0010\f\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u0003H&J\u0012\u0010\u000e\u001a\u0004\u0018\u00010\u00032\u0006\u0010\u000f\u001a\u00020\u0003H&J\u0012\u0010\u0010\u001a\u0004\u0018\u00010\u00032\u0006\u0010\u0011\u001a\u00020\u0005H&J\u0018\u0010\u0012\u001a\u00020\u00072\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0013\u001a\u00020\u0003H&J\n\u0010\u0014\u001a\u0004\u0018\u00010\u0003H&J\u0010\u0010\u0015\u001a\u00020\u00072\u0006\u0010\u0016\u001a\u00020\u0003H&J\u0010\u0010\u0017\u001a\u00020\u00072\u0006\u0010\u0018\u001a\u00020\u0003H&J\u0010\u0010\u0019\u001a\u00020\u00072\u0006\u0010\u001a\u001a\u00020\u0003H&J\u0010\u0010\u001b\u001a\u00020\u00072\u0006\u0010\u001c\u001a\u00020\u0003H&J\u0010\u0010\u001d\u001a\u00020\u00072\u0006\u0010\u001e\u001a\u00020\u0003H&J\u0010\u0010\u001f\u001a\u00020\u00072\u0006\u0010 \u001a\u00020\u0003H&J\n\u0010!\u001a\u0004\u0018\u00010\u0003H&J\u0010\u0010\"\u001a\u00020\u00072\u0006\u0010#\u001a\u00020\u0003H&J\u0018\u0010$\u001a\u00020\u00072\u0006\u0010%\u001a\u00020\u00032\u0006\u0010\b\u001a\u00020\u0003H&J\u0012\u0010&\u001a\u00020\u00072\b\u0010'\u001a\u0004\u0018\u00010(H&J\n\u0010)\u001a\u0004\u0018\u00010(H&¨\u0006*"}, m122960d2 = {"Lcom/expedia/analytics/legacy/omnitureData/OmnitureData;", "", "getProp", "", "int", "", "setProp", "", "value", "getEvar", "setEvar", "getEvents", "setEvents", Key.EVENTS, "getEventName", "eventKey", "getEventNumberValue", "eventNumber", "setPev", "pev", "getProducts", "setProducts", "products", "setCurrencyCode", "currencyCode", "setPurchaseId", "purchaseId", "setLinkName", UisPrimeTrackingAction.JSON_PROPERTY_LINK_NAME, "setLinkType", "linkType", "setPageName", "pageName", "getReferrer", "setReferrer", "referrer", "setOtherKeys", Element.JSON_PROPERTY_KEY, "setPageData", "pageData", "Lcom/expedia/bookings/analytics/PageData;", "getPageData", "analytics_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes3.dex */
public interface OmnitureData {
    String getEvar(int i14);

    String getEventName(@NotNull String eventKey);

    String getEventNumberValue(int eventNumber);

    String getEvents();

    PageData getPageData();

    String getProducts();

    String getProp(int i14);

    String getReferrer();

    void setCurrencyCode(@NotNull String currencyCode);

    void setEvar(int i14, @NotNull String value);

    void setEvents(@NotNull String events);

    void setLinkName(@NotNull String linkName);

    void setLinkType(@NotNull String linkType);

    void setOtherKeys(@NotNull String key, @NotNull String value);

    void setPageData(PageData pageData);

    void setPageName(@NotNull String pageName);

    void setPev(int i14, @NotNull String pev);

    void setProducts(@NotNull String products);

    void setProp(int i14, @NotNull String value);

    void setPurchaseId(@NotNull String purchaseId);

    void setReferrer(@NotNull String referrer);
}
