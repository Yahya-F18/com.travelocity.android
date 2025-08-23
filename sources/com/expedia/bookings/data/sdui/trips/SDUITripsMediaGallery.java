package com.expedia.bookings.data.sdui.trips;

import com.expedia.bookings.data.sdui.SDUIAnalytics;
import com.expedia.bookings.data.sdui.SDUIAnalytics$$serializer;
import java.util.List;
import kotlin.Metadata;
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
import rw3.C66302x2;

/* compiled from: SDUITripsMediaGallery.kt */
@Metadata(m122959d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u000f\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\f\b\u0087\b\u0018\u0000 22\u00020\u0001:\u000232B5\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005\u0012\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bBI\b\u0010\u0012\u0006\u0010\r\u001a\u00020\f\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\u000e\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005\u0012\b\u0010\t\u001a\u0004\u0018\u00010\b\u0012\b\u0010\u000f\u001a\u0004\u0018\u00010\u000e¢\u0006\u0004\b\n\u0010\u0010J'\u0010\u0019\u001a\u00020\u00162\u0006\u0010\u0011\u001a\u00020\u00002\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0015\u001a\u00020\u0014H\u0001¢\u0006\u0004\b\u0017\u0010\u0018J\u0012\u0010\u001a\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u001a\u0010\u001bJ\u0012\u0010\u001c\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u001c\u0010\u001bJ\u0016\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005HÆ\u0003¢\u0006\u0004\b\u001d\u0010\u001eJ\u0010\u0010\u001f\u001a\u00020\bHÆ\u0003¢\u0006\u0004\b\u001f\u0010 JB\u0010!\u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00022\u000e\b\u0002\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\b\b\u0002\u0010\t\u001a\u00020\bHÆ\u0001¢\u0006\u0004\b!\u0010\"J\u0010\u0010#\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b#\u0010\u001bJ\u0010\u0010$\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b$\u0010%J\u001a\u0010)\u001a\u00020(2\b\u0010'\u001a\u0004\u0018\u00010&HÖ\u0003¢\u0006\u0004\b)\u0010*R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010+\u001a\u0004\b,\u0010\u001bR\u0019\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0004\u0010+\u001a\u0004\b-\u0010\u001bR\u001d\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u00058\u0006¢\u0006\f\n\u0004\b\u0007\u0010.\u001a\u0004\b/\u0010\u001eR\u0017\u0010\t\u001a\u00020\b8\u0006¢\u0006\f\n\u0004\b\t\u00100\u001a\u0004\b1\u0010 ¨\u00064"}, m122960d2 = {"Lcom/expedia/bookings/data/sdui/trips/SDUITripsMediaGallery;", "Lcom/expedia/bookings/data/sdui/trips/SDUITripsComposableElement;", "", "nextButtonText", "previousButtonText", "", "Lcom/expedia/bookings/data/sdui/trips/SDUITripsMedia;", "media", "Lcom/expedia/bookings/data/sdui/SDUIAnalytics;", "analytics", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Lcom/expedia/bookings/data/sdui/SDUIAnalytics;)V", "", "seen0", "Lrw3/s2;", "serializationConstructorMarker", "(ILjava/lang/String;Ljava/lang/String;Ljava/util/List;Lcom/expedia/bookings/data/sdui/SDUIAnalytics;Lrw3/s2;)V", "self", "Lqw3/d;", "output", "Lpw3/f;", "serialDesc", "", "write$Self$ExpediaBookings_release", "(Lcom/expedia/bookings/data/sdui/trips/SDUITripsMediaGallery;Lqw3/d;Lpw3/f;)V", "write$Self", "component1", "()Ljava/lang/String;", "component2", "component3", "()Ljava/util/List;", "component4", "()Lcom/expedia/bookings/data/sdui/SDUIAnalytics;", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Lcom/expedia/bookings/data/sdui/SDUIAnalytics;)Lcom/expedia/bookings/data/sdui/trips/SDUITripsMediaGallery;", "toString", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "getNextButtonText", "getPreviousButtonText", "Ljava/util/List;", "getMedia", "Lcom/expedia/bookings/data/sdui/SDUIAnalytics;", "getAnalytics", "Companion", "$serializer", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@InterfaceC56355p
/* loaded from: classes4.dex */
public final /* data */ class SDUITripsMediaGallery implements SDUITripsComposableElement {

    @NotNull
    private final SDUIAnalytics analytics;

    @NotNull
    private final List<SDUITripsMedia> media;
    private final String nextButtonText;
    private final String previousButtonText;

    /* renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    @JvmField
    @NotNull
    private static final InterfaceC56343d<Object>[] $childSerializers = {null, null, new C66213f(SDUITripsMedia$$serializer.INSTANCE), null};

    /* compiled from: SDUITripsMediaGallery.kt */
    @Metadata(m122959d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, m122960d2 = {"Lcom/expedia/bookings/data/sdui/trips/SDUITripsMediaGallery$Companion;", "", "<init>", "()V", "Lnw3/d;", "Lcom/expedia/bookings/data/sdui/trips/SDUITripsMediaGallery;", "serializer", "()Lnw3/d;", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final class Companion {
        private Companion() {
        }

        @NotNull
        public final InterfaceC56343d<SDUITripsMediaGallery> serializer() {
            return SDUITripsMediaGallery$$serializer.INSTANCE;
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    public /* synthetic */ SDUITripsMediaGallery(int i14, String str, String str2, List list, SDUIAnalytics sDUIAnalytics, C66281s2 c66281s2) {
        if (12 != (i14 & 12)) {
            C66206d2.m207664a(i14, 12, SDUITripsMediaGallery$$serializer.INSTANCE.getDescriptor());
        }
        if ((i14 & 1) == 0) {
            this.nextButtonText = null;
        } else {
            this.nextButtonText = str;
        }
        if ((i14 & 2) == 0) {
            this.previousButtonText = null;
        } else {
            this.previousButtonText = str2;
        }
        this.media = list;
        this.analytics = sDUIAnalytics;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ SDUITripsMediaGallery copy$default(SDUITripsMediaGallery sDUITripsMediaGallery, String str, String str2, List list, SDUIAnalytics sDUIAnalytics, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            str = sDUITripsMediaGallery.nextButtonText;
        }
        if ((i14 & 2) != 0) {
            str2 = sDUITripsMediaGallery.previousButtonText;
        }
        if ((i14 & 4) != 0) {
            list = sDUITripsMediaGallery.media;
        }
        if ((i14 & 8) != 0) {
            sDUIAnalytics = sDUITripsMediaGallery.analytics;
        }
        return sDUITripsMediaGallery.copy(str, str2, list, sDUIAnalytics);
    }

    @JvmStatic
    public static final /* synthetic */ void write$Self$ExpediaBookings_release(SDUITripsMediaGallery self, InterfaceC63334d output, InterfaceC61517f serialDesc) {
        InterfaceC56343d<Object>[] interfaceC56343dArr = $childSerializers;
        if (output.mo196960F(serialDesc, 0) || self.nextButtonText != null) {
            output.mo196987z(serialDesc, 0, C66302x2.f265857a, self.nextButtonText);
        }
        if (output.mo196960F(serialDesc, 1) || self.previousButtonText != null) {
            output.mo196987z(serialDesc, 1, C66302x2.f265857a, self.previousButtonText);
        }
        output.mo196976o(serialDesc, 2, interfaceC56343dArr[2], self.media);
        output.mo196976o(serialDesc, 3, SDUIAnalytics$$serializer.INSTANCE, self.analytics);
    }

    /* renamed from: component1, reason: from getter */
    public final String getNextButtonText() {
        return this.nextButtonText;
    }

    /* renamed from: component2, reason: from getter */
    public final String getPreviousButtonText() {
        return this.previousButtonText;
    }

    @NotNull
    public final List<SDUITripsMedia> component3() {
        return this.media;
    }

    @NotNull
    /* renamed from: component4, reason: from getter */
    public final SDUIAnalytics getAnalytics() {
        return this.analytics;
    }

    @NotNull
    public final SDUITripsMediaGallery copy(String nextButtonText, String previousButtonText, @NotNull List<SDUITripsMedia> media, @NotNull SDUIAnalytics analytics) {
        Intrinsics.checkNotNullParameter(media, "media");
        Intrinsics.checkNotNullParameter(analytics, "analytics");
        return new SDUITripsMediaGallery(nextButtonText, previousButtonText, media, analytics);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof SDUITripsMediaGallery)) {
            return false;
        }
        SDUITripsMediaGallery sDUITripsMediaGallery = (SDUITripsMediaGallery) other;
        return Intrinsics.m123810e(this.nextButtonText, sDUITripsMediaGallery.nextButtonText) && Intrinsics.m123810e(this.previousButtonText, sDUITripsMediaGallery.previousButtonText) && Intrinsics.m123810e(this.media, sDUITripsMediaGallery.media) && Intrinsics.m123810e(this.analytics, sDUITripsMediaGallery.analytics);
    }

    @NotNull
    public final SDUIAnalytics getAnalytics() {
        return this.analytics;
    }

    @NotNull
    public final List<SDUITripsMedia> getMedia() {
        return this.media;
    }

    public final String getNextButtonText() {
        return this.nextButtonText;
    }

    public final String getPreviousButtonText() {
        return this.previousButtonText;
    }

    public int hashCode() {
        String str = this.nextButtonText;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.previousButtonText;
        return ((((iHashCode + (str2 != null ? str2.hashCode() : 0)) * 31) + this.media.hashCode()) * 31) + this.analytics.hashCode();
    }

    @NotNull
    public String toString() {
        return "SDUITripsMediaGallery(nextButtonText=" + this.nextButtonText + ", previousButtonText=" + this.previousButtonText + ", media=" + this.media + ", analytics=" + this.analytics + ")";
    }

    public SDUITripsMediaGallery(String str, String str2, @NotNull List<SDUITripsMedia> media, @NotNull SDUIAnalytics analytics) {
        Intrinsics.checkNotNullParameter(media, "media");
        Intrinsics.checkNotNullParameter(analytics, "analytics");
        this.nextButtonText = str;
        this.previousButtonText = str2;
        this.media = media;
        this.analytics = analytics;
    }

    public /* synthetic */ SDUITripsMediaGallery(String str, String str2, List list, SDUIAnalytics sDUIAnalytics, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        this((i14 & 1) != 0 ? null : str, (i14 & 2) != 0 ? null : str2, list, sDUIAnalytics);
    }
}
