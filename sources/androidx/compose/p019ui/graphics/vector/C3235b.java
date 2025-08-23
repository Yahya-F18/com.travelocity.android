package androidx.compose.p019ui.graphics.vector;

import androidx.compose.p019ui.graphics.AbstractC3154b0;
import androidx.compose.p019ui.graphics.C3209p;
import androidx.compose.p019ui.graphics.C3213q;
import androidx.compose.p019ui.graphics.InterfaceC3195l1;
import androidx.compose.p019ui.graphics.InterfaceC3207o1;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import io.ably.lib.transport.Defaults;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import p226f1.InterfaceC26244f;
import p226f1.Stroke;
import p306i1.AbstractC33474e;
import p306i1.C33477h;
import p306i1.C33479j;

/* compiled from: Vector.kt */
@Metadata(m122959d1 = {"\u0000x\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u0007\n\u0002\b\u0007\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0000\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0005\u0010\u0003J\u000f\u0010\u0006\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0006\u0010\u0003J\u0013\u0010\b\u001a\u00020\u0004*\u00020\u0007H\u0016¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\u000b\u0010\fR*\u0010\u0013\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\n8\u0006@FX\u0086\u000e¢\u0006\u0012\n\u0004\b\u000e\u0010\u000f\u001a\u0004\b\u0010\u0010\f\"\u0004\b\u0011\u0010\u0012R.\u0010\u001b\u001a\u0004\u0018\u00010\u00142\b\u0010\r\u001a\u0004\u0018\u00010\u00148\u0006@FX\u0086\u000e¢\u0006\u0012\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018\"\u0004\b\u0019\u0010\u001aR*\u0010#\u001a\u00020\u001c2\u0006\u0010\r\u001a\u00020\u001c8\u0006@FX\u0086\u000e¢\u0006\u0012\n\u0004\b\u001d\u0010\u001e\u001a\u0004\b\u001f\u0010 \"\u0004\b!\u0010\"R6\u0010+\u001a\b\u0012\u0004\u0012\u00020%0$2\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020%0$8\u0006@FX\u0086\u000e¢\u0006\u0012\n\u0004\b\u0017\u0010&\u001a\u0004\b'\u0010(\"\u0004\b)\u0010*R0\u00103\u001a\u00020,2\u0006\u0010\r\u001a\u00020,8\u0006@FX\u0086\u000eø\u0001\u0000ø\u0001\u0001¢\u0006\u0012\n\u0004\b-\u0010.\u001a\u0004\b/\u00100\"\u0004\b1\u00102R*\u00107\u001a\u00020\u001c2\u0006\u0010\r\u001a\u00020\u001c8\u0006@FX\u0086\u000e¢\u0006\u0012\n\u0004\b4\u0010\u001e\u001a\u0004\b5\u0010 \"\u0004\b6\u0010\"R*\u0010:\u001a\u00020\u001c2\u0006\u0010\r\u001a\u00020\u001c8\u0006@FX\u0086\u000e¢\u0006\u0012\n\u0004\b\u0019\u0010\u001e\u001a\u0004\b8\u0010 \"\u0004\b9\u0010\"R.\u0010<\u001a\u0004\u0018\u00010\u00142\b\u0010\r\u001a\u0004\u0018\u00010\u00148\u0006@FX\u0086\u000e¢\u0006\u0012\n\u0004\b!\u0010\u0016\u001a\u0004\b4\u0010\u0018\"\u0004\b;\u0010\u001aR0\u0010@\u001a\u00020=2\u0006\u0010\r\u001a\u00020=8\u0006@FX\u0086\u000eø\u0001\u0000ø\u0001\u0001¢\u0006\u0012\n\u0004\b\u0011\u0010.\u001a\u0004\b>\u00100\"\u0004\b?\u00102R0\u0010D\u001a\u00020A2\u0006\u0010\r\u001a\u00020A8\u0006@FX\u0086\u000eø\u0001\u0000ø\u0001\u0001¢\u0006\u0012\n\u0004\b)\u0010.\u001a\u0004\bB\u00100\"\u0004\bC\u00102R*\u0010G\u001a\u00020\u001c2\u0006\u0010\r\u001a\u00020\u001c8\u0006@FX\u0086\u000e¢\u0006\u0012\n\u0004\b1\u0010\u001e\u001a\u0004\bE\u0010 \"\u0004\bF\u0010\"R*\u0010J\u001a\u00020\u001c2\u0006\u0010\r\u001a\u00020\u001c8\u0006@FX\u0086\u000e¢\u0006\u0012\n\u0004\b;\u0010\u001e\u001a\u0004\bH\u0010 \"\u0004\bI\u0010\"R*\u0010M\u001a\u00020\u001c2\u0006\u0010\r\u001a\u00020\u001c8\u0006@FX\u0086\u000e¢\u0006\u0012\n\u0004\b6\u0010\u001e\u001a\u0004\bK\u0010 \"\u0004\bL\u0010\"R*\u0010P\u001a\u00020\u001c2\u0006\u0010\r\u001a\u00020\u001c8\u0006@FX\u0086\u000e¢\u0006\u0012\n\u0004\b?\u0010\u001e\u001a\u0004\bN\u0010 \"\u0004\bO\u0010\"R\u0016\u0010S\u001a\u00020Q8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bC\u0010RR\u0016\u0010T\u001a\u00020Q8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bF\u0010RR\u0016\u0010U\u001a\u00020Q8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b9\u0010RR\u0018\u0010X\u001a\u0004\u0018\u00010V8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bL\u0010WR\u0014\u0010[\u001a\u00020Y8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bO\u0010ZR\u0016\u0010\\\u001a\u00020Y8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bI\u0010ZR\u001b\u0010`\u001a\u00020]8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0005\u0010^\u001a\u0004\b-\u0010_\u0082\u0002\u000b\n\u0005\b¡\u001e0\u0001\n\u0002\b!¨\u0006a"}, m122960d2 = {"Landroidx/compose/ui/graphics/vector/b;", "Landroidx/compose/ui/graphics/vector/c;", "<init>", "()V", "", Defaults.ABLY_VERSION_PARAM, "w", "Lf1/f;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lf1/f;)V", "", "toString", "()Ljava/lang/String;", "value", "b", "Ljava/lang/String;", "getName", "j", "(Ljava/lang/String;)V", "name", "Landroidx/compose/ui/graphics/b0;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Landroidx/compose/ui/graphics/b0;", "e", "()Landroidx/compose/ui/graphics/b0;", "h", "(Landroidx/compose/ui/graphics/b0;)V", "fill", "", "d", "F", "getFillAlpha", "()F", "i", "(F)V", "fillAlpha", "", "Li1/e;", "Ljava/util/List;", "getPathData", "()Ljava/util/List;", "k", "(Ljava/util/List;)V", "pathData", "Landroidx/compose/ui/graphics/n1;", PhoneLaunchActivity.TAG, "I", "getPathFillType-Rg-k1Os", "()I", "l", "(I)V", "pathFillType", "g", "getStrokeAlpha", "n", "strokeAlpha", "getStrokeLineWidth", "r", "strokeLineWidth", "m", "stroke", "Landroidx/compose/ui/graphics/h2;", "getStrokeLineCap-KaPHkGw", "o", "strokeLineCap", "Landroidx/compose/ui/graphics/i2;", "getStrokeLineJoin-LxFBmk8", "p", "strokeLineJoin", "getStrokeLineMiter", "q", "strokeLineMiter", "getTrimPathStart", "u", "trimPathStart", "getTrimPathEnd", "s", "trimPathEnd", "getTrimPathOffset", "t", "trimPathOffset", "", "Z", "isPathDirty", "isStrokeDirty", "isTrimPathDirty", "Lf1/k;", "Lf1/k;", "strokeStyle", "Landroidx/compose/ui/graphics/l1;", "Landroidx/compose/ui/graphics/l1;", "path", "renderPath", "Landroidx/compose/ui/graphics/o1;", "Lkotlin/Lazy;", "()Landroidx/compose/ui/graphics/o1;", "pathMeasure", "ui_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: androidx.compose.ui.graphics.vector.b */
/* loaded from: classes.dex */
public final class C3235b extends AbstractC3236c {

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public String name;

    /* renamed from: c, reason: from kotlin metadata */
    public AbstractC3154b0 fill;

    /* renamed from: d, reason: from kotlin metadata */
    public float fillAlpha;

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public List<? extends AbstractC33474e> pathData;

    /* renamed from: f, reason: from kotlin metadata */
    public int pathFillType;

    /* renamed from: g, reason: from kotlin metadata */
    public float strokeAlpha;

    /* renamed from: h, reason: from kotlin metadata */
    public float strokeLineWidth;

    /* renamed from: i, reason: from kotlin metadata */
    public AbstractC3154b0 stroke;

    /* renamed from: j, reason: from kotlin metadata */
    public int strokeLineCap;

    /* renamed from: k, reason: from kotlin metadata */
    public int strokeLineJoin;

    /* renamed from: l, reason: from kotlin metadata */
    public float strokeLineMiter;

    /* renamed from: m, reason: from kotlin metadata */
    public float trimPathStart;

    /* renamed from: n, reason: from kotlin metadata */
    public float trimPathEnd;

    /* renamed from: o, reason: from kotlin metadata */
    public float trimPathOffset;

    /* renamed from: p, reason: from kotlin metadata */
    public boolean isPathDirty;

    /* renamed from: q, reason: from kotlin metadata */
    public boolean isStrokeDirty;

    /* renamed from: r, reason: from kotlin metadata */
    public boolean isTrimPathDirty;

    /* renamed from: s, reason: from kotlin metadata */
    public Stroke strokeStyle;

    /* renamed from: t, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC3195l1 path;

    /* renamed from: u, reason: from kotlin metadata */
    @NotNull
    public InterfaceC3195l1 renderPath;

    /* renamed from: v, reason: from kotlin metadata */
    @NotNull
    public final Lazy pathMeasure;

    /* compiled from: Vector.kt */
    @Metadata(m122959d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m122960d2 = {"Landroidx/compose/ui/graphics/o1;", "g", "()Landroidx/compose/ui/graphics/o1;"}, m122961k = 3, m122962mv = {1, 8, 0})
    /* renamed from: androidx.compose.ui.graphics.vector.b$a */
    public static final class a extends Lambda implements Function0<InterfaceC3207o1> {

        /* renamed from: d */
        public static final a f18314d = new a();

        public a() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        @NotNull
        /* renamed from: g, reason: merged with bridge method [inline-methods] */
        public final InterfaceC3207o1 invoke() {
            return C3209p.m13519a();
        }
    }

    public C3235b() {
        super(null);
        this.name = "";
        this.fillAlpha = 1.0f;
        this.pathData = C33479j.m99343d();
        this.pathFillType = C33479j.m99340a();
        this.strokeAlpha = 1.0f;
        this.strokeLineCap = C33479j.m99341b();
        this.strokeLineJoin = C33479j.m99342c();
        this.strokeLineMiter = 4.0f;
        this.trimPathEnd = 1.0f;
        this.isPathDirty = true;
        this.isStrokeDirty = true;
        InterfaceC3195l1 interfaceC3195l1M13537a = C3213q.m13537a();
        this.path = interfaceC3195l1M13537a;
        this.renderPath = interfaceC3195l1M13537a;
        this.pathMeasure = LazyKt__LazyJVMKt.m122955a(LazyThreadSafetyMode.f159891f, a.f18314d);
    }

    @Override // androidx.compose.p019ui.graphics.vector.AbstractC3236c
    /* renamed from: a */
    public void mo13619a(@NotNull InterfaceC26244f interfaceC26244f) {
        Stroke stroke;
        if (this.isPathDirty) {
            m13686v();
        } else if (this.isTrimPathDirty) {
            m13687w();
        }
        this.isPathDirty = false;
        this.isTrimPathDirty = false;
        AbstractC3154b0 abstractC3154b0 = this.fill;
        if (abstractC3154b0 != null) {
            InterfaceC26244f.m77880N(interfaceC26244f, this.renderPath, abstractC3154b0, this.fillAlpha, null, null, 0, 56, null);
        }
        AbstractC3154b0 abstractC3154b02 = this.stroke;
        if (abstractC3154b02 != null) {
            Stroke stroke2 = this.strokeStyle;
            if (this.isStrokeDirty || stroke2 == null) {
                Stroke stroke3 = new Stroke(this.strokeLineWidth, this.strokeLineMiter, this.strokeLineCap, this.strokeLineJoin, null, 16, null);
                this.strokeStyle = stroke3;
                this.isStrokeDirty = false;
                stroke = stroke3;
            } else {
                stroke = stroke2;
            }
            InterfaceC26244f.m77880N(interfaceC26244f, this.renderPath, abstractC3154b02, this.strokeAlpha, stroke, null, 0, 48, null);
        }
    }

    /* renamed from: e, reason: from getter */
    public final AbstractC3154b0 getFill() {
        return this.fill;
    }

    /* renamed from: f */
    public final InterfaceC3207o1 m13670f() {
        return (InterfaceC3207o1) this.pathMeasure.getValue();
    }

    /* renamed from: g, reason: from getter */
    public final AbstractC3154b0 getStroke() {
        return this.stroke;
    }

    /* renamed from: h */
    public final void m13672h(AbstractC3154b0 abstractC3154b0) {
        this.fill = abstractC3154b0;
        m13689c();
    }

    /* renamed from: i */
    public final void m13673i(float f14) {
        this.fillAlpha = f14;
        m13689c();
    }

    /* renamed from: j */
    public final void m13674j(@NotNull String str) {
        this.name = str;
        m13689c();
    }

    /* renamed from: k */
    public final void m13675k(@NotNull List<? extends AbstractC33474e> list) {
        this.pathData = list;
        this.isPathDirty = true;
        m13689c();
    }

    /* renamed from: l */
    public final void m13676l(int i14) {
        this.pathFillType = i14;
        this.renderPath.mo13477p(i14);
        m13689c();
    }

    /* renamed from: m */
    public final void m13677m(AbstractC3154b0 abstractC3154b0) {
        this.stroke = abstractC3154b0;
        m13689c();
    }

    /* renamed from: n */
    public final void m13678n(float f14) {
        this.strokeAlpha = f14;
        m13689c();
    }

    /* renamed from: o */
    public final void m13679o(int i14) {
        this.strokeLineCap = i14;
        this.isStrokeDirty = true;
        m13689c();
    }

    /* renamed from: p */
    public final void m13680p(int i14) {
        this.strokeLineJoin = i14;
        this.isStrokeDirty = true;
        m13689c();
    }

    /* renamed from: q */
    public final void m13681q(float f14) {
        this.strokeLineMiter = f14;
        this.isStrokeDirty = true;
        m13689c();
    }

    /* renamed from: r */
    public final void m13682r(float f14) {
        this.strokeLineWidth = f14;
        this.isStrokeDirty = true;
        m13689c();
    }

    /* renamed from: s */
    public final void m13683s(float f14) {
        this.trimPathEnd = f14;
        this.isTrimPathDirty = true;
        m13689c();
    }

    /* renamed from: t */
    public final void m13684t(float f14) {
        this.trimPathOffset = f14;
        this.isTrimPathDirty = true;
        m13689c();
    }

    @NotNull
    public String toString() {
        return this.path.toString();
    }

    /* renamed from: u */
    public final void m13685u(float f14) {
        this.trimPathStart = f14;
        this.isTrimPathDirty = true;
        m13689c();
    }

    /* renamed from: v */
    public final void m13686v() {
        C33477h.m99326c(this.pathData, this.path);
        m13687w();
    }

    /* renamed from: w */
    public final void m13687w() {
        if (this.trimPathStart == 0.0f && this.trimPathEnd == 1.0f) {
            this.renderPath = this.path;
            return;
        }
        if (Intrinsics.m123810e(this.renderPath, this.path)) {
            this.renderPath = C3213q.m13537a();
        } else {
            int iMo13473k = this.renderPath.mo13473k();
            this.renderPath.rewind();
            this.renderPath.mo13477p(iMo13473k);
        }
        m13670f().mo13517b(this.path, false);
        float length = m13670f().getLength();
        float f14 = this.trimPathStart;
        float f15 = this.trimPathOffset;
        float f16 = ((f14 + f15) % 1.0f) * length;
        float f17 = ((this.trimPathEnd + f15) % 1.0f) * length;
        if (f16 <= f17) {
            m13670f().mo13516a(f16, f17, this.renderPath, true);
        } else {
            m13670f().mo13516a(f16, length, this.renderPath, true);
            m13670f().mo13516a(0.0f, f17, this.renderPath, true);
        }
    }
}
