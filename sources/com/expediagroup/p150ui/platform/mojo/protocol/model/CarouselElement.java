package com.expediagroup.p150ui.platform.mojo.protocol.model;

import aj3.InterfaceC1135e0;
import aj3.InterfaceC1156p;
import aj3.InterfaceC1160r;
import aj3.InterfaceC1166w;
import aj3.InterfaceC1168y;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;

@InterfaceC1156p(allowSetters = true, value = {"name"})
@InterfaceC1135e0(include = InterfaceC1135e0.a.PROPERTY, property = "name", use = InterfaceC1135e0.b.NAME, visible = true)
@InterfaceC1168y({CarouselElement.JSON_PROPERTY_CAROUSEL_TYPE, CarouselElement.JSON_PROPERTY_PEEK_SIZE, CarouselElement.JSON_PROPERTY_HORIZONTAL_PADDING, CarouselElement.JSON_PROPERTY_ITEM_SPACING, CarouselElement.JSON_PROPERTY_VISIBLE_ITEM_COUNT, CarouselElement.JSON_PROPERTY_PAGING_BUTTONS_INSET, CarouselElement.JSON_PROPERTY_PAGING_BUTTONS_PERSISTENT, CarouselElement.JSON_PROPERTY_PEEK, CarouselElement.JSON_PROPERTY_LOOP_ITEMS, CarouselElement.JSON_PROPERTY_NEXT_BUTTON_LABEL, CarouselElement.JSON_PROPERTY_PREVIOUS_BUTTON_LABEL})
/* loaded from: classes6.dex */
public class CarouselElement extends ParentElement {
    public static final String JSON_PROPERTY_CAROUSEL_TYPE = "carouselType";
    public static final String JSON_PROPERTY_HORIZONTAL_PADDING = "horizontalPadding";
    public static final String JSON_PROPERTY_ITEM_SPACING = "itemSpacing";
    public static final String JSON_PROPERTY_LOOP_ITEMS = "loopItems";
    public static final String JSON_PROPERTY_NEXT_BUTTON_LABEL = "nextButtonLabel";
    public static final String JSON_PROPERTY_PAGING_BUTTONS_INSET = "pagingButtonsInset";
    public static final String JSON_PROPERTY_PAGING_BUTTONS_PERSISTENT = "pagingButtonsPersistent";
    public static final String JSON_PROPERTY_PEEK = "peek";
    public static final String JSON_PROPERTY_PEEK_SIZE = "peekSize";
    public static final String JSON_PROPERTY_PREVIOUS_BUTTON_LABEL = "previousButtonLabel";
    public static final String JSON_PROPERTY_VISIBLE_ITEM_COUNT = "visibleItemCount";
    private String carouselType;
    private Boolean loopItems;
    private String nextButtonLabel;
    private Boolean pagingButtonsInset;
    private Boolean pagingButtonsPersistent;
    private Boolean peek;
    private String previousButtonLabel;
    private Map<String, String> peekSize = new HashMap();
    private Map<String, String> horizontalPadding = new HashMap();
    private Map<String, String> itemSpacing = new HashMap();
    private Map<String, Integer> visibleItemCount = new HashMap();

    private String toIndentedString(Object obj) {
        return obj == null ? "null" : obj.toString().replace("\n", "\n    ");
    }

    public CarouselElement carouselType(String str) {
        this.carouselType = str;
        return this;
    }

