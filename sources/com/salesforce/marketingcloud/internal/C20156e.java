package com.salesforce.marketingcloud.internal;

import com.salesforce.marketingcloud.MarketingCloudConfig;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* renamed from: com.salesforce.marketingcloud.internal.e */
/* loaded from: classes11.dex */
public final class C20156e {

    /* renamed from: a */
    @NotNull
    public static final a f68780a = new a(null);

    /* renamed from: com.salesforce.marketingcloud.internal.e$a */
    public static final class a {
        private a() {
        }

        @JvmStatic
        /* renamed from: a */
        public final boolean m58078a(@NotNull MarketingCloudConfig self, @NotNull MarketingCloudConfig other) {
            Intrinsics.checkNotNullParameter(self, "self");
            Intrinsics.checkNotNullParameter(other, "other");
            return self.m280104applicationChanged(other);
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    @JvmStatic
    /* renamed from: a */
    public static final boolean m58077a(@NotNull MarketingCloudConfig marketingCloudConfig, @NotNull MarketingCloudConfig marketingCloudConfig2) {
        return f68780a.m58078a(marketingCloudConfig, marketingCloudConfig2);
    }
}
