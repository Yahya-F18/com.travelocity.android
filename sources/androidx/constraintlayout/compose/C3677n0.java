package androidx.constraintlayout.compose;

import io.ably.lib.transport.Defaults;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import p396l2.C42754c;
import p396l2.C42759h;
import p396l2.EnumC42771t;
import p396l2.InterfaceC42755d;
import p608t2.C71366e;
import p608t2.InterfaceC71365d;
import p660v2.C77131e;

/* compiled from: ConstraintLayout.kt */
@Metadata(m122959d1 = {"\u0000X\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010!\n\u0002\b\b\n\u0002\u0010#\n\u0002\b\u0004\b\u0007\u0018\u00002\u00060\u0001j\u0002`\u0002B\u000f\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u0019\u0010\n\u001a\u00020\t2\b\u0010\b\u001a\u0004\u0018\u00010\u0007H\u0016¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\r\u001a\u00020\fH\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u0010\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\u0007H\u0000¢\u0006\u0004\b\u0010\u0010\u0011J\u0017\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0013\u001a\u00020\u0012H\u0000¢\u0006\u0004\b\u0015\u0010\u0016R\u0017\u0010\u0004\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0019\u0010\u001aR+\u0010\"\u001a\u00020\u001b8\u0006@\u0006X\u0086\u000eø\u0001\u0000ø\u0001\u0001ø\u0001\u0002¢\u0006\u0012\n\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u001e\u0010\u001f\"\u0004\b \u0010!R\"\u0010*\u001a\u00020#8\u0006@\u0006X\u0086.¢\u0006\u0012\n\u0004\b$\u0010%\u001a\u0004\b&\u0010'\"\u0004\b(\u0010)R \u00100\u001a\b\u0012\u0004\u0012\u00020\u00070+8\u0000X\u0080\u0004¢\u0006\f\n\u0004\b,\u0010-\u001a\u0004\b.\u0010/R\u0016\u00103\u001a\u00020\u00148\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b1\u00102R\u001a\u00107\u001a\b\u0012\u0004\u0012\u00020\u0012048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b5\u00106\u0082\u0002\u000f\n\u0002\b\u0019\n\u0005\b¡\u001e0\u0001\n\u0002\b!¨\u00068"}, m122960d2 = {"Landroidx/constraintlayout/compose/n0;", "Lt2/e;", "Landroidx/constraintlayout/compose/SolverState;", "Ll2/d;", "density", "<init>", "(Ll2/d;)V", "", "value", "", "d", "(Ljava/lang/Object;)I", "", "o", "()V", "id", Defaults.ABLY_VERSION_PARAM, "(Ljava/lang/Object;)V", "Lv2/e;", "constraintWidget", "", "y", "(Lv2/e;)Z", "g", "Ll2/d;", "getDensity", "()Ll2/d;", "Ll2/b;", "h", "J", "x", "()J", "A", "(J)V", "rootIncomingConstraints", "Ll2/t;", "i", "Ll2/t;", "w", "()Ll2/t;", "z", "(Ll2/t;)V", "layoutDirection", "", "j", "Ljava/util/List;", "getBaselineNeeded$compose_release", "()Ljava/util/List;", "baselineNeeded", "k", "Z", "dirtyBaselineNeededWidgets", "", "l", "Ljava/util/Set;", "baselineNeededWidgets", "compose_release"}, m122961k = 1, m122962mv = {1, 5, 1}, m122964xi = 48)
/* renamed from: androidx.constraintlayout.compose.n0 */
/* loaded from: classes.dex */
public final class C3677n0 extends C71366e {

    /* renamed from: g, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC42755d density;

    /* renamed from: h, reason: from kotlin metadata */
    public long rootIncomingConstraints;

    /* renamed from: i, reason: from kotlin metadata */
    public EnumC42771t layoutDirection;

    /* renamed from: j, reason: from kotlin metadata */
    @NotNull
    public final List<Object> baselineNeeded;

