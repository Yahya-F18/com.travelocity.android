package h81;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.util.Arrays;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import np3.InterfaceC55851c;
import org.jetbrains.annotations.NotNull;

/* compiled from: AdditionalContext.kt */
@Metadata(m122959d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u001c\b\u0087\b\u0018\u0000 /2\u00020\u0001:\u0001\u0017BC\u0012\u0010\b\u0002\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0007\u0012\u0010\b\u0002\u0010\n\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\u000e\u001a\u00020\rHÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0011\u001a\u00020\u0010HÖ\u0001¢\u0006\u0004\b\u0011\u0010\u0012J\u001a\u0010\u0015\u001a\u00020\u00142\b\u0010\u0013\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0015\u0010\u0016R*\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0019\u0010\u001a\"\u0004\b\u001b\u0010\u001cR$\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u001d\u0010\u001e\u001a\u0004\b\u001f\u0010 \"\u0004\b!\u0010\"R$\u0010\b\u001a\u0004\u0018\u00010\u00078\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b#\u0010$\u001a\u0004\b%\u0010&\"\u0004\b'\u0010(R*\u0010\n\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b)\u0010*\u001a\u0004\b+\u0010,\"\u0004\b-\u0010.¨\u00060"}, m122960d2 = {"Lh81/a;", "", "", "Lh81/b;", "algorithmList", "Lh81/o;", "userInterface", "Lh81/g;", "imageGallery", "Lh81/h;", "imageList", "<init>", "([Lh81/b;Lh81/o;Lh81/g;[Lh81/h;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "[Lh81/b;", "getAlgorithmList", "()[Lh81/b;", "setAlgorithmList", "([Lh81/b;)V", "b", "Lh81/o;", "getUserInterface", "()Lh81/o;", "setUserInterface", "(Lh81/o;)V", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Lh81/g;", "getImageGallery", "()Lh81/g;", "setImageGallery", "(Lh81/g;)V", "d", "[Lh81/h;", "getImageList", "()[Lh81/h;", "setImageList", "([Lh81/h;)V", "e", "discovery_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: h81.a, reason: from toString */
/* loaded from: classes16.dex */
public final /* data */ class AdditionalContext {

    /* renamed from: f */
    public static final int f118236f = 8;

    /* renamed from: a, reason: from kotlin metadata and from toString */
    @InterfaceC55851c("algorithm_list")
    public AlgorithmListItem[] algorithmList;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    @InterfaceC55851c("user_interface")
    public UserInterface userInterface;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    @InterfaceC55851c("image_gallery")
    public ImageGallery imageGallery;

    /* renamed from: d, reason: from kotlin metadata and from toString */
    @InterfaceC55851c("image_list")
    public ImageListItem[] imageList;

    public AdditionalContext() {
        this(null, null, null, null, 15, null);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof AdditionalContext)) {
            return false;
        }
        AdditionalContext additionalContext = (AdditionalContext) other;
        return Intrinsics.m123810e(this.algorithmList, additionalContext.algorithmList) && Intrinsics.m123810e(this.userInterface, additionalContext.userInterface) && Intrinsics.m123810e(this.imageGallery, additionalContext.imageGallery) && Intrinsics.m123810e(this.imageList, additionalContext.imageList);
    }

    public int hashCode() {
        AlgorithmListItem[] algorithmListItemArr = this.algorithmList;
        int iHashCode = (algorithmListItemArr == null ? 0 : Arrays.hashCode(algorithmListItemArr)) * 31;
        UserInterface userInterface = this.userInterface;
        int iHashCode2 = (iHashCode + (userInterface == null ? 0 : userInterface.hashCode())) * 31;
        ImageGallery imageGallery = this.imageGallery;
        int iHashCode3 = (iHashCode2 + (imageGallery == null ? 0 : imageGallery.hashCode())) * 31;
        ImageListItem[] imageListItemArr = this.imageList;
        return iHashCode3 + (imageListItemArr != null ? Arrays.hashCode(imageListItemArr) : 0);
    }

    @NotNull
    public String toString() {
        return "AdditionalContext(algorithmList=" + Arrays.toString(this.algorithmList) + ", userInterface=" + this.userInterface + ", imageGallery=" + this.imageGallery + ", imageList=" + Arrays.toString(this.imageList) + ")";
    }

    public AdditionalContext(AlgorithmListItem[] algorithmListItemArr, UserInterface userInterface, ImageGallery imageGallery, ImageListItem[] imageListItemArr) {
        this.algorithmList = algorithmListItemArr;
        this.userInterface = userInterface;
        this.imageGallery = imageGallery;
        this.imageList = imageListItemArr;
    }

    public /* synthetic */ AdditionalContext(AlgorithmListItem[] algorithmListItemArr, UserInterface userInterface, ImageGallery imageGallery, ImageListItem[] imageListItemArr, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        this((i14 & 1) != 0 ? null : algorithmListItemArr, (i14 & 2) != 0 ? null : userInterface, (i14 & 4) != 0 ? null : imageGallery, (i14 & 8) != 0 ? null : imageListItemArr);
    }
}
