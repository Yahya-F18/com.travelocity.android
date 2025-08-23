package com.onetrust.otpublishers.headless.p157UI.viewmodel;

import android.app.Application;
import android.content.Context;
import android.content.SharedPreferences;
import androidx.view.AbstractC4086d1;
import androidx.view.C4078b;
import androidx.view.C4095g1;
import androidx.view.C4103j0;
import com.expediagroup.p150ui.platform.mojo.protocol.model.Condition;
import com.expediagroup.p150ui.platform.mojo.protocol.model.TextNodeElement;
import com.onetrust.otpublishers.headless.Internal.C19598b;
import com.onetrust.otpublishers.headless.Internal.Helper.C19573z;
import com.onetrust.otpublishers.headless.Internal.Log.OTLogger;
import com.onetrust.otpublishers.headless.Internal.Preferences.C19594e;
import com.onetrust.otpublishers.headless.Internal.Preferences.SharedPreferencesC19595f;
import com.onetrust.otpublishers.headless.Public.OTPublishersHeadlessSDK;
import com.onetrust.otpublishers.headless.Public.OTVendorListMode;
import com.onetrust.otpublishers.headless.Public.uiutils.OTVendorUtils;
import com.onetrust.otpublishers.headless.p157UI.DataModels.VendorItem;
import com.onetrust.otpublishers.headless.p157UI.DataModels.VendorListData;
import com.onetrust.otpublishers.headless.p157UI.UIProperty.C19639a;
import com.onetrust.otpublishers.headless.p157UI.UIProperty.C19642b0;
import com.onetrust.otpublishers.headless.p157UI.UIProperty.C19643c;
import com.onetrust.otpublishers.headless.p157UI.UIProperty.C19646d0;
import com.onetrust.otpublishers.headless.p157UI.UIProperty.C19648f;
import com.onetrust.otpublishers.headless.p157UI.UIProperty.C19667y;
import com.onetrust.otpublishers.headless.p157UI.mobiledatautils.C19828d;
import com.onetrust.otpublishers.headless.p157UI.mobiledatautils.C19831g;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.C41405k;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.json.JSONException;
import org.json.JSONObject;

