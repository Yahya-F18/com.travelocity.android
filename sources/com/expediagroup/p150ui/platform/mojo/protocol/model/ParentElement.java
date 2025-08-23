package com.expediagroup.p150ui.platform.mojo.protocol.model;

import aj3.InterfaceC1131c0;
import aj3.InterfaceC1135e0;
import aj3.InterfaceC1156p;
import aj3.InterfaceC1160r;
import aj3.InterfaceC1166w;
import aj3.InterfaceC1168y;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

@InterfaceC1131c0({@InterfaceC1131c0.a(name = "BadgeElement", value = BadgeElement.class), @InterfaceC1131c0.a(name = "BottomSheetElement", value = BottomSheetElement.class), @InterfaceC1131c0.a(name = "ButtonElement", value = ButtonElement.class), @InterfaceC1131c0.a(name = "CardContentSectionElement", value = CardContentSectionElement.class), @InterfaceC1131c0.a(name = "CardElement", value = CardElement.class), @InterfaceC1131c0.a(name = "CarouselElement", value = CarouselElement.class), @InterfaceC1131c0.a(name = "CenteredSheetElement", value = CenteredSheetElement.class), @InterfaceC1131c0.a(name = "ConditionalElement", value = ConditionalElement.class), @InterfaceC1131c0.a(name = "DialogElement", value = DialogElement.class), @InterfaceC1131c0.a(name = "FigureElement", value = FigureElement.class), @InterfaceC1131c0.a(name = "HeadingElement", value = HeadingElement.class), @InterfaceC1131c0.a(name = "HeadingScopeElement", value = HeadingScopeElement.class), @InterfaceC1131c0.a(name = "IconElement", value = IconElement.class), @InterfaceC1131c0.a(name = "ImpressionElement", value = ImpressionElement.class), @InterfaceC1131c0.a(name = "LayoutFlexElement", value = LayoutFlexElement.class), @InterfaceC1131c0.a(name = "LayoutFlexItemElement", value = LayoutFlexItemElement.class), @InterfaceC1131c0.a(name = "LayoutGridElement", value = LayoutGridElement.class), @InterfaceC1131c0.a(name = "LayoutGridItemElement", value = LayoutGridItemElement.class), @InterfaceC1131c0.a(name = "LayoutPositionElement", value = LayoutPositionElement.class), @InterfaceC1131c0.a(name = "LinkElement", value = LinkElement.class), @InterfaceC1131c0.a(name = "ListElement", value = ListElement.class), @InterfaceC1131c0.a(name = "ListItemElement", value = ListItemElement.class), @InterfaceC1131c0.a(name = "LocalStateScopeElement", value = LocalStateScopeElement.class), @InterfaceC1131c0.a(name = "ModuleElement", value = ModuleElement.class), @InterfaceC1131c0.a(name = "PositionContextElement", value = PositionContextElement.class), @InterfaceC1131c0.a(name = "PrimaryButtonElement", value = PrimaryButtonElement.class), @InterfaceC1131c0.a(name = "SpacingElement", value = SpacingElement.class), @InterfaceC1131c0.a(name = "StackElement", value = StackElement.class), @InterfaceC1131c0.a(name = "TabElement", value = TabElement.class), @InterfaceC1131c0.a(name = "TabsElement", value = TabsElement.class), @InterfaceC1131c0.a(name = "TextElement", value = TextElement.class), @InterfaceC1131c0.a(name = "ThemeElement", value = ThemeElement.class)})
@InterfaceC1156p(allowSetters = true, value = {"name"})
@InterfaceC1135e0(include = InterfaceC1135e0.a.PROPERTY, property = "name", use = InterfaceC1135e0.b.NAME, visible = true)
@InterfaceC1168y({"children"})
/* loaded from: classes6.dex */
public class ParentElement extends Element {
    public static final String JSON_PROPERTY_CHILDREN = "children";
    private List<Element> children = new ArrayList();

    private String toIndentedString(Object obj) {
        return obj == null ? "null" : obj.toString().replace("\n", "\n    ");
    }

    public ParentElement addChildrenItem(Element element) {
        if (this.children == null) {
            this.children = new ArrayList();
        }
        this.children.add(element);
        return this;
    }

    public ParentElement children(List<Element> list) {
        this.children = list;
        return this;
    }

    @Override // com.expediagroup.p150ui.platform.mojo.protocol.model.Element
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return obj != null && getClass() == obj.getClass() && Objects.equals(this.children, ((ParentElement) obj).children) && super.equals(obj);
    }

    @InterfaceC1166w("children")
    @InterfaceC1160r(InterfaceC1160r.a.ALWAYS)
    public List<Element> getChildren() {
        return this.children;
    }

    @Override // com.expediagroup.p150ui.platform.mojo.protocol.model.Element
    public int hashCode() {
        return Objects.hash(this.children, Integer.valueOf(super.hashCode()));
    }

    @InterfaceC1166w("children")
    @InterfaceC1160r(InterfaceC1160r.a.ALWAYS)
    public void setChildren(List<Element> list) {
        this.children = list;
    }

    @Override // com.expediagroup.p150ui.platform.mojo.protocol.model.Element
    public String toString() {
        return "class ParentElement {\n    " + toIndentedString(super.toString()) + "\n    children: " + toIndentedString(this.children) + "\n}";
    }

    @Override // com.expediagroup.p150ui.platform.mojo.protocol.model.Element
    /* renamed from: id */
    public ParentElement mo48618id(String str) {
        setId(str);
        return this;
    }

    @Override // com.expediagroup.p150ui.platform.mojo.protocol.model.Element
    public ParentElement key(String str) {
        setKey(str);
        return this;
    }

    @Override // com.expediagroup.p150ui.platform.mojo.protocol.model.Element
    public ParentElement name(String str) {
        setName(str);
        return this;
    }
}
