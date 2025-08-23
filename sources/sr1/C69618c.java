package sr1;

import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.bex.graphqlmodels.egds.fragment.Icon;
import com.expedia.bookings.androidcommon.mojo.adapters.extension.share.MJExtensionShareKt;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.egds.tokens.C18515R;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import p415lq.UIGraphicFragment;
import qr1.C62963h;
import rr1.AbstractC65899b;
import rr1.IconVO;
import sr1.InterfaceC69616a;

/* compiled from: IconResolver.kt */
@Metadata(m122959d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0007\u0018\u0000 \u00142\u00020\u0001:\u0001\u0015B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J'\u0010\b\u001a\u0012\u0012\u0006\u0012\u0004\u0018\u00010\u0007\u0012\u0006\u0012\u0004\u0018\u00010\u00070\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\b\u0010\tR9\u0010\u0013\u001a!\u0012\u0015\u0012\u0013\u0018\u00010\u000b¢\u0006\f\b\f\u0012\b\b\r\u0012\u0004\b\b(\u000e\u0012\u0006\u0012\u0004\u0018\u00010\u000f0\n8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0010\u0010\u0012¨\u0006\u0016"}, m122960d2 = {"Lsr1/c;", "Lsr1/a$a;", "<init>", "()V", "", MJExtensionShareKt.SHARE_TRIP_ICON_ID, "Lkotlin/Pair;", "", PhoneLaunchActivity.TAG, "(Ljava/lang/String;)Lkotlin/Pair;", "Lkotlin/Function1;", "Llq/fi;", "Lkotlin/ParameterName;", "name", "graphic", "Lrr1/b;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Lkotlin/jvm/functions/Function3;", "()Lkotlin/jvm/functions/Function3;", "graphicToVoBlock", "d", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "common_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: sr1.c */
/* loaded from: classes18.dex */
public final class C69618c extends InterfaceC69616a.a {

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public final Function3<UIGraphicFragment, InterfaceC3048a, Integer, AbstractC65899b> graphicToVoBlock = new b();

    /* compiled from: IconResolver.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: sr1.c$b */
    public static final class b implements Function3<UIGraphicFragment, InterfaceC3048a, Integer, IconVO> {
        public b() {
        }

        /* renamed from: a */
        public final IconVO m217418a(UIGraphicFragment uIGraphicFragment, InterfaceC3048a interfaceC3048a, int i14) {
            UIGraphicFragment.OnIcon onIcon;
            interfaceC3048a.mo12271u(792436008);
            if (C3049b.m12463J()) {
                C3049b.m12472S(792436008, i14, -1, "com.eg.shareduicomponents.common.vo.graphic.resolvers.IconResolver.graphicToVoBlock.<anonymous> (IconResolver.kt:17)");
            }
            IconVO iconVO = null;
            Icon icon = (uIGraphicFragment == null || (onIcon = uIGraphicFragment.getOnIcon()) == null) ? null : onIcon.getIcon();
            if (icon != null) {
                C69618c c69618c = C69618c.this;
                Integer numM195972m = C62963h.m195972m(icon.getId(), "icon__", interfaceC3048a, 48, 0);
                if (numM195972m != null) {
                    int iIntValue = numM195972m.intValue();
                    Pair pairM217417f = c69618c.m217417f(icon.getId());
                    iconVO = new IconVO(iIntValue, icon.getDescription(), (Integer) pairM217417f.m122970e(), (Integer) pairM217417f.m122971f(), null, icon.getSpotLight(), 16, null);
                }
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
            interfaceC3048a.mo12262r();
            return iconVO;
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ IconVO invoke(UIGraphicFragment uIGraphicFragment, InterfaceC3048a interfaceC3048a, Integer num) {
            return m217418a(uIGraphicFragment, interfaceC3048a, num.intValue());
        }
    }

    @Override // sr1.InterfaceC69616a.a
    @NotNull
    /* renamed from: c */
    public Function3<UIGraphicFragment, InterfaceC3048a, Integer, AbstractC65899b> mo217412c() {
        return this.graphicToVoBlock;
    }

    /* renamed from: f */
    public final Pair<Integer, Integer> m217417f(String iconId) {
        return Intrinsics.m123810e(iconId, "query_stats") ? new Pair<>(Integer.valueOf(C18515R.color.messaging_card__media__icon__background_color), Integer.valueOf(C18515R.color.icon__spotlight__icon__fill_color)) : new Pair<>(null, null);
    }
}
