package com.expedia.p125lx.searchresults.onekey;

import android.content.Context;
import android.view.View;
import androidx.compose.foundation.layout.C2043r1;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.platform.C3519q2;
import androidx.compose.p019ui.platform.ComposeView;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import androidx.recyclerview.widget.RecyclerView;
import com.expedia.bookings.utils.KotterKnifeKt;
import com.expedia.p125lx.C16007R;
import com.expedia.p125lx.common.LXNavigator;
import com.expedia.p125lx.searchresults.onekey.OneKeyViewHolder;
import com.expedia.util.NotNullObservableProperty;
import hz2.C33416e;
import kotlin.C53493s2;
import kotlin.Function0;
import kotlin.InterfaceC53426d3;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.MutablePropertyReference1Impl;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.properties.ReadOnlyProperty;
import kotlin.properties.ReadWriteProperty;
import kotlin.reflect.KProperty;
import mj2.C52337m;
import mj2.OneKeyBurnSwitchAction;
import mj2.OneKeyMessagingCardAction;
import org.jetbrains.annotations.NotNull;
import p658v0.C76975c;
import s72.UISPrimePageIdentity;
import sb3.EnumC68178c;

/* compiled from: OneKeyViewHolder.kt */
@Metadata(m122959d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\t\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\u000b\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\tH\u0002¢\u0006\u0004\b\u000b\u0010\fR\u001b\u0010\u0012\u001a\u00020\r8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u000e\u0010\u000f\u001a\u0004\b\u0010\u0010\u0011R+\u0010\u001b\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u00138F@FX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018\"\u0004\b\u0019\u0010\u001a¨\u0006\u001c"}, m122960d2 = {"Lcom/expedia/lx/searchresults/onekey/OneKeyViewHolder;", "Landroidx/recyclerview/widget/RecyclerView$e0;", "Landroid/view/View;", "view", "<init>", "(Landroid/view/View;)V", "", "composeOneKeyComponent", "()V", "", "link", "navigateToDeepLink", "(Ljava/lang/String;)V", "Landroidx/compose/ui/platform/ComposeView;", "oneKeyComposeView$delegate", "Lkotlin/properties/ReadOnlyProperty;", "getOneKeyComposeView", "()Landroidx/compose/ui/platform/ComposeView;", "oneKeyComposeView", "Lcom/expedia/lx/searchresults/onekey/OneKeyViewHolderViewModel;", "<set-?>", "viewModel$delegate", "Lkotlin/properties/ReadWriteProperty;", "getViewModel", "()Lcom/expedia/lx/searchresults/onekey/OneKeyViewHolderViewModel;", "setViewModel", "(Lcom/expedia/lx/searchresults/onekey/OneKeyViewHolderViewModel;)V", "viewModel", "lx_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes6.dex */
public final class OneKeyViewHolder extends RecyclerView.AbstractC4667e0 {
    static final /* synthetic */ KProperty<Object>[] $$delegatedProperties = {Reflection.m123848l(new PropertyReference1Impl(OneKeyViewHolder.class, "oneKeyComposeView", "getOneKeyComposeView()Landroidx/compose/ui/platform/ComposeView;", 0)), Reflection.m123844h(new MutablePropertyReference1Impl(OneKeyViewHolder.class, "viewModel", "getViewModel()Lcom/expedia/lx/searchresults/onekey/OneKeyViewHolderViewModel;", 0))};
    public static final int $stable = 8;

    /* renamed from: oneKeyComposeView$delegate, reason: from kotlin metadata */
    @NotNull
    private final ReadOnlyProperty oneKeyComposeView;

    /* renamed from: viewModel$delegate, reason: from kotlin metadata */
    @NotNull
    private final ReadWriteProperty viewModel;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public OneKeyViewHolder(@NotNull View view) {
        super(view);
        Intrinsics.checkNotNullParameter(view, "view");
        this.oneKeyComposeView = KotterKnifeKt.bindView(this, C16007R.id.one_key_banner);
        this.viewModel = new NotNullObservableProperty<OneKeyViewHolderViewModel>() { // from class: com.expedia.lx.searchresults.onekey.OneKeyViewHolder$special$$inlined$notNullAndObservable$1
            @Override // com.expedia.util.NotNullObservableProperty
            public void afterChange(OneKeyViewHolderViewModel newValue) {
                Intrinsics.checkNotNullParameter(newValue, "newValue");
                this.this$0.composeOneKeyComponent();
            }
        };
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void composeOneKeyComponent() {
        getOneKeyComposeView().setContent(C76975c.m241306c(-1041365222, true, new Function2<InterfaceC3048a, Integer, Unit>() { // from class: com.expedia.lx.searchresults.onekey.OneKeyViewHolder.composeOneKeyComponent.1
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
                    C3049b.m12472S(-1041365222, i14, -1, "com.expedia.lx.searchresults.onekey.OneKeyViewHolder.composeOneKeyComponent.<anonymous> (OneKeyViewHolder.kt:29)");
                }
                C33416e c33416e = C33416e.f126056a;
                final OneKeyViewHolder oneKeyViewHolder = OneKeyViewHolder.this;
                c33416e.m99020b(C76975c.m241308e(735314626, true, new Function2<InterfaceC3048a, Integer, Unit>() { // from class: com.expedia.lx.searchresults.onekey.OneKeyViewHolder.composeOneKeyComponent.1.1

                    /* compiled from: OneKeyViewHolder.kt */
                    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
                    @SourceDebugExtension
                    /* renamed from: com.expedia.lx.searchresults.onekey.OneKeyViewHolder$composeOneKeyComponent$1$1$1, reason: invalid class name and collision with other inner class name */
                    public static final class C895201 implements Function2<InterfaceC3048a, Integer, Unit> {
                        final /* synthetic */ OneKeyViewHolder this$0;

                        public C895201(OneKeyViewHolder oneKeyViewHolder) {
                            this.this$0 = oneKeyViewHolder;
                        }

                        /* JADX INFO: Access modifiers changed from: private */
                        public static final Unit invoke$lambda$1$lambda$0(OneKeyViewHolder oneKeyViewHolder, String str) {
                            if (str != null) {
                                oneKeyViewHolder.navigateToDeepLink(str);
                            }
                            return Unit.f159932a;
                        }

                        /* JADX INFO: Access modifiers changed from: private */
                        public static final Unit invoke$lambda$3$lambda$2(OneKeyViewHolder oneKeyViewHolder, String resource) {
                            Intrinsics.checkNotNullParameter(resource, "resource");
                            oneKeyViewHolder.navigateToDeepLink(resource);
                            return Unit.f159932a;
                        }

                        /* JADX INFO: Access modifiers changed from: private */
                        public static final Unit invoke$lambda$5$lambda$4(OneKeyViewHolder oneKeyViewHolder, boolean z14) {
                            oneKeyViewHolder.getViewModel().toggleSWP();
                            return Unit.f159932a;
                        }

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
                                C3049b.m12472S(429798765, i14, -1, "com.expedia.lx.searchresults.onekey.OneKeyViewHolder.composeOneKeyComponent.<anonymous>.<anonymous>.<anonymous> (OneKeyViewHolder.kt:31)");
                            }
                            Modifier modifierM15206a = C3519q2.m15206a(C2043r1.m7573h(Modifier.INSTANCE, 0.0f, 1, null), "OneKey Component");
                            EnumC68178c enumC68178c = EnumC68178c.f272728e;
                            InterfaceC53426d3 interfaceC53426d3M167615b = C53493s2.m167615b(this.this$0.getViewModel().getOneKeyState(), null, interfaceC3048a, 0, 1);
                            interfaceC3048a.mo12271u(-8005884);
                            boolean zMo12203Q = interfaceC3048a.mo12203Q(this.this$0);
                            final OneKeyViewHolder oneKeyViewHolder = this.this$0;
                            Object objMo12199O = interfaceC3048a.mo12199O();
                            if (zMo12203Q || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                                objMo12199O = new Function1() { // from class: com.expedia.lx.searchresults.onekey.a
                                    @Override // kotlin.jvm.functions.Function1
                                    public final Object invoke(Object obj) {
                                        return OneKeyViewHolder.C162601.AnonymousClass1.C895201.invoke$lambda$1$lambda$0(oneKeyViewHolder, (String) obj);
                                    }
                                };
                                interfaceC3048a.mo12187I(objMo12199O);
                            }
                            Function1 function1 = (Function1) objMo12199O;
                            interfaceC3048a.mo12262r();
                            interfaceC3048a.mo12271u(-8002407);
                            boolean zMo12203Q2 = interfaceC3048a.mo12203Q(this.this$0);
                            final OneKeyViewHolder oneKeyViewHolder2 = this.this$0;
                            Object objMo12199O2 = interfaceC3048a.mo12199O();
                            if (zMo12203Q2 || objMo12199O2 == InterfaceC3048a.INSTANCE.m12453a()) {
                                objMo12199O2 = new Function1() { // from class: com.expedia.lx.searchresults.onekey.b
                                    @Override // kotlin.jvm.functions.Function1
                                    public final Object invoke(Object obj) {
                                        return OneKeyViewHolder.C162601.AnonymousClass1.C895201.invoke$lambda$3$lambda$2(oneKeyViewHolder2, (String) obj);
                                    }
                                };
                                interfaceC3048a.mo12187I(objMo12199O2);
                            }
                            interfaceC3048a.mo12262r();
                            OneKeyMessagingCardAction oneKeyMessagingCardAction = new OneKeyMessagingCardAction(function1, (Function1) objMo12199O2);
                            interfaceC3048a.mo12271u(-7996858);
                            boolean zMo12203Q3 = interfaceC3048a.mo12203Q(this.this$0);
                            final OneKeyViewHolder oneKeyViewHolder3 = this.this$0;
                            Object objMo12199O3 = interfaceC3048a.mo12199O();
                            if (zMo12203Q3 || objMo12199O3 == InterfaceC3048a.INSTANCE.m12453a()) {
                                objMo12199O3 = new Function1() { // from class: com.expedia.lx.searchresults.onekey.c
                                    @Override // kotlin.jvm.functions.Function1
                                    public final Object invoke(Object obj) {
                                        return OneKeyViewHolder.C162601.AnonymousClass1.C895201.invoke$lambda$5$lambda$4(oneKeyViewHolder3, ((Boolean) obj).booleanValue());
                                    }
                                };
                                interfaceC3048a.mo12187I(objMo12199O3);
                            }
                            interfaceC3048a.mo12262r();
                            C52337m.m164595c(modifierM15206a, interfaceC53426d3M167615b, enumC68178c, new OneKeyBurnSwitchAction((Function1) objMo12199O3), oneKeyMessagingCardAction, this.this$0.getViewModel().getPageIdentity(), interfaceC3048a, (OneKeyBurnSwitchAction.f209540b << 9) | 390 | (OneKeyMessagingCardAction.f209596c << 12) | (UISPrimePageIdentity.f272094d << 15), 0);
                            if (C3049b.m12463J()) {
                                C3049b.m12471R();
                            }
                        }
                    }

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
                            C3049b.m12472S(735314626, i15, -1, "com.expedia.lx.searchresults.onekey.OneKeyViewHolder.composeOneKeyComponent.<anonymous>.<anonymous> (OneKeyViewHolder.kt:30)");
                        }
                        Function0.m31514c(C76975c.m241308e(429798765, true, new C895201(oneKeyViewHolder), interfaceC3048a2, 54), interfaceC3048a2, 6);
                        if (C3049b.m12463J()) {
                            C3049b.m12471R();
                        }
                    }
                }, interfaceC3048a, 54), interfaceC3048a, (C33416e.f126058c << 3) | 6);
                if (C3049b.m12463J()) {
                    C3049b.m12471R();
                }
            }
        }));
    }

    private final ComposeView getOneKeyComposeView() {
        return (ComposeView) this.oneKeyComposeView.getValue(this, $$delegatedProperties[0]);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void navigateToDeepLink(String link) {
        LXNavigator navigator = getViewModel().getLxDependencySource().getNavigator();
        Context context = this.itemView.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        navigator.startActivityFromDeepLink(context, link);
    }

    @NotNull
    public final OneKeyViewHolderViewModel getViewModel() {
        return (OneKeyViewHolderViewModel) this.viewModel.getValue(this, $$delegatedProperties[1]);
    }

    public final void setViewModel(@NotNull OneKeyViewHolderViewModel oneKeyViewHolderViewModel) {
        Intrinsics.checkNotNullParameter(oneKeyViewHolderViewModel, "<set-?>");
        this.viewModel.setValue(this, $$delegatedProperties[1], oneKeyViewHolderViewModel);
    }
}
