package bz0;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.util.Arrays;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import np3.InterfaceC55851c;
import org.jetbrains.annotations.NotNull;

/* compiled from: AdditionalContext.kt */
@Metadata(m122959d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u001c\b\u0087\b\u0018\u0000 /2\u00020\u0001:\u0001\u0017B;\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004\u0012\u0010\b\u0002\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0004\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\t¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\u000e\u001a\u00020\rHÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0011\u001a\u00020\u0010HÖ\u0001¢\u0006\u0004\b\u0011\u0010\u0012J\u001a\u0010\u0015\u001a\u00020\u00142\b\u0010\u0013\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0015\u0010\u0016R\"\u0010\u0003\u001a\u00020\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0019\u0010\u001a\"\u0004\b\u001b\u0010\u001cR(\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u001d\u0010\u001e\u001a\u0004\b\u001f\u0010 \"\u0004\b!\u0010\"R*\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b#\u0010$\u001a\u0004\b%\u0010&\"\u0004\b'\u0010(R$\u0010\n\u001a\u0004\u0018\u00010\t8\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b)\u0010*\u001a\u0004\b+\u0010,\"\u0004\b-\u0010.¨\u00060"}, m122960d2 = {"Lbz0/a;", "", "Lbz0/l;", "userInterface", "", "Lbz0/h;", "imageList", "Lbz0/b;", "algorithmList", "Lbz0/g;", "imageGallery", "<init>", "(Lbz0/l;[Lbz0/h;[Lbz0/b;Lbz0/g;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lbz0/l;", "getUserInterface", "()Lbz0/l;", "setUserInterface", "(Lbz0/l;)V", "b", "[Lbz0/h;", "getImageList", "()[Lbz0/h;", "setImageList", "([Lbz0/h;)V", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "[Lbz0/b;", "getAlgorithmList", "()[Lbz0/b;", "setAlgorithmList", "([Lbz0/b;)V", "d", "Lbz0/g;", "getImageGallery", "()Lbz0/g;", "setImageGallery", "(Lbz0/g;)V", "e", "lodging_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: bz0.a, reason: from toString */
/* loaded from: classes16.dex */
public final /* data */ class AdditionalContext {

    /* renamed from: f */
    public static final int f37590f = 8;

    /* renamed from: a, reason: from kotlin metadata and from toString */
    @InterfaceC55851c("user_interface")
    @NotNull
    public UserInterface userInterface;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    @InterfaceC55851c("image_list")
    @NotNull
    public ImageListItem[] imageList;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    @InterfaceC55851c("algorithm_list")
    public AlgorithmListItem[] algorithmList;

    /* renamed from: d, reason: from kotlin metadata and from toString */
    @InterfaceC55851c("image_gallery")
    public ImageGallery imageGallery;

    public AdditionalContext(@NotNull UserInterface userInterface, @NotNull ImageListItem[] imageList, AlgorithmListItem[] algorithmListItemArr, ImageGallery imageGallery) {
        Intrinsics.checkNotNullParameter(userInterface, "userInterface");
        Intrinsics.checkNotNullParameter(imageList, "imageList");
        this.userInterface = userInterface;
        this.imageList = imageList;
        this.algorithmList = algorithmListItemArr;
        this.imageGallery = imageGallery;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof AdditionalContext)) {
            return false;
        }
        AdditionalContext additionalContext = (AdditionalContext) other;
        return Intrinsics.m123810e(this.userInterface, additionalContext.userInterface) && Intrinsics.m123810e(this.imageList, additionalContext.imageList) && Intrinsics.m123810e(this.algorithmList, additionalContext.algorithmList) && Intrinsics.m123810e(this.imageGallery, additionalContext.imageGallery);
    }

    public int hashCode() {
        int iHashCode = ((this.userInterface.hashCode() * 31) + Arrays.hashCode(this.imageList)) * 31;
        AlgorithmListItem[] algorithmListItemArr = this.algorithmList;
        int iHashCode2 = (iHashCode + (algorithmListItemArr == null ? 0 : Arrays.hashCode(algorithmListItemArr))) * 31;
        ImageGallery imageGallery = this.imageGallery;
        return iHashCode2 + (imageGallery != null ? imageGallery.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "AdditionalContext(userInterface=" + this.userInterface + ", imageList=" + Arrays.toString(this.imageList) + ", algorithmList=" + Arrays.toString(this.algorithmList) + ", imageGallery=" + this.imageGallery + ")";
    }
}
