package com.expedia.productsearchresults.template;

import aw3.InterfaceC5604i;
import com.expedia.bookings.androidcommon.utils.DeviceTypeProvider;
import com.expedia.bookings.platformfeatures.LineOfBusiness;
import com.expedia.cars.utils.CarConstants;
import com.expedia.cars.utils.ReqResponseLog;
import com.expedia.productsearchresults.C17423R;
import com.expedia.template.ShoppingScreenTemplateState;
import com.expedia.template.ShoppingTemplateProvider;
import com.p063eg.android.core.template.models.TemplateComponent;
import com.p063eg.android.core.template.models.TemplateComponentMetadata;
import com.p063eg.android.core.template.models.TemplateRequestInput;
import com.p063eg.android.core.template.models.TemplateResponse;
import com.p063eg.android.core.template.models.TemplateState;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.collections.C41063f;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import md0.ProductIdentifierInput;
import org.jetbrains.annotations.NotNull;
import xj0.C83040c;
import xj0.InterfaceC83041d;

/* compiled from: SearchResultsTemplateProvider.kt */
@Metadata(m122959d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000b\b\u0007\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B!\b\u0007\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\f\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\f\u0010\rJ!\u0010\u0013\u001a\u0004\u0018\u00010\u00122\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0011\u001a\u00020\u0010H\u0016¢\u0006\u0004\b\u0013\u0010\u0014J\u0017\u0010\u0017\u001a\u00020\u00022\u0006\u0010\u0016\u001a\u00020\u0015H\u0016¢\u0006\u0004\b\u0017\u0010\u0018R\u001a\u0010\u0004\u001a\u00020\u00038\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u0019\u001a\u0004\b\u001a\u0010\u001bR\u001a\u0010\u0006\u001a\u00020\u00058\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u001c\u001a\u0004\b\u001d\u0010\u001eR\u0014\u0010\b\u001a\u00020\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\b\u0010\u001f¨\u0006 "}, m122960d2 = {"Lcom/expedia/productsearchresults/template/SearchResultsTemplateProvider;", "Lcom/expedia/template/ShoppingTemplateProvider;", "Lcom/expedia/template/ShoppingScreenTemplateState$SearchResultsTemplateState;", "Lxj0/d;", "templateDataProvider", "Lxj0/c;", "staticTemplateDataSource", "Lcom/expedia/bookings/androidcommon/utils/DeviceTypeProvider;", "deviceTypeProvider", "<init>", "(Lxj0/d;Lxj0/c;Lcom/expedia/bookings/androidcommon/utils/DeviceTypeProvider;)V", "", "isMultiDeviceEnabled", "()Z", "Lcom/expedia/bookings/platformfeatures/LineOfBusiness;", CarConstants.KEY_LINE_OF_BUSINESS, "", "templateId", "Lcom/eg/android/core/template/models/TemplateRequestInput;", "getTemplateInputRequest", "(Lcom/expedia/bookings/platformfeatures/LineOfBusiness;Ljava/lang/String;)Lcom/eg/android/core/template/models/TemplateRequestInput;", "Lcom/eg/android/core/template/models/TemplateResponse;", ReqResponseLog.KEY_RESPONSE, "getScreenTemplateState", "(Lcom/eg/android/core/template/models/TemplateResponse;)Lcom/expedia/template/ShoppingScreenTemplateState$SearchResultsTemplateState;", "Lxj0/d;", "getTemplateDataProvider", "()Lxj0/d;", "Lxj0/c;", "getStaticTemplateDataSource", "()Lxj0/c;", "Lcom/expedia/bookings/androidcommon/utils/DeviceTypeProvider;", "product-search-results_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes6.dex */
public final class SearchResultsTemplateProvider implements ShoppingTemplateProvider<ShoppingScreenTemplateState.SearchResultsTemplateState> {
    public static final int $stable = 8;

    @NotNull
    private final DeviceTypeProvider deviceTypeProvider;

    @NotNull
    private final C83040c staticTemplateDataSource;

    @NotNull
    private final InterfaceC83041d templateDataProvider;

    /* compiled from: SearchResultsTemplateProvider.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[LineOfBusiness.values().length];
            try {
                iArr[LineOfBusiness.CARS.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[LineOfBusiness.HOTELS.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    public SearchResultsTemplateProvider(@NotNull InterfaceC83041d templateDataProvider, @NotNull C83040c staticTemplateDataSource, @NotNull DeviceTypeProvider deviceTypeProvider) {
        Intrinsics.checkNotNullParameter(templateDataProvider, "templateDataProvider");
        Intrinsics.checkNotNullParameter(staticTemplateDataSource, "staticTemplateDataSource");
        Intrinsics.checkNotNullParameter(deviceTypeProvider, "deviceTypeProvider");
        this.templateDataProvider = templateDataProvider;
        this.staticTemplateDataSource = staticTemplateDataSource;
        this.deviceTypeProvider = deviceTypeProvider;
    }

    private final boolean isMultiDeviceEnabled() {
        return false;
    }

    @Override // com.expedia.template.ShoppingTemplateProvider
    @NotNull
    public InterfaceC5604i<TemplateState> fetchPageLayoutDetails(@NotNull LineOfBusiness lineOfBusiness, @NotNull ProductIdentifierInput productIdentifierInput) {
        return ShoppingTemplateProvider.DefaultImpls.fetchPageLayoutDetails(this, lineOfBusiness, productIdentifierInput);
    }

    @Override // com.expedia.template.ShoppingTemplateProvider
    @NotNull
    public InterfaceC5604i<TemplateState> getOfflineTemplateState(@NotNull LineOfBusiness lineOfBusiness, @NotNull ProductIdentifierInput productIdentifierInput, String str) {
        return ShoppingTemplateProvider.DefaultImpls.getOfflineTemplateState(this, lineOfBusiness, productIdentifierInput, str);
    }

    @Override // com.expedia.template.ShoppingTemplateProvider
    @NotNull
    public InterfaceC5604i<TemplateState> getRemoteTemplateState(@NotNull LineOfBusiness lineOfBusiness) {
        return ShoppingTemplateProvider.DefaultImpls.getRemoteTemplateState(this, lineOfBusiness);
    }

    @Override // com.expedia.template.ShoppingTemplateProvider
    @NotNull
    public C83040c getStaticTemplateDataSource() {
        return this.staticTemplateDataSource;
    }

    @Override // com.expedia.template.ShoppingTemplateProvider
    @NotNull
    public List<TemplateComponent> getTemplateComponents(@NotNull String str, @NotNull TemplateResponse templateResponse) {
        return ShoppingTemplateProvider.DefaultImpls.getTemplateComponents(this, str, templateResponse);
    }

    @Override // com.expedia.template.ShoppingTemplateProvider
    @NotNull
    public InterfaceC83041d getTemplateDataProvider() {
        return this.templateDataProvider;
    }

    @Override // com.expedia.template.ShoppingTemplateProvider
    public TemplateRequestInput getTemplateInputRequest(@NotNull LineOfBusiness lineOfBusiness, @NotNull String templateId) {
        Intrinsics.checkNotNullParameter(lineOfBusiness, "lineOfBusiness");
        Intrinsics.checkNotNullParameter(templateId, "templateId");
        int i14 = WhenMappings.$EnumSwitchMapping$0[lineOfBusiness.ordinal()];
        if (i14 == 1) {
            return new TemplateRequestInput(SearchResultTemplates.CARS_DEFAULT_ID.getIdentifier(), null, Integer.valueOf((this.deviceTypeProvider.isTablet() && isMultiDeviceEnabled()) ? C17423R.raw.cars_search_results_tablet : C17423R.raw.cars_search_results_default), 2, null);
        }
        if (i14 != 2) {
            return null;
        }
        return new TemplateRequestInput(SearchResultTemplates.LODGING_DEFAULT_ID.getIdentifier(), null, Integer.valueOf(C17423R.raw.lodging_search_results_default), 2, null);
    }

    @Override // com.expedia.template.ShoppingTemplateProvider
    @NotNull
    public ShoppingScreenTemplateState.SearchResultsTemplateState getScreenTemplateState(@NotNull TemplateResponse response) {
        Object obj;
        Object next;
        List<TemplateComponent> listM123527n;
        Intrinsics.checkNotNullParameter(response, "response");
        Iterator<T> it = response.getComponents().iterator();
        while (true) {
            obj = null;
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            if (Intrinsics.m123810e(((TemplateComponent) next).getType(), SearchResultsIdsKt.TOOLBAR_LAYOUT_SECTION_TEMPLATE_KEY)) {
                break;
            }
        }
        TemplateComponent templateComponent = (TemplateComponent) next;
        if (templateComponent == null || (listM123527n = templateComponent.getChildren()) == null) {
            listM123527n = C41063f.m123527n();
        }
        Iterator<T> it4 = response.getComponents().iterator();
        while (true) {
            if (!it4.hasNext()) {
                break;
            }
            Object next2 = it4.next();
            if (Intrinsics.m123810e(((TemplateComponent) next2).getType(), SearchResultsIdsKt.OVERLAY_LAYOUT_SECTION_TEMPLATE_KEY)) {
                obj = next2;
                break;
            }
        }
        TemplateComponent templateComponent2 = (TemplateComponent) obj;
        if (templateComponent2 == null) {
            templateComponent2 = new TemplateComponent(SearchResultsIdsKt.DEFAULT_COMPONENT_TEMPLATE_KEY, (TemplateComponentMetadata) null, (List) null, (Map) null, 14, (DefaultConstructorMarker) null);
        }
        return new ShoppingScreenTemplateState.SearchResultsTemplateState(listM123527n, templateComponent2);
    }
}
