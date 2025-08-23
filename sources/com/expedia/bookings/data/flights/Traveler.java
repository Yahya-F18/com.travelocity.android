package com.expedia.bookings.data.flights;

import com.expedia.universalloginv2.navigation.ULScreensKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: Traveler.kt */
@Metadata(m122959d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0014\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B7\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\u0003\u0012\u0006\u0010\b\u001a\u00020\t¢\u0006\u0004\b\n\u0010\u000bJ\t\u0010\u0014\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0015\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0016\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0017\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0018\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0019\u001a\u00020\tHÆ\u0003JE\u0010\u001a\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\u00032\b\b\u0002\u0010\b\u001a\u00020\tHÆ\u0001J\u0013\u0010\u001b\u001a\u00020\t2\b\u0010\u001c\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001d\u001a\u00020\u001eHÖ\u0001J\t\u0010\u001f\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\rR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\rR\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\rR\u0011\u0010\u0007\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\rR\u0011\u0010\b\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013¨\u0006 "}, m122960d2 = {"Lcom/expedia/bookings/data/flights/Traveler;", "", "firstName", "", "lastName", "phoneCountryCode", ULScreensKt.PHONE, "email", "expediaEmailOptIn", "", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Z)V", "getFirstName", "()Ljava/lang/String;", "getLastName", "getPhoneCountryCode", "getPhone", "getEmail", "getExpediaEmailOptIn", "()Z", "component1", "component2", "component3", "component4", "component5", "component6", "copy", "equals", "other", "hashCode", "", "toString", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public final /* data */ class Traveler {

    @NotNull
    private final String email;
    private final boolean expediaEmailOptIn;

    @NotNull
    private final String firstName;

    @NotNull
    private final String lastName;

    @NotNull
    private final String phone;

    @NotNull
    private final String phoneCountryCode;

    public Traveler(@NotNull String firstName, @NotNull String lastName, @NotNull String phoneCountryCode, @NotNull String phone, @NotNull String email, boolean z14) {
        Intrinsics.checkNotNullParameter(firstName, "firstName");
        Intrinsics.checkNotNullParameter(lastName, "lastName");
        Intrinsics.checkNotNullParameter(phoneCountryCode, "phoneCountryCode");
        Intrinsics.checkNotNullParameter(phone, "phone");
        Intrinsics.checkNotNullParameter(email, "email");
        this.firstName = firstName;
        this.lastName = lastName;
        this.phoneCountryCode = phoneCountryCode;
        this.phone = phone;
        this.email = email;
        this.expediaEmailOptIn = z14;
    }

    public static /* synthetic */ Traveler copy$default(Traveler traveler, String str, String str2, String str3, String str4, String str5, boolean z14, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            str = traveler.firstName;
        }
        if ((i14 & 2) != 0) {
            str2 = traveler.lastName;
        }
        if ((i14 & 4) != 0) {
            str3 = traveler.phoneCountryCode;
        }
        if ((i14 & 8) != 0) {
            str4 = traveler.phone;
        }
        if ((i14 & 16) != 0) {
            str5 = traveler.email;
        }
        if ((i14 & 32) != 0) {
            z14 = traveler.expediaEmailOptIn;
        }
        String str6 = str5;
        boolean z15 = z14;
        return traveler.copy(str, str2, str3, str4, str6, z15);
    }

    @NotNull
    /* renamed from: component1, reason: from getter */
    public final String getFirstName() {
        return this.firstName;
    }

    @NotNull
    /* renamed from: component2, reason: from getter */
    public final String getLastName() {
        return this.lastName;
    }

    @NotNull
    /* renamed from: component3, reason: from getter */
    public final String getPhoneCountryCode() {
        return this.phoneCountryCode;
    }

    @NotNull
    /* renamed from: component4, reason: from getter */
    public final String getPhone() {
        return this.phone;
    }

    @NotNull
    /* renamed from: component5, reason: from getter */
    public final String getEmail() {
        return this.email;
    }

    /* renamed from: component6, reason: from getter */
    public final boolean getExpediaEmailOptIn() {
        return this.expediaEmailOptIn;
    }

    @NotNull
    public final Traveler copy(@NotNull String firstName, @NotNull String lastName, @NotNull String phoneCountryCode, @NotNull String phone, @NotNull String email, boolean expediaEmailOptIn) {
        Intrinsics.checkNotNullParameter(firstName, "firstName");
        Intrinsics.checkNotNullParameter(lastName, "lastName");
        Intrinsics.checkNotNullParameter(phoneCountryCode, "phoneCountryCode");
        Intrinsics.checkNotNullParameter(phone, "phone");
        Intrinsics.checkNotNullParameter(email, "email");
        return new Traveler(firstName, lastName, phoneCountryCode, phone, email, expediaEmailOptIn);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof Traveler)) {
            return false;
        }
        Traveler traveler = (Traveler) other;
        return Intrinsics.m123810e(this.firstName, traveler.firstName) && Intrinsics.m123810e(this.lastName, traveler.lastName) && Intrinsics.m123810e(this.phoneCountryCode, traveler.phoneCountryCode) && Intrinsics.m123810e(this.phone, traveler.phone) && Intrinsics.m123810e(this.email, traveler.email) && this.expediaEmailOptIn == traveler.expediaEmailOptIn;
    }

    @NotNull
    public final String getEmail() {
        return this.email;
    }

    public final boolean getExpediaEmailOptIn() {
        return this.expediaEmailOptIn;
    }

    @NotNull
    public final String getFirstName() {
        return this.firstName;
    }

    @NotNull
    public final String getLastName() {
        return this.lastName;
    }

    @NotNull
    public final String getPhone() {
        return this.phone;
    }

    @NotNull
    public final String getPhoneCountryCode() {
        return this.phoneCountryCode;
    }

    public int hashCode() {
        return (((((((((this.firstName.hashCode() * 31) + this.lastName.hashCode()) * 31) + this.phoneCountryCode.hashCode()) * 31) + this.phone.hashCode()) * 31) + this.email.hashCode()) * 31) + Boolean.hashCode(this.expediaEmailOptIn);
    }

    @NotNull
    public String toString() {
        return "Traveler(firstName=" + this.firstName + ", lastName=" + this.lastName + ", phoneCountryCode=" + this.phoneCountryCode + ", phone=" + this.phone + ", email=" + this.email + ", expediaEmailOptIn=" + this.expediaEmailOptIn + ")";
    }
}
