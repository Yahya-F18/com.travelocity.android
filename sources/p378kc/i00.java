package p378kc;

import com.expedia.hotels.constants.HotelBatchingConstantsKt;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.DialogElement;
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
import p378kc.LodgingLinkSheetContentFragment;
import qa.InterfaceC62144f;
import qa.InterfaceC62145g;

/* compiled from: LodgingLinkSheetContentFragmentImpl_ResponseAdapter.kt */
@Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0005\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001f\u0010\t\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\nJ'\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u001d\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00120\u00118\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0017"}, m122960d2 = {"Lkc/i00;", "Lma/a;", "Lkc/zz;", "<init>", "()V", "Lqa/f;", "reader", "Lma/c0;", "customScalarAdapters", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lqa/f;Lma/c0;)Lkc/zz;", "Lqa/g;", "writer", "value", "", "b", "(Lqa/g;Lma/c0;Lkc/zz;)V", "", "", "Ljava/util/List;", "getRESPONSE_NAMES", "()Ljava/util/List;", "RESPONSE_NAMES", "affiliate_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes12.dex */
public final class i00 implements InterfaceC46460a<LodgingLinkSheetContentFragment> {

    /* renamed from: a */
    @NotNull
    public static final i00 f152975a = new i00();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<String> RESPONSE_NAMES = C41063f.m123530q(DialogElement.JSON_PROPERTY_CLOSE_ACTION, "statsLink", HotelBatchingConstantsKt.LODGING_INFO, "switch", "descriptiveLinkForm", "createTagForm", "statusMessage", "downloadImages", "downloadImagesGalleryForm", "shareToBlog", "onloadAction", "impressionAnalytics", "customLinkForm");

    /* renamed from: c */
    public static final int f152977c = 8;

    @Override // ma.InterfaceC46460a
    @NotNull
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public LodgingLinkSheetContentFragment fromJson(@NotNull InterfaceC62144f reader, @NotNull C46466c0 customScalarAdapters) {
        Intrinsics.checkNotNullParameter(reader, "reader");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        LodgingLinkSheetContentFragment.CloseAction closeAction = null;
        LodgingLinkSheetContentFragment.StatsLink statsLink = null;
        LodgingLinkSheetContentFragment.LodgingInfo lodgingInfo = null;
        LodgingLinkSheetContentFragment.Switch r74 = null;
        LodgingLinkSheetContentFragment.DescriptiveLinkForm descriptiveLinkForm = null;
        LodgingLinkSheetContentFragment.CreateTagForm createTagForm = null;
        LodgingLinkSheetContentFragment.StatusMessage statusMessage = null;
        LodgingLinkSheetContentFragment.DownloadImages downloadImages = null;
        LodgingLinkSheetContentFragment.DownloadImagesGalleryForm downloadImagesGalleryForm = null;
        LodgingLinkSheetContentFragment.ShareToBlog shareToBlog = null;
        LodgingLinkSheetContentFragment.OnloadAction onloadAction = null;
        List listFromJson = null;
        LodgingLinkSheetContentFragment.CustomLinkForm customLinkForm = null;
        while (true) {
            switch (reader.selectName(RESPONSE_NAMES)) {
                case 0:
                    closeAction = (LodgingLinkSheetContentFragment.CloseAction) C46463b.m146339c(a00.f151764a, true).fromJson(reader, customScalarAdapters);
                    break;
                case 1:
                    statsLink = (LodgingLinkSheetContentFragment.StatsLink) C46463b.m146338b(C46463b.m146339c(l00.f153462a, true)).fromJson(reader, customScalarAdapters);
                    break;
                case 2:
                    lodgingInfo = (LodgingLinkSheetContentFragment.LodgingInfo) C46463b.m146339c(h00.f152841a, true).fromJson(reader, customScalarAdapters);
                    break;
                case 3:
                    r74 = (LodgingLinkSheetContentFragment.Switch) C46463b.m146338b(C46463b.m146339c(n00.f153793a, true)).fromJson(reader, customScalarAdapters);
                    break;
                case 4:
                    descriptiveLinkForm = (LodgingLinkSheetContentFragment.DescriptiveLinkForm) C46463b.m146339c(d00.f152195a, true).fromJson(reader, customScalarAdapters);
                    break;
                case 5:
                    createTagForm = (LodgingLinkSheetContentFragment.CreateTagForm) C46463b.m146338b(C46463b.m146339c(b00.f151898a, true)).fromJson(reader, customScalarAdapters);
                    break;
                case 6:
                    statusMessage = (LodgingLinkSheetContentFragment.StatusMessage) C46463b.m146339c(m00.f153616a, true).fromJson(reader, customScalarAdapters);
                    break;
                case 7:
                    downloadImages = (LodgingLinkSheetContentFragment.DownloadImages) C46463b.m146338b(C46463b.m146339c(e00.f152362a, true)).fromJson(reader, customScalarAdapters);
                    break;
                case 8:
                    downloadImagesGalleryForm = (LodgingLinkSheetContentFragment.DownloadImagesGalleryForm) C46463b.m146338b(C46463b.m146339c(f00.f152492a, true)).fromJson(reader, customScalarAdapters);
                    break;
                case 9:
                    shareToBlog = (LodgingLinkSheetContentFragment.ShareToBlog) C46463b.m146339c(k00.f153329a, true).fromJson(reader, customScalarAdapters);
                    break;
                case 10:
                    onloadAction = (LodgingLinkSheetContentFragment.OnloadAction) C46463b.m146339c(j00.f153185a, true).fromJson(reader, customScalarAdapters);
                    break;
                case 11:
                    listFromJson = C46463b.m146337a(C46463b.m146339c(g00.f152638a, true)).fromJson(reader, customScalarAdapters);
                    break;
                case 12:
                    customLinkForm = (LodgingLinkSheetContentFragment.CustomLinkForm) C46463b.m146338b(C46463b.m146339c(c00.f152044a, true)).fromJson(reader, customScalarAdapters);
                    break;
                default:
                    if (closeAction == null) {
                        C46471f.m146418a(reader, DialogElement.JSON_PROPERTY_CLOSE_ACTION);
                        throw new KotlinNothingValueException();
                    }
                    if (lodgingInfo == null) {
                        C46471f.m146418a(reader, HotelBatchingConstantsKt.LODGING_INFO);
                        throw new KotlinNothingValueException();
                    }
                    if (descriptiveLinkForm == null) {
                        C46471f.m146418a(reader, "descriptiveLinkForm");
                        throw new KotlinNothingValueException();
                    }
                    if (statusMessage == null) {
                        C46471f.m146418a(reader, "statusMessage");
                        throw new KotlinNothingValueException();
                    }
                    if (shareToBlog == null) {
                        C46471f.m146418a(reader, "shareToBlog");
                        throw new KotlinNothingValueException();
                    }
                    if (onloadAction == null) {
                        C46471f.m146418a(reader, "onloadAction");
                        throw new KotlinNothingValueException();
                    }
                    if (listFromJson != null) {
                        return new LodgingLinkSheetContentFragment(closeAction, statsLink, lodgingInfo, r74, descriptiveLinkForm, createTagForm, statusMessage, downloadImages, downloadImagesGalleryForm, shareToBlog, onloadAction, listFromJson, customLinkForm);
                    }
                    C46471f.m146418a(reader, "impressionAnalytics");
                    throw new KotlinNothingValueException();
            }
        }
    }

