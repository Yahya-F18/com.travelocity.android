package kotlin;

import androidx.compose.foundation.BorderKt;
import androidx.compose.foundation.C2258n;
import androidx.compose.foundation.layout.C1998d1;
import androidx.compose.foundation.layout.C2008g;
import androidx.compose.foundation.layout.C2032n1;
import androidx.compose.foundation.layout.C2036p;
import androidx.compose.foundation.layout.C2038p1;
import androidx.compose.foundation.layout.C2043r1;
import androidx.compose.foundation.layout.C2044s;
import androidx.compose.foundation.layout.C2049t1;
import androidx.compose.foundation.shape.C2329e;
import androidx.compose.foundation.shape.CornerSizeKt;
import androidx.compose.p019ui.C3093f;
import androidx.compose.p019ui.InterfaceC3070c;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.layout.InterfaceC3321k0;
import androidx.compose.p019ui.node.InterfaceC3377c;
import androidx.compose.p019ui.platform.C3519q2;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.bex.graphqlmodels.egds.fragment.Icon;
import com.expedia.bookings.utils.Constants;
import com.expediagroup.egds.components.core.composables.C18465v0;
import com.expediagroup.egds.components.core.composables.C18470y;
import com.expediagroup.egds.components.core.composables.EGDSButtonKt;
import com.expediagroup.egds.tokens.C18515R;
import com.expediagroup.egds.tokens.C18516a;
import com.expediagroup.egds.tokens.C18518c;
import java.util.Iterator;
import java.util.List;
import ke.UITertiaryButton;
import ke.UiPrimaryButton;
import kotlin.C36723b4;
import kotlin.C53447i;
import kotlin.C53451i3;
import kotlin.C53512x1;
import kotlin.FontWeight;
import kotlin.InterfaceC53426d3;
import kotlin.InterfaceC53450i2;
import kotlin.InterfaceC53486r;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.C41063f;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import ma.AbstractC46506w0;
import md0.AffiliatesClientContextInput;
import md0.AffiliatesJourneyContextInput;
import md0.ContextInput;
import md3.AbstractC52073a;
import md3.EnumC52075c;
import md3.EnumC52076d;
import okhttp3.internal.http2.Http2;
import okio.Segment;
import org.jetbrains.annotations.NotNull;
import p378kc.AffiliatesCreateTagForm;
import p378kc.AffiliatesSpannableText;
import p378kc.AffiliatesText;
import p396l2.C42759h;
import p724x1.C81400d;
import p724x1.SpanStyle;
import pc3.EnumC59867a;
import qr1.C62963h;
import sk1.AffiliateTagModel;
import xb3.AbstractC82436f;
import xb3.AbstractC82441k;
import xb3.EGDSButtonAttributes;
import xb3.EnumC82438h;

