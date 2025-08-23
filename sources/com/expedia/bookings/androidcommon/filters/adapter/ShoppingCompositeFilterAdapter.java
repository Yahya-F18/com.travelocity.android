package com.expedia.bookings.androidcommon.filters.adapter;

import com.bex.graphqlmodels.egds.fragment.Icon;
import com.expedia.bookings.androidcommon.filters.utils.FilterExtensionsKt;
import com.expedia.bookings.androidcommon.filters.viewmodel.ButtonDetails;
import com.expedia.bookings.androidcommon.filters.viewmodel.CompositeFilterOptions;
import com.expedia.bookings.androidcommon.filters.viewmodel.DropdownOptions;
import com.expedia.bookings.androidcommon.filters.viewmodel.FilterAction;
import com.expedia.bookings.androidcommon.filters.viewmodel.FilterAnalytics;
import com.expedia.bookings.androidcommon.filters.viewmodel.FilterOptions;
import com.expedia.bookings.androidcommon.filters.viewmodel.FilterType;
import com.expedia.bookings.androidcommon.filters.viewmodel.MultiSelectOptions;
import com.expedia.bookings.androidcommon.filters.viewmodel.Option;
import com.expedia.bookings.androidcommon.filters.viewmodel.RangeOptions;
import com.expedia.bookings.androidcommon.filters.viewmodel.ShoppingRangeFilterValue;
import com.expedia.bookings.androidcommon.filters.viewmodel.ShoppingSortAndFilterValue;
import com.expedia.bookings.androidcommon.filters.viewmodel.SingleSelectOptions;
import com.expedia.bookings.androidcommon.filters.viewmodel.TextInputFilterOptions;
import com.expedia.bookings.androidcommon.filters.viewmodel.ToolbarDetails;
import com.expedia.bookings.androidcommon.utils.NamedDrawableFinder;
import ie.TypeaheadInfo;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import ke.ClientSideAnalytics;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.C41063f;
import kotlin.collections.C41064g;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import md0.oe3;
import org.jetbrains.annotations.NotNull;
import p813zj.ShoppingDropdownField;
import p813zj.ShoppingMultiSelectionField;
import p813zj.ShoppingMultiSelectionStackedTileField;
import p813zj.ShoppingMultiSelectionTileField;
import p813zj.ShoppingRangeCharacteristics;
import p813zj.ShoppingRangeField;
import p813zj.ShoppingRangeFilterOption;
import p813zj.ShoppingSelectableFilterOption;
import p813zj.ShoppingSelectionExpando;
import p813zj.ShoppingSelectionField;
import p813zj.ShoppingSortAndFilterAction;
import p813zj.ShoppingSortAndFilterField;
import p813zj.ShoppingSortAndFilterOptionFields;
import p813zj.ShoppingSortAndFilterSection;
import p813zj.ShoppingSortAndFilters;
import p813zj.ShoppingTextInputField;
import p813zj.UiFloatingActionButton;
import p813zj.UiToolbar;

