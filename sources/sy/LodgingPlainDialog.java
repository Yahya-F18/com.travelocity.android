package sy;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.util.List;
import ke.UITertiaryButton;
import ke.UiPrimaryButton;
import ke.UiSecondaryButton;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import ma.InterfaceC46486m0;
import org.jetbrains.annotations.NotNull;
import p497oy.LodgingDialogToolbar;

/* compiled from: LodgingPlainDialog.kt */
@Metadata(m122959d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u001a\b\u0086\b\u0018\u00002\u00020\u0001:\u0005\u001e\"&\u001c BO\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0007\u0012\b\u0010\n\u001a\u0004\u0018\u00010\t\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\r\u001a\u0004\u0018\u00010\f\u0012\u0006\u0010\u000f\u001a\u00020\u000e¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0012\u001a\u00020\u0003HÖ\u0001¢\u0006\u0004\b\u0012\u0010\u0013J\u0010\u0010\u0015\u001a\u00020\u0014HÖ\u0001¢\u0006\u0004\b\u0015\u0010\u0016J\u001a\u0010\u001a\u001a\u00020\u00192\b\u0010\u0018\u001a\u0004\u0018\u00010\u0017HÖ\u0003¢\u0006\u0004\b\u001a\u0010\u001bR\u001d\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0006¢\u0006\f\n\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u001e\u0010\u001fR\u0019\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0006¢\u0006\f\n\u0004\b \u0010!\u001a\u0004\b\"\u0010#R\u0019\u0010\b\u001a\u0004\u0018\u00010\u00078\u0006¢\u0006\f\n\u0004\b$\u0010%\u001a\u0004\b&\u0010'R\u0019\u0010\n\u001a\u0004\u0018\u00010\t8\u0006¢\u0006\f\n\u0004\b(\u0010)\u001a\u0004\b\u001c\u0010*R\u0019\u0010\u000b\u001a\u0004\u0018\u00010\u00038\u0006¢\u0006\f\n\u0004\b+\u0010,\u001a\u0004\b \u0010\u0013R\u0019\u0010\r\u001a\u0004\u0018\u00010\f8\u0006¢\u0006\f\n\u0004\b-\u0010.\u001a\u0004\b$\u0010/R\u0017\u0010\u000f\u001a\u00020\u000e8\u0006¢\u0006\f\n\u0004\b0\u00101\u001a\u0004\b(\u00102¨\u00063"}, m122960d2 = {"Lsy/k7;", "Lma/m0;", "", "", "content", "Lsy/k7$a;", "primaryUIButton", "Lsy/k7$b;", "secondaryUIButton", "Lsy/k7$c;", "tertiaryUIButton", "title", "Lsy/k7$d;", "toolbar", "Lsy/k7$e;", "trigger", "<init>", "(Ljava/util/List;Lsy/k7$a;Lsy/k7$b;Lsy/k7$c;Ljava/lang/String;Lsy/k7$d;Lsy/k7$e;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "d", "Ljava/util/List;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Ljava/util/List;", "e", "Lsy/k7$a;", "b", "()Lsy/k7$a;", PhoneLaunchActivity.TAG, "Lsy/k7$b;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "()Lsy/k7$b;", "g", "Lsy/k7$c;", "()Lsy/k7$c;", "h", "Ljava/lang/String;", "i", "Lsy/k7$d;", "()Lsy/k7$d;", "j", "Lsy/k7$e;", "()Lsy/k7$e;", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: sy.k7, reason: from toString */
/* loaded from: classes15.dex */
public final /* data */ class LodgingPlainDialog implements InterfaceC46486m0 {

    /* renamed from: d, reason: from kotlin metadata and from toString */
    @NotNull
    public final List<String> content;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    public final PrimaryUIButton primaryUIButton;

    /* renamed from: f, reason: from kotlin metadata and from toString */
    public final SecondaryUIButton secondaryUIButton;

    /* renamed from: g, reason: from kotlin metadata and from toString */
    public final TertiaryUIButton tertiaryUIButton;

    /* renamed from: h, reason: from kotlin metadata and from toString */
    public final String title;

    /* renamed from: i, reason: from kotlin metadata and from toString */
    public final Toolbar toolbar;

    /* renamed from: j, reason: from kotlin metadata and from toString */
    @NotNull
    public final Trigger trigger;

    /* compiled from: LodgingPlainDialog.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lsy/k7$a;", "", "", "__typename", "Lke/w3;", "uiPrimaryButton", "<init>", "(Ljava/lang/String;Lke/w3;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lke/w3;", "()Lke/w3;", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: sy.k7$a, reason: from toString */
    public static final /* data */ class PrimaryUIButton {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final UiPrimaryButton uiPrimaryButton;

        public PrimaryUIButton(@NotNull String __typename, @NotNull UiPrimaryButton uiPrimaryButton) {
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
            if (!(other instanceof PrimaryUIButton)) {
                return false;
            }
            PrimaryUIButton primaryUIButton = (PrimaryUIButton) other;
            return Intrinsics.m123810e(this.__typename, primaryUIButton.__typename) && Intrinsics.m123810e(this.uiPrimaryButton, primaryUIButton.uiPrimaryButton);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.uiPrimaryButton.hashCode();
        }

        @NotNull
        public String toString() {
            return "PrimaryUIButton(__typename=" + this.__typename + ", uiPrimaryButton=" + this.uiPrimaryButton + ")";
        }
    }

    /* compiled from: LodgingPlainDialog.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lsy/k7$b;", "", "", "__typename", "Lke/c4;", "uiSecondaryButton", "<init>", "(Ljava/lang/String;Lke/c4;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lke/c4;", "()Lke/c4;", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: sy.k7$b, reason: from toString */
    public static final /* data */ class SecondaryUIButton {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final UiSecondaryButton uiSecondaryButton;

        public SecondaryUIButton(@NotNull String __typename, @NotNull UiSecondaryButton uiSecondaryButton) {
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
            if (!(other instanceof SecondaryUIButton)) {
                return false;
            }
            SecondaryUIButton secondaryUIButton = (SecondaryUIButton) other;
            return Intrinsics.m123810e(this.__typename, secondaryUIButton.__typename) && Intrinsics.m123810e(this.uiSecondaryButton, secondaryUIButton.uiSecondaryButton);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.uiSecondaryButton.hashCode();
        }

        @NotNull
        public String toString() {
            return "SecondaryUIButton(__typename=" + this.__typename + ", uiSecondaryButton=" + this.uiSecondaryButton + ")";
        }
    }

    /* compiled from: LodgingPlainDialog.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lsy/k7$c;", "", "", "__typename", "Lke/d3;", "uITertiaryButton", "<init>", "(Ljava/lang/String;Lke/d3;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lke/d3;", "()Lke/d3;", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: sy.k7$c, reason: from toString */
    public static final /* data */ class TertiaryUIButton {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final UITertiaryButton uITertiaryButton;

        public TertiaryUIButton(@NotNull String __typename, @NotNull UITertiaryButton uITertiaryButton) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(uITertiaryButton, "uITertiaryButton");
            this.__typename = __typename;
            this.uITertiaryButton = uITertiaryButton;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final UITertiaryButton getUITertiaryButton() {
            return this.uITertiaryButton;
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
            if (!(other instanceof TertiaryUIButton)) {
                return false;
            }
            TertiaryUIButton tertiaryUIButton = (TertiaryUIButton) other;
            return Intrinsics.m123810e(this.__typename, tertiaryUIButton.__typename) && Intrinsics.m123810e(this.uITertiaryButton, tertiaryUIButton.uITertiaryButton);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.uITertiaryButton.hashCode();
        }

        @NotNull
        public String toString() {
            return "TertiaryUIButton(__typename=" + this.__typename + ", uITertiaryButton=" + this.uITertiaryButton + ")";
        }
    }

    /* compiled from: LodgingPlainDialog.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lsy/k7$d;", "", "", "__typename", "Loy/j7;", "lodgingDialogToolbar", "<init>", "(Ljava/lang/String;Loy/j7;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Loy/j7;", "()Loy/j7;", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: sy.k7$d, reason: from toString */
    public static final /* data */ class Toolbar {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final LodgingDialogToolbar lodgingDialogToolbar;

        public Toolbar(@NotNull String __typename, @NotNull LodgingDialogToolbar lodgingDialogToolbar) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(lodgingDialogToolbar, "lodgingDialogToolbar");
            this.__typename = __typename;
            this.lodgingDialogToolbar = lodgingDialogToolbar;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final LodgingDialogToolbar getLodgingDialogToolbar() {
            return this.lodgingDialogToolbar;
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
            return Intrinsics.m123810e(this.__typename, toolbar.__typename) && Intrinsics.m123810e(this.lodgingDialogToolbar, toolbar.lodgingDialogToolbar);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.lodgingDialogToolbar.hashCode();
        }

        @NotNull
        public String toString() {
            return "Toolbar(__typename=" + this.__typename + ", lodgingDialogToolbar=" + this.lodgingDialogToolbar + ")";
        }
    }

    /* compiled from: LodgingPlainDialog.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lsy/k7$e;", "", "", "__typename", "Lsy/y5;", "lodgingDialogTriggerMessage", "<init>", "(Ljava/lang/String;Lsy/y5;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lsy/y5;", "()Lsy/y5;", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: sy.k7$e, reason: from toString */
    public static final /* data */ class Trigger {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final LodgingDialogTriggerMessage lodgingDialogTriggerMessage;

        public Trigger(@NotNull String __typename, @NotNull LodgingDialogTriggerMessage lodgingDialogTriggerMessage) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(lodgingDialogTriggerMessage, "lodgingDialogTriggerMessage");
            this.__typename = __typename;
            this.lodgingDialogTriggerMessage = lodgingDialogTriggerMessage;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final LodgingDialogTriggerMessage getLodgingDialogTriggerMessage() {
            return this.lodgingDialogTriggerMessage;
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
            if (!(other instanceof Trigger)) {
                return false;
            }
            Trigger trigger = (Trigger) other;
            return Intrinsics.m123810e(this.__typename, trigger.__typename) && Intrinsics.m123810e(this.lodgingDialogTriggerMessage, trigger.lodgingDialogTriggerMessage);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.lodgingDialogTriggerMessage.hashCode();
        }

        @NotNull
        public String toString() {
            return "Trigger(__typename=" + this.__typename + ", lodgingDialogTriggerMessage=" + this.lodgingDialogTriggerMessage + ")";
        }
    }

    public LodgingPlainDialog(@NotNull List<String> content, PrimaryUIButton primaryUIButton, SecondaryUIButton secondaryUIButton, TertiaryUIButton tertiaryUIButton, String str, Toolbar toolbar, @NotNull Trigger trigger) {
        Intrinsics.checkNotNullParameter(content, "content");
        Intrinsics.checkNotNullParameter(trigger, "trigger");
        this.content = content;
        this.primaryUIButton = primaryUIButton;
        this.secondaryUIButton = secondaryUIButton;
        this.tertiaryUIButton = tertiaryUIButton;
        this.title = str;
        this.toolbar = toolbar;
        this.trigger = trigger;
    }

    @NotNull
    /* renamed from: a */
    public final List<String> m220605a() {
        return this.content;
    }

    /* renamed from: b, reason: from getter */
    public final PrimaryUIButton getPrimaryUIButton() {
        return this.primaryUIButton;
    }

    /* renamed from: c, reason: from getter */
    public final SecondaryUIButton getSecondaryUIButton() {
        return this.secondaryUIButton;
    }

    /* renamed from: d, reason: from getter */
    public final TertiaryUIButton getTertiaryUIButton() {
        return this.tertiaryUIButton;
    }

    /* renamed from: e, reason: from getter */
    public final String getTitle() {
        return this.title;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof LodgingPlainDialog)) {
            return false;
        }
        LodgingPlainDialog lodgingPlainDialog = (LodgingPlainDialog) other;
        return Intrinsics.m123810e(this.content, lodgingPlainDialog.content) && Intrinsics.m123810e(this.primaryUIButton, lodgingPlainDialog.primaryUIButton) && Intrinsics.m123810e(this.secondaryUIButton, lodgingPlainDialog.secondaryUIButton) && Intrinsics.m123810e(this.tertiaryUIButton, lodgingPlainDialog.tertiaryUIButton) && Intrinsics.m123810e(this.title, lodgingPlainDialog.title) && Intrinsics.m123810e(this.toolbar, lodgingPlainDialog.toolbar) && Intrinsics.m123810e(this.trigger, lodgingPlainDialog.trigger);
    }

    /* renamed from: f, reason: from getter */
    public final Toolbar getToolbar() {
        return this.toolbar;
    }

    @NotNull
    /* renamed from: g, reason: from getter */
    public final Trigger getTrigger() {
        return this.trigger;
    }

    public int hashCode() {
        int iHashCode = this.content.hashCode() * 31;
        PrimaryUIButton primaryUIButton = this.primaryUIButton;
        int iHashCode2 = (iHashCode + (primaryUIButton == null ? 0 : primaryUIButton.hashCode())) * 31;
        SecondaryUIButton secondaryUIButton = this.secondaryUIButton;
        int iHashCode3 = (iHashCode2 + (secondaryUIButton == null ? 0 : secondaryUIButton.hashCode())) * 31;
        TertiaryUIButton tertiaryUIButton = this.tertiaryUIButton;
        int iHashCode4 = (iHashCode3 + (tertiaryUIButton == null ? 0 : tertiaryUIButton.hashCode())) * 31;
        String str = this.title;
        int iHashCode5 = (iHashCode4 + (str == null ? 0 : str.hashCode())) * 31;
        Toolbar toolbar = this.toolbar;
        return ((iHashCode5 + (toolbar != null ? toolbar.hashCode() : 0)) * 31) + this.trigger.hashCode();
    }

    @NotNull
    public String toString() {
        return "LodgingPlainDialog(content=" + this.content + ", primaryUIButton=" + this.primaryUIButton + ", secondaryUIButton=" + this.secondaryUIButton + ", tertiaryUIButton=" + this.tertiaryUIButton + ", title=" + this.title + ", toolbar=" + this.toolbar + ", trigger=" + this.trigger + ")";
    }
}
