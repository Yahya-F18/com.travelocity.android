package p378kc;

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
import p378kc.AffiliatesCollectionItem;
import qa.InterfaceC62144f;
import qa.InterfaceC62145g;

/* compiled from: AffiliatesCollectionItemImpl_ResponseAdapter.kt */
@Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0005\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001f\u0010\t\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\nJ'\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u001d\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00120\u00118\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0017"}, m122960d2 = {"Lkc/h6;", "Lma/a;", "Lkc/t5;", "<init>", "()V", "Lqa/f;", "reader", "Lma/c0;", "customScalarAdapters", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lqa/f;Lma/c0;)Lkc/t5;", "Lqa/g;", "writer", "value", "", "b", "(Lqa/g;Lma/c0;Lkc/t5;)V", "", "", "Ljava/util/List;", "getRESPONSE_NAMES", "()Ljava/util/List;", "RESPONSE_NAMES", "affiliate_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: kc.h6 */
/* loaded from: classes12.dex */
public final class C39398h6 implements InterfaceC46460a<AffiliatesCollectionItem> {

    /* renamed from: a */
    @NotNull
    public static final C39398h6 f152859a = new C39398h6();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<String> RESPONSE_NAMES = C41063f.m123530q("card", "confirmDeleteDialog", "editCollectionItemForm", "itemId", "menu", "menuButton");

    /* renamed from: c */
    public static final int f152861c = 8;

    @Override // ma.InterfaceC46460a
    @NotNull
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public AffiliatesCollectionItem fromJson(@NotNull InterfaceC62144f reader, @NotNull C46466c0 customScalarAdapters) throws IOException {
        Intrinsics.checkNotNullParameter(reader, "reader");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        AffiliatesCollectionItem.Card card = null;
        AffiliatesCollectionItem.ConfirmDeleteDialog confirmDeleteDialog = null;
        AffiliatesCollectionItem.EditCollectionItemForm editCollectionItemForm = null;
        String strFromJson = null;
        AffiliatesCollectionItem.Menu menu = null;
        AffiliatesCollectionItem.MenuButton menuButton = null;
        while (true) {
            int iSelectName = reader.selectName(RESPONSE_NAMES);
            if (iSelectName == 0) {
                card = (AffiliatesCollectionItem.Card) C46463b.m146339c(C39435i6.f153001a, true).fromJson(reader, customScalarAdapters);
            } else if (iSelectName == 1) {
                confirmDeleteDialog = (AffiliatesCollectionItem.ConfirmDeleteDialog) C46463b.m146338b(C46463b.m146339c(C39470j6.f153213a, true)).fromJson(reader, customScalarAdapters);
            } else if (iSelectName == 2) {
                editCollectionItemForm = (AffiliatesCollectionItem.EditCollectionItemForm) C46463b.m146338b(C46463b.m146339c(C39507k6.f153350a, true)).fromJson(reader, customScalarAdapters);
            } else if (iSelectName == 3) {
                strFromJson = C46463b.f186407a.fromJson(reader, customScalarAdapters);
            } else if (iSelectName == 4) {
                menu = (AffiliatesCollectionItem.Menu) C46463b.m146339c(C39544l6.f153480a, true).fromJson(reader, customScalarAdapters);
            } else {
                if (iSelectName != 5) {
                    break;
                }
                menuButton = (AffiliatesCollectionItem.MenuButton) C46463b.m146339c(C39581m6.f153634a, true).fromJson(reader, customScalarAdapters);
            }
        }
        if (card == null) {
            C46471f.m146418a(reader, "card");
            throw new KotlinNothingValueException();
        }
        if (strFromJson == null) {
            C46471f.m146418a(reader, "itemId");
            throw new KotlinNothingValueException();
        }
        if (menu == null) {
            C46471f.m146418a(reader, "menu");
            throw new KotlinNothingValueException();
        }
        if (menuButton != null) {
            return new AffiliatesCollectionItem(card, confirmDeleteDialog, editCollectionItemForm, strFromJson, menu, menuButton);
        }
        C46471f.m146418a(reader, "menuButton");
        throw new KotlinNothingValueException();
    }

    @Override // ma.InterfaceC46460a
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public void toJson(@NotNull InterfaceC62145g writer, @NotNull C46466c0 customScalarAdapters, @NotNull AffiliatesCollectionItem value) throws IOException {
        Intrinsics.checkNotNullParameter(writer, "writer");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        Intrinsics.checkNotNullParameter(value, "value");
        writer.mo193593r0("card");
        C46463b.m146339c(C39435i6.f153001a, true).toJson(writer, customScalarAdapters, value.getCard());
        writer.mo193593r0("confirmDeleteDialog");
        C46463b.m146338b(C46463b.m146339c(C39470j6.f153213a, true)).toJson(writer, customScalarAdapters, value.getConfirmDeleteDialog());
        writer.mo193593r0("editCollectionItemForm");
        C46463b.m146338b(C46463b.m146339c(C39507k6.f153350a, true)).toJson(writer, customScalarAdapters, value.getEditCollectionItemForm());
        writer.mo193593r0("itemId");
        C46463b.f186407a.toJson(writer, customScalarAdapters, value.getItemId());
        writer.mo193593r0("menu");
        C46463b.m146339c(C39544l6.f153480a, true).toJson(writer, customScalarAdapters, value.getMenu());
        writer.mo193593r0("menuButton");
        C46463b.m146339c(C39581m6.f153634a, true).toJson(writer, customScalarAdapters, value.getMenuButton());
    }
}
