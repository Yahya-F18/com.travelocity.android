package androidx.compose.p019ui.node;

import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.draw.DrawCacheModifier;
import androidx.compose.p019ui.draw.DrawModifier;
import androidx.compose.p019ui.draw.InterfaceC3076d;
import androidx.compose.p019ui.focus.C3131o;
import androidx.compose.p019ui.focus.FocusEventModifier;
import androidx.compose.p019ui.focus.FocusOrderModifier;
import androidx.compose.p019ui.focus.FocusRequesterModifier;
import androidx.compose.p019ui.focus.InterfaceC3104a0;
import androidx.compose.p019ui.focus.InterfaceC3114f0;
import androidx.compose.p019ui.focus.InterfaceC3115g;
import androidx.compose.p019ui.focus.InterfaceC3136r;
import androidx.compose.p019ui.focus.InterfaceC3139u;
import androidx.compose.p019ui.input.pointer.PointerInputModifier;
import androidx.compose.p019ui.layout.InterfaceC3318j0;
import androidx.compose.p019ui.layout.InterfaceC3324l0;
import androidx.compose.p019ui.layout.InterfaceC3327m0;
import androidx.compose.p019ui.layout.InterfaceC3338r;
import androidx.compose.p019ui.layout.InterfaceC3340s;
import androidx.compose.p019ui.layout.InterfaceC3348w;
import androidx.compose.p019ui.layout.LayoutModifier;
import androidx.compose.p019ui.layout.OnGloballyPositionedModifier;
import androidx.compose.p019ui.layout.OnPlacedModifier;
import androidx.compose.p019ui.layout.OnRemeasuredModifier;
import androidx.compose.p019ui.layout.ParentDataModifier;
import androidx.compose.p019ui.layout.RemeasurementModifier;
import androidx.compose.p019ui.modifier.AbstractC3358c;
import androidx.compose.p019ui.modifier.AbstractC3361f;
import androidx.compose.p019ui.modifier.C3356a;
import androidx.compose.p019ui.modifier.C3363h;
import androidx.compose.p019ui.modifier.InterfaceC3362g;
import androidx.compose.p019ui.modifier.InterfaceC3364i;
import androidx.compose.p019ui.modifier.ModifierLocalConsumer;
import androidx.compose.p019ui.modifier.ModifierLocalProvider;
import androidx.compose.p019ui.node.InterfaceC3387m;
import androidx.compose.p019ui.semantics.SemanticsModifier;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.ModuleResponse;
import com.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys;
import java.util.HashSet;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import p226f1.InterfaceC26241c;
import p396l2.C42770s;
import p396l2.EnumC42771t;
import p396l2.InterfaceC42755d;
import p421m1.C45868m;
import p421m1.EnumC45872o;
import p461o1.C56809a;
import p500p0.C59138b;
import p501p1.AbstractC59275j;
import p501p1.C59269h;
import p501p1.C59285m0;
import p501p1.C59292p;
import p501p1.C59293p0;
import p501p1.C59295q0;
import p501p1.C59312z;
import p501p1.InterfaceC59256c1;
import p501p1.InterfaceC59268g1;
import p501p1.InterfaceC59290o;
import p501p1.InterfaceC59294q;
import p501p1.InterfaceC59306w;
import p501p1.InterfaceC59308x;
import p501p1.InterfaceC59309x0;
import p501p1.InterfaceC59313z0;
import p659v1.C77026k;
import p659v1.InterfaceC77038w;

