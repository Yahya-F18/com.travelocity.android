package p497oy;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.bookings.utils.Constants;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.IconElement;
import com.expediagroup.p150ui.platform.mojo.protocol.model.TextNodeElement;
import ge.EgdsIconRating;
import ge.EgdsPlainText;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import ma.InterfaceC46486m0;
import md0.ef3;
import org.jetbrains.annotations.NotNull;
import re.EgdsStylizedTextFragment;

/* compiled from: LodgingCardGuestRating.kt */
@Metadata(m122959d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u000f\b\u0086\b\u0018\u00002\u00020\u0001:\b !\u001f\u001e\u001b\u0016\u0018\u001aB3\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0002\u0012\u000e\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0002¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000f\u001a\u00020\u000eHÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u001a\u0010\u0014\u001a\u00020\u00132\b\u0010\u0012\u001a\u0004\u0018\u00010\u0011HÖ\u0003¢\u0006\u0004\b\u0014\u0010\u0015R\u001d\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019R&\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00028\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u001a\u0010\u0017\u0012\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u001b\u0010\u0019R\u001f\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u001e\u0010\u0017\u001a\u0004\b\u001f\u0010\u0019¨\u0006\""}, m122960d2 = {"Loy/g2;", "Lma/m0;", "", "Loy/g2$g;", "phraseParts", "Loy/g2$h;", "topRatedSentiment", "Loy/g2$a;", "actionIds", "<init>", "(Ljava/util/List;Ljava/util/List;Ljava/util/List;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "d", "Ljava/util/List;", "b", "()Ljava/util/List;", "e", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "getTopRatedSentiment$annotations", "()V", PhoneLaunchActivity.TAG, PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "g", "h", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: oy.g2, reason: from toString */
/* loaded from: classes15.dex */
public final /* data */ class LodgingCardGuestRating implements InterfaceC46486m0 {

    /* renamed from: d, reason: from kotlin metadata and from toString */
    @NotNull
    public final List<PhrasePart> phraseParts;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    @NotNull
    public final List<TopRatedSentiment> topRatedSentiment;

    /* renamed from: f, reason: from kotlin metadata and from toString */
    public final List<ActionId> actionIds;

    /* compiled from: LodgingCardGuestRating.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Loy/g2$a;", "", "", "__typename", "Loy/g2$e;", "onShoppingActionTrigger", "<init>", "(Ljava/lang/String;Loy/g2$e;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Loy/g2$e;", "()Loy/g2$e;", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: oy.g2$a, reason: from toString */
    public static final /* data */ class ActionId {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final OnShoppingActionTrigger onShoppingActionTrigger;

        public ActionId(@NotNull String __typename, @NotNull OnShoppingActionTrigger onShoppingActionTrigger) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(onShoppingActionTrigger, "onShoppingActionTrigger");
            this.__typename = __typename;
            this.onShoppingActionTrigger = onShoppingActionTrigger;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final OnShoppingActionTrigger getOnShoppingActionTrigger() {
            return this.onShoppingActionTrigger;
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
            if (!(other instanceof ActionId)) {
                return false;
            }
            ActionId actionId = (ActionId) other;
            return Intrinsics.m123810e(this.__typename, actionId.__typename) && Intrinsics.m123810e(this.onShoppingActionTrigger, actionId.onShoppingActionTrigger);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.onShoppingActionTrigger.hashCode();
        }

        @NotNull
        public String toString() {
            return "ActionId(__typename=" + this.__typename + ", onShoppingActionTrigger=" + this.onShoppingActionTrigger + ")";
        }
    }

    /* compiled from: LodgingCardGuestRating.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Loy/g2$b;", "", "", "__typename", "Lcom/bex/graphqlmodels/egds/fragment/Icon;", IconElement.JSON_PROPERTY_ICON, "<init>", "(Ljava/lang/String;Lcom/bex/graphqlmodels/egds/fragment/Icon;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lcom/bex/graphqlmodels/egds/fragment/Icon;", "()Lcom/bex/graphqlmodels/egds/fragment/Icon;", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: oy.g2$b, reason: from toString */
    public static final /* data */ class Graphic {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        public final com.bex.graphqlmodels.egds.fragment.Icon icon;

        public Graphic(@NotNull String __typename, com.bex.graphqlmodels.egds.fragment.Icon icon) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            this.__typename = __typename;
            this.icon = icon;
        }

        /* renamed from: a, reason: from getter */
        public final com.bex.graphqlmodels.egds.fragment.Icon getIcon() {
            return this.icon;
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
            if (!(other instanceof Graphic)) {
                return false;
            }
            Graphic graphic = (Graphic) other;
            return Intrinsics.m123810e(this.__typename, graphic.__typename) && Intrinsics.m123810e(this.icon, graphic.icon);
        }

        public int hashCode() {
            int iHashCode = this.__typename.hashCode() * 31;
            com.bex.graphqlmodels.egds.fragment.Icon icon = this.icon;
            return iHashCode + (icon == null ? 0 : icon.hashCode());
        }

        @NotNull
        public String toString() {
            return "Graphic(__typename=" + this.__typename + ", icon=" + this.icon + ")";
        }
    }

    /* compiled from: LodgingCardGuestRating.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Loy/g2$c;", "", "", "__typename", "Lcom/bex/graphqlmodels/egds/fragment/Icon;", IconElement.JSON_PROPERTY_ICON, "<init>", "(Ljava/lang/String;Lcom/bex/graphqlmodels/egds/fragment/Icon;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lcom/bex/graphqlmodels/egds/fragment/Icon;", "()Lcom/bex/graphqlmodels/egds/fragment/Icon;", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: oy.g2$c, reason: from toString */
    public static final /* data */ class Icon {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final com.bex.graphqlmodels.egds.fragment.Icon icon;

        public Icon(@NotNull String __typename, @NotNull com.bex.graphqlmodels.egds.fragment.Icon icon) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(icon, "icon");
            this.__typename = __typename;
            this.icon = icon;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final com.bex.graphqlmodels.egds.fragment.Icon getIcon() {
            return this.icon;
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
            if (!(other instanceof Icon)) {
                return false;
            }
            Icon icon = (Icon) other;
            return Intrinsics.m123810e(this.__typename, icon.__typename) && Intrinsics.m123810e(this.icon, icon.icon);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.icon.hashCode();
        }

        @NotNull
        public String toString() {
            return "Icon(__typename=" + this.__typename + ", icon=" + this.icon + ")";
        }
    }

    /* compiled from: LodgingCardGuestRating.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\t\b\u0086\b\u0018\u00002\u00020\u0001B!\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\t\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u0010\u001a\u00020\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0010\u0010\u0011R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\nR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0015\u0010\u0017R\u0019\u0010\u0006\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0013\u001a\u0004\b\u0012\u0010\n¨\u0006\u0018"}, m122960d2 = {"Loy/g2$d;", "", "", TextNodeElement.JSON_PROPERTY_TEXT, "Loy/g2$b;", "graphic", Constants.HOTEL_FILTER_ACCESSIBILITY, "<init>", "(Ljava/lang/String;Loy/g2$b;Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "b", "Loy/g2$b;", "()Loy/g2$b;", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: oy.g2$d, reason: from toString */
    public static final /* data */ class OnEGDSGraphicText {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String text;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final Graphic graphic;

        /* renamed from: c, reason: from kotlin metadata and from toString */
        public final String accessibility;

        public OnEGDSGraphicText(@NotNull String text, @NotNull Graphic graphic, String str) {
            Intrinsics.checkNotNullParameter(text, "text");
            Intrinsics.checkNotNullParameter(graphic, "graphic");
            this.text = text;
            this.graphic = graphic;
            this.accessibility = str;
        }

        /* renamed from: a, reason: from getter */
        public final String getAccessibility() {
            return this.accessibility;
        }

        @NotNull
        /* renamed from: b, reason: from getter */
        public final Graphic getGraphic() {
            return this.graphic;
        }

        @NotNull
        /* renamed from: c, reason: from getter */
        public final String getText() {
            return this.text;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof OnEGDSGraphicText)) {
                return false;
            }
            OnEGDSGraphicText onEGDSGraphicText = (OnEGDSGraphicText) other;
            return Intrinsics.m123810e(this.text, onEGDSGraphicText.text) && Intrinsics.m123810e(this.graphic, onEGDSGraphicText.graphic) && Intrinsics.m123810e(this.accessibility, onEGDSGraphicText.accessibility);
        }

        public int hashCode() {
            int iHashCode = ((this.text.hashCode() * 31) + this.graphic.hashCode()) * 31;
            String str = this.accessibility;
            return iHashCode + (str == null ? 0 : str.hashCode());
        }

        @NotNull
        public String toString() {
            return "OnEGDSGraphicText(text=" + this.text + ", graphic=" + this.graphic + ", accessibility=" + this.accessibility + ")";
        }
    }

    /* compiled from: LodgingCardGuestRating.kt */
    @Metadata(m122959d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\n\b\u0086\b\u0018\u00002\u00020\u0001B+\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\r\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u001a\u0010\u0011\u001a\u00020\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u000bR\u0019\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0014\u001a\u0004\b\u0013\u0010\u000bR\u0017\u0010\u0005\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0014\u001a\u0004\b\u0016\u0010\u000bR\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0018\u001a\u0004\b\u0017\u0010\u0019¨\u0006\u001a"}, m122960d2 = {"Loy/g2$e;", "", "", "__typename", Constants.HOTEL_FILTER_ACCESSIBILITY, "actionId", "Lmd0/ef3;", "triggerType", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lmd0/ef3;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "d", "b", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Lmd0/ef3;", "()Lmd0/ef3;", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: oy.g2$e, reason: from toString */
    public static final /* data */ class OnShoppingActionTrigger {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        public final String accessibility;

        /* renamed from: c, reason: from kotlin metadata and from toString */
        @NotNull
        public final String actionId;

        /* renamed from: d, reason: from kotlin metadata and from toString */
        public final ef3 triggerType;

        public OnShoppingActionTrigger(@NotNull String __typename, String str, @NotNull String actionId, ef3 ef3Var) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(actionId, "actionId");
            this.__typename = __typename;
            this.accessibility = str;
            this.actionId = actionId;
            this.triggerType = ef3Var;
        }

        /* renamed from: a, reason: from getter */
        public final String getAccessibility() {
            return this.accessibility;
        }

        @NotNull
        /* renamed from: b, reason: from getter */
        public final String getActionId() {
            return this.actionId;
        }

        /* renamed from: c, reason: from getter */
        public final ef3 getTriggerType() {
            return this.triggerType;
        }

        @NotNull
        /* renamed from: d, reason: from getter */
        public final String get__typename() {
            return this.__typename;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof OnShoppingActionTrigger)) {
                return false;
            }
            OnShoppingActionTrigger onShoppingActionTrigger = (OnShoppingActionTrigger) other;
            return Intrinsics.m123810e(this.__typename, onShoppingActionTrigger.__typename) && Intrinsics.m123810e(this.accessibility, onShoppingActionTrigger.accessibility) && Intrinsics.m123810e(this.actionId, onShoppingActionTrigger.actionId) && this.triggerType == onShoppingActionTrigger.triggerType;
        }

        public int hashCode() {
            int iHashCode = this.__typename.hashCode() * 31;
            String str = this.accessibility;
            int iHashCode2 = (((iHashCode + (str == null ? 0 : str.hashCode())) * 31) + this.actionId.hashCode()) * 31;
            ef3 ef3Var = this.triggerType;
            return iHashCode2 + (ef3Var != null ? ef3Var.hashCode() : 0);
        }

        @NotNull
        public String toString() {
            return "OnShoppingActionTrigger(__typename=" + this.__typename + ", accessibility=" + this.accessibility + ", actionId=" + this.actionId + ", triggerType=" + this.triggerType + ")";
        }
    }

    /* compiled from: LodgingCardGuestRating.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\t\b\u0086\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0006\u001a\u00020\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\t\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u0010\u001a\u00020\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0010\u0010\u0011R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\nR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0015\u0010\u0017R\u0017\u0010\u0006\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0013\u001a\u0004\b\u0012\u0010\n¨\u0006\u0018"}, m122960d2 = {"Loy/g2$f;", "", "", "__typename", "Loy/g2$c;", IconElement.JSON_PROPERTY_ICON, "actionId", "<init>", "(Ljava/lang/String;Loy/g2$c;Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "b", "Loy/g2$c;", "()Loy/g2$c;", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: oy.g2$f, reason: from toString */
    public static final /* data */ class OnShoppingActionableIcon {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final Icon icon;

        /* renamed from: c, reason: from kotlin metadata and from toString */
        @NotNull
        public final String actionId;

        public OnShoppingActionableIcon(@NotNull String __typename, @NotNull Icon icon, @NotNull String actionId) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(icon, "icon");
            Intrinsics.checkNotNullParameter(actionId, "actionId");
            this.__typename = __typename;
            this.icon = icon;
            this.actionId = actionId;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final String getActionId() {
            return this.actionId;
        }

        @NotNull
        /* renamed from: b, reason: from getter */
        public final Icon getIcon() {
            return this.icon;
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
            if (!(other instanceof OnShoppingActionableIcon)) {
                return false;
            }
            OnShoppingActionableIcon onShoppingActionableIcon = (OnShoppingActionableIcon) other;
            return Intrinsics.m123810e(this.__typename, onShoppingActionableIcon.__typename) && Intrinsics.m123810e(this.icon, onShoppingActionableIcon.icon) && Intrinsics.m123810e(this.actionId, onShoppingActionableIcon.actionId);
        }

        public int hashCode() {
            return (((this.__typename.hashCode() * 31) + this.icon.hashCode()) * 31) + this.actionId.hashCode();
        }

        @NotNull
        public String toString() {
            return "OnShoppingActionableIcon(__typename=" + this.__typename + ", icon=" + this.icon + ", actionId=" + this.actionId + ")";
        }
    }

    /* compiled from: LodgingCardGuestRating.kt */
    @Metadata(m122959d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0015\b\u0086\b\u0018\u00002\u00020\u0001BA\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\t\u001a\u0004\u0018\u00010\b\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\n\u0012\b\u0010\r\u001a\u0004\u0018\u00010\f¢\u0006\u0004\b\u000e\u0010\u000fJV\u0010\u0010\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\b2\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\n2\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\fHÆ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0012\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0012\u0010\u0013J\u0010\u0010\u0015\u001a\u00020\u0014HÖ\u0001¢\u0006\u0004\b\u0015\u0010\u0016J\u001a\u0010\u0019\u001a\u00020\u00182\b\u0010\u0017\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0019\u0010\u001aR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u001b\u001a\u0004\b\u001c\u0010\u0013R\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u001d\u0010\u001e\u001a\u0004\b\u001f\u0010 R\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b!\u0010\"\u001a\u0004\b!\u0010#R\u0019\u0010\t\u001a\u0004\u0018\u00010\b8\u0006¢\u0006\f\n\u0004\b$\u0010%\u001a\u0004\b&\u0010'R\u0019\u0010\u000b\u001a\u0004\u0018\u00010\n8\u0006¢\u0006\f\n\u0004\b&\u0010(\u001a\u0004\b$\u0010)R\u0019\u0010\r\u001a\u0004\u0018\u00010\f8\u0006¢\u0006\f\n\u0004\b\u001f\u0010*\u001a\u0004\b+\u0010,¨\u0006-"}, m122960d2 = {"Loy/g2$g;", "", "", "__typename", "Loy/g2$f;", "onShoppingActionableIcon", "Lge/i4;", "egdsIconRating", "Lre/fu;", "egdsStylizedTextFragment", "Lge/p6;", "egdsPlainText", "Loy/ce;", "shoppingLink", "<init>", "(Ljava/lang/String;Loy/g2$f;Lge/i4;Lre/fu;Lge/p6;Loy/ce;)V", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Ljava/lang/String;Loy/g2$f;Lge/i4;Lre/fu;Lge/p6;Loy/ce;)Loy/g2$g;", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "h", "b", "Loy/g2$f;", PhoneLaunchActivity.TAG, "()Loy/g2$f;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Lge/i4;", "()Lge/i4;", "d", "Lre/fu;", "e", "()Lre/fu;", "Lge/p6;", "()Lge/p6;", "Loy/ce;", "g", "()Loy/ce;", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: oy.g2$g, reason: from toString */
    public static final /* data */ class PhrasePart {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        public final OnShoppingActionableIcon onShoppingActionableIcon;

        /* renamed from: c, reason: from kotlin metadata and from toString */
        public final EgdsIconRating egdsIconRating;

        /* renamed from: d, reason: from kotlin metadata and from toString */
        public final EgdsStylizedTextFragment egdsStylizedTextFragment;

        /* renamed from: e, reason: from kotlin metadata and from toString */
        public final EgdsPlainText egdsPlainText;

        /* renamed from: f, reason: from kotlin metadata and from toString */
        public final ShoppingLink shoppingLink;

        public PhrasePart(@NotNull String __typename, OnShoppingActionableIcon onShoppingActionableIcon, EgdsIconRating egdsIconRating, EgdsStylizedTextFragment egdsStylizedTextFragment, EgdsPlainText egdsPlainText, ShoppingLink shoppingLink) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            this.__typename = __typename;
            this.onShoppingActionableIcon = onShoppingActionableIcon;
            this.egdsIconRating = egdsIconRating;
            this.egdsStylizedTextFragment = egdsStylizedTextFragment;
            this.egdsPlainText = egdsPlainText;
            this.shoppingLink = shoppingLink;
        }

        /* renamed from: b */
        public static /* synthetic */ PhrasePart m183376b(PhrasePart phrasePart, String str, OnShoppingActionableIcon onShoppingActionableIcon, EgdsIconRating egdsIconRating, EgdsStylizedTextFragment egdsStylizedTextFragment, EgdsPlainText egdsPlainText, ShoppingLink shoppingLink, int i14, Object obj) {
            if ((i14 & 1) != 0) {
                str = phrasePart.__typename;
            }
            if ((i14 & 2) != 0) {
                onShoppingActionableIcon = phrasePart.onShoppingActionableIcon;
            }
            if ((i14 & 4) != 0) {
                egdsIconRating = phrasePart.egdsIconRating;
            }
            if ((i14 & 8) != 0) {
                egdsStylizedTextFragment = phrasePart.egdsStylizedTextFragment;
            }
            if ((i14 & 16) != 0) {
                egdsPlainText = phrasePart.egdsPlainText;
            }
            if ((i14 & 32) != 0) {
                shoppingLink = phrasePart.shoppingLink;
            }
            EgdsPlainText egdsPlainText2 = egdsPlainText;
            ShoppingLink shoppingLink2 = shoppingLink;
            return phrasePart.m183377a(str, onShoppingActionableIcon, egdsIconRating, egdsStylizedTextFragment, egdsPlainText2, shoppingLink2);
        }

        @NotNull
        /* renamed from: a */
        public final PhrasePart m183377a(@NotNull String __typename, OnShoppingActionableIcon onShoppingActionableIcon, EgdsIconRating egdsIconRating, EgdsStylizedTextFragment egdsStylizedTextFragment, EgdsPlainText egdsPlainText, ShoppingLink shoppingLink) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            return new PhrasePart(__typename, onShoppingActionableIcon, egdsIconRating, egdsStylizedTextFragment, egdsPlainText, shoppingLink);
        }

        /* renamed from: c, reason: from getter */
        public final EgdsIconRating getEgdsIconRating() {
            return this.egdsIconRating;
        }

        /* renamed from: d, reason: from getter */
        public final EgdsPlainText getEgdsPlainText() {
            return this.egdsPlainText;
        }

        /* renamed from: e, reason: from getter */
        public final EgdsStylizedTextFragment getEgdsStylizedTextFragment() {
            return this.egdsStylizedTextFragment;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof PhrasePart)) {
                return false;
            }
            PhrasePart phrasePart = (PhrasePart) other;
            return Intrinsics.m123810e(this.__typename, phrasePart.__typename) && Intrinsics.m123810e(this.onShoppingActionableIcon, phrasePart.onShoppingActionableIcon) && Intrinsics.m123810e(this.egdsIconRating, phrasePart.egdsIconRating) && Intrinsics.m123810e(this.egdsStylizedTextFragment, phrasePart.egdsStylizedTextFragment) && Intrinsics.m123810e(this.egdsPlainText, phrasePart.egdsPlainText) && Intrinsics.m123810e(this.shoppingLink, phrasePart.shoppingLink);
        }

        /* renamed from: f, reason: from getter */
        public final OnShoppingActionableIcon getOnShoppingActionableIcon() {
            return this.onShoppingActionableIcon;
        }

        /* renamed from: g, reason: from getter */
        public final ShoppingLink getShoppingLink() {
            return this.shoppingLink;
        }

        @NotNull
        /* renamed from: h, reason: from getter */
        public final String get__typename() {
            return this.__typename;
        }

        public int hashCode() {
            int iHashCode = this.__typename.hashCode() * 31;
            OnShoppingActionableIcon onShoppingActionableIcon = this.onShoppingActionableIcon;
            int iHashCode2 = (iHashCode + (onShoppingActionableIcon == null ? 0 : onShoppingActionableIcon.hashCode())) * 31;
            EgdsIconRating egdsIconRating = this.egdsIconRating;
            int iHashCode3 = (iHashCode2 + (egdsIconRating == null ? 0 : egdsIconRating.hashCode())) * 31;
            EgdsStylizedTextFragment egdsStylizedTextFragment = this.egdsStylizedTextFragment;
            int iHashCode4 = (iHashCode3 + (egdsStylizedTextFragment == null ? 0 : egdsStylizedTextFragment.hashCode())) * 31;
            EgdsPlainText egdsPlainText = this.egdsPlainText;
            int iHashCode5 = (iHashCode4 + (egdsPlainText == null ? 0 : egdsPlainText.hashCode())) * 31;
            ShoppingLink shoppingLink = this.shoppingLink;
            return iHashCode5 + (shoppingLink != null ? shoppingLink.hashCode() : 0);
        }

        @NotNull
        public String toString() {
            return "PhrasePart(__typename=" + this.__typename + ", onShoppingActionableIcon=" + this.onShoppingActionableIcon + ", egdsIconRating=" + this.egdsIconRating + ", egdsStylizedTextFragment=" + this.egdsStylizedTextFragment + ", egdsPlainText=" + this.egdsPlainText + ", shoppingLink=" + this.shoppingLink + ")";
        }
    }

    /* compiled from: LodgingCardGuestRating.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Loy/g2$h;", "", "", "__typename", "Loy/g2$d;", "onEGDSGraphicText", "<init>", "(Ljava/lang/String;Loy/g2$d;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Loy/g2$d;", "()Loy/g2$d;", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: oy.g2$h, reason: from toString */
    public static final /* data */ class TopRatedSentiment {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        public final OnEGDSGraphicText onEGDSGraphicText;

        public TopRatedSentiment(@NotNull String __typename, OnEGDSGraphicText onEGDSGraphicText) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            this.__typename = __typename;
            this.onEGDSGraphicText = onEGDSGraphicText;
        }

        /* renamed from: a, reason: from getter */
        public final OnEGDSGraphicText getOnEGDSGraphicText() {
            return this.onEGDSGraphicText;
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
            if (!(other instanceof TopRatedSentiment)) {
                return false;
            }
            TopRatedSentiment topRatedSentiment = (TopRatedSentiment) other;
            return Intrinsics.m123810e(this.__typename, topRatedSentiment.__typename) && Intrinsics.m123810e(this.onEGDSGraphicText, topRatedSentiment.onEGDSGraphicText);
        }

        public int hashCode() {
            int iHashCode = this.__typename.hashCode() * 31;
            OnEGDSGraphicText onEGDSGraphicText = this.onEGDSGraphicText;
            return iHashCode + (onEGDSGraphicText == null ? 0 : onEGDSGraphicText.hashCode());
        }

        @NotNull
        public String toString() {
            return "TopRatedSentiment(__typename=" + this.__typename + ", onEGDSGraphicText=" + this.onEGDSGraphicText + ")";
        }
    }

    public LodgingCardGuestRating(@NotNull List<PhrasePart> phraseParts, @NotNull List<TopRatedSentiment> topRatedSentiment, List<ActionId> list) {
        Intrinsics.checkNotNullParameter(phraseParts, "phraseParts");
        Intrinsics.checkNotNullParameter(topRatedSentiment, "topRatedSentiment");
        this.phraseParts = phraseParts;
        this.topRatedSentiment = topRatedSentiment;
        this.actionIds = list;
    }

    /* renamed from: a */
    public final List<ActionId> m183357a() {
        return this.actionIds;
    }

    @NotNull
    /* renamed from: b */
    public final List<PhrasePart> m183358b() {
        return this.phraseParts;
    }

    @NotNull
    /* renamed from: c */
    public final List<TopRatedSentiment> m183359c() {
        return this.topRatedSentiment;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof LodgingCardGuestRating)) {
            return false;
        }
        LodgingCardGuestRating lodgingCardGuestRating = (LodgingCardGuestRating) other;
        return Intrinsics.m123810e(this.phraseParts, lodgingCardGuestRating.phraseParts) && Intrinsics.m123810e(this.topRatedSentiment, lodgingCardGuestRating.topRatedSentiment) && Intrinsics.m123810e(this.actionIds, lodgingCardGuestRating.actionIds);
    }

    public int hashCode() {
        int iHashCode = ((this.phraseParts.hashCode() * 31) + this.topRatedSentiment.hashCode()) * 31;
        List<ActionId> list = this.actionIds;
        return iHashCode + (list == null ? 0 : list.hashCode());
    }

    @NotNull
    public String toString() {
        return "LodgingCardGuestRating(phraseParts=" + this.phraseParts + ", topRatedSentiment=" + this.topRatedSentiment + ", actionIds=" + this.actionIds + ")";
    }
}
