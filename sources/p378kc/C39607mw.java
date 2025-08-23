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
import p378kc.AffiliatesVideoUploadSuccessResponseFragment;
import qa.InterfaceC62144f;
import qa.InterfaceC62145g;

/* compiled from: AffiliatesVideoUploadSuccessResponseFragmentImpl_ResponseAdapter.kt */
@Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0005\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001f\u0010\t\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\nJ'\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u001d\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00120\u00118\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0017"}, m122960d2 = {"Lkc/mw;", "Lma/a;", "Lkc/lw;", "<init>", "()V", "Lqa/f;", "reader", "Lma/c0;", "customScalarAdapters", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lqa/f;Lma/c0;)Lkc/lw;", "Lqa/g;", "writer", "value", "", "b", "(Lqa/g;Lma/c0;Lkc/lw;)V", "", "", "Ljava/util/List;", "getRESPONSE_NAMES", "()Ljava/util/List;", "RESPONSE_NAMES", "affiliate_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: kc.mw */
/* loaded from: classes12.dex */
public final class C39607mw implements InterfaceC46460a<AffiliatesVideoUploadSuccessResponseFragment> {

    /* renamed from: a */
    @NotNull
    public static final C39607mw f153775a = new C39607mw();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<String> RESPONSE_NAMES = C41063f.m123530q("homeScreen", "submitVideoScreen", "uploadingScreen", "impressionAnalytics", "thumbnailWarningText", "thumbnailPlaceHolderImage");

    /* renamed from: c */
    public static final int f153777c = 8;

    @Override // ma.InterfaceC46460a
    @NotNull
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public AffiliatesVideoUploadSuccessResponseFragment fromJson(@NotNull InterfaceC62144f reader, @NotNull C46466c0 customScalarAdapters) throws IOException {
        Intrinsics.checkNotNullParameter(reader, "reader");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        AffiliatesVideoUploadSuccessResponseFragment.HomeScreen homeScreen = null;
        AffiliatesVideoUploadSuccessResponseFragment.SubmitVideoScreen submitVideoScreen = null;
        AffiliatesVideoUploadSuccessResponseFragment.UploadingScreen uploadingScreen = null;
        List listFromJson = null;
        String strFromJson = null;
        AffiliatesVideoUploadSuccessResponseFragment.ThumbnailPlaceHolderImage thumbnailPlaceHolderImage = null;
        while (true) {
            int iSelectName = reader.selectName(RESPONSE_NAMES);
            if (iSelectName == 0) {
                homeScreen = (AffiliatesVideoUploadSuccessResponseFragment.HomeScreen) C46463b.m146339c(C39644nw.f153928a, true).fromJson(reader, customScalarAdapters);
            } else if (iSelectName == 1) {
                submitVideoScreen = (AffiliatesVideoUploadSuccessResponseFragment.SubmitVideoScreen) C46463b.m146339c(C39718pw.f154242a, true).fromJson(reader, customScalarAdapters);
            } else if (iSelectName == 2) {
                uploadingScreen = (AffiliatesVideoUploadSuccessResponseFragment.UploadingScreen) C46463b.m146339c(C39792rw.f154570a, true).fromJson(reader, customScalarAdapters);
            } else if (iSelectName == 3) {
                listFromJson = C46463b.m146337a(C46463b.m146339c(C39681ow.f154096a, true)).fromJson(reader, customScalarAdapters);
            } else if (iSelectName == 4) {
                strFromJson = C46463b.f186407a.fromJson(reader, customScalarAdapters);
            } else {
                if (iSelectName != 5) {
                    break;
                }
                thumbnailPlaceHolderImage = (AffiliatesVideoUploadSuccessResponseFragment.ThumbnailPlaceHolderImage) C46463b.m146339c(C39755qw.f154412a, true).fromJson(reader, customScalarAdapters);
            }
        }
        if (homeScreen == null) {
            C46471f.m146418a(reader, "homeScreen");
            throw new KotlinNothingValueException();
        }
        if (submitVideoScreen == null) {
            C46471f.m146418a(reader, "submitVideoScreen");
            throw new KotlinNothingValueException();
        }
        if (uploadingScreen == null) {
            C46471f.m146418a(reader, "uploadingScreen");
            throw new KotlinNothingValueException();
        }
        if (listFromJson == null) {
            C46471f.m146418a(reader, "impressionAnalytics");
            throw new KotlinNothingValueException();
        }
        if (strFromJson == null) {
            C46471f.m146418a(reader, "thumbnailWarningText");
            throw new KotlinNothingValueException();
        }
        if (thumbnailPlaceHolderImage != null) {
            return new AffiliatesVideoUploadSuccessResponseFragment(homeScreen, submitVideoScreen, uploadingScreen, listFromJson, strFromJson, thumbnailPlaceHolderImage);
        }
        C46471f.m146418a(reader, "thumbnailPlaceHolderImage");
        throw new KotlinNothingValueException();
    }

    @Override // ma.InterfaceC46460a
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public void toJson(@NotNull InterfaceC62145g writer, @NotNull C46466c0 customScalarAdapters, @NotNull AffiliatesVideoUploadSuccessResponseFragment value) throws IOException {
        Intrinsics.checkNotNullParameter(writer, "writer");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        Intrinsics.checkNotNullParameter(value, "value");
        writer.mo193593r0("homeScreen");
        C46463b.m146339c(C39644nw.f153928a, true).toJson(writer, customScalarAdapters, value.getHomeScreen());
        writer.mo193593r0("submitVideoScreen");
        C46463b.m146339c(C39718pw.f154242a, true).toJson(writer, customScalarAdapters, value.getSubmitVideoScreen());
        writer.mo193593r0("uploadingScreen");
        C46463b.m146339c(C39792rw.f154570a, true).toJson(writer, customScalarAdapters, value.getUploadingScreen());
        writer.mo193593r0("impressionAnalytics");
        C46463b.m146337a(C46463b.m146339c(C39681ow.f154096a, true)).toJson(writer, customScalarAdapters, value.m118401b());
        writer.mo193593r0("thumbnailWarningText");
        C46463b.f186407a.toJson(writer, customScalarAdapters, value.getThumbnailWarningText());
        writer.mo193593r0("thumbnailPlaceHolderImage");
        C46463b.m146339c(C39755qw.f154412a, true).toJson(writer, customScalarAdapters, value.getThumbnailPlaceHolderImage());
    }
}
