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
import re.FileUploadSection;

/* compiled from: FileUploadSectionImpl_ResponseAdapter.kt */
@Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0005\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001f\u0010\t\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\nJ'\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u001d\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00120\u00118\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0017"}, m122960d2 = {"Lre/cv;", "Lma/a;", "Lre/av;", "<init>", "()V", "Lqa/f;", "reader", "Lma/c0;", "customScalarAdapters", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lqa/f;Lma/c0;)Lre/av;", "Lqa/g;", "writer", "value", "", "b", "(Lqa/g;Lma/c0;Lre/av;)V", "", "", "Ljava/util/List;", "getRESPONSE_NAMES", "()Ljava/util/List;", "RESPONSE_NAMES", "communication-center_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: re.cv */
/* loaded from: classes13.dex */
public final class C64211cv implements InterfaceC46460a<FileUploadSection> {

    /* renamed from: a */
    @NotNull
    public static final C64211cv f256210a = new C64211cv();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<String> RESPONSE_NAMES = C41063f.m123530q("uploadButton", "fileTypeAllowed", "maxUploads", "validations", "impressionAnalytics", "clickAnalytics");

    /* renamed from: c */
    public static final int f256212c = 8;

    @Override // ma.InterfaceC46460a
    @NotNull
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public FileUploadSection fromJson(@NotNull InterfaceC62144f reader, @NotNull C46466c0 customScalarAdapters) throws IOException {
        Intrinsics.checkNotNullParameter(reader, "reader");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        Integer numFromJson = null;
        FileUploadSection.UploadButton uploadButton = null;
        List listFromJson = null;
        List list = null;
        List list2 = null;
        List list3 = null;
        while (true) {
            int iSelectName = reader.selectName(RESPONSE_NAMES);
            if (iSelectName == 0) {
                uploadButton = (FileUploadSection.UploadButton) C46463b.m146339c(C64302ev.f256685a, true).fromJson(reader, customScalarAdapters);
            } else if (iSelectName == 1) {
                listFromJson = C46463b.m146337a(C46463b.f186407a).fromJson(reader, customScalarAdapters);
            } else if (iSelectName == 2) {
                numFromJson = C46463b.f186408b.fromJson(reader, customScalarAdapters);
            } else if (iSelectName == 3) {
                list = (List) C46463b.m146338b(C46463b.m146337a(C46463b.m146339c(C64349fv.f256868a, true))).fromJson(reader, customScalarAdapters);
            } else if (iSelectName == 4) {
                list2 = (List) C46463b.m146338b(C46463b.m146337a(C46463b.m146339c(C64249dv.f256456a, true))).fromJson(reader, customScalarAdapters);
            } else {
                if (iSelectName != 5) {
                    break;
                }
                list3 = (List) C46463b.m146338b(C46463b.m146337a(C46463b.m146339c(C64160bv.f255923a, true))).fromJson(reader, customScalarAdapters);
            }
        }
        if (uploadButton == null) {
            C46471f.m146418a(reader, "uploadButton");
            throw new KotlinNothingValueException();
        }
        if (listFromJson == null) {
            C46471f.m146418a(reader, "fileTypeAllowed");
            throw new KotlinNothingValueException();
        }
        if (numFromJson != null) {
            return new FileUploadSection(uploadButton, listFromJson, numFromJson.intValue(), list, list2, list3);
        }
        C46471f.m146418a(reader, "maxUploads");
        throw new KotlinNothingValueException();
    }

    @Override // ma.InterfaceC46460a
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public void toJson(@NotNull InterfaceC62145g writer, @NotNull C46466c0 customScalarAdapters, @NotNull FileUploadSection value) throws IOException {
        Intrinsics.checkNotNullParameter(writer, "writer");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        Intrinsics.checkNotNullParameter(value, "value");
        writer.mo193593r0("uploadButton");
        C46463b.m146339c(C64302ev.f256685a, true).toJson(writer, customScalarAdapters, value.getUploadButton());
        writer.mo193593r0("fileTypeAllowed");
        C46463b.m146337a(C46463b.f186407a).toJson(writer, customScalarAdapters, value.m199384b());
        writer.mo193593r0("maxUploads");
        C46463b.f186408b.toJson(writer, customScalarAdapters, Integer.valueOf(value.getMaxUploads()));
        writer.mo193593r0("validations");
        C46463b.m146338b(C46463b.m146337a(C46463b.m146339c(C64349fv.f256868a, true))).toJson(writer, customScalarAdapters, value.m199388f());
        writer.mo193593r0("impressionAnalytics");
        C46463b.m146338b(C46463b.m146337a(C46463b.m146339c(C64249dv.f256456a, true))).toJson(writer, customScalarAdapters, value.m199385c());
        writer.mo193593r0("clickAnalytics");
        C46463b.m146338b(C46463b.m146337a(C46463b.m146339c(C64160bv.f255923a, true))).toJson(writer, customScalarAdapters, value.m199383a());
    }
}
