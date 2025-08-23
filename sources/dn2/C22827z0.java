package dn2;

import androidx.view.AbstractC4086d1;
import aw3.C5608k;
import aw3.C5609k0;
import aw3.C5629u0;
import aw3.InterfaceC5595d0;
import aw3.InterfaceC5597e0;
import aw3.InterfaceC5604i;
import aw3.InterfaceC5605i0;
import aw3.InterfaceC5606j;
import aw3.InterfaceC5625s0;
import bn2.EnumC6753b;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expediagroup.p150ui.platform.mojo.protocol.model.LocalStatePropertyMutation;
import d00.OverlayReviewContentDetailsQuery;
import du3.C23268a;
import en2.AbstractC25284i;
import en2.C25282g;
import en2.EnumC25286k;
import en2.ProductReviewsOverlayState;
import en2.ReviewFilterData;
import en2.TranslatedReview;
import f00.ProductReviews;
import f00.SortAndFilterFragment;
import gn2.C30410b;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import kotlin.KotlinNothingValueException;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.C41063f;
import kotlin.collections.C41064g;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import ma.AbstractC46506w0;
import md0.BooleanValueInput;
import md0.ContextInput;
import md0.DateValueInput;
import md0.NumberValueInput;
import md0.ProductIdentifierInput;
import md0.PropertySearchCriteriaInput;
import md0.RangeValueInput;
import md0.SelectedValueInput;
import md0.ShoppingSearchCriteriaInput;
import md0.TravelSearchCriteriaInput;
import n00.ProductReviewSummaryQuery;
import org.jetbrains.annotations.NotNull;
import p401l7.C43156c;
import p401l7.C43175l0;
import p793yz.ProductReviewDetailsQuery;
import tz2.InterfaceC74590v;
import uz2.AbstractC76863d;
import uz2.InterfaceC76873n;
import vz2.AbstractC78634e;
import xc1.Event;
import xc1.Experience;
import xc1.TranslateReviewSelected;
import xv3.AbstractC84087k0;
import xv3.C84060e1;
import xv3.C84086k;
import xv3.C84107p0;
import xv3.InterfaceC84103o0;

