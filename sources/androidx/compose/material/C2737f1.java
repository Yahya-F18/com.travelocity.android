package androidx.compose.material;

import androidx.compose.p019ui.graphics.Color;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.AbstractC53500u1;
import kotlin.C53482q;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import p396l2.C42759h;

/* compiled from: ElevationOverlay.kt */
@Metadata(m122959d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\b\u001a\"\u0010\u0004\u001a\u00020\u00002\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u0002H\u0003ø\u0001\u0000¢\u0006\u0004\b\u0004\u0010\u0005\"\u001f\u0010\f\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00070\u00068\u0006¢\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\n\u0010\u000b\"\u001d\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u0004\u0010\t\u001a\u0004\b\r\u0010\u000b\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001¨\u0006\u000f"}, m122960d2 = {"Landroidx/compose/ui/graphics/Color;", "backgroundColor", "Ll2/h;", "elevation", "b", "(JFLandroidx/compose/runtime/a;I)J", "Ln0/u1;", "Landroidx/compose/material/e1;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ln0/u1;", "d", "()Ln0/u1;", "LocalElevationOverlay", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "LocalAbsoluteElevation", "material_release"}, m122961k = 2, m122962mv = {1, 8, 0}, m122964xi = 48)
/* renamed from: androidx.compose.material.f1 */
/* loaded from: classes.dex */
public final class C2737f1 {

    /* renamed from: a */
    @NotNull
    public static final AbstractC53500u1<InterfaceC2732e1> f14581a = C53482q.m167590f(b.f14584d);

    /* renamed from: b */
    @NotNull
    public static final AbstractC53500u1<C42759h> f14582b = C53482q.m167588d(null, a.f14583d, 1, null);

    /* compiled from: ElevationOverlay.kt */
    @Metadata(m122959d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m122960d2 = {"Ll2/h;", "g", "()F"}, m122961k = 3, m122962mv = {1, 8, 0})
    @SourceDebugExtension
    /* renamed from: androidx.compose.material.f1$a */
    public static final class a extends Lambda implements Function0<C42759h> {

        /* renamed from: d */
        public static final a f14583d = new a();

        public a() {
            super(0);
        }

        /* renamed from: g */
        public final float m10799g() {
            return C42759h.m134762p(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ C42759h invoke() {
            return C42759h.m134760k(m10799g());
        }
    }

    /* compiled from: ElevationOverlay.kt */
    @Metadata(m122959d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u0004\u0018\u00010\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m122960d2 = {"Landroidx/compose/material/e1;", "g", "()Landroidx/compose/material/e1;"}, m122961k = 3, m122962mv = {1, 8, 0})
    /* renamed from: androidx.compose.material.f1$b */
    public static final class b extends Lambda implements Function0<InterfaceC2732e1> {

        /* renamed from: d */
        public static final b f14584d = new b();

        public b() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        /* renamed from: g, reason: merged with bridge method [inline-methods] */
        public final InterfaceC2732e1 invoke() {
            return C2771l0.f14962a;
        }
    }

    /* renamed from: b */
    public static final long m10796b(long j14, float f14, InterfaceC3048a interfaceC3048a, int i14) {
        if (C3049b.m12463J()) {
            C3049b.m12472S(1613340891, i14, -1, "androidx.compose.material.calculateForegroundColor (ElevationOverlay.kt:86)");
        }
        long jM13120n = Color.m13120n(C2838y.m11332b(j14, interfaceC3048a, i14 & 14), ((((float) Math.log(f14 + 1)) * 4.5f) + 2.0f) / 100.0f, 0.0f, 0.0f, 0.0f, 14, null);
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        return jM13120n;
    }

    @NotNull
    /* renamed from: c */
    public static final AbstractC53500u1<C42759h> m10797c() {
        return f14582b;
    }

    @NotNull
    /* renamed from: d */
    public static final AbstractC53500u1<InterfaceC2732e1> m10798d() {
        return f14581a;
    }
}
