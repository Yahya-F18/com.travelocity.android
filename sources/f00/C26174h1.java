package f00;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.TextNodeElement;
import f00.ReviewSectionFragment;
import java.io.IOException;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.C41063f;
import kotlin.jvm.internal.Intrinsics;
import ma.C46463b;
import ma.C46466c0;
import ma.C46496r0;
import ma.InterfaceC46460a;
import org.jetbrains.annotations.NotNull;
import qa.InterfaceC62144f;
import qa.InterfaceC62145g;

/* compiled from: ReviewSectionFragmentImpl_ResponseAdapter.kt */
@Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0005\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001f\u0010\t\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\nJ'\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u001d\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00120\u00118\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0017"}, m122960d2 = {"Lf00/h1;", "Lma/a;", "Lf00/a1;", "<init>", "()V", "Lqa/f;", "reader", "Lma/c0;", "customScalarAdapters", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lqa/f;Lma/c0;)Lf00/a1;", "Lqa/g;", "writer", "value", "", "b", "(Lqa/g;Lma/c0;Lf00/a1;)V", "", "", "Ljava/util/List;", "getRESPONSE_NAMES", "()Ljava/util/List;", "RESPONSE_NAMES", "product_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: f00.h1 */
/* loaded from: classes15.dex */
public final class C26174h1 implements InterfaceC46460a<ReviewSectionFragment> {

    /* renamed from: a */
    @NotNull
    public static final C26174h1 f94875a = new C26174h1();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<String> RESPONSE_NAMES = C41063f.m123530q("collapseAnalytics", "expandAnalytics", "expando", "highlightedText", "photos", TextNodeElement.JSON_PROPERTY_TEXT, "title");

    /* renamed from: c */
    public static final int f94877c = 8;

    @Override // ma.InterfaceC46460a
    @NotNull
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public ReviewSectionFragment fromJson(@NotNull InterfaceC62144f reader, @NotNull C46466c0 customScalarAdapters) {
        Intrinsics.checkNotNullParameter(reader, "reader");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        String str = null;
        String str2 = null;
        ReviewSectionFragment.Expando expando = null;
        ReviewSectionFragment.HighlightedText highlightedText = null;
        ReviewSectionFragment.Photos photos = null;
        String strFromJson = null;
        String strFromJson2 = null;
        while (true) {
            switch (reader.selectName(RESPONSE_NAMES)) {
                case 0:
                    str = (String) C46463b.m146338b(C46463b.f186407a).fromJson(reader, customScalarAdapters);
                    break;
                case 1:
                    str2 = (String) C46463b.m146338b(C46463b.f186407a).fromJson(reader, customScalarAdapters);
                    break;
                case 2:
                    expando = (ReviewSectionFragment.Expando) C46463b.m146338b(C46463b.m146339c(C26156b1.f94805a, true)).fromJson(reader, customScalarAdapters);
                    break;
                case 3:
                    highlightedText = (ReviewSectionFragment.HighlightedText) C46463b.m146338b(C46463b.m146340d(C26159c1.f94814a, false, 1, null)).fromJson(reader, customScalarAdapters);
                    break;
                case 4:
                    photos = (ReviewSectionFragment.Photos) C46463b.m146338b(C46463b.m146339c(C26171g1.f94866a, true)).fromJson(reader, customScalarAdapters);
                    break;
                case 5:
                    strFromJson = C46463b.f186415i.fromJson(reader, customScalarAdapters);
                    break;
                case 6:
                    strFromJson2 = C46463b.f186415i.fromJson(reader, customScalarAdapters);
                    break;
                default:
                    return new ReviewSectionFragment(str, str2, expando, highlightedText, photos, strFromJson, strFromJson2);
            }
        }
    }

    @Override // ma.InterfaceC46460a
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public void toJson(@NotNull InterfaceC62145g writer, @NotNull C46466c0 customScalarAdapters, @NotNull ReviewSectionFragment value) throws IOException {
        Intrinsics.checkNotNullParameter(writer, "writer");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        Intrinsics.checkNotNullParameter(value, "value");
        writer.mo193593r0("collapseAnalytics");
        InterfaceC46460a<String> interfaceC46460a = C46463b.f186407a;
        C46463b.m146338b(interfaceC46460a).toJson(writer, customScalarAdapters, value.getCollapseAnalytics());
        writer.mo193593r0("expandAnalytics");
        C46463b.m146338b(interfaceC46460a).toJson(writer, customScalarAdapters, value.getExpandAnalytics());
        writer.mo193593r0("expando");
        C46463b.m146338b(C46463b.m146339c(C26156b1.f94805a, true)).toJson(writer, customScalarAdapters, value.getExpando());
        writer.mo193593r0("highlightedText");
        C46463b.m146338b(C46463b.m146340d(C26159c1.f94814a, false, 1, null)).toJson(writer, customScalarAdapters, value.getHighlightedText());
        writer.mo193593r0("photos");
        C46463b.m146338b(C46463b.m146339c(C26171g1.f94866a, true)).toJson(writer, customScalarAdapters, value.getPhotos());
        writer.mo193593r0(TextNodeElement.JSON_PROPERTY_TEXT);
        C46496r0<String> c46496r0 = C46463b.f186415i;
        c46496r0.toJson(writer, customScalarAdapters, value.getText());
        writer.mo193593r0("title");
        c46496r0.toJson(writer, customScalarAdapters, value.getTitle());
    }
}
