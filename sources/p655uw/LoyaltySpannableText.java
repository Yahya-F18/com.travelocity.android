package p655uw;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.TextNodeElement;
import ge.EgdsGraphicText;
import ge.EgdsHeading;
import ge.EgdsInlineLink;
import ge.EgdsPlainText;
import ge.EgdsStandardLink;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import ma.InterfaceC46486m0;
import org.jetbrains.annotations.NotNull;
import re.EgdsStylizedTextFragment;

/* compiled from: LoyaltySpannableText.kt */
@Metadata(m122959d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\n\b\u0086\b\u0018\u00002\u00020\u0001:\u0001\u0015B\u001d\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\t\u001a\u00020\u0005HÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u0011\u001a\u00020\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\u000eHÖ\u0003¢\u0006\u0004\b\u0011\u0010\u0012R\u001d\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016R\u0017\u0010\u0006\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0019\u0010\n¨\u0006\u001a"}, m122960d2 = {"Luw/h;", "Lma/m0;", "", "Luw/h$a;", "inlineContent", "", TextNodeElement.JSON_PROPERTY_TEXT, "<init>", "(Ljava/util/List;Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "d", "Ljava/util/List;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Ljava/util/List;", "e", "Ljava/lang/String;", "b", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: uw.h, reason: from toString */
/* loaded from: classes15.dex */
public final /* data */ class LoyaltySpannableText implements InterfaceC46486m0 {

    /* renamed from: d, reason: from kotlin metadata and from toString */
    @NotNull
    public final List<InlineContent> inlineContent;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    @NotNull
    public final String text;

    /* compiled from: LoyaltySpannableText.kt */
    @Metadata(m122959d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0017\b\u0086\b\u0018\u00002\u00020\u0001BK\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\t\u001a\u0004\u0018\u00010\b\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\n\u0012\b\u0010\r\u001a\u0004\u0018\u00010\f\u0012\b\u0010\u000f\u001a\u0004\u0018\u00010\u000e¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0012\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0012\u0010\u0013J\u0010\u0010\u0015\u001a\u00020\u0014HÖ\u0001¢\u0006\u0004\b\u0015\u0010\u0016J\u001a\u0010\u0019\u001a\u00020\u00182\b\u0010\u0017\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0019\u0010\u001aR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u001d\u0010\u0013R\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u001e\u0010\u001f\u001a\u0004\b\u001b\u0010 R\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b!\u0010\"\u001a\u0004\b#\u0010$R\u0019\u0010\t\u001a\u0004\u0018\u00010\b8\u0006¢\u0006\f\n\u0004\b#\u0010%\u001a\u0004\b\u001e\u0010&R\u0019\u0010\u000b\u001a\u0004\u0018\u00010\n8\u0006¢\u0006\f\n\u0004\b'\u0010(\u001a\u0004\b'\u0010)R\u0019\u0010\r\u001a\u0004\u0018\u00010\f8\u0006¢\u0006\f\n\u0004\b*\u0010+\u001a\u0004\b!\u0010,R\u0019\u0010\u000f\u001a\u0004\u0018\u00010\u000e8\u0006¢\u0006\f\n\u0004\b\u001d\u0010-\u001a\u0004\b*\u0010.¨\u0006/"}, m122960d2 = {"Luw/h$a;", "", "", "__typename", "Lge/c4;", "egdsGraphicText", "Lge/p6;", "egdsPlainText", "Lge/g4;", "egdsHeading", "Lge/x7;", "egdsStandardLink", "Lge/y4;", "egdsInlineLink", "Lre/fu;", "egdsStylizedTextFragment", "<init>", "(Ljava/lang/String;Lge/c4;Lge/p6;Lge/g4;Lge/x7;Lge/y4;Lre/fu;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "g", "b", "Lge/c4;", "()Lge/c4;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Lge/p6;", "d", "()Lge/p6;", "Lge/g4;", "()Lge/g4;", "e", "Lge/x7;", "()Lge/x7;", PhoneLaunchActivity.TAG, "Lge/y4;", "()Lge/y4;", "Lre/fu;", "()Lre/fu;", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: uw.h$a, reason: from toString */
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
        public final EgdsInlineLink egdsInlineLink;

        /* renamed from: g, reason: from kotlin metadata and from toString */
        public final EgdsStylizedTextFragment egdsStylizedTextFragment;

        public InlineContent(@NotNull String __typename, EgdsGraphicText egdsGraphicText, EgdsPlainText egdsPlainText, EgdsHeading egdsHeading, EgdsStandardLink egdsStandardLink, EgdsInlineLink egdsInlineLink, EgdsStylizedTextFragment egdsStylizedTextFragment) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            this.__typename = __typename;
            this.egdsGraphicText = egdsGraphicText;
            this.egdsPlainText = egdsPlainText;
            this.egdsHeading = egdsHeading;
            this.egdsStandardLink = egdsStandardLink;
            this.egdsInlineLink = egdsInlineLink;
            this.egdsStylizedTextFragment = egdsStylizedTextFragment;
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
            return Intrinsics.m123810e(this.__typename, inlineContent.__typename) && Intrinsics.m123810e(this.egdsGraphicText, inlineContent.egdsGraphicText) && Intrinsics.m123810e(this.egdsPlainText, inlineContent.egdsPlainText) && Intrinsics.m123810e(this.egdsHeading, inlineContent.egdsHeading) && Intrinsics.m123810e(this.egdsStandardLink, inlineContent.egdsStandardLink) && Intrinsics.m123810e(this.egdsInlineLink, inlineContent.egdsInlineLink) && Intrinsics.m123810e(this.egdsStylizedTextFragment, inlineContent.egdsStylizedTextFragment);
        }

        /* renamed from: f, reason: from getter */
        public final EgdsStylizedTextFragment getEgdsStylizedTextFragment() {
            return this.egdsStylizedTextFragment;
        }

        @NotNull
        /* renamed from: g, reason: from getter */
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
            EgdsInlineLink egdsInlineLink = this.egdsInlineLink;
            int iHashCode6 = (iHashCode5 + (egdsInlineLink == null ? 0 : egdsInlineLink.hashCode())) * 31;
            EgdsStylizedTextFragment egdsStylizedTextFragment = this.egdsStylizedTextFragment;
            return iHashCode6 + (egdsStylizedTextFragment != null ? egdsStylizedTextFragment.hashCode() : 0);
        }

        @NotNull
        public String toString() {
            return "InlineContent(__typename=" + this.__typename + ", egdsGraphicText=" + this.egdsGraphicText + ", egdsPlainText=" + this.egdsPlainText + ", egdsHeading=" + this.egdsHeading + ", egdsStandardLink=" + this.egdsStandardLink + ", egdsInlineLink=" + this.egdsInlineLink + ", egdsStylizedTextFragment=" + this.egdsStylizedTextFragment + ")";
        }
    }

    public LoyaltySpannableText(@NotNull List<InlineContent> inlineContent, @NotNull String text) {
        Intrinsics.checkNotNullParameter(inlineContent, "inlineContent");
        Intrinsics.checkNotNullParameter(text, "text");
        this.inlineContent = inlineContent;
        this.text = text;
    }

    @NotNull
    /* renamed from: a */
    public final List<InlineContent> m240129a() {
        return this.inlineContent;
    }

    @NotNull
    /* renamed from: b, reason: from getter */
    public final String getText() {
        return this.text;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof LoyaltySpannableText)) {
            return false;
        }
        LoyaltySpannableText loyaltySpannableText = (LoyaltySpannableText) other;
        return Intrinsics.m123810e(this.inlineContent, loyaltySpannableText.inlineContent) && Intrinsics.m123810e(this.text, loyaltySpannableText.text);
    }

    public int hashCode() {
        return (this.inlineContent.hashCode() * 31) + this.text.hashCode();
    }

    @NotNull
    public String toString() {
        return "LoyaltySpannableText(inlineContent=" + this.inlineContent + ", text=" + this.text + ")";
    }
}
