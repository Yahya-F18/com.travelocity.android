package p195e0;

import androidx.compose.foundation.text.C2372c1;
import androidx.compose.foundation.text.selection.C2614l;
import androidx.compose.foundation.text.selection.InterfaceC2613k0;
import androidx.compose.foundation.text.selection.InterfaceC2620o;
import androidx.compose.foundation.text.selection.Selection;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.graphics.C3182i0;
import androidx.compose.p019ui.graphics.InterfaceC3195l1;
import androidx.compose.p019ui.layout.InterfaceC3348w;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.cars.utils.Navigation;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.InterfaceC53425d2;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.C41123b;
import org.jetbrains.annotations.NotNull;
import p165d1.C21067m;
import p226f1.InterfaceC26242d;
import p226f1.InterfaceC26244f;
import p421m1.C45879t;
import p724x1.TextLayoutResult;

/* compiled from: SelectionController.kt */
@Metadata(m122959d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0000\u0018\u00002\u00020\u0001B)\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\b\b\u0002\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\r\u001a\u00020\fH\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u000f\u0010\u000f\u001a\u00020\fH\u0016¢\u0006\u0004\b\u000f\u0010\u000eJ\u000f\u0010\u0010\u001a\u00020\fH\u0016¢\u0006\u0004\b\u0010\u0010\u000eJ\u0015\u0010\u0013\u001a\u00020\f2\u0006\u0010\u0012\u001a\u00020\u0011¢\u0006\u0004\b\u0013\u0010\u0014J\u0015\u0010\u0017\u001a\u00020\f2\u0006\u0010\u0016\u001a\u00020\u0015¢\u0006\u0004\b\u0017\u0010\u0018J\u0015\u0010\u001b\u001a\u00020\f2\u0006\u0010\u001a\u001a\u00020\u0019¢\u0006\u0004\b\u001b\u0010\u001cR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001d\u0010\u001eR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010\u001fR\u001a\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\u0006\n\u0004\b\u000f\u0010\u001eR\u0016\u0010\t\u001a\u00020\b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0017\u0010 R\u0018\u0010#\u001a\u0004\u0018\u00010!8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0013\u0010\"R\u0017\u0010(\u001a\u00020$8\u0006¢\u0006\f\n\u0004\b%\u0010&\u001a\u0004\b\u001d\u0010'\u0082\u0002\u000b\n\u0005\b¡\u001e0\u0001\n\u0002\b!¨\u0006)"}, m122960d2 = {"Le0/g;", "Ln0/d2;", "", "selectableId", "Landroidx/compose/foundation/text/selection/k0;", "selectionRegistrar", "Landroidx/compose/ui/graphics/Color;", "backgroundSelectionColor", "Le0/i;", Navigation.CAR_SEARCH_PARAMS, "<init>", "(JLandroidx/compose/foundation/text/selection/k0;JLe0/i;Lkotlin/jvm/internal/DefaultConstructorMarker;)V", "", "b", "()V", PhoneLaunchActivity.TAG, "e", "Lx1/o0;", "textLayoutResult", "h", "(Lx1/o0;)V", "Landroidx/compose/ui/layout/w;", "coordinates", "g", "(Landroidx/compose/ui/layout/w;)V", "Lf1/f;", "drawScope", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Lf1/f;)V", "d", "J", "Landroidx/compose/foundation/text/selection/k0;", "Le0/i;", "Landroidx/compose/foundation/text/selection/o;", "Landroidx/compose/foundation/text/selection/o;", "selectable", "Landroidx/compose/ui/Modifier;", "i", "Landroidx/compose/ui/Modifier;", "()Landroidx/compose/ui/Modifier;", "modifier", "foundation_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: e0.g */
/* loaded from: classes.dex */
public final class C23739g implements InterfaceC53425d2 {

    /* renamed from: d, reason: from kotlin metadata */
    public final long selectableId;

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC2613k0 selectionRegistrar;

    /* renamed from: f, reason: from kotlin metadata */
    public final long backgroundSelectionColor;

    /* renamed from: g, reason: from kotlin metadata */
    @NotNull
    public C23741i params;

    /* renamed from: h, reason: from kotlin metadata */
    public InterfaceC2620o selectable;

    /* renamed from: i, reason: from kotlin metadata */
    @NotNull
    public final Modifier modifier;

    /* compiled from: SelectionController.kt */
    @Metadata(m122959d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u0004\u0018\u00010\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m122960d2 = {"Landroidx/compose/ui/layout/w;", "g", "()Landroidx/compose/ui/layout/w;"}, m122961k = 3, m122962mv = {1, 8, 0})
    /* renamed from: e0.g$a */
    public static final class a extends Lambda implements Function0<InterfaceC3348w> {
        public a() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        /* renamed from: g, reason: merged with bridge method [inline-methods] */
        public final InterfaceC3348w invoke() {
            return C23739g.this.params.getLayoutCoordinates();
        }
    }

    /* compiled from: SelectionController.kt */
    @Metadata(m122959d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u0004\u0018\u00010\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m122960d2 = {"Landroidx/compose/ui/layout/w;", "g", "()Landroidx/compose/ui/layout/w;"}, m122961k = 3, m122962mv = {1, 8, 0})
    /* renamed from: e0.g$b */
    public static final class b extends Lambda implements Function0<InterfaceC3348w> {
        public b() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        /* renamed from: g, reason: merged with bridge method [inline-methods] */
        public final InterfaceC3348w invoke() {
            return C23739g.this.params.getLayoutCoordinates();
        }
    }