/* compiled from: ProductReviewsViewModelImpl.kt */
@Metadata(m122959d1 = {"\u0000Ì\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010!\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0014\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010#\n\u0002\b\u0007\b\u0007\u0018\u00002\u00020\u00012\u00020\u0002B1\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\b\b\u0002\u0010\n\u001a\u00020\t\u0012\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0010\u001a\u00020\u000fH\u0002¢\u0006\u0004\b\u0012\u0010\u0013J\u0017\u0010\u0014\u001a\u00020\u00112\u0006\u0010\u0010\u001a\u00020\u000fH\u0002¢\u0006\u0004\b\u0014\u0010\u0013J\u0017\u0010\u0015\u001a\u00020\u00112\u0006\u0010\u0010\u001a\u00020\u000fH\u0002¢\u0006\u0004\b\u0015\u0010\u0013J\u0019\u0010\u0018\u001a\u00020\u00112\b\u0010\u0017\u001a\u0004\u0018\u00010\u0016H\u0002¢\u0006\u0004\b\u0018\u0010\u0019J;\u0010 \u001a\u00020\u0011\"\u0004\b\u0000\u0010\u001a*\b\u0012\u0004\u0012\u00028\u00000\u001b2\u0006\u0010\u001c\u001a\u00028\u00002\u0012\u0010\u001f\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\u001e0\u001dH\u0002¢\u0006\u0004\b \u0010!J\u000f\u0010\"\u001a\u00020\u0011H\u0016¢\u0006\u0004\b\"\u0010#J\u0017\u0010$\u001a\u00020\u00112\u0006\u0010\u0010\u001a\u00020\u000fH\u0016¢\u0006\u0004\b$\u0010\u0013J\u0017\u0010%\u001a\u00020\u00112\u0006\u0010\u0010\u001a\u00020\u000fH\u0016¢\u0006\u0004\b%\u0010\u0013J\u0017\u0010(\u001a\u00020\u00112\u0006\u0010'\u001a\u00020&H\u0016¢\u0006\u0004\b(\u0010)J\u0017\u0010*\u001a\u00020\u00112\u0006\u0010'\u001a\u00020&H\u0001¢\u0006\u0004\b*\u0010)J7\u0010/\u001a\u00020\u00112\u0006\u0010+\u001a\u00020\u00162\u0006\u0010,\u001a\u00020\u00162\f\u0010.\u001a\b\u0012\u0004\u0012\u00020\u00160-2\b\u0010\u0017\u001a\u0004\u0018\u00010\u0016H\u0016¢\u0006\u0004\b/\u00100J\u0015\u00103\u001a\b\u0012\u0004\u0012\u00020201H\u0016¢\u0006\u0004\b3\u00104J3\u00109\u001a\u00020\u00112\u0006\u00106\u001a\u0002052\u0006\u0010+\u001a\u00020\u00162\b\u00107\u001a\u0004\u0018\u00010\u00162\b\u00108\u001a\u0004\u0018\u00010\u0016H\u0016¢\u0006\u0004\b9\u0010:J\u0019\u0010;\u001a\u00020\u00112\b\u00108\u001a\u0004\u0018\u00010\u0016H\u0016¢\u0006\u0004\b;\u0010\u0019J\u0017\u0010<\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u000fH\u0016¢\u0006\u0004\b<\u0010=J\u000f\u0010>\u001a\u00020\u0011H\u0016¢\u0006\u0004\b>\u0010#J\u000f\u0010?\u001a\u00020\u0011H\u0014¢\u0006\u0004\b?\u0010#R\u0014\u0010\u0004\u001a\u00020\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b@\u0010AR\u0014\u0010\u0006\u001a\u00020\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bB\u0010CR\u0014\u0010\b\u001a\u00020\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bD\u0010ER\u0014\u0010\n\u001a\u00020\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bF\u0010GR\u0014\u0010\f\u001a\u00020\u000b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bH\u0010IR\"\u0010Q\u001a\u00020J8\u0016@\u0016X\u0096.¢\u0006\u0012\n\u0004\bK\u0010L\u001a\u0004\bM\u0010N\"\u0004\bO\u0010PR\u0016\u0010U\u001a\u00020R8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bS\u0010TR\u001a\u0010Z\u001a\b\u0012\u0004\u0012\u00020W0V8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bX\u0010YR \u0010`\u001a\b\u0012\u0004\u0012\u00020W0[8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\\\u0010]\u001a\u0004\b^\u0010_R \u0010f\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020c0b0a8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bd\u0010eR&\u0010l\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020c0b0g8\u0016X\u0096\u0004¢\u0006\f\n\u0004\bh\u0010i\u001a\u0004\bj\u0010kR\u001a\u0010o\u001a\b\u0012\u0004\u0012\u00020m0a8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bn\u0010eR \u0010r\u001a\b\u0012\u0004\u0012\u00020m0g8\u0016X\u0096\u0004¢\u0006\f\n\u0004\bp\u0010i\u001a\u0004\bq\u0010kR\u0018\u0010u\u001a\u0004\u0018\u00010s8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bM\u0010tR\u001a\u0010y\u001a\b\u0012\u0004\u0012\u00020\u00160v8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bw\u0010xR\u0016\u0010|\u001a\u00020\u001e8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bz\u0010{¨\u0006}"}, m122960d2 = {"Ldn2/z0;", "Ldn2/q0;", "Landroidx/lifecycle/d1;", "Luz2/n;", "sharedUIRepo", "Lmd0/u40;", "contextInput", "Lvz2/e;", "batching", "Lxv3/k0;", "ioDispatcher", "Ltz2/v;", "tracking", "<init>", "(Luz2/n;Lmd0/u40;Lvz2/e;Lxv3/k0;Ltz2/v;)V", "Lmd0/jx2;", "productIdentifierInput", "", "I3", "(Lmd0/jx2;)V", "G3", "H3", "", "analyticsPayload", "L3", "(Ljava/lang/String;)V", "T", "", "item", "Lkotlin/Function1;", "", "predicate", "F3", "(Ljava/util/List;Ljava/lang/Object;Lkotlin/jvm/functions/Function1;)V", "a0", "()V", "V1", "P", "Len2/i;", "action", "M", "(Len2/i;)V", "J3", "reviewId", "productId", "Lma/w0;", "targetLocale", "J0", "(Ljava/lang/String;Ljava/lang/String;Lma/w0;Ljava/lang/String;)V", "", "Lbn2/b;", "B0", "()Ljava/util/List;", "", LocalStatePropertyMutation.JSON_PROPERTY_INDEX, "reviewPresentedEventPayload", "reviewsViewedEventPayload", "O2", "(ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "C", "D0", "(Lmd0/jx2;)Lmd0/jx2;", "dispose", "onCleared", "d", "Luz2/n;", "e", "Lmd0/u40;", PhoneLaunchActivity.TAG, "Lvz2/e;", "g", "Lxv3/k0;", "h", "Ltz2/v;", "Len2/g;", "i", "Len2/g;", "q", "()Len2/g;", "K3", "(Len2/g;)V", "productReviewsListUseCase", "Lxv3/o0;", "j", "Lxv3/o0;", "ioScope", "Law3/d0;", "Len2/m;", "k", "Law3/d0;", "_translations", "Law3/i0;", "l", "Law3/i0;", "Q1", "()Law3/i0;", "translations", "Law3/e0;", "Ll7/l0;", "Lf00/f0$a;", "m", "Law3/e0;", "_reviewsData", "Law3/s0;", "n", "Law3/s0;", "U1", "()Law3/s0;", "reviewsData", "Len2/h;", "o", "_productReviewsOverlayState", "p", "G0", "productReviewsOverlayState", "Len2/j;", "Len2/j;", "reviewsFilterData", "", "r", "Ljava/util/Set;", "reviewPresentedList", "s", "Z", "sendReviewsViewedEvent", "product_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: dn2.z0 */
/* loaded from: classes2.dex */
public final class C22827z0 extends AbstractC4086d1 implements InterfaceC22809q0 {

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC76873n sharedUIRepo;

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public final ContextInput contextInput;

    /* renamed from: f, reason: from kotlin metadata */
    @NotNull
    public final AbstractC78634e batching;

    /* renamed from: g, reason: from kotlin metadata */
    @NotNull
    public final AbstractC84087k0 ioDispatcher;

    /* renamed from: h, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC74590v tracking;

    /* renamed from: i, reason: from kotlin metadata */
    public C25282g productReviewsListUseCase;

    /* renamed from: j, reason: from kotlin metadata */
    @NotNull
    public InterfaceC84103o0 ioScope;

    /* renamed from: k, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC5595d0<TranslatedReview> _translations;

    /* renamed from: l, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC5605i0<TranslatedReview> translations;

    /* renamed from: m, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC5597e0<C43175l0<ProductReviews.Detail>> _reviewsData;

    /* renamed from: n, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC5625s0<C43175l0<ProductReviews.Detail>> reviewsData;

    /* renamed from: o, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC5597e0<ProductReviewsOverlayState> _productReviewsOverlayState;

    /* renamed from: p, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC5625s0<ProductReviewsOverlayState> productReviewsOverlayState;

    /* renamed from: q, reason: from kotlin metadata */
    public ReviewFilterData reviewsFilterData;

    /* renamed from: r, reason: from kotlin metadata */
    @NotNull
    public final Set<String> reviewPresentedList;

    /* renamed from: s, reason: from kotlin metadata */
    public boolean sendReviewsViewedEvent;

    /* compiled from: ProductReviewsViewModelImpl.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: dn2.z0$a */
    public /* synthetic */ class a {

        /* renamed from: a */
        public static final /* synthetic */ int[] f79031a;

        static {
            int[] iArr = new int[EnumC25286k.values().length];
            try {
                iArr[EnumC25286k.f91158h.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[EnumC25286k.f91156f.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[EnumC25286k.f91157g.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[EnumC25286k.f91159i.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            f79031a = iArr;
        }
    }

    /* compiled from: ProductReviewsViewModelImpl.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.product.reviewDetails.reviewslist.ProductReviewsViewModelImpl$getOverlayContentDetails$1", m123675f = "ProductReviewsViewModelImpl.kt", m123676l = {310, 316}, m123677m = "invokeSuspend")
    @SourceDebugExtension
    /* renamed from: dn2.z0$b */
    public static final class b extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f79032d;

        /* renamed from: f */
        public final /* synthetic */ ProductIdentifierInput f79034f;

        /* compiled from: ProductReviewsViewModelImpl.kt */
        @Metadata(m122959d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u00032\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m122960d2 = {"Luz2/d;", "Ld00/a$b;", "it", "", "<anonymous>", "(Luz2/d;)Z"}, m122961k = 3, m122962mv = {2, 0, 0})
        @DebugMetadata(m123674c = "com.eg.shareduicomponents.product.reviewDetails.reviewslist.ProductReviewsViewModelImpl$getOverlayContentDetails$1$1", m123675f = "ProductReviewsViewModelImpl.kt", m123676l = {}, m123677m = "invokeSuspend")
        /* renamed from: dn2.z0$b$a */
        public static final class a extends SuspendLambda implements Function2<AbstractC76863d<? extends OverlayReviewContentDetailsQuery.Data>, Continuation<? super Boolean>, Object> {

            /* renamed from: d */
            public int f79035d;

            /* renamed from: e */
            public /* synthetic */ Object f79036e;

            public a(Continuation<? super a> continuation) {
                super(2, continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                a aVar = new a(continuation);
                aVar.f79036e = obj;
                return aVar;
            }

            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ Object invoke(AbstractC76863d<? extends OverlayReviewContentDetailsQuery.Data> abstractC76863d, Continuation<? super Boolean> continuation) {
                return invoke2((AbstractC76863d<OverlayReviewContentDetailsQuery.Data>) abstractC76863d, continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                C23268a.m68194g();
                if (this.f79035d != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.m122984b(obj);
                return Boxing.m123669a(((AbstractC76863d) this.f79036e) instanceof AbstractC76863d.Success);
            }

            /* renamed from: invoke, reason: avoid collision after fix types in other method */
            public final Object invoke2(AbstractC76863d<OverlayReviewContentDetailsQuery.Data> abstractC76863d, Continuation<? super Boolean> continuation) {
                return ((a) create(abstractC76863d, continuation)).invokeSuspend(Unit.f159932a);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(ProductIdentifierInput productIdentifierInput, Continuation<? super b> continuation) {
            super(2, continuation);
            this.f79034f = productIdentifierInput;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return C22827z0.this.new b(this.f79034f, continuation);
        }

        /* JADX WARN: Code restructure failed: missing block: B:14:0x0054, code lost:
        
            if (r14 == r0) goto L15;
         */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r14) {
            /*
                Method dump skipped, instructions count: 249
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: dn2.C22827z0.b.invokeSuspend(java.lang.Object):java.lang.Object");
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((b) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: ProductReviewsViewModelImpl.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.product.reviewDetails.reviewslist.ProductReviewsViewModelImpl$getReviewDetails$1", m123675f = "ProductReviewsViewModelImpl.kt", m123676l = {348, 354}, m123677m = "invokeSuspend")
    /* renamed from: dn2.z0$c */
    public static final class c extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f79037d;

        /* renamed from: f */
        public final /* synthetic */ ProductIdentifierInput f79039f;

        /* compiled from: ProductReviewsViewModelImpl.kt */
        @Metadata(m122959d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u00032\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m122960d2 = {"Luz2/d;", "Lyz/a$c;", "it", "", "<anonymous>", "(Luz2/d;)Z"}, m122961k = 3, m122962mv = {2, 0, 0})
        @DebugMetadata(m123674c = "com.eg.shareduicomponents.product.reviewDetails.reviewslist.ProductReviewsViewModelImpl$getReviewDetails$1$response$1", m123675f = "ProductReviewsViewModelImpl.kt", m123676l = {}, m123677m = "invokeSuspend")
        /* renamed from: dn2.z0$c$a */
        public static final class a extends SuspendLambda implements Function2<AbstractC76863d<? extends ProductReviewDetailsQuery.Data>, Continuation<? super Boolean>, Object> {

            /* renamed from: d */
            public int f79040d;

            /* renamed from: e */
            public /* synthetic */ Object f79041e;

            public a(Continuation<? super a> continuation) {
                super(2, continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                a aVar = new a(continuation);
                aVar.f79041e = obj;
                return aVar;
            }

            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ Object invoke(AbstractC76863d<? extends ProductReviewDetailsQuery.Data> abstractC76863d, Continuation<? super Boolean> continuation) {
                return invoke2((AbstractC76863d<ProductReviewDetailsQuery.Data>) abstractC76863d, continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                C23268a.m68194g();
                if (this.f79040d != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.m122984b(obj);
                return Boxing.m123669a(((AbstractC76863d) this.f79041e) instanceof AbstractC76863d.Success);
            }

            /* renamed from: invoke, reason: avoid collision after fix types in other method */
            public final Object invoke2(AbstractC76863d<ProductReviewDetailsQuery.Data> abstractC76863d, Continuation<? super Boolean> continuation) {
                return ((a) create(abstractC76863d, continuation)).invokeSuspend(Unit.f159932a);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(ProductIdentifierInput productIdentifierInput, Continuation<? super c> continuation) {
            super(2, continuation);
            this.f79039f = productIdentifierInput;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return C22827z0.this.new c(this.f79039f, continuation);
        }

        /* JADX WARN: Code restructure failed: missing block: B:14:0x0054, code lost:
        
            if (r10 == r0) goto L15;
         */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r10) {
            /*
                r9 = this;
                java.lang.Object r0 = du3.C23268a.m68194g()
                int r1 = r9.f79037d
                r2 = 0
                r3 = 2
                r4 = 1
                if (r1 == 0) goto L1f
                if (r1 == r4) goto L1b
                if (r1 != r3) goto L13
                kotlin.ResultKt.m122984b(r10)
                goto L57
            L13:
                java.lang.IllegalStateException r9 = new java.lang.IllegalStateException
                java.lang.String r10 = "call to 'resume' before 'invoke' with coroutine"
                r9.<init>(r10)
                throw r9
            L1b:
                kotlin.ResultKt.m122984b(r10)
                goto L47
            L1f:
                kotlin.ResultKt.m122984b(r10)
                dn2.z0 r10 = dn2.C22827z0.this
                uz2.n r10 = dn2.C22827z0.m66885y3(r10)
                yz.a r1 = new yz.a
                md0.jx2 r5 = r9.f79039f
                dn2.z0 r6 = dn2.C22827z0.this
                md0.u40 r6 = dn2.C22827z0.m66883w3(r6)
                r1.<init>(r5, r6)
                uz2.j$a r5 = new uz2.j$a
                r5.<init>()
                uz2.j r5 = r5.m240781c()
                r9.f79037d = r4
                java.lang.Object r10 = r10.mo240795a(r1, r5, r9)
                if (r10 != r0) goto L47
                goto L56
            L47:
                aw3.i r10 = (aw3.InterfaceC5604i) r10
                dn2.z0$c$a r1 = new dn2.z0$c$a
                r1.<init>(r2)
                r9.f79037d = r3
                java.lang.Object r10 = aw3.C5608k.m25656G(r10, r1, r9)
                if (r10 != r0) goto L57
            L56:
                return r0
            L57:
                uz2.d r10 = (uz2.AbstractC76863d) r10
                if (r10 == 0) goto L62
                java.lang.Object r10 = r10.mo240752a()
                r2 = r10
                yz.a$c r2 = (p793yz.ProductReviewDetailsQuery.Data) r2
            L62:
                r4 = r2
                dn2.z0 r10 = dn2.C22827z0.this
                aw3.e0 r10 = dn2.C22827z0.m66862A3(r10)
                dn2.z0 r9 = dn2.C22827z0.this
                aw3.e0 r9 = dn2.C22827z0.m66862A3(r9)
                java.lang.Object r9 = r9.getValue()
                r3 = r9
                en2.h r3 = (en2.ProductReviewsOverlayState) r3
                r7 = 6
                r8 = 0
                r5 = 0
                r6 = 0
                en2.h r9 = en2.ProductReviewsOverlayState.m75029b(r3, r4, r5, r6, r7, r8)
                r10.setValue(r9)
                kotlin.Unit r9 = kotlin.Unit.f159932a
                return r9
            */
            throw new UnsupportedOperationException("Method not decompiled: dn2.C22827z0.c.invokeSuspend(java.lang.Object):java.lang.Object");
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((c) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: ProductReviewsViewModelImpl.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.product.reviewDetails.reviewslist.ProductReviewsViewModelImpl$getReviewSummarization$1", m123675f = "ProductReviewsViewModelImpl.kt", m123676l = {293, 299}, m123677m = "invokeSuspend")
    /* renamed from: dn2.z0$d */
    public static final class d extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f79042d;

        /* renamed from: f */
        public final /* synthetic */ ProductIdentifierInput f79044f;

        /* compiled from: ProductReviewsViewModelImpl.kt */
        @Metadata(m122959d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u00032\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m122960d2 = {"Luz2/d;", "Ln00/a$c;", "it", "", "<anonymous>", "(Luz2/d;)Z"}, m122961k = 3, m122962mv = {2, 0, 0})
        @DebugMetadata(m123674c = "com.eg.shareduicomponents.product.reviewDetails.reviewslist.ProductReviewsViewModelImpl$getReviewSummarization$1$response$1", m123675f = "ProductReviewsViewModelImpl.kt", m123676l = {}, m123677m = "invokeSuspend")
        /* renamed from: dn2.z0$d$a */
        public static final class a extends SuspendLambda implements Function2<AbstractC76863d<? extends ProductReviewSummaryQuery.Data>, Continuation<? super Boolean>, Object> {

            /* renamed from: d */
            public int f79045d;

            /* renamed from: e */
            public /* synthetic */ Object f79046e;

            public a(Continuation<? super a> continuation) {
                super(2, continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                a aVar = new a(continuation);
                aVar.f79046e = obj;
                return aVar;
            }

            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ Object invoke(AbstractC76863d<? extends ProductReviewSummaryQuery.Data> abstractC76863d, Continuation<? super Boolean> continuation) {
                return invoke2((AbstractC76863d<ProductReviewSummaryQuery.Data>) abstractC76863d, continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                C23268a.m68194g();
                if (this.f79045d != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.m122984b(obj);
                return Boxing.m123669a(((AbstractC76863d) this.f79046e) instanceof AbstractC76863d.Success);
            }

            /* renamed from: invoke, reason: avoid collision after fix types in other method */
            public final Object invoke2(AbstractC76863d<ProductReviewSummaryQuery.Data> abstractC76863d, Continuation<? super Boolean> continuation) {
                return ((a) create(abstractC76863d, continuation)).invokeSuspend(Unit.f159932a);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public d(ProductIdentifierInput productIdentifierInput, Continuation<? super d> continuation) {
            super(2, continuation);
            this.f79044f = productIdentifierInput;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return C22827z0.this.new d(this.f79044f, continuation);
        }

        /* JADX WARN: Code restructure failed: missing block: B:14:0x0054, code lost:
        
            if (r10 == r0) goto L15;
         */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r10) {
            /*
                r9 = this;
                java.lang.Object r0 = du3.C23268a.m68194g()
                int r1 = r9.f79042d
                r2 = 0
                r3 = 2
                r4 = 1
                if (r1 == 0) goto L1f
                if (r1 == r4) goto L1b
                if (r1 != r3) goto L13
                kotlin.ResultKt.m122984b(r10)
                goto L57
            L13:
                java.lang.IllegalStateException r9 = new java.lang.IllegalStateException
                java.lang.String r10 = "call to 'resume' before 'invoke' with coroutine"
                r9.<init>(r10)
                throw r9
            L1b:
                kotlin.ResultKt.m122984b(r10)
                goto L47
            L1f:
                kotlin.ResultKt.m122984b(r10)
                dn2.z0 r10 = dn2.C22827z0.this
                uz2.n r10 = dn2.C22827z0.m66885y3(r10)
                n00.a r1 = new n00.a
                md0.jx2 r5 = r9.f79044f
                dn2.z0 r6 = dn2.C22827z0.this
                md0.u40 r6 = dn2.C22827z0.m66883w3(r6)
                r1.<init>(r5, r6)
                uz2.j$a r5 = new uz2.j$a
                r5.<init>()
                uz2.j r5 = r5.m240781c()
                r9.f79042d = r4
                java.lang.Object r10 = r10.mo240795a(r1, r5, r9)
                if (r10 != r0) goto L47
                goto L56
            L47:
                aw3.i r10 = (aw3.InterfaceC5604i) r10
                dn2.z0$d$a r1 = new dn2.z0$d$a
                r1.<init>(r2)
                r9.f79042d = r3
                java.lang.Object r10 = aw3.C5608k.m25656G(r10, r1, r9)
                if (r10 != r0) goto L57
            L56:
                return r0
            L57:
                uz2.d r10 = (uz2.AbstractC76863d) r10
                if (r10 == 0) goto L67
                java.lang.Object r10 = r10.mo240752a()
                n00.a$c r10 = (n00.ProductReviewSummaryQuery.Data) r10
                if (r10 == 0) goto L67
                n00.a$k r2 = r10.getProductReviewSummary()
            L67:
                r6 = r2
                dn2.z0 r10 = dn2.C22827z0.this
                aw3.e0 r10 = dn2.C22827z0.m66862A3(r10)
                dn2.z0 r9 = dn2.C22827z0.this
                aw3.e0 r9 = dn2.C22827z0.m66862A3(r9)
                java.lang.Object r9 = r9.getValue()
                r3 = r9
                en2.h r3 = (en2.ProductReviewsOverlayState) r3
                r7 = 3
                r8 = 0
                r4 = 0
                r5 = 0
                en2.h r9 = en2.ProductReviewsOverlayState.m75029b(r3, r4, r5, r6, r7, r8)
                r10.setValue(r9)
                kotlin.Unit r9 = kotlin.Unit.f159932a
                return r9
            */
            throw new UnsupportedOperationException("Method not decompiled: dn2.C22827z0.d.invokeSuspend(java.lang.Object):java.lang.Object");
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((d) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: ProductReviewsViewModelImpl.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.product.reviewDetails.reviewslist.ProductReviewsViewModelImpl$getTranslation$1", m123675f = "ProductReviewsViewModelImpl.kt", m123676l = {}, m123677m = "invokeSuspend")
    /* renamed from: dn2.z0$e */
    public static final class e extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f79047d;

        /* renamed from: f */
        public final /* synthetic */ String f79049f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public e(String str, Continuation<? super e> continuation) {
            super(2, continuation);
            this.f79049f = str;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return C22827z0.this.new e(this.f79049f, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            C23268a.m68194g();
            if (this.f79047d != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m122984b(obj);
            C22827z0.this.m66893L3(this.f79049f);
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((e) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: ProductReviewsViewModelImpl.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.product.reviewDetails.reviewslist.ProductReviewsViewModelImpl$getTranslation$2", m123675f = "ProductReviewsViewModelImpl.kt", m123676l = {383, 390, 408}, m123677m = "invokeSuspend")
    /* renamed from: dn2.z0$f */
    public static final class f extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f79050d;

        /* renamed from: f */
        public final /* synthetic */ String f79052f;

        /* renamed from: g */
        public final /* synthetic */ AbstractC46506w0<String> f79053g;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public f(String str, AbstractC46506w0<String> abstractC46506w0, Continuation<? super f> continuation) {
            super(2, continuation);
            this.f79052f = str;
            this.f79053g = abstractC46506w0;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return C22827z0.this.new f(this.f79052f, this.f79053g, continuation);
        }

        /* JADX WARN: Code restructure failed: missing block: B:31:0x00a4, code lost:
        
            if (r1.emit(r9, r8) == r0) goto L32;
         */
        /* JADX WARN: Removed duplicated region for block: B:20:0x0062  */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r9) {
            /*
                r8 = this;
                java.lang.Object r0 = du3.C23268a.m68194g()
                int r1 = r8.f79050d
                r2 = 3
                r3 = 2
                r4 = 1
                if (r1 == 0) goto L26
                if (r1 == r4) goto L22
                if (r1 == r3) goto L1e
                if (r1 != r2) goto L16
                kotlin.ResultKt.m122984b(r9)
                goto La7
            L16:
                java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
                java.lang.String r9 = "call to 'resume' before 'invoke' with coroutine"
                r8.<init>(r9)
                throw r8
            L1e:
                kotlin.ResultKt.m122984b(r9)
                goto L5b
            L22:
                kotlin.ResultKt.m122984b(r9)
                goto L50
            L26:
                kotlin.ResultKt.m122984b(r9)
                dn2.z0 r9 = dn2.C22827z0.this
                uz2.n r9 = dn2.C22827z0.m66885y3(r9)
                d00.d r1 = new d00.d
                dn2.z0 r5 = dn2.C22827z0.this
                md0.u40 r5 = dn2.C22827z0.m66883w3(r5)
                java.lang.String r6 = r8.f79052f
                ma.w0<java.lang.String> r7 = r8.f79053g
                r1.<init>(r5, r6, r7)
                uz2.j$a r5 = new uz2.j$a
                r5.<init>()
                uz2.j r5 = r5.m240781c()
                r8.f79050d = r4
                java.lang.Object r9 = r9.mo240795a(r1, r5, r8)
                if (r9 != r0) goto L50
                goto La6
            L50:
                aw3.i r9 = (aw3.InterfaceC5604i) r9
                r8.f79050d = r3
                java.lang.Object r9 = aw3.C5608k.m25655F(r9, r8)
                if (r9 != r0) goto L5b
                goto La6
            L5b:
                uz2.d r9 = (uz2.AbstractC76863d) r9
                boolean r1 = r9 instanceof uz2.AbstractC76863d.Success
                r3 = 0
                if (r1 == 0) goto L90
                uz2.d$c r9 = (uz2.AbstractC76863d.Success) r9
                java.lang.Object r1 = r9.mo240752a()
                d00.d$b r1 = (d00.ProductTranslateReviewQuery.Data) r1
                d00.d$c r1 = r1.getTranslateReview()
                if (r1 == 0) goto L90
                java.lang.Object r9 = r9.mo240752a()
                d00.d$b r9 = (d00.ProductTranslateReviewQuery.Data) r9
                d00.d$c r9 = r9.getTranslateReview()
                if (r9 == 0) goto L81
                java.lang.String r1 = r9.getTitle()
                goto L82
            L81:
                r1 = r3
            L82:
                if (r9 == 0) goto L88
                java.lang.String r3 = r9.getText()
            L88:
                en2.m r9 = new en2.m
                java.lang.String r5 = r8.f79052f
                r9.<init>(r5, r3, r1, r4)
                goto L98
            L90:
                en2.m r9 = new en2.m
                java.lang.String r1 = r8.f79052f
                r4 = 0
                r9.<init>(r1, r3, r3, r4)
            L98:
                dn2.z0 r1 = dn2.C22827z0.this
                aw3.d0 r1 = dn2.C22827z0.m66864C3(r1)
                r8.f79050d = r2
                java.lang.Object r8 = r1.emit(r9, r8)
                if (r8 != r0) goto La7
            La6:
                return r0
            La7:
                kotlin.Unit r8 = kotlin.Unit.f159932a
                return r8
            */
            throw new UnsupportedOperationException("Method not decompiled: dn2.C22827z0.f.invokeSuspend(java.lang.Object):java.lang.Object");
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((f) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: ProductReviewsViewModelImpl.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.product.reviewDetails.reviewslist.ProductReviewsViewModelImpl$setup$1", m123675f = "ProductReviewsViewModelImpl.kt", m123676l = {100}, m123677m = "invokeSuspend")
    /* renamed from: dn2.z0$g */
    public static final class g extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f79054d;

        /* compiled from: ProductReviewsViewModelImpl.kt */
        @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
        /* renamed from: dn2.z0$g$a */
        public static final class a<T> implements InterfaceC5606j {

            /* renamed from: d */
            public final /* synthetic */ C22827z0 f79056d;

            public a(C22827z0 c22827z0) {
                this.f79056d = c22827z0;
            }

            @Override // aw3.InterfaceC5606j
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Object emit(String str, Continuation<? super Unit> continuation) {
                C30410b.m90841a(this.f79056d.tracking, str);
                return Unit.f159932a;
            }
        }

        public g(Continuation<? super g> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return C22827z0.this.new g(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object objM68194g = C23268a.m68194g();
            int i14 = this.f79054d;
            if (i14 == 0) {
                ResultKt.m122984b(obj);
                InterfaceC5605i0<String> interfaceC5605i0M75023l = C22827z0.this.mo66861q().m75023l();
                a aVar = new a(C22827z0.this);
                this.f79054d = 1;
                if (interfaceC5605i0M75023l.collect(aVar, this) == objM68194g) {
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
            return ((g) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: ProductReviewsViewModelImpl.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.product.reviewDetails.reviewslist.ProductReviewsViewModelImpl$updateProductIdentifierInput$1", m123675f = "ProductReviewsViewModelImpl.kt", m123676l = {116}, m123677m = "invokeSuspend")
    /* renamed from: dn2.z0$h */
    public static final class h extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f79057d;

        /* renamed from: e */
        public final /* synthetic */ InterfaceC5604i<C43175l0<ProductReviews.Detail>> f79058e;

        /* renamed from: f */
        public final /* synthetic */ C22827z0 f79059f;

        /* compiled from: ProductReviewsViewModelImpl.kt */
        @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
        /* renamed from: dn2.z0$h$a */
        public static final class a<T> implements InterfaceC5606j {

            /* renamed from: d */
            public final /* synthetic */ C22827z0 f79060d;

            public a(C22827z0 c22827z0) {
                this.f79060d = c22827z0;
            }

            @Override // aw3.InterfaceC5606j
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Object emit(C43175l0<ProductReviews.Detail> c43175l0, Continuation<? super Unit> continuation) {
                this.f79060d._reviewsData.setValue(c43175l0);
                return Unit.f159932a;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public h(InterfaceC5604i<C43175l0<ProductReviews.Detail>> interfaceC5604i, C22827z0 c22827z0, Continuation<? super h> continuation) {
            super(2, continuation);
            this.f79058e = interfaceC5604i;
            this.f79059f = c22827z0;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new h(this.f79058e, this.f79059f, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object objM68194g = C23268a.m68194g();
            int i14 = this.f79057d;
            if (i14 == 0) {
                ResultKt.m122984b(obj);
                InterfaceC5604i interfaceC5604iM136081a = C43156c.m136081a(this.f79058e, this.f79059f.ioScope);
                a aVar = new a(this.f79059f);
                this.f79057d = 1;
                if (interfaceC5604iM136081a.collect(aVar, this) == objM68194g) {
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
            return ((h) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    public /* synthetic */ C22827z0(InterfaceC76873n interfaceC76873n, ContextInput contextInput, AbstractC78634e abstractC78634e, AbstractC84087k0 abstractC84087k0, InterfaceC74590v interfaceC74590v, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        this(interfaceC76873n, contextInput, abstractC78634e, (i14 & 8) != 0 ? C84060e1.m264495b() : abstractC84087k0, interfaceC74590v);
    }

    /* renamed from: M3 */
    public static final boolean m66867M3(SelectedValueInput it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return Intrinsics.m123810e(it.getId(), EnumC25286k.f91157g.getId()) || Intrinsics.m123810e(it.getId(), EnumC25286k.f91156f.getId()) || Intrinsics.m123810e(it.getId(), EnumC25286k.f91159i.getId());
    }

    /* renamed from: N3 */
    public static final boolean m66868N3(Function1 function1, Object obj) {
        return ((Boolean) function1.invoke(obj)).booleanValue();
    }

    /* renamed from: O3 */
    public static final boolean m66869O3(SelectedValueInput it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return Intrinsics.m123810e(it.getId(), EnumC25286k.f91158h.getId()) || Intrinsics.m123810e(it.getId(), EnumC25286k.f91159i.getId());
    }

    /* renamed from: P3 */
    public static final boolean m66870P3(Function1 function1, Object obj) {
        return ((Boolean) function1.invoke(obj)).booleanValue();
    }

    /* renamed from: Q3 */
    public static final boolean m66871Q3(SelectedValueInput it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return Intrinsics.m123810e(it.getId(), EnumC25286k.f91157g.getId()) || Intrinsics.m123810e(it.getId(), EnumC25286k.f91156f.getId()) || Intrinsics.m123810e(it.getId(), EnumC25286k.f91158h.getId());
    }

    /* renamed from: R3 */
    public static final boolean m66872R3(Function1 function1, Object obj) {
        return ((Boolean) function1.invoke(obj)).booleanValue();
    }

    /* renamed from: S3 */
    public static final boolean m66873S3(SelectedValueInput it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return Intrinsics.m123810e(it.getId(), EnumC25286k.f91158h.getId());
    }

    /* renamed from: T3 */
    public static final boolean m66874T3(SelectedValueInput it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return Intrinsics.m123810e(it.getId(), EnumC25286k.f91159i.getId());
    }

    @Override // dn2.InterfaceC22809q0
    @NotNull
    /* renamed from: B0 */
    public List<EnumC6753b> mo66849B0() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(EnumC6753b.f35332d);
        arrayList.add(EnumC6753b.f35333e);
        arrayList.add(EnumC6753b.f35337i);
        arrayList.add(EnumC6753b.f35334f);
        arrayList.add(EnumC6753b.f35339k);
        arrayList.add(EnumC6753b.f35335g);
        arrayList.add(EnumC6753b.f35338j);
        arrayList.add(EnumC6753b.f35336h);
        return arrayList;
    }

    @Override // dn2.InterfaceC22809q0
    /* renamed from: C */
    public void mo66850C(String reviewsViewedEventPayload) {
        if (this.sendReviewsViewedEvent) {
            this.sendReviewsViewedEvent = false;
            C30410b.m90845e(this.tracking, reviewsViewedEventPayload);
        }
    }

    @Override // dn2.InterfaceC22809q0
    @NotNull
    /* renamed from: D0 */
    public ProductIdentifierInput mo66851D0(@NotNull ProductIdentifierInput productIdentifierInput) {
        Collection collectionM123527n;
        List<SelectedValueInput> listM146515a;
        AbstractC46506w0<List<RangeValueInput>> abstractC46506w0M150481f;
        AbstractC46506w0<List<DateValueInput>> abstractC46506w0M150480e;
        AbstractC46506w0<List<NumberValueInput>> abstractC46506w0M150479d;
        AbstractC46506w0<List<BooleanValueInput>> abstractC46506w0M150478c;
        AbstractC46506w0<ShoppingSearchCriteriaInput> abstractC46506w0M161537d;
        AbstractC46506w0<PropertySearchCriteriaInput> abstractC46506w0M153959f;
        Intrinsics.checkNotNullParameter(productIdentifierInput, "productIdentifierInput");
        TravelSearchCriteriaInput travelSearchCriteriaInputM146515a = productIdentifierInput.m152396g().m146515a();
        PropertySearchCriteriaInput propertySearchCriteriaInputM161534b = null;
        PropertySearchCriteriaInput propertySearchCriteriaInputM146515a = (travelSearchCriteriaInputM146515a == null || (abstractC46506w0M153959f = travelSearchCriteriaInputM146515a.m153959f()) == null) ? null : abstractC46506w0M153959f.m146515a();
        ShoppingSearchCriteriaInput shoppingSearchCriteriaInputM146515a = (propertySearchCriteriaInputM146515a == null || (abstractC46506w0M161537d = propertySearchCriteriaInputM146515a.m161537d()) == null) ? null : abstractC46506w0M161537d.m146515a();
        if (propertySearchCriteriaInputM146515a != null) {
            AbstractC46506w0.Companion companion = AbstractC46506w0.INSTANCE;
            AbstractC46506w0 abstractC46506w0M146519c = companion.m146519c((shoppingSearchCriteriaInputM146515a == null || (abstractC46506w0M150478c = shoppingSearchCriteriaInputM146515a.m150478c()) == null) ? null : abstractC46506w0M150478c.m146515a());
            AbstractC46506w0 abstractC46506w0M146519c2 = companion.m146519c((shoppingSearchCriteriaInputM146515a == null || (abstractC46506w0M150479d = shoppingSearchCriteriaInputM146515a.m150479d()) == null) ? null : abstractC46506w0M150479d.m146515a());
            AbstractC46506w0 abstractC46506w0M146519c3 = companion.m146519c((shoppingSearchCriteriaInputM146515a == null || (abstractC46506w0M150480e = shoppingSearchCriteriaInputM146515a.m150480e()) == null) ? null : abstractC46506w0M150480e.m146515a());
            AbstractC46506w0 abstractC46506w0M146519c4 = companion.m146519c((shoppingSearchCriteriaInputM146515a == null || (abstractC46506w0M150481f = shoppingSearchCriteriaInputM146515a.m150481f()) == null) ? null : abstractC46506w0M150481f.m146515a());
            AbstractC46506w0<List<SelectedValueInput>> abstractC46506w0M150482g = shoppingSearchCriteriaInputM146515a != null ? shoppingSearchCriteriaInputM146515a.m150482g() : null;
            if (abstractC46506w0M150482g == null || (listM146515a = abstractC46506w0M150482g.m146515a()) == null) {
                collectionM123527n = C41063f.m123527n();
            } else {
                collectionM123527n = new ArrayList();
                for (Object obj : listM146515a) {
                    if (!Intrinsics.m123810e(((SelectedValueInput) obj).getId(), EnumC25286k.f91157g.getId())) {
                        collectionM123527n.add(obj);
                    }
                }
            }
            propertySearchCriteriaInputM161534b = PropertySearchCriteriaInput.m161534b(propertySearchCriteriaInputM146515a, null, companion.m146519c(new ShoppingSearchCriteriaInput(abstractC46506w0M146519c, abstractC46506w0M146519c2, abstractC46506w0M146519c3, abstractC46506w0M146519c4, companion.m146519c(collectionM123527n))), 1, null);
        }
        AbstractC46506w0.Companion companion2 = AbstractC46506w0.INSTANCE;
        return ProductIdentifierInput.m152390b(productIdentifierInput, null, null, null, null, companion2.m146518b(new TravelSearchCriteriaInput(null, null, null, companion2.m146518b(propertySearchCriteriaInputM161534b), 7, null)), null, 47, null);
    }

    /* renamed from: F3 */
    public final <T> void m66887F3(List<T> list, T t14, Function1<? super T, Boolean> function1) {
        Iterator<T> it = list.iterator();
        boolean z14 = false;
        while (it.hasNext()) {
            if (function1.invoke(it.next()).booleanValue()) {
                z14 = true;
            }
        }
        if (z14) {
            return;
        }
        list.add(t14);
    }

    @Override // dn2.InterfaceC22809q0
    @NotNull
    /* renamed from: G0 */
    public InterfaceC5625s0<ProductReviewsOverlayState> mo66852G0() {
        return this.productReviewsOverlayState;
    }

    /* renamed from: G3 */
    public final void m66888G3(ProductIdentifierInput productIdentifierInput) {
        C84086k.m264625d(this.ioScope, null, null, new b(productIdentifierInput, null), 3, null);
    }

    /* renamed from: H3 */
    public final void m66889H3(ProductIdentifierInput productIdentifierInput) {
        C84086k.m264625d(this.ioScope, null, null, new c(productIdentifierInput, null), 3, null);
    }

    /* renamed from: I3 */
    public final void m66890I3(ProductIdentifierInput productIdentifierInput) {
        C84086k.m264625d(this.ioScope, null, null, new d(productIdentifierInput, null), 3, null);
    }

    @Override // dn2.InterfaceC22809q0
    /* renamed from: J0 */
    public void mo66853J0(@NotNull String reviewId, @NotNull String productId, @NotNull AbstractC46506w0<String> targetLocale, String analyticsPayload) {
        Intrinsics.checkNotNullParameter(reviewId, "reviewId");
        Intrinsics.checkNotNullParameter(productId, "productId");
        Intrinsics.checkNotNullParameter(targetLocale, "targetLocale");
        C84086k.m264625d(this.ioScope, null, null, new e(analyticsPayload, null), 3, null);
        C84086k.m264625d(this.ioScope, null, null, new f(reviewId, targetLocale, null), 3, null);
    }

    /* renamed from: J3 */
    public final void m66891J3(@NotNull AbstractC25284i action) {
        SortAndFilterFragment.SortAndFilter sortAndFilterM77686b;
        SortAndFilterFragment.SortAndFilter sortAndFilterM77686b2;
        Intrinsics.checkNotNullParameter(action, "action");
        ProductReviewsOverlayState value = this._productReviewsOverlayState.getValue();
        boolean z14 = action instanceof AbstractC25284i.SEARCH;
        ReviewFilterData reviewFilterDataM75040b = null;
        SortAndFilterFragment.SortAndFilter sortAndFilterM77686b3 = null;
        ReviewFilterData reviewFilterDataM75040b2 = null;
        SortAndFilterFragment.SortAndFilter sortAndFilterM77686b4 = null;
        ReviewFilterData reviewFilterDataM75040b3 = null;
        if (z14) {
            InterfaceC5597e0<ProductReviewsOverlayState> interfaceC5597e0 = this._productReviewsOverlayState;
            ReviewFilterData reviewFilterData = value.getReviewFilterData();
            if (reviewFilterData != null) {
                String searchTerm = z14 ? ((AbstractC25284i.SEARCH) action).getSearchTerm() : "";
                ReviewFilterData reviewFilterData2 = this.reviewsFilterData;
                SortAndFilterFragment.SortAndFilter sortSections = reviewFilterData2 != null ? reviewFilterData2.getSortSections() : null;
                ReviewFilterData reviewFilterData3 = this.reviewsFilterData;
                reviewFilterDataM75040b = ReviewFilterData.m75040b(reviewFilterData, reviewFilterData3 != null ? reviewFilterData3.getTravelerType() : null, sortSections, null, searchTerm, null, 20, null);
            }
            interfaceC5597e0.setValue(ProductReviewsOverlayState.m75029b(value, null, reviewFilterDataM75040b, null, 5, null));
            return;
        }
        if (action instanceof AbstractC25284i.SORT) {
            InterfaceC5597e0<ProductReviewsOverlayState> interfaceC5597e02 = this._productReviewsOverlayState;
            ReviewFilterData reviewFilterData4 = value.getReviewFilterData();
            if (reviewFilterData4 != null) {
                SortAndFilterFragment.SortAndFilter popularMentionsData = value.getReviewFilterData().getPopularMentionsData();
                SortAndFilterFragment.SortAndFilter sortSections2 = value.getReviewFilterData().getSortSections();
                if (sortSections2 != null) {
                    List<SortAndFilterFragment.Option> listM77693h = value.getReviewFilterData().getSortSections().m77693h();
                    ArrayList arrayList = new ArrayList(C41064g.m123540y(listM77693h, 10));
                    for (SortAndFilterFragment.Option option : listM77693h) {
                        arrayList.add(SortAndFilterFragment.Option.m77678b(option, null, Intrinsics.m123810e(option.getOptionValue(), ((AbstractC25284i.SORT) action).getSortBy()), null, null, null, null, 61, null));
                    }
                    sortAndFilterM77686b2 = SortAndFilterFragment.SortAndFilter.m77686b(sortSections2, null, null, null, null, null, null, null, arrayList, null, 383, null);
                } else {
                    sortAndFilterM77686b2 = null;
                }
                SortAndFilterFragment.SortAndFilter travelerType = value.getReviewFilterData().getTravelerType();
                if (travelerType != null) {
                    List<SortAndFilterFragment.Option> listM77693h2 = value.getReviewFilterData().getTravelerType().m77693h();
                    ArrayList arrayList2 = new ArrayList(C41064g.m123540y(listM77693h2, 10));
                    Iterator<T> it = listM77693h2.iterator();
                    while (it.hasNext()) {
                        arrayList2.add(SortAndFilterFragment.Option.m77678b((SortAndFilterFragment.Option) it.next(), null, false, null, null, null, null, 63, null));
                    }
                    sortAndFilterM77686b3 = SortAndFilterFragment.SortAndFilter.m77686b(travelerType, null, null, null, null, null, null, null, arrayList2, null, 383, null);
                }
                reviewFilterDataM75040b2 = ReviewFilterData.m75040b(reviewFilterData4, sortAndFilterM77686b3, sortAndFilterM77686b2, null, "", popularMentionsData, 4, null);
            }
            interfaceC5597e02.setValue(ProductReviewsOverlayState.m75029b(value, null, reviewFilterDataM75040b2, null, 5, null));
            return;
        }
        if (!(action instanceof AbstractC25284i.TRAVELER_TYPE)) {
            throw new NoWhenBranchMatchedException();
        }
        InterfaceC5597e0<ProductReviewsOverlayState> interfaceC5597e03 = this._productReviewsOverlayState;
        ReviewFilterData reviewFilterData5 = value.getReviewFilterData();
        if (reviewFilterData5 != null) {
            SortAndFilterFragment.SortAndFilter popularMentionsData2 = value.getReviewFilterData().getPopularMentionsData();
            SortAndFilterFragment.SortAndFilter sortSections3 = value.getReviewFilterData().getSortSections();
            if (sortSections3 != null) {
                List<SortAndFilterFragment.Option> listM77693h3 = value.getReviewFilterData().getSortSections().m77693h();
                ArrayList arrayList3 = new ArrayList(C41064g.m123540y(listM77693h3, 10));
                Iterator<T> it4 = listM77693h3.iterator();
                while (it4.hasNext()) {
                    arrayList3.add(SortAndFilterFragment.Option.m77678b((SortAndFilterFragment.Option) it4.next(), null, false, null, null, null, null, 63, null));
                }
                sortAndFilterM77686b = SortAndFilterFragment.SortAndFilter.m77686b(sortSections3, null, null, null, null, null, null, null, arrayList3, null, 383, null);
            } else {
                sortAndFilterM77686b = null;
            }
            SortAndFilterFragment.SortAndFilter travelerType2 = value.getReviewFilterData().getTravelerType();
            if (travelerType2 != null) {
                List<SortAndFilterFragment.Option> listM77693h4 = value.getReviewFilterData().getTravelerType().m77693h();
                ArrayList arrayList4 = new ArrayList(C41064g.m123540y(listM77693h4, 10));
                for (SortAndFilterFragment.Option option2 : listM77693h4) {
                    arrayList4.add(SortAndFilterFragment.Option.m77678b(option2, null, Intrinsics.m123810e(option2.getOptionValue(), ((AbstractC25284i.TRAVELER_TYPE) action).getTravelerType()), null, null, null, null, 61, null));
                }
                sortAndFilterM77686b4 = SortAndFilterFragment.SortAndFilter.m77686b(travelerType2, null, null, null, null, null, null, null, arrayList4, null, 383, null);
            }
            reviewFilterDataM75040b3 = ReviewFilterData.m75040b(reviewFilterData5, sortAndFilterM77686b4, sortAndFilterM77686b, null, "", popularMentionsData2, 4, null);
        }
        interfaceC5597e03.setValue(ProductReviewsOverlayState.m75029b(value, null, reviewFilterDataM75040b3, null, 5, null));
    }

    /* renamed from: K3 */
    public void m66892K3(@NotNull C25282g c25282g) {
        Intrinsics.checkNotNullParameter(c25282g, "<set-?>");
        this.productReviewsListUseCase = c25282g;
    }

    /* renamed from: L3 */
    public final void m66893L3(String analyticsPayload) {
        this.tracking.track(TranslateReviewSelected.INSTANCE.m260455a(new Event(null, null, null, null, 15, null), new Experience("Product Details")).m260454a(), analyticsPayload);
    }

    /* JADX WARN: Removed duplicated region for block: B:58:0x00f2  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x0105  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x0130  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x0149 A[LOOP:1: B:73:0x0143->B:75:0x0149, LOOP_END] */
    @Override // dn2.InterfaceC22809q0
    /* renamed from: M */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void mo66854M(@org.jetbrains.annotations.NotNull en2.AbstractC25284i r18) {
        /*
            Method dump skipped, instructions count: 459
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: dn2.C22827z0.mo66854M(en2.i):void");
    }

    @Override // dn2.InterfaceC22809q0
    /* renamed from: O2 */
    public void mo66855O2(int index, @NotNull String reviewId, String reviewPresentedEventPayload, String reviewsViewedEventPayload) {
        Intrinsics.checkNotNullParameter(reviewId, "reviewId");
        if (index == 0) {
            mo66850C(reviewsViewedEventPayload);
        }
        if (this.reviewPresentedList.contains(reviewId)) {
            return;
        }
        this.reviewPresentedList.add(reviewId);
        C30410b.m90843c(this.tracking, reviewPresentedEventPayload);
    }

    @Override // dn2.InterfaceC22809q0
    /* renamed from: P */
    public void mo66856P(@NotNull ProductIdentifierInput productIdentifierInput) {
        Intrinsics.checkNotNullParameter(productIdentifierInput, "productIdentifierInput");
        mo66861q().m75026o(productIdentifierInput);
        C84086k.m264625d(this.ioScope, null, null, new h(mo66861q().m75019e(), this, null), 3, null);
    }

    @Override // dn2.InterfaceC22809q0
    @NotNull
    /* renamed from: Q1 */
    public InterfaceC5605i0<TranslatedReview> mo66857Q1() {
        return this.translations;
    }

    @Override // dn2.InterfaceC22809q0
    @NotNull
    /* renamed from: U1 */
    public InterfaceC5625s0<C43175l0<ProductReviews.Detail>> mo66858U1() {
        return this.reviewsData;
    }

    @Override // dn2.InterfaceC22809q0
    /* renamed from: V1 */
    public void mo66859V1(@NotNull ProductIdentifierInput productIdentifierInput) {
        Intrinsics.checkNotNullParameter(productIdentifierInput, "productIdentifierInput");
        m66888G3(productIdentifierInput);
        m66890I3(productIdentifierInput);
        m66889H3(productIdentifierInput);
    }

    @Override // dn2.InterfaceC22809q0
    /* renamed from: a0 */
    public void mo66860a0() {
        if (!C84107p0.m264720g(this.ioScope)) {
            this.ioScope = C84107p0.m264714a(this.ioDispatcher);
        }
        m66892K3(new C25282g(this.contextInput, this.batching, this.sharedUIRepo));
        C84086k.m264625d(this.ioScope, null, null, new g(null), 3, null);
    }

    @Override // dn2.InterfaceC22809q0
    public void dispose() {
        if (C84107p0.m264720g(this.ioScope)) {
            C84107p0.m264717d(this.ioScope, null, 1, null);
        }
        this._reviewsData.setValue(C43175l0.INSTANCE.m136251a());
        this._productReviewsOverlayState.setValue(new ProductReviewsOverlayState(null, null, null, 7, null));
        this.reviewsFilterData = null;
        this.reviewPresentedList.clear();
        this.sendReviewsViewedEvent = true;
    }

    @Override // androidx.view.AbstractC4086d1
    public void onCleared() {
        dispose();
        super.onCleared();
    }

    @Override // dn2.InterfaceC22809q0
    @NotNull
    /* renamed from: q */
    public C25282g mo66861q() {
        C25282g c25282g = this.productReviewsListUseCase;
        if (c25282g != null) {
            return c25282g;
        }
        Intrinsics.m123828w("productReviewsListUseCase");
        return null;
    }

    public C22827z0(@NotNull InterfaceC76873n sharedUIRepo, @NotNull ContextInput contextInput, @NotNull AbstractC78634e batching, @NotNull AbstractC84087k0 ioDispatcher, @NotNull InterfaceC74590v tracking) {
        Intrinsics.checkNotNullParameter(sharedUIRepo, "sharedUIRepo");
        Intrinsics.checkNotNullParameter(contextInput, "contextInput");
        Intrinsics.checkNotNullParameter(batching, "batching");
        Intrinsics.checkNotNullParameter(ioDispatcher, "ioDispatcher");
        Intrinsics.checkNotNullParameter(tracking, "tracking");
        this.sharedUIRepo = sharedUIRepo;
        this.contextInput = contextInput;
        this.batching = batching;
        this.ioDispatcher = ioDispatcher;
        this.tracking = tracking;
        this.ioScope = C84107p0.m264714a(ioDispatcher);
        InterfaceC5595d0<TranslatedReview> interfaceC5595d0M25715b = C5609k0.m25715b(5, 0, null, 6, null);
        this._translations = interfaceC5595d0M25715b;
        this.translations = C5608k.m25676a(interfaceC5595d0M25715b);
        InterfaceC5597e0<C43175l0<ProductReviews.Detail>> interfaceC5597e0M25784a = C5629u0.m25784a(C43175l0.INSTANCE.m136251a());
        this._reviewsData = interfaceC5597e0M25784a;
        this.reviewsData = C5608k.m25678b(interfaceC5597e0M25784a);
        InterfaceC5597e0<ProductReviewsOverlayState> interfaceC5597e0M25784a2 = C5629u0.m25784a(new ProductReviewsOverlayState(null, null, null, 7, null));
        this._productReviewsOverlayState = interfaceC5597e0M25784a2;
        this.productReviewsOverlayState = C5608k.m25678b(interfaceC5597e0M25784a2);
        this.reviewPresentedList = new LinkedHashSet();
        this.sendReviewsViewedEvent = true;
    }
}
