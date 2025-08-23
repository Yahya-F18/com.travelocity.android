package com.expedia.bookings.utils.navigation;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import androidx.core.app.C3733c;
import com.expedia.account.user.IUserStateManager;
import com.expedia.android.design.extensions.ContextExtensionsKt;
import com.expedia.bookings.activity.AccountLibActivity;
import com.expedia.bookings.activity.DeepLinkRouterActivity;
import com.expedia.bookings.androidcommon.C10001R;
import com.expedia.bookings.androidcommon.communicationCenter.UtilsExtensionsKt;
import com.expedia.bookings.androidcommon.navigation.HotelLauncher;
import com.expedia.bookings.androidcommon.signin.AccountTab;
import com.expedia.bookings.data.BaseHotelFilterOptions;
import com.expedia.bookings.data.Codes;
import com.expedia.bookings.data.hotels.Hotel;
import com.expedia.bookings.data.hotels.HotelFilterOptions;
import com.expedia.bookings.data.hotels.HotelSearchParams;
import com.expedia.bookings.server.EndpointProviderInterface;
import com.expedia.bookings.shoppingpath.ShoppingPathActivity;
import com.expedia.bookings.tnl.TnLEvaluator;
import com.expedia.bookings.utils.Constants;
import com.expedia.bookings.utils.ShoppingContainerCreatorKt;
import com.expedia.bookings.utils.WebViewIntentBuilderUtil;
import com.expedia.bookingservicing.cancelBooking.flight.utils.CancelUrlParams;
import com.expedia.cars.utils.Navigation;
import com.expedia.data.SelectedValue;
import com.expedia.data.UniversalFilterParams;
import com.expedia.data.lodging.LodgingSearchParams;
import com.expedia.hotels.deeplink.HotelExtras;
import com.expedia.hotels.deeplink.HotelLandingPage;
import com.expedia.hotels.infosite.details.fullScreenGallery.FullScreenGalleryActivity;
import com.expedia.hotels.main.HotelActivity;
import com.expedia.hotels.search.sortAndFilter.HotelFilterActivity;
import com.expedia.hotels.utils.HotelsV2DataUtil;
import com.expedia.p147ui.LOBWebViewActivity;
import com.expedia.shoppingnavigation.navigation.ShoppingNavHostKt;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kk1.C40649n;
import kotlin.Metadata;
import kotlin.collections.C41063f;
import kotlin.collections.C41064g;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import ma.AbstractC46506w0;
import md0.SelectedValueInput;
import md0.ShoppingSearchCriteriaInput;
import org.jetbrains.annotations.NotNull;
import org.joda.time.LocalDate;
import p005a3.C0149a;

