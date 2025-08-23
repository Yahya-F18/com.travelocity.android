package com.expediagroup.p150ui.platform.mojo.protocol.model;

import aj3.InterfaceC1160r;
import aj3.InterfaceC1166w;
import aj3.InterfaceC1168y;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

@InterfaceC1168y({"count", "list"})
/* loaded from: classes6.dex */
public class LayoutGridTrack {
    public static final String JSON_PROPERTY_COUNT = "count";
    public static final String JSON_PROPERTY_LIST = "list";
    private List<String> _list;
    private Integer count;

    private String toIndentedString(Object obj) {
        return obj == null ? "null" : obj.toString().replace("\n", "\n    ");
    }

    public LayoutGridTrack _list(List<String> list) {
        this._list = list;
        return this;
    }

    public LayoutGridTrack addListItem(String str) {
        if (this._list == null) {
            this._list = new ArrayList();
        }
        this._list.add(str);
        return this;
    }

    public LayoutGridTrack count(Integer num) {
        this.count = num;
        return this;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && getClass() == obj.getClass()) {
            LayoutGridTrack layoutGridTrack = (LayoutGridTrack) obj;
            if (Objects.equals(this.count, layoutGridTrack.count) && Objects.equals(this._list, layoutGridTrack._list)) {
                return true;
            }
        }
        return false;
    }

    @InterfaceC1166w("count")
    @InterfaceC1160r(InterfaceC1160r.a.USE_DEFAULTS)
    public Integer getCount() {
        return this.count;
    }

    @InterfaceC1166w("list")
    @InterfaceC1160r(InterfaceC1160r.a.USE_DEFAULTS)
    public List<String> getList() {
        return this._list;
    }

    public int hashCode() {
        return Objects.hash(this.count, this._list);
    }

    @InterfaceC1166w("count")
    @InterfaceC1160r(InterfaceC1160r.a.USE_DEFAULTS)
    public void setCount(Integer num) {
        this.count = num;
    }

    @InterfaceC1166w("list")
    @InterfaceC1160r(InterfaceC1160r.a.USE_DEFAULTS)
    public void setList(List<String> list) {
        this._list = list;
    }

    public String toString() {
        return "class LayoutGridTrack {\n    count: " + toIndentedString(this.count) + "\n    _list: " + toIndentedString(this._list) + "\n}";
    }
}