/* compiled from: BackwardsCompatNode.kt */
@Metadata(m122959d1 = {"\u0000\u0086\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\b\u0000\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u00032\u00020\u00042\u00020\u00052\u00020\u00062\u00020\u00072\u00020\b2\u00020\t2\u00020\n2\u00020\u000b2\u00020\f2\u00020\r2\u00020\u000e2\u00020\u000fB\u000f\u0012\u0006\u0010\u0011\u001a\u00020\u0010¢\u0006\u0004\b\u0012\u0010\u0013J\u000f\u0010\u0015\u001a\u00020\u0014H\u0002¢\u0006\u0004\b\u0015\u0010\u0016J\u0017\u0010\u0019\u001a\u00020\u00142\u0006\u0010\u0018\u001a\u00020\u0017H\u0002¢\u0006\u0004\b\u0019\u0010\u001aJ\u000f\u0010\u001b\u001a\u00020\u0014H\u0002¢\u0006\u0004\b\u001b\u0010\u0016J\u001b\u0010\u001d\u001a\u00020\u00142\n\u0010\u0011\u001a\u0006\u0012\u0002\b\u00030\u001cH\u0002¢\u0006\u0004\b\u001d\u0010\u001eJ\u000f\u0010\u001f\u001a\u00020\u0014H\u0016¢\u0006\u0004\b\u001f\u0010\u0016J\u000f\u0010 \u001a\u00020\u0014H\u0016¢\u0006\u0004\b \u0010\u0016J\u000f\u0010!\u001a\u00020\u0014H\u0016¢\u0006\u0004\b!\u0010\u0016J\u000f\u0010\"\u001a\u00020\u0014H\u0000¢\u0006\u0004\b\"\u0010\u0016J\r\u0010#\u001a\u00020\u0014¢\u0006\u0004\b#\u0010\u0016J&\u0010,\u001a\u00020)*\u00020$2\u0006\u0010&\u001a\u00020%2\u0006\u0010(\u001a\u00020'H\u0016ø\u0001\u0000¢\u0006\u0004\b*\u0010+J#\u00101\u001a\u00020/*\u00020-2\u0006\u0010&\u001a\u00020.2\u0006\u00100\u001a\u00020/H\u0016¢\u0006\u0004\b1\u00102J#\u00104\u001a\u00020/*\u00020-2\u0006\u0010&\u001a\u00020.2\u0006\u00103\u001a\u00020/H\u0016¢\u0006\u0004\b4\u00102J#\u00105\u001a\u00020/*\u00020-2\u0006\u0010&\u001a\u00020.2\u0006\u00100\u001a\u00020/H\u0016¢\u0006\u0004\b5\u00102J#\u00106\u001a\u00020/*\u00020-2\u0006\u0010&\u001a\u00020.2\u0006\u00103\u001a\u00020/H\u0016¢\u0006\u0004\b6\u00102J\u0013\u00108\u001a\u00020\u0014*\u000207H\u0016¢\u0006\u0004\b8\u00109J\u0013\u0010;\u001a\u00020\u0014*\u00020:H\u0016¢\u0006\u0004\b;\u0010<J*\u0010C\u001a\u00020\u00142\u0006\u0010>\u001a\u00020=2\u0006\u0010@\u001a\u00020?2\u0006\u0010B\u001a\u00020AH\u0016ø\u0001\u0000¢\u0006\u0004\bC\u0010DJ\u000f\u0010E\u001a\u00020\u0014H\u0016¢\u0006\u0004\bE\u0010\u0016J\u000f\u0010F\u001a\u00020\u0017H\u0016¢\u0006\u0004\bF\u0010GJ\u000f\u0010H\u001a\u00020\u0017H\u0016¢\u0006\u0004\bH\u0010GJ\u001f\u0010L\u001a\u0004\u0018\u00010J*\u00020I2\b\u0010K\u001a\u0004\u0018\u00010JH\u0016¢\u0006\u0004\bL\u0010MJ\u0017\u0010P\u001a\u00020\u00142\u0006\u0010O\u001a\u00020NH\u0016¢\u0006\u0004\bP\u0010QJ\u001a\u0010U\u001a\u00020\u00142\u0006\u0010R\u001a\u00020AH\u0016ø\u0001\u0000¢\u0006\u0004\bS\u0010TJ\u0017\u0010V\u001a\u00020\u00142\u0006\u0010O\u001a\u00020NH\u0016¢\u0006\u0004\bV\u0010QJ\u0017\u0010Y\u001a\u00020\u00142\u0006\u0010X\u001a\u00020WH\u0016¢\u0006\u0004\bY\u0010ZJ\u0017\u0010]\u001a\u00020\u00142\u0006\u0010\\\u001a\u00020[H\u0016¢\u0006\u0004\b]\u0010^J\u000f\u0010`\u001a\u00020_H\u0016¢\u0006\u0004\b`\u0010aR*\u0010\u0011\u001a\u00020\u00102\u0006\u0010b\u001a\u00020\u00108\u0006@FX\u0086\u000e¢\u0006\u0012\n\u0004\bc\u0010d\u001a\u0004\be\u0010f\"\u0004\bg\u0010\u0013R\u0016\u0010j\u001a\u00020\u00178\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bh\u0010iR\u0018\u0010n\u001a\u0004\u0018\u00010k8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bl\u0010mR:\u0010x\u001a\u001a\u0012\b\u0012\u0006\u0012\u0002\b\u00030p0oj\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030p`q8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\br\u0010s\u001a\u0004\bt\u0010u\"\u0004\bv\u0010wR\u0018\u0010{\u001a\u0004\u0018\u00010N8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\by\u0010zR\u0014\u0010~\u001a\u00020I8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b|\u0010}R\u0017\u0010\u0082\u0001\u001a\u00020\u007f8VX\u0096\u0004¢\u0006\b\u001a\u0006\b\u0080\u0001\u0010\u0081\u0001R\u001c\u0010R\u001a\u00030\u0083\u00018VX\u0096\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\u0007\u001a\u0005\bc\u0010\u0084\u0001R\u0018\u0010\u0088\u0001\u001a\u00030\u0085\u00018VX\u0096\u0004¢\u0006\b\u001a\u0006\b\u0086\u0001\u0010\u0087\u0001R(\u0010\u008c\u0001\u001a\u00028\u0000\"\u0005\b\u0000\u0010\u0089\u0001*\b\u0012\u0004\u0012\u00028\u00000p8VX\u0096\u0004¢\u0006\b\u001a\u0006\b\u008a\u0001\u0010\u008b\u0001R\u0016\u0010\u008e\u0001\u001a\u00020\u00178VX\u0096\u0004¢\u0006\u0007\u001a\u0005\b\u008d\u0001\u0010G\u0082\u0002\u000b\n\u0005\b¡\u001e0\u0001\n\u0002\b!¨\u0006\u008f\u0001"}, m122960d2 = {"Landroidx/compose/ui/node/a;", "Lp1/x;", "Lp1/o;", "Lp1/g1;", "Lp1/c1;", "Landroidx/compose/ui/modifier/g;", "Landroidx/compose/ui/modifier/i;", "Lp1/z0;", "Lp1/w;", "Lp1/q;", "Landroidx/compose/ui/focus/g;", "Landroidx/compose/ui/focus/u;", "Landroidx/compose/ui/focus/a0;", "Lp1/x0;", "Landroidx/compose/ui/draw/d;", "Landroidx/compose/ui/Modifier$a;", "Landroidx/compose/ui/Modifier$Element;", ModuleResponse.JSON_PROPERTY_ELEMENT, "<init>", "(Landroidx/compose/ui/Modifier$Element;)V", "", "N1", "()V", "", "duringAttach", "K1", "(Z)V", "O1", "Landroidx/compose/ui/modifier/ModifierLocalProvider;", "Q1", "(Landroidx/compose/ui/modifier/ModifierLocalProvider;)V", "onAttach", "onDetach", "onMeasureResultChanged", "L1", "P1", "Landroidx/compose/ui/layout/m0;", "Landroidx/compose/ui/layout/j0;", "measurable", "Ll2/b;", "constraints", "Landroidx/compose/ui/layout/l0;", "measure-3p2s80s", "(Landroidx/compose/ui/layout/m0;Landroidx/compose/ui/layout/j0;J)Landroidx/compose/ui/layout/l0;", "measure", "Landroidx/compose/ui/layout/s;", "Landroidx/compose/ui/layout/r;", "", OTUXParamsKeys.OT_UX_HEIGHT, "minIntrinsicWidth", "(Landroidx/compose/ui/layout/s;Landroidx/compose/ui/layout/r;I)I", OTUXParamsKeys.OT_UX_WIDTH, "minIntrinsicHeight", "maxIntrinsicWidth", "maxIntrinsicHeight", "Lf1/c;", "draw", "(Lf1/c;)V", "Lv1/w;", "applySemantics", "(Lv1/w;)V", "Lm1/m;", "pointerEvent", "Lm1/o;", "pass", "Ll2/r;", "bounds", "R0", "(Lm1/m;Lm1/o;J)V", "m0", "D1", "()Z", "G", "Ll2/d;", "", "parentData", "modifyParentData", "(Ll2/d;Ljava/lang/Object;)Ljava/lang/Object;", "Landroidx/compose/ui/layout/w;", "coordinates", "onGloballyPositioned", "(Landroidx/compose/ui/layout/w;)V", "size", "onRemeasured-ozmzZPI", "(J)V", "onRemeasured", "onPlaced", "Landroidx/compose/ui/focus/f0;", "focusState", "onFocusEvent", "(Landroidx/compose/ui/focus/f0;)V", "Landroidx/compose/ui/focus/r;", "focusProperties", "h1", "(Landroidx/compose/ui/focus/r;)V", "", "toString", "()Ljava/lang/String;", "value", "d", "Landroidx/compose/ui/Modifier$Element;", "I1", "()Landroidx/compose/ui/Modifier$Element;", "M1", "e", "Z", "invalidateCache", "Landroidx/compose/ui/modifier/a;", PhoneLaunchActivity.TAG, "Landroidx/compose/ui/modifier/a;", "_providedValues", "Ljava/util/HashSet;", "Landroidx/compose/ui/modifier/c;", "Lkotlin/collections/HashSet;", "g", "Ljava/util/HashSet;", "J1", "()Ljava/util/HashSet;", "setReadValues", "(Ljava/util/HashSet;)V", "readValues", "h", "Landroidx/compose/ui/layout/w;", "lastOnPlacedCoordinates", "getDensity", "()Ll2/d;", "density", "Ll2/t;", "getLayoutDirection", "()Ll2/t;", "layoutDirection", "Ld1/m;", "()J", "Landroidx/compose/ui/modifier/f;", "L", "()Landroidx/compose/ui/modifier/f;", "providedValues", "T", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Landroidx/compose/ui/modifier/c;)Ljava/lang/Object;", "current", "d0", "isValidOwnerScope", "ui_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: androidx.compose.ui.node.a */
/* loaded from: classes.dex */
public final class C3375a extends Modifier.AbstractC3066a implements InterfaceC59308x, InterfaceC59290o, InterfaceC59268g1, InterfaceC59256c1, InterfaceC3362g, InterfaceC3364i, InterfaceC59313z0, InterfaceC59306w, InterfaceC59294q, InterfaceC3115g, InterfaceC3139u, InterfaceC3104a0, InterfaceC59309x0, InterfaceC3076d {

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public Modifier.Element element;

    /* renamed from: e, reason: from kotlin metadata */
    public boolean invalidateCache;

    /* renamed from: f, reason: from kotlin metadata */
    public C3356a _providedValues;

    /* renamed from: g, reason: from kotlin metadata */
    @NotNull
    public HashSet<AbstractC3358c<?>> readValues;

    /* renamed from: h, reason: from kotlin metadata */
    public InterfaceC3348w lastOnPlacedCoordinates;

    /* compiled from: BackwardsCompatNode.kt */
    @Metadata(m122959d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, m122960d2 = {"<anonymous>", "", "invoke"}, m122961k = 3, m122962mv = {1, 8, 0}, m122964xi = 48)
    /* renamed from: androidx.compose.ui.node.a$a */
    public static final class a extends Lambda implements Function0<Unit> {
        public a() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f159932a;
        }

        /* renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            C3375a.this.m14348P1();
        }
    }

    /* compiled from: BackwardsCompatNode.kt */
    @Metadata(m122959d1 = {"\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, m122960d2 = {"androidx/compose/ui/node/a$b", "Landroidx/compose/ui/node/m$b;", "", "l", "()V", "ui_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: androidx.compose.ui.node.a$b */
    public static final class b implements InterfaceC3387m.b {
        public b() {
        }

        @Override // androidx.compose.p019ui.node.InterfaceC3387m.b
        /* renamed from: l */
        public void mo14291l() {
            if (C3375a.this.lastOnPlacedCoordinates == null) {
                C3375a c3375a = C3375a.this;
                c3375a.onPlaced(C59269h.m185266h(c3375a, C59293p0.m185387a(128)));
            }
        }
    }

    /* compiled from: BackwardsCompatNode.kt */
    @Metadata(m122959d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, m122960d2 = {"<anonymous>", "", "invoke"}, m122961k = 3, m122962mv = {1, 8, 0}, m122964xi = 48)
    /* renamed from: androidx.compose.ui.node.a$c */
    public static final class c extends Lambda implements Function0<Unit> {

        /* renamed from: d */
        public final /* synthetic */ Modifier.Element f18993d;

        /* renamed from: e */
        public final /* synthetic */ C3375a f18994e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(Modifier.Element element, C3375a c3375a) {
            super(0);
            this.f18993d = element;
            this.f18994e = c3375a;
        }

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f159932a;
        }

        /* renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            ((DrawCacheModifier) this.f18993d).onBuildCache(this.f18994e);
        }
    }

    /* compiled from: BackwardsCompatNode.kt */
    @Metadata(m122959d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, m122960d2 = {"<anonymous>", "", "invoke"}, m122961k = 3, m122962mv = {1, 8, 0}, m122964xi = 48)
    /* renamed from: androidx.compose.ui.node.a$d */
    public static final class d extends Lambda implements Function0<Unit> {
        public d() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f159932a;
        }

        /* renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            Modifier.Element element = C3375a.this.getElement();
            Intrinsics.m123813h(element, "null cannot be cast to non-null type androidx.compose.ui.modifier.ModifierLocalConsumer");
            ((ModifierLocalConsumer) element).onModifierLocalsUpdated(C3375a.this);
        }
    }

    public C3375a(@NotNull Modifier.Element element) {
        setKindSet$ui_release(C59295q0.m185393f(element));
        this.element = element;
        this.invalidateCache = true;
        this.readValues = new HashSet<>();
    }

    @Override // p501p1.InterfaceC59256c1
    /* renamed from: D1 */
    public boolean mo9030D1() {
        Modifier.Element element = this.element;
        Intrinsics.m123813h(element, "null cannot be cast to non-null type androidx.compose.ui.input.pointer.PointerInputModifier");
        return ((PointerInputModifier) element).getPointerInputFilter().mo13873c();
    }

    @Override // p501p1.InterfaceC59256c1
    /* renamed from: G */
    public boolean mo14340G() {
        Modifier.Element element = this.element;
        Intrinsics.m123813h(element, "null cannot be cast to non-null type androidx.compose.ui.input.pointer.PointerInputModifier");
        return ((PointerInputModifier) element).getPointerInputFilter().m144403a();
    }

    @NotNull
    /* renamed from: I1, reason: from getter */
    public final Modifier.Element getElement() {
        return this.element;
    }

    @NotNull
    /* renamed from: J1 */
    public final HashSet<AbstractC3358c<?>> m14342J1() {
        return this.readValues;
    }

    /* renamed from: K1 */
    public final void m14343K1(boolean duringAttach) {
        if (!getIsAttached()) {
            C56809a.m177183b("initializeModifier called on unattached node");
        }
        Modifier.Element element = this.element;
        if ((C59293p0.m185387a(32) & getKindSet()) != 0) {
            if (element instanceof ModifierLocalConsumer) {
                sideEffect(new a());
            }
            if (element instanceof ModifierLocalProvider) {
                m14349Q1((ModifierLocalProvider) element);
            }
        }
        if ((C59293p0.m185387a(4) & getKindSet()) != 0) {
            if (element instanceof DrawCacheModifier) {
                this.invalidateCache = true;
            }
            if (!duringAttach) {
                C59312z.m185494a(this);
            }
        }
        if ((C59293p0.m185387a(2) & getKindSet()) != 0) {
            if (C3376b.m14354e(this)) {
                AbstractC3386l coordinator = getCoordinator();
                Intrinsics.m123812g(coordinator);
                ((C3379e) coordinator).m14389K3(this);
                coordinator.m14652a3();
            }
            if (!duringAttach) {
                C59312z.m185494a(this);
                C59269h.m185271m(this).m14220H0();
            }
        }
        if (element instanceof RemeasurementModifier) {
            ((RemeasurementModifier) element).onRemeasurementAvailable(C59269h.m185271m(this));
        }
        if ((C59293p0.m185387a(128) & getKindSet()) != 0) {
            if ((element instanceof OnRemeasuredModifier) && C3376b.m14354e(this)) {
                C59269h.m185271m(this).m14220H0();
            }
            if (element instanceof OnPlacedModifier) {
                this.lastOnPlacedCoordinates = null;
                if (C3376b.m14354e(this)) {
                    C59269h.m185272n(this).mo14701g(new b());
                }
            }
        }
        if ((C59293p0.m185387a(256) & getKindSet()) != 0 && (element instanceof OnGloballyPositionedModifier) && C3376b.m14354e(this)) {
            C59269h.m185271m(this).m14220H0();
        }
        if (element instanceof FocusRequesterModifier) {
            ((FocusRequesterModifier) element).getFocusRequester().m13094f().m185067c(this);
        }
        if ((C59293p0.m185387a(16) & getKindSet()) != 0 && (element instanceof PointerInputModifier)) {
            ((PointerInputModifier) element).getPointerInputFilter().m144405f(getCoordinator());
        }
        if ((C59293p0.m185387a(8) & getKindSet()) != 0) {
            C59269h.m185272n(this).mo14715y();
        }
    }

    @Override // androidx.compose.p019ui.modifier.InterfaceC3362g
    @NotNull
    /* renamed from: L */
    public AbstractC3361f getProvidedValues() {
        C3356a c3356a = this._providedValues;
        return c3356a != null ? c3356a : C3363h.m14183a();
    }

    /* renamed from: L1 */
    public final void m14344L1() {
        this.invalidateCache = true;
        C59292p.m185386a(this);
    }

    /* renamed from: M1 */
    public final void m14345M1(@NotNull Modifier.Element element) {
        if (getIsAttached()) {
            m14346N1();
        }
        this.element = element;
        setKindSet$ui_release(C59295q0.m185393f(element));
        if (getIsAttached()) {
            m14343K1(false);
        }
    }

    /* renamed from: N1 */
    public final void m14346N1() {
        if (!getIsAttached()) {
            C56809a.m177183b("unInitializeModifier called on unattached node");
        }
        Modifier.Element element = this.element;
        if ((C59293p0.m185387a(32) & getKindSet()) != 0) {
            if (element instanceof ModifierLocalProvider) {
                C59269h.m185272n(this).getModifierLocalManager().m14178d(this, ((ModifierLocalProvider) element).getKey());
            }
            if (element instanceof ModifierLocalConsumer) {
                ((ModifierLocalConsumer) element).onModifierLocalsUpdated(C3376b.f18996a);
            }
        }
        if ((C59293p0.m185387a(8) & getKindSet()) != 0) {
            C59269h.m185272n(this).mo14715y();
        }
        if (element instanceof FocusRequesterModifier) {
            ((FocusRequesterModifier) element).getFocusRequester().m13094f().m185085w(this);
        }
    }

    /* renamed from: O1 */
    public final void m14347O1() {
        Modifier.Element element = this.element;
        if (element instanceof DrawCacheModifier) {
            C59269h.m185272n(this).getSnapshotObserver().m185483i(this, C3376b.f18997b, new c(element, this));
        }
        this.invalidateCache = false;
    }

    /* renamed from: P1 */
    public final void m14348P1() {
        if (getIsAttached()) {
            this.readValues.clear();
            C59269h.m185272n(this).getSnapshotObserver().m185483i(this, C3376b.f18998c, new d());
        }
    }

    /* renamed from: Q1 */
    public final void m14349Q1(ModifierLocalProvider<?> element) {
        C3356a c3356a = this._providedValues;
        if (c3356a != null && c3356a.mo14168a(element.getKey())) {
            c3356a.m14171d(element);
            C59269h.m185272n(this).getModifierLocalManager().m14180f(this, element.getKey());
        } else {
            this._providedValues = new C3356a(element);
            if (C3376b.m14354e(this)) {
                C59269h.m185272n(this).getModifierLocalManager().m14175a(this, element.getKey());
            }
        }
    }

    @Override // p501p1.InterfaceC59256c1
    /* renamed from: R0 */
    public void mo6698R0(@NotNull C45868m pointerEvent, @NotNull EnumC45872o pass, long bounds) {
        Modifier.Element element = this.element;
        Intrinsics.m123813h(element, "null cannot be cast to non-null type androidx.compose.ui.input.pointer.PointerInputModifier");
        ((PointerInputModifier) element).getPointerInputFilter().mo13875e(pointerEvent, pass, bounds);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v10, types: [androidx.compose.ui.Modifier$a] */
    /* JADX WARN: Type inference failed for: r2v11, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r2v12 */
    /* JADX WARN: Type inference failed for: r2v13 */
    /* JADX WARN: Type inference failed for: r2v14 */
    /* JADX WARN: Type inference failed for: r2v15 */
    /* JADX WARN: Type inference failed for: r2v16 */
    /* JADX WARN: Type inference failed for: r2v17 */
    /* JADX WARN: Type inference failed for: r2v6 */
    /* JADX WARN: Type inference failed for: r2v7, types: [androidx.compose.ui.Modifier$a] */
    /* JADX WARN: Type inference failed for: r2v9 */
    /* JADX WARN: Type inference failed for: r4v0 */
    /* JADX WARN: Type inference failed for: r4v1 */
    /* JADX WARN: Type inference failed for: r4v10 */
    /* JADX WARN: Type inference failed for: r4v11 */
    /* JADX WARN: Type inference failed for: r4v2 */
    /* JADX WARN: Type inference failed for: r4v3, types: [p0.b] */
    /* JADX WARN: Type inference failed for: r4v4 */
    /* JADX WARN: Type inference failed for: r4v5 */
    /* JADX WARN: Type inference failed for: r4v6, types: [p0.b] */
    /* JADX WARN: Type inference failed for: r4v8 */
    /* JADX WARN: Type inference failed for: r4v9 */
    @Override // androidx.compose.p019ui.modifier.InterfaceC3362g, androidx.compose.p019ui.modifier.InterfaceC3364i
    /* renamed from: a */
    public <T> T mo14181a(@NotNull AbstractC3358c<T> abstractC3358c) {
        C59285m0 nodes;
        this.readValues.add(abstractC3358c);
        int iM185387a = C59293p0.m185387a(32);
        if (!getNode().getIsAttached()) {
            throw new IllegalStateException("visitAncestors called on an unattached node");
        }
        Modifier.AbstractC3066a parent = getNode().getParent();
        LayoutNode layoutNodeM185271m = C59269h.m185271m(this);
        while (layoutNodeM185271m != null) {
            if ((layoutNodeM185271m.getNodes().getHead().getAggregateChildKindSet() & iM185387a) != 0) {
                while (parent != null) {
                    if ((parent.getKindSet() & iM185387a) != 0) {
                        AbstractC59275j abstractC59275jM185265g = parent;
                        ?? c59138b = 0;
                        while (abstractC59275jM185265g != 0) {
                            if (abstractC59275jM185265g instanceof InterfaceC3362g) {
                                InterfaceC3362g interfaceC3362g = (InterfaceC3362g) abstractC59275jM185265g;
                                if (interfaceC3362g.getProvidedValues().mo14168a(abstractC3358c)) {
                                    return (T) interfaceC3362g.getProvidedValues().mo14169b(abstractC3358c);
                                }
                            } else if ((abstractC59275jM185265g.getKindSet() & iM185387a) != 0 && (abstractC59275jM185265g instanceof AbstractC59275j)) {
                                Modifier.AbstractC3066a delegate = abstractC59275jM185265g.getDelegate();
                                int i14 = 0;
                                abstractC59275jM185265g = abstractC59275jM185265g;
                                c59138b = c59138b;
                                while (delegate != null) {
                                    if ((delegate.getKindSet() & iM185387a) != 0) {
                                        i14++;
                                        c59138b = c59138b;
                                        if (i14 == 1) {
                                            abstractC59275jM185265g = delegate;
                                        } else {
                                            if (c59138b == 0) {
                                                c59138b = new C59138b(new Modifier.AbstractC3066a[16], 0);
                                            }
                                            if (abstractC59275jM185265g != 0) {
                                                c59138b.m185067c(abstractC59275jM185265g);
                                                abstractC59275jM185265g = 0;
                                            }
                                            c59138b.m185067c(delegate);
                                        }
                                    }
                                    delegate = delegate.getChild();
                                    abstractC59275jM185265g = abstractC59275jM185265g;
                                    c59138b = c59138b;
                                }
                                if (i14 == 1) {
                                }
                            }
                            abstractC59275jM185265g = C59269h.m185265g(c59138b);
                        }
                    }
                    parent = parent.getParent();
                }
            }
            layoutNodeM185271m = layoutNodeM185271m.m14301q0();
            parent = (layoutNodeM185271m == null || (nodes = layoutNodeM185271m.getNodes()) == null) ? null : nodes.getTail();
        }
        return abstractC3358c.m14173a().invoke();
    }

    @Override // p501p1.InterfaceC59268g1
    public void applySemantics(@NotNull InterfaceC77038w interfaceC77038w) {
        Modifier.Element element = this.element;
        Intrinsics.m123813h(element, "null cannot be cast to non-null type androidx.compose.ui.semantics.SemanticsModifier");
        C77026k semanticsConfiguration = ((SemanticsModifier) element).getSemanticsConfiguration();
        Intrinsics.m123813h(interfaceC77038w, "null cannot be cast to non-null type androidx.compose.ui.semantics.SemanticsConfiguration");
        ((C77026k) interfaceC77038w).m241480j(semanticsConfiguration);
    }

    @Override // androidx.compose.p019ui.draw.InterfaceC3076d
    /* renamed from: d */
    public long mo12829d() {
        return C42770s.m134855e(C59269h.m185266h(this, C59293p0.m185387a(128)).mo14052b());
    }

    @Override // p501p1.InterfaceC59309x0
    /* renamed from: d0 */
    public boolean mo14271d0() {
        return getIsAttached();
    }

    @Override // p501p1.InterfaceC59290o
    public void draw(@NotNull InterfaceC26241c interfaceC26241c) {
        Modifier.Element element = this.element;
        Intrinsics.m123813h(element, "null cannot be cast to non-null type androidx.compose.ui.draw.DrawModifier");
        DrawModifier drawModifier = (DrawModifier) element;
        if (this.invalidateCache && (element instanceof DrawCacheModifier)) {
            m14347O1();
        }
        drawModifier.draw(interfaceC26241c);
    }

    @Override // androidx.compose.p019ui.draw.InterfaceC3076d
    @NotNull
    public InterfaceC42755d getDensity() {
        return C59269h.m185271m(this).getDensity();
    }

    @Override // androidx.compose.p019ui.draw.InterfaceC3076d
    @NotNull
    public EnumC42771t getLayoutDirection() {
        return C59269h.m185271m(this).getLayoutDirection();
    }

    @Override // androidx.compose.p019ui.focus.InterfaceC3139u
    /* renamed from: h1 */
    public void mo6733h1(@NotNull InterfaceC3136r focusProperties) {
        Modifier.Element element = this.element;
        if (!(element instanceof FocusOrderModifier)) {
            C56809a.m177183b("applyFocusProperties called on wrong node");
        }
        ((FocusOrderModifier) element).populateFocusOrder(new C3131o(focusProperties));
    }

    @Override // p501p1.InterfaceC59256c1
    /* renamed from: m0 */
    public void mo6710m0() {
        Modifier.Element element = this.element;
        Intrinsics.m123813h(element, "null cannot be cast to non-null type androidx.compose.ui.input.pointer.PointerInputModifier");
        ((PointerInputModifier) element).getPointerInputFilter().mo13874d();
    }

    @Override // p501p1.InterfaceC59308x
    public int maxIntrinsicHeight(@NotNull InterfaceC3340s interfaceC3340s, @NotNull InterfaceC3338r interfaceC3338r, int i14) {
        Modifier.Element element = this.element;
        Intrinsics.m123813h(element, "null cannot be cast to non-null type androidx.compose.ui.layout.LayoutModifier");
        return ((LayoutModifier) element).maxIntrinsicHeight(interfaceC3340s, interfaceC3338r, i14);
    }

    @Override // p501p1.InterfaceC59308x
    public int maxIntrinsicWidth(@NotNull InterfaceC3340s interfaceC3340s, @NotNull InterfaceC3338r interfaceC3338r, int i14) {
        Modifier.Element element = this.element;
        Intrinsics.m123813h(element, "null cannot be cast to non-null type androidx.compose.ui.layout.LayoutModifier");
        return ((LayoutModifier) element).maxIntrinsicWidth(interfaceC3340s, interfaceC3338r, i14);
    }

    @Override // p501p1.InterfaceC59308x
    @NotNull
    /* renamed from: measure-3p2s80s */
    public InterfaceC3324l0 mo279706measure3p2s80s(@NotNull InterfaceC3327m0 interfaceC3327m0, @NotNull InterfaceC3318j0 interfaceC3318j0, long j14) {
        Modifier.Element element = this.element;
        Intrinsics.m123813h(element, "null cannot be cast to non-null type androidx.compose.ui.layout.LayoutModifier");
        return ((LayoutModifier) element).mo279705measure3p2s80s(interfaceC3327m0, interfaceC3318j0, j14);
    }

    @Override // p501p1.InterfaceC59308x
    public int minIntrinsicHeight(@NotNull InterfaceC3340s interfaceC3340s, @NotNull InterfaceC3338r interfaceC3338r, int i14) {
        Modifier.Element element = this.element;
        Intrinsics.m123813h(element, "null cannot be cast to non-null type androidx.compose.ui.layout.LayoutModifier");
        return ((LayoutModifier) element).minIntrinsicHeight(interfaceC3340s, interfaceC3338r, i14);
    }

    @Override // p501p1.InterfaceC59308x
    public int minIntrinsicWidth(@NotNull InterfaceC3340s interfaceC3340s, @NotNull InterfaceC3338r interfaceC3338r, int i14) {
        Modifier.Element element = this.element;
        Intrinsics.m123813h(element, "null cannot be cast to non-null type androidx.compose.ui.layout.LayoutModifier");
        return ((LayoutModifier) element).minIntrinsicWidth(interfaceC3340s, interfaceC3338r, i14);
    }

    @Override // p501p1.InterfaceC59313z0
    public Object modifyParentData(@NotNull InterfaceC42755d interfaceC42755d, Object obj) {
        Modifier.Element element = this.element;
        Intrinsics.m123813h(element, "null cannot be cast to non-null type androidx.compose.ui.layout.ParentDataModifier");
        return ((ParentDataModifier) element).modifyParentData(interfaceC42755d, obj);
    }

    @Override // androidx.compose.p019ui.Modifier.AbstractC3066a
    public void onAttach() {
        m14343K1(true);
    }

    @Override // androidx.compose.p019ui.Modifier.AbstractC3066a
    public void onDetach() {
        m14346N1();
    }

    @Override // androidx.compose.p019ui.focus.InterfaceC3115g
    public void onFocusEvent(@NotNull InterfaceC3114f0 focusState) {
        Modifier.Element element = this.element;
        if (!(element instanceof FocusEventModifier)) {
            C56809a.m177183b("onFocusEvent called on wrong node");
        }
        ((FocusEventModifier) element).onFocusEvent(focusState);
    }

    @Override // p501p1.InterfaceC59294q
    public void onGloballyPositioned(@NotNull InterfaceC3348w coordinates) {
        Modifier.Element element = this.element;
        Intrinsics.m123813h(element, "null cannot be cast to non-null type androidx.compose.ui.layout.OnGloballyPositionedModifier");
        ((OnGloballyPositionedModifier) element).onGloballyPositioned(coordinates);
    }

    @Override // p501p1.InterfaceC59290o
    public void onMeasureResultChanged() {
        this.invalidateCache = true;
        C59292p.m185386a(this);
    }

    @Override // p501p1.InterfaceC59306w
    public void onPlaced(@NotNull InterfaceC3348w coordinates) {
        this.lastOnPlacedCoordinates = coordinates;
        Modifier.Element element = this.element;
        if (element instanceof OnPlacedModifier) {
            ((OnPlacedModifier) element).onPlaced(coordinates);
        }
    }

    @Override // p501p1.InterfaceC59306w
    /* renamed from: onRemeasured-ozmzZPI */
    public void mo279716onRemeasuredozmzZPI(long size) {
        Modifier.Element element = this.element;
        if (element instanceof OnRemeasuredModifier) {
            ((OnRemeasuredModifier) element).mo279800onRemeasuredozmzZPI(size);
        }
    }

    @NotNull
    public String toString() {
        return this.element.toString();
    }
}
