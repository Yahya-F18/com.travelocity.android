package com.expedia.bookings.sdui;

import android.os.Bundle;
import androidx.view.C4135s0;
import kotlin.InterfaceC33734i;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: TripsHomeFragmentArgs.kt */
@Metadata(m122959d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\b\b\u0087\b\u0018\u0000 \u001f2\u00020\u0001:\u0001\u001fB\u001d\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\r\u0010\t\u001a\u00020\b¢\u0006\u0004\b\t\u0010\nJ\r\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\f\u0010\rJ\u0012\u0010\u000e\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0010\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\u0010\u0010\u0011J&\u0010\u0012\u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u0004HÆ\u0001¢\u0006\u0004\b\u0012\u0010\u0013J\u0010\u0010\u0014\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0014\u0010\u000fJ\u0010\u0010\u0016\u001a\u00020\u0015HÖ\u0001¢\u0006\u0004\b\u0016\u0010\u0017J\u001a\u0010\u001a\u001a\u00020\u00042\b\u0010\u0019\u001a\u0004\u0018\u00010\u0018HÖ\u0003¢\u0006\u0004\b\u001a\u0010\u001bR\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u001c\u001a\u0004\b\u001d\u0010\u000fR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u001e\u001a\u0004\b\u0005\u0010\u0011¨\u0006 "}, m122960d2 = {"Lcom/expedia/bookings/sdui/TripsHomeFragmentArgs;", "Li7/i;", "", "deepLinkStackJson", "", "isInModalActivity", "<init>", "(Ljava/lang/String;Z)V", "Landroid/os/Bundle;", "toBundle", "()Landroid/os/Bundle;", "Landroidx/lifecycle/s0;", "toSavedStateHandle", "()Landroidx/lifecycle/s0;", "component1", "()Ljava/lang/String;", "component2", "()Z", "copy", "(Ljava/lang/String;Z)Lcom/expedia/bookings/sdui/TripsHomeFragmentArgs;", "toString", "", "hashCode", "()I", "", "other", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "getDeepLinkStackJson", "Z", "Companion", "trips_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes3.dex */
public final /* data */ class TripsHomeFragmentArgs implements InterfaceC33734i {
    public static final int $stable = 0;

    /* renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);
    private final String deepLinkStackJson;
    private final boolean isInModalActivity;

    /* compiled from: TripsHomeFragmentArgs.kt */
    @Metadata(m122959d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\u000b\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\tH\u0007¢\u0006\u0004\b\u000b\u0010\f¨\u0006\r"}, m122960d2 = {"Lcom/expedia/bookings/sdui/TripsHomeFragmentArgs$Companion;", "", "<init>", "()V", "Landroid/os/Bundle;", "bundle", "Lcom/expedia/bookings/sdui/TripsHomeFragmentArgs;", "fromBundle", "(Landroid/os/Bundle;)Lcom/expedia/bookings/sdui/TripsHomeFragmentArgs;", "Landroidx/lifecycle/s0;", "savedStateHandle", "fromSavedStateHandle", "(Landroidx/lifecycle/s0;)Lcom/expedia/bookings/sdui/TripsHomeFragmentArgs;", "trips_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @JvmStatic
        @NotNull
        public final TripsHomeFragmentArgs fromBundle(@NotNull Bundle bundle) {
            Intrinsics.checkNotNullParameter(bundle, "bundle");
            bundle.setClassLoader(TripsHomeFragmentArgs.class.getClassLoader());
            return new TripsHomeFragmentArgs(bundle.containsKey("deepLinkStackJson") ? bundle.getString("deepLinkStackJson") : null, bundle.containsKey("isInModalActivity") ? bundle.getBoolean("isInModalActivity") : false);
        }

        @JvmStatic
        @NotNull
        public final TripsHomeFragmentArgs fromSavedStateHandle(@NotNull C4135s0 savedStateHandle) {
            Boolean bool;
            Intrinsics.checkNotNullParameter(savedStateHandle, "savedStateHandle");
            String str = savedStateHandle.m18772f("deepLinkStackJson") ? (String) savedStateHandle.m18773g("deepLinkStackJson") : null;
            if (savedStateHandle.m18772f("isInModalActivity")) {
                bool = (Boolean) savedStateHandle.m18773g("isInModalActivity");
                if (bool == null) {
                    throw new IllegalArgumentException("Argument \"isInModalActivity\" of type boolean does not support null values");
                }
            } else {
                bool = Boolean.FALSE;
            }
            return new TripsHomeFragmentArgs(str, bool.booleanValue());
        }

        private Companion() {
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public TripsHomeFragmentArgs() {
        this(null, false, 3, 0 == true ? 1 : 0);
    }

    public static /* synthetic */ TripsHomeFragmentArgs copy$default(TripsHomeFragmentArgs tripsHomeFragmentArgs, String str, boolean z14, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            str = tripsHomeFragmentArgs.deepLinkStackJson;
        }
        if ((i14 & 2) != 0) {
            z14 = tripsHomeFragmentArgs.isInModalActivity;
        }
        return tripsHomeFragmentArgs.copy(str, z14);
    }

    @JvmStatic
    @NotNull
    public static final TripsHomeFragmentArgs fromBundle(@NotNull Bundle bundle) {
        return INSTANCE.fromBundle(bundle);
    }

    @JvmStatic
    @NotNull
    public static final TripsHomeFragmentArgs fromSavedStateHandle(@NotNull C4135s0 c4135s0) {
        return INSTANCE.fromSavedStateHandle(c4135s0);
    }

    /* renamed from: component1, reason: from getter */
    public final String getDeepLinkStackJson() {
        return this.deepLinkStackJson;
    }

    /* renamed from: component2, reason: from getter */
    public final boolean getIsInModalActivity() {
        return this.isInModalActivity;
    }

    @NotNull
    public final TripsHomeFragmentArgs copy(String deepLinkStackJson, boolean isInModalActivity) {
        return new TripsHomeFragmentArgs(deepLinkStackJson, isInModalActivity);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof TripsHomeFragmentArgs)) {
            return false;
        }
        TripsHomeFragmentArgs tripsHomeFragmentArgs = (TripsHomeFragmentArgs) other;
        return Intrinsics.m123810e(this.deepLinkStackJson, tripsHomeFragmentArgs.deepLinkStackJson) && this.isInModalActivity == tripsHomeFragmentArgs.isInModalActivity;
    }

    public final String getDeepLinkStackJson() {
        return this.deepLinkStackJson;
    }

    public int hashCode() {
        String str = this.deepLinkStackJson;
        return ((str == null ? 0 : str.hashCode()) * 31) + Boolean.hashCode(this.isInModalActivity);
    }

    public final boolean isInModalActivity() {
        return this.isInModalActivity;
    }

    @NotNull
    public final Bundle toBundle() {
        Bundle bundle = new Bundle();
        bundle.putString("deepLinkStackJson", this.deepLinkStackJson);
        bundle.putBoolean("isInModalActivity", this.isInModalActivity);
        return bundle;
    }

    @NotNull
    public final C4135s0 toSavedStateHandle() {
        C4135s0 c4135s0 = new C4135s0();
        c4135s0.m18777l("deepLinkStackJson", this.deepLinkStackJson);
        c4135s0.m18777l("isInModalActivity", Boolean.valueOf(this.isInModalActivity));
        return c4135s0;
    }

    @NotNull
    public String toString() {
        return "TripsHomeFragmentArgs(deepLinkStackJson=" + this.deepLinkStackJson + ", isInModalActivity=" + this.isInModalActivity + ")";
    }

    public TripsHomeFragmentArgs(String str, boolean z14) {
        this.deepLinkStackJson = str;
        this.isInModalActivity = z14;
    }

    public /* synthetic */ TripsHomeFragmentArgs(String str, boolean z14, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        this((i14 & 1) != 0 ? null : str, (i14 & 2) != 0 ? false : z14);
    }
}
