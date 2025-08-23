package com.expediagroup.p150ui.platform.mojo.protocol.model;

import aj3.InterfaceC1135e0;
import aj3.InterfaceC1156p;
import aj3.InterfaceC1160r;
import aj3.InterfaceC1166w;
import aj3.InterfaceC1168y;
import java.util.Objects;

@InterfaceC1156p(allowSetters = true, value = {"name"})
@InterfaceC1135e0(include = InterfaceC1135e0.a.PROPERTY, property = "name", use = InterfaceC1135e0.b.NAME, visible = true)
@InterfaceC1168y({"src", FigureElement.JSON_PROPERTY_RATIO, FigureElement.JSON_PROPERTY_IMAGE_FIT})
/* loaded from: classes6.dex */
public class FigureElement extends ParentElement {
    public static final String JSON_PROPERTY_IMAGE_FIT = "imageFit";
    public static final String JSON_PROPERTY_RATIO = "ratio";
    public static final String JSON_PROPERTY_SRC = "src";
    private String imageFit;
    private String ratio;
    private String src;

    private String toIndentedString(Object obj) {
        return obj == null ? "null" : obj.toString().replace("\n", "\n    ");
    }

    @Override // com.expediagroup.p150ui.platform.mojo.protocol.model.ParentElement, com.expediagroup.p150ui.platform.mojo.protocol.model.Element
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && getClass() == obj.getClass()) {
            FigureElement figureElement = (FigureElement) obj;
            if (Objects.equals(this.src, figureElement.src) && Objects.equals(this.ratio, figureElement.ratio) && Objects.equals(this.imageFit, figureElement.imageFit) && super.equals(obj)) {
                return true;
            }
        }
        return false;
    }

    @InterfaceC1166w(JSON_PROPERTY_IMAGE_FIT)
    @InterfaceC1160r(InterfaceC1160r.a.USE_DEFAULTS)
    public String getImageFit() {
        return this.imageFit;
    }

    @InterfaceC1166w(JSON_PROPERTY_RATIO)
    @InterfaceC1160r(InterfaceC1160r.a.USE_DEFAULTS)
    public String getRatio() {
        return this.ratio;
    }

    @InterfaceC1166w("src")
    @InterfaceC1160r(InterfaceC1160r.a.USE_DEFAULTS)
    public String getSrc() {
        return this.src;
    }

    @Override // com.expediagroup.p150ui.platform.mojo.protocol.model.ParentElement, com.expediagroup.p150ui.platform.mojo.protocol.model.Element
    public int hashCode() {
        return Objects.hash(this.src, this.ratio, this.imageFit, Integer.valueOf(super.hashCode()));
    }

    public FigureElement imageFit(String str) {
        this.imageFit = str;
        return this;
    }

    public FigureElement ratio(String str) {
        this.ratio = str;
        return this;
    }

    @InterfaceC1166w(JSON_PROPERTY_IMAGE_FIT)
    @InterfaceC1160r(InterfaceC1160r.a.USE_DEFAULTS)
    public void setImageFit(String str) {
        this.imageFit = str;
    }

    @InterfaceC1166w(JSON_PROPERTY_RATIO)
    @InterfaceC1160r(InterfaceC1160r.a.USE_DEFAULTS)
    public void setRatio(String str) {
        this.ratio = str;
    }

    @InterfaceC1166w("src")
    @InterfaceC1160r(InterfaceC1160r.a.USE_DEFAULTS)
    public void setSrc(String str) {
        this.src = str;
    }

    public FigureElement src(String str) {
        this.src = str;
        return this;
    }

    @Override // com.expediagroup.p150ui.platform.mojo.protocol.model.ParentElement, com.expediagroup.p150ui.platform.mojo.protocol.model.Element
    public String toString() {
        return "class FigureElement {\n    " + toIndentedString(super.toString()) + "\n    src: " + toIndentedString(this.src) + "\n    ratio: " + toIndentedString(this.ratio) + "\n    imageFit: " + toIndentedString(this.imageFit) + "\n}";
    }

    @Override // com.expediagroup.p150ui.platform.mojo.protocol.model.ParentElement, com.expediagroup.p150ui.platform.mojo.protocol.model.Element
    /* renamed from: id */
    public FigureElement mo48618id(String str) {
        setId(str);
        return this;
    }

    @Override // com.expediagroup.p150ui.platform.mojo.protocol.model.ParentElement, com.expediagroup.p150ui.platform.mojo.protocol.model.Element
    public FigureElement key(String str) {
        setKey(str);
        return this;
    }

    @Override // com.expediagroup.p150ui.platform.mojo.protocol.model.ParentElement, com.expediagroup.p150ui.platform.mojo.protocol.model.Element
    public FigureElement name(String str) {
        setName(str);
        return this;
    }
}
