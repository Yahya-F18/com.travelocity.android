package p485oo;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.LayoutFlexElement;
import com.expediagroup.p150ui.platform.mojo.protocol.model.SpacingElement;
import java.io.IOException;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.C41063f;
import kotlin.jvm.internal.Intrinsics;
import ma.C46463b;
import ma.C46466c0;
import ma.InterfaceC46460a;
import md0.hl3;
import md0.mu0;
import md0.ou0;
import md0.pu0;
import nd0.C53992ab;
import nd0.C54029bb;
import nd0.C54193ft;
import nd0.C54912za;
import org.jetbrains.annotations.NotNull;
import p485oo.ExperimentalFlexContainer;
import qa.InterfaceC62144f;
import qa.InterfaceC62145g;

/* compiled from: ExperimentalFlexContainerImpl_ResponseAdapter.kt */
@Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0005\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001f\u0010\t\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\nJ'\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u001d\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00120\u00118\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0017"}, m122960d2 = {"Loo/j1;", "Lma/a;", "Loo/d1;", "<init>", "()V", "Lqa/f;", "reader", "Lma/c0;", "customScalarAdapters", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lqa/f;Lma/c0;)Loo/d1;", "Lqa/g;", "writer", "value", "", "b", "(Lqa/g;Lma/c0;Loo/d1;)V", "", "", "Ljava/util/List;", "getRESPONSE_NAMES", "()Ljava/util/List;", "RESPONSE_NAMES", "fast-track_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: oo.j1 */
/* loaded from: classes14.dex */
public final class C58034j1 implements InterfaceC46460a<ExperimentalFlexContainer> {

    /* renamed from: a */
    @NotNull
    public static final C58034j1 f230791a = new C58034j1();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<String> RESPONSE_NAMES = C41063f.m123530q(LayoutFlexElement.JSON_PROPERTY_DIRECTION, "horizontal", "vertical", "spaceBetween", SpacingElement.JSON_PROPERTY_PADDING);

    /* renamed from: c */
    public static final int f230793c = 8;

    @Override // ma.InterfaceC46460a
    @NotNull
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public ExperimentalFlexContainer fromJson(@NotNull InterfaceC62144f reader, @NotNull C46466c0 customScalarAdapters) throws IOException {
        Intrinsics.checkNotNullParameter(reader, "reader");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        ou0 ou0Var = null;
        pu0 pu0Var = null;
        mu0 mu0Var = null;
        hl3 hl3Var = null;
        ExperimentalFlexContainer.Padding padding = null;
        while (true) {
            int iSelectName = reader.selectName(RESPONSE_NAMES);
            if (iSelectName == 0) {
                ou0Var = (ou0) C46463b.m146338b(C53992ab.f216379a).fromJson(reader, customScalarAdapters);
            } else if (iSelectName == 1) {
                pu0Var = (pu0) C46463b.m146338b(C54029bb.f216417a).fromJson(reader, customScalarAdapters);
            } else if (iSelectName == 2) {
                mu0Var = (mu0) C46463b.m146338b(C54912za.f217312a).fromJson(reader, customScalarAdapters);
            } else if (iSelectName == 3) {
                hl3Var = (hl3) C46463b.m146338b(C54193ft.f216585a).fromJson(reader, customScalarAdapters);
            } else {
                if (iSelectName != 4) {
                    return new ExperimentalFlexContainer(ou0Var, pu0Var, mu0Var, hl3Var, padding);
                }
                padding = (ExperimentalFlexContainer.Padding) C46463b.m146338b(C46463b.m146339c(C58040k1.f230821a, true)).fromJson(reader, customScalarAdapters);
            }
        }
    }

    @Override // ma.InterfaceC46460a
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public void toJson(@NotNull InterfaceC62145g writer, @NotNull C46466c0 customScalarAdapters, @NotNull ExperimentalFlexContainer value) throws IOException {
        Intrinsics.checkNotNullParameter(writer, "writer");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        Intrinsics.checkNotNullParameter(value, "value");
        writer.mo193593r0(LayoutFlexElement.JSON_PROPERTY_DIRECTION);
        C46463b.m146338b(C53992ab.f216379a).toJson(writer, customScalarAdapters, value.getDirection());
        writer.mo193593r0("horizontal");
        C46463b.m146338b(C54029bb.f216417a).toJson(writer, customScalarAdapters, value.getHorizontal());
        writer.mo193593r0("vertical");
        C46463b.m146338b(C54912za.f217312a).toJson(writer, customScalarAdapters, value.getVertical());
        writer.mo193593r0("spaceBetween");
        C46463b.m146338b(C54193ft.f216585a).toJson(writer, customScalarAdapters, value.getSpaceBetween());
        writer.mo193593r0(SpacingElement.JSON_PROPERTY_PADDING);
        C46463b.m146338b(C46463b.m146339c(C58040k1.f230821a, true)).toJson(writer, customScalarAdapters, value.getPadding());
    }
}
