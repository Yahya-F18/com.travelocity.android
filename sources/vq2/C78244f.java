package vq2;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import ge.EgdsIconRating;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import jd3.EGDSTableHeader;
import kotlin.Metadata;
import kotlin.collections.C41064g;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import md0.d02;
import md0.e02;
import org.jetbrains.annotations.NotNull;
import p497oy.LodgingPriceSection;
import re.CompareCellContentFragment;
import re.CompareCellFragment;
import re.CompareMediaRowFragment;
import re.CompareRemoveRowFragment;
import re.CompareSectionFragment;
import re.CompareTextItemsFragment;
import re.CompareViewRowFragment;

/* compiled from: CompareProcessorM1.kt */
@Metadata(m122959d1 = {"\u0000\u009a\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003JQ\u0010\u000e\u001a\u00020\r2@\u0010\f\u001a<\u0012\u001b\u0012\u0019\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u0005¢\u0006\f\b\u0006\u0012\b\b\u0007\u0012\u0004\b\b(\b\u0012\u0013\u0012\u00110\t¢\u0006\f\b\u0006\u0012\b\b\u0007\u0012\u0004\b\b(\n\u0012\u0006\u0012\u0004\u0018\u00010\u000b0\u0004H\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ7\u0010\u0016\u001a\u00020\r2\u0016\u0010\u0013\u001a\u0012\u0012\u0004\u0012\u00020\u00110\u0010j\b\u0012\u0004\u0012\u00020\u0011`\u00122\u000e\u0010\u0015\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00140\u0005H\u0016¢\u0006\u0004\b\u0016\u0010\u0017J9\u0010\u001b\u001a\u00020\r2\u0016\u0010\u0018\u001a\u0012\u0012\u0004\u0012\u00020\u000b0\u0010j\b\u0012\u0004\u0012\u00020\u000b`\u00122\u0010\u0010\u001a\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0019\u0018\u00010\u0005H\u0016¢\u0006\u0004\b\u001b\u0010\u0017J9\u0010\u001e\u001a\u00020\r2\u0016\u0010\u0018\u001a\u0012\u0012\u0004\u0012\u00020\u000b0\u0010j\b\u0012\u0004\u0012\u00020\u000b`\u00122\u0010\u0010\u001d\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u001c\u0018\u00010\u0005H\u0016¢\u0006\u0004\b\u001e\u0010\u0017J9\u0010!\u001a\u00020\r2\u0016\u0010\u0018\u001a\u0012\u0012\u0004\u0012\u00020\u000b0\u0010j\b\u0012\u0004\u0012\u00020\u000b`\u00122\u0010\u0010 \u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u001f\u0018\u00010\u0005H\u0016¢\u0006\u0004\b!\u0010\u0017J9\u0010$\u001a\u00020\r2\u0016\u0010\u0018\u001a\u0012\u0012\u0004\u0012\u00020\u000b0\u0010j\b\u0012\u0004\u0012\u00020\u000b`\u00122\u0010\u0010#\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\"\u0018\u00010\u0005H\u0016¢\u0006\u0004\b$\u0010\u0017J9\u0010%\u001a\u00020\r2\u0016\u0010\u0018\u001a\u0012\u0012\u0004\u0012\u00020\u000b0\u0010j\b\u0012\u0004\u0012\u00020\u000b`\u00122\u0010\u0010\u001d\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u001c\u0018\u00010\u0005H\u0016¢\u0006\u0004\b%\u0010\u0017J]\u0010&\u001a\u00020\r2\u0016\u0010\u0018\u001a\u0012\u0012\u0004\u0012\u00020\u000b0\u0010j\b\u0012\u0004\u0012\u00020\u000b`\u00122\u0010\u0010\u001d\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u001c\u0018\u00010\u00052\u0010\u0010 \u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u001f\u0018\u00010\u00052\u0010\u0010#\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\"\u0018\u00010\u0005H\u0016¢\u0006\u0004\b&\u0010'J+\u0010-\u001a\u0004\u0018\u00010,2\u0010\u0010)\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010(\u0018\u00010\u00052\u0006\u0010+\u001a\u00020*H\u0002¢\u0006\u0004\b-\u0010.J+\u00100\u001a\u0004\u0018\u00010/2\u0010\u0010)\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u001f\u0018\u00010\u00052\u0006\u0010+\u001a\u00020*H\u0002¢\u0006\u0004\b0\u00101J+\u00103\u001a\u0004\u0018\u0001022\u0010\u0010)\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\"\u0018\u00010\u00052\u0006\u0010+\u001a\u00020*H\u0002¢\u0006\u0004\b3\u00104J+\u00106\u001a\u0004\u0018\u0001052\u0010\u0010)\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010(\u0018\u00010\u00052\u0006\u0010+\u001a\u00020*H\u0002¢\u0006\u0004\b6\u00107J+\u00109\u001a\u0004\u0018\u0001082\u0010\u0010)\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010(\u0018\u00010\u00052\u0006\u0010+\u001a\u00020*H\u0002¢\u0006\u0004\b9\u0010:R\\\u0010\f\u001a<\u0012\u001b\u0012\u0019\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u0005¢\u0006\f\b\u0006\u0012\b\b\u0007\u0012\u0004\b\b(\b\u0012\u0013\u0012\u00110\t¢\u0006\f\b\u0006\u0012\b\b\u0007\u0012\u0004\b\b(\n\u0012\u0006\u0012\u0004\u0018\u00010\u000b0\u00048\u0006@\u0006X\u0086.¢\u0006\u0012\n\u0004\b-\u0010;\u001a\u0004\b<\u0010=\"\u0004\b>\u0010\u000f¨\u0006?"}, m122960d2 = {"Lvq2/f;", "", "<init>", "()V", "Lkotlin/Function2;", "", "Lkotlin/ParameterName;", "name", "cells", "Lmd0/e02;", "theme", "Lvq2/a;", "generateTableSource", "", "g", "(Lkotlin/jvm/functions/Function2;)V", "Ljava/util/ArrayList;", "Ljd3/k;", "Lkotlin/collections/ArrayList;", "tableHeaders", "", "accessibilityHeaderRow", "h", "(Ljava/util/ArrayList;Ljava/util/List;)V", "source", "Lre/wi$d;", "mediaRow", "l", "Lre/wi$b;", "compareRows", "i", "Lre/wi$f;", "viewRow", "n", "Lre/wi$e;", "removeRow", "m", "k", "j", "(Ljava/util/ArrayList;Ljava/util/List;Ljava/util/List;Ljava/util/List;)V", "Lre/wi$a;", "row", "", "columnIndex", "Loy/v8;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Ljava/util/List;I)Loy/v8;", "Lre/jj;", "e", "(Ljava/util/List;I)Lre/jj;", "Lre/ti;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Ljava/util/List;I)Lre/ti;", "Lre/ej;", "d", "(Ljava/util/List;I)Lre/ej;", "Lge/i4;", "b", "(Ljava/util/List;I)Lge/i4;", "Lkotlin/jvm/functions/Function2;", PhoneLaunchActivity.TAG, "()Lkotlin/jvm/functions/Function2;", "o", "shopping-compare_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: vq2.f */
/* loaded from: classes2.dex */
public final class C78244f {

    /* renamed from: a, reason: from kotlin metadata */
    public Function2<? super List<? extends Object>, ? super e02, CompareDataSource> generateTableSource;

    /* renamed from: a */
    public final LodgingPriceSection m245768a(List<CompareSectionFragment.Cell> row, int columnIndex) {
        CompareSectionFragment.Cell cell;
        CompareCellFragment compareCellFragment;
        CompareCellFragment.Content content;
        CompareCellContentFragment compareCellContentFragment;
        if (row == null || (cell = (CompareSectionFragment.Cell) CollectionsKt.m123365x0(row, columnIndex)) == null || (compareCellFragment = cell.getCompareCellFragment()) == null || (content = compareCellFragment.getContent()) == null || (compareCellContentFragment = content.getCompareCellContentFragment()) == null) {
            return null;
        }
        return compareCellContentFragment.getLodgingPriceSection();
    }

    /* renamed from: b */
    public final EgdsIconRating m245769b(List<CompareSectionFragment.Cell> row, int columnIndex) {
        CompareSectionFragment.Cell cell;
        CompareCellFragment compareCellFragment;
        CompareCellFragment.Content content;
        CompareCellContentFragment compareCellContentFragment;
        if (row == null || (cell = (CompareSectionFragment.Cell) CollectionsKt.m123365x0(row, columnIndex)) == null || (compareCellFragment = cell.getCompareCellFragment()) == null || (content = compareCellFragment.getContent()) == null || (compareCellContentFragment = content.getCompareCellContentFragment()) == null) {
            return null;
        }
        return compareCellContentFragment.getEgdsIconRating();
    }

    /* renamed from: c */
    public final CompareRemoveRowFragment m245770c(List<CompareSectionFragment.RemoveRow> row, int columnIndex) {
        CompareSectionFragment.RemoveRow removeRow;
        if (row == null || (removeRow = (CompareSectionFragment.RemoveRow) CollectionsKt.m123365x0(row, columnIndex)) == null) {
            return null;
        }
        return removeRow.getCompareRemoveRowFragment();
    }

    /* renamed from: d */
    public final CompareTextItemsFragment m245771d(List<CompareSectionFragment.Cell> row, int columnIndex) {
        CompareSectionFragment.Cell cell;
        CompareCellFragment compareCellFragment;
        CompareCellFragment.Content content;
        CompareCellContentFragment compareCellContentFragment;
        if (row == null || (cell = (CompareSectionFragment.Cell) CollectionsKt.m123365x0(row, columnIndex)) == null || (compareCellFragment = cell.getCompareCellFragment()) == null || (content = compareCellFragment.getContent()) == null || (compareCellContentFragment = content.getCompareCellContentFragment()) == null) {
            return null;
        }
        return compareCellContentFragment.getCompareTextItemsFragment();
    }

    /* renamed from: e */
    public final CompareViewRowFragment m245772e(List<CompareSectionFragment.ViewRow> row, int columnIndex) {
        CompareSectionFragment.ViewRow viewRow;
        if (row == null || (viewRow = (CompareSectionFragment.ViewRow) CollectionsKt.m123365x0(row, columnIndex)) == null) {
            return null;
        }
        return viewRow.getCompareViewRowFragment();
    }

    @NotNull
    /* renamed from: f */
    public final Function2<List<? extends Object>, e02, CompareDataSource> m245773f() {
        Function2 function2 = this.generateTableSource;
        if (function2 != null) {
            return function2;
        }
        Intrinsics.m123828w("generateTableSource");
        return null;
    }

    /* renamed from: g */
    public void m245774g(@NotNull Function2<? super List<? extends Object>, ? super e02, CompareDataSource> generateTableSource) {
        Intrinsics.checkNotNullParameter(generateTableSource, "generateTableSource");
        m245782o(generateTableSource);
    }

    /* renamed from: h */
    public void m245775h(@NotNull ArrayList<EGDSTableHeader> tableHeaders, @NotNull List<String> accessibilityHeaderRow) {
        Intrinsics.checkNotNullParameter(tableHeaders, "tableHeaders");
        Intrinsics.checkNotNullParameter(accessibilityHeaderRow, "accessibilityHeaderRow");
        List<String> list = accessibilityHeaderRow;
        ArrayList arrayList = new ArrayList(C41064g.m123540y(list, 10));
        for (String str : list) {
            if (str == null) {
                str = "";
            }
            arrayList.add(new EGDSTableHeader(str, null, 2, null));
        }
        tableHeaders.addAll(arrayList);
    }

    /* renamed from: i */
    public void m245776i(@NotNull ArrayList<CompareDataSource> source, List<CompareSectionFragment.CompareRow> compareRows) {
        e02 theme;
        List<CompareSectionFragment.Cell> listM203689a;
        CompareCellFragment compareCellFragment;
        CompareCellFragment.Content content;
        CompareCellContentFragment compareCellContentFragment;
        Intrinsics.checkNotNullParameter(source, "source");
        if (compareRows != null) {
            for (CompareSectionFragment.CompareRow compareRow : compareRows) {
                if ((compareRow != null ? compareRow.getSection() : null) == null || Intrinsics.m123810e(compareRow.getSection().getRawValue(), EnumC78247i.f320542f.getValue())) {
                    ArrayList arrayList = new ArrayList();
                    if (compareRow != null && (listM203689a = compareRow.m203689a()) != null) {
                        for (CompareSectionFragment.Cell cell : listM203689a) {
                            if (cell != null && (compareCellFragment = cell.getCompareCellFragment()) != null && (content = compareCellFragment.getContent()) != null && (compareCellContentFragment = content.getCompareCellContentFragment()) != null) {
                                arrayList.add(compareCellContentFragment);
                            }
                        }
                    }
                    if (compareRow == null || (theme = compareRow.getTheme()) == null) {
                        theme = e02.f190140i;
                    }
                    CompareDataSource compareDataSourceInvoke = m245773f().invoke(arrayList, theme);
                    if (compareDataSourceInvoke != null) {
                        source.add(compareDataSourceInvoke);
                    }
                }
            }
        }
    }

    /* renamed from: j */
    public void m245777j(@NotNull ArrayList<CompareDataSource> source, List<CompareSectionFragment.CompareRow> compareRows, List<CompareSectionFragment.ViewRow> viewRow, List<CompareSectionFragment.RemoveRow> removeRow) {
        Integer numValueOf;
        List<CompareSectionFragment.Cell> listM203689a;
        List<CompareSectionFragment.Cell> listM203689a2;
        LodgingPriceSection lodgingPriceSectionM245768a;
        d02 section;
        Intrinsics.checkNotNullParameter(source, "source");
        if (compareRows == null) {
            return;
        }
        List<CompareSectionFragment.CompareRow> list = compareRows;
        ArrayList arrayList = new ArrayList();
        Iterator<T> it = list.iterator();
        while (true) {
            String rawValue = null;
            if (!it.hasNext()) {
                break;
            }
            Object next = it.next();
            CompareSectionFragment.CompareRow compareRow = (CompareSectionFragment.CompareRow) next;
            if (compareRow != null && (section = compareRow.getSection()) != null) {
                rawValue = section.getRawValue();
            }
            if (Intrinsics.m123810e(rawValue, EnumC78247i.f320543g.getValue())) {
                arrayList.add(next);
            }
        }
        ArrayList arrayList2 = new ArrayList();
        Iterator<T> it4 = list.iterator();
        if (it4.hasNext()) {
            CompareSectionFragment.CompareRow compareRow2 = (CompareSectionFragment.CompareRow) it4.next();
            numValueOf = Integer.valueOf((compareRow2 == null || (listM203689a2 = compareRow2.m203689a()) == null) ? 0 : listM203689a2.size());
            while (it4.hasNext()) {
                CompareSectionFragment.CompareRow compareRow3 = (CompareSectionFragment.CompareRow) it4.next();
                Integer numValueOf2 = Integer.valueOf((compareRow3 == null || (listM203689a = compareRow3.m203689a()) == null) ? 0 : listM203689a.size());
                if (numValueOf.compareTo(numValueOf2) < 0) {
                    numValueOf = numValueOf2;
                }
            }
        } else {
            numValueOf = null;
        }
        int iIntValue = numValueOf != null ? numValueOf.intValue() : 0;
        for (int i14 = 0; i14 < iIntValue; i14++) {
            Iterator it5 = arrayList.iterator();
            while (true) {
                if (!it5.hasNext()) {
                    lodgingPriceSectionM245768a = null;
                    break;
                }
                CompareSectionFragment.CompareRow compareRow4 = (CompareSectionFragment.CompareRow) it5.next();
                lodgingPriceSectionM245768a = m245768a(compareRow4 != null ? compareRow4.m203689a() : null, i14);
                if (lodgingPriceSectionM245768a != null) {
                    break;
                }
            }
            CompareViewRowFragment compareViewRowFragmentM245772e = m245772e(viewRow, i14);
            CompareRemoveRowFragment compareRemoveRowFragmentM245770c = m245770c(removeRow, i14);
            if (lodgingPriceSectionM245768a != null && compareViewRowFragmentM245772e != null && compareRemoveRowFragmentM245770c != null) {
                arrayList2.add(new C78248j(lodgingPriceSectionM245768a, compareViewRowFragmentM245772e, compareRemoveRowFragmentM245770c));
            }
        }
        CompareDataSource compareDataSourceInvoke = m245773f().invoke(arrayList2, e02.f190138g);
        if (compareDataSourceInvoke != null) {
            source.add(compareDataSourceInvoke);
        }
    }

    /* renamed from: k */
    public void m245778k(@NotNull ArrayList<CompareDataSource> source, List<CompareSectionFragment.CompareRow> compareRows) {
        Integer numValueOf;
        List<CompareSectionFragment.Cell> listM203689a;
        List<CompareSectionFragment.Cell> listM203689a2;
        CompareTextItemsFragment compareTextItemsFragmentM245771d;
        EgdsIconRating egdsIconRatingM245769b;
        d02 section;
        Intrinsics.checkNotNullParameter(source, "source");
        if (compareRows == null) {
            return;
        }
        List<CompareSectionFragment.CompareRow> list = compareRows;
        ArrayList arrayList = new ArrayList();
        Iterator<T> it = list.iterator();
        while (true) {
            String rawValue = null;
            if (!it.hasNext()) {
                break;
            }
            Object next = it.next();
            CompareSectionFragment.CompareRow compareRow = (CompareSectionFragment.CompareRow) next;
            if (compareRow != null && (section = compareRow.getSection()) != null) {
                rawValue = section.getRawValue();
            }
            if (Intrinsics.m123810e(rawValue, EnumC78247i.f320541e.getValue())) {
                arrayList.add(next);
            }
        }
        ArrayList arrayList2 = new ArrayList();
        Iterator<T> it4 = list.iterator();
        if (it4.hasNext()) {
            CompareSectionFragment.CompareRow compareRow2 = (CompareSectionFragment.CompareRow) it4.next();
            numValueOf = Integer.valueOf((compareRow2 == null || (listM203689a2 = compareRow2.m203689a()) == null) ? 0 : listM203689a2.size());
            while (it4.hasNext()) {
                CompareSectionFragment.CompareRow compareRow3 = (CompareSectionFragment.CompareRow) it4.next();
                Integer numValueOf2 = Integer.valueOf((compareRow3 == null || (listM203689a = compareRow3.m203689a()) == null) ? 0 : listM203689a.size());
                if (numValueOf.compareTo(numValueOf2) < 0) {
                    numValueOf = numValueOf2;
                }
            }
        } else {
            numValueOf = null;
        }
        int iIntValue = numValueOf != null ? numValueOf.intValue() : 0;
        for (int i14 = 0; i14 < iIntValue; i14++) {
            Iterator it5 = arrayList.iterator();
            while (true) {
                if (!it5.hasNext()) {
                    compareTextItemsFragmentM245771d = null;
                    break;
                }
                CompareSectionFragment.CompareRow compareRow4 = (CompareSectionFragment.CompareRow) it5.next();
                compareTextItemsFragmentM245771d = m245771d(compareRow4 != null ? compareRow4.m203689a() : null, i14);
                if (compareTextItemsFragmentM245771d != null) {
                    break;
                }
            }
            Iterator<T> it6 = list.iterator();
            while (true) {
                if (!it6.hasNext()) {
                    egdsIconRatingM245769b = null;
                    break;
                }
                CompareSectionFragment.CompareRow compareRow5 = (CompareSectionFragment.CompareRow) it6.next();
                egdsIconRatingM245769b = m245769b(compareRow5 != null ? compareRow5.m203689a() : null, i14);
                if (egdsIconRatingM245769b != null) {
                    break;
                }
            }
            if (compareTextItemsFragmentM245771d != null && egdsIconRatingM245769b != null) {
                arrayList2.add(new TableHeaderDataSource(compareTextItemsFragmentM245771d, egdsIconRatingM245769b));
            }
        }
        CompareDataSource compareDataSourceInvoke = m245773f().invoke(arrayList2, e02.f190140i);
        if (compareDataSourceInvoke != null) {
            source.add(compareDataSourceInvoke);
        }
    }

    /* renamed from: l */
    public void m245779l(@NotNull ArrayList<CompareDataSource> source, List<CompareSectionFragment.MediaRow> mediaRow) {
        CompareMediaRowFragment compareMediaRowFragment;
        Intrinsics.checkNotNullParameter(source, "source");
        ArrayList arrayList = new ArrayList();
        if (mediaRow != null) {
            for (CompareSectionFragment.MediaRow mediaRow2 : mediaRow) {
                if (mediaRow2 != null && (compareMediaRowFragment = mediaRow2.getCompareMediaRowFragment()) != null) {
                    arrayList.add(compareMediaRowFragment);
                }
            }
        }
        CompareDataSource compareDataSourceInvoke = m245773f().invoke(arrayList, e02.f190140i);
        if (compareDataSourceInvoke != null) {
            source.add(compareDataSourceInvoke);
        }
    }

    /* renamed from: m */
    public void m245780m(@NotNull ArrayList<CompareDataSource> source, List<CompareSectionFragment.RemoveRow> removeRow) {
        CompareRemoveRowFragment compareRemoveRowFragment;
        Intrinsics.checkNotNullParameter(source, "source");
        ArrayList arrayList = new ArrayList();
        if (removeRow != null) {
            for (CompareSectionFragment.RemoveRow removeRow2 : removeRow) {
                if (removeRow2 != null && (compareRemoveRowFragment = removeRow2.getCompareRemoveRowFragment()) != null) {
                    arrayList.add(compareRemoveRowFragment);
                }
            }
        }
        CompareDataSource compareDataSourceInvoke = m245773f().invoke(arrayList, e02.f190140i);
        if (compareDataSourceInvoke != null) {
            source.add(compareDataSourceInvoke);
        }
    }

    /* renamed from: n */
    public void m245781n(@NotNull ArrayList<CompareDataSource> source, List<CompareSectionFragment.ViewRow> viewRow) {
        CompareViewRowFragment compareViewRowFragment;
        Intrinsics.checkNotNullParameter(source, "source");
        ArrayList arrayList = new ArrayList();
        if (viewRow != null) {
            for (CompareSectionFragment.ViewRow viewRow2 : viewRow) {
                if (viewRow2 != null && (compareViewRowFragment = viewRow2.getCompareViewRowFragment()) != null) {
                    arrayList.add(compareViewRowFragment);
                }
            }
        }
        CompareDataSource compareDataSourceInvoke = m245773f().invoke(arrayList, e02.f190140i);
        if (compareDataSourceInvoke != null) {
            source.add(compareDataSourceInvoke);
        }
    }

    /* renamed from: o */
    public final void m245782o(@NotNull Function2<? super List<? extends Object>, ? super e02, CompareDataSource> function2) {
        Intrinsics.checkNotNullParameter(function2, "<set-?>");
        this.generateTableSource = function2;
    }
}
