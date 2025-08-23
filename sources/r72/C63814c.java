package r72;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.CarouselElement;
import kotlin.Metadata;
import p794z.InterfaceC86420k;

/* compiled from: LocalSnapPosition.kt */
@Metadata(m122959d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u000f\b\u0007\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002¢\u0006\u0004\b\u0005\u0010\u0006J?\u0010\r\u001a\u00020\u00022\u0006\u0010\u0007\u001a\u00020\u00022\u0006\u0010\b\u001a\u00020\u00022\u0006\u0010\t\u001a\u00020\u00022\u0006\u0010\n\u001a\u00020\u00022\u0006\u0010\u000b\u001a\u00020\u00022\u0006\u0010\f\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\r\u0010\u000eR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u000fR\u0014\u0010\u0004\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010\u000f¨\u0006\u0011"}, m122960d2 = {"Lr72/c;", "Lz/k;", "", CarouselElement.JSON_PROPERTY_VISIBLE_ITEM_COUNT, "spacingInPx", "<init>", "(II)V", "layoutSize", "itemSize", "beforeContentPadding", "afterContentPadding", "itemIndex", "itemCount", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(IIIIII)I", "I", "b", "common_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: r72.c */
/* loaded from: classes19.dex */
public final class C63814c implements InterfaceC86420k {

    /* renamed from: a, reason: from kotlin metadata */
    public final int visibleItemCount;

    /* renamed from: b, reason: from kotlin metadata */
    public final int spacingInPx;

    public C63814c(int i14, int i15) {
        this.visibleItemCount = i14;
        this.spacingInPx = i15;
    }

    @Override // p794z.InterfaceC86420k
    /* renamed from: a */
    public int mo198563a(int layoutSize, int itemSize, int beforeContentPadding, int afterContentPadding, int itemIndex, int itemCount) {
        return this.visibleItemCount % 2 == 1 ? (layoutSize - itemSize) / 2 : ((layoutSize / 2) - itemSize) - (this.spacingInPx / 2);
    }
}
