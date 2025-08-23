package re;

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
import qa.InterfaceC62144f;
import qa.InterfaceC62145g;

/* compiled from: AttachmentLocalizationFragmentImpl_ResponseAdapter.kt */
@Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0005\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001f\u0010\t\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\nJ'\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u001d\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00120\u00118\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0017"}, m122960d2 = {"Lre/q;", "Lma/a;", "Lre/p;", "<init>", "()V", "Lqa/f;", "reader", "Lma/c0;", "customScalarAdapters", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lqa/f;Lma/c0;)Lre/p;", "Lqa/g;", "writer", "value", "", "b", "(Lqa/g;Lma/c0;Lre/p;)V", "", "", "Ljava/util/List;", "getRESPONSE_NAMES", "()Ljava/util/List;", "RESPONSE_NAMES", "virtual-agent_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: re.q */
/* loaded from: classes13.dex */
public final class C64848q implements InterfaceC46460a<AttachmentLocalizationFragment> {

    /* renamed from: a */
    @NotNull
    public static final C64848q f259327a = new C64848q();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<String> RESPONSE_NAMES = C41063f.m123530q("outboundAttachmentAccessibilityLabelTemplate", "downloadProcessing", "downloadSuccess", "downloadError", "uploadProcessing", "uploadSuccess", "uploadError", "uploadFileSizeError", "uploadChooseAction", "uploadFileCountError", "uploadFileCountErrorDismiss", "uploadOptionsFiles", "uploadOptionsPhotos");

    /* renamed from: c */
    public static final int f259329c = 8;

