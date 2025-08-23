package a30;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import io.ably.lib.transport.Defaults;
import java.util.List;
import ke.ClientSideAnalytics;
import ke.UisPrimeClientSideAnalytics;
import ke.Uri;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import ma.InterfaceC46486m0;
import org.jetbrains.annotations.NotNull;

/* compiled from: SponsoredContentVideo.kt */
@Metadata(m122959d1 = {"\u0000\u0090\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\bH\b\u0087\b\u0018\u00002\u00020\u0001:\u0012R>J8@D:H=a^B<oYz6wBß\u0001\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\t\u001a\u00020\b\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\n\u0012\u0006\u0010\r\u001a\u00020\f\u0012\b\u0010\u000f\u001a\u0004\u0018\u00010\u000e\u0012\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010\u0012\b\u0010\u0013\u001a\u0004\u0018\u00010\u0012\u0012\b\u0010\u0015\u001a\u0004\u0018\u00010\u0014\u0012\b\u0010\u0017\u001a\u0004\u0018\u00010\u0016\u0012\b\u0010\u0019\u001a\u0004\u0018\u00010\u0018\u0012\b\u0010\u001b\u001a\u0004\u0018\u00010\u001a\u0012\b\u0010\u001d\u001a\u0004\u0018\u00010\u001c\u0012\b\u0010\u001f\u001a\u0004\u0018\u00010\u001e\u0012\b\u0010!\u001a\u0004\u0018\u00010 \u0012\b\u0010#\u001a\u0004\u0018\u00010\"\u0012\b\u0010%\u001a\u0004\u0018\u00010$\u0012\u000e\u0010(\u001a\n\u0012\u0004\u0012\u00020'\u0018\u00010&\u0012\u000e\u0010*\u001a\n\u0012\u0004\u0012\u00020)\u0018\u00010&¢\u0006\u0004\b+\u0010,J\u0010\u0010-\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b-\u0010.J\u0010\u0010/\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b/\u00100J\u001a\u00104\u001a\u0002032\b\u00102\u001a\u0004\u0018\u000101HÖ\u0003¢\u0006\u0004\b4\u00105R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b6\u00107\u001a\u0004\b6\u0010.R\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b8\u00109\u001a\u0004\b:\u0010;R\u0019\u0010\u0006\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b<\u00107\u001a\u0004\b=\u0010.R\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b>\u00107\u001a\u0004\b?\u0010.R\u0017\u0010\t\u001a\u00020\b8\u0006¢\u0006\f\n\u0004\b@\u0010A\u001a\u0004\bB\u0010CR\u0019\u0010\u000b\u001a\u0004\u0018\u00010\n8\u0006¢\u0006\f\n\u0004\bD\u0010E\u001a\u0004\b>\u0010FR\u0017\u0010\r\u001a\u00020\f8\u0006¢\u0006\f\n\u0004\b:\u0010G\u001a\u0004\bH\u0010IR\"\u0010\u000f\u001a\u0004\u0018\u00010\u000e8\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\bJ\u0010K\u0012\u0004\bM\u0010N\u001a\u0004\b8\u0010LR\"\u0010\u0011\u001a\u0004\u0018\u00010\u00108\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\bH\u0010O\u0012\u0004\bQ\u0010N\u001a\u0004\b@\u0010PR\"\u0010\u0013\u001a\u0004\u0018\u00010\u00128\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\bR\u0010S\u0012\u0004\bU\u0010N\u001a\u0004\bD\u0010TR\"\u0010\u0015\u001a\u0004\u0018\u00010\u00148\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\bB\u0010V\u0012\u0004\bX\u0010N\u001a\u0004\bJ\u0010WR\"\u0010\u0017\u001a\u0004\u0018\u00010\u00168\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\bY\u0010Z\u0012\u0004\b\\\u0010N\u001a\u0004\bR\u0010[R\"\u0010\u0019\u001a\u0004\u0018\u00010\u00188\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b=\u0010]\u0012\u0004\b`\u0010N\u001a\u0004\b^\u0010_R\"\u0010\u001b\u001a\u0004\u0018\u00010\u001a8\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\ba\u0010b\u0012\u0004\be\u0010N\u001a\u0004\bc\u0010dR\"\u0010\u001d\u001a\u0004\u0018\u00010\u001c8\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b^\u0010f\u0012\u0004\bi\u0010N\u001a\u0004\bg\u0010hR\u0019\u0010\u001f\u001a\u0004\u0018\u00010\u001e8\u0006¢\u0006\f\n\u0004\bc\u0010j\u001a\u0004\bY\u0010kR\u0019\u0010!\u001a\u0004\u0018\u00010 8\u0006¢\u0006\f\n\u0004\bg\u0010l\u001a\u0004\b<\u0010mR\"\u0010#\u001a\u0004\u0018\u00010\"8\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b?\u0010n\u0012\u0004\bq\u0010N\u001a\u0004\bo\u0010pR\u0019\u0010%\u001a\u0004\u0018\u00010$8\u0006¢\u0006\f\n\u0004\br\u0010s\u001a\u0004\ba\u0010tR\u001f\u0010(\u001a\n\u0012\u0004\u0012\u00020'\u0018\u00010&8\u0006¢\u0006\f\n\u0004\bu\u0010v\u001a\u0004\bw\u0010xR\u001f\u0010*\u001a\n\u0012\u0004\u0012\u00020)\u0018\u00010&8\u0006¢\u0006\f\n\u0004\by\u0010v\u001a\u0004\bz\u0010x¨\u0006{"}, m122960d2 = {"La30/h;", "Lma/m0;", "", "description", "", "previewDuration", "videoAccessibility", "volumeButtonAccessibility", "La30/h$m;", "url", "La30/h$g;", "link", "La30/h$k;", "thumbnail", "La30/h$e;", "firstQuartileAnalytics", "La30/h$h;", "midpointAnalytics", "La30/h$i;", "muteAnalytics", "La30/h$j;", "thirdQuartileAnalytics", "La30/h$l;", "unmuteAnalytics", "La30/h$p;", "videoBufferingAnalytics", "La30/h$q;", "videoCompleteAnalytics", "La30/h$r;", "viewAnalytics", "La30/h$n;", "verticalVideo", "La30/h$f;", "horizontalVideo", "La30/h$a;", "analytics", "La30/h$o;", "videoAnalyticsPayload", "", "La30/h$c;", "audioDescriptions", "La30/h$d;", "closedCaptions", "<init>", "(Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;La30/h$m;La30/h$g;La30/h$k;La30/h$e;La30/h$h;La30/h$i;La30/h$j;La30/h$l;La30/h$p;La30/h$q;La30/h$r;La30/h$n;La30/h$f;La30/h$a;La30/h$o;Ljava/util/List;Ljava/util/List;)V", "toString", "()Ljava/lang/String;", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "d", "Ljava/lang/String;", "e", "Ljava/lang/Integer;", "j", "()Ljava/lang/Integer;", PhoneLaunchActivity.TAG, "p", "g", "u", "h", "La30/h$m;", "n", "()La30/h$m;", "i", "La30/h$g;", "()La30/h$g;", "La30/h$k;", "l", "()La30/h$k;", "k", "La30/h$e;", "()La30/h$e;", "getFirstQuartileAnalytics$annotations", "()V", "La30/h$h;", "()La30/h$h;", "getMidpointAnalytics$annotations", "m", "La30/h$i;", "()La30/h$i;", "getMuteAnalytics$annotations", "La30/h$j;", "()La30/h$j;", "getThirdQuartileAnalytics$annotations", "o", "La30/h$l;", "()La30/h$l;", "getUnmuteAnalytics$annotations", "La30/h$p;", "r", "()La30/h$p;", "getVideoBufferingAnalytics$annotations", "q", "La30/h$q;", "s", "()La30/h$q;", "getVideoCompleteAnalytics$annotations", "La30/h$r;", "t", "()La30/h$r;", "getViewAnalytics$annotations", "La30/h$n;", "()La30/h$n;", "La30/h$f;", "()La30/h$f;", "La30/h$a;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()La30/h$a;", "getAnalytics$annotations", Defaults.ABLY_VERSION_PARAM, "La30/h$o;", "()La30/h$o;", "w", "Ljava/util/List;", "b", "()Ljava/util/List;", "x", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "sponsored-content_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: a30.h, reason: from toString */
/* loaded from: classes15.dex */
public final /* data */ class SponsoredContentVideo implements InterfaceC46486m0 {

    /* renamed from: d, reason: from kotlin metadata and from toString */
    @NotNull
    public final String description;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    public final Integer previewDuration;

    /* renamed from: f, reason: from kotlin metadata and from toString */
    public final String videoAccessibility;

    /* renamed from: g, reason: from kotlin metadata and from toString */
    public final String volumeButtonAccessibility;

    /* renamed from: h, reason: from kotlin metadata and from toString */
    @NotNull
    public final Url url;

    /* renamed from: i, reason: from kotlin metadata and from toString */
    public final Link link;

    /* renamed from: j, reason: from kotlin metadata and from toString */
    @NotNull
    public final Thumbnail thumbnail;

    /* renamed from: k, reason: from kotlin metadata and from toString */
    public final FirstQuartileAnalytics firstQuartileAnalytics;

    /* renamed from: l, reason: from kotlin metadata and from toString */
    public final MidpointAnalytics midpointAnalytics;

    /* renamed from: m, reason: from kotlin metadata and from toString */
    public final MuteAnalytics muteAnalytics;

    /* renamed from: n, reason: from kotlin metadata and from toString */
    public final ThirdQuartileAnalytics thirdQuartileAnalytics;

    /* renamed from: o, reason: from kotlin metadata and from toString */
    public final UnmuteAnalytics unmuteAnalytics;

    /* renamed from: p, reason: from kotlin metadata and from toString */
    public final VideoBufferingAnalytics videoBufferingAnalytics;

    /* renamed from: q, reason: from kotlin metadata and from toString */
    public final VideoCompleteAnalytics videoCompleteAnalytics;

    /* renamed from: r, reason: from kotlin metadata and from toString */
    public final ViewAnalytics viewAnalytics;

    /* renamed from: s, reason: from kotlin metadata and from toString */
    public final VerticalVideo verticalVideo;

    /* renamed from: t, reason: from kotlin metadata and from toString */
    public final HorizontalVideo horizontalVideo;

    /* renamed from: u, reason: from kotlin metadata and from toString */
    public final Analytics1 analytics;

    /* renamed from: v, reason: from kotlin metadata and from toString */
    public final VideoAnalyticsPayload videoAnalyticsPayload;

    /* renamed from: w, reason: from kotlin metadata and from toString */
    public final List<AudioDescription> audioDescriptions;

    /* renamed from: x, reason: from kotlin metadata and from toString */
    public final List<ClosedCaption> closedCaptions;

    /* compiled from: SponsoredContentVideo.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"La30/h$a;", "", "", "__typename", "La30/i;", "sponsoredContentVideoAnalytics", "<init>", "(Ljava/lang/String;La30/i;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "La30/i;", "()La30/i;", "sponsored-content_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: a30.h$a, reason: from toString */
    public static final /* data */ class Analytics1 {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final SponsoredContentVideoAnalytics sponsoredContentVideoAnalytics;

        public Analytics1(@NotNull String __typename, @NotNull SponsoredContentVideoAnalytics sponsoredContentVideoAnalytics) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(sponsoredContentVideoAnalytics, "sponsoredContentVideoAnalytics");
            this.__typename = __typename;
            this.sponsoredContentVideoAnalytics = sponsoredContentVideoAnalytics;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final SponsoredContentVideoAnalytics getSponsoredContentVideoAnalytics() {
            return this.sponsoredContentVideoAnalytics;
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
            if (!(other instanceof Analytics1)) {
                return false;
            }
            Analytics1 analytics1 = (Analytics1) other;
            return Intrinsics.m123810e(this.__typename, analytics1.__typename) && Intrinsics.m123810e(this.sponsoredContentVideoAnalytics, analytics1.sponsoredContentVideoAnalytics);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.sponsoredContentVideoAnalytics.hashCode();
        }

        @NotNull
        public String toString() {
            return "Analytics1(__typename=" + this.__typename + ", sponsoredContentVideoAnalytics=" + this.sponsoredContentVideoAnalytics + ")";
        }
    }

    /* compiled from: SponsoredContentVideo.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"La30/h$b;", "", "", "__typename", "Lke/l;", "clientSideAnalytics", "<init>", "(Ljava/lang/String;Lke/l;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lke/l;", "()Lke/l;", "sponsored-content_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: a30.h$b, reason: from toString */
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

    /* compiled from: SponsoredContentVideo.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"La30/h$c;", "", "", "__typename", "La30/w0;", "videoTextTrack", "<init>", "(Ljava/lang/String;La30/w0;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "La30/w0;", "()La30/w0;", "sponsored-content_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: a30.h$c, reason: from toString */
    public static final /* data */ class AudioDescription {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final VideoTextTrack videoTextTrack;

        public AudioDescription(@NotNull String __typename, @NotNull VideoTextTrack videoTextTrack) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(videoTextTrack, "videoTextTrack");
            this.__typename = __typename;
            this.videoTextTrack = videoTextTrack;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final VideoTextTrack getVideoTextTrack() {
            return this.videoTextTrack;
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
            if (!(other instanceof AudioDescription)) {
                return false;
            }
            AudioDescription audioDescription = (AudioDescription) other;
            return Intrinsics.m123810e(this.__typename, audioDescription.__typename) && Intrinsics.m123810e(this.videoTextTrack, audioDescription.videoTextTrack);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.videoTextTrack.hashCode();
        }

        @NotNull
        public String toString() {
            return "AudioDescription(__typename=" + this.__typename + ", videoTextTrack=" + this.videoTextTrack + ")";
        }
    }

    /* compiled from: SponsoredContentVideo.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"La30/h$d;", "", "", "__typename", "La30/w0;", "videoTextTrack", "<init>", "(Ljava/lang/String;La30/w0;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "La30/w0;", "()La30/w0;", "sponsored-content_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: a30.h$d, reason: from toString */
    public static final /* data */ class ClosedCaption {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final VideoTextTrack videoTextTrack;

        public ClosedCaption(@NotNull String __typename, @NotNull VideoTextTrack videoTextTrack) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(videoTextTrack, "videoTextTrack");
            this.__typename = __typename;
            this.videoTextTrack = videoTextTrack;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final VideoTextTrack getVideoTextTrack() {
            return this.videoTextTrack;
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
            if (!(other instanceof ClosedCaption)) {
                return false;
            }
            ClosedCaption closedCaption = (ClosedCaption) other;
            return Intrinsics.m123810e(this.__typename, closedCaption.__typename) && Intrinsics.m123810e(this.videoTextTrack, closedCaption.videoTextTrack);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.videoTextTrack.hashCode();
        }

        @NotNull
        public String toString() {
            return "ClosedCaption(__typename=" + this.__typename + ", videoTextTrack=" + this.videoTextTrack + ")";
        }
    }

    /* compiled from: SponsoredContentVideo.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"La30/h$e;", "", "", "__typename", "Lke/m4;", "uisPrimeClientSideAnalytics", "<init>", "(Ljava/lang/String;Lke/m4;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lke/m4;", "()Lke/m4;", "sponsored-content_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: a30.h$e, reason: from toString */
    public static final /* data */ class FirstQuartileAnalytics {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final UisPrimeClientSideAnalytics uisPrimeClientSideAnalytics;

        public FirstQuartileAnalytics(@NotNull String __typename, @NotNull UisPrimeClientSideAnalytics uisPrimeClientSideAnalytics) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(uisPrimeClientSideAnalytics, "uisPrimeClientSideAnalytics");
            this.__typename = __typename;
            this.uisPrimeClientSideAnalytics = uisPrimeClientSideAnalytics;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final UisPrimeClientSideAnalytics getUisPrimeClientSideAnalytics() {
            return this.uisPrimeClientSideAnalytics;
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
            if (!(other instanceof FirstQuartileAnalytics)) {
                return false;
            }
            FirstQuartileAnalytics firstQuartileAnalytics = (FirstQuartileAnalytics) other;
            return Intrinsics.m123810e(this.__typename, firstQuartileAnalytics.__typename) && Intrinsics.m123810e(this.uisPrimeClientSideAnalytics, firstQuartileAnalytics.uisPrimeClientSideAnalytics);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.uisPrimeClientSideAnalytics.hashCode();
        }

        @NotNull
        public String toString() {
            return "FirstQuartileAnalytics(__typename=" + this.__typename + ", uisPrimeClientSideAnalytics=" + this.uisPrimeClientSideAnalytics + ")";
        }
    }

    /* compiled from: SponsoredContentVideo.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"La30/h$f;", "", "", "__typename", "La30/s0;", "videoResource", "<init>", "(Ljava/lang/String;La30/s0;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "La30/s0;", "()La30/s0;", "sponsored-content_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: a30.h$f, reason: from toString */
    public static final /* data */ class HorizontalVideo {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final VideoResource videoResource;

        public HorizontalVideo(@NotNull String __typename, @NotNull VideoResource videoResource) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(videoResource, "videoResource");
            this.__typename = __typename;
            this.videoResource = videoResource;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final VideoResource getVideoResource() {
            return this.videoResource;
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
            if (!(other instanceof HorizontalVideo)) {
                return false;
            }
            HorizontalVideo horizontalVideo = (HorizontalVideo) other;
            return Intrinsics.m123810e(this.__typename, horizontalVideo.__typename) && Intrinsics.m123810e(this.videoResource, horizontalVideo.videoResource);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.videoResource.hashCode();
        }

        @NotNull
        public String toString() {
            return "HorizontalVideo(__typename=" + this.__typename + ", videoResource=" + this.videoResource + ")";
        }
    }

    /* compiled from: SponsoredContentVideo.kt */
    @Metadata(m122959d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000e\u001a\u00020\r2\b\u0010\f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000e\u0010\u000fR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0010\u0010\u0012¨\u0006\u0013"}, m122960d2 = {"La30/h$g;", "", "La30/h$b;", "analytics", "<init>", "(La30/h$b;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "La30/h$b;", "()La30/h$b;", "sponsored-content_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: a30.h$g, reason: from toString */
    public static final /* data */ class Link {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final Analytics analytics;

        public Link(@NotNull Analytics analytics) {
            Intrinsics.checkNotNullParameter(analytics, "analytics");
            this.analytics = analytics;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final Analytics getAnalytics() {
            return this.analytics;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof Link) && Intrinsics.m123810e(this.analytics, ((Link) other).analytics);
        }

        public int hashCode() {
            return this.analytics.hashCode();
        }

        @NotNull
        public String toString() {
            return "Link(analytics=" + this.analytics + ")";
        }
    }

    /* compiled from: SponsoredContentVideo.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"La30/h$h;", "", "", "__typename", "Lke/m4;", "uisPrimeClientSideAnalytics", "<init>", "(Ljava/lang/String;Lke/m4;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lke/m4;", "()Lke/m4;", "sponsored-content_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: a30.h$h, reason: from toString */
    public static final /* data */ class MidpointAnalytics {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final UisPrimeClientSideAnalytics uisPrimeClientSideAnalytics;

        public MidpointAnalytics(@NotNull String __typename, @NotNull UisPrimeClientSideAnalytics uisPrimeClientSideAnalytics) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(uisPrimeClientSideAnalytics, "uisPrimeClientSideAnalytics");
            this.__typename = __typename;
            this.uisPrimeClientSideAnalytics = uisPrimeClientSideAnalytics;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final UisPrimeClientSideAnalytics getUisPrimeClientSideAnalytics() {
            return this.uisPrimeClientSideAnalytics;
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
            if (!(other instanceof MidpointAnalytics)) {
                return false;
            }
            MidpointAnalytics midpointAnalytics = (MidpointAnalytics) other;
            return Intrinsics.m123810e(this.__typename, midpointAnalytics.__typename) && Intrinsics.m123810e(this.uisPrimeClientSideAnalytics, midpointAnalytics.uisPrimeClientSideAnalytics);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.uisPrimeClientSideAnalytics.hashCode();
        }

        @NotNull
        public String toString() {
            return "MidpointAnalytics(__typename=" + this.__typename + ", uisPrimeClientSideAnalytics=" + this.uisPrimeClientSideAnalytics + ")";
        }
    }

    /* compiled from: SponsoredContentVideo.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"La30/h$i;", "", "", "__typename", "Lke/m4;", "uisPrimeClientSideAnalytics", "<init>", "(Ljava/lang/String;Lke/m4;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lke/m4;", "()Lke/m4;", "sponsored-content_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: a30.h$i, reason: from toString */
    public static final /* data */ class MuteAnalytics {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final UisPrimeClientSideAnalytics uisPrimeClientSideAnalytics;

        public MuteAnalytics(@NotNull String __typename, @NotNull UisPrimeClientSideAnalytics uisPrimeClientSideAnalytics) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(uisPrimeClientSideAnalytics, "uisPrimeClientSideAnalytics");
            this.__typename = __typename;
            this.uisPrimeClientSideAnalytics = uisPrimeClientSideAnalytics;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final UisPrimeClientSideAnalytics getUisPrimeClientSideAnalytics() {
            return this.uisPrimeClientSideAnalytics;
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
            if (!(other instanceof MuteAnalytics)) {
                return false;
            }
            MuteAnalytics muteAnalytics = (MuteAnalytics) other;
            return Intrinsics.m123810e(this.__typename, muteAnalytics.__typename) && Intrinsics.m123810e(this.uisPrimeClientSideAnalytics, muteAnalytics.uisPrimeClientSideAnalytics);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.uisPrimeClientSideAnalytics.hashCode();
        }

        @NotNull
        public String toString() {
            return "MuteAnalytics(__typename=" + this.__typename + ", uisPrimeClientSideAnalytics=" + this.uisPrimeClientSideAnalytics + ")";
        }
    }

    /* compiled from: SponsoredContentVideo.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"La30/h$j;", "", "", "__typename", "Lke/m4;", "uisPrimeClientSideAnalytics", "<init>", "(Ljava/lang/String;Lke/m4;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lke/m4;", "()Lke/m4;", "sponsored-content_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: a30.h$j, reason: from toString */
    public static final /* data */ class ThirdQuartileAnalytics {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final UisPrimeClientSideAnalytics uisPrimeClientSideAnalytics;

        public ThirdQuartileAnalytics(@NotNull String __typename, @NotNull UisPrimeClientSideAnalytics uisPrimeClientSideAnalytics) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(uisPrimeClientSideAnalytics, "uisPrimeClientSideAnalytics");
            this.__typename = __typename;
            this.uisPrimeClientSideAnalytics = uisPrimeClientSideAnalytics;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final UisPrimeClientSideAnalytics getUisPrimeClientSideAnalytics() {
            return this.uisPrimeClientSideAnalytics;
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
            if (!(other instanceof ThirdQuartileAnalytics)) {
                return false;
            }
            ThirdQuartileAnalytics thirdQuartileAnalytics = (ThirdQuartileAnalytics) other;
            return Intrinsics.m123810e(this.__typename, thirdQuartileAnalytics.__typename) && Intrinsics.m123810e(this.uisPrimeClientSideAnalytics, thirdQuartileAnalytics.uisPrimeClientSideAnalytics);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.uisPrimeClientSideAnalytics.hashCode();
        }

        @NotNull
        public String toString() {
            return "ThirdQuartileAnalytics(__typename=" + this.__typename + ", uisPrimeClientSideAnalytics=" + this.uisPrimeClientSideAnalytics + ")";
        }
    }

    /* compiled from: SponsoredContentVideo.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"La30/h$k;", "", "", "__typename", "Lke/p4;", "uri", "<init>", "(Ljava/lang/String;Lke/p4;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lke/p4;", "()Lke/p4;", "sponsored-content_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: a30.h$k, reason: from toString */
    public static final /* data */ class Thumbnail {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final Uri uri;

        public Thumbnail(@NotNull String __typename, @NotNull Uri uri) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(uri, "uri");
            this.__typename = __typename;
            this.uri = uri;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final Uri getUri() {
            return this.uri;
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
            if (!(other instanceof Thumbnail)) {
                return false;
            }
            Thumbnail thumbnail = (Thumbnail) other;
            return Intrinsics.m123810e(this.__typename, thumbnail.__typename) && Intrinsics.m123810e(this.uri, thumbnail.uri);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.uri.hashCode();
        }

        @NotNull
        public String toString() {
            return "Thumbnail(__typename=" + this.__typename + ", uri=" + this.uri + ")";
        }
    }

    /* compiled from: SponsoredContentVideo.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"La30/h$l;", "", "", "__typename", "Lke/m4;", "uisPrimeClientSideAnalytics", "<init>", "(Ljava/lang/String;Lke/m4;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lke/m4;", "()Lke/m4;", "sponsored-content_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: a30.h$l, reason: from toString */
    public static final /* data */ class UnmuteAnalytics {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final UisPrimeClientSideAnalytics uisPrimeClientSideAnalytics;

        public UnmuteAnalytics(@NotNull String __typename, @NotNull UisPrimeClientSideAnalytics uisPrimeClientSideAnalytics) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(uisPrimeClientSideAnalytics, "uisPrimeClientSideAnalytics");
            this.__typename = __typename;
            this.uisPrimeClientSideAnalytics = uisPrimeClientSideAnalytics;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final UisPrimeClientSideAnalytics getUisPrimeClientSideAnalytics() {
            return this.uisPrimeClientSideAnalytics;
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
            if (!(other instanceof UnmuteAnalytics)) {
                return false;
            }
            UnmuteAnalytics unmuteAnalytics = (UnmuteAnalytics) other;
            return Intrinsics.m123810e(this.__typename, unmuteAnalytics.__typename) && Intrinsics.m123810e(this.uisPrimeClientSideAnalytics, unmuteAnalytics.uisPrimeClientSideAnalytics);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.uisPrimeClientSideAnalytics.hashCode();
        }

        @NotNull
        public String toString() {
            return "UnmuteAnalytics(__typename=" + this.__typename + ", uisPrimeClientSideAnalytics=" + this.uisPrimeClientSideAnalytics + ")";
        }
    }

    /* compiled from: SponsoredContentVideo.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"La30/h$m;", "", "", "__typename", "Lke/p4;", "uri", "<init>", "(Ljava/lang/String;Lke/p4;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lke/p4;", "()Lke/p4;", "sponsored-content_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: a30.h$m, reason: from toString */
    public static final /* data */ class Url {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final Uri uri;

        public Url(@NotNull String __typename, @NotNull Uri uri) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(uri, "uri");
            this.__typename = __typename;
            this.uri = uri;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final Uri getUri() {
            return this.uri;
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
            if (!(other instanceof Url)) {
                return false;
            }
            Url url = (Url) other;
            return Intrinsics.m123810e(this.__typename, url.__typename) && Intrinsics.m123810e(this.uri, url.uri);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.uri.hashCode();
        }

        @NotNull
        public String toString() {
            return "Url(__typename=" + this.__typename + ", uri=" + this.uri + ")";
        }
    }

    /* compiled from: SponsoredContentVideo.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"La30/h$n;", "", "", "__typename", "La30/s0;", "videoResource", "<init>", "(Ljava/lang/String;La30/s0;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "La30/s0;", "()La30/s0;", "sponsored-content_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: a30.h$n, reason: from toString */
    public static final /* data */ class VerticalVideo {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final VideoResource videoResource;

        public VerticalVideo(@NotNull String __typename, @NotNull VideoResource videoResource) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(videoResource, "videoResource");
            this.__typename = __typename;
            this.videoResource = videoResource;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final VideoResource getVideoResource() {
            return this.videoResource;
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
            if (!(other instanceof VerticalVideo)) {
                return false;
            }
            VerticalVideo verticalVideo = (VerticalVideo) other;
            return Intrinsics.m123810e(this.__typename, verticalVideo.__typename) && Intrinsics.m123810e(this.videoResource, verticalVideo.videoResource);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.videoResource.hashCode();
        }

        @NotNull
        public String toString() {
            return "VerticalVideo(__typename=" + this.__typename + ", videoResource=" + this.videoResource + ")";
        }
    }

    /* compiled from: SponsoredContentVideo.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"La30/h$o;", "", "", "__typename", "La30/q0;", "videoAnalyticsPayload", "<init>", "(Ljava/lang/String;La30/q0;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "La30/q0;", "()La30/q0;", "sponsored-content_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: a30.h$o, reason: from toString */
    public static final /* data */ class VideoAnalyticsPayload {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final a30.VideoAnalyticsPayload videoAnalyticsPayload;

        public VideoAnalyticsPayload(@NotNull String __typename, @NotNull a30.VideoAnalyticsPayload videoAnalyticsPayload) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(videoAnalyticsPayload, "videoAnalyticsPayload");
            this.__typename = __typename;
            this.videoAnalyticsPayload = videoAnalyticsPayload;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final a30.VideoAnalyticsPayload getVideoAnalyticsPayload() {
            return this.videoAnalyticsPayload;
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
            if (!(other instanceof VideoAnalyticsPayload)) {
                return false;
            }
            VideoAnalyticsPayload videoAnalyticsPayload = (VideoAnalyticsPayload) other;
            return Intrinsics.m123810e(this.__typename, videoAnalyticsPayload.__typename) && Intrinsics.m123810e(this.videoAnalyticsPayload, videoAnalyticsPayload.videoAnalyticsPayload);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.videoAnalyticsPayload.hashCode();
        }

        @NotNull
        public String toString() {
            return "VideoAnalyticsPayload(__typename=" + this.__typename + ", videoAnalyticsPayload=" + this.videoAnalyticsPayload + ")";
        }
    }

    /* compiled from: SponsoredContentVideo.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"La30/h$p;", "", "", "__typename", "Lke/m4;", "uisPrimeClientSideAnalytics", "<init>", "(Ljava/lang/String;Lke/m4;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lke/m4;", "()Lke/m4;", "sponsored-content_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: a30.h$p, reason: from toString */
    public static final /* data */ class VideoBufferingAnalytics {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final UisPrimeClientSideAnalytics uisPrimeClientSideAnalytics;

        public VideoBufferingAnalytics(@NotNull String __typename, @NotNull UisPrimeClientSideAnalytics uisPrimeClientSideAnalytics) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(uisPrimeClientSideAnalytics, "uisPrimeClientSideAnalytics");
            this.__typename = __typename;
            this.uisPrimeClientSideAnalytics = uisPrimeClientSideAnalytics;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final UisPrimeClientSideAnalytics getUisPrimeClientSideAnalytics() {
            return this.uisPrimeClientSideAnalytics;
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
            if (!(other instanceof VideoBufferingAnalytics)) {
                return false;
            }
            VideoBufferingAnalytics videoBufferingAnalytics = (VideoBufferingAnalytics) other;
            return Intrinsics.m123810e(this.__typename, videoBufferingAnalytics.__typename) && Intrinsics.m123810e(this.uisPrimeClientSideAnalytics, videoBufferingAnalytics.uisPrimeClientSideAnalytics);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.uisPrimeClientSideAnalytics.hashCode();
        }

        @NotNull
        public String toString() {
            return "VideoBufferingAnalytics(__typename=" + this.__typename + ", uisPrimeClientSideAnalytics=" + this.uisPrimeClientSideAnalytics + ")";
        }
    }

    /* compiled from: SponsoredContentVideo.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"La30/h$q;", "", "", "__typename", "Lke/m4;", "uisPrimeClientSideAnalytics", "<init>", "(Ljava/lang/String;Lke/m4;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lke/m4;", "()Lke/m4;", "sponsored-content_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: a30.h$q, reason: from toString */
    public static final /* data */ class VideoCompleteAnalytics {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final UisPrimeClientSideAnalytics uisPrimeClientSideAnalytics;

        public VideoCompleteAnalytics(@NotNull String __typename, @NotNull UisPrimeClientSideAnalytics uisPrimeClientSideAnalytics) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(uisPrimeClientSideAnalytics, "uisPrimeClientSideAnalytics");
            this.__typename = __typename;
            this.uisPrimeClientSideAnalytics = uisPrimeClientSideAnalytics;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final UisPrimeClientSideAnalytics getUisPrimeClientSideAnalytics() {
            return this.uisPrimeClientSideAnalytics;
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
            if (!(other instanceof VideoCompleteAnalytics)) {
                return false;
            }
            VideoCompleteAnalytics videoCompleteAnalytics = (VideoCompleteAnalytics) other;
            return Intrinsics.m123810e(this.__typename, videoCompleteAnalytics.__typename) && Intrinsics.m123810e(this.uisPrimeClientSideAnalytics, videoCompleteAnalytics.uisPrimeClientSideAnalytics);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.uisPrimeClientSideAnalytics.hashCode();
        }

        @NotNull
        public String toString() {
            return "VideoCompleteAnalytics(__typename=" + this.__typename + ", uisPrimeClientSideAnalytics=" + this.uisPrimeClientSideAnalytics + ")";
        }
    }

    /* compiled from: SponsoredContentVideo.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"La30/h$r;", "", "", "__typename", "Lke/m4;", "uisPrimeClientSideAnalytics", "<init>", "(Ljava/lang/String;Lke/m4;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lke/m4;", "()Lke/m4;", "sponsored-content_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: a30.h$r, reason: from toString */
    public static final /* data */ class ViewAnalytics {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final UisPrimeClientSideAnalytics uisPrimeClientSideAnalytics;

        public ViewAnalytics(@NotNull String __typename, @NotNull UisPrimeClientSideAnalytics uisPrimeClientSideAnalytics) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(uisPrimeClientSideAnalytics, "uisPrimeClientSideAnalytics");
            this.__typename = __typename;
            this.uisPrimeClientSideAnalytics = uisPrimeClientSideAnalytics;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final UisPrimeClientSideAnalytics getUisPrimeClientSideAnalytics() {
            return this.uisPrimeClientSideAnalytics;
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
            if (!(other instanceof ViewAnalytics)) {
                return false;
            }
            ViewAnalytics viewAnalytics = (ViewAnalytics) other;
            return Intrinsics.m123810e(this.__typename, viewAnalytics.__typename) && Intrinsics.m123810e(this.uisPrimeClientSideAnalytics, viewAnalytics.uisPrimeClientSideAnalytics);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.uisPrimeClientSideAnalytics.hashCode();
        }

        @NotNull
        public String toString() {
            return "ViewAnalytics(__typename=" + this.__typename + ", uisPrimeClientSideAnalytics=" + this.uisPrimeClientSideAnalytics + ")";
        }
    }

    public SponsoredContentVideo(@NotNull String description, Integer num, String str, String str2, @NotNull Url url, Link link, @NotNull Thumbnail thumbnail, FirstQuartileAnalytics firstQuartileAnalytics, MidpointAnalytics midpointAnalytics, MuteAnalytics muteAnalytics, ThirdQuartileAnalytics thirdQuartileAnalytics, UnmuteAnalytics unmuteAnalytics, VideoBufferingAnalytics videoBufferingAnalytics, VideoCompleteAnalytics videoCompleteAnalytics, ViewAnalytics viewAnalytics, VerticalVideo verticalVideo, HorizontalVideo horizontalVideo, Analytics1 analytics1, VideoAnalyticsPayload videoAnalyticsPayload, List<AudioDescription> list, List<ClosedCaption> list2) {
        Intrinsics.checkNotNullParameter(description, "description");
        Intrinsics.checkNotNullParameter(url, "url");
        Intrinsics.checkNotNullParameter(thumbnail, "thumbnail");
        this.description = description;
        this.previewDuration = num;
        this.videoAccessibility = str;
        this.volumeButtonAccessibility = str2;
        this.url = url;
        this.link = link;
        this.thumbnail = thumbnail;
        this.firstQuartileAnalytics = firstQuartileAnalytics;
        this.midpointAnalytics = midpointAnalytics;
        this.muteAnalytics = muteAnalytics;
        this.thirdQuartileAnalytics = thirdQuartileAnalytics;
        this.unmuteAnalytics = unmuteAnalytics;
        this.videoBufferingAnalytics = videoBufferingAnalytics;
        this.videoCompleteAnalytics = videoCompleteAnalytics;
        this.viewAnalytics = viewAnalytics;
        this.verticalVideo = verticalVideo;
        this.horizontalVideo = horizontalVideo;
        this.analytics = analytics1;
        this.videoAnalyticsPayload = videoAnalyticsPayload;
        this.audioDescriptions = list;
        this.closedCaptions = list2;
    }

    /* renamed from: a, reason: from getter */
    public final Analytics1 getAnalytics() {
        return this.analytics;
    }

    /* renamed from: b */
    public final List<AudioDescription> m433b() {
        return this.audioDescriptions;
    }

    /* renamed from: c */
    public final List<ClosedCaption> m434c() {
        return this.closedCaptions;
    }

    @NotNull
    /* renamed from: d, reason: from getter */
    public final String getDescription() {
        return this.description;
    }

    /* renamed from: e, reason: from getter */
    public final FirstQuartileAnalytics getFirstQuartileAnalytics() {
        return this.firstQuartileAnalytics;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof SponsoredContentVideo)) {
            return false;
        }
        SponsoredContentVideo sponsoredContentVideo = (SponsoredContentVideo) other;
        return Intrinsics.m123810e(this.description, sponsoredContentVideo.description) && Intrinsics.m123810e(this.previewDuration, sponsoredContentVideo.previewDuration) && Intrinsics.m123810e(this.videoAccessibility, sponsoredContentVideo.videoAccessibility) && Intrinsics.m123810e(this.volumeButtonAccessibility, sponsoredContentVideo.volumeButtonAccessibility) && Intrinsics.m123810e(this.url, sponsoredContentVideo.url) && Intrinsics.m123810e(this.link, sponsoredContentVideo.link) && Intrinsics.m123810e(this.thumbnail, sponsoredContentVideo.thumbnail) && Intrinsics.m123810e(this.firstQuartileAnalytics, sponsoredContentVideo.firstQuartileAnalytics) && Intrinsics.m123810e(this.midpointAnalytics, sponsoredContentVideo.midpointAnalytics) && Intrinsics.m123810e(this.muteAnalytics, sponsoredContentVideo.muteAnalytics) && Intrinsics.m123810e(this.thirdQuartileAnalytics, sponsoredContentVideo.thirdQuartileAnalytics) && Intrinsics.m123810e(this.unmuteAnalytics, sponsoredContentVideo.unmuteAnalytics) && Intrinsics.m123810e(this.videoBufferingAnalytics, sponsoredContentVideo.videoBufferingAnalytics) && Intrinsics.m123810e(this.videoCompleteAnalytics, sponsoredContentVideo.videoCompleteAnalytics) && Intrinsics.m123810e(this.viewAnalytics, sponsoredContentVideo.viewAnalytics) && Intrinsics.m123810e(this.verticalVideo, sponsoredContentVideo.verticalVideo) && Intrinsics.m123810e(this.horizontalVideo, sponsoredContentVideo.horizontalVideo) && Intrinsics.m123810e(this.analytics, sponsoredContentVideo.analytics) && Intrinsics.m123810e(this.videoAnalyticsPayload, sponsoredContentVideo.videoAnalyticsPayload) && Intrinsics.m123810e(this.audioDescriptions, sponsoredContentVideo.audioDescriptions) && Intrinsics.m123810e(this.closedCaptions, sponsoredContentVideo.closedCaptions);
    }

    /* renamed from: f, reason: from getter */
    public final HorizontalVideo getHorizontalVideo() {
        return this.horizontalVideo;
    }

    /* renamed from: g, reason: from getter */
    public final Link getLink() {
        return this.link;
    }

    /* renamed from: h, reason: from getter */
    public final MidpointAnalytics getMidpointAnalytics() {
        return this.midpointAnalytics;
    }

    public int hashCode() {
        int iHashCode = this.description.hashCode() * 31;
        Integer num = this.previewDuration;
        int iHashCode2 = (iHashCode + (num == null ? 0 : num.hashCode())) * 31;
        String str = this.videoAccessibility;
        int iHashCode3 = (iHashCode2 + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.volumeButtonAccessibility;
        int iHashCode4 = (((iHashCode3 + (str2 == null ? 0 : str2.hashCode())) * 31) + this.url.hashCode()) * 31;
        Link link = this.link;
        int iHashCode5 = (((iHashCode4 + (link == null ? 0 : link.hashCode())) * 31) + this.thumbnail.hashCode()) * 31;
        FirstQuartileAnalytics firstQuartileAnalytics = this.firstQuartileAnalytics;
        int iHashCode6 = (iHashCode5 + (firstQuartileAnalytics == null ? 0 : firstQuartileAnalytics.hashCode())) * 31;
        MidpointAnalytics midpointAnalytics = this.midpointAnalytics;
        int iHashCode7 = (iHashCode6 + (midpointAnalytics == null ? 0 : midpointAnalytics.hashCode())) * 31;
        MuteAnalytics muteAnalytics = this.muteAnalytics;
        int iHashCode8 = (iHashCode7 + (muteAnalytics == null ? 0 : muteAnalytics.hashCode())) * 31;
        ThirdQuartileAnalytics thirdQuartileAnalytics = this.thirdQuartileAnalytics;
        int iHashCode9 = (iHashCode8 + (thirdQuartileAnalytics == null ? 0 : thirdQuartileAnalytics.hashCode())) * 31;
        UnmuteAnalytics unmuteAnalytics = this.unmuteAnalytics;
        int iHashCode10 = (iHashCode9 + (unmuteAnalytics == null ? 0 : unmuteAnalytics.hashCode())) * 31;
        VideoBufferingAnalytics videoBufferingAnalytics = this.videoBufferingAnalytics;
        int iHashCode11 = (iHashCode10 + (videoBufferingAnalytics == null ? 0 : videoBufferingAnalytics.hashCode())) * 31;
        VideoCompleteAnalytics videoCompleteAnalytics = this.videoCompleteAnalytics;
        int iHashCode12 = (iHashCode11 + (videoCompleteAnalytics == null ? 0 : videoCompleteAnalytics.hashCode())) * 31;
        ViewAnalytics viewAnalytics = this.viewAnalytics;
        int iHashCode13 = (iHashCode12 + (viewAnalytics == null ? 0 : viewAnalytics.hashCode())) * 31;
        VerticalVideo verticalVideo = this.verticalVideo;
        int iHashCode14 = (iHashCode13 + (verticalVideo == null ? 0 : verticalVideo.hashCode())) * 31;
        HorizontalVideo horizontalVideo = this.horizontalVideo;
        int iHashCode15 = (iHashCode14 + (horizontalVideo == null ? 0 : horizontalVideo.hashCode())) * 31;
        Analytics1 analytics1 = this.analytics;
        int iHashCode16 = (iHashCode15 + (analytics1 == null ? 0 : analytics1.hashCode())) * 31;
        VideoAnalyticsPayload videoAnalyticsPayload = this.videoAnalyticsPayload;
        int iHashCode17 = (iHashCode16 + (videoAnalyticsPayload == null ? 0 : videoAnalyticsPayload.hashCode())) * 31;
        List<AudioDescription> list = this.audioDescriptions;
        int iHashCode18 = (iHashCode17 + (list == null ? 0 : list.hashCode())) * 31;
        List<ClosedCaption> list2 = this.closedCaptions;
        return iHashCode18 + (list2 != null ? list2.hashCode() : 0);
    }

    /* renamed from: i, reason: from getter */
    public final MuteAnalytics getMuteAnalytics() {
        return this.muteAnalytics;
    }

    /* renamed from: j, reason: from getter */
    public final Integer getPreviewDuration() {
        return this.previewDuration;
    }

    /* renamed from: k, reason: from getter */
    public final ThirdQuartileAnalytics getThirdQuartileAnalytics() {
        return this.thirdQuartileAnalytics;
    }

    @NotNull
    /* renamed from: l, reason: from getter */
    public final Thumbnail getThumbnail() {
        return this.thumbnail;
    }

    /* renamed from: m, reason: from getter */
    public final UnmuteAnalytics getUnmuteAnalytics() {
        return this.unmuteAnalytics;
    }

    @NotNull
    /* renamed from: n, reason: from getter */
    public final Url getUrl() {
        return this.url;
    }

    /* renamed from: o, reason: from getter */
    public final VerticalVideo getVerticalVideo() {
        return this.verticalVideo;
    }

    /* renamed from: p, reason: from getter */
    public final String getVideoAccessibility() {
        return this.videoAccessibility;
    }

    /* renamed from: q, reason: from getter */
    public final VideoAnalyticsPayload getVideoAnalyticsPayload() {
        return this.videoAnalyticsPayload;
    }

    /* renamed from: r, reason: from getter */
    public final VideoBufferingAnalytics getVideoBufferingAnalytics() {
        return this.videoBufferingAnalytics;
    }

    /* renamed from: s, reason: from getter */
    public final VideoCompleteAnalytics getVideoCompleteAnalytics() {
        return this.videoCompleteAnalytics;
    }

    /* renamed from: t, reason: from getter */
    public final ViewAnalytics getViewAnalytics() {
        return this.viewAnalytics;
    }

    @NotNull
    public String toString() {
        return "SponsoredContentVideo(description=" + this.description + ", previewDuration=" + this.previewDuration + ", videoAccessibility=" + this.videoAccessibility + ", volumeButtonAccessibility=" + this.volumeButtonAccessibility + ", url=" + this.url + ", link=" + this.link + ", thumbnail=" + this.thumbnail + ", firstQuartileAnalytics=" + this.firstQuartileAnalytics + ", midpointAnalytics=" + this.midpointAnalytics + ", muteAnalytics=" + this.muteAnalytics + ", thirdQuartileAnalytics=" + this.thirdQuartileAnalytics + ", unmuteAnalytics=" + this.unmuteAnalytics + ", videoBufferingAnalytics=" + this.videoBufferingAnalytics + ", videoCompleteAnalytics=" + this.videoCompleteAnalytics + ", viewAnalytics=" + this.viewAnalytics + ", verticalVideo=" + this.verticalVideo + ", horizontalVideo=" + this.horizontalVideo + ", analytics=" + this.analytics + ", videoAnalyticsPayload=" + this.videoAnalyticsPayload + ", audioDescriptions=" + this.audioDescriptions + ", closedCaptions=" + this.closedCaptions + ")";
    }

    /* renamed from: u, reason: from getter */
    public final String getVolumeButtonAccessibility() {
        return this.volumeButtonAccessibility;
    }
}
