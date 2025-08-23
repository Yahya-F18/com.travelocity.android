package o03;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.google.android.gms.common.Scopes;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import ma.InterfaceC46486m0;
import org.jetbrains.annotations.NotNull;
import x03.EnumC81321l1;
import x03.EnumC81322l2;
import x03.EnumC81380x0;

/* compiled from: IdentitySuccessResponse.kt */
@Metadata(m122959d1 = {"\u0000n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b+\b\u0086\b\u0018\u00002\u00020\u0001:\bBI0'+.2)B\u0083\u0001\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\b\u0010\t\u001a\u0004\u0018\u00010\b\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\n\u0012\b\u0010\r\u001a\u0004\u0018\u00010\f\u0012\b\u0010\u000f\u001a\u0004\u0018\u00010\u000e\u0012\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010\u0012\u000e\u0010\u0014\u001a\n\u0012\u0004\u0012\u00020\u0013\u0018\u00010\u0012\u0012\b\u0010\u0016\u001a\u0004\u0018\u00010\u0015\u0012\b\u0010\u0018\u001a\u0004\u0018\u00010\u0017\u0012\b\u0010\u001a\u001a\u0004\u0018\u00010\u0019¢\u0006\u0004\b\u001b\u0010\u001cJ\u0010\u0010\u001e\u001a\u00020\u001dHÖ\u0001¢\u0006\u0004\b\u001e\u0010\u001fJ\u0010\u0010!\u001a\u00020 HÖ\u0001¢\u0006\u0004\b!\u0010\"J\u001a\u0010%\u001a\u00020\u00192\b\u0010$\u001a\u0004\u0018\u00010#HÖ\u0003¢\u0006\u0004\b%\u0010&R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b'\u0010(\u001a\u0004\b)\u0010*R\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b+\u0010,\u001a\u0004\b+\u0010-R\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b.\u0010/\u001a\u0004\b0\u00101R\u0019\u0010\t\u001a\u0004\u0018\u00010\b8\u0006¢\u0006\f\n\u0004\b2\u00103\u001a\u0004\b2\u00104R\u0019\u0010\u000b\u001a\u0004\u0018\u00010\n8\u0006¢\u0006\f\n\u0004\b)\u00105\u001a\u0004\b6\u00107R\u0019\u0010\r\u001a\u0004\u0018\u00010\f8\u0006¢\u0006\f\n\u0004\b6\u00108\u001a\u0004\b.\u00109R\u0019\u0010\u000f\u001a\u0004\u0018\u00010\u000e8\u0006¢\u0006\f\n\u0004\b:\u0010;\u001a\u0004\b<\u0010=R\u0019\u0010\u0011\u001a\u0004\u0018\u00010\u00108\u0006¢\u0006\f\n\u0004\b<\u0010>\u001a\u0004\b:\u0010?R\u001f\u0010\u0014\u001a\n\u0012\u0004\u0012\u00020\u0013\u0018\u00010\u00128\u0006¢\u0006\f\n\u0004\b@\u0010A\u001a\u0004\bB\u0010CR\u0019\u0010\u0016\u001a\u0004\u0018\u00010\u00158\u0006¢\u0006\f\n\u0004\bD\u0010E\u001a\u0004\b'\u0010FR\u0019\u0010\u0018\u001a\u0004\u0018\u00010\u00178\u0006¢\u0006\f\n\u0004\bG\u0010H\u001a\u0004\bI\u0010JR\u0019\u0010\u001a\u001a\u0004\u0018\u00010\u00198\u0006¢\u0006\f\n\u0004\bK\u0010L\u001a\u0004\b@\u0010M¨\u0006N"}, m122960d2 = {"Lo03/e6;", "Lma/m0;", "Lo03/e6$f;", "identitySessionAction", "Lo03/e6$d;", "identityComponentLayout", "Lo03/e6$b;", "clientSideImpressionEventAnalytics", "Lo03/e6$e;", "identityRedirectAction", "Lx03/l2;", "identitySuccessType", "Lx03/l1;", "identityLoginScenario", "Lo03/e6$h;", Scopes.PROFILE, "Lo03/e6$g;", "loyaltyMembershipInfo", "", "Lo03/e6$a;", "analytics", "Lo03/e6$c;", "flowContext", "Lx03/x0;", "analyticsPayloadType", "", "isNumberCollectionEnabled", "<init>", "(Lo03/e6$f;Lo03/e6$d;Lo03/e6$b;Lo03/e6$e;Lx03/l2;Lx03/l1;Lo03/e6$h;Lo03/e6$g;Ljava/util/List;Lo03/e6$c;Lx03/x0;Ljava/lang/Boolean;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "equals", "(Ljava/lang/Object;)Z", "d", "Lo03/e6$f;", "h", "()Lo03/e6$f;", "e", "Lo03/e6$d;", "()Lo03/e6$d;", PhoneLaunchActivity.TAG, "Lo03/e6$b;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "()Lo03/e6$b;", "g", "Lo03/e6$e;", "()Lo03/e6$e;", "Lx03/l2;", "i", "()Lx03/l2;", "Lx03/l1;", "()Lx03/l1;", "j", "Lo03/e6$h;", "k", "()Lo03/e6$h;", "Lo03/e6$g;", "()Lo03/e6$g;", "l", "Ljava/util/List;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Ljava/util/List;", "m", "Lo03/e6$c;", "()Lo03/e6$c;", "n", "Lx03/x0;", "b", "()Lx03/x0;", "o", "Ljava/lang/Boolean;", "()Ljava/lang/Boolean;", "networking_release"}, m122961k = 1, m122962mv = {1, 9, 0}, m122964xi = 48)
/* renamed from: o03.e6, reason: from toString */
/* loaded from: classes3.dex */
public final /* data */ class IdentitySuccessResponse implements InterfaceC46486m0 {

    /* renamed from: d, reason: from kotlin metadata and from toString */
    public final IdentitySessionAction identitySessionAction;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    public final IdentityComponentLayout identityComponentLayout;

    /* renamed from: f, reason: from kotlin metadata and from toString */
    @NotNull
    public final ClientSideImpressionEventAnalytics clientSideImpressionEventAnalytics;

    /* renamed from: g, reason: from kotlin metadata and from toString */
    public final IdentityRedirectAction identityRedirectAction;

    /* renamed from: h, reason: from kotlin metadata and from toString */
    public final EnumC81322l2 identitySuccessType;

    /* renamed from: i, reason: from kotlin metadata and from toString */
    public final EnumC81321l1 identityLoginScenario;

    /* renamed from: j, reason: from kotlin metadata and from toString */
    public final Profile profile;

    /* renamed from: k, reason: from kotlin metadata and from toString */
    public final LoyaltyMembershipInfo loyaltyMembershipInfo;

    /* renamed from: l, reason: from kotlin metadata and from toString */
    public final List<Analytic> analytics;

    /* renamed from: m, reason: from kotlin metadata and from toString */
    public final FlowContext flowContext;

    /* renamed from: n, reason: from kotlin metadata and from toString */
    public final EnumC81380x0 analyticsPayloadType;

    /* renamed from: o, reason: from kotlin metadata and from toString */
    public final Boolean isNumberCollectionEnabled;

    /* compiled from: IdentitySuccessResponse.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lo03/e6$a;", "", "", "__typename", "Lo03/n;", "clickStreamAnalytics", "<init>", "(Ljava/lang/String;Lo03/n;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lo03/n;", "()Lo03/n;", "networking_release"}, m122961k = 1, m122962mv = {1, 9, 0}, m122964xi = 48)
    /* renamed from: o03.e6$a, reason: from toString */
    public static final /* data */ class Analytic {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final ClickStreamAnalytics clickStreamAnalytics;

        public Analytic(@NotNull String __typename, @NotNull ClickStreamAnalytics clickStreamAnalytics) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(clickStreamAnalytics, "clickStreamAnalytics");
            this.__typename = __typename;
            this.clickStreamAnalytics = clickStreamAnalytics;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final ClickStreamAnalytics getClickStreamAnalytics() {
            return this.clickStreamAnalytics;
        }

        @NotNull
        /* renamed from: b, reason: from getter */
        public final String get__typename() {
            return this.__typename;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Analytic)) {
                return false;
            }
            Analytic analytic = (Analytic) other;
            return Intrinsics.m123810e(this.__typename, analytic.__typename) && Intrinsics.m123810e(this.clickStreamAnalytics, analytic.clickStreamAnalytics);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.clickStreamAnalytics.hashCode();
        }

        @NotNull
        public String toString() {
            return "Analytic(__typename=" + this.__typename + ", clickStreamAnalytics=" + this.clickStreamAnalytics + ")";
        }
    }

    /* compiled from: IdentitySuccessResponse.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lo03/e6$b;", "", "", "__typename", "Lo03/s;", "clientSideImpressionAnalytics", "<init>", "(Ljava/lang/String;Lo03/s;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lo03/s;", "()Lo03/s;", "networking_release"}, m122961k = 1, m122962mv = {1, 9, 0}, m122964xi = 48)
    /* renamed from: o03.e6$b, reason: from toString */
    public static final /* data */ class ClientSideImpressionEventAnalytics {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final ClientSideImpressionAnalytics clientSideImpressionAnalytics;

        public ClientSideImpressionEventAnalytics(@NotNull String __typename, @NotNull ClientSideImpressionAnalytics clientSideImpressionAnalytics) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(clientSideImpressionAnalytics, "clientSideImpressionAnalytics");
            this.__typename = __typename;
            this.clientSideImpressionAnalytics = clientSideImpressionAnalytics;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final ClientSideImpressionAnalytics getClientSideImpressionAnalytics() {
            return this.clientSideImpressionAnalytics;
        }

        @NotNull
        /* renamed from: b, reason: from getter */
        public final String get__typename() {
            return this.__typename;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof ClientSideImpressionEventAnalytics)) {
                return false;
            }
            ClientSideImpressionEventAnalytics clientSideImpressionEventAnalytics = (ClientSideImpressionEventAnalytics) other;
            return Intrinsics.m123810e(this.__typename, clientSideImpressionEventAnalytics.__typename) && Intrinsics.m123810e(this.clientSideImpressionAnalytics, clientSideImpressionEventAnalytics.clientSideImpressionAnalytics);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.clientSideImpressionAnalytics.hashCode();
        }

        @NotNull
        public String toString() {
            return "ClientSideImpressionEventAnalytics(__typename=" + this.__typename + ", clientSideImpressionAnalytics=" + this.clientSideImpressionAnalytics + ")";
        }
    }

    /* compiled from: IdentitySuccessResponse.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lo03/e6$c;", "", "", "__typename", "Lo03/p7;", "migrationFlowContext", "<init>", "(Ljava/lang/String;Lo03/p7;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lo03/p7;", "()Lo03/p7;", "networking_release"}, m122961k = 1, m122962mv = {1, 9, 0}, m122964xi = 48)
    /* renamed from: o03.e6$c, reason: from toString */
    public static final /* data */ class FlowContext {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final MigrationFlowContext migrationFlowContext;

        public FlowContext(@NotNull String __typename, @NotNull MigrationFlowContext migrationFlowContext) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(migrationFlowContext, "migrationFlowContext");
            this.__typename = __typename;
            this.migrationFlowContext = migrationFlowContext;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final MigrationFlowContext getMigrationFlowContext() {
            return this.migrationFlowContext;
        }

        @NotNull
        /* renamed from: b, reason: from getter */
        public final String get__typename() {
            return this.__typename;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof FlowContext)) {
                return false;
            }
            FlowContext flowContext = (FlowContext) other;
            return Intrinsics.m123810e(this.__typename, flowContext.__typename) && Intrinsics.m123810e(this.migrationFlowContext, flowContext.migrationFlowContext);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.migrationFlowContext.hashCode();
        }

        @NotNull
        public String toString() {
            return "FlowContext(__typename=" + this.__typename + ", migrationFlowContext=" + this.migrationFlowContext + ")";
        }
    }

    /* compiled from: IdentitySuccessResponse.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lo03/e6$d;", "", "", "__typename", "Lo03/w1;", "identityComponentLayout", "<init>", "(Ljava/lang/String;Lo03/w1;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lo03/w1;", "()Lo03/w1;", "networking_release"}, m122961k = 1, m122962mv = {1, 9, 0}, m122964xi = 48)
    /* renamed from: o03.e6$d, reason: from toString */
    public static final /* data */ class IdentityComponentLayout {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final o03.IdentityComponentLayout identityComponentLayout;

        public IdentityComponentLayout(@NotNull String __typename, @NotNull o03.IdentityComponentLayout identityComponentLayout) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(identityComponentLayout, "identityComponentLayout");
            this.__typename = __typename;
            this.identityComponentLayout = identityComponentLayout;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final o03.IdentityComponentLayout getIdentityComponentLayout() {
            return this.identityComponentLayout;
        }

        @NotNull
        /* renamed from: b, reason: from getter */
        public final String get__typename() {
            return this.__typename;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof IdentityComponentLayout)) {
                return false;
            }
            IdentityComponentLayout identityComponentLayout = (IdentityComponentLayout) other;
            return Intrinsics.m123810e(this.__typename, identityComponentLayout.__typename) && Intrinsics.m123810e(this.identityComponentLayout, identityComponentLayout.identityComponentLayout);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.identityComponentLayout.hashCode();
        }

        @NotNull
        public String toString() {
            return "IdentityComponentLayout(__typename=" + this.__typename + ", identityComponentLayout=" + this.identityComponentLayout + ")";
        }
    }

    /* compiled from: IdentitySuccessResponse.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lo03/e6$e;", "", "", "__typename", "Lo03/f7;", "linkAction", "<init>", "(Ljava/lang/String;Lo03/f7;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lo03/f7;", "()Lo03/f7;", "networking_release"}, m122961k = 1, m122962mv = {1, 9, 0}, m122964xi = 48)
    /* renamed from: o03.e6$e, reason: from toString */
    public static final /* data */ class IdentityRedirectAction {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final LinkAction linkAction;

        public IdentityRedirectAction(@NotNull String __typename, @NotNull LinkAction linkAction) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(linkAction, "linkAction");
            this.__typename = __typename;
            this.linkAction = linkAction;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final LinkAction getLinkAction() {
            return this.linkAction;
        }

        @NotNull
        /* renamed from: b, reason: from getter */
        public final String get__typename() {
            return this.__typename;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof IdentityRedirectAction)) {
                return false;
            }
            IdentityRedirectAction identityRedirectAction = (IdentityRedirectAction) other;
            return Intrinsics.m123810e(this.__typename, identityRedirectAction.__typename) && Intrinsics.m123810e(this.linkAction, identityRedirectAction.linkAction);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.linkAction.hashCode();
        }

        @NotNull
        public String toString() {
            return "IdentityRedirectAction(__typename=" + this.__typename + ", linkAction=" + this.linkAction + ")";
        }
    }

    /* compiled from: IdentitySuccessResponse.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lo03/e6$f;", "", "", "__typename", "Lo03/x8;", "sessionAction", "<init>", "(Ljava/lang/String;Lo03/x8;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lo03/x8;", "()Lo03/x8;", "networking_release"}, m122961k = 1, m122962mv = {1, 9, 0}, m122964xi = 48)
    /* renamed from: o03.e6$f, reason: from toString */
    public static final /* data */ class IdentitySessionAction {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final SessionAction sessionAction;

        public IdentitySessionAction(@NotNull String __typename, @NotNull SessionAction sessionAction) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(sessionAction, "sessionAction");
            this.__typename = __typename;
            this.sessionAction = sessionAction;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final SessionAction getSessionAction() {
            return this.sessionAction;
        }

        @NotNull
        /* renamed from: b, reason: from getter */
        public final String get__typename() {
            return this.__typename;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof IdentitySessionAction)) {
                return false;
            }
            IdentitySessionAction identitySessionAction = (IdentitySessionAction) other;
            return Intrinsics.m123810e(this.__typename, identitySessionAction.__typename) && Intrinsics.m123810e(this.sessionAction, identitySessionAction.sessionAction);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.sessionAction.hashCode();
        }

        @NotNull
        public String toString() {
            return "IdentitySessionAction(__typename=" + this.__typename + ", sessionAction=" + this.sessionAction + ")";
        }
    }

    /* compiled from: IdentitySuccessResponse.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lo03/e6$g;", "", "", "__typename", "Lo03/ia;", "travelerLoyaltyMembershipInfo", "<init>", "(Ljava/lang/String;Lo03/ia;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lo03/ia;", "()Lo03/ia;", "networking_release"}, m122961k = 1, m122962mv = {1, 9, 0}, m122964xi = 48)
    /* renamed from: o03.e6$g, reason: from toString */
    public static final /* data */ class LoyaltyMembershipInfo {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final TravelerLoyaltyMembershipInfo travelerLoyaltyMembershipInfo;

        public LoyaltyMembershipInfo(@NotNull String __typename, @NotNull TravelerLoyaltyMembershipInfo travelerLoyaltyMembershipInfo) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(travelerLoyaltyMembershipInfo, "travelerLoyaltyMembershipInfo");
            this.__typename = __typename;
            this.travelerLoyaltyMembershipInfo = travelerLoyaltyMembershipInfo;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final TravelerLoyaltyMembershipInfo getTravelerLoyaltyMembershipInfo() {
            return this.travelerLoyaltyMembershipInfo;
        }

        @NotNull
        /* renamed from: b, reason: from getter */
        public final String get__typename() {
            return this.__typename;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof LoyaltyMembershipInfo)) {
                return false;
            }
            LoyaltyMembershipInfo loyaltyMembershipInfo = (LoyaltyMembershipInfo) other;
            return Intrinsics.m123810e(this.__typename, loyaltyMembershipInfo.__typename) && Intrinsics.m123810e(this.travelerLoyaltyMembershipInfo, loyaltyMembershipInfo.travelerLoyaltyMembershipInfo);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.travelerLoyaltyMembershipInfo.hashCode();
        }

        @NotNull
        public String toString() {
            return "LoyaltyMembershipInfo(__typename=" + this.__typename + ", travelerLoyaltyMembershipInfo=" + this.travelerLoyaltyMembershipInfo + ")";
        }
    }

    /* compiled from: IdentitySuccessResponse.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lo03/e6$h;", "", "", "__typename", "Lo03/na;", "travelerProfile", "<init>", "(Ljava/lang/String;Lo03/na;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lo03/na;", "()Lo03/na;", "networking_release"}, m122961k = 1, m122962mv = {1, 9, 0}, m122964xi = 48)
    /* renamed from: o03.e6$h, reason: from toString */
    public static final /* data */ class Profile {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final TravelerProfile travelerProfile;

        public Profile(@NotNull String __typename, @NotNull TravelerProfile travelerProfile) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(travelerProfile, "travelerProfile");
            this.__typename = __typename;
            this.travelerProfile = travelerProfile;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final TravelerProfile getTravelerProfile() {
            return this.travelerProfile;
        }

        @NotNull
        /* renamed from: b, reason: from getter */
        public final String get__typename() {
            return this.__typename;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Profile)) {
                return false;
            }
            Profile profile = (Profile) other;
            return Intrinsics.m123810e(this.__typename, profile.__typename) && Intrinsics.m123810e(this.travelerProfile, profile.travelerProfile);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.travelerProfile.hashCode();
        }

        @NotNull
        public String toString() {
            return "Profile(__typename=" + this.__typename + ", travelerProfile=" + this.travelerProfile + ")";
        }
    }

    public IdentitySuccessResponse(IdentitySessionAction identitySessionAction, IdentityComponentLayout identityComponentLayout, @NotNull ClientSideImpressionEventAnalytics clientSideImpressionEventAnalytics, IdentityRedirectAction identityRedirectAction, EnumC81322l2 enumC81322l2, EnumC81321l1 enumC81321l1, Profile profile, LoyaltyMembershipInfo loyaltyMembershipInfo, List<Analytic> list, FlowContext flowContext, EnumC81380x0 enumC81380x0, Boolean bool) {
        Intrinsics.checkNotNullParameter(clientSideImpressionEventAnalytics, "clientSideImpressionEventAnalytics");
        this.identitySessionAction = identitySessionAction;
        this.identityComponentLayout = identityComponentLayout;
        this.clientSideImpressionEventAnalytics = clientSideImpressionEventAnalytics;
        this.identityRedirectAction = identityRedirectAction;
        this.identitySuccessType = enumC81322l2;
        this.identityLoginScenario = enumC81321l1;
        this.profile = profile;
        this.loyaltyMembershipInfo = loyaltyMembershipInfo;
        this.analytics = list;
        this.flowContext = flowContext;
        this.analyticsPayloadType = enumC81380x0;
        this.isNumberCollectionEnabled = bool;
    }

    /* renamed from: a */
    public final List<Analytic> m176298a() {
        return this.analytics;
    }

    /* renamed from: b, reason: from getter */
    public final EnumC81380x0 getAnalyticsPayloadType() {
        return this.analyticsPayloadType;
    }

    @NotNull
    /* renamed from: c, reason: from getter */
    public final ClientSideImpressionEventAnalytics getClientSideImpressionEventAnalytics() {
        return this.clientSideImpressionEventAnalytics;
    }

    /* renamed from: d, reason: from getter */
    public final FlowContext getFlowContext() {
        return this.flowContext;
    }

    /* renamed from: e, reason: from getter */
    public final IdentityComponentLayout getIdentityComponentLayout() {
        return this.identityComponentLayout;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof IdentitySuccessResponse)) {
            return false;
        }
        IdentitySuccessResponse identitySuccessResponse = (IdentitySuccessResponse) other;
        return Intrinsics.m123810e(this.identitySessionAction, identitySuccessResponse.identitySessionAction) && Intrinsics.m123810e(this.identityComponentLayout, identitySuccessResponse.identityComponentLayout) && Intrinsics.m123810e(this.clientSideImpressionEventAnalytics, identitySuccessResponse.clientSideImpressionEventAnalytics) && Intrinsics.m123810e(this.identityRedirectAction, identitySuccessResponse.identityRedirectAction) && this.identitySuccessType == identitySuccessResponse.identitySuccessType && this.identityLoginScenario == identitySuccessResponse.identityLoginScenario && Intrinsics.m123810e(this.profile, identitySuccessResponse.profile) && Intrinsics.m123810e(this.loyaltyMembershipInfo, identitySuccessResponse.loyaltyMembershipInfo) && Intrinsics.m123810e(this.analytics, identitySuccessResponse.analytics) && Intrinsics.m123810e(this.flowContext, identitySuccessResponse.flowContext) && this.analyticsPayloadType == identitySuccessResponse.analyticsPayloadType && Intrinsics.m123810e(this.isNumberCollectionEnabled, identitySuccessResponse.isNumberCollectionEnabled);
    }

    /* renamed from: f, reason: from getter */
    public final EnumC81321l1 getIdentityLoginScenario() {
        return this.identityLoginScenario;
    }

    /* renamed from: g, reason: from getter */
    public final IdentityRedirectAction getIdentityRedirectAction() {
        return this.identityRedirectAction;
    }

    /* renamed from: h, reason: from getter */
    public final IdentitySessionAction getIdentitySessionAction() {
        return this.identitySessionAction;
    }

    public int hashCode() {
        IdentitySessionAction identitySessionAction = this.identitySessionAction;
        int iHashCode = (identitySessionAction == null ? 0 : identitySessionAction.hashCode()) * 31;
        IdentityComponentLayout identityComponentLayout = this.identityComponentLayout;
        int iHashCode2 = (((iHashCode + (identityComponentLayout == null ? 0 : identityComponentLayout.hashCode())) * 31) + this.clientSideImpressionEventAnalytics.hashCode()) * 31;
        IdentityRedirectAction identityRedirectAction = this.identityRedirectAction;
        int iHashCode3 = (iHashCode2 + (identityRedirectAction == null ? 0 : identityRedirectAction.hashCode())) * 31;
        EnumC81322l2 enumC81322l2 = this.identitySuccessType;
        int iHashCode4 = (iHashCode3 + (enumC81322l2 == null ? 0 : enumC81322l2.hashCode())) * 31;
        EnumC81321l1 enumC81321l1 = this.identityLoginScenario;
        int iHashCode5 = (iHashCode4 + (enumC81321l1 == null ? 0 : enumC81321l1.hashCode())) * 31;
        Profile profile = this.profile;
        int iHashCode6 = (iHashCode5 + (profile == null ? 0 : profile.hashCode())) * 31;
        LoyaltyMembershipInfo loyaltyMembershipInfo = this.loyaltyMembershipInfo;
        int iHashCode7 = (iHashCode6 + (loyaltyMembershipInfo == null ? 0 : loyaltyMembershipInfo.hashCode())) * 31;
        List<Analytic> list = this.analytics;
        int iHashCode8 = (iHashCode7 + (list == null ? 0 : list.hashCode())) * 31;
        FlowContext flowContext = this.flowContext;
        int iHashCode9 = (iHashCode8 + (flowContext == null ? 0 : flowContext.hashCode())) * 31;
        EnumC81380x0 enumC81380x0 = this.analyticsPayloadType;
        int iHashCode10 = (iHashCode9 + (enumC81380x0 == null ? 0 : enumC81380x0.hashCode())) * 31;
        Boolean bool = this.isNumberCollectionEnabled;
        return iHashCode10 + (bool != null ? bool.hashCode() : 0);
    }

    /* renamed from: i, reason: from getter */
    public final EnumC81322l2 getIdentitySuccessType() {
        return this.identitySuccessType;
    }

    /* renamed from: j, reason: from getter */
    public final LoyaltyMembershipInfo getLoyaltyMembershipInfo() {
        return this.loyaltyMembershipInfo;
    }

    /* renamed from: k, reason: from getter */
    public final Profile getProfile() {
        return this.profile;
    }

    /* renamed from: l, reason: from getter */
    public final Boolean getIsNumberCollectionEnabled() {
        return this.isNumberCollectionEnabled;
    }

    @NotNull
    public String toString() {
        return "IdentitySuccessResponse(identitySessionAction=" + this.identitySessionAction + ", identityComponentLayout=" + this.identityComponentLayout + ", clientSideImpressionEventAnalytics=" + this.clientSideImpressionEventAnalytics + ", identityRedirectAction=" + this.identityRedirectAction + ", identitySuccessType=" + this.identitySuccessType + ", identityLoginScenario=" + this.identityLoginScenario + ", profile=" + this.profile + ", loyaltyMembershipInfo=" + this.loyaltyMembershipInfo + ", analytics=" + this.analytics + ", flowContext=" + this.flowContext + ", analyticsPayloadType=" + this.analyticsPayloadType + ", isNumberCollectionEnabled=" + this.isNumberCollectionEnabled + ")";
    }
}
