package com.expedia.cars.components.oneKey;

import android.content.Context;
import androidx.compose.foundation.layout.C2043r1;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.platform.AndroidCompositionLocals_androidKt;
import androidx.compose.p019ui.platform.C3519q2;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.expedia.cars.components.oneKey.CarsOneKeyMessagingCardKt;
import com.expedia.cars.components.oneKey.OneKeyEvents;
import com.expedia.cars.utils.OneKeyTestingTags;
import hz2.C33416e;
import iz2.HttpURI;
import iz2.InterfaceC35840b;
import kotlin.C53512x1;
import kotlin.InterfaceC53450i2;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import md0.xx1;
import md0.zl2;
import mj2.OneKeyMessagingCardAction;
import nj2.C55302q0;
import org.jetbrains.annotations.NotNull;
import p658v0.C76975c;
import s72.UISPrimePageIdentity;
import sb3.EnumC68178c;
import uz2.EnumC76865f;
import wz2.EnumC81214a;

/* compiled from: CarsOneKeyMessagingCard.kt */
@Metadata(m122959d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\u001aA\u0010\n\u001a\u00020\b2\u0006\u0010\u0001\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00042\u0012\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b0\u0006H\u0007¢\u0006\u0004\b\n\u0010\u000b¨\u0006\f"}, m122960d2 = {"Lmd0/zl2;", "pageLocation", "Landroidx/compose/ui/Modifier;", "modifier", "Ls72/s;", "oneKeyLoyaltyBannerPageIdentity", "Lkotlin/Function1;", "Lcom/expedia/cars/components/oneKey/OneKeyEvents;", "", "oneKeyAction", "CarsOneKeyMessagingCard", "(Lmd0/zl2;Landroidx/compose/ui/Modifier;Ls72/s;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;II)V", "cars_release"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public final class CarsOneKeyMessagingCardKt {

    /* compiled from: CarsOneKeyMessagingCard.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: com.expedia.cars.components.oneKey.CarsOneKeyMessagingCardKt$CarsOneKeyMessagingCard$1 */
    public static final class C135091 implements Function2<InterfaceC3048a, Integer, Unit> {
        final /* synthetic */ Modifier $modifier;
        final /* synthetic */ Function1<OneKeyEvents, Unit> $oneKeyAction;
        final /* synthetic */ UISPrimePageIdentity $oneKeyLoyaltyBannerPageIdentity;
        final /* synthetic */ zl2 $pageLocation;

        /* JADX WARN: Multi-variable type inference failed */
        public C135091(zl2 zl2Var, Modifier modifier, Function1<? super OneKeyEvents, Unit> function1, UISPrimePageIdentity uISPrimePageIdentity) {
            this.$pageLocation = zl2Var;
            this.$modifier = modifier;
            this.$oneKeyAction = function1;
            this.$oneKeyLoyaltyBannerPageIdentity = uISPrimePageIdentity;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$2$lambda$1(Function1 function1, Context context, String str) {
            if (str != null) {
                function1.invoke(new OneKeyEvents.OneKeyAction(InterfaceC35840b.Companion.m107155b(InterfaceC35840b.INSTANCE, new HttpURI(str), null, 2, null), context));
            }
            return Unit.f159932a;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$4$lambda$3(Function1 function1, Context context, String uri) {
            Intrinsics.checkNotNullParameter(uri, "uri");
            function1.invoke(new OneKeyEvents.OneKeyAction(InterfaceC35840b.Companion.m107155b(InterfaceC35840b.INSTANCE, new HttpURI(uri), null, 2, null), context));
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
                C3049b.m12472S(835293138, i14, -1, "com.expedia.cars.components.oneKey.CarsOneKeyMessagingCard.<anonymous> (CarsOneKeyMessagingCard.kt:28)");
            }
            final Context context = (Context) interfaceC3048a.mo12231e(AndroidCompositionLocals_androidKt.m14820g());
            zl2 zl2Var = this.$pageLocation;
            xx1 xx1Var = xx1.f206404h;
            EnumC81214a enumC81214a = EnumC81214a.f335355e;
            EnumC76865f enumC76865f = EnumC76865f.f311914f;
            Modifier modifierM15206a = C3519q2.m15206a(C2043r1.m7573h(this.$modifier, 0.0f, 1, null), OneKeyTestingTags.CAR_ONE_KEY_MESSAGING_CARD);
            EnumC68178c enumC68178c = EnumC68178c.f272728e;
            interfaceC3048a.mo12271u(-228392359);
            boolean zMo12268t = interfaceC3048a.mo12268t(this.$oneKeyAction) | interfaceC3048a.mo12203Q(context);
            final Function1<OneKeyEvents, Unit> function1 = this.$oneKeyAction;
            Object objMo12199O = interfaceC3048a.mo12199O();
            if (zMo12268t || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new Function1() { // from class: com.expedia.cars.components.oneKey.f
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return CarsOneKeyMessagingCardKt.C135091.invoke$lambda$2$lambda$1(function1, context, (String) obj);
                    }
                };
                interfaceC3048a.mo12187I(objMo12199O);
            }
            Function1 function12 = (Function1) objMo12199O;
            interfaceC3048a.mo12262r();
            interfaceC3048a.mo12271u(-228380051);
            boolean zMo12268t2 = interfaceC3048a.mo12268t(this.$oneKeyAction) | interfaceC3048a.mo12203Q(context);
            final Function1<OneKeyEvents, Unit> function13 = this.$oneKeyAction;
            Object objMo12199O2 = interfaceC3048a.mo12199O();
            if (zMo12268t2 || objMo12199O2 == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O2 = new Function1() { // from class: com.expedia.cars.components.oneKey.g
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return CarsOneKeyMessagingCardKt.C135091.invoke$lambda$4$lambda$3(function13, context, (String) obj);
                    }
                };
                interfaceC3048a.mo12187I(objMo12199O2);
            }
            interfaceC3048a.mo12262r();
            C55302q0.m172072b(null, null, zl2Var, xx1Var, enumC81214a, enumC76865f, null, false, null, null, null, modifierM15206a, enumC68178c, new OneKeyMessagingCardAction(function12, (Function1) objMo12199O2), this.$oneKeyLoyaltyBannerPageIdentity, interfaceC3048a, 224256, (OneKeyMessagingCardAction.f209596c << 9) | 384 | (UISPrimePageIdentity.f272094d << 12), 1987);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
    }

    public static final void CarsOneKeyMessagingCard(@NotNull final zl2 pageLocation, Modifier modifier, UISPrimePageIdentity uISPrimePageIdentity, @NotNull final Function1<? super OneKeyEvents, Unit> oneKeyAction, InterfaceC3048a interfaceC3048a, final int i14, final int i15) {
        int i16;
        Intrinsics.checkNotNullParameter(pageLocation, "pageLocation");
        Intrinsics.checkNotNullParameter(oneKeyAction, "oneKeyAction");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-1611043798);
        if ((i15 & 1) != 0) {
            i16 = i14 | 6;
        } else if ((i14 & 6) == 0) {
            i16 = (interfaceC3048aMo12172C.mo12268t(pageLocation) ? 4 : 2) | i14;
        } else {
            i16 = i14;
        }
        int i17 = i15 & 2;
        if (i17 != 0) {
            i16 |= 48;
        } else if ((i14 & 48) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12268t(modifier) ? 32 : 16;
        }
        int i18 = i15 & 4;
        if (i18 != 0) {
            i16 |= 384;
        } else if ((i14 & 384) == 0) {
            i16 |= (i14 & 512) == 0 ? interfaceC3048aMo12172C.mo12268t(uISPrimePageIdentity) : interfaceC3048aMo12172C.mo12203Q(uISPrimePageIdentity) ? 256 : 128;
        }
        if ((i15 & 8) != 0) {
            i16 |= 3072;
        } else if ((i14 & 3072) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12203Q(oneKeyAction) ? 2048 : 1024;
        }
        if ((i16 & 1171) == 1170 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (i17 != 0) {
                modifier = Modifier.INSTANCE;
            }
            if (i18 != 0) {
                uISPrimePageIdentity = null;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1611043798, i16, -1, "com.expedia.cars.components.oneKey.CarsOneKeyMessagingCard (CarsOneKeyMessagingCard.kt:26)");
            }
            C33416e.f126056a.m99020b(C76975c.m241308e(835293138, true, new C135091(pageLocation, modifier, oneKeyAction, uISPrimePageIdentity), interfaceC3048aMo12172C, 54), interfaceC3048aMo12172C, (C33416e.f126058c << 3) | 6);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        final Modifier modifier2 = modifier;
        final UISPrimePageIdentity uISPrimePageIdentity2 = uISPrimePageIdentity;
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: com.expedia.cars.components.oneKey.e
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return CarsOneKeyMessagingCardKt.CarsOneKeyMessagingCard$lambda$0(pageLocation, modifier2, uISPrimePageIdentity2, oneKeyAction, i14, i15, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit CarsOneKeyMessagingCard$lambda$0(zl2 zl2Var, Modifier modifier, UISPrimePageIdentity uISPrimePageIdentity, Function1 function1, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        CarsOneKeyMessagingCard(zl2Var, modifier, uISPrimePageIdentity, function1, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }
}
