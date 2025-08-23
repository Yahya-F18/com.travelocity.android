package com.expedia.legacy.utils;

import com.expedia.bookings.deeplink.PackageDeepLink;
import com.expedia.bookings.services.LocalDateTypeAdapter;
import com.expedia.bookings.services.PackageDeepLinkTypeAdapter;
import com.expedia.bookings.utils.Strings;
import com.google.gson.C19427e;
import com.google.gson.C19428f;
import com.google.gson.JsonSyntaxException;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.joda.time.LocalDate;

/* compiled from: PackagesDataUtil.kt */
@Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\b\u0007\u0018\u0000 \u00042\u00020\u0001:\u0001\u0004B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0005"}, m122960d2 = {"Lcom/expedia/legacy/utils/PackagesDataUtil;", "", "<init>", "()V", "Companion", "packages_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public final class PackagesDataUtil {
    public static final int $stable = 0;

    /* renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    /* compiled from: PackagesDataUtil.kt */
    @Metadata(m122959d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0007\u0010\bJ\r\u0010\n\u001a\u00020\t¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\f\u001a\u00020\tH\u0007¢\u0006\u0004\b\f\u0010\u000b¨\u0006\r"}, m122960d2 = {"Lcom/expedia/legacy/utils/PackagesDataUtil$Companion;", "", "<init>", "()V", "", "packageDeepLinkJSON", "Lcom/expedia/bookings/deeplink/PackageDeepLink;", "getPackageDeepLinkFromJSON", "(Ljava/lang/String;)Lcom/expedia/bookings/deeplink/PackageDeepLink;", "Lcom/google/gson/e;", "generateGsonForDeepLink", "()Lcom/google/gson/e;", "generateGson", "packages_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @JvmStatic
        @NotNull
        public final C19427e generateGson() {
            C19427e c19427eM53935c = new C19428f().m53937e(LocalDate.class, new LocalDateTypeAdapter("yyyy-MM-dd")).m53935c();
            Intrinsics.checkNotNullExpressionValue(c19427eM53935c, "create(...)");
            return c19427eM53935c;
        }

        @NotNull
        public final C19427e generateGsonForDeepLink() {
            C19427e c19427eM53935c = new C19428f().m53937e(PackageDeepLink.class, new PackageDeepLinkTypeAdapter()).m53935c();
            Intrinsics.checkNotNullExpressionValue(c19427eM53935c, "create(...)");
            return c19427eM53935c;
        }

        public final PackageDeepLink getPackageDeepLinkFromJSON(String packageDeepLinkJSON) {
            C19427e c19427eGenerateGsonForDeepLink = generateGsonForDeepLink();
            if (!Strings.isNotEmpty(packageDeepLinkJSON)) {
                return null;
            }
            try {
                return (PackageDeepLink) c19427eGenerateGsonForDeepLink.m53906l(packageDeepLinkJSON, PackageDeepLink.class);
            } catch (JsonSyntaxException unused) {
                throw new UnsupportedOperationException();
            }
        }

        private Companion() {
        }
    }

    @JvmStatic
    @NotNull
    public static final C19427e generateGson() {
        return INSTANCE.generateGson();
    }
}
