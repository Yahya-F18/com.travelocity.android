package com.expedia.bookings.androidcommon.filters.viewmodel;

import com.expedia.bookings.androidcommon.mojo.adapters.extension.share.MJExtensionShareKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.PillElement;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import vt3.C78332b;

/* compiled from: ToggleButtonViewModel.kt */
@Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0007\u0018\u00002\u00020\u0001B1\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0007\u0012\u0006\u0010\t\u001a\u00020\u0005¢\u0006\u0004\b\n\u0010\u000bR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\f\u001a\u0004\b\r\u0010\u000eR\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0004\u0010\f\u001a\u0004\b\u000f\u0010\u000eR\u0017\u0010\u0006\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012R\u0019\u0010\b\u001a\u0004\u0018\u00010\u00078\u0006¢\u0006\f\n\u0004\b\b\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015R\u0017\u0010\t\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\t\u0010\u0010\u001a\u0004\b\t\u0010\u0012R%\u0010\u0018\u001a\u0010\u0012\f\u0012\n \u0017*\u0004\u0018\u00010\u00050\u00050\u00168\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u001a\u0010\u001b¨\u0006\u001c"}, m122960d2 = {"Lcom/expedia/bookings/androidcommon/filters/viewmodel/ToggleButtonViewModel;", "", "", PillElement.JSON_PROPERTY_LABEL, "subLabel", "", "enabled", "", MJExtensionShareKt.SHARE_TRIP_ICON_ID, "isStacked", "<init>", "(Ljava/lang/String;Ljava/lang/String;ZLjava/lang/Integer;Z)V", "Ljava/lang/String;", "getLabel", "()Ljava/lang/String;", "getSubLabel", "Z", "getEnabled", "()Z", "Ljava/lang/Integer;", "getIconId", "()Ljava/lang/Integer;", "Lvt3/b;", "kotlin.jvm.PlatformType", "selectedState", "Lvt3/b;", "getSelectedState", "()Lvt3/b;", "AndroidCommon_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes3.dex */
public final class ToggleButtonViewModel {
    public static final int $stable = 8;
    private final boolean enabled;
    private final Integer iconId;
    private final boolean isStacked;

    @NotNull
    private final String label;

    @NotNull
    private final C78332b<Boolean> selectedState;

    @NotNull
    private final String subLabel;

    public ToggleButtonViewModel(@NotNull String label, @NotNull String subLabel, boolean z14, Integer num, boolean z15) {
        Intrinsics.checkNotNullParameter(label, "label");
        Intrinsics.checkNotNullParameter(subLabel, "subLabel");
        this.label = label;
        this.subLabel = subLabel;
        this.enabled = z14;
        this.iconId = num;
        this.isStacked = z15;
        C78332b<Boolean> c78332bM246056c = C78332b.m246056c();
        Intrinsics.checkNotNullExpressionValue(c78332bM246056c, "create(...)");
        this.selectedState = c78332bM246056c;
    }

    public final boolean getEnabled() {
        return this.enabled;
    }

    public final Integer getIconId() {
        return this.iconId;
    }

    @NotNull
    public final String getLabel() {
        return this.label;
    }

    @NotNull
    public final C78332b<Boolean> getSelectedState() {
        return this.selectedState;
    }

    @NotNull
    public final String getSubLabel() {
        return this.subLabel;
    }

    /* renamed from: isStacked, reason: from getter */
    public final boolean getIsStacked() {
        return this.isStacked;
    }
}
