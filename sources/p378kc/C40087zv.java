package p378kc;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.io.IOException;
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
import p378kc.AffiliatesVideoUploadHomeScreenFragment;
import qa.InterfaceC62144f;
import qa.InterfaceC62145g;

/* compiled from: AffiliatesVideoUploadHomeScreenFragmentImpl_ResponseAdapter.kt */
@Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0005\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001f\u0010\t\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\nJ'\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u001d\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00120\u00118\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0017"}, m122960d2 = {"Lkc/zv;", "Lma/a;", "Lkc/yv;", "<init>", "()V", "Lqa/f;", "reader", "Lma/c0;", "customScalarAdapters", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lqa/f;Lma/c0;)Lkc/yv;", "Lqa/g;", "writer", "value", "", "b", "(Lqa/g;Lma/c0;Lkc/yv;)V", "", "", "Ljava/util/List;", "getRESPONSE_NAMES", "()Ljava/util/List;", "RESPONSE_NAMES", "affiliate_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: kc.zv */
/* loaded from: classes12.dex */
public final class C40087zv implements InterfaceC46460a<AffiliatesVideoUploadHomeScreenFragment> {

    /* renamed from: a */
    @NotNull
    public static final C40087zv f155947a = new C40087zv();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<String> RESPONSE_NAMES = C41063f.m123530q("navigationBar", "productImage", "heading", "description", "videoRequirementsButton", "videoRequirementsDialog", "selectVideoButton", "permissionDeniedDialog", "fileValidations", "multiValidationFailureError", "contentGuidelines");

    /* renamed from: c */
    public static final int f155949c = 8;

    @Override // ma.InterfaceC46460a
    @NotNull
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public AffiliatesVideoUploadHomeScreenFragment fromJson(@NotNull InterfaceC62144f reader, @NotNull C46466c0 customScalarAdapters) {
        Intrinsics.checkNotNullParameter(reader, "reader");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        AffiliatesVideoUploadHomeScreenFragment.NavigationBar navigationBar = null;
        AffiliatesVideoUploadHomeScreenFragment.ProductImage productImage = null;
        AffiliatesVideoUploadHomeScreenFragment.Heading heading = null;
        List listFromJson = null;
        AffiliatesVideoUploadHomeScreenFragment.VideoRequirementsButton videoRequirementsButton = null;
        AffiliatesVideoUploadHomeScreenFragment.VideoRequirementsDialog videoRequirementsDialog = null;
        AffiliatesVideoUploadHomeScreenFragment.SelectVideoButton selectVideoButton = null;
        AffiliatesVideoUploadHomeScreenFragment.PermissionDeniedDialog permissionDeniedDialog = null;
        List listFromJson2 = null;
        AffiliatesVideoUploadHomeScreenFragment.MultiValidationFailureError multiValidationFailureError = null;
        AffiliatesVideoUploadHomeScreenFragment.ContentGuidelines contentGuidelines = null;
        while (true) {
            switch (reader.selectName(RESPONSE_NAMES)) {
                case 0:
                    navigationBar = (AffiliatesVideoUploadHomeScreenFragment.NavigationBar) C46463b.m146339c(C39350fw.f152619a, true).fromJson(reader, customScalarAdapters);
                    break;
                case 1:
                    productImage = (AffiliatesVideoUploadHomeScreenFragment.ProductImage) C46463b.m146339c(C39424hw.f152957a, true).fromJson(reader, customScalarAdapters);
                    break;
                case 2:
                    heading = (AffiliatesVideoUploadHomeScreenFragment.Heading) C46463b.m146339c(C39276dw.f152344a, true).fromJson(reader, customScalarAdapters);
                    break;
                case 3:
                    listFromJson = C46463b.m146337a(C46463b.m146339c(C39204bw.f152014a, true)).fromJson(reader, customScalarAdapters);
                    break;
                case 4:
                    videoRequirementsButton = (AffiliatesVideoUploadHomeScreenFragment.VideoRequirementsButton) C46463b.m146339c(C39496jw.f153311a, true).fromJson(reader, customScalarAdapters);
                    break;
                case 5:
                    videoRequirementsDialog = (AffiliatesVideoUploadHomeScreenFragment.VideoRequirementsDialog) C46463b.m146339c(C39533kw.f153437a, true).fromJson(reader, customScalarAdapters);
                    break;
                case 6:
                    selectVideoButton = (AffiliatesVideoUploadHomeScreenFragment.SelectVideoButton) C46463b.m146339c(C39459iw.f153128a, true).fromJson(reader, customScalarAdapters);
                    break;
                case 7:
                    permissionDeniedDialog = (AffiliatesVideoUploadHomeScreenFragment.PermissionDeniedDialog) C46463b.m146339c(C39387gw.f152791a, true).fromJson(reader, customScalarAdapters);
                    break;
                case 8:
                    listFromJson2 = C46463b.m146337a(C46463b.m146339c(C39240cw.f152173a, true)).fromJson(reader, customScalarAdapters);
                    break;
                case 9:
                    multiValidationFailureError = (AffiliatesVideoUploadHomeScreenFragment.MultiValidationFailureError) C46463b.m146339c(C39313ew.f152470a, true).fromJson(reader, customScalarAdapters);
                    break;
                case 10:
                    contentGuidelines = (AffiliatesVideoUploadHomeScreenFragment.ContentGuidelines) C46463b.m146339c(C39167aw.f151880a, true).fromJson(reader, customScalarAdapters);
                    break;
                default:
                    if (navigationBar == null) {
                        C46471f.m146418a(reader, "navigationBar");
                        throw new KotlinNothingValueException();
                    }
                    if (productImage == null) {
                        C46471f.m146418a(reader, "productImage");
                        throw new KotlinNothingValueException();
                    }
                    if (heading == null) {
                        C46471f.m146418a(reader, "heading");
                        throw new KotlinNothingValueException();
                    }
                    if (listFromJson == null) {
                        C46471f.m146418a(reader, "description");
                        throw new KotlinNothingValueException();
                    }
                    if (videoRequirementsButton == null) {
                        C46471f.m146418a(reader, "videoRequirementsButton");
                        throw new KotlinNothingValueException();
                    }
                    if (videoRequirementsDialog == null) {
                        C46471f.m146418a(reader, "videoRequirementsDialog");
                        throw new KotlinNothingValueException();
                    }
                    if (selectVideoButton == null) {
                        C46471f.m146418a(reader, "selectVideoButton");
                        throw new KotlinNothingValueException();
                    }
                    if (permissionDeniedDialog == null) {
                        C46471f.m146418a(reader, "permissionDeniedDialog");
                        throw new KotlinNothingValueException();
                    }
                    if (listFromJson2 == null) {
                        C46471f.m146418a(reader, "fileValidations");
                        throw new KotlinNothingValueException();
                    }
                    if (multiValidationFailureError == null) {
                        C46471f.m146418a(reader, "multiValidationFailureError");
                        throw new KotlinNothingValueException();
                    }
                    if (contentGuidelines != null) {
                        return new AffiliatesVideoUploadHomeScreenFragment(navigationBar, productImage, heading, listFromJson, videoRequirementsButton, videoRequirementsDialog, selectVideoButton, permissionDeniedDialog, listFromJson2, multiValidationFailureError, contentGuidelines);
                    }
                    C46471f.m146418a(reader, "contentGuidelines");
                    throw new KotlinNothingValueException();
            }
        }
    }

