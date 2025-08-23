package l13;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import o03.IdentitySingleColumnComponentLayout;
import o03.Section;
import org.jetbrains.annotations.NotNull;

/* compiled from: Layout.kt */
@Metadata(m122959d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u0019\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001*\u0004\u0018\u00010\u0000¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, m122960d2 = {"Lo03/o4;", "", "Lo03/t8$a;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lo03/o4;)Ljava/util/List;", "ui_release"}, m122961k = 2, m122962mv = {1, 9, 0}, m122964xi = 48)
/* renamed from: l13.c */
/* loaded from: classes3.dex */
public final class C42744c {
    @NotNull
    /* renamed from: a */
    public static final List<Section.Block> m134695a(IdentitySingleColumnComponentLayout identitySingleColumnComponentLayout) {
        Section section;
        List<Section.Block> listM176938a;
        Section section2;
        List<Section.Block> listM176938a2;
        Section section3;
        List<Section.Block> listM176938a3;
        ArrayList arrayList = new ArrayList();
        if (identitySingleColumnComponentLayout != null) {
            IdentitySingleColumnComponentLayout.Top top = identitySingleColumnComponentLayout.getTop();
            if (top != null && (section3 = top.getSection()) != null && (listM176938a3 = section3.m176938a()) != null) {
                arrayList.addAll(listM176938a3);
            }
            IdentitySingleColumnComponentLayout.Main main = identitySingleColumnComponentLayout.getMain();
            if (main != null && (section2 = main.getSection()) != null && (listM176938a2 = section2.m176938a()) != null) {
                arrayList.addAll(listM176938a2);
            }
            IdentitySingleColumnComponentLayout.PopupLayoutSection popupLayoutSection = identitySingleColumnComponentLayout.getPopupLayoutSection();
            if (popupLayoutSection != null && (section = popupLayoutSection.getSection()) != null && (listM176938a = section.m176938a()) != null) {
                arrayList.addAll(listM176938a);
            }
        }
        return arrayList;
    }
}
