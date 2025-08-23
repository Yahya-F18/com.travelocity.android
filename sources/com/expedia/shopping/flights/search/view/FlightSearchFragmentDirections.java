package com.expedia.shopping.flights.search.view;

import android.os.Bundle;
import com.expedia.bookings.C9869R;
import com.expediagroup.p150ui.platform.mojo.protocol.model.Condition;
import kotlin.ActionOnlyNavDirections;
import kotlin.InterfaceC33754w;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;

/* compiled from: FlightSearchFragmentDirections.kt */
@Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0005\b\u0007\u0018\u0000 \u00052\u00020\u0001:\u0002\u0004\u0005B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0006"}, m122960d2 = {"Lcom/expedia/shopping/flights/search/view/FlightSearchFragmentDirections;", "", "<init>", "()V", "ActionFlightSearchFragmentToSuggestionFragment", "Companion", "project_travelocityRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes6.dex */
public final class FlightSearchFragmentDirections {
    public static final int $stable = 0;

    /* renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    /* compiled from: FlightSearchFragmentDirections.kt */
    @Metadata(m122959d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0002\b\t\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0082\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\n\u0010\u000bJ$\u0010\f\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u0004HÆ\u0001¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000f\u001a\u00020\u000eHÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u0010\u0010\u0011\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u0011\u0010\u000bJ\u001a\u0010\u0014\u001a\u00020\u00022\b\u0010\u0013\u001a\u0004\u0018\u00010\u0012HÖ\u0003¢\u0006\u0004\b\u0014\u0010\u0015R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0016\u001a\u0004\b\u0003\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u0017\u001a\u0004\b\u0018\u0010\u000bR\u001a\u0010\u0019\u001a\u00020\u00048\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0019\u0010\u0017\u001a\u0004\b\u001a\u0010\u000bR\u0014\u0010\u001e\u001a\u00020\u001b8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u001c\u0010\u001d¨\u0006\u001f"}, m122960d2 = {"Lcom/expedia/shopping/flights/search/view/FlightSearchFragmentDirections$ActionFlightSearchFragmentToSuggestionFragment;", "Li7/w;", "", "isOrigin", "", "position", "<init>", "(ZI)V", "component1", "()Z", "component2", "()I", "copy", "(ZI)Lcom/expedia/shopping/flights/search/view/FlightSearchFragmentDirections$ActionFlightSearchFragmentToSuggestionFragment;", "", "toString", "()Ljava/lang/String;", "hashCode", "", "other", "equals", "(Ljava/lang/Object;)Z", "Z", "I", "getPosition", "actionId", "getActionId", "Landroid/os/Bundle;", "getArguments", "()Landroid/os/Bundle;", Condition.JSON_PROPERTY_ARGUMENTS, "project_travelocityRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final /* data */ class ActionFlightSearchFragmentToSuggestionFragment implements InterfaceC33754w {
        private final int actionId = C9869R.id.action_flightSearchFragment_to_suggestionFragment;
        private final boolean isOrigin;
        private final int position;

        public ActionFlightSearchFragmentToSuggestionFragment(boolean z14, int i14) {
            this.isOrigin = z14;
            this.position = i14;
        }

        public static /* synthetic */ ActionFlightSearchFragmentToSuggestionFragment copy$default(ActionFlightSearchFragmentToSuggestionFragment actionFlightSearchFragmentToSuggestionFragment, boolean z14, int i14, int i15, Object obj) {
            if ((i15 & 1) != 0) {
                z14 = actionFlightSearchFragmentToSuggestionFragment.isOrigin;
            }
            if ((i15 & 2) != 0) {
                i14 = actionFlightSearchFragmentToSuggestionFragment.position;
            }
            return actionFlightSearchFragmentToSuggestionFragment.copy(z14, i14);
        }

        /* renamed from: component1, reason: from getter */
        public final boolean getIsOrigin() {
            return this.isOrigin;
        }

        /* renamed from: component2, reason: from getter */
        public final int getPosition() {
            return this.position;
        }

        @NotNull
        public final ActionFlightSearchFragmentToSuggestionFragment copy(boolean isOrigin, int position) {
            return new ActionFlightSearchFragmentToSuggestionFragment(isOrigin, position);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof ActionFlightSearchFragmentToSuggestionFragment)) {
                return false;
            }
            ActionFlightSearchFragmentToSuggestionFragment actionFlightSearchFragmentToSuggestionFragment = (ActionFlightSearchFragmentToSuggestionFragment) other;
            return this.isOrigin == actionFlightSearchFragmentToSuggestionFragment.isOrigin && this.position == actionFlightSearchFragmentToSuggestionFragment.position;
        }

