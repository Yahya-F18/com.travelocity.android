package com.expedia.packages.udp.ancillary;

import android.content.Context;
import android.util.AttributeSet;
import android.widget.FrameLayout;
import androidx.compose.p019ui.platform.ComposeView;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.expedia.bookings.utils.theme.AppThemeKt;
import com.expedia.flights.rateDetails.ancillary.AncillaryInputData;
import hz2.C33416e;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import l22.C42811x;
import md0.FlightsAncillaryCriteriaInput;
import md0.d01;
import org.jetbrains.annotations.NotNull;
import p658v0.C76975c;
import q22.AncillaryCardActions;
import q22.PreLoadAncillaryCardSection;
import ro.AndroidFlightsAncillarySummaryLoadingQuery;
import rz2.C66903q;
import tz2.InterfaceC74591w;

/* compiled from: PackageAncillaryWrapperView.kt */
@Metadata(m122959d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B'\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\b\u0010\u000e\u001a\u00020\u000bH\u0002J\u000e\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u0012R\u0011\u0010\n\u001a\u00020\u000b¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\r¨\u0006\u0013"}, m122960d2 = {"Lcom/expedia/packages/udp/ancillary/PackageAncillaryWrapperView;", "Landroid/widget/FrameLayout;", "context", "Landroid/content/Context;", "attrs", "Landroid/util/AttributeSet;", "defStyleAttr", "", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "view", "Landroidx/compose/ui/platform/ComposeView;", "getView", "()Landroidx/compose/ui/platform/ComposeView;", "createCompose", "setContent", "", "ancillaryInputData", "Lcom/expedia/flights/rateDetails/ancillary/AncillaryInputData;", "packages_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes6.dex */
public final class PackageAncillaryWrapperView extends FrameLayout {
    public static final int $stable = ComposeView.f19384f;

    @NotNull
    private final ComposeView view;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public PackageAncillaryWrapperView(@NotNull Context context) {
        this(context, null, 0, 6, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    private final ComposeView createCompose() {
        setVisibility(0);
        this.view.setVisibility(0);
        removeAllViews();
        addView(this.view);
        return this.view;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit setContent$lambda$0(PackageAncillaryWrapperView packageAncillaryWrapperView) {
        packageAncillaryWrapperView.setVisibility(8);
        return Unit.f159932a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit setContent$lambda$1(AncillaryInputData ancillaryInputData, AndroidFlightsAncillarySummaryLoadingQuery.Data it) {
        Intrinsics.checkNotNullParameter(it, "it");
        ancillaryInputData.getFlightsAncillarySelectionData().invoke(it);
        return Unit.f159932a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit setContent$lambda$2(AncillaryInputData ancillaryInputData, d01 it) {
        Intrinsics.checkNotNullParameter(it, "it");
        ancillaryInputData.getOnDisplayActionData().invoke(it);
        return Unit.f159932a;
    }

    @NotNull
    public final ComposeView getView() {
        return this.view;
    }

    public final void setContent(@NotNull final AncillaryInputData ancillaryInputData) {
        Intrinsics.checkNotNullParameter(ancillaryInputData, "ancillaryInputData");
        final AncillaryCardActions ancillaryCardActions = new AncillaryCardActions(ancillaryInputData.getFlightsAncillarySelectionAction(), ancillaryInputData.getFareUpgradeAction(), new Function0() { // from class: com.expedia.packages.udp.ancillary.a
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return PackageAncillaryWrapperView.setContent$lambda$0(this.f53895d);
            }
        }, new Function1() { // from class: com.expedia.packages.udp.ancillary.b
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return PackageAncillaryWrapperView.setContent$lambda$1(ancillaryInputData, (AndroidFlightsAncillarySummaryLoadingQuery.Data) obj);
            }
        }, new Function1() { // from class: com.expedia.packages.udp.ancillary.c
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return PackageAncillaryWrapperView.setContent$lambda$2(ancillaryInputData, (d01) obj);
            }
        });
        createCompose().setContent(C76975c.m241306c(492710274, true, new Function2<InterfaceC3048a, Integer, Unit>() { // from class: com.expedia.packages.udp.ancillary.PackageAncillaryWrapperView.setContent.1
            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
                invoke(interfaceC3048a, num.intValue());
                return Unit.f159932a;
            }

            public final void invoke(InterfaceC3048a interfaceC3048a, int i14) {
                if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                    interfaceC3048a.mo12256p();
                    return;
                }
                if (C3049b.m12463J()) {
                    C3049b.m12472S(492710274, i14, -1, "com.expedia.packages.udp.ancillary.PackageAncillaryWrapperView.setContent.<anonymous> (PackageAncillaryWrapperView.kt:40)");
                }
                final AncillaryInputData ancillaryInputData2 = ancillaryInputData;
                final AncillaryCardActions ancillaryCardActions2 = ancillaryCardActions;
                AppThemeKt.AppTheme(C76975c.m241308e(-533535433, true, new Function2<InterfaceC3048a, Integer, Unit>() { // from class: com.expedia.packages.udp.ancillary.PackageAncillaryWrapperView.setContent.1.1
                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a2, Integer num) {
                        invoke(interfaceC3048a2, num.intValue());
                        return Unit.f159932a;
                    }

                    public final void invoke(InterfaceC3048a interfaceC3048a2, int i15) {
                        if ((i15 & 3) == 2 && interfaceC3048a2.mo12229d()) {
                            interfaceC3048a2.mo12256p();
                            return;
                        }
                        if (C3049b.m12463J()) {
                            C3049b.m12472S(-533535433, i15, -1, "com.expedia.packages.udp.ancillary.PackageAncillaryWrapperView.setContent.<anonymous>.<anonymous> (PackageAncillaryWrapperView.kt:41)");
                        }
                        InterfaceC74591w packageTracking = ancillaryInputData2.getPackageTracking();
                        final AncillaryInputData ancillaryInputData3 = ancillaryInputData2;
                        final AncillaryCardActions ancillaryCardActions3 = ancillaryCardActions2;
                        C66903q.m209707F(packageTracking, C76975c.m241308e(537342499, true, new Function2<InterfaceC3048a, Integer, Unit>() { // from class: com.expedia.packages.udp.ancillary.PackageAncillaryWrapperView.setContent.1.1.1
                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a3, Integer num) {
                                invoke(interfaceC3048a3, num.intValue());
                                return Unit.f159932a;
                            }

                            public final void invoke(InterfaceC3048a interfaceC3048a3, int i16) {
                                if ((i16 & 3) == 2 && interfaceC3048a3.mo12229d()) {
                                    interfaceC3048a3.mo12256p();
                                    return;
                                }
                                if (C3049b.m12463J()) {
                                    C3049b.m12472S(537342499, i16, -1, "com.expedia.packages.udp.ancillary.PackageAncillaryWrapperView.setContent.<anonymous>.<anonymous>.<anonymous> (PackageAncillaryWrapperView.kt:42)");
                                }
                                C33416e c33416e = C33416e.f126056a;
                                final AncillaryInputData ancillaryInputData4 = ancillaryInputData3;
                                final AncillaryCardActions ancillaryCardActions4 = ancillaryCardActions3;
                                c33416e.m99020b(C76975c.m241308e(752459723, true, new Function2<InterfaceC3048a, Integer, Unit>() { // from class: com.expedia.packages.udp.ancillary.PackageAncillaryWrapperView.setContent.1.1.1.1
                                    @Override // kotlin.jvm.functions.Function2
                                    public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a4, Integer num) {
                                        invoke(interfaceC3048a4, num.intValue());
                                        return Unit.f159932a;
                                    }

                                    public final void invoke(InterfaceC3048a interfaceC3048a4, int i17) {
                                        if ((i17 & 3) == 2 && interfaceC3048a4.mo12229d()) {
                                            interfaceC3048a4.mo12256p();
                                            return;
                                        }
                                        if (C3049b.m12463J()) {
                                            C3049b.m12472S(752459723, i17, -1, "com.expedia.packages.udp.ancillary.PackageAncillaryWrapperView.setContent.<anonymous>.<anonymous>.<anonymous>.<anonymous> (PackageAncillaryWrapperView.kt:43)");
                                        }
                                        FlightsAncillaryCriteriaInput ancillaryCriteriaInput = ancillaryInputData4.getAncillaryCriteriaInput();
                                        if (ancillaryCriteriaInput != null) {
                                            AncillaryCardActions ancillaryCardActions5 = ancillaryCardActions4;
                                            AncillaryInputData ancillaryInputData5 = ancillaryInputData4;
                                            C42811x.m135026b(null, ancillaryCriteriaInput, ancillaryCardActions5, ancillaryInputData5.getInlineErrorMessage(), ancillaryInputData5.getCachedAncillaryData(), false, null, interfaceC3048a4, (AncillaryCardActions.f246013f << 6) | (PreLoadAncillaryCardSection.f246054c << 12), 97);
                                        }
                                        if (C3049b.m12463J()) {
                                            C3049b.m12471R();
                                        }
                                    }
                                }, interfaceC3048a3, 54), interfaceC3048a3, (C33416e.f126058c << 3) | 6);
                                if (C3049b.m12463J()) {
                                    C3049b.m12471R();
                                }
                            }
                        }, interfaceC3048a2, 54), interfaceC3048a2, 48);
                        if (C3049b.m12463J()) {
                            C3049b.m12471R();
                        }
                    }
                }, interfaceC3048a, 54), interfaceC3048a, 6);
                if (C3049b.m12463J()) {
                    C3049b.m12471R();
                }
            }
        }));
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public PackageAncillaryWrapperView(@NotNull Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    public /* synthetic */ PackageAncillaryWrapperView(Context context, AttributeSet attributeSet, int i14, int i15, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i15 & 2) != 0 ? null : attributeSet, (i15 & 4) != 0 ? 0 : i14);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public PackageAncillaryWrapperView(@NotNull Context context, AttributeSet attributeSet, int i14) {
        super(context, attributeSet, i14);
        Intrinsics.checkNotNullParameter(context, "context");
        this.view = new ComposeView(context, attributeSet, i14);
    }
}
