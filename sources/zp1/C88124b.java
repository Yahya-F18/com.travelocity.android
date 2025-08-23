package zp1;

import androidx.compose.foundation.layout.C1998d1;
import androidx.compose.foundation.layout.C2043r1;
import androidx.compose.foundation.layout.C2049t1;
import androidx.compose.p019ui.Modifier;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.bex.graphqlmodels.egds.fragment.Icon;
import com.expediagroup.egds.components.core.composables.C18412c0;
import com.expediagroup.egds.components.core.composables.C18470y;
import com.expediagroup.egds.tokens.C18518c;
import com.p063eg.shareduicomponents.common.composable.egds.text.egdsSpannableText.AbstractC9070a;
import com.p063eg.shareduicomponents.common.composable.egds.text.egdsSpannableText.C9098x;
import ge.EgdsSpannableText;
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
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import md0.rq0;
import org.jetbrains.annotations.NotNull;
import p396l2.C42759h;
import p658v0.C76975c;
import p813zj.DialogSpannableList;
import p813zj.DialogSpannableListItem;
import pc3.EnumC59867a;
import qr1.C62963h;
import uc3.AbstractC75457i;
import uc3.AbstractC75458j;
import uc3.EGDSListAttributes;
import uc3.EGDSListItemComposable;
import zp1.C88124b;