        @Override // kotlin.InterfaceC33754w
        public int getActionId() {
            return this.actionId;
        }

        @Override // kotlin.InterfaceC33754w
        @NotNull
        /* renamed from: getArguments */
        public Bundle getCom.expediagroup.ui.platform.mojo.protocol.model.Condition.JSON_PROPERTY_ARGUMENTS java.lang.String() {
            Bundle bundle = new Bundle();
            bundle.putBoolean("isOrigin", this.isOrigin);
            bundle.putInt("position", this.position);
            return bundle;
        }

        public final int getPosition() {
            return this.position;
        }

        public int hashCode() {
            return (Boolean.hashCode(this.isOrigin) * 31) + Integer.hashCode(this.position);
        }

        public final boolean isOrigin() {
            return this.isOrigin;
        }

        @NotNull
        public String toString() {
            return "ActionFlightSearchFragmentToSuggestionFragment(isOrigin=" + this.isOrigin + ", position=" + this.position + ")";
        }
    }

    /* compiled from: FlightSearchFragmentDirections.kt */
    @Metadata(m122959d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001d\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\nJ\r\u0010\u000b\u001a\u00020\b¢\u0006\u0004\b\u000b\u0010\fJ\r\u0010\r\u001a\u00020\b¢\u0006\u0004\b\r\u0010\fJ\r\u0010\u000e\u001a\u00020\b¢\u0006\u0004\b\u000e\u0010\fJ\r\u0010\u000f\u001a\u00020\b¢\u0006\u0004\b\u000f\u0010\f¨\u0006\u0010"}, m122960d2 = {"Lcom/expedia/shopping/flights/search/view/FlightSearchFragmentDirections$Companion;", "", "<init>", "()V", "", "isOrigin", "", "position", "Li7/w;", "actionFlightSearchFragmentToSuggestionFragment", "(ZI)Li7/w;", "actionFlightSearchFragmentToFlightsModuleNavigation", "()Li7/w;", "actionFlightSearchFragmentToFlightsModuleNavigationSkipUnderlayForm", "actionFlightSearchFragmentToFlightsRateDetailsFragment", "actionFlightSearchFragmentToFlightsRateDetailsStepperFragment", "project_travelocityRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final InterfaceC33754w actionFlightSearchFragmentToFlightsModuleNavigation() {
            return new ActionOnlyNavDirections(C9869R.id.action_flightSearchFragment_to_flights_module_navigation);
        }

        @NotNull
        /* renamed from: actionFlightSearchFragmentToFlightsModuleNavigationSkipUnderlayForm */
        public final InterfaceC33754w m45312xbeeea859() {
            return new ActionOnlyNavDirections(C9869R.id.f46944x74a7fae1);
        }

        @NotNull
        public final InterfaceC33754w actionFlightSearchFragmentToFlightsRateDetailsFragment() {
            return new ActionOnlyNavDirections(C9869R.id.action_flightSearchFragment_to_flights_rate_details_fragment);
        }

        @NotNull
        public final InterfaceC33754w actionFlightSearchFragmentToFlightsRateDetailsStepperFragment() {
            return new ActionOnlyNavDirections(C9869R.id.f46945x21d7e448);
        }

        @NotNull
        public final InterfaceC33754w actionFlightSearchFragmentToSuggestionFragment(boolean isOrigin, int position) {
            return new ActionFlightSearchFragmentToSuggestionFragment(isOrigin, position);
        }

        private Companion() {
        }
    }

    private FlightSearchFragmentDirections() {
    }
}
