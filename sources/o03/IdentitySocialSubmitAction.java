package o03;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.bookings.utils.Constants;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import ma.InterfaceC46486m0;
import org.jetbrains.annotations.NotNull;
import x03.EnumC81292f2;
import x03.EnumC81380x0;

/* compiled from: IdentitySocialSubmitAction.kt */
@Metadata(m122959d1 = {"\u0000v\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b*\b\u0086\b\u0018\u00002\u00020\u0001:\t:<Q,/3597B³\u0001\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0006\u001a\u00020\u0002\u0012\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00020\u0007\u0012\b\u0010\t\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\r\u001a\u00020\f\u0012\u0006\u0010\u000f\u001a\u00020\u000e\u0012\u0006\u0010\u0011\u001a\u00020\u0010\u0012\f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00120\u0007\u0012\u0006\u0010\u0014\u001a\u00020\u0002\u0012\f\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00150\u0007\u0012\b\u0010\u0017\u001a\u0004\u0018\u00010\u0002\u0012\u000e\u0010\u0019\u001a\n\u0012\u0004\u0012\u00020\u0018\u0018\u00010\u0007\u0012\b\u0010\u001b\u001a\u0004\u0018\u00010\u001a\u0012\b\u0010\u001d\u001a\u0004\u0018\u00010\u001c\u0012\b\u0010\u001f\u001a\u0004\u0018\u00010\u001e¢\u0006\u0004\b \u0010!J\u0010\u0010\"\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\"\u0010#J\u0010\u0010%\u001a\u00020$HÖ\u0001¢\u0006\u0004\b%\u0010&J\u001a\u0010*\u001a\u00020)2\b\u0010(\u001a\u0004\u0018\u00010'HÖ\u0003¢\u0006\u0004\b*\u0010+R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b,\u0010-\u001a\u0004\b.\u0010#R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b/\u00100\u001a\u0004\b1\u00102R\u0017\u0010\u0006\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b3\u0010-\u001a\u0004\b4\u0010#R\u001d\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00020\u00078\u0006¢\u0006\f\n\u0004\b5\u00106\u001a\u0004\b7\u00108R\u0019\u0010\t\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b9\u0010-\u001a\u0004\b:\u0010#R\u0017\u0010\u000b\u001a\u00020\n8\u0006¢\u0006\f\n\u0004\b7\u0010;\u001a\u0004\b<\u0010=R\u0017\u0010\r\u001a\u00020\f8\u0006¢\u0006\f\n\u0004\b4\u0010>\u001a\u0004\b/\u0010?R\u0017\u0010\u000f\u001a\u00020\u000e8\u0006¢\u0006\f\n\u0004\b@\u0010A\u001a\u0004\bB\u0010CR\u0017\u0010\u0011\u001a\u00020\u00108\u0006¢\u0006\f\n\u0004\bD\u0010E\u001a\u0004\b5\u0010FR\u001d\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00120\u00078\u0006¢\u0006\f\n\u0004\bG\u00106\u001a\u0004\b,\u00108R\u0017\u0010\u0014\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\bH\u0010-\u001a\u0004\b9\u0010#R\u001d\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00150\u00078\u0006¢\u0006\f\n\u0004\b1\u00106\u001a\u0004\bG\u00108R\u0019\u0010\u0017\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\bB\u0010-\u001a\u0004\bH\u0010#R\u001f\u0010\u0019\u001a\n\u0012\u0004\u0012\u00020\u0018\u0018\u00010\u00078\u0006¢\u0006\f\n\u0004\b.\u00106\u001a\u0004\b3\u00108R\u0019\u0010\u001b\u001a\u0004\u0018\u00010\u001a8\u0006¢\u0006\f\n\u0004\bI\u0010J\u001a\u0004\bD\u0010KR\u0019\u0010\u001d\u001a\u0004\u0018\u00010\u001c8\u0006¢\u0006\f\n\u0004\bL\u0010M\u001a\u0004\b@\u0010NR\u0019\u0010\u001f\u001a\u0004\u0018\u00010\u001e8\u0006¢\u0006\f\n\u0004\bO\u0010P\u001a\u0004\bQ\u0010R¨\u0006S"}, m122960d2 = {"Lo03/d5;", "Lma/m0;", "", "__typename", "Lx03/f2;", "socialType", "nonce", "", "inputIds", Constants.HOTEL_FILTER_ACCESSIBILITY, "Lo03/d5$a;", "analytics", "Lo03/d5$c;", "cancelAnalytics", "Lo03/d5$i;", "submitAnalytics", "Lo03/d5$e;", "clientFailureAnalytics", "Lo03/d5$b;", "atoActions", "context", "Lo03/d5$h;", "requestInputPairList", "retrieveAtoLayout", "Lo03/d5$d;", "clickStreamAnalytics", "Lo03/d5$g;", "preAction", "Lo03/d5$f;", "popupShownAnalytics", "Lx03/x0;", "analyticsPayloadType", "<init>", "(Ljava/lang/String;Lx03/f2;Ljava/lang/String;Ljava/util/List;Ljava/lang/String;Lo03/d5$a;Lo03/d5$c;Lo03/d5$i;Lo03/d5$e;Ljava/util/List;Ljava/lang/String;Ljava/util/List;Ljava/lang/String;Ljava/util/List;Lo03/d5$g;Lo03/d5$f;Lx03/x0;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "d", "Ljava/lang/String;", "q", "e", "Lx03/f2;", "o", "()Lx03/f2;", PhoneLaunchActivity.TAG, "j", "g", "Ljava/util/List;", "i", "()Ljava/util/List;", "h", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lo03/d5$a;", "b", "()Lo03/d5$a;", "Lo03/d5$c;", "()Lo03/d5$c;", "k", "Lo03/d5$i;", "p", "()Lo03/d5$i;", "l", "Lo03/d5$e;", "()Lo03/d5$e;", "m", "n", "r", "Lo03/d5$g;", "()Lo03/d5$g;", "s", "Lo03/d5$f;", "()Lo03/d5$f;", "t", "Lx03/x0;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "()Lx03/x0;", "networking_release"}, m122961k = 1, m122962mv = {1, 9, 0}, m122964xi = 48)
/* renamed from: o03.d5, reason: from toString */
/* loaded from: classes3.dex */
public final /* data */ class IdentitySocialSubmitAction implements InterfaceC46486m0 {

    /* renamed from: d, reason: from kotlin metadata and from toString */
    @NotNull
    public final String __typename;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    @NotNull
    public final EnumC81292f2 socialType;

    /* renamed from: f, reason: from kotlin metadata and from toString */
    @NotNull
    public final String nonce;

    /* renamed from: g, reason: from kotlin metadata and from toString */
    @NotNull
    public final List<String> inputIds;

    /* renamed from: h, reason: from kotlin metadata and from toString */
    public final String accessibility;

    /* renamed from: i, reason: from kotlin metadata and from toString */
    @NotNull
    public final Analytics analytics;

    /* renamed from: j, reason: from kotlin metadata and from toString */
    @NotNull
    public final CancelAnalytics cancelAnalytics;

    /* renamed from: k, reason: from kotlin metadata and from toString */
    @NotNull
    public final SubmitAnalytics submitAnalytics;

    /* renamed from: l, reason: from kotlin metadata and from toString */
    @NotNull
    public final ClientFailureAnalytics clientFailureAnalytics;

    /* renamed from: m, reason: from kotlin metadata and from toString */
    @NotNull
    public final List<AtoAction> atoActions;

    /* renamed from: n, reason: from kotlin metadata and from toString */
    @NotNull
    public final String context;

    /* renamed from: o, reason: from kotlin metadata and from toString */
    @NotNull
    public final List<RequestInputPairList> requestInputPairList;

    /* renamed from: p, reason: from kotlin metadata and from toString */
    public final String retrieveAtoLayout;

    /* renamed from: q, reason: from kotlin metadata and from toString */
    public final List<ClickStreamAnalytic> clickStreamAnalytics;

    /* renamed from: r, reason: from kotlin metadata and from toString */
    public final PreAction preAction;

    /* renamed from: s, reason: from kotlin metadata and from toString */
    public final PopupShownAnalytics popupShownAnalytics;

    /* renamed from: t, reason: from kotlin metadata and from toString */
    public final EnumC81380x0 analyticsPayloadType;

    /* compiled from: IdentitySocialSubmitAction.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lo03/d5$a;", "", "", "__typename", "Lo03/q;", "clientSideAnalytics", "<init>", "(Ljava/lang/String;Lo03/q;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lo03/q;", "()Lo03/q;", "networking_release"}, m122961k = 1, m122962mv = {1, 9, 0}, m122964xi = 48)
    /* renamed from: o03.d5$a, reason: from toString */
    public static final /* data */ class Analytics {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final ClientSideAnalytics clientSideAnalytics;

        public Analytics(@NotNull String __typename, @NotNull ClientSideAnalytics clientSideAnalytics) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(clientSideAnalytics, "clientSideAnalytics");
            this.__typename = __typename;
            this.clientSideAnalytics = clientSideAnalytics;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final ClientSideAnalytics getClientSideAnalytics() {
            return this.clientSideAnalytics;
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
            if (!(other instanceof Analytics)) {
                return false;
            }
            Analytics analytics = (Analytics) other;
            return Intrinsics.m123810e(this.__typename, analytics.__typename) && Intrinsics.m123810e(this.clientSideAnalytics, analytics.clientSideAnalytics);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.clientSideAnalytics.hashCode();
        }

        @NotNull
        public String toString() {
            return "Analytics(__typename=" + this.__typename + ", clientSideAnalytics=" + this.clientSideAnalytics + ")";
        }
    }

    /* compiled from: IdentitySocialSubmitAction.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lo03/d5$b;", "", "", "__typename", "Lo03/d1;", "identityATOWidgetAction", "<init>", "(Ljava/lang/String;Lo03/d1;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lo03/d1;", "()Lo03/d1;", "networking_release"}, m122961k = 1, m122962mv = {1, 9, 0}, m122964xi = 48)
    /* renamed from: o03.d5$b, reason: from toString */
    public static final /* data */ class AtoAction {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final IdentityATOWidgetAction identityATOWidgetAction;

        public AtoAction(@NotNull String __typename, @NotNull IdentityATOWidgetAction identityATOWidgetAction) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(identityATOWidgetAction, "identityATOWidgetAction");
            this.__typename = __typename;
            this.identityATOWidgetAction = identityATOWidgetAction;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final IdentityATOWidgetAction getIdentityATOWidgetAction() {
            return this.identityATOWidgetAction;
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
            if (!(other instanceof AtoAction)) {
                return false;
            }
            AtoAction atoAction = (AtoAction) other;
            return Intrinsics.m123810e(this.__typename, atoAction.__typename) && Intrinsics.m123810e(this.identityATOWidgetAction, atoAction.identityATOWidgetAction);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.identityATOWidgetAction.hashCode();
        }

        @NotNull
        public String toString() {
            return "AtoAction(__typename=" + this.__typename + ", identityATOWidgetAction=" + this.identityATOWidgetAction + ")";
        }
    }

    /* compiled from: IdentitySocialSubmitAction.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lo03/d5$c;", "", "", "__typename", "Lo03/q;", "clientSideAnalytics", "<init>", "(Ljava/lang/String;Lo03/q;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lo03/q;", "()Lo03/q;", "networking_release"}, m122961k = 1, m122962mv = {1, 9, 0}, m122964xi = 48)
    /* renamed from: o03.d5$c, reason: from toString */
    public static final /* data */ class CancelAnalytics {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final ClientSideAnalytics clientSideAnalytics;

        public CancelAnalytics(@NotNull String __typename, @NotNull ClientSideAnalytics clientSideAnalytics) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(clientSideAnalytics, "clientSideAnalytics");
            this.__typename = __typename;
            this.clientSideAnalytics = clientSideAnalytics;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final ClientSideAnalytics getClientSideAnalytics() {
            return this.clientSideAnalytics;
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
            if (!(other instanceof CancelAnalytics)) {
                return false;
            }
            CancelAnalytics cancelAnalytics = (CancelAnalytics) other;
            return Intrinsics.m123810e(this.__typename, cancelAnalytics.__typename) && Intrinsics.m123810e(this.clientSideAnalytics, cancelAnalytics.clientSideAnalytics);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.clientSideAnalytics.hashCode();
        }

        @NotNull
        public String toString() {
            return "CancelAnalytics(__typename=" + this.__typename + ", clientSideAnalytics=" + this.clientSideAnalytics + ")";
        }
    }

    /* compiled from: IdentitySocialSubmitAction.kt */
    @Metadata(m122959d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u000e\b\u0086\b\u0018\u00002\u00020\u0001B-\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\t\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\f\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000f\u001a\u00020\u000eHÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u001a\u0010\u0013\u001a\u00020\u00122\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0013\u0010\u0014R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\rR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u0015\u0010\u001aR\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u0018\u0010\u001dR\u0019\u0010\t\u001a\u0004\u0018\u00010\b8\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u001e\u001a\u0004\b\u001b\u0010\u001f¨\u0006 "}, m122960d2 = {"Lo03/d5$d;", "", "", "__typename", "Lo03/f1;", "identityAnalyticsImpressionEvent", "Lo03/h1;", "identityAnalyticsInteractionEvent", "Lo03/j1;", "identityAnalyticsOutcomeEvent", "<init>", "(Ljava/lang/String;Lo03/f1;Lo03/h1;Lo03/j1;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "d", "b", "Lo03/f1;", "()Lo03/f1;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Lo03/h1;", "()Lo03/h1;", "Lo03/j1;", "()Lo03/j1;", "networking_release"}, m122961k = 1, m122962mv = {1, 9, 0}, m122964xi = 48)
    /* renamed from: o03.d5$d, reason: from toString */
    public static final /* data */ class ClickStreamAnalytic {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        public final IdentityAnalyticsImpressionEvent identityAnalyticsImpressionEvent;

        /* renamed from: c, reason: from kotlin metadata and from toString */
        public final IdentityAnalyticsInteractionEvent identityAnalyticsInteractionEvent;

        /* renamed from: d, reason: from kotlin metadata and from toString */
        public final IdentityAnalyticsOutcomeEvent identityAnalyticsOutcomeEvent;

        public ClickStreamAnalytic(@NotNull String __typename, IdentityAnalyticsImpressionEvent identityAnalyticsImpressionEvent, IdentityAnalyticsInteractionEvent identityAnalyticsInteractionEvent, IdentityAnalyticsOutcomeEvent identityAnalyticsOutcomeEvent) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            this.__typename = __typename;
            this.identityAnalyticsImpressionEvent = identityAnalyticsImpressionEvent;
            this.identityAnalyticsInteractionEvent = identityAnalyticsInteractionEvent;
            this.identityAnalyticsOutcomeEvent = identityAnalyticsOutcomeEvent;
        }

        /* renamed from: a, reason: from getter */
        public final IdentityAnalyticsImpressionEvent getIdentityAnalyticsImpressionEvent() {
            return this.identityAnalyticsImpressionEvent;
        }

        /* renamed from: b, reason: from getter */
        public final IdentityAnalyticsInteractionEvent getIdentityAnalyticsInteractionEvent() {
            return this.identityAnalyticsInteractionEvent;
        }

        /* renamed from: c, reason: from getter */
        public final IdentityAnalyticsOutcomeEvent getIdentityAnalyticsOutcomeEvent() {
            return this.identityAnalyticsOutcomeEvent;
        }

        @NotNull
        /* renamed from: d, reason: from getter */
        public final String get__typename() {
            return this.__typename;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof ClickStreamAnalytic)) {
                return false;
            }
            ClickStreamAnalytic clickStreamAnalytic = (ClickStreamAnalytic) other;
            return Intrinsics.m123810e(this.__typename, clickStreamAnalytic.__typename) && Intrinsics.m123810e(this.identityAnalyticsImpressionEvent, clickStreamAnalytic.identityAnalyticsImpressionEvent) && Intrinsics.m123810e(this.identityAnalyticsInteractionEvent, clickStreamAnalytic.identityAnalyticsInteractionEvent) && Intrinsics.m123810e(this.identityAnalyticsOutcomeEvent, clickStreamAnalytic.identityAnalyticsOutcomeEvent);
        }

        public int hashCode() {
            int iHashCode = this.__typename.hashCode() * 31;
            IdentityAnalyticsImpressionEvent identityAnalyticsImpressionEvent = this.identityAnalyticsImpressionEvent;
            int iHashCode2 = (iHashCode + (identityAnalyticsImpressionEvent == null ? 0 : identityAnalyticsImpressionEvent.hashCode())) * 31;
            IdentityAnalyticsInteractionEvent identityAnalyticsInteractionEvent = this.identityAnalyticsInteractionEvent;
            int iHashCode3 = (iHashCode2 + (identityAnalyticsInteractionEvent == null ? 0 : identityAnalyticsInteractionEvent.hashCode())) * 31;
            IdentityAnalyticsOutcomeEvent identityAnalyticsOutcomeEvent = this.identityAnalyticsOutcomeEvent;
            return iHashCode3 + (identityAnalyticsOutcomeEvent != null ? identityAnalyticsOutcomeEvent.hashCode() : 0);
        }

        @NotNull
        public String toString() {
            return "ClickStreamAnalytic(__typename=" + this.__typename + ", identityAnalyticsImpressionEvent=" + this.identityAnalyticsImpressionEvent + ", identityAnalyticsInteractionEvent=" + this.identityAnalyticsInteractionEvent + ", identityAnalyticsOutcomeEvent=" + this.identityAnalyticsOutcomeEvent + ")";
        }
    }

    /* compiled from: IdentitySocialSubmitAction.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lo03/d5$e;", "", "", "__typename", "Lo03/q;", "clientSideAnalytics", "<init>", "(Ljava/lang/String;Lo03/q;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lo03/q;", "()Lo03/q;", "networking_release"}, m122961k = 1, m122962mv = {1, 9, 0}, m122964xi = 48)
    /* renamed from: o03.d5$e, reason: from toString */
    public static final /* data */ class ClientFailureAnalytics {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final ClientSideAnalytics clientSideAnalytics;

        public ClientFailureAnalytics(@NotNull String __typename, @NotNull ClientSideAnalytics clientSideAnalytics) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(clientSideAnalytics, "clientSideAnalytics");
            this.__typename = __typename;
            this.clientSideAnalytics = clientSideAnalytics;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final ClientSideAnalytics getClientSideAnalytics() {
            return this.clientSideAnalytics;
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
            if (!(other instanceof ClientFailureAnalytics)) {
                return false;
            }
            ClientFailureAnalytics clientFailureAnalytics = (ClientFailureAnalytics) other;
            return Intrinsics.m123810e(this.__typename, clientFailureAnalytics.__typename) && Intrinsics.m123810e(this.clientSideAnalytics, clientFailureAnalytics.clientSideAnalytics);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.clientSideAnalytics.hashCode();
        }

        @NotNull
        public String toString() {
            return "ClientFailureAnalytics(__typename=" + this.__typename + ", clientSideAnalytics=" + this.clientSideAnalytics + ")";
        }
    }

    /* compiled from: IdentitySocialSubmitAction.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lo03/d5$f;", "", "", "__typename", "Lo03/q;", "clientSideAnalytics", "<init>", "(Ljava/lang/String;Lo03/q;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lo03/q;", "()Lo03/q;", "networking_release"}, m122961k = 1, m122962mv = {1, 9, 0}, m122964xi = 48)
    /* renamed from: o03.d5$f, reason: from toString */
    public static final /* data */ class PopupShownAnalytics {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final ClientSideAnalytics clientSideAnalytics;

        public PopupShownAnalytics(@NotNull String __typename, @NotNull ClientSideAnalytics clientSideAnalytics) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(clientSideAnalytics, "clientSideAnalytics");
            this.__typename = __typename;
            this.clientSideAnalytics = clientSideAnalytics;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final ClientSideAnalytics getClientSideAnalytics() {
            return this.clientSideAnalytics;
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
            if (!(other instanceof PopupShownAnalytics)) {
                return false;
            }
            PopupShownAnalytics popupShownAnalytics = (PopupShownAnalytics) other;
            return Intrinsics.m123810e(this.__typename, popupShownAnalytics.__typename) && Intrinsics.m123810e(this.clientSideAnalytics, popupShownAnalytics.clientSideAnalytics);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.clientSideAnalytics.hashCode();
        }

        @NotNull
        public String toString() {
            return "PopupShownAnalytics(__typename=" + this.__typename + ", clientSideAnalytics=" + this.clientSideAnalytics + ")";
        }
    }

    /* compiled from: IdentitySocialSubmitAction.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lo03/d5$g;", "", "", "__typename", "Lo03/z5;", "identitySubmitPreAction", "<init>", "(Ljava/lang/String;Lo03/z5;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lo03/z5;", "()Lo03/z5;", "networking_release"}, m122961k = 1, m122962mv = {1, 9, 0}, m122964xi = 48)
    /* renamed from: o03.d5$g, reason: from toString */
    public static final /* data */ class PreAction {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final IdentitySubmitPreAction identitySubmitPreAction;

        public PreAction(@NotNull String __typename, @NotNull IdentitySubmitPreAction identitySubmitPreAction) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(identitySubmitPreAction, "identitySubmitPreAction");
            this.__typename = __typename;
            this.identitySubmitPreAction = identitySubmitPreAction;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final IdentitySubmitPreAction getIdentitySubmitPreAction() {
            return this.identitySubmitPreAction;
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
            if (!(other instanceof PreAction)) {
                return false;
            }
            PreAction preAction = (PreAction) other;
            return Intrinsics.m123810e(this.__typename, preAction.__typename) && Intrinsics.m123810e(this.identitySubmitPreAction, preAction.identitySubmitPreAction);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.identitySubmitPreAction.hashCode();
        }

        @NotNull
        public String toString() {
            return "PreAction(__typename=" + this.__typename + ", identitySubmitPreAction=" + this.identitySubmitPreAction + ")";
        }
    }

    /* compiled from: IdentitySocialSubmitAction.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lo03/d5$h;", "", "", "__typename", "Lo03/x3;", "identityRequestInputPair", "<init>", "(Ljava/lang/String;Lo03/x3;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lo03/x3;", "()Lo03/x3;", "networking_release"}, m122961k = 1, m122962mv = {1, 9, 0}, m122964xi = 48)
    /* renamed from: o03.d5$h, reason: from toString */
    public static final /* data */ class RequestInputPairList {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final IdentityRequestInputPair identityRequestInputPair;

        public RequestInputPairList(@NotNull String __typename, @NotNull IdentityRequestInputPair identityRequestInputPair) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(identityRequestInputPair, "identityRequestInputPair");
            this.__typename = __typename;
            this.identityRequestInputPair = identityRequestInputPair;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final IdentityRequestInputPair getIdentityRequestInputPair() {
            return this.identityRequestInputPair;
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
            if (!(other instanceof RequestInputPairList)) {
                return false;
            }
            RequestInputPairList requestInputPairList = (RequestInputPairList) other;
            return Intrinsics.m123810e(this.__typename, requestInputPairList.__typename) && Intrinsics.m123810e(this.identityRequestInputPair, requestInputPairList.identityRequestInputPair);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.identityRequestInputPair.hashCode();
        }

        @NotNull
        public String toString() {
            return "RequestInputPairList(__typename=" + this.__typename + ", identityRequestInputPair=" + this.identityRequestInputPair + ")";
        }
    }

    /* compiled from: IdentitySocialSubmitAction.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lo03/d5$i;", "", "", "__typename", "Lo03/q;", "clientSideAnalytics", "<init>", "(Ljava/lang/String;Lo03/q;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lo03/q;", "()Lo03/q;", "networking_release"}, m122961k = 1, m122962mv = {1, 9, 0}, m122964xi = 48)
    /* renamed from: o03.d5$i, reason: from toString */
    public static final /* data */ class SubmitAnalytics {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final ClientSideAnalytics clientSideAnalytics;

        public SubmitAnalytics(@NotNull String __typename, @NotNull ClientSideAnalytics clientSideAnalytics) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(clientSideAnalytics, "clientSideAnalytics");
            this.__typename = __typename;
            this.clientSideAnalytics = clientSideAnalytics;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final ClientSideAnalytics getClientSideAnalytics() {
            return this.clientSideAnalytics;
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
            if (!(other instanceof SubmitAnalytics)) {
                return false;
            }
            SubmitAnalytics submitAnalytics = (SubmitAnalytics) other;
            return Intrinsics.m123810e(this.__typename, submitAnalytics.__typename) && Intrinsics.m123810e(this.clientSideAnalytics, submitAnalytics.clientSideAnalytics);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.clientSideAnalytics.hashCode();
        }

        @NotNull
        public String toString() {
            return "SubmitAnalytics(__typename=" + this.__typename + ", clientSideAnalytics=" + this.clientSideAnalytics + ")";
        }
    }

    public IdentitySocialSubmitAction(@NotNull String __typename, @NotNull EnumC81292f2 socialType, @NotNull String nonce, @NotNull List<String> inputIds, String str, @NotNull Analytics analytics, @NotNull CancelAnalytics cancelAnalytics, @NotNull SubmitAnalytics submitAnalytics, @NotNull ClientFailureAnalytics clientFailureAnalytics, @NotNull List<AtoAction> atoActions, @NotNull String context, @NotNull List<RequestInputPairList> requestInputPairList, String str2, List<ClickStreamAnalytic> list, PreAction preAction, PopupShownAnalytics popupShownAnalytics, EnumC81380x0 enumC81380x0) {
        Intrinsics.checkNotNullParameter(__typename, "__typename");
        Intrinsics.checkNotNullParameter(socialType, "socialType");
        Intrinsics.checkNotNullParameter(nonce, "nonce");
        Intrinsics.checkNotNullParameter(inputIds, "inputIds");
        Intrinsics.checkNotNullParameter(analytics, "analytics");
        Intrinsics.checkNotNullParameter(cancelAnalytics, "cancelAnalytics");
        Intrinsics.checkNotNullParameter(submitAnalytics, "submitAnalytics");
        Intrinsics.checkNotNullParameter(clientFailureAnalytics, "clientFailureAnalytics");
        Intrinsics.checkNotNullParameter(atoActions, "atoActions");
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(requestInputPairList, "requestInputPairList");
        this.__typename = __typename;
        this.socialType = socialType;
        this.nonce = nonce;
        this.inputIds = inputIds;
        this.accessibility = str;
        this.analytics = analytics;
        this.cancelAnalytics = cancelAnalytics;
        this.submitAnalytics = submitAnalytics;
        this.clientFailureAnalytics = clientFailureAnalytics;
        this.atoActions = atoActions;
        this.context = context;
        this.requestInputPairList = requestInputPairList;
        this.retrieveAtoLayout = str2;
        this.clickStreamAnalytics = list;
        this.preAction = preAction;
        this.popupShownAnalytics = popupShownAnalytics;
        this.analyticsPayloadType = enumC81380x0;
    }

    /* renamed from: a, reason: from getter */
    public final String getAccessibility() {
        return this.accessibility;
    }

    @NotNull
    /* renamed from: b, reason: from getter */
    public final Analytics getAnalytics() {
        return this.analytics;
    }

    /* renamed from: c, reason: from getter */
    public final EnumC81380x0 getAnalyticsPayloadType() {
        return this.analyticsPayloadType;
    }

    @NotNull
    /* renamed from: d */
    public final List<AtoAction> m176237d() {
        return this.atoActions;
    }

    @NotNull
    /* renamed from: e, reason: from getter */
    public final CancelAnalytics getCancelAnalytics() {
        return this.cancelAnalytics;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof IdentitySocialSubmitAction)) {
            return false;
        }
        IdentitySocialSubmitAction identitySocialSubmitAction = (IdentitySocialSubmitAction) other;
        return Intrinsics.m123810e(this.__typename, identitySocialSubmitAction.__typename) && this.socialType == identitySocialSubmitAction.socialType && Intrinsics.m123810e(this.nonce, identitySocialSubmitAction.nonce) && Intrinsics.m123810e(this.inputIds, identitySocialSubmitAction.inputIds) && Intrinsics.m123810e(this.accessibility, identitySocialSubmitAction.accessibility) && Intrinsics.m123810e(this.analytics, identitySocialSubmitAction.analytics) && Intrinsics.m123810e(this.cancelAnalytics, identitySocialSubmitAction.cancelAnalytics) && Intrinsics.m123810e(this.submitAnalytics, identitySocialSubmitAction.submitAnalytics) && Intrinsics.m123810e(this.clientFailureAnalytics, identitySocialSubmitAction.clientFailureAnalytics) && Intrinsics.m123810e(this.atoActions, identitySocialSubmitAction.atoActions) && Intrinsics.m123810e(this.context, identitySocialSubmitAction.context) && Intrinsics.m123810e(this.requestInputPairList, identitySocialSubmitAction.requestInputPairList) && Intrinsics.m123810e(this.retrieveAtoLayout, identitySocialSubmitAction.retrieveAtoLayout) && Intrinsics.m123810e(this.clickStreamAnalytics, identitySocialSubmitAction.clickStreamAnalytics) && Intrinsics.m123810e(this.preAction, identitySocialSubmitAction.preAction) && Intrinsics.m123810e(this.popupShownAnalytics, identitySocialSubmitAction.popupShownAnalytics) && this.analyticsPayloadType == identitySocialSubmitAction.analyticsPayloadType;
    }

    /* renamed from: f */
    public final List<ClickStreamAnalytic> m176239f() {
        return this.clickStreamAnalytics;
    }

    @NotNull
    /* renamed from: g, reason: from getter */
    public final ClientFailureAnalytics getClientFailureAnalytics() {
        return this.clientFailureAnalytics;
    }

    @NotNull
    /* renamed from: h, reason: from getter */
    public final String getContext() {
        return this.context;
    }

    public int hashCode() {
        int iHashCode = ((((((this.__typename.hashCode() * 31) + this.socialType.hashCode()) * 31) + this.nonce.hashCode()) * 31) + this.inputIds.hashCode()) * 31;
        String str = this.accessibility;
        int iHashCode2 = (((((((((((((((iHashCode + (str == null ? 0 : str.hashCode())) * 31) + this.analytics.hashCode()) * 31) + this.cancelAnalytics.hashCode()) * 31) + this.submitAnalytics.hashCode()) * 31) + this.clientFailureAnalytics.hashCode()) * 31) + this.atoActions.hashCode()) * 31) + this.context.hashCode()) * 31) + this.requestInputPairList.hashCode()) * 31;
        String str2 = this.retrieveAtoLayout;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        List<ClickStreamAnalytic> list = this.clickStreamAnalytics;
        int iHashCode4 = (iHashCode3 + (list == null ? 0 : list.hashCode())) * 31;
        PreAction preAction = this.preAction;
        int iHashCode5 = (iHashCode4 + (preAction == null ? 0 : preAction.hashCode())) * 31;
        PopupShownAnalytics popupShownAnalytics = this.popupShownAnalytics;
        int iHashCode6 = (iHashCode5 + (popupShownAnalytics == null ? 0 : popupShownAnalytics.hashCode())) * 31;
        EnumC81380x0 enumC81380x0 = this.analyticsPayloadType;
        return iHashCode6 + (enumC81380x0 != null ? enumC81380x0.hashCode() : 0);
    }

    @NotNull
    /* renamed from: i */
    public final List<String> m176242i() {
        return this.inputIds;
    }

    @NotNull
    /* renamed from: j, reason: from getter */
    public final String getNonce() {
        return this.nonce;
    }

    /* renamed from: k, reason: from getter */
    public final PopupShownAnalytics getPopupShownAnalytics() {
        return this.popupShownAnalytics;
    }

    /* renamed from: l, reason: from getter */
    public final PreAction getPreAction() {
        return this.preAction;
    }

    @NotNull
    /* renamed from: m */
    public final List<RequestInputPairList> m176246m() {
        return this.requestInputPairList;
    }

    /* renamed from: n, reason: from getter */
    public final String getRetrieveAtoLayout() {
        return this.retrieveAtoLayout;
    }

    @NotNull
    /* renamed from: o, reason: from getter */
    public final EnumC81292f2 getSocialType() {
        return this.socialType;
    }

    @NotNull
    /* renamed from: p, reason: from getter */
    public final SubmitAnalytics getSubmitAnalytics() {
        return this.submitAnalytics;
    }

    @NotNull
    /* renamed from: q, reason: from getter */
    public final String get__typename() {
        return this.__typename;
    }

    @NotNull
    public String toString() {
        return "IdentitySocialSubmitAction(__typename=" + this.__typename + ", socialType=" + this.socialType + ", nonce=" + this.nonce + ", inputIds=" + this.inputIds + ", accessibility=" + this.accessibility + ", analytics=" + this.analytics + ", cancelAnalytics=" + this.cancelAnalytics + ", submitAnalytics=" + this.submitAnalytics + ", clientFailureAnalytics=" + this.clientFailureAnalytics + ", atoActions=" + this.atoActions + ", context=" + this.context + ", requestInputPairList=" + this.requestInputPairList + ", retrieveAtoLayout=" + this.retrieveAtoLayout + ", clickStreamAnalytics=" + this.clickStreamAnalytics + ", preAction=" + this.preAction + ", popupShownAnalytics=" + this.popupShownAnalytics + ", analyticsPayloadType=" + this.analyticsPayloadType + ")";
    }
}
