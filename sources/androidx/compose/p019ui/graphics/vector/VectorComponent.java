package androidx.compose.p019ui.graphics.vector;

import androidx.compose.p019ui.graphics.C3159c1;
import androidx.compose.p019ui.graphics.C3186j0;
import androidx.compose.p019ui.graphics.InterfaceC3155b1;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.C53513x2;
import kotlin.InterfaceC53449i1;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import p165d1.C21061g;
import p165d1.C21067m;
import p226f1.InterfaceC26242d;
import p226f1.InterfaceC26244f;
import p306i1.C33479j;
import p396l2.C42770s;

/* compiled from: Vector.kt */
@Metadata(m122959d1 = {"\u0000d\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u000e\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0012\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0000\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J#\u0010\f\u001a\u00020\u000b*\u00020\u00062\u0006\u0010\b\u001a\u00020\u00072\b\u0010\n\u001a\u0004\u0018\u00010\t¢\u0006\u0004\b\f\u0010\rJ\u0013\u0010\u000e\u001a\u00020\u000b*\u00020\u0006H\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ\u000f\u0010\u0011\u001a\u00020\u0010H\u0016¢\u0006\u0004\b\u0011\u0010\u0012J\u000f\u0010\u0013\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\u0013\u0010\u0014R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018R\"\u0010\u001e\u001a\u00020\u00108\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u001b\u0010\u0012\"\u0004\b\u001c\u0010\u001dR\u0016\u0010\"\u001a\u00020\u001f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b \u0010!R\u0014\u0010$\u001a\u00020#8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b$\u0010%R(\u0010-\u001a\b\u0012\u0004\u0012\u00020\u000b0&8\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b'\u0010(\u001a\u0004\b)\u0010*\"\u0004\b+\u0010,R/\u00105\u001a\u0004\u0018\u00010\t2\b\u0010.\u001a\u0004\u0018\u00010\t8@@@X\u0080\u008e\u0002¢\u0006\u0012\n\u0004\b/\u00100\u001a\u0004\b1\u00102\"\u0004\b3\u00104R\u0018\u00108\u001a\u0004\u0018\u00010\t8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b6\u00107R1\u0010>\u001a\u0002092\u0006\u0010.\u001a\u0002098@@@X\u0080\u008e\u0002ø\u0001\u0000ø\u0001\u0001¢\u0006\u0012\n\u0004\b\u0013\u00100\u001a\u0004\b:\u0010;\"\u0004\b<\u0010=R\u001c\u0010@\u001a\u0002098\u0002@\u0002X\u0082\u000eø\u0001\u0000ø\u0001\u0001¢\u0006\u0006\n\u0004\b\f\u0010?R\u0016\u0010C\u001a\u00020\u00078\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bA\u0010BR\u0016\u0010D\u001a\u00020\u00078\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b1\u0010BR%\u0010H\u001a\u0013\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u000b0E¢\u0006\u0002\bF8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0017\u0010GR\u001a\u0010K\u001a\u00020I8@X\u0080\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\u0006\u001a\u0004\bA\u0010J\u0082\u0002\u000b\n\u0005\b¡\u001e0\u0001\n\u0002\b!¨\u0006L"}, m122960d2 = {"Landroidx/compose/ui/graphics/vector/VectorComponent;", "Landroidx/compose/ui/graphics/vector/c;", "Landroidx/compose/ui/graphics/vector/a;", "root", "<init>", "(Landroidx/compose/ui/graphics/vector/a;)V", "Lf1/f;", "", "alpha", "Landroidx/compose/ui/graphics/j0;", "colorFilter", "", "i", "(Lf1/f;FLandroidx/compose/ui/graphics/j0;)V", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lf1/f;)V", "", "toString", "()Ljava/lang/String;", "h", "()V", "b", "Landroidx/compose/ui/graphics/vector/a;", "l", "()Landroidx/compose/ui/graphics/vector/a;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Ljava/lang/String;", "getName", "p", "(Ljava/lang/String;)V", "name", "", "d", "Z", "isDirty", "Landroidx/compose/ui/graphics/vector/DrawCache;", "cacheDrawScope", "Landroidx/compose/ui/graphics/vector/DrawCache;", "Lkotlin/Function0;", "e", "Lkotlin/jvm/functions/Function0;", "getInvalidateCallback$ui_release", "()Lkotlin/jvm/functions/Function0;", "o", "(Lkotlin/jvm/functions/Function0;)V", "invalidateCallback", "<set-?>", PhoneLaunchActivity.TAG, "Ln0/i1;", "k", "()Landroidx/compose/ui/graphics/j0;", "n", "(Landroidx/compose/ui/graphics/j0;)V", "intrinsicColorFilter", "g", "Landroidx/compose/ui/graphics/j0;", "tintFilter", "Ld1/m;", "m", "()J", "q", "(J)V", "viewportSize", "J", "previousDrawSize", "j", "F", "rootScaleX", "rootScaleY", "Lkotlin/Function1;", "Lkotlin/ExtensionFunctionType;", "Lkotlin/jvm/functions/Function1;", "drawVectorBlock", "Landroidx/compose/ui/graphics/c1;", "()I", "cacheBitmapConfig", "ui_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes.dex */
public final class VectorComponent extends AbstractC3236c {

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final C3234a root;

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public String name;

    @NotNull
    private final DrawCache cacheDrawScope;

    /* renamed from: d, reason: from kotlin metadata */
    public boolean isDirty;

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public Function0<Unit> invalidateCallback;

    /* renamed from: f, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC53449i1 intrinsicColorFilter;

    /* renamed from: g, reason: from kotlin metadata */
    public C3186j0 tintFilter;

    /* renamed from: h, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC53449i1 viewportSize;

    /* renamed from: i, reason: from kotlin metadata */
    public long previousDrawSize;

    /* renamed from: j, reason: from kotlin metadata */
    public float rootScaleX;

    /* renamed from: k, reason: from kotlin metadata */
    public float rootScaleY;

    /* renamed from: l, reason: from kotlin metadata */
    @NotNull
    public final Function1<InterfaceC26244f, Unit> drawVectorBlock;

    /* compiled from: Vector.kt */
    @Metadata(m122959d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m122960d2 = {"Landroidx/compose/ui/graphics/vector/c;", "it", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Landroidx/compose/ui/graphics/vector/c;)V"}, m122961k = 3, m122962mv = {1, 8, 0})
    /* renamed from: androidx.compose.ui.graphics.vector.VectorComponent$a */
    public static final class C3230a extends Lambda implements Function1<AbstractC3236c, Unit> {
        public C3230a() {
            super(1);
        }

        /* renamed from: a */
        public final void m13630a(@NotNull AbstractC3236c abstractC3236c) {
            VectorComponent.this.m13620h();
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(AbstractC3236c abstractC3236c) {
            m13630a(abstractC3236c);
            return Unit.f159932a;
        }
    }

    /* compiled from: Vector.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\u0010\u0004\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lf1/f;", "", "invoke", "(Lf1/f;)V", "<anonymous>"}, m122961k = 3, m122962mv = {1, 8, 0})
    @SourceDebugExtension
    /* renamed from: androidx.compose.ui.graphics.vector.VectorComponent$b */
    public static final class C3231b extends Lambda implements Function1<InterfaceC26244f, Unit> {
        public C3231b() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC26244f interfaceC26244f) {
            invoke2(interfaceC26244f);
            return Unit.f159932a;
        }

        /* renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2(@NotNull InterfaceC26244f interfaceC26244f) {
            C3234a root = VectorComponent.this.getRoot();
            VectorComponent vectorComponent = VectorComponent.this;
            float f14 = vectorComponent.rootScaleX;
            float f15 = vectorComponent.rootScaleY;
            long jM61908c = C21061g.INSTANCE.m61908c();
            InterfaceC26242d drawContext = interfaceC26244f.getDrawContext();
            long jMo77859d = drawContext.mo77859d();
            drawContext.mo77857b().mo13211v();
            try {
                drawContext.getTransform().mo77871e(f14, f15, jM61908c);
                root.mo13619a(interfaceC26244f);
            } finally {
                drawContext.mo77857b().mo13207n();
                drawContext.mo77860e(jMo77859d);
            }
        }
    }

    /* compiled from: Vector.kt */
    @Metadata(m122959d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, m122960d2 = {"<anonymous>", "", "invoke"}, m122961k = 3, m122962mv = {1, 8, 0}, m122964xi = 48)
    /* renamed from: androidx.compose.ui.graphics.vector.VectorComponent$c */
    public static final class C3232c extends Lambda implements Function0<Unit> {

        /* renamed from: d */
        public static final C3232c f18265d = new C3232c();

        public C3232c() {
            super(0);
        }

        /* renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
        }

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f159932a;
        }
    }

    public VectorComponent(@NotNull C3234a c3234a) {
        super(null);
        this.root = c3234a;
        c3234a.mo13646d(new C3230a());
        this.name = "";
        this.isDirty = true;
        this.cacheDrawScope = new DrawCache();
        this.invalidateCallback = C3232c.f18265d;
        this.intrinsicColorFilter = C53513x2.m167685f(null, null, 2, null);
        C21067m.Companion companion = C21067m.INSTANCE;
        this.viewportSize = C53513x2.m167685f(C21067m.m61962c(companion.m61975b()), null, 2, null);
        this.previousDrawSize = companion.m61974a();
        this.rootScaleX = 1.0f;
        this.rootScaleY = 1.0f;
        this.drawVectorBlock = new C3231b();
    }

    @Override // androidx.compose.p019ui.graphics.vector.AbstractC3236c
    /* renamed from: a */
    public void mo13619a(@NotNull InterfaceC26244f interfaceC26244f) {
        m13621i(interfaceC26244f, 1.0f, null);
    }

    /* renamed from: h */
    public final void m13620h() {
        this.isDirty = true;
        this.invalidateCallback.invoke();
    }

    /* renamed from: i */
    public final void m13621i(@NotNull InterfaceC26244f interfaceC26244f, float f14, C3186j0 c3186j0) {
        InterfaceC26244f interfaceC26244f2;
        int iM13247a = (this.root.getIsTintable() && this.root.getTintColor() != 16 && C33479j.m99345f(m13623k()) && C33479j.m99345f(c3186j0)) ? C3159c1.INSTANCE.m13247a() : C3159c1.INSTANCE.m13248b();
        if (!this.isDirty && C21067m.m61965f(this.previousDrawSize, interfaceC26244f.mo77893d()) && C3159c1.m13243i(iM13247a, m13622j())) {
            interfaceC26244f2 = interfaceC26244f;
        } else {
            this.tintFilter = C3159c1.m13243i(iM13247a, C3159c1.INSTANCE.m13247a()) ? C3186j0.Companion.m13415c(C3186j0.INSTANCE, this.root.getTintColor(), 0, 2, null) : null;
            this.rootScaleX = C21067m.m61968i(interfaceC26244f.mo77893d()) / C21067m.m61968i(m13625m());
            this.rootScaleY = C21067m.m61966g(interfaceC26244f.mo77893d()) / C21067m.m61966g(m13625m());
            interfaceC26244f2 = interfaceC26244f;
            this.cacheDrawScope.m13613b(iM13247a, C42770s.m134851a((int) Math.ceil(C21067m.m61968i(interfaceC26244f.mo77893d())), (int) Math.ceil(C21067m.m61966g(interfaceC26244f.mo77893d()))), interfaceC26244f2, interfaceC26244f.getLayoutDirection(), this.drawVectorBlock);
            this.isDirty = false;
            this.previousDrawSize = interfaceC26244f2.mo77893d();
        }
        if (c3186j0 == null) {
            c3186j0 = m13623k() != null ? m13623k() : this.tintFilter;
        }
        this.cacheDrawScope.m13614c(interfaceC26244f2, f14, c3186j0);
    }

    /* renamed from: j */
    public final int m13622j() {
        InterfaceC3155b1 mCachedImage = this.cacheDrawScope.getMCachedImage();
        return mCachedImage != null ? mCachedImage.mo13105b() : C3159c1.INSTANCE.m13248b();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: k */
    public final C3186j0 m13623k() {
        return (C3186j0) this.intrinsicColorFilter.getValue();
    }

    @NotNull
    /* renamed from: l, reason: from getter */
    public final C3234a getRoot() {
        return this.root;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: m */
    public final long m13625m() {
        return ((C21067m) this.viewportSize.getValue()).getPackedValue();
    }

    /* renamed from: n */
    public final void m13626n(C3186j0 c3186j0) {
        this.intrinsicColorFilter.setValue(c3186j0);
    }

    /* renamed from: o */
    public final void m13627o(@NotNull Function0<Unit> function0) {
        this.invalidateCallback = function0;
    }

    /* renamed from: p */
    public final void m13628p(@NotNull String str) {
        this.name = str;
    }

    /* renamed from: q */
    public final void m13629q(long j14) {
        this.viewportSize.setValue(C21067m.m61962c(j14));
    }

    @NotNull
    public String toString() {
        String str = "Params: \tname: " + this.name + "\n\tviewportWidth: " + C21067m.m61968i(m13625m()) + "\n\tviewportHeight: " + C21067m.m61966g(m13625m()) + "\n";
        Intrinsics.checkNotNullExpressionValue(str, "StringBuilder().apply(builderAction).toString()");
        return str;
    }
}
