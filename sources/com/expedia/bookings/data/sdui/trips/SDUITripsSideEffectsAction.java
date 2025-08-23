package com.expedia.bookings.data.sdui.trips;

import com.expedia.bookings.data.sdui.SDUIAnalytics;
import com.expedia.bookings.data.sdui.SDUIAnalytics$$serializer;
import java.lang.annotation.Annotation;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Metadata;
import kotlin.jvm.JvmField;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KClass;
import md0.vp4;
import md0.yu3;
import md0.zy4;
import nw3.C56352m;
import nw3.InterfaceC56343d;
import nw3.InterfaceC56355p;
import org.jetbrains.annotations.NotNull;
import pw3.InterfaceC61517f;
import qw3.InterfaceC63334d;
import rw3.C66206d2;
import rw3.C66234j0;
import rw3.C66281s2;
import rw3.C66302x2;

/* compiled from: SDUITripsSideEffectsAction.kt */
@Metadata(m122959d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b7\u0018\u0000 \u00152\u00020\u0001:\u0004\u0016\u0017\u0018\u0015B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003B\u001b\b\u0016\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\u0002\u0010\bJ'\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\t\u001a\u00020\u00002\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\fH\u0007¢\u0006\u0004\b\u000f\u0010\u0010R\u0014\u0010\u0014\u001a\u00020\u00118&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0012\u0010\u0013\u0082\u0001\u0003\u0019\u001a\u001b¨\u0006\u001c"}, m122960d2 = {"Lcom/expedia/bookings/data/sdui/trips/SDUITripsSideEffectsAction;", "Lcom/expedia/bookings/data/sdui/trips/SDUITripsAction;", "<init>", "()V", "", "seen0", "Lrw3/s2;", "serializationConstructorMarker", "(ILrw3/s2;)V", "self", "Lqw3/d;", "output", "Lpw3/f;", "serialDesc", "", "write$Self", "(Lcom/expedia/bookings/data/sdui/trips/SDUITripsSideEffectsAction;Lqw3/d;Lpw3/f;)V", "Lcom/expedia/bookings/data/sdui/SDUIAnalytics;", "getAnalytics", "()Lcom/expedia/bookings/data/sdui/SDUIAnalytics;", "analytics", "Companion", "NavigateToViewAction", "OpenRequestSystemNotificationDialogAction", "TripsActionFields", "Lcom/expedia/bookings/data/sdui/trips/SDUITripsSideEffectsAction$NavigateToViewAction;", "Lcom/expedia/bookings/data/sdui/trips/SDUITripsSideEffectsAction$OpenRequestSystemNotificationDialogAction;", "Lcom/expedia/bookings/data/sdui/trips/SDUITripsSideEffectsAction$TripsActionFields;", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@InterfaceC56355p
/* loaded from: classes4.dex */
public abstract class SDUITripsSideEffectsAction extends SDUITripsAction {

    /* renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    @NotNull
    private static final Lazy<InterfaceC56343d<Object>> $cachedSerializer$delegate = LazyKt__LazyJVMKt.m122955a(LazyThreadSafetyMode.f159890e, new Function0() { // from class: com.expedia.bookings.data.sdui.trips.m
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return SDUITripsSideEffectsAction._init_$_anonymous_();
        }
    });

    /* compiled from: SDUITripsSideEffectsAction.kt */
    @Metadata(m122959d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, m122960d2 = {"Lcom/expedia/bookings/data/sdui/trips/SDUITripsSideEffectsAction$Companion;", "", "<init>", "()V", "Lnw3/d;", "Lcom/expedia/bookings/data/sdui/trips/SDUITripsSideEffectsAction;", "serializer", "()Lnw3/d;", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final class Companion {
        private Companion() {
        }

        private final /* synthetic */ InterfaceC56343d get$cachedSerializer() {
            return (InterfaceC56343d) SDUITripsSideEffectsAction.$cachedSerializer$delegate.getValue();
        }

        @NotNull
        public final InterfaceC56343d<SDUITripsSideEffectsAction> serializer() {
            return get$cachedSerializer();
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    /* compiled from: SDUITripsSideEffectsAction.kt */
    @Metadata(m122959d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\t\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u0000\n\u0002\b\n\b\u0087\b\u0018\u0000 )2\u00020\u0001:\u0002*)B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007B-\b\u0010\u0012\u0006\u0010\t\u001a\u00020\b\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\n¢\u0006\u0004\b\u0006\u0010\fJ'\u0010\u0015\u001a\u00020\u00122\u0006\u0010\r\u001a\u00020\u00002\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0011\u001a\u00020\u0010H\u0001¢\u0006\u0004\b\u0013\u0010\u0014J\u0010\u0010\u0016\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0016\u0010\u0017J\u0010\u0010\u0018\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\u0018\u0010\u0019J$\u0010\u001a\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u0004HÆ\u0001¢\u0006\u0004\b\u001a\u0010\u001bJ\u0010\u0010\u001d\u001a\u00020\u001cHÖ\u0001¢\u0006\u0004\b\u001d\u0010\u001eJ\u0010\u0010\u001f\u001a\u00020\bHÖ\u0001¢\u0006\u0004\b\u001f\u0010 J\u001a\u0010#\u001a\u00020\u00042\b\u0010\"\u001a\u0004\u0018\u00010!HÖ\u0003¢\u0006\u0004\b#\u0010$R\u001a\u0010\u0003\u001a\u00020\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0003\u0010%\u001a\u0004\b&\u0010\u0017R\u001a\u0010\u0005\u001a\u00020\u00048\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0005\u0010'\u001a\u0004\b(\u0010\u0019¨\u0006+"}, m122960d2 = {"Lcom/expedia/bookings/data/sdui/trips/SDUITripsSideEffectsAction$OpenRequestSystemNotificationDialogAction;", "Lcom/expedia/bookings/data/sdui/trips/SDUITripsSideEffectsAction;", "Lcom/expedia/bookings/data/sdui/SDUIAnalytics;", "analytics", "", "enabledForOfflineView", "<init>", "(Lcom/expedia/bookings/data/sdui/SDUIAnalytics;Z)V", "", "seen0", "Lrw3/s2;", "serializationConstructorMarker", "(ILcom/expedia/bookings/data/sdui/SDUIAnalytics;ZLrw3/s2;)V", "self", "Lqw3/d;", "output", "Lpw3/f;", "serialDesc", "", "write$Self$ExpediaBookings_release", "(Lcom/expedia/bookings/data/sdui/trips/SDUITripsSideEffectsAction$OpenRequestSystemNotificationDialogAction;Lqw3/d;Lpw3/f;)V", "write$Self", "component1", "()Lcom/expedia/bookings/data/sdui/SDUIAnalytics;", "component2", "()Z", "copy", "(Lcom/expedia/bookings/data/sdui/SDUIAnalytics;Z)Lcom/expedia/bookings/data/sdui/trips/SDUITripsSideEffectsAction$OpenRequestSystemNotificationDialogAction;", "", "toString", "()Ljava/lang/String;", "hashCode", "()I", "", "other", "equals", "(Ljava/lang/Object;)Z", "Lcom/expedia/bookings/data/sdui/SDUIAnalytics;", "getAnalytics", "Z", "getEnabledForOfflineView", "Companion", "$serializer", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    @InterfaceC56355p
    public static final /* data */ class OpenRequestSystemNotificationDialogAction extends SDUITripsSideEffectsAction {

        /* renamed from: Companion, reason: from kotlin metadata */
        @NotNull
        public static final Companion INSTANCE = new Companion(null);

        @NotNull
        private final SDUIAnalytics analytics;
        private final boolean enabledForOfflineView;

        /* compiled from: SDUITripsSideEffectsAction.kt */
        @Metadata(m122959d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, m122960d2 = {"Lcom/expedia/bookings/data/sdui/trips/SDUITripsSideEffectsAction$OpenRequestSystemNotificationDialogAction$Companion;", "", "<init>", "()V", "Lnw3/d;", "Lcom/expedia/bookings/data/sdui/trips/SDUITripsSideEffectsAction$OpenRequestSystemNotificationDialogAction;", "serializer", "()Lnw3/d;", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
        public static final class Companion {
            private Companion() {
            }

            @NotNull
            public final InterfaceC56343d<OpenRequestSystemNotificationDialogAction> serializer() {
                return C11113x8b6d5603.INSTANCE;
            }

            public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public /* synthetic */ OpenRequestSystemNotificationDialogAction(int i14, SDUIAnalytics sDUIAnalytics, boolean z14, C66281s2 c66281s2) {
            super(i14, c66281s2);
            if (3 != (i14 & 3)) {
                C66206d2.m207664a(i14, 3, C11113x8b6d5603.INSTANCE.getDescriptor());
            }
            this.analytics = sDUIAnalytics;
            this.enabledForOfflineView = z14;
        }

        public static /* synthetic */ OpenRequestSystemNotificationDialogAction copy$default(OpenRequestSystemNotificationDialogAction openRequestSystemNotificationDialogAction, SDUIAnalytics sDUIAnalytics, boolean z14, int i14, Object obj) {
            if ((i14 & 1) != 0) {
                sDUIAnalytics = openRequestSystemNotificationDialogAction.analytics;
            }
            if ((i14 & 2) != 0) {
                z14 = openRequestSystemNotificationDialogAction.enabledForOfflineView;
            }
            return openRequestSystemNotificationDialogAction.copy(sDUIAnalytics, z14);
        }

        @JvmStatic
        public static final /* synthetic */ void write$Self$ExpediaBookings_release(OpenRequestSystemNotificationDialogAction self, InterfaceC63334d output, InterfaceC61517f serialDesc) {
            SDUITripsAction.write$Self(self, output, serialDesc);
            output.mo196976o(serialDesc, 0, SDUIAnalytics$$serializer.INSTANCE, self.getAnalytics());
            output.mo196970i(serialDesc, 1, self.getEnabledForOfflineView());
        }

        @NotNull
        /* renamed from: component1, reason: from getter */
        public final SDUIAnalytics getAnalytics() {
            return this.analytics;
        }

        /* renamed from: component2, reason: from getter */
        public final boolean getEnabledForOfflineView() {
            return this.enabledForOfflineView;
        }

        @NotNull
        public final OpenRequestSystemNotificationDialogAction copy(@NotNull SDUIAnalytics analytics, boolean enabledForOfflineView) {
            Intrinsics.checkNotNullParameter(analytics, "analytics");
            return new OpenRequestSystemNotificationDialogAction(analytics, enabledForOfflineView);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof OpenRequestSystemNotificationDialogAction)) {
                return false;
            }
            OpenRequestSystemNotificationDialogAction openRequestSystemNotificationDialogAction = (OpenRequestSystemNotificationDialogAction) other;
            return Intrinsics.m123810e(this.analytics, openRequestSystemNotificationDialogAction.analytics) && this.enabledForOfflineView == openRequestSystemNotificationDialogAction.enabledForOfflineView;
        }

        @Override // com.expedia.bookings.data.sdui.trips.SDUITripsSideEffectsAction, com.expedia.bookings.data.sdui.trips.SDUITripsAction, com.expedia.bookings.data.sdui.SDUIAction
        @NotNull
        public SDUIAnalytics getAnalytics() {
            return this.analytics;
        }

        @Override // com.expedia.bookings.data.sdui.trips.SDUITripsAction
        public boolean getEnabledForOfflineView() {
            return this.enabledForOfflineView;
        }

        public int hashCode() {
            return (this.analytics.hashCode() * 31) + Boolean.hashCode(this.enabledForOfflineView);
        }

        @NotNull
        public String toString() {
            return "OpenRequestSystemNotificationDialogAction(analytics=" + this.analytics + ", enabledForOfflineView=" + this.enabledForOfflineView + ")";
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public OpenRequestSystemNotificationDialogAction(@NotNull SDUIAnalytics analytics, boolean z14) {
            super(null);
            Intrinsics.checkNotNullParameter(analytics, "analytics");
            this.analytics = analytics;
            this.enabledForOfflineView = z14;
        }
    }

    /* compiled from: SDUITripsSideEffectsAction.kt */
    @Metadata(m122959d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\t\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u0000\n\u0002\b\n\b\u0087\b\u0018\u0000 )2\u00020\u0001:\u0002*)B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007B-\b\u0010\u0012\u0006\u0010\t\u001a\u00020\b\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\n¢\u0006\u0004\b\u0006\u0010\fJ'\u0010\u0015\u001a\u00020\u00122\u0006\u0010\r\u001a\u00020\u00002\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0011\u001a\u00020\u0010H\u0001¢\u0006\u0004\b\u0013\u0010\u0014J\u0010\u0010\u0016\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0016\u0010\u0017J\u0010\u0010\u0018\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\u0018\u0010\u0019J$\u0010\u001a\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u0004HÆ\u0001¢\u0006\u0004\b\u001a\u0010\u001bJ\u0010\u0010\u001d\u001a\u00020\u001cHÖ\u0001¢\u0006\u0004\b\u001d\u0010\u001eJ\u0010\u0010\u001f\u001a\u00020\bHÖ\u0001¢\u0006\u0004\b\u001f\u0010 J\u001a\u0010#\u001a\u00020\u00042\b\u0010\"\u001a\u0004\u0018\u00010!HÖ\u0003¢\u0006\u0004\b#\u0010$R\u001a\u0010\u0003\u001a\u00020\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0003\u0010%\u001a\u0004\b&\u0010\u0017R\u001a\u0010\u0005\u001a\u00020\u00048\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0005\u0010'\u001a\u0004\b(\u0010\u0019¨\u0006+"}, m122960d2 = {"Lcom/expedia/bookings/data/sdui/trips/SDUITripsSideEffectsAction$TripsActionFields;", "Lcom/expedia/bookings/data/sdui/trips/SDUITripsSideEffectsAction;", "Lcom/expedia/bookings/data/sdui/SDUIAnalytics;", "analytics", "", "enabledForOfflineView", "<init>", "(Lcom/expedia/bookings/data/sdui/SDUIAnalytics;Z)V", "", "seen0", "Lrw3/s2;", "serializationConstructorMarker", "(ILcom/expedia/bookings/data/sdui/SDUIAnalytics;ZLrw3/s2;)V", "self", "Lqw3/d;", "output", "Lpw3/f;", "serialDesc", "", "write$Self$ExpediaBookings_release", "(Lcom/expedia/bookings/data/sdui/trips/SDUITripsSideEffectsAction$TripsActionFields;Lqw3/d;Lpw3/f;)V", "write$Self", "component1", "()Lcom/expedia/bookings/data/sdui/SDUIAnalytics;", "component2", "()Z", "copy", "(Lcom/expedia/bookings/data/sdui/SDUIAnalytics;Z)Lcom/expedia/bookings/data/sdui/trips/SDUITripsSideEffectsAction$TripsActionFields;", "", "toString", "()Ljava/lang/String;", "hashCode", "()I", "", "other", "equals", "(Ljava/lang/Object;)Z", "Lcom/expedia/bookings/data/sdui/SDUIAnalytics;", "getAnalytics", "Z", "getEnabledForOfflineView", "Companion", "$serializer", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    @InterfaceC56355p
    public static final /* data */ class TripsActionFields extends SDUITripsSideEffectsAction {

        /* renamed from: Companion, reason: from kotlin metadata */
        @NotNull
        public static final Companion INSTANCE = new Companion(null);

        @NotNull
        private final SDUIAnalytics analytics;
        private final boolean enabledForOfflineView;

        /* compiled from: SDUITripsSideEffectsAction.kt */
        @Metadata(m122959d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, m122960d2 = {"Lcom/expedia/bookings/data/sdui/trips/SDUITripsSideEffectsAction$TripsActionFields$Companion;", "", "<init>", "()V", "Lnw3/d;", "Lcom/expedia/bookings/data/sdui/trips/SDUITripsSideEffectsAction$TripsActionFields;", "serializer", "()Lnw3/d;", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
        public static final class Companion {
            private Companion() {
            }

            @NotNull
            public final InterfaceC56343d<TripsActionFields> serializer() {
                return SDUITripsSideEffectsAction$TripsActionFields$$serializer.INSTANCE;
            }

            public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public /* synthetic */ TripsActionFields(int i14, SDUIAnalytics sDUIAnalytics, boolean z14, C66281s2 c66281s2) {
            super(i14, c66281s2);
            if (3 != (i14 & 3)) {
                C66206d2.m207664a(i14, 3, SDUITripsSideEffectsAction$TripsActionFields$$serializer.INSTANCE.getDescriptor());
            }
            this.analytics = sDUIAnalytics;
            this.enabledForOfflineView = z14;
        }

        public static /* synthetic */ TripsActionFields copy$default(TripsActionFields tripsActionFields, SDUIAnalytics sDUIAnalytics, boolean z14, int i14, Object obj) {
            if ((i14 & 1) != 0) {
                sDUIAnalytics = tripsActionFields.analytics;
            }
            if ((i14 & 2) != 0) {
                z14 = tripsActionFields.enabledForOfflineView;
            }
            return tripsActionFields.copy(sDUIAnalytics, z14);
        }

        @JvmStatic
        public static final /* synthetic */ void write$Self$ExpediaBookings_release(TripsActionFields self, InterfaceC63334d output, InterfaceC61517f serialDesc) {
            SDUITripsAction.write$Self(self, output, serialDesc);
            output.mo196976o(serialDesc, 0, SDUIAnalytics$$serializer.INSTANCE, self.getAnalytics());
            output.mo196970i(serialDesc, 1, self.getEnabledForOfflineView());
        }

        @NotNull
        /* renamed from: component1, reason: from getter */
        public final SDUIAnalytics getAnalytics() {
            return this.analytics;
        }

        /* renamed from: component2, reason: from getter */
        public final boolean getEnabledForOfflineView() {
            return this.enabledForOfflineView;
        }

        @NotNull
        public final TripsActionFields copy(@NotNull SDUIAnalytics analytics, boolean enabledForOfflineView) {
            Intrinsics.checkNotNullParameter(analytics, "analytics");
            return new TripsActionFields(analytics, enabledForOfflineView);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof TripsActionFields)) {
                return false;
            }
            TripsActionFields tripsActionFields = (TripsActionFields) other;
            return Intrinsics.m123810e(this.analytics, tripsActionFields.analytics) && this.enabledForOfflineView == tripsActionFields.enabledForOfflineView;
        }

        @Override // com.expedia.bookings.data.sdui.trips.SDUITripsSideEffectsAction, com.expedia.bookings.data.sdui.trips.SDUITripsAction, com.expedia.bookings.data.sdui.SDUIAction
        @NotNull
        public SDUIAnalytics getAnalytics() {
            return this.analytics;
        }

        @Override // com.expedia.bookings.data.sdui.trips.SDUITripsAction
        public boolean getEnabledForOfflineView() {
            return this.enabledForOfflineView;
        }

        public int hashCode() {
            return (this.analytics.hashCode() * 31) + Boolean.hashCode(this.enabledForOfflineView);
        }

        @NotNull
        public String toString() {
            return "TripsActionFields(analytics=" + this.analytics + ", enabledForOfflineView=" + this.enabledForOfflineView + ")";
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public TripsActionFields(@NotNull SDUIAnalytics analytics, boolean z14) {
            super(null);
            Intrinsics.checkNotNullParameter(analytics, "analytics");
            this.analytics = analytics;
            this.enabledForOfflineView = z14;
        }
    }

    public /* synthetic */ SDUITripsSideEffectsAction(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final /* synthetic */ InterfaceC56343d _init_$_anonymous_() {
        return new C56352m("com.expedia.bookings.data.sdui.trips.SDUITripsSideEffectsAction", Reflection.m123839c(SDUITripsSideEffectsAction.class), new KClass[]{Reflection.m123839c(NavigateToViewAction.class), Reflection.m123839c(OpenRequestSystemNotificationDialogAction.class), Reflection.m123839c(TripsActionFields.class)}, new InterfaceC56343d[]{SDUITripsSideEffectsAction$NavigateToViewAction$$serializer.INSTANCE, C11113x8b6d5603.INSTANCE, SDUITripsSideEffectsAction$TripsActionFields$$serializer.INSTANCE}, new Annotation[0]);
    }

    @Override // com.expedia.bookings.data.sdui.trips.SDUITripsAction, com.expedia.bookings.data.sdui.SDUIAction
    @NotNull
    public abstract SDUIAnalytics getAnalytics();

    public /* synthetic */ SDUITripsSideEffectsAction(int i14, C66281s2 c66281s2) {
        super(i14, c66281s2);
    }

    /* compiled from: SDUITripsSideEffectsAction.kt */
    @Metadata(m122959d1 = {"\u0000\\\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0019\n\u0002\u0010\u0000\n\u0002\b\u0017\b\u0087\b\u0018\u0000 N2\u00020\u0001:\u0002ONBq\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\t\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\u0006\u0012\u0006\u0010\r\u001a\u00020\f\u0012\b\u0010\u000f\u001a\u0004\u0018\u00010\u000e\u0012\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u0006\u0012\b\b\u0002\u0010\u0012\u001a\u00020\u0011¢\u0006\u0004\b\u0013\u0010\u0014B\u0087\u0001\b\u0010\u0012\u0006\u0010\u0016\u001a\u00020\u0015\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\t\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\r\u001a\u0004\u0018\u00010\f\u0012\b\u0010\u000f\u001a\u0004\u0018\u00010\u000e\u0012\b\u0010\u0010\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\u0012\u001a\u0004\u0018\u00010\u0011\u0012\b\u0010\u0018\u001a\u0004\u0018\u00010\u0017¢\u0006\u0004\b\u0013\u0010\u0019J'\u0010\"\u001a\u00020\u001f2\u0006\u0010\u001a\u001a\u00020\u00002\u0006\u0010\u001c\u001a\u00020\u001b2\u0006\u0010\u001e\u001a\u00020\u001dH\u0001¢\u0006\u0004\b \u0010!J\u0010\u0010#\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b#\u0010$J\u0010\u0010%\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b%\u0010&J\u0012\u0010'\u001a\u0004\u0018\u00010\u0006HÆ\u0003¢\u0006\u0004\b'\u0010(J\u0012\u0010)\u001a\u0004\u0018\u00010\u0006HÆ\u0003¢\u0006\u0004\b)\u0010(J\u0012\u0010*\u001a\u0004\u0018\u00010\u0006HÆ\u0003¢\u0006\u0004\b*\u0010(J\u0012\u0010+\u001a\u0004\u0018\u00010\u0006HÆ\u0003¢\u0006\u0004\b+\u0010(J\u0012\u0010,\u001a\u0004\u0018\u00010\u0006HÆ\u0003¢\u0006\u0004\b,\u0010(J\u0010\u0010-\u001a\u00020\fHÆ\u0003¢\u0006\u0004\b-\u0010.J\u0012\u0010/\u001a\u0004\u0018\u00010\u000eHÆ\u0003¢\u0006\u0004\b/\u00100J\u0012\u00101\u001a\u0004\u0018\u00010\u0006HÆ\u0003¢\u0006\u0004\b1\u0010(J\u0010\u00102\u001a\u00020\u0011HÆ\u0003¢\u0006\u0004\b2\u00103J\u008c\u0001\u00104\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u00062\b\b\u0002\u0010\r\u001a\u00020\f2\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u000e2\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u00062\b\b\u0002\u0010\u0012\u001a\u00020\u0011HÆ\u0001¢\u0006\u0004\b4\u00105J\u0010\u00106\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b6\u0010(J\u0010\u00107\u001a\u00020\u0015HÖ\u0001¢\u0006\u0004\b7\u00108J\u001a\u0010;\u001a\u00020\u00042\b\u0010:\u001a\u0004\u0018\u000109HÖ\u0003¢\u0006\u0004\b;\u0010<R\u001a\u0010\u0003\u001a\u00020\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0003\u0010=\u001a\u0004\b>\u0010$R\u001a\u0010\u0005\u001a\u00020\u00048\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0005\u0010?\u001a\u0004\b@\u0010&R\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\u0007\u0010A\u001a\u0004\bB\u0010(R\u0019\u0010\b\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\b\u0010A\u001a\u0004\bC\u0010(R\u0019\u0010\t\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\t\u0010A\u001a\u0004\bD\u0010(R\u0019\u0010\n\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\n\u0010A\u001a\u0004\bE\u0010(R\u0019\u0010\u000b\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\u000b\u0010A\u001a\u0004\bF\u0010(R\u0017\u0010\r\u001a\u00020\f8\u0006¢\u0006\f\n\u0004\b\r\u0010G\u001a\u0004\bH\u0010.R\u0019\u0010\u000f\u001a\u0004\u0018\u00010\u000e8\u0006¢\u0006\f\n\u0004\b\u000f\u0010I\u001a\u0004\bJ\u00100R\u0019\u0010\u0010\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\u0010\u0010A\u001a\u0004\bK\u0010(R\u0017\u0010\u0012\u001a\u00020\u00118\u0006¢\u0006\f\n\u0004\b\u0012\u0010L\u001a\u0004\bM\u00103¨\u0006P"}, m122960d2 = {"Lcom/expedia/bookings/data/sdui/trips/SDUITripsSideEffectsAction$NavigateToViewAction;", "Lcom/expedia/bookings/data/sdui/trips/SDUITripsSideEffectsAction;", "Lcom/expedia/bookings/data/sdui/SDUIAnalytics;", "analytics", "", "enabledForOfflineView", "", "essentialInfoItemId", "inviteId", "tripItemId", "tripViewId", "filter", "Lmd0/vp4;", "viewType", "Lmd0/zy4;", "historyUpdate", "url", "Lmd0/yu3;", "displayMode", "<init>", "(Lcom/expedia/bookings/data/sdui/SDUIAnalytics;ZLjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lmd0/vp4;Lmd0/zy4;Ljava/lang/String;Lmd0/yu3;)V", "", "seen0", "Lrw3/s2;", "serializationConstructorMarker", "(ILcom/expedia/bookings/data/sdui/SDUIAnalytics;ZLjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lmd0/vp4;Lmd0/zy4;Ljava/lang/String;Lmd0/yu3;Lrw3/s2;)V", "self", "Lqw3/d;", "output", "Lpw3/f;", "serialDesc", "", "write$Self$ExpediaBookings_release", "(Lcom/expedia/bookings/data/sdui/trips/SDUITripsSideEffectsAction$NavigateToViewAction;Lqw3/d;Lpw3/f;)V", "write$Self", "component1", "()Lcom/expedia/bookings/data/sdui/SDUIAnalytics;", "component2", "()Z", "component3", "()Ljava/lang/String;", "component4", "component5", "component6", "component7", "component8", "()Lmd0/vp4;", "component9", "()Lmd0/zy4;", "component10", "component11", "()Lmd0/yu3;", "copy", "(Lcom/expedia/bookings/data/sdui/SDUIAnalytics;ZLjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lmd0/vp4;Lmd0/zy4;Ljava/lang/String;Lmd0/yu3;)Lcom/expedia/bookings/data/sdui/trips/SDUITripsSideEffectsAction$NavigateToViewAction;", "toString", "hashCode", "()I", "", "other", "equals", "(Ljava/lang/Object;)Z", "Lcom/expedia/bookings/data/sdui/SDUIAnalytics;", "getAnalytics", "Z", "getEnabledForOfflineView", "Ljava/lang/String;", "getEssentialInfoItemId", "getInviteId", "getTripItemId", "getTripViewId", "getFilter", "Lmd0/vp4;", "getViewType", "Lmd0/zy4;", "getHistoryUpdate", "getUrl", "Lmd0/yu3;", "getDisplayMode", "Companion", "$serializer", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    @InterfaceC56355p
    public static final /* data */ class NavigateToViewAction extends SDUITripsSideEffectsAction {

        @NotNull
        private final SDUIAnalytics analytics;

        @NotNull
        private final yu3 displayMode;
        private final boolean enabledForOfflineView;
        private final String essentialInfoItemId;
        private final String filter;
        private final zy4 historyUpdate;
        private final String inviteId;
        private final String tripItemId;
        private final String tripViewId;
        private final String url;

        @NotNull
        private final vp4 viewType;

        /* renamed from: Companion, reason: from kotlin metadata */
        @NotNull
        public static final Companion INSTANCE = new Companion(null);

        @JvmField
        @NotNull
        private static final InterfaceC56343d<Object>[] $childSerializers = {null, null, null, null, null, null, null, C66234j0.m207739b("com.bex.graphqlmodels.type.TripsViewType", vp4.values()), C66234j0.m207739b("com.bex.graphqlmodels.type.UpdateHistory", zy4.values()), null, C66234j0.m207739b("com.bex.graphqlmodels.type.TripsDisplayMode", yu3.values())};

        /* compiled from: SDUITripsSideEffectsAction.kt */
        @Metadata(m122959d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, m122960d2 = {"Lcom/expedia/bookings/data/sdui/trips/SDUITripsSideEffectsAction$NavigateToViewAction$Companion;", "", "<init>", "()V", "Lnw3/d;", "Lcom/expedia/bookings/data/sdui/trips/SDUITripsSideEffectsAction$NavigateToViewAction;", "serializer", "()Lnw3/d;", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
        public static final class Companion {
            private Companion() {
            }

            @NotNull
            public final InterfaceC56343d<NavigateToViewAction> serializer() {
                return SDUITripsSideEffectsAction$NavigateToViewAction$$serializer.INSTANCE;
            }

            public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public /* synthetic */ NavigateToViewAction(int i14, SDUIAnalytics sDUIAnalytics, boolean z14, String str, String str2, String str3, String str4, String str5, vp4 vp4Var, zy4 zy4Var, String str6, yu3 yu3Var, C66281s2 c66281s2) {
            super(i14, c66281s2);
            if (511 != (i14 & 511)) {
                C66206d2.m207664a(i14, 511, SDUITripsSideEffectsAction$NavigateToViewAction$$serializer.INSTANCE.getDescriptor());
            }
            this.analytics = sDUIAnalytics;
            this.enabledForOfflineView = z14;
            this.essentialInfoItemId = str;
            this.inviteId = str2;
            this.tripItemId = str3;
            this.tripViewId = str4;
            this.filter = str5;
            this.viewType = vp4Var;
            this.historyUpdate = zy4Var;
            if ((i14 & 512) == 0) {
                this.url = null;
            } else {
                this.url = str6;
            }
            if ((i14 & 1024) == 0) {
                this.displayMode = yu3.f207029g;
            } else {
                this.displayMode = yu3Var;
            }
        }

        public static /* synthetic */ NavigateToViewAction copy$default(NavigateToViewAction navigateToViewAction, SDUIAnalytics sDUIAnalytics, boolean z14, String str, String str2, String str3, String str4, String str5, vp4 vp4Var, zy4 zy4Var, String str6, yu3 yu3Var, int i14, Object obj) {
            if ((i14 & 1) != 0) {
                sDUIAnalytics = navigateToViewAction.analytics;
            }
            if ((i14 & 2) != 0) {
                z14 = navigateToViewAction.enabledForOfflineView;
            }
            if ((i14 & 4) != 0) {
                str = navigateToViewAction.essentialInfoItemId;
            }
            if ((i14 & 8) != 0) {
                str2 = navigateToViewAction.inviteId;
            }
            if ((i14 & 16) != 0) {
                str3 = navigateToViewAction.tripItemId;
            }
            if ((i14 & 32) != 0) {
                str4 = navigateToViewAction.tripViewId;
            }
            if ((i14 & 64) != 0) {
                str5 = navigateToViewAction.filter;
            }
            if ((i14 & 128) != 0) {
                vp4Var = navigateToViewAction.viewType;
            }
            if ((i14 & 256) != 0) {
                zy4Var = navigateToViewAction.historyUpdate;
            }
            if ((i14 & 512) != 0) {
                str6 = navigateToViewAction.url;
            }
            if ((i14 & 1024) != 0) {
                yu3Var = navigateToViewAction.displayMode;
            }
            String str7 = str6;
            yu3 yu3Var2 = yu3Var;
            vp4 vp4Var2 = vp4Var;
            zy4 zy4Var2 = zy4Var;
            String str8 = str4;
            String str9 = str5;
            String str10 = str3;
            String str11 = str;
            return navigateToViewAction.copy(sDUIAnalytics, z14, str11, str2, str10, str8, str9, vp4Var2, zy4Var2, str7, yu3Var2);
        }

        @JvmStatic
        public static final /* synthetic */ void write$Self$ExpediaBookings_release(NavigateToViewAction self, InterfaceC63334d output, InterfaceC61517f serialDesc) {
            SDUITripsAction.write$Self(self, output, serialDesc);
            InterfaceC56343d<Object>[] interfaceC56343dArr = $childSerializers;
            output.mo196976o(serialDesc, 0, SDUIAnalytics$$serializer.INSTANCE, self.getAnalytics());
            output.mo196970i(serialDesc, 1, self.getEnabledForOfflineView());
            C66302x2 c66302x2 = C66302x2.f265857a;
            output.mo196987z(serialDesc, 2, c66302x2, self.essentialInfoItemId);
            output.mo196987z(serialDesc, 3, c66302x2, self.inviteId);
            output.mo196987z(serialDesc, 4, c66302x2, self.tripItemId);
            output.mo196987z(serialDesc, 5, c66302x2, self.tripViewId);
            output.mo196987z(serialDesc, 6, c66302x2, self.filter);
            output.mo196976o(serialDesc, 7, interfaceC56343dArr[7], self.viewType);
            output.mo196987z(serialDesc, 8, interfaceC56343dArr[8], self.historyUpdate);
            if (output.mo196960F(serialDesc, 9) || self.url != null) {
                output.mo196987z(serialDesc, 9, c66302x2, self.url);
            }
            if (!output.mo196960F(serialDesc, 10) && self.displayMode == yu3.f207029g) {
                return;
            }
            output.mo196976o(serialDesc, 10, interfaceC56343dArr[10], self.displayMode);
        }

        @NotNull
        /* renamed from: component1, reason: from getter */
        public final SDUIAnalytics getAnalytics() {
            return this.analytics;
        }

        /* renamed from: component10, reason: from getter */
        public final String getUrl() {
            return this.url;
        }

        @NotNull
        /* renamed from: component11, reason: from getter */
        public final yu3 getDisplayMode() {
            return this.displayMode;
        }

        /* renamed from: component2, reason: from getter */
        public final boolean getEnabledForOfflineView() {
            return this.enabledForOfflineView;
        }

        /* renamed from: component3, reason: from getter */
        public final String getEssentialInfoItemId() {
            return this.essentialInfoItemId;
        }

        /* renamed from: component4, reason: from getter */
        public final String getInviteId() {
            return this.inviteId;
        }

        /* renamed from: component5, reason: from getter */
        public final String getTripItemId() {
            return this.tripItemId;
        }

        /* renamed from: component6, reason: from getter */
        public final String getTripViewId() {
            return this.tripViewId;
        }

        /* renamed from: component7, reason: from getter */
        public final String getFilter() {
            return this.filter;
        }

        @NotNull
        /* renamed from: component8, reason: from getter */
        public final vp4 getViewType() {
            return this.viewType;
        }

        /* renamed from: component9, reason: from getter */
        public final zy4 getHistoryUpdate() {
            return this.historyUpdate;
        }

        @NotNull
        public final NavigateToViewAction copy(@NotNull SDUIAnalytics analytics, boolean enabledForOfflineView, String essentialInfoItemId, String inviteId, String tripItemId, String tripViewId, String filter, @NotNull vp4 viewType, zy4 historyUpdate, String url, @NotNull yu3 displayMode) {
            Intrinsics.checkNotNullParameter(analytics, "analytics");
            Intrinsics.checkNotNullParameter(viewType, "viewType");
            Intrinsics.checkNotNullParameter(displayMode, "displayMode");
            return new NavigateToViewAction(analytics, enabledForOfflineView, essentialInfoItemId, inviteId, tripItemId, tripViewId, filter, viewType, historyUpdate, url, displayMode);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof NavigateToViewAction)) {
                return false;
            }
            NavigateToViewAction navigateToViewAction = (NavigateToViewAction) other;
            return Intrinsics.m123810e(this.analytics, navigateToViewAction.analytics) && this.enabledForOfflineView == navigateToViewAction.enabledForOfflineView && Intrinsics.m123810e(this.essentialInfoItemId, navigateToViewAction.essentialInfoItemId) && Intrinsics.m123810e(this.inviteId, navigateToViewAction.inviteId) && Intrinsics.m123810e(this.tripItemId, navigateToViewAction.tripItemId) && Intrinsics.m123810e(this.tripViewId, navigateToViewAction.tripViewId) && Intrinsics.m123810e(this.filter, navigateToViewAction.filter) && this.viewType == navigateToViewAction.viewType && this.historyUpdate == navigateToViewAction.historyUpdate && Intrinsics.m123810e(this.url, navigateToViewAction.url) && this.displayMode == navigateToViewAction.displayMode;
        }

        @Override // com.expedia.bookings.data.sdui.trips.SDUITripsSideEffectsAction, com.expedia.bookings.data.sdui.trips.SDUITripsAction, com.expedia.bookings.data.sdui.SDUIAction
        @NotNull
        public SDUIAnalytics getAnalytics() {
            return this.analytics;
        }

        @NotNull
        public final yu3 getDisplayMode() {
            return this.displayMode;
        }

        @Override // com.expedia.bookings.data.sdui.trips.SDUITripsAction
        public boolean getEnabledForOfflineView() {
            return this.enabledForOfflineView;
        }

        public final String getEssentialInfoItemId() {
            return this.essentialInfoItemId;
        }

        public final String getFilter() {
            return this.filter;
        }

        public final zy4 getHistoryUpdate() {
            return this.historyUpdate;
        }

        public final String getInviteId() {
            return this.inviteId;
        }

        public final String getTripItemId() {
            return this.tripItemId;
        }

        public final String getTripViewId() {
            return this.tripViewId;
        }

        public final String getUrl() {
            return this.url;
        }

        @NotNull
        public final vp4 getViewType() {
            return this.viewType;
        }

        public int hashCode() {
            int iHashCode = ((this.analytics.hashCode() * 31) + Boolean.hashCode(this.enabledForOfflineView)) * 31;
            String str = this.essentialInfoItemId;
            int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
            String str2 = this.inviteId;
            int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
            String str3 = this.tripItemId;
            int iHashCode4 = (iHashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31;
            String str4 = this.tripViewId;
            int iHashCode5 = (iHashCode4 + (str4 == null ? 0 : str4.hashCode())) * 31;
            String str5 = this.filter;
            int iHashCode6 = (((iHashCode5 + (str5 == null ? 0 : str5.hashCode())) * 31) + this.viewType.hashCode()) * 31;
            zy4 zy4Var = this.historyUpdate;
            int iHashCode7 = (iHashCode6 + (zy4Var == null ? 0 : zy4Var.hashCode())) * 31;
            String str6 = this.url;
            return ((iHashCode7 + (str6 != null ? str6.hashCode() : 0)) * 31) + this.displayMode.hashCode();
        }

        @NotNull
        public String toString() {
            return "NavigateToViewAction(analytics=" + this.analytics + ", enabledForOfflineView=" + this.enabledForOfflineView + ", essentialInfoItemId=" + this.essentialInfoItemId + ", inviteId=" + this.inviteId + ", tripItemId=" + this.tripItemId + ", tripViewId=" + this.tripViewId + ", filter=" + this.filter + ", viewType=" + this.viewType + ", historyUpdate=" + this.historyUpdate + ", url=" + this.url + ", displayMode=" + this.displayMode + ")";
        }

        public /* synthetic */ NavigateToViewAction(SDUIAnalytics sDUIAnalytics, boolean z14, String str, String str2, String str3, String str4, String str5, vp4 vp4Var, zy4 zy4Var, String str6, yu3 yu3Var, int i14, DefaultConstructorMarker defaultConstructorMarker) {
            this(sDUIAnalytics, z14, str, str2, str3, str4, str5, vp4Var, zy4Var, (i14 & 512) != 0 ? null : str6, (i14 & 1024) != 0 ? yu3.f207029g : yu3Var);
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public NavigateToViewAction(@NotNull SDUIAnalytics analytics, boolean z14, String str, String str2, String str3, String str4, String str5, @NotNull vp4 viewType, zy4 zy4Var, String str6, @NotNull yu3 displayMode) {
            super(null);
            Intrinsics.checkNotNullParameter(analytics, "analytics");
            Intrinsics.checkNotNullParameter(viewType, "viewType");
            Intrinsics.checkNotNullParameter(displayMode, "displayMode");
            this.analytics = analytics;
            this.enabledForOfflineView = z14;
            this.essentialInfoItemId = str;
            this.inviteId = str2;
            this.tripItemId = str3;
            this.tripViewId = str4;
            this.filter = str5;
            this.viewType = viewType;
            this.historyUpdate = zy4Var;
            this.url = str6;
            this.displayMode = displayMode;
        }
    }

    private SDUITripsSideEffectsAction() {
        super(null);
    }
}
