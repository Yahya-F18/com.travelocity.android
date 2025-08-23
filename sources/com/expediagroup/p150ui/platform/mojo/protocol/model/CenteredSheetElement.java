package com.expediagroup.p150ui.platform.mojo.protocol.model;

import aj3.InterfaceC1135e0;
import aj3.InterfaceC1156p;
import aj3.InterfaceC1160r;
import aj3.InterfaceC1166w;
import aj3.InterfaceC1168y;
import java.util.Objects;

@InterfaceC1156p(allowSetters = true, value = {"name"})
@InterfaceC1135e0(include = InterfaceC1135e0.a.PROPERTY, property = "name", use = InterfaceC1135e0.b.NAME, visible = true)
@InterfaceC1168y({"style", "contentDescription", "dismissAction", "displayCondition"})
/* loaded from: classes6.dex */
public class CenteredSheetElement extends ParentElement {
    public static final String JSON_PROPERTY_CONTENT_DESCRIPTION = "contentDescription";
    public static final String JSON_PROPERTY_DISMISS_ACTION = "dismissAction";
    public static final String JSON_PROPERTY_DISPLAY_CONDITION = "displayCondition";
    public static final String JSON_PROPERTY_STYLE = "style";
    private String contentDescription;
    private Action dismissAction;
    private Condition displayCondition;
    private String style;

    private String toIndentedString(Object obj) {
        return obj == null ? "null" : obj.toString().replace("\n", "\n    ");
    }

    public CenteredSheetElement contentDescription(String str) {
        this.contentDescription = str;
        return this;
    }

    public CenteredSheetElement dismissAction(Action action) {
        this.dismissAction = action;
        return this;
    }

    public CenteredSheetElement displayCondition(Condition condition) {
        this.displayCondition = condition;
        return this;
    }

    @Override // com.expediagroup.p150ui.platform.mojo.protocol.model.ParentElement, com.expediagroup.p150ui.platform.mojo.protocol.model.Element
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && getClass() == obj.getClass()) {
            CenteredSheetElement centeredSheetElement = (CenteredSheetElement) obj;
            if (Objects.equals(this.style, centeredSheetElement.style) && Objects.equals(this.contentDescription, centeredSheetElement.contentDescription) && Objects.equals(this.dismissAction, centeredSheetElement.dismissAction) && Objects.equals(this.displayCondition, centeredSheetElement.displayCondition) && super.equals(obj)) {
                return true;
            }
        }
        return false;
    }

    @InterfaceC1166w("contentDescription")
    @InterfaceC1160r(InterfaceC1160r.a.USE_DEFAULTS)
    public String getContentDescription() {
        return this.contentDescription;
    }

    @InterfaceC1166w("dismissAction")
    @InterfaceC1160r(InterfaceC1160r.a.USE_DEFAULTS)
    public Action getDismissAction() {
        return this.dismissAction;
    }

    @InterfaceC1166w("displayCondition")
    @InterfaceC1160r(InterfaceC1160r.a.USE_DEFAULTS)
    public Condition getDisplayCondition() {
        return this.displayCondition;
    }

    @InterfaceC1166w("style")
    @InterfaceC1160r(InterfaceC1160r.a.USE_DEFAULTS)
    public String getStyle() {
        return this.style;
    }

    @Override // com.expediagroup.p150ui.platform.mojo.protocol.model.ParentElement, com.expediagroup.p150ui.platform.mojo.protocol.model.Element
    public int hashCode() {
        return Objects.hash(this.style, this.contentDescription, this.dismissAction, this.displayCondition, Integer.valueOf(super.hashCode()));
    }

    @InterfaceC1166w("contentDescription")
    @InterfaceC1160r(InterfaceC1160r.a.USE_DEFAULTS)
    public void setContentDescription(String str) {
        this.contentDescription = str;
    }

    @InterfaceC1166w("dismissAction")
    @InterfaceC1160r(InterfaceC1160r.a.USE_DEFAULTS)
    public void setDismissAction(Action action) {
        this.dismissAction = action;
    }

    @InterfaceC1166w("displayCondition")
    @InterfaceC1160r(InterfaceC1160r.a.USE_DEFAULTS)
    public void setDisplayCondition(Condition condition) {
        this.displayCondition = condition;
    }

    @InterfaceC1166w("style")
    @InterfaceC1160r(InterfaceC1160r.a.USE_DEFAULTS)
    public void setStyle(String str) {
        this.style = str;
    }

    public CenteredSheetElement style(String str) {
        this.style = str;
        return this;
    }

    @Override // com.expediagroup.p150ui.platform.mojo.protocol.model.ParentElement, com.expediagroup.p150ui.platform.mojo.protocol.model.Element
    public String toString() {
        return "class CenteredSheetElement {\n    " + toIndentedString(super.toString()) + "\n    style: " + toIndentedString(this.style) + "\n    contentDescription: " + toIndentedString(this.contentDescription) + "\n    dismissAction: " + toIndentedString(this.dismissAction) + "\n    displayCondition: " + toIndentedString(this.displayCondition) + "\n}";
    }

    @Override // com.expediagroup.p150ui.platform.mojo.protocol.model.ParentElement, com.expediagroup.p150ui.platform.mojo.protocol.model.Element
    /* renamed from: id */
    public CenteredSheetElement mo48618id(String str) {
        setId(str);
        return this;
    }

    @Override // com.expediagroup.p150ui.platform.mojo.protocol.model.ParentElement, com.expediagroup.p150ui.platform.mojo.protocol.model.Element
    public CenteredSheetElement key(String str) {
        setKey(str);
        return this;
    }

    @Override // com.expediagroup.p150ui.platform.mojo.protocol.model.ParentElement, com.expediagroup.p150ui.platform.mojo.protocol.model.Element
    public CenteredSheetElement name(String str) {
        setName(str);
        return this;
    }
}
