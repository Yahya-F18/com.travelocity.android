package com.expedia.hotels.infosite.pricebreakdown;

import android.annotation.SuppressLint;
import android.content.Context;
import android.widget.FrameLayout;
import androidx.compose.foundation.layout.C2008g;
import androidx.compose.foundation.layout.C2036p;
import androidx.compose.foundation.layout.C2043r1;
import androidx.compose.foundation.layout.C2044s;
import androidx.compose.foundation.layout.InterfaceC2006f1;
import androidx.compose.material.C2821u2;
import androidx.compose.p019ui.C3093f;
import androidx.compose.p019ui.InterfaceC3070c;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.layout.InterfaceC3321k0;
import androidx.compose.p019ui.node.InterfaceC3377c;
import androidx.compose.p019ui.platform.ComposeView;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.expedia.bookings.utils.Constants;
import com.expedia.bookings.utils.theme.AppThemeKt;
import com.expedia.hotels.C15181R;
import com.expedia.hotels.infosite.pricebreakdown.PriceDetailsLineItemCard;
import com.expediagroup.egds.components.core.composables.EGDSButtonKt;
import com.expediagroup.egds.tokens.C18516a;
import dl2.C22334h1;
import dl2.PriceDetailsData;
import kotlin.C53447i;
import kotlin.C53451i3;
import kotlin.InterfaceC53486r;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import p658v0.C76975c;
import p659v1.C77028m;
import p659v1.C77035t;
import p659v1.InterfaceC77038w;
import xb3.AbstractC82436f;
import xb3.AbstractC82441k;
import xb3.EGDSButtonAttributes;
import xb3.EnumC82438h;

