package p061cj;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.GraphQLAction;
import dj.C22017a2;
import dj.C22025c2;
import java.io.IOException;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import ma.C46463b;
import ma.C46466c0;
import ma.C46499t;
import ma.InterfaceC46460a;
import ma.InterfaceC46510y0;
import md0.BookingServicingAdditionalInformationInput;
import md0.BookingServicingStrategyInput;
import md0.ContextInput;
import md0.v33;
import org.jetbrains.annotations.NotNull;
import p211ej.InformationSectionFragment;
import p267gj.C30184p;
import qa.InterfaceC62145g;

/* compiled from: BookingServicingPoliciesQuery.kt */
@Metadata(m122959d1 = {"\u0000b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u0010\b\u0087\b\u0018\u0000 02\b\u0012\u0004\u0012\u00020\u00020\u0001:\u00061-*'20B\u001f\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000e\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u000e\u0010\rJ\u000f\u0010\u000f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u000f\u0010\rJ'\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0015\u001a\u00020\u0014H\u0016¢\u0006\u0004\b\u0017\u0010\u0018J\u0015\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00020\u0019H\u0016¢\u0006\u0004\b\u001a\u0010\u001bJ\u000f\u0010\u001d\u001a\u00020\u001cH\u0016¢\u0006\u0004\b\u001d\u0010\u001eJ\u0010\u0010\u001f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\u001f\u0010\rJ\u0010\u0010!\u001a\u00020 HÖ\u0001¢\u0006\u0004\b!\u0010\"J\u001a\u0010%\u001a\u00020\u00142\b\u0010$\u001a\u0004\u0018\u00010#HÖ\u0003¢\u0006\u0004\b%\u0010&R\u0017\u0010\u0004\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\b'\u0010(\u001a\u0004\b'\u0010)R\u0017\u0010\u0006\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b*\u0010+\u001a\u0004\b*\u0010,R\u0017\u0010\b\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\b-\u0010.\u001a\u0004\b-\u0010/¨\u00063"}, m122960d2 = {"Lcj/p;", "Lma/y0;", "Lcj/p$e;", "Lmd0/u40;", "context", "Lmd0/ko;", "criteriaInput", "Lmd0/nt;", "strategy", "<init>", "(Lmd0/u40;Lmd0/ko;Lmd0/nt;)V", "", "id", "()Ljava/lang/String;", GraphQLAction.JSON_PROPERTY_DOCUMENT, "name", "Lqa/g;", "writer", "Lma/c0;", "customScalarAdapters", "", "withDefaultValues", "", "serializeVariables", "(Lqa/g;Lma/c0;Z)V", "Lma/a;", "adapter", "()Lma/a;", "Lma/t;", "rootField", "()Lma/t;", "toString", "", "hashCode", "()I", "", "other", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lmd0/u40;", "()Lmd0/u40;", "b", "Lmd0/ko;", "()Lmd0/ko;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Lmd0/nt;", "()Lmd0/nt;", "d", "e", PhoneLaunchActivity.TAG, "booking-servicing_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: cj.p, reason: from toString */
/* loaded from: classes13.dex */
public final /* data */ class BookingServicingPoliciesQuery implements InterfaceC46510y0<Data> {

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    /* renamed from: e */
    public static final int f42446e = 8;

    /* renamed from: a, reason: from kotlin metadata and from toString */
    @NotNull
    public final ContextInput context;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    @NotNull
    public final BookingServicingAdditionalInformationInput criteriaInput;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    @NotNull
    public final BookingServicingStrategyInput strategy;

    /* compiled from: BookingServicingPoliciesQuery.kt */
    @Metadata(m122959d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0087\b\u0018\u00002\u00020\u0001B\u0011\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000e\u001a\u00020\r2\b\u0010\f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000e\u0010\u000fR\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0010\u0010\u0012¨\u0006\u0013"}, m122960d2 = {"Lcj/p$a;", "", "Lcj/p$f;", "informationSection", "<init>", "(Lcj/p$f;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lcj/p$f;", "()Lcj/p$f;", "booking-servicing_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: cj.p$a, reason: from toString */
    public static final /* data */ class AdditionalInformation {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        public final InformationSection informationSection;

        public AdditionalInformation(InformationSection informationSection) {
            this.informationSection = informationSection;
        }

        /* renamed from: a, reason: from getter */
        public final InformationSection getInformationSection() {
            return this.informationSection;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof AdditionalInformation) && Intrinsics.m123810e(this.informationSection, ((AdditionalInformation) other).informationSection);
        }

        public int hashCode() {
            InformationSection informationSection = this.informationSection;
            if (informationSection == null) {
                return 0;
            }
            return informationSection.hashCode();
        }

        @NotNull
        public String toString() {
            return "AdditionalInformation(informationSection=" + this.informationSection + ")";
        }
    }

    /* compiled from: BookingServicingPoliciesQuery.kt */
    @Metadata(m122959d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000e\u001a\u00020\r2\b\u0010\f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000e\u0010\u000fR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0010\u0010\u0012¨\u0006\u0013"}, m122960d2 = {"Lcj/p$b;", "", "Lcj/p$a;", "additionalInformation", "<init>", "(Lcj/p$a;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lcj/p$a;", "()Lcj/p$a;", "booking-servicing_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: cj.p$b, reason: from toString */
    public static final /* data */ class AdditionalInformationView {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final AdditionalInformation additionalInformation;

        public AdditionalInformationView(@NotNull AdditionalInformation additionalInformation) {
            Intrinsics.checkNotNullParameter(additionalInformation, "additionalInformation");
            this.additionalInformation = additionalInformation;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final AdditionalInformation getAdditionalInformation() {
            return this.additionalInformation;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof AdditionalInformationView) && Intrinsics.m123810e(this.additionalInformation, ((AdditionalInformationView) other).additionalInformation);
        }

        public int hashCode() {
            return this.additionalInformation.hashCode();
        }

        @NotNull
        public String toString() {
            return "AdditionalInformationView(additionalInformation=" + this.additionalInformation + ")";
        }
    }

    /* compiled from: BookingServicingPoliciesQuery.kt */
    @Metadata(m122959d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000e\u001a\u00020\r2\b\u0010\f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000e\u0010\u000fR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0010\u0010\u0012¨\u0006\u0013"}, m122960d2 = {"Lcj/p$c;", "", "Lcj/p$b;", "additionalInformationView", "<init>", "(Lcj/p$b;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lcj/p$b;", "()Lcj/p$b;", "booking-servicing_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: cj.p$c, reason: from toString */
    public static final /* data */ class BookingServicingPolicies {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final AdditionalInformationView additionalInformationView;

        public BookingServicingPolicies(@NotNull AdditionalInformationView additionalInformationView) {
            Intrinsics.checkNotNullParameter(additionalInformationView, "additionalInformationView");
            this.additionalInformationView = additionalInformationView;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final AdditionalInformationView getAdditionalInformationView() {
            return this.additionalInformationView;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof BookingServicingPolicies) && Intrinsics.m123810e(this.additionalInformationView, ((BookingServicingPolicies) other).additionalInformationView);
        }

        public int hashCode() {
            return this.additionalInformationView.hashCode();
        }

        @NotNull
        public String toString() {
            return "BookingServicingPolicies(additionalInformationView=" + this.additionalInformationView + ")";
        }
    }

    /* compiled from: BookingServicingPoliciesQuery.kt */
    @Metadata(m122959d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0007\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0011\u0010\u0007\u001a\u00020\u00048F¢\u0006\u0006\u001a\u0004\b\u0005\u0010\u0006R\u0014\u0010\b\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\b\u0010\tR\u0014\u0010\n\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\n\u0010\t¨\u0006\u000b"}, m122960d2 = {"Lcj/p$d;", "", "<init>", "()V", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Ljava/lang/String;", "OPERATION_DOCUMENT", "OPERATION_ID", "Ljava/lang/String;", "OPERATION_NAME", "booking-servicing_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: cj.p$d, reason: from kotlin metadata */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        /* renamed from: a */
        public final String m33914a() {
            return "query BookingServicingPoliciesQuery($context: ContextInput!, $criteriaInput: BookingServicingAdditionalInformationInput!, $strategy: BookingServicingStrategyInput!) { bookingServicingPolicies { additionalInformationView { additionalInformation(context: $context, criteriaInput: $criteriaInput, strategy: $strategy) { informationSection { __typename ...informationSectionFragment } } } } }  fragment clientSideAnalytics on ClientSideAnalytics { linkName referrerId eventType }  fragment icon on Icon { id description size token theme title spotLight }  fragment httpURI on HttpURI { value relativePath }  fragment mark on Mark { __typename description token url { __typename ...httpURI } markSize: size }  fragment UIGraphicFragment on UIGraphic { __typename ... on Icon { __typename ...icon } ... on Illustration { description id link: url } ... on Mark { __typename ...mark } }  fragment geoURI on GeoURI { latitude longitude uncertainty }  fragment mailToURI on MailToURI { emailAddress }  fragment telURI on TelURI { phoneNumber }  fragment uri on URI { __typename value ...httpURI ...geoURI ...mailToURI ...telURI }  fragment uiLinkAction on UILinkAction { accessibility resource { __typename ...uri } target analytics { __typename ...clientSideAnalytics } }  fragment egdsStandardLink on EGDSStandardLink { text disabled linkTextSize: size iconPosition linkIcon: icon { __typename ...icon } linkAction: action { __typename ...uiLinkAction } }  fragment BookingServicingInformationElementFragment on BookingServicingInformationElement { descriptions successDisplayAnalytics: displayAnalytics { __typename ...clientSideAnalytics } graphic { __typename ...UIGraphicFragment } heading links { __typename ...egdsStandardLink } }  fragment informationSectionFragment on BookingServicingInformationSection { elements { __typename ...BookingServicingInformationElementFragment } title }";
        }

        public Companion() {
        }
    }

    /* compiled from: BookingServicingPoliciesQuery.kt */
    @Metadata(m122959d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\fHÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014¨\u0006\u0015"}, m122960d2 = {"Lcj/p$e;", "Lma/y0$a;", "Lcj/p$c;", "bookingServicingPolicies", "<init>", "(Lcj/p$c;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "d", "Lcj/p$c;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Lcj/p$c;", "booking-servicing_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: cj.p$e, reason: from toString */
    public static final /* data */ class Data implements InterfaceC46510y0.a {

        /* renamed from: d, reason: from kotlin metadata and from toString */
        @NotNull
        public final BookingServicingPolicies bookingServicingPolicies;

        public Data(@NotNull BookingServicingPolicies bookingServicingPolicies) {
            Intrinsics.checkNotNullParameter(bookingServicingPolicies, "bookingServicingPolicies");
            this.bookingServicingPolicies = bookingServicingPolicies;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final BookingServicingPolicies getBookingServicingPolicies() {
            return this.bookingServicingPolicies;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof Data) && Intrinsics.m123810e(this.bookingServicingPolicies, ((Data) other).bookingServicingPolicies);
        }

        public int hashCode() {
            return this.bookingServicingPolicies.hashCode();
        }

        @NotNull
        public String toString() {
            return "Data(bookingServicingPolicies=" + this.bookingServicingPolicies + ")";
        }
    }

    /* compiled from: BookingServicingPoliciesQuery.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lcj/p$f;", "", "", "__typename", "Lej/a0;", "informationSectionFragment", "<init>", "(Ljava/lang/String;Lej/a0;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lej/a0;", "()Lej/a0;", "booking-servicing_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: cj.p$f, reason: from toString */
    public static final /* data */ class InformationSection {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final InformationSectionFragment informationSectionFragment;

        public InformationSection(@NotNull String __typename, @NotNull InformationSectionFragment informationSectionFragment) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(informationSectionFragment, "informationSectionFragment");
            this.__typename = __typename;
            this.informationSectionFragment = informationSectionFragment;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final InformationSectionFragment getInformationSectionFragment() {
            return this.informationSectionFragment;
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
            if (!(other instanceof InformationSection)) {
                return false;
            }
            InformationSection informationSection = (InformationSection) other;
            return Intrinsics.m123810e(this.__typename, informationSection.__typename) && Intrinsics.m123810e(this.informationSectionFragment, informationSection.informationSectionFragment);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.informationSectionFragment.hashCode();
        }

        @NotNull
        public String toString() {
            return "InformationSection(__typename=" + this.__typename + ", informationSectionFragment=" + this.informationSectionFragment + ")";
        }
    }

    public BookingServicingPoliciesQuery(@NotNull ContextInput context, @NotNull BookingServicingAdditionalInformationInput criteriaInput, @NotNull BookingServicingStrategyInput strategy) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(criteriaInput, "criteriaInput");
        Intrinsics.checkNotNullParameter(strategy, "strategy");
        this.context = context;
        this.criteriaInput = criteriaInput;
        this.strategy = strategy;
    }

    @NotNull
    /* renamed from: a, reason: from getter */
    public final ContextInput getContext() {
        return this.context;
    }

    @Override // ma.InterfaceC46478i0
    @NotNull
    public InterfaceC46460a<Data> adapter() {
        return C46463b.m146340d(C22017a2.f76133a, false, 1, null);
    }

    @NotNull
    /* renamed from: b, reason: from getter */
    public final BookingServicingAdditionalInformationInput getCriteriaInput() {
        return this.criteriaInput;
    }

    @NotNull
    /* renamed from: c, reason: from getter */
    public final BookingServicingStrategyInput getStrategy() {
        return this.strategy;
    }

    @Override // ma.InterfaceC46502u0
    @NotNull
    /* renamed from: document */
    public String getDocument() {
        return INSTANCE.m33914a();
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof BookingServicingPoliciesQuery)) {
            return false;
        }
        BookingServicingPoliciesQuery bookingServicingPoliciesQuery = (BookingServicingPoliciesQuery) other;
        return Intrinsics.m123810e(this.context, bookingServicingPoliciesQuery.context) && Intrinsics.m123810e(this.criteriaInput, bookingServicingPoliciesQuery.criteriaInput) && Intrinsics.m123810e(this.strategy, bookingServicingPoliciesQuery.strategy);
    }

    public int hashCode() {
        return (((this.context.hashCode() * 31) + this.criteriaInput.hashCode()) * 31) + this.strategy.hashCode();
    }

    @Override // ma.InterfaceC46502u0
    @NotNull
    /* renamed from: id */
    public String mo306id() {
        return "11e3b9fec329a6b5c4ff17b82b0c480ca261b579d4a0ea9c3491ac3548bb7a41";
    }

    @Override // ma.InterfaceC46502u0
    @NotNull
    public String name() {
        return "BookingServicingPoliciesQuery";
    }

    @Override // ma.InterfaceC46478i0
    @NotNull
    public C46499t rootField() {
        return new C46499t.a("data", v33.INSTANCE.m160619a()).m146486e(C30184p.f112796a.m90073a()).m146484c();
    }

    @Override // ma.InterfaceC46478i0
    public void serializeVariables(@NotNull InterfaceC62145g writer, @NotNull C46466c0 customScalarAdapters, boolean withDefaultValues) throws IOException {
        Intrinsics.checkNotNullParameter(writer, "writer");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        C22025c2.f76153a.m64619a(writer, this, customScalarAdapters, withDefaultValues);
    }

    @NotNull
    public String toString() {
        return "BookingServicingPoliciesQuery(context=" + this.context + ", criteriaInput=" + this.criteriaInput + ", strategy=" + this.strategy + ")";
    }
}
