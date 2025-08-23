package com.expedia.bookings.data.sdui.trips;

import com.expedia.bookings.data.sdui.SDUITripsEmblem;
import com.expediagroup.p150ui.platform.mojo.protocol.model.LayoutGridElement;
import java.lang.annotation.Annotation;
import java.util.List;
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
import nw3.C56347h;
import nw3.C56352m;
import nw3.InterfaceC56343d;
import nw3.InterfaceC56355p;
import org.jetbrains.annotations.NotNull;
import pw3.InterfaceC61517f;
import qw3.InterfaceC63334d;
import rw3.C66206d2;
import rw3.C66213f;
import rw3.C66281s2;
import rw3.C66302x2;

/* compiled from: SDUITripsContent.kt */
@Metadata(m122959d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b7\u0018\u0000 \u00192\u00020\u0001:\u0005\u001a\u001b\u001c\u001d\u0019B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003B\u001b\b\u0016\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\u0002\u0010\bJ'\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\t\u001a\u00020\u00002\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\fH\u0007¢\u0006\u0004\b\u000f\u0010\u0010R\u0016\u0010\u0014\u001a\u0004\u0018\u00010\u00118&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0012\u0010\u0013R\u001a\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00110\u00158&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0016\u0010\u0017\u0082\u0001\u0004\u001e\u001f !¨\u0006\""}, m122960d2 = {"Lcom/expedia/bookings/data/sdui/trips/SDUITripsContent;", "", "<init>", "()V", "", "seen0", "Lrw3/s2;", "serializationConstructorMarker", "(ILrw3/s2;)V", "self", "Lqw3/d;", "output", "Lpw3/f;", "serialDesc", "", "write$Self", "(Lcom/expedia/bookings/data/sdui/trips/SDUITripsContent;Lqw3/d;Lpw3/f;)V", "", "getPrimary", "()Ljava/lang/String;", "primary", "", "getSecondaries", "()Ljava/util/List;", "secondaries", "Companion", "TripsContentColumns", "TripsContentList", "TripsEmblemsInlineContent", "TripsEmbeddedContentList", "Lcom/expedia/bookings/data/sdui/trips/SDUITripsContent$TripsContentColumns;", "Lcom/expedia/bookings/data/sdui/trips/SDUITripsContent$TripsContentList;", "Lcom/expedia/bookings/data/sdui/trips/SDUITripsContent$TripsEmbeddedContentList;", "Lcom/expedia/bookings/data/sdui/trips/SDUITripsContent$TripsEmblemsInlineContent;", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@InterfaceC56355p
/* loaded from: classes4.dex */
public abstract class SDUITripsContent {

    /* renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    @NotNull
    private static final Lazy<InterfaceC56343d<Object>> $cachedSerializer$delegate = LazyKt__LazyJVMKt.m122955a(LazyThreadSafetyMode.f159890e, new Function0() { // from class: com.expedia.bookings.data.sdui.trips.d
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return SDUITripsContent._init_$_anonymous_();
        }
    });

    /* compiled from: SDUITripsContent.kt */
    @Metadata(m122959d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, m122960d2 = {"Lcom/expedia/bookings/data/sdui/trips/SDUITripsContent$Companion;", "", "<init>", "()V", "Lnw3/d;", "Lcom/expedia/bookings/data/sdui/trips/SDUITripsContent;", "serializer", "()Lnw3/d;", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final class Companion {
        private Companion() {
        }

        private final /* synthetic */ InterfaceC56343d get$cachedSerializer() {
            return (InterfaceC56343d) SDUITripsContent.$cachedSerializer$delegate.getValue();
        }

        @NotNull
        public final InterfaceC56343d<SDUITripsContent> serializer() {
            return get$cachedSerializer();
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    /* compiled from: SDUITripsContent.kt */
    @Metadata(m122959d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\r\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\n\b\u0087\b\u0018\u0000 ,2\u00020\u0001:\u0002-,B-\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00020\u0004\u0012\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u0004¢\u0006\u0004\b\b\u0010\tBE\b\u0010\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\u000e\u0010\u0005\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u0004\u0012\u000e\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0004\u0012\b\u0010\r\u001a\u0004\u0018\u00010\f¢\u0006\u0004\b\b\u0010\u000eJ'\u0010\u0017\u001a\u00020\u00142\u0006\u0010\u000f\u001a\u00020\u00002\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0013\u001a\u00020\u0012H\u0001¢\u0006\u0004\b\u0015\u0010\u0016J\u0012\u0010\u0018\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u0018\u0010\u0019J\u0016\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00020\u0004HÆ\u0003¢\u0006\u0004\b\u001a\u0010\u001bJ\u0016\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u00060\u0004HÆ\u0003¢\u0006\u0004\b\u001c\u0010\u001bJ<\u0010\u001d\u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\u000e\b\u0002\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00020\u00042\u000e\b\u0002\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u0004HÆ\u0001¢\u0006\u0004\b\u001d\u0010\u001eJ\u0010\u0010\u001f\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u001f\u0010\u0019J\u0010\u0010 \u001a\u00020\nHÖ\u0001¢\u0006\u0004\b \u0010!J\u001a\u0010%\u001a\u00020$2\b\u0010#\u001a\u0004\u0018\u00010\"HÖ\u0003¢\u0006\u0004\b%\u0010&R\u001c\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0003\u0010'\u001a\u0004\b(\u0010\u0019R \u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00020\u00048\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0005\u0010)\u001a\u0004\b*\u0010\u001bR\u001d\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u00048\u0006¢\u0006\f\n\u0004\b\u0007\u0010)\u001a\u0004\b+\u0010\u001b¨\u0006."}, m122960d2 = {"Lcom/expedia/bookings/data/sdui/trips/SDUITripsContent$TripsContentColumns;", "Lcom/expedia/bookings/data/sdui/trips/SDUITripsContent;", "", "primary", "", "secondaries", "Lcom/expedia/bookings/data/sdui/trips/SDUITripsContent$TripsContentList;", LayoutGridElement.JSON_PROPERTY_COLUMNS, "<init>", "(Ljava/lang/String;Ljava/util/List;Ljava/util/List;)V", "", "seen0", "Lrw3/s2;", "serializationConstructorMarker", "(ILjava/lang/String;Ljava/util/List;Ljava/util/List;Lrw3/s2;)V", "self", "Lqw3/d;", "output", "Lpw3/f;", "serialDesc", "", "write$Self$ExpediaBookings_release", "(Lcom/expedia/bookings/data/sdui/trips/SDUITripsContent$TripsContentColumns;Lqw3/d;Lpw3/f;)V", "write$Self", "component1", "()Ljava/lang/String;", "component2", "()Ljava/util/List;", "component3", "copy", "(Ljava/lang/String;Ljava/util/List;Ljava/util/List;)Lcom/expedia/bookings/data/sdui/trips/SDUITripsContent$TripsContentColumns;", "toString", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "getPrimary", "Ljava/util/List;", "getSecondaries", "getColumns", "Companion", "$serializer", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    @InterfaceC56355p
    public static final /* data */ class TripsContentColumns extends SDUITripsContent {

        @NotNull
        private final List<TripsContentList> columns;
        private final String primary;

        @NotNull
        private final List<String> secondaries;

        /* renamed from: Companion, reason: from kotlin metadata */
        @NotNull
        public static final Companion INSTANCE = new Companion(null);

        @JvmField
        @NotNull
        private static final InterfaceC56343d<Object>[] $childSerializers = {null, new C66213f(C66302x2.f265857a), new C66213f(SDUITripsContent$TripsContentList$$serializer.INSTANCE)};

        /* compiled from: SDUITripsContent.kt */
        @Metadata(m122959d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, m122960d2 = {"Lcom/expedia/bookings/data/sdui/trips/SDUITripsContent$TripsContentColumns$Companion;", "", "<init>", "()V", "Lnw3/d;", "Lcom/expedia/bookings/data/sdui/trips/SDUITripsContent$TripsContentColumns;", "serializer", "()Lnw3/d;", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
        public static final class Companion {
            private Companion() {
            }

            @NotNull
            public final InterfaceC56343d<TripsContentColumns> serializer() {
                return SDUITripsContent$TripsContentColumns$$serializer.INSTANCE;
            }

            public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public /* synthetic */ TripsContentColumns(int i14, String str, List list, List list2, C66281s2 c66281s2) {
            super(i14, c66281s2);
            if (7 != (i14 & 7)) {
                C66206d2.m207664a(i14, 7, SDUITripsContent$TripsContentColumns$$serializer.INSTANCE.getDescriptor());
            }
            this.primary = str;
            this.secondaries = list;
            this.columns = list2;
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ TripsContentColumns copy$default(TripsContentColumns tripsContentColumns, String str, List list, List list2, int i14, Object obj) {
            if ((i14 & 1) != 0) {
                str = tripsContentColumns.primary;
            }
            if ((i14 & 2) != 0) {
                list = tripsContentColumns.secondaries;
            }
            if ((i14 & 4) != 0) {
                list2 = tripsContentColumns.columns;
            }
            return tripsContentColumns.copy(str, list, list2);
        }

        @JvmStatic
        public static final /* synthetic */ void write$Self$ExpediaBookings_release(TripsContentColumns self, InterfaceC63334d output, InterfaceC61517f serialDesc) {
            SDUITripsContent.write$Self(self, output, serialDesc);
            InterfaceC56343d<Object>[] interfaceC56343dArr = $childSerializers;
            output.mo196987z(serialDesc, 0, C66302x2.f265857a, self.getPrimary());
            output.mo196976o(serialDesc, 1, interfaceC56343dArr[1], self.getSecondaries());
            output.mo196976o(serialDesc, 2, interfaceC56343dArr[2], self.columns);
        }

        /* renamed from: component1, reason: from getter */
        public final String getPrimary() {
            return this.primary;
        }

        @NotNull
        public final List<String> component2() {
            return this.secondaries;
        }

        @NotNull
        public final List<TripsContentList> component3() {
            return this.columns;
        }

        @NotNull
        public final TripsContentColumns copy(String primary, @NotNull List<String> secondaries, @NotNull List<TripsContentList> columns) {
            Intrinsics.checkNotNullParameter(secondaries, "secondaries");
            Intrinsics.checkNotNullParameter(columns, "columns");
            return new TripsContentColumns(primary, secondaries, columns);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof TripsContentColumns)) {
                return false;
            }
            TripsContentColumns tripsContentColumns = (TripsContentColumns) other;
            return Intrinsics.m123810e(this.primary, tripsContentColumns.primary) && Intrinsics.m123810e(this.secondaries, tripsContentColumns.secondaries) && Intrinsics.m123810e(this.columns, tripsContentColumns.columns);
        }

        @NotNull
        public final List<TripsContentList> getColumns() {
            return this.columns;
        }

        @Override // com.expedia.bookings.data.sdui.trips.SDUITripsContent
        public String getPrimary() {
            return this.primary;
        }

        @Override // com.expedia.bookings.data.sdui.trips.SDUITripsContent
        @NotNull
        public List<String> getSecondaries() {
            return this.secondaries;
        }

        public int hashCode() {
            String str = this.primary;
            return ((((str == null ? 0 : str.hashCode()) * 31) + this.secondaries.hashCode()) * 31) + this.columns.hashCode();
        }

        @NotNull
        public String toString() {
            return "TripsContentColumns(primary=" + this.primary + ", secondaries=" + this.secondaries + ", columns=" + this.columns + ")";
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public TripsContentColumns(String str, @NotNull List<String> secondaries, @NotNull List<TripsContentList> columns) {
            super(null);
            Intrinsics.checkNotNullParameter(secondaries, "secondaries");
            Intrinsics.checkNotNullParameter(columns, "columns");
            this.primary = str;
            this.secondaries = secondaries;
            this.columns = columns;
        }
    }

    /* compiled from: SDUITripsContent.kt */
    @Metadata(m122959d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u000f\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\f\b\u0087\b\u0018\u0000 22\u00020\u0001:\u000232B5\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u0004¢\u0006\u0004\b\n\u0010\u000bBO\b\u0010\u0012\u0006\u0010\r\u001a\u00020\f\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\u000e\u0010\u0005\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\u000e\u0010\t\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u0004\u0012\b\u0010\u000f\u001a\u0004\u0018\u00010\u000e¢\u0006\u0004\b\n\u0010\u0010J'\u0010\u0019\u001a\u00020\u00162\u0006\u0010\u0011\u001a\u00020\u00002\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0015\u001a\u00020\u0014H\u0001¢\u0006\u0004\b\u0017\u0010\u0018J\u0012\u0010\u001a\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u001a\u0010\u001bJ\u0016\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u00020\u0004HÆ\u0003¢\u0006\u0004\b\u001c\u0010\u001dJ\u0010\u0010\u001e\u001a\u00020\u0006HÆ\u0003¢\u0006\u0004\b\u001e\u0010\u001fJ\u0016\u0010 \u001a\b\u0012\u0004\u0012\u00020\b0\u0004HÆ\u0003¢\u0006\u0004\b \u0010\u001dJF\u0010!\u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\u000e\b\u0002\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00020\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u00062\u000e\b\u0002\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u0004HÆ\u0001¢\u0006\u0004\b!\u0010\"J\u0010\u0010#\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b#\u0010\u001bJ\u0010\u0010$\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b$\u0010%J\u001a\u0010)\u001a\u00020(2\b\u0010'\u001a\u0004\u0018\u00010&HÖ\u0003¢\u0006\u0004\b)\u0010*R\u001c\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0003\u0010+\u001a\u0004\b,\u0010\u001bR \u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00020\u00048\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0005\u0010-\u001a\u0004\b.\u0010\u001dR\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u0007\u0010/\u001a\u0004\b0\u0010\u001fR\u001d\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u00048\u0006¢\u0006\f\n\u0004\b\t\u0010-\u001a\u0004\b1\u0010\u001d¨\u00064"}, m122960d2 = {"Lcom/expedia/bookings/data/sdui/trips/SDUITripsContent$TripsContentList;", "Lcom/expedia/bookings/data/sdui/trips/SDUITripsContent;", "", "primary", "", "secondaries", "Lcom/expedia/bookings/data/sdui/trips/SDUITripsContentTheme;", "style", "Lcom/expedia/bookings/data/sdui/trips/SDUITripsViewContentLineItem;", "items", "<init>", "(Ljava/lang/String;Ljava/util/List;Lcom/expedia/bookings/data/sdui/trips/SDUITripsContentTheme;Ljava/util/List;)V", "", "seen0", "Lrw3/s2;", "serializationConstructorMarker", "(ILjava/lang/String;Ljava/util/List;Lcom/expedia/bookings/data/sdui/trips/SDUITripsContentTheme;Ljava/util/List;Lrw3/s2;)V", "self", "Lqw3/d;", "output", "Lpw3/f;", "serialDesc", "", "write$Self$ExpediaBookings_release", "(Lcom/expedia/bookings/data/sdui/trips/SDUITripsContent$TripsContentList;Lqw3/d;Lpw3/f;)V", "write$Self", "component1", "()Ljava/lang/String;", "component2", "()Ljava/util/List;", "component3", "()Lcom/expedia/bookings/data/sdui/trips/SDUITripsContentTheme;", "component4", "copy", "(Ljava/lang/String;Ljava/util/List;Lcom/expedia/bookings/data/sdui/trips/SDUITripsContentTheme;Ljava/util/List;)Lcom/expedia/bookings/data/sdui/trips/SDUITripsContent$TripsContentList;", "toString", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "getPrimary", "Ljava/util/List;", "getSecondaries", "Lcom/expedia/bookings/data/sdui/trips/SDUITripsContentTheme;", "getStyle", "getItems", "Companion", "$serializer", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    @InterfaceC56355p
    public static final /* data */ class TripsContentList extends SDUITripsContent {

        @NotNull
        private final List<SDUITripsViewContentLineItem> items;
        private final String primary;

        @NotNull
        private final List<String> secondaries;

        @NotNull
        private final SDUITripsContentTheme style;

        /* renamed from: Companion, reason: from kotlin metadata */
        @NotNull
        public static final Companion INSTANCE = new Companion(null);

        @JvmField
        @NotNull
        private static final InterfaceC56343d<Object>[] $childSerializers = {null, new C66213f(C66302x2.f265857a), SDUITripsContentTheme.INSTANCE.serializer(), new C66213f(SDUITripsViewContentLineItem$$serializer.INSTANCE)};

        /* compiled from: SDUITripsContent.kt */
        @Metadata(m122959d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, m122960d2 = {"Lcom/expedia/bookings/data/sdui/trips/SDUITripsContent$TripsContentList$Companion;", "", "<init>", "()V", "Lnw3/d;", "Lcom/expedia/bookings/data/sdui/trips/SDUITripsContent$TripsContentList;", "serializer", "()Lnw3/d;", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
        public static final class Companion {
            private Companion() {
            }

            @NotNull
            public final InterfaceC56343d<TripsContentList> serializer() {
                return SDUITripsContent$TripsContentList$$serializer.INSTANCE;
            }

            public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public /* synthetic */ TripsContentList(int i14, String str, List list, SDUITripsContentTheme sDUITripsContentTheme, List list2, C66281s2 c66281s2) {
            super(i14, c66281s2);
            if (15 != (i14 & 15)) {
                C66206d2.m207664a(i14, 15, SDUITripsContent$TripsContentList$$serializer.INSTANCE.getDescriptor());
            }
            this.primary = str;
            this.secondaries = list;
            this.style = sDUITripsContentTheme;
            this.items = list2;
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ TripsContentList copy$default(TripsContentList tripsContentList, String str, List list, SDUITripsContentTheme sDUITripsContentTheme, List list2, int i14, Object obj) {
            if ((i14 & 1) != 0) {
                str = tripsContentList.primary;
            }
            if ((i14 & 2) != 0) {
                list = tripsContentList.secondaries;
            }
            if ((i14 & 4) != 0) {
                sDUITripsContentTheme = tripsContentList.style;
            }
            if ((i14 & 8) != 0) {
                list2 = tripsContentList.items;
            }
            return tripsContentList.copy(str, list, sDUITripsContentTheme, list2);
        }

        @JvmStatic
        public static final /* synthetic */ void write$Self$ExpediaBookings_release(TripsContentList self, InterfaceC63334d output, InterfaceC61517f serialDesc) {
            SDUITripsContent.write$Self(self, output, serialDesc);
            InterfaceC56343d<Object>[] interfaceC56343dArr = $childSerializers;
            output.mo196987z(serialDesc, 0, C66302x2.f265857a, self.getPrimary());
            output.mo196976o(serialDesc, 1, interfaceC56343dArr[1], self.getSecondaries());
            output.mo196976o(serialDesc, 2, interfaceC56343dArr[2], self.style);
            output.mo196976o(serialDesc, 3, interfaceC56343dArr[3], self.items);
        }

        /* renamed from: component1, reason: from getter */
        public final String getPrimary() {
            return this.primary;
        }

        @NotNull
        public final List<String> component2() {
            return this.secondaries;
        }

        @NotNull
        /* renamed from: component3, reason: from getter */
        public final SDUITripsContentTheme getStyle() {
            return this.style;
        }

        @NotNull
        public final List<SDUITripsViewContentLineItem> component4() {
            return this.items;
        }

        @NotNull
        public final TripsContentList copy(String primary, @NotNull List<String> secondaries, @NotNull SDUITripsContentTheme style, @NotNull List<SDUITripsViewContentLineItem> items) {
            Intrinsics.checkNotNullParameter(secondaries, "secondaries");
            Intrinsics.checkNotNullParameter(style, "style");
            Intrinsics.checkNotNullParameter(items, "items");
            return new TripsContentList(primary, secondaries, style, items);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof TripsContentList)) {
                return false;
            }
            TripsContentList tripsContentList = (TripsContentList) other;
            return Intrinsics.m123810e(this.primary, tripsContentList.primary) && Intrinsics.m123810e(this.secondaries, tripsContentList.secondaries) && this.style == tripsContentList.style && Intrinsics.m123810e(this.items, tripsContentList.items);
        }

        @NotNull
        public final List<SDUITripsViewContentLineItem> getItems() {
            return this.items;
        }

        @Override // com.expedia.bookings.data.sdui.trips.SDUITripsContent
        public String getPrimary() {
            return this.primary;
        }

        @Override // com.expedia.bookings.data.sdui.trips.SDUITripsContent
        @NotNull
        public List<String> getSecondaries() {
            return this.secondaries;
        }

        @NotNull
        public final SDUITripsContentTheme getStyle() {
            return this.style;
        }

        public int hashCode() {
            String str = this.primary;
            return ((((((str == null ? 0 : str.hashCode()) * 31) + this.secondaries.hashCode()) * 31) + this.style.hashCode()) * 31) + this.items.hashCode();
        }

        @NotNull
        public String toString() {
            return "TripsContentList(primary=" + this.primary + ", secondaries=" + this.secondaries + ", style=" + this.style + ", items=" + this.items + ")";
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public TripsContentList(String str, @NotNull List<String> secondaries, @NotNull SDUITripsContentTheme style, @NotNull List<SDUITripsViewContentLineItem> items) {
            super(null);
            Intrinsics.checkNotNullParameter(secondaries, "secondaries");
            Intrinsics.checkNotNullParameter(style, "style");
            Intrinsics.checkNotNullParameter(items, "items");
            this.primary = str;
            this.secondaries = secondaries;
            this.style = style;
            this.items = items;
        }
    }

    /* compiled from: SDUITripsContent.kt */
    @Metadata(m122959d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u000f\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\f\b\u0087\b\u0018\u0000 22\u00020\u0001:\u000232B7\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u000e\u0010\t\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u0004¢\u0006\u0004\b\n\u0010\u000bBO\b\u0010\u0012\u0006\u0010\r\u001a\u00020\f\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\u000e\u0010\u0005\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\u000e\u0010\t\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u0004\u0012\b\u0010\u000f\u001a\u0004\u0018\u00010\u000e¢\u0006\u0004\b\n\u0010\u0010J'\u0010\u0019\u001a\u00020\u00162\u0006\u0010\u0011\u001a\u00020\u00002\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0015\u001a\u00020\u0014H\u0001¢\u0006\u0004\b\u0017\u0010\u0018J\u0012\u0010\u001a\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u001a\u0010\u001bJ\u0016\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u00020\u0004HÆ\u0003¢\u0006\u0004\b\u001c\u0010\u001dJ\u0010\u0010\u001e\u001a\u00020\u0006HÆ\u0003¢\u0006\u0004\b\u001e\u0010\u001fJ\u0018\u0010 \u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\b \u0010\u001dJH\u0010!\u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\u000e\b\u0002\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00020\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u00062\u0010\b\u0002\u0010\t\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u0004HÆ\u0001¢\u0006\u0004\b!\u0010\"J\u0010\u0010#\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b#\u0010\u001bJ\u0010\u0010$\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b$\u0010%J\u001a\u0010)\u001a\u00020(2\b\u0010'\u001a\u0004\u0018\u00010&HÖ\u0003¢\u0006\u0004\b)\u0010*R\u001c\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0003\u0010+\u001a\u0004\b,\u0010\u001bR \u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00020\u00048\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0005\u0010-\u001a\u0004\b.\u0010\u001dR\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u0007\u0010/\u001a\u0004\b0\u0010\u001fR\u001f\u0010\t\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\t\u0010-\u001a\u0004\b1\u0010\u001d¨\u00064"}, m122960d2 = {"Lcom/expedia/bookings/data/sdui/trips/SDUITripsContent$TripsEmbeddedContentList;", "Lcom/expedia/bookings/data/sdui/trips/SDUITripsContent;", "", "primary", "", "secondaries", "Lcom/expedia/bookings/data/sdui/trips/SDUITripsContentTheme;", "theme", "Lcom/expedia/bookings/data/sdui/trips/SDUITripsEmbeddedContentLineItem;", "items", "<init>", "(Ljava/lang/String;Ljava/util/List;Lcom/expedia/bookings/data/sdui/trips/SDUITripsContentTheme;Ljava/util/List;)V", "", "seen0", "Lrw3/s2;", "serializationConstructorMarker", "(ILjava/lang/String;Ljava/util/List;Lcom/expedia/bookings/data/sdui/trips/SDUITripsContentTheme;Ljava/util/List;Lrw3/s2;)V", "self", "Lqw3/d;", "output", "Lpw3/f;", "serialDesc", "", "write$Self$ExpediaBookings_release", "(Lcom/expedia/bookings/data/sdui/trips/SDUITripsContent$TripsEmbeddedContentList;Lqw3/d;Lpw3/f;)V", "write$Self", "component1", "()Ljava/lang/String;", "component2", "()Ljava/util/List;", "component3", "()Lcom/expedia/bookings/data/sdui/trips/SDUITripsContentTheme;", "component4", "copy", "(Ljava/lang/String;Ljava/util/List;Lcom/expedia/bookings/data/sdui/trips/SDUITripsContentTheme;Ljava/util/List;)Lcom/expedia/bookings/data/sdui/trips/SDUITripsContent$TripsEmbeddedContentList;", "toString", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "getPrimary", "Ljava/util/List;", "getSecondaries", "Lcom/expedia/bookings/data/sdui/trips/SDUITripsContentTheme;", "getTheme", "getItems", "Companion", "$serializer", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    @InterfaceC56355p
    public static final /* data */ class TripsEmbeddedContentList extends SDUITripsContent {
        private final List<SDUITripsEmbeddedContentLineItem> items;
        private final String primary;

        @NotNull
        private final List<String> secondaries;

        @NotNull
        private final SDUITripsContentTheme theme;

        /* renamed from: Companion, reason: from kotlin metadata */
        @NotNull
        public static final Companion INSTANCE = new Companion(null);

        @JvmField
        @NotNull
        private static final InterfaceC56343d<Object>[] $childSerializers = {null, new C66213f(C66302x2.f265857a), SDUITripsContentTheme.INSTANCE.serializer(), new C66213f(SDUITripsEmbeddedContentLineItem$$serializer.INSTANCE)};

        /* compiled from: SDUITripsContent.kt */
        @Metadata(m122959d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, m122960d2 = {"Lcom/expedia/bookings/data/sdui/trips/SDUITripsContent$TripsEmbeddedContentList$Companion;", "", "<init>", "()V", "Lnw3/d;", "Lcom/expedia/bookings/data/sdui/trips/SDUITripsContent$TripsEmbeddedContentList;", "serializer", "()Lnw3/d;", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
        public static final class Companion {
            private Companion() {
            }

            @NotNull
            public final InterfaceC56343d<TripsEmbeddedContentList> serializer() {
                return SDUITripsContent$TripsEmbeddedContentList$$serializer.INSTANCE;
            }

            public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public /* synthetic */ TripsEmbeddedContentList(int i14, String str, List list, SDUITripsContentTheme sDUITripsContentTheme, List list2, C66281s2 c66281s2) {
            super(i14, c66281s2);
            if (15 != (i14 & 15)) {
                C66206d2.m207664a(i14, 15, SDUITripsContent$TripsEmbeddedContentList$$serializer.INSTANCE.getDescriptor());
            }
            this.primary = str;
            this.secondaries = list;
            this.theme = sDUITripsContentTheme;
            this.items = list2;
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ TripsEmbeddedContentList copy$default(TripsEmbeddedContentList tripsEmbeddedContentList, String str, List list, SDUITripsContentTheme sDUITripsContentTheme, List list2, int i14, Object obj) {
            if ((i14 & 1) != 0) {
                str = tripsEmbeddedContentList.primary;
            }
            if ((i14 & 2) != 0) {
                list = tripsEmbeddedContentList.secondaries;
            }
            if ((i14 & 4) != 0) {
                sDUITripsContentTheme = tripsEmbeddedContentList.theme;
            }
            if ((i14 & 8) != 0) {
                list2 = tripsEmbeddedContentList.items;
            }
            return tripsEmbeddedContentList.copy(str, list, sDUITripsContentTheme, list2);
        }

        @JvmStatic
        public static final /* synthetic */ void write$Self$ExpediaBookings_release(TripsEmbeddedContentList self, InterfaceC63334d output, InterfaceC61517f serialDesc) {
            SDUITripsContent.write$Self(self, output, serialDesc);
            InterfaceC56343d<Object>[] interfaceC56343dArr = $childSerializers;
            output.mo196987z(serialDesc, 0, C66302x2.f265857a, self.getPrimary());
            output.mo196976o(serialDesc, 1, interfaceC56343dArr[1], self.getSecondaries());
            output.mo196976o(serialDesc, 2, interfaceC56343dArr[2], self.theme);
            output.mo196987z(serialDesc, 3, interfaceC56343dArr[3], self.items);
        }

        /* renamed from: component1, reason: from getter */
        public final String getPrimary() {
            return this.primary;
        }

        @NotNull
        public final List<String> component2() {
            return this.secondaries;
        }

        @NotNull
        /* renamed from: component3, reason: from getter */
        public final SDUITripsContentTheme getTheme() {
            return this.theme;
        }

        public final List<SDUITripsEmbeddedContentLineItem> component4() {
            return this.items;
        }

        @NotNull
        public final TripsEmbeddedContentList copy(String primary, @NotNull List<String> secondaries, @NotNull SDUITripsContentTheme theme, List<SDUITripsEmbeddedContentLineItem> items) {
            Intrinsics.checkNotNullParameter(secondaries, "secondaries");
            Intrinsics.checkNotNullParameter(theme, "theme");
            return new TripsEmbeddedContentList(primary, secondaries, theme, items);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof TripsEmbeddedContentList)) {
                return false;
            }
            TripsEmbeddedContentList tripsEmbeddedContentList = (TripsEmbeddedContentList) other;
            return Intrinsics.m123810e(this.primary, tripsEmbeddedContentList.primary) && Intrinsics.m123810e(this.secondaries, tripsEmbeddedContentList.secondaries) && this.theme == tripsEmbeddedContentList.theme && Intrinsics.m123810e(this.items, tripsEmbeddedContentList.items);
        }

        public final List<SDUITripsEmbeddedContentLineItem> getItems() {
            return this.items;
        }

        @Override // com.expedia.bookings.data.sdui.trips.SDUITripsContent
        public String getPrimary() {
            return this.primary;
        }

        @Override // com.expedia.bookings.data.sdui.trips.SDUITripsContent
        @NotNull
        public List<String> getSecondaries() {
            return this.secondaries;
        }

        @NotNull
        public final SDUITripsContentTheme getTheme() {
            return this.theme;
        }

        public int hashCode() {
            String str = this.primary;
            int iHashCode = (((((str == null ? 0 : str.hashCode()) * 31) + this.secondaries.hashCode()) * 31) + this.theme.hashCode()) * 31;
            List<SDUITripsEmbeddedContentLineItem> list = this.items;
            return iHashCode + (list != null ? list.hashCode() : 0);
        }

        @NotNull
        public String toString() {
            return "TripsEmbeddedContentList(primary=" + this.primary + ", secondaries=" + this.secondaries + ", theme=" + this.theme + ", items=" + this.items + ")";
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public TripsEmbeddedContentList(String str, @NotNull List<String> secondaries, @NotNull SDUITripsContentTheme theme, List<SDUITripsEmbeddedContentLineItem> list) {
            super(null);
            Intrinsics.checkNotNullParameter(secondaries, "secondaries");
            Intrinsics.checkNotNullParameter(theme, "theme");
            this.primary = str;
            this.secondaries = secondaries;
            this.theme = theme;
            this.items = list;
        }
    }

    /* compiled from: SDUITripsContent.kt */
    @Metadata(m122959d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\r\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\n\b\u0087\b\u0018\u0000 ,2\u00020\u0001:\u0002-,B-\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00020\u0004\u0012\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u0004¢\u0006\u0004\b\b\u0010\tBE\b\u0010\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\u000e\u0010\u0005\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u0004\u0012\u000e\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0004\u0012\b\u0010\r\u001a\u0004\u0018\u00010\f¢\u0006\u0004\b\b\u0010\u000eJ'\u0010\u0017\u001a\u00020\u00142\u0006\u0010\u000f\u001a\u00020\u00002\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0013\u001a\u00020\u0012H\u0001¢\u0006\u0004\b\u0015\u0010\u0016J\u0012\u0010\u0018\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u0018\u0010\u0019J\u0016\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00020\u0004HÆ\u0003¢\u0006\u0004\b\u001a\u0010\u001bJ\u0016\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u00060\u0004HÆ\u0003¢\u0006\u0004\b\u001c\u0010\u001bJ<\u0010\u001d\u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\u000e\b\u0002\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00020\u00042\u000e\b\u0002\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u0004HÆ\u0001¢\u0006\u0004\b\u001d\u0010\u001eJ\u0010\u0010\u001f\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u001f\u0010\u0019J\u0010\u0010 \u001a\u00020\nHÖ\u0001¢\u0006\u0004\b \u0010!J\u001a\u0010%\u001a\u00020$2\b\u0010#\u001a\u0004\u0018\u00010\"HÖ\u0003¢\u0006\u0004\b%\u0010&R\u001c\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0003\u0010'\u001a\u0004\b(\u0010\u0019R \u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00020\u00048\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0005\u0010)\u001a\u0004\b*\u0010\u001bR\u001d\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u00048\u0006¢\u0006\f\n\u0004\b\u0007\u0010)\u001a\u0004\b+\u0010\u001b¨\u0006."}, m122960d2 = {"Lcom/expedia/bookings/data/sdui/trips/SDUITripsContent$TripsEmblemsInlineContent;", "Lcom/expedia/bookings/data/sdui/trips/SDUITripsContent;", "", "primary", "", "secondaries", "Lcom/expedia/bookings/data/sdui/SDUITripsEmblem;", "emblems", "<init>", "(Ljava/lang/String;Ljava/util/List;Ljava/util/List;)V", "", "seen0", "Lrw3/s2;", "serializationConstructorMarker", "(ILjava/lang/String;Ljava/util/List;Ljava/util/List;Lrw3/s2;)V", "self", "Lqw3/d;", "output", "Lpw3/f;", "serialDesc", "", "write$Self$ExpediaBookings_release", "(Lcom/expedia/bookings/data/sdui/trips/SDUITripsContent$TripsEmblemsInlineContent;Lqw3/d;Lpw3/f;)V", "write$Self", "component1", "()Ljava/lang/String;", "component2", "()Ljava/util/List;", "component3", "copy", "(Ljava/lang/String;Ljava/util/List;Ljava/util/List;)Lcom/expedia/bookings/data/sdui/trips/SDUITripsContent$TripsEmblemsInlineContent;", "toString", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "getPrimary", "Ljava/util/List;", "getSecondaries", "getEmblems", "Companion", "$serializer", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    @InterfaceC56355p
    public static final /* data */ class TripsEmblemsInlineContent extends SDUITripsContent {

        @NotNull
        private final List<SDUITripsEmblem> emblems;
        private final String primary;

        @NotNull
        private final List<String> secondaries;

        /* renamed from: Companion, reason: from kotlin metadata */
        @NotNull
        public static final Companion INSTANCE = new Companion(null);

        @JvmField
        @NotNull
        private static final InterfaceC56343d<Object>[] $childSerializers = {null, new C66213f(C66302x2.f265857a), new C66213f(new C56347h(Reflection.m123839c(SDUITripsEmblem.class), new Annotation[0]))};

        /* compiled from: SDUITripsContent.kt */
        @Metadata(m122959d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, m122960d2 = {"Lcom/expedia/bookings/data/sdui/trips/SDUITripsContent$TripsEmblemsInlineContent$Companion;", "", "<init>", "()V", "Lnw3/d;", "Lcom/expedia/bookings/data/sdui/trips/SDUITripsContent$TripsEmblemsInlineContent;", "serializer", "()Lnw3/d;", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
        public static final class Companion {
            private Companion() {
            }

            @NotNull
            public final InterfaceC56343d<TripsEmblemsInlineContent> serializer() {
                return SDUITripsContent$TripsEmblemsInlineContent$$serializer.INSTANCE;
            }

            public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public /* synthetic */ TripsEmblemsInlineContent(int i14, String str, List list, List list2, C66281s2 c66281s2) {
            super(i14, c66281s2);
            if (7 != (i14 & 7)) {
                C66206d2.m207664a(i14, 7, SDUITripsContent$TripsEmblemsInlineContent$$serializer.INSTANCE.getDescriptor());
            }
            this.primary = str;
            this.secondaries = list;
            this.emblems = list2;
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ TripsEmblemsInlineContent copy$default(TripsEmblemsInlineContent tripsEmblemsInlineContent, String str, List list, List list2, int i14, Object obj) {
            if ((i14 & 1) != 0) {
                str = tripsEmblemsInlineContent.primary;
            }
            if ((i14 & 2) != 0) {
                list = tripsEmblemsInlineContent.secondaries;
            }
            if ((i14 & 4) != 0) {
                list2 = tripsEmblemsInlineContent.emblems;
            }
            return tripsEmblemsInlineContent.copy(str, list, list2);
        }

        @JvmStatic
        public static final /* synthetic */ void write$Self$ExpediaBookings_release(TripsEmblemsInlineContent self, InterfaceC63334d output, InterfaceC61517f serialDesc) {
            SDUITripsContent.write$Self(self, output, serialDesc);
            InterfaceC56343d<Object>[] interfaceC56343dArr = $childSerializers;
            output.mo196987z(serialDesc, 0, C66302x2.f265857a, self.getPrimary());
            output.mo196976o(serialDesc, 1, interfaceC56343dArr[1], self.getSecondaries());
            output.mo196976o(serialDesc, 2, interfaceC56343dArr[2], self.emblems);
        }

        /* renamed from: component1, reason: from getter */
        public final String getPrimary() {
            return this.primary;
        }

        @NotNull
        public final List<String> component2() {
            return this.secondaries;
        }

        @NotNull
        public final List<SDUITripsEmblem> component3() {
            return this.emblems;
        }

        @NotNull
        public final TripsEmblemsInlineContent copy(String primary, @NotNull List<String> secondaries, @NotNull List<? extends SDUITripsEmblem> emblems) {
            Intrinsics.checkNotNullParameter(secondaries, "secondaries");
            Intrinsics.checkNotNullParameter(emblems, "emblems");
            return new TripsEmblemsInlineContent(primary, secondaries, emblems);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof TripsEmblemsInlineContent)) {
                return false;
            }
            TripsEmblemsInlineContent tripsEmblemsInlineContent = (TripsEmblemsInlineContent) other;
            return Intrinsics.m123810e(this.primary, tripsEmblemsInlineContent.primary) && Intrinsics.m123810e(this.secondaries, tripsEmblemsInlineContent.secondaries) && Intrinsics.m123810e(this.emblems, tripsEmblemsInlineContent.emblems);
        }

        @NotNull
        public final List<SDUITripsEmblem> getEmblems() {
            return this.emblems;
        }

        @Override // com.expedia.bookings.data.sdui.trips.SDUITripsContent
        public String getPrimary() {
            return this.primary;
        }

        @Override // com.expedia.bookings.data.sdui.trips.SDUITripsContent
        @NotNull
        public List<String> getSecondaries() {
            return this.secondaries;
        }

        public int hashCode() {
            String str = this.primary;
            return ((((str == null ? 0 : str.hashCode()) * 31) + this.secondaries.hashCode()) * 31) + this.emblems.hashCode();
        }

        @NotNull
        public String toString() {
            return "TripsEmblemsInlineContent(primary=" + this.primary + ", secondaries=" + this.secondaries + ", emblems=" + this.emblems + ")";
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public TripsEmblemsInlineContent(String str, @NotNull List<String> secondaries, @NotNull List<? extends SDUITripsEmblem> emblems) {
            super(null);
            Intrinsics.checkNotNullParameter(secondaries, "secondaries");
            Intrinsics.checkNotNullParameter(emblems, "emblems");
            this.primary = str;
            this.secondaries = secondaries;
            this.emblems = emblems;
        }
    }

    public /* synthetic */ SDUITripsContent(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final /* synthetic */ InterfaceC56343d _init_$_anonymous_() {
        return new C56352m("com.expedia.bookings.data.sdui.trips.SDUITripsContent", Reflection.m123839c(SDUITripsContent.class), new KClass[]{Reflection.m123839c(TripsContentColumns.class), Reflection.m123839c(TripsContentList.class), Reflection.m123839c(TripsEmbeddedContentList.class), Reflection.m123839c(TripsEmblemsInlineContent.class)}, new InterfaceC56343d[]{SDUITripsContent$TripsContentColumns$$serializer.INSTANCE, SDUITripsContent$TripsContentList$$serializer.INSTANCE, SDUITripsContent$TripsEmbeddedContentList$$serializer.INSTANCE, SDUITripsContent$TripsEmblemsInlineContent$$serializer.INSTANCE}, new Annotation[0]);
    }

    public abstract String getPrimary();

    @NotNull
    public abstract List<String> getSecondaries();

    private SDUITripsContent() {
    }

    public /* synthetic */ SDUITripsContent(int i14, C66281s2 c66281s2) {
    }

    @JvmStatic
    public static final /* synthetic */ void write$Self(SDUITripsContent self, InterfaceC63334d output, InterfaceC61517f serialDesc) {
    }
}
