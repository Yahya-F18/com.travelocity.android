package ge2;

import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import cd2.AbstractC7918j1;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import ge.EgdsCardinalLocalizedText;
import ge.EgdsFullScreenDialog;
import ke.UiPrimaryButton;
import kotlin.C53512x1;
import kotlin.InterfaceC53426d3;
import kotlin.InterfaceC53450i2;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import mv.LodgingCompareActionSheetFragment;
import org.jetbrains.annotations.NotNull;
import p391kv.PropertyCompareQuery;
import uz2.AbstractC76863d;

/* compiled from: PropertyCompareM1.kt */
@Metadata(m122959d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\u001aT\u0010\f\u001a\u00020\u000b2\u0012\u0010\u0003\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00020\u00010\u00002\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00042#\b\u0002\u0010\n\u001a\u001d\u0012\u0013\u0012\u00110\u0007¢\u0006\f\b\b\u0012\b\b\t\u0012\u0004\b\b(\n\u0012\u0004\u0012\u00020\u000b0\u0006H\u0007¢\u0006\u0004\b\f\u0010\r¨\u0006\u000e"}, m122960d2 = {"Ln0/d3;", "Luz2/d;", "Lkv/a$c;", "state", "Lge2/c0;", "lodgingCompareViewModel", "Lkotlin/Function1;", "Lcd2/j1;", "Lkotlin/ParameterName;", "name", "interaction", "", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Ln0/d3;Lge2/c0;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;II)V", "lodging_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: ge2.t0 */
/* loaded from: classes19.dex */
public final class C29764t0 {
    /* renamed from: c */
    public static final void m88788c(@NotNull final InterfaceC53426d3<? extends AbstractC76863d<PropertyCompareQuery.Data>> state, C29729c0 c29729c0, Function1<? super AbstractC7918j1, Unit> function1, InterfaceC3048a interfaceC3048a, final int i14, final int i15) {
        int i16;
        PropertyCompareQuery.Dialog dialog;
        LodgingCompareActionSheetFragment.Toolbar toolbar;
        LodgingCompareActionSheetFragment.ItemTemplate itemTemplate;
        LodgingCompareActionSheetFragment.CompareAction compareAction;
        UiPrimaryButton uiPrimaryButton;
        UiPrimaryButton.Analytics1 analytics;
        LodgingCompareActionSheetFragment.CompareActionStatus compareActionStatus;
        EgdsCardinalLocalizedText egdsCardinalLocalizedText;
        String compareActionPrompt;
        PropertyCompareQuery.ActionSheet actionSheet;
        LodgingCompareActionSheetFragment lodgingCompareActionSheetFragment;
        PropertyCompareQuery.ActionSheet actionSheet2;
        Intrinsics.checkNotNullParameter(state, "state");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(1322754358);
        if ((i15 & 1) != 0) {
            i16 = i14 | 6;
        } else if ((i14 & 6) == 0) {
            i16 = (interfaceC3048aMo12172C.mo12268t(state) ? 4 : 2) | i14;
        } else {
            i16 = i14;
        }
        int i17 = i15 & 2;
        if (i17 != 0) {
            i16 |= 48;
        } else if ((i14 & 48) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12268t(c29729c0) ? 32 : 16;
        }
        int i18 = i15 & 4;
        if (i18 != 0) {
            i16 |= 384;
        } else if ((i14 & 384) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12203Q(function1) ? 256 : 128;
        }
        if ((i16 & 147) == 146 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            EgdsFullScreenDialog egdsFullScreenDialog = null;
            if (i17 != 0) {
                c29729c0 = null;
            }
            if (i18 != 0) {
                interfaceC3048aMo12172C.mo12271u(-511877721);
                Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
                if (objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                    objMo12199O = new Function1() { // from class: ge2.r0
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return C29764t0.m88789d((AbstractC7918j1) obj);
                        }
                    };
                    interfaceC3048aMo12172C.mo12187I(objMo12199O);
                }
                function1 = (Function1) objMo12199O;
                interfaceC3048aMo12172C.mo12262r();
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(1322754358, i16, -1, "com.eg.shareduicomponents.lodging.propertyListing.propertycompare.PropertyCompareM1 (PropertyCompareM1.kt:15)");
            }
            if (c29729c0 != null) {
                AbstractC76863d<PropertyCompareQuery.Data> value = state.getValue();
                if (value instanceof AbstractC76863d.Success) {
                    AbstractC76863d.Success success = (AbstractC76863d.Success) value;
                    PropertyCompareQuery.PropertyCompare propertyCompare = ((PropertyCompareQuery.Data) success.mo240752a()).getPropertyCompare();
                    LodgingCompareActionSheetFragment lodgingCompareActionSheetFragment2 = (propertyCompare == null || (actionSheet2 = propertyCompare.getActionSheet()) == null) ? null : actionSheet2.getLodgingCompareActionSheetFragment();
                    PropertyCompareQuery.PropertyCompare propertyCompare2 = ((PropertyCompareQuery.Data) success.mo240752a()).getPropertyCompare();
                    LodgingCompareActionSheetFragment.CancelAction cancelAction = (propertyCompare2 == null || (actionSheet = propertyCompare2.getActionSheet()) == null || (lodgingCompareActionSheetFragment = actionSheet.getLodgingCompareActionSheetFragment()) == null) ? null : lodgingCompareActionSheetFragment.getCancelAction();
                    if (lodgingCompareActionSheetFragment2 != null) {
                        c29729c0.m88679l4(Integer.valueOf(lodgingCompareActionSheetFragment2.getMaxCount()).intValue());
                    }
                    if (lodgingCompareActionSheetFragment2 != null && (compareActionPrompt = lodgingCompareActionSheetFragment2.getCompareActionPrompt()) != null) {
                        c29729c0.m88671d4(compareActionPrompt);
                    }
                    if (lodgingCompareActionSheetFragment2 != null && (compareActionStatus = lodgingCompareActionSheetFragment2.getCompareActionStatus()) != null && (egdsCardinalLocalizedText = compareActionStatus.getEgdsCardinalLocalizedText()) != null) {
                        c29729c0.m88675h4(egdsCardinalLocalizedText);
                    }
                    c29729c0.m88672e4((lodgingCompareActionSheetFragment2 == null || (compareAction = lodgingCompareActionSheetFragment2.getCompareAction()) == null || (uiPrimaryButton = compareAction.getUiPrimaryButton()) == null || (analytics = uiPrimaryButton.getAnalytics()) == null) ? null : analytics.getClientSideAnalytics());
                    c29729c0.m88670c4(cancelAction);
                    c29729c0.m88673f4((lodgingCompareActionSheetFragment2 == null || (itemTemplate = lodgingCompareActionSheetFragment2.getItemTemplate()) == null) ? null : itemTemplate.getLodgingCompareActionSheetItemTemplateFragment());
                    c29729c0.m88674g4((lodgingCompareActionSheetFragment2 == null || (toolbar = lodgingCompareActionSheetFragment2.getToolbar()) == null) ? null : toolbar.getLodgingCompareActionSheetToolbarFragment());
                    if (propertyCompare != null && (dialog = propertyCompare.getDialog()) != null) {
                        egdsFullScreenDialog = dialog.getEgdsFullScreenDialog();
                    }
                    c29729c0.m88676i4(egdsFullScreenDialog);
                } else if (value instanceof AbstractC76863d.Error) {
                    AbstractC76863d.Error error = (AbstractC76863d.Error) value;
                    function1.invoke(new AbstractC7918j1.l(error.m240754c(), error.getThrowable()));
                }
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        final C29729c0 c29729c02 = c29729c0;
        final Function1<? super AbstractC7918j1, Unit> function12 = function1;
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: ge2.s0
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C29764t0.m88790e(state, c29729c02, function12, i14, i15, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: d */
    public static final Unit m88789d(AbstractC7918j1 it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.f159932a;
    }

    /* renamed from: e */
    public static final Unit m88790e(InterfaceC53426d3 interfaceC53426d3, C29729c0 c29729c0, Function1 function1, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m88788c(interfaceC53426d3, c29729c0, function1, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }
}
