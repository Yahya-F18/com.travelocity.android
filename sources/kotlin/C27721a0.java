package kotlin;

import a03.InterfaceC0078e;
import a03.InterfaceC0087n;
import android.content.res.Resources;
import androidx.compose.p019ui.Modifier;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import aw3.InterfaceC5605i0;
import aw3.InterfaceC5606j;
import du3.C23268a;
import gp2.C30542d;
import gp2.DebounceInfo;
import gp2.SearchLocationCriteriaInputInternal;
import gp2.SearchLocationDeleteRecentSearchMutationCriteria;
import hp2.C32706c;
import hp2.InterfaceC32704a;
import hp2.SearchLocationState;
import java.util.List;
import kotlin.AbstractC27767l2;
import kotlin.C53512x1;
import kotlin.C53513x2;
import kotlin.C73824t;
import kotlin.C90423g0;
import kotlin.InterfaceC53426d3;
import kotlin.InterfaceC53449i1;
import kotlin.InterfaceC53450i2;
import kotlin.KotlinNothingValueException;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import md0.SearchLocationCriteriaInput;
import md0.y73;
import md0.zl2;
import p659v1.C77035t;
import p659v1.InterfaceC77038w;
import p662v4.C77246a;
import q00.SearchLocationDeleteRecentSearchMutation;
import q00.SearchLocationQuery;
import rz2.C66892f0;
import uz2.AbstractC76863d;
import xv3.C84086k;
import xv3.C84143y0;
import xv3.InterfaceC84103o0;
import yp2.C85882k;

