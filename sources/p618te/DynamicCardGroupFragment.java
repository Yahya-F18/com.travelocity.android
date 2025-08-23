package p618te;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import ma.InterfaceC46486m0;
import md0.vo1;
import org.jetbrains.annotations.NotNull;

/* compiled from: DynamicCardGroupFragment.kt */
@Metadata(m122959d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u0013\b\u0087\b\u0018\u00002\u00020\u0001:\u0002\u0019#B;\u0012\u000e\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0002\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0007\u0012\u000e\u0010\n\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\u000e\u001a\u00020\rHÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0011\u001a\u00020\u0010HÖ\u0001¢\u0006\u0004\b\u0011\u0010\u0012J\u001a\u0010\u0015\u001a\u00020\u00072\b\u0010\u0014\u001a\u0004\u0018\u00010\u0013HÖ\u0003¢\u0006\u0004\b\u0015\u0010\u0016R\u001f\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0019\u0010\u001aR\u0019\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0006¢\u0006\f\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u001d\u0010\u001eR\u0019\u0010\b\u001a\u0004\u0018\u00010\u00078\u0006¢\u0006\f\n\u0004\b\u001f\u0010 \u001a\u0004\b\u0017\u0010!R(\u0010\n\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\"\u0010\u0018\u0012\u0004\b$\u0010%\u001a\u0004\b#\u0010\u001a¨\u0006&"}, m122960d2 = {"Lte/s1;", "Lma/m0;", "", "Lte/s1$a;", "groupElement", "Lmd0/vo1;", "inlineJustify", "", "separator", "Lte/s1$b;", "inlineContent", "<init>", "(Ljava/util/List;Lmd0/vo1;Ljava/lang/Boolean;Ljava/util/List;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "equals", "(Ljava/lang/Object;)Z", "d", "Ljava/util/List;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Ljava/util/List;", "e", "Lmd0/vo1;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "()Lmd0/vo1;", PhoneLaunchActivity.TAG, "Ljava/lang/Boolean;", "()Ljava/lang/Boolean;", "g", "b", "getInlineContent$annotations", "()V", "virtual-agent_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: te.s1, reason: from toString */
/* loaded from: classes13.dex */
public final /* data */ class DynamicCardGroupFragment implements InterfaceC46486m0 {

    /* renamed from: d, reason: from kotlin metadata and from toString */
    public final List<GroupElement> groupElement;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    public final vo1 inlineJustify;

    /* renamed from: f, reason: from kotlin metadata and from toString */
    public final Boolean separator;

    /* renamed from: g, reason: from kotlin metadata and from toString */
    public final List<InlineContent> inlineContent;

    /* compiled from: DynamicCardGroupFragment.kt */
    @Metadata(m122959d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u000b\b\u0087\b\u0018\u00002\u00020\u0001B#\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\r\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u001a\u0010\u0011\u001a\u00020\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u000bR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0016\u0010\u0018R\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0019\u001a\u0004\b\u0013\u0010\u001a¨\u0006\u001b"}, m122960d2 = {"Lte/s1$a;", "", "", "__typename", "Lte/l1;", "dynamicCardContentFragment", "Lte/a1;", "dynamicCardCompositionFragment", "<init>", "(Ljava/lang/String;Lte/l1;Lte/a1;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "b", "Lte/l1;", "()Lte/l1;", "Lte/a1;", "()Lte/a1;", "virtual-agent_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: te.s1$a, reason: from toString */
    public static final /* data */ class GroupElement {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        public final DynamicCardContentFragment dynamicCardContentFragment;

        /* renamed from: c, reason: from kotlin metadata and from toString */
        public final DynamicCardCompositionFragment dynamicCardCompositionFragment;

        public GroupElement(@NotNull String __typename, DynamicCardContentFragment dynamicCardContentFragment, DynamicCardCompositionFragment dynamicCardCompositionFragment) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            this.__typename = __typename;
            this.dynamicCardContentFragment = dynamicCardContentFragment;
            this.dynamicCardCompositionFragment = dynamicCardCompositionFragment;
        }

        /* renamed from: a, reason: from getter */
        public final DynamicCardCompositionFragment getDynamicCardCompositionFragment() {
            return this.dynamicCardCompositionFragment;
        }

        /* renamed from: b, reason: from getter */
        public final DynamicCardContentFragment getDynamicCardContentFragment() {
            return this.dynamicCardContentFragment;
        }

        @NotNull
        /* renamed from: c, reason: from getter */
        public final String get__typename() {
            return this.__typename;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof GroupElement)) {
                return false;
            }
            GroupElement groupElement = (GroupElement) other;
            return Intrinsics.m123810e(this.__typename, groupElement.__typename) && Intrinsics.m123810e(this.dynamicCardContentFragment, groupElement.dynamicCardContentFragment) && Intrinsics.m123810e(this.dynamicCardCompositionFragment, groupElement.dynamicCardCompositionFragment);
        }

        public int hashCode() {
            int iHashCode = this.__typename.hashCode() * 31;
            DynamicCardContentFragment dynamicCardContentFragment = this.dynamicCardContentFragment;
            int iHashCode2 = (iHashCode + (dynamicCardContentFragment == null ? 0 : dynamicCardContentFragment.hashCode())) * 31;
            DynamicCardCompositionFragment dynamicCardCompositionFragment = this.dynamicCardCompositionFragment;
            return iHashCode2 + (dynamicCardCompositionFragment != null ? dynamicCardCompositionFragment.hashCode() : 0);
        }

        @NotNull
        public String toString() {
            return "GroupElement(__typename=" + this.__typename + ", dynamicCardContentFragment=" + this.dynamicCardContentFragment + ", dynamicCardCompositionFragment=" + this.dynamicCardCompositionFragment + ")";
        }
    }

    /* compiled from: DynamicCardGroupFragment.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lte/s1$b;", "", "", "__typename", "Lte/l1;", "dynamicCardContentFragment", "<init>", "(Ljava/lang/String;Lte/l1;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lte/l1;", "()Lte/l1;", "virtual-agent_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: te.s1$b, reason: from toString */
    public static final /* data */ class InlineContent {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final DynamicCardContentFragment dynamicCardContentFragment;

        public InlineContent(@NotNull String __typename, @NotNull DynamicCardContentFragment dynamicCardContentFragment) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(dynamicCardContentFragment, "dynamicCardContentFragment");
            this.__typename = __typename;
            this.dynamicCardContentFragment = dynamicCardContentFragment;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final DynamicCardContentFragment getDynamicCardContentFragment() {
            return this.dynamicCardContentFragment;
        }

        @NotNull
        /* renamed from: b, reason: from getter */
        public final String get__typename() {
            return this.__typename;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof InlineContent)) {
                return false;
            }
            InlineContent inlineContent = (InlineContent) other;
            return Intrinsics.m123810e(this.__typename, inlineContent.__typename) && Intrinsics.m123810e(this.dynamicCardContentFragment, inlineContent.dynamicCardContentFragment);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.dynamicCardContentFragment.hashCode();
        }

        @NotNull
        public String toString() {
            return "InlineContent(__typename=" + this.__typename + ", dynamicCardContentFragment=" + this.dynamicCardContentFragment + ")";
        }
    }

    public DynamicCardGroupFragment(List<GroupElement> list, vo1 vo1Var, Boolean bool, List<InlineContent> list2) {
        this.groupElement = list;
        this.inlineJustify = vo1Var;
        this.separator = bool;
        this.inlineContent = list2;
    }

    /* renamed from: a */
    public final List<GroupElement> m226141a() {
        return this.groupElement;
    }

    /* renamed from: b */
    public final List<InlineContent> m226142b() {
        return this.inlineContent;
    }

    /* renamed from: c, reason: from getter */
    public final vo1 getInlineJustify() {
        return this.inlineJustify;
    }

    /* renamed from: d, reason: from getter */
    public final Boolean getSeparator() {
        return this.separator;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof DynamicCardGroupFragment)) {
            return false;
        }
        DynamicCardGroupFragment dynamicCardGroupFragment = (DynamicCardGroupFragment) other;
        return Intrinsics.m123810e(this.groupElement, dynamicCardGroupFragment.groupElement) && this.inlineJustify == dynamicCardGroupFragment.inlineJustify && Intrinsics.m123810e(this.separator, dynamicCardGroupFragment.separator) && Intrinsics.m123810e(this.inlineContent, dynamicCardGroupFragment.inlineContent);
    }

    public int hashCode() {
        List<GroupElement> list = this.groupElement;
        int iHashCode = (list == null ? 0 : list.hashCode()) * 31;
        vo1 vo1Var = this.inlineJustify;
        int iHashCode2 = (iHashCode + (vo1Var == null ? 0 : vo1Var.hashCode())) * 31;
        Boolean bool = this.separator;
        int iHashCode3 = (iHashCode2 + (bool == null ? 0 : bool.hashCode())) * 31;
        List<InlineContent> list2 = this.inlineContent;
        return iHashCode3 + (list2 != null ? list2.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "DynamicCardGroupFragment(groupElement=" + this.groupElement + ", inlineJustify=" + this.inlineJustify + ", separator=" + this.separator + ", inlineContent=" + this.inlineContent + ")";
    }
}
