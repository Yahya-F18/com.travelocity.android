package p378kc;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.DialogElement;
import java.util.List;
import kotlin.KotlinNothingValueException;
import kotlin.Metadata;
import kotlin.collections.C41063f;
import kotlin.jvm.internal.Intrinsics;
import ma.C46463b;
import ma.C46466c0;
import ma.C46471f;
import ma.InterfaceC46460a;
import org.jetbrains.annotations.NotNull;
import p378kc.AffiliatesPreviewCollectionSuccessResponse;
import qa.InterfaceC62144f;
import qa.InterfaceC62145g;

/* compiled from: AffiliatesPreviewCollectionSuccessResponseImpl_ResponseAdapter.kt */
@Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0005\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001f\u0010\t\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\nJ'\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u001d\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00120\u00118\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0017"}, m122960d2 = {"Lkc/pl;", "Lma/a;", "Lkc/ol;", "<init>", "()V", "Lqa/f;", "reader", "Lma/c0;", "customScalarAdapters", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lqa/f;Lma/c0;)Lkc/ol;", "Lqa/g;", "writer", "value", "", "b", "(Lqa/g;Lma/c0;Lkc/ol;)V", "", "", "Ljava/util/List;", "getRESPONSE_NAMES", "()Ljava/util/List;", "RESPONSE_NAMES", "affiliate_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: kc.pl */
/* loaded from: classes12.dex */
public final class C39707pl implements InterfaceC46460a<AffiliatesPreviewCollectionSuccessResponse> {

    /* renamed from: a */
    @NotNull
    public static final C39707pl f154209a = new C39707pl();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<String> RESPONSE_NAMES = C41063f.m123530q("shopDetails", "collectionDetails", DialogElement.JSON_PROPERTY_CLOSE_ACTION, "impressionAnalytics", "collectionHeader");

    /* renamed from: c */
    public static final int f154211c = 8;

    @Override // ma.InterfaceC46460a
    @NotNull
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public AffiliatesPreviewCollectionSuccessResponse fromJson(@NotNull InterfaceC62144f reader, @NotNull C46466c0 customScalarAdapters) {
        Intrinsics.checkNotNullParameter(reader, "reader");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        AffiliatesPreviewCollectionSuccessResponse.ShopDetails shopDetails = null;
        AffiliatesPreviewCollectionSuccessResponse.CollectionDetails collectionDetails = null;
        AffiliatesPreviewCollectionSuccessResponse.CloseAction closeAction = null;
        List listFromJson = null;
        AffiliatesPreviewCollectionSuccessResponse.CollectionHeader collectionHeader = null;
        while (true) {
            int iSelectName = reader.selectName(RESPONSE_NAMES);
            if (iSelectName == 0) {
                shopDetails = (AffiliatesPreviewCollectionSuccessResponse.ShopDetails) C46463b.m146339c(C39892ul.f154980a, true).fromJson(reader, customScalarAdapters);
            } else if (iSelectName == 1) {
                collectionDetails = (AffiliatesPreviewCollectionSuccessResponse.CollectionDetails) C46463b.m146339c(C39781rl.f154531a, true).fromJson(reader, customScalarAdapters);
            } else if (iSelectName == 2) {
                closeAction = (AffiliatesPreviewCollectionSuccessResponse.CloseAction) C46463b.m146339c(C39744ql.f154368a, true).fromJson(reader, customScalarAdapters);
            } else if (iSelectName == 3) {
                listFromJson = C46463b.m146337a(C46463b.m146339c(C39855tl.f154841a, true)).fromJson(reader, customScalarAdapters);
            } else {
                if (iSelectName != 4) {
                    break;
                }
                collectionHeader = (AffiliatesPreviewCollectionSuccessResponse.CollectionHeader) C46463b.m146339c(C39818sl.f154685a, true).fromJson(reader, customScalarAdapters);
            }
        }
        if (shopDetails == null) {
            C46471f.m146418a(reader, "shopDetails");
            throw new KotlinNothingValueException();
        }
        if (collectionDetails == null) {
            C46471f.m146418a(reader, "collectionDetails");
            throw new KotlinNothingValueException();
        }
        if (closeAction == null) {
            C46471f.m146418a(reader, DialogElement.JSON_PROPERTY_CLOSE_ACTION);
            throw new KotlinNothingValueException();
        }
        if (listFromJson == null) {
            C46471f.m146418a(reader, "impressionAnalytics");
            throw new KotlinNothingValueException();
        }
        if (collectionHeader != null) {
            return new AffiliatesPreviewCollectionSuccessResponse(shopDetails, collectionDetails, closeAction, listFromJson, collectionHeader);
        }
        C46471f.m146418a(reader, "collectionHeader");
        throw new KotlinNothingValueException();
    }

    @Override // ma.InterfaceC46460a
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public void toJson(@NotNull InterfaceC62145g writer, @NotNull C46466c0 customScalarAdapters, @NotNull AffiliatesPreviewCollectionSuccessResponse value) {
        Intrinsics.checkNotNullParameter(writer, "writer");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        Intrinsics.checkNotNullParameter(value, "value");
        writer.mo193593r0("shopDetails");
        C46463b.m146339c(C39892ul.f154980a, true).toJson(writer, customScalarAdapters, value.getShopDetails());
        writer.mo193593r0("collectionDetails");
        C46463b.m146339c(C39781rl.f154531a, true).toJson(writer, customScalarAdapters, value.getCollectionDetails());
        writer.mo193593r0(DialogElement.JSON_PROPERTY_CLOSE_ACTION);
        C46463b.m146339c(C39744ql.f154368a, true).toJson(writer, customScalarAdapters, value.getCloseAction());
        writer.mo193593r0("impressionAnalytics");
        C46463b.m146337a(C46463b.m146339c(C39855tl.f154841a, true)).toJson(writer, customScalarAdapters, value.m118792d());
        writer.mo193593r0("collectionHeader");
        C46463b.m146339c(C39818sl.f154685a, true).toJson(writer, customScalarAdapters, value.getCollectionHeader());
    }
}