/* compiled from: AffiliateTagCreationBottomSheet.kt */
@Metadata(m122959d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\u001a[\u0010\u0011\u001a\u00020\u00012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u00002\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u00072\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\t2\u0006\u0010\r\u001a\u00020\f2\u000e\u0010\u0010\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u000f0\u000eH\u0001¢\u0006\u0004\b\u0011\u0010\u0012\u001a%\u0010\u0013\u001a\u00020\u00012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u00002\u0006\u0010\u0006\u001a\u00020\u0005H\u0003¢\u0006\u0004\b\u0013\u0010\u0014\u001aM\u0010\u0015\u001a\u00020\u00012\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\f2\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\t2\u000e\u0010\u0010\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u000f0\u000eH\u0001¢\u0006\u0004\b\u0015\u0010\u0016\u001a!\u0010\u0019\u001a\u00020\u00012\u0006\u0010\u0006\u001a\u00020\u00052\b\u0010\u0018\u001a\u0004\u0018\u00010\u0017H\u0001¢\u0006\u0004\b\u0019\u0010\u001a\u001a\u0019\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\u001d0\u001c*\u00020\u001bH\u0002¢\u0006\u0004\b\u001e\u0010\u001f¨\u0006 "}, m122960d2 = {"Lkotlin/Function0;", "", "onSheetClosed", "Lmd0/u40;", "context", "Lkc/l9;", "affiliatesCreateTagForm", "Lmd0/s7;", "clientContext", "Ln0/d3;", "Lsk1/a;", "affiliateResult", "Ljj1/b4;", "affiliateViewModel", "Lma/w0;", "Lmd0/md;", "affiliatesJourneyContextInput", "j", "(Lkotlin/jvm/functions/Function0;Lmd0/u40;Lkc/l9;Lmd0/s7;Ln0/d3;Ljj1/b4;Lma/w0;Landroidx/compose/runtime/a;I)V", "p", "(Lkotlin/jvm/functions/Function0;Lkc/l9;Landroidx/compose/runtime/a;I)V", "m", "(Lmd0/u40;Lkc/l9;Lmd0/s7;Ljj1/b4;Ln0/d3;Lma/w0;Landroidx/compose/runtime/a;I)V", "", "affiliateTag", "h", "(Lkc/l9;Ljava/lang/String;Landroidx/compose/runtime/a;I)V", "Lkc/l9$d;", "", "Lkc/to$a;", "s", "(Lkc/l9$d;)Ljava/util/List;", "affiliate_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: qj1.n, reason: from Kotlin metadata and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C90435n {
    /* renamed from: h */
    public static final void m194628h(@NotNull final AffiliatesCreateTagForm affiliatesCreateTagForm, final String str, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        Intrinsics.checkNotNullParameter(affiliatesCreateTagForm, "affiliatesCreateTagForm");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(946743686);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(affiliatesCreateTagForm) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12268t(str) ? 32 : 16;
        }
        if ((i15 & 19) == 18 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(946743686, i15, -1, "com.eg.shareduicomponents.affiliate.affiliateCreateTag.AffiliateTagCenterContent (AffiliateTagCreationBottomSheet.kt:193)");
            }
            List listSplit$default = StringsKt.split$default(affiliatesCreateTagForm.getExampleCustomLink().getAffiliatesCreateTagExampleCustomLink().getUrl(), new String[]{"TAG_PLACE_HOLDER"}, false, 0, 6, null);
            Modifier modifierM7573h = C2043r1.m7573h(Modifier.INSTANCE, 0.0f, 1, null);
            float fM134762p = C42759h.m134762p(1);
            long jM47276Ul = C18516a.f60310a.m47276Ul(interfaceC3048aMo12172C, C18516a.f60311b);
            C18518c c18518c = C18518c.f60317a;
            int i16 = C18518c.f60318b;
            Modifier modifierM7348k = C1998d1.m7348k(BorderKt.m6645g(modifierM7573h, fM134762p, jM47276Ul, C2329e.m8719c(CornerSizeKt.m8705c(c18518c.m48120B5(interfaceC3048aMo12172C, i16)))), c18518c.m48120B5(interfaceC3048aMo12172C, i16));
            InterfaceC3321k0 interfaceC3321k0M7539a = C2036p.m7539a(C2008g.f10113a.m7427h(), InterfaceC3070c.INSTANCE.m12808k(), interfaceC3048aMo12172C, 0);
            int iM167445a = C53447i.m167445a(interfaceC3048aMo12172C, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048aMo12172C.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048aMo12172C, modifierM7348k);
            InterfaceC3377c.Companion companion = InterfaceC3377c.INSTANCE;
            Function0<InterfaceC3377c> function0M14357a = companion.m14357a();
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
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7539a, companion.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, companion.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b = companion.m14358b();
            if (interfaceC3048aM167455a.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
                interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
                interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
            }
            C53451i3.m167457c(interfaceC3048aM167455a, modifierM12883f, companion.m14362f());
            C2044s c2044s = C2044s.f10280a;
            interfaceC3048aMo12172C.mo12271u(1042225659);
            Iterator<T> it = m194639s(affiliatesCreateTagForm.getExampleCustomLink()).iterator();
            while (it.hasNext()) {
                AffiliatesText affiliatesText = ((AffiliatesSpannableText.InlineContent) it.next()).getAffiliatesText();
                String text = affiliatesText != null ? affiliatesText.getText() : null;
                interfaceC3048aMo12172C.mo12271u(1042227106);
                if (text != null) {
                    C18465v0.m46468a(text, new AbstractC52073a.c(EnumC52076d.f208148e, null, 0, null, 14, null), C3519q2.m15206a(Modifier.INSTANCE, "bottom_sheet_ui_link_test_tag"), 0, 0, null, interfaceC3048aMo12172C, (AbstractC52073a.c.f208127f << 3) | 384, 56);
                    Unit unit = Unit.f159932a;
                }
                interfaceC3048aMo12172C.mo12262r();
            }
            interfaceC3048aMo12172C.mo12262r();
            Modifier.Companion companion2 = Modifier.INSTANCE;
            C18518c c18518c2 = C18518c.f60317a;
            int i17 = C18518c.f60318b;
            Modifier modifierM7349l = C1998d1.m7349l(companion2, c18518c2.m48120B5(interfaceC3048aMo12172C, i17), c18518c2.m48112A5(interfaceC3048aMo12172C, i17));
            InterfaceC3321k0 interfaceC3321k0M7539a2 = C2036p.m7539a(C2008g.f10113a.m7427h(), InterfaceC3070c.INSTANCE.m12808k(), interfaceC3048aMo12172C, 0);
            int iM167445a2 = C53447i.m167445a(interfaceC3048aMo12172C, 0);
            InterfaceC53486r interfaceC53486rMo12239i2 = interfaceC3048aMo12172C.mo12239i();
            Modifier modifierM12883f2 = C3093f.m12883f(interfaceC3048aMo12172C, modifierM7349l);
            InterfaceC3377c.Companion companion3 = InterfaceC3377c.INSTANCE;
            Function0<InterfaceC3377c> function0M14357a2 = companion3.m14357a();
            if (interfaceC3048aMo12172C.mo12178E() == null) {
                C53447i.m167447c();
            }
            interfaceC3048aMo12172C.mo12250n();
            if (interfaceC3048aMo12172C.getInserting()) {
                interfaceC3048aMo12172C.mo12213V(function0M14357a2);
            } else {
                interfaceC3048aMo12172C.mo12241j();
            }
            InterfaceC3048a interfaceC3048aM167455a2 = C53451i3.m167455a(interfaceC3048aMo12172C);
            C53451i3.m167457c(interfaceC3048aM167455a2, interfaceC3321k0M7539a2, companion3.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a2, interfaceC53486rMo12239i2, companion3.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b2 = companion3.m14358b();
            if (interfaceC3048aM167455a2.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a2.mo12199O(), Integer.valueOf(iM167445a2))) {
                interfaceC3048aM167455a2.mo12187I(Integer.valueOf(iM167445a2));
                interfaceC3048aM167455a2.mo12235g(Integer.valueOf(iM167445a2), function2M14358b2);
            }
            C53451i3.m167457c(interfaceC3048aM167455a2, modifierM12883f2, companion3.m14362f());
            C2044s c2044s2 = C2044s.f10280a;
            Modifier modifierM15206a = C3519q2.m15206a(companion2, "bottom_sheet_ui_custom_ui_test_tag");
            String label = affiliatesCreateTagForm.getExampleCustomLink().getAffiliatesCreateTagExampleCustomLink().getLabel();
            EnumC52076d enumC52076d = EnumC52076d.f208148e;
            C18465v0.m46468a(label, new AbstractC52073a.b(enumC52076d, null, 0, null, 14, null), modifierM15206a, 0, 0, null, interfaceC3048aMo12172C, (AbstractC52073a.b.f208126f << 3) | 384, 56);
            Modifier modifierM15206a2 = C3519q2.m15206a(companion2, "bottom_sheet_ui_custom_link_test_tag");
            C81400d.a aVar = new C81400d.a(0, 1, null);
            aVar.append((CharSequence) CollectionsKt.firstOrNull(listSplit$default));
            if (str != null) {
                int iM257456o = aVar.m257456o(new SpanStyle(0L, 0L, FontWeight.INSTANCE.m31075a(), null, null, null, null, 0L, null, null, null, 0L, null, null, null, null, 65531, null));
                try {
                    aVar.m257448g(str);
                    Unit unit2 = Unit.f159932a;
                } finally {
                    aVar.m257453l(iM257456o);
                }
            } else {
                aVar.m257448g(affiliatesCreateTagForm.getExampleCustomLink().getAffiliatesCreateTagExampleCustomLink().getTagPlaceholder());
                Unit unit3 = Unit.f159932a;
            }
            aVar.append((CharSequence) CollectionsKt.m123306I0(listSplit$default));
            C18465v0.m46469b(aVar.m257458q(), new AbstractC52073a.d(enumC52076d, null, 0, null, 14, null), modifierM15206a2, 0, 0, null, interfaceC3048aMo12172C, (AbstractC52073a.d.f208128f << 3) | 384, 56);
            interfaceC3048aMo12172C.mo12244l();
            interfaceC3048aMo12172C.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: qj1.m
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C90435n.m194629i(affiliatesCreateTagForm, str, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: i */
    public static final Unit m194629i(AffiliatesCreateTagForm affiliatesCreateTagForm, String str, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m194628h(affiliatesCreateTagForm, str, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: j */
    public static final void m194630j(@NotNull final Function0<Unit> onSheetClosed, @NotNull final ContextInput context, @NotNull final AffiliatesCreateTagForm affiliatesCreateTagForm, @NotNull final AffiliatesClientContextInput clientContext, @NotNull final InterfaceC53426d3<AffiliateTagModel> affiliateResult, @NotNull final C36723b4 affiliateViewModel, @NotNull final AbstractC46506w0<AffiliatesJourneyContextInput> affiliatesJourneyContextInput, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        Intrinsics.checkNotNullParameter(onSheetClosed, "onSheetClosed");
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(affiliatesCreateTagForm, "affiliatesCreateTagForm");
        Intrinsics.checkNotNullParameter(clientContext, "clientContext");
        Intrinsics.checkNotNullParameter(affiliateResult, "affiliateResult");
        Intrinsics.checkNotNullParameter(affiliateViewModel, "affiliateViewModel");
        Intrinsics.checkNotNullParameter(affiliatesJourneyContextInput, "affiliatesJourneyContextInput");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(1114954847);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(onSheetClosed) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(context) ? 32 : 16;
        }
        if ((i14 & 384) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(affiliatesCreateTagForm) ? 256 : 128;
        }
        if ((i14 & 3072) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(clientContext) ? 2048 : 1024;
        }
        if ((i14 & 24576) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12268t(affiliateResult) ? Http2.INITIAL_MAX_FRAME_SIZE : Segment.SIZE;
        }
        if ((196608 & i14) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(affiliateViewModel) ? 131072 : 65536;
        }
        if ((1572864 & i14) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(affiliatesJourneyContextInput) ? Constants.DEFAULT_MAX_CACHE_SIZE : 524288;
        }
        int i16 = i15;
        if ((599187 & i16) == 599186 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(1114954847, i16, -1, "com.eg.shareduicomponents.affiliate.affiliateCreateTag.AffiliateTagCreationBottomSheet (AffiliateTagCreationBottomSheet.kt:68)");
            }
            if (affiliateResult.getValue().getIsErrorGenerated() || affiliateResult.getValue().getIsTaggedEnabled()) {
                if (C3049b.m12463J()) {
                    C3049b.m12471R();
                }
                InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
                if (interfaceC53450i2Mo12181F != null) {
                    interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: qj1.g
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            return C90435n.m194631k(onSheetClosed, context, affiliatesCreateTagForm, clientContext, affiliateResult, affiliateViewModel, affiliatesJourneyContextInput, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                        }
                    });
                    return;
                }
                return;
            }
            Modifier.Companion companion = Modifier.INSTANCE;
            C18518c c18518c = C18518c.f60317a;
            int i17 = C18518c.f60318b;
            Modifier modifierM15206a = C3519q2.m15206a(C1998d1.m7348k(companion, c18518c.m48144E5(interfaceC3048aMo12172C, i17)), "bottom_sheet_UI_test_tag");
            InterfaceC3321k0 interfaceC3321k0M7539a = C2036p.m7539a(C2008g.f10113a.m7427h(), InterfaceC3070c.INSTANCE.m12808k(), interfaceC3048aMo12172C, 0);
            int iM167445a = C53447i.m167445a(interfaceC3048aMo12172C, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048aMo12172C.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048aMo12172C, modifierM15206a);
            InterfaceC3377c.Companion companion2 = InterfaceC3377c.INSTANCE;
            Function0<InterfaceC3377c> function0M14357a = companion2.m14357a();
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
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7539a, companion2.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, companion2.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b = companion2.m14358b();
            if (interfaceC3048aM167455a.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
                interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
                interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
            }
            C53451i3.m167457c(interfaceC3048aM167455a, modifierM12883f, companion2.m14362f());
            C2044s c2044s = C2044s.f10280a;
            int i18 = i16 >> 3;
            m194636p(onSheetClosed, affiliatesCreateTagForm, interfaceC3048aMo12172C, (i16 & 14) | (i18 & 112));
            C2049t1.m7612a(C1998d1.m7348k(companion, c18518c.m48517z5(interfaceC3048aMo12172C, i17)), interfaceC3048aMo12172C, 0);
            int i19 = i16 >> 6;
            C62493u.m194649c(affiliatesCreateTagForm, affiliateResult.getValue().getErrorInput(), affiliateResult.getValue().getTagsValue(), affiliateViewModel, interfaceC3048aMo12172C, i19 & 7182);
            C2049t1.m7612a(C1998d1.m7348k(companion, c18518c.m48112A5(interfaceC3048aMo12172C, i17)), interfaceC3048aMo12172C, 0);
            m194628h(affiliatesCreateTagForm, affiliateResult.getValue().getTagsValue(), interfaceC3048aMo12172C, i19 & 14);
            C2049t1.m7612a(C1998d1.m7348k(companion, c18518c.m48112A5(interfaceC3048aMo12172C, i17)), interfaceC3048aMo12172C, 0);
            m194633m(context, affiliatesCreateTagForm, clientContext, affiliateViewModel, affiliateResult, affiliatesJourneyContextInput, interfaceC3048aMo12172C, (i18 & 1022) | (i19 & 7168) | (57344 & i16) | (i18 & 458752));
            interfaceC3048aMo12172C = interfaceC3048aMo12172C;
            interfaceC3048aMo12172C.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F2 = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F2 != null) {
            interfaceC53450i2Mo12181F2.mo12535a(new Function2() { // from class: qj1.h
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C90435n.m194632l(onSheetClosed, context, affiliatesCreateTagForm, clientContext, affiliateResult, affiliateViewModel, affiliatesJourneyContextInput, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: k */
    public static final Unit m194631k(Function0 function0, ContextInput contextInput, AffiliatesCreateTagForm affiliatesCreateTagForm, AffiliatesClientContextInput affiliatesClientContextInput, InterfaceC53426d3 interfaceC53426d3, C36723b4 c36723b4, AbstractC46506w0 abstractC46506w0, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m194630j(function0, contextInput, affiliatesCreateTagForm, affiliatesClientContextInput, interfaceC53426d3, c36723b4, abstractC46506w0, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: l */
    public static final Unit m194632l(Function0 function0, ContextInput contextInput, AffiliatesCreateTagForm affiliatesCreateTagForm, AffiliatesClientContextInput affiliatesClientContextInput, InterfaceC53426d3 interfaceC53426d3, C36723b4 c36723b4, AbstractC46506w0 abstractC46506w0, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m194630j(function0, contextInput, affiliatesCreateTagForm, affiliatesClientContextInput, interfaceC53426d3, c36723b4, abstractC46506w0, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: m */
    public static final void m194633m(@NotNull final ContextInput context, @NotNull final AffiliatesCreateTagForm affiliatesCreateTagForm, @NotNull final AffiliatesClientContextInput clientContext, @NotNull final C36723b4 affiliateViewModel, @NotNull final InterfaceC53426d3<AffiliateTagModel> affiliateResult, @NotNull final AbstractC46506w0<AffiliatesJourneyContextInput> affiliatesJourneyContextInput, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(affiliatesCreateTagForm, "affiliatesCreateTagForm");
        Intrinsics.checkNotNullParameter(clientContext, "clientContext");
        Intrinsics.checkNotNullParameter(affiliateViewModel, "affiliateViewModel");
        Intrinsics.checkNotNullParameter(affiliateResult, "affiliateResult");
        Intrinsics.checkNotNullParameter(affiliatesJourneyContextInput, "affiliatesJourneyContextInput");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-189110772);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(context) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(affiliatesCreateTagForm) ? 32 : 16;
        }
        if ((i14 & 384) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(clientContext) ? 256 : 128;
        }
        if ((i14 & 3072) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(affiliateViewModel) ? 2048 : 1024;
        }
        if ((i14 & 24576) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12268t(affiliateResult) ? 16384 : Segment.SIZE;
        }
        if ((196608 & i14) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(affiliatesJourneyContextInput) ? 131072 : 65536;
        }
        if ((74899 & i15) == 74898 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-189110772, i15, -1, "com.eg.shareduicomponents.affiliate.affiliateCreateTag.TagCreationButton (AffiliateTagCreationBottomSheet.kt:164)");
            }
            AbstractC82441k.Primary primary = new AbstractC82441k.Primary(EnumC82438h.f340253g);
            AbstractC82436f.d dVar = AbstractC82436f.d.f340245d;
            UiPrimaryButton uiPrimaryButton = affiliatesCreateTagForm.getCreateTagButton().getAffiliatesButton().getButton().getUiPrimaryButton();
            EGDSButtonAttributes eGDSButtonAttributes = new EGDSButtonAttributes(primary, dVar, uiPrimaryButton != null ? uiPrimaryButton.getPrimary() : null, false, !affiliateResult.getValue().getIsLoading(), false, null, 104, null);
            Modifier modifierM15206a = C3519q2.m15206a(C2043r1.m7574i(Modifier.INSTANCE, C18518c.f60317a.m48328c0(interfaceC3048aMo12172C, C18518c.f60318b)), "bottom_sheet_ui_create_tag_test");
            interfaceC3048aMo12172C.mo12271u(1396844051);
            boolean zMo12203Q = interfaceC3048aMo12172C.mo12203Q(affiliateViewModel) | interfaceC3048aMo12172C.mo12203Q(context) | ((i15 & 57344) == 16384) | interfaceC3048aMo12172C.mo12203Q(clientContext) | interfaceC3048aMo12172C.mo12203Q(affiliatesJourneyContextInput);
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            if (zMo12203Q || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                Function0 function0 = new Function0() { // from class: qj1.k
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return C90435n.m194634n(affiliateViewModel, context, affiliateResult, clientContext, affiliatesJourneyContextInput);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(function0);
                objMo12199O = function0;
            }
            interfaceC3048aMo12172C.mo12262r();
            EGDSButtonKt.m45617f(eGDSButtonAttributes, (Function0) objMo12199O, modifierM15206a, null, interfaceC3048aMo12172C, 0, 8);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: qj1.l
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C90435n.m194635o(context, affiliatesCreateTagForm, clientContext, affiliateViewModel, affiliateResult, affiliatesJourneyContextInput, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: n */
    public static final Unit m194634n(C36723b4 c36723b4, ContextInput contextInput, InterfaceC53426d3 interfaceC53426d3, AffiliatesClientContextInput affiliatesClientContextInput, AbstractC46506w0 abstractC46506w0) {
        c36723b4.m109804u3(contextInput, ((AffiliateTagModel) interfaceC53426d3.getValue()).getTagInput(), affiliatesClientContextInput, abstractC46506w0);
        return Unit.f159932a;
    }

    /* renamed from: o */
    public static final Unit m194635o(ContextInput contextInput, AffiliatesCreateTagForm affiliatesCreateTagForm, AffiliatesClientContextInput affiliatesClientContextInput, C36723b4 c36723b4, InterfaceC53426d3 interfaceC53426d3, AbstractC46506w0 abstractC46506w0, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m194633m(contextInput, affiliatesCreateTagForm, affiliatesClientContextInput, c36723b4, interfaceC53426d3, abstractC46506w0, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: p */
    public static final void m194636p(final Function0<Unit> function0, final AffiliatesCreateTagForm affiliatesCreateTagForm, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        Integer numValueOf;
        Modifier.Companion companion;
        UITertiaryButton.Icon icon;
        Icon icon2;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-2053011138);
        int i16 = (i14 & 6) == 0 ? (interfaceC3048aMo12172C.mo12203Q(function0) ? 4 : 2) | i14 : i14;
        if ((i14 & 48) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12203Q(affiliatesCreateTagForm) ? 32 : 16;
        }
        if ((i16 & 19) == 18 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-2053011138, i16, -1, "com.eg.shareduicomponents.affiliate.affiliateCreateTag.TagCreationHeader (AffiliateTagCreationBottomSheet.kt:97)");
            }
            InterfaceC3070c.c cVarM12806i = InterfaceC3070c.INSTANCE.m12806i();
            C2008g.f fVarM7421b = C2008g.f10113a.m7421b();
            Modifier.Companion companion2 = Modifier.INSTANCE;
            interfaceC3048aMo12172C.mo12271u(1389491044);
            boolean z14 = (i16 & 14) == 4;
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            if (z14 || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new Function0() { // from class: qj1.i
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return C90435n.m194638r(function0);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            interfaceC3048aMo12172C.mo12262r();
            Modifier modifierM15206a = C3519q2.m15206a(C2258n.m8471d(companion2, false, null, null, (Function0) objMo12199O, 7, null), "bottom_sheet_ui_row_test_tag");
            InterfaceC3321k0 interfaceC3321k0M7537b = C2032n1.m7537b(fVarM7421b, cVarM12806i, interfaceC3048aMo12172C, 54);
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
            UITertiaryButton uITertiaryButton = affiliatesCreateTagForm.getBackButton().getAffiliatesButton().getButton().getUITertiaryButton();
            String token = (uITertiaryButton == null || (icon = uITertiaryButton.getIcon()) == null || (icon2 = icon.getIcon()) == null) ? null : icon2.getToken();
            interfaceC3048aMo12172C.mo12271u(146874785);
            if (token == null) {
                i15 = 0;
                numValueOf = null;
            } else {
                i15 = 0;
                numValueOf = Integer.valueOf(C62963h.m195970k(token, "icon__", C18515R.drawable.icon__chevron_left, interfaceC3048aMo12172C, 48, 0));
            }
            interfaceC3048aMo12172C.mo12262r();
            interfaceC3048aMo12172C.mo12271u(146877475);
            if (numValueOf != null) {
                int iIntValue = numValueOf.intValue();
                C18518c c18518c = C18518c.f60317a;
                int i17 = C18518c.f60318b;
                companion = companion2;
                C18470y.m46503d(iIntValue, EnumC59867a.f237976g, C3519q2.m15206a(C1998d1.m7352o(companion2, c18518c.m48112A5(interfaceC3048aMo12172C, i17), 0.0f, c18518c.m48517z5(interfaceC3048aMo12172C, i17), 0.0f, 10, null), "bottom_sheet_ui_left_icon_test_tag"), null, C18516a.f60310a.m47410a(interfaceC3048aMo12172C, C18516a.f60311b), interfaceC3048aMo12172C, 48, 8);
            } else {
                companion = companion2;
            }
            interfaceC3048aMo12172C.mo12262r();
            UITertiaryButton uITertiaryButton2 = affiliatesCreateTagForm.getBackButton().getAffiliatesButton().getButton().getUITertiaryButton();
            String primary = uITertiaryButton2 != null ? uITertiaryButton2.getPrimary() : null;
            interfaceC3048aMo12172C.mo12271u(146895990);
            if (primary != null) {
                C18465v0.m46468a(primary, new AbstractC52073a.b(EnumC52076d.f208149f, EnumC52075c.f208138i, 0, null, 12, null), C3519q2.m15206a(companion, "bottom_sheet_ui_back_text_test_tag"), 0, 0, null, interfaceC3048aMo12172C, (AbstractC52073a.b.f208126f << 3) | 384, 56);
            }
            interfaceC3048aMo12172C.mo12262r();
            interfaceC3048aMo12172C.mo12244l();
            C18518c c18518c2 = C18518c.f60317a;
            int i18 = C18518c.f60318b;
            C2049t1.m7612a(C1998d1.m7348k(companion, c18518c2.m48128C5(interfaceC3048aMo12172C, i18)), interfaceC3048aMo12172C, i15);
            C18465v0.m46468a(affiliatesCreateTagForm.getTitle(), new AbstractC52073a.d(EnumC52076d.f208149f, null, 0, null, 14, null), C3519q2.m15206a(companion, "bottom_sheet_title_test_tag"), 0, 0, null, interfaceC3048aMo12172C, (AbstractC52073a.d.f208128f << 3) | 384, 56);
            C2049t1.m7612a(C1998d1.m7348k(companion, c18518c2.m48112A5(interfaceC3048aMo12172C, i18)), interfaceC3048aMo12172C, i15);
            int i19 = i15;
            for (Object obj : affiliatesCreateTagForm.m118325c()) {
                int i24 = i19 + 1;
                if (i19 < 0) {
                    C41063f.m123537x();
                }
                interfaceC3048aMo12172C.mo12271u(1389545842);
                Iterator<T> it = ((AffiliatesCreateTagForm.Description) obj).getAffiliatesSpannableText().m119443b().iterator();
                while (it.hasNext()) {
                    AffiliatesText affiliatesText = ((AffiliatesSpannableText.InlineContent) it.next()).getAffiliatesText();
                    String text = affiliatesText != null ? affiliatesText.getText() : null;
                    interfaceC3048aMo12172C.mo12271u(1389547289);
                    if (text != null) {
                        C18465v0.m46468a(text, new AbstractC52073a.c(EnumC52076d.f208148e, null, 0, null, 14, null), C3519q2.m15206a(Modifier.INSTANCE, "affiliate_bottom_sheet_description_test_tag"), 0, 0, null, interfaceC3048aMo12172C, (AbstractC52073a.c.f208127f << 3) | 384, 56);
                    }
                    interfaceC3048aMo12172C.mo12262r();
                }
                interfaceC3048aMo12172C.mo12262r();
                interfaceC3048aMo12172C.mo12271u(1389556429);
                if (i19 < C41063f.m123528o(affiliatesCreateTagForm.m118325c()).getLast()) {
                    C2049t1.m7612a(C1998d1.m7348k(Modifier.INSTANCE, C18518c.f60317a.m48128C5(interfaceC3048aMo12172C, C18518c.f60318b)), interfaceC3048aMo12172C, i15);
                }
                interfaceC3048aMo12172C.mo12262r();
                i19 = i24;
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: qj1.j
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj2, Object obj3) {
                    return C90435n.m194637q(function0, affiliatesCreateTagForm, i14, (InterfaceC3048a) obj2, ((Integer) obj3).intValue());
                }
            });
        }
    }

    /* renamed from: q */
    public static final Unit m194637q(Function0 function0, AffiliatesCreateTagForm affiliatesCreateTagForm, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m194636p(function0, affiliatesCreateTagForm, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: r */
    public static final Unit m194638r(Function0 function0) {
        function0.invoke();
        return Unit.f159932a;
    }

    /* renamed from: s */
    public static final List<AffiliatesSpannableText.InlineContent> m194639s(AffiliatesCreateTagForm.ExampleCustomLink exampleCustomLink) {
        return exampleCustomLink.getAffiliatesCreateTagExampleCustomLink().getDescription().getAffiliatesSpannableText().m119443b();
    }
}
