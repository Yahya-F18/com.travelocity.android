package com.expedia.profile.settings.language;

import ad3.EGDSRadioButtonAttributes;
import androidx.view.AbstractC4086d1;
import androidx.view.C4089e1;
import aw3.C5608k;
import aw3.C5629u0;
import aw3.InterfaceC5597e0;
import aw3.InterfaceC5604i;
import aw3.InterfaceC5606j;
import aw3.InterfaceC5617o0;
import aw3.InterfaceC5625s0;
import com.expedia.bookings.androidcommon.C10001R;
import com.expedia.bookings.androidcommon.pos.PointOfSaleLocale;
import com.expedia.bookings.androidcommon.pos.PointOfSaleLocaleExtensionsKt;
import com.expedia.bookings.androidcommon.pos.PointOfSaleSource;
import com.expedia.bookings.androidcommon.utils.AppLifecycleMutator;
import com.expedia.bookings.androidcommon.utils.AppLocalesProvider;
import com.expedia.bookings.androidcommon.utils.SettingUtilsWrapper;
import com.expedia.bookings.androidcommon.utils.stringFetcher.StringProvider;
import com.expedia.bookings.data.tnl.TnLMVTValue;
import com.expedia.bookings.tnl.TnLEvaluator;
import com.expediagroup.p150ui.platform.mojo.protocol.model.LocalStatePropertyMutation;
import com.salesforce.marketingcloud.storage.p158db.C20314k;
import du3.C23268a;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.C41063f;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.C41405k;
import org.jetbrains.annotations.NotNull;

