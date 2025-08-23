package com.expedia.search.utils;

import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* compiled from: SearchFormLogHelper.kt */
@Metadata(m122959d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0006\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u000b"}, m122960d2 = {"Lcom/expedia/search/utils/PackageEvent;", "", "<init>", "()V", "RENDER_FORM", "", "FALLBACK_LOADED", "NAVIGATION_ITEM_CLICK", "PACKAGE_TYPE_CHANGED", "NEW_SEARCH_PARAMS_EWE", "NEW_SEARCH_PARAMS_SHARED_UI", "search_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes6.dex */
public final class PackageEvent {
    public static final int $stable = 0;

    @NotNull
    public static final String FALLBACK_LOADED = "OnFallbackLoaded";

    @NotNull
    public static final PackageEvent INSTANCE = new PackageEvent();

    @NotNull
    public static final String NAVIGATION_ITEM_CLICK = "OnNavigationItemClick";

    @NotNull
    public static final String NEW_SEARCH_PARAMS_EWE = "OnNewSearchParamsEwe";

    @NotNull
    public static final String NEW_SEARCH_PARAMS_SHARED_UI = "OnNewSearchParamsSharedUi";

    @NotNull
    public static final String PACKAGE_TYPE_CHANGED = "OnPackageTypeChanged";

    @NotNull
    public static final String RENDER_FORM = "RenderPackagesSearchForm";

    private PackageEvent() {
    }
}
