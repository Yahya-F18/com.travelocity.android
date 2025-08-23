package co2;

import androidx.compose.foundation.layout.InterfaceC2021k;
import androidx.compose.foundation.lazy.LazyListState;
import androidx.compose.p019ui.Modifier;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import co2.C8472x;
import d00.TripsReviewCollectionQuery;
import defpackage.C31124h0;
import du3.C23268a;
import f00.ReviewCollectionCardItem;
import java.util.List;
import kotlin.C53512x1;
import kotlin.InterfaceC53449i1;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import s72.C68042r;
import tz2.InterfaceC74590v;
import vq1.C78233p;
import xv3.InterfaceC84103o0;

/* compiled from: RecentTripsReviewCollection.kt */
@Metadata(m122959d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0002\u001a7\u0010\b\u001a\u00020\u00062\u0006\u0010\u0001\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\u0014\b\u0002\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u0004H\u0007¢\u0006\u0004\b\b\u0010\t\u001a5\u0010\n\u001a\u00020\u00062\u0006\u0010\u0001\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\u0012\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u0004H\u0007¢\u0006\u0004\b\n\u0010\t\u001a5\u0010\u000b\u001a\u00020\u00062\u0006\u0010\u0001\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\u0012\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u0004H\u0007¢\u0006\u0004\b\u000b\u0010\t¨\u0006\u000e²\u0006\u000e\u0010\r\u001a\u00020\f8\n@\nX\u008a\u008e\u0002²\u0006\u000e\u0010\r\u001a\u00020\f8\n@\nX\u008a\u008e\u0002"}, m122960d2 = {"Ld00/e$f;", "carousel", "Landroidx/compose/ui/Modifier;", "modifier", "Lkotlin/Function1;", "", "", "openReviewForm", "p", "(Ld00/e$f;Landroidx/compose/ui/Modifier;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;II)V", "g", "l", "", "isVisible", "reviews_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: co2.x */
/* loaded from: classes2.dex */
public final class C8472x {

    /* compiled from: RecentTripsReviewCollection.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: co2.x$a */
    public static final class a implements Function4<InterfaceC2021k, Integer, InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ List<ReviewCollectionCardItem> f43160d;

        /* renamed from: e */
        public final /* synthetic */ InterfaceC74590v f43161e;

        /* renamed from: f */
        public final /* synthetic */ Function1<String, Unit> f43162f;

        /* JADX WARN: Multi-variable type inference failed */
        public a(List<ReviewCollectionCardItem> list, InterfaceC74590v interfaceC74590v, Function1<? super String, Unit> function1) {
            this.f43160d = list;
            this.f43161e = interfaceC74590v;
            this.f43162f = function1;
        }

        /* renamed from: h */
        public static final Unit m34458h(InterfaceC74590v interfaceC74590v, int i14, List list, Function1 function1, String reviewFormUrl) {
            Intrinsics.checkNotNullParameter(reviewFormUrl, "reviewFormUrl");
            interfaceC74590v.track(C31124h0.m92803a(i14 + 1), ((ReviewCollectionCardItem) list.get(i14)).getCard().getReviewCollectionCard().getOpenedAnalytics());
            function1.invoke(reviewFormUrl);
            return Unit.f159932a;
        }

        /* renamed from: g */
        public final void m34459g(InterfaceC2021k EGDSCarousel, final int i14, InterfaceC3048a interfaceC3048a, int i15) {
            final InterfaceC74590v interfaceC74590v;
            boolean z14;
            Intrinsics.checkNotNullParameter(EGDSCarousel, "$this$EGDSCarousel");
            if ((i15 & 48) == 0) {
                i15 |= interfaceC3048a.mo12283y(i14) ? 32 : 16;
            }
            if ((i15 & 145) == 144 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(2137031220, i15, -1, "com.eg.shareduicomponents.reviews.collectioncarousal.RecentTripsReviewCarousel.<anonymous> (RecentTripsReviewCollection.kt:117)");
            }
            ReviewCollectionCardItem reviewCollectionCardItem = (ReviewCollectionCardItem) CollectionsKt.m123365x0(this.f43160d, i14);
            if (reviewCollectionCardItem != null) {
                final List<ReviewCollectionCardItem> list = this.f43160d;
                InterfaceC74590v interfaceC74590v2 = this.f43161e;
                final Function1<String, Unit> function1 = this.f43162f;
                if (list.size() > 1) {
                    interfaceC74590v = interfaceC74590v2;
                    z14 = true;
                } else {
                    interfaceC74590v = interfaceC74590v2;
                    z14 = false;
                }
                interfaceC3048a.mo12271u(-1046284709);
                boolean zMo12203Q = interfaceC3048a.mo12203Q(interfaceC74590v) | ((i15 & 112) == 32) | interfaceC3048a.mo12203Q(list) | interfaceC3048a.mo12268t(function1);
                Object objMo12199O = interfaceC3048a.mo12199O();
                if (zMo12203Q || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                    objMo12199O = new Function1() { // from class: co2.w
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return C8472x.a.m34458h(interfaceC74590v, i14, list, function1, (String) obj);
                        }
                    };
                    interfaceC3048a.mo12187I(objMo12199O);
                }
                interfaceC3048a.mo12262r();
                C8455g.m34404l(reviewCollectionCardItem, z14, null, (Function1) objMo12199O, interfaceC3048a, 0, 4);
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function4
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC2021k interfaceC2021k, Integer num, InterfaceC3048a interfaceC3048a, Integer num2) {
            m34459g(interfaceC2021k, num.intValue(), interfaceC3048a, num2.intValue());
            return Unit.f159932a;
        }
    }

    /* compiled from: RecentTripsReviewCollection.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.reviews.collectioncarousal.RecentTripsReviewCollectionKt$RecentTripsReviewCarousel$3$1", m123675f = "RecentTripsReviewCollection.kt", m123676l = {137}, m123677m = "invokeSuspend")
    /* renamed from: co2.x$b */
    public static final class b extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f43163d;

        /* renamed from: e */
        public final /* synthetic */ LazyListState f43164e;

        /* renamed from: f */
        public final /* synthetic */ int f43165f;

        /* renamed from: g */
        public final /* synthetic */ List<ReviewCollectionCardItem> f43166g;

        /* renamed from: h */
        public final /* synthetic */ InterfaceC53449i1<Boolean> f43167h;

        /* renamed from: i */
        public final /* synthetic */ InterfaceC74590v f43168i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(LazyListState lazyListState, int i14, List<ReviewCollectionCardItem> list, InterfaceC53449i1<Boolean> interfaceC53449i1, InterfaceC74590v interfaceC74590v, Continuation<? super b> continuation) {
            super(2, continuation);
            this.f43164e = lazyListState;
            this.f43165f = i14;
            this.f43166g = list;
            this.f43167h = interfaceC53449i1;
            this.f43168i = interfaceC74590v;
        }

        /* renamed from: n */
        public static final Unit m34461n(InterfaceC74590v interfaceC74590v, List list, int i14) {
            interfaceC74590v.track(C31124h0.m92805c(i14 + 1), ((ReviewCollectionCardItem) list.get(i14)).getSelectedAnalytics());
            return Unit.f159932a;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new b(this.f43164e, this.f43165f, this.f43166g, this.f43167h, this.f43168i, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object objM68194g = C23268a.m68194g();
            int i14 = this.f43163d;
            if (i14 == 0) {
                ResultKt.m122984b(obj);
                if (C8472x.m34447j(this.f43167h)) {
                    LazyListState lazyListState = this.f43164e;
                    int i15 = this.f43165f;
                    final List<ReviewCollectionCardItem> list = this.f43166g;
                    final InterfaceC74590v interfaceC74590v = this.f43168i;
                    Function1 function1 = new Function1() { // from class: co2.y
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj2) {
                            return C8472x.b.m34461n(interfaceC74590v, list, ((Integer) obj2).intValue());
                        }
                    };
                    this.f43163d = 1;
                    if (C68042r.m213541d(lazyListState, i15, list, function1, this) == objM68194g) {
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
            return ((b) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: RecentTripsReviewCollection.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: co2.x$c */
    public static final class c implements Function4<InterfaceC2021k, Integer, InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ List<ReviewCollectionCardItem> f43169d;

        /* renamed from: e */
        public final /* synthetic */ InterfaceC74590v f43170e;

        /* renamed from: f */
        public final /* synthetic */ Function1<String, Unit> f43171f;

        /* JADX WARN: Multi-variable type inference failed */
        public c(List<ReviewCollectionCardItem> list, InterfaceC74590v interfaceC74590v, Function1<? super String, Unit> function1) {
            this.f43169d = list;
            this.f43170e = interfaceC74590v;
            this.f43171f = function1;
        }

        /* renamed from: i */
        public static final Unit m34464i(InterfaceC74590v interfaceC74590v, int i14, List list) {
            interfaceC74590v.track(C31124h0.m92805c(i14 + 1), ((ReviewCollectionCardItem) list.get(i14)).getSelectedAnalytics());
            return Unit.f159932a;
        }

        /* renamed from: k */
        public static final Unit m34465k(InterfaceC74590v interfaceC74590v, int i14, List list, Function1 function1, String reviewFormUrl) {
            Intrinsics.checkNotNullParameter(reviewFormUrl, "reviewFormUrl");
            interfaceC74590v.track(C31124h0.m92803a(i14 + 1), ((ReviewCollectionCardItem) list.get(i14)).getCard().getReviewCollectionCard().getOpenedAnalytics());
            function1.invoke(reviewFormUrl);
            return Unit.f159932a;
        }

        /* renamed from: h */
        public final void m34466h(InterfaceC2021k EGDSCarousel, final int i14, InterfaceC3048a interfaceC3048a, int i15) {
            int i16;
            Intrinsics.checkNotNullParameter(EGDSCarousel, "$this$EGDSCarousel");
            if ((i15 & 48) == 0) {
                i16 = i15 | (interfaceC3048a.mo12283y(i14) ? 32 : 16);
            } else {
                i16 = i15;
            }
            if ((i16 & 145) == 144 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1523589460, i16, -1, "com.eg.shareduicomponents.reviews.collectioncarousal.RecentTripsReviewCarouselWithStars.<anonymous> (RecentTripsReviewCollection.kt:169)");
            }
            ReviewCollectionCardItem reviewCollectionCardItem = (ReviewCollectionCardItem) CollectionsKt.m123365x0(this.f43169d, i14);
            if (reviewCollectionCardItem != null) {
                final InterfaceC74590v interfaceC74590v = this.f43170e;
                final List<ReviewCollectionCardItem> list = this.f43169d;
                final Function1<String, Unit> function1 = this.f43171f;
                Modifier.Companion companion = Modifier.INSTANCE;
                interfaceC3048a.mo12271u(1985008110);
                int i17 = i16 & 112;
                boolean zMo12203Q = interfaceC3048a.mo12203Q(interfaceC74590v) | (i17 == 32) | interfaceC3048a.mo12203Q(list);
                Object objMo12199O = interfaceC3048a.mo12199O();
                if (zMo12203Q || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                    objMo12199O = new Function0() { // from class: co2.z
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return C8472x.c.m34464i(interfaceC74590v, i14, list);
                        }
                    };
                    interfaceC3048a.mo12187I(objMo12199O);
                }
                interfaceC3048a.mo12262r();
                Modifier modifierM245735z = C78233p.m245735z(companion, "", null, false, false, false, null, (Function0) objMo12199O, 58, null);
                interfaceC3048a.mo12271u(1984994962);
                boolean zMo12203Q2 = interfaceC3048a.mo12203Q(interfaceC74590v) | (i17 == 32) | interfaceC3048a.mo12203Q(list) | interfaceC3048a.mo12268t(function1);
                Object objMo12199O2 = interfaceC3048a.mo12199O();
                if (zMo12203Q2 || objMo12199O2 == InterfaceC3048a.INSTANCE.m12453a()) {
                    objMo12199O2 = new Function1() { // from class: co2.a0
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return C8472x.c.m34465k(interfaceC74590v, i14, list, function1, (String) obj);
                        }
                    };
                    interfaceC3048a.mo12187I(objMo12199O2);
                }
                interfaceC3048a.mo12262r();
                C8464p.m34424m(reviewCollectionCardItem, modifierM245735z, (Function1) objMo12199O2, interfaceC3048a, 0, 0);
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function4
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC2021k interfaceC2021k, Integer num, InterfaceC3048a interfaceC3048a, Integer num2) {
            m34466h(interfaceC2021k, num.intValue(), interfaceC3048a, num2.intValue());
            return Unit.f159932a;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x0050  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0053  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x0076  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x0078  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x007b  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x0082  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x00a0  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x00c8  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x0147  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x01cd  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x01ee  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x01f9  */
    /* JADX WARN: Removed duplicated region for block: B:78:? A[RETURN, SYNTHETIC] */
    /* renamed from: g */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m34444g(@org.jetbrains.annotations.NotNull final d00.TripsReviewCollectionQuery.ReviewsCarousel r28, androidx.compose.p019ui.Modifier r29, @org.jetbrains.annotations.NotNull final kotlin.jvm.functions.Function1<? super java.lang.String, kotlin.Unit> r30, androidx.compose.runtime.InterfaceC3048a r31, final int r32, final int r33) {
        /*
            Method dump skipped, instructions count: 516
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: co2.C8472x.m34444g(d00.e$f, androidx.compose.ui.Modifier, kotlin.jvm.functions.Function1, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: h */
    public static final Unit m34445h(InterfaceC74590v interfaceC74590v, TripsReviewCollectionQuery.ReviewsCarousel reviewsCarousel, InterfaceC53449i1 interfaceC53449i1) {
        m34448k(interfaceC53449i1, true);
        interfaceC74590v.track(C31124h0.m92804b(), reviewsCarousel.getPresentedAnalytics());
        return Unit.f159932a;
    }

    /* renamed from: i */
    public static final Unit m34446i(TripsReviewCollectionQuery.ReviewsCarousel reviewsCarousel, Modifier modifier, Function1 function1, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m34444g(reviewsCarousel, modifier, function1, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* renamed from: j */
    public static final boolean m34447j(InterfaceC53449i1<Boolean> interfaceC53449i1) {
        return interfaceC53449i1.getValue().booleanValue();
    }

    /* renamed from: k */
    public static final void m34448k(InterfaceC53449i1<Boolean> interfaceC53449i1, boolean z14) {
        interfaceC53449i1.setValue(Boolean.valueOf(z14));
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x0050  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0053  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x0078  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x007a  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x007d  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x0084  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x00a2  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x00ca  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x010f  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x0160  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x016a  */
    /* JADX WARN: Removed duplicated region for block: B:73:? A[RETURN, SYNTHETIC] */
    /* renamed from: l */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m34449l(@org.jetbrains.annotations.NotNull final d00.TripsReviewCollectionQuery.ReviewsCarousel r21, androidx.compose.p019ui.Modifier r22, @org.jetbrains.annotations.NotNull final kotlin.jvm.functions.Function1<? super java.lang.String, kotlin.Unit> r23, androidx.compose.runtime.InterfaceC3048a r24, final int r25, final int r26) {
        /*
            Method dump skipped, instructions count: 373
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: co2.C8472x.m34449l(d00.e$f, androidx.compose.ui.Modifier, kotlin.jvm.functions.Function1, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: m */
    public static final void m34450m(InterfaceC53449i1<Boolean> interfaceC53449i1, boolean z14) {
        interfaceC53449i1.setValue(Boolean.valueOf(z14));
    }

    /* renamed from: n */
    public static final Unit m34451n(InterfaceC74590v interfaceC74590v, TripsReviewCollectionQuery.ReviewsCarousel reviewsCarousel, InterfaceC53449i1 interfaceC53449i1) {
        m34450m(interfaceC53449i1, true);
        interfaceC74590v.track(C31124h0.m92804b(), reviewsCarousel.getPresentedAnalytics());
        return Unit.f159932a;
    }

    /* renamed from: o */
    public static final Unit m34452o(TripsReviewCollectionQuery.ReviewsCarousel reviewsCarousel, Modifier modifier, Function1 function1, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m34449l(reviewsCarousel, modifier, function1, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x0048  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x004d  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0065  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x0074  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x0076  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x007a  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x007d  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x009d  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x00a4  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x00e9  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x00f5  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x00f9  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x0126  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x0150  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x015a  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x015c  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x01a7  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x01bb  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x01d9  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x01e4  */
    /* JADX WARN: Removed duplicated region for block: B:87:? A[RETURN, SYNTHETIC] */
    /* renamed from: p */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m34453p(@org.jetbrains.annotations.NotNull final d00.TripsReviewCollectionQuery.ReviewsCarousel r24, androidx.compose.p019ui.Modifier r25, kotlin.jvm.functions.Function1<? super java.lang.String, kotlin.Unit> r26, androidx.compose.runtime.InterfaceC3048a r27, final int r28, final int r29) {
        /*
            Method dump skipped, instructions count: 498
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: co2.C8472x.m34453p(d00.e$f, androidx.compose.ui.Modifier, kotlin.jvm.functions.Function1, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: q */
    public static final Unit m34454q(String it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.f159932a;
    }

    /* renamed from: r */
    public static final Unit m34455r(TripsReviewCollectionQuery.ReviewsCarousel reviewsCarousel, Modifier modifier, Function1 function1, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m34453p(reviewsCarousel, modifier, function1, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }
}
