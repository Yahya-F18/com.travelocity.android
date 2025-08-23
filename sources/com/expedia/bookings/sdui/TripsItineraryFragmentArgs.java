package com.expedia.bookings.sdui;

import android.os.Bundle;
import androidx.view.C4135s0;
import kotlin.InterfaceC33734i;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: TripsItineraryFragmentArgs.kt */
@Metadata(m122959d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0087\b\u0018\u0000 \u001b2\u00020\u0001:\u0001\u001bB\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\r\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\u0007\u0010\bJ\r\u0010\n\u001a\u00020\t¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\f\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u0002HÆ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0010\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0010\u0010\rJ\u0010\u0010\u0012\u001a\u00020\u0011HÖ\u0001¢\u0006\u0004\b\u0012\u0010\u0013J\u001a\u0010\u0017\u001a\u00020\u00162\b\u0010\u0015\u001a\u0004\u0018\u00010\u0014HÖ\u0003¢\u0006\u0004\b\u0017\u0010\u0018R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0019\u001a\u0004\b\u001a\u0010\r¨\u0006\u001c"}, m122960d2 = {"Lcom/expedia/bookings/sdui/TripsItineraryFragmentArgs;", "Li7/i;", "", "actionJson", "<init>", "(Ljava/lang/String;)V", "Landroid/os/Bundle;", "toBundle", "()Landroid/os/Bundle;", "Landroidx/lifecycle/s0;", "toSavedStateHandle", "()Landroidx/lifecycle/s0;", "component1", "()Ljava/lang/String;", "copy", "(Ljava/lang/String;)Lcom/expedia/bookings/sdui/TripsItineraryFragmentArgs;", "toString", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "getActionJson", "Companion", "trips_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes3.dex */
public final /* data */ class TripsItineraryFragmentArgs implements InterfaceC33734i {
    public static final int $stable = 0;

    /* renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    @NotNull
    private final String actionJson;

    /* compiled from: TripsItineraryFragmentArgs.kt */
    @Metadata(m122959d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\u000b\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\tH\u0007¢\u0006\u0004\b\u000b\u0010\f¨\u0006\r"}, m122960d2 = {"Lcom/expedia/bookings/sdui/TripsItineraryFragmentArgs$Companion;", "", "<init>", "()V", "Landroid/os/Bundle;", "bundle", "Lcom/expedia/bookings/sdui/TripsItineraryFragmentArgs;", "fromBundle", "(Landroid/os/Bundle;)Lcom/expedia/bookings/sdui/TripsItineraryFragmentArgs;", "Landroidx/lifecycle/s0;", "savedStateHandle", "fromSavedStateHandle", "(Landroidx/lifecycle/s0;)Lcom/expedia/bookings/sdui/TripsItineraryFragmentArgs;", "trips_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @JvmStatic
        @NotNull
        public final TripsItineraryFragmentArgs fromBundle(@NotNull Bundle bundle) {
            Intrinsics.checkNotNullParameter(bundle, "bundle");
            bundle.setClassLoader(TripsItineraryFragmentArgs.class.getClassLoader());
            if (!bundle.containsKey("actionJson")) {
                throw new IllegalArgumentException("Required argument \"actionJson\" is missing and does not have an android:defaultValue");
            }
            String string = bundle.getString("actionJson");
            if (string != null) {
                return new TripsItineraryFragmentArgs(string);
            }
            throw new IllegalArgumentException("Argument \"actionJson\" is marked as non-null but was passed a null value.");
        }

        @JvmStatic
        @NotNull
        public final TripsItineraryFragmentArgs fromSavedStateHandle(@NotNull C4135s0 savedStateHandle) {
            Intrinsics.checkNotNullParameter(savedStateHandle, "savedStateHandle");
            if (!savedStateHandle.m18772f("actionJson")) {
                throw new IllegalArgumentException("Required argument \"actionJson\" is missing and does not have an android:defaultValue");
            }
            String str = (String) savedStateHandle.m18773g("actionJson");
            if (str != null) {
                return new TripsItineraryFragmentArgs(str);
            }
            throw new IllegalArgumentException("Argument \"actionJson\" is marked as non-null but was passed a null value");
        }

        private Companion() {
        }
    }

    public TripsItineraryFragmentArgs(@NotNull String actionJson) {
        Intrinsics.checkNotNullParameter(actionJson, "actionJson");
        this.actionJson = actionJson;
    }

    public static /* synthetic */ TripsItineraryFragmentArgs copy$default(TripsItineraryFragmentArgs tripsItineraryFragmentArgs, String str, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            str = tripsItineraryFragmentArgs.actionJson;
        }
        return tripsItineraryFragmentArgs.copy(str);
    }

    @JvmStatic
    @NotNull
    public static final TripsItineraryFragmentArgs fromBundle(@NotNull Bundle bundle) {
        return INSTANCE.fromBundle(bundle);
    }

    @JvmStatic
    @NotNull
    public static final TripsItineraryFragmentArgs fromSavedStateHandle(@NotNull C4135s0 c4135s0) {
        return INSTANCE.fromSavedStateHandle(c4135s0);
    }

    @NotNull
    /* renamed from: component1, reason: from getter */
    public final String getActionJson() {
        return this.actionJson;
    }

    @NotNull
    public final TripsItineraryFragmentArgs copy(@NotNull String actionJson) {
        Intrinsics.checkNotNullParameter(actionJson, "actionJson");
        return new TripsItineraryFragmentArgs(actionJson);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        return (other instanceof TripsItineraryFragmentArgs) && Intrinsics.m123810e(this.actionJson, ((TripsItineraryFragmentArgs) other).actionJson);
    }

    @NotNull
    public final String getActionJson() {
        return this.actionJson;
    }

    public int hashCode() {
        return this.actionJson.hashCode();
    }

    @NotNull
    public final Bundle toBundle() {
        Bundle bundle = new Bundle();
        bundle.putString("actionJson", this.actionJson);
        return bundle;
    }

    @NotNull
    public final C4135s0 toSavedStateHandle() {
        C4135s0 c4135s0 = new C4135s0();
        c4135s0.m18777l("actionJson", this.actionJson);
        return c4135s0;
    }

    @NotNull
    public String toString() {
        return "TripsItineraryFragmentArgs(actionJson=" + this.actionJson + ")";
    }
}
