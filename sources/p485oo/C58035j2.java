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
import nd0.C54249hb;
import org.jetbrains.annotations.NotNull;
import p485oo.ExperimentalInfoSectionTitle;
import qa.InterfaceC62144f;
import qa.InterfaceC62145g;

/* compiled from: ExperimentalInfoSectionTitleImpl_ResponseAdapter.kt */
@Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0005\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001f\u0010\t\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\nJ'\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u001d\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00120\u00118\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0017"}, m122960d2 = {"Loo/j2;", "Lma/a;", "Loo/i2;", "<init>", "()V", "Lqa/f;", "reader", "Lma/c0;", "customScalarAdapters", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lqa/f;Lma/c0;)Loo/i2;", "Lqa/g;", "writer", "value", "", "b", "(Lqa/g;Lma/c0;Loo/i2;)V", "", "", "Ljava/util/List;", "getRESPONSE_NAMES", "()Ljava/util/List;", "RESPONSE_NAMES", "fast-track_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: oo.j2 */
/* loaded from: classes14.dex */
public final class C58035j2 implements InterfaceC46460a<ExperimentalInfoSectionTitle> {

    /* renamed from: a */
    @NotNull
    public static final C58035j2 f230794a = new C58035j2();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<String> RESPONSE_NAMES = C41063f.m123530q("linesToDisplay", "overflowV2", "spacing", TextNodeElement.JSON_PROPERTY_TEXT, IconElement.JSON_PROPERTY_ICON, "illustration");

    /* renamed from: c */
    public static final int f230796c = 8;

    @Override // ma.InterfaceC46460a
    @NotNull
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public ExperimentalInfoSectionTitle fromJson(@NotNull InterfaceC62144f reader, @NotNull C46466c0 customScalarAdapters) throws IOException {
        Intrinsics.checkNotNullParameter(reader, "reader");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        Integer numFromJson = null;
        lv0 lv0Var = null;
        ExperimentalInfoSectionTitle.Spacing spacing = null;
        ExperimentalInfoSectionTitle.Text text = null;
        ExperimentalInfoSectionTitle.Icon icon = null;
        ExperimentalInfoSectionTitle.Illustration illustration = null;
        while (true) {
            int iSelectName = reader.selectName(RESPONSE_NAMES);
            if (iSelectName == 0) {
                numFromJson = C46463b.f186417k.fromJson(reader, customScalarAdapters);
            } else if (iSelectName == 1) {
                lv0Var = (lv0) C46463b.m146338b(C54249hb.f216643a).fromJson(reader, customScalarAdapters);
            } else if (iSelectName == 2) {
                spacing = (ExperimentalInfoSectionTitle.Spacing) C46463b.m146338b(C46463b.m146339c(C58053m2.f230880a, true)).fromJson(reader, customScalarAdapters);
            } else if (iSelectName == 3) {
                text = (ExperimentalInfoSectionTitle.Text) C46463b.m146338b(C46463b.m146339c(C58059n2.f230899a, true)).fromJson(reader, customScalarAdapters);
            } else if (iSelectName == 4) {
                icon = (ExperimentalInfoSectionTitle.Icon) C46463b.m146338b(C46463b.m146339c(C58041k2.f230824a, true)).fromJson(reader, customScalarAdapters);
            } else {
                if (iSelectName != 5) {
                    return new ExperimentalInfoSectionTitle(numFromJson, lv0Var, spacing, text, icon, illustration);
                }
                illustration = (ExperimentalInfoSectionTitle.Illustration) C46463b.m146338b(C46463b.m146339c(C58047l2.f230862a, true)).fromJson(reader, customScalarAdapters);
            }
        }
    }

    @Override // ma.InterfaceC46460a
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public void toJson(@NotNull InterfaceC62145g writer, @NotNull C46466c0 customScalarAdapters, @NotNull ExperimentalInfoSectionTitle value) throws IOException {
        Intrinsics.checkNotNullParameter(writer, "writer");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        Intrinsics.checkNotNullParameter(value, "value");
        writer.mo193593r0("linesToDisplay");
        C46463b.f186417k.toJson(writer, customScalarAdapters, value.getLinesToDisplay());
        writer.mo193593r0("overflowV2");
        C46463b.m146338b(C54249hb.f216643a).toJson(writer, customScalarAdapters, value.getOverflowV2());
        writer.mo193593r0("spacing");
        C46463b.m146338b(C46463b.m146339c(C58053m2.f230880a, true)).toJson(writer, customScalarAdapters, value.getSpacing());
        writer.mo193593r0(TextNodeElement.JSON_PROPERTY_TEXT);
        C46463b.m146338b(C46463b.m146339c(C58059n2.f230899a, true)).toJson(writer, customScalarAdapters, value.getText());
        writer.mo193593r0(IconElement.JSON_PROPERTY_ICON);
        C46463b.m146338b(C46463b.m146339c(C58041k2.f230824a, true)).toJson(writer, customScalarAdapters, value.getIcon());
        writer.mo193593r0("illustration");
        C46463b.m146338b(C46463b.m146339c(C58047l2.f230862a, true)).toJson(writer, customScalarAdapters, value.getIllustration());
    }
}
