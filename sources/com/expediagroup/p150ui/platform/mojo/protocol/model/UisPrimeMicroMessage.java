package com.expediagroup.p150ui.platform.mojo.protocol.model;

import aj3.InterfaceC1160r;
import aj3.InterfaceC1166w;
import aj3.InterfaceC1168y;
import java.util.Objects;

@InterfaceC1168y({UisPrimeMicroMessage.JSON_PROPERTY_SCHEMA_NAME, UisPrimeMicroMessage.JSON_PROPERTY_MESSAGE_CONTENT})
/* loaded from: classes6.dex */
public class UisPrimeMicroMessage {
    public static final String JSON_PROPERTY_MESSAGE_CONTENT = "messageContent";
    public static final String JSON_PROPERTY_SCHEMA_NAME = "schemaName";
    private Object messageContent;
    private String schemaName;

    private String toIndentedString(Object obj) {
        return obj == null ? "null" : obj.toString().replace("\n", "\n    ");
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && getClass() == obj.getClass()) {
            UisPrimeMicroMessage uisPrimeMicroMessage = (UisPrimeMicroMessage) obj;
            if (Objects.equals(this.schemaName, uisPrimeMicroMessage.schemaName) && Objects.equals(this.messageContent, uisPrimeMicroMessage.messageContent)) {
                return true;
            }
        }
        return false;
    }

    @InterfaceC1166w(JSON_PROPERTY_MESSAGE_CONTENT)
    @InterfaceC1160r(InterfaceC1160r.a.USE_DEFAULTS)
    public Object getMessageContent() {
        return this.messageContent;
    }

    @InterfaceC1166w(JSON_PROPERTY_SCHEMA_NAME)
    @InterfaceC1160r(InterfaceC1160r.a.USE_DEFAULTS)
    public String getSchemaName() {
        return this.schemaName;
    }

    public int hashCode() {
        return Objects.hash(this.schemaName, this.messageContent);
    }

    public UisPrimeMicroMessage messageContent(Object obj) {
        this.messageContent = obj;
        return this;
    }

    public UisPrimeMicroMessage schemaName(String str) {
        this.schemaName = str;
        return this;
    }

    @InterfaceC1166w(JSON_PROPERTY_MESSAGE_CONTENT)
    @InterfaceC1160r(InterfaceC1160r.a.USE_DEFAULTS)
    public void setMessageContent(Object obj) {
        this.messageContent = obj;
    }

    @InterfaceC1166w(JSON_PROPERTY_SCHEMA_NAME)
    @InterfaceC1160r(InterfaceC1160r.a.USE_DEFAULTS)
    public void setSchemaName(String str) {
        this.schemaName = str;
    }

    public String toString() {
        return "class UisPrimeMicroMessage {\n    schemaName: " + toIndentedString(this.schemaName) + "\n    messageContent: " + toIndentedString(this.messageContent) + "\n}";
    }
}