/* compiled from: HotelNavUtils.kt */
@Metadata(m122959d1 = {"\u0000\u0080\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000e\b\u0007\u0018\u00002\u00020\u00012\u00020\u0002B!\b\u0007\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nJ#\u0010\u0010\u001a\u0004\u0018\u00010\u000f2\u0006\u0010\f\u001a\u00020\u000b2\b\u0010\u000e\u001a\u0004\u0018\u00010\rH\u0002¢\u0006\u0004\b\u0010\u0010\u0011J#\u0010\u0013\u001a\u0004\u0018\u00010\u00122\u0006\u0010\f\u001a\u00020\u000b2\b\u0010\u000e\u001a\u0004\u0018\u00010\rH\u0002¢\u0006\u0004\b\u0013\u0010\u0014J\u001f\u0010\u0019\u001a\u00020\u00172\u0006\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0018\u001a\u00020\u0017H\u0002¢\u0006\u0004\b\u0019\u0010\u001aJA\u0010\"\u001a\u00020!2\u0006\u0010\u0016\u001a\u00020\u00152\n\b\u0002\u0010\u001b\u001a\u0004\u0018\u00010\u000b2\n\b\u0002\u0010\u001d\u001a\u0004\u0018\u00010\u001c2\u0006\u0010\u001f\u001a\u00020\u001e2\b\b\u0002\u0010 \u001a\u00020\u0017H\u0002¢\u0006\u0004\b\"\u0010#J1\u0010$\u001a\u00020!2\u0006\u0010\u0016\u001a\u00020\u00152\b\u0010\u001d\u001a\u0004\u0018\u00010\u001c2\u0006\u0010\u001f\u001a\u00020\u001e2\u0006\u0010 \u001a\u00020\u0017H\u0016¢\u0006\u0004\b$\u0010%J\u001f\u0010$\u001a\u00020!2\u0006\u0010\u0016\u001a\u00020\u00152\u0006\u0010'\u001a\u00020&H\u0016¢\u0006\u0004\b$\u0010(J\u001f\u0010*\u001a\u00020!2\u0006\u0010\u0016\u001a\u00020\u00152\u0006\u0010)\u001a\u00020\u000bH\u0016¢\u0006\u0004\b*\u0010+J\u001f\u0010,\u001a\u00020!2\u0006\u0010\u0016\u001a\u00020\u00152\u0006\u0010)\u001a\u00020\u000bH\u0016¢\u0006\u0004\b,\u0010+J\u001f\u0010-\u001a\u00020!2\u0006\u0010\u0016\u001a\u00020\u00152\u0006\u0010)\u001a\u00020\u000bH\u0016¢\u0006\u0004\b-\u0010+J!\u0010/\u001a\u00020!2\u0006\u0010\u0016\u001a\u00020\u00152\b\u0010.\u001a\u0004\u0018\u00010\u0017H\u0016¢\u0006\u0004\b/\u00100J\u0017\u00101\u001a\u00020!2\u0006\u0010\u0016\u001a\u00020\u0015H\u0016¢\u0006\u0004\b1\u00102J\u001f\u00104\u001a\u00020!2\u0006\u0010\u0016\u001a\u00020\u00152\u0006\u00103\u001a\u00020\u0017H\u0016¢\u0006\u0004\b4\u00105J\u001f\u00106\u001a\u00020!2\u0006\u0010\u0016\u001a\u00020\u00152\u0006\u0010)\u001a\u00020\u000bH\u0016¢\u0006\u0004\b6\u0010+J?\u0010=\u001a\u00020!2\u0006\u0010\u0016\u001a\u00020\u00152\u0006\u00108\u001a\u0002072\u0006\u00109\u001a\u00020\u00172\u0006\u0010:\u001a\u00020\u00172\u0006\u0010;\u001a\u00020\u00172\u0006\u0010<\u001a\u00020\u0017H\u0016¢\u0006\u0004\b=\u0010>J\u0017\u0010?\u001a\u00020!2\u0006\u0010\u0016\u001a\u00020\u0015H\u0016¢\u0006\u0004\b?\u00102J3\u0010B\u001a\u00020!2\u0006\u0010\u0016\u001a\u00020\u00152\b\u0010)\u001a\u0004\u0018\u00010\u000b2\b\u0010A\u001a\u0004\u0018\u00010@2\u0006\u0010<\u001a\u00020\u0017H\u0016¢\u0006\u0004\bB\u0010CJ5\u0010F\u001a\u00020!2\u0006\u0010\u0016\u001a\u00020\u00152\b\u0010)\u001a\u0004\u0018\u00010\u000b2\b\u0010A\u001a\u0004\u0018\u00010@2\b\u0010E\u001a\u0004\u0018\u00010DH\u0016¢\u0006\u0004\bF\u0010GJ\u001f\u0010H\u001a\u00020\u000b2\u0006\u0010'\u001a\u00020&2\u0006\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\bH\u0010IJ!\u0010J\u001a\u00020!2\u0006\u0010\u0016\u001a\u00020\u00152\b\u0010A\u001a\u0004\u0018\u00010@H\u0016¢\u0006\u0004\bJ\u0010KJ'\u0010M\u001a\u00020!2\u0006\u0010\u0016\u001a\u00020\u00152\u0006\u0010A\u001a\u00020@2\u0006\u0010L\u001a\u00020@H\u0016¢\u0006\u0004\bM\u0010NR\u0014\u0010\u0004\u001a\u00020\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0004\u0010OR\u0014\u0010\u0006\u001a\u00020\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010PR\u0014\u0010\b\u001a\u00020\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\b\u0010Q¨\u0006R"}, m122960d2 = {"Lcom/expedia/bookings/utils/navigation/HotelNavUtils;", "Lcom/expedia/bookings/utils/navigation/BaseNavUtils;", "Lcom/expedia/bookings/androidcommon/navigation/HotelLauncher;", "Lcom/expedia/account/user/IUserStateManager;", "userStateManager", "Lcom/expedia/bookings/tnl/TnLEvaluator;", "tnLEvaluator", "Lcom/expedia/bookings/server/EndpointProviderInterface;", "endPointProvider", "<init>", "(Lcom/expedia/account/user/IUserStateManager;Lcom/expedia/bookings/tnl/TnLEvaluator;Lcom/expedia/bookings/server/EndpointProviderInterface;)V", "Lcom/expedia/bookings/data/hotels/HotelSearchParams;", HotelExtras.EXTRA_HOTEL_SEARCH_PARAMS, "Lcom/expedia/data/UniversalFilterParams;", "filterParams", "Lcom/expedia/bookings/data/hotels/HotelFilterOptions;", "createFilterOption", "(Lcom/expedia/bookings/data/hotels/HotelSearchParams;Lcom/expedia/data/UniversalFilterParams;)Lcom/expedia/bookings/data/hotels/HotelFilterOptions;", "Lmd0/ge3;", "createFilterCriteria", "(Lcom/expedia/bookings/data/hotels/HotelSearchParams;Lcom/expedia/data/UniversalFilterParams;)Lmd0/ge3;", "Landroid/content/Context;", "context", "", "isSearchForm", "goToSharedUISearchForm", "(Landroid/content/Context;Z)Z", Navigation.CAR_SEARCH_PARAMS, "Landroid/os/Bundle;", "animOptions", "", "expediaFlags", "showSearchForm", "", "goToHotelsV2Params", "(Landroid/content/Context;Lcom/expedia/bookings/data/hotels/HotelSearchParams;Landroid/os/Bundle;IZ)V", "goToHotels", "(Landroid/content/Context;Landroid/os/Bundle;IZ)V", "Landroid/content/Intent;", CancelUrlParams.intent, "(Landroid/content/Context;Landroid/content/Intent;)V", "searchParams", "startHotelSearch", "(Landroid/content/Context;Lcom/expedia/bookings/data/hotels/HotelSearchParams;)V", "startHotelPinnedSearch", "startHotelInfoSite", "isOneKeySignIn", "showAccountSignIn", "(Landroid/content/Context;Ljava/lang/Boolean;)V", "showCreateAccount", "(Landroid/content/Context;)V", "fromPackages", "goToSortAndFilter", "(Landroid/content/Context;Z)V", "startSharedUILodgingSearchForm", "Landroid/net/Uri;", "uri", "shouldPlayAnimation", Constants.OPEN_LAUNCH_SCREEN_ON_BACK, Constants.SAVE_PREVIOUS_HOTEL_PAGE, "isInternalDeepLink", "startActivity", "(Landroid/content/Context;Landroid/net/Uri;ZZZZ)V", "openFullScreenGallery", "", "url", "startSRPContainer", "(Landroid/content/Context;Lcom/expedia/bookings/data/hotels/HotelSearchParams;Ljava/lang/String;Z)V", "Lcom/expedia/bookings/data/hotels/Hotel;", Constants.PRODUCT_HOTEL, "startPDPContainer", "(Landroid/content/Context;Lcom/expedia/bookings/data/hotels/HotelSearchParams;Ljava/lang/String;Lcom/expedia/bookings/data/hotels/Hotel;)V", "backFromPDPContainer", "(Landroid/content/Intent;Lcom/expedia/bookings/data/hotels/HotelSearchParams;)Lcom/expedia/bookings/data/hotels/HotelSearchParams;", "startCompareContainer", "(Landroid/content/Context;Ljava/lang/String;)V", "title", "openWebView", "(Landroid/content/Context;Ljava/lang/String;Ljava/lang/String;)V", "Lcom/expedia/account/user/IUserStateManager;", "Lcom/expedia/bookings/tnl/TnLEvaluator;", "Lcom/expedia/bookings/server/EndpointProviderInterface;", "project_travelocityRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes5.dex */
public final class HotelNavUtils extends BaseNavUtils implements HotelLauncher {
    public static final int $stable = 8;

    @NotNull
    private final EndpointProviderInterface endPointProvider;

    @NotNull
    private final TnLEvaluator tnLEvaluator;

    @NotNull
    private final IUserStateManager userStateManager;

    public HotelNavUtils(@NotNull IUserStateManager userStateManager, @NotNull TnLEvaluator tnLEvaluator, @NotNull EndpointProviderInterface endPointProvider) {
        Intrinsics.checkNotNullParameter(userStateManager, "userStateManager");
        Intrinsics.checkNotNullParameter(tnLEvaluator, "tnLEvaluator");
        Intrinsics.checkNotNullParameter(endPointProvider, "endPointProvider");
        this.userStateManager = userStateManager;
        this.tnLEvaluator = tnLEvaluator;
        this.endPointProvider = endPointProvider;
    }

    private final ShoppingSearchCriteriaInput createFilterCriteria(HotelSearchParams hotelSearchParams, UniversalFilterParams filterParams) {
        List listM123527n;
        List listM123527n2;
        AbstractC46506w0<List<SelectedValueInput>> abstractC46506w0M150482g;
        List<SelectedValueInput> listM146515a;
        List<SelectedValue> selections;
        if (filterParams == null || (selections = filterParams.getSelections()) == null) {
            listM123527n = null;
        } else {
            ArrayList<SelectedValue> arrayList = new ArrayList();
            for (Object obj : selections) {
                if (Intrinsics.m123810e(((SelectedValue) obj).getId(), "house_rules_group")) {
                    arrayList.add(obj);
                }
            }
            listM123527n = new ArrayList(C41064g.m123540y(arrayList, 10));
            for (SelectedValue selectedValue : arrayList) {
                listM123527n.add(new SelectedValueInput(selectedValue.getId(), selectedValue.getValue()));
            }
        }
        if (listM123527n == null) {
            listM123527n = C41063f.m123527n();
        }
        ShoppingSearchCriteriaInput filterCriteria = hotelSearchParams.getFilterCriteria();
        if (filterCriteria == null || (abstractC46506w0M150482g = filterCriteria.m150482g()) == null || (listM146515a = abstractC46506w0M150482g.m146515a()) == null) {
            listM123527n2 = null;
        } else {
            ArrayList<SelectedValueInput> arrayList2 = new ArrayList();
            for (Object obj2 : listM146515a) {
                if (!Intrinsics.m123810e(((SelectedValueInput) obj2).getId(), "house_rules_group")) {
                    arrayList2.add(obj2);
                }
            }
            listM123527n2 = new ArrayList(C41064g.m123540y(arrayList2, 10));
            for (SelectedValueInput selectedValueInput : arrayList2) {
                listM123527n2.add(new SelectedValueInput(selectedValueInput.getId(), selectedValueInput.getValue()));
            }
        }
        if (listM123527n2 == null) {
            listM123527n2 = C41063f.m123527n();
        }
        List listV0 = CollectionsKt.m123319V0(listM123527n2, listM123527n);
        ShoppingSearchCriteriaInput filterCriteria2 = hotelSearchParams.getFilterCriteria();
        if (filterCriteria2 != null) {
            return ShoppingSearchCriteriaInput.m150476b(filterCriteria2, null, null, null, null, AbstractC46506w0.INSTANCE.m146519c(listV0), 15, null);
        }
        return null;
    }

    private final HotelFilterOptions createFilterOption(HotelSearchParams hotelSearchParams, UniversalFilterParams filterParams) {
        List<String> listM123527n;
        List<SelectedValue> selections;
        if (filterParams == null || (selections = filterParams.getSelections()) == null) {
            listM123527n = null;
        } else {
            ArrayList arrayList = new ArrayList();
            for (Object obj : selections) {
                if (Intrinsics.m123810e(((SelectedValue) obj).getId(), "house_rules_group")) {
                    arrayList.add(obj);
                }
            }
            listM123527n = new ArrayList<>(C41064g.m123540y(arrayList, 10));
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                listM123527n.add(((SelectedValue) it.next()).getValue());
            }
        }
        if (listM123527n == null) {
            listM123527n = C41063f.m123527n();
        }
        HotelFilterOptions filterOptions = hotelSearchParams.getFilterOptions();
        if (filterOptions != null) {
            return filterOptions.copy(listM123527n);
        }
        return null;
    }

    private final void goToHotelsV2Params(Context context, HotelSearchParams params, Bundle animOptions, int expediaFlags, boolean showSearchForm) {
        BaseNavUtils.sendKillActivityBroadcast(context);
        Intent intent = new Intent();
        if ((expediaFlags & 1) != 0) {
            intent.addFlags(67108864);
        } else {
            intent.addFlags(536870912);
        }
        if ((expediaFlags & 8) != 0 && params != null) {
            if (params.getFilterOptions() == null) {
                params.setFilterOptions(new HotelFilterOptions());
            }
            HotelFilterOptions filterOptions = params.getFilterOptions();
            if (filterOptions != null) {
                filterOptions.setUserSort(BaseHotelFilterOptions.SortType.MOBILE_DEALS);
            }
        }
        intent.putExtra(Codes.SHOW_SEARCH_FORM, showSearchForm);
        if ((expediaFlags & 32) != 0) {
            intent.putExtra(HotelExtras.LANDING_PAGE, HotelLandingPage.RESULTS.getId());
            intent.addFlags(67108864);
        }
        if (params != null) {
            intent.putExtra(HotelExtras.EXTRA_HOTEL_SEARCH_PARAMS, HotelsV2DataUtil.INSTANCE.generateGson().m53917x(params));
            intent.putExtra(Codes.TAG_EXTERNAL_SEARCH_PARAMS, true);
        }
        intent.setClass(context, HotelActivity.class);
        BaseNavUtils.startActivity(context, intent, animOptions);
        BaseNavUtils.finishIfFlagged(ContextExtensionsKt.getParentActivity(context), expediaFlags);
    }

    public static /* synthetic */ void goToHotelsV2Params$default(HotelNavUtils hotelNavUtils, Context context, HotelSearchParams hotelSearchParams, Bundle bundle, int i14, boolean z14, int i15, Object obj) {
        if ((i15 & 2) != 0) {
            hotelSearchParams = null;
        }
        if ((i15 & 4) != 0) {
            bundle = null;
        }
        if ((i15 & 16) != 0) {
            z14 = false;
        }
        hotelNavUtils.goToHotelsV2Params(context, hotelSearchParams, bundle, i14, z14);
    }

    private final boolean goToSharedUISearchForm(Context context, boolean isSearchForm) {
        if (!isSearchForm) {
            return false;
        }
        Intent intent = new Intent();
        intent.setClass(context, ShoppingPathActivity.class);
        intent.addFlags(536870912);
        BaseNavUtils.startActivity(context, intent, null);
        return true;
    }

    @Override // com.expedia.bookings.androidcommon.navigation.HotelLauncher
    @NotNull
    public HotelSearchParams backFromPDPContainer(@NotNull Intent intent, @NotNull HotelSearchParams hotelSearchParams) {
        Intrinsics.checkNotNullParameter(intent, "intent");
        Intrinsics.checkNotNullParameter(hotelSearchParams, "hotelSearchParams");
        LodgingSearchParams lodgingSearchParams = (LodgingSearchParams) intent.getParcelableExtra(ShoppingNavHostKt.SEARCH_PARAMS_FROM_PDP_CONTAINER);
        if (lodgingSearchParams == null) {
            return hotelSearchParams;
        }
        UniversalFilterParams universalFilterParams = (UniversalFilterParams) intent.getParcelableExtra(ShoppingNavHostKt.FILTER_PARAMS_FROM_PDP_CONTAINER);
        HotelFilterOptions hotelFilterOptionsCreateFilterOption = createFilterOption(hotelSearchParams, universalFilterParams);
        ShoppingSearchCriteriaInput shoppingSearchCriteriaInputCreateFilterCriteria = createFilterCriteria(hotelSearchParams, universalFilterParams);
        LocalDate startDate = hotelSearchParams.isExactSearch() ? lodgingSearchParams.getStartDate() : hotelSearchParams.getCheckIn();
        LocalDate endDate = hotelSearchParams.isExactSearch() ? lodgingSearchParams.getEndDate() : hotelSearchParams.getCheckOut();
        Map<Integer, List<Integer>> childrenRoomsMap = lodgingSearchParams.getChildrenRoomsMap();
        return HotelSearchParams.copy$default(hotelSearchParams, null, startDate, endDate, null, 0, null, lodgingSearchParams.getShopWithPoints(), lodgingSearchParams.getAdultRoomsMap(), childrenRoomsMap, null, false, false, hotelFilterOptionsCreateFilterOption, false, false, shoppingSearchCriteriaInputCreateFilterCriteria, null, null, 0, null, 1011257, null);
    }

    @Override // com.expedia.bookings.androidcommon.navigation.HotelLauncher
    public void goToHotels(@NotNull Context context, Bundle animOptions, int expediaFlags, boolean showSearchForm) {
        Intrinsics.checkNotNullParameter(context, "context");
        if (goToSharedUISearchForm(context, showSearchForm)) {
            return;
        }
        goToHotelsV2Params$default(this, context, null, animOptions, expediaFlags, showSearchForm, 2, null);
    }

    @Override // com.expedia.bookings.androidcommon.navigation.HotelLauncher
    public void goToSortAndFilter(@NotNull Context context, boolean fromPackages) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intent intent = new Intent(context, (Class<?>) HotelFilterActivity.class);
        intent.putExtra(Codes.ARG_IS_FROM_PACKAGE, fromPackages);
        context.startActivity(intent);
    }

    @Override // com.expedia.bookings.androidcommon.navigation.HotelLauncher
    public void openFullScreenGallery(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        BaseNavUtils.startActivity(context, new Intent(context, (Class<?>) FullScreenGalleryActivity.class), null);
    }

    @Override // com.expedia.bookings.androidcommon.navigation.HotelLauncher
    public void openWebView(@NotNull Context context, @NotNull String url, @NotNull String title) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(url, "url");
        Intrinsics.checkNotNullParameter(title, "title");
        BaseNavUtils.sendKillActivityBroadcast(context);
        LOBWebViewActivity.IntentBuilder intentBuilder = new LOBWebViewActivity.IntentBuilder(context);
        intentBuilder.setUrl(url);
        intentBuilder.setRetryOnFailure(true);
        intentBuilder.setHandleBack(true);
        WebViewIntentBuilderUtil.setDefaultWebViewIntentProperties(intentBuilder);
        intentBuilder.setTitle(title);
        intentBuilder.setTrackingName("HotelWebView");
        intentBuilder.setDarkMode(UtilsExtensionsKt.isDarkModeOn(context));
        BaseNavUtils.startActivity(context, intentBuilder.getIntent(), null);
        BaseNavUtils.finishIfFlagged(context, 0);
    }

    @Override // com.expedia.bookings.androidcommon.navigation.HotelLauncher
    public void showAccountSignIn(@NotNull Context context, Boolean isOneKeySignIn) {
        Bundle bundleCreateArgumentsBundle;
        Intrinsics.checkNotNullParameter(context, "context");
        if (Intrinsics.m123810e(isOneKeySignIn, Boolean.TRUE)) {
            bundleCreateArgumentsBundle = AccountLibActivity.createArgumentsBundle(AccountTab.SIGN_IN);
            bundleCreateArgumentsBundle.putBoolean("IS_FROM_APP_LAUNCH", false);
        } else {
            bundleCreateArgumentsBundle = null;
        }
        this.userStateManager.signIn(ContextExtensionsKt.getParentActivity(context), bundleCreateArgumentsBundle);
    }

    @Override // com.expedia.bookings.androidcommon.navigation.HotelLauncher
    public void showCreateAccount(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.userStateManager.signIn(ContextExtensionsKt.getParentActivity(context), AccountLibActivity.createArgumentsBundle(AccountTab.CREATE_ACCOUNT));
    }

    @Override // com.expedia.bookings.androidcommon.navigation.HotelLauncher
    public void startActivity(@NotNull Context context, @NotNull Uri uri, boolean shouldPlayAnimation, boolean openLaunchScreenOnBack, boolean savePreviousHotelPage, boolean isInternalDeepLink) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(uri, "uri");
        Intent intentPutExtra = new Intent(context, (Class<?>) DeepLinkRouterActivity.class).putExtra("shouldPlayAnimation", shouldPlayAnimation).putExtra(Constants.OPEN_LAUNCH_SCREEN_ON_BACK, openLaunchScreenOnBack).putExtra(Constants.SAVE_PREVIOUS_HOTEL_PAGE, savePreviousHotelPage).putExtra("isInternalDeepLink", isInternalDeepLink);
        intentPutExtra.setData(uri);
        Intrinsics.checkNotNullExpressionValue(intentPutExtra, "apply(...)");
        C0149a.startActivity(context, intentPutExtra, null);
    }

    @Override // com.expedia.bookings.androidcommon.navigation.HotelLauncher
    public void startCompareContainer(@NotNull Context context, String url) {
        Intrinsics.checkNotNullParameter(context, "context");
        ShoppingContainerCreatorKt.openUniversalShoppingContainer$default(context, url, 0, false, 12, null);
    }

    @Override // com.expedia.bookings.androidcommon.navigation.HotelLauncher
    public void startHotelInfoSite(@NotNull Context context, @NotNull HotelSearchParams searchParams) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(searchParams, "searchParams");
        goToHotelsV2Params$default(this, context, searchParams, null, 8, false, 20, null);
    }

    @Override // com.expedia.bookings.androidcommon.navigation.HotelLauncher
    public void startHotelPinnedSearch(@NotNull Context context, @NotNull HotelSearchParams searchParams) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(searchParams, "searchParams");
        goToHotelsV2Params$default(this, context, searchParams, null, 40, false, 20, null);
    }

    @Override // com.expedia.bookings.androidcommon.navigation.HotelLauncher
    public void startHotelSearch(@NotNull Context context, @NotNull HotelSearchParams searchParams) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(searchParams, "searchParams");
        goToHotelsV2Params$default(this, context, searchParams, null, 0, false, 20, null);
    }

    @Override // com.expedia.bookings.androidcommon.navigation.HotelLauncher
    public void startPDPContainer(@NotNull Context context, HotelSearchParams searchParams, String url, Hotel hotel) {
        Activity activityM122121a;
        Intrinsics.checkNotNullParameter(context, "context");
        if (url == null) {
            url = hotel != null ? hotel.getHotelLink() : null;
            if (url == null) {
                if (searchParams != null) {
                    url = ShoppingContainerCreatorKt.createShoppingDeeplink(searchParams, this.endPointProvider, hotel != null ? hotel.getHotelId() : null);
                } else {
                    url = null;
                }
            }
        }
        ShoppingContainerCreatorKt.openUniversalShoppingContainer$default(context, ShoppingContainerCreatorKt.appendExtraParameters(url, searchParams, hotel), 200, false, 8, null);
        if ((hotel != null ? hotel.getHotelLink() : null) != null || (activityM122121a = C40649n.m122121a(context)) == null) {
            return;
        }
        activityM122121a.finish();
    }

    @Override // com.expedia.bookings.androidcommon.navigation.HotelLauncher
    public void startSRPContainer(@NotNull Context context, HotelSearchParams searchParams, String url, boolean isInternalDeepLink) {
        Intrinsics.checkNotNullParameter(context, "context");
        if (url == null) {
            url = null;
            if (searchParams != null) {
                url = ShoppingContainerCreatorKt.createShoppingDeeplink$default(searchParams, this.endPointProvider, null, 2, null);
            }
        }
        ShoppingContainerCreatorKt.openUniversalShoppingContainer$default(context, url, 0, isInternalDeepLink, 4, null);
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x003b  */
    @Override // com.expedia.bookings.androidcommon.navigation.HotelLauncher
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void startSharedUILodgingSearchForm(@org.jetbrains.annotations.NotNull android.content.Context r10, @org.jetbrains.annotations.NotNull com.expedia.bookings.data.hotels.HotelSearchParams r11) {
        /*
            r9 = this;
            java.lang.String r0 = "context"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r10, r0)
            java.lang.String r0 = "searchParams"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r11, r0)
            com.expedia.bookings.tnl.TnLEvaluator r0 = r9.tnLEvaluator
            boolean r0 = com.expedia.hotels.utils.LodgingContainerTNLKt.shouldLaunchSRPContainer(r0)
            if (r0 == 0) goto L1e
            r6 = 12
            r7 = 0
            r4 = 0
            r5 = 0
            r1 = r9
            r2 = r10
            r3 = r11
            com.expedia.bookings.androidcommon.navigation.HotelLauncher.DefaultImpls.startSRPContainer$default(r1, r2, r3, r4, r5, r6, r7)
            return
        L1e:
            com.expedia.bookings.data.SuggestionV4 r0 = r11.getSuggestion()
            java.lang.String r0 = r0.hotelId
            if (r0 == 0) goto L3b
            com.expedia.bookings.data.SuggestionV4 r0 = r11.getSuggestion()
            java.lang.String r0 = r0.hotelId
            java.lang.String r1 = "hotelId"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r0, r1)
            int r0 = r0.length()
            if (r0 <= 0) goto L3b
            r0 = 32
        L39:
            r5 = r0
            goto L3d
        L3b:
            r0 = 0
            goto L39
        L3d:
            r7 = 20
            r8 = 0
            r4 = 0
            r6 = 0
            r1 = r9
            r2 = r10
            r3 = r11
            goToHotelsV2Params$default(r1, r2, r3, r4, r5, r6, r7, r8)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.expedia.bookings.utils.navigation.HotelNavUtils.startSharedUILodgingSearchForm(android.content.Context, com.expedia.bookings.data.hotels.HotelSearchParams):void");
    }

    @Override // com.expedia.bookings.androidcommon.navigation.HotelLauncher
    public void goToHotels(@NotNull Context context, @NotNull Intent intent) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(intent, "intent");
        if (goToSharedUISearchForm(context, intent.getBooleanExtra(Codes.SHOW_SEARCH_FORM, false))) {
            return;
        }
        if (intent.getBooleanExtra(Constants.SHOW_CLOSE_BUTTON, false)) {
            BaseNavUtils.startActivity(context, intent, C3733c.m16230a(context, C10001R.anim.slide_up_partially, 0).mo16232c());
        } else {
            BaseNavUtils.startActivity(context, intent, null);
        }
    }
}
