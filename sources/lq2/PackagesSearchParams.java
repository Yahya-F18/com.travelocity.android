package lq2;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.p063eg.shareduicomponents.searchtools.forms.internal.typeaheadservice.SuggestionV4;
import java.util.List;
import java.util.Map;
import ke.Date;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import md0.ak2;
import md0.t11;
import org.jetbrains.annotations.NotNull;

/* compiled from: PackagesSearchParams.kt */
@Metadata(m122959d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010$\n\u0002\u0010\b\n\u0000\n\u0002\u0010 \n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b!\b\u0087\b\u0018\u00002\u00020\u0001BÉ\u0001\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0007\u0012\b\u0010\t\u001a\u0004\u0018\u00010\u0007\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0012\u0010\u000e\u001a\u000e\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\r0\f\u0012\u0018\u0010\u0010\u001a\u0014\u0012\u0004\u0012\u00020\r\u0012\n\u0012\b\u0012\u0004\u0012\u00020\r0\u000f0\f\u0012\u001a\b\u0002\u0010\u0011\u001a\u0014\u0012\u0004\u0012\u00020\r\u0012\n\u0012\b\u0012\u0004\u0012\u00020\r0\u000f0\f\u0012\u001a\b\u0002\u0010\u0012\u001a\u0014\u0012\u0004\u0012\u00020\r\u0012\n\u0012\b\u0012\u0004\u0012\u00020\r0\u000f0\f\u0012\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u0013\u0012\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\u0007\u0012\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\u0017\u0010\u0018J\u0010\u0010\u001a\u001a\u00020\u0019HÖ\u0001¢\u0006\u0004\b\u001a\u0010\u001bJ\u0010\u0010\u001c\u001a\u00020\rHÖ\u0001¢\u0006\u0004\b\u001c\u0010\u001dJ\u001a\u0010\u001f\u001a\u00020\n2\b\u0010\u001e\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u001f\u0010 R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b!\u0010\"\u001a\u0004\b#\u0010$R\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b%\u0010&\u001a\u0004\b'\u0010(R\u0019\u0010\u0006\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b)\u0010&\u001a\u0004\b!\u0010(R\u0019\u0010\b\u001a\u0004\u0018\u00010\u00078\u0006¢\u0006\f\n\u0004\b*\u0010+\u001a\u0004\b,\u0010-R\u0019\u0010\t\u001a\u0004\u0018\u00010\u00078\u0006¢\u0006\f\n\u0004\b.\u0010+\u001a\u0004\b%\u0010-R\u0017\u0010\u000b\u001a\u00020\n8\u0006¢\u0006\f\n\u0004\b'\u0010/\u001a\u0004\b\u000b\u00100R#\u0010\u000e\u001a\u000e\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\r0\f8\u0006¢\u0006\f\n\u0004\b#\u00101\u001a\u0004\b2\u00103R)\u0010\u0010\u001a\u0014\u0012\u0004\u0012\u00020\r\u0012\n\u0012\b\u0012\u0004\u0012\u00020\r0\u000f0\f8\u0006¢\u0006\f\n\u0004\b2\u00101\u001a\u0004\b4\u00103R)\u0010\u0011\u001a\u0014\u0012\u0004\u0012\u00020\r\u0012\n\u0012\b\u0012\u0004\u0012\u00020\r0\u000f0\f8\u0006¢\u0006\f\n\u0004\b4\u00101\u001a\u0004\b5\u00103R)\u0010\u0012\u001a\u0014\u0012\u0004\u0012\u00020\r\u0012\n\u0012\b\u0012\u0004\u0012\u00020\r0\u000f0\f8\u0006¢\u0006\f\n\u0004\b5\u00101\u001a\u0004\b6\u00103R\u0019\u0010\u0014\u001a\u0004\u0018\u00010\u00138\u0006¢\u0006\f\n\u0004\b6\u00107\u001a\u0004\b)\u00108R\u0019\u0010\u0015\u001a\u0004\u0018\u00010\u00078\u0006¢\u0006\f\n\u0004\b,\u0010+\u001a\u0004\b*\u0010-R\u0019\u0010\u0016\u001a\u0004\u0018\u00010\u00078\u0006¢\u0006\f\n\u0004\b9\u0010+\u001a\u0004\b.\u0010-¨\u0006:"}, m122960d2 = {"Llq2/q;", "", "Lmd0/ak2;", "packageType", "Lcom/eg/shareduicomponents/searchtools/forms/internal/typeaheadservice/SuggestionV4;", "origin", "destination", "Lke/z;", "startDate", "endDate", "", "isMultiRoomSearch", "", "", "roomAdults", "", "roomChildren", "roomInfantsInSeat", "roomInfantsOnLap", "Lmd0/t11;", "flightCabinClass", "hotelCheckInDate", "hotelCheckOutDate", "<init>", "(Lmd0/ak2;Lcom/eg/shareduicomponents/searchtools/forms/internal/typeaheadservice/SuggestionV4;Lcom/eg/shareduicomponents/searchtools/forms/internal/typeaheadservice/SuggestionV4;Lke/z;Lke/z;ZLjava/util/Map;Ljava/util/Map;Ljava/util/Map;Ljava/util/Map;Lmd0/t11;Lke/z;Lke/z;)V", "", "toString", "()Ljava/lang/String;", "hashCode", "()I", "other", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lmd0/ak2;", "g", "()Lmd0/ak2;", "b", "Lcom/eg/shareduicomponents/searchtools/forms/internal/typeaheadservice/SuggestionV4;", PhoneLaunchActivity.TAG, "()Lcom/eg/shareduicomponents/searchtools/forms/internal/typeaheadservice/SuggestionV4;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "d", "Lke/z;", "l", "()Lke/z;", "e", "Z", "()Z", "Ljava/util/Map;", "h", "()Ljava/util/Map;", "i", "j", "k", "Lmd0/t11;", "()Lmd0/t11;", "m", "search-tools_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: lq2.q, reason: from toString */
/* loaded from: classes2.dex */
public final /* data */ class PackagesSearchParams {

    /* renamed from: n */
    public static final int f181134n = 8;

    /* renamed from: a, reason: from kotlin metadata and from toString */
    @NotNull
    public final ak2 packageType;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    public final SuggestionV4 origin;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    public final SuggestionV4 destination;

    /* renamed from: d, reason: from kotlin metadata and from toString */
    public final Date startDate;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    public final Date endDate;

    /* renamed from: f, reason: from kotlin metadata and from toString */
    public final boolean isMultiRoomSearch;

    /* renamed from: g, reason: from kotlin metadata and from toString */
    @NotNull
    public final Map<Integer, Integer> roomAdults;

    /* renamed from: h, reason: from kotlin metadata and from toString */
    @NotNull
    public final Map<Integer, List<Integer>> roomChildren;

    /* renamed from: i, reason: from kotlin metadata and from toString */
    @NotNull
    public final Map<Integer, List<Integer>> roomInfantsInSeat;

    /* renamed from: j, reason: from kotlin metadata and from toString */
    @NotNull
    public final Map<Integer, List<Integer>> roomInfantsOnLap;

    /* renamed from: k, reason: from kotlin metadata and from toString */
    public final t11 flightCabinClass;

    /* renamed from: l, reason: from kotlin metadata and from toString */
    public final Date hotelCheckInDate;

    /* renamed from: m, reason: from kotlin metadata and from toString */
    public final Date hotelCheckOutDate;

    /* JADX WARN: Multi-variable type inference failed */
    public PackagesSearchParams(@NotNull ak2 packageType, SuggestionV4 suggestionV4, SuggestionV4 suggestionV42, Date date, Date date2, boolean z14, @NotNull Map<Integer, Integer> roomAdults, @NotNull Map<Integer, ? extends List<Integer>> roomChildren, @NotNull Map<Integer, ? extends List<Integer>> roomInfantsInSeat, @NotNull Map<Integer, ? extends List<Integer>> roomInfantsOnLap, t11 t11Var, Date date3, Date date4) {
        Intrinsics.checkNotNullParameter(packageType, "packageType");
        Intrinsics.checkNotNullParameter(roomAdults, "roomAdults");
        Intrinsics.checkNotNullParameter(roomChildren, "roomChildren");
        Intrinsics.checkNotNullParameter(roomInfantsInSeat, "roomInfantsInSeat");
        Intrinsics.checkNotNullParameter(roomInfantsOnLap, "roomInfantsOnLap");
        this.packageType = packageType;
        this.origin = suggestionV4;
        this.destination = suggestionV42;
        this.startDate = date;
        this.endDate = date2;
        this.isMultiRoomSearch = z14;
        this.roomAdults = roomAdults;
        this.roomChildren = roomChildren;
        this.roomInfantsInSeat = roomInfantsInSeat;
        this.roomInfantsOnLap = roomInfantsOnLap;
        this.flightCabinClass = t11Var;
        this.hotelCheckInDate = date3;
        this.hotelCheckOutDate = date4;
    }

    /* renamed from: a, reason: from getter */
    public final SuggestionV4 getDestination() {
        return this.destination;
    }

    /* renamed from: b, reason: from getter */
    public final Date getEndDate() {
        return this.endDate;
    }

    /* renamed from: c, reason: from getter */
    public final t11 getFlightCabinClass() {
        return this.flightCabinClass;
    }

    /* renamed from: d, reason: from getter */
    public final Date getHotelCheckInDate() {
        return this.hotelCheckInDate;
    }

    /* renamed from: e, reason: from getter */
    public final Date getHotelCheckOutDate() {
        return this.hotelCheckOutDate;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PackagesSearchParams)) {
            return false;
        }
        PackagesSearchParams packagesSearchParams = (PackagesSearchParams) other;
        return this.packageType == packagesSearchParams.packageType && Intrinsics.m123810e(this.origin, packagesSearchParams.origin) && Intrinsics.m123810e(this.destination, packagesSearchParams.destination) && Intrinsics.m123810e(this.startDate, packagesSearchParams.startDate) && Intrinsics.m123810e(this.endDate, packagesSearchParams.endDate) && this.isMultiRoomSearch == packagesSearchParams.isMultiRoomSearch && Intrinsics.m123810e(this.roomAdults, packagesSearchParams.roomAdults) && Intrinsics.m123810e(this.roomChildren, packagesSearchParams.roomChildren) && Intrinsics.m123810e(this.roomInfantsInSeat, packagesSearchParams.roomInfantsInSeat) && Intrinsics.m123810e(this.roomInfantsOnLap, packagesSearchParams.roomInfantsOnLap) && this.flightCabinClass == packagesSearchParams.flightCabinClass && Intrinsics.m123810e(this.hotelCheckInDate, packagesSearchParams.hotelCheckInDate) && Intrinsics.m123810e(this.hotelCheckOutDate, packagesSearchParams.hotelCheckOutDate);
    }

    /* renamed from: f, reason: from getter */
    public final SuggestionV4 getOrigin() {
        return this.origin;
    }

    @NotNull
    /* renamed from: g, reason: from getter */
    public final ak2 getPackageType() {
        return this.packageType;
    }

    @NotNull
    /* renamed from: h */
    public final Map<Integer, Integer> m142321h() {
        return this.roomAdults;
    }

    public int hashCode() {
        int iHashCode = this.packageType.hashCode() * 31;
        SuggestionV4 suggestionV4 = this.origin;
        int iHashCode2 = (iHashCode + (suggestionV4 == null ? 0 : suggestionV4.hashCode())) * 31;
        SuggestionV4 suggestionV42 = this.destination;
        int iHashCode3 = (iHashCode2 + (suggestionV42 == null ? 0 : suggestionV42.hashCode())) * 31;
        Date date = this.startDate;
        int iHashCode4 = (iHashCode3 + (date == null ? 0 : date.hashCode())) * 31;
        Date date2 = this.endDate;
        int iHashCode5 = (((((((((((iHashCode4 + (date2 == null ? 0 : date2.hashCode())) * 31) + Boolean.hashCode(this.isMultiRoomSearch)) * 31) + this.roomAdults.hashCode()) * 31) + this.roomChildren.hashCode()) * 31) + this.roomInfantsInSeat.hashCode()) * 31) + this.roomInfantsOnLap.hashCode()) * 31;
        t11 t11Var = this.flightCabinClass;
        int iHashCode6 = (iHashCode5 + (t11Var == null ? 0 : t11Var.hashCode())) * 31;
        Date date3 = this.hotelCheckInDate;
        int iHashCode7 = (iHashCode6 + (date3 == null ? 0 : date3.hashCode())) * 31;
        Date date4 = this.hotelCheckOutDate;
        return iHashCode7 + (date4 != null ? date4.hashCode() : 0);
    }

    @NotNull
    /* renamed from: i */
    public final Map<Integer, List<Integer>> m142322i() {
        return this.roomChildren;
    }

    @NotNull
    /* renamed from: j */
    public final Map<Integer, List<Integer>> m142323j() {
        return this.roomInfantsInSeat;
    }

    @NotNull
    /* renamed from: k */
    public final Map<Integer, List<Integer>> m142324k() {
        return this.roomInfantsOnLap;
    }

    /* renamed from: l, reason: from getter */
    public final Date getStartDate() {
        return this.startDate;
    }

    @NotNull
    public String toString() {
        return "PackagesSearchParams(packageType=" + this.packageType + ", origin=" + this.origin + ", destination=" + this.destination + ", startDate=" + this.startDate + ", endDate=" + this.endDate + ", isMultiRoomSearch=" + this.isMultiRoomSearch + ", roomAdults=" + this.roomAdults + ", roomChildren=" + this.roomChildren + ", roomInfantsInSeat=" + this.roomInfantsInSeat + ", roomInfantsOnLap=" + this.roomInfantsOnLap + ", flightCabinClass=" + this.flightCabinClass + ", hotelCheckInDate=" + this.hotelCheckInDate + ", hotelCheckOutDate=" + this.hotelCheckOutDate + ")";
    }

    /*  JADX ERROR: NullPointerException in pass: InitCodeVariables
        java.lang.NullPointerException
        */
    public /* synthetic */ PackagesSearchParams(md0.ak2 r17, com.p063eg.shareduicomponents.searchtools.forms.internal.typeaheadservice.SuggestionV4 r18, com.p063eg.shareduicomponents.searchtools.forms.internal.typeaheadservice.SuggestionV4 r19, ke.Date r20, ke.Date r21, boolean r22, java.util.Map r23, java.util.Map r24, java.util.Map r25, java.util.Map r26, md0.t11 r27, ke.Date r28, ke.Date r29, int r30, kotlin.jvm.internal.DefaultConstructorMarker r31) {
        /*
            r16 = this;
            r0 = r30
            r1 = r0 & 256(0x100, float:3.59E-43)
            if (r1 == 0) goto Lc
            java.util.Map r1 = kotlin.collections.C41077t.m123590j()
            r11 = r1
            goto Le
        Lc:
            r11 = r25
        Le:
            r1 = r0 & 512(0x200, float:7.175E-43)
            if (r1 == 0) goto L18
            java.util.Map r1 = kotlin.collections.C41077t.m123590j()
            r12 = r1
            goto L1a
        L18:
            r12 = r26
        L1a:
            r1 = r0 & 1024(0x400, float:1.435E-42)
            r2 = 0
            if (r1 == 0) goto L21
            r13 = r2
            goto L23
        L21:
            r13 = r27
        L23:
            r1 = r0 & 2048(0x800, float:2.87E-42)
            if (r1 == 0) goto L29
            r14 = r2
            goto L2b
        L29:
            r14 = r28
        L2b:
            r0 = r0 & 4096(0x1000, float:5.74E-42)
            if (r0 == 0) goto L43
            r15 = r2
            r3 = r17
            r4 = r18
            r5 = r19
            r6 = r20
            r7 = r21
            r8 = r22
            r9 = r23
            r10 = r24
            r2 = r16
            goto L57
        L43:
            r15 = r29
            r2 = r16
            r3 = r17
            r4 = r18
            r5 = r19
            r6 = r20
            r7 = r21
            r8 = r22
            r9 = r23
            r10 = r24
        L57:
            r2.<init>(r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14, r15)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: lq2.PackagesSearchParams.<init>(md0.ak2, com.eg.shareduicomponents.searchtools.forms.internal.typeaheadservice.SuggestionV4, com.eg.shareduicomponents.searchtools.forms.internal.typeaheadservice.SuggestionV4, ke.z, ke.z, boolean, java.util.Map, java.util.Map, java.util.Map, java.util.Map, md0.t11, ke.z, ke.z, int, kotlin.jvm.internal.DefaultConstructorMarker):void");
    }
}
