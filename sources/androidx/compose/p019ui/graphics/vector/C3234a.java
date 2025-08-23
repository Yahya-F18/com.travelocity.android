package androidx.compose.p019ui.graphics.vector;

import androidx.compose.p019ui.graphics.AbstractC3154b0;
import androidx.compose.p019ui.graphics.C3171f1;
import androidx.compose.p019ui.graphics.C3213q;
import androidx.compose.p019ui.graphics.Color;
import androidx.compose.p019ui.graphics.InterfaceC3195l1;
import androidx.compose.p019ui.graphics.SolidColor;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.bookingservicing.changeBooking.flight.utils.UrlParamsAndKeys;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.LocalStatePropertyMutation;
import io.ably.lib.transport.Defaults;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import p226f1.InterfaceC26242d;
import p226f1.InterfaceC26244f;
import p226f1.InterfaceC26246h;
import p306i1.AbstractC33474e;
import p306i1.C33477h;
import p306i1.C33479j;

/* compiled from: Vector.kt */
@Metadata(m122959d1 = {"\u0000v\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\b\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010!\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u000b\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u0007\n\u0002\b\u001d\b\u0000\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0019\u0010\u0007\u001a\u00020\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u001a\u0010\u000b\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\tH\u0002ø\u0001\u0000¢\u0006\u0004\b\u000b\u0010\fJ\u0017\u0010\u000e\u001a\u00020\u00062\u0006\u0010\r\u001a\u00020\u0001H\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ\u000f\u0010\u0010\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0010\u0010\u0003J\u000f\u0010\u0011\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0011\u0010\u0003J\u000f\u0010\u0012\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0012\u0010\u0003J\u001d\u0010\u0016\u001a\u00020\u00062\u0006\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0015\u001a\u00020\u0001¢\u0006\u0004\b\u0016\u0010\u0017J%\u0010\u001b\u001a\u00020\u00062\u0006\u0010\u0018\u001a\u00020\u00132\u0006\u0010\u0019\u001a\u00020\u00132\u0006\u0010\u001a\u001a\u00020\u0013¢\u0006\u0004\b\u001b\u0010\u001cJ\u001d\u0010\u001d\u001a\u00020\u00062\u0006\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u001a\u001a\u00020\u0013¢\u0006\u0004\b\u001d\u0010\u001eJ\u0013\u0010 \u001a\u00020\u0006*\u00020\u001fH\u0016¢\u0006\u0004\b \u0010!J\u000f\u0010#\u001a\u00020\"H\u0016¢\u0006\u0004\b#\u0010$R\u001e\u0010(\u001a\u0004\u0018\u00010%8\u0002@\u0002X\u0082\u000eø\u0001\u0000ø\u0001\u0001¢\u0006\u0006\n\u0004\b&\u0010'R\u001a\u0010,\u001a\b\u0012\u0004\u0012\u00020\u00010)8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b*\u0010+R$\u00103\u001a\u00020-2\u0006\u0010.\u001a\u00020-8\u0006@BX\u0086\u000e¢\u0006\f\n\u0004\b/\u00100\u001a\u0004\b1\u00102R*\u00108\u001a\u00020\t2\u0006\u0010.\u001a\u00020\t8\u0006@BX\u0086\u000eø\u0001\u0000ø\u0001\u0001¢\u0006\f\n\u0004\b4\u00105\u001a\u0004\b6\u00107R6\u0010A\u001a\b\u0012\u0004\u0012\u00020:092\f\u0010;\u001a\b\u0012\u0004\u0012\u00020:098\u0006@FX\u0086\u000e¢\u0006\u0012\n\u0004\b<\u0010+\u001a\u0004\b=\u0010>\"\u0004\b?\u0010@R\u0016\u0010B\u001a\u00020-8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b6\u00100R\u0018\u0010F\u001a\u0004\u0018\u00010C8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bD\u0010ER0\u0010K\u001a\u0010\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u0006\u0018\u00010G8\u0010@\u0010X\u0090\u000e¢\u0006\u0012\n\u0004\b\u0016\u0010H\u001a\u0004\b&\u0010I\"\u0004\b/\u0010JR \u0010L\u001a\u000e\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u00060G8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b1\u0010HR*\u0010Q\u001a\u00020\"2\u0006\u0010;\u001a\u00020\"8\u0006@FX\u0086\u000e¢\u0006\u0012\n\u0004\b\u0010\u0010M\u001a\u0004\bN\u0010$\"\u0004\bO\u0010PR*\u0010X\u001a\u00020R2\u0006\u0010;\u001a\u00020R8\u0006@FX\u0086\u000e¢\u0006\u0012\n\u0004\b\u0007\u0010S\u001a\u0004\bT\u0010U\"\u0004\bV\u0010WR*\u0010[\u001a\u00020R2\u0006\u0010;\u001a\u00020R8\u0006@FX\u0086\u000e¢\u0006\u0012\n\u0004\b\u000b\u0010S\u001a\u0004\bY\u0010U\"\u0004\bZ\u0010WR*\u0010^\u001a\u00020R2\u0006\u0010;\u001a\u00020R8\u0006@FX\u0086\u000e¢\u0006\u0012\n\u0004\b\u000e\u0010S\u001a\u0004\b\\\u0010U\"\u0004\b]\u0010WR*\u0010a\u001a\u00020R2\u0006\u0010;\u001a\u00020R8\u0006@FX\u0086\u000e¢\u0006\u0012\n\u0004\b\u001b\u0010S\u001a\u0004\b_\u0010U\"\u0004\b`\u0010WR*\u0010d\u001a\u00020R2\u0006\u0010;\u001a\u00020R8\u0006@FX\u0086\u000e¢\u0006\u0012\n\u0004\b\u001d\u0010S\u001a\u0004\bb\u0010U\"\u0004\bc\u0010WR*\u0010g\u001a\u00020R2\u0006\u0010;\u001a\u00020R8\u0006@FX\u0086\u000e¢\u0006\u0012\n\u0004\b?\u0010S\u001a\u0004\be\u0010U\"\u0004\bf\u0010WR*\u0010j\u001a\u00020R2\u0006\u0010;\u001a\u00020R8\u0006@FX\u0086\u000e¢\u0006\u0012\n\u0004\bO\u0010S\u001a\u0004\bh\u0010U\"\u0004\bi\u0010WR\u0016\u0010k\u001a\u00020-8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bZ\u00100R\u0014\u0010l\u001a\u00020-8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\bD\u00102R\u0011\u0010n\u001a\u00020\u00138F¢\u0006\u0006\u001a\u0004\b<\u0010m\u0082\u0002\u000b\n\u0005\b¡\u001e0\u0001\n\u0002\b!¨\u0006o"}, m122960d2 = {"Landroidx/compose/ui/graphics/vector/a;", "Landroidx/compose/ui/graphics/vector/c;", "<init>", "()V", "Landroidx/compose/ui/graphics/b0;", "brush", "", "l", "(Landroidx/compose/ui/graphics/b0;)V", "Landroidx/compose/ui/graphics/Color;", "color", "m", "(J)V", "node", "n", "(Landroidx/compose/ui/graphics/vector/c;)V", "k", "z", "A", "", LocalStatePropertyMutation.JSON_PROPERTY_INDEX, "instance", "i", "(ILandroidx/compose/ui/graphics/vector/c;)V", UrlParamsAndKeys.originKey, UrlParamsAndKeys.destinationKey, "count", "o", "(III)V", "p", "(II)V", "Lf1/f;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lf1/f;)V", "", "toString", "()Ljava/lang/String;", "Landroidx/compose/ui/graphics/f1;", "b", "[F", "groupMatrix", "", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Ljava/util/List;", "children", "", "<set-?>", "d", "Z", "j", "()Z", "isTintable", "e", "J", "g", "()J", "tintColor", "", "Li1/e;", "value", PhoneLaunchActivity.TAG, "getClipPathData", "()Ljava/util/List;", "q", "(Ljava/util/List;)V", "clipPathData", "isClipPathDirty", "Landroidx/compose/ui/graphics/l1;", "h", "Landroidx/compose/ui/graphics/l1;", "clipPath", "Lkotlin/Function1;", "Lkotlin/jvm/functions/Function1;", "()Lkotlin/jvm/functions/Function1;", "(Lkotlin/jvm/functions/Function1;)V", "invalidateListener", "wrappedListener", "Ljava/lang/String;", "getName", "r", "(Ljava/lang/String;)V", "name", "", "F", "getRotation", "()F", "u", "(F)V", "rotation", "getPivotX", "s", "pivotX", "getPivotY", "t", "pivotY", "getScaleX", Defaults.ABLY_VERSION_PARAM, "scaleX", "getScaleY", "w", "scaleY", "getTranslationX", "x", "translationX", "getTranslationY", "y", "translationY", "isMatrixDirty", "willClipPath", "()I", "numChildren", "ui_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: androidx.compose.ui.graphics.vector.a */
/* loaded from: classes.dex */
public final class C3234a extends AbstractC3236c {

    /* renamed from: b, reason: from kotlin metadata */
    public float[] groupMatrix;

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public final List<AbstractC3236c> children;

    /* renamed from: d, reason: from kotlin metadata */
    public boolean isTintable;

    /* renamed from: e, reason: from kotlin metadata */
    public long tintColor;

    /* renamed from: f, reason: from kotlin metadata */
    @NotNull
    public List<? extends AbstractC33474e> clipPathData;

    /* renamed from: g, reason: from kotlin metadata */
    public boolean isClipPathDirty;

    /* renamed from: h, reason: from kotlin metadata */
    public InterfaceC3195l1 clipPath;

    /* renamed from: i, reason: from kotlin metadata */
    public Function1<? super AbstractC3236c, Unit> invalidateListener;

    /* renamed from: j, reason: from kotlin metadata */
    @NotNull
    public final Function1<AbstractC3236c, Unit> wrappedListener;

    /* renamed from: k, reason: from kotlin metadata */
    @NotNull
    public String name;

    /* renamed from: l, reason: from kotlin metadata */
    public float rotation;

    /* renamed from: m, reason: from kotlin metadata */
    public float pivotX;

    /* renamed from: n, reason: from kotlin metadata */
    public float pivotY;

    /* renamed from: o, reason: from kotlin metadata */
    public float scaleX;

    /* renamed from: p, reason: from kotlin metadata */
    public float scaleY;

    /* renamed from: q, reason: from kotlin metadata */
    public float translationX;

    /* renamed from: r, reason: from kotlin metadata */
    public float translationY;

    /* renamed from: s, reason: from kotlin metadata */
    public boolean isMatrixDirty;

    /* compiled from: Vector.kt */
    @Metadata(m122959d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m122960d2 = {"Landroidx/compose/ui/graphics/vector/c;", "node", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Landroidx/compose/ui/graphics/vector/c;)V"}, m122961k = 3, m122962mv = {1, 8, 0})
    /* renamed from: androidx.compose.ui.graphics.vector.a$a */
    public static final class a extends Lambda implements Function1<AbstractC3236c, Unit> {
        public a() {
            super(1);
        }

        /* renamed from: a */
        public final void m13668a(@NotNull AbstractC3236c abstractC3236c) {
            C3234a.this.m13655n(abstractC3236c);
            Function1<AbstractC3236c, Unit> function1Mo13645b = C3234a.this.mo13645b();
            if (function1Mo13645b != null) {
                function1Mo13645b.invoke(abstractC3236c);
            }
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(AbstractC3236c abstractC3236c) {
            m13668a(abstractC3236c);
            return Unit.f159932a;
        }
    }

    public C3234a() {
        super(null);
        this.children = new ArrayList();
        this.isTintable = true;
        this.tintColor = Color.INSTANCE.m13138h();
        this.clipPathData = C33479j.m99343d();
        this.isClipPathDirty = true;
        this.wrappedListener = new a();
        this.name = "";
        this.scaleX = 1.0f;
        this.scaleY = 1.0f;
        this.isMatrixDirty = true;
    }

    /* renamed from: A */
    public final void m13644A() {
        float[] fArrM13282c = this.groupMatrix;
        if (fArrM13282c == null) {
            fArrM13282c = C3171f1.m13282c(null, 1, null);
            this.groupMatrix = fArrM13282c;
        } else {
            C3171f1.m13287h(fArrM13282c);
        }
        float[] fArr = fArrM13282c;
        C3171f1.m13296q(fArr, this.pivotX + this.translationX, this.pivotY + this.translationY, 0.0f, 4, null);
        C3171f1.m13290k(fArr, this.rotation);
        C3171f1.m13291l(fArr, this.scaleX, this.scaleY, 1.0f);
        C3171f1.m13296q(fArr, -this.pivotX, -this.pivotY, 0.0f, 4, null);
    }

    @Override // androidx.compose.p019ui.graphics.vector.AbstractC3236c
    /* renamed from: a */
    public void mo13619a(@NotNull InterfaceC26244f interfaceC26244f) {
        if (this.isMatrixDirty) {
            m13644A();
            this.isMatrixDirty = false;
        }
        if (this.isClipPathDirty) {
            m13667z();
            this.isClipPathDirty = false;
        }
        InterfaceC26242d drawContext = interfaceC26244f.getDrawContext();
        long jMo77859d = drawContext.mo77859d();
        drawContext.mo77857b().mo13211v();
        try {
            InterfaceC26246h transform = drawContext.getTransform();
            float[] fArr = this.groupMatrix;
            if (fArr != null) {
                transform.mo77869c(C3171f1.m13280a(fArr).getValues());
            }
            InterfaceC3195l1 interfaceC3195l1 = this.clipPath;
            if (m13649h() && interfaceC3195l1 != null) {
                InterfaceC26246h.m77900i(transform, interfaceC3195l1, 0, 2, null);
            }
            List<AbstractC3236c> list = this.children;
            int size = list.size();
            for (int i14 = 0; i14 < size; i14++) {
                list.get(i14).mo13619a(interfaceC26244f);
            }
            drawContext.mo77857b().mo13207n();
            drawContext.mo77860e(jMo77859d);
        } catch (Throwable th4) {
            drawContext.mo77857b().mo13207n();
            drawContext.mo77860e(jMo77859d);
            throw th4;
        }
    }

    @Override // androidx.compose.p019ui.graphics.vector.AbstractC3236c
    /* renamed from: b */
    public Function1<AbstractC3236c, Unit> mo13645b() {
        return this.invalidateListener;
    }

    @Override // androidx.compose.p019ui.graphics.vector.AbstractC3236c
    /* renamed from: d */
    public void mo13646d(Function1<? super AbstractC3236c, Unit> function1) {
        this.invalidateListener = function1;
    }

    /* renamed from: f */
    public final int m13647f() {
        return this.children.size();
    }

    /* renamed from: g, reason: from getter */
    public final long getTintColor() {
        return this.tintColor;
    }

    /* renamed from: h */
    public final boolean m13649h() {
        return !this.clipPathData.isEmpty();
    }

    /* renamed from: i */
    public final void m13650i(int index, @NotNull AbstractC3236c instance) {
        if (index < m13647f()) {
            this.children.set(index, instance);
        } else {
            this.children.add(instance);
        }
        m13655n(instance);
        instance.mo13646d(this.wrappedListener);
        m13689c();
    }

    /* renamed from: j, reason: from getter */
    public final boolean getIsTintable() {
        return this.isTintable;
    }

    /* renamed from: k */
    public final void m13652k() {
        this.isTintable = false;
        this.tintColor = Color.INSTANCE.m13138h();
    }

    /* renamed from: l */
    public final void m13653l(AbstractC3154b0 brush) {
        if (this.isTintable && brush != null) {
            if (brush instanceof SolidColor) {
                m13654m(((SolidColor) brush).getValue());
            } else {
                m13652k();
            }
        }
    }

    /* renamed from: m */
    public final void m13654m(long color) {
        if (this.isTintable && color != 16) {
            long j14 = this.tintColor;
            if (j14 == 16) {
                this.tintColor = color;
            } else {
                if (C33479j.m99344e(j14, color)) {
                    return;
                }
                m13652k();
            }
        }
    }

    /* renamed from: n */
    public final void m13655n(AbstractC3236c node) {
        if (node instanceof C3235b) {
            C3235b c3235b = (C3235b) node;
            m13653l(c3235b.getFill());
            m13653l(c3235b.getStroke());
        } else if (node instanceof C3234a) {
            C3234a c3234a = (C3234a) node;
            if (c3234a.isTintable && this.isTintable) {
                m13654m(c3234a.tintColor);
            } else {
                m13652k();
            }
        }
    }

    /* renamed from: o */
    public final void m13656o(int from, int to4, int count) {
        int i14 = 0;
        if (from > to4) {
            while (i14 < count) {
                AbstractC3236c abstractC3236c = this.children.get(from);
                this.children.remove(from);
                this.children.add(to4, abstractC3236c);
                to4++;
                i14++;
            }
        } else {
            while (i14 < count) {
                AbstractC3236c abstractC3236c2 = this.children.get(from);
                this.children.remove(from);
                this.children.add(to4 - 1, abstractC3236c2);
                i14++;
            }
        }
        m13689c();
    }

    /* renamed from: p */
    public final void m13657p(int index, int count) {
        for (int i14 = 0; i14 < count; i14++) {
            if (index < this.children.size()) {
                this.children.get(index).mo13646d(null);
                this.children.remove(index);
            }
        }
        m13689c();
    }

    /* renamed from: q */
    public final void m13658q(@NotNull List<? extends AbstractC33474e> list) {
        this.clipPathData = list;
        this.isClipPathDirty = true;
        m13689c();
    }

    /* renamed from: r */
    public final void m13659r(@NotNull String str) {
        this.name = str;
        m13689c();
    }

    /* renamed from: s */
    public final void m13660s(float f14) {
        this.pivotX = f14;
        this.isMatrixDirty = true;
        m13689c();
    }

    /* renamed from: t */
    public final void m13661t(float f14) {
        this.pivotY = f14;
        this.isMatrixDirty = true;
        m13689c();
    }

    @NotNull
    public String toString() {
        StringBuilder sb4 = new StringBuilder();
        sb4.append("VGroup: ");
        sb4.append(this.name);
        List<AbstractC3236c> list = this.children;
        int size = list.size();
        for (int i14 = 0; i14 < size; i14++) {
            AbstractC3236c abstractC3236c = list.get(i14);
            sb4.append("\t");
            sb4.append(abstractC3236c.toString());
            sb4.append("\n");
        }
        return sb4.toString();
    }

    /* renamed from: u */
    public final void m13662u(float f14) {
        this.rotation = f14;
        this.isMatrixDirty = true;
        m13689c();
    }

    /* renamed from: v */
    public final void m13663v(float f14) {
        this.scaleX = f14;
        this.isMatrixDirty = true;
        m13689c();
    }

    /* renamed from: w */
    public final void m13664w(float f14) {
        this.scaleY = f14;
        this.isMatrixDirty = true;
        m13689c();
    }

    /* renamed from: x */
    public final void m13665x(float f14) {
        this.translationX = f14;
        this.isMatrixDirty = true;
        m13689c();
    }

    /* renamed from: y */
    public final void m13666y(float f14) {
        this.translationY = f14;
        this.isMatrixDirty = true;
        m13689c();
    }

    /* renamed from: z */
    public final void m13667z() {
        if (m13649h()) {
            InterfaceC3195l1 interfaceC3195l1M13537a = this.clipPath;
            if (interfaceC3195l1M13537a == null) {
                interfaceC3195l1M13537a = C3213q.m13537a();
                this.clipPath = interfaceC3195l1M13537a;
            }
            C33477h.m99326c(this.clipPathData, interfaceC3195l1M13537a);
        }
    }
}
