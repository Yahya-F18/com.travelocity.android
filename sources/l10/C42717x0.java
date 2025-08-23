package l10;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.io.IOException;
import java.util.List;
import kotlin.KotlinNothingValueException;
import kotlin.Metadata;
import kotlin.collections.C41063f;
import kotlin.jvm.internal.Intrinsics;
import l10.EGDSSearchPlaybackFragment;
import ma.C46463b;
import ma.C46466c0;
import ma.C46471f;
import ma.InterfaceC46460a;
import org.jetbrains.annotations.NotNull;
import qa.InterfaceC62144f;
import qa.InterfaceC62145g;

/* compiled from: EGDSSearchPlaybackFragmentImpl_ResponseAdapter.kt */
@Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001f\u0010\t\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\nJ'\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u001d\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00120\u00118\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0017"}, m122960d2 = {"Ll10/x0;", "Lma/a;", "Ll10/v0;", "<init>", "()V", "Lqa/f;", "reader", "Lma/c0;", "customScalarAdapters", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lqa/f;Lma/c0;)Ll10/v0;", "Lqa/g;", "writer", "value", "", "b", "(Lqa/g;Lma/c0;Ll10/v0;)V", "", "", "Ljava/util/List;", "getRESPONSE_NAMES", "()Ljava/util/List;", "RESPONSE_NAMES", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: l10.x0 */
/* loaded from: classes15.dex */
public final class C42717x0 implements InterfaceC46460a<EGDSSearchPlaybackFragment> {

    /* renamed from: a */
    @NotNull
    public static final C42717x0 f170266a = new C42717x0();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<String> RESPONSE_NAMES = C41063f.m123530q("primary", "primaryTemplate", "secondaries", "showAction", "hideButton");

    @Override // ma.InterfaceC46460a
    @NotNull
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public EGDSSearchPlaybackFragment fromJson(@NotNull InterfaceC62144f reader, @NotNull C46466c0 customScalarAdapters) throws IOException {
        Intrinsics.checkNotNullParameter(reader, "reader");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        EGDSSearchPlaybackFragment.Primary primary = null;
        EGDSSearchPlaybackFragment.PrimaryTemplate primaryTemplate = null;
        List listFromJson = null;
        EGDSSearchPlaybackFragment.ShowAction showAction = null;
        EGDSSearchPlaybackFragment.HideButton hideButton = null;
        while (true) {
            int iSelectName = reader.selectName(RESPONSE_NAMES);
            if (iSelectName == 0) {
                primary = (EGDSSearchPlaybackFragment.Primary) C46463b.m146339c(C42641c1.f170004a, true).fromJson(reader, customScalarAdapters);
            } else if (iSelectName == 1) {
                primaryTemplate = (EGDSSearchPlaybackFragment.PrimaryTemplate) C46463b.m146338b(C46463b.m146339c(C42645d1.f170016a, true)).fromJson(reader, customScalarAdapters);
            } else if (iSelectName == 2) {
                listFromJson = C46463b.m146337a(C46463b.m146339c(C42649e1.f170025a, true)).fromJson(reader, customScalarAdapters);
            } else if (iSelectName == 3) {
                showAction = (EGDSSearchPlaybackFragment.ShowAction) C46463b.m146339c(C42653f1.f170033a, true).fromJson(reader, customScalarAdapters);
            } else {
                if (iSelectName != 4) {
                    break;
                }
                hideButton = (EGDSSearchPlaybackFragment.HideButton) C46463b.m146339c(C42720y0.f170271a, true).fromJson(reader, customScalarAdapters);
            }
        }
        if (primary == null) {
            C46471f.m146418a(reader, "primary");
            throw new KotlinNothingValueException();
        }
        if (listFromJson == null) {
            C46471f.m146418a(reader, "secondaries");
            throw new KotlinNothingValueException();
        }
        if (showAction == null) {
            C46471f.m146418a(reader, "showAction");
            throw new KotlinNothingValueException();
        }
        if (hideButton != null) {
            return new EGDSSearchPlaybackFragment(primary, primaryTemplate, listFromJson, showAction, hideButton);
        }
        C46471f.m146418a(reader, "hideButton");
        throw new KotlinNothingValueException();
    }

    @Override // ma.InterfaceC46460a
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public void toJson(@NotNull InterfaceC62145g writer, @NotNull C46466c0 customScalarAdapters, @NotNull EGDSSearchPlaybackFragment value) throws IOException {
        Intrinsics.checkNotNullParameter(writer, "writer");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        Intrinsics.checkNotNullParameter(value, "value");
        writer.mo193593r0("primary");
        C46463b.m146339c(C42641c1.f170004a, true).toJson(writer, customScalarAdapters, value.getPrimary());
        writer.mo193593r0("primaryTemplate");
        C46463b.m146338b(C46463b.m146339c(C42645d1.f170016a, true)).toJson(writer, customScalarAdapters, value.getPrimaryTemplate());
        writer.mo193593r0("secondaries");
        C46463b.m146337a(C46463b.m146339c(C42649e1.f170025a, true)).toJson(writer, customScalarAdapters, value.m134585f());
        writer.mo193593r0("showAction");
        C46463b.m146339c(C42653f1.f170033a, true).toJson(writer, customScalarAdapters, value.getShowAction());
        writer.mo193593r0("hideButton");
        C46463b.m146339c(C42720y0.f170271a, true).toJson(writer, customScalarAdapters, value.getHideButton());
    }
}