    /* compiled from: SelectionController.kt */
    @Metadata(m122959d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u0004\u0018\u00010\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m122960d2 = {"Lx1/o0;", "g", "()Lx1/o0;"}, m122961k = 3, m122962mv = {1, 8, 0})
    /* renamed from: e0.g$c */
    public static final class c extends Lambda implements Function0<TextLayoutResult> {
        public c() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        /* renamed from: g, reason: merged with bridge method [inline-methods] */
        public final TextLayoutResult invoke() {
            return C23739g.this.params.getTextLayoutResult();
        }
    }

    public /* synthetic */ C23739g(long j14, InterfaceC2613k0 interfaceC2613k0, long j15, C23741i c23741i, DefaultConstructorMarker defaultConstructorMarker) {
        this(j14, interfaceC2613k0, j15, c23741i);
    }

    @Override // kotlin.InterfaceC53425d2
    /* renamed from: b */
    public void mo6433b() {
        this.selectable = this.selectionRegistrar.mo10164h(new C2614l(this.selectableId, new b(), new c()));
    }

    /* renamed from: c */
    public final void m69774c(@NotNull InterfaceC26244f drawScope) {
        Selection selectionM6247c = this.selectionRegistrar.mo10162f().m6247c(this.selectableId);
        if (selectionM6247c == null) {
            return;
        }
        int offset = !selectionM6247c.getHandlesCrossed() ? selectionM6247c.getStart().getOffset() : selectionM6247c.getEnd().getOffset();
        int offset2 = !selectionM6247c.getHandlesCrossed() ? selectionM6247c.getEnd().getOffset() : selectionM6247c.getStart().getOffset();
        if (offset == offset2) {
            return;
        }
        InterfaceC2620o interfaceC2620o = this.selectable;
        int iMo10171g = interfaceC2620o != null ? interfaceC2620o.mo10171g() : 0;
        InterfaceC3195l1 interfaceC3195l1M69787e = this.params.m69787e(C41123b.m123974l(offset, iMo10171g), C41123b.m123974l(offset2, iMo10171g));
        if (interfaceC3195l1M69787e == null) {
            return;
        }
        if (!this.params.m69788f()) {
            InterfaceC26244f.m77891r1(drawScope, interfaceC3195l1M69787e, this.backgroundSelectionColor, 0.0f, null, null, 0, 60, null);
            return;
        }
        float fM61968i = C21067m.m61968i(drawScope.mo77893d());
        float fM61966g = C21067m.m61966g(drawScope.mo77893d());
        int iM13369b = C3182i0.INSTANCE.m13369b();
        InterfaceC26242d drawContext = drawScope.getDrawContext();
        long jMo77859d = drawContext.mo77859d();
        drawContext.mo77857b().mo13211v();
        try {
            drawContext.getTransform().mo77867a(0.0f, 0.0f, fM61968i, fM61966g, iM13369b);
            InterfaceC26244f.m77891r1(drawScope, interfaceC3195l1M69787e, this.backgroundSelectionColor, 0.0f, null, null, 0, 60, null);
        } finally {
            drawContext.mo77857b().mo13207n();
            drawContext.mo77860e(jMo77859d);
        }
    }

    @NotNull
    /* renamed from: d, reason: from getter */
    public final Modifier getModifier() {
        return this.modifier;
    }

    @Override // kotlin.InterfaceC53425d2
    /* renamed from: e */
    public void mo6436e() {
        InterfaceC2620o interfaceC2620o = this.selectable;
        if (interfaceC2620o != null) {
            this.selectionRegistrar.mo10158b(interfaceC2620o);
            this.selectable = null;
        }
    }

    @Override // kotlin.InterfaceC53425d2
    /* renamed from: f */
    public void mo6437f() {
        InterfaceC2620o interfaceC2620o = this.selectable;
        if (interfaceC2620o != null) {
            this.selectionRegistrar.mo10158b(interfaceC2620o);
            this.selectable = null;
        }
    }

    /* renamed from: g */
    public final void m69776g(@NotNull InterfaceC3348w coordinates) {
        this.params = C23741i.m69784c(this.params, coordinates, null, 2, null);
        this.selectionRegistrar.mo10157a(this.selectableId);
    }

    /* renamed from: h */
    public final void m69777h(@NotNull TextLayoutResult textLayoutResult) {
        TextLayoutResult textLayoutResult2 = this.params.getTextLayoutResult();
        if (textLayoutResult2 != null && !Intrinsics.m123810e(textLayoutResult2.getLayoutInput().getText(), textLayoutResult.getLayoutInput().getText())) {
            this.selectionRegistrar.mo10163g(this.selectableId);
        }
        this.params = C23741i.m69784c(this.params, null, textLayoutResult, 1, null);
    }

    public C23739g(long j14, InterfaceC2613k0 interfaceC2613k0, long j15, C23741i c23741i) {
        this.selectableId = j14;
        this.selectionRegistrar = interfaceC2613k0;
        this.backgroundSelectionColor = j15;
        this.params = c23741i;
        this.modifier = C45879t.m144556b(C23740h.m69782b(interfaceC2613k0, j14, new a()), C2372c1.m8941a(), false, 2, null);
    }

    public /* synthetic */ C23739g(long j14, InterfaceC2613k0 interfaceC2613k0, long j15, C23741i c23741i, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        this(j14, interfaceC2613k0, j15, (i14 & 8) != 0 ? C23741i.INSTANCE.m69790a() : c23741i, null);
    }
}
