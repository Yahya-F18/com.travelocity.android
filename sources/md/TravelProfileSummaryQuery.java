package md;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expedia.productdetails.navigation.ProductDetailsNavigationKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.GraphQLAction;
import com.expediagroup.p150ui.platform.mojo.protocol.model.IconElement;
import com.expediagroup.p150ui.platform.mojo.protocol.model.ImageElement;
import com.expediagroup.p150ui.platform.mojo.protocol.model.TextNodeElement;
import ge.EgdsBadge;
import java.io.IOException;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import ma.C46463b;
import ma.C46466c0;
import ma.C46499t;
import ma.InterfaceC46460a;
import ma.InterfaceC46510y0;
import md0.ContextInput;
import md0.EnumC46996bm;
import md0.EnumC51124vm;
import md0.uh1;
import md0.v33;
import md0.wh1;
import org.jetbrains.annotations.NotNull;
import p446nd.C53948c0;
import p446nd.C53964k0;
import p535qd.C62211e;
import qa.InterfaceC62145g;

/* compiled from: TravelProfileSummaryQuery.kt */
@Metadata(m122959d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u0011\b\u0087\b\u0018\u0000 &2\b\u0012\u0004\u0012\u00020\u00020\u0001:\u000b'()*+&#,-./B\u000f\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\n\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\n\u0010\tJ\u000f\u0010\u000b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\u000b\u0010\tJ'\u0010\u0013\u001a\u00020\u00122\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0011\u001a\u00020\u0010H\u0016¢\u0006\u0004\b\u0013\u0010\u0014J\u0015\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00020\u0015H\u0016¢\u0006\u0004\b\u0016\u0010\u0017J\u000f\u0010\u0019\u001a\u00020\u0018H\u0016¢\u0006\u0004\b\u0019\u0010\u001aJ\u0010\u0010\u001b\u001a\u00020\u0007HÖ\u0001¢\u0006\u0004\b\u001b\u0010\tJ\u0010\u0010\u001d\u001a\u00020\u001cHÖ\u0001¢\u0006\u0004\b\u001d\u0010\u001eJ\u001a\u0010!\u001a\u00020\u00102\b\u0010 \u001a\u0004\u0018\u00010\u001fHÖ\u0003¢\u0006\u0004\b!\u0010\"R\u0017\u0010\u0004\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\b#\u0010$\u001a\u0004\b#\u0010%¨\u00060"}, m122960d2 = {"Lmd/e;", "Lma/y0;", "Lmd/e$d;", "Lmd0/u40;", "context", "<init>", "(Lmd0/u40;)V", "", "id", "()Ljava/lang/String;", GraphQLAction.JSON_PROPERTY_DOCUMENT, "name", "Lqa/g;", "writer", "Lma/c0;", "customScalarAdapters", "", "withDefaultValues", "", "serializeVariables", "(Lqa/g;Lma/c0;Z)V", "Lma/a;", "adapter", "()Lma/a;", "Lma/t;", "rootField", "()Lma/t;", "toString", "", "hashCode", "()I", "", "other", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lmd0/u40;", "()Lmd0/u40;", "b", "d", "k", "j", "h", "i", "e", PhoneLaunchActivity.TAG, "g", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "connections_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: md.e, reason: from toString */
/* loaded from: classes12.dex */
public final /* data */ class TravelProfileSummaryQuery implements InterfaceC46510y0<Data> {

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    /* renamed from: c */
    public static final int f187512c = 8;

    /* renamed from: a, reason: from kotlin metadata and from toString */
    @NotNull
    public final ContextInput context;

    /* compiled from: TravelProfileSummaryQuery.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lmd/e$a;", "", "", "__typename", "Lmd/e$e;", "egdsAvatar", "<init>", "(Ljava/lang/String;Lmd/e$e;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lmd/e$e;", "()Lmd/e$e;", "connections_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: md.e$a, reason: from toString */
    public static final /* data */ class Avatar {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final EgdsAvatar egdsAvatar;

        public Avatar(@NotNull String __typename, @NotNull EgdsAvatar egdsAvatar) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(egdsAvatar, "egdsAvatar");
            this.__typename = __typename;
            this.egdsAvatar = egdsAvatar;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final EgdsAvatar getEgdsAvatar() {
            return this.egdsAvatar;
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
            if (!(other instanceof Avatar)) {
                return false;
            }
            Avatar avatar = (Avatar) other;
            return Intrinsics.m123810e(this.__typename, avatar.__typename) && Intrinsics.m123810e(this.egdsAvatar, avatar.egdsAvatar);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.egdsAvatar.hashCode();
        }

        @NotNull
        public String toString() {
            return "Avatar(__typename=" + this.__typename + ", egdsAvatar=" + this.egdsAvatar + ")";
        }
    }

    /* compiled from: TravelProfileSummaryQuery.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lmd/e$b;", "", "", "__typename", "Lge/s;", "egdsBadge", "<init>", "(Ljava/lang/String;Lge/s;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lge/s;", "()Lge/s;", "connections_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: md.e$b, reason: from toString */
    public static final /* data */ class Badge {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final EgdsBadge egdsBadge;

        public Badge(@NotNull String __typename, @NotNull EgdsBadge egdsBadge) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(egdsBadge, "egdsBadge");
            this.__typename = __typename;
            this.egdsBadge = egdsBadge;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final EgdsBadge getEgdsBadge() {
            return this.egdsBadge;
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
            if (!(other instanceof Badge)) {
                return false;
            }
            Badge badge = (Badge) other;
            return Intrinsics.m123810e(this.__typename, badge.__typename) && Intrinsics.m123810e(this.egdsBadge, badge.egdsBadge);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.egdsBadge.hashCode();
        }

        @NotNull
        public String toString() {
            return "Badge(__typename=" + this.__typename + ", egdsBadge=" + this.egdsBadge + ")";
        }
    }

    /* compiled from: TravelProfileSummaryQuery.kt */
    @Metadata(m122959d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0007\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0011\u0010\u0007\u001a\u00020\u00048F¢\u0006\u0006\u001a\u0004\b\u0005\u0010\u0006R\u0014\u0010\b\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\b\u0010\tR\u0014\u0010\n\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\n\u0010\t¨\u0006\u000b"}, m122960d2 = {"Lmd/e$c;", "", "<init>", "()V", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Ljava/lang/String;", "OPERATION_DOCUMENT", "OPERATION_ID", "Ljava/lang/String;", "OPERATION_NAME", "connections_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: md.e$c, reason: from kotlin metadata */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        /* renamed from: a */
        public final String m146971a() {
            return "query TravelProfileSummary($context: ContextInput!) { universalProfile(context: $context, universalProfileClientInfo: { channelType: ANDROID } ) { __typename travelerProfileSummary(universalProfileContext: {  } ) { __typename ... on UniversalProfileTravelerProfileSummaryComponent { __typename email title tierBadge { badge { __typename ...egdsBadge } } avatar { __typename egdsAvatar { __typename border icon { description id size theme token } image { __typename description url aspectRatio } size text } } } } } }  fragment icon on Icon { id description size token theme title spotLight }  fragment httpURI on HttpURI { value relativePath }  fragment mark on Mark { __typename description token url { __typename ...httpURI } markSize: size }  fragment clientSideImpressionEventAnalytics on ClientSideImpressionEventAnalytics { event referrerId linkName }  fragment egdsStandardBadge on EGDSStandardBadge { accessibility egdsElementId text theme size graphic { __typename ... on Icon { __typename ...icon } ... on Mark { __typename ...mark } } impressionAnalytics { __typename ...clientSideImpressionEventAnalytics } }  fragment egdsLoyaltyBadge on EGDSLoyaltyBadge { accessibility egdsElementId text theme size graphic { __typename ... on Icon { __typename ...icon } ... on Mark { __typename ...mark } } }  fragment egdsBadge on EGDSBadge { __typename ...egdsStandardBadge ...egdsLoyaltyBadge }";
        }

        public Companion() {
        }
    }

    /* compiled from: TravelProfileSummaryQuery.kt */
    @Metadata(m122959d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\fHÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014¨\u0006\u0015"}, m122960d2 = {"Lmd/e$d;", "Lma/y0$a;", "Lmd/e$k;", "universalProfile", "<init>", "(Lmd/e$k;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "d", "Lmd/e$k;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Lmd/e$k;", "connections_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: md.e$d, reason: from toString */
    public static final /* data */ class Data implements InterfaceC46510y0.a {

        /* renamed from: d, reason: from kotlin metadata and from toString */
        @NotNull
        public final UniversalProfile universalProfile;

        public Data(@NotNull UniversalProfile universalProfile) {
            Intrinsics.checkNotNullParameter(universalProfile, "universalProfile");
            this.universalProfile = universalProfile;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final UniversalProfile getUniversalProfile() {
            return this.universalProfile;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof Data) && Intrinsics.m123810e(this.universalProfile, ((Data) other).universalProfile);
        }

        public int hashCode() {
            return this.universalProfile.hashCode();
        }

        @NotNull
        public String toString() {
            return "Data(universalProfile=" + this.universalProfile + ")";
        }
    }

    /* compiled from: TravelProfileSummaryQuery.kt */
    @Metadata(m122959d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0015\b\u0087\b\u0018\u00002\u00020\u0001B?\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\t\u001a\u0004\u0018\u00010\b\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\n\u0012\b\u0010\f\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u000f\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u0010\u0010\u0012\u001a\u00020\u0011HÖ\u0001¢\u0006\u0004\b\u0012\u0010\u0013J\u001a\u0010\u0015\u001a\u00020\u00042\b\u0010\u0014\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0015\u0010\u0016R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0019\u0010\u0010R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u0017\u0010\u001cR\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\u001d\u0010\u001e\u001a\u0004\b\u001a\u0010\u001fR\u0019\u0010\t\u001a\u0004\u0018\u00010\b8\u0006¢\u0006\f\n\u0004\b \u0010!\u001a\u0004\b\u001d\u0010\"R\u0019\u0010\u000b\u001a\u0004\u0018\u00010\n8\u0006¢\u0006\f\n\u0004\b#\u0010$\u001a\u0004\b \u0010%R\u0019\u0010\f\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u0018\u001a\u0004\b#\u0010\u0010¨\u0006&"}, m122960d2 = {"Lmd/e$e;", "", "", "__typename", "", "border", "Lmd/e$f;", IconElement.JSON_PROPERTY_ICON, "Lmd/e$g;", ProductDetailsNavigationKt.PRODUCT_DETAILS_IMAGE_ARG, "Lmd0/vm;", "size", TextNodeElement.JSON_PROPERTY_TEXT, "<init>", "(Ljava/lang/String;ZLmd/e$f;Lmd/e$g;Lmd0/vm;Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", PhoneLaunchActivity.TAG, "b", "Z", "()Z", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Lmd/e$f;", "()Lmd/e$f;", "d", "Lmd/e$g;", "()Lmd/e$g;", "e", "Lmd0/vm;", "()Lmd0/vm;", "connections_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: md.e$e, reason: from toString */
    public static final /* data */ class EgdsAvatar {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        public final boolean border;

        /* renamed from: c, reason: from kotlin metadata and from toString */
        public final Icon icon;

        /* renamed from: d, reason: from kotlin metadata and from toString */
        public final Image image;

        /* renamed from: e, reason: from kotlin metadata and from toString */
        public final EnumC51124vm size;

        /* renamed from: f, reason: from kotlin metadata and from toString */
        public final String text;

        public EgdsAvatar(@NotNull String __typename, boolean z14, Icon icon, Image image, EnumC51124vm enumC51124vm, String str) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            this.__typename = __typename;
            this.border = z14;
            this.icon = icon;
            this.image = image;
            this.size = enumC51124vm;
            this.text = str;
        }

        /* renamed from: a, reason: from getter */
        public final boolean getBorder() {
            return this.border;
        }

        /* renamed from: b, reason: from getter */
        public final Icon getIcon() {
            return this.icon;
        }

        /* renamed from: c, reason: from getter */
        public final Image getImage() {
            return this.image;
        }

        /* renamed from: d, reason: from getter */
        public final EnumC51124vm getSize() {
            return this.size;
        }

        /* renamed from: e, reason: from getter */
        public final String getText() {
            return this.text;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof EgdsAvatar)) {
                return false;
            }
            EgdsAvatar egdsAvatar = (EgdsAvatar) other;
            return Intrinsics.m123810e(this.__typename, egdsAvatar.__typename) && this.border == egdsAvatar.border && Intrinsics.m123810e(this.icon, egdsAvatar.icon) && Intrinsics.m123810e(this.image, egdsAvatar.image) && this.size == egdsAvatar.size && Intrinsics.m123810e(this.text, egdsAvatar.text);
        }

        @NotNull
        /* renamed from: f, reason: from getter */
        public final String get__typename() {
            return this.__typename;
        }

        public int hashCode() {
            int iHashCode = ((this.__typename.hashCode() * 31) + Boolean.hashCode(this.border)) * 31;
            Icon icon = this.icon;
            int iHashCode2 = (iHashCode + (icon == null ? 0 : icon.hashCode())) * 31;
            Image image = this.image;
            int iHashCode3 = (iHashCode2 + (image == null ? 0 : image.hashCode())) * 31;
            EnumC51124vm enumC51124vm = this.size;
            int iHashCode4 = (iHashCode3 + (enumC51124vm == null ? 0 : enumC51124vm.hashCode())) * 31;
            String str = this.text;
            return iHashCode4 + (str != null ? str.hashCode() : 0);
        }

        @NotNull
        public String toString() {
            return "EgdsAvatar(__typename=" + this.__typename + ", border=" + this.border + ", icon=" + this.icon + ", image=" + this.image + ", size=" + this.size + ", text=" + this.text + ")";
        }
    }

    /* compiled from: TravelProfileSummaryQuery.kt */
    @Metadata(m122959d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\r\b\u0087\b\u0018\u00002\u00020\u0001B3\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0007\u0012\u0006\u0010\t\u001a\u00020\u0002¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\f\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000f\u001a\u00020\u000eHÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u001a\u0010\u0013\u001a\u00020\u00122\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0013\u0010\u0014R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0015\u0010\rR\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0016\u001a\u0004\b\u0017\u0010\rR\u0019\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u0018\u0010\u001aR\u0019\u0010\b\u001a\u0004\u0018\u00010\u00078\u0006¢\u0006\f\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u001b\u0010\u001dR\u0017\u0010\t\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001e\u0010\u0016\u001a\u0004\b\u001e\u0010\r¨\u0006\u001f"}, m122960d2 = {"Lmd/e$f;", "", "", "description", "id", "Lmd0/uh1;", "size", "Lmd0/wh1;", "theme", "token", "<init>", "(Ljava/lang/String;Ljava/lang/String;Lmd0/uh1;Lmd0/wh1;Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Lmd0/uh1;", "()Lmd0/uh1;", "d", "Lmd0/wh1;", "()Lmd0/wh1;", "e", "connections_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: md.e$f, reason: from toString */
    public static final /* data */ class Icon {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String description;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final String id;

        /* renamed from: c, reason: from kotlin metadata and from toString */
        public final uh1 size;

        /* renamed from: d, reason: from kotlin metadata and from toString */
        public final wh1 theme;

        /* renamed from: e, reason: from kotlin metadata and from toString */
        @NotNull
        public final String token;

        public Icon(@NotNull String description, @NotNull String id4, uh1 uh1Var, wh1 wh1Var, @NotNull String token) {
            Intrinsics.checkNotNullParameter(description, "description");
            Intrinsics.checkNotNullParameter(id4, "id");
            Intrinsics.checkNotNullParameter(token, "token");
            this.description = description;
            this.id = id4;
            this.size = uh1Var;
            this.theme = wh1Var;
            this.token = token;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final String getDescription() {
            return this.description;
        }

        @NotNull
        /* renamed from: b, reason: from getter */
        public final String getId() {
            return this.id;
        }

        /* renamed from: c, reason: from getter */
        public final uh1 getSize() {
            return this.size;
        }

        /* renamed from: d, reason: from getter */
        public final wh1 getTheme() {
            return this.theme;
        }

        @NotNull
        /* renamed from: e, reason: from getter */
        public final String getToken() {
            return this.token;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Icon)) {
                return false;
            }
            Icon icon = (Icon) other;
            return Intrinsics.m123810e(this.description, icon.description) && Intrinsics.m123810e(this.id, icon.id) && this.size == icon.size && this.theme == icon.theme && Intrinsics.m123810e(this.token, icon.token);
        }

        public int hashCode() {
            int iHashCode = ((this.description.hashCode() * 31) + this.id.hashCode()) * 31;
            uh1 uh1Var = this.size;
            int iHashCode2 = (iHashCode + (uh1Var == null ? 0 : uh1Var.hashCode())) * 31;
            wh1 wh1Var = this.theme;
            return ((iHashCode2 + (wh1Var != null ? wh1Var.hashCode() : 0)) * 31) + this.token.hashCode();
        }

        @NotNull
        public String toString() {
            return "Icon(description=" + this.description + ", id=" + this.id + ", size=" + this.size + ", theme=" + this.theme + ", token=" + this.token + ")";
        }
    }

    /* compiled from: TravelProfileSummaryQuery.kt */
    @Metadata(m122959d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\n\b\u0087\b\u0018\u00002\u00020\u0001B)\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\r\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u001a\u0010\u0011\u001a\u00020\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u000bR\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0014\u001a\u0004\b\u0016\u0010\u000bR\u0017\u0010\u0005\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0014\u001a\u0004\b\u0017\u0010\u000bR\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0018\u001a\u0004\b\u0013\u0010\u0019¨\u0006\u001a"}, m122960d2 = {"Lmd/e$g;", "", "", "__typename", "description", "url", "Lmd0/bm;", ImageElement.JSON_PROPERTY_ASPECT_RATIO, "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lmd0/bm;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "d", "b", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Lmd0/bm;", "()Lmd0/bm;", "connections_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: md.e$g, reason: from toString */
    public static final /* data */ class Image {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final String description;

        /* renamed from: c, reason: from kotlin metadata and from toString */
        @NotNull
        public final String url;

        /* renamed from: d, reason: from kotlin metadata and from toString */
        public final EnumC46996bm aspectRatio;

        public Image(@NotNull String __typename, @NotNull String description, @NotNull String url, EnumC46996bm enumC46996bm) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(description, "description");
            Intrinsics.checkNotNullParameter(url, "url");
            this.__typename = __typename;
            this.description = description;
            this.url = url;
            this.aspectRatio = enumC46996bm;
        }

        /* renamed from: a, reason: from getter */
        public final EnumC46996bm getAspectRatio() {
            return this.aspectRatio;
        }

        @NotNull
        /* renamed from: b, reason: from getter */
        public final String getDescription() {
            return this.description;
        }

        @NotNull
        /* renamed from: c, reason: from getter */
        public final String getUrl() {
            return this.url;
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
            if (!(other instanceof Image)) {
                return false;
            }
            Image image = (Image) other;
            return Intrinsics.m123810e(this.__typename, image.__typename) && Intrinsics.m123810e(this.description, image.description) && Intrinsics.m123810e(this.url, image.url) && this.aspectRatio == image.aspectRatio;
        }

        public int hashCode() {
            int iHashCode = ((((this.__typename.hashCode() * 31) + this.description.hashCode()) * 31) + this.url.hashCode()) * 31;
            EnumC46996bm enumC46996bm = this.aspectRatio;
            return iHashCode + (enumC46996bm == null ? 0 : enumC46996bm.hashCode());
        }

        @NotNull
        public String toString() {
            return "Image(__typename=" + this.__typename + ", description=" + this.description + ", url=" + this.url + ", aspectRatio=" + this.aspectRatio + ")";
        }
    }

    /* compiled from: TravelProfileSummaryQuery.kt */
    @Metadata(m122959d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\r\b\u0087\b\u0018\u00002\u00020\u0001B7\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\t\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\f\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000f\u001a\u00020\u000eHÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u001a\u0010\u0013\u001a\u00020\u00122\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0013\u0010\u0014R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\rR\u0019\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0016\u001a\u0004\b\u0018\u0010\rR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u0016\u001a\u0004\b\u001a\u0010\rR\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u0019\u0010\u001cR\u0019\u0010\t\u001a\u0004\u0018\u00010\b8\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u001d\u001a\u0004\b\u0015\u0010\u001e¨\u0006\u001f"}, m122960d2 = {"Lmd/e$h;", "", "", "__typename", "email", "title", "Lmd/e$i;", "tierBadge", "Lmd/e$a;", "avatar", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lmd/e$i;Lmd/e$a;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "e", "b", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "d", "Lmd/e$i;", "()Lmd/e$i;", "Lmd/e$a;", "()Lmd/e$a;", "connections_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: md.e$h, reason: from toString */
    public static final /* data */ class OnUniversalProfileTravelerProfileSummaryComponent {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        public final String email;

        /* renamed from: c, reason: from kotlin metadata and from toString */
        public final String title;

        /* renamed from: d, reason: from kotlin metadata and from toString */
        public final TierBadge tierBadge;

        /* renamed from: e, reason: from kotlin metadata and from toString */
        public final Avatar avatar;

        public OnUniversalProfileTravelerProfileSummaryComponent(@NotNull String __typename, String str, String str2, TierBadge tierBadge, Avatar avatar) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            this.__typename = __typename;
            this.email = str;
            this.title = str2;
            this.tierBadge = tierBadge;
            this.avatar = avatar;
        }

        /* renamed from: a, reason: from getter */
        public final Avatar getAvatar() {
            return this.avatar;
        }

        /* renamed from: b, reason: from getter */
        public final String getEmail() {
            return this.email;
        }

        /* renamed from: c, reason: from getter */
        public final TierBadge getTierBadge() {
            return this.tierBadge;
        }

        /* renamed from: d, reason: from getter */
        public final String getTitle() {
            return this.title;
        }

        @NotNull
        /* renamed from: e, reason: from getter */
        public final String get__typename() {
            return this.__typename;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof OnUniversalProfileTravelerProfileSummaryComponent)) {
                return false;
            }
            OnUniversalProfileTravelerProfileSummaryComponent onUniversalProfileTravelerProfileSummaryComponent = (OnUniversalProfileTravelerProfileSummaryComponent) other;
            return Intrinsics.m123810e(this.__typename, onUniversalProfileTravelerProfileSummaryComponent.__typename) && Intrinsics.m123810e(this.email, onUniversalProfileTravelerProfileSummaryComponent.email) && Intrinsics.m123810e(this.title, onUniversalProfileTravelerProfileSummaryComponent.title) && Intrinsics.m123810e(this.tierBadge, onUniversalProfileTravelerProfileSummaryComponent.tierBadge) && Intrinsics.m123810e(this.avatar, onUniversalProfileTravelerProfileSummaryComponent.avatar);
        }

        public int hashCode() {
            int iHashCode = this.__typename.hashCode() * 31;
            String str = this.email;
            int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
            String str2 = this.title;
            int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
            TierBadge tierBadge = this.tierBadge;
            int iHashCode4 = (iHashCode3 + (tierBadge == null ? 0 : tierBadge.hashCode())) * 31;
            Avatar avatar = this.avatar;
            return iHashCode4 + (avatar != null ? avatar.hashCode() : 0);
        }

        @NotNull
        public String toString() {
            return "OnUniversalProfileTravelerProfileSummaryComponent(__typename=" + this.__typename + ", email=" + this.email + ", title=" + this.title + ", tierBadge=" + this.tierBadge + ", avatar=" + this.avatar + ")";
        }
    }

    /* compiled from: TravelProfileSummaryQuery.kt */
    @Metadata(m122959d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000e\u001a\u00020\r2\b\u0010\f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000e\u0010\u000fR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0010\u0010\u0012¨\u0006\u0013"}, m122960d2 = {"Lmd/e$i;", "", "Lmd/e$b;", "badge", "<init>", "(Lmd/e$b;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lmd/e$b;", "()Lmd/e$b;", "connections_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: md.e$i, reason: from toString */
    public static final /* data */ class TierBadge {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final Badge badge;

        public TierBadge(@NotNull Badge badge) {
            Intrinsics.checkNotNullParameter(badge, "badge");
            this.badge = badge;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final Badge getBadge() {
            return this.badge;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof TierBadge) && Intrinsics.m123810e(this.badge, ((TierBadge) other).badge);
        }

        public int hashCode() {
            return this.badge.hashCode();
        }

        @NotNull
        public String toString() {
            return "TierBadge(badge=" + this.badge + ")";
        }
    }

    /* compiled from: TravelProfileSummaryQuery.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lmd/e$j;", "", "", "__typename", "Lmd/e$h;", "onUniversalProfileTravelerProfileSummaryComponent", "<init>", "(Ljava/lang/String;Lmd/e$h;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lmd/e$h;", "()Lmd/e$h;", "connections_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: md.e$j, reason: from toString */
    public static final /* data */ class TravelerProfileSummary {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        public final OnUniversalProfileTravelerProfileSummaryComponent onUniversalProfileTravelerProfileSummaryComponent;

        public TravelerProfileSummary(@NotNull String __typename, OnUniversalProfileTravelerProfileSummaryComponent onUniversalProfileTravelerProfileSummaryComponent) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            this.__typename = __typename;
            this.onUniversalProfileTravelerProfileSummaryComponent = onUniversalProfileTravelerProfileSummaryComponent;
        }

        /* renamed from: a, reason: from getter */
        public final OnUniversalProfileTravelerProfileSummaryComponent getOnUniversalProfileTravelerProfileSummaryComponent() {
            return this.onUniversalProfileTravelerProfileSummaryComponent;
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
            if (!(other instanceof TravelerProfileSummary)) {
                return false;
            }
            TravelerProfileSummary travelerProfileSummary = (TravelerProfileSummary) other;
            return Intrinsics.m123810e(this.__typename, travelerProfileSummary.__typename) && Intrinsics.m123810e(this.onUniversalProfileTravelerProfileSummaryComponent, travelerProfileSummary.onUniversalProfileTravelerProfileSummaryComponent);
        }

        public int hashCode() {
            int iHashCode = this.__typename.hashCode() * 31;
            OnUniversalProfileTravelerProfileSummaryComponent onUniversalProfileTravelerProfileSummaryComponent = this.onUniversalProfileTravelerProfileSummaryComponent;
            return iHashCode + (onUniversalProfileTravelerProfileSummaryComponent == null ? 0 : onUniversalProfileTravelerProfileSummaryComponent.hashCode());
        }

        @NotNull
        public String toString() {
            return "TravelerProfileSummary(__typename=" + this.__typename + ", onUniversalProfileTravelerProfileSummaryComponent=" + this.onUniversalProfileTravelerProfileSummaryComponent + ")";
        }
    }

    /* compiled from: TravelProfileSummaryQuery.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lmd/e$k;", "", "", "__typename", "Lmd/e$j;", "travelerProfileSummary", "<init>", "(Ljava/lang/String;Lmd/e$j;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lmd/e$j;", "()Lmd/e$j;", "connections_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: md.e$k, reason: from toString */
    public static final /* data */ class UniversalProfile {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        public final TravelerProfileSummary travelerProfileSummary;

        public UniversalProfile(@NotNull String __typename, TravelerProfileSummary travelerProfileSummary) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            this.__typename = __typename;
            this.travelerProfileSummary = travelerProfileSummary;
        }

        /* renamed from: a, reason: from getter */
        public final TravelerProfileSummary getTravelerProfileSummary() {
            return this.travelerProfileSummary;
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
            if (!(other instanceof UniversalProfile)) {
                return false;
            }
            UniversalProfile universalProfile = (UniversalProfile) other;
            return Intrinsics.m123810e(this.__typename, universalProfile.__typename) && Intrinsics.m123810e(this.travelerProfileSummary, universalProfile.travelerProfileSummary);
        }

        public int hashCode() {
            int iHashCode = this.__typename.hashCode() * 31;
            TravelerProfileSummary travelerProfileSummary = this.travelerProfileSummary;
            return iHashCode + (travelerProfileSummary == null ? 0 : travelerProfileSummary.hashCode());
        }

        @NotNull
        public String toString() {
            return "UniversalProfile(__typename=" + this.__typename + ", travelerProfileSummary=" + this.travelerProfileSummary + ")";
        }
    }

    public TravelProfileSummaryQuery(@NotNull ContextInput context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.context = context;
    }

    @NotNull
    /* renamed from: a, reason: from getter */
    public final ContextInput getContext() {
        return this.context;
    }

    @Override // ma.InterfaceC46478i0
    @NotNull
    public InterfaceC46460a<Data> adapter() {
        return C46463b.m146340d(C53948c0.f216280a, false, 1, null);
    }

    @Override // ma.InterfaceC46502u0
    @NotNull
    /* renamed from: document */
    public String getDocument() {
        return INSTANCE.m146971a();
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        return (other instanceof TravelProfileSummaryQuery) && Intrinsics.m123810e(this.context, ((TravelProfileSummaryQuery) other).context);
    }

    public int hashCode() {
        return this.context.hashCode();
    }

    @Override // ma.InterfaceC46502u0
    @NotNull
    /* renamed from: id */
    public String mo306id() {
        return "0fd53048c59f91753773e4518d9143c8a44b3d4bcb49eaf7ed2f6417ca7e0331";
    }

    @Override // ma.InterfaceC46502u0
    @NotNull
    public String name() {
        return "TravelProfileSummary";
    }

    @Override // ma.InterfaceC46478i0
    @NotNull
    public C46499t rootField() {
        return new C46499t.a("data", v33.INSTANCE.m160619a()).m146486e(C62211e.f247653a.m193808a()).m146484c();
    }

    @Override // ma.InterfaceC46478i0
    public void serializeVariables(@NotNull InterfaceC62145g writer, @NotNull C46466c0 customScalarAdapters, boolean withDefaultValues) throws IOException {
        Intrinsics.checkNotNullParameter(writer, "writer");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        C53964k0.f216328a.m169021a(writer, this, customScalarAdapters, withDefaultValues);
    }

    @NotNull
    public String toString() {
        return "TravelProfileSummaryQuery(context=" + this.context + ")";
    }
}
