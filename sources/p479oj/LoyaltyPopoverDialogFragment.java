package p479oj;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.ClickstreamPayload;
import com.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys;
import ge.EgdsButton;
import ge.EgdsStylizedText;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import ma.InterfaceC46486m0;
import org.jetbrains.annotations.NotNull;

/* compiled from: LoyaltyPopoverDialogFragment.kt */
@Metadata(m122959d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0015\b\u0087\b\u0018\u00002\u00020\u0001:\u0004\u001f#'\u001aBE\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u000e\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005\u0012\b\u0010\t\u001a\u0004\u0018\u00010\b\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\n\u0012\b\u0010\r\u001a\u0004\u0018\u00010\f¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0010\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0013\u001a\u00020\u0012HÖ\u0001¢\u0006\u0004\b\u0013\u0010\u0014J\u001a\u0010\u0018\u001a\u00020\u00172\b\u0010\u0016\u001a\u0004\u0018\u00010\u0015HÖ\u0003¢\u0006\u0004\b\u0018\u0010\u0019R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u001c\u0010\u0011R\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001d\u0010\u001b\u001a\u0004\b\u001a\u0010\u0011R\u001f\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u00058\u0006¢\u0006\f\n\u0004\b\u001c\u0010\u001e\u001a\u0004\b\u001f\u0010 R\u0019\u0010\t\u001a\u0004\u0018\u00010\b8\u0006¢\u0006\f\n\u0004\b!\u0010\"\u001a\u0004\b#\u0010$R\u0019\u0010\u000b\u001a\u0004\u0018\u00010\n8\u0006¢\u0006\f\n\u0004\b%\u0010&\u001a\u0004\b'\u0010(R\u0019\u0010\r\u001a\u0004\u0018\u00010\f8\u0006¢\u0006\f\n\u0004\b)\u0010*\u001a\u0004\b\u001d\u0010+¨\u0006,"}, m122960d2 = {"Loj/n0;", "Lma/m0;", "", "__typename", "heading", "", "Loj/n0$c;", "contents", "Loj/n0$b;", OTUXParamsKeys.OT_UX_CLOSE_BUTTON, "Loj/n0$a;", "closeAnalytics", "Loj/n0$d;", "impressionAnalytics", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Loj/n0$b;Loj/n0$a;Loj/n0$d;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "d", "Ljava/lang/String;", PhoneLaunchActivity.TAG, "e", "Ljava/util/List;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "()Ljava/util/List;", "g", "Loj/n0$b;", "b", "()Loj/n0$b;", "h", "Loj/n0$a;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Loj/n0$a;", "i", "Loj/n0$d;", "()Loj/n0$d;", "loyalty_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: oj.n0, reason: from toString */
/* loaded from: classes13.dex */
public final /* data */ class LoyaltyPopoverDialogFragment implements InterfaceC46486m0 {

    /* renamed from: d, reason: from kotlin metadata and from toString */
    @NotNull
    public final String __typename;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    @NotNull
    public final String heading;

    /* renamed from: f, reason: from kotlin metadata and from toString */
    public final List<Content> contents;

    /* renamed from: g, reason: from kotlin metadata and from toString */
    public final CloseButton closeButton;

    /* renamed from: h, reason: from kotlin metadata and from toString */
    public final CloseAnalytics closeAnalytics;

    /* renamed from: i, reason: from kotlin metadata and from toString */
    public final ImpressionAnalytics impressionAnalytics;

    /* compiled from: LoyaltyPopoverDialogFragment.kt */
    @Metadata(m122959d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B+\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\t\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u0010\u001a\u00020\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0010\u0010\u0011R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\nR\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0013\u001a\u0004\b\u0016\u0010\nR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0013\u001a\u0004\b\u0012\u0010\nR\u0019\u0010\u0006\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0013\u001a\u0004\b\u0015\u0010\n¨\u0006\u0017"}, m122960d2 = {"Loj/n0$a;", "", "", "__typename", "payload", "eventName", ClickstreamPayload.JSON_PROPERTY_EVENT_VERSION, "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "d", "b", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "loyalty_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: oj.n0$a, reason: from toString */
    public static final /* data */ class CloseAnalytics {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final String payload;

        /* renamed from: c, reason: from kotlin metadata and from toString */
        public final String eventName;

        /* renamed from: d, reason: from kotlin metadata and from toString */
        public final String eventVersion;

        public CloseAnalytics(@NotNull String __typename, @NotNull String payload, String str, String str2) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(payload, "payload");
            this.__typename = __typename;
            this.payload = payload;
            this.eventName = str;
            this.eventVersion = str2;
        }

        /* renamed from: a, reason: from getter */
        public final String getEventName() {
            return this.eventName;
        }

        /* renamed from: b, reason: from getter */
        public final String getEventVersion() {
            return this.eventVersion;
        }

        @NotNull
        /* renamed from: c, reason: from getter */
        public final String getPayload() {
            return this.payload;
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
            if (!(other instanceof CloseAnalytics)) {
                return false;
            }
            CloseAnalytics closeAnalytics = (CloseAnalytics) other;
            return Intrinsics.m123810e(this.__typename, closeAnalytics.__typename) && Intrinsics.m123810e(this.payload, closeAnalytics.payload) && Intrinsics.m123810e(this.eventName, closeAnalytics.eventName) && Intrinsics.m123810e(this.eventVersion, closeAnalytics.eventVersion);
        }

        public int hashCode() {
            int iHashCode = ((this.__typename.hashCode() * 31) + this.payload.hashCode()) * 31;
            String str = this.eventName;
            int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
            String str2 = this.eventVersion;
            return iHashCode2 + (str2 != null ? str2.hashCode() : 0);
        }

        @NotNull
        public String toString() {
            return "CloseAnalytics(__typename=" + this.__typename + ", payload=" + this.payload + ", eventName=" + this.eventName + ", eventVersion=" + this.eventVersion + ")";
        }
    }

    /* compiled from: LoyaltyPopoverDialogFragment.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Loj/n0$b;", "", "", "__typename", "Lge/m1;", "egdsButton", "<init>", "(Ljava/lang/String;Lge/m1;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lge/m1;", "()Lge/m1;", "loyalty_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: oj.n0$b, reason: from toString */
    public static final /* data */ class CloseButton {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final EgdsButton egdsButton;

        public CloseButton(@NotNull String __typename, @NotNull EgdsButton egdsButton) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(egdsButton, "egdsButton");
            this.__typename = __typename;
            this.egdsButton = egdsButton;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final EgdsButton getEgdsButton() {
            return this.egdsButton;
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
            if (!(other instanceof CloseButton)) {
                return false;
            }
            CloseButton closeButton = (CloseButton) other;
            return Intrinsics.m123810e(this.__typename, closeButton.__typename) && Intrinsics.m123810e(this.egdsButton, closeButton.egdsButton);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.egdsButton.hashCode();
        }

        @NotNull
        public String toString() {
            return "CloseButton(__typename=" + this.__typename + ", egdsButton=" + this.egdsButton + ")";
        }
    }

    /* compiled from: LoyaltyPopoverDialogFragment.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Loj/n0$c;", "", "", "__typename", "Lge/c9;", "egdsStylizedText", "<init>", "(Ljava/lang/String;Lge/c9;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lge/c9;", "()Lge/c9;", "loyalty_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: oj.n0$c, reason: from toString */
    public static final /* data */ class Content {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        public final EgdsStylizedText egdsStylizedText;

        public Content(@NotNull String __typename, EgdsStylizedText egdsStylizedText) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            this.__typename = __typename;
            this.egdsStylizedText = egdsStylizedText;
        }

        /* renamed from: a, reason: from getter */
        public final EgdsStylizedText getEgdsStylizedText() {
            return this.egdsStylizedText;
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
            if (!(other instanceof Content)) {
                return false;
            }
            Content content = (Content) other;
            return Intrinsics.m123810e(this.__typename, content.__typename) && Intrinsics.m123810e(this.egdsStylizedText, content.egdsStylizedText);
        }

        public int hashCode() {
            int iHashCode = this.__typename.hashCode() * 31;
            EgdsStylizedText egdsStylizedText = this.egdsStylizedText;
            return iHashCode + (egdsStylizedText == null ? 0 : egdsStylizedText.hashCode());
        }

        @NotNull
        public String toString() {
            return "Content(__typename=" + this.__typename + ", egdsStylizedText=" + this.egdsStylizedText + ")";
        }
    }

    /* compiled from: LoyaltyPopoverDialogFragment.kt */
    @Metadata(m122959d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B+\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\t\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u0010\u001a\u00020\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0010\u0010\u0011R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\nR\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0013\u001a\u0004\b\u0016\u0010\nR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0013\u001a\u0004\b\u0012\u0010\nR\u0019\u0010\u0006\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0013\u001a\u0004\b\u0015\u0010\n¨\u0006\u0017"}, m122960d2 = {"Loj/n0$d;", "", "", "__typename", "payload", "eventName", ClickstreamPayload.JSON_PROPERTY_EVENT_VERSION, "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "d", "b", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "loyalty_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: oj.n0$d, reason: from toString */
    public static final /* data */ class ImpressionAnalytics {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final String payload;

        /* renamed from: c, reason: from kotlin metadata and from toString */
        public final String eventName;

        /* renamed from: d, reason: from kotlin metadata and from toString */
        public final String eventVersion;

        public ImpressionAnalytics(@NotNull String __typename, @NotNull String payload, String str, String str2) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(payload, "payload");
            this.__typename = __typename;
            this.payload = payload;
            this.eventName = str;
            this.eventVersion = str2;
        }

        /* renamed from: a, reason: from getter */
        public final String getEventName() {
            return this.eventName;
        }

        /* renamed from: b, reason: from getter */
        public final String getEventVersion() {
            return this.eventVersion;
        }

        @NotNull
        /* renamed from: c, reason: from getter */
        public final String getPayload() {
            return this.payload;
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
            if (!(other instanceof ImpressionAnalytics)) {
                return false;
            }
            ImpressionAnalytics impressionAnalytics = (ImpressionAnalytics) other;
            return Intrinsics.m123810e(this.__typename, impressionAnalytics.__typename) && Intrinsics.m123810e(this.payload, impressionAnalytics.payload) && Intrinsics.m123810e(this.eventName, impressionAnalytics.eventName) && Intrinsics.m123810e(this.eventVersion, impressionAnalytics.eventVersion);
        }

        public int hashCode() {
            int iHashCode = ((this.__typename.hashCode() * 31) + this.payload.hashCode()) * 31;
            String str = this.eventName;
            int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
            String str2 = this.eventVersion;
            return iHashCode2 + (str2 != null ? str2.hashCode() : 0);
        }

        @NotNull
        public String toString() {
            return "ImpressionAnalytics(__typename=" + this.__typename + ", payload=" + this.payload + ", eventName=" + this.eventName + ", eventVersion=" + this.eventVersion + ")";
        }
    }

    public LoyaltyPopoverDialogFragment(@NotNull String __typename, @NotNull String heading, List<Content> list, CloseButton closeButton, CloseAnalytics closeAnalytics, ImpressionAnalytics impressionAnalytics) {
        Intrinsics.checkNotNullParameter(__typename, "__typename");
        Intrinsics.checkNotNullParameter(heading, "heading");
        this.__typename = __typename;
        this.heading = heading;
        this.contents = list;
        this.closeButton = closeButton;
        this.closeAnalytics = closeAnalytics;
        this.impressionAnalytics = impressionAnalytics;
    }

    /* renamed from: a, reason: from getter */
    public final CloseAnalytics getCloseAnalytics() {
        return this.closeAnalytics;
    }

    /* renamed from: b, reason: from getter */
    public final CloseButton getCloseButton() {
        return this.closeButton;
    }

    /* renamed from: c */
    public final List<Content> m180425c() {
        return this.contents;
    }

    @NotNull
    /* renamed from: d, reason: from getter */
    public final String getHeading() {
        return this.heading;
    }

    /* renamed from: e, reason: from getter */
    public final ImpressionAnalytics getImpressionAnalytics() {
        return this.impressionAnalytics;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof LoyaltyPopoverDialogFragment)) {
            return false;
        }
        LoyaltyPopoverDialogFragment loyaltyPopoverDialogFragment = (LoyaltyPopoverDialogFragment) other;
        return Intrinsics.m123810e(this.__typename, loyaltyPopoverDialogFragment.__typename) && Intrinsics.m123810e(this.heading, loyaltyPopoverDialogFragment.heading) && Intrinsics.m123810e(this.contents, loyaltyPopoverDialogFragment.contents) && Intrinsics.m123810e(this.closeButton, loyaltyPopoverDialogFragment.closeButton) && Intrinsics.m123810e(this.closeAnalytics, loyaltyPopoverDialogFragment.closeAnalytics) && Intrinsics.m123810e(this.impressionAnalytics, loyaltyPopoverDialogFragment.impressionAnalytics);
    }

    @NotNull
    /* renamed from: f, reason: from getter */
    public final String get__typename() {
        return this.__typename;
    }

    public int hashCode() {
        int iHashCode = ((this.__typename.hashCode() * 31) + this.heading.hashCode()) * 31;
        List<Content> list = this.contents;
        int iHashCode2 = (iHashCode + (list == null ? 0 : list.hashCode())) * 31;
        CloseButton closeButton = this.closeButton;
        int iHashCode3 = (iHashCode2 + (closeButton == null ? 0 : closeButton.hashCode())) * 31;
        CloseAnalytics closeAnalytics = this.closeAnalytics;
        int iHashCode4 = (iHashCode3 + (closeAnalytics == null ? 0 : closeAnalytics.hashCode())) * 31;
        ImpressionAnalytics impressionAnalytics = this.impressionAnalytics;
        return iHashCode4 + (impressionAnalytics != null ? impressionAnalytics.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "LoyaltyPopoverDialogFragment(__typename=" + this.__typename + ", heading=" + this.heading + ", contents=" + this.contents + ", closeButton=" + this.closeButton + ", closeAnalytics=" + this.closeAnalytics + ", impressionAnalytics=" + this.impressionAnalytics + ")";
    }
}
