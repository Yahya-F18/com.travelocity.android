package p305i0;

import androidx.compose.foundation.InterfaceC2256m0;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Deprecated;
import kotlin.InterfaceC53426d3;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import p002a0.InterfaceC0013i;
import p002a0.InterfaceC0018n;
import p226f1.InterfaceC26244f;
import xv3.InterfaceC84103o0;

/* compiled from: Ripple.kt */
@Deprecated
@Metadata(m122959d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\b!\u0018\u00002\u00020\u0001B\u001d\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u001f\u0010\u000e\u001a\u00020\r2\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\u000bH&¢\u0006\u0004\b\u000e\u0010\u000fJ\u0017\u0010\u0010\u001a\u00020\r2\u0006\u0010\n\u001a\u00020\tH&¢\u0006\u0004\b\u0010\u0010\u0011J\u001f\u0010\u0013\u001a\u00020\r2\u0006\u0010\n\u001a\u00020\u00122\u0006\u0010\f\u001a\u00020\u000bH\u0000¢\u0006\u0004\b\u0013\u0010\u0014J$\u0010\u001a\u001a\u00020\r*\u00020\u00152\u0006\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0019\u001a\u00020\u0018ø\u0001\u0000¢\u0006\u0004\b\u001a\u0010\u001bR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001a\u0010\u001cR\u0014\u0010 \u001a\u00020\u001d8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001e\u0010\u001f\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001¨\u0006!"}, m122960d2 = {"Li0/m;", "Landroidx/compose/foundation/m0;", "", "bounded", "Ln0/d3;", "Li0/g;", "rippleAlpha", "<init>", "(ZLn0/d3;)V", "La0/n$b;", "interaction", "Lxv3/o0;", "scope", "", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(La0/n$b;Lxv3/o0;)V", "g", "(La0/n$b;)V", "La0/i;", "h", "(La0/i;Lxv3/o0;)V", "Lf1/f;", "Ll2/h;", "radius", "Landroidx/compose/ui/graphics/Color;", "color", "d", "(Lf1/f;FJ)V", "Z", "Li0/s;", "e", "Li0/s;", "stateLayer", "material-ripple_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: i0.m */
/* loaded from: classes.dex */
public abstract class AbstractC33432m implements InterfaceC2256m0 {

    /* renamed from: d, reason: from kotlin metadata */
    public final boolean bounded;

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public final C33438s stateLayer;

    /* compiled from: Ripple.kt */
    @Metadata(m122959d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m122960d2 = {"Li0/g;", "g", "()Li0/g;"}, m122961k = 3, m122962mv = {1, 8, 0})
    /* renamed from: i0.m$a */
    public static final class a extends Lambda implements Function0<RippleAlpha> {

        /* renamed from: d */
        public final /* synthetic */ InterfaceC53426d3<RippleAlpha> f126138d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(InterfaceC53426d3<RippleAlpha> interfaceC53426d3) {
            super(0);
            this.f126138d = interfaceC53426d3;
        }

        @Override // kotlin.jvm.functions.Function0
        @NotNull
        /* renamed from: g, reason: merged with bridge method [inline-methods] */
        public final RippleAlpha invoke() {
            return this.f126138d.getValue();
        }
    }

    public AbstractC33432m(boolean z14, @NotNull InterfaceC53426d3<RippleAlpha> interfaceC53426d3) {
        this.bounded = z14;
        this.stateLayer = new C33438s(z14, new a(interfaceC53426d3));
    }

    /* renamed from: c */
    public abstract void mo99035c(@NotNull InterfaceC0018n.b interaction, @NotNull InterfaceC84103o0 scope);

    /* renamed from: d */
    public final void m99071d(@NotNull InterfaceC26244f interfaceC26244f, float f14, long j14) {
        this.stateLayer.m99105b(interfaceC26244f, Float.isNaN(f14) ? C33428i.m99065a(interfaceC26244f, this.bounded, interfaceC26244f.mo77893d()) : interfaceC26244f.mo6765w1(f14), j14);
    }

    /* renamed from: g */
    public abstract void mo99036g(@NotNull InterfaceC0018n.b interaction);

    /* renamed from: h */
    public final void m99072h(@NotNull InterfaceC0013i interaction, @NotNull InterfaceC84103o0 scope) {
        this.stateLayer.m99106c(interaction, scope);
    }
}
