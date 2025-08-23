package com.p063eg.checkout.presentation.confirmation;

import android.os.Bundle;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.expedia.bookings.utils.theme.AppThemeKt;
import com.p063eg.checkout.C8905a;
import hz2.C33416e;
import jk0.C37017b;
import kotlin.C53482q;
import kotlin.C53504v1;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import p163d.C21021e;
import p658v0.C76975c;
import uk0.C75874k;
import yk0.C85666f;
import yk0.C85668h;

/* compiled from: ConfirmationScreenPreviewActivity.kt */
@Metadata(m122959d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0019\u0010\u0007\u001a\u00020\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0014¢\u0006\u0004\b\u0007\u0010\bR\"\u0010\n\u001a\u00020\t8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b\n\u0010\u000b\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000fR\"\u0010\u0011\u001a\u00020\u00108\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014\"\u0004\b\u0015\u0010\u0016¨\u0006\u0017"}, m122960d2 = {"Lcom/eg/checkout/presentation/confirmation/ConfirmationScreenPreviewActivity;", "Lcom/expedia/bookings/androidcommon/ui/AbstractAppCompatActivity;", "<init>", "()V", "Landroid/os/Bundle;", "savedInstanceState", "", "onCreate", "(Landroid/os/Bundle;)V", "Lyk0/f;", "telemetryProvider", "Lyk0/f;", "getTelemetryProvider", "()Lyk0/f;", "setTelemetryProvider", "(Lyk0/f;)V", "Lcom/eg/checkout/a;", "checkoutNavigator", "Lcom/eg/checkout/a;", "getCheckoutNavigator", "()Lcom/eg/checkout/a;", "setCheckoutNavigator", "(Lcom/eg/checkout/a;)V", "checkout_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes17.dex */
public final class ConfirmationScreenPreviewActivity extends Hilt_ConfirmationScreenPreviewActivity {
    public static final int $stable = 8;
    public C8905a checkoutNavigator;
    public C85666f telemetryProvider;

    /* compiled from: ConfirmationScreenPreviewActivity.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: com.eg.checkout.presentation.confirmation.ConfirmationScreenPreviewActivity$a */
    public static final class C8926a implements Function2<InterfaceC3048a, Integer, Unit> {

        /* compiled from: ConfirmationScreenPreviewActivity.kt */
        @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
        /* renamed from: com.eg.checkout.presentation.confirmation.ConfirmationScreenPreviewActivity$a$a */
        public static final class a implements Function2<InterfaceC3048a, Integer, Unit> {

            /* renamed from: d */
            public final /* synthetic */ ConfirmationScreenPreviewActivity f44504d;

            /* compiled from: ConfirmationScreenPreviewActivity.kt */
            @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
            /* renamed from: com.eg.checkout.presentation.confirmation.ConfirmationScreenPreviewActivity$a$a$a, reason: collision with other inner class name */
            public static final class C89373a implements Function2<InterfaceC3048a, Integer, Unit> {

                /* renamed from: d */
                public final /* synthetic */ ConfirmationScreenPreviewActivity f44505d;

                public C89373a(ConfirmationScreenPreviewActivity confirmationScreenPreviewActivity) {
                    this.f44505d = confirmationScreenPreviewActivity;
                }

                /* renamed from: a */
                public final void m35634a(InterfaceC3048a interfaceC3048a, int i14) {
                    if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                        interfaceC3048a.mo12256p();
                        return;
                    }
                    if (C3049b.m12463J()) {
                        C3049b.m12472S(-1886520801, i14, -1, "com.eg.checkout.presentation.confirmation.ConfirmationScreenPreviewActivity.onCreate.<anonymous>.<anonymous>.<anonymous> (ConfirmationScreenPreviewActivity.kt:29)");
                    }
                    C53482q.m167586b(new C53504v1[]{C37017b.m110585c().m167645d(this.f44505d.getCheckoutNavigator()), C85668h.m269101f().m167645d(this.f44505d.getTelemetryProvider())}, C75874k.f307319a.m237685a(), interfaceC3048a, C53504v1.f214261i | 48);
                    if (C3049b.m12463J()) {
                        C3049b.m12471R();
                    }
                }

                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
                    m35634a(interfaceC3048a, num.intValue());
                    return Unit.f159932a;
                }
            }

            public a(ConfirmationScreenPreviewActivity confirmationScreenPreviewActivity) {
                this.f44504d = confirmationScreenPreviewActivity;
            }

            /* renamed from: a */
            public final void m35633a(InterfaceC3048a interfaceC3048a, int i14) {
                if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                    interfaceC3048a.mo12256p();
                    return;
                }
                if (C3049b.m12463J()) {
                    C3049b.m12472S(2041688183, i14, -1, "com.eg.checkout.presentation.confirmation.ConfirmationScreenPreviewActivity.onCreate.<anonymous>.<anonymous> (ConfirmationScreenPreviewActivity.kt:28)");
                }
                C33416e.f126056a.m99020b(C76975c.m241308e(-1886520801, true, new C89373a(this.f44504d), interfaceC3048a, 54), interfaceC3048a, (C33416e.f126058c << 3) | 6);
                if (C3049b.m12463J()) {
                    C3049b.m12471R();
                }
            }

            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
                m35633a(interfaceC3048a, num.intValue());
                return Unit.f159932a;
            }
        }

        public C8926a() {
        }

        /* renamed from: a */
        public final void m35632a(InterfaceC3048a interfaceC3048a, int i14) {
            if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(1223451404, i14, -1, "com.eg.checkout.presentation.confirmation.ConfirmationScreenPreviewActivity.onCreate.<anonymous> (ConfirmationScreenPreviewActivity.kt:27)");
            }
            AppThemeKt.AppTheme(C76975c.m241308e(2041688183, true, new a(ConfirmationScreenPreviewActivity.this), interfaceC3048a, 54), interfaceC3048a, 6);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            m35632a(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    @NotNull
    public final C8905a getCheckoutNavigator() {
        C8905a c8905a = this.checkoutNavigator;
        if (c8905a != null) {
            return c8905a;
        }
        Intrinsics.m123828w("checkoutNavigator");
        return null;
    }

    @NotNull
    public final C85666f getTelemetryProvider() {
        C85666f c85666f = this.telemetryProvider;
        if (c85666f != null) {
            return c85666f;
        }
        Intrinsics.m123828w("telemetryProvider");
        return null;
    }

    @Override // com.p063eg.checkout.presentation.confirmation.Hilt_ConfirmationScreenPreviewActivity, com.expedia.bookings.androidcommon.p071ui.AbstractAppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        C21021e.m61612b(this, null, C76975c.m241306c(1223451404, true, new C8926a()), 1, null);
    }

    public final void setCheckoutNavigator(@NotNull C8905a c8905a) {
        Intrinsics.checkNotNullParameter(c8905a, "<set-?>");
        this.checkoutNavigator = c8905a;
    }

    public final void setTelemetryProvider(@NotNull C85666f c85666f) {
        Intrinsics.checkNotNullParameter(c85666f, "<set-?>");
        this.telemetryProvider = c85666f;
    }
}
