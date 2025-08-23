package p33;

import android.content.Context;
import androidx.compose.p019ui.platform.AndroidCompositionLocals_androidKt;
import androidx.compose.p019ui.platform.ComposeView;
import androidx.compose.p019ui.platform.InterfaceC3552y2;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import du3.C23268a;
import hx2.C33275g;
import hz2.C33416e;
import j23.AbstractC36073o;
import kotlin.C90423g0;
import kotlin.Function0;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import p183dn.DestinationWishListResponse;
import p183dn.WishlistToast;
import p33.C59459g;
import p658v0.C76975c;
import uz2.AbstractC76863d;
import xv3.InterfaceC84103o0;

/* compiled from: EGImageListCardViewHolder.kt */
@Metadata(m122959d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\t\b\u0007\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u000f\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u0017\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\u000b\u001a\u00020\bH\u0016¢\u0006\u0004\b\u000b\u0010\fR\u0014\u0010\u0004\u001a\u00020\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u000eR\u0018\u0010\u0007\u001a\u0004\u0018\u00010\u00028\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u000f\u0010\u0010¨\u0006\u0011"}, m122960d2 = {"Lp33/g;", "Lj23/o;", "Lp33/i;", "Landroidx/compose/ui/platform/ComposeView;", "composeView", "<init>", "(Landroidx/compose/ui/platform/ComposeView;)V", "viewModel", "", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Lp33/i;)V", "onViewRecycled", "()V", "d", "Landroidx/compose/ui/platform/ComposeView;", "e", "Lp33/i;", "egcomponents_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: p33.g */
/* loaded from: classes3.dex */
public final class C59459g extends AbstractC36073o<InterfaceC59461i> {

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final ComposeView composeView;

    /* renamed from: e, reason: from kotlin metadata */
    public InterfaceC59461i viewModel;

    /* compiled from: EGImageListCardViewHolder.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: p33.g$a */
    public static final class a implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ InterfaceC59461i f236198d;

        /* compiled from: EGImageListCardViewHolder.kt */
        @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
        /* renamed from: p33.g$a$a, reason: collision with other inner class name */
        public static final class C90038a implements Function2<InterfaceC3048a, Integer, Unit> {

            /* renamed from: d */
            public final /* synthetic */ InterfaceC59461i f236199d;

            /* compiled from: EGImageListCardViewHolder.kt */
            @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
            @SourceDebugExtension
            /* renamed from: p33.g$a$a$a, reason: collision with other inner class name */
            public static final class C90039a implements Function2<InterfaceC3048a, Integer, Unit> {

                /* renamed from: d */
                public final /* synthetic */ InterfaceC59461i f236200d;

                /* compiled from: EGImageListCardViewHolder.kt */
                @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
                @DebugMetadata(m123674c = "com.egcomponents.imagelistcard.EGImageListCardViewHolder$bindViewModel$1$1$1$1$1", m123675f = "EGImageListCardViewHolder.kt", m123676l = {32}, m123677m = "invokeSuspend")
                /* renamed from: p33.g$a$a$a$a, reason: collision with other inner class name */
                public static final class C90040a extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

                    /* renamed from: d */
                    public int f236201d;

                    /* renamed from: e */
                    public final /* synthetic */ InterfaceC59461i f236202e;

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    public C90040a(InterfaceC59461i interfaceC59461i, Continuation<? super C90040a> continuation) {
                        super(2, continuation);
                        this.f236202e = interfaceC59461i;
                    }

                    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                        return new C90040a(this.f236202e, continuation);
                    }

                    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final Object invokeSuspend(Object obj) {
                        Object objM68194g = C23268a.m68194g();
                        int i14 = this.f236201d;
                        if (i14 == 0) {
                            ResultKt.m122984b(obj);
                            InterfaceC59461i interfaceC59461i = this.f236202e;
                            this.f236201d = 1;
                            if (interfaceC59461i.getDestinationData(this) == objM68194g) {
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
                        return ((C90040a) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
                    }
                }

                public C90039a(InterfaceC59461i interfaceC59461i) {
                    this.f236200d = interfaceC59461i;
                }

                /* renamed from: C */
                public static final Unit m185955C(InterfaceC59461i interfaceC59461i, Context context, String str) {
                    if (str != null) {
                        interfaceC59461i.onActionItem(context, str);
                    }
                    return Unit.f159932a;
                }

                /* renamed from: r */
                public static final Unit m185962r(InterfaceC59461i interfaceC59461i, WishlistToast toast) {
                    Intrinsics.checkNotNullParameter(toast, "toast");
                    interfaceC59461i.createToast(toast.getText());
                    interfaceC59461i.onRefresh();
                    return Unit.f159932a;
                }

                /* renamed from: v */
                public static final Unit m185963v(InterfaceC59461i interfaceC59461i, String str) {
                    if (str == null) {
                        str = "";
                    }
                    interfaceC59461i.setPlaceId(str);
                    return Unit.f159932a;
                }

                /* renamed from: w */
                public static final Unit m185964w(InterfaceC59461i interfaceC59461i, Context context, String it) {
                    Intrinsics.checkNotNullParameter(it, "it");
                    interfaceC59461i.onActionItem(context, it);
                    return Unit.f159932a;
                }

                /* renamed from: x */
                public static final Unit m185965x(InterfaceC59461i interfaceC59461i, Context context, String it) {
                    Intrinsics.checkNotNullParameter(it, "it");
                    interfaceC59461i.onActionItem(context, it);
                    return Unit.f159932a;
                }

                /* renamed from: y */
                public static final Unit m185966y(InterfaceC59461i interfaceC59461i, Context context, String it) {
                    Intrinsics.checkNotNullParameter(it, "it");
                    interfaceC59461i.onActionItem(context, it);
                    return Unit.f159932a;
                }

                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
                    m185967n(interfaceC3048a, num.intValue());
                    return Unit.f159932a;
                }

                /* renamed from: n */
                public final void m185967n(InterfaceC3048a interfaceC3048a, int i14) {
                    if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                        interfaceC3048a.mo12256p();
                        return;
                    }
                    if (C3049b.m12463J()) {
                        C3049b.m12472S(-1068771812, i14, -1, "com.egcomponents.imagelistcard.EGImageListCardViewHolder.bindViewModel.<anonymous>.<anonymous>.<anonymous> (EGImageListCardViewHolder.kt:30)");
                    }
                    Unit unit = Unit.f159932a;
                    interfaceC3048a.mo12271u(-1263716082);
                    boolean zMo12203Q = interfaceC3048a.mo12203Q(this.f236200d);
                    InterfaceC59461i interfaceC59461i = this.f236200d;
                    Object objMo12199O = interfaceC3048a.mo12199O();
                    if (zMo12203Q || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                        objMo12199O = new C90040a(interfaceC59461i, null);
                        interfaceC3048a.mo12187I(objMo12199O);
                    }
                    interfaceC3048a.mo12262r();
                    C90423g0.m167427g(unit, (Function2) objMo12199O, interfaceC3048a, 6);
                    final Context context = (Context) interfaceC3048a.mo12231e(AndroidCompositionLocals_androidKt.m14820g());
                    AbstractC76863d<DestinationWishListResponse> value = this.f236200d.getWishlistDataFlow().getValue();
                    if (value instanceof AbstractC76863d.Error) {
                        interfaceC3048a.mo12271u(-520243264);
                        interfaceC3048a.mo12262r();
                    } else if (value instanceof AbstractC76863d.Loading) {
                        interfaceC3048a.mo12271u(-520191153);
                        C33275g.m98572g(interfaceC3048a, 0);
                        interfaceC3048a.mo12262r();
                    } else {
                        if (!(value instanceof AbstractC76863d.Success)) {
                            interfaceC3048a.mo12271u(-1263709763);
                            interfaceC3048a.mo12262r();
                            throw new NoWhenBranchMatchedException();
                        }
                        interfaceC3048a.mo12271u(-520026667);
                        DestinationWishListResponse destinationWishListResponse = (DestinationWishListResponse) ((AbstractC76863d.Success) value).mo240752a();
                        interfaceC3048a.mo12271u(-1263697017);
                        boolean zMo12203Q2 = interfaceC3048a.mo12203Q(this.f236200d) | interfaceC3048a.mo12203Q(context);
                        final InterfaceC59461i interfaceC59461i2 = this.f236200d;
                        Object objMo12199O2 = interfaceC3048a.mo12199O();
                        if (zMo12203Q2 || objMo12199O2 == InterfaceC3048a.INSTANCE.m12453a()) {
                            objMo12199O2 = new Function1() { // from class: p33.a
                                @Override // kotlin.jvm.functions.Function1
                                public final Object invoke(Object obj) {
                                    return C59459g.a.C90038a.C90039a.m185964w(interfaceC59461i2, context, (String) obj);
                                }
                            };
                            interfaceC3048a.mo12187I(objMo12199O2);
                        }
                        Function1 function1 = (Function1) objMo12199O2;
                        interfaceC3048a.mo12262r();
                        interfaceC3048a.mo12271u(-1263693913);
                        boolean zMo12203Q3 = interfaceC3048a.mo12203Q(this.f236200d) | interfaceC3048a.mo12203Q(context);
                        final InterfaceC59461i interfaceC59461i3 = this.f236200d;
                        Object objMo12199O3 = interfaceC3048a.mo12199O();
                        if (zMo12203Q3 || objMo12199O3 == InterfaceC3048a.INSTANCE.m12453a()) {
                            objMo12199O3 = new Function1() { // from class: p33.b
                                @Override // kotlin.jvm.functions.Function1
                                public final Object invoke(Object obj) {
                                    return C59459g.a.C90038a.C90039a.m185965x(interfaceC59461i3, context, (String) obj);
                                }
                            };
                            interfaceC3048a.mo12187I(objMo12199O3);
                        }
                        Function1 function12 = (Function1) objMo12199O3;
                        interfaceC3048a.mo12262r();
                        interfaceC3048a.mo12271u(-1263691129);
                        boolean zMo12203Q4 = interfaceC3048a.mo12203Q(this.f236200d) | interfaceC3048a.mo12203Q(context);
                        final InterfaceC59461i interfaceC59461i4 = this.f236200d;
                        Object objMo12199O4 = interfaceC3048a.mo12199O();
                        if (zMo12203Q4 || objMo12199O4 == InterfaceC3048a.INSTANCE.m12453a()) {
                            objMo12199O4 = new Function1() { // from class: p33.c
                                @Override // kotlin.jvm.functions.Function1
                                public final Object invoke(Object obj) {
                                    return C59459g.a.C90038a.C90039a.m185966y(interfaceC59461i4, context, (String) obj);
                                }
                            };
                            interfaceC3048a.mo12187I(objMo12199O4);
                        }
                        Function1 function13 = (Function1) objMo12199O4;
                        interfaceC3048a.mo12262r();
                        interfaceC3048a.mo12271u(-1263688107);
                        boolean zMo12203Q5 = interfaceC3048a.mo12203Q(this.f236200d) | interfaceC3048a.mo12203Q(context);
                        final InterfaceC59461i interfaceC59461i5 = this.f236200d;
                        Object objMo12199O5 = interfaceC3048a.mo12199O();
                        if (zMo12203Q5 || objMo12199O5 == InterfaceC3048a.INSTANCE.m12453a()) {
                            objMo12199O5 = new Function1() { // from class: p33.d
                                @Override // kotlin.jvm.functions.Function1
                                public final Object invoke(Object obj) {
                                    return C59459g.a.C90038a.C90039a.m185955C(interfaceC59461i5, context, (String) obj);
                                }
                            };
                            interfaceC3048a.mo12187I(objMo12199O5);
                        }
                        Function1 function14 = (Function1) objMo12199O5;
                        interfaceC3048a.mo12262r();
                        interfaceC3048a.mo12271u(-1263679543);
                        boolean zMo12203Q6 = interfaceC3048a.mo12203Q(this.f236200d);
                        final InterfaceC59461i interfaceC59461i6 = this.f236200d;
                        Object objMo12199O6 = interfaceC3048a.mo12199O();
                        if (zMo12203Q6 || objMo12199O6 == InterfaceC3048a.INSTANCE.m12453a()) {
                            objMo12199O6 = new Function1() { // from class: p33.e
                                @Override // kotlin.jvm.functions.Function1
                                public final Object invoke(Object obj) {
                                    return C59459g.a.C90038a.C90039a.m185962r(interfaceC59461i6, (WishlistToast) obj);
                                }
                            };
                            interfaceC3048a.mo12187I(objMo12199O6);
                        }
                        Function1 function15 = (Function1) objMo12199O6;
                        interfaceC3048a.mo12262r();
                        interfaceC3048a.mo12271u(-1263669820);
                        boolean zMo12203Q7 = interfaceC3048a.mo12203Q(this.f236200d);
                        final InterfaceC59461i interfaceC59461i7 = this.f236200d;
                        Object objMo12199O7 = interfaceC3048a.mo12199O();
                        if (zMo12203Q7 || objMo12199O7 == InterfaceC3048a.INSTANCE.m12453a()) {
                            objMo12199O7 = new Function1() { // from class: p33.f
                                @Override // kotlin.jvm.functions.Function1
                                public final Object invoke(Object obj) {
                                    return C59459g.a.C90038a.C90039a.m185963v(interfaceC59461i7, (String) obj);
                                }
                            };
                            interfaceC3048a.mo12187I(objMo12199O7);
                        }
                        interfaceC3048a.mo12262r();
                        C33275g.m98574i(destinationWishListResponse, function1, function12, function13, function14, function15, null, (Function1) objMo12199O7, interfaceC3048a, 0, 64);
                        interfaceC3048a.mo12262r();
                    }
                    if (C3049b.m12463J()) {
                        C3049b.m12471R();
                    }
                }
            }

            public C90038a(InterfaceC59461i interfaceC59461i) {
                this.f236199d = interfaceC59461i;
            }

            /* renamed from: a */
            public final void m185954a(InterfaceC3048a interfaceC3048a, int i14) {
                if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                    interfaceC3048a.mo12256p();
                    return;
                }
                if (C3049b.m12463J()) {
                    C3049b.m12472S(-184933145, i14, -1, "com.egcomponents.imagelistcard.EGImageListCardViewHolder.bindViewModel.<anonymous>.<anonymous> (EGImageListCardViewHolder.kt:29)");
                }
                Function0.m31514c(C76975c.m241308e(-1068771812, true, new C90039a(this.f236199d), interfaceC3048a, 54), interfaceC3048a, 6);
                if (C3049b.m12463J()) {
                    C3049b.m12471R();
                }
            }

            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
                m185954a(interfaceC3048a, num.intValue());
                return Unit.f159932a;
            }
        }

        public a(InterfaceC59461i interfaceC59461i) {
            this.f236198d = interfaceC59461i;
        }

        /* renamed from: a */
        public final void m185953a(InterfaceC3048a interfaceC3048a, int i14) {
            if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(2066325391, i14, -1, "com.egcomponents.imagelistcard.EGImageListCardViewHolder.bindViewModel.<anonymous> (EGImageListCardViewHolder.kt:28)");
            }
            C33416e.f126056a.m99020b(C76975c.m241308e(-184933145, true, new C90038a(this.f236198d), interfaceC3048a, 54), interfaceC3048a, (C33416e.f126058c << 3) | 6);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            m185953a(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C59459g(@NotNull ComposeView composeView) {
        super(composeView);
        Intrinsics.checkNotNullParameter(composeView, "composeView");
        this.composeView = composeView;
        composeView.setViewCompositionStrategy(InterfaceC3552y2.b.f19884b);
    }

    @Override // j23.AbstractC36073o
    /* renamed from: c, reason: merged with bridge method [inline-methods] */
    public void mo616b(@NotNull InterfaceC59461i viewModel) {
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        this.viewModel = viewModel;
        this.composeView.setContent(C76975c.m241306c(2066325391, true, new a(viewModel)));
    }

    @Override // j23.AbstractC36073o
    public void onViewRecycled() {
        super.onViewRecycled();
        InterfaceC59461i interfaceC59461i = this.viewModel;
        if (interfaceC59461i != null) {
            interfaceC59461i.onDestroy();
        }
        this.composeView.disposeComposition();
    }
}
