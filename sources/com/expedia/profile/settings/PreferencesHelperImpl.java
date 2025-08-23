package com.expedia.profile.settings;

import ad3.EGDSRadioButtonAttributes;
import android.annotation.SuppressLint;
import android.app.UiModeManager;
import aw3.C5629u0;
import aw3.InterfaceC5597e0;
import aw3.InterfaceC5625s0;
import com.expedia.bookings.androidcommon.pos.PointOfSaleSource;
import com.expedia.bookings.androidcommon.utils.StorageSource;
import com.expedia.bookings.androidcommon.utils.stringFetcher.StringSource;
import com.expedia.bookings.utils.currency.CurrencyCodeProvider;
import com.expedia.profile.C17494R;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.C41063f;
import kotlin.collections.C41077t;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import md0.ox4;
import org.jetbrains.annotations.NotNull;

/* compiled from: PreferencesHelper.kt */
@Metadata(m122959d1 = {"\u0000r\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0010\n\u0002\u0010\u0015\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\b\u0007\u0018\u0000 92\u00020\u0001:\u00019B\\\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\b\b\u0001\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\r\u001a\u00020\f\u0012\u0006\u0010\u000f\u001a\u00020\u000e\u0012\u0017\u0010\u0013\u001a\u0013\u0012\t\u0012\u00070\u0006¢\u0006\u0002\b\u0011\u0012\u0004\u0012\u00020\u00120\u0010¢\u0006\u0004\b\u0014\u0010\u0015J\u000f\u0010\u0016\u001a\u00020\u0012H\u0017¢\u0006\u0004\b\u0016\u0010\u0017J\u000f\u0010\u0018\u001a\u00020\u0012H\u0016¢\u0006\u0004\b\u0018\u0010\u0017J\u0017\u0010\u001a\u001a\u00020\u00122\u0006\u0010\u0019\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u001a\u0010\u001bR\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\u001cR\u0014\u0010\u000b\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\u001dR\u0014\u0010\r\u001a\u00020\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u001eR\u0014\u0010\u000f\u001a\u00020\u000e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u001fR%\u0010\u0013\u001a\u0013\u0012\t\u0012\u00070\u0006¢\u0006\u0002\b\u0011\u0012\u0004\u0012\u00020\u00120\u00108\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010 R\u0014\u0010!\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b!\u0010\u001cR\u0016\u0010\"\u001a\u00020\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\"\u0010\u001cR\u0014\u0010$\u001a\u00020#8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b$\u0010%R \u0010(\u001a\b\u0012\u0004\u0012\u00020'0&8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b(\u0010)\u001a\u0004\b*\u0010+R&\u00100\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020.\u0012\u0004\u0012\u00020/0-0,8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b0\u00101R,\u00103\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020.\u0012\u0004\u0012\u00020/0-028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b3\u00104\u001a\u0004\b5\u00106R\u0014\u0010\u0019\u001a\u00020\u00068VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b7\u00108¨\u0006:"}, m122960d2 = {"Lcom/expedia/profile/settings/PreferencesHelperImpl;", "Lcom/expedia/profile/settings/PreferencesHelper;", "Lcom/expedia/bookings/androidcommon/utils/stringFetcher/StringSource;", "stringSource", "Lcom/expedia/bookings/androidcommon/pos/PointOfSaleSource;", "pos", "", "sdkVersion", "Lcom/expedia/bookings/utils/currency/CurrencyCodeProvider;", "currencyCodeProvider", "Lcom/expedia/profile/settings/LocaleHelper;", "localeHelper", "Lcom/expedia/bookings/androidcommon/utils/StorageSource;", "storageSource", "Landroid/app/UiModeManager;", "uiModeManager", "Lkotlin/Function1;", "Lkotlin/jvm/JvmSuppressWildcards;", "", "delegateCallBack", "<init>", "(Lcom/expedia/bookings/androidcommon/utils/stringFetcher/StringSource;Lcom/expedia/bookings/androidcommon/pos/PointOfSaleSource;ILcom/expedia/bookings/utils/currency/CurrencyCodeProvider;Lcom/expedia/profile/settings/LocaleHelper;Lcom/expedia/bookings/androidcommon/utils/StorageSource;Landroid/app/UiModeManager;Lkotlin/jvm/functions/Function1;)V", "themeChanged", "()V", "onConfigChange", "selected", "themeSelection", "(I)V", "I", "Lcom/expedia/profile/settings/LocaleHelper;", "Lcom/expedia/bookings/androidcommon/utils/StorageSource;", "Landroid/app/UiModeManager;", "Lkotlin/jvm/functions/Function1;", "auto", "_selected", "", "themeArray", "[I", "", "Lad3/a;", "themeAttributes", "Ljava/util/List;", "getThemeAttributes", "()Ljava/util/List;", "Law3/e0;", "", "Lmd0/ox4;", "", "_mapState", "Law3/e0;", "Law3/s0;", "mapState", "Law3/s0;", "getMapState", "()Law3/s0;", "getSelected", "()I", "Companion", "profile_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes6.dex */
public final class PreferencesHelperImpl implements PreferencesHelper {

    @NotNull
    private static final String preferenceKey = "preference_dark_mode";

    @NotNull
    private final InterfaceC5597e0<Map<ox4, String>> _mapState;
    private int _selected;
    private final int auto;

    @NotNull
    private final Function1<Integer, Unit> delegateCallBack;

    @NotNull
    private final LocaleHelper localeHelper;

    @NotNull
    private final InterfaceC5625s0<Map<ox4, String>> mapState;
    private final int sdkVersion;

    @NotNull
    private final StorageSource storageSource;

    @NotNull
    private final int[] themeArray;

    @NotNull
    private final List<EGDSRadioButtonAttributes> themeAttributes;

    @NotNull
    private final UiModeManager uiModeManager;

    @NotNull
    private static final Companion Companion = new Companion(null);
    public static final int $stable = 8;

    /* compiled from: PreferencesHelper.kt */
    @Metadata(m122959d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\b\u0082\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000¨\u0006\u0006"}, m122960d2 = {"Lcom/expedia/profile/settings/PreferencesHelperImpl$Companion;", "", "<init>", "()V", "preferenceKey", "", "profile_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }
    }

    public PreferencesHelperImpl(@NotNull StringSource stringSource, @NotNull PointOfSaleSource pos, int i14, @NotNull CurrencyCodeProvider currencyCodeProvider, @NotNull LocaleHelper localeHelper, @NotNull StorageSource storageSource, @NotNull UiModeManager uiModeManager, @NotNull Function1<Integer, Unit> delegateCallBack) {
        Intrinsics.checkNotNullParameter(stringSource, "stringSource");
        Intrinsics.checkNotNullParameter(pos, "pos");
        Intrinsics.checkNotNullParameter(currencyCodeProvider, "currencyCodeProvider");
        Intrinsics.checkNotNullParameter(localeHelper, "localeHelper");
        Intrinsics.checkNotNullParameter(storageSource, "storageSource");
        Intrinsics.checkNotNullParameter(uiModeManager, "uiModeManager");
        Intrinsics.checkNotNullParameter(delegateCallBack, "delegateCallBack");
        this.sdkVersion = i14;
        this.localeHelper = localeHelper;
        this.storageSource = storageSource;
        this.uiModeManager = uiModeManager;
        this.delegateCallBack = delegateCallBack;
        int i15 = i14 >= 31 ? 0 : -1;
        this.auto = i15;
        this._selected = storageSource.getInt(preferenceKey, i15);
        this.themeArray = new int[]{i15, 1, 2};
        this.themeAttributes = C41063f.m123530q(new EGDSRadioButtonAttributes(stringSource.fetch(C17494R.string.auto_theme_mode), (String) null, (String) null, false, 14, (DefaultConstructorMarker) null), new EGDSRadioButtonAttributes(stringSource.fetch(C17494R.string.light_theme_mode), (String) null, (String) null, false, 14, (DefaultConstructorMarker) null), new EGDSRadioButtonAttributes(stringSource.fetch(C17494R.string.dark_theme_mode), (String) null, (String) null, false, 14, (DefaultConstructorMarker) null));
        Pair pairM122991a = TuplesKt.m122991a(ox4.f197353i, getThemeAttributes().get(getSelected()).getLabel());
        ox4 ox4Var = ox4.f197352h;
        String strCurrencyForLocale = currencyCodeProvider.currencyForLocale(pos.getPointOfSale().getThreeLetterCountryCode());
        InterfaceC5597e0<Map<ox4, String>> interfaceC5597e0M25784a = C5629u0.m25784a(C41077t.m123594n(pairM122991a, TuplesKt.m122991a(ox4Var, strCurrencyForLocale == null ? "" : strCurrencyForLocale), TuplesKt.m122991a(ox4.f197351g, stringSource.fetch(pos.getPointOfSale().getCountryNameResId())), TuplesKt.m122991a(ox4.f197354j, localeHelper.displayLanguage())));
        this._mapState = interfaceC5597e0M25784a;
        this.mapState = interfaceC5597e0M25784a;
    }

    @Override // com.expedia.profile.settings.PreferencesHelper
    @NotNull
    public InterfaceC5625s0<Map<ox4, String>> getMapState() {
        return this.mapState;
    }

    @Override // com.expedia.profile.settings.PreferencesHelper
    public int getSelected() {
        int[] iArr = this.themeArray;
        int length = iArr.length;
        for (int i14 = 0; i14 < length; i14++) {
            if (iArr[i14] == this._selected) {
                return i14;
            }
        }
        return -1;
    }

    @Override // com.expedia.profile.settings.PreferencesHelper
    @NotNull
    public List<EGDSRadioButtonAttributes> getThemeAttributes() {
        return this.themeAttributes;
    }

    @Override // com.expedia.profile.settings.PreferencesHelper
    public void onConfigChange() {
        String strDisplayLanguage = this.localeHelper.displayLanguage();
        Map<ox4, String> value = this._mapState.getValue();
        ox4 ox4Var = ox4.f197354j;
        if (Intrinsics.m123810e(value.get(ox4Var), strDisplayLanguage)) {
            return;
        }
        this._mapState.setValue(C41077t.m123598r(value, TuplesKt.m122991a(ox4Var, strDisplayLanguage)));
    }

    @Override // com.expedia.profile.settings.PreferencesHelper
    @SuppressLint({"NewApi"})
    public void themeChanged() {
        if (this.sdkVersion >= 31) {
            this.uiModeManager.setApplicationNightMode(this._selected);
        } else {
            this.delegateCallBack.invoke(Integer.valueOf(this._selected));
        }
    }

    @Override // com.expedia.profile.settings.PreferencesHelper
    public void themeSelection(int selected) {
        if (selected < 0 || selected >= this.themeArray.length) {
            selected = 0;
        }
        int i14 = this.themeArray[selected];
        this._selected = i14;
        this.storageSource.putInt(preferenceKey, i14);
        InterfaceC5597e0<Map<ox4, String>> interfaceC5597e0 = this._mapState;
        interfaceC5597e0.setValue(C41077t.m123598r(interfaceC5597e0.getValue(), TuplesKt.m122991a(ox4.f197353i, getThemeAttributes().get(selected).getLabel())));
    }
}
