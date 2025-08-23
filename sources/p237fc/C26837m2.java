package p237fc;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys;
import java.io.IOException;
import java.util.List;
import kotlin.KotlinNothingValueException;
import kotlin.Metadata;
import kotlin.collections.C41063f;
import kotlin.jvm.internal.Intrinsics;
import ma.C46463b;
import ma.C46466c0;
import ma.C46471f;
import ma.C46496r0;
import ma.InterfaceC46460a;
import org.jetbrains.annotations.NotNull;
import p237fc.AffiliatesTravelerCollectionFragment;
import qa.InterfaceC62144f;
import qa.InterfaceC62145g;

/* compiled from: AffiliatesTravelerCollectionFragmentImpl_ResponseAdapter.kt */
@Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0005\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001f\u0010\t\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\nJ'\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u001d\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00120\u00118\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0017"}, m122960d2 = {"Lfc/m2;", "Lma/a;", "Lfc/l2;", "<init>", "()V", "Lqa/f;", "reader", "Lma/c0;", "customScalarAdapters", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lqa/f;Lma/c0;)Lfc/l2;", "Lqa/g;", "writer", "value", "", "b", "(Lqa/g;Lma/c0;Lfc/l2;)V", "", "", "Ljava/util/List;", "getRESPONSE_NAMES", "()Ljava/util/List;", "RESPONSE_NAMES", "affiliate_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: fc.m2 */
/* loaded from: classes12.dex */
public final class C26837m2 implements InterfaceC46460a<AffiliatesTravelerCollectionFragment> {

    /* renamed from: a */
    @NotNull
    public static final C26837m2 f98266a = new C26837m2();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<String> RESPONSE_NAMES = C41063f.m123530q("collectionHandle", "name", "description", OTUXParamsKeys.OT_UX_SUMMARY, "legalEngagementText", "descriptionImage", "splashScreenAutoDismissAfterMilliSecs", "splashScreenAnnounceAccessibilityLabel", "splashScreenImage", "shareButton", "items");

    /* renamed from: c */
    public static final int f98268c = 8;

    @Override // ma.InterfaceC46460a
    @NotNull
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public AffiliatesTravelerCollectionFragment fromJson(@NotNull InterfaceC62144f reader, @NotNull C46466c0 customScalarAdapters) throws IOException {
        Intrinsics.checkNotNullParameter(reader, "reader");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        Integer numFromJson = null;
        String strFromJson = null;
        String strFromJson2 = null;
        String strFromJson3 = null;
        String strFromJson4 = null;
        String strFromJson5 = null;
        AffiliatesTravelerCollectionFragment.DescriptionImage descriptionImage = null;
        String strFromJson6 = null;
        AffiliatesTravelerCollectionFragment.SplashScreenImage splashScreenImage = null;
        AffiliatesTravelerCollectionFragment.ShareButton shareButton = null;
        AffiliatesTravelerCollectionFragment.Items items = null;
        while (true) {
            switch (reader.selectName(RESPONSE_NAMES)) {
                case 0:
                    strFromJson = C46463b.f186407a.fromJson(reader, customScalarAdapters);
                    break;
                case 1:
                    strFromJson2 = C46463b.f186407a.fromJson(reader, customScalarAdapters);
                    break;
                case 2:
                    strFromJson3 = C46463b.f186407a.fromJson(reader, customScalarAdapters);
                    break;
                case 3:
                    strFromJson4 = C46463b.f186407a.fromJson(reader, customScalarAdapters);
                    break;
                case 4:
                    strFromJson5 = C46463b.f186415i.fromJson(reader, customScalarAdapters);
                    break;
                case 5:
                    descriptionImage = (AffiliatesTravelerCollectionFragment.DescriptionImage) C46463b.m146338b(C46463b.m146339c(C26846n2.f98293a, true)).fromJson(reader, customScalarAdapters);
                    break;
                case 6:
                    numFromJson = C46463b.f186408b.fromJson(reader, customScalarAdapters);
                    break;
                case 7:
                    strFromJson6 = C46463b.f186415i.fromJson(reader, customScalarAdapters);
                    break;
                case 8:
                    splashScreenImage = (AffiliatesTravelerCollectionFragment.SplashScreenImage) C46463b.m146338b(C46463b.m146339c(C26872q2.f98400a, true)).fromJson(reader, customScalarAdapters);
                    break;
                case 9:
                    shareButton = (AffiliatesTravelerCollectionFragment.ShareButton) C46463b.m146339c(C26864p2.f98353a, true).fromJson(reader, customScalarAdapters);
                    break;
                case 10:
                    items = (AffiliatesTravelerCollectionFragment.Items) C46463b.m146339c(C26855o2.f98320a, true).fromJson(reader, customScalarAdapters);
                    break;
                default:
                    if (strFromJson == null) {
                        C46471f.m146418a(reader, "collectionHandle");
                        throw new KotlinNothingValueException();
                    }
                    if (strFromJson2 == null) {
                        C46471f.m146418a(reader, "name");
                        throw new KotlinNothingValueException();
                    }
                    if (strFromJson3 == null) {
                        C46471f.m146418a(reader, "description");
                        throw new KotlinNothingValueException();
                    }
                    if (strFromJson4 == null) {
                        C46471f.m146418a(reader, OTUXParamsKeys.OT_UX_SUMMARY);
                        throw new KotlinNothingValueException();
                    }
                    if (numFromJson == null) {
                        C46471f.m146418a(reader, "splashScreenAutoDismissAfterMilliSecs");
                        throw new KotlinNothingValueException();
                    }
                    int iIntValue = numFromJson.intValue();
                    if (shareButton == null) {
                        C46471f.m146418a(reader, "shareButton");
                        throw new KotlinNothingValueException();
                    }
                    if (items != null) {
                        return new AffiliatesTravelerCollectionFragment(strFromJson, strFromJson2, strFromJson3, strFromJson4, strFromJson5, descriptionImage, iIntValue, strFromJson6, splashScreenImage, shareButton, items);
                    }
                    C46471f.m146418a(reader, "items");
                    throw new KotlinNothingValueException();
            }
        }
    }

