package wz1;

import android.content.res.Resources;
import androidx.compose.p019ui.C3067R;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import c02.AbstractC7318s;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import jo.BundleAndSaveSheetContentFragment;
import jo.GenericDismissibleDiscoveryCard;
import jo.GenericDismissibleDiscoverySheetToolbar;
import ke.ClientSideAnalytics;
import kotlin.C20475j;
import kotlin.C53512x1;
import kotlin.InterfaceC53450i2;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import p607t1.C71330i;

/* compiled from: BundleAndSaveBottomSheet.kt */
@Metadata(m122959d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u001aA\u0010\n\u001a\u00020\u00062\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\u0012\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u00042\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00060\bH\u0007¢\u0006\u0004\b\n\u0010\u000b¨\u0006\f"}, m122960d2 = {"Lcq1/j;", "bottomSheetDialogHelper", "Ljo/q9$c;", "sheetContent", "Lkotlin/Function1;", "Lc02/s;", "", "interaction", "Lkotlin/Function0;", "content", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Lcq1/j;Ljo/q9$c;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/a;I)V", "discovery_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: wz1.f */
/* loaded from: classes19.dex */
public final class C81162f {
    /* renamed from: c */
    public static final void m256579c(@NotNull final C20475j bottomSheetDialogHelper, @NotNull final GenericDismissibleDiscoveryCard.DetailedContent sheetContent, @NotNull final Function1<? super AbstractC7318s, Unit> interaction, @NotNull final Function2<? super InterfaceC3048a, ? super Integer, Unit> content, InterfaceC3048a interfaceC3048a, final int i14) throws Resources.NotFoundException {
        int i15;
        BundleAndSaveSheetContentFragment.Toolbar toolbar;
        GenericDismissibleDiscoverySheetToolbar genericDismissibleDiscoverySheetToolbar;
        GenericDismissibleDiscoverySheetToolbar.Title title;
        Intrinsics.checkNotNullParameter(bottomSheetDialogHelper, "bottomSheetDialogHelper");
        Intrinsics.checkNotNullParameter(sheetContent, "sheetContent");
        Intrinsics.checkNotNullParameter(interaction, "interaction");
        Intrinsics.checkNotNullParameter(content, "content");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(305633106);
        if ((i14 & 6) == 0) {
            i15 = ((i14 & 8) == 0 ? interfaceC3048aMo12172C.mo12268t(bottomSheetDialogHelper) : interfaceC3048aMo12172C.mo12203Q(bottomSheetDialogHelper) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(sheetContent) ? 32 : 16;
        }
        if ((i14 & 384) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(interaction) ? 256 : 128;
        }
        if ((i14 & 3072) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(content) ? 2048 : 1024;
        }
        if ((i15 & 1171) == 1170 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(305633106, i15, -1, "com.eg.shareduicomponents.discovery.attach.BundleAndSaveBottomSheet (BundleAndSaveBottomSheet.kt:16)");
            }
            BundleAndSaveSheetContentFragment bundleAndSaveSheetContentFragment = sheetContent.getGenericDismissibleDiscoveryDetailedContent().getSheetContent().getBundleAndSaveSheetContentFragment();
            String primary = (bundleAndSaveSheetContentFragment == null || (toolbar = bundleAndSaveSheetContentFragment.getToolbar()) == null || (genericDismissibleDiscoverySheetToolbar = toolbar.getGenericDismissibleDiscoverySheetToolbar()) == null || (title = genericDismissibleDiscoverySheetToolbar.getTitle()) == null) ? null : title.getPrimary();
            if (primary == null) {
                primary = "";
            }
            String closeText = sheetContent.getGenericDismissibleDiscoveryDetailedContent().getSheet().getGenericDismissibleDiscoverySheetFragment().getCloseText();
            interfaceC3048aMo12172C.mo12271u(-411078242);
            if (closeText == null) {
                closeText = C71330i.m223057b(C3067R.string.close_sheet, interfaceC3048aMo12172C, 0);
            }
            interfaceC3048aMo12172C.mo12262r();
            interfaceC3048aMo12172C.mo12271u(-411067456);
            boolean zMo12203Q = interfaceC3048aMo12172C.mo12203Q(sheetContent) | ((i15 & 896) == 256);
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            if (zMo12203Q || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new Function0() { // from class: wz1.d
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return C81162f.m256580d(interaction, sheetContent);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            interfaceC3048aMo12172C.mo12262r();
            C81199s0.m256742d("Bundle and Save Bottom Sheet", primary, closeText, false, (Function0) objMo12199O, bottomSheetDialogHelper, content, interfaceC3048aMo12172C, (C20475j.f70343e << 15) | 3078 | ((i15 << 15) & 458752) | ((i15 << 9) & 3670016), 0);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: wz1.e
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C81162f.m256581e(bottomSheetDialogHelper, sheetContent, interaction, content, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: d */
    public static final Unit m256580d(Function1 function1, GenericDismissibleDiscoveryCard.DetailedContent detailedContent) {
        ClientSideAnalytics clientSideAnalytics = detailedContent.getGenericDismissibleDiscoveryDetailedContent().getSheet().getGenericDismissibleDiscoverySheetFragment().getCloseAnalytics().getClientSideAnalytics();
        BundleAndSaveSheetContentFragment bundleAndSaveSheetContentFragment = detailedContent.getGenericDismissibleDiscoveryDetailedContent().getSheetContent().getBundleAndSaveSheetContentFragment();
        function1.invoke(new AbstractC7318s.c(clientSideAnalytics, bundleAndSaveSheetContentFragment != null ? bundleAndSaveSheetContentFragment.getCloseSheetAnalytics() : null));
        return Unit.f159932a;
    }

    /* renamed from: e */
    public static final Unit m256581e(C20475j c20475j, GenericDismissibleDiscoveryCard.DetailedContent detailedContent, Function1 function1, Function2 function2, int i14, InterfaceC3048a interfaceC3048a, int i15) throws Resources.NotFoundException {
        m256579c(c20475j, detailedContent, function1, function2, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }
}
