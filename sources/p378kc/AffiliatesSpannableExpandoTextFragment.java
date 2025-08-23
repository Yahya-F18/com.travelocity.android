package p378kc;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import ge.EgdsExpandoPeekFragment;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import ma.InterfaceC46486m0;
import org.jetbrains.annotations.NotNull;
import p237fc.AffiliatesExpandoTextActionFragment;

/* compiled from: AffiliatesSpannableExpandoTextFragment.kt */
@Metadata(m122959d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0012\b\u0087\b\u0018\u00002\u00020\u0001:\u0004\u001a\u001e\"\u0018B-\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006\u0012\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\u000e\u001a\u00020\rHÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0011\u001a\u00020\u0010HÖ\u0001¢\u0006\u0004\b\u0011\u0010\u0012J\u001a\u0010\u0016\u001a\u00020\u00152\b\u0010\u0014\u001a\u0004\u0018\u00010\u0013HÖ\u0003¢\u0006\u0004\b\u0016\u0010\u0017R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u001a\u0010\u001bR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u001e\u0010\u001fR\u001d\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u00068\u0006¢\u0006\f\n\u0004\b \u0010!\u001a\u0004\b\"\u0010#R\u0017\u0010\n\u001a\u00020\t8\u0006¢\u0006\f\n\u0004\b$\u0010%\u001a\u0004\b\u0018\u0010&¨\u0006'"}, m122960d2 = {"Lkc/no;", "Lma/m0;", "Lkc/no$a;", "collapseAction", "Lkc/no$b;", "expandAction", "", "Lkc/no$c;", "expandedText", "Lkc/no$d;", "textControl", "<init>", "(Lkc/no$a;Lkc/no$b;Ljava/util/List;Lkc/no$d;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "d", "Lkc/no$a;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Lkc/no$a;", "e", "Lkc/no$b;", "b", "()Lkc/no$b;", PhoneLaunchActivity.TAG, "Ljava/util/List;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "()Ljava/util/List;", "g", "Lkc/no$d;", "()Lkc/no$d;", "affiliate_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: kc.no, reason: from toString */
/* loaded from: classes12.dex */
public final /* data */ class AffiliatesSpannableExpandoTextFragment implements InterfaceC46486m0 {

    /* renamed from: d, reason: from kotlin metadata and from toString */
    @NotNull
    public final CollapseAction collapseAction;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    @NotNull
    public final ExpandAction expandAction;

    /* renamed from: f, reason: from kotlin metadata and from toString */
    @NotNull
    public final List<ExpandedText> expandedText;

    /* renamed from: g, reason: from kotlin metadata and from toString */
    @NotNull
    public final TextControl textControl;

    /* compiled from: AffiliatesSpannableExpandoTextFragment.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lkc/no$a;", "", "", "__typename", "Lfc/d0;", "affiliatesExpandoTextActionFragment", "<init>", "(Ljava/lang/String;Lfc/d0;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lfc/d0;", "()Lfc/d0;", "affiliate_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: kc.no$a, reason: from toString */
    public static final /* data */ class CollapseAction {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        public final AffiliatesExpandoTextActionFragment affiliatesExpandoTextActionFragment;

        public CollapseAction(@NotNull String __typename, AffiliatesExpandoTextActionFragment affiliatesExpandoTextActionFragment) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            this.__typename = __typename;
            this.affiliatesExpandoTextActionFragment = affiliatesExpandoTextActionFragment;
        }

        /* renamed from: a, reason: from getter */
        public final AffiliatesExpandoTextActionFragment getAffiliatesExpandoTextActionFragment() {
            return this.affiliatesExpandoTextActionFragment;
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
            if (!(other instanceof CollapseAction)) {
                return false;
            }
            CollapseAction collapseAction = (CollapseAction) other;
            return Intrinsics.m123810e(this.__typename, collapseAction.__typename) && Intrinsics.m123810e(this.affiliatesExpandoTextActionFragment, collapseAction.affiliatesExpandoTextActionFragment);
        }

        public int hashCode() {
            int iHashCode = this.__typename.hashCode() * 31;
            AffiliatesExpandoTextActionFragment affiliatesExpandoTextActionFragment = this.affiliatesExpandoTextActionFragment;
            return iHashCode + (affiliatesExpandoTextActionFragment == null ? 0 : affiliatesExpandoTextActionFragment.hashCode());
        }

        @NotNull
        public String toString() {
            return "CollapseAction(__typename=" + this.__typename + ", affiliatesExpandoTextActionFragment=" + this.affiliatesExpandoTextActionFragment + ")";
        }
    }

    /* compiled from: AffiliatesSpannableExpandoTextFragment.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lkc/no$b;", "", "", "__typename", "Lfc/d0;", "affiliatesExpandoTextActionFragment", "<init>", "(Ljava/lang/String;Lfc/d0;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lfc/d0;", "()Lfc/d0;", "affiliate_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: kc.no$b, reason: from toString */
    public static final /* data */ class ExpandAction {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        public final AffiliatesExpandoTextActionFragment affiliatesExpandoTextActionFragment;

        public ExpandAction(@NotNull String __typename, AffiliatesExpandoTextActionFragment affiliatesExpandoTextActionFragment) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            this.__typename = __typename;
            this.affiliatesExpandoTextActionFragment = affiliatesExpandoTextActionFragment;
        }

        /* renamed from: a, reason: from getter */
        public final AffiliatesExpandoTextActionFragment getAffiliatesExpandoTextActionFragment() {
            return this.affiliatesExpandoTextActionFragment;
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
            if (!(other instanceof ExpandAction)) {
                return false;
            }
            ExpandAction expandAction = (ExpandAction) other;
            return Intrinsics.m123810e(this.__typename, expandAction.__typename) && Intrinsics.m123810e(this.affiliatesExpandoTextActionFragment, expandAction.affiliatesExpandoTextActionFragment);
        }

        public int hashCode() {
            int iHashCode = this.__typename.hashCode() * 31;
            AffiliatesExpandoTextActionFragment affiliatesExpandoTextActionFragment = this.affiliatesExpandoTextActionFragment;
            return iHashCode + (affiliatesExpandoTextActionFragment == null ? 0 : affiliatesExpandoTextActionFragment.hashCode());
        }

        @NotNull
        public String toString() {
            return "ExpandAction(__typename=" + this.__typename + ", affiliatesExpandoTextActionFragment=" + this.affiliatesExpandoTextActionFragment + ")";
        }
    }

    /* compiled from: AffiliatesSpannableExpandoTextFragment.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lkc/no$c;", "", "", "__typename", "Lkc/to;", "affiliatesSpannableText", "<init>", "(Ljava/lang/String;Lkc/to;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lkc/to;", "()Lkc/to;", "affiliate_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: kc.no$c, reason: from toString */
    public static final /* data */ class ExpandedText {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final AffiliatesSpannableText affiliatesSpannableText;

        public ExpandedText(@NotNull String __typename, @NotNull AffiliatesSpannableText affiliatesSpannableText) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(affiliatesSpannableText, "affiliatesSpannableText");
            this.__typename = __typename;
            this.affiliatesSpannableText = affiliatesSpannableText;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final AffiliatesSpannableText getAffiliatesSpannableText() {
            return this.affiliatesSpannableText;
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
            if (!(other instanceof ExpandedText)) {
                return false;
            }
            ExpandedText expandedText = (ExpandedText) other;
            return Intrinsics.m123810e(this.__typename, expandedText.__typename) && Intrinsics.m123810e(this.affiliatesSpannableText, expandedText.affiliatesSpannableText);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.affiliatesSpannableText.hashCode();
        }

        @NotNull
        public String toString() {
            return "ExpandedText(__typename=" + this.__typename + ", affiliatesSpannableText=" + this.affiliatesSpannableText + ")";
        }
    }

    /* compiled from: AffiliatesSpannableExpandoTextFragment.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lkc/no$d;", "", "", "__typename", "Lge/m3;", "egdsExpandoPeekFragment", "<init>", "(Ljava/lang/String;Lge/m3;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lge/m3;", "()Lge/m3;", "affiliate_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: kc.no$d, reason: from toString */
    public static final /* data */ class TextControl {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final EgdsExpandoPeekFragment egdsExpandoPeekFragment;

        public TextControl(@NotNull String __typename, @NotNull EgdsExpandoPeekFragment egdsExpandoPeekFragment) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(egdsExpandoPeekFragment, "egdsExpandoPeekFragment");
            this.__typename = __typename;
            this.egdsExpandoPeekFragment = egdsExpandoPeekFragment;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final EgdsExpandoPeekFragment getEgdsExpandoPeekFragment() {
            return this.egdsExpandoPeekFragment;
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
            if (!(other instanceof TextControl)) {
                return false;
            }
            TextControl textControl = (TextControl) other;
            return Intrinsics.m123810e(this.__typename, textControl.__typename) && Intrinsics.m123810e(this.egdsExpandoPeekFragment, textControl.egdsExpandoPeekFragment);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.egdsExpandoPeekFragment.hashCode();
        }

        @NotNull
        public String toString() {
            return "TextControl(__typename=" + this.__typename + ", egdsExpandoPeekFragment=" + this.egdsExpandoPeekFragment + ")";
        }
    }

    public AffiliatesSpannableExpandoTextFragment(@NotNull CollapseAction collapseAction, @NotNull ExpandAction expandAction, @NotNull List<ExpandedText> expandedText, @NotNull TextControl textControl) {
        Intrinsics.checkNotNullParameter(collapseAction, "collapseAction");
        Intrinsics.checkNotNullParameter(expandAction, "expandAction");
        Intrinsics.checkNotNullParameter(expandedText, "expandedText");
        Intrinsics.checkNotNullParameter(textControl, "textControl");
        this.collapseAction = collapseAction;
        this.expandAction = expandAction;
        this.expandedText = expandedText;
        this.textControl = textControl;
    }

    @NotNull
    /* renamed from: a, reason: from getter */
    public final CollapseAction getCollapseAction() {
        return this.collapseAction;
    }

    @NotNull
    /* renamed from: b, reason: from getter */
    public final ExpandAction getExpandAction() {
        return this.expandAction;
    }

    @NotNull
    /* renamed from: c */
    public final List<ExpandedText> m118661c() {
        return this.expandedText;
    }

    @NotNull
    /* renamed from: d, reason: from getter */
    public final TextControl getTextControl() {
        return this.textControl;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof AffiliatesSpannableExpandoTextFragment)) {
            return false;
        }
        AffiliatesSpannableExpandoTextFragment affiliatesSpannableExpandoTextFragment = (AffiliatesSpannableExpandoTextFragment) other;
        return Intrinsics.m123810e(this.collapseAction, affiliatesSpannableExpandoTextFragment.collapseAction) && Intrinsics.m123810e(this.expandAction, affiliatesSpannableExpandoTextFragment.expandAction) && Intrinsics.m123810e(this.expandedText, affiliatesSpannableExpandoTextFragment.expandedText) && Intrinsics.m123810e(this.textControl, affiliatesSpannableExpandoTextFragment.textControl);
    }

    public int hashCode() {
        return (((((this.collapseAction.hashCode() * 31) + this.expandAction.hashCode()) * 31) + this.expandedText.hashCode()) * 31) + this.textControl.hashCode();
    }

    @NotNull
    public String toString() {
        return "AffiliatesSpannableExpandoTextFragment(collapseAction=" + this.collapseAction + ", expandAction=" + this.expandAction + ", expandedText=" + this.expandedText + ", textControl=" + this.textControl + ")";
    }
}
