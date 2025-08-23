package com.expedia.profile.utils;

import com.expedia.profile.jacoco.NoTestCoverageGenerated;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import nd3.EnumC54971t;
import org.jetbrains.annotations.NotNull;

/* compiled from: ToolbarOptions.kt */
@NoTestCoverageGenerated
@Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\n\u0010\u000bJ$\u0010\f\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u0004HÆ\u0001¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000e\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u000e\u0010\tJ\u0010\u0010\u0010\u001a\u00020\u000fHÖ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u001a\u0010\u0014\u001a\u00020\u00132\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0014\u0010\u0015R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0016\u001a\u0004\b\u0017\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u0018\u001a\u0004\b\u0019\u0010\u000b¨\u0006\u001a"}, m122960d2 = {"Lcom/expedia/profile/utils/ToolbarOptions;", "", "", "contentDescription", "Lnd3/t;", "navIcon", "<init>", "(Ljava/lang/String;Lnd3/t;)V", "component1", "()Ljava/lang/String;", "component2", "()Lnd3/t;", "copy", "(Ljava/lang/String;Lnd3/t;)Lcom/expedia/profile/utils/ToolbarOptions;", "toString", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "getContentDescription", "Lnd3/t;", "getNavIcon", "profile_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes6.dex */
public final /* data */ class ToolbarOptions {
    public static final int $stable = 0;

    @NotNull
    private final String contentDescription;

    @NotNull
    private final EnumC54971t navIcon;

    public ToolbarOptions(@NotNull String contentDescription, @NotNull EnumC54971t navIcon) {
        Intrinsics.checkNotNullParameter(contentDescription, "contentDescription");
        Intrinsics.checkNotNullParameter(navIcon, "navIcon");
        this.contentDescription = contentDescription;
        this.navIcon = navIcon;
    }

    public static /* synthetic */ ToolbarOptions copy$default(ToolbarOptions toolbarOptions, String str, EnumC54971t enumC54971t, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            str = toolbarOptions.contentDescription;
        }
        if ((i14 & 2) != 0) {
            enumC54971t = toolbarOptions.navIcon;
        }
        return toolbarOptions.copy(str, enumC54971t);
    }

    @NotNull
    /* renamed from: component1, reason: from getter */
    public final String getContentDescription() {
        return this.contentDescription;
    }

    @NotNull
    /* renamed from: component2, reason: from getter */
    public final EnumC54971t getNavIcon() {
        return this.navIcon;
    }

    @NotNull
    public final ToolbarOptions copy(@NotNull String contentDescription, @NotNull EnumC54971t navIcon) {
        Intrinsics.checkNotNullParameter(contentDescription, "contentDescription");
        Intrinsics.checkNotNullParameter(navIcon, "navIcon");
        return new ToolbarOptions(contentDescription, navIcon);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ToolbarOptions)) {
            return false;
        }
        ToolbarOptions toolbarOptions = (ToolbarOptions) other;
        return Intrinsics.m123810e(this.contentDescription, toolbarOptions.contentDescription) && this.navIcon == toolbarOptions.navIcon;
    }

    @NotNull
    public final String getContentDescription() {
        return this.contentDescription;
    }

    @NotNull
    public final EnumC54971t getNavIcon() {
        return this.navIcon;
    }

    public int hashCode() {
        return (this.contentDescription.hashCode() * 31) + this.navIcon.hashCode();
    }

    @NotNull
    public String toString() {
        return "ToolbarOptions(contentDescription=" + this.contentDescription + ", navIcon=" + this.navIcon + ")";
    }
}