/* compiled from: SearchLocationComponent.kt */
@Metadata(m122959d1 = {"\u0000x\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\u001aS\u0010\r\u001a\u00020\u00042\b\b\u0002\u0010\u0001\u001a\u00020\u00002\u0012\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u00022\u0006\u0010\u0007\u001a\u00020\u00062\b\b\u0002\u0010\t\u001a\u00020\b2\b\b\u0002\u0010\n\u001a\u00020\b2\b\b\u0002\u0010\f\u001a\u00020\u000bH\u0001¢\u0006\u0004\b\r\u0010\u000e\u001aM\u0010\u0019\u001a\u00020\u00042\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0012\u001a\u00020\u00112\u0012\u0010\u0014\u001a\u000e\u0012\u0004\u0012\u00020\u0013\u0012\u0004\u0012\u00020\u00040\u00022\u0018\u0010\u0018\u001a\u0014\u0012\u0004\u0012\u00020\u0016\u0012\u0004\u0012\u00020\u0017\u0012\u0004\u0012\u00020\u00040\u0015H\u0003¢\u0006\u0004\b\u0019\u0010\u001a\u001aG\u0010 \u001a\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u00020\u001f\u0018\u00010\u001e0\u001d2\u0006\u0010\u001c\u001a\u00020\u001b2\u0006\u0010\u0012\u001a\u00020\u00112\u0018\u0010\u0018\u001a\u0014\u0012\u0004\u0012\u00020\u0016\u0012\u0004\u0012\u00020\u0017\u0012\u0004\u0012\u00020\u00040\u0015H\u0003¢\u0006\u0004\b \u0010!\u001a+\u0010&\u001a\u00020\u00042\u0006\u0010#\u001a\u00020\"2\u0012\u0010%\u001a\u000e\u0012\u0004\u0012\u00020$\u0012\u0004\u0012\u00020\u00040\u0002H\u0003¢\u0006\u0004\b&\u0010'\u001a%\u0010)\u001a\u0010\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u00010(0\u001e0\u001d2\u0006\u0010#\u001a\u00020\"H\u0003¢\u0006\u0004\b)\u0010*¨\u0006,²\u0006\u000e\u0010+\u001a\u00020\b8\n@\nX\u008a\u008e\u0002"}, m122960d2 = {"Landroidx/compose/ui/Modifier;", "modifier", "Lkotlin/Function1;", "Lfp2/l2;", "", "eventHandler", "Lfp2/m2;", "typeaheadData", "", "useCustomInputTextFeatures", "isAllowKeyBoardDoneAction", "Lmd0/zl2;", "pageLocation", "o", "(Landroidx/compose/ui/Modifier;Lkotlin/jvm/functions/Function1;Lfp2/m2;ZZLmd0/zl2;Landroidx/compose/runtime/a;II)V", "Lgp2/c;", "searchLocationCriteriaInputInternal", "Lgp2/a;", "debounceInfo", "Lq00/c$f;", "onNewSearchLocationResultData", "Lkotlin/Function2;", "", "", "onTrackSearchLocationBFFRequest", "H", "(Lgp2/c;Lgp2/a;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/a;I)V", "Lmd0/g83;", "searchLocationCriteriaInput", "Ln0/d3;", "Luz2/d;", "Lq00/c$c;", "G", "(Lmd0/g83;Lgp2/a;Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/a;I)Ln0/d3;", "Lgp2/e;", "searchLocationDeleteRecentSearchMutationCriteria", "Lmd0/y73;", "onDeleteRecentSearchSuccess", "D", "(Lgp2/e;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;I)V", "Lq00/b$b;", "F", "(Lgp2/e;Landroidx/compose/runtime/a;I)Ln0/d3;", "showTypeAhead", "search-tools_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: fp2.a0 */
/* loaded from: classes2.dex */
public final class C27721a0 {

    /* compiled from: SearchLocationComponent.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.searchtools.forms.internal.fields.location.SearchLocationComponentKt$SearchLocationComponent$1$1", m123675f = "SearchLocationComponent.kt", m123676l = {}, m123677m = "invokeSuspend")
    /* renamed from: fp2.a0$a */
    public static final class a extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f102460d;

        /* renamed from: e */
        public final /* synthetic */ C32706c f102461e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(C32706c c32706c, Continuation<? super a> continuation) {
            super(2, continuation);
            this.f102461e = c32706c;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new a(this.f102461e, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) throws Resources.NotFoundException {
            C23268a.m68194g();
            if (this.f102460d != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m122984b(obj);
            this.f102461e.m96895c(new InterfaceC32704a.h());
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((a) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: SearchLocationComponent.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.searchtools.forms.internal.fields.location.SearchLocationComponentKt$getDeleteRecentSearchState$1$1", m123675f = "SearchLocationComponent.kt", m123676l = {}, m123677m = "invokeSuspend")
    /* renamed from: fp2.a0$b */
    public static final class b extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f102462d;

        /* renamed from: e */
        public final /* synthetic */ InterfaceC0078e<SearchLocationDeleteRecentSearchMutation.Data> f102463e;

        /* renamed from: f */
        public final /* synthetic */ SearchLocationDeleteRecentSearchMutation f102464f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(InterfaceC0078e<SearchLocationDeleteRecentSearchMutation.Data> interfaceC0078e, SearchLocationDeleteRecentSearchMutation searchLocationDeleteRecentSearchMutation, Continuation<? super b> continuation) {
            super(2, continuation);
            this.f102463e = interfaceC0078e;
            this.f102464f = searchLocationDeleteRecentSearchMutation;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new b(this.f102463e, this.f102464f, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            C23268a.m68194g();
            if (this.f102462d != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m122984b(obj);
            InterfaceC0078e.a.m222a(this.f102463e, this.f102464f, null, 2, null);
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((b) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: SearchLocationComponent.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.searchtools.forms.internal.fields.location.SearchLocationComponentKt$getSuggestionsState$1$1", m123675f = "SearchLocationComponent.kt", m123676l = {215}, m123677m = "invokeSuspend")
    /* renamed from: fp2.a0$c */
    public static final class c extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f102465d;

        /* renamed from: e */
        public /* synthetic */ Object f102466e;

        /* renamed from: f */
        public final /* synthetic */ DebounceInfo f102467f;

        /* renamed from: g */
        public final /* synthetic */ InterfaceC0087n<SearchLocationQuery.Data> f102468g;

        /* renamed from: h */
        public final /* synthetic */ SearchLocationQuery f102469h;

        /* renamed from: i */
        public final /* synthetic */ Function2<Long, Integer, Unit> f102470i;

        /* renamed from: j */
        public final /* synthetic */ SearchLocationCriteriaInput f102471j;

        /* compiled from: SearchLocationComponent.kt */
        @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
        @DebugMetadata(m123674c = "com.eg.shareduicomponents.searchtools.forms.internal.fields.location.SearchLocationComponentKt$getSuggestionsState$1$1$1", m123675f = "SearchLocationComponent.kt", m123676l = {218}, m123677m = "invokeSuspend")
        /* renamed from: fp2.a0$c$a */
        public static final class a extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

            /* renamed from: d */
            public int f102472d;

            /* renamed from: e */
            public final /* synthetic */ InterfaceC0087n<SearchLocationQuery.Data> f102473e;

            /* renamed from: f */
            public final /* synthetic */ C85882k f102474f;

            /* renamed from: g */
            public final /* synthetic */ Function2<Long, Integer, Unit> f102475g;

            /* renamed from: h */
            public final /* synthetic */ SearchLocationCriteriaInput f102476h;

            /* compiled from: SearchLocationComponent.kt */
            @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
            /* renamed from: fp2.a0$c$a$a, reason: collision with other inner class name */
            public static final class C89702a<T> implements InterfaceC5606j {

                /* renamed from: d */
                public final /* synthetic */ C85882k f102477d;

                /* renamed from: e */
                public final /* synthetic */ Function2<Long, Integer, Unit> f102478e;

                /* renamed from: f */
                public final /* synthetic */ SearchLocationCriteriaInput f102479f;

                /* JADX WARN: Multi-variable type inference failed */
                public C89702a(C85882k c85882k, Function2<? super Long, ? super Integer, Unit> function2, SearchLocationCriteriaInput searchLocationCriteriaInput) {
                    this.f102477d = c85882k;
                    this.f102478e = function2;
                    this.f102479f = searchLocationCriteriaInput;
                }

                @Override // aw3.InterfaceC5606j
                /* renamed from: a, reason: merged with bridge method [inline-methods] */
                public final Object emit(AbstractC76863d<SearchLocationQuery.Data> abstractC76863d, Continuation<? super Unit> continuation) {
                    this.f102477d.m269689c();
                    if (!(abstractC76863d instanceof AbstractC76863d.Success) || this.f102477d.m269687a() <= 0) {
                        return Unit.f159932a;
                    }
                    Function2<Long, Integer, Unit> function2 = this.f102478e;
                    Long lM123673e = Boxing.m123673e(this.f102477d.m269687a());
                    String strM146515a = this.f102479f.m150396d().m146515a();
                    if (strM146515a == null) {
                        strM146515a = "";
                    }
                    function2.invoke(lM123673e, Boxing.m123672d(strM146515a.length()));
                    return Unit.f159932a;
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            public a(InterfaceC0087n<SearchLocationQuery.Data> interfaceC0087n, C85882k c85882k, Function2<? super Long, ? super Integer, Unit> function2, SearchLocationCriteriaInput searchLocationCriteriaInput, Continuation<? super a> continuation) {
                super(2, continuation);
                this.f102473e = interfaceC0087n;
                this.f102474f = c85882k;
                this.f102475g = function2;
                this.f102476h = searchLocationCriteriaInput;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new a(this.f102473e, this.f102474f, this.f102475g, this.f102476h, continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                Object objM68194g = C23268a.m68194g();
                int i14 = this.f102472d;
                if (i14 == 0) {
                    ResultKt.m122984b(obj);
                    InterfaceC5605i0 state = this.f102473e.getState();
                    C89702a c89702a = new C89702a(this.f102474f, this.f102475g, this.f102476h);
                    this.f102472d = 1;
                    if (state.collect(c89702a, this) == objM68194g) {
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
                return ((a) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public c(DebounceInfo debounceInfo, InterfaceC0087n<SearchLocationQuery.Data> interfaceC0087n, SearchLocationQuery searchLocationQuery, Function2<? super Long, ? super Integer, Unit> function2, SearchLocationCriteriaInput searchLocationCriteriaInput, Continuation<? super c> continuation) {
            super(2, continuation);
            this.f102467f = debounceInfo;
            this.f102468g = interfaceC0087n;
            this.f102469h = searchLocationQuery;
            this.f102470i = function2;
            this.f102471j = searchLocationCriteriaInput;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            c cVar = new c(this.f102467f, this.f102468g, this.f102469h, this.f102470i, this.f102471j, continuation);
            cVar.f102466e = obj;
            return cVar;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            InterfaceC84103o0 interfaceC84103o0;
            Object objM68194g = C23268a.m68194g();
            int i14 = this.f102465d;
            if (i14 == 0) {
                ResultKt.m122984b(obj);
                InterfaceC84103o0 interfaceC84103o02 = (InterfaceC84103o0) this.f102466e;
                long debounceValue = (this.f102467f.getIsFirstCall() || !this.f102467f.getIsDebounceOn()) ? 0L : this.f102467f.getDebounceValue();
                this.f102466e = interfaceC84103o02;
                this.f102465d = 1;
                if (C84143y0.m264760b(debounceValue, this) == objM68194g) {
                    return objM68194g;
                }
                interfaceC84103o0 = interfaceC84103o02;
            } else {
                if (i14 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                InterfaceC84103o0 interfaceC84103o03 = (InterfaceC84103o0) this.f102466e;
                ResultKt.m122984b(obj);
                interfaceC84103o0 = interfaceC84103o03;
            }
            C85882k c85882k = new C85882k();
            C84086k.m264625d(interfaceC84103o0, null, null, new a(this.f102468g, c85882k, this.f102470i, this.f102471j, null), 3, null);
            c85882k.m269688b();
            InterfaceC0087n.a.m243a(this.f102468g, this.f102469h, null, null, false, 14, null);
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((c) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* renamed from: A */
    public static final Unit m82620A(C32706c c32706c, y73 it) throws Resources.NotFoundException {
        Intrinsics.checkNotNullParameter(it, "it");
        c32706c.m96895c(new InterfaceC32704a.b(it));
        return Unit.f159932a;
    }

    /* renamed from: B */
    public static final InterfaceC53449i1 m82621B() {
        return C53513x2.m167685f(Boolean.TRUE, null, 2, null);
    }

    /* renamed from: C */
    public static final boolean m82622C(InterfaceC53449i1<Boolean> interfaceC53449i1) {
        return interfaceC53449i1.getValue().booleanValue();
    }

    /* renamed from: D */
    public static final void m82623D(final SearchLocationDeleteRecentSearchMutationCriteria searchLocationDeleteRecentSearchMutationCriteria, final Function1<? super y73, Unit> function1, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        SearchLocationDeleteRecentSearchMutation.Data dataMo240752a;
        SearchLocationDeleteRecentSearchMutation.SearchLocationDeleteRecentSearch searchLocationDeleteRecentSearch;
        y73 status;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(202978877);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(searchLocationDeleteRecentSearchMutationCriteria) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(function1) ? 32 : 16;
        }
        if ((i15 & 19) == 18 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(202978877, i15, -1, "com.eg.shareduicomponents.searchtools.forms.internal.fields.location.deleteRecentSearchesIfShould (SearchLocationComponent.kt:236)");
            }
            if (!searchLocationDeleteRecentSearchMutationCriteria.m91126c().isEmpty() && (dataMo240752a = m82625F(searchLocationDeleteRecentSearchMutationCriteria, interfaceC3048aMo12172C, i15 & 14).getValue().mo240752a()) != null && (searchLocationDeleteRecentSearch = dataMo240752a.getSearchLocationDeleteRecentSearch()) != null && (status = searchLocationDeleteRecentSearch.getStatus()) != null) {
                function1.invoke(status);
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: fp2.p
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C27721a0.m82624E(searchLocationDeleteRecentSearchMutationCriteria, function1, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: E */
    public static final Unit m82624E(SearchLocationDeleteRecentSearchMutationCriteria searchLocationDeleteRecentSearchMutationCriteria, Function1 function1, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m82623D(searchLocationDeleteRecentSearchMutationCriteria, function1, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: F */
    public static final InterfaceC53426d3<AbstractC76863d<SearchLocationDeleteRecentSearchMutation.Data>> m82625F(SearchLocationDeleteRecentSearchMutationCriteria searchLocationDeleteRecentSearchMutationCriteria, InterfaceC3048a interfaceC3048a, int i14) {
        interfaceC3048a.mo12271u(-1282717580);
        if (C3049b.m12463J()) {
            C3049b.m12472S(-1282717580, i14, -1, "com.eg.shareduicomponents.searchtools.forms.internal.fields.location.getDeleteRecentSearchState (SearchLocationComponent.kt:250)");
        }
        SearchLocationDeleteRecentSearchMutation searchLocationDeleteRecentSearchMutation = new SearchLocationDeleteRecentSearchMutation(C66892f0.m209675E(interfaceC3048a, 0), searchLocationDeleteRecentSearchMutationCriteria.getLineOfBusiness(), CollectionsKt.m123355s0(searchLocationDeleteRecentSearchMutationCriteria.m91126c()));
        InterfaceC0078e interfaceC0078eM209693r = C66892f0.m209693r(interfaceC3048a, 0);
        List<String> listM91126c = searchLocationDeleteRecentSearchMutationCriteria.m91126c();
        interfaceC3048a.mo12271u(1740089242);
        boolean zMo12203Q = interfaceC3048a.mo12203Q(interfaceC0078eM209693r) | interfaceC3048a.mo12203Q(searchLocationDeleteRecentSearchMutation);
        Object objMo12199O = interfaceC3048a.mo12199O();
        if (zMo12203Q || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
            objMo12199O = new b(interfaceC0078eM209693r, searchLocationDeleteRecentSearchMutation, null);
            interfaceC3048a.mo12187I(objMo12199O);
        }
        interfaceC3048a.mo12262r();
        C90423g0.m167427g(listM91126c, (Function2) objMo12199O, interfaceC3048a, 0);
        InterfaceC53426d3<AbstractC76863d<SearchLocationDeleteRecentSearchMutation.Data>> interfaceC53426d3M242495c = C77246a.m242495c(interfaceC0078eM209693r.getState(), null, null, null, interfaceC3048a, 0, 7);
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12262r();
        return interfaceC53426d3M242495c;
    }

    /* renamed from: G */
    public static final InterfaceC53426d3<AbstractC76863d<SearchLocationQuery.Data>> m82626G(SearchLocationCriteriaInput searchLocationCriteriaInput, DebounceInfo debounceInfo, Function2<? super Long, ? super Integer, Unit> function2, InterfaceC3048a interfaceC3048a, int i14) {
        interfaceC3048a.mo12271u(1437747763);
        if (C3049b.m12463J()) {
            C3049b.m12472S(1437747763, i14, -1, "com.eg.shareduicomponents.searchtools.forms.internal.fields.location.getSuggestionsState (SearchLocationComponent.kt:205)");
        }
        SearchLocationQuery searchLocationQuery = new SearchLocationQuery(C66892f0.m209675E(interfaceC3048a, 0), searchLocationCriteriaInput);
        InterfaceC0087n interfaceC0087nM209688m = C66892f0.m209688m(null, false, false, 7, null);
        interfaceC3048a.mo12271u(572954609);
        boolean zMo12203Q = ((((i14 & 896) ^ 384) > 256 && interfaceC3048a.mo12268t(function2)) || (i14 & 384) == 256) | ((((i14 & 112) ^ 48) > 32 && interfaceC3048a.mo12268t(debounceInfo)) || (i14 & 48) == 32) | interfaceC3048a.mo12203Q(interfaceC0087nM209688m) | interfaceC3048a.mo12203Q(searchLocationCriteriaInput) | interfaceC3048a.mo12203Q(searchLocationQuery);
        Object objMo12199O = interfaceC3048a.mo12199O();
        if (zMo12203Q || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
            Object cVar = new c(debounceInfo, interfaceC0087nM209688m, searchLocationQuery, function2, searchLocationCriteriaInput, null);
            interfaceC3048a.mo12187I(cVar);
            objMo12199O = cVar;
        }
        interfaceC3048a.mo12262r();
        C90423g0.m167427g(searchLocationCriteriaInput, (Function2) objMo12199O, interfaceC3048a, i14 & 14);
        InterfaceC53426d3<AbstractC76863d<SearchLocationQuery.Data>> interfaceC53426d3M242495c = C77246a.m242495c(interfaceC0087nM209688m.getState(), null, null, null, interfaceC3048a, 0, 7);
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12262r();
        return interfaceC53426d3M242495c;
    }

    /* renamed from: H */
    public static final void m82627H(final SearchLocationCriteriaInputInternal searchLocationCriteriaInputInternal, final DebounceInfo debounceInfo, final Function1<? super SearchLocationQuery.SearchLocation, Unit> function1, final Function2<? super Long, ? super Integer, Unit> function2, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        SearchLocationQuery.Data dataMo240752a;
        SearchLocationQuery.SearchLocation searchLocation;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(1079182082);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(searchLocationCriteriaInputInternal) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12268t(debounceInfo) ? 32 : 16;
        }
        if ((i14 & 384) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(function1) ? 256 : 128;
        }
        if ((i14 & 3072) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(function2) ? 2048 : 1024;
        }
        if ((i15 & 1171) == 1170 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(1079182082, i15, -1, "com.eg.shareduicomponents.searchtools.forms.internal.fields.location.updateSuggestionsIfShould (SearchLocationComponent.kt:189)");
            }
            AbstractC76863d<SearchLocationQuery.Data> value = m82626G(C30542d.m91123a(searchLocationCriteriaInputInternal), debounceInfo, function2, interfaceC3048aMo12172C, ((i15 >> 3) & 896) | (i15 & 112)).getValue();
            if (value != null && (dataMo240752a = value.mo240752a()) != null && (searchLocation = dataMo240752a.getSearchLocation()) != null) {
                function1.invoke(searchLocation);
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: fp2.q
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C27721a0.m82628I(searchLocationCriteriaInputInternal, debounceInfo, function1, function2, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: I */
    public static final Unit m82628I(SearchLocationCriteriaInputInternal searchLocationCriteriaInputInternal, DebounceInfo debounceInfo, Function1 function1, Function2 function2, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m82627H(searchLocationCriteriaInputInternal, debounceInfo, function1, function2, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* JADX WARN: Removed duplicated region for block: B:104:0x01ba  */
    /* JADX WARN: Removed duplicated region for block: B:109:0x01ee  */
    /* JADX WARN: Removed duplicated region for block: B:112:0x0212  */
    /* JADX WARN: Removed duplicated region for block: B:119:0x0265  */
    /* JADX WARN: Removed duplicated region for block: B:122:0x028f  */
    /* JADX WARN: Removed duplicated region for block: B:123:0x0291  */
    /* JADX WARN: Removed duplicated region for block: B:128:0x02ad  */
    /* JADX WARN: Removed duplicated region for block: B:143:0x0308  */
    /* JADX WARN: Removed duplicated region for block: B:146:0x031a  */
    /* JADX WARN: Removed duplicated region for block: B:147:0x031c  */
    /* JADX WARN: Removed duplicated region for block: B:152:0x032f  */
    /* JADX WARN: Removed duplicated region for block: B:157:0x0352  */
    /* JADX WARN: Removed duplicated region for block: B:162:0x037d  */
    /* JADX WARN: Removed duplicated region for block: B:165:0x03a5  */
    /* JADX WARN: Removed duplicated region for block: B:166:0x03b0  */
    /* JADX WARN: Removed duplicated region for block: B:171:0x03da  */
    /* JADX WARN: Removed duplicated region for block: B:174:0x0401  */
    /* JADX WARN: Removed duplicated region for block: B:175:0x0404  */
    /* JADX WARN: Removed duplicated region for block: B:180:0x0419  */
    /* JADX WARN: Removed duplicated region for block: B:183:0x0462  */
    /* JADX WARN: Removed duplicated region for block: B:187:0x0472  */
    /* JADX WARN: Removed duplicated region for block: B:189:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:46:0x0084  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x0089  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x00a1  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x00a6  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x00c1  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x00d1  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x00d3  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x00d7  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x00db  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x00de  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x00e3  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x00e6  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x00ea  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x00ee  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x00f5  */
    /* JADX WARN: Removed duplicated region for block: B:94:0x0157  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x0194  */
    /* renamed from: o */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m82643o(androidx.compose.p019ui.Modifier r36, @org.jetbrains.annotations.NotNull final kotlin.jvm.functions.Function1<? super kotlin.AbstractC27767l2, kotlin.Unit> r37, @org.jetbrains.annotations.NotNull final kotlin.TypeaheadData r38, boolean r39, boolean r40, md0.zl2 r41, androidx.compose.runtime.InterfaceC3048a r42, final int r43, final int r44) {
        /*
            Method dump skipped, instructions count: 1153
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.C27721a0.m82643o(androidx.compose.ui.Modifier, kotlin.jvm.functions.Function1, fp2.m2, boolean, boolean, md0.zl2, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: p */
    public static final void m82644p(InterfaceC53449i1<Boolean> interfaceC53449i1, boolean z14) {
        interfaceC53449i1.setValue(Boolean.valueOf(z14));
    }

    /* renamed from: q */
    public static final Unit m82645q(Function1 function1, InterfaceC53426d3 interfaceC53426d3, C32706c c32706c, InterfaceC53449i1 interfaceC53449i1) throws Resources.NotFoundException {
        function1.invoke(new AbstractC27767l2.d(((SearchLocationState) interfaceC53426d3.getValue()).getInputValue().length() == 0));
        m82644p(interfaceC53449i1, false);
        c32706c.m96895c(new InterfaceC32704a.g());
        return Unit.f159932a;
    }

    /* renamed from: r */
    public static final Unit m82646r(Function1 function1, boolean z14, InterfaceC53449i1 interfaceC53449i1) {
        function1.invoke(AbstractC27767l2.c.f102664a);
        if (z14) {
            m82644p(interfaceC53449i1, false);
        }
        return Unit.f159932a;
    }

    /* renamed from: s */
    public static final Unit m82647s(C32706c c32706c, Function1 function1, InterfaceC53449i1 interfaceC53449i1, InterfaceC27756j searchLocationItem) throws Resources.NotFoundException {
        Intrinsics.checkNotNullParameter(searchLocationItem, "searchLocationItem");
        c32706c.m96895c(new InterfaceC32704a.d(C73824t.m232877i(searchLocationItem), function1));
        m82644p(interfaceC53449i1, false);
        c32706c.m96895c(new InterfaceC32704a.g());
        return Unit.f159932a;
    }

    /* renamed from: t */
    public static final Unit m82648t(C32706c c32706c, InterfaceC27756j searchLocationItem) throws Resources.NotFoundException {
        Intrinsics.checkNotNullParameter(searchLocationItem, "searchLocationItem");
        c32706c.m96895c(new InterfaceC32704a.a(searchLocationItem));
        return Unit.f159932a;
    }

    /* renamed from: u */
    public static final Unit m82649u(C32706c c32706c, SearchLocationQuery.SearchLocation it) throws Resources.NotFoundException {
        Intrinsics.checkNotNullParameter(it, "it");
        c32706c.m96895c(new InterfaceC32704a.e(it));
        return Unit.f159932a;
    }

    /* renamed from: v */
    public static final Unit m82650v(InterfaceC53426d3 interfaceC53426d3, TypeaheadData typeaheadData, InterfaceC77038w semantics) {
        Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
        String inputValue = ((SearchLocationState) interfaceC53426d3.getValue()).getInputValue();
        if (inputValue.length() == 0) {
            inputValue = typeaheadData.getTextFieldPlaceHolder();
        }
        C77035t.m241632d0(semantics, inputValue);
        return Unit.f159932a;
    }

    /* renamed from: w */
    public static final Unit m82651w(C32706c c32706c, String it) throws Resources.NotFoundException {
        Intrinsics.checkNotNullParameter(it, "it");
        c32706c.m96895c(new InterfaceC32704a.c(it));
        return Unit.f159932a;
    }

    /* renamed from: x */
    public static final Unit m82652x(C32706c c32706c, Function1 function1, InterfaceC53449i1 interfaceC53449i1, InterfaceC27756j searchLocationItem, int i14) throws Resources.NotFoundException {
        Intrinsics.checkNotNullParameter(searchLocationItem, "searchLocationItem");
        c32706c.m96895c(new InterfaceC32704a.d(C73824t.m232877i(searchLocationItem), function1));
        m82644p(interfaceC53449i1, false);
        c32706c.m96895c(new InterfaceC32704a.g());
        return Unit.f159932a;
    }

    /* renamed from: y */
    public static final Unit m82653y(Modifier modifier, Function1 function1, TypeaheadData typeaheadData, boolean z14, boolean z15, zl2 zl2Var, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m82643o(modifier, function1, typeaheadData, z14, z15, zl2Var, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* renamed from: z */
    public static final Unit m82654z(C32706c c32706c, long j14, int i14) throws Resources.NotFoundException {
        c32706c.m96895c(new InterfaceC32704a.f(j14, i14));
        return Unit.f159932a;
    }
}
