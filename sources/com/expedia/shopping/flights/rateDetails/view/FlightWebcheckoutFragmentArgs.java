package com.expedia.shopping.flights.rateDetails.view;

import android.os.Bundle;
import androidx.view.C4135s0;
import kotlin.InterfaceC33734i;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: FlightWebcheckoutFragmentArgs.kt */
@Metadata(m122959d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0087\b\u0018\u0000 \u001e2\u00020\u0001:\u0001\u001eB\u001f\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\r\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\r\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\u000b\u0010\fJ\u0012\u0010\r\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\r\u0010\u000eJ\u0012\u0010\u000f\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u000f\u0010\u000eJ(\u0010\u0010\u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0002HÆ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0012\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0012\u0010\u000eJ\u0010\u0010\u0014\u001a\u00020\u0013HÖ\u0001¢\u0006\u0004\b\u0014\u0010\u0015J\u001a\u0010\u0019\u001a\u00020\u00182\b\u0010\u0017\u001a\u0004\u0018\u00010\u0016HÖ\u0003¢\u0006\u0004\b\u0019\u0010\u001aR\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u001b\u001a\u0004\b\u001c\u0010\u000eR\u0019\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0004\u0010\u001b\u001a\u0004\b\u001d\u0010\u000e¨\u0006\u001f"}, m122960d2 = {"Lcom/expedia/shopping/flights/rateDetails/view/FlightWebcheckoutFragmentArgs;", "Li7/i;", "", "url", "tripId", "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "Landroid/os/Bundle;", "toBundle", "()Landroid/os/Bundle;", "Landroidx/lifecycle/s0;", "toSavedStateHandle", "()Landroidx/lifecycle/s0;", "component1", "()Ljava/lang/String;", "component2", "copy", "(Ljava/lang/String;Ljava/lang/String;)Lcom/expedia/shopping/flights/rateDetails/view/FlightWebcheckoutFragmentArgs;", "toString", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "getUrl", "getTripId", "Companion", "project_travelocityRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes6.dex */
public final /* data */ class FlightWebcheckoutFragmentArgs implements InterfaceC33734i {
    public static final int $stable = 0;

    /* renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);
    private final String tripId;
    private final String url;

    /* compiled from: FlightWebcheckoutFragmentArgs.kt */
    @Metadata(m122959d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\u000b\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\tH\u0007¢\u0006\u0004\b\u000b\u0010\f¨\u0006\r"}, m122960d2 = {"Lcom/expedia/shopping/flights/rateDetails/view/FlightWebcheckoutFragmentArgs$Companion;", "", "<init>", "()V", "Landroid/os/Bundle;", "bundle", "Lcom/expedia/shopping/flights/rateDetails/view/FlightWebcheckoutFragmentArgs;", "fromBundle", "(Landroid/os/Bundle;)Lcom/expedia/shopping/flights/rateDetails/view/FlightWebcheckoutFragmentArgs;", "Landroidx/lifecycle/s0;", "savedStateHandle", "fromSavedStateHandle", "(Landroidx/lifecycle/s0;)Lcom/expedia/shopping/flights/rateDetails/view/FlightWebcheckoutFragmentArgs;", "project_travelocityRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @JvmStatic
        @NotNull
        public final FlightWebcheckoutFragmentArgs fromBundle(@NotNull Bundle bundle) {
            Intrinsics.checkNotNullParameter(bundle, "bundle");
            bundle.setClassLoader(FlightWebcheckoutFragmentArgs.class.getClassLoader());
            return new FlightWebcheckoutFragmentArgs(bundle.containsKey("url") ? bundle.getString("url") : "null", bundle.containsKey("tripId") ? bundle.getString("tripId") : "null");
        }

        @JvmStatic
        @NotNull
        public final FlightWebcheckoutFragmentArgs fromSavedStateHandle(@NotNull C4135s0 savedStateHandle) {
            Intrinsics.checkNotNullParameter(savedStateHandle, "savedStateHandle");
            return new FlightWebcheckoutFragmentArgs(savedStateHandle.m18772f("url") ? (String) savedStateHandle.m18773g("url") : "null", savedStateHandle.m18772f("tripId") ? (String) savedStateHandle.m18773g("tripId") : "null");
        }

        private Companion() {
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public FlightWebcheckoutFragmentArgs() {
        this(null, 0 == true ? 1 : 0, 3, 0 == true ? 1 : 0);
    }

    public static /* synthetic */ FlightWebcheckoutFragmentArgs copy$default(FlightWebcheckoutFragmentArgs flightWebcheckoutFragmentArgs, String str, String str2, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            str = flightWebcheckoutFragmentArgs.url;
        }
        if ((i14 & 2) != 0) {
            str2 = flightWebcheckoutFragmentArgs.tripId;
        }
        return flightWebcheckoutFragmentArgs.copy(str, str2);
    }

    @JvmStatic
    @NotNull
    public static final FlightWebcheckoutFragmentArgs fromBundle(@NotNull Bundle bundle) {
        return INSTANCE.fromBundle(bundle);
    }

    @JvmStatic
    @NotNull
    public static final FlightWebcheckoutFragmentArgs fromSavedStateHandle(@NotNull C4135s0 c4135s0) {
        return INSTANCE.fromSavedStateHandle(c4135s0);
    }

    /* renamed from: component1, reason: from getter */
    public final String getUrl() {
        return this.url;
    }

    /* renamed from: component2, reason: from getter */
    public final String getTripId() {
        return this.tripId;
    }

    @NotNull
    public final FlightWebcheckoutFragmentArgs copy(String url, String tripId) {
        return new FlightWebcheckoutFragmentArgs(url, tripId);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof FlightWebcheckoutFragmentArgs)) {
            return false;
        }
        FlightWebcheckoutFragmentArgs flightWebcheckoutFragmentArgs = (FlightWebcheckoutFragmentArgs) other;
        return Intrinsics.m123810e(this.url, flightWebcheckoutFragmentArgs.url) && Intrinsics.m123810e(this.tripId, flightWebcheckoutFragmentArgs.tripId);
    }

    public final String getTripId() {
        return this.tripId;
    }

    public final String getUrl() {
        return this.url;
    }

    public int hashCode() {
        String str = this.url;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.tripId;
        return iHashCode + (str2 != null ? str2.hashCode() : 0);
    }

    @NotNull
    public final Bundle toBundle() {
        Bundle bundle = new Bundle();
        bundle.putString("url", this.url);
        bundle.putString("tripId", this.tripId);
        return bundle;
    }

    @NotNull
    public final C4135s0 toSavedStateHandle() {
        C4135s0 c4135s0 = new C4135s0();
        c4135s0.m18777l("url", this.url);
        c4135s0.m18777l("tripId", this.tripId);
        return c4135s0;
    }

    @NotNull
    public String toString() {
        return "FlightWebcheckoutFragmentArgs(url=" + this.url + ", tripId=" + this.tripId + ")";
    }

    public FlightWebcheckoutFragmentArgs(String str, String str2) {
        this.url = str;
        this.tripId = str2;
    }

    public /* synthetic */ FlightWebcheckoutFragmentArgs(String str, String str2, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        this((i14 & 1) != 0 ? "null" : str, (i14 & 2) != 0 ? "null" : str2);
    }
}
