package com.expedia.communications.fragment;

import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.compose.p019ui.platform.ComposeView;
import androidx.compose.p019ui.platform.InterfaceC3552y2;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import androidx.fragment.app.Fragment;
import com.expedia.communications.navigation.InboxNavigationKt;
import com.expedia.communications.p109vm.InboxViewModel;
import com.expedia.util.NotNullObservableProperty;
import kotlin.Function0;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.MutablePropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.properties.ReadWriteProperty;
import kotlin.reflect.KProperty;
import org.jetbrains.annotations.NotNull;
import p658v0.C76975c;
import va3.C77518a;

/* compiled from: InboxFragment.kt */
@Metadata(m122959d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J$\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u00122\b\u0010\u0013\u001a\u0004\u0018\u00010\u0014H\u0016R+\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0004\u001a\u00020\u00058F@GX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\b\u000b\u0010\f\u001a\u0004\b\u0007\u0010\b\"\u0004\b\t\u0010\n¨\u0006\u0015"}, m122960d2 = {"Lcom/expedia/communications/fragment/InboxFragment;", "Landroidx/fragment/app/Fragment;", "<init>", "()V", "<set-?>", "Lcom/expedia/communications/vm/InboxViewModel;", "inboxViewModel", "getInboxViewModel", "()Lcom/expedia/communications/vm/InboxViewModel;", "setInboxViewModel", "(Lcom/expedia/communications/vm/InboxViewModel;)V", "inboxViewModel$delegate", "Lkotlin/properties/ReadWriteProperty;", "onCreateView", "Landroid/view/View;", "inflater", "Landroid/view/LayoutInflater;", "container", "Landroid/view/ViewGroup;", "savedInstanceState", "Landroid/os/Bundle;", "communications_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes5.dex */
public final class InboxFragment extends Fragment {
    static final /* synthetic */ KProperty<Object>[] $$delegatedProperties = {Reflection.m123844h(new MutablePropertyReference1Impl(InboxFragment.class, "inboxViewModel", "getInboxViewModel()Lcom/expedia/communications/vm/InboxViewModel;", 0))};
    public static final int $stable = 8;

    /* renamed from: inboxViewModel$delegate, reason: from kotlin metadata */
    @NotNull
    private final ReadWriteProperty inboxViewModel = new NotNullObservableProperty<InboxViewModel>() { // from class: com.expedia.communications.fragment.InboxFragment$special$$inlined$notNullAndObservable$1
        @Override // com.expedia.util.NotNullObservableProperty
        public void afterChange(InboxViewModel newValue) {
            Intrinsics.checkNotNullParameter(newValue, "newValue");
        }
    };

    @NotNull
    public final InboxViewModel getInboxViewModel() {
        return (InboxViewModel) this.inboxViewModel.getValue(this, $$delegatedProperties[0]);
    }

    @Override // androidx.fragment.app.Fragment
    @NotNull
    public View onCreateView(@NotNull LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        Context context = inflater.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        ComposeView composeView = new ComposeView(context, null, 0, 6, null);
        composeView.setViewCompositionStrategy(InterfaceC3552y2.d.f19893b);
        composeView.setContent(C76975c.m241306c(-254083758, true, new Function2<InterfaceC3048a, Integer, Unit>() { // from class: com.expedia.communications.fragment.InboxFragment$onCreateView$1$1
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
                    C3049b.m12472S(-254083758, i14, -1, "com.expedia.communications.fragment.InboxFragment.onCreateView.<anonymous>.<anonymous> (InboxFragment.kt:26)");
                }
                final InboxFragment inboxFragment = this.this$0;
                Function0.m31516e(C76975c.m241308e(791015288, true, new Function2<InterfaceC3048a, Integer, Unit>() { // from class: com.expedia.communications.fragment.InboxFragment$onCreateView$1$1.1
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
                            C3049b.m12472S(791015288, i15, -1, "com.expedia.communications.fragment.InboxFragment.onCreateView.<anonymous>.<anonymous>.<anonymous> (InboxFragment.kt:27)");
                        }
                        final InboxFragment inboxFragment2 = inboxFragment;
                        C77518a.m243250a(null, null, null, C76975c.m241308e(1514872705, true, new Function2<InterfaceC3048a, Integer, Unit>() { // from class: com.expedia.communications.fragment.InboxFragment.onCreateView.1.1.1.1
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
                                    C3049b.m12472S(1514872705, i16, -1, "com.expedia.communications.fragment.InboxFragment.onCreateView.<anonymous>.<anonymous>.<anonymous>.<anonymous> (InboxFragment.kt:28)");
                                }
                                InboxNavigationKt.InboxNavigation(null, inboxFragment2.getInboxViewModel(), interfaceC3048a3, 0, 1);
                                if (C3049b.m12463J()) {
                                    C3049b.m12471R();
                                }
                            }
                        }, interfaceC3048a2, 54), interfaceC3048a2, 3072, 7);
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
        return composeView;
    }

    public final void setInboxViewModel(@NotNull InboxViewModel inboxViewModel) {
        Intrinsics.checkNotNullParameter(inboxViewModel, "<set-?>");
        this.inboxViewModel.setValue(this, $$delegatedProperties[0], inboxViewModel);
    }
}
