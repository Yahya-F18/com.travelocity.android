package com.expedia.bookings.data.p075lx;

import com.expedia.bookings.data.BaseSearchParams;
import com.expedia.bookings.data.SuggestionV4;
import com.expedia.bookings.utils.ShoppingDeeplinkValues;
import com.expedia.cars.utils.Navigation;
import com.expedia.p125lx.common.MapConstants;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.C41063f;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.C41405k;
import md0.ActivityDestinationInput;
import md0.ActivitySelectedValueInput;
import md0.CoordinatesInput;
import org.jetbrains.annotations.NotNull;
import org.joda.time.LocalDate;

/* compiled from: LxSearchParams.kt */
@Metadata(m122959d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u001c\u0018\u0000 )2\u00020\u0001:\u0002)*BS\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\n\u001a\u00020\t\u0012\b\u0010\f\u001a\u0004\u0018\u00010\u000b\u0012\u0006\u0010\r\u001a\u00020\t\u0012\u000e\u0010\u0010\u001a\n\u0012\u0004\u0012\u00020\u000f\u0018\u00010\u000e¢\u0006\u0004\b\u0011\u0010\u0012J\r\u0010\u0013\u001a\u00020\t¢\u0006\u0004\b\u0013\u0010\u0014J\r\u0010\u0015\u001a\u00020\t¢\u0006\u0004\b\u0015\u0010\u0014R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018R\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0004\u0010\u0016\u001a\u0004\b\u0019\u0010\u0018R\u0017\u0010\u0006\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u001a\u001a\u0004\b\u001b\u0010\u001cR\u0017\u0010\b\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\b\b\u0010\u001d\u001a\u0004\b\u001e\u0010\u001fR\u0017\u0010\n\u001a\u00020\t8\u0006¢\u0006\f\n\u0004\b\n\u0010 \u001a\u0004\b!\u0010\u0014R\u0019\u0010\f\u001a\u0004\u0018\u00010\u000b8\u0006¢\u0006\f\n\u0004\b\f\u0010\"\u001a\u0004\b#\u0010$R\u0017\u0010\r\u001a\u00020\t8\u0006¢\u0006\f\n\u0004\b\r\u0010 \u001a\u0004\b%\u0010\u0014R\u001f\u0010\u0010\u001a\n\u0012\u0004\u0012\u00020\u000f\u0018\u00010\u000e8\u0006¢\u0006\f\n\u0004\b\u0010\u0010&\u001a\u0004\b'\u0010(¨\u0006+"}, m122960d2 = {"Lcom/expedia/bookings/data/lx/LxSearchParams;", "Lcom/expedia/bookings/data/BaseSearchParams;", "Lorg/joda/time/LocalDate;", "activityStartDate", "activityEndDate", "Lcom/expedia/bookings/data/lx/SearchType;", "searchType", "", "startIndex", "", "hasDefaultData", "Lmd0/e1;", "activityDestinationInput", ShoppingDeeplinkValues.PARAMS_SHOP_WITH_POINTS, "", "Lmd0/u4;", "selections", "<init>", "(Lorg/joda/time/LocalDate;Lorg/joda/time/LocalDate;Lcom/expedia/bookings/data/lx/SearchType;IZLmd0/e1;ZLjava/util/List;)V", "isFirstPage", "()Z", "isFilteredResponse", "Lorg/joda/time/LocalDate;", "getActivityStartDate", "()Lorg/joda/time/LocalDate;", "getActivityEndDate", "Lcom/expedia/bookings/data/lx/SearchType;", "getSearchType", "()Lcom/expedia/bookings/data/lx/SearchType;", "I", "getStartIndex", "()I", "Z", "getHasDefaultData", "Lmd0/e1;", "getActivityDestinationInput", "()Lmd0/e1;", "getShopWithPoints", "Ljava/util/List;", "getSelections", "()Ljava/util/List;", "Companion", "Builder", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public final class LxSearchParams extends BaseSearchParams {
    public static final int lxMaxRange = 328;
    public static final int lxMaxStay = 0;
    private final ActivityDestinationInput activityDestinationInput;

    @NotNull
    private final LocalDate activityEndDate;

    @NotNull
    private final LocalDate activityStartDate;
    private final boolean hasDefaultData;

    @NotNull
    private final SearchType searchType;
    private final List<ActivitySelectedValueInput> selections;
    private final boolean shopWithPoints;
    private final int startIndex;

    /* compiled from: LxSearchParams.kt */
    @Metadata(m122959d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u000e\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003B\u0011\b\u0016\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0002\u0010\u0006J\u0017\u0010\n\u001a\u00020\t2\u0006\u0010\b\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\n\u0010\u000bJ\u0015\u0010\f\u001a\u00020\u00002\u0006\u0010\f\u001a\u00020\u0007¢\u0006\u0004\b\f\u0010\rJ\u0015\u0010\u000e\u001a\u00020\u00002\u0006\u0010\u000e\u001a\u00020\t¢\u0006\u0004\b\u000e\u0010\u000fJ\u0015\u0010\u0011\u001a\u00020\u00002\u0006\u0010\u0010\u001a\u00020\t¢\u0006\u0004\b\u0011\u0010\u000fJ\u0015\u0010\u0013\u001a\u00020\u00002\u0006\u0010\u0013\u001a\u00020\u0012¢\u0006\u0004\b\u0013\u0010\u0014J\u0015\u0010\u0016\u001a\u00020\u00002\u0006\u0010\u0016\u001a\u00020\u0015¢\u0006\u0004\b\u0016\u0010\u0017J\u001d\u0010\u001a\u001a\u00020\u00002\u000e\u0010\u001a\u001a\n\u0012\u0004\u0012\u00020\u0019\u0018\u00010\u0018¢\u0006\u0004\b\u001a\u0010\u001bJ\u000f\u0010\u001c\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u001c\u0010\u001dJ\u000f\u0010\u001e\u001a\u00020\tH\u0016¢\u0006\u0004\b\u001e\u0010\u001fJ\u000f\u0010 \u001a\u00020\tH\u0016¢\u0006\u0004\b \u0010\u001fJ\u000f\u0010!\u001a\u00020\tH\u0016¢\u0006\u0004\b!\u0010\u001fJ\u0017\u0010$\u001a\u00020\t2\b\u0010#\u001a\u0004\u0018\u00010\"¢\u0006\u0004\b$\u0010%R\u0016\u0010\u0013\u001a\u00020\u00128\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0013\u0010&R\u0016\u0010\u0016\u001a\u00020\u00158\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0016\u0010'R\u0016\u0010\u000e\u001a\u00020\t8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u000e\u0010(R$\u0010)\u001a\u0004\u0018\u00010\u00078\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b)\u0010*\u001a\u0004\b+\u0010,\"\u0004\b-\u0010.R\u0016\u0010\u0010\u001a\u00020\t8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0010\u0010(R\u001e\u0010\u001a\u001a\n\u0012\u0004\u0012\u00020\u0019\u0018\u00010\u00188\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001a\u0010/¨\u00060"}, m122960d2 = {"Lcom/expedia/bookings/data/lx/LxSearchParams$Builder;", "Lcom/expedia/bookings/data/BaseSearchParams$Builder;", "<init>", "()V", "Lcom/expedia/bookings/data/lx/LxSearchParams;", Navigation.CAR_SEARCH_PARAMS, "(Lcom/expedia/bookings/data/lx/LxSearchParams;)V", "Lmd0/e1;", "destination", "", "checkCoordinatesPresent", "(Lmd0/e1;)Z", "activityDestinationInput", "(Lmd0/e1;)Lcom/expedia/bookings/data/lx/LxSearchParams$Builder;", "hasDefaultData", "(Z)Lcom/expedia/bookings/data/lx/LxSearchParams$Builder;", ShoppingDeeplinkValues.PARAMS_SHOP_WITH_POINTS, "hasShopWithPoints", "Lcom/expedia/bookings/data/lx/SearchType;", "searchType", "(Lcom/expedia/bookings/data/lx/SearchType;)Lcom/expedia/bookings/data/lx/LxSearchParams$Builder;", "", "startIndex", "(I)Lcom/expedia/bookings/data/lx/LxSearchParams$Builder;", "", "Lmd0/u4;", "selections", "(Ljava/util/List;)Lcom/expedia/bookings/data/lx/LxSearchParams$Builder;", "build", "()Lcom/expedia/bookings/data/lx/LxSearchParams;", "areRequiredParamsFilled", "()Z", "hasOriginAndDestination", "isOriginSameAsDestination", "Lcom/expedia/bookings/data/SuggestionV4;", "destinationLocationNew", "hasDestinationChanged", "(Lcom/expedia/bookings/data/SuggestionV4;)Z", "Lcom/expedia/bookings/data/lx/SearchType;", "I", "Z", "destinationInput", "Lmd0/e1;", "getDestinationInput", "()Lmd0/e1;", "setDestinationInput", "(Lmd0/e1;)V", "Ljava/util/List;", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    public static final class Builder extends BaseSearchParams.Builder {
        private ActivityDestinationInput destinationInput;
        private boolean hasDefaultData;

        @NotNull
        private SearchType searchType;
        private List<ActivitySelectedValueInput> selections;
        private boolean shopWithPoints;
        private int startIndex;

        public Builder() {
            super(0, LxSearchParams.lxMaxRange);
            this.searchType = SearchType.EXPLICIT_SEARCH;
            this.selections = C41063f.m123527n();
        }

        private final boolean checkCoordinatesPresent(ActivityDestinationInput destination) {
            CoordinatesInput coordinatesInputM146515a = destination.m149172a().m146515a();
            return (coordinatesInputM146515a == null || coordinatesInputM146515a.getLatitude() == MapConstants.DEFAULT_COORDINATE || coordinatesInputM146515a.getLongitude() == MapConstants.DEFAULT_COORDINATE) ? false : true;
        }

        @NotNull
        public final Builder activityDestinationInput(@NotNull ActivityDestinationInput activityDestinationInput) {
            Intrinsics.checkNotNullParameter(activityDestinationInput, "activityDestinationInput");
            this.destinationInput = activityDestinationInput;
            return this;
        }

        @Override // com.expedia.bookings.data.BaseSearchParams.Builder
        public boolean areRequiredParamsFilled() {
            return hasDestinationLocation() && hasStartAndEndDates();
        }

        public final ActivityDestinationInput getDestinationInput() {
            return this.destinationInput;
        }

        @NotNull
        public final Builder hasDefaultData(boolean hasDefaultData) {
            this.hasDefaultData = hasDefaultData;
            return this;
        }

        public final boolean hasDestinationChanged(SuggestionV4 destinationLocationNew) {
            SuggestionV4.RegionNames regionNames;
            SuggestionV4.RegionNames regionNames2;
            if (!hasDestinationLocation()) {
                return true;
            }
            SuggestionV4 destinationLocation = getDestinationLocation();
            return !C41405k.m130399B((destinationLocation == null || (regionNames2 = destinationLocation.regionNames) == null) ? null : regionNames2.fullName, (destinationLocationNew == null || (regionNames = destinationLocationNew.regionNames) == null) ? null : regionNames.fullName, false, 2, null);
        }

        @Override // com.expedia.bookings.data.BaseSearchParams.Builder
        public boolean hasOriginAndDestination() {
            return hasDestinationLocation();
        }

        @NotNull
        public final Builder hasShopWithPoints(boolean shopWithPoints) {
            this.shopWithPoints = shopWithPoints;
            return this;
        }

        @Override // com.expedia.bookings.data.BaseSearchParams.Builder
        public boolean isOriginSameAsDestination() {
            return false;
        }

        @NotNull
        public final Builder searchType(@NotNull SearchType searchType) {
            Intrinsics.checkNotNullParameter(searchType, "searchType");
            this.searchType = searchType;
            return this;
        }

        @NotNull
        public final Builder selections(List<ActivitySelectedValueInput> selections) {
            this.selections = selections;
            return this;
        }

        public final void setDestinationInput(ActivityDestinationInput activityDestinationInput) {
            this.destinationInput = activityDestinationInput;
        }

        @NotNull
        public final Builder startIndex(int startIndex) {
            this.startIndex = startIndex;
            return this;
        }

        /* JADX WARN: Removed duplicated region for block: B:51:0x00bd  */
        @Override // com.expedia.bookings.data.BaseSearchParams.Builder
        @org.jetbrains.annotations.NotNull
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public com.expedia.bookings.data.p075lx.LxSearchParams build() {
            /*
                r14 = this;
                org.joda.time.LocalDate r0 = r14.getStartDate()
                org.joda.time.LocalDate r1 = r14.getEndDate()
                boolean r2 = r14.hasDestinationLocation()
                r3 = 0
                if (r2 == 0) goto L64
                ma.w0$b r2 = ma.AbstractC46506w0.INSTANCE
                com.expedia.bookings.data.SuggestionV4 r4 = r14.getDestinationLocation()
                if (r4 == 0) goto L1e
                com.expedia.bookings.data.SuggestionV4$RegionNames r4 = r4.regionNames
                if (r4 == 0) goto L1e
                java.lang.String r4 = r4.fullName
                goto L1f
            L1e:
                r4 = r3
            L1f:
                ma.w0 r10 = r2.m146519c(r4)
                com.expedia.bookings.data.SuggestionV4 r4 = r14.getDestinationLocation()
                if (r4 == 0) goto L2c
                java.lang.String r4 = r4.gaiaId
                goto L2d
            L2c:
                r4 = r3
            L2d:
                ma.w0 r9 = r2.m146519c(r4)
                md0.e1 r4 = r14.destinationInput
                if (r4 == 0) goto L51
                ma.w0 r4 = r4.m149172a()
                if (r4 == 0) goto L51
                java.lang.Object r4 = r4.m146515a()
                md0.m50 r4 = (md0.CoordinatesInput) r4
                if (r4 == 0) goto L51
                md0.m50 r5 = new md0.m50
                double r6 = r4.getLatitude()
                double r11 = r4.getLongitude()
                r5.<init>(r6, r11)
                goto L52
            L51:
                r5 = r3
            L52:
                ma.w0 r6 = r2.m146519c(r5)
                md0.e1 r5 = new md0.e1
                r12 = 38
                r13 = 0
                r7 = 0
                r8 = 0
                r11 = 0
                r5.<init>(r6, r7, r8, r9, r10, r11, r12, r13)
                r14.activityDestinationInput(r5)
            L64:
                if (r0 != 0) goto L6a
                org.joda.time.LocalDate r0 = org.joda.time.LocalDate.now()
            L6a:
                r5 = r0
                kotlin.jvm.internal.Intrinsics.m123812g(r5)
                if (r1 != 0) goto L74
                org.joda.time.LocalDate r1 = org.joda.time.LocalDate.now()
            L74:
                r6 = r1
                kotlin.jvm.internal.Intrinsics.m123812g(r6)
                com.expedia.bookings.data.lx.SearchType r7 = r14.searchType
                int r8 = r14.startIndex
                boolean r9 = r14.hasDefaultData
                md0.e1 r0 = r14.destinationInput
                if (r0 == 0) goto L8a
                boolean r0 = r14.checkCoordinatesPresent(r0)
                r1 = 1
                if (r0 != r1) goto L8a
                goto Lbd
            L8a:
                md0.e1 r0 = r14.destinationInput
                if (r0 == 0) goto L9b
                ma.w0 r0 = r0.m149176e()
                if (r0 == 0) goto L9b
                java.lang.Object r0 = r0.m146515a()
                java.lang.String r0 = (java.lang.String) r0
                goto L9c
            L9b:
                r0 = r3
            L9c:
                boolean r0 = com.expedia.bookings.utils.Strings.isEmpty(r0)
                if (r0 == 0) goto Lbd
                md0.e1 r0 = r14.destinationInput
                if (r0 == 0) goto Lb3
                ma.w0 r0 = r0.m149175d()
                if (r0 == 0) goto Lb3
                java.lang.Object r0 = r0.m146515a()
                java.lang.String r0 = (java.lang.String) r0
                goto Lb4
            Lb3:
                r0 = r3
            Lb4:
                boolean r0 = com.expedia.bookings.utils.Strings.isEmpty(r0)
                if (r0 != 0) goto Lbb
                goto Lbd
            Lbb:
                r10 = r3
                goto Lc0
            Lbd:
                md0.e1 r3 = r14.destinationInput
                goto Lbb
            Lc0:
                boolean r11 = r14.shopWithPoints
                java.util.List<md0.u4> r12 = r14.selections
                com.expedia.bookings.data.lx.LxSearchParams r4 = new com.expedia.bookings.data.lx.LxSearchParams
                r13 = 0
                r4.<init>(r5, r6, r7, r8, r9, r10, r11, r12, r13)
                return r4
            */
            throw new UnsupportedOperationException("Method not decompiled: com.expedia.bookings.data.lx.LxSearchParams.Builder.build():com.expedia.bookings.data.lx.LxSearchParams");
        }

        /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
        public Builder(@NotNull LxSearchParams params) {
            this();
            Intrinsics.checkNotNullParameter(params, "params");
            this.destinationInput = params.getActivityDestinationInput();
            this.hasDefaultData = params.getHasDefaultData();
            this.shopWithPoints = params.getShopWithPoints();
            this.searchType = params.getSearchType();
            this.startIndex = params.getStartIndex();
            setStartDate(params.getStartDate());
            setEndDate(params.getEndDate());
            this.selections = params.getSelections();
        }
    }

    public /* synthetic */ LxSearchParams(LocalDate localDate, LocalDate localDate2, SearchType searchType, int i14, boolean z14, ActivityDestinationInput activityDestinationInput, boolean z15, List list, DefaultConstructorMarker defaultConstructorMarker) {
        this(localDate, localDate2, searchType, i14, z14, activityDestinationInput, z15, list);
    }

    public final ActivityDestinationInput getActivityDestinationInput() {
        return this.activityDestinationInput;
    }

    @NotNull
    public final LocalDate getActivityEndDate() {
        return this.activityEndDate;
    }

    @NotNull
    public final LocalDate getActivityStartDate() {
        return this.activityStartDate;
    }

    public final boolean getHasDefaultData() {
        return this.hasDefaultData;
    }

    @NotNull
    public final SearchType getSearchType() {
        return this.searchType;
    }

    public final List<ActivitySelectedValueInput> getSelections() {
        return this.selections;
    }

    public final boolean getShopWithPoints() {
        return this.shopWithPoints;
    }

    public final int getStartIndex() {
        return this.startIndex;
    }

    public final boolean isFilteredResponse() {
        List<ActivitySelectedValueInput> list = this.selections;
        return (list == null || list.isEmpty()) ? false : true;
    }

    public final boolean isFirstPage() {
        return this.startIndex == 0;
    }

    private LxSearchParams(LocalDate localDate, LocalDate localDate2, SearchType searchType, int i14, boolean z14, ActivityDestinationInput activityDestinationInput, boolean z15, List<ActivitySelectedValueInput> list) {
        super(null, null, 0, C41063f.m123527n(), localDate, localDate2);
        this.activityStartDate = localDate;
        this.activityEndDate = localDate2;
        this.searchType = searchType;
        this.startIndex = i14;
        this.hasDefaultData = z14;
        this.activityDestinationInput = activityDestinationInput;
        this.shopWithPoints = z15;
        this.selections = list;
    }
}
