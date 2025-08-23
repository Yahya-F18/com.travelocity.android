package com.expedia.trips.legacy;

import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.compose.p019ui.platform.ComposeView;
import androidx.fragment.app.FragmentActivity;
import androidx.view.AbstractC4126q;
import androidx.view.C4124p0;
import androidx.view.C4151y;
import androidx.view.InterfaceC4149x;
import aw3.C5608k;
import aw3.InterfaceC5605i0;
import aw3.InterfaceC5606j;
import aw3.InterfaceC5625s0;
import com.expedia.android.design.component.UDSToolbar;
import com.expedia.android.trips.C9867R;
import com.expedia.android.trips.databinding.LegacyTripsNavBarFragmentBinding;
import com.expedia.bookings.androidcommon.snackbar.SnackbarViewModel;
import com.expedia.bookings.data.sdui.trips.SDUITripsAddToCalendarEventAttributes;
import com.expedia.bookings.sdui.triplist.TripsFragmentViewModel;
import com.expedia.bookings.utils.PermissionsUtils;
import com.google.android.material.appbar.AppBarLayout;
import du3.C23268a;
import kotlin.C53513x2;
import kotlin.InterfaceC53426d3;
import kotlin.InterfaceC53449i1;
import kotlin.KotlinNothingValueException;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import x43.InterfaceC81566e;
import x43.InterfaceViewOnClickListenerC81572k;
import xv3.C84086k;
import xv3.InterfaceC84103o0;

