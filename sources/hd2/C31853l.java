package hd2;

import android.content.Context;
import android.content.res.Resources;
import androidx.compose.foundation.C1882e;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.C1998d1;
import androidx.compose.foundation.layout.C2008g;
import androidx.compose.foundation.layout.C2024l;
import androidx.compose.foundation.layout.C2032n1;
import androidx.compose.foundation.layout.C2036p;
import androidx.compose.foundation.layout.C2038p1;
import androidx.compose.foundation.layout.C2043r1;
import androidx.compose.foundation.layout.C2044s;
import androidx.compose.foundation.layout.C2066z0;
import androidx.compose.foundation.layout.InterfaceC2006f1;
import androidx.compose.material.C2711a4;
import androidx.compose.material.C2789o3;
import androidx.compose.p019ui.C3093f;
import androidx.compose.p019ui.InterfaceC3070c;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.draw.C3080h;
import androidx.compose.p019ui.graphics.Color;
import androidx.compose.p019ui.layout.InterfaceC3321k0;
import androidx.compose.p019ui.node.InterfaceC3377c;
import androidx.compose.p019ui.platform.AndroidCompositionLocals_androidKt;
import androidx.compose.p019ui.platform.C3519q2;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import aw3.C5608k;
import aw3.InterfaceC5597e0;
import aw3.InterfaceC5604i;
import aw3.InterfaceC5606j;
import com.expedia.bookings.utils.Constants;
import com.expediagroup.egds.components.core.composables.C18436j;
import com.expediagroup.egds.components.core.composables.C18452r;
import com.expediagroup.egds.components.core.composables.C18470y;
import com.expediagroup.egds.tokens.C18515R;
import com.expediagroup.egds.tokens.C18516a;
import com.expediagroup.egds.tokens.C18518c;
import com.expediagroup.egds.tokens.C18519d;
import com.expediagroup.p150ui.platform.mojo.protocol.model.LocalStatePropertyMutation;
import com.p063eg.shareduicomponents.lodging.C9324R;
import db3.C21573d;
import du3.C23268a;
import ge2.C29729c0;
import hd2.C31853l;
import java.util.List;
import ju3.C38171b;
import kotlin.AbstractC7402n;
import kotlin.C53447i;
import kotlin.C53451i3;
import kotlin.C53493s2;
import kotlin.C53498u;
import kotlin.C53512x1;
import kotlin.C53513x2;
import kotlin.C76886c;
import kotlin.C76914j;
import kotlin.C76969y1;
import kotlin.C90423g0;
import kotlin.FontWeight;
import kotlin.InterfaceC53426d3;
import kotlin.InterfaceC53449i1;
import kotlin.InterfaceC53450i2;
import kotlin.InterfaceC53486r;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.C41063f;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import okhttp3.internal.http2.Http2;
import okio.Segment;
import org.jetbrains.annotations.NotNull;
import p396l2.C42765n;
import p396l2.C42766o;
import p396l2.InterfaceC42755d;
import p607t1.C71330i;
import p659v1.C77024i;
import p659v1.C77028m;
import p659v1.C77035t;
import p659v1.CustomAccessibilityAction;
import p659v1.InterfaceC77038w;
import p662v4.C77246a;
import pc3.EnumC59867a;
import xv3.C84086k;
import xv3.C84143y0;
import xv3.InterfaceC84103o0;

