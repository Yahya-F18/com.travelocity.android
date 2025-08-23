package androidx.compose.foundation.text.input.internal;

import androidx.compose.p019ui.layout.InterfaceC3348w;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import p165d1.C21061g;
import p165d1.C21062h;
import p165d1.C21063i;

/* compiled from: TextLayoutState.kt */
@Metadata(m122959d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\u001a\u001e\u0010\u0003\u001a\u00020\u0000*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\u0000ø\u0001\u0000¢\u0006\u0004\b\u0003\u0010\u0004\u001a\u001e\u0010\u0007\u001a\u00020\u0000*\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0000H\u0000ø\u0001\u0000¢\u0006\u0004\b\u0007\u0010\b\u001a\u001e\u0010\t\u001a\u00020\u0000*\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0000H\u0000ø\u0001\u0000¢\u0006\u0004\b\t\u0010\b\u001a\u001e\u0010\n\u001a\u00020\u0000*\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0000H\u0000ø\u0001\u0000¢\u0006\u0004\b\n\u0010\b\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001¨\u0006\u000b"}, m122960d2 = {"Ld1/g;", "Ld1/i;", "rect", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(JLd1/i;)J", "Landroidx/compose/foundation/text/input/internal/TextLayoutState;", "offset", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Landroidx/compose/foundation/text/input/internal/TextLayoutState;J)J", "b", "d", "foundation_release"}, m122961k = 2, m122962mv = {1, 8, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: androidx.compose.foundation.text.input.internal.m3 */
/* loaded from: classes.dex */
public final class C2476m3 {
    /* renamed from: a */
    public static final long m9553a(long j14, @NotNull C21063i c21063i) {
        return C21062h.m61909a(C21061g.m61896m(j14) < c21063i.m61930o() ? c21063i.m61930o() : C21061g.m61896m(j14) > c21063i.m61931p() ? c21063i.m61931p() : C21061g.m61896m(j14), C21061g.m61897n(j14) < c21063i.m61933r() ? c21063i.m61933r() : C21061g.m61897n(j14) > c21063i.m61924i() ? c21063i.m61924i() : C21061g.m61897n(j14));
    }

    /* renamed from: b */
    public static final long m9554b(@NotNull TextLayoutState textLayoutState, long j14) {
        C21061g c21061gM61887d;
        InterfaceC3348w interfaceC3348wM9117j = textLayoutState.m9117j();
        if (interfaceC3348wM9117j != null) {
            InterfaceC3348w interfaceC3348wM9113e = textLayoutState.m9113e();
            if (interfaceC3348wM9113e != null) {
                c21061gM61887d = C21061g.m61887d((interfaceC3348wM9117j.isAttached() && interfaceC3348wM9113e.isAttached()) ? interfaceC3348wM9117j.mo14058s0(interfaceC3348wM9113e, j14) : j14);
            } else {
                c21061gM61887d = null;
            }
            if (c21061gM61887d != null) {
                return c21061gM61887d.getPackedValue();
            }
        }
        return j14;
    }

    /* renamed from: c */
    public static final long m9555c(@NotNull TextLayoutState textLayoutState, long j14) {
        InterfaceC3348w interfaceC3348wM9117j = textLayoutState.m9117j();
        if (interfaceC3348wM9117j != null) {
            C21061g c21061gM61887d = null;
            if (!interfaceC3348wM9117j.isAttached()) {
                interfaceC3348wM9117j = null;
            }
            if (interfaceC3348wM9117j != null) {
                InterfaceC3348w interfaceC3348wM9112d = textLayoutState.m9112d();
                if (interfaceC3348wM9112d != null) {
                    if (!interfaceC3348wM9112d.isAttached()) {
                        interfaceC3348wM9112d = null;
                    }
                    if (interfaceC3348wM9112d != null) {
                        c21061gM61887d = C21061g.m61887d(interfaceC3348wM9112d.mo14058s0(interfaceC3348wM9117j, j14));
                    }
                }
                if (c21061gM61887d != null) {
                    return c21061gM61887d.getPackedValue();
                }
            }
        }
        return j14;
    }

    /* renamed from: d */
    public static final long m9556d(@NotNull TextLayoutState textLayoutState, long j14) {
        InterfaceC3348w interfaceC3348wM9113e = textLayoutState.m9113e();
        return (interfaceC3348wM9113e == null || !interfaceC3348wM9113e.isAttached()) ? j14 : interfaceC3348wM9113e.mo14046A0(j14);
    }
}
