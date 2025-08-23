package jk1;

import androidx.view.AbstractC4086d1;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.bookingservicing.changeBooking.flight.utils.UrlParamsAndKeys;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.egds.tokens.C18515R;
import com.expediagroup.p150ui.platform.mojo.protocol.model.PillElement;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import kotlin.C53513x2;
import kotlin.InterfaceC53449i1;
import kotlin.Metadata;
import kotlin.collections.C41062e;
import kotlin.collections.C41063f;
import kotlin.collections.C41064g;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.Regex;
import kotlin.text.StringsKt;
import md0.EnumC47762fb;
import od3.EGDSTypeaheadDefaultAttributes;
import od3.EGDSTypeaheadList;
import od3.EGDSTypeaheadListItem;
import od3.EmptyResultAttributes;
import org.jetbrains.annotations.NotNull;
import p237fc.AffiliatesTravelShopDestinationData;
import p237fc.AffiliatesTypeaheadClientSideSearchableSource;
import p237fc.AffiliatesTypeaheadSelectableBasicOption;
import p237fc.AffiliatesTypeaheadSelectableOptionData;

/* compiled from: AffiliateTravellerDestinationFilterViewmodel.kt */
@Metadata(m122959d1 = {"\u0000Z\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0017\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010%\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0001\u0018\u0000 I2\u00020\u0001:\u0001JB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u001b\u0010\b\u001a\u00020\u00072\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\b\u0010\tJ\u0015\u0010\f\u001a\u00020\u00072\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\f\u0010\rJ\u0015\u0010\u000f\u001a\u00020\u00072\u0006\u0010\u000e\u001a\u00020\n¢\u0006\u0004\b\u000f\u0010\rJ\u0015\u0010\u0011\u001a\u00020\u00072\u0006\u0010\u0010\u001a\u00020\n¢\u0006\u0004\b\u0011\u0010\rJ\u0015\u0010\u0014\u001a\u00020\u00072\u0006\u0010\u0013\u001a\u00020\u0012¢\u0006\u0004\b\u0014\u0010\u0015J\u0015\u0010\u0017\u001a\u00020\u00072\u0006\u0010\u0016\u001a\u00020\n¢\u0006\u0004\b\u0017\u0010\rJ\u0015\u0010\u0019\u001a\u00020\u00072\u0006\u0010\u0018\u001a\u00020\n¢\u0006\u0004\b\u0019\u0010\rJ\u0017\u0010\u001a\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u0016\u001a\u00020\n¢\u0006\u0004\b\u001a\u0010\u001bJ\r\u0010\u001c\u001a\u00020\u0007¢\u0006\u0004\b\u001c\u0010\u0003J\r\u0010\u001d\u001a\u00020\u0007¢\u0006\u0004\b\u001d\u0010\u0003J\r\u0010\u001e\u001a\u00020\u0007¢\u0006\u0004\b\u001e\u0010\u0003J\r\u0010\u001f\u001a\u00020\u0007¢\u0006\u0004\b\u001f\u0010\u0003J\r\u0010 \u001a\u00020\u0007¢\u0006\u0004\b \u0010\u0003J\u000f\u0010\"\u001a\u00020!H\u0002¢\u0006\u0004\b\"\u0010#J\u000f\u0010$\u001a\u00020\u0007H\u0002¢\u0006\u0004\b$\u0010\u0003R\u001d\u0010+\u001a\b\u0012\u0004\u0012\u00020&0%8\u0006¢\u0006\f\n\u0004\b'\u0010(\u001a\u0004\b)\u0010*R#\u0010.\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020!0\u00040%8\u0006¢\u0006\f\n\u0004\b,\u0010(\u001a\u0004\b-\u0010*R\u001d\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020&0%8\u0006¢\u0006\f\n\u0004\b/\u0010(\u001a\u0004\b0\u0010*R\u001f\u00103\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\n0%8\u0006¢\u0006\f\n\u0004\b1\u0010(\u001a\u0004\b2\u0010*R\u001c\u00106\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b4\u00105R\u0018\u0010\u000b\u001a\u0004\u0018\u00010\n8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b7\u00108R\u0018\u0010\u000e\u001a\u0004\u0018\u00010\n8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b9\u00108R\u0018\u0010\u0010\u001a\u0004\u0018\u00010\n8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b:\u00108R\u0016\u0010\u0013\u001a\u00020\u00128\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b;\u0010<R\u0016\u0010\u0016\u001a\u00020\n8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b=\u00108R\u001e\u0010@\u001a\n\u0012\u0004\u0012\u00020>\u0018\u00010\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b?\u00105R \u0010D\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u00050A8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bB\u0010CR\u0011\u0010H\u001a\u00020E8F¢\u0006\u0006\u001a\u0004\bF\u0010G¨\u0006K"}, m122960d2 = {"Ljk1/o;", "Landroidx/lifecycle/d1;", "<init>", "()V", "", "Lfc/i4$a;", UrlParamsAndKeys.optionsParam, "", "A3", "(Ljava/util/List;)V", "", PillElement.JSON_PROPERTY_LABEL, "y3", "(Ljava/lang/String;)V", "placeHolder", "B3", "emptyResultsPlaceHolder", "x3", "", "maxCount", "z3", "(I)V", "title", "C3", "input", "F3", "q3", "(Ljava/lang/String;)Lfc/i4$a;", "E3", "v3", "w3", "showLoading", "u3", "Lod3/d;", "o3", "()Lod3/d;", "D3", "Ln0/i1;", "", "d", "Ln0/i1;", "s3", "()Ln0/i1;", "showTypeahead", "e", "t3", "typeaheadLists", PhoneLaunchActivity.TAG, "r3", "g", "getInputValue", "inputValue", "h", "Ljava/util/List;", "originalOptions", "i", "Ljava/lang/String;", "j", "k", "l", "I", "m", "Lod3/e;", "n", "popularDestinations", "", "o", "Ljava/util/Map;", "titleToOptionMap", "Lod3/b;", "p3", "()Lod3/b;", "defaultAttributes", "p", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "affiliate_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: jk1.o */
/* loaded from: classes18.dex */
public final class C37032o extends AbstractC4086d1 {

    /* renamed from: q */
    public static final int f142074q = 8;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC53449i1<Boolean> showTypeahead;

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC53449i1<List<EGDSTypeaheadList>> typeaheadLists;

    /* renamed from: f, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC53449i1<Boolean> showLoading;

    /* renamed from: g, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC53449i1<String> inputValue;

    /* renamed from: h, reason: from kotlin metadata */
    @NotNull
    public List<AffiliatesTypeaheadClientSideSearchableSource.Option> originalOptions;

    /* renamed from: i, reason: from kotlin metadata */
    public String label;

    /* renamed from: j, reason: from kotlin metadata */
    public String placeHolder;

    /* renamed from: k, reason: from kotlin metadata */
    public String emptyResultsPlaceHolder;

    /* renamed from: l, reason: from kotlin metadata */
    public int maxCount;

    /* renamed from: m, reason: from kotlin metadata */
    @NotNull
    public String title;

    /* renamed from: n, reason: from kotlin metadata */
    public List<EGDSTypeaheadListItem> popularDestinations;

    /* renamed from: o, reason: from kotlin metadata */
    @NotNull
    public final Map<String, AffiliatesTypeaheadClientSideSearchableSource.Option> titleToOptionMap;

    public C37032o() {
        Boolean bool = Boolean.FALSE;
        this.showTypeahead = C53513x2.m167685f(bool, null, 2, null);
        this.typeaheadLists = C53513x2.m167685f(C41063f.m123527n(), null, 2, null);
        this.showLoading = C53513x2.m167685f(bool, null, 2, null);
        this.inputValue = C53513x2.m167685f(null, null, 2, null);
        this.originalOptions = C41063f.m123527n();
        this.maxCount = 4;
        this.title = "Popular Destinations";
        this.titleToOptionMap = new LinkedHashMap();
    }

    /* renamed from: A3 */
    public final void m110620A3(@NotNull List<AffiliatesTypeaheadClientSideSearchableSource.Option> options) {
        Intrinsics.checkNotNullParameter(options, "options");
        this.originalOptions = options;
    }

    /* renamed from: B3 */
    public final void m110621B3(@NotNull String placeHolder) {
        Intrinsics.checkNotNullParameter(placeHolder, "placeHolder");
        this.placeHolder = placeHolder;
    }

    /* renamed from: C3 */
    public final void m110622C3(@NotNull String title) {
        Intrinsics.checkNotNullParameter(title, "title");
        this.title = title;
    }

    /* renamed from: D3 */
    public final void m110623D3() {
        if (this.popularDestinations == null) {
            this.popularDestinations = CollectionsKt.m123336i1(m110626o3().m179181f(), this.maxCount);
        }
        this.titleToOptionMap.clear();
        List<EGDSTypeaheadListItem> list = this.popularDestinations;
        if (list != null) {
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                String text = ((EGDSTypeaheadListItem) it.next()).getText();
                for (AffiliatesTypeaheadClientSideSearchableSource.Option option : this.originalOptions) {
                    AffiliatesTypeaheadSelectableBasicOption affiliatesTypeaheadSelectableBasicOption = option.getAffiliatesTypeaheadSelectableOption().getAffiliatesTypeaheadSelectableBasicOption();
                    if (Intrinsics.m123810e(affiliatesTypeaheadSelectableBasicOption != null ? affiliatesTypeaheadSelectableBasicOption.getTitle() : null, text)) {
                        this.titleToOptionMap.put(text, option);
                    }
                }
            }
        }
        InterfaceC53449i1<List<EGDSTypeaheadList>> interfaceC53449i1 = this.typeaheadLists;
        List<EGDSTypeaheadListItem> list2 = this.popularDestinations;
        Intrinsics.m123812g(list2);
        interfaceC53449i1.setValue(C41062e.m123518e(new EGDSTypeaheadList("Popular Destinations", list2, C18515R.drawable.icon__place, null, "Location Icon", 8, null)));
    }

    /* renamed from: E3 */
    public final void m110624E3() {
        this.showTypeahead.setValue(Boolean.TRUE);
        String value = this.inputValue.getValue();
        if (value == null || StringsKt.m130339n0(value)) {
            m110623D3();
        }
    }

    /* renamed from: F3 */
    public final void m110625F3(@NotNull String input) {
        EGDSTypeaheadListItem eGDSTypeaheadListItem;
        Collection collectionM123527n;
        String matchedSearchTerm;
        List listSplit$default;
        Intrinsics.checkNotNullParameter(input, "input");
        if (StringsKt.m130352t1(input).toString().length() < 3) {
            this.typeaheadLists.setValue(C41063f.m123527n());
            m110623D3();
            return;
        }
        String lowerCase = StringsKt.m130352t1(input).toString().toLowerCase(Locale.ROOT);
        Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
        List<String> listM130255j = new Regex("\\s+").m130255j(lowerCase, 0);
        this.titleToOptionMap.clear();
        List<AffiliatesTypeaheadClientSideSearchableSource.Option> list = this.originalOptions;
        ArrayList<AffiliatesTypeaheadClientSideSearchableSource.Option> arrayList = new ArrayList();
        for (Object obj : list) {
            AffiliatesTypeaheadSelectableBasicOption affiliatesTypeaheadSelectableBasicOption = ((AffiliatesTypeaheadClientSideSearchableSource.Option) obj).getAffiliatesTypeaheadSelectableOption().getAffiliatesTypeaheadSelectableBasicOption();
            if (affiliatesTypeaheadSelectableBasicOption == null || (matchedSearchTerm = affiliatesTypeaheadSelectableBasicOption.getMatchedSearchTerm()) == null || (listSplit$default = StringsKt.split$default(matchedSearchTerm, new String[]{"|"}, false, 0, 6, null)) == null) {
                collectionM123527n = C41063f.m123527n();
            } else {
                List list2 = listSplit$default;
                collectionM123527n = new ArrayList(C41064g.m123540y(list2, 10));
                Iterator it = list2.iterator();
                while (it.hasNext()) {
                    String lowerCase2 = StringsKt.m130352t1((String) it.next()).toString().toLowerCase(Locale.ROOT);
                    Intrinsics.checkNotNullExpressionValue(lowerCase2, "toLowerCase(...)");
                    collectionM123527n.add(lowerCase2);
                }
            }
            List<String> list3 = listM130255j;
            if (!(list3 instanceof Collection) || !list3.isEmpty()) {
                for (String str : list3) {
                    Collection collection = collectionM123527n;
                    if (!(collection instanceof Collection) || !collection.isEmpty()) {
                        Iterator it4 = collection.iterator();
                        while (it4.hasNext()) {
                            if (StringsKt.m130301U((String) it4.next(), str, false, 2, null)) {
                                break;
                            }
                        }
                    }
                }
            }
            arrayList.add(obj);
        }
        ArrayList arrayList2 = new ArrayList();
        for (AffiliatesTypeaheadClientSideSearchableSource.Option option : arrayList) {
            AffiliatesTypeaheadSelectableBasicOption affiliatesTypeaheadSelectableBasicOption2 = option.getAffiliatesTypeaheadSelectableOption().getAffiliatesTypeaheadSelectableBasicOption();
            if (affiliatesTypeaheadSelectableBasicOption2 != null) {
                String title = affiliatesTypeaheadSelectableBasicOption2.getTitle();
                this.titleToOptionMap.put(title, option);
                String subTitle = affiliatesTypeaheadSelectableBasicOption2.getSubTitle();
                if (subTitle == null) {
                    subTitle = "";
                }
                eGDSTypeaheadListItem = new EGDSTypeaheadListItem(title, subTitle, C41063f.m123527n());
            } else {
                eGDSTypeaheadListItem = null;
            }
            if (eGDSTypeaheadListItem != null) {
                arrayList2.add(eGDSTypeaheadListItem);
            }
        }
        this.typeaheadLists.setValue(C41062e.m123518e(new EGDSTypeaheadList(null, arrayList2, C18515R.drawable.icon__place, null, null, 8, null)));
    }

    @NotNull
    public final InterfaceC53449i1<String> getInputValue() {
        return this.inputValue;
    }

    /* renamed from: o3 */
    public final EGDSTypeaheadList m110626o3() {
        EGDSTypeaheadListItem eGDSTypeaheadListItem;
        AffiliatesTypeaheadSelectableBasicOption.Data data;
        AffiliatesTypeaheadSelectableOptionData affiliatesTypeaheadSelectableOptionData;
        AffiliatesTravelShopDestinationData affiliatesTravelShopDestinationData;
        List<AffiliatesTypeaheadClientSideSearchableSource.Option> list = this.originalOptions;
        ArrayList<AffiliatesTypeaheadClientSideSearchableSource.Option> arrayList = new ArrayList();
        Iterator<T> it = list.iterator();
        while (true) {
            EnumC47762fb destinationType = null;
            if (!it.hasNext()) {
                break;
            }
            Object next = it.next();
            AffiliatesTypeaheadSelectableBasicOption affiliatesTypeaheadSelectableBasicOption = ((AffiliatesTypeaheadClientSideSearchableSource.Option) next).getAffiliatesTypeaheadSelectableOption().getAffiliatesTypeaheadSelectableBasicOption();
            if (affiliatesTypeaheadSelectableBasicOption != null && (data = affiliatesTypeaheadSelectableBasicOption.getData()) != null && (affiliatesTypeaheadSelectableOptionData = data.getAffiliatesTypeaheadSelectableOptionData()) != null && (affiliatesTravelShopDestinationData = affiliatesTypeaheadSelectableOptionData.getAffiliatesTravelShopDestinationData()) != null) {
                destinationType = affiliatesTravelShopDestinationData.getDestinationType();
            }
            if (destinationType == EnumC47762fb.f190955g) {
                arrayList.add(next);
            }
        }
        ArrayList arrayList2 = new ArrayList();
        for (AffiliatesTypeaheadClientSideSearchableSource.Option option : arrayList) {
            AffiliatesTypeaheadSelectableBasicOption affiliatesTypeaheadSelectableBasicOption2 = option.getAffiliatesTypeaheadSelectableOption().getAffiliatesTypeaheadSelectableBasicOption();
            if (affiliatesTypeaheadSelectableBasicOption2 != null) {
                String title = affiliatesTypeaheadSelectableBasicOption2.getTitle();
                this.titleToOptionMap.put(title, option);
                String subTitle = affiliatesTypeaheadSelectableBasicOption2.getSubTitle();
                if (subTitle == null) {
                    subTitle = "";
                }
                eGDSTypeaheadListItem = new EGDSTypeaheadListItem(title, subTitle, C41063f.m123527n());
            } else {
                eGDSTypeaheadListItem = null;
            }
            if (eGDSTypeaheadListItem != null) {
                arrayList2.add(eGDSTypeaheadListItem);
            }
        }
        return new EGDSTypeaheadList(this.title, arrayList2, C18515R.drawable.icon__place, null, "Location Icon", 8, null);
    }

    @NotNull
    /* renamed from: p3 */
    public final EGDSTypeaheadDefaultAttributes m110627p3() {
        String str = this.placeHolder;
        String str2 = str == null ? "" : str;
        int i14 = C18515R.drawable.icon__search;
        String str3 = this.emptyResultsPlaceHolder;
        if (str3 == null) {
            str3 = "";
        }
        return new EGDSTypeaheadDefaultAttributes(str2, "", "", null, new EmptyResultAttributes(i14, str3, "", ""));
    }

    /* renamed from: q3 */
    public final AffiliatesTypeaheadClientSideSearchableSource.Option m110628q3(@NotNull String title) {
        Intrinsics.checkNotNullParameter(title, "title");
        return this.titleToOptionMap.get(title);
    }

    @NotNull
    /* renamed from: r3 */
    public final InterfaceC53449i1<Boolean> m110629r3() {
        return this.showLoading;
    }

    @NotNull
    /* renamed from: s3 */
    public final InterfaceC53449i1<Boolean> m110630s3() {
        return this.showTypeahead;
    }

    public final void showLoading() {
        this.showLoading.setValue(Boolean.TRUE);
    }

    @NotNull
    /* renamed from: t3 */
    public final InterfaceC53449i1<List<EGDSTypeaheadList>> m110631t3() {
        return this.typeaheadLists;
    }

    /* renamed from: u3 */
    public final void m110632u3() {
        this.showLoading.setValue(Boolean.FALSE);
    }

    /* renamed from: v3 */
    public final void m110633v3() {
        this.showTypeahead.setValue(Boolean.FALSE);
    }

    /* renamed from: w3 */
    public final void m110634w3() {
        m110633v3();
        this.inputValue.setValue("");
        this.typeaheadLists.setValue(C41063f.m123527n());
    }

    /* renamed from: x3 */
    public final void m110635x3(@NotNull String emptyResultsPlaceHolder) {
        Intrinsics.checkNotNullParameter(emptyResultsPlaceHolder, "emptyResultsPlaceHolder");
        this.emptyResultsPlaceHolder = emptyResultsPlaceHolder;
    }

    /* renamed from: y3 */
    public final void m110636y3(@NotNull String label) {
        Intrinsics.checkNotNullParameter(label, "label");
        this.label = label;
    }

    /* renamed from: z3 */
    public final void m110637z3(int maxCount) {
        this.maxCount = maxCount;
    }
}
