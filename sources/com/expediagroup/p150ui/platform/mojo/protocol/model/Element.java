package com.expediagroup.p150ui.platform.mojo.protocol.model;

import aj3.InterfaceC1131c0;
import aj3.InterfaceC1135e0;
import aj3.InterfaceC1156p;
import aj3.InterfaceC1160r;
import aj3.InterfaceC1166w;
import aj3.InterfaceC1168y;
import java.util.Objects;

@InterfaceC1131c0({@InterfaceC1131c0.a(name = "BadgeElement", value = BadgeElement.class), @InterfaceC1131c0.a(name = "BottomSheetElement", value = BottomSheetElement.class), @InterfaceC1131c0.a(name = "ButtonElement", value = ButtonElement.class), @InterfaceC1131c0.a(name = "CardContentSectionElement", value = CardContentSectionElement.class), @InterfaceC1131c0.a(name = "CardElement", value = CardElement.class), @InterfaceC1131c0.a(name = "CarouselElement", value = CarouselElement.class), @InterfaceC1131c0.a(name = "CenteredSheetElement", value = CenteredSheetElement.class), @InterfaceC1131c0.a(name = "ConditionalElement", value = ConditionalElement.class), @InterfaceC1131c0.a(name = "DialogElement", value = DialogElement.class), @InterfaceC1131c0.a(name = "FigureElement", value = FigureElement.class), @InterfaceC1131c0.a(name = "HeadingElement", value = HeadingElement.class), @InterfaceC1131c0.a(name = "HeadingScopeElement", value = HeadingScopeElement.class), @InterfaceC1131c0.a(name = "IconElement", value = IconElement.class), @InterfaceC1131c0.a(name = "ImageElement", value = ImageElement.class), @InterfaceC1131c0.a(name = "ImpressionElement", value = ImpressionElement.class), @InterfaceC1131c0.a(name = "LayoutFlexElement", value = LayoutFlexElement.class), @InterfaceC1131c0.a(name = "LayoutFlexItemElement", value = LayoutFlexItemElement.class), @InterfaceC1131c0.a(name = "LayoutGridElement", value = LayoutGridElement.class), @InterfaceC1131c0.a(name = "LayoutGridItemElement", value = LayoutGridItemElement.class), @InterfaceC1131c0.a(name = "LayoutPositionElement", value = LayoutPositionElement.class), @InterfaceC1131c0.a(name = "LinkElement", value = LinkElement.class), @InterfaceC1131c0.a(name = "ListElement", value = ListElement.class), @InterfaceC1131c0.a(name = "ListItemElement", value = ListItemElement.class), @InterfaceC1131c0.a(name = "LocalStateScopeElement", value = LocalStateScopeElement.class), @InterfaceC1131c0.a(name = "MarkElement", value = MarkElement.class), @InterfaceC1131c0.a(name = "ModuleElement", value = ModuleElement.class), @InterfaceC1131c0.a(name = "ParentElement", value = ParentElement.class), @InterfaceC1131c0.a(name = "ParentMultiElement", value = ParentMultiElement.class), @InterfaceC1131c0.a(name = "PillElement", value = PillElement.class), @InterfaceC1131c0.a(name = "PositionContextElement", value = PositionContextElement.class), @InterfaceC1131c0.a(name = "PrimaryButtonElement", value = PrimaryButtonElement.class), @InterfaceC1131c0.a(name = "ProtocolExtension", value = ProtocolExtension.class), @InterfaceC1131c0.a(name = "SpacingElement", value = SpacingElement.class), @InterfaceC1131c0.a(name = "StackElement", value = StackElement.class), @InterfaceC1131c0.a(name = "TabElement", value = TabElement.class), @InterfaceC1131c0.a(name = "TabsElement", value = TabsElement.class), @InterfaceC1131c0.a(name = "TextElement", value = TextElement.class), @InterfaceC1131c0.a(name = "TextNodeElement", value = TextNodeElement.class), @InterfaceC1131c0.a(name = "ThemeElement", value = ThemeElement.class)})
@InterfaceC1156p(allowSetters = true, value = {"name"})
@InterfaceC1135e0(include = InterfaceC1135e0.a.PROPERTY, property = "name", use = InterfaceC1135e0.b.NAME, visible = true)
@InterfaceC1168y({"id", Element.JSON_PROPERTY_KEY, "name"})
/* loaded from: classes6.dex */
public class Element {
    public static final String JSON_PROPERTY_ID = "id";
    public static final String JSON_PROPERTY_KEY = "key";
    public static final String JSON_PROPERTY_NAME = "name";

    /* renamed from: id */
    private String f60342id;
    private String key;
    protected String name;

    private String toIndentedString(Object obj) {
        return obj == null ? "null" : obj.toString().replace("\n", "\n    ");
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && getClass() == obj.getClass()) {
            Element element = (Element) obj;
            if (Objects.equals(this.f60342id, element.f60342id) && Objects.equals(this.key, element.key) && Objects.equals(this.name, element.name)) {
                return true;
            }
        }
        return false;
    }

    @InterfaceC1166w("id")
    @InterfaceC1160r(InterfaceC1160r.a.USE_DEFAULTS)
    public String getId() {
        return this.f60342id;
    }

    @InterfaceC1166w(JSON_PROPERTY_KEY)
    @InterfaceC1160r(InterfaceC1160r.a.USE_DEFAULTS)
    public String getKey() {
        return this.key;
    }

    @InterfaceC1166w("name")
    @InterfaceC1160r(InterfaceC1160r.a.ALWAYS)
    public String getName() {
        return this.name;
    }

    public int hashCode() {
        return Objects.hash(this.f60342id, this.key, this.name);
    }

    /* renamed from: id */
    public Element mo48618id(String str) {
        this.f60342id = str;
        return this;
    }

    public Element key(String str) {
        this.key = str;
        return this;
    }

    public Element name(String str) {
        this.name = str;
        return this;
    }

    @InterfaceC1166w("id")
    @InterfaceC1160r(InterfaceC1160r.a.USE_DEFAULTS)
    public void setId(String str) {
        this.f60342id = str;
    }

    @InterfaceC1166w(JSON_PROPERTY_KEY)
    @InterfaceC1160r(InterfaceC1160r.a.USE_DEFAULTS)
    public void setKey(String str) {
        this.key = str;
    }

    @InterfaceC1166w("name")
    @InterfaceC1160r(InterfaceC1160r.a.ALWAYS)
    public void setName(String str) {
        this.name = str;
    }

    public String toString() {
        return "class Element {\n    id: " + toIndentedString(this.f60342id) + "\n    key: " + toIndentedString(this.key) + "\n    name: " + toIndentedString(this.name) + "\n}";
    }
}
