package kotlin;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.bookings.utils.Constants;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.ConditionArgument;
import ge.EgdsHeading;
import ge.EgdsStandardLink;
import java.io.Serializable;
import java.util.List;
import java.util.UUID;
import ke.PackageClientsideAnalytics;
import kotlin.InterfaceC53426d3;
import kotlin.Metadata;
import kotlin.collections.C41063f;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import md0.g10;
import org.jetbrains.annotations.NotNull;
import p415lq.UIGraphicFragment;
import p604sw.AndroidOneKeyLoyaltyBannerQuery;
import p714wr.EGDSStandardMessagingCardFragment;
import re.EgdsTextFragment;
import uz2.AbstractC76863d;

/* compiled from: PackageSeachVO.kt */
@Metadata(m122959d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b7\u0018\u00002\u00020\u0001:\b\u0007\n\u000b\f\r\u0005\u000e\u000fB\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\t\u001a\u00020\u00048\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\b\u0082\u0001\b\u0010\u0011\u0012\u0013\u0014\u0015\u0016\u0017¨\u0006\u0018"}, m122960d2 = {"Ldh1/u;", "Ljava/io/Serializable;", "<init>", "()V", "", "d", "Ljava/lang/String;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Ljava/lang/String;", "id", PhoneLaunchActivity.TAG, "e", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "b", "g", "h", "Ldh1/u$a;", "Ldh1/u$b;", "Ldh1/u$c;", "Ldh1/u$d;", "Ldh1/u$e;", "Ldh1/u$f;", "Ldh1/u$g;", "Ldh1/u$h;", "lodging_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: dh1.u */
/* loaded from: classes18.dex */
public abstract class AbstractC21841u implements Serializable {

    /* renamed from: e */
    public static final int f75555e = 0;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final String id;

    /* compiled from: PackageSeachVO.kt */
    @Metadata(m122959d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0087\b\u0018\u00002\u00020\u0001B\u0013\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\fHÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014¨\u0006\u0015"}, m122960d2 = {"Ldh1/u$b;", "Ldh1/u;", "Lge/g4;", "header", "<init>", "(Lge/g4;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", PhoneLaunchActivity.TAG, "Lge/g4;", "b", "()Lge/g4;", "lodging_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: dh1.u$b, reason: from toString */
    public static final /* data */ class PackageSearchHeader extends AbstractC21841u {

        /* renamed from: g */
        public static final int f75567g = 8;

        /* renamed from: f, reason: from kotlin metadata and from toString */
        public final EgdsHeading header;

        /* JADX WARN: Multi-variable type inference failed */
        public PackageSearchHeader() {
            this(null, 1, 0 == true ? 1 : 0);
        }

        /* renamed from: b, reason: from getter */
        public final EgdsHeading getHeader() {
            return this.header;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof PackageSearchHeader) && Intrinsics.m123810e(this.header, ((PackageSearchHeader) other).header);
        }

        public int hashCode() {
            EgdsHeading egdsHeading = this.header;
            if (egdsHeading == null) {
                return 0;
            }
            return egdsHeading.hashCode();
        }

        @NotNull
        public String toString() {
            return "PackageSearchHeader(header=" + this.header + ")";
        }

        public /* synthetic */ PackageSearchHeader(EgdsHeading egdsHeading, int i14, DefaultConstructorMarker defaultConstructorMarker) {
            this((i14 & 1) != 0 ? null : egdsHeading);
        }

        public PackageSearchHeader(EgdsHeading egdsHeading) {
            super(null);
            this.header = egdsHeading;
        }
    }

    /* compiled from: PackageSeachVO.kt */
    @Metadata(m122959d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u000f\b\u0087\b\u0018\u00002\u00020\u0001B/\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\u000e\b\u0002\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000f\u001a\u00020\u000eHÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u001a\u0010\u0014\u001a\u00020\u00132\b\u0010\u0012\u001a\u0004\u0018\u00010\u0011HÖ\u0003¢\u0006\u0004\b\u0014\u0010\u0015R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019R\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u001c\u0010\u001dR\u001d\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u00068\u0006¢\u0006\f\n\u0004\b\u001e\u0010\u001f\u001a\u0004\b \u0010!¨\u0006\""}, m122960d2 = {"Ldh1/u$c;", "Ldh1/u;", "Llq/fi;", "graphics", "Lge/g4;", "header", "", "Lre/hu;", "subHeader", "<init>", "(Llq/fi;Lge/g4;Ljava/util/List;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", PhoneLaunchActivity.TAG, "Llq/fi;", "b", "()Llq/fi;", "g", "Lge/g4;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "()Lge/g4;", "h", "Ljava/util/List;", "d", "()Ljava/util/List;", "lodging_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: dh1.u$c, reason: from toString */
    public static final /* data */ class PackageSearchMessagingCard extends AbstractC21841u {

        /* renamed from: i */
        public static final int f75569i = 8;

        /* renamed from: f, reason: from kotlin metadata and from toString */
        public final UIGraphicFragment graphics;

        /* renamed from: g, reason: from kotlin metadata and from toString */
        public final EgdsHeading header;

        /* renamed from: h, reason: from kotlin metadata and from toString */
        @NotNull
        public final List<EgdsTextFragment> subHeader;

        public PackageSearchMessagingCard() {
            this(null, null, null, 7, null);
        }

        /* renamed from: b, reason: from getter */
        public final UIGraphicFragment getGraphics() {
            return this.graphics;
        }

        /* renamed from: c, reason: from getter */
        public final EgdsHeading getHeader() {
            return this.header;
        }

        @NotNull
        /* renamed from: d */
        public final List<EgdsTextFragment> m64141d() {
            return this.subHeader;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof PackageSearchMessagingCard)) {
                return false;
            }
            PackageSearchMessagingCard packageSearchMessagingCard = (PackageSearchMessagingCard) other;
            return Intrinsics.m123810e(this.graphics, packageSearchMessagingCard.graphics) && Intrinsics.m123810e(this.header, packageSearchMessagingCard.header) && Intrinsics.m123810e(this.subHeader, packageSearchMessagingCard.subHeader);
        }

        public int hashCode() {
            UIGraphicFragment uIGraphicFragment = this.graphics;
            int iHashCode = (uIGraphicFragment == null ? 0 : uIGraphicFragment.hashCode()) * 31;
            EgdsHeading egdsHeading = this.header;
            return ((iHashCode + (egdsHeading != null ? egdsHeading.hashCode() : 0)) * 31) + this.subHeader.hashCode();
        }

        @NotNull
        public String toString() {
            return "PackageSearchMessagingCard(graphics=" + this.graphics + ", header=" + this.header + ", subHeader=" + this.subHeader + ")";
        }

        public /* synthetic */ PackageSearchMessagingCard(UIGraphicFragment uIGraphicFragment, EgdsHeading egdsHeading, List list, int i14, DefaultConstructorMarker defaultConstructorMarker) {
            this((i14 & 1) != 0 ? null : uIGraphicFragment, (i14 & 2) != 0 ? null : egdsHeading, (i14 & 4) != 0 ? C41063f.m123527n() : list);
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public PackageSearchMessagingCard(UIGraphicFragment uIGraphicFragment, EgdsHeading egdsHeading, @NotNull List<EgdsTextFragment> subHeader) {
            super(null);
            Intrinsics.checkNotNullParameter(subHeader, "subHeader");
            this.graphics = uIGraphicFragment;
            this.header = egdsHeading;
            this.subHeader = subHeader;
        }
    }

    /* compiled from: PackageSeachVO.kt */
    @Metadata(m122959d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0087\b\u0018\u00002\u00020\u0001B\u001b\u0012\u0012\u0010\u0005\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\u00030\u0002¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\t\u001a\u00020\bHÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u0011\u001a\u00020\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\u000eHÖ\u0003¢\u0006\u0004\b\u0011\u0010\u0012R#\u0010\u0005\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\u00030\u00028\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016¨\u0006\u0017"}, m122960d2 = {"Ldh1/u$d;", "Ldh1/u;", "Ln0/d3;", "Luz2/d;", "Lsw/a$b;", "oneKeyState", "<init>", "(Ln0/d3;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", PhoneLaunchActivity.TAG, "Ln0/d3;", "b", "()Ln0/d3;", "lodging_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: dh1.u$d, reason: from toString */
    public static final /* data */ class PackageSearchOneKeyLoyaltyBanner extends AbstractC21841u {

        /* renamed from: f, reason: from kotlin metadata and from toString */
        @NotNull
        public final InterfaceC53426d3<AbstractC76863d<AndroidOneKeyLoyaltyBannerQuery.Data>> oneKeyState;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public PackageSearchOneKeyLoyaltyBanner(@NotNull InterfaceC53426d3<? extends AbstractC76863d<AndroidOneKeyLoyaltyBannerQuery.Data>> oneKeyState) {
            super(null);
            Intrinsics.checkNotNullParameter(oneKeyState, "oneKeyState");
            this.oneKeyState = oneKeyState;
        }

        @NotNull
        /* renamed from: b */
        public final InterfaceC53426d3<AbstractC76863d<AndroidOneKeyLoyaltyBannerQuery.Data>> m64142b() {
            return this.oneKeyState;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof PackageSearchOneKeyLoyaltyBanner) && Intrinsics.m123810e(this.oneKeyState, ((PackageSearchOneKeyLoyaltyBanner) other).oneKeyState);
        }

        public int hashCode() {
            return this.oneKeyState.hashCode();
        }

        @NotNull
        public String toString() {
            return "PackageSearchOneKeyLoyaltyBanner(oneKeyState=" + this.oneKeyState + ")";
        }
    }

    /* compiled from: PackageSeachVO.kt */
    @Metadata(m122959d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0087\b\u0018\u00002\u00020\u0001B\u0013\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\fHÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014¨\u0006\u0015"}, m122960d2 = {"Ldh1/u$e;", "Ldh1/u;", "Lge/x7;", "explanationLink", "<init>", "(Lge/x7;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", PhoneLaunchActivity.TAG, "Lge/x7;", "b", "()Lge/x7;", "lodging_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: dh1.u$e, reason: from toString */
    public static final /* data */ class PackageSearchResultExplanation extends AbstractC21841u {

        /* renamed from: f, reason: from kotlin metadata and from toString */
        public final EgdsStandardLink explanationLink;

        /* JADX WARN: Multi-variable type inference failed */
        public PackageSearchResultExplanation() {
            this(null, 1, 0 == true ? 1 : 0);
        }

        /* renamed from: b, reason: from getter */
        public final EgdsStandardLink getExplanationLink() {
            return this.explanationLink;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof PackageSearchResultExplanation) && Intrinsics.m123810e(this.explanationLink, ((PackageSearchResultExplanation) other).explanationLink);
        }

        public int hashCode() {
            EgdsStandardLink egdsStandardLink = this.explanationLink;
            if (egdsStandardLink == null) {
                return 0;
            }
            return egdsStandardLink.hashCode();
        }

        @NotNull
        public String toString() {
            return "PackageSearchResultExplanation(explanationLink=" + this.explanationLink + ")";
        }

        public /* synthetic */ PackageSearchResultExplanation(EgdsStandardLink egdsStandardLink, int i14, DefaultConstructorMarker defaultConstructorMarker) {
            this((i14 & 1) != 0 ? null : egdsStandardLink);
        }

        public PackageSearchResultExplanation(EgdsStandardLink egdsStandardLink) {
            super(null);
            this.explanationLink = egdsStandardLink;
        }
    }

    /* compiled from: PackageSeachVO.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0087\b\u0018\u00002\u00020\u0001B\u0011\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0006\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\t\u001a\u00020\bHÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u001a\u0010\u000e\u001a\u00020\r2\b\u0010\f\u001a\u0004\u0018\u00010\u000bHÖ\u0003¢\u0006\u0004\b\u000e\u0010\u000fR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0012\u0010\u0007¨\u0006\u0013"}, m122960d2 = {"Ldh1/u$f;", "Ldh1/u;", "", "disclaimerText", "<init>", "(Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", PhoneLaunchActivity.TAG, "Ljava/lang/String;", "b", "lodging_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: dh1.u$f, reason: from toString */
    public static final /* data */ class PackageSearchResultPriceDisclaimer extends AbstractC21841u {

        /* renamed from: g */
        public static final int f75575g = 0;

        /* renamed from: f, reason: from kotlin metadata and from toString */
        @NotNull
        public final String disclaimerText;

        /* JADX WARN: Multi-variable type inference failed */
        public PackageSearchResultPriceDisclaimer() {
            this(null, 1, 0 == true ? 1 : 0);
        }

        @NotNull
        /* renamed from: b, reason: from getter */
        public final String getDisclaimerText() {
            return this.disclaimerText;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof PackageSearchResultPriceDisclaimer) && Intrinsics.m123810e(this.disclaimerText, ((PackageSearchResultPriceDisclaimer) other).disclaimerText);
        }

        public int hashCode() {
            return this.disclaimerText.hashCode();
        }

        @NotNull
        public String toString() {
            return "PackageSearchResultPriceDisclaimer(disclaimerText=" + this.disclaimerText + ")";
        }

        public /* synthetic */ PackageSearchResultPriceDisclaimer(String str, int i14, DefaultConstructorMarker defaultConstructorMarker) {
            this((i14 & 1) != 0 ? "" : str);
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public PackageSearchResultPriceDisclaimer(@NotNull String disclaimerText) {
            super(null);
            Intrinsics.checkNotNullParameter(disclaimerText, "disclaimerText");
            this.disclaimerText = disclaimerText;
        }
    }

    /* compiled from: PackageSeachVO.kt */
    @Metadata(m122959d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\fHÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014¨\u0006\u0015"}, m122960d2 = {"Ldh1/u$g;", "Ldh1/u;", "Lwr/x0;", "messagingCardData", "<init>", "(Lwr/x0;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", PhoneLaunchActivity.TAG, "Lwr/x0;", "b", "()Lwr/x0;", "lodging_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: dh1.u$g, reason: from toString */
    public static final /* data */ class PackageSearchStandardMessagingCard extends AbstractC21841u {

        /* renamed from: g */
        public static final int f75577g = 8;

        /* renamed from: f, reason: from kotlin metadata and from toString */
        @NotNull
        public final EGDSStandardMessagingCardFragment messagingCardData;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public PackageSearchStandardMessagingCard(@NotNull EGDSStandardMessagingCardFragment messagingCardData) {
            super(null);
            Intrinsics.checkNotNullParameter(messagingCardData, "messagingCardData");
            this.messagingCardData = messagingCardData;
        }

        @NotNull
        /* renamed from: b, reason: from getter */
        public final EGDSStandardMessagingCardFragment getMessagingCardData() {
            return this.messagingCardData;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof PackageSearchStandardMessagingCard) && Intrinsics.m123810e(this.messagingCardData, ((PackageSearchStandardMessagingCard) other).messagingCardData);
        }

        public int hashCode() {
            return this.messagingCardData.hashCode();
        }

        @NotNull
        public String toString() {
            return "PackageSearchStandardMessagingCard(messagingCardData=" + this.messagingCardData + ")";
        }
    }

    /* compiled from: PackageSeachVO.kt */
    @Metadata(m122959d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\n\b\u0087\b\u0018\u00002\u00020\u0001B\u0019\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u0010\u001a\u00020\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\rHÖ\u0003¢\u0006\u0004\b\u0010\u0010\u0011R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018¨\u0006\u0019"}, m122960d2 = {"Ldh1/u$h;", "Ldh1/u;", "", "heading", "Lmd0/g10;", "illustration", "<init>", "(Ljava/lang/String;Lmd0/g10;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", PhoneLaunchActivity.TAG, "Ljava/lang/String;", "b", "g", "Lmd0/g10;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "()Lmd0/g10;", "lodging_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: dh1.u$h, reason: from toString */
    public static final /* data */ class PackageUiClientIllustrationCard extends AbstractC21841u {

        /* renamed from: h */
        public static final int f75579h = 0;

        /* renamed from: f, reason: from kotlin metadata and from toString */
        public final String heading;

        /* renamed from: g, reason: from kotlin metadata and from toString */
        @NotNull
        public final g10 illustration;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public PackageUiClientIllustrationCard(String str, @NotNull g10 illustration) {
            super(null);
            Intrinsics.checkNotNullParameter(illustration, "illustration");
            this.heading = str;
            this.illustration = illustration;
        }

        /* renamed from: b, reason: from getter */
        public final String getHeading() {
            return this.heading;
        }

        @NotNull
        /* renamed from: c, reason: from getter */
        public final g10 getIllustration() {
            return this.illustration;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof PackageUiClientIllustrationCard)) {
                return false;
            }
            PackageUiClientIllustrationCard packageUiClientIllustrationCard = (PackageUiClientIllustrationCard) other;
            return Intrinsics.m123810e(this.heading, packageUiClientIllustrationCard.heading) && this.illustration == packageUiClientIllustrationCard.illustration;
        }

        public int hashCode() {
            String str = this.heading;
            return ((str == null ? 0 : str.hashCode()) * 31) + this.illustration.hashCode();
        }

        @NotNull
        public String toString() {
            return "PackageUiClientIllustrationCard(heading=" + this.heading + ", illustration=" + this.illustration + ")";
        }
    }

    public /* synthetic */ AbstractC21841u(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    @NotNull
    /* renamed from: a, reason: from getter */
    public String getId() {
        return this.id;
    }

    public AbstractC21841u() {
        String string = UUID.randomUUID().toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        this.id = string;
    }

    /* compiled from: PackageSeachVO.kt */
    @Metadata(m122959d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b \b\u0087\b\u0018\u00002\u00020\u0001Bq\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\u000e\b\u0002\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\t\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u000b\u0012\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\r\u0012\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u000f\u0012\b\b\u0002\u0010\u0012\u001a\u00020\u0011\u0012\b\u0010\u0013\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0014\u0010\u0015J\u0010\u0010\u0016\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0016\u0010\u0017J\u0010\u0010\u0019\u001a\u00020\u0018HÖ\u0001¢\u0006\u0004\b\u0019\u0010\u001aJ\u001a\u0010\u001d\u001a\u00020\u00112\b\u0010\u001c\u001a\u0004\u0018\u00010\u001bHÖ\u0003¢\u0006\u0004\b\u001d\u0010\u001eR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001f\u0010 \u001a\u0004\b!\u0010\u0017R\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\"\u0010#\u001a\u0004\b$\u0010%R\u001d\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u00068\u0006¢\u0006\f\n\u0004\b&\u0010'\u001a\u0004\b(\u0010)R\u0019\u0010\n\u001a\u0004\u0018\u00010\t8\u0006¢\u0006\f\n\u0004\b$\u0010*\u001a\u0004\b\"\u0010+R\u0019\u0010\f\u001a\u0004\u0018\u00010\u000b8\u0006¢\u0006\f\n\u0004\b,\u0010-\u001a\u0004\b.\u0010/R\u0019\u0010\u000e\u001a\u0004\u0018\u00010\r8\u0006¢\u0006\f\n\u0004\b0\u00101\u001a\u0004\b\u001f\u00102R\u0019\u0010\u0010\u001a\u0004\u0018\u00010\u000f8\u0006¢\u0006\f\n\u0004\b3\u00104\u001a\u0004\b&\u00105R\u0017\u0010\u0012\u001a\u00020\u00118\u0006¢\u0006\f\n\u0004\b6\u00107\u001a\u0004\b,\u00108R\u0019\u0010\u0013\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b9\u0010 \u001a\u0004\b:\u0010\u0017¨\u0006;"}, m122960d2 = {"Ldh1/u$a;", "Ldh1/u;", "", ConditionArgument.JSON_PROPERTY_IDENTIFIER, "Ldh1/t;", "packageSearchCardPriceSection", "", "Ldh1/m;", "packageSearchCardBundleSection", "Ldh1/p;", "packageSearchCardMediaSection", "Ldh1/l;", "packageSearchCardAction", "Lke/q2;", "packageSearchCardImpressionAnalytics", "Ldh1/r;", "packageSearchCardMerchandisingHeader", "", "isPreviouslySelected", Constants.HOTEL_FILTER_ACCESSIBILITY, "<init>", "(Ljava/lang/String;Ldh1/t;Ljava/util/List;Ldh1/p;Ldh1/l;Lke/q2;Ldh1/r;ZLjava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "equals", "(Ljava/lang/Object;)Z", PhoneLaunchActivity.TAG, "Ljava/lang/String;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "g", "Ldh1/t;", "i", "()Ldh1/t;", "h", "Ljava/util/List;", "e", "()Ljava/util/List;", "Ldh1/p;", "()Ldh1/p;", "j", "Ldh1/l;", "d", "()Ldh1/l;", "k", "Lke/q2;", "()Lke/q2;", "l", "Ldh1/r;", "()Ldh1/r;", "m", "Z", "()Z", "n", "b", "lodging_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: dh1.u$a, reason: from toString */
    public static final /* data */ class PackageSearchCard extends AbstractC21841u {

        /* renamed from: o */
        public static final int f75557o = 8;

        /* renamed from: f, reason: from kotlin metadata and from toString */
        @NotNull
        public final String identifier;

        /* renamed from: g, reason: from kotlin metadata and from toString */
        public final PackageSearchCardPriceSection packageSearchCardPriceSection;

        /* renamed from: h, reason: from kotlin metadata and from toString */
        @NotNull
        public final List<PackageSearchCardBundleSection> packageSearchCardBundleSection;

        /* renamed from: i, reason: from kotlin metadata and from toString */
        public final PackageSearchCardMediaSection packageSearchCardMediaSection;

        /* renamed from: j, reason: from kotlin metadata and from toString */
        public final PackageSearchCardAction packageSearchCardAction;

        /* renamed from: k, reason: from kotlin metadata and from toString */
        public final PackageClientsideAnalytics packageSearchCardImpressionAnalytics;

        /* renamed from: l, reason: from kotlin metadata and from toString */
        public final PackageSearchCardMerchandisingHeader packageSearchCardMerchandisingHeader;

        /* renamed from: m, reason: from kotlin metadata and from toString */
        public final boolean isPreviouslySelected;

        /* renamed from: n, reason: from kotlin metadata and from toString */
        public final String accessibility;

        public /* synthetic */ PackageSearchCard(String str, PackageSearchCardPriceSection packageSearchCardPriceSection, List list, PackageSearchCardMediaSection packageSearchCardMediaSection, PackageSearchCardAction packageSearchCardAction, PackageClientsideAnalytics packageClientsideAnalytics, PackageSearchCardMerchandisingHeader packageSearchCardMerchandisingHeader, boolean z14, String str2, int i14, DefaultConstructorMarker defaultConstructorMarker) {
            this((i14 & 1) != 0 ? "id" : str, (i14 & 2) != 0 ? null : packageSearchCardPriceSection, (i14 & 4) != 0 ? C41063f.m123527n() : list, (i14 & 8) != 0 ? null : packageSearchCardMediaSection, (i14 & 16) != 0 ? null : packageSearchCardAction, (i14 & 32) != 0 ? null : packageClientsideAnalytics, (i14 & 64) != 0 ? null : packageSearchCardMerchandisingHeader, (i14 & 128) != 0 ? false : z14, str2);
        }

        /* renamed from: b, reason: from getter */
        public final String getAccessibility() {
            return this.accessibility;
        }

        @NotNull
        /* renamed from: c, reason: from getter */
        public final String getIdentifier() {
            return this.identifier;
        }

        /* renamed from: d, reason: from getter */
        public final PackageSearchCardAction getPackageSearchCardAction() {
            return this.packageSearchCardAction;
        }

        @NotNull
        /* renamed from: e */
        public final List<PackageSearchCardBundleSection> m64132e() {
            return this.packageSearchCardBundleSection;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof PackageSearchCard)) {
                return false;
            }
            PackageSearchCard packageSearchCard = (PackageSearchCard) other;
            return Intrinsics.m123810e(this.identifier, packageSearchCard.identifier) && Intrinsics.m123810e(this.packageSearchCardPriceSection, packageSearchCard.packageSearchCardPriceSection) && Intrinsics.m123810e(this.packageSearchCardBundleSection, packageSearchCard.packageSearchCardBundleSection) && Intrinsics.m123810e(this.packageSearchCardMediaSection, packageSearchCard.packageSearchCardMediaSection) && Intrinsics.m123810e(this.packageSearchCardAction, packageSearchCard.packageSearchCardAction) && Intrinsics.m123810e(this.packageSearchCardImpressionAnalytics, packageSearchCard.packageSearchCardImpressionAnalytics) && Intrinsics.m123810e(this.packageSearchCardMerchandisingHeader, packageSearchCard.packageSearchCardMerchandisingHeader) && this.isPreviouslySelected == packageSearchCard.isPreviouslySelected && Intrinsics.m123810e(this.accessibility, packageSearchCard.accessibility);
        }

        /* renamed from: f, reason: from getter */
        public final PackageClientsideAnalytics getPackageSearchCardImpressionAnalytics() {
            return this.packageSearchCardImpressionAnalytics;
        }

        /* renamed from: g, reason: from getter */
        public final PackageSearchCardMediaSection getPackageSearchCardMediaSection() {
            return this.packageSearchCardMediaSection;
        }

        /* renamed from: h, reason: from getter */
        public final PackageSearchCardMerchandisingHeader getPackageSearchCardMerchandisingHeader() {
            return this.packageSearchCardMerchandisingHeader;
        }

        public int hashCode() {
            int iHashCode = this.identifier.hashCode() * 31;
            PackageSearchCardPriceSection packageSearchCardPriceSection = this.packageSearchCardPriceSection;
            int iHashCode2 = (((iHashCode + (packageSearchCardPriceSection == null ? 0 : packageSearchCardPriceSection.hashCode())) * 31) + this.packageSearchCardBundleSection.hashCode()) * 31;
            PackageSearchCardMediaSection packageSearchCardMediaSection = this.packageSearchCardMediaSection;
            int iHashCode3 = (iHashCode2 + (packageSearchCardMediaSection == null ? 0 : packageSearchCardMediaSection.hashCode())) * 31;
            PackageSearchCardAction packageSearchCardAction = this.packageSearchCardAction;
            int iHashCode4 = (iHashCode3 + (packageSearchCardAction == null ? 0 : packageSearchCardAction.hashCode())) * 31;
            PackageClientsideAnalytics packageClientsideAnalytics = this.packageSearchCardImpressionAnalytics;
            int iHashCode5 = (iHashCode4 + (packageClientsideAnalytics == null ? 0 : packageClientsideAnalytics.hashCode())) * 31;
            PackageSearchCardMerchandisingHeader packageSearchCardMerchandisingHeader = this.packageSearchCardMerchandisingHeader;
            int iHashCode6 = (((iHashCode5 + (packageSearchCardMerchandisingHeader == null ? 0 : packageSearchCardMerchandisingHeader.hashCode())) * 31) + Boolean.hashCode(this.isPreviouslySelected)) * 31;
            String str = this.accessibility;
            return iHashCode6 + (str != null ? str.hashCode() : 0);
        }

        /* renamed from: i, reason: from getter */
        public final PackageSearchCardPriceSection getPackageSearchCardPriceSection() {
            return this.packageSearchCardPriceSection;
        }

        /* renamed from: j, reason: from getter */
        public final boolean getIsPreviouslySelected() {
            return this.isPreviouslySelected;
        }

        @NotNull
        public String toString() {
            return "PackageSearchCard(identifier=" + this.identifier + ", packageSearchCardPriceSection=" + this.packageSearchCardPriceSection + ", packageSearchCardBundleSection=" + this.packageSearchCardBundleSection + ", packageSearchCardMediaSection=" + this.packageSearchCardMediaSection + ", packageSearchCardAction=" + this.packageSearchCardAction + ", packageSearchCardImpressionAnalytics=" + this.packageSearchCardImpressionAnalytics + ", packageSearchCardMerchandisingHeader=" + this.packageSearchCardMerchandisingHeader + ", isPreviouslySelected=" + this.isPreviouslySelected + ", accessibility=" + this.accessibility + ")";
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public PackageSearchCard(@NotNull String identifier, PackageSearchCardPriceSection packageSearchCardPriceSection, @NotNull List<PackageSearchCardBundleSection> packageSearchCardBundleSection, PackageSearchCardMediaSection packageSearchCardMediaSection, PackageSearchCardAction packageSearchCardAction, PackageClientsideAnalytics packageClientsideAnalytics, PackageSearchCardMerchandisingHeader packageSearchCardMerchandisingHeader, boolean z14, String str) {
            super(null);
            Intrinsics.checkNotNullParameter(identifier, "identifier");
            Intrinsics.checkNotNullParameter(packageSearchCardBundleSection, "packageSearchCardBundleSection");
            this.identifier = identifier;
            this.packageSearchCardPriceSection = packageSearchCardPriceSection;
            this.packageSearchCardBundleSection = packageSearchCardBundleSection;
            this.packageSearchCardMediaSection = packageSearchCardMediaSection;
            this.packageSearchCardAction = packageSearchCardAction;
            this.packageSearchCardImpressionAnalytics = packageClientsideAnalytics;
            this.packageSearchCardMerchandisingHeader = packageSearchCardMerchandisingHeader;
            this.isPreviouslySelected = z14;
            this.accessibility = str;
        }
    }
}
