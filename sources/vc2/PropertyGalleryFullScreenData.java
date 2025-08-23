package vc2;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.ImageElement;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import nq1.ImageCarouselData;
import org.jetbrains.annotations.NotNull;

/* compiled from: PropertyGalleryData.kt */
@Metadata(m122959d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0081\b\u0018\u00002\u00020\u0001B!\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\u000e\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\t\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u0010\u001a\u00020\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0010\u0010\u0011R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0012\u0010\nR\u001f\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0014\u0010\u0016¨\u0006\u0017"}, m122960d2 = {"Lvc2/e;", "", "", ImageElement.JSON_PROPERTY_ACCESSIBILITY_LABEL, "", "Lnq1/b;", "propertyImageList", "<init>", "(Ljava/lang/String;Ljava/util/List;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Ljava/util/List;", "()Ljava/util/List;", "lodging_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: vc2.e, reason: from toString */
/* loaded from: classes19.dex */
public final /* data */ class PropertyGalleryFullScreenData {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    public final String accessibilityLabel;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    public final List<ImageCarouselData> propertyImageList;

    public PropertyGalleryFullScreenData(String str, List<ImageCarouselData> list) {
        this.accessibilityLabel = str;
        this.propertyImageList = list;
    }

    /* renamed from: a, reason: from getter */
    public final String getAccessibilityLabel() {
        return this.accessibilityLabel;
    }

    /* renamed from: b */
    public final List<ImageCarouselData> m243532b() {
        return this.propertyImageList;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PropertyGalleryFullScreenData)) {
            return false;
        }
        PropertyGalleryFullScreenData propertyGalleryFullScreenData = (PropertyGalleryFullScreenData) other;
        return Intrinsics.m123810e(this.accessibilityLabel, propertyGalleryFullScreenData.accessibilityLabel) && Intrinsics.m123810e(this.propertyImageList, propertyGalleryFullScreenData.propertyImageList);
    }

    public int hashCode() {
        String str = this.accessibilityLabel;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        List<ImageCarouselData> list = this.propertyImageList;
        return iHashCode + (list != null ? list.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "PropertyGalleryFullScreenData(accessibilityLabel=" + this.accessibilityLabel + ", propertyImageList=" + this.propertyImageList + ")";
    }
}
