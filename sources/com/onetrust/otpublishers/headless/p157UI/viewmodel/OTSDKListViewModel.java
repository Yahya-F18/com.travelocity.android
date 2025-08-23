package com.onetrust.otpublishers.headless.p157UI.viewmodel;

import android.app.Application;
import androidx.view.AbstractC4086d1;
import androidx.view.C4078b;
import androidx.view.C4095g1;
import androidx.view.C4103j0;
import com.expediagroup.p150ui.platform.mojo.protocol.model.Condition;
import com.expediagroup.p150ui.platform.mojo.protocol.model.Element;
import com.onetrust.otpublishers.headless.Internal.Helper.C19546b0;
import com.onetrust.otpublishers.headless.Internal.Helper.C19551e;
import com.onetrust.otpublishers.headless.Internal.Helper.C19561n;
import com.onetrust.otpublishers.headless.Internal.Helper.C19573z;
import com.onetrust.otpublishers.headless.Internal.Log.OTLogger;
import com.onetrust.otpublishers.headless.Internal.Preferences.C19594e;
import com.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys;
import com.onetrust.otpublishers.headless.Public.OTPublishersHeadlessSDK;
import com.onetrust.otpublishers.headless.p157UI.DataModels.SDKItem;
import com.onetrust.otpublishers.headless.p157UI.DataModels.SDKItemConsentState;
import com.onetrust.otpublishers.headless.p157UI.DataModels.SDKListData;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.collections.C41063f;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.C41405k;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.json.JSONArray;
import org.json.JSONObject;

