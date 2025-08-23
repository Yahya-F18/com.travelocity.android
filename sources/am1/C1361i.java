package am1;

import androidx.compose.p019ui.Modifier;
import androidx.compose.runtime.InterfaceC3048a;
import bm1.C6736a;
import du3.C23268a;
import kotlin.C53512x1;
import kotlin.C53513x2;
import kotlin.InterfaceC53426d3;
import kotlin.InterfaceC53449i1;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import md0.BookingServicingReviewInput;
import md0.BookingServicingStrategyInput;
import md0.ContextInput;
import ml1.BookingServicingExtComponents;
import re.BookingServicingClientActionFragment;
import re.BookingServicingToolbarFragment;
import uz2.EnumC76865f;
import wz2.EnumC81214a;
import xv3.C84086k;
import xv3.InterfaceC84103o0;
import yl1.C85700a;
import zl1.AbstractC87981a;
import zl1.AbstractC87982b;

/* compiled from: BookingServicingReviewQueryView.kt */
@Metadata(m122959d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0002\u001a³\u0001\u0010\u0019\u001a\u00020\n2\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0006\u001a\u00020\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u00042\u0014\b\u0002\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\n0\b2\u0014\b\u0002\u0010\r\u001a\u000e\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\n0\b2\b\b\u0002\u0010\u000f\u001a\u00020\u000e2\b\b\u0002\u0010\u0011\u001a\u00020\u00102\b\b\u0002\u0010\u0013\u001a\u00020\u00122\u000e\b\u0002\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\n0\u00142\n\b\u0002\u0010\u0017\u001a\u0004\u0018\u00010\u00162\u000e\b\u0002\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\n0\u0014H\u0007¢\u0006\u0004\b\u0019\u0010\u001a¨\u0006\u001d²\u0006\u000e\u0010\u001c\u001a\u00020\u001b8\n@\nX\u008a\u008e\u0002"}, m122960d2 = {"Lam1/a;", "inputs", "Lbm1/a;", "viewModel", "Landroidx/compose/ui/Modifier;", "modifier", "columnWrapperModifier", "elementsModifier", "Lkotlin/Function1;", "Lre/g3;", "", "onAction", "Lre/pe;", "onToolbarUpdated", "Lmd0/u40;", "contextInput", "Lml1/w;", "extComponents", "Lzl1/b;", "extComponentState", "Lkotlin/Function0;", "onRefreshRetry", "Lam1/j;", "helper", "onGoBack", "h", "(Lam1/a;Lbm1/a;Landroidx/compose/ui/Modifier;Landroidx/compose/ui/Modifier;Landroidx/compose/ui/Modifier;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lmd0/u40;Lml1/w;Lzl1/b;Lkotlin/jvm/functions/Function0;Lam1/j;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/a;III)V", "", "hasDoneQuery", "booking-servicing_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: am1.i */
/* loaded from: classes18.dex */
public final class C1361i {

    /* compiled from: BookingServicingReviewQueryView.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.bookingservicing.review.presentation.view.BookingServicingReviewQueryViewKt$BookingServicingReviewQueryView$5$1", m123675f = "BookingServicingReviewQueryView.kt", m123676l = {54}, m123677m = "invokeSuspend")
    /* renamed from: am1.i$a */
    public static final class a extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f6814d;

        /* renamed from: e */
        public final /* synthetic */ C6736a f6815e;

        /* renamed from: f */
        public final /* synthetic */ ContextInput f6816f;

        /* renamed from: g */
        public final /* synthetic */ BookingServicingReviewQueryViewInputs f6817g;

        /* renamed from: h */
        public final /* synthetic */ InterfaceC53449i1<Boolean> f6818h;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(C6736a c6736a, ContextInput contextInput, BookingServicingReviewQueryViewInputs bookingServicingReviewQueryViewInputs, InterfaceC53449i1<Boolean> interfaceC53449i1, Continuation<? super a> continuation) {
            super(2, continuation);
            this.f6815e = c6736a;
            this.f6816f = contextInput;
            this.f6817g = bookingServicingReviewQueryViewInputs;
            this.f6818h = interfaceC53449i1;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new a(this.f6815e, this.f6816f, this.f6817g, this.f6818h, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            a aVar;
            Object objM68194g = C23268a.m68194g();
            int i14 = this.f6814d;
            if (i14 == 0) {
                ResultKt.m122984b(obj);
                if (!C1361i.m4339j(this.f6818h)) {
                    C6736a c6736a = this.f6815e;
                    ContextInput contextInput = this.f6816f;
                    BookingServicingStrategyInput strategy = this.f6817g.getStrategy();
                    BookingServicingReviewInput reviewInput = this.f6817g.getReviewInput();
                    EnumC81214a cacheStrategy = this.f6817g.getCacheStrategy();
                    EnumC76865f fetchStrategy = this.f6817g.getFetchStrategy();
                    this.f6814d = 1;
                    aVar = this;
                    if (c6736a.makeQuery(contextInput, strategy, reviewInput, cacheStrategy, fetchStrategy, aVar) == objM68194g) {
                        return objM68194g;
                    }
                }
                return Unit.f159932a;
            }
            if (i14 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m122984b(obj);
            aVar = this;
            C1361i.m4340k(aVar.f6818h, true);
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((a) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: BookingServicingReviewQueryView.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.bookingservicing.review.presentation.view.BookingServicingReviewQueryViewKt$BookingServicingReviewQueryView$6$1", m123675f = "BookingServicingReviewQueryView.kt", m123676l = {}, m123677m = "invokeSuspend")
    /* renamed from: am1.i$b */
    public static final class b extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f6819d;

        /* renamed from: e */
        public final /* synthetic */ InterfaceC53426d3<AbstractC87981a> f6820e;

        /* renamed from: f */
        public final /* synthetic */ Function1<BookingServicingToolbarFragment, Unit> f6821f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public b(InterfaceC53426d3<? extends AbstractC87981a> interfaceC53426d3, Function1<? super BookingServicingToolbarFragment, Unit> function1, Continuation<? super b> continuation) {
            super(2, continuation);
            this.f6820e = interfaceC53426d3;
            this.f6821f = function1;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new b(this.f6820e, this.f6821f, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            C23268a.m68194g();
            if (this.f6819d != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m122984b(obj);
            BookingServicingToolbarFragment bookingServicingToolbarFragmentM269155a = C85700a.m269155a(this.f6820e.getValue());
            if (bookingServicingToolbarFragmentM269155a != null) {
                this.f6821f.invoke(bookingServicingToolbarFragmentM269155a);
            }
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((b) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: BookingServicingReviewQueryView.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.bookingservicing.review.presentation.view.BookingServicingReviewQueryViewKt$BookingServicingReviewQueryView$7$1$1", m123675f = "BookingServicingReviewQueryView.kt", m123676l = {79}, m123677m = "invokeSuspend")
    /* renamed from: am1.i$c */
    public static final class c extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f6822d;

        /* renamed from: e */
        public final /* synthetic */ C6736a f6823e;

        /* renamed from: f */
        public final /* synthetic */ ContextInput f6824f;

        /* renamed from: g */
        public final /* synthetic */ BookingServicingReviewQueryViewInputs f6825g;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(C6736a c6736a, ContextInput contextInput, BookingServicingReviewQueryViewInputs bookingServicingReviewQueryViewInputs, Continuation<? super c> continuation) {
            super(2, continuation);
            this.f6823e = c6736a;
            this.f6824f = contextInput;
            this.f6825g = bookingServicingReviewQueryViewInputs;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new c(this.f6823e, this.f6824f, this.f6825g, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object objM68194g = C23268a.m68194g();
            int i14 = this.f6822d;
            if (i14 == 0) {
                ResultKt.m122984b(obj);
                C6736a c6736a = this.f6823e;
                ContextInput contextInput = this.f6824f;
                BookingServicingStrategyInput strategy = this.f6825g.getStrategy();
                BookingServicingReviewInput reviewInput = this.f6825g.getReviewInput();
                EnumC81214a cacheStrategy = this.f6825g.getCacheStrategy();
                EnumC76865f fetchStrategy = this.f6825g.getFetchStrategy();
                this.f6822d = 1;
                if (c6736a.makeQuery(contextInput, strategy, reviewInput, cacheStrategy, fetchStrategy, this) == objM68194g) {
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
            return ((c) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:100:0x011d  */
    /* JADX WARN: Removed duplicated region for block: B:101:0x0122  */
    /* JADX WARN: Removed duplicated region for block: B:110:0x0139  */
    /* JADX WARN: Removed duplicated region for block: B:111:0x0142  */
    /* JADX WARN: Removed duplicated region for block: B:121:0x0162  */
    /* JADX WARN: Removed duplicated region for block: B:123:0x0169  */
    /* JADX WARN: Removed duplicated region for block: B:133:0x018a  */
    /* JADX WARN: Removed duplicated region for block: B:134:0x018d  */
    /* JADX WARN: Removed duplicated region for block: B:145:0x01b6  */
    /* JADX WARN: Removed duplicated region for block: B:151:0x01d9  */
    /* JADX WARN: Removed duplicated region for block: B:164:0x0218  */
    /* JADX WARN: Removed duplicated region for block: B:165:0x021a  */
    /* JADX WARN: Removed duplicated region for block: B:166:0x021d  */
    /* JADX WARN: Removed duplicated region for block: B:168:0x0220  */
    /* JADX WARN: Removed duplicated region for block: B:170:0x0224  */
    /* JADX WARN: Removed duplicated region for block: B:171:0x0227  */
    /* JADX WARN: Removed duplicated region for block: B:173:0x022a  */
    /* JADX WARN: Removed duplicated region for block: B:177:0x024a  */
    /* JADX WARN: Removed duplicated region for block: B:179:0x024d  */
    /* JADX WARN: Removed duplicated region for block: B:183:0x026d  */
    /* JADX WARN: Removed duplicated region for block: B:186:0x0272  */
    /* JADX WARN: Removed duplicated region for block: B:187:0x0279  */
    /* JADX WARN: Removed duplicated region for block: B:190:0x027f  */
    /* JADX WARN: Removed duplicated region for block: B:192:0x0299  */
    /* JADX WARN: Removed duplicated region for block: B:193:0x029c  */
    /* JADX WARN: Removed duplicated region for block: B:195:0x02a0  */
    /* JADX WARN: Removed duplicated region for block: B:199:0x02c1  */
    /* JADX WARN: Removed duplicated region for block: B:201:0x02c5  */
    /* JADX WARN: Removed duplicated region for block: B:202:0x02c7  */
    /* JADX WARN: Removed duplicated region for block: B:205:0x02cd  */
    /* JADX WARN: Removed duplicated region for block: B:209:0x0302  */
    /* JADX WARN: Removed duplicated region for block: B:212:0x031f  */
    /* JADX WARN: Removed duplicated region for block: B:215:0x0351  */
    /* JADX WARN: Removed duplicated region for block: B:218:0x0382  */
    /* JADX WARN: Removed duplicated region for block: B:221:0x03d4  */
    /* JADX WARN: Removed duplicated region for block: B:222:0x03d7  */
    /* JADX WARN: Removed duplicated region for block: B:227:0x03e5  */
    /* JADX WARN: Removed duplicated region for block: B:230:0x041a  */
    /* JADX WARN: Removed duplicated region for block: B:231:0x041d  */
    /* JADX WARN: Removed duplicated region for block: B:236:0x042b  */
    /* JADX WARN: Removed duplicated region for block: B:239:0x044e  */
    /* JADX WARN: Removed duplicated region for block: B:240:0x0451  */
    /* JADX WARN: Removed duplicated region for block: B:243:0x0463  */
    /* JADX WARN: Removed duplicated region for block: B:250:0x0477  */
    /* JADX WARN: Removed duplicated region for block: B:253:0x04ce  */
    /* JADX WARN: Removed duplicated region for block: B:257:0x04ec  */
    /* JADX WARN: Removed duplicated region for block: B:259:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:36:0x006b  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x0070  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x0087  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x008c  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x00a5  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x00aa  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x00c3  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x00c8  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x00e1  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x00f7  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x00ff  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x0115  */
    /* renamed from: h */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m4337h(@org.jetbrains.annotations.NotNull final am1.BookingServicingReviewQueryViewInputs r39, @org.jetbrains.annotations.NotNull final bm1.C6736a r40, androidx.compose.p019ui.Modifier r41, androidx.compose.p019ui.Modifier r42, androidx.compose.p019ui.Modifier r43, kotlin.jvm.functions.Function1<? super re.BookingServicingClientActionFragment, kotlin.Unit> r44, kotlin.jvm.functions.Function1<? super re.BookingServicingToolbarFragment, kotlin.Unit> r45, md0.ContextInput r46, ml1.BookingServicingExtComponents r47, zl1.AbstractC87982b r48, kotlin.jvm.functions.Function0<kotlin.Unit> r49, am1.C1362j r50, kotlin.jvm.functions.Function0<kotlin.Unit> r51, androidx.compose.runtime.InterfaceC3048a r52, final int r53, final int r54, final int r55) {
        /*
            Method dump skipped, instructions count: 1280
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: am1.C1361i.m4337h(am1.a, bm1.a, androidx.compose.ui.Modifier, androidx.compose.ui.Modifier, androidx.compose.ui.Modifier, kotlin.jvm.functions.Function1, kotlin.jvm.functions.Function1, md0.u40, ml1.w, zl1.b, kotlin.jvm.functions.Function0, am1.j, kotlin.jvm.functions.Function0, androidx.compose.runtime.a, int, int, int):void");
    }

    /* renamed from: i */
    public static final Unit m4338i(BookingServicingClientActionFragment it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.f159932a;
    }

    /* renamed from: j */
    public static final boolean m4339j(InterfaceC53449i1<Boolean> interfaceC53449i1) {
        return interfaceC53449i1.getValue().booleanValue();
    }

    /* renamed from: k */
    public static final void m4340k(InterfaceC53449i1<Boolean> interfaceC53449i1, boolean z14) {
        interfaceC53449i1.setValue(Boolean.valueOf(z14));
    }

    /* renamed from: l */
    public static final Unit m4341l(Function0 function0, C6736a c6736a, InterfaceC84103o0 interfaceC84103o0, ContextInput contextInput, BookingServicingReviewQueryViewInputs bookingServicingReviewQueryViewInputs) {
        function0.invoke();
        if (c6736a.getCanRetryQuery()) {
            C84086k.m264625d(interfaceC84103o0, null, null, new c(c6736a, contextInput, bookingServicingReviewQueryViewInputs, null), 3, null);
        }
        return Unit.f159932a;
    }

    /* renamed from: m */
    public static final Unit m4342m(BookingServicingReviewQueryViewInputs bookingServicingReviewQueryViewInputs, C6736a c6736a, Modifier modifier, Modifier modifier2, Modifier modifier3, Function1 function1, Function1 function12, ContextInput contextInput, BookingServicingExtComponents bookingServicingExtComponents, AbstractC87982b abstractC87982b, Function0 function0, C1362j c1362j, Function0 function02, int i14, int i15, int i16, InterfaceC3048a interfaceC3048a, int i17) {
        m4337h(bookingServicingReviewQueryViewInputs, c6736a, modifier, modifier2, modifier3, function1, function12, contextInput, bookingServicingExtComponents, abstractC87982b, function0, c1362j, function02, interfaceC3048a, C53512x1.m167679a(i14 | 1), C53512x1.m167679a(i15), i16);
        return Unit.f159932a;
    }

    /* renamed from: n */
    public static final Unit m4343n(BookingServicingToolbarFragment it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.f159932a;
    }

    /* renamed from: o */
    public static final Unit m4344o() {
        return Unit.f159932a;
    }

    /* renamed from: p */
    public static final Unit m4345p() {
        return Unit.f159932a;
    }

    /* renamed from: q */
    public static final InterfaceC53449i1 m4346q() {
        return C53513x2.m167685f(Boolean.FALSE, null, 2, null);
    }
}
