package com.expedia.bookings.data.flights;

import com.salesforce.marketingcloud.storage.p158db.C20314k;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import np3.InterfaceC55851c;
import org.jetbrains.annotations.NotNull;

/* compiled from: FlightsCacheHydrateRequest.kt */
@Metadata(m122959d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001:\u0003\u001b\u001c\u001dB%\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\b\u0010\tJ\u000b\u0010\u0010\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0011\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010\u0012\u001a\u0004\u0018\u00010\u0007HÆ\u0003J-\u0010\u0013\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÆ\u0001J\u0013\u0010\u0014\u001a\u00020\u00152\b\u0010\u0016\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0017\u001a\u00020\u0018HÖ\u0001J\t\u0010\u0019\u001a\u00020\u001aHÖ\u0001R\u0018\u0010\u0002\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0018\u0010\u0004\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0018\u0010\u0006\u001a\u0004\u0018\u00010\u00078\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u001e"}, m122960d2 = {"Lcom/expedia/bookings/data/flights/FlightsCacheHydrateRequest;", "", "context", "Lcom/expedia/bookings/data/flights/FlightsCacheHydrateRequest$Context;", "pointOfSaleContext", "Lcom/expedia/bookings/data/flights/FlightsCacheHydrateRequest$PointOfSaleContext;", "userContext", "Lcom/expedia/bookings/data/flights/FlightsCacheHydrateRequest$UserContext;", "<init>", "(Lcom/expedia/bookings/data/flights/FlightsCacheHydrateRequest$Context;Lcom/expedia/bookings/data/flights/FlightsCacheHydrateRequest$PointOfSaleContext;Lcom/expedia/bookings/data/flights/FlightsCacheHydrateRequest$UserContext;)V", "getContext", "()Lcom/expedia/bookings/data/flights/FlightsCacheHydrateRequest$Context;", "getPointOfSaleContext", "()Lcom/expedia/bookings/data/flights/FlightsCacheHydrateRequest$PointOfSaleContext;", "getUserContext", "()Lcom/expedia/bookings/data/flights/FlightsCacheHydrateRequest$UserContext;", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", "toString", "", "Context", "PointOfSaleContext", "UserContext", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public final /* data */ class FlightsCacheHydrateRequest {

    @InterfaceC55851c("context")
    private final Context context;

    @InterfaceC55851c("pointOfSaleContext")
    private final PointOfSaleContext pointOfSaleContext;

    @InterfaceC55851c("userContext")
    private final UserContext userContext;

    /* compiled from: FlightsCacheHydrateRequest.kt */
    @Metadata(m122959d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001:\u0001\u0017B\u001b\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u000b\u0010\r\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0010\u0010\u000e\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0002\u0010\u000bJ&\u0010\u000f\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005HÆ\u0001¢\u0006\u0002\u0010\u0010J\u0013\u0010\u0011\u001a\u00020\u00122\b\u0010\u0013\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0014\u001a\u00020\u0005HÖ\u0001J\t\u0010\u0015\u001a\u00020\u0016HÖ\u0001R\u0018\u0010\u0002\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u001a\u0010\u0004\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\n\n\u0002\u0010\f\u001a\u0004\b\n\u0010\u000b¨\u0006\u0018"}, m122960d2 = {"Lcom/expedia/bookings/data/flights/FlightsCacheHydrateRequest$PointOfSaleContext;", "", "legacyPointOfSale", "Lcom/expedia/bookings/data/flights/FlightsCacheHydrateRequest$PointOfSaleContext$LegacyPointOfSale;", "siteId", "", "<init>", "(Lcom/expedia/bookings/data/flights/FlightsCacheHydrateRequest$PointOfSaleContext$LegacyPointOfSale;Ljava/lang/Integer;)V", "getLegacyPointOfSale", "()Lcom/expedia/bookings/data/flights/FlightsCacheHydrateRequest$PointOfSaleContext$LegacyPointOfSale;", "getSiteId", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "component1", "component2", "copy", "(Lcom/expedia/bookings/data/flights/FlightsCacheHydrateRequest$PointOfSaleContext$LegacyPointOfSale;Ljava/lang/Integer;)Lcom/expedia/bookings/data/flights/FlightsCacheHydrateRequest$PointOfSaleContext;", "equals", "", "other", "hashCode", "toString", "", "LegacyPointOfSale", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final /* data */ class PointOfSaleContext {

        @InterfaceC55851c("legacy_point_of_sale")
        private final LegacyPointOfSale legacyPointOfSale;

        @InterfaceC55851c("site_id")
        private final Integer siteId;

        /* compiled from: FlightsCacheHydrateRequest.kt */
        @Metadata(m122959d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u001b\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\u000b\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\bJ\u0010\u0010\f\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\bJ&\u0010\r\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003HÆ\u0001¢\u0006\u0002\u0010\u000eJ\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0012\u001a\u00020\u0003HÖ\u0001J\t\u0010\u0013\u001a\u00020\u0014HÖ\u0001R\u001a\u0010\u0002\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\n\n\u0002\u0010\t\u001a\u0004\b\u0007\u0010\bR\u001a\u0010\u0004\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\n\n\u0002\u0010\t\u001a\u0004\b\n\u0010\b¨\u0006\u0015"}, m122960d2 = {"Lcom/expedia/bookings/data/flights/FlightsCacheHydrateRequest$PointOfSaleContext$LegacyPointOfSale;", "", "eapid", "", "tpid", "<init>", "(Ljava/lang/Integer;Ljava/lang/Integer;)V", "getEapid", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "getTpid", "component1", "component2", "copy", "(Ljava/lang/Integer;Ljava/lang/Integer;)Lcom/expedia/bookings/data/flights/FlightsCacheHydrateRequest$PointOfSaleContext$LegacyPointOfSale;", "equals", "", "other", "hashCode", "toString", "", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
        public static final /* data */ class LegacyPointOfSale {

            @InterfaceC55851c("eapid")
            private final Integer eapid;

            @InterfaceC55851c("tpid")
            private final Integer tpid;

            public LegacyPointOfSale(Integer num, Integer num2) {
                this.eapid = num;
                this.tpid = num2;
            }

            public static /* synthetic */ LegacyPointOfSale copy$default(LegacyPointOfSale legacyPointOfSale, Integer num, Integer num2, int i14, Object obj) {
                if ((i14 & 1) != 0) {
                    num = legacyPointOfSale.eapid;
                }
                if ((i14 & 2) != 0) {
                    num2 = legacyPointOfSale.tpid;
                }
                return legacyPointOfSale.copy(num, num2);
            }

            /* renamed from: component1, reason: from getter */
            public final Integer getEapid() {
                return this.eapid;
            }

            /* renamed from: component2, reason: from getter */
            public final Integer getTpid() {
                return this.tpid;
            }

            @NotNull
            public final LegacyPointOfSale copy(Integer eapid, Integer tpid) {
                return new LegacyPointOfSale(eapid, tpid);
            }

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                if (!(other instanceof LegacyPointOfSale)) {
                    return false;
                }
                LegacyPointOfSale legacyPointOfSale = (LegacyPointOfSale) other;
                return Intrinsics.m123810e(this.eapid, legacyPointOfSale.eapid) && Intrinsics.m123810e(this.tpid, legacyPointOfSale.tpid);
            }

            public final Integer getEapid() {
                return this.eapid;
            }

            public final Integer getTpid() {
                return this.tpid;
            }

            public int hashCode() {
                Integer num = this.eapid;
                int iHashCode = (num == null ? 0 : num.hashCode()) * 31;
                Integer num2 = this.tpid;
                return iHashCode + (num2 != null ? num2.hashCode() : 0);
            }

            @NotNull
            public String toString() {
                return "LegacyPointOfSale(eapid=" + this.eapid + ", tpid=" + this.tpid + ")";
            }
        }

        public PointOfSaleContext(LegacyPointOfSale legacyPointOfSale, Integer num) {
            this.legacyPointOfSale = legacyPointOfSale;
            this.siteId = num;
        }

        public static /* synthetic */ PointOfSaleContext copy$default(PointOfSaleContext pointOfSaleContext, LegacyPointOfSale legacyPointOfSale, Integer num, int i14, Object obj) {
            if ((i14 & 1) != 0) {
                legacyPointOfSale = pointOfSaleContext.legacyPointOfSale;
            }
            if ((i14 & 2) != 0) {
                num = pointOfSaleContext.siteId;
            }
            return pointOfSaleContext.copy(legacyPointOfSale, num);
        }

        /* renamed from: component1, reason: from getter */
        public final LegacyPointOfSale getLegacyPointOfSale() {
            return this.legacyPointOfSale;
        }

        /* renamed from: component2, reason: from getter */
        public final Integer getSiteId() {
            return this.siteId;
        }

        @NotNull
        public final PointOfSaleContext copy(LegacyPointOfSale legacyPointOfSale, Integer siteId) {
            return new PointOfSaleContext(legacyPointOfSale, siteId);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof PointOfSaleContext)) {
                return false;
            }
            PointOfSaleContext pointOfSaleContext = (PointOfSaleContext) other;
            return Intrinsics.m123810e(this.legacyPointOfSale, pointOfSaleContext.legacyPointOfSale) && Intrinsics.m123810e(this.siteId, pointOfSaleContext.siteId);
        }

        public final LegacyPointOfSale getLegacyPointOfSale() {
            return this.legacyPointOfSale;
        }

        public final Integer getSiteId() {
            return this.siteId;
        }

        public int hashCode() {
            LegacyPointOfSale legacyPointOfSale = this.legacyPointOfSale;
            int iHashCode = (legacyPointOfSale == null ? 0 : legacyPointOfSale.hashCode()) * 31;
            Integer num = this.siteId;
            return iHashCode + (num != null ? num.hashCode() : 0);
        }

        @NotNull
        public String toString() {
            return "PointOfSaleContext(legacyPointOfSale=" + this.legacyPointOfSale + ", siteId=" + this.siteId + ")";
        }
    }

    /* compiled from: FlightsCacheHydrateRequest.kt */
    @Metadata(m122959d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u001b\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\u000b\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\bJ\u0010\u0010\f\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\bJ&\u0010\r\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003HÆ\u0001¢\u0006\u0002\u0010\u000eJ\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0012\u001a\u00020\u0003HÖ\u0001J\t\u0010\u0013\u001a\u00020\u0014HÖ\u0001R\u001a\u0010\u0002\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\n\n\u0002\u0010\t\u001a\u0004\b\u0007\u0010\bR\u001a\u0010\u0004\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\n\n\u0002\u0010\t\u001a\u0004\b\n\u0010\b¨\u0006\u0015"}, m122960d2 = {"Lcom/expedia/bookings/data/flights/FlightsCacheHydrateRequest$UserContext;", "", "secondaryUserId", "", "userId", "<init>", "(Ljava/lang/Integer;Ljava/lang/Integer;)V", "getSecondaryUserId", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "getUserId", "component1", "component2", "copy", "(Ljava/lang/Integer;Ljava/lang/Integer;)Lcom/expedia/bookings/data/flights/FlightsCacheHydrateRequest$UserContext;", "equals", "", "other", "hashCode", "toString", "", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final /* data */ class UserContext {

        @InterfaceC55851c("secondary_user_id")
        private final Integer secondaryUserId;

        @InterfaceC55851c("user_id")
        private final Integer userId;

        public UserContext(Integer num, Integer num2) {
            this.secondaryUserId = num;
            this.userId = num2;
        }

        public static /* synthetic */ UserContext copy$default(UserContext userContext, Integer num, Integer num2, int i14, Object obj) {
            if ((i14 & 1) != 0) {
                num = userContext.secondaryUserId;
            }
            if ((i14 & 2) != 0) {
                num2 = userContext.userId;
            }
            return userContext.copy(num, num2);
        }

        /* renamed from: component1, reason: from getter */
        public final Integer getSecondaryUserId() {
            return this.secondaryUserId;
        }

        /* renamed from: component2, reason: from getter */
        public final Integer getUserId() {
            return this.userId;
        }

        @NotNull
        public final UserContext copy(Integer secondaryUserId, Integer userId) {
            return new UserContext(secondaryUserId, userId);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof UserContext)) {
                return false;
            }
            UserContext userContext = (UserContext) other;
            return Intrinsics.m123810e(this.secondaryUserId, userContext.secondaryUserId) && Intrinsics.m123810e(this.userId, userContext.userId);
        }

        public final Integer getSecondaryUserId() {
            return this.secondaryUserId;
        }

        public final Integer getUserId() {
            return this.userId;
        }

        public int hashCode() {
            Integer num = this.secondaryUserId;
            int iHashCode = (num == null ? 0 : num.hashCode()) * 31;
            Integer num2 = this.userId;
            return iHashCode + (num2 != null ? num2.hashCode() : 0);
        }

        @NotNull
        public String toString() {
            return "UserContext(secondaryUserId=" + this.secondaryUserId + ", userId=" + this.userId + ")";
        }
    }

    public FlightsCacheHydrateRequest(Context context, PointOfSaleContext pointOfSaleContext, UserContext userContext) {
        this.context = context;
        this.pointOfSaleContext = pointOfSaleContext;
        this.userContext = userContext;
    }

    public static /* synthetic */ FlightsCacheHydrateRequest copy$default(FlightsCacheHydrateRequest flightsCacheHydrateRequest, Context context, PointOfSaleContext pointOfSaleContext, UserContext userContext, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            context = flightsCacheHydrateRequest.context;
        }
        if ((i14 & 2) != 0) {
            pointOfSaleContext = flightsCacheHydrateRequest.pointOfSaleContext;
        }
        if ((i14 & 4) != 0) {
            userContext = flightsCacheHydrateRequest.userContext;
        }
        return flightsCacheHydrateRequest.copy(context, pointOfSaleContext, userContext);
    }

    /* renamed from: component1, reason: from getter */
    public final Context getContext() {
        return this.context;
    }

    /* renamed from: component2, reason: from getter */
    public final PointOfSaleContext getPointOfSaleContext() {
        return this.pointOfSaleContext;
    }

    /* renamed from: component3, reason: from getter */
    public final UserContext getUserContext() {
        return this.userContext;
    }

    @NotNull
    public final FlightsCacheHydrateRequest copy(Context context, PointOfSaleContext pointOfSaleContext, UserContext userContext) {
        return new FlightsCacheHydrateRequest(context, pointOfSaleContext, userContext);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof FlightsCacheHydrateRequest)) {
            return false;
        }
        FlightsCacheHydrateRequest flightsCacheHydrateRequest = (FlightsCacheHydrateRequest) other;
        return Intrinsics.m123810e(this.context, flightsCacheHydrateRequest.context) && Intrinsics.m123810e(this.pointOfSaleContext, flightsCacheHydrateRequest.pointOfSaleContext) && Intrinsics.m123810e(this.userContext, flightsCacheHydrateRequest.userContext);
    }

    public final Context getContext() {
        return this.context;
    }

    public final PointOfSaleContext getPointOfSaleContext() {
        return this.pointOfSaleContext;
    }

    public final UserContext getUserContext() {
        return this.userContext;
    }

    public int hashCode() {
        Context context = this.context;
        int iHashCode = (context == null ? 0 : context.hashCode()) * 31;
        PointOfSaleContext pointOfSaleContext = this.pointOfSaleContext;
        int iHashCode2 = (iHashCode + (pointOfSaleContext == null ? 0 : pointOfSaleContext.hashCode())) * 31;
        UserContext userContext = this.userContext;
        return iHashCode2 + (userContext != null ? userContext.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "FlightsCacheHydrateRequest(context=" + this.context + ", pointOfSaleContext=" + this.pointOfSaleContext + ", userContext=" + this.userContext + ")";
    }

    /* compiled from: FlightsCacheHydrateRequest.kt */
    @Metadata(m122959d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001:\u0002\u0018\u0019B%\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0007\u0010\bJ\u000b\u0010\u000e\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u000f\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010\u0010\u001a\u0004\u0018\u00010\u0003HÆ\u0003J-\u0010\u0011\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\u0012\u001a\u00020\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0015\u001a\u00020\u0016HÖ\u0001J\t\u0010\u0017\u001a\u00020\u0003HÖ\u0001R\u0018\u0010\u0002\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0018\u0010\u0004\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0018\u0010\u0006\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\n¨\u0006\u001a"}, m122960d2 = {"Lcom/expedia/bookings/data/flights/FlightsCacheHydrateRequest$Context;", "", "currency", "", "deviceContext", "Lcom/expedia/bookings/data/flights/FlightsCacheHydrateRequest$Context$DeviceContext;", C20314k.a.f69542n, "<init>", "(Ljava/lang/String;Lcom/expedia/bookings/data/flights/FlightsCacheHydrateRequest$Context$DeviceContext;Ljava/lang/String;)V", "getCurrency", "()Ljava/lang/String;", "getDeviceContext", "()Lcom/expedia/bookings/data/flights/FlightsCacheHydrateRequest$Context$DeviceContext;", "getLocale", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", "toString", "DeviceContext", "DeviceCharacteristics", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final /* data */ class Context {

        @InterfaceC55851c("currency")
        private final String currency;

        @InterfaceC55851c("device_context")
        private final DeviceContext deviceContext;

        @InterfaceC55851c(C20314k.a.f69542n)
        private final String locale;

        /* compiled from: FlightsCacheHydrateRequest.kt */
        @Metadata(m122959d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u0011\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u000b\u0010\b\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0015\u0010\t\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\r\u001a\u00020\u000eHÖ\u0001J\t\u0010\u000f\u001a\u00020\u0003HÖ\u0001R\u0018\u0010\u0002\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0010"}, m122960d2 = {"Lcom/expedia/bookings/data/flights/FlightsCacheHydrateRequest$Context$DeviceCharacteristics;", "", "deviceOs", "", "<init>", "(Ljava/lang/String;)V", "getDeviceOs", "()Ljava/lang/String;", "component1", "copy", "equals", "", "other", "hashCode", "", "toString", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
        public static final /* data */ class DeviceCharacteristics {

            @InterfaceC55851c("device_os")
            private final String deviceOs;

            public DeviceCharacteristics(String str) {
                this.deviceOs = str;
            }

            public static /* synthetic */ DeviceCharacteristics copy$default(DeviceCharacteristics deviceCharacteristics, String str, int i14, Object obj) {
                if ((i14 & 1) != 0) {
                    str = deviceCharacteristics.deviceOs;
                }
                return deviceCharacteristics.copy(str);
            }

            /* renamed from: component1, reason: from getter */
            public final String getDeviceOs() {
                return this.deviceOs;
            }

            @NotNull
            public final DeviceCharacteristics copy(String deviceOs) {
                return new DeviceCharacteristics(deviceOs);
            }

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                return (other instanceof DeviceCharacteristics) && Intrinsics.m123810e(this.deviceOs, ((DeviceCharacteristics) other).deviceOs);
            }

            public final String getDeviceOs() {
                return this.deviceOs;
            }

            public int hashCode() {
                String str = this.deviceOs;
                if (str == null) {
                    return 0;
                }
                return str.hashCode();
            }

            @NotNull
            public String toString() {
                return "DeviceCharacteristics(deviceOs=" + this.deviceOs + ")";
            }
        }

        public Context(String str, DeviceContext deviceContext, String str2) {
            this.currency = str;
            this.deviceContext = deviceContext;
            this.locale = str2;
        }

        public static /* synthetic */ Context copy$default(Context context, String str, DeviceContext deviceContext, String str2, int i14, Object obj) {
            if ((i14 & 1) != 0) {
                str = context.currency;
            }
            if ((i14 & 2) != 0) {
                deviceContext = context.deviceContext;
            }
            if ((i14 & 4) != 0) {
                str2 = context.locale;
            }
            return context.copy(str, deviceContext, str2);
        }

        /* renamed from: component1, reason: from getter */
        public final String getCurrency() {
            return this.currency;
        }

        /* renamed from: component2, reason: from getter */
        public final DeviceContext getDeviceContext() {
            return this.deviceContext;
        }

        /* renamed from: component3, reason: from getter */
        public final String getLocale() {
            return this.locale;
        }

        @NotNull
        public final Context copy(String currency, DeviceContext deviceContext, String locale) {
            return new Context(currency, deviceContext, locale);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Context)) {
                return false;
            }
            Context context = (Context) other;
            return Intrinsics.m123810e(this.currency, context.currency) && Intrinsics.m123810e(this.deviceContext, context.deviceContext) && Intrinsics.m123810e(this.locale, context.locale);
        }

        public final String getCurrency() {
            return this.currency;
        }

        public final DeviceContext getDeviceContext() {
            return this.deviceContext;
        }

        public final String getLocale() {
            return this.locale;
        }

        public int hashCode() {
            String str = this.currency;
            int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
            DeviceContext deviceContext = this.deviceContext;
            int iHashCode2 = (iHashCode + (deviceContext == null ? 0 : deviceContext.hashCode())) * 31;
            String str2 = this.locale;
            return iHashCode2 + (str2 != null ? str2.hashCode() : 0);
        }

        @NotNull
        public String toString() {
            return "Context(currency=" + this.currency + ", deviceContext=" + this.deviceContext + ", locale=" + this.locale + ")";
        }

        /* compiled from: FlightsCacheHydrateRequest.kt */
        @Metadata(m122959d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B'\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\u0007\u0010\bJ\u000b\u0010\u000e\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u000f\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0010\u001a\u0004\u0018\u00010\u0006HÆ\u0003J-\u0010\u0011\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0006HÆ\u0001J\u0013\u0010\u0012\u001a\u00020\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0015\u001a\u00020\u0016HÖ\u0001J\t\u0010\u0017\u001a\u00020\u0003HÖ\u0001R\u0018\u0010\u0002\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0018\u0010\u0004\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\nR\u0018\u0010\u0005\u001a\u0004\u0018\u00010\u00068\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\r¨\u0006\u0018"}, m122960d2 = {"Lcom/expedia/bookings/data/flights/FlightsCacheHydrateRequest$Context$DeviceContext;", "", "deviceType", "", "deviceUserAgentId", "deviceCharacteristics", "Lcom/expedia/bookings/data/flights/FlightsCacheHydrateRequest$Context$DeviceCharacteristics;", "<init>", "(Ljava/lang/String;Ljava/lang/String;Lcom/expedia/bookings/data/flights/FlightsCacheHydrateRequest$Context$DeviceCharacteristics;)V", "getDeviceType", "()Ljava/lang/String;", "getDeviceUserAgentId", "getDeviceCharacteristics", "()Lcom/expedia/bookings/data/flights/FlightsCacheHydrateRequest$Context$DeviceCharacteristics;", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", "toString", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
        public static final /* data */ class DeviceContext {

            @InterfaceC55851c("device_characteristics")
            private final DeviceCharacteristics deviceCharacteristics;

            @InterfaceC55851c("device_type")
            private final String deviceType;

            @InterfaceC55851c("device_user_agent_id")
            private final String deviceUserAgentId;

            public DeviceContext(String str, String str2, DeviceCharacteristics deviceCharacteristics) {
                this.deviceType = str;
                this.deviceUserAgentId = str2;
                this.deviceCharacteristics = deviceCharacteristics;
            }

            public static /* synthetic */ DeviceContext copy$default(DeviceContext deviceContext, String str, String str2, DeviceCharacteristics deviceCharacteristics, int i14, Object obj) {
                if ((i14 & 1) != 0) {
                    str = deviceContext.deviceType;
                }
                if ((i14 & 2) != 0) {
                    str2 = deviceContext.deviceUserAgentId;
                }
                if ((i14 & 4) != 0) {
                    deviceCharacteristics = deviceContext.deviceCharacteristics;
                }
                return deviceContext.copy(str, str2, deviceCharacteristics);
            }

            /* renamed from: component1, reason: from getter */
            public final String getDeviceType() {
                return this.deviceType;
            }

            /* renamed from: component2, reason: from getter */
            public final String getDeviceUserAgentId() {
                return this.deviceUserAgentId;
            }

            /* renamed from: component3, reason: from getter */
            public final DeviceCharacteristics getDeviceCharacteristics() {
                return this.deviceCharacteristics;
            }

            @NotNull
            public final DeviceContext copy(String deviceType, String deviceUserAgentId, DeviceCharacteristics deviceCharacteristics) {
                return new DeviceContext(deviceType, deviceUserAgentId, deviceCharacteristics);
            }

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                if (!(other instanceof DeviceContext)) {
                    return false;
                }
                DeviceContext deviceContext = (DeviceContext) other;
                return Intrinsics.m123810e(this.deviceType, deviceContext.deviceType) && Intrinsics.m123810e(this.deviceUserAgentId, deviceContext.deviceUserAgentId) && Intrinsics.m123810e(this.deviceCharacteristics, deviceContext.deviceCharacteristics);
            }

            public final DeviceCharacteristics getDeviceCharacteristics() {
                return this.deviceCharacteristics;
            }

            public final String getDeviceType() {
                return this.deviceType;
            }

            public final String getDeviceUserAgentId() {
                return this.deviceUserAgentId;
            }

            public int hashCode() {
                String str = this.deviceType;
                int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
                String str2 = this.deviceUserAgentId;
                int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
                DeviceCharacteristics deviceCharacteristics = this.deviceCharacteristics;
                return iHashCode2 + (deviceCharacteristics != null ? deviceCharacteristics.hashCode() : 0);
            }

            @NotNull
            public String toString() {
                return "DeviceContext(deviceType=" + this.deviceType + ", deviceUserAgentId=" + this.deviceUserAgentId + ", deviceCharacteristics=" + this.deviceCharacteristics + ")";
            }

            public /* synthetic */ DeviceContext(String str, String str2, DeviceCharacteristics deviceCharacteristics, int i14, DefaultConstructorMarker defaultConstructorMarker) {
                this(str, str2, (i14 & 4) != 0 ? new DeviceCharacteristics("ANDROID") : deviceCharacteristics);
            }
        }
    }
}
