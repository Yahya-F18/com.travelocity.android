package o03;

import com.expedia.communications.navigation.CommunicationCenterScreenKt;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.io.IOException;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.C41063f;
import kotlin.jvm.internal.Intrinsics;
import ma.C46463b;
import ma.C46466c0;
import ma.InterfaceC46460a;
import o03.IdentitySingleColumnComponentLayout;
import org.jetbrains.annotations.NotNull;
import qa.InterfaceC62144f;
import qa.InterfaceC62145g;

/* compiled from: IdentitySingleColumnComponentLayoutImpl_ResponseAdapter.kt */
@Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001f\u0010\t\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\nJ'\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u001d\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00120\u00118\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0017"}, m122960d2 = {"Lo03/r4;", "Lma/a;", "Lo03/o4;", "<init>", "()V", "Lqa/f;", "reader", "Lma/c0;", "customScalarAdapters", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lqa/f;Lma/c0;)Lo03/o4;", "Lqa/g;", "writer", "value", "", "b", "(Lqa/g;Lma/c0;Lo03/o4;)V", "", "", "Ljava/util/List;", "getRESPONSE_NAMES", "()Ljava/util/List;", "RESPONSE_NAMES", "networking_release"}, m122961k = 1, m122962mv = {1, 9, 0}, m122964xi = 48)
/* renamed from: o03.r4 */
/* loaded from: classes3.dex */
public final class C56706r4 implements InterfaceC46460a<IdentitySingleColumnComponentLayout> {

    /* renamed from: a */
    @NotNull
    public static final C56706r4 f224662a = new C56706r4();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<String> RESPONSE_NAMES = C41063f.m123530q("egdsElementId", "identityOneTapSelection", "toolbar", "top", CommunicationCenterScreenKt.MAIN_DESTINATION, "popupLayoutSection");

    @Override // ma.InterfaceC46460a
    @NotNull
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public IdentitySingleColumnComponentLayout fromJson(@NotNull InterfaceC62144f reader, @NotNull C46466c0 customScalarAdapters) throws IOException {
        Intrinsics.checkNotNullParameter(reader, "reader");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        String strFromJson = null;
        IdentitySingleColumnComponentLayout.IdentityOneTapSelection identityOneTapSelection = null;
        IdentitySingleColumnComponentLayout.Toolbar toolbar = null;
        IdentitySingleColumnComponentLayout.Top top = null;
        IdentitySingleColumnComponentLayout.Main main = null;
        IdentitySingleColumnComponentLayout.PopupLayoutSection popupLayoutSection = null;
        while (true) {
            int iSelectName = reader.selectName(RESPONSE_NAMES);
            if (iSelectName == 0) {
                strFromJson = C46463b.f186415i.fromJson(reader, customScalarAdapters);
            } else if (iSelectName == 1) {
                identityOneTapSelection = (IdentitySingleColumnComponentLayout.IdentityOneTapSelection) C46463b.m146338b(C46463b.m146339c(C56694q4.f224629a, true)).fromJson(reader, customScalarAdapters);
            } else if (iSelectName == 2) {
                toolbar = (IdentitySingleColumnComponentLayout.Toolbar) C46463b.m146338b(C46463b.m146340d(C56742u4.f224792a, false, 1, null)).fromJson(reader, customScalarAdapters);
            } else if (iSelectName == 3) {
                top = (IdentitySingleColumnComponentLayout.Top) C46463b.m146338b(C46463b.m146339c(C56754v4.f224822a, true)).fromJson(reader, customScalarAdapters);
            } else if (iSelectName == 4) {
                main = (IdentitySingleColumnComponentLayout.Main) C46463b.m146338b(C46463b.m146339c(C56718s4.f224692a, true)).fromJson(reader, customScalarAdapters);
            } else {
                if (iSelectName != 5) {
                    return new IdentitySingleColumnComponentLayout(strFromJson, identityOneTapSelection, toolbar, top, main, popupLayoutSection);
                }
                popupLayoutSection = (IdentitySingleColumnComponentLayout.PopupLayoutSection) C46463b.m146338b(C46463b.m146339c(C56730t4.f224761a, true)).fromJson(reader, customScalarAdapters);
            }
        }
    }

    @Override // ma.InterfaceC46460a
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public void toJson(@NotNull InterfaceC62145g writer, @NotNull C46466c0 customScalarAdapters, @NotNull IdentitySingleColumnComponentLayout value) throws IOException {
        Intrinsics.checkNotNullParameter(writer, "writer");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        Intrinsics.checkNotNullParameter(value, "value");
        writer.mo193593r0("egdsElementId");
        C46463b.f186415i.toJson(writer, customScalarAdapters, value.getEgdsElementId());
        writer.mo193593r0("identityOneTapSelection");
        C46463b.m146338b(C46463b.m146339c(C56694q4.f224629a, true)).toJson(writer, customScalarAdapters, value.getIdentityOneTapSelection());
        writer.mo193593r0("toolbar");
        C46463b.m146338b(C46463b.m146340d(C56742u4.f224792a, false, 1, null)).toJson(writer, customScalarAdapters, value.getToolbar());
        writer.mo193593r0("top");
        C46463b.m146338b(C46463b.m146339c(C56754v4.f224822a, true)).toJson(writer, customScalarAdapters, value.getTop());
        writer.mo193593r0(CommunicationCenterScreenKt.MAIN_DESTINATION);
        C46463b.m146338b(C46463b.m146339c(C56718s4.f224692a, true)).toJson(writer, customScalarAdapters, value.getMain());
        writer.mo193593r0("popupLayoutSection");
        C46463b.m146338b(C46463b.m146339c(C56730t4.f224761a, true)).toJson(writer, customScalarAdapters, value.getPopupLayoutSection());
    }
}