/* compiled from: LanguageSelectDialogViewModel.kt */
@Metadata(m122959d1 = {"\u0000z\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0007\u0018\u0000 >2\u00020\u00012\u00020\u0002:\u0001>B9\b\u0007\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\n\u001a\u00020\t\u0012\u0006\u0010\f\u001a\u00020\u000b\u0012\u0006\u0010\u000e\u001a\u00020\r¢\u0006\u0004\b\u000f\u0010\u0010J\u0015\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00120\u0011H\u0002¢\u0006\u0004\b\u0013\u0010\u0014J'\u0010\u0018\u001a\u00020\u00172\b\u0010\u0015\u001a\u0004\u0018\u00010\u00122\f\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00120\u0011H\u0002¢\u0006\u0004\b\u0018\u0010\u0019J\u0011\u0010\u001a\u001a\u0004\u0018\u00010\u0012H\u0002¢\u0006\u0004\b\u001a\u0010\u001bJ\u0017\u0010\u001d\u001a\u00020\u001c2\u0006\u0010\u0015\u001a\u00020\u0012H\u0002¢\u0006\u0004\b\u001d\u0010\u001eJ\u000f\u0010 \u001a\u00020\u001fH\u0016¢\u0006\u0004\b \u0010!J\u000f\u0010\"\u001a\u00020\u001fH\u0016¢\u0006\u0004\b\"\u0010!J\u0017\u0010$\u001a\u00020\u001f2\u0006\u0010#\u001a\u00020\u0017H\u0016¢\u0006\u0004\b$\u0010%J\u000f\u0010&\u001a\u00020\u001fH\u0016¢\u0006\u0004\b&\u0010!R\u0014\u0010\u0004\u001a\u00020\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0004\u0010'R\u0014\u0010\u0006\u001a\u00020\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010(R\u0014\u0010\b\u001a\u00020\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\b\u0010)R\u0014\u0010\n\u001a\u00020\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\n\u0010*R\u0014\u0010\f\u001a\u00020\u000b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u0010+R\u0014\u0010\u000e\u001a\u00020\r8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010,R\u001a\u0010/\u001a\b\u0012\u0004\u0012\u00020.0-8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b/\u00100R \u00101\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00120\u00110-8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b1\u00100R \u00104\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u0002030\u0011028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b4\u00105R\u001a\u00106\u001a\b\u0012\u0004\u0012\u00020\u00170-8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b6\u00100R\u001a\u00109\u001a\b\u0012\u0004\u0012\u000208078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b9\u0010:R \u0010;\u001a\b\u0012\u0004\u0012\u000208078\u0016X\u0096\u0004¢\u0006\f\n\u0004\b;\u0010:\u001a\u0004\b<\u0010=¨\u0006?"}, m122960d2 = {"Lcom/expedia/profile/settings/language/LanguageSelectDialogViewModelDelegate;", "Landroidx/lifecycle/d1;", "Lcom/expedia/profile/settings/language/LanguageSelectDialogViewModel;", "Lcom/expedia/bookings/androidcommon/utils/AppLocalesProvider;", "appLocalesProvider", "Lcom/expedia/bookings/androidcommon/utils/SettingUtilsWrapper;", "settingUtils", "Lcom/expedia/bookings/androidcommon/utils/stringFetcher/StringProvider;", "stringProvider", "Lcom/expedia/bookings/androidcommon/pos/PointOfSaleSource;", "pointOfSaleSource", "Lcom/expedia/bookings/androidcommon/utils/AppLifecycleMutator;", "appLifecycleMutator", "Lcom/expedia/bookings/tnl/TnLEvaluator;", "tnLEvaluator", "<init>", "(Lcom/expedia/bookings/androidcommon/utils/AppLocalesProvider;Lcom/expedia/bookings/androidcommon/utils/SettingUtilsWrapper;Lcom/expedia/bookings/androidcommon/utils/stringFetcher/StringProvider;Lcom/expedia/bookings/androidcommon/pos/PointOfSaleSource;Lcom/expedia/bookings/androidcommon/utils/AppLifecycleMutator;Lcom/expedia/bookings/tnl/TnLEvaluator;)V", "", "Ljava/util/Locale;", "getAvailableLocales", "()Ljava/util/List;", C20314k.a.f69542n, "locales", "", "getIndexOfLocale", "(Ljava/util/Locale;Ljava/util/List;)I", "getCurrentLocale", "()Ljava/util/Locale;", "", "getLabel", "(Ljava/util/Locale;)Ljava/lang/String;", "", "showLanguageSelectDialog", "()V", "hideLanguageSelectDialog", LocalStatePropertyMutation.JSON_PROPERTY_INDEX, "selectLanguage", "(I)V", "confirmSelectedLanguage", "Lcom/expedia/bookings/androidcommon/utils/AppLocalesProvider;", "Lcom/expedia/bookings/androidcommon/utils/SettingUtilsWrapper;", "Lcom/expedia/bookings/androidcommon/utils/stringFetcher/StringProvider;", "Lcom/expedia/bookings/androidcommon/pos/PointOfSaleSource;", "Lcom/expedia/bookings/androidcommon/utils/AppLifecycleMutator;", "Lcom/expedia/bookings/tnl/TnLEvaluator;", "Law3/e0;", "", "isVisible", "Law3/e0;", "availableLocales", "Law3/i;", "Lad3/a;", "languageOptions", "Law3/i;", "indexOfSelectedOption", "Law3/s0;", "Lcom/expedia/profile/settings/language/LanguageSelectDialogState;", "state", "Law3/s0;", "languageSelectDialogState", "getLanguageSelectDialogState", "()Law3/s0;", "Companion", "profile_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes6.dex */
public final class LanguageSelectDialogViewModelDelegate extends AbstractC4086d1 implements LanguageSelectDialogViewModel {
    public static final int NONE = -1;

    @NotNull
    private final AppLifecycleMutator appLifecycleMutator;

    @NotNull
    private final AppLocalesProvider appLocalesProvider;

    @NotNull
    private final InterfaceC5597e0<List<Locale>> availableLocales;

    @NotNull
    private final InterfaceC5597e0<Integer> indexOfSelectedOption;

    @NotNull
    private final InterfaceC5597e0<Boolean> isVisible;

    @NotNull
    private final InterfaceC5604i<List<EGDSRadioButtonAttributes>> languageOptions;

    @NotNull
    private final InterfaceC5625s0<LanguageSelectDialogState> languageSelectDialogState;

    @NotNull
    private final PointOfSaleSource pointOfSaleSource;

    @NotNull
    private final SettingUtilsWrapper settingUtils;

    @NotNull
    private final InterfaceC5625s0<LanguageSelectDialogState> state;

    @NotNull
    private final StringProvider stringProvider;

    @NotNull
    private final TnLEvaluator tnLEvaluator;
    public static final int $stable = 8;

    public LanguageSelectDialogViewModelDelegate(@NotNull AppLocalesProvider appLocalesProvider, @NotNull SettingUtilsWrapper settingUtils, @NotNull StringProvider stringProvider, @NotNull PointOfSaleSource pointOfSaleSource, @NotNull AppLifecycleMutator appLifecycleMutator, @NotNull TnLEvaluator tnLEvaluator) {
        Intrinsics.checkNotNullParameter(appLocalesProvider, "appLocalesProvider");
        Intrinsics.checkNotNullParameter(settingUtils, "settingUtils");
        Intrinsics.checkNotNullParameter(stringProvider, "stringProvider");
        Intrinsics.checkNotNullParameter(pointOfSaleSource, "pointOfSaleSource");
        Intrinsics.checkNotNullParameter(appLifecycleMutator, "appLifecycleMutator");
        Intrinsics.checkNotNullParameter(tnLEvaluator, "tnLEvaluator");
        this.appLocalesProvider = appLocalesProvider;
        this.settingUtils = settingUtils;
        this.stringProvider = stringProvider;
        this.pointOfSaleSource = pointOfSaleSource;
        this.appLifecycleMutator = appLifecycleMutator;
        this.tnLEvaluator = tnLEvaluator;
        InterfaceC5597e0<Boolean> interfaceC5597e0M25784a = C5629u0.m25784a(Boolean.FALSE);
        this.isVisible = interfaceC5597e0M25784a;
        final InterfaceC5597e0<List<Locale>> interfaceC5597e0M25784a2 = C5629u0.m25784a(C41063f.m123527n());
        this.availableLocales = interfaceC5597e0M25784a2;
        InterfaceC5604i interfaceC5604i = new InterfaceC5604i<List<? extends EGDSRadioButtonAttributes>>() { // from class: com.expedia.profile.settings.language.LanguageSelectDialogViewModelDelegate$special$$inlined$map$1

            /* compiled from: Emitters.kt */
            @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
            @SourceDebugExtension
            /* renamed from: com.expedia.profile.settings.language.LanguageSelectDialogViewModelDelegate$special$$inlined$map$1$2 */
            public static final class C178002<T> implements InterfaceC5606j {
                final /* synthetic */ InterfaceC5606j $this_unsafeFlow;
                final /* synthetic */ LanguageSelectDialogViewModelDelegate this$0;

                @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
                @DebugMetadata(m123674c = "com.expedia.profile.settings.language.LanguageSelectDialogViewModelDelegate$special$$inlined$map$1$2", m123675f = "LanguageSelectDialogViewModel.kt", m123676l = {50}, m123677m = "emit")
                /* renamed from: com.expedia.profile.settings.language.LanguageSelectDialogViewModelDelegate$special$$inlined$map$1$2$1, reason: invalid class name */
                public static final class AnonymousClass1 extends ContinuationImpl {
                    Object L$0;
                    int label;
                    /* synthetic */ Object result;

                    public AnonymousClass1(Continuation continuation) {
                        super(continuation);
                    }

                    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final Object invokeSuspend(Object obj) {
                        this.result = obj;
                        this.label |= Integer.MIN_VALUE;
                        return C178002.this.emit(null, this);
                    }
                }

                public C178002(InterfaceC5606j interfaceC5606j, LanguageSelectDialogViewModelDelegate languageSelectDialogViewModelDelegate) {
                    this.$this_unsafeFlow = interfaceC5606j;
                    this.this$0 = languageSelectDialogViewModelDelegate;
                }

                /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
                @Override // aw3.InterfaceC5606j
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                    To view partially-correct add '--show-bad-code' argument
                */
                public final java.lang.Object emit(java.lang.Object r13, kotlin.coroutines.Continuation r14) {
                    /*
                        r12 = this;
                        boolean r0 = r14 instanceof com.expedia.profile.settings.language.LanguageSelectDialogViewModelDelegate$special$$inlined$map$1.C178002.AnonymousClass1
                        if (r0 == 0) goto L13
                        r0 = r14
                        com.expedia.profile.settings.language.LanguageSelectDialogViewModelDelegate$special$$inlined$map$1$2$1 r0 = (com.expedia.profile.settings.language.LanguageSelectDialogViewModelDelegate$special$$inlined$map$1.C178002.AnonymousClass1) r0
                        int r1 = r0.label
                        r2 = -2147483648(0xffffffff80000000, float:-0.0)
                        r3 = r1 & r2
                        if (r3 == 0) goto L13
                        int r1 = r1 - r2
                        r0.label = r1
                        goto L18
                    L13:
                        com.expedia.profile.settings.language.LanguageSelectDialogViewModelDelegate$special$$inlined$map$1$2$1 r0 = new com.expedia.profile.settings.language.LanguageSelectDialogViewModelDelegate$special$$inlined$map$1$2$1
                        r0.<init>(r14)
                    L18:
                        java.lang.Object r14 = r0.result
                        java.lang.Object r1 = du3.C23268a.m68194g()
                        int r2 = r0.label
                        r3 = 1
                        if (r2 == 0) goto L31
                        if (r2 != r3) goto L29
                        kotlin.ResultKt.m122984b(r14)
                        goto L73
                    L29:
                        java.lang.IllegalStateException r12 = new java.lang.IllegalStateException
                        java.lang.String r13 = "call to 'resume' before 'invoke' with coroutine"
                        r12.<init>(r13)
                        throw r12
                    L31:
                        kotlin.ResultKt.m122984b(r14)
                        aw3.j r14 = r12.$this_unsafeFlow
                        java.util.List r13 = (java.util.List) r13
                        java.lang.Iterable r13 = (java.lang.Iterable) r13
                        java.util.ArrayList r2 = new java.util.ArrayList
                        r4 = 10
                        int r4 = kotlin.collections.C41064g.m123540y(r13, r4)
                        r2.<init>(r4)
                        java.util.Iterator r13 = r13.iterator()
                    L49:
                        boolean r4 = r13.hasNext()
                        if (r4 == 0) goto L6a
                        java.lang.Object r4 = r13.next()
                        java.util.Locale r4 = (java.util.Locale) r4
                        ad3.a r5 = new ad3.a
                        com.expedia.profile.settings.language.LanguageSelectDialogViewModelDelegate r6 = r12.this$0
                        java.lang.String r6 = com.expedia.profile.settings.language.LanguageSelectDialogViewModelDelegate.access$getLabel(r6, r4)
                        r10 = 14
                        r11 = 0
                        r7 = 0
                        r8 = 0
                        r9 = 0
                        r5.<init>(r6, r7, r8, r9, r10, r11)
                        r2.add(r5)
                        goto L49
                    L6a:
                        r0.label = r3
                        java.lang.Object r12 = r14.emit(r2, r0)
                        if (r12 != r1) goto L73
                        return r1
                    L73:
                        kotlin.Unit r12 = kotlin.Unit.f159932a
                        return r12
                    */
                    throw new UnsupportedOperationException("Method not decompiled: com.expedia.profile.settings.language.LanguageSelectDialogViewModelDelegate$special$$inlined$map$1.C178002.emit(java.lang.Object, kotlin.coroutines.Continuation):java.lang.Object");
                }
            }

            @Override // aw3.InterfaceC5604i
            public Object collect(InterfaceC5606j<? super List<? extends EGDSRadioButtonAttributes>> interfaceC5606j, Continuation continuation) {
                Object objCollect = interfaceC5597e0M25784a2.collect(new C178002(interfaceC5606j, this), continuation);
                return objCollect == C23268a.m68194g() ? objCollect : Unit.f159932a;
            }
        };
        this.languageOptions = interfaceC5604i;
        InterfaceC5597e0<Integer> interfaceC5597e0M25784a3 = C5629u0.m25784a(-1);
        this.indexOfSelectedOption = interfaceC5597e0M25784a3;
        InterfaceC5625s0<LanguageSelectDialogState> interfaceC5625s0M25683d0 = C5608k.m25683d0(C5608k.m25701n(interfaceC5597e0M25784a, interfaceC5604i, interfaceC5597e0M25784a3, new LanguageSelectDialogViewModelDelegate$state$1(null)), C4089e1.m18680a(this), InterfaceC5617o0.Companion.m25746b(InterfaceC5617o0.INSTANCE, 5000L, 0L, 2, null), new LanguageSelectDialogState(false, -1, C41063f.m123527n()));
        this.state = interfaceC5625s0M25683d0;
        this.languageSelectDialogState = interfaceC5625s0M25683d0;
    }

    private final List<Locale> getAvailableLocales() {
        String languageTag;
        boolean zIsVariant$default = TnLEvaluator.DefaultImpls.isVariant$default(this.tnLEvaluator, TnLMVTValue.ARABIC_LOCALE_ON_PICKER, false, 2, null);
        List<PointOfSaleLocale> posLocales = this.pointOfSaleSource.getPointOfSale().getPosLocales();
        Intrinsics.checkNotNullExpressionValue(posLocales, "getPosLocales(...)");
        ArrayList<PointOfSaleLocale> arrayList = new ArrayList();
        for (Object obj : posLocales) {
            PointOfSaleLocale pointOfSaleLocale = (PointOfSaleLocale) obj;
            if (!zIsVariant$default) {
                Intrinsics.m123812g(pointOfSaleLocale);
                Locale locale = PointOfSaleLocaleExtensionsKt.getLocale(pointOfSaleLocale);
                if (locale == null || (languageTag = locale.toLanguageTag()) == null || !C41405k.m130413P(languageTag, "ar", false, 2, null)) {
                }
            }
            arrayList.add(obj);
        }
        ArrayList arrayList2 = new ArrayList();
        for (PointOfSaleLocale pointOfSaleLocale2 : arrayList) {
            Intrinsics.m123812g(pointOfSaleLocale2);
            Locale locale2 = PointOfSaleLocaleExtensionsKt.getLocale(pointOfSaleLocale2);
            if (locale2 != null) {
                arrayList2.add(locale2);
            }
        }
        return arrayList2;
    }

    private final Locale getCurrentLocale() {
        return this.appLocalesProvider.getApplicationLocale();
    }

    private final int getIndexOfLocale(Locale locale, List<Locale> locales) {
        if (locale != null) {
            Iterator<Locale> it = locales.iterator();
            int i14 = 0;
            while (it.hasNext()) {
                if (Intrinsics.m123810e(it.next().toLanguageTag(), locale.toLanguageTag())) {
                    return i14;
                }
                i14++;
            }
        }
        return -1;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final String getLabel(Locale locale) {
        return locale.getDisplayLanguage(locale) + " (" + locale.getDisplayCountry(locale) + ")";
    }

    @Override // com.expedia.profile.settings.language.LanguageSelectDialogViewModel
    public void confirmSelectedLanguage() {
        Locale locale = (Locale) CollectionsKt.m123365x0(this.availableLocales.getValue(), this.indexOfSelectedOption.getValue().intValue());
        Locale currentLocale = getCurrentLocale();
        String languageTag = locale != null ? locale.toLanguageTag() : null;
        String languageTag2 = currentLocale != null ? currentLocale.toLanguageTag() : null;
        if (languageTag != null && !Intrinsics.m123810e(languageTag2, languageTag)) {
            this.settingUtils.saveSynchronously(this.stringProvider.fetch(C10001R.string.preference_point_of_sale_language_tag_key), languageTag);
            this.appLifecycleMutator.restartApp();
        }
        hideLanguageSelectDialog();
    }

    @Override // com.expedia.profile.settings.language.LanguageSelectDialogViewModel
    @NotNull
    public InterfaceC5625s0<LanguageSelectDialogState> getLanguageSelectDialogState() {
        return this.languageSelectDialogState;
    }

    @Override // com.expedia.profile.settings.language.LanguageSelectDialogViewModel
    public void hideLanguageSelectDialog() {
        this.isVisible.setValue(Boolean.FALSE);
    }

    @Override // com.expedia.profile.settings.language.LanguageSelectDialogViewModel
    public void selectLanguage(int index) {
        this.indexOfSelectedOption.setValue(Integer.valueOf(index));
    }

    @Override // com.expedia.profile.settings.language.LanguageSelectDialogViewModel
    public void showLanguageSelectDialog() {
        List<Locale> availableLocales = getAvailableLocales();
        int indexOfLocale = getIndexOfLocale(getCurrentLocale(), availableLocales);
        this.availableLocales.setValue(availableLocales);
        this.indexOfSelectedOption.setValue(Integer.valueOf(indexOfLocale));
        this.isVisible.setValue(Boolean.TRUE);
    }
}
