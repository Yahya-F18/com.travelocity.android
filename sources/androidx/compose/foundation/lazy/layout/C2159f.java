package androidx.compose.foundation.lazy.layout;

import androidx.compose.foundation.gestures.InterfaceC1916h0;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.LocalStatePropertyMutation;
import com.google.android.gms.common.ConnectionResult;
import du3.C23268a;
import ju3.C38171b;
import kotlin.AnimationState;
import kotlin.C76906h;
import kotlin.C76926m;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.C41123b;
import org.jetbrains.annotations.NotNull;
import p396l2.C42759h;
import p396l2.InterfaceC42755d;

/* compiled from: LazyAnimateScroll.kt */
@Metadata(m122959d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\u001a\u001b\u0010\u0004\u001a\u00020\u0003*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\u0000¢\u0006\u0004\b\u0004\u0010\u0005\u001a4\u0010\u000b\u001a\u00020\n*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\u0006\u0010\u0006\u001a\u00020\u00012\u0006\u0010\u0007\u001a\u00020\u00012\u0006\u0010\t\u001a\u00020\bH\u0080@¢\u0006\u0004\b\u000b\u0010\f\"\u0014\u0010\u0010\u001a\u00020\r8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010\u000f\"\u0014\u0010\u0012\u001a\u00020\r8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010\u000f\"\u0014\u0010\u0014\u001a\u00020\r8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010\u000f¨\u0006\u0015"}, m122960d2 = {"Landroidx/compose/foundation/lazy/layout/g;", "", LocalStatePropertyMutation.JSON_PROPERTY_INDEX, "", "e", "(Landroidx/compose/foundation/lazy/layout/g;I)Z", "scrollOffset", "numOfItemsForTeleport", "Ll2/d;", "density", "", "d", "(Landroidx/compose/foundation/lazy/layout/g;IIILl2/d;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Ll2/h;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "F", "TargetDistance", "b", "BoundDistance", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "MinimumDistance", "foundation_release"}, m122961k = 2, m122962mv = {1, 8, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: androidx.compose.foundation.lazy.layout.f */
/* loaded from: classes.dex */
public final class C2159f {

    /* renamed from: a */
    public static final float f10785a = C42759h.m134762p(2500);

    /* renamed from: b */
    public static final float f10786b = C42759h.m134762p(ConnectionResult.DRIVE_EXTERNAL_STORAGE_REQUIRED);

    /* renamed from: c */
    public static final float f10787c = C42759h.m134762p(50);

    /* compiled from: LazyAnimateScroll.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Landroidx/compose/foundation/gestures/h0;", "", "<anonymous>", "(Landroidx/compose/foundation/gestures/h0;)V"}, m122961k = 3, m122962mv = {1, 8, 0})
    @DebugMetadata(m123674c = "androidx.compose.foundation.lazy.layout.LazyAnimateScrollKt$animateScrollToItem$2", m123675f = "LazyAnimateScroll.kt", m123676l = {174, 272}, m123677m = "invokeSuspend")
    @SourceDebugExtension
    /* renamed from: androidx.compose.foundation.lazy.layout.f$a */
    public static final class a extends SuspendLambda implements Function2<InterfaceC1916h0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public Object f10788d;

        /* renamed from: e */
        public Object f10789e;

        /* renamed from: f */
        public Object f10790f;

        /* renamed from: g */
        public float f10791g;

        /* renamed from: h */
        public float f10792h;

        /* renamed from: i */
        public float f10793i;

        /* renamed from: j */
        public int f10794j;

        /* renamed from: k */
        public int f10795k;

        /* renamed from: l */
        public /* synthetic */ Object f10796l;

        /* renamed from: m */
        public final /* synthetic */ int f10797m;

        /* renamed from: n */
        public final /* synthetic */ InterfaceC42755d f10798n;

        /* renamed from: o */
        public final /* synthetic */ InterfaceC2161g f10799o;

        /* renamed from: p */
        public final /* synthetic */ int f10800p;

        /* renamed from: q */
        public final /* synthetic */ int f10801q;

        /* compiled from: LazyAnimateScroll.kt */
        @Metadata(m122959d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u0003*\u000e\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u00020\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m122960d2 = {"Lv/h;", "", "Lv/m;", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lv/h;)V"}, m122961k = 3, m122962mv = {1, 8, 0})
        @SourceDebugExtension
        /* renamed from: androidx.compose.foundation.lazy.layout.f$a$a, reason: collision with other inner class name */
        public static final class C89094a extends Lambda implements Function1<C76906h<Float, C76926m>, Unit> {

            /* renamed from: d */
            public final /* synthetic */ InterfaceC2161g f10802d;

            /* renamed from: e */
            public final /* synthetic */ int f10803e;

            /* renamed from: f */
            public final /* synthetic */ float f10804f;

            /* renamed from: g */
            public final /* synthetic */ Ref.FloatRef f10805g;

            /* renamed from: h */
            public final /* synthetic */ InterfaceC1916h0 f10806h;

            /* renamed from: i */
            public final /* synthetic */ Ref.BooleanRef f10807i;

            /* renamed from: j */
            public final /* synthetic */ boolean f10808j;

            /* renamed from: k */
            public final /* synthetic */ float f10809k;

            /* renamed from: l */
            public final /* synthetic */ Ref.IntRef f10810l;

            /* renamed from: m */
            public final /* synthetic */ int f10811m;

            /* renamed from: n */
            public final /* synthetic */ int f10812n;

            /* renamed from: o */
            public final /* synthetic */ Ref.ObjectRef<AnimationState<Float, C76926m>> f10813o;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C89094a(InterfaceC2161g interfaceC2161g, int i14, float f14, Ref.FloatRef floatRef, InterfaceC1916h0 interfaceC1916h0, Ref.BooleanRef booleanRef, boolean z14, float f15, Ref.IntRef intRef, int i15, int i16, Ref.ObjectRef<AnimationState<Float, C76926m>> objectRef) {
                super(1);
                this.f10802d = interfaceC2161g;
                this.f10803e = i14;
                this.f10804f = f14;
                this.f10805g = floatRef;
                this.f10806h = interfaceC1916h0;
                this.f10807i = booleanRef;
                this.f10808j = z14;
                this.f10809k = f15;
                this.f10810l = intRef;
                this.f10811m = i15;
                this.f10812n = i16;
                this.f10813o = objectRef;
            }

            /* renamed from: a */
            public final void m8053a(@NotNull C76906h<Float, C76926m> c76906h) {
                if (!C2159f.m8049e(this.f10802d, this.f10803e)) {
                    float fM123973k = (this.f10804f > 0.0f ? C41123b.m123973k(c76906h.m240950e().floatValue(), this.f10804f) : C41123b.m123968f(c76906h.m240950e().floatValue(), this.f10804f)) - this.f10805g.f160325d;
                    float fMo6809a = this.f10806h.mo6809a(fM123973k);
                    if (!C2159f.m8049e(this.f10802d, this.f10803e) && !a.m8051w(this.f10808j, this.f10802d, this.f10803e, this.f10812n)) {
                        if (fM123973k != fMo6809a) {
                            c76906h.m240946a();
                            this.f10807i.f160321d = false;
                            return;
                        }
                        this.f10805g.f160325d += fM123973k;
                        if (this.f10808j) {
                            if (c76906h.m240950e().floatValue() > this.f10809k) {
                                c76906h.m240946a();
                            }
                        } else if (c76906h.m240950e().floatValue() < (-this.f10809k)) {
                            c76906h.m240946a();
                        }
                        if (this.f10808j) {
                            if (this.f10810l.f160326d >= 2) {
                                int iMo7764c = this.f10803e - this.f10802d.mo7764c();
                                int i14 = this.f10811m;
                                if (iMo7764c > i14) {
                                    this.f10802d.mo7763b(this.f10806h, this.f10803e - i14, 0);
                                }
                            }
                        } else if (this.f10810l.f160326d >= 2) {
                            int iMo7762a = this.f10802d.mo7762a();
                            int i15 = this.f10803e;
                            int i16 = iMo7762a - i15;
                            int i17 = this.f10811m;
                            if (i16 > i17) {
                                this.f10802d.mo7763b(this.f10806h, i15 + i17, 0);
                            }
                        }
                    }
                }
                if (!a.m8051w(this.f10808j, this.f10802d, this.f10803e, this.f10812n)) {
                    if (C2159f.m8049e(this.f10802d, this.f10803e)) {
                        throw new C2157e(C38171b.m114355d(this.f10802d.mo7765d(this.f10803e)), this.f10813o.f160328d);
                    }
                } else {
                    this.f10802d.mo7763b(this.f10806h, this.f10803e, this.f10812n);
                    this.f10807i.f160321d = false;
                    c76906h.m240946a();
                }
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(C76906h<Float, C76926m> c76906h) {
                m8053a(c76906h);
                return Unit.f159932a;
            }
        }

        /* compiled from: LazyAnimateScroll.kt */
        @Metadata(m122959d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u0003*\u000e\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u00020\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m122960d2 = {"Lv/h;", "", "Lv/m;", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lv/h;)V"}, m122961k = 3, m122962mv = {1, 8, 0})
        @SourceDebugExtension
        /* renamed from: androidx.compose.foundation.lazy.layout.f$a$b */
        public static final class b extends Lambda implements Function1<C76906h<Float, C76926m>, Unit> {

            /* renamed from: d */
            public final /* synthetic */ float f10814d;

            /* renamed from: e */
            public final /* synthetic */ Ref.FloatRef f10815e;

            /* renamed from: f */
            public final /* synthetic */ InterfaceC1916h0 f10816f;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public b(float f14, Ref.FloatRef floatRef, InterfaceC1916h0 interfaceC1916h0) {
                super(1);
                this.f10814d = f14;
                this.f10815e = floatRef;
                this.f10816f = interfaceC1916h0;
            }

            /* renamed from: a */
            public final void m8054a(@NotNull C76906h<Float, C76926m> c76906h) {
                float f14 = this.f10814d;
                float fM123968f = 0.0f;
                if (f14 > 0.0f) {
                    fM123968f = C41123b.m123973k(c76906h.m240950e().floatValue(), this.f10814d);
                } else if (f14 < 0.0f) {
                    fM123968f = C41123b.m123968f(c76906h.m240950e().floatValue(), this.f10814d);
                }
                float f15 = fM123968f - this.f10815e.f160325d;
                if (f15 != this.f10816f.mo6809a(f15) || fM123968f != c76906h.m240950e().floatValue()) {
                    c76906h.m240946a();
                }
                this.f10815e.f160325d += f15;
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(C76906h<Float, C76926m> c76906h) {
                m8054a(c76906h);
                return Unit.f159932a;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(int i14, InterfaceC42755d interfaceC42755d, InterfaceC2161g interfaceC2161g, int i15, int i16, Continuation<? super a> continuation) {
            super(2, continuation);
            this.f10797m = i14;
            this.f10798n = interfaceC42755d;
            this.f10799o = interfaceC2161g;
            this.f10800p = i15;
            this.f10801q = i16;
        }

        /* renamed from: w */
        public static final boolean m8051w(boolean z14, InterfaceC2161g interfaceC2161g, int i14, int i15) {
            if (z14) {
                if (interfaceC2161g.mo7762a() > i14) {
                    return true;
                }
                return interfaceC2161g.mo7762a() == i14 && interfaceC2161g.mo7767f() > i15;
            }
            if (interfaceC2161g.mo7762a() < i14) {
                return true;
            }
            return interfaceC2161g.mo7762a() == i14 && interfaceC2161g.mo7767f() < i15;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(Object obj, @NotNull Continuation<?> continuation) {
            a aVar = new a(this.f10797m, this.f10798n, this.f10799o, this.f10800p, this.f10801q, continuation);
            aVar.f10796l = obj;
            return aVar;
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Removed duplicated region for block: B:29:0x00c9 A[Catch: e -> 0x00f4, TryCatch #0 {e -> 0x00f4, blocks: (B:27:0x00c5, B:29:0x00c9, B:31:0x00d1, B:33:0x00e5, B:43:0x0102, B:47:0x013f), top: B:88:0x00c5 }] */
        /* JADX WARN: Removed duplicated region for block: B:33:0x00e5 A[Catch: e -> 0x00f4, TryCatch #0 {e -> 0x00f4, blocks: (B:27:0x00c5, B:29:0x00c9, B:31:0x00d1, B:33:0x00e5, B:43:0x0102, B:47:0x013f), top: B:88:0x00c5 }] */
        /* JADX WARN: Removed duplicated region for block: B:40:0x00fb  */
        /* JADX WARN: Removed duplicated region for block: B:45:0x013c  */
        /* JADX WARN: Removed duplicated region for block: B:46:0x013e  */
        /* JADX WARN: Removed duplicated region for block: B:51:0x014a  */
        /* JADX WARN: Removed duplicated region for block: B:52:0x014d  */
        /* JADX WARN: Removed duplicated region for block: B:59:0x018f  */
        /* JADX WARN: Removed duplicated region for block: B:60:0x0191  */
        /* JADX WARN: Removed duplicated region for block: B:77:0x01ff  */
        /* JADX WARN: Removed duplicated region for block: B:78:0x0201  */
        /* JADX WARN: Removed duplicated region for block: B:82:0x0222  */
        /* JADX WARN: Type inference failed for: r1v14, types: [T, v.k] */
        /* JADX WARN: Type inference failed for: r7v0, types: [T, v.k] */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:60:0x0191 -> B:90:0x0197). Please report as a decompilation issue!!! */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(@org.jetbrains.annotations.NotNull java.lang.Object r36) {
            /*
                Method dump skipped, instructions count: 591
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.compose.foundation.lazy.layout.C2159f.a.invokeSuspend(java.lang.Object):java.lang.Object");
        }

        @Override // kotlin.jvm.functions.Function2
        /* renamed from: n, reason: merged with bridge method [inline-methods] */
        public final Object invoke(@NotNull InterfaceC1916h0 interfaceC1916h0, Continuation<? super Unit> continuation) {
            return ((a) create(interfaceC1916h0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* renamed from: d */
    public static final Object m8048d(@NotNull InterfaceC2161g interfaceC2161g, int i14, int i15, int i16, @NotNull InterfaceC42755d interfaceC42755d, @NotNull Continuation<? super Unit> continuation) {
        Object objMo7766e = interfaceC2161g.mo7766e(new a(i14, interfaceC42755d, interfaceC2161g, i15, i16, null), continuation);
        return objMo7766e == C23268a.m68194g() ? objMo7766e : Unit.f159932a;
    }

    /* renamed from: e */
    public static final boolean m8049e(@NotNull InterfaceC2161g interfaceC2161g, int i14) {
        return i14 <= interfaceC2161g.mo7764c() && interfaceC2161g.mo7762a() <= i14;
    }
}
