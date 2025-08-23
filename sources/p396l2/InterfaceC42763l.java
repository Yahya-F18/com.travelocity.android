package p396l2;

import kotlin.Metadata;
import kotlin.jvm.internal.SourceDebugExtension;
import p422m2.C45972b;
import p422m2.InterfaceC45971a;

/* compiled from: FontScaling.android.kt */
@Metadata(m122959d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0007\n\u0002\b\u0006\bg\u0018\u00002\u00020\u0001J\u0016\u0010\u0004\u001a\u00020\u0003*\u00020\u0002H\u0017ø\u0001\u0000¢\u0006\u0004\b\u0004\u0010\u0005J\u0016\u0010\u0006\u001a\u00020\u0002*\u00020\u0003H\u0017ø\u0001\u0000¢\u0006\u0004\b\u0006\u0010\u0007R\u001a\u0010\r\u001a\u00020\b8&X§\u0004¢\u0006\f\u0012\u0004\b\u000b\u0010\f\u001a\u0004\b\t\u0010\nø\u0001\u0001\u0082\u0002\r\n\u0005\b¡\u001e0\u0001\n\u0004\b!0\u0001¨\u0006\u000eÀ\u0006\u0003"}, m122960d2 = {"Ll2/l;", "", "Ll2/h;", "Ll2/v;", "B", "(F)J", "o", "(J)F", "", "t1", "()F", "getFontScale$annotations", "()V", "fontScale", "ui-unit_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: l2.l */
/* loaded from: classes.dex */
public interface InterfaceC42763l {
    /* renamed from: B */
    default long mo6754B(float f14) {
        C45972b c45972b = C45972b.f184829a;
        if (!c45972b.m144837f(getFontScale())) {
            return C42774w.m134875e(f14 / getFontScale());
        }
        InterfaceC45971a interfaceC45971aM144833b = c45972b.m144833b(getFontScale());
        return C42774w.m134875e(interfaceC45971aM144833b != null ? interfaceC45971aM144833b.mo134857a(f14) : f14 / getFontScale());
    }

    /* renamed from: o */
    default float mo6761o(long j14) {
        if (!C42775x.m134886g(C42773v.m134865g(j14), C42775x.INSTANCE.m134891b())) {
            C42764m.m134800b("Only Sp can convert to Px");
        }
        C45972b c45972b = C45972b.f184829a;
        if (!c45972b.m144837f(getFontScale())) {
            return C42759h.m134762p(C42773v.m134866h(j14) * getFontScale());
        }
        InterfaceC45971a interfaceC45971aM144833b = c45972b.m144833b(getFontScale());
        return interfaceC45971aM144833b == null ? C42759h.m134762p(C42773v.m134866h(j14) * getFontScale()) : C42759h.m134762p(interfaceC45971aM144833b.mo134858b(C42773v.m134866h(j14)));
    }

    /* renamed from: t1 */
    float getFontScale();
}
