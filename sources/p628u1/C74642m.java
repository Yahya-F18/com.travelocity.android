package p628u1;

import androidx.compose.p019ui.layout.C3350x;
import androidx.compose.p019ui.layout.InterfaceC3348w;
import androidx.compose.p019ui.node.AbstractC3386l;
import androidx.compose.p019ui.platform.C3504n2;
import androidx.compose.p019ui.semantics.ScrollAxisRange;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.util.List;
import kotlin.KotlinNothingValueException;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import p165d1.C21061g;
import p396l2.C42767p;
import p396l2.C42768q;
import p461o1.C56809a;
import p500p0.C59138b;
import p659v1.C77025j;
import p659v1.C77027l;
import p659v1.C77029n;
import p659v1.C77032q;

/* compiled from: ScrollCapture.android.kt */
@Metadata(m122959d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0004\u001a5\u0010\b\u001a\u00020\u00062\u0006\u0010\u0001\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\u0012\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u0004H\u0002¢\u0006\u0004\b\b\u0010\t\u001a\u0019\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00000\n*\u00020\u0000H\u0002¢\u0006\u0004\b\u000b\u0010\f\"E\u0010\u0016\u001a/\b\u0001\u0012\u0013\u0012\u00110\u000e¢\u0006\f\b\u000f\u0012\b\b\u0010\u0012\u0004\b\b(\u0011\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000e0\u0012\u0012\u0006\u0012\u0004\u0018\u00010\u0013\u0018\u00010\r*\u00020\u00008@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b\u0014\u0010\u0015\"\u0018\u0010\u001a\u001a\u00020\u0017*\u00020\u00008BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u0018\u0010\u0019¨\u0006\u001b"}, m122960d2 = {"Lv1/n;", "fromNode", "", "depth", "Lkotlin/Function1;", "Lu1/l;", "", "onCandidate", "d", "(Lv1/n;ILkotlin/jvm/functions/Function1;)V", "", "b", "(Lv1/n;)Ljava/util/List;", "Lkotlin/Function2;", "Ld1/g;", "Lkotlin/ParameterName;", "name", "offset", "Lkotlin/coroutines/Continuation;", "", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Lv1/n;)Lkotlin/jvm/functions/Function2;", "scrollCaptureScrollByAction", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lv1/n;)Z", "canScrollVertically", "ui_release"}, m122961k = 2, m122962mv = {1, 8, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: u1.m */
/* loaded from: classes.dex */
public final class C74642m {
    /* renamed from: a */
    public static final boolean m234780a(C77029n c77029n) {
        Function2<C21061g, Continuation<? super C21061g>, Object> function2M234782c = m234782c(c77029n);
        ScrollAxisRange scrollAxisRange = (ScrollAxisRange) C77027l.m241492a(c77029n.getUnmergedConfig(), C77032q.f312889a.m241550I());
        return (function2M234782c == null || scrollAxisRange == null || scrollAxisRange.m15394a().invoke().floatValue() <= 0.0f) ? false : true;
    }

    /* renamed from: b */
    public static final List<C77029n> m234781b(C77029n c77029n) {
        return c77029n.m241515l(false, false, false);
    }

    /* renamed from: c */
    public static final Function2<C21061g, Continuation<? super C21061g>, Object> m234782c(@NotNull C77029n c77029n) {
        return (Function2) C77027l.m241492a(c77029n.getUnmergedConfig(), C77025j.f312832a.m241473u());
    }

    /* renamed from: d */
    public static final void m234783d(C77029n c77029n, int i14, Function1<? super ScrollCaptureCandidate, Unit> function1) {
        C77029n c77029n2;
        C59138b c59138b = new C59138b(new C77029n[16], 0);
        List<C77029n> listM234781b = m234781b(c77029n);
        while (true) {
            c59138b.m185069e(c59138b.getSize(), listM234781b);
            while (c59138b.m185082t()) {
                c77029n2 = (C77029n) c59138b.m185087y(c59138b.getSize() - 1);
                if (C3504n2.m15172g(c77029n2) && !c77029n2.getUnmergedConfig().m241481k(C77032q.f312889a.m241556f())) {
                    AbstractC3386l abstractC3386lM241509e = c77029n2.m241509e();
                    if (abstractC3386lM241509e == null) {
                        C56809a.m177184c("Expected semantics node to have a coordinator.");
                        throw new KotlinNothingValueException();
                    }
                    InterfaceC3348w interfaceC3348wMo14535L1 = abstractC3386lM241509e.mo14535L1();
                    C42767p c42767pM134839b = C42768q.m134839b(C3350x.m14158c(interfaceC3348wMo14535L1));
                    if (c42767pM134839b.m134835m()) {
                        continue;
                    } else {
                        if (!m234780a(c77029n2)) {
                            break;
                        }
                        int i15 = i14 + 1;
                        function1.invoke(new ScrollCaptureCandidate(c77029n2, i15, c42767pM134839b, interfaceC3348wMo14535L1));
                        m234783d(c77029n2, i15, function1);
                    }
                }
            }
            return;
            listM234781b = m234781b(c77029n2);
        }
    }

    /* renamed from: e */
    public static /* synthetic */ void m234784e(C77029n c77029n, int i14, Function1 function1, int i15, Object obj) {
        if ((i15 & 2) != 0) {
            i14 = 0;
        }
        m234783d(c77029n, i14, function1);
    }
}
