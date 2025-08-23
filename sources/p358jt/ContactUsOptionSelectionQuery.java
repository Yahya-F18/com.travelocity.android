package p358jt;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.bookingservicing.cancelBooking.flight.utils.CancelUrlParams;
import com.expedia.bookingservicing.changeBooking.flight.utils.UrlParamsAndKeys;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.GraphQLAction;
import java.io.IOException;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import lt.ContactUsFormError;
import lt.ContactUsOption;
import ma.C46463b;
import ma.C46466c0;
import ma.C46499t;
import ma.InterfaceC46460a;
import ma.InterfaceC46510y0;
import md0.ContextInput;
import md0.v33;
import org.jetbrains.annotations.NotNull;
import p389kt.C41776w;
import p389kt.C41785z;
import p454nt.C56011f;
import qa.InterfaceC62145g;

/* compiled from: ContactUsOptionSelectionQuery.kt */
@Metadata(m122959d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\r\b\u0087\b\u0018\u0000 /2\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0006.)-,/'B/\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\u0007\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0005\u0012\u0006\u0010\t\u001a\u00020\u0005¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\f\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000e\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u000e\u0010\rJ\u000f\u0010\u000f\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u000f\u0010\rJ'\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0015\u001a\u00020\u0014H\u0016¢\u0006\u0004\b\u0017\u0010\u0018J\u0015\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00020\u0019H\u0016¢\u0006\u0004\b\u001a\u0010\u001bJ\u000f\u0010\u001d\u001a\u00020\u001cH\u0016¢\u0006\u0004\b\u001d\u0010\u001eJ\u0010\u0010\u001f\u001a\u00020\u0005HÖ\u0001¢\u0006\u0004\b\u001f\u0010\rJ\u0010\u0010!\u001a\u00020 HÖ\u0001¢\u0006\u0004\b!\u0010\"J\u001a\u0010%\u001a\u00020\u00142\b\u0010$\u001a\u0004\u0018\u00010#HÖ\u0003¢\u0006\u0004\b%\u0010&R\u0017\u0010\u0004\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\b'\u0010(\u001a\u0004\b)\u0010*R\u0017\u0010\u0006\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b)\u0010+\u001a\u0004\b,\u0010\rR\u0017\u0010\u0007\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b-\u0010+\u001a\u0004\b.\u0010\rR\u0017\u0010\b\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b.\u0010+\u001a\u0004\b'\u0010\rR\u0017\u0010\t\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b,\u0010+\u001a\u0004\b-\u0010\r¨\u00060"}, m122960d2 = {"Ljt/f;", "Lma/y0;", "Ljt/f$d;", "Lmd0/u40;", "context", "", "phoneNumber", "itineraryNumber", "category", CancelUrlParams.intent, "<init>", "(Lmd0/u40;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "id", "()Ljava/lang/String;", GraphQLAction.JSON_PROPERTY_DOCUMENT, "name", "Lqa/g;", "writer", "Lma/c0;", "customScalarAdapters", "", "withDefaultValues", "", "serializeVariables", "(Lqa/g;Lma/c0;Z)V", "Lma/a;", "adapter", "()Lma/a;", "Lma/t;", "rootField", "()Lma/t;", "toString", "", "hashCode", "()I", "", "other", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lmd0/u40;", "b", "()Lmd0/u40;", "Ljava/lang/String;", "e", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "d", PhoneLaunchActivity.TAG, "help-center_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: jt.f, reason: from toString */
/* loaded from: classes14.dex */
public final /* data */ class ContactUsOptionSelectionQuery implements InterfaceC46510y0<Data> {

    /* renamed from: f, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    /* renamed from: g */
    public static final int f146070g = 8;

    /* renamed from: a, reason: from kotlin metadata and from toString */
    @NotNull
    public final ContextInput context;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    @NotNull
    public final String phoneNumber;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    @NotNull
    public final String itineraryNumber;

    /* renamed from: d, reason: from kotlin metadata and from toString */
    @NotNull
    public final String category;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    @NotNull
    public final String intent;

    /* compiled from: ContactUsOptionSelectionQuery.kt */
    @Metadata(m122959d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0007\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0011\u0010\u0007\u001a\u00020\u00048F¢\u0006\u0006\u001a\u0004\b\u0005\u0010\u0006R\u0014\u0010\b\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\b\u0010\tR\u0014\u0010\n\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\n\u0010\t¨\u0006\u000b"}, m122960d2 = {"Ljt/f$a;", "", "<init>", "()V", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Ljava/lang/String;", "OPERATION_DOCUMENT", "OPERATION_ID", "Ljava/lang/String;", "OPERATION_NAME", "help-center_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: jt.f$a, reason: from kotlin metadata */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        /* renamed from: a */
        public final String m113853a() {
            return "query ContactUsOptionSelection($context: ContextInput!, $phoneNumber: String!, $itineraryNumber: String!, $category: String!, $intent: String!) { contactUsOptions(context: $context) { contactUsOptionsView(searchFormInput: { phoneNumber: $phoneNumber itineraryNumber: $itineraryNumber category: $category intent: $intent } ) { __typename ... on ContactOptionsSheet { options { __typename ...ContactUsOption } heading subheading } ...contactUsFormError } } }  fragment icon on Icon { id description size token theme title spotLight }  fragment ContactUsOption on ContactUsOption { optionLabel leftIcon { __typename ...icon } rightIcon { __typename ...icon } waitTime option }  fragment contactUsFormError on ContactUsErrorView { errorMessage errorTitle }";
        }

        public Companion() {
        }
    }

    /* compiled from: ContactUsOptionSelectionQuery.kt */
    @Metadata(m122959d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000e\u001a\u00020\r2\b\u0010\f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000e\u0010\u000fR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0010\u0010\u0012¨\u0006\u0013"}, m122960d2 = {"Ljt/f$b;", "", "Ljt/f$c;", "contactUsOptionsView", "<init>", "(Ljt/f$c;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljt/f$c;", "()Ljt/f$c;", "help-center_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: jt.f$b, reason: from toString */
    public static final /* data */ class ContactUsOptions {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final ContactUsOptionsView contactUsOptionsView;

        public ContactUsOptions(@NotNull ContactUsOptionsView contactUsOptionsView) {
            Intrinsics.checkNotNullParameter(contactUsOptionsView, "contactUsOptionsView");
            this.contactUsOptionsView = contactUsOptionsView;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final ContactUsOptionsView getContactUsOptionsView() {
            return this.contactUsOptionsView;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof ContactUsOptions) && Intrinsics.m123810e(this.contactUsOptionsView, ((ContactUsOptions) other).contactUsOptionsView);
        }

        public int hashCode() {
            return this.contactUsOptionsView.hashCode();
        }

        @NotNull
        public String toString() {
            return "ContactUsOptions(contactUsOptionsView=" + this.contactUsOptionsView + ")";
        }
    }

    /* compiled from: ContactUsOptionSelectionQuery.kt */
    @Metadata(m122959d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u000b\b\u0087\b\u0018\u00002\u00020\u0001B#\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\r\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u001a\u0010\u0011\u001a\u00020\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u000bR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0016\u0010\u0018R\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0019\u001a\u0004\b\u0013\u0010\u001a¨\u0006\u001b"}, m122960d2 = {"Ljt/f$c;", "", "", "__typename", "Ljt/f$e;", "onContactOptionsSheet", "Llt/w0;", "contactUsFormError", "<init>", "(Ljava/lang/String;Ljt/f$e;Llt/w0;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "b", "Ljt/f$e;", "()Ljt/f$e;", "Llt/w0;", "()Llt/w0;", "help-center_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: jt.f$c, reason: from toString */
    public static final /* data */ class ContactUsOptionsView {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        public final OnContactOptionsSheet onContactOptionsSheet;

        /* renamed from: c, reason: from kotlin metadata and from toString */
        public final ContactUsFormError contactUsFormError;

        public ContactUsOptionsView(@NotNull String __typename, OnContactOptionsSheet onContactOptionsSheet, ContactUsFormError contactUsFormError) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            this.__typename = __typename;
            this.onContactOptionsSheet = onContactOptionsSheet;
            this.contactUsFormError = contactUsFormError;
        }

        /* renamed from: a, reason: from getter */
        public final ContactUsFormError getContactUsFormError() {
            return this.contactUsFormError;
        }

        /* renamed from: b, reason: from getter */
        public final OnContactOptionsSheet getOnContactOptionsSheet() {
            return this.onContactOptionsSheet;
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
            if (!(other instanceof ContactUsOptionsView)) {
                return false;
            }
            ContactUsOptionsView contactUsOptionsView = (ContactUsOptionsView) other;
            return Intrinsics.m123810e(this.__typename, contactUsOptionsView.__typename) && Intrinsics.m123810e(this.onContactOptionsSheet, contactUsOptionsView.onContactOptionsSheet) && Intrinsics.m123810e(this.contactUsFormError, contactUsOptionsView.contactUsFormError);
        }

        public int hashCode() {
            int iHashCode = this.__typename.hashCode() * 31;
            OnContactOptionsSheet onContactOptionsSheet = this.onContactOptionsSheet;
            int iHashCode2 = (iHashCode + (onContactOptionsSheet == null ? 0 : onContactOptionsSheet.hashCode())) * 31;
            ContactUsFormError contactUsFormError = this.contactUsFormError;
            return iHashCode2 + (contactUsFormError != null ? contactUsFormError.hashCode() : 0);
        }

        @NotNull
        public String toString() {
            return "ContactUsOptionsView(__typename=" + this.__typename + ", onContactOptionsSheet=" + this.onContactOptionsSheet + ", contactUsFormError=" + this.contactUsFormError + ")";
        }
    }

    /* compiled from: ContactUsOptionSelectionQuery.kt */
    @Metadata(m122959d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\fHÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014¨\u0006\u0015"}, m122960d2 = {"Ljt/f$d;", "Lma/y0$a;", "Ljt/f$b;", "contactUsOptions", "<init>", "(Ljt/f$b;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "d", "Ljt/f$b;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Ljt/f$b;", "help-center_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: jt.f$d, reason: from toString */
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

    /* compiled from: ContactUsOptionSelectionQuery.kt */
    @Metadata(m122959d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\t\b\u0087\b\u0018\u00002\u00020\u0001B%\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\u0007\u001a\u00020\u0005¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0005HÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\r\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u001a\u0010\u0011\u001a\u00020\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0011\u0010\u0012R\u001d\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016R\u0017\u0010\u0006\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0017\u001a\u0004\b\u0013\u0010\u000bR\u0017\u0010\u0007\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0017\u001a\u0004\b\u0018\u0010\u000b¨\u0006\u0019"}, m122960d2 = {"Ljt/f$e;", "", "", "Ljt/f$f;", UrlParamsAndKeys.optionsParam, "", "heading", "subheading", "<init>", "(Ljava/util/List;Ljava/lang/String;Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/util/List;", "b", "()Ljava/util/List;", "Ljava/lang/String;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "help-center_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: jt.f$e, reason: from toString */
    public static final /* data */ class OnContactOptionsSheet {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final List<Option> options;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final String heading;

        /* renamed from: c, reason: from kotlin metadata and from toString */
        @NotNull
        public final String subheading;

        public OnContactOptionsSheet(@NotNull List<Option> options, @NotNull String heading, @NotNull String subheading) {
            Intrinsics.checkNotNullParameter(options, "options");
            Intrinsics.checkNotNullParameter(heading, "heading");
            Intrinsics.checkNotNullParameter(subheading, "subheading");
            this.options = options;
            this.heading = heading;
            this.subheading = subheading;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final String getHeading() {
            return this.heading;
        }

        @NotNull
        /* renamed from: b */
        public final List<Option> m113860b() {
            return this.options;
        }

        @NotNull
        /* renamed from: c, reason: from getter */
        public final String getSubheading() {
            return this.subheading;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof OnContactOptionsSheet)) {
                return false;
            }
            OnContactOptionsSheet onContactOptionsSheet = (OnContactOptionsSheet) other;
            return Intrinsics.m123810e(this.options, onContactOptionsSheet.options) && Intrinsics.m123810e(this.heading, onContactOptionsSheet.heading) && Intrinsics.m123810e(this.subheading, onContactOptionsSheet.subheading);
        }

        public int hashCode() {
            return (((this.options.hashCode() * 31) + this.heading.hashCode()) * 31) + this.subheading.hashCode();
        }

        @NotNull
        public String toString() {
            return "OnContactOptionsSheet(options=" + this.options + ", heading=" + this.heading + ", subheading=" + this.subheading + ")";
        }
    }

    /* compiled from: ContactUsOptionSelectionQuery.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Ljt/f$f;", "", "", "__typename", "Llt/f1;", "contactUsOption", "<init>", "(Ljava/lang/String;Llt/f1;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Llt/f1;", "()Llt/f1;", "help-center_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: jt.f$f, reason: from toString */
    public static final /* data */ class Option {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final ContactUsOption contactUsOption;

        public Option(@NotNull String __typename, @NotNull ContactUsOption contactUsOption) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(contactUsOption, "contactUsOption");
            this.__typename = __typename;
            this.contactUsOption = contactUsOption;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final ContactUsOption getContactUsOption() {
            return this.contactUsOption;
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
            if (!(other instanceof Option)) {
                return false;
            }
            Option option = (Option) other;
            return Intrinsics.m123810e(this.__typename, option.__typename) && Intrinsics.m123810e(this.contactUsOption, option.contactUsOption);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.contactUsOption.hashCode();
        }

        @NotNull
        public String toString() {
            return "Option(__typename=" + this.__typename + ", contactUsOption=" + this.contactUsOption + ")";
        }
    }

    public ContactUsOptionSelectionQuery(@NotNull ContextInput context, @NotNull String phoneNumber, @NotNull String itineraryNumber, @NotNull String category, @NotNull String intent) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(phoneNumber, "phoneNumber");
        Intrinsics.checkNotNullParameter(itineraryNumber, "itineraryNumber");
        Intrinsics.checkNotNullParameter(category, "category");
        Intrinsics.checkNotNullParameter(intent, "intent");
        this.context = context;
        this.phoneNumber = phoneNumber;
        this.itineraryNumber = itineraryNumber;
        this.category = category;
        this.intent = intent;
    }

    @NotNull
    /* renamed from: a, reason: from getter */
    public final String getCategory() {
        return this.category;
    }

    @Override // ma.InterfaceC46478i0
    @NotNull
    public InterfaceC46460a<Data> adapter() {
        return C46463b.m146340d(C41776w.f165920a, false, 1, null);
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
    public final String getItineraryNumber() {
        return this.itineraryNumber;
    }

    @Override // ma.InterfaceC46502u0
    @NotNull
    /* renamed from: document */
    public String getDocument() {
        return INSTANCE.m113853a();
    }

    @NotNull
    /* renamed from: e, reason: from getter */
    public final String getPhoneNumber() {
        return this.phoneNumber;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ContactUsOptionSelectionQuery)) {
            return false;
        }
        ContactUsOptionSelectionQuery contactUsOptionSelectionQuery = (ContactUsOptionSelectionQuery) other;
        return Intrinsics.m123810e(this.context, contactUsOptionSelectionQuery.context) && Intrinsics.m123810e(this.phoneNumber, contactUsOptionSelectionQuery.phoneNumber) && Intrinsics.m123810e(this.itineraryNumber, contactUsOptionSelectionQuery.itineraryNumber) && Intrinsics.m123810e(this.category, contactUsOptionSelectionQuery.category) && Intrinsics.m123810e(this.intent, contactUsOptionSelectionQuery.intent);
    }

    public int hashCode() {
        return (((((((this.context.hashCode() * 31) + this.phoneNumber.hashCode()) * 31) + this.itineraryNumber.hashCode()) * 31) + this.category.hashCode()) * 31) + this.intent.hashCode();
    }

    @Override // ma.InterfaceC46502u0
    @NotNull
    /* renamed from: id */
    public String mo306id() {
        return "830c5f9bc206ef85249957c78fac34dae59a662a2177fdb6e5829496c63d4ef1";
    }

    @Override // ma.InterfaceC46502u0
    @NotNull
    public String name() {
        return "ContactUsOptionSelection";
    }

    @Override // ma.InterfaceC46478i0
    @NotNull
    public C46499t rootField() {
        return new C46499t.a("data", v33.INSTANCE.m160619a()).m146486e(C56011f.f222356a.m174801a()).m146484c();
    }

    @Override // ma.InterfaceC46478i0
    public void serializeVariables(@NotNull InterfaceC62145g writer, @NotNull C46466c0 customScalarAdapters, boolean withDefaultValues) throws IOException {
        Intrinsics.checkNotNullParameter(writer, "writer");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        C41785z.f165945a.m131595a(writer, this, customScalarAdapters, withDefaultValues);
    }

    @NotNull
    public String toString() {
        return "ContactUsOptionSelectionQuery(context=" + this.context + ", phoneNumber=" + this.phoneNumber + ", itineraryNumber=" + this.itineraryNumber + ", category=" + this.category + ", intent=" + this.intent + ")";
    }
}
