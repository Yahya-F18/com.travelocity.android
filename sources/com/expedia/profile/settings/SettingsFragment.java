package com.expedia.profile.settings;

import ad3.EGDSRadioButtonAttributes;
import android.content.res.Configuration;
import android.os.Bundle;
import android.view.View;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.platform.C3519q2;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import androidx.fragment.app.C4030r0;
import androidx.fragment.app.Fragment;
import androidx.view.AbstractC4126q;
import androidx.view.C4095g1;
import androidx.view.C4098h1;
import androidx.view.C4124p0;
import androidx.view.C4151y;
import androidx.view.InterfaceC4101i1;
import androidx.view.InterfaceC4121o;
import androidx.view.InterfaceC4149x;
import aw3.C5608k;
import aw3.InterfaceC5597e0;
import aw3.InterfaceC5604i;
import aw3.InterfaceC5606j;
import aw3.InterfaceC5625s0;
import com.expedia.bookings.services.graphql.BexApiContextInputProvider;
import com.expedia.profile.common.NavEvent;
import com.expedia.profile.dashboard.UniversalProfileContextProvider;
import com.expedia.profile.fragment.SharedUIFragment;
import com.expedia.profile.settings.language.LanguageSelectDialogKt;
import du3.C23268a;
import java.util.List;
import kotlin.C53493s2;
import kotlin.InterfaceC53426d3;
import kotlin.KotlinNothingValueException;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.reflect.KFunction;
import ma.AbstractC46506w0;
import md0.ContextInput;
import md0.UniversalProfileClientInfoInput;
import md0.UniversalProfileContextInput;
import md0.qv4;
import org.jetbrains.annotations.NotNull;
import p658v0.C76975c;
import p692w4.AbstractC78835a;
import rw1.C66130r0;
import xv3.C84086k;
import xv3.InterfaceC84103o0;

