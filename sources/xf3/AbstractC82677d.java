package xf3;

import bg3.ReshopTripData;
import com.expedia.bookings.data.sdui.SDUIUri;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import md0.BookingServicingChangeCriteriaInput;
import org.jetbrains.annotations.NotNull;

/* compiled from: ReshopAction.kt */
@Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b7\u0018\u00002\u00020\u0001:\b\u0006\t\n\u000b\f\r\u000e\u000fB\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003R\u001c\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u00048&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0006\u0010\u0007\u0082\u0001\b\u0010\u0011\u0012\u0013\u0014\u0015\u0016\u0017¨\u0006\u0018"}, m122960d2 = {"Lxf3/d;", "", "<init>", "()V", "", "Lxf3/e;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Ljava/util/List;", "analytics", "d", "b", "g", "h", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "e", PhoneLaunchActivity.TAG, "Lxf3/d$a;", "Lxf3/d$b;", "Lxf3/d$c;", "Lxf3/d$d;", "Lxf3/d$e;", "Lxf3/d$f;", "Lxf3/d$g;", "Lxf3/d$h;", "common_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: xf3.d */
/* loaded from: classes6.dex */
public abstract class AbstractC82677d {

    /* compiled from: ReshopAction.kt */
    @Metadata(m122959d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B!\u0012\u0010\b\u0002\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\t\u001a\u00020\u0005HÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u0011\u001a\u00020\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\u000eHÖ\u0003¢\u0006\u0004\b\u0011\u0010\u0012R\"\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0013\u0010\u0015R\u0017\u0010\u0006\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0016\u0010\n¨\u0006\u0018"}, m122960d2 = {"Lxf3/d$a;", "Lxf3/d;", "", "Lxf3/e;", "analytics", "", "deeplinkUrl", "<init>", "(Ljava/util/List;Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/util/List;", "()Ljava/util/List;", "b", "Ljava/lang/String;", "common_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: xf3.d$a, reason: from toString */
    public static final /* data */ class DeepLinkAction extends AbstractC82677d {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        public final List<ReshopAnalytics> analytics;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final String deeplinkUrl;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public DeepLinkAction(List<ReshopAnalytics> list, @NotNull String deeplinkUrl) {
            super(null);
            Intrinsics.checkNotNullParameter(deeplinkUrl, "deeplinkUrl");
            this.analytics = list;
            this.deeplinkUrl = deeplinkUrl;
        }

        @Override // xf3.AbstractC82677d
        /* renamed from: a */
        public List<ReshopAnalytics> mo261154a() {
            return this.analytics;
        }

        @NotNull
        /* renamed from: b, reason: from getter */
        public final String getDeeplinkUrl() {
            return this.deeplinkUrl;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof DeepLinkAction)) {
                return false;
            }
            DeepLinkAction deepLinkAction = (DeepLinkAction) other;
            return Intrinsics.m123810e(this.analytics, deepLinkAction.analytics) && Intrinsics.m123810e(this.deeplinkUrl, deepLinkAction.deeplinkUrl);
        }

        public int hashCode() {
            List<ReshopAnalytics> list = this.analytics;
            return ((list == null ? 0 : list.hashCode()) * 31) + this.deeplinkUrl.hashCode();
        }

