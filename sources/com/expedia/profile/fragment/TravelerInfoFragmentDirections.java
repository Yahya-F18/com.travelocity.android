package com.expedia.profile.fragment;

import android.os.Bundle;
import android.os.Parcelable;
import com.expedia.bookings.androidcommon.udsCommonActivity.UDSFullScreenDialogActivity;
import com.expedia.bookings.androidcommon.udsCommonActivity.UDSFullScreenDialogDisplayState;
import com.expedia.profile.C17494R;
import com.expediagroup.p150ui.platform.mojo.protocol.model.Condition;
import java.io.Serializable;
import kotlin.ActionOnlyNavDirections;
import kotlin.InterfaceC33754w;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: TravelerInfoFragmentDirections.kt */
@Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\b\b\u0007\u0018\u0000 \b2\u00020\u0001:\u0005\u0004\u0005\u0006\u0007\bB\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\t"}, m122960d2 = {"Lcom/expedia/profile/fragment/TravelerInfoFragmentDirections;", "", "<init>", "()V", "ActionTravelerInfoFragmentToTsa", "ActionTravelerInfoFragmentToFlightPref", "ActionTravelerInfoFragmentToPassport", "ActionTravelerInfoFragmentToFfm", "Companion", "profile_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes6.dex */
public final class TravelerInfoFragmentDirections {
    public static final int $stable = 0;

