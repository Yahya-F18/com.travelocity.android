package com.expedia.profile.connections;

import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.google.android.libraries.places.api.model.PlaceTypes;
import hz2.C33416e;
import kotlin.C36998z6;
import kotlin.Function0;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import p163d.C21021e;
import p658v0.C76975c;

/* compiled from: ConnectionsActivity.kt */
@Metadata(m122959d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0012\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007H\u0014¨\u0006\b"}, m122960d2 = {"Lcom/expedia/profile/connections/ConnectionsActivity;", "Landroidx/appcompat/app/AppCompatActivity;", "<init>", "()V", "onCreate", "", "savedInstanceState", "Landroid/os/Bundle;", "profile_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes6.dex */
public final class ConnectionsActivity extends AppCompatActivity {
    public static final int $stable = 0;

    @Override // androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        final String stringExtra = getIntent().getStringExtra(PlaceTypes.ROUTE);
        C21021e.m61612b(this, null, C76975c.m241306c(1502230741, true, new Function2<InterfaceC3048a, Integer, Unit>() { // from class: com.expedia.profile.connections.ConnectionsActivity.onCreate.1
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
                    C3049b.m12472S(1502230741, i14, -1, "com.expedia.profile.connections.ConnectionsActivity.onCreate.<anonymous> (ConnectionsActivity.kt:16)");
                }
                C33416e c33416e = C33416e.f126056a;
                final String str = stringExtra;
                c33416e.m99020b(C76975c.m241308e(-1210051971, true, new Function2<InterfaceC3048a, Integer, Unit>() { // from class: com.expedia.profile.connections.ConnectionsActivity.onCreate.1.1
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
                            C3049b.m12472S(-1210051971, i15, -1, "com.expedia.profile.connections.ConnectionsActivity.onCreate.<anonymous>.<anonymous> (ConnectionsActivity.kt:17)");
                        }
                        final String str2 = str;
                        Function0.m31514c(C76975c.m241308e(189030760, true, new Function2<InterfaceC3048a, Integer, Unit>() { // from class: com.expedia.profile.connections.ConnectionsActivity.onCreate.1.1.1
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
                                    C3049b.m12472S(189030760, i16, -1, "com.expedia.profile.connections.ConnectionsActivity.onCreate.<anonymous>.<anonymous>.<anonymous> (ConnectionsActivity.kt:18)");
                                }
                                if (Intrinsics.m123810e(str2, "connections")) {
                                    interfaceC3048a3.mo12271u(1016371320);
                                    C36998z6.m110500Q(interfaceC3048a3, 0);
                                    interfaceC3048a3.mo12262r();
                                } else {
                                    interfaceC3048a3.mo12271u(1016443798);
                                    C36998z6.m110502S(interfaceC3048a3, 0);
                                    interfaceC3048a3.mo12262r();
                                }
                                if (C3049b.m12463J()) {
                                    C3049b.m12471R();
                                }
                            }
                        }, interfaceC3048a2, 54), interfaceC3048a2, 6);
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
}
