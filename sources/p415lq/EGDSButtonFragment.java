package p415lq;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import ma.InterfaceC46486m0;
import org.jetbrains.annotations.NotNull;

/* compiled from: EGDSButtonFragment.kt */
@Metadata(m122959d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0011\b\u0086\b\u0018\u00002\u00020\u0001B-\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\t\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\f\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000f\u001a\u00020\u000eHÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u001a\u0010\u0014\u001a\u00020\u00132\b\u0010\u0012\u001a\u0004\u0018\u00010\u0011HÖ\u0003¢\u0006\u0004\b\u0014\u0010\u0015R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0016\u0010\rR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u001a\u0010\u001bR\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u001e\u0010\u001fR\u0019\u0010\t\u001a\u0004\u0018\u00010\b8\u0006¢\u0006\f\n\u0004\b \u0010!\u001a\u0004\b\"\u0010#¨\u0006$"}, m122960d2 = {"Llq/f0;", "Lma/m0;", "", "__typename", "Llq/j5;", "flightsDialogTriggerFragment", "Llq/q1;", "flightsActionButtonFragment", "Llq/u5;", "flightsExperienceActionButton", "<init>", "(Ljava/lang/String;Llq/j5;Llq/q1;Llq/u5;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "d", "Ljava/lang/String;", "e", "Llq/j5;", "b", "()Llq/j5;", PhoneLaunchActivity.TAG, "Llq/q1;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Llq/q1;", "g", "Llq/u5;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "()Llq/u5;", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: lq.f0, reason: from toString */
/* loaded from: classes14.dex */
public final /* data */ class EGDSButtonFragment implements InterfaceC46486m0 {

    /* renamed from: d, reason: from kotlin metadata and from toString */
    @NotNull
    public final String __typename;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    public final FlightsDialogTriggerFragment flightsDialogTriggerFragment;

    /* renamed from: f, reason: from kotlin metadata and from toString */
    public final FlightsActionButtonFragment flightsActionButtonFragment;

    /* renamed from: g, reason: from kotlin metadata and from toString */
    public final FlightsExperienceActionButton flightsExperienceActionButton;

    public EGDSButtonFragment(@NotNull String __typename, FlightsDialogTriggerFragment flightsDialogTriggerFragment, FlightsActionButtonFragment flightsActionButtonFragment, FlightsExperienceActionButton flightsExperienceActionButton) {
        Intrinsics.checkNotNullParameter(__typename, "__typename");
        this.__typename = __typename;
        this.flightsDialogTriggerFragment = flightsDialogTriggerFragment;
        this.flightsActionButtonFragment = flightsActionButtonFragment;
        this.flightsExperienceActionButton = flightsExperienceActionButton;
    }

    /* renamed from: a, reason: from getter */
    public final FlightsActionButtonFragment getFlightsActionButtonFragment() {
        return this.flightsActionButtonFragment;
    }

    /* renamed from: b, reason: from getter */
    public final FlightsDialogTriggerFragment getFlightsDialogTriggerFragment() {
        return this.flightsDialogTriggerFragment;
    }

    /* renamed from: c, reason: from getter */
    public final FlightsExperienceActionButton getFlightsExperienceActionButton() {
        return this.flightsExperienceActionButton;
    }

    @NotNull
    /* renamed from: d, reason: from getter */
    public final String get__typename() {
        return this.__typename;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof EGDSButtonFragment)) {
            return false;
        }
        EGDSButtonFragment eGDSButtonFragment = (EGDSButtonFragment) other;
        return Intrinsics.m123810e(this.__typename, eGDSButtonFragment.__typename) && Intrinsics.m123810e(this.flightsDialogTriggerFragment, eGDSButtonFragment.flightsDialogTriggerFragment) && Intrinsics.m123810e(this.flightsActionButtonFragment, eGDSButtonFragment.flightsActionButtonFragment) && Intrinsics.m123810e(this.flightsExperienceActionButton, eGDSButtonFragment.flightsExperienceActionButton);
    }

    public int hashCode() {
        int iHashCode = this.__typename.hashCode() * 31;
        FlightsDialogTriggerFragment flightsDialogTriggerFragment = this.flightsDialogTriggerFragment;
        int iHashCode2 = (iHashCode + (flightsDialogTriggerFragment == null ? 0 : flightsDialogTriggerFragment.hashCode())) * 31;
        FlightsActionButtonFragment flightsActionButtonFragment = this.flightsActionButtonFragment;
        int iHashCode3 = (iHashCode2 + (flightsActionButtonFragment == null ? 0 : flightsActionButtonFragment.hashCode())) * 31;
        FlightsExperienceActionButton flightsExperienceActionButton = this.flightsExperienceActionButton;
        return iHashCode3 + (flightsExperienceActionButton != null ? flightsExperienceActionButton.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "EGDSButtonFragment(__typename=" + this.__typename + ", flightsDialogTriggerFragment=" + this.flightsDialogTriggerFragment + ", flightsActionButtonFragment=" + this.flightsActionButtonFragment + ", flightsExperienceActionButton=" + this.flightsExperienceActionButton + ")";
    }
}
