package com.expediagroup.p150ui.platform.mojo.protocol.model;

import aj3.InterfaceC1135e0;
import aj3.InterfaceC1156p;
import aj3.InterfaceC1160r;
import aj3.InterfaceC1166w;
import aj3.InterfaceC1168y;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

@InterfaceC1156p(allowSetters = true, value = {"name"})
@InterfaceC1135e0(include = InterfaceC1135e0.a.PROPERTY, property = "name", use = InterfaceC1135e0.b.NAME, visible = true)
@InterfaceC1168y({"backgroundTheme", "backgroundColor", "border", CardElement.JSON_PROPERTY_HEADER_CONTENT, "selected", "tag", CardElement.JSON_PROPERTY_PADDED, "action"})
/* loaded from: classes6.dex */
public class CardElement extends ParentElement {
    public static final String JSON_PROPERTY_ACTION = "action";
    public static final String JSON_PROPERTY_BACKGROUND_COLOR = "backgroundColor";
    public static final String JSON_PROPERTY_BACKGROUND_THEME = "backgroundTheme";
    public static final String JSON_PROPERTY_BORDER = "border";
    public static final String JSON_PROPERTY_HEADER_CONTENT = "headerContent";
    public static final String JSON_PROPERTY_PADDED = "padded";
    public static final String JSON_PROPERTY_SELECTED = "selected";
    public static final String JSON_PROPERTY_TAG = "tag";
    private Action action;
    private String backgroundColor;
    private String backgroundTheme;
    private Boolean border;
    private List<Element> headerContent;
    private Boolean padded;
    private Boolean selected;
    private String tag;

    private String toIndentedString(Object obj) {
        return obj == null ? "null" : obj.toString().replace("\n", "\n    ");
    }

    public CardElement action(Action action) {
        this.action = action;
        return this;
    }

    public CardElement addHeaderContentItem(Element element) {
        if (this.headerContent == null) {
            this.headerContent = new ArrayList();
        }
        this.headerContent.add(element);
        return this;
    }

    public CardElement backgroundColor(String str) {
        this.backgroundColor = str;
        return this;
    }

    public CardElement backgroundTheme(String str) {
        this.backgroundTheme = str;
        return this;
    }

    public CardElement border(Boolean bool) {
        this.border = bool;
        return this;
    }

