package i72;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.bookingservicing.cancelBooking.flight.utils.CancelUrlParams;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: ContactUsForm.kt */
@Metadata(m122959d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\t\b\u0081\b\u0018\u00002\u00020\u0001B/\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0002¢\u0006\u0004\b\u0007\u0010\bJ8\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0004\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00022\b\b\u0002\u0010\u0006\u001a\u00020\u0002HÆ\u0001¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\u000b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\u000e\u001a\u00020\rHÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u001a\u0010\u0012\u001a\u00020\u00112\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0012\u0010\u0013R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\t\u0010\u0014\u001a\u0004\b\u0015\u0010\fR\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0014\u001a\u0004\b\u0017\u0010\fR\u0017\u0010\u0005\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0014\u001a\u0004\b\u0018\u0010\fR\u0017\u0010\u0006\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u0014\u001a\u0004\b\u0019\u0010\f¨\u0006\u001a"}, m122960d2 = {"Li72/f;", "", "", "phoneNumber", "itineraryNumber", "category", CancelUrlParams.intent, "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Li72/f;", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", PhoneLaunchActivity.TAG, "b", "e", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "d", "help-center_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: i72.f, reason: from toString */
/* loaded from: classes19.dex */
public final /* data */ class ContactUsFormData {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    @NotNull
    public final String phoneNumber;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    @NotNull
    public final String itineraryNumber;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    @NotNull
    public final String category;

    /* renamed from: d, reason: from kotlin metadata and from toString */
    @NotNull
    public final String intent;

    public ContactUsFormData() {
        this(null, null, null, null, 15, null);
    }

    /* renamed from: b */
    public static /* synthetic */ ContactUsFormData m100445b(ContactUsFormData contactUsFormData, String str, String str2, String str3, String str4, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            str = contactUsFormData.phoneNumber;
        }
        if ((i14 & 2) != 0) {
            str2 = contactUsFormData.itineraryNumber;
        }
        if ((i14 & 4) != 0) {
            str3 = contactUsFormData.category;
        }
        if ((i14 & 8) != 0) {
            str4 = contactUsFormData.intent;
        }
        return contactUsFormData.m100446a(str, str2, str3, str4);
    }

    @NotNull
    /* renamed from: a */
    public final ContactUsFormData m100446a(@NotNull String phoneNumber, @NotNull String itineraryNumber, @NotNull String category, @NotNull String intent) {
        Intrinsics.checkNotNullParameter(phoneNumber, "phoneNumber");
        Intrinsics.checkNotNullParameter(itineraryNumber, "itineraryNumber");
        Intrinsics.checkNotNullParameter(category, "category");
        Intrinsics.checkNotNullParameter(intent, "intent");
        return new ContactUsFormData(phoneNumber, itineraryNumber, category, intent);
    }

    @NotNull
    /* renamed from: c, reason: from getter */
    public final String getCategory() {
        return this.category;
    }

    @NotNull
    /* renamed from: d, reason: from getter */
    public final String getIntent() {
        return this.intent;
    }

    @NotNull
    /* renamed from: e, reason: from getter */
    public final String getItineraryNumber() {
        return this.itineraryNumber;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ContactUsFormData)) {
            return false;
        }
        ContactUsFormData contactUsFormData = (ContactUsFormData) other;
        return Intrinsics.m123810e(this.phoneNumber, contactUsFormData.phoneNumber) && Intrinsics.m123810e(this.itineraryNumber, contactUsFormData.itineraryNumber) && Intrinsics.m123810e(this.category, contactUsFormData.category) && Intrinsics.m123810e(this.intent, contactUsFormData.intent);
    }

    @NotNull
    /* renamed from: f, reason: from getter */
    public final String getPhoneNumber() {
        return this.phoneNumber;
    }

    public int hashCode() {
        return (((((this.phoneNumber.hashCode() * 31) + this.itineraryNumber.hashCode()) * 31) + this.category.hashCode()) * 31) + this.intent.hashCode();
    }

    @NotNull
    public String toString() {
        return "ContactUsFormData(phoneNumber=" + this.phoneNumber + ", itineraryNumber=" + this.itineraryNumber + ", category=" + this.category + ", intent=" + this.intent + ")";
    }

    public ContactUsFormData(@NotNull String phoneNumber, @NotNull String itineraryNumber, @NotNull String category, @NotNull String intent) {
        Intrinsics.checkNotNullParameter(phoneNumber, "phoneNumber");
        Intrinsics.checkNotNullParameter(itineraryNumber, "itineraryNumber");
        Intrinsics.checkNotNullParameter(category, "category");
        Intrinsics.checkNotNullParameter(intent, "intent");
        this.phoneNumber = phoneNumber;
        this.itineraryNumber = itineraryNumber;
        this.category = category;
        this.intent = intent;
    }

    public /* synthetic */ ContactUsFormData(String str, String str2, String str3, String str4, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        this((i14 & 1) != 0 ? "" : str, (i14 & 2) != 0 ? "" : str2, (i14 & 4) != 0 ? "" : str3, (i14 & 8) != 0 ? "" : str4);
    }
}
