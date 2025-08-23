package p378kc;

import com.bex.graphqlmodels.egds.fragment.Icon;
import com.expedia.bookings.growth.providers.GrowthMobileProviderImpl;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.DialogElement;
import com.expediagroup.p150ui.platform.mojo.protocol.model.IconElement;
import java.util.List;
import ke.Mark;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import ma.InterfaceC46486m0;
import org.jetbrains.annotations.NotNull;
import re.EgdsButtonFragment;

/* compiled from: AffiliatesInitiateAccountLinkSuccessResponse.kt */
@Metadata(m122959d1 = {"\u0000Z\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b#\b\u0087\b\u0018\u00002\u00020\u0001:\u000f,\"&1479<@A(.?$*B]\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\r\u001a\u00020\f\u0012\u0006\u0010\u000f\u001a\u00020\u000e\u0012\f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00110\u0010\u0012\u0006\u0010\u0014\u001a\u00020\u0013\u0012\u0006\u0010\u0015\u001a\u00020\u000e¢\u0006\u0004\b\u0016\u0010\u0017J\u0010\u0010\u0018\u001a\u00020\u000eHÖ\u0001¢\u0006\u0004\b\u0018\u0010\u0019J\u0010\u0010\u001b\u001a\u00020\u001aHÖ\u0001¢\u0006\u0004\b\u001b\u0010\u001cJ\u001a\u0010 \u001a\u00020\u001f2\b\u0010\u001e\u001a\u0004\u0018\u00010\u001dHÖ\u0003¢\u0006\u0004\b \u0010!R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\"\u0010#\u001a\u0004\b$\u0010%R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b&\u0010'\u001a\u0004\b(\u0010)R\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b*\u0010+\u001a\u0004\b,\u0010-R\u0017\u0010\t\u001a\u00020\b8\u0006¢\u0006\f\n\u0004\b.\u0010/\u001a\u0004\b\"\u00100R\u0017\u0010\u000b\u001a\u00020\n8\u0006¢\u0006\f\n\u0004\b1\u00102\u001a\u0004\b&\u00103R\u0017\u0010\r\u001a\u00020\f8\u0006¢\u0006\f\n\u0004\b4\u00105\u001a\u0004\b*\u00106R\u0017\u0010\u000f\u001a\u00020\u000e8\u0006¢\u0006\f\n\u0004\b7\u00108\u001a\u0004\b.\u0010\u0019R\u001d\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00110\u00108\u0006¢\u0006\f\n\u0004\b9\u0010:\u001a\u0004\b1\u0010;R\u0017\u0010\u0014\u001a\u00020\u00138\u0006¢\u0006\f\n\u0004\b<\u0010=\u001a\u0004\b4\u0010>R\u0017\u0010\u0015\u001a\u00020\u000e8\u0006¢\u0006\f\n\u0004\b?\u00108\u001a\u0004\b7\u0010\u0019¨\u0006B"}, m122960d2 = {"Lkc/wf;", "Lma/m0;", "Lkc/wf$c;", "affiliatesConnectionInfo", "Lkc/wf$d;", "affiliatesLogo", "Lkc/wf$e;", "brandLogo", "Lkc/wf$h;", "cancelButton", "Lkc/wf$i;", DialogElement.JSON_PROPERTY_CLOSE_ACTION, "Lkc/wf$j;", "connectButton", "", "heading", "", "Lkc/wf$k;", "impressionAnalytics", "Lkc/wf$l;", "linkingIcon", GrowthMobileProviderImpl.MESSAGE, "<init>", "(Lkc/wf$c;Lkc/wf$d;Lkc/wf$e;Lkc/wf$h;Lkc/wf$i;Lkc/wf$j;Ljava/lang/String;Ljava/util/List;Lkc/wf$l;Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "d", "Lkc/wf$c;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Lkc/wf$c;", "e", "Lkc/wf$d;", "b", "()Lkc/wf$d;", PhoneLaunchActivity.TAG, "Lkc/wf$e;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "()Lkc/wf$e;", "g", "Lkc/wf$h;", "()Lkc/wf$h;", "h", "Lkc/wf$i;", "()Lkc/wf$i;", "i", "Lkc/wf$j;", "()Lkc/wf$j;", "j", "Ljava/lang/String;", "k", "Ljava/util/List;", "()Ljava/util/List;", "l", "Lkc/wf$l;", "()Lkc/wf$l;", "m", "o", "n", "affiliate_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: kc.wf, reason: from toString */
/* loaded from: classes12.dex */
public final /* data */ class AffiliatesInitiateAccountLinkSuccessResponse implements InterfaceC46486m0 {

    /* renamed from: d, reason: from kotlin metadata and from toString */
    @NotNull
    public final AffiliatesConnectionInfo affiliatesConnectionInfo;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    @NotNull
    public final AffiliatesLogo affiliatesLogo;

    /* renamed from: f, reason: from kotlin metadata and from toString */
    @NotNull
    public final BrandLogo brandLogo;

    /* renamed from: g, reason: from kotlin metadata and from toString */
    @NotNull
    public final CancelButton cancelButton;

    /* renamed from: h, reason: from kotlin metadata and from toString */
    @NotNull
    public final CloseAction closeAction;

    /* renamed from: i, reason: from kotlin metadata and from toString */
    @NotNull
    public final ConnectButton connectButton;

    /* renamed from: j, reason: from kotlin metadata and from toString */
    @NotNull
    public final String heading;

    /* renamed from: k, reason: from kotlin metadata and from toString */
    @NotNull
    public final List<ImpressionAnalytic> impressionAnalytics;

    /* renamed from: l, reason: from kotlin metadata and from toString */
    @NotNull
    public final LinkingIcon linkingIcon;

    /* renamed from: m, reason: from kotlin metadata and from toString */
    @NotNull
    public final String message;

    /* compiled from: AffiliatesInitiateAccountLinkSuccessResponse.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lkc/wf$a;", "", "", "__typename", "Lkc/d3;", "affiliatesButtonAction", "<init>", "(Ljava/lang/String;Lkc/d3;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lkc/d3;", "()Lkc/d3;", "affiliate_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: kc.wf$a, reason: from toString */
    public static final /* data */ class Action1 {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final AffiliatesButtonAction affiliatesButtonAction;

        public Action1(@NotNull String __typename, @NotNull AffiliatesButtonAction affiliatesButtonAction) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(affiliatesButtonAction, "affiliatesButtonAction");
            this.__typename = __typename;
            this.affiliatesButtonAction = affiliatesButtonAction;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final AffiliatesButtonAction getAffiliatesButtonAction() {
            return this.affiliatesButtonAction;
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
            if (!(other instanceof Action1)) {
                return false;
            }
            Action1 action1 = (Action1) other;
            return Intrinsics.m123810e(this.__typename, action1.__typename) && Intrinsics.m123810e(this.affiliatesButtonAction, action1.affiliatesButtonAction);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.affiliatesButtonAction.hashCode();
        }

        @NotNull
        public String toString() {
            return "Action1(__typename=" + this.__typename + ", affiliatesButtonAction=" + this.affiliatesButtonAction + ")";
        }
    }

    /* compiled from: AffiliatesInitiateAccountLinkSuccessResponse.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lkc/wf$b;", "", "", "__typename", "Lkc/d3;", "affiliatesButtonAction", "<init>", "(Ljava/lang/String;Lkc/d3;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lkc/d3;", "()Lkc/d3;", "affiliate_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: kc.wf$b, reason: from toString */
    public static final /* data */ class Action {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final AffiliatesButtonAction affiliatesButtonAction;

        public Action(@NotNull String __typename, @NotNull AffiliatesButtonAction affiliatesButtonAction) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(affiliatesButtonAction, "affiliatesButtonAction");
            this.__typename = __typename;
            this.affiliatesButtonAction = affiliatesButtonAction;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final AffiliatesButtonAction getAffiliatesButtonAction() {
            return this.affiliatesButtonAction;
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
            return Intrinsics.m123810e(this.__typename, action.__typename) && Intrinsics.m123810e(this.affiliatesButtonAction, action.affiliatesButtonAction);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.affiliatesButtonAction.hashCode();
        }

        @NotNull
        public String toString() {
            return "Action(__typename=" + this.__typename + ", affiliatesButtonAction=" + this.affiliatesButtonAction + ")";
        }
    }

    /* compiled from: AffiliatesInitiateAccountLinkSuccessResponse.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lkc/wf$c;", "", "", "__typename", "Lkc/wf$o;", "onAffiliatesConnectionInfo", "<init>", "(Ljava/lang/String;Lkc/wf$o;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lkc/wf$o;", "()Lkc/wf$o;", "affiliate_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: kc.wf$c, reason: from toString */
    public static final /* data */ class AffiliatesConnectionInfo {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final OnAffiliatesConnectionInfo onAffiliatesConnectionInfo;

        public AffiliatesConnectionInfo(@NotNull String __typename, @NotNull OnAffiliatesConnectionInfo onAffiliatesConnectionInfo) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(onAffiliatesConnectionInfo, "onAffiliatesConnectionInfo");
            this.__typename = __typename;
            this.onAffiliatesConnectionInfo = onAffiliatesConnectionInfo;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final OnAffiliatesConnectionInfo getOnAffiliatesConnectionInfo() {
            return this.onAffiliatesConnectionInfo;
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
            if (!(other instanceof AffiliatesConnectionInfo)) {
                return false;
            }
            AffiliatesConnectionInfo affiliatesConnectionInfo = (AffiliatesConnectionInfo) other;
            return Intrinsics.m123810e(this.__typename, affiliatesConnectionInfo.__typename) && Intrinsics.m123810e(this.onAffiliatesConnectionInfo, affiliatesConnectionInfo.onAffiliatesConnectionInfo);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.onAffiliatesConnectionInfo.hashCode();
        }

        @NotNull
        public String toString() {
            return "AffiliatesConnectionInfo(__typename=" + this.__typename + ", onAffiliatesConnectionInfo=" + this.onAffiliatesConnectionInfo + ")";
        }
    }

    /* compiled from: AffiliatesInitiateAccountLinkSuccessResponse.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lkc/wf$d;", "", "", "__typename", "Lke/n2;", "mark", "<init>", "(Ljava/lang/String;Lke/n2;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lke/n2;", "()Lke/n2;", "affiliate_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: kc.wf$d, reason: from toString */
    public static final /* data */ class AffiliatesLogo {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final Mark mark;

        public AffiliatesLogo(@NotNull String __typename, @NotNull Mark mark) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(mark, "mark");
            this.__typename = __typename;
            this.mark = mark;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final Mark getMark() {
            return this.mark;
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
            if (!(other instanceof AffiliatesLogo)) {
                return false;
            }
            AffiliatesLogo affiliatesLogo = (AffiliatesLogo) other;
            return Intrinsics.m123810e(this.__typename, affiliatesLogo.__typename) && Intrinsics.m123810e(this.mark, affiliatesLogo.mark);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.mark.hashCode();
        }

        @NotNull
        public String toString() {
            return "AffiliatesLogo(__typename=" + this.__typename + ", mark=" + this.mark + ")";
        }
    }

    /* compiled from: AffiliatesInitiateAccountLinkSuccessResponse.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lkc/wf$e;", "", "", "__typename", "Lke/n2;", "mark", "<init>", "(Ljava/lang/String;Lke/n2;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lke/n2;", "()Lke/n2;", "affiliate_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: kc.wf$e, reason: from toString */
    public static final /* data */ class BrandLogo {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final Mark mark;

        public BrandLogo(@NotNull String __typename, @NotNull Mark mark) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(mark, "mark");
            this.__typename = __typename;
            this.mark = mark;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final Mark getMark() {
            return this.mark;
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
            if (!(other instanceof BrandLogo)) {
                return false;
            }
            BrandLogo brandLogo = (BrandLogo) other;
            return Intrinsics.m123810e(this.__typename, brandLogo.__typename) && Intrinsics.m123810e(this.mark, brandLogo.mark);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.mark.hashCode();
        }

        @NotNull
        public String toString() {
            return "BrandLogo(__typename=" + this.__typename + ", mark=" + this.mark + ")";
        }
    }

    /* compiled from: AffiliatesInitiateAccountLinkSuccessResponse.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lkc/wf$f;", "", "", "__typename", "Lre/os;", "egdsButtonFragment", "<init>", "(Ljava/lang/String;Lre/os;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lre/os;", "()Lre/os;", "affiliate_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: kc.wf$f, reason: from toString */
    public static final /* data */ class Button1 {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final EgdsButtonFragment egdsButtonFragment;

        public Button1(@NotNull String __typename, @NotNull EgdsButtonFragment egdsButtonFragment) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(egdsButtonFragment, "egdsButtonFragment");
            this.__typename = __typename;
            this.egdsButtonFragment = egdsButtonFragment;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final EgdsButtonFragment getEgdsButtonFragment() {
            return this.egdsButtonFragment;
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
            if (!(other instanceof Button1)) {
                return false;
            }
            Button1 button1 = (Button1) other;
            return Intrinsics.m123810e(this.__typename, button1.__typename) && Intrinsics.m123810e(this.egdsButtonFragment, button1.egdsButtonFragment);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.egdsButtonFragment.hashCode();
        }

        @NotNull
        public String toString() {
            return "Button1(__typename=" + this.__typename + ", egdsButtonFragment=" + this.egdsButtonFragment + ")";
        }
    }

    /* compiled from: AffiliatesInitiateAccountLinkSuccessResponse.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lkc/wf$g;", "", "", "__typename", "Lre/os;", "egdsButtonFragment", "<init>", "(Ljava/lang/String;Lre/os;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lre/os;", "()Lre/os;", "affiliate_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: kc.wf$g, reason: from toString */
    public static final /* data */ class Button {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final EgdsButtonFragment egdsButtonFragment;

        public Button(@NotNull String __typename, @NotNull EgdsButtonFragment egdsButtonFragment) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(egdsButtonFragment, "egdsButtonFragment");
            this.__typename = __typename;
            this.egdsButtonFragment = egdsButtonFragment;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final EgdsButtonFragment getEgdsButtonFragment() {
            return this.egdsButtonFragment;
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
            return Intrinsics.m123810e(this.__typename, button.__typename) && Intrinsics.m123810e(this.egdsButtonFragment, button.egdsButtonFragment);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.egdsButtonFragment.hashCode();
        }

        @NotNull
        public String toString() {
            return "Button(__typename=" + this.__typename + ", egdsButtonFragment=" + this.egdsButtonFragment + ")";
        }
    }

    /* compiled from: AffiliatesInitiateAccountLinkSuccessResponse.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lkc/wf$h;", "", "", "__typename", "Lkc/wf$n;", "onAffiliatesButton", "<init>", "(Ljava/lang/String;Lkc/wf$n;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lkc/wf$n;", "()Lkc/wf$n;", "affiliate_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: kc.wf$h, reason: from toString */
    public static final /* data */ class CancelButton {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final OnAffiliatesButton onAffiliatesButton;

        public CancelButton(@NotNull String __typename, @NotNull OnAffiliatesButton onAffiliatesButton) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(onAffiliatesButton, "onAffiliatesButton");
            this.__typename = __typename;
            this.onAffiliatesButton = onAffiliatesButton;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final OnAffiliatesButton getOnAffiliatesButton() {
            return this.onAffiliatesButton;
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
            if (!(other instanceof CancelButton)) {
                return false;
            }
            CancelButton cancelButton = (CancelButton) other;
            return Intrinsics.m123810e(this.__typename, cancelButton.__typename) && Intrinsics.m123810e(this.onAffiliatesButton, cancelButton.onAffiliatesButton);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.onAffiliatesButton.hashCode();
        }

        @NotNull
        public String toString() {
            return "CancelButton(__typename=" + this.__typename + ", onAffiliatesButton=" + this.onAffiliatesButton + ")";
        }
    }

    /* compiled from: AffiliatesInitiateAccountLinkSuccessResponse.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lkc/wf$i;", "", "", "__typename", "Lkc/c4;", "affiliatesCloseAction", "<init>", "(Ljava/lang/String;Lkc/c4;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lkc/c4;", "()Lkc/c4;", "affiliate_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: kc.wf$i, reason: from toString */
    public static final /* data */ class CloseAction {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final AffiliatesCloseAction affiliatesCloseAction;

        public CloseAction(@NotNull String __typename, @NotNull AffiliatesCloseAction affiliatesCloseAction) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(affiliatesCloseAction, "affiliatesCloseAction");
            this.__typename = __typename;
            this.affiliatesCloseAction = affiliatesCloseAction;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final AffiliatesCloseAction getAffiliatesCloseAction() {
            return this.affiliatesCloseAction;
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
            if (!(other instanceof CloseAction)) {
                return false;
            }
            CloseAction closeAction = (CloseAction) other;
            return Intrinsics.m123810e(this.__typename, closeAction.__typename) && Intrinsics.m123810e(this.affiliatesCloseAction, closeAction.affiliatesCloseAction);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.affiliatesCloseAction.hashCode();
        }

        @NotNull
        public String toString() {
            return "CloseAction(__typename=" + this.__typename + ", affiliatesCloseAction=" + this.affiliatesCloseAction + ")";
        }
    }

    /* compiled from: AffiliatesInitiateAccountLinkSuccessResponse.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lkc/wf$j;", "", "", "__typename", "Lkc/wf$m;", "onAffiliatesButton", "<init>", "(Ljava/lang/String;Lkc/wf$m;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lkc/wf$m;", "()Lkc/wf$m;", "affiliate_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: kc.wf$j, reason: from toString */
    public static final /* data */ class ConnectButton {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final OnAffiliatesButton1 onAffiliatesButton;

        public ConnectButton(@NotNull String __typename, @NotNull OnAffiliatesButton1 onAffiliatesButton) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(onAffiliatesButton, "onAffiliatesButton");
            this.__typename = __typename;
            this.onAffiliatesButton = onAffiliatesButton;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final OnAffiliatesButton1 getOnAffiliatesButton() {
            return this.onAffiliatesButton;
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
            if (!(other instanceof ConnectButton)) {
                return false;
            }
            ConnectButton connectButton = (ConnectButton) other;
            return Intrinsics.m123810e(this.__typename, connectButton.__typename) && Intrinsics.m123810e(this.onAffiliatesButton, connectButton.onAffiliatesButton);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.onAffiliatesButton.hashCode();
        }

        @NotNull
        public String toString() {
            return "ConnectButton(__typename=" + this.__typename + ", onAffiliatesButton=" + this.onAffiliatesButton + ")";
        }
    }

    /* compiled from: AffiliatesInitiateAccountLinkSuccessResponse.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lkc/wf$k;", "", "", "__typename", "Lkc/ke;", "affiliatesImpressionAnalyticEvent", "<init>", "(Ljava/lang/String;Lkc/ke;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lkc/ke;", "()Lkc/ke;", "affiliate_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: kc.wf$k, reason: from toString */
    public static final /* data */ class ImpressionAnalytic {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final AffiliatesImpressionAnalyticEvent affiliatesImpressionAnalyticEvent;

        public ImpressionAnalytic(@NotNull String __typename, @NotNull AffiliatesImpressionAnalyticEvent affiliatesImpressionAnalyticEvent) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(affiliatesImpressionAnalyticEvent, "affiliatesImpressionAnalyticEvent");
            this.__typename = __typename;
            this.affiliatesImpressionAnalyticEvent = affiliatesImpressionAnalyticEvent;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final AffiliatesImpressionAnalyticEvent getAffiliatesImpressionAnalyticEvent() {
            return this.affiliatesImpressionAnalyticEvent;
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
            if (!(other instanceof ImpressionAnalytic)) {
                return false;
            }
            ImpressionAnalytic impressionAnalytic = (ImpressionAnalytic) other;
            return Intrinsics.m123810e(this.__typename, impressionAnalytic.__typename) && Intrinsics.m123810e(this.affiliatesImpressionAnalyticEvent, impressionAnalytic.affiliatesImpressionAnalyticEvent);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.affiliatesImpressionAnalyticEvent.hashCode();
        }

        @NotNull
        public String toString() {
            return "ImpressionAnalytic(__typename=" + this.__typename + ", affiliatesImpressionAnalyticEvent=" + this.affiliatesImpressionAnalyticEvent + ")";
        }
    }

    /* compiled from: AffiliatesInitiateAccountLinkSuccessResponse.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lkc/wf$l;", "", "", "__typename", "Lcom/bex/graphqlmodels/egds/fragment/Icon;", IconElement.JSON_PROPERTY_ICON, "<init>", "(Ljava/lang/String;Lcom/bex/graphqlmodels/egds/fragment/Icon;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lcom/bex/graphqlmodels/egds/fragment/Icon;", "()Lcom/bex/graphqlmodels/egds/fragment/Icon;", "affiliate_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: kc.wf$l, reason: from toString */
    public static final /* data */ class LinkingIcon {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final Icon icon;

        public LinkingIcon(@NotNull String __typename, @NotNull Icon icon) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(icon, "icon");
            this.__typename = __typename;
            this.icon = icon;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final Icon getIcon() {
            return this.icon;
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
            if (!(other instanceof LinkingIcon)) {
                return false;
            }
            LinkingIcon linkingIcon = (LinkingIcon) other;
            return Intrinsics.m123810e(this.__typename, linkingIcon.__typename) && Intrinsics.m123810e(this.icon, linkingIcon.icon);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.icon.hashCode();
        }

        @NotNull
        public String toString() {
            return "LinkingIcon(__typename=" + this.__typename + ", icon=" + this.icon + ")";
        }
    }

    /* compiled from: AffiliatesInitiateAccountLinkSuccessResponse.kt */
    @Metadata(m122959d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u000f\b\u0087\b\u0018\u00002\u00020\u0001B!\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\u000e\u001a\u00020\rHÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u001a\u0010\u0011\u001a\u00020\u00062\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0013\u0010\u0015R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0016\u0010\u0018R\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u0019\u0010\u001b¨\u0006\u001c"}, m122960d2 = {"Lkc/wf$m;", "", "Lkc/wf$a;", "action", "Lkc/wf$f;", "button", "", "showActionProgress", "<init>", "(Lkc/wf$a;Lkc/wf$f;Ljava/lang/Boolean;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lkc/wf$a;", "()Lkc/wf$a;", "b", "Lkc/wf$f;", "()Lkc/wf$f;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Ljava/lang/Boolean;", "()Ljava/lang/Boolean;", "affiliate_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: kc.wf$m, reason: from toString */
    public static final /* data */ class OnAffiliatesButton1 {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final Action1 action;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final Button1 button;

        /* renamed from: c, reason: from kotlin metadata and from toString */
        public final Boolean showActionProgress;

        public OnAffiliatesButton1(@NotNull Action1 action, @NotNull Button1 button, Boolean bool) {
            Intrinsics.checkNotNullParameter(action, "action");
            Intrinsics.checkNotNullParameter(button, "button");
            this.action = action;
            this.button = button;
            this.showActionProgress = bool;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final Action1 getAction() {
            return this.action;
        }

        @NotNull
        /* renamed from: b, reason: from getter */
        public final Button1 getButton() {
            return this.button;
        }

        /* renamed from: c, reason: from getter */
        public final Boolean getShowActionProgress() {
            return this.showActionProgress;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof OnAffiliatesButton1)) {
                return false;
            }
            OnAffiliatesButton1 onAffiliatesButton1 = (OnAffiliatesButton1) other;
            return Intrinsics.m123810e(this.action, onAffiliatesButton1.action) && Intrinsics.m123810e(this.button, onAffiliatesButton1.button) && Intrinsics.m123810e(this.showActionProgress, onAffiliatesButton1.showActionProgress);
        }

        public int hashCode() {
            int iHashCode = ((this.action.hashCode() * 31) + this.button.hashCode()) * 31;
            Boolean bool = this.showActionProgress;
            return iHashCode + (bool == null ? 0 : bool.hashCode());
        }

        @NotNull
        public String toString() {
            return "OnAffiliatesButton1(action=" + this.action + ", button=" + this.button + ", showActionProgress=" + this.showActionProgress + ")";
        }
    }

    /* compiled from: AffiliatesInitiateAccountLinkSuccessResponse.kt */
    @Metadata(m122959d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u000f\b\u0087\b\u0018\u00002\u00020\u0001B!\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\u000e\u001a\u00020\rHÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u001a\u0010\u0011\u001a\u00020\u00062\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0013\u0010\u0015R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0016\u0010\u0018R\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u0019\u0010\u001b¨\u0006\u001c"}, m122960d2 = {"Lkc/wf$n;", "", "Lkc/wf$b;", "action", "Lkc/wf$g;", "button", "", "showActionProgress", "<init>", "(Lkc/wf$b;Lkc/wf$g;Ljava/lang/Boolean;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lkc/wf$b;", "()Lkc/wf$b;", "b", "Lkc/wf$g;", "()Lkc/wf$g;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Ljava/lang/Boolean;", "()Ljava/lang/Boolean;", "affiliate_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: kc.wf$n, reason: from toString */
    public static final /* data */ class OnAffiliatesButton {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final Action action;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final Button button;

        /* renamed from: c, reason: from kotlin metadata and from toString */
        public final Boolean showActionProgress;

        public OnAffiliatesButton(@NotNull Action action, @NotNull Button button, Boolean bool) {
            Intrinsics.checkNotNullParameter(action, "action");
            Intrinsics.checkNotNullParameter(button, "button");
            this.action = action;
            this.button = button;
            this.showActionProgress = bool;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final Action getAction() {
            return this.action;
        }

        @NotNull
        /* renamed from: b, reason: from getter */
        public final Button getButton() {
            return this.button;
        }

        /* renamed from: c, reason: from getter */
        public final Boolean getShowActionProgress() {
            return this.showActionProgress;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof OnAffiliatesButton)) {
                return false;
            }
            OnAffiliatesButton onAffiliatesButton = (OnAffiliatesButton) other;
            return Intrinsics.m123810e(this.action, onAffiliatesButton.action) && Intrinsics.m123810e(this.button, onAffiliatesButton.button) && Intrinsics.m123810e(this.showActionProgress, onAffiliatesButton.showActionProgress);
        }

        public int hashCode() {
            int iHashCode = ((this.action.hashCode() * 31) + this.button.hashCode()) * 31;
            Boolean bool = this.showActionProgress;
            return iHashCode + (bool == null ? 0 : bool.hashCode());
        }

        @NotNull
        public String toString() {
            return "OnAffiliatesButton(action=" + this.action + ", button=" + this.button + ", showActionProgress=" + this.showActionProgress + ")";
        }
    }

    /* compiled from: AffiliatesInitiateAccountLinkSuccessResponse.kt */
    @Metadata(m122959d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\t\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\t\b\u0087\b\u0018\u00002\u00020\u0001B/\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0002\u0012\u0006\u0010\u0007\u001a\u00020\u0002¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\r\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u001a\u0010\u0011\u001a\u00020\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0013\u0010\u000bR\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0014\u001a\u0004\b\u0015\u0010\u000bR\u0017\u0010\u0005\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0014\u001a\u0004\b\u0016\u0010\u000bR\u0017\u0010\u0006\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0014\u001a\u0004\b\u0017\u0010\u000bR\u0017\u0010\u0007\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0014\u001a\u0004\b\u0018\u0010\u000b¨\u0006\u0019"}, m122960d2 = {"Lkc/wf$o;", "", "", "companyName", "companyNameLabel", "emailAddress", "emailAddressLabel", "title", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "d", "e", "affiliate_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: kc.wf$o, reason: from toString */
    public static final /* data */ class OnAffiliatesConnectionInfo {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String companyName;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final String companyNameLabel;

        /* renamed from: c, reason: from kotlin metadata and from toString */
        @NotNull
        public final String emailAddress;

        /* renamed from: d, reason: from kotlin metadata and from toString */
        @NotNull
        public final String emailAddressLabel;

        /* renamed from: e, reason: from kotlin metadata and from toString */
        @NotNull
        public final String title;

        public OnAffiliatesConnectionInfo(@NotNull String companyName, @NotNull String companyNameLabel, @NotNull String emailAddress, @NotNull String emailAddressLabel, @NotNull String title) {
            Intrinsics.checkNotNullParameter(companyName, "companyName");
            Intrinsics.checkNotNullParameter(companyNameLabel, "companyNameLabel");
            Intrinsics.checkNotNullParameter(emailAddress, "emailAddress");
            Intrinsics.checkNotNullParameter(emailAddressLabel, "emailAddressLabel");
            Intrinsics.checkNotNullParameter(title, "title");
            this.companyName = companyName;
            this.companyNameLabel = companyNameLabel;
            this.emailAddress = emailAddress;
            this.emailAddressLabel = emailAddressLabel;
            this.title = title;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final String getCompanyName() {
            return this.companyName;
        }

        @NotNull
        /* renamed from: b, reason: from getter */
        public final String getCompanyNameLabel() {
            return this.companyNameLabel;
        }

        @NotNull
        /* renamed from: c, reason: from getter */
        public final String getEmailAddress() {
            return this.emailAddress;
        }

        @NotNull
        /* renamed from: d, reason: from getter */
        public final String getEmailAddressLabel() {
            return this.emailAddressLabel;
        }

        @NotNull
        /* renamed from: e, reason: from getter */
        public final String getTitle() {
            return this.title;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof OnAffiliatesConnectionInfo)) {
                return false;
            }
            OnAffiliatesConnectionInfo onAffiliatesConnectionInfo = (OnAffiliatesConnectionInfo) other;
            return Intrinsics.m123810e(this.companyName, onAffiliatesConnectionInfo.companyName) && Intrinsics.m123810e(this.companyNameLabel, onAffiliatesConnectionInfo.companyNameLabel) && Intrinsics.m123810e(this.emailAddress, onAffiliatesConnectionInfo.emailAddress) && Intrinsics.m123810e(this.emailAddressLabel, onAffiliatesConnectionInfo.emailAddressLabel) && Intrinsics.m123810e(this.title, onAffiliatesConnectionInfo.title);
        }

        public int hashCode() {
            return (((((((this.companyName.hashCode() * 31) + this.companyNameLabel.hashCode()) * 31) + this.emailAddress.hashCode()) * 31) + this.emailAddressLabel.hashCode()) * 31) + this.title.hashCode();
        }

        @NotNull
        public String toString() {
            return "OnAffiliatesConnectionInfo(companyName=" + this.companyName + ", companyNameLabel=" + this.companyNameLabel + ", emailAddress=" + this.emailAddress + ", emailAddressLabel=" + this.emailAddressLabel + ", title=" + this.title + ")";
        }
    }

    public AffiliatesInitiateAccountLinkSuccessResponse(@NotNull AffiliatesConnectionInfo affiliatesConnectionInfo, @NotNull AffiliatesLogo affiliatesLogo, @NotNull BrandLogo brandLogo, @NotNull CancelButton cancelButton, @NotNull CloseAction closeAction, @NotNull ConnectButton connectButton, @NotNull String heading, @NotNull List<ImpressionAnalytic> impressionAnalytics, @NotNull LinkingIcon linkingIcon, @NotNull String message) {
        Intrinsics.checkNotNullParameter(affiliatesConnectionInfo, "affiliatesConnectionInfo");
        Intrinsics.checkNotNullParameter(affiliatesLogo, "affiliatesLogo");
        Intrinsics.checkNotNullParameter(brandLogo, "brandLogo");
        Intrinsics.checkNotNullParameter(cancelButton, "cancelButton");
        Intrinsics.checkNotNullParameter(closeAction, "closeAction");
        Intrinsics.checkNotNullParameter(connectButton, "connectButton");
        Intrinsics.checkNotNullParameter(heading, "heading");
        Intrinsics.checkNotNullParameter(impressionAnalytics, "impressionAnalytics");
        Intrinsics.checkNotNullParameter(linkingIcon, "linkingIcon");
        Intrinsics.checkNotNullParameter(message, "message");
        this.affiliatesConnectionInfo = affiliatesConnectionInfo;
        this.affiliatesLogo = affiliatesLogo;
        this.brandLogo = brandLogo;
        this.cancelButton = cancelButton;
        this.closeAction = closeAction;
        this.connectButton = connectButton;
        this.heading = heading;
        this.impressionAnalytics = impressionAnalytics;
        this.linkingIcon = linkingIcon;
        this.message = message;
    }

    @NotNull
    /* renamed from: a, reason: from getter */
    public final AffiliatesConnectionInfo getAffiliatesConnectionInfo() {
        return this.affiliatesConnectionInfo;
    }

    @NotNull
    /* renamed from: b, reason: from getter */
    public final AffiliatesLogo getAffiliatesLogo() {
        return this.affiliatesLogo;
    }

    @NotNull
    /* renamed from: c, reason: from getter */
    public final BrandLogo getBrandLogo() {
        return this.brandLogo;
    }

    @NotNull
    /* renamed from: d, reason: from getter */
    public final CancelButton getCancelButton() {
        return this.cancelButton;
    }

    @NotNull
    /* renamed from: e, reason: from getter */
    public final CloseAction getCloseAction() {
        return this.closeAction;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof AffiliatesInitiateAccountLinkSuccessResponse)) {
            return false;
        }
        AffiliatesInitiateAccountLinkSuccessResponse affiliatesInitiateAccountLinkSuccessResponse = (AffiliatesInitiateAccountLinkSuccessResponse) other;
        return Intrinsics.m123810e(this.affiliatesConnectionInfo, affiliatesInitiateAccountLinkSuccessResponse.affiliatesConnectionInfo) && Intrinsics.m123810e(this.affiliatesLogo, affiliatesInitiateAccountLinkSuccessResponse.affiliatesLogo) && Intrinsics.m123810e(this.brandLogo, affiliatesInitiateAccountLinkSuccessResponse.brandLogo) && Intrinsics.m123810e(this.cancelButton, affiliatesInitiateAccountLinkSuccessResponse.cancelButton) && Intrinsics.m123810e(this.closeAction, affiliatesInitiateAccountLinkSuccessResponse.closeAction) && Intrinsics.m123810e(this.connectButton, affiliatesInitiateAccountLinkSuccessResponse.connectButton) && Intrinsics.m123810e(this.heading, affiliatesInitiateAccountLinkSuccessResponse.heading) && Intrinsics.m123810e(this.impressionAnalytics, affiliatesInitiateAccountLinkSuccessResponse.impressionAnalytics) && Intrinsics.m123810e(this.linkingIcon, affiliatesInitiateAccountLinkSuccessResponse.linkingIcon) && Intrinsics.m123810e(this.message, affiliatesInitiateAccountLinkSuccessResponse.message);
    }

    @NotNull
    /* renamed from: f, reason: from getter */
    public final ConnectButton getConnectButton() {
        return this.connectButton;
    }

    @NotNull
    /* renamed from: g, reason: from getter */
    public final String getHeading() {
        return this.heading;
    }

    @NotNull
    /* renamed from: h */
    public final List<ImpressionAnalytic> m119805h() {
        return this.impressionAnalytics;
    }

    public int hashCode() {
        return (((((((((((((((((this.affiliatesConnectionInfo.hashCode() * 31) + this.affiliatesLogo.hashCode()) * 31) + this.brandLogo.hashCode()) * 31) + this.cancelButton.hashCode()) * 31) + this.closeAction.hashCode()) * 31) + this.connectButton.hashCode()) * 31) + this.heading.hashCode()) * 31) + this.impressionAnalytics.hashCode()) * 31) + this.linkingIcon.hashCode()) * 31) + this.message.hashCode();
    }

    @NotNull
    /* renamed from: i, reason: from getter */
    public final LinkingIcon getLinkingIcon() {
        return this.linkingIcon;
    }

    @NotNull
    /* renamed from: j, reason: from getter */
    public final String getMessage() {
        return this.message;
    }

    @NotNull
    public String toString() {
        return "AffiliatesInitiateAccountLinkSuccessResponse(affiliatesConnectionInfo=" + this.affiliatesConnectionInfo + ", affiliatesLogo=" + this.affiliatesLogo + ", brandLogo=" + this.brandLogo + ", cancelButton=" + this.cancelButton + ", closeAction=" + this.closeAction + ", connectButton=" + this.connectButton + ", heading=" + this.heading + ", impressionAnalytics=" + this.impressionAnalytics + ", linkingIcon=" + this.linkingIcon + ", message=" + this.message + ")";
    }
}