    @Override // com.expediagroup.p150ui.platform.mojo.protocol.model.ParentElement, com.expediagroup.p150ui.platform.mojo.protocol.model.Element
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && getClass() == obj.getClass()) {
            CarouselElement carouselElement = (CarouselElement) obj;
            if (Objects.equals(this.carouselType, carouselElement.carouselType) && Objects.equals(this.peekSize, carouselElement.peekSize) && Objects.equals(this.horizontalPadding, carouselElement.horizontalPadding) && Objects.equals(this.itemSpacing, carouselElement.itemSpacing) && Objects.equals(this.visibleItemCount, carouselElement.visibleItemCount) && Objects.equals(this.pagingButtonsInset, carouselElement.pagingButtonsInset) && Objects.equals(this.pagingButtonsPersistent, carouselElement.pagingButtonsPersistent) && Objects.equals(this.peek, carouselElement.peek) && Objects.equals(this.loopItems, carouselElement.loopItems) && Objects.equals(this.nextButtonLabel, carouselElement.nextButtonLabel) && Objects.equals(this.previousButtonLabel, carouselElement.previousButtonLabel) && super.equals(obj)) {
                return true;
            }
        }
        return false;
    }

    @InterfaceC1166w(JSON_PROPERTY_CAROUSEL_TYPE)
    @InterfaceC1160r(InterfaceC1160r.a.USE_DEFAULTS)
    public String getCarouselType() {
        return this.carouselType;
    }

    @InterfaceC1166w(JSON_PROPERTY_HORIZONTAL_PADDING)
    @InterfaceC1160r(InterfaceC1160r.a.USE_DEFAULTS)
    public Map<String, String> getHorizontalPadding() {
        return this.horizontalPadding;
    }

    @InterfaceC1166w(JSON_PROPERTY_ITEM_SPACING)
    @InterfaceC1160r(InterfaceC1160r.a.USE_DEFAULTS)
    public Map<String, String> getItemSpacing() {
        return this.itemSpacing;
    }

    @InterfaceC1166w(JSON_PROPERTY_LOOP_ITEMS)
    @InterfaceC1160r(InterfaceC1160r.a.USE_DEFAULTS)
    public Boolean getLoopItems() {
        return this.loopItems;
    }

    @InterfaceC1166w(JSON_PROPERTY_NEXT_BUTTON_LABEL)
    @InterfaceC1160r(InterfaceC1160r.a.USE_DEFAULTS)
    public String getNextButtonLabel() {
        return this.nextButtonLabel;
    }

    @InterfaceC1166w(JSON_PROPERTY_PAGING_BUTTONS_INSET)
    @InterfaceC1160r(InterfaceC1160r.a.USE_DEFAULTS)
    public Boolean getPagingButtonsInset() {
        return this.pagingButtonsInset;
    }

    @InterfaceC1166w(JSON_PROPERTY_PAGING_BUTTONS_PERSISTENT)
    @InterfaceC1160r(InterfaceC1160r.a.USE_DEFAULTS)
    public Boolean getPagingButtonsPersistent() {
        return this.pagingButtonsPersistent;
    }

    @InterfaceC1166w(JSON_PROPERTY_PEEK)
    @InterfaceC1160r(InterfaceC1160r.a.USE_DEFAULTS)
    public Boolean getPeek() {
        return this.peek;
    }

    @InterfaceC1166w(JSON_PROPERTY_PEEK_SIZE)
    @InterfaceC1160r(InterfaceC1160r.a.USE_DEFAULTS)
    public Map<String, String> getPeekSize() {
        return this.peekSize;
    }

    @InterfaceC1166w(JSON_PROPERTY_PREVIOUS_BUTTON_LABEL)
    @InterfaceC1160r(InterfaceC1160r.a.USE_DEFAULTS)
    public String getPreviousButtonLabel() {
        return this.previousButtonLabel;
    }

    @InterfaceC1166w(JSON_PROPERTY_VISIBLE_ITEM_COUNT)
    @InterfaceC1160r(InterfaceC1160r.a.USE_DEFAULTS)
    public Map<String, Integer> getVisibleItemCount() {
        return this.visibleItemCount;
    }

    @Override // com.expediagroup.p150ui.platform.mojo.protocol.model.ParentElement, com.expediagroup.p150ui.platform.mojo.protocol.model.Element
    public int hashCode() {
        return Objects.hash(this.carouselType, this.peekSize, this.horizontalPadding, this.itemSpacing, this.visibleItemCount, this.pagingButtonsInset, this.pagingButtonsPersistent, this.peek, this.loopItems, this.nextButtonLabel, this.previousButtonLabel, Integer.valueOf(super.hashCode()));
    }

    public CarouselElement horizontalPadding(Map<String, String> map) {
        this.horizontalPadding = map;
        return this;
    }

    public CarouselElement itemSpacing(Map<String, String> map) {
        this.itemSpacing = map;
        return this;
    }

    public CarouselElement loopItems(Boolean bool) {
        this.loopItems = bool;
        return this;
    }

    public CarouselElement nextButtonLabel(String str) {
        this.nextButtonLabel = str;
        return this;
    }

    public CarouselElement pagingButtonsInset(Boolean bool) {
        this.pagingButtonsInset = bool;
        return this;
    }

    public CarouselElement pagingButtonsPersistent(Boolean bool) {
        this.pagingButtonsPersistent = bool;
        return this;
    }

    public CarouselElement peek(Boolean bool) {
        this.peek = bool;
        return this;
    }

    public CarouselElement peekSize(Map<String, String> map) {
        this.peekSize = map;
        return this;
    }

    public CarouselElement previousButtonLabel(String str) {
        this.previousButtonLabel = str;
        return this;
    }

    public CarouselElement putHorizontalPaddingItem(String str, String str2) {
        if (this.horizontalPadding == null) {
            this.horizontalPadding = new HashMap();
        }
        this.horizontalPadding.put(str, str2);
        return this;
    }

    public CarouselElement putItemSpacingItem(String str, String str2) {
        if (this.itemSpacing == null) {
            this.itemSpacing = new HashMap();
        }
        this.itemSpacing.put(str, str2);
        return this;
    }

    public CarouselElement putPeekSizeItem(String str, String str2) {
        if (this.peekSize == null) {
            this.peekSize = new HashMap();
        }
        this.peekSize.put(str, str2);
        return this;
    }

    public CarouselElement putVisibleItemCountItem(String str, Integer num) {
        if (this.visibleItemCount == null) {
            this.visibleItemCount = new HashMap();
        }
        this.visibleItemCount.put(str, num);
        return this;
    }

    @InterfaceC1166w(JSON_PROPERTY_CAROUSEL_TYPE)
    @InterfaceC1160r(InterfaceC1160r.a.USE_DEFAULTS)
    public void setCarouselType(String str) {
        this.carouselType = str;
    }

    @InterfaceC1166w(JSON_PROPERTY_HORIZONTAL_PADDING)
    @InterfaceC1160r(InterfaceC1160r.a.USE_DEFAULTS)
    public void setHorizontalPadding(Map<String, String> map) {
        this.horizontalPadding = map;
    }

    @InterfaceC1166w(JSON_PROPERTY_ITEM_SPACING)
    @InterfaceC1160r(InterfaceC1160r.a.USE_DEFAULTS)
    public void setItemSpacing(Map<String, String> map) {
        this.itemSpacing = map;
    }

    @InterfaceC1166w(JSON_PROPERTY_LOOP_ITEMS)
    @InterfaceC1160r(InterfaceC1160r.a.USE_DEFAULTS)
    public void setLoopItems(Boolean bool) {
        this.loopItems = bool;
    }

    @InterfaceC1166w(JSON_PROPERTY_NEXT_BUTTON_LABEL)
    @InterfaceC1160r(InterfaceC1160r.a.USE_DEFAULTS)
    public void setNextButtonLabel(String str) {
        this.nextButtonLabel = str;
    }

    @InterfaceC1166w(JSON_PROPERTY_PAGING_BUTTONS_INSET)
    @InterfaceC1160r(InterfaceC1160r.a.USE_DEFAULTS)
    public void setPagingButtonsInset(Boolean bool) {
        this.pagingButtonsInset = bool;
    }

    @InterfaceC1166w(JSON_PROPERTY_PAGING_BUTTONS_PERSISTENT)
    @InterfaceC1160r(InterfaceC1160r.a.USE_DEFAULTS)
    public void setPagingButtonsPersistent(Boolean bool) {
        this.pagingButtonsPersistent = bool;
    }

    @InterfaceC1166w(JSON_PROPERTY_PEEK)
    @InterfaceC1160r(InterfaceC1160r.a.USE_DEFAULTS)
    public void setPeek(Boolean bool) {
        this.peek = bool;
    }

    @InterfaceC1166w(JSON_PROPERTY_PEEK_SIZE)
    @InterfaceC1160r(InterfaceC1160r.a.USE_DEFAULTS)
    public void setPeekSize(Map<String, String> map) {
        this.peekSize = map;
    }

    @InterfaceC1166w(JSON_PROPERTY_PREVIOUS_BUTTON_LABEL)
    @InterfaceC1160r(InterfaceC1160r.a.USE_DEFAULTS)
    public void setPreviousButtonLabel(String str) {
        this.previousButtonLabel = str;
    }

    @InterfaceC1166w(JSON_PROPERTY_VISIBLE_ITEM_COUNT)
    @InterfaceC1160r(InterfaceC1160r.a.USE_DEFAULTS)
    public void setVisibleItemCount(Map<String, Integer> map) {
        this.visibleItemCount = map;
    }

    @Override // com.expediagroup.p150ui.platform.mojo.protocol.model.ParentElement, com.expediagroup.p150ui.platform.mojo.protocol.model.Element
    public String toString() {
        return "class CarouselElement {\n    " + toIndentedString(super.toString()) + "\n    carouselType: " + toIndentedString(this.carouselType) + "\n    peekSize: " + toIndentedString(this.peekSize) + "\n    horizontalPadding: " + toIndentedString(this.horizontalPadding) + "\n    itemSpacing: " + toIndentedString(this.itemSpacing) + "\n    visibleItemCount: " + toIndentedString(this.visibleItemCount) + "\n    pagingButtonsInset: " + toIndentedString(this.pagingButtonsInset) + "\n    pagingButtonsPersistent: " + toIndentedString(this.pagingButtonsPersistent) + "\n    peek: " + toIndentedString(this.peek) + "\n    loopItems: " + toIndentedString(this.loopItems) + "\n    nextButtonLabel: " + toIndentedString(this.nextButtonLabel) + "\n    previousButtonLabel: " + toIndentedString(this.previousButtonLabel) + "\n}";
    }

    public CarouselElement visibleItemCount(Map<String, Integer> map) {
        this.visibleItemCount = map;
        return this;
    }

    @Override // com.expediagroup.p150ui.platform.mojo.protocol.model.ParentElement, com.expediagroup.p150ui.platform.mojo.protocol.model.Element
    /* renamed from: id */
    public CarouselElement mo48618id(String str) {
        setId(str);
        return this;
    }

    @Override // com.expediagroup.p150ui.platform.mojo.protocol.model.ParentElement, com.expediagroup.p150ui.platform.mojo.protocol.model.Element
    public CarouselElement key(String str) {
        setKey(str);
        return this;
    }

    @Override // com.expediagroup.p150ui.platform.mojo.protocol.model.ParentElement, com.expediagroup.p150ui.platform.mojo.protocol.model.Element
    public CarouselElement name(String str) {
        setName(str);
        return this;
    }
}
