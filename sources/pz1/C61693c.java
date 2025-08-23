package pz1;

import android.content.res.Resources;
import androidx.compose.p019ui.Modifier;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import bo.DirectFeedbackTextListFragment;
import com.bex.graphqlmodels.egds.fragment.Icon;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.egds.components.core.composables.C18412c0;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import ke.UiLinkAction;
import kotlin.C53512x1;
import kotlin.InterfaceC53450i2;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.C41064g;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import md0.EnumC49110lu;
import org.jetbrains.annotations.NotNull;
import p658v0.C76975c;
import qq1.C62927i0;
import qr1.C62963h;
import uc3.AbstractC75457i;
import uc3.AbstractC75458j;
import uc3.EGDSListIconItem;
import uc3.EGDSListItemView;

/* compiled from: DirectFeedbackTextList.kt */
@Metadata(m122959d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a7\u0010\b\u001a\u00020\u00042\b\b\u0002\u0010\u0001\u001a\u00020\u00002\u0014\u0010\u0005\u001a\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u00022\u0006\u0010\u0007\u001a\u00020\u0006H\u0001¢\u0006\u0004\b\b\u0010\t¨\u0006\n"}, m122960d2 = {"Landroidx/compose/ui/Modifier;", "modifier", "Lkotlin/Function1;", "Lke/s3;", "", "onLinkClicked", "Lbo/q;", "data", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Landroidx/compose/ui/Modifier;Lkotlin/jvm/functions/Function1;Lbo/q;Landroidx/compose/runtime/a;II)V", "direct-feedback_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: pz1.c */
/* loaded from: classes18.dex */
public final class C61693c {

    /* compiled from: DirectFeedbackTextList.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: pz1.c$a */
    public static final class a implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ DirectFeedbackTextListFragment.ListItem f245388d;

        /* renamed from: e */
        public final /* synthetic */ Function1<UiLinkAction, Unit> f245389e;

        /* JADX WARN: Multi-variable type inference failed */
        public a(DirectFeedbackTextListFragment.ListItem listItem, Function1<? super UiLinkAction, Unit> function1) {
            this.f245388d = listItem;
            this.f245389e = function1;
        }

        /* renamed from: a */
        public final void m192466a(InterfaceC3048a interfaceC3048a, int i14) {
            if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(-127630994, i14, -1, "com.eg.shareduicomponents.directfeedback.composable.prompt.elements.DirectFeedbackTextList.<anonymous>.<anonymous> (DirectFeedbackTextList.kt:40)");
            }
            C62927i0.m195871c(null, this.f245388d.getText().getEgdsTextWrapper(), null, null, this.f245389e, 0, 0, null, null, interfaceC3048a, 0, 493);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            m192466a(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* compiled from: DirectFeedbackTextList.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: pz1.c$b */
    public /* synthetic */ class b {

        /* renamed from: a */
        public static final /* synthetic */ int[] f245390a;

        static {
            int[] iArr = new int[EnumC49110lu.values().length];
            try {
                iArr[EnumC49110lu.f195243g.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[EnumC49110lu.f195245i.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[EnumC49110lu.f195244h.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[EnumC49110lu.f195246j.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            f245390a = iArr;
        }
    }

    /* renamed from: c */
    public static final void m192463c(Modifier modifier, final Function1<? super UiLinkAction, Unit> function1, @NotNull final DirectFeedbackTextListFragment data, InterfaceC3048a interfaceC3048a, final int i14, final int i15) throws Resources.NotFoundException {
        Modifier modifier2;
        int i16;
        InterfaceC3048a interfaceC3048a2;
        final Modifier modifier3;
        Icon icon;
        Intrinsics.checkNotNullParameter(data, "data");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(343555343);
        int i17 = i15 & 1;
        if (i17 != 0) {
            i16 = i14 | 6;
            modifier2 = modifier;
        } else if ((i14 & 6) == 0) {
            modifier2 = modifier;
            i16 = (interfaceC3048aMo12172C.mo12268t(modifier2) ? 4 : 2) | i14;
        } else {
            modifier2 = modifier;
            i16 = i14;
        }
        if ((i15 & 2) != 0) {
            i16 |= 48;
        } else if ((i14 & 48) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12203Q(function1) ? 32 : 16;
        }
        if ((i15 & 4) != 0) {
            i16 |= 384;
        } else if ((i14 & 384) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12203Q(data) ? 256 : 128;
        }
        if ((i16 & 147) == 146 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            interfaceC3048a2 = interfaceC3048aMo12172C;
            modifier3 = modifier2;
        } else {
            Modifier modifier4 = i17 != 0 ? Modifier.INSTANCE : modifier2;
            if (C3049b.m12463J()) {
                C3049b.m12472S(343555343, i16, -1, "com.eg.shareduicomponents.directfeedback.composable.prompt.elements.DirectFeedbackTextList (DirectFeedbackTextList.kt:23)");
            }
            if (data.m29269b().isEmpty()) {
                if (C3049b.m12463J()) {
                    C3049b.m12471R();
                }
                InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
                if (interfaceC53450i2Mo12181F != null) {
                    final Modifier modifier5 = modifier4;
                    interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: pz1.a
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            return C61693c.m192464d(modifier5, function1, data, i14, i15, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                        }
                    });
                    return;
                }
                return;
            }
            Modifier modifier6 = modifier4;
            interfaceC3048aMo12172C.mo12271u(-710569443);
            List<DirectFeedbackTextListFragment.ListItem> listM29269b = data.m29269b();
            ArrayList arrayList = new ArrayList(C41064g.m123540y(listM29269b, 10));
            Iterator<T> it = listM29269b.iterator();
            while (it.hasNext()) {
                arrayList.add(new EGDSListItemView(true, C76975c.m241308e(-127630994, true, new a((DirectFeedbackTextListFragment.ListItem) it.next(), function1), interfaceC3048aMo12172C, 54)));
            }
            interfaceC3048aMo12172C.mo12262r();
            interfaceC3048aMo12172C.mo12271u(-710544181);
            List<DirectFeedbackTextListFragment.ListItem> listM29269b2 = data.m29269b();
            ArrayList arrayList2 = new ArrayList();
            Iterator<T> it4 = listM29269b2.iterator();
            while (true) {
                if (!it4.hasNext()) {
                    break;
                }
                DirectFeedbackTextListFragment.ListItem listItem = (DirectFeedbackTextListFragment.ListItem) it4.next();
                DirectFeedbackTextListFragment.Icon icon2 = listItem.getIcon();
                String token = (icon2 == null || (icon = icon2.getIcon()) == null) ? null : icon.getToken();
                interfaceC3048aMo12172C.mo12271u(-710537707);
                Integer numM195972m = token == null ? null : C62963h.m195972m(token, null, interfaceC3048aMo12172C, 0, 1);
                interfaceC3048aMo12172C.mo12262r();
                EGDSListIconItem eGDSListIconItem = numM195972m != null ? new EGDSListIconItem(numM195972m.intValue(), listItem.getText().getEgdsText().getText(), null, 4, null) : null;
                if (eGDSListIconItem != null) {
                    arrayList2.add(eGDSListIconItem);
                }
            }
            interfaceC3048aMo12172C.mo12262r();
            int i18 = b.f245390a[data.getBullet().ordinal()];
            if (i18 == 1) {
                interfaceC3048aMo12172C.mo12271u(-551589674);
                interfaceC3048a2 = interfaceC3048aMo12172C;
                C18412c0.m45799e(new AbstractC75457i.List2(false, 1, null), new AbstractC75458j.a(arrayList), modifier6, interfaceC3048a2, (i16 << 6) & 896, 0);
                interfaceC3048a2.mo12262r();
            } else if (i18 == 2) {
                interfaceC3048a2 = interfaceC3048aMo12172C;
                interfaceC3048a2.mo12271u(-551356554);
                C18412c0.m45799e(new AbstractC75457i.List2(false, 1, null), new AbstractC75458j.b(arrayList2), modifier6, interfaceC3048a2, (i16 << 6) & 896, 0);
                interfaceC3048a2.mo12262r();
            } else if (i18 == 3) {
                interfaceC3048a2 = interfaceC3048aMo12172C;
                interfaceC3048a2.mo12271u(-551122442);
                C18412c0.m45799e(new AbstractC75457i.List2(false, 1, null), new AbstractC75458j.b(arrayList2), modifier6, interfaceC3048a2, (i16 << 6) & 896, 0);
                interfaceC3048a2.mo12262r();
            } else if (i18 != 4) {
                interfaceC3048aMo12172C.mo12271u(-550679979);
                interfaceC3048a2 = interfaceC3048aMo12172C;
                C18412c0.m45799e(new AbstractC75457i.List2(false, 1, null), new AbstractC75458j.d(arrayList), modifier6, interfaceC3048a2, (i16 << 6) & 896, 0);
                interfaceC3048a2.mo12262r();
            } else {
                interfaceC3048aMo12172C.mo12271u(-550893259);
                interfaceC3048a2 = interfaceC3048aMo12172C;
                C18412c0.m45799e(new AbstractC75457i.List2(false, 1, null), new AbstractC75458j.d(arrayList), modifier6, interfaceC3048a2, (i16 << 6) & 896, 0);
                interfaceC3048a2.mo12262r();
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
            modifier3 = modifier6;
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F2 = interfaceC3048a2.mo12181F();
        if (interfaceC53450i2Mo12181F2 != null) {
            interfaceC53450i2Mo12181F2.mo12535a(new Function2() { // from class: pz1.b
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C61693c.m192465e(modifier3, function1, data, i14, i15, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: d */
    public static final Unit m192464d(Modifier modifier, Function1 function1, DirectFeedbackTextListFragment directFeedbackTextListFragment, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) throws Resources.NotFoundException {
        m192463c(modifier, function1, directFeedbackTextListFragment, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* renamed from: e */
    public static final Unit m192465e(Modifier modifier, Function1 function1, DirectFeedbackTextListFragment directFeedbackTextListFragment, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) throws Resources.NotFoundException {
        m192463c(modifier, function1, directFeedbackTextListFragment, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }
}
