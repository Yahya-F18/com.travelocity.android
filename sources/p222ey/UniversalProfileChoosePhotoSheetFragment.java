package p222ey;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import ma.InterfaceC46486m0;
import org.jetbrains.annotations.NotNull;

/* compiled from: UniversalProfileChoosePhotoSheetFragment.kt */
@Metadata(m122959d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0012\b\u0087\b\u0018\u00002\u00020\u0001:\u0003\u0019\u001d B1\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\n\u001a\u00020\u0004¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\r\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u0010\u001a\u00020\u000fHÖ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u001a\u0010\u0015\u001a\u00020\u00142\b\u0010\u0013\u001a\u0004\u0018\u00010\u0012HÖ\u0003¢\u0006\u0004\b\u0015\u0010\u0016R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0019\u0010\u001aR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u001d\u0010\u000eR\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u001e\u0010\u001f\u001a\u0004\b \u0010!R\u0017\u0010\t\u001a\u00020\b8\u0006¢\u0006\f\n\u0004\b\"\u0010#\u001a\u0004\b\u0017\u0010$R\u0017\u0010\n\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b%\u0010\u001c\u001a\u0004\b\u001b\u0010\u000e¨\u0006&"}, m122960d2 = {"Ley/w1;", "Lma/m0;", "Ley/w1$a;", "cancelButton", "", "description", "Ley/w1$b;", "selectImageButton", "Ley/w1$c;", "takePhotoButton", "title", "<init>", "(Ley/w1$a;Ljava/lang/String;Ley/w1$b;Ley/w1$c;Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "d", "Ley/w1$a;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Ley/w1$a;", "e", "Ljava/lang/String;", "b", PhoneLaunchActivity.TAG, "Ley/w1$b;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "()Ley/w1$b;", "g", "Ley/w1$c;", "()Ley/w1$c;", "h", "customer-profile_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: ey.w1, reason: from toString */
/* loaded from: classes15.dex */
public final /* data */ class UniversalProfileChoosePhotoSheetFragment implements InterfaceC46486m0 {

    /* renamed from: d, reason: from kotlin metadata and from toString */
    public final CancelButton cancelButton;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    @NotNull
    public final String description;

    /* renamed from: f, reason: from kotlin metadata and from toString */
    @NotNull
    public final SelectImageButton selectImageButton;

    /* renamed from: g, reason: from kotlin metadata and from toString */
    @NotNull
    public final TakePhotoButton takePhotoButton;

    /* renamed from: h, reason: from kotlin metadata and from toString */
    @NotNull
    public final String title;

    /* compiled from: UniversalProfileChoosePhotoSheetFragment.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Ley/w1$a;", "", "", "__typename", "Ley/m1;", "universalProfileButtonFragment", "<init>", "(Ljava/lang/String;Ley/m1;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Ley/m1;", "()Ley/m1;", "customer-profile_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: ey.w1$a, reason: from toString */
    public static final /* data */ class CancelButton {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final UniversalProfileButtonFragment universalProfileButtonFragment;

        public CancelButton(@NotNull String __typename, @NotNull UniversalProfileButtonFragment universalProfileButtonFragment) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(universalProfileButtonFragment, "universalProfileButtonFragment");
            this.__typename = __typename;
            this.universalProfileButtonFragment = universalProfileButtonFragment;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final UniversalProfileButtonFragment getUniversalProfileButtonFragment() {
            return this.universalProfileButtonFragment;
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
            if (!(other instanceof CancelButton)) {
                return false;
            }
            CancelButton cancelButton = (CancelButton) other;
            return Intrinsics.m123810e(this.__typename, cancelButton.__typename) && Intrinsics.m123810e(this.universalProfileButtonFragment, cancelButton.universalProfileButtonFragment);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.universalProfileButtonFragment.hashCode();
        }

        @NotNull
        public String toString() {
            return "CancelButton(__typename=" + this.__typename + ", universalProfileButtonFragment=" + this.universalProfileButtonFragment + ")";
        }
    }

    /* compiled from: UniversalProfileChoosePhotoSheetFragment.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Ley/w1$b;", "", "", "__typename", "Ley/m1;", "universalProfileButtonFragment", "<init>", "(Ljava/lang/String;Ley/m1;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Ley/m1;", "()Ley/m1;", "customer-profile_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: ey.w1$b, reason: from toString */
    public static final /* data */ class SelectImageButton {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final UniversalProfileButtonFragment universalProfileButtonFragment;

        public SelectImageButton(@NotNull String __typename, @NotNull UniversalProfileButtonFragment universalProfileButtonFragment) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(universalProfileButtonFragment, "universalProfileButtonFragment");
            this.__typename = __typename;
            this.universalProfileButtonFragment = universalProfileButtonFragment;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final UniversalProfileButtonFragment getUniversalProfileButtonFragment() {
            return this.universalProfileButtonFragment;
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
            if (!(other instanceof SelectImageButton)) {
                return false;
            }
            SelectImageButton selectImageButton = (SelectImageButton) other;
            return Intrinsics.m123810e(this.__typename, selectImageButton.__typename) && Intrinsics.m123810e(this.universalProfileButtonFragment, selectImageButton.universalProfileButtonFragment);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.universalProfileButtonFragment.hashCode();
        }

        @NotNull
        public String toString() {
            return "SelectImageButton(__typename=" + this.__typename + ", universalProfileButtonFragment=" + this.universalProfileButtonFragment + ")";
        }
    }

    /* compiled from: UniversalProfileChoosePhotoSheetFragment.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Ley/w1$c;", "", "", "__typename", "Ley/m1;", "universalProfileButtonFragment", "<init>", "(Ljava/lang/String;Ley/m1;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Ley/m1;", "()Ley/m1;", "customer-profile_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: ey.w1$c, reason: from toString */
    public static final /* data */ class TakePhotoButton {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final UniversalProfileButtonFragment universalProfileButtonFragment;

        public TakePhotoButton(@NotNull String __typename, @NotNull UniversalProfileButtonFragment universalProfileButtonFragment) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(universalProfileButtonFragment, "universalProfileButtonFragment");
            this.__typename = __typename;
            this.universalProfileButtonFragment = universalProfileButtonFragment;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final UniversalProfileButtonFragment getUniversalProfileButtonFragment() {
            return this.universalProfileButtonFragment;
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
            if (!(other instanceof TakePhotoButton)) {
                return false;
            }
            TakePhotoButton takePhotoButton = (TakePhotoButton) other;
            return Intrinsics.m123810e(this.__typename, takePhotoButton.__typename) && Intrinsics.m123810e(this.universalProfileButtonFragment, takePhotoButton.universalProfileButtonFragment);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.universalProfileButtonFragment.hashCode();
        }

        @NotNull
        public String toString() {
            return "TakePhotoButton(__typename=" + this.__typename + ", universalProfileButtonFragment=" + this.universalProfileButtonFragment + ")";
        }
    }

    public UniversalProfileChoosePhotoSheetFragment(CancelButton cancelButton, @NotNull String description, @NotNull SelectImageButton selectImageButton, @NotNull TakePhotoButton takePhotoButton, @NotNull String title) {
        Intrinsics.checkNotNullParameter(description, "description");
        Intrinsics.checkNotNullParameter(selectImageButton, "selectImageButton");
        Intrinsics.checkNotNullParameter(takePhotoButton, "takePhotoButton");
        Intrinsics.checkNotNullParameter(title, "title");
        this.cancelButton = cancelButton;
        this.description = description;
        this.selectImageButton = selectImageButton;
        this.takePhotoButton = takePhotoButton;
        this.title = title;
    }

    /* renamed from: a, reason: from getter */
    public final CancelButton getCancelButton() {
        return this.cancelButton;
    }

    @NotNull
    /* renamed from: b, reason: from getter */
    public final String getDescription() {
        return this.description;
    }

    @NotNull
    /* renamed from: c, reason: from getter */
    public final SelectImageButton getSelectImageButton() {
        return this.selectImageButton;
    }

    @NotNull
    /* renamed from: d, reason: from getter */
    public final TakePhotoButton getTakePhotoButton() {
        return this.takePhotoButton;
    }

    @NotNull
    /* renamed from: e, reason: from getter */
    public final String getTitle() {
        return this.title;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof UniversalProfileChoosePhotoSheetFragment)) {
            return false;
        }
        UniversalProfileChoosePhotoSheetFragment universalProfileChoosePhotoSheetFragment = (UniversalProfileChoosePhotoSheetFragment) other;
        return Intrinsics.m123810e(this.cancelButton, universalProfileChoosePhotoSheetFragment.cancelButton) && Intrinsics.m123810e(this.description, universalProfileChoosePhotoSheetFragment.description) && Intrinsics.m123810e(this.selectImageButton, universalProfileChoosePhotoSheetFragment.selectImageButton) && Intrinsics.m123810e(this.takePhotoButton, universalProfileChoosePhotoSheetFragment.takePhotoButton) && Intrinsics.m123810e(this.title, universalProfileChoosePhotoSheetFragment.title);
    }

    public int hashCode() {
        CancelButton cancelButton = this.cancelButton;
        return ((((((((cancelButton == null ? 0 : cancelButton.hashCode()) * 31) + this.description.hashCode()) * 31) + this.selectImageButton.hashCode()) * 31) + this.takePhotoButton.hashCode()) * 31) + this.title.hashCode();
    }

    @NotNull
    public String toString() {
        return "UniversalProfileChoosePhotoSheetFragment(cancelButton=" + this.cancelButton + ", description=" + this.description + ", selectImageButton=" + this.selectImageButton + ", takePhotoButton=" + this.takePhotoButton + ", title=" + this.title + ")";
    }
}