/* compiled from: DialogSpannableList.kt */
@Metadata(m122959d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a?\u0010\n\u001a\u00020\b2\b\b\u0002\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\u0012\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b0\u0006H\u0001¢\u0006\u0004\b\n\u0010\u000b\u001aC\u0010\u0012\u001a\u00020\u00112\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\r0\f2\u0006\u0010\u0010\u001a\u00020\u000f2\u0012\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b0\u00062\b\b\u0002\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0012\u0010\u0013\u001a1\u0010\u0016\u001a\u00020\u0015*\u00020\u00142\u0012\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b0\u00062\b\b\u0002\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0016\u0010\u0017¨\u0006\u0018"}, m122960d2 = {"Landroidx/compose/ui/Modifier;", "modifier", "Lzj/p;", "data", "", "hasIndentationSpacing", "Lkotlin/Function1;", "Lke/s3;", "", "onLinkClick", "b", "(Landroidx/compose/ui/Modifier;Lzj/p;ZLkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;II)V", "", "Lzj/p$a;", "list", "Lmd0/rq0;", "listType", "Luc3/j;", "e", "(Ljava/util/List;Lmd0/rq0;Lkotlin/jvm/functions/Function1;Z)Luc3/j;", "Lzj/s;", "Luc3/e;", "d", "(Lzj/s;Lkotlin/jvm/functions/Function1;Z)Luc3/e;", "common_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: zp1.b */
/* loaded from: classes18.dex */
public final class C88124b {

    /* compiled from: DialogSpannableList.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: zp1.b$a */
    public /* synthetic */ class a {

        /* renamed from: a */
        public static final /* synthetic */ int[] f364618a;

        static {
            int[] iArr = new int[rq0.values().length];
            try {
                iArr[rq0.f199327g.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[rq0.f199330j.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[rq0.f199328h.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            f364618a = iArr;
        }
    }

    /* compiled from: DialogSpannableList.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: zp1.b$b */
    public static final class b implements Function3<Float, InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ DialogSpannableListItem f364619d;

        /* renamed from: e */
        public final /* synthetic */ Function1<UiLinkAction, Unit> f364620e;

        /* renamed from: f */
        public final /* synthetic */ boolean f364621f;

        /* JADX WARN: Multi-variable type inference failed */
        public b(DialogSpannableListItem dialogSpannableListItem, Function1<? super UiLinkAction, Unit> function1, boolean z14) {
            this.f364619d = dialogSpannableListItem;
            this.f364620e = function1;
            this.f364621f = z14;
        }

        /* renamed from: h */
        public static final Unit m277316h(Function1 function1, AbstractC9070a it) {
            Intrinsics.checkNotNullParameter(it, "it");
            if (it instanceof AbstractC9070a.a) {
                function1.invoke(((AbstractC9070a.a) it).getLink());
            }
            return Unit.f159932a;
        }

        /* renamed from: g */
        public final void m277317g(float f14, InterfaceC3048a interfaceC3048a, int i14) {
            if ((i14 & 17) == 16 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(-583050680, i14, -1, "com.eg.shareduicomponents.common.commonforloyalty.loyaltydialogwithtrigger.convertToListItemContent.<anonymous> (DialogSpannableList.kt:77)");
            }
            DialogSpannableListItem.Graphic graphic = this.f364619d.getGraphic();
            Unit unit = null;
            Icon icon = graphic != null ? graphic.getIcon() : null;
            interfaceC3048a.mo12271u(31686613);
            if (icon != null) {
                Integer numM195972m = C62963h.m195972m(icon.getToken(), null, interfaceC3048a, 0, 1);
                interfaceC3048a.mo12271u(31688056);
                if (numM195972m != null) {
                    int iIntValue = numM195972m.intValue();
                    Modifier.Companion companion = Modifier.INSTANCE;
                    C18518c c18518c = C18518c.f60317a;
                    int i15 = C18518c.f60318b;
                    C18470y.m46500a(iIntValue, EnumC59867a.f237977h, C2043r1.m7587v(C1998d1.m7352o(companion, 0.0f, 0.0f, c18518c.m48482v2(interfaceC3048a, i15), 0.0f, 11, null), c18518c.m48498x2(interfaceC3048a, i15)), null, null, interfaceC3048a, 48, 24);
                    unit = Unit.f159932a;
                }
                interfaceC3048a.mo12262r();
            }
            interfaceC3048a.mo12262r();
            interfaceC3048a.mo12271u(31686311);
            if (unit == null) {
                boolean z14 = this.f364621f;
                interfaceC3048a.mo12271u(31701270);
                if (z14) {
                    Modifier.Companion companion2 = Modifier.INSTANCE;
                    C18518c c18518c2 = C18518c.f60317a;
                    int i16 = C18518c.f60318b;
                    C2049t1.m7612a(C2043r1.m7557A(companion2, C42759h.m134762p(c18518c2.m48482v2(interfaceC3048a, i16) + c18518c2.m48498x2(interfaceC3048a, i16))), interfaceC3048a, 0);
                }
                interfaceC3048a.mo12262r();
            }
            interfaceC3048a.mo12262r();
            EgdsSpannableText egdsSpannableText = this.f364619d.getListItemText().getEgdsSpannableText();
            interfaceC3048a.mo12271u(31715099);
            boolean zMo12268t = interfaceC3048a.mo12268t(this.f364620e);
            final Function1<UiLinkAction, Unit> function1 = this.f364620e;
            Object objMo12199O = interfaceC3048a.mo12199O();
            if (zMo12268t || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new Function1() { // from class: zp1.c
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return C88124b.b.m277316h(function1, (AbstractC9070a) obj);
                    }
                };
                interfaceC3048a.mo12187I(objMo12199O);
            }
            interfaceC3048a.mo12262r();
            C9098x.m35887w(egdsSpannableText, null, null, null, null, null, (Function1) objMo12199O, interfaceC3048a, 0, 62);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit invoke(Float f14, InterfaceC3048a interfaceC3048a, Integer num) {
            m277317g(f14.floatValue(), interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* renamed from: b */
    public static final void m277311b(Modifier modifier, @NotNull final DialogSpannableList data, boolean z14, @NotNull final Function1<? super UiLinkAction, Unit> onLinkClick, InterfaceC3048a interfaceC3048a, final int i14, final int i15) {
        int i16;
        Intrinsics.checkNotNullParameter(data, "data");
        Intrinsics.checkNotNullParameter(onLinkClick, "onLinkClick");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-1370103847);
        int i17 = i15 & 1;
        if (i17 != 0) {
            i16 = i14 | 6;
        } else if ((i14 & 6) == 0) {
            i16 = (interfaceC3048aMo12172C.mo12268t(modifier) ? 4 : 2) | i14;
        } else {
            i16 = i14;
        }
        if ((i15 & 2) != 0) {
            i16 |= 48;
        } else if ((i14 & 48) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12203Q(data) ? 32 : 16;
        }
        int i18 = i15 & 4;
        if (i18 != 0) {
            i16 |= 384;
        } else if ((i14 & 384) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12274v(z14) ? 256 : 128;
        }
        if ((i15 & 8) != 0) {
            i16 |= 3072;
        } else if ((i14 & 3072) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12203Q(onLinkClick) ? 2048 : 1024;
        }
        if ((i16 & 1171) == 1170 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (i17 != 0) {
                modifier = Modifier.INSTANCE;
            }
            if (i18 != 0) {
                z14 = true;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1370103847, i16, -1, "com.eg.shareduicomponents.common.commonforloyalty.loyaltydialogwithtrigger.DialogSpannableList (DialogSpannableList.kt:31)");
            }
            List<DialogSpannableList.Item> listM275845a = data.m275845a();
            interfaceC3048aMo12172C.mo12271u(-672631656);
            boolean zMo12268t = interfaceC3048aMo12172C.mo12268t(listM275845a);
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            if (zMo12268t || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = m277314e(data.m275845a(), data.getListType(), onLinkClick, z14);
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            interfaceC3048aMo12172C.mo12262r();
            C18412c0.m45797c(new EGDSListAttributes(new AbstractC75457i.List2(false, 1, null), (AbstractC75458j) objMo12199O), modifier, interfaceC3048aMo12172C, (i16 << 3) & 112, 0);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        final Modifier modifier2 = modifier;
        final boolean z15 = z14;
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: zp1.a
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C88124b.m277312c(modifier2, data, z15, onLinkClick, i14, i15, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: c */
    public static final Unit m277312c(Modifier modifier, DialogSpannableList dialogSpannableList, boolean z14, Function1 function1, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m277311b(modifier, dialogSpannableList, z14, function1, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* renamed from: d */
    public static final EGDSListItemComposable m277313d(DialogSpannableListItem dialogSpannableListItem, Function1<? super UiLinkAction, Unit> function1, boolean z14) {
        return new EGDSListItemComposable(true, C76975c.m241306c(-583050680, true, new b(dialogSpannableListItem, function1, z14)));
    }

    /* renamed from: e */
    public static final AbstractC75458j m277314e(List<DialogSpannableList.Item> list, rq0 rq0Var, Function1<? super UiLinkAction, Unit> function1, boolean z14) {
        List<DialogSpannableList.Item> list2 = list;
        ArrayList arrayList = new ArrayList(C41064g.m123540y(list2, 10));
        Iterator<T> it = list2.iterator();
        while (it.hasNext()) {
            arrayList.add(m277313d(((DialogSpannableList.Item) it.next()).getDialogSpannableListItem(), function1, z14));
        }
        int i14 = a.f364618a[rq0Var.ordinal()];
        return i14 != 1 ? i14 != 2 ? i14 != 3 ? new AbstractC75458j.d(arrayList) : new AbstractC75458j.b(arrayList) : new AbstractC75458j.c(arrayList) : new AbstractC75458j.a(arrayList);
    }
}