    @Override // ma.InterfaceC46460a
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public void toJson(@NotNull InterfaceC62145g writer, @NotNull C46466c0 customScalarAdapters, @NotNull LodgingLinkSheetContentFragment value) throws IOException {
        Intrinsics.checkNotNullParameter(writer, "writer");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        Intrinsics.checkNotNullParameter(value, "value");
        writer.mo193593r0(DialogElement.JSON_PROPERTY_CLOSE_ACTION);
        C46463b.m146339c(a00.f151764a, true).toJson(writer, customScalarAdapters, value.getCloseAction());
        writer.mo193593r0("statsLink");
        C46463b.m146338b(C46463b.m146339c(l00.f153462a, true)).toJson(writer, customScalarAdapters, value.getStatsLink());
        writer.mo193593r0(HotelBatchingConstantsKt.LODGING_INFO);
        C46463b.m146339c(h00.f152841a, true).toJson(writer, customScalarAdapters, value.getLodgingInfo());
        writer.mo193593r0("switch");
        C46463b.m146338b(C46463b.m146339c(n00.f153793a, true)).toJson(writer, customScalarAdapters, value.getSwitch());
        writer.mo193593r0("descriptiveLinkForm");
        C46463b.m146339c(d00.f152195a, true).toJson(writer, customScalarAdapters, value.getDescriptiveLinkForm());
        writer.mo193593r0("createTagForm");
        C46463b.m146338b(C46463b.m146339c(b00.f151898a, true)).toJson(writer, customScalarAdapters, value.getCreateTagForm());
        writer.mo193593r0("statusMessage");
        C46463b.m146339c(m00.f153616a, true).toJson(writer, customScalarAdapters, value.getStatusMessage());
        writer.mo193593r0("downloadImages");
        C46463b.m146338b(C46463b.m146339c(e00.f152362a, true)).toJson(writer, customScalarAdapters, value.getDownloadImages());
        writer.mo193593r0("downloadImagesGalleryForm");
        C46463b.m146338b(C46463b.m146339c(f00.f152492a, true)).toJson(writer, customScalarAdapters, value.getDownloadImagesGalleryForm());
        writer.mo193593r0("shareToBlog");
        C46463b.m146339c(k00.f153329a, true).toJson(writer, customScalarAdapters, value.getShareToBlog());
        writer.mo193593r0("onloadAction");
        C46463b.m146339c(j00.f153185a, true).toJson(writer, customScalarAdapters, value.getOnloadAction());
        writer.mo193593r0("impressionAnalytics");
        C46463b.m146337a(C46463b.m146339c(g00.f152638a, true)).toJson(writer, customScalarAdapters, value.m120381g());
        writer.mo193593r0("customLinkForm");
        C46463b.m146338b(C46463b.m146339c(c00.f152044a, true)).toJson(writer, customScalarAdapters, value.getCustomLinkForm());
    }
}
