package androidx.compose.p019ui.draw;

import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.graphics.C3192k2;
import androidx.compose.p019ui.graphics.C3220s1;
import androidx.compose.p019ui.graphics.C3226u1;
import androidx.compose.p019ui.graphics.C3244y0;
import androidx.compose.p019ui.graphics.InterfaceC3172f2;
import androidx.compose.p019ui.graphics.InterfaceC3247z0;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import p396l2.C42759h;

/* compiled from: Blur.kt */
@Metadata(m122959d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\u001a0\u0010\u0006\u001a\u00020\u0000*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\u0006\u0010\u0003\u001a\u00020\u00012\b\b\u0002\u0010\u0005\u001a\u00020\u0004H\u0007ø\u0001\u0000¢\u0006\u0004\b\u0006\u0010\u0007\u001a(\u0010\t\u001a\u00020\u0000*\u00020\u00002\u0006\u0010\b\u001a\u00020\u00012\b\b\u0002\u0010\u0005\u001a\u00020\u0004H\u0007ø\u0001\u0000¢\u0006\u0004\b\t\u0010\n\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001¨\u0006\u000b"}, m122960d2 = {"Landroidx/compose/ui/Modifier;", "Ll2/h;", "radiusX", "radiusY", "Landroidx/compose/ui/draw/c;", "edgeTreatment", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Landroidx/compose/ui/Modifier;FFLandroidx/compose/ui/graphics/f2;)Landroidx/compose/ui/Modifier;", "radius", "b", "(Landroidx/compose/ui/Modifier;FLandroidx/compose/ui/graphics/f2;)Landroidx/compose/ui/Modifier;", "ui_release"}, m122961k = 2, m122962mv = {1, 8, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: androidx.compose.ui.draw.b */
/* loaded from: classes.dex */
public final class C3074b {

    /* compiled from: Blur.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Landroidx/compose/ui/graphics/z0;", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Landroidx/compose/ui/graphics/z0;)V"}, m122961k = 3, m122962mv = {1, 8, 0})
    /* renamed from: androidx.compose.ui.draw.b$a */
    public static final class a extends Lambda implements Function1<InterfaceC3247z0, Unit> {

        /* renamed from: d */
        public final /* synthetic */ float f17881d;

        /* renamed from: e */
        public final /* synthetic */ float f17882e;

        /* renamed from: f */
        public final /* synthetic */ int f17883f;

        /* renamed from: g */
        public final /* synthetic */ InterfaceC3172f2 f17884g;

        /* renamed from: h */
        public final /* synthetic */ boolean f17885h;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(float f14, float f15, int i14, InterfaceC3172f2 interfaceC3172f2, boolean z14) {
            super(1);
            this.f17881d = f14;
            this.f17882e = f15;
            this.f17883f = i14;
            this.f17884g = interfaceC3172f2;
            this.f17885h = z14;
        }

        /* renamed from: a */
        public final void m12820a(@NotNull InterfaceC3247z0 interfaceC3247z0) {
            float fMo6765w1 = interfaceC3247z0.mo6765w1(this.f17881d);
            float fMo6765w12 = interfaceC3247z0.mo6765w1(this.f17882e);
            interfaceC3247z0.mo13172k((fMo6765w1 <= 0.0f || fMo6765w12 <= 0.0f) ? null : C3226u1.m13601a(fMo6765w1, fMo6765w12, this.f17883f));
            InterfaceC3172f2 interfaceC3172f2M13574a = this.f17884g;
            if (interfaceC3172f2M13574a == null) {
                interfaceC3172f2M13574a = C3220s1.m13574a();
            }
            interfaceC3247z0.mo13182r0(interfaceC3172f2M13574a);
            interfaceC3247z0.mo13185t(this.f17885h);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3247z0 interfaceC3247z0) {
            m12820a(interfaceC3247z0);
            return Unit.f159932a;
        }
    }

    @NotNull
    /* renamed from: a */
    public static final Modifier m12817a(@NotNull Modifier modifier, float f14, float f15, @NotNull InterfaceC3172f2 interfaceC3172f2) {
        int iM13461b;
        boolean z14;
        if (interfaceC3172f2 != null) {
            iM13461b = C3192k2.INSTANCE.m13460a();
            z14 = true;
        } else {
            iM13461b = C3192k2.INSTANCE.m13461b();
            z14 = false;
        }
        float f16 = 0;
        return ((C42759h.m134761m(f14, C42759h.m134762p(f16)) <= 0 || C42759h.m134761m(f15, C42759h.m134762p(f16)) <= 0) && !z14) ? modifier : C3244y0.m13758a(modifier, new a(f14, f15, iM13461b, interfaceC3172f2, z14));
    }

    @NotNull
    /* renamed from: b */
    public static final Modifier m12818b(@NotNull Modifier modifier, float f14, @NotNull InterfaceC3172f2 interfaceC3172f2) {
        return m12817a(modifier, f14, f14, interfaceC3172f2);
    }

    /* renamed from: c */
    public static /* synthetic */ Modifier m12819c(Modifier modifier, float f14, C3075c c3075c, int i14, Object obj) {
        if ((i14 & 2) != 0) {
            c3075c = C3075c.m12822b(C3075c.INSTANCE.m12828a());
        }
        return m12818b(modifier, f14, c3075c.getShape());
    }
}
