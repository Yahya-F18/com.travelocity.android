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
import p378kc.AffiliatesDownloadImagesGalleryForm;
import qa.InterfaceC62144f;
import qa.InterfaceC62145g;

/* compiled from: AffiliatesDownloadImagesGalleryFormImpl_ResponseAdapter.kt */
@Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0005\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001f\u0010\t\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\nJ'\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u001d\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00120\u00118\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0017"}, m122960d2 = {"Lkc/db;", "Lma/a;", "Lkc/cb;", "<init>", "()V", "Lqa/f;", "reader", "Lma/c0;", "customScalarAdapters", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lqa/f;Lma/c0;)Lkc/cb;", "Lqa/g;", "writer", "value", "", "b", "(Lqa/g;Lma/c0;Lkc/cb;)V", "", "", "Ljava/util/List;", "getRESPONSE_NAMES", "()Ljava/util/List;", "RESPONSE_NAMES", "affiliate_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: kc.db */
/* loaded from: classes12.dex */
public final class C39256db implements InterfaceC46460a<AffiliatesDownloadImagesGalleryForm> {

    /* renamed from: a */
    @NotNull
    public static final C39256db f152265a = new C39256db();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<String> RESPONSE_NAMES = C41063f.m123530q("backButton", "title", "description", "images", "pagination", "permissionRequiredErrorBanner");

    /* renamed from: c */
    public static final int f152267c = 8;

    @Override // ma.InterfaceC46460a
    @NotNull
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public AffiliatesDownloadImagesGalleryForm fromJson(@NotNull InterfaceC62144f reader, @NotNull C46466c0 customScalarAdapters) throws IOException {
        Intrinsics.checkNotNullParameter(reader, "reader");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        AffiliatesDownloadImagesGalleryForm.BackButton backButton = null;
        String strFromJson = null;
        AffiliatesDownloadImagesGalleryForm.Description description = null;
        List listFromJson = null;
        AffiliatesDownloadImagesGalleryForm.Pagination pagination = null;
        AffiliatesDownloadImagesGalleryForm.PermissionRequiredErrorBanner permissionRequiredErrorBanner = null;
        while (true) {
            int iSelectName = reader.selectName(RESPONSE_NAMES);
            if (iSelectName == 0) {
                backButton = (AffiliatesDownloadImagesGalleryForm.BackButton) C46463b.m146339c(C39292eb.f152401a, true).fromJson(reader, customScalarAdapters);
            } else if (iSelectName == 1) {
                strFromJson = C46463b.f186407a.fromJson(reader, customScalarAdapters);
            } else if (iSelectName == 2) {
                description = (AffiliatesDownloadImagesGalleryForm.Description) C46463b.m146339c(C39329fb.f152535a, true).fromJson(reader, customScalarAdapters);
            } else if (iSelectName == 3) {
                listFromJson = C46463b.m146337a(C46463b.m146339c(C39366gb.f152674a, true)).fromJson(reader, customScalarAdapters);
            } else if (iSelectName == 4) {
                pagination = (AffiliatesDownloadImagesGalleryForm.Pagination) C46463b.m146338b(C46463b.m146339c(C39403hb.f152874a, true)).fromJson(reader, customScalarAdapters);
            } else {
                if (iSelectName != 5) {
                    break;
                }
                permissionRequiredErrorBanner = (AffiliatesDownloadImagesGalleryForm.PermissionRequiredErrorBanner) C46463b.m146338b(C46463b.m146339c(C39440ib.f153026a, true)).fromJson(reader, customScalarAdapters);
            }
        }
        if (backButton == null) {
            C46471f.m146418a(reader, "backButton");
            throw new KotlinNothingValueException();
        }
        if (strFromJson == null) {
            C46471f.m146418a(reader, "title");
            throw new KotlinNothingValueException();
        }
        if (description == null) {
            C46471f.m146418a(reader, "description");
            throw new KotlinNothingValueException();
        }
        if (listFromJson != null) {
            return new AffiliatesDownloadImagesGalleryForm(backButton, strFromJson, description, listFromJson, pagination, permissionRequiredErrorBanner);
        }
        C46471f.m146418a(reader, "images");
        throw new KotlinNothingValueException();
    }

    @Override // ma.InterfaceC46460a
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public void toJson(@NotNull InterfaceC62145g writer, @NotNull C46466c0 customScalarAdapters, @NotNull AffiliatesDownloadImagesGalleryForm value) throws IOException {
        Intrinsics.checkNotNullParameter(writer, "writer");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        Intrinsics.checkNotNullParameter(value, "value");
        writer.mo193593r0("backButton");
        C46463b.m146339c(C39292eb.f152401a, true).toJson(writer, customScalarAdapters, value.getBackButton());
        writer.mo193593r0("title");
        C46463b.f186407a.toJson(writer, customScalarAdapters, value.getTitle());
        writer.mo193593r0("description");
        C46463b.m146339c(C39329fb.f152535a, true).toJson(writer, customScalarAdapters, value.getDescription());
        writer.mo193593r0("images");
        C46463b.m146337a(C46463b.m146339c(C39366gb.f152674a, true)).toJson(writer, customScalarAdapters, value.m117196c());
        writer.mo193593r0("pagination");
        C46463b.m146338b(C46463b.m146339c(C39403hb.f152874a, true)).toJson(writer, customScalarAdapters, value.getPagination());
        writer.mo193593r0("permissionRequiredErrorBanner");
        C46463b.m146338b(C46463b.m146339c(C39440ib.f153026a, true)).toJson(writer, customScalarAdapters, value.getPermissionRequiredErrorBanner());
    }
}
