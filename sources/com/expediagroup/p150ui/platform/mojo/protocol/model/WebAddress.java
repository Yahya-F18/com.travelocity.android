package com.expediagroup.p150ui.platform.mojo.protocol.model;

import aj3.InterfaceC1160r;
import aj3.InterfaceC1166w;
import aj3.InterfaceC1168y;
import java.util.Objects;

@InterfaceC1168y({"url", WebAddress.JSON_PROPERTY_FORCE_ABSOLUTE})
/* loaded from: classes6.dex */
public class WebAddress {
    public static final String JSON_PROPERTY_FORCE_ABSOLUTE = "forceAbsolute";
    public static final String JSON_PROPERTY_URL = "url";
    private Boolean forceAbsolute;
    private String url;

    private String toIndentedString(Object obj) {
        return obj == null ? "null" : obj.toString().replace("\n", "\n    ");
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && getClass() == obj.getClass()) {
            WebAddress webAddress = (WebAddress) obj;
            if (Objects.equals(this.url, webAddress.url) && Objects.equals(this.forceAbsolute, webAddress.forceAbsolute)) {
                return true;
            }
        }
        return false;
    }

    public WebAddress forceAbsolute(Boolean bool) {
        this.forceAbsolute = bool;
        return this;
    }

    @InterfaceC1166w(JSON_PROPERTY_FORCE_ABSOLUTE)
    @InterfaceC1160r(InterfaceC1160r.a.USE_DEFAULTS)
    public Boolean getForceAbsolute() {
        return this.forceAbsolute;
    }

    @InterfaceC1166w("url")
    @InterfaceC1160r(InterfaceC1160r.a.USE_DEFAULTS)
    public String getUrl() {
        return this.url;
    }

    public int hashCode() {
        return Objects.hash(this.url, this.forceAbsolute);
    }

    @InterfaceC1166w(JSON_PROPERTY_FORCE_ABSOLUTE)
    @InterfaceC1160r(InterfaceC1160r.a.USE_DEFAULTS)
    public void setForceAbsolute(Boolean bool) {
        this.forceAbsolute = bool;
    }

    @InterfaceC1166w("url")
    @InterfaceC1160r(InterfaceC1160r.a.USE_DEFAULTS)
    public void setUrl(String str) {
        this.url = str;
    }

    public String toString() {
        return "class WebAddress {\n    url: " + toIndentedString(this.url) + "\n    forceAbsolute: " + toIndentedString(this.forceAbsolute) + "\n}";
    }

    public WebAddress url(String str) {
        this.url = str;
        return this;
    }
}
