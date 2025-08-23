package o03;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import ma.InterfaceC46486m0;
import org.jetbrains.annotations.NotNull;

/* compiled from: TravelerProfile.kt */
@Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u000e\b\u0086\b\u0018\u00002\u00020\u0001B7\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\u0007\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0005\u0012\u0006\u0010\t\u001a\u00020\u0005¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\f\u001a\u00020\u0005HÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000e\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u001a\u0010\u0013\u001a\u00020\u00122\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010HÖ\u0003¢\u0006\u0004\b\u0013\u0010\u0014R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\u000fR\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0016\u001a\u0004\b\u0019\u0010\u000fR\u0017\u0010\u0006\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u001a\u001a\u0004\b\u001b\u0010\rR\u0017\u0010\u0007\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\u001c\u0010\u001a\u001a\u0004\b\u0018\u0010\rR\u0017\u0010\b\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\u001d\u0010\u001a\u001a\u0004\b\u0015\u0010\rR\u0017\u0010\t\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\u001e\u0010\u001a\u001a\u0004\b\u001f\u0010\r¨\u0006 "}, m122960d2 = {"Lo03/na;", "Lma/m0;", "", "tuid", "expUserId", "", "firstName", "middleName", "lastName", "emailAddress", "<init>", "(IILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "d", "I", PhoneLaunchActivity.TAG, "e", "b", "Ljava/lang/String;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "g", "h", "i", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "networking_release"}, m122961k = 1, m122962mv = {1, 9, 0}, m122964xi = 48)
/* renamed from: o03.na, reason: from toString */
/* loaded from: classes3.dex */
public final /* data */ class TravelerProfile implements InterfaceC46486m0 {

    /* renamed from: d, reason: from kotlin metadata and from toString */
    public final int tuid;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    public final int expUserId;

    /* renamed from: f, reason: from kotlin metadata and from toString */
    @NotNull
    public final String firstName;

    /* renamed from: g, reason: from kotlin metadata and from toString */
    @NotNull
    public final String middleName;

    /* renamed from: h, reason: from kotlin metadata and from toString */
    @NotNull
    public final String lastName;

    /* renamed from: i, reason: from kotlin metadata and from toString */
    @NotNull
    public final String emailAddress;

    public TravelerProfile(int i14, int i15, @NotNull String firstName, @NotNull String middleName, @NotNull String lastName, @NotNull String emailAddress) {
        Intrinsics.checkNotNullParameter(firstName, "firstName");
        Intrinsics.checkNotNullParameter(middleName, "middleName");
        Intrinsics.checkNotNullParameter(lastName, "lastName");
        Intrinsics.checkNotNullParameter(emailAddress, "emailAddress");
        this.tuid = i14;
        this.expUserId = i15;
        this.firstName = firstName;
        this.middleName = middleName;
        this.lastName = lastName;
        this.emailAddress = emailAddress;
    }

    @NotNull
    /* renamed from: a, reason: from getter */
    public final String getEmailAddress() {
        return this.emailAddress;
    }

    /* renamed from: b, reason: from getter */
    public final int getExpUserId() {
        return this.expUserId;
    }

    @NotNull
    /* renamed from: c, reason: from getter */
    public final String getFirstName() {
        return this.firstName;
    }

    @NotNull
    /* renamed from: d, reason: from getter */
    public final String getLastName() {
        return this.lastName;
    }

    @NotNull
    /* renamed from: e, reason: from getter */
    public final String getMiddleName() {
        return this.middleName;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof TravelerProfile)) {
            return false;
        }
        TravelerProfile travelerProfile = (TravelerProfile) other;
        return this.tuid == travelerProfile.tuid && this.expUserId == travelerProfile.expUserId && Intrinsics.m123810e(this.firstName, travelerProfile.firstName) && Intrinsics.m123810e(this.middleName, travelerProfile.middleName) && Intrinsics.m123810e(this.lastName, travelerProfile.lastName) && Intrinsics.m123810e(this.emailAddress, travelerProfile.emailAddress);
    }

    /* renamed from: f, reason: from getter */
    public final int getTuid() {
        return this.tuid;
    }

    public int hashCode() {
        return (((((((((Integer.hashCode(this.tuid) * 31) + Integer.hashCode(this.expUserId)) * 31) + this.firstName.hashCode()) * 31) + this.middleName.hashCode()) * 31) + this.lastName.hashCode()) * 31) + this.emailAddress.hashCode();
    }

    @NotNull
    public String toString() {
        return "TravelerProfile(tuid=" + this.tuid + ", expUserId=" + this.expUserId + ", firstName=" + this.firstName + ", middleName=" + this.middleName + ", lastName=" + this.lastName + ", emailAddress=" + this.emailAddress + ")";
    }
}
