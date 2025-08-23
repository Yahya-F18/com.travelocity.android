package p579rl;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.cars.utils.CarConstants;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expedia.productdetails.navigation.ProductDetailsNavigationKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.GraphQLAction;
import com.expediagroup.p150ui.platform.mojo.protocol.model.IconElement;
import com.expediagroup.p150ui.platform.mojo.protocol.model.TextNodeElement;
import com.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys;
import com.salesforce.marketingcloud.storage.p158db.C20314k;
import io.ably.lib.transport.Defaults;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import ma.C46463b;
import ma.C46466c0;
import ma.C46499t;
import ma.InterfaceC46460a;
import ma.InterfaceC46510y0;
import md0.ContextInput;
import md0.PrimaryCarCriteriaInput;
import md0.ShoppingSearchCriteriaInput;
import md0.j63;
import md0.v33;
import org.jetbrains.annotations.NotNull;
import p674vl.C78015b;
import qa.InterfaceC62145g;
import sl.C69083h3;
import sl.C69185y3;
import tl.CarAction;
import tl.CarActionableItem;
import tl.CarMap;
import tl.CarOfferVendorLocationInfo;
import tl.DropOffFeature;

/* compiled from: CarDropOffSearchQuery.kt */
@Metadata(m122959d1 = {"\u0000b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b#\b\u0087\b\u0018\u0000 02\b\u0012\u0004\u0012\u00020\u00020\u0001:\u00191234'056*789:;<=>?@ABCD-EB\u001f\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000e\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u000e\u0010\rJ\u000f\u0010\u000f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u000f\u0010\rJ'\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0015\u001a\u00020\u0014H\u0016¢\u0006\u0004\b\u0017\u0010\u0018J\u0015\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00020\u0019H\u0016¢\u0006\u0004\b\u001a\u0010\u001bJ\u000f\u0010\u001d\u001a\u00020\u001cH\u0016¢\u0006\u0004\b\u001d\u0010\u001eJ\u0010\u0010\u001f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\u001f\u0010\rJ\u0010\u0010!\u001a\u00020 HÖ\u0001¢\u0006\u0004\b!\u0010\"J\u001a\u0010%\u001a\u00020\u00142\b\u0010$\u001a\u0004\u0018\u00010#HÖ\u0003¢\u0006\u0004\b%\u0010&R\u0017\u0010\u0004\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\b'\u0010(\u001a\u0004\b'\u0010)R\u0017\u0010\u0006\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b*\u0010+\u001a\u0004\b*\u0010,R\u0017\u0010\b\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\b-\u0010.\u001a\u0004\b-\u0010/¨\u0006F"}, m122960d2 = {"Lrl/b;", "Lma/y0;", "Lrl/b$i;", "Lmd0/u40;", "context", "Lmd0/wv2;", "primaryCarSearchCriteria", "Lmd0/ge3;", "secondaryCriteria", "<init>", "(Lmd0/u40;Lmd0/wv2;Lmd0/ge3;)V", "", "id", "()Ljava/lang/String;", GraphQLAction.JSON_PROPERTY_DOCUMENT, "name", "Lqa/g;", "writer", "Lma/c0;", "customScalarAdapters", "", "withDefaultValues", "", "serializeVariables", "(Lqa/g;Lma/c0;Z)V", "Lma/a;", "adapter", "()Lma/a;", "Lma/t;", "rootField", "()Lma/t;", "toString", "", "hashCode", "()I", "", "other", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lmd0/u40;", "()Lmd0/u40;", "b", "Lmd0/wv2;", "()Lmd0/wv2;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Lmd0/ge3;", "()Lmd0/ge3;", "d", "i", "e", PhoneLaunchActivity.TAG, "o", "w", "q", "n", "l", "m", "x", "p", Defaults.ABLY_VERSION_PARAM, "s", "k", "j", "g", "t", "y", "r", "u", "h", "cars_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: rl.b, reason: from toString */
/* loaded from: classes14.dex */
public final /* data */ class CarDropOffSearchQuery implements InterfaceC46510y0<Data> {

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    /* renamed from: e */
    public static final int f263294e = 8;

    /* renamed from: a, reason: from kotlin metadata and from toString */
    @NotNull
    public final ContextInput context;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    @NotNull
    public final PrimaryCarCriteriaInput primaryCarSearchCriteria;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    @NotNull
    public final ShoppingSearchCriteriaInput secondaryCriteria;

    /* compiled from: CarDropOffSearchQuery.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lrl/b$a;", "", "", "__typename", "Ltl/a;", "carAction", "<init>", "(Ljava/lang/String;Ltl/a;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Ltl/a;", "()Ltl/a;", "cars_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: rl.b$a, reason: from toString */
    public static final /* data */ class Action {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final CarAction carAction;

        public Action(@NotNull String __typename, @NotNull CarAction carAction) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(carAction, "carAction");
            this.__typename = __typename;
            this.carAction = carAction;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final CarAction getCarAction() {
            return this.carAction;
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
            if (!(other instanceof Action)) {
                return false;
            }
            Action action = (Action) other;
            return Intrinsics.m123810e(this.__typename, action.__typename) && Intrinsics.m123810e(this.carAction, action.carAction);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.carAction.hashCode();
        }

        @NotNull
        public String toString() {
            return "Action(__typename=" + this.__typename + ", carAction=" + this.carAction + ")";
        }
    }

    /* compiled from: CarDropOffSearchQuery.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0019\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0011\u0010\u0013R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0014\u0010\t¨\u0006\u0016"}, m122960d2 = {"Lrl/b$b;", "", "Lrl/b$n;", IconElement.JSON_PROPERTY_ICON, "", TextNodeElement.JSON_PROPERTY_TEXT, "<init>", "(Lrl/b$n;Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lrl/b$n;", "()Lrl/b$n;", "b", "Ljava/lang/String;", "cars_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: rl.b$b, reason: from toString */
    public static final /* data */ class Attribute {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        public final Icon1 icon;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final String text;

        public Attribute(Icon1 icon1, @NotNull String text) {
            Intrinsics.checkNotNullParameter(text, "text");
            this.icon = icon1;
            this.text = text;
        }

        /* renamed from: a, reason: from getter */
        public final Icon1 getIcon() {
            return this.icon;
        }

        @NotNull
        /* renamed from: b, reason: from getter */
        public final String getText() {
            return this.text;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Attribute)) {
                return false;
            }
            Attribute attribute = (Attribute) other;
            return Intrinsics.m123810e(this.icon, attribute.icon) && Intrinsics.m123810e(this.text, attribute.text);
        }

        public int hashCode() {
            Icon1 icon1 = this.icon;
            return ((icon1 == null ? 0 : icon1.hashCode()) * 31) + this.text.hashCode();
        }

        @NotNull
        public String toString() {
            return "Attribute(icon=" + this.icon + ", text=" + this.text + ")";
        }
    }

    /* compiled from: CarDropOffSearchQuery.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lrl/b$c;", "", "", "__typename", "Ltl/d;", "carActionableItem", "<init>", "(Ljava/lang/String;Ltl/d;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Ltl/d;", "()Ltl/d;", "cars_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: rl.b$c, reason: from toString */
    public static final /* data */ class Button {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final CarActionableItem carActionableItem;

        public Button(@NotNull String __typename, @NotNull CarActionableItem carActionableItem) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(carActionableItem, "carActionableItem");
            this.__typename = __typename;
            this.carActionableItem = carActionableItem;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final CarActionableItem getCarActionableItem() {
            return this.carActionableItem;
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
            if (!(other instanceof Button)) {
                return false;
            }
            Button button = (Button) other;
            return Intrinsics.m123810e(this.__typename, button.__typename) && Intrinsics.m123810e(this.carActionableItem, button.carActionableItem);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.carActionableItem.hashCode();
        }

        @NotNull
        public String toString() {
            return "Button(__typename=" + this.__typename + ", carActionableItem=" + this.carActionableItem + ")";
        }
    }

    /* compiled from: CarDropOffSearchQuery.kt */
    @Metadata(m122959d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0018\b\u0087\b\u0018\u00002\u00020\u0001B?\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\r\u001a\u00020\f\u0012\u0006\u0010\u000f\u001a\u00020\u000e¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0013\u001a\u00020\u0012HÖ\u0001¢\u0006\u0004\b\u0013\u0010\u0014J\u0010\u0010\u0016\u001a\u00020\u0015HÖ\u0001¢\u0006\u0004\b\u0016\u0010\u0017J\u001a\u0010\u001a\u001a\u00020\u00192\b\u0010\u0018\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u001a\u0010\u001bR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u001e\u0010\u001fR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b \u0010!\u001a\u0004\b\"\u0010#R\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b$\u0010%\u001a\u0004\b&\u0010'R\u0017\u0010\t\u001a\u00020\b8\u0006¢\u0006\f\n\u0004\b&\u0010(\u001a\u0004\b \u0010)R\u0017\u0010\u000b\u001a\u00020\n8\u0006¢\u0006\f\n\u0004\b\u001e\u0010*\u001a\u0004\b\u001c\u0010+R\u0017\u0010\r\u001a\u00020\f8\u0006¢\u0006\f\n\u0004\b\"\u0010,\u001a\u0004\b$\u0010-R\u0017\u0010\u000f\u001a\u00020\u000e8\u0006¢\u0006\f\n\u0004\b.\u0010/\u001a\u0004\b.\u00100¨\u00061"}, m122960d2 = {"Lrl/b$d;", "", "Lrl/b$w;", "vehicle", "Lrl/b$x;", OTUXParamsKeys.OT_UX_VENDOR, "Lrl/b$v;", "tripLocations", "Lrl/b$j;", "detailsContext", "Lrl/b$g;", "carPriceDetail", "Lrl/b$t;", "selectButton", "Lrl/b$y;", "viewMap", "<init>", "(Lrl/b$w;Lrl/b$x;Lrl/b$v;Lrl/b$j;Lrl/b$g;Lrl/b$t;Lrl/b$y;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lrl/b$w;", "e", "()Lrl/b$w;", "b", "Lrl/b$x;", PhoneLaunchActivity.TAG, "()Lrl/b$x;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Lrl/b$v;", "d", "()Lrl/b$v;", "Lrl/b$j;", "()Lrl/b$j;", "Lrl/b$g;", "()Lrl/b$g;", "Lrl/b$t;", "()Lrl/b$t;", "g", "Lrl/b$y;", "()Lrl/b$y;", "cars_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: rl.b$d, reason: from toString */
    public static final /* data */ class CarDropOffOfferCard {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final Vehicle vehicle;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final Vendor vendor;

        /* renamed from: c, reason: from kotlin metadata and from toString */
        @NotNull
        public final TripLocations tripLocations;

        /* renamed from: d, reason: from kotlin metadata and from toString */
        @NotNull
        public final DetailsContext detailsContext;

        /* renamed from: e, reason: from kotlin metadata and from toString */
        @NotNull
        public final CarPriceDetail carPriceDetail;

        /* renamed from: f, reason: from kotlin metadata and from toString */
        @NotNull
        public final SelectButton selectButton;

        /* renamed from: g, reason: from kotlin metadata and from toString */
        @NotNull
        public final ViewMap viewMap;

        public CarDropOffOfferCard(@NotNull Vehicle vehicle, @NotNull Vendor vendor, @NotNull TripLocations tripLocations, @NotNull DetailsContext detailsContext, @NotNull CarPriceDetail carPriceDetail, @NotNull SelectButton selectButton, @NotNull ViewMap viewMap) {
            Intrinsics.checkNotNullParameter(vehicle, "vehicle");
            Intrinsics.checkNotNullParameter(vendor, "vendor");
            Intrinsics.checkNotNullParameter(tripLocations, "tripLocations");
            Intrinsics.checkNotNullParameter(detailsContext, "detailsContext");
            Intrinsics.checkNotNullParameter(carPriceDetail, "carPriceDetail");
            Intrinsics.checkNotNullParameter(selectButton, "selectButton");
            Intrinsics.checkNotNullParameter(viewMap, "viewMap");
            this.vehicle = vehicle;
            this.vendor = vendor;
            this.tripLocations = tripLocations;
            this.detailsContext = detailsContext;
            this.carPriceDetail = carPriceDetail;
            this.selectButton = selectButton;
            this.viewMap = viewMap;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final CarPriceDetail getCarPriceDetail() {
            return this.carPriceDetail;
        }

        @NotNull
        /* renamed from: b, reason: from getter */
        public final DetailsContext getDetailsContext() {
            return this.detailsContext;
        }

        @NotNull
        /* renamed from: c, reason: from getter */
        public final SelectButton getSelectButton() {
            return this.selectButton;
        }

        @NotNull
        /* renamed from: d, reason: from getter */
        public final TripLocations getTripLocations() {
            return this.tripLocations;
        }

        @NotNull
        /* renamed from: e, reason: from getter */
        public final Vehicle getVehicle() {
            return this.vehicle;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof CarDropOffOfferCard)) {
                return false;
            }
            CarDropOffOfferCard carDropOffOfferCard = (CarDropOffOfferCard) other;
            return Intrinsics.m123810e(this.vehicle, carDropOffOfferCard.vehicle) && Intrinsics.m123810e(this.vendor, carDropOffOfferCard.vendor) && Intrinsics.m123810e(this.tripLocations, carDropOffOfferCard.tripLocations) && Intrinsics.m123810e(this.detailsContext, carDropOffOfferCard.detailsContext) && Intrinsics.m123810e(this.carPriceDetail, carDropOffOfferCard.carPriceDetail) && Intrinsics.m123810e(this.selectButton, carDropOffOfferCard.selectButton) && Intrinsics.m123810e(this.viewMap, carDropOffOfferCard.viewMap);
        }

        @NotNull
        /* renamed from: f, reason: from getter */
        public final Vendor getVendor() {
            return this.vendor;
        }

        @NotNull
        /* renamed from: g, reason: from getter */
        public final ViewMap getViewMap() {
            return this.viewMap;
        }

        public int hashCode() {
            return (((((((((((this.vehicle.hashCode() * 31) + this.vendor.hashCode()) * 31) + this.tripLocations.hashCode()) * 31) + this.detailsContext.hashCode()) * 31) + this.carPriceDetail.hashCode()) * 31) + this.selectButton.hashCode()) * 31) + this.viewMap.hashCode();
        }

        @NotNull
        public String toString() {
            return "CarDropOffOfferCard(vehicle=" + this.vehicle + ", vendor=" + this.vendor + ", tripLocations=" + this.tripLocations + ", detailsContext=" + this.detailsContext + ", carPriceDetail=" + this.carPriceDetail + ", selectButton=" + this.selectButton + ", viewMap=" + this.viewMap + ")";
        }
    }

    /* compiled from: CarDropOffSearchQuery.kt */
    @Metadata(m122959d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0011\b\u0087\b\u0018\u00002\u00020\u0001B9\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006\u0012\b\u0010\n\u001a\u0004\u0018\u00010\t\u0012\b\u0010\f\u001a\u0004\u0018\u00010\u000b¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u000f\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u0010\u0010\u0012\u001a\u00020\u0011HÖ\u0001¢\u0006\u0004\b\u0012\u0010\u0013J\u001a\u0010\u0016\u001a\u00020\u00152\b\u0010\u0014\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0016\u0010\u0017R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u001a\u0010\u001bR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u001c\u0010\u0010R\u001d\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u00068\u0006¢\u0006\f\n\u0004\b\u001a\u0010\u001e\u001a\u0004\b\u0018\u0010\u001fR\u0019\u0010\n\u001a\u0004\u0018\u00010\t8\u0006¢\u0006\f\n\u0004\b \u0010!\u001a\u0004\b \u0010\"R\u0019\u0010\f\u001a\u0004\u0018\u00010\u000b8\u0006¢\u0006\f\n\u0004\b#\u0010$\u001a\u0004\b#\u0010%¨\u0006&"}, m122960d2 = {"Lrl/b$e;", "", "Lrl/b$f;", "carDropOffTitle", "", "carDropOffOfferCardTitle", "", "Lrl/b$d;", "carDropOffOfferCard", "Lrl/b$r;", "map", "Lrl/b$u;", "shareFeedbackAction", "<init>", "(Lrl/b$f;Ljava/lang/String;Ljava/util/List;Lrl/b$r;Lrl/b$u;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lrl/b$f;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "()Lrl/b$f;", "b", "Ljava/lang/String;", "Ljava/util/List;", "()Ljava/util/List;", "d", "Lrl/b$r;", "()Lrl/b$r;", "e", "Lrl/b$u;", "()Lrl/b$u;", "cars_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: rl.b$e, reason: from toString */
    public static final /* data */ class CarDropOffSearch {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final CarDropOffTitle carDropOffTitle;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final String carDropOffOfferCardTitle;

        /* renamed from: c, reason: from kotlin metadata and from toString */
        @NotNull
        public final List<CarDropOffOfferCard> carDropOffOfferCard;

        /* renamed from: d, reason: from kotlin metadata and from toString */
        public final Map map;

        /* renamed from: e, reason: from kotlin metadata and from toString */
        public final ShareFeedbackAction shareFeedbackAction;

        public CarDropOffSearch(@NotNull CarDropOffTitle carDropOffTitle, @NotNull String carDropOffOfferCardTitle, @NotNull List<CarDropOffOfferCard> carDropOffOfferCard, Map map, ShareFeedbackAction shareFeedbackAction) {
            Intrinsics.checkNotNullParameter(carDropOffTitle, "carDropOffTitle");
            Intrinsics.checkNotNullParameter(carDropOffOfferCardTitle, "carDropOffOfferCardTitle");
            Intrinsics.checkNotNullParameter(carDropOffOfferCard, "carDropOffOfferCard");
            this.carDropOffTitle = carDropOffTitle;
            this.carDropOffOfferCardTitle = carDropOffOfferCardTitle;
            this.carDropOffOfferCard = carDropOffOfferCard;
            this.map = map;
            this.shareFeedbackAction = shareFeedbackAction;
        }

        @NotNull
        /* renamed from: a */
        public final List<CarDropOffOfferCard> m205654a() {
            return this.carDropOffOfferCard;
        }

        @NotNull
        /* renamed from: b, reason: from getter */
        public final String getCarDropOffOfferCardTitle() {
            return this.carDropOffOfferCardTitle;
        }

        @NotNull
        /* renamed from: c, reason: from getter */
        public final CarDropOffTitle getCarDropOffTitle() {
            return this.carDropOffTitle;
        }

        /* renamed from: d, reason: from getter */
        public final Map getMap() {
            return this.map;
        }

        /* renamed from: e, reason: from getter */
        public final ShareFeedbackAction getShareFeedbackAction() {
            return this.shareFeedbackAction;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof CarDropOffSearch)) {
                return false;
            }
            CarDropOffSearch carDropOffSearch = (CarDropOffSearch) other;
            return Intrinsics.m123810e(this.carDropOffTitle, carDropOffSearch.carDropOffTitle) && Intrinsics.m123810e(this.carDropOffOfferCardTitle, carDropOffSearch.carDropOffOfferCardTitle) && Intrinsics.m123810e(this.carDropOffOfferCard, carDropOffSearch.carDropOffOfferCard) && Intrinsics.m123810e(this.map, carDropOffSearch.map) && Intrinsics.m123810e(this.shareFeedbackAction, carDropOffSearch.shareFeedbackAction);
        }

        public int hashCode() {
            int iHashCode = ((((this.carDropOffTitle.hashCode() * 31) + this.carDropOffOfferCardTitle.hashCode()) * 31) + this.carDropOffOfferCard.hashCode()) * 31;
            Map map = this.map;
            int iHashCode2 = (iHashCode + (map == null ? 0 : map.hashCode())) * 31;
            ShareFeedbackAction shareFeedbackAction = this.shareFeedbackAction;
            return iHashCode2 + (shareFeedbackAction != null ? shareFeedbackAction.hashCode() : 0);
        }

        @NotNull
        public String toString() {
            return "CarDropOffSearch(carDropOffTitle=" + this.carDropOffTitle + ", carDropOffOfferCardTitle=" + this.carDropOffOfferCardTitle + ", carDropOffOfferCard=" + this.carDropOffOfferCard + ", map=" + this.map + ", shareFeedbackAction=" + this.shareFeedbackAction + ")";
        }
    }

    /* compiled from: CarDropOffSearchQuery.kt */
    @Metadata(m122959d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\f\b\u0087\b\u0018\u00002\u00020\u0001B)\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\u000b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\u000e\u001a\u00020\rHÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u001a\u0010\u0012\u001a\u00020\u00112\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0012\u0010\u0013R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\fR\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0015\u001a\u0004\b\u0018\u0010\fR\u0017\u0010\u0006\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u0017\u0010\u001aR\u0017\u0010\b\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u001b\u001a\u0004\b\u0014\u0010\u001c¨\u0006\u001d"}, m122960d2 = {"Lrl/b$f;", "", "", "url", TextNodeElement.JSON_PROPERTY_TEXT, "Lrl/b$o;", IconElement.JSON_PROPERTY_ICON, "Lrl/b$a;", "action", "<init>", "(Ljava/lang/String;Ljava/lang/String;Lrl/b$o;Lrl/b$a;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "d", "b", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Lrl/b$o;", "()Lrl/b$o;", "Lrl/b$a;", "()Lrl/b$a;", "cars_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: rl.b$f, reason: from toString */
    public static final /* data */ class CarDropOffTitle {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        public final String url;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final String text;

        /* renamed from: c, reason: from kotlin metadata and from toString */
        @NotNull
        public final Icon icon;

        /* renamed from: d, reason: from kotlin metadata and from toString */
        @NotNull
        public final Action action;

        public CarDropOffTitle(String str, @NotNull String text, @NotNull Icon icon, @NotNull Action action) {
            Intrinsics.checkNotNullParameter(text, "text");
            Intrinsics.checkNotNullParameter(icon, "icon");
            Intrinsics.checkNotNullParameter(action, "action");
            this.url = str;
            this.text = text;
            this.icon = icon;
            this.action = action;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final Action getAction() {
            return this.action;
        }

        @NotNull
        /* renamed from: b, reason: from getter */
        public final Icon getIcon() {
            return this.icon;
        }

        @NotNull
        /* renamed from: c, reason: from getter */
        public final String getText() {
            return this.text;
        }

        /* renamed from: d, reason: from getter */
        public final String getUrl() {
            return this.url;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof CarDropOffTitle)) {
                return false;
            }
            CarDropOffTitle carDropOffTitle = (CarDropOffTitle) other;
            return Intrinsics.m123810e(this.url, carDropOffTitle.url) && Intrinsics.m123810e(this.text, carDropOffTitle.text) && Intrinsics.m123810e(this.icon, carDropOffTitle.icon) && Intrinsics.m123810e(this.action, carDropOffTitle.action);
        }

        public int hashCode() {
            String str = this.url;
            return ((((((str == null ? 0 : str.hashCode()) * 31) + this.text.hashCode()) * 31) + this.icon.hashCode()) * 31) + this.action.hashCode();
        }

        @NotNull
        public String toString() {
            return "CarDropOffTitle(url=" + this.url + ", text=" + this.text + ", icon=" + this.icon + ", action=" + this.action + ")";
        }
    }

    /* compiled from: CarDropOffSearchQuery.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u000e\u0010\u0005\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u001f\u0010\u0005\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lrl/b$g;", "", "", "priceTitle", "", "priceSubInfo", "<init>", "(Ljava/lang/String;Ljava/util/List;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Ljava/util/List;", "()Ljava/util/List;", "cars_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: rl.b$g, reason: from toString */
    public static final /* data */ class CarPriceDetail {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String priceTitle;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        public final List<String> priceSubInfo;

        public CarPriceDetail(@NotNull String priceTitle, List<String> list) {
            Intrinsics.checkNotNullParameter(priceTitle, "priceTitle");
            this.priceTitle = priceTitle;
            this.priceSubInfo = list;
        }

        /* renamed from: a */
        public final List<String> m205663a() {
            return this.priceSubInfo;
        }

        @NotNull
        /* renamed from: b, reason: from getter */
        public final String getPriceTitle() {
            return this.priceTitle;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof CarPriceDetail)) {
                return false;
            }
            CarPriceDetail carPriceDetail = (CarPriceDetail) other;
            return Intrinsics.m123810e(this.priceTitle, carPriceDetail.priceTitle) && Intrinsics.m123810e(this.priceSubInfo, carPriceDetail.priceSubInfo);
        }

        public int hashCode() {
            int iHashCode = this.priceTitle.hashCode() * 31;
            List<String> list = this.priceSubInfo;
            return iHashCode + (list == null ? 0 : list.hashCode());
        }

        @NotNull
        public String toString() {
            return "CarPriceDetail(priceTitle=" + this.priceTitle + ", priceSubInfo=" + this.priceSubInfo + ")";
        }
    }

    /* compiled from: CarDropOffSearchQuery.kt */
    @Metadata(m122959d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0007\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0011\u0010\u0007\u001a\u00020\u00048F¢\u0006\u0006\u001a\u0004\b\u0005\u0010\u0006R\u0014\u0010\b\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\b\u0010\tR\u0014\u0010\n\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\n\u0010\t¨\u0006\u000b"}, m122960d2 = {"Lrl/b$h;", "", "<init>", "()V", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Ljava/lang/String;", "OPERATION_DOCUMENT", "OPERATION_ID", "Ljava/lang/String;", "OPERATION_NAME", "cars_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: rl.b$h, reason: from kotlin metadata */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        /* renamed from: a */
        public final String m205665a() {
            return "query CarDropOffSearch($context: ContextInput!, $primaryCarSearchCriteria: PrimaryCarCriteriaInput!, $secondaryCriteria: ShoppingSearchCriteriaInput!) { carDropOffSearch(context: $context, primaryCarSearchCriteria: $primaryCarSearchCriteria, secondaryCriteria: $secondaryCriteria) { carDropOffTitle { url text icon { __typename ...icon } action { __typename ...carAction } } carDropOffOfferCardTitle carDropOffOfferCard { vehicle { image { __typename ...image } category description attributes { icon { __typename ...icon } text } features { __typename ...dropOffFeature } fuelInfo { __typename ...dropOffFeature } } vendor { image { __typename ...image } } tripLocations { pickUpLocation { __typename ...carOfferVendorLocationInfo } dropOffLocation { __typename ...carOfferVendorLocationInfo } } detailsContext { carOfferToken selectedAccessories rewardPointsSelection continuationContextualId } carPriceDetail { priceTitle priceSubInfo } selectButton { __typename ...carActionableItem } viewMap { __typename ...carActionableItem } } map { __typename ...CarMap } shareFeedbackAction { text button { __typename ...carActionableItem } } } }  fragment icon on Icon { id description size token theme title spotLight }  fragment carAnalytics on CarAnalytics { __typename linkName referrerId }  fragment carAction on CarAction { actionType accessibility analytics { __typename ...carAnalytics } }  fragment clientSideAnalytics on ClientSideAnalytics { linkName referrerId eventType }  fragment image on Image { aspectRatio description url thumbnailClickAnalytics { __typename ...clientSideAnalytics } }  fragment dropOffFeature on VehicleFeature { icon { __typename ...icon } text info { vehicleFeatureDialog { title text buttonText } } }  fragment carOfferVendorLocationInfo on CarOfferVendorLocationInfo { icon { __typename ...icon } text locationSubInfo }  fragment carActionableItem on CarActionableItem { url { value relativePath } action { __typename ...carAction } text icon { __typename ...icon } tel { phoneNumber value } }  fragment CoordinateObject on Coordinates { __typename latitude longitude }  fragment carOfferBadge on CarOfferBadge { __typename icon { __typename ...icon } mark { id url { value } } text theme }  fragment carPriceInfo on CarPriceInfo { accessibility qualifier formattedValue }  fragment carPriceAdditionalInfo on CarPriceAdditionalInfo { accessibilityIdentifier { accessibilityLabel objectIdentifier } priceAdditionalInfo }  fragment offerPriceSummary on CarPriceSummary { discountBadge { __typename ...carOfferBadge } lead { __typename ...carPriceInfo } total { __typename ...carPriceInfo } strikeThroughFirst loyaltyPointsOption { formattedPoints leadingCaption pointsFirst } accessibility paymentInfo { icon { __typename ...icon } text additionalPaymentInfo } carPriceAdditionalInfo { __typename ...carPriceAdditionalInfo } priceAdditionalInfo reference { price { formatted } } }  fragment carPriceDetail on CarPriceDetail { priceSubInfo priceTitle }  fragment carDetailContext on CarDetailContext { carOfferToken continuationContextualId optionToken principalToken selectedAccessories optionAction rewardPointsSelection }  fragment CarMapItemCard on CarMapItemCard { __typename ... on CarMapPickupLocationCard { __typename action { __typename ...carAction } address distance seeCarsButtonText superlative vendorImage { __typename ...image } vendorLocationId priceSummary { __typename ...offerPriceSummary } } ... on CarMapSearchLocationCard { __typename text title } ... on CarMapDropOffLocationCard { address carPriceDetail { __typename ...carPriceDetail } detailsContext { __typename ...carDetailContext } distance selectButton { __typename ...carActionableItem } superlative vendorImage { __typename ...image } vendorLocationId } }  fragment CarMapMarker on CarMapMarker { __typename ... on CarItemCardMapMarker { __typename action { __typename ...carAction } coordinates { __typename ...CoordinateObject } type itemCard { __typename ...CarMapItemCard } } }  fragment CarMap on CarMap { __typename center { __typename ...CoordinateObject } closeIcon { __typename ...icon } closeAction { __typename ...carAction } mapButton { __typename ...carActionableItem } text title zoomLevel markers { __typename ...CarMapMarker } }";
        }

        public Companion() {
        }
    }

    /* compiled from: CarDropOffSearchQuery.kt */
    @Metadata(m122959d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\fHÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014¨\u0006\u0015"}, m122960d2 = {"Lrl/b$i;", "Lma/y0$a;", "Lrl/b$e;", "carDropOffSearch", "<init>", "(Lrl/b$e;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "d", "Lrl/b$e;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Lrl/b$e;", "cars_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: rl.b$i, reason: from toString */
    public static final /* data */ class Data implements InterfaceC46510y0.a {

        /* renamed from: d, reason: from kotlin metadata and from toString */
        @NotNull
        public final CarDropOffSearch carDropOffSearch;

        public Data(@NotNull CarDropOffSearch carDropOffSearch) {
            Intrinsics.checkNotNullParameter(carDropOffSearch, "carDropOffSearch");
            this.carDropOffSearch = carDropOffSearch;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final CarDropOffSearch getCarDropOffSearch() {
            return this.carDropOffSearch;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof Data) && Intrinsics.m123810e(this.carDropOffSearch, ((Data) other).carDropOffSearch);
        }

        public int hashCode() {
            return this.carDropOffSearch.hashCode();
        }

        @NotNull
        public String toString() {
            return "Data(carDropOffSearch=" + this.carDropOffSearch + ")";
        }
    }

    /* compiled from: CarDropOffSearchQuery.kt */
    @Metadata(m122959d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\f\b\u0087\b\u0018\u00002\u00020\u0001B3\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u000e\u0010\u0005\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\u000b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\u000e\u001a\u00020\rHÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u001a\u0010\u0012\u001a\u00020\u00112\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0012\u0010\u0013R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0014\u0010\fR\u001f\u0010\u0005\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019R\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u001a\u0010\u001cR\u0019\u0010\b\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0015\u001a\u0004\b\u0016\u0010\f¨\u0006\u001d"}, m122960d2 = {"Lrl/b$j;", "", "", CarConstants.CAR_OFFER_TOKEN, "", "selectedAccessories", "Lmd0/j63;", "rewardPointsSelection", "continuationContextualId", "<init>", "(Ljava/lang/String;Ljava/util/List;Lmd0/j63;Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Ljava/util/List;", "d", "()Ljava/util/List;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Lmd0/j63;", "()Lmd0/j63;", "cars_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: rl.b$j, reason: from toString */
    public static final /* data */ class DetailsContext {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String carOfferToken;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        public final List<String> selectedAccessories;

        /* renamed from: c, reason: from kotlin metadata and from toString */
        public final j63 rewardPointsSelection;

        /* renamed from: d, reason: from kotlin metadata and from toString */
        public final String continuationContextualId;

        public DetailsContext(@NotNull String carOfferToken, List<String> list, j63 j63Var, String str) {
            Intrinsics.checkNotNullParameter(carOfferToken, "carOfferToken");
            this.carOfferToken = carOfferToken;
            this.selectedAccessories = list;
            this.rewardPointsSelection = j63Var;
            this.continuationContextualId = str;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final String getCarOfferToken() {
            return this.carOfferToken;
        }

        /* renamed from: b, reason: from getter */
        public final String getContinuationContextualId() {
            return this.continuationContextualId;
        }

        /* renamed from: c, reason: from getter */
        public final j63 getRewardPointsSelection() {
            return this.rewardPointsSelection;
        }

        /* renamed from: d */
        public final List<String> m205670d() {
            return this.selectedAccessories;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof DetailsContext)) {
                return false;
            }
            DetailsContext detailsContext = (DetailsContext) other;
            return Intrinsics.m123810e(this.carOfferToken, detailsContext.carOfferToken) && Intrinsics.m123810e(this.selectedAccessories, detailsContext.selectedAccessories) && this.rewardPointsSelection == detailsContext.rewardPointsSelection && Intrinsics.m123810e(this.continuationContextualId, detailsContext.continuationContextualId);
        }

        public int hashCode() {
            int iHashCode = this.carOfferToken.hashCode() * 31;
            List<String> list = this.selectedAccessories;
            int iHashCode2 = (iHashCode + (list == null ? 0 : list.hashCode())) * 31;
            j63 j63Var = this.rewardPointsSelection;
            int iHashCode3 = (iHashCode2 + (j63Var == null ? 0 : j63Var.hashCode())) * 31;
            String str = this.continuationContextualId;
            return iHashCode3 + (str != null ? str.hashCode() : 0);
        }

        @NotNull
        public String toString() {
            return "DetailsContext(carOfferToken=" + this.carOfferToken + ", selectedAccessories=" + this.selectedAccessories + ", rewardPointsSelection=" + this.rewardPointsSelection + ", continuationContextualId=" + this.continuationContextualId + ")";
        }
    }

    /* compiled from: CarDropOffSearchQuery.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lrl/b$k;", "", "", "__typename", "Ltl/v3;", "carOfferVendorLocationInfo", "<init>", "(Ljava/lang/String;Ltl/v3;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Ltl/v3;", "()Ltl/v3;", "cars_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: rl.b$k, reason: from toString */
    public static final /* data */ class DropOffLocation {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final CarOfferVendorLocationInfo carOfferVendorLocationInfo;

        public DropOffLocation(@NotNull String __typename, @NotNull CarOfferVendorLocationInfo carOfferVendorLocationInfo) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(carOfferVendorLocationInfo, "carOfferVendorLocationInfo");
            this.__typename = __typename;
            this.carOfferVendorLocationInfo = carOfferVendorLocationInfo;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final CarOfferVendorLocationInfo getCarOfferVendorLocationInfo() {
            return this.carOfferVendorLocationInfo;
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
            if (!(other instanceof DropOffLocation)) {
                return false;
            }
            DropOffLocation dropOffLocation = (DropOffLocation) other;
            return Intrinsics.m123810e(this.__typename, dropOffLocation.__typename) && Intrinsics.m123810e(this.carOfferVendorLocationInfo, dropOffLocation.carOfferVendorLocationInfo);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.carOfferVendorLocationInfo.hashCode();
        }

        @NotNull
        public String toString() {
            return "DropOffLocation(__typename=" + this.__typename + ", carOfferVendorLocationInfo=" + this.carOfferVendorLocationInfo + ")";
        }
    }

    /* compiled from: CarDropOffSearchQuery.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lrl/b$l;", "", "", "__typename", "Ltl/u8;", "dropOffFeature", "<init>", "(Ljava/lang/String;Ltl/u8;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Ltl/u8;", "()Ltl/u8;", "cars_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: rl.b$l, reason: from toString */
    public static final /* data */ class Feature {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final DropOffFeature dropOffFeature;

        public Feature(@NotNull String __typename, @NotNull DropOffFeature dropOffFeature) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(dropOffFeature, "dropOffFeature");
            this.__typename = __typename;
            this.dropOffFeature = dropOffFeature;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final DropOffFeature getDropOffFeature() {
            return this.dropOffFeature;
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
            if (!(other instanceof Feature)) {
                return false;
            }
            Feature feature = (Feature) other;
            return Intrinsics.m123810e(this.__typename, feature.__typename) && Intrinsics.m123810e(this.dropOffFeature, feature.dropOffFeature);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.dropOffFeature.hashCode();
        }

        @NotNull
        public String toString() {
            return "Feature(__typename=" + this.__typename + ", dropOffFeature=" + this.dropOffFeature + ")";
        }
    }

    /* compiled from: CarDropOffSearchQuery.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lrl/b$m;", "", "", "__typename", "Ltl/u8;", "dropOffFeature", "<init>", "(Ljava/lang/String;Ltl/u8;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Ltl/u8;", "()Ltl/u8;", "cars_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: rl.b$m, reason: from toString */
    public static final /* data */ class FuelInfo {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final DropOffFeature dropOffFeature;

        public FuelInfo(@NotNull String __typename, @NotNull DropOffFeature dropOffFeature) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(dropOffFeature, "dropOffFeature");
            this.__typename = __typename;
            this.dropOffFeature = dropOffFeature;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final DropOffFeature getDropOffFeature() {
            return this.dropOffFeature;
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
            if (!(other instanceof FuelInfo)) {
                return false;
            }
            FuelInfo fuelInfo = (FuelInfo) other;
            return Intrinsics.m123810e(this.__typename, fuelInfo.__typename) && Intrinsics.m123810e(this.dropOffFeature, fuelInfo.dropOffFeature);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.dropOffFeature.hashCode();
        }

        @NotNull
        public String toString() {
            return "FuelInfo(__typename=" + this.__typename + ", dropOffFeature=" + this.dropOffFeature + ")";
        }
    }

    /* compiled from: CarDropOffSearchQuery.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lrl/b$n;", "", "", "__typename", "Lcom/bex/graphqlmodels/egds/fragment/Icon;", IconElement.JSON_PROPERTY_ICON, "<init>", "(Ljava/lang/String;Lcom/bex/graphqlmodels/egds/fragment/Icon;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lcom/bex/graphqlmodels/egds/fragment/Icon;", "()Lcom/bex/graphqlmodels/egds/fragment/Icon;", "cars_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: rl.b$n, reason: from toString */
    public static final /* data */ class Icon1 {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final com.bex.graphqlmodels.egds.fragment.Icon icon;

        public Icon1(@NotNull String __typename, @NotNull com.bex.graphqlmodels.egds.fragment.Icon icon) {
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
            if (!(other instanceof Icon1)) {
                return false;
            }
            Icon1 icon1 = (Icon1) other;
            return Intrinsics.m123810e(this.__typename, icon1.__typename) && Intrinsics.m123810e(this.icon, icon1.icon);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.icon.hashCode();
        }

        @NotNull
        public String toString() {
            return "Icon1(__typename=" + this.__typename + ", icon=" + this.icon + ")";
        }
    }

    /* compiled from: CarDropOffSearchQuery.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lrl/b$o;", "", "", "__typename", "Lcom/bex/graphqlmodels/egds/fragment/Icon;", IconElement.JSON_PROPERTY_ICON, "<init>", "(Ljava/lang/String;Lcom/bex/graphqlmodels/egds/fragment/Icon;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lcom/bex/graphqlmodels/egds/fragment/Icon;", "()Lcom/bex/graphqlmodels/egds/fragment/Icon;", "cars_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: rl.b$o, reason: from toString */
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

    /* compiled from: CarDropOffSearchQuery.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lrl/b$p;", "", "", "__typename", "Lke/c2;", ProductDetailsNavigationKt.PRODUCT_DETAILS_IMAGE_ARG, "<init>", "(Ljava/lang/String;Lke/c2;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lke/c2;", "()Lke/c2;", "cars_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: rl.b$p, reason: from toString */
    public static final /* data */ class Image1 {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final ke.Image image;

        public Image1(@NotNull String __typename, @NotNull ke.Image image) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(image, "image");
            this.__typename = __typename;
            this.image = image;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final ke.Image getImage() {
            return this.image;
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
            if (!(other instanceof Image1)) {
                return false;
            }
            Image1 image1 = (Image1) other;
            return Intrinsics.m123810e(this.__typename, image1.__typename) && Intrinsics.m123810e(this.image, image1.image);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.image.hashCode();
        }

        @NotNull
        public String toString() {
            return "Image1(__typename=" + this.__typename + ", image=" + this.image + ")";
        }
    }

    /* compiled from: CarDropOffSearchQuery.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lrl/b$q;", "", "", "__typename", "Lke/c2;", ProductDetailsNavigationKt.PRODUCT_DETAILS_IMAGE_ARG, "<init>", "(Ljava/lang/String;Lke/c2;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lke/c2;", "()Lke/c2;", "cars_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: rl.b$q, reason: from toString */
    public static final /* data */ class Image {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final ke.Image image;

        public Image(@NotNull String __typename, @NotNull ke.Image image) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(image, "image");
            this.__typename = __typename;
            this.image = image;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final ke.Image getImage() {
            return this.image;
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
            if (!(other instanceof Image)) {
                return false;
            }
            Image image = (Image) other;
            return Intrinsics.m123810e(this.__typename, image.__typename) && Intrinsics.m123810e(this.image, image.image);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.image.hashCode();
        }

        @NotNull
        public String toString() {
            return "Image(__typename=" + this.__typename + ", image=" + this.image + ")";
        }
    }

    /* compiled from: CarDropOffSearchQuery.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lrl/b$r;", "", "", "__typename", "Ltl/n1;", "carMap", "<init>", "(Ljava/lang/String;Ltl/n1;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Ltl/n1;", "()Ltl/n1;", "cars_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: rl.b$r, reason: from toString */
    public static final /* data */ class Map {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final CarMap carMap;

        public Map(@NotNull String __typename, @NotNull CarMap carMap) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(carMap, "carMap");
            this.__typename = __typename;
            this.carMap = carMap;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final CarMap getCarMap() {
            return this.carMap;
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
            if (!(other instanceof Map)) {
                return false;
            }
            Map map = (Map) other;
            return Intrinsics.m123810e(this.__typename, map.__typename) && Intrinsics.m123810e(this.carMap, map.carMap);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.carMap.hashCode();
        }

        @NotNull
        public String toString() {
            return "Map(__typename=" + this.__typename + ", carMap=" + this.carMap + ")";
        }
    }

    /* compiled from: CarDropOffSearchQuery.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lrl/b$s;", "", "", "__typename", "Ltl/v3;", "carOfferVendorLocationInfo", "<init>", "(Ljava/lang/String;Ltl/v3;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Ltl/v3;", "()Ltl/v3;", "cars_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: rl.b$s, reason: from toString */
    public static final /* data */ class PickUpLocation {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final CarOfferVendorLocationInfo carOfferVendorLocationInfo;

        public PickUpLocation(@NotNull String __typename, @NotNull CarOfferVendorLocationInfo carOfferVendorLocationInfo) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(carOfferVendorLocationInfo, "carOfferVendorLocationInfo");
            this.__typename = __typename;
            this.carOfferVendorLocationInfo = carOfferVendorLocationInfo;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final CarOfferVendorLocationInfo getCarOfferVendorLocationInfo() {
            return this.carOfferVendorLocationInfo;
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
            if (!(other instanceof PickUpLocation)) {
                return false;
            }
            PickUpLocation pickUpLocation = (PickUpLocation) other;
            return Intrinsics.m123810e(this.__typename, pickUpLocation.__typename) && Intrinsics.m123810e(this.carOfferVendorLocationInfo, pickUpLocation.carOfferVendorLocationInfo);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.carOfferVendorLocationInfo.hashCode();
        }

        @NotNull
        public String toString() {
            return "PickUpLocation(__typename=" + this.__typename + ", carOfferVendorLocationInfo=" + this.carOfferVendorLocationInfo + ")";
        }
    }

    /* compiled from: CarDropOffSearchQuery.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lrl/b$t;", "", "", "__typename", "Ltl/d;", "carActionableItem", "<init>", "(Ljava/lang/String;Ltl/d;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Ltl/d;", "()Ltl/d;", "cars_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: rl.b$t, reason: from toString */
    public static final /* data */ class SelectButton {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final CarActionableItem carActionableItem;

        public SelectButton(@NotNull String __typename, @NotNull CarActionableItem carActionableItem) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(carActionableItem, "carActionableItem");
            this.__typename = __typename;
            this.carActionableItem = carActionableItem;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final CarActionableItem getCarActionableItem() {
            return this.carActionableItem;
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
            if (!(other instanceof SelectButton)) {
                return false;
            }
            SelectButton selectButton = (SelectButton) other;
            return Intrinsics.m123810e(this.__typename, selectButton.__typename) && Intrinsics.m123810e(this.carActionableItem, selectButton.carActionableItem);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.carActionableItem.hashCode();
        }

        @NotNull
        public String toString() {
            return "SelectButton(__typename=" + this.__typename + ", carActionableItem=" + this.carActionableItem + ")";
        }
    }

    /* compiled from: CarDropOffSearchQuery.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lrl/b$u;", "", "", TextNodeElement.JSON_PROPERTY_TEXT, "Lrl/b$c;", "button", "<init>", "(Ljava/lang/String;Lrl/b$c;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lrl/b$c;", "()Lrl/b$c;", "cars_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: rl.b$u, reason: from toString */
    public static final /* data */ class ShareFeedbackAction {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String text;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final Button button;

        public ShareFeedbackAction(@NotNull String text, @NotNull Button button) {
            Intrinsics.checkNotNullParameter(text, "text");
            Intrinsics.checkNotNullParameter(button, "button");
            this.text = text;
            this.button = button;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final Button getButton() {
            return this.button;
        }

        @NotNull
        /* renamed from: b, reason: from getter */
        public final String getText() {
            return this.text;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof ShareFeedbackAction)) {
                return false;
            }
            ShareFeedbackAction shareFeedbackAction = (ShareFeedbackAction) other;
            return Intrinsics.m123810e(this.text, shareFeedbackAction.text) && Intrinsics.m123810e(this.button, shareFeedbackAction.button);
        }

        public int hashCode() {
            return (this.text.hashCode() * 31) + this.button.hashCode();
        }

        @NotNull
        public String toString() {
            return "ShareFeedbackAction(text=" + this.text + ", button=" + this.button + ")";
        }
    }

    /* compiled from: CarDropOffSearchQuery.kt */
    @Metadata(m122959d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\t\b\u0087\b\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\t\u001a\u00020\bHÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u0010\u001a\u00020\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0010\u0010\u0011R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015R\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0016\u001a\u0004\b\u0012\u0010\u0017¨\u0006\u0018"}, m122960d2 = {"Lrl/b$v;", "", "Lrl/b$s;", "pickUpLocation", "Lrl/b$k;", "dropOffLocation", "<init>", "(Lrl/b$s;Lrl/b$k;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lrl/b$s;", "b", "()Lrl/b$s;", "Lrl/b$k;", "()Lrl/b$k;", "cars_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: rl.b$v, reason: from toString */
    public static final /* data */ class TripLocations {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final PickUpLocation pickUpLocation;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        public final DropOffLocation dropOffLocation;

        public TripLocations(@NotNull PickUpLocation pickUpLocation, DropOffLocation dropOffLocation) {
            Intrinsics.checkNotNullParameter(pickUpLocation, "pickUpLocation");
            this.pickUpLocation = pickUpLocation;
            this.dropOffLocation = dropOffLocation;
        }

        /* renamed from: a, reason: from getter */
        public final DropOffLocation getDropOffLocation() {
            return this.dropOffLocation;
        }

        @NotNull
        /* renamed from: b, reason: from getter */
        public final PickUpLocation getPickUpLocation() {
            return this.pickUpLocation;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof TripLocations)) {
                return false;
            }
            TripLocations tripLocations = (TripLocations) other;
            return Intrinsics.m123810e(this.pickUpLocation, tripLocations.pickUpLocation) && Intrinsics.m123810e(this.dropOffLocation, tripLocations.dropOffLocation);
        }

        public int hashCode() {
            int iHashCode = this.pickUpLocation.hashCode() * 31;
            DropOffLocation dropOffLocation = this.dropOffLocation;
            return iHashCode + (dropOffLocation == null ? 0 : dropOffLocation.hashCode());
        }

        @NotNull
        public String toString() {
            return "TripLocations(pickUpLocation=" + this.pickUpLocation + ", dropOffLocation=" + this.dropOffLocation + ")";
        }
    }

    /* compiled from: CarDropOffSearchQuery.kt */
    @Metadata(m122959d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u000e\b\u0087\b\u0018\u00002\u00020\u0001BM\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0004\u0012\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u0007\u0012\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\u0007\u0012\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\f0\u0007¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0010\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0013\u001a\u00020\u0012HÖ\u0001¢\u0006\u0004\b\u0013\u0010\u0014J\u001a\u0010\u0017\u001a\u00020\u00162\b\u0010\u0015\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0017\u0010\u0018R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u001b\u0010\u001cR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u001d\u0010\u001e\u001a\u0004\b\u001d\u0010\u0011R\u0019\u0010\u0006\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u001f\u0010\u001e\u001a\u0004\b\u001f\u0010\u0011R\u001d\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u00078\u0006¢\u0006\f\n\u0004\b \u0010!\u001a\u0004\b\u0019\u0010\"R\u001d\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\u00078\u0006¢\u0006\f\n\u0004\b#\u0010!\u001a\u0004\b \u0010\"R\u001d\u0010\r\u001a\b\u0012\u0004\u0012\u00020\f0\u00078\u0006¢\u0006\f\n\u0004\b\u001b\u0010!\u001a\u0004\b#\u0010\"¨\u0006$"}, m122960d2 = {"Lrl/b$w;", "", "Lrl/b$q;", ProductDetailsNavigationKt.PRODUCT_DETAILS_IMAGE_ARG, "", "category", "description", "", "Lrl/b$b;", C20314k.a.f69536h, "Lrl/b$l;", "features", "Lrl/b$m;", "fuelInfo", "<init>", "(Lrl/b$q;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/util/List;Ljava/util/List;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lrl/b$q;", PhoneLaunchActivity.TAG, "()Lrl/b$q;", "b", "Ljava/lang/String;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "d", "Ljava/util/List;", "()Ljava/util/List;", "e", "cars_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: rl.b$w, reason: from toString */
    public static final /* data */ class Vehicle {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        public final Image image;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final String category;

        /* renamed from: c, reason: from kotlin metadata and from toString */
        public final String description;

        /* renamed from: d, reason: from kotlin metadata and from toString */
        @NotNull
        public final List<Attribute> attributes;

        /* renamed from: e, reason: from kotlin metadata and from toString */
        @NotNull
        public final List<Feature> features;

        /* renamed from: f, reason: from kotlin metadata and from toString */
        @NotNull
        public final List<FuelInfo> fuelInfo;

        public Vehicle(Image image, @NotNull String category, String str, @NotNull List<Attribute> attributes, @NotNull List<Feature> features, @NotNull List<FuelInfo> fuelInfo) {
            Intrinsics.checkNotNullParameter(category, "category");
            Intrinsics.checkNotNullParameter(attributes, "attributes");
            Intrinsics.checkNotNullParameter(features, "features");
            Intrinsics.checkNotNullParameter(fuelInfo, "fuelInfo");
            this.image = image;
            this.category = category;
            this.description = str;
            this.attributes = attributes;
            this.features = features;
            this.fuelInfo = fuelInfo;
        }

        @NotNull
        /* renamed from: a */
        public final List<Attribute> m205695a() {
            return this.attributes;
        }

        @NotNull
        /* renamed from: b, reason: from getter */
        public final String getCategory() {
            return this.category;
        }

        /* renamed from: c, reason: from getter */
        public final String getDescription() {
            return this.description;
        }

        @NotNull
        /* renamed from: d */
        public final List<Feature> m205698d() {
            return this.features;
        }

        @NotNull
        /* renamed from: e */
        public final List<FuelInfo> m205699e() {
            return this.fuelInfo;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Vehicle)) {
                return false;
            }
            Vehicle vehicle = (Vehicle) other;
            return Intrinsics.m123810e(this.image, vehicle.image) && Intrinsics.m123810e(this.category, vehicle.category) && Intrinsics.m123810e(this.description, vehicle.description) && Intrinsics.m123810e(this.attributes, vehicle.attributes) && Intrinsics.m123810e(this.features, vehicle.features) && Intrinsics.m123810e(this.fuelInfo, vehicle.fuelInfo);
        }

        /* renamed from: f, reason: from getter */
        public final Image getImage() {
            return this.image;
        }

        public int hashCode() {
            Image image = this.image;
            int iHashCode = (((image == null ? 0 : image.hashCode()) * 31) + this.category.hashCode()) * 31;
            String str = this.description;
            return ((((((iHashCode + (str != null ? str.hashCode() : 0)) * 31) + this.attributes.hashCode()) * 31) + this.features.hashCode()) * 31) + this.fuelInfo.hashCode();
        }

        @NotNull
        public String toString() {
            return "Vehicle(image=" + this.image + ", category=" + this.category + ", description=" + this.description + ", attributes=" + this.attributes + ", features=" + this.features + ", fuelInfo=" + this.fuelInfo + ")";
        }
    }

    /* compiled from: CarDropOffSearchQuery.kt */
    @Metadata(m122959d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0087\b\u0018\u00002\u00020\u0001B\u0011\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000e\u001a\u00020\r2\b\u0010\f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000e\u0010\u000fR\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0010\u0010\u0012¨\u0006\u0013"}, m122960d2 = {"Lrl/b$x;", "", "Lrl/b$p;", ProductDetailsNavigationKt.PRODUCT_DETAILS_IMAGE_ARG, "<init>", "(Lrl/b$p;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lrl/b$p;", "()Lrl/b$p;", "cars_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: rl.b$x, reason: from toString */
    public static final /* data */ class Vendor {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        public final Image1 image;

        public Vendor(Image1 image1) {
            this.image = image1;
        }

        /* renamed from: a, reason: from getter */
        public final Image1 getImage() {
            return this.image;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof Vendor) && Intrinsics.m123810e(this.image, ((Vendor) other).image);
        }

        public int hashCode() {
            Image1 image1 = this.image;
            if (image1 == null) {
                return 0;
            }
            return image1.hashCode();
        }

        @NotNull
        public String toString() {
            return "Vendor(image=" + this.image + ")";
        }
    }

    /* compiled from: CarDropOffSearchQuery.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lrl/b$y;", "", "", "__typename", "Ltl/d;", "carActionableItem", "<init>", "(Ljava/lang/String;Ltl/d;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Ltl/d;", "()Ltl/d;", "cars_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: rl.b$y, reason: from toString */
    public static final /* data */ class ViewMap {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final CarActionableItem carActionableItem;

        public ViewMap(@NotNull String __typename, @NotNull CarActionableItem carActionableItem) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(carActionableItem, "carActionableItem");
            this.__typename = __typename;
            this.carActionableItem = carActionableItem;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final CarActionableItem getCarActionableItem() {
            return this.carActionableItem;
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
            if (!(other instanceof ViewMap)) {
                return false;
            }
            ViewMap viewMap = (ViewMap) other;
            return Intrinsics.m123810e(this.__typename, viewMap.__typename) && Intrinsics.m123810e(this.carActionableItem, viewMap.carActionableItem);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.carActionableItem.hashCode();
        }

        @NotNull
        public String toString() {
            return "ViewMap(__typename=" + this.__typename + ", carActionableItem=" + this.carActionableItem + ")";
        }
    }

    public CarDropOffSearchQuery(@NotNull ContextInput context, @NotNull PrimaryCarCriteriaInput primaryCarSearchCriteria, @NotNull ShoppingSearchCriteriaInput secondaryCriteria) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(primaryCarSearchCriteria, "primaryCarSearchCriteria");
        Intrinsics.checkNotNullParameter(secondaryCriteria, "secondaryCriteria");
        this.context = context;
        this.primaryCarSearchCriteria = primaryCarSearchCriteria;
        this.secondaryCriteria = secondaryCriteria;
    }

    @NotNull
    /* renamed from: a, reason: from getter */
    public final ContextInput getContext() {
        return this.context;
    }

    @Override // ma.InterfaceC46478i0
    @NotNull
    public InterfaceC46460a<Data> adapter() {
        return C46463b.m146340d(C69083h3.f277049a, false, 1, null);
    }

    @NotNull
    /* renamed from: b, reason: from getter */
    public final PrimaryCarCriteriaInput getPrimaryCarSearchCriteria() {
        return this.primaryCarSearchCriteria;
    }

    @NotNull
    /* renamed from: c, reason: from getter */
    public final ShoppingSearchCriteriaInput getSecondaryCriteria() {
        return this.secondaryCriteria;
    }

    @Override // ma.InterfaceC46502u0
    @NotNull
    /* renamed from: document */
    public String getDocument() {
        return INSTANCE.m205665a();
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof CarDropOffSearchQuery)) {
            return false;
        }
        CarDropOffSearchQuery carDropOffSearchQuery = (CarDropOffSearchQuery) other;
        return Intrinsics.m123810e(this.context, carDropOffSearchQuery.context) && Intrinsics.m123810e(this.primaryCarSearchCriteria, carDropOffSearchQuery.primaryCarSearchCriteria) && Intrinsics.m123810e(this.secondaryCriteria, carDropOffSearchQuery.secondaryCriteria);
    }

    public int hashCode() {
        return (((this.context.hashCode() * 31) + this.primaryCarSearchCriteria.hashCode()) * 31) + this.secondaryCriteria.hashCode();
    }

    @Override // ma.InterfaceC46502u0
    @NotNull
    /* renamed from: id */
    public String mo306id() {
        return "3067503547a9e76e9d8eb8b947222ed435bb13049462d5848e2f7ebeda1b29a8";
    }

    @Override // ma.InterfaceC46502u0
    @NotNull
    public String name() {
        return "CarDropOffSearch";
    }

    @Override // ma.InterfaceC46478i0
    @NotNull
    public C46499t rootField() {
        return new C46499t.a("data", v33.INSTANCE.m160619a()).m146486e(C78015b.f319540a.m245170a()).m146484c();
    }

    @Override // ma.InterfaceC46478i0
    public void serializeVariables(@NotNull InterfaceC62145g writer, @NotNull C46466c0 customScalarAdapters, boolean withDefaultValues) {
        Intrinsics.checkNotNullParameter(writer, "writer");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        C69185y3.f277355a.m216262a(writer, this, customScalarAdapters, withDefaultValues);
    }

    @NotNull
    public String toString() {
        return "CarDropOffSearchQuery(context=" + this.context + ", primaryCarSearchCriteria=" + this.primaryCarSearchCriteria + ", secondaryCriteria=" + this.secondaryCriteria + ")";
    }
}