    @Override // com.expediagroup.p150ui.platform.mojo.protocol.model.ParentElement, com.expediagroup.p150ui.platform.mojo.protocol.model.Element
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && getClass() == obj.getClass()) {
            CardElement cardElement = (CardElement) obj;
            if (Objects.equals(this.backgroundTheme, cardElement.backgroundTheme) && Objects.equals(this.backgroundColor, cardElement.backgroundColor) && Objects.equals(this.border, cardElement.border) && Objects.equals(this.headerContent, cardElement.headerContent) && Objects.equals(this.selected, cardElement.selected) && Objects.equals(this.tag, cardElement.tag) && Objects.equals(this.padded, cardElement.padded) && Objects.equals(this.action, cardElement.action) && super.equals(obj)) {
                return true;
            }
        }
        return false;
    }

    @InterfaceC1166w("action")
    @InterfaceC1160r(InterfaceC1160r.a.USE_DEFAULTS)
    public Action getAction() {
        return this.action;
    }

    @InterfaceC1166w("backgroundColor")
    @InterfaceC1160r(InterfaceC1160r.a.USE_DEFAULTS)
    public String getBackgroundColor() {
        return this.backgroundColor;
    }

    @InterfaceC1166w("backgroundTheme")
    @InterfaceC1160r(InterfaceC1160r.a.USE_DEFAULTS)
    public String getBackgroundTheme() {
        return this.backgroundTheme;
    }

    @InterfaceC1166w("border")
    @InterfaceC1160r(InterfaceC1160r.a.USE_DEFAULTS)
    public Boolean getBorder() {
        return this.border;
    }

    @InterfaceC1166w(JSON_PROPERTY_HEADER_CONTENT)
    @InterfaceC1160r(InterfaceC1160r.a.USE_DEFAULTS)
    public List<Element> getHeaderContent() {
        return this.headerContent;
    }

    @InterfaceC1166w(JSON_PROPERTY_PADDED)
    @InterfaceC1160r(InterfaceC1160r.a.USE_DEFAULTS)
    public Boolean getPadded() {
        return this.padded;
    }

    @InterfaceC1166w("selected")
    @InterfaceC1160r(InterfaceC1160r.a.USE_DEFAULTS)
    public Boolean getSelected() {
        return this.selected;
    }

    @InterfaceC1166w("tag")
    @InterfaceC1160r(InterfaceC1160r.a.USE_DEFAULTS)
    public String getTag() {
        return this.tag;
    }

    @Override // com.expediagroup.p150ui.platform.mojo.protocol.model.ParentElement, com.expediagroup.p150ui.platform.mojo.protocol.model.Element
    public int hashCode() {
        return Objects.hash(this.backgroundTheme, this.backgroundColor, this.border, this.headerContent, this.selected, this.tag, this.padded, this.action, Integer.valueOf(super.hashCode()));
    }

    public CardElement headerContent(List<Element> list) {
        this.headerContent = list;
        return this;
    }

    public CardElement padded(Boolean bool) {
        this.padded = bool;
        return this;
    }

    public CardElement selected(Boolean bool) {
        this.selected = bool;
        return this;
    }

    @InterfaceC1166w("action")
    @InterfaceC1160r(InterfaceC1160r.a.USE_DEFAULTS)
    public void setAction(Action action) {
        this.action = action;
    }

    @InterfaceC1166w("backgroundColor")
    @InterfaceC1160r(InterfaceC1160r.a.USE_DEFAULTS)
    public void setBackgroundColor(String str) {
        this.backgroundColor = str;
    }

    @InterfaceC1166w("backgroundTheme")
    @InterfaceC1160r(InterfaceC1160r.a.USE_DEFAULTS)
    public void setBackgroundTheme(String str) {
        this.backgroundTheme = str;
    }

    @InterfaceC1166w("border")
    @InterfaceC1160r(InterfaceC1160r.a.USE_DEFAULTS)
    public void setBorder(Boolean bool) {
        this.border = bool;
    }

    @InterfaceC1166w(JSON_PROPERTY_HEADER_CONTENT)
    @InterfaceC1160r(InterfaceC1160r.a.USE_DEFAULTS)
    public void setHeaderContent(List<Element> list) {
        this.headerContent = list;
    }

    @InterfaceC1166w(JSON_PROPERTY_PADDED)
    @InterfaceC1160r(InterfaceC1160r.a.USE_DEFAULTS)
    public void setPadded(Boolean bool) {
        this.padded = bool;
    }

    @InterfaceC1166w("selected")
    @InterfaceC1160r(InterfaceC1160r.a.USE_DEFAULTS)
    public void setSelected(Boolean bool) {
        this.selected = bool;
    }

    @InterfaceC1166w("tag")
    @InterfaceC1160r(InterfaceC1160r.a.USE_DEFAULTS)
    public void setTag(String str) {
        this.tag = str;
    }

    public CardElement tag(String str) {
        this.tag = str;
        return this;
    }

    @Override // com.expediagroup.p150ui.platform.mojo.protocol.model.ParentElement, com.expediagroup.p150ui.platform.mojo.protocol.model.Element
    public String toString() {
        return "class CardElement {\n    " + toIndentedString(super.toString()) + "\n    backgroundTheme: " + toIndentedString(this.backgroundTheme) + "\n    backgroundColor: " + toIndentedString(this.backgroundColor) + "\n    border: " + toIndentedString(this.border) + "\n    headerContent: " + toIndentedString(this.headerContent) + "\n    selected: " + toIndentedString(this.selected) + "\n    tag: " + toIndentedString(this.tag) + "\n    padded: " + toIndentedString(this.padded) + "\n    action: " + toIndentedString(this.action) + "\n}";
    }

    @Override // com.expediagroup.p150ui.platform.mojo.protocol.model.ParentElement, com.expediagroup.p150ui.platform.mojo.protocol.model.Element
    /* renamed from: id */
    public CardElement mo48618id(String str) {
        setId(str);
        return this;
    }

    @Override // com.expediagroup.p150ui.platform.mojo.protocol.model.ParentElement, com.expediagroup.p150ui.platform.mojo.protocol.model.Element
    public CardElement key(String str) {
        setKey(str);
        return this;
    }

    @Override // com.expediagroup.p150ui.platform.mojo.protocol.model.ParentElement, com.expediagroup.p150ui.platform.mojo.protocol.model.Element
    public CardElement name(String str) {
        setName(str);
        return this;
    }
}
