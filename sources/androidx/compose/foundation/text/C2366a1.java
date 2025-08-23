package androidx.compose.foundation.text;

import androidx.compose.foundation.C1960j0;
import androidx.compose.foundation.C2258n;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.graphics.AbstractC3179h1;
import androidx.compose.p019ui.graphics.C3244y0;
import androidx.compose.p019ui.graphics.InterfaceC3172f2;
import androidx.compose.p019ui.graphics.InterfaceC3195l1;
import androidx.compose.p019ui.graphics.InterfaceC3247z0;
import androidx.compose.p019ui.platform.C3448c1;
import androidx.compose.p019ui.platform.InterfaceC3540v2;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.TextNodeElement;
import com.salesforce.marketingcloud.storage.p158db.C20312i;
import du3.C23268a;
import java.util.Arrays;
import java.util.List;
import kotlin.C53423d0;
import kotlin.C53493s2;
import kotlin.C53512x1;
import kotlin.C53513x2;
import kotlin.C90423g0;
import kotlin.InterfaceC53418c0;
import kotlin.InterfaceC53449i1;
import kotlin.InterfaceC53450i2;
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
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.jvm.internal.SpreadBuilder;
import org.jetbrains.annotations.NotNull;
import p002a0.C0015k;
import p002a0.InterfaceC0016l;
import p165d1.C21061g;
import p165d1.C21062h;
import p165d1.C21063i;
import p396l2.C42765n;
import p396l2.C42767p;
import p396l2.C42768q;
import p396l2.EnumC42771t;
import p396l2.InterfaceC42755d;
import p421m1.C45879t;
import p421m1.InterfaceC45878s;
import p659v1.C77028m;
import p659v1.C77035t;
import p659v1.InterfaceC77038w;
import p724x1.AbstractC81410i;
import p724x1.C81400d;
import p724x1.C81425p0;
import p724x1.InterfaceC81412j;
import p724x1.SpanStyle;
import p724x1.TextLayoutInput;
import p724x1.TextLayoutResult;
import p760y0.SnapshotStateList;
import xv3.InterfaceC84103o0;

