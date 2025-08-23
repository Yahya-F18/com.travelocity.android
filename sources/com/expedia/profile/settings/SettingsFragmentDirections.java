package com.expedia.profile.settings;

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

/* compiled from: SettingsFragmentDirections.kt */
@Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0006\b\u0007\u0018\u0000 \u00062\u00020\u0001:\u0003\u0004\u0005\u0006B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0007"}, m122960d2 = {"Lcom/expedia/profile/settings/SettingsFragmentDirections;", "", "<init>", "()V", "ActionSettingsFragmentToDeleteAccountFragment", "ActionSettingsFragmentToGdprActivity", "Companion", "profile_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes6.dex */
public final class SettingsFragmentDirections {
    public static final int $stable = 0;

    /* renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    /* compiled from: SettingsFragmentDirections.kt */
    @Metadata(m122959d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0082\b\u0018\u00002\u00020\u0001B\u001b\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\n\u0010\u000bJ$\u0010\f\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u0004HÆ\u0001¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000e\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u000e\u0010\tJ\u0010\u0010\u0010\u001a\u00020\u000fHÖ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u001a\u0010\u0015\u001a\u00020\u00142\b\u0010\u0013\u001a\u0004\u0018\u00010\u0012HÖ\u0003¢\u0006\u0004\b\u0015\u0010\u0016R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0017\u001a\u0004\b\u0018\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u0019\u001a\u0004\b\u001a\u0010\u000bR\u001a\u0010\u001b\u001a\u00020\u000f8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u001d\u0010\u0011R\u0014\u0010!\u001a\u00020\u001e8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u001f\u0010 ¨\u0006\""}, m122960d2 = {"Lcom/expedia/profile/settings/SettingsFragmentDirections$ActionSettingsFragmentToDeleteAccountFragment;", "Li7/w;", "", "COMPONENTEXTRA", "Lcom/expedia/bookings/androidcommon/udsCommonActivity/UDSFullScreenDialogDisplayState;", "DISPLAYSTATE", "<init>", "(Ljava/lang/String;Lcom/expedia/bookings/androidcommon/udsCommonActivity/UDSFullScreenDialogDisplayState;)V", "component1", "()Ljava/lang/String;", "component2", "()Lcom/expedia/bookings/androidcommon/udsCommonActivity/UDSFullScreenDialogDisplayState;", "copy", "(Ljava/lang/String;Lcom/expedia/bookings/androidcommon/udsCommonActivity/UDSFullScreenDialogDisplayState;)Lcom/expedia/profile/settings/SettingsFragmentDirections$ActionSettingsFragmentToDeleteAccountFragment;", "toString", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "getCOMPONENTEXTRA", "Lcom/expedia/bookings/androidcommon/udsCommonActivity/UDSFullScreenDialogDisplayState;", "getDISPLAYSTATE", "actionId", "I", "getActionId", "Landroid/os/Bundle;", "getArguments", "()Landroid/os/Bundle;", Condition.JSON_PROPERTY_ARGUMENTS, "profile_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final /* data */ class ActionSettingsFragmentToDeleteAccountFragment implements InterfaceC33754w {

        @NotNull
        private final String COMPONENTEXTRA;

        @NotNull
        private final UDSFullScreenDialogDisplayState DISPLAYSTATE;
        private final int actionId;

        /* JADX WARN: Multi-variable type inference failed */
        public ActionSettingsFragmentToDeleteAccountFragment() {
            this(null, 0 == true ? 1 : 0, 3, 0 == true ? 1 : 0);
        }

        public static /* synthetic */ ActionSettingsFragmentToDeleteAccountFragment copy$default(ActionSettingsFragmentToDeleteAccountFragment actionSettingsFragmentToDeleteAccountFragment, String str, UDSFullScreenDialogDisplayState uDSFullScreenDialogDisplayState, int i14, Object obj) {
            if ((i14 & 1) != 0) {
                str = actionSettingsFragmentToDeleteAccountFragment.COMPONENTEXTRA;
            }
            if ((i14 & 2) != 0) {
                uDSFullScreenDialogDisplayState = actionSettingsFragmentToDeleteAccountFragment.DISPLAYSTATE;
            }
            return actionSettingsFragmentToDeleteAccountFragment.copy(str, uDSFullScreenDialogDisplayState);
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
        public final ActionSettingsFragmentToDeleteAccountFragment copy(@NotNull String COMPONENTEXTRA, @NotNull UDSFullScreenDialogDisplayState DISPLAYSTATE) {
            Intrinsics.checkNotNullParameter(COMPONENTEXTRA, "COMPONENTEXTRA");
            Intrinsics.checkNotNullParameter(DISPLAYSTATE, "DISPLAYSTATE");
            return new ActionSettingsFragmentToDeleteAccountFragment(COMPONENTEXTRA, DISPLAYSTATE);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof ActionSettingsFragmentToDeleteAccountFragment)) {
                return false;
            }
            ActionSettingsFragmentToDeleteAccountFragment actionSettingsFragmentToDeleteAccountFragment = (ActionSettingsFragmentToDeleteAccountFragment) other;
            return Intrinsics.m123810e(this.COMPONENTEXTRA, actionSettingsFragmentToDeleteAccountFragment.COMPONENTEXTRA) && this.DISPLAYSTATE == actionSettingsFragmentToDeleteAccountFragment.DISPLAYSTATE;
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
            return "ActionSettingsFragmentToDeleteAccountFragment(COMPONENTEXTRA=" + this.COMPONENTEXTRA + ", DISPLAYSTATE=" + this.DISPLAYSTATE + ")";
        }