@Metadata(m122959d1 = {"\u0000\u0080\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b\r\n\u0002\u0010%\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u000f\u0018\u00002\u00020\u0001:\u0001vB\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u000f\u0010\t\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\t\u0010\nJ\r\u0010\u000b\u001a\u00020\b¢\u0006\u0004\b\u000b\u0010\fJ\u0017\u0010\u000f\u001a\u00020\b2\b\u0010\u000e\u001a\u0004\u0018\u00010\r¢\u0006\u0004\b\u000f\u0010\u0010J\u000f\u0010\u0012\u001a\u00020\u0011H\u0002¢\u0006\u0004\b\u0012\u0010\u0013J\u000f\u0010\u0014\u001a\u00020\u0011H\u0002¢\u0006\u0004\b\u0014\u0010\u0013J\u000f\u0010\u0015\u001a\u00020\u0011H\u0002¢\u0006\u0004\b\u0015\u0010\u0013J\u000f\u0010\u0017\u001a\u0004\u0018\u00010\u0016¢\u0006\u0004\b\u0017\u0010\u0018J\r\u0010\u0019\u001a\u00020\u0016¢\u0006\u0004\b\u0019\u0010\u0018J\u000f\u0010\u001a\u001a\u0004\u0018\u00010\u0016¢\u0006\u0004\b\u001a\u0010\u0018J\u000f\u0010\u001b\u001a\u0004\u0018\u00010\u0016¢\u0006\u0004\b\u001b\u0010\u0018J\u0017\u0010\u001f\u001a\u00020\u001e2\u0006\u0010\u001d\u001a\u00020\u001cH\u0007¢\u0006\u0004\b\u001f\u0010 J\r\u0010!\u001a\u00020\u001e¢\u0006\u0004\b!\u0010\"J\r\u0010#\u001a\u00020\u001e¢\u0006\u0004\b#\u0010\"J\r\u0010$\u001a\u00020\u001e¢\u0006\u0004\b$\u0010\"J\r\u0010%\u001a\u00020\u001e¢\u0006\u0004\b%\u0010\"J\r\u0010&\u001a\u00020\u001e¢\u0006\u0004\b&\u0010\"J\u0015\u0010'\u001a\u00020\u001e2\u0006\u0010\u001d\u001a\u00020\u0016¢\u0006\u0004\b'\u0010(J\u0017\u0010*\u001a\u00020\b2\b\b\u0002\u0010)\u001a\u00020\u0016¢\u0006\u0004\b*\u0010+J!\u0010.\u001a\u00020\b2\u0012\u0010-\u001a\u000e\u0012\u0004\u0012\u00020\u0016\u0012\u0004\u0012\u00020\u00160,¢\u0006\u0004\b.\u0010/J\u0015\u00101\u001a\u00020\b2\u0006\u00100\u001a\u00020\u0016¢\u0006\u0004\b1\u0010+J\u0017\u00103\u001a\u00020\b2\b\u00102\u001a\u0004\u0018\u00010\u0016¢\u0006\u0004\b3\u0010+J\u0017\u00104\u001a\u00020\b2\u0006\u0010\u001d\u001a\u00020\u0016H\u0002¢\u0006\u0004\b4\u0010+J\r\u00105\u001a\u00020\b¢\u0006\u0004\b5\u0010\fJ\u0015\u00107\u001a\u00020\b2\u0006\u00106\u001a\u00020\u0016¢\u0006\u0004\b7\u0010+J\u0015\u0010:\u001a\u00020\b2\u0006\u00109\u001a\u000208¢\u0006\u0004\b:\u0010;J\u0015\u0010=\u001a\u00020\b2\u0006\u0010<\u001a\u00020\u001e¢\u0006\u0004\b=\u0010>J\u0017\u0010?\u001a\u0004\u0018\u00010\b2\u0006\u0010\u001d\u001a\u00020\u0016¢\u0006\u0004\b?\u0010@J%\u0010D\u001a\u00020\b2\u0006\u0010A\u001a\u00020\u00162\u0006\u0010B\u001a\u00020\u00162\u0006\u0010C\u001a\u00020\u001e¢\u0006\u0004\bD\u0010EJ%\u0010F\u001a\u00020\b2\u0006\u0010A\u001a\u00020\u00162\u0006\u0010B\u001a\u00020\u00162\u0006\u0010C\u001a\u00020\u001e¢\u0006\u0004\bF\u0010EJ#\u0010G\u001a\u0010\u0012\u0004\u0012\u00020\u0016\u0012\u0004\u0012\u00020\u0016\u0018\u00010,*\u0004\u0018\u00010\u0016H\u0002¢\u0006\u0004\bG\u0010HR\u001a\u0010J\u001a\b\u0012\u0004\u0012\u00020\u001e0I8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bJ\u0010KR \u0010N\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020M0L0I8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bN\u0010KR \u0010O\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020M0L0I8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bO\u0010KR \u0010P\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020M0L0I8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bP\u0010KR\u0018\u0010Q\u001a\u0004\u0018\u0001088\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bQ\u0010RR\u0016\u0010S\u001a\u00020\u00168\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bS\u0010TR&\u0010U\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0016\u0012\u0004\u0012\u00020\u00160,0I8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bU\u0010KR&\u0010V\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0016\u0012\u0004\u0012\u00020\u00160,0I8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bV\u0010KR\u001a\u0010X\u001a\b\u0012\u0004\u0012\u00020W0I8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bX\u0010KR\"\u0010Z\u001a\u0010\u0012\f\u0012\n Y*\u0004\u0018\u00010\u00160\u00160I8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bZ\u0010KR\u0017\u0010^\u001a\b\u0012\u0004\u0012\u00020\u001e0[8F¢\u0006\u0006\u001a\u0004\b\\\u0010]R\u001d\u0010_\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020M0L0[8F¢\u0006\u0006\u001a\u0004\b\u0012\u0010]R\u001d\u0010`\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020M0L0[8F¢\u0006\u0006\u001a\u0004\b\u0014\u0010]R\u001d\u0010b\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020M0L0[8F¢\u0006\u0006\u001a\u0004\ba\u0010]R\u0013\u00109\u001a\u0004\u0018\u0001088F¢\u0006\u0006\u001a\u0004\bc\u0010dR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010e\u001a\u0004\bf\u0010gR\u0018\u0010i\u001a\u0004\u0018\u00010h8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bi\u0010jR\u0011\u0010l\u001a\u00020\u00168F¢\u0006\u0006\u001a\u0004\bk\u0010\u0018R#\u0010n\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0016\u0012\u0004\u0012\u00020\u00160,0[8F¢\u0006\u0006\u001a\u0004\bm\u0010]R#\u0010p\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0016\u0012\u0004\u0012\u00020\u00160,0[8F¢\u0006\u0006\u001a\u0004\bo\u0010]R\u0016\u0010q\u001a\u00020\u001c8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bq\u0010rR\u0017\u0010t\u001a\b\u0012\u0004\u0012\u00020W0[8F¢\u0006\u0006\u001a\u0004\bs\u0010]R\u0017\u0010A\u001a\b\u0012\u0004\u0012\u00020\u00160[8F¢\u0006\u0006\u001a\u0004\bu\u0010]¨\u0006w"}, m122960d2 = {"Lcom/onetrust/otpublishers/headless/UI/viewmodel/OTVendorListViewModel;", "Landroidx/lifecycle/b;", "Landroid/app/Application;", "application", "Lcom/onetrust/otpublishers/headless/Internal/Preferences/OTSharedPreferenceUtils;", "otSharedPreferenceUtils", "<init>", "(Landroid/app/Application;Lcom/onetrust/otpublishers/headless/Internal/Preferences/OTSharedPreferenceUtils;)V", "", "clearSelectAllButtonListener", "()Lkotlin/Unit;", "clearSelectedMapFilter", "()V", "Landroid/os/Bundle;", Condition.JSON_PROPERTY_ARGUMENTS, "extractArgumentsData", "(Landroid/os/Bundle;)V", "Lorg/json/JSONObject;", "getGeneralVendors", "()Lorg/json/JSONObject;", "getGoogleVendors", "getIABVendors", "", "getNotSelectedButtonTextColor", "()Ljava/lang/String;", "getPCBackgroundColor", "getSelectedButtonTextColor", "getVendorsConfirmButtonBackgroundColor", "", "mode", "", "initializeData", "(I)Z", "isGeneralVendorModeEnabled", "()Z", "isGoogleVendorModeEnabled", "isIABVendorModeEnabled", "isSelectedFilterMapGVNotEmpty", "isSelectedFilterMapNotEmpty", "isVendorModeEnabled", "(Ljava/lang/String;)Z", "newSearchQuery", "onSearchQueryChanged", "(Ljava/lang/String;)V", "", "selectedMap", "onSelectedMapChanged", "(Ljava/util/Map;)V", "newMode", "onVendorModeChanged", "purposeMapString", "populateSelectedMap", "refreshGrantAll", "refreshVendors", OTVendorUtils.CONSENT_TYPE, "saveConsent", "Lcom/onetrust/otpublishers/headless/Public/OTPublishersHeadlessSDK;", "otPublishersHeadlessSDK", "setOTInstance", "(Lcom/onetrust/otpublishers/headless/Public/OTPublishersHeadlessSDK;)V", "isSelected", "updateAllVendorsConsentLocal", "(Z)V", "updateSelectAllButtonStatus", "(Ljava/lang/String;)Lkotlin/Unit;", "vendorMode", "id", "isChecked", "updateVendorConsent", "(Ljava/lang/String;Ljava/lang/String;Z)V", "updateVendorDataForAdapter", "convertStringToMap", "(Ljava/lang/String;)Ljava/util/Map;", "Landroidx/lifecycle/j0;", "_allConsentGranted", "Landroidx/lifecycle/j0;", "", "Lcom/onetrust/otpublishers/headless/UI/DataModels/VendorItem;", "_generalVendors", "_googleVendors", "_iabVendors", "_otPublishersHeadlessSDK", "Lcom/onetrust/otpublishers/headless/Public/OTPublishersHeadlessSDK;", "_searchQuery", "Ljava/lang/String;", "_selectedFilterMap", "_selectedFilterMapGV", "Lcom/onetrust/otpublishers/headless/UI/DataModels/VendorListData;", "_vendorListData", "kotlin.jvm.PlatformType", "_vendorMode", "Landroidx/lifecycle/e0;", "getAllConsentGranted", "()Landroidx/lifecycle/e0;", "allConsentGranted", "generalVendors", "googleVendors", "getIabVendors", "iabVendors", "getOtPublishersHeadlessSDK", "()Lcom/onetrust/otpublishers/headless/Public/OTPublishersHeadlessSDK;", "Lcom/onetrust/otpublishers/headless/Internal/Preferences/OTSharedPreferenceUtils;", "getOtSharedPreferenceUtils", "()Lcom/onetrust/otpublishers/headless/Internal/Preferences/OTSharedPreferenceUtils;", "Lcom/onetrust/otpublishers/headless/Public/uiutils/OTVendorUtils;", "otVendorUtils", "Lcom/onetrust/otpublishers/headless/Public/uiutils/OTVendorUtils;", "getSearchQuery", "searchQuery", "getSelectedFilterMap", "selectedFilterMap", "getSelectedFilterMapGV", "selectedFilterMapGV", "themeMode", "I", "getVendorListData", "vendorListData", "getVendorMode", "Factory", "OTPublishersHeadlessSDK_release"}, m122961k = 1, m122962mv = {1, 6, 0}, m122964xi = 48)
/* renamed from: com.onetrust.otpublishers.headless.UI.viewmodel.d, reason: from Kotlin metadata */
/* loaded from: classes11.dex */
public final class OTVendorListViewModel extends C4078b {