/* compiled from: LegacyTripsNavBarFragment.kt */
@Metadata(m122959d1 = {"\u0000^\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0019\u0010\u0007\u001a\u00020\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0002¢\u0006\u0004\b\u0007\u0010\bJ+\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\n\u001a\u00020\t2\b\u0010\f\u001a\u0004\u0018\u00010\u000b2\b\u0010\u000e\u001a\u0004\u0018\u00010\rH\u0016¢\u0006\u0004\b\u0010\u0010\u0011J!\u0010\u0013\u001a\u00020\u00062\u0006\u0010\u0012\u001a\u00020\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\rH\u0016¢\u0006\u0004\b\u0013\u0010\u0014J\r\u0010\u0015\u001a\u00020\u0006¢\u0006\u0004\b\u0015\u0010\u0003J)\u0010\u001b\u001a\u00020\u00002\f\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00170\u00162\f\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00170\u0019¢\u0006\u0004\b\u001b\u0010\u001cJ\u000f\u0010\u001d\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u001d\u0010\u0003J\u000f\u0010\u001e\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u001e\u0010\u0003R.\u0010 \u001a\b\u0012\u0004\u0012\u00020\u00170\u001f8\u0006@\u0006X\u0087\u000e¢\u0006\u0018\n\u0004\b \u0010!\u0012\u0004\b%\u0010\u0003\u001a\u0004\b \u0010\"\"\u0004\b#\u0010$R0\u0010&\u001a\n\u0012\u0004\u0012\u00020\u0017\u0018\u00010\u00168\u0006@\u0006X\u0087\u000e¢\u0006\u0018\n\u0004\b&\u0010'\u0012\u0004\b,\u0010\u0003\u001a\u0004\b(\u0010)\"\u0004\b*\u0010+R\"\u0010.\u001a\u00020-8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b.\u0010/\u001a\u0004\b0\u00101\"\u0004\b2\u00103R\u0016\u00105\u001a\u0002048\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b5\u00106¨\u00067"}, m122960d2 = {"Lcom/expedia/trips/legacy/LegacyTripsNavBarFragment;", "Lcom/expedia/trips/legacy/AbstractLegacyTripsFragment;", "<init>", "()V", "Lx43/k;", "tripsToolbar", "", "setupToolbar", "(Lx43/k;)V", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "Landroid/os/Bundle;", "savedInstanceState", "Landroid/view/View;", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", "view", "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "addToCalendarInNavbar", "Law3/s0;", "", "showToolbar", "Ln0/i1;", "showTransparentToolbar", "onScrollStateChanged", "(Law3/s0;Ln0/i1;)Lcom/expedia/trips/legacy/LegacyTripsNavBarFragment;", "onStart", "onDestroy", "Ln0/d3;", "isToolbarTransparent", "Ln0/d3;", "()Ln0/d3;", "setToolbarTransparent", "(Ln0/d3;)V", "isToolbarTransparent$annotations", "showToolbarData", "Law3/s0;", "getShowToolbarData", "()Law3/s0;", "setShowToolbarData", "(Law3/s0;)V", "getShowToolbarData$annotations", "Lx43/e;", "toolbarRenderer", "Lx43/e;", "getToolbarRenderer", "()Lx43/e;", "setToolbarRenderer", "(Lx43/e;)V", "Lcom/expedia/android/trips/databinding/LegacyTripsNavBarFragmentBinding;", "binding", "Lcom/expedia/android/trips/databinding/LegacyTripsNavBarFragmentBinding;", "trips_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes6.dex */
public final class LegacyTripsNavBarFragment extends AbstractLegacyTripsFragment {
    public static final int $stable = 8;
    private LegacyTripsNavBarFragmentBinding binding;

    @NotNull
    private InterfaceC53426d3<Boolean> isToolbarTransparent = C53513x2.m167685f(Boolean.FALSE, null, 2, null);
    private InterfaceC5625s0<Boolean> showToolbarData;
    public InterfaceC81566e toolbarRenderer;

    /* compiled from: LegacyTripsNavBarFragment.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.expedia.trips.legacy.LegacyTripsNavBarFragment$addToCalendarInNavbar$2", m123675f = "LegacyTripsNavBarFragment.kt", m123676l = {87}, m123677m = "invokeSuspend")
    /* renamed from: com.expedia.trips.legacy.LegacyTripsNavBarFragment$addToCalendarInNavbar$2 */
    public static final class C180182 extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {
        int label;

        public C180182(Continuation<? super C180182> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return LegacyTripsNavBarFragment.this.new C180182(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object objM68194g = C23268a.m68194g();
            int i14 = this.label;
            if (i14 == 0) {
                ResultKt.m122984b(obj);
                InterfaceC5605i0<SDUITripsAddToCalendarEventAttributes> addToCalendar = LegacyTripsNavBarFragment.this.getViewModel().getAddToCalendar();
                final LegacyTripsNavBarFragment legacyTripsNavBarFragment = LegacyTripsNavBarFragment.this;
                InterfaceC5606j<? super SDUITripsAddToCalendarEventAttributes> interfaceC5606j = new InterfaceC5606j() { // from class: com.expedia.trips.legacy.LegacyTripsNavBarFragment.addToCalendarInNavbar.2.1
                    @Override // aw3.InterfaceC5606j
                    public /* bridge */ /* synthetic */ Object emit(Object obj2, Continuation continuation) {
                        return emit((SDUITripsAddToCalendarEventAttributes) obj2, (Continuation<? super Unit>) continuation);
                    }

                    public final Object emit(SDUITripsAddToCalendarEventAttributes sDUITripsAddToCalendarEventAttributes, Continuation<? super Unit> continuation) {
                        Context contextRequireContext = legacyTripsNavBarFragment.requireContext();
                        Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
                        if (AddToCalendarEventHandlerKt.addToCalendar(contextRequireContext, sDUITripsAddToCalendarEventAttributes) != null) {
                            legacyTripsNavBarFragment.showSnackbar(new SnackbarViewModel(null, Boxing.m123672d(C9867R.string.added_to_calendar), 0, null, null, null, 61, null));
                        }
                        return Unit.f159932a;
                    }
                };
                this.label = 1;
                if (addToCalendar.collect(interfaceC5606j, this) == objM68194g) {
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
            return ((C180182) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: LegacyTripsNavBarFragment.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: com.expedia.trips.legacy.LegacyTripsNavBarFragment$onViewCreated$1 */
    public /* synthetic */ class C180191 extends FunctionReferenceImpl implements Function1<InterfaceViewOnClickListenerC81572k, Unit> {
        public C180191(Object obj) {
            super(1, obj, LegacyTripsNavBarFragment.class, "setupToolbar", "setupToolbar(Lcom/egcomponents/topviewnavigation/EGTopViewNavigationViewModel;)V", 0);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceViewOnClickListenerC81572k interfaceViewOnClickListenerC81572k) {
            invoke2(interfaceViewOnClickListenerC81572k);
            return Unit.f159932a;
        }

        /* renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2(InterfaceViewOnClickListenerC81572k interfaceViewOnClickListenerC81572k) {
            ((LegacyTripsNavBarFragment) this.receiver).setupToolbar(interfaceViewOnClickListenerC81572k);
        }
    }

    /* compiled from: LegacyTripsNavBarFragment.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.expedia.trips.legacy.LegacyTripsNavBarFragment$onViewCreated$2", m123675f = "LegacyTripsNavBarFragment.kt", m123676l = {53}, m123677m = "invokeSuspend")
    /* renamed from: com.expedia.trips.legacy.LegacyTripsNavBarFragment$onViewCreated$2 */
    public static final class C180202 extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {
        int label;

        /* compiled from: LegacyTripsNavBarFragment.kt */
        @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
        @DebugMetadata(m123674c = "com.expedia.trips.legacy.LegacyTripsNavBarFragment$onViewCreated$2$1", m123675f = "LegacyTripsNavBarFragment.kt", m123676l = {54}, m123677m = "invokeSuspend")
        /* renamed from: com.expedia.trips.legacy.LegacyTripsNavBarFragment$onViewCreated$2$1, reason: invalid class name */
        public static final class AnonymousClass1 extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {
            int label;
            final /* synthetic */ LegacyTripsNavBarFragment this$0;

            /* compiled from: LegacyTripsNavBarFragment.kt */
            @Metadata(m122959d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n"}, m122960d2 = {"<anonymous>", "", "show", ""}, m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
            @DebugMetadata(m123674c = "com.expedia.trips.legacy.LegacyTripsNavBarFragment$onViewCreated$2$1$1", m123675f = "LegacyTripsNavBarFragment.kt", m123676l = {}, m123677m = "invokeSuspend")
            /* renamed from: com.expedia.trips.legacy.LegacyTripsNavBarFragment$onViewCreated$2$1$1, reason: invalid class name and collision with other inner class name */
            public static final class C895681 extends SuspendLambda implements Function2<Boolean, Continuation<? super Unit>, Object> {
                /* synthetic */ boolean Z$0;
                int label;
                final /* synthetic */ LegacyTripsNavBarFragment this$0;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public C895681(LegacyTripsNavBarFragment legacyTripsNavBarFragment, Continuation<? super C895681> continuation) {
                    super(2, continuation);
                    this.this$0 = legacyTripsNavBarFragment;
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                    C895681 c895681 = new C895681(this.this$0, continuation);
                    c895681.Z$0 = ((Boolean) obj).booleanValue();
                    return c895681;
                }

                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Object invoke(Boolean bool, Continuation<? super Unit> continuation) {
                    return invoke(bool.booleanValue(), continuation);
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(Object obj) {
                    C23268a.m68194g();
                    if (this.label != 0) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.m122984b(obj);
                    this.this$0.getViewModel().setToolbarTitleState(this.Z$0);
                    return Unit.f159932a;
                }

                public final Object invoke(boolean z14, Continuation<? super Unit> continuation) {
                    return ((C895681) create(Boolean.valueOf(z14), continuation)).invokeSuspend(Unit.f159932a);
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public AnonymousClass1(LegacyTripsNavBarFragment legacyTripsNavBarFragment, Continuation<? super AnonymousClass1> continuation) {
                super(2, continuation);
                this.this$0 = legacyTripsNavBarFragment;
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
                    InterfaceC5625s0<Boolean> showToolbarData = this.this$0.getShowToolbarData();
                    if (showToolbarData != null) {
                        C895681 c895681 = new C895681(this.this$0, null);
                        this.label = 1;
                        if (C5608k.m25696k(showToolbarData, c895681, this) == objM68194g) {
                            return objM68194g;
                        }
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

        public C180202(Continuation<? super C180202> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return LegacyTripsNavBarFragment.this.new C180202(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object objM68194g = C23268a.m68194g();
            int i14 = this.label;
            if (i14 == 0) {
                ResultKt.m122984b(obj);
                AbstractC4126q lifecycle = LegacyTripsNavBarFragment.this.getViewLifecycleOwner().getLifecycle();
                AbstractC4126q.b bVar = AbstractC4126q.b.CREATED;
                AnonymousClass1 anonymousClass1 = new AnonymousClass1(LegacyTripsNavBarFragment.this, null);
                this.label = 1;
                if (C4124p0.m18741a(lifecycle, bVar, anonymousClass1, this) == objM68194g) {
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
            return ((C180202) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit addToCalendarInNavbar$lambda$2(LegacyTripsNavBarFragment legacyTripsNavBarFragment, Boolean bool) {
        if (bool.booleanValue()) {
            PermissionsUtils permissionsUtils = PermissionsUtils.INSTANCE;
            FragmentActivity fragmentActivityRequireActivity = legacyTripsNavBarFragment.requireActivity();
            Intrinsics.checkNotNullExpressionValue(fragmentActivityRequireActivity, "requireActivity(...)");
            permissionsUtils.requestCalendarPermission(fragmentActivityRequireActivity);
        }
        return Unit.f159932a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void setupToolbar(InterfaceViewOnClickListenerC81572k tripsToolbar) {
        LegacyTripsNavBarFragmentBinding legacyTripsNavBarFragmentBinding = null;
        if (tripsToolbar == null) {
            LegacyTripsNavBarFragmentBinding legacyTripsNavBarFragmentBinding2 = this.binding;
            if (legacyTripsNavBarFragmentBinding2 == null) {
                Intrinsics.m123828w("binding");
                legacyTripsNavBarFragmentBinding2 = null;
            }
            UDSToolbar toolbar = legacyTripsNavBarFragmentBinding2.toolbar;
            Intrinsics.checkNotNullExpressionValue(toolbar, "toolbar");
            toolbar.setVisibility(8);
            LegacyTripsNavBarFragmentBinding legacyTripsNavBarFragmentBinding3 = this.binding;
            if (legacyTripsNavBarFragmentBinding3 == null) {
                Intrinsics.m123828w("binding");
            } else {
                legacyTripsNavBarFragmentBinding = legacyTripsNavBarFragmentBinding3;
            }
            legacyTripsNavBarFragmentBinding.composeToolbarContainer.setVisibility(8);
            return;
        }
        LegacyTripsNavBarFragmentBinding legacyTripsNavBarFragmentBinding4 = this.binding;
        if (legacyTripsNavBarFragmentBinding4 == null) {
            Intrinsics.m123828w("binding");
            legacyTripsNavBarFragmentBinding4 = null;
        }
        legacyTripsNavBarFragmentBinding4.toolbar.setVisibility(8);
        LegacyTripsNavBarFragmentBinding legacyTripsNavBarFragmentBinding5 = this.binding;
        if (legacyTripsNavBarFragmentBinding5 == null) {
            Intrinsics.m123828w("binding");
            legacyTripsNavBarFragmentBinding5 = null;
        }
        legacyTripsNavBarFragmentBinding5.composeToolbarContainer.setVisibility(0);
        InterfaceC81566e toolbarRenderer = getToolbarRenderer();
        InterfaceC53426d3<Boolean> showToolbarTitleState = getViewModel().getShowToolbarTitleState();
        LegacyTripsNavBarFragmentBinding legacyTripsNavBarFragmentBinding6 = this.binding;
        if (legacyTripsNavBarFragmentBinding6 == null) {
            Intrinsics.m123828w("binding");
        } else {
            legacyTripsNavBarFragmentBinding = legacyTripsNavBarFragmentBinding6;
        }
        ComposeView composeToolbarContainer = legacyTripsNavBarFragmentBinding.composeToolbarContainer;
        Intrinsics.checkNotNullExpressionValue(composeToolbarContainer, "composeToolbarContainer");
        toolbarRenderer.mo258258a(tripsToolbar, showToolbarTitleState, composeToolbarContainer, this.isToolbarTransparent, true);
    }

    public final void addToCalendarInNavbar() {
        getViewModel().getRequestCalendarPermission().m18669j(getViewLifecycleOwner(), new LegacyTripsNavBarFragment$sam$androidx_lifecycle_Observer$0(new Function1() { // from class: com.expedia.trips.legacy.j0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return LegacyTripsNavBarFragment.addToCalendarInNavbar$lambda$2(this.f55099d, (Boolean) obj);
            }
        }));
        InterfaceC4149x viewLifecycleOwner = getViewLifecycleOwner();
        Intrinsics.checkNotNullExpressionValue(viewLifecycleOwner, "getViewLifecycleOwner(...)");
        C84086k.m264625d(C4151y.m18797a(viewLifecycleOwner), null, null, new C180182(null), 3, null);
    }

    public final InterfaceC5625s0<Boolean> getShowToolbarData() {
        return this.showToolbarData;
    }

    @NotNull
    public final InterfaceC81566e getToolbarRenderer() {
        InterfaceC81566e interfaceC81566e = this.toolbarRenderer;
        if (interfaceC81566e != null) {
            return interfaceC81566e;
        }
        Intrinsics.m123828w("toolbarRenderer");
        return null;
    }

    @NotNull
    public final InterfaceC53426d3<Boolean> isToolbarTransparent() {
        return this.isToolbarTransparent;
    }

    @Override // androidx.fragment.app.Fragment
    @NotNull
    public View onCreateView(@NotNull LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        LegacyTripsNavBarFragmentBinding legacyTripsNavBarFragmentBindingInflate = LegacyTripsNavBarFragmentBinding.inflate(inflater, container, false);
        this.binding = legacyTripsNavBarFragmentBindingInflate;
        if (legacyTripsNavBarFragmentBindingInflate == null) {
            Intrinsics.m123828w("binding");
            legacyTripsNavBarFragmentBindingInflate = null;
        }
        AppBarLayout root = legacyTripsNavBarFragmentBindingInflate.getRoot();
        Intrinsics.checkNotNullExpressionValue(root, "getRoot(...)");
        return root;
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroy() {
        this.showToolbarData = null;
        super.onDestroy();
    }

    @NotNull
    public final LegacyTripsNavBarFragment onScrollStateChanged(@NotNull InterfaceC5625s0<Boolean> showToolbar, @NotNull InterfaceC53449i1<Boolean> showTransparentToolbar) {
        Intrinsics.checkNotNullParameter(showToolbar, "showToolbar");
        Intrinsics.checkNotNullParameter(showTransparentToolbar, "showTransparentToolbar");
        this.showToolbarData = showToolbar;
        this.isToolbarTransparent = showTransparentToolbar;
        return this;
    }

    @Override // com.expedia.trips.legacy.AbstractLegacyTripsFragment, androidx.fragment.app.Fragment
    public void onStart() {
        super.onStart();
        TripsFragmentViewModel.refresh$default(getViewModel(), getTripsViewArgs(), false, 2, null);
    }

    @Override // com.expedia.trips.legacy.AbstractLegacyTripsFragment, androidx.fragment.app.Fragment
    public void onViewCreated(@NotNull View view, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, savedInstanceState);
        getViewModel().onViewCreated();
        getViewModel().getToolbar().m18669j(getViewLifecycleOwner(), new LegacyTripsNavBarFragment$sam$androidx_lifecycle_Observer$0(new C180191(this)));
        InterfaceC4149x viewLifecycleOwner = getViewLifecycleOwner();
        Intrinsics.checkNotNullExpressionValue(viewLifecycleOwner, "getViewLifecycleOwner(...)");
        C84086k.m264625d(C4151y.m18797a(viewLifecycleOwner), null, null, new C180202(null), 3, null);
        addToCalendarInNavbar();
    }

    public final void setShowToolbarData(InterfaceC5625s0<Boolean> interfaceC5625s0) {
        this.showToolbarData = interfaceC5625s0;
    }

    public final void setToolbarRenderer(@NotNull InterfaceC81566e interfaceC81566e) {
        Intrinsics.checkNotNullParameter(interfaceC81566e, "<set-?>");
        this.toolbarRenderer = interfaceC81566e;
    }

    public final void setToolbarTransparent(@NotNull InterfaceC53426d3<Boolean> interfaceC53426d3) {
        Intrinsics.checkNotNullParameter(interfaceC53426d3, "<set-?>");
        this.isToolbarTransparent = interfaceC53426d3;
    }

    public static /* synthetic */ void getShowToolbarData$annotations() {
    }

    public static /* synthetic */ void isToolbarTransparent$annotations() {
    }
}