/* compiled from: PriceDetailsLineItemCard.kt */
@Metadata(m122959d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J%\u0010\u000b\u001a\u00020\t2\u0006\u0010\u0007\u001a\u00020\u00062\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\bH\u0007¢\u0006\u0004\b\u000b\u0010\fR\u001a\u0010\u000e\u001a\u00020\r8\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u000e\u0010\u000f\u001a\u0004\b\u0010\u0010\u0011¨\u0006\u0012"}, m122960d2 = {"Lcom/expedia/hotels/infosite/pricebreakdown/PriceDetailsLineItemCard;", "Landroid/widget/FrameLayout;", "Landroid/content/Context;", "context", "<init>", "(Landroid/content/Context;)V", "Ldl2/r;", "priceDetailsData", "Lkotlin/Function0;", "", "onClick", "setContent", "(Ldl2/r;Lkotlin/jvm/functions/Function0;)V", "Landroidx/compose/ui/platform/ComposeView;", "composeView", "Landroidx/compose/ui/platform/ComposeView;", "getComposeView$hotels_release", "()Landroidx/compose/ui/platform/ComposeView;", "hotels_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public final class PriceDetailsLineItemCard extends FrameLayout {
    public static final int $stable = ComposeView.f19384f;

    @NotNull
    private final ComposeView composeView;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PriceDetailsLineItemCard(@NotNull Context context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        ComposeView composeView = new ComposeView(context, null, 0, 6, null);
        this.composeView = composeView;
        addView(composeView);
    }

    @NotNull
    /* renamed from: getComposeView$hotels_release, reason: from getter */
    public final ComposeView getComposeView() {
        return this.composeView;
    }

    @SuppressLint({"UnusedMaterialScaffoldPaddingParameter"})
    public final void setContent(@NotNull final PriceDetailsData priceDetailsData, @NotNull final Function0<Unit> onClick) {
        Intrinsics.checkNotNullParameter(priceDetailsData, "priceDetailsData");
        Intrinsics.checkNotNullParameter(onClick, "onClick");
        final String string = getContext().getString(C15181R.string.reserve);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        AppThemeKt.setAppContent(this.composeView, C76975c.m241306c(641922228, true, new Function2<InterfaceC3048a, Integer, Unit>() { // from class: com.expedia.hotels.infosite.pricebreakdown.PriceDetailsLineItemCard.setContent.1
            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
                invoke(interfaceC3048a, num.intValue());
                return Unit.f159932a;
            }

            public final void invoke(InterfaceC3048a interfaceC3048a, int i14) {
                if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                    interfaceC3048a.mo12256p();
                    return;
                }
                if (C3049b.m12463J()) {
                    C3049b.m12472S(641922228, i14, -1, "com.expedia.hotels.infosite.pricebreakdown.PriceDetailsLineItemCard.setContent.<anonymous> (PriceDetailsLineItemCard.kt:42)");
                }
                long jM46865F0 = C18516a.f60310a.m46865F0(interfaceC3048a, C18516a.f60311b);
                final PriceDetailsData priceDetailsData2 = priceDetailsData;
                final String str = string;
                final Function0<Unit> function0 = onClick;
                C2821u2.m11207a(null, null, null, null, null, null, 0, false, null, false, null, 0.0f, 0L, 0L, 0L, jM46865F0, 0L, C76975c.m241308e(822250806, true, new Function3<InterfaceC2006f1, InterfaceC3048a, Integer, Unit>() { // from class: com.expedia.hotels.infosite.pricebreakdown.PriceDetailsLineItemCard.setContent.1.1

                    /* compiled from: PriceDetailsLineItemCard.kt */
                    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
                    @SourceDebugExtension
                    /* renamed from: com.expedia.hotels.infosite.pricebreakdown.PriceDetailsLineItemCard$setContent$1$1$1, reason: invalid class name and collision with other inner class name */
                    public static final class C895081 implements Function2<InterfaceC3048a, Integer, Unit> {
                        final /* synthetic */ Function0<Unit> $onClick;
                        final /* synthetic */ String $reserveButtonText;

                        public C895081(String str, Function0<Unit> function0) {
                            this.$reserveButtonText = str;
                            this.$onClick = function0;
                        }

                        /* JADX INFO: Access modifiers changed from: private */
                        public static final Unit invoke$lambda$2$lambda$1$lambda$0(String str, InterfaceC77038w clearAndSetSemantics) {
                            Intrinsics.checkNotNullParameter(clearAndSetSemantics, "$this$clearAndSetSemantics");
                            C77035t.m241632d0(clearAndSetSemantics, str);
                            C77035t.m241640h0(clearAndSetSemantics, true);
                            return Unit.f159932a;
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
                            invoke(interfaceC3048a, num.intValue());
                            return Unit.f159932a;
                        }

                        public final void invoke(InterfaceC3048a interfaceC3048a, int i14) {
                            if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                                interfaceC3048a.mo12256p();
                                return;
                            }
                            if (C3049b.m12463J()) {
                                C3049b.m12472S(1541341534, i14, -1, "com.expedia.hotels.infosite.pricebreakdown.PriceDetailsLineItemCard.setContent.<anonymous>.<anonymous>.<anonymous> (PriceDetailsLineItemCard.kt:48)");
                            }
                            Modifier.Companion companion = Modifier.INSTANCE;
                            Modifier modifierM7569d = C2043r1.m7569d(companion, 0.0f, 1, null);
                            C2008g.m mVarM7420a = C2008g.f10113a.m7420a();
                            InterfaceC3070c.b bVarM12804g = InterfaceC3070c.INSTANCE.m12804g();
                            final String str = this.$reserveButtonText;
                            Function0<Unit> function0 = this.$onClick;
                            InterfaceC3321k0 interfaceC3321k0M7539a = C2036p.m7539a(mVarM7420a, bVarM12804g, interfaceC3048a, 54);
                            int iM167445a = C53447i.m167445a(interfaceC3048a, 0);
                            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048a.mo12239i();
                            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048a, modifierM7569d);
                            InterfaceC3377c.Companion companion2 = InterfaceC3377c.INSTANCE;
                            Function0<InterfaceC3377c> function0M14357a = companion2.m14357a();
                            if (interfaceC3048a.mo12178E() == null) {
                                C53447i.m167447c();
                            }
                            interfaceC3048a.mo12250n();
                            if (interfaceC3048a.getInserting()) {
                                interfaceC3048a.mo12213V(function0M14357a);
                            } else {
                                interfaceC3048a.mo12241j();
                            }
                            InterfaceC3048a interfaceC3048aM167455a = C53451i3.m167455a(interfaceC3048a);
                            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7539a, companion2.m14361e());
                            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, companion2.m14363g());
                            Function2<InterfaceC3377c, Integer, Unit> function2M14358b = companion2.m14358b();
                            if (interfaceC3048aM167455a.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
                                interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
                                interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
                            }
                            C53451i3.m167457c(interfaceC3048aM167455a, modifierM12883f, companion2.m14362f());
                            C2044s c2044s = C2044s.f10280a;
                            interfaceC3048a.mo12271u(-284880895);
                            boolean zMo12268t = interfaceC3048a.mo12268t(str);
                            Object objMo12199O = interfaceC3048a.mo12199O();
                            if (zMo12268t || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                                objMo12199O = new Function1() { // from class: com.expedia.hotels.infosite.pricebreakdown.b
                                    @Override // kotlin.jvm.functions.Function1
                                    public final Object invoke(Object obj) {
                                        return PriceDetailsLineItemCard.C155181.AnonymousClass1.C895081.invoke$lambda$2$lambda$1$lambda$0(str, (InterfaceC77038w) obj);
                                    }
                                };
                                interfaceC3048a.mo12187I(objMo12199O);
                            }
                            interfaceC3048a.mo12262r();
                            EGDSButtonKt.m45617f(new EGDSButtonAttributes(new AbstractC82441k.Primary(EnumC82438h.f340253g), AbstractC82436f.d.f340245d, str, false, false, false, null, Constants.SWIPE_MIN_DISTANCE, null), function0, C2043r1.m7573h(C77028m.m241495c(companion, (Function1) objMo12199O), 0.0f, 1, null), null, interfaceC3048a, 0, 8);
                            interfaceC3048a.mo12244l();
                            if (C3049b.m12463J()) {
                                C3049b.m12471R();
                            }
                        }
                    }

                    @Override // kotlin.jvm.functions.Function3
                    public /* bridge */ /* synthetic */ Unit invoke(InterfaceC2006f1 interfaceC2006f1, InterfaceC3048a interfaceC3048a2, Integer num) {
                        invoke(interfaceC2006f1, interfaceC3048a2, num.intValue());
                        return Unit.f159932a;
                    }

                    public final void invoke(InterfaceC2006f1 unused$var$, InterfaceC3048a interfaceC3048a2, int i15) {
                        Intrinsics.checkNotNullParameter(unused$var$, "$unused$var$");
                        if ((i15 & 17) == 16 && interfaceC3048a2.mo12229d()) {
                            interfaceC3048a2.mo12256p();
                            return;
                        }
                        if (C3049b.m12463J()) {
                            C3049b.m12472S(822250806, i15, -1, "com.expedia.hotels.infosite.pricebreakdown.PriceDetailsLineItemCard.setContent.<anonymous>.<anonymous> (PriceDetailsLineItemCard.kt:45)");
                        }
                        C22334h1.m65278A(priceDetailsData2, false, false, 0.0f, 0.0f, false, false, null, null, C76975c.m241308e(1541341534, true, new C895081(str, function0), interfaceC3048a2, 54), interfaceC3048a2, PriceDetailsData.f77313i | 805306368, 510);
                        if (C3049b.m12463J()) {
                            C3049b.m12471R();
                        }
                    }
                }, interfaceC3048a, 54), interfaceC3048a, 0, 12582912, 98303);
                if (C3049b.m12463J()) {
                    C3049b.m12471R();
                }
            }
        }));
    }
}
