package com.expedia.travellerwallet.fragment;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.compose.p019ui.platform.ComposeView;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import androidx.fragment.app.Fragment;
import com.expedia.bookings.utils.theme.AppThemeKt;
import com.expedia.travellerwallet.C17998R;
import com.expedia.travellerwallet.SharedUIWrapper;
import hz2.C33416e;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import p658v0.C76975c;

/* compiled from: SharedUIFragment.kt */
@Metadata(m122959d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0007\b'\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\t\u001a\u00020\u0006H'¢\u0006\u0004\b\t\u0010\nJ-\u0010\u0012\u001a\u0004\u0018\u00010\u00112\u0006\u0010\f\u001a\u00020\u000b2\b\u0010\u000e\u001a\u0004\u0018\u00010\r2\b\u0010\u0010\u001a\u0004\u0018\u00010\u000fH\u0016¢\u0006\u0004\b\u0012\u0010\u0013J!\u0010\u0014\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u00112\b\u0010\u0010\u001a\u0004\u0018\u00010\u000fH\u0016¢\u0006\u0004\b\u0014\u0010\u0015R\"\u0010\u0017\u001a\u00020\u00168\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0019\u0010\u001a\"\u0004\b\u001b\u0010\u001c¨\u0006\u001d"}, m122960d2 = {"Lcom/expedia/travellerwallet/fragment/SharedUIFragment;", "Landroidx/fragment/app/Fragment;", "<init>", "()V", "Landroidx/compose/ui/platform/ComposeView;", "view", "", "setSharedUiContent", "(Landroidx/compose/ui/platform/ComposeView;)V", "View", "(Landroidx/compose/runtime/a;I)V", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "Landroid/os/Bundle;", "savedInstanceState", "Landroid/view/View;", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "Lcom/expedia/travellerwallet/SharedUIWrapper;", "uiWrapper", "Lcom/expedia/travellerwallet/SharedUIWrapper;", "getUiWrapper", "()Lcom/expedia/travellerwallet/SharedUIWrapper;", "setUiWrapper", "(Lcom/expedia/travellerwallet/SharedUIWrapper;)V", "traveller-wallet_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes6.dex */
public abstract class SharedUIFragment extends Fragment {
    public static final int $stable = 8;
    public SharedUIWrapper uiWrapper;

    private final void setSharedUiContent(ComposeView view) {
        view.setContent(C76975c.m241306c(1878304646, true, new Function2<InterfaceC3048a, Integer, Unit>() { // from class: com.expedia.travellerwallet.fragment.SharedUIFragment.setSharedUiContent.1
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
                    C3049b.m12472S(1878304646, i14, -1, "com.expedia.travellerwallet.fragment.SharedUIFragment.setSharedUiContent.<anonymous> (SharedUIFragment.kt:37)");
                }
                final SharedUIFragment sharedUIFragment = SharedUIFragment.this;
                AppThemeKt.AppTheme(C76975c.m241308e(-1266432527, true, new Function2<InterfaceC3048a, Integer, Unit>() { // from class: com.expedia.travellerwallet.fragment.SharedUIFragment.setSharedUiContent.1.1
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
                            C3049b.m12472S(-1266432527, i15, -1, "com.expedia.travellerwallet.fragment.SharedUIFragment.setSharedUiContent.<anonymous>.<anonymous> (SharedUIFragment.kt:38)");
                        }
                        C33416e c33416e = C33416e.f126056a;
                        final SharedUIFragment sharedUIFragment2 = sharedUIFragment;
                        c33416e.m99020b(C76975c.m241308e(882935705, true, new Function2<InterfaceC3048a, Integer, Unit>() { // from class: com.expedia.travellerwallet.fragment.SharedUIFragment.setSharedUiContent.1.1.1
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
                                    C3049b.m12472S(882935705, i16, -1, "com.expedia.travellerwallet.fragment.SharedUIFragment.setSharedUiContent.<anonymous>.<anonymous>.<anonymous> (SharedUIFragment.kt:39)");
                                }
                                sharedUIFragment2.View(interfaceC3048a3, 0);
                                if (C3049b.m12463J()) {
                                    C3049b.m12471R();
                                }
                            }
                        }, interfaceC3048a2, 54), interfaceC3048a2, (C33416e.f126058c << 3) | 6);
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

    public abstract void View(InterfaceC3048a interfaceC3048a, int i14);

    @NotNull
    public final SharedUIWrapper getUiWrapper() {
        SharedUIWrapper sharedUIWrapper = this.uiWrapper;
        if (sharedUIWrapper != null) {
            return sharedUIWrapper;
        }
        Intrinsics.m123828w("uiWrapper");
        return null;
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(@NotNull LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        return inflater.inflate(C17998R.layout.compose_fragment, container, false);
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(@NotNull View view, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(view, "view");
        setSharedUiContent((ComposeView) view);
    }

    public final void setUiWrapper(@NotNull SharedUIWrapper sharedUIWrapper) {
        Intrinsics.checkNotNullParameter(sharedUIWrapper, "<set-?>");
        this.uiWrapper = sharedUIWrapper;
    }
}
