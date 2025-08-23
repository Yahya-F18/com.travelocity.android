package p410ll;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expedia.productdetails.navigation.ProductDetailsNavigationKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.TextNodeElement;
import com.salesforce.marketingcloud.notifications.NotificationMessage;
import ke.ClientSideAnalytics;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import ma.InterfaceC46486m0;
import md0.EnumC51124vm;
import md0.uh1;
import org.jetbrains.annotations.NotNull;

/* compiled from: VideoFragment.kt */
@Metadata(m122959d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u001e\b\u0087\b\u0018\u00002\u00020\u0001:\f/0-*39\" #$%'Bq\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\t\u001a\u0004\u0018\u00010\b\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\n\u0012\b\u0010\f\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\u000e\u001a\u00020\r\u0012\b\u0010\u000f\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010\u0012\b\u0010\u0013\u001a\u0004\u0018\u00010\u0012¢\u0006\u0004\b\u0014\u0010\u0015J\u0010\u0010\u0016\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0016\u0010\u0017J\u0010\u0010\u0019\u001a\u00020\u0018HÖ\u0001¢\u0006\u0004\b\u0019\u0010\u001aJ\u001a\u0010\u001e\u001a\u00020\u001d2\b\u0010\u001c\u001a\u0004\u0018\u00010\u001bHÖ\u0003¢\u0006\u0004\b\u001e\u0010\u001fR\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b \u0010!\u001a\u0004\b\"\u0010\u0017R\u0019\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b#\u0010!\u001a\u0004\b#\u0010\u0017R\u0017\u0010\u0005\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b$\u0010!\u001a\u0004\b$\u0010\u0017R\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b%\u0010&\u001a\u0004\b'\u0010(R\u0019\u0010\t\u001a\u0004\u0018\u00010\b8\u0006¢\u0006\f\n\u0004\b'\u0010)\u001a\u0004\b*\u0010+R\u0019\u0010\u000b\u001a\u0004\u0018\u00010\n8\u0006¢\u0006\f\n\u0004\b*\u0010,\u001a\u0004\b-\u0010.R\u0019\u0010\f\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b/\u0010!\u001a\u0004\b \u0010\u0017R\u0017\u0010\u000e\u001a\u00020\r8\u0006¢\u0006\f\n\u0004\b0\u00101\u001a\u0004\b%\u00102R\u0019\u0010\u000f\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b3\u0010!\u001a\u0004\b/\u0010\u0017R\u0019\u0010\u0011\u001a\u0004\u0018\u00010\u00108\u0006¢\u0006\f\n\u0004\b4\u00105\u001a\u0004\b0\u00106R\u0019\u0010\u0013\u001a\u0004\u0018\u00010\u00128\u0006¢\u0006\f\n\u0004\b7\u00108\u001a\u0004\b9\u0010:¨\u0006;"}, m122960d2 = {"Lll/r4;", "Lma/m0;", "", "caption", "place", "regionId", "Lll/r4$j;", "videoTypeBadge", "Lll/r4$k;", "videoTypeIcon", "Lll/r4$c;", "creator", "disclaimer", "Lll/r4$i;", "video", "viewCount", "Lll/r4$l;", "viewCountIcon", "Lll/r4$b;", "carouselToFullPageLink", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lll/r4$j;Lll/r4$k;Lll/r4$c;Ljava/lang/String;Lll/r4$i;Ljava/lang/String;Lll/r4$l;Lll/r4$b;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "d", "Ljava/lang/String;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "e", PhoneLaunchActivity.TAG, "g", "Lll/r4$j;", "h", "()Lll/r4$j;", "Lll/r4$k;", "i", "()Lll/r4$k;", "Lll/r4$c;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "()Lll/r4$c;", "j", "k", "Lll/r4$i;", "()Lll/r4$i;", "l", "m", "Lll/r4$l;", "()Lll/r4$l;", "n", "Lll/r4$b;", "b", "()Lll/r4$b;", "engagement_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: ll.r4, reason: from toString */
/* loaded from: classes13.dex */
public final /* data */ class VideoFragment implements InterfaceC46486m0 {

    /* renamed from: d, reason: from kotlin metadata and from toString */
    public final String caption;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    public final String place;

    /* renamed from: f, reason: from kotlin metadata and from toString */
    @NotNull
    public final String regionId;

    /* renamed from: g, reason: from kotlin metadata and from toString */
    public final VideoTypeBadge videoTypeBadge;

    /* renamed from: h, reason: from kotlin metadata and from toString */
    public final VideoTypeIcon videoTypeIcon;

    /* renamed from: i, reason: from kotlin metadata and from toString */
    public final Creator creator;

    /* renamed from: j, reason: from kotlin metadata and from toString */
    public final String disclaimer;

    /* renamed from: k, reason: from kotlin metadata and from toString */
    @NotNull
    public final Video video;

    /* renamed from: l, reason: from kotlin metadata and from toString */
    public final String viewCount;

    /* renamed from: m, reason: from kotlin metadata and from toString */
    public final ViewCountIcon viewCountIcon;

    /* renamed from: n, reason: from kotlin metadata and from toString */
    public final CarouselToFullPageLink carouselToFullPageLink;

    /* compiled from: VideoFragment.kt */
    @Metadata(m122959d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u000f\b\u0087\b\u0018\u00002\u00020\u0001B#\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\u000e\u001a\u00020\rHÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u001a\u0010\u0011\u001a\u00020\u00022\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0013\u0010\u0015R\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0016\u0010\u0018R\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u0019\u0010\u001b¨\u0006\u001c"}, m122960d2 = {"Lll/r4$a;", "", "", "border", "Lll/r4$d;", ProductDetailsNavigationKt.PRODUCT_DETAILS_IMAGE_ARG, "Lmd0/vm;", "size", "<init>", "(ZLll/r4$d;Lmd0/vm;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Z", "()Z", "b", "Lll/r4$d;", "()Lll/r4$d;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Lmd0/vm;", "()Lmd0/vm;", "engagement_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: ll.r4$a, reason: from toString */
    public static final /* data */ class Avatar {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        public final boolean border;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        public final Image image;

        /* renamed from: c, reason: from kotlin metadata and from toString */
        public final EnumC51124vm size;

        public Avatar(boolean z14, Image image, EnumC51124vm enumC51124vm) {
            this.border = z14;
            this.image = image;
            this.size = enumC51124vm;
        }

        /* renamed from: a, reason: from getter */
        public final boolean getBorder() {
            return this.border;
        }

        /* renamed from: b, reason: from getter */
        public final Image getImage() {
            return this.image;
        }

        /* renamed from: c, reason: from getter */
        public final EnumC51124vm getSize() {
            return this.size;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Avatar)) {
                return false;
            }
            Avatar avatar = (Avatar) other;
            return this.border == avatar.border && Intrinsics.m123810e(this.image, avatar.image) && this.size == avatar.size;
        }

        public int hashCode() {
            int iHashCode = Boolean.hashCode(this.border) * 31;
            Image image = this.image;
            int iHashCode2 = (iHashCode + (image == null ? 0 : image.hashCode())) * 31;
            EnumC51124vm enumC51124vm = this.size;
            return iHashCode2 + (enumC51124vm != null ? enumC51124vm.hashCode() : 0);
        }

        @NotNull
        public String toString() {
            return "Avatar(border=" + this.border + ", image=" + this.image + ", size=" + this.size + ")";
        }
    }

    /* compiled from: VideoFragment.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lll/r4$b;", "", "", "__typename", "Lll/m4;", "uiActionFragmentTravelStory", "<init>", "(Ljava/lang/String;Lll/m4;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lll/m4;", "()Lll/m4;", "engagement_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: ll.r4$b, reason: from toString */
    public static final /* data */ class CarouselToFullPageLink {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final UiActionFragmentTravelStory uiActionFragmentTravelStory;

        public CarouselToFullPageLink(@NotNull String __typename, @NotNull UiActionFragmentTravelStory uiActionFragmentTravelStory) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(uiActionFragmentTravelStory, "uiActionFragmentTravelStory");
            this.__typename = __typename;
            this.uiActionFragmentTravelStory = uiActionFragmentTravelStory;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final UiActionFragmentTravelStory getUiActionFragmentTravelStory() {
            return this.uiActionFragmentTravelStory;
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
            if (!(other instanceof CarouselToFullPageLink)) {
                return false;
            }
            CarouselToFullPageLink carouselToFullPageLink = (CarouselToFullPageLink) other;
            return Intrinsics.m123810e(this.__typename, carouselToFullPageLink.__typename) && Intrinsics.m123810e(this.uiActionFragmentTravelStory, carouselToFullPageLink.uiActionFragmentTravelStory);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.uiActionFragmentTravelStory.hashCode();
        }

        @NotNull
        public String toString() {
            return "CarouselToFullPageLink(__typename=" + this.__typename + ", uiActionFragmentTravelStory=" + this.uiActionFragmentTravelStory + ")";
        }
    }

    /* compiled from: VideoFragment.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\t\b\u0087\b\u0018\u00002\u00020\u0001B%\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\t\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u0010\u001a\u00020\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0010\u0010\u0011R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0012\u0010\u0014R\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\nR\u0019\u0010\u0006\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0016\u001a\u0004\b\u0015\u0010\n¨\u0006\u0018"}, m122960d2 = {"Lll/r4$c;", "", "Lll/r4$a;", "avatar", "", "title", NotificationMessage.NOTIF_KEY_SUB_TITLE, "<init>", "(Lll/r4$a;Ljava/lang/String;Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lll/r4$a;", "()Lll/r4$a;", "b", "Ljava/lang/String;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "engagement_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: ll.r4$c, reason: from toString */
    public static final /* data */ class Creator {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        public final Avatar avatar;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        public final String title;

        /* renamed from: c, reason: from kotlin metadata and from toString */
        public final String subtitle;

        public Creator(Avatar avatar, String str, String str2) {
            this.avatar = avatar;
            this.title = str;
            this.subtitle = str2;
        }

        /* renamed from: a, reason: from getter */
        public final Avatar getAvatar() {
            return this.avatar;
        }

        /* renamed from: b, reason: from getter */
        public final String getSubtitle() {
            return this.subtitle;
        }

        /* renamed from: c, reason: from getter */
        public final String getTitle() {
            return this.title;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Creator)) {
                return false;
            }
            Creator creator = (Creator) other;
            return Intrinsics.m123810e(this.avatar, creator.avatar) && Intrinsics.m123810e(this.title, creator.title) && Intrinsics.m123810e(this.subtitle, creator.subtitle);
        }

        public int hashCode() {
            Avatar avatar = this.avatar;
            int iHashCode = (avatar == null ? 0 : avatar.hashCode()) * 31;
            String str = this.title;
            int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
            String str2 = this.subtitle;
            return iHashCode2 + (str2 != null ? str2.hashCode() : 0);
        }

        @NotNull
        public String toString() {
            return "Creator(avatar=" + this.avatar + ", title=" + this.title + ", subtitle=" + this.subtitle + ")";
        }
    }

    /* compiled from: VideoFragment.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lll/r4$d;", "", "", "__typename", "Lke/c2;", ProductDetailsNavigationKt.PRODUCT_DETAILS_IMAGE_ARG, "<init>", "(Ljava/lang/String;Lke/c2;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lke/c2;", "()Lke/c2;", "engagement_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: ll.r4$d, reason: from toString */
    public static final /* data */ class Image {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final ke.Image image;

        public Image(@NotNull String __typename, @NotNull ke.Image image) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(image, "image");
            this.__typename = __typename;
            this.image = image;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final ke.Image getImage() {
            return this.image;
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
            if (!(other instanceof Image)) {
                return false;
            }
            Image image = (Image) other;
            return Intrinsics.m123810e(this.__typename, image.__typename) && Intrinsics.m123810e(this.image, image.image);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.image.hashCode();
        }

        @NotNull
        public String toString() {
            return "Image(__typename=" + this.__typename + ", image=" + this.image + ")";
        }
    }

    /* compiled from: VideoFragment.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lll/r4$e;", "", "", "__typename", "Lke/l;", "clientSideAnalytics", "<init>", "(Ljava/lang/String;Lke/l;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lke/l;", "()Lke/l;", "engagement_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: ll.r4$e, reason: from toString */
    public static final /* data */ class PlayPauseAnalytics {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final ClientSideAnalytics clientSideAnalytics;

        public PlayPauseAnalytics(@NotNull String __typename, @NotNull ClientSideAnalytics clientSideAnalytics) {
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
            if (!(other instanceof PlayPauseAnalytics)) {
                return false;
            }
            PlayPauseAnalytics playPauseAnalytics = (PlayPauseAnalytics) other;
            return Intrinsics.m123810e(this.__typename, playPauseAnalytics.__typename) && Intrinsics.m123810e(this.clientSideAnalytics, playPauseAnalytics.clientSideAnalytics);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.clientSideAnalytics.hashCode();
        }

        @NotNull
        public String toString() {
            return "PlayPauseAnalytics(__typename=" + this.__typename + ", clientSideAnalytics=" + this.clientSideAnalytics + ")";
        }
    }

    /* compiled from: VideoFragment.kt */
    @Metadata(m122959d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0005\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0006\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\t\u001a\u00020\bHÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u001a\u0010\r\u001a\u00020\f2\b\u0010\u000b\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\r\u0010\u000eR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\u000f\u0010\u0007¨\u0006\u0011"}, m122960d2 = {"Lll/r4$f;", "", "", "value", "<init>", "(Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "engagement_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: ll.r4$f, reason: from toString */
    public static final /* data */ class Thumbnail {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String value;

        public Thumbnail(@NotNull String value) {
            Intrinsics.checkNotNullParameter(value, "value");
            this.value = value;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final String getValue() {
            return this.value;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof Thumbnail) && Intrinsics.m123810e(this.value, ((Thumbnail) other).value);
        }

        public int hashCode() {
            return this.value.hashCode();
        }

        @NotNull
        public String toString() {
            return "Thumbnail(value=" + this.value + ")";
        }
    }

    /* compiled from: VideoFragment.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lll/r4$g;", "", "", "__typename", "Lke/l;", "clientSideAnalytics", "<init>", "(Ljava/lang/String;Lke/l;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lke/l;", "()Lke/l;", "engagement_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: ll.r4$g, reason: from toString */
    public static final /* data */ class ThumbnailClickAnalytics {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final ClientSideAnalytics clientSideAnalytics;

        public ThumbnailClickAnalytics(@NotNull String __typename, @NotNull ClientSideAnalytics clientSideAnalytics) {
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
            if (!(other instanceof ThumbnailClickAnalytics)) {
                return false;
            }
            ThumbnailClickAnalytics thumbnailClickAnalytics = (ThumbnailClickAnalytics) other;
            return Intrinsics.m123810e(this.__typename, thumbnailClickAnalytics.__typename) && Intrinsics.m123810e(this.clientSideAnalytics, thumbnailClickAnalytics.clientSideAnalytics);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.clientSideAnalytics.hashCode();
        }

        @NotNull
        public String toString() {
            return "ThumbnailClickAnalytics(__typename=" + this.__typename + ", clientSideAnalytics=" + this.clientSideAnalytics + ")";
        }
    }

    /* compiled from: VideoFragment.kt */
    @Metadata(m122959d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0005\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0006\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\t\u001a\u00020\bHÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u001a\u0010\r\u001a\u00020\f2\b\u0010\u000b\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\r\u0010\u000eR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\u000f\u0010\u0007¨\u0006\u0011"}, m122960d2 = {"Lll/r4$h;", "", "", "value", "<init>", "(Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "engagement_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: ll.r4$h, reason: from toString */
    public static final /* data */ class Url {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String value;

        public Url(@NotNull String value) {
            Intrinsics.checkNotNullParameter(value, "value");
            this.value = value;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final String getValue() {
            return this.value;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof Url) && Intrinsics.m123810e(this.value, ((Url) other).value);
        }

        public int hashCode() {
            return this.value.hashCode();
        }

        @NotNull
        public String toString() {
            return "Url(value=" + this.value + ")";
        }
    }

    /* compiled from: VideoFragment.kt */
    @Metadata(m122959d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0011\b\u0087\b\u0018\u00002\u00020\u0001B5\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\t\u001a\u0004\u0018\u00010\b\u0012\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000e\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0011\u001a\u00020\u0010HÖ\u0001¢\u0006\u0004\b\u0011\u0010\u0012J\u001a\u0010\u0015\u001a\u00020\u00142\b\u0010\u0013\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0015\u0010\u0016R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0017\u0010\u000fR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u0019\u0010\u001bR\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u001c\u0010\u001eR\u0019\u0010\t\u001a\u0004\u0018\u00010\b8\u0006¢\u0006\f\n\u0004\b\u001f\u0010 \u001a\u0004\b\u001f\u0010!R\u0017\u0010\u000b\u001a\u00020\n8\u0006¢\u0006\f\n\u0004\b\"\u0010#\u001a\u0004\b\"\u0010$¨\u0006%"}, m122960d2 = {"Lll/r4$i;", "", "", "description", "Lll/r4$e;", "playPauseAnalytics", "Lll/r4$f;", "thumbnail", "Lll/r4$g;", "thumbnailClickAnalytics", "Lll/r4$h;", "url", "<init>", "(Ljava/lang/String;Lll/r4$e;Lll/r4$f;Lll/r4$g;Lll/r4$h;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lll/r4$e;", "()Lll/r4$e;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Lll/r4$f;", "()Lll/r4$f;", "d", "Lll/r4$g;", "()Lll/r4$g;", "e", "Lll/r4$h;", "()Lll/r4$h;", "engagement_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: ll.r4$i, reason: from toString */
    public static final /* data */ class Video {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String description;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        public final PlayPauseAnalytics playPauseAnalytics;

        /* renamed from: c, reason: from kotlin metadata and from toString */
        public final Thumbnail thumbnail;

        /* renamed from: d, reason: from kotlin metadata and from toString */
        public final ThumbnailClickAnalytics thumbnailClickAnalytics;

        /* renamed from: e, reason: from kotlin metadata and from toString */
        @NotNull
        public final Url url;

        public Video(@NotNull String description, PlayPauseAnalytics playPauseAnalytics, Thumbnail thumbnail, ThumbnailClickAnalytics thumbnailClickAnalytics, @NotNull Url url) {
            Intrinsics.checkNotNullParameter(description, "description");
            Intrinsics.checkNotNullParameter(url, "url");
            this.description = description;
            this.playPauseAnalytics = playPauseAnalytics;
            this.thumbnail = thumbnail;
            this.thumbnailClickAnalytics = thumbnailClickAnalytics;
            this.url = url;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final String getDescription() {
            return this.description;
        }

        /* renamed from: b, reason: from getter */
        public final PlayPauseAnalytics getPlayPauseAnalytics() {
            return this.playPauseAnalytics;
        }

        /* renamed from: c, reason: from getter */
        public final Thumbnail getThumbnail() {
            return this.thumbnail;
        }

        /* renamed from: d, reason: from getter */
        public final ThumbnailClickAnalytics getThumbnailClickAnalytics() {
            return this.thumbnailClickAnalytics;
        }

        @NotNull
        /* renamed from: e, reason: from getter */
        public final Url getUrl() {
            return this.url;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Video)) {
                return false;
            }
            Video video = (Video) other;
            return Intrinsics.m123810e(this.description, video.description) && Intrinsics.m123810e(this.playPauseAnalytics, video.playPauseAnalytics) && Intrinsics.m123810e(this.thumbnail, video.thumbnail) && Intrinsics.m123810e(this.thumbnailClickAnalytics, video.thumbnailClickAnalytics) && Intrinsics.m123810e(this.url, video.url);
        }

        public int hashCode() {
            int iHashCode = this.description.hashCode() * 31;
            PlayPauseAnalytics playPauseAnalytics = this.playPauseAnalytics;
            int iHashCode2 = (iHashCode + (playPauseAnalytics == null ? 0 : playPauseAnalytics.hashCode())) * 31;
            Thumbnail thumbnail = this.thumbnail;
            int iHashCode3 = (iHashCode2 + (thumbnail == null ? 0 : thumbnail.hashCode())) * 31;
            ThumbnailClickAnalytics thumbnailClickAnalytics = this.thumbnailClickAnalytics;
            return ((iHashCode3 + (thumbnailClickAnalytics != null ? thumbnailClickAnalytics.hashCode() : 0)) * 31) + this.url.hashCode();
        }

        @NotNull
        public String toString() {
            return "Video(description=" + this.description + ", playPauseAnalytics=" + this.playPauseAnalytics + ", thumbnail=" + this.thumbnail + ", thumbnailClickAnalytics=" + this.thumbnailClickAnalytics + ", url=" + this.url + ")";
        }
    }

    /* compiled from: VideoFragment.kt */
    @Metadata(m122959d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0087\b\u0018\u00002\u00020\u0001B\u001b\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\u0007\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000e\u001a\u00020\r2\b\u0010\f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000e\u0010\u000fR\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0010\u0010\bR\u0019\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0011\u001a\u0004\b\u0012\u0010\b¨\u0006\u0013"}, m122960d2 = {"Lll/r4$j;", "", "", TextNodeElement.JSON_PROPERTY_TEXT, "theme", "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "engagement_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: ll.r4$j, reason: from toString */
    public static final /* data */ class VideoTypeBadge {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        public final String text;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        public final String theme;

        public VideoTypeBadge(String str, String str2) {
            this.text = str;
            this.theme = str2;
        }

        /* renamed from: a, reason: from getter */
        public final String getText() {
            return this.text;
        }

        /* renamed from: b, reason: from getter */
        public final String getTheme() {
            return this.theme;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof VideoTypeBadge)) {
                return false;
            }
            VideoTypeBadge videoTypeBadge = (VideoTypeBadge) other;
            return Intrinsics.m123810e(this.text, videoTypeBadge.text) && Intrinsics.m123810e(this.theme, videoTypeBadge.theme);
        }

        public int hashCode() {
            String str = this.text;
            int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
            String str2 = this.theme;
            return iHashCode + (str2 != null ? str2.hashCode() : 0);
        }

        @NotNull
        public String toString() {
            return "VideoTypeBadge(text=" + this.text + ", theme=" + this.theme + ")";
        }
    }

    /* compiled from: VideoFragment.kt */
    @Metadata(m122959d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0005\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0006\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\t\u001a\u00020\bHÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u001a\u0010\r\u001a\u00020\f2\b\u0010\u000b\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\r\u0010\u000eR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\u000f\u0010\u0007¨\u0006\u0011"}, m122960d2 = {"Lll/r4$k;", "", "", "id", "<init>", "(Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "engagement_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: ll.r4$k, reason: from toString */
    public static final /* data */ class VideoTypeIcon {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String id;

        public VideoTypeIcon(@NotNull String id4) {
            Intrinsics.checkNotNullParameter(id4, "id");
            this.id = id4;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final String getId() {
            return this.id;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof VideoTypeIcon) && Intrinsics.m123810e(this.id, ((VideoTypeIcon) other).id);
        }

        public int hashCode() {
            return this.id.hashCode();
        }

        @NotNull
        public String toString() {
            return "VideoTypeIcon(id=" + this.id + ")";
        }
    }

    /* compiled from: VideoFragment.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0011\u0010\tR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0013\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lll/r4$l;", "", "", "id", "Lmd0/uh1;", "size", "<init>", "(Ljava/lang/String;Lmd0/uh1;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lmd0/uh1;", "()Lmd0/uh1;", "engagement_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: ll.r4$l, reason: from toString */
    public static final /* data */ class ViewCountIcon {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String id;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        public final uh1 size;

        public ViewCountIcon(@NotNull String id4, uh1 uh1Var) {
            Intrinsics.checkNotNullParameter(id4, "id");
            this.id = id4;
            this.size = uh1Var;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final String getId() {
            return this.id;
        }

        /* renamed from: b, reason: from getter */
        public final uh1 getSize() {
            return this.size;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof ViewCountIcon)) {
                return false;
            }
            ViewCountIcon viewCountIcon = (ViewCountIcon) other;
            return Intrinsics.m123810e(this.id, viewCountIcon.id) && this.size == viewCountIcon.size;
        }

        public int hashCode() {
            int iHashCode = this.id.hashCode() * 31;
            uh1 uh1Var = this.size;
            return iHashCode + (uh1Var == null ? 0 : uh1Var.hashCode());
        }

        @NotNull
        public String toString() {
            return "ViewCountIcon(id=" + this.id + ", size=" + this.size + ")";
        }
    }

    public VideoFragment(String str, String str2, @NotNull String regionId, VideoTypeBadge videoTypeBadge, VideoTypeIcon videoTypeIcon, Creator creator, String str3, @NotNull Video video, String str4, ViewCountIcon viewCountIcon, CarouselToFullPageLink carouselToFullPageLink) {
        Intrinsics.checkNotNullParameter(regionId, "regionId");
        Intrinsics.checkNotNullParameter(video, "video");
        this.caption = str;
        this.place = str2;
        this.regionId = regionId;
        this.videoTypeBadge = videoTypeBadge;
        this.videoTypeIcon = videoTypeIcon;
        this.creator = creator;
        this.disclaimer = str3;
        this.video = video;
        this.viewCount = str4;
        this.viewCountIcon = viewCountIcon;
        this.carouselToFullPageLink = carouselToFullPageLink;
    }

    /* renamed from: a, reason: from getter */
    public final String getCaption() {
        return this.caption;
    }

    /* renamed from: b, reason: from getter */
    public final CarouselToFullPageLink getCarouselToFullPageLink() {
        return this.carouselToFullPageLink;
    }

    /* renamed from: c, reason: from getter */
    public final Creator getCreator() {
        return this.creator;
    }

    /* renamed from: d, reason: from getter */
    public final String getDisclaimer() {
        return this.disclaimer;
    }

    /* renamed from: e, reason: from getter */
    public final String getPlace() {
        return this.place;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof VideoFragment)) {
            return false;
        }
        VideoFragment videoFragment = (VideoFragment) other;
        return Intrinsics.m123810e(this.caption, videoFragment.caption) && Intrinsics.m123810e(this.place, videoFragment.place) && Intrinsics.m123810e(this.regionId, videoFragment.regionId) && Intrinsics.m123810e(this.videoTypeBadge, videoFragment.videoTypeBadge) && Intrinsics.m123810e(this.videoTypeIcon, videoFragment.videoTypeIcon) && Intrinsics.m123810e(this.creator, videoFragment.creator) && Intrinsics.m123810e(this.disclaimer, videoFragment.disclaimer) && Intrinsics.m123810e(this.video, videoFragment.video) && Intrinsics.m123810e(this.viewCount, videoFragment.viewCount) && Intrinsics.m123810e(this.viewCountIcon, videoFragment.viewCountIcon) && Intrinsics.m123810e(this.carouselToFullPageLink, videoFragment.carouselToFullPageLink);
    }

    @NotNull
    /* renamed from: f, reason: from getter */
    public final String getRegionId() {
        return this.regionId;
    }

    @NotNull
    /* renamed from: g, reason: from getter */
    public final Video getVideo() {
        return this.video;
    }

    /* renamed from: h, reason: from getter */
    public final VideoTypeBadge getVideoTypeBadge() {
        return this.videoTypeBadge;
    }

    public int hashCode() {
        String str = this.caption;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.place;
        int iHashCode2 = (((iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31) + this.regionId.hashCode()) * 31;
        VideoTypeBadge videoTypeBadge = this.videoTypeBadge;
        int iHashCode3 = (iHashCode2 + (videoTypeBadge == null ? 0 : videoTypeBadge.hashCode())) * 31;
        VideoTypeIcon videoTypeIcon = this.videoTypeIcon;
        int iHashCode4 = (iHashCode3 + (videoTypeIcon == null ? 0 : videoTypeIcon.hashCode())) * 31;
        Creator creator = this.creator;
        int iHashCode5 = (iHashCode4 + (creator == null ? 0 : creator.hashCode())) * 31;
        String str3 = this.disclaimer;
        int iHashCode6 = (((iHashCode5 + (str3 == null ? 0 : str3.hashCode())) * 31) + this.video.hashCode()) * 31;
        String str4 = this.viewCount;
        int iHashCode7 = (iHashCode6 + (str4 == null ? 0 : str4.hashCode())) * 31;
        ViewCountIcon viewCountIcon = this.viewCountIcon;
        int iHashCode8 = (iHashCode7 + (viewCountIcon == null ? 0 : viewCountIcon.hashCode())) * 31;
        CarouselToFullPageLink carouselToFullPageLink = this.carouselToFullPageLink;
        return iHashCode8 + (carouselToFullPageLink != null ? carouselToFullPageLink.hashCode() : 0);
    }

    /* renamed from: i, reason: from getter */
    public final VideoTypeIcon getVideoTypeIcon() {
        return this.videoTypeIcon;
    }

    /* renamed from: j, reason: from getter */
    public final String getViewCount() {
        return this.viewCount;
    }

    /* renamed from: k, reason: from getter */
    public final ViewCountIcon getViewCountIcon() {
        return this.viewCountIcon;
    }

    @NotNull
    public String toString() {
        return "VideoFragment(caption=" + this.caption + ", place=" + this.place + ", regionId=" + this.regionId + ", videoTypeBadge=" + this.videoTypeBadge + ", videoTypeIcon=" + this.videoTypeIcon + ", creator=" + this.creator + ", disclaimer=" + this.disclaimer + ", video=" + this.video + ", viewCount=" + this.viewCount + ", viewCountIcon=" + this.viewCountIcon + ", carouselToFullPageLink=" + this.carouselToFullPageLink + ")";
    }
}