    @Override // ma.InterfaceC46460a
    @NotNull
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public AttachmentLocalizationFragment fromJson(@NotNull InterfaceC62144f reader, @NotNull C46466c0 customScalarAdapters) throws IOException {
        Intrinsics.checkNotNullParameter(reader, "reader");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        String strFromJson = null;
        String strFromJson2 = null;
        String strFromJson3 = null;
        String strFromJson4 = null;
        String strFromJson5 = null;
        String strFromJson6 = null;
        String strFromJson7 = null;
        String strFromJson8 = null;
        String strFromJson9 = null;
        String strFromJson10 = null;
        String strFromJson11 = null;
        String strFromJson12 = null;
        String strFromJson13 = null;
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
                    strFromJson5 = C46463b.f186407a.fromJson(reader, customScalarAdapters);
                    break;
                case 5:
                    strFromJson6 = C46463b.f186407a.fromJson(reader, customScalarAdapters);
                    break;
                case 6:
                    strFromJson7 = C46463b.f186407a.fromJson(reader, customScalarAdapters);
                    break;
                case 7:
                    strFromJson8 = C46463b.f186407a.fromJson(reader, customScalarAdapters);
                    break;
                case 8:
                    strFromJson9 = C46463b.f186407a.fromJson(reader, customScalarAdapters);
                    break;
                case 9:
                    strFromJson10 = C46463b.f186407a.fromJson(reader, customScalarAdapters);
                    break;
                case 10:
                    strFromJson11 = C46463b.f186407a.fromJson(reader, customScalarAdapters);
                    break;
                case 11:
                    strFromJson12 = C46463b.f186407a.fromJson(reader, customScalarAdapters);
                    break;
                case 12:
                    strFromJson13 = C46463b.f186407a.fromJson(reader, customScalarAdapters);
                    break;
                default:
                    if (strFromJson == null) {
                        C46471f.m146418a(reader, "outboundAttachmentAccessibilityLabelTemplate");
                        throw new KotlinNothingValueException();
                    }
                    if (strFromJson2 == null) {
                        C46471f.m146418a(reader, "downloadProcessing");
                        throw new KotlinNothingValueException();
                    }
                    if (strFromJson3 == null) {
                        C46471f.m146418a(reader, "downloadSuccess");
                        throw new KotlinNothingValueException();
                    }
                    if (strFromJson4 == null) {
                        C46471f.m146418a(reader, "downloadError");
                        throw new KotlinNothingValueException();
                    }
                    if (strFromJson5 == null) {
                        C46471f.m146418a(reader, "uploadProcessing");
                        throw new KotlinNothingValueException();
                    }
                    if (strFromJson6 == null) {
                        C46471f.m146418a(reader, "uploadSuccess");
                        throw new KotlinNothingValueException();
                    }
                    if (strFromJson7 == null) {
                        C46471f.m146418a(reader, "uploadError");
                        throw new KotlinNothingValueException();
                    }
                    if (strFromJson8 == null) {
                        C46471f.m146418a(reader, "uploadFileSizeError");
                        throw new KotlinNothingValueException();
                    }
                    if (strFromJson9 == null) {
                        C46471f.m146418a(reader, "uploadChooseAction");
                        throw new KotlinNothingValueException();
                    }
                    if (strFromJson10 == null) {
                        C46471f.m146418a(reader, "uploadFileCountError");
                        throw new KotlinNothingValueException();
                    }
                    if (strFromJson11 == null) {
                        C46471f.m146418a(reader, "uploadFileCountErrorDismiss");
                        throw new KotlinNothingValueException();
                    }
                    if (strFromJson12 == null) {
                        C46471f.m146418a(reader, "uploadOptionsFiles");
                        throw new KotlinNothingValueException();
                    }
                    if (strFromJson13 != null) {
                        return new AttachmentLocalizationFragment(strFromJson, strFromJson2, strFromJson3, strFromJson4, strFromJson5, strFromJson6, strFromJson7, strFromJson8, strFromJson9, strFromJson10, strFromJson11, strFromJson12, strFromJson13);
                    }
                    C46471f.m146418a(reader, "uploadOptionsPhotos");
                    throw new KotlinNothingValueException();
            }
        }
    }

    @Override // ma.InterfaceC46460a
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public void toJson(@NotNull InterfaceC62145g writer, @NotNull C46466c0 customScalarAdapters, @NotNull AttachmentLocalizationFragment value) throws IOException {
        Intrinsics.checkNotNullParameter(writer, "writer");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        Intrinsics.checkNotNullParameter(value, "value");
        writer.mo193593r0("outboundAttachmentAccessibilityLabelTemplate");
        InterfaceC46460a<String> interfaceC46460a = C46463b.f186407a;
        interfaceC46460a.toJson(writer, customScalarAdapters, value.getOutboundAttachmentAccessibilityLabelTemplate());
        writer.mo193593r0("downloadProcessing");
        interfaceC46460a.toJson(writer, customScalarAdapters, value.getDownloadProcessing());
        writer.mo193593r0("downloadSuccess");
        interfaceC46460a.toJson(writer, customScalarAdapters, value.getDownloadSuccess());
        writer.mo193593r0("downloadError");
        interfaceC46460a.toJson(writer, customScalarAdapters, value.getDownloadError());
        writer.mo193593r0("uploadProcessing");
        interfaceC46460a.toJson(writer, customScalarAdapters, value.getUploadProcessing());
        writer.mo193593r0("uploadSuccess");
        interfaceC46460a.toJson(writer, customScalarAdapters, value.getUploadSuccess());
        writer.mo193593r0("uploadError");
        interfaceC46460a.toJson(writer, customScalarAdapters, value.getUploadError());
        writer.mo193593r0("uploadFileSizeError");
        interfaceC46460a.toJson(writer, customScalarAdapters, value.getUploadFileSizeError());
        writer.mo193593r0("uploadChooseAction");
        interfaceC46460a.toJson(writer, customScalarAdapters, value.getUploadChooseAction());
        writer.mo193593r0("uploadFileCountError");
        interfaceC46460a.toJson(writer, customScalarAdapters, value.getUploadFileCountError());
        writer.mo193593r0("uploadFileCountErrorDismiss");
        interfaceC46460a.toJson(writer, customScalarAdapters, value.getUploadFileCountErrorDismiss());
        writer.mo193593r0("uploadOptionsFiles");
        interfaceC46460a.toJson(writer, customScalarAdapters, value.getUploadOptionsFiles());
        writer.mo193593r0("uploadOptionsPhotos");
        interfaceC46460a.toJson(writer, customScalarAdapters, value.getUploadOptionsPhotos());
    }
}
