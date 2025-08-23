package b62;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.GraphQLAction;
import h62.AbstractC31458d;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import p584rr.FlightListingsLoadedQuery;
import p714wr.FlightsDetailsAndFaresPresentation;
import tr.LoadedListingResultFragment;
import uz2.EGError;

/* compiled from: LoadedListingsSlicesHelper.kt */
@Metadata(m122959d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010$\n\u0002\u0010\b\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0019\b\u0081\b\u0018\u00002\u00020\u0001BÙ\u0001\u0012\u001c\b\u0002\u0010\u0006\u001a\u0016\u0012\u0004\u0012\u00020\u0003\u0012\f\u0012\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u00040\u0002\u0012\u0014\b\u0002\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b0\u0002\u0012\u0010\b\u0002\u0010\n\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0004\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u000b\u0012\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\r\u0012\u001a\b\u0002\u0010\u0010\u001a\u0014\u0012\u0004\u0012\u00020\u0003\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000f0\u00040\u0002\u0012\u001c\b\u0002\u0010\u0011\u001a\u0016\u0012\u0012\u0012\u0010\u0012\u0004\u0012\u00020\u0007\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u00020\u0004\u0012\u000e\b\u0002\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00120\u0004\u0012\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\u0014\u0012\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\u0007\u0012\u0010\b\u0002\u0010\u0017\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0004¢\u0006\u0004\b\u0018\u0010\u0019J\u0010\u0010\u001a\u001a\u00020\u0007HÖ\u0001¢\u0006\u0004\b\u001a\u0010\u001bJ\u0010\u0010\u001c\u001a\u00020\u0003HÖ\u0001¢\u0006\u0004\b\u001c\u0010\u001dJ\u001a\u0010 \u001a\u00020\u001f2\b\u0010\u001e\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b \u0010!R+\u0010\u0006\u001a\u0016\u0012\u0004\u0012\u00020\u0003\u0012\f\u0012\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u00040\u00028\u0006¢\u0006\f\n\u0004\b\"\u0010#\u001a\u0004\b$\u0010%R#\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b0\u00028\u0006¢\u0006\f\n\u0004\b&\u0010#\u001a\u0004\b'\u0010%R\u001f\u0010\n\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b(\u0010)\u001a\u0004\b&\u0010*R\u0019\u0010\f\u001a\u0004\u0018\u00010\u000b8\u0006¢\u0006\f\n\u0004\b+\u0010,\u001a\u0004\b-\u0010.R\u0019\u0010\u000e\u001a\u0004\u0018\u00010\r8\u0006¢\u0006\f\n\u0004\b/\u00100\u001a\u0004\b1\u00102R)\u0010\u0010\u001a\u0014\u0012\u0004\u0012\u00020\u0003\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000f0\u00040\u00028\u0006¢\u0006\f\n\u0004\b'\u0010#\u001a\u0004\b(\u0010%R+\u0010\u0011\u001a\u0016\u0012\u0012\u0012\u0010\u0012\u0004\u0012\u00020\u0007\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u00020\u00048\u0006¢\u0006\f\n\u0004\b$\u0010)\u001a\u0004\b+\u0010*R\u001d\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00120\u00048\u0006¢\u0006\f\n\u0004\b1\u0010)\u001a\u0004\b3\u0010*R\u0019\u0010\u0015\u001a\u0004\u0018\u00010\u00148\u0006¢\u0006\f\n\u0004\b-\u00104\u001a\u0004\b/\u00105R\u0019\u0010\u0016\u001a\u0004\u0018\u00010\u00078\u0006¢\u0006\f\n\u0004\b3\u00106\u001a\u0004\b\"\u0010\u001bR\u001f\u0010\u0017\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b7\u0010)\u001a\u0004\b7\u0010*¨\u00068"}, m122960d2 = {"Lb62/b;", "", "", "", "", "Ltr/d$c;", "loadedListingSlices", "", "Lwr/k6;", "loadedDnf", "combinedListings", "Lrr/a$i;", "pageTitle", "Lrr/a$h;", "noListing", "Luz2/b;", "egErrors", GraphQLAction.JSON_PROPERTY_EXTENSIONS, "Lh62/d;", "sliceErrors", "Ltr/d$b;", "listingAnalytics", "accessibilityMessage", "toasts", "<init>", "(Ljava/util/Map;Ljava/util/Map;Ljava/util/List;Lrr/a$i;Lrr/a$h;Ljava/util/Map;Ljava/util/List;Ljava/util/List;Ltr/d$b;Ljava/lang/String;Ljava/util/List;)V", "toString", "()Ljava/lang/String;", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/util/Map;", "g", "()Ljava/util/Map;", "b", PhoneLaunchActivity.TAG, PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Ljava/util/List;", "()Ljava/util/List;", "d", "Lrr/a$i;", "i", "()Lrr/a$i;", "e", "Lrr/a$h;", "h", "()Lrr/a$h;", "j", "Ltr/d$b;", "()Ltr/d$b;", "Ljava/lang/String;", "k", "flights_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: b62.b, reason: from toString */
/* loaded from: classes19.dex */
public final /* data */ class MergedSliceData {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    @NotNull
    public final Map<Integer, List<LoadedListingResultFragment.Listing>> loadedListingSlices;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    @NotNull
    public final Map<String, FlightsDetailsAndFaresPresentation> loadedDnf;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    public final List<LoadedListingResultFragment.Listing> combinedListings;

    /* renamed from: d, reason: from kotlin metadata and from toString */
    public final FlightListingsLoadedQuery.PageTitle pageTitle;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    public final FlightListingsLoadedQuery.NoListingMessaging noListing;

    /* renamed from: f, reason: from kotlin metadata and from toString */
    @NotNull
    public final Map<Integer, List<EGError>> egErrors;

    /* renamed from: g, reason: from kotlin metadata and from toString */
    @NotNull
    public final List<Map<String, Object>> extensions;

    /* renamed from: h, reason: from kotlin metadata and from toString */
    @NotNull
    public final List<AbstractC31458d> sliceErrors;

    /* renamed from: i, reason: from kotlin metadata and from toString */
    public final LoadedListingResultFragment.FlightsListingsAnalytics listingAnalytics;

    /* renamed from: j, reason: from kotlin metadata and from toString */
    public final String accessibilityMessage;

    /* renamed from: k, reason: from kotlin metadata and from toString */
    public final List<String> toasts;

    public MergedSliceData() {
        this(null, null, null, null, null, null, null, null, null, null, null, 2047, null);
    }

    /* renamed from: a, reason: from getter */
    public final String getAccessibilityMessage() {
        return this.accessibilityMessage;
    }

    /* renamed from: b */
    public final List<LoadedListingResultFragment.Listing> m27101b() {
        return this.combinedListings;
    }

    @NotNull
    /* renamed from: c */
    public final Map<Integer, List<EGError>> m27102c() {
        return this.egErrors;
    }

    @NotNull
    /* renamed from: d */
    public final List<Map<String, Object>> m27103d() {
        return this.extensions;
    }

    /* renamed from: e, reason: from getter */
    public final LoadedListingResultFragment.FlightsListingsAnalytics getListingAnalytics() {
        return this.listingAnalytics;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof MergedSliceData)) {
            return false;
        }
        MergedSliceData mergedSliceData = (MergedSliceData) other;
        return Intrinsics.m123810e(this.loadedListingSlices, mergedSliceData.loadedListingSlices) && Intrinsics.m123810e(this.loadedDnf, mergedSliceData.loadedDnf) && Intrinsics.m123810e(this.combinedListings, mergedSliceData.combinedListings) && Intrinsics.m123810e(this.pageTitle, mergedSliceData.pageTitle) && Intrinsics.m123810e(this.noListing, mergedSliceData.noListing) && Intrinsics.m123810e(this.egErrors, mergedSliceData.egErrors) && Intrinsics.m123810e(this.extensions, mergedSliceData.extensions) && Intrinsics.m123810e(this.sliceErrors, mergedSliceData.sliceErrors) && Intrinsics.m123810e(this.listingAnalytics, mergedSliceData.listingAnalytics) && Intrinsics.m123810e(this.accessibilityMessage, mergedSliceData.accessibilityMessage) && Intrinsics.m123810e(this.toasts, mergedSliceData.toasts);
    }

    @NotNull
    /* renamed from: f */
    public final Map<String, FlightsDetailsAndFaresPresentation> m27105f() {
        return this.loadedDnf;
    }

    @NotNull
    /* renamed from: g */
    public final Map<Integer, List<LoadedListingResultFragment.Listing>> m27106g() {
        return this.loadedListingSlices;
    }

    /* renamed from: h, reason: from getter */
    public final FlightListingsLoadedQuery.NoListingMessaging getNoListing() {
        return this.noListing;
    }

    public int hashCode() {
        int iHashCode = ((this.loadedListingSlices.hashCode() * 31) + this.loadedDnf.hashCode()) * 31;
        List<LoadedListingResultFragment.Listing> list = this.combinedListings;
        int iHashCode2 = (iHashCode + (list == null ? 0 : list.hashCode())) * 31;
        FlightListingsLoadedQuery.PageTitle pageTitle = this.pageTitle;
        int iHashCode3 = (iHashCode2 + (pageTitle == null ? 0 : pageTitle.hashCode())) * 31;
        FlightListingsLoadedQuery.NoListingMessaging noListingMessaging = this.noListing;
        int iHashCode4 = (((((((iHashCode3 + (noListingMessaging == null ? 0 : noListingMessaging.hashCode())) * 31) + this.egErrors.hashCode()) * 31) + this.extensions.hashCode()) * 31) + this.sliceErrors.hashCode()) * 31;
        LoadedListingResultFragment.FlightsListingsAnalytics flightsListingsAnalytics = this.listingAnalytics;
        int iHashCode5 = (iHashCode4 + (flightsListingsAnalytics == null ? 0 : flightsListingsAnalytics.hashCode())) * 31;
        String str = this.accessibilityMessage;
        int iHashCode6 = (iHashCode5 + (str == null ? 0 : str.hashCode())) * 31;
        List<String> list2 = this.toasts;
        return iHashCode6 + (list2 != null ? list2.hashCode() : 0);
    }

    /* renamed from: i, reason: from getter */
    public final FlightListingsLoadedQuery.PageTitle getPageTitle() {
        return this.pageTitle;
    }

    @NotNull
    /* renamed from: j */
    public final List<AbstractC31458d> m27109j() {
        return this.sliceErrors;
    }

    /* renamed from: k */
    public final List<String> m27110k() {
        return this.toasts;
    }

    @NotNull
    public String toString() {
        return "MergedSliceData(loadedListingSlices=" + this.loadedListingSlices + ", loadedDnf=" + this.loadedDnf + ", combinedListings=" + this.combinedListings + ", pageTitle=" + this.pageTitle + ", noListing=" + this.noListing + ", egErrors=" + this.egErrors + ", extensions=" + this.extensions + ", sliceErrors=" + this.sliceErrors + ", listingAnalytics=" + this.listingAnalytics + ", accessibilityMessage=" + this.accessibilityMessage + ", toasts=" + this.toasts + ")";
    }

    /* JADX WARN: Multi-variable type inference failed */
    public MergedSliceData(@NotNull Map<Integer, ? extends List<LoadedListingResultFragment.Listing>> loadedListingSlices, @NotNull Map<String, FlightsDetailsAndFaresPresentation> loadedDnf, List<LoadedListingResultFragment.Listing> list, FlightListingsLoadedQuery.PageTitle pageTitle, FlightListingsLoadedQuery.NoListingMessaging noListingMessaging, @NotNull Map<Integer, ? extends List<EGError>> egErrors, @NotNull List<? extends Map<String, ? extends Object>> extensions, @NotNull List<? extends AbstractC31458d> sliceErrors, LoadedListingResultFragment.FlightsListingsAnalytics flightsListingsAnalytics, String str, List<String> list2) {
        Intrinsics.checkNotNullParameter(loadedListingSlices, "loadedListingSlices");
        Intrinsics.checkNotNullParameter(loadedDnf, "loadedDnf");
        Intrinsics.checkNotNullParameter(egErrors, "egErrors");
        Intrinsics.checkNotNullParameter(extensions, "extensions");
        Intrinsics.checkNotNullParameter(sliceErrors, "sliceErrors");
        this.loadedListingSlices = loadedListingSlices;
        this.loadedDnf = loadedDnf;
        this.combinedListings = list;
        this.pageTitle = pageTitle;
        this.noListing = noListingMessaging;
        this.egErrors = egErrors;
        this.extensions = extensions;
        this.sliceErrors = sliceErrors;
        this.listingAnalytics = flightsListingsAnalytics;
        this.accessibilityMessage = str;
        this.toasts = list2;
    }

    /*  JADX ERROR: NullPointerException in pass: InitCodeVariables
        java.lang.NullPointerException
        */
    public /* synthetic */ MergedSliceData(java.util.Map r2, java.util.Map r3, java.util.List r4, p584rr.FlightListingsLoadedQuery.PageTitle r5, p584rr.FlightListingsLoadedQuery.NoListingMessaging r6, java.util.Map r7, java.util.List r8, java.util.List r9, tr.LoadedListingResultFragment.FlightsListingsAnalytics r10, java.lang.String r11, java.util.List r12, int r13, kotlin.jvm.internal.DefaultConstructorMarker r14) {
        /*
            r1 = this;
            r14 = r13 & 1
            if (r14 == 0) goto L9
            java.util.LinkedHashMap r2 = new java.util.LinkedHashMap
            r2.<init>()
        L9:
            r14 = r13 & 2
            if (r14 == 0) goto L11
            java.util.Map r3 = kotlin.collections.C41077t.m123590j()
        L11:
            r14 = r13 & 4
            if (r14 == 0) goto L19
            java.util.List r4 = kotlin.collections.C41063f.m123527n()
        L19:
            r14 = r13 & 8
            r0 = 0
            if (r14 == 0) goto L1f
            r5 = r0
        L1f:
            r14 = r13 & 16
            if (r14 == 0) goto L24
            r6 = r0
        L24:
            r14 = r13 & 32
            if (r14 == 0) goto L2c
            java.util.Map r7 = kotlin.collections.C41077t.m123590j()
        L2c:
            r14 = r13 & 64
            if (r14 == 0) goto L34
            java.util.List r8 = kotlin.collections.C41063f.m123527n()
        L34:
            r14 = r13 & 128(0x80, float:1.794E-43)
            if (r14 == 0) goto L3c
            java.util.List r9 = kotlin.collections.C41063f.m123527n()
        L3c:
            r14 = r13 & 256(0x100, float:3.59E-43)
            if (r14 == 0) goto L41
            r10 = r0
        L41:
            r14 = r13 & 512(0x200, float:7.175E-43)
            if (r14 == 0) goto L46
            r11 = r0
        L46:
            r13 = r13 & 1024(0x400, float:1.435E-42)
            if (r13 == 0) goto L57
            r14 = r0
            r12 = r10
            r13 = r11
            r10 = r8
            r11 = r9
            r8 = r6
            r9 = r7
            r6 = r4
            r7 = r5
            r4 = r2
            r5 = r3
            r3 = r1
            goto L63
        L57:
            r14 = r12
            r13 = r11
            r11 = r9
            r12 = r10
            r9 = r7
            r10 = r8
            r7 = r5
            r8 = r6
            r5 = r3
            r6 = r4
            r3 = r1
            r4 = r2
        L63:
            r3.<init>(r4, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: b62.MergedSliceData.<init>(java.util.Map, java.util.Map, java.util.List, rr.a$i, rr.a$h, java.util.Map, java.util.List, java.util.List, tr.d$b, java.lang.String, java.util.List, int, kotlin.jvm.internal.DefaultConstructorMarker):void");
    }
}
