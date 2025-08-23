package androidx.compose.foundation.text.selection;

import androidx.compose.foundation.text.EnumC2569k;
import androidx.compose.foundation.text.selection.Selection;
import androidx.compose.p019ui.layout.C3350x;
import androidx.compose.p019ui.layout.InterfaceC3348w;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.util.List;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.collections.C41063f;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.C41123b;
import org.jetbrains.annotations.NotNull;
import p165d1.C21061g;
import p165d1.C21062h;
import p165d1.C21063i;
import p165d1.C21064j;
import p396l2.C42769r;
import p724x1.C81433t0;

/* compiled from: SelectionManager.kt */
@Metadata(m122959d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0006\u001a%\u0010\u0003\u001a\u0004\u0018\u00010\u00002\b\u0010\u0001\u001a\u0004\u0018\u00010\u00002\b\u0010\u0002\u001a\u0004\u0018\u00010\u0000H\u0000¢\u0006\u0004\b\u0003\u0010\u0004\u001a%\u0010\u0007\u001a\b\u0012\u0004\u0012\u00028\u00000\u0006\"\u0004\b\u0000\u0010\u0005*\b\u0012\u0004\u0012\u00028\u00000\u0006H\u0002¢\u0006\u0004\b\u0007\u0010\b\u001a1\u0010\u000f\u001a\u00020\u000e2\u0018\u0010\u000b\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u00000\t0\u00062\u0006\u0010\r\u001a\u00020\fH\u0001¢\u0006\u0004\b\u000f\u0010\u0010\u001a\"\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0014\u001a\u00020\u0013H\u0000ø\u0001\u0000¢\u0006\u0004\b\u0016\u0010\u0017\u001a*\u0010\u001a\u001a\u00020\u00152\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0019\u001a\u00020\u0018H\u0002ø\u0001\u0000¢\u0006\u0004\b\u001a\u0010\u001b\u001a\u0013\u0010\u001c\u001a\u00020\u000e*\u00020\fH\u0000¢\u0006\u0004\b\u001c\u0010\u001d\u001a\u001e\u0010 \u001a\u00020\u001f*\u00020\u000e2\u0006\u0010\u001e\u001a\u00020\u0015H\u0000ø\u0001\u0000¢\u0006\u0004\b \u0010!\"\u0014\u0010$\u001a\u00020\u000e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\"\u0010#\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001¨\u0006%"}, m122960d2 = {"Landroidx/compose/foundation/text/selection/q;", "lhs", "rhs", "h", "(Landroidx/compose/foundation/text/selection/q;Landroidx/compose/foundation/text/selection/q;)Landroidx/compose/foundation/text/selection/q;", "T", "", "e", "(Ljava/util/List;)Ljava/util/List;", "Lkotlin/Pair;", "Landroidx/compose/foundation/text/selection/o;", "selectableSubSelectionPairs", "Landroidx/compose/ui/layout/w;", "containerCoordinates", "Ld1/i;", "g", "(Ljava/util/List;Landroidx/compose/ui/layout/w;)Ld1/i;", "Landroidx/compose/foundation/text/selection/h0;", "manager", "Ll2/r;", "magnifierSize", "Ld1/g;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Landroidx/compose/foundation/text/selection/h0;J)J", "Landroidx/compose/foundation/text/selection/q$a;", "anchor", PhoneLaunchActivity.TAG, "(Landroidx/compose/foundation/text/selection/h0;JLandroidx/compose/foundation/text/selection/q$a;)J", "i", "(Landroidx/compose/ui/layout/w;)Ld1/i;", "offset", "", "d", "(Ld1/i;J)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ld1/i;", "invertedInfiniteRect", "foundation_release"}, m122961k = 2, m122962mv = {1, 8, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: androidx.compose.foundation.text.selection.i0 */
/* loaded from: classes.dex */
public final class C2609i0 {

    /* renamed from: a */
    @NotNull
    public static final C21063i f13437a = new C21063i(Float.POSITIVE_INFINITY, Float.POSITIVE_INFINITY, Float.NEGATIVE_INFINITY, Float.NEGATIVE_INFINITY);

    /* compiled from: SelectionManager.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 8, 0}, m122964xi = 48)
    /* renamed from: androidx.compose.foundation.text.selection.i0$a */
    public /* synthetic */ class a {

        /* renamed from: a */
        public static final /* synthetic */ int[] f13438a;

        static {
            int[] iArr = new int[EnumC2569k.values().length];
            try {
                iArr[EnumC2569k.SelectionStart.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[EnumC2569k.SelectionEnd.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[EnumC2569k.Cursor.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            f13438a = iArr;
        }
    }

    /* renamed from: c */
    public static final long m10129c(@NotNull C2607h0 c2607h0, long j14) {
        Selection selectionM10061D = c2607h0.m10061D();
        if (selectionM10061D == null) {
            return C21061g.INSTANCE.m61907b();
        }
        EnumC2569k enumC2569kM10107w = c2607h0.m10107w();
        int i14 = enumC2569kM10107w == null ? -1 : a.f13438a[enumC2569kM10107w.ordinal()];
        if (i14 == -1) {
            return C21061g.INSTANCE.m61907b();
        }
        if (i14 == 1) {
            return m10132f(c2607h0, j14, selectionM10061D.getStart());
        }
        if (i14 == 2) {
            return m10132f(c2607h0, j14, selectionM10061D.getEnd());
        }
        if (i14 != 3) {
            throw new NoWhenBranchMatchedException();
        }
        throw new IllegalStateException("SelectionContainer does not support cursor");
    }

    /* renamed from: d */
    public static final boolean m10130d(@NotNull C21063i c21063i, long j14) {
        float fM61930o = c21063i.m61930o();
        float fM61931p = c21063i.m61931p();
        float fM61896m = C21061g.m61896m(j14);
        if (fM61930o > fM61896m || fM61896m > fM61931p) {
            return false;
        }
        float fM61933r = c21063i.m61933r();
        float fM61924i = c21063i.m61924i();
        float fM61897n = C21061g.m61897n(j14);
        return fM61933r <= fM61897n && fM61897n <= fM61924i;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: e */
    public static final <T> List<T> m10131e(List<? extends T> list) {
        int size = list.size();
        return (size == 0 || size == 1) ? list : C41063f.m123530q(CollectionsKt.m123361v0(list), CollectionsKt.m123304G0(list));
    }

    /* renamed from: f */
    public static final long m10132f(C2607h0 c2607h0, long j14, Selection.AnchorInfo anchorInfo) {
        float fM123978p;
        InterfaceC2620o interfaceC2620oM10101q = c2607h0.m10101q(anchorInfo);
        if (interfaceC2620oM10101q == null) {
            return C21061g.INSTANCE.m61907b();
        }
        InterfaceC3348w interfaceC3348wM10102r = c2607h0.m10102r();
        if (interfaceC3348wM10102r == null) {
            return C21061g.INSTANCE.m61907b();
        }
        InterfaceC3348w interfaceC3348wMo10177r = interfaceC2620oM10101q.mo10177r();
        if (interfaceC3348wMo10177r == null) {
            return C21061g.INSTANCE.m61907b();
        }
        int offset = anchorInfo.getOffset();
        if (offset > interfaceC2620oM10101q.mo10171g()) {
            return C21061g.INSTANCE.m61907b();
        }
        C21061g c21061gM10104t = c2607h0.m10104t();
        Intrinsics.m123812g(c21061gM10104t);
        float fM61896m = C21061g.m61896m(interfaceC3348wMo10177r.mo14058s0(interfaceC3348wM10102r, c21061gM10104t.getPackedValue()));
        long jMo10176l = interfaceC2620oM10101q.mo10176l(offset);
        if (C81433t0.m257761h(jMo10176l)) {
            fM123978p = interfaceC2620oM10101q.mo10166a(offset);
        } else {
            float fMo10166a = interfaceC2620oM10101q.mo10166a(C81433t0.m257767n(jMo10176l));
            float fMo10168c = interfaceC2620oM10101q.mo10168c(C81433t0.m257762i(jMo10176l) - 1);
            fM123978p = C41123b.m123978p(fM61896m, Math.min(fMo10166a, fMo10168c), Math.max(fMo10166a, fMo10168c));
        }
        if (fM123978p == -1.0f) {
            return C21061g.INSTANCE.m61907b();
        }
        if (!C42769r.m134844e(j14, C42769r.INSTANCE.m134850a()) && Math.abs(fM61896m - fM123978p) > C42769r.m134846g(j14) / 2) {
            return C21061g.INSTANCE.m61907b();
        }
        float fMo10172h = interfaceC2620oM10101q.mo10172h(offset);
        return fMo10172h == -1.0f ? C21061g.INSTANCE.m61907b() : interfaceC3348wM10102r.mo14058s0(interfaceC3348wMo10177r, C21062h.m61909a(fM123978p, fMo10172h));
    }

    @NotNull
    /* renamed from: g */
    public static final C21063i m10133g(@NotNull List<? extends Pair<? extends InterfaceC2620o, Selection>> list, @NotNull InterfaceC3348w interfaceC3348w) {
        int i14;
        InterfaceC3348w interfaceC3348wMo10177r;
        int[] iArr;
        if (list.isEmpty()) {
            return f13437a;
        }
        C21063i c21063i = f13437a;
        float left = c21063i.getLeft();
        float top = c21063i.getTop();
        float right = c21063i.getRight();
        float bottom = c21063i.getBottom();
        int size = list.size();
        char c14 = 0;
        int i15 = 0;
        while (i15 < size) {
            Pair<? extends InterfaceC2620o, Selection> pair = list.get(i15);
            InterfaceC2620o interfaceC2620oM122967a = pair.m122967a();
            Selection selectionM122968b = pair.m122968b();
            int offset = selectionM122968b.getStart().getOffset();
            int offset2 = selectionM122968b.getEnd().getOffset();
            if (offset == offset2 || (interfaceC3348wMo10177r = interfaceC2620oM122967a.mo10177r()) == null) {
                i14 = size;
            } else {
                int iMin = Math.min(offset, offset2);
                int iMax = Math.max(offset, offset2) - 1;
                if (iMin == iMax) {
                    iArr = new int[1];
                    iArr[c14] = iMin;
                } else {
                    int[] iArr2 = new int[2];
                    iArr2[c14] = iMin;
                    iArr2[1] = iMax;
                    iArr = iArr2;
                }
                C21063i c21063i2 = f13437a;
                float left2 = c21063i2.getLeft();
                float top2 = c21063i2.getTop();
                float right2 = c21063i2.getRight();
                float bottom2 = c21063i2.getBottom();
                int length = iArr.length;
                i14 = size;
                int i16 = 0;
                while (i16 < length) {
                    int i17 = i16;
                    C21063i c21063iMo10169e = interfaceC2620oM122967a.mo10169e(iArr[i17]);
                    left2 = Math.min(left2, c21063iMo10169e.m61930o());
                    top2 = Math.min(top2, c21063iMo10169e.m61933r());
                    right2 = Math.max(right2, c21063iMo10169e.m61931p());
                    bottom2 = Math.max(bottom2, c21063iMo10169e.m61924i());
                    i16 = i17 + 1;
                }
                long jM61909a = C21062h.m61909a(left2, top2);
                long jM61909a2 = C21062h.m61909a(right2, bottom2);
                long jMo14058s0 = interfaceC3348w.mo14058s0(interfaceC3348wMo10177r, jM61909a);
                long jMo14058s02 = interfaceC3348w.mo14058s0(interfaceC3348wMo10177r, jM61909a2);
                left = Math.min(left, C21061g.m61896m(jMo14058s0));
                top = Math.min(top, C21061g.m61897n(jMo14058s0));
                right = Math.max(right, C21061g.m61896m(jMo14058s02));
                bottom = Math.max(bottom, C21061g.m61897n(jMo14058s02));
            }
            i15++;
            size = i14;
            c14 = 0;
        }
        return new C21063i(left, top, right, bottom);
    }

    /* renamed from: h */
    public static final Selection m10134h(Selection selection, Selection selection2) {
        Selection selectionM10232f;
        return (selection == null || (selectionM10232f = selection.m10232f(selection2)) == null) ? selection2 : selectionM10232f;
    }

    @NotNull
    /* renamed from: i */
    public static final C21063i m10135i(@NotNull InterfaceC3348w interfaceC3348w) {
        C21063i c21063iM14158c = C3350x.m14158c(interfaceC3348w);
        return C21064j.m61943a(interfaceC3348w.mo14046A0(c21063iM14158c.m61935t()), interfaceC3348w.mo14046A0(c21063iM14158c.m61927l()));
    }
}
