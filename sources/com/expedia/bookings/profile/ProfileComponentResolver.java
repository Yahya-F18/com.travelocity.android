package com.expedia.bookings.profile;

import android.content.Intent;
import android.os.Bundle;
import com.expedia.bookings.dagger.DeleteAccountComponent;
import com.expedia.bookings.dagger.FlightPreferencesComponent;
import com.expedia.bookings.dagger.PassportComponent;
import com.expedia.bookings.dagger.PersonalInfoComponent;
import com.expedia.bookings.dagger.ProfileComponent;
import com.expedia.bookings.dagger.ProfileFFMComponent;
import com.expedia.bookings.dagger.ProfileFragmentComponent;
import com.expedia.bookings.dagger.TSAComponent;
import com.expedia.bookingservicing.cancelBooking.flight.utils.CancelUrlParams;
import com.expedia.profile.fragment.ProfileFragmentType;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: ProfileComponentResolver.kt */
@Metadata(m122959d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B9\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\u000b\u0012\u0006\u0010\f\u001a\u00020\r¢\u0006\u0004\b\u000e\u0010\u000fJ\u000e\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u0013J \u0010\u0014\u001a\u00020\u00152\u0006\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0016\u001a\u00020\u00172\b\u0010\u0018\u001a\u0004\u0018\u00010\u0019R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\rX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u001a"}, m122960d2 = {"Lcom/expedia/bookings/profile/ProfileComponentResolver;", "", "personalInfoFactory", "Lcom/expedia/bookings/dagger/PersonalInfoComponent$Factory;", "tsaFactory", "Lcom/expedia/bookings/dagger/TSAComponent$Factory;", "flightPreferencesComponent", "Lcom/expedia/bookings/dagger/FlightPreferencesComponent$Factory;", "ffmComponent", "Lcom/expedia/bookings/dagger/ProfileFFMComponent$Factory;", "passportComponent", "Lcom/expedia/bookings/dagger/PassportComponent$Factory;", "deleteAccountComponent", "Lcom/expedia/bookings/dagger/DeleteAccountComponent$Factory;", "<init>", "(Lcom/expedia/bookings/dagger/PersonalInfoComponent$Factory;Lcom/expedia/bookings/dagger/TSAComponent$Factory;Lcom/expedia/bookings/dagger/FlightPreferencesComponent$Factory;Lcom/expedia/bookings/dagger/ProfileFFMComponent$Factory;Lcom/expedia/bookings/dagger/PassportComponent$Factory;Lcom/expedia/bookings/dagger/DeleteAccountComponent$Factory;)V", "resolve", "Lcom/expedia/bookings/dagger/ProfileComponent;", CancelUrlParams.intent, "Landroid/content/Intent;", "resolveForFragment", "Lcom/expedia/bookings/dagger/ProfileFragmentComponent;", "type", "Lcom/expedia/profile/fragment/ProfileFragmentType;", "args", "Landroid/os/Bundle;", "project_travelocityRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public final class ProfileComponentResolver {
    public static final int $stable = 0;

    @NotNull
    private final DeleteAccountComponent.Factory deleteAccountComponent;

    @NotNull
    private final ProfileFFMComponent.Factory ffmComponent;

    @NotNull
    private final FlightPreferencesComponent.Factory flightPreferencesComponent;

    @NotNull
    private final PassportComponent.Factory passportComponent;

    @NotNull
    private final PersonalInfoComponent.Factory personalInfoFactory;

    @NotNull
    private final TSAComponent.Factory tsaFactory;

    public ProfileComponentResolver(@NotNull PersonalInfoComponent.Factory personalInfoFactory, @NotNull TSAComponent.Factory tsaFactory, @NotNull FlightPreferencesComponent.Factory flightPreferencesComponent, @NotNull ProfileFFMComponent.Factory ffmComponent, @NotNull PassportComponent.Factory passportComponent, @NotNull DeleteAccountComponent.Factory deleteAccountComponent) {
        Intrinsics.checkNotNullParameter(personalInfoFactory, "personalInfoFactory");
        Intrinsics.checkNotNullParameter(tsaFactory, "tsaFactory");
        Intrinsics.checkNotNullParameter(flightPreferencesComponent, "flightPreferencesComponent");
        Intrinsics.checkNotNullParameter(ffmComponent, "ffmComponent");
        Intrinsics.checkNotNullParameter(passportComponent, "passportComponent");
        Intrinsics.checkNotNullParameter(deleteAccountComponent, "deleteAccountComponent");
        this.personalInfoFactory = personalInfoFactory;
        this.tsaFactory = tsaFactory;
        this.flightPreferencesComponent = flightPreferencesComponent;
        this.ffmComponent = ffmComponent;
        this.passportComponent = passportComponent;
        this.deleteAccountComponent = deleteAccountComponent;
    }

    @NotNull
    public final ProfileComponent resolve(@NotNull Intent intent) {
        Intrinsics.checkNotNullParameter(intent, "intent");
        String stringExtra = intent.getStringExtra("COMPONENT_EXTRA");
        if (Intrinsics.m123810e(stringExtra, ProfileIdentifier.TSA.getId())) {
            return this.tsaFactory.create();
        }
        if (Intrinsics.m123810e(stringExtra, ProfileIdentifier.PERSONAL_DETAILS.getId())) {
            return this.personalInfoFactory.create();
        }
        if (Intrinsics.m123810e(stringExtra, ProfileIdentifier.FLIGHT_PREFERENCES.getId())) {
            return this.flightPreferencesComponent.create();
        }
        throw new RuntimeException("No component identifier given!");
    }

    @NotNull
    public final ProfileFragmentComponent resolveForFragment(@NotNull Intent intent, @NotNull ProfileFragmentType type, Bundle args) {
        Intrinsics.checkNotNullParameter(intent, "intent");
        Intrinsics.checkNotNullParameter(type, "type");
        String stringExtra = intent.getStringExtra("COMPONENT_EXTRA");
        if (Intrinsics.m123810e(stringExtra, ProfileIdentifier.FFM.getId())) {
            return this.ffmComponent.create(type, args);
        }
        if (Intrinsics.m123810e(stringExtra, ProfileIdentifier.PASSPORT.getId())) {
            return this.passportComponent.create(type, args);
        }
        if (Intrinsics.m123810e(stringExtra, ProfileIdentifier.DELETE_ACCOUNT.getId())) {
            return this.deleteAccountComponent.create(type, args);
        }
        throw new RuntimeException("No component identifier given!");
    }
}