@Metadata(m122959d1 = {"\u0000¨\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\r\n\u0002\u0010 \n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0011\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0012\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010%\n\u0002\b\u0002\n\u0002\u0010!\n\u0002\b\u0005\u0018\u00002\u00020\u0001:\u0002}~B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\r\u0010\t\u001a\u00020\b¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\u000b\u001a\u00020\bH\u0002¢\u0006\u0004\b\u000b\u0010\nJ\u0017\u0010\u000e\u001a\u00020\b2\b\u0010\r\u001a\u0004\u0018\u00010\f¢\u0006\u0004\b\u000e\u0010\u000fJ\u001f\u0010\u0014\u001a\u00020\b2\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0013\u001a\u00020\u0012H\u0002¢\u0006\u0004\b\u0014\u0010\u0015J\u0015\u0010\u0019\u001a\u00020\u00182\u0006\u0010\u0017\u001a\u00020\u0016¢\u0006\u0004\b\u0019\u0010\u001aJ\u0011\u0010\u001b\u001a\u0004\u0018\u00010\u0016H\u0002¢\u0006\u0004\b\u001b\u0010\u001cJ\r\u0010\u001d\u001a\u00020\b¢\u0006\u0004\b\u001d\u0010\nJ/\u0010$\u001a\u00020\u00182\u0006\u0010\u001e\u001a\u00020\u00162\u0006\u0010 \u001a\u00020\u001f2\u0006\u0010!\u001a\u00020\u00182\u0006\u0010#\u001a\u00020\"H\u0002¢\u0006\u0004\b$\u0010%J\u0017\u0010'\u001a\u00020\"2\u0006\u0010&\u001a\u00020\u0018H\u0007¢\u0006\u0004\b'\u0010(J\r\u0010)\u001a\u00020\"¢\u0006\u0004\b)\u0010*J\u0019\u0010+\u001a\u00020\"2\n\b\u0002\u0010\u001e\u001a\u0004\u0018\u00010\u0016¢\u0006\u0004\b+\u0010,J\u0017\u0010.\u001a\u00020\b2\b\b\u0002\u0010-\u001a\u00020\u0016¢\u0006\u0004\b.\u0010/J\u001b\u00102\u001a\u00020\b2\f\u00101\u001a\b\u0012\u0004\u0012\u00020\u001600¢\u0006\u0004\b2\u00103J\u000f\u00104\u001a\u00020\bH\u0002¢\u0006\u0004\b4\u0010\nJ\u001f\u00105\u001a\u00020\b2\u0006\u0010\u001e\u001a\u00020\u00162\u0006\u0010 \u001a\u00020\u001fH\u0002¢\u0006\u0004\b5\u00106J\u0015\u00109\u001a\u00020\b2\u0006\u00108\u001a\u000207¢\u0006\u0004\b9\u0010:J\u0019\u0010<\u001a\u00020\b2\b\u0010;\u001a\u0004\u0018\u00010\u0016H\u0002¢\u0006\u0004\b<\u0010/J\u0015\u0010>\u001a\u00020\b2\u0006\u0010=\u001a\u00020\"¢\u0006\u0004\b>\u0010?J\r\u0010@\u001a\u00020\b¢\u0006\u0004\b@\u0010\nJ\u001d\u0010B\u001a\u00020\b2\u0006\u0010A\u001a\u00020\u00162\u0006\u0010=\u001a\u00020\"¢\u0006\u0004\bB\u0010CR\u001a\u0010E\u001a\b\u0012\u0004\u0012\u00020\"0D8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bE\u0010FR\u0018\u0010G\u001a\u0004\u0018\u0001078\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bG\u0010HR \u0010J\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020I000D8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bJ\u0010FR\u001a\u0010L\u001a\b\u0012\u0004\u0012\u00020K0D8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bL\u0010FR\u0016\u0010M\u001a\u00020\u00168\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bM\u0010NR \u0010O\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u0016000D8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bO\u0010FR\u001c\u0010Q\u001a\b\u0012\u0004\u0012\u00020\u00160P8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bQ\u0010RR$\u0010S\u001a\u0004\u0018\u00010\u00168\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bS\u0010N\u001a\u0004\bT\u0010\u001c\"\u0004\bU\u0010/R$\u0010V\u001a\u0004\u0018\u00010\u00168\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bV\u0010N\u001a\u0004\bW\u0010\u001c\"\u0004\bX\u0010/R\u0018\u0010Y\u001a\u0004\u0018\u00010\u00168\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bY\u0010NR\u0014\u0010[\u001a\u00020Z8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b[\u0010\\R\u0017\u0010^\u001a\b\u0012\u0004\u0012\u00020\"0]8F¢\u0006\u0006\u001a\u0004\b^\u0010_R\"\u0010`\u001a\u00020\"8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b`\u0010a\u001a\u0004\b`\u0010*\"\u0004\bb\u0010?R\"\u0010c\u001a\u00020\"8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bc\u0010a\u001a\u0004\bc\u0010*\"\u0004\bd\u0010?R\u0013\u00108\u001a\u0004\u0018\u0001078F¢\u0006\u0006\u001a\u0004\be\u0010fR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010g\u001a\u0004\bh\u0010iR\u001d\u0010j\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020I000]8F¢\u0006\u0006\u001a\u0004\b\u001d\u0010_R$\u0010k\u001a\u0004\u0018\u00010\u00168\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bk\u0010N\u001a\u0004\bl\u0010\u001c\"\u0004\bm\u0010/R\u0017\u0010o\u001a\b\u0012\u0004\u0012\u00020K0]8F¢\u0006\u0006\u001a\u0004\bn\u0010_R\u0014\u0010q\u001a\u00020p8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bq\u0010rR\u0011\u0010t\u001a\u00020\u00168F¢\u0006\u0006\u001a\u0004\bs\u0010\u001cR\u001d\u0010v\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u0016000]8F¢\u0006\u0006\u001a\u0004\bu\u0010_R&\u0010x\u001a\u0014\u0012\u0004\u0012\u00020\u0016\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u0016000w8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bx\u0010yR\u001a\u0010{\u001a\b\u0012\u0004\u0012\u00020\u00160z8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b{\u0010|¨\u0006\u007f"}, m122960d2 = {"Lcom/onetrust/otpublishers/headless/UI/viewmodel/OTSDKListViewModel;", "Landroidx/lifecycle/b;", "Landroid/app/Application;", "application", "Lcom/onetrust/otpublishers/headless/Internal/Preferences/OTSharedPreferenceUtils;", "otSharedPreferenceUtils", "<init>", "(Landroid/app/Application;Lcom/onetrust/otpublishers/headless/Internal/Preferences/OTSharedPreferenceUtils;)V", "", "clearSelectedCategories", "()V", "determineGroupsToBeUpdated", "Landroid/os/Bundle;", Condition.JSON_PROPERTY_ARGUMENTS, "extractArgumentsData", "(Landroid/os/Bundle;)V", "Lorg/json/JSONObject;", "pcData", "Lcom/onetrust/otpublishers/headless/UI/UIProperty/OTSDKListUIProperty;", "otSdkListUIProperty", "extractingPCData", "(Lorg/json/JSONObject;Lcom/onetrust/otpublishers/headless/UI/UIProperty/OTSDKListUIProperty;)V", "", "sdkId", "", "getConsentStatus", "(Ljava/lang/String;)I", "getParentId", "()Ljava/lang/String;", "getSdkItems", "groupId", "Lorg/json/JSONArray;", "sdkIds", "statusCount", "", "status", "getStatusCount", "(Ljava/lang/String;Lorg/json/JSONArray;IZ)I", "themeMode", "initializeData", "(I)Z", "isAllowAllVisible", "()Z", "isAlwaysActiveGroup", "(Ljava/lang/String;)Z", "query", "onSearchQueryChanged", "(Ljava/lang/String;)V", "", "selectedList", "onSelectedCategoriesChanged", "(Ljava/util/List;)V", "refreshGrantAll", "sdkGroupLengthCheck", "(Ljava/lang/String;Lorg/json/JSONArray;)V", "Lcom/onetrust/otpublishers/headless/Public/OTPublishersHeadlessSDK;", "otPublishersHeadlessSDK", "setOTInstance", "(Lcom/onetrust/otpublishers/headless/Public/OTPublishersHeadlessSDK;)V", "selectedCategoriesText", "setSelectedCategories", "isChecked", "updateAllSdkConsents", "(Z)V", "updateCategoryConsentBasedOnSDK", "id", "updateSDKConsentStatus", "(Ljava/lang/String;Z)V", "Landroidx/lifecycle/j0;", "_isAllSdksGranted", "Landroidx/lifecycle/j0;", "_otPublishersHeadlessSDK", "Lcom/onetrust/otpublishers/headless/Public/OTPublishersHeadlessSDK;", "Lcom/onetrust/otpublishers/headless/UI/DataModels/SDKItem;", "_sdkItems", "Lcom/onetrust/otpublishers/headless/UI/DataModels/SDKListData;", "_sdkListData", "_searchQuery", "Ljava/lang/String;", "_selectedCategories", "", "allCategories", "[Ljava/lang/String;", "alwaysActiveText", "getAlwaysActiveText", "setAlwaysActiveText", "alwaysActiveTextColor", "getAlwaysActiveTextColor", "setAlwaysActiveTextColor", OTUXParamsKeys.OT_UX_CHILD_GROUP, "Lcom/onetrust/otpublishers/headless/Internal/Helper/CustomGroupDetails;", "customGroupDetails", "Lcom/onetrust/otpublishers/headless/Internal/Helper/CustomGroupDetails;", "Landroidx/lifecycle/e0;", "isAllSdksGranted", "()Landroidx/lifecycle/e0;", "isEmptySelectionOnFilter", "Z", "setEmptySelectionOnFilter", "isFilteredSDKList", "setFilteredSDKList", "getOtPublishersHeadlessSDK", "()Lcom/onetrust/otpublishers/headless/Public/OTPublishersHeadlessSDK;", "Lcom/onetrust/otpublishers/headless/Internal/Preferences/OTSharedPreferenceUtils;", "getOtSharedPreferenceUtils", "()Lcom/onetrust/otpublishers/headless/Internal/Preferences/OTSharedPreferenceUtils;", "sdkItems", "sdkLevelOptOut", "getSdkLevelOptOut", "setSdkLevelOptOut", "getSdkListData", "sdkListData", "Lcom/onetrust/otpublishers/headless/Internal/Helper/SdkListHelper;", "sdkListHelper", "Lcom/onetrust/otpublishers/headless/Internal/Helper/SdkListHelper;", "getSearchQuery", "searchQuery", "getSelectedCategories", "selectedCategories", "", "selectedGroups", "Ljava/util/Map;", "", "selectedSdkItems", "Ljava/util/List;", "Companion", "Factory", "OTPublishersHeadlessSDK_release"}, m122961k = 1, m122962mv = {1, 6, 0}, m122964xi = 48)
/* renamed from: com.onetrust.otpublishers.headless.UI.viewmodel.b, reason: from Kotlin metadata */
/* loaded from: classes11.dex */
public final class OTSDKListViewModel extends C4078b {

