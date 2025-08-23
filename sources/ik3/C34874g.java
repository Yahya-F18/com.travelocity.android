package ik3;

import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import p723x0.C81225c;
import p723x0.InterfaceC81233k;

/* compiled from: PagerState.kt */
@Metadata(m122959d1 = {"\u0000\u000e\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u0019\u0010\u0003\u001a\u00020\u00022\b\b\u0003\u0010\u0001\u001a\u00020\u0000H\u0007¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, m122960d2 = {"", "initialPage", "Lik3/f;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(ILandroidx/compose/runtime/a;II)Lik3/f;", "pager_release"}, m122961k = 2, m122962mv = {1, 9, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: ik3.g */
/* loaded from: classes10.dex */
public final class C34874g {

    /* compiled from: PagerState.kt */
    @Metadata(m122959d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m122960d2 = {"Lik3/f;", "g", "()Lik3/f;"}, m122961k = 3, m122962mv = {1, 9, 0})
    /* renamed from: ik3.g$a */
    public static final class a extends Lambda implements Function0<PagerState> {

        /* renamed from: d */
        public final /* synthetic */ int f132890d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(int i14) {
            super(0);
            this.f132890d = i14;
        }

        @Override // kotlin.jvm.functions.Function0
        @NotNull
        /* renamed from: g, reason: merged with bridge method [inline-methods] */
        public final PagerState invoke() {
            return new PagerState(this.f132890d);
        }
    }

    @Deprecated
    @NotNull
    /* renamed from: a */
    public static final PagerState m104334a(int i14, InterfaceC3048a interfaceC3048a, int i15, int i16) {
        interfaceC3048a.mo12197N(1352421093);
        if ((i16 & 1) != 0) {
            i14 = 0;
        }
        if (C3049b.m12463J()) {
            C3049b.m12472S(1352421093, i15, -1, "com.google.accompanist.pager.rememberPagerState (PagerState.kt:68)");
        }
        Object[] objArr = new Object[0];
        InterfaceC81233k<PagerState, ?> interfaceC81233kM104330a = PagerState.INSTANCE.m104330a();
        Integer numValueOf = Integer.valueOf(i14);
        interfaceC3048a.mo12197N(1157296644);
        boolean zMo12268t = interfaceC3048a.mo12268t(numValueOf);
        Object objMo12199O = interfaceC3048a.mo12199O();
        if (zMo12268t || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
            objMo12199O = new a(i14);
            interfaceC3048a.mo12187I(objMo12199O);
        }
        interfaceC3048a.mo12221Z();
        PagerState pagerState = (PagerState) C81225c.m256795d(objArr, interfaceC81233kM104330a, null, (Function0) objMo12199O, interfaceC3048a, 72, 4);
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12221Z();
        return pagerState;
    }
}
