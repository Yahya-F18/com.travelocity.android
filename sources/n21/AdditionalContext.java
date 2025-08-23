package n21;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.util.Arrays;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import np3.InterfaceC55851c;
import org.jetbrains.annotations.NotNull;

/* compiled from: AdditionalContext.kt */
@Metadata(m122959d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0016\b\u0087\b\u0018\u0000 '2\u00020\u0001:\u0001\u0015B)\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000f\u001a\u00020\u000eHÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u001a\u0010\u0013\u001a\u00020\u00122\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0013\u0010\u0014R(\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018\"\u0004\b\u0019\u0010\u001aR\"\u0010\u0006\u001a\u00020\u00058\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u001d\u0010\u001e\"\u0004\b\u001f\u0010 R$\u0010\b\u001a\u0004\u0018\u00010\u00078\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b!\u0010\"\u001a\u0004\b#\u0010$\"\u0004\b%\u0010&¨\u0006("}, m122960d2 = {"Ln21/a;", "", "", "Ln21/e;", "imageList", "Ln21/d;", "imageGallery", "Ln21/i;", "userInterface", "<init>", "([Ln21/e;Ln21/d;Ln21/i;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "[Ln21/e;", "getImageList", "()[Ln21/e;", "setImageList", "([Ln21/e;)V", "b", "Ln21/d;", "getImageGallery", "()Ln21/d;", "setImageGallery", "(Ln21/d;)V", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Ln21/i;", "getUserInterface", "()Ln21/i;", "setUserInterface", "(Ln21/i;)V", "d", "lodging_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: n21.a, reason: from toString */
/* loaded from: classes16.dex */
public final /* data */ class AdditionalContext {

    /* renamed from: e */
    public static final int f214795e = 8;

    /* renamed from: a, reason: from kotlin metadata and from toString */
    @InterfaceC55851c("image_list")
    @NotNull
    public ImageListItem[] imageList;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    @InterfaceC55851c("image_gallery")
    @NotNull
    public ImageGallery imageGallery;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    @InterfaceC55851c("user_interface")
    public UserInterface userInterface;

    public AdditionalContext(@NotNull ImageListItem[] imageList, @NotNull ImageGallery imageGallery, UserInterface userInterface) {
        Intrinsics.checkNotNullParameter(imageList, "imageList");
        Intrinsics.checkNotNullParameter(imageGallery, "imageGallery");
        this.imageList = imageList;
        this.imageGallery = imageGallery;
        this.userInterface = userInterface;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof AdditionalContext)) {
            return false;
        }
        AdditionalContext additionalContext = (AdditionalContext) other;
        return Intrinsics.m123810e(this.imageList, additionalContext.imageList) && Intrinsics.m123810e(this.imageGallery, additionalContext.imageGallery) && Intrinsics.m123810e(this.userInterface, additionalContext.userInterface);
    }

    public int hashCode() {
        int iHashCode = ((Arrays.hashCode(this.imageList) * 31) + this.imageGallery.hashCode()) * 31;
        UserInterface userInterface = this.userInterface;
        return iHashCode + (userInterface == null ? 0 : userInterface.hashCode());
    }

    @NotNull
    public String toString() {
        return "AdditionalContext(imageList=" + Arrays.toString(this.imageList) + ", imageGallery=" + this.imageGallery + ", userInterface=" + this.userInterface + ")";
    }
}