    @Override // ma.InterfaceC46460a
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public void toJson(@NotNull InterfaceC62145g writer, @NotNull C46466c0 customScalarAdapters, @NotNull AffiliatesTravelerCollectionFragment value) throws IOException {
        Intrinsics.checkNotNullParameter(writer, "writer");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        Intrinsics.checkNotNullParameter(value, "value");
        writer.mo193593r0("collectionHandle");
        InterfaceC46460a<String> interfaceC46460a = C46463b.f186407a;
        interfaceC46460a.toJson(writer, customScalarAdapters, value.getCollectionHandle());
        writer.mo193593r0("name");
        interfaceC46460a.toJson(writer, customScalarAdapters, value.getName());
        writer.mo193593r0("description");
        interfaceC46460a.toJson(writer, customScalarAdapters, value.getDescription());
        writer.mo193593r0(OTUXParamsKeys.OT_UX_SUMMARY);
        interfaceC46460a.toJson(writer, customScalarAdapters, value.getSummary());
        writer.mo193593r0("legalEngagementText");
        C46496r0<String> c46496r0 = C46463b.f186415i;
        c46496r0.toJson(writer, customScalarAdapters, value.getLegalEngagementText());
        writer.mo193593r0("descriptionImage");
        C46463b.m146338b(C46463b.m146339c(C26846n2.f98293a, true)).toJson(writer, customScalarAdapters, value.getDescriptionImage());
        writer.mo193593r0("splashScreenAutoDismissAfterMilliSecs");
        C46463b.f186408b.toJson(writer, customScalarAdapters, Integer.valueOf(value.getSplashScreenAutoDismissAfterMilliSecs()));
        writer.mo193593r0("splashScreenAnnounceAccessibilityLabel");
        c46496r0.toJson(writer, customScalarAdapters, value.getSplashScreenAnnounceAccessibilityLabel());
        writer.mo193593r0("splashScreenImage");
        C46463b.m146338b(C46463b.m146339c(C26872q2.f98400a, true)).toJson(writer, customScalarAdapters, value.getSplashScreenImage());
        writer.mo193593r0("shareButton");
        C46463b.m146339c(C26864p2.f98353a, true).toJson(writer, customScalarAdapters, value.getShareButton());
        writer.mo193593r0("items");
        C46463b.m146339c(C26855o2.f98320a, true).toJson(writer, customScalarAdapters, value.getItems());
    }
}
