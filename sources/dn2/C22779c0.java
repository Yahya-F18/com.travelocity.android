package dn2;

import android.content.res.Resources;
import androidx.compose.foundation.FocusableKt;
import androidx.compose.foundation.layout.C1998d1;
import androidx.compose.foundation.layout.C2043r1;
import androidx.compose.foundation.layout.C2049t1;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.focus.C3143y;
import androidx.compose.p019ui.focus.C3144z;
import androidx.compose.p019ui.layout.C3343t0;
import androidx.compose.p019ui.layout.InterfaceC3348w;
import androidx.compose.p019ui.platform.C3519q2;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import aw3.InterfaceC5604i;
import aw3.InterfaceC5606j;
import com.expedia.flights.fdo.presentation.FlightDetailSideSheetViewModelImpl;
import com.expediagroup.egds.components.core.composables.C18400a1;
import com.expediagroup.egds.components.core.composables.C18465v0;
import com.expediagroup.egds.components.core.composables.EGDSTypographyAttributes;
import com.expediagroup.egds.tokens.C18518c;
import com.expediagroup.p150ui.platform.mojo.protocol.model.ImageElement;
import com.expediagroup.p150ui.platform.mojo.protocol.model.LocalStatePropertyMutation;
import com.expediagroup.p150ui.platform.mojo.protocol.model.TextNodeElement;
import du3.C23268a;
import en2.TranslatedReview;
import f00.ContentDirectFeedbackInfoFragment;
import f00.ProductRatingSupportingMessagesFragment;
import f00.ProductReviewFragment;
import f00.ReviewSummaryFragment;
import f00.TranslationInfoFragment;
import gn2.C30410b;
import java.util.Iterator;
import java.util.List;
import kotlin.C53498u;
import kotlin.C53512x1;
import kotlin.C53513x2;
import kotlin.C90423g0;
import kotlin.InterfaceC53449i1;
import kotlin.InterfaceC53450i2;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import ma.AbstractC46506w0;
import md0.ContextInput;
import md3.AbstractC52073a;
import md3.AbstractC52077e;
import org.jetbrains.annotations.NotNull;
import p723x0.C81225c;
import tz2.InterfaceC74590v;
import xv3.C84086k;
import xv3.C84143y0;
import xv3.InterfaceC84103o0;

