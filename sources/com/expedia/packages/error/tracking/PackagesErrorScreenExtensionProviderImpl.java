package com.expedia.packages.error.tracking;

import com.expedia.analytics.tracking.uisPrime.Component;
import com.expedia.analytics.tracking.uisPrime.ExtensionProvider;
import com.expedia.cars.utils.CarsTestingTags;
import com.expedia.flights.shared.tracking.ExtensionUtil;
import com.expediagroup.p150ui.platform.mojo.protocol.model.GraphQLAction;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: PackagesErrorScreenExtensionProviderImpl.kt */
@Metadata(m122959d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010%\n\u0002\u0018\u0002\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B7\b\u0007\u0012$\b\u0001\u0010\u0002\u001a\u001e\u0012\u0004\u0012\u00020\u0004\u0012\u0014\u0012\u0012\u0012\u0004\u0012\u00020\u0006\u0012\u0006\u0012\u0004\u0018\u00010\u0007\u0018\u00010\u00050\u0003\u0012\u0006\u0010\b\u001a\u00020\t¢\u0006\u0004\b\n\u0010\u000bJ \u0010\f\u001a\u0012\u0012\u0004\u0012\u00020\u0006\u0012\u0006\u0012\u0004\u0018\u00010\u0007\u0018\u00010\u00052\u0006\u0010\r\u001a\u00020\u0004H\u0016J\u0006\u0010\u000e\u001a\u00020\u000fR*\u0010\u0002\u001a\u001e\u0012\u0004\u0012\u00020\u0004\u0012\u0014\u0012\u0012\u0012\u0004\u0012\u00020\u0006\u0012\u0006\u0012\u0004\u0018\u00010\u0007\u0018\u00010\u00050\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0010"}, m122960d2 = {"Lcom/expedia/packages/error/tracking/PackagesErrorScreenExtensionProviderImpl;", "Lcom/expedia/analytics/tracking/uisPrime/ExtensionProvider;", GraphQLAction.JSON_PROPERTY_EXTENSIONS, "", "Lcom/expedia/analytics/tracking/uisPrime/Component;", "", "", "", "extensionUtil", "Lcom/expedia/flights/shared/tracking/ExtensionUtil;", "<init>", "(Ljava/util/Map;Lcom/expedia/flights/shared/tracking/ExtensionUtil;)V", "getExtension", CarsTestingTags.CHECKBOX_COMPONENT, "clearExtensions", "", "packages_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes6.dex */
public final class PackagesErrorScreenExtensionProviderImpl implements ExtensionProvider {
    public static final int $stable = 8;

    @NotNull
    private final ExtensionUtil extensionUtil;

    @NotNull
    private final Map<Component, Map<String, Object>> extensions;

    public PackagesErrorScreenExtensionProviderImpl(@NotNull Map<Component, Map<String, Object>> extensions, @NotNull ExtensionUtil extensionUtil) {
        Intrinsics.checkNotNullParameter(extensions, "extensions");
        Intrinsics.checkNotNullParameter(extensionUtil, "extensionUtil");
        this.extensions = extensions;
        this.extensionUtil = extensionUtil;
    }

    public final void clearExtensions() {
        this.extensions.remove(Component.PackagesErrorScreen.INSTANCE);
    }

    @Override // com.expedia.analytics.tracking.uisPrime.ExtensionProvider
    public Map<String, Object> getExtension(@NotNull Component component) {
        Intrinsics.checkNotNullParameter(component, "component");
        return this.extensionUtil.extractExtension(this.extensions.get(component));
    }
}