    /* renamed from: d */
    @NotNull
    public final C19594e f66337d;

    /* renamed from: e */
    public OTPublishersHeadlessSDK f66338e;

    /* renamed from: f */
    public boolean f66339f;

    /* renamed from: g */
    public String f66340g;

    /* renamed from: h */
    public String f66341h;

    /* renamed from: i */
    public String f66342i;

    /* renamed from: j */
    public boolean f66343j;

    /* renamed from: k */
    public String f66344k;

    /* renamed from: l */
    @NotNull
    public String f66345l;

    /* renamed from: m */
    @NotNull
    public final C19546b0 f66346m;

    /* renamed from: n */
    @NotNull
    public final C19561n f66347n;

    /* renamed from: o */
    @NotNull
    public final List<String> f66348o;

    /* renamed from: p */
    @NotNull
    public final Map<String, List<String>> f66349p;

    /* renamed from: q */
    @NotNull
    public String[] f66350q;

    /* renamed from: r */
    @NotNull
    public final C4103j0<List<String>> f66351r;

    /* renamed from: s */
    @NotNull
    public final C4103j0<List<SDKItem>> f66352s;

    /* renamed from: t */
    @NotNull
    public final C4103j0<SDKListData> f66353t;

    /* renamed from: u */
    @NotNull
    public final C4103j0<Boolean> f66354u;

