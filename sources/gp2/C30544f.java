package gp2;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.egds.components.core.C18376R;
import ef3.EGDSTeamTypeaheadCustomList;
import ef3.EGDSTeamTypeaheadCustomListItem;
import ef3.EGDSTeamTypeaheadCustomNestedListItem;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.C73824t;
import kotlin.IconData;
import kotlin.ImageData;
import kotlin.Metadata;
import kotlin.SearchLocationItem;
import kotlin.SearchLocationItemsGroup;
import kotlin.SearchLocationSubItem;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import md0.uh1;
import org.jetbrains.annotations.NotNull;
import pc3.EnumC59867a;
import s72.C68031g;

/* compiled from: SearchLocationItemsToTypeaheadItemsMapper.kt */
@Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000f\b\u0001\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J!\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u00042\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\b\u0010\tJ!\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00070\u0004¢\u0006\u0004\b\u000b\u0010\tJ#\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u000e0\u00042\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\f0\u0004H\u0002¢\u0006\u0004\b\u000f\u0010\tJ\u0017\u0010\u0011\u001a\u00020\u000e2\u0006\u0010\u0010\u001a\u00020\fH\u0002¢\u0006\u0004\b\u0011\u0010\u0012J#\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00150\u00042\f\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00130\u0004H\u0002¢\u0006\u0004\b\u0016\u0010\tJ\u0017\u0010\u0018\u001a\u00020\u00152\u0006\u0010\u0017\u001a\u00020\u0013H\u0002¢\u0006\u0004\b\u0018\u0010\u0019J#\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\f0\u00042\f\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u000e0\u0004H\u0002¢\u0006\u0004\b\u001b\u0010\tJ\u0017\u0010\u001d\u001a\u00020\f2\u0006\u0010\u001c\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\u001d\u0010\u001eJ#\u0010 \u001a\b\u0012\u0004\u0012\u00020\u00130\u00042\f\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\u00150\u0004H\u0002¢\u0006\u0004\b \u0010\tJ\u0017\u0010\"\u001a\u00020\u00132\u0006\u0010!\u001a\u00020\u0015H\u0002¢\u0006\u0004\b\"\u0010#¨\u0006$"}, m122960d2 = {"Lgp2/f;", "", "<init>", "()V", "", "Lfp2/e0;", "itemGroupList", "Lef3/d;", "h", "(Ljava/util/List;)Ljava/util/List;", "typeaheadCustomLists", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Lfp2/d0;", "itemsList", "Lef3/e;", PhoneLaunchActivity.TAG, "item", "g", "(Lfp2/d0;)Lef3/e;", "Lfp2/w1;", "subItemsList", "Lef3/g;", "i", "subItem", "j", "(Lfp2/w1;)Lef3/g;", "typeaheadItemList", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "typeaheadItem", "b", "(Lef3/e;)Lfp2/d0;", "nestedItemList", "d", "nestedItem", "e", "(Lef3/g;)Lfp2/w1;", "search-tools_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: gp2.f */
/* loaded from: classes2.dex */
public final class C30544f {
    /* renamed from: a */
    public final List<SearchLocationItem> m91129a(List<EGDSTeamTypeaheadCustomListItem> typeaheadItemList) {
        ArrayList arrayList = new ArrayList();
        Iterator<T> it = typeaheadItemList.iterator();
        while (it.hasNext()) {
            arrayList.add(m91130b((EGDSTeamTypeaheadCustomListItem) it.next()));
        }
        return arrayList;
    }

    /* renamed from: b */
    public final SearchLocationItem m91130b(EGDSTeamTypeaheadCustomListItem typeaheadItem) {
        return new SearchLocationItem(typeaheadItem.getText(), typeaheadItem.getSubtext(), typeaheadItem.getHasDeleteButton(), new IconData(String.valueOf(C18376R.drawable.icon__close), typeaheadItem.getDeleteButtonDescription(), uh1.SMALL), new IconData(typeaheadItem.getIconId() == null ? null : String.valueOf(typeaheadItem.getIconId()), typeaheadItem.getContentDescription(), C68031g.m213509d(typeaheadItem.getIconSize())), new ImageData(typeaheadItem.getUrl(), null), typeaheadItem.getItemDescription(), m91132d(typeaheadItem.m73065h()), null, 256, null);
    }

