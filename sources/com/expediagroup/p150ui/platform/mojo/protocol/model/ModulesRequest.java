package com.expediagroup.p150ui.platform.mojo.protocol.model;

import aj3.InterfaceC1160r;
import aj3.InterfaceC1166w;
import aj3.InterfaceC1168y;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

@InterfaceC1168y({"modules", ModulesRequest.JSON_PROPERTY_API_LEVEL})
/* loaded from: classes6.dex */
public class ModulesRequest {
    public static final String JSON_PROPERTY_API_LEVEL = "apiLevel";
    public static final String JSON_PROPERTY_MODULES = "modules";
    private Integer apiLevel;
    private List<ModuleRequest> modules;

    private String toIndentedString(Object obj) {
        return obj == null ? "null" : obj.toString().replace("\n", "\n    ");
    }

    public ModulesRequest addModulesItem(ModuleRequest moduleRequest) {
        if (this.modules == null) {
            this.modules = new ArrayList();
        }
        this.modules.add(moduleRequest);
        return this;
    }

    public ModulesRequest apiLevel(Integer num) {
        this.apiLevel = num;
        return this;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && getClass() == obj.getClass()) {
            ModulesRequest modulesRequest = (ModulesRequest) obj;
            if (Objects.equals(this.modules, modulesRequest.modules) && Objects.equals(this.apiLevel, modulesRequest.apiLevel)) {
                return true;
            }
        }
        return false;
    }

    @InterfaceC1166w(JSON_PROPERTY_API_LEVEL)
    @InterfaceC1160r(InterfaceC1160r.a.ALWAYS)
    public Integer getApiLevel() {
        return this.apiLevel;
    }

    @InterfaceC1166w("modules")
    @InterfaceC1160r(InterfaceC1160r.a.USE_DEFAULTS)
    public List<ModuleRequest> getModules() {
        return this.modules;
    }

    public int hashCode() {
        return Objects.hash(this.modules, this.apiLevel);
    }

    public ModulesRequest modules(List<ModuleRequest> list) {
        this.modules = list;
        return this;
    }

    @InterfaceC1166w(JSON_PROPERTY_API_LEVEL)
    @InterfaceC1160r(InterfaceC1160r.a.ALWAYS)
    public void setApiLevel(Integer num) {
        this.apiLevel = num;
    }

    @InterfaceC1166w("modules")
    @InterfaceC1160r(InterfaceC1160r.a.USE_DEFAULTS)
    public void setModules(List<ModuleRequest> list) {
        this.modules = list;
    }

    public String toString() {
        return "class ModulesRequest {\n    modules: " + toIndentedString(this.modules) + "\n    apiLevel: " + toIndentedString(this.apiLevel) + "\n}";
    }
}
