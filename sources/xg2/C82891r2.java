package xg2;

import android.content.Context;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.platform.AndroidCompositionLocals_androidKt;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.bex.graphqlmodels.egds.fragment.Icon;
import com.expedia.bookings.growth.providers.GrowthMobileProviderImpl;
import com.expediagroup.egds.tokens.C18518c;
import com.expediagroup.p150ui.platform.mojo.protocol.model.IconElement;
import ge.EgdsStandardMessagingCard;
import iz2.InterfaceC35840b;
import java.util.List;
import ke.Illustration;
import kotlin.C53512x1;
import kotlin.InterfaceC53450i2;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.C41405k;
import org.jetbrains.annotations.NotNull;
import qr1.C62959d;
import qr1.C62963h;
import qr1.C62965j;
import qr1.C62969n;
import qr1.C62970o;
import sb3.EnumC68177b;
import sb3.EnumC68178c;
import tb2.C72080x;
import tb2.LodgingMessagingResultData;
import tb2.MessagingAction;
import tb2.MessagingResultTitle;
import wt2.C80866a;

/* compiled from: PropertyContentMessagingCard.kt */
@Metadata(m122959d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a!\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0001\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u0002H\u0001¢\u0006\u0004\b\u0005\u0010\u0006\u001a;\u0010\u0011\u001a\u00020\u00102\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\t\u001a\u00020\u00072\u0006\u0010\u000b\u001a\u00020\n2\b\u0010\r\u001a\u0004\u0018\u00010\f2\b\u0010\u000f\u001a\u0004\u0018\u00010\u000eH\u0001¢\u0006\u0004\b\u0011\u0010\u0012\u001a\u0019\u0010\u0015\u001a\u00020\u00142\b\u0010\u0013\u001a\u0004\u0018\u00010\u0007H\u0002¢\u0006\u0004\b\u0015\u0010\u0016¨\u0006\u0017"}, m122960d2 = {"Lge/b8;", "data", "Landroidx/compose/ui/Modifier;", "modifier", "", "d", "(Lge/b8;Landroidx/compose/ui/Modifier;Landroidx/compose/runtime/a;II)V", "", "title", GrowthMobileProviderImpl.MESSAGE, "Lge/b8$i;", "link", "Lqr1/d;", IconElement.JSON_PROPERTY_ICON, "Lqr1/j;", "illustration", "Ltb2/e;", "i", "(Ljava/lang/String;Ljava/lang/String;Lge/b8$i;Lqr1/d;Lqr1/j;)Ltb2/e;", "background", "Lsb3/b;", "h", "(Ljava/lang/String;)Lsb3/b;", "lodging_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: xg2.r2 */
/* loaded from: classes19.dex */
public final class C82891r2 {
    /* renamed from: d */
    public static final void m261738d(@NotNull final EgdsStandardMessagingCard data, final Modifier modifier, InterfaceC3048a interfaceC3048a, final int i14, final int i15) {
        int i16;
        EgdsStandardMessagingCard.OnIllustration onIllustration;
        Illustration illustration;
        EgdsStandardMessagingCard.OnIcon onIcon;
        Icon icon;
        Intrinsics.checkNotNullParameter(data, "data");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(82736542);
        if ((i15 & 1) != 0) {
            i16 = i14 | 6;
        } else if ((i14 & 6) == 0) {
            i16 = (interfaceC3048aMo12172C.mo12203Q(data) ? 4 : 2) | i14;
        } else {
            i16 = i14;
        }
        int i17 = i15 & 2;
        if (i17 != 0) {
            i16 |= 48;
        } else if ((i14 & 48) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12268t(modifier) ? 32 : 16;
        }
        if ((i16 & 19) == 18 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (i17 != 0) {
                modifier = Modifier.INSTANCE;
            }
            final Modifier modifier2 = modifier;
            if (C3049b.m12463J()) {
                C3049b.m12472S(82736542, i16, -1, "com.eg.shareduicomponents.lodging.propertydetails.propertycontent.PropertyContentMessagingCard (PropertyContentMessagingCard.kt:27)");
            }
            String heading = data.getHeading();
            if (heading == null || heading.length() <= 0) {
                heading = null;
            }
            String message = data.getMessage();
            if (message.length() <= 0) {
                message = null;
            }
            EgdsStandardMessagingCard.Graphic graphic = data.getGraphic();
            C62959d c62959dM195969j = (graphic == null || (onIcon = graphic.getOnIcon()) == null || (icon = onIcon.getIcon()) == null) ? null : C62963h.m195969j(icon, null, null, 3, null);
            EgdsStandardMessagingCard.Graphic graphic2 = data.getGraphic();
            C62965j c62965jM195986h = (graphic2 == null || (onIllustration = graphic2.getOnIllustration()) == null || (illustration = onIllustration.getIllustration()) == null) ? null : C62969n.m195986h(illustration);
            List<EgdsStandardMessagingCard.Link> listM87340g = data.m87340g();
            EgdsStandardMessagingCard.Link link = listM87340g != null ? (EgdsStandardMessagingCard.Link) CollectionsKt.firstOrNull(listM87340g) : null;
            if (heading == null || message == null || link == null || (c62959dM195969j == null && c62965jM195986h == null)) {
                if (C3049b.m12463J()) {
                    C3049b.m12471R();
                }
                InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
                if (interfaceC53450i2Mo12181F != null) {
                    interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: xg2.o2
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            return C82891r2.m261739e(data, modifier2, i14, i15, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                        }
                    });
                    return;
                }
                return;
            }
            EnumC68177b enumC68177bM261742h = m261742h(data.getBackground());
            final Context context = (Context) interfaceC3048aMo12172C.mo12231e(AndroidCompositionLocals_androidKt.m14820g());
            LodgingMessagingResultData lodgingMessagingResultDataM261743i = m261743i(heading, message, link, c62959dM195969j, c62965jM195986h);
            EnumC68178c enumC68178c = EnumC68178c.f272727d;
            float fM48120B5 = C18518c.f60317a.m48120B5(interfaceC3048aMo12172C, C18518c.f60318b);
            interfaceC3048aMo12172C.mo12271u(1227050774);
            boolean zMo12203Q = interfaceC3048aMo12172C.mo12203Q(context);
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            if (zMo12203Q || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new Function1() { // from class: xg2.p2
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return C82891r2.m261740f(context, (InterfaceC35840b) obj);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            interfaceC3048aMo12172C.mo12262r();
            C72080x.m224892B(modifier2, lodgingMessagingResultDataM261743i, enumC68178c, fM48120B5, enumC68177bM261742h, (Function1) objMo12199O, interfaceC3048aMo12172C, ((i16 >> 3) & 14) | 384 | (((C62970o.f251191d | C62959d.f251130g) | C62965j.f251167c) << 3), 0);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
            modifier = modifier2;
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F2 = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F2 != null) {
            interfaceC53450i2Mo12181F2.mo12535a(new Function2() { // from class: xg2.q2
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C82891r2.m261741g(data, modifier, i14, i15, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: e */
    public static final Unit m261739e(EgdsStandardMessagingCard egdsStandardMessagingCard, Modifier modifier, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m261738d(egdsStandardMessagingCard, modifier, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* renamed from: f */
    public static final Unit m261740f(Context context, InterfaceC35840b it) {
        Intrinsics.checkNotNullParameter(it, "it");
        C80866a.m255859d(C80866a.f334067a, context, it.getResource().getValue(), true, false, false, false, 32, null);
        return Unit.f159932a;
    }

    /* renamed from: g */
    public static final Unit m261741g(EgdsStandardMessagingCard egdsStandardMessagingCard, Modifier modifier, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m261738d(egdsStandardMessagingCard, modifier, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* renamed from: h */
    public static final EnumC68177b m261742h(String str) {
        EnumC68177b enumC68177b;
        EnumC68177b[] enumC68177bArrValues = EnumC68177b.values();
        int length = enumC68177bArrValues.length;
        int i14 = 0;
        while (true) {
            if (i14 >= length) {
                enumC68177b = null;
                break;
            }
            enumC68177b = enumC68177bArrValues[i14];
            if (C41405k.m130398A(enumC68177b.name(), str, true)) {
                break;
            }
            i14++;
        }
        return enumC68177b == null ? EnumC68177b.f272713e : enumC68177b;
    }

    @NotNull
    /* renamed from: i */
    public static final LodgingMessagingResultData m261743i(@NotNull String title, @NotNull String message, @NotNull EgdsStandardMessagingCard.Link link, C62959d c62959d, C62965j c62965j) {
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(message, "message");
        Intrinsics.checkNotNullParameter(link, "link");
        return new LodgingMessagingResultData(new MessagingResultTitle(title, null, c62959d, c62965j), new MessagingResultTitle(message, null, null, null, 8, null), new MessagingAction(link.getAction().getResource().getValue(), link.getText(), null, null), null, null, null, null, 64, null);
    }
}