        public ActionSettingsFragmentToDeleteAccountFragment(@NotNull String COMPONENTEXTRA, @NotNull UDSFullScreenDialogDisplayState DISPLAYSTATE) {
            Intrinsics.checkNotNullParameter(COMPONENTEXTRA, "COMPONENTEXTRA");
            Intrinsics.checkNotNullParameter(DISPLAYSTATE, "DISPLAYSTATE");
            this.COMPONENTEXTRA = COMPONENTEXTRA;
            this.DISPLAYSTATE = DISPLAYSTATE;
            this.actionId = C17494R.id.action_settingsFragment_to_deleteAccountFragment;
        }

        public /* synthetic */ ActionSettingsFragmentToDeleteAccountFragment(String str, UDSFullScreenDialogDisplayState uDSFullScreenDialogDisplayState, int i14, DefaultConstructorMarker defaultConstructorMarker) {
            this((i14 & 1) != 0 ? "DELETE_ACCOUNT" : str, (i14 & 2) != 0 ? UDSFullScreenDialogDisplayState.LIGHT_WITH_TOOLBAR : uDSFullScreenDialogDisplayState);
        }
    }

    /* compiled from: SettingsFragmentDirections.kt */
    @Metadata(m122959d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\f\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0082\b\u0018\u00002\u00020\u0001B%\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0002¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\n\u0010\tJ\u0010\u0010\u000b\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u000b\u0010\tJ.\u0010\f\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0004\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u0002HÆ\u0001¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000e\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u000e\u0010\tJ\u0010\u0010\u0010\u001a\u00020\u000fHÖ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u001a\u0010\u0015\u001a\u00020\u00142\b\u0010\u0013\u001a\u0004\u0018\u00010\u0012HÖ\u0003¢\u0006\u0004\b\u0015\u0010\u0016R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0017\u001a\u0004\b\u0018\u0010\tR\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0004\u0010\u0017\u001a\u0004\b\u0019\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u0017\u001a\u0004\b\u001a\u0010\tR\u001a\u0010\u001b\u001a\u00020\u000f8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u001d\u0010\u0011R\u0014\u0010!\u001a\u00020\u001e8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u001f\u0010 ¨\u0006\""}, m122960d2 = {"Lcom/expedia/profile/settings/SettingsFragmentDirections$ActionSettingsFragmentToGdprActivity;", "Li7/w;", "", "SAVEBUTTONTEXT", "TRACKINGPREFIX", "TRACKINGLINKNAME", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "component1", "()Ljava/lang/String;", "component2", "component3", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Lcom/expedia/profile/settings/SettingsFragmentDirections$ActionSettingsFragmentToGdprActivity;", "toString", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "getSAVEBUTTONTEXT", "getTRACKINGPREFIX", "getTRACKINGLINKNAME", "actionId", "I", "getActionId", "Landroid/os/Bundle;", "getArguments", "()Landroid/os/Bundle;", Condition.JSON_PROPERTY_ARGUMENTS, "profile_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final /* data */ class ActionSettingsFragmentToGdprActivity implements InterfaceC33754w {

        @NotNull
        private final String SAVEBUTTONTEXT;

        @NotNull
        private final String TRACKINGLINKNAME;

        @NotNull
        private final String TRACKINGPREFIX;
        private final int actionId;

        public ActionSettingsFragmentToGdprActivity() {
            this(null, null, null, 7, null);
        }

        public static /* synthetic */ ActionSettingsFragmentToGdprActivity copy$default(ActionSettingsFragmentToGdprActivity actionSettingsFragmentToGdprActivity, String str, String str2, String str3, int i14, Object obj) {
            if ((i14 & 1) != 0) {
                str = actionSettingsFragmentToGdprActivity.SAVEBUTTONTEXT;
            }
            if ((i14 & 2) != 0) {
                str2 = actionSettingsFragmentToGdprActivity.TRACKINGPREFIX;
            }
            if ((i14 & 4) != 0) {
                str3 = actionSettingsFragmentToGdprActivity.TRACKINGLINKNAME;
            }
            return actionSettingsFragmentToGdprActivity.copy(str, str2, str3);
        }

        @NotNull
        /* renamed from: component1, reason: from getter */
        public final String getSAVEBUTTONTEXT() {
            return this.SAVEBUTTONTEXT;
        }

        @NotNull
        /* renamed from: component2, reason: from getter */
        public final String getTRACKINGPREFIX() {
            return this.TRACKINGPREFIX;
        }

        @NotNull
        /* renamed from: component3, reason: from getter */
        public final String getTRACKINGLINKNAME() {
            return this.TRACKINGLINKNAME;
        }

        @NotNull
        public final ActionSettingsFragmentToGdprActivity copy(@NotNull String SAVEBUTTONTEXT, @NotNull String TRACKINGPREFIX, @NotNull String TRACKINGLINKNAME) {
            Intrinsics.checkNotNullParameter(SAVEBUTTONTEXT, "SAVEBUTTONTEXT");
            Intrinsics.checkNotNullParameter(TRACKINGPREFIX, "TRACKINGPREFIX");
            Intrinsics.checkNotNullParameter(TRACKINGLINKNAME, "TRACKINGLINKNAME");
            return new ActionSettingsFragmentToGdprActivity(SAVEBUTTONTEXT, TRACKINGPREFIX, TRACKINGLINKNAME);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof ActionSettingsFragmentToGdprActivity)) {
                return false;
            }
            ActionSettingsFragmentToGdprActivity actionSettingsFragmentToGdprActivity = (ActionSettingsFragmentToGdprActivity) other;
            return Intrinsics.m123810e(this.SAVEBUTTONTEXT, actionSettingsFragmentToGdprActivity.SAVEBUTTONTEXT) && Intrinsics.m123810e(this.TRACKINGPREFIX, actionSettingsFragmentToGdprActivity.TRACKINGPREFIX) && Intrinsics.m123810e(this.TRACKINGLINKNAME, actionSettingsFragmentToGdprActivity.TRACKINGLINKNAME);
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
            bundle.putString("SAVE_BUTTON_TEXT", this.SAVEBUTTONTEXT);
            bundle.putString("TRACKING_PREFIX", this.TRACKINGPREFIX);
            bundle.putString("TRACKING_LINK_NAME", this.TRACKINGLINKNAME);
            return bundle;
        }

        @NotNull
        public final String getSAVEBUTTONTEXT() {
            return this.SAVEBUTTONTEXT;
        }

        @NotNull
        public final String getTRACKINGLINKNAME() {
            return this.TRACKINGLINKNAME;
        }

        @NotNull
        public final String getTRACKINGPREFIX() {
            return this.TRACKINGPREFIX;
        }

        public int hashCode() {
            return (((this.SAVEBUTTONTEXT.hashCode() * 31) + this.TRACKINGPREFIX.hashCode()) * 31) + this.TRACKINGLINKNAME.hashCode();
        }

        @NotNull
        public String toString() {
            return "ActionSettingsFragmentToGdprActivity(SAVEBUTTONTEXT=" + this.SAVEBUTTONTEXT + ", TRACKINGPREFIX=" + this.TRACKINGPREFIX + ", TRACKINGLINKNAME=" + this.TRACKINGLINKNAME + ")";
        }

        public ActionSettingsFragmentToGdprActivity(@NotNull String SAVEBUTTONTEXT, @NotNull String TRACKINGPREFIX, @NotNull String TRACKINGLINKNAME) {
            Intrinsics.checkNotNullParameter(SAVEBUTTONTEXT, "SAVEBUTTONTEXT");
            Intrinsics.checkNotNullParameter(TRACKINGPREFIX, "TRACKINGPREFIX");
            Intrinsics.checkNotNullParameter(TRACKINGLINKNAME, "TRACKINGLINKNAME");
            this.SAVEBUTTONTEXT = SAVEBUTTONTEXT;
            this.TRACKINGPREFIX = TRACKINGPREFIX;
            this.TRACKINGLINKNAME = TRACKINGLINKNAME;
            this.actionId = C17494R.id.action_settingsFragment_to_GdprActivity;
        }

        public /* synthetic */ ActionSettingsFragmentToGdprActivity(String str, String str2, String str3, int i14, DefaultConstructorMarker defaultConstructorMarker) {
            this((i14 & 1) != 0 ? "Save" : str, (i14 & 2) != 0 ? "Account" : str2, (i14 & 4) != 0 ? "Accounts" : str3);
        }
    }

    /* compiled from: SettingsFragmentDirections.kt */
    @Metadata(m122959d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000b\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J!\u0010\t\u001a\u00020\b2\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\nJ\r\u0010\u000b\u001a\u00020\b¢\u0006\u0004\b\u000b\u0010\fJ\r\u0010\r\u001a\u00020\b¢\u0006\u0004\b\r\u0010\fJ+\u0010\u0011\u001a\u00020\b2\b\b\u0002\u0010\u000e\u001a\u00020\u00042\b\b\u0002\u0010\u000f\u001a\u00020\u00042\b\b\u0002\u0010\u0010\u001a\u00020\u0004¢\u0006\u0004\b\u0011\u0010\u0012¨\u0006\u0013"}, m122960d2 = {"Lcom/expedia/profile/settings/SettingsFragmentDirections$Companion;", "", "<init>", "()V", "", "COMPONENTEXTRA", "Lcom/expedia/bookings/androidcommon/udsCommonActivity/UDSFullScreenDialogDisplayState;", "DISPLAYSTATE", "Li7/w;", "actionSettingsFragmentToDeleteAccountFragment", "(Ljava/lang/String;Lcom/expedia/bookings/androidcommon/udsCommonActivity/UDSFullScreenDialogDisplayState;)Li7/w;", "actionSettingsFragmentToOpenSourceWebViewActivity", "()Li7/w;", "actionSettingsFragmentToSignInActivity", "SAVEBUTTONTEXT", "TRACKINGPREFIX", "TRACKINGLINKNAME", "actionSettingsFragmentToGdprActivity", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Li7/w;", "profile_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public static /* synthetic */ InterfaceC33754w actionSettingsFragmentToDeleteAccountFragment$default(Companion companion, String str, UDSFullScreenDialogDisplayState uDSFullScreenDialogDisplayState, int i14, Object obj) {
            if ((i14 & 1) != 0) {
                str = "DELETE_ACCOUNT";
            }
            if ((i14 & 2) != 0) {
                uDSFullScreenDialogDisplayState = UDSFullScreenDialogDisplayState.LIGHT_WITH_TOOLBAR;
            }
            return companion.actionSettingsFragmentToDeleteAccountFragment(str, uDSFullScreenDialogDisplayState);
        }

        public static /* synthetic */ InterfaceC33754w actionSettingsFragmentToGdprActivity$default(Companion companion, String str, String str2, String str3, int i14, Object obj) {
            if ((i14 & 1) != 0) {
                str = "Save";
            }
            if ((i14 & 2) != 0) {
                str2 = "Account";
            }
            if ((i14 & 4) != 0) {
                str3 = "Accounts";
            }
            return companion.actionSettingsFragmentToGdprActivity(str, str2, str3);
        }

        @NotNull
        public final InterfaceC33754w actionSettingsFragmentToDeleteAccountFragment(@NotNull String COMPONENTEXTRA, @NotNull UDSFullScreenDialogDisplayState DISPLAYSTATE) {
            Intrinsics.checkNotNullParameter(COMPONENTEXTRA, "COMPONENTEXTRA");
            Intrinsics.checkNotNullParameter(DISPLAYSTATE, "DISPLAYSTATE");
            return new ActionSettingsFragmentToDeleteAccountFragment(COMPONENTEXTRA, DISPLAYSTATE);
        }

        @NotNull
        public final InterfaceC33754w actionSettingsFragmentToGdprActivity(@NotNull String SAVEBUTTONTEXT, @NotNull String TRACKINGPREFIX, @NotNull String TRACKINGLINKNAME) {
            Intrinsics.checkNotNullParameter(SAVEBUTTONTEXT, "SAVEBUTTONTEXT");
            Intrinsics.checkNotNullParameter(TRACKINGPREFIX, "TRACKINGPREFIX");
            Intrinsics.checkNotNullParameter(TRACKINGLINKNAME, "TRACKINGLINKNAME");
            return new ActionSettingsFragmentToGdprActivity(SAVEBUTTONTEXT, TRACKINGPREFIX, TRACKINGLINKNAME);
        }

        @NotNull
        public final InterfaceC33754w actionSettingsFragmentToOpenSourceWebViewActivity() {
            return new ActionOnlyNavDirections(C17494R.id.action_settingsFragment_to_openSourceWebViewActivity);
        }

        @NotNull
        public final InterfaceC33754w actionSettingsFragmentToSignInActivity() {
            return new ActionOnlyNavDirections(C17494R.id.action_settingsFragment_to_signInActivity);
        }

        private Companion() {
        }
    }

    private SettingsFragmentDirections() {
    }
}
