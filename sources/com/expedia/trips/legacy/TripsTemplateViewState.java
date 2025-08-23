package com.expedia.trips.legacy;

import com.expedia.bookings.androidcommon.navigation.TripsViewArgs;
import com.expedia.bookings.launch.referral.landing.IdentifiersLandingPage;
import com.expedia.bookings.utils.Constants;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.C41063f;
import kotlin.jvm.JvmField;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import nw3.InterfaceC56343d;
import nw3.InterfaceC56355p;
import org.jetbrains.annotations.NotNull;
import pw3.InterfaceC61517f;
import qw3.InterfaceC63334d;
import rw3.C66206d2;
import rw3.C66213f;
import rw3.C66281s2;

/* compiled from: TripsTemplateViewState.kt */
@Metadata(m122959d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b!\b\u0087\b\u0018\u0000 72\u00020\u0001:\u000287BG\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u000e\b\u0002\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00020\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006\u0012\b\b\u0002\u0010\b\u001a\u00020\u0006\u0012\b\b\u0002\u0010\t\u001a\u00020\u0006\u0012\b\b\u0002\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\f\u0010\rBW\b\u0010\u0012\u0006\u0010\u000f\u001a\u00020\u000e\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\u000e\u0010\u0005\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\b\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\u0006\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\n\u0012\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010¢\u0006\u0004\b\f\u0010\u0012J'\u0010\u001b\u001a\u00020\u00182\u0006\u0010\u0013\u001a\u00020\u00002\u0006\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0017\u001a\u00020\u0016H\u0001¢\u0006\u0004\b\u0019\u0010\u001aJ\u0010\u0010\u001c\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u001c\u0010\u001dJ\u0016\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\u00020\u0004HÆ\u0003¢\u0006\u0004\b\u001e\u0010\u001fJ\u0010\u0010 \u001a\u00020\u0006HÆ\u0003¢\u0006\u0004\b \u0010!J\u0010\u0010\"\u001a\u00020\u0006HÆ\u0003¢\u0006\u0004\b\"\u0010!J\u0010\u0010#\u001a\u00020\u0006HÆ\u0003¢\u0006\u0004\b#\u0010!J\u0010\u0010$\u001a\u00020\nHÆ\u0003¢\u0006\u0004\b$\u0010%JR\u0010&\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\u000e\b\u0002\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00020\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u00062\b\b\u0002\u0010\b\u001a\u00020\u00062\b\b\u0002\u0010\t\u001a\u00020\u00062\b\b\u0002\u0010\u000b\u001a\u00020\nHÆ\u0001¢\u0006\u0004\b&\u0010'J\u0010\u0010(\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b(\u0010%J\u0010\u0010)\u001a\u00020\u000eHÖ\u0001¢\u0006\u0004\b)\u0010*J\u001a\u0010,\u001a\u00020\u00062\b\u0010+\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b,\u0010-R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010.\u001a\u0004\b/\u0010\u001dR\u001d\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u00100\u001a\u0004\b1\u0010\u001fR\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u0007\u00102\u001a\u0004\b\u0007\u0010!R\u0017\u0010\b\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\b\u00102\u001a\u0004\b3\u0010!R\u0017\u0010\t\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\t\u00102\u001a\u0004\b4\u0010!R\u0017\u0010\u000b\u001a\u00020\n8\u0006¢\u0006\f\n\u0004\b\u000b\u00105\u001a\u0004\b6\u0010%¨\u00069"}, m122960d2 = {"Lcom/expedia/trips/legacy/TripsTemplateViewState;", "", "Lcom/expedia/bookings/androidcommon/navigation/TripsViewArgs;", "tripsViewArgs", "", "deeplinkStack", "", "isInModalActivity", "refreshing", IdentifiersLandingPage.TEST_TAG_LOADING, "", Constants.APP_VERSION_COOKIE, "<init>", "(Lcom/expedia/bookings/androidcommon/navigation/TripsViewArgs;Ljava/util/List;ZZZLjava/lang/String;)V", "", "seen0", "Lrw3/s2;", "serializationConstructorMarker", "(ILcom/expedia/bookings/androidcommon/navigation/TripsViewArgs;Ljava/util/List;ZZZLjava/lang/String;Lrw3/s2;)V", "self", "Lqw3/d;", "output", "Lpw3/f;", "serialDesc", "", "write$Self$trips_release", "(Lcom/expedia/trips/legacy/TripsTemplateViewState;Lqw3/d;Lpw3/f;)V", "write$Self", "component1", "()Lcom/expedia/bookings/androidcommon/navigation/TripsViewArgs;", "component2", "()Ljava/util/List;", "component3", "()Z", "component4", "component5", "component6", "()Ljava/lang/String;", "copy", "(Lcom/expedia/bookings/androidcommon/navigation/TripsViewArgs;Ljava/util/List;ZZZLjava/lang/String;)Lcom/expedia/trips/legacy/TripsTemplateViewState;", "toString", "hashCode", "()I", "other", "equals", "(Ljava/lang/Object;)Z", "Lcom/expedia/bookings/androidcommon/navigation/TripsViewArgs;", "getTripsViewArgs", "Ljava/util/List;", "getDeeplinkStack", "Z", "getRefreshing", "getLoading", "Ljava/lang/String;", "getAppVersion", "Companion", "$serializer", "trips_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@InterfaceC56355p
/* loaded from: classes6.dex */
public final /* data */ class TripsTemplateViewState {

    @JvmField
    @NotNull
    private static final InterfaceC56343d<Object>[] $childSerializers;

    @NotNull
    private final String appVersion;

    @NotNull
    private final List<TripsViewArgs> deeplinkStack;
    private final boolean isInModalActivity;
    private final boolean loading;
    private final boolean refreshing;

    @NotNull
    private final TripsViewArgs tripsViewArgs;

    /* renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;

    /* compiled from: TripsTemplateViewState.kt */
    @Metadata(m122959d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0087\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, m122960d2 = {"Lcom/expedia/trips/legacy/TripsTemplateViewState$Companion;", "", "<init>", "()V", "Lnw3/d;", "Lcom/expedia/trips/legacy/TripsTemplateViewState;", "serializer", "()Lnw3/d;", "trips_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final class Companion {
        private Companion() {
        }

        @NotNull
        public final InterfaceC56343d<TripsTemplateViewState> serializer() {
            return TripsTemplateViewState$$serializer.INSTANCE;
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    static {
        TripsViewArgs.Companion companion = TripsViewArgs.INSTANCE;
        $childSerializers = new InterfaceC56343d[]{companion.serializer(), new C66213f(companion.serializer()), null, null, null, null};
    }

    public /* synthetic */ TripsTemplateViewState(int i14, TripsViewArgs tripsViewArgs, List list, boolean z14, boolean z15, boolean z16, String str, C66281s2 c66281s2) {
        if (1 != (i14 & 1)) {
            C66206d2.m207664a(i14, 1, TripsTemplateViewState$$serializer.INSTANCE.getDescriptor());
        }
        this.tripsViewArgs = tripsViewArgs;
        if ((i14 & 2) == 0) {
            this.deeplinkStack = C41063f.m123527n();
        } else {
            this.deeplinkStack = list;
        }
        if ((i14 & 4) == 0) {
            this.isInModalActivity = false;
        } else {
            this.isInModalActivity = z14;
        }
        if ((i14 & 8) == 0) {
            this.refreshing = false;
        } else {
            this.refreshing = z15;
        }
        if ((i14 & 16) == 0) {
            this.loading = false;
        } else {
            this.loading = z16;
        }
        if ((i14 & 32) == 0) {
            this.appVersion = "";
        } else {
            this.appVersion = str;
        }
    }

    public static /* synthetic */ TripsTemplateViewState copy$default(TripsTemplateViewState tripsTemplateViewState, TripsViewArgs tripsViewArgs, List list, boolean z14, boolean z15, boolean z16, String str, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            tripsViewArgs = tripsTemplateViewState.tripsViewArgs;
        }
        if ((i14 & 2) != 0) {
            list = tripsTemplateViewState.deeplinkStack;
        }
        if ((i14 & 4) != 0) {
            z14 = tripsTemplateViewState.isInModalActivity;
        }
        if ((i14 & 8) != 0) {
            z15 = tripsTemplateViewState.refreshing;
        }
        if ((i14 & 16) != 0) {
            z16 = tripsTemplateViewState.loading;
        }
        if ((i14 & 32) != 0) {
            str = tripsTemplateViewState.appVersion;
        }
        boolean z17 = z16;
        String str2 = str;
        return tripsTemplateViewState.copy(tripsViewArgs, list, z14, z15, z17, str2);
    }

    @JvmStatic
    public static final /* synthetic */ void write$Self$trips_release(TripsTemplateViewState self, InterfaceC63334d output, InterfaceC61517f serialDesc) {
        InterfaceC56343d<Object>[] interfaceC56343dArr = $childSerializers;
        output.mo196976o(serialDesc, 0, interfaceC56343dArr[0], self.tripsViewArgs);
        if (output.mo196960F(serialDesc, 1) || !Intrinsics.m123810e(self.deeplinkStack, C41063f.m123527n())) {
            output.mo196976o(serialDesc, 1, interfaceC56343dArr[1], self.deeplinkStack);
        }
        if (output.mo196960F(serialDesc, 2) || self.isInModalActivity) {
            output.mo196970i(serialDesc, 2, self.isInModalActivity);
        }
        if (output.mo196960F(serialDesc, 3) || self.refreshing) {
            output.mo196970i(serialDesc, 3, self.refreshing);
        }
        if (output.mo196960F(serialDesc, 4) || self.loading) {
            output.mo196970i(serialDesc, 4, self.loading);
        }
        if (!output.mo196960F(serialDesc, 5) && Intrinsics.m123810e(self.appVersion, "")) {
            return;
        }
        output.mo196984w(serialDesc, 5, self.appVersion);
    }

    @NotNull
    /* renamed from: component1, reason: from getter */
    public final TripsViewArgs getTripsViewArgs() {
        return this.tripsViewArgs;
    }

    @NotNull
    public final List<TripsViewArgs> component2() {
        return this.deeplinkStack;
    }

    /* renamed from: component3, reason: from getter */
    public final boolean getIsInModalActivity() {
        return this.isInModalActivity;
    }

    /* renamed from: component4, reason: from getter */
    public final boolean getRefreshing() {
        return this.refreshing;
    }

    /* renamed from: component5, reason: from getter */
    public final boolean getLoading() {
        return this.loading;
    }

    @NotNull
    /* renamed from: component6, reason: from getter */
    public final String getAppVersion() {
        return this.appVersion;
    }

    @NotNull
    public final TripsTemplateViewState copy(@NotNull TripsViewArgs tripsViewArgs, @NotNull List<? extends TripsViewArgs> deeplinkStack, boolean isInModalActivity, boolean refreshing, boolean loading, @NotNull String appVersion) {
        Intrinsics.checkNotNullParameter(tripsViewArgs, "tripsViewArgs");
        Intrinsics.checkNotNullParameter(deeplinkStack, "deeplinkStack");
        Intrinsics.checkNotNullParameter(appVersion, "appVersion");
        return new TripsTemplateViewState(tripsViewArgs, deeplinkStack, isInModalActivity, refreshing, loading, appVersion);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof TripsTemplateViewState)) {
            return false;
        }
        TripsTemplateViewState tripsTemplateViewState = (TripsTemplateViewState) other;
        return Intrinsics.m123810e(this.tripsViewArgs, tripsTemplateViewState.tripsViewArgs) && Intrinsics.m123810e(this.deeplinkStack, tripsTemplateViewState.deeplinkStack) && this.isInModalActivity == tripsTemplateViewState.isInModalActivity && this.refreshing == tripsTemplateViewState.refreshing && this.loading == tripsTemplateViewState.loading && Intrinsics.m123810e(this.appVersion, tripsTemplateViewState.appVersion);
    }

    @NotNull
    public final String getAppVersion() {
        return this.appVersion;
    }

    @NotNull
    public final List<TripsViewArgs> getDeeplinkStack() {
        return this.deeplinkStack;
    }

    public final boolean getLoading() {
        return this.loading;
    }

    public final boolean getRefreshing() {
        return this.refreshing;
    }

    @NotNull
    public final TripsViewArgs getTripsViewArgs() {
        return this.tripsViewArgs;
    }

    public int hashCode() {
        return (((((((((this.tripsViewArgs.hashCode() * 31) + this.deeplinkStack.hashCode()) * 31) + Boolean.hashCode(this.isInModalActivity)) * 31) + Boolean.hashCode(this.refreshing)) * 31) + Boolean.hashCode(this.loading)) * 31) + this.appVersion.hashCode();
    }

    public final boolean isInModalActivity() {
        return this.isInModalActivity;
    }

    @NotNull
    public String toString() {
        return "TripsTemplateViewState(tripsViewArgs=" + this.tripsViewArgs + ", deeplinkStack=" + this.deeplinkStack + ", isInModalActivity=" + this.isInModalActivity + ", refreshing=" + this.refreshing + ", loading=" + this.loading + ", appVersion=" + this.appVersion + ")";
    }

    /* JADX WARN: Multi-variable type inference failed */
    public TripsTemplateViewState(@NotNull TripsViewArgs tripsViewArgs, @NotNull List<? extends TripsViewArgs> deeplinkStack, boolean z14, boolean z15, boolean z16, @NotNull String appVersion) {
        Intrinsics.checkNotNullParameter(tripsViewArgs, "tripsViewArgs");
        Intrinsics.checkNotNullParameter(deeplinkStack, "deeplinkStack");
        Intrinsics.checkNotNullParameter(appVersion, "appVersion");
        this.tripsViewArgs = tripsViewArgs;
        this.deeplinkStack = deeplinkStack;
        this.isInModalActivity = z14;
        this.refreshing = z15;
        this.loading = z16;
        this.appVersion = appVersion;
    }

    public /* synthetic */ TripsTemplateViewState(TripsViewArgs tripsViewArgs, List list, boolean z14, boolean z15, boolean z16, String str, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        this(tripsViewArgs, (i14 & 2) != 0 ? C41063f.m123527n() : list, (i14 & 4) != 0 ? false : z14, (i14 & 8) != 0 ? false : z15, (i14 & 16) != 0 ? false : z16, (i14 & 32) != 0 ? "" : str);
    }
}