/* compiled from: TextLinkScope.kt */
@Metadata(m122959d1 = {"\u0000~\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0000\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0007¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\t\u001a\u00020\u0002H\u0000¢\u0006\u0004\b\t\u0010\nJ%\u0010\u0010\u001a\u00020\u000b*\u00020\u000b2\u0010\u0010\u000f\u001a\f\u0012\u0004\u0012\u00020\r0\fj\u0002`\u000eH\u0002¢\u0006\u0004\b\u0010\u0010\u0011J%\u0010\u0012\u001a\u00020\u000b*\u00020\u000b2\u0010\u0010\u000f\u001a\f\u0012\u0004\u0012\u00020\r0\fj\u0002`\u000eH\u0002¢\u0006\u0004\b\u0012\u0010\u0011J#\u0010\u0014\u001a\u0004\u0018\u00010\u00132\u0010\u0010\u000f\u001a\f\u0012\u0004\u0012\u00020\r0\fj\u0002`\u000eH\u0002¢\u0006\u0004\b\u0014\u0010\u0015J#\u0010\u0017\u001a\u0004\u0018\u00010\u00162\u0010\u0010\u000f\u001a\f\u0012\u0004\u0012\u00020\r0\fj\u0002`\u000eH\u0002¢\u0006\u0004\b\u0017\u0010\u0018J7\u0010\u001b\u001a\u0010\u0012\u0004\u0012\u00020\r\u0018\u00010\fj\u0004\u0018\u0001`\u000e2\u0010\u0010\u000f\u001a\f\u0012\u0004\u0012\u00020\r0\fj\u0002`\u000e2\u0006\u0010\u001a\u001a\u00020\u0019H\u0002¢\u0006\u0004\b\u001b\u0010\u001cJ!\u0010\u001f\u001a\u0004\u0018\u00010\u001d*\u0004\u0018\u00010\u001d2\b\u0010\u001e\u001a\u0004\u0018\u00010\u001dH\u0002¢\u0006\u0004\b\u001f\u0010 J\u001f\u0010#\u001a\u00020\u00062\u0006\u0010\u000f\u001a\u00020\r2\u0006\u0010\"\u001a\u00020!H\u0002¢\u0006\u0004\b#\u0010$J@\u0010+\u001a\u00020\u00062\u0016\u0010&\u001a\f\u0012\b\b\u0001\u0012\u0004\u0018\u00010\u00010%\"\u0004\u0018\u00010\u00012\u0017\u0010*\u001a\u0013\u0012\u0004\u0012\u00020(\u0012\u0004\u0012\u00020\u00060'¢\u0006\u0002\b)H\u0003¢\u0006\u0004\b+\u0010,R\u001a\u0010\u0003\u001a\u00020\u00028\u0000X\u0080\u0004¢\u0006\f\n\u0004\b-\u0010.\u001a\u0004\b/\u0010\nR/\u0010\u001a\u001a\u0004\u0018\u00010\u00192\b\u00100\u001a\u0004\u0018\u00010\u00198F@FX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\b\u0007\u00101\u001a\u0004\b2\u00103\"\u0004\b4\u00105R\"\u00108\u001a\u00020\u00028\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b+\u0010.\u001a\u0004\b6\u0010\n\"\u0004\b7\u0010\u0005R+\u0010<\u001a\u0019\u0012\u0015\u0012\u0013\u0012\u0004\u0012\u00020(\u0012\u0004\u0012\u00020\u00060'¢\u0006\u0002\b)098\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b:\u0010;R\u0017\u0010A\u001a\b\u0012\u0004\u0012\u00020>0=8F¢\u0006\u0006\u001a\u0004\b?\u0010@¨\u0006B"}, m122960d2 = {"Landroidx/compose/foundation/text/a1;", "", "Lx1/d;", "initialText", "<init>", "(Lx1/d;)V", "", "b", "(Landroidx/compose/runtime/a;I)V", "i", "()Lx1/d;", "Landroidx/compose/ui/Modifier;", "Lx1/d$c;", "Lx1/i;", "Landroidx/compose/foundation/text/LinkRange;", "link", "t", "(Landroidx/compose/ui/Modifier;Lx1/d$c;)Landroidx/compose/ui/Modifier;", "k", "Landroidx/compose/ui/graphics/f2;", "s", "(Lx1/d$c;)Landroidx/compose/ui/graphics/f2;", "Landroidx/compose/ui/graphics/l1;", "q", "(Lx1/d$c;)Landroidx/compose/ui/graphics/l1;", "Lx1/o0;", "textLayoutResult", "j", "(Lx1/d$c;Lx1/o0;)Lx1/d$c;", "Lx1/e0;", "other", "p", "(Lx1/e0;Lx1/e0;)Lx1/e0;", "Landroidx/compose/ui/platform/v2;", "uriHandler", "o", "(Lx1/i;Landroidx/compose/ui/platform/v2;)V", "", C20312i.a.f69511n, "Lkotlin/Function1;", "Landroidx/compose/foundation/text/e0;", "Lkotlin/ExtensionFunctionType;", "block", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "([Ljava/lang/Object;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;I)V", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lx1/d;", "getInitialText$foundation_release", "<set-?>", "Ln0/i1;", "n", "()Lx1/o0;", "r", "(Lx1/o0;)V", "m", "setText$foundation_release", TextNodeElement.JSON_PROPERTY_TEXT, "Ly0/v;", "d", "Ly0/v;", "annotators", "Lkotlin/Function0;", "", "l", "()Lkotlin/jvm/functions/Function0;", "shouldMeasureLinks", "foundation_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: androidx.compose.foundation.text.a1 */
/* loaded from: classes.dex */
public final class C2366a1 {

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final C81400d initialText;

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC53449i1 textLayoutResult = C53513x2.m167685f(null, null, 2, null);

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public C81400d text;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final SnapshotStateList<Function1<C2377e0, Unit>> annotators;

    /* compiled from: TextLinkScope.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\u0010\u0004\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lv1/w;", "", "invoke", "(Lv1/w;)V", "<anonymous>"}, m122961k = 3, m122962mv = {1, 8, 0})
    /* renamed from: androidx.compose.foundation.text.a1$a */
    public static final class a extends Lambda implements Function1<InterfaceC77038w, Unit> {

        /* renamed from: d */
        public static final a f12069d = new a();

        public a() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC77038w interfaceC77038w) {
            invoke2(interfaceC77038w);
            return Unit.f159932a;
        }

        /* renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2(@NotNull InterfaceC77038w interfaceC77038w) {
            C77035t.m241675z(interfaceC77038w);
        }
    }

    /* compiled from: TextLinkScope.kt */
    @Metadata(m122959d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, m122960d2 = {"<anonymous>", "", "invoke"}, m122961k = 3, m122962mv = {1, 8, 0}, m122964xi = 48)
    /* renamed from: androidx.compose.foundation.text.a1$b */
    public static final class b extends Lambda implements Function0<Unit> {

        /* renamed from: e */
        public final /* synthetic */ C81400d.Range<AbstractC81410i> f12071e;

        /* renamed from: f */
        public final /* synthetic */ InterfaceC3540v2 f12072f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(C81400d.Range<AbstractC81410i> range, InterfaceC3540v2 interfaceC3540v2) {
            super(0);
            this.f12071e = range;
            this.f12072f = interfaceC3540v2;
        }

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f159932a;
        }

        /* renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            C2366a1.this.m8893o(this.f12071e.m257467g(), this.f12072f);
        }
    }

    /* compiled from: TextLinkScope.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {1, 8, 0})
    @DebugMetadata(m123674c = "androidx.compose.foundation.text.TextLinkScope$LinksComposables$1$3$1", m123675f = "TextLinkScope.kt", m123676l = {226}, m123677m = "invokeSuspend")
    /* renamed from: androidx.compose.foundation.text.a1$c */
    public static final class c extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f12073d;

        /* renamed from: e */
        public final /* synthetic */ C2650y f12074e;

        /* renamed from: f */
        public final /* synthetic */ InterfaceC0016l f12075f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(C2650y c2650y, InterfaceC0016l interfaceC0016l, Continuation<? super c> continuation) {
            super(2, continuation);
            this.f12074e = c2650y;
            this.f12075f = interfaceC0016l;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(Object obj, @NotNull Continuation<?> continuation) {
            return new c(this.f12074e, this.f12075f, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(@NotNull Object obj) {
            Object objM68194g = C23268a.m68194g();
            int i14 = this.f12073d;
            if (i14 == 0) {
                ResultKt.m122984b(obj);
                C2650y c2650y = this.f12074e;
                InterfaceC0016l interfaceC0016l = this.f12075f;
                this.f12073d = 1;
                if (c2650y.m10462e(interfaceC0016l, this) == objM68194g) {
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

    /* compiled from: TextLinkScope.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Landroidx/compose/foundation/text/e0;", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Landroidx/compose/foundation/text/e0;)V"}, m122961k = 3, m122962mv = {1, 8, 0})
    /* renamed from: androidx.compose.foundation.text.a1$d */
    public static final class d extends Lambda implements Function1<C2377e0, Unit> {

        /* renamed from: e */
        public final /* synthetic */ C81400d.Range<AbstractC81410i> f12077e;

        /* renamed from: f */
        public final /* synthetic */ C2650y f12078f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public d(C81400d.Range<AbstractC81410i> range, C2650y c2650y) {
            super(1);
            this.f12077e = range;
            this.f12078f = c2650y;
        }

        /* renamed from: a */
        public final void m8899a(@NotNull C2377e0 c2377e0) {
            C81425p0 styles;
            C81425p0 styles2;
            C81425p0 styles3;
            C2366a1 c2366a1 = C2366a1.this;
            C81425p0 styles4 = this.f12077e.m257467g().getStyles();
            SpanStyle pressedStyle = null;
            SpanStyle spanStyleM8894p = c2366a1.m8894p(c2366a1.m8894p(styles4 != null ? styles4.getStyle() : null, (!this.f12078f.m10463f() || (styles3 = this.f12077e.m257467g().getStyles()) == null) ? null : styles3.getFocusedStyle()), (!this.f12078f.m10464g() || (styles2 = this.f12077e.m257467g().getStyles()) == null) ? null : styles2.getHoveredStyle());
            if (this.f12078f.m10465h() && (styles = this.f12077e.m257467g().getStyles()) != null) {
                pressedStyle = styles.getPressedStyle();
            }
            SpanStyle spanStyleM8894p2 = c2366a1.m8894p(spanStyleM8894p, pressedStyle);
            if (spanStyleM8894p2 != null) {
                C81400d.Range<AbstractC81410i> range = this.f12077e;
                c2377e0.m8969a(spanStyleM8894p2, range.m257468h(), range.m257466f());
            }
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(C2377e0 c2377e0) {
            m8899a(c2377e0);
            return Unit.f159932a;
        }
    }

    /* compiled from: TextLinkScope.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 8, 0}, m122964xi = 48)
    /* renamed from: androidx.compose.foundation.text.a1$e */
    public static final class e extends Lambda implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: e */
        public final /* synthetic */ int f12080e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public e(int i14) {
            super(2);
            this.f12080e = i14;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            invoke(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }

        public final void invoke(InterfaceC3048a interfaceC3048a, int i14) {
            C2366a1.this.m8885b(interfaceC3048a, C53512x1.m167679a(this.f12080e | 1));
        }
    }

    /* compiled from: TextLinkScope.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Ln0/d0;", "Ln0/c0;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Ln0/d0;)Ln0/c0;"}, m122961k = 3, m122962mv = {1, 8, 0})
    @SourceDebugExtension
    /* renamed from: androidx.compose.foundation.text.a1$f */
    public static final class f extends Lambda implements Function1<C53423d0, InterfaceC53418c0> {

        /* renamed from: e */
        public final /* synthetic */ Function1<C2377e0, Unit> f12082e;

        /* compiled from: Effects.kt */
        @Metadata(m122959d1 = {"\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, m122960d2 = {"androidx/compose/foundation/text/a1$f$a", "Ln0/c0;", "", "dispose", "()V", "runtime_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
        @SourceDebugExtension
        /* renamed from: androidx.compose.foundation.text.a1$f$a */
        public static final class a implements InterfaceC53418c0 {

            /* renamed from: a */
            public final /* synthetic */ C2366a1 f12083a;

            /* renamed from: b */
            public final /* synthetic */ Function1 f12084b;

            public a(C2366a1 c2366a1, Function1 function1) {
                this.f12083a = c2366a1;
                this.f12084b = function1;
            }

            @Override // kotlin.InterfaceC53418c0
            public void dispose() {
                this.f12083a.annotators.remove(this.f12084b);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public f(Function1<? super C2377e0, Unit> function1) {
            super(1);
            this.f12082e = function1;
        }

        @Override // kotlin.jvm.functions.Function1
        @NotNull
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final InterfaceC53418c0 invoke(@NotNull C53423d0 c53423d0) {
            C2366a1.this.annotators.add(this.f12082e);
            return new a(C2366a1.this, this.f12082e);
        }
    }

    /* compiled from: TextLinkScope.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 8, 0}, m122964xi = 48)
    /* renamed from: androidx.compose.foundation.text.a1$g */
    public static final class g extends Lambda implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: e */
        public final /* synthetic */ Object[] f12086e;

        /* renamed from: f */
        public final /* synthetic */ Function1<C2377e0, Unit> f12087f;

        /* renamed from: g */
        public final /* synthetic */ int f12088g;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public g(Object[] objArr, Function1<? super C2377e0, Unit> function1, int i14) {
            super(2);
            this.f12086e = objArr;
            this.f12087f = function1;
            this.f12088g = i14;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            invoke(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }

        public final void invoke(InterfaceC3048a interfaceC3048a, int i14) {
            C2366a1 c2366a1 = C2366a1.this;
            Object[] objArr = this.f12086e;
            c2366a1.m8886c(Arrays.copyOf(objArr, objArr.length), this.f12087f, interfaceC3048a, C53512x1.m167679a(this.f12088g | 1));
        }
    }

    /* compiled from: TextLinkScope.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Landroidx/compose/ui/graphics/z0;", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Landroidx/compose/ui/graphics/z0;)V"}, m122961k = 3, m122962mv = {1, 8, 0})
    /* renamed from: androidx.compose.foundation.text.a1$h */
    public static final class h extends Lambda implements Function1<InterfaceC3247z0, Unit> {

        /* renamed from: e */
        public final /* synthetic */ C81400d.Range<AbstractC81410i> f12090e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public h(C81400d.Range<AbstractC81410i> range) {
            super(1);
            this.f12090e = range;
        }

        /* renamed from: a */
        public final void m8901a(@NotNull InterfaceC3247z0 interfaceC3247z0) {
            InterfaceC3172f2 interfaceC3172f2M8897s = C2366a1.this.m8897s(this.f12090e);
            if (interfaceC3172f2M8897s != null) {
                interfaceC3247z0.mo13182r0(interfaceC3172f2M8897s);
                interfaceC3247z0.mo13185t(true);
            }
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3247z0 interfaceC3247z0) {
            m8901a(interfaceC3247z0);
            return Unit.f159932a;
        }
    }

    /* compiled from: TextLinkScope.kt */
    @Metadata(m122959d1 = {"\u0000#\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J*\u0010\t\u001a\u00020\b2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0016ø\u0001\u0000¢\u0006\u0004\b\t\u0010\n\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001¨\u0006\u000b"}, m122960d2 = {"androidx/compose/foundation/text/a1$i", "Landroidx/compose/ui/graphics/f2;", "Ld1/m;", "size", "Ll2/t;", "layoutDirection", "Ll2/d;", "density", "Landroidx/compose/ui/graphics/h1;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(JLl2/t;Ll2/d;)Landroidx/compose/ui/graphics/h1;", "foundation_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
    /* renamed from: androidx.compose.foundation.text.a1$i */
    public static final class i implements InterfaceC3172f2 {

        /* renamed from: a */
        public final /* synthetic */ InterfaceC3195l1 f12091a;

        public i(InterfaceC3195l1 interfaceC3195l1) {
            this.f12091a = interfaceC3195l1;
        }

        @Override // androidx.compose.p019ui.graphics.InterfaceC3172f2
        @NotNull
        /* renamed from: a */
        public AbstractC3179h1 mo8675a(long size, @NotNull EnumC42771t layoutDirection, @NotNull InterfaceC42755d density) {
            return new AbstractC3179h1.a(this.f12091a);
        }
    }

    /* compiled from: TextLinkScope.kt */
    @Metadata(m122959d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"<anonymous>", "", "invoke", "()Ljava/lang/Boolean;"}, m122961k = 3, m122962mv = {1, 8, 0}, m122964xi = 48)
    /* renamed from: androidx.compose.foundation.text.a1$j */
    public static final class j extends Lambda implements Function0<Boolean> {
        public j() {
            super(0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // kotlin.jvm.functions.Function0
        @NotNull
        public final Boolean invoke() {
            TextLayoutInput layoutInput;
            C81400d text = C2366a1.this.getText();
            TextLayoutResult textLayoutResultM8892n = C2366a1.this.m8892n();
            return Boolean.valueOf(Intrinsics.m123810e(text, (textLayoutResultM8892n == null || (layoutInput = textLayoutResultM8892n.getLayoutInput()) == null) ? null : layoutInput.getText()));
        }
    }

    /* compiled from: TextLinkScope.kt */
    @Metadata(m122959d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m122960d2 = {"Ll2/n;", "g", "()J"}, m122961k = 3, m122962mv = {1, 8, 0})
    /* renamed from: androidx.compose.foundation.text.a1$k */
    public static final class k extends Lambda implements Function0<C42765n> {

        /* renamed from: d */
        public final /* synthetic */ C42767p f12093d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public k(C42767p c42767p) {
            super(0);
            this.f12093d = c42767p;
        }

        /* renamed from: g */
        public final long m8902g() {
            return this.f12093d.m134833k();
        }

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ C42765n invoke() {
            return C42765n.m134802b(m8902g());
        }
    }

    /* compiled from: TextLinkScope.kt */
    @Metadata(m122959d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m122960d2 = {"Ll2/n;", "g", "()J"}, m122961k = 3, m122962mv = {1, 8, 0})
    /* renamed from: androidx.compose.foundation.text.a1$l */
    public static final class l extends Lambda implements Function0<C42765n> {

        /* renamed from: d */
        public static final l f12094d = new l();

        public l() {
            super(0);
        }

        /* renamed from: g */
        public final long m8903g() {
            return C42765n.INSTANCE.m134818a();
        }

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ C42765n invoke() {
            return C42765n.m134802b(m8903g());
        }
    }

    /* compiled from: TextLinkScope.kt */
    @Metadata(m122959d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m122960d2 = {"Ll2/n;", "g", "()J"}, m122961k = 3, m122962mv = {1, 8, 0})
    /* renamed from: androidx.compose.foundation.text.a1$m */
    public static final class m extends Lambda implements Function0<C42765n> {

        /* renamed from: d */
        public static final m f12095d = new m();

        public m() {
            super(0);
        }

        /* renamed from: g */
        public final long m8904g() {
            return C42765n.INSTANCE.m134818a();
        }

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ C42765n invoke() {
            return C42765n.m134802b(m8904g());
        }
    }

    public C2366a1(@NotNull C81400d c81400d) {
        SpanStyle style;
        this.initialText = c81400d;
        C81400d.a aVar = new C81400d.a(c81400d);
        List<C81400d.Range<AbstractC81410i>> listM257426d = c81400d.m257426d(0, c81400d.length());
        int size = listM257426d.size();
        for (int i14 = 0; i14 < size; i14++) {
            C81400d.Range<AbstractC81410i> range = listM257426d.get(i14);
            C81425p0 styles = range.m257467g().getStyles();
            if (styles != null && (style = styles.getStyle()) != null) {
                aVar.m257444c(style, range.m257468h(), range.m257466f());
            }
        }
        this.text = aVar.m257458q();
        this.annotators = C53493s2.m167619f();
    }

    /* renamed from: u */
    public static final C2375d1 m8884u(C2366a1 c2366a1, C81400d.Range range, C2378e1 c2378e1) {
        TextLayoutResult textLayoutResultM8892n = c2366a1.m8892n();
        if (textLayoutResultM8892n == null) {
            return c2378e1.m8970a(0, 0, l.f12094d);
        }
        C81400d.Range<AbstractC81410i> rangeM8888j = c2366a1.m8888j(range, textLayoutResultM8892n);
        if (rangeM8888j == null) {
            return c2378e1.m8970a(0, 0, m.f12095d);
        }
        C42767p c42767pM134839b = C42768q.m134839b(textLayoutResultM8892n.m257714z(rangeM8888j.m257468h(), rangeM8888j.m257466f()).getBounds());
        return c2378e1.m8970a(c42767pM134839b.m134834l(), c42767pM134839b.m134828f(), new k(c42767pM134839b));
    }

    /* renamed from: b */
    public final void m8885b(InterfaceC3048a interfaceC3048a, int i14) {
        int i15;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(1154651354);
        int i16 = 2;
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(this) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i15 & 3) == 2 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(1154651354, i15, -1, "androidx.compose.foundation.text.TextLinkScope.LinksComposables (TextLinkScope.kt:200)");
            }
            InterfaceC3540v2 interfaceC3540v2 = (InterfaceC3540v2) interfaceC3048aMo12172C.mo12231e(C3448c1.m14938s());
            C81400d c81400d = this.text;
            List<C81400d.Range<AbstractC81410i>> listM257426d = c81400d.m257426d(0, c81400d.length());
            int size = listM257426d.size();
            int i17 = 0;
            while (i17 < size) {
                C81400d.Range<AbstractC81410i> range = listM257426d.get(i17);
                if (range.m257468h() != range.m257466f()) {
                    interfaceC3048aMo12172C.mo12271u(1385536272);
                    Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
                    InterfaceC3048a.Companion companion = InterfaceC3048a.INSTANCE;
                    if (objMo12199O == companion.m12453a()) {
                        objMo12199O = C0015k.m16a();
                        interfaceC3048aMo12172C.mo12187I(objMo12199O);
                    }
                    InterfaceC0016l interfaceC0016l = (InterfaceC0016l) objMo12199O;
                    Modifier modifierM241498f = C77028m.m241498f(C45879t.m144556b(C1960j0.m7180b(m8898t(m8889k(Modifier.INSTANCE, range), range), interfaceC0016l, false, i16, null), InterfaceC45878s.INSTANCE.m144554b(), false, i16, null), false, a.f12069d, 1, null);
                    boolean zMo12203Q = interfaceC3048aMo12172C.mo12203Q(this) | interfaceC3048aMo12172C.mo12268t(range) | interfaceC3048aMo12172C.mo12203Q(interfaceC3540v2);
                    Object objMo12199O2 = interfaceC3048aMo12172C.mo12199O();
                    if (zMo12203Q || objMo12199O2 == companion.m12453a()) {
                        objMo12199O2 = new b(range, interfaceC3540v2);
                        interfaceC3048aMo12172C.mo12187I(objMo12199O2);
                    }
                    BoxKt.m7200a(C2258n.m8473f(modifierM241498f, interfaceC0016l, null, false, null, null, null, null, null, (Function0) objMo12199O2, 252, null), interfaceC3048aMo12172C, 0);
                    if (C2369b1.m8910b(range.m257467g().getStyles())) {
                        interfaceC3048aMo12172C.mo12271u(1388165134);
                        interfaceC3048aMo12172C.mo12262r();
                    } else {
                        interfaceC3048aMo12172C.mo12271u(1386296950);
                        Object objMo12199O3 = interfaceC3048aMo12172C.mo12199O();
                        if (objMo12199O3 == companion.m12453a()) {
                            objMo12199O3 = new C2650y();
                            interfaceC3048aMo12172C.mo12187I(objMo12199O3);
                        }
                        C2650y c2650y = (C2650y) objMo12199O3;
                        Object objMo12199O4 = interfaceC3048aMo12172C.mo12199O();
                        if (objMo12199O4 == companion.m12453a()) {
                            objMo12199O4 = new c(c2650y, interfaceC0016l, null);
                            interfaceC3048aMo12172C.mo12187I(objMo12199O4);
                        }
                        C90423g0.m167427g(interfaceC0016l, (Function2) objMo12199O4, interfaceC3048aMo12172C, 6);
                        Boolean boolValueOf = Boolean.valueOf(c2650y.m10464g());
                        Boolean boolValueOf2 = Boolean.valueOf(c2650y.m10463f());
                        Boolean boolValueOf3 = Boolean.valueOf(c2650y.m10465h());
                        C81425p0 styles = range.m257467g().getStyles();
                        SpanStyle style = styles != null ? styles.getStyle() : null;
                        C81425p0 styles2 = range.m257467g().getStyles();
                        SpanStyle focusedStyle = styles2 != null ? styles2.getFocusedStyle() : null;
                        C81425p0 styles3 = range.m257467g().getStyles();
                        SpanStyle hoveredStyle = styles3 != null ? styles3.getHoveredStyle() : null;
                        C81425p0 styles4 = range.m257467g().getStyles();
                        Object[] objArr = {boolValueOf, boolValueOf2, boolValueOf3, style, focusedStyle, hoveredStyle, styles4 != null ? styles4.getPressedStyle() : null};
                        boolean zMo12203Q2 = interfaceC3048aMo12172C.mo12203Q(this) | interfaceC3048aMo12172C.mo12268t(range);
                        Object objMo12199O5 = interfaceC3048aMo12172C.mo12199O();
                        if (zMo12203Q2 || objMo12199O5 == companion.m12453a()) {
                            objMo12199O5 = new d(range, c2650y);
                            interfaceC3048aMo12172C.mo12187I(objMo12199O5);
                        }
                        m8886c(objArr, (Function1) objMo12199O5, interfaceC3048aMo12172C, (i15 << 6) & 896);
                        interfaceC3048aMo12172C.mo12262r();
                    }
                    interfaceC3048aMo12172C.mo12262r();
                } else {
                    interfaceC3048aMo12172C.mo12271u(1388179022);
                    interfaceC3048aMo12172C.mo12262r();
                }
                i17++;
                i16 = 2;
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new e(i14));
        }
    }

    /* renamed from: c */
    public final void m8886c(Object[] objArr, Function1<? super C2377e0, Unit> function1, InterfaceC3048a interfaceC3048a, int i14) {
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-2083052099);
        int i15 = (i14 & 48) == 0 ? (interfaceC3048aMo12172C.mo12203Q(function1) ? 32 : 16) | i14 : i14;
        if ((i14 & 384) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(this) ? 256 : 128;
        }
        interfaceC3048aMo12172C.mo12209T(-416630839, Integer.valueOf(objArr.length));
        for (Object obj : objArr) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(obj) ? 4 : 0;
        }
        interfaceC3048aMo12172C.mo12219Y();
        if ((i15 & 14) == 0) {
            i15 |= 2;
        }
        if ((i15 & 147) == 146 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-2083052099, i15, -1, "androidx.compose.foundation.text.TextLinkScope.StyleAnnotation (TextLinkScope.kt:298)");
            }
            SpreadBuilder spreadBuilder = new SpreadBuilder(2);
            spreadBuilder.m123868a(function1);
            spreadBuilder.m123869b(objArr);
            Object[] objArrM123871d = spreadBuilder.m123871d(new Object[spreadBuilder.m123870c()]);
            boolean zMo12203Q = ((i15 & 112) == 32) | interfaceC3048aMo12172C.mo12203Q(this);
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            if (zMo12203Q || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new f(function1);
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            C90423g0.m167424d(objArrM123871d, (Function1) objMo12199O, interfaceC3048aMo12172C, 0);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new g(objArr, function1, i14));
        }
    }

    @NotNull
    /* renamed from: i */
    public final C81400d m8887i() {
        C81400d c81400dM257458q;
        if (this.annotators.isEmpty()) {
            c81400dM257458q = this.text;
        } else {
            C81400d.a aVar = new C81400d.a(0, 1, null);
            aVar.m257449h(this.initialText);
            C2377e0 c2377e0 = new C2377e0(aVar);
            SnapshotStateList<Function1<C2377e0, Unit>> snapshotStateList = this.annotators;
            int size = snapshotStateList.size();
            for (int i14 = 0; i14 < size; i14++) {
                snapshotStateList.get(i14).invoke(c2377e0);
            }
            c81400dM257458q = aVar.m257458q();
        }
        this.text = c81400dM257458q;
        return c81400dM257458q;
    }

    /* renamed from: j */
    public final C81400d.Range<AbstractC81410i> m8888j(C81400d.Range<AbstractC81410i> link, TextLayoutResult textLayoutResult) {
        int iM257686p = TextLayoutResult.m257686p(textLayoutResult, textLayoutResult.m257703n() - 1, false, 2, null);
        if (link.m257468h() < iM257686p) {
            return C81400d.Range.m257461e(link, null, 0, Math.min(link.m257466f(), iM257686p), null, 11, null);
        }
        return null;
    }

    /* renamed from: k */
    public final Modifier m8889k(Modifier modifier, C81400d.Range<AbstractC81410i> range) {
        return C3244y0.m13758a(modifier, new h(range));
    }

    @NotNull
    /* renamed from: l */
    public final Function0<Boolean> m8890l() {
        return new j();
    }

    @NotNull
    /* renamed from: m, reason: from getter */
    public final C81400d getText() {
        return this.text;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: n */
    public final TextLayoutResult m8892n() {
        return (TextLayoutResult) this.textLayoutResult.getValue();
    }

    /* renamed from: o */
    public final void m8893o(AbstractC81410i link, InterfaceC3540v2 uriHandler) {
        InterfaceC81412j linkInteractionListener;
        Unit unit;
        if (!(link instanceof AbstractC81410i.b)) {
            if (!(link instanceof AbstractC81410i.a) || (linkInteractionListener = link.getLinkInteractionListener()) == null) {
                return;
            }
            linkInteractionListener.mo245856a(link);
            return;
        }
        InterfaceC81412j linkInteractionListener2 = link.getLinkInteractionListener();
        if (linkInteractionListener2 != null) {
            linkInteractionListener2.mo245856a(link);
            unit = Unit.f159932a;
        } else {
            unit = null;
        }
        if (unit == null) {
            try {
                uriHandler.mo15201a(((AbstractC81410i.b) link).getUrl());
            } catch (IllegalArgumentException unused) {
            }
        }
    }

    /* renamed from: p */
    public final SpanStyle m8894p(SpanStyle spanStyle, SpanStyle spanStyle2) {
        SpanStyle spanStyleM257579y;
        return (spanStyle == null || (spanStyleM257579y = spanStyle.m257579y(spanStyle2)) == null) ? spanStyle2 : spanStyleM257579y;
    }

    /* renamed from: q */
    public final InterfaceC3195l1 m8895q(C81400d.Range<AbstractC81410i> link) {
        TextLayoutResult textLayoutResultM8892n;
        C81400d.Range<AbstractC81410i> rangeM8888j;
        if (!m8890l().invoke().booleanValue() || (textLayoutResultM8892n = m8892n()) == null || (rangeM8888j = m8888j(link, textLayoutResultM8892n)) == null) {
            return null;
        }
        InterfaceC3195l1 interfaceC3195l1M257714z = textLayoutResultM8892n.m257714z(rangeM8888j.m257468h(), rangeM8888j.m257466f());
        C21063i c21063iM257693d = textLayoutResultM8892n.m257693d(rangeM8888j.m257468h());
        interfaceC3195l1M257714z.mo13470g(C21061g.m61904u(C21062h.m61909a(textLayoutResultM8892n.m257705q(rangeM8888j.m257468h()) == textLayoutResultM8892n.m257705q(rangeM8888j.m257466f() + (-1)) ? Math.min(textLayoutResultM8892n.m257693d(rangeM8888j.m257466f() - 1).m61930o(), c21063iM257693d.m61930o()) : 0.0f, c21063iM257693d.m61933r())));
        return interfaceC3195l1M257714z;
    }

    /* renamed from: r */
    public final void m8896r(TextLayoutResult textLayoutResult) {
        this.textLayoutResult.setValue(textLayoutResult);
    }

    /* renamed from: s */
    public final InterfaceC3172f2 m8897s(C81400d.Range<AbstractC81410i> link) {
        InterfaceC3195l1 interfaceC3195l1M8895q = m8895q(link);
        if (interfaceC3195l1M8895q != null) {
            return new i(interfaceC3195l1M8895q);
        }
        return null;
    }

    /* renamed from: t */
    public final Modifier m8898t(Modifier modifier, final C81400d.Range<AbstractC81410i> range) {
        return modifier.then(new TextRangeLayoutModifier(new InterfaceC2381f1() { // from class: androidx.compose.foundation.text.z0
            @Override // androidx.compose.foundation.text.InterfaceC2381f1
            /* renamed from: a */
            public final C2375d1 mo8980a(C2378e1 c2378e1) {
                return C2366a1.m8884u(this.f13748a, range, c2378e1);
            }
        }));
    }
}
