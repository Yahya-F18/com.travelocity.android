package com.expediagroup.p150ui.platform.mojo.protocol.model;

import aj3.InterfaceC1135e0;
import aj3.InterfaceC1156p;
import aj3.InterfaceC1160r;
import aj3.InterfaceC1166w;
import aj3.InterfaceC1168y;
import java.util.Objects;

@InterfaceC1156p(allowSetters = true, value = {"name"})
@InterfaceC1135e0(include = InterfaceC1135e0.a.PROPERTY, property = "name", use = InterfaceC1135e0.b.NAME, visible = true)
@InterfaceC1168y({DialogElement.JSON_PROPERTY_ARIA_LABEL, DialogElement.JSON_PROPERTY_ANIMATION, DialogElement.JSON_PROPERTY_AUTOFOCUS, "displayCondition", DialogElement.JSON_PROPERTY_CLOSE_ACTION})
/* loaded from: classes6.dex */
public class DialogElement extends ParentElement {
    public static final String JSON_PROPERTY_ANIMATION = "animation";
    public static final String JSON_PROPERTY_ARIA_LABEL = "ariaLabel";
    public static final String JSON_PROPERTY_AUTOFOCUS = "autofocus";
    public static final String JSON_PROPERTY_CLOSE_ACTION = "closeAction";
    public static final String JSON_PROPERTY_DISPLAY_CONDITION = "displayCondition";
    private String animation;
    private String ariaLabel;
    private Boolean autofocus;
    private Action closeAction;
    private Condition displayCondition;

    private String toIndentedString(Object obj) {
        return obj == null ? "null" : obj.toString().replace("\n", "\n    ");
    }

    public DialogElement animation(String str) {
        this.animation = str;
        return this;
    }

    public DialogElement ariaLabel(String str) {
        this.ariaLabel = str;
        return this;
    }

    public DialogElement autofocus(Boolean bool) {
        this.autofocus = bool;
        return this;
    }

    public DialogElement closeAction(Action action) {
        this.closeAction = action;
        return this;
    }

    public DialogElement displayCondition(Condition condition) {
        this.displayCondition = condition;
        return this;
    }

    @Override // com.expediagroup.p150ui.platform.mojo.protocol.model.ParentElement, com.expediagroup.p150ui.platform.mojo.protocol.model.Element
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && getClass() == obj.getClass()) {
            DialogElement dialogElement = (DialogElement) obj;
            if (Objects.equals(this.ariaLabel, dialogElement.ariaLabel) && Objects.equals(this.animation, dialogElement.animation) && Objects.equals(this.autofocus, dialogElement.autofocus) && Objects.equals(this.displayCondition, dialogElement.displayCondition) && Objects.equals(this.closeAction, dialogElement.closeAction) && super.equals(obj)) {
                return true;
            }
        }
        return false;
    }

    @InterfaceC1166w(JSON_PROPERTY_ANIMATION)
    @InterfaceC1160r(InterfaceC1160r.a.USE_DEFAULTS)
    public String getAnimation() {
        return this.animation;
    }

    @InterfaceC1166w(JSON_PROPERTY_ARIA_LABEL)
    @InterfaceC1160r(InterfaceC1160r.a.USE_DEFAULTS)
    public String getAriaLabel() {
        return this.ariaLabel;
    }

    @InterfaceC1166w(JSON_PROPERTY_AUTOFOCUS)
    @InterfaceC1160r(InterfaceC1160r.a.USE_DEFAULTS)
    public Boolean getAutofocus() {
        return this.autofocus;
    }

    @InterfaceC1166w(JSON_PROPERTY_CLOSE_ACTION)
    @InterfaceC1160r(InterfaceC1160r.a.USE_DEFAULTS)
    public Action getCloseAction() {
        return this.closeAction;
    }

    @InterfaceC1166w("displayCondition")
    @InterfaceC1160r(InterfaceC1160r.a.USE_DEFAULTS)
    public Condition getDisplayCondition() {
        return this.displayCondition;
    }

    @Override // com.expediagroup.p150ui.platform.mojo.protocol.model.ParentElement, com.expediagroup.p150ui.platform.mojo.protocol.model.Element
    public int hashCode() {
        return Objects.hash(this.ariaLabel, this.animation, this.autofocus, this.displayCondition, this.closeAction, Integer.valueOf(super.hashCode()));
    }

    @InterfaceC1166w(JSON_PROPERTY_ANIMATION)
    @InterfaceC1160r(InterfaceC1160r.a.USE_DEFAULTS)
    public void setAnimation(String str) {
        this.animation = str;
    }

    @InterfaceC1166w(JSON_PROPERTY_ARIA_LABEL)
    @InterfaceC1160r(InterfaceC1160r.a.USE_DEFAULTS)
    public void setAriaLabel(String str) {
        this.ariaLabel = str;
    }

    @InterfaceC1166w(JSON_PROPERTY_AUTOFOCUS)
    @InterfaceC1160r(InterfaceC1160r.a.USE_DEFAULTS)
    public void setAutofocus(Boolean bool) {
        this.autofocus = bool;
    }

    @InterfaceC1166w(JSON_PROPERTY_CLOSE_ACTION)
    @InterfaceC1160r(InterfaceC1160r.a.USE_DEFAULTS)
    public void setCloseAction(Action action) {
        this.closeAction = action;
    }

    @InterfaceC1166w("displayCondition")
    @InterfaceC1160r(InterfaceC1160r.a.USE_DEFAULTS)
    public void setDisplayCondition(Condition condition) {
        this.displayCondition = condition;
    }

    @Override // com.expediagroup.p150ui.platform.mojo.protocol.model.ParentElement, com.expediagroup.p150ui.platform.mojo.protocol.model.Element
    public String toString() {
        return "class DialogElement {\n    " + toIndentedString(super.toString()) + "\n    ariaLabel: " + toIndentedString(this.ariaLabel) + "\n    animation: " + toIndentedString(this.animation) + "\n    autofocus: " + toIndentedString(this.autofocus) + "\n    displayCondition: " + toIndentedString(this.displayCondition) + "\n    closeAction: " + toIndentedString(this.closeAction) + "\n}";
    }

    @Override // com.expediagroup.p150ui.platform.mojo.protocol.model.ParentElement, com.expediagroup.p150ui.platform.mojo.protocol.model.Element
    /* renamed from: id */
    public DialogElement mo48618id(String str) {
        setId(str);
        return this;
    }

    @Override // com.expediagroup.p150ui.platform.mojo.protocol.model.ParentElement, com.expediagroup.p150ui.platform.mojo.protocol.model.Element
    public DialogElement key(String str) {
        setKey(str);
        return this;
    }

    @Override // com.expediagroup.p150ui.platform.mojo.protocol.model.ParentElement, com.expediagroup.p150ui.platform.mojo.protocol.model.Element
    public DialogElement name(String str) {
        setName(str);
        return this;
    }
}