    @Metadata(m122959d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J'\u0010\n\u001a\u00028\u0000\"\b\b\u0000\u0010\u0007*\u00020\u00062\f\u0010\t\u001a\b\u0012\u0004\u0012\u00028\u00000\bH\u0016¢\u0006\u0004\b\n\u0010\u000bR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\f¨\u0006\r"}, m122960d2 = {"Lcom/onetrust/otpublishers/headless/UI/viewmodel/OTSDKListViewModel$Factory;", "Landroidx/lifecycle/g1$c;", "Landroid/app/Application;", "application", "<init>", "(Landroid/app/Application;)V", "Landroidx/lifecycle/d1;", "T", "Ljava/lang/Class;", "modelClass", "create", "(Ljava/lang/Class;)Landroidx/lifecycle/d1;", "Landroid/app/Application;", "OTPublishersHeadlessSDK_release"}, m122961k = 1, m122962mv = {1, 6, 0}, m122964xi = 48)
    /* renamed from: com.onetrust.otpublishers.headless.UI.viewmodel.b$a */
    public static final class a implements C4095g1.c {

        /* renamed from: b */
        @NotNull
        public final Application f66355b;

        public a(@NotNull Application application) {
            Intrinsics.checkNotNullParameter(application, "application");
            this.f66355b = application;
        }

        @Override // androidx.view.C4095g1.c
        @NotNull
        public <T extends AbstractC4086d1> T create(@NotNull Class<T> modelClass) {
            Intrinsics.checkNotNullParameter(modelClass, "modelClass");
            return new OTSDKListViewModel(this.f66355b, new C19594e(this.f66355b));
        }
    }

    @Metadata(m122961k = 3, m122962mv = {1, 6, 0}, m122964xi = 48)
    /* renamed from: com.onetrust.otpublishers.headless.UI.viewmodel.b$b */
    public /* synthetic */ class b extends FunctionReferenceImpl implements Function1<String, Integer> {
        public b(Object obj) {
            super(1, obj, OTSDKListViewModel.class, "getConsentStatus", "getConsentStatus(Ljava/lang/String;)I", 0);
        }

        @Override // kotlin.jvm.functions.Function1
        public Integer invoke(String str) {
            String sdkId = str;
            Intrinsics.checkNotNullParameter(sdkId, "p0");
            OTSDKListViewModel oTSDKListViewModel = (OTSDKListViewModel) this.receiver;
            oTSDKListViewModel.getClass();
            Intrinsics.checkNotNullParameter(sdkId, "sdkId");
            OTPublishersHeadlessSDK oTPublishersHeadlessSDK = oTSDKListViewModel.f66338e;
            Intrinsics.m123812g(oTPublishersHeadlessSDK);
            return Integer.valueOf(oTPublishersHeadlessSDK.getConsentStatusForSDKId(sdkId));
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public OTSDKListViewModel(@NotNull Application application, @NotNull C19594e otSharedPreferenceUtils) {
        super(application);
        Intrinsics.checkNotNullParameter(application, "application");
        Intrinsics.checkNotNullParameter(otSharedPreferenceUtils, "otSharedPreferenceUtils");
        this.f66337d = otSharedPreferenceUtils;
        this.f66339f = true;
        this.f66345l = "";
        this.f66346m = new C19546b0(getApplication());
        this.f66347n = new C19561n(getApplication());
        this.f66348o = new ArrayList();
        this.f66349p = new LinkedHashMap();
        this.f66350q = new String[0];
        this.f66351r = new C4103j0<>(C41063f.m123527n());
        this.f66352s = new C4103j0<>(C41063f.m123527n());
        this.f66353t = new C4103j0<>();
        this.f66354u = new C4103j0<>();
    }

    /* renamed from: q3 */
    public static boolean m56085q3(OTSDKListViewModel oTSDKListViewModel, String str, int i14) {
        boolean z14 = true;
        if ((i14 & 1) != 0) {
            String str2 = oTSDKListViewModel.f66344k;
            if (str2 == null) {
                str = str2;
            } else {
                try {
                    C19561n c19561n = oTSDKListViewModel.f66347n;
                    Intrinsics.m123812g(str2);
                    String strM55227b = c19561n.m55227b(str2);
                    if (strM55227b != null && strM55227b.length() != 0) {
                        z14 = false;
                    }
                    str = z14 ? null : strM55227b;
                    if (str == null) {
                        str = oTSDKListViewModel.f66344k;
                    }
                } catch (Exception e14) {
                    OTLogger.m55341a(6, "OTSDKListFragment", "Error on getting parent child JSON. Error message = " + e14.getMessage());
                    str = "";
                }
            }
        }
        if (str == null) {
            return false;
        }
        return oTSDKListViewModel.f66337d.m55406g(str);
    }

    /* renamed from: o3 */
    public final void m56086o3() {
        this.f66351r.mo18675p(C41063f.m123527n());
    }

    /* renamed from: p3 */
    public final void m56087p3(@NotNull String query) {
        Intrinsics.checkNotNullParameter(query, "query");
        this.f66345l = query;
        m56088r3();
    }

    /* renamed from: r3 */
    public final void m56088r3() {
        JSONObject preferenceCenterData;
        C19551e c19551e = new C19551e(getApplication());
        OTPublishersHeadlessSDK oTPublishersHeadlessSDK = this.f66338e;
        if (oTPublishersHeadlessSDK == null || (preferenceCenterData = oTPublishersHeadlessSDK.getPreferenceCenterData()) == null) {
            return;
        }
        JSONArray jSONArray = new JSONArray();
        Intrinsics.checkNotNullParameter(preferenceCenterData, "<this>");
        Intrinsics.checkNotNullParameter("Groups", Element.JSON_PROPERTY_KEY);
        Intrinsics.checkNotNullParameter(jSONArray, "default");
        try {
            JSONArray jSONArray2 = preferenceCenterData.getJSONArray("Groups");
            Intrinsics.checkNotNullExpressionValue(jSONArray2, "{\n        getJSONArray(key)\n    }");
            jSONArray = jSONArray2;
        } catch (Exception unused) {
        }
        if (jSONArray == null) {
            return;
        }
        JSONArray jSONArrayM55146b = c19551e.m55146b((List) C19573z.m55317c(this.f66351r), jSONArray);
        b getSdkConsentStatus = new b(this);
        Intrinsics.checkNotNullParameter(getSdkConsentStatus, "getSdkConsentStatus");
        ArrayList arrayList = new ArrayList();
        int length = jSONArrayM55146b.length();
        for (int i14 = 0; i14 < length; i14++) {
            JSONObject jSONObject = jSONArrayM55146b.getJSONObject(i14);
            Intrinsics.checkNotNullExpressionValue(jSONObject, "getJSONObject(i)");
            String strM55320f = C19573z.m55320f(jSONObject, "SdkId", "-1");
            int iIntValue = getSdkConsentStatus.invoke(strM55320f).intValue();
            arrayList.add(new SDKItem(strM55320f, C19573z.m55321g(jSONObject, "Name", null, 2), C19573z.m55311D(jSONObject, "Description"), iIntValue != 0 ? iIntValue != 1 ? SDKItemConsentState.NoToggle : SDKItemConsentState.Grant : SDKItemConsentState.Deny));
        }
        C4103j0<List<SDKItem>> c4103j0 = this.f66352s;
        if (this.f66345l.length() > 0) {
            ArrayList arrayList2 = new ArrayList();
            for (Object obj : arrayList) {
                if (StringsKt.m130297S(((SDKItem) obj).name, this.f66345l, true)) {
                    arrayList2.add(obj);
                }
            }
            arrayList = arrayList2;
        }
        c4103j0.mo18675p(arrayList);
        m56091u3();
    }

    /* renamed from: s3 */
    public final void m56089s3(String str) {
        if (str == null || str.length() == 0) {
            return;
        }
        String strM130407J = C41405k.m130407J(C41405k.m130407J(str, "[", "", false, 4, null), "]", "", false, 4, null);
        int length = strM130407J.length() - 1;
        int i14 = 0;
        boolean z14 = false;
        while (i14 <= length) {
            boolean z15 = Intrinsics.m123814i(strM130407J.charAt(!z14 ? i14 : length), 32) <= 0;
            if (z14) {
                if (!z15) {
                    break;
                } else {
                    length--;
                }
            } else if (z15) {
                i14++;
            } else {
                z14 = true;
            }
        }
        this.f66350q = (String[]) StringsKt.split$default(strM130407J.subSequence(i14, length + 1).toString(), new String[]{","}, false, 0, 6, null).toArray(new String[0]);
        ArrayList arrayList = new ArrayList();
        for (String str2 : this.f66350q) {
            int length2 = str2.length() - 1;
            int i15 = 0;
            boolean z16 = false;
            while (i15 <= length2) {
                boolean z17 = Intrinsics.m123814i(str2.charAt(!z16 ? i15 : length2), 32) <= 0;
                if (z16) {
                    if (!z17) {
                        break;
                    } else {
                        length2--;
                    }
                } else if (z17) {
                    i15++;
                } else {
                    z16 = true;
                }
            }
            arrayList.add(str2.subSequence(i15, length2 + 1).toString());
            int length3 = str2.length() - 1;
            int i16 = 0;
            boolean z18 = false;
            while (i16 <= length3) {
                boolean z19 = Intrinsics.m123814i(str2.charAt(!z18 ? i16 : length3), 32) <= 0;
                if (z18) {
                    if (!z19) {
                        break;
                    } else {
                        length3--;
                    }
                } else if (z19) {
                    i16++;
                } else {
                    z18 = true;
                }
            }
            this.f66344k = str2.subSequence(i16, length3 + 1).toString();
        }
        this.f66351r.mo18675p(arrayList);
    }

    /* renamed from: t3 */
    public final boolean m56090t3() {
        List<String> listM123250c1;
        List<String> listM18665f = this.f66351r.m18665f();
        if (listM18665f == null || listM18665f.isEmpty()) {
            listM123250c1 = ArraysKt___ArraysKt.m123250c1(this.f66350q);
        } else {
            List<String> listM18665f2 = this.f66351r.m18665f();
            Intrinsics.m123812g(listM18665f2);
            Intrinsics.checkNotNullExpressionValue(listM18665f2, "{\n            _selectedC…egories.value!!\n        }");
            listM123250c1 = listM18665f2;
        }
        int size = listM123250c1.size();
        for (int i14 = 0; i14 < size; i14++) {
            if (!this.f66337d.m55406g(listM123250c1.get(i14))) {
                return true;
            }
        }
        return false;
    }

    /* renamed from: u3 */
    public final void m56091u3() {
        boolean z14;
        C4103j0<Boolean> c4103j0 = this.f66354u;
        Object objM55317c = C19573z.m55317c(this.f66352s);
        Intrinsics.checkNotNullExpressionValue(objM55317c, "_sdkItems.requireValue()");
        Iterable iterable = (Iterable) objM55317c;
        if ((iterable instanceof Collection) && ((Collection) iterable).isEmpty()) {
            z14 = false;
        } else {
            Iterator it = iterable.iterator();
            while (it.hasNext()) {
                if (((SDKItem) it.next()).consentState == SDKItemConsentState.Deny) {
                    z14 = true;
                    break;
                }
            }
            z14 = false;
        }
        c4103j0.mo18675p(Boolean.valueOf(!z14));
    }
}