    @Override // ma.InterfaceC46460a
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public void toJson(@NotNull InterfaceC62145g writer, @NotNull C46466c0 customScalarAdapters, @NotNull AffiliatesVideoUploadHomeScreenFragment value) throws IOException {
        Intrinsics.checkNotNullParameter(writer, "writer");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        Intrinsics.checkNotNullParameter(value, "value");
        writer.mo193593r0("navigationBar");
        C46463b.m146339c(C39350fw.f152619a, true).toJson(writer, customScalarAdapters, value.getNavigationBar());
        writer.mo193593r0("productImage");
        C46463b.m146339c(C39424hw.f152957a, true).toJson(writer, customScalarAdapters, value.getProductImage());
        writer.mo193593r0("heading");
        C46463b.m146339c(C39276dw.f152344a, true).toJson(writer, customScalarAdapters, value.getHeading());
        writer.mo193593r0("description");
        C46463b.m146337a(C46463b.m146339c(C39204bw.f152014a, true)).toJson(writer, customScalarAdapters, value.m120212b());
        writer.mo193593r0("videoRequirementsButton");
        C46463b.m146339c(C39496jw.f153311a, true).toJson(writer, customScalarAdapters, value.getVideoRequirementsButton());
        writer.mo193593r0("videoRequirementsDialog");
        C46463b.m146339c(C39533kw.f153437a, true).toJson(writer, customScalarAdapters, value.getVideoRequirementsDialog());
        writer.mo193593r0("selectVideoButton");
        C46463b.m146339c(C39459iw.f153128a, true).toJson(writer, customScalarAdapters, value.getSelectVideoButton());
        writer.mo193593r0("permissionDeniedDialog");
        C46463b.m146339c(C39387gw.f152791a, true).toJson(writer, customScalarAdapters, value.getPermissionDeniedDialog());
        writer.mo193593r0("fileValidations");
        C46463b.m146337a(C46463b.m146339c(C39240cw.f152173a, true)).toJson(writer, customScalarAdapters, value.m120213c());
        writer.mo193593r0("multiValidationFailureError");
        C46463b.m146339c(C39313ew.f152470a, true).toJson(writer, customScalarAdapters, value.getMultiValidationFailureError());
        writer.mo193593r0("contentGuidelines");
        C46463b.m146339c(C39167aw.f151880a, true).toJson(writer, customScalarAdapters, value.getContentGuidelines());
    }
}
