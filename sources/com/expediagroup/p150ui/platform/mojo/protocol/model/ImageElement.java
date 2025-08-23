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
@InterfaceC1168y({ImageElement.JSON_PROPERTY_ACCESSIBILITY_LABEL, "src", ImageElement.JSON_PROPERTY_BLANK_DEFAULT, ImageElement.JSON_PROPERTY_PLACEHOLDER_IMAGE, ImageElement.JSON_PROPERTY_LAZY_LOADING, ImageElement.JSON_PROPERTY_ASPECT_RATIO, ImageElement.JSON_PROPERTY_FIT, ImageElement.JSON_PROPERTY_ROUND_CORNERS, ImageElement.JSON_PROPERTY_CIRCULAR})
/* loaded from: classes6.dex */
public class ImageElement extends Element {
    public static final String JSON_PROPERTY_ACCESSIBILITY_LABEL = "accessibilityLabel";
    public static final String JSON_PROPERTY_ASPECT_RATIO = "aspectRatio";
    public static final String JSON_PROPERTY_BLANK_DEFAULT = "blankDefault";
    public static final String JSON_PROPERTY_CIRCULAR = "circular";
    public static final String JSON_PROPERTY_FIT = "fit";
    public static final String JSON_PROPERTY_LAZY_LOADING = "lazyLoading";
    public static final String JSON_PROPERTY_PLACEHOLDER_IMAGE = "placeholderImage";
    public static final String JSON_PROPERTY_ROUND_CORNERS = "roundCorners";
    public static final String JSON_PROPERTY_SRC = "src";
    private String accessibilityLabel;
    private String aspectRatio;
    private Boolean blankDefault;
    private Boolean circular;
    private String fit;
    private String lazyLoading;
    private Boolean placeholderImage;
    private List<String> roundCorners;
    private String src;

    private String toIndentedString(Object obj) {
        return obj == null ? "null" : obj.toString().replace("\n", "\n    ");
    }

    public ImageElement accessibilityLabel(String str) {
        this.accessibilityLabel = str;
        return this;
    }

    public ImageElement addRoundCornersItem(String str) {
        if (this.roundCorners == null) {
            this.roundCorners = new ArrayList();
        }
        this.roundCorners.add(str);
        return this;
    }

    public ImageElement aspectRatio(String str) {
        this.aspectRatio = str;
        return this;
    }

    public ImageElement blankDefault(Boolean bool) {
        this.blankDefault = bool;
        return this;
    }

    public ImageElement circular(Boolean bool) {
        this.circular = bool;
        return this;
    }

