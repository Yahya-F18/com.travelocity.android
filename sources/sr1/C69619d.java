package sr1;

import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.functions.Function3;
import org.jetbrains.annotations.NotNull;
import p415lq.UIGraphicFragment;
import qr1.C62963h;
import rr1.AbstractC65899b;
import rr1.IllustrationVO;
import sr1.InterfaceC69616a;

/* compiled from: IllustrationResolver.kt */
@Metadata(m122959d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0007\u0018\u0000 \u000e2\u00020\u0001:\u0001\u000fB\u0007¢\u0006\u0004\b\u0002\u0010\u0003R9\u0010\r\u001a!\u0012\u0015\u0012\u0013\u0018\u00010\u0005¢\u0006\f\b\u0006\u0012\b\b\u0007\u0012\u0004\b\b(\b\u0012\u0006\u0012\u0004\u0018\u00010\t0\u00048\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\n\u0010\u000b\u001a\u0004\b\n\u0010\f¨\u0006\u0010"}, m122960d2 = {"Lsr1/d;", "Lsr1/a$a;", "<init>", "()V", "Lkotlin/Function1;", "Llq/fi;", "Lkotlin/ParameterName;", "name", "graphic", "Lrr1/b;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Lkotlin/jvm/functions/Function3;", "()Lkotlin/jvm/functions/Function3;", "graphicToVoBlock", "d", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "common_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: sr1.d */
/* loaded from: classes18.dex */
public final class C69619d extends InterfaceC69616a.a {

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public final Function3<UIGraphicFragment, InterfaceC3048a, Integer, AbstractC65899b> graphicToVoBlock = b.f279043d;

    /* compiled from: IllustrationResolver.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: sr1.d$b */
    public static final class b implements Function3<UIGraphicFragment, InterfaceC3048a, Integer, IllustrationVO> {

        /* renamed from: d */
        public static final b f279043d = new b();

        /* renamed from: a */
        public final IllustrationVO m217419a(UIGraphicFragment uIGraphicFragment, InterfaceC3048a interfaceC3048a, int i14) {
            interfaceC3048a.mo12271u(364130115);
            if (C3049b.m12463J()) {
                C3049b.m12472S(364130115, i14, -1, "com.eg.shareduicomponents.common.vo.graphic.resolvers.IllustrationResolver.graphicToVoBlock.<anonymous> (IllustrationResolver.kt:10)");
            }
            IllustrationVO illustrationVO = null;
            UIGraphicFragment.OnIllustration onIllustration = uIGraphicFragment != null ? uIGraphicFragment.getOnIllustration() : null;
            if (onIllustration != null) {
                interfaceC3048a.mo12271u(-1359532737);
                if (onIllustration.getLink().length() > 0) {
                    Integer numM195972m = C62963h.m195972m(onIllustration.getId(), null, interfaceC3048a, 0, 1);
                    illustrationVO = new IllustrationVO(numM195972m != null ? numM195972m.intValue() : 0, onIllustration.getDescription(), onIllustration.getLink());
                }
                interfaceC3048a.mo12262r();
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
            interfaceC3048a.mo12262r();
            return illustrationVO;
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ IllustrationVO invoke(UIGraphicFragment uIGraphicFragment, InterfaceC3048a interfaceC3048a, Integer num) {
            return m217419a(uIGraphicFragment, interfaceC3048a, num.intValue());
        }
    }

    @Override // sr1.InterfaceC69616a.a
    @NotNull
    /* renamed from: c */
    public Function3<UIGraphicFragment, InterfaceC3048a, Integer, AbstractC65899b> mo217412c() {
        return this.graphicToVoBlock;
    }
}
