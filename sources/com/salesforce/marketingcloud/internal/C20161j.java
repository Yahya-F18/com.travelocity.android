package com.salesforce.marketingcloud.internal;

import com.salesforce.marketingcloud.location.LatLon;
import com.salesforce.marketingcloud.messages.Region;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* renamed from: com.salesforce.marketingcloud.internal.j */
/* loaded from: classes11.dex */
public final class C20161j {

    /* renamed from: a */
    @NotNull
    public static final a f68784a = new a(null);

    /* renamed from: com.salesforce.marketingcloud.internal.j$a */
    public static final class a {
        private a() {
        }

        @JvmStatic
        /* renamed from: a */
        public final boolean m58112a(@NotNull Region region) {
            Intrinsics.checkNotNullParameter(region, "region");
            return region.getIsInside();
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @JvmStatic
        @NotNull
        /* renamed from: a */
        public final Region m58110a(@NotNull LatLon center, int i14) {
            Intrinsics.checkNotNullParameter(center, "center");
            return Region.INSTANCE.m280186magicFence(center, i14);
        }

        @JvmStatic
        /* renamed from: a */
        public final void m58111a(@NotNull Region region, boolean z14) {
            Intrinsics.checkNotNullParameter(region, "region");
            region.m280183isInside(z14);
        }
    }

    @JvmStatic
    /* renamed from: a */
    public static final boolean m58109a(@NotNull Region region) {
        return f68784a.m58112a(region);
    }

    @JvmStatic
    @NotNull
    /* renamed from: a */
    public static final Region m58107a(@NotNull LatLon latLon, int i14) {
        return f68784a.m58110a(latLon, i14);
    }

    @JvmStatic
    /* renamed from: a */
    public static final void m58108a(@NotNull Region region, boolean z14) {
        f68784a.m58111a(region, z14);
    }
}
