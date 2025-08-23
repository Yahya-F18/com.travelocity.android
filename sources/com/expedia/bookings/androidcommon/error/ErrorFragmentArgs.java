package com.expedia.bookings.androidcommon.error;

import android.os.Bundle;
import androidx.view.C4135s0;
import com.expedia.packages.data.PackagesConstants;
import kotlin.InterfaceC33734i;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: ErrorFragmentArgs.kt */
@Metadata(m122959d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u0006\b\u0087\b\u0018\u0000 \u001b2\u00020\u0001:\u0001\u001bB\u0011\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\r\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\u0007\u0010\bJ\r\u0010\n\u001a\u00020\t¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\f\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u0002HÆ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0011\u001a\u00020\u0010HÖ\u0001¢\u0006\u0004\b\u0011\u0010\u0012J\u0010\u0010\u0014\u001a\u00020\u0013HÖ\u0001¢\u0006\u0004\b\u0014\u0010\u0015J\u001a\u0010\u0018\u001a\u00020\u00022\b\u0010\u0017\u001a\u0004\u0018\u00010\u0016HÖ\u0003¢\u0006\u0004\b\u0018\u0010\u0019R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u001a\u001a\u0004\b\u0003\u0010\r¨\u0006\u001c"}, m122960d2 = {"Lcom/expedia/bookings/androidcommon/error/ErrorFragmentArgs;", "Li7/i;", "", PackagesConstants.IS_FLIGHTS_FLOATING_LOADER, "<init>", "(Z)V", "Landroid/os/Bundle;", "toBundle", "()Landroid/os/Bundle;", "Landroidx/lifecycle/s0;", "toSavedStateHandle", "()Landroidx/lifecycle/s0;", "component1", "()Z", "copy", "(Z)Lcom/expedia/bookings/androidcommon/error/ErrorFragmentArgs;", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "equals", "(Ljava/lang/Object;)Z", "Z", "Companion", "project_travelocityRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes3.dex */
public final /* data */ class ErrorFragmentArgs implements InterfaceC33734i {
    public static final int $stable = 0;

    /* renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);
    private final boolean isFlightsFloatingLoader;

    /* compiled from: ErrorFragmentArgs.kt */
    @Metadata(m122959d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\u000b\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\tH\u0007¢\u0006\u0004\b\u000b\u0010\f¨\u0006\r"}, m122960d2 = {"Lcom/expedia/bookings/androidcommon/error/ErrorFragmentArgs$Companion;", "", "<init>", "()V", "Landroid/os/Bundle;", "bundle", "Lcom/expedia/bookings/androidcommon/error/ErrorFragmentArgs;", "fromBundle", "(Landroid/os/Bundle;)Lcom/expedia/bookings/androidcommon/error/ErrorFragmentArgs;", "Landroidx/lifecycle/s0;", "savedStateHandle", "fromSavedStateHandle", "(Landroidx/lifecycle/s0;)Lcom/expedia/bookings/androidcommon/error/ErrorFragmentArgs;", "project_travelocityRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @JvmStatic
        @NotNull
        public final ErrorFragmentArgs fromBundle(@NotNull Bundle bundle) {
            Intrinsics.checkNotNullParameter(bundle, "bundle");
            bundle.setClassLoader(ErrorFragmentArgs.class.getClassLoader());
            return new ErrorFragmentArgs(bundle.containsKey(PackagesConstants.IS_FLIGHTS_FLOATING_LOADER) ? bundle.getBoolean(PackagesConstants.IS_FLIGHTS_FLOATING_LOADER) : false);
        }

        @JvmStatic
        @NotNull
        public final ErrorFragmentArgs fromSavedStateHandle(@NotNull C4135s0 savedStateHandle) {
            Boolean bool;
            Intrinsics.checkNotNullParameter(savedStateHandle, "savedStateHandle");
            if (savedStateHandle.m18772f(PackagesConstants.IS_FLIGHTS_FLOATING_LOADER)) {
                bool = (Boolean) savedStateHandle.m18773g(PackagesConstants.IS_FLIGHTS_FLOATING_LOADER);
                if (bool == null) {
                    throw new IllegalArgumentException("Argument \"isFlightsFloatingLoader\" of type boolean does not support null values");
                }
            } else {
                bool = Boolean.FALSE;
            }
            return new ErrorFragmentArgs(bool.booleanValue());
        }

        private Companion() {
        }
    }

    public ErrorFragmentArgs() {
        this(false, 1, null);
    }

    public static /* synthetic */ ErrorFragmentArgs copy$default(ErrorFragmentArgs errorFragmentArgs, boolean z14, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            z14 = errorFragmentArgs.isFlightsFloatingLoader;
        }
        return errorFragmentArgs.copy(z14);
    }

    @JvmStatic
    @NotNull
    public static final ErrorFragmentArgs fromBundle(@NotNull Bundle bundle) {
        return INSTANCE.fromBundle(bundle);
    }

    @JvmStatic
    @NotNull
    public static final ErrorFragmentArgs fromSavedStateHandle(@NotNull C4135s0 c4135s0) {
        return INSTANCE.fromSavedStateHandle(c4135s0);
    }

    /* renamed from: component1, reason: from getter */
    public final boolean getIsFlightsFloatingLoader() {
        return this.isFlightsFloatingLoader;
    }

    @NotNull
    public final ErrorFragmentArgs copy(boolean isFlightsFloatingLoader) {
        return new ErrorFragmentArgs(isFlightsFloatingLoader);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        return (other instanceof ErrorFragmentArgs) && this.isFlightsFloatingLoader == ((ErrorFragmentArgs) other).isFlightsFloatingLoader;
    }

    public int hashCode() {
        return Boolean.hashCode(this.isFlightsFloatingLoader);
    }

    public final boolean isFlightsFloatingLoader() {
        return this.isFlightsFloatingLoader;
    }

    @NotNull
    public final Bundle toBundle() {
        Bundle bundle = new Bundle();
        bundle.putBoolean(PackagesConstants.IS_FLIGHTS_FLOATING_LOADER, this.isFlightsFloatingLoader);
        return bundle;
    }

    @NotNull
    public final C4135s0 toSavedStateHandle() {
        C4135s0 c4135s0 = new C4135s0();
        c4135s0.m18777l(PackagesConstants.IS_FLIGHTS_FLOATING_LOADER, Boolean.valueOf(this.isFlightsFloatingLoader));
        return c4135s0;
    }

    @NotNull
    public String toString() {
        return "ErrorFragmentArgs(isFlightsFloatingLoader=" + this.isFlightsFloatingLoader + ")";
    }

    public ErrorFragmentArgs(boolean z14) {
        this.isFlightsFloatingLoader = z14;
    }

    public /* synthetic */ ErrorFragmentArgs(boolean z14, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        this((i14 & 1) != 0 ? false : z14);
    }
}
