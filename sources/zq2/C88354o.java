package zq2;

import androidx.compose.runtime.InterfaceC3048a;
import ar2.InterfaceC5119b;
import ar2.OptionSelection;
import aw3.C5608k;
import aw3.InterfaceC5604i;
import aw3.InterfaceC5606j;
import cr2.C20539a;
import du3.C23268a;
import java.util.Iterator;
import java.util.List;
import ke.ClientSideAnalytics;
import kotlin.C53493s2;
import kotlin.C53512x1;
import kotlin.InterfaceC53449i1;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import md0.vr0;
import org.jetbrains.annotations.NotNull;
import p813zj.ShoppingDropdownField;
import p813zj.ShoppingSelectableFilterOption;
import p813zj.ShoppingSortAndFilterOptionFields;
import sb3.Option;
import tz2.InterfaceC74590v;
import xv3.InterfaceC84103o0;
import zq2.C88354o;

/* compiled from: ShoppingDropdownField.kt */
@Metadata(m122959d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\u001aA\u0010\t\u001a\u00020\u00032\u0006\u0010\u0001\u001a\u00020\u00002\u0010\b\u0002\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00022\u0016\u0010\b\u001a\u0012\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00030\u0005j\u0002`\u0007H\u0001¢\u0006\u0004\b\t\u0010\n\u001a\u0011\u0010\r\u001a\u00020\f*\u00020\u000b¢\u0006\u0004\b\r\u0010\u000e\u001a+\u0010\u0014\u001a\u0004\u0018\u00010\u0006*\u00020\f2\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00100\u000f2\u0006\u0010\u0013\u001a\u00020\u0012H\u0002¢\u0006\u0004\b\u0014\u0010\u0015*$\b\u0000\u0010\u0016\"\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00030\u00052\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00030\u0005¨\u0006\u0017"}, m122960d2 = {"Lzj/z4;", "dropdownField", "Lkotlin/Function0;", "", "onDropdownCloses", "Lkotlin/Function1;", "Lar2/b;", "Lcom/eg/shareduicomponents/sortandfilter/onItemClicked;", "onItemClick", "d", "(Lzj/z4;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;II)V", "Lzj/ha;", "Lsb3/t;", "i", "(Lzj/ha;)Lsb3/t;", "", "Lzj/z4$a;", "dropdownFilterOptions", "Ltz2/v;", "tracking", "h", "(Lsb3/t;Ljava/util/List;Ltz2/v;)Lar2/b;", "onItemClicked", "sort-and-filter_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: zq2.o */
/* loaded from: classes2.dex */
public final class C88354o {

    /* compiled from: ShoppingDropdownField.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.sortandfilter.ShoppingDropdownFieldKt$ShoppingDropdownField$1$1", m123675f = "ShoppingDropdownField.kt", m123676l = {54}, m123677m = "invokeSuspend")
    @SourceDebugExtension
    /* renamed from: zq2.o$a */
    public static final class a extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f365628d;

        /* renamed from: e */
        public final /* synthetic */ InterfaceC53449i1<Boolean> f365629e;

        /* renamed from: f */
        public final /* synthetic */ InterfaceC74590v f365630f;

        /* compiled from: ShoppingDropdownField.kt */
        @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
        /* renamed from: zq2.o$a$a, reason: collision with other inner class name */
        public static final class C90382a<T> implements InterfaceC5606j {

            /* renamed from: d */
            public final /* synthetic */ InterfaceC74590v f365631d;

            public C90382a(InterfaceC74590v interfaceC74590v) {
                this.f365631d = interfaceC74590v;
            }

            /* renamed from: a */
            public final Object m277972a(boolean z14, Continuation<? super Unit> continuation) {
                InterfaceC74590v.a.m234672f(this.f365631d, "HOT.SR:SortFilterControl", "Search tools sort section dropdown clicked", null, null, 12, null);
                return Unit.f159932a;
            }

            @Override // aw3.InterfaceC5606j
            public /* bridge */ /* synthetic */ Object emit(Object obj, Continuation continuation) {
                return m277972a(((Boolean) obj).booleanValue(), continuation);
            }
        }

        /* compiled from: SafeCollector.common.kt */
        @Metadata(m122959d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00028\u00000\u0001J\u001e\u0010\u0005\u001a\u00020\u00042\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00000\u0002H\u0096@¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, m122960d2 = {"kotlinx/coroutines/flow/internal/SafeCollector_commonKt$unsafeFlow$1", "Law3/i;", "Law3/j;", "collector", "", "collect", "(Law3/j;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "kotlinx-coroutines-core"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
        @SourceDebugExtension
        /* renamed from: zq2.o$a$b */
        public static final class b implements InterfaceC5604i<Boolean> {

            /* renamed from: d */
            public final /* synthetic */ InterfaceC5604i f365632d;

            /* compiled from: Emitters.kt */
            @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
            @SourceDebugExtension
            /* renamed from: zq2.o$a$b$a, reason: collision with other inner class name */
            public static final class C90383a<T> implements InterfaceC5606j {

                /* renamed from: d */
                public final /* synthetic */ InterfaceC5606j f365633d;

                @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
                @DebugMetadata(m123674c = "com.eg.shareduicomponents.sortandfilter.ShoppingDropdownFieldKt$ShoppingDropdownField$1$1$invokeSuspend$$inlined$filter$1$2", m123675f = "ShoppingDropdownField.kt", m123676l = {50}, m123677m = "emit")
                /* renamed from: zq2.o$a$b$a$a, reason: collision with other inner class name */
                public static final class C90384a extends ContinuationImpl {

                    /* renamed from: d */
                    public /* synthetic */ Object f365634d;

                    /* renamed from: e */
                    public int f365635e;

                    public C90384a(Continuation continuation) {
                        super(continuation);
                    }

                    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final Object invokeSuspend(Object obj) {
                        this.f365634d = obj;
                        this.f365635e |= Integer.MIN_VALUE;
                        return C90383a.this.emit(null, this);
                    }
                }

                public C90383a(InterfaceC5606j interfaceC5606j) {
                    this.f365633d = interfaceC5606j;
                }

                /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
                @Override // aw3.InterfaceC5606j
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                    To view partially-correct add '--show-bad-code' argument
                */
                public final java.lang.Object emit(java.lang.Object r5, kotlin.coroutines.Continuation r6) {
                    /*
                        r4 = this;
                        boolean r0 = r6 instanceof zq2.C88354o.a.b.C90383a.C90384a
                        if (r0 == 0) goto L13
                        r0 = r6
                        zq2.o$a$b$a$a r0 = (zq2.C88354o.a.b.C90383a.C90384a) r0
                        int r1 = r0.f365635e
                        r2 = -2147483648(0xffffffff80000000, float:-0.0)
                        r3 = r1 & r2
                        if (r3 == 0) goto L13
                        int r1 = r1 - r2
                        r0.f365635e = r1
                        goto L18
                    L13:
                        zq2.o$a$b$a$a r0 = new zq2.o$a$b$a$a
                        r0.<init>(r6)
                    L18:
                        java.lang.Object r6 = r0.f365634d
                        java.lang.Object r1 = du3.C23268a.m68194g()
                        int r2 = r0.f365635e
                        r3 = 1
                        if (r2 == 0) goto L31
                        if (r2 != r3) goto L29
                        kotlin.ResultKt.m122984b(r6)
                        goto L48
                    L29:
                        java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
                        java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
                        r4.<init>(r5)
                        throw r4
                    L31:
                        kotlin.ResultKt.m122984b(r6)
                        aw3.j r4 = r4.f365633d
                        r6 = r5
                        java.lang.Boolean r6 = (java.lang.Boolean) r6
                        boolean r6 = r6.booleanValue()
                        if (r6 == 0) goto L48
                        r0.f365635e = r3
                        java.lang.Object r4 = r4.emit(r5, r0)
                        if (r4 != r1) goto L48
                        return r1
                    L48:
                        kotlin.Unit r4 = kotlin.Unit.f159932a
                        return r4
                    */
                    throw new UnsupportedOperationException("Method not decompiled: zq2.C88354o.a.b.C90383a.emit(java.lang.Object, kotlin.coroutines.Continuation):java.lang.Object");
                }
            }

            public b(InterfaceC5604i interfaceC5604i) {
                this.f365632d = interfaceC5604i;
            }

            @Override // aw3.InterfaceC5604i
            public Object collect(InterfaceC5606j<? super Boolean> interfaceC5606j, Continuation continuation) {
                Object objCollect = this.f365632d.collect(new C90383a(interfaceC5606j), continuation);
                return objCollect == C23268a.m68194g() ? objCollect : Unit.f159932a;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(InterfaceC53449i1<Boolean> interfaceC53449i1, InterfaceC74590v interfaceC74590v, Continuation<? super a> continuation) {
            super(2, continuation);
            this.f365629e = interfaceC53449i1;
            this.f365630f = interfaceC74590v;
        }

        /* renamed from: n */
        public static final boolean m277971n(InterfaceC53449i1 interfaceC53449i1) {
            return ((Boolean) interfaceC53449i1.getValue()).booleanValue();
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new a(this.f365629e, this.f365630f, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object objM68194g = C23268a.m68194g();
            int i14 = this.f365628d;
            if (i14 == 0) {
                ResultKt.m122984b(obj);
                final InterfaceC53449i1<Boolean> interfaceC53449i1 = this.f365629e;
                b bVar = new b(C5608k.m25707t(C53493s2.m167632s(new Function0() { // from class: zq2.n
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return Boolean.valueOf(C88354o.a.m277971n(interfaceC53449i1));
                    }
                })));
                C90382a c90382a = new C90382a(this.f365630f);
                this.f365628d = 1;
                if (bVar.collect(c90382a, this) == objM68194g) {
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
            return ((a) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:125:0x0266  */
    /* JADX WARN: Removed duplicated region for block: B:127:0x0271  */
    /* JADX WARN: Removed duplicated region for block: B:136:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0053  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0056  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x007a  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x007d  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x007f  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x0086  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x009c  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x00be  */
    @android.annotation.SuppressLint({"UnrememberedMutableState"})
    /* renamed from: d */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m277964d(@org.jetbrains.annotations.NotNull final p813zj.ShoppingDropdownField r23, kotlin.jvm.functions.Function0<kotlin.Unit> r24, @org.jetbrains.annotations.NotNull final kotlin.jvm.functions.Function1<? super ar2.InterfaceC5119b, kotlin.Unit> r25, androidx.compose.runtime.InterfaceC3048a r26, final int r27, final int r28) {
        /*
            Method dump skipped, instructions count: 633
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: zq2.C88354o.m277964d(zj.z4, kotlin.jvm.functions.Function0, kotlin.jvm.functions.Function1, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: e */
    public static final Unit m277965e(Function0 function0) {
        if (function0 != null) {
            function0.invoke();
        }
        return Unit.f159932a;
    }

    /* renamed from: f */
    public static final Unit m277966f(ShoppingDropdownField shoppingDropdownField, InterfaceC74590v interfaceC74590v, Function1 function1, Option it) {
        Intrinsics.checkNotNullParameter(it, "it");
        InterfaceC5119b interfaceC5119bM277968h = m277968h(it, shoppingDropdownField.m276413c(), interfaceC74590v);
        if (interfaceC5119bM277968h != null) {
            function1.invoke(interfaceC5119bM277968h);
        }
        return Unit.f159932a;
    }

    /* renamed from: g */
    public static final Unit m277967g(ShoppingDropdownField shoppingDropdownField, Function0 function0, Function1 function1, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m277964d(shoppingDropdownField, function0, function1, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* renamed from: h */
    public static final InterfaceC5119b m277968h(Option option, List<ShoppingDropdownField.DropdownFilterOption> list, InterfaceC74590v interfaceC74590v) {
        Object next;
        ShoppingSelectableFilterOption shoppingSelectableFilterOption;
        String rawValue;
        Iterator<T> it = list.iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            if (Intrinsics.m123810e(((ShoppingDropdownField.DropdownFilterOption) next).getShoppingSelectableFilterOption().getShoppingSortAndFilterOptionFields().getPrimary(), option.getLabel())) {
                break;
            }
        }
        ShoppingDropdownField.DropdownFilterOption dropdownFilterOption = (ShoppingDropdownField.DropdownFilterOption) next;
        if (dropdownFilterOption == null || (shoppingSelectableFilterOption = dropdownFilterOption.getShoppingSelectableFilterOption()) == null) {
            return null;
        }
        ClientSideAnalytics clientSideAnalytics = shoppingSelectableFilterOption.getSelectAnalytics().getClientSideAnalytics();
        String referrerId = clientSideAnalytics.getReferrerId();
        String linkName = clientSideAnalytics.getLinkName();
        vr0 eventType = clientSideAnalytics.getEventType();
        if (eventType == null || (rawValue = eventType.getRawValue()) == null) {
            rawValue = vr0.f205000g.getRawValue();
        }
        interfaceC74590v.trackEvent(referrerId, linkName, rawValue, C20539a.m59950a(shoppingSelectableFilterOption.getSelectAnalytics().getUisPrimeMessages().m275781a()));
        return InterfaceC5119b.INSTANCE.m24122a(new OptionSelection(ShoppingSelectableFilterOption.m275361b(shoppingSelectableFilterOption, null, null, null, null, true, false, false, null, null, null, null, null, 4079, null)));
    }

    @NotNull
    /* renamed from: i */
    public static final Option m277969i(@NotNull ShoppingSortAndFilterOptionFields shoppingSortAndFilterOptionFields) {
        Intrinsics.checkNotNullParameter(shoppingSortAndFilterOptionFields, "<this>");
        return new Option(shoppingSortAndFilterOptionFields.getPrimary(), shoppingSortAndFilterOptionFields.getId());
    }
}
