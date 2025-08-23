package k72;

import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import androidx.compose.foundation.layout.C1998d1;
import androidx.compose.foundation.layout.C2008g;
import androidx.compose.foundation.layout.C2032n1;
import androidx.compose.foundation.layout.C2038p1;
import androidx.compose.foundation.layout.C2043r1;
import androidx.compose.p019ui.C3093f;
import androidx.compose.p019ui.InterfaceC3070c;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.layout.InterfaceC3321k0;
import androidx.compose.p019ui.node.InterfaceC3377c;
import androidx.compose.p019ui.platform.C3519q2;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.expediagroup.egds.components.core.composables.C18412c0;
import com.expediagroup.egds.components.core.composables.EGDSButtonKt;
import com.expediagroup.egds.tokens.C18518c;
import com.p063eg.shareduicomponents.common.composable.egds.text.egdsSpannableText.AbstractC9070a;
import com.p063eg.shareduicomponents.common.composable.egds.text.egdsSpannableText.C9098x;
import ge.EgdsBasicOption;
import ge.EgdsButton;
import ge.EgdsSpannableList;
import ge.EgdsSpannableListItem;
import ge.EgdsSpannableText;
import io.ably.lib.transport.Defaults;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import k72.C38831o0;
import ke.UiLinkAction;
import kotlin.C53447i;
import kotlin.C53451i3;
import kotlin.C53512x1;
import kotlin.C53513x2;
import kotlin.C75354a;
import kotlin.InterfaceC53449i1;
import kotlin.InterfaceC53450i2;
import kotlin.InterfaceC53486r;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.C41064g;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import lt.ArticleOrderList;
import lt.ArticleSearchFormSelectAction;
import lt.ArticleSpannableText;
import lt.ArticleUnorderedList;
import md0.rq0;
import org.jetbrains.annotations.NotNull;
import p658v0.C76975c;
import sb3.Option;
import uc3.AbstractC75457i;
import uc3.AbstractC75458j;
import uc3.EGDSListAttributes;
import uc3.EGDSListItemComposable;
import xb3.AbstractC82441k;
import xb3.EGDSButtonAttributes;
import xb3.EnumC82438h;

