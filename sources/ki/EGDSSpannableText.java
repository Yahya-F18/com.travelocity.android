package ki;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.TextNodeElement;
import ge.EgdsGraphicText;
import ge.EgdsHeading;
import ge.EgdsPlainText;
import ge.EgdsStandardLink;
import ge.EgdsStylizedText;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import ma.InterfaceC46486m0;
import org.jetbrains.annotations.NotNull;

/* compiled from: EGDSSpannableText.kt */
@Metadata(m122959d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\f\b\u0087\b\u0018\u00002\u00020\u0001:\u0001\u0019B%\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0002¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\r\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u001a\u0010\u0012\u001a\u00020\u00112\b\u0010\u0010\u001a\u0004\u0018\u00010\u000fHÖ\u0003¢\u0006\u0004\b\u0012\u0010\u0013R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u000bR\u001d\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0019\u0010\u001aR\u0017\u0010\u0007\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001b\u0010\u0015\u001a\u0004\b\u001c\u0010\u000b¨\u0006\u001d"}, m122960d2 = {"Lki/f;", "Lma/m0;", "", TextNodeElement.JSON_PROPERTY_TEXT, "", "Lki/f$a;", "inlineContent", "__typename", "<init>", "(Ljava/lang/String;Ljava/util/List;Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "d", "Ljava/lang/String;", "b", "e", "Ljava/util/List;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Ljava/util/List;", PhoneLaunchActivity.TAG, PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "checkout_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: ki.f, reason: from toString */
/* loaded from: classes13.dex */
public final /* data */ class EGDSSpannableText implements InterfaceC46486m0 {

    /* renamed from: d, reason: from kotlin metadata and from toString */
    @NotNull
    public final String text;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    @NotNull
    public final List<InlineContent> inlineContent;

    /* renamed from: f, reason: from kotlin metadata and from toString */
    @NotNull
    public final String __typename;

    /* compiled from: EGDSSpannableText.kt */
    @Metadata(m122959d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0014\b\u0087\b\u0018\u00002\u00020\u0001BA\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\t\u001a\u0004\u0018\u00010\b\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\n\u0012\b\u0010\r\u001a\u0004\u0018\u00010\f¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0010\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0013\u001a\u00020\u0012HÖ\u0001¢\u0006\u0004\b\u0013\u0010\u0014J\u001a\u0010\u0017\u001a\u00020\u00162\b\u0010\u0015\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0017\u0010\u0018R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u001b\u0010\u0011R\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u0019\u0010\u001eR\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\u001f\u0010 \u001a\u0004\b\u001f\u0010!R\u0019\u0010\t\u001a\u0004\u0018\u00010\b8\u0006¢\u0006\f\n\u0004\b\"\u0010#\u001a\u0004\b\u001c\u0010$R\u0019\u0010\u000b\u001a\u0004\u0018\u00010\n8\u0006¢\u0006\f\n\u0004\b%\u0010&\u001a\u0004\b\"\u0010'R\u0019\u0010\r\u001a\u0004\u0018\u00010\f8\u0006¢\u0006\f\n\u0004\b\u001b\u0010(\u001a\u0004\b%\u0010)¨\u0006*"}, m122960d2 = {"Lki/f$a;", "", "", "__typename", "Lge/c4;", "egdsGraphicText", "Lge/p6;", "egdsPlainText", "Lge/g4;", "egdsHeading", "Lge/x7;", "egdsStandardLink", "Lge/c9;", "egdsStylizedText", "<init>", "(Ljava/lang/String;Lge/c4;Lge/p6;Lge/g4;Lge/x7;Lge/c9;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", PhoneLaunchActivity.TAG, "b", "Lge/c4;", "()Lge/c4;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Lge/p6;", "()Lge/p6;", "d", "Lge/g4;", "()Lge/g4;", "e", "Lge/x7;", "()Lge/x7;", "Lge/c9;", "()Lge/c9;", "checkout_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: ki.f$a, reason: from toString */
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

    public EGDSSpannableText(@NotNull String text, @NotNull List<InlineContent> inlineContent, @NotNull String __typename) {
        Intrinsics.checkNotNullParameter(text, "text");
        Intrinsics.checkNotNullParameter(inlineContent, "inlineContent");
        Intrinsics.checkNotNullParameter(__typename, "__typename");
        this.text = text;
        this.inlineContent = inlineContent;
        this.__typename = __typename;
    }

    @NotNull
    /* renamed from: a */
    public final List<InlineContent> m121584a() {
        return this.inlineContent;
    }

    @NotNull
    /* renamed from: b, reason: from getter */
    public final String getText() {
        return this.text;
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
        if (!(other instanceof EGDSSpannableText)) {
            return false;
        }
        EGDSSpannableText eGDSSpannableText = (EGDSSpannableText) other;
        return Intrinsics.m123810e(this.text, eGDSSpannableText.text) && Intrinsics.m123810e(this.inlineContent, eGDSSpannableText.inlineContent) && Intrinsics.m123810e(this.__typename, eGDSSpannableText.__typename);
    }

    public int hashCode() {
        return (((this.text.hashCode() * 31) + this.inlineContent.hashCode()) * 31) + this.__typename.hashCode();
    }

    @NotNull
    public String toString() {
        return "EGDSSpannableText(text=" + this.text + ", inlineContent=" + this.inlineContent + ", __typename=" + this.__typename + ")";
    }
}
