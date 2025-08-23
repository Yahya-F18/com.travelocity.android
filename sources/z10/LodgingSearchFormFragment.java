package z10;

import com.expedia.analytics.clickstream.ClickstreamConstants;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import l10.EGDSErrorSummaryFragment;
import l10.EGDSSearchFormButtonFragment;
import l10.EGDSSearchFormElementFragment;
import l10.EGDSSearchPlaybackFragment;
import ma.InterfaceC46486m0;
import n10.SearchLocationFragment;
import org.jetbrains.annotations.NotNull;

/* compiled from: LodgingSearchFormFragment.kt */
@Metadata(m122959d1 = {"\u0000n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b'\b\u0087\b\u0018\u00002\u00020\u0001:\u000b(,.1&*7?:=4Bu\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0007\u0012\b\u0010\n\u001a\u0004\u0018\u00010\t\u0012\b\u0010\f\u001a\u0004\u0018\u00010\u000b\u0012\u0006\u0010\u000e\u001a\u00020\r\u0012\b\u0010\u0010\u001a\u0004\u0018\u00010\u000f\u0012\b\u0010\u0012\u001a\u0004\u0018\u00010\u0011\u0012\b\u0010\u0014\u001a\u0004\u0018\u00010\u0013\u0012\b\u0010\u0016\u001a\u0004\u0018\u00010\u0015\u0012\b\u0010\u0018\u001a\u0004\u0018\u00010\u0017¢\u0006\u0004\b\u0019\u0010\u001aJ\u0010\u0010\u001c\u001a\u00020\u001bHÖ\u0001¢\u0006\u0004\b\u001c\u0010\u001dJ\u0010\u0010\u001f\u001a\u00020\u001eHÖ\u0001¢\u0006\u0004\b\u001f\u0010 J\u001a\u0010$\u001a\u00020#2\b\u0010\"\u001a\u0004\u0018\u00010!HÖ\u0003¢\u0006\u0004\b$\u0010%R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b&\u0010'\u001a\u0004\b(\u0010)R\u001d\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006¢\u0006\f\n\u0004\b*\u0010+\u001a\u0004\b,\u0010-R\u0019\u0010\b\u001a\u0004\u0018\u00010\u00078\u0006¢\u0006\f\n\u0004\b.\u0010/\u001a\u0004\b.\u00100R\u0019\u0010\n\u001a\u0004\u0018\u00010\t8\u0006¢\u0006\f\n\u0004\b1\u00102\u001a\u0004\b1\u00103R\u0019\u0010\f\u001a\u0004\u0018\u00010\u000b8\u0006¢\u0006\f\n\u0004\b4\u00105\u001a\u0004\b&\u00106R\u0017\u0010\u000e\u001a\u00020\r8\u0006¢\u0006\f\n\u0004\b7\u00108\u001a\u0004\b*\u00109R\u0019\u0010\u0010\u001a\u0004\u0018\u00010\u000f8\u0006¢\u0006\f\n\u0004\b:\u0010;\u001a\u0004\b7\u0010<R\u0019\u0010\u0012\u001a\u0004\u0018\u00010\u00118\u0006¢\u0006\f\n\u0004\b=\u0010>\u001a\u0004\b?\u0010@R\u0019\u0010\u0014\u001a\u0004\u0018\u00010\u00138\u0006¢\u0006\f\n\u0004\bA\u0010B\u001a\u0004\b:\u0010CR\u0019\u0010\u0016\u001a\u0004\u0018\u00010\u00158\u0006¢\u0006\f\n\u0004\bD\u0010E\u001a\u0004\b=\u0010FR\u0019\u0010\u0018\u001a\u0004\u0018\u00010\u00178\u0006¢\u0006\f\n\u0004\bG\u0010H\u001a\u0004\b4\u0010I¨\u0006J"}, m122960d2 = {"Lz10/q;", "Lma/m0;", "Lz10/q$b;", "button", "", "Lz10/q$c;", "elements", "Lz10/q$f;", "playback", "Lz10/q$g;", ClickstreamConstants.SEARCH_CATEGORY, "Lz10/q$d;", "errorSummary", "Lz10/q$e;", "lodgingSearchFormInputIds", "Lz10/q$i;", "searchLocation", "Lz10/q$a;", "adaptExSuccessEvent", "Lz10/q$j;", "softPackages", "Lz10/q$k;", "valuePropMessage", "Lz10/q$h;", "searchFormAnalytics", "<init>", "(Lz10/q$b;Ljava/util/List;Lz10/q$f;Lz10/q$g;Lz10/q$d;Lz10/q$e;Lz10/q$i;Lz10/q$a;Lz10/q$j;Lz10/q$k;Lz10/q$h;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "d", "Lz10/q$b;", "b", "()Lz10/q$b;", "e", "Ljava/util/List;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "()Ljava/util/List;", PhoneLaunchActivity.TAG, "Lz10/q$f;", "()Lz10/q$f;", "g", "Lz10/q$g;", "()Lz10/q$g;", "h", "Lz10/q$d;", "()Lz10/q$d;", "i", "Lz10/q$e;", "()Lz10/q$e;", "j", "Lz10/q$i;", "()Lz10/q$i;", "k", "Lz10/q$a;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Lz10/q$a;", "l", "Lz10/q$j;", "()Lz10/q$j;", "m", "Lz10/q$k;", "()Lz10/q$k;", "n", "Lz10/q$h;", "()Lz10/q$h;", "search-tools_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: z10.q, reason: from toString */
/* loaded from: classes15.dex */
public final /* data */ class LodgingSearchFormFragment implements InterfaceC46486m0 {

    /* renamed from: d, reason: from kotlin metadata and from toString */
    @NotNull
    public final Button button;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    @NotNull
    public final List<Element> elements;

    /* renamed from: f, reason: from kotlin metadata and from toString */
    public final Playback playback;

    /* renamed from: g, reason: from kotlin metadata and from toString */
    public final Search search;

    /* renamed from: h, reason: from kotlin metadata and from toString */
    public final ErrorSummary errorSummary;

    /* renamed from: i, reason: from kotlin metadata and from toString */
    @NotNull
    public final LodgingSearchFormInputIds lodgingSearchFormInputIds;

    /* renamed from: j, reason: from kotlin metadata and from toString */
    public final SearchLocation searchLocation;

    /* renamed from: k, reason: from kotlin metadata and from toString */
    public final AdaptExSuccessEvent adaptExSuccessEvent;

    /* renamed from: l, reason: from kotlin metadata and from toString */
    public final SoftPackages softPackages;

    /* renamed from: m, reason: from kotlin metadata and from toString */
    public final ValuePropMessage valuePropMessage;

    /* renamed from: n, reason: from kotlin metadata and from toString */
    public final SearchFormAnalytics searchFormAnalytics;

    /* compiled from: LodgingSearchFormFragment.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lz10/q$a;", "", "", "__typename", "Lz10/i0;", "searchFormAdaptExSuccessEventFragment", "<init>", "(Ljava/lang/String;Lz10/i0;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lz10/i0;", "()Lz10/i0;", "search-tools_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: z10.q$a, reason: from toString */
    public static final /* data */ class AdaptExSuccessEvent {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final SearchFormAdaptExSuccessEventFragment searchFormAdaptExSuccessEventFragment;

        public AdaptExSuccessEvent(@NotNull String __typename, @NotNull SearchFormAdaptExSuccessEventFragment searchFormAdaptExSuccessEventFragment) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(searchFormAdaptExSuccessEventFragment, "searchFormAdaptExSuccessEventFragment");
            this.__typename = __typename;
            this.searchFormAdaptExSuccessEventFragment = searchFormAdaptExSuccessEventFragment;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final SearchFormAdaptExSuccessEventFragment getSearchFormAdaptExSuccessEventFragment() {
            return this.searchFormAdaptExSuccessEventFragment;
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
            if (!(other instanceof AdaptExSuccessEvent)) {
                return false;
            }
            AdaptExSuccessEvent adaptExSuccessEvent = (AdaptExSuccessEvent) other;
            return Intrinsics.m123810e(this.__typename, adaptExSuccessEvent.__typename) && Intrinsics.m123810e(this.searchFormAdaptExSuccessEventFragment, adaptExSuccessEvent.searchFormAdaptExSuccessEventFragment);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.searchFormAdaptExSuccessEventFragment.hashCode();
        }

        @NotNull
        public String toString() {
            return "AdaptExSuccessEvent(__typename=" + this.__typename + ", searchFormAdaptExSuccessEventFragment=" + this.searchFormAdaptExSuccessEventFragment + ")";
        }
    }

    /* compiled from: LodgingSearchFormFragment.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lz10/q$b;", "", "", "__typename", "Ll10/c0;", "eGDSSearchFormButtonFragment", "<init>", "(Ljava/lang/String;Ll10/c0;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Ll10/c0;", "()Ll10/c0;", "search-tools_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: z10.q$b, reason: from toString */
    public static final /* data */ class Button {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        public final EGDSSearchFormButtonFragment eGDSSearchFormButtonFragment;

        public Button(@NotNull String __typename, EGDSSearchFormButtonFragment eGDSSearchFormButtonFragment) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            this.__typename = __typename;
            this.eGDSSearchFormButtonFragment = eGDSSearchFormButtonFragment;
        }

        /* renamed from: a, reason: from getter */
        public final EGDSSearchFormButtonFragment getEGDSSearchFormButtonFragment() {
            return this.eGDSSearchFormButtonFragment;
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
            if (!(other instanceof Button)) {
                return false;
            }
            Button button = (Button) other;
            return Intrinsics.m123810e(this.__typename, button.__typename) && Intrinsics.m123810e(this.eGDSSearchFormButtonFragment, button.eGDSSearchFormButtonFragment);
        }

        public int hashCode() {
            int iHashCode = this.__typename.hashCode() * 31;
            EGDSSearchFormButtonFragment eGDSSearchFormButtonFragment = this.eGDSSearchFormButtonFragment;
            return iHashCode + (eGDSSearchFormButtonFragment == null ? 0 : eGDSSearchFormButtonFragment.hashCode());
        }

        @NotNull
        public String toString() {
            return "Button(__typename=" + this.__typename + ", eGDSSearchFormButtonFragment=" + this.eGDSSearchFormButtonFragment + ")";
        }
    }

    /* compiled from: LodgingSearchFormFragment.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lz10/q$c;", "", "", "__typename", "Ll10/h0;", "eGDSSearchFormElementFragment", "<init>", "(Ljava/lang/String;Ll10/h0;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Ll10/h0;", "()Ll10/h0;", "search-tools_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: z10.q$c, reason: from toString */
    public static final /* data */ class Element {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final EGDSSearchFormElementFragment eGDSSearchFormElementFragment;

        public Element(@NotNull String __typename, @NotNull EGDSSearchFormElementFragment eGDSSearchFormElementFragment) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(eGDSSearchFormElementFragment, "eGDSSearchFormElementFragment");
            this.__typename = __typename;
            this.eGDSSearchFormElementFragment = eGDSSearchFormElementFragment;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final EGDSSearchFormElementFragment getEGDSSearchFormElementFragment() {
            return this.eGDSSearchFormElementFragment;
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
            if (!(other instanceof Element)) {
                return false;
            }
            Element element = (Element) other;
            return Intrinsics.m123810e(this.__typename, element.__typename) && Intrinsics.m123810e(this.eGDSSearchFormElementFragment, element.eGDSSearchFormElementFragment);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.eGDSSearchFormElementFragment.hashCode();
        }

        @NotNull
        public String toString() {
            return "Element(__typename=" + this.__typename + ", eGDSSearchFormElementFragment=" + this.eGDSSearchFormElementFragment + ")";
        }
    }

    /* compiled from: LodgingSearchFormFragment.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lz10/q$d;", "", "", "__typename", "Ll10/j;", "eGDSErrorSummaryFragment", "<init>", "(Ljava/lang/String;Ll10/j;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Ll10/j;", "()Ll10/j;", "search-tools_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: z10.q$d, reason: from toString */
    public static final /* data */ class ErrorSummary {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final EGDSErrorSummaryFragment eGDSErrorSummaryFragment;

        public ErrorSummary(@NotNull String __typename, @NotNull EGDSErrorSummaryFragment eGDSErrorSummaryFragment) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(eGDSErrorSummaryFragment, "eGDSErrorSummaryFragment");
            this.__typename = __typename;
            this.eGDSErrorSummaryFragment = eGDSErrorSummaryFragment;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final EGDSErrorSummaryFragment getEGDSErrorSummaryFragment() {
            return this.eGDSErrorSummaryFragment;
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
            if (!(other instanceof ErrorSummary)) {
                return false;
            }
            ErrorSummary errorSummary = (ErrorSummary) other;
            return Intrinsics.m123810e(this.__typename, errorSummary.__typename) && Intrinsics.m123810e(this.eGDSErrorSummaryFragment, errorSummary.eGDSErrorSummaryFragment);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.eGDSErrorSummaryFragment.hashCode();
        }

        @NotNull
        public String toString() {
            return "ErrorSummary(__typename=" + this.__typename + ", eGDSErrorSummaryFragment=" + this.eGDSErrorSummaryFragment + ")";
        }
    }

    /* compiled from: LodgingSearchFormFragment.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lz10/q$e;", "", "", "__typename", "Lz10/d0;", "lodgingSearchFormInputIdsFragment", "<init>", "(Ljava/lang/String;Lz10/d0;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lz10/d0;", "()Lz10/d0;", "search-tools_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: z10.q$e, reason: from toString */
    public static final /* data */ class LodgingSearchFormInputIds {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final LodgingSearchFormInputIdsFragment lodgingSearchFormInputIdsFragment;

        public LodgingSearchFormInputIds(@NotNull String __typename, @NotNull LodgingSearchFormInputIdsFragment lodgingSearchFormInputIdsFragment) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(lodgingSearchFormInputIdsFragment, "lodgingSearchFormInputIdsFragment");
            this.__typename = __typename;
            this.lodgingSearchFormInputIdsFragment = lodgingSearchFormInputIdsFragment;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final LodgingSearchFormInputIdsFragment getLodgingSearchFormInputIdsFragment() {
            return this.lodgingSearchFormInputIdsFragment;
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
            if (!(other instanceof LodgingSearchFormInputIds)) {
                return false;
            }
            LodgingSearchFormInputIds lodgingSearchFormInputIds = (LodgingSearchFormInputIds) other;
            return Intrinsics.m123810e(this.__typename, lodgingSearchFormInputIds.__typename) && Intrinsics.m123810e(this.lodgingSearchFormInputIdsFragment, lodgingSearchFormInputIds.lodgingSearchFormInputIdsFragment);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.lodgingSearchFormInputIdsFragment.hashCode();
        }

        @NotNull
        public String toString() {
            return "LodgingSearchFormInputIds(__typename=" + this.__typename + ", lodgingSearchFormInputIdsFragment=" + this.lodgingSearchFormInputIdsFragment + ")";
        }
    }

    /* compiled from: LodgingSearchFormFragment.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lz10/q$f;", "", "", "__typename", "Ll10/v0;", "eGDSSearchPlaybackFragment", "<init>", "(Ljava/lang/String;Ll10/v0;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Ll10/v0;", "()Ll10/v0;", "search-tools_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: z10.q$f, reason: from toString */
    public static final /* data */ class Playback {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final EGDSSearchPlaybackFragment eGDSSearchPlaybackFragment;

        public Playback(@NotNull String __typename, @NotNull EGDSSearchPlaybackFragment eGDSSearchPlaybackFragment) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(eGDSSearchPlaybackFragment, "eGDSSearchPlaybackFragment");
            this.__typename = __typename;
            this.eGDSSearchPlaybackFragment = eGDSSearchPlaybackFragment;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final EGDSSearchPlaybackFragment getEGDSSearchPlaybackFragment() {
            return this.eGDSSearchPlaybackFragment;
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
            if (!(other instanceof Playback)) {
                return false;
            }
            Playback playback = (Playback) other;
            return Intrinsics.m123810e(this.__typename, playback.__typename) && Intrinsics.m123810e(this.eGDSSearchPlaybackFragment, playback.eGDSSearchPlaybackFragment);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.eGDSSearchPlaybackFragment.hashCode();
        }

        @NotNull
        public String toString() {
            return "Playback(__typename=" + this.__typename + ", eGDSSearchPlaybackFragment=" + this.eGDSSearchPlaybackFragment + ")";
        }
    }

    /* compiled from: LodgingSearchFormFragment.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lz10/q$g;", "", "", "__typename", "Ll10/c0;", "eGDSSearchFormButtonFragment", "<init>", "(Ljava/lang/String;Ll10/c0;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Ll10/c0;", "()Ll10/c0;", "search-tools_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: z10.q$g, reason: from toString */
    public static final /* data */ class Search {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        public final EGDSSearchFormButtonFragment eGDSSearchFormButtonFragment;

        public Search(@NotNull String __typename, EGDSSearchFormButtonFragment eGDSSearchFormButtonFragment) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            this.__typename = __typename;
            this.eGDSSearchFormButtonFragment = eGDSSearchFormButtonFragment;
        }

        /* renamed from: a, reason: from getter */
        public final EGDSSearchFormButtonFragment getEGDSSearchFormButtonFragment() {
            return this.eGDSSearchFormButtonFragment;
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
            if (!(other instanceof Search)) {
                return false;
            }
            Search search = (Search) other;
            return Intrinsics.m123810e(this.__typename, search.__typename) && Intrinsics.m123810e(this.eGDSSearchFormButtonFragment, search.eGDSSearchFormButtonFragment);
        }

        public int hashCode() {
            int iHashCode = this.__typename.hashCode() * 31;
            EGDSSearchFormButtonFragment eGDSSearchFormButtonFragment = this.eGDSSearchFormButtonFragment;
            return iHashCode + (eGDSSearchFormButtonFragment == null ? 0 : eGDSSearchFormButtonFragment.hashCode());
        }

        @NotNull
        public String toString() {
            return "Search(__typename=" + this.__typename + ", eGDSSearchFormButtonFragment=" + this.eGDSSearchFormButtonFragment + ")";
        }
    }

    /* compiled from: LodgingSearchFormFragment.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lz10/q$h;", "", "", "__typename", "Lz10/n;", "lodgingSearchFormAnalyticsFragment", "<init>", "(Ljava/lang/String;Lz10/n;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lz10/n;", "()Lz10/n;", "search-tools_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: z10.q$h, reason: from toString */
    public static final /* data */ class SearchFormAnalytics {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final LodgingSearchFormAnalyticsFragment lodgingSearchFormAnalyticsFragment;

        public SearchFormAnalytics(@NotNull String __typename, @NotNull LodgingSearchFormAnalyticsFragment lodgingSearchFormAnalyticsFragment) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(lodgingSearchFormAnalyticsFragment, "lodgingSearchFormAnalyticsFragment");
            this.__typename = __typename;
            this.lodgingSearchFormAnalyticsFragment = lodgingSearchFormAnalyticsFragment;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final LodgingSearchFormAnalyticsFragment getLodgingSearchFormAnalyticsFragment() {
            return this.lodgingSearchFormAnalyticsFragment;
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
            if (!(other instanceof SearchFormAnalytics)) {
                return false;
            }
            SearchFormAnalytics searchFormAnalytics = (SearchFormAnalytics) other;
            return Intrinsics.m123810e(this.__typename, searchFormAnalytics.__typename) && Intrinsics.m123810e(this.lodgingSearchFormAnalyticsFragment, searchFormAnalytics.lodgingSearchFormAnalyticsFragment);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.lodgingSearchFormAnalyticsFragment.hashCode();
        }

        @NotNull
        public String toString() {
            return "SearchFormAnalytics(__typename=" + this.__typename + ", lodgingSearchFormAnalyticsFragment=" + this.lodgingSearchFormAnalyticsFragment + ")";
        }
    }

    /* compiled from: LodgingSearchFormFragment.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lz10/q$i;", "", "", "__typename", "Ln10/a0;", "searchLocationFragment", "<init>", "(Ljava/lang/String;Ln10/a0;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Ln10/a0;", "()Ln10/a0;", "search-tools_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: z10.q$i, reason: from toString */
    public static final /* data */ class SearchLocation {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final SearchLocationFragment searchLocationFragment;

        public SearchLocation(@NotNull String __typename, @NotNull SearchLocationFragment searchLocationFragment) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(searchLocationFragment, "searchLocationFragment");
            this.__typename = __typename;
            this.searchLocationFragment = searchLocationFragment;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final SearchLocationFragment getSearchLocationFragment() {
            return this.searchLocationFragment;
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
            if (!(other instanceof SearchLocation)) {
                return false;
            }
            SearchLocation searchLocation = (SearchLocation) other;
            return Intrinsics.m123810e(this.__typename, searchLocation.__typename) && Intrinsics.m123810e(this.searchLocationFragment, searchLocation.searchLocationFragment);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.searchLocationFragment.hashCode();
        }

        @NotNull
        public String toString() {
            return "SearchLocation(__typename=" + this.__typename + ", searchLocationFragment=" + this.searchLocationFragment + ")";
        }
    }

    /* compiled from: LodgingSearchFormFragment.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lz10/q$j;", "", "", "__typename", "Lz10/p0;", "softPackagesFragment", "<init>", "(Ljava/lang/String;Lz10/p0;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lz10/p0;", "()Lz10/p0;", "search-tools_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: z10.q$j, reason: from toString */
    public static final /* data */ class SoftPackages {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final SoftPackagesFragment softPackagesFragment;

        public SoftPackages(@NotNull String __typename, @NotNull SoftPackagesFragment softPackagesFragment) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(softPackagesFragment, "softPackagesFragment");
            this.__typename = __typename;
            this.softPackagesFragment = softPackagesFragment;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final SoftPackagesFragment getSoftPackagesFragment() {
            return this.softPackagesFragment;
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
            if (!(other instanceof SoftPackages)) {
                return false;
            }
            SoftPackages softPackages = (SoftPackages) other;
            return Intrinsics.m123810e(this.__typename, softPackages.__typename) && Intrinsics.m123810e(this.softPackagesFragment, softPackages.softPackagesFragment);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.softPackagesFragment.hashCode();
        }

        @NotNull
        public String toString() {
            return "SoftPackages(__typename=" + this.__typename + ", softPackagesFragment=" + this.softPackagesFragment + ")";
        }
    }

    /* compiled from: LodgingSearchFormFragment.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lz10/q$k;", "", "", "__typename", "Lz10/l0;", "searchFormMessagingFragment", "<init>", "(Ljava/lang/String;Lz10/l0;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lz10/l0;", "()Lz10/l0;", "search-tools_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: z10.q$k, reason: from toString */
    public static final /* data */ class ValuePropMessage {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final SearchFormMessagingFragment searchFormMessagingFragment;

        public ValuePropMessage(@NotNull String __typename, @NotNull SearchFormMessagingFragment searchFormMessagingFragment) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(searchFormMessagingFragment, "searchFormMessagingFragment");
            this.__typename = __typename;
            this.searchFormMessagingFragment = searchFormMessagingFragment;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final SearchFormMessagingFragment getSearchFormMessagingFragment() {
            return this.searchFormMessagingFragment;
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
            if (!(other instanceof ValuePropMessage)) {
                return false;
            }
            ValuePropMessage valuePropMessage = (ValuePropMessage) other;
            return Intrinsics.m123810e(this.__typename, valuePropMessage.__typename) && Intrinsics.m123810e(this.searchFormMessagingFragment, valuePropMessage.searchFormMessagingFragment);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.searchFormMessagingFragment.hashCode();
        }

        @NotNull
        public String toString() {
            return "ValuePropMessage(__typename=" + this.__typename + ", searchFormMessagingFragment=" + this.searchFormMessagingFragment + ")";
        }
    }

    public LodgingSearchFormFragment(@NotNull Button button, @NotNull List<Element> elements, Playback playback, Search search, ErrorSummary errorSummary, @NotNull LodgingSearchFormInputIds lodgingSearchFormInputIds, SearchLocation searchLocation, AdaptExSuccessEvent adaptExSuccessEvent, SoftPackages softPackages, ValuePropMessage valuePropMessage, SearchFormAnalytics searchFormAnalytics) {
        Intrinsics.checkNotNullParameter(button, "button");
        Intrinsics.checkNotNullParameter(elements, "elements");
        Intrinsics.checkNotNullParameter(lodgingSearchFormInputIds, "lodgingSearchFormInputIds");
        this.button = button;
        this.elements = elements;
        this.playback = playback;
        this.search = search;
        this.errorSummary = errorSummary;
        this.lodgingSearchFormInputIds = lodgingSearchFormInputIds;
        this.searchLocation = searchLocation;
        this.adaptExSuccessEvent = adaptExSuccessEvent;
        this.softPackages = softPackages;
        this.valuePropMessage = valuePropMessage;
        this.searchFormAnalytics = searchFormAnalytics;
    }

    /* renamed from: a, reason: from getter */
    public final AdaptExSuccessEvent getAdaptExSuccessEvent() {
        return this.adaptExSuccessEvent;
    }

    @NotNull
    /* renamed from: b, reason: from getter */
    public final Button getButton() {
        return this.button;
    }

    @NotNull
    /* renamed from: c */
    public final List<Element> m271378c() {
        return this.elements;
    }

    /* renamed from: d, reason: from getter */
    public final ErrorSummary getErrorSummary() {
        return this.errorSummary;
    }

    @NotNull
    /* renamed from: e, reason: from getter */
    public final LodgingSearchFormInputIds getLodgingSearchFormInputIds() {
        return this.lodgingSearchFormInputIds;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof LodgingSearchFormFragment)) {
            return false;
        }
        LodgingSearchFormFragment lodgingSearchFormFragment = (LodgingSearchFormFragment) other;
        return Intrinsics.m123810e(this.button, lodgingSearchFormFragment.button) && Intrinsics.m123810e(this.elements, lodgingSearchFormFragment.elements) && Intrinsics.m123810e(this.playback, lodgingSearchFormFragment.playback) && Intrinsics.m123810e(this.search, lodgingSearchFormFragment.search) && Intrinsics.m123810e(this.errorSummary, lodgingSearchFormFragment.errorSummary) && Intrinsics.m123810e(this.lodgingSearchFormInputIds, lodgingSearchFormFragment.lodgingSearchFormInputIds) && Intrinsics.m123810e(this.searchLocation, lodgingSearchFormFragment.searchLocation) && Intrinsics.m123810e(this.adaptExSuccessEvent, lodgingSearchFormFragment.adaptExSuccessEvent) && Intrinsics.m123810e(this.softPackages, lodgingSearchFormFragment.softPackages) && Intrinsics.m123810e(this.valuePropMessage, lodgingSearchFormFragment.valuePropMessage) && Intrinsics.m123810e(this.searchFormAnalytics, lodgingSearchFormFragment.searchFormAnalytics);
    }

    /* renamed from: f, reason: from getter */
    public final Playback getPlayback() {
        return this.playback;
    }

    /* renamed from: g, reason: from getter */
    public final Search getSearch() {
        return this.search;
    }

    /* renamed from: h, reason: from getter */
    public final SearchFormAnalytics getSearchFormAnalytics() {
        return this.searchFormAnalytics;
    }

    public int hashCode() {
        int iHashCode = ((this.button.hashCode() * 31) + this.elements.hashCode()) * 31;
        Playback playback = this.playback;
        int iHashCode2 = (iHashCode + (playback == null ? 0 : playback.hashCode())) * 31;
        Search search = this.search;
        int iHashCode3 = (iHashCode2 + (search == null ? 0 : search.hashCode())) * 31;
        ErrorSummary errorSummary = this.errorSummary;
        int iHashCode4 = (((iHashCode3 + (errorSummary == null ? 0 : errorSummary.hashCode())) * 31) + this.lodgingSearchFormInputIds.hashCode()) * 31;
        SearchLocation searchLocation = this.searchLocation;
        int iHashCode5 = (iHashCode4 + (searchLocation == null ? 0 : searchLocation.hashCode())) * 31;
        AdaptExSuccessEvent adaptExSuccessEvent = this.adaptExSuccessEvent;
        int iHashCode6 = (iHashCode5 + (adaptExSuccessEvent == null ? 0 : adaptExSuccessEvent.hashCode())) * 31;
        SoftPackages softPackages = this.softPackages;
        int iHashCode7 = (iHashCode6 + (softPackages == null ? 0 : softPackages.hashCode())) * 31;
        ValuePropMessage valuePropMessage = this.valuePropMessage;
        int iHashCode8 = (iHashCode7 + (valuePropMessage == null ? 0 : valuePropMessage.hashCode())) * 31;
        SearchFormAnalytics searchFormAnalytics = this.searchFormAnalytics;
        return iHashCode8 + (searchFormAnalytics != null ? searchFormAnalytics.hashCode() : 0);
    }

    /* renamed from: i, reason: from getter */
    public final SearchLocation getSearchLocation() {
        return this.searchLocation;
    }

    /* renamed from: j, reason: from getter */
    public final SoftPackages getSoftPackages() {
        return this.softPackages;
    }

    /* renamed from: k, reason: from getter */
    public final ValuePropMessage getValuePropMessage() {
        return this.valuePropMessage;
    }

    @NotNull
    public String toString() {
        return "LodgingSearchFormFragment(button=" + this.button + ", elements=" + this.elements + ", playback=" + this.playback + ", search=" + this.search + ", errorSummary=" + this.errorSummary + ", lodgingSearchFormInputIds=" + this.lodgingSearchFormInputIds + ", searchLocation=" + this.searchLocation + ", adaptExSuccessEvent=" + this.adaptExSuccessEvent + ", softPackages=" + this.softPackages + ", valuePropMessage=" + this.valuePropMessage + ", searchFormAnalytics=" + this.searchFormAnalytics + ")";
    }
}
