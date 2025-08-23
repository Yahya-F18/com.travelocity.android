package p587rx;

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
import p587rx.APIPriceInsightsGraphArea;
import qa.InterfaceC62144f;
import qa.InterfaceC62145g;

/* compiled from: APIPriceInsightsGraphAreaImpl_ResponseAdapter.kt */
@Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001f\u0010\t\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\nJ'\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u001d\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00120\u00118\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0017"}, m122960d2 = {"Lrx/c3;", "Lma/a;", "Lrx/b3;", "<init>", "()V", "Lqa/f;", "reader", "Lma/c0;", "customScalarAdapters", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lqa/f;Lma/c0;)Lrx/b3;", "Lqa/g;", "writer", "value", "", "b", "(Lqa/g;Lma/c0;Lrx/b3;)V", "", "", "Ljava/util/List;", "getRESPONSE_NAMES", "()Ljava/util/List;", "RESPONSE_NAMES", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: rx.c3 */
/* loaded from: classes15.dex */
public final class C66347c3 implements InterfaceC46460a<APIPriceInsightsGraphArea> {

    /* renamed from: a */
    @NotNull
    public static final C66347c3 f265995a = new C66347c3();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<String> RESPONSE_NAMES = C41063f.m123530q("topLeft", "topRight", "bottomLeft", "bottomRight");

    @Override // ma.InterfaceC46460a
    @NotNull
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public APIPriceInsightsGraphArea fromJson(@NotNull InterfaceC62144f reader, @NotNull C46466c0 customScalarAdapters) throws IOException {
        Intrinsics.checkNotNullParameter(reader, "reader");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        APIPriceInsightsGraphArea.TopLeft topLeft = null;
        APIPriceInsightsGraphArea.TopRight topRight = null;
        APIPriceInsightsGraphArea.BottomLeft bottomLeft = null;
        APIPriceInsightsGraphArea.BottomRight bottomRight = null;
        while (true) {
            int iSelectName = reader.selectName(RESPONSE_NAMES);
            if (iSelectName == 0) {
                topLeft = (APIPriceInsightsGraphArea.TopLeft) C46463b.m146339c(C66395f3.f266187a, true).fromJson(reader, customScalarAdapters);
            } else if (iSelectName == 1) {
                topRight = (APIPriceInsightsGraphArea.TopRight) C46463b.m146339c(C66411g3.f266223a, true).fromJson(reader, customScalarAdapters);
            } else if (iSelectName == 2) {
                bottomLeft = (APIPriceInsightsGraphArea.BottomLeft) C46463b.m146339c(C66363d3.f266044a, true).fromJson(reader, customScalarAdapters);
            } else {
                if (iSelectName != 3) {
                    break;
                }
                bottomRight = (APIPriceInsightsGraphArea.BottomRight) C46463b.m146339c(C66379e3.f266120a, true).fromJson(reader, customScalarAdapters);
            }
        }
        if (topLeft == null) {
            C46471f.m146418a(reader, "topLeft");
            throw new KotlinNothingValueException();
        }
        if (topRight == null) {
            C46471f.m146418a(reader, "topRight");
            throw new KotlinNothingValueException();
        }
        if (bottomLeft == null) {
            C46471f.m146418a(reader, "bottomLeft");
            throw new KotlinNothingValueException();
        }
        if (bottomRight != null) {
            return new APIPriceInsightsGraphArea(topLeft, topRight, bottomLeft, bottomRight);
        }
        C46471f.m146418a(reader, "bottomRight");
        throw new KotlinNothingValueException();
    }

    @Override // ma.InterfaceC46460a
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public void toJson(@NotNull InterfaceC62145g writer, @NotNull C46466c0 customScalarAdapters, @NotNull APIPriceInsightsGraphArea value) throws IOException {
        Intrinsics.checkNotNullParameter(writer, "writer");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        Intrinsics.checkNotNullParameter(value, "value");
        writer.mo193593r0("topLeft");
        C46463b.m146339c(C66395f3.f266187a, true).toJson(writer, customScalarAdapters, value.getTopLeft());
        writer.mo193593r0("topRight");
        C46463b.m146339c(C66411g3.f266223a, true).toJson(writer, customScalarAdapters, value.getTopRight());
        writer.mo193593r0("bottomLeft");
        C46463b.m146339c(C66363d3.f266044a, true).toJson(writer, customScalarAdapters, value.getBottomLeft());
        writer.mo193593r0("bottomRight");
        C46463b.m146339c(C66379e3.f266120a, true).toJson(writer, customScalarAdapters, value.getBottomRight());
    }
}