    /* renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    /* compiled from: TravelerInfoFragmentDirections.kt */
    @Metadata(m122959d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0082\b\u0018\u00002\u00020\u0001B\u001b\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\n\u0010\u000bJ$\u0010\f\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u0004HÆ\u0001¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000e\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u000e\u0010\tJ\u0010\u0010\u0010\u001a\u00020\u000fHÖ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u001a\u0010\u0015\u001a\u00020\u00142\b\u0010\u0013\u001a\u0004\u0018\u00010\u0012HÖ\u0003¢\u0006\u0004\b\u0015\u0010\u0016R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0017\u001a\u0004\b\u0018\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u0019\u001a\u0004\b\u001a\u0010\u000bR\u001a\u0010\u001b\u001a\u00020\u000f8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u001d\u0010\u0011R\u0014\u0010!\u001a\u00020\u001e8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u001f\u0010 ¨\u0006\""}, m122960d2 = {"Lcom/expedia/profile/fragment/TravelerInfoFragmentDirections$ActionTravelerInfoFragmentToFfm;", "Li7/w;", "", "COMPONENTEXTRA", "Lcom/expedia/bookings/androidcommon/udsCommonActivity/UDSFullScreenDialogDisplayState;", "DISPLAYSTATE", "<init>", "(Ljava/lang/String;Lcom/expedia/bookings/androidcommon/udsCommonActivity/UDSFullScreenDialogDisplayState;)V", "component1", "()Ljava/lang/String;", "component2", "()Lcom/expedia/bookings/androidcommon/udsCommonActivity/UDSFullScreenDialogDisplayState;", "copy", "(Ljava/lang/String;Lcom/expedia/bookings/androidcommon/udsCommonActivity/UDSFullScreenDialogDisplayState;)Lcom/expedia/profile/fragment/TravelerInfoFragmentDirections$ActionTravelerInfoFragmentToFfm;", "toString", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "getCOMPONENTEXTRA", "Lcom/expedia/bookings/androidcommon/udsCommonActivity/UDSFullScreenDialogDisplayState;", "getDISPLAYSTATE", "actionId", "I", "getActionId", "Landroid/os/Bundle;", "getArguments", "()Landroid/os/Bundle;", Condition.JSON_PROPERTY_ARGUMENTS, "profile_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final /* data */ class ActionTravelerInfoFragmentToFfm implements InterfaceC33754w {

        @NotNull
        private final String COMPONENTEXTRA;

        @NotNull
        private final UDSFullScreenDialogDisplayState DISPLAYSTATE;
        private final int actionId;

        /* JADX WARN: Multi-variable type inference failed */
        public ActionTravelerInfoFragmentToFfm() {
            this(null, 0 == true ? 1 : 0, 3, 0 == true ? 1 : 0);
        }

        public static /* synthetic */ ActionTravelerInfoFragmentToFfm copy$default(ActionTravelerInfoFragmentToFfm actionTravelerInfoFragmentToFfm, String str, UDSFullScreenDialogDisplayState uDSFullScreenDialogDisplayState, int i14, Object obj) {
            if ((i14 & 1) != 0) {
                str = actionTravelerInfoFragmentToFfm.COMPONENTEXTRA;
            }
            if ((i14 & 2) != 0) {
                uDSFullScreenDialogDisplayState = actionTravelerInfoFragmentToFfm.DISPLAYSTATE;
            }
            return actionTravelerInfoFragmentToFfm.copy(str, uDSFullScreenDialogDisplayState);
        }

        @NotNull
        /* renamed from: component1, reason: from getter */
        public final String getCOMPONENTEXTRA() {
            return this.COMPONENTEXTRA;
        }

        @NotNull
        /* renamed from: component2, reason: from getter */
        public final UDSFullScreenDialogDisplayState getDISPLAYSTATE() {
            return this.DISPLAYSTATE;
        }

        @NotNull
        public final ActionTravelerInfoFragmentToFfm copy(@NotNull String COMPONENTEXTRA, @NotNull UDSFullScreenDialogDisplayState DISPLAYSTATE) {
            Intrinsics.checkNotNullParameter(COMPONENTEXTRA, "COMPONENTEXTRA");
            Intrinsics.checkNotNullParameter(DISPLAYSTATE, "DISPLAYSTATE");
            return new ActionTravelerInfoFragmentToFfm(COMPONENTEXTRA, DISPLAYSTATE);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof ActionTravelerInfoFragmentToFfm)) {
                return false;
            }
            ActionTravelerInfoFragmentToFfm actionTravelerInfoFragmentToFfm = (ActionTravelerInfoFragmentToFfm) other;
            return Intrinsics.m123810e(this.COMPONENTEXTRA, actionTravelerInfoFragmentToFfm.COMPONENTEXTRA) && this.DISPLAYSTATE == actionTravelerInfoFragmentToFfm.DISPLAYSTATE;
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
            bundle.putString("COMPONENT_EXTRA", this.COMPONENTEXTRA);
            if (Parcelable.class.isAssignableFrom(UDSFullScreenDialogDisplayState.class)) {
                Object obj = this.DISPLAYSTATE;
                Intrinsics.m123813h(obj, "null cannot be cast to non-null type android.os.Parcelable");
                bundle.putParcelable(UDSFullScreenDialogActivity.DISPLAY_STATE, (Parcelable) obj);
                return bundle;
            }
            if (Serializable.class.isAssignableFrom(UDSFullScreenDialogDisplayState.class)) {
                UDSFullScreenDialogDisplayState uDSFullScreenDialogDisplayState = this.DISPLAYSTATE;
                Intrinsics.m123813h(uDSFullScreenDialogDisplayState, "null cannot be cast to non-null type java.io.Serializable");
                bundle.putSerializable(UDSFullScreenDialogActivity.DISPLAY_STATE, uDSFullScreenDialogDisplayState);
            }
            return bundle;
        }

        @NotNull
        public final String getCOMPONENTEXTRA() {
            return this.COMPONENTEXTRA;
        }

        @NotNull
        public final UDSFullScreenDialogDisplayState getDISPLAYSTATE() {
            return this.DISPLAYSTATE;
        }

        public int hashCode() {
            return (this.COMPONENTEXTRA.hashCode() * 31) + this.DISPLAYSTATE.hashCode();
        }

        @NotNull
        public String toString() {
            return "ActionTravelerInfoFragmentToFfm(COMPONENTEXTRA=" + this.COMPONENTEXTRA + ", DISPLAYSTATE=" + this.DISPLAYSTATE + ")";
        }

        public ActionTravelerInfoFragmentToFfm(@NotNull String COMPONENTEXTRA, @NotNull UDSFullScreenDialogDisplayState DISPLAYSTATE) {
            Intrinsics.checkNotNullParameter(COMPONENTEXTRA, "COMPONENTEXTRA");
            Intrinsics.checkNotNullParameter(DISPLAYSTATE, "DISPLAYSTATE");
            this.COMPONENTEXTRA = COMPONENTEXTRA;
            this.DISPLAYSTATE = DISPLAYSTATE;
            this.actionId = C17494R.id.action_travelerInfoFragment_to_ffm;
        }

        public /* synthetic */ ActionTravelerInfoFragmentToFfm(String str, UDSFullScreenDialogDisplayState uDSFullScreenDialogDisplayState, int i14, DefaultConstructorMarker defaultConstructorMarker) {
            this((i14 & 1) != 0 ? "FFM_ID" : str, (i14 & 2) != 0 ? UDSFullScreenDialogDisplayState.LIGHT_WITH_TOOLBAR : uDSFullScreenDialogDisplayState);
        }
    }

    /* compiled from: TravelerInfoFragmentDirections.kt */
    @Metadata(m122959d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0082\b\u0018\u00002\u00020\u0001B\u001b\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\n\u0010\u000bJ$\u0010\f\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u0004HÆ\u0001¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000e\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u000e\u0010\tJ\u0010\u0010\u0010\u001a\u00020\u000fHÖ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u001a\u0010\u0015\u001a\u00020\u00142\b\u0010\u0013\u001a\u0004\u0018\u00010\u0012HÖ\u0003¢\u0006\u0004\b\u0015\u0010\u0016R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0017\u001a\u0004\b\u0018\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u0019\u001a\u0004\b\u001a\u0010\u000bR\u001a\u0010\u001b\u001a\u00020\u000f8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u001d\u0010\u0011R\u0014\u0010!\u001a\u00020\u001e8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u001f\u0010 ¨\u0006\""}, m122960d2 = {"Lcom/expedia/profile/fragment/TravelerInfoFragmentDirections$ActionTravelerInfoFragmentToFlightPref;", "Li7/w;", "", "COMPONENTEXTRA", "Lcom/expedia/bookings/androidcommon/udsCommonActivity/UDSFullScreenDialogDisplayState;", "DISPLAYSTATE", "<init>", "(Ljava/lang/String;Lcom/expedia/bookings/androidcommon/udsCommonActivity/UDSFullScreenDialogDisplayState;)V", "component1", "()Ljava/lang/String;", "component2", "()Lcom/expedia/bookings/androidcommon/udsCommonActivity/UDSFullScreenDialogDisplayState;", "copy", "(Ljava/lang/String;Lcom/expedia/bookings/androidcommon/udsCommonActivity/UDSFullScreenDialogDisplayState;)Lcom/expedia/profile/fragment/TravelerInfoFragmentDirections$ActionTravelerInfoFragmentToFlightPref;", "toString", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "getCOMPONENTEXTRA", "Lcom/expedia/bookings/androidcommon/udsCommonActivity/UDSFullScreenDialogDisplayState;", "getDISPLAYSTATE", "actionId", "I", "getActionId", "Landroid/os/Bundle;", "getArguments", "()Landroid/os/Bundle;", Condition.JSON_PROPERTY_ARGUMENTS, "profile_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final /* data */ class ActionTravelerInfoFragmentToFlightPref implements InterfaceC33754w {

        @NotNull
        private final String COMPONENTEXTRA;

        @NotNull
        private final UDSFullScreenDialogDisplayState DISPLAYSTATE;
        private final int actionId;

        /* JADX WARN: Multi-variable type inference failed */
        public ActionTravelerInfoFragmentToFlightPref() {
            this(null, 0 == true ? 1 : 0, 3, 0 == true ? 1 : 0);
        }

        public static /* synthetic */ ActionTravelerInfoFragmentToFlightPref copy$default(ActionTravelerInfoFragmentToFlightPref actionTravelerInfoFragmentToFlightPref, String str, UDSFullScreenDialogDisplayState uDSFullScreenDialogDisplayState, int i14, Object obj) {
            if ((i14 & 1) != 0) {
                str = actionTravelerInfoFragmentToFlightPref.COMPONENTEXTRA;
            }
            if ((i14 & 2) != 0) {
                uDSFullScreenDialogDisplayState = actionTravelerInfoFragmentToFlightPref.DISPLAYSTATE;
            }
            return actionTravelerInfoFragmentToFlightPref.copy(str, uDSFullScreenDialogDisplayState);
        }

        @NotNull
        /* renamed from: component1, reason: from getter */
        public final String getCOMPONENTEXTRA() {
            return this.COMPONENTEXTRA;
        }

        @NotNull
        /* renamed from: component2, reason: from getter */
        public final UDSFullScreenDialogDisplayState getDISPLAYSTATE() {
            return this.DISPLAYSTATE;
        }

        @NotNull
        public final ActionTravelerInfoFragmentToFlightPref copy(@NotNull String COMPONENTEXTRA, @NotNull UDSFullScreenDialogDisplayState DISPLAYSTATE) {
            Intrinsics.checkNotNullParameter(COMPONENTEXTRA, "COMPONENTEXTRA");
            Intrinsics.checkNotNullParameter(DISPLAYSTATE, "DISPLAYSTATE");
            return new ActionTravelerInfoFragmentToFlightPref(COMPONENTEXTRA, DISPLAYSTATE);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof ActionTravelerInfoFragmentToFlightPref)) {
                return false;
            }
            ActionTravelerInfoFragmentToFlightPref actionTravelerInfoFragmentToFlightPref = (ActionTravelerInfoFragmentToFlightPref) other;
            return Intrinsics.m123810e(this.COMPONENTEXTRA, actionTravelerInfoFragmentToFlightPref.COMPONENTEXTRA) && this.DISPLAYSTATE == actionTravelerInfoFragmentToFlightPref.DISPLAYSTATE;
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
            bundle.putString("COMPONENT_EXTRA", this.COMPONENTEXTRA);
            if (Parcelable.class.isAssignableFrom(UDSFullScreenDialogDisplayState.class)) {
                Object obj = this.DISPLAYSTATE;
                Intrinsics.m123813h(obj, "null cannot be cast to non-null type android.os.Parcelable");
                bundle.putParcelable(UDSFullScreenDialogActivity.DISPLAY_STATE, (Parcelable) obj);
                return bundle;
            }
            if (Serializable.class.isAssignableFrom(UDSFullScreenDialogDisplayState.class)) {
                UDSFullScreenDialogDisplayState uDSFullScreenDialogDisplayState = this.DISPLAYSTATE;
                Intrinsics.m123813h(uDSFullScreenDialogDisplayState, "null cannot be cast to non-null type java.io.Serializable");
                bundle.putSerializable(UDSFullScreenDialogActivity.DISPLAY_STATE, uDSFullScreenDialogDisplayState);
            }
            return bundle;
        }

        @NotNull
        public final String getCOMPONENTEXTRA() {
            return this.COMPONENTEXTRA;
        }

        @NotNull
        public final UDSFullScreenDialogDisplayState getDISPLAYSTATE() {
            return this.DISPLAYSTATE;
        }

        public int hashCode() {
            return (this.COMPONENTEXTRA.hashCode() * 31) + this.DISPLAYSTATE.hashCode();
        }

        @NotNull
        public String toString() {
            return "ActionTravelerInfoFragmentToFlightPref(COMPONENTEXTRA=" + this.COMPONENTEXTRA + ", DISPLAYSTATE=" + this.DISPLAYSTATE + ")";
        }

        public ActionTravelerInfoFragmentToFlightPref(@NotNull String COMPONENTEXTRA, @NotNull UDSFullScreenDialogDisplayState DISPLAYSTATE) {
            Intrinsics.checkNotNullParameter(COMPONENTEXTRA, "COMPONENTEXTRA");
            Intrinsics.checkNotNullParameter(DISPLAYSTATE, "DISPLAYSTATE");
            this.COMPONENTEXTRA = COMPONENTEXTRA;
            this.DISPLAYSTATE = DISPLAYSTATE;
            this.actionId = C17494R.id.action_travelerInfoFragment_to_flightPref;
        }

        public /* synthetic */ ActionTravelerInfoFragmentToFlightPref(String str, UDSFullScreenDialogDisplayState uDSFullScreenDialogDisplayState, int i14, DefaultConstructorMarker defaultConstructorMarker) {
            this((i14 & 1) != 0 ? "FLIGHT_PREFERENCES_ID" : str, (i14 & 2) != 0 ? UDSFullScreenDialogDisplayState.LIGHT_WITH_TOOLBAR : uDSFullScreenDialogDisplayState);
        }
    }

    /* compiled from: TravelerInfoFragmentDirections.kt */
    @Metadata(m122959d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0082\b\u0018\u00002\u00020\u0001B\u001b\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\n\u0010\u000bJ$\u0010\f\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u0004HÆ\u0001¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000e\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u000e\u0010\tJ\u0010\u0010\u0010\u001a\u00020\u000fHÖ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u001a\u0010\u0015\u001a\u00020\u00142\b\u0010\u0013\u001a\u0004\u0018\u00010\u0012HÖ\u0003¢\u0006\u0004\b\u0015\u0010\u0016R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0017\u001a\u0004\b\u0018\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u0019\u001a\u0004\b\u001a\u0010\u000bR\u001a\u0010\u001b\u001a\u00020\u000f8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u001d\u0010\u0011R\u0014\u0010!\u001a\u00020\u001e8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u001f\u0010 ¨\u0006\""}, m122960d2 = {"Lcom/expedia/profile/fragment/TravelerInfoFragmentDirections$ActionTravelerInfoFragmentToPassport;", "Li7/w;", "", "COMPONENTEXTRA", "Lcom/expedia/bookings/androidcommon/udsCommonActivity/UDSFullScreenDialogDisplayState;", "DISPLAYSTATE", "<init>", "(Ljava/lang/String;Lcom/expedia/bookings/androidcommon/udsCommonActivity/UDSFullScreenDialogDisplayState;)V", "component1", "()Ljava/lang/String;", "component2", "()Lcom/expedia/bookings/androidcommon/udsCommonActivity/UDSFullScreenDialogDisplayState;", "copy", "(Ljava/lang/String;Lcom/expedia/bookings/androidcommon/udsCommonActivity/UDSFullScreenDialogDisplayState;)Lcom/expedia/profile/fragment/TravelerInfoFragmentDirections$ActionTravelerInfoFragmentToPassport;", "toString", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "getCOMPONENTEXTRA", "Lcom/expedia/bookings/androidcommon/udsCommonActivity/UDSFullScreenDialogDisplayState;", "getDISPLAYSTATE", "actionId", "I", "getActionId", "Landroid/os/Bundle;", "getArguments", "()Landroid/os/Bundle;", Condition.JSON_PROPERTY_ARGUMENTS, "profile_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final /* data */ class ActionTravelerInfoFragmentToPassport implements InterfaceC33754w {

        @NotNull
        private final String COMPONENTEXTRA;

        @NotNull
        private final UDSFullScreenDialogDisplayState DISPLAYSTATE;
        private final int actionId;

        /* JADX WARN: Multi-variable type inference failed */
        public ActionTravelerInfoFragmentToPassport() {
            this(null, 0 == true ? 1 : 0, 3, 0 == true ? 1 : 0);
        }

        public static /* synthetic */ ActionTravelerInfoFragmentToPassport copy$default(ActionTravelerInfoFragmentToPassport actionTravelerInfoFragmentToPassport, String str, UDSFullScreenDialogDisplayState uDSFullScreenDialogDisplayState, int i14, Object obj) {
            if ((i14 & 1) != 0) {
                str = actionTravelerInfoFragmentToPassport.COMPONENTEXTRA;
            }
            if ((i14 & 2) != 0) {
                uDSFullScreenDialogDisplayState = actionTravelerInfoFragmentToPassport.DISPLAYSTATE;
            }
            return actionTravelerInfoFragmentToPassport.copy(str, uDSFullScreenDialogDisplayState);
        }

        @NotNull
        /* renamed from: component1, reason: from getter */
        public final String getCOMPONENTEXTRA() {
            return this.COMPONENTEXTRA;
        }

        @NotNull
        /* renamed from: component2, reason: from getter */
        public final UDSFullScreenDialogDisplayState getDISPLAYSTATE() {
            return this.DISPLAYSTATE;
        }

        @NotNull
        public final ActionTravelerInfoFragmentToPassport copy(@NotNull String COMPONENTEXTRA, @NotNull UDSFullScreenDialogDisplayState DISPLAYSTATE) {
            Intrinsics.checkNotNullParameter(COMPONENTEXTRA, "COMPONENTEXTRA");
            Intrinsics.checkNotNullParameter(DISPLAYSTATE, "DISPLAYSTATE");
            return new ActionTravelerInfoFragmentToPassport(COMPONENTEXTRA, DISPLAYSTATE);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof ActionTravelerInfoFragmentToPassport)) {
                return false;
            }
            ActionTravelerInfoFragmentToPassport actionTravelerInfoFragmentToPassport = (ActionTravelerInfoFragmentToPassport) other;
            return Intrinsics.m123810e(this.COMPONENTEXTRA, actionTravelerInfoFragmentToPassport.COMPONENTEXTRA) && this.DISPLAYSTATE == actionTravelerInfoFragmentToPassport.DISPLAYSTATE;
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
            bundle.putString("COMPONENT_EXTRA", this.COMPONENTEXTRA);
            if (Parcelable.class.isAssignableFrom(UDSFullScreenDialogDisplayState.class)) {
                Object obj = this.DISPLAYSTATE;
                Intrinsics.m123813h(obj, "null cannot be cast to non-null type android.os.Parcelable");
                bundle.putParcelable(UDSFullScreenDialogActivity.DISPLAY_STATE, (Parcelable) obj);
                return bundle;
            }
            if (Serializable.class.isAssignableFrom(UDSFullScreenDialogDisplayState.class)) {
                UDSFullScreenDialogDisplayState uDSFullScreenDialogDisplayState = this.DISPLAYSTATE;
                Intrinsics.m123813h(uDSFullScreenDialogDisplayState, "null cannot be cast to non-null type java.io.Serializable");
                bundle.putSerializable(UDSFullScreenDialogActivity.DISPLAY_STATE, uDSFullScreenDialogDisplayState);
            }
            return bundle;
        }

        @NotNull
        public final String getCOMPONENTEXTRA() {
            return this.COMPONENTEXTRA;
        }

        @NotNull
        public final UDSFullScreenDialogDisplayState getDISPLAYSTATE() {
            return this.DISPLAYSTATE;
        }

        public int hashCode() {
            return (this.COMPONENTEXTRA.hashCode() * 31) + this.DISPLAYSTATE.hashCode();
        }

        @NotNull
        public String toString() {
            return "ActionTravelerInfoFragmentToPassport(COMPONENTEXTRA=" + this.COMPONENTEXTRA + ", DISPLAYSTATE=" + this.DISPLAYSTATE + ")";
        }

        public ActionTravelerInfoFragmentToPassport(@NotNull String COMPONENTEXTRA, @NotNull UDSFullScreenDialogDisplayState DISPLAYSTATE) {
            Intrinsics.checkNotNullParameter(COMPONENTEXTRA, "COMPONENTEXTRA");
            Intrinsics.checkNotNullParameter(DISPLAYSTATE, "DISPLAYSTATE");
            this.COMPONENTEXTRA = COMPONENTEXTRA;
            this.DISPLAYSTATE = DISPLAYSTATE;
            this.actionId = C17494R.id.action_travelerInfoFragment_to_passport;
        }

        public /* synthetic */ ActionTravelerInfoFragmentToPassport(String str, UDSFullScreenDialogDisplayState uDSFullScreenDialogDisplayState, int i14, DefaultConstructorMarker defaultConstructorMarker) {
            this((i14 & 1) != 0 ? "PASSPORT_ID" : str, (i14 & 2) != 0 ? UDSFullScreenDialogDisplayState.LIGHT_WITH_TOOLBAR : uDSFullScreenDialogDisplayState);
        }
    }

    /* compiled from: TravelerInfoFragmentDirections.kt */
    @Metadata(m122959d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0082\b\u0018\u00002\u00020\u0001B\u001b\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\n\u0010\u000bJ$\u0010\f\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u0004HÆ\u0001¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000e\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u000e\u0010\tJ\u0010\u0010\u0010\u001a\u00020\u000fHÖ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u001a\u0010\u0015\u001a\u00020\u00142\b\u0010\u0013\u001a\u0004\u0018\u00010\u0012HÖ\u0003¢\u0006\u0004\b\u0015\u0010\u0016R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0017\u001a\u0004\b\u0018\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u0019\u001a\u0004\b\u001a\u0010\u000bR\u001a\u0010\u001b\u001a\u00020\u000f8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u001d\u0010\u0011R\u0014\u0010!\u001a\u00020\u001e8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u001f\u0010 ¨\u0006\""}, m122960d2 = {"Lcom/expedia/profile/fragment/TravelerInfoFragmentDirections$ActionTravelerInfoFragmentToTsa;", "Li7/w;", "", "COMPONENTEXTRA", "Lcom/expedia/bookings/androidcommon/udsCommonActivity/UDSFullScreenDialogDisplayState;", "DISPLAYSTATE", "<init>", "(Ljava/lang/String;Lcom/expedia/bookings/androidcommon/udsCommonActivity/UDSFullScreenDialogDisplayState;)V", "component1", "()Ljava/lang/String;", "component2", "()Lcom/expedia/bookings/androidcommon/udsCommonActivity/UDSFullScreenDialogDisplayState;", "copy", "(Ljava/lang/String;Lcom/expedia/bookings/androidcommon/udsCommonActivity/UDSFullScreenDialogDisplayState;)Lcom/expedia/profile/fragment/TravelerInfoFragmentDirections$ActionTravelerInfoFragmentToTsa;", "toString", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "getCOMPONENTEXTRA", "Lcom/expedia/bookings/androidcommon/udsCommonActivity/UDSFullScreenDialogDisplayState;", "getDISPLAYSTATE", "actionId", "I", "getActionId", "Landroid/os/Bundle;", "getArguments", "()Landroid/os/Bundle;", Condition.JSON_PROPERTY_ARGUMENTS, "profile_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final /* data */ class ActionTravelerInfoFragmentToTsa implements InterfaceC33754w {

        @NotNull
        private final String COMPONENTEXTRA;

        @NotNull
        private final UDSFullScreenDialogDisplayState DISPLAYSTATE;
        private final int actionId;

        /* JADX WARN: Multi-variable type inference failed */
        public ActionTravelerInfoFragmentToTsa() {
            this(null, 0 == true ? 1 : 0, 3, 0 == true ? 1 : 0);
        }

        public static /* synthetic */ ActionTravelerInfoFragmentToTsa copy$default(ActionTravelerInfoFragmentToTsa actionTravelerInfoFragmentToTsa, String str, UDSFullScreenDialogDisplayState uDSFullScreenDialogDisplayState, int i14, Object obj) {
            if ((i14 & 1) != 0) {
                str = actionTravelerInfoFragmentToTsa.COMPONENTEXTRA;
            }
            if ((i14 & 2) != 0) {
                uDSFullScreenDialogDisplayState = actionTravelerInfoFragmentToTsa.DISPLAYSTATE;
            }
            return actionTravelerInfoFragmentToTsa.copy(str, uDSFullScreenDialogDisplayState);
        }

        @NotNull
        /* renamed from: component1, reason: from getter */
        public final String getCOMPONENTEXTRA() {
            return this.COMPONENTEXTRA;
        }

        @NotNull
        /* renamed from: component2, reason: from getter */
        public final UDSFullScreenDialogDisplayState getDISPLAYSTATE() {
            return this.DISPLAYSTATE;
        }

        @NotNull
        public final ActionTravelerInfoFragmentToTsa copy(@NotNull String COMPONENTEXTRA, @NotNull UDSFullScreenDialogDisplayState DISPLAYSTATE) {
            Intrinsics.checkNotNullParameter(COMPONENTEXTRA, "COMPONENTEXTRA");
            Intrinsics.checkNotNullParameter(DISPLAYSTATE, "DISPLAYSTATE");
            return new ActionTravelerInfoFragmentToTsa(COMPONENTEXTRA, DISPLAYSTATE);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof ActionTravelerInfoFragmentToTsa)) {
                return false;
            }
            ActionTravelerInfoFragmentToTsa actionTravelerInfoFragmentToTsa = (ActionTravelerInfoFragmentToTsa) other;
            return Intrinsics.m123810e(this.COMPONENTEXTRA, actionTravelerInfoFragmentToTsa.COMPONENTEXTRA) && this.DISPLAYSTATE == actionTravelerInfoFragmentToTsa.DISPLAYSTATE;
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
            bundle.putString("COMPONENT_EXTRA", this.COMPONENTEXTRA);
            if (Parcelable.class.isAssignableFrom(UDSFullScreenDialogDisplayState.class)) {
                Object obj = this.DISPLAYSTATE;
                Intrinsics.m123813h(obj, "null cannot be cast to non-null type android.os.Parcelable");
                bundle.putParcelable(UDSFullScreenDialogActivity.DISPLAY_STATE, (Parcelable) obj);
                return bundle;
            }
            if (Serializable.class.isAssignableFrom(UDSFullScreenDialogDisplayState.class)) {
                UDSFullScreenDialogDisplayState uDSFullScreenDialogDisplayState = this.DISPLAYSTATE;
                Intrinsics.m123813h(uDSFullScreenDialogDisplayState, "null cannot be cast to non-null type java.io.Serializable");
                bundle.putSerializable(UDSFullScreenDialogActivity.DISPLAY_STATE, uDSFullScreenDialogDisplayState);
            }
            return bundle;
        }

        @NotNull
        public final String getCOMPONENTEXTRA() {
            return this.COMPONENTEXTRA;
        }

        @NotNull
        public final UDSFullScreenDialogDisplayState getDISPLAYSTATE() {
            return this.DISPLAYSTATE;
        }

        public int hashCode() {
            return (this.COMPONENTEXTRA.hashCode() * 31) + this.DISPLAYSTATE.hashCode();
        }

        @NotNull
        public String toString() {
            return "ActionTravelerInfoFragmentToTsa(COMPONENTEXTRA=" + this.COMPONENTEXTRA + ", DISPLAYSTATE=" + this.DISPLAYSTATE + ")";
        }

        public ActionTravelerInfoFragmentToTsa(@NotNull String COMPONENTEXTRA, @NotNull UDSFullScreenDialogDisplayState DISPLAYSTATE) {
            Intrinsics.checkNotNullParameter(COMPONENTEXTRA, "COMPONENTEXTRA");
            Intrinsics.checkNotNullParameter(DISPLAYSTATE, "DISPLAYSTATE");
            this.COMPONENTEXTRA = COMPONENTEXTRA;
            this.DISPLAYSTATE = DISPLAYSTATE;
            this.actionId = C17494R.id.action_travelerInfoFragment_to_tsa;
        }

        public /* synthetic */ ActionTravelerInfoFragmentToTsa(String str, UDSFullScreenDialogDisplayState uDSFullScreenDialogDisplayState, int i14, DefaultConstructorMarker defaultConstructorMarker) {
            this((i14 & 1) != 0 ? "TSA_ID" : str, (i14 & 2) != 0 ? UDSFullScreenDialogDisplayState.LIGHT_WITH_TOOLBAR : uDSFullScreenDialogDisplayState);
        }
    }

    /* compiled from: TravelerInfoFragmentDirections.kt */
    @Metadata(m122959d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J!\u0010\t\u001a\u00020\b2\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\nJ!\u0010\u000b\u001a\u00020\b2\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\u000b\u0010\nJ!\u0010\f\u001a\u00020\b2\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\f\u0010\nJ!\u0010\r\u001a\u00020\b2\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\r\u0010\nJ\r\u0010\u000e\u001a\u00020\b¢\u0006\u0004\b\u000e\u0010\u000fJ\r\u0010\u0010\u001a\u00020\b¢\u0006\u0004\b\u0010\u0010\u000f¨\u0006\u0011"}, m122960d2 = {"Lcom/expedia/profile/fragment/TravelerInfoFragmentDirections$Companion;", "", "<init>", "()V", "", "COMPONENTEXTRA", "Lcom/expedia/bookings/androidcommon/udsCommonActivity/UDSFullScreenDialogDisplayState;", "DISPLAYSTATE", "Li7/w;", "actionTravelerInfoFragmentToTsa", "(Ljava/lang/String;Lcom/expedia/bookings/androidcommon/udsCommonActivity/UDSFullScreenDialogDisplayState;)Li7/w;", "actionTravelerInfoFragmentToFlightPref", "actionTravelerInfoFragmentToPassport", "actionTravelerInfoFragmentToFfm", "actionTravelerInfoFragmentToContactInfoEditFragment", "()Li7/w;", "actionTravelerInfoFragmentToBasicInfoEditFragment", "profile_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public static /* synthetic */ InterfaceC33754w actionTravelerInfoFragmentToFfm$default(Companion companion, String str, UDSFullScreenDialogDisplayState uDSFullScreenDialogDisplayState, int i14, Object obj) {
            if ((i14 & 1) != 0) {
                str = "FFM_ID";
            }
            if ((i14 & 2) != 0) {
                uDSFullScreenDialogDisplayState = UDSFullScreenDialogDisplayState.LIGHT_WITH_TOOLBAR;
            }
            return companion.actionTravelerInfoFragmentToFfm(str, uDSFullScreenDialogDisplayState);
        }

        public static /* synthetic */ InterfaceC33754w actionTravelerInfoFragmentToFlightPref$default(Companion companion, String str, UDSFullScreenDialogDisplayState uDSFullScreenDialogDisplayState, int i14, Object obj) {
            if ((i14 & 1) != 0) {
                str = "FLIGHT_PREFERENCES_ID";
            }
            if ((i14 & 2) != 0) {
                uDSFullScreenDialogDisplayState = UDSFullScreenDialogDisplayState.LIGHT_WITH_TOOLBAR;
            }
            return companion.actionTravelerInfoFragmentToFlightPref(str, uDSFullScreenDialogDisplayState);
        }

        public static /* synthetic */ InterfaceC33754w actionTravelerInfoFragmentToPassport$default(Companion companion, String str, UDSFullScreenDialogDisplayState uDSFullScreenDialogDisplayState, int i14, Object obj) {
            if ((i14 & 1) != 0) {
                str = "PASSPORT_ID";
            }
            if ((i14 & 2) != 0) {
                uDSFullScreenDialogDisplayState = UDSFullScreenDialogDisplayState.LIGHT_WITH_TOOLBAR;
            }
            return companion.actionTravelerInfoFragmentToPassport(str, uDSFullScreenDialogDisplayState);
        }

        public static /* synthetic */ InterfaceC33754w actionTravelerInfoFragmentToTsa$default(Companion companion, String str, UDSFullScreenDialogDisplayState uDSFullScreenDialogDisplayState, int i14, Object obj) {
            if ((i14 & 1) != 0) {
                str = "TSA_ID";
            }
            if ((i14 & 2) != 0) {
                uDSFullScreenDialogDisplayState = UDSFullScreenDialogDisplayState.LIGHT_WITH_TOOLBAR;
            }
            return companion.actionTravelerInfoFragmentToTsa(str, uDSFullScreenDialogDisplayState);
        }

        @NotNull
        public final InterfaceC33754w actionTravelerInfoFragmentToBasicInfoEditFragment() {
            return new ActionOnlyNavDirections(C17494R.id.action_travelerInfoFragment_to_basicInfoEditFragment);
        }

        @NotNull
        public final InterfaceC33754w actionTravelerInfoFragmentToContactInfoEditFragment() {
            return new ActionOnlyNavDirections(C17494R.id.action_travelerInfoFragment_to_contactInfoEditFragment);
        }

        @NotNull
        public final InterfaceC33754w actionTravelerInfoFragmentToFfm(@NotNull String COMPONENTEXTRA, @NotNull UDSFullScreenDialogDisplayState DISPLAYSTATE) {
            Intrinsics.checkNotNullParameter(COMPONENTEXTRA, "COMPONENTEXTRA");
            Intrinsics.checkNotNullParameter(DISPLAYSTATE, "DISPLAYSTATE");
            return new ActionTravelerInfoFragmentToFfm(COMPONENTEXTRA, DISPLAYSTATE);
        }

        @NotNull
        public final InterfaceC33754w actionTravelerInfoFragmentToFlightPref(@NotNull String COMPONENTEXTRA, @NotNull UDSFullScreenDialogDisplayState DISPLAYSTATE) {
            Intrinsics.checkNotNullParameter(COMPONENTEXTRA, "COMPONENTEXTRA");
            Intrinsics.checkNotNullParameter(DISPLAYSTATE, "DISPLAYSTATE");
            return new ActionTravelerInfoFragmentToFlightPref(COMPONENTEXTRA, DISPLAYSTATE);
        }

        @NotNull
        public final InterfaceC33754w actionTravelerInfoFragmentToPassport(@NotNull String COMPONENTEXTRA, @NotNull UDSFullScreenDialogDisplayState DISPLAYSTATE) {
            Intrinsics.checkNotNullParameter(COMPONENTEXTRA, "COMPONENTEXTRA");
            Intrinsics.checkNotNullParameter(DISPLAYSTATE, "DISPLAYSTATE");
            return new ActionTravelerInfoFragmentToPassport(COMPONENTEXTRA, DISPLAYSTATE);
        }

        @NotNull
        public final InterfaceC33754w actionTravelerInfoFragmentToTsa(@NotNull String COMPONENTEXTRA, @NotNull UDSFullScreenDialogDisplayState DISPLAYSTATE) {
            Intrinsics.checkNotNullParameter(COMPONENTEXTRA, "COMPONENTEXTRA");
            Intrinsics.checkNotNullParameter(DISPLAYSTATE, "DISPLAYSTATE");
            return new ActionTravelerInfoFragmentToTsa(COMPONENTEXTRA, DISPLAYSTATE);
        }

        private Companion() {
        }
    }

    private TravelerInfoFragmentDirections() {
    }
}