    @NotNull
    /* renamed from: c */
    public final List<SearchLocationItemsGroup> m91131c(@NotNull List<EGDSTeamTypeaheadCustomList> typeaheadCustomLists) {
        Intrinsics.checkNotNullParameter(typeaheadCustomLists, "typeaheadCustomLists");
        ArrayList arrayList = new ArrayList();
        for (EGDSTeamTypeaheadCustomList eGDSTeamTypeaheadCustomList : typeaheadCustomLists) {
            arrayList.add(new SearchLocationItemsGroup(eGDSTeamTypeaheadCustomList.getListTitle(), m91129a(eGDSTeamTypeaheadCustomList.m73057f())));
        }
        return arrayList;
    }

    /* renamed from: d */
    public final List<SearchLocationSubItem> m91132d(List<EGDSTeamTypeaheadCustomNestedListItem> nestedItemList) {
        ArrayList arrayList = new ArrayList();
        Iterator<T> it = nestedItemList.iterator();
        while (it.hasNext()) {
            arrayList.add(m91133e((EGDSTeamTypeaheadCustomNestedListItem) it.next()));
        }
        return arrayList;
    }

    /* renamed from: e */
    public final SearchLocationSubItem m91133e(EGDSTeamTypeaheadCustomNestedListItem nestedItem) {
        return new SearchLocationSubItem(nestedItem.getText(), nestedItem.getSubtext(), nestedItem.getHasDeleteButton(), new IconData(String.valueOf(C18376R.drawable.icon__close), nestedItem.getDeleteButtonDescription(), uh1.SMALL));
    }

    /* renamed from: f */
    public final List<EGDSTeamTypeaheadCustomListItem> m91134f(List<SearchLocationItem> itemsList) {
        ArrayList arrayList = new ArrayList();
        Iterator<T> it = itemsList.iterator();
        while (it.hasNext()) {
            arrayList.add(m91135g((SearchLocationItem) it.next()));
        }
        return arrayList;
    }

    /* renamed from: g */
    public final EGDSTeamTypeaheadCustomListItem m91135g(SearchLocationItem item) {
        String text = item.getText();
        String subtext = item.getSubtext();
        boolean hasRemoveButton = item.getHasRemoveButton();
        IconData removeIconData = item.getRemoveIconData();
        String description = removeIconData != null ? removeIconData.getDescription() : null;
        List<EGDSTeamTypeaheadCustomNestedListItem> listM91137i = m91137i(item.m82675j());
        String description2 = item.getDescription();
        ImageData imageData = item.getImageData();
        String url = imageData != null ? imageData.getUrl() : null;
        IconData iconData = item.getIconData();
        Integer numValueOf = Integer.valueOf(C73824t.m232870b(iconData != null ? iconData.getId() : null));
        IconData iconData2 = item.getIconData();
        EnumC59867a enumC59867aM213508c = C68031g.m213508c(iconData2 != null ? iconData2.getSize() : null);
        IconData iconData3 = item.getIconData();
        return new EGDSTeamTypeaheadCustomListItem(text, subtext, hasRemoveButton, description, listM91137i, description2, url, numValueOf, enumC59867aM213508c, iconData3 != null ? iconData3.getDescription() : null);
    }

    @NotNull
    /* renamed from: h */
    public final List<EGDSTeamTypeaheadCustomList> m91136h(@NotNull List<SearchLocationItemsGroup> itemGroupList) {
        Intrinsics.checkNotNullParameter(itemGroupList, "itemGroupList");
        ArrayList arrayList = new ArrayList();
        for (SearchLocationItemsGroup searchLocationItemsGroup : itemGroupList) {
            arrayList.add(new EGDSTeamTypeaheadCustomList(searchLocationItemsGroup.getTitle(), m91134f(searchLocationItemsGroup.m82678c()), C18376R.drawable.icon__place, null, null, 24, null));
        }
        return arrayList;
    }

    /* renamed from: i */
    public final List<EGDSTeamTypeaheadCustomNestedListItem> m91137i(List<SearchLocationSubItem> subItemsList) {
        ArrayList arrayList = new ArrayList();
        Iterator<T> it = subItemsList.iterator();
        while (it.hasNext()) {
            arrayList.add(m91138j((SearchLocationSubItem) it.next()));
        }
        return arrayList;
    }

    /* renamed from: j */
    public final EGDSTeamTypeaheadCustomNestedListItem m91138j(SearchLocationSubItem subItem) {
        String text = subItem.getText();
        String subtext = subItem.getSubtext();
        if (subtext == null) {
            subtext = "";
        }
        boolean hasRemoveButton = subItem.getHasRemoveButton();
        IconData removeIconData = subItem.getRemoveIconData();
        return new EGDSTeamTypeaheadCustomNestedListItem(text, subtext, hasRemoveButton, removeIconData != null ? removeIconData.getDescription() : null);
    }
}
