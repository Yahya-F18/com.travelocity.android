package xo2;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys;
import ke.ClientSideAnalytics;
import kotlin.Metadata;
import l10.ClientSideImpressionEventAnalyticsFragment;
import org.jetbrains.annotations.NotNull;

/* compiled from: FallbackTravelersSelectorAnalytics.kt */
@Metadata(m122959d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u001c\b\u0001\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\t\u001a\u00020\u00048\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\bR\u001a\u0010\u000b\u001a\u00020\u00048\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0007\u0010\u0006\u001a\u0004\b\n\u0010\bR\u001a\u0010\u000e\u001a\u00020\u00048\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\f\u0010\u0006\u001a\u0004\b\r\u0010\bR\u001a\u0010\u0014\u001a\u00020\u000f8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013R\u001a\u0010\u0016\u001a\u00020\u00048\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0015\u0010\u0006\u001a\u0004\b\u0015\u0010\bR\u001a\u0010\u0018\u001a\u00020\u00048\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0017\u0010\u0006\u001a\u0004\b\u0010\u0010\bR\u001a\u0010\u001b\u001a\u00020\u00048\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0019\u0010\u0006\u001a\u0004\b\u001a\u0010\bR\u001a\u0010\u001d\u001a\u00020\u00048\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\r\u0010\u0006\u001a\u0004\b\u001c\u0010\bR\u001a\u0010\u001f\u001a\u00020\u00048\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\n\u0010\u0006\u001a\u0004\b\u001e\u0010\bR\u001a\u0010!\u001a\u00020\u00048\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0012\u0010\u0006\u001a\u0004\b \u0010\bR\u001a\u0010\"\u001a\u00020\u00048\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u001c\u0010\u0006\u001a\u0004\b\f\u0010\bR\u001a\u0010$\u001a\u00020\u00048\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u001a\u0010\u0006\u001a\u0004\b#\u0010\bR\u001a\u0010%\u001a\u00020\u00048\u0016X\u0096\u0004¢\u0006\f\n\u0004\b \u0010\u0006\u001a\u0004\b\u0019\u0010\bR\u001a\u0010&\u001a\u00020\u00048\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u001e\u0010\u0006\u001a\u0004\b\u0017\u0010\bR\u001a\u0010)\u001a\u00020\u00048\u0016X\u0096\u0004¢\u0006\f\n\u0004\b'\u0010\u0006\u001a\u0004\b(\u0010\bR\u001a\u0010*\u001a\u00020\u00048\u0016X\u0096\u0004¢\u0006\f\n\u0004\b(\u0010\u0006\u001a\u0004\b'\u0010\b¨\u0006+"}, m122960d2 = {"Lxo2/e;", "Lxo2/c;", "<init>", "()V", "Lke/l;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lke/l;", "b", "()Lke/l;", "actionFragment", "i", "doneButton", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "h", OTUXParamsKeys.OT_UX_CLOSE_BUTTON, "Ll10/c;", "d", "Ll10/c;", "j", "()Ll10/c;", "errorSummary", "e", "adultTravelerRemoved", PhoneLaunchActivity.TAG, "adultTravelerAdded", "g", "l", "infantInSeatRemoved", "k", "infantInSeatAdded", "n", "infantOnLapRemoved", "m", "infantOnLapAdded", "addRoom", "q", "removeRoom", "childRemoved", "childAdded", "o", "p", "petsSelected", "petsDeselected", "search-tools_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: xo2.e */
/* loaded from: classes2.dex */
public final class C83560e extends AbstractC83558c {

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final ClientSideAnalytics actionFragment;

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final ClientSideAnalytics doneButton;

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public final ClientSideAnalytics closeButton;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final ClientSideImpressionEventAnalyticsFragment errorSummary;

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public final ClientSideAnalytics adultTravelerRemoved;

    /* renamed from: f, reason: from kotlin metadata */
    @NotNull
    public final ClientSideAnalytics adultTravelerAdded;

    /* renamed from: g, reason: from kotlin metadata */
    @NotNull
    public final ClientSideAnalytics infantInSeatRemoved;

    /* renamed from: h, reason: from kotlin metadata */
    @NotNull
    public final ClientSideAnalytics infantInSeatAdded;

    /* renamed from: i, reason: from kotlin metadata */
    @NotNull
    public final ClientSideAnalytics infantOnLapRemoved;

    /* renamed from: j, reason: from kotlin metadata */
    @NotNull
    public final ClientSideAnalytics infantOnLapAdded;

    /* renamed from: k, reason: from kotlin metadata */
    @NotNull
    public final ClientSideAnalytics addRoom;

    /* renamed from: l, reason: from kotlin metadata */
    @NotNull
    public final ClientSideAnalytics removeRoom;

    /* renamed from: m, reason: from kotlin metadata */
    @NotNull
    public final ClientSideAnalytics childRemoved;

    /* renamed from: n, reason: from kotlin metadata */
    @NotNull
    public final ClientSideAnalytics childAdded;

    /* renamed from: o, reason: from kotlin metadata */
    @NotNull
    public final ClientSideAnalytics petsSelected;

    /* renamed from: p, reason: from kotlin metadata */
    @NotNull
    public final ClientSideAnalytics petsDeselected;

    public C83560e() {
        super(null);
        this.actionFragment = m263348a("Packages - Travelers Selection", "App.packages.travelers.selection");
        this.doneButton = m263348a("Travelers results updated", "App.Packages.Traveler.Done");
        this.closeButton = m263348a("Travelers results not updated", "App.Packages.Traveler.Close");
        this.errorSummary = new ClientSideImpressionEventAnalyticsFragment("error", "App.Packages.Traveler.Error.Summary.Displayed", "Error summary displayed");
        this.adultTravelerRemoved = m263348a("Packages - Step input decrease", "App.packages.step.input.decrease");
        this.adultTravelerAdded = m263348a("Packages - Step input increase", "App.packages.step.input.increase");
        this.infantInSeatRemoved = m263348a("Packages - Step input decrease", "App.packages.step.input.decrease");
        this.infantInSeatAdded = m263348a("Packages - Step input increase", "App.packages.step.input.increase");
        this.infantOnLapRemoved = m263348a("Packages - Step input decrease", "App.packages.step.input.decrease");
        this.infantOnLapAdded = m263348a("Packages - Step input increase", "App.packages.step.input.increase");
        this.addRoom = m263348a("Travelers add room", "App.Packages.Traveler.Add.Room");
        this.removeRoom = m263348a("Travelers remove room", "App.Packages.Traveler.Remove.Room");
        this.childRemoved = m263348a("Packages - Step input decrease", "App.packages.step.input.decrease");
        this.childAdded = m263348a("Packages - Step input increase", "App.packages.step.input.increase");
        this.petsSelected = m263348a("Pets selected", "App.Packages.Traveler.Pets.Selected");
        this.petsDeselected = m263348a("Pets deselected", "App.Packages.Traveler.Pets.Deselected");
    }

    @Override // xo2.AbstractC83558c
    @NotNull
    /* renamed from: b, reason: from getter */
    public ClientSideAnalytics getActionFragment() {
        return this.actionFragment;
    }

    @Override // xo2.AbstractC83558c
    @NotNull
    /* renamed from: c, reason: from getter */
    public ClientSideAnalytics getAddRoom() {
        return this.addRoom;
    }

    @Override // xo2.AbstractC83558c
    @NotNull
    /* renamed from: d, reason: from getter */
    public ClientSideAnalytics getAdultTravelerAdded() {
        return this.adultTravelerAdded;
    }

    @Override // xo2.AbstractC83558c
    @NotNull
    /* renamed from: e, reason: from getter */
    public ClientSideAnalytics getAdultTravelerRemoved() {
        return this.adultTravelerRemoved;
    }

    @Override // xo2.AbstractC83558c
    @NotNull
    /* renamed from: f, reason: from getter */
    public ClientSideAnalytics getChildAdded() {
        return this.childAdded;
    }

    @Override // xo2.AbstractC83558c
    @NotNull
    /* renamed from: g, reason: from getter */
    public ClientSideAnalytics getChildRemoved() {
        return this.childRemoved;
    }

    @Override // xo2.AbstractC83558c
    @NotNull
    /* renamed from: h, reason: from getter */
    public ClientSideAnalytics getCloseButton() {
        return this.closeButton;
    }

    @Override // xo2.AbstractC83558c
    @NotNull
    /* renamed from: i, reason: from getter */
    public ClientSideAnalytics getDoneButton() {
        return this.doneButton;
    }

    @Override // xo2.AbstractC83558c
    @NotNull
    /* renamed from: j, reason: from getter */
    public ClientSideImpressionEventAnalyticsFragment getErrorSummary() {
        return this.errorSummary;
    }

    @Override // xo2.AbstractC83558c
    @NotNull
    /* renamed from: k, reason: from getter */
    public ClientSideAnalytics getInfantInSeatAdded() {
        return this.infantInSeatAdded;
    }

    @Override // xo2.AbstractC83558c
    @NotNull
    /* renamed from: l, reason: from getter */
    public ClientSideAnalytics getInfantInSeatRemoved() {
        return this.infantInSeatRemoved;
    }

    @Override // xo2.AbstractC83558c
    @NotNull
    /* renamed from: m, reason: from getter */
    public ClientSideAnalytics getInfantOnLapAdded() {
        return this.infantOnLapAdded;
    }

    @Override // xo2.AbstractC83558c
    @NotNull
    /* renamed from: n, reason: from getter */
    public ClientSideAnalytics getInfantOnLapRemoved() {
        return this.infantOnLapRemoved;
    }

    @Override // xo2.AbstractC83558c
    @NotNull
    /* renamed from: o, reason: from getter */
    public ClientSideAnalytics getPetsDeselected() {
        return this.petsDeselected;
    }

    @Override // xo2.AbstractC83558c
    @NotNull
    /* renamed from: p, reason: from getter */
    public ClientSideAnalytics getPetsSelected() {
        return this.petsSelected;
    }

    @Override // xo2.AbstractC83558c
    @NotNull
    /* renamed from: q, reason: from getter */
    public ClientSideAnalytics getRemoveRoom() {
        return this.removeRoom;
    }
}
