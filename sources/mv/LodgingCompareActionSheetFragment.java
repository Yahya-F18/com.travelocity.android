package mv;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import ge.EgdsCardinalLocalizedText;
import ge.EgdsSheet;
import ke.UiPrimaryButton;
import ke.UiSecondaryButton;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import ma.InterfaceC46486m0;
import org.jetbrains.annotations.NotNull;

/* compiled from: LodgingCompareActionSheetFragment.kt */
@Metadata(m122959d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u001c\b\u0086\b\u0018\u00002\u00020\u0001:\u0006\u001f#'!%\u001dBU\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\t\u001a\u0004\u0018\u00010\b\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\b\u0010\r\u001a\u0004\u0018\u00010\f\u0012\b\u0010\u000f\u001a\u0004\u0018\u00010\u000e\u0012\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010¢\u0006\u0004\b\u0012\u0010\u0013J\u0010\u0010\u0014\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0014\u0010\u0015J\u0010\u0010\u0016\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u0016\u0010\u0017J\u001a\u0010\u001b\u001a\u00020\u001a2\b\u0010\u0019\u001a\u0004\u0018\u00010\u0018HÖ\u0003¢\u0006\u0004\b\u001b\u0010\u001cR\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u001d\u0010\u001e\u001a\u0004\b\u001f\u0010 R\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b!\u0010\"\u001a\u0004\b#\u0010$R\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b%\u0010&\u001a\u0004\b'\u0010\u0015R\u0019\u0010\t\u001a\u0004\u0018\u00010\b8\u0006¢\u0006\f\n\u0004\b(\u0010)\u001a\u0004\b\u001d\u0010*R\u0017\u0010\u000b\u001a\u00020\n8\u0006¢\u0006\f\n\u0004\b+\u0010,\u001a\u0004\b%\u0010\u0017R\u0019\u0010\r\u001a\u0004\u0018\u00010\f8\u0006¢\u0006\f\n\u0004\b-\u0010.\u001a\u0004\b(\u0010/R\u0019\u0010\u000f\u001a\u0004\u0018\u00010\u000e8\u0006¢\u0006\f\n\u0004\b0\u00101\u001a\u0004\b+\u00102R\u0019\u0010\u0011\u001a\u0004\u0018\u00010\u00108\u0006¢\u0006\f\n\u0004\b3\u00104\u001a\u0004\b!\u00105¨\u00066"}, m122960d2 = {"Lmv/e;", "Lma/m0;", "Lmv/e$b;", "compareAction", "Lmv/e$a;", "cancelAction", "", "compareActionPrompt", "Lmv/e$c;", "compareActionStatus", "", "maxCount", "Lmv/e$e;", "sheet", "Lmv/e$f;", "toolbar", "Lmv/e$d;", "itemTemplate", "<init>", "(Lmv/e$b;Lmv/e$a;Ljava/lang/String;Lmv/e$c;ILmv/e$e;Lmv/e$f;Lmv/e$d;)V", "toString", "()Ljava/lang/String;", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "d", "Lmv/e$b;", "b", "()Lmv/e$b;", "e", "Lmv/e$a;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Lmv/e$a;", PhoneLaunchActivity.TAG, "Ljava/lang/String;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "g", "Lmv/e$c;", "()Lmv/e$c;", "h", "I", "i", "Lmv/e$e;", "()Lmv/e$e;", "j", "Lmv/e$f;", "()Lmv/e$f;", "k", "Lmv/e$d;", "()Lmv/e$d;", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: mv.e, reason: from toString */
/* loaded from: classes15.dex */
public final /* data */ class LodgingCompareActionSheetFragment implements InterfaceC46486m0 {

    /* renamed from: d, reason: from kotlin metadata and from toString */
    public final CompareAction compareAction;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    public final CancelAction cancelAction;

    /* renamed from: f, reason: from kotlin metadata and from toString */
    public final String compareActionPrompt;

    /* renamed from: g, reason: from kotlin metadata and from toString */
    public final CompareActionStatus compareActionStatus;

    /* renamed from: h, reason: from kotlin metadata and from toString */
    public final int maxCount;

    /* renamed from: i, reason: from kotlin metadata and from toString */
    public final Sheet sheet;

    /* renamed from: j, reason: from kotlin metadata and from toString */
    public final Toolbar toolbar;

    /* renamed from: k, reason: from kotlin metadata and from toString */
    public final ItemTemplate itemTemplate;

    /* compiled from: LodgingCompareActionSheetFragment.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lmv/e$a;", "", "", "__typename", "Lke/c4;", "uiSecondaryButton", "<init>", "(Ljava/lang/String;Lke/c4;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lke/c4;", "()Lke/c4;", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: mv.e$a, reason: from toString */
    public static final /* data */ class CancelAction {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final UiSecondaryButton uiSecondaryButton;

        public CancelAction(@NotNull String __typename, @NotNull UiSecondaryButton uiSecondaryButton) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(uiSecondaryButton, "uiSecondaryButton");
            this.__typename = __typename;
            this.uiSecondaryButton = uiSecondaryButton;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final UiSecondaryButton getUiSecondaryButton() {
            return this.uiSecondaryButton;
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
            if (!(other instanceof CancelAction)) {
                return false;
            }
            CancelAction cancelAction = (CancelAction) other;
            return Intrinsics.m123810e(this.__typename, cancelAction.__typename) && Intrinsics.m123810e(this.uiSecondaryButton, cancelAction.uiSecondaryButton);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.uiSecondaryButton.hashCode();
        }

        @NotNull
        public String toString() {
            return "CancelAction(__typename=" + this.__typename + ", uiSecondaryButton=" + this.uiSecondaryButton + ")";
        }
    }

    /* compiled from: LodgingCompareActionSheetFragment.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lmv/e$b;", "", "", "__typename", "Lke/w3;", "uiPrimaryButton", "<init>", "(Ljava/lang/String;Lke/w3;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lke/w3;", "()Lke/w3;", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: mv.e$b, reason: from toString */
    public static final /* data */ class CompareAction {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final UiPrimaryButton uiPrimaryButton;

        public CompareAction(@NotNull String __typename, @NotNull UiPrimaryButton uiPrimaryButton) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(uiPrimaryButton, "uiPrimaryButton");
            this.__typename = __typename;
            this.uiPrimaryButton = uiPrimaryButton;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final UiPrimaryButton getUiPrimaryButton() {
            return this.uiPrimaryButton;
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
            if (!(other instanceof CompareAction)) {
                return false;
            }
            CompareAction compareAction = (CompareAction) other;
            return Intrinsics.m123810e(this.__typename, compareAction.__typename) && Intrinsics.m123810e(this.uiPrimaryButton, compareAction.uiPrimaryButton);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.uiPrimaryButton.hashCode();
        }

        @NotNull
        public String toString() {
            return "CompareAction(__typename=" + this.__typename + ", uiPrimaryButton=" + this.uiPrimaryButton + ")";
        }
    }

    /* compiled from: LodgingCompareActionSheetFragment.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lmv/e$c;", "", "", "__typename", "Lge/t1;", "egdsCardinalLocalizedText", "<init>", "(Ljava/lang/String;Lge/t1;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lge/t1;", "()Lge/t1;", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: mv.e$c, reason: from toString */
    public static final /* data */ class CompareActionStatus {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final EgdsCardinalLocalizedText egdsCardinalLocalizedText;

        public CompareActionStatus(@NotNull String __typename, @NotNull EgdsCardinalLocalizedText egdsCardinalLocalizedText) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(egdsCardinalLocalizedText, "egdsCardinalLocalizedText");
            this.__typename = __typename;
            this.egdsCardinalLocalizedText = egdsCardinalLocalizedText;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final EgdsCardinalLocalizedText getEgdsCardinalLocalizedText() {
            return this.egdsCardinalLocalizedText;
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
            if (!(other instanceof CompareActionStatus)) {
                return false;
            }
            CompareActionStatus compareActionStatus = (CompareActionStatus) other;
            return Intrinsics.m123810e(this.__typename, compareActionStatus.__typename) && Intrinsics.m123810e(this.egdsCardinalLocalizedText, compareActionStatus.egdsCardinalLocalizedText);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.egdsCardinalLocalizedText.hashCode();
        }

        @NotNull
        public String toString() {
            return "CompareActionStatus(__typename=" + this.__typename + ", egdsCardinalLocalizedText=" + this.egdsCardinalLocalizedText + ")";
        }
    }

    /* compiled from: LodgingCompareActionSheetFragment.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lmv/e$d;", "", "", "__typename", "Lmv/m;", "lodgingCompareActionSheetItemTemplateFragment", "<init>", "(Ljava/lang/String;Lmv/m;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lmv/m;", "()Lmv/m;", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: mv.e$d, reason: from toString */
    public static final /* data */ class ItemTemplate {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final LodgingCompareActionSheetItemTemplateFragment lodgingCompareActionSheetItemTemplateFragment;

        public ItemTemplate(@NotNull String __typename, @NotNull LodgingCompareActionSheetItemTemplateFragment lodgingCompareActionSheetItemTemplateFragment) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(lodgingCompareActionSheetItemTemplateFragment, "lodgingCompareActionSheetItemTemplateFragment");
            this.__typename = __typename;
            this.lodgingCompareActionSheetItemTemplateFragment = lodgingCompareActionSheetItemTemplateFragment;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final LodgingCompareActionSheetItemTemplateFragment getLodgingCompareActionSheetItemTemplateFragment() {
            return this.lodgingCompareActionSheetItemTemplateFragment;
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
            if (!(other instanceof ItemTemplate)) {
                return false;
            }
            ItemTemplate itemTemplate = (ItemTemplate) other;
            return Intrinsics.m123810e(this.__typename, itemTemplate.__typename) && Intrinsics.m123810e(this.lodgingCompareActionSheetItemTemplateFragment, itemTemplate.lodgingCompareActionSheetItemTemplateFragment);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.lodgingCompareActionSheetItemTemplateFragment.hashCode();
        }

        @NotNull
        public String toString() {
            return "ItemTemplate(__typename=" + this.__typename + ", lodgingCompareActionSheetItemTemplateFragment=" + this.lodgingCompareActionSheetItemTemplateFragment + ")";
        }
    }

    /* compiled from: LodgingCompareActionSheetFragment.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lmv/e$e;", "", "", "__typename", "Lge/c7;", "egdsSheet", "<init>", "(Ljava/lang/String;Lge/c7;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lge/c7;", "()Lge/c7;", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: mv.e$e, reason: from toString */
    public static final /* data */ class Sheet {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final EgdsSheet egdsSheet;

        public Sheet(@NotNull String __typename, @NotNull EgdsSheet egdsSheet) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(egdsSheet, "egdsSheet");
            this.__typename = __typename;
            this.egdsSheet = egdsSheet;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final EgdsSheet getEgdsSheet() {
            return this.egdsSheet;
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
            if (!(other instanceof Sheet)) {
                return false;
            }
            Sheet sheet = (Sheet) other;
            return Intrinsics.m123810e(this.__typename, sheet.__typename) && Intrinsics.m123810e(this.egdsSheet, sheet.egdsSheet);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.egdsSheet.hashCode();
        }

        @NotNull
        public String toString() {
            return "Sheet(__typename=" + this.__typename + ", egdsSheet=" + this.egdsSheet + ")";
        }
    }

    /* compiled from: LodgingCompareActionSheetFragment.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lmv/e$f;", "", "", "__typename", "Lmv/q;", "lodgingCompareActionSheetToolbarFragment", "<init>", "(Ljava/lang/String;Lmv/q;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lmv/q;", "()Lmv/q;", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: mv.e$f, reason: from toString */
    public static final /* data */ class Toolbar {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final LodgingCompareActionSheetToolbarFragment lodgingCompareActionSheetToolbarFragment;

        public Toolbar(@NotNull String __typename, @NotNull LodgingCompareActionSheetToolbarFragment lodgingCompareActionSheetToolbarFragment) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(lodgingCompareActionSheetToolbarFragment, "lodgingCompareActionSheetToolbarFragment");
            this.__typename = __typename;
            this.lodgingCompareActionSheetToolbarFragment = lodgingCompareActionSheetToolbarFragment;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final LodgingCompareActionSheetToolbarFragment getLodgingCompareActionSheetToolbarFragment() {
            return this.lodgingCompareActionSheetToolbarFragment;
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
            if (!(other instanceof Toolbar)) {
                return false;
            }
            Toolbar toolbar = (Toolbar) other;
            return Intrinsics.m123810e(this.__typename, toolbar.__typename) && Intrinsics.m123810e(this.lodgingCompareActionSheetToolbarFragment, toolbar.lodgingCompareActionSheetToolbarFragment);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.lodgingCompareActionSheetToolbarFragment.hashCode();
        }

        @NotNull
        public String toString() {
            return "Toolbar(__typename=" + this.__typename + ", lodgingCompareActionSheetToolbarFragment=" + this.lodgingCompareActionSheetToolbarFragment + ")";
        }
    }

    public LodgingCompareActionSheetFragment(CompareAction compareAction, CancelAction cancelAction, String str, CompareActionStatus compareActionStatus, int i14, Sheet sheet, Toolbar toolbar, ItemTemplate itemTemplate) {
        this.compareAction = compareAction;
        this.cancelAction = cancelAction;
        this.compareActionPrompt = str;
        this.compareActionStatus = compareActionStatus;
        this.maxCount = i14;
        this.sheet = sheet;
        this.toolbar = toolbar;
        this.itemTemplate = itemTemplate;
    }

    /* renamed from: a, reason: from getter */
    public final CancelAction getCancelAction() {
        return this.cancelAction;
    }

    /* renamed from: b, reason: from getter */
    public final CompareAction getCompareAction() {
        return this.compareAction;
    }

    /* renamed from: c, reason: from getter */
    public final String getCompareActionPrompt() {
        return this.compareActionPrompt;
    }

    /* renamed from: d, reason: from getter */
    public final CompareActionStatus getCompareActionStatus() {
        return this.compareActionStatus;
    }

    /* renamed from: e, reason: from getter */
    public final ItemTemplate getItemTemplate() {
        return this.itemTemplate;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof LodgingCompareActionSheetFragment)) {
            return false;
        }
        LodgingCompareActionSheetFragment lodgingCompareActionSheetFragment = (LodgingCompareActionSheetFragment) other;
        return Intrinsics.m123810e(this.compareAction, lodgingCompareActionSheetFragment.compareAction) && Intrinsics.m123810e(this.cancelAction, lodgingCompareActionSheetFragment.cancelAction) && Intrinsics.m123810e(this.compareActionPrompt, lodgingCompareActionSheetFragment.compareActionPrompt) && Intrinsics.m123810e(this.compareActionStatus, lodgingCompareActionSheetFragment.compareActionStatus) && this.maxCount == lodgingCompareActionSheetFragment.maxCount && Intrinsics.m123810e(this.sheet, lodgingCompareActionSheetFragment.sheet) && Intrinsics.m123810e(this.toolbar, lodgingCompareActionSheetFragment.toolbar) && Intrinsics.m123810e(this.itemTemplate, lodgingCompareActionSheetFragment.itemTemplate);
    }

    /* renamed from: f, reason: from getter */
    public final int getMaxCount() {
        return this.maxCount;
    }

    /* renamed from: g, reason: from getter */
    public final Sheet getSheet() {
        return this.sheet;
    }

    /* renamed from: h, reason: from getter */
    public final Toolbar getToolbar() {
        return this.toolbar;
    }

    public int hashCode() {
        CompareAction compareAction = this.compareAction;
        int iHashCode = (compareAction == null ? 0 : compareAction.hashCode()) * 31;
        CancelAction cancelAction = this.cancelAction;
        int iHashCode2 = (iHashCode + (cancelAction == null ? 0 : cancelAction.hashCode())) * 31;
        String str = this.compareActionPrompt;
        int iHashCode3 = (iHashCode2 + (str == null ? 0 : str.hashCode())) * 31;
        CompareActionStatus compareActionStatus = this.compareActionStatus;
        int iHashCode4 = (((iHashCode3 + (compareActionStatus == null ? 0 : compareActionStatus.hashCode())) * 31) + Integer.hashCode(this.maxCount)) * 31;
        Sheet sheet = this.sheet;
        int iHashCode5 = (iHashCode4 + (sheet == null ? 0 : sheet.hashCode())) * 31;
        Toolbar toolbar = this.toolbar;
        int iHashCode6 = (iHashCode5 + (toolbar == null ? 0 : toolbar.hashCode())) * 31;
        ItemTemplate itemTemplate = this.itemTemplate;
        return iHashCode6 + (itemTemplate != null ? itemTemplate.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "LodgingCompareActionSheetFragment(compareAction=" + this.compareAction + ", cancelAction=" + this.cancelAction + ", compareActionPrompt=" + this.compareActionPrompt + ", compareActionStatus=" + this.compareActionStatus + ", maxCount=" + this.maxCount + ", sheet=" + this.sheet + ", toolbar=" + this.toolbar + ", itemTemplate=" + this.itemTemplate + ")";
    }
}
