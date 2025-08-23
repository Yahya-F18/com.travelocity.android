package com.expediagroup.p150ui.platform.mojo.protocol.model;

import aj3.InterfaceC1160r;
import aj3.InterfaceC1166w;
import aj3.InterfaceC1168y;
import java.util.Objects;

@InterfaceC1168y({"eventName", ClickstreamPayload.JSON_PROPERTY_EVENT_VERSION, ClickstreamPayload.JSON_PROPERTY_SERVER_PAYLOAD})
/* loaded from: classes6.dex */
public class ClickstreamPayload {
    public static final String JSON_PROPERTY_EVENT_NAME = "eventName";
    public static final String JSON_PROPERTY_EVENT_VERSION = "eventVersion";
    public static final String JSON_PROPERTY_SERVER_PAYLOAD = "serverPayload";
    private String eventName;
    private String eventVersion;
    private String serverPayload;

    private String toIndentedString(Object obj) {
        return obj == null ? "null" : obj.toString().replace("\n", "\n    ");
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && getClass() == obj.getClass()) {
            ClickstreamPayload clickstreamPayload = (ClickstreamPayload) obj;
            if (Objects.equals(this.eventName, clickstreamPayload.eventName) && Objects.equals(this.eventVersion, clickstreamPayload.eventVersion) && Objects.equals(this.serverPayload, clickstreamPayload.serverPayload)) {
                return true;
            }
        }
        return false;
    }

    public ClickstreamPayload eventName(String str) {
        this.eventName = str;
        return this;
    }

    public ClickstreamPayload eventVersion(String str) {
        this.eventVersion = str;
        return this;
    }

    @InterfaceC1166w("eventName")
    @InterfaceC1160r(InterfaceC1160r.a.USE_DEFAULTS)
    public String getEventName() {
        return this.eventName;
    }

    @InterfaceC1166w(JSON_PROPERTY_EVENT_VERSION)
    @InterfaceC1160r(InterfaceC1160r.a.USE_DEFAULTS)
    public String getEventVersion() {
        return this.eventVersion;
    }

    @InterfaceC1166w(JSON_PROPERTY_SERVER_PAYLOAD)
    @InterfaceC1160r(InterfaceC1160r.a.USE_DEFAULTS)
    public String getServerPayload() {
        return this.serverPayload;
    }

    public int hashCode() {
        return Objects.hash(this.eventName, this.eventVersion, this.serverPayload);
    }

    public ClickstreamPayload serverPayload(String str) {
        this.serverPayload = str;
        return this;
    }

    @InterfaceC1166w("eventName")
    @InterfaceC1160r(InterfaceC1160r.a.USE_DEFAULTS)
    public void setEventName(String str) {
        this.eventName = str;
    }

    @InterfaceC1166w(JSON_PROPERTY_EVENT_VERSION)
    @InterfaceC1160r(InterfaceC1160r.a.USE_DEFAULTS)
    public void setEventVersion(String str) {
        this.eventVersion = str;
    }

    @InterfaceC1166w(JSON_PROPERTY_SERVER_PAYLOAD)
    @InterfaceC1160r(InterfaceC1160r.a.USE_DEFAULTS)
    public void setServerPayload(String str) {
        this.serverPayload = str;
    }

    public String toString() {
        return "class ClickstreamPayload {\n    eventName: " + toIndentedString(this.eventName) + "\n    eventVersion: " + toIndentedString(this.eventVersion) + "\n    serverPayload: " + toIndentedString(this.serverPayload) + "\n}";
    }
}
