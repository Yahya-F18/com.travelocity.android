package com.expedia.p125lx.infosite.expandableinfo;

import com.expediagroup.p150ui.platform.mojo.protocol.model.IconElement;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: ExpandableInfo.kt */
@Metadata(m122959d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\u000f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00030\u0005HÆ\u0003J\t\u0010\u0012\u001a\u00020\u0007HÆ\u0003J-\u0010\u0013\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u0007HÆ\u0001J\u0013\u0010\u0014\u001a\u00020\u00152\b\u0010\u0016\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0017\u001a\u00020\u0018HÖ\u0001J\t\u0010\u0019\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0017\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0005¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u001a"}, m122960d2 = {"Lcom/expedia/lx/infosite/expandableinfo/ExpandableInfo;", "", "title", "", "infoList", "", IconElement.JSON_PROPERTY_ICON, "Lcom/expedia/lx/infosite/expandableinfo/IconWithDescription;", "<init>", "(Ljava/lang/String;Ljava/util/List;Lcom/expedia/lx/infosite/expandableinfo/IconWithDescription;)V", "getTitle", "()Ljava/lang/String;", "getInfoList", "()Ljava/util/List;", "getIcon", "()Lcom/expedia/lx/infosite/expandableinfo/IconWithDescription;", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", "toString", "lx_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public final /* data */ class ExpandableInfo {
    public static final int $stable = 8;

    @NotNull
    private final IconWithDescription icon;

    @NotNull
    private final List<String> infoList;

    @NotNull
    private final String title;

    public ExpandableInfo(@NotNull String title, @NotNull List<String> infoList, @NotNull IconWithDescription icon) {
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(infoList, "infoList");
        Intrinsics.checkNotNullParameter(icon, "icon");
        this.title = title;
        this.infoList = infoList;
        this.icon = icon;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ ExpandableInfo copy$default(ExpandableInfo expandableInfo, String str, List list, IconWithDescription iconWithDescription, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            str = expandableInfo.title;
        }
        if ((i14 & 2) != 0) {
            list = expandableInfo.infoList;
        }
        if ((i14 & 4) != 0) {
            iconWithDescription = expandableInfo.icon;
        }
        return expandableInfo.copy(str, list, iconWithDescription);
    }

    @NotNull
    /* renamed from: component1, reason: from getter */
    public final String getTitle() {
        return this.title;
    }

    @NotNull
    public final List<String> component2() {
        return this.infoList;
    }

    @NotNull
    /* renamed from: component3, reason: from getter */
    public final IconWithDescription getIcon() {
        return this.icon;
    }

    @NotNull
    public final ExpandableInfo copy(@NotNull String title, @NotNull List<String> infoList, @NotNull IconWithDescription icon) {
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(infoList, "infoList");
        Intrinsics.checkNotNullParameter(icon, "icon");
        return new ExpandableInfo(title, infoList, icon);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ExpandableInfo)) {
            return false;
        }
        ExpandableInfo expandableInfo = (ExpandableInfo) other;
        return Intrinsics.m123810e(this.title, expandableInfo.title) && Intrinsics.m123810e(this.infoList, expandableInfo.infoList) && Intrinsics.m123810e(this.icon, expandableInfo.icon);
    }

    @NotNull
    public final IconWithDescription getIcon() {
        return this.icon;
    }

    @NotNull
    public final List<String> getInfoList() {
        return this.infoList;
    }

    @NotNull
    public final String getTitle() {
        return this.title;
    }

    public int hashCode() {
        return (((this.title.hashCode() * 31) + this.infoList.hashCode()) * 31) + this.icon.hashCode();
    }

    @NotNull
    public String toString() {
        return "ExpandableInfo(title=" + this.title + ", infoList=" + this.infoList + ", icon=" + this.icon + ")";
    }

    public /* synthetic */ ExpandableInfo(String str, List list, IconWithDescription iconWithDescription, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, list, (i14 & 4) != 0 ? new IconWithDescription(0, 0, 0, 7, null) : iconWithDescription);
    }
}
