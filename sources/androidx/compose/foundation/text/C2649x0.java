package androidx.compose.foundation.text;

import androidx.compose.p019ui.layout.InterfaceC3348w;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import p165d1.C21061g;
import p724x1.TextLayoutResult;

/* compiled from: TextLayoutResultProxy.kt */
@Metadata(m122959d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0002\b\u0014\b\u0000\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0007\u0010\bJ\"\u0010\u000e\u001a\u00020\r2\u0006\u0010\n\u001a\u00020\t2\b\b\u0002\u0010\f\u001a\u00020\u000bø\u0001\u0000¢\u0006\u0004\b\u000e\u0010\u000fJ\u0018\u0010\u0011\u001a\u00020\u000b2\u0006\u0010\u0010\u001a\u00020\tø\u0001\u0000¢\u0006\u0004\b\u0011\u0010\u0012J\u001a\u0010\u0013\u001a\u00020\t2\u0006\u0010\u0010\u001a\u00020\tH\u0000ø\u0001\u0000¢\u0006\u0004\b\u0013\u0010\u0014J\u001a\u0010\u0015\u001a\u00020\t2\u0006\u0010\u0010\u001a\u00020\tH\u0000ø\u0001\u0000¢\u0006\u0004\b\u0015\u0010\u0014J\u0016\u0010\u0016\u001a\u00020\t*\u00020\tH\u0002ø\u0001\u0000¢\u0006\u0004\b\u0016\u0010\u0014R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019R$\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u001c\u0010\u001d\"\u0004\b\u001e\u0010\u001fR$\u0010\u0006\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001c\u0010\u001b\u001a\u0004\b\u001a\u0010\u001d\"\u0004\b \u0010\u001f\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001¨\u0006!"}, m122960d2 = {"Landroidx/compose/foundation/text/x0;", "", "Lx1/o0;", "value", "Landroidx/compose/ui/layout/w;", "innerTextFieldCoordinates", "decorationBoxCoordinates", "<init>", "(Lx1/o0;Landroidx/compose/ui/layout/w;Landroidx/compose/ui/layout/w;)V", "Ld1/g;", "position", "", "coerceInVisibleBounds", "", "d", "(JZ)I", "offset", "g", "(J)Z", "j", "(J)J", "k", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lx1/o0;", PhoneLaunchActivity.TAG, "()Lx1/o0;", "b", "Landroidx/compose/ui/layout/w;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "()Landroidx/compose/ui/layout/w;", "i", "(Landroidx/compose/ui/layout/w;)V", "h", "foundation_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: androidx.compose.foundation.text.x0 */
/* loaded from: classes.dex */
public final class C2649x0 {

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final TextLayoutResult value;

    /* renamed from: b, reason: from kotlin metadata */
    public InterfaceC3348w innerTextFieldCoordinates;

    /* renamed from: c, reason: from kotlin metadata */
    public InterfaceC3348w decorationBoxCoordinates;

    public C2649x0(@NotNull TextLayoutResult textLayoutResult, InterfaceC3348w interfaceC3348w, InterfaceC3348w interfaceC3348w2) {
        this.value = textLayoutResult;
        this.innerTextFieldCoordinates = interfaceC3348w;
        this.decorationBoxCoordinates = interfaceC3348w2;
    }

    /* renamed from: e */
    public static /* synthetic */ int m10447e(C2649x0 c2649x0, long j14, boolean z14, int i14, Object obj) {
        if ((i14 & 2) != 0) {
            z14 = true;
        }
        return c2649x0.m10451d(j14, z14);
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x001e  */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final long m10448a(long r5) {
        /*
            r4 = this;
            androidx.compose.ui.layout.w r0 = r4.innerTextFieldCoordinates
            if (r0 == 0) goto L1e
            boolean r1 = r0.isAttached()
            if (r1 == 0) goto L16
            androidx.compose.ui.layout.w r4 = r4.decorationBoxCoordinates
            r1 = 0
            if (r4 == 0) goto L1c
            r2 = 0
            r3 = 2
            d1.i r1 = androidx.compose.p019ui.layout.InterfaceC3348w.m14154O(r4, r0, r2, r3, r1)
            goto L1c
        L16:
            d1.i$a r4 = p165d1.C21063i.INSTANCE
            d1.i r1 = r4.m61942a()
        L1c:
            if (r1 != 0) goto L24
        L1e:
            d1.i$a r4 = p165d1.C21063i.INSTANCE
            d1.i r1 = r4.m61942a()
        L24:
            long r4 = androidx.compose.foundation.text.C2651y0.m10467a(r5, r1)
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.foundation.text.C2649x0.m10448a(long):long");
    }

    /* renamed from: b, reason: from getter */
    public final InterfaceC3348w getDecorationBoxCoordinates() {
        return this.decorationBoxCoordinates;
    }

    /* renamed from: c, reason: from getter */
    public final InterfaceC3348w getInnerTextFieldCoordinates() {
        return this.innerTextFieldCoordinates;
    }

    /* renamed from: d */
    public final int m10451d(long position, boolean coerceInVisibleBounds) {
        if (coerceInVisibleBounds) {
            position = m10448a(position);
        }
        return this.value.m257712x(m10456j(position));
    }

    @NotNull
    /* renamed from: f, reason: from getter */
    public final TextLayoutResult getValue() {
        return this.value;
    }

    /* renamed from: g */
    public final boolean m10453g(long offset) {
        long jM10456j = m10456j(m10448a(offset));
        int iM257706r = this.value.m257706r(C21061g.m61897n(jM10456j));
        return C21061g.m61896m(jM10456j) >= this.value.m257707s(iM257706r) && C21061g.m61896m(jM10456j) <= this.value.m257708t(iM257706r);
    }

    /* renamed from: h */
    public final void m10454h(InterfaceC3348w interfaceC3348w) {
        this.decorationBoxCoordinates = interfaceC3348w;
    }

    /* renamed from: i */
    public final void m10455i(InterfaceC3348w interfaceC3348w) {
        this.innerTextFieldCoordinates = interfaceC3348w;
    }

    /* renamed from: j */
    public final long m10456j(long offset) {
        InterfaceC3348w interfaceC3348w;
        InterfaceC3348w interfaceC3348w2 = this.innerTextFieldCoordinates;
        if (interfaceC3348w2 != null) {
            if (!interfaceC3348w2.isAttached()) {
                interfaceC3348w2 = null;
            }
            if (interfaceC3348w2 != null && (interfaceC3348w = this.decorationBoxCoordinates) != null) {
                InterfaceC3348w interfaceC3348w3 = interfaceC3348w.isAttached() ? interfaceC3348w : null;
                if (interfaceC3348w3 != null) {
                    return interfaceC3348w2.mo14058s0(interfaceC3348w3, offset);
                }
            }
        }
        return offset;
    }

    /* renamed from: k */
    public final long m10457k(long offset) {
        InterfaceC3348w interfaceC3348w;
        InterfaceC3348w interfaceC3348w2 = this.innerTextFieldCoordinates;
        if (interfaceC3348w2 != null) {
            if (!interfaceC3348w2.isAttached()) {
                interfaceC3348w2 = null;
            }
            if (interfaceC3348w2 != null && (interfaceC3348w = this.decorationBoxCoordinates) != null) {
                InterfaceC3348w interfaceC3348w3 = interfaceC3348w.isAttached() ? interfaceC3348w : null;
                if (interfaceC3348w3 != null) {
                    return interfaceC3348w3.mo14058s0(interfaceC3348w2, offset);
                }
            }
        }
        return offset;
    }

    public /* synthetic */ C2649x0(TextLayoutResult textLayoutResult, InterfaceC3348w interfaceC3348w, InterfaceC3348w interfaceC3348w2, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        this(textLayoutResult, (i14 & 2) != 0 ? null : interfaceC3348w, (i14 & 4) != 0 ? null : interfaceC3348w2);
    }
}
