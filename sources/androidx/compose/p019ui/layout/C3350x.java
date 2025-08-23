package androidx.compose.p019ui.layout;

import androidx.compose.p019ui.node.AbstractC3386l;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import p165d1.C21061g;
import p165d1.C21062h;
import p165d1.C21063i;
import p396l2.C42769r;

/* compiled from: LayoutCoordinates.kt */
@Metadata(m122959d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\u001a\u0011\u0010\u0002\u001a\u00020\u0001*\u00020\u0000¢\u0006\u0004\b\u0002\u0010\u0003\u001a\u0011\u0010\u0004\u001a\u00020\u0001*\u00020\u0000¢\u0006\u0004\b\u0004\u0010\u0003\u001a\u0011\u0010\u0006\u001a\u00020\u0005*\u00020\u0000¢\u0006\u0004\b\u0006\u0010\u0007\u001a\u0011\u0010\b\u001a\u00020\u0005*\u00020\u0000¢\u0006\u0004\b\b\u0010\u0007\u001a\u0011\u0010\t\u001a\u00020\u0001*\u00020\u0000¢\u0006\u0004\b\t\u0010\u0003\u001a\u0011\u0010\n\u001a\u00020\u0005*\u00020\u0000¢\u0006\u0004\b\n\u0010\u0007\u001a\u0011\u0010\u000b\u001a\u00020\u0000*\u00020\u0000¢\u0006\u0004\b\u000b\u0010\f¨\u0006\r"}, m122960d2 = {"Landroidx/compose/ui/layout/w;", "Ld1/g;", PhoneLaunchActivity.TAG, "(Landroidx/compose/ui/layout/w;)J", "g", "Ld1/i;", "b", "(Landroidx/compose/ui/layout/w;)Ld1/i;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "e", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "d", "(Landroidx/compose/ui/layout/w;)Landroidx/compose/ui/layout/w;", "ui_release"}, m122961k = 2, m122962mv = {1, 8, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: androidx.compose.ui.layout.x */
/* loaded from: classes.dex */
public final class C3350x {
    @NotNull
    /* renamed from: a */
    public static final C21063i m14156a(@NotNull InterfaceC3348w interfaceC3348w) {
        C21063i c21063iM14154O;
        InterfaceC3348w interfaceC3348wMo14055k0 = interfaceC3348w.mo14055k0();
        return (interfaceC3348wMo14055k0 == null || (c21063iM14154O = InterfaceC3348w.m14154O(interfaceC3348wMo14055k0, interfaceC3348w, false, 2, null)) == null) ? new C21063i(0.0f, 0.0f, C42769r.m134846g(interfaceC3348w.mo14052b()), C42769r.m134845f(interfaceC3348w.mo14052b())) : c21063iM14154O;
    }

    @NotNull
    /* renamed from: b */
    public static final C21063i m14157b(@NotNull InterfaceC3348w interfaceC3348w) {
        return InterfaceC3348w.m14154O(m14159d(interfaceC3348w), interfaceC3348w, false, 2, null);
    }

    @NotNull
    /* renamed from: c */
    public static final C21063i m14158c(@NotNull InterfaceC3348w interfaceC3348w) {
        InterfaceC3348w interfaceC3348wM14159d = m14159d(interfaceC3348w);
        float fM134846g = C42769r.m134846g(interfaceC3348wM14159d.mo14052b());
        float fM134845f = C42769r.m134845f(interfaceC3348wM14159d.mo14052b());
        C21063i c21063iM14157b = m14157b(interfaceC3348w);
        float fM61930o = c21063iM14157b.m61930o();
        if (fM61930o < 0.0f) {
            fM61930o = 0.0f;
        }
        if (fM61930o > fM134846g) {
            fM61930o = fM134846g;
        }
        float fM61933r = c21063iM14157b.m61933r();
        if (fM61933r < 0.0f) {
            fM61933r = 0.0f;
        }
        if (fM61933r > fM134845f) {
            fM61933r = fM134845f;
        }
        float fM61931p = c21063iM14157b.m61931p();
        if (fM61931p < 0.0f) {
            fM61931p = 0.0f;
        }
        if (fM61931p <= fM134846g) {
            fM134846g = fM61931p;
        }
        float fM61924i = c21063iM14157b.m61924i();
        float f14 = fM61924i >= 0.0f ? fM61924i : 0.0f;
        if (f14 <= fM134845f) {
            fM134845f = f14;
        }
        if (fM61930o == fM134846g || fM61933r == fM134845f) {
            return C21063i.INSTANCE.m61942a();
        }
        long jMo14050Z = interfaceC3348wM14159d.mo14050Z(C21062h.m61909a(fM61930o, fM61933r));
        long jMo14050Z2 = interfaceC3348wM14159d.mo14050Z(C21062h.m61909a(fM134846g, fM61933r));
        long jMo14050Z3 = interfaceC3348wM14159d.mo14050Z(C21062h.m61909a(fM134846g, fM134845f));
        long jMo14050Z4 = interfaceC3348wM14159d.mo14050Z(C21062h.m61909a(fM61930o, fM134845f));
        float fM61896m = C21061g.m61896m(jMo14050Z);
        float fM61896m2 = C21061g.m61896m(jMo14050Z2);
        float fM61896m3 = C21061g.m61896m(jMo14050Z4);
        float fM61896m4 = C21061g.m61896m(jMo14050Z3);
        float fMin = Math.min(fM61896m, Math.min(fM61896m2, Math.min(fM61896m3, fM61896m4)));
        float fMax = Math.max(fM61896m, Math.max(fM61896m2, Math.max(fM61896m3, fM61896m4)));
        float fM61897n = C21061g.m61897n(jMo14050Z);
        float fM61897n2 = C21061g.m61897n(jMo14050Z2);
        float fM61897n3 = C21061g.m61897n(jMo14050Z4);
        float fM61897n4 = C21061g.m61897n(jMo14050Z3);
        return new C21063i(fMin, Math.min(fM61897n, Math.min(fM61897n2, Math.min(fM61897n3, fM61897n4))), fMax, Math.max(fM61897n, Math.max(fM61897n2, Math.max(fM61897n3, fM61897n4))));
    }

    @NotNull
    /* renamed from: d */
    public static final InterfaceC3348w m14159d(@NotNull InterfaceC3348w interfaceC3348w) {
        InterfaceC3348w interfaceC3348w2;
        InterfaceC3348w interfaceC3348wMo14055k0 = interfaceC3348w.mo14055k0();
        while (true) {
            InterfaceC3348w interfaceC3348w3 = interfaceC3348wMo14055k0;
            interfaceC3348w2 = interfaceC3348w;
            interfaceC3348w = interfaceC3348w3;
            if (interfaceC3348w == null) {
                break;
            }
            interfaceC3348wMo14055k0 = interfaceC3348w.mo14055k0();
        }
        AbstractC3386l abstractC3386l = interfaceC3348w2 instanceof AbstractC3386l ? (AbstractC3386l) interfaceC3348w2 : null;
        if (abstractC3386l == null) {
            return interfaceC3348w2;
        }
        AbstractC3386l wrappedBy = abstractC3386l.getWrappedBy();
        while (true) {
            AbstractC3386l abstractC3386l2 = wrappedBy;
            AbstractC3386l abstractC3386l3 = abstractC3386l;
            abstractC3386l = abstractC3386l2;
            if (abstractC3386l == null) {
                return abstractC3386l3;
            }
            wrappedBy = abstractC3386l.getWrappedBy();
        }
    }

    /* renamed from: e */
    public static final long m14160e(@NotNull InterfaceC3348w interfaceC3348w) {
        InterfaceC3348w interfaceC3348wMo14055k0 = interfaceC3348w.mo14055k0();
        return interfaceC3348wMo14055k0 != null ? interfaceC3348wMo14055k0.mo14058s0(interfaceC3348w, C21061g.INSTANCE.m61908c()) : C21061g.INSTANCE.m61908c();
    }

    /* renamed from: f */
    public static final long m14161f(@NotNull InterfaceC3348w interfaceC3348w) {
        return interfaceC3348w.mo14056l0(C21061g.INSTANCE.m61908c());
    }

    /* renamed from: g */
    public static final long m14162g(@NotNull InterfaceC3348w interfaceC3348w) {
        return interfaceC3348w.mo14050Z(C21061g.INSTANCE.m61908c());
    }
}
