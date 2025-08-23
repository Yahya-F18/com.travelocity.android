package com.expedia.p125lx.infosite.activityinfo;

import com.expedia.p125lx.infosite.expandableinfo.IconWithDescription;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: ActivityContent.kt */
@Metadata(m122959d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b7\u0018\u00002\u00020\u0001:\u0002\u0004\u0005B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0002\u0006\u0007¨\u0006\b"}, m122960d2 = {"Lcom/expedia/lx/infosite/activityinfo/Content;", "", "<init>", "()V", "DescriptiveInfo", "EnlistedInfo", "Lcom/expedia/lx/infosite/activityinfo/Content$DescriptiveInfo;", "Lcom/expedia/lx/infosite/activityinfo/Content$EnlistedInfo;", "lx_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public abstract class Content {
    public static final int $stable = 0;

    /* compiled from: ActivityContent.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0003J\t\u0010\u000e\u001a\u00020\u000fHÖ\u0001J\t\u0010\u0010\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0011"}, m122960d2 = {"Lcom/expedia/lx/infosite/activityinfo/Content$DescriptiveInfo;", "Lcom/expedia/lx/infosite/activityinfo/Content;", "description", "", "<init>", "(Ljava/lang/String;)V", "getDescription", "()Ljava/lang/String;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "lx_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final /* data */ class DescriptiveInfo extends Content {
        public static final int $stable = 0;

        @NotNull
        private final String description;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public DescriptiveInfo(@NotNull String description) {
            super(null);
            Intrinsics.checkNotNullParameter(description, "description");
            this.description = description;
        }

        public static /* synthetic */ DescriptiveInfo copy$default(DescriptiveInfo descriptiveInfo, String str, int i14, Object obj) {
            if ((i14 & 1) != 0) {
                str = descriptiveInfo.description;
            }
            return descriptiveInfo.copy(str);
        }

        @NotNull
        /* renamed from: component1, reason: from getter */
        public final String getDescription() {
            return this.description;
        }

        @NotNull
        public final DescriptiveInfo copy(@NotNull String description) {
            Intrinsics.checkNotNullParameter(description, "description");
            return new DescriptiveInfo(description);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof DescriptiveInfo) && Intrinsics.m123810e(this.description, ((DescriptiveInfo) other).description);
        }

        @NotNull
        public final String getDescription() {
            return this.description;
        }

        public int hashCode() {
            return this.description.hashCode();
        }

        @NotNull
        public String toString() {
            return "DescriptiveInfo(description=" + this.description + ")";
        }
    }

    /* compiled from: ActivityContent.kt */
    @Metadata(m122959d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u001f\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0006¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\t\u0010\u000e\u001a\u00020\u0006HÆ\u0003J#\u0010\u000f\u001a\u00020\u00002\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u0006HÆ\u0001J\u0013\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u0013HÖ\u0003J\t\u0010\u0014\u001a\u00020\u0015HÖ\u0001J\t\u0010\u0016\u001a\u00020\u0004HÖ\u0001R\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\f¨\u0006\u0017"}, m122960d2 = {"Lcom/expedia/lx/infosite/activityinfo/Content$EnlistedInfo;", "Lcom/expedia/lx/infosite/activityinfo/Content;", "infoList", "", "", "infoIcon", "Lcom/expedia/lx/infosite/expandableinfo/IconWithDescription;", "<init>", "(Ljava/util/List;Lcom/expedia/lx/infosite/expandableinfo/IconWithDescription;)V", "getInfoList", "()Ljava/util/List;", "getInfoIcon", "()Lcom/expedia/lx/infosite/expandableinfo/IconWithDescription;", "component1", "component2", "copy", "equals", "", "other", "", "hashCode", "", "toString", "lx_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final /* data */ class EnlistedInfo extends Content {
        public static final int $stable = 8;

        @NotNull
        private final IconWithDescription infoIcon;

        @NotNull
        private final List<String> infoList;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public EnlistedInfo(@NotNull List<String> infoList, @NotNull IconWithDescription infoIcon) {
            super(null);
            Intrinsics.checkNotNullParameter(infoList, "infoList");
            Intrinsics.checkNotNullParameter(infoIcon, "infoIcon");
            this.infoList = infoList;
            this.infoIcon = infoIcon;
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ EnlistedInfo copy$default(EnlistedInfo enlistedInfo, List list, IconWithDescription iconWithDescription, int i14, Object obj) {
            if ((i14 & 1) != 0) {
                list = enlistedInfo.infoList;
            }
            if ((i14 & 2) != 0) {
                iconWithDescription = enlistedInfo.infoIcon;
            }
            return enlistedInfo.copy(list, iconWithDescription);
        }

        @NotNull
        public final List<String> component1() {
            return this.infoList;
        }

        @NotNull
        /* renamed from: component2, reason: from getter */
        public final IconWithDescription getInfoIcon() {
            return this.infoIcon;
        }

        @NotNull
        public final EnlistedInfo copy(@NotNull List<String> infoList, @NotNull IconWithDescription infoIcon) {
            Intrinsics.checkNotNullParameter(infoList, "infoList");
            Intrinsics.checkNotNullParameter(infoIcon, "infoIcon");
            return new EnlistedInfo(infoList, infoIcon);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof EnlistedInfo)) {
                return false;
            }
            EnlistedInfo enlistedInfo = (EnlistedInfo) other;
            return Intrinsics.m123810e(this.infoList, enlistedInfo.infoList) && Intrinsics.m123810e(this.infoIcon, enlistedInfo.infoIcon);
        }

        @NotNull
        public final IconWithDescription getInfoIcon() {
            return this.infoIcon;
        }

        @NotNull
        public final List<String> getInfoList() {
            return this.infoList;
        }

        public int hashCode() {
            return (this.infoList.hashCode() * 31) + this.infoIcon.hashCode();
        }

        @NotNull
        public String toString() {
            return "EnlistedInfo(infoList=" + this.infoList + ", infoIcon=" + this.infoIcon + ")";
        }

        public /* synthetic */ EnlistedInfo(List list, IconWithDescription iconWithDescription, int i14, DefaultConstructorMarker defaultConstructorMarker) {
            this(list, (i14 & 2) != 0 ? new IconWithDescription(0, 0, 0, 7, null) : iconWithDescription);
        }
    }

    public /* synthetic */ Content(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    private Content() {
    }
}
