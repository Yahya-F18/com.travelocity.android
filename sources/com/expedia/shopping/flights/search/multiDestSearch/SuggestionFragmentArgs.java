package com.expedia.shopping.flights.search.multiDestSearch;

import android.os.Bundle;
import androidx.view.C4135s0;
import kotlin.InterfaceC33734i;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: SuggestionFragmentArgs.kt */
@Metadata(m122959d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0002\b\b\b\u0087\b\u0018\u0000 \u001f2\u00020\u0001:\u0001\u001fB\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\r\u0010\t\u001a\u00020\b¢\u0006\u0004\b\t\u0010\nJ\r\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000e\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0010\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\u0010\u0010\u0011J$\u0010\u0012\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u0004HÆ\u0001¢\u0006\u0004\b\u0012\u0010\u0013J\u0010\u0010\u0015\u001a\u00020\u0014HÖ\u0001¢\u0006\u0004\b\u0015\u0010\u0016J\u0010\u0010\u0017\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u0017\u0010\u0011J\u001a\u0010\u001a\u001a\u00020\u00022\b\u0010\u0019\u001a\u0004\u0018\u00010\u0018HÖ\u0003¢\u0006\u0004\b\u001a\u0010\u001bR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u001c\u001a\u0004\b\u0003\u0010\u000fR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u001d\u001a\u0004\b\u001e\u0010\u0011¨\u0006 "}, m122960d2 = {"Lcom/expedia/shopping/flights/search/multiDestSearch/SuggestionFragmentArgs;", "Li7/i;", "", "isOrigin", "", "position", "<init>", "(ZI)V", "Landroid/os/Bundle;", "toBundle", "()Landroid/os/Bundle;", "Landroidx/lifecycle/s0;", "toSavedStateHandle", "()Landroidx/lifecycle/s0;", "component1", "()Z", "component2", "()I", "copy", "(ZI)Lcom/expedia/shopping/flights/search/multiDestSearch/SuggestionFragmentArgs;", "", "toString", "()Ljava/lang/String;", "hashCode", "", "other", "equals", "(Ljava/lang/Object;)Z", "Z", "I", "getPosition", "Companion", "project_travelocityRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes6.dex */
public final /* data */ class SuggestionFragmentArgs implements InterfaceC33734i {
    public static final int $stable = 0;

    /* renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);
    private final boolean isOrigin;
    private final int position;

    /* compiled from: SuggestionFragmentArgs.kt */
    @Metadata(m122959d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\u000b\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\tH\u0007¢\u0006\u0004\b\u000b\u0010\f¨\u0006\r"}, m122960d2 = {"Lcom/expedia/shopping/flights/search/multiDestSearch/SuggestionFragmentArgs$Companion;", "", "<init>", "()V", "Landroid/os/Bundle;", "bundle", "Lcom/expedia/shopping/flights/search/multiDestSearch/SuggestionFragmentArgs;", "fromBundle", "(Landroid/os/Bundle;)Lcom/expedia/shopping/flights/search/multiDestSearch/SuggestionFragmentArgs;", "Landroidx/lifecycle/s0;", "savedStateHandle", "fromSavedStateHandle", "(Landroidx/lifecycle/s0;)Lcom/expedia/shopping/flights/search/multiDestSearch/SuggestionFragmentArgs;", "project_travelocityRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @JvmStatic
        @NotNull
        public final SuggestionFragmentArgs fromBundle(@NotNull Bundle bundle) {
            Intrinsics.checkNotNullParameter(bundle, "bundle");
            bundle.setClassLoader(SuggestionFragmentArgs.class.getClassLoader());
            if (!bundle.containsKey("isOrigin")) {
                throw new IllegalArgumentException("Required argument \"isOrigin\" is missing and does not have an android:defaultValue");
            }
            boolean z14 = bundle.getBoolean("isOrigin");
            if (bundle.containsKey("position")) {
                return new SuggestionFragmentArgs(z14, bundle.getInt("position"));
            }
            throw new IllegalArgumentException("Required argument \"position\" is missing and does not have an android:defaultValue");
        }

        @JvmStatic
        @NotNull
        public final SuggestionFragmentArgs fromSavedStateHandle(@NotNull C4135s0 savedStateHandle) {
            Intrinsics.checkNotNullParameter(savedStateHandle, "savedStateHandle");
            if (!savedStateHandle.m18772f("isOrigin")) {
                throw new IllegalArgumentException("Required argument \"isOrigin\" is missing and does not have an android:defaultValue");
            }
            Boolean bool = (Boolean) savedStateHandle.m18773g("isOrigin");
            if (bool == null) {
                throw new IllegalArgumentException("Argument \"isOrigin\" of type boolean does not support null values");
            }
            if (!savedStateHandle.m18772f("position")) {
                throw new IllegalArgumentException("Required argument \"position\" is missing and does not have an android:defaultValue");
            }
            Integer num = (Integer) savedStateHandle.m18773g("position");
            if (num != null) {
                return new SuggestionFragmentArgs(bool.booleanValue(), num.intValue());
            }
            throw new IllegalArgumentException("Argument \"position\" of type integer does not support null values");
        }

        private Companion() {
        }
    }

    public SuggestionFragmentArgs(boolean z14, int i14) {
        this.isOrigin = z14;
        this.position = i14;
    }

    public static /* synthetic */ SuggestionFragmentArgs copy$default(SuggestionFragmentArgs suggestionFragmentArgs, boolean z14, int i14, int i15, Object obj) {
        if ((i15 & 1) != 0) {
            z14 = suggestionFragmentArgs.isOrigin;
        }
        if ((i15 & 2) != 0) {
            i14 = suggestionFragmentArgs.position;
        }
        return suggestionFragmentArgs.copy(z14, i14);
    }

    @JvmStatic
    @NotNull
    public static final SuggestionFragmentArgs fromBundle(@NotNull Bundle bundle) {
        return INSTANCE.fromBundle(bundle);
    }

    @JvmStatic
    @NotNull
    public static final SuggestionFragmentArgs fromSavedStateHandle(@NotNull C4135s0 c4135s0) {
        return INSTANCE.fromSavedStateHandle(c4135s0);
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
    public final SuggestionFragmentArgs copy(boolean isOrigin, int position) {
        return new SuggestionFragmentArgs(isOrigin, position);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof SuggestionFragmentArgs)) {
            return false;
        }
        SuggestionFragmentArgs suggestionFragmentArgs = (SuggestionFragmentArgs) other;
        return this.isOrigin == suggestionFragmentArgs.isOrigin && this.position == suggestionFragmentArgs.position;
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
    public final Bundle toBundle() {
        Bundle bundle = new Bundle();
        bundle.putBoolean("isOrigin", this.isOrigin);
        bundle.putInt("position", this.position);
        return bundle;
    }

    @NotNull
    public final C4135s0 toSavedStateHandle() {
        C4135s0 c4135s0 = new C4135s0();
        c4135s0.m18777l("isOrigin", Boolean.valueOf(this.isOrigin));
        c4135s0.m18777l("position", Integer.valueOf(this.position));
        return c4135s0;
    }

    @NotNull
    public String toString() {
        return "SuggestionFragmentArgs(isOrigin=" + this.isOrigin + ", position=" + this.position + ")";
    }
}
