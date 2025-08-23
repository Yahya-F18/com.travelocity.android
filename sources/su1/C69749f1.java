package su1;

import android.content.res.Resources;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.platform.C3519q2;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.expediagroup.egds.components.core.composables.C18412c0;
import com.p063eg.shareduicomponents.common.composable.egds.text.egdsSpannableText.AbstractC9070a;
import com.p063eg.shareduicomponents.common.composable.egds.text.egdsSpannableText.C9098x;
import ge.EgdsSpannableList;
import ge.EgdsSpannableListItem;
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
import p658v0.C76975c;
import su1.C69749f1;
import uc3.AbstractC75457i;
import uc3.AbstractC75458j;
import uc3.EGDSListAttributes;
import uc3.EGDSListItemComposable;

/* compiled from: EGDSSpannableList.kt */
@Metadata(m122959d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a5\u0010\b\u001a\u00020\u00062\b\b\u0002\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\u0012\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u0004H\u0001¢\u0006\u0004\b\b\u0010\t\u001a9\u0010\u0010\u001a\u00020\u000f2\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\n2\u0006\u0010\u000e\u001a\u00020\r2\u0012\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u0004H\u0002¢\u0006\u0004\b\u0010\u0010\u0011\u001a'\u0010\u0014\u001a\u00020\u0013*\u00020\u00122\u0012\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u0004H\u0002¢\u0006\u0004\b\u0014\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Landroidx/compose/ui/Modifier;", "modifier", "Lge/h7;", "data", "Lkotlin/Function1;", "Lke/s3;", "", "onLinkClick", "b", "(Landroidx/compose/ui/Modifier;Lge/h7;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;II)V", "", "Lge/h7$a;", "list", "Lmd0/rq0;", "listType", "Luc3/j;", "e", "(Ljava/util/List;Lmd0/rq0;Lkotlin/jvm/functions/Function1;)Luc3/j;", "Lge/k7;", "Luc3/e;", "d", "(Lge/k7;Lkotlin/jvm/functions/Function1;)Luc3/e;", "credit-card_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: su1.f1 */
/* loaded from: classes18.dex */
public final class C69749f1 {

    /* compiled from: EGDSSpannableList.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: su1.f1$a */
    public /* synthetic */ class a {

        /* renamed from: a */
        public static final /* synthetic */ int[] f279449a;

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
            f279449a = iArr;
        }
    }

    /* compiled from: EGDSSpannableList.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: su1.f1$b */
    public static final class b implements Function3<Float, InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ EgdsSpannableListItem f279450d;

        /* renamed from: e */
        public final /* synthetic */ Function1<UiLinkAction, Unit> f279451e;

        /* JADX WARN: Multi-variable type inference failed */
        public b(EgdsSpannableListItem egdsSpannableListItem, Function1<? super UiLinkAction, Unit> function1) {
            this.f279450d = egdsSpannableListItem;
            this.f279451e = function1;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: h */
        public static final Unit m217793h(Function1 function1, AbstractC9070a it) {
            Intrinsics.checkNotNullParameter(it, "it");
            if (it instanceof AbstractC9070a.a) {
                function1.invoke(((AbstractC9070a.a) it).getLink());
            }
            return Unit.f159932a;
        }

        /* renamed from: g */
        public final void m217794g(float f14, InterfaceC3048a interfaceC3048a, int i14) {
            if ((i14 & 17) == 16 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(-95121703, i14, -1, "com.eg.shareduicomponents.creditcard.presentation.composables.common.convertToListItemContent.<anonymous> (EGDSSpannableList.kt:64)");
            }
            EgdsSpannableText egdsSpannableText = this.f279450d.getText().getEgdsSpannableText();
            interfaceC3048a.mo12271u(1904918016);
            boolean zMo12268t = interfaceC3048a.mo12268t(this.f279451e);
            final Function1<UiLinkAction, Unit> function1 = this.f279451e;
            Object objMo12199O = interfaceC3048a.mo12199O();
            if (zMo12268t || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new Function1() { // from class: su1.g1
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return C69749f1.b.m217793h(function1, (AbstractC9070a) obj);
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
            m217794g(f14.floatValue(), interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* renamed from: b */
    public static final void m217788b(Modifier modifier, @NotNull final EgdsSpannableList data, @NotNull final Function1<? super UiLinkAction, Unit> onLinkClick, InterfaceC3048a interfaceC3048a, final int i14, final int i15) throws Resources.NotFoundException {
        int i16;
        Intrinsics.checkNotNullParameter(data, "data");
        Intrinsics.checkNotNullParameter(onLinkClick, "onLinkClick");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(60904833);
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
        if ((i15 & 4) != 0) {
            i16 |= 384;
        } else if ((i14 & 384) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12203Q(onLinkClick) ? 256 : 128;
        }
        if ((i16 & 147) == 146 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (i17 != 0) {
                modifier = Modifier.INSTANCE;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(60904833, i16, -1, "com.eg.shareduicomponents.creditcard.presentation.composables.common.EGDSSpannableList (EGDSSpannableList.kt:24)");
            }
            List<EgdsSpannableList.Item> listM87670a = data.m87670a();
            interfaceC3048aMo12172C.mo12271u(906776879);
            boolean zMo12268t = interfaceC3048aMo12172C.mo12268t(listM87670a);
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            if (zMo12268t || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = m217791e(data.m87670a(), data.getListType(), onLinkClick);
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            interfaceC3048aMo12172C.mo12262r();
            C18412c0.m45797c(new EGDSListAttributes(new AbstractC75457i.List2(false, 1, null), (AbstractC75458j) objMo12199O), C3519q2.m15206a(modifier, "egdsSpannableList"), interfaceC3048aMo12172C, 0, 0);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        final Modifier modifier2 = modifier;
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: su1.e1
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C69749f1.m217789c(modifier2, data, onLinkClick, i14, i15, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: c */
    public static final Unit m217789c(Modifier modifier, EgdsSpannableList egdsSpannableList, Function1 function1, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) throws Resources.NotFoundException {
        m217788b(modifier, egdsSpannableList, function1, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* renamed from: d */
    public static final EGDSListItemComposable m217790d(EgdsSpannableListItem egdsSpannableListItem, Function1<? super UiLinkAction, Unit> function1) {
        return new EGDSListItemComposable(true, C76975c.m241306c(-95121703, true, new b(egdsSpannableListItem, function1)));
    }

    /* renamed from: e */
    public static final AbstractC75458j m217791e(List<EgdsSpannableList.Item> list, rq0 rq0Var, Function1<? super UiLinkAction, Unit> function1) {
        List<EgdsSpannableList.Item> list2 = list;
        ArrayList arrayList = new ArrayList(C41064g.m123540y(list2, 10));
        Iterator<T> it = list2.iterator();
        while (it.hasNext()) {
            arrayList.add(m217790d(((EgdsSpannableList.Item) it.next()).getEgdsSpannableListItem(), function1));
        }
        int i14 = a.f279449a[rq0Var.ordinal()];
        return i14 != 1 ? i14 != 2 ? i14 != 3 ? new AbstractC75458j.d(arrayList) : new AbstractC75458j.b(arrayList) : new AbstractC75458j.c(arrayList) : new AbstractC75458j.a(arrayList);
    }
}
