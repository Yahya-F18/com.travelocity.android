package p654uv;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.util.List;
import ke.ClickStreamEventFragment;
import ke.ClientSideImpressionEventAnalytics;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import ma.InterfaceC46486m0;
import org.jetbrains.annotations.NotNull;
import p295ho.ShoppingListingContainerContextValue;
import p497oy.LodgingCard;
import p825zx.ShoppingProductJoinListContainer;

/* compiled from: ShoppingListingContainer.kt */
@Metadata(m122959d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u001a\b\u0086\b\u0018\u00002\u00020\u0001:\f\u001d'+\u001f.2-/3)!$BW\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006\u0012\b\u0010\n\u001a\u0004\u0018\u00010\t\u0012\b\u0010\f\u001a\u0004\u0018\u00010\u000b\u0012\u000e\u0010\u000e\u001a\n\u0012\u0004\u0012\u00020\r\u0018\u00010\u0006\u0012\b\u0010\u0010\u001a\u0004\u0018\u00010\u000f¢\u0006\u0004\b\u0011\u0010\u0012J\u0010\u0010\u0013\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\u0013\u0010\u0014J\u0010\u0010\u0016\u001a\u00020\u0015HÖ\u0001¢\u0006\u0004\b\u0016\u0010\u0017J\u001a\u0010\u001b\u001a\u00020\u001a2\b\u0010\u0019\u001a\u0004\u0018\u00010\u0018HÖ\u0003¢\u0006\u0004\b\u001b\u0010\u001cR\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u001d\u0010\u001e\u001a\u0004\b\u001f\u0010 R\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b!\u0010\"\u001a\u0004\b\u001d\u0010#R\u001d\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u00068\u0006¢\u0006\f\n\u0004\b$\u0010%\u001a\u0004\b!\u0010&R\u0019\u0010\n\u001a\u0004\u0018\u00010\t8\u0006¢\u0006\f\n\u0004\b'\u0010(\u001a\u0004\b)\u0010*R\u0019\u0010\f\u001a\u0004\u0018\u00010\u000b8\u0006¢\u0006\f\n\u0004\b+\u0010,\u001a\u0004\b$\u0010\u0014R\u001f\u0010\u000e\u001a\n\u0012\u0004\u0012\u00020\r\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b-\u0010%\u001a\u0004\b.\u0010&R\u0019\u0010\u0010\u001a\u0004\u0018\u00010\u000f8\u0006¢\u0006\f\n\u0004\b/\u00100\u001a\u0004\b'\u00101¨\u00064"}, m122960d2 = {"Luv/g;", "Lma/m0;", "Luv/g$d;", "containerHeader", "Luv/g$g;", "impressionAnalytics", "", "Luv/g$h;", "items", "Luv/g$c;", "clickstreamAnalytics", "", "listingId", "Luv/g$a;", "actionItems", "Luv/g$l;", "shoppingJoinListContainer", "<init>", "(Luv/g$d;Luv/g$g;Ljava/util/List;Luv/g$c;Ljava/lang/String;Ljava/util/List;Luv/g$l;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "d", "Luv/g$d;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "()Luv/g$d;", "e", "Luv/g$g;", "()Luv/g$g;", PhoneLaunchActivity.TAG, "Ljava/util/List;", "()Ljava/util/List;", "g", "Luv/g$c;", "b", "()Luv/g$c;", "h", "Ljava/lang/String;", "i", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "j", "Luv/g$l;", "()Luv/g$l;", "l", "k", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: uv.g, reason: from toString */
/* loaded from: classes15.dex */
public final /* data */ class ShoppingListingContainer implements InterfaceC46486m0 {

    /* renamed from: d, reason: from kotlin metadata and from toString */
    public final ContainerHeader containerHeader;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    public final ImpressionAnalytics impressionAnalytics;

    /* renamed from: f, reason: from kotlin metadata and from toString */
    @NotNull
    public final List<Item> items;

    /* renamed from: g, reason: from kotlin metadata and from toString */
    public final ClickstreamAnalytics clickstreamAnalytics;

    /* renamed from: h, reason: from kotlin metadata and from toString */
    public final String listingId;

    /* renamed from: i, reason: from kotlin metadata and from toString */
    public final List<ActionItem> actionItems;

    /* renamed from: j, reason: from kotlin metadata and from toString */
    public final ShoppingJoinListContainer shoppingJoinListContainer;

    /* compiled from: ShoppingListingContainer.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Luv/g$a;", "", "", "__typename", "Luv/y;", "shoppingListingContainerTriggerItem", "<init>", "(Ljava/lang/String;Luv/y;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Luv/y;", "()Luv/y;", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: uv.g$a, reason: from toString */
    public static final /* data */ class ActionItem {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final ShoppingListingContainerTriggerItem shoppingListingContainerTriggerItem;

        public ActionItem(@NotNull String __typename, @NotNull ShoppingListingContainerTriggerItem shoppingListingContainerTriggerItem) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(shoppingListingContainerTriggerItem, "shoppingListingContainerTriggerItem");
            this.__typename = __typename;
            this.shoppingListingContainerTriggerItem = shoppingListingContainerTriggerItem;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final ShoppingListingContainerTriggerItem getShoppingListingContainerTriggerItem() {
            return this.shoppingListingContainerTriggerItem;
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
            if (!(other instanceof ActionItem)) {
                return false;
            }
            ActionItem actionItem = (ActionItem) other;
            return Intrinsics.m123810e(this.__typename, actionItem.__typename) && Intrinsics.m123810e(this.shoppingListingContainerTriggerItem, actionItem.shoppingListingContainerTriggerItem);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.shoppingListingContainerTriggerItem.hashCode();
        }

        @NotNull
        public String toString() {
            return "ActionItem(__typename=" + this.__typename + ", shoppingListingContainerTriggerItem=" + this.shoppingListingContainerTriggerItem + ")";
        }
    }

    /* compiled from: ShoppingListingContainer.kt */
    @Metadata(m122959d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\n\b\u0086\b\u0018\u00002\u00020\u0001B/\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\u0007\u001a\u00020\u0002\u0012\u0006\u0010\b\u001a\u00020\u0002¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\u000b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\r\u001a\u00020\u0005HÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u001a\u0010\u0011\u001a\u00020\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0013\u0010\fR\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0014\u001a\u0004\b\u0015\u0010\fR\u0017\u0010\u0006\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0018\u0010\u000eR\u0017\u0010\u0007\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0014\u001a\u0004\b\u0019\u0010\fR\u0017\u0010\b\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u0014\u001a\u0004\b\u0016\u0010\f¨\u0006\u001a"}, m122960d2 = {"Luv/g$b;", "", "", "componentId", "componentName", "", "componentPosition", "contentId", "componentPlacement", "<init>", "(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "I", "d", "e", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: uv.g$b, reason: from toString */
    public static final /* data */ class AdditionalContext {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String componentId;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final String componentName;

        /* renamed from: c, reason: from kotlin metadata and from toString */
        public final int componentPosition;

        /* renamed from: d, reason: from kotlin metadata and from toString */
        @NotNull
        public final String contentId;

        /* renamed from: e, reason: from kotlin metadata and from toString */
        @NotNull
        public final String componentPlacement;

        public AdditionalContext(@NotNull String componentId, @NotNull String componentName, int i14, @NotNull String contentId, @NotNull String componentPlacement) {
            Intrinsics.checkNotNullParameter(componentId, "componentId");
            Intrinsics.checkNotNullParameter(componentName, "componentName");
            Intrinsics.checkNotNullParameter(contentId, "contentId");
            Intrinsics.checkNotNullParameter(componentPlacement, "componentPlacement");
            this.componentId = componentId;
            this.componentName = componentName;
            this.componentPosition = i14;
            this.contentId = contentId;
            this.componentPlacement = componentPlacement;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final String getComponentId() {
            return this.componentId;
        }

        @NotNull
        /* renamed from: b, reason: from getter */
        public final String getComponentName() {
            return this.componentName;
        }

        @NotNull
        /* renamed from: c, reason: from getter */
        public final String getComponentPlacement() {
            return this.componentPlacement;
        }

        /* renamed from: d, reason: from getter */
        public final int getComponentPosition() {
            return this.componentPosition;
        }

        @NotNull
        /* renamed from: e, reason: from getter */
        public final String getContentId() {
            return this.contentId;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof AdditionalContext)) {
                return false;
            }
            AdditionalContext additionalContext = (AdditionalContext) other;
            return Intrinsics.m123810e(this.componentId, additionalContext.componentId) && Intrinsics.m123810e(this.componentName, additionalContext.componentName) && this.componentPosition == additionalContext.componentPosition && Intrinsics.m123810e(this.contentId, additionalContext.contentId) && Intrinsics.m123810e(this.componentPlacement, additionalContext.componentPlacement);
        }

        public int hashCode() {
            return (((((((this.componentId.hashCode() * 31) + this.componentName.hashCode()) * 31) + Integer.hashCode(this.componentPosition)) * 31) + this.contentId.hashCode()) * 31) + this.componentPlacement.hashCode();
        }

        @NotNull
        public String toString() {
            return "AdditionalContext(componentId=" + this.componentId + ", componentName=" + this.componentName + ", componentPosition=" + this.componentPosition + ", contentId=" + this.contentId + ", componentPlacement=" + this.componentPlacement + ")";
        }
    }

    /* compiled from: ShoppingListingContainer.kt */
    @Metadata(m122959d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0012\b\u0086\b\u0018\u00002\u00020\u0001BI\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\n\u0012\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\r0\n¢\u0006\u0004\b\u000f\u0010\u0010J\u0010\u0010\u0011\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0011\u0010\u0012J\u0010\u0010\u0014\u001a\u00020\u0013HÖ\u0001¢\u0006\u0004\b\u0014\u0010\u0015J\u001a\u0010\u0018\u001a\u00020\u00172\b\u0010\u0016\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0018\u0010\u0019R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u001c\u0010\u001dR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u001e\u0010\u001f\u001a\u0004\b \u0010!R\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\"\u0010#\u001a\u0004\b$\u0010\u0012R\u0017\u0010\t\u001a\u00020\b8\u0006¢\u0006\f\n\u0004\b\u001c\u0010%\u001a\u0004\b\u001a\u0010&R\u001d\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\n8\u0006¢\u0006\f\n\u0004\b$\u0010'\u001a\u0004\b\u001e\u0010(R\u001d\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\r0\n8\u0006¢\u0006\f\n\u0004\b \u0010'\u001a\u0004\b\"\u0010(¨\u0006)"}, m122960d2 = {"Luv/g$c;", "", "Luv/g$j;", "presented", "Luv/g$k;", "selected", "", "searchId", "Luv/g$b;", "additionalContext", "", "Luv/g$e;", "contentListAttributes", "Luv/g$f;", "eventContext", "<init>", "(Luv/g$j;Luv/g$k;Ljava/lang/String;Luv/g$b;Ljava/util/List;Ljava/util/List;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Luv/g$j;", "d", "()Luv/g$j;", "b", "Luv/g$k;", PhoneLaunchActivity.TAG, "()Luv/g$k;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Ljava/lang/String;", "e", "Luv/g$b;", "()Luv/g$b;", "Ljava/util/List;", "()Ljava/util/List;", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: uv.g$c, reason: from toString */
    public static final /* data */ class ClickstreamAnalytics {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        public final Presented presented;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        public final Selected selected;

        /* renamed from: c, reason: from kotlin metadata and from toString */
        public final String searchId;

        /* renamed from: d, reason: from kotlin metadata and from toString */
        @NotNull
        public final AdditionalContext additionalContext;

        /* renamed from: e, reason: from kotlin metadata and from toString */
        @NotNull
        public final List<ContentListAttribute> contentListAttributes;

        /* renamed from: f, reason: from kotlin metadata and from toString */
        @NotNull
        public final List<EventContext> eventContext;

        public ClickstreamAnalytics(Presented presented, Selected selected, String str, @NotNull AdditionalContext additionalContext, @NotNull List<ContentListAttribute> contentListAttributes, @NotNull List<EventContext> eventContext) {
            Intrinsics.checkNotNullParameter(additionalContext, "additionalContext");
            Intrinsics.checkNotNullParameter(contentListAttributes, "contentListAttributes");
            Intrinsics.checkNotNullParameter(eventContext, "eventContext");
            this.presented = presented;
            this.selected = selected;
            this.searchId = str;
            this.additionalContext = additionalContext;
            this.contentListAttributes = contentListAttributes;
            this.eventContext = eventContext;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final AdditionalContext getAdditionalContext() {
            return this.additionalContext;
        }

        @NotNull
        /* renamed from: b */
        public final List<ContentListAttribute> m239734b() {
            return this.contentListAttributes;
        }

        @NotNull
        /* renamed from: c */
        public final List<EventContext> m239735c() {
            return this.eventContext;
        }

        /* renamed from: d, reason: from getter */
        public final Presented getPresented() {
            return this.presented;
        }

        /* renamed from: e, reason: from getter */
        public final String getSearchId() {
            return this.searchId;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof ClickstreamAnalytics)) {
                return false;
            }
            ClickstreamAnalytics clickstreamAnalytics = (ClickstreamAnalytics) other;
            return Intrinsics.m123810e(this.presented, clickstreamAnalytics.presented) && Intrinsics.m123810e(this.selected, clickstreamAnalytics.selected) && Intrinsics.m123810e(this.searchId, clickstreamAnalytics.searchId) && Intrinsics.m123810e(this.additionalContext, clickstreamAnalytics.additionalContext) && Intrinsics.m123810e(this.contentListAttributes, clickstreamAnalytics.contentListAttributes) && Intrinsics.m123810e(this.eventContext, clickstreamAnalytics.eventContext);
        }

        /* renamed from: f, reason: from getter */
        public final Selected getSelected() {
            return this.selected;
        }

        public int hashCode() {
            Presented presented = this.presented;
            int iHashCode = (presented == null ? 0 : presented.hashCode()) * 31;
            Selected selected = this.selected;
            int iHashCode2 = (iHashCode + (selected == null ? 0 : selected.hashCode())) * 31;
            String str = this.searchId;
            return ((((((iHashCode2 + (str != null ? str.hashCode() : 0)) * 31) + this.additionalContext.hashCode()) * 31) + this.contentListAttributes.hashCode()) * 31) + this.eventContext.hashCode();
        }

        @NotNull
        public String toString() {
            return "ClickstreamAnalytics(presented=" + this.presented + ", selected=" + this.selected + ", searchId=" + this.searchId + ", additionalContext=" + this.additionalContext + ", contentListAttributes=" + this.contentListAttributes + ", eventContext=" + this.eventContext + ")";
        }
    }

    /* compiled from: ShoppingListingContainer.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Luv/g$d;", "", "", "__typename", "Luv/h;", "shoppingListingContainerHeaderFragment", "<init>", "(Ljava/lang/String;Luv/h;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Luv/h;", "()Luv/h;", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: uv.g$d, reason: from toString */
    public static final /* data */ class ContainerHeader {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final ShoppingListingContainerHeaderFragment shoppingListingContainerHeaderFragment;

        public ContainerHeader(@NotNull String __typename, @NotNull ShoppingListingContainerHeaderFragment shoppingListingContainerHeaderFragment) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(shoppingListingContainerHeaderFragment, "shoppingListingContainerHeaderFragment");
            this.__typename = __typename;
            this.shoppingListingContainerHeaderFragment = shoppingListingContainerHeaderFragment;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final ShoppingListingContainerHeaderFragment getShoppingListingContainerHeaderFragment() {
            return this.shoppingListingContainerHeaderFragment;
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
            if (!(other instanceof ContainerHeader)) {
                return false;
            }
            ContainerHeader containerHeader = (ContainerHeader) other;
            return Intrinsics.m123810e(this.__typename, containerHeader.__typename) && Intrinsics.m123810e(this.shoppingListingContainerHeaderFragment, containerHeader.shoppingListingContainerHeaderFragment);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.shoppingListingContainerHeaderFragment.hashCode();
        }

        @NotNull
        public String toString() {
            return "ContainerHeader(__typename=" + this.__typename + ", shoppingListingContainerHeaderFragment=" + this.shoppingListingContainerHeaderFragment + ")";
        }
    }

    /* compiled from: ShoppingListingContainer.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Luv/g$e;", "", "", "__typename", "Luv/c0;", "shoppingListingContentListAttributes", "<init>", "(Ljava/lang/String;Luv/c0;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Luv/c0;", "()Luv/c0;", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: uv.g$e, reason: from toString */
    public static final /* data */ class ContentListAttribute {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final ShoppingListingContentListAttributes shoppingListingContentListAttributes;

        public ContentListAttribute(@NotNull String __typename, @NotNull ShoppingListingContentListAttributes shoppingListingContentListAttributes) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(shoppingListingContentListAttributes, "shoppingListingContentListAttributes");
            this.__typename = __typename;
            this.shoppingListingContentListAttributes = shoppingListingContentListAttributes;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final ShoppingListingContentListAttributes getShoppingListingContentListAttributes() {
            return this.shoppingListingContentListAttributes;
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
            if (!(other instanceof ContentListAttribute)) {
                return false;
            }
            ContentListAttribute contentListAttribute = (ContentListAttribute) other;
            return Intrinsics.m123810e(this.__typename, contentListAttribute.__typename) && Intrinsics.m123810e(this.shoppingListingContentListAttributes, contentListAttribute.shoppingListingContentListAttributes);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.shoppingListingContentListAttributes.hashCode();
        }

        @NotNull
        public String toString() {
            return "ContentListAttribute(__typename=" + this.__typename + ", shoppingListingContentListAttributes=" + this.shoppingListingContentListAttributes + ")";
        }
    }

    /* compiled from: ShoppingListingContainer.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Luv/g$f;", "", "", "__typename", "Lho/n;", "shoppingListingContainerContextValue", "<init>", "(Ljava/lang/String;Lho/n;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lho/n;", "()Lho/n;", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: uv.g$f, reason: from toString */
    public static final /* data */ class EventContext {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final ShoppingListingContainerContextValue shoppingListingContainerContextValue;

        public EventContext(@NotNull String __typename, @NotNull ShoppingListingContainerContextValue shoppingListingContainerContextValue) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(shoppingListingContainerContextValue, "shoppingListingContainerContextValue");
            this.__typename = __typename;
            this.shoppingListingContainerContextValue = shoppingListingContainerContextValue;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final ShoppingListingContainerContextValue getShoppingListingContainerContextValue() {
            return this.shoppingListingContainerContextValue;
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
            if (!(other instanceof EventContext)) {
                return false;
            }
            EventContext eventContext = (EventContext) other;
            return Intrinsics.m123810e(this.__typename, eventContext.__typename) && Intrinsics.m123810e(this.shoppingListingContainerContextValue, eventContext.shoppingListingContainerContextValue);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.shoppingListingContainerContextValue.hashCode();
        }

        @NotNull
        public String toString() {
            return "EventContext(__typename=" + this.__typename + ", shoppingListingContainerContextValue=" + this.shoppingListingContainerContextValue + ")";
        }
    }

    /* compiled from: ShoppingListingContainer.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Luv/g$g;", "", "", "__typename", "Lke/n;", "clientSideImpressionEventAnalytics", "<init>", "(Ljava/lang/String;Lke/n;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lke/n;", "()Lke/n;", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: uv.g$g, reason: from toString */
    public static final /* data */ class ImpressionAnalytics {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final ClientSideImpressionEventAnalytics clientSideImpressionEventAnalytics;

        public ImpressionAnalytics(@NotNull String __typename, @NotNull ClientSideImpressionEventAnalytics clientSideImpressionEventAnalytics) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(clientSideImpressionEventAnalytics, "clientSideImpressionEventAnalytics");
            this.__typename = __typename;
            this.clientSideImpressionEventAnalytics = clientSideImpressionEventAnalytics;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final ClientSideImpressionEventAnalytics getClientSideImpressionEventAnalytics() {
            return this.clientSideImpressionEventAnalytics;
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
            if (!(other instanceof ImpressionAnalytics)) {
                return false;
            }
            ImpressionAnalytics impressionAnalytics = (ImpressionAnalytics) other;
            return Intrinsics.m123810e(this.__typename, impressionAnalytics.__typename) && Intrinsics.m123810e(this.clientSideImpressionEventAnalytics, impressionAnalytics.clientSideImpressionEventAnalytics);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.clientSideImpressionEventAnalytics.hashCode();
        }

        @NotNull
        public String toString() {
            return "ImpressionAnalytics(__typename=" + this.__typename + ", clientSideImpressionEventAnalytics=" + this.clientSideImpressionEventAnalytics + ")";
        }
    }

    /* compiled from: ShoppingListingContainer.kt */
    @Metadata(m122959d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u000b\b\u0086\b\u0018\u00002\u00020\u0001B#\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\r\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u001a\u0010\u0011\u001a\u00020\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u000bR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0013\u0010\u0018R\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0019\u001a\u0004\b\u0016\u0010\u001a¨\u0006\u001b"}, m122960d2 = {"Luv/g$h;", "", "", "__typename", "Luv/g$i;", "onLodgingCard", "Luv/h0;", "shoppingSelectableImageCard", "<init>", "(Ljava/lang/String;Luv/g$i;Luv/h0;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "b", "Luv/g$i;", "()Luv/g$i;", "Luv/h0;", "()Luv/h0;", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: uv.g$h, reason: from toString */
    public static final /* data */ class Item {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        public final OnLodgingCard onLodgingCard;

        /* renamed from: c, reason: from kotlin metadata and from toString */
        public final ShoppingSelectableImageCard shoppingSelectableImageCard;

        public Item(@NotNull String __typename, OnLodgingCard onLodgingCard, ShoppingSelectableImageCard shoppingSelectableImageCard) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            this.__typename = __typename;
            this.onLodgingCard = onLodgingCard;
            this.shoppingSelectableImageCard = shoppingSelectableImageCard;
        }

        /* renamed from: a, reason: from getter */
        public final OnLodgingCard getOnLodgingCard() {
            return this.onLodgingCard;
        }

        /* renamed from: b, reason: from getter */
        public final ShoppingSelectableImageCard getShoppingSelectableImageCard() {
            return this.shoppingSelectableImageCard;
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
            if (!(other instanceof Item)) {
                return false;
            }
            Item item = (Item) other;
            return Intrinsics.m123810e(this.__typename, item.__typename) && Intrinsics.m123810e(this.onLodgingCard, item.onLodgingCard) && Intrinsics.m123810e(this.shoppingSelectableImageCard, item.shoppingSelectableImageCard);
        }

        public int hashCode() {
            int iHashCode = this.__typename.hashCode() * 31;
            OnLodgingCard onLodgingCard = this.onLodgingCard;
            int iHashCode2 = (iHashCode + (onLodgingCard == null ? 0 : onLodgingCard.hashCode())) * 31;
            ShoppingSelectableImageCard shoppingSelectableImageCard = this.shoppingSelectableImageCard;
            return iHashCode2 + (shoppingSelectableImageCard != null ? shoppingSelectableImageCard.hashCode() : 0);
        }

        @NotNull
        public String toString() {
            return "Item(__typename=" + this.__typename + ", onLodgingCard=" + this.onLodgingCard + ", shoppingSelectableImageCard=" + this.shoppingSelectableImageCard + ")";
        }
    }

    /* compiled from: ShoppingListingContainer.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Luv/g$i;", "", "", "__typename", "Loy/c1;", "lodgingCard", "<init>", "(Ljava/lang/String;Loy/c1;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Loy/c1;", "()Loy/c1;", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: uv.g$i, reason: from toString */
    public static final /* data */ class OnLodgingCard {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final LodgingCard lodgingCard;

        public OnLodgingCard(@NotNull String __typename, @NotNull LodgingCard lodgingCard) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(lodgingCard, "lodgingCard");
            this.__typename = __typename;
            this.lodgingCard = lodgingCard;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final LodgingCard getLodgingCard() {
            return this.lodgingCard;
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
            if (!(other instanceof OnLodgingCard)) {
                return false;
            }
            OnLodgingCard onLodgingCard = (OnLodgingCard) other;
            return Intrinsics.m123810e(this.__typename, onLodgingCard.__typename) && Intrinsics.m123810e(this.lodgingCard, onLodgingCard.lodgingCard);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.lodgingCard.hashCode();
        }

        @NotNull
        public String toString() {
            return "OnLodgingCard(__typename=" + this.__typename + ", lodgingCard=" + this.lodgingCard + ")";
        }
    }

    /* compiled from: ShoppingListingContainer.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Luv/g$j;", "", "", "__typename", "Lke/a;", "clickStreamEventFragment", "<init>", "(Ljava/lang/String;Lke/a;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lke/a;", "()Lke/a;", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: uv.g$j, reason: from toString */
    public static final /* data */ class Presented {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final ClickStreamEventFragment clickStreamEventFragment;

        public Presented(@NotNull String __typename, @NotNull ClickStreamEventFragment clickStreamEventFragment) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(clickStreamEventFragment, "clickStreamEventFragment");
            this.__typename = __typename;
            this.clickStreamEventFragment = clickStreamEventFragment;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final ClickStreamEventFragment getClickStreamEventFragment() {
            return this.clickStreamEventFragment;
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
            if (!(other instanceof Presented)) {
                return false;
            }
            Presented presented = (Presented) other;
            return Intrinsics.m123810e(this.__typename, presented.__typename) && Intrinsics.m123810e(this.clickStreamEventFragment, presented.clickStreamEventFragment);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.clickStreamEventFragment.hashCode();
        }

        @NotNull
        public String toString() {
            return "Presented(__typename=" + this.__typename + ", clickStreamEventFragment=" + this.clickStreamEventFragment + ")";
        }
    }

    /* compiled from: ShoppingListingContainer.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Luv/g$k;", "", "", "__typename", "Lke/a;", "clickStreamEventFragment", "<init>", "(Ljava/lang/String;Lke/a;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lke/a;", "()Lke/a;", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: uv.g$k, reason: from toString */
    public static final /* data */ class Selected {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final ClickStreamEventFragment clickStreamEventFragment;

        public Selected(@NotNull String __typename, @NotNull ClickStreamEventFragment clickStreamEventFragment) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(clickStreamEventFragment, "clickStreamEventFragment");
            this.__typename = __typename;
            this.clickStreamEventFragment = clickStreamEventFragment;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final ClickStreamEventFragment getClickStreamEventFragment() {
            return this.clickStreamEventFragment;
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
            if (!(other instanceof Selected)) {
                return false;
            }
            Selected selected = (Selected) other;
            return Intrinsics.m123810e(this.__typename, selected.__typename) && Intrinsics.m123810e(this.clickStreamEventFragment, selected.clickStreamEventFragment);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.clickStreamEventFragment.hashCode();
        }

        @NotNull
        public String toString() {
            return "Selected(__typename=" + this.__typename + ", clickStreamEventFragment=" + this.clickStreamEventFragment + ")";
        }
    }

    /* compiled from: ShoppingListingContainer.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Luv/g$l;", "", "", "__typename", "Lzx/k0;", "shoppingProductJoinListContainer", "<init>", "(Ljava/lang/String;Lzx/k0;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lzx/k0;", "()Lzx/k0;", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: uv.g$l, reason: from toString */
    public static final /* data */ class ShoppingJoinListContainer {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final ShoppingProductJoinListContainer shoppingProductJoinListContainer;

        public ShoppingJoinListContainer(@NotNull String __typename, @NotNull ShoppingProductJoinListContainer shoppingProductJoinListContainer) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(shoppingProductJoinListContainer, "shoppingProductJoinListContainer");
            this.__typename = __typename;
            this.shoppingProductJoinListContainer = shoppingProductJoinListContainer;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final ShoppingProductJoinListContainer getShoppingProductJoinListContainer() {
            return this.shoppingProductJoinListContainer;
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
            if (!(other instanceof ShoppingJoinListContainer)) {
                return false;
            }
            ShoppingJoinListContainer shoppingJoinListContainer = (ShoppingJoinListContainer) other;
            return Intrinsics.m123810e(this.__typename, shoppingJoinListContainer.__typename) && Intrinsics.m123810e(this.shoppingProductJoinListContainer, shoppingJoinListContainer.shoppingProductJoinListContainer);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.shoppingProductJoinListContainer.hashCode();
        }

        @NotNull
        public String toString() {
            return "ShoppingJoinListContainer(__typename=" + this.__typename + ", shoppingProductJoinListContainer=" + this.shoppingProductJoinListContainer + ")";
        }
    }

    public ShoppingListingContainer(ContainerHeader containerHeader, ImpressionAnalytics impressionAnalytics, @NotNull List<Item> items, ClickstreamAnalytics clickstreamAnalytics, String str, List<ActionItem> list, ShoppingJoinListContainer shoppingJoinListContainer) {
        Intrinsics.checkNotNullParameter(items, "items");
        this.containerHeader = containerHeader;
        this.impressionAnalytics = impressionAnalytics;
        this.items = items;
        this.clickstreamAnalytics = clickstreamAnalytics;
        this.listingId = str;
        this.actionItems = list;
        this.shoppingJoinListContainer = shoppingJoinListContainer;
    }

    /* renamed from: a */
    public final List<ActionItem> m239719a() {
        return this.actionItems;
    }

    /* renamed from: b, reason: from getter */
    public final ClickstreamAnalytics getClickstreamAnalytics() {
        return this.clickstreamAnalytics;
    }

    /* renamed from: c, reason: from getter */
    public final ContainerHeader getContainerHeader() {
        return this.containerHeader;
    }

    /* renamed from: d, reason: from getter */
    public final ImpressionAnalytics getImpressionAnalytics() {
        return this.impressionAnalytics;
    }

    @NotNull
    /* renamed from: e */
    public final List<Item> m239723e() {
        return this.items;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ShoppingListingContainer)) {
            return false;
        }
        ShoppingListingContainer shoppingListingContainer = (ShoppingListingContainer) other;
        return Intrinsics.m123810e(this.containerHeader, shoppingListingContainer.containerHeader) && Intrinsics.m123810e(this.impressionAnalytics, shoppingListingContainer.impressionAnalytics) && Intrinsics.m123810e(this.items, shoppingListingContainer.items) && Intrinsics.m123810e(this.clickstreamAnalytics, shoppingListingContainer.clickstreamAnalytics) && Intrinsics.m123810e(this.listingId, shoppingListingContainer.listingId) && Intrinsics.m123810e(this.actionItems, shoppingListingContainer.actionItems) && Intrinsics.m123810e(this.shoppingJoinListContainer, shoppingListingContainer.shoppingJoinListContainer);
    }

    /* renamed from: f, reason: from getter */
    public final String getListingId() {
        return this.listingId;
    }

    /* renamed from: g, reason: from getter */
    public final ShoppingJoinListContainer getShoppingJoinListContainer() {
        return this.shoppingJoinListContainer;
    }

    public int hashCode() {
        ContainerHeader containerHeader = this.containerHeader;
        int iHashCode = (containerHeader == null ? 0 : containerHeader.hashCode()) * 31;
        ImpressionAnalytics impressionAnalytics = this.impressionAnalytics;
        int iHashCode2 = (((iHashCode + (impressionAnalytics == null ? 0 : impressionAnalytics.hashCode())) * 31) + this.items.hashCode()) * 31;
        ClickstreamAnalytics clickstreamAnalytics = this.clickstreamAnalytics;
        int iHashCode3 = (iHashCode2 + (clickstreamAnalytics == null ? 0 : clickstreamAnalytics.hashCode())) * 31;
        String str = this.listingId;
        int iHashCode4 = (iHashCode3 + (str == null ? 0 : str.hashCode())) * 31;
        List<ActionItem> list = this.actionItems;
        int iHashCode5 = (iHashCode4 + (list == null ? 0 : list.hashCode())) * 31;
        ShoppingJoinListContainer shoppingJoinListContainer = this.shoppingJoinListContainer;
        return iHashCode5 + (shoppingJoinListContainer != null ? shoppingJoinListContainer.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "ShoppingListingContainer(containerHeader=" + this.containerHeader + ", impressionAnalytics=" + this.impressionAnalytics + ", items=" + this.items + ", clickstreamAnalytics=" + this.clickstreamAnalytics + ", listingId=" + this.listingId + ", actionItems=" + this.actionItems + ", shoppingJoinListContainer=" + this.shoppingJoinListContainer + ")";
    }
}