/* compiled from: CustomArticleEGDSComponents.kt */
@Metadata(m122959d1 = {"\u0000l\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\u001a!\u0010\u0005\u001a\u00020\u00042\b\u0010\u0001\u001a\u0004\u0018\u00010\u00002\u0006\u0010\u0003\u001a\u00020\u0002H\u0001¢\u0006\u0004\b\u0005\u0010\u0006\u001a\u0013\u0010\t\u001a\u00020\b*\u00020\u0007H\u0000¢\u0006\u0004\b\t\u0010\n\u001a\u0013\u0010\r\u001a\u00020\f*\u00020\u000bH\u0000¢\u0006\u0004\b\r\u0010\u000e\u001a\u0013\u0010\u0010\u001a\u00020\f*\u00020\u000fH\u0000¢\u0006\u0004\b\u0010\u0010\u0011\u001a+\u0010\u0015\u001a\u00020\u00042\u0006\u0010\u0001\u001a\u00020\f2\u0012\u0010\u0014\u001a\u000e\u0012\u0004\u0012\u00020\u0013\u0012\u0004\u0012\u00020\u00040\u0012H\u0001¢\u0006\u0004\b\u0015\u0010\u0016\u001a9\u0010\u001d\u001a\u00020\u001c2\f\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u00180\u00172\u0006\u0010\u001b\u001a\u00020\u001a2\u0012\u0010\u0014\u001a\u000e\u0012\u0004\u0012\u00020\u0013\u0012\u0004\u0012\u00020\u00040\u0012H\u0002¢\u0006\u0004\b\u001d\u0010\u001e\u001a'\u0010!\u001a\u00020 *\u00020\u001f2\u0012\u0010\u0014\u001a\u000e\u0012\u0004\u0012\u00020\u0013\u0012\u0004\u0012\u00020\u00040\u0012H\u0002¢\u0006\u0004\b!\u0010\"\u001a+\u0010$\u001a\u00020\u00042\u0006\u0010\u0001\u001a\u00020\b2\u0012\u0010#\u001a\u000e\u0012\u0004\u0012\u00020\u0013\u0012\u0004\u0012\u00020\u00040\u0012H\u0001¢\u0006\u0004\b$\u0010%¨\u0006(²\u0006\u0010\u0010'\u001a\u0004\u0018\u00010&8\n@\nX\u008a\u008e\u0002"}, m122960d2 = {"Llt/a0;", "data", "Landroid/content/Context;", "context", "", "j", "(Llt/a0;Landroid/content/Context;Landroidx/compose/runtime/a;I)V", "Llt/e0;", "Lge/n7;", "t", "(Llt/e0;)Lge/n7;", "Llt/x;", "Lge/h7;", "u", "(Llt/x;)Lge/h7;", "Llt/i0;", Defaults.ABLY_VERSION_PARAM, "(Llt/i0;)Lge/h7;", "Lkotlin/Function1;", "Lke/s3;", "onLinkClick", "p", "(Lge/h7;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;I)V", "", "Lge/h7$a;", "list", "Lmd0/rq0;", "listType", "Luc3/j;", "s", "(Ljava/util/List;Lmd0/rq0;Lkotlin/jvm/functions/Function1;)Luc3/j;", "Lge/k7;", "Luc3/e;", "r", "(Lge/k7;Lkotlin/jvm/functions/Function1;)Luc3/e;", "onAction", "g", "(Lge/n7;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;I)V", "Lsb3/t;", "selectedOption", "help-center_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: k72.o0 */
/* loaded from: classes19.dex */
public final class C38831o0 {

    /* compiled from: CustomArticleEGDSComponents.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: k72.o0$a */
    public /* synthetic */ class a {

        /* renamed from: a */
        public static final /* synthetic */ int[] f150220a;

        static {
            int[] iArr = new int[rq0.values().length];
            try {
                iArr[rq0.f199330j.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            f150220a = iArr;
        }
    }

    /* compiled from: CustomArticleEGDSComponents.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: k72.o0$b */
    public static final class b implements Function3<Float, InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ EgdsSpannableListItem f150221d;

        /* renamed from: e */
        public final /* synthetic */ Function1<UiLinkAction, Unit> f150222e;

        /* JADX WARN: Multi-variable type inference failed */
        public b(EgdsSpannableListItem egdsSpannableListItem, Function1<? super UiLinkAction, Unit> function1) {
            this.f150221d = egdsSpannableListItem;
            this.f150222e = function1;
        }

        /* renamed from: h */
        public static final Unit m116053h(Function1 function1, UiLinkAction it) {
            Intrinsics.checkNotNullParameter(it, "it");
            function1.invoke(it);
            return Unit.f159932a;
        }

        /* renamed from: g */
        public final void m116054g(float f14, InterfaceC3048a interfaceC3048a, int i14) {
            if ((i14 & 17) == 16 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(-514253319, i14, -1, "com.eg.shareduicomponents.helpcenter.helparticles.articlecards.convertToListItemView.<anonymous> (CustomArticleEGDSComponents.kt:205)");
            }
            EgdsSpannableText egdsSpannableText = this.f150221d.getText().getEgdsSpannableText();
            interfaceC3048a.mo12271u(281652713);
            boolean zMo12268t = interfaceC3048a.mo12268t(this.f150222e);
            final Function1<UiLinkAction, Unit> function1 = this.f150222e;
            Object objMo12199O = interfaceC3048a.mo12199O();
            if (zMo12268t || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new Function1() { // from class: k72.p0
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return C38831o0.b.m116053h(function1, (UiLinkAction) obj);
                    }
                };
                interfaceC3048a.mo12187I(objMo12199O);
            }
            interfaceC3048a.mo12262r();
            C38831o0.m116036g(egdsSpannableText, (Function1) objMo12199O, interfaceC3048a, 0);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit invoke(Float f14, InterfaceC3048a interfaceC3048a, Integer num) {
            m116054g(f14.floatValue(), interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* renamed from: g */
    public static final void m116036g(@NotNull EgdsSpannableText data, @NotNull final Function1<? super UiLinkAction, Unit> onAction, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        final EgdsSpannableText egdsSpannableText;
        Intrinsics.checkNotNullParameter(data, "data");
        Intrinsics.checkNotNullParameter(onAction, "onAction");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-788616794);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(data) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(onAction) ? 32 : 16;
        }
        if ((i15 & 19) == 18 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            egdsSpannableText = data;
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-788616794, i15, -1, "com.eg.shareduicomponents.helpcenter.helparticles.articlecards.ArticleEgdsSpannableText (CustomArticleEGDSComponents.kt:213)");
            }
            interfaceC3048aMo12172C.mo12271u(62581413);
            boolean z14 = (i15 & 112) == 32;
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            if (z14 || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new Function1() { // from class: k72.m0
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return C38831o0.m116037h(onAction, (AbstractC9070a) obj);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            interfaceC3048aMo12172C.mo12262r();
            egdsSpannableText = data;
            C9098x.m35887w(egdsSpannableText, null, null, null, null, null, (Function1) objMo12199O, interfaceC3048aMo12172C, i15 & 14, 62);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: k72.n0
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C38831o0.m116038i(egdsSpannableText, onAction, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: h */
    public static final Unit m116037h(Function1 function1, AbstractC9070a it) {
        Intrinsics.checkNotNullParameter(it, "it");
        if (it instanceof AbstractC9070a.a) {
            function1.invoke(((AbstractC9070a.a) it).getLink());
        }
        return Unit.f159932a;
    }

    /* renamed from: i */
    public static final Unit m116038i(EgdsSpannableText egdsSpannableText, Function1 function1, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m116036g(egdsSpannableText, function1, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: j */
    public static final void m116039j(final ArticleSearchFormSelectAction articleSearchFormSelectAction, @NotNull final Context context, InterfaceC3048a interfaceC3048a, final int i14) {
        ArrayList arrayList;
        InterfaceC3048a interfaceC3048a2;
        String str;
        EgdsButton egdsButton;
        Boolean selected;
        List<ArticleSearchFormSelectAction.Option> listM142540d;
        Intrinsics.checkNotNullParameter(context, "context");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-804489809);
        int i15 = (i14 & 6) == 0 ? (interfaceC3048aMo12172C.mo12203Q(articleSearchFormSelectAction) ? 4 : 2) | i14 : i14;
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(context) ? 32 : 16;
        }
        if ((i15 & 19) == 18 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            interfaceC3048a2 = interfaceC3048aMo12172C;
        } else {
            int i16 = -1;
            if (C3049b.m12463J()) {
                C3049b.m12472S(-804489809, i15, -1, "com.eg.shareduicomponents.helpcenter.helparticles.articlecards.SearchFormSelectOption (CustomArticleEGDSComponents.kt:43)");
            }
            if (articleSearchFormSelectAction == null || (listM142540d = articleSearchFormSelectAction.m142540d()) == null) {
                arrayList = null;
            } else {
                List<ArticleSearchFormSelectAction.Option> list = listM142540d;
                arrayList = new ArrayList(C41064g.m123540y(list, 10));
                for (ArticleSearchFormSelectAction.Option option : list) {
                    EgdsBasicOption egdsBasicOption = option.getEgdsBasicOption();
                    String label = egdsBasicOption != null ? egdsBasicOption.getLabel() : null;
                    if (label == null) {
                        label = "";
                    }
                    EgdsBasicOption egdsBasicOption2 = option.getEgdsBasicOption();
                    String value = egdsBasicOption2 != null ? egdsBasicOption2.getValue() : null;
                    if (value == null) {
                        value = "";
                    }
                    arrayList.add(new Option(label, value));
                }
            }
            if (arrayList != null) {
                Iterator<ArticleSearchFormSelectAction.Option> it = articleSearchFormSelectAction.m142540d().iterator();
                int i17 = 0;
                while (true) {
                    if (!it.hasNext()) {
                        break;
                    }
                    EgdsBasicOption egdsBasicOption3 = it.next().getEgdsBasicOption();
                    if ((egdsBasicOption3 == null || (selected = egdsBasicOption3.getSelected()) == null) ? false : selected.booleanValue()) {
                        i16 = i17;
                        break;
                    }
                    i17++;
                }
                interfaceC3048aMo12172C.mo12271u(-131615946);
                Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
                InterfaceC3048a.Companion companion = InterfaceC3048a.INSTANCE;
                if (objMo12199O == companion.m12453a()) {
                    objMo12199O = C53513x2.m167685f(i16 >= 0 ? (Option) CollectionsKt.m123365x0(arrayList, i16) : null, null, 2, null);
                    interfaceC3048aMo12172C.mo12187I(objMo12199O);
                }
                final InterfaceC53449i1 interfaceC53449i1 = (InterfaceC53449i1) objMo12199O;
                interfaceC3048aMo12172C.mo12262r();
                Modifier.Companion companion2 = Modifier.INSTANCE;
                Modifier modifierM15206a = C3519q2.m15206a(C2043r1.m7573h(companion2, 0.0f, 1, null), "Article By ID Search Form Select Input");
                InterfaceC3321k0 interfaceC3321k0M7537b = C2032n1.m7537b(C2008g.f10113a.m7426g(), InterfaceC3070c.INSTANCE.m12806i(), interfaceC3048aMo12172C, 48);
                int iM167445a = C53447i.m167445a(interfaceC3048aMo12172C, 0);
                InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048aMo12172C.mo12239i();
                Modifier modifierM12883f = C3093f.m12883f(interfaceC3048aMo12172C, modifierM15206a);
                InterfaceC3377c.Companion companion3 = InterfaceC3377c.INSTANCE;
                Function0<InterfaceC3377c> function0M14357a = companion3.m14357a();
                if (interfaceC3048aMo12172C.mo12178E() == null) {
                    C53447i.m167447c();
                }
                interfaceC3048aMo12172C.mo12250n();
                if (interfaceC3048aMo12172C.getInserting()) {
                    interfaceC3048aMo12172C.mo12213V(function0M14357a);
                } else {
                    interfaceC3048aMo12172C.mo12241j();
                }
                InterfaceC3048a interfaceC3048aM167455a = C53451i3.m167455a(interfaceC3048aMo12172C);
                C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7537b, companion3.m14361e());
                C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, companion3.m14363g());
                Function2<InterfaceC3377c, Integer, Unit> function2M14358b = companion3.m14358b();
                if (interfaceC3048aM167455a.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
                    interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
                    interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
                }
                C53451i3.m167457c(interfaceC3048aM167455a, modifierM12883f, companion3.m14362f());
                C2038p1 c2038p1 = C2038p1.f10238a;
                String label2 = articleSearchFormSelectAction.getLabel();
                if (label2 == null) {
                    label2 = "";
                }
                Option optionM116042m = m116042m(interfaceC53449i1);
                interfaceC3048aMo12172C.mo12271u(-1174653466);
                Object objMo12199O2 = interfaceC3048aMo12172C.mo12199O();
                if (objMo12199O2 == companion.m12453a()) {
                    str = null;
                    objMo12199O2 = C53513x2.m167685f(Boolean.FALSE, null, 2, null);
                    interfaceC3048aMo12172C.mo12187I(objMo12199O2);
                } else {
                    str = null;
                }
                InterfaceC53449i1 interfaceC53449i12 = (InterfaceC53449i1) objMo12199O2;
                interfaceC3048aMo12172C.mo12262r();
                Modifier modifierM7352o = C1998d1.m7352o(c2038p1.mo7511a(companion2, 1.0f, false), 0.0f, 0.0f, C18518c.f60317a.m48120B5(interfaceC3048aMo12172C, C18518c.f60318b), 0.0f, 11, null);
                interfaceC3048aMo12172C.mo12271u(-1174656691);
                Object objMo12199O3 = interfaceC3048aMo12172C.mo12199O();
                if (objMo12199O3 == companion.m12453a()) {
                    objMo12199O3 = new Function1() { // from class: k72.j0
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return C38831o0.m116040k(interfaceC53449i1, (Option) obj);
                        }
                    };
                    interfaceC3048aMo12172C.mo12187I(objMo12199O3);
                }
                interfaceC3048aMo12172C.mo12262r();
                String str2 = str;
                C75354a.m236218b(arrayList, optionM116042m, (Function1) objMo12199O3, interfaceC53449i12, modifierM7352o, null, label2, null, null, false, null, false, false, null, interfaceC3048aMo12172C, 3456, 0, 16288);
                AbstractC82441k.Primary primary = new AbstractC82441k.Primary(EnumC82438h.f340253g);
                ArticleSearchFormSelectAction.Apply apply = articleSearchFormSelectAction.getApply();
                EGDSButtonAttributes eGDSButtonAttributes = new EGDSButtonAttributes(primary, null, (apply == null || (egdsButton = apply.getEgdsButton()) == null) ? str2 : egdsButton.getPrimary(), false, false, false, null, 122, null);
                interfaceC3048aMo12172C.mo12271u(-1174638964);
                boolean zMo12203Q = interfaceC3048aMo12172C.mo12203Q(context);
                Object objMo12199O4 = interfaceC3048aMo12172C.mo12199O();
                if (zMo12203Q || objMo12199O4 == companion.m12453a()) {
                    objMo12199O4 = new Function0() { // from class: k72.k0
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return C38831o0.m116041l(context, interfaceC53449i1);
                        }
                    };
                    interfaceC3048aMo12172C.mo12187I(objMo12199O4);
                }
                interfaceC3048aMo12172C.mo12262r();
                EGDSButtonKt.m45617f(eGDSButtonAttributes, (Function0) objMo12199O4, C3519q2.m15206a(companion2, "Article By ID Search Form Button"), null, interfaceC3048aMo12172C, 384, 8);
                interfaceC3048a2 = interfaceC3048aMo12172C;
                interfaceC3048a2.mo12244l();
            } else {
                interfaceC3048a2 = interfaceC3048aMo12172C;
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048a2.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: k72.l0
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C38831o0.m116044o(articleSearchFormSelectAction, context, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: k */
    public static final Unit m116040k(InterfaceC53449i1 interfaceC53449i1, Option option) {
        Intrinsics.checkNotNullParameter(option, "option");
        m116043n(interfaceC53449i1, option);
        return Unit.f159932a;
    }

    /* renamed from: l */
    public static final Unit m116041l(Context context, InterfaceC53449i1 interfaceC53449i1) {
        Option optionM116042m = m116042m(interfaceC53449i1);
        context.startActivity(new Intent("android.intent.action.VIEW", Uri.parse(optionM116042m != null ? optionM116042m.getIdentifier() : null)));
        return Unit.f159932a;
    }

    /* renamed from: m */
    public static final Option m116042m(InterfaceC53449i1<Option> interfaceC53449i1) {
        return interfaceC53449i1.getValue();
    }

    /* renamed from: n */
    public static final void m116043n(InterfaceC53449i1<Option> interfaceC53449i1, Option option) {
        interfaceC53449i1.setValue(option);
    }

    /* renamed from: o */
    public static final Unit m116044o(ArticleSearchFormSelectAction articleSearchFormSelectAction, Context context, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m116039j(articleSearchFormSelectAction, context, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: p */
    public static final void m116045p(@NotNull final EgdsSpannableList data, @NotNull final Function1<? super UiLinkAction, Unit> onLinkClick, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        Intrinsics.checkNotNullParameter(data, "data");
        Intrinsics.checkNotNullParameter(onLinkClick, "onLinkClick");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-1315518285);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(data) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(onLinkClick) ? 32 : 16;
        }
        if ((i15 & 19) == 18 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1315518285, i15, -1, "com.eg.shareduicomponents.helpcenter.helparticles.articlecards.SpannableList (CustomArticleEGDSComponents.kt:162)");
            }
            List<EgdsSpannableList.Item> listM87670a = data.m87670a();
            interfaceC3048aMo12172C.mo12271u(-479744509);
            boolean zMo12268t = interfaceC3048aMo12172C.mo12268t(listM87670a);
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            if (zMo12268t || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = m116048s(data.m87670a(), data.getListType(), onLinkClick);
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            interfaceC3048aMo12172C.mo12262r();
            C18412c0.m45797c(new EGDSListAttributes(new AbstractC75457i.List2(false, 1, null), (AbstractC75458j) objMo12199O), C3519q2.m15206a(Modifier.INSTANCE, "Article Spannable List"), interfaceC3048aMo12172C, 48, 0);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: k72.i0
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C38831o0.m116046q(data, onLinkClick, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: q */
    public static final Unit m116046q(EgdsSpannableList egdsSpannableList, Function1 function1, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m116045p(egdsSpannableList, function1, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: r */
    public static final EGDSListItemComposable m116047r(EgdsSpannableListItem egdsSpannableListItem, Function1<? super UiLinkAction, Unit> function1) {
        return new EGDSListItemComposable(true, C76975c.m241306c(-514253319, true, new b(egdsSpannableListItem, function1)));
    }

    /* renamed from: s */
    public static final AbstractC75458j m116048s(List<EgdsSpannableList.Item> list, rq0 rq0Var, Function1<? super UiLinkAction, Unit> function1) {
        List<EgdsSpannableList.Item> list2 = list;
        ArrayList arrayList = new ArrayList(C41064g.m123540y(list2, 10));
        Iterator<T> it = list2.iterator();
        while (it.hasNext()) {
            arrayList.add(m116047r(((EgdsSpannableList.Item) it.next()).getEgdsSpannableListItem(), function1));
        }
        return a.f150220a[rq0Var.ordinal()] == 1 ? new AbstractC75458j.c(arrayList) : new AbstractC75458j.a(arrayList);
    }

    @NotNull
    /* renamed from: t */
    public static final EgdsSpannableText m116049t(@NotNull ArticleSpannableText articleSpannableText) {
        Intrinsics.checkNotNullParameter(articleSpannableText, "<this>");
        List<ArticleSpannableText.Content> listM142591a = articleSpannableText.m142591a();
        ArrayList arrayList = new ArrayList(C41064g.m123540y(listM142591a, 10));
        for (ArticleSpannableText.Content content : listM142591a) {
            arrayList.add(new EgdsSpannableText.Content("EGDSSpannableText", content.getEgdsHeading(), null, content.getEgdsPlainText(), null, content.getEgdsStylizedText(), content.getEgdsStandardLink(), content.getEgdsInlineLink(), null));
        }
        List<ArticleSpannableText.InlineContent> listM142592b = articleSpannableText.m142592b();
        ArrayList arrayList2 = new ArrayList(C41064g.m123540y(listM142592b, 10));
        for (ArticleSpannableText.InlineContent inlineContent : listM142592b) {
            arrayList2.add(new EgdsSpannableText.InlineContent(inlineContent.get__typename(), inlineContent.getEgdsGraphicText(), inlineContent.getEgdsPlainText(), inlineContent.getEgdsHeading(), inlineContent.getEgdsStandardLink(), inlineContent.getEgdsInlineLink(), inlineContent.getEgdsStylizedText()));
        }
        return new EgdsSpannableText(arrayList, arrayList2, articleSpannableText.getText());
    }

    @NotNull
    /* renamed from: u */
    public static final EgdsSpannableList m116050u(@NotNull ArticleOrderList articleOrderList) {
        Intrinsics.checkNotNullParameter(articleOrderList, "<this>");
        List<ArticleOrderList.Item> listM142939a = articleOrderList.m142939a();
        ArrayList arrayList = new ArrayList(C41064g.m123540y(listM142939a, 10));
        Iterator<T> it = listM142939a.iterator();
        while (it.hasNext()) {
            ArticleSpannableText articleSpannableText = ((ArticleOrderList.Item) it.next()).getArticleSpannableText();
            EgdsSpannableText egdsSpannableTextM116049t = articleSpannableText != null ? m116049t(articleSpannableText) : null;
            Intrinsics.m123812g(egdsSpannableTextM116049t);
            arrayList.add(new EgdsSpannableList.Item("", new EgdsSpannableListItem("", new EgdsSpannableListItem.Text("", egdsSpannableTextM116049t))));
        }
        return new EgdsSpannableList("", arrayList, rq0.f199330j);
    }

    @NotNull
    /* renamed from: v */
    public static final EgdsSpannableList m116051v(@NotNull ArticleUnorderedList articleUnorderedList) {
        Intrinsics.checkNotNullParameter(articleUnorderedList, "<this>");
        List<ArticleUnorderedList.Item> listM142695a = articleUnorderedList.m142695a();
        ArrayList arrayList = new ArrayList(C41064g.m123540y(listM142695a, 10));
        Iterator<T> it = listM142695a.iterator();
        while (it.hasNext()) {
            ArticleSpannableText articleSpannableText = ((ArticleUnorderedList.Item) it.next()).getArticleSpannableText();
            EgdsSpannableText egdsSpannableTextM116049t = articleSpannableText != null ? m116049t(articleSpannableText) : null;
            Intrinsics.m123812g(egdsSpannableTextM116049t);
            arrayList.add(new EgdsSpannableList.Item("", new EgdsSpannableListItem("", new EgdsSpannableListItem.Text("", egdsSpannableTextM116049t))));
        }
        return new EgdsSpannableList("", arrayList, rq0.f199327g);
    }
}
