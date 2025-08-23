package com.expedia.bookings;

import android.os.Bundle;
import androidx.view.C4135s0;
import kotlin.InterfaceC33734i;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: PackageNavigationControllerArgs.kt */
@Metadata(m122959d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0087\b\u0018\u0000 \u001b2\u00020\u0001:\u0001\u001bB\u0011\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\r\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\u0007\u0010\bJ\r\u0010\n\u001a\u00020\t¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\f\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u0002HÆ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0010\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0010\u0010\rJ\u0010\u0010\u0012\u001a\u00020\u0011HÖ\u0001¢\u0006\u0004\b\u0012\u0010\u0013J\u001a\u0010\u0017\u001a\u00020\u00162\b\u0010\u0015\u001a\u0004\u0018\u00010\u0014HÖ\u0003¢\u0006\u0004\b\u0017\u0010\u0018R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0019\u001a\u0004\b\u001a\u0010\r¨\u0006\u001c"}, m122960d2 = {"Lcom/expedia/bookings/PackageNavigationControllerArgs;", "Li7/i;", "", "strategy", "<init>", "(Ljava/lang/String;)V", "Landroid/os/Bundle;", "toBundle", "()Landroid/os/Bundle;", "Landroidx/lifecycle/s0;", "toSavedStateHandle", "()Landroidx/lifecycle/s0;", "component1", "()Ljava/lang/String;", "copy", "(Ljava/lang/String;)Lcom/expedia/bookings/PackageNavigationControllerArgs;", "toString", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "getStrategy", "Companion", "project_travelocityRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes3.dex */
public final /* data */ class PackageNavigationControllerArgs implements InterfaceC33734i {
    public static final int $stable = 0;

    /* renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    @NotNull
    private final String strategy;

    /* compiled from: PackageNavigationControllerArgs.kt */
    @Metadata(m122959d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\u000b\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\tH\u0007¢\u0006\u0004\b\u000b\u0010\f¨\u0006\r"}, m122960d2 = {"Lcom/expedia/bookings/PackageNavigationControllerArgs$Companion;", "", "<init>", "()V", "Landroid/os/Bundle;", "bundle", "Lcom/expedia/bookings/PackageNavigationControllerArgs;", "fromBundle", "(Landroid/os/Bundle;)Lcom/expedia/bookings/PackageNavigationControllerArgs;", "Landroidx/lifecycle/s0;", "savedStateHandle", "fromSavedStateHandle", "(Landroidx/lifecycle/s0;)Lcom/expedia/bookings/PackageNavigationControllerArgs;", "project_travelocityRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @JvmStatic
        @NotNull
        public final PackageNavigationControllerArgs fromBundle(@NotNull Bundle bundle) {
            String string;
            Intrinsics.checkNotNullParameter(bundle, "bundle");
            bundle.setClassLoader(PackageNavigationControllerArgs.class.getClassLoader());
            if (bundle.containsKey("strategy")) {
                string = bundle.getString("strategy");
                if (string == null) {
                    throw new IllegalArgumentException("Argument \"strategy\" is marked as non-null but was passed a null value.");
                }
            } else {
                string = "default";
            }
            return new PackageNavigationControllerArgs(string);
        }

        @JvmStatic
        @NotNull
        public final PackageNavigationControllerArgs fromSavedStateHandle(@NotNull C4135s0 savedStateHandle) {
            String str;
            Intrinsics.checkNotNullParameter(savedStateHandle, "savedStateHandle");
            if (savedStateHandle.m18772f("strategy")) {
                str = (String) savedStateHandle.m18773g("strategy");
                if (str == null) {
                    throw new IllegalArgumentException("Argument \"strategy\" is marked as non-null but was passed a null value");
                }
            } else {
                str = "default";
            }
            return new PackageNavigationControllerArgs(str);
        }

        private Companion() {
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public PackageNavigationControllerArgs() {
        this(null, 1, 0 == true ? 1 : 0);
    }

    public static /* synthetic */ PackageNavigationControllerArgs copy$default(PackageNavigationControllerArgs packageNavigationControllerArgs, String str, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            str = packageNavigationControllerArgs.strategy;
        }
        return packageNavigationControllerArgs.copy(str);
    }

    @JvmStatic
    @NotNull
    public static final PackageNavigationControllerArgs fromBundle(@NotNull Bundle bundle) {
        return INSTANCE.fromBundle(bundle);
    }

    @JvmStatic
    @NotNull
    public static final PackageNavigationControllerArgs fromSavedStateHandle(@NotNull C4135s0 c4135s0) {
        return INSTANCE.fromSavedStateHandle(c4135s0);
    }

    @NotNull
    /* renamed from: component1, reason: from getter */
    public final String getStrategy() {
        return this.strategy;
    }

    @NotNull
    public final PackageNavigationControllerArgs copy(@NotNull String strategy) {
        Intrinsics.checkNotNullParameter(strategy, "strategy");
        return new PackageNavigationControllerArgs(strategy);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        return (other instanceof PackageNavigationControllerArgs) && Intrinsics.m123810e(this.strategy, ((PackageNavigationControllerArgs) other).strategy);
    }

    @NotNull
    public final String getStrategy() {
        return this.strategy;
    }

    public int hashCode() {
        return this.strategy.hashCode();
    }

    @NotNull
    public final Bundle toBundle() {
        Bundle bundle = new Bundle();
        bundle.putString("strategy", this.strategy);
        return bundle;
    }

    @NotNull
    public final C4135s0 toSavedStateHandle() {
        C4135s0 c4135s0 = new C4135s0();
        c4135s0.m18777l("strategy", this.strategy);
        return c4135s0;
    }

    @NotNull
    public String toString() {
        return "PackageNavigationControllerArgs(strategy=" + this.strategy + ")";
    }

    public PackageNavigationControllerArgs(@NotNull String strategy) {
        Intrinsics.checkNotNullParameter(strategy, "strategy");
        this.strategy = strategy;
    }

    public /* synthetic */ PackageNavigationControllerArgs(String str, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        this((i14 & 1) != 0 ? "default" : str);
    }
}
