package com.expedia.bookings.data.sdui;

import com.expedia.cars.utils.CarConstants;
import kotlin.Metadata;
import kotlin.jvm.JvmField;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import md0.af2;
import md0.xx1;
import md0.zl2;
import nw3.InterfaceC56343d;
import nw3.InterfaceC56355p;
import org.jetbrains.annotations.NotNull;
import pw3.InterfaceC61517f;
import qw3.InterfaceC63334d;
import rw3.C66206d2;
import rw3.C66234j0;
import rw3.C66281s2;
import rw3.C66302x2;

/* compiled from: SDUIInlineNotificationQueryParams.kt */
@Metadata(m122959d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0013\n\u0002\u0010\u000b\n\u0002\b\u000f\b\u0087\b\u0018\u0000 92\u00020\u0001:\u0002:9B3\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\b\u0010\t\u001a\u0004\u0018\u00010\b\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\n¢\u0006\u0004\b\f\u0010\rBM\b\u0010\u0012\u0006\u0010\u000f\u001a\u00020\u000e\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\t\u001a\u0004\u0018\u00010\b\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\n\u0012\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010¢\u0006\u0004\b\f\u0010\u0012J'\u0010\u001b\u001a\u00020\u00182\u0006\u0010\u0013\u001a\u00020\u00002\u0006\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0017\u001a\u00020\u0016H\u0001¢\u0006\u0004\b\u0019\u0010\u001aJ\u0010\u0010\u001c\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u001c\u0010\u001dJ\u0010\u0010\u001e\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\u001e\u0010\u001fJ\u0010\u0010 \u001a\u00020\u0006HÆ\u0003¢\u0006\u0004\b \u0010!J\u0012\u0010\"\u001a\u0004\u0018\u00010\bHÆ\u0003¢\u0006\u0004\b\"\u0010#J\u0012\u0010$\u001a\u0004\u0018\u00010\nHÆ\u0003¢\u0006\u0004\b$\u0010%JF\u0010&\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u00062\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\b2\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\nHÆ\u0001¢\u0006\u0004\b&\u0010'J\u0010\u0010(\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b(\u0010%J\u0010\u0010)\u001a\u00020\u000eHÖ\u0001¢\u0006\u0004\b)\u0010*J\u001a\u0010-\u001a\u00020,2\b\u0010+\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b-\u0010.R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010/\u001a\u0004\b0\u0010\u001dR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u00101\u001a\u0004\b2\u0010\u001fR\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u0007\u00103\u001a\u0004\b4\u0010!R\u0019\u0010\t\u001a\u0004\u0018\u00010\b8\u0006¢\u0006\f\n\u0004\b\t\u00105\u001a\u0004\b6\u0010#R\u0019\u0010\u000b\u001a\u0004\u0018\u00010\n8\u0006¢\u0006\f\n\u0004\b\u000b\u00107\u001a\u0004\b8\u0010%¨\u0006;"}, m122960d2 = {"Lcom/expedia/bookings/data/sdui/SDUIInlineNotificationQueryParams;", "", "Lmd0/zl2;", CarConstants.KEY_FUNNEL_LOCATION, "Lmd0/xx1;", "lob", "Lmd0/af2;", "notificationLocation", "Lcom/expedia/bookings/data/sdui/SDUICustomerNotificationContext;", "context", "", "optionalPageId", "<init>", "(Lmd0/zl2;Lmd0/xx1;Lmd0/af2;Lcom/expedia/bookings/data/sdui/SDUICustomerNotificationContext;Ljava/lang/String;)V", "", "seen0", "Lrw3/s2;", "serializationConstructorMarker", "(ILmd0/zl2;Lmd0/xx1;Lmd0/af2;Lcom/expedia/bookings/data/sdui/SDUICustomerNotificationContext;Ljava/lang/String;Lrw3/s2;)V", "self", "Lqw3/d;", "output", "Lpw3/f;", "serialDesc", "", "write$Self$ExpediaBookings_release", "(Lcom/expedia/bookings/data/sdui/SDUIInlineNotificationQueryParams;Lqw3/d;Lpw3/f;)V", "write$Self", "component1", "()Lmd0/zl2;", "component2", "()Lmd0/xx1;", "component3", "()Lmd0/af2;", "component4", "()Lcom/expedia/bookings/data/sdui/SDUICustomerNotificationContext;", "component5", "()Ljava/lang/String;", "copy", "(Lmd0/zl2;Lmd0/xx1;Lmd0/af2;Lcom/expedia/bookings/data/sdui/SDUICustomerNotificationContext;Ljava/lang/String;)Lcom/expedia/bookings/data/sdui/SDUIInlineNotificationQueryParams;", "toString", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "Lmd0/zl2;", "getFunnelLocation", "Lmd0/xx1;", "getLob", "Lmd0/af2;", "getNotificationLocation", "Lcom/expedia/bookings/data/sdui/SDUICustomerNotificationContext;", "getContext", "Ljava/lang/String;", "getOptionalPageId", "Companion", "$serializer", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@InterfaceC56355p
/* loaded from: classes4.dex */
public final /* data */ class SDUIInlineNotificationQueryParams {
    private final SDUICustomerNotificationContext context;

    @NotNull
    private final zl2 funnelLocation;

    @NotNull
    private final xx1 lob;

    @NotNull
    private final af2 notificationLocation;
    private final String optionalPageId;

    /* renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    @JvmField
    @NotNull
    private static final InterfaceC56343d<Object>[] $childSerializers = {C66234j0.m207739b("com.bex.graphqlmodels.type.PageLocation", zl2.values()), C66234j0.m207739b("com.bex.graphqlmodels.type.LineOfBusinessDomain", xx1.values()), C66234j0.m207739b("com.bex.graphqlmodels.type.NotificationLocationOnPage", af2.values()), null, null};

    /* compiled from: SDUIInlineNotificationQueryParams.kt */
    @Metadata(m122959d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, m122960d2 = {"Lcom/expedia/bookings/data/sdui/SDUIInlineNotificationQueryParams$Companion;", "", "<init>", "()V", "Lnw3/d;", "Lcom/expedia/bookings/data/sdui/SDUIInlineNotificationQueryParams;", "serializer", "()Lnw3/d;", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final class Companion {
        private Companion() {
        }

        @NotNull
        public final InterfaceC56343d<SDUIInlineNotificationQueryParams> serializer() {
            return SDUIInlineNotificationQueryParams$$serializer.INSTANCE;
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    public /* synthetic */ SDUIInlineNotificationQueryParams(int i14, zl2 zl2Var, xx1 xx1Var, af2 af2Var, SDUICustomerNotificationContext sDUICustomerNotificationContext, String str, C66281s2 c66281s2) {
        if (31 != (i14 & 31)) {
            C66206d2.m207664a(i14, 31, SDUIInlineNotificationQueryParams$$serializer.INSTANCE.getDescriptor());
        }
        this.funnelLocation = zl2Var;
        this.lob = xx1Var;
        this.notificationLocation = af2Var;
        this.context = sDUICustomerNotificationContext;
        this.optionalPageId = str;
    }

    public static /* synthetic */ SDUIInlineNotificationQueryParams copy$default(SDUIInlineNotificationQueryParams sDUIInlineNotificationQueryParams, zl2 zl2Var, xx1 xx1Var, af2 af2Var, SDUICustomerNotificationContext sDUICustomerNotificationContext, String str, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            zl2Var = sDUIInlineNotificationQueryParams.funnelLocation;
        }
        if ((i14 & 2) != 0) {
            xx1Var = sDUIInlineNotificationQueryParams.lob;
        }
        if ((i14 & 4) != 0) {
            af2Var = sDUIInlineNotificationQueryParams.notificationLocation;
        }
        if ((i14 & 8) != 0) {
            sDUICustomerNotificationContext = sDUIInlineNotificationQueryParams.context;
        }
        if ((i14 & 16) != 0) {
            str = sDUIInlineNotificationQueryParams.optionalPageId;
        }
        String str2 = str;
        af2 af2Var2 = af2Var;
        return sDUIInlineNotificationQueryParams.copy(zl2Var, xx1Var, af2Var2, sDUICustomerNotificationContext, str2);
    }

    @JvmStatic
    public static final /* synthetic */ void write$Self$ExpediaBookings_release(SDUIInlineNotificationQueryParams self, InterfaceC63334d output, InterfaceC61517f serialDesc) {
        InterfaceC56343d<Object>[] interfaceC56343dArr = $childSerializers;
        output.mo196976o(serialDesc, 0, interfaceC56343dArr[0], self.funnelLocation);
        output.mo196976o(serialDesc, 1, interfaceC56343dArr[1], self.lob);
        output.mo196976o(serialDesc, 2, interfaceC56343dArr[2], self.notificationLocation);
        output.mo196987z(serialDesc, 3, SDUICustomerNotificationContext$$serializer.INSTANCE, self.context);
        output.mo196987z(serialDesc, 4, C66302x2.f265857a, self.optionalPageId);
    }

    @NotNull
    /* renamed from: component1, reason: from getter */
    public final zl2 getFunnelLocation() {
        return this.funnelLocation;
    }

    @NotNull
    /* renamed from: component2, reason: from getter */
    public final xx1 getLob() {
        return this.lob;
    }

    @NotNull
    /* renamed from: component3, reason: from getter */
    public final af2 getNotificationLocation() {
        return this.notificationLocation;
    }

    /* renamed from: component4, reason: from getter */
    public final SDUICustomerNotificationContext getContext() {
        return this.context;
    }

    /* renamed from: component5, reason: from getter */
    public final String getOptionalPageId() {
        return this.optionalPageId;
    }

    @NotNull
    public final SDUIInlineNotificationQueryParams copy(@NotNull zl2 funnelLocation, @NotNull xx1 lob, @NotNull af2 notificationLocation, SDUICustomerNotificationContext context, String optionalPageId) {
        Intrinsics.checkNotNullParameter(funnelLocation, "funnelLocation");
        Intrinsics.checkNotNullParameter(lob, "lob");
        Intrinsics.checkNotNullParameter(notificationLocation, "notificationLocation");
        return new SDUIInlineNotificationQueryParams(funnelLocation, lob, notificationLocation, context, optionalPageId);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof SDUIInlineNotificationQueryParams)) {
            return false;
        }
        SDUIInlineNotificationQueryParams sDUIInlineNotificationQueryParams = (SDUIInlineNotificationQueryParams) other;
        return this.funnelLocation == sDUIInlineNotificationQueryParams.funnelLocation && this.lob == sDUIInlineNotificationQueryParams.lob && this.notificationLocation == sDUIInlineNotificationQueryParams.notificationLocation && Intrinsics.m123810e(this.context, sDUIInlineNotificationQueryParams.context) && Intrinsics.m123810e(this.optionalPageId, sDUIInlineNotificationQueryParams.optionalPageId);
    }

    public final SDUICustomerNotificationContext getContext() {
        return this.context;
    }

    @NotNull
    public final zl2 getFunnelLocation() {
        return this.funnelLocation;
    }

    @NotNull
    public final xx1 getLob() {
        return this.lob;
    }

    @NotNull
    public final af2 getNotificationLocation() {
        return this.notificationLocation;
    }

    public final String getOptionalPageId() {
        return this.optionalPageId;
    }

    public int hashCode() {
        int iHashCode = ((((this.funnelLocation.hashCode() * 31) + this.lob.hashCode()) * 31) + this.notificationLocation.hashCode()) * 31;
        SDUICustomerNotificationContext sDUICustomerNotificationContext = this.context;
        int iHashCode2 = (iHashCode + (sDUICustomerNotificationContext == null ? 0 : sDUICustomerNotificationContext.hashCode())) * 31;
        String str = this.optionalPageId;
        return iHashCode2 + (str != null ? str.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "SDUIInlineNotificationQueryParams(funnelLocation=" + this.funnelLocation + ", lob=" + this.lob + ", notificationLocation=" + this.notificationLocation + ", context=" + this.context + ", optionalPageId=" + this.optionalPageId + ")";
    }

    public SDUIInlineNotificationQueryParams(@NotNull zl2 funnelLocation, @NotNull xx1 lob, @NotNull af2 notificationLocation, SDUICustomerNotificationContext sDUICustomerNotificationContext, String str) {
        Intrinsics.checkNotNullParameter(funnelLocation, "funnelLocation");
        Intrinsics.checkNotNullParameter(lob, "lob");
        Intrinsics.checkNotNullParameter(notificationLocation, "notificationLocation");
        this.funnelLocation = funnelLocation;
        this.lob = lob;
        this.notificationLocation = notificationLocation;
        this.context = sDUICustomerNotificationContext;
        this.optionalPageId = str;
    }
}
