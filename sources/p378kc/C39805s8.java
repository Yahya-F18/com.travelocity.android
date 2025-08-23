package p378kc;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.PillElement;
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
import p378kc.AffiliatesCreateCustomLinkSuccessResponse;
import qa.InterfaceC62144f;
import qa.InterfaceC62145g;

/* compiled from: AffiliatesCreateCustomLinkSuccessResponseImpl_ResponseAdapter.kt */
@Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0005\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001f\u0010\t\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\nJ'\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u001d\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00120\u00118\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0017"}, m122960d2 = {"Lkc/s8;", "Lma/a;", "Lkc/r8;", "<init>", "()V", "Lqa/f;", "reader", "Lma/c0;", "customScalarAdapters", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lqa/f;Lma/c0;)Lkc/r8;", "Lqa/g;", "writer", "value", "", "b", "(Lqa/g;Lma/c0;Lkc/r8;)V", "", "", "Ljava/util/List;", "getRESPONSE_NAMES", "()Ljava/util/List;", "RESPONSE_NAMES", "affiliate_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: kc.s8 */
/* loaded from: classes12.dex */
public final class C39805s8 implements InterfaceC46460a<AffiliatesCreateCustomLinkSuccessResponse> {

    /* renamed from: a */
    @NotNull
    public static final C39805s8 f154637a = new C39805s8();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<String> RESPONSE_NAMES = C41063f.m123530q(PillElement.JSON_PROPERTY_LABEL, "url", "urlDescription", "copyButton", "shareButton", "onloadAction", "statusMessage", "impressionAnalytics");

    /* renamed from: c */
    public static final int f154639c = 8;

    @Override // ma.InterfaceC46460a
    @NotNull
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public AffiliatesCreateCustomLinkSuccessResponse fromJson(@NotNull InterfaceC62144f reader, @NotNull C46466c0 customScalarAdapters) throws IOException {
        Intrinsics.checkNotNullParameter(reader, "reader");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        String strFromJson = null;
        String strFromJson2 = null;
        String strFromJson3 = null;
        AffiliatesCreateCustomLinkSuccessResponse.CopyButton copyButton = null;
        AffiliatesCreateCustomLinkSuccessResponse.ShareButton shareButton = null;
        AffiliatesCreateCustomLinkSuccessResponse.OnloadAction onloadAction = null;
        AffiliatesCreateCustomLinkSuccessResponse.StatusMessage statusMessage = null;
        List listFromJson = null;
        while (true) {
            switch (reader.selectName(RESPONSE_NAMES)) {
                case 0:
                    strFromJson = C46463b.f186407a.fromJson(reader, customScalarAdapters);
                    break;
                case 1:
                    strFromJson2 = C46463b.f186407a.fromJson(reader, customScalarAdapters);
                    break;
                case 2:
                    strFromJson3 = C46463b.f186415i.fromJson(reader, customScalarAdapters);
                    break;
                case 3:
                    copyButton = (AffiliatesCreateCustomLinkSuccessResponse.CopyButton) C46463b.m146339c(C39842t8.f154802a, true).fromJson(reader, customScalarAdapters);
                    break;
                case 4:
                    shareButton = (AffiliatesCreateCustomLinkSuccessResponse.ShareButton) C46463b.m146339c(C39953w8.f155248a, true).fromJson(reader, customScalarAdapters);
                    break;
                case 5:
                    onloadAction = (AffiliatesCreateCustomLinkSuccessResponse.OnloadAction) C46463b.m146339c(C39916v8.f155059a, true).fromJson(reader, customScalarAdapters);
                    break;
                case 6:
                    statusMessage = (AffiliatesCreateCustomLinkSuccessResponse.StatusMessage) C46463b.m146339c(C39990x8.f155494a, true).fromJson(reader, customScalarAdapters);
                    break;
                case 7:
                    listFromJson = C46463b.m146337a(C46463b.m146339c(C39879u8.f154941a, true)).fromJson(reader, customScalarAdapters);
                    break;
                default:
                    if (strFromJson == null) {
                        C46471f.m146418a(reader, PillElement.JSON_PROPERTY_LABEL);
                        throw new KotlinNothingValueException();
                    }
                    if (strFromJson2 == null) {
                        C46471f.m146418a(reader, "url");
                        throw new KotlinNothingValueException();
                    }
                    if (copyButton == null) {
                        C46471f.m146418a(reader, "copyButton");
                        throw new KotlinNothingValueException();
                    }
                    if (shareButton == null) {
                        C46471f.m146418a(reader, "shareButton");
                        throw new KotlinNothingValueException();
                    }
                    if (onloadAction == null) {
                        C46471f.m146418a(reader, "onloadAction");
                        throw new KotlinNothingValueException();
                    }
                    if (statusMessage == null) {
                        C46471f.m146418a(reader, "statusMessage");
                        throw new KotlinNothingValueException();
                    }
                    if (listFromJson != null) {
                        return new AffiliatesCreateCustomLinkSuccessResponse(strFromJson, strFromJson2, strFromJson3, copyButton, shareButton, onloadAction, statusMessage, listFromJson);
                    }
                    C46471f.m146418a(reader, "impressionAnalytics");
                    throw new KotlinNothingValueException();
            }
        }
    }

    @Override // ma.InterfaceC46460a
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public void toJson(@NotNull InterfaceC62145g writer, @NotNull C46466c0 customScalarAdapters, @NotNull AffiliatesCreateCustomLinkSuccessResponse value) throws IOException {
        Intrinsics.checkNotNullParameter(writer, "writer");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        Intrinsics.checkNotNullParameter(value, "value");
        writer.mo193593r0(PillElement.JSON_PROPERTY_LABEL);
        InterfaceC46460a<String> interfaceC46460a = C46463b.f186407a;
        interfaceC46460a.toJson(writer, customScalarAdapters, value.getLabel());
        writer.mo193593r0("url");
        interfaceC46460a.toJson(writer, customScalarAdapters, value.getUrl());
        writer.mo193593r0("urlDescription");
        C46463b.f186415i.toJson(writer, customScalarAdapters, value.getUrlDescription());
        writer.mo193593r0("copyButton");
        C46463b.m146339c(C39842t8.f154802a, true).toJson(writer, customScalarAdapters, value.getCopyButton());
        writer.mo193593r0("shareButton");
        C46463b.m146339c(C39953w8.f155248a, true).toJson(writer, customScalarAdapters, value.getShareButton());
        writer.mo193593r0("onloadAction");
        C46463b.m146339c(C39916v8.f155059a, true).toJson(writer, customScalarAdapters, value.getOnloadAction());
        writer.mo193593r0("statusMessage");
        C46463b.m146339c(C39990x8.f155494a, true).toJson(writer, customScalarAdapters, value.getStatusMessage());
        writer.mo193593r0("impressionAnalytics");
        C46463b.m146337a(C46463b.m146339c(C39879u8.f154941a, true)).toJson(writer, customScalarAdapters, value.m119110b());
    }
}
