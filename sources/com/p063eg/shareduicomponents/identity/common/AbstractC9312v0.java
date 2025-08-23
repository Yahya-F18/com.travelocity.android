package com.p063eg.shareduicomponents.identity.common;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import p191dw.RegulationsFooterBlock;
import p251fw.IdentityStandardLink;

/* compiled from: HorizontalLinkListItems.kt */
@Metadata(m122959d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b7\u0018\u00002\u00020\u0001:\u0002\u0004\u0005B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0002\u0006\u0007¨\u0006\b"}, m122960d2 = {"Lcom/eg/shareduicomponents/identity/common/v0;", "", "<init>", "()V", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "b", "Lcom/eg/shareduicomponents/identity/common/v0$a;", "Lcom/eg/shareduicomponents/identity/common/v0$b;", "identity_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: com.eg.shareduicomponents.identity.common.v0 */
/* loaded from: classes19.dex */
public abstract class AbstractC9312v0 {

    /* compiled from: HorizontalLinkListItems.kt */
    @Metadata(m122959d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\t\b\u0087\b\u0018\u00002\u00020\u0001B!\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\u000e\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\r\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u001a\u0010\u0012\u001a\u00020\u00112\b\u0010\u0010\u001a\u0004\u0018\u00010\u000fHÖ\u0003¢\u0006\u0004\b\u0012\u0010\u0013R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017R\u001f\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0018\u001a\u0004\b\u0014\u0010\u0019¨\u0006\u001a"}, m122960d2 = {"Lcom/eg/shareduicomponents/identity/common/v0$a;", "Lcom/eg/shareduicomponents/identity/common/v0;", "Lfw/l6$b;", "link", "", "Lfw/l6$a;", "interactionAnalytics", "<init>", "(Lfw/l6$b;Ljava/util/List;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lfw/l6$b;", "b", "()Lfw/l6$b;", "Ljava/util/List;", "()Ljava/util/List;", "identity_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: com.eg.shareduicomponents.identity.common.v0$a, reason: from toString */
    public static final /* data */ class LinkItem extends AbstractC9312v0 {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        public final IdentityStandardLink.Link link;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        public final List<IdentityStandardLink.InteractionAnalytic> interactionAnalytics;

        public LinkItem(IdentityStandardLink.Link link, List<IdentityStandardLink.InteractionAnalytic> list) {
            super(null);
            this.link = link;
            this.interactionAnalytics = list;
        }

        /* renamed from: a */
        public final List<IdentityStandardLink.InteractionAnalytic> m36569a() {
            return this.interactionAnalytics;
        }

        /* renamed from: b, reason: from getter */
        public final IdentityStandardLink.Link getLink() {
            return this.link;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof LinkItem)) {
                return false;
            }
            LinkItem linkItem = (LinkItem) other;
            return Intrinsics.m123810e(this.link, linkItem.link) && Intrinsics.m123810e(this.interactionAnalytics, linkItem.interactionAnalytics);
        }

        public int hashCode() {
            IdentityStandardLink.Link link = this.link;
            int iHashCode = (link == null ? 0 : link.hashCode()) * 31;
            List<IdentityStandardLink.InteractionAnalytic> list = this.interactionAnalytics;
            return iHashCode + (list != null ? list.hashCode() : 0);
        }

        @NotNull
        public String toString() {
            return "LinkItem(link=" + this.link + ", interactionAnalytics=" + this.interactionAnalytics + ")";
        }
    }

    /* compiled from: HorizontalLinkListItems.kt */
    @Metadata(m122959d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\f\b\u0087\b\u0018\u00002\u00020\u0001B;\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\u000e\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u0006\u0012\u000e\u0010\t\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u0006¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\f\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000f\u001a\u00020\u000eHÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u001a\u0010\u0014\u001a\u00020\u00132\b\u0010\u0012\u001a\u0004\u0018\u00010\u0011HÖ\u0003¢\u0006\u0004\b\u0014\u0010\u0015R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0018\u0010\rR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u0019\u0010\u001bR\u001f\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u001c\u001a\u0004\b\u0016\u0010\u001dR\u001f\u0010\t\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\u001e\u0010\u001c\u001a\u0004\b\u001e\u0010\u001d¨\u0006\u001f"}, m122960d2 = {"Lcom/eg/shareduicomponents/identity/common/v0$b;", "Lcom/eg/shareduicomponents/identity/common/v0;", "", "heading", "Ldw/u8$c;", "egdsSheet", "", "contentList", "Ldw/u8$d;", "interactionAnalytics", "<init>", "(Ljava/lang/String;Ldw/u8$c;Ljava/util/List;Ljava/util/List;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "b", "Ldw/u8$c;", "()Ldw/u8$c;", "Ljava/util/List;", "()Ljava/util/List;", "d", "identity_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: com.eg.shareduicomponents.identity.common.v0$b, reason: from toString */
    public static final /* data */ class SheetItem extends AbstractC9312v0 {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        public final String heading;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        public final RegulationsFooterBlock.EgdsSheet egdsSheet;

        /* renamed from: c, reason: from kotlin metadata and from toString */
        public final List<String> contentList;

        /* renamed from: d, reason: from kotlin metadata and from toString */
        public final List<RegulationsFooterBlock.InteractionAnalytic> interactionAnalytics;

        public SheetItem(String str, RegulationsFooterBlock.EgdsSheet egdsSheet, List<String> list, List<RegulationsFooterBlock.InteractionAnalytic> list2) {
            super(null);
            this.heading = str;
            this.egdsSheet = egdsSheet;
            this.contentList = list;
            this.interactionAnalytics = list2;
        }

        /* renamed from: a */
        public final List<String> m36571a() {
            return this.contentList;
        }

        /* renamed from: b, reason: from getter */
        public final RegulationsFooterBlock.EgdsSheet getEgdsSheet() {
            return this.egdsSheet;
        }

        /* renamed from: c, reason: from getter */
        public final String getHeading() {
            return this.heading;
        }

        /* renamed from: d */
        public final List<RegulationsFooterBlock.InteractionAnalytic> m36574d() {
            return this.interactionAnalytics;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof SheetItem)) {
                return false;
            }
            SheetItem sheetItem = (SheetItem) other;
            return Intrinsics.m123810e(this.heading, sheetItem.heading) && Intrinsics.m123810e(this.egdsSheet, sheetItem.egdsSheet) && Intrinsics.m123810e(this.contentList, sheetItem.contentList) && Intrinsics.m123810e(this.interactionAnalytics, sheetItem.interactionAnalytics);
        }

        public int hashCode() {
            String str = this.heading;
            int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
            RegulationsFooterBlock.EgdsSheet egdsSheet = this.egdsSheet;
            int iHashCode2 = (iHashCode + (egdsSheet == null ? 0 : egdsSheet.hashCode())) * 31;
            List<String> list = this.contentList;
            int iHashCode3 = (iHashCode2 + (list == null ? 0 : list.hashCode())) * 31;
            List<RegulationsFooterBlock.InteractionAnalytic> list2 = this.interactionAnalytics;
            return iHashCode3 + (list2 != null ? list2.hashCode() : 0);
        }

        @NotNull
        public String toString() {
            return "SheetItem(heading=" + this.heading + ", egdsSheet=" + this.egdsSheet + ", contentList=" + this.contentList + ", interactionAnalytics=" + this.interactionAnalytics + ")";
        }
    }

    public /* synthetic */ AbstractC9312v0(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    public AbstractC9312v0() {
    }
}
