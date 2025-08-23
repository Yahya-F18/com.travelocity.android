package com.salesforce.marketingcloud;

import com.salesforce.marketingcloud.registration.RegistrationManager;
import com.salesforce.marketingcloud.sfmcsdk.components.identity.ModuleIdentity;
import com.salesforce.marketingcloud.sfmcsdk.modules.ModuleIdentifier;
import com.salesforce.marketingcloud.storage.p158db.C20314k;
import java.util.Collection;
import java.util.HashMap;
import java.util.Map;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.TypeIntrinsics;
import org.jetbrains.annotations.NotNull;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: com.salesforce.marketingcloud.i */
/* loaded from: classes11.dex */
public final class C20151i extends ModuleIdentity {

    /* renamed from: b */
    @NotNull
    public static final a f68773b = new a(null);

    /* renamed from: c */
    private static ModuleIdentity f68774c;

    /* renamed from: a */
    @NotNull
    private final RegistrationManager f68775a;

    /* renamed from: com.salesforce.marketingcloud.i$a */
    public static final class a {
        private a() {
        }

        @JvmStatic
        /* renamed from: a */
        public final ModuleIdentity m58044a(@NotNull String applicationId, @NotNull RegistrationManager registrationManager) {
            Intrinsics.checkNotNullParameter(applicationId, "applicationId");
            Intrinsics.checkNotNullParameter(registrationManager, "registrationManager");
            if (C20151i.f68774c == null) {
                C20151i.f68774c = new C20151i(applicationId, registrationManager, null);
            }
            return C20151i.f68774c;
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    private C20151i(String str, RegistrationManager registrationManager) {
        super(ModuleIdentifier.PUSH, str);
        this.f68775a = registrationManager;
        if (registrationManager != null) {
            setProfileId(registrationManager.getContactKey());
            setInstallationId(registrationManager.getDeviceId());
            HashMap map = new HashMap();
            map.put("deviceId", registrationManager.getDeviceId());
            map.put(C20314k.a.f69536h, registrationManager.getAttributes());
            map.put(C20314k.a.f69535g, registrationManager.getTags());
            setCustomProperties(map);
        }
    }

    @Override // com.salesforce.marketingcloud.sfmcsdk.components.identity.ModuleIdentity
    @NotNull
    public JSONObject customPropertiesToJson(@NotNull Map<String, ? extends Object> customProperties) throws JSONException {
        Intrinsics.checkNotNullParameter(customProperties, "customProperties");
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("deviceId", customProperties.get("deviceId"));
            Object obj = customProperties.get(C20314k.a.f69536h);
            Intrinsics.m123813h(obj, "null cannot be cast to non-null type kotlin.collections.MutableMap<kotlin.Any?, kotlin.Any?>");
            jSONObject.put(C20314k.a.f69536h, new JSONObject(TypeIntrinsics.m123875d(obj)));
            jSONObject.put(C20314k.a.f69535g, new JSONArray((Collection) this.f68775a.getTags()));
            return jSONObject;
        } catch (Exception e14) {
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put("error", e14.getMessage());
            return jSONObject2;
        }
    }

    public /* synthetic */ C20151i(String str, RegistrationManager registrationManager, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, registrationManager);
    }

    @JvmStatic
    /* renamed from: a */
    public static final ModuleIdentity m58042a(@NotNull String str, @NotNull RegistrationManager registrationManager) {
        return f68773b.m58044a(str, registrationManager);
    }
}
