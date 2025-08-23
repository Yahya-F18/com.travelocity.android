package androidx.compose.material3;

import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.layout.AbstractC3298c1;
import androidx.compose.p019ui.layout.InterfaceC3318j0;
import androidx.compose.p019ui.layout.InterfaceC3324l0;
import androidx.compose.p019ui.layout.InterfaceC3327m0;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import du3.C23268a;
import java.util.List;
import kotlin.C76878a;
import kotlin.C76885b2;
import kotlin.C76926m;
import kotlin.InterfaceC53426d3;
import kotlin.InterfaceC76910i;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import p396l2.C42753b;
import p396l2.C42759h;
import p396l2.EnumC42771t;
import p501p1.InterfaceC59308x;
import xv3.C84086k;
import xv3.InterfaceC84103o0;

/* compiled from: TabRow.kt */
@Metadata(m122959d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0015\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u000b\b\u0000\u0018\u00002\u00020\u00012\u00020\u0002B+\u0012\u0012\u0010\u0006\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\u00040\u0003\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u000b\u0010\fJ&\u0010\u0015\u001a\u00020\u0012*\u00020\r2\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0011\u001a\u00020\u0010H\u0016ø\u0001\u0000¢\u0006\u0004\b\u0013\u0010\u0014R.\u0010\u0006\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\u00040\u00038\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019\"\u0004\b\u001a\u0010\u001bR\"\u0010\b\u001a\u00020\u00078\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u001e\u0010\u001f\"\u0004\b \u0010!R\"\u0010\n\u001a\u00020\t8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\"\u0010#\u001a\u0004\b$\u0010%\"\u0004\b&\u0010'R$\u0010-\u001a\u0010\u0012\u0004\u0012\u00020)\u0012\u0004\u0012\u00020*\u0018\u00010(8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b+\u0010,R$\u0010/\u001a\u0010\u0012\u0004\u0012\u00020)\u0012\u0004\u0012\u00020*\u0018\u00010(8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b.\u0010,R\u001e\u00102\u001a\u0004\u0018\u00010)8\u0002@\u0002X\u0082\u000eø\u0001\u0000ø\u0001\u0001¢\u0006\u0006\n\u0004\b0\u00101R\u001e\u00104\u001a\u0004\u0018\u00010)8\u0002@\u0002X\u0082\u000eø\u0001\u0000ø\u0001\u0001¢\u0006\u0006\n\u0004\b3\u00101\u0082\u0002\u000b\n\u0005\b¡\u001e0\u0001\n\u0002\b!¨\u00065"}, m122960d2 = {"Landroidx/compose/material3/k1;", "Landroidx/compose/ui/Modifier$a;", "Lp1/x;", "Ln0/d3;", "", "Landroidx/compose/material3/l1;", "tabPositionsState", "", "selectedTabIndex", "", "followContentSize", "<init>", "(Ln0/d3;IZ)V", "Landroidx/compose/ui/layout/m0;", "Landroidx/compose/ui/layout/j0;", "measurable", "Ll2/b;", "constraints", "Landroidx/compose/ui/layout/l0;", "measure-3p2s80s", "(Landroidx/compose/ui/layout/m0;Landroidx/compose/ui/layout/j0;J)Landroidx/compose/ui/layout/l0;", "measure", "d", "Ln0/d3;", "getTabPositionsState", "()Ln0/d3;", "J1", "(Ln0/d3;)V", "e", "I", "getSelectedTabIndex", "()I", "I1", "(I)V", PhoneLaunchActivity.TAG, "Z", "getFollowContentSize", "()Z", "H1", "(Z)V", "Lv/a;", "Ll2/h;", "Lv/m;", "g", "Lv/a;", "offsetAnimatable", "h", "widthAnimatable", "i", "Ll2/h;", "initialOffset", "j", "initialWidth", "material3_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: androidx.compose.material3.k1 */
/* loaded from: classes.dex */
public final class C2974k1 extends Modifier.AbstractC3066a implements InterfaceC59308x {

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public InterfaceC53426d3<? extends List<TabPosition>> tabPositionsState;

    /* renamed from: e, reason: from kotlin metadata */
    public int selectedTabIndex;

    /* renamed from: f, reason: from kotlin metadata */
    public boolean followContentSize;

    /* renamed from: g, reason: from kotlin metadata */
    public C76878a<C42759h, C76926m> offsetAnimatable;

    /* renamed from: h, reason: from kotlin metadata */
    public C76878a<C42759h, C76926m> widthAnimatable;

    /* renamed from: i, reason: from kotlin metadata */
    public C42759h initialOffset;

    /* renamed from: j, reason: from kotlin metadata */
    public C42759h initialWidth;

    /* compiled from: TabRow.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {1, 8, 0})
    @DebugMetadata(m123674c = "androidx.compose.material3.TabIndicatorOffsetNode$measure$2", m123675f = "TabRow.kt", m123676l = {901}, m123677m = "invokeSuspend")
    /* renamed from: androidx.compose.material3.k1$b */
    public static final class b extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f17119d;

        /* renamed from: e */
        public final /* synthetic */ C76878a<C42759h, C76926m> f17120e;

        /* renamed from: f */
        public final /* synthetic */ float f17121f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(C76878a<C42759h, C76926m> c76878a, float f14, Continuation<? super b> continuation) {
            super(2, continuation);
            this.f17120e = c76878a;
            this.f17121f = f14;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(Object obj, @NotNull Continuation<?> continuation) {
            return new b(this.f17120e, this.f17121f, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(@NotNull Object obj) {
            Object objM68194g = C23268a.m68194g();
            int i14 = this.f17119d;
            if (i14 == 0) {
                ResultKt.m122984b(obj);
                C76878a<C42759h, C76926m> c76878a = this.f17120e;
                C42759h c42759hM134760k = C42759h.m134760k(this.f17121f);
                InterfaceC76910i interfaceC76910i = C2983n1.f17171c;
                this.f17119d = 1;
                if (C76878a.m240813g(c76878a, c42759hM134760k, interfaceC76910i, null, null, this, 12, null) == objM68194g) {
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
        public final Object invoke(@NotNull InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((b) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: TabRow.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {1, 8, 0})
    @DebugMetadata(m123674c = "androidx.compose.material3.TabIndicatorOffsetNode$measure$3", m123675f = "TabRow.kt", m123676l = {917}, m123677m = "invokeSuspend")
    /* renamed from: androidx.compose.material3.k1$c */
    public static final class c extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f17122d;

        /* renamed from: e */
        public final /* synthetic */ C76878a<C42759h, C76926m> f17123e;

        /* renamed from: f */
        public final /* synthetic */ float f17124f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(C76878a<C42759h, C76926m> c76878a, float f14, Continuation<? super c> continuation) {
            super(2, continuation);
            this.f17123e = c76878a;
            this.f17124f = f14;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(Object obj, @NotNull Continuation<?> continuation) {
            return new c(this.f17123e, this.f17124f, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(@NotNull Object obj) {
            Object objM68194g = C23268a.m68194g();
            int i14 = this.f17122d;
            if (i14 == 0) {
                ResultKt.m122984b(obj);
                C76878a<C42759h, C76926m> c76878a = this.f17123e;
                C42759h c42759hM134760k = C42759h.m134760k(this.f17124f);
                InterfaceC76910i interfaceC76910i = C2983n1.f17171c;
                this.f17122d = 1;
                if (C76878a.m240813g(c76878a, c42759hM134760k, interfaceC76910i, null, null, this, 12, null) == objM68194g) {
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
        public final Object invoke(@NotNull InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((c) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: TabRow.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Landroidx/compose/ui/layout/c1$a;", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Landroidx/compose/ui/layout/c1$a;)V"}, m122961k = 3, m122962mv = {1, 8, 0})
    /* renamed from: androidx.compose.material3.k1$d */
    public static final class d extends Lambda implements Function1<AbstractC3298c1.a, Unit> {

        /* renamed from: d */
        public final /* synthetic */ AbstractC3298c1 f17125d;

        /* renamed from: e */
        public final /* synthetic */ InterfaceC3327m0 f17126e;

        /* renamed from: f */
        public final /* synthetic */ float f17127f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public d(AbstractC3298c1 abstractC3298c1, InterfaceC3327m0 interfaceC3327m0, float f14) {
            super(1);
            this.f17125d = abstractC3298c1;
            this.f17126e = interfaceC3327m0;
            this.f17127f = f14;
        }

        /* renamed from: a */
        public final void m11948a(@NotNull AbstractC3298c1.a aVar) {
            AbstractC3298c1.a.m14004i(aVar, this.f17125d, this.f17126e.mo6757S0(this.f17127f), 0, 0.0f, 4, null);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(AbstractC3298c1.a aVar) {
            m11948a(aVar);
            return Unit.f159932a;
        }
    }

    public C2974k1(@NotNull InterfaceC53426d3<? extends List<TabPosition>> interfaceC53426d3, int i14, boolean z14) {
        this.tabPositionsState = interfaceC53426d3;
        this.selectedTabIndex = i14;
        this.followContentSize = z14;
    }

    /* renamed from: H1 */
    public final void m11944H1(boolean z14) {
        this.followContentSize = z14;
    }

    /* renamed from: I1 */
    public final void m11945I1(int i14) {
        this.selectedTabIndex = i14;
    }

    /* renamed from: J1 */
    public final void m11946J1(@NotNull InterfaceC53426d3<? extends List<TabPosition>> interfaceC53426d3) {
        this.tabPositionsState = interfaceC53426d3;
    }

    @Override // p501p1.InterfaceC59308x
    @NotNull
    /* renamed from: measure-3p2s80s */
    public InterfaceC3324l0 mo279706measure3p2s80s(@NotNull InterfaceC3327m0 interfaceC3327m0, @NotNull InterfaceC3318j0 interfaceC3318j0, long j14) {
        if (this.tabPositionsState.getValue().isEmpty()) {
            return InterfaceC3327m0.m14130T0(interfaceC3327m0, 0, 0, null, a.f17118d, 4, null);
        }
        float contentWidth = this.followContentSize ? this.tabPositionsState.getValue().get(this.selectedTabIndex).getContentWidth() : this.tabPositionsState.getValue().get(this.selectedTabIndex).getWidth();
        if (this.initialWidth != null) {
            C76878a<C42759h, C76926m> c76878a = this.widthAnimatable;
            if (c76878a == null) {
                C42759h c42759h = this.initialWidth;
                Intrinsics.m123812g(c42759h);
                C76878a<C42759h, C76926m> c76878a2 = new C76878a<>(c42759h, C76885b2.m240864g(C42759h.INSTANCE), null, null, 12, null);
                this.widthAnimatable = c76878a2;
                c76878a = c76878a2;
            }
            if (!C42759h.m134764r(contentWidth, c76878a.m240820l().m134769v())) {
                C84086k.m264625d(getCoroutineScope(), null, null, new b(c76878a, contentWidth, null), 3, null);
            }
        } else {
            this.initialWidth = C42759h.m134760k(contentWidth);
        }
        float left = this.tabPositionsState.getValue().get(this.selectedTabIndex).getLeft();
        if (this.initialOffset != null) {
            C76878a<C42759h, C76926m> c76878a3 = this.offsetAnimatable;
            if (c76878a3 == null) {
                C42759h c42759h2 = this.initialOffset;
                Intrinsics.m123812g(c42759h2);
                C76878a<C42759h, C76926m> c76878a4 = new C76878a<>(c42759h2, C76885b2.m240864g(C42759h.INSTANCE), null, null, 12, null);
                this.offsetAnimatable = c76878a4;
                c76878a3 = c76878a4;
            }
            if (!C42759h.m134764r(left, c76878a3.m240820l().m134769v())) {
                C84086k.m264625d(getCoroutineScope(), null, null, new c(c76878a3, left, null), 3, null);
            }
        } else {
            this.initialOffset = C42759h.m134760k(left);
        }
        if (interfaceC3327m0.getLayoutDirection() == EnumC42771t.Ltr) {
            C76878a<C42759h, C76926m> c76878a5 = this.offsetAnimatable;
            if (c76878a5 != null) {
                left = c76878a5.m240822n().m134769v();
            }
        } else {
            C76878a<C42759h, C76926m> c76878a6 = this.offsetAnimatable;
            if (c76878a6 != null) {
                left = c76878a6.m240822n().m134769v();
            }
            left = C42759h.m134762p(-left);
        }
        C76878a<C42759h, C76926m> c76878a7 = this.widthAnimatable;
        if (c76878a7 != null) {
            contentWidth = c76878a7.m240822n().m134769v();
        }
        AbstractC3298c1 abstractC3298c1Mo14089Y0 = interfaceC3318j0.mo14089Y0(C42753b.m134719d(j14, interfaceC3327m0.mo6757S0(contentWidth), interfaceC3327m0.mo6757S0(contentWidth), 0, 0, 12, null));
        return InterfaceC3327m0.m14130T0(interfaceC3327m0, abstractC3298c1Mo14089Y0.getCom.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys.OT_UX_WIDTH java.lang.String(), abstractC3298c1Mo14089Y0.getCom.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys.OT_UX_HEIGHT java.lang.String(), null, new d(abstractC3298c1Mo14089Y0, interfaceC3327m0, left), 4, null);
    }

    /* compiled from: TabRow.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Landroidx/compose/ui/layout/c1$a;", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Landroidx/compose/ui/layout/c1$a;)V"}, m122961k = 3, m122962mv = {1, 8, 0})
    /* renamed from: androidx.compose.material3.k1$a */
    public static final class a extends Lambda implements Function1<AbstractC3298c1.a, Unit> {

        /* renamed from: d */
        public static final a f17118d = new a();

        public a() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(AbstractC3298c1.a aVar) {
            m11947a(aVar);
            return Unit.f159932a;
        }

        /* renamed from: a */
        public final void m11947a(@NotNull AbstractC3298c1.a aVar) {
        }
    }
}
