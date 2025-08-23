package iu2;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import ku2.EnumC42182a;
import org.jetbrains.annotations.NotNull;
import t50.TripsUIButton;
import x60.ImageGallerySheetToolbar;

/* compiled from: ImageGalleryViewModel.kt */
@Metadata(m122959d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0087\b\u0018\u0000 \u00172\u00020\u0001:\u0002\t\u0007B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\u0007\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\t\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\t\u0010\bJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\u000e\u001a\u00020\rHÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u001a\u0010\u0012\u001a\u00020\u00112\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0012\u0010\u0013R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0007\u0010\u0014\u001a\u0004\b\u0015\u0010\bR\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\t\u0010\u0014\u001a\u0004\b\u0016\u0010\b¨\u0006\u0018"}, m122960d2 = {"Liu2/e;", "", "Liu2/e$b;", "grid", "list", "<init>", "(Liu2/e$b;Liu2/e$b;)V", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Liu2/e$b;", "b", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "Liu2/e$b;", "getGrid", "getList", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "trips_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: iu2.e, reason: from toString */
/* loaded from: classes2.dex */
public final /* data */ class GalleryToggleIcons {

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    /* renamed from: d */
    public static final int f136097d = 8;

    /* renamed from: a, reason: from kotlin metadata and from toString */
    @NotNull
    public final GalleryLayoutToggleIcon grid;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    @NotNull
    public final GalleryLayoutToggleIcon list;

    /* compiled from: ImageGalleryViewModel.kt */
    @Metadata(m122959d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, m122960d2 = {"Liu2/e$a;", "", "<init>", "()V", "Lx60/y;", "toolbar", "Liu2/e;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lx60/y;)Liu2/e;", "trips_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: iu2.e$a, reason: from kotlin metadata */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        /* renamed from: a */
        public final GalleryToggleIcons m106317a(@NotNull ImageGallerySheetToolbar toolbar) {
            Intrinsics.checkNotNullParameter(toolbar, "toolbar");
            return new GalleryToggleIcons(C35619p.m106361l(toolbar.getListViewButton().getTripsUITertiaryButton(), EnumC42182a.f167302f), C35619p.m106361l(toolbar.getGridViewButton().getTripsUITertiaryButton(), EnumC42182a.f167301e));
        }

        public Companion() {
        }
    }

    /* compiled from: ImageGalleryViewModel.kt */
    @Metadata(m122959d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\t\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\t\u001a\u00020\bHÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u0010\u001a\u00020\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0010\u0010\u0011R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0012\u0010\u0014R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0015\u0010\u0017¨\u0006\u0018"}, m122960d2 = {"Liu2/e$b;", "", "Lt50/c1;", "button", "Lku2/a;", "type", "<init>", "(Lt50/c1;Lku2/a;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lt50/c1;", "()Lt50/c1;", "b", "Lku2/a;", "()Lku2/a;", "trips_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: iu2.e$b, reason: from toString */
    public static final /* data */ class GalleryLayoutToggleIcon {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final TripsUIButton button;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final EnumC42182a type;

        public GalleryLayoutToggleIcon(@NotNull TripsUIButton button, @NotNull EnumC42182a type) {
            Intrinsics.checkNotNullParameter(button, "button");
            Intrinsics.checkNotNullParameter(type, "type");
            this.button = button;
            this.type = type;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final TripsUIButton getButton() {
            return this.button;
        }

        @NotNull
        /* renamed from: b, reason: from getter */
        public final EnumC42182a getType() {
            return this.type;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof GalleryLayoutToggleIcon)) {
                return false;
            }
            GalleryLayoutToggleIcon galleryLayoutToggleIcon = (GalleryLayoutToggleIcon) other;
            return Intrinsics.m123810e(this.button, galleryLayoutToggleIcon.button) && this.type == galleryLayoutToggleIcon.type;
        }

        public int hashCode() {
            return (this.button.hashCode() * 31) + this.type.hashCode();
        }

        @NotNull
        public String toString() {
            return "GalleryLayoutToggleIcon(button=" + this.button + ", type=" + this.type + ")";
        }
    }

    public GalleryToggleIcons(@NotNull GalleryLayoutToggleIcon grid, @NotNull GalleryLayoutToggleIcon list) {
        Intrinsics.checkNotNullParameter(grid, "grid");
        Intrinsics.checkNotNullParameter(list, "list");
        this.grid = grid;
        this.list = list;
    }

    @NotNull
    /* renamed from: a, reason: from getter */
    public final GalleryLayoutToggleIcon getGrid() {
        return this.grid;
    }

    @NotNull
    /* renamed from: b, reason: from getter */
    public final GalleryLayoutToggleIcon getList() {
        return this.list;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof GalleryToggleIcons)) {
            return false;
        }
        GalleryToggleIcons galleryToggleIcons = (GalleryToggleIcons) other;
        return Intrinsics.m123810e(this.grid, galleryToggleIcons.grid) && Intrinsics.m123810e(this.list, galleryToggleIcons.list);
    }

    public int hashCode() {
        return (this.grid.hashCode() * 31) + this.list.hashCode();
    }

    @NotNull
    public String toString() {
        return "GalleryToggleIcons(grid=" + this.grid + ", list=" + this.list + ")";
    }
}
