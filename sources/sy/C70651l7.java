package sy;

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
import sy.LodgingPlainDialog;

/* compiled from: LodgingPlainDialogImpl_ResponseAdapter.kt */
@Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001f\u0010\t\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\nJ'\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u001d\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00120\u00118\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0017"}, m122960d2 = {"Lsy/l7;", "Lma/a;", "Lsy/k7;", "<init>", "()V", "Lqa/f;", "reader", "Lma/c0;", "customScalarAdapters", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lqa/f;Lma/c0;)Lsy/k7;", "Lqa/g;", "writer", "value", "", "b", "(Lqa/g;Lma/c0;Lsy/k7;)V", "", "", "Ljava/util/List;", "getRESPONSE_NAMES", "()Ljava/util/List;", "RESPONSE_NAMES", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: sy.l7 */
/* loaded from: classes15.dex */
public final class C70651l7 implements InterfaceC46460a<LodgingPlainDialog> {

    /* renamed from: a */
    @NotNull
    public static final C70651l7 f283100a = new C70651l7();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<String> RESPONSE_NAMES = C41063f.m123530q("content", "primaryUIButton", "secondaryUIButton", "tertiaryUIButton", "title", "toolbar", "trigger");

    @Override // ma.InterfaceC46460a
    @NotNull
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public LodgingPlainDialog fromJson(@NotNull InterfaceC62144f reader, @NotNull C46466c0 customScalarAdapters) {
        Intrinsics.checkNotNullParameter(reader, "reader");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        List listFromJson = null;
        LodgingPlainDialog.PrimaryUIButton primaryUIButton = null;
        LodgingPlainDialog.SecondaryUIButton secondaryUIButton = null;
        LodgingPlainDialog.TertiaryUIButton tertiaryUIButton = null;
        String strFromJson = null;
        LodgingPlainDialog.Toolbar toolbar = null;
        LodgingPlainDialog.Trigger trigger = null;
        while (true) {
            switch (reader.selectName(RESPONSE_NAMES)) {
                case 0:
                    listFromJson = C46463b.m146337a(C46463b.f186407a).fromJson(reader, customScalarAdapters);
                    break;
                case 1:
                    primaryUIButton = (LodgingPlainDialog.PrimaryUIButton) C46463b.m146338b(C46463b.m146339c(C70688m7.f283199a, true)).fromJson(reader, customScalarAdapters);
                    break;
                case 2:
                    secondaryUIButton = (LodgingPlainDialog.SecondaryUIButton) C46463b.m146338b(C46463b.m146339c(C70725n7.f283400a, true)).fromJson(reader, customScalarAdapters);
                    break;
                case 3:
                    tertiaryUIButton = (LodgingPlainDialog.TertiaryUIButton) C46463b.m146338b(C46463b.m146339c(C70762o7.f283678a, true)).fromJson(reader, customScalarAdapters);
                    break;
                case 4:
                    strFromJson = C46463b.f186415i.fromJson(reader, customScalarAdapters);
                    break;
                case 5:
                    toolbar = (LodgingPlainDialog.Toolbar) C46463b.m146338b(C46463b.m146339c(C70799p7.f283829a, true)).fromJson(reader, customScalarAdapters);
                    break;
                case 6:
                    trigger = (LodgingPlainDialog.Trigger) C46463b.m146339c(C70836q7.f283994a, true).fromJson(reader, customScalarAdapters);
                    break;
                default:
                    if (listFromJson == null) {
                        C46471f.m146418a(reader, "content");
                        throw new KotlinNothingValueException();
                    }
                    if (trigger != null) {
                        return new LodgingPlainDialog(listFromJson, primaryUIButton, secondaryUIButton, tertiaryUIButton, strFromJson, toolbar, trigger);
                    }
                    C46471f.m146418a(reader, "trigger");
                    throw new KotlinNothingValueException();
            }
        }
    }

    @Override // ma.InterfaceC46460a
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public void toJson(@NotNull InterfaceC62145g writer, @NotNull C46466c0 customScalarAdapters, @NotNull LodgingPlainDialog value) throws IOException {
        Intrinsics.checkNotNullParameter(writer, "writer");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        Intrinsics.checkNotNullParameter(value, "value");
        writer.mo193593r0("content");
        C46463b.m146337a(C46463b.f186407a).toJson(writer, customScalarAdapters, value.m220605a());
        writer.mo193593r0("primaryUIButton");
        C46463b.m146338b(C46463b.m146339c(C70688m7.f283199a, true)).toJson(writer, customScalarAdapters, value.getPrimaryUIButton());
        writer.mo193593r0("secondaryUIButton");
        C46463b.m146338b(C46463b.m146339c(C70725n7.f283400a, true)).toJson(writer, customScalarAdapters, value.getSecondaryUIButton());
        writer.mo193593r0("tertiaryUIButton");
        C46463b.m146338b(C46463b.m146339c(C70762o7.f283678a, true)).toJson(writer, customScalarAdapters, value.getTertiaryUIButton());
        writer.mo193593r0("title");
        C46463b.f186415i.toJson(writer, customScalarAdapters, value.getTitle());
        writer.mo193593r0("toolbar");
        C46463b.m146338b(C46463b.m146339c(C70799p7.f283829a, true)).toJson(writer, customScalarAdapters, value.getToolbar());
        writer.mo193593r0("trigger");
        C46463b.m146339c(C70836q7.f283994a, true).toJson(writer, customScalarAdapters, value.getTrigger());
    }
}
