package p358jt;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.bookingservicing.cancelBooking.flight.utils.CancelUrlParams;
import com.expedia.flights.pricedrop.dialog.PriceDropProtectionTermsFragment;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.GraphQLAction;
import java.io.IOException;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import lt.ContactUsFormError;
import ma.C46463b;
import ma.C46466c0;
import ma.C46499t;
import ma.InterfaceC46460a;
import ma.InterfaceC46510y0;
import md0.ContextInput;
import md0.j40;
import md0.v33;
import org.jetbrains.annotations.NotNull;
import p389kt.C41714b0;
import p389kt.C41726f0;
import p454nt.C56012g;
import qa.InterfaceC62145g;

/* compiled from: ContactUsSpeakToAgentQuery.kt */
@Metadata(m122959d1 = {"\u0000\\\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u000f\b\u0087\b\u0018\u0000 02\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0006,)1-0'B'\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\u0007\u001a\u00020\u0005\u0012\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\f\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000e\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u000e\u0010\rJ\u000f\u0010\u000f\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u000f\u0010\rJ'\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0015\u001a\u00020\u0014H\u0016¢\u0006\u0004\b\u0017\u0010\u0018J\u0015\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00020\u0019H\u0016¢\u0006\u0004\b\u001a\u0010\u001bJ\u000f\u0010\u001d\u001a\u00020\u001cH\u0016¢\u0006\u0004\b\u001d\u0010\u001eJ\u0010\u0010\u001f\u001a\u00020\u0005HÖ\u0001¢\u0006\u0004\b\u001f\u0010\rJ\u0010\u0010!\u001a\u00020 HÖ\u0001¢\u0006\u0004\b!\u0010\"J\u001a\u0010%\u001a\u00020\u00142\b\u0010$\u001a\u0004\u0018\u00010#HÖ\u0003¢\u0006\u0004\b%\u0010&R\u0017\u0010\u0004\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\b'\u0010(\u001a\u0004\b)\u0010*R\u0017\u0010\u0006\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b)\u0010+\u001a\u0004\b'\u0010\rR\u0017\u0010\u0007\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b,\u0010+\u001a\u0004\b,\u0010\rR\u0017\u0010\t\u001a\u00020\b8\u0006¢\u0006\f\n\u0004\b-\u0010.\u001a\u0004\b-\u0010/¨\u00062"}, m122960d2 = {"Ljt/g;", "Lma/y0;", "Ljt/g$c;", "Lmd0/u40;", "context", "", "category", CancelUrlParams.intent, "Lmd0/j40;", "optionType", "<init>", "(Lmd0/u40;Ljava/lang/String;Ljava/lang/String;Lmd0/j40;)V", "id", "()Ljava/lang/String;", GraphQLAction.JSON_PROPERTY_DOCUMENT, "name", "Lqa/g;", "writer", "Lma/c0;", "customScalarAdapters", "", "withDefaultValues", "", "serializeVariables", "(Lqa/g;Lma/c0;Z)V", "Lma/a;", "adapter", "()Lma/a;", "Lma/t;", "rootField", "()Lma/t;", "toString", "", "hashCode", "()I", "", "other", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lmd0/u40;", "b", "()Lmd0/u40;", "Ljava/lang/String;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "d", "Lmd0/j40;", "()Lmd0/j40;", "e", PhoneLaunchActivity.TAG, "help-center_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: jt.g, reason: from toString */
/* loaded from: classes14.dex */
public final /* data */ class ContactUsSpeakToAgentQuery implements InterfaceC46510y0<Data> {

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    /* renamed from: f */
    public static final int f146087f = 8;

    /* renamed from: a, reason: from kotlin metadata and from toString */
    @NotNull
    public final ContextInput context;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    @NotNull
    public final String category;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    @NotNull
    public final String intent;

    /* renamed from: d, reason: from kotlin metadata and from toString */
    @NotNull
    public final j40 optionType;

    /* compiled from: ContactUsSpeakToAgentQuery.kt */
    @Metadata(m122959d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0007\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0011\u0010\u0007\u001a\u00020\u00048F¢\u0006\u0006\u001a\u0004\b\u0005\u0010\u0006R\u0014\u0010\b\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\b\u0010\tR\u0014\u0010\n\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\n\u0010\t¨\u0006\u000b"}, m122960d2 = {"Ljt/g$a;", "", "<init>", "()V", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Ljava/lang/String;", "OPERATION_DOCUMENT", "OPERATION_ID", "Ljava/lang/String;", "OPERATION_NAME", "help-center_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: jt.g$a, reason: from kotlin metadata */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        /* renamed from: a */
        public final String m113868a() {
            return "query ContactUsSpeakToAgent($context: ContextInput!, $category: String!, $intent: String!, $optionType: ContactUsOptionType!) { contactUsOptions(context: $context) { speakNextAvailableAgentSheetView(speakNextAvailableSheetRequest: { category: $category intent: $intent optionType: $optionType } ) { __typename ... on SpeakNextAvailableAgentSheet { back heading subheading phoneNumberList { __typename ...phoneNumberList } } ...contactUsFormError } } }  fragment clientSideAnalytics on ClientSideAnalytics { linkName referrerId eventType }  fragment icon on Icon { id description size token theme title spotLight }  fragment uiPrimaryButton on UIPrimaryButton { action { analytics { __typename ...clientSideAnalytics } } primary accessibility analytics { __typename ...clientSideAnalytics } icon { __typename ...icon } disabled }  fragment phoneNumberList on PhoneNumberData { call { __typename ...uiPrimaryButton } phoneType phoneNumber }  fragment contactUsFormError on ContactUsErrorView { errorMessage errorTitle }";
        }

        public Companion() {
        }
    }

    /* compiled from: ContactUsSpeakToAgentQuery.kt */
    @Metadata(m122959d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000e\u001a\u00020\r2\b\u0010\f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000e\u0010\u000fR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0010\u0010\u0012¨\u0006\u0013"}, m122960d2 = {"Ljt/g$b;", "", "Ljt/g$f;", "speakNextAvailableAgentSheetView", "<init>", "(Ljt/g$f;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljt/g$f;", "()Ljt/g$f;", "help-center_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: jt.g$b, reason: from toString */
    public static final /* data */ class ContactUsOptions {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final SpeakNextAvailableAgentSheetView speakNextAvailableAgentSheetView;

        public ContactUsOptions(@NotNull SpeakNextAvailableAgentSheetView speakNextAvailableAgentSheetView) {
            Intrinsics.checkNotNullParameter(speakNextAvailableAgentSheetView, "speakNextAvailableAgentSheetView");
            this.speakNextAvailableAgentSheetView = speakNextAvailableAgentSheetView;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final SpeakNextAvailableAgentSheetView getSpeakNextAvailableAgentSheetView() {
            return this.speakNextAvailableAgentSheetView;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof ContactUsOptions) && Intrinsics.m123810e(this.speakNextAvailableAgentSheetView, ((ContactUsOptions) other).speakNextAvailableAgentSheetView);
        }

        public int hashCode() {
            return this.speakNextAvailableAgentSheetView.hashCode();
        }

        @NotNull
        public String toString() {
            return "ContactUsOptions(speakNextAvailableAgentSheetView=" + this.speakNextAvailableAgentSheetView + ")";
        }
    }

    /* compiled from: ContactUsSpeakToAgentQuery.kt */
    @Metadata(m122959d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\fHÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014¨\u0006\u0015"}, m122960d2 = {"Ljt/g$c;", "Lma/y0$a;", "Ljt/g$b;", "contactUsOptions", "<init>", "(Ljt/g$b;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "d", "Ljt/g$b;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Ljt/g$b;", "help-center_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: jt.g$c, reason: from toString */
    public static final /* data */ class Data implements InterfaceC46510y0.a {

        /* renamed from: d, reason: from kotlin metadata and from toString */
        @NotNull
        public final ContactUsOptions contactUsOptions;

        public Data(@NotNull ContactUsOptions contactUsOptions) {
            Intrinsics.checkNotNullParameter(contactUsOptions, "contactUsOptions");
            this.contactUsOptions = contactUsOptions;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final ContactUsOptions getContactUsOptions() {
            return this.contactUsOptions;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof Data) && Intrinsics.m123810e(this.contactUsOptions, ((Data) other).contactUsOptions);
        }

        public int hashCode() {
            return this.contactUsOptions.hashCode();
        }

        @NotNull
        public String toString() {
            return "Data(contactUsOptions=" + this.contactUsOptions + ")";
        }
    }

    /* compiled from: ContactUsSpeakToAgentQuery.kt */
    @Metadata(m122959d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\n\b\u0087\b\u0018\u00002\u00020\u0001B-\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002\u0012\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\u000b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\u000e\u001a\u00020\rHÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u001a\u0010\u0012\u001a\u00020\u00112\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0012\u0010\u0013R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0014\u0010\fR\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0015\u001a\u0004\b\u0016\u0010\fR\u0017\u0010\u0005\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0015\u001a\u0004\b\u0018\u0010\fR\u001d\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u00068\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u0017\u0010\u001a¨\u0006\u001b"}, m122960d2 = {"Ljt/g$d;", "", "", PriceDropProtectionTermsFragment.KEY_EXIT_FULLY_ON_BACK, "heading", "subheading", "", "Ljt/g$e;", "phoneNumberList", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "d", "Ljava/util/List;", "()Ljava/util/List;", "help-center_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: jt.g$d, reason: from toString */
    public static final /* data */ class OnSpeakNextAvailableAgentSheet {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String back;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final String heading;

        /* renamed from: c, reason: from kotlin metadata and from toString */
        @NotNull
        public final String subheading;

        /* renamed from: d, reason: from kotlin metadata and from toString */
        @NotNull
        public final List<PhoneNumberList> phoneNumberList;

        public OnSpeakNextAvailableAgentSheet(@NotNull String back, @NotNull String heading, @NotNull String subheading, @NotNull List<PhoneNumberList> phoneNumberList) {
            Intrinsics.checkNotNullParameter(back, "back");
            Intrinsics.checkNotNullParameter(heading, "heading");
            Intrinsics.checkNotNullParameter(subheading, "subheading");
            Intrinsics.checkNotNullParameter(phoneNumberList, "phoneNumberList");
            this.back = back;
            this.heading = heading;
            this.subheading = subheading;
            this.phoneNumberList = phoneNumberList;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final String getBack() {
            return this.back;
        }

        @NotNull
        /* renamed from: b, reason: from getter */
        public final String getHeading() {
            return this.heading;
        }

        @NotNull
        /* renamed from: c */
        public final List<PhoneNumberList> m113873c() {
            return this.phoneNumberList;
        }

        @NotNull
        /* renamed from: d, reason: from getter */
        public final String getSubheading() {
            return this.subheading;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof OnSpeakNextAvailableAgentSheet)) {
                return false;
            }
            OnSpeakNextAvailableAgentSheet onSpeakNextAvailableAgentSheet = (OnSpeakNextAvailableAgentSheet) other;
            return Intrinsics.m123810e(this.back, onSpeakNextAvailableAgentSheet.back) && Intrinsics.m123810e(this.heading, onSpeakNextAvailableAgentSheet.heading) && Intrinsics.m123810e(this.subheading, onSpeakNextAvailableAgentSheet.subheading) && Intrinsics.m123810e(this.phoneNumberList, onSpeakNextAvailableAgentSheet.phoneNumberList);
        }

        public int hashCode() {
            return (((((this.back.hashCode() * 31) + this.heading.hashCode()) * 31) + this.subheading.hashCode()) * 31) + this.phoneNumberList.hashCode();
        }

        @NotNull
        public String toString() {
            return "OnSpeakNextAvailableAgentSheet(back=" + this.back + ", heading=" + this.heading + ", subheading=" + this.subheading + ", phoneNumberList=" + this.phoneNumberList + ")";
        }
    }

    /* compiled from: ContactUsSpeakToAgentQuery.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Ljt/g$e;", "", "", "__typename", "Llt/c3;", "phoneNumberList", "<init>", "(Ljava/lang/String;Llt/c3;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Llt/c3;", "()Llt/c3;", "help-center_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: jt.g$e, reason: from toString */
    public static final /* data */ class PhoneNumberList {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final lt.PhoneNumberList phoneNumberList;

        public PhoneNumberList(@NotNull String __typename, @NotNull lt.PhoneNumberList phoneNumberList) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(phoneNumberList, "phoneNumberList");
            this.__typename = __typename;
            this.phoneNumberList = phoneNumberList;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final lt.PhoneNumberList getPhoneNumberList() {
            return this.phoneNumberList;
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
            if (!(other instanceof PhoneNumberList)) {
                return false;
            }
            PhoneNumberList phoneNumberList = (PhoneNumberList) other;
            return Intrinsics.m123810e(this.__typename, phoneNumberList.__typename) && Intrinsics.m123810e(this.phoneNumberList, phoneNumberList.phoneNumberList);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.phoneNumberList.hashCode();
        }

        @NotNull
        public String toString() {
            return "PhoneNumberList(__typename=" + this.__typename + ", phoneNumberList=" + this.phoneNumberList + ")";
        }
    }

    /* compiled from: ContactUsSpeakToAgentQuery.kt */
    @Metadata(m122959d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u000b\b\u0087\b\u0018\u00002\u00020\u0001B#\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\r\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u001a\u0010\u0011\u001a\u00020\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u000bR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0016\u0010\u0018R\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0019\u001a\u0004\b\u0013\u0010\u001a¨\u0006\u001b"}, m122960d2 = {"Ljt/g$f;", "", "", "__typename", "Ljt/g$d;", "onSpeakNextAvailableAgentSheet", "Llt/w0;", "contactUsFormError", "<init>", "(Ljava/lang/String;Ljt/g$d;Llt/w0;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "b", "Ljt/g$d;", "()Ljt/g$d;", "Llt/w0;", "()Llt/w0;", "help-center_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: jt.g$f, reason: from toString */
    public static final /* data */ class SpeakNextAvailableAgentSheetView {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        public final OnSpeakNextAvailableAgentSheet onSpeakNextAvailableAgentSheet;

        /* renamed from: c, reason: from kotlin metadata and from toString */
        public final ContactUsFormError contactUsFormError;

        public SpeakNextAvailableAgentSheetView(@NotNull String __typename, OnSpeakNextAvailableAgentSheet onSpeakNextAvailableAgentSheet, ContactUsFormError contactUsFormError) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            this.__typename = __typename;
            this.onSpeakNextAvailableAgentSheet = onSpeakNextAvailableAgentSheet;
            this.contactUsFormError = contactUsFormError;
        }

        /* renamed from: a, reason: from getter */
        public final ContactUsFormError getContactUsFormError() {
            return this.contactUsFormError;
        }

        /* renamed from: b, reason: from getter */
        public final OnSpeakNextAvailableAgentSheet getOnSpeakNextAvailableAgentSheet() {
            return this.onSpeakNextAvailableAgentSheet;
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
            if (!(other instanceof SpeakNextAvailableAgentSheetView)) {
                return false;
            }
            SpeakNextAvailableAgentSheetView speakNextAvailableAgentSheetView = (SpeakNextAvailableAgentSheetView) other;
            return Intrinsics.m123810e(this.__typename, speakNextAvailableAgentSheetView.__typename) && Intrinsics.m123810e(this.onSpeakNextAvailableAgentSheet, speakNextAvailableAgentSheetView.onSpeakNextAvailableAgentSheet) && Intrinsics.m123810e(this.contactUsFormError, speakNextAvailableAgentSheetView.contactUsFormError);
        }

        public int hashCode() {
            int iHashCode = this.__typename.hashCode() * 31;
            OnSpeakNextAvailableAgentSheet onSpeakNextAvailableAgentSheet = this.onSpeakNextAvailableAgentSheet;
            int iHashCode2 = (iHashCode + (onSpeakNextAvailableAgentSheet == null ? 0 : onSpeakNextAvailableAgentSheet.hashCode())) * 31;
            ContactUsFormError contactUsFormError = this.contactUsFormError;
            return iHashCode2 + (contactUsFormError != null ? contactUsFormError.hashCode() : 0);
        }

        @NotNull
        public String toString() {
            return "SpeakNextAvailableAgentSheetView(__typename=" + this.__typename + ", onSpeakNextAvailableAgentSheet=" + this.onSpeakNextAvailableAgentSheet + ", contactUsFormError=" + this.contactUsFormError + ")";
        }
    }

    public ContactUsSpeakToAgentQuery(@NotNull ContextInput context, @NotNull String category, @NotNull String intent, @NotNull j40 optionType) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(category, "category");
        Intrinsics.checkNotNullParameter(intent, "intent");
        Intrinsics.checkNotNullParameter(optionType, "optionType");
        this.context = context;
        this.category = category;
        this.intent = intent;
        this.optionType = optionType;
    }

    @NotNull
    /* renamed from: a, reason: from getter */
    public final String getCategory() {
        return this.category;
    }

    @Override // ma.InterfaceC46478i0
    @NotNull
    public InterfaceC46460a<Data> adapter() {
        return C46463b.m146340d(C41714b0.f165754a, false, 1, null);
    }

    @NotNull
    /* renamed from: b, reason: from getter */
    public final ContextInput getContext() {
        return this.context;
    }

    @NotNull
    /* renamed from: c, reason: from getter */
    public final String getIntent() {
        return this.intent;
    }

    @NotNull
    /* renamed from: d, reason: from getter */
    public final j40 getOptionType() {
        return this.optionType;
    }

    @Override // ma.InterfaceC46502u0
    @NotNull
    /* renamed from: document */
    public String getDocument() {
        return INSTANCE.m113868a();
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ContactUsSpeakToAgentQuery)) {
            return false;
        }
        ContactUsSpeakToAgentQuery contactUsSpeakToAgentQuery = (ContactUsSpeakToAgentQuery) other;
        return Intrinsics.m123810e(this.context, contactUsSpeakToAgentQuery.context) && Intrinsics.m123810e(this.category, contactUsSpeakToAgentQuery.category) && Intrinsics.m123810e(this.intent, contactUsSpeakToAgentQuery.intent) && this.optionType == contactUsSpeakToAgentQuery.optionType;
    }

    public int hashCode() {
        return (((((this.context.hashCode() * 31) + this.category.hashCode()) * 31) + this.intent.hashCode()) * 31) + this.optionType.hashCode();
    }

    @Override // ma.InterfaceC46502u0
    @NotNull
    /* renamed from: id */
    public String mo306id() {
        return "be0f4ed0cd7d4333308cbd110425ae14f0b7dcd8246ae1caf2974872011b575d";
    }

    @Override // ma.InterfaceC46502u0
    @NotNull
    public String name() {
        return "ContactUsSpeakToAgent";
    }

    @Override // ma.InterfaceC46478i0
    @NotNull
    public C46499t rootField() {
        return new C46499t.a("data", v33.INSTANCE.m160619a()).m146486e(C56012g.f222363a.m174802a()).m146484c();
    }

    @Override // ma.InterfaceC46478i0
    public void serializeVariables(@NotNull InterfaceC62145g writer, @NotNull C46466c0 customScalarAdapters, boolean withDefaultValues) throws IOException {
        Intrinsics.checkNotNullParameter(writer, "writer");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        C41726f0.f165788a.m131487a(writer, this, customScalarAdapters, withDefaultValues);
    }

    @NotNull
    public String toString() {
        return "ContactUsSpeakToAgentQuery(context=" + this.context + ", category=" + this.category + ", intent=" + this.intent + ", optionType=" + this.optionType + ")";
    }
}
