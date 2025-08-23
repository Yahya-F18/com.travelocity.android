package lt;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.TextNodeElement;
import ge.EgdsGraphicText;
import ge.EgdsHeading;
import ge.EgdsInlineLink;
import ge.EgdsPlainText;
import ge.EgdsStandardLink;
import ge.EgdsStylizedText;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import ma.InterfaceC46486m0;
import org.jetbrains.annotations.NotNull;

/* compiled from: ArticleSpannableText.kt */
@Metadata(m122959d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u000e\b\u0087\b\u0018\u00002\u00020\u0001:\u0002\u001a\u001dB+\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004\u0012\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0004¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\u000b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\u000e\u001a\u00020\rHÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u001a\u0010\u0013\u001a\u00020\u00122\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010HÖ\u0003¢\u0006\u0004\b\u0013\u0010\u0014R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\fR\u001d\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u001a\u0010\u001bR&\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u00048\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u001c\u0010\u0019\u0012\u0004\b\u001e\u0010\u001f\u001a\u0004\b\u001d\u0010\u001b¨\u0006 "}, m122960d2 = {"Llt/e0;", "Lma/m0;", "", TextNodeElement.JSON_PROPERTY_TEXT, "", "Llt/e0$b;", "inlineContent", "Llt/e0$a;", "contents", "<init>", "(Ljava/lang/String;Ljava/util/List;Ljava/util/List;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "d", "Ljava/lang/String;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "e", "Ljava/util/List;", "b", "()Ljava/util/List;", PhoneLaunchActivity.TAG, PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "getContents$annotations", "()V", "help-center_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: lt.e0, reason: from toString */
/* loaded from: classes14.dex */
public final /* data */ class ArticleSpannableText implements InterfaceC46486m0 {

    /* renamed from: d, reason: from kotlin metadata and from toString */
    @NotNull
    public final String text;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    @NotNull
    public final List<InlineContent> inlineContent;

    /* renamed from: f, reason: from kotlin metadata and from toString */
    @NotNull
    public final List<Content> contents;

    /* compiled from: ArticleSpannableText.kt */
    @Metadata(m122959d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0017\b\u0087\b\u0018\u00002\u00020\u0001BK\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\t\u001a\u0004\u0018\u00010\b\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\n\u0012\b\u0010\r\u001a\u0004\u0018\u00010\f\u0012\b\u0010\u000f\u001a\u0004\u0018\u00010\u000e¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0012\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0012\u0010\u0013J\u0010\u0010\u0015\u001a\u00020\u0014HÖ\u0001¢\u0006\u0004\b\u0015\u0010\u0016J\u001a\u0010\u0019\u001a\u00020\u00182\b\u0010\u0017\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0019\u0010\u001aR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u001d\u0010\u0013R\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u001e\u0010\u001f\u001a\u0004\b\u001e\u0010 R\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b!\u0010\"\u001a\u0004\b#\u0010$R\u0019\u0010\t\u001a\u0004\u0018\u00010\b8\u0006¢\u0006\f\n\u0004\b%\u0010&\u001a\u0004\b%\u0010'R\u0019\u0010\u000b\u001a\u0004\u0018\u00010\n8\u0006¢\u0006\f\n\u0004\b(\u0010)\u001a\u0004\b(\u0010*R\u0019\u0010\r\u001a\u0004\u0018\u00010\f8\u0006¢\u0006\f\n\u0004\b#\u0010+\u001a\u0004\b\u001b\u0010,R\u0019\u0010\u000f\u001a\u0004\u0018\u00010\u000e8\u0006¢\u0006\f\n\u0004\b\u001d\u0010-\u001a\u0004\b!\u0010.¨\u0006/"}, m122960d2 = {"Llt/e0$a;", "", "", "__typename", "Lge/g4;", "egdsHeading", "Lge/c9;", "egdsStylizedText", "Lge/p6;", "egdsPlainText", "Lge/x7;", "egdsStandardLink", "Lge/c4;", "egdsGraphicText", "Lge/y4;", "egdsInlineLink", "<init>", "(Ljava/lang/String;Lge/g4;Lge/c9;Lge/p6;Lge/x7;Lge/c4;Lge/y4;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "g", "b", "Lge/g4;", "()Lge/g4;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Lge/c9;", PhoneLaunchActivity.TAG, "()Lge/c9;", "d", "Lge/p6;", "()Lge/p6;", "e", "Lge/x7;", "()Lge/x7;", "Lge/c4;", "()Lge/c4;", "Lge/y4;", "()Lge/y4;", "help-center_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: lt.e0$a, reason: from toString */
    public static final /* data */ class Content {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        public final EgdsHeading egdsHeading;

        /* renamed from: c, reason: from kotlin metadata and from toString */
        public final EgdsStylizedText egdsStylizedText;

        /* renamed from: d, reason: from kotlin metadata and from toString */
        public final EgdsPlainText egdsPlainText;

        /* renamed from: e, reason: from kotlin metadata and from toString */
        public final EgdsStandardLink egdsStandardLink;

        /* renamed from: f, reason: from kotlin metadata and from toString */
        public final EgdsGraphicText egdsGraphicText;

        /* renamed from: g, reason: from kotlin metadata and from toString */
        public final EgdsInlineLink egdsInlineLink;

        public Content(@NotNull String __typename, EgdsHeading egdsHeading, EgdsStylizedText egdsStylizedText, EgdsPlainText egdsPlainText, EgdsStandardLink egdsStandardLink, EgdsGraphicText egdsGraphicText, EgdsInlineLink egdsInlineLink) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            this.__typename = __typename;
            this.egdsHeading = egdsHeading;
            this.egdsStylizedText = egdsStylizedText;
            this.egdsPlainText = egdsPlainText;
            this.egdsStandardLink = egdsStandardLink;
            this.egdsGraphicText = egdsGraphicText;
            this.egdsInlineLink = egdsInlineLink;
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
        public final EgdsInlineLink getEgdsInlineLink() {
            return this.egdsInlineLink;
        }

        /* renamed from: d, reason: from getter */
        public final EgdsPlainText getEgdsPlainText() {
            return this.egdsPlainText;
        }

        /* renamed from: e, reason: from getter */
        public final EgdsStandardLink getEgdsStandardLink() {
            return this.egdsStandardLink;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Content)) {
                return false;
            }
            Content content = (Content) other;
            return Intrinsics.m123810e(this.__typename, content.__typename) && Intrinsics.m123810e(this.egdsHeading, content.egdsHeading) && Intrinsics.m123810e(this.egdsStylizedText, content.egdsStylizedText) && Intrinsics.m123810e(this.egdsPlainText, content.egdsPlainText) && Intrinsics.m123810e(this.egdsStandardLink, content.egdsStandardLink) && Intrinsics.m123810e(this.egdsGraphicText, content.egdsGraphicText) && Intrinsics.m123810e(this.egdsInlineLink, content.egdsInlineLink);
        }

        /* renamed from: f, reason: from getter */
        public final EgdsStylizedText getEgdsStylizedText() {
            return this.egdsStylizedText;
        }

        @NotNull
        /* renamed from: g, reason: from getter */
        public final String get__typename() {
            return this.__typename;
        }

        public int hashCode() {
            int iHashCode = this.__typename.hashCode() * 31;
            EgdsHeading egdsHeading = this.egdsHeading;
            int iHashCode2 = (iHashCode + (egdsHeading == null ? 0 : egdsHeading.hashCode())) * 31;
            EgdsStylizedText egdsStylizedText = this.egdsStylizedText;
            int iHashCode3 = (iHashCode2 + (egdsStylizedText == null ? 0 : egdsStylizedText.hashCode())) * 31;
            EgdsPlainText egdsPlainText = this.egdsPlainText;
            int iHashCode4 = (iHashCode3 + (egdsPlainText == null ? 0 : egdsPlainText.hashCode())) * 31;
            EgdsStandardLink egdsStandardLink = this.egdsStandardLink;
            int iHashCode5 = (iHashCode4 + (egdsStandardLink == null ? 0 : egdsStandardLink.hashCode())) * 31;
            EgdsGraphicText egdsGraphicText = this.egdsGraphicText;
            int iHashCode6 = (iHashCode5 + (egdsGraphicText == null ? 0 : egdsGraphicText.hashCode())) * 31;
            EgdsInlineLink egdsInlineLink = this.egdsInlineLink;
            return iHashCode6 + (egdsInlineLink != null ? egdsInlineLink.hashCode() : 0);
        }

        @NotNull
        public String toString() {
            return "Content(__typename=" + this.__typename + ", egdsHeading=" + this.egdsHeading + ", egdsStylizedText=" + this.egdsStylizedText + ", egdsPlainText=" + this.egdsPlainText + ", egdsStandardLink=" + this.egdsStandardLink + ", egdsGraphicText=" + this.egdsGraphicText + ", egdsInlineLink=" + this.egdsInlineLink + ")";
        }
    }

    /* compiled from: ArticleSpannableText.kt */
    @Metadata(m122959d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0017\b\u0087\b\u0018\u00002\u00020\u0001BK\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\t\u001a\u0004\u0018\u00010\b\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\n\u0012\b\u0010\r\u001a\u0004\u0018\u00010\f\u0012\b\u0010\u000f\u001a\u0004\u0018\u00010\u000e¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0012\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0012\u0010\u0013J\u0010\u0010\u0015\u001a\u00020\u0014HÖ\u0001¢\u0006\u0004\b\u0015\u0010\u0016J\u001a\u0010\u0019\u001a\u00020\u00182\b\u0010\u0017\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0019\u0010\u001aR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u001d\u0010\u0013R\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u001e\u0010\u001f\u001a\u0004\b\u001e\u0010 R\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b!\u0010\"\u001a\u0004\b#\u0010$R\u0019\u0010\t\u001a\u0004\u0018\u00010\b8\u0006¢\u0006\f\n\u0004\b%\u0010&\u001a\u0004\b%\u0010'R\u0019\u0010\u000b\u001a\u0004\u0018\u00010\n8\u0006¢\u0006\f\n\u0004\b(\u0010)\u001a\u0004\b(\u0010*R\u0019\u0010\r\u001a\u0004\u0018\u00010\f8\u0006¢\u0006\f\n\u0004\b#\u0010+\u001a\u0004\b\u001b\u0010,R\u0019\u0010\u000f\u001a\u0004\u0018\u00010\u000e8\u0006¢\u0006\f\n\u0004\b\u001d\u0010-\u001a\u0004\b!\u0010.¨\u0006/"}, m122960d2 = {"Llt/e0$b;", "", "", "__typename", "Lge/g4;", "egdsHeading", "Lge/c9;", "egdsStylizedText", "Lge/p6;", "egdsPlainText", "Lge/x7;", "egdsStandardLink", "Lge/c4;", "egdsGraphicText", "Lge/y4;", "egdsInlineLink", "<init>", "(Ljava/lang/String;Lge/g4;Lge/c9;Lge/p6;Lge/x7;Lge/c4;Lge/y4;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "g", "b", "Lge/g4;", "()Lge/g4;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Lge/c9;", PhoneLaunchActivity.TAG, "()Lge/c9;", "d", "Lge/p6;", "()Lge/p6;", "e", "Lge/x7;", "()Lge/x7;", "Lge/c4;", "()Lge/c4;", "Lge/y4;", "()Lge/y4;", "help-center_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: lt.e0$b, reason: from toString */
    public static final /* data */ class InlineContent {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        public final EgdsHeading egdsHeading;

        /* renamed from: c, reason: from kotlin metadata and from toString */
        public final EgdsStylizedText egdsStylizedText;

        /* renamed from: d, reason: from kotlin metadata and from toString */
        public final EgdsPlainText egdsPlainText;

        /* renamed from: e, reason: from kotlin metadata and from toString */
        public final EgdsStandardLink egdsStandardLink;

        /* renamed from: f, reason: from kotlin metadata and from toString */
        public final EgdsGraphicText egdsGraphicText;

        /* renamed from: g, reason: from kotlin metadata and from toString */
        public final EgdsInlineLink egdsInlineLink;

        public InlineContent(@NotNull String __typename, EgdsHeading egdsHeading, EgdsStylizedText egdsStylizedText, EgdsPlainText egdsPlainText, EgdsStandardLink egdsStandardLink, EgdsGraphicText egdsGraphicText, EgdsInlineLink egdsInlineLink) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            this.__typename = __typename;
            this.egdsHeading = egdsHeading;
            this.egdsStylizedText = egdsStylizedText;
            this.egdsPlainText = egdsPlainText;
            this.egdsStandardLink = egdsStandardLink;
            this.egdsGraphicText = egdsGraphicText;
            this.egdsInlineLink = egdsInlineLink;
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
        public final EgdsInlineLink getEgdsInlineLink() {
            return this.egdsInlineLink;
        }

        /* renamed from: d, reason: from getter */
        public final EgdsPlainText getEgdsPlainText() {
            return this.egdsPlainText;
        }

        /* renamed from: e, reason: from getter */
        public final EgdsStandardLink getEgdsStandardLink() {
            return this.egdsStandardLink;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof InlineContent)) {
                return false;
            }
            InlineContent inlineContent = (InlineContent) other;
            return Intrinsics.m123810e(this.__typename, inlineContent.__typename) && Intrinsics.m123810e(this.egdsHeading, inlineContent.egdsHeading) && Intrinsics.m123810e(this.egdsStylizedText, inlineContent.egdsStylizedText) && Intrinsics.m123810e(this.egdsPlainText, inlineContent.egdsPlainText) && Intrinsics.m123810e(this.egdsStandardLink, inlineContent.egdsStandardLink) && Intrinsics.m123810e(this.egdsGraphicText, inlineContent.egdsGraphicText) && Intrinsics.m123810e(this.egdsInlineLink, inlineContent.egdsInlineLink);
        }

        /* renamed from: f, reason: from getter */
        public final EgdsStylizedText getEgdsStylizedText() {
            return this.egdsStylizedText;
        }

        @NotNull
        /* renamed from: g, reason: from getter */
        public final String get__typename() {
            return this.__typename;
        }

        public int hashCode() {
            int iHashCode = this.__typename.hashCode() * 31;
            EgdsHeading egdsHeading = this.egdsHeading;
            int iHashCode2 = (iHashCode + (egdsHeading == null ? 0 : egdsHeading.hashCode())) * 31;
            EgdsStylizedText egdsStylizedText = this.egdsStylizedText;
            int iHashCode3 = (iHashCode2 + (egdsStylizedText == null ? 0 : egdsStylizedText.hashCode())) * 31;
            EgdsPlainText egdsPlainText = this.egdsPlainText;
            int iHashCode4 = (iHashCode3 + (egdsPlainText == null ? 0 : egdsPlainText.hashCode())) * 31;
            EgdsStandardLink egdsStandardLink = this.egdsStandardLink;
            int iHashCode5 = (iHashCode4 + (egdsStandardLink == null ? 0 : egdsStandardLink.hashCode())) * 31;
            EgdsGraphicText egdsGraphicText = this.egdsGraphicText;
            int iHashCode6 = (iHashCode5 + (egdsGraphicText == null ? 0 : egdsGraphicText.hashCode())) * 31;
            EgdsInlineLink egdsInlineLink = this.egdsInlineLink;
            return iHashCode6 + (egdsInlineLink != null ? egdsInlineLink.hashCode() : 0);
        }

        @NotNull
        public String toString() {
            return "InlineContent(__typename=" + this.__typename + ", egdsHeading=" + this.egdsHeading + ", egdsStylizedText=" + this.egdsStylizedText + ", egdsPlainText=" + this.egdsPlainText + ", egdsStandardLink=" + this.egdsStandardLink + ", egdsGraphicText=" + this.egdsGraphicText + ", egdsInlineLink=" + this.egdsInlineLink + ")";
        }
    }

    public ArticleSpannableText(@NotNull String text, @NotNull List<InlineContent> inlineContent, @NotNull List<Content> contents) {
        Intrinsics.checkNotNullParameter(text, "text");
        Intrinsics.checkNotNullParameter(inlineContent, "inlineContent");
        Intrinsics.checkNotNullParameter(contents, "contents");
        this.text = text;
        this.inlineContent = inlineContent;
        this.contents = contents;
    }

    @NotNull
    /* renamed from: a */
    public final List<Content> m142591a() {
        return this.contents;
    }

    @NotNull
    /* renamed from: b */
    public final List<InlineContent> m142592b() {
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
        if (!(other instanceof ArticleSpannableText)) {
            return false;
        }
        ArticleSpannableText articleSpannableText = (ArticleSpannableText) other;
        return Intrinsics.m123810e(this.text, articleSpannableText.text) && Intrinsics.m123810e(this.inlineContent, articleSpannableText.inlineContent) && Intrinsics.m123810e(this.contents, articleSpannableText.contents);
    }

    public int hashCode() {
        return (((this.text.hashCode() * 31) + this.inlineContent.hashCode()) * 31) + this.contents.hashCode();
    }

    @NotNull
    public String toString() {
        return "ArticleSpannableText(text=" + this.text + ", inlineContent=" + this.inlineContent + ", contents=" + this.contents + ")";
    }
}
