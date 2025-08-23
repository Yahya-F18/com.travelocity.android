package androidx.compose.animation;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.Element;
import kotlin.InterfaceC53449i1;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import p165d1.C21061g;
import p165d1.C21063i;
import p165d1.C21064j;
import p165d1.C21067m;
import p760y0.SnapshotStateList;

/* compiled from: SharedElement.kt */
@Metadata(m122959d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u000b\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0000\u0018\u00002\u00020\u0001J(\u0010\t\u001a\u00020\b2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006ø\u0001\u0000¢\u0006\u0004\b\t\u0010\nR\u0017\u0010\u000f\u001a\u00020\u00018\u0006¢\u0006\f\n\u0004\b\u000b\u0010\f\u001a\u0004\b\r\u0010\u000eR/\u0010\u0018\u001a\u0004\u0018\u00010\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u00108B@BX\u0082\u008e\u0002¢\u0006\u0012\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015\"\u0004\b\u0016\u0010\u0017R+\u0010\u001d\u001a\u00020\u00192\u0006\u0010\u0011\u001a\u00020\u00198F@BX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\b\r\u0010\u0013\u001a\u0004\b\u0012\u0010\u001a\"\u0004\b\u001b\u0010\u001cR/\u0010 \u001a\u0004\u0018\u00010\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u00108F@FX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\b\u001e\u0010\u0013\u001a\u0004\b\u000b\u0010\u0015\"\u0004\b\u001f\u0010\u0017R(\u0010%\u001a\u0004\u0018\u00010\u00022\b\u0010\u0011\u001a\u0004\u0018\u00010\u00028\u0000@BX\u0080\u000e¢\u0006\f\n\u0004\b!\u0010\"\u001a\u0004\b#\u0010$R\u001d\u0010*\u001a\b\u0012\u0004\u0012\u00020\u00020&8\u0006¢\u0006\f\n\u0004\b#\u0010'\u001a\u0004\b(\u0010)R\u0017\u0010,\u001a\u00020+8\u0006¢\u0006\f\n\u0004\b,\u0010-\u001a\u0004\b\u001e\u0010.R\u0013\u0010/\u001a\u0004\u0018\u00010\u00108F¢\u0006\u0006\u001a\u0004\b!\u0010\u0015\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001¨\u00060"}, m122960d2 = {"Landroidx/compose/animation/j0;", "", "Landroidx/compose/animation/k0;", "state", "Ld1/m;", "lookaheadSize", "Ld1/g;", "topLeft", "", "h", "(Landroidx/compose/animation/k0;JJ)V", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/Object;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "()Ljava/lang/Object;", Element.JSON_PROPERTY_KEY, "Ld1/i;", "<set-?>", "b", "Ln0/i1;", "g", "()Ld1/i;", "j", "(Ld1/i;)V", "_targetBounds", "", "()Z", "setFoundMatch", "(Z)V", "foundMatch", "d", "i", "currentBounds", "e", "Landroidx/compose/animation/k0;", PhoneLaunchActivity.TAG, "()Landroidx/compose/animation/k0;", "targetBoundsProvider", "Ly0/v;", "Ly0/v;", "getStates", "()Ly0/v;", "states", "Landroidx/compose/animation/o0;", "scope", "Landroidx/compose/animation/o0;", "()Landroidx/compose/animation/o0;", "targetBounds", "animation_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: androidx.compose.animation.j0 */
/* loaded from: classes.dex */
public final class C1820j0 {

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final Object key;

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC53449i1 _targetBounds;

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC53449i1 foundMatch;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC53449i1 currentBounds;

    /* renamed from: e, reason: from kotlin metadata */
    public C1822k0 targetBoundsProvider;

    /* renamed from: f, reason: from kotlin metadata */
    @NotNull
    public final SnapshotStateList<C1822k0> states;

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: a */
    public final C21063i m6422a() {
        return (C21063i) this.currentBounds.getValue();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: b */
    public final boolean m6423b() {
        return ((Boolean) this.foundMatch.getValue()).booleanValue();
    }

    @NotNull
    /* renamed from: c, reason: from getter */
    public final Object getKey() {
        return this.key;
    }

    @NotNull
    /* renamed from: d */
    public final C1830o0 m6425d() {
        return null;
    }

    /* renamed from: e */
    public final C21063i m6426e() {
        C1822k0 c1822k0 = this.targetBoundsProvider;
        m6431j(c1822k0 != null ? C21064j.m61944b(c1822k0.m6432a(), c1822k0.m6439h()) : null);
        return m6428g();
    }

    /* renamed from: f, reason: from getter */
    public final C1822k0 getTargetBoundsProvider() {
        return this.targetBoundsProvider;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: g */
    public final C21063i m6428g() {
        return (C21063i) this._targetBounds.getValue();
    }

    /* renamed from: h */
    public final void m6429h(@NotNull C1822k0 state, long lookaheadSize, long topLeft) {
        if (state.m6434c().m6420b()) {
            this.targetBoundsProvider = state;
            C21063i c21063iM6428g = m6428g();
            C21061g c21061gM61887d = c21063iM6428g != null ? C21061g.m61887d(c21063iM6428g.m61935t()) : null;
            if (c21061gM61887d == null ? false : C21061g.m61893j(c21061gM61887d.getPackedValue(), topLeft)) {
                C21063i c21063iM6428g2 = m6428g();
                C21067m c21067mM61962c = c21063iM6428g2 != null ? C21067m.m61962c(c21063iM6428g2.m61932q()) : null;
                if (c21067mM61962c == null ? false : C21067m.m61965f(c21067mM61962c.getPackedValue(), lookaheadSize)) {
                    return;
                }
            }
            C21063i c21063iM61944b = C21064j.m61944b(topLeft, lookaheadSize);
            m6431j(c21063iM61944b);
            SnapshotStateList<C1822k0> snapshotStateList = this.states;
            int size = snapshotStateList.size();
            for (int i14 = 0; i14 < size; i14++) {
                C1819j c1819jM6434c = snapshotStateList.get(i14).m6434c();
                C21063i c21063iM6422a = m6422a();
                Intrinsics.m123812g(c21063iM6422a);
                c1819jM6434c.m6419a(c21063iM6422a, c21063iM61944b);
            }
        }
    }

    /* renamed from: i */
    public final void m6430i(C21063i c21063i) {
        this.currentBounds.setValue(c21063i);
    }

    /* renamed from: j */
    public final void m6431j(C21063i c21063i) {
        this._targetBounds.setValue(c21063i);
    }
}
