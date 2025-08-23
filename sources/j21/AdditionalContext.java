package j21;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.util.Arrays;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import np3.InterfaceC55851c;
import org.jetbrains.annotations.NotNull;

/* compiled from: AdditionalContext.kt */
@Metadata(m122959d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u001c\b\u0087\b\u0018\u0000 /2\u00020\u0001:\u0001\u0017B;\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0007\u0012\u0010\b\u0002\u0010\n\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\u0004¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\u000e\u001a\u00020\rHÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0011\u001a\u00020\u0010HÖ\u0001¢\u0006\u0004\b\u0011\u0010\u0012J\u001a\u0010\u0015\u001a\u00020\u00142\b\u0010\u0013\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0015\u0010\u0016R\"\u0010\u0003\u001a\u00020\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0019\u0010\u001a\"\u0004\b\u001b\u0010\u001cR(\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u001d\u0010\u001e\u001a\u0004\b\u001f\u0010 \"\u0004\b!\u0010\"R$\u0010\b\u001a\u0004\u0018\u00010\u00078\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b#\u0010$\u001a\u0004\b%\u0010&\"\u0004\b'\u0010(R*\u0010\n\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b)\u0010*\u001a\u0004\b+\u0010,\"\u0004\b-\u0010.¨\u00060"}, m122960d2 = {"Lj21/a;", "", "Lj21/e;", "imageGallery", "", "Lj21/f;", "imageList", "Lj21/k;", "userInterface", "Lj21/b;", "algorithmList", "<init>", "(Lj21/e;[Lj21/f;Lj21/k;[Lj21/b;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lj21/e;", "getImageGallery", "()Lj21/e;", "setImageGallery", "(Lj21/e;)V", "b", "[Lj21/f;", "getImageList", "()[Lj21/f;", "setImageList", "([Lj21/f;)V", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Lj21/k;", "getUserInterface", "()Lj21/k;", "setUserInterface", "(Lj21/k;)V", "d", "[Lj21/b;", "getAlgorithmList", "()[Lj21/b;", "setAlgorithmList", "([Lj21/b;)V", "e", "discovery_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: j21.a, reason: from toString */
/* loaded from: classes16.dex */
public final /* data */ class AdditionalContext {

    /* renamed from: f */
    public static final int f137916f = 8;

    /* renamed from: a, reason: from kotlin metadata and from toString */
    @InterfaceC55851c("image_gallery")
    @NotNull
    public ImageGallery imageGallery;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    @InterfaceC55851c("image_list")
    @NotNull
    public ImageListItem[] imageList;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    @InterfaceC55851c("user_interface")
    public UserInterface userInterface;

    /* renamed from: d, reason: from kotlin metadata and from toString */
    @InterfaceC55851c("algorithm_list")
    public AlgorithmListItem[] algorithmList;

    public AdditionalContext(@NotNull ImageGallery imageGallery, @NotNull ImageListItem[] imageList, UserInterface userInterface, AlgorithmListItem[] algorithmListItemArr) {
        Intrinsics.checkNotNullParameter(imageGallery, "imageGallery");
        Intrinsics.checkNotNullParameter(imageList, "imageList");
        this.imageGallery = imageGallery;
        this.imageList = imageList;
        this.userInterface = userInterface;
        this.algorithmList = algorithmListItemArr;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof AdditionalContext)) {
            return false;
        }
        AdditionalContext additionalContext = (AdditionalContext) other;
        return Intrinsics.m123810e(this.imageGallery, additionalContext.imageGallery) && Intrinsics.m123810e(this.imageList, additionalContext.imageList) && Intrinsics.m123810e(this.userInterface, additionalContext.userInterface) && Intrinsics.m123810e(this.algorithmList, additionalContext.algorithmList);
    }

    public int hashCode() {
        int iHashCode = ((this.imageGallery.hashCode() * 31) + Arrays.hashCode(this.imageList)) * 31;
        UserInterface userInterface = this.userInterface;
        int iHashCode2 = (iHashCode + (userInterface == null ? 0 : userInterface.hashCode())) * 31;
        AlgorithmListItem[] algorithmListItemArr = this.algorithmList;
        return iHashCode2 + (algorithmListItemArr != null ? Arrays.hashCode(algorithmListItemArr) : 0);
    }

    @NotNull
    public String toString() {
        return "AdditionalContext(imageGallery=" + this.imageGallery + ", imageList=" + Arrays.toString(this.imageList) + ", userInterface=" + this.userInterface + ", algorithmList=" + Arrays.toString(this.algorithmList) + ")";
    }
}
