package x60;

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
import ma.C46496r0;
import ma.InterfaceC46460a;
import org.jetbrains.annotations.NotNull;
import qa.InterfaceC62144f;
import qa.InterfaceC62145g;
import x60.ImageGallerySheetToolbar;

/* compiled from: ImageGallerySheetToolbarImpl_ResponseAdapter.kt */
@Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0005\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001f\u0010\t\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\nJ'\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u001d\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00120\u00118\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0017"}, m122960d2 = {"Lx60/b0;", "Lma/a;", "Lx60/y;", "<init>", "()V", "Lqa/f;", "reader", "Lma/c0;", "customScalarAdapters", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lqa/f;Lma/c0;)Lx60/y;", "Lqa/g;", "writer", "value", "", "b", "(Lqa/g;Lma/c0;Lx60/y;)V", "", "", "Ljava/util/List;", "getRESPONSE_NAMES", "()Ljava/util/List;", "RESPONSE_NAMES", "trips_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: x60.b0 */
/* loaded from: classes16.dex */
public final class C81650b0 implements InterfaceC46460a<ImageGallerySheetToolbar> {

    /* renamed from: a */
    @NotNull
    public static final C81650b0 f337584a = new C81650b0();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<String> RESPONSE_NAMES = C41063f.m123530q("title", "closeText", "closeAccessibility", "closeClickstreamAnalytics", "gridViewButton", "listViewButton");

    /* renamed from: c */
    public static final int f337586c = 8;

    @Override // ma.InterfaceC46460a
    @NotNull
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public ImageGallerySheetToolbar fromJson(@NotNull InterfaceC62144f reader, @NotNull C46466c0 customScalarAdapters) throws IOException {
        Intrinsics.checkNotNullParameter(reader, "reader");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        String strFromJson = null;
        String strFromJson2 = null;
        String strFromJson3 = null;
        ImageGallerySheetToolbar.CloseClickstreamAnalytics closeClickstreamAnalytics = null;
        ImageGallerySheetToolbar.GridViewButton gridViewButton = null;
        ImageGallerySheetToolbar.ListViewButton listViewButton = null;
        while (true) {
            int iSelectName = reader.selectName(RESPONSE_NAMES);
            if (iSelectName == 0) {
                strFromJson = C46463b.f186415i.fromJson(reader, customScalarAdapters);
            } else if (iSelectName == 1) {
                strFromJson2 = C46463b.f186415i.fromJson(reader, customScalarAdapters);
            } else if (iSelectName == 2) {
                strFromJson3 = C46463b.f186407a.fromJson(reader, customScalarAdapters);
            } else if (iSelectName == 3) {
                closeClickstreamAnalytics = (ImageGallerySheetToolbar.CloseClickstreamAnalytics) C46463b.m146338b(C46463b.m146339c(C81722z.f337894a, true)).fromJson(reader, customScalarAdapters);
            } else if (iSelectName == 4) {
                gridViewButton = (ImageGallerySheetToolbar.GridViewButton) C46463b.m146339c(C81646a0.f337572a, true).fromJson(reader, customScalarAdapters);
            } else {
                if (iSelectName != 5) {
                    break;
                }
                listViewButton = (ImageGallerySheetToolbar.ListViewButton) C46463b.m146339c(C81654c0.f337596a, true).fromJson(reader, customScalarAdapters);
            }
        }
        if (strFromJson3 == null) {
            C46471f.m146418a(reader, "closeAccessibility");
            throw new KotlinNothingValueException();
        }
        if (gridViewButton == null) {
            C46471f.m146418a(reader, "gridViewButton");
            throw new KotlinNothingValueException();
        }
        if (listViewButton != null) {
            return new ImageGallerySheetToolbar(strFromJson, strFromJson2, strFromJson3, closeClickstreamAnalytics, gridViewButton, listViewButton);
        }
        C46471f.m146418a(reader, "listViewButton");
        throw new KotlinNothingValueException();
    }

    @Override // ma.InterfaceC46460a
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public void toJson(@NotNull InterfaceC62145g writer, @NotNull C46466c0 customScalarAdapters, @NotNull ImageGallerySheetToolbar value) throws IOException {
        Intrinsics.checkNotNullParameter(writer, "writer");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        Intrinsics.checkNotNullParameter(value, "value");
        writer.mo193593r0("title");
        C46496r0<String> c46496r0 = C46463b.f186415i;
        c46496r0.toJson(writer, customScalarAdapters, value.getTitle());
        writer.mo193593r0("closeText");
        c46496r0.toJson(writer, customScalarAdapters, value.getCloseText());
        writer.mo193593r0("closeAccessibility");
        C46463b.f186407a.toJson(writer, customScalarAdapters, value.getCloseAccessibility());
        writer.mo193593r0("closeClickstreamAnalytics");
        C46463b.m146338b(C46463b.m146339c(C81722z.f337894a, true)).toJson(writer, customScalarAdapters, value.getCloseClickstreamAnalytics());
        writer.mo193593r0("gridViewButton");
        C46463b.m146339c(C81646a0.f337572a, true).toJson(writer, customScalarAdapters, value.getGridViewButton());
        writer.mo193593r0("listViewButton");
        C46463b.m146339c(C81654c0.f337596a, true).toJson(writer, customScalarAdapters, value.getListViewButton());
    }
}
