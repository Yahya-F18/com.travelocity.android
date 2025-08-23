package com.expedia.bookings.data.sdui;

import com.expedia.bookings.data.sdui.trips.SDUIButton;
import com.expedia.bookings.data.sdui.trips.SDUIButton$$serializer;
import java.lang.annotation.Annotation;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Metadata;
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
import rw3.C66281s2;

/* compiled from: SDUIToast.kt */
@Metadata(m122959d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b7\u0018\u0000 \u00192\u00020\u0001:\u0004\u001a\u001b\u001c\u0019B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003B\u001b\b\u0016\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\u0002\u0010\bJ'\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\t\u001a\u00020\u00002\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\fH\u0007¢\u0006\u0004\b\u000f\u0010\u0010R\u0014\u0010\u0014\u001a\u00020\u00118&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0012\u0010\u0013R\u0016\u0010\u0018\u001a\u0004\u0018\u00010\u00158&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0016\u0010\u0017\u0082\u0001\u0003\u001d\u001e\u001f¨\u0006 "}, m122960d2 = {"Lcom/expedia/bookings/data/sdui/SDUIToast;", "", "<init>", "()V", "", "seen0", "Lrw3/s2;", "serializationConstructorMarker", "(ILrw3/s2;)V", "self", "Lqw3/d;", "output", "Lpw3/f;", "serialDesc", "", "write$Self", "(Lcom/expedia/bookings/data/sdui/SDUIToast;Lqw3/d;Lpw3/f;)V", "", "getPrimary", "()Ljava/lang/String;", "primary", "Lcom/expedia/bookings/data/sdui/SDUIAnalytics;", "getImpressionTracking", "()Lcom/expedia/bookings/data/sdui/SDUIAnalytics;", "impressionTracking", "Companion", "SDUIInfoToast", "SDUIInlineActionToast", "SDUIStackedActionToast", "Lcom/expedia/bookings/data/sdui/SDUIToast$SDUIInfoToast;", "Lcom/expedia/bookings/data/sdui/SDUIToast$SDUIInlineActionToast;", "Lcom/expedia/bookings/data/sdui/SDUIToast$SDUIStackedActionToast;", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@InterfaceC56355p
/* loaded from: classes4.dex */
public abstract class SDUIToast {

    /* renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    @NotNull
    private static final Lazy<InterfaceC56343d<Object>> $cachedSerializer$delegate = LazyKt__LazyJVMKt.m122955a(LazyThreadSafetyMode.f159890e, new Function0() { // from class: com.expedia.bookings.data.sdui.c
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return SDUIToast._init_$_anonymous_();
        }
    });

    /* compiled from: SDUIToast.kt */
    @Metadata(m122959d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, m122960d2 = {"Lcom/expedia/bookings/data/sdui/SDUIToast$Companion;", "", "<init>", "()V", "Lnw3/d;", "Lcom/expedia/bookings/data/sdui/SDUIToast;", "serializer", "()Lnw3/d;", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final class Companion {
        private Companion() {
        }

        private final /* synthetic */ InterfaceC56343d get$cachedSerializer() {
            return (InterfaceC56343d) SDUIToast.$cachedSerializer$delegate.getValue();
        }

        @NotNull
        public final InterfaceC56343d<SDUIToast> serializer() {
            return get$cachedSerializer();
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    /* compiled from: SDUIToast.kt */
    @Metadata(m122959d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\f\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\t\b\u0087\b\u0018\u0000 (2\u00020\u0001:\u0002)(B\u0019\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007B/\b\u0010\u0012\u0006\u0010\t\u001a\u00020\b\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\n¢\u0006\u0004\b\u0006\u0010\fJ'\u0010\u0015\u001a\u00020\u00122\u0006\u0010\r\u001a\u00020\u00002\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0011\u001a\u00020\u0010H\u0001¢\u0006\u0004\b\u0013\u0010\u0014J\u0012\u0010\u0016\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u0016\u0010\u0017J\u0010\u0010\u0018\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\u0018\u0010\u0019J&\u0010\u001a\u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u0004HÆ\u0001¢\u0006\u0004\b\u001a\u0010\u001bJ\u0010\u0010\u001c\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u001c\u0010\u0019J\u0010\u0010\u001d\u001a\u00020\bHÖ\u0001¢\u0006\u0004\b\u001d\u0010\u001eJ\u001a\u0010\"\u001a\u00020!2\b\u0010 \u001a\u0004\u0018\u00010\u001fHÖ\u0003¢\u0006\u0004\b\"\u0010#R\u001c\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0003\u0010$\u001a\u0004\b%\u0010\u0017R\u001a\u0010\u0005\u001a\u00020\u00048\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0005\u0010&\u001a\u0004\b'\u0010\u0019¨\u0006*"}, m122960d2 = {"Lcom/expedia/bookings/data/sdui/SDUIToast$SDUIInfoToast;", "Lcom/expedia/bookings/data/sdui/SDUIToast;", "Lcom/expedia/bookings/data/sdui/SDUIAnalytics;", "impressionTracking", "", "primary", "<init>", "(Lcom/expedia/bookings/data/sdui/SDUIAnalytics;Ljava/lang/String;)V", "", "seen0", "Lrw3/s2;", "serializationConstructorMarker", "(ILcom/expedia/bookings/data/sdui/SDUIAnalytics;Ljava/lang/String;Lrw3/s2;)V", "self", "Lqw3/d;", "output", "Lpw3/f;", "serialDesc", "", "write$Self$ExpediaBookings_release", "(Lcom/expedia/bookings/data/sdui/SDUIToast$SDUIInfoToast;Lqw3/d;Lpw3/f;)V", "write$Self", "component1", "()Lcom/expedia/bookings/data/sdui/SDUIAnalytics;", "component2", "()Ljava/lang/String;", "copy", "(Lcom/expedia/bookings/data/sdui/SDUIAnalytics;Ljava/lang/String;)Lcom/expedia/bookings/data/sdui/SDUIToast$SDUIInfoToast;", "toString", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "Lcom/expedia/bookings/data/sdui/SDUIAnalytics;", "getImpressionTracking", "Ljava/lang/String;", "getPrimary", "Companion", "$serializer", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    @InterfaceC56354o("TripsInfoToast")
    @InterfaceC56355p
    public static final /* data */ class SDUIInfoToast extends SDUIToast {

        /* renamed from: Companion, reason: from kotlin metadata */
        @NotNull
        public static final Companion INSTANCE = new Companion(null);
        private final SDUIAnalytics impressionTracking;

        @NotNull
        private final String primary;

        /* compiled from: SDUIToast.kt */
        @Metadata(m122959d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, m122960d2 = {"Lcom/expedia/bookings/data/sdui/SDUIToast$SDUIInfoToast$Companion;", "", "<init>", "()V", "Lnw3/d;", "Lcom/expedia/bookings/data/sdui/SDUIToast$SDUIInfoToast;", "serializer", "()Lnw3/d;", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
        public static final class Companion {
            private Companion() {
            }

            @NotNull
            public final InterfaceC56343d<SDUIInfoToast> serializer() {
                return SDUIToast$SDUIInfoToast$$serializer.INSTANCE;
            }

            public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public /* synthetic */ SDUIInfoToast(int i14, SDUIAnalytics sDUIAnalytics, String str, C66281s2 c66281s2) {
            super(i14, c66281s2);
            if (3 != (i14 & 3)) {
                C66206d2.m207664a(i14, 3, SDUIToast$SDUIInfoToast$$serializer.INSTANCE.getDescriptor());
            }
            this.impressionTracking = sDUIAnalytics;
            this.primary = str;
        }

        public static /* synthetic */ SDUIInfoToast copy$default(SDUIInfoToast sDUIInfoToast, SDUIAnalytics sDUIAnalytics, String str, int i14, Object obj) {
            if ((i14 & 1) != 0) {
                sDUIAnalytics = sDUIInfoToast.impressionTracking;
            }
            if ((i14 & 2) != 0) {
                str = sDUIInfoToast.primary;
            }
            return sDUIInfoToast.copy(sDUIAnalytics, str);
        }

        @JvmStatic
        public static final /* synthetic */ void write$Self$ExpediaBookings_release(SDUIInfoToast self, InterfaceC63334d output, InterfaceC61517f serialDesc) {
            SDUIToast.write$Self(self, output, serialDesc);
            output.mo196987z(serialDesc, 0, SDUIAnalytics$$serializer.INSTANCE, self.getImpressionTracking());
            output.mo196984w(serialDesc, 1, self.getPrimary());
        }

        /* renamed from: component1, reason: from getter */
        public final SDUIAnalytics getImpressionTracking() {
            return this.impressionTracking;
        }

        @NotNull
        /* renamed from: component2, reason: from getter */
        public final String getPrimary() {
            return this.primary;
        }

        @NotNull
        public final SDUIInfoToast copy(SDUIAnalytics impressionTracking, @NotNull String primary) {
            Intrinsics.checkNotNullParameter(primary, "primary");
            return new SDUIInfoToast(impressionTracking, primary);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof SDUIInfoToast)) {
                return false;
            }
            SDUIInfoToast sDUIInfoToast = (SDUIInfoToast) other;
            return Intrinsics.m123810e(this.impressionTracking, sDUIInfoToast.impressionTracking) && Intrinsics.m123810e(this.primary, sDUIInfoToast.primary);
        }

        @Override // com.expedia.bookings.data.sdui.SDUIToast
        public SDUIAnalytics getImpressionTracking() {
            return this.impressionTracking;
        }

        @Override // com.expedia.bookings.data.sdui.SDUIToast
        @NotNull
        public String getPrimary() {
            return this.primary;
        }

        public int hashCode() {
            SDUIAnalytics sDUIAnalytics = this.impressionTracking;
            return ((sDUIAnalytics == null ? 0 : sDUIAnalytics.hashCode()) * 31) + this.primary.hashCode();
        }

        @NotNull
        public String toString() {
            return "SDUIInfoToast(impressionTracking=" + this.impressionTracking + ", primary=" + this.primary + ")";
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public SDUIInfoToast(SDUIAnalytics sDUIAnalytics, @NotNull String primary) {
            super(null);
            Intrinsics.checkNotNullParameter(primary, "primary");
            this.impressionTracking = sDUIAnalytics;
            this.primary = primary;
        }
    }

    /* compiled from: SDUIToast.kt */
    @Metadata(m122959d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u000e\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u000b\b\u0087\b\u0018\u0000 .2\u00020\u0001:\u0002/.B!\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tB9\b\u0010\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\r\u001a\u0004\u0018\u00010\f¢\u0006\u0004\b\b\u0010\u000eJ'\u0010\u0017\u001a\u00020\u00142\u0006\u0010\u000f\u001a\u00020\u00002\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0013\u001a\u00020\u0012H\u0001¢\u0006\u0004\b\u0015\u0010\u0016J\u0012\u0010\u0018\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u0018\u0010\u0019J\u0010\u0010\u001a\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\u001a\u0010\u001bJ\u0010\u0010\u001c\u001a\u00020\u0006HÆ\u0003¢\u0006\u0004\b\u001c\u0010\u001dJ0\u0010\u001e\u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u0006HÆ\u0001¢\u0006\u0004\b\u001e\u0010\u001fJ\u0010\u0010 \u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b \u0010\u001bJ\u0010\u0010!\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b!\u0010\"J\u001a\u0010&\u001a\u00020%2\b\u0010$\u001a\u0004\u0018\u00010#HÖ\u0003¢\u0006\u0004\b&\u0010'R\u001c\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0003\u0010(\u001a\u0004\b)\u0010\u0019R\u001a\u0010\u0005\u001a\u00020\u00048\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0005\u0010*\u001a\u0004\b+\u0010\u001bR\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u0007\u0010,\u001a\u0004\b-\u0010\u001d¨\u00060"}, m122960d2 = {"Lcom/expedia/bookings/data/sdui/SDUIToast$SDUIInlineActionToast;", "Lcom/expedia/bookings/data/sdui/SDUIToast;", "Lcom/expedia/bookings/data/sdui/SDUIAnalytics;", "impressionTracking", "", "primary", "Lcom/expedia/bookings/data/sdui/trips/SDUIButton;", "button", "<init>", "(Lcom/expedia/bookings/data/sdui/SDUIAnalytics;Ljava/lang/String;Lcom/expedia/bookings/data/sdui/trips/SDUIButton;)V", "", "seen0", "Lrw3/s2;", "serializationConstructorMarker", "(ILcom/expedia/bookings/data/sdui/SDUIAnalytics;Ljava/lang/String;Lcom/expedia/bookings/data/sdui/trips/SDUIButton;Lrw3/s2;)V", "self", "Lqw3/d;", "output", "Lpw3/f;", "serialDesc", "", "write$Self$ExpediaBookings_release", "(Lcom/expedia/bookings/data/sdui/SDUIToast$SDUIInlineActionToast;Lqw3/d;Lpw3/f;)V", "write$Self", "component1", "()Lcom/expedia/bookings/data/sdui/SDUIAnalytics;", "component2", "()Ljava/lang/String;", "component3", "()Lcom/expedia/bookings/data/sdui/trips/SDUIButton;", "copy", "(Lcom/expedia/bookings/data/sdui/SDUIAnalytics;Ljava/lang/String;Lcom/expedia/bookings/data/sdui/trips/SDUIButton;)Lcom/expedia/bookings/data/sdui/SDUIToast$SDUIInlineActionToast;", "toString", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "Lcom/expedia/bookings/data/sdui/SDUIAnalytics;", "getImpressionTracking", "Ljava/lang/String;", "getPrimary", "Lcom/expedia/bookings/data/sdui/trips/SDUIButton;", "getButton", "Companion", "$serializer", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    @InterfaceC56354o("TripsInlineActionToast")
    @InterfaceC56355p
    public static final /* data */ class SDUIInlineActionToast extends SDUIToast {

        /* renamed from: Companion, reason: from kotlin metadata */
        @NotNull
        public static final Companion INSTANCE = new Companion(null);

        @NotNull
        private final SDUIButton button;
        private final SDUIAnalytics impressionTracking;

        @NotNull
        private final String primary;

        /* compiled from: SDUIToast.kt */
        @Metadata(m122959d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, m122960d2 = {"Lcom/expedia/bookings/data/sdui/SDUIToast$SDUIInlineActionToast$Companion;", "", "<init>", "()V", "Lnw3/d;", "Lcom/expedia/bookings/data/sdui/SDUIToast$SDUIInlineActionToast;", "serializer", "()Lnw3/d;", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
        public static final class Companion {
            private Companion() {
            }

            @NotNull
            public final InterfaceC56343d<SDUIInlineActionToast> serializer() {
                return SDUIToast$SDUIInlineActionToast$$serializer.INSTANCE;
            }

            public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public /* synthetic */ SDUIInlineActionToast(int i14, SDUIAnalytics sDUIAnalytics, String str, SDUIButton sDUIButton, C66281s2 c66281s2) {
            super(i14, c66281s2);
            if (7 != (i14 & 7)) {
                C66206d2.m207664a(i14, 7, SDUIToast$SDUIInlineActionToast$$serializer.INSTANCE.getDescriptor());
            }
            this.impressionTracking = sDUIAnalytics;
            this.primary = str;
            this.button = sDUIButton;
        }

        public static /* synthetic */ SDUIInlineActionToast copy$default(SDUIInlineActionToast sDUIInlineActionToast, SDUIAnalytics sDUIAnalytics, String str, SDUIButton sDUIButton, int i14, Object obj) {
            if ((i14 & 1) != 0) {
                sDUIAnalytics = sDUIInlineActionToast.impressionTracking;
            }
            if ((i14 & 2) != 0) {
                str = sDUIInlineActionToast.primary;
            }
            if ((i14 & 4) != 0) {
                sDUIButton = sDUIInlineActionToast.button;
            }
            return sDUIInlineActionToast.copy(sDUIAnalytics, str, sDUIButton);
        }

        @JvmStatic
        public static final /* synthetic */ void write$Self$ExpediaBookings_release(SDUIInlineActionToast self, InterfaceC63334d output, InterfaceC61517f serialDesc) {
            SDUIToast.write$Self(self, output, serialDesc);
            output.mo196987z(serialDesc, 0, SDUIAnalytics$$serializer.INSTANCE, self.getImpressionTracking());
            output.mo196984w(serialDesc, 1, self.getPrimary());
            output.mo196976o(serialDesc, 2, SDUIButton$$serializer.INSTANCE, self.button);
        }

        /* renamed from: component1, reason: from getter */
        public final SDUIAnalytics getImpressionTracking() {
            return this.impressionTracking;
        }

        @NotNull
        /* renamed from: component2, reason: from getter */
        public final String getPrimary() {
            return this.primary;
        }

        @NotNull
        /* renamed from: component3, reason: from getter */
        public final SDUIButton getButton() {
            return this.button;
        }

        @NotNull
        public final SDUIInlineActionToast copy(SDUIAnalytics impressionTracking, @NotNull String primary, @NotNull SDUIButton button) {
            Intrinsics.checkNotNullParameter(primary, "primary");
            Intrinsics.checkNotNullParameter(button, "button");
            return new SDUIInlineActionToast(impressionTracking, primary, button);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof SDUIInlineActionToast)) {
                return false;
            }
            SDUIInlineActionToast sDUIInlineActionToast = (SDUIInlineActionToast) other;
            return Intrinsics.m123810e(this.impressionTracking, sDUIInlineActionToast.impressionTracking) && Intrinsics.m123810e(this.primary, sDUIInlineActionToast.primary) && Intrinsics.m123810e(this.button, sDUIInlineActionToast.button);
        }

        @NotNull
        public final SDUIButton getButton() {
            return this.button;
        }

        @Override // com.expedia.bookings.data.sdui.SDUIToast
        public SDUIAnalytics getImpressionTracking() {
            return this.impressionTracking;
        }

        @Override // com.expedia.bookings.data.sdui.SDUIToast
        @NotNull
        public String getPrimary() {
            return this.primary;
        }

        public int hashCode() {
            SDUIAnalytics sDUIAnalytics = this.impressionTracking;
            return ((((sDUIAnalytics == null ? 0 : sDUIAnalytics.hashCode()) * 31) + this.primary.hashCode()) * 31) + this.button.hashCode();
        }

        @NotNull
        public String toString() {
            return "SDUIInlineActionToast(impressionTracking=" + this.impressionTracking + ", primary=" + this.primary + ", button=" + this.button + ")";
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public SDUIInlineActionToast(SDUIAnalytics sDUIAnalytics, @NotNull String primary, @NotNull SDUIButton button) {
            super(null);
            Intrinsics.checkNotNullParameter(primary, "primary");
            Intrinsics.checkNotNullParameter(button, "button");
            this.impressionTracking = sDUIAnalytics;
            this.primary = primary;
            this.button = button;
        }
    }

    /* compiled from: SDUIToast.kt */
    @Metadata(m122959d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u000e\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u000b\b\u0087\b\u0018\u0000 .2\u00020\u0001:\u0002/.B!\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tB9\b\u0010\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\r\u001a\u0004\u0018\u00010\f¢\u0006\u0004\b\b\u0010\u000eJ'\u0010\u0017\u001a\u00020\u00142\u0006\u0010\u000f\u001a\u00020\u00002\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0013\u001a\u00020\u0012H\u0001¢\u0006\u0004\b\u0015\u0010\u0016J\u0012\u0010\u0018\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u0018\u0010\u0019J\u0010\u0010\u001a\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\u001a\u0010\u001bJ\u0010\u0010\u001c\u001a\u00020\u0006HÆ\u0003¢\u0006\u0004\b\u001c\u0010\u001dJ0\u0010\u001e\u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u0006HÆ\u0001¢\u0006\u0004\b\u001e\u0010\u001fJ\u0010\u0010 \u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b \u0010\u001bJ\u0010\u0010!\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b!\u0010\"J\u001a\u0010&\u001a\u00020%2\b\u0010$\u001a\u0004\u0018\u00010#HÖ\u0003¢\u0006\u0004\b&\u0010'R\u001c\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0003\u0010(\u001a\u0004\b)\u0010\u0019R\u001a\u0010\u0005\u001a\u00020\u00048\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0005\u0010*\u001a\u0004\b+\u0010\u001bR\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u0007\u0010,\u001a\u0004\b-\u0010\u001d¨\u00060"}, m122960d2 = {"Lcom/expedia/bookings/data/sdui/SDUIToast$SDUIStackedActionToast;", "Lcom/expedia/bookings/data/sdui/SDUIToast;", "Lcom/expedia/bookings/data/sdui/SDUIAnalytics;", "impressionTracking", "", "primary", "Lcom/expedia/bookings/data/sdui/trips/SDUIButton;", "button", "<init>", "(Lcom/expedia/bookings/data/sdui/SDUIAnalytics;Ljava/lang/String;Lcom/expedia/bookings/data/sdui/trips/SDUIButton;)V", "", "seen0", "Lrw3/s2;", "serializationConstructorMarker", "(ILcom/expedia/bookings/data/sdui/SDUIAnalytics;Ljava/lang/String;Lcom/expedia/bookings/data/sdui/trips/SDUIButton;Lrw3/s2;)V", "self", "Lqw3/d;", "output", "Lpw3/f;", "serialDesc", "", "write$Self$ExpediaBookings_release", "(Lcom/expedia/bookings/data/sdui/SDUIToast$SDUIStackedActionToast;Lqw3/d;Lpw3/f;)V", "write$Self", "component1", "()Lcom/expedia/bookings/data/sdui/SDUIAnalytics;", "component2", "()Ljava/lang/String;", "component3", "()Lcom/expedia/bookings/data/sdui/trips/SDUIButton;", "copy", "(Lcom/expedia/bookings/data/sdui/SDUIAnalytics;Ljava/lang/String;Lcom/expedia/bookings/data/sdui/trips/SDUIButton;)Lcom/expedia/bookings/data/sdui/SDUIToast$SDUIStackedActionToast;", "toString", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "Lcom/expedia/bookings/data/sdui/SDUIAnalytics;", "getImpressionTracking", "Ljava/lang/String;", "getPrimary", "Lcom/expedia/bookings/data/sdui/trips/SDUIButton;", "getButton", "Companion", "$serializer", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    @InterfaceC56354o("TripsStackedActionToast")
    @InterfaceC56355p
    public static final /* data */ class SDUIStackedActionToast extends SDUIToast {

        /* renamed from: Companion, reason: from kotlin metadata */
        @NotNull
        public static final Companion INSTANCE = new Companion(null);

        @NotNull
        private final SDUIButton button;
        private final SDUIAnalytics impressionTracking;

        @NotNull
        private final String primary;

        /* compiled from: SDUIToast.kt */
        @Metadata(m122959d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, m122960d2 = {"Lcom/expedia/bookings/data/sdui/SDUIToast$SDUIStackedActionToast$Companion;", "", "<init>", "()V", "Lnw3/d;", "Lcom/expedia/bookings/data/sdui/SDUIToast$SDUIStackedActionToast;", "serializer", "()Lnw3/d;", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
        public static final class Companion {
            private Companion() {
            }

            @NotNull
            public final InterfaceC56343d<SDUIStackedActionToast> serializer() {
                return SDUIToast$SDUIStackedActionToast$$serializer.INSTANCE;
            }

            public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public /* synthetic */ SDUIStackedActionToast(int i14, SDUIAnalytics sDUIAnalytics, String str, SDUIButton sDUIButton, C66281s2 c66281s2) {
            super(i14, c66281s2);
            if (7 != (i14 & 7)) {
                C66206d2.m207664a(i14, 7, SDUIToast$SDUIStackedActionToast$$serializer.INSTANCE.getDescriptor());
            }
            this.impressionTracking = sDUIAnalytics;
            this.primary = str;
            this.button = sDUIButton;
        }

        public static /* synthetic */ SDUIStackedActionToast copy$default(SDUIStackedActionToast sDUIStackedActionToast, SDUIAnalytics sDUIAnalytics, String str, SDUIButton sDUIButton, int i14, Object obj) {
            if ((i14 & 1) != 0) {
                sDUIAnalytics = sDUIStackedActionToast.impressionTracking;
            }
            if ((i14 & 2) != 0) {
                str = sDUIStackedActionToast.primary;
            }
            if ((i14 & 4) != 0) {
                sDUIButton = sDUIStackedActionToast.button;
            }
            return sDUIStackedActionToast.copy(sDUIAnalytics, str, sDUIButton);
        }

        @JvmStatic
        public static final /* synthetic */ void write$Self$ExpediaBookings_release(SDUIStackedActionToast self, InterfaceC63334d output, InterfaceC61517f serialDesc) {
            SDUIToast.write$Self(self, output, serialDesc);
            output.mo196987z(serialDesc, 0, SDUIAnalytics$$serializer.INSTANCE, self.getImpressionTracking());
            output.mo196984w(serialDesc, 1, self.getPrimary());
            output.mo196976o(serialDesc, 2, SDUIButton$$serializer.INSTANCE, self.button);
        }

        /* renamed from: component1, reason: from getter */
        public final SDUIAnalytics getImpressionTracking() {
            return this.impressionTracking;
        }

        @NotNull
        /* renamed from: component2, reason: from getter */
        public final String getPrimary() {
            return this.primary;
        }

        @NotNull
        /* renamed from: component3, reason: from getter */
        public final SDUIButton getButton() {
            return this.button;
        }

        @NotNull
        public final SDUIStackedActionToast copy(SDUIAnalytics impressionTracking, @NotNull String primary, @NotNull SDUIButton button) {
            Intrinsics.checkNotNullParameter(primary, "primary");
            Intrinsics.checkNotNullParameter(button, "button");
            return new SDUIStackedActionToast(impressionTracking, primary, button);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof SDUIStackedActionToast)) {
                return false;
            }
            SDUIStackedActionToast sDUIStackedActionToast = (SDUIStackedActionToast) other;
            return Intrinsics.m123810e(this.impressionTracking, sDUIStackedActionToast.impressionTracking) && Intrinsics.m123810e(this.primary, sDUIStackedActionToast.primary) && Intrinsics.m123810e(this.button, sDUIStackedActionToast.button);
        }

        @NotNull
        public final SDUIButton getButton() {
            return this.button;
        }

        @Override // com.expedia.bookings.data.sdui.SDUIToast
        public SDUIAnalytics getImpressionTracking() {
            return this.impressionTracking;
        }

        @Override // com.expedia.bookings.data.sdui.SDUIToast
        @NotNull
        public String getPrimary() {
            return this.primary;
        }

        public int hashCode() {
            SDUIAnalytics sDUIAnalytics = this.impressionTracking;
            return ((((sDUIAnalytics == null ? 0 : sDUIAnalytics.hashCode()) * 31) + this.primary.hashCode()) * 31) + this.button.hashCode();
        }

        @NotNull
        public String toString() {
            return "SDUIStackedActionToast(impressionTracking=" + this.impressionTracking + ", primary=" + this.primary + ", button=" + this.button + ")";
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public SDUIStackedActionToast(SDUIAnalytics sDUIAnalytics, @NotNull String primary, @NotNull SDUIButton button) {
            super(null);
            Intrinsics.checkNotNullParameter(primary, "primary");
            Intrinsics.checkNotNullParameter(button, "button");
            this.impressionTracking = sDUIAnalytics;
            this.primary = primary;
            this.button = button;
        }
    }

    public /* synthetic */ SDUIToast(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final /* synthetic */ InterfaceC56343d _init_$_anonymous_() {
        return new C56352m("com.expedia.bookings.data.sdui.SDUIToast", Reflection.m123839c(SDUIToast.class), new KClass[]{Reflection.m123839c(SDUIInfoToast.class), Reflection.m123839c(SDUIInlineActionToast.class), Reflection.m123839c(SDUIStackedActionToast.class)}, new InterfaceC56343d[]{SDUIToast$SDUIInfoToast$$serializer.INSTANCE, SDUIToast$SDUIInlineActionToast$$serializer.INSTANCE, SDUIToast$SDUIStackedActionToast$$serializer.INSTANCE}, new Annotation[0]);
    }

    public abstract SDUIAnalytics getImpressionTracking();

    @NotNull
    public abstract String getPrimary();

    private SDUIToast() {
    }

    public /* synthetic */ SDUIToast(int i14, C66281s2 c66281s2) {
    }

    @JvmStatic
    public static final /* synthetic */ void write$Self(SDUIToast self, InterfaceC63334d output, InterfaceC61517f serialDesc) {
    }
}
