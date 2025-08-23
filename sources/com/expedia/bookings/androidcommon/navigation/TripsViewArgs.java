package com.expedia.bookings.androidcommon.navigation;

import com.expedia.bookings.androidcommon.navigation.TripsViewArgs;
import com.expedia.bookings.deeplink.DeepLinkConstants;
import com.expedia.flights.shared.FlightsConstants;
import com.expedia.search.utils.Key;
import java.lang.annotation.Annotation;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Metadata;
import kotlin.collections.C41077t;
import kotlin.jvm.JvmField;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KClass;
import nw3.C56352m;
import nw3.InterfaceC56343d;
import nw3.InterfaceC56355p;
import org.jetbrains.annotations.NotNull;
import ow3.C58471a;
import pw3.InterfaceC61517f;
import qw3.InterfaceC63334d;
import rw3.C66195b1;
import rw3.C66206d2;
import rw3.C66213f;
import rw3.C66281s2;
import rw3.C66296w0;
import rw3.C66302x2;

/* compiled from: TripsViewArgs.kt */
@Metadata(m122959d1 = {"\u0000\u0088\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0019\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b7\u0018\u0000 \u00112\u00020\u0001:\u0017\u0012\u0013\u0014\u0015\u0016\u0017\u0018\u0019\u001a\u001b\u001c\u001d\u001e\u001f !\"#$%&'\u0011B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003B\u001b\b\u0016\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\u0002\u0010\bJ'\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\t\u001a\u00020\u00002\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\fH\u0007¢\u0006\u0004\b\u000f\u0010\u0010\u0082\u0001\u0016()*+,-./0123456789:;<=¨\u0006>"}, m122960d2 = {"Lcom/expedia/bookings/androidcommon/navigation/TripsViewArgs;", "", "<init>", "()V", "", "seen0", "Lrw3/s2;", "serializationConstructorMarker", "(ILrw3/s2;)V", "self", "Lqw3/d;", "output", "Lpw3/f;", "serialDesc", "", "write$Self", "(Lcom/expedia/bookings/androidcommon/navigation/TripsViewArgs;Lqw3/d;Lpw3/f;)V", "Companion", "Trips", "TripsModal", "Filtered", "UpcomingAndPotential", "Potential", "Overview", "ItemDetails", "ManageBooking", "RideShare", "PricingRewards", "PostAncillary", "ItemVoucher", "ItemEssentialInfo", "ItemManageGuests", "Invite", "SearchBooking", "SearchBookingResult", "FindItinNumber", "FindItinNumberResult", "TripItineary", "TripAssist", "TripInviteDrawer", "Lcom/expedia/bookings/androidcommon/navigation/TripsViewArgs$Filtered;", "Lcom/expedia/bookings/androidcommon/navigation/TripsViewArgs$FindItinNumber;", "Lcom/expedia/bookings/androidcommon/navigation/TripsViewArgs$FindItinNumberResult;", "Lcom/expedia/bookings/androidcommon/navigation/TripsViewArgs$Invite;", "Lcom/expedia/bookings/androidcommon/navigation/TripsViewArgs$ItemDetails;", "Lcom/expedia/bookings/androidcommon/navigation/TripsViewArgs$ItemEssentialInfo;", "Lcom/expedia/bookings/androidcommon/navigation/TripsViewArgs$ItemManageGuests;", "Lcom/expedia/bookings/androidcommon/navigation/TripsViewArgs$ItemVoucher;", "Lcom/expedia/bookings/androidcommon/navigation/TripsViewArgs$ManageBooking;", "Lcom/expedia/bookings/androidcommon/navigation/TripsViewArgs$Overview;", "Lcom/expedia/bookings/androidcommon/navigation/TripsViewArgs$PostAncillary;", "Lcom/expedia/bookings/androidcommon/navigation/TripsViewArgs$Potential;", "Lcom/expedia/bookings/androidcommon/navigation/TripsViewArgs$PricingRewards;", "Lcom/expedia/bookings/androidcommon/navigation/TripsViewArgs$RideShare;", "Lcom/expedia/bookings/androidcommon/navigation/TripsViewArgs$SearchBooking;", "Lcom/expedia/bookings/androidcommon/navigation/TripsViewArgs$SearchBookingResult;", "Lcom/expedia/bookings/androidcommon/navigation/TripsViewArgs$TripAssist;", "Lcom/expedia/bookings/androidcommon/navigation/TripsViewArgs$TripInviteDrawer;", "Lcom/expedia/bookings/androidcommon/navigation/TripsViewArgs$TripItineary;", "Lcom/expedia/bookings/androidcommon/navigation/TripsViewArgs$Trips;", "Lcom/expedia/bookings/androidcommon/navigation/TripsViewArgs$TripsModal;", "Lcom/expedia/bookings/androidcommon/navigation/TripsViewArgs$UpcomingAndPotential;", "AndroidCommon_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@InterfaceC56355p
/* loaded from: classes3.dex */
public abstract class TripsViewArgs {
    public static final int $stable = 0;

    /* renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    @NotNull
    private static final Lazy<InterfaceC56343d<Object>> $cachedSerializer$delegate = LazyKt__LazyJVMKt.m122955a(LazyThreadSafetyMode.f159890e, new Function0() { // from class: j63.j
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return TripsViewArgs._init_$_anonymous_();
        }
    });

    /* compiled from: TripsViewArgs.kt */
    @Metadata(m122959d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0087\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, m122960d2 = {"Lcom/expedia/bookings/androidcommon/navigation/TripsViewArgs$Companion;", "", "<init>", "()V", "Lnw3/d;", "Lcom/expedia/bookings/androidcommon/navigation/TripsViewArgs;", "serializer", "()Lnw3/d;", "AndroidCommon_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final class Companion {
        private Companion() {
        }

        private final /* synthetic */ InterfaceC56343d get$cachedSerializer() {
            return (InterfaceC56343d) TripsViewArgs.$cachedSerializer$delegate.getValue();
        }

        @NotNull
        public final InterfaceC56343d<TripsViewArgs> serializer() {
            return get$cachedSerializer();
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    /* compiled from: TripsViewArgs.kt */
    @Metadata(m122959d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\n\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0087\b\u0018\u0000 \"2\u00020\u0001:\u0002#\"B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005B%\b\u0010\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\t\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\u0004\u0010\nJ'\u0010\u0013\u001a\u00020\u00102\u0006\u0010\u000b\u001a\u00020\u00002\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\u000eH\u0001¢\u0006\u0004\b\u0011\u0010\u0012J\u0010\u0010\u0014\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0014\u0010\u0015J\u001a\u0010\u0016\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u0002HÆ\u0001¢\u0006\u0004\b\u0016\u0010\u0017J\u0010\u0010\u0018\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0018\u0010\u0015J\u0010\u0010\u0019\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0019\u0010\u001aJ\u001a\u0010\u001e\u001a\u00020\u001d2\b\u0010\u001c\u001a\u0004\u0018\u00010\u001bHÖ\u0003¢\u0006\u0004\b\u001e\u0010\u001fR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010 \u001a\u0004\b!\u0010\u0015¨\u0006$"}, m122960d2 = {"Lcom/expedia/bookings/androidcommon/navigation/TripsViewArgs$Filtered;", "Lcom/expedia/bookings/androidcommon/navigation/TripsViewArgs;", "", "filter", "<init>", "(Ljava/lang/String;)V", "", "seen0", "Lrw3/s2;", "serializationConstructorMarker", "(ILjava/lang/String;Lrw3/s2;)V", "self", "Lqw3/d;", "output", "Lpw3/f;", "serialDesc", "", "write$Self$AndroidCommon_release", "(Lcom/expedia/bookings/androidcommon/navigation/TripsViewArgs$Filtered;Lqw3/d;Lpw3/f;)V", "write$Self", "component1", "()Ljava/lang/String;", "copy", "(Ljava/lang/String;)Lcom/expedia/bookings/androidcommon/navigation/TripsViewArgs$Filtered;", "toString", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "getFilter", "Companion", "$serializer", "AndroidCommon_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    @InterfaceC56355p
    public static final /* data */ class Filtered extends TripsViewArgs {
        public static final int $stable = 0;

        /* renamed from: Companion, reason: from kotlin metadata */
        @NotNull
        public static final Companion INSTANCE = new Companion(null);

        @NotNull
        private final String filter;

        /* compiled from: TripsViewArgs.kt */
        @Metadata(m122959d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0087\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, m122960d2 = {"Lcom/expedia/bookings/androidcommon/navigation/TripsViewArgs$Filtered$Companion;", "", "<init>", "()V", "Lnw3/d;", "Lcom/expedia/bookings/androidcommon/navigation/TripsViewArgs$Filtered;", "serializer", "()Lnw3/d;", "AndroidCommon_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
        public static final class Companion {
            private Companion() {
            }

            @NotNull
            public final InterfaceC56343d<Filtered> serializer() {
                return TripsViewArgs$Filtered$$serializer.INSTANCE;
            }

            public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public /* synthetic */ Filtered(int i14, String str, C66281s2 c66281s2) {
            super(i14, c66281s2);
            if (1 != (i14 & 1)) {
                C66206d2.m207664a(i14, 1, TripsViewArgs$Filtered$$serializer.INSTANCE.getDescriptor());
            }
            this.filter = str;
        }

        public static /* synthetic */ Filtered copy$default(Filtered filtered, String str, int i14, Object obj) {
            if ((i14 & 1) != 0) {
                str = filtered.filter;
            }
            return filtered.copy(str);
        }

        @JvmStatic
        public static final /* synthetic */ void write$Self$AndroidCommon_release(Filtered self, InterfaceC63334d output, InterfaceC61517f serialDesc) {
            TripsViewArgs.write$Self(self, output, serialDesc);
            output.mo196984w(serialDesc, 0, self.filter);
        }

        @NotNull
        /* renamed from: component1, reason: from getter */
        public final String getFilter() {
            return this.filter;
        }

        @NotNull
        public final Filtered copy(@NotNull String filter) {
            Intrinsics.checkNotNullParameter(filter, "filter");
            return new Filtered(filter);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof Filtered) && Intrinsics.m123810e(this.filter, ((Filtered) other).filter);
        }

        @NotNull
        public final String getFilter() {
            return this.filter;
        }

        public int hashCode() {
            return this.filter.hashCode();
        }

        @NotNull
        public String toString() {
            return "Filtered(filter=" + this.filter + ")";
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Filtered(@NotNull String filter) {
            super(null);
            Intrinsics.checkNotNullParameter(filter, "filter");
            this.filter = filter;
        }
    }

    /* compiled from: TripsViewArgs.kt */
    @Metadata(m122959d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\n\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0087\b\u0018\u0000 \"2\u00020\u0001:\u0002#\"B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005B%\b\u0010\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\t\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\u0004\u0010\nJ'\u0010\u0013\u001a\u00020\u00102\u0006\u0010\u000b\u001a\u00020\u00002\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\u000eH\u0001¢\u0006\u0004\b\u0011\u0010\u0012J\u0010\u0010\u0014\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0014\u0010\u0015J\u001a\u0010\u0016\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u0002HÆ\u0001¢\u0006\u0004\b\u0016\u0010\u0017J\u0010\u0010\u0018\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0018\u0010\u0015J\u0010\u0010\u0019\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0019\u0010\u001aJ\u001a\u0010\u001e\u001a\u00020\u001d2\b\u0010\u001c\u001a\u0004\u0018\u00010\u001bHÖ\u0003¢\u0006\u0004\b\u001e\u0010\u001fR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010 \u001a\u0004\b!\u0010\u0015¨\u0006$"}, m122960d2 = {"Lcom/expedia/bookings/androidcommon/navigation/TripsViewArgs$FindItinNumber;", "Lcom/expedia/bookings/androidcommon/navigation/TripsViewArgs;", "", "viewType", "<init>", "(Ljava/lang/String;)V", "", "seen0", "Lrw3/s2;", "serializationConstructorMarker", "(ILjava/lang/String;Lrw3/s2;)V", "self", "Lqw3/d;", "output", "Lpw3/f;", "serialDesc", "", "write$Self$AndroidCommon_release", "(Lcom/expedia/bookings/androidcommon/navigation/TripsViewArgs$FindItinNumber;Lqw3/d;Lpw3/f;)V", "write$Self", "component1", "()Ljava/lang/String;", "copy", "(Ljava/lang/String;)Lcom/expedia/bookings/androidcommon/navigation/TripsViewArgs$FindItinNumber;", "toString", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "getViewType", "Companion", "$serializer", "AndroidCommon_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    @InterfaceC56355p
    public static final /* data */ class FindItinNumber extends TripsViewArgs {
        public static final int $stable = 0;

        /* renamed from: Companion, reason: from kotlin metadata */
        @NotNull
        public static final Companion INSTANCE = new Companion(null);

        @NotNull
        private final String viewType;

        /* compiled from: TripsViewArgs.kt */
        @Metadata(m122959d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0087\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, m122960d2 = {"Lcom/expedia/bookings/androidcommon/navigation/TripsViewArgs$FindItinNumber$Companion;", "", "<init>", "()V", "Lnw3/d;", "Lcom/expedia/bookings/androidcommon/navigation/TripsViewArgs$FindItinNumber;", "serializer", "()Lnw3/d;", "AndroidCommon_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
        public static final class Companion {
            private Companion() {
            }

            @NotNull
            public final InterfaceC56343d<FindItinNumber> serializer() {
                return TripsViewArgs$FindItinNumber$$serializer.INSTANCE;
            }

            public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public /* synthetic */ FindItinNumber(int i14, String str, C66281s2 c66281s2) {
            super(i14, c66281s2);
            if (1 != (i14 & 1)) {
                C66206d2.m207664a(i14, 1, TripsViewArgs$FindItinNumber$$serializer.INSTANCE.getDescriptor());
            }
            this.viewType = str;
        }

        public static /* synthetic */ FindItinNumber copy$default(FindItinNumber findItinNumber, String str, int i14, Object obj) {
            if ((i14 & 1) != 0) {
                str = findItinNumber.viewType;
            }
            return findItinNumber.copy(str);
        }

        @JvmStatic
        public static final /* synthetic */ void write$Self$AndroidCommon_release(FindItinNumber self, InterfaceC63334d output, InterfaceC61517f serialDesc) {
            TripsViewArgs.write$Self(self, output, serialDesc);
            output.mo196984w(serialDesc, 0, self.viewType);
        }

        @NotNull
        /* renamed from: component1, reason: from getter */
        public final String getViewType() {
            return this.viewType;
        }

        @NotNull
        public final FindItinNumber copy(@NotNull String viewType) {
            Intrinsics.checkNotNullParameter(viewType, "viewType");
            return new FindItinNumber(viewType);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof FindItinNumber) && Intrinsics.m123810e(this.viewType, ((FindItinNumber) other).viewType);
        }

        @NotNull
        public final String getViewType() {
            return this.viewType;
        }

        public int hashCode() {
            return this.viewType.hashCode();
        }

        @NotNull
        public String toString() {
            return "FindItinNumber(viewType=" + this.viewType + ")";
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public FindItinNumber(@NotNull String viewType) {
            super(null);
            Intrinsics.checkNotNullParameter(viewType, "viewType");
            this.viewType = viewType;
        }
    }

    /* compiled from: TripsViewArgs.kt */
    @Metadata(m122959d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0000\n\u0002\u0010$\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u000e\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\r\b\u0087\b\u0018\u0000 02\u00020\u0001:\u000210B1\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00020\u0004\u0012\u0012\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00020\u0006¢\u0006\u0004\b\b\u0010\tBK\b\u0010\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\u000e\u0010\u0005\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u0004\u0012\u0014\u0010\u0007\u001a\u0010\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u0006\u0012\b\u0010\r\u001a\u0004\u0018\u00010\f¢\u0006\u0004\b\b\u0010\u000eJ'\u0010\u0017\u001a\u00020\u00142\u0006\u0010\u000f\u001a\u00020\u00002\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0013\u001a\u00020\u0012H\u0001¢\u0006\u0004\b\u0015\u0010\u0016J\u0010\u0010\u0018\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0018\u0010\u0019J\u0016\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00020\u0004HÆ\u0003¢\u0006\u0004\b\u001a\u0010\u001bJ\u001c\u0010\u001c\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00020\u0006HÆ\u0003¢\u0006\u0004\b\u001c\u0010\u001dJ@\u0010\u001e\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\u000e\b\u0002\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00020\u00042\u0014\b\u0002\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00020\u0006HÆ\u0001¢\u0006\u0004\b\u001e\u0010\u001fJ\u0010\u0010 \u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b \u0010\u0019J\u0010\u0010!\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b!\u0010\"J\u001a\u0010&\u001a\u00020%2\b\u0010$\u001a\u0004\u0018\u00010#HÖ\u0003¢\u0006\u0004\b&\u0010'R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010(\u001a\u0004\b)\u0010\u0019R\u001d\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010*\u001a\u0004\b+\u0010\u001bR.\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00020\u00068\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0007\u0010,\u001a\u0004\b-\u0010\u001d\"\u0004\b.\u0010/¨\u00062"}, m122960d2 = {"Lcom/expedia/bookings/androidcommon/navigation/TripsViewArgs$FindItinNumberResult;", "Lcom/expedia/bookings/androidcommon/navigation/TripsViewArgs;", "", "viewType", "", "inputIds", "", "inputs", "<init>", "(Ljava/lang/String;Ljava/util/List;Ljava/util/Map;)V", "", "seen0", "Lrw3/s2;", "serializationConstructorMarker", "(ILjava/lang/String;Ljava/util/List;Ljava/util/Map;Lrw3/s2;)V", "self", "Lqw3/d;", "output", "Lpw3/f;", "serialDesc", "", "write$Self$AndroidCommon_release", "(Lcom/expedia/bookings/androidcommon/navigation/TripsViewArgs$FindItinNumberResult;Lqw3/d;Lpw3/f;)V", "write$Self", "component1", "()Ljava/lang/String;", "component2", "()Ljava/util/List;", "component3", "()Ljava/util/Map;", "copy", "(Ljava/lang/String;Ljava/util/List;Ljava/util/Map;)Lcom/expedia/bookings/androidcommon/navigation/TripsViewArgs$FindItinNumberResult;", "toString", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "getViewType", "Ljava/util/List;", "getInputIds", "Ljava/util/Map;", "getInputs", "setInputs", "(Ljava/util/Map;)V", "Companion", "$serializer", "AndroidCommon_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    @InterfaceC56355p
    public static final /* data */ class FindItinNumberResult extends TripsViewArgs {

        @JvmField
        @NotNull
        private static final InterfaceC56343d<Object>[] $childSerializers;

        @NotNull
        private final List<String> inputIds;

        @NotNull
        private Map<String, String> inputs;

        @NotNull
        private final String viewType;

        /* renamed from: Companion, reason: from kotlin metadata */
        @NotNull
        public static final Companion INSTANCE = new Companion(null);
        public static final int $stable = 8;

        /* compiled from: TripsViewArgs.kt */
        @Metadata(m122959d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0087\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, m122960d2 = {"Lcom/expedia/bookings/androidcommon/navigation/TripsViewArgs$FindItinNumberResult$Companion;", "", "<init>", "()V", "Lnw3/d;", "Lcom/expedia/bookings/androidcommon/navigation/TripsViewArgs$FindItinNumberResult;", "serializer", "()Lnw3/d;", "AndroidCommon_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
        public static final class Companion {
            private Companion() {
            }

            @NotNull
            public final InterfaceC56343d<FindItinNumberResult> serializer() {
                return TripsViewArgs$FindItinNumberResult$$serializer.INSTANCE;
            }

            public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }
        }

        static {
            C66302x2 c66302x2 = C66302x2.f265857a;
            $childSerializers = new InterfaceC56343d[]{null, new C66213f(c66302x2), new C66195b1(c66302x2, c66302x2)};
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public /* synthetic */ FindItinNumberResult(int i14, String str, List list, Map map, C66281s2 c66281s2) {
            super(i14, c66281s2);
            if (7 != (i14 & 7)) {
                C66206d2.m207664a(i14, 7, TripsViewArgs$FindItinNumberResult$$serializer.INSTANCE.getDescriptor());
            }
            this.viewType = str;
            this.inputIds = list;
            this.inputs = map;
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ FindItinNumberResult copy$default(FindItinNumberResult findItinNumberResult, String str, List list, Map map, int i14, Object obj) {
            if ((i14 & 1) != 0) {
                str = findItinNumberResult.viewType;
            }
            if ((i14 & 2) != 0) {
                list = findItinNumberResult.inputIds;
            }
            if ((i14 & 4) != 0) {
                map = findItinNumberResult.inputs;
            }
            return findItinNumberResult.copy(str, list, map);
        }

        @JvmStatic
        public static final /* synthetic */ void write$Self$AndroidCommon_release(FindItinNumberResult self, InterfaceC63334d output, InterfaceC61517f serialDesc) {
            TripsViewArgs.write$Self(self, output, serialDesc);
            InterfaceC56343d<Object>[] interfaceC56343dArr = $childSerializers;
            output.mo196984w(serialDesc, 0, self.viewType);
            output.mo196976o(serialDesc, 1, interfaceC56343dArr[1], self.inputIds);
            output.mo196976o(serialDesc, 2, interfaceC56343dArr[2], self.inputs);
        }

        @NotNull
        /* renamed from: component1, reason: from getter */
        public final String getViewType() {
            return this.viewType;
        }

        @NotNull
        public final List<String> component2() {
            return this.inputIds;
        }

        @NotNull
        public final Map<String, String> component3() {
            return this.inputs;
        }

        @NotNull
        public final FindItinNumberResult copy(@NotNull String viewType, @NotNull List<String> inputIds, @NotNull Map<String, String> inputs) {
            Intrinsics.checkNotNullParameter(viewType, "viewType");
            Intrinsics.checkNotNullParameter(inputIds, "inputIds");
            Intrinsics.checkNotNullParameter(inputs, "inputs");
            return new FindItinNumberResult(viewType, inputIds, inputs);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof FindItinNumberResult)) {
                return false;
            }
            FindItinNumberResult findItinNumberResult = (FindItinNumberResult) other;
            return Intrinsics.m123810e(this.viewType, findItinNumberResult.viewType) && Intrinsics.m123810e(this.inputIds, findItinNumberResult.inputIds) && Intrinsics.m123810e(this.inputs, findItinNumberResult.inputs);
        }

        @NotNull
        public final List<String> getInputIds() {
            return this.inputIds;
        }

        @NotNull
        public final Map<String, String> getInputs() {
            return this.inputs;
        }

        @NotNull
        public final String getViewType() {
            return this.viewType;
        }

        public int hashCode() {
            return (((this.viewType.hashCode() * 31) + this.inputIds.hashCode()) * 31) + this.inputs.hashCode();
        }

        public final void setInputs(@NotNull Map<String, String> map) {
            Intrinsics.checkNotNullParameter(map, "<set-?>");
            this.inputs = map;
        }

        @NotNull
        public String toString() {
            return "FindItinNumberResult(viewType=" + this.viewType + ", inputIds=" + this.inputIds + ", inputs=" + this.inputs + ")";
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public FindItinNumberResult(@NotNull String viewType, @NotNull List<String> inputIds, @NotNull Map<String, String> inputs) {
            super(null);
            Intrinsics.checkNotNullParameter(viewType, "viewType");
            Intrinsics.checkNotNullParameter(inputIds, "inputIds");
            Intrinsics.checkNotNullParameter(inputs, "inputs");
            this.viewType = viewType;
            this.inputIds = inputIds;
            this.inputs = inputs;
        }
    }

    /* compiled from: TripsViewArgs.kt */
    @Metadata(m122959d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\f\n\u0002\u0010\u0000\n\u0002\b\n\b\u0087\b\u0018\u0000 '2\u00020\u0001:\u0002('B\u0019\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007B-\b\u0010\u0012\u0006\u0010\t\u001a\u00020\b\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\n¢\u0006\u0004\b\u0006\u0010\fJ'\u0010\u0015\u001a\u00020\u00122\u0006\u0010\r\u001a\u00020\u00002\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0011\u001a\u00020\u0010H\u0001¢\u0006\u0004\b\u0013\u0010\u0014J\u0010\u0010\u0016\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0016\u0010\u0017J\u0010\u0010\u0018\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\u0018\u0010\u0019J$\u0010\u001a\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u0004HÆ\u0001¢\u0006\u0004\b\u001a\u0010\u001bJ\u0010\u0010\u001c\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u001c\u0010\u0017J\u0010\u0010\u001d\u001a\u00020\bHÖ\u0001¢\u0006\u0004\b\u001d\u0010\u001eJ\u001a\u0010!\u001a\u00020\u00042\b\u0010 \u001a\u0004\u0018\u00010\u001fHÖ\u0003¢\u0006\u0004\b!\u0010\"R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010#\u001a\u0004\b$\u0010\u0017R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010%\u001a\u0004\b&\u0010\u0019¨\u0006)"}, m122960d2 = {"Lcom/expedia/bookings/androidcommon/navigation/TripsViewArgs$Invite;", "Lcom/expedia/bookings/androidcommon/navigation/TripsViewArgs;", "", "inviteId", "", DeepLinkConstants.TRIPS_PENDING_INVITE, "<init>", "(Ljava/lang/String;Z)V", "", "seen0", "Lrw3/s2;", "serializationConstructorMarker", "(ILjava/lang/String;ZLrw3/s2;)V", "self", "Lqw3/d;", "output", "Lpw3/f;", "serialDesc", "", "write$Self$AndroidCommon_release", "(Lcom/expedia/bookings/androidcommon/navigation/TripsViewArgs$Invite;Lqw3/d;Lpw3/f;)V", "write$Self", "component1", "()Ljava/lang/String;", "component2", "()Z", "copy", "(Ljava/lang/String;Z)Lcom/expedia/bookings/androidcommon/navigation/TripsViewArgs$Invite;", "toString", "hashCode", "()I", "", "other", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "getInviteId", "Z", "getPendingInvite", "Companion", "$serializer", "AndroidCommon_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    @InterfaceC56355p
    public static final /* data */ class Invite extends TripsViewArgs {
        public static final int $stable = 0;

        /* renamed from: Companion, reason: from kotlin metadata */
        @NotNull
        public static final Companion INSTANCE = new Companion(null);

        @NotNull
        private final String inviteId;
        private final boolean pendingInvite;

        /* compiled from: TripsViewArgs.kt */
        @Metadata(m122959d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0087\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, m122960d2 = {"Lcom/expedia/bookings/androidcommon/navigation/TripsViewArgs$Invite$Companion;", "", "<init>", "()V", "Lnw3/d;", "Lcom/expedia/bookings/androidcommon/navigation/TripsViewArgs$Invite;", "serializer", "()Lnw3/d;", "AndroidCommon_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
        public static final class Companion {
            private Companion() {
            }

            @NotNull
            public final InterfaceC56343d<Invite> serializer() {
                return TripsViewArgs$Invite$$serializer.INSTANCE;
            }

            public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public /* synthetic */ Invite(int i14, String str, boolean z14, C66281s2 c66281s2) {
            super(i14, c66281s2);
            if (1 != (i14 & 1)) {
                C66206d2.m207664a(i14, 1, TripsViewArgs$Invite$$serializer.INSTANCE.getDescriptor());
            }
            this.inviteId = str;
            if ((i14 & 2) == 0) {
                this.pendingInvite = false;
            } else {
                this.pendingInvite = z14;
            }
        }

        public static /* synthetic */ Invite copy$default(Invite invite, String str, boolean z14, int i14, Object obj) {
            if ((i14 & 1) != 0) {
                str = invite.inviteId;
            }
            if ((i14 & 2) != 0) {
                z14 = invite.pendingInvite;
            }
            return invite.copy(str, z14);
        }

        @JvmStatic
        public static final /* synthetic */ void write$Self$AndroidCommon_release(Invite self, InterfaceC63334d output, InterfaceC61517f serialDesc) {
            TripsViewArgs.write$Self(self, output, serialDesc);
            output.mo196984w(serialDesc, 0, self.inviteId);
            if (output.mo196960F(serialDesc, 1) || self.pendingInvite) {
                output.mo196970i(serialDesc, 1, self.pendingInvite);
            }
        }

        @NotNull
        /* renamed from: component1, reason: from getter */
        public final String getInviteId() {
            return this.inviteId;
        }

        /* renamed from: component2, reason: from getter */
        public final boolean getPendingInvite() {
            return this.pendingInvite;
        }

        @NotNull
        public final Invite copy(@NotNull String inviteId, boolean pendingInvite) {
            Intrinsics.checkNotNullParameter(inviteId, "inviteId");
            return new Invite(inviteId, pendingInvite);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Invite)) {
                return false;
            }
            Invite invite = (Invite) other;
            return Intrinsics.m123810e(this.inviteId, invite.inviteId) && this.pendingInvite == invite.pendingInvite;
        }

        @NotNull
        public final String getInviteId() {
            return this.inviteId;
        }

        public final boolean getPendingInvite() {
            return this.pendingInvite;
        }

        public int hashCode() {
            return (this.inviteId.hashCode() * 31) + Boolean.hashCode(this.pendingInvite);
        }

        @NotNull
        public String toString() {
            return "Invite(inviteId=" + this.inviteId + ", pendingInvite=" + this.pendingInvite + ")";
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Invite(@NotNull String inviteId, boolean z14) {
            super(null);
            Intrinsics.checkNotNullParameter(inviteId, "inviteId");
            this.inviteId = inviteId;
            this.pendingInvite = z14;
        }

        public /* synthetic */ Invite(String str, boolean z14, int i14, DefaultConstructorMarker defaultConstructorMarker) {
            this(str, (i14 & 2) != 0 ? false : z14);
        }
    }

    /* compiled from: TripsViewArgs.kt */
    @Metadata(m122959d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010 \n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u000f\n\u0002\u0010\u0000\n\u0002\b\r\b\u0087\b\u0018\u0000 02\u00020\u0001:\u000210B3\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0010\b\u0002\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u0005\u0012\b\b\u0002\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nBG\b\u0010\u0012\u0006\u0010\f\u001a\u00020\u000b\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\u000e\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\b\u0010\u000e\u001a\u0004\u0018\u00010\r¢\u0006\u0004\b\t\u0010\u000fJ'\u0010\u0018\u001a\u00020\u00152\u0006\u0010\u0010\u001a\u00020\u00002\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0014\u001a\u00020\u0013H\u0001¢\u0006\u0004\b\u0016\u0010\u0017J\u0010\u0010\u0019\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0019\u0010\u001aJ\u0010\u0010\u001b\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u001b\u0010\u001aJ\u0018\u0010\u001c\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u0005HÆ\u0003¢\u0006\u0004\b\u001c\u0010\u001dJ\u0010\u0010\u001e\u001a\u00020\u0007HÆ\u0003¢\u0006\u0004\b\u001e\u0010\u001fJ@\u0010 \u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0004\u001a\u00020\u00022\u0010\b\u0002\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u00052\b\b\u0002\u0010\b\u001a\u00020\u0007HÆ\u0001¢\u0006\u0004\b \u0010!J\u0010\u0010\"\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\"\u0010\u001aJ\u0010\u0010#\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b#\u0010$J\u001a\u0010'\u001a\u00020\u00072\b\u0010&\u001a\u0004\u0018\u00010%HÖ\u0003¢\u0006\u0004\b'\u0010(R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010)\u001a\u0004\b*\u0010\u001aR\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0004\u0010)\u001a\u0004\b+\u0010\u001aR\u001f\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u00058\u0006¢\u0006\f\n\u0004\b\u0006\u0010,\u001a\u0004\b-\u0010\u001dR\u0017\u0010\b\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\b\b\u0010.\u001a\u0004\b/\u0010\u001f¨\u00062"}, m122960d2 = {"Lcom/expedia/bookings/androidcommon/navigation/TripsViewArgs$ItemDetails;", "Lcom/expedia/bookings/androidcommon/navigation/TripsViewArgs;", "", "tripViewId", "itemId", "", "segments", "", "showConfirmationView", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Z)V", "", "seen0", "Lrw3/s2;", "serializationConstructorMarker", "(ILjava/lang/String;Ljava/lang/String;Ljava/util/List;ZLrw3/s2;)V", "self", "Lqw3/d;", "output", "Lpw3/f;", "serialDesc", "", "write$Self$AndroidCommon_release", "(Lcom/expedia/bookings/androidcommon/navigation/TripsViewArgs$ItemDetails;Lqw3/d;Lpw3/f;)V", "write$Self", "component1", "()Ljava/lang/String;", "component2", "component3", "()Ljava/util/List;", "component4", "()Z", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Z)Lcom/expedia/bookings/androidcommon/navigation/TripsViewArgs$ItemDetails;", "toString", "hashCode", "()I", "", "other", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "getTripViewId", "getItemId", "Ljava/util/List;", "getSegments", "Z", "getShowConfirmationView", "Companion", "$serializer", "AndroidCommon_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    @InterfaceC56355p
    public static final /* data */ class ItemDetails extends TripsViewArgs {

        @NotNull
        private final String itemId;
        private final List<String> segments;
        private final boolean showConfirmationView;

        @NotNull
        private final String tripViewId;

        /* renamed from: Companion, reason: from kotlin metadata */
        @NotNull
        public static final Companion INSTANCE = new Companion(null);
        public static final int $stable = 8;

        @JvmField
        @NotNull
        private static final InterfaceC56343d<Object>[] $childSerializers = {null, null, new C66213f(C66302x2.f265857a), null};

        /* compiled from: TripsViewArgs.kt */
        @Metadata(m122959d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0087\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, m122960d2 = {"Lcom/expedia/bookings/androidcommon/navigation/TripsViewArgs$ItemDetails$Companion;", "", "<init>", "()V", "Lnw3/d;", "Lcom/expedia/bookings/androidcommon/navigation/TripsViewArgs$ItemDetails;", "serializer", "()Lnw3/d;", "AndroidCommon_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
        public static final class Companion {
            private Companion() {
            }

            @NotNull
            public final InterfaceC56343d<ItemDetails> serializer() {
                return TripsViewArgs$ItemDetails$$serializer.INSTANCE;
            }

            public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public /* synthetic */ ItemDetails(int i14, String str, String str2, List list, boolean z14, C66281s2 c66281s2) {
            super(i14, c66281s2);
            if (3 != (i14 & 3)) {
                C66206d2.m207664a(i14, 3, TripsViewArgs$ItemDetails$$serializer.INSTANCE.getDescriptor());
            }
            this.tripViewId = str;
            this.itemId = str2;
            if ((i14 & 4) == 0) {
                this.segments = null;
            } else {
                this.segments = list;
            }
            if ((i14 & 8) == 0) {
                this.showConfirmationView = false;
            } else {
                this.showConfirmationView = z14;
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ ItemDetails copy$default(ItemDetails itemDetails, String str, String str2, List list, boolean z14, int i14, Object obj) {
            if ((i14 & 1) != 0) {
                str = itemDetails.tripViewId;
            }
            if ((i14 & 2) != 0) {
                str2 = itemDetails.itemId;
            }
            if ((i14 & 4) != 0) {
                list = itemDetails.segments;
            }
            if ((i14 & 8) != 0) {
                z14 = itemDetails.showConfirmationView;
            }
            return itemDetails.copy(str, str2, list, z14);
        }

        @JvmStatic
        public static final /* synthetic */ void write$Self$AndroidCommon_release(ItemDetails self, InterfaceC63334d output, InterfaceC61517f serialDesc) {
            TripsViewArgs.write$Self(self, output, serialDesc);
            InterfaceC56343d<Object>[] interfaceC56343dArr = $childSerializers;
            output.mo196984w(serialDesc, 0, self.tripViewId);
            output.mo196984w(serialDesc, 1, self.itemId);
            if (output.mo196960F(serialDesc, 2) || self.segments != null) {
                output.mo196987z(serialDesc, 2, interfaceC56343dArr[2], self.segments);
            }
            if (output.mo196960F(serialDesc, 3) || self.showConfirmationView) {
                output.mo196970i(serialDesc, 3, self.showConfirmationView);
            }
        }

        @NotNull
        /* renamed from: component1, reason: from getter */
        public final String getTripViewId() {
            return this.tripViewId;
        }

        @NotNull
        /* renamed from: component2, reason: from getter */
        public final String getItemId() {
            return this.itemId;
        }

        public final List<String> component3() {
            return this.segments;
        }

        /* renamed from: component4, reason: from getter */
        public final boolean getShowConfirmationView() {
            return this.showConfirmationView;
        }

        @NotNull
        public final ItemDetails copy(@NotNull String tripViewId, @NotNull String itemId, List<String> segments, boolean showConfirmationView) {
            Intrinsics.checkNotNullParameter(tripViewId, "tripViewId");
            Intrinsics.checkNotNullParameter(itemId, "itemId");
            return new ItemDetails(tripViewId, itemId, segments, showConfirmationView);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof ItemDetails)) {
                return false;
            }
            ItemDetails itemDetails = (ItemDetails) other;
            return Intrinsics.m123810e(this.tripViewId, itemDetails.tripViewId) && Intrinsics.m123810e(this.itemId, itemDetails.itemId) && Intrinsics.m123810e(this.segments, itemDetails.segments) && this.showConfirmationView == itemDetails.showConfirmationView;
        }

        @NotNull
        public final String getItemId() {
            return this.itemId;
        }

        public final List<String> getSegments() {
            return this.segments;
        }

        public final boolean getShowConfirmationView() {
            return this.showConfirmationView;
        }

        @NotNull
        public final String getTripViewId() {
            return this.tripViewId;
        }

        public int hashCode() {
            int iHashCode = ((this.tripViewId.hashCode() * 31) + this.itemId.hashCode()) * 31;
            List<String> list = this.segments;
            return ((iHashCode + (list == null ? 0 : list.hashCode())) * 31) + Boolean.hashCode(this.showConfirmationView);
        }

        @NotNull
        public String toString() {
            return "ItemDetails(tripViewId=" + this.tripViewId + ", itemId=" + this.itemId + ", segments=" + this.segments + ", showConfirmationView=" + this.showConfirmationView + ")";
        }

        public /* synthetic */ ItemDetails(String str, String str2, List list, boolean z14, int i14, DefaultConstructorMarker defaultConstructorMarker) {
            this(str, str2, (i14 & 4) != 0 ? null : list, (i14 & 8) != 0 ? false : z14);
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public ItemDetails(@NotNull String tripViewId, @NotNull String itemId, List<String> list, boolean z14) {
            super(null);
            Intrinsics.checkNotNullParameter(tripViewId, "tripViewId");
            Intrinsics.checkNotNullParameter(itemId, "itemId");
            this.tripViewId = tripViewId;
            this.itemId = itemId;
            this.segments = list;
            this.showConfirmationView = z14;
        }
    }

    /* compiled from: TripsViewArgs.kt */
    @Metadata(m122959d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\f\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\t\b\u0087\b\u0018\u0000 (2\u00020\u0001:\u0002)(B\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002¢\u0006\u0004\b\u0006\u0010\u0007B9\b\u0010\u0012\u0006\u0010\t\u001a\u00020\b\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\n¢\u0006\u0004\b\u0006\u0010\fJ'\u0010\u0015\u001a\u00020\u00122\u0006\u0010\r\u001a\u00020\u00002\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0011\u001a\u00020\u0010H\u0001¢\u0006\u0004\b\u0013\u0010\u0014J\u0010\u0010\u0016\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0016\u0010\u0017J\u0010\u0010\u0018\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0018\u0010\u0017J\u0010\u0010\u0019\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0019\u0010\u0017J.\u0010\u001a\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0004\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u0002HÆ\u0001¢\u0006\u0004\b\u001a\u0010\u001bJ\u0010\u0010\u001c\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u001c\u0010\u0017J\u0010\u0010\u001d\u001a\u00020\bHÖ\u0001¢\u0006\u0004\b\u001d\u0010\u001eJ\u001a\u0010\"\u001a\u00020!2\b\u0010 \u001a\u0004\u0018\u00010\u001fHÖ\u0003¢\u0006\u0004\b\"\u0010#R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010$\u001a\u0004\b%\u0010\u0017R\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0004\u0010$\u001a\u0004\b&\u0010\u0017R\u0017\u0010\u0005\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0005\u0010$\u001a\u0004\b'\u0010\u0017¨\u0006*"}, m122960d2 = {"Lcom/expedia/bookings/androidcommon/navigation/TripsViewArgs$ItemEssentialInfo;", "Lcom/expedia/bookings/androidcommon/navigation/TripsViewArgs;", "", "essentialInfoItemId", "tripViewId", "itemId", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "", "seen0", "Lrw3/s2;", "serializationConstructorMarker", "(ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Lrw3/s2;)V", "self", "Lqw3/d;", "output", "Lpw3/f;", "serialDesc", "", "write$Self$AndroidCommon_release", "(Lcom/expedia/bookings/androidcommon/navigation/TripsViewArgs$ItemEssentialInfo;Lqw3/d;Lpw3/f;)V", "write$Self", "component1", "()Ljava/lang/String;", "component2", "component3", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Lcom/expedia/bookings/androidcommon/navigation/TripsViewArgs$ItemEssentialInfo;", "toString", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "getEssentialInfoItemId", "getTripViewId", "getItemId", "Companion", "$serializer", "AndroidCommon_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    @InterfaceC56355p
    public static final /* data */ class ItemEssentialInfo extends TripsViewArgs {
        public static final int $stable = 0;

        /* renamed from: Companion, reason: from kotlin metadata */
        @NotNull
        public static final Companion INSTANCE = new Companion(null);

        @NotNull
        private final String essentialInfoItemId;

        @NotNull
        private final String itemId;

        @NotNull
        private final String tripViewId;

        /* compiled from: TripsViewArgs.kt */
        @Metadata(m122959d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0087\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, m122960d2 = {"Lcom/expedia/bookings/androidcommon/navigation/TripsViewArgs$ItemEssentialInfo$Companion;", "", "<init>", "()V", "Lnw3/d;", "Lcom/expedia/bookings/androidcommon/navigation/TripsViewArgs$ItemEssentialInfo;", "serializer", "()Lnw3/d;", "AndroidCommon_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
        public static final class Companion {
            private Companion() {
            }

            @NotNull
            public final InterfaceC56343d<ItemEssentialInfo> serializer() {
                return TripsViewArgs$ItemEssentialInfo$$serializer.INSTANCE;
            }

            public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public /* synthetic */ ItemEssentialInfo(int i14, String str, String str2, String str3, C66281s2 c66281s2) {
            super(i14, c66281s2);
            if (7 != (i14 & 7)) {
                C66206d2.m207664a(i14, 7, TripsViewArgs$ItemEssentialInfo$$serializer.INSTANCE.getDescriptor());
            }
            this.essentialInfoItemId = str;
            this.tripViewId = str2;
            this.itemId = str3;
        }

        public static /* synthetic */ ItemEssentialInfo copy$default(ItemEssentialInfo itemEssentialInfo, String str, String str2, String str3, int i14, Object obj) {
            if ((i14 & 1) != 0) {
                str = itemEssentialInfo.essentialInfoItemId;
            }
            if ((i14 & 2) != 0) {
                str2 = itemEssentialInfo.tripViewId;
            }
            if ((i14 & 4) != 0) {
                str3 = itemEssentialInfo.itemId;
            }
            return itemEssentialInfo.copy(str, str2, str3);
        }

        @JvmStatic
        public static final /* synthetic */ void write$Self$AndroidCommon_release(ItemEssentialInfo self, InterfaceC63334d output, InterfaceC61517f serialDesc) {
            TripsViewArgs.write$Self(self, output, serialDesc);
            output.mo196984w(serialDesc, 0, self.essentialInfoItemId);
            output.mo196984w(serialDesc, 1, self.tripViewId);
            output.mo196984w(serialDesc, 2, self.itemId);
        }

        @NotNull
        /* renamed from: component1, reason: from getter */
        public final String getEssentialInfoItemId() {
            return this.essentialInfoItemId;
        }

        @NotNull
        /* renamed from: component2, reason: from getter */
        public final String getTripViewId() {
            return this.tripViewId;
        }

        @NotNull
        /* renamed from: component3, reason: from getter */
        public final String getItemId() {
            return this.itemId;
        }

        @NotNull
        public final ItemEssentialInfo copy(@NotNull String essentialInfoItemId, @NotNull String tripViewId, @NotNull String itemId) {
            Intrinsics.checkNotNullParameter(essentialInfoItemId, "essentialInfoItemId");
            Intrinsics.checkNotNullParameter(tripViewId, "tripViewId");
            Intrinsics.checkNotNullParameter(itemId, "itemId");
            return new ItemEssentialInfo(essentialInfoItemId, tripViewId, itemId);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof ItemEssentialInfo)) {
                return false;
            }
            ItemEssentialInfo itemEssentialInfo = (ItemEssentialInfo) other;
            return Intrinsics.m123810e(this.essentialInfoItemId, itemEssentialInfo.essentialInfoItemId) && Intrinsics.m123810e(this.tripViewId, itemEssentialInfo.tripViewId) && Intrinsics.m123810e(this.itemId, itemEssentialInfo.itemId);
        }

        @NotNull
        public final String getEssentialInfoItemId() {
            return this.essentialInfoItemId;
        }

        @NotNull
        public final String getItemId() {
            return this.itemId;
        }

        @NotNull
        public final String getTripViewId() {
            return this.tripViewId;
        }

        public int hashCode() {
            return (((this.essentialInfoItemId.hashCode() * 31) + this.tripViewId.hashCode()) * 31) + this.itemId.hashCode();
        }

        @NotNull
        public String toString() {
            return "ItemEssentialInfo(essentialInfoItemId=" + this.essentialInfoItemId + ", tripViewId=" + this.tripViewId + ", itemId=" + this.itemId + ")";
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public ItemEssentialInfo(@NotNull String essentialInfoItemId, @NotNull String tripViewId, @NotNull String itemId) {
            super(null);
            Intrinsics.checkNotNullParameter(essentialInfoItemId, "essentialInfoItemId");
            Intrinsics.checkNotNullParameter(tripViewId, "tripViewId");
            Intrinsics.checkNotNullParameter(itemId, "itemId");
            this.essentialInfoItemId = essentialInfoItemId;
            this.tripViewId = tripViewId;
            this.itemId = itemId;
        }
    }

    /* compiled from: TripsViewArgs.kt */
    @Metadata(m122959d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u000b\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u0000 %2\u00020\u0001:\u0002&%B\u0019\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0005\u0010\u0006B/\b\u0010\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\n\u001a\u0004\u0018\u00010\t¢\u0006\u0004\b\u0005\u0010\u000bJ'\u0010\u0014\u001a\u00020\u00112\u0006\u0010\f\u001a\u00020\u00002\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0010\u001a\u00020\u000fH\u0001¢\u0006\u0004\b\u0012\u0010\u0013J\u0010\u0010\u0015\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0015\u0010\u0016J\u0012\u0010\u0017\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u0017\u0010\u0016J&\u0010\u0018\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0002HÆ\u0001¢\u0006\u0004\b\u0018\u0010\u0019J\u0010\u0010\u001a\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u001a\u0010\u0016J\u0010\u0010\u001b\u001a\u00020\u0007HÖ\u0001¢\u0006\u0004\b\u001b\u0010\u001cJ\u001a\u0010 \u001a\u00020\u001f2\b\u0010\u001e\u001a\u0004\u0018\u00010\u001dHÖ\u0003¢\u0006\u0004\b \u0010!R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\"\u001a\u0004\b#\u0010\u0016R\u0019\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0004\u0010\"\u001a\u0004\b$\u0010\u0016¨\u0006'"}, m122960d2 = {"Lcom/expedia/bookings/androidcommon/navigation/TripsViewArgs$ItemManageGuests;", "Lcom/expedia/bookings/androidcommon/navigation/TripsViewArgs;", "", "tripViewId", "filter", "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "", "seen0", "Lrw3/s2;", "serializationConstructorMarker", "(ILjava/lang/String;Ljava/lang/String;Lrw3/s2;)V", "self", "Lqw3/d;", "output", "Lpw3/f;", "serialDesc", "", "write$Self$AndroidCommon_release", "(Lcom/expedia/bookings/androidcommon/navigation/TripsViewArgs$ItemManageGuests;Lqw3/d;Lpw3/f;)V", "write$Self", "component1", "()Ljava/lang/String;", "component2", "copy", "(Ljava/lang/String;Ljava/lang/String;)Lcom/expedia/bookings/androidcommon/navigation/TripsViewArgs$ItemManageGuests;", "toString", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "getTripViewId", "getFilter", "Companion", "$serializer", "AndroidCommon_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    @InterfaceC56355p
    public static final /* data */ class ItemManageGuests extends TripsViewArgs {
        public static final int $stable = 0;

        /* renamed from: Companion, reason: from kotlin metadata */
        @NotNull
        public static final Companion INSTANCE = new Companion(null);
        private final String filter;

        @NotNull
        private final String tripViewId;

        /* compiled from: TripsViewArgs.kt */
        @Metadata(m122959d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0087\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, m122960d2 = {"Lcom/expedia/bookings/androidcommon/navigation/TripsViewArgs$ItemManageGuests$Companion;", "", "<init>", "()V", "Lnw3/d;", "Lcom/expedia/bookings/androidcommon/navigation/TripsViewArgs$ItemManageGuests;", "serializer", "()Lnw3/d;", "AndroidCommon_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
        public static final class Companion {
            private Companion() {
            }

            @NotNull
            public final InterfaceC56343d<ItemManageGuests> serializer() {
                return TripsViewArgs$ItemManageGuests$$serializer.INSTANCE;
            }

            public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public /* synthetic */ ItemManageGuests(int i14, String str, String str2, C66281s2 c66281s2) {
            super(i14, c66281s2);
            if (3 != (i14 & 3)) {
                C66206d2.m207664a(i14, 3, TripsViewArgs$ItemManageGuests$$serializer.INSTANCE.getDescriptor());
            }
            this.tripViewId = str;
            this.filter = str2;
        }

        public static /* synthetic */ ItemManageGuests copy$default(ItemManageGuests itemManageGuests, String str, String str2, int i14, Object obj) {
            if ((i14 & 1) != 0) {
                str = itemManageGuests.tripViewId;
            }
            if ((i14 & 2) != 0) {
                str2 = itemManageGuests.filter;
            }
            return itemManageGuests.copy(str, str2);
        }

        @JvmStatic
        public static final /* synthetic */ void write$Self$AndroidCommon_release(ItemManageGuests self, InterfaceC63334d output, InterfaceC61517f serialDesc) {
            TripsViewArgs.write$Self(self, output, serialDesc);
            output.mo196984w(serialDesc, 0, self.tripViewId);
            output.mo196987z(serialDesc, 1, C66302x2.f265857a, self.filter);
        }

        @NotNull
        /* renamed from: component1, reason: from getter */
        public final String getTripViewId() {
            return this.tripViewId;
        }

        /* renamed from: component2, reason: from getter */
        public final String getFilter() {
            return this.filter;
        }

        @NotNull
        public final ItemManageGuests copy(@NotNull String tripViewId, String filter) {
            Intrinsics.checkNotNullParameter(tripViewId, "tripViewId");
            return new ItemManageGuests(tripViewId, filter);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof ItemManageGuests)) {
                return false;
            }
            ItemManageGuests itemManageGuests = (ItemManageGuests) other;
            return Intrinsics.m123810e(this.tripViewId, itemManageGuests.tripViewId) && Intrinsics.m123810e(this.filter, itemManageGuests.filter);
        }

        public final String getFilter() {
            return this.filter;
        }

        @NotNull
        public final String getTripViewId() {
            return this.tripViewId;
        }

        public int hashCode() {
            int iHashCode = this.tripViewId.hashCode() * 31;
            String str = this.filter;
            return iHashCode + (str == null ? 0 : str.hashCode());
        }

        @NotNull
        public String toString() {
            return "ItemManageGuests(tripViewId=" + this.tripViewId + ", filter=" + this.filter + ")";
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public ItemManageGuests(@NotNull String tripViewId, String str) {
            super(null);
            Intrinsics.checkNotNullParameter(tripViewId, "tripViewId");
            this.tripViewId = tripViewId;
            this.filter = str;
        }
    }

    /* compiled from: TripsViewArgs.kt */
    @Metadata(m122959d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u000b\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u0000 %2\u00020\u0001:\u0002&%B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002¢\u0006\u0004\b\u0005\u0010\u0006B/\b\u0010\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\n\u001a\u0004\u0018\u00010\t¢\u0006\u0004\b\u0005\u0010\u000bJ'\u0010\u0014\u001a\u00020\u00112\u0006\u0010\f\u001a\u00020\u00002\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0010\u001a\u00020\u000fH\u0001¢\u0006\u0004\b\u0012\u0010\u0013J\u0010\u0010\u0015\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0015\u0010\u0016J\u0010\u0010\u0017\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0017\u0010\u0016J$\u0010\u0018\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0004\u001a\u00020\u0002HÆ\u0001¢\u0006\u0004\b\u0018\u0010\u0019J\u0010\u0010\u001a\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u001a\u0010\u0016J\u0010\u0010\u001b\u001a\u00020\u0007HÖ\u0001¢\u0006\u0004\b\u001b\u0010\u001cJ\u001a\u0010 \u001a\u00020\u001f2\b\u0010\u001e\u001a\u0004\u0018\u00010\u001dHÖ\u0003¢\u0006\u0004\b \u0010!R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\"\u001a\u0004\b#\u0010\u0016R\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0004\u0010\"\u001a\u0004\b$\u0010\u0016¨\u0006'"}, m122960d2 = {"Lcom/expedia/bookings/androidcommon/navigation/TripsViewArgs$ItemVoucher;", "Lcom/expedia/bookings/androidcommon/navigation/TripsViewArgs;", "", "tripViewId", "itemId", "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "", "seen0", "Lrw3/s2;", "serializationConstructorMarker", "(ILjava/lang/String;Ljava/lang/String;Lrw3/s2;)V", "self", "Lqw3/d;", "output", "Lpw3/f;", "serialDesc", "", "write$Self$AndroidCommon_release", "(Lcom/expedia/bookings/androidcommon/navigation/TripsViewArgs$ItemVoucher;Lqw3/d;Lpw3/f;)V", "write$Self", "component1", "()Ljava/lang/String;", "component2", "copy", "(Ljava/lang/String;Ljava/lang/String;)Lcom/expedia/bookings/androidcommon/navigation/TripsViewArgs$ItemVoucher;", "toString", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "getTripViewId", "getItemId", "Companion", "$serializer", "AndroidCommon_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    @InterfaceC56355p
    public static final /* data */ class ItemVoucher extends TripsViewArgs {
        public static final int $stable = 0;

        /* renamed from: Companion, reason: from kotlin metadata */
        @NotNull
        public static final Companion INSTANCE = new Companion(null);

        @NotNull
        private final String itemId;

        @NotNull
        private final String tripViewId;

        /* compiled from: TripsViewArgs.kt */
        @Metadata(m122959d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0087\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, m122960d2 = {"Lcom/expedia/bookings/androidcommon/navigation/TripsViewArgs$ItemVoucher$Companion;", "", "<init>", "()V", "Lnw3/d;", "Lcom/expedia/bookings/androidcommon/navigation/TripsViewArgs$ItemVoucher;", "serializer", "()Lnw3/d;", "AndroidCommon_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
        public static final class Companion {
            private Companion() {
            }

            @NotNull
            public final InterfaceC56343d<ItemVoucher> serializer() {
                return TripsViewArgs$ItemVoucher$$serializer.INSTANCE;
            }

            public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public /* synthetic */ ItemVoucher(int i14, String str, String str2, C66281s2 c66281s2) {
            super(i14, c66281s2);
            if (3 != (i14 & 3)) {
                C66206d2.m207664a(i14, 3, TripsViewArgs$ItemVoucher$$serializer.INSTANCE.getDescriptor());
            }
            this.tripViewId = str;
            this.itemId = str2;
        }

        public static /* synthetic */ ItemVoucher copy$default(ItemVoucher itemVoucher, String str, String str2, int i14, Object obj) {
            if ((i14 & 1) != 0) {
                str = itemVoucher.tripViewId;
            }
            if ((i14 & 2) != 0) {
                str2 = itemVoucher.itemId;
            }
            return itemVoucher.copy(str, str2);
        }

        @JvmStatic
        public static final /* synthetic */ void write$Self$AndroidCommon_release(ItemVoucher self, InterfaceC63334d output, InterfaceC61517f serialDesc) {
            TripsViewArgs.write$Self(self, output, serialDesc);
            output.mo196984w(serialDesc, 0, self.tripViewId);
            output.mo196984w(serialDesc, 1, self.itemId);
        }

        @NotNull
        /* renamed from: component1, reason: from getter */
        public final String getTripViewId() {
            return this.tripViewId;
        }

        @NotNull
        /* renamed from: component2, reason: from getter */
        public final String getItemId() {
            return this.itemId;
        }

        @NotNull
        public final ItemVoucher copy(@NotNull String tripViewId, @NotNull String itemId) {
            Intrinsics.checkNotNullParameter(tripViewId, "tripViewId");
            Intrinsics.checkNotNullParameter(itemId, "itemId");
            return new ItemVoucher(tripViewId, itemId);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof ItemVoucher)) {
                return false;
            }
            ItemVoucher itemVoucher = (ItemVoucher) other;
            return Intrinsics.m123810e(this.tripViewId, itemVoucher.tripViewId) && Intrinsics.m123810e(this.itemId, itemVoucher.itemId);
        }

        @NotNull
        public final String getItemId() {
            return this.itemId;
        }

        @NotNull
        public final String getTripViewId() {
            return this.tripViewId;
        }

        public int hashCode() {
            return (this.tripViewId.hashCode() * 31) + this.itemId.hashCode();
        }

        @NotNull
        public String toString() {
            return "ItemVoucher(tripViewId=" + this.tripViewId + ", itemId=" + this.itemId + ")";
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public ItemVoucher(@NotNull String tripViewId, @NotNull String itemId) {
            super(null);
            Intrinsics.checkNotNullParameter(tripViewId, "tripViewId");
            Intrinsics.checkNotNullParameter(itemId, "itemId");
            this.tripViewId = tripViewId;
            this.itemId = itemId;
        }
    }

    /* compiled from: TripsViewArgs.kt */
    @Metadata(m122959d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u000b\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u0000 %2\u00020\u0001:\u0002&%B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002¢\u0006\u0004\b\u0005\u0010\u0006B/\b\u0010\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\n\u001a\u0004\u0018\u00010\t¢\u0006\u0004\b\u0005\u0010\u000bJ'\u0010\u0014\u001a\u00020\u00112\u0006\u0010\f\u001a\u00020\u00002\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0010\u001a\u00020\u000fH\u0001¢\u0006\u0004\b\u0012\u0010\u0013J\u0010\u0010\u0015\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0015\u0010\u0016J\u0010\u0010\u0017\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0017\u0010\u0016J$\u0010\u0018\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0004\u001a\u00020\u0002HÆ\u0001¢\u0006\u0004\b\u0018\u0010\u0019J\u0010\u0010\u001a\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u001a\u0010\u0016J\u0010\u0010\u001b\u001a\u00020\u0007HÖ\u0001¢\u0006\u0004\b\u001b\u0010\u001cJ\u001a\u0010 \u001a\u00020\u001f2\b\u0010\u001e\u001a\u0004\u0018\u00010\u001dHÖ\u0003¢\u0006\u0004\b \u0010!R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\"\u001a\u0004\b#\u0010\u0016R\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0004\u0010\"\u001a\u0004\b$\u0010\u0016¨\u0006'"}, m122960d2 = {"Lcom/expedia/bookings/androidcommon/navigation/TripsViewArgs$ManageBooking;", "Lcom/expedia/bookings/androidcommon/navigation/TripsViewArgs;", "", "tripViewId", "itemId", "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "", "seen0", "Lrw3/s2;", "serializationConstructorMarker", "(ILjava/lang/String;Ljava/lang/String;Lrw3/s2;)V", "self", "Lqw3/d;", "output", "Lpw3/f;", "serialDesc", "", "write$Self$AndroidCommon_release", "(Lcom/expedia/bookings/androidcommon/navigation/TripsViewArgs$ManageBooking;Lqw3/d;Lpw3/f;)V", "write$Self", "component1", "()Ljava/lang/String;", "component2", "copy", "(Ljava/lang/String;Ljava/lang/String;)Lcom/expedia/bookings/androidcommon/navigation/TripsViewArgs$ManageBooking;", "toString", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "getTripViewId", "getItemId", "Companion", "$serializer", "AndroidCommon_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    @InterfaceC56355p
    public static final /* data */ class ManageBooking extends TripsViewArgs {
        public static final int $stable = 0;

        /* renamed from: Companion, reason: from kotlin metadata */
        @NotNull
        public static final Companion INSTANCE = new Companion(null);

        @NotNull
        private final String itemId;

        @NotNull
        private final String tripViewId;

        /* compiled from: TripsViewArgs.kt */
        @Metadata(m122959d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0087\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, m122960d2 = {"Lcom/expedia/bookings/androidcommon/navigation/TripsViewArgs$ManageBooking$Companion;", "", "<init>", "()V", "Lnw3/d;", "Lcom/expedia/bookings/androidcommon/navigation/TripsViewArgs$ManageBooking;", "serializer", "()Lnw3/d;", "AndroidCommon_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
        public static final class Companion {
            private Companion() {
            }

            @NotNull
            public final InterfaceC56343d<ManageBooking> serializer() {
                return TripsViewArgs$ManageBooking$$serializer.INSTANCE;
            }

            public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public /* synthetic */ ManageBooking(int i14, String str, String str2, C66281s2 c66281s2) {
            super(i14, c66281s2);
            if (3 != (i14 & 3)) {
                C66206d2.m207664a(i14, 3, TripsViewArgs$ManageBooking$$serializer.INSTANCE.getDescriptor());
            }
            this.tripViewId = str;
            this.itemId = str2;
        }

        public static /* synthetic */ ManageBooking copy$default(ManageBooking manageBooking, String str, String str2, int i14, Object obj) {
            if ((i14 & 1) != 0) {
                str = manageBooking.tripViewId;
            }
            if ((i14 & 2) != 0) {
                str2 = manageBooking.itemId;
            }
            return manageBooking.copy(str, str2);
        }

        @JvmStatic
        public static final /* synthetic */ void write$Self$AndroidCommon_release(ManageBooking self, InterfaceC63334d output, InterfaceC61517f serialDesc) {
            TripsViewArgs.write$Self(self, output, serialDesc);
            output.mo196984w(serialDesc, 0, self.tripViewId);
            output.mo196984w(serialDesc, 1, self.itemId);
        }

        @NotNull
        /* renamed from: component1, reason: from getter */
        public final String getTripViewId() {
            return this.tripViewId;
        }

        @NotNull
        /* renamed from: component2, reason: from getter */
        public final String getItemId() {
            return this.itemId;
        }

        @NotNull
        public final ManageBooking copy(@NotNull String tripViewId, @NotNull String itemId) {
            Intrinsics.checkNotNullParameter(tripViewId, "tripViewId");
            Intrinsics.checkNotNullParameter(itemId, "itemId");
            return new ManageBooking(tripViewId, itemId);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof ManageBooking)) {
                return false;
            }
            ManageBooking manageBooking = (ManageBooking) other;
            return Intrinsics.m123810e(this.tripViewId, manageBooking.tripViewId) && Intrinsics.m123810e(this.itemId, manageBooking.itemId);
        }

        @NotNull
        public final String getItemId() {
            return this.itemId;
        }

        @NotNull
        public final String getTripViewId() {
            return this.tripViewId;
        }

        public int hashCode() {
            return (this.tripViewId.hashCode() * 31) + this.itemId.hashCode();
        }

        @NotNull
        public String toString() {
            return "ManageBooking(tripViewId=" + this.tripViewId + ", itemId=" + this.itemId + ")";
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public ManageBooking(@NotNull String tripViewId, @NotNull String itemId) {
            super(null);
            Intrinsics.checkNotNullParameter(tripViewId, "tripViewId");
            Intrinsics.checkNotNullParameter(itemId, "itemId");
            this.tripViewId = tripViewId;
            this.itemId = itemId;
        }
    }

    /* compiled from: TripsViewArgs.kt */
    @Metadata(m122959d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0010\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\r\b\u0087\b\u0018\u0000 32\u00020\u0001:\u000243B?\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0002\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0007\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\n\u0010\u000bBW\b\u0010\u0012\u0006\u0010\f\u001a\u00020\u0007\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0007\u0012\b\u0010\t\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u000e\u001a\u0004\u0018\u00010\r¢\u0006\u0004\b\n\u0010\u000fJ'\u0010\u0018\u001a\u00020\u00152\u0006\u0010\u0010\u001a\u00020\u00002\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0014\u001a\u00020\u0013H\u0001¢\u0006\u0004\b\u0016\u0010\u0017J\u0010\u0010\u0019\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0019\u0010\u001aJ\u0010\u0010\u001b\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u001b\u0010\u001aJ\u0010\u0010\u001c\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u001c\u0010\u001aJ\u0010\u0010\u001d\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u001d\u0010\u001aJ\u0012\u0010\u001e\u001a\u0004\u0018\u00010\u0007HÆ\u0003¢\u0006\u0004\b\u001e\u0010\u001fJ\u0012\u0010 \u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b \u0010\u001aJP\u0010!\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0004\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00022\b\b\u0002\u0010\u0006\u001a\u00020\u00022\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0002HÆ\u0001¢\u0006\u0004\b!\u0010\"J\u0010\u0010#\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b#\u0010\u001aJ\u0010\u0010$\u001a\u00020\u0007HÖ\u0001¢\u0006\u0004\b$\u0010%J\u001a\u0010)\u001a\u00020(2\b\u0010'\u001a\u0004\u0018\u00010&HÖ\u0003¢\u0006\u0004\b)\u0010*R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010+\u001a\u0004\b,\u0010\u001aR\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0004\u0010+\u001a\u0004\b-\u0010\u001aR\u0017\u0010\u0005\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0005\u0010+\u001a\u0004\b.\u0010\u001aR\u0017\u0010\u0006\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0006\u0010+\u001a\u0004\b/\u0010\u001aR\u0019\u0010\b\u001a\u0004\u0018\u00010\u00078\u0006¢\u0006\f\n\u0004\b\b\u00100\u001a\u0004\b1\u0010\u001fR\u0019\u0010\t\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\t\u0010+\u001a\u0004\b2\u0010\u001a¨\u00065"}, m122960d2 = {"Lcom/expedia/bookings/androidcommon/navigation/TripsViewArgs$PostAncillary;", "Lcom/expedia/bookings/androidcommon/navigation/TripsViewArgs;", "", "legacyTripId", "itemId", "tripsViewId", "productId", "", FlightsConstants.LEG_NUMBER, "ancillaryType", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/String;)V", "seen0", "Lrw3/s2;", "serializationConstructorMarker", "(ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/String;Lrw3/s2;)V", "self", "Lqw3/d;", "output", "Lpw3/f;", "serialDesc", "", "write$Self$AndroidCommon_release", "(Lcom/expedia/bookings/androidcommon/navigation/TripsViewArgs$PostAncillary;Lqw3/d;Lpw3/f;)V", "write$Self", "component1", "()Ljava/lang/String;", "component2", "component3", "component4", "component5", "()Ljava/lang/Integer;", "component6", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/String;)Lcom/expedia/bookings/androidcommon/navigation/TripsViewArgs$PostAncillary;", "toString", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "getLegacyTripId", "getItemId", "getTripsViewId", "getProductId", "Ljava/lang/Integer;", "getLegNumber", "getAncillaryType", "Companion", "$serializer", "AndroidCommon_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    @InterfaceC56355p
    public static final /* data */ class PostAncillary extends TripsViewArgs {
        public static final int $stable = 0;

        /* renamed from: Companion, reason: from kotlin metadata */
        @NotNull
        public static final Companion INSTANCE = new Companion(null);
        private final String ancillaryType;

        @NotNull
        private final String itemId;
        private final Integer legNumber;

        @NotNull
        private final String legacyTripId;

        @NotNull
        private final String productId;

        @NotNull
        private final String tripsViewId;

        /* compiled from: TripsViewArgs.kt */
        @Metadata(m122959d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0087\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, m122960d2 = {"Lcom/expedia/bookings/androidcommon/navigation/TripsViewArgs$PostAncillary$Companion;", "", "<init>", "()V", "Lnw3/d;", "Lcom/expedia/bookings/androidcommon/navigation/TripsViewArgs$PostAncillary;", "serializer", "()Lnw3/d;", "AndroidCommon_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
        public static final class Companion {
            private Companion() {
            }

            @NotNull
            public final InterfaceC56343d<PostAncillary> serializer() {
                return TripsViewArgs$PostAncillary$$serializer.INSTANCE;
            }

            public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public /* synthetic */ PostAncillary(int i14, String str, String str2, String str3, String str4, Integer num, String str5, C66281s2 c66281s2) {
            super(i14, c66281s2);
            if (15 != (i14 & 15)) {
                C66206d2.m207664a(i14, 15, TripsViewArgs$PostAncillary$$serializer.INSTANCE.getDescriptor());
            }
            this.legacyTripId = str;
            this.itemId = str2;
            this.tripsViewId = str3;
            this.productId = str4;
            if ((i14 & 16) == 0) {
                this.legNumber = null;
            } else {
                this.legNumber = num;
            }
            if ((i14 & 32) == 0) {
                this.ancillaryType = null;
            } else {
                this.ancillaryType = str5;
            }
        }

        public static /* synthetic */ PostAncillary copy$default(PostAncillary postAncillary, String str, String str2, String str3, String str4, Integer num, String str5, int i14, Object obj) {
            if ((i14 & 1) != 0) {
                str = postAncillary.legacyTripId;
            }
            if ((i14 & 2) != 0) {
                str2 = postAncillary.itemId;
            }
            if ((i14 & 4) != 0) {
                str3 = postAncillary.tripsViewId;
            }
            if ((i14 & 8) != 0) {
                str4 = postAncillary.productId;
            }
            if ((i14 & 16) != 0) {
                num = postAncillary.legNumber;
            }
            if ((i14 & 32) != 0) {
                str5 = postAncillary.ancillaryType;
            }
            Integer num2 = num;
            String str6 = str5;
            return postAncillary.copy(str, str2, str3, str4, num2, str6);
        }

        @JvmStatic
        public static final /* synthetic */ void write$Self$AndroidCommon_release(PostAncillary self, InterfaceC63334d output, InterfaceC61517f serialDesc) {
            TripsViewArgs.write$Self(self, output, serialDesc);
            output.mo196984w(serialDesc, 0, self.legacyTripId);
            output.mo196984w(serialDesc, 1, self.itemId);
            output.mo196984w(serialDesc, 2, self.tripsViewId);
            output.mo196984w(serialDesc, 3, self.productId);
            if (output.mo196960F(serialDesc, 4) || self.legNumber != null) {
                output.mo196987z(serialDesc, 4, C66296w0.f265848a, self.legNumber);
            }
            if (!output.mo196960F(serialDesc, 5) && self.ancillaryType == null) {
                return;
            }
            output.mo196987z(serialDesc, 5, C66302x2.f265857a, self.ancillaryType);
        }

        @NotNull
        /* renamed from: component1, reason: from getter */
        public final String getLegacyTripId() {
            return this.legacyTripId;
        }

        @NotNull
        /* renamed from: component2, reason: from getter */
        public final String getItemId() {
            return this.itemId;
        }

        @NotNull
        /* renamed from: component3, reason: from getter */
        public final String getTripsViewId() {
            return this.tripsViewId;
        }

        @NotNull
        /* renamed from: component4, reason: from getter */
        public final String getProductId() {
            return this.productId;
        }

        /* renamed from: component5, reason: from getter */
        public final Integer getLegNumber() {
            return this.legNumber;
        }

        /* renamed from: component6, reason: from getter */
        public final String getAncillaryType() {
            return this.ancillaryType;
        }

        @NotNull
        public final PostAncillary copy(@NotNull String legacyTripId, @NotNull String itemId, @NotNull String tripsViewId, @NotNull String productId, Integer legNumber, String ancillaryType) {
            Intrinsics.checkNotNullParameter(legacyTripId, "legacyTripId");
            Intrinsics.checkNotNullParameter(itemId, "itemId");
            Intrinsics.checkNotNullParameter(tripsViewId, "tripsViewId");
            Intrinsics.checkNotNullParameter(productId, "productId");
            return new PostAncillary(legacyTripId, itemId, tripsViewId, productId, legNumber, ancillaryType);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof PostAncillary)) {
                return false;
            }
            PostAncillary postAncillary = (PostAncillary) other;
            return Intrinsics.m123810e(this.legacyTripId, postAncillary.legacyTripId) && Intrinsics.m123810e(this.itemId, postAncillary.itemId) && Intrinsics.m123810e(this.tripsViewId, postAncillary.tripsViewId) && Intrinsics.m123810e(this.productId, postAncillary.productId) && Intrinsics.m123810e(this.legNumber, postAncillary.legNumber) && Intrinsics.m123810e(this.ancillaryType, postAncillary.ancillaryType);
        }

        public final String getAncillaryType() {
            return this.ancillaryType;
        }

        @NotNull
        public final String getItemId() {
            return this.itemId;
        }

        public final Integer getLegNumber() {
            return this.legNumber;
        }

        @NotNull
        public final String getLegacyTripId() {
            return this.legacyTripId;
        }

        @NotNull
        public final String getProductId() {
            return this.productId;
        }

        @NotNull
        public final String getTripsViewId() {
            return this.tripsViewId;
        }

        public int hashCode() {
            int iHashCode = ((((((this.legacyTripId.hashCode() * 31) + this.itemId.hashCode()) * 31) + this.tripsViewId.hashCode()) * 31) + this.productId.hashCode()) * 31;
            Integer num = this.legNumber;
            int iHashCode2 = (iHashCode + (num == null ? 0 : num.hashCode())) * 31;
            String str = this.ancillaryType;
            return iHashCode2 + (str != null ? str.hashCode() : 0);
        }

        @NotNull
        public String toString() {
            return "PostAncillary(legacyTripId=" + this.legacyTripId + ", itemId=" + this.itemId + ", tripsViewId=" + this.tripsViewId + ", productId=" + this.productId + ", legNumber=" + this.legNumber + ", ancillaryType=" + this.ancillaryType + ")";
        }

        public /* synthetic */ PostAncillary(String str, String str2, String str3, String str4, Integer num, String str5, int i14, DefaultConstructorMarker defaultConstructorMarker) {
            this(str, str2, str3, str4, (i14 & 16) != 0 ? null : num, (i14 & 32) != 0 ? null : str5);
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public PostAncillary(@NotNull String legacyTripId, @NotNull String itemId, @NotNull String tripsViewId, @NotNull String productId, Integer num, String str) {
            super(null);
            Intrinsics.checkNotNullParameter(legacyTripId, "legacyTripId");
            Intrinsics.checkNotNullParameter(itemId, "itemId");
            Intrinsics.checkNotNullParameter(tripsViewId, "tripsViewId");
            Intrinsics.checkNotNullParameter(productId, "productId");
            this.legacyTripId = legacyTripId;
            this.itemId = itemId;
            this.tripsViewId = tripsViewId;
            this.productId = productId;
            this.legNumber = num;
            this.ancillaryType = str;
        }
    }

    /* compiled from: TripsViewArgs.kt */
    @Metadata(m122959d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0007\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\t\b\u0087\b\u0018\u0000 '2\u00020\u0001:\u0002('B\u0015\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002¢\u0006\u0004\b\u0005\u0010\u0006B+\b\u0010\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u000e\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0002\u0012\b\u0010\n\u001a\u0004\u0018\u00010\t¢\u0006\u0004\b\u0005\u0010\u000bJ'\u0010\u0014\u001a\u00020\u00112\u0006\u0010\f\u001a\u00020\u00002\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0010\u001a\u00020\u000fH\u0001¢\u0006\u0004\b\u0012\u0010\u0013J\u0016\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002HÆ\u0003¢\u0006\u0004\b\u0015\u0010\u0016J \u0010\u0017\u001a\u00020\u00002\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002HÆ\u0001¢\u0006\u0004\b\u0017\u0010\u0018J\u0010\u0010\u001a\u001a\u00020\u0019HÖ\u0001¢\u0006\u0004\b\u001a\u0010\u001bJ\u0010\u0010\u001c\u001a\u00020\u0007HÖ\u0001¢\u0006\u0004\b\u001c\u0010\u001dJ\u001a\u0010!\u001a\u00020 2\b\u0010\u001f\u001a\u0004\u0018\u00010\u001eHÖ\u0003¢\u0006\u0004\b!\u0010\"R&\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u0004\u0010#\u0012\u0004\b%\u0010&\u001a\u0004\b$\u0010\u0016¨\u0006)"}, m122960d2 = {"Lcom/expedia/bookings/androidcommon/navigation/TripsViewArgs$Potential;", "Lcom/expedia/bookings/androidcommon/navigation/TripsViewArgs;", "", "Lcom/expedia/bookings/androidcommon/navigation/SearchedTrip;", "searchedTrips", "<init>", "(Ljava/util/List;)V", "", "seen0", "Lrw3/s2;", "serializationConstructorMarker", "(ILjava/util/List;Lrw3/s2;)V", "self", "Lqw3/d;", "output", "Lpw3/f;", "serialDesc", "", "write$Self$AndroidCommon_release", "(Lcom/expedia/bookings/androidcommon/navigation/TripsViewArgs$Potential;Lqw3/d;Lpw3/f;)V", "write$Self", "component1", "()Ljava/util/List;", "copy", "(Ljava/util/List;)Lcom/expedia/bookings/androidcommon/navigation/TripsViewArgs$Potential;", "", "toString", "()Ljava/lang/String;", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "Ljava/util/List;", "getSearchedTrips", "getSearchedTrips$annotations", "()V", "Companion", "$serializer", "AndroidCommon_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    @InterfaceC56355p
    public static final /* data */ class Potential extends TripsViewArgs {

        @NotNull
        private final List<SearchedTrip> searchedTrips;

        /* renamed from: Companion, reason: from kotlin metadata */
        @NotNull
        public static final Companion INSTANCE = new Companion(null);
        public static final int $stable = 8;

        @JvmField
        @NotNull
        private static final InterfaceC56343d<Object>[] $childSerializers = {new C66213f(SearchedTrip$$serializer.INSTANCE)};

        /* compiled from: TripsViewArgs.kt */
        @Metadata(m122959d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0087\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, m122960d2 = {"Lcom/expedia/bookings/androidcommon/navigation/TripsViewArgs$Potential$Companion;", "", "<init>", "()V", "Lnw3/d;", "Lcom/expedia/bookings/androidcommon/navigation/TripsViewArgs$Potential;", "serializer", "()Lnw3/d;", "AndroidCommon_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
        public static final class Companion {
            private Companion() {
            }

            @NotNull
            public final InterfaceC56343d<Potential> serializer() {
                return TripsViewArgs$Potential$$serializer.INSTANCE;
            }

            public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public /* synthetic */ Potential(int i14, List list, C66281s2 c66281s2) {
            super(i14, c66281s2);
            if (1 != (i14 & 1)) {
                C66206d2.m207664a(i14, 1, TripsViewArgs$Potential$$serializer.INSTANCE.getDescriptor());
            }
            this.searchedTrips = list;
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ Potential copy$default(Potential potential, List list, int i14, Object obj) {
            if ((i14 & 1) != 0) {
                list = potential.searchedTrips;
            }
            return potential.copy(list);
        }

        @JvmStatic
        public static final /* synthetic */ void write$Self$AndroidCommon_release(Potential self, InterfaceC63334d output, InterfaceC61517f serialDesc) {
            TripsViewArgs.write$Self(self, output, serialDesc);
            output.mo196976o(serialDesc, 0, $childSerializers[0], self.searchedTrips);
        }

        @NotNull
        public final List<SearchedTrip> component1() {
            return this.searchedTrips;
        }

        @NotNull
        public final Potential copy(@NotNull List<SearchedTrip> searchedTrips) {
            Intrinsics.checkNotNullParameter(searchedTrips, "searchedTrips");
            return new Potential(searchedTrips);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof Potential) && Intrinsics.m123810e(this.searchedTrips, ((Potential) other).searchedTrips);
        }

        @NotNull
        public final List<SearchedTrip> getSearchedTrips() {
            return this.searchedTrips;
        }

        public int hashCode() {
            return this.searchedTrips.hashCode();
        }

        @NotNull
        public String toString() {
            return "Potential(searchedTrips=" + this.searchedTrips + ")";
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Potential(@NotNull List<SearchedTrip> searchedTrips) {
            super(null);
            Intrinsics.checkNotNullParameter(searchedTrips, "searchedTrips");
            this.searchedTrips = searchedTrips;
        }

        @InterfaceC56355p
        public static /* synthetic */ void getSearchedTrips$annotations() {
        }
    }

    /* compiled from: TripsViewArgs.kt */
    @Metadata(m122959d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u000b\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u0000 %2\u00020\u0001:\u0002&%B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002¢\u0006\u0004\b\u0005\u0010\u0006B/\b\u0010\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\n\u001a\u0004\u0018\u00010\t¢\u0006\u0004\b\u0005\u0010\u000bJ'\u0010\u0014\u001a\u00020\u00112\u0006\u0010\f\u001a\u00020\u00002\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0010\u001a\u00020\u000fH\u0001¢\u0006\u0004\b\u0012\u0010\u0013J\u0010\u0010\u0015\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0015\u0010\u0016J\u0010\u0010\u0017\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0017\u0010\u0016J$\u0010\u0018\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0004\u001a\u00020\u0002HÆ\u0001¢\u0006\u0004\b\u0018\u0010\u0019J\u0010\u0010\u001a\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u001a\u0010\u0016J\u0010\u0010\u001b\u001a\u00020\u0007HÖ\u0001¢\u0006\u0004\b\u001b\u0010\u001cJ\u001a\u0010 \u001a\u00020\u001f2\b\u0010\u001e\u001a\u0004\u0018\u00010\u001dHÖ\u0003¢\u0006\u0004\b \u0010!R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\"\u001a\u0004\b#\u0010\u0016R\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0004\u0010\"\u001a\u0004\b$\u0010\u0016¨\u0006'"}, m122960d2 = {"Lcom/expedia/bookings/androidcommon/navigation/TripsViewArgs$PricingRewards;", "Lcom/expedia/bookings/androidcommon/navigation/TripsViewArgs;", "", "tripViewId", "itemId", "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "", "seen0", "Lrw3/s2;", "serializationConstructorMarker", "(ILjava/lang/String;Ljava/lang/String;Lrw3/s2;)V", "self", "Lqw3/d;", "output", "Lpw3/f;", "serialDesc", "", "write$Self$AndroidCommon_release", "(Lcom/expedia/bookings/androidcommon/navigation/TripsViewArgs$PricingRewards;Lqw3/d;Lpw3/f;)V", "write$Self", "component1", "()Ljava/lang/String;", "component2", "copy", "(Ljava/lang/String;Ljava/lang/String;)Lcom/expedia/bookings/androidcommon/navigation/TripsViewArgs$PricingRewards;", "toString", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "getTripViewId", "getItemId", "Companion", "$serializer", "AndroidCommon_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    @InterfaceC56355p
    public static final /* data */ class PricingRewards extends TripsViewArgs {
        public static final int $stable = 0;

        /* renamed from: Companion, reason: from kotlin metadata */
        @NotNull
        public static final Companion INSTANCE = new Companion(null);

        @NotNull
        private final String itemId;

        @NotNull
        private final String tripViewId;

        /* compiled from: TripsViewArgs.kt */
        @Metadata(m122959d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0087\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, m122960d2 = {"Lcom/expedia/bookings/androidcommon/navigation/TripsViewArgs$PricingRewards$Companion;", "", "<init>", "()V", "Lnw3/d;", "Lcom/expedia/bookings/androidcommon/navigation/TripsViewArgs$PricingRewards;", "serializer", "()Lnw3/d;", "AndroidCommon_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
        public static final class Companion {
            private Companion() {
            }

            @NotNull
            public final InterfaceC56343d<PricingRewards> serializer() {
                return TripsViewArgs$PricingRewards$$serializer.INSTANCE;
            }

            public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public /* synthetic */ PricingRewards(int i14, String str, String str2, C66281s2 c66281s2) {
            super(i14, c66281s2);
            if (3 != (i14 & 3)) {
                C66206d2.m207664a(i14, 3, TripsViewArgs$PricingRewards$$serializer.INSTANCE.getDescriptor());
            }
            this.tripViewId = str;
            this.itemId = str2;
        }

        public static /* synthetic */ PricingRewards copy$default(PricingRewards pricingRewards, String str, String str2, int i14, Object obj) {
            if ((i14 & 1) != 0) {
                str = pricingRewards.tripViewId;
            }
            if ((i14 & 2) != 0) {
                str2 = pricingRewards.itemId;
            }
            return pricingRewards.copy(str, str2);
        }

        @JvmStatic
        public static final /* synthetic */ void write$Self$AndroidCommon_release(PricingRewards self, InterfaceC63334d output, InterfaceC61517f serialDesc) {
            TripsViewArgs.write$Self(self, output, serialDesc);
            output.mo196984w(serialDesc, 0, self.tripViewId);
            output.mo196984w(serialDesc, 1, self.itemId);
        }

        @NotNull
        /* renamed from: component1, reason: from getter */
        public final String getTripViewId() {
            return this.tripViewId;
        }

        @NotNull
        /* renamed from: component2, reason: from getter */
        public final String getItemId() {
            return this.itemId;
        }

        @NotNull
        public final PricingRewards copy(@NotNull String tripViewId, @NotNull String itemId) {
            Intrinsics.checkNotNullParameter(tripViewId, "tripViewId");
            Intrinsics.checkNotNullParameter(itemId, "itemId");
            return new PricingRewards(tripViewId, itemId);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof PricingRewards)) {
                return false;
            }
            PricingRewards pricingRewards = (PricingRewards) other;
            return Intrinsics.m123810e(this.tripViewId, pricingRewards.tripViewId) && Intrinsics.m123810e(this.itemId, pricingRewards.itemId);
        }

        @NotNull
        public final String getItemId() {
            return this.itemId;
        }

        @NotNull
        public final String getTripViewId() {
            return this.tripViewId;
        }

        public int hashCode() {
            return (this.tripViewId.hashCode() * 31) + this.itemId.hashCode();
        }

        @NotNull
        public String toString() {
            return "PricingRewards(tripViewId=" + this.tripViewId + ", itemId=" + this.itemId + ")";
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public PricingRewards(@NotNull String tripViewId, @NotNull String itemId) {
            super(null);
            Intrinsics.checkNotNullParameter(tripViewId, "tripViewId");
            Intrinsics.checkNotNullParameter(itemId, "itemId");
            this.tripViewId = tripViewId;
            this.itemId = itemId;
        }
    }

    /* compiled from: TripsViewArgs.kt */
    @Metadata(m122959d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u000b\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u0000 %2\u00020\u0001:\u0002&%B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002¢\u0006\u0004\b\u0005\u0010\u0006B/\b\u0010\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\n\u001a\u0004\u0018\u00010\t¢\u0006\u0004\b\u0005\u0010\u000bJ'\u0010\u0014\u001a\u00020\u00112\u0006\u0010\f\u001a\u00020\u00002\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0010\u001a\u00020\u000fH\u0001¢\u0006\u0004\b\u0012\u0010\u0013J\u0010\u0010\u0015\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0015\u0010\u0016J\u0010\u0010\u0017\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0017\u0010\u0016J$\u0010\u0018\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0004\u001a\u00020\u0002HÆ\u0001¢\u0006\u0004\b\u0018\u0010\u0019J\u0010\u0010\u001a\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u001a\u0010\u0016J\u0010\u0010\u001b\u001a\u00020\u0007HÖ\u0001¢\u0006\u0004\b\u001b\u0010\u001cJ\u001a\u0010 \u001a\u00020\u001f2\b\u0010\u001e\u001a\u0004\u0018\u00010\u001dHÖ\u0003¢\u0006\u0004\b \u0010!R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\"\u001a\u0004\b#\u0010\u0016R\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0004\u0010\"\u001a\u0004\b$\u0010\u0016¨\u0006'"}, m122960d2 = {"Lcom/expedia/bookings/androidcommon/navigation/TripsViewArgs$RideShare;", "Lcom/expedia/bookings/androidcommon/navigation/TripsViewArgs;", "", "tripViewId", "itemId", "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "", "seen0", "Lrw3/s2;", "serializationConstructorMarker", "(ILjava/lang/String;Ljava/lang/String;Lrw3/s2;)V", "self", "Lqw3/d;", "output", "Lpw3/f;", "serialDesc", "", "write$Self$AndroidCommon_release", "(Lcom/expedia/bookings/androidcommon/navigation/TripsViewArgs$RideShare;Lqw3/d;Lpw3/f;)V", "write$Self", "component1", "()Ljava/lang/String;", "component2", "copy", "(Ljava/lang/String;Ljava/lang/String;)Lcom/expedia/bookings/androidcommon/navigation/TripsViewArgs$RideShare;", "toString", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "getTripViewId", "getItemId", "Companion", "$serializer", "AndroidCommon_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    @InterfaceC56355p
    public static final /* data */ class RideShare extends TripsViewArgs {
        public static final int $stable = 0;

        /* renamed from: Companion, reason: from kotlin metadata */
        @NotNull
        public static final Companion INSTANCE = new Companion(null);

        @NotNull
        private final String itemId;

        @NotNull
        private final String tripViewId;

        /* compiled from: TripsViewArgs.kt */
        @Metadata(m122959d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0087\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, m122960d2 = {"Lcom/expedia/bookings/androidcommon/navigation/TripsViewArgs$RideShare$Companion;", "", "<init>", "()V", "Lnw3/d;", "Lcom/expedia/bookings/androidcommon/navigation/TripsViewArgs$RideShare;", "serializer", "()Lnw3/d;", "AndroidCommon_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
        public static final class Companion {
            private Companion() {
            }

            @NotNull
            public final InterfaceC56343d<RideShare> serializer() {
                return TripsViewArgs$RideShare$$serializer.INSTANCE;
            }

            public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public /* synthetic */ RideShare(int i14, String str, String str2, C66281s2 c66281s2) {
            super(i14, c66281s2);
            if (3 != (i14 & 3)) {
                C66206d2.m207664a(i14, 3, TripsViewArgs$RideShare$$serializer.INSTANCE.getDescriptor());
            }
            this.tripViewId = str;
            this.itemId = str2;
        }

        public static /* synthetic */ RideShare copy$default(RideShare rideShare, String str, String str2, int i14, Object obj) {
            if ((i14 & 1) != 0) {
                str = rideShare.tripViewId;
            }
            if ((i14 & 2) != 0) {
                str2 = rideShare.itemId;
            }
            return rideShare.copy(str, str2);
        }

        @JvmStatic
        public static final /* synthetic */ void write$Self$AndroidCommon_release(RideShare self, InterfaceC63334d output, InterfaceC61517f serialDesc) {
            TripsViewArgs.write$Self(self, output, serialDesc);
            output.mo196984w(serialDesc, 0, self.tripViewId);
            output.mo196984w(serialDesc, 1, self.itemId);
        }

        @NotNull
        /* renamed from: component1, reason: from getter */
        public final String getTripViewId() {
            return this.tripViewId;
        }

        @NotNull
        /* renamed from: component2, reason: from getter */
        public final String getItemId() {
            return this.itemId;
        }

        @NotNull
        public final RideShare copy(@NotNull String tripViewId, @NotNull String itemId) {
            Intrinsics.checkNotNullParameter(tripViewId, "tripViewId");
            Intrinsics.checkNotNullParameter(itemId, "itemId");
            return new RideShare(tripViewId, itemId);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof RideShare)) {
                return false;
            }
            RideShare rideShare = (RideShare) other;
            return Intrinsics.m123810e(this.tripViewId, rideShare.tripViewId) && Intrinsics.m123810e(this.itemId, rideShare.itemId);
        }

        @NotNull
        public final String getItemId() {
            return this.itemId;
        }

        @NotNull
        public final String getTripViewId() {
            return this.tripViewId;
        }

        public int hashCode() {
            return (this.tripViewId.hashCode() * 31) + this.itemId.hashCode();
        }

        @NotNull
        public String toString() {
            return "RideShare(tripViewId=" + this.tripViewId + ", itemId=" + this.itemId + ")";
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public RideShare(@NotNull String tripViewId, @NotNull String itemId) {
            super(null);
            Intrinsics.checkNotNullParameter(tripViewId, "tripViewId");
            Intrinsics.checkNotNullParameter(itemId, "itemId");
            this.tripViewId = tripViewId;
            this.itemId = itemId;
        }
    }

    /* compiled from: TripsViewArgs.kt */
    @Metadata(m122959d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\n\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0087\b\u0018\u0000 \"2\u00020\u0001:\u0002#\"B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005B%\b\u0010\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\t\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\u0004\u0010\nJ'\u0010\u0013\u001a\u00020\u00102\u0006\u0010\u000b\u001a\u00020\u00002\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\u000eH\u0001¢\u0006\u0004\b\u0011\u0010\u0012J\u0010\u0010\u0014\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0014\u0010\u0015J\u001a\u0010\u0016\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u0002HÆ\u0001¢\u0006\u0004\b\u0016\u0010\u0017J\u0010\u0010\u0018\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0018\u0010\u0015J\u0010\u0010\u0019\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0019\u0010\u001aJ\u001a\u0010\u001e\u001a\u00020\u001d2\b\u0010\u001c\u001a\u0004\u0018\u00010\u001bHÖ\u0003¢\u0006\u0004\b\u001e\u0010\u001fR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010 \u001a\u0004\b!\u0010\u0015¨\u0006$"}, m122960d2 = {"Lcom/expedia/bookings/androidcommon/navigation/TripsViewArgs$SearchBooking;", "Lcom/expedia/bookings/androidcommon/navigation/TripsViewArgs;", "", "viewType", "<init>", "(Ljava/lang/String;)V", "", "seen0", "Lrw3/s2;", "serializationConstructorMarker", "(ILjava/lang/String;Lrw3/s2;)V", "self", "Lqw3/d;", "output", "Lpw3/f;", "serialDesc", "", "write$Self$AndroidCommon_release", "(Lcom/expedia/bookings/androidcommon/navigation/TripsViewArgs$SearchBooking;Lqw3/d;Lpw3/f;)V", "write$Self", "component1", "()Ljava/lang/String;", "copy", "(Ljava/lang/String;)Lcom/expedia/bookings/androidcommon/navigation/TripsViewArgs$SearchBooking;", "toString", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "getViewType", "Companion", "$serializer", "AndroidCommon_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    @InterfaceC56355p
    public static final /* data */ class SearchBooking extends TripsViewArgs {
        public static final int $stable = 0;

        /* renamed from: Companion, reason: from kotlin metadata */
        @NotNull
        public static final Companion INSTANCE = new Companion(null);

        @NotNull
        private final String viewType;

        /* compiled from: TripsViewArgs.kt */
        @Metadata(m122959d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0087\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, m122960d2 = {"Lcom/expedia/bookings/androidcommon/navigation/TripsViewArgs$SearchBooking$Companion;", "", "<init>", "()V", "Lnw3/d;", "Lcom/expedia/bookings/androidcommon/navigation/TripsViewArgs$SearchBooking;", "serializer", "()Lnw3/d;", "AndroidCommon_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
        public static final class Companion {
            private Companion() {
            }

            @NotNull
            public final InterfaceC56343d<SearchBooking> serializer() {
                return TripsViewArgs$SearchBooking$$serializer.INSTANCE;
            }

            public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public /* synthetic */ SearchBooking(int i14, String str, C66281s2 c66281s2) {
            super(i14, c66281s2);
            if (1 != (i14 & 1)) {
                C66206d2.m207664a(i14, 1, TripsViewArgs$SearchBooking$$serializer.INSTANCE.getDescriptor());
            }
            this.viewType = str;
        }

        public static /* synthetic */ SearchBooking copy$default(SearchBooking searchBooking, String str, int i14, Object obj) {
            if ((i14 & 1) != 0) {
                str = searchBooking.viewType;
            }
            return searchBooking.copy(str);
        }

        @JvmStatic
        public static final /* synthetic */ void write$Self$AndroidCommon_release(SearchBooking self, InterfaceC63334d output, InterfaceC61517f serialDesc) {
            TripsViewArgs.write$Self(self, output, serialDesc);
            output.mo196984w(serialDesc, 0, self.viewType);
        }

        @NotNull
        /* renamed from: component1, reason: from getter */
        public final String getViewType() {
            return this.viewType;
        }

        @NotNull
        public final SearchBooking copy(@NotNull String viewType) {
            Intrinsics.checkNotNullParameter(viewType, "viewType");
            return new SearchBooking(viewType);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof SearchBooking) && Intrinsics.m123810e(this.viewType, ((SearchBooking) other).viewType);
        }

        @NotNull
        public final String getViewType() {
            return this.viewType;
        }

        public int hashCode() {
            return this.viewType.hashCode();
        }

        @NotNull
        public String toString() {
            return "SearchBooking(viewType=" + this.viewType + ")";
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public SearchBooking(@NotNull String viewType) {
            super(null);
            Intrinsics.checkNotNullParameter(viewType, "viewType");
            this.viewType = viewType;
        }
    }

    /* compiled from: TripsViewArgs.kt */
    @Metadata(m122959d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0000\n\u0002\u0010$\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u000e\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\r\b\u0087\b\u0018\u0000 02\u00020\u0001:\u000210B1\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00020\u0004\u0012\u0012\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00020\u0006¢\u0006\u0004\b\b\u0010\tBK\b\u0010\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\u000e\u0010\u0005\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u0004\u0012\u0014\u0010\u0007\u001a\u0010\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u0006\u0012\b\u0010\r\u001a\u0004\u0018\u00010\f¢\u0006\u0004\b\b\u0010\u000eJ'\u0010\u0017\u001a\u00020\u00142\u0006\u0010\u000f\u001a\u00020\u00002\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0013\u001a\u00020\u0012H\u0001¢\u0006\u0004\b\u0015\u0010\u0016J\u0010\u0010\u0018\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0018\u0010\u0019J\u0016\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00020\u0004HÆ\u0003¢\u0006\u0004\b\u001a\u0010\u001bJ\u001c\u0010\u001c\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00020\u0006HÆ\u0003¢\u0006\u0004\b\u001c\u0010\u001dJ@\u0010\u001e\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\u000e\b\u0002\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00020\u00042\u0014\b\u0002\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00020\u0006HÆ\u0001¢\u0006\u0004\b\u001e\u0010\u001fJ\u0010\u0010 \u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b \u0010\u0019J\u0010\u0010!\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b!\u0010\"J\u001a\u0010&\u001a\u00020%2\b\u0010$\u001a\u0004\u0018\u00010#HÖ\u0003¢\u0006\u0004\b&\u0010'R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010(\u001a\u0004\b)\u0010\u0019R\u001d\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010*\u001a\u0004\b+\u0010\u001bR.\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00020\u00068\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0007\u0010,\u001a\u0004\b-\u0010\u001d\"\u0004\b.\u0010/¨\u00062"}, m122960d2 = {"Lcom/expedia/bookings/androidcommon/navigation/TripsViewArgs$SearchBookingResult;", "Lcom/expedia/bookings/androidcommon/navigation/TripsViewArgs;", "", "viewType", "", "inputIds", "", Key.SEARCH_INPUT, "<init>", "(Ljava/lang/String;Ljava/util/List;Ljava/util/Map;)V", "", "seen0", "Lrw3/s2;", "serializationConstructorMarker", "(ILjava/lang/String;Ljava/util/List;Ljava/util/Map;Lrw3/s2;)V", "self", "Lqw3/d;", "output", "Lpw3/f;", "serialDesc", "", "write$Self$AndroidCommon_release", "(Lcom/expedia/bookings/androidcommon/navigation/TripsViewArgs$SearchBookingResult;Lqw3/d;Lpw3/f;)V", "write$Self", "component1", "()Ljava/lang/String;", "component2", "()Ljava/util/List;", "component3", "()Ljava/util/Map;", "copy", "(Ljava/lang/String;Ljava/util/List;Ljava/util/Map;)Lcom/expedia/bookings/androidcommon/navigation/TripsViewArgs$SearchBookingResult;", "toString", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "getViewType", "Ljava/util/List;", "getInputIds", "Ljava/util/Map;", "getSearchInput", "setSearchInput", "(Ljava/util/Map;)V", "Companion", "$serializer", "AndroidCommon_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    @InterfaceC56355p
    public static final /* data */ class SearchBookingResult extends TripsViewArgs {

        @JvmField
        @NotNull
        private static final InterfaceC56343d<Object>[] $childSerializers;

        @NotNull
        private final List<String> inputIds;

        @NotNull
        private Map<String, String> searchInput;

        @NotNull
        private final String viewType;

        /* renamed from: Companion, reason: from kotlin metadata */
        @NotNull
        public static final Companion INSTANCE = new Companion(null);
        public static final int $stable = 8;

        /* compiled from: TripsViewArgs.kt */
        @Metadata(m122959d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0087\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, m122960d2 = {"Lcom/expedia/bookings/androidcommon/navigation/TripsViewArgs$SearchBookingResult$Companion;", "", "<init>", "()V", "Lnw3/d;", "Lcom/expedia/bookings/androidcommon/navigation/TripsViewArgs$SearchBookingResult;", "serializer", "()Lnw3/d;", "AndroidCommon_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
        public static final class Companion {
            private Companion() {
            }

            @NotNull
            public final InterfaceC56343d<SearchBookingResult> serializer() {
                return TripsViewArgs$SearchBookingResult$$serializer.INSTANCE;
            }

            public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }
        }

        static {
            C66302x2 c66302x2 = C66302x2.f265857a;
            $childSerializers = new InterfaceC56343d[]{null, new C66213f(c66302x2), new C66195b1(c66302x2, c66302x2)};
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public /* synthetic */ SearchBookingResult(int i14, String str, List list, Map map, C66281s2 c66281s2) {
            super(i14, c66281s2);
            if (7 != (i14 & 7)) {
                C66206d2.m207664a(i14, 7, TripsViewArgs$SearchBookingResult$$serializer.INSTANCE.getDescriptor());
            }
            this.viewType = str;
            this.inputIds = list;
            this.searchInput = map;
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ SearchBookingResult copy$default(SearchBookingResult searchBookingResult, String str, List list, Map map, int i14, Object obj) {
            if ((i14 & 1) != 0) {
                str = searchBookingResult.viewType;
            }
            if ((i14 & 2) != 0) {
                list = searchBookingResult.inputIds;
            }
            if ((i14 & 4) != 0) {
                map = searchBookingResult.searchInput;
            }
            return searchBookingResult.copy(str, list, map);
        }

        @JvmStatic
        public static final /* synthetic */ void write$Self$AndroidCommon_release(SearchBookingResult self, InterfaceC63334d output, InterfaceC61517f serialDesc) {
            TripsViewArgs.write$Self(self, output, serialDesc);
            InterfaceC56343d<Object>[] interfaceC56343dArr = $childSerializers;
            output.mo196984w(serialDesc, 0, self.viewType);
            output.mo196976o(serialDesc, 1, interfaceC56343dArr[1], self.inputIds);
            output.mo196976o(serialDesc, 2, interfaceC56343dArr[2], self.searchInput);
        }

        @NotNull
        /* renamed from: component1, reason: from getter */
        public final String getViewType() {
            return this.viewType;
        }

        @NotNull
        public final List<String> component2() {
            return this.inputIds;
        }

        @NotNull
        public final Map<String, String> component3() {
            return this.searchInput;
        }

        @NotNull
        public final SearchBookingResult copy(@NotNull String viewType, @NotNull List<String> inputIds, @NotNull Map<String, String> searchInput) {
            Intrinsics.checkNotNullParameter(viewType, "viewType");
            Intrinsics.checkNotNullParameter(inputIds, "inputIds");
            Intrinsics.checkNotNullParameter(searchInput, "searchInput");
            return new SearchBookingResult(viewType, inputIds, searchInput);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof SearchBookingResult)) {
                return false;
            }
            SearchBookingResult searchBookingResult = (SearchBookingResult) other;
            return Intrinsics.m123810e(this.viewType, searchBookingResult.viewType) && Intrinsics.m123810e(this.inputIds, searchBookingResult.inputIds) && Intrinsics.m123810e(this.searchInput, searchBookingResult.searchInput);
        }

        @NotNull
        public final List<String> getInputIds() {
            return this.inputIds;
        }

        @NotNull
        public final Map<String, String> getSearchInput() {
            return this.searchInput;
        }

        @NotNull
        public final String getViewType() {
            return this.viewType;
        }

        public int hashCode() {
            return (((this.viewType.hashCode() * 31) + this.inputIds.hashCode()) * 31) + this.searchInput.hashCode();
        }

        public final void setSearchInput(@NotNull Map<String, String> map) {
            Intrinsics.checkNotNullParameter(map, "<set-?>");
            this.searchInput = map;
        }

        @NotNull
        public String toString() {
            return "SearchBookingResult(viewType=" + this.viewType + ", inputIds=" + this.inputIds + ", searchInput=" + this.searchInput + ")";
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public SearchBookingResult(@NotNull String viewType, @NotNull List<String> inputIds, @NotNull Map<String, String> searchInput) {
            super(null);
            Intrinsics.checkNotNullParameter(viewType, "viewType");
            Intrinsics.checkNotNullParameter(inputIds, "inputIds");
            Intrinsics.checkNotNullParameter(searchInput, "searchInput");
            this.viewType = viewType;
            this.inputIds = inputIds;
            this.searchInput = searchInput;
        }
    }

    /* compiled from: TripsViewArgs.kt */
    @Metadata(m122959d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u000b\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u0000 %2\u00020\u0001:\u0002&%B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002¢\u0006\u0004\b\u0005\u0010\u0006B/\b\u0010\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\n\u001a\u0004\u0018\u00010\t¢\u0006\u0004\b\u0005\u0010\u000bJ'\u0010\u0014\u001a\u00020\u00112\u0006\u0010\f\u001a\u00020\u00002\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0010\u001a\u00020\u000fH\u0001¢\u0006\u0004\b\u0012\u0010\u0013J\u0010\u0010\u0015\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0015\u0010\u0016J\u0010\u0010\u0017\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0017\u0010\u0016J$\u0010\u0018\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0004\u001a\u00020\u0002HÆ\u0001¢\u0006\u0004\b\u0018\u0010\u0019J\u0010\u0010\u001a\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u001a\u0010\u0016J\u0010\u0010\u001b\u001a\u00020\u0007HÖ\u0001¢\u0006\u0004\b\u001b\u0010\u001cJ\u001a\u0010 \u001a\u00020\u001f2\b\u0010\u001e\u001a\u0004\u0018\u00010\u001dHÖ\u0003¢\u0006\u0004\b \u0010!R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\"\u001a\u0004\b#\u0010\u0016R\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0004\u0010\"\u001a\u0004\b$\u0010\u0016¨\u0006'"}, m122960d2 = {"Lcom/expedia/bookings/androidcommon/navigation/TripsViewArgs$TripAssist;", "Lcom/expedia/bookings/androidcommon/navigation/TripsViewArgs;", "", "tripViewId", "url", "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "", "seen0", "Lrw3/s2;", "serializationConstructorMarker", "(ILjava/lang/String;Ljava/lang/String;Lrw3/s2;)V", "self", "Lqw3/d;", "output", "Lpw3/f;", "serialDesc", "", "write$Self$AndroidCommon_release", "(Lcom/expedia/bookings/androidcommon/navigation/TripsViewArgs$TripAssist;Lqw3/d;Lpw3/f;)V", "write$Self", "component1", "()Ljava/lang/String;", "component2", "copy", "(Ljava/lang/String;Ljava/lang/String;)Lcom/expedia/bookings/androidcommon/navigation/TripsViewArgs$TripAssist;", "toString", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "getTripViewId", "getUrl", "Companion", "$serializer", "AndroidCommon_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    @InterfaceC56355p
    public static final /* data */ class TripAssist extends TripsViewArgs {
        public static final int $stable = 0;

        /* renamed from: Companion, reason: from kotlin metadata */
        @NotNull
        public static final Companion INSTANCE = new Companion(null);

        @NotNull
        private final String tripViewId;

        @NotNull
        private final String url;

        /* compiled from: TripsViewArgs.kt */
        @Metadata(m122959d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0087\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, m122960d2 = {"Lcom/expedia/bookings/androidcommon/navigation/TripsViewArgs$TripAssist$Companion;", "", "<init>", "()V", "Lnw3/d;", "Lcom/expedia/bookings/androidcommon/navigation/TripsViewArgs$TripAssist;", "serializer", "()Lnw3/d;", "AndroidCommon_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
        public static final class Companion {
            private Companion() {
            }

            @NotNull
            public final InterfaceC56343d<TripAssist> serializer() {
                return TripsViewArgs$TripAssist$$serializer.INSTANCE;
            }

            public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public /* synthetic */ TripAssist(int i14, String str, String str2, C66281s2 c66281s2) {
            super(i14, c66281s2);
            if (3 != (i14 & 3)) {
                C66206d2.m207664a(i14, 3, TripsViewArgs$TripAssist$$serializer.INSTANCE.getDescriptor());
            }
            this.tripViewId = str;
            this.url = str2;
        }

        public static /* synthetic */ TripAssist copy$default(TripAssist tripAssist, String str, String str2, int i14, Object obj) {
            if ((i14 & 1) != 0) {
                str = tripAssist.tripViewId;
            }
            if ((i14 & 2) != 0) {
                str2 = tripAssist.url;
            }
            return tripAssist.copy(str, str2);
        }

        @JvmStatic
        public static final /* synthetic */ void write$Self$AndroidCommon_release(TripAssist self, InterfaceC63334d output, InterfaceC61517f serialDesc) {
            TripsViewArgs.write$Self(self, output, serialDesc);
            output.mo196984w(serialDesc, 0, self.tripViewId);
            output.mo196984w(serialDesc, 1, self.url);
        }

        @NotNull
        /* renamed from: component1, reason: from getter */
        public final String getTripViewId() {
            return this.tripViewId;
        }

        @NotNull
        /* renamed from: component2, reason: from getter */
        public final String getUrl() {
            return this.url;
        }

        @NotNull
        public final TripAssist copy(@NotNull String tripViewId, @NotNull String url) {
            Intrinsics.checkNotNullParameter(tripViewId, "tripViewId");
            Intrinsics.checkNotNullParameter(url, "url");
            return new TripAssist(tripViewId, url);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof TripAssist)) {
                return false;
            }
            TripAssist tripAssist = (TripAssist) other;
            return Intrinsics.m123810e(this.tripViewId, tripAssist.tripViewId) && Intrinsics.m123810e(this.url, tripAssist.url);
        }

        @NotNull
        public final String getTripViewId() {
            return this.tripViewId;
        }

        @NotNull
        public final String getUrl() {
            return this.url;
        }

        public int hashCode() {
            return (this.tripViewId.hashCode() * 31) + this.url.hashCode();
        }

        @NotNull
        public String toString() {
            return "TripAssist(tripViewId=" + this.tripViewId + ", url=" + this.url + ")";
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public TripAssist(@NotNull String tripViewId, @NotNull String url) {
            super(null);
            Intrinsics.checkNotNullParameter(tripViewId, "tripViewId");
            Intrinsics.checkNotNullParameter(url, "url");
            this.tripViewId = tripViewId;
            this.url = url;
        }
    }

    /* compiled from: TripsViewArgs.kt */
    @Metadata(m122959d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\n\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0087\b\u0018\u0000 \"2\u00020\u0001:\u0002#\"B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005B%\b\u0010\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\t\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\u0004\u0010\nJ'\u0010\u0013\u001a\u00020\u00102\u0006\u0010\u000b\u001a\u00020\u00002\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\u000eH\u0001¢\u0006\u0004\b\u0011\u0010\u0012J\u0010\u0010\u0014\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0014\u0010\u0015J\u001a\u0010\u0016\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u0002HÆ\u0001¢\u0006\u0004\b\u0016\u0010\u0017J\u0010\u0010\u0018\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0018\u0010\u0015J\u0010\u0010\u0019\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0019\u0010\u001aJ\u001a\u0010\u001e\u001a\u00020\u001d2\b\u0010\u001c\u001a\u0004\u0018\u00010\u001bHÖ\u0003¢\u0006\u0004\b\u001e\u0010\u001fR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010 \u001a\u0004\b!\u0010\u0015¨\u0006$"}, m122960d2 = {"Lcom/expedia/bookings/androidcommon/navigation/TripsViewArgs$TripInviteDrawer;", "Lcom/expedia/bookings/androidcommon/navigation/TripsViewArgs;", "", "tripViewId", "<init>", "(Ljava/lang/String;)V", "", "seen0", "Lrw3/s2;", "serializationConstructorMarker", "(ILjava/lang/String;Lrw3/s2;)V", "self", "Lqw3/d;", "output", "Lpw3/f;", "serialDesc", "", "write$Self$AndroidCommon_release", "(Lcom/expedia/bookings/androidcommon/navigation/TripsViewArgs$TripInviteDrawer;Lqw3/d;Lpw3/f;)V", "write$Self", "component1", "()Ljava/lang/String;", "copy", "(Ljava/lang/String;)Lcom/expedia/bookings/androidcommon/navigation/TripsViewArgs$TripInviteDrawer;", "toString", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "getTripViewId", "Companion", "$serializer", "AndroidCommon_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    @InterfaceC56355p
    public static final /* data */ class TripInviteDrawer extends TripsViewArgs {
        public static final int $stable = 0;

        /* renamed from: Companion, reason: from kotlin metadata */
        @NotNull
        public static final Companion INSTANCE = new Companion(null);

        @NotNull
        private final String tripViewId;

        /* compiled from: TripsViewArgs.kt */
        @Metadata(m122959d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0087\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, m122960d2 = {"Lcom/expedia/bookings/androidcommon/navigation/TripsViewArgs$TripInviteDrawer$Companion;", "", "<init>", "()V", "Lnw3/d;", "Lcom/expedia/bookings/androidcommon/navigation/TripsViewArgs$TripInviteDrawer;", "serializer", "()Lnw3/d;", "AndroidCommon_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
        public static final class Companion {
            private Companion() {
            }

            @NotNull
            public final InterfaceC56343d<TripInviteDrawer> serializer() {
                return TripsViewArgs$TripInviteDrawer$$serializer.INSTANCE;
            }

            public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public /* synthetic */ TripInviteDrawer(int i14, String str, C66281s2 c66281s2) {
            super(i14, c66281s2);
            if (1 != (i14 & 1)) {
                C66206d2.m207664a(i14, 1, TripsViewArgs$TripInviteDrawer$$serializer.INSTANCE.getDescriptor());
            }
            this.tripViewId = str;
        }

        public static /* synthetic */ TripInviteDrawer copy$default(TripInviteDrawer tripInviteDrawer, String str, int i14, Object obj) {
            if ((i14 & 1) != 0) {
                str = tripInviteDrawer.tripViewId;
            }
            return tripInviteDrawer.copy(str);
        }

        @JvmStatic
        public static final /* synthetic */ void write$Self$AndroidCommon_release(TripInviteDrawer self, InterfaceC63334d output, InterfaceC61517f serialDesc) {
            TripsViewArgs.write$Self(self, output, serialDesc);
            output.mo196984w(serialDesc, 0, self.tripViewId);
        }

        @NotNull
        /* renamed from: component1, reason: from getter */
        public final String getTripViewId() {
            return this.tripViewId;
        }

        @NotNull
        public final TripInviteDrawer copy(@NotNull String tripViewId) {
            Intrinsics.checkNotNullParameter(tripViewId, "tripViewId");
            return new TripInviteDrawer(tripViewId);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof TripInviteDrawer) && Intrinsics.m123810e(this.tripViewId, ((TripInviteDrawer) other).tripViewId);
        }

        @NotNull
        public final String getTripViewId() {
            return this.tripViewId;
        }

        public int hashCode() {
            return this.tripViewId.hashCode();
        }

        @NotNull
        public String toString() {
            return "TripInviteDrawer(tripViewId=" + this.tripViewId + ")";
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public TripInviteDrawer(@NotNull String tripViewId) {
            super(null);
            Intrinsics.checkNotNullParameter(tripViewId, "tripViewId");
            this.tripViewId = tripViewId;
        }
    }

    /* compiled from: TripsViewArgs.kt */
    @Metadata(m122959d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\n\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0087\b\u0018\u0000 \"2\u00020\u0001:\u0002#\"B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005B%\b\u0010\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\t\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\u0004\u0010\nJ'\u0010\u0013\u001a\u00020\u00102\u0006\u0010\u000b\u001a\u00020\u00002\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\u000eH\u0001¢\u0006\u0004\b\u0011\u0010\u0012J\u0010\u0010\u0014\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0014\u0010\u0015J\u001a\u0010\u0016\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u0002HÆ\u0001¢\u0006\u0004\b\u0016\u0010\u0017J\u0010\u0010\u0018\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0018\u0010\u0015J\u0010\u0010\u0019\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0019\u0010\u001aJ\u001a\u0010\u001e\u001a\u00020\u001d2\b\u0010\u001c\u001a\u0004\u0018\u00010\u001bHÖ\u0003¢\u0006\u0004\b\u001e\u0010\u001fR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010 \u001a\u0004\b!\u0010\u0015¨\u0006$"}, m122960d2 = {"Lcom/expedia/bookings/androidcommon/navigation/TripsViewArgs$TripItineary;", "Lcom/expedia/bookings/androidcommon/navigation/TripsViewArgs;", "", "tripViewId", "<init>", "(Ljava/lang/String;)V", "", "seen0", "Lrw3/s2;", "serializationConstructorMarker", "(ILjava/lang/String;Lrw3/s2;)V", "self", "Lqw3/d;", "output", "Lpw3/f;", "serialDesc", "", "write$Self$AndroidCommon_release", "(Lcom/expedia/bookings/androidcommon/navigation/TripsViewArgs$TripItineary;Lqw3/d;Lpw3/f;)V", "write$Self", "component1", "()Ljava/lang/String;", "copy", "(Ljava/lang/String;)Lcom/expedia/bookings/androidcommon/navigation/TripsViewArgs$TripItineary;", "toString", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "getTripViewId", "Companion", "$serializer", "AndroidCommon_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    @InterfaceC56355p
    public static final /* data */ class TripItineary extends TripsViewArgs {
        public static final int $stable = 0;

        /* renamed from: Companion, reason: from kotlin metadata */
        @NotNull
        public static final Companion INSTANCE = new Companion(null);

        @NotNull
        private final String tripViewId;

        /* compiled from: TripsViewArgs.kt */
        @Metadata(m122959d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0087\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, m122960d2 = {"Lcom/expedia/bookings/androidcommon/navigation/TripsViewArgs$TripItineary$Companion;", "", "<init>", "()V", "Lnw3/d;", "Lcom/expedia/bookings/androidcommon/navigation/TripsViewArgs$TripItineary;", "serializer", "()Lnw3/d;", "AndroidCommon_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
        public static final class Companion {
            private Companion() {
            }

            @NotNull
            public final InterfaceC56343d<TripItineary> serializer() {
                return TripsViewArgs$TripItineary$$serializer.INSTANCE;
            }

            public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public /* synthetic */ TripItineary(int i14, String str, C66281s2 c66281s2) {
            super(i14, c66281s2);
            if (1 != (i14 & 1)) {
                C66206d2.m207664a(i14, 1, TripsViewArgs$TripItineary$$serializer.INSTANCE.getDescriptor());
            }
            this.tripViewId = str;
        }

        public static /* synthetic */ TripItineary copy$default(TripItineary tripItineary, String str, int i14, Object obj) {
            if ((i14 & 1) != 0) {
                str = tripItineary.tripViewId;
            }
            return tripItineary.copy(str);
        }

        @JvmStatic
        public static final /* synthetic */ void write$Self$AndroidCommon_release(TripItineary self, InterfaceC63334d output, InterfaceC61517f serialDesc) {
            TripsViewArgs.write$Self(self, output, serialDesc);
            output.mo196984w(serialDesc, 0, self.tripViewId);
        }

        @NotNull
        /* renamed from: component1, reason: from getter */
        public final String getTripViewId() {
            return this.tripViewId;
        }

        @NotNull
        public final TripItineary copy(@NotNull String tripViewId) {
            Intrinsics.checkNotNullParameter(tripViewId, "tripViewId");
            return new TripItineary(tripViewId);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof TripItineary) && Intrinsics.m123810e(this.tripViewId, ((TripItineary) other).tripViewId);
        }

        @NotNull
        public final String getTripViewId() {
            return this.tripViewId;
        }

        public int hashCode() {
            return this.tripViewId.hashCode();
        }

        @NotNull
        public String toString() {
            return "TripItineary(tripViewId=" + this.tripViewId + ")";
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public TripItineary(@NotNull String tripViewId) {
            super(null);
            Intrinsics.checkNotNullParameter(tripViewId, "tripViewId");
            this.tripViewId = tripViewId;
        }
    }

    /* compiled from: TripsViewArgs.kt */
    @Metadata(m122959d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\r\n\u0002\u0010\u0000\n\u0002\b\t\b\u0087\b\u0018\u0000 (2\u00020\u0001:\u0002)(B#\u0012\u0010\b\u0002\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0002\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bB3\b\u0010\u0012\u0006\u0010\n\u001a\u00020\t\u0012\u000e\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\b\u0010\f\u001a\u0004\u0018\u00010\u000b¢\u0006\u0004\b\u0007\u0010\rJ'\u0010\u0016\u001a\u00020\u00132\u0006\u0010\u000e\u001a\u00020\u00002\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0012\u001a\u00020\u0011H\u0001¢\u0006\u0004\b\u0014\u0010\u0015J\u0018\u0010\u0017\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u0017\u0010\u0018J\u0010\u0010\u0019\u001a\u00020\u0005HÆ\u0003¢\u0006\u0004\b\u0019\u0010\u001aJ,\u0010\u001b\u001a\u00020\u00002\u0010\b\u0002\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00022\b\b\u0002\u0010\u0006\u001a\u00020\u0005HÆ\u0001¢\u0006\u0004\b\u001b\u0010\u001cJ\u0010\u0010\u001d\u001a\u00020\u0003HÖ\u0001¢\u0006\u0004\b\u001d\u0010\u001eJ\u0010\u0010\u001f\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\u001f\u0010 J\u001a\u0010#\u001a\u00020\u00052\b\u0010\"\u001a\u0004\u0018\u00010!HÖ\u0003¢\u0006\u0004\b#\u0010$R\u001f\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0004\u0010%\u001a\u0004\b&\u0010\u0018R\u0017\u0010\u0006\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\u0006\u0010'\u001a\u0004\b\u0006\u0010\u001a¨\u0006*"}, m122960d2 = {"Lcom/expedia/bookings/androidcommon/navigation/TripsViewArgs$Trips;", "Lcom/expedia/bookings/androidcommon/navigation/TripsViewArgs;", "", "", "segments", "", "isInModalActivity", "<init>", "(Ljava/util/List;Z)V", "", "seen0", "Lrw3/s2;", "serializationConstructorMarker", "(ILjava/util/List;ZLrw3/s2;)V", "self", "Lqw3/d;", "output", "Lpw3/f;", "serialDesc", "", "write$Self$AndroidCommon_release", "(Lcom/expedia/bookings/androidcommon/navigation/TripsViewArgs$Trips;Lqw3/d;Lpw3/f;)V", "write$Self", "component1", "()Ljava/util/List;", "component2", "()Z", "copy", "(Ljava/util/List;Z)Lcom/expedia/bookings/androidcommon/navigation/TripsViewArgs$Trips;", "toString", "()Ljava/lang/String;", "hashCode", "()I", "", "other", "equals", "(Ljava/lang/Object;)Z", "Ljava/util/List;", "getSegments", "Z", "Companion", "$serializer", "AndroidCommon_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    @InterfaceC56355p
    public static final /* data */ class Trips extends TripsViewArgs {
        private final boolean isInModalActivity;
        private final List<String> segments;

        /* renamed from: Companion, reason: from kotlin metadata */
        @NotNull
        public static final Companion INSTANCE = new Companion(null);
        public static final int $stable = 8;

        @JvmField
        @NotNull
        private static final InterfaceC56343d<Object>[] $childSerializers = {new C66213f(C66302x2.f265857a), null};

        /* compiled from: TripsViewArgs.kt */
        @Metadata(m122959d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0087\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, m122960d2 = {"Lcom/expedia/bookings/androidcommon/navigation/TripsViewArgs$Trips$Companion;", "", "<init>", "()V", "Lnw3/d;", "Lcom/expedia/bookings/androidcommon/navigation/TripsViewArgs$Trips;", "serializer", "()Lnw3/d;", "AndroidCommon_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
        public static final class Companion {
            private Companion() {
            }

            @NotNull
            public final InterfaceC56343d<Trips> serializer() {
                return TripsViewArgs$Trips$$serializer.INSTANCE;
            }

            public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        public Trips() {
            this((List) null, false, 3, (DefaultConstructorMarker) (0 == true ? 1 : 0));
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ Trips copy$default(Trips trips, List list, boolean z14, int i14, Object obj) {
            if ((i14 & 1) != 0) {
                list = trips.segments;
            }
            if ((i14 & 2) != 0) {
                z14 = trips.isInModalActivity;
            }
            return trips.copy(list, z14);
        }

        @JvmStatic
        public static final /* synthetic */ void write$Self$AndroidCommon_release(Trips self, InterfaceC63334d output, InterfaceC61517f serialDesc) {
            TripsViewArgs.write$Self(self, output, serialDesc);
            InterfaceC56343d<Object>[] interfaceC56343dArr = $childSerializers;
            if (output.mo196960F(serialDesc, 0) || self.segments != null) {
                output.mo196987z(serialDesc, 0, interfaceC56343dArr[0], self.segments);
            }
            if (output.mo196960F(serialDesc, 1) || self.isInModalActivity) {
                output.mo196970i(serialDesc, 1, self.isInModalActivity);
            }
        }

        public final List<String> component1() {
            return this.segments;
        }

        /* renamed from: component2, reason: from getter */
        public final boolean getIsInModalActivity() {
            return this.isInModalActivity;
        }

        @NotNull
        public final Trips copy(List<String> segments, boolean isInModalActivity) {
            return new Trips(segments, isInModalActivity);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Trips)) {
                return false;
            }
            Trips trips = (Trips) other;
            return Intrinsics.m123810e(this.segments, trips.segments) && this.isInModalActivity == trips.isInModalActivity;
        }

        public final List<String> getSegments() {
            return this.segments;
        }

        public int hashCode() {
            List<String> list = this.segments;
            return ((list == null ? 0 : list.hashCode()) * 31) + Boolean.hashCode(this.isInModalActivity);
        }

        public final boolean isInModalActivity() {
            return this.isInModalActivity;
        }

        @NotNull
        public String toString() {
            return "Trips(segments=" + this.segments + ", isInModalActivity=" + this.isInModalActivity + ")";
        }

        public /* synthetic */ Trips(int i14, List list, boolean z14, C66281s2 c66281s2) {
            super(i14, c66281s2);
            this.segments = (i14 & 1) == 0 ? null : list;
            if ((i14 & 2) == 0) {
                this.isInModalActivity = false;
            } else {
                this.isInModalActivity = z14;
            }
        }

        public Trips(List<String> list, boolean z14) {
            super(null);
            this.segments = list;
            this.isInModalActivity = z14;
        }

        public /* synthetic */ Trips(List list, boolean z14, int i14, DefaultConstructorMarker defaultConstructorMarker) {
            this((i14 & 1) != 0 ? null : list, (i14 & 2) != 0 ? false : z14);
        }
    }

    /* compiled from: TripsViewArgs.kt */
    @Metadata(m122959d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0007\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0087\b\u0018\u0000 #2\u00020\u0001:\u0002$#B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0001¢\u0006\u0004\b\u0003\u0010\u0004B%\b\u0010\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0001\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\u0003\u0010\tJ'\u0010\u0012\u001a\u00020\u000f2\u0006\u0010\n\u001a\u00020\u00002\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\rH\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0013\u001a\u00020\u0001HÆ\u0003¢\u0006\u0004\b\u0013\u0010\u0014J\u001a\u0010\u0015\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0001HÆ\u0001¢\u0006\u0004\b\u0015\u0010\u0016J\u0010\u0010\u0018\u001a\u00020\u0017HÖ\u0001¢\u0006\u0004\b\u0018\u0010\u0019J\u0010\u0010\u001a\u001a\u00020\u0005HÖ\u0001¢\u0006\u0004\b\u001a\u0010\u001bJ\u001a\u0010\u001f\u001a\u00020\u001e2\b\u0010\u001d\u001a\u0004\u0018\u00010\u001cHÖ\u0003¢\u0006\u0004\b\u001f\u0010 R\u0017\u0010\u0002\u001a\u00020\u00018\u0006¢\u0006\f\n\u0004\b\u0002\u0010!\u001a\u0004\b\"\u0010\u0014¨\u0006%"}, m122960d2 = {"Lcom/expedia/bookings/androidcommon/navigation/TripsViewArgs$TripsModal;", "Lcom/expedia/bookings/androidcommon/navigation/TripsViewArgs;", "args", "<init>", "(Lcom/expedia/bookings/androidcommon/navigation/TripsViewArgs;)V", "", "seen0", "Lrw3/s2;", "serializationConstructorMarker", "(ILcom/expedia/bookings/androidcommon/navigation/TripsViewArgs;Lrw3/s2;)V", "self", "Lqw3/d;", "output", "Lpw3/f;", "serialDesc", "", "write$Self$AndroidCommon_release", "(Lcom/expedia/bookings/androidcommon/navigation/TripsViewArgs$TripsModal;Lqw3/d;Lpw3/f;)V", "write$Self", "component1", "()Lcom/expedia/bookings/androidcommon/navigation/TripsViewArgs;", "copy", "(Lcom/expedia/bookings/androidcommon/navigation/TripsViewArgs;)Lcom/expedia/bookings/androidcommon/navigation/TripsViewArgs$TripsModal;", "", "toString", "()Ljava/lang/String;", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "Lcom/expedia/bookings/androidcommon/navigation/TripsViewArgs;", "getArgs", "Companion", "$serializer", "AndroidCommon_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    @InterfaceC56355p
    public static final /* data */ class TripsModal extends TripsViewArgs {
        public static final int $stable = 0;

        @NotNull
        private final TripsViewArgs args;

        /* renamed from: Companion, reason: from kotlin metadata */
        @NotNull
        public static final Companion INSTANCE = new Companion(null);

        @JvmField
        @NotNull
        private static final InterfaceC56343d<Object>[] $childSerializers = {TripsViewArgs.INSTANCE.serializer()};

        /* compiled from: TripsViewArgs.kt */
        @Metadata(m122959d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0087\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, m122960d2 = {"Lcom/expedia/bookings/androidcommon/navigation/TripsViewArgs$TripsModal$Companion;", "", "<init>", "()V", "Lnw3/d;", "Lcom/expedia/bookings/androidcommon/navigation/TripsViewArgs$TripsModal;", "serializer", "()Lnw3/d;", "AndroidCommon_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
        public static final class Companion {
            private Companion() {
            }

            @NotNull
            public final InterfaceC56343d<TripsModal> serializer() {
                return TripsViewArgs$TripsModal$$serializer.INSTANCE;
            }

            public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public /* synthetic */ TripsModal(int i14, TripsViewArgs tripsViewArgs, C66281s2 c66281s2) {
            super(i14, c66281s2);
            if (1 != (i14 & 1)) {
                C66206d2.m207664a(i14, 1, TripsViewArgs$TripsModal$$serializer.INSTANCE.getDescriptor());
            }
            this.args = tripsViewArgs;
        }

        public static /* synthetic */ TripsModal copy$default(TripsModal tripsModal, TripsViewArgs tripsViewArgs, int i14, Object obj) {
            if ((i14 & 1) != 0) {
                tripsViewArgs = tripsModal.args;
            }
            return tripsModal.copy(tripsViewArgs);
        }

        @JvmStatic
        public static final /* synthetic */ void write$Self$AndroidCommon_release(TripsModal self, InterfaceC63334d output, InterfaceC61517f serialDesc) {
            TripsViewArgs.write$Self(self, output, serialDesc);
            output.mo196976o(serialDesc, 0, $childSerializers[0], self.args);
        }

        @NotNull
        /* renamed from: component1, reason: from getter */
        public final TripsViewArgs getArgs() {
            return this.args;
        }

        @NotNull
        public final TripsModal copy(@NotNull TripsViewArgs args) {
            Intrinsics.checkNotNullParameter(args, "args");
            return new TripsModal(args);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof TripsModal) && Intrinsics.m123810e(this.args, ((TripsModal) other).args);
        }

        @NotNull
        public final TripsViewArgs getArgs() {
            return this.args;
        }

        public int hashCode() {
            return this.args.hashCode();
        }

        @NotNull
        public String toString() {
            return "TripsModal(args=" + this.args + ")";
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public TripsModal(@NotNull TripsViewArgs args) {
            super(null);
            Intrinsics.checkNotNullParameter(args, "args");
            this.args = args;
        }
    }

    /* compiled from: TripsViewArgs.kt */
    @Metadata(m122959d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0007\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\t\b\u0087\b\u0018\u0000 '2\u00020\u0001:\u0002('B\u0015\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002¢\u0006\u0004\b\u0005\u0010\u0006B+\b\u0010\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u000e\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0002\u0012\b\u0010\n\u001a\u0004\u0018\u00010\t¢\u0006\u0004\b\u0005\u0010\u000bJ'\u0010\u0014\u001a\u00020\u00112\u0006\u0010\f\u001a\u00020\u00002\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0010\u001a\u00020\u000fH\u0001¢\u0006\u0004\b\u0012\u0010\u0013J\u0016\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002HÆ\u0003¢\u0006\u0004\b\u0015\u0010\u0016J \u0010\u0017\u001a\u00020\u00002\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002HÆ\u0001¢\u0006\u0004\b\u0017\u0010\u0018J\u0010\u0010\u001a\u001a\u00020\u0019HÖ\u0001¢\u0006\u0004\b\u001a\u0010\u001bJ\u0010\u0010\u001c\u001a\u00020\u0007HÖ\u0001¢\u0006\u0004\b\u001c\u0010\u001dJ\u001a\u0010!\u001a\u00020 2\b\u0010\u001f\u001a\u0004\u0018\u00010\u001eHÖ\u0003¢\u0006\u0004\b!\u0010\"R&\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u0004\u0010#\u0012\u0004\b%\u0010&\u001a\u0004\b$\u0010\u0016¨\u0006)"}, m122960d2 = {"Lcom/expedia/bookings/androidcommon/navigation/TripsViewArgs$UpcomingAndPotential;", "Lcom/expedia/bookings/androidcommon/navigation/TripsViewArgs;", "", "Lcom/expedia/bookings/androidcommon/navigation/SearchedTrip;", "searchedTrips", "<init>", "(Ljava/util/List;)V", "", "seen0", "Lrw3/s2;", "serializationConstructorMarker", "(ILjava/util/List;Lrw3/s2;)V", "self", "Lqw3/d;", "output", "Lpw3/f;", "serialDesc", "", "write$Self$AndroidCommon_release", "(Lcom/expedia/bookings/androidcommon/navigation/TripsViewArgs$UpcomingAndPotential;Lqw3/d;Lpw3/f;)V", "write$Self", "component1", "()Ljava/util/List;", "copy", "(Ljava/util/List;)Lcom/expedia/bookings/androidcommon/navigation/TripsViewArgs$UpcomingAndPotential;", "", "toString", "()Ljava/lang/String;", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "Ljava/util/List;", "getSearchedTrips", "getSearchedTrips$annotations", "()V", "Companion", "$serializer", "AndroidCommon_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    @InterfaceC56355p
    public static final /* data */ class UpcomingAndPotential extends TripsViewArgs {

        @NotNull
        private final List<SearchedTrip> searchedTrips;

        /* renamed from: Companion, reason: from kotlin metadata */
        @NotNull
        public static final Companion INSTANCE = new Companion(null);
        public static final int $stable = 8;

        @JvmField
        @NotNull
        private static final InterfaceC56343d<Object>[] $childSerializers = {new C66213f(SearchedTrip$$serializer.INSTANCE)};

        /* compiled from: TripsViewArgs.kt */
        @Metadata(m122959d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0087\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, m122960d2 = {"Lcom/expedia/bookings/androidcommon/navigation/TripsViewArgs$UpcomingAndPotential$Companion;", "", "<init>", "()V", "Lnw3/d;", "Lcom/expedia/bookings/androidcommon/navigation/TripsViewArgs$UpcomingAndPotential;", "serializer", "()Lnw3/d;", "AndroidCommon_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
        public static final class Companion {
            private Companion() {
            }

            @NotNull
            public final InterfaceC56343d<UpcomingAndPotential> serializer() {
                return TripsViewArgs$UpcomingAndPotential$$serializer.INSTANCE;
            }

            public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public /* synthetic */ UpcomingAndPotential(int i14, List list, C66281s2 c66281s2) {
            super(i14, c66281s2);
            if (1 != (i14 & 1)) {
                C66206d2.m207664a(i14, 1, TripsViewArgs$UpcomingAndPotential$$serializer.INSTANCE.getDescriptor());
            }
            this.searchedTrips = list;
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ UpcomingAndPotential copy$default(UpcomingAndPotential upcomingAndPotential, List list, int i14, Object obj) {
            if ((i14 & 1) != 0) {
                list = upcomingAndPotential.searchedTrips;
            }
            return upcomingAndPotential.copy(list);
        }

        @JvmStatic
        public static final /* synthetic */ void write$Self$AndroidCommon_release(UpcomingAndPotential self, InterfaceC63334d output, InterfaceC61517f serialDesc) {
            TripsViewArgs.write$Self(self, output, serialDesc);
            output.mo196976o(serialDesc, 0, $childSerializers[0], self.searchedTrips);
        }

        @NotNull
        public final List<SearchedTrip> component1() {
            return this.searchedTrips;
        }

        @NotNull
        public final UpcomingAndPotential copy(@NotNull List<SearchedTrip> searchedTrips) {
            Intrinsics.checkNotNullParameter(searchedTrips, "searchedTrips");
            return new UpcomingAndPotential(searchedTrips);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof UpcomingAndPotential) && Intrinsics.m123810e(this.searchedTrips, ((UpcomingAndPotential) other).searchedTrips);
        }

        @NotNull
        public final List<SearchedTrip> getSearchedTrips() {
            return this.searchedTrips;
        }

        public int hashCode() {
            return this.searchedTrips.hashCode();
        }

        @NotNull
        public String toString() {
            return "UpcomingAndPotential(searchedTrips=" + this.searchedTrips + ")";
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public UpcomingAndPotential(@NotNull List<SearchedTrip> searchedTrips) {
            super(null);
            Intrinsics.checkNotNullParameter(searchedTrips, "searchedTrips");
            this.searchedTrips = searchedTrips;
        }

        @InterfaceC56355p
        public static /* synthetic */ void getSearchedTrips$annotations() {
        }
    }

    public /* synthetic */ TripsViewArgs(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final /* synthetic */ InterfaceC56343d _init_$_anonymous_() {
        return new C56352m("com.expedia.bookings.androidcommon.navigation.TripsViewArgs", Reflection.m123839c(TripsViewArgs.class), new KClass[]{Reflection.m123839c(Filtered.class), Reflection.m123839c(FindItinNumber.class), Reflection.m123839c(FindItinNumberResult.class), Reflection.m123839c(Invite.class), Reflection.m123839c(ItemDetails.class), Reflection.m123839c(ItemEssentialInfo.class), Reflection.m123839c(ItemManageGuests.class), Reflection.m123839c(ItemVoucher.class), Reflection.m123839c(ManageBooking.class), Reflection.m123839c(Overview.class), Reflection.m123839c(PostAncillary.class), Reflection.m123839c(Potential.class), Reflection.m123839c(PricingRewards.class), Reflection.m123839c(RideShare.class), Reflection.m123839c(SearchBooking.class), Reflection.m123839c(SearchBookingResult.class), Reflection.m123839c(TripAssist.class), Reflection.m123839c(TripInviteDrawer.class), Reflection.m123839c(TripItineary.class), Reflection.m123839c(Trips.class), Reflection.m123839c(TripsModal.class), Reflection.m123839c(UpcomingAndPotential.class)}, new InterfaceC56343d[]{TripsViewArgs$Filtered$$serializer.INSTANCE, TripsViewArgs$FindItinNumber$$serializer.INSTANCE, TripsViewArgs$FindItinNumberResult$$serializer.INSTANCE, TripsViewArgs$Invite$$serializer.INSTANCE, TripsViewArgs$ItemDetails$$serializer.INSTANCE, TripsViewArgs$ItemEssentialInfo$$serializer.INSTANCE, TripsViewArgs$ItemManageGuests$$serializer.INSTANCE, TripsViewArgs$ItemVoucher$$serializer.INSTANCE, TripsViewArgs$ManageBooking$$serializer.INSTANCE, TripsViewArgs$Overview$$serializer.INSTANCE, TripsViewArgs$PostAncillary$$serializer.INSTANCE, TripsViewArgs$Potential$$serializer.INSTANCE, TripsViewArgs$PricingRewards$$serializer.INSTANCE, TripsViewArgs$RideShare$$serializer.INSTANCE, TripsViewArgs$SearchBooking$$serializer.INSTANCE, TripsViewArgs$SearchBookingResult$$serializer.INSTANCE, TripsViewArgs$TripAssist$$serializer.INSTANCE, TripsViewArgs$TripInviteDrawer$$serializer.INSTANCE, TripsViewArgs$TripItineary$$serializer.INSTANCE, TripsViewArgs$Trips$$serializer.INSTANCE, TripsViewArgs$TripsModal$$serializer.INSTANCE, TripsViewArgs$UpcomingAndPotential$$serializer.INSTANCE}, new Annotation[0]);
    }

    private TripsViewArgs() {
    }

    /* compiled from: TripsViewArgs.kt */
    @Metadata(m122959d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010 \n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010$\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0011\n\u0002\u0010\u0000\n\u0002\b\u000f\b\u0087\b\u0018\u0000 62\u00020\u0001:\u000276BO\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\u0010\b\u0002\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u0005\u0012\b\b\u0002\u0010\b\u001a\u00020\u0007\u0012\u0016\b\u0002\u0010\n\u001a\u0010\u0012\u0004\u0012\u00020\u0002\u0012\u0006\u0012\u0004\u0018\u00010\u00020\t¢\u0006\u0004\b\u000b\u0010\fB_\b\u0010\u0012\u0006\u0010\u000e\u001a\u00020\r\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\u000e\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0016\u0010\n\u001a\u0012\u0012\u0004\u0012\u00020\u0002\u0012\u0006\u0012\u0004\u0018\u00010\u0002\u0018\u00010\t\u0012\b\u0010\u0010\u001a\u0004\u0018\u00010\u000f¢\u0006\u0004\b\u000b\u0010\u0011J'\u0010\u001a\u001a\u00020\u00172\u0006\u0010\u0012\u001a\u00020\u00002\u0006\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0016\u001a\u00020\u0015H\u0001¢\u0006\u0004\b\u0018\u0010\u0019J\u0010\u0010\u001b\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u001b\u0010\u001cJ\u0012\u0010\u001d\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u001d\u0010\u001cJ\u0018\u0010\u001e\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u0005HÆ\u0003¢\u0006\u0004\b\u001e\u0010\u001fJ\u0010\u0010 \u001a\u00020\u0007HÆ\u0003¢\u0006\u0004\b \u0010!J\u001e\u0010\"\u001a\u0010\u0012\u0004\u0012\u00020\u0002\u0012\u0006\u0012\u0004\u0018\u00010\u00020\tHÆ\u0003¢\u0006\u0004\b\"\u0010#JZ\u0010$\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00022\u0010\b\u0002\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u00052\b\b\u0002\u0010\b\u001a\u00020\u00072\u0016\b\u0002\u0010\n\u001a\u0010\u0012\u0004\u0012\u00020\u0002\u0012\u0006\u0012\u0004\u0018\u00010\u00020\tHÆ\u0001¢\u0006\u0004\b$\u0010%J\u0010\u0010&\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b&\u0010\u001cJ\u0010\u0010'\u001a\u00020\rHÖ\u0001¢\u0006\u0004\b'\u0010(J\u001a\u0010+\u001a\u00020\u00072\b\u0010*\u001a\u0004\u0018\u00010)HÖ\u0003¢\u0006\u0004\b+\u0010,R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010-\u001a\u0004\b.\u0010\u001cR\u0019\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0004\u0010-\u001a\u0004\b/\u0010\u001cR\u001f\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u00058\u0006¢\u0006\f\n\u0004\b\u0006\u00100\u001a\u0004\b1\u0010\u001fR\u0017\u0010\b\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\b\b\u00102\u001a\u0004\b3\u0010!R%\u0010\n\u001a\u0010\u0012\u0004\u0012\u00020\u0002\u0012\u0006\u0012\u0004\u0018\u00010\u00020\t8\u0006¢\u0006\f\n\u0004\b\n\u00104\u001a\u0004\b5\u0010#¨\u00068"}, m122960d2 = {"Lcom/expedia/bookings/androidcommon/navigation/TripsViewArgs$Overview;", "Lcom/expedia/bookings/androidcommon/navigation/TripsViewArgs;", "", "tripViewId", "inviteId", "", "segments", "", "skipTripHomeOnBack", "", "deepLinkQueryParams", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/util/List;ZLjava/util/Map;)V", "", "seen0", "Lrw3/s2;", "serializationConstructorMarker", "(ILjava/lang/String;Ljava/lang/String;Ljava/util/List;ZLjava/util/Map;Lrw3/s2;)V", "self", "Lqw3/d;", "output", "Lpw3/f;", "serialDesc", "", "write$Self$AndroidCommon_release", "(Lcom/expedia/bookings/androidcommon/navigation/TripsViewArgs$Overview;Lqw3/d;Lpw3/f;)V", "write$Self", "component1", "()Ljava/lang/String;", "component2", "component3", "()Ljava/util/List;", "component4", "()Z", "component5", "()Ljava/util/Map;", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/util/List;ZLjava/util/Map;)Lcom/expedia/bookings/androidcommon/navigation/TripsViewArgs$Overview;", "toString", "hashCode", "()I", "", "other", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "getTripViewId", "getInviteId", "Ljava/util/List;", "getSegments", "Z", "getSkipTripHomeOnBack", "Ljava/util/Map;", "getDeepLinkQueryParams", "Companion", "$serializer", "AndroidCommon_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    @InterfaceC56355p
    public static final /* data */ class Overview extends TripsViewArgs {

        @JvmField
        @NotNull
        private static final InterfaceC56343d<Object>[] $childSerializers;

        @NotNull
        private final Map<String, String> deepLinkQueryParams;
        private final String inviteId;
        private final List<String> segments;
        private final boolean skipTripHomeOnBack;

        @NotNull
        private final String tripViewId;

        /* renamed from: Companion, reason: from kotlin metadata */
        @NotNull
        public static final Companion INSTANCE = new Companion(null);
        public static final int $stable = 8;

        /* compiled from: TripsViewArgs.kt */
        @Metadata(m122959d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0087\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, m122960d2 = {"Lcom/expedia/bookings/androidcommon/navigation/TripsViewArgs$Overview$Companion;", "", "<init>", "()V", "Lnw3/d;", "Lcom/expedia/bookings/androidcommon/navigation/TripsViewArgs$Overview;", "serializer", "()Lnw3/d;", "AndroidCommon_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
        public static final class Companion {
            private Companion() {
            }

            @NotNull
            public final InterfaceC56343d<Overview> serializer() {
                return TripsViewArgs$Overview$$serializer.INSTANCE;
            }

            public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }
        }

        static {
            C66302x2 c66302x2 = C66302x2.f265857a;
            $childSerializers = new InterfaceC56343d[]{null, null, new C66213f(c66302x2), null, new C66195b1(c66302x2, C58471a.m182808u(c66302x2))};
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public /* synthetic */ Overview(int i14, String str, String str2, List list, boolean z14, Map map, C66281s2 c66281s2) {
            super(i14, c66281s2);
            if (1 != (i14 & 1)) {
                C66206d2.m207664a(i14, 1, TripsViewArgs$Overview$$serializer.INSTANCE.getDescriptor());
            }
            this.tripViewId = str;
            if ((i14 & 2) == 0) {
                this.inviteId = null;
            } else {
                this.inviteId = str2;
            }
            if ((i14 & 4) == 0) {
                this.segments = null;
            } else {
                this.segments = list;
            }
            if ((i14 & 8) == 0) {
                this.skipTripHomeOnBack = false;
            } else {
                this.skipTripHomeOnBack = z14;
            }
            if ((i14 & 16) == 0) {
                this.deepLinkQueryParams = C41077t.m123590j();
            } else {
                this.deepLinkQueryParams = map;
            }
        }

        public static /* synthetic */ Overview copy$default(Overview overview, String str, String str2, List list, boolean z14, Map map, int i14, Object obj) {
            if ((i14 & 1) != 0) {
                str = overview.tripViewId;
            }
            if ((i14 & 2) != 0) {
                str2 = overview.inviteId;
            }
            if ((i14 & 4) != 0) {
                list = overview.segments;
            }
            if ((i14 & 8) != 0) {
                z14 = overview.skipTripHomeOnBack;
            }
            if ((i14 & 16) != 0) {
                map = overview.deepLinkQueryParams;
            }
            Map map2 = map;
            List list2 = list;
            return overview.copy(str, str2, list2, z14, map2);
        }

        @JvmStatic
        public static final /* synthetic */ void write$Self$AndroidCommon_release(Overview self, InterfaceC63334d output, InterfaceC61517f serialDesc) {
            TripsViewArgs.write$Self(self, output, serialDesc);
            InterfaceC56343d<Object>[] interfaceC56343dArr = $childSerializers;
            output.mo196984w(serialDesc, 0, self.tripViewId);
            if (output.mo196960F(serialDesc, 1) || self.inviteId != null) {
                output.mo196987z(serialDesc, 1, C66302x2.f265857a, self.inviteId);
            }
            if (output.mo196960F(serialDesc, 2) || self.segments != null) {
                output.mo196987z(serialDesc, 2, interfaceC56343dArr[2], self.segments);
            }
            if (output.mo196960F(serialDesc, 3) || self.skipTripHomeOnBack) {
                output.mo196970i(serialDesc, 3, self.skipTripHomeOnBack);
            }
            if (!output.mo196960F(serialDesc, 4) && Intrinsics.m123810e(self.deepLinkQueryParams, C41077t.m123590j())) {
                return;
            }
            output.mo196976o(serialDesc, 4, interfaceC56343dArr[4], self.deepLinkQueryParams);
        }

        @NotNull
        /* renamed from: component1, reason: from getter */
        public final String getTripViewId() {
            return this.tripViewId;
        }

        /* renamed from: component2, reason: from getter */
        public final String getInviteId() {
            return this.inviteId;
        }

        public final List<String> component3() {
            return this.segments;
        }

        /* renamed from: component4, reason: from getter */
        public final boolean getSkipTripHomeOnBack() {
            return this.skipTripHomeOnBack;
        }

        @NotNull
        public final Map<String, String> component5() {
            return this.deepLinkQueryParams;
        }

        @NotNull
        public final Overview copy(@NotNull String tripViewId, String inviteId, List<String> segments, boolean skipTripHomeOnBack, @NotNull Map<String, String> deepLinkQueryParams) {
            Intrinsics.checkNotNullParameter(tripViewId, "tripViewId");
            Intrinsics.checkNotNullParameter(deepLinkQueryParams, "deepLinkQueryParams");
            return new Overview(tripViewId, inviteId, segments, skipTripHomeOnBack, deepLinkQueryParams);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Overview)) {
                return false;
            }
            Overview overview = (Overview) other;
            return Intrinsics.m123810e(this.tripViewId, overview.tripViewId) && Intrinsics.m123810e(this.inviteId, overview.inviteId) && Intrinsics.m123810e(this.segments, overview.segments) && this.skipTripHomeOnBack == overview.skipTripHomeOnBack && Intrinsics.m123810e(this.deepLinkQueryParams, overview.deepLinkQueryParams);
        }

        @NotNull
        public final Map<String, String> getDeepLinkQueryParams() {
            return this.deepLinkQueryParams;
        }

        public final String getInviteId() {
            return this.inviteId;
        }

        public final List<String> getSegments() {
            return this.segments;
        }

        public final boolean getSkipTripHomeOnBack() {
            return this.skipTripHomeOnBack;
        }

        @NotNull
        public final String getTripViewId() {
            return this.tripViewId;
        }

        public int hashCode() {
            int iHashCode = this.tripViewId.hashCode() * 31;
            String str = this.inviteId;
            int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
            List<String> list = this.segments;
            return ((((iHashCode2 + (list != null ? list.hashCode() : 0)) * 31) + Boolean.hashCode(this.skipTripHomeOnBack)) * 31) + this.deepLinkQueryParams.hashCode();
        }

        @NotNull
        public String toString() {
            return "Overview(tripViewId=" + this.tripViewId + ", inviteId=" + this.inviteId + ", segments=" + this.segments + ", skipTripHomeOnBack=" + this.skipTripHomeOnBack + ", deepLinkQueryParams=" + this.deepLinkQueryParams + ")";
        }

        public /* synthetic */ Overview(String str, String str2, List list, boolean z14, Map map, int i14, DefaultConstructorMarker defaultConstructorMarker) {
            this(str, (i14 & 2) != 0 ? null : str2, (i14 & 4) != 0 ? null : list, (i14 & 8) != 0 ? false : z14, (i14 & 16) != 0 ? C41077t.m123590j() : map);
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Overview(@NotNull String tripViewId, String str, List<String> list, boolean z14, @NotNull Map<String, String> deepLinkQueryParams) {
            super(null);
            Intrinsics.checkNotNullParameter(tripViewId, "tripViewId");
            Intrinsics.checkNotNullParameter(deepLinkQueryParams, "deepLinkQueryParams");
            this.tripViewId = tripViewId;
            this.inviteId = str;
            this.segments = list;
            this.skipTripHomeOnBack = z14;
            this.deepLinkQueryParams = deepLinkQueryParams;
        }
    }

    public /* synthetic */ TripsViewArgs(int i14, C66281s2 c66281s2) {
    }

    @JvmStatic
    public static final /* synthetic */ void write$Self(TripsViewArgs self, InterfaceC63334d output, InterfaceC61517f serialDesc) {
    }
}
