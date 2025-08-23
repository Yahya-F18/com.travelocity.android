package com.salesforce.marketingcloud.internal;

import com.salesforce.marketingcloud.registration.Registration;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.json.JSONObject;

/* renamed from: com.salesforce.marketingcloud.internal.k */
/* loaded from: classes11.dex */
public final class C20162k {

    /* renamed from: a */
    @NotNull
    public static final a f68785a = new a(null);

    /* renamed from: com.salesforce.marketingcloud.internal.k$a */
    public static final class a {
        private a() {
        }

        @JvmStatic
        @NotNull
        /* renamed from: a */
        public final Registration m58118a(@NotNull JSONObject json) {
            Intrinsics.checkNotNullParameter(json, "json");
            return new Registration(json);
        }

        @JvmStatic
        @NotNull
        /* renamed from: b */
        public final JSONObject m58120b(@NotNull Registration registration) {
            Intrinsics.checkNotNullParameter(registration, "registration");
            return registration.toJson$sdk_release();
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @JvmStatic
        /* renamed from: a */
        public final int m58117a(@NotNull Registration registration) {
            Intrinsics.checkNotNullParameter(registration, "registration");
            return registration.getId();
        }

        @JvmStatic
        /* renamed from: a */
        public final void m58119a(@NotNull Registration registration, int i14) {
            Intrinsics.checkNotNullParameter(registration, "registration");
            registration.setId$sdk_release(i14);
        }
    }

    @JvmStatic
    @NotNull
    /* renamed from: a */
    public static final Registration m58114a(@NotNull JSONObject jSONObject) {
        return f68785a.m58118a(jSONObject);
    }

    @JvmStatic
    @NotNull
    /* renamed from: b */
    public static final JSONObject m58116b(@NotNull Registration registration) {
        return f68785a.m58120b(registration);
    }

    @JvmStatic
    /* renamed from: a */
    public static final int m58113a(@NotNull Registration registration) {
        return f68785a.m58117a(registration);
    }

    @JvmStatic
    /* renamed from: a */
    public static final void m58115a(@NotNull Registration registration, int i14) {
        f68785a.m58119a(registration, i14);
    }
}