/* compiled from: ProductReviewListItem.kt */
@Metadata(m122959d1 = {"\u0000j\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\t\u001aj\u0010\u0012\u001a\u00020\r2\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u00062!\u0010\u000e\u001a\u001d\u0012\u0013\u0012\u00110\t¢\u0006\f\b\n\u0012\b\b\u000b\u0012\u0004\b\b(\f\u0012\u0004\u0012\u00020\r0\b2\b\b\u0002\u0010\u0010\u001a\u00020\u000f2\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u0000H\u0007¢\u0006\u0004\b\u0012\u0010\u0013\u001a+\u0010\u0017\u001a\u00020\r2\u0006\u0010\u0015\u001a\u00020\u00142\u0012\u0010\u0016\u001a\u000e\u0012\u0004\u0012\u00020\u0014\u0012\u0004\u0012\u00020\r0\bH\u0000¢\u0006\u0004\b\u0017\u0010\u0018\u001a!\u0010\u001b\u001a\u00020\r2\u0006\u0010\u0001\u001a\u00020\u00002\b\b\u0002\u0010\u001a\u001a\u00020\u0019H\u0003¢\u0006\u0004\b\u001b\u0010\u001c\u001a\u0094\u0001\u0010\"\u001a\u00020\r2\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0015\u001a\u00020\u00142\b\b\u0002\u0010\u0010\u001a\u00020\u000f2\n\b\u0002\u0010\u001e\u001a\u0004\u0018\u00010\u001d2\u0014\b\u0002\u0010\u001f\u001a\u000e\u0012\u0004\u0012\u00020\u0019\u0012\u0004\u0012\u00020\r0\b2#\b\u0002\u0010\u000e\u001a\u001d\u0012\u0013\u0012\u00110\t¢\u0006\f\b\n\u0012\b\b\u000b\u0012\u0004\b\b(\f\u0012\u0004\u0012\u00020\r0\b2\u000e\b\u0002\u0010!\u001a\b\u0012\u0004\u0012\u00020\r0 2\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u0000H\u0001¢\u0006\u0004\b\"\u0010#\u001a7\u0010&\u001a\u00020\r2\b\u0010%\u001a\u0004\u0018\u00010$2\u0012\u0010\u001f\u001a\u000e\u0012\u0004\u0012\u00020\u0019\u0012\u0004\u0012\u00020\r0\b2\b\b\u0002\u0010\u0010\u001a\u00020\u000fH\u0003¢\u0006\u0004\b&\u0010'\u001a\u0019\u0010)\u001a\u00020\r2\b\u0010(\u001a\u0004\u0018\u00010\u0002H\u0003¢\u0006\u0004\b)\u0010*\u001a+\u0010-\u001a\u00020\r2\b\u0010+\u001a\u0004\u0018\u00010\u00022\b\u0010(\u001a\u0004\u0018\u00010\u00022\u0006\u0010,\u001a\u00020\u0019H\u0001¢\u0006\u0004\b-\u0010.\u001a\u0019\u0010/\u001a\u00020\r2\b\u0010(\u001a\u0004\u0018\u00010\u0002H\u0003¢\u0006\u0004\b/\u0010*\u001a%\u00104\u001a\u00020\r2\f\u00102\u001a\b\u0012\u0004\u0012\u000201002\u0006\u00103\u001a\u00020\u0019H\u0003¢\u0006\u0004\b4\u00105\u001a\u0019\u00107\u001a\u00020\r2\b\u00106\u001a\u0004\u0018\u00010\u0002H\u0003¢\u0006\u0004\b7\u0010*\u001a!\u00108\u001a\u00020\r2\b\u0010(\u001a\u0004\u0018\u00010\u00022\u0006\u00103\u001a\u00020\u0019H\u0003¢\u0006\u0004\b8\u00109¨\u0006:"}, m122960d2 = {"", LocalStatePropertyMutation.JSON_PROPERTY_INDEX, "", "productId", "Ldn2/q0;", "productReviewsViewModel", "Lf00/u;", "item", "Lkotlin/Function1;", "Ldn2/c1;", "Lkotlin/ParameterName;", "name", "interaction", "", "reviewInteraction", "Landroidx/compose/ui/Modifier;", "modifier", FlightDetailSideSheetViewModelImpl.FLIGHT_DETAIL_SELECTED_INDEX, "X", "(ILjava/lang/String;Ldn2/q0;Lf00/u;Lkotlin/jvm/functions/Function1;Landroidx/compose/ui/Modifier;Ljava/lang/Integer;Landroidx/compose/runtime/a;II)V", "Ldn2/d1;", "translationStatus", "setTranslationStatus", "m0", "(Ldn2/d1;Lkotlin/jvm/functions/Function1;)V", "", "isNativePLVC", "k0", "(IZLandroidx/compose/runtime/a;II)V", "Len2/m;", "translatedReview", "setReviewHiddenStatus", "Lkotlin/Function0;", "translateInteraction", "e0", "(ILf00/u;Ldn2/d1;Landroidx/compose/ui/Modifier;Len2/m;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;Ljava/lang/Integer;Landroidx/compose/runtime/a;II)V", "Lf00/a;", "cdfInfo", "G", "(Lf00/a;Lkotlin/jvm/functions/Function1;Landroidx/compose/ui/Modifier;Landroidx/compose/runtime/a;II)V", TextNodeElement.JSON_PROPERTY_TEXT, "D", "(Ljava/lang/String;Landroidx/compose/runtime/a;I)V", ImageElement.JSON_PROPERTY_ACCESSIBILITY_LABEL, "bringFocusForAccessibility", "K", "(Ljava/lang/String;Ljava/lang/String;ZLandroidx/compose/runtime/a;I)V", "B", "", "Lf00/i1$b;", "supportingMessages", "isNativePLVCEnabled", "S", "(Ljava/util/List;ZLandroidx/compose/runtime/a;I)V", "title", "U", "P", "(Ljava/lang/String;ZLandroidx/compose/runtime/a;I)V", "product_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: dn2.c0 */
/* loaded from: classes2.dex */
public final class C22779c0 {

    /* compiled from: ProductReviewListItem.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.product.reviewDetails.reviewslist.ProductReviewListItemKt$ProductReviewItemReviewScore$2$1$1", m123675f = "ProductReviewListItem.kt", m123676l = {296}, m123677m = "invokeSuspend")
    /* renamed from: dn2.c0$a */
    public static final class a extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f78835d;

        /* renamed from: e */
        public final /* synthetic */ InterfaceC53449i1<Boolean> f78836e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(InterfaceC53449i1<Boolean> interfaceC53449i1, Continuation<? super a> continuation) {
            super(2, continuation);
            this.f78836e = interfaceC53449i1;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new a(this.f78836e, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object objM68194g = C23268a.m68194g();
            int i14 = this.f78835d;
            if (i14 == 0) {
                ResultKt.m122984b(obj);
                if (this.f78836e.getValue() == null) {
                    this.f78835d = 1;
                    if (C84143y0.m264760b(1000L, this) == objM68194g) {
                        return objM68194g;
                    }
                }
                return Unit.f159932a;
            }
            if (i14 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m122984b(obj);
            this.f78836e.setValue(Boxing.m123669a(true));
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((a) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: ProductReviewListItem.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.product.reviewDetails.reviewslist.ProductReviewListItemKt$ProductReviewListItem$6$1", m123675f = "ProductReviewListItem.kt", m123676l = {90}, m123677m = "invokeSuspend")
    @SourceDebugExtension
    /* renamed from: dn2.c0$b */
    public static final class b extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f78837d;

        /* renamed from: e */
        public final /* synthetic */ InterfaceC22809q0 f78838e;

        /* renamed from: f */
        public final /* synthetic */ String f78839f;

        /* renamed from: g */
        public final /* synthetic */ String f78840g;

        /* renamed from: h */
        public final /* synthetic */ ContextInput f78841h;

        /* renamed from: i */
        public final /* synthetic */ ProductReviewFragment f78842i;

        /* renamed from: j */
        public final /* synthetic */ Function1<EnumC22783d1, Unit> f78843j;

        /* renamed from: k */
        public final /* synthetic */ Function1<TranslatedReview, Unit> f78844k;

        /* compiled from: ProductReviewListItem.kt */
        @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
        /* renamed from: dn2.c0$b$a */
        public static final class a<T> implements InterfaceC5606j {

            /* renamed from: d */
            public final /* synthetic */ Function1<EnumC22783d1, Unit> f78845d;

            /* renamed from: e */
            public final /* synthetic */ Function1<TranslatedReview, Unit> f78846e;

            /* JADX WARN: Multi-variable type inference failed */
            public a(Function1<? super EnumC22783d1, Unit> function1, Function1<? super TranslatedReview, Unit> function12) {
                this.f78845d = function1;
                this.f78846e = function12;
            }

            @Override // aw3.InterfaceC5606j
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Object emit(TranslatedReview translatedReview, Continuation<? super Unit> continuation) {
                if (translatedReview.getIsSuccess()) {
                    this.f78845d.invoke(EnumC22783d1.f78863f);
                    this.f78846e.invoke(translatedReview);
                } else {
                    this.f78845d.invoke(EnumC22783d1.f78865h);
                }
                return Unit.f159932a;
            }
        }

        /* compiled from: SafeCollector.common.kt */
        @Metadata(m122959d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00028\u00000\u0001J\u001e\u0010\u0005\u001a\u00020\u00042\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00000\u0002H\u0096@¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, m122960d2 = {"kotlinx/coroutines/flow/internal/SafeCollector_commonKt$unsafeFlow$1", "Law3/i;", "Law3/j;", "collector", "", "collect", "(Law3/j;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "kotlinx-coroutines-core"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
        @SourceDebugExtension
        /* renamed from: dn2.c0$b$b, reason: collision with other inner class name */
        public static final class C89636b implements InterfaceC5604i<TranslatedReview> {

            /* renamed from: d */
            public final /* synthetic */ InterfaceC5604i f78847d;

            /* renamed from: e */
            public final /* synthetic */ String f78848e;

            /* compiled from: Emitters.kt */
            @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
            @SourceDebugExtension
            /* renamed from: dn2.c0$b$b$a */
            public static final class a<T> implements InterfaceC5606j {

                /* renamed from: d */
                public final /* synthetic */ InterfaceC5606j f78849d;

                /* renamed from: e */
                public final /* synthetic */ String f78850e;

                @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
                @DebugMetadata(m123674c = "com.eg.shareduicomponents.product.reviewDetails.reviewslist.ProductReviewListItemKt$ProductReviewListItem$6$1$invokeSuspend$$inlined$filter$1$2", m123675f = "ProductReviewListItem.kt", m123676l = {50}, m123677m = "emit")
                /* renamed from: dn2.c0$b$b$a$a, reason: collision with other inner class name */
                public static final class C89637a extends ContinuationImpl {

                    /* renamed from: d */
                    public /* synthetic */ Object f78851d;

                    /* renamed from: e */
                    public int f78852e;

                    public C89637a(Continuation continuation) {
                        super(continuation);
                    }

                    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final Object invokeSuspend(Object obj) {
                        this.f78851d = obj;
                        this.f78852e |= Integer.MIN_VALUE;
                        return a.this.emit(null, this);
                    }
                }

                public a(InterfaceC5606j interfaceC5606j, String str) {
                    this.f78849d = interfaceC5606j;
                    this.f78850e = str;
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
                        boolean r0 = r6 instanceof dn2.C22779c0.b.C89636b.a.C89637a
                        if (r0 == 0) goto L13
                        r0 = r6
                        dn2.c0$b$b$a$a r0 = (dn2.C22779c0.b.C89636b.a.C89637a) r0
                        int r1 = r0.f78852e
                        r2 = -2147483648(0xffffffff80000000, float:-0.0)
                        r3 = r1 & r2
                        if (r3 == 0) goto L13
                        int r1 = r1 - r2
                        r0.f78852e = r1
                        goto L18
                    L13:
                        dn2.c0$b$b$a$a r0 = new dn2.c0$b$b$a$a
                        r0.<init>(r6)
                    L18:
                        java.lang.Object r6 = r0.f78851d
                        java.lang.Object r1 = du3.C23268a.m68194g()
                        int r2 = r0.f78852e
                        r3 = 1
                        if (r2 == 0) goto L31
                        if (r2 != r3) goto L29
                        kotlin.ResultKt.m122984b(r6)
                        goto L4e
                    L29:
                        java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
                        java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
                        r4.<init>(r5)
                        throw r4
                    L31:
                        kotlin.ResultKt.m122984b(r6)
                        aw3.j r6 = r4.f78849d
                        r2 = r5
                        en2.m r2 = (en2.TranslatedReview) r2
                        java.lang.String r2 = r2.getReviewId()
                        java.lang.String r4 = r4.f78850e
                        boolean r4 = kotlin.jvm.internal.Intrinsics.m123810e(r2, r4)
                        if (r4 == 0) goto L4e
                        r0.f78852e = r3
                        java.lang.Object r4 = r6.emit(r5, r0)
                        if (r4 != r1) goto L4e
                        return r1
                    L4e:
                        kotlin.Unit r4 = kotlin.Unit.f159932a
                        return r4
                    */
                    throw new UnsupportedOperationException("Method not decompiled: dn2.C22779c0.b.C89636b.a.emit(java.lang.Object, kotlin.coroutines.Continuation):java.lang.Object");
                }
            }

            public C89636b(InterfaceC5604i interfaceC5604i, String str) {
                this.f78847d = interfaceC5604i;
                this.f78848e = str;
            }

            @Override // aw3.InterfaceC5604i
            public Object collect(InterfaceC5606j<? super TranslatedReview> interfaceC5606j, Continuation continuation) {
                Object objCollect = this.f78847d.collect(new a(interfaceC5606j, this.f78848e), continuation);
                return objCollect == C23268a.m68194g() ? objCollect : Unit.f159932a;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public b(InterfaceC22809q0 interfaceC22809q0, String str, String str2, ContextInput contextInput, ProductReviewFragment productReviewFragment, Function1<? super EnumC22783d1, Unit> function1, Function1<? super TranslatedReview, Unit> function12, Continuation<? super b> continuation) {
            super(2, continuation);
            this.f78838e = interfaceC22809q0;
            this.f78839f = str;
            this.f78840g = str2;
            this.f78841h = contextInput;
            this.f78842i = productReviewFragment;
            this.f78843j = function1;
            this.f78844k = function12;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new b(this.f78838e, this.f78839f, this.f78840g, this.f78841h, this.f78842i, this.f78843j, this.f78844k, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            TranslationInfoFragment translationInfoFragment;
            Object objM68194g = C23268a.m68194g();
            int i14 = this.f78837d;
            if (i14 == 0) {
                ResultKt.m122984b(obj);
                InterfaceC22809q0 interfaceC22809q0 = this.f78838e;
                String str = this.f78839f;
                String str2 = this.f78840g;
                AbstractC46506w0<String> abstractC46506w0M146519c = AbstractC46506w0.INSTANCE.m146519c(this.f78841h.getLocale());
                ProductReviewFragment.TranslationInfo translationInfo = this.f78842i.getTranslationInfo();
                interfaceC22809q0.mo66853J0(str, str2, abstractC46506w0M146519c, (translationInfo == null || (translationInfoFragment = translationInfo.getTranslationInfoFragment()) == null) ? null : translationInfoFragment.getClickStreamAnalytics());
                C89636b c89636b = new C89636b(this.f78838e.mo66857Q1(), this.f78839f);
                a aVar = new a(this.f78843j, this.f78844k);
                this.f78837d = 1;
                if (c89636b.collect(aVar, this) == objM68194g) {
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
            return ((b) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: ProductReviewListItem.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: dn2.c0$c */
    public /* synthetic */ class c {

        /* renamed from: a */
        public static final /* synthetic */ int[] f78854a;

        static {
            int[] iArr = new int[EnumC22783d1.values().length];
            try {
                iArr[EnumC22783d1.f78861d.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[EnumC22783d1.f78865h.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[EnumC22783d1.f78863f.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[EnumC22783d1.f78864g.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            f78854a = iArr;
        }
    }

    /* renamed from: B */
    public static final void m66745B(final String str, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-1586241934);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12268t(str) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i15 & 3) == 2 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1586241934, i15, -1, "com.eg.shareduicomponents.product.reviewDetails.reviewslist.ProductReviewItemAuthor (ProductReviewListItem.kt:323)");
            }
            String str2 = (str == null || StringsKt.m130339n0(str)) ? null : str;
            if (str2 != null) {
                C18400a1.m45685a(C3519q2.m15206a(Modifier.INSTANCE, "REVIEW_AUTHOR"), new EGDSTypographyAttributes(str2, null, true, null, null, 0, 58, null), AbstractC52077e.i.f208233b, interfaceC3048aMo12172C, (AbstractC52077e.i.f208242k << 6) | (EGDSTypographyAttributes.f58720g << 3) | 6, 0);
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: dn2.n
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C22779c0.m66746C(str, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: C */
    public static final Unit m66746C(String str, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m66745B(str, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: D */
    public static final void m66747D(final String str, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(1621407874);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12268t(str) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i15 & 3) == 2 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(1621407874, i15, -1, "com.eg.shareduicomponents.product.reviewDetails.reviewslist.ProductReviewItemDisclaimer (ProductReviewListItem.kt:259)");
            }
            if (str == null || StringsKt.m130339n0(str)) {
                if (C3049b.m12463J()) {
                    C3049b.m12471R();
                }
                InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
                if (interfaceC53450i2Mo12181F != null) {
                    interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: dn2.o
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            return C22779c0.m66748E(str, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                        }
                    });
                    return;
                }
                return;
            }
            C18465v0.m46468a(str, new AbstractC52073a.b(null, null, 0, null, 15, null), C1998d1.m7350m(C3519q2.m15206a(Modifier.INSTANCE, "DISCLAIMER"), 0.0f, C18518c.f60317a.m48112A5(interfaceC3048aMo12172C, C18518c.f60318b), 1, null), 0, 0, null, interfaceC3048aMo12172C, (i15 & 14) | (AbstractC52073a.b.f208126f << 3), 56);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F2 = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F2 != null) {
            interfaceC53450i2Mo12181F2.mo12535a(new Function2() { // from class: dn2.p
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C22779c0.m66749F(str, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: E */
    public static final Unit m66748E(String str, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m66747D(str, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: F */
    public static final Unit m66749F(String str, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m66747D(str, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* JADX WARN: Removed duplicated region for block: B:40:0x006b  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x006d  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x0070  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x0077  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x0098  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x009b  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x00b6  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x0196  */
    /* JADX WARN: Removed duplicated region for block: B:89:? A[RETURN, SYNTHETIC] */
    /* renamed from: G */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m66750G(final f00.ContentDirectFeedbackInfoFragment r15, final kotlin.jvm.functions.Function1<? super java.lang.Boolean, kotlin.Unit> r16, androidx.compose.p019ui.Modifier r17, androidx.compose.runtime.InterfaceC3048a r18, final int r19, final int r20) {
        /*
            Method dump skipped, instructions count: 421
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: dn2.C22779c0.m66750G(f00.a, kotlin.jvm.functions.Function1, androidx.compose.ui.Modifier, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: H */
    public static final Unit m66751H(ContentDirectFeedbackInfoFragment contentDirectFeedbackInfoFragment, Function1 function1, Modifier modifier, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m66750G(contentDirectFeedbackInfoFragment, function1, modifier, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* renamed from: I */
    public static final Unit m66752I(Function1 function1, InterfaceC74590v interfaceC74590v, ContentDirectFeedbackInfoFragment contentDirectFeedbackInfoFragment) {
        function1.invoke(Boolean.TRUE);
        C30410b.m90842b(interfaceC74590v, contentDirectFeedbackInfoFragment.getReportSubmissionAnalytics());
        return Unit.f159932a;
    }

    /* renamed from: J */
    public static final Unit m66753J(ContentDirectFeedbackInfoFragment contentDirectFeedbackInfoFragment, Function1 function1, Modifier modifier, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m66750G(contentDirectFeedbackInfoFragment, function1, modifier, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v19, types: [androidx.compose.ui.Modifier] */
    /* renamed from: K */
    public static final void m66754K(final String str, final String str2, final boolean z14, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        Modifier.Companion companion;
        final String str3;
        InterfaceC3048a interfaceC3048a2;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-539756666);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12268t(str) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12268t(str2) ? 32 : 16;
        }
        if ((i14 & 384) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12274v(z14) ? 256 : 128;
        }
        if ((i15 & 147) == 146 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            str3 = str2;
            interfaceC3048a2 = interfaceC3048aMo12172C;
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-539756666, i15, -1, "com.eg.shareduicomponents.product.reviewDetails.reviewslist.ProductReviewItemReviewScore (ProductReviewListItem.kt:277)");
            }
            if (str2 == null || StringsKt.m130339n0(str2)) {
                if (C3049b.m12463J()) {
                    C3049b.m12471R();
                }
                InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
                if (interfaceC53450i2Mo12181F != null) {
                    interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: dn2.f
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            return C22779c0.m66755L(str, str2, z14, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                        }
                    });
                    return;
                }
                return;
            }
            Object[] objArr = new Object[0];
            interfaceC3048aMo12172C.mo12271u(-1803104304);
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            InterfaceC3048a.Companion companion2 = InterfaceC3048a.INSTANCE;
            if (objMo12199O == companion2.m12453a()) {
                objMo12199O = new Function0() { // from class: dn2.g
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return C22779c0.m66756M();
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            interfaceC3048aMo12172C.mo12262r();
            final InterfaceC53449i1 interfaceC53449i1 = (InterfaceC53449i1) C81225c.m256795d(objArr, null, null, (Function0) objMo12199O, interfaceC3048aMo12172C, 3072, 6);
            Object objMo12199O2 = interfaceC3048aMo12172C.mo12199O();
            if (objMo12199O2 == companion2.m12453a()) {
                C53498u c53498u = new C53498u(C90423g0.m167431k(EmptyCoroutineContext.f160155d, interfaceC3048aMo12172C));
                interfaceC3048aMo12172C.mo12187I(c53498u);
                objMo12199O2 = c53498u;
            }
            final InterfaceC84103o0 coroutineScope = ((C53498u) objMo12199O2).getCoroutineScope();
            interfaceC3048aMo12172C.mo12271u(-1803100947);
            Object objMo12199O3 = interfaceC3048aMo12172C.mo12199O();
            if (objMo12199O3 == companion2.m12453a()) {
                objMo12199O3 = Modifier.INSTANCE;
                interfaceC3048aMo12172C.mo12187I(objMo12199O3);
            }
            Modifier.Companion companion3 = (Modifier.Companion) objMo12199O3;
            interfaceC3048aMo12172C.mo12262r();
            interfaceC3048aMo12172C.mo12271u(-1803099417);
            if (z14) {
                interfaceC3048aMo12172C.mo12271u(-1803098091);
                Object objMo12199O4 = interfaceC3048aMo12172C.mo12199O();
                if (objMo12199O4 == companion2.m12453a()) {
                    objMo12199O4 = new C3143y();
                    interfaceC3048aMo12172C.mo12187I(objMo12199O4);
                }
                C3143y c3143y = (C3143y) objMo12199O4;
                interfaceC3048aMo12172C.mo12262r();
                interfaceC3048aMo12172C.mo12271u(-1803096087);
                Object objMo12199O5 = interfaceC3048aMo12172C.mo12199O();
                if (objMo12199O5 == companion2.m12453a()) {
                    objMo12199O5 = C3343t0.m14150a(FocusableKt.m6657c(C3144z.m13102a(Modifier.INSTANCE, c3143y), false, null, 3, null), new Function1() { // from class: dn2.h
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return C22779c0.m66757N(coroutineScope, interfaceC53449i1, (InterfaceC3348w) obj);
                        }
                    });
                    interfaceC3048aMo12172C.mo12187I(objMo12199O5);
                }
                ?? r34 = (Modifier) objMo12199O5;
                interfaceC3048aMo12172C.mo12262r();
                if (Intrinsics.m123810e(interfaceC53449i1.getValue(), Boolean.TRUE)) {
                    c3143y.m13095g();
                    interfaceC53449i1.setValue(Boolean.FALSE);
                }
                companion = r34;
            } else {
                companion = companion3;
            }
            interfaceC3048aMo12172C.mo12262r();
            str3 = str2;
            C18400a1.m45685a(C3519q2.m15206a(companion, "REVIEW_SCORE"), new EGDSTypographyAttributes(str2, str == null ? str2 : str, true, null, null, 0, 56, null), AbstractC52077e.h.f208223b, interfaceC3048aMo12172C, (AbstractC52077e.h.f208232k << 6) | (EGDSTypographyAttributes.f58720g << 3), 0);
            interfaceC3048a2 = interfaceC3048aMo12172C;
            C2049t1.m7612a(C2043r1.m7574i(Modifier.INSTANCE, C18518c.f60317a.m48128C5(interfaceC3048a2, C18518c.f60318b)), interfaceC3048a2, 0);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F2 = interfaceC3048a2.mo12181F();
        if (interfaceC53450i2Mo12181F2 != null) {
            interfaceC53450i2Mo12181F2.mo12535a(new Function2() { // from class: dn2.i
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C22779c0.m66758O(str, str3, z14, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: L */
    public static final Unit m66755L(String str, String str2, boolean z14, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m66754K(str, str2, z14, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: M */
    public static final InterfaceC53449i1 m66756M() {
        return C53513x2.m167685f(null, null, 2, null);
    }

    /* renamed from: N */
    public static final Unit m66757N(InterfaceC84103o0 interfaceC84103o0, InterfaceC53449i1 interfaceC53449i1, InterfaceC3348w it) {
        Intrinsics.checkNotNullParameter(it, "it");
        C84086k.m264625d(interfaceC84103o0, null, null, new a(interfaceC53449i1, null), 3, null);
        return Unit.f159932a;
    }

    /* renamed from: O */
    public static final Unit m66758O(String str, String str2, boolean z14, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m66754K(str, str2, z14, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: P */
    public static final void m66759P(final String str, final boolean z14, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        float fM48112A5;
        float fM48461s5;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(1117456536);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12268t(str) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12274v(z14) ? 32 : 16;
        }
        if ((i15 & 19) == 18 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(1117456536, i15, -1, "com.eg.shareduicomponents.product.reviewDetails.reviewslist.ProductReviewItemStayDuration (ProductReviewListItem.kt:371)");
            }
            if (str == null || StringsKt.m130339n0(str)) {
                if (C3049b.m12463J()) {
                    C3049b.m12471R();
                }
                InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
                if (interfaceC53450i2Mo12181F != null) {
                    interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: dn2.q
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            return C22779c0.m66760Q(str, z14, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                        }
                    });
                    return;
                }
                return;
            }
            AbstractC52073a.b bVar = new AbstractC52073a.b(null, null, 0, null, 15, null);
            Modifier modifierM15206a = C3519q2.m15206a(Modifier.INSTANCE, "STAY_DURATION");
            if (z14) {
                interfaceC3048aMo12172C.mo12271u(276861336);
                fM48112A5 = C18518c.f60317a.m48461s5(interfaceC3048aMo12172C, C18518c.f60318b);
            } else {
                interfaceC3048aMo12172C.mo12271u(276862168);
                fM48112A5 = C18518c.f60317a.m48112A5(interfaceC3048aMo12172C, C18518c.f60318b);
            }
            interfaceC3048aMo12172C.mo12262r();
            float f14 = fM48112A5;
            if (z14) {
                interfaceC3048aMo12172C.mo12271u(276864376);
                fM48461s5 = C18518c.f60317a.m48112A5(interfaceC3048aMo12172C, C18518c.f60318b);
            } else {
                interfaceC3048aMo12172C.mo12271u(276865208);
                fM48461s5 = C18518c.f60317a.m48461s5(interfaceC3048aMo12172C, C18518c.f60318b);
            }
            interfaceC3048aMo12172C.mo12262r();
            C18465v0.m46468a(str, bVar, C1998d1.m7352o(modifierM15206a, 0.0f, fM48461s5, 0.0f, f14, 5, null), 0, 0, null, interfaceC3048aMo12172C, (i15 & 14) | (AbstractC52073a.b.f208126f << 3), 56);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F2 = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F2 != null) {
            interfaceC53450i2Mo12181F2.mo12535a(new Function2() { // from class: dn2.r
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C22779c0.m66761R(str, z14, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: Q */
    public static final Unit m66760Q(String str, boolean z14, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m66759P(str, z14, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: R */
    public static final Unit m66761R(String str, boolean z14, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m66759P(str, z14, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: S */
    public static final void m66762S(final List<ReviewSummaryFragment.SupportingMessage> list, final boolean z14, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        float fM48128C5;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(1160768061);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(list) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12274v(z14) ? 32 : 16;
        }
        if ((i15 & 19) == 18 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(1160768061, i15, -1, "com.eg.shareduicomponents.product.reviewDetails.reviewslist.ProductReviewItemSupportingMessages (ProductReviewListItem.kt:339)");
            }
            interfaceC3048aMo12172C.mo12271u(-639371941);
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                ProductRatingSupportingMessagesFragment.OnEGDSPlainText onEGDSPlainText = ((ReviewSummaryFragment.SupportingMessage) it.next()).getProductRatingSupportingMessagesFragment().getOnEGDSPlainText();
                String text = onEGDSPlainText != null ? onEGDSPlainText.getText() : null;
                if (text == null) {
                    text = "";
                }
                C18465v0.m46468a(text, new AbstractC52073a.c(null, null, 0, null, 15, null), C3519q2.m15206a(Modifier.INSTANCE, "REVIEW_SUPPORTING_MESSAGES"), 0, 0, null, interfaceC3048aMo12172C, (AbstractC52073a.c.f208127f << 3) | 384, 56);
            }
            interfaceC3048aMo12172C.mo12262r();
            Modifier.Companion companion = Modifier.INSTANCE;
            if (z14) {
                interfaceC3048aMo12172C.mo12271u(-639360086);
                fM48128C5 = C18518c.f60317a.m48112A5(interfaceC3048aMo12172C, C18518c.f60318b);
                interfaceC3048aMo12172C.mo12262r();
            } else {
                interfaceC3048aMo12172C.mo12271u(-639358870);
                fM48128C5 = C18518c.f60317a.m48128C5(interfaceC3048aMo12172C, C18518c.f60318b);
                interfaceC3048aMo12172C.mo12262r();
            }
            C2049t1.m7612a(C2043r1.m7574i(companion, fM48128C5), interfaceC3048aMo12172C, 0);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: dn2.d
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C22779c0.m66763T(list, z14, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: T */
    public static final Unit m66763T(List list, boolean z14, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m66762S(list, z14, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: U */
    public static final void m66764U(final String str, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        final String str2;
        InterfaceC3048a interfaceC3048a2;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(1319869799);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12268t(str) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i15 & 3) == 2 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            str2 = str;
            interfaceC3048a2 = interfaceC3048aMo12172C;
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(1319869799, i15, -1, "com.eg.shareduicomponents.product.reviewDetails.reviewslist.ProductReviewItemTitle (ProductReviewListItem.kt:356)");
            }
            if (str == null || StringsKt.m130339n0(str)) {
                if (C3049b.m12463J()) {
                    C3049b.m12471R();
                }
                InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
                if (interfaceC53450i2Mo12181F != null) {
                    interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: dn2.s
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            return C22779c0.m66765V(str, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                        }
                    });
                    return;
                }
                return;
            }
            EGDSTypographyAttributes eGDSTypographyAttributes = new EGDSTypographyAttributes(str, null, true, null, null, 0, 58, null);
            str2 = str;
            AbstractC52077e.i iVar = AbstractC52077e.i.f208233b;
            interfaceC3048a2 = interfaceC3048aMo12172C;
            C18400a1.m45685a(C1998d1.m7352o(C3519q2.m15206a(Modifier.INSTANCE, "REVIEW_TITLE"), 0.0f, 0.0f, 0.0f, C18518c.f60317a.m48112A5(interfaceC3048aMo12172C, C18518c.f60318b), 7, null), eGDSTypographyAttributes, iVar, interfaceC3048a2, (AbstractC52077e.i.f208242k << 6) | (EGDSTypographyAttributes.f58720g << 3), 0);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F2 = interfaceC3048a2.mo12181F();
        if (interfaceC53450i2Mo12181F2 != null) {
            interfaceC53450i2Mo12181F2.mo12535a(new Function2() { // from class: dn2.t
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C22779c0.m66766W(str2, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: V */
    public static final Unit m66765V(String str, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m66764U(str, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: W */
    public static final Unit m66766W(String str, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m66764U(str, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* JADX WARN: Removed duplicated region for block: B:101:0x012a  */
    /* JADX WARN: Removed duplicated region for block: B:153:0x02ec  */
    /* JADX WARN: Removed duplicated region for block: B:157:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:69:0x00c7  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x00cb  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x00e7  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x00f6  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x00f8  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x00fb  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x00ff  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x0106  */
    /* JADX WARN: Removed duplicated region for block: B:94:0x010e  */
    /* renamed from: X */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m66767X(final int r21, @org.jetbrains.annotations.NotNull final java.lang.String r22, @org.jetbrains.annotations.NotNull final dn2.InterfaceC22809q0 r23, final f00.ProductReviewFragment r24, @org.jetbrains.annotations.NotNull final kotlin.jvm.functions.Function1<? super dn2.AbstractC22780c1, kotlin.Unit> r25, androidx.compose.p019ui.Modifier r26, java.lang.Integer r27, androidx.compose.runtime.InterfaceC3048a r28, final int r29, final int r30) {
        /*
            Method dump skipped, instructions count: 771
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: dn2.C22779c0.m66767X(int, java.lang.String, dn2.q0, f00.u, kotlin.jvm.functions.Function1, androidx.compose.ui.Modifier, java.lang.Integer, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: Y */
    public static final Unit m66768Y(int i14, String str, InterfaceC22809q0 interfaceC22809q0, ProductReviewFragment productReviewFragment, Function1 function1, Modifier modifier, Integer num, int i15, int i16, InterfaceC3048a interfaceC3048a, int i17) {
        m66767X(i14, str, interfaceC22809q0, productReviewFragment, function1, modifier, num, interfaceC3048a, C53512x1.m167679a(i15 | 1), i16);
        return Unit.f159932a;
    }

    /* renamed from: Z */
    public static final Unit m66769Z(int i14, String str, InterfaceC22809q0 interfaceC22809q0, ProductReviewFragment productReviewFragment, Function1 function1, Modifier modifier, Integer num, int i15, int i16, InterfaceC3048a interfaceC3048a, int i17) {
        m66767X(i14, str, interfaceC22809q0, productReviewFragment, function1, modifier, num, interfaceC3048a, C53512x1.m167679a(i15 | 1), i16);
        return Unit.f159932a;
    }

    /* renamed from: a0 */
    public static final Unit m66771a0(int i14, String str, InterfaceC22809q0 interfaceC22809q0, ProductReviewFragment productReviewFragment, Function1 function1, Modifier modifier, Integer num, int i15, int i16, InterfaceC3048a interfaceC3048a, int i17) {
        m66767X(i14, str, interfaceC22809q0, productReviewFragment, function1, modifier, num, interfaceC3048a, C53512x1.m167679a(i15 | 1), i16);
        return Unit.f159932a;
    }

    /* renamed from: b0 */
    public static final InterfaceC53449i1 m66773b0() {
        return C53513x2.m167685f(null, null, 2, null);
    }

    /* renamed from: c0 */
    public static final InterfaceC53449i1 m66775c0() {
        return C53513x2.m167685f(EnumC22783d1.f78861d, null, 2, null);
    }

    /* renamed from: d0 */
    public static final Unit m66777d0(EnumC22783d1 enumC22783d1, Function1 function1) {
        m66795m0(enumC22783d1, function1);
        return Unit.f159932a;
    }

    /* JADX WARN: Removed duplicated region for block: B:104:0x0131  */
    /* JADX WARN: Removed duplicated region for block: B:105:0x0133  */
    /* JADX WARN: Removed duplicated region for block: B:107:0x0138  */
    /* JADX WARN: Removed duplicated region for block: B:109:0x013b  */
    /* JADX WARN: Removed duplicated region for block: B:114:0x015d  */
    /* JADX WARN: Removed duplicated region for block: B:119:0x017f  */
    /* JADX WARN: Removed duplicated region for block: B:123:0x019f  */
    /* JADX WARN: Removed duplicated region for block: B:125:0x01a3  */
    /* JADX WARN: Removed duplicated region for block: B:126:0x01a5  */
    /* JADX WARN: Removed duplicated region for block: B:129:0x01ad  */
    /* JADX WARN: Removed duplicated region for block: B:132:0x01bc  */
    /* JADX WARN: Removed duplicated region for block: B:133:0x01c1  */
    /* JADX WARN: Removed duplicated region for block: B:136:0x01dc  */
    /* JADX WARN: Removed duplicated region for block: B:137:0x01de  */
    /* JADX WARN: Removed duplicated region for block: B:140:0x01e9  */
    /* JADX WARN: Removed duplicated region for block: B:141:0x01eb  */
    /* JADX WARN: Removed duplicated region for block: B:146:0x01fc  */
    /* JADX WARN: Removed duplicated region for block: B:150:0x0204  */
    /* JADX WARN: Removed duplicated region for block: B:156:0x022f  */
    /* JADX WARN: Removed duplicated region for block: B:157:0x0231  */
    /* JADX WARN: Removed duplicated region for block: B:162:0x0240  */
    /* JADX WARN: Removed duplicated region for block: B:163:0x0242  */
    /* JADX WARN: Removed duplicated region for block: B:176:0x027b  */
    /* JADX WARN: Removed duplicated region for block: B:242:0x0479  */
    /* JADX WARN: Removed duplicated region for block: B:244:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:46:0x0081  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x0086  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x009e  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x00a2  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x00ba  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x00bf  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x00d8  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x00dd  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x00f6  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x00fd  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x011c  */
    /* renamed from: e0 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m66779e0(final int r23, @org.jetbrains.annotations.NotNull final f00.ProductReviewFragment r24, @org.jetbrains.annotations.NotNull final dn2.EnumC22783d1 r25, androidx.compose.p019ui.Modifier r26, en2.TranslatedReview r27, kotlin.jvm.functions.Function1<? super java.lang.Boolean, kotlin.Unit> r28, kotlin.jvm.functions.Function1<? super dn2.AbstractC22780c1, kotlin.Unit> r29, kotlin.jvm.functions.Function0<kotlin.Unit> r30, java.lang.Integer r31, androidx.compose.runtime.InterfaceC3048a r32, final int r33, final int r34) throws android.content.res.Resources.NotFoundException {
        /*
            Method dump skipped, instructions count: 1156
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: dn2.C22779c0.m66779e0(int, f00.u, dn2.d1, androidx.compose.ui.Modifier, en2.m, kotlin.jvm.functions.Function1, kotlin.jvm.functions.Function1, kotlin.jvm.functions.Function0, java.lang.Integer, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: f0 */
    public static final Unit m66781f0(boolean z14) {
        return Unit.f159932a;
    }

    /* renamed from: g0 */
    public static final Unit m66783g0(AbstractC22780c1 it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.f159932a;
    }

    /* renamed from: h0 */
    public static final Unit m66785h0() {
        return Unit.f159932a;
    }

    /* renamed from: i0 */
    public static final Unit m66787i0(Function0 function0) {
        function0.invoke();
        return Unit.f159932a;
    }

    /* renamed from: j0 */
    public static final Unit m66789j0(int i14, ProductReviewFragment productReviewFragment, EnumC22783d1 enumC22783d1, Modifier modifier, TranslatedReview translatedReview, Function1 function1, Function1 function12, Function0 function0, Integer num, int i15, int i16, InterfaceC3048a interfaceC3048a, int i17) throws Resources.NotFoundException {
        m66779e0(i14, productReviewFragment, enumC22783d1, modifier, translatedReview, function1, function12, function0, num, interfaceC3048a, C53512x1.m167679a(i15 | 1), i16);
        return Unit.f159932a;
    }

    /* renamed from: k0 */
    public static final void m66791k0(final int i14, final boolean z14, InterfaceC3048a interfaceC3048a, final int i15, final int i16) {
        int i17;
        float fM48256S5;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-1398406026);
        if ((i16 & 1) != 0) {
            i17 = i15 | 6;
        } else if ((i15 & 6) == 0) {
            i17 = (interfaceC3048aMo12172C.mo12283y(i14) ? 4 : 2) | i15;
        } else {
            i17 = i15;
        }
        int i18 = i16 & 2;
        if (i18 != 0) {
            i17 |= 48;
        } else if ((i15 & 48) == 0) {
            i17 |= interfaceC3048aMo12172C.mo12274v(z14) ? 32 : 16;
        }
        if ((i17 & 19) == 18 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (i18 != 0) {
                z14 = false;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1398406026, i17, -1, "com.eg.shareduicomponents.product.reviewDetails.reviewslist.ProductReviewListItemSeparator (ProductReviewListItem.kt:137)");
            }
            Modifier.Companion companion = Modifier.INSTANCE;
            if (z14 || i14 > 0) {
                interfaceC3048aMo12172C.mo12271u(111556078);
                fM48256S5 = C18518c.f60317a.m48256S5(interfaceC3048aMo12172C, C18518c.f60318b);
                interfaceC3048aMo12172C.mo12262r();
            } else {
                interfaceC3048aMo12172C.mo12271u(111639809);
                fM48256S5 = C18518c.f60317a.m48128C5(interfaceC3048aMo12172C, C18518c.f60318b);
                interfaceC3048aMo12172C.mo12262r();
            }
            C2049t1.m7612a(C3519q2.m15206a(C2043r1.m7574i(companion, fM48256S5), "SPACER"), interfaceC3048aMo12172C, 0);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: dn2.e
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C22779c0.m66793l0(i14, z14, i15, i16, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: l0 */
    public static final Unit m66793l0(int i14, boolean z14, int i15, int i16, InterfaceC3048a interfaceC3048a, int i17) {
        m66791k0(i14, z14, interfaceC3048a, C53512x1.m167679a(i15 | 1), i16);
        return Unit.f159932a;
    }

    /* renamed from: m0 */
    public static final void m66795m0(@NotNull EnumC22783d1 translationStatus, @NotNull Function1<? super EnumC22783d1, Unit> setTranslationStatus) {
        Intrinsics.checkNotNullParameter(translationStatus, "translationStatus");
        Intrinsics.checkNotNullParameter(setTranslationStatus, "setTranslationStatus");
        int i14 = c.f78854a[translationStatus.ordinal()];
        if (i14 == 1 || i14 == 2) {
            setTranslationStatus.invoke(EnumC22783d1.f78862e);
        } else if (i14 == 3) {
            setTranslationStatus.invoke(EnumC22783d1.f78864g);
        } else {
            if (i14 != 4) {
                return;
            }
            setTranslationStatus.invoke(EnumC22783d1.f78863f);
        }
    }
}
