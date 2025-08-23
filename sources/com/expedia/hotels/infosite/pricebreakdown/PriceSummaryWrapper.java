package com.expedia.hotels.infosite.pricebreakdown;

import android.content.Context;
import android.util.AttributeSet;
import android.widget.FrameLayout;
import androidx.compose.p019ui.platform.ComposeView;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.expediagroup.p150ui.platform.mojo.protocol.model.ListElement;
import com.p063eg.shareduicomponents.pricesummary.PriceSummaryData;
import com.p063eg.shareduicomponents.pricesummary.PriceSummaryKt;
import kotlin.Function0;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import p658v0.C76975c;

/* compiled from: PriceSummaryWrapper.kt */
@Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001B'\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ)\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u000b\u001a\u00020\n2\b\b\u0002\u0010\f\u001a\u00020\u00062\b\b\u0002\u0010\u000e\u001a\u00020\r¢\u0006\u0004\b\u0010\u0010\u0011R\u001a\u0010\u0013\u001a\u00020\u00128\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016¨\u0006\u0017"}, m122960d2 = {"Lcom/expedia/hotels/infosite/pricebreakdown/PriceSummaryWrapper;", "Landroid/widget/FrameLayout;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "", "defStyleAttr", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "Lcom/eg/shareduicomponents/pricesummary/c;", "priceDetails", ListElement.JSON_PROPERTY_ORIENTATION, "", "strikePriceVisibility", "", "setContent", "(Lcom/eg/shareduicomponents/pricesummary/c;IZ)V", "Landroidx/compose/ui/platform/ComposeView;", "composeView", "Landroidx/compose/ui/platform/ComposeView;", "getComposeView$hotels_release", "()Landroidx/compose/ui/platform/ComposeView;", "hotels_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public final class PriceSummaryWrapper extends FrameLayout {
    public static final int $stable = ComposeView.f19384f;

    @NotNull
    private final ComposeView composeView;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public PriceSummaryWrapper(@NotNull Context context) {
        this(context, null, 0, 6, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    public static /* synthetic */ void setContent$default(PriceSummaryWrapper priceSummaryWrapper, PriceSummaryData priceSummaryData, int i14, boolean z14, int i15, Object obj) {
        if ((i15 & 2) != 0) {
            i14 = 1;
        }
        if ((i15 & 4) != 0) {
            z14 = true;
        }
        priceSummaryWrapper.setContent(priceSummaryData, i14, z14);
    }

    @NotNull
    /* renamed from: getComposeView$hotels_release, reason: from getter */
    public final ComposeView getComposeView() {
        return this.composeView;
    }

    public final void setContent(@NotNull final PriceSummaryData priceDetails, final int orientation, final boolean strikePriceVisibility) {
        Intrinsics.checkNotNullParameter(priceDetails, "priceDetails");
        this.composeView.setContent(C76975c.m241306c(1692533962, true, new Function2<InterfaceC3048a, Integer, Unit>() { // from class: com.expedia.hotels.infosite.pricebreakdown.PriceSummaryWrapper.setContent.1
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
                    C3049b.m12472S(1692533962, i14, -1, "com.expedia.hotels.infosite.pricebreakdown.PriceSummaryWrapper.setContent.<anonymous> (PriceSummaryWrapper.kt:27)");
                }
                final PriceSummaryData priceSummaryData = priceDetails;
                final int i15 = orientation;
                final boolean z14 = strikePriceVisibility;
                Function0.m31516e(C76975c.m241308e(1804909284, true, new Function2<InterfaceC3048a, Integer, Unit>() { // from class: com.expedia.hotels.infosite.pricebreakdown.PriceSummaryWrapper.setContent.1.1
                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a2, Integer num) {
                        invoke(interfaceC3048a2, num.intValue());
                        return Unit.f159932a;
                    }

                    public final void invoke(InterfaceC3048a interfaceC3048a2, int i16) {
                        if ((i16 & 3) == 2 && interfaceC3048a2.mo12229d()) {
                            interfaceC3048a2.mo12256p();
                            return;
                        }
                        if (C3049b.m12463J()) {
                            C3049b.m12472S(1804909284, i16, -1, "com.expedia.hotels.infosite.pricebreakdown.PriceSummaryWrapper.setContent.<anonymous>.<anonymous> (PriceSummaryWrapper.kt:28)");
                        }
                        PriceSummaryKt.m36614H0(null, null, priceSummaryData, null, i15, z14, false, false, false, false, false, null, null, interfaceC3048a2, PriceSummaryData.f45741v << 6, 0, 8139);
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
    public PriceSummaryWrapper(@NotNull Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    public /* synthetic */ PriceSummaryWrapper(Context context, AttributeSet attributeSet, int i14, int i15, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i15 & 2) != 0 ? null : attributeSet, (i15 & 4) != 0 ? 0 : i14);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public PriceSummaryWrapper(@NotNull Context context, AttributeSet attributeSet, int i14) {
        super(context, attributeSet, i14);
        Intrinsics.checkNotNullParameter(context, "context");
        ComposeView composeView = new ComposeView(context, null, 0, 6, null);
        this.composeView = composeView;
        addView(composeView);
    }
}
