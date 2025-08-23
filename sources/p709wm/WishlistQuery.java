package p709wm;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.GraphQLAction;
import kn.C40899p;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import ma.AbstractC46506w0;
import ma.C46463b;
import ma.C46466c0;
import ma.C46499t;
import ma.InterfaceC46460a;
import ma.InterfaceC46510y0;
import md0.ContextInput;
import md0.l45;
import md0.v33;
import org.jetbrains.annotations.NotNull;
import p183dn.DestinationWishListResponse;
import p745xm.C83265f5;
import p745xm.C83279h5;
import qa.InterfaceC62145g;

/* compiled from: WishlistQuery.kt */
@Metadata(m122959d1 = {"\u0000`\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u000b\b\u0086\b\u0018\u0000 ,2\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0003),&B!\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0010\b\u0002\u0010\u0007\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00060\u0005¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\r\u001a\u00020\nH\u0016¢\u0006\u0004\b\r\u0010\fJ\u000f\u0010\u000e\u001a\u00020\nH\u0016¢\u0006\u0004\b\u000e\u0010\fJ'\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0014\u001a\u00020\u0013H\u0016¢\u0006\u0004\b\u0016\u0010\u0017J\u0015\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u00020\u0018H\u0016¢\u0006\u0004\b\u0019\u0010\u001aJ\u000f\u0010\u001c\u001a\u00020\u001bH\u0016¢\u0006\u0004\b\u001c\u0010\u001dJ\u0010\u0010\u001e\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u001e\u0010\fJ\u0010\u0010 \u001a\u00020\u001fHÖ\u0001¢\u0006\u0004\b \u0010!J\u001a\u0010$\u001a\u00020\u00132\b\u0010#\u001a\u0004\u0018\u00010\"HÖ\u0003¢\u0006\u0004\b$\u0010%R\u0017\u0010\u0004\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\b&\u0010'\u001a\u0004\b&\u0010(R\u001f\u0010\u0007\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00060\u00058\u0006¢\u0006\f\n\u0004\b)\u0010*\u001a\u0004\b)\u0010+¨\u0006-"}, m122960d2 = {"Lwm/p;", "Lma/y0;", "Lwm/p$b;", "Lmd0/u40;", "context", "Lma/w0;", "Lmd0/l45;", "wishlistPageType", "<init>", "(Lmd0/u40;Lma/w0;)V", "", "id", "()Ljava/lang/String;", GraphQLAction.JSON_PROPERTY_DOCUMENT, "name", "Lqa/g;", "writer", "Lma/c0;", "customScalarAdapters", "", "withDefaultValues", "", "serializeVariables", "(Lqa/g;Lma/c0;Z)V", "Lma/a;", "adapter", "()Lma/a;", "Lma/t;", "rootField", "()Lma/t;", "toString", "", "hashCode", "()I", "", "other", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lmd0/u40;", "()Lmd0/u40;", "b", "Lma/w0;", "()Lma/w0;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: wm.p, reason: from toString */
/* loaded from: classes14.dex */
public final /* data */ class WishlistQuery implements InterfaceC46510y0<Data> {

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    /* renamed from: a, reason: from kotlin metadata and from toString */
    @NotNull
    public final ContextInput context;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    @NotNull
    public final AbstractC46506w0<l45> wishlistPageType;

    /* compiled from: WishlistQuery.kt */
    @Metadata(m122959d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0007\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0011\u0010\u0007\u001a\u00020\u00048F¢\u0006\u0006\u001a\u0004\b\u0005\u0010\u0006R\u0014\u0010\b\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\b\u0010\tR\u0014\u0010\n\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\n\u0010\t¨\u0006\u000b"}, m122960d2 = {"Lwm/p$a;", "", "<init>", "()V", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Ljava/lang/String;", "OPERATION_DOCUMENT", "OPERATION_ID", "Ljava/lang/String;", "OPERATION_NAME", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: wm.p$a, reason: from kotlin metadata */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        /* renamed from: a */
        public final String m252828a() {
            return "query Wishlist($context: ContextInput!, $wishlistPageType: WishlistPageType) { destinationWishlist(context: $context, wishlistPageType: $wishlistPageType) { __typename ...destinationWishListResponse } }  fragment clientSideAnalytics on ClientSideAnalytics { linkName referrerId eventType }  fragment httpURI on HttpURI { value relativePath }  fragment geoURI on GeoURI { latitude longitude uncertainty }  fragment mailToURI on MailToURI { emailAddress }  fragment telURI on TelURI { phoneNumber }  fragment uri on URI { __typename value ...httpURI ...geoURI ...mailToURI ...telURI }  fragment uiLinkAction on UILinkAction { accessibility resource { __typename ...uri } target analytics { __typename ...clientSideAnalytics } }  fragment headingFragment on WishlistHeading { __typename ... on InfoWishlistHeading { accessibility title subtitle button { __typename accessibility analytics { __typename ...clientSideAnalytics } ... on UIPrimaryButton { primary } action { __typename ...uiLinkAction } } badge { __typename accessibility ... on EGDSStandardBadge { text } } } ... on PersonalWishlistHeading { title subtitle accessibility link { text action { accessibility analytics { __typename ...clientSideAnalytics } resource { __typename ... on HttpURI { value } } } } } }  fragment mediaFragment on DestinationRecommendationCardMedia { __typename ... on DestinationRecommendationCardImage { image { url } } }  fragment icon on Icon { id description size token theme title spotLight }  fragment destinationMenuItemFragment on UserActionMenuItem { analytics { __typename ...clientSideAnalytics } icon { __typename ...icon } title }  fragment destinationUserActionFragment on DestinationCardUserActionItem { menuItem { __typename ...destinationMenuItemFragment } }  fragment destinationCardUserActionFragment on DestinationCardUserAction { analytics { __typename ...clientSideAnalytics } icon { __typename ...icon } userActionItems { __typename ...destinationUserActionFragment } }  fragment cardFragment on DestinationRecommendationCard { analytics { __typename ...clientSideAnalytics } heading { title subTitle superTitle } media { __typename ...mediaFragment } action { resource { value } analytics { __typename ...clientSideAnalytics } } userAction { __typename ...destinationCardUserActionFragment } }  fragment contentFragment on WishlistContent { __typename ... on Image { description url } ... on DestinationWishlistContent { seeAllButton { __typename ... on UIPrimaryButton { primary accessibility analytics { __typename ...clientSideAnalytics } action { __typename ...uiLinkAction } } } cards { __typename ...cardFragment } } }  fragment destinationWishListResponse on DestinationWishlist { analytics { __typename ...clientSideAnalytics } heading { __typename ...headingFragment } content { __typename ...contentFragment } }";
        }

        public Companion() {
        }
    }

    /* compiled from: WishlistQuery.kt */
    @Metadata(m122959d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\fHÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014¨\u0006\u0015"}, m122960d2 = {"Lwm/p$b;", "Lma/y0$a;", "Lwm/p$c;", "destinationWishlist", "<init>", "(Lwm/p$c;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "d", "Lwm/p$c;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Lwm/p$c;", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: wm.p$b, reason: from toString */
    public static final /* data */ class Data implements InterfaceC46510y0.a {

        /* renamed from: d, reason: from kotlin metadata and from toString */
        @NotNull
        public final DestinationWishlist destinationWishlist;

        public Data(@NotNull DestinationWishlist destinationWishlist) {
            Intrinsics.checkNotNullParameter(destinationWishlist, "destinationWishlist");
            this.destinationWishlist = destinationWishlist;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final DestinationWishlist getDestinationWishlist() {
            return this.destinationWishlist;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof Data) && Intrinsics.m123810e(this.destinationWishlist, ((Data) other).destinationWishlist);
        }

        public int hashCode() {
            return this.destinationWishlist.hashCode();
        }

        @NotNull
        public String toString() {
            return "Data(destinationWishlist=" + this.destinationWishlist + ")";
        }
    }

    /* compiled from: WishlistQuery.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lwm/p$c;", "", "", "__typename", "Ldn/v4;", "destinationWishListResponse", "<init>", "(Ljava/lang/String;Ldn/v4;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Ldn/v4;", "()Ldn/v4;", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: wm.p$c, reason: from toString */
    public static final /* data */ class DestinationWishlist {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final DestinationWishListResponse destinationWishListResponse;

        public DestinationWishlist(@NotNull String __typename, @NotNull DestinationWishListResponse destinationWishListResponse) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(destinationWishListResponse, "destinationWishListResponse");
            this.__typename = __typename;
            this.destinationWishListResponse = destinationWishListResponse;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final DestinationWishListResponse getDestinationWishListResponse() {
            return this.destinationWishListResponse;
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
            if (!(other instanceof DestinationWishlist)) {
                return false;
            }
            DestinationWishlist destinationWishlist = (DestinationWishlist) other;
            return Intrinsics.m123810e(this.__typename, destinationWishlist.__typename) && Intrinsics.m123810e(this.destinationWishListResponse, destinationWishlist.destinationWishListResponse);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.destinationWishListResponse.hashCode();
        }

        @NotNull
        public String toString() {
            return "DestinationWishlist(__typename=" + this.__typename + ", destinationWishListResponse=" + this.destinationWishListResponse + ")";
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public WishlistQuery(@NotNull ContextInput context, @NotNull AbstractC46506w0<? extends l45> wishlistPageType) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(wishlistPageType, "wishlistPageType");
        this.context = context;
        this.wishlistPageType = wishlistPageType;
    }

    @NotNull
    /* renamed from: a, reason: from getter */
    public final ContextInput getContext() {
        return this.context;
    }

    @Override // ma.InterfaceC46478i0
    @NotNull
    public InterfaceC46460a<Data> adapter() {
        return C46463b.m146340d(C83265f5.f343550a, false, 1, null);
    }

    @NotNull
    /* renamed from: b */
    public final AbstractC46506w0<l45> m252827b() {
        return this.wishlistPageType;
    }

    @Override // ma.InterfaceC46502u0
    @NotNull
    /* renamed from: document */
    public String getDocument() {
        return INSTANCE.m252828a();
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof WishlistQuery)) {
            return false;
        }
        WishlistQuery wishlistQuery = (WishlistQuery) other;
        return Intrinsics.m123810e(this.context, wishlistQuery.context) && Intrinsics.m123810e(this.wishlistPageType, wishlistQuery.wishlistPageType);
    }

    public int hashCode() {
        return (this.context.hashCode() * 31) + this.wishlistPageType.hashCode();
    }

    @Override // ma.InterfaceC46502u0
    @NotNull
    /* renamed from: id */
    public String mo306id() {
        return "6ca2847a7f052597f0ce82f6a8eb52223000e8ece505245f44b2baba713a8d0a";
    }

    @Override // ma.InterfaceC46502u0
    @NotNull
    public String name() {
        return "Wishlist";
    }

    @Override // ma.InterfaceC46478i0
    @NotNull
    public C46499t rootField() {
        return new C46499t.a("data", v33.INSTANCE.m160619a()).m146486e(C40899p.f159244a.m122651a()).m146484c();
    }

    @Override // ma.InterfaceC46478i0
    public void serializeVariables(@NotNull InterfaceC62145g writer, @NotNull C46466c0 customScalarAdapters, boolean withDefaultValues) {
        Intrinsics.checkNotNullParameter(writer, "writer");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        C83279h5.f343586a.m262684a(writer, this, customScalarAdapters, withDefaultValues);
    }

    @NotNull
    public String toString() {
        return "WishlistQuery(context=" + this.context + ", wishlistPageType=" + this.wishlistPageType + ")";
    }
}