/* compiled from: LodgingPropertySwipeReveal.kt */
@Metadata(m122959d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\t\n\u0002\u0010\u0007\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0005\u001aO\u0010\u000e\u001a\u00020\u000b2\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b2\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\n2\b\b\u0002\u0010\r\u001a\u00020\u0006H\u0007¢\u0006\u0004\b\u000e\u0010\u000f\u001aG\u0010\u0012\u001a\u00020\u000b2\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u0010\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\r\u001a\u00020\u00062\u000e\b\u0002\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u000b0\nH\u0003¢\u0006\u0004\b\u0012\u0010\u0013\u001a'\u0010\u0017\u001a\u00020\u000b2\u0006\u0010\u0010\u001a\u00020\u00062\u0006\u0010\u0014\u001a\u00020\u00062\u0006\u0010\u0016\u001a\u00020\u0015H\u0003¢\u0006\u0004\b\u0017\u0010\u0018\u001ao\u0010%\u001a\u00020\u000b2\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u001a\u001a\u00020\u00192\u0006\u0010\u001b\u001a\u00020\u00192\f\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u000b0\n2\f\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u000b0\n2\f\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\u000b0\n2\f\u0010!\u001a\b\u0012\u0004\u0012\u00020 0\u001f2\u000e\b\u0002\u0010$\u001a\b\u0012\u0004\u0012\u00020#0\"H\u0007¢\u0006\u0004\b%\u0010&¨\u0006(²\u0006\u000e\u0010'\u001a\u00020\u00068\n@\nX\u008a\u008e\u0002"}, m122960d2 = {"Ll2/h;", "actionsWidth", "Landroidx/compose/ui/Modifier;", "modifier", "", "lodgingCardDataId", "", "hasCompareSection", "Lge2/c0;", "compareViewModel", "Lkotlin/Function0;", "", "onCompareChanged", "isAppShellSRPCard", "k", "(FLandroidx/compose/ui/Modifier;Ljava/lang/String;ZLge2/c0;Lkotlin/jvm/functions/Function0;ZLandroidx/compose/runtime/a;II)V", "isSelected", "onCheckChanged", "t", "(FLge2/c0;ZZZLkotlin/jvm/functions/Function0;Landroidx/compose/runtime/a;II)V", "isEnabled", "", "opacityCompareDisabledValue", "u", "(ZZFLandroidx/compose/runtime/a;I)V", "", LocalStatePropertyMutation.JSON_PROPERTY_INDEX, "draggableWidth", "onExpand", "onCollapse", "lodgingListItem", "Landroidx/compose/material/o3;", "Lhd2/a;", "draggableCardState", "", "Lv1/e;", "customAccessibilityActions", "m", "(Lge2/c0;IILkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function2;Landroidx/compose/material/o3;Ljava/util/List;Landroidx/compose/runtime/a;II)V", "isPeek", "lodging_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: hd2.l */
/* loaded from: classes19.dex */
public final class C31853l {

    /* compiled from: LodgingPropertySwipeReveal.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.lodging.propertyListing.comparable.LodgingPropertySwipeRevealKt$LodgingCompareDraggableCard$1$1", m123675f = "LodgingPropertySwipeReveal.kt", m123676l = {}, m123677m = "invokeSuspend")
    /* renamed from: hd2.l$a */
    public static final class a extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f119723d;

        /* renamed from: e */
        public final /* synthetic */ InterfaceC53449i1<Boolean> f119724e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(InterfaceC53449i1<Boolean> interfaceC53449i1, Continuation<? super a> continuation) {
            super(2, continuation);
            this.f119724e = interfaceC53449i1;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new a(this.f119724e, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            C23268a.m68194g();
            if (this.f119723d != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m122984b(obj);
            this.f119724e.setValue(Boxing.m123669a(true));
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((a) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: LodgingPropertySwipeReveal.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.lodging.propertyListing.comparable.LodgingPropertySwipeRevealKt$LodgingCompareDraggableCard$5$1", m123675f = "LodgingPropertySwipeReveal.kt", m123676l = {}, m123677m = "invokeSuspend")
    /* renamed from: hd2.l$b */
    public static final class b extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f119725d;

        /* renamed from: e */
        public /* synthetic */ Object f119726e;

        /* renamed from: f */
        public final /* synthetic */ C2789o3<EnumC31842a> f119727f;

        /* renamed from: g */
        public final /* synthetic */ Function0<Unit> f119728g;

        /* renamed from: h */
        public final /* synthetic */ C29729c0 f119729h;

        /* renamed from: i */
        public final /* synthetic */ Context f119730i;

        /* renamed from: j */
        public final /* synthetic */ Function0<Unit> f119731j;

        /* renamed from: k */
        public final /* synthetic */ int f119732k;

        /* compiled from: LodgingPropertySwipeReveal.kt */
        @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
        @DebugMetadata(m123674c = "com.eg.shareduicomponents.lodging.propertyListing.comparable.LodgingPropertySwipeRevealKt$LodgingCompareDraggableCard$5$1$1", m123675f = "LodgingPropertySwipeReveal.kt", m123676l = {336}, m123677m = "invokeSuspend")
        /* renamed from: hd2.l$b$a */
        public static final class a extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

            /* renamed from: d */
            public int f119733d;

            /* renamed from: e */
            public final /* synthetic */ C2789o3<EnumC31842a> f119734e;

            /* renamed from: f */
            public final /* synthetic */ Function0<Unit> f119735f;

            /* renamed from: g */
            public final /* synthetic */ C29729c0 f119736g;

            /* renamed from: h */
            public final /* synthetic */ Context f119737h;

            /* renamed from: i */
            public final /* synthetic */ Function0<Unit> f119738i;

            /* compiled from: LodgingPropertySwipeReveal.kt */
            @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
            /* renamed from: hd2.l$b$a$a, reason: collision with other inner class name */
            public static final class C89755a<T> implements InterfaceC5606j {

                /* renamed from: d */
                public final /* synthetic */ Function0<Unit> f119739d;

                /* renamed from: e */
                public final /* synthetic */ C29729c0 f119740e;

                /* renamed from: f */
                public final /* synthetic */ Context f119741f;

                /* renamed from: g */
                public final /* synthetic */ Function0<Unit> f119742g;

                public C89755a(Function0<Unit> function0, C29729c0 c29729c0, Context context, Function0<Unit> function02) {
                    this.f119739d = function0;
                    this.f119740e = c29729c0;
                    this.f119741f = context;
                    this.f119742g = function02;
                }

                @Override // aw3.InterfaceC5606j
                /* renamed from: a, reason: merged with bridge method [inline-methods] */
                public final Object emit(EnumC31842a enumC31842a, Continuation<? super Unit> continuation) {
                    String strName = enumC31842a.name();
                    if (Intrinsics.m123810e(strName, "COLLAPSED")) {
                        this.f119739d.invoke();
                    } else if (Intrinsics.m123810e(strName, "EXPANDED")) {
                        this.f119740e.getOnboardingController().m88792b(this.f119741f);
                        this.f119742g.invoke();
                    }
                    return Unit.f159932a;
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(C2789o3<EnumC31842a> c2789o3, Function0<Unit> function0, C29729c0 c29729c0, Context context, Function0<Unit> function02, Continuation<? super a> continuation) {
                super(2, continuation);
                this.f119734e = c2789o3;
                this.f119735f = function0;
                this.f119736g = c29729c0;
                this.f119737h = context;
                this.f119738i = function02;
            }

            /* renamed from: n */
            public static final EnumC31842a m94522n(C2789o3 c2789o3) {
                return (EnumC31842a) c2789o3.m11070o();
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new a(this.f119734e, this.f119735f, this.f119736g, this.f119737h, this.f119738i, continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                Object objM68194g = C23268a.m68194g();
                int i14 = this.f119733d;
                if (i14 == 0) {
                    ResultKt.m122984b(obj);
                    final C2789o3<EnumC31842a> c2789o3 = this.f119734e;
                    InterfaceC5604i interfaceC5604iM25707t = C5608k.m25707t(C5608k.m25710w(C53493s2.m167632s(new Function0() { // from class: hd2.m
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return C31853l.b.a.m94522n(c2789o3);
                        }
                    }), 1));
                    C89755a c89755a = new C89755a(this.f119735f, this.f119736g, this.f119737h, this.f119738i);
                    this.f119733d = 1;
                    if (interfaceC5604iM25707t.collect(c89755a, this) == objM68194g) {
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

        /* compiled from: LodgingPropertySwipeReveal.kt */
        @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
        @DebugMetadata(m123674c = "com.eg.shareduicomponents.lodging.propertyListing.comparable.LodgingPropertySwipeRevealKt$LodgingCompareDraggableCard$5$1$2", m123675f = "LodgingPropertySwipeReveal.kt", m123676l = {353}, m123677m = "invokeSuspend")
        /* renamed from: hd2.l$b$b, reason: collision with other inner class name */
        public static final class C89756b extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

            /* renamed from: d */
            public int f119743d;

            /* renamed from: e */
            public final /* synthetic */ C29729c0 f119744e;

            /* renamed from: f */
            public final /* synthetic */ int f119745f;

            /* renamed from: g */
            public final /* synthetic */ C2789o3<EnumC31842a> f119746g;

            /* compiled from: LodgingPropertySwipeReveal.kt */
            @Metadata(m122959d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\u0010\u0000\u001a\u00020\u00012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003H\n"}, m122960d2 = {"<anonymous>", "", "revealedIndex", ""}, m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
            @DebugMetadata(m123674c = "com.eg.shareduicomponents.lodging.propertyListing.comparable.LodgingPropertySwipeRevealKt$LodgingCompareDraggableCard$5$1$2$1", m123675f = "LodgingPropertySwipeReveal.kt", m123676l = {355}, m123677m = "invokeSuspend")
            /* renamed from: hd2.l$b$b$a */
            public static final class a extends SuspendLambda implements Function2<Integer, Continuation<? super Unit>, Object> {

                /* renamed from: d */
                public int f119747d;

                /* renamed from: e */
                public /* synthetic */ Object f119748e;

                /* renamed from: f */
                public final /* synthetic */ int f119749f;

                /* renamed from: g */
                public final /* synthetic */ C2789o3<EnumC31842a> f119750g;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public a(int i14, C2789o3<EnumC31842a> c2789o3, Continuation<? super a> continuation) {
                    super(2, continuation);
                    this.f119749f = i14;
                    this.f119750g = c2789o3;
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                    a aVar = new a(this.f119749f, this.f119750g, continuation);
                    aVar.f119748e = obj;
                    return aVar;
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(Object obj) {
                    Object objM68194g = C23268a.m68194g();
                    int i14 = this.f119747d;
                    if (i14 == 0) {
                        ResultKt.m122984b(obj);
                        Integer num = (Integer) this.f119748e;
                        int i15 = this.f119749f;
                        if (num == null || num.intValue() != i15) {
                            C2789o3<EnumC31842a> c2789o3 = this.f119750g;
                            EnumC31842a enumC31842a = EnumC31842a.f119676e;
                            this.f119747d = 1;
                            if (C2789o3.m11057j(c2789o3, enumC31842a, null, this, 2, null) == objM68194g) {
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
                /* renamed from: m, reason: merged with bridge method [inline-methods] */
                public final Object invoke(Integer num, Continuation<? super Unit> continuation) {
                    return ((a) create(num, continuation)).invokeSuspend(Unit.f159932a);
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C89756b(C29729c0 c29729c0, int i14, C2789o3<EnumC31842a> c2789o3, Continuation<? super C89756b> continuation) {
                super(2, continuation);
                this.f119744e = c29729c0;
                this.f119745f = i14;
                this.f119746g = c2789o3;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new C89756b(this.f119744e, this.f119745f, this.f119746g, continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                Object objM68194g = C23268a.m68194g();
                int i14 = this.f119743d;
                if (i14 == 0) {
                    ResultKt.m122984b(obj);
                    InterfaceC5597e0<Integer> interfaceC5597e0M88652K3 = this.f119744e.m88652K3();
                    a aVar = new a(this.f119745f, this.f119746g, null);
                    this.f119743d = 1;
                    if (C5608k.m25696k(interfaceC5597e0M88652K3, aVar, this) == objM68194g) {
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
                return ((C89756b) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(C2789o3<EnumC31842a> c2789o3, Function0<Unit> function0, C29729c0 c29729c0, Context context, Function0<Unit> function02, int i14, Continuation<? super b> continuation) {
            super(2, continuation);
            this.f119727f = c2789o3;
            this.f119728g = function0;
            this.f119729h = c29729c0;
            this.f119730i = context;
            this.f119731j = function02;
            this.f119732k = i14;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            b bVar = new b(this.f119727f, this.f119728g, this.f119729h, this.f119730i, this.f119731j, this.f119732k, continuation);
            bVar.f119726e = obj;
            return bVar;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            C23268a.m68194g();
            if (this.f119725d != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m122984b(obj);
            InterfaceC84103o0 interfaceC84103o0 = (InterfaceC84103o0) this.f119726e;
            C84086k.m264625d(interfaceC84103o0, null, null, new a(this.f119727f, this.f119728g, this.f119729h, this.f119730i, this.f119731j, null), 3, null);
            C84086k.m264625d(interfaceC84103o0, null, null, new C89756b(this.f119729h, this.f119732k, this.f119727f, null), 3, null);
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((b) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: LodgingPropertySwipeReveal.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.lodging.propertyListing.comparable.LodgingPropertySwipeRevealKt$LodgingCompareDraggableCard$peekOffset$1$1$1", m123675f = "LodgingPropertySwipeReveal.kt", m123676l = {306}, m123677m = "invokeSuspend")
    /* renamed from: hd2.l$c */
    public static final class c extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f119751d;

        /* renamed from: e */
        public final /* synthetic */ C29729c0 f119752e;

        /* renamed from: f */
        public final /* synthetic */ Context f119753f;

        /* renamed from: g */
        public final /* synthetic */ InterfaceC53449i1<Boolean> f119754g;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(C29729c0 c29729c0, Context context, InterfaceC53449i1<Boolean> interfaceC53449i1, Continuation<? super c> continuation) {
            super(2, continuation);
            this.f119752e = c29729c0;
            this.f119753f = context;
            this.f119754g = interfaceC53449i1;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new c(this.f119752e, this.f119753f, this.f119754g, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object objM68194g = C23268a.m68194g();
            int i14 = this.f119751d;
            if (i14 == 0) {
                ResultKt.m122984b(obj);
                this.f119751d = 1;
                if (C84143y0.m264760b(1000L, this) == objM68194g) {
                    return objM68194g;
                }
            } else {
                if (i14 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.m122984b(obj);
            }
            C31853l.m94509o(this.f119754g, false);
            this.f119752e.getOnboardingController().m88792b(this.f119753f);
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((c) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: LodgingPropertySwipeReveal.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: hd2.l$d */
    public static final class d implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ boolean f119755d;

        /* renamed from: e */
        public final /* synthetic */ Context f119756e;

        /* renamed from: f */
        public final /* synthetic */ boolean f119757f;

        /* renamed from: g */
        public final /* synthetic */ float f119758g;

        public d(boolean z14, Context context, boolean z15, float f14) {
            this.f119755d = z14;
            this.f119756e = context;
            this.f119757f = z15;
            this.f119758g = f14;
        }

        /* renamed from: h */
        public static final Unit m94526h(boolean z14, Context context, InterfaceC77038w clearAndSetSemantics) throws Resources.NotFoundException {
            String string;
            Intrinsics.checkNotNullParameter(clearAndSetSemantics, "$this$clearAndSetSemantics");
            if (z14) {
                string = context.getResources().getString(C9324R.string.lodging_compare_checkbox_unselect);
                Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            } else {
                if (z14) {
                    throw new NoWhenBranchMatchedException();
                }
                string = context.getResources().getString(C9324R.string.lodging_compare);
                Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            }
            C77035t.m241632d0(clearAndSetSemantics, string);
            C77035t.m241654o0(clearAndSetSemantics, C77024i.INSTANCE.m241445a());
            return Unit.f159932a;
        }

        /* renamed from: g */
        public final void m94527g(InterfaceC3048a interfaceC3048a, int i14) throws Resources.NotFoundException {
            if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1791130000, i14, -1, "com.eg.shareduicomponents.lodging.propertyListing.comparable.SwipeCompare.<anonymous> (LodgingPropertySwipeReveal.kt:135)");
            }
            final boolean z14 = this.f119755d;
            final Context context = this.f119756e;
            boolean z15 = this.f119757f;
            float f14 = this.f119758g;
            Modifier.Companion companion = Modifier.INSTANCE;
            C2008g c2008g = C2008g.f10113a;
            C2008g.e eVarM7426g = c2008g.m7426g();
            InterfaceC3070c.Companion companion2 = InterfaceC3070c.INSTANCE;
            InterfaceC3321k0 interfaceC3321k0M7537b = C2032n1.m7537b(eVarM7426g, companion2.m12809l(), interfaceC3048a, 0);
            int iM167445a = C53447i.m167445a(interfaceC3048a, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048a.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048a, companion);
            InterfaceC3377c.Companion companion3 = InterfaceC3377c.INSTANCE;
            Function0<InterfaceC3377c> function0M14357a = companion3.m14357a();
            if (interfaceC3048a.mo12178E() == null) {
                C53447i.m167447c();
            }
            interfaceC3048a.mo12250n();
            if (interfaceC3048a.getInserting()) {
                interfaceC3048a.mo12213V(function0M14357a);
            } else {
                interfaceC3048a.mo12241j();
            }
            InterfaceC3048a interfaceC3048aM167455a = C53451i3.m167455a(interfaceC3048a);
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7537b, companion3.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, companion3.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b = companion3.m14358b();
            if (interfaceC3048aM167455a.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
                interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
                interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
            }
            C53451i3.m167457c(interfaceC3048aM167455a, modifierM12883f, companion3.m14362f());
            C2038p1 c2038p1 = C2038p1.f10238a;
            C18518c c18518c = C18518c.f60317a;
            int i15 = C18518c.f60318b;
            C18452r.m46347a(C2043r1.m7557A(C2043r1.m7569d(C1998d1.m7350m(companion, 0.0f, c18518c.m48215N4(interfaceC3048a, i15), 1, null), 0.0f, 1, null), c18518c.m48396k4(interfaceC3048a, i15)), interfaceC3048a, 0);
            Modifier modifierM6778d = C1882e.m6778d(C2043r1.m7571f(companion, 0.0f, 1, null), Color.INSTANCE.m13137g(), null, 2, null);
            interfaceC3048a.mo12271u(1636975400);
            boolean zMo12274v = interfaceC3048a.mo12274v(z14) | interfaceC3048a.mo12203Q(context);
            Object objMo12199O = interfaceC3048a.mo12199O();
            if (zMo12274v || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new Function1() { // from class: hd2.n
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return C31853l.d.m94526h(z14, context, (InterfaceC77038w) obj);
                    }
                };
                interfaceC3048a.mo12187I(objMo12199O);
            }
            interfaceC3048a.mo12262r();
            Modifier modifierM241495c = C77028m.m241495c(modifierM6778d, (Function1) objMo12199O);
            InterfaceC3321k0 interfaceC3321k0M7539a = C2036p.m7539a(c2008g.m7421b(), companion2.m12804g(), interfaceC3048a, 54);
            int iM167445a2 = C53447i.m167445a(interfaceC3048a, 0);
            InterfaceC53486r interfaceC53486rMo12239i2 = interfaceC3048a.mo12239i();
            Modifier modifierM12883f2 = C3093f.m12883f(interfaceC3048a, modifierM241495c);
            Function0<InterfaceC3377c> function0M14357a2 = companion3.m14357a();
            if (interfaceC3048a.mo12178E() == null) {
                C53447i.m167447c();
            }
            interfaceC3048a.mo12250n();
            if (interfaceC3048a.getInserting()) {
                interfaceC3048a.mo12213V(function0M14357a2);
            } else {
                interfaceC3048a.mo12241j();
            }
            InterfaceC3048a interfaceC3048aM167455a2 = C53451i3.m167455a(interfaceC3048a);
            C53451i3.m167457c(interfaceC3048aM167455a2, interfaceC3321k0M7539a, companion3.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a2, interfaceC53486rMo12239i2, companion3.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b2 = companion3.m14358b();
            if (interfaceC3048aM167455a2.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a2.mo12199O(), Integer.valueOf(iM167445a2))) {
                interfaceC3048aM167455a2.mo12187I(Integer.valueOf(iM167445a2));
                interfaceC3048aM167455a2.mo12235g(Integer.valueOf(iM167445a2), function2M14358b2);
            }
            C53451i3.m167457c(interfaceC3048aM167455a2, modifierM12883f2, companion3.m14362f());
            C2044s c2044s = C2044s.f10280a;
            C31853l.m94515u(z14, z15, f14, interfaceC3048a, 0);
            interfaceC3048a.mo12244l();
            interfaceC3048a.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) throws Resources.NotFoundException {
            m94527g(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* compiled from: LodgingPropertySwipeReveal.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: hd2.l$e */
    public static final class e implements Function3<InterfaceC2006f1, InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ boolean f119759d;

        /* renamed from: e */
        public final /* synthetic */ Context f119760e;

        /* renamed from: f */
        public final /* synthetic */ boolean f119761f;

        /* renamed from: g */
        public final /* synthetic */ float f119762g;

        public e(boolean z14, Context context, boolean z15, float f14) {
            this.f119759d = z14;
            this.f119760e = context;
            this.f119761f = z15;
            this.f119762g = f14;
        }

        /* renamed from: h */
        public static final Unit m94529h(boolean z14, Context context, InterfaceC77038w clearAndSetSemantics) throws Resources.NotFoundException {
            String string;
            Intrinsics.checkNotNullParameter(clearAndSetSemantics, "$this$clearAndSetSemantics");
            if (z14) {
                string = context.getResources().getString(C9324R.string.lodging_compare_checkbox_unselect);
                Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            } else {
                if (z14) {
                    throw new NoWhenBranchMatchedException();
                }
                string = context.getResources().getString(C9324R.string.lodging_compare);
                Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            }
            C77035t.m241632d0(clearAndSetSemantics, string);
            C77035t.m241654o0(clearAndSetSemantics, C77024i.INSTANCE.m241445a());
            return Unit.f159932a;
        }

        /* renamed from: g */
        public final void m94530g(InterfaceC2006f1 it, InterfaceC3048a interfaceC3048a, int i14) throws Resources.NotFoundException {
            Intrinsics.checkNotNullParameter(it, "it");
            if ((i14 & 17) == 16 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(-102408447, i14, -1, "com.eg.shareduicomponents.lodging.propertyListing.comparable.SwipeCompare.<anonymous> (LodgingPropertySwipeReveal.kt:186)");
            }
            Modifier modifierM6778d = C1882e.m6778d(C1998d1.m7348k(C3080h.m12843a(C2043r1.m7571f(Modifier.INSTANCE, 0.0f, 1, null), C18436j.m46035y(interfaceC3048a, 0)), C18518c.f60317a.m48112A5(interfaceC3048a, C18518c.f60318b)), Color.INSTANCE.m13137g(), null, 2, null);
            interfaceC3048a.mo12271u(1425616657);
            boolean zMo12274v = interfaceC3048a.mo12274v(this.f119759d) | interfaceC3048a.mo12203Q(this.f119760e);
            final boolean z14 = this.f119759d;
            final Context context = this.f119760e;
            Object objMo12199O = interfaceC3048a.mo12199O();
            if (zMo12274v || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new Function1() { // from class: hd2.o
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return C31853l.e.m94529h(z14, context, (InterfaceC77038w) obj);
                    }
                };
                interfaceC3048a.mo12187I(objMo12199O);
            }
            interfaceC3048a.mo12262r();
            Modifier modifierM241495c = C77028m.m241495c(modifierM6778d, (Function1) objMo12199O);
            C2008g.f fVarM7421b = C2008g.f10113a.m7421b();
            InterfaceC3070c.b bVarM12804g = InterfaceC3070c.INSTANCE.m12804g();
            boolean z15 = this.f119759d;
            boolean z16 = this.f119761f;
            float f14 = this.f119762g;
            InterfaceC3321k0 interfaceC3321k0M7539a = C2036p.m7539a(fVarM7421b, bVarM12804g, interfaceC3048a, 54);
            int iM167445a = C53447i.m167445a(interfaceC3048a, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048a.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048a, modifierM241495c);
            InterfaceC3377c.Companion companion = InterfaceC3377c.INSTANCE;
            Function0<InterfaceC3377c> function0M14357a = companion.m14357a();
            if (interfaceC3048a.mo12178E() == null) {
                C53447i.m167447c();
            }
            interfaceC3048a.mo12250n();
            if (interfaceC3048a.getInserting()) {
                interfaceC3048a.mo12213V(function0M14357a);
            } else {
                interfaceC3048a.mo12241j();
            }
            InterfaceC3048a interfaceC3048aM167455a = C53451i3.m167455a(interfaceC3048a);
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7539a, companion.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, companion.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b = companion.m14358b();
            if (interfaceC3048aM167455a.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
                interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
                interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
            }
            C53451i3.m167457c(interfaceC3048aM167455a, modifierM12883f, companion.m14362f());
            C2044s c2044s = C2044s.f10280a;
            C31853l.m94515u(z15, z16, f14, interfaceC3048a, 0);
            interfaceC3048a.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC2006f1 interfaceC2006f1, InterfaceC3048a interfaceC3048a, Integer num) throws Resources.NotFoundException {
            m94530g(interfaceC2006f1, interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:101:0x01b4  */
    /* JADX WARN: Removed duplicated region for block: B:105:0x01be  */
    /* JADX WARN: Removed duplicated region for block: B:107:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:46:0x0092  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x0095  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x00ab  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x00ad  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x00c3  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x00c7  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x00e1  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x00ee  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x00f1  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x00f8  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x0135  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x0141  */
    /* JADX WARN: Removed duplicated region for block: B:93:0x0145  */
    /* JADX WARN: Removed duplicated region for block: B:98:0x0172  */
    /* renamed from: k */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m94505k(final float r17, @org.jetbrains.annotations.NotNull final androidx.compose.p019ui.Modifier r18, @org.jetbrains.annotations.NotNull final java.lang.String r19, final boolean r20, @org.jetbrains.annotations.NotNull final ge2.C29729c0 r21, @org.jetbrains.annotations.NotNull final kotlin.jvm.functions.Function0<kotlin.Unit> r22, boolean r23, androidx.compose.runtime.InterfaceC3048a r24, final int r25, final int r26) {
        /*
            Method dump skipped, instructions count: 467
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: hd2.C31853l.m94505k(float, androidx.compose.ui.Modifier, java.lang.String, boolean, ge2.c0, kotlin.jvm.functions.Function0, boolean, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: l */
    public static final Unit m94506l(float f14, Modifier modifier, String str, boolean z14, C29729c0 c29729c0, Function0 function0, boolean z15, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m94505k(f14, modifier, str, z14, c29729c0, function0, z15, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* renamed from: m */
    public static final void m94507m(@NotNull final C29729c0 c29729c0, final int i14, final int i15, @NotNull final Function0<Unit> onExpand, @NotNull final Function0<Unit> onCollapse, @NotNull final Function2<? super InterfaceC3048a, ? super Integer, Unit> lodgingListItem, @NotNull final C2789o3<EnumC31842a> draggableCardState, List<CustomAccessibilityAction> list, InterfaceC3048a interfaceC3048a, final int i16, final int i17) {
        int i18;
        List<CustomAccessibilityAction> listM123527n;
        int i19;
        int i24;
        long jM134819a;
        final Context context;
        Object obj;
        int i25;
        InterfaceC3048a interfaceC3048a2;
        int i26;
        final List<CustomAccessibilityAction> list2;
        C29729c0 compareViewModel = c29729c0;
        Intrinsics.checkNotNullParameter(compareViewModel, "compareViewModel");
        Intrinsics.checkNotNullParameter(onExpand, "onExpand");
        Intrinsics.checkNotNullParameter(onCollapse, "onCollapse");
        Intrinsics.checkNotNullParameter(lodgingListItem, "lodgingListItem");
        Intrinsics.checkNotNullParameter(draggableCardState, "draggableCardState");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(56488186);
        if ((i17 & 1) != 0) {
            i18 = i16 | 6;
        } else if ((i16 & 6) == 0) {
            i18 = (interfaceC3048aMo12172C.mo12268t(compareViewModel) ? 4 : 2) | i16;
        } else {
            i18 = i16;
        }
        if ((i17 & 2) != 0) {
            i18 |= 48;
        } else if ((i16 & 48) == 0) {
            i18 |= interfaceC3048aMo12172C.mo12283y(i14) ? 32 : 16;
        }
        if ((i17 & 4) != 0) {
            i18 |= 384;
        } else if ((i16 & 384) == 0) {
            i18 |= interfaceC3048aMo12172C.mo12283y(i15) ? 256 : 128;
        }
        if ((i17 & 8) != 0) {
            i18 |= 3072;
        } else if ((i16 & 3072) == 0) {
            i18 |= interfaceC3048aMo12172C.mo12203Q(onExpand) ? 2048 : 1024;
        }
        if ((i17 & 16) != 0) {
            i18 |= 24576;
        } else if ((i16 & 24576) == 0) {
            i18 |= interfaceC3048aMo12172C.mo12203Q(onCollapse) ? Http2.INITIAL_MAX_FRAME_SIZE : Segment.SIZE;
        }
        if ((i17 & 32) != 0) {
            i18 |= 196608;
        } else if ((i16 & 196608) == 0) {
            i18 |= interfaceC3048aMo12172C.mo12203Q(lodgingListItem) ? 131072 : 65536;
        }
        if ((i17 & 64) != 0) {
            i18 |= 1572864;
        } else if ((i16 & 1572864) == 0) {
            i18 |= interfaceC3048aMo12172C.mo12268t(draggableCardState) ? Constants.DEFAULT_MAX_CACHE_SIZE : 524288;
        }
        int i27 = i17 & 128;
        if (i27 != 0) {
            i18 |= 12582912;
            listM123527n = list;
        } else {
            listM123527n = list;
            if ((i16 & 12582912) == 0) {
                i18 |= interfaceC3048aMo12172C.mo12203Q(listM123527n) ? 8388608 : 4194304;
            }
        }
        if ((i18 & 4793491) == 4793490 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            interfaceC3048a2 = interfaceC3048aMo12172C;
            list2 = listM123527n;
        } else {
            if (i27 != 0) {
                listM123527n = C41063f.m123527n();
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(56488186, i18, -1, "com.eg.shareduicomponents.lodging.propertyListing.comparable.LodgingCompareDraggableCard (LodgingPropertySwipeReveal.kt:268)");
            }
            Context context2 = (Context) interfaceC3048aMo12172C.mo12231e(AndroidCompositionLocals_androidKt.m14820g());
            Integer num = (Integer) C77246a.m242495c(compareViewModel.m88652K3(), null, null, null, interfaceC3048aMo12172C, 0, 7).getValue();
            boolean z14 = num != null && num.intValue() == i14;
            interfaceC3048aMo12172C.mo12271u(-1287400045);
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            InterfaceC3048a.Companion companion = InterfaceC3048a.INSTANCE;
            if (objMo12199O == companion.m12453a()) {
                objMo12199O = C53513x2.m167685f(Boolean.FALSE, null, 2, null);
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            final InterfaceC53449i1 interfaceC53449i1 = (InterfaceC53449i1) objMo12199O;
            interfaceC3048aMo12172C.mo12262r();
            if (compareViewModel.getOnboardingController().m88793c() > 0) {
                m94509o(interfaceC53449i1, c29729c0.m88656O3(i14) && !z14);
            }
            Object objMo12199O2 = interfaceC3048aMo12172C.mo12199O();
            if (objMo12199O2 == companion.m12453a()) {
                C53498u c53498u = new C53498u(C90423g0.m167431k(EmptyCoroutineContext.f160155d, interfaceC3048aMo12172C));
                interfaceC3048aMo12172C.mo12187I(c53498u);
                objMo12199O2 = c53498u;
            }
            final InterfaceC84103o0 coroutineScope = ((C53498u) objMo12199O2).getCoroutineScope();
            interfaceC3048aMo12172C.mo12271u(-1287392097);
            Object objMo12199O3 = interfaceC3048aMo12172C.mo12199O();
            if (objMo12199O3 == companion.m12453a()) {
                i19 = i18;
                objMo12199O3 = C53513x2.m167685f(Boolean.FALSE, null, 2, null);
                interfaceC3048aMo12172C.mo12187I(objMo12199O3);
            } else {
                i19 = i18;
            }
            final InterfaceC53449i1 interfaceC53449i12 = (InterfaceC53449i1) objMo12199O3;
            interfaceC3048aMo12172C.mo12262r();
            interfaceC3048aMo12172C.mo12271u(-1287390421);
            if (m94508n(interfaceC53449i1)) {
                Boolean bool = Boolean.TRUE;
                interfaceC3048aMo12172C.mo12271u(-1287389094);
                Object objMo12199O4 = interfaceC3048aMo12172C.mo12199O();
                if (objMo12199O4 == companion.m12453a()) {
                    objMo12199O4 = new a(interfaceC53449i12, null);
                    interfaceC3048aMo12172C.mo12187I(objMo12199O4);
                }
                interfaceC3048aMo12172C.mo12262r();
                C90423g0.m167427g(bool, (Function2) objMo12199O4, interfaceC3048aMo12172C, 6);
            }
            interfaceC3048aMo12172C.mo12262r();
            if (((Boolean) interfaceC53449i12.getValue()).booleanValue()) {
                i24 = 0;
                jM134819a = C42766o.m134819a(i15, 0);
            } else {
                i24 = 0;
                jM134819a = C42766o.m134819a(0, 0);
            }
            final List<CustomAccessibilityAction> list3 = listM123527n;
            C76969y1 c76969y1M240974n = C76914j.m240974n(1000, i24, null, 6, null);
            interfaceC3048aMo12172C.mo12271u(-1287377320);
            int i28 = i19 & 14;
            boolean zMo12203Q = interfaceC3048aMo12172C.mo12203Q(coroutineScope) | (i28 == 4) | interfaceC3048aMo12172C.mo12203Q(context2);
            Object objMo12199O5 = interfaceC3048aMo12172C.mo12199O();
            if (zMo12203Q || objMo12199O5 == companion.m12453a()) {
                context = context2;
                i25 = i28;
                obj = new Function1() { // from class: hd2.d
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj2) {
                        return C31853l.m94510p(interfaceC53449i12, coroutineScope, c29729c0, context, interfaceC53449i1, (C42765n) obj2);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(obj);
            } else {
                context = context2;
                obj = objMo12199O5;
                i25 = i28;
            }
            interfaceC3048aMo12172C.mo12262r();
            int i29 = i25;
            int i34 = i19;
            final InterfaceC53426d3<C42765n> interfaceC53426d3M240892f = C76886c.m240892f(jM134819a, c76969y1M240974n, null, (Function1) obj, interfaceC3048aMo12172C, 48, 4);
            interfaceC3048a2 = interfaceC3048aMo12172C;
            Modifier modifierM7561E = C2043r1.m7561E(C2043r1.m7573h(Modifier.INSTANCE, 0.0f, 1, null), null, false, 3, null);
            interfaceC3048a2.mo12271u(-1287355885);
            boolean zMo12203Q2 = interfaceC3048a2.mo12203Q(list3);
            Object objMo12199O6 = interfaceC3048a2.mo12199O();
            if (zMo12203Q2 || objMo12199O6 == companion.m12453a()) {
                objMo12199O6 = new Function1() { // from class: hd2.e
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj2) {
                        return C31853l.m94511q(list3, (InterfaceC77038w) obj2);
                    }
                };
                interfaceC3048a2.mo12187I(objMo12199O6);
            }
            interfaceC3048a2.mo12262r();
            Modifier modifierM241497e = C77028m.m241497e(modifierM7561E, false, (Function1) objMo12199O6);
            interfaceC3048a2.mo12271u(-1287353115);
            int i35 = 3670016 & i34;
            boolean zMo12268t = interfaceC3048a2.mo12268t(interfaceC53426d3M240892f) | (i35 == 1048576);
            Object objMo12199O7 = interfaceC3048a2.mo12199O();
            if (zMo12268t || objMo12199O7 == companion.m12453a()) {
                objMo12199O7 = new Function1() { // from class: hd2.f
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj2) {
                        return C31853l.m94512r(interfaceC53426d3M240892f, draggableCardState, interfaceC53449i1, (InterfaceC42755d) obj2);
                    }
                };
                interfaceC3048a2.mo12187I(objMo12199O7);
            }
            interfaceC3048a2.mo12262r();
            Modifier modifierM7642c = C2066z0.m7642c(modifierM241497e, (Function1) objMo12199O7);
            InterfaceC3321k0 interfaceC3321k0M7207h = BoxKt.m7207h(InterfaceC3070c.INSTANCE.m12812o(), false);
            int iM167445a = C53447i.m167445a(interfaceC3048a2, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048a2.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048a2, modifierM7642c);
            InterfaceC3377c.Companion companion2 = InterfaceC3377c.INSTANCE;
            Function0<InterfaceC3377c> function0M14357a = companion2.m14357a();
            if (interfaceC3048a2.mo12178E() == null) {
                C53447i.m167447c();
            }
            interfaceC3048a2.mo12250n();
            if (interfaceC3048a2.getInserting()) {
                interfaceC3048a2.mo12213V(function0M14357a);
            } else {
                interfaceC3048a2.mo12241j();
            }
            InterfaceC3048a interfaceC3048aM167455a = C53451i3.m167455a(interfaceC3048a2);
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7207h, companion2.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, companion2.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b = companion2.m14358b();
            if (interfaceC3048aM167455a.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
                interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
                interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
            }
            C53451i3.m167457c(interfaceC3048aM167455a, modifierM12883f, companion2.m14362f());
            C2024l c2024l = C2024l.f10204a;
            lodgingListItem.invoke(interfaceC3048a2, Integer.valueOf((i34 >> 15) & 14));
            interfaceC3048a2.mo12244l();
            interfaceC3048a2.mo12271u(-1287343633);
            boolean zMo12203Q3 = (i35 == 1048576) | ((57344 & i34) == 16384) | (i29 == 4) | interfaceC3048a2.mo12203Q(context) | ((i34 & 7168) == 2048) | ((i34 & 112) == 32);
            Object objMo12199O8 = interfaceC3048a2.mo12199O();
            if (zMo12203Q3 || objMo12199O8 == companion.m12453a()) {
                compareViewModel = c29729c0;
                i26 = i29;
                b bVar = new b(draggableCardState, onCollapse, compareViewModel, context, onExpand, i14, null);
                interfaceC3048a2.mo12187I(bVar);
                objMo12199O8 = bVar;
            } else {
                compareViewModel = c29729c0;
                i26 = i29;
            }
            interfaceC3048a2.mo12262r();
            C90423g0.m167427g(compareViewModel, (Function2) objMo12199O8, interfaceC3048a2, i26);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
            list2 = list3;
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048a2.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            final C29729c0 c29729c02 = compareViewModel;
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: hd2.g
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj2, Object obj3) {
                    return C31853l.m94513s(c29729c02, i14, i15, onExpand, onCollapse, lodgingListItem, draggableCardState, list2, i16, i17, (InterfaceC3048a) obj2, ((Integer) obj3).intValue());
                }
            });
        }
    }

    /* renamed from: n */
    public static final boolean m94508n(InterfaceC53449i1<Boolean> interfaceC53449i1) {
        return interfaceC53449i1.getValue().booleanValue();
    }

    /* renamed from: o */
    public static final void m94509o(InterfaceC53449i1<Boolean> interfaceC53449i1, boolean z14) {
        interfaceC53449i1.setValue(Boolean.valueOf(z14));
    }

    /* renamed from: p */
    public static final Unit m94510p(InterfaceC53449i1 interfaceC53449i1, InterfaceC84103o0 interfaceC84103o0, C29729c0 c29729c0, Context context, InterfaceC53449i1 interfaceC53449i12, C42765n c42765n) {
        if (((Boolean) interfaceC53449i1.getValue()).booleanValue()) {
            interfaceC53449i1.setValue(Boolean.FALSE);
            C84086k.m264625d(interfaceC84103o0, null, null, new c(c29729c0, context, interfaceC53449i12, null), 3, null);
        }
        return Unit.f159932a;
    }

    /* renamed from: q */
    public static final Unit m94511q(List list, InterfaceC77038w semantics) {
        Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
        C77035t.m241634e0(semantics, list);
        return Unit.f159932a;
    }

    /* renamed from: r */
    public static final C42765n m94512r(InterfaceC53426d3 interfaceC53426d3, C2789o3 c2789o3, InterfaceC53449i1 interfaceC53449i1, InterfaceC42755d offset) {
        Intrinsics.checkNotNullParameter(offset, "$this$offset");
        return C42765n.m134802b(m94508n(interfaceC53449i1) ? ((C42765n) interfaceC53426d3.getValue()).getPackedValue() : C42766o.m134819a(C38171b.m114355d(c2789o3.m11074s().getValue().floatValue()), 0));
    }

    /* renamed from: s */
    public static final Unit m94513s(C29729c0 c29729c0, int i14, int i15, Function0 function0, Function0 function02, Function2 function2, C2789o3 c2789o3, List list, int i16, int i17, InterfaceC3048a interfaceC3048a, int i18) {
        m94507m(c29729c0, i14, i15, function0, function02, function2, c2789o3, list, interfaceC3048a, C53512x1.m167679a(i16 | 1), i17);
        return Unit.f159932a;
    }

    /* JADX WARN: Removed duplicated region for block: B:109:0x01af  */
    /* JADX WARN: Removed duplicated region for block: B:125:0x022f  */
    /* JADX WARN: Removed duplicated region for block: B:129:0x0239  */
    /* JADX WARN: Removed duplicated region for block: B:131:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0049  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x004c  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0060  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0063  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x0077  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x007a  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x0090  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x0094  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x00ae  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x00bd  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x00bf  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x00df  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x00e6  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x010d  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x0110  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x0114  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x0117  */
    /* JADX WARN: Removed duplicated region for block: B:95:0x0121  */
    /* renamed from: t */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m94514t(final float r27, final ge2.C29729c0 r28, final boolean r29, final boolean r30, final boolean r31, kotlin.jvm.functions.Function0<kotlin.Unit> r32, androidx.compose.runtime.InterfaceC3048a r33, final int r34, final int r35) throws android.content.res.Resources.NotFoundException {
        /*
            Method dump skipped, instructions count: 586
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: hd2.C31853l.m94514t(float, ge2.c0, boolean, boolean, boolean, kotlin.jvm.functions.Function0, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: u */
    public static final void m94515u(final boolean z14, final boolean z15, final float f14, InterfaceC3048a interfaceC3048a, final int i14) throws Resources.NotFoundException {
        int i15;
        String strM223057b;
        int i16;
        InterfaceC3048a interfaceC3048a2;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(1440441349);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12274v(z14) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12274v(z15) ? 32 : 16;
        }
        if ((i14 & 384) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12277w(f14) ? 256 : 128;
        }
        if ((i15 & 147) == 146 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            interfaceC3048a2 = interfaceC3048aMo12172C;
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(1440441349, i15, -1, "com.eg.shareduicomponents.lodging.propertyListing.comparable.SwipeCompareContent (LodgingPropertySwipeReveal.kt:217)");
            }
            long jM47261U6 = C18516a.f60310a.m47261U6(interfaceC3048aMo12172C, C18516a.f60311b);
            if (!z15) {
                jM47261U6 = Color.m13120n(jM47261U6, f14, 0.0f, 0.0f, 0.0f, 14, null);
            }
            long j14 = jM47261U6;
            Modifier modifierM15206a = C3519q2.m15206a(C1998d1.m7348k(Modifier.INSTANCE, C18518c.f60317a.m48120B5(interfaceC3048aMo12172C, C18518c.f60318b)), "Swipe Compare Icon");
            if (z14) {
                interfaceC3048aMo12172C.mo12271u(-1281339547);
                strM223057b = C71330i.m223057b(C9324R.string.lodging_compare_checkbox_unselect, interfaceC3048aMo12172C, 0);
                i16 = C18515R.drawable.icon__check_circle;
                interfaceC3048aMo12172C.mo12262r();
            } else {
                interfaceC3048aMo12172C.mo12271u(-1281189383);
                strM223057b = C71330i.m223057b(C9324R.string.lodging_compare, interfaceC3048aMo12172C, 0);
                i16 = C18515R.drawable.icon__swap_horiz;
                interfaceC3048aMo12172C.mo12262r();
            }
            C18470y.m46503d(i16, EnumC59867a.f237977h, modifierM15206a, null, j14, interfaceC3048aMo12172C, 48, 8);
            AbstractC7402n abstractC7402nM63398a = C21573d.m63398a();
            interfaceC3048a2 = interfaceC3048aMo12172C;
            C2711a4.m10603b(strM223057b, null, j14, C18519d.f60319a.m48523e(interfaceC3048aMo12172C, C18519d.f60320b), null, FontWeight.INSTANCE.m31077c(), abstractC7402nM63398a, 0L, null, null, 0L, 0, false, 0, 0, null, null, interfaceC3048a2, 196608, 0, 130962);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048a2.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: hd2.b
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C31853l.m94516v(z14, z15, f14, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: v */
    public static final Unit m94516v(boolean z14, boolean z15, float f14, int i14, InterfaceC3048a interfaceC3048a, int i15) throws Resources.NotFoundException {
        m94515u(z14, z15, f14, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: w */
    public static final Unit m94517w() {
        return Unit.f159932a;
    }

    /* renamed from: x */
    public static final Unit m94518x(boolean z14, Function0 function0) {
        if (z14) {
            function0.invoke();
        }
        return Unit.f159932a;
    }

    /* renamed from: y */
    public static final Unit m94519y(boolean z14, Function0 function0) {
        if (z14) {
            function0.invoke();
        }
        return Unit.f159932a;
    }

    /* renamed from: z */
    public static final Unit m94520z(float f14, C29729c0 c29729c0, boolean z14, boolean z15, boolean z16, Function0 function0, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) throws Resources.NotFoundException {
        m94514t(f14, c29729c0, z14, z15, z16, function0, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }
}
