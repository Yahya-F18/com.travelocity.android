package p485oo;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.IconElement;
import com.expediagroup.p150ui.platform.mojo.protocol.model.TextNodeElement;
import java.io.IOException;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.C41063f;
import kotlin.jvm.internal.Intrinsics;
import ma.C46463b;
import ma.C46466c0;
import ma.InterfaceC46460a;
import md0.lv0;
import md0.qv0;
import nd0.C54249hb;
import nd0.C54286ib;
import org.jetbrains.annotations.NotNull;
import p485oo.ExperimentalInfoSectionSubTitle;
import qa.InterfaceC62144f;
import qa.InterfaceC62145g;

/* compiled from: ExperimentalInfoSectionSubTitleImpl_ResponseAdapter.kt */
@Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0005\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001f\u0010\t\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\nJ'\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u001d\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00120\u00118\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0017"}, m122960d2 = {"Loo/e2;", "Lma/a;", "Loo/d2;", "<init>", "()V", "Lqa/f;", "reader", "Lma/c0;", "customScalarAdapters", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lqa/f;Lma/c0;)Loo/d2;", "Lqa/g;", "writer", "value", "", "b", "(Lqa/g;Lma/c0;Loo/d2;)V", "", "", "Ljava/util/List;", "getRESPONSE_NAMES", "()Ljava/util/List;", "RESPONSE_NAMES", "fast-track_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: oo.e2 */
/* loaded from: classes14.dex */
public final class C58005e2 implements InterfaceC46460a<ExperimentalInfoSectionSubTitle> {

    /* renamed from: a */
    @NotNull
    public static final C58005e2 f230679a = new C58005e2();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<String> RESPONSE_NAMES = C41063f.m123530q("linesToDisplay", "overflowV2", "spaceV2", TextNodeElement.JSON_PROPERTY_TEXT, IconElement.JSON_PROPERTY_ICON, "illustration");

    /* renamed from: c */
    public static final int f230681c = 8;

    @Override // ma.InterfaceC46460a
    @NotNull
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public ExperimentalInfoSectionSubTitle fromJson(@NotNull InterfaceC62144f reader, @NotNull C46466c0 customScalarAdapters) throws IOException {
        Intrinsics.checkNotNullParameter(reader, "reader");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        Integer numFromJson = null;
        lv0 lv0Var = null;
        qv0 qv0Var = null;
        ExperimentalInfoSectionSubTitle.Text text = null;
        ExperimentalInfoSectionSubTitle.Icon icon = null;
        ExperimentalInfoSectionSubTitle.Illustration illustration = null;
        while (true) {
            int iSelectName = reader.selectName(RESPONSE_NAMES);
            if (iSelectName == 0) {
                numFromJson = C46463b.f186417k.fromJson(reader, customScalarAdapters);
            } else if (iSelectName == 1) {
                lv0Var = (lv0) C46463b.m146338b(C54249hb.f216643a).fromJson(reader, customScalarAdapters);
            } else if (iSelectName == 2) {
                qv0Var = (qv0) C46463b.m146338b(C54286ib.f216681a).fromJson(reader, customScalarAdapters);
            } else if (iSelectName == 3) {
                text = (ExperimentalInfoSectionSubTitle.Text) C46463b.m146338b(C46463b.m146339c(C58023h2.f230748a, true)).fromJson(reader, customScalarAdapters);
            } else if (iSelectName == 4) {
                icon = (ExperimentalInfoSectionSubTitle.Icon) C46463b.m146338b(C46463b.m146339c(C58011f2.f230702a, true)).fromJson(reader, customScalarAdapters);
            } else {
                if (iSelectName != 5) {
                    return new ExperimentalInfoSectionSubTitle(numFromJson, lv0Var, qv0Var, text, icon, illustration);
                }
                illustration = (ExperimentalInfoSectionSubTitle.Illustration) C46463b.m146338b(C46463b.m146339c(C58017g2.f230725a, true)).fromJson(reader, customScalarAdapters);
            }
        }
    }

    @Override // ma.InterfaceC46460a
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public void toJson(@NotNull InterfaceC62145g writer, @NotNull C46466c0 customScalarAdapters, @NotNull ExperimentalInfoSectionSubTitle value) throws IOException {
        Intrinsics.checkNotNullParameter(writer, "writer");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        Intrinsics.checkNotNullParameter(value, "value");
        writer.mo193593r0("linesToDisplay");
        C46463b.f186417k.toJson(writer, customScalarAdapters, value.getLinesToDisplay());
        writer.mo193593r0("overflowV2");
        C46463b.m146338b(C54249hb.f216643a).toJson(writer, customScalarAdapters, value.getOverflowV2());
        writer.mo193593r0("spaceV2");
        C46463b.m146338b(C54286ib.f216681a).toJson(writer, customScalarAdapters, value.getSpaceV2());
        writer.mo193593r0(TextNodeElement.JSON_PROPERTY_TEXT);
        C46463b.m146338b(C46463b.m146339c(C58023h2.f230748a, true)).toJson(writer, customScalarAdapters, value.getText());
        writer.mo193593r0(IconElement.JSON_PROPERTY_ICON);
        C46463b.m146338b(C46463b.m146339c(C58011f2.f230702a, true)).toJson(writer, customScalarAdapters, value.getIcon());
        writer.mo193593r0("illustration");
        C46463b.m146338b(C46463b.m146339c(C58017g2.f230725a, true)).toJson(writer, customScalarAdapters, value.getIllustration());
    }
}
