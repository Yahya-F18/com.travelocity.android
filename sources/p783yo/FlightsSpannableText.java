package p783yo;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.TextNodeElement;
import ge.EgdsGraphicText;
import ge.EgdsHeading;
import ge.EgdsIconText;
import ge.EgdsParagraph;
import ge.EgdsPlainText;
import ge.EgdsStandardLink;
import ge.EgdsStylizedText;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import ma.InterfaceC46486m0;
import org.jetbrains.annotations.NotNull;

/* compiled from: FlightsSpannableText.kt */
@Metadata(m122959d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u000e\b\u0086\b\u0018\u00002\u00020\u0001:\u0002\u0017\u001cB+\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0002\u0012\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\u000b\u001a\u00020\u0007HÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\u000e\u001a\u00020\rHÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u001a\u0010\u0013\u001a\u00020\u00122\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010HÖ\u0003¢\u0006\u0004\b\u0013\u0010\u0014R&\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u0015\u0010\u0016\u0012\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u0017\u0010\u0018R\u001d\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00028\u0006¢\u0006\f\n\u0004\b\u001b\u0010\u0016\u001a\u0004\b\u001c\u0010\u0018R\u0017\u0010\b\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\b\u001d\u0010\u001e\u001a\u0004\b\u001f\u0010\f¨\u0006 "}, m122960d2 = {"Lyo/a;", "Lma/m0;", "", "Lyo/a$a;", "contents", "Lyo/a$b;", "inlineContent", "", TextNodeElement.JSON_PROPERTY_TEXT, "<init>", "(Ljava/util/List;Ljava/util/List;Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "d", "Ljava/util/List;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Ljava/util/List;", "getContents$annotations", "()V", "e", "b", PhoneLaunchActivity.TAG, "Ljava/lang/String;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: yo.a, reason: from toString */
/* loaded from: classes14.dex */
public final /* data */ class FlightsSpannableText implements InterfaceC46486m0 {

    /* renamed from: d, reason: from kotlin metadata and from toString */
    @NotNull
    public final List<Content> contents;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    @NotNull
    public final List<InlineContent> inlineContent;

    /* renamed from: f, reason: from kotlin metadata and from toString */
    @NotNull
    public final String text;

    /* compiled from: FlightsSpannableText.kt */
    @Metadata(m122959d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u001a\b\u0086\b\u0018\u00002\u00020\u0001BU\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\t\u001a\u0004\u0018\u00010\b\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\n\u0012\b\u0010\r\u001a\u0004\u0018\u00010\f\u0012\b\u0010\u000f\u001a\u0004\u0018\u00010\u000e\u0012\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010¢\u0006\u0004\b\u0012\u0010\u0013J\u0010\u0010\u0014\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0014\u0010\u0015J\u0010\u0010\u0017\u001a\u00020\u0016HÖ\u0001¢\u0006\u0004\b\u0017\u0010\u0018J\u001a\u0010\u001b\u001a\u00020\u001a2\b\u0010\u0019\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u001b\u0010\u001cR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001d\u0010\u001e\u001a\u0004\b\u001f\u0010\u0015R\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b \u0010!\u001a\u0004\b \u0010\"R\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b#\u0010$\u001a\u0004\b#\u0010%R\u0019\u0010\t\u001a\u0004\u0018\u00010\b8\u0006¢\u0006\f\n\u0004\b&\u0010'\u001a\u0004\b(\u0010)R\u0019\u0010\u000b\u001a\u0004\u0018\u00010\n8\u0006¢\u0006\f\n\u0004\b(\u0010*\u001a\u0004\b&\u0010+R\u0019\u0010\r\u001a\u0004\u0018\u00010\f8\u0006¢\u0006\f\n\u0004\b,\u0010-\u001a\u0004\b.\u0010/R\u0019\u0010\u000f\u001a\u0004\u0018\u00010\u000e8\u0006¢\u0006\f\n\u0004\b.\u00100\u001a\u0004\b,\u00101R\u0019\u0010\u0011\u001a\u0004\u0018\u00010\u00108\u0006¢\u0006\f\n\u0004\b\u001f\u00102\u001a\u0004\b\u001d\u00103¨\u00064"}, m122960d2 = {"Lyo/a$a;", "", "", "__typename", "Lge/g4;", "egdsHeading", "Lge/l4;", "egdsIconText", "Lge/p6;", "egdsPlainText", "Lge/i6;", "egdsParagraph", "Lge/c9;", "egdsStylizedText", "Lge/x7;", "egdsStandardLink", "Lge/c4;", "egdsGraphicText", "<init>", "(Ljava/lang/String;Lge/g4;Lge/l4;Lge/p6;Lge/i6;Lge/c9;Lge/x7;Lge/c4;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "h", "b", "Lge/g4;", "()Lge/g4;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Lge/l4;", "()Lge/l4;", "d", "Lge/p6;", "e", "()Lge/p6;", "Lge/i6;", "()Lge/i6;", PhoneLaunchActivity.TAG, "Lge/c9;", "g", "()Lge/c9;", "Lge/x7;", "()Lge/x7;", "Lge/c4;", "()Lge/c4;", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: yo.a$a, reason: from toString */
    public static final /* data */ class Content {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        public final EgdsHeading egdsHeading;

        /* renamed from: c, reason: from kotlin metadata and from toString */
        public final EgdsIconText egdsIconText;

        /* renamed from: d, reason: from kotlin metadata and from toString */
        public final EgdsPlainText egdsPlainText;

        /* renamed from: e, reason: from kotlin metadata and from toString */
        public final EgdsParagraph egdsParagraph;

        /* renamed from: f, reason: from kotlin metadata and from toString */
        public final EgdsStylizedText egdsStylizedText;

        /* renamed from: g, reason: from kotlin metadata and from toString */
        public final EgdsStandardLink egdsStandardLink;

        /* renamed from: h, reason: from kotlin metadata and from toString */
        public final EgdsGraphicText egdsGraphicText;

        public Content(@NotNull String __typename, EgdsHeading egdsHeading, EgdsIconText egdsIconText, EgdsPlainText egdsPlainText, EgdsParagraph egdsParagraph, EgdsStylizedText egdsStylizedText, EgdsStandardLink egdsStandardLink, EgdsGraphicText egdsGraphicText) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            this.__typename = __typename;
            this.egdsHeading = egdsHeading;
            this.egdsIconText = egdsIconText;
            this.egdsPlainText = egdsPlainText;
            this.egdsParagraph = egdsParagraph;
            this.egdsStylizedText = egdsStylizedText;
            this.egdsStandardLink = egdsStandardLink;
            this.egdsGraphicText = egdsGraphicText;
        }

        /* renamed from: a, reason: from getter */
        public final EgdsGraphicText getEgdsGraphicText() {
            return this.egdsGraphicText;
        }

        /* renamed from: b, reason: from getter */
        public final EgdsHeading getEgdsHeading() {
            return this.egdsHeading;
        }

        /* renamed from: c, reason: from getter */
        public final EgdsIconText getEgdsIconText() {
            return this.egdsIconText;
        }

        /* renamed from: d, reason: from getter */
        public final EgdsParagraph getEgdsParagraph() {
            return this.egdsParagraph;
        }

        /* renamed from: e, reason: from getter */
        public final EgdsPlainText getEgdsPlainText() {
            return this.egdsPlainText;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Content)) {
                return false;
            }
            Content content = (Content) other;
            return Intrinsics.m123810e(this.__typename, content.__typename) && Intrinsics.m123810e(this.egdsHeading, content.egdsHeading) && Intrinsics.m123810e(this.egdsIconText, content.egdsIconText) && Intrinsics.m123810e(this.egdsPlainText, content.egdsPlainText) && Intrinsics.m123810e(this.egdsParagraph, content.egdsParagraph) && Intrinsics.m123810e(this.egdsStylizedText, content.egdsStylizedText) && Intrinsics.m123810e(this.egdsStandardLink, content.egdsStandardLink) && Intrinsics.m123810e(this.egdsGraphicText, content.egdsGraphicText);
        }

        /* renamed from: f, reason: from getter */
        public final EgdsStandardLink getEgdsStandardLink() {
            return this.egdsStandardLink;
        }

        /* renamed from: g, reason: from getter */
        public final EgdsStylizedText getEgdsStylizedText() {
            return this.egdsStylizedText;
        }

        @NotNull
        /* renamed from: h, reason: from getter */
        public final String get__typename() {
            return this.__typename;
        }

        public int hashCode() {
            int iHashCode = this.__typename.hashCode() * 31;
            EgdsHeading egdsHeading = this.egdsHeading;
            int iHashCode2 = (iHashCode + (egdsHeading == null ? 0 : egdsHeading.hashCode())) * 31;
            EgdsIconText egdsIconText = this.egdsIconText;
            int iHashCode3 = (iHashCode2 + (egdsIconText == null ? 0 : egdsIconText.hashCode())) * 31;
            EgdsPlainText egdsPlainText = this.egdsPlainText;
            int iHashCode4 = (iHashCode3 + (egdsPlainText == null ? 0 : egdsPlainText.hashCode())) * 31;
            EgdsParagraph egdsParagraph = this.egdsParagraph;
            int iHashCode5 = (iHashCode4 + (egdsParagraph == null ? 0 : egdsParagraph.hashCode())) * 31;
            EgdsStylizedText egdsStylizedText = this.egdsStylizedText;
            int iHashCode6 = (iHashCode5 + (egdsStylizedText == null ? 0 : egdsStylizedText.hashCode())) * 31;
            EgdsStandardLink egdsStandardLink = this.egdsStandardLink;
            int iHashCode7 = (iHashCode6 + (egdsStandardLink == null ? 0 : egdsStandardLink.hashCode())) * 31;
            EgdsGraphicText egdsGraphicText = this.egdsGraphicText;
            return iHashCode7 + (egdsGraphicText != null ? egdsGraphicText.hashCode() : 0);
        }

        @NotNull
        public String toString() {
            return "Content(__typename=" + this.__typename + ", egdsHeading=" + this.egdsHeading + ", egdsIconText=" + this.egdsIconText + ", egdsPlainText=" + this.egdsPlainText + ", egdsParagraph=" + this.egdsParagraph + ", egdsStylizedText=" + this.egdsStylizedText + ", egdsStandardLink=" + this.egdsStandardLink + ", egdsGraphicText=" + this.egdsGraphicText + ")";
        }
    }

    /* compiled from: FlightsSpannableText.kt */
    @Metadata(m122959d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0014\b\u0086\b\u0018\u00002\u00020\u0001BA\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\t\u001a\u0004\u0018\u00010\b\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\n\u0012\b\u0010\r\u001a\u0004\u0018\u00010\f¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0010\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0013\u001a\u00020\u0012HÖ\u0001¢\u0006\u0004\b\u0013\u0010\u0014J\u001a\u0010\u0017\u001a\u00020\u00162\b\u0010\u0015\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0017\u0010\u0018R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u001b\u0010\u0011R\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u0019\u0010\u001eR\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\u001f\u0010 \u001a\u0004\b\u001f\u0010!R\u0019\u0010\t\u001a\u0004\u0018\u00010\b8\u0006¢\u0006\f\n\u0004\b\"\u0010#\u001a\u0004\b\u001c\u0010$R\u0019\u0010\u000b\u001a\u0004\u0018\u00010\n8\u0006¢\u0006\f\n\u0004\b%\u0010&\u001a\u0004\b\"\u0010'R\u0019\u0010\r\u001a\u0004\u0018\u00010\f8\u0006¢\u0006\f\n\u0004\b\u001b\u0010(\u001a\u0004\b%\u0010)¨\u0006*"}, m122960d2 = {"Lyo/a$b;", "", "", "__typename", "Lge/c4;", "egdsGraphicText", "Lge/p6;", "egdsPlainText", "Lge/g4;", "egdsHeading", "Lge/x7;", "egdsStandardLink", "Lge/c9;", "egdsStylizedText", "<init>", "(Ljava/lang/String;Lge/c4;Lge/p6;Lge/g4;Lge/x7;Lge/c9;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", PhoneLaunchActivity.TAG, "b", "Lge/c4;", "()Lge/c4;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Lge/p6;", "()Lge/p6;", "d", "Lge/g4;", "()Lge/g4;", "e", "Lge/x7;", "()Lge/x7;", "Lge/c9;", "()Lge/c9;", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: yo.a$b, reason: from toString */
    public static final /* data */ class InlineContent {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        public final EgdsGraphicText egdsGraphicText;

        /* renamed from: c, reason: from kotlin metadata and from toString */
        public final EgdsPlainText egdsPlainText;

        /* renamed from: d, reason: from kotlin metadata and from toString */
        public final EgdsHeading egdsHeading;

        /* renamed from: e, reason: from kotlin metadata and from toString */
        public final EgdsStandardLink egdsStandardLink;

        /* renamed from: f, reason: from kotlin metadata and from toString */
        public final EgdsStylizedText egdsStylizedText;

        public InlineContent(@NotNull String __typename, EgdsGraphicText egdsGraphicText, EgdsPlainText egdsPlainText, EgdsHeading egdsHeading, EgdsStandardLink egdsStandardLink, EgdsStylizedText egdsStylizedText) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            this.__typename = __typename;
            this.egdsGraphicText = egdsGraphicText;
            this.egdsPlainText = egdsPlainText;
            this.egdsHeading = egdsHeading;
            this.egdsStandardLink = egdsStandardLink;
            this.egdsStylizedText = egdsStylizedText;
        }

        /* renamed from: a, reason: from getter */
        public final EgdsGraphicText getEgdsGraphicText() {
            return this.egdsGraphicText;
        }

        /* renamed from: b, reason: from getter */
        public final EgdsHeading getEgdsHeading() {
            return this.egdsHeading;
        }

        /* renamed from: c, reason: from getter */
        public final EgdsPlainText getEgdsPlainText() {
            return this.egdsPlainText;
        }

        /* renamed from: d, reason: from getter */
        public final EgdsStandardLink getEgdsStandardLink() {
            return this.egdsStandardLink;
        }

        /* renamed from: e, reason: from getter */
        public final EgdsStylizedText getEgdsStylizedText() {
            return this.egdsStylizedText;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof InlineContent)) {
                return false;
            }
            InlineContent inlineContent = (InlineContent) other;
            return Intrinsics.m123810e(this.__typename, inlineContent.__typename) && Intrinsics.m123810e(this.egdsGraphicText, inlineContent.egdsGraphicText) && Intrinsics.m123810e(this.egdsPlainText, inlineContent.egdsPlainText) && Intrinsics.m123810e(this.egdsHeading, inlineContent.egdsHeading) && Intrinsics.m123810e(this.egdsStandardLink, inlineContent.egdsStandardLink) && Intrinsics.m123810e(this.egdsStylizedText, inlineContent.egdsStylizedText);
        }

        @NotNull
        /* renamed from: f, reason: from getter */
        public final String get__typename() {
            return this.__typename;
        }

        public int hashCode() {
            int iHashCode = this.__typename.hashCode() * 31;
            EgdsGraphicText egdsGraphicText = this.egdsGraphicText;
            int iHashCode2 = (iHashCode + (egdsGraphicText == null ? 0 : egdsGraphicText.hashCode())) * 31;
            EgdsPlainText egdsPlainText = this.egdsPlainText;
            int iHashCode3 = (iHashCode2 + (egdsPlainText == null ? 0 : egdsPlainText.hashCode())) * 31;
            EgdsHeading egdsHeading = this.egdsHeading;
            int iHashCode4 = (iHashCode3 + (egdsHeading == null ? 0 : egdsHeading.hashCode())) * 31;
            EgdsStandardLink egdsStandardLink = this.egdsStandardLink;
            int iHashCode5 = (iHashCode4 + (egdsStandardLink == null ? 0 : egdsStandardLink.hashCode())) * 31;
            EgdsStylizedText egdsStylizedText = this.egdsStylizedText;
            return iHashCode5 + (egdsStylizedText != null ? egdsStylizedText.hashCode() : 0);
        }

        @NotNull
        public String toString() {
            return "InlineContent(__typename=" + this.__typename + ", egdsGraphicText=" + this.egdsGraphicText + ", egdsPlainText=" + this.egdsPlainText + ", egdsHeading=" + this.egdsHeading + ", egdsStandardLink=" + this.egdsStandardLink + ", egdsStylizedText=" + this.egdsStylizedText + ")";
        }
    }

    public FlightsSpannableText(@NotNull List<Content> contents, @NotNull List<InlineContent> inlineContent, @NotNull String text) {
        Intrinsics.checkNotNullParameter(contents, "contents");
        Intrinsics.checkNotNullParameter(inlineContent, "inlineContent");
        Intrinsics.checkNotNullParameter(text, "text");
        this.contents = contents;
        this.inlineContent = inlineContent;
        this.text = text;
    }

    @NotNull
    /* renamed from: a */
    public final List<Content> m269371a() {
        return this.contents;
    }

    @NotNull
    /* renamed from: b */
    public final List<InlineContent> m269372b() {
        return this.inlineContent;
    }

    @NotNull
    /* renamed from: c, reason: from getter */
    public final String getText() {
        return this.text;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof FlightsSpannableText)) {
            return false;
        }
        FlightsSpannableText flightsSpannableText = (FlightsSpannableText) other;
        return Intrinsics.m123810e(this.contents, flightsSpannableText.contents) && Intrinsics.m123810e(this.inlineContent, flightsSpannableText.inlineContent) && Intrinsics.m123810e(this.text, flightsSpannableText.text);
    }

    public int hashCode() {
        return (((this.contents.hashCode() * 31) + this.inlineContent.hashCode()) * 31) + this.text.hashCode();
    }

    @NotNull
    public String toString() {
        return "FlightsSpannableText(contents=" + this.contents + ", inlineContent=" + this.inlineContent + ", text=" + this.text + ")";
    }
}
