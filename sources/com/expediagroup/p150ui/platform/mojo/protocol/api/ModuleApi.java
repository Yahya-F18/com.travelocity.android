package com.expediagroup.p150ui.platform.mojo.protocol.api;

import com.expediagroup.p150ui.platform.mojo.protocol.invoker.ApiClient;
import com.expediagroup.p150ui.platform.mojo.protocol.model.ModulesRequest;
import com.expediagroup.p150ui.platform.mojo.protocol.model.ModulesResponse;
import com.fasterxml.jackson.core.type.AbstractC18755b;
import java.io.IOException;
import java.io.InputStream;
import java.util.Collection;
import java.util.HashMap;
import java.util.Map;
import jm3.C37323f;
import yt3.AbstractC86108b;

/* loaded from: classes6.dex */
public class ModuleApi {
    private ApiClient apiClient;

    public ModuleApi() {
        this(new ApiClient());
    }

    public ApiClient getApiClient() {
        return this.apiClient;
    }

    public ModulesResponse platformTemplateModulePost(String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, String str10, String str11, String str12, String str13, String str14, String str15, String str16, String str17, String str18, String str19, ModulesRequest modulesRequest) throws IOException {
        C37323f c37323fPlatformTemplateModulePostForHttpResponse = platformTemplateModulePostForHttpResponse(str, str2, str3, str4, str5, str6, str7, str8, str9, str10, str11, str12, str13, str14, str15, str16, str17, str18, str19, modulesRequest);
        return (ModulesResponse) this.apiClient.getObjectMapper().m104109I(c37323fPlatformTemplateModulePostForHttpResponse.m111563a(), new AbstractC18755b<ModulesResponse>() { // from class: com.expediagroup.ui.platform.mojo.protocol.api.ModuleApi.1
        });
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C37323f platformTemplateModulePostForHttpResponse(String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, String str10, String str11, String str12, String str13, String str14, String str15, String str16, String str17, String str18, String str19, ModulesRequest modulesRequest) throws IOException {
        AbstractC86108b.m270369a(this.apiClient.getBasePath() + "/platform/template/module");
        if (str != 0) {
            if (str instanceof Collection) {
                ((Collection) str).toArray();
                throw null;
            }
            if (!(str instanceof Object[])) {
                throw null;
            }
            throw null;
        }
        if (str2 != 0) {
            if (str2 instanceof Collection) {
                ((Collection) str2).toArray();
                throw null;
            }
            if (!(str2 instanceof Object[])) {
                throw null;
            }
            throw null;
        }
        if (str3 != 0) {
            if (str3 instanceof Collection) {
                ((Collection) str3).toArray();
                throw null;
            }
            if (!(str3 instanceof Object[])) {
                throw null;
            }
            throw null;
        }
        if (str4 != 0) {
            if (str4 instanceof Collection) {
                ((Collection) str4).toArray();
                throw null;
            }
            if (!(str4 instanceof Object[])) {
                throw null;
            }
            throw null;
        }
        if (str5 != 0) {
            if (str5 instanceof Collection) {
                ((Collection) str5).toArray();
                throw null;
            }
            if (!(str5 instanceof Object[])) {
                throw null;
            }
            throw null;
        }
        if (str6 != 0) {
            if (str6 instanceof Collection) {
                ((Collection) str6).toArray();
                throw null;
            }
            if (!(str6 instanceof Object[])) {
                throw null;
            }
            throw null;
        }
        if (str7 != 0) {
            if (str7 instanceof Collection) {
                ((Collection) str7).toArray();
                throw null;
            }
            if (!(str7 instanceof Object[])) {
                throw null;
            }
            throw null;
        }
        str8.getClass();
        if (str8 instanceof Collection) {
            ((Collection) str8).toArray();
            throw null;
        }
        if (!(str8 instanceof Object[])) {
            throw null;
        }
        throw null;
    }

    public void setApiClient(ApiClient apiClient) {
        this.apiClient = apiClient;
    }

    public ModuleApi(ApiClient apiClient) {
        this.apiClient = apiClient;
    }

    public ModulesResponse platformTemplateModulePost(ModulesRequest modulesRequest, Map<String, Object> map) throws IOException {
        C37323f c37323fPlatformTemplateModulePostForHttpResponse = platformTemplateModulePostForHttpResponse(modulesRequest, map);
        return (ModulesResponse) this.apiClient.getObjectMapper().m104109I(c37323fPlatformTemplateModulePostForHttpResponse.m111563a(), new AbstractC18755b<ModulesResponse>() { // from class: com.expediagroup.ui.platform.mojo.protocol.api.ModuleApi.2
        });
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C37323f platformTemplateModulePostForHttpResponse(String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, String str10, String str11, String str12, String str13, String str14, String str15, String str16, String str17, String str18, String str19, InputStream inputStream, String str20) throws IOException {
        AbstractC86108b.m270369a(this.apiClient.getBasePath() + "/platform/template/module");
        if (str != 0) {
            if (!(str instanceof Collection)) {
                if (str instanceof Object[]) {
                    throw null;
                }
                throw null;
            }
            ((Collection) str).toArray();
            throw null;
        }
        if (str2 != 0) {
            if (!(str2 instanceof Collection)) {
                if (str2 instanceof Object[]) {
                    throw null;
                }
                throw null;
            }
            ((Collection) str2).toArray();
            throw null;
        }
        if (str3 != 0) {
            if (!(str3 instanceof Collection)) {
                if (str3 instanceof Object[]) {
                    throw null;
                }
                throw null;
            }
            ((Collection) str3).toArray();
            throw null;
        }
        if (str4 != 0) {
            if (!(str4 instanceof Collection)) {
                if (str4 instanceof Object[]) {
                    throw null;
                }
                throw null;
            }
            ((Collection) str4).toArray();
            throw null;
        }
        if (str5 != 0) {
            if (!(str5 instanceof Collection)) {
                if (str5 instanceof Object[]) {
                    throw null;
                }
                throw null;
            }
            ((Collection) str5).toArray();
            throw null;
        }
        if (str6 != 0) {
            if (!(str6 instanceof Collection)) {
                if (str6 instanceof Object[]) {
                    throw null;
                }
                throw null;
            }
            ((Collection) str6).toArray();
            throw null;
        }
        if (str7 != 0) {
            if (!(str7 instanceof Collection)) {
                if (str7 instanceof Object[]) {
                    throw null;
                }
                throw null;
            }
            ((Collection) str7).toArray();
            throw null;
        }
        str8.getClass();
        if (!(str8 instanceof Collection)) {
            if (str8 instanceof Object[]) {
                throw null;
            }
            throw null;
        }
        ((Collection) str8).toArray();
        throw null;
    }

    public C37323f platformTemplateModulePostForHttpResponse(ModulesRequest modulesRequest, Map<String, Object> map) throws IOException {
        AbstractC86108b.m270369a(this.apiClient.getBasePath() + "/platform/template/module");
        for (Map.Entry entry : (map == null ? new HashMap() : new HashMap(map)).entrySet()) {
            String str = (String) entry.getKey();
            Object value = entry.getValue();
            if (str != null && value != null) {
                if (!(value instanceof Collection)) {
                    if (value instanceof Object[]) {
                        throw null;
                    }
                    throw null;
                }
                ((Collection) value).toArray();
                throw null;
            }
        }
        throw null;
    }
}
