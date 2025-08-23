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
@InterfaceC1168y({LayoutGridElement.JSON_PROPERTY_COLUMNS, LayoutGridElement.JSON_PROPERTY_ROWS, LayoutGridElement.JSON_PROPERTY_DISPLAY, "spacing", "blockSize"})
/* loaded from: classes6.dex */
public class LayoutGridElement extends ParentElement {
    public static final String JSON_PROPERTY_BLOCK_SIZE = "blockSize";
    public static final String JSON_PROPERTY_COLUMNS = "columns";
    public static final String JSON_PROPERTY_DISPLAY = "display";
    public static final String JSON_PROPERTY_ROWS = "rows";
    public static final String JSON_PROPERTY_SPACING = "spacing";
    private String blockSize;
    private String display;
    private String spacing;
    private Map<String, LayoutGridTrack> columns = new HashMap();
    private Map<String, LayoutGridTrack> rows = new HashMap();

    private String toIndentedString(Object obj) {
        return obj == null ? "null" : obj.toString().replace("\n", "\n    ");
    }

    public LayoutGridElement blockSize(String str) {
        this.blockSize = str;
        return this;
    }

    public LayoutGridElement columns(Map<String, LayoutGridTrack> map) {
        this.columns = map;
        return this;
    }

    public LayoutGridElement display(String str) {
        this.display = str;
        return this;
    }

    @Override // com.expediagroup.p150ui.platform.mojo.protocol.model.ParentElement, com.expediagroup.p150ui.platform.mojo.protocol.model.Element
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && getClass() == obj.getClass()) {
            LayoutGridElement layoutGridElement = (LayoutGridElement) obj;
            if (Objects.equals(this.columns, layoutGridElement.columns) && Objects.equals(this.rows, layoutGridElement.rows) && Objects.equals(this.display, layoutGridElement.display) && Objects.equals(this.spacing, layoutGridElement.spacing) && Objects.equals(this.blockSize, layoutGridElement.blockSize) && super.equals(obj)) {
                return true;
            }
        }
        return false;
    }

    @InterfaceC1166w("blockSize")
    @InterfaceC1160r(InterfaceC1160r.a.USE_DEFAULTS)
    public String getBlockSize() {
        return this.blockSize;
    }

    @InterfaceC1166w(JSON_PROPERTY_COLUMNS)
    @InterfaceC1160r(InterfaceC1160r.a.USE_DEFAULTS)
    public Map<String, LayoutGridTrack> getColumns() {
        return this.columns;
    }

    @InterfaceC1166w(JSON_PROPERTY_DISPLAY)
    @InterfaceC1160r(InterfaceC1160r.a.USE_DEFAULTS)
    public String getDisplay() {
        return this.display;
    }

    @InterfaceC1166w(JSON_PROPERTY_ROWS)
    @InterfaceC1160r(InterfaceC1160r.a.USE_DEFAULTS)
    public Map<String, LayoutGridTrack> getRows() {
        return this.rows;
    }

    @InterfaceC1166w("spacing")
    @InterfaceC1160r(InterfaceC1160r.a.USE_DEFAULTS)
    public String getSpacing() {
        return this.spacing;
    }

    @Override // com.expediagroup.p150ui.platform.mojo.protocol.model.ParentElement, com.expediagroup.p150ui.platform.mojo.protocol.model.Element
    public int hashCode() {
        return Objects.hash(this.columns, this.rows, this.display, this.spacing, this.blockSize, Integer.valueOf(super.hashCode()));
    }

    public LayoutGridElement putColumnsItem(String str, LayoutGridTrack layoutGridTrack) {
        if (this.columns == null) {
            this.columns = new HashMap();
        }
        this.columns.put(str, layoutGridTrack);
        return this;
    }

    public LayoutGridElement putRowsItem(String str, LayoutGridTrack layoutGridTrack) {
        if (this.rows == null) {
            this.rows = new HashMap();
        }
        this.rows.put(str, layoutGridTrack);
        return this;
    }

    public LayoutGridElement rows(Map<String, LayoutGridTrack> map) {
        this.rows = map;
        return this;
    }

    @InterfaceC1166w("blockSize")
    @InterfaceC1160r(InterfaceC1160r.a.USE_DEFAULTS)
    public void setBlockSize(String str) {
        this.blockSize = str;
    }

    @InterfaceC1166w(JSON_PROPERTY_COLUMNS)
    @InterfaceC1160r(InterfaceC1160r.a.USE_DEFAULTS)
    public void setColumns(Map<String, LayoutGridTrack> map) {
        this.columns = map;
    }

    @InterfaceC1166w(JSON_PROPERTY_DISPLAY)
    @InterfaceC1160r(InterfaceC1160r.a.USE_DEFAULTS)
    public void setDisplay(String str) {
        this.display = str;
    }

    @InterfaceC1166w(JSON_PROPERTY_ROWS)
    @InterfaceC1160r(InterfaceC1160r.a.USE_DEFAULTS)
    public void setRows(Map<String, LayoutGridTrack> map) {
        this.rows = map;
    }

    @InterfaceC1166w("spacing")
    @InterfaceC1160r(InterfaceC1160r.a.USE_DEFAULTS)
    public void setSpacing(String str) {
        this.spacing = str;
    }

    public LayoutGridElement spacing(String str) {
        this.spacing = str;
        return this;
    }

    @Override // com.expediagroup.p150ui.platform.mojo.protocol.model.ParentElement, com.expediagroup.p150ui.platform.mojo.protocol.model.Element
    public String toString() {
        return "class LayoutGridElement {\n    " + toIndentedString(super.toString()) + "\n    columns: " + toIndentedString(this.columns) + "\n    rows: " + toIndentedString(this.rows) + "\n    display: " + toIndentedString(this.display) + "\n    spacing: " + toIndentedString(this.spacing) + "\n    blockSize: " + toIndentedString(this.blockSize) + "\n}";
    }

    @Override // com.expediagroup.p150ui.platform.mojo.protocol.model.ParentElement, com.expediagroup.p150ui.platform.mojo.protocol.model.Element
    /* renamed from: id */
    public LayoutGridElement mo48618id(String str) {
        setId(str);
        return this;
    }

    @Override // com.expediagroup.p150ui.platform.mojo.protocol.model.ParentElement, com.expediagroup.p150ui.platform.mojo.protocol.model.Element
    public LayoutGridElement key(String str) {
        setKey(str);
        return this;
    }

    @Override // com.expediagroup.p150ui.platform.mojo.protocol.model.ParentElement, com.expediagroup.p150ui.platform.mojo.protocol.model.Element
    public LayoutGridElement name(String str) {
        setName(str);
        return this;
    }
}