    @Override // com.expediagroup.p150ui.platform.mojo.protocol.model.Element
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && getClass() == obj.getClass()) {
            ImageElement imageElement = (ImageElement) obj;
            if (Objects.equals(this.accessibilityLabel, imageElement.accessibilityLabel) && Objects.equals(this.src, imageElement.src) && Objects.equals(this.blankDefault, imageElement.blankDefault) && Objects.equals(this.placeholderImage, imageElement.placeholderImage) && Objects.equals(this.lazyLoading, imageElement.lazyLoading) && Objects.equals(this.aspectRatio, imageElement.aspectRatio) && Objects.equals(this.fit, imageElement.fit) && Objects.equals(this.roundCorners, imageElement.roundCorners) && Objects.equals(this.circular, imageElement.circular) && super.equals(obj)) {
                return true;
            }
        }
        return false;
    }

    public ImageElement fit(String str) {
        this.fit = str;
        return this;
    }

    @InterfaceC1166w(JSON_PROPERTY_ACCESSIBILITY_LABEL)
    @InterfaceC1160r(InterfaceC1160r.a.USE_DEFAULTS)
    public String getAccessibilityLabel() {
        return this.accessibilityLabel;
    }

    @InterfaceC1166w(JSON_PROPERTY_ASPECT_RATIO)
    @InterfaceC1160r(InterfaceC1160r.a.USE_DEFAULTS)
    public String getAspectRatio() {
        return this.aspectRatio;
    }

    @InterfaceC1166w(JSON_PROPERTY_BLANK_DEFAULT)
    @InterfaceC1160r(InterfaceC1160r.a.USE_DEFAULTS)
    public Boolean getBlankDefault() {
        return this.blankDefault;
    }

    @InterfaceC1166w(JSON_PROPERTY_CIRCULAR)
    @InterfaceC1160r(InterfaceC1160r.a.USE_DEFAULTS)
    public Boolean getCircular() {
        return this.circular;
    }

    @InterfaceC1166w(JSON_PROPERTY_FIT)
    @InterfaceC1160r(InterfaceC1160r.a.USE_DEFAULTS)
    public String getFit() {
        return this.fit;
    }

    @InterfaceC1166w(JSON_PROPERTY_LAZY_LOADING)
    @InterfaceC1160r(InterfaceC1160r.a.USE_DEFAULTS)
    public String getLazyLoading() {
        return this.lazyLoading;
    }

    @InterfaceC1166w(JSON_PROPERTY_PLACEHOLDER_IMAGE)
    @InterfaceC1160r(InterfaceC1160r.a.USE_DEFAULTS)
    public Boolean getPlaceholderImage() {
        return this.placeholderImage;
    }

    @InterfaceC1166w(JSON_PROPERTY_ROUND_CORNERS)
    @InterfaceC1160r(InterfaceC1160r.a.USE_DEFAULTS)
    public List<String> getRoundCorners() {
        return this.roundCorners;
    }

    @InterfaceC1166w("src")
    @InterfaceC1160r(InterfaceC1160r.a.USE_DEFAULTS)
    public String getSrc() {
        return this.src;
    }

    @Override // com.expediagroup.p150ui.platform.mojo.protocol.model.Element
    public int hashCode() {
        return Objects.hash(this.accessibilityLabel, this.src, this.blankDefault, this.placeholderImage, this.lazyLoading, this.aspectRatio, this.fit, this.roundCorners, this.circular, Integer.valueOf(super.hashCode()));
    }

    public ImageElement lazyLoading(String str) {
        this.lazyLoading = str;
        return this;
    }

    public ImageElement placeholderImage(Boolean bool) {
        this.placeholderImage = bool;
        return this;
    }

    public ImageElement roundCorners(List<String> list) {
        this.roundCorners = list;
        return this;
    }

    @InterfaceC1166w(JSON_PROPERTY_ACCESSIBILITY_LABEL)
    @InterfaceC1160r(InterfaceC1160r.a.USE_DEFAULTS)
    public void setAccessibilityLabel(String str) {
        this.accessibilityLabel = str;
    }

    @InterfaceC1166w(JSON_PROPERTY_ASPECT_RATIO)
    @InterfaceC1160r(InterfaceC1160r.a.USE_DEFAULTS)
    public void setAspectRatio(String str) {
        this.aspectRatio = str;
    }

    @InterfaceC1166w(JSON_PROPERTY_BLANK_DEFAULT)
    @InterfaceC1160r(InterfaceC1160r.a.USE_DEFAULTS)
    public void setBlankDefault(Boolean bool) {
        this.blankDefault = bool;
    }

    @InterfaceC1166w(JSON_PROPERTY_CIRCULAR)
    @InterfaceC1160r(InterfaceC1160r.a.USE_DEFAULTS)
    public void setCircular(Boolean bool) {
        this.circular = bool;
    }

    @InterfaceC1166w(JSON_PROPERTY_FIT)
    @InterfaceC1160r(InterfaceC1160r.a.USE_DEFAULTS)
    public void setFit(String str) {
        this.fit = str;
    }

    @InterfaceC1166w(JSON_PROPERTY_LAZY_LOADING)
    @InterfaceC1160r(InterfaceC1160r.a.USE_DEFAULTS)
    public void setLazyLoading(String str) {
        this.lazyLoading = str;
    }

    @InterfaceC1166w(JSON_PROPERTY_PLACEHOLDER_IMAGE)
    @InterfaceC1160r(InterfaceC1160r.a.USE_DEFAULTS)
    public void setPlaceholderImage(Boolean bool) {
        this.placeholderImage = bool;
    }

    @InterfaceC1166w(JSON_PROPERTY_ROUND_CORNERS)
    @InterfaceC1160r(InterfaceC1160r.a.USE_DEFAULTS)
    public void setRoundCorners(List<String> list) {
        this.roundCorners = list;
    }

    @InterfaceC1166w("src")
    @InterfaceC1160r(InterfaceC1160r.a.USE_DEFAULTS)
    public void setSrc(String str) {
        this.src = str;
    }

    public ImageElement src(String str) {
        this.src = str;
        return this;
    }

    @Override // com.expediagroup.p150ui.platform.mojo.protocol.model.Element
    public String toString() {
        return "class ImageElement {\n    " + toIndentedString(super.toString()) + "\n    accessibilityLabel: " + toIndentedString(this.accessibilityLabel) + "\n    src: " + toIndentedString(this.src) + "\n    blankDefault: " + toIndentedString(this.blankDefault) + "\n    placeholderImage: " + toIndentedString(this.placeholderImage) + "\n    lazyLoading: " + toIndentedString(this.lazyLoading) + "\n    aspectRatio: " + toIndentedString(this.aspectRatio) + "\n    fit: " + toIndentedString(this.fit) + "\n    roundCorners: " + toIndentedString(this.roundCorners) + "\n    circular: " + toIndentedString(this.circular) + "\n}";
    }

    @Override // com.expediagroup.p150ui.platform.mojo.protocol.model.Element
    /* renamed from: id */
    public ImageElement mo48618id(String str) {
        setId(str);
        return this;
    }

    @Override // com.expediagroup.p150ui.platform.mojo.protocol.model.Element
    public ImageElement key(String str) {
        setKey(str);
        return this;
    }

    @Override // com.expediagroup.p150ui.platform.mojo.protocol.model.Element
    public ImageElement name(String str) {
        setName(str);
        return this;
    }
}
