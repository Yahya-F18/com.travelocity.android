package com.expedia.bookings.activity;

import android.os.Bundle;
import androidx.compose.foundation.C2654u;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.expedia.bookings.engagement.appUpgrade.ForceUpgradeActivityViewModel;
import d12.C21085l;
import e12.ForceUpgradeScreenModel;
import e12.SDUIAppUpgradeData;
import hz2.C33416e;
import kotlin.C53493s2;
import kotlin.InterfaceC53426d3;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import p163d.C21021e;
import p658v0.C76975c;

/* compiled from: ForceUpgradeActivity.kt */
@Metadata(m122959d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0012\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rH\u0014R\u001e\u0010\u0004\u001a\u00020\u00058\u0006@\u0006X\u0087.¢\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\t¨\u0006\u000e"}, m122960d2 = {"Lcom/expedia/bookings/activity/ForceUpgradeActivity;", "Landroidx/activity/ComponentActivity;", "<init>", "()V", "viewModel", "Lcom/expedia/bookings/engagement/appUpgrade/ForceUpgradeActivityViewModel;", "getViewModel", "()Lcom/expedia/bookings/engagement/appUpgrade/ForceUpgradeActivityViewModel;", "setViewModel", "(Lcom/expedia/bookings/engagement/appUpgrade/ForceUpgradeActivityViewModel;)V", "onCreate", "", "savedInstanceState", "Landroid/os/Bundle;", "project_travelocityRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes3.dex */
public final class ForceUpgradeActivity extends Hilt_ForceUpgradeActivity {
    public static final int $stable = 8;
    public ForceUpgradeActivityViewModel viewModel;

    @NotNull
    public final ForceUpgradeActivityViewModel getViewModel() {
        ForceUpgradeActivityViewModel forceUpgradeActivityViewModel = this.viewModel;
        if (forceUpgradeActivityViewModel != null) {
            return forceUpgradeActivityViewModel;
        }
        Intrinsics.m123828w("viewModel");
        return null;
    }

    @Override // com.expedia.bookings.activity.Hilt_ForceUpgradeActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        C21021e.m61612b(this, null, C76975c.m241306c(113216620, true, new Function2<InterfaceC3048a, Integer, Unit>() { // from class: com.expedia.bookings.activity.ForceUpgradeActivity.onCreate.1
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
                    C3049b.m12472S(113216620, i14, -1, "com.expedia.bookings.activity.ForceUpgradeActivity.onCreate.<anonymous> (ForceUpgradeActivity.kt:22)");
                }
                C33416e c33416e = C33416e.f126056a;
                final ForceUpgradeActivity forceUpgradeActivity = ForceUpgradeActivity.this;
                c33416e.m99020b(C76975c.m241308e(1695901204, true, new Function2<InterfaceC3048a, Integer, Unit>() { // from class: com.expedia.bookings.activity.ForceUpgradeActivity.onCreate.1.1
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
                            C3049b.m12472S(1695901204, i15, -1, "com.expedia.bookings.activity.ForceUpgradeActivity.onCreate.<anonymous>.<anonymous> (ForceUpgradeActivity.kt:23)");
                        }
                        InterfaceC53426d3 interfaceC53426d3M167614a = C53493s2.m167614a(forceUpgradeActivity.getViewModel().getSessionStoreData(), null, null, interfaceC3048a2, 48, 2);
                        SDUIAppUpgradeData sDUIAppUpgradeData = (SDUIAppUpgradeData) interfaceC53426d3M167614a.getValue();
                        if ((sDUIAppUpgradeData != null ? sDUIAppUpgradeData.getForceUpgradeData() : null) != null) {
                            SDUIAppUpgradeData sDUIAppUpgradeData2 = (SDUIAppUpgradeData) interfaceC53426d3M167614a.getValue();
                            ForceUpgradeScreenModel forceUpgradeData = sDUIAppUpgradeData2 != null ? sDUIAppUpgradeData2.getForceUpgradeData() : null;
                            if (forceUpgradeData != null) {
                                ForceUpgradeActivity forceUpgradeActivity2 = forceUpgradeActivity;
                                C21085l.m62008x(ForceUpgradeScreenModel.m70092b(forceUpgradeData, forceUpgradeActivity2.getViewModel().getPhoneFrameResources(C2654u.m10476a(interfaceC3048a2, 0)), forceUpgradeActivity2.getViewModel().getAppMarkResource(), null, null, null, null, 60, null), interfaceC3048a2, ForceUpgradeScreenModel.f83586g);
                            }
                        }
                        if (C3049b.m12463J()) {
                            C3049b.m12471R();
                        }
                    }
                }, interfaceC3048a, 54), interfaceC3048a, (C33416e.f126058c << 3) | 6);
                if (C3049b.m12463J()) {
                    C3049b.m12471R();
                }
            }
        }), 1, null);
    }

    public final void setViewModel(@NotNull ForceUpgradeActivityViewModel forceUpgradeActivityViewModel) {
        Intrinsics.checkNotNullParameter(forceUpgradeActivityViewModel, "<set-?>");
        this.viewModel = forceUpgradeActivityViewModel;
    }
}
