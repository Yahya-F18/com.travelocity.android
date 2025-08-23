package sr1;

import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import ke.Mark;
import kotlin.Metadata;
import kotlin.jvm.functions.Function3;
import org.jetbrains.annotations.NotNull;
import p415lq.UIGraphicFragment;
import qr1.C62963h;
import rr1.AbstractC65899b;
import rr1.MarkVO;
import sr1.InterfaceC69616a;

/* compiled from: MarkResolver.kt */
@Metadata(m122959d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003R9\u0010\r\u001a!\u0012\u0015\u0012\u0013\u0018\u00010\u0005¢\u0006\f\b\u0006\u0012\b\b\u0007\u0012\u0004\b\b(\b\u0012\u0006\u0012\u0004\u0018\u00010\t0\u00048\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\n\u0010\u000b\u001a\u0004\b\n\u0010\f¨\u0006\u000e"}, m122960d2 = {"Lsr1/e;", "Lsr1/a$a;", "<init>", "()V", "Lkotlin/Function1;", "Llq/fi;", "Lkotlin/ParameterName;", "name", "graphic", "Lrr1/b;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Lkotlin/jvm/functions/Function3;", "()Lkotlin/jvm/functions/Function3;", "graphicToVoBlock", "common_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: sr1.e */
/* loaded from: classes18.dex */
public final class C69620e extends InterfaceC69616a.a {

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public final Function3<UIGraphicFragment, InterfaceC3048a, Integer, AbstractC65899b> graphicToVoBlock = a.f279045d;

    /* compiled from: MarkResolver.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: sr1.e$a */
    public static final class a implements Function3<UIGraphicFragment, InterfaceC3048a, Integer, MarkVO> {

        /* renamed from: d */
        public static final a f279045d = new a();

        /* renamed from: a */
        public final MarkVO m217420a(UIGraphicFragment uIGraphicFragment, InterfaceC3048a interfaceC3048a, int i14) {
            UIGraphicFragment.OnMark onMark;
            interfaceC3048a.mo12271u(-1142818388);
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1142818388, i14, -1, "com.eg.shareduicomponents.common.vo.graphic.resolvers.MarkResolver.graphicToVoBlock.<anonymous> (MarkResolver.kt:11)");
            }
            Mark mark = (uIGraphicFragment == null || (onMark = uIGraphicFragment.getOnMark()) == null) ? null : onMark.getMark();
            String token = mark != null ? mark.getToken() : null;
            interfaceC3048a.mo12271u(1237319424);
            Integer numM195972m = token == null ? null : C62963h.m195972m(token, null, interfaceC3048a, 0, 1);
            interfaceC3048a.mo12262r();
            MarkVO markVO = numM195972m != null ? new MarkVO(numM195972m.intValue(), mark.getDescription(), null, null, 12, null) : null;
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
            interfaceC3048a.mo12262r();
            return markVO;
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ MarkVO invoke(UIGraphicFragment uIGraphicFragment, InterfaceC3048a interfaceC3048a, Integer num) {
            return m217420a(uIGraphicFragment, interfaceC3048a, num.intValue());
        }
    }

    @Override // sr1.InterfaceC69616a.a
    @NotNull
    /* renamed from: c */
    public Function3<UIGraphicFragment, InterfaceC3048a, Integer, AbstractC65899b> mo217412c() {
        return this.graphicToVoBlock;
    }
}