        @NotNull
        public String toString() {
            return "DeepLinkAction(analytics=" + this.analytics + ", deeplinkUrl=" + this.deeplinkUrl + ")";
        }
    }

    /* compiled from: ReshopAction.kt */
    @Metadata(m122959d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\t\b\u0087\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u000e\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\r\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u001a\u0010\u0012\u001a\u00020\u00112\b\u0010\u0010\u001a\u0004\u0018\u00010\u000fHÖ\u0003¢\u0006\u0004\b\u0012\u0010\u0013R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017R\"\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u00048\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0016\u0010\u0018\u001a\u0004\b\u0014\u0010\u0019¨\u0006\u001a"}, m122960d2 = {"Lxf3/d$b;", "Lxf3/d;", "Lcom/expedia/bookings/data/sdui/SDUIUri;", "uri", "", "Lxf3/e;", "analytics", "<init>", "(Lcom/expedia/bookings/data/sdui/SDUIUri;Ljava/util/List;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lcom/expedia/bookings/data/sdui/SDUIUri;", "b", "()Lcom/expedia/bookings/data/sdui/SDUIUri;", "Ljava/util/List;", "()Ljava/util/List;", "common_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: xf3.d$b, reason: from toString */
    public static final /* data */ class LinkAction extends AbstractC82677d {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final SDUIUri uri;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        public final List<ReshopAnalytics> analytics;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public LinkAction(@NotNull SDUIUri uri, List<ReshopAnalytics> list) {
            super(null);
            Intrinsics.checkNotNullParameter(uri, "uri");
            this.uri = uri;
            this.analytics = list;
        }

        @Override // xf3.AbstractC82677d
        /* renamed from: a */
        public List<ReshopAnalytics> mo261154a() {
            return this.analytics;
        }

        @NotNull
        /* renamed from: b, reason: from getter */
        public final SDUIUri getUri() {
            return this.uri;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof LinkAction)) {
                return false;
            }
            LinkAction linkAction = (LinkAction) other;
            return Intrinsics.m123810e(this.uri, linkAction.uri) && Intrinsics.m123810e(this.analytics, linkAction.analytics);
        }

        public int hashCode() {
            int iHashCode = this.uri.hashCode() * 31;
            List<ReshopAnalytics> list = this.analytics;
            return iHashCode + (list == null ? 0 : list.hashCode());
        }

        @NotNull
        public String toString() {
            return "LinkAction(uri=" + this.uri + ", analytics=" + this.analytics + ")";
        }
    }

    /* compiled from: ReshopAction.kt */
    @Metadata(m122959d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u000e\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\b\u001a\u00020\u0007HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u0010\u001a\u00020\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\rHÖ\u0003¢\u0006\u0004\b\u0010\u0010\u0011R\"\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0012\u0010\u0014¨\u0006\u0015"}, m122960d2 = {"Lxf3/d$c;", "Lxf3/d;", "", "Lxf3/e;", "analytics", "<init>", "(Ljava/util/List;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/util/List;", "()Ljava/util/List;", "common_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: xf3.d$c, reason: from toString */
    public static final /* data */ class NavBackAction extends AbstractC82677d {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        public final List<ReshopAnalytics> analytics;

        public NavBackAction(List<ReshopAnalytics> list) {
            super(null);
            this.analytics = list;
        }

        @Override // xf3.AbstractC82677d
        /* renamed from: a */
        public List<ReshopAnalytics> mo261154a() {
            return this.analytics;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof NavBackAction) && Intrinsics.m123810e(this.analytics, ((NavBackAction) other).analytics);
        }

        public int hashCode() {
            List<ReshopAnalytics> list = this.analytics;
            if (list == null) {
                return 0;
            }
            return list.hashCode();
        }

        @NotNull
        public String toString() {
            return "NavBackAction(analytics=" + this.analytics + ")";
        }
    }

    /* compiled from: ReshopAction.kt */
    @Metadata(m122959d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u000e\b\u0087\b\u0018\u00002\u00020\u0001B7\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\u000e\u0010\n\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\b¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\r\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u0010\u001a\u00020\u000fHÖ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u001a\u0010\u0015\u001a\u00020\u00142\b\u0010\u0013\u001a\u0004\u0018\u00010\u0012HÖ\u0003¢\u0006\u0004\b\u0015\u0010\u0016R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0019\u0010\u000eR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u001a\u0010\u001cR\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\u001d\u0010\u001e\u001a\u0004\b\u001d\u0010\u001fR\"\u0010\n\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\b8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0019\u0010 \u001a\u0004\b\u0017\u0010!¨\u0006\""}, m122960d2 = {"Lxf3/d$d;", "Lxf3/d;", "", "view", "Lxf3/f;", "inputs", "Lbg3/c;", "tripData", "", "Lxf3/e;", "analytics", "<init>", "(Ljava/lang/String;Lxf3/f;Lbg3/c;Ljava/util/List;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "d", "b", "Lxf3/f;", "()Lxf3/f;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Lbg3/c;", "()Lbg3/c;", "Ljava/util/List;", "()Ljava/util/List;", "common_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: xf3.d$d, reason: from toString */
    public static final /* data */ class NavigateAction extends AbstractC82677d {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String view;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        public final ReshopInputs inputs;

        /* renamed from: c, reason: from kotlin metadata and from toString */
        public final ReshopTripData tripData;

        /* renamed from: d, reason: from kotlin metadata and from toString */
        public final List<ReshopAnalytics> analytics;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public NavigateAction(@NotNull String view, ReshopInputs reshopInputs, ReshopTripData reshopTripData, List<ReshopAnalytics> list) {
            super(null);
            Intrinsics.checkNotNullParameter(view, "view");
            this.view = view;
            this.inputs = reshopInputs;
            this.tripData = reshopTripData;
            this.analytics = list;
        }

        @Override // xf3.AbstractC82677d
        /* renamed from: a */
        public List<ReshopAnalytics> mo261154a() {
            return this.analytics;
        }

        /* renamed from: b, reason: from getter */
        public final ReshopInputs getInputs() {
            return this.inputs;
        }

        /* renamed from: c, reason: from getter */
        public final ReshopTripData getTripData() {
            return this.tripData;
        }

        @NotNull
        /* renamed from: d, reason: from getter */
        public final String getView() {
            return this.view;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof NavigateAction)) {
                return false;
            }
            NavigateAction navigateAction = (NavigateAction) other;
            return Intrinsics.m123810e(this.view, navigateAction.view) && Intrinsics.m123810e(this.inputs, navigateAction.inputs) && Intrinsics.m123810e(this.tripData, navigateAction.tripData) && Intrinsics.m123810e(this.analytics, navigateAction.analytics);
        }

        public int hashCode() {
            int iHashCode = this.view.hashCode() * 31;
            ReshopInputs reshopInputs = this.inputs;
            int iHashCode2 = (iHashCode + (reshopInputs == null ? 0 : reshopInputs.hashCode())) * 31;
            ReshopTripData reshopTripData = this.tripData;
            int iHashCode3 = (iHashCode2 + (reshopTripData == null ? 0 : reshopTripData.hashCode())) * 31;
            List<ReshopAnalytics> list = this.analytics;
            return iHashCode3 + (list != null ? list.hashCode() : 0);
        }

        @NotNull
        public String toString() {
            return "NavigateAction(view=" + this.view + ", inputs=" + this.inputs + ", tripData=" + this.tripData + ", analytics=" + this.analytics + ")";
        }
    }

    /* compiled from: ReshopAction.kt */
    @Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0087\b\u0018\u00002\u00020\u0001J\u0010\u0010\u0003\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0003\u0010\u0004J\u0010\u0010\u0006\u001a\u00020\u0005HÖ\u0001¢\u0006\u0004\b\u0006\u0010\u0007J\u001a\u0010\u000b\u001a\u00020\n2\b\u0010\t\u001a\u0004\u0018\u00010\bHÖ\u0003¢\u0006\u0004\b\u000b\u0010\fR\u0017\u0010\u0012\u001a\u00020\r8\u0006¢\u0006\f\n\u0004\b\u000e\u0010\u000f\u001a\u0004\b\u0010\u0010\u0011R\u0017\u0010\u0015\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u0013\u001a\u0004\b\u0014\u0010\u0004R\"\u0010\u001a\u001a\n\u0012\u0004\u0012\u00020\u0017\u0018\u00010\u00168\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0014\u0010\u0018\u001a\u0004\b\u000e\u0010\u0019¨\u0006\u001b"}, m122960d2 = {"Lxf3/d$e;", "Lxf3/d;", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "Lmd0/dp;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lmd0/dp;", "b", "()Lmd0/dp;", "input", "Ljava/lang/String;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "url", "", "Lxf3/e;", "Ljava/util/List;", "()Ljava/util/List;", "analytics", "common_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: xf3.d$e, reason: from toString */
    public static final /* data */ class RedirectAction extends AbstractC82677d {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final BookingServicingChangeCriteriaInput input;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final String url;

        /* renamed from: c, reason: from kotlin metadata and from toString */
        public final List<ReshopAnalytics> analytics;

        @Override // xf3.AbstractC82677d
        /* renamed from: a */
        public List<ReshopAnalytics> mo261154a() {
            return this.analytics;
        }

        @NotNull
        /* renamed from: b, reason: from getter */
        public final BookingServicingChangeCriteriaInput getInput() {
            return this.input;
        }

        @NotNull
        /* renamed from: c, reason: from getter */
        public final String getUrl() {
            return this.url;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof RedirectAction)) {
                return false;
            }
            RedirectAction redirectAction = (RedirectAction) other;
            return Intrinsics.m123810e(this.input, redirectAction.input) && Intrinsics.m123810e(this.url, redirectAction.url) && Intrinsics.m123810e(this.analytics, redirectAction.analytics);
        }

        public int hashCode() {
            int iHashCode = ((this.input.hashCode() * 31) + this.url.hashCode()) * 31;
            List<ReshopAnalytics> list = this.analytics;
            return iHashCode + (list == null ? 0 : list.hashCode());
        }

        @NotNull
        public String toString() {
            return "RedirectAction(input=" + this.input + ", url=" + this.url + ", analytics=" + this.analytics + ")";
        }
    }

    /* compiled from: ReshopAction.kt */
    @Metadata(m122959d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0006\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\"\u0010\n\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u00048\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\b\u0010\t¨\u0006\u000b"}, m122960d2 = {"Lxf3/d$f;", "Lxf3/d;", "<init>", "()V", "", "Lxf3/e;", "b", "Ljava/util/List;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Ljava/util/List;", "analytics", "common_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: xf3.d$f */
    public static final class f extends AbstractC82677d {

        /* renamed from: b, reason: from kotlin metadata */
        public static final List<ReshopAnalytics> analytics = null;

        /* renamed from: a */
        @NotNull
        public static final f f341342a = new f();

        /* renamed from: c */
        public static final int f341344c = 8;

        public f() {
            super(null);
        }

        @Override // xf3.AbstractC82677d
        /* renamed from: a */
        public List<ReshopAnalytics> mo261154a() {
            return analytics;
        }
    }

    /* compiled from: ReshopAction.kt */
    @Metadata(m122959d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0087\b\u0018\u00002\u00020\u0001J\u0010\u0010\u0003\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0003\u0010\u0004J\u0010\u0010\u0006\u001a\u00020\u0005HÖ\u0001¢\u0006\u0004\b\u0006\u0010\u0007J\u001a\u0010\u000b\u001a\u00020\n2\b\u0010\t\u001a\u0004\u0018\u00010\bHÖ\u0003¢\u0006\u0004\b\u000b\u0010\fR\u0017\u0010\u0010\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\r\u0010\u000e\u001a\u0004\b\u000f\u0010\u0004R\"\u0010\u0015\u001a\n\u0012\u0004\u0012\u00020\u0012\u0018\u00010\u00118\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u000f\u0010\u0013\u001a\u0004\b\r\u0010\u0014¨\u0006\u0016"}, m122960d2 = {"Lxf3/d$g;", "Lxf3/d;", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "url", "", "Lxf3/e;", "Ljava/util/List;", "()Ljava/util/List;", "analytics", "common_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: xf3.d$g, reason: from toString */
    public static final /* data */ class UrlAction extends AbstractC82677d {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String url;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        public final List<ReshopAnalytics> analytics;

        @Override // xf3.AbstractC82677d
        /* renamed from: a */
        public List<ReshopAnalytics> mo261154a() {
            return this.analytics;
        }

        @NotNull
        /* renamed from: b, reason: from getter */
        public final String getUrl() {
            return this.url;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof UrlAction)) {
                return false;
            }
            UrlAction urlAction = (UrlAction) other;
            return Intrinsics.m123810e(this.url, urlAction.url) && Intrinsics.m123810e(this.analytics, urlAction.analytics);
        }

        public int hashCode() {
            int iHashCode = this.url.hashCode() * 31;
            List<ReshopAnalytics> list = this.analytics;
            return iHashCode + (list == null ? 0 : list.hashCode());
        }

        @NotNull
        public String toString() {
            return "UrlAction(url=" + this.url + ", analytics=" + this.analytics + ")";
        }
    }

    /* compiled from: ReshopAction.kt */
    @Metadata(m122959d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0087\b\u0018\u00002\u00020\u0001J\u0010\u0010\u0003\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0003\u0010\u0004J\u0010\u0010\u0006\u001a\u00020\u0005HÖ\u0001¢\u0006\u0004\b\u0006\u0010\u0007J\u001a\u0010\u000b\u001a\u00020\n2\b\u0010\t\u001a\u0004\u0018\u00010\bHÖ\u0003¢\u0006\u0004\b\u000b\u0010\fR\u0017\u0010\u0010\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\r\u0010\u000e\u001a\u0004\b\u000f\u0010\u0004R\"\u0010\u0015\u001a\n\u0012\u0004\u0012\u00020\u0012\u0018\u00010\u00118\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u000f\u0010\u0013\u001a\u0004\b\r\u0010\u0014¨\u0006\u0016"}, m122960d2 = {"Lxf3/d$h;", "Lxf3/d;", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "uri", "", "Lxf3/e;", "Ljava/util/List;", "()Ljava/util/List;", "analytics", "common_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: xf3.d$h, reason: from toString */
    public static final /* data */ class WebViewCKOAction extends AbstractC82677d {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String uri;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        public final List<ReshopAnalytics> analytics;

        @Override // xf3.AbstractC82677d
        /* renamed from: a */
        public List<ReshopAnalytics> mo261154a() {
            return this.analytics;
        }

        @NotNull
        /* renamed from: b, reason: from getter */
        public final String getUri() {
            return this.uri;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof WebViewCKOAction)) {
                return false;
            }
            WebViewCKOAction webViewCKOAction = (WebViewCKOAction) other;
            return Intrinsics.m123810e(this.uri, webViewCKOAction.uri) && Intrinsics.m123810e(this.analytics, webViewCKOAction.analytics);
        }

        public int hashCode() {
            int iHashCode = this.uri.hashCode() * 31;
            List<ReshopAnalytics> list = this.analytics;
            return iHashCode + (list == null ? 0 : list.hashCode());
        }

        @NotNull
        public String toString() {
            return "WebViewCKOAction(uri=" + this.uri + ", analytics=" + this.analytics + ")";
        }
    }

    public /* synthetic */ AbstractC82677d(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    /* renamed from: a */
    public abstract List<ReshopAnalytics> mo261154a();

    public AbstractC82677d() {
    }
}
