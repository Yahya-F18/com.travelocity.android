package nz;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.GraphQLAction;
import java.io.IOException;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import ma.AbstractC46506w0;
import ma.C46463b;
import ma.C46466c0;
import ma.C46499t;
import ma.InterfaceC46460a;
import ma.InterfaceC46510y0;
import md0.ContextInput;
import md0.v33;
import org.jetbrains.annotations.NotNull;
import p498oz.C59106a;
import p498oz.C59108c;
import p521pz.C61685a;
import qa.InterfaceC62145g;

/* compiled from: LodgingTripUpgradesQuery.kt */
@Metadata(m122959d1 = {"\u0000X\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u000b\b\u0087\b\u0018\u0000 +2\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0003(+%B!\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0010\b\u0002\u0010\u0007\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00060\u0005¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\n\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\f\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\f\u0010\u000bJ\u000f\u0010\r\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\r\u0010\u000bJ'\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0013\u001a\u00020\u0012H\u0016¢\u0006\u0004\b\u0015\u0010\u0016J\u0015\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00020\u0017H\u0016¢\u0006\u0004\b\u0018\u0010\u0019J\u000f\u0010\u001b\u001a\u00020\u001aH\u0016¢\u0006\u0004\b\u001b\u0010\u001cJ\u0010\u0010\u001d\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u001d\u0010\u000bJ\u0010\u0010\u001f\u001a\u00020\u001eHÖ\u0001¢\u0006\u0004\b\u001f\u0010 J\u001a\u0010#\u001a\u00020\u00122\b\u0010\"\u001a\u0004\u0018\u00010!HÖ\u0003¢\u0006\u0004\b#\u0010$R\u0017\u0010\u0004\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\b%\u0010&\u001a\u0004\b%\u0010'R\u001f\u0010\u0007\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00060\u00058\u0006¢\u0006\f\n\u0004\b(\u0010)\u001a\u0004\b(\u0010*¨\u0006,"}, m122960d2 = {"Lnz/a;", "Lma/y0;", "Lnz/a$b;", "Lmd0/u40;", "context", "Lma/w0;", "", "itineraryNumber", "<init>", "(Lmd0/u40;Lma/w0;)V", "id", "()Ljava/lang/String;", GraphQLAction.JSON_PROPERTY_DOCUMENT, "name", "Lqa/g;", "writer", "Lma/c0;", "customScalarAdapters", "", "withDefaultValues", "", "serializeVariables", "(Lqa/g;Lma/c0;Z)V", "Lma/a;", "adapter", "()Lma/a;", "Lma/t;", "rootField", "()Lma/t;", "toString", "", "hashCode", "()I", "", "other", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lmd0/u40;", "()Lmd0/u40;", "b", "Lma/w0;", "()Lma/w0;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "lodging_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: nz.a, reason: from toString */
/* loaded from: classes15.dex */
public final /* data */ class LodgingTripUpgradesQuery implements InterfaceC46510y0<Data> {

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    /* renamed from: d */
    public static final int f223585d = 8;

    /* renamed from: a, reason: from kotlin metadata and from toString */
    @NotNull
    public final ContextInput context;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    @NotNull
    public final AbstractC46506w0<String> itineraryNumber;

    /* compiled from: LodgingTripUpgradesQuery.kt */
    @Metadata(m122959d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0007\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0011\u0010\u0007\u001a\u00020\u00048F¢\u0006\u0006\u001a\u0004\b\u0005\u0010\u0006R\u0014\u0010\b\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\b\u0010\tR\u0014\u0010\n\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\n\u0010\t¨\u0006\u000b"}, m122960d2 = {"Lnz/a$a;", "", "<init>", "()V", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Ljava/lang/String;", "OPERATION_DOCUMENT", "OPERATION_ID", "Ljava/lang/String;", "OPERATION_NAME", "lodging_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: nz.a$a, reason: from kotlin metadata */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        /* renamed from: a */
        public final String m175737a() {
            return "query LodgingTripUpgrades($context: ContextInput!, $itineraryNumber: String) { lodgingTripUpgrades(context: $context, itineraryNumber: $itineraryNumber) { __typename ...lodgingTripUpgrades } }  fragment lodgingTextInput on LodgingTextInput { name value }  fragment uisPrimeClientSideAnalytics on ClientSideAnalytics { linkName referrerId uisPrimeMessages { messageContent schemaName } }  fragment tripLodgingForm on LodgingForm { inputs { __typename ...lodgingTextInput } submit { text accessibilityLabel analytics { __typename ...uisPrimeClientSideAnalytics } lodgingRecommendationClickstreamEvent { recommendationResponseId } } }  fragment icon on Icon { id description size token theme title spotLight }  fragment httpURI on HttpURI { value relativePath }  fragment mark on Mark { __typename description token url { __typename ...httpURI } markSize: size }  fragment badge on Badge { text theme_temp icon_temp { __typename ...icon } mark { __typename ...mark } }  fragment clientSideImpressionEventAnalytics on ClientSideImpressionEventAnalytics { event referrerId linkName }  fragment egdsStandardBadge on EGDSStandardBadge { accessibility egdsElementId text theme size graphic { __typename ... on Icon { __typename ...icon } ... on Mark { __typename ...mark } } impressionAnalytics { __typename ...clientSideImpressionEventAnalytics } }  fragment lodgingHeader on LodgingHeader { icon { __typename ...icon } badge { __typename ...badge } egdsStandardBadge { __typename ...egdsStandardBadge } text subText }  fragment lodgingTripUpgradeItem on LodgingTripUpgradeItem { primary }  fragment egdsToast on EGDSToast { text }  fragment lodgingTripUpgradeError on LodgingTripUpgradeError { impressionAnalytics { __typename ...clientSideImpressionEventAnalytics } toast { __typename ...egdsToast } }  fragment lodgingTripUpgradesButton on EGDSButton { __typename accessibility disabled icon { __typename ...icon } primary analytics { __typename ...uisPrimeClientSideAnalytics } }  fragment date on Date { day month year }  fragment PropertyNaturalKey on PropertyNaturalKey { checkIn { __typename ...date } checkOut { __typename ...date } id inventoryType noCreditCard ratePlanId ratePlanType roomTypeId rooms { childAges numberOfAdults } petsIncluded shoppingPath }  fragment lodgingTripUpgradePrepareChangeCheckout on LodgingTripUpgradePrepareChangeCheckout { tripId options { type value } lodgingInput { orderNumber orderLineGuid propertyNaturalKey { __typename ...PropertyNaturalKey } } }  fragment lodgingTripUpgradeRedirectAction on LodgingTripUpgradeRedirectAction { url }  fragment lodgingTripUpgradeCallToAction on LodgingTripUpgradeCallToAction { button { __typename ...lodgingTripUpgradesButton } action { __typename ...lodgingTripUpgradePrepareChangeCheckout ...lodgingTripUpgradeRedirectAction } }  fragment lodgingTripUpgrade on LodgingTripUpgrade { form { __typename ...tripLodgingForm } heading { __typename ...lodgingHeader } items { __typename ...lodgingTripUpgradeItem } impressionAnalytics { __typename ...clientSideImpressionEventAnalytics } error { __typename ...lodgingTripUpgradeError } callToAction { __typename ...lodgingTripUpgradeCallToAction } }  fragment lodgingTripUpgrades on LodgingTripUpgrades { heading upgrades { __typename ...lodgingTripUpgrade } }";
        }

        public Companion() {
        }
    }

    /* compiled from: LodgingTripUpgradesQuery.kt */
    @Metadata(m122959d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0087\b\u0018\u00002\u00020\u0001B\u0011\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\fHÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014¨\u0006\u0015"}, m122960d2 = {"Lnz/a$b;", "Lma/y0$a;", "Lnz/a$c;", "lodgingTripUpgrades", "<init>", "(Lnz/a$c;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "d", "Lnz/a$c;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Lnz/a$c;", "lodging_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: nz.a$b, reason: from toString */
    public static final /* data */ class Data implements InterfaceC46510y0.a {

        /* renamed from: d, reason: from kotlin metadata and from toString */
        public final LodgingTripUpgrades lodgingTripUpgrades;

        public Data(LodgingTripUpgrades lodgingTripUpgrades) {
            this.lodgingTripUpgrades = lodgingTripUpgrades;
        }

        /* renamed from: a, reason: from getter */
        public final LodgingTripUpgrades getLodgingTripUpgrades() {
            return this.lodgingTripUpgrades;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof Data) && Intrinsics.m123810e(this.lodgingTripUpgrades, ((Data) other).lodgingTripUpgrades);
        }

        public int hashCode() {
            LodgingTripUpgrades lodgingTripUpgrades = this.lodgingTripUpgrades;
            if (lodgingTripUpgrades == null) {
                return 0;
            }
            return lodgingTripUpgrades.hashCode();
        }

        @NotNull
        public String toString() {
            return "Data(lodgingTripUpgrades=" + this.lodgingTripUpgrades + ")";
        }
    }

    /* compiled from: LodgingTripUpgradesQuery.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lnz/a$c;", "", "", "__typename", "Lyv/z;", "lodgingTripUpgrades", "<init>", "(Ljava/lang/String;Lyv/z;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lyv/z;", "()Lyv/z;", "lodging_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: nz.a$c, reason: from toString */
    public static final /* data */ class LodgingTripUpgrades {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final p789yv.LodgingTripUpgrades lodgingTripUpgrades;

        public LodgingTripUpgrades(@NotNull String __typename, @NotNull p789yv.LodgingTripUpgrades lodgingTripUpgrades) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(lodgingTripUpgrades, "lodgingTripUpgrades");
            this.__typename = __typename;
            this.lodgingTripUpgrades = lodgingTripUpgrades;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final p789yv.LodgingTripUpgrades getLodgingTripUpgrades() {
            return this.lodgingTripUpgrades;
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
            if (!(other instanceof LodgingTripUpgrades)) {
                return false;
            }
            LodgingTripUpgrades lodgingTripUpgrades = (LodgingTripUpgrades) other;
            return Intrinsics.m123810e(this.__typename, lodgingTripUpgrades.__typename) && Intrinsics.m123810e(this.lodgingTripUpgrades, lodgingTripUpgrades.lodgingTripUpgrades);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.lodgingTripUpgrades.hashCode();
        }

        @NotNull
        public String toString() {
            return "LodgingTripUpgrades(__typename=" + this.__typename + ", lodgingTripUpgrades=" + this.lodgingTripUpgrades + ")";
        }
    }

    public LodgingTripUpgradesQuery(@NotNull ContextInput context, @NotNull AbstractC46506w0<String> itineraryNumber) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(itineraryNumber, "itineraryNumber");
        this.context = context;
        this.itineraryNumber = itineraryNumber;
    }

    @NotNull
    /* renamed from: a, reason: from getter */
    public final ContextInput getContext() {
        return this.context;
    }

    @Override // ma.InterfaceC46478i0
    @NotNull
    public InterfaceC46460a<Data> adapter() {
        return C46463b.m146340d(C59106a.f235001a, false, 1, null);
    }

    @NotNull
    /* renamed from: b */
    public final AbstractC46506w0<String> m175736b() {
        return this.itineraryNumber;
    }

    @Override // ma.InterfaceC46502u0
    @NotNull
    /* renamed from: document */
    public String getDocument() {
        return INSTANCE.m175737a();
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof LodgingTripUpgradesQuery)) {
            return false;
        }
        LodgingTripUpgradesQuery lodgingTripUpgradesQuery = (LodgingTripUpgradesQuery) other;
        return Intrinsics.m123810e(this.context, lodgingTripUpgradesQuery.context) && Intrinsics.m123810e(this.itineraryNumber, lodgingTripUpgradesQuery.itineraryNumber);
    }

    public int hashCode() {
        return (this.context.hashCode() * 31) + this.itineraryNumber.hashCode();
    }

    @Override // ma.InterfaceC46502u0
    @NotNull
    /* renamed from: id */
    public String mo306id() {
        return "359e76bfd499f25230846437dc3eb536742973f0a776136ff6d6903f81b5c4b6";
    }

    @Override // ma.InterfaceC46502u0
    @NotNull
    public String name() {
        return "LodgingTripUpgrades";
    }

    @Override // ma.InterfaceC46478i0
    @NotNull
    public C46499t rootField() {
        return new C46499t.a("data", v33.INSTANCE.m160619a()).m146486e(C61685a.f245337a.m192459a()).m146484c();
    }

    @Override // ma.InterfaceC46478i0
    public void serializeVariables(@NotNull InterfaceC62145g writer, @NotNull C46466c0 customScalarAdapters, boolean withDefaultValues) throws IOException {
        Intrinsics.checkNotNullParameter(writer, "writer");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        C59108c.f235007a.m184973a(writer, this, customScalarAdapters, withDefaultValues);
    }

    @NotNull
    public String toString() {
        return "LodgingTripUpgradesQuery(context=" + this.context + ", itineraryNumber=" + this.itineraryNumber + ")";
    }
}
