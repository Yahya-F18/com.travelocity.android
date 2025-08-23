package com.expedia.bookings.data.sdui.trips;

import com.expedia.bookings.data.sdui.SDUIIcon;
import com.expedia.bookings.data.sdui.SDUIIcon$$serializer;
import com.expedia.bookings.utils.Constants;
import com.expediagroup.p150ui.platform.mojo.protocol.model.IconElement;
import java.lang.annotation.Annotation;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.JvmField;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KClass;
import nw3.C56352m;
import nw3.InterfaceC56343d;
import nw3.InterfaceC56354o;
import nw3.InterfaceC56355p;
import org.jetbrains.annotations.NotNull;
import pw3.InterfaceC61517f;
import qw3.InterfaceC63334d;
import rw3.C66206d2;
import rw3.C66234j0;
import rw3.C66281s2;
import rw3.C66302x2;

/* compiled from: SDUITripsMenuItem.kt */
@Metadata(m122959d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b7\u0018\u0000 \u00152\u00020\u0001:\u0005\u0016\u0017\u0018\u0019\u0015B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003B\u001b\b\u0016\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\u0002\u0010\bJ'\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\t\u001a\u00020\u00002\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\fH\u0007¢\u0006\u0004\b\u000f\u0010\u0010R\u0014\u0010\u0014\u001a\u00020\u00118&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0012\u0010\u0013\u0082\u0001\u0004\u001a\u001b\u001c\u001d¨\u0006\u001e"}, m122960d2 = {"Lcom/expedia/bookings/data/sdui/trips/SDUITripsMenuItem;", "", "<init>", "()V", "", "seen0", "Lrw3/s2;", "serializationConstructorMarker", "(ILrw3/s2;)V", "self", "Lqw3/d;", "output", "Lpw3/f;", "serialDesc", "", "write$Self", "(Lcom/expedia/bookings/data/sdui/trips/SDUITripsMenuItem;Lqw3/d;Lpw3/f;)V", "", "getPrimary", "()Ljava/lang/String;", "primary", "Companion", "TripsMenuTitle", "TripsMenuListTitle", "TripsMenuListItem", "TripsMenuItemToggle", "Lcom/expedia/bookings/data/sdui/trips/SDUITripsMenuItem$TripsMenuItemToggle;", "Lcom/expedia/bookings/data/sdui/trips/SDUITripsMenuItem$TripsMenuListItem;", "Lcom/expedia/bookings/data/sdui/trips/SDUITripsMenuItem$TripsMenuListTitle;", "Lcom/expedia/bookings/data/sdui/trips/SDUITripsMenuItem$TripsMenuTitle;", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@InterfaceC56355p
/* loaded from: classes4.dex */
public abstract class SDUITripsMenuItem {

    /* renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    @NotNull
    private static final Lazy<InterfaceC56343d<Object>> $cachedSerializer$delegate = LazyKt__LazyJVMKt.m122955a(LazyThreadSafetyMode.f159890e, new Function0() { // from class: com.expedia.bookings.data.sdui.trips.j
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return SDUITripsMenuItem._init_$_anonymous_();
        }
    });

    /* compiled from: SDUITripsMenuItem.kt */
    @Metadata(m122959d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, m122960d2 = {"Lcom/expedia/bookings/data/sdui/trips/SDUITripsMenuItem$Companion;", "", "<init>", "()V", "Lnw3/d;", "Lcom/expedia/bookings/data/sdui/trips/SDUITripsMenuItem;", "serializer", "()Lnw3/d;", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final class Companion {
        private Companion() {
        }

        private final /* synthetic */ InterfaceC56343d get$cachedSerializer() {
            return (InterfaceC56343d) SDUITripsMenuItem.$cachedSerializer$delegate.getValue();
        }

        @NotNull
        public final InterfaceC56343d<SDUITripsMenuItem> serializer() {
            return get$cachedSerializer();
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    /* compiled from: SDUITripsMenuItem.kt */
    @Metadata(m122959d1 = {"\u0000f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\f\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0087\b\u0018\u0000 =2\u00020\u0001:\u0002>=B-\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\t\u0010\nBC\b\u0010\u0012\u0006\u0010\f\u001a\u00020\u000b\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0007\u0012\b\u0010\u000e\u001a\u0004\u0018\u00010\r¢\u0006\u0004\b\t\u0010\u000fJ'\u0010\u0018\u001a\u00020\u00152\u0006\u0010\u0010\u001a\u00020\u00002\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0014\u001a\u00020\u0013H\u0001¢\u0006\u0004\b\u0016\u0010\u0017J\u0010\u0010\u0019\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0019\u0010\u001aJ\u0012\u0010\u001b\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\b\u001b\u0010\u001cJ\u0012\u0010\u001d\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\b\u001d\u0010\u001cJ\u0012\u0010\u001e\u001a\u0004\u0018\u00010\u0007HÆ\u0003¢\u0006\u0004\b\u001e\u0010\u001fJ>\u0010 \u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0007HÆ\u0001¢\u0006\u0004\b \u0010!J\u0010\u0010#\u001a\u00020\"HÖ\u0001¢\u0006\u0004\b#\u0010$J\u0010\u0010%\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b%\u0010&J\u001a\u0010*\u001a\u00020)2\b\u0010(\u001a\u0004\u0018\u00010'HÖ\u0003¢\u0006\u0004\b*\u0010+R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010,\u001a\u0004\b-\u0010\u001aR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010.\u001a\u0004\b/\u0010\u001cR\u0019\u0010\u0006\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0006\u0010.\u001a\u0004\b0\u0010\u001cR\u0019\u0010\b\u001a\u0004\u0018\u00010\u00078\u0006¢\u0006\f\n\u0004\b\b\u00101\u001a\u0004\b2\u0010\u001fR\u0014\u00104\u001a\u00020\"8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b3\u0010$R\u0013\u00108\u001a\u0004\u0018\u0001058F¢\u0006\u0006\u001a\u0004\b6\u00107R\u0013\u0010<\u001a\u0004\u0018\u0001098F¢\u0006\u0006\u001a\u0004\b:\u0010;¨\u0006?"}, m122960d2 = {"Lcom/expedia/bookings/data/sdui/trips/SDUITripsMenuItem$TripsMenuItemToggle;", "Lcom/expedia/bookings/data/sdui/trips/SDUITripsMenuItem;", "Lcom/expedia/bookings/data/sdui/trips/SDUITripsToggleStatus;", "status", "Lcom/expedia/bookings/data/sdui/trips/SDUITripsMenuItem$TripsMenuListItem;", "enabledMenuItem", "disabledMenuItem", "Lcom/expedia/bookings/data/sdui/trips/SDUITripsSignal;", "signal", "<init>", "(Lcom/expedia/bookings/data/sdui/trips/SDUITripsToggleStatus;Lcom/expedia/bookings/data/sdui/trips/SDUITripsMenuItem$TripsMenuListItem;Lcom/expedia/bookings/data/sdui/trips/SDUITripsMenuItem$TripsMenuListItem;Lcom/expedia/bookings/data/sdui/trips/SDUITripsSignal;)V", "", "seen0", "Lrw3/s2;", "serializationConstructorMarker", "(ILcom/expedia/bookings/data/sdui/trips/SDUITripsToggleStatus;Lcom/expedia/bookings/data/sdui/trips/SDUITripsMenuItem$TripsMenuListItem;Lcom/expedia/bookings/data/sdui/trips/SDUITripsMenuItem$TripsMenuListItem;Lcom/expedia/bookings/data/sdui/trips/SDUITripsSignal;Lrw3/s2;)V", "self", "Lqw3/d;", "output", "Lpw3/f;", "serialDesc", "", "write$Self$ExpediaBookings_release", "(Lcom/expedia/bookings/data/sdui/trips/SDUITripsMenuItem$TripsMenuItemToggle;Lqw3/d;Lpw3/f;)V", "write$Self", "component1", "()Lcom/expedia/bookings/data/sdui/trips/SDUITripsToggleStatus;", "component2", "()Lcom/expedia/bookings/data/sdui/trips/SDUITripsMenuItem$TripsMenuListItem;", "component3", "component4", "()Lcom/expedia/bookings/data/sdui/trips/SDUITripsSignal;", "copy", "(Lcom/expedia/bookings/data/sdui/trips/SDUITripsToggleStatus;Lcom/expedia/bookings/data/sdui/trips/SDUITripsMenuItem$TripsMenuListItem;Lcom/expedia/bookings/data/sdui/trips/SDUITripsMenuItem$TripsMenuListItem;Lcom/expedia/bookings/data/sdui/trips/SDUITripsSignal;)Lcom/expedia/bookings/data/sdui/trips/SDUITripsMenuItem$TripsMenuItemToggle;", "", "toString", "()Ljava/lang/String;", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "Lcom/expedia/bookings/data/sdui/trips/SDUITripsToggleStatus;", "getStatus", "Lcom/expedia/bookings/data/sdui/trips/SDUITripsMenuItem$TripsMenuListItem;", "getEnabledMenuItem", "getDisabledMenuItem", "Lcom/expedia/bookings/data/sdui/trips/SDUITripsSignal;", "getSignal", "getPrimary", "primary", "Lcom/expedia/bookings/data/sdui/SDUIIcon;", "getIcon", "()Lcom/expedia/bookings/data/sdui/SDUIIcon;", IconElement.JSON_PROPERTY_ICON, "Lcom/expedia/bookings/data/sdui/trips/SDUITripsAction;", "getAction", "()Lcom/expedia/bookings/data/sdui/trips/SDUITripsAction;", "action", "Companion", "$serializer", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    @InterfaceC56355p
    public static final /* data */ class TripsMenuItemToggle extends SDUITripsMenuItem {
        private final TripsMenuListItem disabledMenuItem;
        private final TripsMenuListItem enabledMenuItem;
        private final SDUITripsSignal signal;

        @NotNull
        private final SDUITripsToggleStatus status;

        /* renamed from: Companion, reason: from kotlin metadata */
        @NotNull
        public static final Companion INSTANCE = new Companion(null);

        @JvmField
        @NotNull
        private static final InterfaceC56343d<Object>[] $childSerializers = {C66234j0.m207739b("com.expedia.bookings.data.sdui.trips.SDUITripsToggleStatus", SDUITripsToggleStatus.values()), null, null, null};

        /* compiled from: SDUITripsMenuItem.kt */
        @Metadata(m122959d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, m122960d2 = {"Lcom/expedia/bookings/data/sdui/trips/SDUITripsMenuItem$TripsMenuItemToggle$Companion;", "", "<init>", "()V", "Lnw3/d;", "Lcom/expedia/bookings/data/sdui/trips/SDUITripsMenuItem$TripsMenuItemToggle;", "serializer", "()Lnw3/d;", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
        public static final class Companion {
            private Companion() {
            }

            @NotNull
            public final InterfaceC56343d<TripsMenuItemToggle> serializer() {
                return SDUITripsMenuItem$TripsMenuItemToggle$$serializer.INSTANCE;
            }

            public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }
        }

        /* compiled from: SDUITripsMenuItem.kt */
        @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
        public /* synthetic */ class WhenMappings {
            public static final /* synthetic */ int[] $EnumSwitchMapping$0;

            static {
                int[] iArr = new int[SDUITripsToggleStatus.values().length];
                try {
                    iArr[SDUITripsToggleStatus.ENABLED.ordinal()] = 1;
                } catch (NoSuchFieldError unused) {
                }
                try {
                    iArr[SDUITripsToggleStatus.DISABLED.ordinal()] = 2;
                } catch (NoSuchFieldError unused2) {
                }
                try {
                    iArr[SDUITripsToggleStatus.UNKNOWN.ordinal()] = 3;
                } catch (NoSuchFieldError unused3) {
                }
                $EnumSwitchMapping$0 = iArr;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public /* synthetic */ TripsMenuItemToggle(int i14, SDUITripsToggleStatus sDUITripsToggleStatus, TripsMenuListItem tripsMenuListItem, TripsMenuListItem tripsMenuListItem2, SDUITripsSignal sDUITripsSignal, C66281s2 c66281s2) {
            super(i14, c66281s2);
            if (15 != (i14 & 15)) {
                C66206d2.m207664a(i14, 15, SDUITripsMenuItem$TripsMenuItemToggle$$serializer.INSTANCE.getDescriptor());
            }
            this.status = sDUITripsToggleStatus;
            this.enabledMenuItem = tripsMenuListItem;
            this.disabledMenuItem = tripsMenuListItem2;
            this.signal = sDUITripsSignal;
        }

        public static /* synthetic */ TripsMenuItemToggle copy$default(TripsMenuItemToggle tripsMenuItemToggle, SDUITripsToggleStatus sDUITripsToggleStatus, TripsMenuListItem tripsMenuListItem, TripsMenuListItem tripsMenuListItem2, SDUITripsSignal sDUITripsSignal, int i14, Object obj) {
            if ((i14 & 1) != 0) {
                sDUITripsToggleStatus = tripsMenuItemToggle.status;
            }
            if ((i14 & 2) != 0) {
                tripsMenuListItem = tripsMenuItemToggle.enabledMenuItem;
            }
            if ((i14 & 4) != 0) {
                tripsMenuListItem2 = tripsMenuItemToggle.disabledMenuItem;
            }
            if ((i14 & 8) != 0) {
                sDUITripsSignal = tripsMenuItemToggle.signal;
            }
            return tripsMenuItemToggle.copy(sDUITripsToggleStatus, tripsMenuListItem, tripsMenuListItem2, sDUITripsSignal);
        }

        @JvmStatic
        public static final /* synthetic */ void write$Self$ExpediaBookings_release(TripsMenuItemToggle self, InterfaceC63334d output, InterfaceC61517f serialDesc) {
            SDUITripsMenuItem.write$Self(self, output, serialDesc);
            output.mo196976o(serialDesc, 0, $childSerializers[0], self.status);
            SDUITripsMenuItem$TripsMenuListItem$$serializer sDUITripsMenuItem$TripsMenuListItem$$serializer = SDUITripsMenuItem$TripsMenuListItem$$serializer.INSTANCE;
            output.mo196987z(serialDesc, 1, sDUITripsMenuItem$TripsMenuListItem$$serializer, self.enabledMenuItem);
            output.mo196987z(serialDesc, 2, sDUITripsMenuItem$TripsMenuListItem$$serializer, self.disabledMenuItem);
            output.mo196987z(serialDesc, 3, SDUITripsSignal$$serializer.INSTANCE, self.signal);
        }

        @NotNull
        /* renamed from: component1, reason: from getter */
        public final SDUITripsToggleStatus getStatus() {
            return this.status;
        }

        /* renamed from: component2, reason: from getter */
        public final TripsMenuListItem getEnabledMenuItem() {
            return this.enabledMenuItem;
        }

        /* renamed from: component3, reason: from getter */
        public final TripsMenuListItem getDisabledMenuItem() {
            return this.disabledMenuItem;
        }

        /* renamed from: component4, reason: from getter */
        public final SDUITripsSignal getSignal() {
            return this.signal;
        }

        @NotNull
        public final TripsMenuItemToggle copy(@NotNull SDUITripsToggleStatus status, TripsMenuListItem enabledMenuItem, TripsMenuListItem disabledMenuItem, SDUITripsSignal signal) {
            Intrinsics.checkNotNullParameter(status, "status");
            return new TripsMenuItemToggle(status, enabledMenuItem, disabledMenuItem, signal);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof TripsMenuItemToggle)) {
                return false;
            }
            TripsMenuItemToggle tripsMenuItemToggle = (TripsMenuItemToggle) other;
            return this.status == tripsMenuItemToggle.status && Intrinsics.m123810e(this.enabledMenuItem, tripsMenuItemToggle.enabledMenuItem) && Intrinsics.m123810e(this.disabledMenuItem, tripsMenuItemToggle.disabledMenuItem) && Intrinsics.m123810e(this.signal, tripsMenuItemToggle.signal);
        }

        public final SDUITripsAction getAction() {
            int i14 = WhenMappings.$EnumSwitchMapping$0[this.status.ordinal()];
            if (i14 == 1) {
                TripsMenuListItem tripsMenuListItem = this.enabledMenuItem;
                if (tripsMenuListItem != null) {
                    return tripsMenuListItem.getAction();
                }
                return null;
            }
            if (i14 != 2) {
                if (i14 == 3) {
                    return null;
                }
                throw new NoWhenBranchMatchedException();
            }
            TripsMenuListItem tripsMenuListItem2 = this.disabledMenuItem;
            if (tripsMenuListItem2 != null) {
                return tripsMenuListItem2.getAction();
            }
            return null;
        }

        public final TripsMenuListItem getDisabledMenuItem() {
            return this.disabledMenuItem;
        }

        public final TripsMenuListItem getEnabledMenuItem() {
            return this.enabledMenuItem;
        }

        public final SDUIIcon getIcon() {
            int i14 = WhenMappings.$EnumSwitchMapping$0[this.status.ordinal()];
            if (i14 == 1) {
                TripsMenuListItem tripsMenuListItem = this.enabledMenuItem;
                if (tripsMenuListItem != null) {
                    return tripsMenuListItem.getIcon();
                }
                return null;
            }
            if (i14 != 2) {
                if (i14 == 3) {
                    return null;
                }
                throw new NoWhenBranchMatchedException();
            }
            TripsMenuListItem tripsMenuListItem2 = this.disabledMenuItem;
            if (tripsMenuListItem2 != null) {
                return tripsMenuListItem2.getIcon();
            }
            return null;
        }

        @Override // com.expedia.bookings.data.sdui.trips.SDUITripsMenuItem
        @NotNull
        public String getPrimary() {
            String primary;
            String primary2;
            int i14 = WhenMappings.$EnumSwitchMapping$0[this.status.ordinal()];
            if (i14 == 1) {
                TripsMenuListItem tripsMenuListItem = this.enabledMenuItem;
                return (tripsMenuListItem == null || (primary = tripsMenuListItem.getPrimary()) == null) ? "" : primary;
            }
            if (i14 == 2) {
                TripsMenuListItem tripsMenuListItem2 = this.disabledMenuItem;
                return (tripsMenuListItem2 == null || (primary2 = tripsMenuListItem2.getPrimary()) == null) ? "" : primary2;
            }
            if (i14 == 3) {
                return "";
            }
            throw new NoWhenBranchMatchedException();
        }

        public final SDUITripsSignal getSignal() {
            return this.signal;
        }

        @NotNull
        public final SDUITripsToggleStatus getStatus() {
            return this.status;
        }

        public int hashCode() {
            int iHashCode = this.status.hashCode() * 31;
            TripsMenuListItem tripsMenuListItem = this.enabledMenuItem;
            int iHashCode2 = (iHashCode + (tripsMenuListItem == null ? 0 : tripsMenuListItem.hashCode())) * 31;
            TripsMenuListItem tripsMenuListItem2 = this.disabledMenuItem;
            int iHashCode3 = (iHashCode2 + (tripsMenuListItem2 == null ? 0 : tripsMenuListItem2.hashCode())) * 31;
            SDUITripsSignal sDUITripsSignal = this.signal;
            return iHashCode3 + (sDUITripsSignal != null ? sDUITripsSignal.hashCode() : 0);
        }

        @NotNull
        public String toString() {
            return "TripsMenuItemToggle(status=" + this.status + ", enabledMenuItem=" + this.enabledMenuItem + ", disabledMenuItem=" + this.disabledMenuItem + ", signal=" + this.signal + ")";
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public TripsMenuItemToggle(@NotNull SDUITripsToggleStatus status, TripsMenuListItem tripsMenuListItem, TripsMenuListItem tripsMenuListItem2, SDUITripsSignal sDUITripsSignal) {
            super(null);
            Intrinsics.checkNotNullParameter(status, "status");
            this.status = status;
            this.enabledMenuItem = tripsMenuListItem;
            this.disabledMenuItem = tripsMenuListItem2;
            this.signal = sDUITripsSignal;
        }
    }

    /* compiled from: SDUITripsMenuItem.kt */
    @Metadata(m122959d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u000f\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\f\b\u0087\b\u0018\u0000 12\u00020\u0001:\u000221B+\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\t\u0010\nBC\b\u0010\u0012\u0006\u0010\f\u001a\u00020\u000b\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u000e\u001a\u0004\u0018\u00010\r¢\u0006\u0004\b\t\u0010\u000fJ'\u0010\u0018\u001a\u00020\u00152\u0006\u0010\u0010\u001a\u00020\u00002\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0014\u001a\u00020\u0013H\u0001¢\u0006\u0004\b\u0016\u0010\u0017J\u0010\u0010\u0019\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0019\u0010\u001aJ\u0010\u0010\u001b\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\u001b\u0010\u001cJ\u0012\u0010\u001d\u001a\u0004\u0018\u00010\u0006HÆ\u0003¢\u0006\u0004\b\u001d\u0010\u001eJ\u0012\u0010\u001f\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u001f\u0010\u001aJ<\u0010 \u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0002HÆ\u0001¢\u0006\u0004\b \u0010!J\u0010\u0010\"\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\"\u0010\u001aJ\u0010\u0010#\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b#\u0010$J\u001a\u0010(\u001a\u00020'2\b\u0010&\u001a\u0004\u0018\u00010%HÖ\u0003¢\u0006\u0004\b(\u0010)R\u001a\u0010\u0003\u001a\u00020\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0003\u0010*\u001a\u0004\b+\u0010\u001aR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010,\u001a\u0004\b-\u0010\u001cR\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\u0007\u0010.\u001a\u0004\b/\u0010\u001eR\u0019\u0010\b\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\b\u0010*\u001a\u0004\b0\u0010\u001a¨\u00063"}, m122960d2 = {"Lcom/expedia/bookings/data/sdui/trips/SDUITripsMenuItem$TripsMenuListItem;", "Lcom/expedia/bookings/data/sdui/trips/SDUITripsMenuItem;", "", "primary", "Lcom/expedia/bookings/data/sdui/trips/SDUITripsAction;", "action", "Lcom/expedia/bookings/data/sdui/SDUIIcon;", IconElement.JSON_PROPERTY_ICON, Constants.HOTEL_FILTER_ACCESSIBILITY, "<init>", "(Ljava/lang/String;Lcom/expedia/bookings/data/sdui/trips/SDUITripsAction;Lcom/expedia/bookings/data/sdui/SDUIIcon;Ljava/lang/String;)V", "", "seen0", "Lrw3/s2;", "serializationConstructorMarker", "(ILjava/lang/String;Lcom/expedia/bookings/data/sdui/trips/SDUITripsAction;Lcom/expedia/bookings/data/sdui/SDUIIcon;Ljava/lang/String;Lrw3/s2;)V", "self", "Lqw3/d;", "output", "Lpw3/f;", "serialDesc", "", "write$Self$ExpediaBookings_release", "(Lcom/expedia/bookings/data/sdui/trips/SDUITripsMenuItem$TripsMenuListItem;Lqw3/d;Lpw3/f;)V", "write$Self", "component1", "()Ljava/lang/String;", "component2", "()Lcom/expedia/bookings/data/sdui/trips/SDUITripsAction;", "component3", "()Lcom/expedia/bookings/data/sdui/SDUIIcon;", "component4", "copy", "(Ljava/lang/String;Lcom/expedia/bookings/data/sdui/trips/SDUITripsAction;Lcom/expedia/bookings/data/sdui/SDUIIcon;Ljava/lang/String;)Lcom/expedia/bookings/data/sdui/trips/SDUITripsMenuItem$TripsMenuListItem;", "toString", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "getPrimary", "Lcom/expedia/bookings/data/sdui/trips/SDUITripsAction;", "getAction", "Lcom/expedia/bookings/data/sdui/SDUIIcon;", "getIcon", "getAccessibility", "Companion", "$serializer", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    @InterfaceC56354o("TripsMenuListItem")
    @InterfaceC56355p
    public static final /* data */ class TripsMenuListItem extends SDUITripsMenuItem {
        private final String accessibility;

        @NotNull
        private final SDUITripsAction action;
        private final SDUIIcon icon;

        @NotNull
        private final String primary;

        /* renamed from: Companion, reason: from kotlin metadata */
        @NotNull
        public static final Companion INSTANCE = new Companion(null);

        @JvmField
        @NotNull
        private static final InterfaceC56343d<Object>[] $childSerializers = {null, SDUITripsAction.INSTANCE.serializer(), null, null};

        /* compiled from: SDUITripsMenuItem.kt */
        @Metadata(m122959d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, m122960d2 = {"Lcom/expedia/bookings/data/sdui/trips/SDUITripsMenuItem$TripsMenuListItem$Companion;", "", "<init>", "()V", "Lnw3/d;", "Lcom/expedia/bookings/data/sdui/trips/SDUITripsMenuItem$TripsMenuListItem;", "serializer", "()Lnw3/d;", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
        public static final class Companion {
            private Companion() {
            }

            @NotNull
            public final InterfaceC56343d<TripsMenuListItem> serializer() {
                return SDUITripsMenuItem$TripsMenuListItem$$serializer.INSTANCE;
            }

            public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public /* synthetic */ TripsMenuListItem(int i14, String str, SDUITripsAction sDUITripsAction, SDUIIcon sDUIIcon, String str2, C66281s2 c66281s2) {
            super(i14, c66281s2);
            if (15 != (i14 & 15)) {
                C66206d2.m207664a(i14, 15, SDUITripsMenuItem$TripsMenuListItem$$serializer.INSTANCE.getDescriptor());
            }
            this.primary = str;
            this.action = sDUITripsAction;
            this.icon = sDUIIcon;
            this.accessibility = str2;
        }

        public static /* synthetic */ TripsMenuListItem copy$default(TripsMenuListItem tripsMenuListItem, String str, SDUITripsAction sDUITripsAction, SDUIIcon sDUIIcon, String str2, int i14, Object obj) {
            if ((i14 & 1) != 0) {
                str = tripsMenuListItem.primary;
            }
            if ((i14 & 2) != 0) {
                sDUITripsAction = tripsMenuListItem.action;
            }
            if ((i14 & 4) != 0) {
                sDUIIcon = tripsMenuListItem.icon;
            }
            if ((i14 & 8) != 0) {
                str2 = tripsMenuListItem.accessibility;
            }
            return tripsMenuListItem.copy(str, sDUITripsAction, sDUIIcon, str2);
        }

        @JvmStatic
        public static final /* synthetic */ void write$Self$ExpediaBookings_release(TripsMenuListItem self, InterfaceC63334d output, InterfaceC61517f serialDesc) {
            SDUITripsMenuItem.write$Self(self, output, serialDesc);
            InterfaceC56343d<Object>[] interfaceC56343dArr = $childSerializers;
            output.mo196984w(serialDesc, 0, self.getPrimary());
            output.mo196976o(serialDesc, 1, interfaceC56343dArr[1], self.action);
            output.mo196987z(serialDesc, 2, SDUIIcon$$serializer.INSTANCE, self.icon);
            output.mo196987z(serialDesc, 3, C66302x2.f265857a, self.accessibility);
        }

        @NotNull
        /* renamed from: component1, reason: from getter */
        public final String getPrimary() {
            return this.primary;
        }

        @NotNull
        /* renamed from: component2, reason: from getter */
        public final SDUITripsAction getAction() {
            return this.action;
        }

        /* renamed from: component3, reason: from getter */
        public final SDUIIcon getIcon() {
            return this.icon;
        }

        /* renamed from: component4, reason: from getter */
        public final String getAccessibility() {
            return this.accessibility;
        }

        @NotNull
        public final TripsMenuListItem copy(@NotNull String primary, @NotNull SDUITripsAction action, SDUIIcon icon, String accessibility) {
            Intrinsics.checkNotNullParameter(primary, "primary");
            Intrinsics.checkNotNullParameter(action, "action");
            return new TripsMenuListItem(primary, action, icon, accessibility);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof TripsMenuListItem)) {
                return false;
            }
            TripsMenuListItem tripsMenuListItem = (TripsMenuListItem) other;
            return Intrinsics.m123810e(this.primary, tripsMenuListItem.primary) && Intrinsics.m123810e(this.action, tripsMenuListItem.action) && Intrinsics.m123810e(this.icon, tripsMenuListItem.icon) && Intrinsics.m123810e(this.accessibility, tripsMenuListItem.accessibility);
        }

        public final String getAccessibility() {
            return this.accessibility;
        }

        @NotNull
        public final SDUITripsAction getAction() {
            return this.action;
        }

        public final SDUIIcon getIcon() {
            return this.icon;
        }

        @Override // com.expedia.bookings.data.sdui.trips.SDUITripsMenuItem
        @NotNull
        public String getPrimary() {
            return this.primary;
        }

        public int hashCode() {
            int iHashCode = ((this.primary.hashCode() * 31) + this.action.hashCode()) * 31;
            SDUIIcon sDUIIcon = this.icon;
            int iHashCode2 = (iHashCode + (sDUIIcon == null ? 0 : sDUIIcon.hashCode())) * 31;
            String str = this.accessibility;
            return iHashCode2 + (str != null ? str.hashCode() : 0);
        }

        @NotNull
        public String toString() {
            return "TripsMenuListItem(primary=" + this.primary + ", action=" + this.action + ", icon=" + this.icon + ", accessibility=" + this.accessibility + ")";
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public TripsMenuListItem(@NotNull String primary, @NotNull SDUITripsAction action, SDUIIcon sDUIIcon, String str) {
            super(null);
            Intrinsics.checkNotNullParameter(primary, "primary");
            Intrinsics.checkNotNullParameter(action, "action");
            this.primary = primary;
            this.action = action;
            this.icon = sDUIIcon;
            this.accessibility = str;
        }
    }

    /* compiled from: SDUITripsMenuItem.kt */
    @Metadata(m122959d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\n\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0087\b\u0018\u0000 \"2\u00020\u0001:\u0002#\"B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005B%\b\u0010\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\t\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\u0004\u0010\nJ'\u0010\u0013\u001a\u00020\u00102\u0006\u0010\u000b\u001a\u00020\u00002\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\u000eH\u0001¢\u0006\u0004\b\u0011\u0010\u0012J\u0010\u0010\u0014\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0014\u0010\u0015J\u001a\u0010\u0016\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u0002HÆ\u0001¢\u0006\u0004\b\u0016\u0010\u0017J\u0010\u0010\u0018\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0018\u0010\u0015J\u0010\u0010\u0019\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0019\u0010\u001aJ\u001a\u0010\u001e\u001a\u00020\u001d2\b\u0010\u001c\u001a\u0004\u0018\u00010\u001bHÖ\u0003¢\u0006\u0004\b\u001e\u0010\u001fR\u001a\u0010\u0003\u001a\u00020\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0003\u0010 \u001a\u0004\b!\u0010\u0015¨\u0006$"}, m122960d2 = {"Lcom/expedia/bookings/data/sdui/trips/SDUITripsMenuItem$TripsMenuListTitle;", "Lcom/expedia/bookings/data/sdui/trips/SDUITripsMenuItem;", "", "primary", "<init>", "(Ljava/lang/String;)V", "", "seen0", "Lrw3/s2;", "serializationConstructorMarker", "(ILjava/lang/String;Lrw3/s2;)V", "self", "Lqw3/d;", "output", "Lpw3/f;", "serialDesc", "", "write$Self$ExpediaBookings_release", "(Lcom/expedia/bookings/data/sdui/trips/SDUITripsMenuItem$TripsMenuListTitle;Lqw3/d;Lpw3/f;)V", "write$Self", "component1", "()Ljava/lang/String;", "copy", "(Ljava/lang/String;)Lcom/expedia/bookings/data/sdui/trips/SDUITripsMenuItem$TripsMenuListTitle;", "toString", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "getPrimary", "Companion", "$serializer", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    @InterfaceC56354o("TripsMenuListTitle")
    @InterfaceC56355p
    public static final /* data */ class TripsMenuListTitle extends SDUITripsMenuItem {

        /* renamed from: Companion, reason: from kotlin metadata */
        @NotNull
        public static final Companion INSTANCE = new Companion(null);

        @NotNull
        private final String primary;

        /* compiled from: SDUITripsMenuItem.kt */
        @Metadata(m122959d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, m122960d2 = {"Lcom/expedia/bookings/data/sdui/trips/SDUITripsMenuItem$TripsMenuListTitle$Companion;", "", "<init>", "()V", "Lnw3/d;", "Lcom/expedia/bookings/data/sdui/trips/SDUITripsMenuItem$TripsMenuListTitle;", "serializer", "()Lnw3/d;", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
        public static final class Companion {
            private Companion() {
            }

            @NotNull
            public final InterfaceC56343d<TripsMenuListTitle> serializer() {
                return SDUITripsMenuItem$TripsMenuListTitle$$serializer.INSTANCE;
            }

            public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public /* synthetic */ TripsMenuListTitle(int i14, String str, C66281s2 c66281s2) {
            super(i14, c66281s2);
            if (1 != (i14 & 1)) {
                C66206d2.m207664a(i14, 1, SDUITripsMenuItem$TripsMenuListTitle$$serializer.INSTANCE.getDescriptor());
            }
            this.primary = str;
        }

        public static /* synthetic */ TripsMenuListTitle copy$default(TripsMenuListTitle tripsMenuListTitle, String str, int i14, Object obj) {
            if ((i14 & 1) != 0) {
                str = tripsMenuListTitle.primary;
            }
            return tripsMenuListTitle.copy(str);
        }

        @JvmStatic
        public static final /* synthetic */ void write$Self$ExpediaBookings_release(TripsMenuListTitle self, InterfaceC63334d output, InterfaceC61517f serialDesc) {
            SDUITripsMenuItem.write$Self(self, output, serialDesc);
            output.mo196984w(serialDesc, 0, self.getPrimary());
        }

        @NotNull
        /* renamed from: component1, reason: from getter */
        public final String getPrimary() {
            return this.primary;
        }

        @NotNull
        public final TripsMenuListTitle copy(@NotNull String primary) {
            Intrinsics.checkNotNullParameter(primary, "primary");
            return new TripsMenuListTitle(primary);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof TripsMenuListTitle) && Intrinsics.m123810e(this.primary, ((TripsMenuListTitle) other).primary);
        }

        @Override // com.expedia.bookings.data.sdui.trips.SDUITripsMenuItem
        @NotNull
        public String getPrimary() {
            return this.primary;
        }

        public int hashCode() {
            return this.primary.hashCode();
        }

        @NotNull
        public String toString() {
            return "TripsMenuListTitle(primary=" + this.primary + ")";
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public TripsMenuListTitle(@NotNull String primary) {
            super(null);
            Intrinsics.checkNotNullParameter(primary, "primary");
            this.primary = primary;
        }
    }

    /* compiled from: SDUITripsMenuItem.kt */
    @Metadata(m122959d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\n\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0087\b\u0018\u0000 \"2\u00020\u0001:\u0002#\"B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005B%\b\u0010\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\t\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\u0004\u0010\nJ'\u0010\u0013\u001a\u00020\u00102\u0006\u0010\u000b\u001a\u00020\u00002\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\u000eH\u0001¢\u0006\u0004\b\u0011\u0010\u0012J\u0010\u0010\u0014\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0014\u0010\u0015J\u001a\u0010\u0016\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u0002HÆ\u0001¢\u0006\u0004\b\u0016\u0010\u0017J\u0010\u0010\u0018\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0018\u0010\u0015J\u0010\u0010\u0019\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0019\u0010\u001aJ\u001a\u0010\u001e\u001a\u00020\u001d2\b\u0010\u001c\u001a\u0004\u0018\u00010\u001bHÖ\u0003¢\u0006\u0004\b\u001e\u0010\u001fR\u001a\u0010\u0003\u001a\u00020\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0003\u0010 \u001a\u0004\b!\u0010\u0015¨\u0006$"}, m122960d2 = {"Lcom/expedia/bookings/data/sdui/trips/SDUITripsMenuItem$TripsMenuTitle;", "Lcom/expedia/bookings/data/sdui/trips/SDUITripsMenuItem;", "", "primary", "<init>", "(Ljava/lang/String;)V", "", "seen0", "Lrw3/s2;", "serializationConstructorMarker", "(ILjava/lang/String;Lrw3/s2;)V", "self", "Lqw3/d;", "output", "Lpw3/f;", "serialDesc", "", "write$Self$ExpediaBookings_release", "(Lcom/expedia/bookings/data/sdui/trips/SDUITripsMenuItem$TripsMenuTitle;Lqw3/d;Lpw3/f;)V", "write$Self", "component1", "()Ljava/lang/String;", "copy", "(Ljava/lang/String;)Lcom/expedia/bookings/data/sdui/trips/SDUITripsMenuItem$TripsMenuTitle;", "toString", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "getPrimary", "Companion", "$serializer", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    @InterfaceC56354o("TripsMenuTitle")
    @InterfaceC56355p
    public static final /* data */ class TripsMenuTitle extends SDUITripsMenuItem {

        /* renamed from: Companion, reason: from kotlin metadata */
        @NotNull
        public static final Companion INSTANCE = new Companion(null);

        @NotNull
        private final String primary;

        /* compiled from: SDUITripsMenuItem.kt */
        @Metadata(m122959d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, m122960d2 = {"Lcom/expedia/bookings/data/sdui/trips/SDUITripsMenuItem$TripsMenuTitle$Companion;", "", "<init>", "()V", "Lnw3/d;", "Lcom/expedia/bookings/data/sdui/trips/SDUITripsMenuItem$TripsMenuTitle;", "serializer", "()Lnw3/d;", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
        public static final class Companion {
            private Companion() {
            }

            @NotNull
            public final InterfaceC56343d<TripsMenuTitle> serializer() {
                return SDUITripsMenuItem$TripsMenuTitle$$serializer.INSTANCE;
            }

            public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public /* synthetic */ TripsMenuTitle(int i14, String str, C66281s2 c66281s2) {
            super(i14, c66281s2);
            if (1 != (i14 & 1)) {
                C66206d2.m207664a(i14, 1, SDUITripsMenuItem$TripsMenuTitle$$serializer.INSTANCE.getDescriptor());
            }
            this.primary = str;
        }

        public static /* synthetic */ TripsMenuTitle copy$default(TripsMenuTitle tripsMenuTitle, String str, int i14, Object obj) {
            if ((i14 & 1) != 0) {
                str = tripsMenuTitle.primary;
            }
            return tripsMenuTitle.copy(str);
        }

        @JvmStatic
        public static final /* synthetic */ void write$Self$ExpediaBookings_release(TripsMenuTitle self, InterfaceC63334d output, InterfaceC61517f serialDesc) {
            SDUITripsMenuItem.write$Self(self, output, serialDesc);
            output.mo196984w(serialDesc, 0, self.getPrimary());
        }

        @NotNull
        /* renamed from: component1, reason: from getter */
        public final String getPrimary() {
            return this.primary;
        }

        @NotNull
        public final TripsMenuTitle copy(@NotNull String primary) {
            Intrinsics.checkNotNullParameter(primary, "primary");
            return new TripsMenuTitle(primary);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof TripsMenuTitle) && Intrinsics.m123810e(this.primary, ((TripsMenuTitle) other).primary);
        }

        @Override // com.expedia.bookings.data.sdui.trips.SDUITripsMenuItem
        @NotNull
        public String getPrimary() {
            return this.primary;
        }

        public int hashCode() {
            return this.primary.hashCode();
        }

        @NotNull
        public String toString() {
            return "TripsMenuTitle(primary=" + this.primary + ")";
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public TripsMenuTitle(@NotNull String primary) {
            super(null);
            Intrinsics.checkNotNullParameter(primary, "primary");
            this.primary = primary;
        }
    }

    public /* synthetic */ SDUITripsMenuItem(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final /* synthetic */ InterfaceC56343d _init_$_anonymous_() {
        return new C56352m("com.expedia.bookings.data.sdui.trips.SDUITripsMenuItem", Reflection.m123839c(SDUITripsMenuItem.class), new KClass[]{Reflection.m123839c(TripsMenuItemToggle.class), Reflection.m123839c(TripsMenuListItem.class), Reflection.m123839c(TripsMenuListTitle.class), Reflection.m123839c(TripsMenuTitle.class)}, new InterfaceC56343d[]{SDUITripsMenuItem$TripsMenuItemToggle$$serializer.INSTANCE, SDUITripsMenuItem$TripsMenuListItem$$serializer.INSTANCE, SDUITripsMenuItem$TripsMenuListTitle$$serializer.INSTANCE, SDUITripsMenuItem$TripsMenuTitle$$serializer.INSTANCE}, new Annotation[0]);
    }

    @NotNull
    public abstract String getPrimary();

    private SDUITripsMenuItem() {
    }

    public /* synthetic */ SDUITripsMenuItem(int i14, C66281s2 c66281s2) {
    }

    @JvmStatic
    public static final /* synthetic */ void write$Self(SDUITripsMenuItem self, InterfaceC63334d output, InterfaceC61517f serialDesc) {
    }
}