/* compiled from: SettingsFragment.kt */
@Metadata(m122959d1 = {"\u0000X\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\bJ!\u0010\r\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\t2\b\u0010\f\u001a\u0004\u0018\u00010\u000bH\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u000f\u0010\u000f\u001a\u00020\u0006H\u0017¢\u0006\u0004\b\u000f\u0010\u0010R\"\u0010\u0012\u001a\u00020\u00118\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015\"\u0004\b\u0016\u0010\u0017R\"\u0010\u0019\u001a\u00020\u00188\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u001b\u0010\u001c\"\u0004\b\u001d\u0010\u001eR(\u0010 \u001a\u00020\u001f8\u0006@\u0006X\u0087.¢\u0006\u0018\n\u0004\b \u0010!\u0012\u0004\b&\u0010\u0003\u001a\u0004\b\"\u0010#\"\u0004\b$\u0010%R\"\u0010(\u001a\u00020'8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b(\u0010)\u001a\u0004\b*\u0010+\"\u0004\b,\u0010-R\u001b\u00103\u001a\u00020.8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b/\u00100\u001a\u0004\b1\u00102R\u001b\u00108\u001a\u0002048BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b5\u00100\u001a\u0004\b6\u00107¨\u00069"}, m122960d2 = {"Lcom/expedia/profile/settings/SettingsFragment;", "Lcom/expedia/profile/fragment/SharedUIFragment;", "<init>", "()V", "Landroid/content/res/Configuration;", "newConfig", "", "onConfigurationChanged", "(Landroid/content/res/Configuration;)V", "Landroid/view/View;", "view", "Landroid/os/Bundle;", "savedInstanceState", "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "View", "(Landroidx/compose/runtime/a;I)V", "Lcom/expedia/bookings/services/graphql/BexApiContextInputProvider;", "contextInputProvider", "Lcom/expedia/bookings/services/graphql/BexApiContextInputProvider;", "getContextInputProvider", "()Lcom/expedia/bookings/services/graphql/BexApiContextInputProvider;", "setContextInputProvider", "(Lcom/expedia/bookings/services/graphql/BexApiContextInputProvider;)V", "Lcom/expedia/profile/dashboard/UniversalProfileContextProvider;", "upContextProvider", "Lcom/expedia/profile/dashboard/UniversalProfileContextProvider;", "getUpContextProvider", "()Lcom/expedia/profile/dashboard/UniversalProfileContextProvider;", "setUpContextProvider", "(Lcom/expedia/profile/dashboard/UniversalProfileContextProvider;)V", "Landroidx/lifecycle/g1$c;", "viewModelProvider", "Landroidx/lifecycle/g1$c;", "getViewModelProvider", "()Landroidx/lifecycle/g1$c;", "setViewModelProvider", "(Landroidx/lifecycle/g1$c;)V", "getViewModelProvider$annotations", "Lcom/expedia/profile/settings/CountrySelectDialogBuilder;", "countrySelectDialogBuilder", "Lcom/expedia/profile/settings/CountrySelectDialogBuilder;", "getCountrySelectDialogBuilder", "()Lcom/expedia/profile/settings/CountrySelectDialogBuilder;", "setCountrySelectDialogBuilder", "(Lcom/expedia/profile/settings/CountrySelectDialogBuilder;)V", "Lcom/expedia/profile/settings/SettingsFragmentViewModel;", "viewModel$delegate", "Lkotlin/Lazy;", "getViewModel", "()Lcom/expedia/profile/settings/SettingsFragmentViewModel;", "viewModel", "Lcom/expedia/profile/settings/SettingsActivityViewModel;", "activityViewModel$delegate", "getActivityViewModel", "()Lcom/expedia/profile/settings/SettingsActivityViewModel;", "activityViewModel", "profile_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes6.dex */
public final class SettingsFragment extends SharedUIFragment {
    public static final int $stable = 8;

    /* renamed from: activityViewModel$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy activityViewModel;
    public BexApiContextInputProvider contextInputProvider;
    public CountrySelectDialogBuilder countrySelectDialogBuilder;
    public UniversalProfileContextProvider upContextProvider;

    /* renamed from: viewModel$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy viewModel;
    public C4095g1.c viewModelProvider;

    /* compiled from: SettingsFragment.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.expedia.profile.settings.SettingsFragment$onViewCreated$1", m123675f = "SettingsFragment.kt", m123676l = {58}, m123677m = "invokeSuspend")
    /* renamed from: com.expedia.profile.settings.SettingsFragment$onViewCreated$1 */
    public static final class C177871 extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {
        int label;

        /* compiled from: SettingsFragment.kt */
        @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
        @DebugMetadata(m123674c = "com.expedia.profile.settings.SettingsFragment$onViewCreated$1$1", m123675f = "SettingsFragment.kt", m123676l = {59}, m123677m = "invokeSuspend")
        /* renamed from: com.expedia.profile.settings.SettingsFragment$onViewCreated$1$1, reason: invalid class name */
        public static final class AnonymousClass1 extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {
            int label;
            final /* synthetic */ SettingsFragment this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public AnonymousClass1(SettingsFragment settingsFragment, Continuation<? super AnonymousClass1> continuation) {
                super(2, continuation);
                this.this$0 = settingsFragment;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new AnonymousClass1(this.this$0, continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                Object objM68194g = C23268a.m68194g();
                int i14 = this.label;
                if (i14 == 0) {
                    ResultKt.m122984b(obj);
                    InterfaceC5604i interfaceC5604iM25652C = C5608k.m25652C(this.this$0.getViewModel().getNavState());
                    final SettingsFragment settingsFragment = this.this$0;
                    InterfaceC5606j interfaceC5606j = new InterfaceC5606j() { // from class: com.expedia.profile.settings.SettingsFragment.onViewCreated.1.1.1
                        @Override // aw3.InterfaceC5606j
                        public /* bridge */ /* synthetic */ Object emit(Object obj2, Continuation continuation) {
                            return emit((NavEvent) obj2, (Continuation<? super Unit>) continuation);
                        }

                        public final Object emit(NavEvent navEvent, Continuation<? super Unit> continuation) {
                            settingsFragment.getActivityViewModel().getStateFlow().setValue(navEvent);
                            settingsFragment.getViewModel().navConsumed();
                            return Unit.f159932a;
                        }
                    };
                    this.label = 1;
                    if (interfaceC5604iM25652C.collect(interfaceC5606j, this) == objM68194g) {
                        return objM68194g;
                    }
                } else {
                    if (i14 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.m122984b(obj);
                }
                return Unit.f159932a;
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
                return ((AnonymousClass1) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
            }
        }

        public C177871(Continuation<? super C177871> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return SettingsFragment.this.new C177871(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object objM68194g = C23268a.m68194g();
            int i14 = this.label;
            if (i14 == 0) {
                ResultKt.m122984b(obj);
                InterfaceC4149x viewLifecycleOwner = SettingsFragment.this.getViewLifecycleOwner();
                Intrinsics.checkNotNullExpressionValue(viewLifecycleOwner, "getViewLifecycleOwner(...)");
                AbstractC4126q.b bVar = AbstractC4126q.b.STARTED;
                AnonymousClass1 anonymousClass1 = new AnonymousClass1(SettingsFragment.this, null);
                this.label = 1;
                if (C4124p0.m18742b(viewLifecycleOwner, bVar, anonymousClass1, this) == objM68194g) {
                    return objM68194g;
                }
            } else {
                if (i14 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.m122984b(obj);
            }
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((C177871) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: SettingsFragment.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.expedia.profile.settings.SettingsFragment$onViewCreated$2", m123675f = "SettingsFragment.kt", m123676l = {66}, m123677m = "invokeSuspend")
    /* renamed from: com.expedia.profile.settings.SettingsFragment$onViewCreated$2 */
    public static final class C177882 extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {
        int label;

        /* compiled from: SettingsFragment.kt */
        @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
        @DebugMetadata(m123674c = "com.expedia.profile.settings.SettingsFragment$onViewCreated$2$1", m123675f = "SettingsFragment.kt", m123676l = {67}, m123677m = "invokeSuspend")
        /* renamed from: com.expedia.profile.settings.SettingsFragment$onViewCreated$2$1, reason: invalid class name */
        public static final class AnonymousClass1 extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {
            int label;
            final /* synthetic */ SettingsFragment this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public AnonymousClass1(SettingsFragment settingsFragment, Continuation<? super AnonymousClass1> continuation) {
                super(2, continuation);
                this.this$0 = settingsFragment;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new AnonymousClass1(this.this$0, continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                Object objM68194g = C23268a.m68194g();
                int i14 = this.label;
                if (i14 == 0) {
                    ResultKt.m122984b(obj);
                    InterfaceC5625s0<Boolean> countrySelectFlow = this.this$0.getViewModel().getCountrySelectFlow();
                    final SettingsFragment settingsFragment = this.this$0;
                    InterfaceC5606j<? super Boolean> interfaceC5606j = new InterfaceC5606j() { // from class: com.expedia.profile.settings.SettingsFragment.onViewCreated.2.1.1
                        @Override // aw3.InterfaceC5606j
                        public /* bridge */ /* synthetic */ Object emit(Object obj2, Continuation continuation) {
                            return emit(((Boolean) obj2).booleanValue(), (Continuation<? super Unit>) continuation);
                        }

                        public final Object emit(boolean z14, Continuation<? super Unit> continuation) {
                            if (z14) {
                                settingsFragment.getCountrySelectDialogBuilder().build().showNow(settingsFragment.getChildFragmentManager(), "countrySelectionDialogTag");
                                settingsFragment.getViewModel().countrySelectConsumed();
                            }
                            return Unit.f159932a;
                        }
                    };
                    this.label = 1;
                    if (countrySelectFlow.collect(interfaceC5606j, this) == objM68194g) {
                        return objM68194g;
                    }
                } else {
                    if (i14 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.m122984b(obj);
                }
                throw new KotlinNothingValueException();
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
                return ((AnonymousClass1) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
            }
        }

        public C177882(Continuation<? super C177882> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return SettingsFragment.this.new C177882(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object objM68194g = C23268a.m68194g();
            int i14 = this.label;
            if (i14 == 0) {
                ResultKt.m122984b(obj);
                InterfaceC4149x viewLifecycleOwner = SettingsFragment.this.getViewLifecycleOwner();
                Intrinsics.checkNotNullExpressionValue(viewLifecycleOwner, "getViewLifecycleOwner(...)");
                AbstractC4126q.b bVar = AbstractC4126q.b.STARTED;
                AnonymousClass1 anonymousClass1 = new AnonymousClass1(SettingsFragment.this, null);
                this.label = 1;
                if (C4124p0.m18742b(viewLifecycleOwner, bVar, anonymousClass1, this) == objM68194g) {
                    return objM68194g;
                }
            } else {
                if (i14 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.m122984b(obj);
            }
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((C177882) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: SettingsFragment.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.expedia.profile.settings.SettingsFragment$onViewCreated$3", m123675f = "SettingsFragment.kt", m123676l = {77}, m123677m = "invokeSuspend")
    /* renamed from: com.expedia.profile.settings.SettingsFragment$onViewCreated$3 */
    public static final class C177893 extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {
        int label;

        /* compiled from: SettingsFragment.kt */
        @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
        @DebugMetadata(m123674c = "com.expedia.profile.settings.SettingsFragment$onViewCreated$3$1", m123675f = "SettingsFragment.kt", m123676l = {78}, m123677m = "invokeSuspend")
        /* renamed from: com.expedia.profile.settings.SettingsFragment$onViewCreated$3$1, reason: invalid class name */
        public static final class AnonymousClass1 extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {
            int label;
            final /* synthetic */ SettingsFragment this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public AnonymousClass1(SettingsFragment settingsFragment, Continuation<? super AnonymousClass1> continuation) {
                super(2, continuation);
                this.this$0 = settingsFragment;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new AnonymousClass1(this.this$0, continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                Object objM68194g = C23268a.m68194g();
                int i14 = this.label;
                if (i14 == 0) {
                    ResultKt.m122984b(obj);
                    InterfaceC5625s0<Boolean> languageSelectFlow = this.this$0.getViewModel().getLanguageSelectFlow();
                    final SettingsFragment settingsFragment = this.this$0;
                    InterfaceC5606j<? super Boolean> interfaceC5606j = new InterfaceC5606j() { // from class: com.expedia.profile.settings.SettingsFragment.onViewCreated.3.1.1
                        @Override // aw3.InterfaceC5606j
                        public /* bridge */ /* synthetic */ Object emit(Object obj2, Continuation continuation) {
                            return emit(((Boolean) obj2).booleanValue(), (Continuation<? super Unit>) continuation);
                        }

                        public final Object emit(boolean z14, Continuation<? super Unit> continuation) {
                            if (z14) {
                                settingsFragment.getViewModel().showLanguageSelectDialog();
                                settingsFragment.getViewModel().languageSelectConsumed();
                            }
                            return Unit.f159932a;
                        }
                    };
                    this.label = 1;
                    if (languageSelectFlow.collect(interfaceC5606j, this) == objM68194g) {
                        return objM68194g;
                    }
                } else {
                    if (i14 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.m122984b(obj);
                }
                throw new KotlinNothingValueException();
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
                return ((AnonymousClass1) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
            }
        }

        public C177893(Continuation<? super C177893> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return SettingsFragment.this.new C177893(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object objM68194g = C23268a.m68194g();
            int i14 = this.label;
            if (i14 == 0) {
                ResultKt.m122984b(obj);
                InterfaceC4149x viewLifecycleOwner = SettingsFragment.this.getViewLifecycleOwner();
                Intrinsics.checkNotNullExpressionValue(viewLifecycleOwner, "getViewLifecycleOwner(...)");
                AbstractC4126q.b bVar = AbstractC4126q.b.STARTED;
                AnonymousClass1 anonymousClass1 = new AnonymousClass1(SettingsFragment.this, null);
                this.label = 1;
                if (C4124p0.m18742b(viewLifecycleOwner, bVar, anonymousClass1, this) == objM68194g) {
                    return objM68194g;
                }
            } else {
                if (i14 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.m122984b(obj);
            }
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((C177893) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: SettingsFragment.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.expedia.profile.settings.SettingsFragment$onViewCreated$4", m123675f = "SettingsFragment.kt", m123676l = {87}, m123677m = "invokeSuspend")
    /* renamed from: com.expedia.profile.settings.SettingsFragment$onViewCreated$4 */
    public static final class C177904 extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {
        int label;

        /* compiled from: SettingsFragment.kt */
        @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
        @DebugMetadata(m123674c = "com.expedia.profile.settings.SettingsFragment$onViewCreated$4$1", m123675f = "SettingsFragment.kt", m123676l = {88}, m123677m = "invokeSuspend")
        /* renamed from: com.expedia.profile.settings.SettingsFragment$onViewCreated$4$1, reason: invalid class name */
        public static final class AnonymousClass1 extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {
            int label;
            final /* synthetic */ SettingsFragment this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public AnonymousClass1(SettingsFragment settingsFragment, Continuation<? super AnonymousClass1> continuation) {
                super(2, continuation);
                this.this$0 = settingsFragment;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new AnonymousClass1(this.this$0, continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                Object objM68194g = C23268a.m68194g();
                int i14 = this.label;
                if (i14 == 0) {
                    ResultKt.m122984b(obj);
                    InterfaceC5597e0<Boolean> shouldRefresh = this.this$0.getActivityViewModel().getShouldRefresh();
                    final SettingsFragment settingsFragment = this.this$0;
                    InterfaceC5606j<? super Boolean> interfaceC5606j = new InterfaceC5606j() { // from class: com.expedia.profile.settings.SettingsFragment.onViewCreated.4.1.1
                        @Override // aw3.InterfaceC5606j
                        public /* bridge */ /* synthetic */ Object emit(Object obj2, Continuation continuation) {
                            return emit(((Boolean) obj2).booleanValue(), (Continuation<? super Unit>) continuation);
                        }

                        public final Object emit(boolean z14, Continuation<? super Unit> continuation) {
                            if (z14) {
                                settingsFragment.getViewModel().refreshSettingsPage();
                                settingsFragment.getActivityViewModel().getShouldRefresh().setValue(Boxing.m123669a(false));
                            }
                            return Unit.f159932a;
                        }
                    };
                    this.label = 1;
                    if (shouldRefresh.collect(interfaceC5606j, this) == objM68194g) {
                        return objM68194g;
                    }
                } else {
                    if (i14 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.m122984b(obj);
                }
                throw new KotlinNothingValueException();
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
                return ((AnonymousClass1) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
            }
        }

        public C177904(Continuation<? super C177904> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return SettingsFragment.this.new C177904(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object objM68194g = C23268a.m68194g();
            int i14 = this.label;
            if (i14 == 0) {
                ResultKt.m122984b(obj);
                InterfaceC4149x viewLifecycleOwner = SettingsFragment.this.getViewLifecycleOwner();
                Intrinsics.checkNotNullExpressionValue(viewLifecycleOwner, "getViewLifecycleOwner(...)");
                AbstractC4126q.b bVar = AbstractC4126q.b.STARTED;
                AnonymousClass1 anonymousClass1 = new AnonymousClass1(SettingsFragment.this, null);
                this.label = 1;
                if (C4124p0.m18742b(viewLifecycleOwner, bVar, anonymousClass1, this) == objM68194g) {
                    return objM68194g;
                }
            } else {
                if (i14 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.m122984b(obj);
            }
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((C177904) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    public SettingsFragment() {
        Function0 function0 = new Function0() { // from class: com.expedia.profile.settings.g
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return this.f54885d.getViewModelProvider();
            }
        };
        final Function0<Fragment> function02 = new Function0<Fragment>() { // from class: com.expedia.profile.settings.SettingsFragment$special$$inlined$viewModels$default$1
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final Fragment invoke() {
                return this;
            }
        };
        final Lazy lazyM122955a = LazyKt__LazyJVMKt.m122955a(LazyThreadSafetyMode.f159891f, new Function0<InterfaceC4101i1>() { // from class: com.expedia.profile.settings.SettingsFragment$special$$inlined$viewModels$default$2
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final InterfaceC4101i1 invoke() {
                return (InterfaceC4101i1) function02.invoke();
            }
        });
        final Function0 function03 = null;
        this.viewModel = C4030r0.m18440b(this, Reflection.m123839c(SettingsFragmentViewModel.class), new Function0<C4098h1>() { // from class: com.expedia.profile.settings.SettingsFragment$special$$inlined$viewModels$default$3
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final C4098h1 invoke() {
                C4098h1 viewModelStore = C4030r0.m18441c(lazyM122955a).getViewModelStore();
                Intrinsics.checkNotNullExpressionValue(viewModelStore, "owner.viewModelStore");
                return viewModelStore;
            }
        }, new Function0<AbstractC78835a>() { // from class: com.expedia.profile.settings.SettingsFragment$special$$inlined$viewModels$default$4
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final AbstractC78835a invoke() {
                AbstractC78835a abstractC78835a;
                Function0 function04 = function03;
                if (function04 != null && (abstractC78835a = (AbstractC78835a) function04.invoke()) != null) {
                    return abstractC78835a;
                }
                InterfaceC4101i1 interfaceC4101i1M18441c = C4030r0.m18441c(lazyM122955a);
                InterfaceC4121o interfaceC4121o = interfaceC4101i1M18441c instanceof InterfaceC4121o ? (InterfaceC4121o) interfaceC4101i1M18441c : null;
                AbstractC78835a defaultViewModelCreationExtras = interfaceC4121o != null ? interfaceC4121o.getDefaultViewModelCreationExtras() : null;
                return defaultViewModelCreationExtras == null ? AbstractC78835a.a.f323498b : defaultViewModelCreationExtras;
            }
        }, function0);
        this.activityViewModel = C4030r0.m18440b(this, Reflection.m123839c(SettingsActivityViewModel.class), new Function0<C4098h1>() { // from class: com.expedia.profile.settings.SettingsFragment$special$$inlined$activityViewModels$default$1
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final C4098h1 invoke() {
                C4098h1 viewModelStore = this.requireActivity().getViewModelStore();
                Intrinsics.checkNotNullExpressionValue(viewModelStore, "requireActivity().viewModelStore");
                return viewModelStore;
            }
        }, new Function0<AbstractC78835a>() { // from class: com.expedia.profile.settings.SettingsFragment$special$$inlined$activityViewModels$default$2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final AbstractC78835a invoke() {
                AbstractC78835a abstractC78835a;
                Function0 function04 = function03;
                if (function04 != null && (abstractC78835a = (AbstractC78835a) function04.invoke()) != null) {
                    return abstractC78835a;
                }
                AbstractC78835a defaultViewModelCreationExtras = this.requireActivity().getDefaultViewModelCreationExtras();
                Intrinsics.checkNotNullExpressionValue(defaultViewModelCreationExtras, "requireActivity().defaultViewModelCreationExtras");
                return defaultViewModelCreationExtras;
            }
        }, new Function0() { // from class: com.expedia.profile.settings.h
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return this.f54886d.getViewModelProvider();
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit View$lambda$4$lambda$3(SettingsFragment settingsFragment, boolean z14) {
        settingsFragment.getViewModel().themeDialogDismiss();
        return Unit.f159932a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final SettingsActivityViewModel getActivityViewModel() {
        return (SettingsActivityViewModel) this.activityViewModel.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final SettingsFragmentViewModel getViewModel() {
        return (SettingsFragmentViewModel) this.viewModel.getValue();
    }

    @Override // com.expedia.profile.fragment.SharedUIFragment
    public void View(InterfaceC3048a interfaceC3048a, int i14) {
        InterfaceC3048a interfaceC3048a2;
        interfaceC3048a.mo12271u(1540343778);
        if (C3049b.m12463J()) {
            C3049b.m12472S(1540343778, i14, -1, "com.expedia.profile.settings.SettingsFragment.View (SettingsFragment.kt:98)");
        }
        InterfaceC53426d3 interfaceC53426d3M167615b = C53493s2.m167615b(getViewModel().getThemeDialogState(), null, interfaceC3048a, 0, 1);
        final ContextInput contextInput = getContextInputProvider().getContextInput();
        final UniversalProfileClientInfoInput clientInfoInput = getUpContextProvider().getClientInfoInput();
        final UniversalProfileContextInput universalProfileContextInputM156402b = UniversalProfileContextInput.m156402b(getUpContextProvider().getContextInput(), null, null, null, null, null, null, null, AbstractC46506w0.INSTANCE.m146518b(qv4.f198664m), null, null, null, null, null, 8063, null);
        final InterfaceC53426d3 interfaceC53426d3M167615b2 = C53493s2.m167615b(getViewModel().getRefreshState(), null, interfaceC3048a, 0, 1);
        final InterfaceC53426d3 interfaceC53426d3M167615b3 = C53493s2.m167615b(getViewModel().getMapState(), null, interfaceC3048a, 0, 1);
        getUiWrapper().Display(C76975c.m241308e(1948903801, true, new Function2<InterfaceC3048a, Integer, Unit>() { // from class: com.expedia.profile.settings.SettingsFragment.View.1
            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a3, Integer num) {
                invoke(interfaceC3048a3, num.intValue());
                return Unit.f159932a;
            }

            public final void invoke(InterfaceC3048a interfaceC3048a3, int i15) {
                if ((i15 & 3) == 2 && interfaceC3048a3.mo12229d()) {
                    interfaceC3048a3.mo12256p();
                    return;
                }
                if (C3049b.m12463J()) {
                    C3049b.m12472S(1948903801, i15, -1, "com.expedia.profile.settings.SettingsFragment.View.<anonymous> (SettingsFragment.kt:111)");
                }
                C66130r0.m207359t(contextInput, universalProfileContextInputM156402b, clientInfoInput, SettingsFragment.this.getViewModel(), interfaceC53426d3M167615b2.getValue(), interfaceC53426d3M167615b3.getValue(), null, null, interfaceC3048a3, 0, 192);
                if (C3049b.m12463J()) {
                    C3049b.m12471R();
                }
            }
        }, interfaceC3048a, 54), interfaceC3048a, 6);
        interfaceC3048a.mo12271u(2026788898);
        if (((Boolean) interfaceC53426d3M167615b.getValue()).booleanValue()) {
            List<EGDSRadioButtonAttributes> themeAttributes = getViewModel().getThemeAttributes();
            SettingsFragmentViewModel viewModel = getViewModel();
            interfaceC3048a.mo12271u(2026792378);
            boolean zMo12203Q = interfaceC3048a.mo12203Q(viewModel);
            Object objMo12199O = interfaceC3048a.mo12199O();
            if (zMo12203Q || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new SettingsFragment$View$2$1(viewModel);
                interfaceC3048a.mo12187I(objMo12199O);
            }
            interfaceC3048a.mo12262r();
            Function1 function1 = (Function1) ((KFunction) objMo12199O);
            int selected = getViewModel().getSelected();
            interfaceC3048a.mo12271u(2026795335);
            boolean zMo12203Q2 = interfaceC3048a.mo12203Q(this);
            Object objMo12199O2 = interfaceC3048a.mo12199O();
            if (zMo12203Q2 || objMo12199O2 == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O2 = new Function1() { // from class: com.expedia.profile.settings.f
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return SettingsFragment.View$lambda$4$lambda$3(this.f54884d, ((Boolean) obj).booleanValue());
                    }
                };
                interfaceC3048a.mo12187I(objMo12199O2);
            }
            interfaceC3048a.mo12262r();
            interfaceC3048a2 = interfaceC3048a;
            RadioButtonDialogKt.RadioButtonDialog(themeAttributes, function1, selected, (Function1) objMo12199O2, C3519q2.m15206a(Modifier.INSTANCE, "ThemeDialog"), interfaceC3048a2, 24576, 0);
        } else {
            interfaceC3048a2 = interfaceC3048a;
        }
        interfaceC3048a2.mo12262r();
        LanguageSelectDialogKt.LanguageSelectDialog(getViewModel(), interfaceC3048a2, 0);
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a2.mo12262r();
    }

    @NotNull
    public final BexApiContextInputProvider getContextInputProvider() {
        BexApiContextInputProvider bexApiContextInputProvider = this.contextInputProvider;
        if (bexApiContextInputProvider != null) {
            return bexApiContextInputProvider;
        }
        Intrinsics.m123828w("contextInputProvider");
        return null;
    }

    @NotNull
    public final CountrySelectDialogBuilder getCountrySelectDialogBuilder() {
        CountrySelectDialogBuilder countrySelectDialogBuilder = this.countrySelectDialogBuilder;
        if (countrySelectDialogBuilder != null) {
            return countrySelectDialogBuilder;
        }
        Intrinsics.m123828w("countrySelectDialogBuilder");
        return null;
    }

    @NotNull
    public final UniversalProfileContextProvider getUpContextProvider() {
        UniversalProfileContextProvider universalProfileContextProvider = this.upContextProvider;
        if (universalProfileContextProvider != null) {
            return universalProfileContextProvider;
        }
        Intrinsics.m123828w("upContextProvider");
        return null;
    }

    @NotNull
    public final C4095g1.c getViewModelProvider() {
        C4095g1.c cVar = this.viewModelProvider;
        if (cVar != null) {
            return cVar;
        }
        Intrinsics.m123828w("viewModelProvider");
        return null;
    }

    @Override // androidx.fragment.app.Fragment, android.content.ComponentCallbacks
    public void onConfigurationChanged(@NotNull Configuration newConfig) {
        Intrinsics.checkNotNullParameter(newConfig, "newConfig");
        super.onConfigurationChanged(newConfig);
        getViewModel().onConfigChange();
    }

    @Override // com.expedia.profile.fragment.SharedUIFragment, androidx.fragment.app.Fragment
    public void onViewCreated(@NotNull View view, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, savedInstanceState);
        InterfaceC4149x viewLifecycleOwner = getViewLifecycleOwner();
        Intrinsics.checkNotNullExpressionValue(viewLifecycleOwner, "getViewLifecycleOwner(...)");
        C84086k.m264625d(C4151y.m18797a(viewLifecycleOwner), null, null, new C177871(null), 3, null);
        InterfaceC4149x viewLifecycleOwner2 = getViewLifecycleOwner();
        Intrinsics.checkNotNullExpressionValue(viewLifecycleOwner2, "getViewLifecycleOwner(...)");
        C84086k.m264625d(C4151y.m18797a(viewLifecycleOwner2), null, null, new C177882(null), 3, null);
        InterfaceC4149x viewLifecycleOwner3 = getViewLifecycleOwner();
        Intrinsics.checkNotNullExpressionValue(viewLifecycleOwner3, "getViewLifecycleOwner(...)");
        C84086k.m264625d(C4151y.m18797a(viewLifecycleOwner3), null, null, new C177893(null), 3, null);
        InterfaceC4149x viewLifecycleOwner4 = getViewLifecycleOwner();
        Intrinsics.checkNotNullExpressionValue(viewLifecycleOwner4, "getViewLifecycleOwner(...)");
        C84086k.m264625d(C4151y.m18797a(viewLifecycleOwner4), null, null, new C177904(null), 3, null);
    }

    public final void setContextInputProvider(@NotNull BexApiContextInputProvider bexApiContextInputProvider) {
        Intrinsics.checkNotNullParameter(bexApiContextInputProvider, "<set-?>");
        this.contextInputProvider = bexApiContextInputProvider;
    }

    public final void setCountrySelectDialogBuilder(@NotNull CountrySelectDialogBuilder countrySelectDialogBuilder) {
        Intrinsics.checkNotNullParameter(countrySelectDialogBuilder, "<set-?>");
        this.countrySelectDialogBuilder = countrySelectDialogBuilder;
    }

    public final void setUpContextProvider(@NotNull UniversalProfileContextProvider universalProfileContextProvider) {
        Intrinsics.checkNotNullParameter(universalProfileContextProvider, "<set-?>");
        this.upContextProvider = universalProfileContextProvider;
    }

    public final void setViewModelProvider(@NotNull C4095g1.c cVar) {
        Intrinsics.checkNotNullParameter(cVar, "<set-?>");
        this.viewModelProvider = cVar;
    }

    public static /* synthetic */ void getViewModelProvider$annotations() {
    }
}
