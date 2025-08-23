package com.expedia.bookings.sdui.fullscreendialog;

import android.os.Bundle;
import androidx.view.C4135s0;
import com.p063eg.shareduicomponents.common.typeahead.TypeaheadConstants;
import kotlin.InterfaceC33734i;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: TripsFullScreenDialogFragmentArgs.kt */
@Metadata(m122959d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0087\b\u0018\u0000 \u001b2\u00020\u0001:\u0001\u001bB\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\r\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\u0007\u0010\bJ\r\u0010\n\u001a\u00020\t¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\f\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u0002HÆ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0010\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0010\u0010\rJ\u0010\u0010\u0012\u001a\u00020\u0011HÖ\u0001¢\u0006\u0004\b\u0012\u0010\u0013J\u001a\u0010\u0017\u001a\u00020\u00162\b\u0010\u0015\u001a\u0004\u0018\u00010\u0014HÖ\u0003¢\u0006\u0004\b\u0017\u0010\u0018R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0019\u001a\u0004\b\u001a\u0010\r¨\u0006\u001c"}, m122960d2 = {"Lcom/expedia/bookings/sdui/fullscreendialog/TripsFullScreenDialogFragmentArgs;", "Li7/i;", "", TypeaheadConstants.RESPONSE_FORMAT, "<init>", "(Ljava/lang/String;)V", "Landroid/os/Bundle;", "toBundle", "()Landroid/os/Bundle;", "Landroidx/lifecycle/s0;", "toSavedStateHandle", "()Landroidx/lifecycle/s0;", "component1", "()Ljava/lang/String;", "copy", "(Ljava/lang/String;)Lcom/expedia/bookings/sdui/fullscreendialog/TripsFullScreenDialogFragmentArgs;", "toString", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "getJson", "Companion", "trips_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes3.dex */
public final /* data */ class TripsFullScreenDialogFragmentArgs implements InterfaceC33734i {
    public static final int $stable = 0;

    /* renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    @NotNull
    private final String json;

    /* compiled from: TripsFullScreenDialogFragmentArgs.kt */
    @Metadata(m122959d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\u000b\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\tH\u0007¢\u0006\u0004\b\u000b\u0010\f¨\u0006\r"}, m122960d2 = {"Lcom/expedia/bookings/sdui/fullscreendialog/TripsFullScreenDialogFragmentArgs$Companion;", "", "<init>", "()V", "Landroid/os/Bundle;", "bundle", "Lcom/expedia/bookings/sdui/fullscreendialog/TripsFullScreenDialogFragmentArgs;", "fromBundle", "(Landroid/os/Bundle;)Lcom/expedia/bookings/sdui/fullscreendialog/TripsFullScreenDialogFragmentArgs;", "Landroidx/lifecycle/s0;", "savedStateHandle", "fromSavedStateHandle", "(Landroidx/lifecycle/s0;)Lcom/expedia/bookings/sdui/fullscreendialog/TripsFullScreenDialogFragmentArgs;", "trips_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @JvmStatic
        @NotNull
        public final TripsFullScreenDialogFragmentArgs fromBundle(@NotNull Bundle bundle) {
            Intrinsics.checkNotNullParameter(bundle, "bundle");
            bundle.setClassLoader(TripsFullScreenDialogFragmentArgs.class.getClassLoader());
            if (!bundle.containsKey(TypeaheadConstants.RESPONSE_FORMAT)) {
                throw new IllegalArgumentException("Required argument \"json\" is missing and does not have an android:defaultValue");
            }
            String string = bundle.getString(TypeaheadConstants.RESPONSE_FORMAT);
            if (string != null) {
                return new TripsFullScreenDialogFragmentArgs(string);
            }
            throw new IllegalArgumentException("Argument \"json\" is marked as non-null but was passed a null value.");
        }

        @JvmStatic
        @NotNull
        public final TripsFullScreenDialogFragmentArgs fromSavedStateHandle(@NotNull C4135s0 savedStateHandle) {
            Intrinsics.checkNotNullParameter(savedStateHandle, "savedStateHandle");
            if (!savedStateHandle.m18772f(TypeaheadConstants.RESPONSE_FORMAT)) {
                throw new IllegalArgumentException("Required argument \"json\" is missing and does not have an android:defaultValue");
            }
            String str = (String) savedStateHandle.m18773g(TypeaheadConstants.RESPONSE_FORMAT);
            if (str != null) {
                return new TripsFullScreenDialogFragmentArgs(str);
            }
            throw new IllegalArgumentException("Argument \"json\" is marked as non-null but was passed a null value");
        }

        private Companion() {
        }
    }

    public TripsFullScreenDialogFragmentArgs(@NotNull String json) {
        Intrinsics.checkNotNullParameter(json, "json");
        this.json = json;
    }

    public static /* synthetic */ TripsFullScreenDialogFragmentArgs copy$default(TripsFullScreenDialogFragmentArgs tripsFullScreenDialogFragmentArgs, String str, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            str = tripsFullScreenDialogFragmentArgs.json;
        }
        return tripsFullScreenDialogFragmentArgs.copy(str);
    }

    @JvmStatic
    @NotNull
    public static final TripsFullScreenDialogFragmentArgs fromBundle(@NotNull Bundle bundle) {
        return INSTANCE.fromBundle(bundle);
    }

    @JvmStatic
    @NotNull
    public static final TripsFullScreenDialogFragmentArgs fromSavedStateHandle(@NotNull C4135s0 c4135s0) {
        return INSTANCE.fromSavedStateHandle(c4135s0);
    }

    @NotNull
    /* renamed from: component1, reason: from getter */
    public final String getJson() {
        return this.json;
    }

    @NotNull
    public final TripsFullScreenDialogFragmentArgs copy(@NotNull String json) {
        Intrinsics.checkNotNullParameter(json, "json");
        return new TripsFullScreenDialogFragmentArgs(json);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        return (other instanceof TripsFullScreenDialogFragmentArgs) && Intrinsics.m123810e(this.json, ((TripsFullScreenDialogFragmentArgs) other).json);
    }

    @NotNull
    public final String getJson() {
        return this.json;
    }

    public int hashCode() {
        return this.json.hashCode();
    }

    @NotNull
    public final Bundle toBundle() {
        Bundle bundle = new Bundle();
        bundle.putString(TypeaheadConstants.RESPONSE_FORMAT, this.json);
        return bundle;
    }

    @NotNull
    public final C4135s0 toSavedStateHandle() {
        C4135s0 c4135s0 = new C4135s0();
        c4135s0.m18777l(TypeaheadConstants.RESPONSE_FORMAT, this.json);
        return c4135s0;
    }

    @NotNull
    public String toString() {
        return "TripsFullScreenDialogFragmentArgs(json=" + this.json + ")";
    }
}