    /* renamed from: k, reason: from kotlin metadata */
    public boolean dirtyBaselineNeededWidgets;

    /* renamed from: l, reason: from kotlin metadata */
    @NotNull
    public final Set<C77131e> baselineNeededWidgets;

    public C3677n0(@NotNull InterfaceC42755d density) {
        Intrinsics.checkNotNullParameter(density, "density");
        this.density = density;
        this.rootIncomingConstraints = C42754c.m134740b(0, 0, 0, 0, 15, null);
        this.baselineNeeded = new ArrayList();
        this.dirtyBaselineNeededWidgets = true;
        this.baselineNeededWidgets = new LinkedHashSet();
    }

    /* renamed from: A */
    public final void m15736A(long j14) {
        this.rootIncomingConstraints = j14;
    }

    @Override // p608t2.C71366e
    /* renamed from: d */
    public int mo15737d(Object value) {
        return value instanceof C42759h ? this.density.mo6757S0(((C42759h) value).m134769v()) : super.mo15737d(value);
    }

    @Override // p608t2.C71366e
    /* renamed from: o */
    public void mo15738o() {
        C77131e c77131eMo223168a;
        HashMap<Object, InterfaceC71365d> mReferences = this.f285958a;
        Intrinsics.checkNotNullExpressionValue(mReferences, "mReferences");
        Iterator<Map.Entry<Object, InterfaceC71365d>> it = mReferences.entrySet().iterator();
        while (it.hasNext()) {
            InterfaceC71365d value = it.next().getValue();
            if (value != null && (c77131eMo223168a = value.mo223168a()) != null) {
                c77131eMo223168a.mo242050v0();
            }
        }
        this.f285958a.clear();
        HashMap<Object, InterfaceC71365d> mReferences2 = this.f285958a;
        Intrinsics.checkNotNullExpressionValue(mReferences2, "mReferences");
        mReferences2.put(C71366e.f285957f, this.f285961d);
        this.baselineNeeded.clear();
        this.dirtyBaselineNeededWidgets = true;
        super.mo15738o();
    }

    /* renamed from: v */
    public final void m15739v(@NotNull Object id4) {
        Intrinsics.checkNotNullParameter(id4, "id");
        this.baselineNeeded.add(id4);
        this.dirtyBaselineNeededWidgets = true;
    }

    @NotNull
    /* renamed from: w */
    public final EnumC42771t m15740w() {
        EnumC42771t enumC42771t = this.layoutDirection;
        if (enumC42771t != null) {
            return enumC42771t;
        }
        Intrinsics.m123828w("layoutDirection");
        throw null;
    }

    /* renamed from: x, reason: from getter */
    public final long getRootIncomingConstraints() {
        return this.rootIncomingConstraints;
    }

    /* renamed from: y */
    public final boolean m15742y(@NotNull C77131e constraintWidget) {
        Intrinsics.checkNotNullParameter(constraintWidget, "constraintWidget");
        if (this.dirtyBaselineNeededWidgets) {
            this.baselineNeededWidgets.clear();
            Iterator<T> it = this.baselineNeeded.iterator();
            while (it.hasNext()) {
                InterfaceC71365d interfaceC71365d = this.f285958a.get(it.next());
                C77131e c77131eMo223168a = interfaceC71365d == null ? null : interfaceC71365d.mo223168a();
                if (c77131eMo223168a != null) {
                    this.baselineNeededWidgets.add(c77131eMo223168a);
                }
            }
            this.dirtyBaselineNeededWidgets = false;
        }
        return this.baselineNeededWidgets.contains(constraintWidget);
    }

    /* renamed from: z */
    public final void m15743z(@NotNull EnumC42771t enumC42771t) {
        Intrinsics.checkNotNullParameter(enumC42771t, "<set-?>");
        this.layoutDirection = enumC42771t;
    }
}
