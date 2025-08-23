package nu;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import ge.EgdsExpando;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import ma.InterfaceC46486m0;
import md0.vw1;
import org.jetbrains.annotations.NotNull;
import p390ku.InsurtechBenefitSection;
import p390ku.InsurtechButtonFragment;
import p390ku.InsurtechModuleHeading;
import p390ku.InsurtechResidencyModuleFragment;
import p390ku.InsurtechStandardLinkWrapper;
import p390ku.InsurtechTextWrapperElement;
import p390ku.UpfunnelInsurtechLink;

/* compiled from: InsurtechNudgeAcceptanceView.kt */
@Metadata(m122959d1 = {"\u0000h\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\"\b\u0086\b\u0018\u00002\u00020\u0001:\t&*(,/52$ABu\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\u000e\u0010\n\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\b\u0012\b\u0010\f\u001a\u0004\u0018\u00010\u000b\u0012\u0006\u0010\u000e\u001a\u00020\r\u0012\b\u0010\u0010\u001a\u0004\u0018\u00010\u000f\u0012\b\u0010\u0012\u001a\u0004\u0018\u00010\u0011\u0012\u000e\u0010\u0014\u001a\n\u0012\u0004\u0012\u00020\u0013\u0018\u00010\b\u0012\b\u0010\u0016\u001a\u0004\u0018\u00010\u0015¢\u0006\u0004\b\u0017\u0010\u0018J\u0010\u0010\u001a\u001a\u00020\u0019HÖ\u0001¢\u0006\u0004\b\u001a\u0010\u001bJ\u0010\u0010\u001d\u001a\u00020\u001cHÖ\u0001¢\u0006\u0004\b\u001d\u0010\u001eJ\u001a\u0010\"\u001a\u00020!2\b\u0010 \u001a\u0004\u0018\u00010\u001fHÖ\u0003¢\u0006\u0004\b\"\u0010#R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b$\u0010%\u001a\u0004\b&\u0010'R\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b(\u0010)\u001a\u0004\b*\u0010+R\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b,\u0010-\u001a\u0004\b(\u0010.R\u001f\u0010\n\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\b8\u0006¢\u0006\f\n\u0004\b/\u00100\u001a\u0004\b,\u00101R\u0019\u0010\f\u001a\u0004\u0018\u00010\u000b8\u0006¢\u0006\f\n\u0004\b2\u00103\u001a\u0004\b/\u00104R\u0017\u0010\u000e\u001a\u00020\r8\u0006¢\u0006\f\n\u0004\b5\u00106\u001a\u0004\b2\u00107R\u0019\u0010\u0010\u001a\u0004\u0018\u00010\u000f8\u0006¢\u0006\f\n\u0004\b8\u00109\u001a\u0004\b8\u0010:R\u0019\u0010\u0012\u001a\u0004\u0018\u00010\u00118\u0006¢\u0006\f\n\u0004\b;\u0010<\u001a\u0004\b5\u0010=R\u001f\u0010\u0014\u001a\n\u0012\u0004\u0012\u00020\u0013\u0018\u00010\b8\u0006¢\u0006\f\n\u0004\b>\u00100\u001a\u0004\b$\u00101R\u0019\u0010\u0016\u001a\u0004\u0018\u00010\u00158\u0006¢\u0006\f\n\u0004\b?\u0010@\u001a\u0004\bA\u0010B¨\u0006C"}, m122960d2 = {"Lnu/b1;", "Lma/m0;", "Lnu/b1$a;", "action", "Lnu/b1$b;", "benefits", "Lnu/b1$e;", "expando", "", "Lnu/b1$f;", "footer", "Lnu/b1$g;", "heading", "Lmd0/vw1;", "id", "Lnu/b1$i;", "residency", "Lnu/b1$h;", "link", "Lnu/b1$d;", "egClickStreamAnalytics", "Lnu/b1$c;", "clickableElement", "<init>", "(Lnu/b1$a;Lnu/b1$b;Lnu/b1$e;Ljava/util/List;Lnu/b1$g;Lmd0/vw1;Lnu/b1$i;Lnu/b1$h;Ljava/util/List;Lnu/b1$c;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "d", "Lnu/b1$a;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Lnu/b1$a;", "e", "Lnu/b1$b;", "b", "()Lnu/b1$b;", PhoneLaunchActivity.TAG, "Lnu/b1$e;", "()Lnu/b1$e;", "g", "Ljava/util/List;", "()Ljava/util/List;", "h", "Lnu/b1$g;", "()Lnu/b1$g;", "i", "Lmd0/vw1;", "()Lmd0/vw1;", "j", "Lnu/b1$i;", "()Lnu/b1$i;", "k", "Lnu/b1$h;", "()Lnu/b1$h;", "l", "m", "Lnu/b1$c;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "()Lnu/b1$c;", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: nu.b1, reason: from toString */
/* loaded from: classes15.dex */
public final /* data */ class InsurtechNudgeAcceptanceView implements InterfaceC46486m0 {

    /* renamed from: d, reason: from kotlin metadata and from toString */
    public final Action action;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    public final Benefits benefits;

    /* renamed from: f, reason: from kotlin metadata and from toString */
    public final Expando expando;

    /* renamed from: g, reason: from kotlin metadata and from toString */
    public final List<Footer> footer;

    /* renamed from: h, reason: from kotlin metadata and from toString */
    public final Heading heading;

    /* renamed from: i, reason: from kotlin metadata and from toString */
    @NotNull
    public final vw1 id;

    /* renamed from: j, reason: from kotlin metadata and from toString */
    public final Residency residency;

    /* renamed from: k, reason: from kotlin metadata and from toString */
    public final Link link;

    /* renamed from: l, reason: from kotlin metadata and from toString */
    public final List<EgClickStreamAnalytic> egClickStreamAnalytics;

    /* renamed from: m, reason: from kotlin metadata and from toString */
    public final ClickableElement clickableElement;

    /* compiled from: InsurtechNudgeAcceptanceView.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lnu/b1$a;", "", "", "__typename", "Lku/y0;", "insurtechButtonFragment", "<init>", "(Ljava/lang/String;Lku/y0;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lku/y0;", "()Lku/y0;", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: nu.b1$a, reason: from toString */
    public static final /* data */ class Action {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final InsurtechButtonFragment insurtechButtonFragment;

        public Action(@NotNull String __typename, @NotNull InsurtechButtonFragment insurtechButtonFragment) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(insurtechButtonFragment, "insurtechButtonFragment");
            this.__typename = __typename;
            this.insurtechButtonFragment = insurtechButtonFragment;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final InsurtechButtonFragment getInsurtechButtonFragment() {
            return this.insurtechButtonFragment;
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
            if (!(other instanceof Action)) {
                return false;
            }
            Action action = (Action) other;
            return Intrinsics.m123810e(this.__typename, action.__typename) && Intrinsics.m123810e(this.insurtechButtonFragment, action.insurtechButtonFragment);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.insurtechButtonFragment.hashCode();
        }

        @NotNull
        public String toString() {
            return "Action(__typename=" + this.__typename + ", insurtechButtonFragment=" + this.insurtechButtonFragment + ")";
        }
    }

    /* compiled from: InsurtechNudgeAcceptanceView.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lnu/b1$b;", "", "", "__typename", "Lku/u0;", "insurtechBenefitSection", "<init>", "(Ljava/lang/String;Lku/u0;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lku/u0;", "()Lku/u0;", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: nu.b1$b, reason: from toString */
    public static final /* data */ class Benefits {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final InsurtechBenefitSection insurtechBenefitSection;

        public Benefits(@NotNull String __typename, @NotNull InsurtechBenefitSection insurtechBenefitSection) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(insurtechBenefitSection, "insurtechBenefitSection");
            this.__typename = __typename;
            this.insurtechBenefitSection = insurtechBenefitSection;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final InsurtechBenefitSection getInsurtechBenefitSection() {
            return this.insurtechBenefitSection;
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
            if (!(other instanceof Benefits)) {
                return false;
            }
            Benefits benefits = (Benefits) other;
            return Intrinsics.m123810e(this.__typename, benefits.__typename) && Intrinsics.m123810e(this.insurtechBenefitSection, benefits.insurtechBenefitSection);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.insurtechBenefitSection.hashCode();
        }

        @NotNull
        public String toString() {
            return "Benefits(__typename=" + this.__typename + ", insurtechBenefitSection=" + this.insurtechBenefitSection + ")";
        }
    }

    /* compiled from: InsurtechNudgeAcceptanceView.kt */
    @Metadata(m122959d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u000b\b\u0086\b\u0018\u00002\u00020\u0001B#\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\r\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u001a\u0010\u0011\u001a\u00020\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u000bR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0016\u0010\u0018R\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0019\u001a\u0004\b\u0013\u0010\u001a¨\u0006\u001b"}, m122960d2 = {"Lnu/b1$c;", "", "", "__typename", "Lku/yb;", "upfunnelInsurtechLink", "Lku/y0;", "insurtechButtonFragment", "<init>", "(Ljava/lang/String;Lku/yb;Lku/y0;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "b", "Lku/yb;", "()Lku/yb;", "Lku/y0;", "()Lku/y0;", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: nu.b1$c, reason: from toString */
    public static final /* data */ class ClickableElement {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        public final UpfunnelInsurtechLink upfunnelInsurtechLink;

        /* renamed from: c, reason: from kotlin metadata and from toString */
        public final InsurtechButtonFragment insurtechButtonFragment;

        public ClickableElement(@NotNull String __typename, UpfunnelInsurtechLink upfunnelInsurtechLink, InsurtechButtonFragment insurtechButtonFragment) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            this.__typename = __typename;
            this.upfunnelInsurtechLink = upfunnelInsurtechLink;
            this.insurtechButtonFragment = insurtechButtonFragment;
        }

        /* renamed from: a, reason: from getter */
        public final InsurtechButtonFragment getInsurtechButtonFragment() {
            return this.insurtechButtonFragment;
        }

        /* renamed from: b, reason: from getter */
        public final UpfunnelInsurtechLink getUpfunnelInsurtechLink() {
            return this.upfunnelInsurtechLink;
        }

        @NotNull
        /* renamed from: c, reason: from getter */
        public final String get__typename() {
            return this.__typename;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof ClickableElement)) {
                return false;
            }
            ClickableElement clickableElement = (ClickableElement) other;
            return Intrinsics.m123810e(this.__typename, clickableElement.__typename) && Intrinsics.m123810e(this.upfunnelInsurtechLink, clickableElement.upfunnelInsurtechLink) && Intrinsics.m123810e(this.insurtechButtonFragment, clickableElement.insurtechButtonFragment);
        }

        public int hashCode() {
            int iHashCode = this.__typename.hashCode() * 31;
            UpfunnelInsurtechLink upfunnelInsurtechLink = this.upfunnelInsurtechLink;
            int iHashCode2 = (iHashCode + (upfunnelInsurtechLink == null ? 0 : upfunnelInsurtechLink.hashCode())) * 31;
            InsurtechButtonFragment insurtechButtonFragment = this.insurtechButtonFragment;
            return iHashCode2 + (insurtechButtonFragment != null ? insurtechButtonFragment.hashCode() : 0);
        }

        @NotNull
        public String toString() {
            return "ClickableElement(__typename=" + this.__typename + ", upfunnelInsurtechLink=" + this.upfunnelInsurtechLink + ", insurtechButtonFragment=" + this.insurtechButtonFragment + ")";
        }
    }

    /* compiled from: InsurtechNudgeAcceptanceView.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lnu/b1$d;", "", "", "__typename", "Lnu/r;", "insurtechClickstreamAnalyticsData", "<init>", "(Ljava/lang/String;Lnu/r;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lnu/r;", "()Lnu/r;", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: nu.b1$d, reason: from toString */
    public static final /* data */ class EgClickStreamAnalytic {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final InsurtechClickstreamAnalyticsData insurtechClickstreamAnalyticsData;

        public EgClickStreamAnalytic(@NotNull String __typename, @NotNull InsurtechClickstreamAnalyticsData insurtechClickstreamAnalyticsData) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(insurtechClickstreamAnalyticsData, "insurtechClickstreamAnalyticsData");
            this.__typename = __typename;
            this.insurtechClickstreamAnalyticsData = insurtechClickstreamAnalyticsData;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final InsurtechClickstreamAnalyticsData getInsurtechClickstreamAnalyticsData() {
            return this.insurtechClickstreamAnalyticsData;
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
            if (!(other instanceof EgClickStreamAnalytic)) {
                return false;
            }
            EgClickStreamAnalytic egClickStreamAnalytic = (EgClickStreamAnalytic) other;
            return Intrinsics.m123810e(this.__typename, egClickStreamAnalytic.__typename) && Intrinsics.m123810e(this.insurtechClickstreamAnalyticsData, egClickStreamAnalytic.insurtechClickstreamAnalyticsData);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.insurtechClickstreamAnalyticsData.hashCode();
        }

        @NotNull
        public String toString() {
            return "EgClickStreamAnalytic(__typename=" + this.__typename + ", insurtechClickstreamAnalyticsData=" + this.insurtechClickstreamAnalyticsData + ")";
        }
    }

    /* compiled from: InsurtechNudgeAcceptanceView.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lnu/b1$e;", "", "", "__typename", "Lge/y2;", "egdsExpando", "<init>", "(Ljava/lang/String;Lge/y2;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lge/y2;", "()Lge/y2;", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: nu.b1$e, reason: from toString */
    public static final /* data */ class Expando {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final EgdsExpando egdsExpando;

        public Expando(@NotNull String __typename, @NotNull EgdsExpando egdsExpando) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(egdsExpando, "egdsExpando");
            this.__typename = __typename;
            this.egdsExpando = egdsExpando;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final EgdsExpando getEgdsExpando() {
            return this.egdsExpando;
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
            if (!(other instanceof Expando)) {
                return false;
            }
            Expando expando = (Expando) other;
            return Intrinsics.m123810e(this.__typename, expando.__typename) && Intrinsics.m123810e(this.egdsExpando, expando.egdsExpando);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.egdsExpando.hashCode();
        }

        @NotNull
        public String toString() {
            return "Expando(__typename=" + this.__typename + ", egdsExpando=" + this.egdsExpando + ")";
        }
    }

    /* compiled from: InsurtechNudgeAcceptanceView.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lnu/b1$f;", "", "", "__typename", "Lku/xa;", "insurtechTextWrapperElement", "<init>", "(Ljava/lang/String;Lku/xa;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lku/xa;", "()Lku/xa;", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: nu.b1$f, reason: from toString */
    public static final /* data */ class Footer {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final InsurtechTextWrapperElement insurtechTextWrapperElement;

        public Footer(@NotNull String __typename, @NotNull InsurtechTextWrapperElement insurtechTextWrapperElement) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(insurtechTextWrapperElement, "insurtechTextWrapperElement");
            this.__typename = __typename;
            this.insurtechTextWrapperElement = insurtechTextWrapperElement;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final InsurtechTextWrapperElement getInsurtechTextWrapperElement() {
            return this.insurtechTextWrapperElement;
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
            if (!(other instanceof Footer)) {
                return false;
            }
            Footer footer = (Footer) other;
            return Intrinsics.m123810e(this.__typename, footer.__typename) && Intrinsics.m123810e(this.insurtechTextWrapperElement, footer.insurtechTextWrapperElement);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.insurtechTextWrapperElement.hashCode();
        }

        @NotNull
        public String toString() {
            return "Footer(__typename=" + this.__typename + ", insurtechTextWrapperElement=" + this.insurtechTextWrapperElement + ")";
        }
    }

    /* compiled from: InsurtechNudgeAcceptanceView.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lnu/b1$g;", "", "", "__typename", "Lku/x3;", "insurtechModuleHeading", "<init>", "(Ljava/lang/String;Lku/x3;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lku/x3;", "()Lku/x3;", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: nu.b1$g, reason: from toString */
    public static final /* data */ class Heading {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final InsurtechModuleHeading insurtechModuleHeading;

        public Heading(@NotNull String __typename, @NotNull InsurtechModuleHeading insurtechModuleHeading) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(insurtechModuleHeading, "insurtechModuleHeading");
            this.__typename = __typename;
            this.insurtechModuleHeading = insurtechModuleHeading;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final InsurtechModuleHeading getInsurtechModuleHeading() {
            return this.insurtechModuleHeading;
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
            if (!(other instanceof Heading)) {
                return false;
            }
            Heading heading = (Heading) other;
            return Intrinsics.m123810e(this.__typename, heading.__typename) && Intrinsics.m123810e(this.insurtechModuleHeading, heading.insurtechModuleHeading);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.insurtechModuleHeading.hashCode();
        }

        @NotNull
        public String toString() {
            return "Heading(__typename=" + this.__typename + ", insurtechModuleHeading=" + this.insurtechModuleHeading + ")";
        }
    }

    /* compiled from: InsurtechNudgeAcceptanceView.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lnu/b1$h;", "", "", "__typename", "Lku/o9;", "insurtechStandardLinkWrapper", "<init>", "(Ljava/lang/String;Lku/o9;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lku/o9;", "()Lku/o9;", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: nu.b1$h, reason: from toString */
    public static final /* data */ class Link {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final InsurtechStandardLinkWrapper insurtechStandardLinkWrapper;

        public Link(@NotNull String __typename, @NotNull InsurtechStandardLinkWrapper insurtechStandardLinkWrapper) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(insurtechStandardLinkWrapper, "insurtechStandardLinkWrapper");
            this.__typename = __typename;
            this.insurtechStandardLinkWrapper = insurtechStandardLinkWrapper;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final InsurtechStandardLinkWrapper getInsurtechStandardLinkWrapper() {
            return this.insurtechStandardLinkWrapper;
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
            if (!(other instanceof Link)) {
                return false;
            }
            Link link = (Link) other;
            return Intrinsics.m123810e(this.__typename, link.__typename) && Intrinsics.m123810e(this.insurtechStandardLinkWrapper, link.insurtechStandardLinkWrapper);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.insurtechStandardLinkWrapper.hashCode();
        }

        @NotNull
        public String toString() {
            return "Link(__typename=" + this.__typename + ", insurtechStandardLinkWrapper=" + this.insurtechStandardLinkWrapper + ")";
        }
    }

    /* compiled from: InsurtechNudgeAcceptanceView.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lnu/b1$i;", "", "", "__typename", "Lku/o6;", "insurtechResidencyModuleFragment", "<init>", "(Ljava/lang/String;Lku/o6;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lku/o6;", "()Lku/o6;", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: nu.b1$i, reason: from toString */
    public static final /* data */ class Residency {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final InsurtechResidencyModuleFragment insurtechResidencyModuleFragment;

        public Residency(@NotNull String __typename, @NotNull InsurtechResidencyModuleFragment insurtechResidencyModuleFragment) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(insurtechResidencyModuleFragment, "insurtechResidencyModuleFragment");
            this.__typename = __typename;
            this.insurtechResidencyModuleFragment = insurtechResidencyModuleFragment;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final InsurtechResidencyModuleFragment getInsurtechResidencyModuleFragment() {
            return this.insurtechResidencyModuleFragment;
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
            if (!(other instanceof Residency)) {
                return false;
            }
            Residency residency = (Residency) other;
            return Intrinsics.m123810e(this.__typename, residency.__typename) && Intrinsics.m123810e(this.insurtechResidencyModuleFragment, residency.insurtechResidencyModuleFragment);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.insurtechResidencyModuleFragment.hashCode();
        }

        @NotNull
        public String toString() {
            return "Residency(__typename=" + this.__typename + ", insurtechResidencyModuleFragment=" + this.insurtechResidencyModuleFragment + ")";
        }
    }

    public InsurtechNudgeAcceptanceView(Action action, Benefits benefits, Expando expando, List<Footer> list, Heading heading, @NotNull vw1 id4, Residency residency, Link link, List<EgClickStreamAnalytic> list2, ClickableElement clickableElement) {
        Intrinsics.checkNotNullParameter(id4, "id");
        this.action = action;
        this.benefits = benefits;
        this.expando = expando;
        this.footer = list;
        this.heading = heading;
        this.id = id4;
        this.residency = residency;
        this.link = link;
        this.egClickStreamAnalytics = list2;
        this.clickableElement = clickableElement;
    }

    /* renamed from: a, reason: from getter */
    public final Action getAction() {
        return this.action;
    }

    /* renamed from: b, reason: from getter */
    public final Benefits getBenefits() {
        return this.benefits;
    }

    /* renamed from: c, reason: from getter */
    public final ClickableElement getClickableElement() {
        return this.clickableElement;
    }

    /* renamed from: d */
    public final List<EgClickStreamAnalytic> m174886d() {
        return this.egClickStreamAnalytics;
    }

    /* renamed from: e, reason: from getter */
    public final Expando getExpando() {
        return this.expando;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof InsurtechNudgeAcceptanceView)) {
            return false;
        }
        InsurtechNudgeAcceptanceView insurtechNudgeAcceptanceView = (InsurtechNudgeAcceptanceView) other;
        return Intrinsics.m123810e(this.action, insurtechNudgeAcceptanceView.action) && Intrinsics.m123810e(this.benefits, insurtechNudgeAcceptanceView.benefits) && Intrinsics.m123810e(this.expando, insurtechNudgeAcceptanceView.expando) && Intrinsics.m123810e(this.footer, insurtechNudgeAcceptanceView.footer) && Intrinsics.m123810e(this.heading, insurtechNudgeAcceptanceView.heading) && this.id == insurtechNudgeAcceptanceView.id && Intrinsics.m123810e(this.residency, insurtechNudgeAcceptanceView.residency) && Intrinsics.m123810e(this.link, insurtechNudgeAcceptanceView.link) && Intrinsics.m123810e(this.egClickStreamAnalytics, insurtechNudgeAcceptanceView.egClickStreamAnalytics) && Intrinsics.m123810e(this.clickableElement, insurtechNudgeAcceptanceView.clickableElement);
    }

    /* renamed from: f */
    public final List<Footer> m174888f() {
        return this.footer;
    }

    /* renamed from: g, reason: from getter */
    public final Heading getHeading() {
        return this.heading;
    }

    @NotNull
    /* renamed from: h, reason: from getter */
    public final vw1 getId() {
        return this.id;
    }

    public int hashCode() {
        Action action = this.action;
        int iHashCode = (action == null ? 0 : action.hashCode()) * 31;
        Benefits benefits = this.benefits;
        int iHashCode2 = (iHashCode + (benefits == null ? 0 : benefits.hashCode())) * 31;
        Expando expando = this.expando;
        int iHashCode3 = (iHashCode2 + (expando == null ? 0 : expando.hashCode())) * 31;
        List<Footer> list = this.footer;
        int iHashCode4 = (iHashCode3 + (list == null ? 0 : list.hashCode())) * 31;
        Heading heading = this.heading;
        int iHashCode5 = (((iHashCode4 + (heading == null ? 0 : heading.hashCode())) * 31) + this.id.hashCode()) * 31;
        Residency residency = this.residency;
        int iHashCode6 = (iHashCode5 + (residency == null ? 0 : residency.hashCode())) * 31;
        Link link = this.link;
        int iHashCode7 = (iHashCode6 + (link == null ? 0 : link.hashCode())) * 31;
        List<EgClickStreamAnalytic> list2 = this.egClickStreamAnalytics;
        int iHashCode8 = (iHashCode7 + (list2 == null ? 0 : list2.hashCode())) * 31;
        ClickableElement clickableElement = this.clickableElement;
        return iHashCode8 + (clickableElement != null ? clickableElement.hashCode() : 0);
    }

    /* renamed from: i, reason: from getter */
    public final Link getLink() {
        return this.link;
    }

    /* renamed from: j, reason: from getter */
    public final Residency getResidency() {
        return this.residency;
    }

    @NotNull
    public String toString() {
        return "InsurtechNudgeAcceptanceView(action=" + this.action + ", benefits=" + this.benefits + ", expando=" + this.expando + ", footer=" + this.footer + ", heading=" + this.heading + ", id=" + this.id + ", residency=" + this.residency + ", link=" + this.link + ", egClickStreamAnalytics=" + this.egClickStreamAnalytics + ", clickableElement=" + this.clickableElement + ")";
    }
}
