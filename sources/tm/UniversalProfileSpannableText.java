package tm;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.TextNodeElement;
import ge.EgdsStandardLink;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import ma.InterfaceC46486m0;
import org.jetbrains.annotations.NotNull;
import re.EgdsPlainTextFragment;

/* compiled from: UniversalProfileSpannableText.kt */
@Metadata(m122959d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\n\b\u0087\b\u0018\u00002\u00020\u0001:\u0001\u0018B\u001d\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\t\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u0011\u001a\u00020\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\u000eHÖ\u0003¢\u0006\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\nR\u001d\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019¨\u0006\u001a"}, m122960d2 = {"Ltm/ad;", "Lma/m0;", "", TextNodeElement.JSON_PROPERTY_TEXT, "", "Ltm/ad$a;", "inlineContent", "<init>", "(Ljava/lang/String;Ljava/util/List;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "d", "Ljava/lang/String;", "b", "e", "Ljava/util/List;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Ljava/util/List;", "customer-profile_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: tm.ad, reason: from toString */
/* loaded from: classes14.dex */
public final /* data */ class UniversalProfileSpannableText implements InterfaceC46486m0 {

    /* renamed from: d, reason: from kotlin metadata and from toString */
    @NotNull
    public final String text;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    @NotNull
    public final List<InlineContent> inlineContent;

    /* compiled from: UniversalProfileSpannableText.kt */
    @Metadata(m122959d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u000b\b\u0087\b\u0018\u00002\u00020\u0001B#\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\r\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u001a\u0010\u0011\u001a\u00020\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u000bR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0013\u0010\u0018R\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0019\u001a\u0004\b\u0016\u0010\u001a¨\u0006\u001b"}, m122960d2 = {"Ltm/ad$a;", "", "", "__typename", "Lre/qt;", "egdsPlainTextFragment", "Lge/x7;", "egdsStandardLink", "<init>", "(Ljava/lang/String;Lre/qt;Lge/x7;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "b", "Lre/qt;", "()Lre/qt;", "Lge/x7;", "()Lge/x7;", "customer-profile_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: tm.ad$a, reason: from toString */
    public static final /* data */ class InlineContent {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        public final EgdsPlainTextFragment egdsPlainTextFragment;

        /* renamed from: c, reason: from kotlin metadata and from toString */
        public final EgdsStandardLink egdsStandardLink;

        public InlineContent(@NotNull String __typename, EgdsPlainTextFragment egdsPlainTextFragment, EgdsStandardLink egdsStandardLink) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            this.__typename = __typename;
            this.egdsPlainTextFragment = egdsPlainTextFragment;
            this.egdsStandardLink = egdsStandardLink;
        }

        /* renamed from: a, reason: from getter */
        public final EgdsPlainTextFragment getEgdsPlainTextFragment() {
            return this.egdsPlainTextFragment;
        }

        /* renamed from: b, reason: from getter */
        public final EgdsStandardLink getEgdsStandardLink() {
            return this.egdsStandardLink;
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
            if (!(other instanceof InlineContent)) {
                return false;
            }
            InlineContent inlineContent = (InlineContent) other;
            return Intrinsics.m123810e(this.__typename, inlineContent.__typename) && Intrinsics.m123810e(this.egdsPlainTextFragment, inlineContent.egdsPlainTextFragment) && Intrinsics.m123810e(this.egdsStandardLink, inlineContent.egdsStandardLink);
        }

        public int hashCode() {
            int iHashCode = this.__typename.hashCode() * 31;
            EgdsPlainTextFragment egdsPlainTextFragment = this.egdsPlainTextFragment;
            int iHashCode2 = (iHashCode + (egdsPlainTextFragment == null ? 0 : egdsPlainTextFragment.hashCode())) * 31;
            EgdsStandardLink egdsStandardLink = this.egdsStandardLink;
            return iHashCode2 + (egdsStandardLink != null ? egdsStandardLink.hashCode() : 0);
        }

        @NotNull
        public String toString() {
            return "InlineContent(__typename=" + this.__typename + ", egdsPlainTextFragment=" + this.egdsPlainTextFragment + ", egdsStandardLink=" + this.egdsStandardLink + ")";
        }
    }

    public UniversalProfileSpannableText(@NotNull String text, @NotNull List<InlineContent> inlineContent) {
        Intrinsics.checkNotNullParameter(text, "text");
        Intrinsics.checkNotNullParameter(inlineContent, "inlineContent");
        this.text = text;
        this.inlineContent = inlineContent;
    }

    @NotNull
    /* renamed from: a */
    public final List<InlineContent> m230919a() {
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
        if (!(other instanceof UniversalProfileSpannableText)) {
            return false;
        }
        UniversalProfileSpannableText universalProfileSpannableText = (UniversalProfileSpannableText) other;
        return Intrinsics.m123810e(this.text, universalProfileSpannableText.text) && Intrinsics.m123810e(this.inlineContent, universalProfileSpannableText.inlineContent);
    }

    public int hashCode() {
        return (this.text.hashCode() * 31) + this.inlineContent.hashCode();
    }

    @NotNull
    public String toString() {
        return "UniversalProfileSpannableText(text=" + this.text + ", inlineContent=" + this.inlineContent + ")";
    }
}