/* compiled from: ShoppingCompositeFilterAdapter.kt */
@Metadata(m122959d1 = {"\u0000¬\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0011\b\u0007\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u001b\u0010\n\u001a\u0004\u0018\u00010\t2\b\u0010\b\u001a\u0004\u0018\u00010\u0007H\u0002¢\u0006\u0004\b\n\u0010\u000bJ\u001f\u0010\u0010\u001a\u00020\u000f2\u000e\u0010\u000e\u001a\n\u0012\u0004\u0012\u00020\r\u0018\u00010\fH\u0002¢\u0006\u0004\b\u0010\u0010\u0011J\u001d\u0010\u0013\u001a\u00020\u00122\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\r0\fH\u0002¢\u0006\u0004\b\u0013\u0010\u0014J\u001d\u0010\u0016\u001a\u00020\u00122\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00150\fH\u0002¢\u0006\u0004\b\u0016\u0010\u0014J!\u0010\u001b\u001a\u0004\u0018\u00010\u00122\u0006\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u001a\u001a\u00020\u0019H\u0002¢\u0006\u0004\b\u001b\u0010\u001cJ\u0017\u0010 \u001a\u00020\u001f2\u0006\u0010\u001e\u001a\u00020\u001dH\u0002¢\u0006\u0004\b \u0010!J\u001f\u0010%\u001a\u00020$2\u0006\u0010#\u001a\u00020\"2\u0006\u0010\u001a\u001a\u00020\u0019H\u0002¢\u0006\u0004\b%\u0010&J\u0017\u0010)\u001a\u00020(2\u0006\u0010#\u001a\u00020'H\u0002¢\u0006\u0004\b)\u0010*J\u001f\u0010.\u001a\u00020-2\u0006\u0010#\u001a\u00020+2\u0006\u0010\u0018\u001a\u00020,H\u0002¢\u0006\u0004\b.\u0010/J\u0017\u00102\u001a\u0002012\u0006\u0010#\u001a\u000200H\u0002¢\u0006\u0004\b2\u00103J\u0017\u00105\u001a\u0002012\u0006\u0010#\u001a\u000204H\u0002¢\u0006\u0004\b5\u00106J\u0017\u00105\u001a\u0002012\u0006\u0010#\u001a\u000207H\u0002¢\u0006\u0004\b5\u00108J\u0017\u0010\n\u001a\u00020:2\u0006\u00109\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\n\u0010;R\u0014\u0010\u0004\u001a\u00020\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0004\u0010<¨\u0006="}, m122960d2 = {"Lcom/expedia/bookings/androidcommon/filters/adapter/ShoppingCompositeFilterAdapter;", "Lcom/expedia/bookings/androidcommon/filters/adapter/CompositeFilterAdapter;", "Lzj/cb;", "Lcom/expedia/bookings/androidcommon/utils/NamedDrawableFinder;", "namedDrawableFinder", "<init>", "(Lcom/expedia/bookings/androidcommon/utils/NamedDrawableFinder;)V", "Lzj/cb$b;", "applyAction", "Lcom/expedia/bookings/androidcommon/filters/viewmodel/ButtonDetails;", "adapt", "(Lzj/cb$b;)Lcom/expedia/bookings/androidcommon/filters/viewmodel/ButtonDetails;", "", "Lzj/cb$h;", "sections", "", "isSortSectionDataValid", "(Ljava/util/List;)Z", "Lcom/expedia/bookings/androidcommon/filters/viewmodel/FilterOptions;", "getSortOptions", "(Ljava/util/List;)Lcom/expedia/bookings/androidcommon/filters/viewmodel/FilterOptions;", "Lzj/cb$d;", "getFilterOptions", "Lzj/da;", "option", "", "contentDescLabel", "getIndividualOption", "(Lzj/da;Ljava/lang/String;)Lcom/expedia/bookings/androidcommon/filters/viewmodel/FilterOptions;", "Lzj/wb;", "shoppingTextInput", "Lcom/expedia/bookings/androidcommon/filters/viewmodel/TextInputFilterOptions;", "getTextInputField", "(Lzj/wb;)Lcom/expedia/bookings/androidcommon/filters/viewmodel/TextInputFilterOptions;", "Lzj/f8;", "field", "Lcom/expedia/bookings/androidcommon/filters/viewmodel/SingleSelectOptions;", "getSingleSelectOptions", "(Lzj/f8;Ljava/lang/String;)Lcom/expedia/bookings/androidcommon/filters/viewmodel/SingleSelectOptions;", "Lzj/z4;", "Lcom/expedia/bookings/androidcommon/filters/viewmodel/DropdownOptions;", "getDropdownOptions", "(Lzj/z4;)Lcom/expedia/bookings/androidcommon/filters/viewmodel/DropdownOptions;", "Lzj/b6;", "Lzj/e6;", "Lcom/expedia/bookings/androidcommon/filters/viewmodel/RangeOptions;", "getRangeOptions", "(Lzj/b6;Lzj/e6;)Lcom/expedia/bookings/androidcommon/filters/viewmodel/RangeOptions;", "Lzj/c5;", "Lcom/expedia/bookings/androidcommon/filters/viewmodel/MultiSelectOptions;", "getMultiSelectOptions", "(Lzj/c5;)Lcom/expedia/bookings/androidcommon/filters/viewmodel/MultiSelectOptions;", "Lzj/k5;", "getButtonMultiSelectOptions", "(Lzj/k5;)Lcom/expedia/bookings/androidcommon/filters/viewmodel/MultiSelectOptions;", "Lzj/g5;", "(Lzj/g5;)Lcom/expedia/bookings/androidcommon/filters/viewmodel/MultiSelectOptions;", "filters", "Lcom/expedia/bookings/androidcommon/filters/viewmodel/CompositeFilterOptions;", "(Lzj/cb;)Lcom/expedia/bookings/androidcommon/filters/viewmodel/CompositeFilterOptions;", "Lcom/expedia/bookings/androidcommon/utils/NamedDrawableFinder;", "AndroidCommon_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes3.dex */
public final class ShoppingCompositeFilterAdapter implements CompositeFilterAdapter<ShoppingSortAndFilters> {
    public static final int $stable = 8;

    @NotNull
    private final NamedDrawableFinder namedDrawableFinder;

    public ShoppingCompositeFilterAdapter(@NotNull NamedDrawableFinder namedDrawableFinder) {
        Intrinsics.checkNotNullParameter(namedDrawableFinder, "namedDrawableFinder");
        this.namedDrawableFinder = namedDrawableFinder;
    }

    private final MultiSelectOptions getButtonMultiSelectOptions(ShoppingMultiSelectionTileField field) {
        Icon icon;
        List<ShoppingMultiSelectionTileField.TileMultiSelectionOption> listM275563e = field.m275563e();
        ArrayList arrayList = new ArrayList(C41064g.m123540y(listM275563e, 10));
        for (ShoppingMultiSelectionTileField.TileMultiSelectionOption bVar : listM275563e) {
            ShoppingSortAndFilterOptionFields shoppingSortAndFilterOptionFields = bVar.getShoppingSelectableFilterOption().getShoppingSortAndFilterOptionFields();
            ShoppingSelectableFilterOption shoppingSelectableFilterOptionM275569c = bVar.getShoppingSelectableFilterOption();
            NamedDrawableFinder namedDrawableFinder = this.namedDrawableFinder;
            ShoppingSortAndFilterOptionFields.Icon icon2 = shoppingSortAndFilterOptionFields.getIcon();
            Integer iconDrawableIdFromName = namedDrawableFinder.getIconDrawableIdFromName((icon2 == null || (icon = icon2.getIcon()) == null) ? null : icon.getId());
            String primary = shoppingSortAndFilterOptionFields.getPrimary();
            String secondary = shoppingSortAndFilterOptionFields.getSecondary();
            arrayList.add(new Option(primary, secondary == null ? "" : secondary, new ShoppingSortAndFilterValue(shoppingSortAndFilterOptionFields.getId(), shoppingSelectableFilterOptionM275569c.getValue()), false, !shoppingSelectableFilterOptionM275569c.getDisabled(), shoppingSelectableFilterOptionM275569c.getSelected(), FilterExtensionsKt.toFilterAnalytics(shoppingSelectableFilterOptionM275569c.getSelectAnalytics().getClientSideAnalytics()), FilterExtensionsKt.toFilterAnalytics(shoppingSelectableFilterOptionM275569c.getDeselectAnalytics().getClientSideAnalytics()), iconDrawableIdFromName, false, null, 1544, null));
        }
        FilterType filterType = FilterType.BUTTON_MULTI_SELECT;
        String primary2 = field.getShoppingSortAndFilterCommonFields().getPrimary();
        return new MultiSelectOptions(filterType, "", primary2 == null ? "" : primary2, null, arrayList, 2, 8, null);
    }

    private final DropdownOptions getDropdownOptions(ShoppingDropdownField field) {
        List<ShoppingDropdownField.DropdownFilterOption> listM276413c = field.m276413c();
        ArrayList arrayList = new ArrayList(C41064g.m123540y(listM276413c, 10));
        int i14 = 0;
        for (Object obj : listM276413c) {
            int i15 = i14 + 1;
            if (i14 < 0) {
                C41063f.m123537x();
            }
            ShoppingDropdownField.DropdownFilterOption aVar = (ShoppingDropdownField.DropdownFilterOption) obj;
            ShoppingSortAndFilterOptionFields shoppingSortAndFilterOptionFields = aVar.getShoppingSelectableFilterOption().getShoppingSortAndFilterOptionFields();
            ShoppingSelectableFilterOption shoppingSelectableFilterOptionM276418c = aVar.getShoppingSelectableFilterOption();
            arrayList.add(new Option(shoppingSortAndFilterOptionFields.getPrimary(), "", new ShoppingSortAndFilterValue(shoppingSortAndFilterOptionFields.getId(), shoppingSelectableFilterOptionM276418c.getValue()), false, !shoppingSelectableFilterOptionM276418c.getDisabled(), shoppingSelectableFilterOptionM276418c.getSelected(), FilterExtensionsKt.toFilterAnalytics(shoppingSelectableFilterOptionM276418c.getSelectAnalytics().getClientSideAnalytics()), null, null, i14 == 0, null, 1416, null));
            i14 = i15;
        }
        String primary = field.getShoppingSortAndFilterCommonFields().getPrimary();
        if (primary == null) {
            primary = "";
        }
        return new DropdownOptions("", primary, arrayList);
    }

    private final FilterOptions getFilterOptions(List<ShoppingSortAndFilters.FilterSection> sections) {
        String str;
        List<ShoppingSortAndFilters.FilterSection> list = sections;
        ArrayList arrayList = new ArrayList(C41064g.m123540y(list, 10));
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            ShoppingSortAndFilterSection shoppingSortAndFilterSection = ((ShoppingSortAndFilters.FilterSection) it.next()).getShoppingSortAndFilterSection();
            List<ShoppingSortAndFilterSection.Field> listM275883c = shoppingSortAndFilterSection.m275883c();
            ArrayList arrayList2 = new ArrayList();
            Iterator<T> it4 = listM275883c.iterator();
            while (true) {
                str = "";
                if (!it4.hasNext()) {
                    break;
                }
                ShoppingSortAndFilterField shoppingSortAndFilterFieldM275888d = ((ShoppingSortAndFilterSection.Field) it4.next()).getShoppingSortAndFilterField();
                String strM275884d = shoppingSortAndFilterSection.getTitle();
                FilterOptions individualOption = getIndividualOption(shoppingSortAndFilterFieldM275888d, strM275884d != null ? strM275884d : "");
                if (individualOption != null) {
                    arrayList2.add(individualOption);
                }
            }
            String strM275884d2 = shoppingSortAndFilterSection.getTitle();
            if (strM275884d2 != null) {
                str = strM275884d2;
            }
            arrayList.add(new CompositeFilterOptions(str, arrayList2, null, null, 12, null));
        }
        return new CompositeFilterOptions("", arrayList, null, null, 12, null);
    }

    private final FilterOptions getIndividualOption(ShoppingSortAndFilterField option, String contentDescLabel) {
        ShoppingRangeField.Range aVarM274921c;
        ShoppingRangeField.Range aVarM274921c2;
        ShoppingRangeFilterOption shoppingRangeFilterOptionM274926c;
        if (option.getShoppingSelectionField() != null) {
            ShoppingSelectionField shoppingSelectionField = option.getShoppingSelectionField();
            Intrinsics.m123812g(shoppingSelectionField);
            return getSingleSelectOptions(shoppingSelectionField, contentDescLabel);
        }
        if (option.getShoppingMultiSelectionField() != null) {
            ShoppingMultiSelectionField shoppingMultiSelectionField = option.getShoppingMultiSelectionField();
            Intrinsics.m123812g(shoppingMultiSelectionField);
            return getMultiSelectOptions(shoppingMultiSelectionField);
        }
        if (option.getShoppingMultiSelectionTileField() != null) {
            ShoppingMultiSelectionTileField shoppingMultiSelectionTileField = option.getShoppingMultiSelectionTileField();
            Intrinsics.m123812g(shoppingMultiSelectionTileField);
            return getButtonMultiSelectOptions(shoppingMultiSelectionTileField);
        }
        if (option.getShoppingMultiSelectionStackedTileField() != null) {
            ShoppingMultiSelectionStackedTileField shoppingMultiSelectionStackedTileField = option.getShoppingMultiSelectionStackedTileField();
            Intrinsics.m123812g(shoppingMultiSelectionStackedTileField);
            return getButtonMultiSelectOptions(shoppingMultiSelectionStackedTileField);
        }
        if (option.getShoppingTextInputField() != null) {
            ShoppingTextInputField shoppingTextInputField = option.getShoppingTextInputField();
            Intrinsics.m123812g(shoppingTextInputField);
            return getTextInputField(shoppingTextInputField);
        }
        if (option.getShoppingDropdownField() != null) {
            ShoppingDropdownField shoppingDropdownField = option.getShoppingDropdownField();
            Intrinsics.m123812g(shoppingDropdownField);
            return getDropdownOptions(shoppingDropdownField);
        }
        ShoppingRangeField shoppingRangeField = option.getShoppingRangeField();
        ShoppingRangeFilterOption shoppingRangeFilterOptionM274926c2 = null;
        if (((shoppingRangeField == null || (aVarM274921c2 = shoppingRangeField.getRange()) == null || (shoppingRangeFilterOptionM274926c = aVarM274921c2.getShoppingRangeFilterOption()) == null) ? null : shoppingRangeFilterOptionM274926c.getShoppingSortAndFilterOptionFields()) == null) {
            return null;
        }
        ShoppingRangeField shoppingRangeField2 = option.getShoppingRangeField();
        Intrinsics.m123812g(shoppingRangeField2);
        ShoppingRangeField shoppingRangeField3 = option.getShoppingRangeField();
        if (shoppingRangeField3 != null && (aVarM274921c = shoppingRangeField3.getRange()) != null) {
            shoppingRangeFilterOptionM274926c2 = aVarM274921c.getShoppingRangeFilterOption();
        }
        Intrinsics.m123812g(shoppingRangeFilterOptionM274926c2);
        return getRangeOptions(shoppingRangeField2, shoppingRangeFilterOptionM274926c2);
    }

    private final MultiSelectOptions getMultiSelectOptions(ShoppingMultiSelectionField field) {
        List listM123527n;
        ShoppingSelectionExpando shoppingSelectionExpandoM275008a;
        List<ShoppingMultiSelectionField.MultiSelectionOption> listM275005d = field.m275005d();
        Integer threshold = null;
        if (listM275005d != null) {
            List<ShoppingMultiSelectionField.MultiSelectionOption> list = listM275005d;
            listM123527n = new ArrayList(C41064g.m123540y(list, 10));
            for (ShoppingMultiSelectionField.MultiSelectionOption bVar : list) {
                ShoppingSortAndFilterOptionFields shoppingSortAndFilterOptionFields = bVar.getShoppingSelectableFilterOption().getShoppingSortAndFilterOptionFields();
                ShoppingSelectableFilterOption shoppingSelectableFilterOptionM275012c = bVar.getShoppingSelectableFilterOption();
                String primary = shoppingSortAndFilterOptionFields.getPrimary();
                String secondary = shoppingSortAndFilterOptionFields.getSecondary();
                if (secondary == null) {
                    secondary = "";
                }
                ShoppingSortAndFilterValue shoppingSortAndFilterValue = new ShoppingSortAndFilterValue(shoppingSortAndFilterOptionFields.getId(), shoppingSelectableFilterOptionM275012c.getValue());
                boolean z14 = !shoppingSelectableFilterOptionM275012c.getDisabled();
                boolean selected = shoppingSelectableFilterOptionM275012c.getSelected();
                FilterAnalytics filterAnalytics = FilterExtensionsKt.toFilterAnalytics(shoppingSelectableFilterOptionM275012c.getSelectAnalytics().getClientSideAnalytics());
                FilterAnalytics filterAnalytics2 = FilterExtensionsKt.toFilterAnalytics(shoppingSelectableFilterOptionM275012c.getDeselectAnalytics().getClientSideAnalytics());
                String description = shoppingSelectableFilterOptionM275012c.getDescription();
                listM123527n.add(new Option(primary, secondary, shoppingSortAndFilterValue, false, z14, selected, filterAnalytics, filterAnalytics2, null, false, description == null ? "" : description, 776, null));
            }
        } else {
            listM123527n = null;
        }
        if (listM123527n == null) {
            listM123527n = C41063f.m123527n();
        }
        List list2 = listM123527n;
        FilterType filterType = FilterType.MULTI_SELECT;
        String primary2 = field.getShoppingSortAndFilterCommonFields().getPrimary();
        String str = primary2 == null ? "" : primary2;
        String secondary2 = field.getShoppingSortAndFilterCommonFields().getSecondary();
        String str2 = secondary2 == null ? "" : secondary2;
        ShoppingMultiSelectionField.Expando aVarM275004c = field.getExpando();
        if (aVarM275004c != null && (shoppingSelectionExpandoM275008a = aVarM275004c.getShoppingSelectionExpando()) != null) {
            threshold = shoppingSelectionExpandoM275008a.getThreshold();
        }
        return new MultiSelectOptions(filterType, "", str, str2, list2, threshold);
    }

    private final RangeOptions getRangeOptions(ShoppingRangeField field, ShoppingRangeFilterOption option) {
        ClientSideAnalytics clientSideAnalytics;
        ClientSideAnalytics clientSideAnalytics2;
        ShoppingSortAndFilterOptionFields.Analytics analytics = option.getShoppingSortAndFilterOptionFields().getAnalytics();
        FilterAnalytics filterAnalytics = null;
        FilterAnalytics filterAnalytics2 = (analytics == null || (clientSideAnalytics2 = analytics.getClientSideAnalytics()) == null) ? null : FilterExtensionsKt.toFilterAnalytics(clientSideAnalytics2);
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        List<ShoppingRangeCharacteristics.Label> listM276381c = option.getCharacteristics().getShoppingRangeCharacteristics().m276381c();
        if (listM276381c != null) {
            for (ShoppingRangeCharacteristics.Label label : listM276381c) {
                linkedHashMap.put(Integer.valueOf(label.getValue()), label.getLabel());
            }
        }
        ShoppingSortAndFilterOptionFields shoppingSortAndFilterOptionFields = option.getShoppingSortAndFilterOptionFields();
        String id4 = shoppingSortAndFilterOptionFields.getId();
        int iM276383e = option.getCharacteristics().getShoppingRangeCharacteristics().m276383e();
        int iM276382d = option.getCharacteristics().getShoppingRangeCharacteristics().m276382d();
        int step = option.getCharacteristics().getShoppingRangeCharacteristics().getStep();
        String primary = field.getShoppingSortAndFilterCommonFields().getPrimary();
        if (primary == null) {
            primary = "";
        }
        String primary2 = shoppingSortAndFilterOptionFields.getPrimary();
        String secondary = shoppingSortAndFilterOptionFields.getSecondary();
        String str = secondary == null ? "" : secondary;
        ShoppingRangeFilterValue shoppingRangeFilterValue = new ShoppingRangeFilterValue(shoppingSortAndFilterOptionFields.getId(), option.getSelected());
        ShoppingSortAndFilterOptionFields.Analytics analytics2 = option.getShoppingSortAndFilterOptionFields().getAnalytics();
        if (analytics2 != null && (clientSideAnalytics = analytics2.getClientSideAnalytics()) != null) {
            filterAnalytics = FilterExtensionsKt.toFilterAnalytics(clientSideAnalytics);
        }
        return new RangeOptions(id4, primary, iM276383e, iM276382d, step, linkedHashMap, new Option(primary2, str, shoppingRangeFilterValue, false, true, true, filterAnalytics, null, null, false, null, 1928, null), filterAnalytics2);
    }

    private final SingleSelectOptions getSingleSelectOptions(ShoppingSelectionField field, String contentDescLabel) {
        List listM123527n;
        ShoppingSelectionExpando shoppingSelectionExpandoM275243a;
        List<ShoppingSelectionField.Option> listM275240d = field.m275240d();
        Integer threshold = null;
        if (listM275240d != null) {
            List<ShoppingSelectionField.Option> list = listM275240d;
            listM123527n = new ArrayList(C41064g.m123540y(list, 10));
            int i14 = 0;
            for (Object obj : list) {
                int i15 = i14 + 1;
                if (i14 < 0) {
                    C41063f.m123537x();
                }
                ShoppingSelectionField.Option bVar = (ShoppingSelectionField.Option) obj;
                ShoppingSortAndFilterOptionFields shoppingSortAndFilterOptionFields = bVar.getShoppingSelectableFilterOption().getShoppingSortAndFilterOptionFields();
                ShoppingSelectableFilterOption shoppingSelectableFilterOptionM275247c = bVar.getShoppingSelectableFilterOption();
                listM123527n.add(new Option(shoppingSortAndFilterOptionFields.getPrimary(), "", new ShoppingSortAndFilterValue(shoppingSortAndFilterOptionFields.getId(), shoppingSelectableFilterOptionM275247c.getValue()), false, !shoppingSelectableFilterOptionM275247c.getDisabled(), shoppingSelectableFilterOptionM275247c.getSelected(), FilterExtensionsKt.toFilterAnalytics(shoppingSelectableFilterOptionM275247c.getSelectAnalytics().getClientSideAnalytics()), null, null, i14 == 0, null, 1416, null));
                i14 = i15;
            }
        } else {
            listM123527n = null;
        }
        if (listM123527n == null) {
            listM123527n = C41063f.m123527n();
        }
        List list2 = listM123527n;
        String primary = field.getShoppingSortAndFilterCommonFields().getPrimary();
        if (primary == null) {
            primary = "";
        }
        String str = primary;
        ShoppingSelectionField.Expando aVarM275239c = field.getExpando();
        if (aVarM275239c != null && (shoppingSelectionExpandoM275243a = aVarM275239c.getShoppingSelectionExpando()) != null) {
            threshold = shoppingSelectionExpandoM275243a.getThreshold();
        }
        return new SingleSelectOptions("", str, list2, threshold, contentDescLabel);
    }

    private final FilterOptions getSortOptions(List<ShoppingSortAndFilters.SortSection> sections) {
        String str;
        List<ShoppingSortAndFilters.SortSection> list = sections;
        ArrayList arrayList = new ArrayList(C41064g.m123540y(list, 10));
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            ShoppingSortAndFilterSection shoppingSortAndFilterSection = ((ShoppingSortAndFilters.SortSection) it.next()).getShoppingSortAndFilterSection();
            List<ShoppingSortAndFilterSection.Field> listM275883c = shoppingSortAndFilterSection.m275883c();
            ArrayList arrayList2 = new ArrayList();
            Iterator<T> it4 = listM275883c.iterator();
            while (true) {
                str = "";
                if (!it4.hasNext()) {
                    break;
                }
                ShoppingSortAndFilterField shoppingSortAndFilterFieldM275888d = ((ShoppingSortAndFilterSection.Field) it4.next()).getShoppingSortAndFilterField();
                String strM275884d = shoppingSortAndFilterSection.getTitle();
                FilterOptions individualOption = getIndividualOption(shoppingSortAndFilterFieldM275888d, strM275884d != null ? strM275884d : "");
                if (individualOption != null) {
                    arrayList2.add(individualOption);
                }
            }
            String strM275884d2 = shoppingSortAndFilterSection.getTitle();
            if (strM275884d2 != null) {
                str = strM275884d2;
            }
            arrayList.add(new CompositeFilterOptions(str, arrayList2, null, null, 12, null));
        }
        return new CompositeFilterOptions("", arrayList, null, null, 12, null);
    }

    private final TextInputFilterOptions getTextInputField(ShoppingTextInputField shoppingTextInput) {
        TypeaheadInfo typeaheadInfoM276308a;
        ShoppingSortAndFilterAction shoppingSortAndFilterActionM276294a;
        oe3 actionType;
        String strM276282g = shoppingTextInput.getId();
        String strM276283h = shoppingTextInput.getLabel();
        String str = strM276283h == null ? "" : strM276283h;
        String strM276285j = shoppingTextInput.getPlaceholder();
        String str2 = strM276285j == null ? "" : strM276285j;
        ShoppingTextInputField.Action aVarM276278c = shoppingTextInput.getAction();
        FilterAction filterAction = (aVarM276278c == null || (shoppingSortAndFilterActionM276294a = aVarM276278c.getShoppingSortAndFilterAction()) == null || (actionType = shoppingSortAndFilterActionM276294a.getActionType()) == null) ? null : ShoppingCompositeFilterAdapterKt.toFilterAction(actionType);
        String strM276288m = shoppingTextInput.getSelected();
        String str3 = strM276288m == null ? "" : strM276288m;
        FilterAnalytics filterAnalytics = FilterExtensionsKt.toFilterAnalytics(shoppingTextInput.getAnalytics().getClientSideAnalytics());
        ShoppingTextInputField.TypeaheadInfo hVarM276292q = shoppingTextInput.getTypeaheadInfo();
        return new TextInputFilterOptions(strM276282g, str, str2, str3, filterAction, filterAnalytics, (hVarM276292q == null || (typeaheadInfoM276308a = hVarM276292q.getTypeaheadInfo()) == null) ? false : typeaheadInfoM276308a.getIsDestination());
    }

    private final boolean isSortSectionDataValid(List<ShoppingSortAndFilters.SortSection> sections) {
        List<ShoppingDropdownField.DropdownFilterOption> listM276413c;
        List<ShoppingSortAndFilters.SortSection> list = sections;
        if (list == null || list.isEmpty()) {
            return false;
        }
        List<ShoppingSortAndFilters.SortSection> list2 = sections;
        ArrayList arrayList = new ArrayList(C41064g.m123540y(list2, 10));
        Iterator<T> it = list2.iterator();
        boolean z14 = true;
        while (it.hasNext()) {
            ShoppingDropdownField shoppingDropdownField = ((ShoppingSortAndFilterSection.Field) CollectionsKt.m123304G0(CollectionsKt.m123355s0(((ShoppingSortAndFilters.SortSection) it.next()).getShoppingSortAndFilterSection().m275883c()))).getShoppingSortAndFilterField().getShoppingDropdownField();
            z14 = (shoppingDropdownField == null || (listM276413c = shoppingDropdownField.m276413c()) == null) ? true : !listM276413c.isEmpty();
            arrayList.add(Unit.f159932a);
        }
        return z14;
    }

    @Override // com.expedia.bookings.androidcommon.filters.adapter.CompositeFilterAdapter
    @NotNull
    public CompositeFilterOptions adapt(@NotNull ShoppingSortAndFilters filters) {
        ButtonDetails buttonDetails;
        ButtonDetails buttonDetails2;
        UiToolbar.Actions actions;
        UiToolbar.Primary primary;
        UiToolbar.Action action;
        ShoppingSortAndFilterAction.Analytics analytics;
        ShoppingSortAndFilterAction shoppingSortAndFilterAction;
        UiToolbar.Actions actions2;
        Intrinsics.checkNotNullParameter(filters, "filters");
        ArrayList arrayList = new ArrayList();
        List<ShoppingSortAndFilters.SortSection> listM275032i = filters.m275032i();
        if (isSortSectionDataValid(listM275032i)) {
            Intrinsics.m123812g(listM275032i);
            arrayList.add(getSortOptions(listM275032i));
        }
        List<ShoppingSortAndFilters.FilterSection> listM275028e = filters.m275028e();
        if (listM275028e != null && !listM275028e.isEmpty()) {
            arrayList.add(getFilterOptions(listM275028e));
        }
        ShoppingSortAndFilters.Toolbar toolbar = filters.getToolbar();
        UiToolbar uiToolbar = toolbar != null ? toolbar.getUiToolbar() : null;
        List<UiToolbar.Secondary> listM275318d = (uiToolbar == null || (actions2 = uiToolbar.getActions()) == null) ? null : actions2.m275318d();
        if (listM275318d == null) {
            listM275318d = C41063f.m123527n();
        }
        if (listM275318d.isEmpty()) {
            buttonDetails = null;
        } else {
            UiToolbar.Secondary secondary = listM275318d.get(0);
            String primary2 = secondary.getPrimary();
            String str = primary2 == null ? "" : primary2;
            UiToolbar.Action1 action2 = secondary.getAction();
            buttonDetails = new ButtonDetails(str, false, FilterExtensionsKt.toFilterAnalytics((action2 == null || (shoppingSortAndFilterAction = action2.getShoppingSortAndFilterAction()) == null) ? null : shoppingSortAndFilterAction.getAnalytics()), 2, null);
        }
        if (uiToolbar == null || (actions = uiToolbar.getActions()) == null || (primary = actions.getPrimary()) == null || (action = primary.getAction()) == null) {
            buttonDetails2 = null;
        } else {
            ShoppingSortAndFilterAction shoppingSortAndFilterAction2 = action.getShoppingSortAndFilterAction();
            buttonDetails2 = new ButtonDetails(null, false, (shoppingSortAndFilterAction2 == null || (analytics = shoppingSortAndFilterAction2.getAnalytics()) == null) ? null : FilterExtensionsKt.toFilterAnalytics(analytics), 3, null);
        }
        String primary3 = uiToolbar != null ? uiToolbar.getPrimary() : null;
        if (primary3 == null) {
            primary3 = "";
        }
        return new CompositeFilterOptions("", arrayList, new ToolbarDetails(primary3, buttonDetails, buttonDetails2), adapt(filters.getApplyAction()));
    }

    private final MultiSelectOptions getButtonMultiSelectOptions(ShoppingMultiSelectionStackedTileField field) {
        Icon icon;
        List<ShoppingMultiSelectionStackedTileField.TileMultiSelectionOption> listM275351e = field.m275351e();
        ArrayList arrayList = new ArrayList(C41064g.m123540y(listM275351e, 10));
        for (ShoppingMultiSelectionStackedTileField.TileMultiSelectionOption bVar : listM275351e) {
            ShoppingSelectableFilterOption shoppingSelectableFilterOptionM275357c = bVar.getShoppingSelectableFilterOption();
            ShoppingSortAndFilterOptionFields shoppingSortAndFilterOptionFields = bVar.getShoppingSelectableFilterOption().getShoppingSortAndFilterOptionFields();
            NamedDrawableFinder namedDrawableFinder = this.namedDrawableFinder;
            ShoppingSortAndFilterOptionFields.Icon icon2 = shoppingSortAndFilterOptionFields.getIcon();
            Integer iconDrawableIdFromName = namedDrawableFinder.getIconDrawableIdFromName((icon2 == null || (icon = icon2.getIcon()) == null) ? null : icon.getId());
            String primary = shoppingSortAndFilterOptionFields.getPrimary();
            String secondary = shoppingSortAndFilterOptionFields.getSecondary();
            arrayList.add(new Option(primary, secondary == null ? "" : secondary, new ShoppingSortAndFilterValue(shoppingSortAndFilterOptionFields.getId(), shoppingSelectableFilterOptionM275357c.getValue()), true, !bVar.getShoppingSelectableFilterOption().getDisabled(), shoppingSelectableFilterOptionM275357c.getSelected(), FilterExtensionsKt.toFilterAnalytics(shoppingSelectableFilterOptionM275357c.getSelectAnalytics().getClientSideAnalytics()), FilterExtensionsKt.toFilterAnalytics(shoppingSelectableFilterOptionM275357c.getDeselectAnalytics().getClientSideAnalytics()), iconDrawableIdFromName, false, null, 1536, null));
        }
        FilterType filterType = FilterType.BUTTON_MULTI_SELECT;
        String primary2 = field.getShoppingSortAndFilterCommonFields().getPrimary();
        return new MultiSelectOptions(filterType, "", primary2 == null ? "" : primary2, null, arrayList, 2, 8, null);
    }

    private final ButtonDetails adapt(ShoppingSortAndFilters.ApplyAction applyAction) {
        UiFloatingActionButton uiFloatingActionButton;
        ShoppingSortAndFilterAction shoppingSortAndFilterAction;
        ShoppingSortAndFilterAction.Analytics analytics;
        FilterAnalytics filterAnalytics = null;
        if (applyAction == null || (uiFloatingActionButton = applyAction.getUiFloatingActionButton()) == null) {
            return null;
        }
        String primary = uiFloatingActionButton.getPrimary();
        UiFloatingActionButton.Action action = uiFloatingActionButton.getAction();
        if (action != null && (shoppingSortAndFilterAction = action.getShoppingSortAndFilterAction()) != null && (analytics = shoppingSortAndFilterAction.getAnalytics()) != null) {
            filterAnalytics = FilterExtensionsKt.toFilterAnalytics(analytics);
        }
        return new ButtonDetails(primary, false, filterAnalytics, 2, null);
    }
}