    /* renamed from: d */
    @NotNull
    public final C19594e f66357d;

    /* renamed from: e */
    public int f66358e;

    /* renamed from: f */
    @NotNull
    public String f66359f;

    /* renamed from: g */
    public OTPublishersHeadlessSDK f66360g;

    /* renamed from: h */
    public OTVendorUtils f66361h;

    /* renamed from: i */
    @NotNull
    public final C4103j0<VendorListData> f66362i;

    /* renamed from: j */
    @NotNull
    public final C4103j0<String> f66363j;

    /* renamed from: k */
    @NotNull
    public final C4103j0<Boolean> f66364k;

    /* renamed from: l */
    @NotNull
    public final C4103j0<Map<String, String>> f66365l;

    /* renamed from: m */
    @NotNull
    public final C4103j0<Map<String, String>> f66366m;

    /* renamed from: n */
    @NotNull
    public final C4103j0<List<VendorItem>> f66367n;

    /* renamed from: o */
    @NotNull
    public final C4103j0<List<VendorItem>> f66368o;

    /* renamed from: p */
    @NotNull
    public final C4103j0<List<VendorItem>> f66369p;

    @Metadata(m122959d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J'\u0010\n\u001a\u00028\u0000\"\b\b\u0000\u0010\u0007*\u00020\u00062\f\u0010\t\u001a\b\u0012\u0004\u0012\u00028\u00000\bH\u0016¢\u0006\u0004\b\n\u0010\u000bR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\f¨\u0006\r"}, m122960d2 = {"Lcom/onetrust/otpublishers/headless/UI/viewmodel/OTVendorListViewModel$Factory;", "Landroidx/lifecycle/g1$c;", "Landroid/app/Application;", "application", "<init>", "(Landroid/app/Application;)V", "Landroidx/lifecycle/d1;", "T", "Ljava/lang/Class;", "modelClass", "create", "(Ljava/lang/Class;)Landroidx/lifecycle/d1;", "Landroid/app/Application;", "OTPublishersHeadlessSDK_release"}, m122961k = 1, m122962mv = {1, 6, 0}, m122964xi = 48)
    /* renamed from: com.onetrust.otpublishers.headless.UI.viewmodel.d$a */
    public static final class a implements C4095g1.c {

        /* renamed from: b */
        @NotNull
        public final Application f66370b;

        public a(@NotNull Application application) {
            Intrinsics.checkNotNullParameter(application, "application");
            this.f66370b = application;
        }

        @Override // androidx.view.C4095g1.c
        @NotNull
        public <T extends AbstractC4086d1> T create(@NotNull Class<T> modelClass) {
            Intrinsics.checkNotNullParameter(modelClass, "modelClass");
            return new OTVendorListViewModel(this.f66370b, new C19594e(this.f66370b));
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public OTVendorListViewModel(@NotNull Application application, @NotNull C19594e otSharedPreferenceUtils) {
        super(application);
        Intrinsics.checkNotNullParameter(application, "application");
        Intrinsics.checkNotNullParameter(otSharedPreferenceUtils, "otSharedPreferenceUtils");
        this.f66357d = otSharedPreferenceUtils;
        this.f66359f = "";
        this.f66362i = new C4103j0<>();
        this.f66363j = new C4103j0<>(OTVendorListMode.IAB);
        this.f66364k = new C4103j0<>();
        this.f66365l = new C4103j0<>(new LinkedHashMap());
        this.f66366m = new C4103j0<>(new LinkedHashMap());
        this.f66367n = new C4103j0<>();
        this.f66368o = new C4103j0<>();
        this.f66369p = new C4103j0<>();
    }

    /* renamed from: q3 */
    public static final void m56092q3(OTVendorListViewModel this$0, String vendorMode, boolean z14) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Intrinsics.checkNotNullParameter(vendorMode, "vendorMode");
        if (Intrinsics.m123810e(C19573z.m55317c(this$0.f66363j), vendorMode)) {
            this$0.f66364k.mo18675p(Boolean.valueOf(z14));
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:108:0x019d  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0058  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x0063  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x00f2  */
    /* renamed from: A3 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void m56093A3() {
        /*
            Method dump skipped, instructions count: 429
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.onetrust.otpublishers.headless.p157UI.viewmodel.OTVendorListViewModel.m56093A3():void");
    }

    @NotNull
    /* renamed from: o3 */
    public final String m56094o3() {
        String str = ((VendorListData) C19573z.m55317c(this.f66362i)).pcBackgroundColor;
        if (str == null || str.length() == 0) {
            str = null;
        }
        return str == null ? this.f66358e == 11 ? "#2F2F2F" : "#FFFFFF" : str;
    }

    /* renamed from: p3 */
    public final Map<String, String> m56095p3(String str) {
        if (str == null || str.length() == 0 || Intrinsics.m123810e(str, "{}")) {
            return null;
        }
        String strSubstring = str.substring(1, str.length() - 1);
        Intrinsics.checkNotNullExpressionValue(strSubstring, "this as java.lang.String…ing(startIndex, endIndex)");
        String[] strArr = (String[]) StringsKt.split$default(strSubstring, new String[]{","}, false, 0, 6, null).toArray(new String[0]);
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (String str2 : strArr) {
            String[] strArr2 = (String[]) StringsKt.split$default(str2, new String[]{"="}, false, 0, 6, null).toArray(new String[0]);
            String str3 = strArr2[0];
            int length = str3.length() - 1;
            int i14 = 0;
            boolean z14 = false;
            while (i14 <= length) {
                boolean z15 = Intrinsics.m123814i(str3.charAt(!z14 ? i14 : length), 32) <= 0;
                if (z14) {
                    if (!z15) {
                        break;
                    }
                    length--;
                } else if (z15) {
                    i14++;
                } else {
                    z14 = true;
                }
            }
            String string = str3.subSequence(i14, length + 1).toString();
            String str4 = strArr2[1];
            int length2 = str4.length() - 1;
            int i15 = 0;
            boolean z16 = false;
            while (i15 <= length2) {
                boolean z17 = Intrinsics.m123814i(str4.charAt(!z16 ? i15 : length2), 32) <= 0;
                if (z16) {
                    if (!z17) {
                        break;
                    }
                    length2--;
                } else if (z17) {
                    i15++;
                } else {
                    z16 = true;
                }
            }
            linkedHashMap.put(string, str4.subSequence(i15, length2 + 1).toString());
        }
        return linkedHashMap;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:19:0x003f  */
    /* renamed from: r3 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void m56096r3(@org.jetbrains.annotations.NotNull java.lang.String r5, @org.jetbrains.annotations.NotNull java.lang.String r6, boolean r7) {
        /*
            r4 = this;
            java.lang.String r0 = "vendorMode"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r5, r0)
            java.lang.String r0 = "id"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r6, r0)
            int r0 = r5.hashCode()
            r1 = -1240244679(0xffffffffb6135e39, float:-2.1959552E-6)
            r2 = 0
            if (r0 == r1) goto L37
            r1 = -80148248(0xfffffffffb3908e8, float:-9.6075556E35)
            if (r0 == r1) goto L2b
            r1 = 104010(0x1964a, float:1.45749E-40)
            if (r0 == r1) goto L1f
            goto L3f
        L1f:
            java.lang.String r0 = "iab"
            boolean r5 = r5.equals(r0)
            if (r5 != 0) goto L28
            goto L3f
        L28:
            androidx.lifecycle.j0<java.util.List<com.onetrust.otpublishers.headless.UI.DataModels.i>> r4 = r4.f66367n
            goto L43
        L2b:
            java.lang.String r0 = "general"
            boolean r5 = r5.equals(r0)
            if (r5 != 0) goto L34
            goto L3f
        L34:
            androidx.lifecycle.j0<java.util.List<com.onetrust.otpublishers.headless.UI.DataModels.i>> r4 = r4.f66369p
            goto L43
        L37:
            java.lang.String r0 = "google"
            boolean r5 = r5.equals(r0)
            if (r5 != 0) goto L41
        L3f:
            r4 = r2
            goto L43
        L41:
            androidx.lifecycle.j0<java.util.List<com.onetrust.otpublishers.headless.UI.DataModels.i>> r4 = r4.f66368o
        L43:
            if (r4 == 0) goto L94
            java.lang.Object r5 = r4.m18665f()
            java.util.List r5 = (java.util.List) r5
            if (r5 == 0) goto L57
            java.lang.String r0 = "value"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r5, r0)
            java.util.List r5 = kotlin.collections.CollectionsKt.m123358t1(r5)
            goto L58
        L57:
            r5 = r2
        L58:
            if (r5 == 0) goto L76
            java.util.Iterator r0 = r5.iterator()
        L5e:
            boolean r1 = r0.hasNext()
            if (r1 == 0) goto L74
            java.lang.Object r1 = r0.next()
            r3 = r1
            com.onetrust.otpublishers.headless.UI.DataModels.i r3 = (com.onetrust.otpublishers.headless.p157UI.DataModels.VendorItem) r3
            java.lang.String r3 = r3.id
            boolean r3 = kotlin.jvm.internal.Intrinsics.m123810e(r3, r6)
            if (r3 == 0) goto L5e
            r2 = r1
        L74:
            com.onetrust.otpublishers.headless.UI.DataModels.i r2 = (com.onetrust.otpublishers.headless.p157UI.DataModels.VendorItem) r2
        L76:
            if (r2 != 0) goto L79
            goto L8a
        L79:
            r6 = 1
            if (r7 != r6) goto L7f
            com.onetrust.otpublishers.headless.UI.DataModels.j r6 = com.onetrust.otpublishers.headless.p157UI.DataModels.VendorItemConsentState.Grant
            goto L83
        L7f:
            if (r7 != 0) goto L8e
            com.onetrust.otpublishers.headless.UI.DataModels.j r6 = com.onetrust.otpublishers.headless.p157UI.DataModels.VendorItemConsentState.Deny
        L83:
            java.lang.String r7 = "<set-?>"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r6, r7)
            r2.consentState = r6
        L8a:
            r4.mo18675p(r5)
            return
        L8e:
            kotlin.NoWhenBranchMatchedException r4 = new kotlin.NoWhenBranchMatchedException
            r4.<init>()
            throw r4
        L94:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.onetrust.otpublishers.headless.p157UI.viewmodel.OTVendorListViewModel.m56096r3(java.lang.String, java.lang.String, boolean):void");
    }

    /* renamed from: s3 */
    public final void m56097s3(@NotNull Map<String, String> selectedMap) {
        Intrinsics.checkNotNullParameter(selectedMap, "selectedMap");
        (m56103y3() ? this.f66365l : this.f66366m).mo18675p(selectedMap);
        m56093A3();
    }

    /* renamed from: t3 */
    public final boolean m56098t3(int i14) throws JSONException {
        String str;
        SharedPreferencesC19595f sharedPreferencesC19595f;
        String string;
        String string2;
        this.f66358e = i14;
        C19831g vlDataConfig = new C19831g();
        C19828d pcDataConfig = new C19828d();
        OTPublishersHeadlessSDK oTPublishersHeadlessSDK = this.f66360g;
        if (oTPublishersHeadlessSDK != null) {
            Application application = getApplication();
            int i15 = this.f66358e;
            try {
                vlDataConfig.f66329q = application;
                JSONObject preferenceCenterData = oTPublishersHeadlessSDK.getPreferenceCenterData();
                vlDataConfig.f66313a = preferenceCenterData;
                if (preferenceCenterData != null) {
                    C19646d0 c19646d0M55627g = new C19642b0(vlDataConfig.f66329q).m55627g(i15);
                    vlDataConfig.f66314b = c19646d0M55627g;
                    if (c19646d0M55627g != null) {
                        vlDataConfig.f66315c = c19646d0M55627g.f65295r;
                    }
                    vlDataConfig.m56080f();
                    C19643c c19643c = vlDataConfig.f66315c.f65426a;
                    c19643c.f65262c = C19831g.m56076e(vlDataConfig.f66313a, c19643c.f65262c, "PcTextColor");
                    c19643c.f65264e = C19831g.m56075d("PCenterVendorsListText", c19643c.f65264e, vlDataConfig.f66313a);
                    vlDataConfig.f66315c.f65426a = c19643c;
                    vlDataConfig.f66316d = vlDataConfig.m56078b(vlDataConfig.f66313a, vlDataConfig.f66314b.f65288k, "PCenterVendorsListText", false);
                    vlDataConfig.f66317e = vlDataConfig.m56078b(vlDataConfig.f66313a, vlDataConfig.f66314b.f65289l, "PCenterAllowAllConsentText", false);
                    C19646d0 c19646d0 = vlDataConfig.f66314b;
                    vlDataConfig.f66318f = vlDataConfig.m56077a(c19646d0.f65291n, c19646d0.f65278a);
                    vlDataConfig.f66319g = vlDataConfig.m56079c(vlDataConfig.f66314b.f65292o, "PreferenceCenterConfirmText");
                    if (!C19598b.m55455u(vlDataConfig.f66314b.f65278a)) {
                        String str2 = vlDataConfig.f66314b.f65278a;
                        String strOptString = vlDataConfig.f66313a.optString("PcBackgroundColor");
                        if (C19598b.m55455u(str2)) {
                            str2 = !C19598b.m55455u(strOptString) ? strOptString : i15 == 11 ? "#2F2F2F" : "#FFFFFF";
                        }
                        vlDataConfig.f66320h = str2;
                    }
                    vlDataConfig.f66326n = !C19598b.m55455u(vlDataConfig.f66314b.f65286i) ? vlDataConfig.f66314b.f65286i : vlDataConfig.f66313a.optString("PcTextColor");
                    String str3 = vlDataConfig.f66314b.f65279b;
                    if (str3 == null || C19598b.m55455u(str3)) {
                        str3 = "#E8E8E8";
                    }
                    vlDataConfig.f66327o = str3;
                    vlDataConfig.f66328p = !C19598b.m55455u(vlDataConfig.f66314b.f65294q) ? vlDataConfig.f66314b.f65294q : vlDataConfig.f66313a.optString("PcTextColor");
                    if (vlDataConfig.f66313a.has("PCenterBackText")) {
                        vlDataConfig.f66314b.f65296s.f65324a = vlDataConfig.f66313a.optString("PCenterBackText");
                    }
                    C19646d0 c19646d02 = vlDataConfig.f66314b;
                    vlDataConfig.f66323k = c19646d02.f65282e;
                    vlDataConfig.f66321i = c19646d02.f65280c;
                    vlDataConfig.f66322j = c19646d02.f65281d;
                    vlDataConfig.f66324l = !C19598b.m55455u(c19646d02.f65283f) ? vlDataConfig.f66314b.f65283f : vlDataConfig.f66313a.getString("PcButtonColor");
                    vlDataConfig.f66325m = vlDataConfig.f66314b.f65284g;
                    vlDataConfig.f66330r = vlDataConfig.f66313a.optString("BConsentText");
                }
            } catch (JSONException e14) {
                OTLogger.m55341a(6, "VLDataConfig", "Error in ui property object, error message = " + e14.getMessage());
            }
            if (!pcDataConfig.m56053m(oTPublishersHeadlessSDK, getApplication(), this.f66358e)) {
                return false;
            }
        }
        OTLogger.m55341a(3, "VendorsList", "themeMode = " + this.f66358e);
        OTPublishersHeadlessSDK oTPublishersHeadlessSDK2 = this.f66360g;
        JSONObject preferenceCenterData2 = oTPublishersHeadlessSDK2 != null ? oTPublishersHeadlessSDK2.getPreferenceCenterData() : null;
        C19594e otSharedPreferenceUtils = this.f66357d;
        Intrinsics.checkNotNullParameter(vlDataConfig, "vlDataConfig");
        Intrinsics.checkNotNullParameter(otSharedPreferenceUtils, "otSharedPreferenceUtils");
        Intrinsics.checkNotNullParameter(pcDataConfig, "pcDataConfig");
        C4103j0<VendorListData> c4103j0 = this.f66362i;
        String str4 = vlDataConfig.f66320h;
        C19646d0 c19646d03 = vlDataConfig.f66314b;
        Intrinsics.checkNotNullExpressionValue(c19646d03, "vlDataConfig.vendorListUIProperty");
        String str5 = vlDataConfig.f66324l;
        String str6 = vlDataConfig.f66325m;
        String str7 = vlDataConfig.f66327o;
        String str8 = vlDataConfig.f66323k;
        String str9 = vlDataConfig.f66321i;
        String str10 = vlDataConfig.f66322j;
        C19648f c19648f = vlDataConfig.f66319g;
        Intrinsics.checkNotNullExpressionValue(c19648f, "vlDataConfig.confirmMyChoiceProperty");
        String strM55311D = preferenceCenterData2 != null ? C19573z.m55311D(preferenceCenterData2, "PcButtonTextColor") : null;
        C19643c c19643c2 = vlDataConfig.f66316d;
        Intrinsics.checkNotNullExpressionValue(c19643c2, "vlDataConfig.vlTitleTextProperty");
        String strM55311D2 = preferenceCenterData2 != null ? C19573z.m55311D(preferenceCenterData2, "PcTextColor") : null;
        boolean zM55391d = otSharedPreferenceUtils.f64931b.m55391d();
        C19639a c19639a = vlDataConfig.f66318f;
        Intrinsics.checkNotNullExpressionValue(c19639a, "vlDataConfig.searchBarProperty");
        String string3 = "";
        if (preferenceCenterData2 != null) {
            if (preferenceCenterData2.has("PCIABVendorsText")) {
                string2 = preferenceCenterData2.getString("PCIABVendorsText");
            } else if (preferenceCenterData2.has("PCenterVendorsListText")) {
                string2 = preferenceCenterData2.getString("PCenterVendorsListText");
            } else {
                str = "";
            }
            str = string2;
        } else {
            str = null;
        }
        Context context = vlDataConfig.f66329q;
        SharedPreferences sharedPreferences = context.getSharedPreferences("com.onetrust.otpublishers.headless.preferenceOTT_DEFAULT_USER", 0);
        boolean z14 = false;
        if (C19573z.m55339y(context.getSharedPreferences("com.onetrust.otpublishers.headless.preferenceOTT_DEFAULT_USER", 0).getString("OT_ENABLE_MULTI_PROFILE", Boolean.FALSE.toString()), false)) {
            sharedPreferencesC19595f = new SharedPreferencesC19595f(context, sharedPreferences, sharedPreferences.getString("OT_ACTIVE_PROFILE_ID", ""));
            z14 = true;
        } else {
            sharedPreferencesC19595f = null;
        }
        if (z14) {
            sharedPreferences = sharedPreferencesC19595f;
        }
        try {
            string = sharedPreferences.getString("OT_MOBILE_DATA", "");
        } catch (JSONException e15) {
            OTLogger.m55341a(6, "OneTrust", "error while getting mobile data json, err: " + e15.getMessage());
        }
        JSONObject jSONObject = !C19598b.m55455u(string) ? new JSONObject(string) : new JSONObject();
        if (jSONObject.has("preferenceCenterData")) {
            JSONObject jSONObject2 = jSONObject.getJSONObject("preferenceCenterData");
            if (jSONObject2.has("googleVendors")) {
                JSONObject jSONObject3 = jSONObject2.getJSONObject("googleVendors");
                if (jSONObject3.has(OTVendorListMode.GENERAL)) {
                    string3 = jSONObject3.getJSONObject(OTVendorListMode.GENERAL).getString(TextNodeElement.JSON_PROPERTY_TEXT);
                }
            }
        }
        String str11 = vlDataConfig.f66330r;
        String str12 = vlDataConfig.f66328p;
        String strM55311D3 = preferenceCenterData2 != null ? C19573z.m55311D(preferenceCenterData2, "PcButtonColor") : null;
        C19667y c19667y = vlDataConfig.f66315c;
        Intrinsics.checkNotNullExpressionValue(c19667y, "vlDataConfig.vlPageHeaderTitle");
        C19643c c19643c3 = vlDataConfig.f66317e;
        Intrinsics.checkNotNullExpressionValue(c19643c3, "vlDataConfig.allowAllToggleTextProperty");
        c4103j0.mo18675p(new VendorListData(str4, c19646d03, str5, str6, str7, str8, str9, str10, c19648f, strM55311D, c19643c2, strM55311D2, zM55391d, c19639a, str, string3, str11, str12, strM55311D3, c19667y, c19643c3, pcDataConfig.f66289u, vlDataConfig.f66326n));
        OTVendorUtils oTVendorUtils = this.f66361h;
        if (oTVendorUtils != null) {
            oTVendorUtils.setSelectAllButtonListener(new OTVendorUtils.ItemListener() { // from class: com.onetrust.otpublishers.headless.UI.viewmodel.c
                @Override // com.onetrust.otpublishers.headless.Public.uiutils.OTVendorUtils.ItemListener
                public final void onItemClick(String str13, boolean z15) {
                    OTVendorListViewModel.m56092q3(this.f66356d, str13, z15);
                }
            });
        }
        m56093A3();
        return true;
    }

    /* renamed from: u3 */
    public final void m56099u3(@NotNull String newSearchQuery) {
        Intrinsics.checkNotNullParameter(newSearchQuery, "newSearchQuery");
        this.f66359f = newSearchQuery;
        m56093A3();
    }

    /* renamed from: v3 */
    public final boolean m56100v3() {
        return C41405k.m130398A(OTVendorListMode.GENERAL, (String) C19573z.m55317c(this.f66363j), true);
    }

    /* renamed from: w3 */
    public final void m56101w3(@NotNull String newMode) {
        Intrinsics.checkNotNullParameter(newMode, "newMode");
        this.f66363j.mo18675p(newMode);
    }

    /* renamed from: x3 */
    public final boolean m56102x3() {
        return C41405k.m130398A(OTVendorListMode.GOOGLE, (String) C19573z.m55317c(this.f66363j), true);
    }

    /* renamed from: y3 */
    public final boolean m56103y3() {
        return C41405k.m130398A(OTVendorListMode.IAB, (String) C19573z.m55317c(this.f66363j), true);
    }

    /* renamed from: z3 */
    public final boolean m56104z3() {
        Intrinsics.checkNotNullExpressionValue(C19573z.m55317c(this.f66365l), "_selectedFilterMap.requireValue()");
        return !((Map) r1).isEmpty();
    }
}
