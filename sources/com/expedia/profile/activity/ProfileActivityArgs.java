package com.expedia.profile.activity;

import android.os.Bundle;
import android.os.Parcelable;
import androidx.view.C4135s0;
import com.expedia.bookings.androidcommon.udsCommonActivity.UDSFullScreenDialogActivity;
import com.expedia.bookings.androidcommon.udsCommonActivity.UDSFullScreenDialogDisplayState;
import java.io.Serializable;
import kotlin.InterfaceC33734i;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: ProfileActivityArgs.kt */
@Metadata(m122959d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u0000 !2\u00020\u0001:\u0001!B\u0019\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\r\u0010\t\u001a\u00020\b¢\u0006\u0004\b\t\u0010\nJ\r\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000e\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0010\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\u0010\u0010\u0011J$\u0010\u0012\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u0004HÆ\u0001¢\u0006\u0004\b\u0012\u0010\u0013J\u0010\u0010\u0014\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0014\u0010\u000fJ\u0010\u0010\u0016\u001a\u00020\u0015HÖ\u0001¢\u0006\u0004\b\u0016\u0010\u0017J\u001a\u0010\u001b\u001a\u00020\u001a2\b\u0010\u0019\u001a\u0004\u0018\u00010\u0018HÖ\u0003¢\u0006\u0004\b\u001b\u0010\u001cR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u001d\u001a\u0004\b\u001e\u0010\u000fR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u001f\u001a\u0004\b \u0010\u0011¨\u0006\""}, m122960d2 = {"Lcom/expedia/profile/activity/ProfileActivityArgs;", "Li7/i;", "", "COMPONENTEXTRA", "Lcom/expedia/bookings/androidcommon/udsCommonActivity/UDSFullScreenDialogDisplayState;", "DISPLAYSTATE", "<init>", "(Ljava/lang/String;Lcom/expedia/bookings/androidcommon/udsCommonActivity/UDSFullScreenDialogDisplayState;)V", "Landroid/os/Bundle;", "toBundle", "()Landroid/os/Bundle;", "Landroidx/lifecycle/s0;", "toSavedStateHandle", "()Landroidx/lifecycle/s0;", "component1", "()Ljava/lang/String;", "component2", "()Lcom/expedia/bookings/androidcommon/udsCommonActivity/UDSFullScreenDialogDisplayState;", "copy", "(Ljava/lang/String;Lcom/expedia/bookings/androidcommon/udsCommonActivity/UDSFullScreenDialogDisplayState;)Lcom/expedia/profile/activity/ProfileActivityArgs;", "toString", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "getCOMPONENTEXTRA", "Lcom/expedia/bookings/androidcommon/udsCommonActivity/UDSFullScreenDialogDisplayState;", "getDISPLAYSTATE", "Companion", "profile_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes6.dex */
public final /* data */ class ProfileActivityArgs implements InterfaceC33734i {
    public static final int $stable = 0;

    /* renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    @NotNull
    private final String COMPONENTEXTRA;

    @NotNull
    private final UDSFullScreenDialogDisplayState DISPLAYSTATE;

    /* compiled from: ProfileActivityArgs.kt */
    @Metadata(m122959d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\u000b\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\tH\u0007¢\u0006\u0004\b\u000b\u0010\f¨\u0006\r"}, m122960d2 = {"Lcom/expedia/profile/activity/ProfileActivityArgs$Companion;", "", "<init>", "()V", "Landroid/os/Bundle;", "bundle", "Lcom/expedia/profile/activity/ProfileActivityArgs;", "fromBundle", "(Landroid/os/Bundle;)Lcom/expedia/profile/activity/ProfileActivityArgs;", "Landroidx/lifecycle/s0;", "savedStateHandle", "fromSavedStateHandle", "(Landroidx/lifecycle/s0;)Lcom/expedia/profile/activity/ProfileActivityArgs;", "profile_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @JvmStatic
        @NotNull
        public final ProfileActivityArgs fromBundle(@NotNull Bundle bundle) {
            UDSFullScreenDialogDisplayState uDSFullScreenDialogDisplayState;
            Intrinsics.checkNotNullParameter(bundle, "bundle");
            bundle.setClassLoader(ProfileActivityArgs.class.getClassLoader());
            if (!bundle.containsKey(UDSFullScreenDialogActivity.DISPLAY_STATE)) {
                uDSFullScreenDialogDisplayState = UDSFullScreenDialogDisplayState.LIGHT_WITH_TOOLBAR;
            } else {
                if (!Parcelable.class.isAssignableFrom(UDSFullScreenDialogDisplayState.class) && !Serializable.class.isAssignableFrom(UDSFullScreenDialogDisplayState.class)) {
                    throw new UnsupportedOperationException(UDSFullScreenDialogDisplayState.class.getName() + " must implement Parcelable or Serializable or must be an Enum.");
                }
                uDSFullScreenDialogDisplayState = (UDSFullScreenDialogDisplayState) bundle.get(UDSFullScreenDialogActivity.DISPLAY_STATE);
                if (uDSFullScreenDialogDisplayState == null) {
                    throw new IllegalArgumentException("Argument \"DISPLAY_STATE\" is marked as non-null but was passed a null value.");
                }
            }
            if (!bundle.containsKey("COMPONENT_EXTRA")) {
                throw new IllegalArgumentException("Required argument \"COMPONENT_EXTRA\" is missing and does not have an android:defaultValue");
            }
            String string = bundle.getString("COMPONENT_EXTRA");
            if (string != null) {
                return new ProfileActivityArgs(string, uDSFullScreenDialogDisplayState);
            }
            throw new IllegalArgumentException("Argument \"COMPONENT_EXTRA\" is marked as non-null but was passed a null value.");
        }

        @JvmStatic
        @NotNull
        public final ProfileActivityArgs fromSavedStateHandle(@NotNull C4135s0 savedStateHandle) {
            UDSFullScreenDialogDisplayState uDSFullScreenDialogDisplayState;
            Intrinsics.checkNotNullParameter(savedStateHandle, "savedStateHandle");
            if (!savedStateHandle.m18772f(UDSFullScreenDialogActivity.DISPLAY_STATE)) {
                uDSFullScreenDialogDisplayState = UDSFullScreenDialogDisplayState.LIGHT_WITH_TOOLBAR;
            } else {
                if (!Parcelable.class.isAssignableFrom(UDSFullScreenDialogDisplayState.class) && !Serializable.class.isAssignableFrom(UDSFullScreenDialogDisplayState.class)) {
                    throw new UnsupportedOperationException(UDSFullScreenDialogDisplayState.class.getName() + " must implement Parcelable or Serializable or must be an Enum.");
                }
                uDSFullScreenDialogDisplayState = (UDSFullScreenDialogDisplayState) savedStateHandle.m18773g(UDSFullScreenDialogActivity.DISPLAY_STATE);
                if (uDSFullScreenDialogDisplayState == null) {
                    throw new IllegalArgumentException("Argument \"DISPLAY_STATE\" is marked as non-null but was passed a null value");
                }
            }
            if (!savedStateHandle.m18772f("COMPONENT_EXTRA")) {
                throw new IllegalArgumentException("Required argument \"COMPONENT_EXTRA\" is missing and does not have an android:defaultValue");
            }
            String str = (String) savedStateHandle.m18773g("COMPONENT_EXTRA");
            if (str != null) {
                return new ProfileActivityArgs(str, uDSFullScreenDialogDisplayState);
            }
            throw new IllegalArgumentException("Argument \"COMPONENT_EXTRA\" is marked as non-null but was passed a null value");
        }

        private Companion() {
        }
    }

    public ProfileActivityArgs(@NotNull String COMPONENTEXTRA, @NotNull UDSFullScreenDialogDisplayState DISPLAYSTATE) {
        Intrinsics.checkNotNullParameter(COMPONENTEXTRA, "COMPONENTEXTRA");
        Intrinsics.checkNotNullParameter(DISPLAYSTATE, "DISPLAYSTATE");
        this.COMPONENTEXTRA = COMPONENTEXTRA;
        this.DISPLAYSTATE = DISPLAYSTATE;
    }

    public static /* synthetic */ ProfileActivityArgs copy$default(ProfileActivityArgs profileActivityArgs, String str, UDSFullScreenDialogDisplayState uDSFullScreenDialogDisplayState, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            str = profileActivityArgs.COMPONENTEXTRA;
        }
        if ((i14 & 2) != 0) {
            uDSFullScreenDialogDisplayState = profileActivityArgs.DISPLAYSTATE;
        }
        return profileActivityArgs.copy(str, uDSFullScreenDialogDisplayState);
    }

    @JvmStatic
    @NotNull
    public static final ProfileActivityArgs fromBundle(@NotNull Bundle bundle) {
        return INSTANCE.fromBundle(bundle);
    }

    @JvmStatic
    @NotNull
    public static final ProfileActivityArgs fromSavedStateHandle(@NotNull C4135s0 c4135s0) {
        return INSTANCE.fromSavedStateHandle(c4135s0);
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
    public final ProfileActivityArgs copy(@NotNull String COMPONENTEXTRA, @NotNull UDSFullScreenDialogDisplayState DISPLAYSTATE) {
        Intrinsics.checkNotNullParameter(COMPONENTEXTRA, "COMPONENTEXTRA");
        Intrinsics.checkNotNullParameter(DISPLAYSTATE, "DISPLAYSTATE");
        return new ProfileActivityArgs(COMPONENTEXTRA, DISPLAYSTATE);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ProfileActivityArgs)) {
            return false;
        }
        ProfileActivityArgs profileActivityArgs = (ProfileActivityArgs) other;
        return Intrinsics.m123810e(this.COMPONENTEXTRA, profileActivityArgs.COMPONENTEXTRA) && this.DISPLAYSTATE == profileActivityArgs.DISPLAYSTATE;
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
    public final Bundle toBundle() {
        Bundle bundle = new Bundle();
        if (Parcelable.class.isAssignableFrom(UDSFullScreenDialogDisplayState.class)) {
            Object obj = this.DISPLAYSTATE;
            Intrinsics.m123813h(obj, "null cannot be cast to non-null type android.os.Parcelable");
            bundle.putParcelable(UDSFullScreenDialogActivity.DISPLAY_STATE, (Parcelable) obj);
        } else if (Serializable.class.isAssignableFrom(UDSFullScreenDialogDisplayState.class)) {
            UDSFullScreenDialogDisplayState uDSFullScreenDialogDisplayState = this.DISPLAYSTATE;
            Intrinsics.m123813h(uDSFullScreenDialogDisplayState, "null cannot be cast to non-null type java.io.Serializable");
            bundle.putSerializable(UDSFullScreenDialogActivity.DISPLAY_STATE, uDSFullScreenDialogDisplayState);
        }
        bundle.putString("COMPONENT_EXTRA", this.COMPONENTEXTRA);
        return bundle;
    }

    @NotNull
    public final C4135s0 toSavedStateHandle() {
        C4135s0 c4135s0 = new C4135s0();
        if (Parcelable.class.isAssignableFrom(UDSFullScreenDialogDisplayState.class)) {
            Object obj = this.DISPLAYSTATE;
            Intrinsics.m123813h(obj, "null cannot be cast to non-null type android.os.Parcelable");
            c4135s0.m18777l(UDSFullScreenDialogActivity.DISPLAY_STATE, (Parcelable) obj);
        } else if (Serializable.class.isAssignableFrom(UDSFullScreenDialogDisplayState.class)) {
            UDSFullScreenDialogDisplayState uDSFullScreenDialogDisplayState = this.DISPLAYSTATE;
            Intrinsics.m123813h(uDSFullScreenDialogDisplayState, "null cannot be cast to non-null type java.io.Serializable");
            c4135s0.m18777l(UDSFullScreenDialogActivity.DISPLAY_STATE, uDSFullScreenDialogDisplayState);
        }
        c4135s0.m18777l("COMPONENT_EXTRA", this.COMPONENTEXTRA);
        return c4135s0;
    }

    @NotNull
    public String toString() {
        return "ProfileActivityArgs(COMPONENTEXTRA=" + this.COMPONENTEXTRA + ", DISPLAYSTATE=" + this.DISPLAYSTATE + ")";
    }

    public /* synthetic */ ProfileActivityArgs(String str, UDSFullScreenDialogDisplayState uDSFullScreenDialogDisplayState, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, (i14 & 2) != 0 ? UDSFullScreenDialogDisplayState.LIGHT_WITH_TOOLBAR : uDSFullScreenDialogDisplayState);
    }
}
